package com.example.data.remote

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import com.example.data.local.PhoneticPronunciationEngine
import com.example.data.model.GreekPronunciationStyle
import com.example.data.model.HebrewPronunciationStyle
import com.example.data.model.Testament
import com.example.data.model.VoiceEngineMode
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.InlineDataPart
import com.google.firebase.ai.type.ResponseModality
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import java.io.File
import java.util.Locale
import java.util.UUID
import kotlin.coroutines.resume

private const val TAG = "BibleAudioPlayer"
private const val GEMINI_TTS_MODEL = "gemini-3.1-flash-tts-preview"
private const val GEMINI_TTS_TIMEOUT_MS = 25_000L
private const val MAX_CACHE_ENTRIES = 24

enum class ActiveVoiceEngine(val label: String) {
    GEMINI("Voz Gemini"),
    OFFLINE("Voz Offline"),
    OFFLINE_FALLBACK("Offline (fallback)")
}

enum class AudioStatus {
    IDLE,
    LOADING,
    PLAYING,
    ERROR
}

enum class SpeechLanguage {
    ORIGINAL_HEBREW,
    ORIGINAL_GREEK,
    PORTUGUESE_BR
}

data class SpeechRequest(
    val targetId: String,
    val title: String,
    val language: SpeechLanguage,
    val originalText: String,
    val phoneticPtText: String,
    val portugueseText: String = "",
    val hebrewStyle: HebrewPronunciationStyle = HebrewPronunciationStyle.SEPHARDIC_MODERN,
    val greekStyle: GreekPronunciationStyle = GreekPronunciationStyle.ERASMIAN,
    val speechRate: Float = 1.0f,
    val voiceEngineMode: VoiceEngineMode = VoiceEngineMode.HYBRID
)

data class AudioPlaybackState(
    val status: AudioStatus = AudioStatus.IDLE,
    val targetId: String? = null,
    val title: String = "",
    val activeEngine: ActiveVoiceEngine? = null,
    val speechRate: Float = 1.0f,
    val errorMessage: String? = null,
    val lastRequest: SpeechRequest? = null
)

private data class CachedAudio(
    val bytes: ByteArray,
    val mimeType: String
)

class BibleAudioPlayer(private val context: Context) {
    private val _state = MutableStateFlow(AudioPlaybackState())
    val state: StateFlow<AudioPlaybackState> = _state.asStateFlow()

    private val ttsModel by lazy {
        Firebase.ai.generativeModel(
            modelName = GEMINI_TTS_MODEL,
            generationConfig = generationConfig {
                responseModalities = listOf(ResponseModality.AUDIO)
            }
        )
    }

    private val audioCache = object : LinkedHashMap<String, CachedAudio>(MAX_CACHE_ENTRIES, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, CachedAudio>?): Boolean =
            size > MAX_CACHE_ENTRIES
    }

    private val playbackLock = Any()
    @Volatile
    private var currentAudioTrack: AudioTrack? = null
    @Volatile
    private var currentMediaPlayer: MediaPlayer? = null
    @Volatile
    private var androidTts: TextToSpeech? = null
    private var ttsInitDeferred: CompletableDeferred<Boolean>? = null

    suspend fun speak(request: SpeechRequest) {
        stopPlaybackOnly()
        _state.value = AudioPlaybackState(
            status = AudioStatus.LOADING,
            targetId = request.targetId,
            title = request.title,
            speechRate = request.speechRate,
            lastRequest = request
        )

        try {
            when (request.voiceEngineMode) {
                VoiceEngineMode.OFFLINE_ONLY -> {
                    playWithAndroidTts(request, ActiveVoiceEngine.OFFLINE)
                }

                VoiceEngineMode.GEMINI_ONLY -> {
                    val cached = fetchGeminiAudio(request)
                    playGeminiAudioBytes(request, cached, ActiveVoiceEngine.GEMINI)
                }

                VoiceEngineMode.HYBRID -> {
                    val geminiResult = try {
                        fetchGeminiAudio(request)
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        Log.w(TAG, "Gemini TTS unavailable, falling back to offline Android TTS", e)
                        null
                    }
                    if (geminiResult != null) {
                        playGeminiAudioBytes(request, geminiResult, ActiveVoiceEngine.GEMINI)
                    } else {
                        playWithAndroidTts(request, ActiveVoiceEngine.OFFLINE_FALLBACK)
                    }
                }
            }
            // If we completed naturally without being replaced by another target
            if (_state.value.targetId == request.targetId && _state.value.status == AudioStatus.PLAYING) {
                _state.value = AudioPlaybackState(
                    status = AudioStatus.IDLE,
                    speechRate = request.speechRate,
                    lastRequest = request
                )
            }
        } catch (e: CancellationException) {
            stopPlaybackOnly()
            throw e
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Audio synthesis timed out", e)
            stopPlaybackOnly()
            _state.value = AudioPlaybackState(
                status = AudioStatus.ERROR,
                targetId = request.targetId,
                title = request.title,
                speechRate = request.speechRate,
                errorMessage = "A geração de voz excedeu o tempo limite. Tente novamente ou use o modo Híbrido.",
                lastRequest = request
            )
        } catch (e: Exception) {
            Log.e(TAG, "Audio playback failed", e)
            stopPlaybackOnly()
            _state.value = AudioPlaybackState(
                status = AudioStatus.ERROR,
                targetId = request.targetId,
                title = request.title,
                speechRate = request.speechRate,
                errorMessage = e.localizedMessage ?: "Não foi possível reproduzir o áudio.",
                lastRequest = request
            )
        }
    }

    fun stop() {
        stopPlaybackOnly()
        val prev = _state.value
        _state.value = AudioPlaybackState(
            status = AudioStatus.IDLE,
            speechRate = prev.speechRate,
            lastRequest = prev.lastRequest
        )
    }

    fun release() {
        stopPlaybackOnly()
        synchronized(playbackLock) {
            try {
                androidTts?.shutdown()
            } catch (_: Exception) {
            }
            androidTts = null
            ttsInitDeferred = null
        }
    }

    private fun stopPlaybackOnly() {
        synchronized(playbackLock) {
            try {
                currentAudioTrack?.apply {
                    if (playState == AudioTrack.PLAYSTATE_PLAYING) stop()
                    release()
                }
            } catch (_: Exception) {
            }
            currentAudioTrack = null

            try {
                currentMediaPlayer?.apply {
                    if (isPlaying) stop()
                    release()
                }
            } catch (_: Exception) {
            }
            currentMediaPlayer = null

            try {
                androidTts?.stop()
            } catch (_: Exception) {
            }
        }
    }

    private suspend fun fetchGeminiAudio(request: SpeechRequest): CachedAudio {
        val cacheKey = buildString {
            append(request.language.name)
            append('|')
            append(request.hebrewStyle.name)
            append('|')
            append(request.greekStyle.name)
            append('|')
            append(request.originalText)
            append('|')
            append(request.portugueseText)
        }
        synchronized(audioCache) {
            audioCache[cacheKey]?.let { return it }
        }

        val prompt = buildGeminiTtsPrompt(request)
        val audio = withTimeout(GEMINI_TTS_TIMEOUT_MS) {
            val response = ttsModel.generateContent(prompt)
            val part = response.candidates
                .firstOrNull()
                ?.content
                ?.parts
                ?.filterIsInstance<InlineDataPart>()
                ?.firstOrNull { it.mimeType.startsWith("audio/", ignoreCase = true) || it.inlineData.isNotEmpty() }
                ?: throw IllegalStateException("O modelo de voz não retornou áudio.")
            CachedAudio(bytes = part.inlineData, mimeType = part.mimeType)
        }

        synchronized(audioCache) {
            audioCache[cacheKey] = audio
        }
        return audio
    }

    private fun buildGeminiTtsPrompt(request: SpeechRequest): String = when (request.language) {
        SpeechLanguage.ORIGINAL_HEBREW -> {
            val styleDesc = if (request.hebrewStyle == HebrewPronunciationStyle.TIBERIAN_CLASSICAL) {
                "Classical Tiberian Biblical Hebrew"
            } else {
                "Sephardic/Modern Biblical Hebrew"
            }
            "Read aloud clearly, reverently, and slowly in $styleDesc pronunciation. Speak ONLY the Hebrew words below, with no introduction or commentary:\n${request.originalText}\n(Phonetic guide: ${request.phoneticPtText})"
        }

        SpeechLanguage.ORIGINAL_GREEK -> {
            val styleDesc = if (request.greekStyle == GreekPronunciationStyle.HISTORICAL_KOINE) {
                "Historical 1st-century Koine Greek"
            } else {
                "Erasmian academic Biblical Koine Greek"
            }
            "Read aloud clearly, reverently, and slowly in $styleDesc pronunciation. Speak ONLY the Greek words below, with no introduction or commentary:\n${request.originalText}\n(Phonetic guide: ${request.phoneticPtText})"
        }

        SpeechLanguage.PORTUGUESE_BR -> {
            "Leia em voz alta com clareza e calma em português do Brasil. Fale APENAS o texto bíblico abaixo, sem comentários:\n${request.portugueseText}"
        }
    }

    private suspend fun playGeminiAudioBytes(
        request: SpeechRequest,
        audio: CachedAudio,
        engine: ActiveVoiceEngine
    ) = withContext(Dispatchers.IO) {
        ensureActive()
        _state.value = AudioPlaybackState(
            status = AudioStatus.PLAYING,
            targetId = request.targetId,
            title = request.title,
            activeEngine = engine,
            speechRate = request.speechRate,
            lastRequest = request
        )

        val mime = audio.mimeType.lowercase(Locale.US)
        val isRawPcm = mime.contains("pcm") || mime.contains("l16") || mime.isBlank()
        if (isRawPcm) {
            val sampleRate = Regex("rate=(\\d+)").find(mime)?.groupValues?.getOrNull(1)?.toIntOrNull() ?: 24000
            playPcmAudioTrack(audio.bytes, sampleRate, request.speechRate)
        } else {
            playEncodedAudioWithMediaPlayer(audio.bytes, mime, request.speechRate)
        }
    }

    private suspend fun playPcmAudioTrack(
        pcmBytes: ByteArray,
        sampleRate: Int,
        speechRate: Float
    ) = withContext(Dispatchers.IO) {
        val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        ).coerceAtLeast(4096)
        val bufferSize = maxOf(minBuf, pcmBytes.size.coerceAtMost(minBuf * 4))

        val track = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(bufferSize)
            .setTransferMode(AudioTrack.MODE_STREAM)
            .build()

        synchronized(playbackLock) {
            currentAudioTrack = track
        }

        try {
            try {
                track.playbackParams = track.playbackParams.setSpeed(speechRate.coerceIn(0.6f, 1.5f))
            } catch (_: Exception) {
                // Fallback to 1.0x if device audio HAL rejects custom speed on AudioTrack
            }
            track.play()
            var offset = 0
            val chunkSize = 4096
            while (offset < pcmBytes.size) {
                ensureActive()
                val toWrite = minOf(chunkSize, pcmBytes.size - offset)
                val written = track.write(pcmBytes, offset, toWrite)
                if (written < 0) break
                offset += written
            }
            // Wait briefly for trailing frames to finish draining
            val tailMs = ((bufferSize.toLong() * 1000L) / (sampleRate * 2L)).coerceIn(80L, 450L)
            kotlinx.coroutines.delay(tailMs)
        } finally {
            synchronized(playbackLock) {
                if (currentAudioTrack === track) currentAudioTrack = null
            }
            try {
                if (track.playState == AudioTrack.PLAYSTATE_PLAYING) track.stop()
                track.release()
            } catch (_: Exception) {
            }
        }
    }

    private suspend fun playEncodedAudioWithMediaPlayer(
        bytes: ByteArray,
        mime: String,
        speechRate: Float
    ) = suspendCancellableCoroutine<Unit> { cont ->
        val ext = when {
            mime.contains("wav") -> "wav"
            mime.contains("ogg") -> "ogg"
            else -> "mp3"
        }
        val tempFile = File(context.cacheDir, "biblia_tts_${System.currentTimeMillis()}.$ext")
        try {
            tempFile.writeBytes(bytes)
            val player = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                setDataSource(tempFile.absolutePath)
                setOnCompletionListener {
                    tempFile.delete()
                    if (cont.isActive) cont.resume(Unit)
                }
                setOnErrorListener { _, what, extra ->
                    tempFile.delete()
                    if (cont.isActive) {
                        cont.cancel(IllegalStateException("Erro ao reproduzir áudio ($what/$extra)"))
                    }
                    true
                }
                prepare()
                try {
                    playbackParams = playbackParams.setSpeed(speechRate.coerceIn(0.6f, 1.5f))
                } catch (_: Exception) {
                }
                start()
            }
            synchronized(playbackLock) {
                currentMediaPlayer = player
            }
            cont.invokeOnCancellation {
                synchronized(playbackLock) {
                    if (currentMediaPlayer === player) currentMediaPlayer = null
                }
                try {
                    if (player.isPlaying) player.stop()
                    player.release()
                } catch (_: Exception) {
                }
                tempFile.delete()
            }
        } catch (e: Exception) {
            tempFile.delete()
            if (cont.isActive) cont.cancel(e)
        }
    }

    private suspend fun ensureAndroidTtsReady(): TextToSpeech {
        val existing = androidTts
        val existingDeferred = ttsInitDeferred
        if (existing != null && existingDeferred != null) {
            val ok = withTimeout(5_000L) { existingDeferred.await() }
            if (ok) return existing
        }

        val deferred = CompletableDeferred<Boolean>()
        val tts = withContext(Dispatchers.Main) {
            TextToSpeech(context.applicationContext) { status ->
                deferred.complete(status == TextToSpeech.SUCCESS)
            }
        }
        synchronized(playbackLock) {
            androidTts = tts
            ttsInitDeferred = deferred
        }
        val ok = withTimeout(5_000L) { deferred.await() }
        if (!ok) {
            throw IllegalStateException("Síntese de voz offline indisponível neste aparelho.")
        }
        return tts
    }

    private suspend fun playWithAndroidTts(
        request: SpeechRequest,
        engine: ActiveVoiceEngine
    ) {
        val tts = ensureAndroidTtsReady()
        val ptBr = Locale("pt", "BR")

        val (targetLocale, textToSpeak) = when (request.language) {
            SpeechLanguage.PORTUGUESE_BR -> ptBr to request.portugueseText

            SpeechLanguage.ORIGINAL_HEBREW -> {
                val heLocale = Locale("he", "IL")
                val heAvail = tts.isLanguageAvailable(heLocale)
                val useNativeHe = heAvail >= TextToSpeech.LANG_AVAILABLE &&
                    request.hebrewStyle == HebrewPronunciationStyle.SEPHARDIC_MODERN
                if (useNativeHe) {
                    heLocale to request.originalText
                } else {
                    ptBr to PhoneticPronunciationEngine.toOfflineTtsText(request.phoneticPtText)
                        .ifBlank { request.originalText }
                }
            }

            SpeechLanguage.ORIGINAL_GREEK -> {
                val elLocale = Locale("el", "GR")
                val elAvail = tts.isLanguageAvailable(elLocale)
                val useNativeEl = elAvail >= TextToSpeech.LANG_AVAILABLE &&
                    request.greekStyle == GreekPronunciationStyle.HISTORICAL_KOINE
                if (useNativeEl) {
                    elLocale to request.originalText
                } else {
                    ptBr to PhoneticPronunciationEngine.toOfflineTtsText(request.phoneticPtText)
                        .ifBlank { request.originalText }
                }
            }
        }

        if (textToSpeak.isBlank()) {
            throw IllegalStateException("Texto vazio para leitura em voz alta.")
        }

        tts.language = targetLocale
        tts.setSpeechRate(request.speechRate.coerceIn(0.6f, 1.5f))

        _state.value = AudioPlaybackState(
            status = AudioStatus.PLAYING,
            targetId = request.targetId,
            title = request.title,
            activeEngine = engine,
            speechRate = request.speechRate,
            lastRequest = request
        )

        val utteranceId = UUID.randomUUID().toString()
        suspendCancellableCoroutine<Unit> { cont ->
            tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(id: String?) = Unit

                override fun onDone(id: String?) {
                    if (id == utteranceId && cont.isActive) {
                        cont.resume(Unit)
                    }
                }

                @Deprecated("Deprecated in Java")
                override fun onError(id: String?) {
                    if (id == utteranceId && cont.isActive) {
                        cont.cancel(IllegalStateException("Falha na síntese de voz offline."))
                    }
                }

                override fun onError(id: String?, errorCode: Int) {
                    if (id == utteranceId && cont.isActive) {
                        cont.cancel(IllegalStateException("Erro na voz offline (código $errorCode)."))
                    }
                }
            })

            val speakStatus = tts.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
            if (speakStatus != TextToSpeech.SUCCESS && cont.isActive) {
                cont.cancel(IllegalStateException("Não foi possível iniciar a voz offline."))
            }

            cont.invokeOnCancellation {
                try {
                    tts.stop()
                } catch (_: Exception) {
                }
            }
        }
    }
}

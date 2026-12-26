package com.example.ui

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.BibliaDatabase
import com.example.data.local.FullBibleStore
import com.example.data.local.PhoneticPronunciationEngine
import com.example.data.local.ReaderPreferences
import com.example.data.local.ReaderSettings
import com.example.data.local.VerseMarkerEntity
import com.example.data.model.AlphabetEntry
import com.example.data.model.BibleBook
import com.example.data.model.BibleCatalog
import com.example.data.model.DisplayMode
import com.example.data.model.GreekPronunciationStyle
import com.example.data.model.HebrewPronunciationStyle
import com.example.data.model.HighlightColor
import com.example.data.model.InterlinearWord
import com.example.data.model.Passage
import com.example.data.model.PronunciationTextMode
import com.example.data.model.SearchHit
import com.example.data.model.Testament
import com.example.data.model.Verse
import com.example.data.model.VoiceEngineMode
import com.example.data.remote.AiChatTurn
import com.example.data.remote.AudioPlaybackState
import com.example.data.remote.AudioStatus
import com.example.data.remote.BibleAudioPlayer
import com.example.data.remote.GeminiStudyService
import com.example.data.remote.LexiconEntryPtBr
import com.example.data.remote.SpeechLanguage
import com.example.data.remote.SpeechRequest
import com.example.data.remote.VerseAnalysisFocus
import com.example.data.repository.ScriptureRepository
import com.example.ui.theme.ReaderThemeMode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import java.util.concurrent.ConcurrentHashMap

private const val AI_TAG = "BibliaAiViewModel"

data class BookmarkedEntry(
    val passage: Passage,
    val verse: Verse,
    val marker: VerseMarkerEntity
)

sealed interface VerseAnalysisUiState {
    data object Idle : VerseAnalysisUiState
    data object Loading : VerseAnalysisUiState
    data class Streaming(val text: String) : VerseAnalysisUiState
    data class Success(val text: String) : VerseAnalysisUiState
    data class Error(val message: String) : VerseAnalysisUiState
}

data class AiChatMessage(
    val id: Long,
    val isUser: Boolean,
    val text: String,
    val isStreaming: Boolean = false
)

data class AiChatUiState(
    val messages: List<AiChatMessage> = emptyList(),
    val isLoading: Boolean = false,
    val isStreaming: Boolean = false,
    val errorMessage: String? = null,
    val lastFailedPrompt: String? = null
)

class BibliaViewModel(application: Application) : AndroidViewModel(application) {
    private val database = BibliaDatabase.getInstance(application)
    private val preferences = ReaderPreferences(application)
    private val fullBibleStore = FullBibleStore(application)
    private val geminiStudyService = GeminiStudyService()
    private val audioPlayer = BibleAudioPlayer(application)
    val repository = ScriptureRepository(database.verseMarkerDao(), preferences, fullBibleStore)

    val audioState: StateFlow<AudioPlaybackState> = audioPlayer.state

    val allBooks: List<BibleBook> = BibleCatalog.books
    val allPassages: List<Passage> = repository.allPassages
    val curatedChaptersByBook: Map<Int, Set<Int>> = repository.curatedChaptersByBook
    val hebrewAlphabet: List<AlphabetEntry> = repository.hebrewAlphabet
    val greekAlphabet: List<AlphabetEntry> = repository.greekAlphabet
    val featuredVerse: Pair<Passage, Verse> = repository.getFeaturedVerse()

    val settings: StateFlow<ReaderSettings> = repository.settings.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ReaderSettings()
    )

    val markersByVerseId: StateFlow<Map<String, VerseMarkerEntity>> = repository.markersByVerseId.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyMap()
    )

    private val _totalVersesCount = MutableStateFlow(31279)
    val totalVersesCount: StateFlow<Int> = _totalVersesCount.asStateFlow()

    private val _selectedLibraryFilter = MutableStateFlow<Testament?>(null)
    val selectedLibraryFilter: StateFlow<Testament?> = _selectedLibraryFilter.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<SearchHit>>(emptyList())
    val searchResults: StateFlow<List<SearchHit>> = _searchResults.asStateFlow()

    private val _searchTotalMatches = MutableStateFlow(0)
    val searchTotalMatches: StateFlow<Int> = _searchTotalMatches.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching.asStateFlow()

    private val _bookmarksFilter = MutableStateFlow<Testament?>(null)
    val bookmarksFilter: StateFlow<Testament?> = _bookmarksFilter.asStateFlow()

    private val _bookmarkedEntries = MutableStateFlow<List<BookmarkedEntry>>(emptyList())
    val bookmarkedEntries: StateFlow<List<BookmarkedEntry>> = _bookmarkedEntries.asStateFlow()

    private val _verseAnalysisState = MutableStateFlow<VerseAnalysisUiState>(VerseAnalysisUiState.Idle)
    val verseAnalysisState: StateFlow<VerseAnalysisUiState> = _verseAnalysisState.asStateFlow()

    private val _verseAnalysisFocus = MutableStateFlow(VerseAnalysisFocus.EXEGESIS)
    val verseAnalysisFocus: StateFlow<VerseAnalysisFocus> = _verseAnalysisFocus.asStateFlow()

    private val _chapterCulturalState = MutableStateFlow<VerseAnalysisUiState>(VerseAnalysisUiState.Idle)
    val chapterCulturalState: StateFlow<VerseAnalysisUiState> = _chapterCulturalState.asStateFlow()

    private val _aiChatState = MutableStateFlow(AiChatUiState())
    val aiChatState: StateFlow<AiChatUiState> = _aiChatState.asStateFlow()

    val oldTestamentCount: Int = BibleCatalog.otBooksCount
    val newTestamentCount: Int = BibleCatalog.ntBooksCount
    val otChaptersCount: Int = BibleCatalog.otChaptersCount
    val ntChaptersCount: Int = BibleCatalog.ntChaptersCount
    val totalChaptersCount: Int = BibleCatalog.TOTAL_CHAPTERS

    private var searchJob: Job? = null
    private var verseAnalysisJob: Job? = null
    private var chapterCulturalJob: Job? = null
    private var aiChatJob: Job? = null
    private var audioJob: Job? = null
    private var nextMessageId = 1L
    private val lexiconPtCache = ConcurrentHashMap<String, LexiconEntryPtBr>()
    private val chapterCulturalCache = ConcurrentHashMap<String, String>()

    init {
        viewModelScope.launch {
            _totalVersesCount.value = repository.warmupFullBible()
        }
        viewModelScope.launch {
            combine(markersByVerseId, _bookmarksFilter) { markers, filter ->
                markers.values.sortedByDescending { it.updatedAt } to filter
            }.collect { (sortedMarkers, filter) ->
                val resolved = sortedMarkers.mapNotNull { marker ->
                    val pair = repository.resolveVerseWithPassage(marker.verseId) ?: return@mapNotNull null
                    if (filter != null && pair.first.testament != filter) return@mapNotNull null
                    BookmarkedEntry(pair.first, pair.second, marker)
                }
                _bookmarkedEntries.value = resolved
            }
        }
    }

    fun setLibraryFilter(testament: Testament?) {
        _selectedLibraryFilter.value = testament
    }

    fun setBookmarksFilter(testament: Testament?) {
        _bookmarksFilter.value = testament
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        searchJob?.cancel()
        val trimmed = query.trim()
        if (trimmed.length < 2) {
            _searchResults.value = emptyList()
            _searchTotalMatches.value = 0
            _isSearching.value = false
            return
        }
        searchJob = viewModelScope.launch {
            _isSearching.value = true
            delay(220)
            val result = repository.searchFullBible(trimmed)
            _searchResults.value = result.hits
            _searchTotalMatches.value = result.totalMatches
            _isSearching.value = false
        }
    }

    fun analyzeVerse(
        passage: Passage,
        verse: Verse,
        focus: VerseAnalysisFocus = _verseAnalysisFocus.value
    ) {
        verseAnalysisJob?.cancel()
        _verseAnalysisFocus.value = focus
        _verseAnalysisState.value = VerseAnalysisUiState.Loading

        verseAnalysisJob = viewModelScope.launch {
            try {
                val fullText = geminiStudyService.analyzeVerseStream(
                    passage = passage,
                    verse = verse,
                    focus = focus,
                    onResetToLoading = {
                        _verseAnalysisState.value = VerseAnalysisUiState.Loading
                    },
                    onAccumulatedText = { accumulated ->
                        _verseAnalysisState.value = VerseAnalysisUiState.Streaming(accumulated)
                    }
                )
                if (fullText.isNotBlank()) {
                    _verseAnalysisState.value = VerseAnalysisUiState.Success(fullText)
                } else {
                    _verseAnalysisState.value = VerseAnalysisUiState.Error(
                        "O modelo retornou uma resposta vazia. Tente novamente."
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(AI_TAG, "Verse analysis timed out after fallback attempt", e)
                _verseAnalysisState.value = VerseAnalysisUiState.Error(
                    "A análise excedeu o tempo limite. Verifique sua conexão e tente novamente."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(AI_TAG, "Verse analysis failed", e)
                _verseAnalysisState.value = VerseAnalysisUiState.Error(
                    e.localizedMessage ?: "Não foi possível concluir a análise com IA."
                )
            }
        }
    }

    fun clearVerseAnalysis() {
        verseAnalysisJob?.cancel()
        _verseAnalysisState.value = VerseAnalysisUiState.Idle
    }

    fun analyzeChapterCulturalContext(passage: Passage, forceRefresh: Boolean = false) {
        chapterCulturalJob?.cancel()
        if (!forceRefresh) {
            chapterCulturalCache[passage.id]?.let { cached ->
                _chapterCulturalState.value = VerseAnalysisUiState.Success(cached)
                return
            }
        }
        _chapterCulturalState.value = VerseAnalysisUiState.Loading
        chapterCulturalJob = viewModelScope.launch {
            try {
                val fullText = geminiStudyService.analyzeChapterCulturalContextStream(
                    passage = passage,
                    onResetToLoading = {
                        _chapterCulturalState.value = VerseAnalysisUiState.Loading
                    },
                    onAccumulatedText = { accumulated ->
                        _chapterCulturalState.value = VerseAnalysisUiState.Streaming(accumulated)
                    }
                )
                if (fullText.isNotBlank()) {
                    chapterCulturalCache[passage.id] = fullText
                    _chapterCulturalState.value = VerseAnalysisUiState.Success(fullText)
                } else {
                    _chapterCulturalState.value = VerseAnalysisUiState.Error(
                        "O modelo retornou uma resposta vazia. Tente novamente."
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(AI_TAG, "Chapter cultural context timed out", e)
                _chapterCulturalState.value = VerseAnalysisUiState.Error(
                    "A análise cultural excedeu o tempo limite. Tente novamente."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(AI_TAG, "Chapter cultural context failed", e)
                _chapterCulturalState.value = VerseAnalysisUiState.Error(
                    e.localizedMessage ?: "Não foi possível carregar o contexto cultural deste capítulo."
                )
            }
        }
    }

    fun clearChapterCulturalContext() {
        chapterCulturalJob?.cancel()
        _chapterCulturalState.value = VerseAnalysisUiState.Idle
    }

    fun sendAiChatMessage(rawPrompt: String) {
        val prompt = rawPrompt.trim()
        if (prompt.isEmpty() || _aiChatState.value.isLoading || _aiChatState.value.isStreaming) {
            return
        }

        val completedHistory = _aiChatState.value.messages
            .filter { !it.isStreaming && it.text.isNotBlank() }
            .map { msg ->
                AiChatTurn(
                    role = if (msg.isUser) "user" else "model",
                    text = msg.text
                )
            }

        val userMsg = AiChatMessage(
            id = nextMessageId++,
            isUser = true,
            text = prompt
        )
        val assistantMsgId = nextMessageId++

        _aiChatState.update { state ->
            state.copy(
                messages = state.messages + userMsg,
                isLoading = true,
                isStreaming = false,
                errorMessage = null,
                lastFailedPrompt = null
            )
        }

        aiChatJob?.cancel()
        aiChatJob = viewModelScope.launch {
            try {
                val replyText = geminiStudyService.sendChatTurnStream(
                    history = completedHistory,
                    userMessage = prompt,
                    onResetToLoading = {
                        _aiChatState.update { state ->
                            state.copy(
                                messages = state.messages.filterNot { it.id == assistantMsgId },
                                isLoading = true,
                                isStreaming = false
                            )
                        }
                    },
                    onAccumulatedText = { accumulated ->
                        _aiChatState.update { state ->
                            val hasAssistant = state.messages.any { it.id == assistantMsgId }
                            val updatedMessages = if (hasAssistant) {
                                state.messages.map { msg ->
                                    if (msg.id == assistantMsgId) {
                                        msg.copy(text = accumulated, isStreaming = true)
                                    } else {
                                        msg
                                    }
                                }
                            } else {
                                state.messages + AiChatMessage(
                                    id = assistantMsgId,
                                    isUser = false,
                                    text = accumulated,
                                    isStreaming = true
                                )
                            }
                            state.copy(
                                messages = updatedMessages,
                                isLoading = false,
                                isStreaming = true
                            )
                        }
                    }
                )

                if (replyText.isNotBlank()) {
                    _aiChatState.update { state ->
                        val hasAssistant = state.messages.any { it.id == assistantMsgId }
                        val finalized = if (hasAssistant) {
                            state.messages.map { msg ->
                                if (msg.id == assistantMsgId) {
                                    msg.copy(text = replyText, isStreaming = false)
                                } else {
                                    msg
                                }
                            }
                        } else {
                            state.messages + AiChatMessage(
                                id = assistantMsgId,
                                isUser = false,
                                text = replyText,
                                isStreaming = false
                            )
                        }
                        state.copy(
                            messages = finalized,
                            isLoading = false,
                            isStreaming = false,
                            errorMessage = null,
                            lastFailedPrompt = null
                        )
                    }
                } else {
                    _aiChatState.update { state ->
                        state.copy(
                            messages = state.messages.filterNot { it.id == assistantMsgId },
                            isLoading = false,
                            isStreaming = false,
                            errorMessage = "O modelo retornou uma resposta vazia. Tente novamente.",
                            lastFailedPrompt = prompt
                        )
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(AI_TAG, "AI chat timed out after fallback attempt", e)
                _aiChatState.update { state ->
                    state.copy(
                        messages = state.messages.filterNot { it.id == assistantMsgId },
                        isLoading = false,
                        isStreaming = false,
                        errorMessage = "A resposta excedeu o tempo limite. Tente novamente.",
                        lastFailedPrompt = prompt
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(AI_TAG, "AI chat generation failed", e)
                _aiChatState.update { state ->
                    state.copy(
                        messages = state.messages.filterNot { it.id == assistantMsgId },
                        isLoading = false,
                        isStreaming = false,
                        errorMessage = e.localizedMessage ?: "Falha ao consultar o Gemini.",
                        lastFailedPrompt = prompt
                    )
                }
            }
        }
    }

    fun retryLastAiChatMessage() {
        val failedPrompt = _aiChatState.value.lastFailedPrompt ?: return
        // Remove the trailing duplicate user message before retrying
        _aiChatState.update { state ->
            val trimmedMessages = if (state.messages.lastOrNull()?.let { it.isUser && it.text == failedPrompt } == true) {
                state.messages.dropLast(1)
            } else {
                state.messages
            }
            state.copy(
                messages = trimmedMessages,
                errorMessage = null,
                lastFailedPrompt = null
            )
        }
        sendAiChatMessage(failedPrompt)
    }

    fun clearAiChat() {
        aiChatJob?.cancel()
        _aiChatState.value = AiChatUiState()
    }

    fun markPassageOpened(passageId: String) {
        viewModelScope.launch {
            repository.setLastPassageId(passageId)
        }
    }

    fun getPassage(passageId: String): Passage? = repository.getPassage(passageId)

    suspend fun loadFullChapter(passageId: String): Passage? = repository.loadFullChapter(passageId)

    suspend fun fetchLexiconEntryPtBr(
        word: InterlinearWord,
        testament: Testament
    ): Result<LexiconEntryPtBr> {
        val cacheKey = "${word.strongCode.trim().uppercase()}:${word.original.trim()}"
        lexiconPtCache[cacheKey]?.let { return Result.success(it) }

        return try {
            val rawRef = if (Regex("^[HG]\\d{1,4}$").matches(word.strongCode.trim().uppercase())) {
                withTimeoutOrNull(4_000L) {
                    repository.fetchStrongDefinition(word.strongCode)
                }
            } else {
                null
            }
            val entry = geminiStudyService.lookupLexiconPtBr(
                word = word,
                testament = testament,
                rawReferenceEn = rawRef
            )
            lexiconPtCache[cacheKey] = entry
            Result.success(entry)
        } catch (e: TimeoutCancellationException) {
            Log.e(AI_TAG, "Lexicon PT-BR lookup timed out for ${word.strongCode}", e)
            Result.failure(
                IllegalStateException("A consulta lexical excedeu o tempo limite. Tente novamente.")
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(AI_TAG, "Lexicon PT-BR lookup failed for ${word.strongCode}", e)
            Result.failure(
                IllegalStateException(
                    e.localizedMessage ?: "Não foi possível consultar o léxico em Português (BR)."
                )
            )
        }
    }

    fun getAdjacentPassageIds(passageId: String): Pair<String?, String?> =
        repository.getAdjacentPassageIds(passageId)

    fun toggleBookmark(verseId: String) {
        viewModelScope.launch {
            repository.toggleBookmark(verseId)
        }
    }

    fun setHighlight(verseId: String, color: HighlightColor) {
        viewModelScope.launch {
            repository.setHighlight(verseId, color)
        }
    }

    fun removeMarker(verseId: String) {
        viewModelScope.launch {
            repository.removeMarker(verseId)
        }
    }

    fun setThemeMode(mode: ReaderThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun setDisplayMode(mode: DisplayMode) {
        viewModelScope.launch { repository.setDisplayMode(mode) }
    }

    fun setFontScale(scale: Float) {
        viewModelScope.launch { repository.setFontScale(scale) }
    }

    fun setShowOriginalScript(show: Boolean) {
        viewModelScope.launch { repository.setShowOriginalScript(show) }
    }

    fun setShowStudyNotes(show: Boolean) {
        viewModelScope.launch { repository.setShowStudyNotes(show) }
    }

    fun setHebrewPronunciation(style: HebrewPronunciationStyle) {
        viewModelScope.launch { repository.setHebrewPronunciation(style) }
    }

    fun setGreekPronunciation(style: GreekPronunciationStyle) {
        viewModelScope.launch { repository.setGreekPronunciation(style) }
    }

    fun setPronunciationTextMode(mode: PronunciationTextMode) {
        viewModelScope.launch { repository.setPronunciationTextMode(mode) }
    }

    fun setVoiceEngineMode(mode: VoiceEngineMode) {
        viewModelScope.launch { repository.setVoiceEngineMode(mode) }
    }

    fun setSpeechRate(rate: Float) {
        viewModelScope.launch { repository.setSpeechRate(rate) }
    }

    fun cycleSpeechRate() {
        val current = settings.value.speechRate
        val next = when {
            current < 0.9f -> 1.0f
            current < 1.15f -> 1.25f
            else -> 0.75f
        }
        setSpeechRate(next)
        val active = audioState.value
        if ((active.status == AudioStatus.PLAYING || active.status == AudioStatus.LOADING) && active.lastRequest != null) {
            playSpeechRequest(active.lastRequest.copy(speechRate = next), allowToggleOff = false)
        }
    }

    fun speakVerseOriginal(passage: Passage, verse: Verse) {
        val s = settings.value
        val targetId = "verse:${verse.id}:orig"
        val phonetic = PhoneticPronunciationEngine.pronounce(
            originalText = verse.originalText,
            testament = passage.testament,
            hebrewStyle = s.hebrewPronunciation,
            greekStyle = s.greekPronunciation
        )
        val langLabel = if (passage.testament == Testament.OLD) "Hebraico" else "Grego"
        playSpeechRequest(
            SpeechRequest(
                targetId = targetId,
                title = "${passage.bookNamePt} ${passage.chapter}:${verse.number} · $langLabel",
                language = if (passage.testament == Testament.OLD) {
                    SpeechLanguage.ORIGINAL_HEBREW
                } else {
                    SpeechLanguage.ORIGINAL_GREEK
                },
                originalText = verse.originalText,
                phoneticPtText = phonetic,
                portugueseText = verse.ptBrText,
                hebrewStyle = s.hebrewPronunciation,
                greekStyle = s.greekPronunciation,
                speechRate = s.speechRate,
                voiceEngineMode = s.voiceEngineMode
            )
        )
    }

    fun speakVersePortuguese(passage: Passage, verse: Verse) {
        val s = settings.value
        val targetId = "verse:${verse.id}:pt"
        playSpeechRequest(
            SpeechRequest(
                targetId = targetId,
                title = "${passage.bookNamePt} ${passage.chapter}:${verse.number} · PT-BR",
                language = SpeechLanguage.PORTUGUESE_BR,
                originalText = verse.originalText,
                phoneticPtText = "",
                portugueseText = verse.ptBrText,
                hebrewStyle = s.hebrewPronunciation,
                greekStyle = s.greekPronunciation,
                speechRate = s.speechRate,
                voiceEngineMode = s.voiceEngineMode
            )
        )
    }

    fun speakWord(word: InterlinearWord, testament: Testament, slowMode: Boolean = false) {
        val s = settings.value
        val suffix = if (slowMode) "slow" else "norm"
        val targetId = "word:${word.strongCode}:${word.original}:$suffix"
        val phonetic = PhoneticPronunciationEngine.pronounce(
            originalText = word.original,
            testament = testament,
            hebrewStyle = s.hebrewPronunciation,
            greekStyle = s.greekPronunciation
        )
        playSpeechRequest(
            SpeechRequest(
                targetId = targetId,
                title = "${word.original} (${phonetic.ifBlank { word.transliteration }})",
                language = if (testament == Testament.OLD) {
                    SpeechLanguage.ORIGINAL_HEBREW
                } else {
                    SpeechLanguage.ORIGINAL_GREEK
                },
                originalText = word.original,
                phoneticPtText = phonetic,
                hebrewStyle = s.hebrewPronunciation,
                greekStyle = s.greekPronunciation,
                speechRate = if (slowMode) 0.72f else s.speechRate,
                voiceEngineMode = s.voiceEngineMode
            )
        )
    }

    fun speakAlphabetEntry(entry: AlphabetEntry, testament: Testament) {
        val s = settings.value
        val targetId = "letter:${testament.shortLabel}:${entry.name}"
        val phonetic = PhoneticPronunciationEngine.pronounce(
            originalText = entry.exampleOriginal,
            testament = testament,
            hebrewStyle = s.hebrewPronunciation,
            greekStyle = s.greekPronunciation
        )
        playSpeechRequest(
            SpeechRequest(
                targetId = targetId,
                title = "${entry.name} · ${entry.exampleOriginal}",
                language = if (testament == Testament.OLD) {
                    SpeechLanguage.ORIGINAL_HEBREW
                } else {
                    SpeechLanguage.ORIGINAL_GREEK
                },
                originalText = entry.exampleOriginal,
                phoneticPtText = phonetic.ifBlank { entry.exampleTranslit },
                hebrewStyle = s.hebrewPronunciation,
                greekStyle = s.greekPronunciation,
                speechRate = 0.85f,
                voiceEngineMode = s.voiceEngineMode
            )
        )
    }

    fun retryLastAudio() {
        val last = audioState.value.lastRequest ?: return
        val s = settings.value
        playSpeechRequest(
            last.copy(
                speechRate = s.speechRate,
                voiceEngineMode = s.voiceEngineMode,
                hebrewStyle = s.hebrewPronunciation,
                greekStyle = s.greekPronunciation
            ),
            allowToggleOff = false
        )
    }

    fun stopAudio() {
        audioJob?.cancel()
        audioPlayer.stop()
    }

    private fun playSpeechRequest(request: SpeechRequest, allowToggleOff: Boolean = true) {
        val current = audioState.value
        if (allowToggleOff &&
            current.targetId == request.targetId &&
            (current.status == AudioStatus.PLAYING || current.status == AudioStatus.LOADING)
        ) {
            stopAudio()
            return
        }
        audioJob?.cancel()
        audioJob = viewModelScope.launch {
            audioPlayer.speak(request)
        }
    }

    override fun onCleared() {
        super.onCleared()
        audioJob?.cancel()
        audioPlayer.release()
    }
}

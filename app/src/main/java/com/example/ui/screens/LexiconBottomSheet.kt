package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.SlowMotionVideo
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.PhoneticPronunciationEngine
import com.example.data.local.ReaderSettings
import com.example.data.model.InterlinearWord
import com.example.data.model.Testament
import com.example.data.remote.AudioPlaybackState
import com.example.data.remote.AudioStatus
import com.example.data.remote.LexiconEntryPtBr
import com.example.ui.components.PhoneticGuideText
import com.example.ui.components.testamentAccentColor
import com.example.ui.components.testamentContainerColor
import com.example.ui.components.testamentOnContainerColor
import com.example.ui.theme.GreekScriptFamily
import com.example.ui.theme.HebrewScriptFamily
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LexiconBottomSheet(
    word: InterlinearWord,
    testament: Testament,
    settings: ReaderSettings = ReaderSettings(),
    audioState: AudioPlaybackState = AudioPlaybackState(),
    onSpeakWord: (InterlinearWord, Boolean) -> Unit = { _, _ -> },
    onFetchLexiconPtBr: (suspend (InterlinearWord, Testament) -> Result<LexiconEntryPtBr>)? = null,
    onDismiss: () -> Unit,
    onCopied: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val accent = testamentAccentColor(testament)
    val container = testamentContainerColor(testament)
    val onContainer = testamentOnContainerColor(testament)
    val clipboard = LocalClipboardManager.current
    val scope = rememberCoroutineScope()

    val phoneticPt = remember(word.original, testament, settings.hebrewPronunciation, settings.greekPronunciation) {
        PhoneticPronunciationEngine.pronounce(
            originalText = word.original,
            testament = testament,
            hebrewStyle = settings.hebrewPronunciation,
            greekStyle = settings.greekPronunciation
        )
    }
    val traditionLabel = if (testament == Testament.OLD) {
        settings.hebrewPronunciation.label
    } else {
        settings.greekPronunciation.label
    }

    val normTargetId = "word:${word.strongCode}:${word.original}:norm"
    val slowTargetId = "word:${word.strongCode}:${word.original}:slow"
    val isNormLoading = audioState.targetId == normTargetId && audioState.status == AudioStatus.LOADING
    val isNormPlaying = audioState.targetId == normTargetId && audioState.status == AudioStatus.PLAYING
    val isSlowLoading = audioState.targetId == slowTargetId && audioState.status == AudioStatus.LOADING
    val isSlowPlaying = audioState.targetId == slowTargetId && audioState.status == AudioStatus.PLAYING

    var lexiconEntry by remember(word.strongCode, word.original) { mutableStateOf<LexiconEntryPtBr?>(null) }
    var isLoadingDef by remember(word.strongCode, word.original) { mutableStateOf(false) }
    var defError by remember(word.strongCode, word.original) { mutableStateOf<String?>(null) }
    val canFetchOnline = onFetchLexiconPtBr != null &&
        (Regex("^[HG]\\d{1,4}$").matches(word.strongCode.trim().uppercase()) || word.original.isNotBlank())

    val needsAutoLookup = remember(word.strongCode, word.ptGloss, word.rootMeaning) {
        word.ptGloss.equals(word.strongCode, ignoreCase = true) ||
            word.rootMeaning.contains("Definição completa de", ignoreCase = true) ||
            word.rootMeaning.contains("Consultar léxico", ignoreCase = true)
    }

    val triggerLookup: () -> Unit = {
        if (!isLoadingDef && onFetchLexiconPtBr != null) {
            isLoadingDef = true
            defError = null
            scope.launch {
                val result = onFetchLexiconPtBr(word, testament)
                isLoadingDef = false
                result.onSuccess { entry ->
                    lexiconEntry = entry
                    defError = null
                }.onFailure { err ->
                    defError = err.message ?: "Não foi possível consultar o léxico em Português (BR)."
                }
            }
        }
    }

    LaunchedEffect(word.strongCode, word.original, needsAutoLookup, canFetchOnline) {
        if (needsAutoLookup && canFetchOnline && lexiconEntry == null && !isLoadingDef) {
            isLoadingDef = true
            defError = null
            val result = onFetchLexiconPtBr?.invoke(word, testament)
            isLoadingDef = false
            result?.onSuccess { entry ->
                lexiconEntry = entry
                defError = null
            }?.onFailure { err ->
                defError = err.message ?: "Não foi possível consultar o léxico em Português (BR)."
            }
        }
    }

    val displayGloss = lexiconEntry?.glossPt?.ifBlank { null }
        ?: if (isLoadingDef && word.ptGloss.equals(word.strongCode, ignoreCase = true)) {
            "Carregando tradução (PT-BR)…"
        } else {
            word.ptGloss
        }
    val displayMorphology = lexiconEntry?.morphologyPt?.ifBlank { null } ?: word.morphology
    val displayDefinition = lexiconEntry?.let { entry ->
        buildString {
            if (entry.lemma.isNotBlank()) {
                append("Lema: ${entry.lemma}\n\n")
            }
            append(entry.definitionPt)
            if (entry.usageNotePt.isNotBlank()) {
                append("\n\nUso bíblico: ${entry.usageNotePt}")
            }
        }
    } ?: word.rootMeaning

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .navigationBarsPadding()
                .padding(bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = container,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(0.5.dp, accent.copy(alpha = 0.3f))
                ) {
                    Text(
                        text = if (testament == Testament.OLD) "Hebraico Bíblico" else "Grego Koinê",
                        style = MaterialTheme.typography.labelMedium,
                        color = onContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "Strong ${word.strongCode}",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            CompositionLocalProvider(
                LocalLayoutDirection provides if (testament == Testament.OLD) {
                    LayoutDirection.Rtl
                } else {
                    LayoutDirection.Ltr
                }
            ) {
                Text(
                    text = word.original,
                    fontFamily = if (testament == Testament.OLD) HebrewScriptFamily else GreekScriptFamily,
                    fontSize = if (testament == Testament.OLD) 44.sp else 36.sp,
                    fontWeight = FontWeight.Normal,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = word.transliteration,
                fontFamily = GreekScriptFamily,
                fontStyle = FontStyle.Italic,
                fontSize = 19.sp,
                color = accent,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "“$displayGloss”",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            // Guided PT-BR Pronunciation Card + Voice Buttons
            if (phoneticPt.isNotBlank()) {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lexicon_phonetic_card"),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(0.75.dp, accent.copy(alpha = 0.3f))
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.RecordVoiceOver,
                                contentDescription = null,
                                tint = accent,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "PRONÚNCIA (PT-BR) · ${traditionLabel.uppercase()}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    letterSpacing = 0.6.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        PhoneticGuideText(
                            phoneticText = phoneticPt,
                            accentColor = accent,
                            fontSize = 19.sp,
                            lineHeight = 25.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { onSpeakWord(word, false) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("lexicon_listen_normal"),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                when {
                                    isNormLoading -> {
                                        CircularProgressIndicator(
                                            color = MaterialTheme.colorScheme.onPrimary,
                                            strokeWidth = 2.dp,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }

                                    isNormPlaying -> {
                                        Icon(
                                            imageVector = Icons.Filled.Stop,
                                            contentDescription = "Parar áudio",
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }

                                    else -> {
                                        Icon(
                                            imageVector = Icons.Outlined.VolumeUp,
                                            contentDescription = "Ouvir palavra",
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (isNormPlaying) "Parar" else "Ouvir")
                            }

                            OutlinedButton(
                                onClick = { onSpeakWord(word, true) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("lexicon_listen_slow"),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                when {
                                    isSlowLoading -> {
                                        CircularProgressIndicator(
                                            strokeWidth = 2.dp,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }

                                    isSlowPlaying -> {
                                        Icon(
                                            imageVector = Icons.Filled.Stop,
                                            contentDescription = "Parar áudio lento",
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }

                                    else -> {
                                        Icon(
                                            imageVector = Icons.Outlined.SlowMotionVideo,
                                            contentDescription = "Ouvir devagar",
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (isSlowPlaying) "Parar" else "Lento 0,75x")
                            }
                        }

                        if (audioState.status == AudioStatus.ERROR &&
                            (audioState.targetId == normTargetId || audioState.targetId == slowTargetId) &&
                            !audioState.errorMessage.isNullOrBlank()
                        ) {
                            Text(
                                text = audioState.errorMessage,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(16.dp))

            LexiconDetailCard(
                icon = Icons.Outlined.Translate,
                label = "Morfologia e Origem",
                value = displayMorphology,
                accentColor = accent
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (isLoadingDef && lexiconEntry == null) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp,
                            color = accent
                        )
                        Text(
                            text = "Consultando léxico BDB/Thayer em Português (BR)…",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LexiconDetailCard(
                    icon = Icons.Outlined.AutoStories,
                    label = if (lexiconEntry != null) {
                        "Léxico Strong · BDB/Thayer (Português BR)"
                    } else {
                        "Raiz e Significado Exegético"
                    },
                    value = displayDefinition,
                    accentColor = accent
                )
            }

            if (defError != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = defError ?: "",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center
                )
            }

            if (canFetchOnline && lexiconEntry == null && !isLoadingDef) {
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = triggerLookup,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("lookup_strong_online_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoStories,
                        contentDescription = "Consultar léxico em Português",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        if (defError != null) {
                            "Tentar novamente (Português BR)"
                        } else {
                            "Consultar léxico completo (Português BR)"
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            FilledTonalButton(
                onClick = {
                    val formatted = "${word.original} (${word.transliteration} · Pronúncia: $phoneticPt) — $displayGloss [${word.strongCode}]\n$displayMorphology:\n$displayDefinition"
                    clipboard.setText(AnnotatedString(formatted))
                    onCopied()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("copy_lexicon_button"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.ContentCopy,
                    contentDescription = "Copiar ficha lexical",
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Copiar termo e análise")
            }
        }
    }
}

@Composable
private fun LexiconDetailCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    accentColor: androidx.compose.ui.graphics.Color
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accentColor,
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(18.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

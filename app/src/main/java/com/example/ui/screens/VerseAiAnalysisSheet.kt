package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.Passage
import com.example.data.model.Testament
import com.example.data.model.Verse
import com.example.data.remote.VerseAnalysisFocus
import com.example.ui.VerseAnalysisUiState
import com.example.ui.components.AiFormattedText
import com.example.ui.components.TestamentBadge
import com.example.ui.components.testamentAccentColor
import com.example.ui.theme.EditorialSerifFamily
import com.example.ui.theme.GreekScriptFamily
import com.example.ui.theme.HebrewScriptFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VerseAiAnalysisSheet(
    passage: Passage,
    verse: Verse,
    selectedFocus: VerseAnalysisFocus,
    analysisState: VerseAnalysisUiState,
    onSelectFocus: (VerseAnalysisFocus) -> Unit,
    onRetry: () -> Unit,
    onDismiss: () -> Unit,
    onCopied: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val accent = testamentAccentColor(passage.testament)
    val clipboard = LocalClipboardManager.current

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 620.dp)
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "${stringResource(R.string.ai_verse_analysis_title)} · ${passage.bookNamePt} ${passage.chapter}:${verse.number}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                val copyableText = when (analysisState) {
                    is VerseAnalysisUiState.Success -> analysisState.text
                    is VerseAnalysisUiState.Streaming -> analysisState.text
                    else -> null
                }
                if (!copyableText.isNullOrBlank()) {
                    IconButton(
                        onClick = {
                            val header = "${passage.bookNamePt} ${passage.chapter}:${verse.number} (${selectedFocus.label})\n\n"
                            clipboard.setText(AnnotatedString(header + copyableText))
                            onCopied()
                        },
                        modifier = Modifier.testTag("copy_ai_analysis_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ContentCopy,
                            contentDescription = "Copiar análise",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Focus mode chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                VerseAnalysisFocus.entries.forEach { focus ->
                    val chipLabel = if (focus == VerseAnalysisFocus.CULTURAL_HISTORICAL) {
                        if (passage.testament == Testament.OLD) {
                            "Cultura Judaica"
                        } else {
                            "Judaica · Grega · Romana"
                        }
                    } else {
                        focus.label
                    }
                    FilterChip(
                        selected = selectedFocus == focus,
                        onClick = { onSelectFocus(focus) },
                        label = {
                            Text(
                                text = chipLabel,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        modifier = Modifier.testTag("ai_focus_chip_${focus.name.lowercase()}")
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Compact verse excerpt card
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        TestamentBadge(testament = passage.testament, compact = true)
                        if (verse.originalText.isNotBlank()) {
                            CompositionLocalProvider(
                                LocalLayoutDirection provides if (passage.testament == Testament.OLD) {
                                    LayoutDirection.Rtl
                                } else {
                                    LayoutDirection.Ltr
                                }
                            ) {
                                Text(
                                    text = verse.originalText,
                                    fontFamily = if (passage.testament == Testament.OLD) {
                                        HebrewScriptFamily
                                    } else {
                                        GreekScriptFamily
                                    },
                                    fontSize = if (passage.testament == Testament.OLD) 20.sp else 16.sp,
                                    lineHeight = if (passage.testament == Testament.OLD) 30.sp else 24.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                        if (verse.transliteration.isNotBlank()) {
                            Text(
                                text = verse.transliteration,
                                fontFamily = GreekScriptFamily,
                                fontStyle = FontStyle.Italic,
                                fontSize = 13.5.sp,
                                color = accent
                            )
                        }
                        Text(
                            text = "“${verse.ptBrText}”",
                            fontFamily = EditorialSerifFamily,
                            fontSize = 14.5.sp,
                            lineHeight = 21.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                when (analysisState) {
                    VerseAnalysisUiState.Idle,
                    VerseAnalysisUiState.Loading -> {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(
                                color = accent,
                                strokeWidth = 2.5.dp,
                                modifier = Modifier.size(32.dp)
                            )
                            Text(
                                text = "Preparando ${selectedFocus.label.lowercase()}…",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            val focusSubtitle = if (selectedFocus == VerseAnalysisFocus.CULTURAL_HISTORICAL) {
                                if (passage.testament == Testament.OLD) {
                                    "Costumes judaicos, aliança, festas, Torá e vida cotidiana no Antigo Testamento"
                                } else {
                                    "Cultura judaica (2º Templo), mundo grego helenístico e contexto romano imperial"
                                }
                            } else {
                                selectedFocus.subtitle
                            }
                            Text(
                                text = focusSubtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    is VerseAnalysisUiState.Streaming -> {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            LinearProgressIndicator(
                                color = accent,
                                modifier = Modifier.fillMaxWidth()
                            )
                            AiFormattedText(
                                markdown = analysisState.text,
                                accentColor = accent
                            )
                        }
                    }

                    is VerseAnalysisUiState.Success -> {
                        AiFormattedText(
                            markdown = analysisState.text,
                            accentColor = accent,
                            modifier = Modifier.testTag("ai_verse_analysis_content")
                        )
                    }

                    is VerseAnalysisUiState.Error -> {
                        Surface(
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("ai_verse_analysis_error")
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.ErrorOutline,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onErrorContainer,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = "Não foi possível gerar a análise",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                }
                                Text(
                                    text = analysisState.message,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                                Button(
                                    onClick = onRetry,
                                    modifier = Modifier.testTag("ai_verse_analysis_retry")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Refresh,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(stringResource(R.string.ai_study_retry))
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

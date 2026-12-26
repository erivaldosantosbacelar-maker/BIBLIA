package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.GraphicEq
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.remote.AudioPlaybackState
import com.example.data.remote.AudioStatus

/**
 * Renders PT-BR syllabic phonetic pronunciation guides (e.g. "be-re-SHIT ba-RÁ")
 * with stressed syllables emphasized in SemiBold and the testament accent color.
 */
@Composable
fun PhoneticGuideText(
    phoneticText: String,
    accentColor: Color,
    fontSize: TextUnit = 14.5.sp,
    lineHeight: TextUnit = 21.sp,
    modifier: Modifier = Modifier
) {
    val baseColor = MaterialTheme.colorScheme.onSurface
    val styled = remember(phoneticText, accentColor, baseColor) {
        buildPhoneticAnnotatedString(phoneticText, accentColor, baseColor)
    }
    Text(
        text = styled,
        style = MaterialTheme.typography.bodyMedium.copy(
            fontSize = fontSize,
            lineHeight = lineHeight,
            letterSpacing = 0.2.sp
        ),
        modifier = modifier
    )
}

private fun buildPhoneticAnnotatedString(
    text: String,
    accentColor: Color,
    baseColor: Color
): AnnotatedString = buildAnnotatedString {
    val words = text.split(" ")
    words.forEachIndexed { wIdx, word ->
        if (wIdx > 0) append(" ")
        val syllables = word.split("-")
        syllables.forEachIndexed { sIdx, syl ->
            if (sIdx > 0) {
                withStyle(SpanStyle(color = baseColor.copy(alpha = 0.45f))) {
                    append("·")
                }
            }
            val letters = syl.filter { it.isLetter() }
            val isStressed = letters.isNotEmpty() && letters.all { it.isUpperCase() }
            if (isStressed) {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = accentColor)) {
                    append(syl)
                }
            } else {
                withStyle(SpanStyle(fontWeight = FontWeight.Normal, color = baseColor)) {
                    append(syl)
                }
            }
        }
    }
}

fun formatSpeechRateLabel(rate: Float): String = when {
    rate < 0.9f -> "0,75x"
    rate > 1.15f -> "1,25x"
    else -> "1,0x"
}

@Composable
fun AudioMiniPlayerBar(
    audioState: AudioPlaybackState,
    onCycleSpeed: () -> Unit,
    onRetry: () -> Unit,
    onStop: () -> Unit,
    modifier: Modifier = Modifier
) {
    val visible = audioState.status != AudioStatus.IDLE

    AnimatedVisibility(
        visible = visible,
        enter = expandVertically() + fadeIn(),
        exit = shrinkVertically() + fadeOut(),
        modifier = modifier
    ) {
        val isError = audioState.status == AudioStatus.ERROR
        val containerColor = if (isError) {
            MaterialTheme.colorScheme.errorContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh
        }
        val contentColor = if (isError) {
            MaterialTheme.colorScheme.onErrorContainer
        } else {
            MaterialTheme.colorScheme.onSurface
        }

        Surface(
            color = containerColor,
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
            border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("audio_mini_player")
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                when (audioState.status) {
                    AudioStatus.LOADING -> {
                        CircularProgressIndicator(
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    AudioStatus.PLAYING -> {
                        Icon(
                            imageVector = Icons.Outlined.GraphicEq,
                            contentDescription = "Reproduzindo áudio",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    AudioStatus.ERROR -> {
                        Icon(
                            imageVector = Icons.Outlined.ErrorOutline,
                            contentDescription = "Erro de áudio",
                            tint = contentColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    AudioStatus.IDLE -> Unit
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isError) {
                            audioState.errorMessage ?: "Erro ao reproduzir áudio"
                        } else {
                            audioState.title
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = contentColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    val subtitle = when (audioState.status) {
                        AudioStatus.LOADING -> "Gerando áudio de pronúncia…"
                        AudioStatus.PLAYING -> audioState.activeEngine?.label ?: "Reproduzindo"
                        AudioStatus.ERROR -> audioState.title
                        AudioStatus.IDLE -> ""
                    }
                    if (subtitle.isNotEmpty()) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = contentColor.copy(alpha = 0.78f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                if (isError) {
                    IconButton(
                        onClick = onRetry,
                        modifier = Modifier.testTag("audio_mini_retry")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Refresh,
                            contentDescription = "Tentar novamente",
                            tint = contentColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(
                        onClick = onStop,
                        modifier = Modifier.testTag("audio_mini_close")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Close,
                            contentDescription = "Fechar aviso",
                            tint = contentColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                } else {
                    TextButton(
                        onClick = onCycleSpeed,
                        modifier = Modifier.testTag("audio_mini_speed")
                    ) {
                        Text(
                            text = formatSpeechRateLabel(audioState.speechRate),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                    Spacer(modifier = Modifier.width(2.dp))
                    IconButton(
                        onClick = onStop,
                        modifier = Modifier.testTag("audio_mini_stop")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Stop,
                            contentDescription = "Parar áudio",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }
    }
}

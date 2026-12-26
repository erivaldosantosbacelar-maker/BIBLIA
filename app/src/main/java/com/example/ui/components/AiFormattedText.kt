package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.EditorialSerifFamily

/**
 * Renders structured Gemini study responses (headings, bullet lists, inline bold/italic)
 * using the app's editorial typography without exposing raw Markdown delimiters.
 */
@Composable
fun AiFormattedText(
    markdown: String,
    accentColor: Color = MaterialTheme.colorScheme.primary,
    textColor: Color = MaterialTheme.colorScheme.onSurface,
    modifier: Modifier = Modifier
) {
    val lines = remember(markdown) { markdown.lines() }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        lines.forEach { rawLine ->
            val line = rawLine.trim()
            when {
                line.isEmpty() -> {
                    Spacer(modifier = Modifier.height(2.dp))
                }

                line.startsWith("### ") || line.startsWith("## ") || line.startsWith("# ") -> {
                    val headingText = line.trimStart('#').trim()
                    Text(
                        text = parseInlineFormatting(headingText),
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 0.2.sp
                        ),
                        color = accentColor,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }

                line.startsWith("- ") || line.startsWith("* ") || line.startsWith("• ") -> {
                    val itemText = line.drop(2).trim()
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "•",
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                            color = accentColor
                        )
                        Text(
                            text = parseInlineFormatting(itemText),
                            fontFamily = EditorialSerifFamily,
                            fontSize = 15.sp,
                            lineHeight = 23.sp,
                            color = textColor,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                else -> {
                    Text(
                        text = parseInlineFormatting(line),
                        fontFamily = EditorialSerifFamily,
                        fontSize = 15.5.sp,
                        lineHeight = 24.sp,
                        color = textColor
                    )
                }
            }
        }
    }
}

private fun parseInlineFormatting(text: String): AnnotatedString = buildAnnotatedString {
    var index = 0
    while (index < text.length) {
        val boldStart = text.indexOf("**", index)
        if (boldStart == -1) {
            appendItalics(text.substring(index))
            break
        }
        val boldEnd = text.indexOf("**", boldStart + 2)
        if (boldEnd == -1) {
            appendItalics(text.substring(index))
            break
        }
        if (boldStart > index) {
            appendItalics(text.substring(index, boldStart))
        }
        withStyle(SpanStyle(fontWeight = FontWeight.SemiBold)) {
            append(text.substring(boldStart + 2, boldEnd))
        }
        index = boldEnd + 2
    }
}

private fun AnnotatedString.Builder.appendItalics(segment: String) {
    var idx = 0
    while (idx < segment.length) {
        val start = segment.indexOf('*', idx)
        if (start == -1) {
            append(segment.substring(idx))
            break
        }
        val end = segment.indexOf('*', start + 1)
        if (end == -1 || end == start + 1) {
            append(segment.substring(idx))
            break
        }
        if (start > idx) {
            append(segment.substring(idx, start))
        }
        withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
            append(segment.substring(start + 1, end))
        }
        idx = end + 1
    }
}

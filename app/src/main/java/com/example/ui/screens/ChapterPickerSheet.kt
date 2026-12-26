package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BibleBook
import com.example.data.model.Testament
import com.example.ui.components.TestamentBadge
import com.example.ui.components.testamentAccentColor
import com.example.ui.theme.GreekScriptFamily
import com.example.ui.theme.HebrewScriptFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterPickerSheet(
    book: BibleBook,
    currentChapter: Int?,
    curatedChapters: Set<Int>,
    onSelectChapter: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val accent = testamentAccentColor(book.testament)
    val chapters = remember(book.chapterCount) { (1..book.chapterCount).toList() }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .padding(bottom = 20.dp)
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
                    TestamentBadge(testament = book.testament, compact = true)
                    Text(
                        text = "${book.order.toString().padStart(2, '0')} · ${book.section.label}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = book.nameOriginal,
                    fontFamily = if (book.testament == Testament.OLD) HebrewScriptFamily else GreekScriptFamily,
                    fontSize = if (book.testament == Testament.OLD) 20.sp else 14.sp,
                    color = accent
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = book.namePt,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "${book.translit} · ${book.chapterCount} ${if (book.chapterCount == 1) "capítulo" else "capítulos"}",
                fontFamily = GreekScriptFamily,
                fontStyle = FontStyle.Italic,
                fontSize = 13.5.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (curatedChapters.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .background(accent, CircleShape)
                    )
                    Text(
                        text = "Capítulos com ponto têm notas de estudo e glosas em português",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 54.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false)
                    .heightIn(max = 420.dp)
                    .testTag("chapter_picker_grid"),
                contentPadding = PaddingValues(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items = chapters, key = { it }) { chapter ->
                    val isSelected = chapter == currentChapter
                    val hasCurated = chapter in curatedChapters
                    Surface(
                        onClick = { onSelectChapter(chapter) },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("pick_chapter_${book.order}_$chapter"),
                        shape = RoundedCornerShape(12.dp),
                        color = when {
                            isSelected -> accent
                            hasCurated -> accent.copy(alpha = 0.12f)
                            else -> MaterialTheme.colorScheme.surfaceContainerLow
                        },
                        border = BorderStroke(
                            width = if (isSelected || hasCurated) 1.dp else 0.5.dp,
                            color = if (isSelected || hasCurated) accent.copy(alpha = if (isSelected) 1f else 0.5f)
                            else MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "$chapter",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = if (isSelected || hasCurated) FontWeight.Bold else FontWeight.Medium
                                ),
                                color = if (isSelected) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.onSurface
                            )
                            if (hasCurated && !isSelected) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(5.dp)
                                        .size(6.dp)
                                        .background(accent, CircleShape)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

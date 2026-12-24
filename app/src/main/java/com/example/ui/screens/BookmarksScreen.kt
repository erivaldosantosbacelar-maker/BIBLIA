package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.HighlightColor
import com.example.data.model.Testament
import com.example.ui.BookmarkedEntry
import com.example.ui.components.TestamentBadge
import com.example.ui.components.highlightColorValue
import com.example.ui.components.testamentAccentColor
import com.example.ui.theme.EditorialSerifFamily
import com.example.ui.theme.GreekScriptFamily
import com.example.ui.theme.HebrewScriptFamily

@Composable
fun BookmarksScreen(
    entries: List<BookmarkedEntry>,
    selectedFilter: Testament?,
    onSelectFilter: (Testament?) -> Unit,
    onOpenVerse: (String, String) -> Unit,
    onRemoveMarker: (String) -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "header") {
                Column {
                    Text(
                        text = "MARCADORES E DESTAQUES",
                        style = MaterialTheme.typography.labelSmall.copy(
                            letterSpacing = 1.4.sp,
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "Versículos Salvos",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedFilter == null,
                            onClick = { onSelectFilter(null) },
                            label = { Text("Todos") },
                            modifier = Modifier.testTag("bookmarks_filter_all")
                        )
                        FilterChip(
                            selected = selectedFilter == Testament.OLD,
                            onClick = { onSelectFilter(Testament.OLD) },
                            label = { Text("AT (Hebraico)") },
                            modifier = Modifier.testTag("bookmarks_filter_ot")
                        )
                        FilterChip(
                            selected = selectedFilter == Testament.NEW,
                            onClick = { onSelectFilter(Testament.NEW) },
                            label = { Text("NT (Grego)") },
                            modifier = Modifier.testTag("bookmarks_filter_nt")
                        )
                    }
                }
            }

            if (entries.isEmpty()) {
                item(key = "empty") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 56.dp, horizontal = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.BookmarkBorder,
                            contentDescription = null,
                            modifier = Modifier.size(52.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "Nenhum versículo salvo ainda",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Toque no ícone de marcador ou em uma cor de destaque durante a leitura para guardar seus versículos favoritos aqui.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                items(items = entries, key = { it.verse.id }) { entry ->
                    val accent = testamentAccentColor(entry.passage.testament)
                    val highlight = HighlightColor.fromKey(entry.marker.highlightColor)
                    val stripeColor = highlightColorValue(highlight) ?: accent
                    Surface(
                        onClick = { onOpenVerse(entry.passage.id, entry.verse.id) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("bookmark_item_${entry.verse.id}"),
                        shape = RoundedCornerShape(16.dp),
                        color = highlightColorValue(highlight)?.copy(alpha = 0.09f)
                            ?: MaterialTheme.colorScheme.surface,
                        border = BorderStroke(0.75.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                            Box(
                                modifier = Modifier
                                    .width(4.dp)
                                    .fillMaxHeight()
                                    .background(stripeColor)
                            )
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(start = 14.dp, end = 6.dp, top = 8.dp, bottom = 14.dp)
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
                                        TestamentBadge(testament = entry.passage.testament, compact = true)
                                        Text(
                                            text = "${entry.passage.bookNamePt} ${entry.passage.chapter}:${entry.verse.number}",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = accent
                                        )
                                    }
                                    IconButton(
                                        onClick = { onRemoveMarker(entry.verse.id) },
                                        modifier = Modifier.testTag("remove_marker_${entry.verse.id}")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.DeleteOutline,
                                            contentDescription = "Remover salvo",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                CompositionLocalProvider(
                                    LocalLayoutDirection provides if (entry.passage.testament == Testament.OLD) {
                                        LayoutDirection.Rtl
                                    } else {
                                        LayoutDirection.Ltr
                                    }
                                ) {
                                    Text(
                                        text = entry.verse.originalText,
                                        fontFamily = if (entry.passage.testament == Testament.OLD) {
                                            HebrewScriptFamily
                                        } else {
                                            GreekScriptFamily
                                        },
                                        fontSize = if (entry.passage.testament == Testament.OLD) 19.sp else 15.sp,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(end = 10.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = entry.verse.transliteration,
                                    fontFamily = GreekScriptFamily,
                                    fontStyle = FontStyle.Italic,
                                    fontSize = 13.5.sp,
                                    color = accent,
                                    modifier = Modifier.padding(end = 10.dp)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = entry.verse.ptBrText,
                                    fontFamily = EditorialSerifFamily,
                                    fontSize = 15.5.sp,
                                    lineHeight = 22.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(end = 10.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

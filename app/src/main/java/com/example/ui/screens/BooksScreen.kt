package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.BibleBook
import com.example.data.model.BibleCatalog
import com.example.data.model.CanonSection
import com.example.data.model.Testament
import com.example.ui.components.TestamentBadge
import com.example.ui.components.testamentAccentColor
import com.example.ui.theme.GreekScriptFamily
import com.example.ui.theme.HebrewScriptFamily
import java.text.Normalizer

@Composable
fun BooksScreen(
    allBooks: List<BibleBook>,
    curatedChaptersByBook: Map<Int, Set<Int>>,
    selectedFilter: Testament?,
    lastPassageId: String,
    onSelectFilter: (Testament?) -> Unit,
    onOpenChapter: (Int, Int) -> Unit
) {
    var bookQuery by rememberSaveable { mutableStateOf("") }
    var selectedSection by rememberSaveable { mutableStateOf<CanonSection?>(null) }
    var pickerBook by remember { mutableStateOf<BibleBook?>(null) }

    val lastBookOrder = remember(lastPassageId) {
        BibleCatalog.parseChapterId(lastPassageId)?.first
    }
    val lastChapter = remember(lastPassageId) {
        BibleCatalog.parseChapterId(lastPassageId)?.second
    }

    val availableSections = remember(selectedFilter) {
        if (selectedFilter == null) {
            CanonSection.entries
        } else {
            CanonSection.entries.filter { it.testament == selectedFilter }
        }
    }

    val groupedFiltered = remember(allBooks, selectedFilter, selectedSection, bookQuery) {
        val normQuery = normalizeBookText(bookQuery.trim())
        val base = allBooks.filter { book ->
            val matchesTestament = selectedFilter == null || book.testament == selectedFilter
            val matchesSection = selectedSection == null || book.section == selectedSection
            val matchesQuery = normQuery.isEmpty() ||
                normalizeBookText(book.namePt).contains(normQuery) ||
                normalizeBookText(book.translit).contains(normQuery) ||
                book.nameOriginal.contains(bookQuery.trim(), ignoreCase = true) ||
                book.order.toString() == bookQuery.trim()
            matchesTestament && matchesSection && matchesQuery
        }
        CanonSection.entries.mapNotNull { section ->
            val booksInSection = base.filter { it.section == section }
            if (booksInSection.isEmpty()) null else section to booksInSection
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item(key = "header") {
                Column {
                    Text(
                        text = "BÍBLIA COMPLETA · GÊNESIS A APOCALIPSE",
                        style = MaterialTheme.typography.labelSmall.copy(
                            letterSpacing = 1.2.sp,
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "66 Livros · 1.189 Capítulos",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Toque em qualquer livro para escolher o capítulo. Hebraico (WLCa), Grego (TISCH) e Português (Bíblia Livre) 100% offline.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = bookQuery,
                        onValueChange = { bookQuery = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("books_search_input"),
                        placeholder = {
                            Text("Buscar livro (ex.: Gênesis, Salmos, Apocalipse)...")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = "Buscar livro"
                            )
                        },
                        trailingIcon = {
                            if (bookQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = { bookQuery = "" },
                                    modifier = Modifier.testTag("books_search_clear")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Close,
                                        contentDescription = "Limpar filtro"
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedFilter == null,
                            onClick = {
                                onSelectFilter(null)
                                selectedSection = null
                            },
                            label = { Text("Todos (66)") },
                            modifier = Modifier.testTag("filter_all")
                        )
                        FilterChip(
                            selected = selectedFilter == Testament.OLD,
                            onClick = {
                                onSelectFilter(Testament.OLD)
                                if (selectedSection?.testament == Testament.NEW) {
                                    selectedSection = null
                                }
                            },
                            label = { Text("Hebraico · AT (39)") },
                            modifier = Modifier.testTag("filter_ot")
                        )
                        FilterChip(
                            selected = selectedFilter == Testament.NEW,
                            onClick = {
                                onSelectFilter(Testament.NEW)
                                if (selectedSection?.testament == Testament.OLD) {
                                    selectedSection = null
                                }
                            },
                            label = { Text("Grego · NT (27)") },
                            modifier = Modifier.testTag("filter_nt")
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedSection == null,
                            onClick = { selectedSection = null },
                            label = { Text("Todas seções") },
                            modifier = Modifier.testTag("section_all")
                        )
                        availableSections.forEach { section ->
                            FilterChip(
                                selected = selectedSection == section,
                                onClick = {
                                    selectedSection = if (selectedSection == section) null else section
                                },
                                label = { Text(section.label) },
                                modifier = Modifier.testTag("section_${section.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            if (groupedFiltered.isEmpty()) {
                item(key = "empty_state") {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(0.75.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Nenhum livro encontrado",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Tente outro nome em português, transliteração ou limpe os filtros.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                groupedFiltered.forEach { (section, booksInSection) ->
                    item(key = "section_header_${section.name}") {
                        val sectionAccent = testamentAccentColor(section.testament)
                        val chapterSum = booksInSection.sumOf { it.chapterCount }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp, bottom = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .background(sectionAccent, RoundedCornerShape(50))
                                )
                                Text(
                                    text = section.label.uppercase(),
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        letterSpacing = 1.sp,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = sectionAccent
                                )
                            }
                            Text(
                                text = "${booksInSection.size} ${if (booksInSection.size == 1) "livro" else "livros"} · $chapterSum cap.",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    items(items = booksInSection, key = { it.order }) { book ->
                        val curatedCount = curatedChaptersByBook[book.order]?.size ?: 0
                        BibleBookCard(
                            book = book,
                            curatedCount = curatedCount,
                            isLast = book.order == lastBookOrder,
                            onClick = { pickerBook = book }
                        )
                    }
                }
            }
        }
    }

    pickerBook?.let { book ->
        ChapterPickerSheet(
            book = book,
            currentChapter = if (book.order == lastBookOrder) lastChapter else null,
            curatedChapters = curatedChaptersByBook[book.order].orEmpty(),
            onSelectChapter = { chapter ->
                pickerBook = null
                onOpenChapter(book.order, chapter)
            },
            onDismiss = { pickerBook = null }
        )
    }
}

@Composable
private fun BibleBookCard(
    book: BibleBook,
    curatedCount: Int,
    isLast: Boolean,
    onClick: () -> Unit
) {
    val accent = testamentAccentColor(book.testament)
    val orderLabel = book.order.toString().padStart(2, '0')

    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("book_card_${book.code.lowercase()}"),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (isLast) 1.25.dp else 0.75.dp,
            color = if (isLast) accent else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .fillMaxHeight()
                    .background(accent.copy(alpha = if (isLast) 1f else 0.45f))
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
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
                        Surface(
                            color = accent.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = orderLabel,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold
                                ),
                                color = accent,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        TestamentBadge(testament = book.testament, compact = true)
                        Text(
                            text = book.namePt,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Text(
                        text = book.nameOriginal,
                        fontFamily = if (book.testament == Testament.OLD) {
                            HebrewScriptFamily
                        } else {
                            GreekScriptFamily
                        },
                        fontSize = if (book.testament == Testament.OLD) 18.sp else 13.sp,
                        color = accent,
                        maxLines = 1
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = book.translit,
                        fontFamily = GreekScriptFamily,
                        fontStyle = FontStyle.Italic,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (curatedCount > 0) {
                            Surface(
                                color = accent.copy(alpha = 0.10f),
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = if (curatedCount == 1) "1 estudo" else "$curatedCount estudos",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = if (book.chapterCount == 1) "1 capítulo" else "${book.chapterCount} capítulos",
                            style = MaterialTheme.typography.labelMedium,
                            color = if (isLast) accent else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

private fun normalizeBookText(input: String): String {
    val decomposed = Normalizer.normalize(input.lowercase(), Normalizer.Form.NFD)
    return decomposed.replace("\\p{Mn}+".toRegex(), "")
}

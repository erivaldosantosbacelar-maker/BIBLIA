package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.ReaderSettings
import com.example.data.local.VerseMarkerEntity
import com.example.data.model.BibleCatalog
import com.example.data.model.DisplayMode
import com.example.data.model.HighlightColor
import com.example.data.model.InterlinearWord
import com.example.data.model.Passage
import com.example.data.model.Testament
import com.example.data.model.Verse
import com.example.ui.components.TestamentBadge
import com.example.ui.components.highlightColorValue
import com.example.ui.components.testamentAccentColor
import com.example.ui.components.testamentContainerColor
import com.example.ui.components.testamentOnContainerColor
import com.example.ui.theme.EditorialSerifFamily
import com.example.ui.theme.GreekScriptFamily
import com.example.ui.theme.HebrewScriptFamily
import com.example.ui.theme.ReaderThemeMode
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderScreen(
    passage: Passage,
    focusVerseId: String?,
    previousPassageId: String?,
    nextPassageId: String?,
    curatedChapters: Set<Int> = emptySet(),
    settings: ReaderSettings,
    markers: Map<String, VerseMarkerEntity>,
    onBack: () -> Unit,
    onOpenPassage: (String) -> Unit,
    onOpenAlphabetGuide: (Testament) -> Unit,
    onFetchStrongDefinition: (suspend (String) -> String?)? = null,
    onToggleBookmark: (String) -> Unit,
    onSetHighlight: (String, HighlightColor) -> Unit,
    onThemeChange: (ReaderThemeMode) -> Unit,
    onDisplayModeChange: (DisplayMode) -> Unit,
    onFontScaleChange: (Float) -> Unit,
    onShowOriginalChange: (Boolean) -> Unit,
    onShowNotesChange: (Boolean) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current
    val listState = rememberLazyListState()

    var selectedWord by remember { mutableStateOf<InterlinearWord?>(null) }
    var showSettingsSheet by remember { mutableStateOf(false) }
    var showChapterPicker by remember { mutableStateOf(false) }

    val accentColor = testamentAccentColor(passage.testament)

    LaunchedEffect(passage.id, focusVerseId) {
        if (focusVerseId != null) {
            val idx = passage.verses.indexOfFirst { it.id == focusVerseId }
            if (idx >= 0) {
                listState.animateScrollToItem(idx + 1)
            }
        } else {
            listState.scrollToItem(0)
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("reader_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
                title = {
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { showChapterPicker = true }
                            .padding(horizontal = 4.dp, vertical = 2.dp)
                            .testTag("reader_chapter_picker_trigger")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "${passage.bookNamePt} ${passage.chapter}",
                                style = MaterialTheme.typography.titleLarge,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Icon(
                                imageVector = Icons.Outlined.KeyboardArrowDown,
                                contentDescription = "Escolher capítulo",
                                tint = accentColor,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = passage.bookNameOriginal,
                                fontFamily = if (passage.testament == Testament.OLD) {
                                    HebrewScriptFamily
                                } else {
                                    GreekScriptFamily
                                },
                                fontSize = 13.sp,
                                color = accentColor,
                                maxLines = 1
                            )
                            Text(
                                text = "· ${passage.bookTranslit}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                },
                actions = {
                    IconButton(
                        onClick = { onOpenAlphabetGuide(passage.testament) },
                        modifier = Modifier.testTag("reader_alphabet_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.School,
                            contentDescription = "Guia do alfabeto"
                        )
                    }
                    IconButton(
                        onClick = { showSettingsSheet = true },
                        modifier = Modifier.testTag("reader_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Tune,
                            contentDescription = "Configurações de leitura"
                        )
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                tonalElevation = 2.dp,
                shadowElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = { previousPassageId?.let(onOpenPassage) },
                        enabled = previousPassageId != null,
                        modifier = Modifier.testTag("prev_passage_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Anterior")
                    }

                    Text(
                        text = passage.referenceLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    TextButton(
                        onClick = { nextPassageId?.let(onOpenPassage) },
                        enabled = nextPassageId != null,
                        modifier = Modifier.testTag("next_passage_button")
                    ) {
                        Text("Próximo")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item(key = "header") {
                    PassageHeaderCard(
                        passage = passage,
                        displayMode = settings.displayMode,
                        onDisplayModeChange = onDisplayModeChange
                    )
                }

                items(items = passage.verses, key = { it.id }) { verse ->
                    val marker = markers[verse.id]
                    val isBookmarked = marker?.isBookmarked ?: false
                    val highlight = HighlightColor.fromKey(marker?.highlightColor)
                    VerseStudyCard(
                        passage = passage,
                        verse = verse,
                        settings = settings,
                        isBookmarked = isBookmarked,
                        highlight = highlight,
                        isFocused = verse.id == focusVerseId,
                        onWordClick = { selectedWord = it },
                        onToggleBookmark = { onToggleBookmark(verse.id) },
                        onSetHighlight = { color -> onSetHighlight(verse.id, color) },
                        onCopyVerse = {
                            val text = buildString {
                                append("${passage.bookNamePt} ${passage.chapter}:${verse.number}\n")
                                if (settings.showOriginalScript) {
                                    append("${verse.originalText}\n")
                                }
                                append("${verse.transliteration}\n")
                                append(verse.ptBrText)
                            }
                            clipboard.setText(AnnotatedString(text))
                            scope.launch {
                                snackbarHostState.showSnackbar("Versículo copiado")
                            }
                        }
                    )
                }

                item(key = "bottom_spacer") {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }

    selectedWord?.let { word ->
        LexiconBottomSheet(
            word = word,
            testament = passage.testament,
            onFetchStrongDefinition = onFetchStrongDefinition,
            onDismiss = { selectedWord = null },
            onCopied = {
                scope.launch {
                    snackbarHostState.showSnackbar("Análise lexical copiada")
                }
            }
        )
    }

    if (showChapterPicker) {
        BibleCatalog.getBook(passage.bookOrder)?.let { book ->
            ChapterPickerSheet(
                book = book,
                currentChapter = passage.chapter,
                curatedChapters = curatedChapters,
                onSelectChapter = { ch ->
                    showChapterPicker = false
                    if (ch != passage.chapter) {
                        onOpenPassage(BibleCatalog.chapterId(book.order, ch))
                    }
                },
                onDismiss = { showChapterPicker = false }
            )
        }
    }

    if (showSettingsSheet) {
        ReaderSettingsSheet(
            settings = settings,
            onThemeChange = onThemeChange,
            onDisplayModeChange = onDisplayModeChange,
            onFontScaleChange = onFontScaleChange,
            onShowOriginalChange = onShowOriginalChange,
            onShowNotesChange = onShowNotesChange,
            onDismiss = { showSettingsSheet = false }
        )
    }
}

@Composable
private fun PassageHeaderCard(
    passage: Passage,
    displayMode: DisplayMode,
    onDisplayModeChange: (DisplayMode) -> Unit
) {
    val accent = testamentAccentColor(passage.testament)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TestamentBadge(testament = passage.testament)
            Text(
                text = "vv. ${passage.verseRangeLabel}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = passage.title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = passage.subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DisplayMode.entries.forEach { mode ->
                FilterChip(
                    selected = displayMode == mode,
                    onClick = { onDisplayModeChange(mode) },
                    label = {
                        Text(
                            text = mode.label,
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1
                        )
                    },
                    modifier = Modifier.testTag("reader_chip_${mode.name.lowercase()}")
                )
            }
        }

        if (displayMode == DisplayMode.INTERLINEAR) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (passage.testament == Testament.OLD) {
                    "Leitura hebraica da direita para a esquerda (←). Toque em uma palavra para ver o léxico."
                } else {
                    "Toque em qualquer palavra grega para abrir o código Strong, morfologia e raiz."
                },
                style = MaterialTheme.typography.bodySmall,
                color = accent
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun VerseStudyCard(
    passage: Passage,
    verse: Verse,
    settings: ReaderSettings,
    isBookmarked: Boolean,
    highlight: HighlightColor,
    isFocused: Boolean,
    onWordClick: (InterlinearWord) -> Unit,
    onToggleBookmark: () -> Unit,
    onSetHighlight: (HighlightColor) -> Unit,
    onCopyVerse: () -> Unit
) {
    val accent = testamentAccentColor(passage.testament)
    val highlightTint = highlightColorValue(highlight)
    val stripeColor = highlightTint ?: accent.copy(alpha = if (isFocused) 1f else 0.45f)
    val cardBackground = highlightTint?.copy(alpha = 0.11f) ?: MaterialTheme.colorScheme.surface
    var showNote by remember(settings.showStudyNotes) { mutableStateOf(settings.showStudyNotes) }
    val scale = settings.fontScale

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("verse_card_${verse.id}"),
        color = cardBackground,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            width = if (isFocused) 1.5.dp else 0.75.dp,
            color = if (isFocused) accent else MaterialTheme.colorScheme.outlineVariant
        )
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
                    .padding(start = 14.dp, end = 14.dp, top = 8.dp, bottom = 14.dp)
            ) {
                // Header row: Verse badge + highlight dots + bookmark + copy
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        color = testamentContainerColor(passage.testament),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "${verse.number}",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = testamentOnContainerColor(passage.testament),
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Subtle highlight color dots
                        listOf(
                            HighlightColor.GOLD,
                            HighlightColor.OLIVE,
                            HighlightColor.LAPIS,
                            HighlightColor.TERRACOTTA
                        ).forEach { colorOption ->
                            val swatch = highlightColorValue(colorOption) ?: Color.Transparent
                            val active = highlight == colorOption
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .size(if (active) 22.dp else 18.dp)
                                    .clip(CircleShape)
                                    .background(swatch.copy(alpha = if (active) 1f else 0.45f))
                                    .then(
                                        if (active) {
                                            Modifier.border(
                                                2.dp,
                                                MaterialTheme.colorScheme.onSurface,
                                                CircleShape
                                            )
                                        } else {
                                            Modifier
                                        }
                                    )
                                    .clickable { onSetHighlight(colorOption) }
                                    .testTag("highlight_${colorOption.key}_${verse.id}")
                            )
                        }

                        IconButton(
                            onClick = onCopyVerse,
                            modifier = Modifier.testTag("copy_verse_${verse.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = "Copiar versículo",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        IconButton(
                            onClick = onToggleBookmark,
                            modifier = Modifier.testTag("bookmark_verse_${verse.id}")
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = if (isBookmarked) "Remover marcador" else "Salvar versículo",
                                tint = if (isBookmarked) accent else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                when (settings.displayMode) {
                    DisplayMode.INTERLINEAR -> {
                        val isRtl = passage.testament == Testament.OLD
                        CompositionLocalProvider(
                            LocalLayoutDirection provides if (isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
                        ) {
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                verse.words.forEach { word ->
                                    InterlinearWordChip(
                                        word = word,
                                        testament = passage.testament,
                                        showOriginal = settings.showOriginalScript,
                                        fontScale = scale,
                                        onClick = { onWordClick(word) }
                                    )
                                }
                            }
                        }
                    }

                    DisplayMode.PARALLEL -> {
                        if (settings.showOriginalScript) {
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
                                    fontSize = ((if (passage.testament == Testament.OLD) 24f else 19f) * scale).sp,
                                    lineHeight = ((if (passage.testament == Testament.OLD) 36f else 28f) * scale).sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }

                        Text(
                            text = verse.transliteration,
                            fontFamily = GreekScriptFamily,
                            fontStyle = FontStyle.Italic,
                            fontSize = (15.5f * scale).sp,
                            lineHeight = (22f * scale).sp,
                            color = accent
                        )
                    }

                    DisplayMode.TRANSLIT_PT -> {
                        Text(
                            text = verse.transliteration,
                            fontFamily = GreekScriptFamily,
                            fontStyle = FontStyle.Italic,
                            fontSize = (16f * scale).sp,
                            lineHeight = (23f * scale).sp,
                            color = accent
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Português (BR)",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = verse.ptBrText,
                    fontFamily = EditorialSerifFamily,
                    fontSize = (17.5f * scale).sp,
                    lineHeight = (26.5f * scale).sp,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (verse.studyNote.isNotBlank()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        onClick = { showNote = !showNote },
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Lightbulb,
                                    contentDescription = null,
                                    tint = accent,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = if (showNote) "Nota de estudo" else "Ver nota de estudo",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    color = accent
                                )
                            }
                            AnimatedVisibility(
                                visible = showNote,
                                enter = expandVertically() + fadeIn(),
                                exit = shrinkVertically() + fadeOut()
                            ) {
                                Text(
                                    text = verse.studyNote,
                                    style = MaterialTheme.typography.bodySmall,
                                    lineHeight = 19.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(top = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InterlinearWordChip(
    word: InterlinearWord,
    testament: Testament,
    showOriginal: Boolean,
    fontScale: Float,
    onClick: () -> Unit
) {
    val accent = testamentAccentColor(testament)
    Surface(
        onClick = onClick,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .testTag("word_chip_${word.strongCode}")
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Column(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (showOriginal) {
                    Text(
                        text = word.original,
                        fontFamily = if (testament == Testament.OLD) {
                            HebrewScriptFamily
                        } else {
                            GreekScriptFamily
                        },
                        fontSize = ((if (testament == Testament.OLD) 21f else 17f) * fontScale).sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(1.dp))
                }
                Text(
                    text = word.transliteration,
                    fontFamily = GreekScriptFamily,
                    fontStyle = FontStyle.Italic,
                    fontSize = (12.5f * fontScale).sp,
                    color = accent,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = word.ptGloss,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    fontSize = (11f * fontScale).sp
                )
            }
        }
    }
}

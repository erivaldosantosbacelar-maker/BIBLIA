package com.example.ui

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.Alignment
import com.example.data.model.BibleCatalog
import com.example.data.model.Passage
import com.example.data.model.Testament
import com.example.ui.screens.AiStudyScreen
import com.example.ui.screens.AlphabetGuideScreen
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.BooksScreen
import com.example.ui.screens.CulturalContextScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ReaderScreen
import com.example.ui.screens.ReaderSettingsSheet
import com.example.ui.screens.SearchScreen
import com.example.ui.theme.BibliaOriginalTheme

private object Routes {
    const val HOME = "home"
    const val BOOKS = "books"
    const val SEARCH = "search"
    const val AI_STUDY = "ai_study"
    const val BOOKMARKS = "bookmarks"
    const val READER = "reader/{passageId}?verseId={verseId}"
    const val ALPHABET = "alphabet/{testament}"
    const val CULTURAL_CONTEXT = "cultural_context/{testament}"

    fun reader(passageId: String, verseId: String? = null): String =
        if (verseId != null) {
            "reader/${Uri.encode(passageId)}?verseId=${Uri.encode(verseId)}"
        } else {
            "reader/${Uri.encode(passageId)}"
        }

    fun alphabet(testament: Testament): String = "alphabet/${testament.name}"
    fun culturalContext(testament: Testament): String = "cultural_context/${testament.name}"
}

private data class TopDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topDestinations = listOf(
    TopDestination(Routes.HOME, "Início", Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
    TopDestination(Routes.BOOKS, "Livros", Icons.Filled.MenuBook, Icons.Outlined.MenuBook, "nav_books"),
    TopDestination(Routes.SEARCH, "Busca", Icons.Filled.Search, Icons.Outlined.Search, "nav_search"),
    TopDestination(Routes.AI_STUDY, "Estudo IA", Icons.Filled.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_ai_study"),
    TopDestination(Routes.BOOKMARKS, "Salvos", Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder, "nav_bookmarks")
)

@Composable
fun BibliaApp(vm: BibliaViewModel = viewModel()) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val markers by vm.markersByVerseId.collectAsStateWithLifecycle()
    val libraryFilter by vm.selectedLibraryFilter.collectAsStateWithLifecycle()
    val searchQuery by vm.searchQuery.collectAsStateWithLifecycle()
    val searchResults by vm.searchResults.collectAsStateWithLifecycle()
    val searchTotalMatches by vm.searchTotalMatches.collectAsStateWithLifecycle()
    val isSearching by vm.isSearching.collectAsStateWithLifecycle()
    val totalVersesCount by vm.totalVersesCount.collectAsStateWithLifecycle()
    val bookmarksFilter by vm.bookmarksFilter.collectAsStateWithLifecycle()
    val bookmarkedEntries by vm.bookmarkedEntries.collectAsStateWithLifecycle()
    val verseAnalysisState by vm.verseAnalysisState.collectAsStateWithLifecycle()
    val verseAnalysisFocus by vm.verseAnalysisFocus.collectAsStateWithLifecycle()
    val chapterCulturalState by vm.chapterCulturalState.collectAsStateWithLifecycle()
    val aiChatState by vm.aiChatState.collectAsStateWithLifecycle()
    val audioState by vm.audioState.collectAsStateWithLifecycle()

    var showHomeSettings by remember { mutableStateOf(false) }

    BibliaOriginalTheme(themeMode = settings.themeMode) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route
        val isTopLevel = currentRoute in topDestinations.map { it.route }

        val openPassage: (String, String?) -> Unit = { passageId, verseId ->
            vm.markPassageOpened(passageId)
            navController.navigate(Routes.reader(passageId, verseId))
        }

        val navigateTopLevel: (String) -> Unit = { route ->
            navController.navigate(route) {
                popUpTo(Routes.HOME) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }

        val bookmarksCount = markers.size

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (isTopLevel && !useRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            topDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    modifier = Modifier.testTag(dest.testTag),
                                    icon = {
                                        val icon = if (selected) dest.selectedIcon else dest.unselectedIcon
                                        if (dest.route == Routes.BOOKMARKS && bookmarksCount > 0) {
                                            BadgedBox(
                                                badge = {
                                                    Badge { Text("$bookmarksCount") }
                                                }
                                            ) {
                                                Icon(icon, contentDescription = dest.label)
                                            }
                                        } else {
                                            Icon(icon, contentDescription = dest.label)
                                        }
                                    },
                                    label = { Text(dest.label) }
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(if (isTopLevel) innerPadding else androidx.compose.foundation.layout.PaddingValues(0.dp))
                ) {
                    if (isTopLevel && useRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier
                                .fillMaxHeight()
                                .windowInsetsPadding(WindowInsets.navigationBars)
                        ) {
                            topDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    modifier = Modifier.testTag(dest.testTag),
                                    icon = {
                                        val icon = if (selected) dest.selectedIcon else dest.unselectedIcon
                                        if (dest.route == Routes.BOOKMARKS && bookmarksCount > 0) {
                                            BadgedBox(badge = { Badge { Text("$bookmarksCount") } }) {
                                                Icon(icon, contentDescription = dest.label)
                                            }
                                        } else {
                                            Icon(icon, contentDescription = dest.label)
                                        }
                                    },
                                    label = { Text(dest.label) }
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        NavHost(
                            navController = navController,
                            startDestination = Routes.HOME
                        ) {
                            composable(Routes.HOME) {
                                val lastPassage = vm.getPassage(settings.lastPassageId)
                                    ?: BibleCatalog.parseChapterId(settings.lastPassageId)?.let { (b, c) ->
                                        BibleCatalog.getBook(b)?.let { book ->
                                            Passage(
                                                id = settings.lastPassageId,
                                                testament = book.testament,
                                                bookNamePt = book.namePt,
                                                bookNameOriginal = book.nameOriginal,
                                                bookTranslit = book.translit,
                                                chapter = c,
                                                title = "Capítulo $c",
                                                subtitle = book.section.label,
                                                verseRangeLabel = "",
                                                verses = emptyList(),
                                                bookOrder = book.order,
                                                section = book.section
                                            )
                                        }
                                    }
                                    ?: vm.allPassages.first()
                                HomeScreen(
                                    lastPassage = lastPassage,
                                    featuredVerse = vm.featuredVerse,
                                    otCount = vm.oldTestamentCount,
                                    ntCount = vm.newTestamentCount,
                                    totalVersesCount = totalVersesCount,
                                    bookmarksCount = bookmarksCount,
                                    onOpenPassage = openPassage,
                                    onExploreTestament = { testament ->
                                        vm.setLibraryFilter(testament)
                                        navigateTopLevel(Routes.BOOKS)
                                    },
                                    onOpenAlphabetGuide = { testament ->
                                        navController.navigate(Routes.alphabet(testament))
                                    },
                                    onOpenCulturalContext = { testament ->
                                        navController.navigate(Routes.culturalContext(testament))
                                    },
                                    onOpenAiStudy = {
                                        navigateTopLevel(Routes.AI_STUDY)
                                    },
                                    onOpenThemeSettings = { showHomeSettings = true }
                                )
                            }

                            composable(Routes.BOOKS) {
                                BooksScreen(
                                    allBooks = vm.allBooks,
                                    curatedChaptersByBook = vm.curatedChaptersByBook,
                                    selectedFilter = libraryFilter,
                                    lastPassageId = settings.lastPassageId,
                                    onSelectFilter = vm::setLibraryFilter,
                                    onOpenChapter = { bookOrder, chapter ->
                                        openPassage(BibleCatalog.chapterId(bookOrder, chapter), null)
                                    }
                                )
                            }

                            composable(Routes.SEARCH) {
                                SearchScreen(
                                    query = searchQuery,
                                    results = searchResults,
                                    totalMatches = searchTotalMatches,
                                    isSearching = isSearching,
                                    onQueryChange = vm::updateSearchQuery,
                                    onOpenVerse = openPassage
                                )
                            }

                            composable(Routes.AI_STUDY) {
                                AiStudyScreen(
                                    chatState = aiChatState,
                                    onSendMessage = vm::sendAiChatMessage,
                                    onRetry = vm::retryLastAiChatMessage,
                                    onClearChat = vm::clearAiChat
                                )
                            }

                            composable(Routes.BOOKMARKS) {
                                BookmarksScreen(
                                    entries = bookmarkedEntries,
                                    selectedFilter = bookmarksFilter,
                                    onSelectFilter = vm::setBookmarksFilter,
                                    onOpenVerse = openPassage,
                                    onRemoveMarker = vm::removeMarker
                                )
                            }

                            composable(
                                route = Routes.READER,
                                arguments = listOf(
                                    navArgument("passageId") { type = NavType.StringType },
                                    navArgument("verseId") {
                                        type = NavType.StringType
                                        nullable = true
                                        defaultValue = null
                                    }
                                )
                            ) { entry ->
                                val passageId = entry.arguments?.getString("passageId") ?: "ch_1_1"
                                val verseId = entry.arguments?.getString("verseId")
                                var loadedPassage by remember(passageId) {
                                    mutableStateOf<Passage?>(vm.getPassage(passageId))
                                }
                                var isLoadingChapter by remember(passageId) {
                                    mutableStateOf(true)
                                }
                                var retryTrigger by remember(passageId) {
                                    mutableStateOf(0)
                                }

                                LaunchedEffect(passageId, retryTrigger) {
                                    isLoadingChapter = true
                                    vm.markPassageOpened(passageId)
                                    val full = vm.loadFullChapter(passageId)
                                    if (full != null) {
                                        loadedPassage = full
                                    }
                                    isLoadingChapter = false
                                }

                                val passage = loadedPassage
                                if (passage == null && isLoadingChapter) {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        CircularProgressIndicator()
                                    }
                                } else if (passage == null) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(24.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        androidx.compose.foundation.layout.Column(
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp)
                                        ) {
                                            Text(
                                                text = "Não foi possível carregar este capítulo.",
                                                style = MaterialTheme.typography.titleMedium,
                                                color = MaterialTheme.colorScheme.onBackground
                                            )
                                            androidx.compose.material3.Button(
                                                onClick = { retryTrigger++ },
                                                modifier = Modifier.testTag("reader_retry_chapter_button")
                                            ) {
                                                Text("Tentar novamente")
                                            }
                                        }
                                    }
                                } else {
                                    val activePassage = passage
                                    val (prevId, nextId) = vm.getAdjacentPassageIds(activePassage.id)
                                    ReaderScreen(
                                        passage = activePassage,
                                        focusVerseId = verseId,
                                        previousPassageId = prevId,
                                        nextPassageId = nextId,
                                        curatedChapters = vm.curatedChaptersByBook[activePassage.bookOrder].orEmpty(),
                                        settings = settings,
                                        markers = markers,
                                        audioState = audioState,
                                        onBack = {
                                            vm.stopAudio()
                                            navController.popBackStack()
                                        },
                                        onOpenPassage = { targetId ->
                                            vm.stopAudio()
                                            vm.markPassageOpened(targetId)
                                            navController.navigate(Routes.reader(targetId)) {
                                                popUpTo(Routes.READER) { inclusive = true }
                                            }
                                        },
                                        onOpenAlphabetGuide = { testament ->
                                            navController.navigate(Routes.alphabet(testament))
                                        },
                                        onOpenCulturalContext = { testament ->
                                            navController.navigate(Routes.culturalContext(testament))
                                        },
                                        onFetchLexiconPtBr = vm::fetchLexiconEntryPtBr,
                                        onToggleBookmark = vm::toggleBookmark,
                                        onSetHighlight = vm::setHighlight,
                                        onThemeChange = vm::setThemeMode,
                                        onDisplayModeChange = vm::setDisplayMode,
                                        onFontScaleChange = vm::setFontScale,
                                        onShowOriginalChange = vm::setShowOriginalScript,
                                        onShowNotesChange = vm::setShowStudyNotes,
                                        onHebrewPronunciationChange = vm::setHebrewPronunciation,
                                        onGreekPronunciationChange = vm::setGreekPronunciation,
                                        onPronunciationTextModeChange = vm::setPronunciationTextMode,
                                        onVoiceEngineModeChange = vm::setVoiceEngineMode,
                                        onSpeechRateChange = vm::setSpeechRate,
                                        onSpeakVerseOriginal = vm::speakVerseOriginal,
                                        onSpeakVersePortuguese = vm::speakVersePortuguese,
                                        onSpeakWord = { word, slow ->
                                            vm.speakWord(word, activePassage.testament, slow)
                                        },
                                        onCycleSpeechRate = vm::cycleSpeechRate,
                                        onRetryAudio = vm::retryLastAudio,
                                        onStopAudio = vm::stopAudio,
                                        verseAnalysisFocus = verseAnalysisFocus,
                                        verseAnalysisState = verseAnalysisState,
                                        onAnalyzeVerse = vm::analyzeVerse,
                                        onClearVerseAnalysis = vm::clearVerseAnalysis,
                                        chapterCulturalState = chapterCulturalState,
                                        onAnalyzeChapterCulture = vm::analyzeChapterCulturalContext,
                                        onClearChapterCulture = vm::clearChapterCulturalContext
                                    )
                                }
                            }

                            composable(
                                route = Routes.ALPHABET,
                                arguments = listOf(
                                    navArgument("testament") { type = NavType.StringType }
                                )
                            ) { entry ->
                                val testamentName = entry.arguments?.getString("testament")
                                val initial = Testament.entries.firstOrNull { it.name == testamentName }
                                    ?: Testament.OLD
                                AlphabetGuideScreen(
                                    initialTestament = initial,
                                    hebrewAlphabet = vm.hebrewAlphabet,
                                    greekAlphabet = vm.greekAlphabet,
                                    settings = settings,
                                    audioState = audioState,
                                    onSpeakEntry = vm::speakAlphabetEntry,
                                    onCycleSpeechRate = vm::cycleSpeechRate,
                                    onRetryAudio = vm::retryLastAudio,
                                    onStopAudio = vm::stopAudio,
                                    onBack = {
                                        vm.stopAudio()
                                        navController.popBackStack()
                                    }
                                )
                            }

                            composable(
                                route = Routes.CULTURAL_CONTEXT,
                                arguments = listOf(
                                    navArgument("testament") { type = NavType.StringType }
                                )
                            ) { entry ->
                                val testamentName = entry.arguments?.getString("testament")
                                val initial = Testament.entries.firstOrNull { it.name == testamentName }
                                    ?: Testament.OLD
                                CulturalContextScreen(
                                    initialTestament = initial,
                                    onOpenPassage = { targetId -> openPassage(targetId, null) },
                                    onAskAiAboutTopic = { prompt ->
                                        vm.sendAiChatMessage(prompt)
                                        navigateTopLevel(Routes.AI_STUDY)
                                    },
                                    onBack = { navController.popBackStack() }
                                )
                            }
                        }
                    }
                }
            }
        }

        if (showHomeSettings) {
            ReaderSettingsSheet(
                settings = settings,
                onThemeChange = vm::setThemeMode,
                onDisplayModeChange = vm::setDisplayMode,
                onFontScaleChange = vm::setFontScale,
                onShowOriginalChange = vm::setShowOriginalScript,
                onShowNotesChange = vm::setShowStudyNotes,
                onHebrewPronunciationChange = vm::setHebrewPronunciation,
                onGreekPronunciationChange = vm::setGreekPronunciation,
                onPronunciationTextModeChange = vm::setPronunciationTextMode,
                onVoiceEngineModeChange = vm::setVoiceEngineMode,
                onSpeechRateChange = vm::setSpeechRate,
                onDismiss = { showHomeSettings = false }
            )
        }
    }
}

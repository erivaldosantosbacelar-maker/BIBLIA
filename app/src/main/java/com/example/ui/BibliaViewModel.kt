package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.BibliaDatabase
import com.example.data.local.FullBibleStore
import com.example.data.local.ReaderPreferences
import com.example.data.local.ReaderSettings
import com.example.data.local.VerseMarkerEntity
import com.example.data.model.AlphabetEntry
import com.example.data.model.BibleBook
import com.example.data.model.BibleCatalog
import com.example.data.model.DisplayMode
import com.example.data.model.HighlightColor
import com.example.data.model.Passage
import com.example.data.model.SearchHit
import com.example.data.model.Testament
import com.example.data.model.Verse
import com.example.data.repository.ScriptureRepository
import com.example.ui.theme.ReaderThemeMode
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class BookmarkedEntry(
    val passage: Passage,
    val verse: Verse,
    val marker: VerseMarkerEntity
)

class BibliaViewModel(application: Application) : AndroidViewModel(application) {
    private val database = BibliaDatabase.getInstance(application)
    private val preferences = ReaderPreferences(application)
    private val fullBibleStore = FullBibleStore(application)
    val repository = ScriptureRepository(database.verseMarkerDao(), preferences, fullBibleStore)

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

    val oldTestamentCount: Int = BibleCatalog.otBooksCount
    val newTestamentCount: Int = BibleCatalog.ntBooksCount
    val otChaptersCount: Int = BibleCatalog.otChaptersCount
    val ntChaptersCount: Int = BibleCatalog.ntChaptersCount
    val totalChaptersCount: Int = BibleCatalog.TOTAL_CHAPTERS

    private var searchJob: Job? = null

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

    fun markPassageOpened(passageId: String) {
        viewModelScope.launch {
            repository.setLastPassageId(passageId)
        }
    }

    fun getPassage(passageId: String): Passage? = repository.getPassage(passageId)

    suspend fun loadFullChapter(passageId: String): Passage? = repository.loadFullChapter(passageId)

    suspend fun fetchStrongDefinition(strongCode: String): String? =
        repository.fetchStrongDefinition(strongCode)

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
}

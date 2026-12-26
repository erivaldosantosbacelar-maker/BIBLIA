package com.example.data.repository

import com.example.data.corpus.AlphabetGuideData
import com.example.data.corpus.NewTestamentEpistles
import com.example.data.corpus.NewTestamentGospels
import com.example.data.corpus.NtGeneralEpistles
import com.example.data.corpus.NtGospelsActsPauline
import com.example.data.corpus.OldTestamentTorah
import com.example.data.corpus.OldTestamentWritings
import com.example.data.corpus.OtMinorProphets
import com.example.data.corpus.OtPentateuchAndHistorical
import com.example.data.corpus.OtPoetryAndMajorProphets
import com.example.data.local.FullBibleStore
import com.example.data.local.FullSearchResult
import com.example.data.local.ReaderPreferences
import com.example.data.local.ReaderSettings
import com.example.data.local.VerseMarkerDao
import com.example.data.local.VerseMarkerEntity
import com.example.data.model.AlphabetEntry
import com.example.data.model.BibleCatalog
import com.example.data.model.CanonSection
import com.example.data.model.DisplayMode
import com.example.data.model.HighlightColor
import com.example.data.model.Passage
import com.example.data.model.SearchHit
import com.example.data.model.Testament
import com.example.data.model.Verse
import com.example.ui.theme.ReaderThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.Normalizer

class ScriptureRepository(
    private val markerDao: VerseMarkerDao,
    private val preferences: ReaderPreferences,
    private val fullBibleStore: FullBibleStore
) {
    private val legacyCanonMetadata: Map<String, Pair<Int, CanonSection>> = mapOf(
        "gen_1" to (1 to CanonSection.PENTATEUCH),
        "exo_3" to (2 to CanonSection.PENTATEUCH),
        "num_6" to (4 to CanonSection.PENTATEUCH),
        "deu_6" to (5 to CanonSection.PENTATEUCH),
        "psa_1" to (19 to CanonSection.POETRY),
        "psa_23" to (19 to CanonSection.POETRY),
        "psa_121" to (19 to CanonSection.POETRY),
        "pro_3" to (20 to CanonSection.POETRY),
        "isa_40" to (23 to CanonSection.MAJOR_PROPHETS),
        "isa_53" to (23 to CanonSection.MAJOR_PROPHETS),
        "mat_5" to (40 to CanonSection.GOSPELS),
        "mat_6" to (40 to CanonSection.GOSPELS),
        "joh_1" to (43 to CanonSection.GOSPELS),
        "joh_3" to (43 to CanonSection.GOSPELS),
        "joh_14" to (43 to CanonSection.GOSPELS),
        "rom_8" to (45 to CanonSection.PAULINE_EPISTLES),
        "cor1_13" to (46 to CanonSection.PAULINE_EPISTLES),
        "eph_2" to (49 to CanonSection.PAULINE_EPISTLES),
        "phi_4" to (50 to CanonSection.PAULINE_EPISTLES),
        "heb_11" to (58 to CanonSection.GENERAL_EPISTLES),
        "rev_21" to (66 to CanonSection.APOCALYPSE)
    )

    val allPassages: List<Passage> = buildList {
        addAll(OldTestamentTorah.passages)
        addAll(OldTestamentWritings.passages)
        addAll(OtPentateuchAndHistorical.passages)
        addAll(OtPoetryAndMajorProphets.passages)
        addAll(OtMinorProphets.passages)
        addAll(NewTestamentGospels.passages)
        addAll(NewTestamentEpistles.passages)
        addAll(NtGospelsActsPauline.passages)
        addAll(NtGeneralEpistles.passages)
    }.map { passage ->
        val meta = legacyCanonMetadata[passage.id]
        if (meta != null && passage.bookOrder == 0) {
            passage.copy(bookOrder = meta.first, section = meta.second)
        } else {
            passage
        }
    }.sortedWith(compareBy<Passage>({ it.bookOrder }, { it.chapter }))

    private val passagesById: Map<String, Passage> = allPassages.associateBy { it.id }

    private val curatedByBookChapter: Map<Pair<Int, Int>, Passage> =
        allPassages.associateBy { it.bookOrder to it.chapter }

    val curatedChaptersByBook: Map<Int, Set<Int>> = allPassages
        .groupBy { it.bookOrder }
        .mapValues { (_, list) -> list.map { it.chapter }.toSet() }

    private val curatedByRef: Map<Triple<Int, Int, Int>, Verse> = buildMap {
        allPassages.forEach { passage ->
            passage.verses.forEach { verse ->
                put(Triple(passage.bookOrder, passage.chapter, verse.number), verse)
            }
        }
    }

    private val verseLookup: Map<String, Pair<Passage, Verse>> = buildMap {
        allPassages.forEach { passage ->
            passage.verses.forEach { verse ->
                put(verse.id, passage to verse)
            }
        }
    }

    val hebrewAlphabet: List<AlphabetEntry> = AlphabetGuideData.hebrewAlphabet
    val greekAlphabet: List<AlphabetEntry> = AlphabetGuideData.greekAlphabet

    val settings: Flow<ReaderSettings> = preferences.settings

    val markersByVerseId: Flow<Map<String, VerseMarkerEntity>> =
        markerDao.observeActiveMarkers().map { list ->
            list.associateBy { it.verseId }
        }

    suspend fun warmupFullBible(): Int = fullBibleStore.getTotalVersesCount()

    fun getPassage(passageId: String): Passage? {
        passagesById[passageId]?.let { return it }
        val (b, c) = BibleCatalog.parseChapterId(passageId) ?: return null
        return curatedByBookChapter[b to c]
    }

    fun resolveBookAndChapter(passageId: String): Pair<Int, Int>? {
        BibleCatalog.parseChapterId(passageId)?.let { return it }
        passagesById[passageId]?.let { return it.bookOrder to it.chapter }
        return null
    }

    suspend fun loadFullChapter(passageId: String): Passage? {
        val (bookOrder, chapter) = resolveBookAndChapter(passageId) ?: return null
        val curatedPassage = curatedByBookChapter[bookOrder to chapter]
        return fullBibleStore.loadChapter(
            bookOrder = bookOrder,
            chapter = chapter,
            curatedByRef = curatedByRef,
            curatedTitle = curatedPassage?.title,
            curatedSubtitle = curatedPassage?.subtitle
        ) ?: curatedPassage
    }

    suspend fun resolveVerseWithPassage(verseId: String): Pair<Passage, Verse>? {
        verseLookup[verseId]?.let { (passage, verse) ->
            return passage.copy(id = BibleCatalog.chapterId(passage.bookOrder, passage.chapter)) to verse
        }
        val ref = FullBibleStore.parseFullVerseId(verseId) ?: return null
        return fullBibleStore.loadVerse(ref.first, ref.second, ref.third, curatedByRef)
    }

    fun getPassages(testament: Testament?): List<Passage> =
        if (testament == null) allPassages else allPassages.filter { it.testament == testament }

    fun getVerseWithPassage(verseId: String): Pair<Passage, Verse>? = verseLookup[verseId]

    fun getAdjacentPassageIds(passageId: String): Pair<String?, String?> {
        val (bookOrder, chapter) = resolveBookAndChapter(passageId) ?: return null to null
        val (prev, next) = BibleCatalog.adjacentChapter(bookOrder, chapter)
        return (prev?.let { BibleCatalog.chapterId(it.first, it.second) }) to
            (next?.let { BibleCatalog.chapterId(it.first, it.second) })
    }

    fun getFeaturedVerse(): Pair<Passage, Verse> {
        val preferred = listOf("psa_23_1", "joh_1_1", "num_6_24", "cor1_13_4", "gen_1_1")
        val dayIndex = ((System.currentTimeMillis() / 86_400_000L) % preferred.size).toInt()
        val id = preferred.getOrElse(dayIndex) { "gen_1_1" }
        return verseLookup[id] ?: (allPassages.first() to allPassages.first().verses.first())
    }

    suspend fun fetchStrongDefinition(strongCode: String): String? =
        fullBibleStore.fetchOnlineStrongDefinition(strongCode)

    suspend fun searchFullBible(query: String): FullSearchResult {
        val trimmed = query.trim()
        if (trimmed.length < 2) return FullSearchResult(emptyList(), 0)
        val dbResult = fullBibleStore.search(trimmed, curatedByRef, limit = 100)
        if (dbResult.hits.isNotEmpty()) return dbResult
        // Fallback to curated transliteration / study note search (e.g., "shalom", "logos", "chesed")
        val localHits = search(trimmed).map { hit ->
            hit.copy(
                passage = hit.passage.copy(
                    id = BibleCatalog.chapterId(hit.passage.bookOrder, hit.passage.chapter)
                )
            )
        }
        return FullSearchResult(localHits, localHits.size)
    }

    fun search(query: String): List<SearchHit> {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return emptyList()
        val normalizedQuery = normalize(trimmed)

        val hits = mutableListOf<SearchHit>()
        allPassages.forEach { passage ->
            passage.verses.forEach { verse ->
                val reason = when {
                    normalize(verse.ptBrText).contains(normalizedQuery) ->
                        "Português (BR)"
                    normalize(verse.transliteration).contains(normalizedQuery) ->
                        "Transliteração"
                    verse.originalText.contains(trimmed, ignoreCase = true) ->
                        if (passage.testament == Testament.OLD) "Hebraico original" else "Grego original"
                    verse.words.any { it.strongCode.equals(trimmed, ignoreCase = true) ||
                        normalize(it.strongCode).contains(normalizedQuery) } -> {
                        val code = verse.words.first {
                            normalize(it.strongCode).contains(normalizedQuery)
                        }.strongCode
                        "Strong $code"
                    }
                    normalize(passage.bookNamePt).contains(normalizedQuery) ||
                        normalize(passage.bookTranslit).contains(normalizedQuery) ||
                        normalize(passage.title).contains(normalizedQuery) ->
                        "Livro / Título"
                    normalize(verse.studyNote).contains(normalizedQuery) ->
                        "Nota de Estudo"
                    else -> null
                }
                if (reason != null) {
                    hits.add(SearchHit(passage, verse, reason))
                }
            }
        }
        return hits
    }

    suspend fun toggleBookmark(verseId: String) {
        val existing = markerDao.getMarker(verseId)
        val newBookmarked = !(existing?.isBookmarked ?: false)
        val currentHighlight = existing?.highlightColor ?: HighlightColor.NONE.key
        if (!newBookmarked && currentHighlight == HighlightColor.NONE.key) {
            markerDao.deleteMarker(verseId)
        } else {
            markerDao.upsertMarker(
                VerseMarkerEntity(
                    verseId = verseId,
                    isBookmarked = newBookmarked,
                    highlightColor = currentHighlight,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun setHighlight(verseId: String, color: HighlightColor) {
        val existing = markerDao.getMarker(verseId)
        val isBookmarked = existing?.isBookmarked ?: false
        val targetColor = if (existing?.highlightColor == color.key) HighlightColor.NONE else color
        if (!isBookmarked && targetColor == HighlightColor.NONE) {
            markerDao.deleteMarker(verseId)
        } else {
            markerDao.upsertMarker(
                VerseMarkerEntity(
                    verseId = verseId,
                    isBookmarked = isBookmarked,
                    highlightColor = targetColor.key,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun removeMarker(verseId: String) {
        markerDao.deleteMarker(verseId)
    }

    suspend fun setThemeMode(mode: ReaderThemeMode) = preferences.setThemeMode(mode)
    suspend fun setDisplayMode(mode: DisplayMode) = preferences.setDisplayMode(mode)
    suspend fun setFontScale(scale: Float) = preferences.setFontScale(scale)
    suspend fun setShowOriginalScript(show: Boolean) = preferences.setShowOriginalScript(show)
    suspend fun setShowStudyNotes(show: Boolean) = preferences.setShowStudyNotes(show)
    suspend fun setLastPassageId(passageId: String) = preferences.setLastPassageId(passageId)
    suspend fun setHebrewPronunciation(style: com.example.data.model.HebrewPronunciationStyle) =
        preferences.setHebrewPronunciation(style)
    suspend fun setGreekPronunciation(style: com.example.data.model.GreekPronunciationStyle) =
        preferences.setGreekPronunciation(style)
    suspend fun setPronunciationTextMode(mode: com.example.data.model.PronunciationTextMode) =
        preferences.setPronunciationTextMode(mode)
    suspend fun setVoiceEngineMode(mode: com.example.data.model.VoiceEngineMode) =
        preferences.setVoiceEngineMode(mode)
    suspend fun setSpeechRate(rate: Float) = preferences.setSpeechRate(rate)

    private fun normalize(input: String): String {
        val decomposed = Normalizer.normalize(input.lowercase(), Normalizer.Form.NFD)
        return decomposed.replace("\\p{Mn}+".toRegex(), "")
    }
}

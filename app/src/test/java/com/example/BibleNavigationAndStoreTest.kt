package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToKey
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.example.data.corpus.CulturalContextData
import com.example.data.corpus.CulturalSphere
import com.example.data.local.FullBibleStore
import com.example.data.model.BibleCatalog
import com.example.ui.BibliaApp
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class BibleNavigationAndStoreTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `full bible store extracts asset and loads all 66 books from Genesis to Revelation`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val store = FullBibleStore(context)
        val ready = store.ensureReady()
        assertTrue(
            "FullBibleStore.ensureReady() returned false! lastError=${store.lastError}",
            ready
        )

        val total = store.getTotalVersesCount()
        assertTrue("Expected > 30000 verses, got $total", total > 30000)

        // Verify chapter 1 and final chapter of every single book (1..66) from OT to NT
        for (book in BibleCatalog.books) {
            val firstChapter = store.loadChapter(book.order, 1, emptyMap())
            assertNotNull("Missing ${book.namePt} 1", firstChapter)
            assertTrue(
                "Expected verses in ${book.namePt} 1",
                (firstChapter?.verses?.size ?: 0) > 0
            )
            if (book.chapterCount > 1) {
                val lastChapter = store.loadChapter(book.order, book.chapterCount, emptyMap())
                assertNotNull("Missing ${book.namePt} ${book.chapterCount}", lastChapter)
                assertTrue(
                    "Expected verses in ${book.namePt} ${book.chapterCount}",
                    (lastChapter?.verses?.size ?: 0) > 0
                )
            }
        }
    }

    @Test
    fun `books catalog covers all 66 books from Genesis to Revelation`() {
        assertEquals(66, BibleCatalog.books.size)
        assertEquals("Gênesis", BibleCatalog.books.first().namePt)
        assertEquals("Apocalipse", BibleCatalog.books.last().namePt)
    }

    @Test
    fun `user can open OT and NT books and chapters in ReaderScreen`() {
        composeTestRule.setContent {
            BibliaApp()
        }
        composeTestRule.waitForIdle()

        // Navigate to Books tab
        composeTestRule.onNodeWithTag("nav_books").performClick()
        composeTestRule.waitForIdle()

        // Filter for Exodus (OT) and open chapter 2
        composeTestRule.onNodeWithTag("books_search_input").performTextInput("Êxodo")
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("book_card_exo").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("pick_chapter_2_2").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.waitUntil(timeoutMillis = 10_000L) {
            composeTestRule.onAllNodesWithText("Êxodo 2").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onAllNodesWithText("Êxodo 2")[0].assertIsDisplayed()
        composeTestRule.onNodeWithTag("verse_card_full_2_2_1").assertIsDisplayed()

        // Navigate back, filter for Revelation (NT) and open chapter 22
        composeTestRule.onNodeWithTag("reader_back_button").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("books_search_clear").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("books_search_input").performTextInput("Apocalipse")
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("book_card_rev").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("chapter_picker_grid").performScrollToKey(22)
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("pick_chapter_66_22").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.waitUntil(timeoutMillis = 10_000L) {
            composeTestRule.onAllNodesWithText("Apocalipse 22").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onAllNodesWithText("Apocalipse 22")[0].assertIsDisplayed()
        composeTestRule.onNodeWithTag("verse_card_full_66_22_1").assertIsDisplayed()
    }

    @Test
    fun `cultural context covers complete OT Jewish customs and NT Jewish Greek Roman cultures`() {
        val ot = CulturalContextData.oldTestamentTopics
        val nt = CulturalContextData.newTestamentTopics

        assertTrue("Expected comprehensive OT Jewish topics", ot.size >= 8)
        assertTrue("All OT topics must belong to Jewish OT sphere", ot.all { it.sphere == CulturalSphere.JEWISH_OT })

        assertTrue("Expected NT Jewish topics", nt.any { it.sphere == CulturalSphere.JEWISH_NT })
        assertTrue("Expected NT Greek topics", nt.any { it.sphere == CulturalSphere.GREEK_NT })
        assertTrue("Expected NT Roman topics", nt.any { it.sphere == CulturalSphere.ROMAN_NT })

        // Verify all clickable scripture reference links point to valid books & chapters
        (ot + nt).forEach { topic ->
            assertTrue("Expected scripture links for ${topic.id}", topic.references.isNotEmpty())
            topic.references.forEach { ref ->
                val book = BibleCatalog.getBook(ref.bookOrder)
                assertNotNull("Invalid bookOrder ${ref.bookOrder} in ${topic.id}", book)
                assertTrue(
                    "Invalid chapter ${ref.chapter} for ${book?.namePt} in ${topic.id}",
                    ref.chapter in 1..(book?.chapterCount ?: 0)
                )
            }
        }
    }
}

package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.DisplayMode
import com.example.ui.theme.ReaderThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.readerDataStore: DataStore<Preferences> by preferencesDataStore(name = "reader_prefs")

data class ReaderSettings(
    val themeMode: ReaderThemeMode = ReaderThemeMode.LIGHT,
    val displayMode: DisplayMode = DisplayMode.INTERLINEAR,
    val fontScale: Float = 1.0f,
    val showOriginalScript: Boolean = true,
    val showStudyNotes: Boolean = true,
    val lastPassageId: String = "gen_1"
)

class ReaderPreferences(private val context: Context) {
    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val DISPLAY_MODE = stringPreferencesKey("display_mode")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val SHOW_ORIGINAL = booleanPreferencesKey("show_original_script")
        val SHOW_NOTES = booleanPreferencesKey("show_study_notes")
        val LAST_PASSAGE_ID = stringPreferencesKey("last_passage_id")
    }

    val settings: Flow<ReaderSettings> = context.readerDataStore.data.map { prefs ->
        ReaderSettings(
            themeMode = prefs[Keys.THEME_MODE]
                ?.let { name -> ReaderThemeMode.entries.firstOrNull { it.name == name } }
                ?: ReaderThemeMode.LIGHT,
            displayMode = prefs[Keys.DISPLAY_MODE]
                ?.let { name -> DisplayMode.entries.firstOrNull { it.name == name } }
                ?: DisplayMode.INTERLINEAR,
            fontScale = (prefs[Keys.FONT_SCALE] ?: 1.0f).coerceIn(0.85f, 1.35f),
            showOriginalScript = prefs[Keys.SHOW_ORIGINAL] ?: true,
            showStudyNotes = prefs[Keys.SHOW_NOTES] ?: true,
            lastPassageId = prefs[Keys.LAST_PASSAGE_ID] ?: "gen_1"
        )
    }

    suspend fun setThemeMode(mode: ReaderThemeMode) {
        context.readerDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setDisplayMode(mode: DisplayMode) {
        context.readerDataStore.edit { it[Keys.DISPLAY_MODE] = mode.name }
    }

    suspend fun setFontScale(scale: Float) {
        context.readerDataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.35f) }
    }

    suspend fun setShowOriginalScript(show: Boolean) {
        context.readerDataStore.edit { it[Keys.SHOW_ORIGINAL] = show }
    }

    suspend fun setShowStudyNotes(show: Boolean) {
        context.readerDataStore.edit { it[Keys.SHOW_NOTES] = show }
    }

    suspend fun setLastPassageId(passageId: String) {
        context.readerDataStore.edit { it[Keys.LAST_PASSAGE_ID] = passageId }
    }
}

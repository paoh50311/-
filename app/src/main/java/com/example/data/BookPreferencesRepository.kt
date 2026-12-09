package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.LanguageMode
import com.example.model.ThemeMode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.bookDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "codebook_prefs",
    corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() }
)

data class UserBookPreferences(
    val languageMode: LanguageMode = LanguageMode.BILINGUAL,
    val fontScale: Float = 1.0f,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val bookmarkedIds: Set<String> = emptySet(),
    val completedIds: Set<String> = emptySet(),
    val checklistIds: Set<String> = emptySet(),
    val lastReadChapterId: String = "ch1_android_basics"
)

class BookPreferencesRepository(private val context: Context) {
    private object Keys {
        val LANGUAGE_MODE = stringPreferencesKey("language_mode")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val BOOKMARKED_IDS = stringSetPreferencesKey("bookmarked_ids")
        val COMPLETED_IDS = stringSetPreferencesKey("completed_ids")
        val CHECKLIST_IDS = stringSetPreferencesKey("checklist_ids")
        val LAST_READ_ID = stringPreferencesKey("last_read_id")
    }

    val preferencesFlow: Flow<UserBookPreferences> = context.bookDataStore.data
        .catch { exception ->
            if (exception is CancellationException) {
                throw exception
            }
            emit(emptyPreferences())
        }
        .map { prefs ->
            val mode = prefs[Keys.LANGUAGE_MODE]?.let { stored ->
                runCatching { LanguageMode.valueOf(stored) }.getOrNull()
            } ?: LanguageMode.BILINGUAL

            val theme = prefs[Keys.THEME_MODE]?.let { stored ->
                runCatching { ThemeMode.valueOf(stored) }.getOrNull()
            } ?: ThemeMode.SYSTEM

            UserBookPreferences(
                languageMode = mode,
                fontScale = prefs[Keys.FONT_SCALE] ?: 1.0f,
                themeMode = theme,
                bookmarkedIds = prefs[Keys.BOOKMARKED_IDS] ?: emptySet(),
                completedIds = prefs[Keys.COMPLETED_IDS] ?: emptySet(),
                checklistIds = prefs[Keys.CHECKLIST_IDS] ?: emptySet(),
                lastReadChapterId = prefs[Keys.LAST_READ_ID] ?: "ch1_android_basics"
            )
        }

    suspend fun setLanguageMode(mode: LanguageMode) {
        context.bookDataStore.edit { it[Keys.LANGUAGE_MODE] = mode.name }
    }

    suspend fun setFontScale(scale: Float) {
        context.bookDataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.4f) }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.bookDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun toggleBookmark(chapterId: String) {
        context.bookDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_IDS] ?: emptySet()
            prefs[Keys.BOOKMARKED_IDS] = if (chapterId in current) current - chapterId else current + chapterId
        }
    }

    suspend fun toggleCompleted(chapterId: String) {
        context.bookDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_IDS] ?: emptySet()
            prefs[Keys.COMPLETED_IDS] = if (chapterId in current) current - chapterId else current + chapterId
        }
    }

    suspend fun markCompleted(chapterId: String) {
        context.bookDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_IDS] ?: emptySet()
            prefs[Keys.COMPLETED_IDS] = current + chapterId
        }
    }

    suspend fun toggleChecklistItem(itemId: String) {
        context.bookDataStore.edit { prefs ->
            val current = prefs[Keys.CHECKLIST_IDS] ?: emptySet()
            prefs[Keys.CHECKLIST_IDS] = if (itemId in current) current - itemId else current + itemId
        }
    }

    suspend fun setLastReadChapter(chapterId: String) {
        context.bookDataStore.edit { it[Keys.LAST_READ_ID] = chapterId }
    }
}

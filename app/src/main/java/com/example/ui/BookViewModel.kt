package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.BuildConfig
import com.example.data.AppUpdateChecker
import com.example.data.BookContentRepository
import com.example.data.BookPreferencesRepository
import com.example.data.UpdateCheckResult
import com.example.data.UserBookPreferences
import com.example.model.Chapter
import com.example.model.ChapterCategory
import com.example.model.LanguageMode
import com.example.model.QuizQuestion
import com.example.model.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class ApiTransportType {
    BEARER_HEADER,
    X_API_KEY_HEADER,
    QUERY_PARAM
}

data class BookUiState(
    val chapters: List<Chapter> = BookContentRepository.allChapters,
    val filteredChapters: List<Chapter> = BookContentRepository.allChapters,
    val searchQuery: String = "",
    val selectedCategory: ChapterCategory? = null,
    val prefs: UserBookPreferences = UserBookPreferences(),
    val quizQuestions: List<QuizQuestion> = BookContentRepository.quizQuestions,
    val quizAnswers: Map<String, Int> = emptyMap(),
    val apiKeyNameInput: String = "MY_API_KEY",
    val apiTransportType: ApiTransportType = ApiTransportType.BEARER_HEADER,
    val updateState: UpdateCheckResult = UpdateCheckResult.Checking,
    val isUpdateBannerDismissed: Boolean = false
) {
    val bookmarkedChapters: List<Chapter>
        get() = chapters.filter { it.id in prefs.bookmarkedIds }

    val lastReadChapter: Chapter?
        get() = chapters.find { it.id == prefs.lastReadChapterId } ?: chapters.firstOrNull()

    val completionProgress: Float
        get() = if (chapters.isEmpty()) 0f else prefs.completedIds.size.toFloat() / chapters.size.toFloat()

    val quizScore: Int
        get() = quizQuestions.count { q -> quizAnswers[q.id] == q.correctIndex }

    val availableUpdate: UpdateCheckResult.UpdateAvailable?
        get() = updateState as? UpdateCheckResult.UpdateAvailable
}

private data class LocalUiFilterState(
    val searchQuery: String = "",
    val selectedCategory: ChapterCategory? = null,
    val quizAnswers: Map<String, Int> = emptyMap(),
    val apiKeyNameInput: String = "MY_API_KEY",
    val apiTransportType: ApiTransportType = ApiTransportType.BEARER_HEADER,
    val optimisticThemeMode: ThemeMode? = null,
    val updateState: UpdateCheckResult = UpdateCheckResult.Checking,
    val isUpdateBannerDismissed: Boolean = false
)

class BookViewModel(
    private val prefsRepository: BookPreferencesRepository,
    private val updateChecker: suspend (String) -> UpdateCheckResult = { AppUpdateChecker.checkForUpdate(it) },
    autoCheckOnInit: Boolean = true
) : ViewModel() {

    private val localState = MutableStateFlow(LocalUiFilterState())

    val uiState: StateFlow<BookUiState> = combine(
        prefsRepository.preferencesFlow,
        localState
    ) { prefs, local ->
        val query = local.searchQuery.trim()
        val filtered = BookContentRepository.allChapters.filter { chapter ->
            val matchesCategory = local.selectedCategory == null || chapter.category == local.selectedCategory
            val matchesQuery = query.isEmpty() ||
                chapter.title.myanmar.contains(query, ignoreCase = true) ||
                chapter.title.pao.contains(query, ignoreCase = true) ||
                chapter.summary.myanmar.contains(query, ignoreCase = true) ||
                chapter.summary.pao.contains(query, ignoreCase = true)
            matchesCategory && matchesQuery
        }
        val effectivePrefs = prefs.copy(
            themeMode = local.optimisticThemeMode ?: prefs.themeMode
        )
        BookUiState(
            chapters = BookContentRepository.allChapters,
            filteredChapters = filtered,
            searchQuery = local.searchQuery,
            selectedCategory = local.selectedCategory,
            prefs = effectivePrefs,
            quizQuestions = BookContentRepository.quizQuestions,
            quizAnswers = local.quizAnswers,
            apiKeyNameInput = local.apiKeyNameInput,
            apiTransportType = local.apiTransportType,
            updateState = local.updateState,
            isUpdateBannerDismissed = local.isUpdateBannerDismissed
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = BookUiState()
    )

    init {
        if (autoCheckOnInit) {
            checkForUpdates(userInitiated = false)
        }
    }

    fun checkForUpdates(userInitiated: Boolean = false) {
        localState.update { state ->
            state.copy(
                updateState = UpdateCheckResult.Checking,
                isUpdateBannerDismissed = if (userInitiated) false else state.isUpdateBannerDismissed
            )
        }
        launchSafe {
            val result = updateChecker(BuildConfig.VERSION_NAME)
            localState.update { it.copy(updateState = result) }
        }
    }

    fun dismissUpdateBanner() {
        localState.update { it.copy(isUpdateBannerDismissed = true) }
    }

    fun setSearchQuery(query: String) {
        localState.update { it.copy(searchQuery = query) }
    }

    fun selectCategory(category: ChapterCategory?) {
        localState.update { it.copy(selectedCategory = category) }
    }

    private fun launchSafe(block: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                block()
            } catch (e: Throwable) {
                if (e is kotlinx.coroutines.CancellationException) throw e
            }
        }
    }

    fun setLanguageMode(mode: LanguageMode) {
        launchSafe { prefsRepository.setLanguageMode(mode) }
    }

    fun setFontScale(scale: Float) {
        launchSafe { prefsRepository.setFontScale(scale) }
    }

    fun setThemeMode(mode: ThemeMode) {
        localState.update { it.copy(optimisticThemeMode = mode) }
        launchSafe { prefsRepository.setThemeMode(mode) }
    }

    fun toggleBookmark(chapterId: String) {
        launchSafe { prefsRepository.toggleBookmark(chapterId) }
    }

    fun toggleCompleted(chapterId: String) {
        launchSafe { prefsRepository.toggleCompleted(chapterId) }
    }

    fun markCompleted(chapterId: String) {
        launchSafe { prefsRepository.markCompleted(chapterId) }
    }

    fun onChapterOpened(chapterId: String) {
        launchSafe { prefsRepository.setLastReadChapter(chapterId) }
    }

    fun toggleChecklistItem(itemId: String) {
        launchSafe { prefsRepository.toggleChecklistItem(itemId) }
    }

    fun selectQuizAnswer(questionId: String, optionIndex: Int) {
        localState.update { state ->
            state.copy(quizAnswers = state.quizAnswers + (questionId to optionIndex))
        }
    }

    fun resetQuiz() {
        localState.update { it.copy(quizAnswers = emptyMap()) }
    }

    fun updateApiKeyName(name: String) {
        val sanitized = name.uppercase().filter { it.isLetterOrDigit() || it == '_' }
        localState.update { it.copy(apiKeyNameInput = sanitized) }
    }

    fun selectApiTransport(type: ApiTransportType) {
        localState.update { it.copy(apiTransportType = type) }
    }

    companion object {
        fun provideFactory(
            repository: BookPreferencesRepository,
            updateChecker: suspend (String) -> UpdateCheckResult = { AppUpdateChecker.checkForUpdate(it) },
            autoCheckOnInit: Boolean = true
        ): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return BookViewModel(repository, updateChecker, autoCheckOnInit) as T
                }
            }
    }
}

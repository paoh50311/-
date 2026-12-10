package com.example

import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
import com.example.data.BookContentRepository
import com.example.data.BookPreferencesRepository
import com.example.data.BookUiStrings
import com.example.model.BilingualText
import com.example.model.LanguageMode
import com.example.model.ThemeMode
import com.example.ui.BookViewModel
import com.example.ui.components.AppIcons
import com.example.ui.components.AppMenuDrawerSheet
import com.example.ui.components.AppUpdateDialog
import com.example.ui.components.DeveloperAboutDialog
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.ChapterReaderScreen
import com.example.ui.screens.ChaptersHomeScreen
import com.example.ui.screens.LabsScreen
import com.example.ui.screens.QuizAndSettingsScreen
import com.example.ui.theme.CodeBookTheme
import kotlinx.coroutines.launch

private const val ROUTE_HOME = "home"
private const val ROUTE_BOOKMARKS = "bookmarks"
private const val ROUTE_LABS = "labs"
private const val ROUTE_QUIZ = "quiz"
private const val ROUTE_READER = "reader/{chapterId}"

private data class TopNavTab(
    val route: String,
    val label: BilingualText,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.parseColor("#232422")),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.parseColor("#232422"))
        )

        setContent {
            val prefsRepository = remember { BookPreferencesRepository(applicationContext) }
            val viewModel: BookViewModel = viewModel(
                factory = BookViewModel.provideFactory(prefsRepository)
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val isDarkTheme = when (uiState.prefs.themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            DisposableEffect(isDarkTheme) {
                if (isDarkTheme) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.dark(AndroidColor.parseColor("#232422")),
                        navigationBarStyle = SystemBarStyle.dark(AndroidColor.parseColor("#232422"))
                    )
                } else {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.light(
                            AndroidColor.parseColor("#F4F5F2"),
                            AndroidColor.parseColor("#232422")
                        ),
                        navigationBarStyle = SystemBarStyle.light(
                            AndroidColor.WHITE,
                            AndroidColor.parseColor("#232422")
                        )
                    )
                }
                onDispose {}
            }

            CodeBookTheme(darkTheme = isDarkTheme) {
                SoftwareBookApp(
                    viewModel = viewModel,
                    uiState = uiState,
                    isDarkTheme = isDarkTheme
                )
            }
        }
    }
}

@Composable
private fun SoftwareBookApp(
    viewModel: BookViewModel,
    uiState: com.example.ui.BookUiState,
    isDarkTheme: Boolean
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val langMode = uiState.prefs.languageMode

    val navTabs = listOf(
        TopNavTab(ROUTE_HOME, BookUiStrings.navChapters, AppIcons.AutoStoriesFilled, AppIcons.AutoStoriesOutlined),
        TopNavTab(ROUTE_BOOKMARKS, BookUiStrings.navBookmarks, AppIcons.BookmarkFilled, AppIcons.BookmarkOutlined),
        TopNavTab(ROUTE_LABS, BookUiStrings.navLabs, AppIcons.Code, AppIcons.Code),
        TopNavTab(ROUTE_QUIZ, BookUiStrings.navQuiz, AppIcons.QuizFilled, AppIcons.QuizOutlined)
    )

    val showChrome = currentRoute == null || currentRoute in navTabs.map { it.route }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var showAboutDialog by remember { mutableStateOf(false) }
    var showUpdateDialog by remember { mutableStateOf(false) }

    if (showAboutDialog) {
        DeveloperAboutDialog(
            languageMode = langMode,
            updateState = uiState.updateState,
            onRefreshUpdate = { viewModel.checkForUpdates(userInitiated = true) },
            onDismiss = { showAboutDialog = false }
        )
    }

    if (showUpdateDialog) {
        AppUpdateDialog(
            languageMode = langMode,
            updateState = uiState.updateState,
            onRefreshUpdate = { viewModel.checkForUpdates(userInitiated = true) },
            onDismiss = { showUpdateDialog = false }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = showChrome,
        drawerContent = {
            AppMenuDrawerSheet(
                currentRoute = currentRoute,
                languageMode = langMode,
                themeMode = uiState.prefs.themeMode,
                bookmarkCount = uiState.prefs.bookmarkedIds.size,
                availableUpdateVersion = uiState.availableUpdate?.latestVersion,
                availableUpdateApkUrl = uiState.availableUpdate?.apkDownloadUrl,
                onNavigateRoute = { route ->
                    navController.navigate(route) {
                        popUpTo(ROUTE_HOME) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onLanguageChange = viewModel::setLanguageMode,
                onThemeModeChange = viewModel::setThemeMode,
                onOpenAbout = { showAboutDialog = true },
                onOpenUpdate = {
                    viewModel.checkForUpdates(userInitiated = true)
                    showUpdateDialog = true
                },
                onCloseDrawer = { scope.launch { drawerState.close() } }
            )
        }
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .testTag(if (isDarkTheme) "theme_surface_dark" else "theme_surface_light")
        ) {
            val useNavRail = maxWidth >= 680.dp

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showChrome && !useNavRail) {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        navTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            val title = if (langMode == LanguageMode.PAO) tab.label.pao else tab.label.myanmar
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(ROUTE_HOME) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = title
                                    )
                                },
                                label = { Text(text = title, maxLines = 1) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                    selectedTextColor = MaterialTheme.colorScheme.onBackground,
                                    indicatorColor = MaterialTheme.colorScheme.primary,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("nav_${tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showChrome && useNavRail) {
                    NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                        navTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            val title = if (langMode == LanguageMode.PAO) tab.label.pao else tab.label.myanmar
                            NavigationRailItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo(ROUTE_HOME) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = title
                                    )
                                },
                                label = { Text(text = title, maxLines = 1) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                    selectedTextColor = MaterialTheme.colorScheme.onBackground,
                                    indicatorColor = MaterialTheme.colorScheme.primary,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("rail_${tab.route}")
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = ROUTE_HOME,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    composable(ROUTE_HOME) {
                        ChaptersHomeScreen(
                            uiState = uiState,
                            onSearchQueryChange = viewModel::setSearchQuery,
                            onCategorySelect = viewModel::selectCategory,
                            onLanguageChange = viewModel::setLanguageMode,
                            onChapterClick = { chapterId ->
                                viewModel.onChapterOpened(chapterId)
                                navController.navigate("reader/$chapterId")
                            },
                            onBookmarkToggle = viewModel::toggleBookmark,
                            onOpenApiTutorial = {
                                navController.navigate(ROUTE_LABS) {
                                    popUpTo(ROUTE_HOME) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            onOpenUpdateDetails = { showUpdateDialog = true },
                            onDismissUpdateBanner = viewModel::dismissUpdateBanner,
                            onOpenMenu = { scope.launch { drawerState.open() } }
                        )
                    }

                    composable(ROUTE_BOOKMARKS) {
                        BookmarksScreen(
                            uiState = uiState,
                            onChapterClick = { chapterId ->
                                viewModel.onChapterOpened(chapterId)
                                navController.navigate("reader/$chapterId")
                            },
                            onBookmarkToggle = viewModel::toggleBookmark,
                            onOpenMenu = { scope.launch { drawerState.open() } }
                        )
                    }

                    composable(ROUTE_LABS) {
                        LabsScreen(
                            uiState = uiState,
                            onApiKeyNameChange = viewModel::updateApiKeyName,
                            onApiTransportSelect = viewModel::selectApiTransport,
                            onChecklistToggle = viewModel::toggleChecklistItem,
                            onOpenMenu = { scope.launch { drawerState.open() } }
                        )
                    }

                    composable(ROUTE_QUIZ) {
                        QuizAndSettingsScreen(
                            uiState = uiState,
                            onLanguageChange = viewModel::setLanguageMode,
                            onFontScaleChange = viewModel::setFontScale,
                            onThemeModeChange = viewModel::setThemeMode,
                            onRefreshUpdate = { viewModel.checkForUpdates(userInitiated = true) },
                            onSelectQuizAnswer = viewModel::selectQuizAnswer,
                            onResetQuiz = viewModel::resetQuiz,
                            onOpenMenu = { scope.launch { drawerState.open() } }
                        )
                    }

                    composable(
                        route = ROUTE_READER,
                        arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
                    ) { entry ->
                        val chapterId = entry.arguments?.getString("chapterId") ?: uiState.chapters.first().id
                        val chapter = BookContentRepository.getChapterById(chapterId) ?: uiState.chapters.first()
                        ChapterReaderScreen(
                            chapter = chapter,
                            allChapters = uiState.chapters,
                            languageMode = uiState.prefs.languageMode,
                            fontScale = uiState.prefs.fontScale,
                            isBookmarked = chapter.id in uiState.prefs.bookmarkedIds,
                            isCompleted = chapter.id in uiState.prefs.completedIds,
                            onBack = { navController.popBackStack() },
                            onLanguageChange = viewModel::setLanguageMode,
                            onCycleFontScale = {
                                val nextScale = when {
                                    uiState.prefs.fontScale < 1.0f -> 1.0f
                                    uiState.prefs.fontScale < 1.15f -> 1.15f
                                    uiState.prefs.fontScale < 1.3f -> 1.3f
                                    else -> 0.9f
                                }
                                viewModel.setFontScale(nextScale)
                            },
                            onBookmarkToggle = { viewModel.toggleBookmark(chapter.id) },
                            onMarkCompleted = { viewModel.toggleCompleted(chapter.id) },
                            onNavigateChapter = { targetId ->
                                viewModel.onChapterOpened(targetId)
                                navController.navigate("reader/$targetId") {
                                    popUpTo(ROUTE_READER) { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
        }
    }
}

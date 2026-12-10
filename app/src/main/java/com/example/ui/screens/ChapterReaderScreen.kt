package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BookUiStrings
import com.example.model.Chapter
import com.example.model.LanguageMode
import com.example.model.LessonBlock
import com.example.ui.components.AppIcons
import com.example.ui.components.BilingualTextBlock
import com.example.ui.components.CategoryBadge
import com.example.ui.components.CodeTerminalBlock
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.LanguageToggleBar
import com.example.ui.components.sharePlainText
import com.example.ui.theme.CategoryApkColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterReaderScreen(
    chapter: Chapter,
    allChapters: List<Chapter>,
    languageMode: LanguageMode,
    fontScale: Float,
    isBookmarked: Boolean,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onLanguageChange: (LanguageMode) -> Unit,
    onCycleFontScale: () -> Unit,
    onBookmarkToggle: () -> Unit,
    onMarkCompleted: () -> Unit,
    onNavigateChapter: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val listState = rememberLazyListState()
    LaunchedEffect(chapter.id) {
        listState.scrollToItem(0)
    }

    val currentIndex = allChapters.indexOfFirst { it.id == chapter.id }
    val prevChapter = if (currentIndex > 0) allChapters[currentIndex - 1] else null
    val nextChapter = if (currentIndex in 0 until allChapters.lastIndex) allChapters[currentIndex + 1] else null

    val baseBodyStyle = MaterialTheme.typography.bodyLarge
    val scaledBodyStyle = baseBodyStyle.copy(
        fontSize = (baseBodyStyle.fontSize.value * fontScale).sp,
        lineHeight = (baseBodyStyle.lineHeight.value * fontScale).sp
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.primary,
                    actionIconContentColor = MaterialTheme.colorScheme.primary
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("reader_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Text(
                        text = "${
                            if (languageMode == LanguageMode.PAO) BookUiStrings.chapterPrefix.pao else BookUiStrings.chapterPrefix.myanmar
                        } ${chapter.number}",
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                actions = {
                    val context = LocalContext.current
                    IconButton(
                        onClick = {
                            val title = chapter.title.forMode(languageMode)
                            val summary = chapter.summary.forMode(languageMode)
                            val body = "${BookUiStrings.appTitle.forMode(languageMode)}\n\n$title\n$summary\n\nDownload APK: ${BookUiStrings.apkDirectDownloadUrl}\nBy ${BookUiStrings.developerName}"
                            sharePlainText(
                                context = context,
                                subject = title,
                                body = body
                            )
                        },
                        modifier = Modifier.testTag("reader_share_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = if (languageMode == LanguageMode.PAO) {
                                BookUiStrings.shareChapterLabel.pao
                            } else {
                                BookUiStrings.shareChapterLabel.myanmar
                            }
                        )
                    }
                    IconButton(
                        onClick = onCycleFontScale,
                        modifier = Modifier.testTag("reader_font_size_button")
                    ) {
                        Icon(
                            imageVector = AppIcons.FormatSize,
                            contentDescription = "Adjust font size"
                        )
                    }
                    IconButton(
                        onClick = onBookmarkToggle,
                        modifier = Modifier.testTag("reader_bookmark_button")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) AppIcons.BookmarkFilled else AppIcons.BookmarkOutlined,
                            contentDescription = "Bookmark",
                            tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 4.dp,
                shadowElevation = 6.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = { prevChapter?.let { onNavigateChapter(it.id) } },
                        enabled = prevChapter != null
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (languageMode == LanguageMode.PAO) BookUiStrings.previousChapter.pao else BookUiStrings.previousChapter.myanmar,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }

                    Button(
                        onClick = { nextChapter?.let { onNavigateChapter(it.id) } ?: onBack() }
                    ) {
                        Text(
                            text = if (nextChapter != null) {
                                if (languageMode == LanguageMode.PAO) BookUiStrings.nextChapter.pao else BookUiStrings.nextChapter.myanmar
                            } else {
                                if (languageMode == LanguageMode.PAO) "ထွူလဲဉ်း" else "ပြီးပါပြီ"
                            },
                            style = MaterialTheme.typography.labelMedium
                        )
                        if (nextChapter != null) {
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp)
                    .align(Alignment.TopCenter),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CategoryBadge(category = chapter.category, languageMode = languageMode)
                                DifficultyBadge(difficulty = chapter.difficulty, languageMode = languageMode)
                            }
                            LanguageToggleBar(
                                selectedMode = languageMode,
                                onModeSelected = onLanguageChange
                            )
                        }

                        BilingualTextBlock(
                            text = chapter.title,
                            languageMode = languageMode,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        BilingualTextBlock(
                            text = chapter.summary,
                            languageMode = languageMode,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        HorizontalDivider(modifier = Modifier.padding(top = 4.dp))
                    }
                }

                items(chapter.blocks) { block ->
                    when (block) {
                        is LessonBlock.Paragraph -> {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                block.heading?.let { heading ->
                                    BilingualTextBlock(
                                        text = heading,
                                        languageMode = languageMode,
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                BilingualTextBlock(
                                    text = block.body,
                                    languageMode = languageMode,
                                    style = scaledBodyStyle,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }

                        is LessonBlock.CodeSnippet -> {
                            CodeTerminalBlock(
                                fileName = block.fileName,
                                language = block.language,
                                caption = block.caption,
                                code = block.code,
                                languageMode = languageMode
                            )
                        }

                        is LessonBlock.Callout -> {
                            val accent = if (block.isWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.tertiary
                            val container = if (block.isWarning) {
                                MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)
                            } else {
                                MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
                            }
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = container,
                                border = BorderStroke(1.dp, accent.copy(alpha = 0.4f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (block.isWarning) Icons.Filled.Warning else AppIcons.Lightbulb,
                                            contentDescription = null,
                                            tint = accent,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Text(
                                            text = if (languageMode == LanguageMode.PAO) block.title.pao else block.title.myanmar,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = accent,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    BilingualTextBlock(
                                        text = block.message,
                                        languageMode = languageMode,
                                        style = scaledBodyStyle,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }

                        is LessonBlock.BulletList -> {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    BilingualTextBlock(
                                        text = block.title,
                                        languageMode = languageMode,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    block.items.forEach { item ->
                                        BilingualTextBlock(
                                            text = item,
                                            languageMode = languageMode,
                                            style = scaledBodyStyle,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    Button(
                        onClick = onMarkCompleted,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isCompleted) CategoryApkColor else MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("mark_complete_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isCompleted) {
                                if (languageMode == LanguageMode.PAO) BookUiStrings.completedBadge.pao else BookUiStrings.completedBadge.myanmar
                            } else {
                                if (languageMode == LanguageMode.PAO) BookUiStrings.markComplete.pao else BookUiStrings.markComplete.myanmar
                            },
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

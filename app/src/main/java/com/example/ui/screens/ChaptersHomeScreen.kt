package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.BookUiStrings
import com.example.model.ChapterCategory
import com.example.model.LanguageMode
import com.example.ui.BookUiState
import com.example.ui.components.AppIcons
import com.example.ui.components.AutoUpdateBannerCard
import com.example.ui.components.ChapterListItemCard
import com.example.ui.components.LanguageToggleBar
import kotlin.math.roundToInt

@Composable
fun ChaptersHomeScreen(
    uiState: BookUiState,
    onSearchQueryChange: (String) -> Unit,
    onCategorySelect: (ChapterCategory?) -> Unit,
    onLanguageChange: (LanguageMode) -> Unit,
    onChapterClick: (String) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onOpenApiTutorial: () -> Unit,
    onOpenUpdateDetails: () -> Unit,
    onDismissUpdateBanner: () -> Unit,
    onOpenMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    val langMode = uiState.prefs.languageMode

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val columns = if (maxWidth >= 680.dp) 2 else 1

        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 980.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onOpenMenu,
                        modifier = Modifier.testTag("home_menu_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Open Menu",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (langMode) {
                                LanguageMode.PAO -> BookUiStrings.appTitle.pao
                                else -> BookUiStrings.appTitle.myanmar
                            },
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = when (langMode) {
                                LanguageMode.PAO -> BookUiStrings.appSubtitle.pao
                                else -> BookUiStrings.appSubtitle.myanmar
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    LanguageToggleBar(
                        selectedMode = langMode,
                        onModeSelected = onLanguageChange
                    )
                }
            }

            val availableUpdate = uiState.availableUpdate
            if (availableUpdate != null && !uiState.isUpdateBannerDismissed) {
                item(span = { GridItemSpan(columns) }) {
                    AutoUpdateBannerCard(
                        update = availableUpdate,
                        languageMode = langMode,
                        onOpenDetails = onOpenUpdateDetails,
                        onDismiss = onDismissUpdateBanner
                    )
                }
            }

            item(span = { GridItemSpan(columns) }) {
                HeroBookBanner(
                    uiState = uiState,
                    onContinueClick = {
                        uiState.lastReadChapter?.let { onChapterClick(it.id) }
                    }
                )
            }

            item(span = { GridItemSpan(columns) }) {
                ElevatedCard(
                    onClick = onOpenApiTutorial,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_api_tutorial_banner"),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.secondary
                        ) {
                            Icon(
                                imageVector = AppIcons.Key,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondary,
                                modifier = Modifier
                                    .padding(10.dp)
                                    .size(22.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (langMode == LanguageMode.PAO) {
                                    BookUiStrings.apiTutorialBannerTitle.pao
                                } else {
                                    BookUiStrings.apiTutorialBannerTitle.myanmar
                                },
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (langMode == LanguageMode.PAO) {
                                    BookUiStrings.apiTutorialBannerSubtitle.pao
                                } else {
                                    BookUiStrings.apiTutorialBannerSubtitle.myanmar
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open API Key Tutorial",
                            tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            item(span = { GridItemSpan(columns) }) {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onSearchQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_chapters_input"),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = MaterialTheme.colorScheme.onSurface,
                        unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                        focusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                        unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        cursorColor = MaterialTheme.colorScheme.primary
                    ),
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Search"
                        )
                    },
                    trailingIcon = {
                        if (uiState.searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchQueryChange("") }) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "Clear search"
                                )
                            }
                        }
                    },
                    placeholder = {
                        Text(
                            text = when (langMode) {
                                LanguageMode.PAO -> BookUiStrings.searchPlaceholder.pao
                                else -> BookUiStrings.searchPlaceholder.myanmar
                            },
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                )
            }

            item(span = { GridItemSpan(columns) }) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    item {
                        val selected = uiState.selectedCategory == null
                        FilterChip(
                            selected = selected,
                            onClick = { onCategorySelect(null) },
                            label = {
                                Text(
                                    text = when (langMode) {
                                        LanguageMode.PAO -> BookUiStrings.allCategories.pao
                                        else -> BookUiStrings.allCategories.myanmar
                                    }
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                    items(ChapterCategory.entries) { category ->
                        val selected = uiState.selectedCategory == category
                        val label = when (langMode) {
                            LanguageMode.PAO -> BookUiStrings.categoryLabel(category).pao
                            else -> BookUiStrings.categoryLabel(category).myanmar
                        }
                        FilterChip(
                            selected = selected,
                            onClick = { onCategorySelect(if (selected) null else category) },
                            label = { Text(label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }

            if (uiState.filteredChapters.isEmpty()) {
                item(span = { GridItemSpan(columns) }) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        shape = MaterialTheme.shapes.large,
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = AppIcons.AutoStoriesFilled,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(40.dp)
                            )
                            Text(
                                text = BookUiStrings.emptySearchTitle.forMode(langMode),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            } else {
                items(
                    items = uiState.filteredChapters,
                    key = { it.id }
                ) { chapter ->
                    ChapterListItemCard(
                        chapter = chapter,
                        languageMode = langMode,
                        isBookmarked = chapter.id in uiState.prefs.bookmarkedIds,
                        isCompleted = chapter.id in uiState.prefs.completedIds,
                        onClick = { onChapterClick(chapter.id) },
                        onBookmarkToggle = { onBookmarkToggle(chapter.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroBookBanner(
    uiState: BookUiState,
    onContinueClick: () -> Unit
) {
    val langMode = uiState.prefs.languageMode
    val percent = (uiState.completionProgress * 100).roundToInt()
    val resumeChapter = uiState.lastReadChapter

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_banner),
                    contentDescription = "Software book hero illustration",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF232422).copy(alpha = 0.25f),
                                    Color(0xFF232422).copy(alpha = 0.92f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = when (langMode) {
                            LanguageMode.PAO -> BookUiStrings.heroTitle.pao
                            else -> BookUiStrings.heroTitle.myanmar
                        },
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFFF1F1EE),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = when (langMode) {
                            LanguageMode.MYANMAR -> BookUiStrings.heroSubtitle.myanmar
                            LanguageMode.PAO -> BookUiStrings.heroSubtitle.pao
                            LanguageMode.BILINGUAL -> "${BookUiStrings.heroSubtitle.myanmar}\n${BookUiStrings.heroSubtitle.pao}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFD2D3CE),
                        maxLines = 3
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when (langMode) {
                            LanguageMode.PAO -> "${BookUiStrings.readingProgress.pao}: ${uiState.prefs.completedIds.size}/${uiState.chapters.size} ($percent%)"
                            else -> "${BookUiStrings.readingProgress.myanmar}: ${uiState.prefs.completedIds.size}/${uiState.chapters.size} ($percent%)"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                LinearProgressIndicator(
                    progress = { uiState.completionProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50))
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (langMode) {
                                LanguageMode.PAO -> BookUiStrings.continueReading.pao
                                else -> BookUiStrings.continueReading.myanmar
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = if (resumeChapter != null) {
                                "${resumeChapter.number}. ${
                                    if (langMode == LanguageMode.PAO) resumeChapter.title.pao else resumeChapter.title.myanmar
                                }"
                            } else {
                                ""
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = onContinueClick,
                        modifier = Modifier.testTag("continue_reading_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (langMode == LanguageMode.PAO) "ဟော်ꩻ" else "ဖတ်မည်"
                        )
                    }
                }
            }
        }
    }
}

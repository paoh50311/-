package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.data.BookUiStrings
import com.example.model.LanguageMode
import com.example.model.ThemeMode
import com.example.ui.BookUiState
import com.example.ui.components.AppIcons
import com.example.ui.components.AppUpdateDialog
import com.example.ui.components.BilingualTextBlock
import com.example.ui.components.DeveloperAboutCard
import com.example.ui.components.LanguageToggleBar
import com.example.ui.theme.CategoryApkColor
import kotlin.math.roundToInt

@Composable
fun QuizAndSettingsScreen(
    uiState: BookUiState,
    onLanguageChange: (LanguageMode) -> Unit,
    onFontScaleChange: (Float) -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onSelectQuizAnswer: (String, Int) -> Unit,
    onResetQuiz: () -> Unit,
    onOpenMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    val langMode = uiState.prefs.languageMode
    var showUpdateDialog by remember { mutableStateOf(false) }

    if (showUpdateDialog) {
        AppUpdateDialog(
            languageMode = langMode,
            onDismiss = { showUpdateDialog = false }
        )
    }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .testTag("quiz_settings_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(onClick = onOpenMenu) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Open Menu"
                        )
                    }
                    Text(
                        text = when (langMode) {
                            LanguageMode.PAO -> BookUiStrings.settingsTitle.pao
                            LanguageMode.MYANMAR -> BookUiStrings.settingsTitle.myanmar
                            LanguageMode.BILINGUAL -> "${BookUiStrings.settingsTitle.myanmar} • ${BookUiStrings.settingsTitle.pao}"
                        },
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            item {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = BookUiStrings.languageSettingLabel.forMode(langMode),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            LanguageToggleBar(
                                selectedMode = langMode,
                                onModeSelected = onLanguageChange
                            )
                        }

                        HorizontalDivider()

                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = if (langMode == LanguageMode.PAO) BookUiStrings.fontSizeLabel.pao else BookUiStrings.fontSizeLabel.myanmar,
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = "${(uiState.prefs.fontScale * 100).roundToInt()}%",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Slider(
                                value = uiState.prefs.fontScale.coerceIn(0.85f, 1.35f),
                                onValueChange = onFontScaleChange,
                                valueRange = 0.85f..1.35f,
                                steps = 4
                            )
                        }

                        HorizontalDivider()

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = if (langMode == LanguageMode.PAO) {
                                    BookUiStrings.themeModeLabel.pao
                                } else {
                                    BookUiStrings.themeModeLabel.myanmar
                                },
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(
                                    Triple(ThemeMode.SYSTEM, AppIcons.SettingsBrightness, "System"),
                                    Triple(ThemeMode.LIGHT, AppIcons.LightMode, "Light"),
                                    Triple(ThemeMode.DARK, AppIcons.DarkMode, "Dark")
                                ).forEach { (mode, icon, _) ->
                                    val selected = uiState.prefs.themeMode == mode
                                    val label = BookUiStrings.themeLabel(mode)
                                    FilterChip(
                                        selected = selected,
                                        onClick = { onThemeModeChange(mode) },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("theme_chip_${mode.name.lowercase()}"),
                                        leadingIcon = {
                                            Icon(
                                                imageVector = icon,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = if (langMode == LanguageMode.PAO) label.pao else label.myanmar,
                                                style = MaterialTheme.typography.labelSmall,
                                                maxLines = 1
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                            selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    )
                                }
                            }
                        }

                        HorizontalDivider()

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (langMode == LanguageMode.PAO) {
                                        BookUiStrings.updateButtonLabel.pao
                                    } else {
                                        BookUiStrings.updateButtonLabel.myanmar
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Version ${BuildConfig.VERSION_NAME} (Build ${BuildConfig.VERSION_CODE})",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Button(
                                onClick = { showUpdateDialog = true },
                                modifier = Modifier.testTag("settings_update_button")
                            ) {
                                Icon(
                                    imageVector = AppIcons.SystemUpdate,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Update")
                            }
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = when (langMode) {
                        LanguageMode.PAO -> BookUiStrings.aboutTitle.pao
                        LanguageMode.MYANMAR -> BookUiStrings.aboutTitle.myanmar
                        LanguageMode.BILINGUAL -> "${BookUiStrings.aboutTitle.myanmar} • ${BookUiStrings.aboutTitle.pao}"
                    },
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            item {
                DeveloperAboutCard(languageMode = langMode)
            }

            item {
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (langMode) {
                                LanguageMode.PAO -> BookUiStrings.quizTitle.pao
                                LanguageMode.MYANMAR -> BookUiStrings.quizTitle.myanmar
                                LanguageMode.BILINGUAL -> "${BookUiStrings.quizTitle.myanmar} • ${BookUiStrings.quizTitle.pao}"
                            },
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Score: ${uiState.quizScore} / ${uiState.quizQuestions.size}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    OutlinedButton(onClick = onResetQuiz) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = if (langMode == LanguageMode.PAO) "စမ်ꩻတသာ" else "ပြန်ဖြေမည်")
                    }
                }
            }

            itemsIndexed(
                items = uiState.quizQuestions,
                key = { _, q -> q.id }
            ) { index, question ->
                val selectedOption = uiState.quizAnswers[question.id]
                val answered = selectedOption != null

                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Q${index + 1}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        BilingualTextBlock(
                            text = question.question,
                            languageMode = langMode,
                            style = MaterialTheme.typography.titleMedium
                        )

                        question.options.forEachIndexed { optIndex, optText ->
                            val isSelected = selectedOption == optIndex
                            val isCorrect = optIndex == question.correctIndex
                            val borderColor = when {
                                answered && isCorrect -> CategoryApkColor
                                answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.error
                                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
                            }
                            val bgColor = when {
                                answered && isCorrect -> CategoryApkColor.copy(alpha = 0.12f)
                                answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.35f)
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = bgColor,
                                border = BorderStroke(1.dp, borderColor),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onSelectQuizAnswer(question.id, optIndex) }
                                    .testTag("quiz_${question.id}_opt_$optIndex")
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Text(
                                        text = when (langMode) {
                                            LanguageMode.MYANMAR -> optText.myanmar
                                            LanguageMode.PAO -> optText.pao
                                            LanguageMode.BILINGUAL -> "${optText.myanmar}\n${optText.pao}"
                                        },
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (answered && isCorrect) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Correct",
                                            tint = CategoryApkColor,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    } else if (answered && isSelected) {
                                        Icon(
                                            imageVector = Icons.Filled.Close,
                                            contentDescription = "Wrong",
                                            tint = MaterialTheme.colorScheme.error,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }

                        AnimatedVisibility(visible = answered) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                BilingualTextBlock(
                                    text = question.explanation,
                                    languageMode = langMode,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BookUiStrings
import com.example.model.BilingualText
import com.example.model.Chapter
import com.example.model.ChapterCategory
import com.example.model.Difficulty
import com.example.model.LanguageMode
import com.example.model.ThemeMode
import com.example.ui.theme.CategoryApiKeyColor
import com.example.ui.theme.CategoryApkColor
import com.example.ui.theme.CategoryCodingColor
import com.example.ui.theme.CategoryRecipeColor
import com.example.ui.theme.CodeLineNumber
import com.example.ui.theme.CodeMonoFontFamily
import com.example.ui.theme.CodeTerminalBg
import com.example.ui.theme.CodeTerminalBorder
import com.example.ui.theme.CodeTerminalHeaderBg
import com.example.ui.theme.CodeTextComment
import com.example.ui.theme.CodeTextDefault
import com.example.ui.theme.CodeTextFunction
import com.example.ui.theme.CodeTextKeyword
import com.example.ui.theme.CodeTextString
import kotlinx.coroutines.delay

@Composable
fun LanguageToggleBar(
    selectedMode: LanguageMode,
    onModeSelected: (LanguageMode) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(3.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LanguageMode.entries.forEach { mode ->
                val selected = mode == selectedMode
                val bgColor = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent
                val textColor = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(bgColor)
                        .clickable { onModeSelected(mode) }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("lang_toggle_${mode.name.lowercase()}"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = BookUiStrings.modeDisplayName(mode),
                        style = MaterialTheme.typography.labelMedium,
                        color = textColor,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
fun ThemeModeToggleBar(
    selectedMode: ThemeMode,
    languageMode: LanguageMode,
    onModeSelected: (ThemeMode) -> Unit,
    tagPrefix: String,
    compact: Boolean = false,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(
                ThemeMode.SYSTEM to AppIcons.SettingsBrightness,
                ThemeMode.LIGHT to AppIcons.LightMode,
                ThemeMode.DARK to AppIcons.DarkMode
            ).forEach { (mode, icon) ->
                val isSelected = selectedMode == mode
                val label = BookUiStrings.themeLabel(mode)
                val labelText = if (languageMode == LanguageMode.PAO) label.pao else label.myanmar
                val bgColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent
                val fgColor = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(bgColor)
                        .semantics {
                            role = Role.Tab
                            selected = isSelected
                        }
                        .clickable { onModeSelected(mode) }
                        .minimumInteractiveComponentSize()
                        .padding(horizontal = if (compact) 4.dp else 8.dp, vertical = 8.dp)
                        .testTag("${tagPrefix}_${mode.name.lowercase()}"),
                    contentAlignment = Alignment.Center
                ) {
                    if (compact) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = labelText,
                                tint = fgColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = labelText,
                                style = MaterialTheme.typography.labelSmall,
                                color = fgColor,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = labelText,
                                tint = fgColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = labelText,
                                style = MaterialTheme.typography.labelSmall,
                                color = fgColor,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BilingualTextBlock(
    text: BilingualText,
    languageMode: LanguageMode,
    style: TextStyle = MaterialTheme.typography.bodyLarge,
    color: Color = MaterialTheme.colorScheme.onSurface,
    paoContainerColor: Color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f),
    modifier: Modifier = Modifier
) {
    when (languageMode) {
        LanguageMode.MYANMAR -> {
            Text(
                text = text.myanmar,
                style = style,
                color = color,
                modifier = modifier
            )
        }
        LanguageMode.PAO -> {
            Text(
                text = text.pao,
                style = style,
                color = color,
                modifier = modifier
            )
        }
        LanguageMode.BILINGUAL -> {
            Column(
                modifier = modifier,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LanguageMiniBadge(
                        label = "MM",
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = text.myanmar,
                        style = style,
                        color = color,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(paoContainerColor)
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LanguageMiniBadge(
                        label = "ပအိုဝ်ႏ",
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = text.pao,
                        style = style,
                        color = color,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun LanguageMiniBadge(
    label: String,
    containerColor: Color,
    contentColor: Color
) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = containerColor
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

fun categoryAccentColor(category: ChapterCategory): Color = when (category) {
    ChapterCategory.CODING -> CategoryCodingColor
    ChapterCategory.APK -> CategoryApkColor
    ChapterCategory.API_KEY -> CategoryApiKeyColor
    ChapterCategory.RECIPES -> CategoryRecipeColor
}

@Composable
fun CategoryBadge(
    category: ChapterCategory,
    languageMode: LanguageMode,
    modifier: Modifier = Modifier
) {
    val color = categoryAccentColor(category)
    val label = when (languageMode) {
        LanguageMode.PAO -> BookUiStrings.categoryLabel(category).pao
        else -> BookUiStrings.categoryLabel(category).myanmar
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.35f))
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun DifficultyBadge(
    difficulty: Difficulty,
    languageMode: LanguageMode,
    modifier: Modifier = Modifier
) {
    val label = when (languageMode) {
        LanguageMode.PAO -> BookUiStrings.difficultyLabel(difficulty).pao
        else -> BookUiStrings.difficultyLabel(difficulty).myanmar
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun ChapterListItemCard(
    chapter: Chapter,
    languageMode: LanguageMode,
    isBookmarked: Boolean,
    isCompleted: Boolean,
    onClick: () -> Unit,
    onBookmarkToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = categoryAccentColor(chapter.category)
    ElevatedCard(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f), MaterialTheme.shapes.medium)
            .testTag("chapter_card_${chapter.id}"),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp),
        onClick = onClick
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(accent)
            )
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .background(accent.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = chapter.number.toString(),
                                style = MaterialTheme.typography.labelLarge,
                                color = accent,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        CategoryBadge(category = chapter.category, languageMode = languageMode)
                        DifficultyBadge(difficulty = chapter.difficulty, languageMode = languageMode)
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (isCompleted) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = BookUiStrings.completedBadge.myanmar,
                                tint = CategoryApkColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                        IconButton(
                            onClick = onBookmarkToggle,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("bookmark_btn_${chapter.id}")
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) AppIcons.BookmarkFilled else AppIcons.BookmarkOutlined,
                                contentDescription = "Bookmark",
                                tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                when (languageMode) {
                    LanguageMode.MYANMAR -> {
                        Text(
                            text = chapter.title.myanmar,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = chapter.summary.myanmar,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    LanguageMode.PAO -> {
                        Text(
                            text = chapter.title.pao,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = chapter.summary.pao,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    LanguageMode.BILINGUAL -> {
                        Text(
                            text = chapter.title.myanmar,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = chapter.title.pao,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = chapter.summary.myanmar,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val minLabel = when (languageMode) {
                        LanguageMode.PAO -> "${chapter.readMinutes} ${BookUiStrings.minutesShort.pao}"
                        else -> "${chapter.readMinutes} ${BookUiStrings.minutesShort.myanmar}"
                    }
                    Text(
                        text = minLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    val chLabel = when (languageMode) {
                        LanguageMode.PAO -> "${BookUiStrings.chapterPrefix.pao} ${chapter.number}"
                        else -> "${BookUiStrings.chapterPrefix.myanmar} ${chapter.number}"
                    }
                    Text(
                        text = "$chLabel →",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

@Composable
fun CodeTerminalBlock(
    fileName: String,
    language: String,
    caption: BilingualText?,
    code: String,
    languageMode: LanguageMode,
    modifier: Modifier = Modifier
) {
    val clipboard = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }

    LaunchedEffect(copied) {
        if (copied) {
            delay(1800)
            copied = false
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(CodeTerminalBg)
            .border(1.dp, CodeTerminalBorder, RoundedCornerShape(14.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(CodeTerminalHeaderBg)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFF238636).copy(alpha = 0.25f)
                ) {
                    Text(
                        text = language,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF7EE787),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                Text(
                    text = fileName,
                    style = MaterialTheme.typography.labelMedium.copy(fontFamily = CodeMonoFontFamily),
                    color = CodeTextDefault,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (copied) MaterialTheme.colorScheme.primary else Color(0xFF333432),
                border = BorderStroke(1.dp, CodeTerminalBorder),
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable {
                        clipboard.setText(AnnotatedString(code))
                        copied = true
                    }
                    .testTag("copy_code_$fileName")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = if (copied) Icons.Filled.Check else AppIcons.ContentCopy,
                        contentDescription = "Copy code",
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = if (copied) {
                            if (languageMode == LanguageMode.PAO) BookUiStrings.copied.pao else BookUiStrings.copied.myanmar
                        } else {
                            if (languageMode == LanguageMode.PAO) BookUiStrings.copyCode.pao else BookUiStrings.copyCode.myanmar
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )
                }
            }
        }

        if (caption != null) {
            Text(
                text = when (languageMode) {
                    LanguageMode.MYANMAR -> caption.myanmar
                    LanguageMode.PAO -> caption.pao
                    LanguageMode.BILINGUAL -> "${caption.myanmar} / ${caption.pao}"
                },
                style = MaterialTheme.typography.labelMedium,
                color = CodeTextComment,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CodeTerminalHeaderBg.copy(alpha = 0.6f))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }

        val lines = remember(code) { code.lines() }
        val hScroll = rememberScrollState()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(hScroll)
                .padding(12.dp)
        ) {
            Column(
                modifier = Modifier.padding(end = 12.dp),
                horizontalAlignment = Alignment.End
            ) {
                lines.forEachIndexed { idx, _ ->
                    Text(
                        text = "${idx + 1}",
                        fontFamily = CodeMonoFontFamily,
                        fontSize = 12.sp,
                        lineHeight = 20.sp,
                        color = CodeLineNumber
                    )
                }
            }
            Column {
                lines.forEach { line ->
                    Text(
                        text = highlightCodeLine(line),
                        fontFamily = CodeMonoFontFamily,
                        fontSize = 12.5.sp,
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}

private val kotlinKeywords = setOf(
    "package", "import", "class", "data", "object", "interface", "sealed",
    "fun", "val", "var", "if", "else", "when", "return", "override", "suspend",
    "private", "true", "false", "null", "in", "is", "as", "by"
)

private fun highlightCodeLine(line: String): AnnotatedString = buildAnnotatedString {
    val trimmed = line.trimStart()
    if (trimmed.startsWith("//") || trimmed.startsWith("#") || trimmed.startsWith("<!--")) {
        withStyle(SpanStyle(color = CodeTextComment)) {
            append(line)
        }
        return@buildAnnotatedString
    }

    var i = 0
    while (i < line.length) {
        val ch = line[i]
        when {
            ch == '"' -> {
                val end = line.indexOf('"', startIndex = i + 1).let { if (it == -1) line.length else it + 1 }
                withStyle(SpanStyle(color = CodeTextString)) {
                    append(line.substring(i, end))
                }
                i = end
            }
            ch == '@' -> {
                var end = i + 1
                while (end < line.length && (line[end].isLetterOrDigit() || line[end] == '_')) end++
                withStyle(SpanStyle(color = CodeTextFunction)) {
                    append(line.substring(i, end))
                }
                i = end
            }
            ch.isLetter() || ch == '_' -> {
                var end = i + 1
                while (end < line.length && (line[end].isLetterOrDigit() || line[end] == '_')) end++
                val word = line.substring(i, end)
                val style = when {
                    word in kotlinKeywords -> SpanStyle(color = CodeTextKeyword, fontWeight = FontWeight.Medium)
                    word.first().isUpperCase() -> SpanStyle(color = CodeTextFunction)
                    else -> SpanStyle(color = CodeTextDefault)
                }
                withStyle(style) {
                    append(word)
                }
                i = end
            }
            else -> {
                withStyle(SpanStyle(color = CodeTextDefault)) {
                    append(ch)
                }
                i++
            }
        }
    }
}

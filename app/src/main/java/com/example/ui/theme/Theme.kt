package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val CharcoalGreenColorScheme = darkColorScheme(
    primary = VibrantGreenPrimary,
    onPrimary = VibrantGreenOnPrimary,
    primaryContainer = GreenContainerDark,
    onPrimaryContainer = OnGreenContainerLight,
    secondary = SecondaryMintAccent,
    onSecondary = OnSecondaryDark,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerLight,
    tertiary = TertiaryEmerald,
    onTertiary = OnTertiaryDark,
    tertiaryContainer = TertiaryContainerDark,
    onTertiaryContainer = OnTertiaryContainerLight,
    background = CharcoalBg,
    onBackground = OffWhiteText,
    surface = CharcoalSurface,
    onSurface = OffWhiteText,
    surfaceVariant = CharcoalSurfaceVariant,
    onSurfaceVariant = StoneMutedText,
    surfaceContainerLowest = CharcoalBg,
    surfaceContainerLow = CharcoalSurfaceLow,
    surfaceContainer = CharcoalSurfaceContainer,
    surfaceContainerHigh = CharcoalSurfaceHigh,
    surfaceContainerHighest = CharcoalSurfaceVariant,
    outline = CharcoalOutline,
    outlineVariant = CharcoalOutlineVariant,
    error = TerminalError,
    onError = TerminalOnError,
    errorContainer = TerminalErrorContainer,
    onErrorContainer = TerminalOnErrorContainer
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun CodeBookTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CharcoalGreenColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}

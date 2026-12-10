package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val BlackGreenColorScheme = darkColorScheme(
    primary = GreenPrimary,
    onPrimary = GreenOnPrimary,
    primaryContainer = GreenPrimaryContainer,
    onPrimaryContainer = GreenOnPrimaryContainer,
    secondary = GreenSecondary,
    onSecondary = GreenOnSecondary,
    secondaryContainer = GreenSecondaryContainer,
    onSecondaryContainer = GreenOnSecondaryContainer,
    tertiary = GreenTertiary,
    onTertiary = GreenOnTertiary,
    tertiaryContainer = GreenTertiaryContainer,
    onTertiaryContainer = GreenOnTertiaryContainer,
    background = BlackBackground,
    onBackground = GreenOnBackground,
    surface = BlackSurface,
    onSurface = GreenOnSurface,
    surfaceVariant = BlackSurfaceVariant,
    onSurfaceVariant = GreenMuted,
    surfaceContainerLowest = BlackBackground,
    surfaceContainerLow = BlackSurfaceContainerLow,
    surfaceContainer = BlackSurfaceContainer,
    surfaceContainerHigh = BlackSurfaceContainerHigh,
    surfaceContainerHighest = BlackSurfaceContainerHighest,
    outline = GreenOutline,
    outlineVariant = GreenOutlineVariant,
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
        colorScheme = BlackGreenColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}

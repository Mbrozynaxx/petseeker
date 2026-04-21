package com.petseeker.streetcatlogger.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = SurfaceColor,
    primaryContainer = PrimaryPale,
    onPrimaryContainer = PrimaryDark,
    secondary = Accent,
    onSecondary = SurfaceColor,
    secondaryContainer = AccentLight,
    onSecondaryContainer = AccentDark,
    tertiary = Highlight,
    onTertiary = SurfaceColor,
    tertiaryContainer = HighlightLight,
    onTertiaryContainer = HighlightDark,
    error = ErrorColor,
    background = SurfaceColor,
    surface = SurfaceColor,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    outline = Neutral,
)

@Composable
fun StreetCatTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}

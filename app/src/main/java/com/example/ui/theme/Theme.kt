package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

data class AppThemeColors(
    val isDark: Boolean,
    val bg: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val surfaceHighlight: Color,
    val border: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val primary: Color = VioletPrimary,
    val primaryLight: Color = VioletLight,
    val primaryDark: Color = VioletDark,
    val secondary: Color = CyanAccent,
    val secondaryLight: Color = CyanLight,
    val accent: Color = CyanAccent,
    val error: Color = RoseError,
    val success: Color = EmeraldSuccess,
    val warning: Color = AmberAccent
)

val DarkAppThemeColors = AppThemeColors(
    isDark = true,
    bg = DarkBg,
    surface = DarkSurface,
    surfaceElevated = DarkSurfaceElevated,
    surfaceHighlight = DarkSurfaceHighlight,
    border = DarkBorder,
    textPrimary = TextPrimaryDark,
    textSecondary = TextSecondaryDark,
    textMuted = TextMutedDark
)

val LightAppThemeColors = AppThemeColors(
    isDark = false,
    bg = LightBg,
    surface = LightSurface,
    surfaceElevated = LightSurfaceElevated,
    surfaceHighlight = Color(0xFFE2E8F0),
    border = LightBorder,
    textPrimary = TextPrimaryLight,
    textSecondary = TextSecondaryLight,
    textMuted = Color(0xFF64748B)
)

val LocalAppColors = staticCompositionLocalOf { DarkAppThemeColors }

object AppTheme {
    val colors: AppThemeColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current
}

val themeBg: Color
    @Composable
    @ReadOnlyComposable
    get() = AppTheme.colors.bg

val themeSurface: Color
    @Composable
    @ReadOnlyComposable
    get() = AppTheme.colors.surface

val themeSurfaceElevated: Color
    @Composable
    @ReadOnlyComposable
    get() = AppTheme.colors.surfaceElevated

val themeSurfaceHighlight: Color
    @Composable
    @ReadOnlyComposable
    get() = AppTheme.colors.surfaceHighlight

val themeBorder: Color
    @Composable
    @ReadOnlyComposable
    get() = AppTheme.colors.border

val themeTextPrimary: Color
    @Composable
    @ReadOnlyComposable
    get() = AppTheme.colors.textPrimary

val themeTextSecondary: Color
    @Composable
    @ReadOnlyComposable
    get() = AppTheme.colors.textSecondary

val themeTextMuted: Color
    @Composable
    @ReadOnlyComposable
    get() = AppTheme.colors.textMuted

private val DarkColorScheme = darkColorScheme(
    primary = VioletPrimary,
    onPrimary = Color.White,
    primaryContainer = VioletDark,
    onPrimaryContainer = Color.White,
    secondary = CyanAccent,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF164E63),
    onSecondaryContainer = CyanLight,
    tertiary = FuchsiaAccent,
    background = DarkBg,
    onBackground = TextPrimaryDark,
    surface = DarkSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = DarkSurfaceElevated,
    onSurfaceVariant = TextSecondaryDark,
    outline = DarkBorder,
    error = RoseError,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = VioletPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEDE9FE),
    onPrimaryContainer = VioletDark,
    secondary = CyanAccent,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCFFAFE),
    onSecondaryContainer = Color(0xFF155E75),
    tertiary = FuchsiaAccent,
    background = LightBg,
    onBackground = TextPrimaryLight,
    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightSurfaceElevated,
    onSurfaceVariant = TextSecondaryLight,
    outline = LightBorder,
    error = RoseError,
    onError = Color.White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // Dark-first by default as specified in prompt
    dynamicColor: Boolean = false, // Keep intentional brand colors
    content: @Composable () -> Unit,
) {
    val appColors = if (darkTheme) DarkAppThemeColors else LightAppThemeColors
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    CompositionLocalProvider(LocalAppColors provides appColors) {
        MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
    }
}

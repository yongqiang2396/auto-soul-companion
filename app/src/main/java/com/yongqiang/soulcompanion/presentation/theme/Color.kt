package com.yongqiang.soulcompanion.presentation.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Light color scheme
private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF4A90E8),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD6E8FF),
    onPrimaryContainer = Color(0xFF002B5C),
    secondary = Color(0xFF5E6270),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE2E2F5),
    onSecondaryContainer = Color(0xFF1A1D29),
    tertiary = Color(0xFF7C5A9E),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF0DFFF),
    onTertiaryContainer = Color(0xFF2D1349),
    error = Color(0xFFBA1A1A),
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = Color(0xFFFEFBFF),
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFFEFBFF),
    onSurface = Color(0xFF1C1B1F),
    surfaceVariant = Color(0xFFE2E2F5),
    onSurfaceVariant = Color(0xFF45464F),
    outline = Color(0xFF767680),
    outlineVariant = Color(0xFFC6C6D0),
    shadow = Color.Black,
    scrim = Color.Black,
    inverseSurface = Color(0xFF313034),
    inverseOnSurface = Color(0xFFF4EFF4),
    inversePrimary = Color(0xFFAAC9FF),
    surfaceTint = Color(0xFF4A90E8)
)

// Dark color scheme
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFAAC9FF),
    onPrimary = Color(0xFF002B5C),
    primaryContainer = Color(0xFF00428A),
    onPrimaryContainer = Color(0xFFD6E8FF),
    secondary = Color(0xFFC6C6D0),
    onSecondary = Color(0xFF1A1D29),
    secondaryContainer = Color(0xFF45464F),
    onSecondaryContainer = Color(0xFFE2E2F5),
    tertiary = Color(0xFFD8BCF9),
    onTertiary = Color(0xFF2D1349),
    tertiaryContainer = Color(0xFF432763),
    onTertiaryContainer = Color(0xFFF0DFFF),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF1C1B1F),
    onBackground = Color(0xFFE6E1E5),
    surface = Color(0xFF1C1B1F),
    onSurface = Color(0xFFE6E1E5),
    surfaceVariant = Color(0xFF45464F),
    onSurfaceVariant = Color(0xFFC6C6D0),
    outline = Color(0xFF90909A),
    outlineVariant = Color(0xFF45464F),
    shadow = Color.Black,
    scrim = Color.Black,
    inverseSurface = Color(0xFFE6E1E5),
    inverseOnSurface = Color(0xFF313034),
    inversePrimary = Color(0xFF4A90E8),
    surfaceTint = Color(0xFFAAC9FF)
)

@Composable
fun provideColorScheme(isDark: Boolean): ColorScheme {
    return if (isDark) DarkColorScheme else LightColorScheme
}
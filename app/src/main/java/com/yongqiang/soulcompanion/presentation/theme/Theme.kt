package com.yongqiang.soulcompanion.presentation.theme

import android.app.Activity
import android.content.res.Configuration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat

@Composable
fun SoulCompanionTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = provideColorScheme(darkTheme)
    val view = LocalView.current
    val context = LocalContext.current

    // Sync system bar colors with theme
    SideEffect {
        val activity = (context as? Activity) ?: return@SideEffect
        val windowInsetsController = WindowCompat.getInsetsController(activity.window, view)
        windowInsetsController.isAppearanceLightStatusBars = !darkTheme
        windowInsetsController.isAppearanceLightNavigationBars = !darkTheme
        activity.window.statusBarColor = colorScheme.background.toArgb()
        activity.window.navigationBarColor = colorScheme.background.toArgb()
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}

@Composable
fun isSystemInDarkTheme(): Boolean {
    val configuration = LocalContext.current.resources.configuration
    return (configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
}

// Helper extensions
@Composable
fun SurfaceContainer(
    modifier: androidx.compose.ui.Modifier = androidx.compose.ui.Modifier,
    color: Color = androidx.compose.material3.MaterialTheme.colorScheme.surfaceContainer,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier,
        color = color,
        tonalElevation = 0.dp,
        content = content
    )
}

@Composable
fun SurfaceContainerHigh(
    modifier: androidx.compose.ui.Modifier = androidx.compose.ui.Modifier,
    color: Color = androidx.compose.material3.MaterialTheme.colorScheme.surfaceContainerHigh,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier,
        color = color,
        tonalElevation = 0.dp,
        content = content
    )
}
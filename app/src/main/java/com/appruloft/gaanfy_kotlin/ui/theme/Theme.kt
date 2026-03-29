package com.appruloft.gaanfy_kotlin.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF4F46E5),
    onPrimary = Color(0xFFFFFFFF),
    secondary = Color(0xFF14B8A6),
    onSecondary = Color(0xFFFFFFFF),
    tertiary = Color(0xFFFF7A59),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFF5F7FF),
    onBackground = Color(0xFF15172B),
    surface = Color(0xFFFDFDFF),
    onSurface = Color(0xFF15172B),
    surfaceVariant = Color(0xFFE7EAFB),
    onSurfaceVariant = Color(0xFF5F6482),
    outline = Color(0xFFB6BDD9),
    primaryContainer = Color(0xFFDCD8FF),
    secondaryContainer = Color(0xFFD9FFFB),
    tertiaryContainer = Color(0xFFFFDFD6)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8C83FF),
    onPrimary = Color(0xFF111325),
    secondary = Color(0xFF5EEAD4),
    onSecondary = Color(0xFF072420),
    tertiary = Color(0xFFFFB089),
    onTertiary = Color(0xFF321206),
    background = Color(0xFF0C1020),
    onBackground = Color(0xFFF2F4FF),
    surface = Color(0xFF14192D),
    onSurface = Color(0xFFF2F4FF),
    surfaceVariant = Color(0xFF232842),
    onSurfaceVariant = Color(0xFFB8C1E6),
    outline = Color(0xFF566087),
    primaryContainer = Color(0xFF302A63),
    secondaryContainer = Color(0xFF103B37),
    tertiaryContainer = Color(0xFF583423)
)

@Composable
fun GaanfyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = GaanfyTypography,
        content = content
    )
}

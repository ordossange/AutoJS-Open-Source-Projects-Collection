package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MarinaDarkColorScheme = darkColorScheme(
    primary = MarinaPrimary,
    onPrimary = Color.White,
    primaryContainer = MarinaPrimaryDark,
    onPrimaryContainer = Color.White,
    secondary = MarinaSecondary,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF083344),
    onSecondaryContainer = MarinaSecondary,
    tertiary = MarinaTertiary,
    onTertiary = Color.Black,
    background = MarinaBackground,
    onBackground = MarinaTextPrimary,
    surface = MarinaSurface,
    onSurface = MarinaTextPrimary,
    surfaceVariant = MarinaSurfaceVariant,
    onSurfaceVariant = MarinaTextSecondary,
    outline = MarinaBorder,
    outlineVariant = MarinaBorderGlow
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // We enforce the sleek cybernetic dark theme for Marina AI platform
    MaterialTheme(
        colorScheme = MarinaDarkColorScheme,
        typography = Typography,
        content = content
    )
}

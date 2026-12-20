package com.reflow.reader.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat

private val LightColors = lightColorScheme(
    primary = Color(0xFF1F5A4B),
    onPrimary = Color(0xFFFFFCF4),
    primaryContainer = Color(0xFFD9ECE3),
    onPrimaryContainer = Color(0xFF0C3A30),
    secondary = Color(0xFFB45F3C),
    onSecondary = Color(0xFFFFFBF7),
    secondaryContainer = Color(0xFFF9E2D6),
    onSecondaryContainer = Color(0xFF4A1F10),
    tertiary = Color(0xFF5D6F73),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFDDE9EC),
    onTertiaryContainer = Color(0xFF22373B),
    background = Color(0xFFF6F1E7),
    onBackground = Color(0xFF222824),
    surface = Color(0xFFFFFDF8),
    onSurface = Color(0xFF222824),
    surfaceVariant = Color(0xFFEEE7DA),
    onSurfaceVariant = Color(0xFF666C64),
    surfaceTint = Color(0xFF1F5A4B),
    inverseSurface = Color(0xFF2E3733),
    inverseOnSurface = Color(0xFFF2F3EC),
    inversePrimary = Color(0xFF9CD2C1),
    outline = Color(0xFF8A9087),
    outlineVariant = Color(0xFFDDD8CC),
    scrim = Color(0x99000000),
    surfaceBright = Color(0xFFFFFDF8),
    surfaceDim = Color(0xFFDFDACF),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFCF8F1),
    surfaceContainer = Color(0xFFF4EFE5),
    surfaceContainerHigh = Color(0xFFEEE9DF),
    surfaceContainerHighest = Color(0xFFE8E3D8),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF9BD3C1),
    onPrimary = Color(0xFF0B3A2F),
    primaryContainer = Color(0xFF174B3E),
    onPrimaryContainer = Color(0xFFC6E9DD),
    secondary = Color(0xFFF0B69A),
    onSecondary = Color(0xFF4B2011),
    secondaryContainer = Color(0xFF63321F),
    onSecondaryContainer = Color(0xFFFFDBCB),
    tertiary = Color(0xFFB7CBD0),
    onTertiary = Color(0xFF22373B),
    tertiaryContainer = Color(0xFF344A4E),
    onTertiaryContainer = Color(0xFFD3E7EB),
    background = Color(0xFF111815),
    onBackground = Color(0xFFE4EAE4),
    surface = Color(0xFF1A2320),
    onSurface = Color(0xFFE4EAE4),
    surfaceVariant = Color(0xFF28332F),
    onSurfaceVariant = Color(0xFFB6C2BA),
    surfaceTint = Color(0xFF9BD3C1),
    inverseSurface = Color(0xFFE4EAE4),
    inverseOnSurface = Color(0xFF2A332F),
    inversePrimary = Color(0xFF1F5A4B),
    outline = Color(0xFF88958C),
    outlineVariant = Color(0xFF34423C),
    scrim = Color(0xCC000000),
    surfaceBright = Color(0xFF34403B),
    surfaceDim = Color(0xFF111815),
    surfaceContainerLowest = Color(0xFF0C1210),
    surfaceContainerLow = Color(0xFF171F1C),
    surfaceContainer = Color(0xFF1C2622),
    surfaceContainerHigh = Color(0xFF222D28),
    surfaceContainerHighest = Color(0xFF2A3631),
)

private val DefaultTypography = Typography()

private val ReflowTypography = Typography(
    displayLarge = DefaultTypography.displayLarge.copy(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
    ),
    displayMedium = DefaultTypography.displayMedium.copy(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
    ),
    displaySmall = DefaultTypography.displaySmall.copy(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.SemiBold,
    ),
    headlineLarge = DefaultTypography.headlineLarge.copy(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
    ),
    headlineMedium = DefaultTypography.headlineMedium.copy(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
    ),
    headlineSmall = DefaultTypography.headlineSmall.copy(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        letterSpacing = (-0.2).sp,
    ),
    titleLarge = DefaultTypography.titleLarge.copy(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
    ),
    titleMedium = DefaultTypography.titleMedium.copy(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    ),
    titleSmall = DefaultTypography.titleSmall.copy(
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    bodyLarge = DefaultTypography.bodyLarge.copy(
        fontSize = 15.sp,
        lineHeight = 23.sp,
    ),
    bodyMedium = DefaultTypography.bodyMedium.copy(
        fontSize = 14.sp,
        lineHeight = 21.sp,
    ),
    bodySmall = DefaultTypography.bodySmall.copy(
        fontSize = 12.sp,
        lineHeight = 18.sp,
    ),
    labelLarge = DefaultTypography.labelLarge.copy(
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 19.sp,
    ),
    labelMedium = DefaultTypography.labelMedium.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 17.sp,
    ),
    labelSmall = DefaultTypography.labelSmall.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 15.sp,
    ),
)

private val ReflowShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

@Composable
fun ReflowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !darkTheme
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
    }
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = ReflowTypography,
        shapes = ReflowShapes,
        content = content,
    )
}

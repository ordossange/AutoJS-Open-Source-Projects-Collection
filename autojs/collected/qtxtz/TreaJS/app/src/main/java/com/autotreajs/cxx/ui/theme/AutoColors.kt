package com.autotreajs.cxx.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * TreaJs 主题色板 - 参考 Auto.js Pro 的深绿色系
 * 使用 Material Design 3 风格，支持明/暗两套配色
 */
object AutoColors {
    // 品牌主色 - Auto.js 风格绿色
    val Primary = Color(0xFF4CAF50)
    val PrimaryDark = Color(0xFF388E3C)
    val PrimaryLight = Color(0xFF81C784)
    val OnPrimary = Color(0xFFFFFFFF)

    // 次品牌色 - 蓝紫色
    val Secondary = Color(0xFF2196F3)
    val SecondaryDark = Color(0xFF1565C0)
    val OnSecondary = Color(0xFFFFFFFF)

    // 强调色 - 橙色（用于悬浮窗、录制等状态）
    val Accent = Color(0xFFFF9800)
    val OnAccent = Color(0xFFFFFFFF)

    // 错误色
    val Error = Color(0xFFE53935)
    val ErrorLight = Color(0xFFFFCDD2)
    val OnError = Color(0xFFFFFFFF)

    // 警告色
    val Warning = Color(0xFFFFA000)
    val Success = Color(0xFF43A047)
    val Info = Color(0xFF1E88E5)

    // 暗色背景
    val DarkBg = Color(0xFF121212)
    val DarkSurface = Color(0xFF1E1E1E)
    val DarkSurfaceElevated = Color(0xFF252525)
    val DarkBorder = Color(0xFF3A3A3A)
    val DarkDivider = Color(0xFF2A2A2A)

    // 亮色背景
    val LightBg = Color(0xFFF5F5F5)
    val LightSurface = Color(0xFFFFFFFF)
    val LightSurfaceElevated = Color(0xFFFAFAFA)
    val LightBorder = Color(0xFFE0E0E0)
    val LightDivider = Color(0xFFEEEEEE)

    // 文本 - 暗色模式
    val DarkText = Color(0xFFE8E8E8)
    val DarkTextSecondary = Color(0xFF9E9E9E)
    val DarkTextHint = Color(0xFF616161)

    // 文本 - 亮色模式
    val LightText = Color(0xFF212121)
    val LightTextSecondary = Color(0xFF616161)
    val LightTextHint = Color(0xFF9E9E9E)

    // 代码语法高亮色
    val CodeKeyword = Color(0xFFC792EA)
    val CodeString = Color(0xFFC3E88D)
    val CodeNumber = Color(0xFFF78C6C)
    val CodeComment = Color(0xFF546E7A)
    val CodeFunction = Color(0xFF82AAFF)
    val CodeType = Color(0xFFFFCB6B)
    val CodeVariable = Color(0xFFF07178)
}

/**
 * 主题配置
 */
data class ThemeColors(
    val background: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val primary: Color,
    val primaryDark: Color,
    val secondary: Color,
    val accent: Color,
    val text: Color,
    val textSecondary: Color,
    val textHint: Color,
    val border: Color,
    val divider: Color,
    val error: Color,
    val warning: Color,
    val success: Color,
    val isDark: Boolean
)

/**
 * 获取当前主题配置
 */
fun getTheme(isDark: Boolean): ThemeColors = if (isDark) darkTheme else lightTheme

private val darkTheme = ThemeColors(
    background = AutoColors.DarkBg,
    surface = AutoColors.DarkSurface,
    surfaceElevated = AutoColors.DarkSurfaceElevated,
    primary = AutoColors.Primary,
    primaryDark = AutoColors.PrimaryDark,
    secondary = AutoColors.Secondary,
    accent = AutoColors.Accent,
    text = AutoColors.DarkText,
    textSecondary = AutoColors.DarkTextSecondary,
    textHint = AutoColors.DarkTextHint,
    border = AutoColors.DarkBorder,
    divider = AutoColors.DarkDivider,
    error = AutoColors.Error,
    warning = AutoColors.Warning,
    success = AutoColors.Success,
    isDark = true
)

private val lightTheme = ThemeColors(
    background = AutoColors.LightBg,
    surface = AutoColors.LightSurface,
    surfaceElevated = AutoColors.LightSurfaceElevated,
    primary = AutoColors.PrimaryDark,
    primaryDark = AutoColors.Primary,
    secondary = AutoColors.SecondaryDark,
    accent = AutoColors.Accent,
    text = AutoColors.LightText,
    textSecondary = AutoColors.LightTextSecondary,
    textHint = AutoColors.LightTextHint,
    border = AutoColors.LightBorder,
    divider = AutoColors.LightDivider,
    error = AutoColors.Error,
    warning = AutoColors.Warning,
    success = AutoColors.Success,
    isDark = false
)

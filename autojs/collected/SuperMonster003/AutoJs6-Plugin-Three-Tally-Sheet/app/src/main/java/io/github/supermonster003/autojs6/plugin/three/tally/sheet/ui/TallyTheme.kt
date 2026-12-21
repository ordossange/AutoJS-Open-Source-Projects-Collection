package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui

import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.HostAppearanceReader
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.TallyPalette

/**
 * The plugin theme for screens that compose their own content (the viewer of roadmap P3.1): the palette of the hosting
 * [AppearanceActivity] (roadmap P4.1, standalone settings specification section 6), or one resolved from the saved
 * appearance when the host Activity is not one.
 * zh-CN: 自行组合内容的界面 (路线图 P3.1 的查看器) 所用的插件主题: 取所在 [AppearanceActivity] 的调色板 (路线图 P4.1, 独立设置规范第 6 节),
 * 所在 Activity 不是它时按已保存的外观解析.
 */
@Composable
internal fun TallyTheme(content: @Composable () -> Unit) {
    val context = LocalContext.current
    val activity = LocalActivity.current as? AppearanceActivity
    val palette = activity?.palette ?: remember(context) {
        TallyPalette.resolve(AppearancePreferences.resolve(context, HostAppearanceReader.cached(context)))
    }
    TallyAppTheme(palette, content)
}

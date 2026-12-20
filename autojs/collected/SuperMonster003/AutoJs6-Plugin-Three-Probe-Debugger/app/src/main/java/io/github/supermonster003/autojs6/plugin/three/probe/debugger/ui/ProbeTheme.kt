package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.HostAppearanceReader
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.ProbePalette

/**
 * The theme of a screen that is not a [StandaloneActivity] (the pairing confirmation of roadmap P3.5): the same
 * neutral surfaces and HCT accent as the plugin's screens (roadmap P4.2, standalone settings specification section 6),
 * resolved once from the saved appearance and the last host snapshot.
 * zh-CN: 非 [StandaloneActivity] 界面 (路线图 P3.5 的配对确认) 的主题: 与插件界面相同的中性表面与 HCT 主题色 (路线图 P4.2, 独立设置规范
 * 第 6 节), 按已保存的外观与最近一次宿主快照解析一次.
 */
@Composable
internal fun ProbeTheme(content: @Composable () -> Unit) {
    val context = LocalContext.current
    val palette = remember { ProbePalette.resolve(AppearancePreferences.resolve(context, HostAppearanceReader.cached(context))) }
    ProbeAppTheme(palette, content)
}

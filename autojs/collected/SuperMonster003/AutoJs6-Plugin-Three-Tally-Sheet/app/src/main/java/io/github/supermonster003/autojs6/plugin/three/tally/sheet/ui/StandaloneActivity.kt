package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui

import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.TextUtils
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import androidx.core.graphics.drawable.toDrawable
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.ApplicationNightModeSync
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.HostAppearance
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.HostAppearanceReader
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.LauncherIcons
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.TallyPalette
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.wrap
import java.lang.ref.WeakReference

internal val LocalTallyPalette = staticCompositionLocalOf<TallyPalette> { error("TallyPalette is only available inside TallyAppTheme") }

/** Type roles of the standalone settings specification (section 3), in sp. zh-CN: 独立设置规范第 3 节的文字角色, 以 sp 计. */
internal val TallyTypography: Typography = Typography().let { defaults ->
    defaults.copy(
        titleLarge = defaults.titleLarge.copy(fontSize = 20.sp, lineHeight = 28.sp, fontWeight = FontWeight.Medium),
        titleMedium = defaults.titleMedium.copy(fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.Medium),
        bodyLarge = defaults.bodyLarge.copy(fontSize = 16.sp, lineHeight = 24.sp, fontWeight = FontWeight.Normal),
        bodyMedium = defaults.bodyMedium.copy(fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Normal),
        bodySmall = defaults.bodySmall.copy(fontSize = 13.sp, lineHeight = 18.sp, fontWeight = FontWeight.Normal),
        labelLarge = defaults.labelLarge.copy(fontSize = 14.sp, lineHeight = 20.sp, fontWeight = FontWeight.Medium),
        labelMedium = defaults.labelMedium.copy(fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Normal),
    )
}

/**
 * Material 3 theme of the plugin's screens. The layout direction comes from the resolved locale: an Activity recreated
 * after an in-app language change may keep the previous View direction while its resources already use the new one.
 * zh-CN: 插件界面的 Material 3 主题. 布局方向取自解析后的区域: 应用内切换语言后重建的 Activity 可能仍沿用旧的 View 方向, 而资源已是新语言.
 */
@Composable
internal fun TallyAppTheme(palette: TallyPalette, content: @Composable () -> Unit) {
    val scheme = remember(palette) { palette.colorScheme() }
    val configuration = LocalConfiguration.current
    val direction = remember(configuration) {
        if (TextUtils.getLayoutDirectionFromLocale(configuration.locales[0]) == View.LAYOUT_DIRECTION_RTL) LayoutDirection.Rtl else LayoutDirection.Ltr
    }
    CompositionLocalProvider(LocalTallyPalette provides palette, LocalLayoutDirection provides direction) {
        MaterialTheme(colorScheme = scheme, typography = TallyTypography, content = content)
    }
}

/**
 * Base of every plugin screen (roadmap D41, P4.1, standalone settings specification section 7), adapted from 3-Paper PDF
 * (itself from 3-Macaw Speech): the appearance (language, night mode, theme color) follows AutoJs6 through the official
 * settings Provider unless the plugin's settings override it. The Activity is recreated only when the effective
 * appearance changed, and never while [holdsAppearance] says an edit draft must not be interrupted (the change waits for
 * the next resume). The viewer extends it directly and composes its own content; the toolbox screens extend
 * [StandaloneActivity].
 * zh-CN: 插件全部界面的基类 (路线图 D41, P4.1, 独立设置规范第 7 节), 改编自 3-Paper PDF (源自 3-Macaw Speech): 外观 (语言, 夜间模式, 主题色)
 * 经官方设置 Provider 跟随 AutoJs6, 除非插件设置另有选择. 只在有效外观变化时重建 Activity, 且 [holdsAppearance] 表示编辑草稿不应被打断时
 * 不重建 (留待下次恢复). 查看器直接继承它并自行组合内容; 工具箱界面继承 [StandaloneActivity].
 */
abstract class AppearanceActivity : ComponentActivity() {
    internal lateinit var appearance: HostAppearance
        private set
    internal lateinit var palette: TallyPalette
        private set
    private var refreshGeneration = 0

    override fun attachBaseContext(newBase: Context) {
        ApplicationNightModeSync.sync(newBase)
        appearance = AppearancePreferences.resolve(newBase, HostAppearanceReader.cached(newBase))
        super.attachBaseContext(appearance.wrap(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        palette = TallyPalette.resolve(appearance)
        applyWindowAppearance()
        super.onCreate(savedInstanceState)
        LauncherIcons.normalizeAsync(this)
    }

    /** True while the screen must not be recreated for an appearance change. zh-CN: 为真时不因外观变化重建界面. */
    protected open fun holdsAppearance(): Boolean = false

    override fun onResume() {
        super.onResume()
        refreshIfChanged(AppearancePreferences.resolve(this, HostAppearanceReader.cached(this)))
        val expected = ++refreshGeneration
        val owner = WeakReference(this)
        val application = applicationContext
        HostAppearanceReader.worker.execute {
            val snapshot = HostAppearanceReader.read(application)
            main.post {
                owner.get()?.takeIf { !it.isFinishing && !it.isDestroyed && it.refreshGeneration == expected }?.let { activity ->
                    HostAppearanceReader.accept(application, snapshot)
                    activity.refreshIfChanged(AppearancePreferences.resolve(application, snapshot))
                }
            }
        }
    }

    override fun onPause() {
        refreshGeneration++
        super.onPause()
    }

    override fun onDestroy() {
        refreshGeneration++
        super.onDestroy()
    }

    /** Called by the settings screen after a confirmed appearance change. zh-CN: 设置页确认外观变化后调用. */
    internal fun applyAppearanceChange() {
        refresh(AppearancePreferences.resolve(this, HostAppearanceReader.cached(this)))
    }

    /** A changed night mode reaches the system before the screen is recreated, so both land together. zh-CN: 夜间模式的变化先交给系统再重建界面, 两者同时生效. */
    override fun recreate() {
        ApplicationNightModeSync.sync(this)
        super.recreate()
    }

    private fun refreshIfChanged(next: HostAppearance) {
        if (holdsAppearance() || isFinishing || isDestroyed) return
        refresh(next)
    }

    /** An unchanged appearance may still change the recorded night mode, see [ApplicationNightModeSync.pending]. zh-CN: 外观未变时记录的夜间模式仍可能要变. */
    private fun refresh(next: HostAppearance) {
        if (next != appearance) recreate() else ApplicationNightModeSync.sync(this)
    }

    private fun applyWindowAppearance() {
        val transparent = android.graphics.Color.TRANSPARENT
        if (appearance.dark) {
            enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(transparent), navigationBarStyle = SystemBarStyle.dark(transparent))
        } else {
            // Below API 26 the navigation bar icons cannot turn dark (specification section 12): the light style then
            // paints the dark scrim behind them. zh-CN: API 26 以下导航栏图标无法变深 (规范第 12 节), 亮色样式此时以深色底衬托.
            enableEdgeToEdge(
                statusBarStyle = SystemBarStyle.light(transparent, transparent),
                navigationBarStyle = SystemBarStyle.light(transparent, DARK_NAVIGATION_SCRIM),
            )
        }
        window.setBackgroundDrawable(palette.background.toDrawable())
    }

    private companion object {
        val main = Handler(Looper.getMainLooper())

        /** The scrim AndroidX uses behind light icons it cannot darken. zh-CN: AndroidX 在无法变深的浅色图标后使用的底色. */
        const val DARK_NAVIGATION_SCRIM = 0x801b1b1b.toInt()
    }
}

/**
 * A toolbox screen: [AppearanceActivity] with the plugin theme around [Content]. Test tags double as resource ids, so
 * the device scripts find controls in any language (uiautomator).
 * zh-CN: 工具箱界面: 带插件主题包裹 [Content] 的 [AppearanceActivity]. 测试标签同时作为资源 id, 设备脚本可以不依赖界面语言找到控件 (uiautomator).
 */
abstract class StandaloneActivity : AppearanceActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TallyAppTheme(palette) {
                Box(Modifier.fillMaxSize().semantics { testTagsAsResourceId = true }) { Content() }
            }
        }
    }

    @Composable
    protected abstract fun Content()
}

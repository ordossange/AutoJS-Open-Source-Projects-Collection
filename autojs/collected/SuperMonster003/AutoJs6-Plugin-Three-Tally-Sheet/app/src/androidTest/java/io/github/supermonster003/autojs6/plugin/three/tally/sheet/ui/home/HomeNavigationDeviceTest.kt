package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.home

import android.content.res.Configuration
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.EncodingDetector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.ToolboxTestEnvironment
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.RecentFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.StorageAccess
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolboxPreferences
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.nio.charset.Charset
import java.util.Locale

/**
 * The navigation and the settings of the plugin's own screens on a device (roadmap P4.1): home, settings and release
 * history open and close with the top bar and the system back; the output folder, the csv encodings, the byte order
 * mark and the language chosen in the settings are kept across a restart; the read encoding chosen in the settings is
 * the encoding a short csv without a clear encoding is read with, through the real preferences (appendix D Q42 (b),
 * Q74); the recent files of home can be removed one by one and cleared. Adapted from 3-Paper PDF.
 * zh-CN: 在设备上测试插件自身界面的导航与设置 (路线图 P4.1): 首页, 设置与发行历史都能经顶栏与系统返回打开和关闭; 设置中选择的输出目录,
 * csv 编码, 字节顺序标记与语言在重启后仍被保留; 设置中选择的读取编码经真实的偏好设置成为编码不明确的短 csv 的读取编码 (附录 D Q42 (b),
 * Q74); 首页的最近文件可逐个移除, 也可清空. 改编自 3-Paper PDF.
 */
@RunWith(AndroidJUnit4::class)
class HomeNavigationDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val environment = ToolboxTestEnvironment("home-navigation-test")

    private val context get() = environment.context

    @Before
    fun setUp() {
        environment.prepare()
    }

    @After
    fun tearDown() {
        environment.restore()
    }

    @Test
    fun everyScreenOpensAndGoesBack() {
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            awaitTag("tally.home")
            assertEquals(HomeActivity.ROUTE_HOME, route(scenario))
            // The storage card shows exactly while all files access is missing. zh-CN: 存储卡片仅在缺少所有文件访问权限时出现.
            assertEquals(!StorageAccess.granted(context), compose.onAllNodesWithTag("tally.home.storage").fetchSemanticsNodes().isNotEmpty())

            click("tally.home.settings")
            awaitTag("tally.settings")
            assertEquals(HomeActivity.ROUTE_SETTINGS, route(scenario))
            reveal("tally.settings.releaseHistory").performClick()
            awaitTag("tally.releaseHistory.list")
            assertEquals(HomeActivity.ROUTE_HISTORY, route(scenario))

            // The top bar goes back to the settings, the system back to home. zh-CN: 顶栏返回到设置, 系统返回到首页.
            click("tally.topBar.back")
            awaitTag("tally.settings")
            assertEquals(HomeActivity.ROUTE_SETTINGS, route(scenario))
            systemBack(scenario)
            awaitTag("tally.home")
            assertEquals(HomeActivity.ROUTE_HOME, route(scenario))

            // The settings close with the top bar too. zh-CN: 设置页同样可经顶栏关闭.
            click("tally.home.settings")
            awaitTag("tally.settings")
            click("tally.topBar.back")
            awaitTag("tally.home")
            assertEquals(HomeActivity.ROUTE_HOME, route(scenario))
        }
    }

    @Test
    fun theOutputFolderTheEncodingsAndTheMarkAreKept() {
        val chosen = File(environment.root, "chosen").apply { mkdirs() }
        ToolboxPreferences.setOutputFolder(context, chosen)
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            awaitTag("tally.home")
            click("tally.home.settings")
            awaitTag("tally.settings")
            awaitText("tally.settings.outputFolder", chosen.absolutePath)

            choose("tally.settings.outputFolder", "tally.dialog.outputFolder", 0)
            awaitCondition { ToolboxPreferences.chosenOutputFolder(context) == null }
            var fallback = ""
            scenario.onActivity { fallback = it.getString(R.string.settings_output_folder_default) }
            awaitText("tally.settings.outputFolder", fallback)

            choose("tally.settings.csvRead", "tally.dialog.csvRead", ToolboxPreferences.ENCODINGS.indexOf(BIG5))
            awaitCondition { ToolboxPreferences.csvReadEncoding(context) == BIG5 }
            awaitText("tally.settings.csvRead", BIG5)

            choose("tally.settings.csvWrite", "tally.dialog.csvWrite", ToolboxPreferences.ENCODINGS.indexOf(GB18030))
            awaitCondition { ToolboxPreferences.csvWriteEncoding(context) == GB18030 }
            awaitText("tally.settings.csvWrite", GB18030)

            assertEquals(ToggleableState.On, toggle("tally.settings.csvBom"))
            reveal("tally.settings.csvBom").performClick()
            awaitCondition { !ToolboxPreferences.csvBom(context) }
            assertEquals(ToggleableState.Off, toggle("tally.settings.csvBom"))
        }

        // A new start reads everything back. zh-CN: 重新启动后全部仍被读回.
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            awaitTag("tally.home")
            click("tally.home.settings")
            awaitTag("tally.settings")
            var fallback = ""
            scenario.onActivity { fallback = it.getString(R.string.settings_output_folder_default) }
            awaitText("tally.settings.outputFolder", fallback)
            awaitText("tally.settings.csvRead", BIG5)
            awaitText("tally.settings.csvWrite", GB18030)
            assertEquals(ToggleableState.Off, toggle("tally.settings.csvBom"))
        }
        assertNull(ToolboxPreferences.chosenOutputFolder(context))
        assertEquals(BIG5, ToolboxPreferences.csvReadEncoding(context))
        assertEquals(GB18030, ToolboxPreferences.csvWriteEncoding(context))
        assertFalse(ToolboxPreferences.csvBom(context))
    }

    @Test
    fun theReadEncodingOfTheSettingsIsTheFallbackOfShortCsv() {
        // The bytes are GB18030; nothing in a few short lines decides the encoding. zh-CN: 字节为 GB18030; 几行短文本不足以判定编码.
        val short = "名称,数量\n苹果,12\n香蕉,300\n".toByteArray(Charset.forName(GB18030))
        assertTrue(ToolboxPreferences.setCsvReadEncoding(context, GB18030))
        assertEquals(GB18030, EncodingDetector.detect(short, short.size, complete = true).name)
        ActivityScenario.launch(HomeActivity::class.java).use {
            awaitTag("tally.home")
            click("tally.home.settings")
            awaitTag("tally.settings")
            choose("tally.settings.csvRead", "tally.dialog.csvRead", ToolboxPreferences.ENCODINGS.indexOf(BIG5))
            awaitCondition { ToolboxPreferences.csvReadEncoding(context) == BIG5 }
        }
        val detected = EncodingDetector.detect(short, short.size, complete = true)
        assertEquals(BIG5, detected.name)
        assertEquals(EncodingDetector.CONFIDENCE_FALLBACK, detected.confidence, 0.0)
        // A csv whose encoding is clear is not affected. zh-CN: 编码明确的 csv 不受影响.
        val utf8 = "名称,数量\n".toByteArray(Charsets.UTF_8)
        assertEquals("UTF-8", EncodingDetector.detect(utf8, utf8.size, complete = true).name)
    }

    @Test
    fun theRecentFilesCanBeRemovedAndCleared() {
        val first = File(environment.root, "first.xlsx").apply { writeBytes(byteArrayOf(0x50, 0x4B, 0x05, 0x06)) }
        val second = File(environment.root, "second.csv").apply { writeText("a,b\n1,2\n") }
        RecentFiles.clear(context)
        RecentFiles.add(context, first)
        RecentFiles.add(context, second)
        ActivityScenario.launch(HomeActivity::class.java).use {
            awaitInHome("tally.home.recent.${first.name}")
            awaitInHome("tally.home.recent.${second.name}")

            click("tally.home.recent.${second.name}.remove")
            compose.waitUntil(TIMEOUT_MILLIS) { compose.onAllNodesWithTag("tally.home.recent.${second.name}").fetchSemanticsNodes().isEmpty() }
            assertEquals(listOf(first.absolutePath), RecentFiles.read(context).map { it.absolutePath })

            click("tally.home.recent.clear")
            awaitInHome("tally.home.recent.empty")
            assertTrue(RecentFiles.read(context).isEmpty())
        }
    }

    @Test
    fun theChosenLanguageRecreatesTheScreenAndIsKept() {
        val japanese = localized(Locale.JAPANESE, R.string.settings_title)
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            awaitTag("tally.home")
            click("tally.home.settings")
            awaitTag("tally.settings")

            choose("tally.settings.language", "tally.dialog.language", AppearancePreferences.LANGUAGES.indexOf(JAPANESE))
            awaitCondition { AppearancePreferences.read(context).language == JAPANESE }
            // The recreated Activity keeps the settings screen, now in Japanese. zh-CN: 重建后的 Activity 保持在设置页, 且已是日语.
            compose.waitUntil(TIMEOUT_MILLIS) { compose.onAllNodesWithText(japanese).fetchSemanticsNodes().isNotEmpty() }
            awaitTag("tally.settings")
            var language: String? = null
            scenario.onActivity { language = it.resources.configuration.locales[0].language }
            assertEquals(JAPANESE, language)

            choose("tally.settings.language", "tally.dialog.language", AppearancePreferences.LANGUAGES.indexOf(AppearancePreferences.FOLLOW_SYSTEM))
            awaitCondition { AppearancePreferences.read(context).language == AppearancePreferences.FOLLOW_SYSTEM }
            awaitTag("tally.settings")
        }
    }

    /** Opens [row], picks option [index] of [dialog] and confirms it. zh-CN: 打开 [row], 选择 [dialog] 的第 [index] 项并确认. */
    private fun choose(row: String, dialog: String, index: Int) {
        assertTrue("$dialog has no option $index", index >= 0)
        awaitTag(row)
        reveal(row).performClick()
        awaitTag("$dialog.$index")
        reveal("$dialog.$index").performClick()
        compose.onNodeWithTag("$dialog.confirm").performClick()
        compose.waitUntil(TIMEOUT_MILLIS) { compose.onAllNodesWithTag("$dialog.confirm").fetchSemanticsNodes().isEmpty() }
    }

    /**
     * The node of [tag], scrolled into view when it sits in a scrolling container (the top bar does not scroll).
     * zh-CN: [tag] 对应的节点, 位于滚动容器中时先滚动到可见 (顶栏不滚动).
     */
    private fun reveal(tag: String): SemanticsNodeInteraction {
        val node = compose.onNodeWithTag(tag)
        val scrolls = node.fetchSemanticsNode().let { found ->
            generateSequence(found.parent) { it.parent }.any { SemanticsActions.ScrollBy in it.config }
        }
        if (scrolls) node.performScrollTo()
        return node
    }

    /**
     * Waits for the node of [tag] in the home list, scrolling the list to it first (the recent files sit below the
     * toolbox entries, so the lazy list may not have composed them yet).
     * zh-CN: 等待首页列表中 [tag] 对应的节点, 先把列表滚动到它 (最近文件位于工具箱入口下方, 惰性列表可能尚未组合它们).
     */
    private fun awaitInHome(tag: String) {
        awaitTag("tally.home")
        compose.onNodeWithTag("tally.home").performScrollToNode(hasTestTag(tag))
        awaitTag(tag)
    }

    private fun click(tag: String) {
        awaitTag(tag)
        reveal(tag).performClick()
    }

    private fun toggle(tag: String): ToggleableState? {
        compose.waitForIdle()
        return compose.onNodeWithTag(tag).fetchSemanticsNode().config.getOrNull(SemanticsProperties.ToggleableState)
    }

    private fun systemBack(scenario: ActivityScenario<HomeActivity>) {
        scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
    }

    private fun route(scenario: ActivityScenario<HomeActivity>): String? {
        compose.waitForIdle()
        var route: String? = null
        scenario.onActivity { route = it.navigation?.currentBackStackEntry?.destination?.route }
        return route
    }

    private fun localized(locale: Locale, id: Int): String {
        val configuration = Configuration(context.resources.configuration).apply { setLocale(locale) }
        return context.createConfigurationContext(configuration).getString(id)
    }

    private fun awaitCondition(condition: () -> Boolean) {
        compose.waitUntil(TIMEOUT_MILLIS) { condition() }
    }

    private fun awaitTag(tag: String) {
        compose.waitUntil(TIMEOUT_MILLIS) { compose.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty() }
    }

    /** Waits until a text of the node tagged [tag] contains [expected]. zh-CN: 等到带 [tag] 标签的节点有文本包含 [expected]. */
    private fun awaitText(tag: String, expected: String) {
        compose.waitUntil(TIMEOUT_MILLIS) {
            compose.onAllNodesWithTag(tag).fetchSemanticsNodes().any { node ->
                node.config.getOrNull(SemanticsProperties.Text)?.any { expected in it.text } == true
            }
        }
    }

    private companion object {
        const val TIMEOUT_MILLIS = 20_000L
        const val JAPANESE = "ja"
        const val BIG5 = "Big5"
        const val GB18030 = "GB18030"
    }

}

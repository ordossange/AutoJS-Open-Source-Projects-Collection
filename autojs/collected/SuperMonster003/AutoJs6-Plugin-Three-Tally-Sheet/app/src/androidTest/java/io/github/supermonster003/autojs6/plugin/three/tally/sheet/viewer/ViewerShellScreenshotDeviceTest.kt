package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.content.res.Resources
import android.graphics.Bitmap
import android.os.SystemClock
import android.view.KeyEvent
import android.view.View
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performClick
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.RecentFiles
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream
import kotlin.math.abs

/**
 * The viewer's shell (roadmap P12.5 / P12.6) in Simplified Chinese, English and Arabic, and in the dark: the drawer opens
 * from the start edge (the right in Arabic), the top-right menu lists "Read-only mode", and read-only mode hides the
 * style toolbar. With the instrumentation argument `viewerShellScreenshots true` each step also saves a screenshot to
 * `files/viewer-shell/<step>-<language>.png` in the app's external storage.
 * zh-CN: 查看器的外壳 (路线图 P12.5 / P12.6) 在简体中文, 英文, 阿拉伯语与深色下的样子: 抽屉从起始边滑出 (阿拉伯语为右侧), 右上角菜单有 "只读模式",
 * 只读模式隐藏样式工具栏. 带上 instrumentation 参数 `viewerShellScreenshots true` 时, 每一步还把截图保存到应用外部存储的
 * `files/viewer-shell/<步骤>-<语言>.png`.
 */
@RunWith(AndroidJUnit4::class)
class ViewerShellScreenshotDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val instrumentation
        get() = InstrumentationRegistry.getInstrumentation()

    private val context: Context
        get() = instrumentation.targetContext

    private var appearance: AppearancePreferences? = null

    private lateinit var recents: List<File>

    private lateinit var base: File

    @Before
    fun setUp() {
        appearance = AppearancePreferences.read(context)
        recents = RecentFiles.read(context)
        RecentFiles.clear(context)
        base = File(checkNotNull(context.getExternalFilesDir(null)), "viewer-shell-test").apply {
            deleteRecursively()
            mkdirs()
        }
    }

    @After
    fun tearDown() {
        RecentFiles.clear(context)
        recents.asReversed().forEach { RecentFiles.add(context, it) }
        base.deleteRecursively()
        appearance?.save(context)
    }

    @Test
    fun simplifiedChinese() = walk("zh-Hans", "zh", rtl = false, dark = false)

    @Test
    fun english() = walk("en", "en", rtl = false, dark = false)

    @Test
    fun arabic() = walk("ar", "ar", rtl = true, dark = false)

    @Test
    fun simplifiedChineseInTheDark() = walk("zh-Hans", "zh", rtl = false, dark = true)

    private fun walk(choice: String, language: String, rtl: Boolean, dark: Boolean) {
        val mode = if (dark) AppearancePreferences.DARK else AppearancePreferences.LIGHT
        assertTrue(AppearancePreferences(language = choice, darkMode = mode).save(context))
        val name = if (dark) "$choice-dark" else choice
        listOf("budget.xlsx", "inventory.xlsx", "sales-2026.xlsx").forEach { RecentFiles.add(context, writeBook(File(base, it))) }
        val file = writeBook(File(base, "export.xlsx"))
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val resources = resourcesOf(scenario, language, rtl)
            val model = await(scenario) { m -> m.edit.state?.let { m } }
            // The info bar shows the used range, without the editor's empty rows and columns. zh-CN: 信息栏显示已用区域, 不含编辑器追加的空行空列.
            compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithText("A1:C5", useUnmergedTree = true).fetchSemanticsNodes().isNotEmpty() }
            screenshot("editable", name)

            // The drawer slides in from the start edge. zh-CN: 抽屉从起始边滑出.
            compose.onNodeWithTag(ViewerDrawer.TAG_OPEN_DRAWER).performClick()
            compose.waitUntil(TIMEOUT_MS) { runCatching { compose.onNodeWithTag(ViewerDrawer.TAG_HEADER).assertIsDisplayed() }.isSuccess }
            compose.waitForIdle()
            val sheet = compose.onNodeWithTag(ViewerDrawer.TAG).fetchSemanticsNode().boundsInRoot
            val width = compose.onRoot().fetchSemanticsNode().boundsInRoot.width
            if (rtl) assertEquals("drawer at the right", width, sheet.right, EDGE_PX) else assertEquals("drawer at the left", 0f, sheet.left, EDGE_PX)
            screenshot("drawer", name)
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            compose.waitUntil(TIMEOUT_MS) { runCatching { compose.onNodeWithTag(ViewerDrawer.TAG).assertIsNotDisplayed() }.isSuccess }

            // The top-right menu with "Read-only mode", then the read-only state. zh-CN: 带 "只读模式" 的右上角菜单, 然后是只读状态.
            compose.onNodeWithContentDescription(resources.getString(R.string.viewer_more)).performClick()
            compose.waitUntil(TIMEOUT_MS) { runCatching { compose.onNodeWithTag(ViewerMenus.TAG_READ_ONLY).assertIsDisplayed() }.isSuccess }
            compose.waitForIdle()
            screenshot("menu", name)
            compose.onNodeWithTag(ViewerMenus.TAG_READ_ONLY).performClick()
            await(scenario) { m -> if (m.readOnly) Unit else null }
            assertTrue(model.readOnly)
            compose.waitForIdle()
            screenshot("read-only", name)
        }
    }

    private fun resourcesOf(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, language: String, rtl: Boolean): Resources {
        var shown: Resources? = null
        scenario.onActivity { shown = it.resources }
        val resources = checkNotNull(shown)
        assertEquals(language, resources.configuration.locales[0].language)
        assertEquals(rtl, resources.configuration.layoutDirection == View.LAYOUT_DIRECTION_RTL)
        return resources
    }

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            var value: T? = null
            scenario.onActivity { value = probe(ViewModelProvider(it)[ViewerViewModel::class.java]) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("the viewer did not reach the expected state")
            SystemClock.sleep(POLL_MS)
        }
    }

    private fun screenshot(step: String, language: String) {
        if (InstrumentationRegistry.getArguments().getString(SCREENSHOTS) != "true") return
        compose.waitForIdle()
        SystemClock.sleep(SETTLE_MS)
        val bitmap = instrumentation.uiAutomation.takeScreenshot() ?: return
        val folder = File(context.getExternalFilesDir(null), "viewer-shell").apply { mkdirs() }
        File(folder, "$step-$language.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        bitmap.recycle()
    }

    /** A small priced list on sheet Data. zh-CN: 工作表 Data 上的一张小价目表. */
    private fun writeBook(file: File): File = file.apply {
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Data")
            val header = workbook.createCellStyle().apply { setFont(workbook.createFont().apply { bold = true }) }
            listOf(listOf("Item", "Qty", "Price"), listOf("Apple", 3, 1.5), listOf("Pear", 5, 2.25), listOf("Plum", 7, 0.8), listOf("Fig", 2, 3.1)).forEachIndexed { r, values ->
                val row = sheet.createRow(r)
                values.forEachIndexed { c, value ->
                    val cell = row.createCell(c)
                    if (value is Number) cell.setCellValue(value.toDouble()) else cell.setCellValue(value.toString())
                    if (r == 0) cell.cellStyle = header
                }
            }
            FileOutputStream(this).use { workbook.write(it) }
        }
    }

    private companion object {
        const val SCREENSHOTS = "viewerShellScreenshots"
        const val TIMEOUT_MS = 30_000L
        const val POLL_MS = 50L
        const val SETTLE_MS = 600L
        const val EDGE_PX = 2f
    }
}

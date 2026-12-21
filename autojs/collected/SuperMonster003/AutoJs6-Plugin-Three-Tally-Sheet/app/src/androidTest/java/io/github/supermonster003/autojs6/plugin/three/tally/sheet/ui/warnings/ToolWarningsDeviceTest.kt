package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.content.res.Resources
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.os.SystemClock
import android.view.View
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.isEnabled
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer.ExplorerTool
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer.ExplorerToolActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer.FolderHostSession
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer.TAG_DONE
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer.TAG_FAILED
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer.TAG_START
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer.TAG_WARNINGS
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.ToolboxTestEnvironment
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.home.HomeActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolTask
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolTasks
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolboxPreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.WizardViewModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ThreeTallySheetViewerActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerDocument
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerDrawer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerExport
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerViewModel
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.explorer.api.ExplorerActionHostSessionKeys
import org.autojs.plugin.explorer.api.ExplorerActionIntentExtras
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.Locale

/**
 * The notes of the three tool screens in the user's language (roadmap appendix D Q242 (a), D439), in Simplified
 * Chinese, English and Arabic (right to left): the toolbox result page after "Convert format" of a two-sheet workbook to
 * csv, the viewer's "Export as image" of a sheet with an emf picture, and the plugin's file manager tool page after
 * "Convert to CSV" of a two-sheet workbook. Each shows the translated note, with the sheet name isolated in Arabic, and
 * not the engine's English. With the instrumentation argument `toolWarningsScreenshots true` each case also saves a
 * screenshot to `files/tool-warnings/<screen>-<language>.png` in the app's external storage.
 * zh-CN: 三个工具界面以用户的语言显示注意事项 (路线图附录 D Q242 (a), D439), 分别用简体中文, 英文与阿拉伯语 (从右到左): 工具箱把两个工作表的工作簿
 * "转换格式" 为 csv 后的结果页, 查看器对带 emf 图片的工作表 "导出为图片", 以及插件内文件管理器工具页对两个工作表的工作簿 "转换为 CSV". 每处都显示译文
 * (阿拉伯语中工作表名做双向隔离), 而不是引擎的英文. 带上 instrumentation 参数 `toolWarningsScreenshots true` 时, 每个用例还把截图保存到应用外部存储的
 * `files/tool-warnings/<界面>-<语言>.png`.
 */
@RunWith(AndroidJUnit4::class)
class ToolWarningsDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val instrumentation get() = InstrumentationRegistry.getInstrumentation()

    private val context: Context get() = instrumentation.targetContext

    private val environment = ToolboxTestEnvironment("tool-warnings-test")

    private var appearance: AppearancePreferences? = null

    private lateinit var base: File

    @Before
    fun setUp() {
        appearance = AppearancePreferences.read(context)
        environment.prepare()
        base = File(checkNotNull(context.getExternalFilesDir(null)), "tool-warnings-test").apply {
            deleteRecursively()
            mkdirs()
        }
    }

    @After
    fun tearDown() {
        instrumentation.runOnMainSync { ToolTasks.tasks.filter { it.finished }.forEach { ToolTasks.dismiss(context, it) } }
        ToolboxPreferences.setOutputFolder(context, null)
        base.deleteRecursively()
        environment.restore()
        appearance?.save(context)
    }

    // ----- the toolbox result page -----

    @Test
    fun wizardNotesInSimplifiedChinese() = wizard("zh-Hans", "zh", rtl = false)

    @Test
    fun wizardNotesInEnglish() = wizard("en", "en", rtl = false)

    @Test
    fun wizardNotesInArabic() = wizard("ar", "ar", rtl = true)

    private fun wizard(choice: String, language: String, rtl: Boolean) {
        assertTrue(AppearancePreferences(language = choice).save(context))
        val book = twoSheets(File(base, "in/book-$choice.xlsx"))
        val output = File(base, "out").apply { mkdirs() }
        ActivityScenario.launch(HomeActivity::class.java).use { scenario ->
            val resources = resourcesOf(scenario, language, rtl)
            awaitTag("tally.home")
            node("tally.home.tool.${ToolKind.CONVERT.id}").performClick()
            awaitTag("tally.wizard")
            var found: WizardViewModel? = null
            scenario.onActivity { activity ->
                val entry = checkNotNull(activity.navigation?.currentBackStackEntry)
                found = ViewModelProvider(entry)[WizardViewModel::class.java]
            }
            val model = checkNotNull(found)
            instrumentation.runOnMainSync {
                model.addFiles(listOf(book))
                model.folder = output
            }
            compose.waitUntil(TIMEOUT_MS) { model.inputs.size == 1 && model.inputs.all { it.ready } }
            choose("tally.wizard.format", "tally.dialog.format", model.convertTargets.indexOf(XlsxContract.FORMAT_CSV))
            compose.waitUntil(TIMEOUT_MS) { model.convertFormat == XlsxContract.FORMAT_CSV }
            node("tally.wizard.start").performClick()
            compose.waitUntil(RUN_TIMEOUT_MS) { model.task?.finished == true }
            val state = checkNotNull(model.task).state
            assertTrue("the task failed: ${(state as? ToolTask.State.Failed)?.failure?.details}", state is ToolTask.State.Done)
            awaitTag("tally.wizard.done")

            val expected = resources.getString(R.string.tool_warning_one_sheet_split, isolated("Jan", rtl), "csv")
            node(WARNING_NOTES_TAG)
            compose.onNodeWithText(expected).assertExists()
            assertEnglishHidden(language, "was written; a csv file holds one sheet", R.string.tool_warning_one_sheet_split, "Jan", "csv")
            screenshot("wizard", choice)
        }
    }

    // ----- the viewer's "Export as image" -----

    @Test
    fun exportNotesInSimplifiedChinese() = export("zh-Hans", "zh", rtl = false)

    @Test
    fun exportNotesInEnglish() = export("en", "en", rtl = false)

    @Test
    fun exportNotesInArabic() = export("ar", "ar", rtl = true)

    private fun export(choice: String, language: String, rtl: Boolean) {
        assertTrue(AppearancePreferences(language = choice).save(context))
        val output = File(base, "export").apply { mkdirs() }
        assertTrue(ToolboxPreferences.setOutputFolder(context, output))
        val file = withEmf(File(context.cacheDir, "device-tool-warnings-$choice.xlsx"))
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val resources = resourcesOf(scenario, language, rtl)
            awaitViewer(scenario)
            openExport(resources)
            click("${ViewerExport.TAG}.save")
            awaitTag("${ViewerExport.TAG}.saved")
            awaitTag(WARNING_NOTES_TAG)
            val reason = resources.getString(R.string.tool_warning_placeholder_format, "emf")
            compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithText(reason, substring = true).fetchSemanticsNodes().isNotEmpty() }
            val line = compose.onAllNodesWithText(reason, substring = true).fetchSemanticsNodes().single()
                .config[androidx.compose.ui.semantics.SemanticsProperties.Text].joinToString("") { it.text }
            assertTrue(line, line.contains(isolated("Data", rtl)))
            if (language != "en") {
                assertNotEquals("translated", english().getString(R.string.tool_warning_placeholder_format, "emf"), reason)
                assertTrue("the engine's English is not shown", compose.onAllNodesWithText("pictures are not drawn", substring = true).fetchSemanticsNodes().isEmpty())
                assertTrue("the engine's English is not shown", compose.onAllNodesWithText("RENDER_PLACEHOLDER", substring = true).fetchSemanticsNodes().isEmpty())
            }
            screenshot("export", choice)
            click("${ViewerExport.TAG}.done")
        }
    }

    // ----- the plugin's file manager tool page -----

    @Test
    fun explorerNotesInSimplifiedChinese() = explorer("zh-Hans", "zh", rtl = false)

    @Test
    fun explorerNotesInEnglish() = explorer("en", "en", rtl = false)

    @Test
    fun explorerNotesInArabic() = explorer("ar", "ar", rtl = true)

    private fun explorer(choice: String, language: String, rtl: Boolean) {
        assertTrue(AppearancePreferences(language = choice).save(context))
        val folder = File(environment.root, "folder-$choice").apply { mkdirs() }
        val session = FolderHostSession(folder, File(environment.root, "staging-$choice").apply { mkdirs() })
        val source = twoSheets(File(environment.root, "in/sales-$choice.xlsx"))
        val host = Bundle().apply { putBinder(ExplorerActionHostSessionKeys.BINDER, session.binder()) }
        val intent = Intent(context, ExplorerToolActivity::class.java)
            .setData(Uri.fromFile(source))
            .putExtra(ExplorerActionIntentExtras.ACTION_ID, ExplorerTool.TO_CSV.id)
            .putExtra(ExplorerActionIntentExtras.DISPLAY_NAME, source.name)
            .putExtra(ExplorerActionIntentExtras.PARENT_DISPLAY_PATH, folder.absolutePath)
            .putExtra(ExplorerActionIntentExtras.HOST_SESSION, host)
        ActivityScenario.launch<ExplorerToolActivity>(intent).use { scenario ->
            val resources = resourcesOf(scenario, language, rtl)
            compose.waitUntil(TIMEOUT_MS) { compose.onAllNodes(hasTestTag(TAG_START) and isEnabled()).fetchSemanticsNodes().isNotEmpty() }
            compose.onNodeWithTag(TAG_START).performScrollTo().performClick()
            compose.waitUntil(RUN_TIMEOUT_MS) { exists(TAG_DONE) || exists(TAG_FAILED) }
            assertFalse("the tool failed", exists(TAG_FAILED))
            compose.onNodeWithTag(TAG_WARNINGS).performScrollTo().performClick()
            awaitTag(WARNING_NOTES_TAG)
            val expected = resources.getString(R.string.tool_warning_one_sheet_split, isolated("Jan", rtl), "csv")
            compose.onNodeWithText(expected).performScrollTo().assertExists()
            assertEnglishHidden(language, "was written; a csv file holds one sheet", R.string.tool_warning_one_sheet_split, "Jan", "csv")
            screenshot("explorer", choice)
        }
    }

    // ----- steps -----

    private fun <A : Activity> resourcesOf(scenario: ActivityScenario<A>, language: String, rtl: Boolean): Resources {
        var shown: Resources? = null
        scenario.onActivity { shown = it.resources }
        val resources = checkNotNull(shown)
        assertEquals(language, resources.configuration.locales[0].language)
        assertEquals(rtl, resources.configuration.layoutDirection == View.LAYOUT_DIRECTION_RTL)
        return resources
    }

    /** Neither the engine's sentence nor the English translation shows outside English. zh-CN: 非英文界面既不显示引擎的句子, 也不显示英文译文. */
    private fun assertEnglishHidden(language: String, engine: String, id: Int, vararg args: Any) {
        if (language == "en") return
        assertTrue("the engine's English is not shown", compose.onAllNodesWithText(engine, substring = true).fetchSemanticsNodes().isEmpty())
        assertTrue("the English translation is not shown", compose.onAllNodesWithText(english().getString(id, *args)).fetchSemanticsNodes().isEmpty())
    }

    /** [value] as a note shows it: in FSI / PDI (U+2068 / U+2069) in a right-to-left language. zh-CN: 注意事项中显示的 [value]: 从右到左的语言中包在 FSI / PDI 里. */
    private fun isolated(value: String, rtl: Boolean): String = if (rtl) Char(0x2068) + value + Char(0x2069) else value

    private fun choose(row: String, dialog: String, index: Int) {
        assertTrue("$dialog has no option $index", index >= 0)
        node(row).performClick()
        node("$dialog.$index").performClick()
        compose.onNodeWithTag("$dialog.confirm").performClick()
        compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithTag("$dialog.confirm").fetchSemanticsNodes().isEmpty() }
    }

    /**
     * The node of [tag], brought into view: a row of a lazy list that is not composed yet is scrolled to first.
     * zh-CN: [tag] 对应的节点并滚动到可见: 懒加载列表中尚未组合的行先滚动到它.
     */
    private fun node(tag: String): SemanticsNodeInteraction {
        if (compose.onAllNodesWithTag(tag).fetchSemanticsNodes().isEmpty()) {
            LISTS.firstOrNull { compose.onAllNodesWithTag(it).fetchSemanticsNodes().isNotEmpty() }
                ?.let { compose.onNodeWithTag(it).performScrollToNode(hasTestTag(tag)) }
        }
        awaitTag(tag)
        val node = compose.onNodeWithTag(tag)
        val scrolls = node.fetchSemanticsNode().let { found -> generateSequence(found.parent) { it.parent }.any { SemanticsActions.ScrollBy in it.config } }
        if (scrolls) node.performScrollTo()
        return node
    }

    private fun awaitViewer(scenario: ActivityScenario<ThreeTallySheetViewerActivity>) {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            compose.waitForIdle()
            var ready = false
            scenario.onActivity { ready = ViewModelProvider(it)[ViewerViewModel::class.java].document.let { d -> d.frame != null && d.phase == ViewerDocument.Phase.Ready } }
            if (ready) return
            if (SystemClock.uptimeMillis() > deadline) fail("the viewer did not open the file")
            SystemClock.sleep(POLL_MS)
        }
    }

    /** Opens "Export as image" from the menu once the menu offers it. zh-CN: 菜单提供 "导出为图片" 后从菜单打开它. */
    private fun openExport(resources: Resources) {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            // "Export as image" is in the drawer (roadmap P12.6). zh-CN: "导出为图片" 在抽屉里 (路线图 P12.6).
            compose.onNodeWithTag(ViewerDrawer.TAG_OPEN_DRAWER).performClick()
            compose.waitForIdle()
            if (compose.onAllNodesWithTag(ViewerExport.TAG_MENU).fetchSemanticsNodes().isNotEmpty()) break
            instrumentation.sendKeyDownUpSync(android.view.KeyEvent.KEYCODE_BACK)
            if (SystemClock.uptimeMillis() > deadline) fail("the drawer has no export entry")
            SystemClock.sleep(POLL_MS * 4)
        }
        compose.onNodeWithTag(ViewerExport.TAG_MENU).performClick()
        awaitTag("${ViewerExport.TAG}.save")
    }

    private fun click(tag: String) {
        compose.waitUntil(TIMEOUT_MS) { compose.onAllNodes(hasTestTag(tag) and isEnabled()).fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithTag(tag).performClick()
        compose.waitForIdle()
    }

    private fun exists(tag: String): Boolean = compose.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty()

    private fun awaitTag(tag: String) {
        compose.waitUntil(TIMEOUT_MS) { exists(tag) }
    }

    private fun english(): Context {
        val configuration = Configuration(context.resources.configuration).apply { setLocale(Locale.ENGLISH) }
        return context.createConfigurationContext(configuration)
    }

    private fun screenshot(screen: String, language: String) {
        if (InstrumentationRegistry.getArguments().getString(SCREENSHOTS) != "true") return
        compose.waitForIdle()
        SystemClock.sleep(SETTLE_MS)
        val bitmap = instrumentation.uiAutomation.takeScreenshot() ?: return
        val folder = File(context.getExternalFilesDir(null), "tool-warnings").apply { mkdirs() }
        File(folder, "$screen-$language.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        bitmap.recycle()
    }

    // ----- files -----

    /** Sheets Jan and Feb with a few rows each. zh-CN: 各有几行的 Jan 与 Feb 两个工作表. */
    private fun twoSheets(file: File): File = file.apply {
        parentFile?.mkdirs()
        XSSFWorkbook().use { workbook ->
            listOf("Jan" to listOf("Apple" to 3), "Feb" to listOf("Pear" to 5, "Plum" to 7)).forEach { (name, rows) ->
                val sheet = workbook.createSheet(name)
                sheet.createRow(0).apply {
                    createCell(0).setCellValue("Item")
                    createCell(1).setCellValue("Qty")
                }
                rows.forEachIndexed { index, (item, qty) ->
                    sheet.createRow(index + 1).apply {
                        createCell(0).setCellValue(item)
                        createCell(1).setCellValue(qty.toDouble())
                    }
                }
            }
            outputStream().use(workbook::write)
        }
    }

    /** Sheet Data with values and an emf picture over them, which the renderer draws as a placeholder. zh-CN: 带数值与覆盖其上的 emf 图片的 Data 表, 渲染器把图片画成占位框. */
    private fun withEmf(file: File): File = file.apply {
        delete()
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Data")
            for (r in 0..5) sheet.createRow(r).apply {
                createCell(0).setCellValue("Item $r")
                createCell(1).setCellValue(r.toDouble())
                createCell(2).setCellValue("x".repeat(r + 1))
            }
            val picture = workbook.addPicture(EMF, Workbook.PICTURE_TYPE_EMF)
            val anchor = workbook.creationHelper.createClientAnchor().apply {
                setCol1(1)
                row1 = 1
                setCol2(3)
                row2 = 4
            }
            sheet.createDrawingPatriarch().createPicture(anchor, picture)
            outputStream().use(workbook::write)
        }
    }

    private companion object {
        const val TIMEOUT_MS = 20_000L
        const val RUN_TIMEOUT_MS = 120_000L
        const val POLL_MS = 50L
        const val SETTLE_MS = 600L
        const val SCREENSHOTS = "toolWarningsScreenshots"

        val LISTS = listOf("tally.wizard", "tally.home")

        /** The header of an empty EMF file (EMR_HEADER then EMR_EOF), enough for its format. zh-CN: 空 EMF 文件的头部 (EMR_HEADER 加 EMR_EOF), 足以表明格式. */
        val EMF: ByteArray = ByteArray(108).also { bytes ->
            fun int(at: Int, value: Int) {
                for (i in 0..3) bytes[at + i] = (value ushr (8 * i) and 0xFF).toByte()
            }
            int(0, 1)
            int(4, 88)
            int(40, 0x464D4520)
            int(44, 0x00010000)
            int(48, 108)
            int(52, 2)
            int(88, 14)
            int(92, 20)
            int(104, 20)
        }
    }

}

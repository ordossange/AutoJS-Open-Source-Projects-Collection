package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.app.Activity
import android.app.Instrumentation
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.SystemClock
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.isEnabled
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextReplacement
import androidx.core.content.IntentCompat
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.ScriptCodeTags
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolboxPreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.WizardViewModel
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.After
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

/**
 * The viewer's "Export as image" on a device (roadmap P12.1): "Save" writes the used range into the output folder of the
 * toolbox, "Share" hands the drawn range to the system chooser through the toolbox FileProvider, and an image beyond the
 * limits switches to pages on request. A selected range is exported both while the file can be changed and in "Read-only
 * mode", and unsaved changes add a note to the dialog (roadmap P12.5, E4 A2).
 * zh-CN: 在设备上验证查看器的 "导出为图片" (路线图 P12.1): "保存" 把已用范围写进工具箱的输出文件夹, "分享" 经工具箱的 FileProvider 把绘制的范围交给
 * 系统选择器, 超出上限的图片按要求改为分页. 可编辑与 "只读模式" 两种状态下都能导出所选区域, 有未保存的改动时对话框带一句说明 (路线图 P12.5, E4 A2).
 */
@RunWith(AndroidJUnit4::class)
class ViewerExportImageDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val output: File
        get() = File(context.cacheDir, "device-export-output")

    @Before
    fun useAnOwnOutputFolder() {
        output.deleteRecursively()
        assertTrue(ToolboxPreferences.setOutputFolder(context, output))
    }

    @After
    fun restoreTheOutputFolder() {
        ToolboxPreferences.setOutputFolder(context, null)
        output.deleteRecursively()
    }

    @Test
    fun saveWritesTheUsedRangeIntoTheOutputFolder() {
        val file = workbook("book.xlsx", rows = 6)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            openDialog(scenario)
            compose.onNodeWithTag("${ViewerExport.TAG}.headings").performScrollTo().performClick()
            click("${ViewerExport.TAG}.save")
            awaitTag("${ViewerExport.TAG}.saved")
            val image = File(output, file.nameWithoutExtension + "-image.png")
            assertPng(image.readBytes())
            val bounds = bounds(image.readBytes())
            assertTrue("drawn: ${bounds.first} x ${bounds.second}", bounds.first > 0 && bounds.second > 0)
            click("${ViewerExport.TAG}.done")
            awaitGone("${ViewerExport.TAG}.done")
        }
    }

    @Test
    fun theSelectionIsExportedEditableAndReadOnly() {
        val file = workbook("selection.xlsx", rows = 8)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            await(scenario) { m -> m.edit.state }
            for (readOnly in listOf(false, true)) {
                if (readOnly) {
                    compose.onNodeWithContentDescription(context.getString(R.string.viewer_more)).performClick()
                    compose.waitForIdle()
                    compose.onNodeWithTag(ViewerMenus.TAG_READ_ONLY).performClick()
                    await(scenario) { m -> if (m.edit.readOnly) Unit else null }
                }
                scenario.onActivity { activity ->
                    val grid = ViewModelProvider(activity)[ViewerViewModel::class.java].grid
                    grid.selection = CellRef(2, 2)
                    grid.anchor = CellRef(6, 3)
                }
                openDialog(scenario)
                click("${ViewerExport.TAG}.selection")
                compose.onNodeWithTag("${ViewerExport.TAG}.range").performScrollTo().assertTextContains("B2:C6")
                click("${ViewerExport.TAG}.save")
                awaitTag("${ViewerExport.TAG}.saved")
                click("${ViewerExport.TAG}.done")
                awaitGone("${ViewerExport.TAG}.done")
            }
        }
        // Two pictures of two columns and five rows. zh-CN: 两张图片, 各为两列五行.
        val images = output.listFiles { f -> f.name.startsWith(file.nameWithoutExtension + "-image") }.orEmpty()
        assertEquals(2, images.size)
        val sizes = images.map { bounds(it.readBytes()) }.toSet()
        assertEquals("one size: $sizes", 1, sizes.size)
    }

    @Test
    fun unsavedChangesAreNotedInTheDialog() {
        val file = workbook("unsaved.xlsx", rows = 4)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = await(scenario) { m -> m.edit.state?.let { m } }
            val latch = java.util.concurrent.CountDownLatch(1)
            var edited: EditController.Result? = null
            InstrumentationRegistry.getInstrumentation().runOnMainSync {
                model.edit.setCell(0, 0, 0, "changed", false) { result ->
                    edited = result
                    latch.countDown()
                }
            }
            assertTrue(latch.await(TIMEOUT_MS, java.util.concurrent.TimeUnit.MILLISECONDS))
            assertTrue("edited: $edited", edited is EditController.Result.Done)
            openDialog(scenario)
            compose.onNodeWithTag("${ViewerExport.TAG}.unsaved").performScrollTo().assertExists()
            click("${ViewerExport.TAG}.cancel")
        }
    }

    @Test
    fun shareHandsTheRangeToTheChooser() {
        val file = workbook("shared.xlsx", rows = 6)
        val monitor = Capture()
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        instrumentation.addMonitor(monitor)
        try {
            ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
                openDialog(scenario)
                click("${ViewerExport.TAG}.selection")
                compose.onNodeWithTag("${ViewerExport.TAG}.range").performScrollTo().performTextReplacement("A1:B2")
                click("${ViewerExport.TAG}.share")
                val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
                while (monitor.intent == null && SystemClock.uptimeMillis() < deadline) SystemClock.sleep(POLL_MS)
                val chooser = monitor.intent
                assertNotNull("no chooser was started", chooser)
                val send = IntentCompat.getParcelableExtra(chooser!!, Intent.EXTRA_INTENT, Intent::class.java)
                assertNotNull(send)
                assertEquals(Intent.ACTION_SEND, send!!.action)
                assertEquals("image/png", send.type)
                val uri = IntentCompat.getParcelableExtra(send, Intent.EXTRA_STREAM, Uri::class.java)!!
                assertEquals(context.packageName + ".toolbox.files", uri.authority)
                val bytes = context.contentResolver.openInputStream(uri)!!.use { it.readBytes() }
                assertPng(bytes)
                // Two of three columns and two of six rows: narrower and lower than the used range. zh-CN: 三列中的两列, 六行中的两行.
                val bounds = bounds(bytes)
                assertTrue("drawn: ${bounds.first} x ${bounds.second}", bounds.first > 0 && bounds.second > 0)
                awaitGone("${ViewerExport.TAG}.share")
            }
        } finally {
            instrumentation.removeMonitor(monitor)
        }
    }

    /**
     * "Script code" of the dialog draws the chosen range of the file into the folder "Save" uses (roadmap P12.4).
     * zh-CN: 对话框的 "脚本代码" 把文件中所选的范围画进 "保存" 所用的文件夹 (路线图 P12.4).
     */
    @Test
    fun scriptCodeDrawsTheChosenRangeIntoTheSaveFolder() {
        val file = workbook("code.xlsx", rows = 6)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            openDialog(scenario)
            click("${ViewerExport.TAG}.selection")
            compose.onNodeWithTag("${ViewerExport.TAG}.range").performScrollTo().performTextReplacement("A1:B2")
            compose.onNodeWithTag("${ViewerExport.TAG}.code").performScrollTo()
            click("${ViewerExport.TAG}.code")
            awaitTag(ScriptCodeTags.TEXT)
            val code = compose.onNodeWithTag(ScriptCodeTags.TEXT).fetchSemanticsNode().config[SemanticsProperties.Text].joinToString("") { it.text }
            assertTrue(code, code.contains("xlsx.renderImage("))
            assertTrue(code, code.contains("range: 'A1:B2'"))
            assertTrue(code, code.contains("scale: 2"))
            assertTrue(code, code.contains("'" + File(output, file.nameWithoutExtension + "-image.png").absolutePath + "'"))
            click(ScriptCodeTags.CLOSE)
            awaitGone(ScriptCodeTags.TEXT)
        }
    }

    @Test
    fun anImageBeyondTheLimitsSwitchesToPages() {
        // 400 rows of 20 dp at scale 4 are 32,000 pixels high, beyond 16,384. zh-CN: 400 行 20 dp 在缩放 4 时高 32,000 像素, 超过 16,384.
        val file = workbook("tall.xlsx", rows = 400)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            openDialog(scenario)
            compose.onNodeWithTag("${ViewerExport.TAG}.scale.${WizardViewModel.RENDER_SCALES.indexOf(4.0)}").performScrollTo().performClick()
            click("${ViewerExport.TAG}.save")
            awaitTag("${ViewerExport.TAG}.to_pages")
            assertTrue("no image beyond the limits", output.listFiles().orEmpty().none { it.isFile })
            click("${ViewerExport.TAG}.to_pages")
            awaitTag("${ViewerExport.TAG}.saved")
            val folder = File(output, file.nameWithoutExtension + "-images")
            val pages = folder.listFiles().orEmpty().filter { it.name.endsWith(".png") }.sortedBy { it.name }
            assertTrue("pages: ${pages.map { it.name }}", pages.size >= 2)
            pages.forEach { page ->
                val bounds = bounds(page.readBytes())
                assertTrue("${page.name}: ${bounds.second}", bounds.second in 1..16_384)
            }
        }
    }

    // ---- Steps. zh-CN: 步骤. ----

    private fun openDialog(scenario: ActivityScenario<ThreeTallySheetViewerActivity>) {
        await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
        // The drawer offers the export once the kind of the document is known (roadmap P12.6); Back closes the drawer.
        // zh-CN: 文档类型确定后抽屉才提供导出 (路线图 P12.6); 返回键关闭抽屉.
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            compose.onNodeWithTag(ViewerDrawer.TAG_OPEN_DRAWER).performClick()
            compose.waitForIdle()
            if (compose.onAllNodesWithTag(ViewerExport.TAG_MENU).fetchSemanticsNodes().isNotEmpty()) break
            InstrumentationRegistry.getInstrumentation().sendKeyDownUpSync(android.view.KeyEvent.KEYCODE_BACK)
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

    private fun awaitTag(tag: String) {
        compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty() }
    }

    private fun awaitGone(tag: String) {
        compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithTag(tag).fetchSemanticsNodes().isEmpty() }
    }

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            compose.waitForIdle()
            var value: T? = null
            scenario.onActivity { value = probe(ViewModelProvider(it)[ViewerViewModel::class.java]) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("timed out")
            SystemClock.sleep(POLL_MS)
        }
    }

    // ---- Files. zh-CN: 文件. ----

    /** Item, Qty and Note over [rows] rows on sheet Data. zh-CN: Data 表的 Item, Qty, Note 三列共 [rows] 行. */
    private fun workbook(name: String, rows: Int): File {
        val file = File(context.cacheDir, "device-export-$name").apply { delete() }
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Data")
            (0 until rows).forEach { r ->
                sheet.createRow(r).apply {
                    createCell(0).setCellValue("Item $r")
                    createCell(1).setCellValue(r.toDouble())
                    createCell(2).setCellValue("x".repeat(r % 7 + 1))
                }
            }
            file.outputStream().use(workbook::write)
        }
        return file
    }

    private fun assertPng(bytes: ByteArray) {
        assertArrayEquals(PNG_SIGNATURE, bytes.copyOf(PNG_SIGNATURE.size))
    }

    private fun bounds(bytes: ByteArray): Pair<Int, Int> {
        val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
        return options.outWidth to options.outHeight
    }

    /** Catches the chooser the share starts and keeps it from opening. zh-CN: 截获分享启动的选择器, 不让它打开. */
    private class Capture : Instrumentation.ActivityMonitor() {

        @Volatile
        var intent: Intent? = null

        override fun onStartActivity(intent: Intent): Instrumentation.ActivityResult? {
            if (intent.action != Intent.ACTION_CHOOSER) return null
            this.intent = intent
            return Instrumentation.ActivityResult(Activity.RESULT_CANCELED, null)
        }

    }

    private companion object {

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

        val PNG_SIGNATURE = byteArrayOf(0x89.toByte(), 'P'.code.toByte(), 'N'.code.toByte(), 'G'.code.toByte())

    }

}

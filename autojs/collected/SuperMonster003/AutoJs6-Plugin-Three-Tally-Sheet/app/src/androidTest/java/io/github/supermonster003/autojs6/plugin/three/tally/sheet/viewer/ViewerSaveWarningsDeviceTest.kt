package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.app.Activity
import android.app.Instrumentation
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.content.res.Resources
import android.graphics.Bitmap
import android.net.Uri
import android.os.SystemClock
import android.view.View
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.SAVE_WARNINGS_TAG
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.SpreadsheetVersion
import org.apache.poi.ss.util.AreaReference
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.Locale
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * The editor's "Saved with notes" dialog in the user's language (roadmap appendix D Q188 (a)): "Save as" xls of an xlsx
 * with a drawing, a protected sheet and a table lists what the xls copy does not keep in Simplified Chinese, English and
 * Arabic (right to left), not in the engine's English. With the instrumentation argument `saveWarningsScreenshots true`
 * each language also saves a screenshot of the dialog to `files/save-warnings/<language>.png` in the app's external
 * storage.
 * zh-CN: 编辑器的 "已保存, 请注意" 对话框以用户的语言显示 (路线图附录 D Q188 (a)): 把带绘图, 受保护工作表与表格对象的 xlsx "另存为" xls,
 * 以简体中文, 英文与阿拉伯语 (从右到左) 列出 xls 副本未保留的内容, 而不是引擎的英文. 带上 instrumentation 参数
 * `saveWarningsScreenshots true` 时, 每种语言还把对话框的截图保存到应用外部存储的 `files/save-warnings/<语言>.png`.
 */
@RunWith(AndroidJUnit4::class)
class ViewerSaveWarningsDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val instrumentation: Instrumentation
        get() = InstrumentationRegistry.getInstrumentation()

    private val context: Context
        get() = instrumentation.targetContext

    private var appearance: AppearancePreferences? = null

    @Before
    fun rememberAppearance() {
        appearance = AppearancePreferences.read(context)
    }

    @After
    fun restoreAppearance() {
        appearance?.save(context)
    }

    @Test
    fun saveAsXlsListsWhatIsNotKeptInSimplifiedChinese() = saveAsXls("zh-Hans", "zh", rtl = false)

    @Test
    fun saveAsXlsListsWhatIsNotKeptInEnglish() = saveAsXls("en", "en", rtl = false)

    @Test
    fun saveAsXlsListsWhatIsNotKeptInArabic() = saveAsXls("ar", "ar", rtl = true)

    private fun saveAsXls(choice: String, language: String, rtl: Boolean) {
        assertTrue(AppearancePreferences(language = choice).save(context))
        val file = workbook("notes-$choice.xlsx")
        val copy = scratch("notes-$choice.xls")
        val picker = CreateDocument(Uri.fromFile(copy))
        instrumentation.addMonitor(picker)
        try {
            ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
                await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
                val model = model(scenario)
                val entered = result { done -> model.startEdit(done) }
                assertTrue("entered: $entered", entered is EditController.Result.Done)
                var shown: Resources? = null
                scenario.onActivity { shown = it.resources }
                val resources = shown!!
                assertEquals(language, resources.configuration.locales[0].language)
                assertEquals(rtl, resources.configuration.layoutDirection == View.LAYOUT_DIRECTION_RTL)

                // "Save as" is in the drawer (roadmap P12.6). zh-CN: "另存为" 在抽屉里 (路线图 P12.6).
                compose.onNodeWithTag(ViewerDrawer.TAG_OPEN_DRAWER).performClick()
                // A closed drawer keeps its items composed off screen. zh-CN: 抽屉关闭时其各项仍在屏幕外组合.
                compose.waitUntil(TIMEOUT_MS) { runCatching { compose.onNodeWithTag(ViewerDrawer.TAG_SAVE_AS).assertIsDisplayed() }.isSuccess }
                compose.waitForIdle()
                compose.onNodeWithTag(ViewerDrawer.TAG_SAVE_AS).performClick()
                compose.onNodeWithText(".xls").performClick()
                val title = resources.getString(R.string.viewer_edit_save_warnings_title)
                compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithText(title).fetchSemanticsNodes().isNotEmpty() }
                assertTrue("the picker was asked for", picker.asked)

                val heading = resources.getString(R.string.viewer_edit_warning_not_kept, "xls")
                listOf(
                    heading,
                    resources.getString(R.string.viewer_edit_warning_item_charts_drawings),
                    resources.getString(R.string.viewer_edit_warning_item_sheet_protection),
                    resources.getString(R.string.viewer_edit_warning_item_tables),
                ).forEach { text -> compose.onNodeWithText(text).assertExists() }
                if (language != "en") {
                    assertNotEquals("translated", english().getString(R.string.viewer_edit_warning_not_kept, "xls"), heading)
                    assertTrue(
                        "the engine's English is not shown",
                        compose.onAllNodesWithText("not kept in the xls copy", substring = true).fetchSemanticsNodes().isEmpty(),
                    )
                }
                compose.onNodeWithTag(SAVE_WARNINGS_TAG).assertExists()
                screenshot(choice)
                compose.onNodeWithText(resources.getString(R.string.viewer_edit_ok)).performClick()
                compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithText(title).fetchSemanticsNodes().isEmpty() }
                assertEquals("xls", model.edit.state!!.format)
            }
        } finally {
            instrumentation.removeMonitor(picker)
        }
        HSSFWorkbook(copy.inputStream()).use { workbook ->
            assertEquals("Data", workbook.getSheetName(0))
            assertEquals("n1", workbook.getSheetAt(0).getRow(1).getCell(0).stringCellValue)
        }
    }

    /** An xlsx whose xls copy drops a drawing, a sheet protection and a table. zh-CN: 其 xls 副本会丢弃绘图, 工作表保护与表格对象的 xlsx. */
    private fun workbook(name: String): File = scratch(name).apply {
        XSSFWorkbook().use { book ->
            val data = book.createSheet("Data")
            for (r in 0..3) data.createRow(r).apply {
                createCell(0).setCellValue(if (r == 0) "Name" else "n$r")
                createCell(1).setCellValue(r.toDouble())
            }
            val anchor = book.creationHelper.createClientAnchor().apply {
                setCol1(3)
                row1 = 1
                setCol2(6)
                row2 = 5
            }
            data.createDrawingPatriarch().createSimpleShape(anchor)
            data.protectSheet("p")
            val table = book.createSheet("Table")
            for (r in 0..2) table.createRow(r).apply {
                createCell(0).setCellValue(if (r == 0) "Key" else "k$r")
                createCell(1).setCellValue(if (r == 0) "Value" else "v$r")
            }
            table.createTable(AreaReference("A1:B3", SpreadsheetVersion.EXCEL2007))
            outputStream().use { book.write(it) }
        }
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-save-warnings-$name").apply {
        setWritable(true)
        delete()
    }

    private fun english(): Context {
        val configuration = Configuration(context.resources.configuration).apply { setLocale(Locale.ENGLISH) }
        return context.createConfigurationContext(configuration)
    }

    private fun screenshot(language: String) {
        if (InstrumentationRegistry.getArguments().getString(SCREENSHOTS) != "true") return
        compose.waitForIdle()
        SystemClock.sleep(SETTLE_MS)
        val bitmap = instrumentation.uiAutomation.takeScreenshot() ?: return
        val folder = File(context.getExternalFilesDir(null), "save-warnings").apply { mkdirs() }
        File(folder, "$language.png").outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        bitmap.recycle()
    }

    private fun model(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        var model: ViewerViewModel? = null
        scenario.onActivity { model = ViewModelProvider(it)[ViewerViewModel::class.java] }
        return model!!
    }

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            compose.waitForIdle()
            var value: T? = null
            scenario.onActivity { value = probe(ViewModelProvider(it)[ViewerViewModel::class.java]) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("timed out; phase=" + model(scenario).document.phase)
            SystemClock.sleep(POLL_MS)
        }
    }

    /** Runs an edit call on the main thread and waits for its result. zh-CN: 在主线程上执行编辑调用并等待其结果. */
    private fun result(call: (done: (EditController.Result) -> Unit) -> Unit): EditController.Result {
        val latch = CountDownLatch(1)
        var result: EditController.Result? = null
        instrumentation.runOnMainSync {
            call { value ->
                result = value
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        return result!!
    }

    /** Answers the system file picker of "Save as" with [uri]. zh-CN: 以 [uri] 回应 "另存为" 的系统文件选择器. */
    private class CreateDocument(private val uri: Uri) : Instrumentation.ActivityMonitor() {

        @Volatile
        var asked = false

        override fun onStartActivity(intent: Intent): Instrumentation.ActivityResult? {
            if (intent.action != Intent.ACTION_CREATE_DOCUMENT) return null
            asked = true
            return Instrumentation.ActivityResult(Activity.RESULT_OK, Intent().setData(uri))
        }

    }

    private companion object {

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

        const val SETTLE_MS = 500L

        const val SCREENSHOTS = "saveWarningsScreenshots"

    }

}

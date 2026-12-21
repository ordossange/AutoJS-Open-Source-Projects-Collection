package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.net.Uri
import android.os.SystemClock
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.isEnabled
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextReplacement
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.CHART_DIALOG_TAG
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.ChartForm
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.ChartForms
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * Roadmap P8.6 on a device (D239): a chart inserted from the selection through the chart dialog, undone, redone, saved
 * and still there after reopening; the same for a chart changed in the dialog and for a deleted chart; xls and csv
 * workbooks and xls save targets keep the entry grey and tell why.
 * zh-CN: 在设备上验证路线图 P8.6 (D239): 经图表对话框由所选区域插入图表, 撤销, 重做, 保存, 重新打开后仍在; 在对话框中修改的图表与删除的图表同理;
 * xls 与 csv 工作簿以及 xls 保存目标使入口置灰并说明原因.
 */
@RunWith(AndroidJUnit4::class)
class ViewerChartEditDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun insertedChartUndoesRedoesAndStaysAfterSaving() {
        val file = workbook("insert.xlsx")
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = edit(scenario, XlsxContract.FORMAT_XLSX)
            main {
                model.grid.select(7, 4)
                model.grid.anchor = CellRef(1, 1)
            }
            tool(R.string.viewer_edit_chart_insert)
            awaitDialog()
            compose.onNodeWithTag("$CHART_DIALOG_TAG.range").assertTextContains("A1:D7")
            compose.onNodeWithTag("$CHART_DIALOG_TAG.title").performTextInput("Sales")
            confirm()
            val chart = await(scenario) { m -> charts(m).singleOrNull()?.takeIf { it.title == "Sales" } }
            assertEquals(XlsxContract.CHART_TYPE_COLUMN, chart.type)
            assertEquals(3, chart.series.size)
            // Right of the data with one empty column between: F1. zh-CN: 数据右侧空一列: F1.
            assertEquals(CellRef(1, 6), chart.anchor!!.range.let { CellRef(it.firstRow, it.firstColumn) })

            assertDone(result { done -> model.edit.undo(done) })
            await(scenario) { m -> true.takeIf { charts(m).isEmpty() } }
            assertDone(result { done -> model.edit.redo(done) })
            await(scenario) { m -> charts(m).singleOrNull()?.takeIf { it.title == "Sales" } }
            save(scenario)
        }
        assertEquals(listOf("Sales"), saved(file))
        reopen(file) { m -> assertEquals(listOf("Sales"), charts(m).map { it.title }) }
    }

    @Test
    fun changedChartUndoesRedoesAndStaysAfterSaving() {
        val file = workbook("change.xlsx", chart = true)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = edit(scenario, XlsxContract.FORMAT_XLSX)
            select(scenario, model)
            tool(R.string.viewer_edit_chart_edit)
            awaitDialog()
            compose.onNodeWithTag("$CHART_DIALOG_TAG.range").assertTextContains("A1:D7")
            compose.onNodeWithTag("$CHART_DIALOG_TAG.title").performTextReplacement("Totals")
            compose.onNodeWithTag("$CHART_DIALOG_TAG.type").performClick()
            compose.onNodeWithTag("$CHART_DIALOG_TAG.type.${ChartForms.TYPES.indexOf(XlsxContract.CHART_TYPE_LINE)}").performClick()
            compose.onNodeWithTag("$CHART_DIALOG_TAG.from").performScrollTo().performTextReplacement("H2")
            confirm()
            val changed = await(scenario) { m -> charts(m).singleOrNull()?.takeIf { it.title == "Totals" } }
            assertEquals(XlsxContract.CHART_TYPE_LINE, changed.type)
            assertEquals(3, changed.series.size)
            assertEquals(CellRef(2, 8), changed.anchor!!.range.let { CellRef(it.firstRow, it.firstColumn) })

            assertDone(result { done -> model.edit.undo(done) })
            val back = await(scenario) { m -> charts(m).singleOrNull()?.takeIf { it.title == "Sales" } }
            assertEquals(XlsxContract.CHART_TYPE_COLUMN, back.type)
            assertDone(result { done -> model.edit.redo(done) })
            await(scenario) { m -> charts(m).singleOrNull()?.takeIf { it.title == "Totals" } }
            save(scenario)
        }
        assertEquals(listOf("Totals"), saved(file))
        reopen(file) { m ->
            val chart = charts(m).single()
            assertEquals("Totals", chart.title)
            assertEquals(XlsxContract.CHART_TYPE_LINE, chart.type)
        }
    }

    @Test
    fun deletedChartUndoesRedoesAndStaysGoneAfterSaving() {
        val file = workbook("delete.xlsx", chart = true)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = edit(scenario, XlsxContract.FORMAT_XLSX)
            select(scenario, model)
            tool(R.string.viewer_edit_chart_delete)
            await(scenario) { m -> true.takeIf { charts(m).isEmpty() && m.grid.selectedFloat == null } }
            assertDone(result { done -> model.edit.undo(done) })
            await(scenario) { m -> charts(m).singleOrNull()?.takeIf { it.title == "Sales" } }
            assertDone(result { done -> model.edit.redo(done) })
            await(scenario) { m -> true.takeIf { charts(m).isEmpty() } }
            save(scenario)
        }
        assertEquals(emptyList<String>(), saved(file))
        reopen(file) { m -> assertTrue(charts(m).isEmpty()) }
    }

    @Test
    fun xlsCsvAndXlsTargetsTellWhyChartsAreUnavailable() {
        val xls = scratch("grey.xls")
        HSSFWorkbook().use { fill(it); xls.outputStream().use { out -> it.write(out) } }
        unavailable(xls, XlsxContract.FORMAT_XLS, context.getString(R.string.viewer_edit_chart_unavailable, XlsxContract.FORMAT_XLS))
        val csv = scratch("grey.csv").apply { writeText("Month,North\nJan,2\nFeb,4\n") }
        unavailable(csv, XlsxContract.FORMAT_CSV, context.getString(R.string.viewer_edit_chart_unavailable, XlsxContract.FORMAT_CSV))
        // An xlsx about to be saved as xls: the chart would not survive the save. zh-CN: 即将另存为 xls 的 xlsx: 图表无法保留到保存后.
        val file = workbook("target.xlsx")
        val copy = scratch("target.xls")
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = edit(scenario, XlsxContract.FORMAT_XLSX)
            val savedAs = result { done -> model.saveEditAs(Uri.fromFile(copy), XlsxContract.FORMAT_XLS, done) }
            assertTrue("saved: $savedAs", savedAs is EditController.Result.Saved)
            val book = model.edit.state!!.book
            val text = if (book == XlsxContract.FORMAT_XLS) {
                context.getString(R.string.viewer_edit_chart_unavailable, book)
            } else {
                context.getString(R.string.viewer_edit_chart_unavailable_target, XlsxContract.FORMAT_XLS)
            }
            main { model.grid.select(1, 1) }
            tool(R.string.viewer_edit_chart_insert)
            awaitMessage(text)
            assertNoDialog()
        }
    }

    private fun unavailable(file: File, format: String, text: String) {
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = edit(scenario, format)
            main { model.grid.select(1, 1) }
            tool(R.string.viewer_edit_chart_insert)
            awaitMessage(text)
            assertNoDialog()
        }
    }

    /** Selects the only chart of the sheet, as a tap on it does. zh-CN: 选中工作表中唯一的图表, 与点按它的效果相同. */
    private fun select(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, model: ViewerViewModel) {
        val float = await(scenario) { m -> chartFloats(m).singleOrNull() }
        main { model.grid.selectedFloat = float.index }
        compose.waitForIdle()
    }

    private fun edit(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, format: String): ViewerViewModel {
        await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
        val model = model(scenario)
        assertDone(result { done -> model.startEdit(done) })
        assertEquals(format, model.edit.state!!.format)
        return model
    }

    private fun reopen(file: File, check: (ViewerViewModel) -> Unit) {
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
            check(model(scenario))
        }
    }

    private fun tool(label: Int) {
        compose.onNodeWithContentDescription(context.getString(label)).performScrollTo().performClick()
    }

    private fun save(scenario: ActivityScenario<ThreeTallySheetViewerActivity>) {
        compose.onNodeWithContentDescription(context.getString(R.string.viewer_edit_save)).performClick()
        await(scenario) { m -> true.takeIf { !m.edit.state!!.dirty } }
    }

    private fun awaitDialog() {
        compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithTag("$CHART_DIALOG_TAG.confirm").fetchSemanticsNodes().isNotEmpty() }
    }

    /** Confirms once the preview drew and the fields are valid. zh-CN: 预览绘制完成且字段有效后确认. */
    private fun confirm() {
        compose.waitUntil(TIMEOUT_MS) {
            compose.onAllNodesWithTag("$CHART_DIALOG_TAG.preview_image").fetchSemanticsNodes().isNotEmpty() &&
                compose.onAllNodes(hasTestTag("$CHART_DIALOG_TAG.confirm") and isEnabled()).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithTag("$CHART_DIALOG_TAG.confirm").performClick()
        compose.waitForIdle()
        assertNoDialog()
    }

    private fun awaitMessage(text: String) {
        compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithText(text).fetchSemanticsNodes().isNotEmpty() }
    }

    private fun assertNoDialog() {
        compose.waitForIdle()
        assertTrue("no chart dialog", compose.onAllNodesWithTag("$CHART_DIALOG_TAG.confirm").fetchSemanticsNodes().isEmpty())
    }

    private fun chartFloats(model: ViewerViewModel): List<SheetFloat> =
        model.document.frame?.floats.orEmpty().map { it.float }.filter { it.kind == FloatKind.CHART }

    private fun charts(model: ViewerViewModel): List<ChartModel> = chartFloats(model).mapNotNull { it.chart as? ChartModel }

    /** The titles of the charts on the first sheet of the saved [file]. zh-CN: 已保存的 [file] 第一个工作表中各图表的标题. */
    private fun saved(file: File): List<String?> = XSSFWorkbook(file).use { workbook ->
        val sheet = workbook.getSheetAt(0) as XSSFSheet
        sheet.drawingPatriarch?.charts.orEmpty().map { chart -> chart.titleText?.string }
    }

    /** Month, North, South and East over six months on sheet Data, optionally with a column chart "Sales" at F1. zh-CN: Data 表的 Month, North, South, East 与六个月, 可选在 F1 放柱形图 "Sales". */
    private fun workbook(name: String, chart: Boolean = false): File {
        val file = scratch(name)
        XSSFWorkbook().use { fill(it); file.outputStream().use { out -> it.write(out) } }
        if (chart) {
            val editor = BookEditor.of(PoiBook.open(file, XlsxContract.FORMAT_XLSX, false))
            editor.use {
                ChartOps.add(it, ChartForms.options(0, CHART_SPEC, null))
                val out = scratch("$name.tmp")
                out.outputStream().use { stream -> Saver.save(it, XlsxContract.FORMAT_XLSX, null, true, stream, context.cacheDir) }
                assertTrue(out.renameTo(file) || (out.copyTo(file, overwrite = true).exists() && out.delete()))
            }
        }
        return file
    }

    private fun fill(workbook: Workbook) {
        val sheet = workbook.createSheet("Data")
        val header = sheet.createRow(0)
        listOf("Month", "North", "South", "East").forEachIndexed { i, text -> header.createCell(i).setCellValue(text) }
        listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun").forEachIndexed { r, month ->
            val row = sheet.createRow(r + 1)
            row.createCell(0).setCellValue(month)
            for (c in 1..3) row.createCell(c).setCellValue((r + 1) * c * 2.0)
        }
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-chart-edit-$name").apply {
        setWritable(true)
        delete()
    }

    private fun assertDone(result: EditController.Result) {
        assertTrue("expected Done, got $result" + ((result as? EditController.Result.Failed)?.error?.let { ": $it" } ?: ""), result is EditController.Result.Done)
    }

    private fun model(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        var model: ViewerViewModel? = null
        scenario.onActivity { model = ViewModelProvider(it)[ViewerViewModel::class.java] }
        return model!!
    }

    private fun main(block: () -> Unit) {
        InstrumentationRegistry.getInstrumentation().runOnMainSync(block)
        compose.waitForIdle()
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
        InstrumentationRegistry.getInstrumentation().runOnMainSync {
            call { value ->
                result = value
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        return result!!
    }

    private companion object {

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

        /** A column chart "Sales" over Data!A1:D7 at F1, as the dialog inserts it. zh-CN: 覆盖 Data!A1:D7, 放在 F1 的柱形图 "Sales", 与对话框插入的相同. */
        val CHART_SPEC: String = ChartForm(title = "Sales", range = "A1:D7").let { form ->
            ChartForms.insertSpec(form, ChartForms.layout(form, "Data", SheetLimits.XLSX).layout!!, ChartForms.place(form, "Data", SheetLimits.XLSX))
        }

    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.os.Build
import android.os.SystemClock
import android.util.Log
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartCaches
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.SheetOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.OutputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.zip.ZipFile
import org.autojs.plugin.xlsx.api.XlsxContract as C

/**
 * The chart caches of roadmap Q163 on a device: a value changed in the editor and saved shows in the chart when the
 * file is opened again in view mode (which reads the caches first, D251), and the caches of 20 charts are rewritten
 * in milliseconds (`TALLY_CHART_CACHES`, report `chart-caches` under `files/floats-check`, appendix F).
 * zh-CN: 在设备上验证路线图 Q163 的图表缓存: 在编辑器中改值并保存后, 以查看模式重开文件 (优先读缓存, D251) 时图表显示新值; 20 个图表的缓存
 * 重写在毫秒级完成 (`TALLY_CHART_CACHES`, 报告 `files/floats-check` 下的 `chart-caches`, 附录 F).
 */
@RunWith(AndroidJUnit4::class)
class ViewerChartCachesDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun aValueSavedInTheEditorShowsInViewMode() {
        val file = scratch("edit.xlsx")
        editor(dataRows).use { editor ->
            ChartOps.add(editor, options(C.KEY_CHART to """{"type":"line",$SERIES,"title":"Sales"}""", C.KEY_SHEET to SHEET))
            file.outputStream().use { save(editor, it) }
        }
        try {
            ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
                val before = chart(scenario)
                assertEquals(NORTH, before.series[0].values.numbers())
                val model = model(scenario)
                val started = callback<EditController.Result> { done -> model.startEdit(done) }
                assertTrue("editing: $started", started is EditController.Result.Done)
                val edited = callback<EditController.Result> { done -> model.edit.setCell(0, 1, 1, "50", false, done) }
                assertTrue("edited: $edited", edited is EditController.Result.Done)
                val saved = callback<EditController.Result> { done -> model.edit.save(done) }
                assertTrue("saved: $saved", saved is EditController.Result.Saved)
                scenario.onActivity { ViewModelProvider(it)[ViewerViewModel::class.java].leaveEdit() }
                await(scenario) { m -> m.document.frame?.takeIf { !m.edit.editing && m.document.phase == ViewerDocument.Phase.Ready } }
            }
            // The saved caches carry the new value. zh-CN: 保存的缓存带有新值.
            val xml = ZipFile(file).use { zip -> String(zip.getInputStream(zip.getEntry("xl/charts/chart1.xml")).readBytes(), Charsets.UTF_8) }
                .replace(Regex("<(/?)[A-Za-z][A-Za-z0-9]*:"), "<$1")
            assertTrue(xml, Regex("<numCache><formatCode>[^<]*</formatCode><ptCount val=\"6\"/><pt idx=\"0\"><v>50</v></pt>").containsMatchIn(xml))
            XSSFWorkbook(file.inputStream()).use { workbook ->
                val read = Charts.read(workbook, workbook.getSheet(SHEET), SheetLimits.XLSX).single()
                assertEquals(listOf(50.0) + NORTH.drop(1), read.series[0].values.numbers())
            }
            // Read-only again (roadmap P12.5): the chart float reads the caches first and shows 50. zh-CN: 再次以只读打开 (路线图 P12.5): 图表浮动层优先读缓存, 显示 50.
            ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file, readOnly = true)).use { scenario ->
                assertFalse(model(scenario).edit.editing)
                assertEquals(listOf(50.0) + NORTH.drop(1), chart(scenario).series[0].values.numbers())
            }
        } finally {
            file.delete()
        }
    }

    @Test
    fun twentyChartsRefreshInMilliseconds() {
        val report = JSONObject().put("case", "chart-caches").put("charts", CHARTS).put("caches", CHARTS * CACHES_PER_CHART)
        val refreshes = LinkedHashMap<Int, Double>()
        for (points in listOf(6, 1_000)) {
            val rows = listOf(listOf<Any?>("Month", "North", "South", "East")) +
                (0 until points).map { listOf("M$it", it * 1.5, it * 0.5, (it % 7).toDouble()) }
            editor(rows).use { editor ->
                val last = points + 1
                val spec = """"categories":"A2:A$last","series":[{"name":"B1","values":"B2:B$last"},{"name":"C1","values":"C2:C$last"},{"name":"D1","values":"D2:D$last"}]"""
                repeat(CHARTS) { ChartOps.add(editor, options(C.KEY_CHART to """{"type":"line",$spec,"title":"C$it"}""", C.KEY_SHEET to SHEET)) }
                val workbook = editor.workbook as XSSFWorkbook
                // Warm-up, then the best of five. zh-CN: 预热后取五次中的最短耗时.
                assertEquals(CHARTS * CACHES_PER_CHART, ChartCaches.refresh(workbook, editor.limits))
                val refresh = (1..5).minOf { timed { ChartCaches.refresh(workbook, editor.limits) } }
                val edited = (1..3).minOf { round ->
                    write(editor, 2, "M0", 99.0 + round)
                    assertTrue(editor.chartsStale)
                    timed { save(editor, Discard) }.also { assertFalse(editor.chartsStale) }
                }
                val unedited = (1..3).minOf { timed { save(editor, Discard) } }
                report.put("points$points", JSONObject().put("refreshMs", round1(refresh)).put("saveEditedMs", round1(edited)).put("saveUneditedMs", round1(unedited)))
                Log.i(TAG, "TALLY_CHART_CACHES charts=$CHARTS points=$points caches=${CHARTS * CACHES_PER_CHART} refreshMs=%.1f saveEditedMs=%.1f saveUneditedMs=%.1f"
                    .format(refresh, edited, unedited))
                refreshes[points] = refresh
            }
        }
        write(report)
        // Loose bounds against a pathological slowdown only: emulator timings vary with the load of the host.
        // zh-CN: 宽松的上限, 只防病态的变慢: 模拟器上的耗时随主机负载波动.
        for ((points, refresh) in refreshes) {
            val bound = if (points <= 6) MAX_REFRESH_SMALL_MS else MAX_REFRESH_LARGE_MS
            assertTrue("20 charts of $points points refresh within $bound ms: $refresh ms", refresh < bound)
        }
    }

    // Helpers. zh-CN: 辅助函数.

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(C.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun editor(rows: List<List<Any?>>): BookEditor {
        val editor = BookEditor.create(C.FORMAT_XLSX)
        SheetOps(editor).apply(options(C.KEY_SHEET_OP to C.SHEET_OP_RENAME, C.KEY_SHEET to "Sheet1", C.KEY_NAME to SHEET))
        editor.writeRows(options(C.KEY_SHEET to SHEET, C.KEY_ROW_START to 1), rows)
        return editor
    }

    private fun write(editor: BookEditor, row: Int, vararg values: Any?) =
        editor.writeRows(options(C.KEY_SHEET to SHEET, C.KEY_ROW_START to row), listOf(values.toList()))

    private fun save(editor: BookEditor, out: OutputStream) {
        val temp = File(context.cacheDir, "device-chart-caches-temp").apply { mkdirs() }
        try {
            Saver.save(editor, C.FORMAT_XLSX, null, true, out, temp, null)
        } finally {
            temp.deleteRecursively()
        }
    }

    private inline fun timed(block: () -> Unit): Double {
        val start = System.nanoTime()
        block()
        return (System.nanoTime() - start) / NANOS_PER_MS
    }

    private fun round1(value: Double) = Math.round(value * 10) / 10.0

    /** An output that drops what it gets (OutputStream.nullOutputStream needs API 33). zh-CN: 丢弃写入内容的输出 (OutputStream.nullOutputStream 需要 API 33). */
    private object Discard : OutputStream() {

        override fun write(b: Int) = Unit

        override fun write(b: ByteArray, off: Int, len: Int) = Unit

    }

    /** The model of the only chart float once the sheet is ready. zh-CN: 工作表就绪后唯一图表浮动层的模型. */
    private fun chart(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ChartModel {
        val frame = await(scenario) { m -> m.document.frame?.takeIf { m.document.phase == ViewerDocument.Phase.Ready && it.floats.size == 1 } }
        return frame.floats.single().float.chart as ChartModel
    }

    private fun model(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        var model: ViewerViewModel? = null
        scenario.onActivity { model = ViewModelProvider(it)[ViewerViewModel::class.java] }
        return model!!
    }

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            var value: T? = null
            scenario.onActivity { value = probe(ViewModelProvider(it)[ViewerViewModel::class.java]) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("timed out; phase=" + model(scenario).document.phase)
            SystemClock.sleep(POLL_MS)
        }
    }

    /** Runs [call] on the main thread and waits for its callback. zh-CN: 在主线程上运行 [call] 并等待其回调. */
    private fun <T> callback(call: (done: (T) -> Unit) -> Unit): T {
        val latch = CountDownLatch(1)
        var result: Any? = null
        InstrumentationRegistry.getInstrumentation().runOnMainSync {
            call { value ->
                result = value
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        @Suppress("UNCHECKED_CAST")
        return result as T
    }

    private fun write(report: JSONObject) {
        report.put("device", Build.MODEL).put("api", Build.VERSION.SDK_INT)
        val directory = File(context.getExternalFilesDir(null), "floats-check").apply { mkdirs() }
        File(directory, report.getString("case") + ".json").writeText(report.toString())
        Log.i(TAG, report.toString())
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-chart-caches-$name").apply { delete() }

    private companion object {

        const val TAG = "TallyChartCaches"

        const val SHEET = "Data"

        const val SERIES = """"categories":"A2:A7","series":[{"name":"B1","values":"B2:B7"},{"name":"C1","values":"C2:C7"}]"""

        val NORTH = listOf(12.0, 18.0, 15.0, 22.0, 27.0, 25.0)

        val dataRows: List<List<Any?>> = listOf(listOf<Any?>("Month", "North", "South")) +
            listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun").mapIndexed { i, month -> listOf(month, NORTH[i], 8.0 + i) }

        const val CHARTS = 20

        /** Values, categories and name of three series. zh-CN: 三个系列的值, 分类与名称. */
        const val CACHES_PER_CHART = 9

        /** Refresh bound of the 6-point charts. zh-CN: 6 点图表的刷新上限. */
        const val MAX_REFRESH_SMALL_MS = 1_000.0

        /** Refresh bound of the 1000-point charts (AVD_API_33: 2.7 s on a loaded host). zh-CN: 1000 点图表的刷新上限 (AVD_API_33 在主机高负载时 2.7 s). */
        const val MAX_REFRESH_LARGE_MS = 15_000.0

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

        const val NANOS_PER_MS = 1_000_000.0

    }

}

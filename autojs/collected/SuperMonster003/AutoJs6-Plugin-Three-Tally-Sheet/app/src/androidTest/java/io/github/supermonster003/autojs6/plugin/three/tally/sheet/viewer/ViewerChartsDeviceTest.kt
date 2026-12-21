package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.os.Build
import android.os.Handler
import android.os.HandlerThread
import android.os.SystemClock
import android.util.Log
import android.view.FrameMetrics
import android.view.Window
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart.ChartRenderer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.xddf.usermodel.chart.AxisCrosses
import org.apache.poi.xddf.usermodel.chart.AxisPosition
import org.apache.poi.xddf.usermodel.chart.BarDirection
import org.apache.poi.xddf.usermodel.chart.ChartTypes
import org.apache.poi.xddf.usermodel.chart.Grouping
import org.apache.poi.xddf.usermodel.chart.LegendPosition
import org.apache.poi.xddf.usermodel.chart.XDDFAreaChartData
import org.apache.poi.xddf.usermodel.chart.XDDFBarChartData
import org.apache.poi.xddf.usermodel.chart.XDDFChartData
import org.apache.poi.xddf.usermodel.chart.XDDFDataSourcesFactory
import org.apache.poi.xddf.usermodel.chart.XDDFLineChartData
import org.apache.poi.xddf.usermodel.chart.XDDFScatterChartData
import org.apache.poi.xssf.usermodel.XSSFClientAnchor
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.math.min

/**
 * Roadmap P8.5 on a device (D249): a sheet with 20 charts scrolls with frames at most 1.5 times as long as the same
 * sheet without them, the charts drawn once into the cache and then only copied. Skipped until the viewer reads chart
 * models (roadmap P8.2). The frame times go to appendix F. In the editor a changed cell redraws only the charts that
 * refer to it.
 * zh-CN: 在设备上验证路线图 P8.5 (D249): 带 20 个图表的工作表滚动时, 帧时间不超过没有图表的同一工作表的 1.5 倍; 图表只在缓存中绘制一次, 之后只是复制.
 * 查看器读取图表模型 (路线图 P8.2) 之前跳过. 帧时间记入附录 F. 在编辑器中改动单元格只重画引用它的图表.
 */
@RunWith(AndroidJUnit4::class)
class ViewerChartsDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    /** Frame times in milliseconds and what the charts cost. zh-CN: 以毫秒计的帧时间及图表的开销. */
    private class Run(val frames: List<Double>, val renders: Int, val cacheKb: Int, val renderMs: Double)

    @Test
    fun twentyChartsScrollNearlyAsFastAsNone() {
        val charted = scratch("charts-20.xlsx").apply { writeSheet(this, CHART_COUNT) }
        val plain = scratch("charts-0.xlsx").apply { writeSheet(this, 0) }
        // Two rounds each, alternating, so neither file has the warmer device. zh-CN: 各两轮交替进行, 避免某个文件独占更热的设备.
        val runs = (0 until ROUNDS).flatMap { listOf(scroll(plain, 0), scroll(charted, CHART_COUNT)) }
        val without = runs.filterIndexed { i, _ -> i % 2 == 0 }
        val with = runs.filterIndexed { i, _ -> i % 2 == 1 }
        val base = without.flatMap { it.frames }.sorted()
        val charts = with.flatMap { it.frames }.sorted()
        val ratio = percentile(charts, 0.5) / percentile(base, 0.5)
        val report = JSONObject().put("case", "charts-20").put("charts", CHART_COUNT)
            .put("framesWithout", base.size).put("medianWithoutMs", percentile(base, 0.5)).put("p90WithoutMs", percentile(base, 0.9))
            .put("framesWith", charts.size).put("medianWithMs", percentile(charts, 0.5)).put("p90WithMs", percentile(charts, 0.9))
            .put("ratio", ratio).put("p90Ratio", percentile(charts, 0.9) / percentile(base, 0.9))
            .put("renders", with.sumOf { it.renders }).put("cacheKb", with.maxOf { it.cacheKb }).put("renderMs", with.map { it.renderMs }.average())
        write(report)
        assertTrue("median frame with charts at most 1.5 times: $report", ratio <= MAX_RATIO)
        charted.delete()
        plain.delete()
    }

    @Test
    fun anEditRedrawsOnlyTheChartsOfTheChangedCell() {
        val file = scratch("charts-edit.xlsx").apply { writeEditBook(this) }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val frame = await(scenario) { m -> m.document.frame?.takeIf { m.document.phase == ViewerDocument.Phase.Ready && it.floats.size == 2 } }
            assertTrue(frame.floats.all { it.float.chart is ChartModel })
            val model = model(scenario)
            val charts = model.document.charts
            renders(scenario, 2)
            val started = callback<EditController.Result> { done -> model.startEdit(done) }
            assertTrue("editing: $started", started is EditController.Result.Done)
            // The editor wraps the same workbook and its charts read the same points, so both bitmaps stay.
            // zh-CN: 编辑器包装的是同一个工作簿, 其图表读到相同的数据点, 因此两张位图都保留.
            SystemClock.sleep(SETTLE_MS)
            renders(scenario, 2)
            main { assertEquals("entering the editor keeps the bitmaps", 2, charts.renders) }
            val edited = callback<EditController.Result> { done -> model.edit.setCell(0, 1, 1, "50", false, done) }
            assertTrue("edited: $edited", edited is EditController.Result.Done)
            renders(scenario, 3)
            SystemClock.sleep(SETTLE_MS)
            main {
                assertEquals("only the chart of column B", 3, charts.renders)
                assertTrue(charts.idle)
            }
            val after = await(scenario) { m -> m.document.frame?.floats?.map { it.float.chart as ChartModel } }
            assertEquals(listOf(50.0, 2.0, 3.0), after[0].series[0].values.points)
            assertEquals(listOf(4.0, 5.0, 6.0), after[1].series[0].values.points)
        }
        file.delete()
    }

    /** Waits until the cache has drawn [count] charts and is idle. zh-CN: 等到缓存绘制了 [count] 个图表且空闲. */
    private fun renders(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, count: Int) {
        await(scenario) { m -> m.document.charts.takeIf { it.renders >= count && it.idle } }
    }

    /**
     * Opens [file], scrolls once to draw every chart and once more counting frames. zh-CN: 打开 [file], 先滚动一遍绘制所有图表, 再滚动一遍统计帧.
     */
    private fun scroll(file: File, count: Int): Run = ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
        val frame = await(scenario) { model -> model.document.frame?.takeIf { model.document.phase == ViewerDocument.Phase.Ready && it.floats.size == count } }
        assertEquals(List(count) { FloatKind.CHART }, frame.floats.map { it.float.kind })
        assumeTrue("chart models arrive with roadmap P8.2", frame.floats.all { it.float.chart is ChartModel })
        val model = model(scenario)
        val document = model.document
        val grid = model.grid
        val g = await(scenario) { it.grid.geometry()?.takeIf { geometry -> geometry.width > 0 && geometry.height > 0 } }
        val positions = positions(g.maxScrollX, g.maxScrollY, g.bodyWidth * STEP_X, g.bodyHeight * STEP_Y)

        // Warm-up: every chart rendered into the cache. zh-CN: 预热: 每个图表都渲染进缓存.
        for ((x, y) in positions) {
            main { grid.scrollTo(x, y) }
            SystemClock.sleep(FRAME_MS)
            val waiting = SystemClock.uptimeMillis()
            while (true) {
                var idle = false
                main { idle = document.charts.idle }
                if (idle) break
                if (SystemClock.uptimeMillis() - waiting > TIMEOUT_MS) fail("charts stalled at $x, $y")
                SystemClock.sleep(POLL_MS)
            }
        }
        var renders = 0
        var cache = 0
        main {
            renders = document.charts.renders
            cache = document.charts.size
        }
        main { grid.scrollTo(0.0, 0.0) }
        SystemClock.sleep(SETTLE_MS)

        val frames = ArrayList<Double>()
        val thread = HandlerThread("frame-metrics").apply { start() }
        val listener = Window.OnFrameMetricsAvailableListener { _, metrics, _ ->
            synchronized(frames) { frames += metrics.getMetric(FrameMetrics.TOTAL_DURATION) / NANOS_PER_MS }
        }
        scenario.onActivity { it.window.addOnFrameMetricsAvailableListener(listener, Handler(thread.looper)) }
        for ((x, y) in positions) {
            main { grid.scrollTo(x, y) }
            SystemClock.sleep(FRAME_MS)
        }
        SystemClock.sleep(SETTLE_MS)
        scenario.onActivity { it.window.removeOnFrameMetricsAvailableListener(listener) }
        thread.quitSafely()

        // What one chart costs to draw at its size on the screen, off the main thread in the viewer.
        // zh-CN: 按屏幕上的尺寸绘制一个图表的开销, 查看器中在主线程之外进行.
        val renderer = ChartRenderer(grid.density)
        val started = SystemClock.elapsedRealtimeNanos()
        for (placed in frame.floats) {
            val chart = placed.float.chart as? ChartModel ?: continue
            renderer.render(chart, (placed.right - placed.left).toInt().coerceAtLeast(1), (placed.bottom - placed.top).toInt().coerceAtLeast(1)).recycle()
        }
        val renderMs = if (count == 0) 0.0 else (SystemClock.elapsedRealtimeNanos() - started) / NANOS_PER_MS / count
        Run(synchronized(frames) { frames.toList() }, renders, cache / 1024, renderMs)
    }

    /** A sweep over the sheet: rows of steps, left to right and back. zh-CN: 扫过整张表: 逐行步进, 从左到右再折返. */
    private fun positions(maxX: Double, maxY: Double, stepX: Double, stepY: Double): List<Pair<Double, Double>> {
        val xs = generateSequence(0.0) { it + stepX }.takeWhile { it < maxX + stepX }.map { min(it, maxX) }.toList()
        val list = ArrayList<Pair<Double, Double>>()
        var y = 0.0
        var forward = true
        while (true) {
            for (x in if (forward) xs else xs.reversed()) list += x to y
            if (y >= maxY) break
            y = min(y + stepY, maxY)
            forward = !forward
        }
        return list
    }

    private fun percentile(sorted: List<Double>, p: Double): Double = if (sorted.isEmpty()) Double.NaN else sorted[((sorted.size - 1) * p).toInt()]

    // Fixtures. zh-CN: 夹具.

    /**
     * [ROWS] rows of [COLUMNS] numbers, a table of six months and three series in A1:H7, and [charts] charts in rows of four
     * below it, cycling through column, line, pie, area and scatter.
     * zh-CN: [ROWS] 行 [COLUMNS] 列数字, A1:H7 是六个月三个系列的表格, 其下每行四个, 共 [charts] 个图表, 依次为柱形图, 折线图, 饼图, 面积图与散点图.
     */
    private fun writeSheet(file: File, charts: Int) {
        XSSFWorkbook().use { book ->
            val sheet = book.createSheet("Charts")
            for (r in 0 until ROWS) {
                val row = sheet.createRow(r)
                for (c in 0 until COLUMNS) {
                    val cell = row.createCell(c)
                    when {
                        r == 0 && c < 8 -> cell.setCellValue(if (c == 0) "Month" else "S$c")
                        r in 1..6 && c == 0 -> cell.setCellValue("M$r")
                        else -> cell.setCellValue(((r * 31 + c * 17) % 97).toDouble())
                    }
                }
            }
            val drawing = sheet.createDrawingPatriarch()
            for (i in 0 until charts) {
                val column = (i % ACROSS) * (CHART_COLUMNS + 1)
                val top = DATA_ROWS + (i / ACROSS) * (CHART_ROWS + 1)
                val chart = drawing.createChart(XSSFClientAnchor(0, 0, 0, 0, column, top, column + CHART_COLUMNS, top + CHART_ROWS))
                chart.setTitleText("Chart ${i + 1}")
                chart.setTitleOverlay(false)
                chart.getOrAddLegend().position = LegendPosition.BOTTOM
                plot(chart, sheet, i % KINDS)
            }
            file.outputStream().use(book::write)
        }
    }

    /**
     * Months in A2:A4 with numbers in B and C, a column chart of B and one of C beside them.
     * zh-CN: A2:A4 为月份, B 列与 C 列为数字, 旁边分别是基于 B 列与 C 列的柱形图.
     */
    private fun writeEditBook(file: File) {
        XSSFWorkbook().use { book ->
            val sheet = book.createSheet("Edit")
            val rows = listOf(listOf("Month", "Sales", "Cost"), listOf("Jan", 1.0, 4.0), listOf("Feb", 2.0, 5.0), listOf("Mar", 3.0, 6.0))
            rows.forEachIndexed { r, values ->
                val row = sheet.createRow(r)
                values.forEachIndexed { c, v -> if (v is Double) row.createCell(c).setCellValue(v) else row.createCell(c).setCellValue(v as String) }
            }
            val drawing = sheet.createDrawingPatriarch()
            for (column in 1..2) {
                val top = (column - 1) * 9
                val chart = drawing.createChart(XSSFClientAnchor(0, 0, 0, 0, 4, top, 8, top + 8))
                val months = XDDFDataSourcesFactory.fromStringCellRange(sheet, CellRangeAddress(1, 3, 0, 0))
                val numbers = XDDFDataSourcesFactory.fromNumericCellRange(sheet, CellRangeAddress(1, 3, column, column))
                val data = chart.createData(ChartTypes.BAR, chart.createCategoryAxis(AxisPosition.BOTTOM), chart.createValueAxis(AxisPosition.LEFT)) as XDDFBarChartData
                data.barDirection = BarDirection.COL
                data.addSeries(months, numbers).setTitle(rows[0][column] as String, null)
                chart.plot(data)
            }
            file.outputStream().use(book::write)
        }
    }

    private fun plot(chart: org.apache.poi.xssf.usermodel.XSSFChart, sheet: XSSFSheet, kind: Int) {
        val months = XDDFDataSourcesFactory.fromStringCellRange(sheet, CellRangeAddress(1, 6, 0, 0))
        fun numbers(column: Int) = XDDFDataSourcesFactory.fromNumericCellRange(sheet, CellRangeAddress(1, 6, column, column))
        fun series(data: XDDFChartData, columns: IntRange) = columns.forEach { data.addSeries(months, numbers(it)).setTitle("S$it", null) }
        fun axes() = chart.createCategoryAxis(AxisPosition.BOTTOM) to chart.createValueAxis(AxisPosition.LEFT).apply { crosses = AxisCrosses.AUTO_ZERO }
        when (kind) {
            0 -> {
                val (category, value) = axes()
                val data = chart.createData(ChartTypes.BAR, category, value) as XDDFBarChartData
                data.barDirection = BarDirection.COL
                data.setVaryColors(false)
                series(data, 1..3)
                chart.plot(data)
            }
            1 -> {
                val (category, value) = axes()
                val data = chart.createData(ChartTypes.LINE, category, value) as XDDFLineChartData
                data.grouping = Grouping.STANDARD
                data.setVaryColors(false)
                series(data, 1..3)
                chart.plot(data)
            }
            2 -> {
                val data = chart.createData(ChartTypes.PIE, null, null)
                data.setVaryColors(true)
                series(data, 1..1)
                chart.plot(data)
            }
            3 -> {
                val (category, value) = axes()
                val data = chart.createData(ChartTypes.AREA, category, value) as XDDFAreaChartData
                data.grouping = Grouping.STANDARD
                data.setVaryColors(false)
                series(data, 1..3)
                chart.plot(data)
            }
            else -> {
                val x = chart.createValueAxis(AxisPosition.BOTTOM)
                val y = chart.createValueAxis(AxisPosition.LEFT).apply { crosses = AxisCrosses.AUTO_ZERO }
                val data = chart.createData(ChartTypes.SCATTER, x, y) as XDDFScatterChartData
                data.setVaryColors(false)
                data.addSeries(numbers(4), numbers(5)).setTitle("S5", null)
                chart.plot(data)
            }
        }
    }

    // Helpers. zh-CN: 辅助函数.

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

    private fun main(block: () -> Unit) = InstrumentationRegistry.getInstrumentation().runOnMainSync(block)

    /** Runs [call] on the main thread and waits for its callback. zh-CN: 在主线程上运行 [call] 并等待其回调. */
    private fun <T> callback(call: (done: (T) -> Unit) -> Unit): T {
        val latch = CountDownLatch(1)
        var result: Any? = null
        main {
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

    private fun scratch(name: String) = File(context.cacheDir, "device-charts-$name").apply { delete() }

    private companion object {

        const val TAG = "TallyCharts"

        const val CHART_COUNT = 20

        const val KINDS = 5

        const val ACROSS = 4

        const val CHART_COLUMNS = 6

        const val CHART_ROWS = 14

        const val DATA_ROWS = 8

        const val ROWS = 120

        const val COLUMNS = 30

        const val ROUNDS = 2

        const val MAX_RATIO = 1.5

        const val STEP_X = 0.34

        const val STEP_Y = 0.2

        const val FRAME_MS = 48L

        const val SETTLE_MS = 500L

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

        const val NANOS_PER_MS = 1_000_000.0

    }

}

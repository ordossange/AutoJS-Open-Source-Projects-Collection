package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.os.Build
import android.os.Debug
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.util.Log
import android.view.InputDevice
import android.view.MotionEvent
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.StreamXlsxBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.math.max
import kotlin.math.min

/**
 * Roadmap P3.1 large files on a device (D38, D95, appendix D Q3): a workbook of 200,000 and one of 1,000,000 cells and
 * a 100 MB csv open in the viewer and scroll by injected flings (vertical and horizontal), a jump to the last row and
 * flings back up, while a watchdog measures how late the main thread runs posted work and every injected event waits
 * for the viewer to finish handling it; neither may reach the 5 s input dispatch timeout of an ANR. A separate case
 * loads the 1,000,000 cell workbook whole through `BookOpener` with mode `full`, the load the editor needs (P3.2).
 * Each case reports the open time, the source the viewer chose, the jump time, the worst main thread and input delays
 * and the peak PSS / Java heap / native heap to `files/large-check/<case>.json` in the external files directory.
 * The files are generated on the device: the workbooks as plain OOXML with shared strings, a `dimension` element, a
 * date and two number formats and a frozen header row (what a spreadsheet application writes); the csv with eight
 * columns and more rows than a sheet holds, so the viewer shows its first 1,048,576 rows and says so (D110). Each
 * viewer case also reports the cells the viewer would load whole at its start (`fullLoadCells`, D110). A 1,000,000 cell
 * ods (P7.4, D246) is paged by the viewer the same way, and a separate case reads it to the end through the streaming
 * reader with a Java heap peak of at most 96 MB. Runs only with the instrumentation argument `tallyLargeFiles true` (minutes, up to 100 MB of cache);
 * `.python/device_viewer_large_check.py` runs it and prints the numbers.
 * zh-CN: 在设备上验证路线图 P3.1 的大文件 (D38, D95, 附录 D Q3): 20 万与 100 万单元格的工作簿以及 100 MB 的 csv 在查看器中打开, 以注入的
 * 快速滑动 (纵向与横向), 跳到最后一行再向上滑动来滚动; 同时由看门狗测量主线程执行投递任务的延迟, 每个注入事件都等待查看器处理完毕,
 * 两者都不得达到 ANR 的 5 秒输入分发超时. 另一用例以 `full` 模式经 `BookOpener` 整载 100 万单元格的工作簿, 即编辑器 (P3.2) 需要的载入.
 * 每个用例把打开耗时, 查看器选用的来源, 跳转耗时, 主线程与输入的最大延迟, PSS / Java 堆 / 原生堆峰值写到外部文件目录的
 * `files/large-check/<用例>.json`. 文件在设备上生成: 工作簿是带共享字符串, `dimension` 元素, 一种日期与两种数字格式及冻结表头行的普通
 * OOXML (与电子表格应用写出的一致); csv 有八列且行数超过一张工作表的上限, 查看器显示前 1,048,576 行并给出提示 (D110). 查看器用例还记录
 * 启动时查看器会整载的单元格数 (`fullLoadCells`, D110). 100 万单元格的 ods (P7.4, D246) 同样由查看器分页显示, 另一用例经流式读取器把它读到末尾,
 * Java 堆峰值不超过 96 MB. 只在仪器参数 `tallyLargeFiles true` 时运行 (耗时数分钟, 占用至多 100 MB 缓存);
 * `.python/device_viewer_large_check.py` 运行它并输出数值.
 */
@RunWith(AndroidJUnit4::class)
class ViewerLargeFileDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun requireArgument() {
        assumeTrue("needs the instrumentation argument $ARGUMENT true", InstrumentationRegistry.getArguments().getString(ARGUMENT) == "true")
    }

    @Test
    fun workbookOf200kCells() = viewer("xlsx-200k", "large-200k.xlsx", rows = 10_000) { LargeFiles.writeWorkbook(it, 10_000) }

    @Test
    fun workbookOf1mCells() = viewer("xlsx-1m", "large-1m.xlsx", rows = 50_000) { LargeFiles.writeWorkbook(it, 50_000) }

    @Test
    fun odsOf1mCells() = viewer("ods-1m", "large-1m.ods", rows = 50_000) { LargeFiles.writeOds(it, 50_000) }

    @Test
    fun csvOf100Mb() {
        var rows = 0
        viewer("csv-100mb", "large-100mb.csv", rows = { rows }) { rows = LargeFiles.writeCsv(it, CSV_BYTES) }
    }

    @Test
    fun fullLoadOf1mCells() {
        val file = scratch("large-1m-full.xlsx")
        try {
            LargeFiles.writeWorkbook(file, 50_000)
            val report = JSONObject().put("case", "full-1m").put("bytes", file.length()).put("cells", 50_000L * LargeFiles.COLUMNS)
            settle()
            val probe = Probe().also { it.start() }
            val started = SystemClock.uptimeMillis()
            try {
                BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).use { book ->
                    report.put("openMs", SystemClock.uptimeMillis() - started).put("loaded", book.javaClass.simpleName)
                }
            } catch (e: XlsxFailure) {
                report.put("openMs", SystemClock.uptimeMillis() - started).put("failure", e.code)
            } finally {
                probe.finish()
            }
            probe.into(report)
            write(report)
        } finally {
            file.delete()
        }
    }

    @Test
    fun streamOfOds1mCells() {
        val file = scratch("large-1m-stream.ods")
        try {
            LargeFiles.writeOds(file, 50_000)
            val expected = 50_000L * LargeFiles.COLUMNS
            val report = JSONObject().put("case", "ods-stream-1m").put("bytes", file.length()).put("cells", expected)
            settle()
            val probe = Probe().also { it.start() }
            val started = SystemClock.uptimeMillis()
            var cells = 0L
            var lastRow = 0
            try {
                BookOpener.open(file, BookOpener.Request(displayName = file.name)).use { book ->
                    report.put("openMs", SystemClock.uptimeMillis() - started).put("loaded", book.javaClass.simpleName).put("mode", book.mode)
                    book.cursor(book.sheets.first(), 1).use { cursor ->
                        while (true) {
                            val row = cursor.next() ?: break
                            cells += row.cells.size
                            lastRow = row.row
                        }
                    }
                }
            } finally {
                probe.finish()
            }
            report.put("readMs", SystemClock.uptimeMillis() - started).put("readCells", cells).put("lastRow", lastRow)
            probe.into(report)
            write(report)
            assertEquals(XlsxContract.MODE_STREAM, report.getString("mode"))
            assertEquals(expected, cells)
            assertEquals(50_000, lastRow)
            assertTrue("Java heap peak ${report.getLong("javaPeakKb")} KB", report.getLong("javaPeakKb") <= STREAM_HEAP_KB)
        } finally {
            file.delete()
        }
    }

    /**
     * Opens [name] (written by [generate]) in the viewer, scrolls it and records the numbers under [label].
     * zh-CN: 在查看器中打开 [name] (由 [generate] 写出), 滚动它并以 [label] 记录数值.
     */
    private fun viewer(label: String, name: String, rows: Int, generate: (File) -> Unit) = viewer(label, name, { rows }, generate)

    private fun viewer(label: String, name: String, rows: () -> Int, generate: (File) -> Unit) {
        val file = scratch(name)
        try {
            val generating = SystemClock.uptimeMillis()
            generate(file)
            val report = JSONObject().put("case", label).put("bytes", file.length()).put("rows", rows())
                .put("generateMs", SystemClock.uptimeMillis() - generating)
            if (name.endsWith(".xlsx")) StreamXlsxBook.open(file, XlsxContract.FORMAT_XLSX).use { report.put("estimatedCells", it.estimatedCells) }
            settle()
            report.put("fullLoadCells", ViewerFiles.fullLoadCells())
            val probe = Probe().also { it.start() }
            val watch = MainWatch().also { it.start() }
            val input = Input()
            try {
                val started = SystemClock.uptimeMillis()
                ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
                    val frame = await(scenario, OPEN_TIMEOUT_MS) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
                    report.put("openMs", SystemClock.uptimeMillis() - started).put("source", if (frame.styled) "full" else "paged")
                        .put("columns", frame.columns)
                    if (name.endsWith(".xlsx")) {
                        // Roadmap D173: a row beyond the stated last row is answered without reading. zh-CN: 路线图 D173: 超出已知最后一行的行不经读取直接作答.
                        val beyond = SystemClock.uptimeMillis()
                        report.put("beyondReached", jump(scenario, rows() * 10)).put("beyondMs", SystemClock.uptimeMillis() - beyond)
                    }
                    val area = area(scenario)
                    SystemClock.sleep(SETTLE_MS)
                    repeat(VERTICAL_FLINGS) { input.fling(area, vertical = true, forward = true) }
                    repeat(HORIZONTAL_FLINGS) { input.fling(area, vertical = false, forward = true) }
                    repeat(HORIZONTAL_FLINGS) { input.fling(area, vertical = false, forward = false) }
                    // A csv beyond the sheet limits ends at the last row a sheet holds (D110). zh-CN: 超出工作表上限的 csv 止于工作表能容纳的最后一行 (D110).
                    val last = min(rows(), frame.limits.maxRows)
                    val jumping = SystemClock.uptimeMillis()
                    val reached = jump(scenario, last)
                    report.put("jumpMs", SystemClock.uptimeMillis() - jumping).put("jumpRow", last).put("jumpReached", reached)
                    SystemClock.sleep(SETTLE_MS)
                    repeat(VERTICAL_FLINGS) { input.fling(area, vertical = true, forward = false) }
                    repeat(VERTICAL_FLINGS / 2) { input.fling(area, vertical = true, forward = true) }
                    val shown = model(scenario).document.frame
                    report.put("shownRows", shown?.rows ?: 0).put("truncated", shown?.truncated == true).put("maxRows", frame.limits.maxRows)
                }
            } finally {
                watch.finish()
                probe.finish()
            }
            report.put("mainLagMaxMs", watch.maxLag).put("inputMaxMs", input.maxWait).put("events", input.events)
            probe.into(report)
            write(report)
            assertTrue("main thread blocked ${watch.maxLag} ms", watch.maxLag < ANR_MS)
            assertTrue("an input event waited ${input.maxWait} ms", input.maxWait < ANR_MS)
            assertTrue("jump to row ${report.optInt("jumpRow")}", report.optBoolean("jumpReached"))
            assertFalse("a row beyond the end was reached", report.optBoolean("beyondReached"))
            // P7.4: an ods beyond half the full-load limit (D275) is read by the streaming reader and paged. zh-CN: P7.4: 超出整载上限一半 (D275) 的 ods 由流式读取器读取并分页.
            if (name.endsWith(".ods")) assertEquals("paged", report.getString("source"))
            if (report.getInt("rows") > report.getInt("maxRows")) {
                assertTrue("the rows beyond the sheet limits are not marked", report.getBoolean("truncated"))
                assertTrue("shown ${report.getInt("shownRows")} rows", report.getInt("shownRows") == report.getInt("maxRows"))
            }
        } finally {
            file.delete()
        }
    }

    /** Jumps to source row [row] like "go to cell" (A1 input); true once the selection is there. zh-CN: 像 "跳到单元格" 一样跳到源行 [row]. */
    private fun jump(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, row: Int): Boolean {
        val latch = CountDownLatch(1)
        var reached = false
        scenario.onActivity { activity ->
            val model = model(activity)
            model.document.reach(row) { display ->
                if (display != null) {
                    model.grid.frame = model.document.frame
                    model.grid.selection = CellRef(display, 1)
                    model.grid.reveal(display, 1)
                    reached = true
                }
                latch.countDown()
            }
        }
        assertTrue("jump timed out", latch.await(OPEN_TIMEOUT_MS, TimeUnit.MILLISECONDS))
        return reached
    }

    /** The grid area in screen coordinates: the middle of the window below the bars. zh-CN: 网格区域的屏幕坐标: 窗口中部, 栏位以下. */
    private fun area(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): IntArray {
        val area = IntArray(4)
        scenario.onActivity { activity ->
            val decor = activity.window.decorView
            val location = IntArray(2)
            decor.getLocationOnScreen(location)
            area[0] = location[0]
            area[1] = location[1]
            area[2] = decor.width
            area[3] = decor.height
        }
        return area
    }

    /** Injected touch flings; each event waits until the viewer has handled it. zh-CN: 注入的快速滑动; 每个事件都等待查看器处理完毕. */
    private class Input {

        private val automation = InstrumentationRegistry.getInstrumentation().uiAutomation

        var maxWait = 0L
            private set

        var events = 0
            private set

        fun fling(area: IntArray, vertical: Boolean, forward: Boolean) {
            val (left, top, width, height) = area.toList()
            val fromX: Float
            val fromY: Float
            val toX: Float
            val toY: Float
            if (vertical) {
                fromX = left + width * 0.5f
                toX = fromX
                fromY = top + height * (if (forward) 0.80f else 0.40f)
                toY = top + height * (if (forward) 0.40f else 0.80f)
            } else {
                fromY = top + height * 0.6f
                toY = fromY
                fromX = left + width * (if (forward) 0.85f else 0.25f)
                toX = left + width * (if (forward) 0.25f else 0.85f)
            }
            val down = SystemClock.uptimeMillis()
            inject(down, down, MotionEvent.ACTION_DOWN, fromX, fromY)
            for (step in 1..FLING_STEPS) {
                SystemClock.sleep(FLING_STEP_MS)
                val f = step.toFloat() / FLING_STEPS
                inject(down, SystemClock.uptimeMillis(), MotionEvent.ACTION_MOVE, fromX + (toX - fromX) * f, fromY + (toY - fromY) * f)
            }
            inject(down, SystemClock.uptimeMillis(), MotionEvent.ACTION_UP, toX, toY)
            SystemClock.sleep(FLING_PAUSE_MS)
        }

        private fun inject(down: Long, time: Long, action: Int, x: Float, y: Float) {
            val event = MotionEvent.obtain(down, time, action, x, y, 0).apply { source = InputDevice.SOURCE_TOUCHSCREEN }
            try {
                val started = SystemClock.uptimeMillis()
                // sync waits until the viewer has finished handling the event (INJECT_INPUT_EVENT_MODE_WAIT_FOR_FINISH).
                // zh-CN: sync 等待查看器处理完该事件 (INJECT_INPUT_EVENT_MODE_WAIT_FOR_FINISH).
                automation.injectInputEvent(event, true)
                maxWait = max(maxWait, SystemClock.uptimeMillis() - started)
                events++
            } finally {
                event.recycle()
            }
        }

    }

    /**
     * Measures how late the main thread runs posted work, counting the wait of a post that has not run yet.
     * zh-CN: 测量主线程执行投递任务的延迟, 尚未执行的投递按已等待的时间计.
     */
    private class MainWatch : Thread("tally-large-main-watch") {

        private val handler = Handler(Looper.getMainLooper())

        @Volatile
        private var running = true

        @Volatile
        var maxLag = 0L
            private set

        override fun run() {
            while (running) {
                val posted = SystemClock.uptimeMillis()
                val ran = CountDownLatch(1)
                handler.post {
                    maxLag = max(maxLag, SystemClock.uptimeMillis() - posted)
                    ran.countDown()
                }
                while (!ran.await(WATCH_STEP_MS, TimeUnit.MILLISECONDS)) {
                    maxLag = max(maxLag, SystemClock.uptimeMillis() - posted)
                    if (!running) return
                }
                Thread.sleep(WATCH_STEP_MS)
            }
        }

        fun finish() {
            running = false
            join(WATCH_STEP_MS * 20)
        }

    }

    /** Samples PSS, the Java heap and the native heap of this process. zh-CN: 采样本进程的 PSS, Java 堆与原生堆. */
    private class Probe : Thread("tally-large-probe") {

        @Volatile
        private var running = true

        private val baseline = Debug.getPss()

        private var pss = baseline

        private var java = 0L

        private var native = 0L

        override fun run() {
            while (running) {
                sample()
                Thread.sleep(PROBE_STEP_MS)
            }
        }

        private fun sample() {
            val runtime = Runtime.getRuntime()
            pss = max(pss, Debug.getPss())
            java = max(java, runtime.totalMemory() - runtime.freeMemory())
            native = max(native, Debug.getNativeHeapAllocatedSize())
        }

        fun finish() {
            running = false
            join(PROBE_STEP_MS * 20)
            sample()
        }

        fun into(report: JSONObject) {
            report.put("pssBaselineKb", baseline).put("pssPeakKb", pss).put("javaPeakKb", java / 1024).put("nativePeakKb", native / 1024)
                .put("javaMaxKb", Runtime.getRuntime().maxMemory() / 1024)
        }

    }

    private fun model(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        var model: ViewerViewModel? = null
        scenario.onActivity { model = model(it) }
        return model!!
    }

    private fun model(activity: ThreeTallySheetViewerActivity): ViewerViewModel = ViewModelProvider(activity)[ViewerViewModel::class.java]

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, timeout: Long, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + timeout
        while (true) {
            var value: T? = null
            scenario.onActivity { value = probe(model(it)) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("timed out; phase=" + model(scenario).document.phase)
            SystemClock.sleep(POLL_MS)
        }
    }

    /** Lets the garbage of the generator go before the baseline. zh-CN: 在取基线之前回收生成器留下的垃圾. */
    private fun settle() {
        repeat(3) {
            Runtime.getRuntime().gc()
            SystemClock.sleep(300)
        }
    }

    private fun write(report: JSONObject) {
        report.put("device", Build.MODEL).put("api", Build.VERSION.SDK_INT)
        val directory = File(context.getExternalFilesDir(null), "large-check").apply { mkdirs() }
        File(directory, report.getString("case") + ".json").writeText(report.toString())
        Log.i(TAG, report.toString())
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-large-$name").apply { delete() }

    private companion object {

        const val TAG = "TallyLargeFile"

        const val ARGUMENT = "tallyLargeFiles"

        const val CSV_BYTES = 100L * 1024 * 1024

        /** P7.4 acceptance: the Java heap peak of streaming a 1,000,000 cell ods. zh-CN: P7.4 验收: 流式读取 100 万单元格 ods 的 Java 堆峰值. */
        const val STREAM_HEAP_KB = 96L * 1024

        const val ANR_MS = 5_000L

        const val OPEN_TIMEOUT_MS = 300_000L

        const val SETTLE_MS = 1_000L

        const val POLL_MS = 100L

        const val VERTICAL_FLINGS = 12

        const val HORIZONTAL_FLINGS = 4

        const val FLING_STEPS = 6

        const val FLING_STEP_MS = 10L

        const val FLING_PAUSE_MS = 700L

        const val WATCH_STEP_MS = 100L

        const val PROBE_STEP_MS = 250L

    }

}

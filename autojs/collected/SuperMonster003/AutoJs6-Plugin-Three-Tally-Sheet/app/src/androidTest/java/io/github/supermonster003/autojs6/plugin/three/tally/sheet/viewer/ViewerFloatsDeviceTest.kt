package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import android.net.Uri
import android.os.Build
import android.os.Debug
import android.os.SystemClock
import android.util.Log
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridGeometry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridPainter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridState
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFClientAnchor
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.json.JSONObject
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import org.junit.runner.RunWith
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.min

/**
 * Roadmap P8.4 on a device (D250): the pictures of a sheet land on the pixel rectangles their anchors give, also across
 * the frozen panes and after scrolling, where each pane clips them; a tap finds the picture on top; a picture is saved
 * with its own bytes; 50 large pictures scroll with the decoded bitmaps inside the 32 MB cache.
 * zh-CN: 在设备上验证路线图 P8.4 (D250): 工作表的图片落在其锚点给出的像素矩形上, 跨冻结窗格与滚动之后也如此, 并由各窗格裁剪; 点按找到最上层的
 * 图片; 图片按其自身字节保存; 50 张大图滚动时解码后的位图不超出 32 MB 缓存.
 */
@RunWith(AndroidJUnit4::class)
class ViewerFloatsDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    /** One picture of the fixture: its color and anchor (POI indexes, offsets in dp). zh-CN: 夹具的一张图片: 颜色与锚点 (POI 下标, 偏移以 dp 计). */
    private class Spot(
        val color: Int, val column1: Int, val dx1: Int, val row1: Int, val dy1: Int, val column2: Int, val dx2: Int, val row2: Int, val dy2: Int,
    )

    @Test
    fun picturesLandOnTheirAnchorsAcrossPanes() {
        val file = scratch("floats.xlsx").apply { writeSpots(this) }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val frame = await(scenario) { model -> model.document.frame?.takeIf { model.document.phase == ViewerDocument.Phase.Ready && it.floats.size == SPOTS.size } }
            val model = model(scenario)
            val document = model.document
            assertEquals(1, frame.freezeColumns)
            assertEquals(2, frame.freezeRows)
            assertEquals(listOf(FloatKind.PICTURE, FloatKind.PICTURE, FloatKind.PICTURE), frame.floats.map { it.float.kind })

            val density = model.grid.density
            val state = GridState(density)
            val painter = GridPainter(density)
            val width = ceil(state.rowHeaderWidth(frame.rows) + frame.columnAxis.start(12)).toInt()
            val height = ceil(state.header + frame.rowAxis.start(12)).toInt()
            val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)
            lateinit var g: GridGeometry
            main {
                state.frame = frame
                state.resize(width, height)
                g = state.geometry()!!
            }
            assertEquals("frozen columns on the test canvas", 1, g.freezeColumns)
            assertEquals("frozen rows on the test canvas", 2, g.freezeRows)
            val line = FREEZE_LINE_DP / 2 * density + TOLERANCE_PX

            fun render(): IntArray {
                val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
                while (true) {
                    var idle = false
                    main {
                        painter.draw(canvas, g, state, document::row, false, document.pictures)
                        document.pictures.flush()
                        idle = document.pictures.idle
                    }
                    val pixels = IntArray(width * height).also { bitmap.getPixels(it, 0, width, 0, 0, width, height) }
                    if (idle && SPOTS.all { bounds(pixels, width, height, it.color) != null }) return pixels
                    if (SystemClock.uptimeMillis() > deadline) fail("pictures not drawn; cached bytes=" + document.pictures.size)
                    SystemClock.sleep(POLL_MS)
                }
            }

            fun check(label: String, sx: Double, sy: Double) {
                main { state.scrollTo(sx, sy) }
                assertEquals(sx, state.scrollX, 0.001)
                assertEquals(sy, state.scrollY, 0.001)
                val pixels = render()
                for ((index, spot) in SPOTS.withIndex()) {
                    val expected = visible(g, content(frame, spot), sx, sy)
                    assertNotNull("$label picture $index visible", expected)
                    val actual = bounds(pixels, width, height, spot.color)!!
                    // An edge on a freeze line lies under the line. zh-CN: 位于冻结线上的边被冻结线盖住.
                    val boundaries = floatArrayOf(g.rowHeader + g.frozenWidth, g.header + g.frozenHeight)
                    edge("$label picture $index left", expected!![0], actual[0].toFloat(), boundaries[0], line)
                    edge("$label picture $index top", expected[1], actual[1].toFloat(), boundaries[1], line)
                    edge("$label picture $index right", expected[2], actual[2] + 1f, boundaries[0], line)
                    edge("$label picture $index bottom", expected[3], actual[3] + 1f, boundaries[1], line)
                }
            }

            // At rest the picture across the frozen corner is drawn whole. zh-CN: 静止时跨冻结角的图片完整绘出.
            check("at rest", 0.0, 0.0)
            // Scrolled until the first picture slides under the frozen rows; the picture across the corner keeps its frozen part.
            // zh-CN: 滚动到第一张图片滑入冻结行之下; 跨冻结角的图片保留其冻结部分.
            val first = content(frame, SPOTS[0])
            val sy = first[1] - g.frozenHeight + SCROLL_PAST_PX
            check("scrolled", SCROLL_X_PX.toDouble(), sy.toDouble())

            // A tap in the middle of a picture selects it. zh-CN: 在图片中部点按即选中它.
            main { state.scrollTo(0.0, 0.0) }
            val middle = content(frame, SPOTS[2])
            val hit = state.floatAt(g.rowHeader + (middle[0] + middle[2]) / 2, g.header + (middle[1] + middle[3]) / 2)
            assertEquals(2, hit?.float?.index)
            assertEquals(null, state.floatAt(g.rowHeader + 1f, g.header + 1f))
            bitmap.recycle()
        }
        file.delete()
    }

    @Test
    fun savingAPictureWritesItsBytes() {
        val file = scratch("save.xlsx").apply { writeSpots(this) }
        val target = scratch("saved.png")
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val frame = await(scenario) { model -> model.document.frame?.takeIf { model.document.phase == ViewerDocument.Phase.Ready && it.floats.size == SPOTS.size } }
            val model = model(scenario)
            val float = frame.floats[1].float
            assertEquals("image/png", float.mimeType)
            val ok = callback<Boolean> { done -> model.savePicture(Uri.fromFile(target), float, done) }
            assertTrue(ok)
            assertArrayEquals(png(SPOTS[1].color), target.readBytes())
        }
        file.delete()
        target.delete()
    }

    @Test
    fun manyLargePicturesScrollInsideTheCache() {
        val file = scratch("pictures-50.xlsx")
        val generating = SystemClock.uptimeMillis()
        val picture = largeJpeg()
        writeLarge(file, picture)
        val report = JSONObject().put("case", "pictures-50").put("bytes", file.length()).put("pictureBytes", picture.size)
            .put("generateMs", SystemClock.uptimeMillis() - generating)
        settle()
        val baseline = Debug.getPss()
        var javaPeak = 0L
        var nativePeak = 0L
        var pssPeak = baseline
        var cachePeak = 0
        var waitPeak = 0L
        var steps = 0
        fun sample() {
            val runtime = Runtime.getRuntime()
            javaPeak = max(javaPeak, runtime.totalMemory() - runtime.freeMemory())
            nativePeak = max(nativePeak, Debug.getNativeHeapAllocatedSize())
            pssPeak = max(pssPeak, Debug.getPss())
        }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val frame = await(scenario) { model -> model.document.frame?.takeIf { model.document.phase == ViewerDocument.Phase.Ready && it.floats.size == LARGE_COUNT } }
            val model = model(scenario)
            val document = model.document
            val grid = model.grid
            val g = await(scenario) { it.grid.geometry()?.takeIf { geometry -> geometry.width > 0 && geometry.height > 0 } }
            val stepX = g.bodyWidth * STEP_SHARE
            val stepY = g.bodyHeight * STEP_SHARE
            val started = SystemClock.uptimeMillis()
            var y = 0.0
            var forward = true
            while (true) {
                val xs = generateSequence(0.0) { it + stepX }.takeWhile { it < g.maxScrollX + stepX }.map { min(it, g.maxScrollX) }.toList()
                for (x in if (forward) xs else xs.reversed()) {
                    main { grid.scrollTo(x, y) }
                    steps++
                    // Let the grid draw the new position before waiting for the decoder. zh-CN: 先让网格绘制新位置, 再等待解码.
                    SystemClock.sleep(FRAME_WAIT_MS)
                    val waiting = SystemClock.uptimeMillis()
                    while (true) {
                        var idle = false
                        main {
                            idle = document.pictures.idle
                            cachePeak = max(cachePeak, document.pictures.size)
                        }
                        sample()
                        if (idle) break
                        if (SystemClock.uptimeMillis() - waiting > TIMEOUT_MS) fail("decoding stalled at $x, $y")
                        SystemClock.sleep(POLL_MS)
                    }
                    waitPeak = max(waitPeak, SystemClock.uptimeMillis() - waiting)
                    assertEquals(ViewerDocument.Phase.Ready, document.phase)
                }
                if (y >= g.maxScrollY) break
                y = min(y + stepY, g.maxScrollY)
                forward = !forward
            }
            var decodes = 0
            var failed = 0
            main {
                decodes = document.pictures.decodes
                failed = frame.floats.count { document.pictures.failed(it.float) }
            }
            report.put("scrollMs", SystemClock.uptimeMillis() - started).put("steps", steps).put("decodes", decodes).put("failed", failed)
                .put("cachePeakKb", cachePeak / 1024).put("waitPeakMs", waitPeak)
                .put("pssBaselineKb", baseline).put("pssPeakKb", pssPeak).put("javaPeakKb", javaPeak / 1024)
                .put("nativePeakKb", nativePeak / 1024).put("javaMaxKb", Runtime.getRuntime().maxMemory() / 1024)
                .put("viewport", "${g.width}x${g.height}").put("density", grid.density.toDouble())
            write(report)
            assertEquals("failed pictures", 0, failed)
            assertTrue("every picture decoded at least once: $decodes", decodes >= LARGE_COUNT)
            assertTrue("cache within 32 MB: ${cachePeak / 1024} KB", cachePeak <= CACHE_BYTES)
        }
        file.delete()
    }

    // Fixtures. zh-CN: 夹具.

    /**
     * Columns of 84 dp and rows of 40 dp as the file sets them, column A and rows 1 - 2 frozen, three pictures: one in the
     * body, one across the frozen corner and one with offsets on every side.
     * zh-CN: 文件设定的列宽 84 dp 与行高 40 dp, 冻结 A 列与第 1 - 2 行, 三张图片: 一张在主体中, 一张跨冻结角, 一张四边都有偏移.
     */
    private fun writeSpots(file: File) {
        XSSFWorkbook().use { book ->
            val sheet = book.createSheet("Floats")
            for (column in 0 until COLUMNS) sheet.setColumnWidth(column, COLUMN_CHARS * 256)
            for (row in 0 until ROWS) sheet.createRow(row).heightInPoints = ROW_POINTS
            sheet.getRow(ROWS - 1).createCell(COLUMNS - 1).setCellValue("end")
            sheet.createFreezePane(1, 2)
            val drawing = sheet.createDrawingPatriarch()
            for (spot in SPOTS) {
                val index = book.addPicture(png(spot.color), Workbook.PICTURE_TYPE_PNG)
                val anchor = XSSFClientAnchor(emu(spot.dx1), emu(spot.dy1), emu(spot.dx2), emu(spot.dy2), spot.column1, spot.row1, spot.column2, spot.row2)
                drawing.createPicture(anchor, index)
            }
            FileOutputStream(file).use { book.write(it) }
        }
    }

    /** 50 copies of [picture], 5 across and 10 down, each over 4 columns and 20 rows. zh-CN: [picture] 的 50 份副本, 横 5 纵 10, 每张占 4 列 20 行. */
    private fun writeLarge(file: File, picture: ByteArray) {
        XSSFWorkbook().use { book ->
            val sheet = book.createSheet("Pictures")
            val drawing = sheet.createDrawingPatriarch()
            for (i in 0 until LARGE_COUNT) {
                val index = book.addPicture(picture, Workbook.PICTURE_TYPE_JPEG)
                val column = (i % LARGE_ACROSS) * LARGE_COLUMNS
                val row = (i / LARGE_ACROSS) * LARGE_ROWS
                drawing.createPicture(XSSFClientAnchor(0, 0, 0, 0, column, row, column + LARGE_COLUMNS, row + LARGE_ROWS), index)
            }
            FileOutputStream(file).use { book.write(it) }
        }
    }

    private fun largeJpeg(): ByteArray {
        val bitmap = Bitmap.createBitmap(LARGE_WIDTH, LARGE_HEIGHT, Bitmap.Config.ARGB_8888)
        try {
            val canvas = Canvas(bitmap)
            canvas.drawPaint(Paint().apply { shader = LinearGradient(0f, 0f, LARGE_WIDTH.toFloat(), LARGE_HEIGHT.toFloat(), Color.YELLOW, Color.MAGENTA, Shader.TileMode.CLAMP) })
            val paint = Paint(Paint.ANTI_ALIAS_FLAG)
            for (i in 0 until 60) {
                paint.color = Color.HSVToColor(floatArrayOf(i * 6f, 0.8f, 0.9f))
                canvas.drawCircle((i * 397 % LARGE_WIDTH).toFloat(), (i * 211 % LARGE_HEIGHT).toFloat(), 80f + i * 4, paint)
            }
            return ByteArrayOutputStream().also { bitmap.compress(Bitmap.CompressFormat.JPEG, 85, it) }.toByteArray()
        } finally {
            bitmap.recycle()
        }
    }

    private fun png(color: Int): ByteArray {
        val bitmap = Bitmap.createBitmap(64, 48, Bitmap.Config.ARGB_8888)
        try {
            bitmap.eraseColor(color)
            return ByteArrayOutputStream().also { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }.toByteArray()
        } finally {
            bitmap.recycle()
        }
    }

    // Expected rectangles. zh-CN: 期望矩形.

    /**
     * The content rectangle of [spot] in pixels: the viewer's column and row starts plus the offsets as fractions of the
     * sizes the file sets (84 dp, 40 dp).
     * zh-CN: [spot] 的内容矩形 (像素): 查看器的列与行起点, 加上按文件所设尺寸 (84 dp, 40 dp) 换算为比例的偏移.
     */
    private fun content(frame: SheetFrame, spot: Spot): FloatArray {
        fun x(column: Int, dx: Int) = (frame.columnAxis.start(column + 1) + dx / COLUMN_DP * frame.columnAxis.size(column + 1)).toFloat()
        fun y(row: Int, dy: Int) = (frame.rowAxis.start(row + 1) + dy / ROW_DP * frame.rowAxis.size(row + 1)).toFloat()
        return floatArrayOf(x(spot.column1, spot.dx1), y(spot.row1, spot.dy1), x(spot.column2, spot.dx2), y(spot.row2, spot.dy2))
    }

    /**
     * Where [rect] shows on screen at scroll [sx], [sy]: the union of its parts in the four panes, each moved with its pane
     * and clipped to it; null when nothing shows.
     * zh-CN: [rect] 在滚动位置 [sx], [sy] 时的屏幕位置: 其在四个窗格中各部分的并集, 每部分随窗格移动并裁剪到窗格内; 完全不可见时为 null.
     */
    private fun visible(g: GridGeometry, rect: FloatArray, sx: Double, sy: Double): FloatArray? {
        val left = g.rowHeader + g.frozenWidth
        val top = g.header + g.frozenHeight
        val w = g.width.toFloat()
        val h = g.height.toFloat()
        val scrolledX = (g.rowHeader - sx).toFloat()
        val scrolledY = (g.header - sy).toFloat()
        val panes = listOf(
            floatArrayOf(left, top, w, h, scrolledX, scrolledY),
            floatArrayOf(left, g.header, w, top, scrolledX, g.header),
            floatArrayOf(g.rowHeader, top, left, h, g.rowHeader, scrolledY),
            floatArrayOf(g.rowHeader, g.header, left, top, g.rowHeader, g.header),
        )
        var union: FloatArray? = null
        for (pane in panes) {
            val l = max(pane[0], rect[0] + pane[4])
            val t = max(pane[1], rect[1] + pane[5])
            val r = min(pane[2], rect[2] + pane[4])
            val b = min(pane[3], rect[3] + pane[5])
            if (r <= l || b <= t) continue
            union = union?.let { floatArrayOf(min(it[0], l), min(it[1], t), max(it[2], r), max(it[3], b)) } ?: floatArrayOf(l, t, r, b)
        }
        return union
    }

    private fun edge(label: String, expected: Float, actual: Float, boundary: Float, line: Float) {
        val tolerance = if (abs(expected - boundary) < 0.01f) line else TOLERANCE_PX
        assertTrue("$label: expected $expected, drawn $actual (tolerance $tolerance)", abs(expected - actual) <= tolerance)
    }

    /** The bounding box of the pixels near [color], as [minX, minY, maxX, maxY]. zh-CN: 接近 [color] 的像素的外接框, 为 [minX, minY, maxX, maxY]. */
    private fun bounds(pixels: IntArray, width: Int, height: Int, color: Int): IntArray? {
        var minX = Int.MAX_VALUE
        var minY = Int.MAX_VALUE
        var maxX = -1
        var maxY = -1
        for (y in 0 until height) {
            val row = y * width
            for (x in 0 until width) {
                if (!near(pixels[row + x], color)) continue
                if (x < minX) minX = x
                if (x > maxX) maxX = x
                if (y < minY) minY = y
                if (y > maxY) maxY = y
            }
        }
        return if (maxX < 0) null else intArrayOf(minX, minY, maxX, maxY)
    }

    private fun near(pixel: Int, color: Int): Boolean = abs(Color.red(pixel) - Color.red(color)) <= COLOR_SLACK &&
        abs(Color.green(pixel) - Color.green(color)) <= COLOR_SLACK && abs(Color.blue(pixel) - Color.blue(color)) <= COLOR_SLACK

    private fun emu(dp: Int): Int = dp * EMU_PER_DP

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

    /** Lets the garbage of the generator go before the baseline. zh-CN: 在取基线之前回收生成器留下的垃圾. */
    private fun settle() {
        repeat(3) {
            Runtime.getRuntime().gc()
            SystemClock.sleep(300)
        }
    }

    private fun write(report: JSONObject) {
        report.put("device", Build.MODEL).put("api", Build.VERSION.SDK_INT)
        val directory = File(context.getExternalFilesDir(null), "floats-check").apply { mkdirs() }
        File(directory, report.getString("case") + ".json").writeText(report.toString())
        Log.i(TAG, report.toString())
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-floats-$name").apply { delete() }

    private companion object {

        const val TAG = "TallyFloats"

        const val COLUMNS = 20

        const val ROWS = 40

        const val COLUMN_CHARS = 12

        /** 12 characters of 7 dp. zh-CN: 12 个字符, 每个 7 dp. */
        const val COLUMN_DP = 84f

        const val ROW_POINTS = 30f

        const val ROW_DP = 40f

        const val EMU_PER_DP = 9525

        val SPOTS = listOf(
            Spot(Color.RED, 3, 42, 4, 10, 5, 0, 8, 0),
            Spot(Color.GREEN, 0, 42, 0, 20, 2, 42, 3, 20),
            Spot(Color.BLUE, 7, 21, 2, 10, 9, 21, 5, 30),
        )

        const val FREEZE_LINE_DP = 1.5f

        const val TOLERANCE_PX = 1f

        const val COLOR_SLACK = 40

        const val SCROLL_X_PX = 30

        const val SCROLL_PAST_PX = 10f

        const val LARGE_COUNT = 50

        const val LARGE_ACROSS = 5

        const val LARGE_COLUMNS = 4

        const val LARGE_ROWS = 20

        const val LARGE_WIDTH = 3000

        const val LARGE_HEIGHT = 2000

        const val CACHE_BYTES = 32 * 1024 * 1024

        const val STEP_SHARE = 0.8f

        const val FRAME_WAIT_MS = 120L

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

    }

}

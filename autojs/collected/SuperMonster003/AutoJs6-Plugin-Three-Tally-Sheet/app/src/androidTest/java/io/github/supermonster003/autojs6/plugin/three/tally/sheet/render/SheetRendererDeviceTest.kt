package io.github.supermonster003.autojs6.plugin.three.tally.sheet.render

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.os.Build
import android.os.Debug
import android.os.SystemClock
import android.util.Log
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ThreeTallySheetViewerActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerDocument
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerViewModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridGeometry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridPainter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridState
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.FontUnderline
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.VerticalAlignment
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.xddf.usermodel.chart.AxisPosition
import org.apache.poi.xddf.usermodel.chart.BarDirection
import org.apache.poi.xddf.usermodel.chart.ChartTypes
import org.apache.poi.xddf.usermodel.chart.XDDFBarChartData
import org.apache.poi.xddf.usermodel.chart.XDDFDataSourcesFactory
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFClientAnchor
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import org.junit.runner.RunWith
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.util.Calendar
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.max

/**
 * The offscreen render of roadmap P10.1 on a device. The benchmark fixture (fonts, fills, borders, alignments, number
 * formats, wrapping, a merged area, a color scale, a cell rule, a data bar, a png picture and a bar chart, no freeze
 * panes) drawn by [SheetRenderer] at the viewer's density equals, pixel for pixel, what the viewer's [GridPainter] draws
 * for the same sheet with the viewer's own picture and chart caches; the viewer's headers, the separator lines they
 * draw into the first cells and the page edge beyond the last grid line are left out (selection and scroll bars are not
 * drawn). Both images come from the build under test, so no reference image is committed. A second case renders about
 * 4000 x 4000 pixels and reports the time and the heap peaks for appendix F of the roadmap (`TALLY_RENDER|...` in
 * logcat and `render-check/` of the external files directory).
 * zh-CN: 在设备上验证路线图 P10.1 的离屏渲染. 基准夹具 (字体, 填充, 边框, 对齐, 数字格式, 自动换行, 一个合并区域, 色阶, 单元格规则, 数据条, 一张 png
 * 图片与一个柱形图, 无冻结窗格) 由 [SheetRenderer] 按查看器的密度绘制的结果, 与查看器的 [GridPainter] 用查看器自己的图片与图表缓存为同一工作表绘制的
 * 结果逐像素一致; 比较时去掉查看器的表头, 表头画进首行首列的分隔线, 以及最后一条网格线之外的页面边缘 (选区与滚动条不画). 两张图都来自被测构建, 因此不入库
 * 参考图. 第二个用例渲染约 4000 x 4000 像素, 报告耗时与堆峰值, 供路线图附录 F 使用 (logcat 的 `TALLY_RENDER|...` 与外部文件目录的
 * `render-check/`).
 */
@RunWith(AndroidJUnit4::class)
class SheetRendererDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun theOffscreenRenderEqualsTheViewerPixelForPixel() {
        val file = scratch("bench.xlsx").apply { writeBench(this) }
        try {
            // Read-only, as the viewer showed files before roadmap P12.5: the editor's grid adds empty rows and columns.
            // zh-CN: 以只读打开, 与路线图 P12.5 之前的查看器一致: 编辑器的网格会多出空行与空列.
            ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file, readOnly = true)).use { scenario ->
                val frame = await(scenario) { model -> model.document.frame?.takeIf { model.document.phase == ViewerDocument.Phase.Ready && it.floats.size == 2 } }
                val model = model(scenario)
                val document = model.document
                assertEquals(0, frame.freezeRows)
                assertEquals(0, frame.freezeColumns)
                assertEquals(setOf(FloatKind.PICTURE, FloatKind.CHART), frame.floats.map { it.float.kind }.toSet())
                val density = model.grid.density

                // The offscreen image at the viewer's density, without headings, grid lines on white (the defaults).
                // zh-CN: 按查看器密度的离屏图片, 不画行列表头, 白底且有网格线 (默认值).
                val offscreen = offscreen(file, density.toDouble())
                val width = offscreen.width
                val height = offscreen.height

                // The viewer's drawing, moved so that cell A1 starts on a whole pixel (cx, cy); the canvas is larger than
                // the sheet, so there is nothing to scroll and no scroll bar.
                // zh-CN: 查看器的绘制, 平移到 A1 起于整像素 (cx, cy); 画布比工作表大, 因此无可滚动内容, 也没有滚动条.
                val state = GridState(density)
                val painter = GridPainter(density)
                val rowHeader = state.rowHeaderWidth(frame.rows)
                val cx = ceil(rowHeader).toInt()
                val cy = ceil(state.header).toInt()
                val canvasWidth = cx + width + MARGIN_PX
                val canvasHeight = cy + height + MARGIN_PX
                val viewer = Bitmap.createBitmap(canvasWidth, canvasHeight, Bitmap.Config.ARGB_8888)
                lateinit var g: GridGeometry
                main {
                    state.frame = frame
                    state.resize(canvasWidth, canvasHeight)
                    g = state.geometry()!!
                }
                assertEquals(rowHeader, g.rowHeader, 0f)
                val canvas = Canvas(viewer)
                canvas.translate(cx - g.rowHeader, cy - g.header)
                val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
                var settled = 0
                // Until the picture and the chart are in the viewer's caches and one more frame drew them.
                // zh-CN: 直到图片与图表都进入查看器的缓存, 并且又画了一帧.
                while (settled < 2) {
                    var idle = false
                    main {
                        viewer.eraseColor(Color.WHITE)
                        painter.draw(canvas, g, state, document::row, false, document.pictures, document.charts)
                        document.pictures.flush()
                        idle = document.pictures.idle && document.charts.idle && document.charts.renders >= 1
                    }
                    settled = if (idle) settled + 1 else 0
                    if (SystemClock.uptimeMillis() > deadline) fail("the viewer did not draw its floats; charts=${document.charts.renders}")
                    if (settled < 2) SystemClock.sleep(POLL_MS)
                }

                // The header separator lines are density pixels wide around cx / cy; the last column and row of the image hold
                // the outer grid line over the background, where the viewer shows its page.
                // zh-CN: 表头分隔线以 cx / cy 为中心宽 density 像素; 图片的最后一列与最后一行是背景上的外侧网格线, 查看器在那里露出页面底色.
                val skip = ceil(density / 2).toInt() + 1
                val compareWidth = width - skip - 1
                val compareHeight = height - skip - 1
                assertTrue("the image is large enough to compare", compareWidth > 100 && compareHeight > 100)
                val expected = IntArray(compareWidth * compareHeight)
                val actual = IntArray(compareWidth * compareHeight)
                viewer.getPixels(expected, 0, compareWidth, cx + skip, cy + skip, compareWidth, compareHeight)
                offscreen.getPixels(actual, 0, compareWidth, skip, skip, compareWidth, compareHeight)
                var mismatches = 0
                var worst = 0
                var first: Pair<Int, Int>? = null
                for (i in expected.indices) {
                    if (expected[i] == actual[i]) continue
                    mismatches++
                    worst = max(worst, channelDifference(expected[i], actual[i]))
                    if (first == null) first = (i % compareWidth + skip) to (i / compareWidth + skip)
                }
                val report = JSONObject()
                    .put("case", "pixels")
                    .put("density", density.toDouble())
                    .put("width", width)
                    .put("height", height)
                    .put("compared", compareWidth.toLong() * compareHeight)
                    .put("mismatches", mismatches)
                    .put("worstChannel", worst)
                    .put("first", first?.let { "${it.first},${it.second}" })
                if (mismatches > 0) {
                    // Both images go next to the report for a look; they are never committed. zh-CN: 两张图放在报告旁边供查看, 从不入库.
                    save(viewer, "pixels-viewer.png")
                    save(offscreen, "pixels-offscreen.png")
                }
                write(report)
                viewer.recycle()
                offscreen.recycle()
                assertEquals("pixels that differ from the viewer: $report", 0, mismatches)
            }
        } finally {
            file.delete()
        }
    }

    @Test
    fun aRenderOf4000By4000PixelsReportsItsTimeAndHeap() {
        val file = scratch("large.xlsx").apply { writeLarge(this) }
        val output = scratch("large.png")
        try {
            // The range whose image is about 4000 x 4000 at scale 2: the columns and rows that stay within 2000 dp.
            // zh-CN: 比例 2 下图片约为 4000 x 4000 的范围: 累计不超过 2000 dp 的列与行.
            val range = squareRange(file, LARGE_SCALE, LARGE_SIDE_PX)
            settle()
            val probe = HeapProbe().apply { start() }
            val began = SystemClock.elapsedRealtimeNanos()
            var laidOut = 0L
            val result = renderTo(file, LARGE_SCALE, range, output) { laidOut = SystemClock.elapsedRealtimeNanos() }
            val ended = SystemClock.elapsedRealtimeNanos()
            probe.finish()
            @Suppress("UNCHECKED_CAST")
            val page = (result["pages"] as List<Map<String, Any?>>).single()
            val width = page["width"] as Int
            val height = page["height"] as Int
            assertTrue("about 4000 px wide: $width", abs(width - LARGE_SIDE_PX) < 200)
            assertTrue("about 4000 px high: $height", abs(height - LARGE_SIDE_PX) < 200)
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeFile(output.path, bounds)
            assertEquals(width, bounds.outWidth)
            assertEquals(height, bounds.outHeight)
            assertEquals(output.length(), (page["sizeBytes"] as Number).toLong())
            val report = JSONObject()
                .put("case", "large")
                .put("range", range)
                .put("width", width)
                .put("height", height)
                .put("layoutMs", (laidOut - began) / 1_000_000)
                .put("totalMs", (ended - began) / 1_000_000)
                .put("javaPeakMiB", probe.javaPeak / MIB)
                .put("nativePeakMiB", probe.nativePeak / MIB)
                .put("pngBytes", output.length())
                .put("maxMemoryMiB", Runtime.getRuntime().maxMemory() / MIB)
            write(report)
            Log.i(
                TAG,
                "TALLY_RENDER|${Build.MODEL}|${Build.VERSION.SDK_INT}|${width}x$height|layout=${report.getLong("layoutMs")}ms|total=${report.getLong("totalMs")}ms" +
                    "|javaPeak=${report.getDouble("javaPeakMiB")}MiB|nativePeak=${report.getDouble("nativePeakMiB")}MiB|png=${output.length()}",
            )
        } finally {
            file.delete()
            output.delete()
        }
    }

    // Rendering. zh-CN: 渲染.

    private fun options(scale: Double, range: String?): Pair<XlsxOptions, RenderOptions> {
        val values = MapValues(
            listOfNotNull(
                XlsxContract.KEY_CONTRACT_VERSION to XlsxContract.CONTRACT_VERSION,
                XlsxContract.KEY_SCALE to scale,
                range?.let { XlsxContract.KEY_RANGE to it },
            ).toMap(),
        )
        val options = XlsxOptions(values)
        return options to RenderOptions.of(options, values)
    }

    private fun offscreen(file: File, scale: Double): Bitmap {
        val bytes = ByteArrayOutputStream()
        val (options, render) = options(scale, null)
        RenderSource.file(file, options, file.name, null).use { source ->
            val renderer = SheetRenderer(null)
            val layout = renderer.layout(source, options, render)
            val result = renderer.render(layout, render, renderer.plan(layout, render), listOf(bytes), null)
            assertEquals("[]", result["warnings"].toString())
        }
        val decoded = BitmapFactory.decodeByteArray(bytes.toByteArray(), 0, bytes.size(), BitmapFactory.Options().apply { inPreferredConfig = Bitmap.Config.ARGB_8888 })
        return requireNotNull(decoded) { "the offscreen png does not decode" }
    }

    private fun renderTo(file: File, scale: Double, range: String, output: File, laidOut: () -> Unit): Map<String, Any?> {
        val (options, render) = options(scale, range)
        return RenderSource.file(file, options, file.name, null).use { source ->
            val renderer = SheetRenderer(null)
            val layout = renderer.layout(source, options, render)
            val plan = renderer.plan(layout, render)
            laidOut()
            FileOutputStream(output).buffered(64 * 1024).use { renderer.render(layout, render, plan, listOf(it), null) }
        }
    }

    /** The largest range from A1 whose image stays within [side] pixels a side at [scale]. zh-CN: 从 A1 起, 在 [scale] 下图片每边不超过 [side] 像素的最大范围. */
    private fun squareRange(file: File, scale: Double, side: Int): String {
        val (options, render) = options(1.0, null)
        return RenderSource.file(file, options, file.name, null).use { source ->
            val geometry = SheetRenderer(null).layout(source, options, render).geometry
            fun reach(sizes: FloatArray): Int {
                var sum = 0.0
                // The last grid line takes one more pixel, so the table stays below [side]. zh-CN: 最后一条网格线还要占 1 像素, 所以表格须小于 [side].
                for ((i, size) in sizes.withIndex()) {
                    if (sum + size * scale > side - 1) return i
                    sum += size * scale
                }
                fail("the large fixture is smaller than $side px at scale $scale")
                return 0
            }
            "A1:${Ranges.columnLetters(reach(geometry.columns))}${reach(geometry.rows)}"
        }
    }

    // Fixtures. zh-CN: 夹具.

    /**
     * The benchmark sheet: a styled header row, seven rows of text, numbers, percentages and dates with borders, colors and
     * alignments, a wrapped note, a merged area over three columns and two rows, a 3-color scale on D, a cell rule on E, a
     * data bar on F, a png picture over G10:H14 and a bar chart over A13:F25, `end` in I26 so that the used range holds both.
     * zh-CN: 基准工作表: 带样式的表头行, 七行带边框, 颜色与对齐的文本, 数字, 百分比与日期, 一段自动换行的备注, 跨三列两行的合并区域, D 列三色色阶, E 列单元格规则,
     * F 列数据条, G10:H14 上的 png 图片与 A13:F25 上的柱形图, I26 为 `end`, 使已用范围包含二者.
     */
    private fun writeBench(file: File) {
        XSSFWorkbook().use { book ->
            val sheet = book.createSheet("Bench")
            val formats = book.creationHelper.createDataFormat()
            fun rgb(color: Int) = XSSFColor(byteArrayOf(Color.red(color).toByte(), Color.green(color).toByte(), Color.blue(color).toByte()), null)
            fun style(block: XSSFCellStyle.() -> Unit): XSSFCellStyle = book.createCellStyle().apply(block)
            val headerFont = book.createFont().apply {
                bold = true
                fontHeightInPoints = 12
                setColor(rgb(0xFFFFFFFF.toInt()))
            }
            val header = style {
                setFont(headerFont)
                setFillForegroundColor(rgb(0xFF305496.toInt()))
                fillPattern = FillPatternType.SOLID_FOREGROUND
                alignment = HorizontalAlignment.CENTER
                verticalAlignment = VerticalAlignment.CENTER
                borderBottom = BorderStyle.MEDIUM
                setBottomBorderColor(rgb(0xFF1F3864.toInt()))
            }
            val italic = book.createFont().apply {
                italic = true
                setColor(rgb(0xFF7030A0.toInt()))
            }
            val underlined = book.createFont().apply {
                setUnderline(FontUnderline.SINGLE)
                strikeout = true
                fontHeightInPoints = 9
            }
            val text = style {
                setFont(italic)
                borderLeft = BorderStyle.THIN
                borderRight = BorderStyle.DASHED
                setRightBorderColor(rgb(0xFFC00000.toInt()))
            }
            val number = style {
                dataFormat = formats.getFormat("#,##0.00")
                alignment = HorizontalAlignment.RIGHT
                borderBottom = BorderStyle.DOUBLE
            }
            val percent = style {
                dataFormat = formats.getFormat("0.0%")
                setFillForegroundColor(rgb(0xFFFFF2CC.toInt()))
                fillPattern = FillPatternType.SOLID_FOREGROUND
            }
            val date = style {
                dataFormat = formats.getFormat("yyyy-mm-dd")
                alignment = HorizontalAlignment.CENTER
                setFont(underlined)
            }
            val wrapped = style {
                wrapText = true
                verticalAlignment = VerticalAlignment.TOP
                indention = 1
            }
            val large = book.createFont().apply {
                bold = true
                fontHeightInPoints = 14
            }
            val merged = style {
                alignment = HorizontalAlignment.CENTER
                verticalAlignment = VerticalAlignment.CENTER
                setFillForegroundColor(rgb(0xFFE2EFDA.toInt()))
                fillPattern = FillPatternType.SOLID_FOREGROUND
                borderTop = BorderStyle.THIN
                borderBottom = BorderStyle.THIN
                borderLeft = BorderStyle.THIN
                borderRight = BorderStyle.THIN
                setFont(large)
            }
            for (column in 0 until 9) sheet.setColumnWidth(column, (if (column == 7) 18 else 11) * 256)
            val titles = listOf("Item", "Qty", "Price", "Scale", "Rule", "Bar", "Date", "Note")
            sheet.createRow(0).apply {
                heightInPoints = 24f
                titles.forEachIndexed { c, title -> createCell(c).apply { setCellValue(title); cellStyle = header } }
            }
            val calendar = Calendar.getInstance().apply { clear(); set(2026, Calendar.JANUARY, 15) }
            for (r in 1..7) {
                val row = sheet.createRow(r)
                row.createCell(0).apply { setCellValue("Item $r"); cellStyle = text }
                row.createCell(1).apply { setCellValue((r * 37 % 11 + 1).toDouble()) }
                row.createCell(2).apply { setCellValue(r * 1234.5 / 7); cellStyle = number }
                row.createCell(3).apply { setCellValue(r * 13.0 % 9); cellStyle = percent }
                row.createCell(4).apply { setCellValue((r * 29 % 100).toDouble()) }
                row.createCell(5).apply { setCellValue((r * r).toDouble()) }
                row.createCell(6).apply { setCellValue(calendar.time); cellStyle = date }
                calendar.add(Calendar.DAY_OF_MONTH, 9)
                if (r == 2) row.createCell(7).apply { setCellValue("A long note that wraps inside its cell"); cellStyle = wrapped }
            }
            sheet.getRow(2).heightInPoints = 32f
            sheet.createRow(9).createCell(0).apply { setCellValue("Merged area"); cellStyle = merged }
            sheet.addMergedRegion(CellRangeAddress(9, 10, 0, 2))
            val rules = sheet.sheetConditionalFormatting
            rules.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("D2:D8")), rules.createConditionalFormattingColorScaleRule())
            val cellRule = rules.createConditionalFormattingRule(ComparisonOperator.GT, "50").apply {
                createPatternFormatting().apply {
                    setFillBackgroundColor(rgb(0xFFFFC7CE.toInt()))
                    fillPattern = FillPatternType.SOLID_FOREGROUND.code
                }
                createFontFormatting().apply {
                    setFontStyle(false, true)
                    setFontColor(rgb(0xFF9C0006.toInt()))
                }
            }
            rules.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("E2:E8")), cellRule)
            val barColor = book.creationHelper.createExtendedColor().apply { argbHex = "FF638EC6" }
            rules.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("F2:F8")), rules.createConditionalFormattingRule(barColor))
            val drawing = sheet.createDrawingPatriarch()
            val picture = book.addPicture(png(), Workbook.PICTURE_TYPE_PNG)
            drawing.createPicture(XSSFClientAnchor(0, 0, 0, 0, 6, 9, 8, 14), picture)
            val chart = drawing.createChart(XSSFClientAnchor(0, 0, 0, 0, 0, 12, 6, 25))
            val items = XDDFDataSourcesFactory.fromStringCellRange(sheet, CellRangeAddress(1, 7, 0, 0))
            val amounts = XDDFDataSourcesFactory.fromNumericCellRange(sheet, CellRangeAddress(1, 7, 1, 1))
            val data = chart.createData(ChartTypes.BAR, chart.createCategoryAxis(AxisPosition.BOTTOM), chart.createValueAxis(AxisPosition.LEFT)) as XDDFBarChartData
            data.barDirection = BarDirection.COL
            data.addSeries(items, amounts).setTitle("Qty", null)
            chart.plot(data)
            sheet.createRow(25).createCell(8).setCellValue("end")
            FileOutputStream(file).use { book.write(it) }
        }
    }

    /** 60 columns by 150 rows of text and numbers, every fifth row filled. zh-CN: 60 列 150 行的文本与数字, 每第五行带填充. */
    private fun writeLarge(file: File) {
        XSSFWorkbook().use { book ->
            val sheet = book.createSheet("Large")
            val band = book.createCellStyle().apply {
                setFillForegroundColor(XSSFColor(byteArrayOf(0xDD.toByte(), 0xEB.toByte(), 0xF7.toByte()), null))
                fillPattern = FillPatternType.SOLID_FOREGROUND
            }
            for (r in 0 until LARGE_ROWS) {
                val row = sheet.createRow(r)
                for (c in 0 until LARGE_COLUMNS) {
                    val cell = row.createCell(c)
                    if (c % 3 == 0) cell.setCellValue("R${r + 1}C${c + 1}") else cell.setCellValue((r * LARGE_COLUMNS + c) * 1.25)
                    if (r % 5 == 4) cell.cellStyle = band
                }
            }
            FileOutputStream(file).use { book.write(it) }
        }
    }

    private fun png(): ByteArray {
        val bitmap = Bitmap.createBitmap(96, 64, Bitmap.Config.ARGB_8888)
        try {
            val canvas = Canvas(bitmap)
            canvas.drawColor(Color.rgb(0x2E, 0x75, 0xB6))
            canvas.drawCircle(48f, 32f, 24f, android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(0xFF, 0xC0, 0x00) })
            return ByteArrayOutputStream().also { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }.toByteArray()
        } finally {
            bitmap.recycle()
        }
    }

    // Helpers. zh-CN: 辅助函数.

    /**
     * The peaks of the Java heap in use and of the native heap allocated above their values at [start], sampled every
     * [PROBE_MS] ms; bitmap pixels live in the native heap from API 26.
     * zh-CN: 自 [start] 起 Java 堆已用量与 native 堆已分配量相对起点的峰值, 每 [PROBE_MS] ms 采样一次; API 26 起位图像素位于 native 堆.
     */
    private class HeapProbe : Thread("render-heap-probe") {

        @Volatile
        private var running = true

        private val runtime = Runtime.getRuntime()

        private val javaBase = runtime.totalMemory() - runtime.freeMemory()

        private val nativeBase = Debug.getNativeHeapAllocatedSize()

        @Volatile
        var javaPeak = 0.0
            private set

        @Volatile
        var nativePeak = 0.0
            private set

        override fun run() {
            while (running) {
                sample()
                SystemClock.sleep(PROBE_MS)
            }
        }

        private fun sample() {
            javaPeak = max(javaPeak, (runtime.totalMemory() - runtime.freeMemory() - javaBase).toDouble())
            nativePeak = max(nativePeak, (Debug.getNativeHeapAllocatedSize() - nativeBase).toDouble())
        }

        fun finish() {
            running = false
            join()
            sample()
        }

    }

    private fun channelDifference(a: Int, b: Int): Int = maxOf(
        abs(Color.alpha(a) - Color.alpha(b)), abs(Color.red(a) - Color.red(b)), abs(Color.green(a) - Color.green(b)), abs(Color.blue(a) - Color.blue(b)),
    )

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

    /** Lets the garbage of the generator go before the baseline. zh-CN: 在取基线之前回收生成器留下的垃圾. */
    private fun settle() {
        repeat(3) {
            Runtime.getRuntime().gc()
            SystemClock.sleep(300)
        }
    }

    private fun directory(): File = File(context.getExternalFilesDir(null), "render-check").apply { mkdirs() }

    private fun save(bitmap: Bitmap, name: String) {
        FileOutputStream(File(directory(), name)).use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }

    private fun write(report: JSONObject) {
        report.put("device", Build.MODEL).put("api", Build.VERSION.SDK_INT)
        File(directory(), report.getString("case") + ".json").writeText(report.toString())
        Log.i(TAG, report.toString())
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-render-$name").apply { delete() }

    private companion object {
        const val TAG = "SheetRendererDeviceTest"
        const val TIMEOUT_MS = 30_000L
        const val POLL_MS = 50L
        const val PROBE_MS = 5L
        const val MARGIN_PX = 40
        const val MIB = 1024.0 * 1024.0
        const val LARGE_SCALE = 2.0
        const val LARGE_SIDE_PX = 4000
        const val LARGE_ROWS = 150
        const val LARGE_COLUMNS = 60
    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.spike

import android.content.Context
import android.os.SystemClock
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xddf.usermodel.chart.AxisCrossBetween
import org.apache.poi.xddf.usermodel.chart.AxisCrosses
import org.apache.poi.xddf.usermodel.chart.AxisPosition
import org.apache.poi.xddf.usermodel.chart.BarDirection
import org.apache.poi.xddf.usermodel.chart.BarGrouping
import org.apache.poi.xddf.usermodel.chart.ChartTypes
import org.apache.poi.xddf.usermodel.chart.Grouping
import org.apache.poi.xddf.usermodel.chart.LegendPosition
import org.apache.poi.xddf.usermodel.chart.MarkerStyle
import org.apache.poi.xddf.usermodel.chart.RadarStyle
import org.apache.poi.xddf.usermodel.chart.ScatterStyle
import org.apache.poi.xddf.usermodel.chart.XDDFArea3DChartData
import org.apache.poi.xddf.usermodel.chart.XDDFAreaChartData
import org.apache.poi.xddf.usermodel.chart.XDDFBar3DChartData
import org.apache.poi.xddf.usermodel.chart.XDDFBarChartData
import org.apache.poi.xddf.usermodel.chart.XDDFBubbleChartData
import org.apache.poi.xddf.usermodel.chart.XDDFChart
import org.apache.poi.xddf.usermodel.chart.XDDFChartData
import org.apache.poi.xddf.usermodel.chart.XDDFDataSourcesFactory
import org.apache.poi.xddf.usermodel.chart.XDDFDoughnutChartData
import org.apache.poi.xddf.usermodel.chart.XDDFLine3DChartData
import org.apache.poi.xddf.usermodel.chart.XDDFLineChartData
import org.apache.poi.xddf.usermodel.chart.XDDFPie3DChartData
import org.apache.poi.xddf.usermodel.chart.XDDFPieChartData
import org.apache.poi.xddf.usermodel.chart.XDDFRadarChartData
import org.apache.poi.xddf.usermodel.chart.XDDFScatterChartData
import org.apache.poi.xddf.usermodel.chart.XDDFSurface3DChartData
import org.apache.poi.xddf.usermodel.chart.XDDFSurfaceChartData
import org.apache.poi.xddf.usermodel.chart.XDDFValueAxis
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFChart
import org.apache.poi.xssf.usermodel.XSSFDrawing
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.xmlbeans.SchemaTypeLoaderException
import org.w3c.dom.Node
import java.io.File
import java.io.FileOutputStream
import java.time.LocalDate
import java.util.zip.ZipFile
import javax.xml.namespace.QName

/**
 * The chart items of roadmap P6.3 (D235, D236, D251): the eight types written with XDDF (11 charts, the CHARTS spec of
 * `.python/office_check.py`, titles are the spec ids), read back from that file and from the P6.4 fixtures (3D variants
 * and the stock chart poi-ooxml-lite has no class for), and a chart added on SXSSF after 100,000 rows (Writer charts).
 * The files go to `getExternalFilesDir("spike-out")` for `office_check.py inspect`.
 * zh-CN: 路线图 P6.3 的图表条目 (D235, D236, D251): 用 XDDF 写 8 种类型 (11 个图表, 即 `.python/office_check.py` 的 CHARTS 规格,
 * 标题为规格 id), 从该文件与 P6.4 夹具读回 (三维变体, 以及 poi-ooxml-lite 没有对应类的股价图), 以及写 10 万行后在 SXSSF 上加图表
 * (Writer 图表). 文件写到 `getExternalFilesDir("spike-out")`, 供 `office_check.py inspect` 核对.
 */
internal class ChartSpike(private val context: Context, private val dir: File) {

    private val out: File = (context.getExternalFilesDir("spike-out") ?: File(dir, "spike-out")).apply { mkdirs() }

    // ---- items ----------------------------------------------------------------------------------------------------

    /** Writes the 11 charts and reads them back in process. zh-CN: 写出 11 个图表并在进程内读回. */
    fun write(): String {
        val file = File(out, "xddf-charts.xlsx")
        val start = SystemClock.elapsedRealtime()
        XSSFWorkbook().use { wb ->
            val sheet = wb.createSheet("Charts")
            fillChartData(sheet)
            val drawing = sheet.createDrawingPatriarch()
            CHARTS.forEachIndexed { index, id -> addChart(drawing, sheet, id, index) }
            FileOutputStream(file).use { wb.write(it) }
        }
        val writeMs = SystemClock.elapsedRealtime() - start
        val readBack = XSSFWorkbook(file).use { wb -> readCharts(wb) }
        val problems = compare(readBack, CHARTS, cachePoints = 6)
        check(problems.isEmpty()) { "problems=$problems read=${readBack.values}" }
        return "charts=${readBack.size} writeMs=$writeMs bytes=${file.length()} read=${readBack.values.joinToString(";")}"
    }

    /** Reads one chart fixture of P6.4 (an entry of [FIXTURES]). zh-CN: 读 P6.4 的一个图表夹具 ([FIXTURES] 的一项). */
    fun read(name: String): String {
        val expected = FIXTURES.getValue(name)
        val start = SystemClock.elapsedRealtime()
        val readBack = context.assets.open("office/$name").use { XSSFWorkbook(it) }.use { wb -> readCharts(wb) }
        val ms = SystemClock.elapsedRealtime() - start
        val problems = compare(readBack, expected, cachePoints = null)
        val text = readBack.entries.joinToString(" ") { (id, desc) -> "$id:" + desc.replace("/series=", "/s").replace("/cache=", "/c") }
        check(problems.isEmpty()) { "$problems || $text" }
        return "charts=${readBack.size} ms=$ms $text"
    }

    /**
     * D251: a Writer chart on the XSSFSheet under an SXSSF sheet. One chart is added before the rows are streamed and one
     * after all 100,000 rows were flushed; both refer to the cells by range, with empty caches.
     * zh-CN: D251: 在 SXSSF sheet 底层的 XSSFSheet 上加 Writer 图表. 一个在写行之前加, 一个在 10 万行全部冲刷之后加; 两者都按范围引用
     * 单元格, 缓存为空.
     */
    fun writer(): String {
        val file = File(out, "writer-chart-100k.xlsx")
        val start = SystemClock.elapsedRealtime()
        val wb = SXSSFWorkbook(100)
        try {
            val sheet = wb.createSheet("Big")
            val backing = wb.xssfWorkbook.getSheet("Big")
            addReferenceChart(backing, "writer-before", 3)
            val header = sheet.createRow(0)
            header.createCell(0).setCellValue("n")
            header.createCell(1).setCellValue("value")
            for (i in 1..WRITER_ROWS) {
                val row = sheet.createRow(i)
                row.createCell(0).setCellValue("item-$i")
                row.createCell(1).setCellValue((i % 97).toDouble())
            }
            addReferenceChart(backing, "writer-after", 20)
            FileOutputStream(file).use { wb.write(it) }
        } finally {
            wb.close()
        }
        val ms = SystemClock.elapsedRealtime() - start
        val parts = ZipFile(file).use { zip ->
            zip.entries().asSequence().filter { it.name.startsWith("xl/charts/chart") }.map { entry ->
                zip.getInputStream(entry).use { it.readBytes().toString(Charsets.UTF_8) }
            }.toList()
        }
        val reference = "Big!" + DOLLAR + "B" + DOLLAR + "2:" + DOLLAR + "B" + DOLLAR + (WRITER_ROWS + 1)
        check(parts.size == 2) { "chart parts=${parts.size}" }
        check(parts.all { reference in it }) { "reference $reference missing" }
        return "rows=$WRITER_ROWS charts=${parts.size} ms=$ms bytes=${file.length()} reference=$reference"
    }

    // ---- writing --------------------------------------------------------------------------------------------------

    private fun fillChartData(sheet: XSSFSheet) {
        val wb = sheet.workbook
        val dateStyle = wb.createCellStyle().apply { dataFormat = wb.createDataFormat().getFormat("yyyy-mm-dd") }
        val header = sheet.createRow(0)
        listOf(0 to "Month", 1 to "North", 2 to "South", 3 to "East", 5 to "X", 6 to "Y", 7 to "Size",
            9 to "Date", 10 to "High", 11 to "Low", 12 to "Close").forEach { (c, s) -> header.createCell(c).setCellValue(s) }
        for (i in 0 until 6) {
            val row = sheet.createRow(i + 1)
            row.createCell(0).setCellValue(MONTHS[i])
            row.createCell(1).setCellValue(NORTH[i])
            row.createCell(2).setCellValue(SOUTH[i])
            row.createCell(3).setCellValue(EAST[i])
            row.createCell(5).setCellValue(XS[i])
            row.createCell(6).setCellValue(YS[i])
            row.createCell(7).setCellValue(SIZES[i])
            row.createCell(9).apply {
                setCellValue(LocalDate.of(2026, 11, i + 2))
                cellStyle = dateStyle
            }
            row.createCell(10).setCellValue(HIGH[i])
            row.createCell(11).setCellValue(LOW[i])
            row.createCell(12).setCellValue(CLOSE[i])
        }
    }

    private fun addChart(drawing: XSSFDrawing, sheet: XSSFSheet, id: String, index: Int) {
        val column = (index % 3) * 9
        val top = (index / 3) * 16
        val chart = drawing.createChart(drawing.createAnchor(0, 0, 0, 0, column, top, column + 8, top + 15))
        chart.setTitleText(id)
        chart.setTitleOverlay(false)
        chart.getOrAddLegend().position = LegendPosition.BOTTOM
        val months = XDDFDataSourcesFactory.fromStringCellRange(sheet, CellRangeAddress(1, 6, 0, 0))
        fun numbers(col: Int) = XDDFDataSourcesFactory.fromNumericCellRange(sheet, CellRangeAddress(1, 6, col, col))
        fun title(col: Int) = sheet.getRow(0).getCell(col).stringCellValue to CellReference(sheet.sheetName, 0, col, true, true)
        fun categoryAxes(): Pair<org.apache.poi.xddf.usermodel.chart.XDDFCategoryAxis, org.apache.poi.xddf.usermodel.chart.XDDFValueAxis> {
            val category = chart.createCategoryAxis(AxisPosition.BOTTOM)
            val value = chart.createValueAxis(AxisPosition.LEFT)
            value.crosses = AxisCrosses.AUTO_ZERO
            return category to value
        }
        fun threeSeries(data: XDDFChartData) = listOf(1, 2, 3).forEach { col ->
            val (name, ref) = title(col)
            data.addSeries(months, numbers(col)).setTitle(name, ref)
        }
        when (id) {
            "column-clustered", "column-stacked", "bar-percent" -> {
                val (category, value) = categoryAxes()
                value.crossBetween = AxisCrossBetween.BETWEEN
                val data = chart.createData(ChartTypes.BAR, category, value) as XDDFBarChartData
                data.barDirection = if (id == "bar-percent") BarDirection.BAR else BarDirection.COL
                data.barGrouping = when (id) {
                    "column-clustered" -> BarGrouping.CLUSTERED
                    "column-stacked" -> BarGrouping.STACKED
                    else -> BarGrouping.PERCENT_STACKED
                }
                if (id != "column-clustered") overlap(chart, 100)
                if (id == "bar-percent") {
                    category.position = AxisPosition.LEFT
                    value.position = AxisPosition.BOTTOM
                }
                data.setVaryColors(false)
                threeSeries(data)
                chart.plot(data)
            }
            "line", "line-smooth" -> {
                val (category, value) = categoryAxes()
                val data = chart.createData(ChartTypes.LINE, category, value) as XDDFLineChartData
                data.grouping = Grouping.STANDARD
                data.setVaryColors(false)
                threeSeries(data)
                seriesOf(data).forEach { series ->
                    (series as XDDFLineChartData.Series).setSmooth(id == "line-smooth")
                    series.setMarkerStyle(MarkerStyle.CIRCLE)
                }
                chart.plot(data)
            }
            "pie", "doughnut" -> {
                val data = chart.createData(if (id == "pie") ChartTypes.PIE else ChartTypes.DOUGHNUT, null, null)
                data.setVaryColors(true)
                if (data is XDDFDoughnutChartData) data.holeSize = 50
                val (name, ref) = title(1)
                data.addSeries(months, numbers(1)).setTitle(name, ref)
                chart.plot(data)
            }
            "area" -> {
                val (category, value) = categoryAxes()
                val data = chart.createData(ChartTypes.AREA, category, value) as XDDFAreaChartData
                data.grouping = Grouping.STANDARD
                data.setVaryColors(false)
                threeSeries(data)
                chart.plot(data)
            }
            "scatter" -> {
                val x = chart.createValueAxis(AxisPosition.BOTTOM)
                val y = chart.createValueAxis(AxisPosition.LEFT)
                y.crosses = AxisCrosses.AUTO_ZERO
                val data = chart.createData(ChartTypes.SCATTER, x, y) as XDDFScatterChartData
                data.style = ScatterStyle.LINE_MARKER
                data.setVaryColors(false)
                val (name, ref) = title(6)
                data.addSeries(numbers(5), numbers(6)).setTitle(name, ref)
                chart.plot(data)
            }
            "radar" -> {
                val (category, value) = categoryAxes()
                val data = chart.createData(ChartTypes.RADAR, category, value) as XDDFRadarChartData
                data.style = RadarStyle.MARKER
                data.setVaryColors(false)
                threeSeries(data)
                chart.plot(data)
            }
            "bubble" -> {
                // ChartTypes has no BUBBLE in POI 5.5.1: the plot is added to the plot area by hand.
                // zh-CN: POI 5.5.1 的 ChartTypes 没有 BUBBLE: 手动把绘图加进绘图区.
                val x = chart.createValueAxis(AxisPosition.BOTTOM)
                val y = chart.createValueAxis(AxisPosition.LEFT)
                y.crosses = AxisCrosses.AUTO_ZERO
                // Its constructor adds the two axis ids itself. zh-CN: 其构造函数自己加上两个坐标轴 id.
                val data = XDDFBubbleChartData(chart, chart.ctChart.plotArea.addNewBubbleChart(), x, y)
                data.setVaryColors(false)
                val series = data.addSeries(numbers(5), numbers(6)) as XDDFBubbleChartData.Series
                series.setBubbleSizes(numbers(7))
                series.setTitle("Bubbles", null)
                chart.plot(data)
            }
            else -> error("unknown chart $id")
        }
    }

    /**
     * `<c:overlap val="100"/>` for stacked bars. `XDDFBarChartData.setOverlap` needs the schema type STOverlapPercent,
     * which poi-ooxml-lite lacks (SchemaTypeLoaderException, also on the JVM, after it already added an empty
     * `<c:overlap/>`), so the element goes in untyped through an XmlCursor, before the first `axId` as the schema orders
     * it. The DOM route does not work on Android: the owner document of the plot is a `DocumentFragXobj` there.
     * zh-CN: 堆叠柱图的 `<c:overlap val="100"/>`. `XDDFBarChartData.setOverlap` 需要 schema 类型 STOverlapPercent, poi-ooxml-lite
     * 没有 (SchemaTypeLoaderException, JVM 上同样如此, 且失败前已加了一个空的 `<c:overlap/>`), 因此经 XmlCursor 以无类型方式加入该元素,
     * 按 schema 顺序放在第一个 `axId` 之前. DOM 的做法在 Android 上不行: 那里绘图的 owner document 是 `DocumentFragXobj`.
     */
    private fun overlap(chart: XDDFChart, percent: Int) {
        val cursor = chart.ctChart.plotArea.getBarChartArray(0).newCursor()
        try {
            check(cursor.toChild(QName(CHART_NS, "axId"))) { "bar plot without axId" }
            cursor.beginElement(QName(CHART_NS, "overlap", "c"))
            cursor.insertAttributeWithValue("val", percent.toString())
        } finally {
            cursor.close()
        }
    }

    private fun addReferenceChart(sheet: XSSFSheet, title: String, column: Int) {
        val drawing = sheet.createDrawingPatriarch()
        val chart = drawing.createChart(drawing.createAnchor(0, 0, 0, 0, column, 1, column + 8, 16))
        chart.setTitleText(title)
        chart.setTitleOverlay(false)
        val category = chart.createCategoryAxis(AxisPosition.BOTTOM)
        val value = chart.createValueAxis(AxisPosition.LEFT)
        value.crosses = AxisCrosses.AUTO_ZERO
        val data = chart.createData(ChartTypes.LINE, category, value) as XDDFLineChartData
        data.setVaryColors(false)
        val last = WRITER_ROWS + 1
        val categories = XDDFDataSourcesFactory.fromArray(arrayOf<String>(), "Big!" + DOLLAR + "A" + DOLLAR + "2:" + DOLLAR + "A" + DOLLAR + last)
        val values = XDDFDataSourcesFactory.fromArray(arrayOf<Double>(), "Big!" + DOLLAR + "B" + DOLLAR + "2:" + DOLLAR + "B" + DOLLAR + last)
        data.addSeries(categories, values).setTitle("value", CellReference("Big", 0, 1, true, true))
        chart.plot(data)
    }

    // ---- reading --------------------------------------------------------------------------------------------------

    /** Title -> `type[/grouping][/3d]/series=n/cache=n`, or `unsupported:<element or error>`. zh-CN: 标题 -> 类型描述. */
    private fun readCharts(wb: XSSFWorkbook): LinkedHashMap<String, String> {
        val result = LinkedHashMap<String, String>()
        for (sheet in wb) {
            val drawing = (sheet as XSSFSheet).drawingPatriarch ?: continue
            for (chart in drawing.charts) {
                val title = runCatching { chart.titleText?.string }.getOrNull() ?: "chart${result.size}"
                // poi-ooxml-lite gaps surface as SchemaTypeLoaderException (a RuntimeException) more often than as a
                // LinkageError. zh-CN: poi-ooxml-lite 的缺口多以 SchemaTypeLoaderException (RuntimeException) 出现, 而不是 LinkageError.
                result[title] = try {
                    describe(chart)
                } catch (e: LinkageError) {
                    "unsupported:${e.javaClass.simpleName}"
                } catch (e: SchemaTypeLoaderException) {
                    "unsupported:${e.javaClass.simpleName}"
                }
            }
        }
        return result
    }

    private fun describe(chart: XSSFChart): String {
        // XDDFChart.getChartSeries skips bubble plots in POI 5.5.1; XDDFBubbleChartData reads one given its two axes.
        // zh-CN: POI 5.5.1 的 XDDFChart.getChartSeries 跳过气泡图; XDDFBubbleChartData 在给出两个坐标轴时可以读取它.
        // Only with a bubble plot: XDDFChart.getAxes also parses series axes (3D charts), whose type poi-ooxml-lite lacks.
        // zh-CN: 只在有气泡图时取: XDDFChart.getAxes 还会解析系列轴 (三维图), poi-ooxml-lite 没有其类型.
        val plotArea = chart.ctChart.plotArea
        val axes by lazy { chart.axes.associateBy { it.id } }
        val bubbles = (0 until plotArea.sizeOfBubbleChartArray()).map { index ->
            val ct = plotArea.getBubbleChartArray(index)
            XDDFBubbleChartData(chart, ct, axes.getValue(ct.getAxIdArray(0).`val`), axes.getValue(ct.getAxIdArray(1).`val`) as XDDFValueAxis)
        }
        val plots = chart.chartSeries + bubbles
        // Plot elements of the plot area that XDDF did not map (poi-ooxml-lite has no class for them, or XDDF has no
        // reader): the unsupported fallback of D235. zh-CN: 绘图区里 XDDF 没有映射的绘图元素 (poi-ooxml-lite 没有其类, 或 XDDF
        // 没有读取器): D235 的不支持降级.
        val elements = children(chart.ctChart.plotArea.domNode).filter { it.endsWith("Chart") }
        val unsupported = elements.filter { it !in MAPPED }
        if (plots.isEmpty()) return "unsupported:${unsupported.ifEmpty { elements }.joinToString("+")}"
        val described = plots.joinToString("+") { describe(it) }
        return if (unsupported.isNotEmpty()) "$described+unsupported:${unsupported.joinToString("+")}" else described
    }

    private fun describe(data: XDDFChartData): String {
        val series = seriesOf(data)
        val cache = series.firstOrNull()?.valuesData?.pointCount
        val (type, detail) = when (data) {
            is XDDFBarChartData -> (if (data.barDirection == BarDirection.BAR) "bar" else "column") to data.barGrouping?.name
            is XDDFBar3DChartData -> (if (data.barDirection == BarDirection.BAR) "bar" else "column") to "${data.barGrouping?.name}/3d"
            is XDDFLineChartData -> "line" to listOfNotNull(data.grouping?.name, smooth(data)).joinToString("/")
            is XDDFLine3DChartData -> "line" to "${data.grouping?.name}/3d"
            is XDDFPieChartData -> "pie" to null
            is XDDFPie3DChartData -> "pie" to "3d"
            is XDDFDoughnutChartData -> "doughnut" to null
            is XDDFAreaChartData -> "area" to data.grouping?.name
            is XDDFArea3DChartData -> "area" to "${data.grouping?.name}/3d"
            is XDDFScatterChartData -> "scatter" to data.style?.name
            is XDDFRadarChartData -> "radar" to data.style?.name
            is XDDFBubbleChartData -> "bubble" to null
            is XDDFSurfaceChartData -> "surface" to null
            is XDDFSurface3DChartData -> "surface" to "3d"
            else -> data.javaClass.simpleName to null
        }
        return listOfNotNull(type, detail).joinToString("/") + "/series=${series.size}/cache=$cache"
    }

    private fun smooth(data: XDDFLineChartData): String? =
        if (seriesOf(data).any { (it as XDDFLineChartData.Series).ctLineSer.smooth?.`val` == true }) "smooth" else null

    private fun seriesOf(data: XDDFChartData): List<XDDFChartData.Series> = (0 until data.seriesCount).map { data.getSeries(it) }

    private fun children(node: Node): List<String> {
        val names = ArrayList<String>()
        var child = node.firstChild
        while (child != null) {
            if (child.nodeType == Node.ELEMENT_NODE) names += child.localName ?: child.nodeName
            child = child.nextSibling
        }
        return names
    }

    private fun compare(found: Map<String, String>, expected: List<String>, cachePoints: Int?): List<String> =
        expected.mapNotNull { id ->
            val got = found[id] ?: return@mapNotNull "$id missing"
            val (prefix, part) = expectedType(id)
            when {
                !got.startsWith(prefix) || part != null && part !in got -> "$id=$got want $prefix${part?.let { " with $it" } ?: ""}"
                id == "line" && "/smooth" in got -> "$id=$got smooth"
                cachePoints != null && !got.endsWith("cache=$cachePoints") -> "$id=$got want cache=$cachePoints"
                else -> null
            }
        }

    /** Prefix the description must start with, and a part it must contain. zh-CN: 描述必须的前缀, 以及必须包含的片段. */
    private fun expectedType(id: String): Pair<String, String?> = when (id) {
        "column-clustered" -> "column/CLUSTERED" to null
        "column-stacked" -> "column/STACKED" to null
        "bar-percent" -> "bar/PERCENT_STACKED" to null
        "line" -> "line/" to null
        "line-smooth" -> "line/" to "/smooth"
        "column-3d" -> "column/" to "/3d"
        "pie-3d" -> "pie/3d" to null
        "line-3d" -> "line/" to "/3d"
        "area-3d" -> "area/" to "/3d"
        "stock-hlc" -> "unsupported" to null
        else -> id to null
    }

    private companion object {
        val CHARTS = listOf("column-clustered", "column-stacked", "bar-percent", "line", "line-smooth", "pie", "doughnut",
            "area", "scatter", "radar", "bubble")
        val CHARTS_3D = listOf("column-3d", "pie-3d", "line-3d", "area-3d", "surface", "stock-hlc")
        val FIXTURES: Map<String, List<String>> = mapOf(
            "lo-charts.xlsx" to CHARTS,
            "excel-charts.xlsx" to CHARTS,
            // LibreOffice has no surface chart, so its 3D set lacks it. zh-CN: LibreOffice 没有曲面图, 其三维集合不含它.
            "lo-charts-3d.xlsx" to CHARTS_3D - "surface",
            "excel-charts-3d.xlsx" to CHARTS_3D,
        )
        val MONTHS = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun")
        val NORTH = doubleArrayOf(12.0, 18.0, 15.0, 22.0, 27.0, 25.0)
        val SOUTH = doubleArrayOf(8.0, 11.0, 14.0, 13.0, 16.0, 21.0)
        val EAST = doubleArrayOf(5.0, 9.0, 7.0, 12.0, 10.0, 14.0)
        val XS = doubleArrayOf(1.5, 2.5, 3.0, 4.5, 5.0, 6.5)
        val YS = doubleArrayOf(3.0, 7.0, 4.0, 9.0, 6.0, 8.0)
        val SIZES = doubleArrayOf(10.0, 25.0, 15.0, 30.0, 20.0, 12.0)
        val HIGH = doubleArrayOf(32.0, 35.0, 34.0, 38.0, 37.0, 40.0)
        val LOW = doubleArrayOf(28.0, 30.0, 31.0, 33.0, 32.0, 35.0)
        val CLOSE = doubleArrayOf(30.0, 34.0, 32.0, 37.0, 34.0, 39.0)
        val DOLLAR = Char(36).toString()
        val MAPPED = setOf("barChart", "bar3DChart", "lineChart", "line3DChart", "pieChart", "pie3DChart", "doughnutChart",
            "areaChart", "area3DChart", "scatterChart", "radarChart", "bubbleChart", "surfaceChart", "surface3DChart")
        const val CHART_NS = "http://schemas.openxmlformats.org/drawingml/2006/chart"
        const val WRITER_ROWS = 100_000
    }

}

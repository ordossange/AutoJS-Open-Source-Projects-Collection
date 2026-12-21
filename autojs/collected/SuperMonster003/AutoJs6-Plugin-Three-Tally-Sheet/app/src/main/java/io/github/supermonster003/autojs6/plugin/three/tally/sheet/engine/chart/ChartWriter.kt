package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xddf.usermodel.XDDFColor
import org.apache.poi.xddf.usermodel.XDDFFillProperties
import org.apache.poi.xddf.usermodel.XDDFLineProperties
import org.apache.poi.xddf.usermodel.XDDFNoFillProperties
import org.apache.poi.xddf.usermodel.XDDFShapeProperties
import org.apache.poi.xddf.usermodel.XDDFSolidFillProperties
import org.apache.poi.xddf.usermodel.chart.AxisCrossBetween
import org.apache.poi.xddf.usermodel.chart.AxisCrosses
import org.apache.poi.xddf.usermodel.chart.AxisPosition
import org.apache.poi.xddf.usermodel.chart.BarDirection
import org.apache.poi.xddf.usermodel.chart.BarGrouping
import org.apache.poi.xddf.usermodel.chart.ChartTypes
import org.apache.poi.xddf.usermodel.chart.DisplayBlanks
import org.apache.poi.xddf.usermodel.chart.Grouping
import org.apache.poi.xddf.usermodel.chart.LegendPosition
import org.apache.poi.xddf.usermodel.chart.MarkerStyle
import org.apache.poi.xddf.usermodel.chart.RadarStyle
import org.apache.poi.xddf.usermodel.chart.ScatterStyle
import org.apache.poi.xddf.usermodel.chart.XDDFAreaChartData
import org.apache.poi.xddf.usermodel.chart.XDDFBarChartData
import org.apache.poi.xddf.usermodel.chart.XDDFBubbleChartData
import org.apache.poi.xddf.usermodel.chart.XDDFCategoryAxis
import org.apache.poi.xddf.usermodel.chart.XDDFChart
import org.apache.poi.xddf.usermodel.chart.XDDFChartAxis
import org.apache.poi.xddf.usermodel.chart.XDDFChartData
import org.apache.poi.xddf.usermodel.chart.XDDFDataSource
import org.apache.poi.xddf.usermodel.chart.XDDFDataSourcesFactory
import org.apache.poi.xddf.usermodel.chart.XDDFDoughnutChartData
import org.apache.poi.xddf.usermodel.chart.XDDFLineChartData
import org.apache.poi.xddf.usermodel.chart.XDDFNumericalDataSource
import org.apache.poi.xddf.usermodel.chart.XDDFRadarChartData
import org.apache.poi.xddf.usermodel.chart.XDDFScatterChartData
import org.apache.poi.xddf.usermodel.chart.XDDFValueAxis
import org.apache.xmlbeans.XmlObject
import org.autojs.plugin.xlsx.api.XlsxContract
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDLbls
import org.openxmlformats.schemas.drawingml.x2006.chart.CTMarker
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPlotArea
import javax.xml.namespace.QName

/**
 * Writes a [ChartModel] into an empty XDDF chart (roadmap D248, D265): one 2-D plot of its first group, the series
 * caches from the points (a Writer chart has none, D251), every series color written out (D289). A series without a
 * color takes the theme palette of the model when it has one ([ChartModel.autoColor]); point colors, a hidden or shown
 * series line and `crossBetween` are written back as read, so an update keeps them (roadmap Q162).
 *
 * `XDDFChart.plot` is not used: it makes an embedded workbook for every chart that has none (a part Excel does not
 * need, and a copy of the data); each series is plotted by `Series.plot` instead. Empty `tx`, `cat` and `xVal` that
 * `addSeries` leaves are removed, as the schema wants a choice in each.
 * zh-CN: 把 [ChartModel] 写入空的 XDDF 图表 (路线图 D248, D265): 其第一组的一个二维绘图, 系列缓存来自数据点 (Writer 图表没有, D251), 每个系列的
 * 颜色都显式写出 (D289). 不用 `XDDFChart.plot`: 它会给每个没有内嵌工作簿的图表新建一个 (Excel 不需要的部件, 也是数据的副本); 改为逐个系列调用
 * `Series.plot`. `addSeries` 留下的空 `tx`, `cat` 与 `xVal` 会被删除, 因为 schema 要求其中各有一个选择项. 没有颜色的系列在模型带主题调色板时取其颜色
 * ([ChartModel.autoColor]); 逐点颜色, 隐藏或显示的系列线条与 `crossBetween` 按读取的结果写回, 更新时得以保留 (路线图 Q162).
 */
internal object ChartWriter {

    /** The width of series lines in points. zh-CN: 系列线条的宽度 (磅). */
    const val LINE_WIDTH = 2.25

    /** Pie slices colored one by one at most; the rest take the color the application picks. zh-CN: 逐个着色的扇区上限; 其余由应用程序取色. */
    const val MAX_POINT_COLORS = 1000

    const val CHART_NS = "http://schemas.openxmlformats.org/drawingml/2006/chart"

    fun write(chart: XDDFChart, model: ChartModel, limits: SheetLimits) {
        val group = model.groups.first()
        val type = group.type
        chart.setPlotOnlyVisibleCells(true)
        chart.displayBlanksAs(DisplayBlanks.GAP)
        val title = model.title
        if (title != null) {
            chart.setTitleText(title)
            chart.setTitleOverlay(false)
            chart.setAutoTitleDeleted(false)
        } else {
            chart.setAutoTitleDeleted(true)
        }
        when (val legend = model.legend) {
            null -> chart.deleteLegend()
            else -> chart.getOrAddLegend().apply {
                position = legendPosition(legend)
                setOverlay(false)
            }
        }
        val data = plot(chart, model, group)
        data.setVaryColors(group.varyColors)
        group.series.forEachIndexed { i, s -> series(data, model, group, s, i, limits) }
        val xml = groupXml(chart.ctChart.plotArea, type)
        if (model.dataLabels) dataLabels(xml)
        if (group.stacking != ChartStacking.NONE && (type == XlsxContract.CHART_TYPE_COLUMN || type == XlsxContract.CHART_TYPE_BAR)) overlap(xml, 100)
    }

    private fun plot(chart: XDDFChart, model: ChartModel, group: ChartGroup): XDDFChartData = when (group.type) {
        XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR -> {
            val (category, value) = categoryAxes(chart, model)
            value.crossBetween = crossBetween(model.y)
            (chart.createData(ChartTypes.BAR, category, value) as XDDFBarChartData).apply {
                barDirection = if (group.type == XlsxContract.CHART_TYPE_BAR) BarDirection.BAR else BarDirection.COL
                barGrouping = when (group.stacking) {
                    ChartStacking.NONE -> BarGrouping.CLUSTERED
                    ChartStacking.STACKED -> BarGrouping.STACKED
                    ChartStacking.PERCENT -> BarGrouping.PERCENT_STACKED
                }
                if (group.type == XlsxContract.CHART_TYPE_BAR) {
                    category.position = AxisPosition.LEFT
                    value.position = AxisPosition.BOTTOM
                }
            }
        }
        XlsxContract.CHART_TYPE_LINE -> {
            val (category, value) = categoryAxes(chart, model)
            value.crossBetween = crossBetween(model.y)
            (chart.createData(ChartTypes.LINE, category, value) as XDDFLineChartData).apply { grouping = grouping(group.stacking) }
        }
        XlsxContract.CHART_TYPE_AREA -> {
            val (category, value) = categoryAxes(chart, model)
            if (model.y?.crossBetween != null) value.crossBetween = crossBetween(model.y)
            (chart.createData(ChartTypes.AREA, category, value) as XDDFAreaChartData).apply { grouping = grouping(group.stacking) }
        }
        XlsxContract.CHART_TYPE_RADAR -> {
            val (category, value) = categoryAxes(chart, model)
            value.crossBetween = crossBetween(model.y)
            (chart.createData(ChartTypes.RADAR, category, value) as XDDFRadarChartData).apply { style = RadarStyle.MARKER }
        }
        XlsxContract.CHART_TYPE_PIE -> chart.createData(ChartTypes.PIE, null, null)
        XlsxContract.CHART_TYPE_DOUGHNUT -> (chart.createData(ChartTypes.DOUGHNUT, null, null) as XDDFDoughnutChartData).apply {
            holeSize = group.holeSize ?: ChartSpec.DEFAULT_HOLE
        }
        XlsxContract.CHART_TYPE_SCATTER -> {
            val (x, y) = valueAxes(chart, model)
            (chart.createData(ChartTypes.SCATTER, x, y) as XDDFScatterChartData).apply { style = ScatterStyle.LINE_MARKER }
        }
        XlsxContract.CHART_TYPE_BUBBLE -> {
            val (x, y) = valueAxes(chart, model)
            // ChartTypes has no BUBBLE in POI 5.5.1; the constructor adds the two axis ids itself (D265).
            // zh-CN: POI 5.5.1 的 ChartTypes 没有 BUBBLE; 构造函数自己加上两个坐标轴 id (D265).
            XDDFBubbleChartData(chart, chart.ctChart.plotArea.addNewBubbleChart(), x, y)
        }
        else -> throw IllegalArgumentException("no chart type ${group.type}")
    }

    private fun crossBetween(axis: ChartAxis?): AxisCrossBetween =
        if (axis?.midCat == true) AxisCrossBetween.MIDPOINT_CATEGORY else AxisCrossBetween.BETWEEN

    private fun grouping(stacking: ChartStacking): Grouping = when (stacking) {
        ChartStacking.NONE -> Grouping.STANDARD
        ChartStacking.STACKED -> Grouping.STACKED
        ChartStacking.PERCENT -> Grouping.PERCENT_STACKED
    }

    private fun categoryAxes(chart: XDDFChart, model: ChartModel): Pair<XDDFCategoryAxis, XDDFValueAxis> {
        val category = chart.createCategoryAxis(AxisPosition.BOTTOM)
        val value = chart.createValueAxis(AxisPosition.LEFT)
        value.crosses = AxisCrosses.AUTO_ZERO
        axis(category, model.x)
        axis(value, model.y)
        return category to value
    }

    private fun valueAxes(chart: XDDFChart, model: ChartModel): Pair<XDDFValueAxis, XDDFValueAxis> {
        val x = chart.createValueAxis(AxisPosition.BOTTOM)
        val y = chart.createValueAxis(AxisPosition.LEFT)
        y.crosses = AxisCrosses.AUTO_ZERO
        axis(x, model.x)
        axis(y, model.y)
        return x to y
    }

    private fun axis(axis: XDDFChartAxis, model: ChartAxis?) {
        model ?: return
        model.title?.let { axis.setTitle(it) }
        if (axis is XDDFValueAxis) {
            model.min?.let { axis.setMinimum(it) }
            model.max?.let { axis.setMaximum(it) }
        }
        if (model.gridlines) axis.getOrAddMajorGridProperties()
        if (!model.visible) axis.setVisible(false)
    }

    private fun series(data: XDDFChartData, model: ChartModel, group: ChartGroup, s: ChartSeries, i: Int, limits: SheetLimits) {
        val type = group.type
        val values = numbers(s.values)
        val xy = type in ChartModel.XY_TYPES
        val series = data.addSeries(if (xy) s.x?.let { numbers(it) } else s.categories?.let { labels(it) }, values)
        s.name?.let { name ->
            if (name.ref != null) series.setTitle(name.text ?: "", CellReference(name.ref)) else series.setTitle(name.text ?: "")
        }
        series.plot()
        if (series is XDDFBubbleChartData.Series) s.size?.let { series.setBubbleSizes(numbers(it)) }
        val color = s.color ?: if (group.varyColors) null else model.autoColor(i)
        when (series) {
            is XDDFLineChartData.Series -> {
                series.setSmooth(s.smooth)
                series.setMarkerStyle(if (group.markers) MarkerStyle.CIRCLE else MarkerStyle.NONE)
                color?.let {
                    series.setLineProperties(if (s.line == false) NO_LINE else line(it))
                    if (group.markers) marker(series.ctLineSer.marker, it)
                } ?: run { if (s.line == false) series.setLineProperties(NO_LINE) }
                prune(series.ctLineSer)
            }
            is XDDFScatterChartData.Series -> {
                series.setSmooth(s.smooth)
                series.setMarkerStyle(if (group.markers) MarkerStyle.CIRCLE else MarkerStyle.NONE)
                val c = color ?: model.autoColor(i)
                // A scatter draws its markers alone unless smoothed or without markers (D289), or the file shows its line (Q162).
                // zh-CN: 散点图只画标记, 除非平滑或没有标记 (D289), 或文件显示其线条 (Q162).
                series.setLineProperties(if (s.line ?: (s.smooth || !group.markers)) line(c) else NO_LINE)
                if (group.markers) marker(series.ctScatterSer.marker, c)
                prune(series.ctScatterSer)
            }
            is XDDFRadarChartData.Series -> {
                if (s.line == false) series.setLineProperties(NO_LINE) else color?.let { series.setLineProperties(line(it)) }
                val marker = series.ctRadarSer.marker ?: series.ctRadarSer.addNewMarker()
                if (group.markers) {
                    color?.let { marker(marker, it) }
                } else {
                    // The symbol enum type comes from the line series API, so the lite schema has it.
                    // zh-CN: 符号枚举类型来自折线系列的 API, 因此 lite schema 中有它.
                    (marker.symbol ?: marker.addNewSymbol()).`val` = org.openxmlformats.schemas.drawingml.x2006.chart.STMarkerStyle.NONE
                }
                prune(series.ctRadarSer)
            }
            else -> {
                val round = type in ChartModel.ROUND_TYPES
                if (round && s.color == null && group.varyColors) {
                    val count = minOf(pointCount(s.values, limits), MAX_POINT_COLORS)
                    for (p in 0 until count) series.getDataPoint(p.toLong()).setFillProperties(fill(s.pointColors[p] ?: model.autoColor(p)))
                    for ((p, c) in s.pointColors) if (p >= count) series.getDataPoint(p.toLong()).setFillProperties(fill(c))
                } else {
                    color?.let { series.setFillProperties(fill(it)) }
                    for ((p, c) in s.pointColors) series.getDataPoint(p.toLong()).setFillProperties(fill(c))
                }
                prune(serXml(series))
            }
        }
        // XDDF writes a one-point cache for a referenced name even without text; a Writer chart keeps the reference only (D251, D290).
        // zh-CN: 即使没有文本, XDDF 也会给引用的系列名写一个单点缓存; Writer 图表只保留引用 (D251, D290).
        if (s.name?.let { it.ref != null && it.text == null } == true) dropNameCache(serXml(series))
    }

    private fun dropNameCache(ser: XmlObject) {
        val cursor = ser.newCursor()
        try {
            if (cursor.toChild(QName(CHART_NS, "tx")) && cursor.toChild(QName(CHART_NS, "strRef")) && cursor.toChild(QName(CHART_NS, "strCache"))) cursor.removeXml()
        } finally {
            cursor.close()
        }
    }

    private fun serXml(series: XDDFChartData.Series): XmlObject = when (series) {
        is XDDFLineChartData.Series -> series.ctLineSer
        is XDDFScatterChartData.Series -> series.ctScatterSer
        is XDDFRadarChartData.Series -> series.ctRadarSer
        is XDDFBarChartData.Series -> series.ctBarSer
        is XDDFAreaChartData.Series -> series.ctAreaSer
        is XDDFBubbleChartData.Series -> series.ctBubbleSer
        is org.apache.poi.xddf.usermodel.chart.XDDFPieChartData.Series -> series.ctPieSer
        is XDDFDoughnutChartData.Series -> series.ctPieSer
        else -> throw IllegalArgumentException("no series ${series.javaClass.simpleName}")
    }

    /** The number of points of [data]: those of its cache, else the cells of its reference. zh-CN: [data] 的数据点个数: 缓存的个数, 否则为引用的单元格数. */
    private fun pointCount(data: ChartData, limits: SheetLimits): Int {
        if (data.points.isNotEmpty()) return data.points.size
        val range = data.ref?.let { ChartRefs.parseOrNull(it, limits) }?.range ?: return 0
        return maxOf(range.rowCount, range.columnCount)
    }

    /** A numeric source: the reference with the finite points, a literal without a reference. zh-CN: 数值源: 引用加有限数据点, 没有引用时为字面值. */
    fun numbers(data: ChartData): XDDFNumericalDataSource<Double?> {
        val points: Array<Double?> = data.numbers().map { it?.takeIf { d -> d.isFinite() } }.toTypedArray()
        val source = XDDFDataSourcesFactory.fromArray(points, data.ref)
        if (points.isNotEmpty()) source.formatCode = data.formatCode ?: ChartRefs.GENERAL
        return source
    }

    /** A category source: numbers when the points are numbers with a format, else text. zh-CN: 分类源: 数据点是带格式的数字时为数字, 否则为文本. */
    fun labels(data: ChartData): XDDFDataSource<*> {
        if (data.formatCode != null && data.points.isNotEmpty() && data.points.all { it == null || it is Double }) return numbers(data)
        val points: Array<String?> = data.points.map {
            when (it) {
                null -> null
                is String -> it
                is Double -> ChartData(null, listOf(it)).labels().single()
                else -> it.toString()
            }
        }.toTypedArray()
        return XDDFDataSourcesFactory.fromArray(points, data.ref)
    }

    private fun rgb(color: Int): XDDFColor = XDDFColor.from(byteArrayOf((color shr 16).toByte(), (color shr 8).toByte(), color.toByte()))

    private val NO_LINE: XDDFLineProperties get() = XDDFLineProperties(XDDFNoFillProperties())

    private fun fill(color: Int): XDDFFillProperties = XDDFSolidFillProperties(rgb(color))

    private fun line(color: Int): XDDFLineProperties = XDDFLineProperties(fill(color)).apply { width = LINE_WIDTH }

    private fun marker(marker: CTMarker?, color: Int) {
        marker ?: return
        val shape = XDDFShapeProperties(if (marker.isSetSpPr) marker.spPr else marker.addNewSpPr())
        shape.fillProperties = fill(color)
        shape.lineProperties = XDDFLineProperties(fill(color))
    }

    /**
     * Removes the `tx`, `cat` and `xVal` children of [ser] that have no content (a series without a name or categories).
     * zh-CN: 删除 [ser] 中没有内容的 `tx`, `cat` 与 `xVal` 子元素 (没有名称或分类的系列).
     */
    fun prune(ser: XmlObject) {
        while (true) {
            val cursor = ser.newCursor()
            try {
                var removed = false
                if (cursor.toFirstChild()) {
                    do {
                        val name = cursor.name
                        if (name.namespaceURI == CHART_NS && name.localPart in PRUNED) {
                            val probe = cursor.getObject().newCursor()
                            val empty = try {
                                !probe.toFirstChild()
                            } finally {
                                probe.close()
                            }
                            if (empty) {
                                cursor.removeXml()
                                removed = true
                                break
                            }
                        }
                    } while (cursor.toNextSibling())
                }
                if (!removed) return
            } finally {
                cursor.close()
            }
        }
    }

    private val PRUNED = setOf("tx", "cat", "xVal")

    /** The plot element of [type], the only one of the plot area. zh-CN: [type] 的绘图元素, 即绘图区中唯一的一个. */
    private fun groupXml(plotArea: CTPlotArea, type: String): XmlObject = when (type) {
        XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR -> plotArea.getBarChartArray(0)
        XlsxContract.CHART_TYPE_LINE -> plotArea.getLineChartArray(0)
        XlsxContract.CHART_TYPE_AREA -> plotArea.getAreaChartArray(0)
        XlsxContract.CHART_TYPE_RADAR -> plotArea.getRadarChartArray(0)
        XlsxContract.CHART_TYPE_PIE -> plotArea.getPieChartArray(0)
        XlsxContract.CHART_TYPE_DOUGHNUT -> plotArea.getDoughnutChartArray(0)
        XlsxContract.CHART_TYPE_SCATTER -> plotArea.getScatterChartArray(0)
        XlsxContract.CHART_TYPE_BUBBLE -> plotArea.getBubbleChartArray(0)
        else -> throw IllegalArgumentException("no chart type $type")
    }

    /** Value labels on every point of the plot. zh-CN: 绘图中每个数据点都显示数值标签. */
    private fun dataLabels(plot: XmlObject) {
        val labels: CTDLbls = when (plot) {
            is org.openxmlformats.schemas.drawingml.x2006.chart.CTBarChart -> plot.addNewDLbls()
            is org.openxmlformats.schemas.drawingml.x2006.chart.CTLineChart -> plot.addNewDLbls()
            is org.openxmlformats.schemas.drawingml.x2006.chart.CTAreaChart -> plot.addNewDLbls()
            is org.openxmlformats.schemas.drawingml.x2006.chart.CTRadarChart -> plot.addNewDLbls()
            is org.openxmlformats.schemas.drawingml.x2006.chart.CTPieChart -> plot.addNewDLbls()
            is org.openxmlformats.schemas.drawingml.x2006.chart.CTDoughnutChart -> plot.addNewDLbls()
            is org.openxmlformats.schemas.drawingml.x2006.chart.CTScatterChart -> plot.addNewDLbls()
            is org.openxmlformats.schemas.drawingml.x2006.chart.CTBubbleChart -> plot.addNewDLbls()
            else -> return
        }
        labels.addNewShowLegendKey().`val` = false
        labels.addNewShowVal().`val` = true
        labels.addNewShowCatName().`val` = false
        labels.addNewShowSerName().`val` = false
        labels.addNewShowPercent().`val` = false
        labels.addNewShowBubbleSize().`val` = false
    }

    /**
     * `<c:overlap val="100"/>` for stacked bars, untyped through a cursor before the first `axId` (the lite schema lacks
     * STOverlapPercent; the DOM route fails on Android, D265).
     * zh-CN: 堆叠柱图的 `<c:overlap val="100"/>`, 经游标以无类型方式插在第一个 `axId` 之前 (lite schema 缺少 STOverlapPercent; DOM 做法在 Android 上不行, D265).
     */
    private fun overlap(plot: XmlObject, percent: Int) {
        val cursor = plot.newCursor()
        try {
            check(cursor.toChild(QName(CHART_NS, "axId"))) { "bar plot without axId" }
            cursor.beginElement(QName(CHART_NS, "overlap", "c"))
            cursor.insertAttributeWithValue("val", percent.toString())
        } finally {
            cursor.close()
        }
    }

    private fun legendPosition(legend: String): LegendPosition = when (legend) {
        XlsxContract.CHART_LEGEND_TOP -> LegendPosition.TOP
        XlsxContract.CHART_LEGEND_BOTTOM -> LegendPosition.BOTTOM
        XlsxContract.CHART_LEGEND_LEFT -> LegendPosition.LEFT
        else -> LegendPosition.RIGHT
    }

}

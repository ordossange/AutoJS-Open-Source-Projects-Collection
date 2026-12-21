package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartAxis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartGroup
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRefs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSeries
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartStacking
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Xml
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.FilterInputStream
import java.io.InputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamConstants
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamReader
import kotlin.math.roundToInt

/**
 * What [OdsChartReader] made of one embedded object (roadmap P7.6): a [model] for a chart of a mapped class, or the
 * reason it is none. [details] name what the model could not carry (3-D, plots after the first, filled radar, references
 * of several ranges or to missing sheets); the import counts such a chart once into `chart details` of `ODS_LOSSY`.
 * zh-CN: [OdsChartReader] 对一个嵌入对象的读取结果 (路线图 P7.6): 可映射类别的图表得到 [model], 否则说明原因. [details] 列出模型承载不了的内容
 * (三维, 第一个之后的绘图, 填充雷达图, 多个范围或指向不存在工作表的引用); 导入时这样的图表在 `ODS_LOSSY` 的 `chart details` 中计一次.
 */
internal class OdsChart(val kind: Kind, val model: ChartModel? = null, val details: List<String> = emptyList()) {

    enum class Kind {
        /** A chart of a mapped class. zh-CN: 可映射类别的图表. */
        CHART,

        /** A chart of a class the model has no type for (stock, surface, gantt), or one without series. zh-CN: 模型没有对应类型的图表 (股价图, 曲面图, 甘特图), 或没有系列的图表. */
        UNSUPPORTED,

        /** Another embedded object (a formula, a drawing, an OLE object). zh-CN: 其他嵌入对象 (公式, 绘图, OLE 对象). */
        NOT_CHART,
    }

}

/**
 * The embedded objects of an open ods package (roadmap P7.6): [read] parses the `content.xml` and `styles.xml` of an
 * object folder with [OdsChartReader]. A part is read only up to [MAX_PART_BYTES].
 * zh-CN: 一个已打开 ods 包中的嵌入对象 (路线图 P7.6): [read] 用 [OdsChartReader] 解析对象目录中的 `content.xml` 与 `styles.xml`. 每个部件最多读取
 * [MAX_PART_BYTES].
 */
class OdsObjects(private val zip: ZipFile) {

    /**
     * The package was written by Microsoft Excel (`meta:generator` starts with `MicrosoftOffice`), which orders area
     * series and bubble domains its own way.
     * zh-CN: 包由 Microsoft Excel 写出 (`meta:generator` 以 `MicrosoftOffice` 开头), 它的面积图系列顺序与气泡图定义域顺序与众不同.
     */
    val excel: Boolean by lazy { generator()?.startsWith("MicrosoftOffice") == true }

    /** The object in package folder [folder]; [sheets] maps an ods sheet name to its workbook sheet. zh-CN: 包内目录 [folder] 中的对象; [sheets] 把 ods 工作表名映射为工作簿中的工作表名. */
    internal fun read(folder: String, sheets: (String) -> String?): OdsChart {
        val content = zip.getEntry("$folder/content.xml") ?: return OdsChart(OdsChart.Kind.NOT_CHART)
        val styles = zip.getEntry("$folder/styles.xml")
        return open(content).use { c -> styles?.let { open(it) }.use { s -> OdsChartReader.read(c, s, excel, sheets) } }
    }

    private fun open(entry: ZipEntry): InputStream = Bounded(zip.getInputStream(entry), MAX_PART_BYTES)

    private fun generator(): String? {
        val entry = zip.getEntry("meta.xml") ?: return null
        return runCatching {
            open(entry).use { input ->
                val reader = Xml.reader(input)
                try {
                    while (reader.hasNext()) {
                        if (reader.next() == XMLStreamConstants.START_ELEMENT && reader.localName == "generator" && reader.namespaceURI == META_NS) {
                            return@use reader.elementText.trim()
                        }
                    }
                    null
                } finally {
                    reader.close()
                }
            }
        }.getOrNull()
    }

    /** Fails past [limit] bytes. zh-CN: 超过 [limit] 字节时失败. */
    private class Bounded(input: InputStream, private val limit: Long) : FilterInputStream(input) {

        private var count = 0L

        override fun read(): Int {
            val one = ByteArray(1)
            return if (read(one, 0, 1) <= 0) -1 else one[0].toInt() and 0xFF
        }

        override fun read(b: ByteArray, off: Int, len: Int): Int {
            val n = super.read(b, off, len)
            if (n > 0) {
                count += n
                if (count > limit) throw XlsxFailure.invalidFile("an embedded object part is above ${limit / (1024 * 1024)} MiB")
            }
            return n
        }

    }

    companion object {

        /** The largest object part read (an object holds its own data table, so a big chart has a big part). zh-CN: 读取的对象部件上限 (对象自带数据表, 大图表的部件也大). */
        const val MAX_PART_BYTES = 16L * 1024 * 1024

        private const val META_NS = "urn:oasis:names:tc:opendocument:xmlns:meta:1.0"

    }

}

/**
 * Reads the chart of an embedded ods object into a [ChartModel] (roadmap P7.6, D241, D248), the counterpart of
 * [io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartReader] for xlsx. References keep only
 * the cells ([ChartData.points] stay empty, the import reads them from the converted sheets), in the A1 form of the
 * workbook sheet [read]'s `sheets` names; references to the object's own `local-table` become literal points.
 *
 * - Classes: `chart:bar` -> column (bar when `chart:vertical`), `chart:line`, `chart:area`, `chart:circle` -> pie,
 *   `chart:ring` -> doughnut, `chart:scatter`, `chart:bubble`, `chart:radar` and `chart:filled-radar` -> radar (the fill
 *   is a detail lost); `chart:stock`, `chart:surface`, `chart:gantt` and other classes are [OdsChart.Kind.UNSUPPORTED].
 * - Stacking (`chart:stacked`, `chart:percentage`), `chart:vertical`, symbols and `chart:interpolation` are looked up
 *   on the series style, then the plot area style, then the chart style (LibreOffice writes them on the plot area,
 *   Excel on all three). Colors come from the series style only: the fill for column, bar, area, pie, doughnut and
 *   bubble, the stroke for line, radar and scatter; data point styles give [ChartSeries.pointColors].
 * - Scatter: the first `chart:domain` is x. Bubble: the values are the sizes and the two domains are y then x (ODF),
 *   x then y in a package Excel wrote. Excel also writes the series of an area plot last to first; they are put back.
 *
 * zh-CN: 把嵌入 ods 对象中的图表读成 [ChartModel] (路线图 P7.6, D241, D248), 与 xlsx 的 ChartReader 相对应. 引用只保留单元格 ([ChartData.points]
 * 为空, 导入时从转换后的工作表读取), 形式为 [read] 的 `sheets` 给出的工作簿工作表名加 A1 地址; 指向对象自带 `local-table` 的引用变为字面数据点.
 *
 * - 类别: `chart:bar` -> column (`chart:vertical` 时为 bar), `chart:line`, `chart:area`, `chart:circle` -> pie, `chart:ring` -> doughnut,
 *   `chart:scatter`, `chart:bubble`, `chart:radar` 与 `chart:filled-radar` -> radar (填充计为丢失的细节); `chart:stock`, `chart:surface`,
 *   `chart:gantt` 与其他类别为 [OdsChart.Kind.UNSUPPORTED].
 * - 堆叠 (`chart:stacked`, `chart:percentage`), `chart:vertical`, 符号与 `chart:interpolation` 依次在系列样式, 绘图区样式, 图表样式中查找
 *   (LibreOffice 写在绘图区上, Excel 三处都写). 颜色只取系列样式: column, bar, area, pie, doughnut 与 bubble 取填充色, line, radar 与 scatter
 *   取线条色; 数据点样式给出 [ChartSeries.pointColors].
 * - scatter: 第一个 `chart:domain` 是 x. bubble: 值是气泡大小, 两个定义域依次为 y 与 x (ODF), Excel 写出的包中为 x 与 y. Excel 还把面积图的
 *   系列倒序写出, 读取时恢复原顺序.
 */
internal object OdsChartReader {

    const val LOCAL_TABLE = "local-table"

    /**
     * Reads the object parts [content] and [styles]; [excel] tells a package Excel wrote, [sheets] maps an ods sheet name
     * to its workbook sheet (null for a sheet that is not there).
     * zh-CN: 读取对象部件 [content] 与 [styles]; [excel] 表示包由 Excel 写出, [sheets] 把 ods 工作表名映射为工作簿中的工作表名 (不存在时为 null).
     */
    fun read(content: InputStream, styles: InputStream?, excel: Boolean, sheets: (String) -> String?): OdsChart {
        val document = parse(content)
        val chart = document.child("office:body")?.child("office:chart")?.child("chart:chart") ?: return OdsChart(OdsChart.Kind.NOT_CHART)
        val styleDocument = styles?.let { runCatching { parse(it) }.getOrNull() }
        return Builder(chart, Styles(listOfNotNull(styleDocument, document)), excel, sheets).build()
    }

    // ---- the tree ----------------------------------------------------------------------------------------------------

    /** An element with canonical prefixes (`chart:series`), its attributes and its children and text in order. zh-CN: 使用规范前缀的元素 (`chart:series`), 其属性, 以及按顺序的子元素与文本. */
    private class Node(val name: String, val attrs: Map<String, String>, val content: List<Any>) {

        val children: List<Node> get() = content.filterIsInstance<Node>()

        fun attr(key: String): String? = attrs[key]

        fun child(name: String): Node? = content.firstOrNull { it is Node && it.name == name } as Node?

        fun all(name: String): List<Node> = content.filter { it is Node && it.name == name }.map { it as Node }

    }

    private fun parse(input: InputStream): Node {
        val reader = Xml.reader(input)
        try {
            while (reader.hasNext()) {
                if (reader.next() == XMLStreamConstants.START_ELEMENT) return element(reader, 0)
            }
            throw XlsxFailure.invalidFile("an embedded object part has no root element")
        } finally {
            reader.close()
        }
    }

    private fun element(reader: XMLStreamReader, depth: Int): Node {
        if (depth > MAX_DEPTH) throw XlsxFailure.invalidFile("an embedded object part nests deeper than $MAX_DEPTH elements")
        val name = qualified(reader.namespaceURI, reader.localName)
        val attrs = HashMap<String, String>(reader.attributeCount * 2 + 1)
        for (i in 0 until reader.attributeCount) attrs[qualified(reader.getAttributeNamespace(i), reader.getAttributeLocalName(i))] = reader.getAttributeValue(i)
        // Whitespace between elements matters only in text (a space between two spans). zh-CN: 元素之间的空白只在文本中有意义 (两个 span 之间的空格).
        val text = name.startsWith("text:")
        val content = ArrayList<Any>()
        while (reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> content += element(reader, depth + 1)
                XMLStreamConstants.CHARACTERS, XMLStreamConstants.CDATA -> if (text || !reader.isWhiteSpace) content += reader.text
                XMLStreamConstants.END_ELEMENT -> return Node(name, attrs, content)
            }
        }
        return Node(name, attrs, content)
    }

    private fun qualified(namespace: String?, local: String): String {
        if (namespace.isNullOrEmpty()) return local
        return (PREFIXES[namespace] ?: "?") + ":" + local
    }

    // ---- styles ------------------------------------------------------------------------------------------------------

    /**
     * The chart styles of the object (`styles.xml` first, then the automatic styles of `content.xml`), each with the
     * chart, graphic and text properties of itself and its parents merged.
     * zh-CN: 对象的图表样式 (先 `styles.xml`, 再 `content.xml` 的自动样式), 每个样式合并自身及其父样式的图表, 图形与文本属性.
     */
    private class Styles(documents: List<Node>) {

        private val nodes = HashMap<String, Node>()

        private val resolved = HashMap<String, Map<String, String>>()

        init {
            for (document in documents) {
                for (holder in listOf("office:styles", "office:automatic-styles")) {
                    document.child(holder)?.all("style:style")?.forEach { style ->
                        val name = style.attr("style:name")
                        if (name != null && style.attr("style:family") == "chart") nodes[name] = style
                    }
                }
            }
        }

        fun of(name: String?): Map<String, String> = if (name == null) emptyMap() else resolve(name, 0)

        private fun resolve(name: String, depth: Int): Map<String, String> {
            resolved[name]?.let { return it }
            val node = nodes[name] ?: return emptyMap()
            val props = HashMap<String, String>()
            node.attr("style:parent-style-name")?.takeIf { depth < MAX_STYLE_DEPTH && it != name }?.let { props.putAll(resolve(it, depth + 1)) }
            for (holder in node.children) {
                if (holder.name == "style:chart-properties" || holder.name == "style:graphic-properties" || holder.name == "style:text-properties") props.putAll(holder.attrs)
            }
            resolved[name] = props
            return props
        }

    }

    // ---- the model ---------------------------------------------------------------------------------------------------

    private class SeriesRead(
        val type: String,
        val secondary: Boolean,
        val series: ChartSeries,
        val markers: Boolean,
        val stacking: ChartStacking,
        val hole: Int?,
        val labels: Boolean,
    )

    private class Builder(val chart: Node, val styles: Styles, val excel: Boolean, val sheets: (String) -> String?) {

        val details = LinkedHashSet<String>()

        val table: List<List<Any?>> by lazy { localTable() }

        fun build(): OdsChart {
            val chartClass = className(chart.attr("chart:class"))
            val chartStyle = styles.of(chart.attr("chart:style-name"))
            val plot = chart.child("chart:plot-area")
            val plotStyle = styles.of(plot?.attr("chart:style-name"))
            if (chartClass == null || chartClass !in CLASSES) return OdsChart(OdsChart.Kind.UNSUPPORTED, details = listOf("chart:${chartClass ?: "unknown"}"))
            val threeD = (plotStyle["chart:three-dimensional"] ?: chartStyle["chart:three-dimensional"]) == "true"
            if (threeD) details += "3-D"
            val axes = plot?.all("chart:axis").orEmpty()
            fun axisNode(dimension: String, secondary: Boolean): Node? =
                axes.firstOrNull { it.attr("chart:dimension") == dimension && (it.attr("chart:name")?.startsWith("secondary") == true) == secondary }
            val xNode = axisNode("x", false)
            val categories = xNode?.child("chart:categories")?.attr("table:cell-range-address")?.let { data(it) }
            val reads = ArrayList<SeriesRead>()
            for (node in plot?.all("chart:series").orEmpty()) {
                series(node, chartClass, plotStyle, chartStyle, categories)?.let { reads += it }
            }
            if (reads.isEmpty()) return OdsChart(OdsChart.Kind.UNSUPPORTED, details = listOf("no series"))
            val groups = groups(reads, type(chartClass, (plotStyle["chart:vertical"] ?: chartStyle["chart:vertical"]) == "true"), threeD)
            if (groups.size > 1) details += "${groups.size - 1} plots after the first"
            val first = groups.first()
            val round = first.type in ChartModel.ROUND_TYPES
            val model = ChartModel(
                type = first.type,
                groups = groups,
                threeD = threeD,
                title = chart.child("chart:title")?.let { text(it) },
                legend = chart.child("chart:legend")?.let { legend(it.attr("chart:legend-position")) },
                dataLabels = reads.any { it.labels },
                x = if (round) null else axis(xNode),
                y = if (round) null else axis(axisNode("y", false)),
                y2 = if (groups.any { it.secondary }) axis(axisNode("y", true)) else null,
            )
            return OdsChart(OdsChart.Kind.CHART, model, details.toList())
        }

        private fun series(node: Node, chartClass: String, plotStyle: Map<String, String>, chartStyle: Map<String, String>, categories: ChartData?): SeriesRead? {
            val style = styles.of(node.attr("chart:style-name"))
            fun prop(key: String): String? = style[key] ?: plotStyle[key] ?: chartStyle[key]
            var cls = className(node.attr("chart:class")) ?: chartClass
            // LibreOffice writes chart:circle on the series of a ring chart. zh-CN: LibreOffice 在圆环图的系列上写 chart:circle.
            if (chartClass == "ring" && cls == "circle") cls = "ring"
            if (cls == "filled-radar") details += "filled radar"
            val type = if (cls in CLASSES) type(cls, prop("chart:vertical") == "true") else null
            if (type == null) {
                details += "series of chart:$cls"
                return null
            }
            val values = data(node.attr("chart:values-cell-range-address"))
            val domains = node.all("chart:domain").map { data(it.attr("table:cell-range-address")) }
            val name = name(node.attr("chart:label-cell-address"))
            val base: ChartSeries? = when (type) {
                XlsxContract.CHART_TYPE_SCATTER -> values?.let { ChartSeries(it, name, x = domains.firstOrNull() ?: categories) }
                XlsxContract.CHART_TYPE_BUBBLE -> {
                    val (x, y) = when {
                        domains.size >= 2 && excel -> domains[0] to domains[1]
                        domains.size >= 2 -> domains[1] to domains[0]
                        else -> categories to domains.firstOrNull()
                    }
                    if (values == null || y == null) null else ChartSeries(y, name, x = x, size = values)
                }
                else -> values?.let { ChartSeries(it, name, categories = categories) }
            }
            if (base == null) {
                details += "series without values"
                return null
            }
            val lineType = type in LINE_TYPES
            val fill = fill(style)
            val stroke = stroke(style)
            val symbols = prop("chart:symbol-type").let { it != null && it != "none" }
            val color = when {
                type in ChartModel.ROUND_TYPES -> null
                lineType -> stroke ?: fill?.takeIf { symbols }
                else -> fill
            }
            val line = when {
                !lineType -> null
                style["draw:stroke"] == "none" -> false
                type == XlsxContract.CHART_TYPE_SCATTER -> true
                else -> null
            }
            val smooth = (type == XlsxContract.CHART_TYPE_LINE || type == XlsxContract.CHART_TYPE_SCATTER) &&
                prop("chart:interpolation").let { it == "cubic-spline" || it == "b-spline" }
            val stacking = when {
                type !in ChartModel.STACKING_TYPES -> ChartStacking.NONE
                prop("chart:percentage") == "true" -> ChartStacking.PERCENT
                prop("chart:stacked") == "true" -> ChartStacking.STACKED
                else -> ChartStacking.NONE
            }
            val hole = if (type != XlsxContract.CHART_TYPE_DOUGHNUT) null else (prop("chart:hole-size") ?: prop("loext:hole-size"))
                ?.removeSuffix("%")?.trim()?.toDoubleOrNull()?.takeIf { it.isFinite() }?.roundToInt()?.coerceIn(10, 90)
            val labels = prop("chart:data-label-number").let { it != null && it != "none" } || prop("chart:data-label-text") == "true"
            val series = base.copy(
                color = color,
                smooth = smooth,
                pointColors = if (type in POINT_TYPES) pointColors(node) else emptyMap(),
                line = line,
            )
            return SeriesRead(type, node.attr("chart:attached-axis")?.startsWith("secondary") == true, series, symbols, stacking, hole, labels)
        }

        /**
         * One group per type and axis in the order of their first series, the group of the chart's own type first.
         * zh-CN: 每种类型与坐标轴一组, 按各自第一个系列的顺序, 图表自身类型的组排在最前.
         */
        private fun groups(reads: List<SeriesRead>, chartType: String?, threeD: Boolean): List<ChartGroup> {
            val keys = reads.map { it.type to it.secondary }.distinct().sortedBy { if (it.first == chartType && !it.second) 0 else 1 }
            val groups = keys.map { (type, secondary) ->
                val members = reads.filter { it.type == type && it.secondary == secondary }
                var list = members.map { it.series }
                if (excel && type == XlsxContract.CHART_TYPE_AREA) list = list.reversed()
                ChartGroup(
                    type = type,
                    series = list,
                    threeD = threeD,
                    stacking = members.first().stacking,
                    varyColors = type in ChartModel.ROUND_TYPES,
                    holeSize = members.first().hole,
                    markers = if (type in LINE_TYPES) members.any { it.markers } else true,
                    secondary = secondary,
                )
            }
            // A chart drawn only against the secondary axis has that axis as its value axis. zh-CN: 只对照次坐标轴绘制的图表以该轴为数值轴.
            return if (groups.size == 1 && groups[0].secondary) listOf(groups[0].copy(secondary = false)) else groups
        }

        private fun pointColors(node: Node): Map<Int, Int> {
            val out = LinkedHashMap<Int, Int>()
            var index = 0L
            for (point in node.all("chart:data-point")) {
                val repeated = point.attr("chart:repeated")?.toLongOrNull()?.coerceAtLeast(1L) ?: 1L
                val color = point.attr("chart:style-name")?.let { fill(styles.of(it)) }
                if (color != null) {
                    var k = 0L
                    while (k < repeated && index + k < ChartWriter.MAX_POINT_COLORS) {
                        out[(index + k).toInt()] = color
                        k++
                    }
                }
                index += repeated
                if (index >= ChartWriter.MAX_POINT_COLORS) break
            }
            return out
        }

        private fun axis(node: Node?): ChartAxis? {
            node ?: return null
            val style = styles.of(node.attr("chart:style-name"))
            return ChartAxis(
                title = node.child("chart:title")?.let { text(it) },
                min = style["chart:minimum"]?.toDoubleOrNull()?.takeIf { it.isFinite() },
                max = style["chart:maximum"]?.toDoubleOrNull()?.takeIf { it.isFinite() },
                gridlines = node.all("chart:grid").any { (it.attr("chart:class") ?: "major") == "major" },
                // Excel writes chart:visible; OdsChartWriter hides an axis by its labels and its line. zh-CN: Excel 写 chart:visible;
                // OdsChartWriter 通过隐藏标签与轴线来隐藏坐标轴.
                visible = style["chart:visible"] != "false" && !(style["chart:display-label"] == "false" && style["draw:stroke"] == "none"),
            )
        }

        /** The data at an ODF range address, null without one. zh-CN: ODF 范围地址处的数据, 没有地址时为 null. */
        private fun data(address: String?): ChartData? {
            val ranges = OdsAddresses.parse(address)
            if (ranges == null) {
                details += "unreadable references"
                return null
            }
            val first = ranges.firstOrNull() ?: return null
            if (ranges.size > 1) details += "references of several ranges"
            val target = first.sheet?.let(sheets)
            if (target != null) return ChartData(ChartRefs.format(target, first.range))
            if (first.sheet == LOCAL_TABLE) return ChartData(null, local(first.range))
            details += "references to missing sheets"
            return null
        }

        private fun name(address: String?): ChartText? {
            val first = OdsAddresses.parse(address)?.firstOrNull() ?: return null
            val cell = CellRange(first.range.firstRow, first.range.firstColumn, first.range.firstRow, first.range.firstColumn)
            val target = first.sheet?.let(sheets)
            if (target != null) return ChartText(ChartRefs.format(target, cell), null)
            if (first.sheet == LOCAL_TABLE) return local(cell).firstOrNull()?.let { ChartText(null, ChartData(null, listOf(it)).labels().single()) }
            return null
        }

        /** The points of [range] in the object's own table. zh-CN: 对象自带数据表中 [range] 的数据点. */
        private fun local(range: CellRange): List<Any?> {
            val out = ArrayList<Any?>()
            for (row in range.firstRow..range.lastRow) {
                for (column in range.firstColumn..range.lastColumn) {
                    if (out.size >= MAX_LOCAL_POINTS) return out
                    out += table.getOrNull(row - 1)?.getOrNull(column - 1)
                }
            }
            return out
        }

        private fun localTable(): List<List<Any?>> {
            val table = chart.all("table:table").firstOrNull() ?: return emptyList()
            val rows = ArrayList<List<Any?>>()
            fun walk(node: Node) {
                for (child in node.children) {
                    if (rows.size >= MAX_LOCAL_ROWS) return
                    when (child.name) {
                        "table:table-row" -> {
                            val times = child.attr("table:number-rows-repeated")?.toIntOrNull()?.coerceAtLeast(1) ?: 1
                            val cells = row(child)
                            repeat(minOf(times, MAX_LOCAL_ROWS - rows.size)) { rows += cells }
                        }
                        "table:table-header-rows", "table:table-rows", "table:table-row-group" -> walk(child)
                    }
                }
            }
            walk(table)
            return rows
        }

        private fun row(node: Node): List<Any?> {
            val cells = ArrayList<Any?>()
            for (cell in node.children) {
                if (cell.name != "table:table-cell" && cell.name != "table:covered-table-cell") continue
                val times = cell.attr("table:number-columns-repeated")?.toIntOrNull()?.coerceAtLeast(1) ?: 1
                val value = value(cell)
                repeat(minOf(times, MAX_LOCAL_COLUMNS - cells.size)) { cells += value }
                if (cells.size >= MAX_LOCAL_COLUMNS) break
            }
            return cells
        }

        private fun value(cell: Node): Any? = when (cell.attr("office:value-type")) {
            "float", "percentage", "currency" -> cell.attr("office:value")?.toDoubleOrNull()?.takeIf { it.isFinite() }
            "boolean" -> cell.attr("office:boolean-value")?.uppercase()
            else -> cell.all("text:p").joinToString("\n") { flatten(it) }.ifEmpty { null }
        }

        private fun fill(style: Map<String, String>): Int? = if (style["draw:fill"] == "none") null else color(style["draw:fill-color"])

        private fun stroke(style: Map<String, String>): Int? = if (style["draw:stroke"] == "none") null else color(style["svg:stroke-color"])

    }

    // ---- values ------------------------------------------------------------------------------------------------------

    /** The local name of a qualified class value (`chart:bar` -> `bar`). zh-CN: 带前缀类别值的本地名 (`chart:bar` -> `bar`). */
    private fun className(value: String?): String? = value?.trim()?.substringAfter(':')?.takeIf { it.isNotEmpty() }

    private fun type(cls: String, vertical: Boolean): String? = when (cls) {
        "bar" -> if (vertical) XlsxContract.CHART_TYPE_BAR else XlsxContract.CHART_TYPE_COLUMN
        "line" -> XlsxContract.CHART_TYPE_LINE
        "area" -> XlsxContract.CHART_TYPE_AREA
        "circle" -> XlsxContract.CHART_TYPE_PIE
        "ring" -> XlsxContract.CHART_TYPE_DOUGHNUT
        "scatter" -> XlsxContract.CHART_TYPE_SCATTER
        "bubble" -> XlsxContract.CHART_TYPE_BUBBLE
        "radar", "filled-radar" -> XlsxContract.CHART_TYPE_RADAR
        else -> null
    }

    private fun legend(position: String?): String = when (position) {
        "start", "top-start", "bottom-start" -> XlsxContract.CHART_LEGEND_LEFT
        "top" -> XlsxContract.CHART_LEGEND_TOP
        "bottom" -> XlsxContract.CHART_LEGEND_BOTTOM
        else -> XlsxContract.CHART_LEGEND_RIGHT
    }

    /** `#rrggbb` as 0xRRGGBB, null for anything else. zh-CN: `#rrggbb` 转为 0xRRGGBB, 其他形式为 null. */
    internal fun color(value: String?): Int? {
        val text = value?.trim() ?: return null
        if (text.length != 7 || text[0] != '#') return null
        return text.substring(1).toIntOrNull(16)
    }

    /** The paragraphs of a title, one per line; null when empty. zh-CN: 标题的段落, 每段一行; 为空时为 null. */
    private fun text(node: Node): String? = node.all("text:p").joinToString("\n") { flatten(it) }.trim().takeIf { it.isNotEmpty() }

    private fun flatten(node: Node): String {
        val out = StringBuilder()
        fun walk(n: Node) {
            for (item in n.content) {
                when {
                    item is String -> out.append(item)
                    item !is Node -> Unit
                    item.name == "text:s" -> repeat((item.attr("text:c")?.toIntOrNull() ?: 1).coerceIn(1, 64)) { out.append(' ') }
                    item.name == "text:tab" -> out.append('\t')
                    item.name == "text:line-break" -> out.append('\n')
                    else -> walk(item)
                }
            }
        }
        walk(node)
        return out.toString()
    }

    private val CLASSES = setOf("bar", "line", "area", "circle", "ring", "scatter", "bubble", "radar", "filled-radar")

    /** Types whose series color is their line. zh-CN: 系列颜色为线条颜色的类型. */
    private val LINE_TYPES = setOf(XlsxContract.CHART_TYPE_LINE, XlsxContract.CHART_TYPE_RADAR, XlsxContract.CHART_TYPE_SCATTER)

    /** Types that keep the colors of single points (Q162). zh-CN: 保留单个数据点颜色的类型 (Q162). */
    private val POINT_TYPES = setOf(
        XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR, XlsxContract.CHART_TYPE_PIE, XlsxContract.CHART_TYPE_DOUGHNUT,
        XlsxContract.CHART_TYPE_BUBBLE,
    )

    private val PREFIXES = mapOf(
        "urn:oasis:names:tc:opendocument:xmlns:office:1.0" to "office",
        "urn:oasis:names:tc:opendocument:xmlns:style:1.0" to "style",
        "urn:oasis:names:tc:opendocument:xmlns:text:1.0" to "text",
        "urn:oasis:names:tc:opendocument:xmlns:table:1.0" to "table",
        "urn:oasis:names:tc:opendocument:xmlns:drawing:1.0" to "draw",
        "urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0" to "fo",
        "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0" to "svg",
        "urn:oasis:names:tc:opendocument:xmlns:chart:1.0" to "chart",
        "urn:oasis:names:tc:opendocument:xmlns:dr3d:1.0" to "dr3d",
        "urn:oasis:names:tc:opendocument:xmlns:datastyle:1.0" to "number",
        "http://www.w3.org/1999/xlink" to "xlink",
        "urn:org:documentfoundation:names:experimental:office:xmlns:loext:1.0" to "loext",
    )

    private const val MAX_DEPTH = 64

    private const val MAX_STYLE_DEPTH = 16

    private const val MAX_LOCAL_ROWS = 100_000

    private const val MAX_LOCAL_COLUMNS = 1_024

    private const val MAX_LOCAL_POINTS = 100_000

}

/**
 * ODF cell range addresses (`Data.A2:Data.A7`, `Data.$B$2:.$B$7`, `'Q 1'.B1`, several ranges separated by spaces), as
 * chart objects hold them (roadmap P7.6).
 * zh-CN: 图表对象中的 ODF 单元格范围地址 (`Data.A2:Data.A7`, `Data.$B$2:.$B$7`, `'Q 1'.B1`, 以空格分隔的多个范围) (路线图 P7.6).
 */
internal object OdsAddresses {

    /** One range: its sheet (null without one) and its cells, 1-based. zh-CN: 一个范围: 其工作表 (没有时为 null) 与单元格, 1 基. */
    class Range(val sheet: String?, val range: CellRange)

    private class End(val sheet: String?, val row: Int, val column: Int)

    private val PLAIN_SHEET = Regex("[A-Za-z_][A-Za-z0-9_]*")

    /**
     * [range] (1-based) on [sheet] as an absolute ODF address with the sheet at both ends (`Data.$B$2:Data.$B$7`), the
     * sheet quoted unless it is a plain name.
     * zh-CN: [range] (1 基) 在 [sheet] 上的绝对 ODF 地址, 两端都带工作表 (`Data.$B$2:Data.$B$7`); 工作表名不是简单名称时加引号.
     */
    fun format(sheet: String, range: CellRange): String {
        val name = if (PLAIN_SHEET.matches(sheet)) sheet else "'" + sheet.replace("'", "''") + "'"
        val first = "$name.$" + Ranges.columnLetters(range.firstColumn) + "$" + range.firstRow
        if (range.firstRow == range.lastRow && range.firstColumn == range.lastColumn) return first
        return "$first:$name.$" + Ranges.columnLetters(range.lastColumn) + "$" + range.lastRow
    }

    /**
     * The ranges of [text], empty for a blank text and null for one that does not read (a whole column, a range over
     * two sheets, an unclosed quote).
     * zh-CN: [text] 中的范围; 空白文本为空列表, 无法读取 (整列, 跨两个工作表的范围, 未闭合的引号) 时为 null.
     */
    fun parse(text: String?): List<Range>? {
        if (text.isNullOrBlank()) return emptyList()
        val out = ArrayList<Range>()
        for (part in split(text.trim(), ' ') ?: return null) {
            if (part.isEmpty()) continue
            out += range(part) ?: return null
        }
        return out
    }

    private fun range(text: String): Range? {
        val ends = split(text, ':') ?: return null
        if (ends.size !in 1..2) return null
        val a = end(ends[0]) ?: return null
        val b = if (ends.size == 2) end(ends[1]) ?: return null else a
        val sheet = a.sheet?.takeIf { it.isNotEmpty() }
        if (!b.sheet.isNullOrEmpty() && b.sheet != sheet) return null
        return Range(sheet, CellRange(minOf(a.row, b.row), minOf(a.column, b.column), maxOf(a.row, b.row), maxOf(a.column, b.column)))
    }

    private fun end(text: String): End? {
        var rest = text.trim().removePrefix("$")
        var sheet: String? = null
        if (rest.startsWith("'")) {
            val name = StringBuilder()
            var i = 1
            while (true) {
                if (i >= rest.length) return null
                val ch = rest[i]
                if (ch == '\'') {
                    if (i + 1 < rest.length && rest[i + 1] == '\'') {
                        name.append('\'')
                        i += 2
                        continue
                    }
                    i++
                    break
                }
                name.append(ch)
                i++
            }
            if (i >= rest.length || rest[i] != '.') return null
            sheet = name.toString()
            rest = rest.substring(i + 1)
        } else {
            val dot = rest.lastIndexOf('.')
            if (dot >= 0) {
                sheet = rest.substring(0, dot).removePrefix("$")
                rest = rest.substring(dot + 1)
            }
        }
        return cell(rest)?.let { (row, column) -> End(sheet, row, column) }
    }

    /** `$B$2` as (row, column), 1-based. zh-CN: `$B$2` 转为 (行, 列), 1 基. */
    private fun cell(text: String): Pair<Int, Int>? {
        var i = 0
        if (i < text.length && text[i] == '$') i++
        val letters = i
        while (i < text.length && (text[i] in 'A'..'Z' || text[i] in 'a'..'z')) i++
        val name = text.substring(letters, i).uppercase()
        if (i < text.length && text[i] == '$') i++
        val digits = i
        while (i < text.length && text[i] in '0'..'9') i++
        if (i != text.length || name.isEmpty() || name.length > 3 || digits == i || i - digits > 7) return null
        val column = runCatching { Ranges.columnIndex(name) }.getOrNull() ?: return null
        val row = text.substring(digits, i).toInt()
        if (row < 1 || row > MAX_ROWS) return null
        return row to column
    }

    private fun split(text: String, separator: Char): List<String>? {
        val parts = ArrayList<String>()
        val current = StringBuilder()
        var quoted = false
        for (ch in text) {
            when {
                ch == '\'' -> {
                    quoted = !quoted
                    current.append(ch)
                }
                !quoted && (ch == separator || (separator == ' ' && ch.isWhitespace())) -> {
                    parts += current.toString()
                    current.setLength(0)
                }
                else -> current.append(ch)
            }
        }
        if (quoted) return null
        parts += current.toString()
        return parts
    }

    private const val MAX_ROWS = 1_048_576

}

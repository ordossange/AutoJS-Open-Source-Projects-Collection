package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartAxis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartGroup
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRefs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSeries
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartStacking
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartWriter
import org.autojs.plugin.xlsx.api.XlsxContract
import java.util.Locale

/**
 * The parts of one chart object of an ods package: its content.xml and styles.xml, and what of the model they do not
 * hold ([details], empty when nothing was left out).
 * zh-CN: ods 包中一个图表对象的部件: content.xml 与 styles.xml, 以及模型中它们未能保存的内容 ([details], 没有遗漏时为空).
 */
internal class OdsChartParts(val content: ByteArray, val styles: ByteArray, val details: List<String>)

/**
 * Writes a [ChartModel] as an ODF chart object (roadmap P7.6), the reverse of [OdsChartReader]:
 * - All 8 chart types: column and bar -> `chart:bar` (bar with `chart:vertical`), line, area, pie -> `chart:circle`,
 *   doughnut -> `chart:ring` (with `chart:hole-size`), scatter, bubble and radar. `other` (and charts the xlsx reader
 *   could not read) is not written; the caller counts it into `charts`.
 * - Series reference the cells of the sheets (`Data.$B$2:Data.$B$7`); when a series holds literal points or a
 *   reference that does not resolve to a sheet of the workbook, every series of the chart reads from the object's own
 *   table (`local-table`) instead, which is written for every chart as the cache of the points.
 * - Stacking, smoothing and 3-D are properties of the plot area in ODF; plots after the first are written as series
 *   of their own class when their types mix (column, line and area) or are the type of the first plot, against the
 *   secondary y axis when theirs is.
 * - Colors: the fill of column, bar, area and bubble series, the line (and marker fill) of line, radar and scatter
 *   series; point colors become data point styles for column, bar, pie, doughnut and bubble.
 * - What ODF cannot hold goes into [OdsChartParts.details]: plots that do not mix with the first, different stacking or
 *   smoothing within a chart, point colors of other types, literal series names of a chart reading the sheets, points
 *   after [MAX_POINTS] of a chart reading its own table, 3-D of scatter, bubble and radar, `c:crossBetween` `midCat`
 *   of column and bar charts, and the parts the xlsx reader already could not read. ODF has no `crossBetween`: the
 *   reading program places the categories by chart type (LibreOffice puts column and bar points between the tick marks,
 *   line, area and radar points on them), so `midCat` is lost on column and bar charts only; POI writes it by default on
 *   area, scatter and bubble charts (where it changes nothing in ODF).
 *
 * zh-CN: 把 [ChartModel] 写为 ODF 图表对象 (路线图 P7.6), 与 [OdsChartReader] 相反:
 * - 全部 8 种图表类型: column 与 bar -> `chart:bar` (bar 带 `chart:vertical`), line, area, pie -> `chart:circle`, doughnut ->
 *   `chart:ring` (带 `chart:hole-size`), scatter, bubble 与 radar. `other` (以及 xlsx 读取器无法读取的图表) 不写出, 由调用方计入 `charts`.
 * - 系列引用工作表的单元格 (`Data.$B$2:Data.$B$7`); 某个系列含字面数据点, 或其引用无法解析到工作簿中的工作表时, 图表的全部系列改为读取对象自带的
 *   数据表 (`local-table`). 每个图表都会写出该表, 作为数据点的缓存.
 * - 堆叠, 平滑与 3-D 在 ODF 中是绘图区的属性; 第一个绘图之后的绘图在类型可以混合 (column, line 与 area) 或与第一个绘图类型相同时, 以各自类的系列
 *   写出, 其坐标轴为次 y 轴时对照次 y 轴.
 * - 颜色: column, bar, area 与 bubble 系列取填充色, line, radar 与 scatter 系列取线条色 (及标记填充色); 数据点颜色在 column, bar, pie,
 *   doughnut 与 bubble 中写为数据点样式.
 * - ODF 无法保存的内容记入 [OdsChartParts.details]: 不能与第一个绘图混合的绘图, 同一图表中不同的堆叠或平滑, 其他类型的数据点颜色, 读取工作表的图表中
 *   的字面系列名, 读取自带数据表的图表中第 [MAX_POINTS] 个之后的数据点, scatter, bubble 与 radar 的 3-D, column 与 bar 图表的
 *   `c:crossBetween` 为 `midCat`, 以及 xlsx 读取器已经无法读取的部分. ODF 没有 `crossBetween`: 读取的程序按图表类型摆放分类 (LibreOffice
 *   把 column 与 bar 的数据点放在刻度之间, line, area 与 radar 的放在刻度上), 所以只有 column 与 bar 图表丢失 `midCat`; POI 默认在 area,
 *   scatter 与 bubble 图表上写 `midCat` (在 ODF 中不起作用).
 */
internal object OdsChartWriter {

    /** The points of one column of the object's own table. zh-CN: 对象自带数据表中每列的数据点数. */
    const val MAX_POINTS = 100_000

    /**
     * The parts of [model] at [width] by [height] (ODF lengths), null for a chart that is not written. [sheet] gives the
     * name in the ods workbook of the sheet of a reference (null: the sheet of the chart), null for a sheet it does not
     * have.
     * zh-CN: [model] 在 [width] x [height] (ODF 长度) 下的部件, 不写出的图表为 null. [sheet] 给出引用所在工作表 (null: 图表所在的工作表)
     * 在 ods 工作簿中的名称, 没有该工作表时为 null.
     */
    fun write(model: ChartModel, width: String, height: String, limits: SheetLimits, sheet: (String?) -> String?): OdsChartParts? {
        if (!model.supported || model.type !in CLASSES || model.groups.isEmpty() || model.series.isEmpty()) return null
        return Writer(model, limits, sheet).write(width, height)
    }

    private class Out(val group: ChartGroup, val series: ChartSeries)

    private class Column(val header: String?, val points: List<Any?>)

    /** The 1-based columns of one series in the object's table. zh-CN: 一个系列在对象数据表中的列 (1 基). */
    private class Ref(val values: Int, val x: Int?, val size: Int?)

    private class Writer(val model: ChartModel, val limits: SheetLimits, val sheetOf: (String?) -> String?) {

        val details = LinkedHashSet<String>()

        private val styles = StringBuilder()

        private val styleNames = HashMap<String, String>()

        /** The name of an automatic chart style with [body], one style per distinct body. zh-CN: 内容为 [body] 的自动图表样式名, 每种内容一个样式. */
        fun style(body: String): String {
            styleNames[body]?.let { return it }
            val name = "ch" + (styleNames.size + 1)
            styleNames[body] = name
            styles.append("<style:style style:name=\"").append(name).append("\" style:family=\"chart\">").append(body).append("</style:style>")
            return name
        }

        fun write(width: String, height: String): OdsChartParts {
            details += model.unsupported
            val type = model.type
            val first = model.groups.first()
            val groups = ArrayList<ChartGroup>()
            for ((i, group) in model.groups.withIndex()) {
                val fits = i == 0 || group.type == type || (type in MIXABLE && group.type in MIXABLE)
                if (!fits) {
                    details += "plot of ${group.type} after the first"
                    continue
                }
                if (i > 0 && group.type in ChartModel.STACKING_TYPES && group.stacking != first.stacking) details += "stacking of later plots"
                groups += group
            }
            val outs = groups.flatMap { g -> g.series.map { Out(g, it) } }
            val xy = type in ChartModel.XY_TYPES
            val round = type in ChartModel.ROUND_TYPES
            val categories = if (xy) null else outs.firstNotNullOfOrNull { it.series.categories }
            if (!xy && outs.any { out -> out.series.categories?.ref?.let { it != categories?.ref } == true }) details += "categories of later series"
            val smooth = outs.filter { it.group.type == XlsxContract.CHART_TYPE_LINE || it.group.type == XlsxContract.CHART_TYPE_SCATTER }.map { it.series.smooth }.distinct()
            if (smooth.size > 1) details += "smoothing of some series"

            // The data: the sheets, unless some series cannot read from them. zh-CN: 数据: 读取工作表, 除非某个系列无法从工作表读取.
            val all = outs.flatMap { listOfNotNull(it.series.values, it.series.categories?.takeUnless { xy }, it.series.x?.takeIf { xy }, it.series.size?.takeIf { type == XlsxContract.CHART_TYPE_BUBBLE }) }
            val internal = all.any { data -> data.ref?.let { address(it) } == null }

            // The object's own table: the categories in column A, then the x, size and value columns of every series.
            // zh-CN: 对象自带的数据表: 分类在 A 列, 之后依次为每个系列的 x, 大小与数值列.
            val columns = ArrayList<Column>()
            columns += Column(null, categories?.labels().orEmpty())
            val refs = outs.map { out ->
                val s = out.series
                val x = if (xy) column(columns, null, numbers(s.x), internal) else null
                val size = if (type == XlsxContract.CHART_TYPE_BUBBLE) column(columns, null, numbers(s.size), internal) else null
                val values = column(columns, s.name?.text, numbers(s.values), internal)
                Ref(values, x, size)
            }

            val body = StringBuilder()
            body.append("<chart:chart")
            attr(body, "svg:width", width)
            attr(body, "svg:height", height)
            attr(body, "chart:class", "chart:" + CLASSES.getValue(type))
            body.append('>')
            model.title?.takeIf { it.isNotBlank() }?.let { title(body, "chart:title", it) }
            model.legend?.let { LEGENDS[it] }?.let { body.append("<chart:legend chart:legend-position=\"").append(it).append("\" style:legend-expansion=\"high\"/>") }

            body.append("<chart:plot-area")
            attr(body, "chart:style-name", style(plotStyle(type, first, groups, outs)))
            if (internal) {
                val rows = columns.maxOf { it.points.size } + 1
                attr(body, "table:cell-range-address", "local-table.\$A\$1:.\$" + Ranges.columnLetters(columns.size) + "\$" + rows)
                attr(body, "chart:data-source-has-labels", "both")
            }
            body.append('>')
            val categoryAddress = when {
                xy -> null
                internal -> columns[0].points.size.takeIf { it > 0 }?.let { local(1, it) }
                else -> categories?.ref?.let { address(it) }
            }
            axis(body, "x", "primary-x", model.x?.takeUnless { round }, categoryAddress, round)
            axis(body, "y", "primary-y", model.y?.takeUnless { round }, null, round)
            if (!round && groups.any { it.secondary }) axis(body, "y", "secondary-y", model.y2, null, false)
            for ((i, out) in outs.withIndex()) series(body, out, refs[i], internal, columns)
            body.append("</chart:plot-area>")
            table(body, columns)
            body.append("</chart:chart>")

            val content = StringBuilder(body.length + styles.length + 2048)
            content.append(XML_DECLARATION).append("<office:document-content").append(NAMESPACES).append(" office:version=\"1.2\">")
            content.append("<office:automatic-styles>").append(styles).append("</office:automatic-styles>")
            content.append("<office:body><office:chart>").append(body).append("</office:chart></office:body></office:document-content>")
            return OdsChartParts(content.toString().toByteArray(Charsets.UTF_8), STYLES.toByteArray(Charsets.UTF_8), details.toList())
        }

        private fun plotStyle(type: String, first: ChartGroup, groups: List<ChartGroup>, outs: List<Out>): String {
            val props = StringBuilder()
            if (type == XlsxContract.CHART_TYPE_BAR) props.append(" chart:vertical=\"true\"")
            when (first.stacking.takeIf { type in ChartModel.STACKING_TYPES }) {
                ChartStacking.STACKED -> props.append(" chart:stacked=\"true\"")
                ChartStacking.PERCENT -> props.append(" chart:percentage=\"true\"")
                else -> Unit
            }
            if (outs.any { it.series.smooth && (it.group.type == XlsxContract.CHART_TYPE_LINE || it.group.type == XlsxContract.CHART_TYPE_SCATTER) }) props.append(" chart:interpolation=\"cubic-spline\"")
            if (model.threeD || groups.any { it.threeD }) {
                if (type in THREE_D_TYPES) props.append(" chart:three-dimensional=\"true\"") else details += "3-D"
            }
            if (type == XlsxContract.CHART_TYPE_DOUGHNUT) first.holeSize?.let { props.append(" chart:hole-size=\"").append(it.coerceIn(10, 90)).append("%\"") }
            return if (props.isEmpty()) "<style:chart-properties/>" else "<style:chart-properties$props/>"
        }

        private fun axis(body: StringBuilder, dimension: String, name: String, axis: ChartAxis?, categories: String?, round: Boolean) {
            val props = StringBuilder()
            val hidden = axis?.visible == false
            props.append(" chart:display-label=\"").append(if (hidden || round) "false" else "true").append('"')
            axis?.min?.takeIf { it.isFinite() }?.let { props.append(" chart:minimum=\"").append(number(it)).append('"') }
            axis?.max?.takeIf { it.isFinite() }?.let { props.append(" chart:maximum=\"").append(number(it)).append('"') }
            if (axis?.midCat == true && model.type in BETWEEN_TYPES) details += "category axis crossing"
            val graphic = if (hidden || round) "<style:graphic-properties draw:stroke=\"none\"/>" else ""
            body.append("<chart:axis")
            attr(body, "chart:dimension", dimension)
            attr(body, "chart:name", name)
            attr(body, "chart:style-name", style("<style:chart-properties$props/>$graphic"))
            body.append('>')
            axis?.title?.takeIf { it.isNotBlank() }?.let { title(body, "chart:title", it) }
            categories?.let { body.append("<chart:categories table:cell-range-address=\"").append(escape(it)).append("\"/>") }
            if (axis?.gridlines == true) body.append("<chart:grid chart:class=\"major\"/>")
            body.append("</chart:axis>")
        }

        private fun series(body: StringBuilder, out: Out, ref: Ref, internal: Boolean, columns: List<Column>) {
            val group = out.group
            val s = out.series
            val type = group.type
            fun at(column: Int?, data: ChartData?): String? =
                if (internal) column?.let { local(it, columns[it - 1].points.size) } else data?.ref?.let { address(it) }
            val values = at(ref.values, s.values)
            val x = at(ref.x, s.x)
            val label = when {
                internal -> if (columns[ref.values - 1].header != null) local(ref.values, 0) else null
                else -> s.name?.ref?.let { address(it) }
            }
            if (!internal && label == null && !s.name?.text.isNullOrEmpty()) details += "literal series names"
            val bubble = type == XlsxContract.CHART_TYPE_BUBBLE
            body.append("<chart:series")
            attr(body, "chart:style-name", style(seriesStyle(group, s)))
            // ODF bubble series: the values are the sizes, the domains y and then x. zh-CN: ODF 气泡系列: 值为气泡大小, 定义域依次为 y 与 x.
            attr(body, "chart:values-cell-range-address", if (bubble) at(ref.size, s.size) else values)
            attr(body, "chart:label-cell-address", label)
            attr(body, "chart:class", "chart:" + SERIES_CLASSES.getValue(type))
            attr(body, "chart:attached-axis", if (group.secondary) "secondary-y" else "primary-y")
            body.append('>')
            if (bubble) domain(body, values)
            if (bubble || type == XlsxContract.CHART_TYPE_SCATTER) domain(body, x)
            if (s.pointColors.isNotEmpty()) {
                if (type in POINT_TYPES) points(body, s.pointColors) else details += "point colors"
            }
            body.append("</chart:series>")
        }

        private fun seriesStyle(group: ChartGroup, s: ChartSeries): String {
            val type = group.type
            val chart = StringBuilder()
            val graphic = StringBuilder()
            if (type in LINE_TYPES) {
                chart.append(" chart:symbol-type=\"").append(if (group.markers) "automatic" else "none").append('"')
                s.color?.let {
                    graphic.append(" svg:stroke-color=\"").append(hex(it)).append('"')
                    graphic.append(" draw:fill-color=\"").append(hex(it)).append('"')
                }
                if (s.line == false) graphic.append(" draw:stroke=\"none\"")
            } else if (type !in ChartModel.ROUND_TYPES) {
                s.color?.let { graphic.append(" draw:fill-color=\"").append(hex(it)).append('"') }
            }
            if (model.dataLabels) chart.append(" chart:data-label-number=\"value\"")
            val out = StringBuilder()
            if (chart.isNotEmpty()) out.append("<style:chart-properties").append(chart).append("/>")
            if (graphic.isNotEmpty()) out.append("<style:graphic-properties").append(graphic).append("/>")
            return if (out.isEmpty()) "<style:chart-properties/>" else out.toString()
        }

        private fun points(body: StringBuilder, colors: Map<Int, Int>) {
            var next = 0
            for ((index, color) in colors.entries.filter { it.key in 0 until ChartWriter.MAX_POINT_COLORS }.sortedBy { it.key }) {
                if (index > next) body.append("<chart:data-point chart:repeated=\"").append(index - next).append("\"/>")
                body.append("<chart:data-point chart:style-name=\"").append(style("<style:graphic-properties draw:fill-color=\"${hex(color)}\"/>")).append("\"/>")
                next = index + 1
            }
        }

        private fun domain(body: StringBuilder, address: String?) {
            if (address != null) body.append("<chart:domain table:cell-range-address=\"").append(escape(address)).append("\"/>")
        }

        /** The ODF address of the xlsx reference [ref], null when it does not resolve to one range of a sheet. zh-CN: xlsx 引用 [ref] 的 ODF 地址, 不能解析为某个工作表的单个范围时为 null. */
        private fun address(ref: String): String? {
            val parsed = ChartRefs.parseOrNull(ref, limits) ?: return null
            val sheet = sheetOf(parsed.sheet) ?: return null
            return OdsAddresses.format(sheet, parsed.range)
        }

        /**
         * Adds a column of [points] to the object's table and returns its 1-based index; the points after [MAX_POINTS]
         * are dropped, a lost detail when the chart reads the table.
         * zh-CN: 向对象的数据表加入 [points] 一列并返回其 1 基下标; 第 [MAX_POINTS] 个之后的数据点被丢弃, 图表读取该表时计为丢失的细节.
         */
        private fun column(columns: MutableList<Column>, header: String?, points: List<Any?>, internal: Boolean): Int {
            if (points.size > MAX_POINTS && internal) details += "points after $MAX_POINTS"
            columns += Column(header, if (points.size > MAX_POINTS) points.subList(0, MAX_POINTS) else points)
            return columns.size
        }

        private fun numbers(data: ChartData?): List<Any?> = data?.numbers().orEmpty()

        private fun table(body: StringBuilder, columns: List<Column>) {
            val rows = columns.maxOf { it.points.size }
            body.append("<table:table table:name=\"local-table\">")
            body.append("<table:table-header-columns><table:table-column/></table:table-header-columns>")
            if (columns.size > 1) body.append("<table:table-columns><table:table-column table:number-columns-repeated=\"").append(columns.size - 1).append("\"/></table:table-columns>")
            body.append("<table:table-header-rows><table:table-row>")
            for (column in columns) cell(body, column.header)
            body.append("</table:table-row></table:table-header-rows><table:table-rows>")
            for (r in 0 until rows) {
                body.append("<table:table-row>")
                for (column in columns) cell(body, column.points.getOrNull(r))
                body.append("</table:table-row>")
            }
            body.append("</table:table-rows></table:table>")
        }

        private fun cell(body: StringBuilder, value: Any?) {
            when (value) {
                null -> body.append("<table:table-cell/>")
                is Double -> if (value.isFinite()) {
                    val text = number(value)
                    body.append("<table:table-cell office:value-type=\"float\" office:value=\"").append(text).append("\"><text:p>").append(text).append("</text:p></table:table-cell>")
                } else {
                    body.append("<table:table-cell/>")
                }
                else -> body.append("<table:table-cell office:value-type=\"string\"><text:p>").append(escape(value.toString())).append("</text:p></table:table-cell>")
            }
        }

    }

    /** The address of [count] points of column [column] of the object's table (0: its header cell). zh-CN: 对象数据表第 [column] 列 [count] 个数据点的地址 (0: 其表头单元格). */
    private fun local(column: Int, count: Int): String {
        val letters = Ranges.columnLetters(column)
        if (count <= 0) return "local-table.$" + letters + "$1"
        return "local-table.$" + letters + "$2:.$" + letters + "$" + (count + 1)
    }

    private fun title(body: StringBuilder, element: String, text: String) {
        body.append('<').append(element).append('>')
        for (line in text.split('\n')) body.append("<text:p>").append(escape(line)).append("</text:p>")
        body.append("</").append(element).append('>')
    }

    private fun attr(body: StringBuilder, name: String, value: String?) {
        if (value != null) body.append(' ').append(name).append("=\"").append(escape(value)).append('"')
    }

    private fun hex(color: Int): String = "#%06x".format(Locale.ROOT, color and 0xFFFFFF)

    private fun number(value: Double): String =
        if (value == Math.rint(value) && kotlin.math.abs(value) < 1e15) value.toLong().toString() else value.toString()

    /** [text] escaped for XML, without the characters XML 1.0 does not allow. zh-CN: 为 XML 转义的 [text], 去掉 XML 1.0 不允许的字符. */
    internal fun escape(text: String): String {
        val out = StringBuilder(text.length + 8)
        var i = 0
        while (i < text.length) {
            val ch = text[i]
            when {
                ch == '&' -> out.append("&amp;")
                ch == '<' -> out.append("&lt;")
                ch == '>' -> out.append("&gt;")
                ch == '"' -> out.append("&quot;")
                ch == '\t' || ch == '\n' || ch == '\r' -> out.append(ch)
                ch < ' ' || ch.code == 0xFFFE || ch.code == 0xFFFF -> Unit
                Character.isHighSurrogate(ch) -> if (i + 1 < text.length && Character.isLowSurrogate(text[i + 1])) {
                    out.append(ch).append(text[i + 1])
                    i++
                }
                Character.isLowSurrogate(ch) -> Unit
                else -> out.append(ch)
            }
            i++
        }
        return out.toString()
    }

    private val CLASSES = mapOf(
        XlsxContract.CHART_TYPE_COLUMN to "bar",
        XlsxContract.CHART_TYPE_BAR to "bar",
        XlsxContract.CHART_TYPE_LINE to "line",
        XlsxContract.CHART_TYPE_AREA to "area",
        XlsxContract.CHART_TYPE_PIE to "circle",
        XlsxContract.CHART_TYPE_DOUGHNUT to "ring",
        XlsxContract.CHART_TYPE_SCATTER to "scatter",
        XlsxContract.CHART_TYPE_BUBBLE to "bubble",
        XlsxContract.CHART_TYPE_RADAR to "radar",
    )

    /** LibreOffice writes chart:circle on the series of a ring chart. zh-CN: LibreOffice 在圆环图的系列上写 chart:circle. */
    private val SERIES_CLASSES = CLASSES + (XlsxContract.CHART_TYPE_DOUGHNUT to "circle")

    /** Types whose plots one chart can combine. zh-CN: 同一图表中可以组合的绘图类型. */
    private val MIXABLE = setOf(XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_LINE, XlsxContract.CHART_TYPE_AREA)

    private val LINE_TYPES = setOf(XlsxContract.CHART_TYPE_LINE, XlsxContract.CHART_TYPE_RADAR, XlsxContract.CHART_TYPE_SCATTER)

    private val POINT_TYPES = setOf(
        XlsxContract.CHART_TYPE_COLUMN,
        XlsxContract.CHART_TYPE_BAR,
        XlsxContract.CHART_TYPE_PIE,
        XlsxContract.CHART_TYPE_DOUGHNUT,
        XlsxContract.CHART_TYPE_BUBBLE,
    )

    /** Types ODF programs draw with the points between the tick marks, whatever `crossBetween` said. zh-CN: ODF 程序不论 `crossBetween` 如何都把数据点画在刻度之间的类型. */
    private val BETWEEN_TYPES = setOf(XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR)

    private val THREE_D_TYPES = setOf(
        XlsxContract.CHART_TYPE_COLUMN,
        XlsxContract.CHART_TYPE_BAR,
        XlsxContract.CHART_TYPE_LINE,
        XlsxContract.CHART_TYPE_AREA,
        XlsxContract.CHART_TYPE_PIE,
        XlsxContract.CHART_TYPE_DOUGHNUT,
    )

    private val LEGENDS = mapOf(
        XlsxContract.CHART_LEGEND_LEFT to "start",
        XlsxContract.CHART_LEGEND_RIGHT to "end",
        XlsxContract.CHART_LEGEND_TOP to "top",
        XlsxContract.CHART_LEGEND_BOTTOM to "bottom",
    )

    private const val XML_DECLARATION = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"

    private const val NAMESPACES = " xmlns:office=\"urn:oasis:names:tc:opendocument:xmlns:office:1.0\"" +
        " xmlns:style=\"urn:oasis:names:tc:opendocument:xmlns:style:1.0\"" +
        " xmlns:text=\"urn:oasis:names:tc:opendocument:xmlns:text:1.0\"" +
        " xmlns:table=\"urn:oasis:names:tc:opendocument:xmlns:table:1.0\"" +
        " xmlns:draw=\"urn:oasis:names:tc:opendocument:xmlns:drawing:1.0\"" +
        " xmlns:fo=\"urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0\"" +
        " xmlns:xlink=\"http://www.w3.org/1999/xlink\"" +
        " xmlns:svg=\"urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0\"" +
        " xmlns:chart=\"urn:oasis:names:tc:opendocument:xmlns:chart:1.0\"" +
        " xmlns:number=\"urn:oasis:names:tc:opendocument:xmlns:datastyle:1.0\""

    private const val STYLES = XML_DECLARATION + "<office:document-styles" +
        " xmlns:office=\"urn:oasis:names:tc:opendocument:xmlns:office:1.0\"" +
        " xmlns:style=\"urn:oasis:names:tc:opendocument:xmlns:style:1.0\"" +
        " office:version=\"1.2\"><office:styles/></office:document-styles>"

}

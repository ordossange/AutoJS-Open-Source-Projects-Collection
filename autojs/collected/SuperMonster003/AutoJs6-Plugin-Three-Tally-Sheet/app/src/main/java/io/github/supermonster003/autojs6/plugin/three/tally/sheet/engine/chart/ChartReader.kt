package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRefs.Kind
import org.apache.xmlbeans.XmlObject
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * Reads a chart part (`c:chartSpace`) into a [ChartModel] (roadmap D248): type, 3-D variants, title, legend, axes,
 * series references and caches. A combination chart keeps its plots as [ChartModel.groups] in document order; plot
 * kinds outside the eight (stock, surface, bar of pie) and charts that fail to parse give an unsupported model of type
 * `other`. The anchor, index and name come from the drawing ([Charts]). [fill] reads the points of empty caches (a
 * Writer chart, D251) from the cells. Colors resolve against the workbook [ChartTheme] when one is given (scheme colors,
 * per-point colors, the theme palette; roadmap Q162); without it a scheme color reads as no color.
 * zh-CN: 把图表部件 (`c:chartSpace`) 读成 [ChartModel] (路线图 D248): 类型, 三维变体, 标题, 图例, 坐标轴, 系列引用与缓存. 组合图按文档顺序
 * 把各绘图保留为 [ChartModel.groups]; 八种以外的绘图 (股价图, 曲面图, 复合饼图) 与解析失败的图表给出 `other` 类型的不支持模型. 锚点, 索引与名称
 * 来自绘图层 ([Charts]). [fill] 从单元格读取空缓存 (Writer 图表, D251) 的数据点. 给出工作簿的 [ChartTheme] 时按它解析颜色 (配色, 逐点颜色,
 * 主题调色板; 路线图 Q162); 没有主题时配色读作没有颜色.
 */
internal object ChartReader {

    fun read(chartSpace: XmlObject, theme: ChartTheme? = null, fill: ((ChartData, Kind) -> ChartData)? = null): ChartModel = try {
        parse(XNode.of(chartSpace), theme, fill)
    } catch (e: Exception) {
        unsupported("unreadable (${e.javaClass.simpleName})")
    } catch (e: LinkageError) {
        // A schema type the lite jar lacks (SchemaTypeLoaderException is an error there, D265).
        // zh-CN: lite jar 缺少的 schema 类型 (那里的 SchemaTypeLoaderException 是 Error, D265).
        unsupported("unreadable (${e.javaClass.simpleName})")
    }

    fun unsupported(vararg what: String): ChartModel =
        ChartModel(XlsxContract.CHART_TYPE_OTHER, emptyList(), supported = false, unsupported = what.toList())

    private class Axis(val node: XNode) {
        val id: String? = node.value("axId")
        val kind: String = node.name
        val position: String? = node.value("axPos")
        val horizontal: Boolean get() = position == "b" || position == "t"

        fun model(): ChartAxis {
            val scaling = node.child("scaling")
            return ChartAxis(
                title = node.child("title")?.let { title(it) },
                min = scaling?.value("min")?.toDoubleOrNull(),
                max = scaling?.value("max")?.toDoubleOrNull(),
                gridlines = node.child("majorGridlines") != null,
                visible = !flag(node.child("delete"), false),
                crossBetween = node.value("crossBetween")?.takeIf { it == ChartAxis.BETWEEN || it == ChartAxis.MID_CAT },
            )
        }
    }

    private fun parse(space: XNode, theme: ChartTheme?, fill: ((ChartData, Kind) -> ChartData)?): ChartModel {
        val map = ChartTheme.map(space)
        val paint = { node: XNode -> ChartTheme.fill(node, theme, map) }
        val chart = space.child("chart") ?: return unsupported("no chart element")
        val plotArea = chart.child("plotArea") ?: return unsupported("no plot area")
        val axes = plotArea.children.filter { it.name in AXES }.map { Axis(it) }.associateBy { it.id }
        val groups = ArrayList<Pair<ChartGroup, List<String>>>()
        val unsupported = ArrayList<String>()
        var labels = false
        for (plot in plotArea.children) {
            if (!plot.name.endsWith("Chart")) continue
            val type = TYPES[plot.name]
            if (type == null) {
                unsupported += plot.name
                continue
            }
            val kind = when (plot.name) {
                "barChart", "bar3DChart" -> if (plot.value("barDir") == "bar") XlsxContract.CHART_TYPE_BAR else XlsxContract.CHART_TYPE_COLUMN
                else -> type
            }
            val xy = kind in ChartModel.XY_TYPES
            val threeD = plot.name.contains("3D") || (plot.name == "bubbleChart" && flag(plot.child("bubble3D"), false))
            val series = plot.all("ser").map { series(it, kind, xy, threeD, fill, paint) }
            if (plot.child("dLbls")?.let { flag(it.child("showVal"), false) } == true) labels = true
            if (plot.all("ser").any { s -> s.child("dLbls")?.let { flag(it.child("showVal"), false) } == true }) labels = true
            val markers = when (kind) {
                XlsxContract.CHART_TYPE_LINE -> flag(plot.child("marker"), true) && plot.all("ser").none { noMarker(it) }
                XlsxContract.CHART_TYPE_SCATTER -> plot.value("scatterStyle").let { it != "line" && it != "smooth" } && plot.all("ser").none { noMarker(it) }
                XlsxContract.CHART_TYPE_RADAR -> plot.value("radarStyle").let { it == null || it == "marker" } && plot.all("ser").none { noMarker(it) }
                else -> true
            }
            val group = ChartGroup(
                type = kind,
                series = series,
                threeD = threeD,
                stacking = when (plot.value("grouping")) {
                    "stacked" -> ChartStacking.STACKED
                    "percentStacked" -> ChartStacking.PERCENT
                    else -> ChartStacking.NONE
                },
                varyColors = flag(plot.child("varyColors"), false),
                holeSize = if (kind == XlsxContract.CHART_TYPE_DOUGHNUT) plot.value("holeSize")?.removeSuffix("%")?.toDoubleOrNull()?.toInt() ?: ChartSpec.DEFAULT_HOLE else null,
                markers = markers,
            )
            groups += group to plot.all("axId").mapNotNull { it.attr("val") }
        }
        if (groups.isEmpty() && unsupported.isEmpty()) return unsupported("no plot")
        // Axes: the x / y of the first plot; a plot on another value axis is secondary, its y is y2.
        // zh-CN: 坐标轴: 第一个绘图的 x / y; 位于另一条数值轴上的绘图为次坐标, 其 y 为 y2.
        fun pick(group: ChartGroup, ids: List<String>): Pair<Axis?, Axis?> {
            val own = ids.mapNotNull { axes[it] }
            if (group.type in ChartModel.ROUND_TYPES) return null to null
            return if (group.type in ChartModel.XY_TYPES) {
                (own.firstOrNull { it.horizontal } ?: own.firstOrNull()) to (own.firstOrNull { !it.horizontal } ?: own.getOrNull(1))
            } else {
                own.firstOrNull { it.kind != "valAx" } to own.firstOrNull { it.kind == "valAx" }
            }
        }
        val first = groups.firstOrNull()
        val (x, y) = first?.let { pick(it.first, it.second) } ?: (null to null)
        var y2: Axis? = null
        val plotted = groups.map { (group, ids) ->
            val (_, own) = pick(group, ids)
            val secondary = y != null && own != null && own.id != y.id
            if (secondary && y2 == null) y2 = own
            if (secondary) group.copy(secondary = true) else group
        }
        val title = chart.child("title")?.let { title(it) }
        val legend = chart.child("legend")?.let { legend ->
            when (legend.value("legendPos")) {
                "t" -> XlsxContract.CHART_LEGEND_TOP
                "b" -> XlsxContract.CHART_LEGEND_BOTTOM
                "l" -> XlsxContract.CHART_LEGEND_LEFT
                else -> XlsxContract.CHART_LEGEND_RIGHT
            }
        }
        val supported = unsupported.isEmpty()
        return ChartModel(
            type = if (supported) plotted.first().type else XlsxContract.CHART_TYPE_OTHER,
            groups = plotted,
            threeD = plotted.any { it.threeD } || unsupported.any { it.contains("3D") },
            title = title,
            legend = legend,
            dataLabels = labels,
            x = x?.model(),
            y = y?.model(),
            y2 = y2?.model(),
            supported = supported,
            unsupported = unsupported,
            palette = theme?.accents.orEmpty(),
        )
    }

    private fun noMarker(ser: XNode): Boolean = ser.child("marker")?.value("symbol") == "none"

    private fun series(
        ser: XNode,
        type: String,
        xy: Boolean,
        threeD: Boolean,
        fill: ((ChartData, Kind) -> ChartData)?,
        paint: (XNode) -> Int?,
    ): ChartSeries {
        fun read(name: String, kind: Kind): ChartData? = ser.child(name)?.let { data(it, kind) }?.let { d ->
            if (fill != null && d.points.isEmpty() && d.ref != null) fill(d, kind) else d
        }
        val lines = type in LINE_TYPES
        val shape = ser.child("spPr")
        val outline = shape?.child("ln")
        val color = when {
            !lines -> shape?.let(paint)
            // A 3-D line is a ribbon filled with the series color; its a:ln is the outline, black in LibreOffice files (Q162).
            // zh-CN: 三维折线是用系列颜色填充的色带; 其 a:ln 是轮廓线, LibreOffice 文件中为黑色 (Q162).
            threeD -> shape?.let(paint) ?: outline?.let(paint) ?: ser.child("marker")?.child("spPr")?.let(paint)
            else -> outline?.let(paint) ?: ser.child("marker")?.child("spPr")?.let(paint) ?: shape?.let(paint)
        }
        // a:ln/a:noFill hides the line of a 2-D line, radar or scatter series (markers only); a line with a fill shows it,
        // as in a LibreOffice scatter with lineMarker. A 3-D ribbon has no such line.
        // zh-CN: a:ln/a:noFill 隐藏二维 line, radar 或 scatter 系列的线条 (只有标记); 带填充的线条则显示, 例如 LibreOffice 的 lineMarker
        // 散点图. 三维色带没有这种线条.
        val line = if (lines && !threeD) outline?.let { ChartTheme.filled(it) } else null
        val pointColors = if (type in POINT_TYPES) pointColors(ser, paint) else emptyMap()
        val values = read(if (xy) "yVal" else "val", Kind.NUMBERS) ?: ChartData(null)
        val axis = read(if (xy) "xVal" else "cat", if (xy) Kind.NUMBERS else Kind.LABELS)
        return ChartSeries(
            values = values,
            name = ser.child("tx")?.let { text(it) },
            categories = if (xy) null else axis,
            x = if (xy) axis else null,
            size = if (type == XlsxContract.CHART_TYPE_BUBBLE) read("bubbleSize", Kind.NUMBERS) else null,
            color = color,
            smooth = flag(ser.child("smooth"), false),
            pointColors = pointColors,
            line = line,
        )
    }

    /**
     * The fill colors of the `c:dPt` of [ser] by point index; points without a solid fill are left out.
     * zh-CN: [ser] 中各 `c:dPt` 的填充颜色, 以点下标为键; 没有纯色填充的点不列入.
     */
    private fun pointColors(ser: XNode, paint: (XNode) -> Int?): Map<Int, Int> {
        val points = ser.all("dPt")
        if (points.isEmpty()) return emptyMap()
        val out = LinkedHashMap<Int, Int>()
        for (point in points) {
            val idx = point.value("idx")?.toIntOrNull()?.takeIf { it in 0 until MAX_POINTS } ?: continue
            point.child("spPr")?.let(paint)?.let { out[idx] = it }
        }
        return out
    }

    /** A series name (`tx`): a reference with its cached text, or literal text. zh-CN: 系列名 (`tx`): 带缓存文本的引用, 或字面文本. */
    private fun text(tx: XNode): ChartText? {
        tx.child("strRef")?.let { ref ->
            val cache = ref.child("strCache")?.all("pt")?.firstOrNull()?.child("v")?.text
            return ChartText(ref.child("f")?.text?.trim()?.takeIf { it.isNotEmpty() }, cache)
        }
        tx.child("v")?.let { return ChartText(null, it.text) }
        return null
    }

    /** The text of a title (`c:title`): rich text runs, or the cache of a reference. zh-CN: 标题 (`c:title`) 的文本: 富文本段, 或引用的缓存. */
    private fun title(title: XNode): String? {
        val tx = title.child("tx") ?: return null
        tx.child("rich")?.let { rich ->
            return rich.all("p").joinToString("\n") { p ->
                p.children.filter { it.name == "r" || it.name == "fld" }.joinToString("") { it.child("t")?.text ?: "" }
            }.takeIf { it.isNotEmpty() }
        }
        tx.child("strRef")?.let { ref -> return ref.child("strCache")?.all("pt")?.joinToString("") { it.child("v")?.text ?: "" }?.takeIf { it.isNotEmpty() } }
        return null
    }

    /**
     * One data dimension (`cat`, `val`, `xVal`, `yVal`, `bubbleSize`): its reference and cached points, placed by `idx`.
     * zh-CN: 一个数据维 (`cat`, `val`, `xVal`, `yVal`, `bubbleSize`): 其引用与缓存的数据点, 按 `idx` 放置.
     */
    private fun data(node: XNode, kind: Kind): ChartData? {
        val source = node.children.firstOrNull() ?: return null
        val ref = source.child("f")?.text?.trim()?.takeIf { it.isNotEmpty() }
        return when (source.name) {
            "numRef" -> cache(ref, source.child("numCache"), true, kind)
            "strRef" -> cache(ref, source.child("strCache"), false, kind)
            // The cache of a multi-level reference lists its levels innermost first; the innermost is kept.
            // zh-CN: 多级引用的缓存从最内层列出各级; 只保留最内层.
            "multiLvlStrRef" -> source.child("multiLvlStrCache").let { c -> ChartData(ref, points(c?.child("lvl"), c?.value("ptCount"), false), null) }
            "numLit" -> cache(null, source, true, kind)
            "strLit" -> cache(null, source, false, kind)
            else -> null
        }
    }

    private fun cache(ref: String?, cache: XNode?, numeric: Boolean, kind: Kind): ChartData {
        val points = points(cache, cache?.value("ptCount"), numeric)
        val format = if (numeric) cache?.child("formatCode")?.text ?: ChartRefs.GENERAL else null
        return if (kind == Kind.NUMBERS && !numeric) {
            ChartData(ref, points.map { (it as? String)?.toDoubleOrNull() }, ChartRefs.GENERAL)
        } else {
            ChartData(ref, points, format)
        }
    }

    private fun points(cache: XNode?, count: String?, numeric: Boolean): List<Any?> {
        cache ?: return emptyList()
        val pts = cache.all("pt")
        val indexed = pts.mapNotNull { pt ->
            val idx = pt.attr("idx")?.toIntOrNull() ?: return@mapNotNull null
            val v = pt.child("v")?.text ?: return@mapNotNull null
            idx to (if (numeric) v.trim().toDoubleOrNull()?.takeIf { it.isFinite() } else v)
        }
        val declared = count?.toIntOrNull()?.coerceIn(0, MAX_POINTS) ?: 0
        val size = maxOf(declared, (indexed.maxOfOrNull { it.first } ?: -1) + 1)
        if (size == 0) return emptyList()
        val out = arrayOfNulls<Any>(size)
        indexed.forEach { (i, v) -> if (i in 0 until size) out[i] = v }
        return out.toList()
    }

    /** A CT_Boolean: absent is [absent]; present without `val` is true. zh-CN: CT_Boolean: 缺失为 [absent]; 有元素无 `val` 为 true. */
    private fun flag(node: XNode?, absent: Boolean): Boolean {
        node ?: return absent
        val v = node.attr("val") ?: return true
        return v == "1" || v.equals("true", ignoreCase = true)
    }

    /** The cap on the declared point count of a cache (rows of a sheet). zh-CN: 缓存声明的数据点个数上限 (工作表的行数). */
    private const val MAX_POINTS = 1_048_576

    private val AXES = setOf("catAx", "valAx", "dateAx", "serAx")

    private val LINE_TYPES = setOf(XlsxContract.CHART_TYPE_LINE, XlsxContract.CHART_TYPE_RADAR, XlsxContract.CHART_TYPE_SCATTER)

    /**
     * Plots whose points are shapes with a fill of their own, which [ChartSeries.pointColors] holds; the points of line,
     * radar and scatter series are markers and keep the series color.
     * zh-CN: 数据点是自带填充的形状的绘图, 其颜色存入 [ChartSeries.pointColors]; line, radar 与 scatter 系列的数据点是标记, 沿用系列颜色.
     */
    private val POINT_TYPES = setOf(
        XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR, XlsxContract.CHART_TYPE_PIE,
        XlsxContract.CHART_TYPE_DOUGHNUT, XlsxContract.CHART_TYPE_BUBBLE,
    )

    private val TYPES = mapOf(
        "barChart" to XlsxContract.CHART_TYPE_COLUMN,
        "bar3DChart" to XlsxContract.CHART_TYPE_COLUMN,
        "lineChart" to XlsxContract.CHART_TYPE_LINE,
        "line3DChart" to XlsxContract.CHART_TYPE_LINE,
        "pieChart" to XlsxContract.CHART_TYPE_PIE,
        "pie3DChart" to XlsxContract.CHART_TYPE_PIE,
        "doughnutChart" to XlsxContract.CHART_TYPE_DOUGHNUT,
        "areaChart" to XlsxContract.CHART_TYPE_AREA,
        "area3DChart" to XlsxContract.CHART_TYPE_AREA,
        "scatterChart" to XlsxContract.CHART_TYPE_SCATTER,
        "radarChart" to XlsxContract.CHART_TYPE_RADAR,
        "bubbleChart" to XlsxContract.CHART_TYPE_BUBBLE,
    )

}

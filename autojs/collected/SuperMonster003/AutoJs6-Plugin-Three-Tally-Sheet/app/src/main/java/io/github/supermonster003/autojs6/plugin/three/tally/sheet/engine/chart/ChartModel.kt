package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxWarningCodes

/**
 * One chart of a sheet as every chart path sees it (roadmap D248): a spec resolves to it ([ChartSpec]), it is written
 * with XDDF ([ChartWriter]), read back from a workbook ([ChartReader]), drawn by the renderer (P8.5, D249) and converted
 * to and from ods (P7). A chart of a mapped type has one [ChartGroup] per plot of its plot area (a combination chart has
 * several, drawn one over another in order); [type] and [threeD] are those of the first group. A chart the model cannot
 * carry (stock, surface, chartex, unknown plots, a part that does not parse) has [supported] false and [type]
 * [XlsxContract.CHART_TYPE_OTHER]: it is kept as it is, drawn as a placeholder and reported with
 * `CHART_UNSUPPORTED_TYPE` ([unsupported] names what was not understood); its [groups] hold what could be read.
 * zh-CN: 一个工作表图表在各图表路径中的统一模型 (路线图 D248): 规格解析为它 ([ChartSpec]), 用 XDDF 写出 ([ChartWriter]), 从工作簿读回
 * ([ChartReader]), 由渲染器绘制 (P8.5, D249), 与 ods 互转 (P7). 可映射类型的图表在绘图区中的每个绘图对应一个 [ChartGroup] (组合图有多个,
 * 按顺序叠画); [type] 与 [threeD] 取第一组的值. 模型承载不了的图表 (股价图, 曲面图, chartex, 未知绘图, 部件解析失败) 的 [supported] 为
 * false, [type] 为 [XlsxContract.CHART_TYPE_OTHER]: 原样保留, 画成占位框, 并以 `CHART_UNSUPPORTED_TYPE` 报告 ([unsupported] 列出
 * 未能理解的内容); 其 [groups] 保存能读出的部分.
 */
data class ChartModel(
    /** One of [XlsxContract.CHART_TYPES], or [XlsxContract.CHART_TYPE_OTHER] when [supported] is false. zh-CN: [XlsxContract.CHART_TYPES] 之一, [supported] 为 false 时为 [XlsxContract.CHART_TYPE_OTHER]. */
    val type: String,
    /** The plots in drawing order; at least one for a supported chart. zh-CN: 按绘制顺序的绘图; 受支持的图表至少一个. */
    val groups: List<ChartGroup>,
    /** A 3-D chart read as (and drawn as) its 2-D type (D235); written charts are always 2-D. zh-CN: 按二维类型读出 (与绘制) 的三维图表 (D235); 写出的图表总是二维. */
    val threeD: Boolean = false,
    /** The title text, null without a title. zh-CN: 标题文本, 无标题时为 null. */
    val title: String? = null,
    /** One of [XlsxContract.CHART_LEGENDS], null when the legend is hidden. zh-CN: [XlsxContract.CHART_LEGENDS] 之一, 隐藏图例时为 null. */
    val legend: String? = XlsxContract.CHART_LEGEND_RIGHT,
    /** Value labels on the points. zh-CN: 数据点上的数值标签. */
    val dataLabels: Boolean = false,
    /** The category axis (the x value axis of scatter and bubble); null for pie and doughnut. zh-CN: 分类轴 (scatter 与 bubble 为 x 数值轴); pie 与 doughnut 为 null. */
    val x: ChartAxis? = null,
    /** The value axis; null for pie and doughnut. zh-CN: 数值轴; pie 与 doughnut 为 null. */
    val y: ChartAxis? = null,
    /** The value axis of the groups with [ChartGroup.secondary], null without one. zh-CN: [ChartGroup.secondary] 各组的数值轴, 没有时为 null. */
    val y2: ChartAxis? = null,
    /** Where the chart is on its sheet; null only before a spec is placed. zh-CN: 图表在工作表上的位置; 只在规格尚未放置时为 null. */
    val anchor: ChartAnchor? = null,
    val supported: Boolean = true,
    /** What made the chart unsupported: plot element names (`stockChart`) or a reason. zh-CN: 图表不受支持的原因: 绘图元素名 (`stockChart`) 或说明. */
    val unsupported: List<String> = emptyList(),
    /** 1-based position in the drawing order of its sheet (D258); 0 before it is written. zh-CN: 在其工作表绘制顺序中的 1 基位置 (D258); 写出之前为 0. */
    val index: Int = 0,
    /** The name of the drawing object, for example `Chart 1`. zh-CN: 绘图对象的名称, 例如 `Chart 1`. */
    val name: String? = null,
    /**
     * The accent colors of the workbook theme (0xRRGGBB, accent1 to accent6) that series and points without their own
     * color take in turn, as Excel does (roadmap Q162); empty for [PALETTE] (no theme, or a chart read without its
     * workbook).
     * zh-CN: 工作簿主题的强调色 (0xRRGGBB, accent1 到 accent6), 没有自己颜色的系列与数据点依次取用, 与 Excel 一致 (路线图 Q162); 为空时用 [PALETTE]
     * (没有主题, 或不经工作簿读出的图表).
     */
    val palette: List<Int> = emptyList(),
) {

    /**
     * The automatic color of series (or point) [index]: [palette] when the workbook has a theme, else [PALETTE].
     * zh-CN: 第 [index] 个系列 (或数据点) 的自动颜色: 工作簿有主题时取 [palette], 否则取 [PALETTE].
     */
    fun autoColor(index: Int): Int = if (palette.isEmpty()) paletteColor(index) else palette[Math.floorMod(index, palette.size)]

    /** Every series of every group, in drawing order. zh-CN: 各组的全部系列, 按绘制顺序. */
    val series: List<ChartSeries> get() = groups.flatMap { it.series }

    /** The category (or x) reference of the first series, the `categories` of `ChartInfo`. zh-CN: 第一个系列的分类 (或 x) 引用, 即 `ChartInfo` 的 `categories`. */
    val categories: String? get() = series.firstOrNull()?.let { (it.categories ?: it.x)?.ref }

    /** The stacking of the first group. zh-CN: 第一组的堆叠方式. */
    val stacking: ChartStacking get() = groups.firstOrNull()?.stacking ?: ChartStacking.NONE

    /**
     * The `ChartInfo` document of the host contract: `{index, name, type, threeD, title, anchor, categories, series:
     * [{name, values, x, size}], supported}`, with [anchor] as the A1 range of the cells the chart covers.
     * zh-CN: 宿主契约的 `ChartInfo` 文档; [anchor] 为图表覆盖的单元格的 A1 范围.
     */
    fun info(limits: SheetLimits): LinkedHashMap<String, Any?> = linkedMapOf(
        "index" to index,
        "name" to name,
        "type" to type,
        "threeD" to threeD,
        "title" to title,
        "anchor" to anchor?.range?.toA1(limits),
        "categories" to categories,
        "series" to series.map { s ->
            linkedMapOf<String, Any?>(
                "name" to (s.name?.ref ?: s.name?.text),
                "values" to s.values.ref,
                "x" to s.x?.ref,
                "size" to s.size?.ref,
            )
        },
        "supported" to supported,
    )

    /**
     * The `CHART_UNSUPPORTED_TYPE` warning of an unsupported chart (`CODE: detail`), null for a supported one.
     * zh-CN: 不受支持图表的 `CHART_UNSUPPORTED_TYPE` 警告 (`CODE: detail`), 受支持的图表为 null.
     */
    fun warning(sheet: String): String? = if (supported) null else XlsxWarningCodes.encode(
        XlsxWarningCodes.CHART_UNSUPPORTED_TYPE,
        "chart $index${name?.let { " \"$it\"" } ?: ""} on sheet \"$sheet\": ${unsupported.joinToString(", ").ifEmpty { "unknown" }}",
    )

    companion object {

        /**
         * The six accent colors of the Office theme (0xRRGGBB), the color of series `i` without its own is
         * `PALETTE[i % 6]` (D248); a pie or doughnut with varied colors takes them point by point.
         * zh-CN: Office 主题的 6 种强调色 (0xRRGGBB); 没有自己颜色的第 `i` 个系列用 `PALETTE[i % 6]` (D248); 按点变色的饼图与圆环图逐点取色.
         */
        val PALETTE: IntArray = intArrayOf(0x4472C4, 0xED7D31, 0xA5A5A5, 0xFFC000, 0x5B9BD5, 0x70AD47)

        fun paletteColor(index: Int): Int = PALETTE[Math.floorMod(index, PALETTE.size)]

        /** Plots of a category axis and a value axis. zh-CN: 使用分类轴与数值轴的绘图. */
        val CATEGORY_TYPES: Set<String> = setOf(
            XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR, XlsxContract.CHART_TYPE_LINE,
            XlsxContract.CHART_TYPE_AREA, XlsxContract.CHART_TYPE_RADAR,
        )

        /** Plots whose series take `x` (two value axes). zh-CN: 系列使用 `x` 的绘图 (两条数值轴). */
        val XY_TYPES: Set<String> = setOf(XlsxContract.CHART_TYPE_SCATTER, XlsxContract.CHART_TYPE_BUBBLE)

        /** Plots without axes. zh-CN: 没有坐标轴的绘图. */
        val ROUND_TYPES: Set<String> = setOf(XlsxContract.CHART_TYPE_PIE, XlsxContract.CHART_TYPE_DOUGHNUT)

        /** Plots that stack (`stacked`). zh-CN: 可堆叠 (`stacked`) 的绘图. */
        val STACKING_TYPES: Set<String> = setOf(
            XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR, XlsxContract.CHART_TYPE_AREA, XlsxContract.CHART_TYPE_LINE,
        )

    }

}

/**
 * One plot of a chart: its type, how it stacks and its series. zh-CN: 图表中的一个绘图: 类型, 堆叠方式与系列.
 */
data class ChartGroup(
    /** One of [XlsxContract.CHART_TYPES]. zh-CN: [XlsxContract.CHART_TYPES] 之一. */
    val type: String,
    val series: List<ChartSeries>,
    /** A 3-D plot (bar3DChart, line3DChart and so on) read as this 2-D type. zh-CN: 按此二维类型读出的三维绘图 (bar3DChart, line3DChart 等). */
    val threeD: Boolean = false,
    val stacking: ChartStacking = ChartStacking.NONE,
    /** Each point (pie, doughnut) or series takes its own palette color. zh-CN: 每个点 (pie, doughnut) 或系列使用各自的调色板颜色. */
    val varyColors: Boolean = false,
    /** The hole of a doughnut in percent of its size (10 to 90), null for other types. zh-CN: 圆环孔径, 占直径的百分比 (10 到 90), 其他类型为 null. */
    val holeSize: Int? = null,
    /** Markers on the points of line, scatter and radar plots. zh-CN: line, scatter 与 radar 绘图的数据点标记. */
    val markers: Boolean = true,
    /** Plotted against [ChartModel.y2] instead of [ChartModel.y]. zh-CN: 对照 [ChartModel.y2] 而不是 [ChartModel.y] 绘制. */
    val secondary: Boolean = false,
)

/**
 * One series. Category plots use [categories] and [values]; scatter uses [x] and [values]; bubble adds [size].
 * zh-CN: 一个系列. 分类绘图使用 [categories] 与 [values]; scatter 使用 [x] 与 [values]; bubble 另加 [size].
 */
data class ChartSeries(
    val values: ChartData,
    /** The series name: a cell reference with its cached text, or literal text. zh-CN: 系列名称: 单元格引用及其缓存文本, 或字面文本. */
    val name: ChartText? = null,
    val categories: ChartData? = null,
    val x: ChartData? = null,
    val size: ChartData? = null,
    /** 0xRRGGBB, null for the palette color of the series (or of each point with [ChartGroup.varyColors]). zh-CN: 0xRRGGBB, null 表示使用该系列的调色板颜色 (或 [ChartGroup.varyColors] 时逐点取色). */
    val color: Int? = null,
    /** Smoothed lines (line and scatter). zh-CN: 平滑线 (line 与 scatter). */
    val smooth: Boolean = false,
    /**
     * Colors of single points (`c:dPt`, 0xRRGGBB) by 0-based point index, such as each slice of a pie or doughnut;
     * read for column, bar, pie, doughnut and bubble charts, whose points are filled shapes. Points not in the map
     * take [color] or the palette (roadmap Q162).
     * zh-CN: 单个数据点的颜色 (`c:dPt`, 0xRRGGBB), 以 0 基点下标为键, 例如饼图与圆环图的每一块; 只为数据点是填充形状的柱形图, 条形图,
     * 饼图, 圆环图与气泡图读取. 不在表中的点用 [color] 或调色板 (路线图 Q162).
     */
    val pointColors: Map<Int, Int> = emptyMap(),
    /**
     * Whether the line through the points of a line, radar or scatter series shows: false for a series line without
     * fill (`a:ln/a:noFill`, markers only), true for a visible line (a scatter series with `lineMarker` and a line), null
     * to leave it to [ChartGroup.markers] and [smooth] as before (D289) (roadmap Q162).
     * zh-CN: line, radar 或 scatter 系列连接各点的线条是否显示: 系列线条无填充 (`a:ln/a:noFill`, 只有标记) 为 false, 线条可见 (带线条的
     * `lineMarker` 散点系列) 为 true, null 表示照旧由 [ChartGroup.markers] 与 [smooth] 决定 (D289) (路线图 Q162).
     */
    val line: Boolean? = null,
) {

    /** The color of point [point] from [pointColors], else [color]. zh-CN: 第 [point] 个点的颜色, 取自 [pointColors], 否则为 [color]. */
    fun pointColor(point: Int): Int? = pointColors[point] ?: color

}

/**
 * The data of a series dimension: the reference and the points of its cache. [points] holds a Double, a String or null
 * per point (index = position in the range); it is empty when the file keeps no cache (Writer charts, D251), and then a
 * reader computes the points from [ref].
 * zh-CN: 系列某一维的数据: 引用及其缓存的数据点. [points] 每个点为 Double, String 或 null (下标为在范围中的位置); 文件没有缓存时为空
 * (Writer 图表, D251), 此时读者按 [ref] 计算数据点.
 */
data class ChartData(
    /** Absolute reference with its sheet (`'Sheet 2'!$B$2:$B$7`), null for literal points. zh-CN: 带 sheet 的绝对引用, 字面数据时为 null. */
    val ref: String?,
    val points: List<Any?> = emptyList(),
    /** Number format of the points (`General`, `yyyy-mm-dd`), null for text. zh-CN: 数据点的数字格式, 文本时为 null. */
    val formatCode: String? = null,
) {

    /** The points as numbers (text and blanks give null). zh-CN: 数据点转为数字 (文本与空白为 null). */
    fun numbers(): List<Double?> = points.map { (it as? Number)?.toDouble() }

    /** The points as labels (null gives ""). zh-CN: 数据点转为标签 (null 为 ""). */
    fun labels(): List<String> = points.map { point ->
        when (point) {
            null -> ""
            is Double -> if (point == Math.rint(point) && !point.isInfinite() && Math.abs(point) < 1e15) point.toLong().toString() else point.toString()
            else -> point.toString()
        }
    }

}

/** A text that is a cell reference with its cached value, or literal. zh-CN: 单元格引用 (带缓存值) 或字面文本. */
data class ChartText(val ref: String?, val text: String?)

/** One axis: title, bounds and gridlines. zh-CN: 一条坐标轴: 标题, 范围与网格线. */
data class ChartAxis(
    val title: String? = null,
    val min: Double? = null,
    val max: Double? = null,
    /** Major gridlines across the plot. zh-CN: 贯穿绘图区的主要网格线. */
    val gridlines: Boolean = false,
    /** False for a deleted (hidden) axis. zh-CN: 被删除 (隐藏) 的坐标轴为 false. */
    val visible: Boolean = true,
    /**
     * `c:crossBetween` of a value axis: [BETWEEN] puts the points of a line or area plot in the middle of their category
     * slots, [MID_CAT] puts the first and last points on the ends of the axis; null when the file has none (drawn as
     * [BETWEEN]) (roadmap Q162).
     * zh-CN: 数值轴的 `c:crossBetween`: [BETWEEN] 把 line 或 area 绘图的数据点放在各分类格的中间, [MID_CAT] 把首尾数据点放在坐标轴两端;
     * 文件中没有时为 null (按 [BETWEEN] 绘制) (路线图 Q162).
     */
    val crossBetween: String? = null,
) {

    /** The points sit on the category ticks, the first and last at the ends of the axis. zh-CN: 数据点落在分类刻度上, 首尾两点在坐标轴两端. */
    val midCat: Boolean get() = crossBetween == MID_CAT

    companion object {

        const val BETWEEN = "between"

        const val MID_CAT = "midCat"

    }

}

/**
 * Where a chart sits: [range] is the cells it covers (1-based, the `anchor` of `ChartInfo`); [x], [y], [width] and
 * [height] are its pixel rectangle from the top left corner of the sheet, at the column widths and row heights of the
 * sheet (the pixels of `Images`).
 * zh-CN: 图表的位置: [range] 为其覆盖的单元格 (1 基, 即 `ChartInfo` 的 `anchor`); [x], [y], [width] 与 [height] 为从工作表左上角起的
 * 像素矩形, 按工作表的列宽与行高 (`Images` 的像素) 计算.
 */
data class ChartAnchor(val range: CellRange, val x: Double, val y: Double, val width: Double, val height: Double)

/** How the series of a plot stack: `stacked` of the spec is false, true or `percent`. zh-CN: 绘图中系列的堆叠方式: 规格的 `stacked` 为 false, true 或 `percent`. */
enum class ChartStacking {

    NONE, STACKED, PERCENT;

    /** The `stacked` value of the spec. zh-CN: 规格的 `stacked` 值. */
    val spec: Any get() = when (this) {
        NONE -> false
        STACKED -> true
        PERCENT -> XlsxContract.CHART_STACKED_PERCENT
    }

}

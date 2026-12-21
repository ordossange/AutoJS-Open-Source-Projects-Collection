package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRefs.Kind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.JsonValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * A chart spec of the host contract (`chart`, roadmap appendix B.9, D248), checked field by field: a spec the plugin
 * cannot accept fails with `INVALID_ARGUMENT` naming the field (`chart.series[2].values`). Only the keys a spec gives
 * are [given]; [build] lays them over a base model (`updateChart`, D288) or over the defaults (`addChart`). A key given
 * as null takes its default.
 * zh-CN: 宿主契约的图表规格 (`chart`, 路线图附录 B.9, D248), 逐字段校验: 插件不能接受的规格以 `INVALID_ARGUMENT` 失败并指出字段
 * (`chart.series[2].values`). 只有规格给出的键在 [given] 中; [build] 把它们覆盖到基础模型 (`updateChart`, D288) 或默认值 (`addChart`) 上.
 * 值为 null 的键取其默认值.
 */
internal class ChartSpec private constructor(
    val given: Set<String>,
    val type: String?,
    val title: String?,
    val categories: String?,
    val series: List<SeriesSpec>?,
    val anchor: AnchorSpec?,
    val stacked: ChartStacking?,
    /** The legend position, null for a hidden legend. zh-CN: 图例位置, 隐藏图例时为 null. */
    val legend: String?,
    val dataLabels: Boolean?,
    /** `x` and `y`, null when `axes` is null (back to the defaults). zh-CN: `x` 与 `y`, `axes` 为 null 时为 null (恢复默认). */
    val axes: Map<String, AxisSpec>?,
    val smooth: Boolean?,
    val holeSize: Int?,
    val varyColors: Boolean?,
) {

    fun has(key: String): Boolean = key in given

    /** One entry of `series`. zh-CN: `series` 的一项. */
    class SeriesSpec(val name: String?, val values: String, val x: String?, val size: String?, val color: Int?)

    /** `axes.x` or `axes.y`. zh-CN: `axes.x` 或 `axes.y`. */
    class AxisSpec(val given: Set<String>, val title: String?, val min: Double?, val max: Double?) {

        fun over(base: ChartAxis): ChartAxis = base.copy(
            title = if (KEY_TITLE in given) title?.takeIf { it.isNotEmpty() } else base.title,
            min = if (KEY_MIN in given) min else base.min,
            max = if (KEY_MAX in given) max else base.max,
        )

    }

    /** `anchor`: the cells a chart covers, or its top left cell and size in pixels. zh-CN: `anchor`: 图表覆盖的单元格, 或其左上单元格与像素尺寸. */
    sealed class AnchorSpec {

        data class Cells(val range: CellRange) : AnchorSpec()

        data class Pixels(val from: CellRef, val width: Double, val height: Double) : AnchorSpec()

    }

    /**
     * The model of this spec over [base] (null for a new chart, D288): `type`, `title`, `legend`, `dataLabels`,
     * `stacked`, `smooth`, `holeSize` and `varyColors` replace the current values; `series` replaces every series;
     * `categories` replaces the categories of every series; `axes` merges axis by axis and field by field. The result
     * is one 2-D plot (D287): an update of a 3-D or combination chart rewrites it as one plot of [type]. Reading the
     * references goes through [source].
     * zh-CN: 此规格覆盖在 [base] 上 (新图表为 null, D288) 得到的模型: `type`, `title`, `legend`, `dataLabels`, `stacked`, `smooth`,
     * `holeSize` 与 `varyColors` 替换现值; `series` 替换全部系列; `categories` 替换每个系列的分类; `axes` 按轴按字段合并. 结果是一个
     * 二维绘图 (D287): 更新三维图或组合图时改写为一个 [type] 绘图. 引用经 [source] 读取.
     */
    fun build(base: ChartModel?, source: ChartSource): ChartModel {
        val type = type ?: base?.type ?: throw XlsxFailure.invalid("$CHART.$KEY_TYPE is required")
        val baseGroup = base?.groups?.firstOrNull()
        val sameType = base != null && base.type == type
        val xy = type in ChartModel.XY_TYPES
        val round = type in ChartModel.ROUND_TYPES
        val categoriesOf = HashMap<Kind, ChartData?>()
        fun givenCategories(kind: Kind): ChartData? = categoriesOf.getOrPut(kind) {
            categories?.let { source.data(it, "$CHART.$KEY_CATEGORIES", kind) }
        }
        val explicit = series != null
        // The point colors and line visibility of a series belong to its plot type; a type change drops them, except point
        // colors between pie and doughnut and between column and bar, where a point is the same slice or bar (Q162).
        // zh-CN: 系列的逐点颜色与线条可见性属于其绘图类型; 类型变化时丢弃, 但 pie 与 doughnut 之间, column 与 bar 之间保留逐点颜色,
        // 因为数据点仍是同一个扇区或柱条 (Q162).
        val samePoints = sameType || base?.type?.let { old -> POINT_FAMILIES.any { old in it && type in it } } == true
        fun points(s: ChartSeries): Map<Int, Int> = if (samePoints) s.pointColors else emptyMap()
        fun line(s: ChartSeries): Boolean? = if (sameType) s.line else null
        var list: List<ChartSeries> = series?.mapIndexed { i, s -> s.build(i, type, source) }
            ?: base?.series?.takeIf { it.isNotEmpty() }
            ?: throw XlsxFailure.invalid("$CHART.$KEY_SERIES is required")
        val inherited = base?.series?.firstOrNull()?.let { it.categories ?: it.x }
        list = list.mapIndexed { i, s ->
            val axis: ChartData? = when {
                has(KEY_CATEGORIES) -> givenCategories(if (xy) Kind.NUMBERS else Kind.LABELS)
                explicit -> inherited?.let { source.reread(it, if (xy) Kind.NUMBERS else Kind.LABELS) }
                xy -> s.categories?.let { source.reread(it, Kind.NUMBERS) }
                else -> s.x?.let { source.reread(it, Kind.LABELS) }
            }
            val smooth = when {
                type != XlsxContract.CHART_TYPE_LINE && type != XlsxContract.CHART_TYPE_SCATTER -> false
                has(KEY_SMOOTH) -> smooth == true
                explicit -> base?.series?.any { it.smooth } == true
                else -> s.smooth
            }
            if (xy) {
                val x = s.x ?: if (has(KEY_CATEGORIES) || explicit || s.categories != null) axis else null
                val size = if (type == XlsxContract.CHART_TYPE_BUBBLE) {
                    s.size ?: throw XlsxFailure.invalid(
                        if (explicit) "$CHART.$KEY_SERIES[$i].$KEY_SIZE is required for bubble" else "$CHART.$KEY_SERIES: a bubble chart needs series with $KEY_SIZE",
                    )
                } else {
                    null
                }
                s.copy(categories = null, x = x, size = size, smooth = smooth, pointColors = points(s), line = line(s))
            } else {
                val categories = if (has(KEY_CATEGORIES) || explicit || s.x != null) axis else s.categories
                s.copy(categories = categories, x = null, size = null, smooth = smooth, pointColors = points(s), line = line(s))
            }
        }
        val stackable = type in ChartModel.STACKING_TYPES
        val stacking = when {
            has(KEY_STACKED) -> (stacked ?: ChartStacking.NONE).also {
                if (it != ChartStacking.NONE && !stackable) throw XlsxFailure.invalid("$CHART.$KEY_STACKED: only column, bar, area and line stack, not $type")
            }
            baseGroup != null && stackable -> baseGroup.stacking
            else -> ChartStacking.NONE
        }
        if (has(KEY_SMOOTH) && smooth == true && type != XlsxContract.CHART_TYPE_LINE && type != XlsxContract.CHART_TYPE_SCATTER) {
            throw XlsxFailure.invalid("$CHART.$KEY_SMOOTH: only line and scatter are smoothed, not $type")
        }
        if (has(KEY_HOLE_SIZE) && holeSize != null && type != XlsxContract.CHART_TYPE_DOUGHNUT) {
            throw XlsxFailure.invalid("$CHART.$KEY_HOLE_SIZE: only doughnut has a hole, not $type")
        }
        val hole = if (type != XlsxContract.CHART_TYPE_DOUGHNUT) null else if (has(KEY_HOLE_SIZE)) holeSize ?: DEFAULT_HOLE else baseGroup?.holeSize ?: DEFAULT_HOLE
        val vary = when {
            has(KEY_VARY_COLORS) -> varyColors ?: round
            sameType && baseGroup != null -> baseGroup.varyColors
            else -> round
        }
        val markers = if (sameType && baseGroup != null) baseGroup.markers else true
        val (x, y) = axes(type, base).let { (x, y) ->
            // crossBetween follows the plot type, as the writer puts it (Q162). zh-CN: crossBetween 随绘图类型, 与写入器一致 (Q162).
            if (sameType) x to y else x?.copy(crossBetween = null) to y?.copy(crossBetween = null)
        }
        return ChartModel(
            type = type,
            groups = listOf(ChartGroup(type, list, stacking = stacking, varyColors = vary, holeSize = hole, markers = markers)),
            title = if (has(KEY_TITLE)) title?.takeIf { it.isNotEmpty() } else base?.title,
            legend = if (has(KEY_LEGEND)) legend else if (base != null) base.legend else XlsxContract.CHART_LEGEND_RIGHT,
            dataLabels = if (has(KEY_DATA_LABELS)) dataLabels == true else base?.dataLabels == true,
            x = x,
            y = y,
            anchor = base?.anchor,
            index = base?.index ?: 0,
            name = base?.name,
            palette = base?.palette.orEmpty(),
        )
    }

    private fun axes(type: String, base: ChartModel?): Pair<ChartAxis?, ChartAxis?> {
        val given = axes
        if (type in ChartModel.ROUND_TYPES) {
            if (has(KEY_AXES) && given != null && given.values.any { it.given.isNotEmpty() }) {
                throw XlsxFailure.invalid("$CHART.$KEY_AXES: $type has no axes")
            }
            return null to null
        }
        val baseAxes = base?.takeIf { it.type !in ChartModel.ROUND_TYPES }
        var x = baseAxes?.x ?: ChartAxis()
        var y = baseAxes?.y ?: ChartAxis(gridlines = true)
        val xy = type in ChartModel.XY_TYPES
        if (!xy) x = x.copy(min = null, max = null)
        if (has(KEY_AXES)) {
            if (given == null) {
                x = ChartAxis()
                y = ChartAxis(gridlines = true)
            } else {
                given[KEY_X]?.let { spec ->
                    if (!xy && (spec.min != null || spec.max != null)) {
                        throw XlsxFailure.invalid("$CHART.$KEY_AXES.$KEY_X: the category axis of $type has no ${KEY_MIN} / ${KEY_MAX}")
                    }
                    x = spec.over(x)
                }
                given[KEY_Y]?.let { y = it.over(y) }
            }
        }
        listOf(KEY_X to x, KEY_Y to y).forEach { (key, axis) ->
            val min = axis.min
            val max = axis.max
            if (min != null && max != null && min >= max) throw XlsxFailure.invalid("$CHART.$KEY_AXES.$key: $KEY_MIN $min is not below $KEY_MAX $max")
        }
        return x to y
    }

    private fun SeriesSpec.build(i: Int, type: String, source: ChartSource): ChartSeries {
        val label = "$CHART.$KEY_SERIES[$i]"
        if (x != null && type !in ChartModel.XY_TYPES) throw XlsxFailure.invalid("$label.$KEY_X: only scatter and bubble take $KEY_X, $type takes $KEY_CATEGORIES")
        if (size != null && type != XlsxContract.CHART_TYPE_BUBBLE) throw XlsxFailure.invalid("$label.$KEY_SIZE: only bubble takes $KEY_SIZE")
        return ChartSeries(
            values = source.data(values, "$label.$KEY_VALUES", Kind.NUMBERS),
            name = name?.let { source.name(it, "$label.$KEY_NAME") },
            x = x?.let { source.data(it, "$label.$KEY_X", Kind.NUMBERS) },
            size = size?.let { source.data(it, "$label.$KEY_SIZE", Kind.NUMBERS) },
            color = color,
        )
    }

    companion object {

        /** Plot types whose points are the same shapes ([build] keeps their point colors). zh-CN: 数据点形状相同的绘图类型 ([build] 保留其逐点颜色). */
        private val POINT_FAMILIES = listOf(
            ChartModel.ROUND_TYPES,
            setOf(XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR),
        )

        const val CHART = XlsxContract.KEY_CHART

        const val KEY_TYPE = "type"
        const val KEY_TITLE = "title"
        const val KEY_CATEGORIES = "categories"
        const val KEY_SERIES = "series"
        const val KEY_ANCHOR = "anchor"
        const val KEY_STACKED = "stacked"
        const val KEY_LEGEND = "legend"
        const val KEY_DATA_LABELS = "dataLabels"
        const val KEY_AXES = "axes"
        const val KEY_SMOOTH = "smooth"
        const val KEY_HOLE_SIZE = "holeSize"
        const val KEY_VARY_COLORS = "varyColors"

        const val KEY_NAME = "name"
        const val KEY_VALUES = "values"
        const val KEY_X = "x"
        const val KEY_Y = "y"
        const val KEY_SIZE = "size"
        const val KEY_COLOR = "color"
        const val KEY_FROM = "from"
        const val KEY_WIDTH = "width"
        const val KEY_HEIGHT = "height"
        const val KEY_MIN = "min"
        const val KEY_MAX = "max"

        /** The types a spec writes: those of the contract but `other`. zh-CN: 规格可写的类型: 契约中除 `other` 以外的类型. */
        val TYPES: Set<String> = XlsxContract.CHART_TYPES - XlsxContract.CHART_TYPE_OTHER

        private val KEYS = setOf(
            KEY_TYPE, KEY_TITLE, KEY_CATEGORIES, KEY_SERIES, KEY_ANCHOR, KEY_STACKED, KEY_LEGEND, KEY_DATA_LABELS, KEY_AXES,
            KEY_SMOOTH, KEY_HOLE_SIZE, KEY_VARY_COLORS,
        )
        private val SERIES_KEYS = setOf(KEY_NAME, KEY_VALUES, KEY_X, KEY_SIZE, KEY_COLOR)
        private val AXIS_KEYS = setOf(KEY_TITLE, KEY_MIN, KEY_MAX)
        private val ANCHOR_KEYS = setOf(KEY_FROM, KEY_WIDTH, KEY_HEIGHT)

        /** The doughnut hole without `holeSize`, in percent. zh-CN: 未给 `holeSize` 时的圆环孔径 (百分比). */
        const val DEFAULT_HOLE = 50

        /** The size of a chart placed by `{from}` alone or by default (D285), in pixels. zh-CN: 只给 `{from}` 或默认放置 (D285) 时的图表尺寸 (像素). */
        const val DEFAULT_WIDTH = 480.0
        const val DEFAULT_HEIGHT = 288.0

        /** The largest width or height of an anchor in pixels (as for images). zh-CN: 锚点宽高的上限 (像素, 与图片相同). */
        const val MAX_PIXELS = 100_000.0

        /**
         * Parses the JSON spec [text]; [limits] bound the references. zh-CN: 解析 JSON 规格 [text]; [limits] 约束引用.
         */
        fun parse(text: String, limits: SheetLimits): ChartSpec {
            val map = JsonValues.map(text, CHART)
            map.keys.firstOrNull { it !in KEYS }?.let { throw XlsxFailure.invalid("$CHART.$it is not a chart key; the keys are ${KEYS.joinToString(", ")}") }
            val type = map[KEY_TYPE]?.let { value ->
                val name = value as? String ?: throw XlsxFailure.invalid("$CHART.$KEY_TYPE is a string")
                if (name !in TYPES) throw XlsxFailure.invalid("$CHART.$KEY_TYPE \"$name\" is not one of ${TYPES.joinToString(", ")}")
                name
            }
            if (KEY_TYPE in map && type == null) throw XlsxFailure.invalid("$CHART.$KEY_TYPE cannot be null")
            if (KEY_SERIES in map && map[KEY_SERIES] == null) throw XlsxFailure.invalid("$CHART.$KEY_SERIES cannot be null")
            return ChartSpec(
                given = map.keys,
                type = type,
                title = text(map, KEY_TITLE, "$CHART.$KEY_TITLE"),
                categories = text(map, KEY_CATEGORIES, "$CHART.$KEY_CATEGORIES"),
                series = map[KEY_SERIES]?.let { series(it) },
                anchor = map[KEY_ANCHOR]?.let { anchor(it, limits) },
                stacked = map[KEY_STACKED]?.let { stacked(it) },
                legend = legend(map),
                dataLabels = flag(map, KEY_DATA_LABELS),
                axes = if (KEY_AXES in map) map[KEY_AXES]?.let { axes(it) } else emptyMap(),
                smooth = flag(map, KEY_SMOOTH),
                holeSize = map[KEY_HOLE_SIZE]?.let { holeSize(it) },
                varyColors = flag(map, KEY_VARY_COLORS),
            )
        }

        private fun text(map: Map<String, Any?>, key: String, label: String): String? = when (val value = map[key]) {
            null -> null
            is String -> value
            else -> throw XlsxFailure.invalid("$label is a string")
        }

        private fun flag(map: Map<String, Any?>, key: String): Boolean? = when (val value = map[key]) {
            null -> null
            is Boolean -> value
            else -> throw XlsxFailure.invalid("$CHART.$key is true or false")
        }

        private fun series(value: Any): List<SeriesSpec> {
            val list = value as? List<*> ?: throw XlsxFailure.invalid("$CHART.$KEY_SERIES is an array")
            if (list.isEmpty() || list.size > XlsxContract.MAX_CHART_SERIES) {
                throw XlsxFailure.invalid("$CHART.$KEY_SERIES has 1 to ${XlsxContract.MAX_CHART_SERIES} entries, got ${list.size}")
            }
            return list.mapIndexed { i, entry ->
                val label = "$CHART.$KEY_SERIES[$i]"
                @Suppress("UNCHECKED_CAST")
                val map = entry as? Map<String, Any?> ?: throw XlsxFailure.invalid("$label is an object")
                map.keys.firstOrNull { it !in SERIES_KEYS }?.let { throw XlsxFailure.invalid("$label.$it is not a series key; the keys are ${SERIES_KEYS.joinToString(", ")}") }
                val name = when (val n = map[KEY_NAME]) {
                    null -> null
                    is String -> n
                    is Number -> ChartData(null, listOf(n.toDouble())).labels().single()
                    else -> throw XlsxFailure.invalid("$label.$KEY_NAME is a string")
                }
                SeriesSpec(
                    name = name,
                    values = text(map, KEY_VALUES, "$label.$KEY_VALUES") ?: throw XlsxFailure.invalid("$label.$KEY_VALUES is required"),
                    x = text(map, KEY_X, "$label.$KEY_X"),
                    size = text(map, KEY_SIZE, "$label.$KEY_SIZE"),
                    color = text(map, KEY_COLOR, "$label.$KEY_COLOR")?.let { color(it, "$label.$KEY_COLOR") },
                )
            }
        }

        /** `#RRGGBB` as 0xRRGGBB. zh-CN: `#RRGGBB` 转为 0xRRGGBB. */
        fun color(text: String, label: String): Int {
            val hex = text.trim()
            if (hex.length != 7 || hex[0] != '#' || !hex.substring(1).all { it in '0'..'9' || it in 'a'..'f' || it in 'A'..'F' }) {
                throw XlsxFailure.invalid("$label \"$text\" is not a #RRGGBB color")
            }
            return hex.substring(1).toInt(16)
        }

        private fun anchor(value: Any, limits: SheetLimits): AnchorSpec {
            val label = "$CHART.$KEY_ANCHOR"
            if (value is String) {
                if ('!' in value) throw XlsxFailure.invalid("$label \"$value\" names a sheet; the anchor is on the sheet of the chart")
                return AnchorSpec.Cells(cells(value, label, limits))
            }
            @Suppress("UNCHECKED_CAST")
            val map = value as? Map<String, Any?> ?: throw XlsxFailure.invalid("$label is an A1 range or {from, width, height}")
            map.keys.firstOrNull { it !in ANCHOR_KEYS }?.let { throw XlsxFailure.invalid("$label.$it is not an anchor key; the keys are ${ANCHOR_KEYS.joinToString(", ")}") }
            val from = text(map, KEY_FROM, "$label.$KEY_FROM") ?: throw XlsxFailure.invalid("$label.$KEY_FROM is required")
            val cell = cells(from, "$label.$KEY_FROM", limits)
            if (cell.rowCount != 1 || cell.columnCount != 1) throw XlsxFailure.invalid("$label.$KEY_FROM \"$from\" is not one cell")
            return AnchorSpec.Pixels(cell.first, pixels(map[KEY_WIDTH], "$label.$KEY_WIDTH", DEFAULT_WIDTH), pixels(map[KEY_HEIGHT], "$label.$KEY_HEIGHT", DEFAULT_HEIGHT))
        }

        private fun cells(text: String, label: String, limits: SheetLimits): CellRange = try {
            Ranges.parse(text, limits)
        } catch (e: XlsxFailure) {
            throw XlsxFailure.invalid("$label: ${e.detail}")
        }

        private fun pixels(value: Any?, label: String, default: Double): Double = when (value) {
            null -> default
            is Number -> value.toDouble().also {
                if (!(it > 0 && it <= MAX_PIXELS)) throw XlsxFailure.invalid("$label is pixels above 0 and at most ${MAX_PIXELS.toInt()}, got $value")
            }
            else -> throw XlsxFailure.invalid("$label is a number of pixels")
        }

        private fun stacked(value: Any): ChartStacking = when (value) {
            false -> ChartStacking.NONE
            true -> ChartStacking.STACKED
            XlsxContract.CHART_STACKED_PERCENT -> ChartStacking.PERCENT
            else -> throw XlsxFailure.invalid("$CHART.$KEY_STACKED is false, true or \"${XlsxContract.CHART_STACKED_PERCENT}\"")
        }

        private fun legend(map: Map<String, Any?>): String? = when (val value = map[KEY_LEGEND]) {
            null, true -> XlsxContract.CHART_LEGEND_RIGHT
            false -> null
            is String -> value.takeIf { it in XlsxContract.CHART_LEGENDS }
                ?: throw XlsxFailure.invalid("$CHART.$KEY_LEGEND \"$value\" is not one of ${XlsxContract.CHART_LEGENDS.joinToString(", ")} or false")
            else -> throw XlsxFailure.invalid("$CHART.$KEY_LEGEND is one of ${XlsxContract.CHART_LEGENDS.joinToString(", ")} or false")
        }

        private fun axes(value: Any): Map<String, AxisSpec> {
            val label = "$CHART.$KEY_AXES"
            @Suppress("UNCHECKED_CAST")
            val map = value as? Map<String, Any?> ?: throw XlsxFailure.invalid("$label is an object {x, y}")
            map.keys.firstOrNull { it != KEY_X && it != KEY_Y }?.let { throw XlsxFailure.invalid("$label.$it is not an axis; the axes are x and y") }
            return map.mapValues { (key, axis) ->
                val axisLabel = "$label.$key"
                if (axis == null) return@mapValues AxisSpec(AXIS_KEYS, null, null, null)
                @Suppress("UNCHECKED_CAST")
                val fields = axis as? Map<String, Any?> ?: throw XlsxFailure.invalid("$axisLabel is an object {title, min, max}")
                fields.keys.firstOrNull { it !in AXIS_KEYS }?.let { throw XlsxFailure.invalid("$axisLabel.$it is not an axis key; the keys are ${AXIS_KEYS.joinToString(", ")}") }
                AxisSpec(fields.keys, text(fields, KEY_TITLE, "$axisLabel.$KEY_TITLE"), bound(fields[KEY_MIN], "$axisLabel.$KEY_MIN"), bound(fields[KEY_MAX], "$axisLabel.$KEY_MAX"))
            }
        }

        private fun bound(value: Any?, label: String): Double? = when (value) {
            null -> null
            is Number -> value.toDouble().takeIf { it.isFinite() } ?: throw XlsxFailure.invalid("$label is a finite number")
            else -> throw XlsxFailure.invalid("$label is a number")
        }

        private fun holeSize(value: Any): Int {
            val size = (value as? Number)?.toDouble()
            if (size == null || size != Math.rint(size) || size < 10 || size > 90) {
                throw XlsxFailure.invalid("$CHART.$KEY_HOLE_SIZE is a whole percent from 10 to 90, got $value")
            }
            return size.toInt()
        }

    }

}

/**
 * Where the references of a spec are read (roadmap D248, D251): a workbook in memory caches the points of the cells;
 * the streaming writer does not (its rows are flushed), so its data keep only the references.
 * zh-CN: 规格中的引用从何处读取 (路线图 D248, D251): 内存中的工作簿缓存单元格的数据点; 流式写入器不缓存 (其行已冲刷), 因此其数据只保留引用.
 */
internal class ChartSource(
    private val workbook: Workbook,
    /** The sheet of the chart, the sheet of references without one. zh-CN: 图表所在的工作表, 即不带 sheet 的引用所指的工作表. */
    private val home: Sheet,
    val limits: SheetLimits,
    private val cache: Boolean,
) {

    /** The rightmost column referenced on [home] (1-based, 0 for none), for placing a chart by default (D285). zh-CN: [home] 上被引用的最右列 (1 基, 无则为 0), 用于默认放置 (D285). */
    var rightmost: Int = 0
        private set

    /** The theme of the workbook, for chart colors (Q162). zh-CN: 工作簿的主题, 用于图表颜色 (Q162). */
    val theme: ChartTheme? by lazy { (workbook as? org.apache.poi.xssf.usermodel.XSSFWorkbook)?.let { ChartTheme.of(it) } }

    /** The data at [text] (one row or one column). zh-CN: [text] 处的数据 (一行或一列). */
    fun data(text: String, label: String, kind: Kind): ChartData {
        val ref = ChartRefs.parse(text, label, limits)
        if (ref.range.rowCount > 1 && ref.range.columnCount > 1) {
            throw XlsxFailure.invalid("$label: a series takes one row or one column, \"$text\" is ${ref.range.rowCount} x ${ref.range.columnCount} cells")
        }
        val (sheet, canonical) = ChartRefs.resolve(workbook, home, ref, label)
        if (sheet === home && ref.range.columnCount < limits.maxColumns) rightmost = maxOf(rightmost, ref.range.lastColumn)
        return if (cache) ChartRefs.read(sheet, ref.range, kind).copy(ref = canonical) else ChartData(canonical, emptyList(), if (kind == Kind.NUMBERS) ChartRefs.GENERAL else null)
    }

    /** A series name: a reference to one cell of an existing sheet (D286), else literal text. zh-CN: 系列名: 指向现有工作表单个单元格的引用 (D286), 否则为字面文本. */
    fun name(text: String, label: String): ChartText {
        val ref = ChartRefs.parseOrNull(text, limits)?.takeIf { it.range.rowCount == 1 && it.range.columnCount == 1 }
        val resolved = ref?.let { runCatching { ChartRefs.resolve(workbook, home, it, label) }.getOrNull() } ?: return ChartText(null, text)
        val (sheet, canonical) = resolved
        if (sheet === home) rightmost = maxOf(rightmost, ref.range.lastColumn)
        return ChartText(canonical, if (cache) ChartRefs.text(sheet, ref.range.firstRow, ref.range.firstColumn) else null)
    }

    /**
     * [data] read again as [kind] (a type change turns categories into x values and back); data whose reference does
     * not resolve keep their points, converted.
     * zh-CN: 把 [data] 按 [kind] 重新读取 (类型变化时分类与 x 值互相转换); 引用无法解析的数据保留其数据点并转换.
     */
    fun reread(data: ChartData, kind: Kind): ChartData {
        val ref = data.ref?.let { ChartRefs.parseOrNull(it, limits) }
        val resolved = ref?.let { runCatching { ChartRefs.resolve(workbook, home, it, "") }.getOrNull() }
        if (ref == null || resolved == null) {
            return if (kind == Kind.NUMBERS) data.copy(points = data.numbers(), formatCode = data.formatCode ?: ChartRefs.GENERAL) else data
        }
        return if (cache) ChartRefs.read(resolved.first, ref.range, kind).copy(ref = data.ref) else data.copy(points = emptyList(), formatCode = if (kind == Kind.NUMBERS) ChartRefs.GENERAL else null)
    }

    /**
     * [data] with its points read from the cells when its cache is empty (a Writer chart, D251), else [data].
     * zh-CN: 缓存为空 (Writer 图表, D251) 时从单元格读取数据点的 [data], 否则为 [data].
     */
    fun filled(data: ChartData?, kind: Kind): ChartData? {
        if (data?.ref == null || data.points.isNotEmpty()) return data
        val ref = ChartRefs.parseOrNull(data.ref, limits) ?: return data
        val (sheet, _) = runCatching { ChartRefs.resolve(workbook, home, ref, "") }.getOrNull() ?: return data
        return ChartRefs.read(sheet, ref.range, kind).copy(ref = data.ref)
    }

    /**
     * [name] with its text read from its cell when the file keeps no cache for it (a Writer chart, D290), else [name].
     * zh-CN: 文件没有为其保留缓存 (Writer 图表, D290) 时从单元格读取文本的 [name], 否则为 [name].
     */
    fun filled(name: ChartText?): ChartText? {
        if (name?.ref == null || name.text != null) return name
        val ref = ChartRefs.parseOrNull(name.ref, limits) ?: return name
        val (sheet, _) = runCatching { ChartRefs.resolve(workbook, home, ref, "") }.getOrNull() ?: return name
        return name.copy(text = ChartRefs.text(sheet, ref.range.firstRow, ref.range.firstColumn))
    }

}

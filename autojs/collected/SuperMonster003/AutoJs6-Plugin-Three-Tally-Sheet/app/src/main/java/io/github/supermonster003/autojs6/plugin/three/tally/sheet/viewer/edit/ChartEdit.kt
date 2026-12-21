package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRefs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartStacking
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.ss.formula.SheetNameFormatter
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.roundToInt

/**
 * Inserts a chart on the 0-based [sheet] from the JSON chart spec [spec] (roadmap P8.6, D239); undone from a checkpoint.
 * zh-CN: 按 JSON 图表规格 [spec] 在 0 基工作表 [sheet] 上插入图表 (路线图 P8.6, D239); 经检查点撤销.
 */
internal class ChartAdd(override val sheet: Int, val spec: String) : EditCommand() {

    override val kind get() = ChangeKind.CHARTS

    override fun prepare(editor: BookEditor): Boolean = true

    override fun apply(editor: BookEditor) {
        ChartOps.add(editor, ChartForms.options(sheet, spec, null))
    }

}

/**
 * Changes the chart at 1-based [index] (the drawing order of `getCharts`) by the keys of [spec]; undone from a checkpoint.
 * zh-CN: 按 [spec] 中的键修改 1 基序号 [index] (`getCharts` 的绘制顺序) 处的图表; 经检查点撤销.
 */
internal class ChartUpdate(override val sheet: Int, val index: Int, val spec: String) : EditCommand() {

    override val kind get() = ChangeKind.CHARTS

    override fun prepare(editor: BookEditor): Boolean = true

    override fun apply(editor: BookEditor) {
        ChartOps.update(editor, ChartForms.options(sheet, spec, index))
    }

}

/** Deletes the chart at 1-based [index]; undone from a checkpoint. zh-CN: 删除 1 基序号 [index] 处的图表; 经检查点撤销. */
internal class ChartRemove(override val sheet: Int, val index: Int) : EditCommand() {

    override val kind get() = ChangeKind.CHARTS

    override fun prepare(editor: BookEditor): Boolean = true

    override fun apply(editor: BookEditor) {
        ChartOps.remove(editor, ChartForms.options(sheet, null, index))
    }

}

/**
 * The fields of the chart dialog (roadmap P8.6). [range] is an A1 range, with a sheet when the data is on another sheet;
 * [firstRow] and [firstColumn] say where the series names and the categories (the x values of scatter and bubble) are:
 * by columns the first row holds the names and the first column the categories, by rows the other way round. [from],
 * [width] and [height] are only shown when editing. Text fields stay text so the dialog can show what is wrong.
 * zh-CN: 图表对话框的字段 (路线图 P8.6). [range] 为 A1 区域, 数据在其他工作表时带 sheet; [firstRow] 与 [firstColumn] 指出系列名称与分类
 * (scatter 与 bubble 为 x 值) 所在: 按列时首行为名称, 首列为分类, 按行时相反. [from], [width] 与 [height] 只在编辑时显示. 文本字段保持为文本,
 * 以便对话框指出错误.
 */
internal data class ChartForm(
    val type: String = XlsxContract.CHART_TYPE_COLUMN,
    val title: String = "",
    val range: String = "",
    val byRows: Boolean = false,
    val firstRow: Boolean = true,
    val firstColumn: Boolean = true,
    /** Null for a hidden legend. zh-CN: 隐藏图例时为 null. */
    val legend: String? = XlsxContract.CHART_LEGEND_RIGHT,
    val dataLabels: Boolean = false,
    val stacking: ChartStacking = ChartStacking.NONE,
    val smooth: Boolean = false,
    val from: String = "",
    val width: String = "",
    val height: String = "",
) {

    val xy: Boolean get() = type in ChartModel.XY_TYPES

    val stackable: Boolean get() = type in ChartModel.STACKING_TYPES

    val smoothable: Boolean get() = type == XlsxContract.CHART_TYPE_LINE || type == XlsxContract.CHART_TYPE_SCATTER

    val bubble: Boolean get() = type == XlsxContract.CHART_TYPE_BUBBLE

}

/**
 * How the chart dialog turns its fields into chart specs (roadmap P8.6, D239) and back.
 * zh-CN: 图表对话框如何把字段转为图表规格 (路线图 P8.6, D239), 以及如何由图表还原字段.
 */
internal object ChartForms {

    /** What is wrong with the fields. zh-CN: 字段有什么问题. */
    enum class Problem { RANGE_INVALID, NO_DATA, BUBBLE_PAIRS, TOO_MANY_SERIES, FROM_INVALID, SIZE_INVALID }

    /** One series of a layout: references with their sheet. zh-CN: 布局中的一个系列: 带 sheet 的引用. */
    data class SeriesLayout(val name: String?, val values: String, val size: String?)

    /** The references the data fields give. zh-CN: 数据字段给出的引用. */
    data class Layout(val categories: String?, val series: List<SeriesLayout>)

    /** A layout, or what keeps the fields from giving one. zh-CN: 布局, 或使字段无法给出布局的问题. */
    class Laid(val layout: Layout?, val problem: Problem?)

    /** The types in the order of the dialog; column and bar are one chart drawn two ways. zh-CN: 对话框中的类型顺序; column 与 bar 是同一种图表的两种画法. */
    val TYPES: List<String> = listOf(
        XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_BAR, XlsxContract.CHART_TYPE_LINE, XlsxContract.CHART_TYPE_AREA,
        XlsxContract.CHART_TYPE_PIE, XlsxContract.CHART_TYPE_DOUGHNUT, XlsxContract.CHART_TYPE_SCATTER, XlsxContract.CHART_TYPE_BUBBLE,
        XlsxContract.CHART_TYPE_RADAR,
    )

    val LEGENDS: List<String?> = listOf(
        XlsxContract.CHART_LEGEND_RIGHT, XlsxContract.CHART_LEGEND_TOP, XlsxContract.CHART_LEGEND_BOTTOM, XlsxContract.CHART_LEGEND_LEFT, null,
    )

    /** The most cells a data range takes. zh-CN: 数据区域的单元格数上限. */
    const val MAX_CELLS = 100_000

    /** The columns between the selection and a new chart: one empty column (D285 places it two columns right too). zh-CN: 所选区域与新图表之间空一列 (D285 同样放在右侧两列处). */
    private const val GAP = 2

    /** The options of [ChartOps] for the 0-based [sheet]. zh-CN: 0 基 [sheet] 的 [ChartOps] 选项. */
    fun options(sheet: Int, spec: String?, index: Int?): XlsxOptions {
        val map = HashMap<String, Any?>()
        map[XlsxContract.KEY_SHEET_INDEX] = sheet + 1
        if (spec != null) map[XlsxContract.KEY_CHART] = spec
        if (index != null) map[XlsxContract.KEY_INDEX] = index
        return XlsxOptions(MapValues(map))
    }

    /** The A1 text of [range], with [sheet] when it is not [home]. zh-CN: [range] 的 A1 文本, [sheet] 不是 [home] 时带上 sheet. */
    fun rangeText(sheet: String?, range: CellRange, home: String, limits: SheetLimits): String {
        val a1 = range.toA1(limits)
        return if (sheet == null || sheet.equals(home, ignoreCase = true)) a1 else SheetNameFormatter.format(sheet) + "!" + a1
    }

    /**
     * The fields of a new chart over the 1-based [selection] of [home] (null without one), cut to the used range of
     * [usedRows] x [usedColumns]: a column chart with the names in the first row and the categories in the first
     * column when the range has more than one row and column.
     * zh-CN: 在 [home] 的 1 基所选区域 [selection] (没有时为 null) 上新建图表的字段, 截到 [usedRows] x [usedColumns] 的已用范围: 柱形图, 区域多于一行一列时
     * 首行为名称, 首列为分类.
     */
    fun insert(selection: CellRange?, home: String, usedRows: Int, usedColumns: Int, limits: SheetLimits): ChartForm {
        val range = selection?.let {
            val lastRow = minOf(it.lastRow, maxOf(usedRows, it.firstRow))
            val lastColumn = minOf(it.lastColumn, maxOf(usedColumns, it.firstColumn))
            CellRange(it.firstRow, it.firstColumn, lastRow, lastColumn)
        }
        return ChartForm(
            range = range?.let { rangeText(null, it, home, limits) }.orEmpty(),
            firstRow = range != null && range.rowCount > 1,
            firstColumn = range != null && range.columnCount > 1,
        )
    }

    /** Where a chart over [form] goes: right of its data with one empty column between. zh-CN: [form] 的图表放在哪里: 数据右侧, 中间空一列. */
    fun place(form: ChartForm, home: String, limits: SheetLimits): CellRef {
        val ref = ChartRefs.parseOrNull(form.range, limits)?.takeIf { it.sheet == null || it.sheet.equals(home, ignoreCase = true) }
        val range = ref?.range ?: return CellRef(2, 2)
        val row = if (range.firstRow == 1 && range.lastRow == limits.maxRows) 1 else range.firstRow
        return CellRef(row, minOf(range.lastColumn + GAP, limits.maxColumns))
    }

    /**
     * The references of the data fields of [form] on [home]. [range] may name another sheet; every reference names its
     * sheet, so a chart keeps reading the same cells when it moves.
     * zh-CN: [form] 的数据字段在 [home] 上给出的引用. [range] 可以指向其他工作表; 每个引用都带 sheet, 图表移动后仍读取相同的单元格.
     */
    fun layout(form: ChartForm, home: String, limits: SheetLimits): Laid {
        val ref = ChartRefs.parseOrNull(form.range, limits) ?: return Laid(null, Problem.RANGE_INVALID)
        val r = ref.range
        if (r.rowCount.toLong() * r.columnCount > MAX_CELLS) return Laid(null, Problem.RANGE_INVALID)
        val sheet = ref.sheet ?: home
        fun text(range: CellRange) = ChartRefs.format(sheet, range)
        // Lines run along the series: columns by columns, rows by rows. zh-CN: 线沿系列方向: 按列时为列, 按行时为行.
        val namesLine = if (form.byRows) form.firstColumn else form.firstRow
        val categoriesLine = if (form.byRows) form.firstRow else form.firstColumn
        val across = if (form.byRows) r.firstRow..r.lastRow else r.firstColumn..r.lastColumn
        val along = if (form.byRows) r.firstColumn..r.lastColumn else r.firstRow..r.lastRow
        val dataAlong = (along.first + if (namesLine) 1 else 0)..along.last
        val lines = ((across.first + if (categoriesLine) 1 else 0)..across.last).toList()
        if (dataAlong.isEmpty() || lines.isEmpty()) return Laid(null, Problem.NO_DATA)
        fun line(at: Int): CellRange = if (form.byRows) CellRange(at, dataAlong.first, at, dataAlong.last) else CellRange(dataAlong.first, at, dataAlong.last, at)
        fun name(at: Int): String? = if (!namesLine) null else text(if (form.byRows) CellRange(at, along.first, at, along.first) else CellRange(along.first, at, along.first, at))
        val categories = if (!categoriesLine) null else text(
            if (form.byRows) CellRange(across.first, dataAlong.first, across.first, dataAlong.last) else CellRange(dataAlong.first, across.first, dataAlong.last, across.first),
        )
        val series = if (form.bubble) {
            if (lines.size % 2 != 0) return Laid(null, Problem.BUBBLE_PAIRS)
            lines.chunked(2).map { (values, size) -> SeriesLayout(name(values), text(line(values)), text(line(size))) }
        } else {
            lines.map { SeriesLayout(name(it), text(line(it)), null) }
        }
        if (series.size > XlsxContract.MAX_CHART_SERIES) return Laid(null, Problem.TOO_MANY_SERIES)
        return Laid(Layout(categories, series), null)
    }

    /**
     * The fields of the existing [model] on [home]: [ChartForm.range] is empty when the series do not come from one
     * range the fields can describe (then the data stays as it is unless the user enters a range).
     * zh-CN: 现有图表 [model] 在 [home] 上的字段: 系列不是来自字段能描述的单个区域时 [ChartForm.range] 为空 (此时除非用户填写区域, 数据保持不变).
     */
    fun edit(model: ChartModel, home: String, limits: SheetLimits): ChartForm {
        val anchor = model.anchor
        val base = ChartForm(
            type = model.type.takeIf { it in TYPES } ?: XlsxContract.CHART_TYPE_COLUMN,
            title = model.title.orEmpty(),
            legend = model.legend,
            dataLabels = model.dataLabels,
            stacking = model.stacking,
            smooth = model.series.any { it.smooth },
            from = anchor?.let { CellRef(it.range.firstRow, it.range.firstColumn).toA1() }.orEmpty(),
            width = anchor?.width?.roundToInt()?.toString().orEmpty(),
            height = anchor?.height?.roundToInt()?.toString().orEmpty(),
        )
        return detect(model, base, home, limits) ?: base.copy(range = "", firstRow = false, firstColumn = false)
    }

    /** [base] with the data fields that give the series of [model] again, or null. zh-CN: 能重新得到 [model] 各系列的数据字段 (填入 [base]), 或 null. */
    private fun detect(model: ChartModel, base: ChartForm, home: String, limits: SheetLimits): ChartForm? {
        val series = model.series
        if (series.isEmpty()) return null
        fun parse(text: String?): ChartRef? = text?.let { ChartRefs.parseOrNull(it, limits) }
        val values = series.map { parse(it.values.ref) ?: return null }
        val sizes = if (base.bubble) series.map { parse(it.size?.ref) ?: return null } else emptyList()
        val names = series.map { s ->
            when {
                s.name == null -> null
                s.name.ref == null -> return null
                else -> parse(s.name.ref) ?: return null
            }
        }
        if (names.any { it == null } && names.any { it != null }) return null
        val axes = series.map { s -> (s.categories ?: s.x)?.ref?.let { parse(it) ?: return null } }
        val all = values + sizes + names.filterNotNull() + axes.filterNotNull()
        val sheet = all.first().sheet ?: home
        if (all.any { !(it.sheet ?: home).equals(sheet, ignoreCase = true) }) return null
        val byRows = when {
            values.all { it.range.columnCount == 1 } -> false
            values.all { it.range.rowCount == 1 } -> true
            else -> return null
        }
        val bounds = all.map { it.range }.reduce { a, b ->
            CellRange(minOf(a.firstRow, b.firstRow), minOf(a.firstColumn, b.firstColumn), maxOf(a.lastRow, b.lastRow), maxOf(a.lastColumn, b.lastColumn))
        }
        val namesLine = names.first() != null
        val categoriesLine = axes.first() != null
        val form = base.copy(
            range = rangeText(sheet, bounds, home, limits),
            byRows = byRows,
            firstRow = if (byRows) categoriesLine else namesLine,
            firstColumn = if (byRows) namesLine else categoriesLine,
        )
        val layout = layout(form, home, limits).layout ?: return null
        fun same(a: String?, b: ChartRef?): Boolean {
            if (a == null || b == null) return a == null && b == null
            val ref = parse(a) ?: return false
            return ref.range == b.range && (ref.sheet ?: home).equals(b.sheet ?: home, ignoreCase = true)
        }
        if (layout.series.size != series.size) return null
        for (i in series.indices) {
            val laid = layout.series[i]
            if (!same(laid.values, values[i]) || !same(laid.name, names[i]) || !same(layout.categories, axes[i])) return null
            if (base.bubble && !same(laid.size, sizes[i])) return null
        }
        return form
    }

    /** What is wrong with the anchor fields, or null. zh-CN: 锚点字段的问题, 或 null. */
    fun anchorProblem(form: ChartForm, limits: SheetLimits): Problem? {
        if (runCatching { Ranges.cell(form.from, limits) }.isFailure) return Problem.FROM_INVALID
        if (pixels(form.width) == null || pixels(form.height) == null) return Problem.SIZE_INVALID
        return null
    }

    private fun pixels(text: String): Int? = text.trim().toIntOrNull()?.takeIf { it in 1..ChartSpec.MAX_PIXELS.toInt() }

    /**
     * The spec of a new chart: every field of [form] over [layout], placed at [from] in the default size.
     * zh-CN: 新图表的规格: [form] 的全部字段与 [layout], 以默认尺寸放在 [from].
     */
    fun insertSpec(form: ChartForm, layout: Layout, from: CellRef): String {
        val spec = JSONObject()
        spec.put(ChartSpec.KEY_TYPE, form.type)
        if (form.title.isNotEmpty()) spec.put(ChartSpec.KEY_TITLE, form.title)
        data(spec, layout, clear = false)
        spec.put(ChartSpec.KEY_LEGEND, form.legend ?: false)
        spec.put(ChartSpec.KEY_DATA_LABELS, form.dataLabels)
        if (form.stackable) spec.put(ChartSpec.KEY_STACKED, form.stacking.spec)
        if (form.smoothable && form.smooth) spec.put(ChartSpec.KEY_SMOOTH, true)
        spec.put(
            ChartSpec.KEY_ANCHOR,
            JSONObject().put(ChartSpec.KEY_FROM, from.toA1()).put(ChartSpec.KEY_WIDTH, ChartSpec.DEFAULT_WIDTH.toInt()).put(ChartSpec.KEY_HEIGHT, ChartSpec.DEFAULT_HEIGHT.toInt()),
        )
        return spec.toString()
    }

    /**
     * The spec that changes a chart from [initial] to [form]: only the keys the user changed, so what the dialog cannot
     * show (colors, axes, a combination of plots) stays; [layout] is the data when the data fields changed. Null when
     * nothing changed.
     * zh-CN: 把图表从 [initial] 改为 [form] 的规格: 只包含用户改过的键, 对话框无法显示的内容 (颜色, 坐标轴, 组合图) 保持不变; 数据字段改过时
     * [layout] 为新的数据. 什么都没改时为 null.
     */
    fun updateSpec(initial: ChartForm, form: ChartForm, layout: Layout?): String? {
        val spec = JSONObject()
        if (form.type != initial.type) spec.put(ChartSpec.KEY_TYPE, form.type)
        if (form.title != initial.title) spec.put(ChartSpec.KEY_TITLE, form.title)
        if (layout != null && dataChanged(initial, form)) data(spec, layout, clear = true)
        if (form.legend != initial.legend) spec.put(ChartSpec.KEY_LEGEND, form.legend ?: false)
        if (form.dataLabels != initial.dataLabels) spec.put(ChartSpec.KEY_DATA_LABELS, form.dataLabels)
        if (form.stackable && form.stacking != initial.stacking) spec.put(ChartSpec.KEY_STACKED, form.stacking.spec)
        if (form.smoothable && form.smooth != initial.smooth) spec.put(ChartSpec.KEY_SMOOTH, form.smooth)
        if (form.from != initial.from || form.width != initial.width || form.height != initial.height) {
            spec.put(
                ChartSpec.KEY_ANCHOR,
                JSONObject().put(ChartSpec.KEY_FROM, form.from.trim()).put(ChartSpec.KEY_WIDTH, pixels(form.width)).put(ChartSpec.KEY_HEIGHT, pixels(form.height)),
            )
        }
        return if (spec.length() == 0) null else spec.toString()
    }

    /**
     * Whether the data of [form] has to be written again: a data field changed, or the type moved into or out of
     * bubble (which pairs the lines) with a range entered.
     * zh-CN: 是否需要重写 [form] 的数据: 某个数据字段改过, 或已填区域时类型变为或不再是 bubble (bubble 把线两两配对).
     */
    fun dataChanged(initial: ChartForm, form: ChartForm): Boolean {
        if (form.range.isBlank()) return false
        return form.range.trim() != initial.range.trim() || form.byRows != initial.byRows || form.firstRow != initial.firstRow ||
            form.firstColumn != initial.firstColumn || form.bubble != initial.bubble
    }

    private fun data(spec: JSONObject, layout: Layout, clear: Boolean) {
        when {
            layout.categories != null -> spec.put(ChartSpec.KEY_CATEGORIES, layout.categories)
            clear -> spec.put(ChartSpec.KEY_CATEGORIES, JSONObject.NULL)
        }
        val series = JSONArray()
        for (s in layout.series) {
            val entry = JSONObject().put(ChartSpec.KEY_VALUES, s.values)
            if (s.name != null) entry.put(ChartSpec.KEY_NAME, s.name)
            if (s.size != null) entry.put(ChartSpec.KEY_SIZE, s.size)
            series.put(entry)
        }
        spec.put(ChartSpec.KEY_SERIES, series)
    }

    /**
     * The model [spec] gives on the 0-based [sheet] of [editor] (over the chart at 1-based [index] when editing; [spec]
     * null gives that chart as it is), with its points read from the cells, for the preview; throws what the engine
     * finds wrong.
     * zh-CN: [spec] 在 [editor] 的 0 基工作表 [sheet] 上得到的模型 (编辑时覆盖在 1 基序号 [index] 的图表上; [spec] 为 null 时就是该图表本身),
     * 数据点从单元格读取, 供预览; 抛出引擎发现的错误.
     */
    fun preview(editor: BookEditor, sheet: Int, spec: String?, index: Int?): ChartModel {
        val workbook = editor.workbook as? XSSFWorkbook ?: throw XlsxFailure.unsupported("this workbook holds no charts")
        val target = workbook.getSheetAt(sheet) as XSSFSheet
        val base = index?.let { i -> Charts.read(workbook, target, editor.limits).firstOrNull { it.index == i } ?: throw XlsxFailure.invalid("no chart at index $i") }
        if (spec == null) return base ?: throw XlsxFailure.invalid("a new chart needs its fields")
        return ChartSpec.parse(spec, editor.limits).build(base, ChartSource(workbook, target, editor.limits, cache = true))
    }

}

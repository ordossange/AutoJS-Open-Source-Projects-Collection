package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import com.github.miachm.sods.Borders
import com.github.miachm.sods.Color
import com.github.miachm.sods.ConditionalFormat
import com.github.miachm.sods.OfficeCurrency
import com.github.miachm.sods.OfficePercentage
import com.github.miachm.sods.Sheet
import com.github.miachm.sods.SheetImage
import com.github.miachm.sods.SodsBridge
import com.github.miachm.sods.SpreadSheet
import com.github.miachm.sods.Style
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartRefs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.XNode
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.CfRule
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.ConditionalFormats
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleStyle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Comments
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Images
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.SpreadsheetVersion
import org.apache.poi.ss.formula.SheetNameFormatter
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.ClientAnchor
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.Font
import org.apache.poi.ss.usermodel.FormulaError
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.VerticalAlignment
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.WorkbookUtil
import org.apache.poi.util.Units
import org.apache.poi.xssf.usermodel.XSSFCell
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFClientAnchor
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFDrawing
import org.apache.poi.xssf.usermodel.XSSFFont
import org.apache.poi.xssf.usermodel.XSSFRow
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * The result of an ods import: the XSSF workbook and the warnings (`ODS_LOSSY`, `ODS_FORMULA_KEPT_VALUE`).
 * zh-CN: ods 导入的结果: XSSF 工作簿与警告 (`ODS_LOSSY`, `ODS_FORMULA_KEPT_VALUE`).
 */
class OdsImport(val workbook: XSSFWorkbook, val warnings: List<String>)

/**
 * Converts a SODS [SpreadSheet] into an [XSSFWorkbook] (roadmap P7.1, mapping in D245, losses in D233). Every sheet is
 * read in one pass of [SodsBridge] (the public getters of SODS walk the row list from its start, D273) and only within
 * the used extent [OdsCellCounter] measured, so a styled tail of a sheet costs nothing.
 *
 * - Values: float -> number, date -> date cell (`yyyy-mm-dd`, with `hh:mm:ss` when the time of day is not midnight), time -> `[h]:mm:ss`,
 *   percentage -> `0.00%`, currency -> `#,##0.00`, boolean, string. A formula is converted by [OdsFormula]; when that
 *   fails, or POI refuses the result, the cached value stays and `ODS_FORMULA_KEPT_VALUE` counts the cell.
 * - Styles: bold, italic, underline, strikethrough, font family and size, font color, fill, borders, horizontal and
 *   vertical alignment, wrapping; the default style of a column.
 * - Structure: merges, column widths and row heights, hidden sheets, rows and columns, freeze, tab color, comments,
 *   pictures (PNG and JPEG, other types through the transcoder of [Images]), conditional formats of the forms SODS keeps
 *   (`cell-content()` comparisons, `cell-content-is-between`, `cell-content-is-not-between`, `is-true-formula`). SODS
 *   does not keep the base cell of a condition, so relative references in it count from the top left of its range.
 * - Charts (roadmap P7.6): the chart objects the frames of [OdsCellCounter] point to are read by [OdsChartReader] and
 *   rebuilt by [ChartWriter] at the same place, with the frame's `draw:name` when it is free.
 * - Losses, counted per kind into `ODS_LOSSY`: number formats (SODS reads none; date, time, percentage and currency
 *   cells get the type default), hyperlinks, data validations, named ranges, auto filters, conditional formats of other
 *   forms, pictures that cannot be decoded, charts of classes the model has no type for (stock, surface, gantt) or that
 *   cannot be read, charts rebuilt without some details (3-D, plots after the first, see [OdsChart.details]), other
 *   embedded objects (formulas, OLE objects), cells of groups repeated more than 10,000 times (SODS drops them) and
 *   sheet names Excel does not allow (renamed).
 *
 * zh-CN: 把 SODS 的 [SpreadSheet] 转换为 [XSSFWorkbook] (路线图 P7.1, 映射见 D245, 损失见 D233). 每个工作表经 [SodsBridge] 一次遍历读取
 * (SODS 的公开 getter 每次都从行列表开头查找, D273), 且只读 [OdsCellCounter] 测出的已用范围, 工作表末尾的大片样式不产生开销.
 *
 * - 值: float -> 数字, date -> 日期单元格 (`yyyy-mm-dd`, 时刻不是零点时带 `hh:mm:ss`), time -> `[h]:mm:ss`, percentage -> `0.00%`,
 *   currency -> `#,##0.00`, boolean, string. 公式由 [OdsFormula] 转换; 转换失败或 POI 不接受结果时保留缓存值, 并计入
 *   `ODS_FORMULA_KEPT_VALUE`.
 * - 样式: 粗体, 斜体, 下划线, 删除线, 字体与字号, 字体颜色, 填充, 边框, 水平与垂直对齐, 自动换行; 列的默认样式.
 * - 结构: 合并, 列宽与行高, 隐藏的工作表 / 行 / 列, 冻结, 标签颜色, 批注, 图片 (PNG 与 JPEG, 其他类型经 [Images] 的转码器),
 *   SODS 保留的几种条件格式 (`cell-content()` 比较, `cell-content-is-between`, `cell-content-is-not-between`, `is-true-formula`).
 *   SODS 不保留条件的基准单元格, 条件中的相对引用按其范围左上角计算.
 * - 图表 (路线图 P7.6): [OdsCellCounter] 找到的框所指的图表对象由 [OdsChartReader] 读取, 由 [ChartWriter] 在同一位置重建; 框的
 *   `draw:name` 未被占用时沿用.
 * - 损失按种类计入 `ODS_LOSSY`: 数字格式 (SODS 一概不读; 日期, 时间, 百分比与货币单元格取类型默认格式), 超链接, 数据有效性,
 *   命名区域, 自动筛选, 其他形式的条件格式, 无法解码的图片, 模型没有对应类型 (股价图, 曲面图, 甘特图) 或无法读取的图表, 重建时
 *   缺了部分细节的图表 (三维, 第一个之后的绘图, 见 [OdsChart.details]), 其他嵌入对象 (公式, OLE 对象), 重复超过 10,000 次的组中的
 *   单元格 (SODS 丢弃), Excel 不允许的工作表名 (已改名).
 */
object OdsImporter {

    const val NUMBER_FORMATS = "number formats"
    const val HYPERLINKS = "hyperlinks"
    const val VALIDATIONS = "data validations"
    const val NAMED_RANGES = "named ranges"
    const val AUTO_FILTERS = "auto filters"
    const val CONDITIONAL_FORMATS = "conditional formats"
    const val PICTURES = "pictures"
    const val CHARTS = "charts"
    const val CHART_DETAILS = "chart details"
    const val EMBEDDED_OBJECTS = "embedded objects"
    const val REPEATED_CELLS = "cells in groups repeated over 10000 times"
    const val RENAMED_SHEETS = "renamed sheets"

    /** Kinds in the order `ODS_LOSSY` lists them. zh-CN: `ODS_LOSSY` 列出种类的顺序. */
    val LOSS_KINDS = listOf(
        NUMBER_FORMATS, HYPERLINKS, VALIDATIONS, NAMED_RANGES, AUTO_FILTERS, CONDITIONAL_FORMATS, PICTURES, CHARTS,
        CHART_DETAILS, EMBEDDED_OBJECTS, REPEATED_CELLS, RENAMED_SHEETS,
    )

    /**
     * Converts [spread]; [objects] reads the embedded objects of the package, without it every object frame counts as a
     * lost chart.
     * zh-CN: 转换 [spread]; [objects] 读取包中的嵌入对象, 没有时每个对象框都计为丢失的图表.
     */
    fun import(spread: SpreadSheet, count: OdsCellCount, op: Op? = null, objects: OdsObjects? = null): OdsImport {
        val workbook = XSSFWorkbook()
        try {
            val run = Run(workbook, op)
            val sources = spread.sheets
            val targets = sources.map { run.createSheet(it.name) }
            for ((index, source) in sources.withIndex()) {
                op?.checkCancelled()
                val counted = count.sheets.getOrNull(index)
                run.sheet(source, targets[index], counted?.usedRows ?: source.maxRows, counted?.usedColumns ?: source.maxColumns)
            }
            // After every sheet, since a chart may refer to the cells of a later sheet. zh-CN: 放在所有工作表之后, 因为图表可能引用后面工作表的单元格.
            run.charts(sources, targets, count, objects)
            run.visibility(sources)
            run.loss(NUMBER_FORMATS, count.sheets.sumOf { it.numberFormats })
            run.loss(HYPERLINKS, count.sheets.sumOf { it.links })
            run.loss(VALIDATIONS, count.sheets.sumOf { it.validations })
            run.loss(NAMED_RANGES, count.namedRanges.toLong())
            run.loss(AUTO_FILTERS, count.filters.toLong())
            run.loss(REPEATED_CELLS, count.dropped)
            return OdsImport(workbook, run.warnings())
        } catch (e: Throwable) {
            runCatching { workbook.close() }
            throw e
        }
    }

    /**
     * Adds the sheet [name] to [workbook], renamed when Excel does not allow the name or the workbook holds it already
     * ([renamed] is called then); the streaming reader names its sheets the same way (roadmap P7.4).
     * zh-CN: 把工作表 [name] 加入 [workbook]; Excel 不允许该名称或工作簿中已有同名工作表时改名 (此时调用 [renamed]); 流式读取器以同样方式
     * 命名其工作表 (路线图 P7.4).
     */
    internal fun addSheet(workbook: XSSFWorkbook, name: String, renamed: () -> Unit): XSSFSheet {
        try {
            WorkbookUtil.validateSheetName(name)
            if (workbook.getSheet(name) == null) return workbook.createSheet(name)
        } catch (_: IllegalArgumentException) {
        }
        renamed()
        val base = WorkbookUtil.createSafeSheetName(name, '_').take(27)
        var candidate = base
        var n = 2
        while (workbook.getSheet(candidate) != null) candidate = "$base ($n)".also { n++ }
        return workbook.createSheet(candidate)
    }

    /** The `ODS_LOSSY` warning for [losses] (kinds in [LOSS_KINDS] order), null when nothing was lost. zh-CN: [losses] 的 `ODS_LOSSY` 警告 (种类按 [LOSS_KINDS] 排序), 没有损失时为 null. */
    fun lossy(losses: Map<String, Long>): String? {
        val parts = LOSS_KINDS.mapNotNull { kind -> losses[kind]?.takeIf { it > 0 }?.let { "$kind $it" } } +
            losses.filterKeys { it !in LOSS_KINDS }.filterValues { it > 0 }.map { (kind, n) -> "$kind $n" }
        return if (parts.isEmpty()) null else XlsxWarningCodes.encode(XlsxWarningCodes.ODS_LOSSY, parts.joinToString(", "))
    }

    // ---------------------------------------------------------------- units

    /** Pixels (96 per inch) of an ODF length such as `2.258cm` or `0.3937in`, null when unreadable. zh-CN: ODF 长度的像素数 (每英寸 96), 无法读取时为 null. */
    fun pixels(length: String?): Double? {
        val match = LENGTH.matchEntire(length?.trim() ?: return null) ?: return null
        val value = match.groupValues[1].toDoubleOrNull() ?: return null
        return when (match.groupValues[2].lowercase()) {
            "in" -> value * 96.0
            "cm" -> value / 2.54 * 96.0
            "mm" -> value / 25.4 * 96.0
            "pt" -> value / 72.0 * 96.0
            "pc" -> value / 6.0 * 96.0
            "px", "" -> value
            else -> null
        }
    }

    /** The XSSF column width (characters of the default font) of [millimeters]. zh-CN: [millimeters] 对应的 XSSF 列宽 (默认字体的字符数). */
    fun columnWidth(millimeters: Double): Double = millimeters / 25.4 * 96.0 / Units.DEFAULT_CHARACTER_WIDTH

    /** Points of [millimeters]. zh-CN: [millimeters] 对应的磅数. */
    fun points(millimeters: Double): Double = millimeters / 25.4 * 72.0

    /** The POI border of an ODF border value such as `0.74pt solid #000000`, null for none. zh-CN: ODF 边框值对应的 POI 边框, 无边框时为 null. */
    fun border(value: String?): Pair<BorderStyle, Int?>? {
        value ?: return null
        var width: Double? = null
        var line: String? = null
        var color: Int? = null
        for (token in value.trim().split(SPACES)) {
            when {
                token.startsWith("#") -> color = token.substring(1).toIntOrNull(16)
                token in LINE_STYLES -> line = token
                token == "thin" -> width = 0.75
                token == "medium" -> width = 1.75
                token == "thick" -> width = 2.5
                else -> pixels(token)?.let { width = it * 0.75 }
            }
        }
        val points = width ?: 0.75
        val style = when (line ?: "solid") {
            "none", "hidden" -> return null
            "solid" -> if (points < 1.0) BorderStyle.THIN else if (points < 2.0) BorderStyle.MEDIUM else BorderStyle.THICK
            "dashed", "fine-dashed" -> if (points < 1.0) BorderStyle.DASHED else BorderStyle.MEDIUM_DASHED
            "dotted" -> BorderStyle.DOTTED
            "dash-dot" -> if (points < 1.0) BorderStyle.DASH_DOT else BorderStyle.MEDIUM_DASH_DOT
            "dash-dot-dot" -> if (points < 1.0) BorderStyle.DASH_DOT_DOT else BorderStyle.MEDIUM_DASH_DOT_DOT
            "double", "double-thin" -> BorderStyle.DOUBLE
            else -> BorderStyle.THIN
        }
        if (points <= 0.0) return null
        return style to color
    }

    /**
     * The conditional format rule of a SODS condition, null for a form the import does not map.
     * zh-CN: SODS 条件对应的条件格式规则, 导入不映射的形式为 null.
     */
    internal fun rule(condition: String, apply: Style?): CfRule? {
        var text = condition.trim()
        for (prefix in CONDITION_PREFIXES) {
            if (text.startsWith(prefix)) {
                text = text.substring(prefix.length).trim()
                break
            }
        }
        val style = ruleStyle(apply)
        CELL_CONTENT.matchEntire(text)?.let { match ->
            val operator = OPERATORS[match.groupValues[1]] ?: return null
            val operand = OdsFormula.toExcel(match.groupValues[2].trim()) ?: return null
            return CfRule(ConditionalFormats.CELL_IS, stopIfTrue = true, style = style, operator = operator, formulas = listOf(operand))
        }
        BETWEEN.matchEntire(text)?.let { match ->
            val operands = arguments(match.groupValues[2]) ?: return null
            if (operands.size != 2) return null
            val formulas = operands.map { OdsFormula.toExcel(it.trim()) ?: return null }
            val operator = if (match.groupValues[1].isEmpty()) "between" else "notBetween"
            return CfRule(ConditionalFormats.CELL_IS, stopIfTrue = true, style = style, operator = operator, formulas = formulas)
        }
        TRUE_FORMULA.matchEntire(text)?.let { match ->
            val formula = OdsFormula.toExcel(match.groupValues[1].trim()) ?: return null
            return CfRule(ConditionalFormats.EXPRESSION, stopIfTrue = true, style = style, formulas = listOf(formula))
        }
        return null
    }

    private fun ruleStyle(apply: Style?): RuleStyle {
        apply ?: return RuleStyle()
        return RuleStyle(
            fontColor = apply.fontColor?.let(::rgb),
            bold = if (apply.isBold) true else null,
            italic = if (apply.isItalic) true else null,
            fill = apply.backgroundColor?.let(::rgb),
        )
    }

    /** Splits the arguments of a condition at top-level commas or semicolons. zh-CN: 在顶层逗号或分号处拆分条件的参数. */
    private fun arguments(text: String): List<String>? {
        val parts = mutableListOf<String>()
        var depth = 0
        var start = 0
        var i = 0
        while (i < text.length) {
            when (text[i]) {
                '"' -> {
                    i++
                    while (i < text.length && !(text[i] == '"' && (i + 1 >= text.length || text[i + 1] != '"'))) i += if (text[i] == '"') 2 else 1
                }
                '\'' -> {
                    i++
                    while (i < text.length && text[i] != '\'') i++
                }
                '(', '[', '{' -> depth++
                ')', ']', '}' -> if (--depth < 0) return null
                ',', ';' -> if (depth == 0) {
                    parts += text.substring(start, i)
                    start = i + 1
                }
            }
            i++
        }
        if (depth != 0) return null
        parts += text.substring(start)
        return parts
    }

    private fun rgb(color: Color): Int = (color.red shl 16) or (color.green shl 8) or color.blue

    private val LENGTH = Regex("([-+]?[0-9]*\\.?[0-9]+(?:[eE][-+]?[0-9]+)?)\\s*([a-zA-Z]*)")

    private val SPACES = Regex("\\s+")

    private val LINE_STYLES = setOf("none", "hidden", "solid", "dashed", "fine-dashed", "dotted", "dash-dot", "dash-dot-dot", "double", "double-thin")

    private val CONDITION_PREFIXES = listOf("of:", "oooc:", "msoxl:")

    private val CELL_CONTENT = Regex("cell-content\\(\\)\\s*(<=|>=|!=|<>|=|<|>)\\s*(.+)", RegexOption.DOT_MATCHES_ALL)

    private val BETWEEN = Regex("cell-content-is-(not-)?between\\((.*)\\)", RegexOption.DOT_MATCHES_ALL)

    private val TRUE_FORMULA = Regex("is-true-formula\\((.*)\\)", RegexOption.DOT_MATCHES_ALL)

    private val OPERATORS = mapOf("<" to "lt", "<=" to "le", ">" to "gt", ">=" to "ge", "=" to "eq", "!=" to "ne", "<>" to "ne")

    /** Error values by their text, for formula results (also read by [StreamOdsBook]). zh-CN: 按文本索引的错误值, 用于公式结果 (也供 [StreamOdsBook] 读取). */
    internal val ERROR_TEXTS: Map<String, FormulaError> = FormulaError.values().associateBy { it.string }

    private const val CANCEL_CHECK_CELLS = 4096

    /** Number formats the value types get (D245). zh-CN: 各值类型得到的数字格式 (D245). */
    private enum class NumberKind(val format: String?) {
        GENERAL(null),
        DATE("yyyy-mm-dd"),
        DATE_TIME("yyyy-mm-dd hh:mm:ss"),
        DURATION("[h]:mm:ss"),
        PERCENT("0.00%"),
        CURRENCY("#,##0.00"),
    }

    private data class StyleKey(val style: Style?, val kind: NumberKind)

    private data class FontKey(
        val bold: Boolean,
        val italic: Boolean,
        val underline: Boolean,
        val strike: Boolean,
        val color: Int?,
        val size: Int,
        val family: String?,
    )

    private val DEFAULT_FONT = FontKey(bold = false, italic = false, underline = false, strike = false, color = null, size = -1, family = null)

    /**
     * Rectangles covering the cells of one set of conditions, built from the cells in row order: runs of a row extend
     * the rectangle of the same columns ending on the row above.
     * zh-CN: 覆盖同一组条件的单元格的矩形, 按行序由单元格构建: 一行中的连续段延长上一行结束且列相同的矩形.
     */
    private class RangeBuilder {
        private val done = mutableListOf<CellRange>()
        private val open = HashMap<Long, IntArray>()
        private var runRow = -1
        private var runFirst = -1
        private var runLast = -1

        fun add(row: Int, column: Int) {
            if (row == runRow && column == runLast + 1) {
                runLast = column
                return
            }
            flush()
            runRow = row
            runFirst = column
            runLast = column
        }

        fun finish(): List<CellRange> {
            flush()
            open.forEach { (key, rows) -> done += range(key, rows) }
            open.clear()
            return done.sortedWith(compareBy({ it.firstRow }, { it.firstColumn }))
        }

        private fun flush() {
            if (runRow < 0) return
            val key = (runFirst.toLong() shl 32) or runLast.toLong()
            val rows = open[key]
            if (rows != null && rows[1] == runRow - 1) {
                rows[1] = runRow
            } else {
                if (rows != null) done += range(key, rows)
                open[key] = intArrayOf(runRow, runRow)
            }
            runRow = -1
        }

        private fun range(key: Long, rows: IntArray): CellRange =
            CellRange(rows[0] + 1, (key ushr 32).toInt() + 1, rows[1] + 1, (key and 0xFFFFFFFFL).toInt() + 1)
    }

    private class Run(val workbook: XSSFWorkbook, val op: Op?) {

        private val version = SpreadsheetVersion.EXCEL2007

        private val styles = HashMap<StyleKey, XSSFCellStyle>()

        private val fonts = HashMap<FontKey, XSSFFont>()

        private val formats = workbook.createDataFormat()

        private val losses = LinkedHashMap<String, Long>()

        private var keptFormulas = 0L

        private var firstKept: String? = null

        fun loss(kind: String, count: Long = 1L) {
            if (count > 0) losses[kind] = (losses[kind] ?: 0L) + count
        }

        fun warnings(): List<String> = listOfNotNull(
            lossy(losses),
            firstKept?.let {
                XlsxWarningCodes.encode(XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE, "$keptFormulas formulas could not be converted and keep their cached values, the first at $it")
            },
        )

        fun createSheet(name: String): XSSFSheet = addSheet(workbook, name) { loss(RENAMED_SHEETS) }

        fun sheet(source: Sheet, target: XSSFSheet, rows: Int, columns: Int) {
            columns(source, target)
            rows(source, target, rows)
            val conditions = cells(source, target, minOf(rows, version.maxRows), minOf(columns, version.maxColumns))
            conditionalFormats(target, conditions)
            // A frame holding an embedded object (a chart) also holds its replacement image, which goes with the chart.
            // zh-CN: 含嵌入对象 (图表) 的框同时带有其替代图片, 该图片随图表一起计算.
            source.images.filterNot { it.path?.startsWith(REPLACEMENTS) == true }.forEach { if (!picture(target, it)) loss(PICTURES) }
            val frozenRows = source.frozenRows
            val frozenColumns = source.frozenColumns
            if (frozenRows > 0 || frozenColumns > 0) target.createFreezePane(frozenColumns, frozenRows)
            source.tabColor?.let { target.setTabColor(color(it)) }
        }

        fun visibility(sources: List<Sheet>) {
            val firstVisible = sources.indexOfFirst { !it.isHidden }
            if (firstVisible < 0) return
            workbook.setActiveSheet(firstVisible)
            workbook.firstVisibleTab = firstVisible
            sources.forEachIndexed { index, sheet -> if (sheet.isHidden) workbook.setSheetHidden(index, true) }
        }

        private fun columns(source: Sheet, target: XSSFSheet) {
            val worksheet = target.ctWorksheet
            val cols = if (worksheet.sizeOfColsArray() == 0) worksheet.addNewCols() else worksheet.getColsArray(0)
            SodsBridge.visitColumns(source, minOf(source.maxColumns, version.maxColumns)) { first, count, size, hidden, style ->
                val cellStyle = cellStyle(style, NumberKind.GENERAL)
                if (size == null && !hidden && cellStyle == null) return@visitColumns
                cols.addNewCol().apply {
                    min = (first + 1).toLong()
                    max = (first + count).toLong()
                    width = columnWidth(size ?: DEFAULT_COLUMN_MM)
                    if (size != null) customWidth = true
                    if (hidden) this.hidden = true
                    if (cellStyle != null) this.style = cellStyle.index.toLong()
                }
            }
            if (cols.sizeOfColArray() == 0) worksheet.removeCols(0)
        }

        private fun rows(source: Sheet, target: XSSFSheet, usedRows: Int) {
            // Rows without a height of their own count as well (the null key), so one tall row is not taken as the default.
            // zh-CN: 没有自身行高的行也参与计数 (键为 null), 以免把唯一一个高行当成默认行高.
            val heights = HashMap<Double?, Long>()
            SodsBridge.visitRows(source, usedRows) { _, count, size, _, _ ->
                heights.merge(size, count.toLong(), Long::plus)
            }
            val default = heights.maxByOrNull { it.value }?.key
            if (default != null) target.defaultRowHeightInPoints = points(default).toFloat()
            SodsBridge.visitRows(source, minOf(source.maxRows, version.maxRows)) { first, count, size, hidden, _ ->
                val custom = size != null && (default == null || abs(size - default) > HEIGHT_EPSILON_MM)
                if (!custom && !hidden) return@visitRows
                for (index in first until first + count) {
                    val row = target.getRow(index) ?: target.createRow(index)
                    if (custom) row.heightInPoints = points(size!!).toFloat()
                    if (hidden) row.zeroHeight = true
                }
            }
        }

        private fun cells(source: Sheet, target: XSSFSheet, rows: Int, columns: Int): Map<List<ConditionalFormat>, Pair<Style, RangeBuilder>> {
            val conditions = LinkedHashMap<List<ConditionalFormat>, Pair<Style, RangeBuilder>>()
            var row: XSSFRow? = null
            var visited = 0
            SodsBridge.visitCells(source, rows, columns) { r, c, value, formula, style, annotation, mergeRows, mergeColumns ->
                if (++visited % CANCEL_CHECK_CELLS == 0) op?.checkCancelled()
                val current = row?.takeIf { it.rowNum == r } ?: (target.getRow(r) ?: target.createRow(r)).also { row = it }
                val cell = current.createCell(c)
                cellStyle(style, kind(value))?.let { cell.cellStyle = it }
                if (formula != null) formula(cell, formula, value, target.sheetName) else value(cell, value)
                val text = annotation?.msg
                if (!text.isNullOrEmpty()) Comments.set(target, CellRef(r + 1, c + 1), text, null)
                if (mergeRows > 1 || mergeColumns > 1) {
                    val lastRow = minOf(r + maxOf(mergeRows, 1) - 1, version.lastRowIndex)
                    val lastColumn = minOf(c + maxOf(mergeColumns, 1) - 1, version.lastColumnIndex)
                    target.addMergedRegionUnsafe(CellRangeAddress(r, lastRow, c, lastColumn))
                }
                val list = style?.conditions
                if (!list.isNullOrEmpty()) conditions.getOrPut(ArrayList(list)) { style to RangeBuilder() }.second.add(r, c)
            }
            return conditions
        }

        private fun formula(cell: XSSFCell, formula: String, value: Any?, sheet: String) {
            val excel = OdsFormula.toExcel(formula)
            val converted = excel != null && try {
                cell.cellFormula = excel
                true
            } catch (_: RuntimeException) {
                false
            }
            if (!converted) {
                keptFormulas++
                if (firstKept == null) firstKept = "${SheetNameFormatter.format(sheet)}!${Ranges.columnLetters(cell.columnIndex + 1)}${cell.rowIndex + 1}"
                value(cell, value)
                return
            }
            val error = (value as? String)?.let { ERROR_TEXTS[it] }
            if (error != null) cell.setCellErrorValue(error) else value(cell, value)
        }

        private fun value(cell: XSSFCell, value: Any?) {
            when (value) {
                null -> Unit
                is Double -> if (value.isFinite()) cell.setCellValue(value)
                is Number -> cell.setCellValue(value.toDouble())
                is String -> cell.setCellValue(value)
                is Boolean -> cell.setCellValue(value)
                is LocalDateTime -> cell.setCellValue(value)
                is LocalDate -> cell.setCellValue(value)
                is Duration -> cell.setCellValue(value.seconds / SECONDS_PER_DAY + value.nano / (SECONDS_PER_DAY * 1e9))
                is OfficePercentage -> value.value?.let { cell.setCellValue(it) }
                is OfficeCurrency -> value.value?.let { cell.setCellValue(it) }
                else -> cell.setCellValue(value.toString())
            }
        }

        private fun kind(value: Any?): NumberKind = when (value) {
            is LocalDateTime -> if (value.toLocalTime() == LocalTime.MIDNIGHT) NumberKind.DATE else NumberKind.DATE_TIME
            is LocalDate -> NumberKind.DATE
            is Duration -> NumberKind.DURATION
            is OfficePercentage -> NumberKind.PERCENT
            is OfficeCurrency -> NumberKind.CURRENCY
            else -> NumberKind.GENERAL
        }

        private fun cellStyle(style: Style?, kind: NumberKind): XSSFCellStyle? {
            if (style == null && kind == NumberKind.GENERAL) return null
            return styles.getOrPut(StyleKey(style, kind)) { createStyle(style, kind) }
        }

        private fun createStyle(style: Style?, kind: NumberKind): XSSFCellStyle {
            val target = workbook.createCellStyle()
            kind.format?.let { target.dataFormat = formats.getFormat(it) }
            style ?: return target
            font(style)?.let { target.setFont(it) }
            style.backgroundColor?.let {
                target.setFillForegroundColor(color(it))
                target.fillPattern = FillPatternType.SOLID_FOREGROUND
            }
            style.borders?.let { borders(it, target) }
            when (style.textAligment) {
                Style.TEXT_ALIGMENT.Left -> target.alignment = HorizontalAlignment.LEFT
                Style.TEXT_ALIGMENT.Center -> target.alignment = HorizontalAlignment.CENTER
                Style.TEXT_ALIGMENT.Right -> target.alignment = HorizontalAlignment.RIGHT
                null -> Unit
            }
            when (style.verticalTextAligment) {
                Style.VERTICAL_TEXT_ALIGMENT.Top -> target.verticalAlignment = VerticalAlignment.TOP
                Style.VERTICAL_TEXT_ALIGMENT.Middle -> target.verticalAlignment = VerticalAlignment.CENTER
                Style.VERTICAL_TEXT_ALIGMENT.Bottom -> target.verticalAlignment = VerticalAlignment.BOTTOM
                null -> Unit
            }
            if (style.isWrap) target.wrapText = true
            return target
        }

        private fun font(style: Style): XSSFFont? {
            val key = FontKey(
                style.isBold, style.isItalic, style.isUnderline, style.isLineThrough, style.fontColor?.let(::rgb),
                style.fontSize.takeIf { it > 0 } ?: -1, style.fontFamily?.takeIf { it.isNotBlank() },
            )
            if (key == DEFAULT_FONT) return null
            return fonts.getOrPut(key) {
                workbook.createFont().apply {
                    bold = key.bold
                    italic = key.italic
                    if (key.underline) underline = Font.U_SINGLE
                    strikeout = key.strike
                    style.fontColor?.let { setColor(color(it)) }
                    if (key.size > 0) fontHeightInPoints = key.size.toShort()
                    key.family?.let { fontName = it }
                }
            }
        }

        private fun borders(borders: Borders, target: XSSFCellStyle) {
            fun side(set: Boolean, value: String?): Pair<BorderStyle, Int?>? = if (set) border(value) else null
            val all = if (borders.isBorder) border(borders.borderProperties) else null
            (side(borders.isBorderTop, borders.borderTopProperties) ?: all)?.let { (style, rgb) ->
                target.borderTop = style
                rgb?.let { target.setTopBorderColor(color(it)) }
            }
            (side(borders.isBorderBottom, borders.borderBottomProperties) ?: all)?.let { (style, rgb) ->
                target.borderBottom = style
                rgb?.let { target.setBottomBorderColor(color(it)) }
            }
            (side(borders.isBorderLeft, borders.borderLeftProperties) ?: all)?.let { (style, rgb) ->
                target.borderLeft = style
                rgb?.let { target.setLeftBorderColor(color(it)) }
            }
            (side(borders.isBorderRight, borders.borderRightProperties) ?: all)?.let { (style, rgb) ->
                target.borderRight = style
                rgb?.let { target.setRightBorderColor(color(it)) }
            }
        }

        private fun conditionalFormats(target: XSSFSheet, groups: Map<List<ConditionalFormat>, Pair<Style, RangeBuilder>>) {
            for ((list, entry) in groups) {
                val ranges = entry.second.finish()
                for (condition in list) {
                    val rule = rule(SodsBridge.rawCondition(condition), condition.styleApplied)
                    if (rule == null) {
                        loss(CONDITIONAL_FORMATS)
                        continue
                    }
                    try {
                        ConditionalFormats.add(workbook, target, ranges, rule, "conditional format")
                    } catch (_: XlsxFailure) {
                        loss(CONDITIONAL_FORMATS)
                    } catch (_: RuntimeException) {
                        loss(CONDITIONAL_FORMATS)
                    }
                }
            }
        }

        /**
         * Adds [image] at its cell (x / y count from the top left of the cell) or, for a frame of the sheet, at its
         * position from the top left of the sheet; false when it cannot be decoded.
         * zh-CN: 把 [image] 加在其单元格处 (x / y 从单元格左上角算起), 工作表级的框则按从工作表左上角算起的位置; 无法解码时为 false.
         */
        private fun picture(target: XSSFSheet, image: SheetImage): Boolean {
            val data = image.data ?: return false
            val decoded = try {
                Images.decode(data)
            } catch (_: XlsxFailure) {
                return false
            } catch (_: RuntimeException) {
                return false
            }
            val width = pixels(image.width)?.takeIf { it > 0 } ?: decoded.width.toDouble()
            val height = pixels(image.height)?.takeIf { it > 0 } ?: decoded.height.toDouble()
            val anchor = anchor(target, image.anchorRow, image.anchorColumn, image.x, image.y, width, height)
            val index = workbook.addPicture(decoded.bytes, decoded.type)
            target.createDrawingPatriarch().createPicture(anchor, index)
            return true
        }

        /**
         * The anchor of a frame of [width] x [height] pixels at the cell [row] / [column] (0-based; [x] / [y] count from
         * its top left) or, without a cell, at [x] / [y] from the top left of the sheet.
         * zh-CN: [width] x [height] 像素的框的锚点: 位于单元格 [row] / [column] (0 基; [x] / [y] 从其左上角算起), 没有单元格时位于从工作表
         * 左上角算起的 [x] / [y].
         */
        private fun anchor(target: XSSFSheet, row: Int?, column: Int?, x: String?, y: String?, width: Double, height: Double): XSSFClientAnchor {
            val left = pixels(x)?.coerceAtLeast(0.0) ?: 0.0
            val top = pixels(y)?.coerceAtLeast(0.0) ?: 0.0
            // Hidden columns and rows take no space, so a frame Excel puts in a hidden cell (the one before the visible
            // cell its corner lies on) moves on to that visible cell.
            // zh-CN: 隐藏的行列不占空间, 所以 Excel 放在隐藏单元格 (其角所在可见单元格之前的那个) 里的框会移到该可见单元格.
            val columnOf = { index: Int -> if (target.isColumnHidden(index)) 0.0 else Images.columnPixels(target, index) }
            val rowOf = { index: Int -> if (target.getRow(index)?.zeroHeight == true) 0.0 else Images.rowPixels(target, index) }
            val (column1, dx1) = locate(column ?: 0, left, version.lastColumnIndex, columnOf)
            val (row1, dy1) = locate(row ?: 0, top, version.lastRowIndex, rowOf)
            val (column2, dx2) = locate(column1, dx1 + width, version.lastColumnIndex, columnOf)
            val (row2, dy2) = locate(row1, dy1 + height, version.lastRowIndex, rowOf)
            val anchor = XSSFClientAnchor(emu(dx1), emu(dy1), emu(dx2), emu(dy2), column1, row1, column2, row2)
            anchor.anchorType = ClientAnchor.AnchorType.MOVE_AND_RESIZE
            return anchor
        }

        // ---------------------------------------------------------------- charts (roadmap P7.6)

        /**
         * Rebuilds the objects of the frames [count] found on each sheet: a chart of a mapped class as an XSSF chart
         * (references in the names the sheets got), anything else as a loss.
         * zh-CN: 重建 [count] 在各工作表上找到的框中的对象: 可映射类别的图表重建为 XSSF 图表 (引用使用工作表转换后的名称), 其余计为损失.
         */
        fun charts(sources: List<Sheet>, targets: List<XSSFSheet>, count: OdsCellCount, objects: OdsObjects?) {
            val names = HashMap<String, String>()
            for ((index, source) in sources.withIndex()) names.putIfAbsent(source.name, targets[index].sheetName)
            for ((index, target) in targets.withIndex()) {
                for (frame in count.sheets.getOrNull(index)?.frames.orEmpty()) {
                    op?.checkCancelled()
                    chart(target, frame, objects, names)
                }
            }
        }

        private fun chart(target: XSSFSheet, frame: OdsObjectFrame, objects: OdsObjects?, names: Map<String, String>) {
            if (objects == null) return loss(CHARTS)
            val read = try {
                objects.read(frame.href) { names[it] }
            } catch (_: Exception) {
                return loss(CHARTS)
            }
            when (read.kind) {
                OdsChart.Kind.NOT_CHART -> return loss(EMBEDDED_OBJECTS)
                OdsChart.Kind.UNSUPPORTED -> return loss(CHARTS)
                OdsChart.Kind.CHART -> Unit
            }
            val model = filled(read.model ?: return loss(CHARTS), ChartSource(workbook, target, SheetLimits.XLSX, true))
            val before = Charts.frames(target).size
            try {
                val width = pixels(frame.width)?.takeIf { it > 0 } ?: Charts.DEFAULT_WIDTH
                val height = pixels(frame.height)?.takeIf { it > 0 } ?: Charts.DEFAULT_HEIGHT
                val drawing = target.createDrawingPatriarch()
                val chart = drawing.createChart(anchor(target, frame.anchorRow, frame.anchorColumn, frame.x, frame.y, width, height))
                ChartWriter.write(chart, model, SheetLimits.XLSX)
                name(target, drawing, frame.name)
            } catch (_: Exception) {
                if (Charts.frames(target).size > before) runCatching { Charts.remove(target, before + 1) }
                return loss(CHARTS)
            }
            if (read.details.isNotEmpty()) loss(CHART_DETAILS)
        }

        /** [model] with the points of its references read from the converted cells. zh-CN: 从转换后的单元格读取引用数据点的 [model]. */
        private fun filled(model: ChartModel, source: ChartSource): ChartModel = model.copy(
            groups = model.groups.map { group ->
                group.copy(
                    series = group.series.map { s ->
                        s.copy(
                            values = numbers(source.filled(s.values, ChartRefs.Kind.NUMBERS)) ?: s.values,
                            name = source.filled(s.name),
                            categories = source.filled(s.categories, ChartRefs.Kind.LABELS),
                            x = numbers(source.filled(s.x, ChartRefs.Kind.NUMBERS)),
                            size = numbers(source.filled(s.size, ChartRefs.Kind.NUMBERS)),
                        )
                    },
                )
            },
        )

        /** Literal points of the object's own table as numbers. zh-CN: 对象自带数据表中的字面数据点转为数字. */
        private fun numbers(data: ChartData?): ChartData? =
            if (data == null || data.ref != null) data else data.copy(points = data.numbers(), formatCode = data.formatCode ?: ChartRefs.GENERAL)

        /**
         * Names the frame `createChart` just added: [preferred] (the ods `draw:name`) when no other shape has it, else
         * `Chart N`; the id is the largest one plus 1.
         * zh-CN: 为 `createChart` 刚加入的框命名: 其他形状都没有使用 [preferred] (ods 的 `draw:name`) 时用它, 否则用 `Chart N`; id 为最大值加 1.
         */
        private fun name(target: XSSFSheet, drawing: XSSFDrawing, preferred: String?) {
            val ct = drawing.ctDrawing
            val props = ct.getTwoCellAnchorArray(ct.sizeOfTwoCellAnchorArray() - 1).graphicFrame.nvGraphicFramePr.cNvPr
            val all = ArrayList<XNode>()
            fun collect(node: XNode) {
                if (node.name == "cNvPr") all += node
                node.children.forEach { collect(it) }
            }
            collect(XNode.of(ct))
            val names = all.dropLast(1).mapNotNull { it.attr("name") }.toSet()
            val maxId = all.dropLast(1).mapNotNull { it.attr("id")?.toLongOrNull() }.maxOrNull() ?: 0L
            props.name = preferred?.trim()?.takeIf { it.isNotEmpty() && it !in names } ?: run {
                var n = Charts.frames(target).size
                while ("Chart $n" in names) n++
                "Chart $n"
            }
            props.id = maxId + 1
        }

        private fun locate(start: Int, offset: Double, last: Int, size: (Int) -> Double): Pair<Int, Double> {
            var index = start.coerceIn(0, last)
            var left = offset
            while (index < last && left >= size(index)) {
                left -= size(index)
                index++
            }
            return index to left
        }

        private fun emu(pixels: Double): Int = (pixels * Units.EMU_PER_PIXEL).roundToInt()

        private fun color(color: Color): XSSFColor = color(rgb(color))

        private fun color(rgb: Int): XSSFColor =
            XSSFColor(byteArrayOf((rgb shr 16).toByte(), (rgb shr 8).toByte(), rgb.toByte()), workbook.stylesSource.indexedColors)

    }

    /** The column width LibreOffice gives a column without one (2.258 cm). zh-CN: LibreOffice 对未设宽度的列使用的宽度 (2.258 cm). */
    private const val DEFAULT_COLUMN_MM = 22.58

    private const val HEIGHT_EPSILON_MM = 0.01

    /** The package folder of the images LibreOffice stores for embedded objects. zh-CN: LibreOffice 为嵌入对象保存替代图片的包内目录. */
    private const val REPLACEMENTS = "ObjectReplacements/"

    private const val SECONDS_PER_DAY = 86_400.0

}

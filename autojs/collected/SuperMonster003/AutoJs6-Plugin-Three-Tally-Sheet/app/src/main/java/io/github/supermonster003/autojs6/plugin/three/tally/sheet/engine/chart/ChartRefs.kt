package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.formula.SheetNameFormatter
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DataFormatter
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import java.util.Locale

/** A reference of a chart spec: the sheet it names (null for the sheet of the chart) and its range. zh-CN: 图表规格中的引用: 所指的工作表 (null 表示图表所在的工作表) 与范围. */
internal data class ChartRef(val sheet: String?, val range: CellRange)

/**
 * References of chart series (roadmap D248): parsing `'Sheet 2'!B2:B13`, formatting the absolute form a chart part keeps
 * (`'Sheet 2'!$B$2:$B$13`) and reading the points of the cache from the cells.
 * zh-CN: 图表系列的引用 (路线图 D248): 解析 `'Sheet 2'!B2:B13`, 格式化为图表部件保存的绝对形式 (`'Sheet 2'!$B$2:$B$13`), 并从单元格读取缓存的数据点.
 */
internal object ChartRefs {

    /** General, the format of numbers without their own. zh-CN: General, 没有自己格式的数字所用的格式. */
    const val GENERAL = "General"

    /**
     * Parses [text] (an A1 range with an optional sheet, an optional leading `=`); [label] names the spec field in the
     * `INVALID_ARGUMENT` it throws.
     * zh-CN: 解析 [text] (可带 sheet 与前导 `=` 的 A1 范围); 抛出的 `INVALID_ARGUMENT` 以 [label] 指出规格字段.
     */
    fun parse(text: String, label: String, limits: SheetLimits): ChartRef {
        var body = text.trim().removePrefix("=").trim()
        if (body.isEmpty()) throw XlsxFailure.invalid("$label: the reference is empty")
        var sheet: String? = null
        val bang = body.lastIndexOf('!')
        if (bang >= 0) {
            sheet = sheetName(body.substring(0, bang).trim(), text, label)
            body = body.substring(bang + 1)
        }
        val range = try {
            Ranges.parse(body, limits)
        } catch (e: XlsxFailure) {
            throw XlsxFailure.invalid("$label: ${e.detail ?: "\"$text\" is not a range"}")
        }
        return ChartRef(sheet, range)
    }

    /** [ref] if [text] is a reference, else null (the literal series names of D286). zh-CN: [text] 是引用时为 [ref], 否则为 null (D286 的字面系列名). */
    fun parseOrNull(text: String, limits: SheetLimits): ChartRef? = try {
        parse(text, "", limits)
    } catch (_: XlsxFailure) {
        null
    }

    private fun sheetName(prefix: String, text: String, label: String): String {
        if (!prefix.startsWith("'")) {
            if (prefix.isEmpty() || prefix.any { it == '\'' || it == '!' }) throw XlsxFailure.invalid("$label: \"$text\" has no valid sheet name")
            return prefix
        }
        if (prefix.length < 3 || !prefix.endsWith("'")) throw XlsxFailure.invalid("$label: \"$text\" has an unclosed sheet name")
        val inner = prefix.substring(1, prefix.length - 1)
        val name = StringBuilder()
        var i = 0
        while (i < inner.length) {
            val ch = inner[i]
            if (ch == '\'') {
                if (i + 1 >= inner.length || inner[i + 1] != '\'') throw XlsxFailure.invalid("$label: \"$text\" has an unescaped quote in its sheet name")
                i++
            }
            name.append(ch)
            i++
        }
        return name.toString()
    }

    /** `Sheet!$B$2:$B$13` (`Sheet!$B$1` for one cell), quoting the sheet name as formulas do. zh-CN: 绝对引用, sheet 名按公式规则加引号. */
    fun format(sheet: String, range: CellRange): String {
        val out = StringBuilder(SheetNameFormatter.format(sheet)).append('!')
        absolute(out, range.firstRow, range.firstColumn)
        if (range.firstRow != range.lastRow || range.firstColumn != range.lastColumn) {
            out.append(':')
            absolute(out, range.lastRow, range.lastColumn)
        }
        return out.toString()
    }

    private fun absolute(out: StringBuilder, row: Int, column: Int) {
        out.append('$').append(Ranges.columnLetters(column)).append('$').append(row)
    }

    /** The data of one series dimension, as a cache holds it. zh-CN: 系列某一维的数据, 与缓存的形式相同. */
    enum class Kind {
        /** Numbers (`numRef`): text and blanks are gaps. zh-CN: 数字 (`numRef`): 文本与空白为缺口. */
        NUMBERS,

        /** Category labels: numbers (`numRef`) when every filled cell is a number, else text (`strRef`). zh-CN: 分类标签: 有值的单元格全是数字时为数字 (`numRef`), 否则为文本 (`strRef`). */
        LABELS,
    }

    /**
     * The points of [range] on [sheet] for a cache: a Double per finite number, a String per text (TRUE / FALSE for
     * booleans), null for blanks and errors; the range is cut at the last row of the sheet (a column range) or the
     * last cell of its row (a row range), so a whole column does not make a million points. The format code is that of
     * the first number for numbers, null for text labels.
     * zh-CN: [sheet] 上 [range] 的缓存数据点: 有限数字为 Double, 文本为 String (布尔值为 TRUE / FALSE), 空白与错误为 null; 范围截到工作表的
     * 最后一行 (列方向) 或该行的最后一个单元格 (行方向), 因此整列引用不会产生上百万个点. 格式代码为数字时取第一个数字的格式, 文本标签为 null.
     */
    fun read(sheet: Sheet, range: CellRange, kind: Kind): ChartData {
        val horizontal = range.firstRow == range.lastRow && range.firstColumn != range.lastColumn
        val cells: List<Cell?> = if (horizontal) {
            val row = sheet.getRow(range.firstRow - 1)
            val last = minOf(range.lastColumn, row?.lastCellNum?.toInt()?.coerceAtLeast(0) ?: 0)
            (range.firstColumn..last).map { row?.getCell(it - 1) }
        } else {
            val last = minOf(range.lastRow, sheet.lastRowNum + 1)
            (range.firstRow..last).map { sheet.getRow(it - 1)?.getCell(range.firstColumn - 1) }
        }
        val values = cells.map { value(it) }
        val firstNumber = cells.indices.firstOrNull { values[it] is Double }
        val format = firstNumber?.let { cells[it]?.cellStyle?.dataFormatString } ?: GENERAL
        return when (kind) {
            Kind.NUMBERS -> ChartData(null, values.map { it as? Double }, format)
            Kind.LABELS -> if (firstNumber != null && values.all { it == null || it is Double }) {
                ChartData(null, values, format)
            } else {
                ChartData(null, values.mapIndexed { i, v -> if (v is Double) label(cells[i]!!, v) else v }, null)
            }
        }
    }

    /** The cached text of a single cell (a series name), "" for a blank. zh-CN: 单个单元格的缓存文本 (系列名), 空白为 "". */
    fun text(sheet: Sheet, row: Int, column: Int): String {
        val cell = sheet.getRow(row - 1)?.getCell(column - 1) ?: return ""
        return when (val v = value(cell)) {
            null -> ""
            is Double -> label(cell, v)
            else -> v.toString()
        }
    }

    private fun value(cell: Cell?): Any? {
        cell ?: return null
        val type = if (cell.cellType == CellType.FORMULA) cell.cachedFormulaResultType else cell.cellType
        return when (type) {
            CellType.NUMERIC -> cell.numericCellValue.takeIf { it.isFinite() }
            CellType.STRING -> cell.stringCellValue.takeIf { it.isNotEmpty() }
            CellType.BOOLEAN -> if (cell.booleanCellValue) "TRUE" else "FALSE"
            else -> null
        }
    }

    private fun label(cell: Cell, value: Double): String {
        val style = cell.cellStyle
        return FORMATTER.formatRawCellContents(value, style.dataFormat.toInt(), style.dataFormatString ?: GENERAL)
    }

    private val FORMATTER = DataFormatter(Locale.ROOT)

    /**
     * Resolves [ref] in [workbook]: the sheet ([home] when the reference names none; a name matches without regard to
     * case) and the canonical reference. Throws `INVALID_ARGUMENT` with [label] for a missing sheet.
     * zh-CN: 在 [workbook] 中解析 [ref]: 工作表 (引用不带 sheet 时为 [home]; 名称不区分大小写) 与规范引用. 工作表不存在时以 [label] 抛出 `INVALID_ARGUMENT`.
     */
    fun resolve(workbook: Workbook, home: Sheet, ref: ChartRef, label: String): Pair<Sheet, String> {
        val sheet = if (ref.sheet == null) home else workbook.getSheet(ref.sheet)
            ?: (0 until workbook.numberOfSheets).map { workbook.getSheetAt(it) }.firstOrNull { it.sheetName.equals(ref.sheet, ignoreCase = true) }
            ?: throw XlsxFailure.invalid("$label: there is no sheet \"${ref.sheet}\"")
        return sheet to format(sheet.sheetName, ref.range)
    }

}

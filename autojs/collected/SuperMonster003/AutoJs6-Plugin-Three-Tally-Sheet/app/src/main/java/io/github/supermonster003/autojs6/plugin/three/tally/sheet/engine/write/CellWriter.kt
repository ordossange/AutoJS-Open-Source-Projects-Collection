package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellDates
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleCache
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.formula.FormulaParseException
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.Sheet
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes

/**
 * Puts script values into POI cells (roadmap P2.3): numbers, strings, booleans, dates (`RowDate`, stored as serial
 * numbers of the workbook's date system in the local time zone), `null` (clears the value of an existing cell and keeps
 * its style) and cell objects `{ v, f, style }`. A string starting with `=` is a formula only with `formulas: true`; a
 * formula that does not parse fails with `FORMULA_ERROR`, a string above 32,767 characters or a cell beyond the sheet
 * limits with `LIMIT_EXCEEDED`, both at the cell.
 *
 * Styles (roadmap D36, D55): a written cell starts from its existing style, takes the [Write.style] of the call (a spec,
 * or a registered style id, is overlaid; a style id the cache did not register replaces the style), then the `style` of
 * its cell object; a date then gets [Write.dateFormat] or, when its style has no date format, `yyyy-mm-dd hh:mm:ss`,
 * unless its cell object sets `numFmt`.
 *
 * zh-CN: 把脚本值写入 POI 单元格 (路线图 P2.3): 数字, 字符串, 布尔, 日期 (`RowDate`, 按本地时区存为工作簿日期系统的序列号), `null`
 * (清除已有单元格的值并保留其样式) 与单元格对象 `{ v, f, style }`. 以 `=` 开头的字符串只在 `formulas: true` 时作为公式; 无法解析的
 * 公式报 `FORMULA_ERROR`, 超过 32,767 个字符的字符串或超出工作表上限的单元格报 `LIMIT_EXCEEDED`, 均带单元格位置.
 * 样式 (路线图 D36, D55): 写入的单元格从其已有样式开始, 叠加本次调用的 [Write.style] (规格或已注册的样式 id 按叠加处理; 缓存未注册的
 * 样式 id 直接替换样式), 再叠加其单元格对象的 `style`; 日期随后套用 [Write.dateFormat], 未给出时若样式不是日期格式则套用
 * `yyyy-mm-dd hh:mm:ss`; 单元格对象设置了 `numFmt` 时不再套用日期格式.
 */
class CellWriter(
    val styles: StyleCache,
    private val date1904: Boolean,
    private val limits: SheetLimits,
    /**
     * Parses a formula before it is set, for cells that store formulas without parsing them (SXSSF); throws
     * `FormulaParseException` for a formula that does not parse.
     * zh-CN: 在设置公式之前解析它, 用于不解析就保存公式的单元格 (SXSSF); 无法解析的公式抛出 `FormulaParseException`.
     */
    private val formulaCheck: ((Cell, String) -> Unit)? = null,
) {

    /**
     * The style of a call: a [spec] to overlay, or a style [id]; at most one of them.
     * zh-CN: 一次调用的样式: 要叠加的 [spec], 或样式 [id]; 至多给出其一.
     */
    class Choice(val spec: StyleSpec?, val id: Int?) {

        val isEmpty: Boolean get() = (spec == null || spec.isEmpty) && id == null

        companion object {
            val NONE = Choice(null, null)
        }

    }

    /** Options of one call. zh-CN: 一次调用的选项. */
    class Write(val style: Choice = Choice.NONE, val dateFormat: StyleSpec? = null, val formulas: Boolean = false)

    /** Cells written by this writer. zh-CN: 本写入器写入的单元格数. */
    var cells: Long = 0
        private set

    /** A formula was written, so saving evaluates the workbook. zh-CN: 写入过公式, 保存时需要计算工作簿. */
    var wroteFormulas: Boolean = false

    /**
     * Writes [value] at 1-based [row] / [column] of [sheet]. zh-CN: 在 [sheet] 的 1 基 [row] / [column] 处写入 [value].
     */
    fun write(sheet: Sheet, row: Int, column: Int, value: Any?, write: Write) {
        checkCell(row, column, sheet)
        when (value) {
            is Map<*, *> -> writeObject(sheet, row, column, value, write)
            is List<*> -> throw failure(XlsxFailure.invalid("a cell value cannot be an array"), sheet, row, column)
            else -> writePlain(sheet, row, column, value, write)
        }
    }

    /**
     * `setCells` entry: [value] is literal (a string is never a formula), [formula] is the `f` of the entry, [styleId]
     * replaces or overlays like a call style.
     * zh-CN: `setCells` 的条目: [value] 按字面写入 (字符串不作为公式), [formula] 为条目的 `f`, [styleId] 与调用样式一样替换或叠加.
     */
    fun writeEntry(sheet: Sheet, row: Int, column: Int, value: Any?, formula: String?, styleId: Int?) {
        checkCell(row, column, sheet)
        if (value is Map<*, *> || value is List<*>) {
            throw failure(XlsxFailure.invalid("the 'v' of an entry must be a number, a string, a boolean, a date or null"), sheet, row, column)
        }
        val write = Write(style = if (styleId == null) Choice.NONE else Choice(null, styleId))
        put(sheet, row, column, value, formula, write = write, cellStyle = null)
    }

    /** The header row: plain text without the call style. zh-CN: 表头行: 纯文本, 不套用调用样式. */
    fun writeHeader(sheet: Sheet, row: Int, names: List<String>) {
        names.forEachIndexed { index, name ->
            checkCell(row, index + 1, sheet)
            put(sheet, row, index + 1, name, null, write = Write(), cellStyle = null)
        }
    }

    private fun writePlain(sheet: Sheet, row: Int, column: Int, value: Any?, write: Write) {
        val formula = (value as? String)?.takeIf { write.formulas && it.length > 1 && it[0] == '=' }
        put(sheet, row, column, if (formula != null) null else value, formula, write = write, cellStyle = null)
    }

    private fun writeObject(sheet: Sheet, row: Int, column: Int, value: Map<*, *>, write: Write) {
        val unknown = value.keys.filter { it !in OBJECT_KEYS }
        if (unknown.isNotEmpty()) {
            throw failure(XlsxFailure.invalid("a cell object takes v, f and style; ${unknown.joinToString { "'$it'" }} are unknown"), sheet, row, column)
        }
        val v = value[XlsxContract.FIELD_VALUE]
        if (v is Map<*, *> || v is List<*>) {
            throw failure(XlsxFailure.invalid("the 'v' of a cell object must be a number, a string, a boolean, a date or null"), sheet, row, column)
        }
        val f = when (val raw = value[XlsxContract.FIELD_FORMULA]) {
            null -> null
            is String -> raw
            else -> throw failure(XlsxFailure.invalid("the 'f' of a cell object must be a string"), sheet, row, column)
        }
        val cellStyle = when (val raw = value[XlsxContract.FIELD_STYLE]) {
            null -> null
            is Double -> Choice(null, styleId(raw, sheet, row, column))
            is Map<*, *> -> Choice(withCell(sheet, row, column) { StyleSpec.parse(raw, "style") }, null)
            else -> throw failure(XlsxFailure.invalid("the 'style' of a cell object must be a style id or a style spec"), sheet, row, column)
        }
        put(sheet, row, column, v, f, write = write, cellStyle = cellStyle)
    }

    private fun put(sheet: Sheet, row: Int, column: Int, value: Any?, formula: String?, write: Write, cellStyle: Choice?) {
        val poiRow = sheet.getRow(row - 1)
        val existing = poiRow?.getCell(column - 1)
        val styled = !write.style.isEmpty || cellStyle != null
        if (value == null && formula == null) {
            // null clears an existing cell; a new cell is made only to carry a style.
            // zh-CN: null 清除已有单元格; 只有需要承载样式时才新建单元格.
            if (existing == null && !styled) return
            val cell = existing ?: (poiRow ?: sheet.createRow(row - 1)).createCell(column - 1)
            cell.setBlank()
            restyle(cell, write, cellStyle, date = false)
            cells++
            return
        }
        val cell = existing ?: (poiRow ?: sheet.createRow(row - 1)).createCell(column - 1)
        if (formula != null) {
            val text = formula.removePrefix("=")
            if (text.isBlank()) throw failure(XlsxFailure(XlsxErrorCodes.FORMULA_ERROR, "the formula is empty"), sheet, row, column)
            try {
                // Functions added since Excel 2007 are written as Excel writes them (Q168 / Q211). zh-CN: Excel 2007 起新增的函数按 Excel 的写法写入 (Q168 / Q211).
                val stored = XlsFutureFunctions.prepare(sheet.workbook, text)
                formulaCheck?.invoke(cell, stored)
                cell.setCellFormula(stored)
            } catch (e: FormulaParseException) {
                throw failure(XlsxFailure(XlsxErrorCodes.FORMULA_ERROR, "cannot parse =$text: ${e.message}", e), sheet, row, column)
            } catch (e: IllegalArgumentException) {
                throw failure(XlsxFailure(XlsxErrorCodes.FORMULA_ERROR, "cannot parse =$text: ${e.message}", e), sheet, row, column)
            } catch (e: IllegalStateException) {
                throw failure(XlsxFailure(XlsxErrorCodes.FORMULA_ERROR, "cannot set =$text: ${e.message}", e), sheet, row, column)
            }
            wroteFormulas = true
            // A value next to a formula is its cached result. zh-CN: 与公式一同给出的值是其缓存结果.
            val date = value is RowDate
            if (value != null) setValue(cell, value, sheet, row, column)
            restyle(cell, write, cellStyle, date)
            cells++
            return
        }
        if (cell.cellFormula()) cell.removeFormula()
        setValue(cell, value!!, sheet, row, column)
        restyle(cell, write, cellStyle, date = value is RowDate)
        cells++
    }

    private fun setValue(cell: Cell, value: Any, sheet: Sheet, row: Int, column: Int) {
        when (value) {
            is Double -> cell.setCellValue(value)
            is Number -> cell.setCellValue(value.toDouble())
            is Boolean -> cell.setCellValue(value)
            is String -> {
                if (value.length > MAX_TEXT) {
                    throw failure(XlsxFailure.limitExceeded("a cell holds at most $MAX_TEXT characters, got ${value.length}"), sheet, row, column)
                }
                cell.setCellValue(value)
            }
            is RowDate -> {
                val serial = if (value.epochMillis.isFinite()) CellDates.epochMillisToSerial(Math.round(value.epochMillis), date1904) else null
                if (serial == null || serial < 0.0) {
                    throw failure(XlsxFailure.invalid("the date is outside the ${if (date1904) 1904 else 1900} date system of the workbook"), sheet, row, column)
                }
                cell.setCellValue(serial)
            }
            else -> throw failure(XlsxFailure.invalid("a cell value cannot be ${value.javaClass.simpleName}"), sheet, row, column)
        }
    }

    private fun restyle(cell: Cell, write: Write, cellStyle: Choice?, date: Boolean) {
        if (write.style.isEmpty && cellStyle == null && !date) return
        var style = cell.cellStyle
        style = choose(style, write.style)
        if (cellStyle != null) style = choose(style, cellStyle)
        if (date && cellStyle?.spec?.numFmt == null) {
            val dateFormat = write.dateFormat
            style = when {
                dateFormat != null -> styles.overlay(style, dateFormat)
                styles.isDateStyle(style) -> style
                else -> styles.overlay(style, DEFAULT_DATE)
            }
        }
        if (style !== cell.cellStyle) cell.cellStyle = style
    }

    /**
     * [base] under [choice]: a spec or a registered id is overlaid, an id the cache did not register replaces it.
     * zh-CN: 应用 [choice] 之后的 [base]: 规格或已注册的 id 按叠加处理, 缓存未注册的 id 直接替换.
     */
    fun choose(base: CellStyle, choice: Choice): CellStyle {
        choice.spec?.let { return styles.overlay(base, it) }
        val id = choice.id ?: return base
        val registered = styles.registeredSpec(id) ?: return styles.styleAt(id)
        return styles.overlay(base, registered)
    }

    private fun styleId(raw: Double, sheet: Sheet, row: Int, column: Int): Int {
        if (raw != Math.floor(raw) || raw < 0 || raw > Int.MAX_VALUE) {
            throw failure(XlsxFailure.invalid("a style id must be a whole number of 0 or more, got $raw"), sheet, row, column)
        }
        return withCell(sheet, row, column) { styles.styleAt(raw.toInt()); raw.toInt() }
    }

    private fun checkCell(row: Int, column: Int, sheet: Sheet) {
        if (row < 1 || column < 1) throw failure(XlsxFailure.rangeInvalid("row and column start at 1"), sheet, row.coerceAtLeast(1), column.coerceAtLeast(1))
        if (row > limits.maxRows || column > limits.maxColumns) {
            throw XlsxFailure.limitExceeded("row $row, column $column is beyond the ${limits.maxRows} rows and ${limits.maxColumns} columns of the format")
                .at(sheet.sheetName)
        }
    }

    private inline fun <T> withCell(sheet: Sheet, row: Int, column: Int, block: () -> T): T = try {
        block()
    } catch (e: XlsxFailure) {
        throw failure(e, sheet, row, column)
    }

    private fun failure(e: XlsxFailure, sheet: Sheet, row: Int, column: Int): XlsxFailure =
        if (e.ref != null) e else e.at(sheet.sheetName, CellRef(row, column).toA1())

    private fun Cell.cellFormula(): Boolean = cellType == org.apache.poi.ss.usermodel.CellType.FORMULA

    companion object {

        /** Characters a cell holds (Excel specification). zh-CN: 单元格可容纳的字符数 (Excel 规格). */
        const val MAX_TEXT = 32_767

        const val DEFAULT_DATE_FORMAT = "yyyy-mm-dd hh:mm:ss"

        val DEFAULT_DATE: StyleSpec = StyleSpec.numberFormat(DEFAULT_DATE_FORMAT)

        private val OBJECT_KEYS = setOf(XlsxContract.FIELD_VALUE, XlsxContract.FIELD_FORMULA, XlsxContract.FIELD_STYLE)

        /**
         * The call style of a request: `style` (spec JSON) or `styleId`; both is `INVALID_ARGUMENT`.
         * zh-CN: 请求的调用样式: `style` (规格 JSON) 或 `styleId`; 同时给出报 `INVALID_ARGUMENT`.
         */
        fun choice(styleJson: String?, styleId: Int?): Choice {
            if (styleJson != null && styleId != null) throw XlsxFailure.invalid("give 'style' or 'styleId', not both")
            if (styleJson != null) return Choice(StyleSpec.parse(JsonValues.parse(styleJson, "style"), "style"), null)
            if (styleId != null) return Choice(null, styleId)
            return Choice.NONE
        }

    }

}

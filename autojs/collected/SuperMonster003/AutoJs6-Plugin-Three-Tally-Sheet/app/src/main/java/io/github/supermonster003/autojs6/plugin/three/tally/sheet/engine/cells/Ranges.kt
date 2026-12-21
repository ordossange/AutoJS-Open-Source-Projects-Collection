package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * Sheet size ceilings of a file format (host contract `MAX_ROWS_*` / `MAX_COLUMNS_*`): a range beyond them is
 * "out-of-format" and fails with `RANGE_INVALID`. csv and tsv have no ceiling of their own and are loaded into the
 * xlsx model, so they share the xlsx limits.
 * zh-CN: 一种文件格式的工作表尺寸上限 (宿主契约 `MAX_ROWS_*` / `MAX_COLUMNS_*`): 超出的范围属于 "超出格式", 报
 * `RANGE_INVALID`. csv 与 tsv 自身没有上限, 载入 xlsx 模型, 因此沿用 xlsx 的上限.
 */
data class SheetLimits(val maxRows: Int, val maxColumns: Int) {

    companion object {

        val XLSX = SheetLimits(XlsxContract.MAX_ROWS_XLSX, XlsxContract.MAX_COLUMNS_XLSX)

        val XLS = SheetLimits(XlsxContract.MAX_ROWS_XLS, XlsxContract.MAX_COLUMNS_XLS)

        fun forFormat(format: String?): SheetLimits = if (format == XlsxContract.FORMAT_XLS) XLS else XLSX

    }

}

/** A cell address, 1-based (roadmap D34). zh-CN: 单元格地址, 1 基 (路线图 D34). */
data class CellRef(val row: Int, val column: Int) {

    init {
        require(row >= 1 && column >= 1) { "cell $row, $column is not 1-based" }
    }

    fun toA1(): String = Ranges.columnLetters(column) + row

    override fun toString(): String = toA1()

}

/**
 * A rectangular range with 1-based inclusive corners, normalized so the first corner is the top left one.
 * zh-CN: 矩形范围, 两角 1 基且包含在内, 规范化为第一个角在左上.
 */
data class CellRange(val firstRow: Int, val firstColumn: Int, val lastRow: Int, val lastColumn: Int) {

    init {
        require(firstRow in 1..lastRow && firstColumn in 1..lastColumn) { "range $firstRow, $firstColumn : $lastRow, $lastColumn is not normalized" }
    }

    val rowCount: Int get() = lastRow - firstRow + 1

    val columnCount: Int get() = lastColumn - firstColumn + 1

    val cellCount: Long get() = rowCount.toLong() * columnCount

    val first: CellRef get() = CellRef(firstRow, firstColumn)

    val last: CellRef get() = CellRef(lastRow, lastColumn)

    operator fun contains(cell: CellRef): Boolean = cell.row in firstRow..lastRow && cell.column in firstColumn..lastColumn

    /**
     * A1 text of the range: one cell as `B4`, whole columns as `B:D` and whole rows as `3:5` when the range spans the
     * full height or width of [limits], else `A1:D20`.
     * zh-CN: 范围的 A1 文本: 单个单元格为 `B4`; 占满 [limits] 的整列或整行时为 `B:D` 或 `3:5`; 否则为 `A1:D20`.
     */
    fun toA1(limits: SheetLimits = SheetLimits.XLSX): String {
        val wholeColumns = firstRow == 1 && lastRow == limits.maxRows
        val wholeRows = firstColumn == 1 && lastColumn == limits.maxColumns
        return when {
            wholeColumns && !wholeRows -> Ranges.columnLetters(firstColumn) + ":" + Ranges.columnLetters(lastColumn)
            wholeRows && !wholeColumns -> "$firstRow:$lastRow"
            firstRow == lastRow && firstColumn == lastColumn -> first.toA1()
            else -> first.toA1() + ":" + last.toA1()
        }
    }

    override fun toString(): String = toA1()

    companion object {

        fun of(a: CellRef, b: CellRef) = CellRange(minOf(a.row, b.row), minOf(a.column, b.column), maxOf(a.row, b.row), maxOf(a.column, b.column))

    }

}

/**
 * A1 notation and column letters (host contract "Conventions", roadmap D34). Requests address columns by letters and
 * ranges as `A1:D20`, `B:B` or `3:3`; the plugin also accepts a single cell (`B4`), lower-case letters and the `$`
 * markers of absolute references (`$A$1:$B$2`, as copied from Excel), and normalizes reversed corners. A sheet prefix
 * (`Sheet1!A1`), a mixed form (`A1:B`), a zero or a number beyond [SheetLimits] fails with `RANGE_INVALID`.
 * zh-CN: A1 写法与列字母 (宿主契约 "Conventions", 路线图 D34). 请求用字母表示列, 范围写作 `A1:D20`, `B:B` 或 `3:3`; 插件
 * 另外接受单个单元格 (`B4`), 小写字母和绝对引用的 `$` 标记 (`$A$1:$B$2`, 即从 Excel 复制的写法), 并把颠倒的两角规范化.
 * 带工作表前缀 (`Sheet1!A1`), 混合写法 (`A1:B`), 0 或超出 [SheetLimits] 的数字报 `RANGE_INVALID`.
 */
object Ranges {

    /** Longest column name that still fits an Int (`FXSHRXW` = 2,147,483,647). zh-CN: 不超出 Int 的最长列名. */
    private const val MAX_LETTERS = 7

    private const val MAX_ROW_DIGITS = 10

    /** `A` = 1, `Z` = 26, `AA` = 27, `XFD` = 16,384. zh-CN: 列字母转 1 基列号. */
    fun columnIndex(letters: String, limits: SheetLimits = SheetLimits.XLSX): Int {
        val column = parseLetters(letters) ?: throw XlsxFailure.rangeInvalid("\"$letters\" is not a column name")
        if (column > limits.maxColumns) {
            throw XlsxFailure.rangeInvalid("column $letters is beyond the last column ${columnLetters(limits.maxColumns)} of the format")
        }
        return column
    }

    /** 1 -> `A`, 26 -> `Z`, 27 -> `AA`. zh-CN: 1 基列号转列字母. */
    fun columnLetters(column: Int): String {
        require(column >= 1) { "column $column is not 1-based" }
        val letters = StringBuilder(4)
        var rest = column.toLong()
        while (rest > 0) {
            val digit = ((rest - 1) % 26).toInt()
            letters.append('A' + digit)
            rest = (rest - 1) / 26
        }
        return letters.reverse().toString()
    }

    fun cell(text: String, limits: SheetLimits = SheetLimits.XLSX): CellRef {
        val part = split(text.trim(), text)
        if (part.letters == null || part.digits == null) throw XlsxFailure.rangeInvalid("\"$text\" is not a cell reference")
        return checked(part, limits, text)
    }

    fun parse(text: String, limits: SheetLimits = SheetLimits.XLSX): CellRange {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) throw XlsxFailure.rangeInvalid("the range is empty")
        val colon = trimmed.indexOf(':')
        if (colon < 0) {
            val single = cell(trimmed, limits)
            return CellRange(single.row, single.column, single.row, single.column)
        }
        if (trimmed.indexOf(':', colon + 1) >= 0) throw XlsxFailure.rangeInvalid("\"$text\" has more than one colon")
        val a = split(trimmed.substring(0, colon), text)
        val b = split(trimmed.substring(colon + 1), text)
        return when {
            a.letters != null && a.digits != null && b.letters != null && b.digits != null ->
                CellRange.of(checked(a, limits, text), checked(b, limits, text))
            a.digits == null && b.digits == null -> {
                val first = columnIndex(a.letters!!, limits)
                val last = columnIndex(b.letters!!, limits)
                CellRange(1, minOf(first, last), limits.maxRows, maxOf(first, last))
            }
            a.letters == null && b.letters == null -> {
                val first = row(a.digits!!, limits, text)
                val last = row(b.digits!!, limits, text)
                CellRange(minOf(first, last), 1, maxOf(first, last), limits.maxColumns)
            }
            else -> throw XlsxFailure.rangeInvalid("\"$text\" mixes a cell with a whole row or column")
        }
    }

    /** A1 parts of one corner: column letters, row digits, either may be absent but not both. zh-CN: 一个角的 A1 组成. */
    private class Part(val letters: String?, val digits: String?)

    private fun split(corner: String, text: String): Part {
        var index = 0
        if (index < corner.length && corner[index] == '$') index++
        val lettersStart = index
        while (index < corner.length && corner[index].isAsciiLetter()) index++
        val letters = corner.substring(lettersStart, index).takeIf { it.isNotEmpty() }
        val rowDollar = letters != null && index < corner.length && corner[index] == '$'
        if (rowDollar) index++
        val digitsStart = index
        while (index < corner.length && corner[index] in '0'..'9') index++
        val digits = corner.substring(digitsStart, index).takeIf { it.isNotEmpty() }
        if (index != corner.length || (letters == null && digits == null) || (rowDollar && digits == null)) {
            throw XlsxFailure.rangeInvalid("\"$text\" is not in A1 notation")
        }
        return Part(letters, digits)
    }

    private fun checked(part: Part, limits: SheetLimits, text: String): CellRef =
        CellRef(row(part.digits!!, limits, text), columnIndex(part.letters!!, limits))

    private fun row(digits: String, limits: SheetLimits, text: String): Int {
        if (digits.length > MAX_ROW_DIGITS) throw XlsxFailure.rangeInvalid("row $digits of \"$text\" is beyond the last row ${limits.maxRows} of the format")
        val row = digits.toLong()
        if (row < 1) throw XlsxFailure.rangeInvalid("rows count from 1, \"$text\" has row $digits")
        if (row > limits.maxRows) throw XlsxFailure.rangeInvalid("row $digits of \"$text\" is beyond the last row ${limits.maxRows} of the format")
        return row.toInt()
    }

    private fun parseLetters(letters: String): Int? {
        if (letters.isEmpty() || letters.length > MAX_LETTERS) return null
        var value = 0L
        for (c in letters) {
            if (!c.isAsciiLetter()) return null
            value = value * 26 + (c.uppercaseChar() - 'A' + 1)
        }
        return value.takeIf { it <= Int.MAX_VALUE }?.toInt()
    }

    private fun Char.isAsciiLetter(): Boolean = this in 'A'..'Z' || this in 'a'..'z'

}

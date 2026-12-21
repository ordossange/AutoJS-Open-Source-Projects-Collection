package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellDates
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import org.apache.poi.ss.usermodel.DataFormatter
import org.apache.poi.ss.usermodel.DateUtil
import org.autojs.plugin.xlsx.api.XlsxContract
import java.util.Locale

/**
 * One cell as every reader (POI user model, streaming xlsx, streaming xls, csv) reports it, before the request shapes it
 * (roadmap D6, D35). [type] is one of `XlsxContract.CELL_TYPES`; a formula cell has the type of its cached result and
 * keeps its text in [formula] (blank `z` when the file carries no result). A number becomes a date (`d`) when its
 * number format is a date format and the serial is a valid date ([classifyNumber]).
 * zh-CN: 各读取器 (POI 用户模型, 流式 xlsx, 流式 xls, csv) 报告的单元格, 尚未按请求加工 (路线图 D6, D35). [type] 取自
 * `XlsxContract.CELL_TYPES`; 公式单元格的类型是其缓存结果的类型, 公式文本在 [formula] 中 (文件没有结果时为空白 `z`). 数字格式为
 * 日期格式且序列号是有效日期时, 数字成为日期 (`d`) ([classifyNumber]).
 */
class CellData(
    @JvmField val column: Int,
    @JvmField val type: String,
    @JvmField val number: Double = 0.0,
    /** The string value (`s`), the error text (`e`) or null. zh-CN: 字符串值 (`s`), 错误文本 (`e`) 或 null. */
    @JvmField val string: String? = null,
    @JvmField val formula: String? = null,
    @JvmField val style: Int = 0,
    @JvmField val formatIndex: Int = 0,
    @JvmField val formatString: String? = null,
) {

    val isBlank: Boolean get() = type == XlsxContract.CELL_TYPE_BLANK

    companion object {

        fun number(column: Int, value: Double, formatIndex: Int, formatString: String?, date1904: Boolean, style: Int = 0, formula: String? = null) =
            CellData(column, classifyNumber(value, formatIndex, formatString, date1904), value, null, formula, style, formatIndex, formatString)

        fun string(column: Int, value: String, style: Int = 0, formula: String? = null, formatIndex: Int = 0, formatString: String? = null) =
            CellData(column, XlsxContract.CELL_TYPE_STRING, 0.0, value, formula, style, formatIndex, formatString)

        fun boolean(column: Int, value: Boolean, style: Int = 0, formula: String? = null) =
            CellData(column, XlsxContract.CELL_TYPE_BOOLEAN, if (value) 1.0 else 0.0, null, formula, style)

        fun error(column: Int, text: String, style: Int = 0, formula: String? = null) =
            CellData(column, XlsxContract.CELL_TYPE_ERROR, 0.0, text, formula, style)

        fun blank(column: Int, style: Int = 0, formula: String? = null, formatIndex: Int = 0, formatString: String? = null) =
            CellData(column, XlsxContract.CELL_TYPE_BLANK, 0.0, null, formula, style, formatIndex, formatString)

        fun classifyNumber(value: Double, formatIndex: Int, formatString: String?, date1904: Boolean): String =
            if (formatString != null && value.isFinite() && DateUtil.isADateFormat(formatIndex, formatString) &&
                CellDates.serialToLocalDateTime(value, date1904) != null
            ) XlsxContract.CELL_TYPE_DATE else XlsxContract.CELL_TYPE_NUMBER

    }

}

/** One sheet row with its cells in column order. zh-CN: 一行及其按列排序的单元格. */
class RawRow(@JvmField val row: Int, @JvmField val cells: List<CellData>)

/**
 * The value forms of a cell (roadmap D6, D35): the plain value, the displayed text and the `CellDetail` of `cells`.
 * One instance per read; [DataFormatter] is not thread safe.
 * zh-CN: 单元格的几种取值形式 (路线图 D6, D35): 普通值, 显示文本, `cells` 的 `CellDetail`. 每次读取一个实例; [DataFormatter] 不是
 * 线程安全的.
 */
class CellValues(private val date1904: Boolean, private val trim: Boolean = false) {

    private val formatter by lazy { DataFormatter(Locale.getDefault()) }

    /**
     * The plain value: number, string, boolean, `RowDate`, error text or null. A number that is not finite (a damaged
     * file) answers its text, which a chunk can carry.
     * zh-CN: 普通值: 数字, 字符串, 布尔, `RowDate`, 错误文本或 null. 非有限数字 (损坏的文件) 回答其文本, 以便行块能携带.
     */
    fun value(cell: CellData?): Any? {
        cell ?: return null
        return when (cell.type) {
            XlsxContract.CELL_TYPE_NUMBER -> if (cell.number.isFinite()) cell.number else cell.number.toString()
            XlsxContract.CELL_TYPE_DATE -> CellDates.serialToEpochMillis(cell.number, date1904)?.let { RowDate(it.toDouble()) } ?: cell.number
            XlsxContract.CELL_TYPE_STRING -> cell.string?.let { if (trim) it.trim() else it }
            XlsxContract.CELL_TYPE_BOOLEAN -> cell.number != 0.0
            XlsxContract.CELL_TYPE_ERROR -> cell.string
            else -> null
        }
    }

    /**
     * The displayed text following the number format ([DataFormatter], device locale); a format POI cannot render on
     * Android (conditional sections that reach `java.awt.Color`) falls back to the raw number (roadmap D35).
     * zh-CN: 按数字格式渲染的显示文本 ([DataFormatter], 设备 locale); POI 在 Android 上无法渲染的格式 (触及 `java.awt.Color` 的
     * 条件段) 回落为原始数字 (路线图 D35).
     */
    fun text(cell: CellData?): String {
        cell ?: return ""
        val text = when (cell.type) {
            XlsxContract.CELL_TYPE_NUMBER, XlsxContract.CELL_TYPE_DATE -> formatNumber(cell)
            XlsxContract.CELL_TYPE_STRING -> cell.string.orEmpty()
            XlsxContract.CELL_TYPE_BOOLEAN -> if (cell.number != 0.0) "TRUE" else "FALSE"
            XlsxContract.CELL_TYPE_ERROR -> cell.string.orEmpty()
            else -> ""
        }
        return if (trim) text.trim() else text
    }

    /** `formatted` mode: the text, null for a blank cell. zh-CN: `formatted` 模式: 显示文本, 空白单元格为 null. */
    fun formatted(cell: CellData?): String? = if (cell == null || cell.isBlank) null else text(cell)

    /** `cells` mode. zh-CN: `cells` 模式. */
    fun detail(cell: CellData?, row: Int, column: Int, merged: String? = null, withMerged: Boolean = false): Map<String, Any?> {
        val detail = LinkedHashMap<String, Any?>(8)
        detail[XlsxContract.FIELD_VALUE] = value(cell)
        cell?.formula?.let { detail[XlsxContract.FIELD_FORMULA] = it }
        detail[XlsxContract.FIELD_TYPE] = cell?.type ?: XlsxContract.CELL_TYPE_BLANK
        detail[XlsxContract.FIELD_TEXT] = text(cell)
        detail[XlsxContract.FIELD_STYLE] = cell?.style ?: 0
        detail[XlsxContract.FIELD_REF] = Ranges.columnLetters(column) + row
        if (withMerged && merged != null) detail[XlsxContract.FIELD_MERGED] = merged
        return detail
    }

    private fun formatNumber(cell: CellData): String {
        val value = cell.number
        if (!value.isFinite()) return value.toString()
        val pattern = cell.formatString
        if (pattern == null) return plain(value)
        return try {
            formatter.formatRawCellContents(value, cell.formatIndex, pattern, date1904)
        } catch (_: LinkageError) {
            plain(value)
        } catch (_: RuntimeException) {
            plain(value)
        }
    }

    private fun plain(value: Double): String =
        if (value == Math.floor(value) && Math.abs(value) < 1e15) value.toLong().toString() else value.toString()

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellDates
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFRichTextString
import org.apache.poi.ss.usermodel.DataFormatter
import org.apache.poi.ss.usermodel.RichTextString
import org.apache.poi.xssf.usermodel.XSSFRichTextString
import java.math.BigDecimal

/**
 * Values as text, where a placeholder shares its cell or sheet name with other text: whole numbers without ".0", dates
 * by the `dateFormat` option (by default `yyyy-mm-dd` at midnight, `yyyy-mm-dd hh:mm:ss` otherwise), null as nothing.
 * zh-CN: 占位符与其他文字同处一个单元格或 sheet 名时的值文本: 整数不带 ".0", 日期按 `dateFormat` 选项 (默认午夜为 `yyyy-mm-dd`, 否则为
 * `yyyy-mm-dd hh:mm:ss`), null 为空.
 */
internal class FillText(private val dateFormat: String?, private val date1904: Boolean) {

    private val formatter = DataFormatter()

    /** [value] as text; null for an object or an array, which have no text. zh-CN: [value] 的文本; 对象与数组没有文本, 返回 null. */
    fun of(value: Any?): String? = when (value) {
        null -> ""
        is String -> value
        is Boolean -> value.toString()
        is Number -> number(value.toDouble())
        is RowDate -> date(value)
        is Map<*, *>, is List<*> -> null
        else -> value.toString()
    }

    private fun number(value: Double): String = when {
        value.isNaN() || value.isInfinite() -> value.toString()
        value == Math.floor(value) && Math.abs(value) < 1e15 -> value.toLong().toString()
        else -> BigDecimal.valueOf(value).stripTrailingZeros().toPlainString()
    }

    private fun date(value: RowDate): String {
        val serial = if (value.epochMillis.isFinite()) CellDates.epochMillisToSerial(Math.round(value.epochMillis), date1904) else null
        if (serial == null || serial < 0.0) throw XlsxFailure.invalid("the date is outside the ${if (date1904) 1904 else 1900} date system of the workbook")
        val format = dateFormat ?: if (serial == Math.floor(serial)) DATE else DATE_TIME
        return formatter.formatRawCellContents(serial, -1, format)
    }

    companion object {

        /** The kind of [value] for messages. zh-CN: 用于消息的 [value] 种类. */
        fun kind(value: Any?): String = when (value) {
            null -> "null"
            is String -> "a string"
            is Boolean -> "a boolean"
            is Number -> "a number"
            is RowDate -> "a date"
            is Map<*, *> -> "an object"
            is List<*> -> "an array"
            else -> value.javaClass.simpleName
        }

        const val DATE = "yyyy-mm-dd"

        const val DATE_TIME = "yyyy-mm-dd hh:mm:ss"

    }

}

/**
 * The formatting runs of a rich text cell, so that rendered text keeps the font of the source characters it came from.
 * zh-CN: 富文本单元格的格式段, 使渲染后的文字沿用其来源字符的字体.
 */
internal class SourceRuns private constructor(private val rich: RichTextString, private val starts: IntArray) {

    /** The run holding source character [index], -1 before the first run. zh-CN: 包含源字符 [index] 的格式段, 在第一段之前为 -1. */
    fun runAt(index: Int): Int {
        var low = 0
        var high = starts.size - 1
        var found = -1
        while (low <= high) {
            val mid = (low + high) ushr 1
            if (starts[mid] <= index) {
                found = mid
                low = mid + 1
            } else {
                high = mid - 1
            }
        }
        return found
    }

    /** [text] with the fonts of [spans] (start, end, run). zh-CN: 套用 [spans] (起点, 终点, 格式段) 字体的 [text]. */
    fun build(text: String, spans: List<Triple<Int, Int, Int>>): RichTextString = when (rich) {
        is XSSFRichTextString -> XSSFRichTextString(text).also { out ->
            for ((start, end, run) in spans) {
                if (run < 0 || start >= end) continue
                rich.getFontOfFormattingRun(run)?.let { out.applyFont(start, end, it) }
            }
        }
        is HSSFRichTextString -> HSSFRichTextString(text).also { out ->
            for ((start, end, run) in spans) {
                if (run < 0 || start >= end) continue
                out.applyFont(start, end, rich.getFontOfFormattingRun(run))
            }
        }
        else -> throw IllegalStateException("unknown rich text ${rich.javaClass.name}")
    }

    companion object {

        fun of(rich: RichTextString?): SourceRuns? {
            if (rich == null) return null
            if (rich !is XSSFRichTextString && rich !is HSSFRichTextString) return null
            val n = rich.numFormattingRuns()
            if (n == 0) return null
            return SourceRuns(rich, IntArray(n) { rich.getIndexOfFormattingRun(it) })
        }

    }

}

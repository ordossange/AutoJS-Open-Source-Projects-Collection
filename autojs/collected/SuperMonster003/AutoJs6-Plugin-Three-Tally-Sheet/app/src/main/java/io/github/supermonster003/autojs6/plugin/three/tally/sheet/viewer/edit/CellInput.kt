package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellDates
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.ss.usermodel.FormulaError
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

/**
 * What the text typed into a cell stands for (roadmap P3.2, D137): the viewer's cell editor turns the text into a
 * value the way a spreadsheet application does, so `1,200` is a number with a thousands format and `2026-11-13` a date.
 * zh-CN: 输入单元格的文本代表的值 (路线图 P3.2, D137): 查看器的单元格编辑器像电子表格应用一样把文本转换为值, 例如 `1,200` 是带千位分隔格式的数字,
 * `2026-11-13` 是日期.
 */
internal sealed class CellInput {

    /** An empty cell. zh-CN: 空单元格. */
    data object Blank : CellInput()

    /** A formula, [text] without the leading `=`. zh-CN: 公式, [text] 不含开头的 `=`. */
    data class Formula(val text: String) : CellInput()

    data class Text(val text: String) : CellInput()

    data class Bool(val value: Boolean) : CellInput()

    /** A number, with the number [format] the cell takes on (null keeps the cell's format). zh-CN: 数字, 以及单元格随之采用的数字格式 [format] (null 保留单元格的格式). */
    data class Number(val value: Double, val format: String? = null) : CellInput()

    companion object {

        private val PLAIN = Regex("[+-]?([0-9]+([.][0-9]*)?|[.][0-9]+)([eE][+-]?[0-9]+)?")

        private val GROUPED = Regex("[+-]?[0-9]{1,3}(,[0-9]{3})+([.][0-9]+)?")

        private val DATE = Regex("([0-9]{4})[-/]([0-9]{1,2})[-/]([0-9]{1,2})(?:[ T]([0-9]{1,2}):([0-9]{2})(?::([0-9]{2}))?)?")

        private val TIME = Regex("([0-9]{1,2}):([0-9]{2})(?::([0-9]{2}))?")

        private const val TEXT_FORMAT = "@"

        /**
         * The value of [text] typed into a cell. [csv]: the target is a csv or tsv file, whose fields keep their text
         * unless it reads back as the same number. [format] is the number format of the cell and [dated] tells it is a
         * date or time format, which typed dates keep.
         * zh-CN: 输入单元格的 [text] 对应的值. [csv]: 目标是 csv 或 tsv 文件, 字段保持原文, 只有能原样读回的数字才作为数字. [format] 是单元格的数字格式,
         * [dated] 表示它是日期或时间格式, 输入日期时保留该格式.
         */
        fun parse(text: String, csv: Boolean, format: String? = null, dated: Boolean = false, date1904: Boolean = false): CellInput {
            if (text.isEmpty()) return Blank
            if (text.length > 1 && text[0] == '=') return Formula(text.substring(1))
            if (csv) {
                val number = CsvText.number(text)
                return if (number != null && Saver.plain(number) == text) Number(number) else Text(text)
            }
            if (text[0] == '\'') return Text(text.substring(1))
            if (format == TEXT_FORMAT) return Text(text)
            val trimmed = text.trim()
            if (trimmed.equals("TRUE", ignoreCase = true)) return Bool(true)
            if (trimmed.equals("FALSE", ignoreCase = true)) return Bool(false)
            val general = format == null || format.equals("General", ignoreCase = true)
            number(trimmed)?.let { return Number(it, null) }
            if (GROUPED.matches(trimmed)) {
                val value = number(trimmed.replace(",", "")) ?: return Text(text)
                return Number(value, if (general) (if (trimmed.contains('.')) "#,##0.00" else "#,##0") else null)
            }
            if (trimmed.length > 1 && trimmed.endsWith('%')) {
                val body = trimmed.dropLast(1).trim()
                val value = number(body) ?: number(body.replace(",", "").takeIf { GROUPED.matches(body) } ?: "")
                if (value != null) {
                    val percent = BigDecimal.valueOf(value).movePointLeft(2).toDouble()
                    return Number(percent, if (general) (if (body.contains('.')) "0.00%" else "0%") else null)
                }
            }
            DATE.matchEntire(trimmed)?.let { match ->
                val serial = dateSerial(match, date1904) ?: return Text(text)
                val hasTime = match.groupValues[4].isNotEmpty()
                val seconds = match.groupValues[6].isNotEmpty()
                val target = when {
                    dated -> null
                    !hasTime -> "yyyy-mm-dd"
                    seconds -> "yyyy-mm-dd hh:mm:ss"
                    else -> "yyyy-mm-dd hh:mm"
                }
                return Number(serial, target)
            }
            TIME.matchEntire(trimmed)?.let { match ->
                val hours = match.groupValues[1].toInt()
                val minutes = match.groupValues[2].toInt()
                val secs = match.groupValues[3].takeIf { it.isNotEmpty() }?.toInt() ?: 0
                if (hours > 23 || minutes > 59 || secs > 59) return Text(text)
                val fraction = (hours * 3600 + minutes * 60 + secs) / 86_400.0
                return Number(fraction, if (dated) null else if (match.groupValues[3].isNotEmpty()) "hh:mm:ss" else "hh:mm")
            }
            return Text(text)
        }

        private fun number(text: String): Double? {
            if (!PLAIN.matches(text)) return null
            val value = text.toDoubleOrNull() ?: return null
            return value.takeIf { it.isFinite() }
        }

        private fun dateSerial(match: MatchResult, date1904: Boolean): Double? {
            val values = match.groupValues
            return try {
                val date = LocalDate.of(values[1].toInt(), values[2].toInt(), values[3].toInt())
                val time = if (values[4].isEmpty()) LocalTime.MIDNIGHT else LocalTime.of(values[4].toInt(), values[5].toInt(), values[6].takeIf { it.isNotEmpty() }?.toInt() ?: 0)
                CellDates.localDateTimeToSerial(LocalDateTime.of(date, time), date1904)
            } catch (_: java.time.DateTimeException) {
                null
            }
        }

        private val DATE_TEXT: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

        private val DATE_TIME_TEXT: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

        private val TIME_TEXT: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")

        /**
         * The text the editor starts with for [cell]: a formula with its `=`, a date as `yyyy-MM-dd` (with the time
         * when it has one), a percentage with `%`, a number in plain notation; [parse] turns it back into the same value.
         * zh-CN: 编辑 [cell] 时的初始文本: 公式带 `=`, 日期为 `yyyy-MM-dd` (有时间时带时间), 百分比带 `%`, 数字为普通写法; [parse] 能把它还原为同一个值.
         */
        fun editText(cell: Cell?, date1904: Boolean): String {
            cell ?: return ""
            return when (cell.cellType) {
                CellType.FORMULA -> "=" + cell.cellFormula
                CellType.NUMERIC -> numberText(cell, date1904)
                CellType.BOOLEAN -> if (cell.booleanCellValue) "TRUE" else "FALSE"
                CellType.STRING -> cell.stringCellValue
                CellType.ERROR -> FormulaError.forInt(cell.errorCellValue).string
                else -> ""
            }
        }

        private fun numberText(cell: Cell, date1904: Boolean): String {
            val value = cell.numericCellValue
            val style = cell.cellStyle
            val format = style.dataFormatString
            if (DateUtil.isADateFormat(style.dataFormat.toInt() and 0xFFFF, format) && value >= 0.0) {
                val local = CellDates.serialToLocalDateTime(value, date1904)
                if (local != null) {
                    return when {
                        value < 1.0 -> local.toLocalTime().withNano(0).format(TIME_TEXT)
                        local.toLocalTime() == LocalTime.MIDNIGHT -> local.toLocalDate().format(DATE_TEXT)
                        else -> local.withNano(0).format(DATE_TIME_TEXT)
                    }
                }
            }
            if (format != null && format.contains('%') && !format.contains('"')) {
                return Saver.plain(BigDecimal.valueOf(value).movePointRight(2).toDouble()) + "%"
            }
            return Saver.plain(value)
        }

    }

}

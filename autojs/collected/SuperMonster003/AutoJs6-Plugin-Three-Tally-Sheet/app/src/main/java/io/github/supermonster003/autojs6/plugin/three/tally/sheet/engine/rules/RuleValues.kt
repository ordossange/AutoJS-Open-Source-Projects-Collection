package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellDates
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFEvaluationWorkbook
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.FormulaParseException
import org.apache.poi.ss.formula.FormulaParser
import org.apache.poi.ss.formula.FormulaParsingWorkbook
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFEvaluationWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

/**
 * The values inside rules (roadmap P2.5, D84): every operand ends up as formula text without the leading `=`, the way
 * both file formats store it.
 *
 * - An operand (`value`, `value2`, `min`, `max`): a number, a Boolean, a date ([RowDate]), a formula as a String starting
 *   with `=`, or any other String as text (`"text"` in the formula). Read back as the same shapes: a number, a Boolean,
 *   a String for a text literal and `'=' + formula` for anything else.
 * - A formula member (`formula` of `expression`, `custom` and a `list` range): the formula with or without `=`, read back
 *   without it, as in appendix B.7 (`'Sheet2!$A$1:$A$9'`).
 * - The operands of a `date` validation also take `'yyyy-mm-dd'` (or `'yyyy-mm-ddTHH:mm[:ss]'`) and a serial number, and
 *   read back as `'yyyy-mm-dd'`; those of a `time` validation take `'HH:mm[:ss]'` and a day fraction and read back as
 *   `'HH:mm:ss'`.
 *
 * Formulas are parsed before anything changes, so a formula the file could not hold fails with `INVALID_ARGUMENT`
 * instead of producing a workbook Excel repairs.
 * zh-CN: 规则内部的值 (路线图 P2.5, D84): 每个操作数最终都是不带前导 `=` 的公式文本, 与两种文件格式的存储方式一致.
 * - 操作数 (`value`, `value2`, `min`, `max`): 数字, 布尔值, 日期 ([RowDate]), 以 `=` 开头的字符串表示公式, 其他字符串作为文本 (公式中
 *   的 `"text"`). 读回为同样的形态: 数字, 布尔值, 文本字面量为字符串, 其余为 `'=' + 公式`.
 * - 公式成员 (`expression` 与 `custom` 的 `formula`, `list` 的范围): 带不带 `=` 均可, 读回时不带, 与附录 B.7 一致 (`'Sheet2!$A$1:$A$9'`).
 * - `date` 有效性的操作数还接受 `'yyyy-mm-dd'` (或 `'yyyy-mm-ddTHH:mm[:ss]'`) 与序列号, 读回为 `'yyyy-mm-dd'`; `time` 有效性的操作数
 *   接受 `'HH:mm[:ss]'` 与一天中的小数, 读回为 `'HH:mm:ss'`.
 * 公式在任何改动之前先解析, 文件无法容纳的公式报 `INVALID_ARGUMENT`, 而不是生成需要 Excel 修复的工作簿.
 */
internal object RuleValues {

    /** Longest formula text Excel keeps (8,192 characters). zh-CN: Excel 保留的最长公式文本 (8,192 个字符). */
    const val MAX_FORMULA = 8192

    /** Longest text literal of a formula (255 characters). zh-CN: 公式中文本字面量的最大长度 (255 个字符). */
    const val MAX_TEXT = 255

    private val NUMBER = Regex("-?(\\d+\\.?\\d*|\\.\\d+)([eE][-+]?\\d+)?")

    private val TEXT = Regex("\"((?:[^\"]|\"\")*)\"")

    private val TIME_TEXT: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")

    private val DATE_TEXT: DateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE

    private val DATE_TIME_TEXT: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")

    /** `10`, `-2.5`, `0.001`: integral numbers without a fraction, no exponent. zh-CN: 整数不带小数部分, 不用指数. */
    fun numberText(value: Double): String =
        if (value == Math.floor(value) && Math.abs(value) < 1e15) value.toLong().toString() else BigDecimal.valueOf(value).toPlainString()

    /** Formula text of an operand. zh-CN: 操作数的公式文本. */
    fun operand(value: Any, label: String, date1904: Boolean): String = when (value) {
        is Boolean -> if (value) "TRUE" else "FALSE"
        is Number -> numberText(RuleArgs.number(value, label))
        is RowDate -> numberText(serial(value, label, date1904))
        is String -> if (value.startsWith("=")) formula(value, label) else text(value, label)
        else -> throw XlsxFailure.invalid("$label must be a number, a Boolean, a date, a String or a formula '=...', not ${RuleArgs.describe(value)}")
    }

    /** An operand read back from its formula text. zh-CN: 由公式文本读回的操作数. */
    fun operandValue(formula: String): Any {
        val text = formula.trim()
        if (NUMBER.matches(text)) return text.toDouble()
        TEXT.matchEntire(text)?.let { return it.groupValues[1].replace("\"\"", "\"") }
        if (text.equals("TRUE", ignoreCase = true)) return true
        if (text.equals("FALSE", ignoreCase = true)) return false
        return "=$text"
    }

    /** A formula member: the text without the leading `=`. zh-CN: 公式成员: 去掉前导 `=` 的文本. */
    fun formula(value: Any, label: String): String {
        val text = RuleArgs.string(value, label).trim().removePrefix("=").trim()
        if (text.isEmpty()) throw XlsxFailure.invalid("$label is an empty formula")
        if (text.length > MAX_FORMULA) throw XlsxFailure.invalid("$label has more than $MAX_FORMULA characters")
        return text
    }

    /** A text literal of a formula, quotes doubled. zh-CN: 公式中的文本字面量, 引号成对转义. */
    fun text(value: String, label: String): String {
        if (value.length > MAX_TEXT) throw XlsxFailure.invalid("$label has more than $MAX_TEXT characters; a longer text goes in a cell the rule refers to")
        return "\"" + value.replace("\"", "\"\"") + "\""
    }

    /**
     * Parses [formula] for the sheet at [sheetIndex] the way the file stores it, so a typo fails here.
     * zh-CN: 按文件的存储方式为 [sheetIndex] 处的工作表解析 [formula], 写错时在此报错.
     */
    fun check(workbook: Workbook, sheetIndex: Int, formula: String, type: FormulaType, label: String) {
        try {
            FormulaParser.parse(formula, parsing(workbook), type, sheetIndex)
        } catch (e: FormulaParseException) {
            throw XlsxFailure.invalid("$label \"$formula\" is not a formula the file can hold: ${e.message}")
        } catch (e: IllegalArgumentException) {
            throw XlsxFailure.invalid("$label \"$formula\" is not a formula the file can hold: ${e.message}")
        } catch (e: IllegalStateException) {
            throw XlsxFailure.invalid("$label \"$formula\" is not a formula the file can hold: ${e.message}")
        }
    }

    private fun parsing(workbook: Workbook): FormulaParsingWorkbook = when (workbook) {
        is XSSFWorkbook -> XSSFEvaluationWorkbook.create(workbook)
        is HSSFWorkbook -> HSSFEvaluationWorkbook.create(workbook)
        else -> throw XlsxFailure.unsupported("rules need an xlsx or xls workbook, not ${workbook.javaClass.simpleName}")
    }

    /** Formula text of a `date` operand. zh-CN: `date` 操作数的公式文本. */
    fun dateOperand(value: Any, label: String, date1904: Boolean): String = when (value) {
        is RowDate -> numberText(serial(value, label, date1904))
        is Number -> numberText(RuleArgs.number(value, label))
        is String -> when {
            value.startsWith("=") -> formula(value, label)
            else -> numberText(dateSerial(value, label, date1904))
        }
        else -> throw XlsxFailure.invalid("$label must be a date, 'yyyy-mm-dd', a serial number or a formula '=...', not ${RuleArgs.describe(value)}")
    }

    /** Formula text of a `time` operand. zh-CN: `time` 操作数的公式文本. */
    fun timeOperand(value: Any, label: String, date1904: Boolean): String = when (value) {
        is RowDate -> numberText(fraction(serial(value, label, date1904)))
        is Number -> {
            val number = RuleArgs.number(value, label)
            if (number < 0.0 || number >= 1.0) throw XlsxFailure.invalid("$label ${numberText(number)} must be a day fraction from 0 to below 1")
            numberText(number)
        }
        is String -> when {
            value.startsWith("=") -> formula(value, label)
            else -> numberText(timeFraction(value, label))
        }
        else -> throw XlsxFailure.invalid("$label must be 'HH:mm[:ss]', a day fraction or a formula '=...', not ${RuleArgs.describe(value)}")
    }

    /** A `date` operand read back. zh-CN: 读回的 `date` 操作数. */
    fun dateValue(formula: String, date1904: Boolean): Any {
        val text = formula.trim()
        if (!NUMBER.matches(text)) return "=$text"
        val dateTime = CellDates.serialToLocalDateTime(text.toDouble(), date1904) ?: return text.toDouble()
        return if (dateTime.toLocalTime() == LocalTime.MIDNIGHT) dateTime.format(DATE_TEXT) else dateTime.format(DATE_TIME_TEXT)
    }

    /** A `time` operand read back. zh-CN: 读回的 `time` 操作数. */
    fun timeValue(formula: String): Any {
        val text = formula.trim()
        if (!NUMBER.matches(text)) return "=$text"
        val number = text.toDouble()
        if (number < 0.0 || number >= 1.0) return number
        val seconds = Math.round(number * SECONDS_PER_DAY).coerceAtMost(SECONDS_PER_DAY - 1)
        return LocalTime.ofSecondOfDay(seconds).format(TIME_TEXT)
    }

    private fun serial(value: RowDate, label: String, date1904: Boolean): Double =
        CellDates.epochMillisToSerial(value.epochMillis.toLong(), date1904) ?: throw XlsxFailure.invalid("$label is a date outside the range of the file")

    private fun dateSerial(text: String, label: String, date1904: Boolean): Double {
        val dateTime = try {
            if (text.contains('T')) LocalDateTime.parse(text) else LocalDate.parse(text).atStartOfDay()
        } catch (e: DateTimeParseException) {
            throw XlsxFailure.invalid("$label \"$text\" is not a date 'yyyy-mm-dd' or 'yyyy-mm-ddTHH:mm[:ss]'")
        }
        return CellDates.localDateTimeToSerial(dateTime, date1904) ?: throw XlsxFailure.invalid("$label \"$text\" is a date outside the range of the file")
    }

    private fun timeFraction(text: String, label: String): Double {
        val time = try {
            LocalTime.parse(text)
        } catch (e: DateTimeParseException) {
            throw XlsxFailure.invalid("$label \"$text\" is not a time 'HH:mm' or 'HH:mm:ss'")
        }
        return time.toSecondOfDay().toDouble() / SECONDS_PER_DAY
    }

    private fun fraction(serial: Double): Double = serial - Math.floor(serial)

    private const val SECONDS_PER_DAY = 86_400L

}

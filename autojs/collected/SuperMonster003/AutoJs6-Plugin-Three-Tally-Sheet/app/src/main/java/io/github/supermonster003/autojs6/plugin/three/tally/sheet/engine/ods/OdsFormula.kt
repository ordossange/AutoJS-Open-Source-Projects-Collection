package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import org.apache.poi.ss.formula.SheetNameFormatter
import java.util.Locale

/**
 * Converts formulas between OpenFormula (ODF 1.2, the `of:=` text of `table:formula`) and the Excel A1 syntax POI
 * parses (roadmap P7.1, D245). References: `[.A1]` <-> `A1`, `[.A1:.B2]` <-> `A1:B2`, `[$Sheet.A1]` and the Excel
 * flavour `[Sheet.A1]` <-> `Sheet!A1`, `[$'My Sheet'.A1]` <-> `'My Sheet'!A1`, whole columns and rows, and ranges over
 * several sheets. Separators: `;` <-> `,` between arguments and array columns, `|` <-> `;` between array rows. Functions
 * whose names differ ([COM_MICROSOFT], [LEGACY], [RENAMED]) are renamed, and functions Excel stores with the `_xlfn.`
 * prefix get it on the way to Excel. A formula that cannot be converted (external files, reference unions, functions
 * only LibreOffice knows, defined names and table references that the ods side cannot hold) gives null, and the caller
 * keeps the cached value (`ODS_FORMULA_KEPT_VALUE`).
 *
 * zh-CN: 在 OpenFormula (ODF 1.2, `table:formula` 的 `of:=` 文本) 与 POI 解析的 Excel A1 语法之间转换公式 (路线图 P7.1, D245).
 * 引用: `[.A1]` <-> `A1`, `[.A1:.B2]` <-> `A1:B2`, `[$Sheet.A1]` 与 Excel 口味的 `[Sheet.A1]` <-> `Sheet!A1`, `[$'My Sheet'.A1]` <->
 * `'My Sheet'!A1`, 整列整行, 以及跨多个工作表的范围. 分隔符: 参数与数组列之间 `;` <-> `,`, 数组行之间 `|` <-> `;`. 名字不同的函数
 * ([COM_MICROSOFT], [LEGACY], [RENAMED]) 改名, Excel 以 `_xlfn.` 前缀保存的函数在转到 Excel 时加上前缀. 转不了的公式 (外部文件,
 * 引用并集, 只有 LibreOffice 认识的函数, ods 一侧容纳不了的定义名称与表格引用) 返回 null, 由调用方保留缓存值
 * (`ODS_FORMULA_KEPT_VALUE`).
 */
object OdsFormula {

    /** The prefix the exporter writes (roadmap D264 as amended by D274). zh-CN: 导出器写出的前缀 (路线图 D264, 由 D274 修订). */
    const val PREFIX = "of:="

    private const val XLFN = "_xlfn."

    private const val XLWS = "_xlws."

    private const val MICROSOFT = "COM.MICROSOFT."

    private const val LEGACY_PREFIX = "LEGACY."

    /** Excel functions OpenFormula writes as `COM.MICROSOFT.<name>`. zh-CN: OpenFormula 写成 `COM.MICROSOFT.<名字>` 的 Excel 函数. */
    private val COM_MICROSOFT = setOf(
        "AGGREGATE", "BAHTTEXT", "BETA.DIST", "BETA.INV", "BINOM.DIST", "BINOM.INV", "CEILING", "CEILING.MATH",
        "CEILING.PRECISE", "CHISQ.DIST", "CHISQ.DIST.RT", "CHISQ.INV", "CHISQ.INV.RT", "CHISQ.TEST", "CONCAT",
        "CONFIDENCE.NORM", "CONFIDENCE.T", "COVARIANCE.P", "COVARIANCE.S", "ENCODEURL", "ERF.PRECISE", "ERFC.PRECISE",
        "EXPON.DIST", "F.DIST", "F.DIST.RT", "F.INV", "F.INV.RT", "F.TEST", "FILTER", "FILTERXML", "FLOOR", "FLOOR.MATH",
        "FLOOR.PRECISE", "FORECAST.LINEAR", "GAMMA.DIST", "GAMMA.INV", "GAMMALN.PRECISE", "HYPGEOM.DIST", "IFS", "LET",
        "LOGNORM.DIST", "LOGNORM.INV", "MAXIFS", "MINIFS", "MODE.MULT", "MODE.SNGL", "NEGBINOM.DIST", "NORM.DIST",
        "NORM.INV", "NORM.S.DIST", "NORM.S.INV", "PERCENTILE.EXC", "PERCENTILE.INC", "PERCENTRANK.EXC",
        "PERCENTRANK.INC", "POISSON.DIST", "QUARTILE.EXC", "QUARTILE.INC", "RANDARRAY", "RANK.AVG", "RANK.EQ",
        "SEQUENCE", "SORT", "SORTBY", "STDEV.P", "STDEV.S", "SWITCH", "T.DIST", "T.DIST.2T", "T.DIST.RT", "T.INV",
        "T.INV.2T", "T.TEST", "TEXTJOIN", "UNIQUE", "VAR.P", "VAR.S", "WEBSERVICE", "WEIBULL.DIST", "XLOOKUP",
        "XMATCH", "Z.TEST",
    )

    /** Excel functions OpenFormula writes as `LEGACY.<name>`. zh-CN: OpenFormula 写成 `LEGACY.<名字>` 的 Excel 函数. */
    private val LEGACY = setOf("CHIDIST", "CHIINV", "CHITEST", "FDIST", "FINV", "NORMSDIST", "NORMSINV", "TDIST")

    /** Excel name to OpenFormula name, for the rest. zh-CN: 其余名字不同的函数, Excel 名到 OpenFormula 名. */
    private val RENAMED = mapOf("FORMULATEXT" to "FORMULA")

    private val RENAMED_BACK = RENAMED.entries.associate { (excel, odf) -> odf to excel }

    /** Excel 2010 and later functions, stored in xlsx with the `_xlfn.` prefix. zh-CN: Excel 2010 起的函数, xlsx 中带 `_xlfn.` 前缀保存. */
    private val XLFN_FUNCTIONS = COM_MICROSOFT - setOf("BAHTTEXT", "CEILING", "FLOOR") + setOf(
        "ACOT", "ACOTH", "ARABIC", "BASE", "BINOM.DIST.RANGE", "BITAND", "BITLSHIFT", "BITOR", "BITRSHIFT", "BITXOR",
        "COMBINA", "COT", "COTH", "CSC", "CSCH", "DAYS", "DECIMAL", "FORMULATEXT", "GAMMA", "GAUSS", "IFNA",
        "IMCOSH", "IMCOT", "IMCSC", "IMCSCH", "IMSEC", "IMSECH", "IMSINH", "IMTAN", "ISFORMULA", "ISOWEEKNUM", "MUNIT",
        "NETWORKDAYS.INTL", "NUMBERVALUE", "PDURATION", "PERMUTATIONA", "PHI", "RRI", "SEC", "SECH", "SHEET", "SHEETS",
        "SKEW.P", "UNICHAR", "UNICODE", "WORKDAY.INTL", "XOR",
    )

    /** Excel 365 functions stored as `_xlfn._xlws.<name>`. zh-CN: 以 `_xlfn._xlws.<名字>` 保存的 Excel 365 函数. */
    private val XLWS_FUNCTIONS = setOf("FILTER", "SORT")

    private val CELL = Regex("""\$?[A-Za-z]{1,3}\$?[0-9]+""")

    private val COLUMN = Regex("""\$?[A-Za-z]{1,3}""")

    private val ROW = Regex("""\$?[0-9]+""")

    private val NUMBER = Regex("""[0-9]*\.?[0-9]+(?:[eE][+-]?[0-9]+)?|[0-9]+\.""")

    private val ERROR = Regex("""#[A-Za-z0-9_/]+[!?]?""")

    private const val FUNCTION = 'f'

    private const val GROUP = 'g'

    private const val ARRAY = 'a'

    // ---- OpenFormula to Excel --------------------------------------------------------------------------------------

    /**
     * The Excel text (without `=`) of an OpenFormula `table:formula`, or null when it cannot be converted.
     * zh-CN: OpenFormula `table:formula` 对应的 Excel 文本 (不带 `=`), 转不了时为 null.
     */
    fun toExcel(formula: String): String? {
        val body = when {
            formula.startsWith("of:=") -> formula.substring(4)
            formula.startsWith("oooc:=") -> formula.substring(6)
            formula.startsWith("msoxl:=") -> return formula.substring(7).trim().takeIf { it.isNotEmpty() }
            formula.startsWith("=") -> formula.substring(1)
            else -> formula
        }
        if (body.isBlank()) return null
        val out = StringBuilder(body.length + 8)
        val nesting = ArrayDeque<Char>()
        var pendingFunction = false
        var i = 0
        while (i < body.length) {
            val c = body[i]
            when {
                c == '"' -> {
                    val end = stringEnd(body, i) ?: return null
                    out.append(body, i, end)
                    i = end
                    pendingFunction = false
                    continue
                }
                c == '[' -> {
                    val end = bracketEnd(body, i) ?: return null
                    out.append(excelReference(body.substring(i + 1, end - 1)) ?: return null)
                    i = end
                    pendingFunction = false
                    continue
                }
                c == '{' -> nesting.addLast(ARRAY).also { out.append(c) }
                c == '}' -> if (nesting.removeLastOrNull() == ARRAY) out.append(c) else return null
                c == '(' -> nesting.addLast(if (pendingFunction) FUNCTION else GROUP).also { out.append(c) }
                c == ')' -> if (nesting.removeLastOrNull().let { it == FUNCTION || it == GROUP }) out.append(c) else return null
                c == ';' -> out.append(',')
                c == '|' -> if (nesting.lastOrNull() == ARRAY) out.append(';') else return null
                // A union of references needs Excel's parenthesised list; the cached value is kept instead.
                // zh-CN: 引用并集在 Excel 中要写成带括号的列表; 改为保留缓存值.
                c == '~' -> return null
                // The intersection operator is a space in Excel. zh-CN: 交集运算符在 Excel 中是空格.
                c == '!' -> out.append(' ')
                c == '#' -> {
                    val match = ERROR.matchAt(body, i) ?: return null
                    out.append(match.value)
                    i += match.value.length
                    pendingFunction = false
                    continue
                }
                c.isDigit() || (c == '.' && body.getOrNull(i + 1)?.isDigit() == true) -> {
                    val match = NUMBER.matchAt(body, i) ?: return null
                    out.append(match.value)
                    i += match.value.length
                    pendingFunction = false
                    continue
                }
                isIdentifierStart(c) -> {
                    var end = i + 1
                    while (end < body.length && isIdentifierPart(body[end])) end++
                    val name = body.substring(i, end)
                    if (body.getOrNull(skipSpaces(body, end)) == '(') {
                        out.append(excelFunction(name) ?: return null)
                        i = skipSpaces(body, end)
                        pendingFunction = true
                        continue
                    }
                    out.append(name)
                    i = end
                    pendingFunction = false
                    continue
                }
                else -> out.append(c)
            }
            pendingFunction = false
            i++
        }
        if (nesting.isNotEmpty()) return null
        return out.toString().trim().takeIf { it.isNotEmpty() }
    }

    private fun excelFunction(name: String): String? {
        val upper = name.uppercase(Locale.ROOT)
        val plain = when {
            upper in RENAMED_BACK -> RENAMED_BACK.getValue(upper)
            upper.startsWith(MICROSOFT) -> upper.substring(MICROSOFT.length)
            upper.startsWith(LEGACY_PREFIX) && upper.substring(LEGACY_PREFIX.length) in LEGACY -> upper.substring(LEGACY_PREFIX.length)
            // Functions of LibreOffice and OpenOffice (ORG.OPENOFFICE.*, ORG.LIBREOFFICE.*) have no Excel counterpart.
            // zh-CN: LibreOffice 与 OpenOffice 的函数 (ORG.OPENOFFICE.*, ORG.LIBREOFFICE.*) 在 Excel 中没有对应.
            upper.startsWith("ORG.") || upper.startsWith(LEGACY_PREFIX) -> return null
            else -> upper
        }
        return when (plain) {
            in XLWS_FUNCTIONS -> XLFN + XLWS + plain
            in XLFN_FUNCTIONS -> XLFN + plain
            else -> plain
        }
    }

    /** `.A1`, `$Sheet.A1:.B2`, `'My Sheet'.A:.A` ... to Excel. zh-CN: 把方括号内的引用转为 Excel 写法. */
    private fun excelReference(body: String): String? {
        if (body.contains("#REF!")) return "#REF!"
        // An external source: 'file:///other.ods'#$Sheet1.A1. zh-CN: 外部来源.
        if (body.startsWith("'") && quotedEnd(body, 0)?.let { body.getOrNull(it) == '#' } == true) return null
        val parts = splitRange(body) ?: return null
        val (sheet, first) = splitSheet(parts[0]) ?: return null
        val second = parts.getOrNull(1)?.let { splitSheet(it) ?: return null }
        val kind = addressKind(first) ?: return null
        if (second != null && addressKind(second.second) != kind) return null
        if (second == null && kind != CELL) return null
        val prefix = when {
            sheet == null -> if (second?.first != null) return null else ""
            second?.first == null || second.first == sheet -> SheetNameFormatter.format(sheet) + "!"
            else -> sheets3d(sheet, second.first!!)
        }
        val address = first.uppercase(Locale.ROOT) + (second?.let { ":" + it.second.uppercase(Locale.ROOT) } ?: "")
        return prefix + address
    }

    private fun sheets3d(first: String, last: String): String {
        val plain = SheetNameFormatter.format(first) == first && SheetNameFormatter.format(last) == last
        return if (plain) "$first:$last!" else "'" + "$first:$last".replace("'", "''") + "'!"
    }

    /** Splits `A:B` at the colon outside quotes, into one or two parts. zh-CN: 在引号外的冒号处分成一或两段. */
    private fun splitRange(body: String): List<String>? {
        var i = 0
        val parts = mutableListOf<String>()
        var start = 0
        while (i < body.length) {
            when (body[i]) {
                '\'' -> i = quotedEnd(body, i) ?: return null
                ':' -> {
                    parts += body.substring(start, i)
                    start = i + 1
                    i++
                }
                else -> i++
            }
        }
        parts += body.substring(start)
        return parts.takeIf { it.size in 1..2 && it.none(String::isEmpty) }
    }

    /** `$Sheet.A1` to (Sheet, A1); `.A1` to (null, A1). zh-CN: 拆出工作表名与地址. */
    private fun splitSheet(part: String): Pair<String?, String>? {
        if (part.startsWith(".")) return null to part.substring(1)
        val start = if (part.startsWith("$")) 1 else 0
        if (part.getOrNull(start) == '\'') {
            val end = quotedEnd(part, start) ?: return null
            if (part.getOrNull(end) != '.') return null
            return unquote(part.substring(start, end)) to part.substring(end + 1)
        }
        val dot = part.indexOf('.', start)
        if (dot <= start) return null
        return part.substring(start, dot) to part.substring(dot + 1)
    }

    private fun addressKind(address: String): Regex? = when {
        CELL.matches(address) -> CELL
        COLUMN.matches(address) -> COLUMN
        ROW.matches(address) -> ROW
        else -> null
    }

    // ---- Excel to OpenFormula --------------------------------------------------------------------------------------

    /**
     * The OpenFormula text (`of:=...`) of an Excel formula as POI keeps it (`cell.cellFormula`, with or without `=`),
     * or null when it cannot be converted.
     * zh-CN: POI 保存的 Excel 公式 (`cell.cellFormula`, 带不带 `=` 均可) 对应的 OpenFormula 文本 (`of:=...`), 转不了时为 null.
     */
    fun toOdf(formula: String): String? {
        val body = formula.trim().removePrefix("=")
        if (body.isBlank()) return null
        val out = StringBuilder(body.length + 16)
        val nesting = ArrayDeque<Char>()
        var pendingFunction = false
        var i = 0
        while (i < body.length) {
            val c = body[i]
            val function = pendingFunction
            pendingFunction = false
            when {
                c == '"' -> {
                    val end = stringEnd(body, i) ?: return null
                    out.append(body, i, end)
                    i = end
                    continue
                }
                c == '\'' -> {
                    val end = quotedEnd(body, i) ?: return null
                    if (body.getOrNull(end) != '!') return null
                    val sheets = unquote(body.substring(i, end))
                    val (reference, next) = odfReference(body, end + 1, sheets) ?: return null
                    out.append(reference)
                    i = next
                    continue
                }
                c == '{' -> nesting.addLast(ARRAY).also { out.append(c) }
                c == '}' -> if (nesting.removeLastOrNull() == ARRAY) out.append(c) else return null
                c == '(' -> nesting.addLast(if (function) FUNCTION else GROUP).also { out.append(c) }
                c == ')' -> if (nesting.removeLastOrNull().let { it == FUNCTION || it == GROUP }) out.append(c) else return null
                // A comma between arguments or array columns, or Excel's union operator. zh-CN: 参数或数组列之间的逗号, 或 Excel 的并集运算符.
                c == ',' -> out.append(
                    when (nesting.lastOrNull()) {
                        FUNCTION, ARRAY -> ';'
                        GROUP -> '~'
                        else -> return null
                    },
                )
                c == ';' -> if (nesting.lastOrNull() == ARRAY) out.append('|') else return null
                // Table references ([#This Row]) and other workbooks ([1]Sheet1!A1). zh-CN: 表格引用与其他工作簿.
                c == '[' -> return null
                c == '#' -> {
                    val match = ERROR.matchAt(body, i) ?: return null
                    out.append(match.value)
                    i += match.value.length
                    continue
                }
                c.isDigit() || c == '.' || c == '$' || isIdentifierStart(c) -> {
                    val token = odfToken(body, i) ?: return null
                    out.append(token.text)
                    i = token.next
                    pendingFunction = token.function
                    continue
                }
                else -> out.append(c)
            }
            i++
        }
        if (nesting.isNotEmpty()) return null
        return PREFIX + out.toString().trim()
    }

    private class Token(val text: String, val next: Int, val function: Boolean = false)

    /**
     * A token that starts with a digit, `.`, `$` or a letter: a number, a row range, a reference (with an unquoted sheet
     * name), a function name, TRUE / FALSE, or a defined name (null: SODS has no named ranges).
     * zh-CN: 以数字, `.`, `$` 或字母开头的记号: 数字, 行范围, 引用 (含不带引号的表名), 函数名, TRUE / FALSE, 或定义名称
     * (null: SODS 没有命名范围).
     */
    private fun odfToken(body: String, start: Int): Token? {
        if (body[start].isDigit() || body[start] == '.') {
            // A number (1.5E+3), unless it starts a row range (1:3). zh-CN: 数字 (1.5E+3), 行范围 (1:3) 除外.
            val number = NUMBER.matchAt(body, start) ?: return null
            if (body.getOrNull(start + number.value.length) != ':' || number.value.contains('.')) {
                return Token(number.value, start + number.value.length)
            }
        }
        var end = start
        while (end < body.length && (isIdentifierPart(body[end]) || body[end] == '$' || body[end] == '\\')) end++
        val word = body.substring(start, end)
        val next = body.getOrNull(end)
        // Unquoted sheet: Sheet1!A1, or Sheet1:Sheet3!A1. zh-CN: 不带引号的表名.
        if (next == '!') return odfReference(body, end + 1, word)?.let { Token(it.first, it.second) }
        if (next == ':') {
            var end2 = end + 1
            while (end2 < body.length && (isIdentifierPart(body[end2]) || body[end2] == '$')) end2++
            val word2 = body.substring(end + 1, end2)
            if (body.getOrNull(end2) == '!' && word2.isNotEmpty()) return odfReference(body, end2 + 1, "$word:$word2")?.let { Token(it.first, it.second) }
            val kind = addressKind(word)
            if (kind != null && word2.isNotEmpty() && addressKind(word2) == kind) {
                return Token("[." + word.uppercase(Locale.ROOT) + ":." + word2.uppercase(Locale.ROOT) + "]", end2)
            }
        }
        if (next == '(') return Token(odfFunction(word) ?: return null, end, function = true)
        if (CELL.matches(word)) return Token("[." + word.uppercase(Locale.ROOT) + "]", end)
        return when (word.uppercase(Locale.ROOT)) {
            "TRUE" -> Token("TRUE()", end)
            "FALSE" -> Token("FALSE()", end)
            else -> null
        }
    }

    /** A reference after `Sheet!` (or `First:Last!`) at [start]. zh-CN: `Sheet!` 之后的引用. */
    private fun odfReference(body: String, start: Int, sheets: String): Pair<String, Int>? {
        var end = start
        while (end < body.length && (body[end].isLetterOrDigit() || body[end] == '$')) end++
        val first = body.substring(start, end)
        val kind = addressKind(first) ?: return null
        var second: String? = null
        if (body.getOrNull(end) == ':') {
            var end2 = end + 1
            while (end2 < body.length && (body[end2].isLetterOrDigit() || body[end2] == '$')) end2++
            val candidate = body.substring(end + 1, end2)
            if (addressKind(candidate) == kind) {
                second = candidate
                end = end2
            }
        }
        if (second == null && kind != CELL) return null
        if (body.getOrNull(end)?.let { it == '#' || it == '[' } == true) return null
        val names = sheets.split(':')
        if (names.size > 2 || names.any(String::isEmpty)) return null
        val sheet1 = odfSheet(names[0])
        val text = if (names.size == 2) {
            "[" + sheet1 + "." + first.uppercase(Locale.ROOT) + ":" + odfSheet(names[1]) + "." + (second ?: first).uppercase(Locale.ROOT) + "]"
        } else {
            "[" + sheet1 + "." + first.uppercase(Locale.ROOT) + (second?.let { ":." + it.uppercase(Locale.ROOT) } ?: "") + "]"
        }
        return text to end
    }

    private fun odfSheet(name: String): String {
        val plain = name.isNotEmpty() && name.first().let { it.isLetter() || it == '_' } && name.all { it.isLetterOrDigit() || it == '_' }
        return "$" + if (plain) name else "'" + name.replace("'", "''") + "'"
    }

    private fun odfFunction(name: String): String? {
        var plain = name.uppercase(Locale.ROOT)
        if (plain.startsWith(XLFN.uppercase(Locale.ROOT))) plain = plain.substring(XLFN.length)
        if (plain.startsWith(XLWS.uppercase(Locale.ROOT))) plain = plain.substring(XLWS.length)
        // User defined functions (_xludf.) do not exist in LibreOffice. zh-CN: 用户定义函数 (_xludf.) 在 LibreOffice 中不存在.
        if (plain.startsWith("_")) return null
        return when (plain) {
            in RENAMED -> RENAMED.getValue(plain)
            in COM_MICROSOFT -> MICROSOFT + plain
            in LEGACY -> LEGACY_PREFIX + plain
            else -> plain
        }
    }

    // ---- shared ---------------------------------------------------------------------------------------------------

    private fun isIdentifierStart(c: Char): Boolean = c.isLetter() || c == '_'

    private fun isIdentifierPart(c: Char): Boolean = c.isLetterOrDigit() || c == '_' || c == '.'

    private fun skipSpaces(text: String, from: Int): Int {
        var i = from
        while (i < text.length && text[i] == ' ') i++
        return i
    }

    /** The index after the closing quote of the string at [start] (`""` escapes a quote). zh-CN: 字符串结束引号之后的位置. */
    private fun stringEnd(text: String, start: Int): Int? {
        var i = start + 1
        while (i < text.length) {
            if (text[i] == '"') {
                if (text.getOrNull(i + 1) == '"') i += 2 else return i + 1
            } else {
                i++
            }
        }
        return null
    }

    /** The index after the closing `'` of the quoted name at [start] (`''` escapes a quote). zh-CN: 引号名结束引号之后的位置. */
    private fun quotedEnd(text: String, start: Int): Int? {
        var i = start + 1
        while (i < text.length) {
            if (text[i] == '\'') {
                if (text.getOrNull(i + 1) == '\'') i += 2 else return i + 1
            } else {
                i++
            }
        }
        return null
    }

    private fun unquote(quoted: String): String = quoted.substring(1, quoted.length - 1).replace("''", "'")

    /** The index after the `]` closing the reference at [start], skipping quoted names. zh-CN: 引用结束 `]` 之后的位置. */
    private fun bracketEnd(text: String, start: Int): Int? {
        var i = start + 1
        while (i < text.length) {
            when (text[i]) {
                '\'' -> i = quotedEnd(text, i) ?: return null
                ']' -> return i + 1
                else -> i++
            }
        }
        return null
    }

}

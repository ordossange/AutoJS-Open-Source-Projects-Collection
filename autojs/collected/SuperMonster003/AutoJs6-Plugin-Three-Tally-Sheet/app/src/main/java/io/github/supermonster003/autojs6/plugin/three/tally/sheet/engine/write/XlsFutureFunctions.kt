package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.Validations
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.XlsRuleFormulas
import java.util.Locale
import org.apache.poi.hssf.record.CFRule12Record
import org.apache.poi.hssf.record.NameRecord
import org.apache.poi.hssf.record.SupBookRecord
import org.apache.poi.hssf.record.aggregates.FormulaRecordAggregate
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.function.FunctionMetadataRegistry
import org.apache.poi.ss.formula.ptg.AreaErrPtg
import org.apache.poi.ss.formula.ptg.AreaPtgBase
import org.apache.poi.ss.formula.ptg.AttrPtg
import org.apache.poi.ss.formula.ptg.DeletedArea3DPtg
import org.apache.poi.ss.formula.ptg.DeletedRef3DPtg
import org.apache.poi.ss.formula.ptg.ErrPtg
import org.apache.poi.ss.formula.ptg.ExpPtg
import org.apache.poi.ss.formula.ptg.FuncVarPtg
import org.apache.poi.ss.formula.ptg.MemAreaPtg
import org.apache.poi.ss.formula.ptg.MemErrPtg
import org.apache.poi.ss.formula.ptg.MemFuncPtg
import org.apache.poi.ss.formula.ptg.NamePtg
import org.apache.poi.ss.formula.ptg.NameXPtg
import org.apache.poi.ss.formula.ptg.OperandPtg
import org.apache.poi.ss.formula.ptg.OperationPtg
import org.apache.poi.ss.formula.ptg.ParenthesisPtg
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.formula.ptg.RefErrorPtg
import org.apache.poi.ss.formula.ptg.RefPtgBase
import org.apache.poi.ss.formula.ptg.TblPtg
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.util.LittleEndianByteArrayInputStream
import org.apache.poi.xssf.usermodel.XSSFWorkbook

/**
 * Functions added since Excel 2007 (IFERROR, SUMIFS, STDEV.S, CONCAT, XLOOKUP ...) stored the way Excel stores them
 * (roadmap Q168 (a), decision D369). Left to POI, an xls gets them as calls into an add-in (Excel shows #NAME?,
 * LibreOffice #ADDIN?) or as plain defined names. Excel's own BIFF8 encoding, measured with Excel 16: a hidden global
 * name `_xlfn.<NAME>` flagged as a function (option flags 0x000B, definition #NAME?), the formula calling it as an
 * external function (a NamePtg of reference class first, then the arguments, references in reference class, then
 * FuncVarPtg 255). [prepare] writes formula text with the `_xlfn.` prefix and makes the hidden name before POI parses
 * it; [normalize] rewrites, when an xls is saved, the calls POI parsed into the other forms (copied, filled, shifted or
 * written by an earlier version) and gives the arguments the classes Excel gives them. In xlsx (Q211 (a)) the 2007
 * functions are stored bare and the later ones with the prefix, else LibreOffice computes the former wrongly and Excel
 * refuses to open a file with the latter. Functions of the Analysis ToolPak that Excel 2003 knew (EOMONTH ...) stay
 * add-in calls in xls, as Excel writes them. Conditional formats, validations and defined names of an xls get the same
 * calls (Q214 (a), decision D408), with the classes Excel gives their arguments there ([Context]): left in value class,
 * the ranges given to STDEV.S or SUMIFS in a rule make Excel compute the rule wrongly. A defined name must come after the
 * hidden names it calls, else Excel reads it as #N/A; [normalize] reorders the names when one does not (decision D410).
 * zh-CN: Excel 2007 起新增的函数 (IFERROR, SUMIFS, STDEV.S, CONCAT, XLOOKUP ...) 按 Excel 的方式保存 (路线图 Q168 (a), 决策 D369).
 * 交给 POI 时, xls 里它们成了加载项调用 (Excel 显示 #NAME?, LibreOffice 显示 #ADDIN?) 或普通的定义名称. 实测 Excel 16 自己的 BIFF8
 * 编码: 一个标记为函数的隐藏全局名称 `_xlfn.<名字>` (选项标志 0x000B, 定义为 #NAME?), 公式以外部函数的形式调用它 (先是引用类的
 * NamePtg, 然后是参数, 其中引用为引用类, 最后是 FuncVarPtg 255). [prepare] 在 POI 解析之前给公式文本加上 `_xlfn.` 前缀并建好隐藏名称;
 * [normalize] 在保存 xls 时把 POI 解析成其他形式的调用 (复制, 填充, 移动产生的, 或旧版本写入的) 改写过来, 并把参数改成 Excel 使用的类.
 * xlsx 中 (Q211 (a)) 2007 的函数不带前缀, 之后的函数带前缀, 否则 LibreOffice 会算错前者, Excel 拒绝打开含后者的文件. Excel 2003 已有的
 * 分析工具库函数 (EOMONTH ...) 在 xls 中仍是加载项调用, 与 Excel 写出的一致. xls 的条件格式, 数据有效性与定义名称也采用同样的调用 (Q214 (a),
 * 决策 D408), 参数使用 Excel 在这些位置所用的类 ([Context]): 若保持值类, 规则里传给 STDEV.S 或 SUMIFS 的区域会让 Excel 算错规则.
 * 定义名称必须排在它调用的隐藏名称之后, 否则 Excel 把它读成 #N/A; 不满足时由 [normalize] 调整名称的顺序 (决策 D410).
 */
internal object XlsFutureFunctions {

    /** The prefix of the hidden names and of the function names in xlsx. zh-CN: 隐藏名称与 xlsx 中函数名的前缀. */
    const val PREFIX = "_xlfn."

    private const val WORKSHEET_PREFIX = "_xlws."

    /**
     * Where a formula is stored, which decides the classes Excel 16 gives the tokens of a call: the head is a name of
     * reference class everywhere, a range argument is of reference class everywhere, a single cell argument ([cell]) is
     * of reference class in cells and names, value class in conditional formats and array class in validations, and the
     * call itself ([call], null to keep it) is of value class in rules and array class in names.
     * zh-CN: 公式所在的位置, 决定 Excel 16 给调用中各记号的类: 开头的名称处处为引用类, 区域参数处处为引用类, 单个单元格参数 ([cell]) 在单元格
     * 与名称中为引用类, 在条件格式中为值类, 在数据有效性中为数组类, 调用本身 ([call], 为 null 时保持不变) 在规则中为值类, 在名称中为数组类.
     */
    internal enum class Context(val cell: Byte, val call: Byte?) {
        CELL(Ptg.CLASS_REF, null),
        CONDITIONAL_FORMAT(Ptg.CLASS_VALUE, Ptg.CLASS_VALUE),
        VALIDATION(Ptg.CLASS_ARRAY, Ptg.CLASS_VALUE),
        NAME(Ptg.CLASS_REF, Ptg.CLASS_ARRAY),
    }

    /** fHidden | fFunc | fProc, as Excel sets them. zh-CN: fHidden | fFunc | fProc, 与 Excel 的设置相同. */
    private const val NAME_FLAGS: Short = 0x000B

    /** Excel 2007 functions, bare in xlsx. zh-CN: Excel 2007 的函数, xlsx 中不带前缀. */
    private val EXCEL_2007 = setOf(
        "AVERAGEIF", "AVERAGEIFS", "COUNTIFS", "CUBEKPIMEMBER", "CUBEMEMBER", "CUBEMEMBERPROPERTY", "CUBERANKEDMEMBER",
        "CUBESET", "CUBESETCOUNT", "CUBEVALUE", "IFERROR", "SUMIFS",
    )

    /** Excel 2010 and later functions, with the prefix in xlsx too. zh-CN: Excel 2010 起的函数, xlsx 中也带前缀. */
    private val LATER = setOf(
        "ACOT", "ACOTH", "AGGREGATE", "ANCHORARRAY", "ARABIC", "ARRAYTOTEXT", "BASE", "BETA.DIST", "BETA.INV",
        "BINOM.DIST", "BINOM.DIST.RANGE", "BINOM.INV", "BITAND", "BITLSHIFT", "BITOR", "BITRSHIFT", "BITXOR", "BYCOL",
        "BYROW", "CEILING.MATH", "CEILING.PRECISE", "CHISQ.DIST", "CHISQ.DIST.RT", "CHISQ.INV", "CHISQ.INV.RT",
        "CHISQ.TEST", "CHOOSECOLS", "CHOOSEROWS", "COMBINA", "CONCAT", "CONFIDENCE.NORM", "CONFIDENCE.T", "COT", "COTH",
        "COVARIANCE.P", "COVARIANCE.S", "CSC", "CSCH", "DAYS", "DECIMAL", "DROP", "ENCODEURL", "ERF.PRECISE",
        "ERFC.PRECISE", "EXPAND", "EXPON.DIST", "F.DIST", "F.DIST.RT", "F.INV", "F.INV.RT", "F.TEST", "FIELDVALUE",
        "FILTERXML", "FLOOR.MATH", "FLOOR.PRECISE", "FORECAST.ETS", "FORECAST.ETS.CONFINT", "FORECAST.ETS.SEASONALITY",
        "FORECAST.ETS.STAT", "FORECAST.LINEAR", "FORMULATEXT", "GAMMA", "GAMMA.DIST", "GAMMA.INV", "GAMMALN.PRECISE",
        "GAUSS", "GROUPBY", "HSTACK", "HYPGEOM.DIST", "IFNA", "IFS", "IMAGE", "IMCOSH", "IMCOT", "IMCSC", "IMCSCH",
        "IMSEC", "IMSECH", "IMSINH", "IMTAN", "ISFORMULA", "ISOMITTED", "ISOWEEKNUM", "LAMBDA", "LET", "LOGNORM.DIST",
        "LOGNORM.INV", "MAKEARRAY", "MAP", "MAXIFS", "MINIFS", "MODE.MULT", "MODE.SNGL", "MUNIT", "NEGBINOM.DIST",
        "NETWORKDAYS.INTL", "NORM.DIST", "NORM.INV", "NORM.S.DIST", "NORM.S.INV", "NUMBERVALUE", "PDURATION",
        "PERCENTILE.EXC", "PERCENTILE.INC", "PERCENTOF", "PERCENTRANK.EXC", "PERCENTRANK.INC", "PERMUTATIONA", "PHI",
        "PIVOTBY", "POISSON.DIST", "QUARTILE.EXC", "QUARTILE.INC", "RANDARRAY", "RANK.AVG", "RANK.EQ", "REDUCE",
        "REGEXEXTRACT", "REGEXREPLACE", "REGEXTEST", "RRI", "SCAN", "SEC", "SECH", "SEQUENCE", "SHEET", "SHEETS",
        "SINGLE", "SKEW.P", "SORTBY", "STDEV.P", "STDEV.S", "STOCKHISTORY", "SWITCH", "T.DIST", "T.DIST.2T", "T.DIST.RT",
        "T.INV", "T.INV.2T", "T.TEST", "TAKE", "TEXTAFTER", "TEXTBEFORE", "TEXTJOIN", "TEXTSPLIT", "TOCOL", "TOROW",
        "TRIMRANGE", "UNICHAR", "UNICODE", "UNIQUE", "VALUETOTEXT", "VAR.P", "VAR.S", "VSTACK", "WEBSERVICE",
        "WEIBULL.DIST", "WORKDAY.INTL", "WRAPCOLS", "WRAPROWS", "XLOOKUP", "XMATCH", "XOR", "Z.TEST",
    )

    /** Excel 365 functions stored as `_xlfn._xlws.<name>`. zh-CN: 以 `_xlfn._xlws.<名字>` 保存的 Excel 365 函数. */
    private val WORKSHEET = setOf("FILTER", "SORT")

    /**
     * [text] (formula text without `=`) with the function names stored as [workbook]'s format stores them, the hidden
     * names of an xls made; [text] itself for other workbooks or when nothing changes. Strings, quoted sheet names and
     * bracketed parts are left alone, and only names followed by `(` count as functions.
     * zh-CN: 把 [text] (不带 `=` 的公式文本) 中的函数名改成 [workbook] 的格式所用的写法, 并为 xls 建好隐藏名称; 其他工作簿或没有改动时返回
     * [text] 本身. 字符串, 带引号的工作表名与方括号部分不动, 只有后面紧跟 `(` 的名字才算函数.
     */
    fun prepare(workbook: Workbook, text: String): String {
        val xls = when (workbook) {
            is HSSFWorkbook -> true
            is XSSFWorkbook -> false
            else -> return text
        }
        var out: StringBuilder? = null
        var last = 0
        var i = 0
        while (i < text.length) {
            val c = text[i]
            when {
                c == '"' || c == '\'' -> i = quotedEnd(text, i)
                c == '[' -> i = bracketEnd(text, i)
                nameStart(c) && (i == 0 || !namePart(text[i - 1]) && text[i - 1] != '!') -> {
                    var end = i + 1
                    while (end < text.length && namePart(text[end])) end++
                    if (end < text.length && text[end] == '(') {
                        val function = text.substring(i, end)
                        val stored = stored(function, xls)
                        if (stored != null) {
                            if (xls && stored.startsWith(PREFIX)) ensureName(workbook as HSSFWorkbook, stored)
                            if (stored != function) {
                                val builder = out ?: StringBuilder(text.length + 16).also { out = it }
                                builder.append(text, last, i).append(stored)
                                last = end
                            }
                        }
                    }
                    i = end
                }
                else -> i++
            }
        }
        return out?.append(text, last, text.length)?.toString() ?: text
    }

    /**
     * Rewrites the calls of functions added since Excel 2007 in the cell formulas, conditional formats, validations and
     * defined names of [workbook] into Excel's encoding; returns how many formulas changed. A quick look at the names and
     * the external books skips workbooks without such calls.
     * zh-CN: 把 [workbook] 的单元格公式, 条件格式, 数据有效性与定义名称中对 Excel 2007 起新增函数的调用改写为 Excel 的编码; 返回改动的公式数.
     * 先快速查看名称与外部工作簿, 没有此类调用的工作簿直接跳过.
     */
    fun normalize(workbook: HSSFWorkbook): Int {
        if (!mayCall(workbook)) return 0
        var changed = 0
        for (index in 0 until workbook.numberOfSheets) {
            changed += rewriteSheet(workbook, index, thresholds = false) { ptgs, context -> encode(workbook, ptgs, context) }
        }
        val internal = workbook.internalWorkbook
        for (i in 0 until internal.numNames) {
            val record = internal.getNameRecord(i)
            if (record.isFunctionName) continue
            val encoded = encode(workbook, record.nameDefinition, Context.NAME) ?: continue
            record.nameDefinition = encoded
            changed++
        }
        return changed + orderNames(workbook)
    }

    /**
     * Rewrites with [transform] the cell formulas, conditional formats (with [thresholds], the formulas of their color
     * scale, data bar and icon set points too) and validations of the sheet at [index]; [transform] gets the tokens and
     * where they are stored and returns the new tokens, or null to keep them. Returns how many formulas changed.
     * zh-CN: 用 [transform] 改写 [index] 处工作表的单元格公式, 条件格式 ([thresholds] 为 true 时连同色阶, 数据条与图标集各点的公式) 与数据有效性;
     * [transform] 接收记号及其所在位置, 返回新记号, 返回 null 表示不变. 返回改动的公式数.
     */
    private fun rewriteSheet(workbook: HSSFWorkbook, index: Int, thresholds: Boolean, transform: (Array<Ptg>?, Context) -> Array<Ptg>?): Int {
        var changed = 0
        val formulas = ArrayList<FormulaRecordAggregate>()
        workbook.getSheetAt(index).sheet.cellValueIterator.forEach { if (it is FormulaRecordAggregate) formulas += it }
        for (formula in formulas) if (rewrite(formula) { transform(it, Context.CELL) }) changed++
        changed += rewriteFormats(workbook, index, thresholds) { transform(it, Context.CONDITIONAL_FORMAT) }
        changed += rewriteValidations(workbook, index) { transform(it, Context.VALIDATION) }
        return changed
    }

    /** The conditional format formulas of the sheet at [index] rewritten. zh-CN: 改写 [index] 处工作表的条件格式公式. */
    private fun rewriteFormats(workbook: HSSFWorkbook, index: Int, thresholds: Boolean, transform: (Array<Ptg>?) -> Array<Ptg>?): Int {
        var changed = 0
        val table = workbook.getSheetAt(index).sheet.conditionalFormattingTable
        for (k in 0 until table.size()) {
            val aggregate = table.get(k)
            for (r in 0 until aggregate.numberOfRules) {
                val rule = aggregate.getRule(r)
                transform(rule.parsedExpression1)?.let {
                    rule.parsedExpression1 = it
                    changed++
                }
                transform(rule.parsedExpression2)?.let {
                    rule.parsedExpression2 = it
                    changed++
                }
                if (rule !is CFRule12Record) continue
                transform(rule.parsedExpressionScale)?.let {
                    rule.parsedExpressionScale = it
                    changed++
                }
                if (!thresholds) continue
                val points = rule.colorGradientFormatting?.thresholds.orEmpty().toList() +
                    listOfNotNull(rule.dataBarFormatting?.thresholdMin, rule.dataBarFormatting?.thresholdMax) +
                    rule.multiStateFormatting?.thresholds.orEmpty().toList()
                for (point in points) {
                    transform(point.parsedExpression)?.let {
                        point.parsedExpression = it
                        changed++
                    }
                }
            }
        }
        return changed
    }

    /** The validation formulas of the sheet at [index] rewritten. zh-CN: 改写 [index] 处工作表的数据有效性公式. */
    private fun rewriteValidations(workbook: HSSFWorkbook, index: Int, transform: (Array<Ptg>?) -> Array<Ptg>?): Int {
        val sheet = workbook.getSheetAt(index)
        val records = Validations.xlsRecords(sheet)
        var changed = 0
        val rewritten = records.map { record ->
            val first = transform(record.formula1)
            val second = transform(record.formula2)
            if (first == null && second == null) return@map record
            changed += listOfNotNull(first, second).size
            XlsRuleFormulas.rebuildValidation(record, first ?: record.formula1, second ?: record.formula2, record.cellRangeAddress.cellRangeAddresses.toList())
        }
        if (changed > 0) Validations.replaceXls(sheet, rewritten)
        return changed
    }

    private fun rewrite(formula: FormulaRecordAggregate, transform: (Array<Ptg>) -> Array<Ptg>?): Boolean {
        if (!formula.isPartOfArrayFormula) {
            val rewritten = formula.formulaTokens?.let(transform) ?: return false
            formula.setParsedExpression(rewritten)
            return true
        }
        // An array formula is rewritten once, at its first cell, whose formula record keeps pointing at it.
        // zh-CN: 数组公式只在其首个单元格处改写一次, 该单元格的公式记录继续指向它.
        val exp = formula.formulaRecord.parsedExpression.singleOrNull() as? ExpPtg ?: return false
        val row = formula.row
        val column = formula.column.toInt() and 0xFFFF
        if (exp.row != row || exp.column != column) return false
        val rewritten = formula.formulaTokens?.let(transform) ?: return false
        val range = formula.removeArrayFormula(row, column)
        formula.setArrayFormula(range, rewritten)
        formula.formulaRecord.setParsedExpression(arrayOf(ExpPtg(row, column)))
        return true
    }

    /**
     * Moves the hidden function names in front of the other names when a defined name calls a hidden name stored after
     * it (decision D410): Excel 16 reads such a name as #N/A (one calling IFERROR aside), while its own files list the
     * hidden names first. Cells and rules may call hidden names anywhere. Names move by exchanging the contents of their
     * records (built-in names keep their places), and every reference to a moved name in the cells, conditional formats,
     * validations and names follows it; references from charts, which POI does not parse, do not. Returns how many
     * formulas changed, 0 when no name calls a later one.
     * zh-CN: 有定义名称调用排在它之后的隐藏名称时, 把隐藏的函数名称移到其他名称之前 (决策 D410): Excel 16 把这样的名称读成 #N/A (调用 IFERROR 的
     * 除外), 而它自己的文件把隐藏名称排在前面. 单元格与规则调用的隐藏名称排在哪里都可以. 名称通过交换记录内容移动 (内置名称位置不变), 单元格,
     * 条件格式, 数据有效性与名称中对被移动名称的引用随之更新; POI 不解析的图表中的引用不在内. 返回改动的公式数, 没有名称调用排在后面的名称时为 0.
     */
    private fun orderNames(workbook: HSSFWorkbook): Int {
        val internal = workbook.internalWorkbook
        val records = List(internal.numNames) { internal.getNameRecord(it) }
        val hidden = BooleanArray(records.size) { records[it].isFunctionName && records[it].nameText.startsWith(PREFIX, ignoreCase = true) }
        val forward = records.indices.any { i ->
            !hidden[i] && records[i].nameDefinition.orEmpty().any { it is NamePtg && it.index > i && hidden.getOrElse(it.index) { false } }
        }
        if (!forward) return 0
        val slots = records.indices.filter { !records[it].isBuiltInName }
        val order = slots.filter { hidden[it] } + slots.filter { !hidden[it] }
        val map = IntArray(records.size) { it }
        for ((k, old) in order.withIndex()) map[old] = slots[k]
        val contents = order.map { NameContent(records[it]) }
        for ((k, slot) in slots.withIndex()) contents[k].into(records[slot])
        val remap = { ptgs: Array<Ptg>? -> remapNames(ptgs, map) }
        var changed = 0
        for (index in 0 until workbook.numberOfSheets) changed += rewriteSheet(workbook, index, thresholds = true) { ptgs, _ -> remap(ptgs) }
        for (record in records) {
            remap(record.nameDefinition)?.let {
                record.nameDefinition = it
                changed++
            }
        }
        return changed
    }

    /** [ptgs] with each name index `i` replaced by `map[i]`, or null when none changes. zh-CN: 把 [ptgs] 中的名称下标 `i` 换成 `map[i]`, 都不变时为 null. */
    private fun remapNames(ptgs: Array<Ptg>?, map: IntArray): Array<Ptg>? {
        if (ptgs.isNullOrEmpty()) return null
        var out: Array<Ptg>? = null
        for ((i, ptg) in ptgs.withIndex()) {
            if (ptg !is NamePtg) continue
            val index = map.getOrElse(ptg.index) { ptg.index }
            if (index != ptg.index) out = (out ?: ptgs.copyOf()).also { it[i] = NamePtg(index).apply { setClass(ptg.ptgClass) } }
        }
        return out
    }

    /** What a name record holds besides its reserved fields. zh-CN: 名称记录中保留字段以外的内容. */
    private class NameContent(record: NameRecord) {
        private val flags = record.optionFlag
        private val shortcut = record.keyboardShortcut
        private val text = record.nameText
        private val sheet = record.sheetNumber
        private val definition = record.nameDefinition
        private val menu = record.customMenuText
        private val description = record.descriptionText
        private val help = record.helpTopicText
        private val status = record.statusBarText

        fun into(record: NameRecord) {
            record.optionFlag = flags
            record.keyboardShortcut = shortcut
            record.nameText = text
            record.sheetNumber = sheet
            record.nameDefinition = definition
            record.customMenuText = menu
            record.descriptionText = description
            record.helpTopicText = help
            record.statusBarText = status
        }
    }

    /** Whether [workbook] may hold calls [normalize] rewrites. zh-CN: [workbook] 中是否可能有 [normalize] 要改写的调用. */
    private fun mayCall(workbook: HSSFWorkbook): Boolean {
        val internal = workbook.internalWorkbook
        for (i in 0 until internal.numNames) if (hiddenName(internal.getNameRecord(i).nameText) != null) return true
        return internal.records.any { it is SupBookRecord && it.isAddInFunctions }
    }

    /**
     * [ptgs], a formula stored in [context], in Excel's encoding, or null when they need no change (or are missing, or
     * hold tokens it does not follow).
     * zh-CN: [ptgs] (存放在 [context] 中的公式) 按 Excel 编码后的记号; 无需改动 (或没有公式, 或含有无法跟踪的记号) 时为 null.
     */
    private fun encode(workbook: HSSFWorkbook, ptgs: Array<Ptg>?, context: Context): Array<Ptg>? {
        if (ptgs.isNullOrEmpty()) return null
        var out: Array<Ptg>? = null
        // The index of the token each operand on the evaluation stack ends with. zh-CN: 求值栈上每个操作数结尾记号的下标.
        val roots = IntArray(ptgs.size)
        var depth = 0
        for ((i, ptg) in ptgs.withIndex()) {
            when (ptg) {
                is MemFuncPtg, is MemAreaPtg, is MemErrPtg, is ParenthesisPtg -> Unit
                is AttrPtg -> if (ptg.isSum) {
                    if (depth < 1) return null
                    roots[depth - 1] = i
                }
                is ExpPtg, is TblPtg -> return null
                is OperationPtg -> {
                    val n = ptg.numberOfOperands
                    if (depth < n) return null
                    val first = depth - n
                    if (n >= 1 && ptg is FuncVarPtg && ptg.functionIndex.toInt() == FunctionMetadataRegistry.FUNCTION_INDEX_EXTERNAL.toInt()) {
                        val current = out ?: ptgs
                        val name = called(workbook, current[roots[first]])
                        if (name != null) {
                            val head = NamePtg(ensureName(workbook, name)).apply { setClass(Ptg.CLASS_REF) }
                            val old = current[roots[first]]
                            if (old !is NamePtg || old.index != head.index || old.ptgClass != Ptg.CLASS_REF) {
                                out = (out ?: ptgs.copyOf()).also { it[roots[first]] = head }
                            }
                            for (k in first + 1 until depth) {
                                val arg = (out ?: ptgs)[roots[k]]
                                val wanted = (arg as? OperandPtg)?.let { argumentClass(it, context) } ?: continue
                                if (arg.ptgClass != wanted) {
                                    out = (out ?: ptgs.copyOf()).also { it[roots[k]] = arg.copy().apply { setClass(wanted) } }
                                }
                            }
                            val call = context.call
                            if (call != null && ptg.ptgClass != call) {
                                out = (out ?: ptgs.copyOf()).also { it[i] = externalCall(n, call) }
                            }
                        }
                    }
                    depth = first
                    roots[depth++] = i
                }
                else -> roots[depth++] = i
            }
        }
        return out
    }

    /**
     * A new call of an external function with [operands] operands (the name first) in [ptgClass]; `FuncVarPtg.copy`
     * returns the token itself.
     * zh-CN: 新建一个调用外部函数的记号, 有 [operands] 个操作数 (名称在前), 类为 [ptgClass]; `FuncVarPtg.copy` 返回记号本身.
     */
    private fun externalCall(operands: Int, ptgClass: Byte): FuncVarPtg =
        FuncVarPtg.create(LittleEndianByteArrayInputStream(byteArrayOf(operands.toByte(), 0xFF.toByte(), 0))).apply { setClass(ptgClass) }

    /**
     * The class Excel gives the reference [ptg] passed straight to a call in [context], null when it is no reference.
     * zh-CN: 直接传给调用的引用 [ptg] 在 [context] 中由 Excel 赋予的类, 不是引用时为 null.
     */
    private fun argumentClass(ptg: OperandPtg, context: Context): Byte? = when (ptg) {
        is RefPtgBase, is RefErrorPtg, is DeletedRef3DPtg -> context.cell
        is AreaPtgBase, is NamePtg, is NameXPtg, is AreaErrPtg, is DeletedArea3DPtg -> Ptg.CLASS_REF
        else -> null
    }

    /**
     * The hidden name of the function [ptg] (the first operand of an external call) calls, when it is one added since
     * Excel 2007; null otherwise.
     * zh-CN: [ptg] (外部调用的第一个操作数) 调用的函数是 Excel 2007 起新增的函数时, 返回其隐藏名称; 否则为 null.
     */
    private fun called(workbook: HSSFWorkbook, ptg: Ptg): String? {
        val internal = workbook.internalWorkbook
        val text = when (ptg) {
            is NamePtg -> internal.getNameRecord(ptg.index).nameText
            is NameXPtg -> runCatching { internal.resolveNameXText(ptg.sheetRefIndex, ptg.nameIndex) }.getOrNull()
            else -> null
        } ?: return null
        return hiddenName(text)
    }

    /** The hidden xls name for the function named [text], or null. zh-CN: 名为 [text] 的函数在 xls 中的隐藏名称, 或 null. */
    private fun hiddenName(text: String): String? = stored(text, xls = true)?.takeIf { it.startsWith(PREFIX) }

    /**
     * How [function] (a function name as written, with or without the prefixes) is stored in xls ([xls]) or xlsx; null
     * when it is not one this object handles and is kept as written.
     * zh-CN: [function] (书写形式的函数名, 带或不带前缀) 在 xls ([xls]) 或 xlsx 中的保存写法; 不归本对象处理而保持原样时为 null.
     */
    private fun stored(function: String, xls: Boolean): String? {
        var bare = function.uppercase(Locale.ROOT)
        var prefixed = false
        if (bare.startsWith("_XLFN.")) {
            bare = bare.substring(PREFIX.length)
            prefixed = true
        }
        if (bare.startsWith("_XLWS.")) {
            bare = bare.substring(WORKSHEET_PREFIX.length)
            prefixed = true
        }
        if (bare.isEmpty()) return null
        // The lists go first: POI's registry also holds the macro sheet commands, FILTER and SORT among them.
        // zh-CN: 先查名单: POI 的函数表还收录了宏表命令, 其中就有 FILTER 与 SORT.
        return when {
            bare in EXCEL_2007 -> if (xls) PREFIX + bare else bare
            bare in WORKSHEET -> PREFIX + WORKSHEET_PREFIX + bare
            bare in LATER -> PREFIX + bare
            !prefixed -> null
            FunctionMetadataRegistry.getFunctionByName(bare) != null -> bare
            xls -> PREFIX + bare
            else -> null
        }
    }

    /**
     * The index of the hidden global function name [text] of [workbook], made when missing.
     * zh-CN: [workbook] 中隐藏全局函数名称 [text] 的下标, 缺少时新建.
     */
    private fun ensureName(workbook: HSSFWorkbook, text: String): Int {
        val internal = workbook.internalWorkbook
        for (i in 0 until internal.numNames) {
            val record = internal.getNameRecord(i)
            if (record.sheetNumber == 0 && record.nameText.equals(text, ignoreCase = true)) {
                if (!record.isFunctionName) mark(record)
                return i
            }
        }
        workbook.createName().nameName = text
        val index = internal.numNames - 1
        mark(internal.getNameRecord(index))
        return index
    }

    private fun mark(record: NameRecord) {
        record.optionFlag = NAME_FLAGS
        record.nameDefinition = arrayOf<Ptg>(ErrPtg.NAME_INVALID)
    }

    private fun nameStart(c: Char): Boolean = c.isLetter() || c == '_' || c == '\\'

    private fun namePart(c: Char): Boolean = c.isLetterOrDigit() || c == '_' || c == '.' || c == '\\'

    /** The index after the string or quoted name starting at [start]. zh-CN: 从 [start] 开始的字符串或带引号名字之后的下标. */
    private fun quotedEnd(text: String, start: Int): Int {
        val quote = text[start]
        var i = start + 1
        while (i < text.length) {
            if (text[i] == quote) {
                if (i + 1 < text.length && text[i + 1] == quote) i += 2 else return i + 1
            } else {
                i++
            }
        }
        return text.length
    }

    /** The index after the bracketed part starting at [start]. zh-CN: 从 [start] 开始的方括号部分之后的下标. */
    private fun bracketEnd(text: String, start: Int): Int {
        var depth = 0
        var i = start
        while (i < text.length) {
            when (text[i]) {
                '[' -> depth++
                ']' -> if (--depth == 0) return i + 1
            }
            i++
        }
        return text.length
    }

}

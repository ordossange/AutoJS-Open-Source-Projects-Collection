package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.XlsFutureFunctions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.record.DVRecord
import org.apache.poi.hssf.record.aggregates.DataValidityTable
import org.apache.poi.hssf.usermodel.DVConstraint
import org.apache.poi.hssf.usermodel.HSSFDataValidation
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.formula.ptg.StringPtg
import org.apache.poi.ss.usermodel.DataValidation
import org.apache.poi.ss.usermodel.DataValidationConstraint.OperatorType
import org.apache.poi.ss.usermodel.DataValidationConstraint.ValidationType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellRangeAddressList
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataValidation
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDataValidationErrorStyle
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDataValidationOperator
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDataValidationType

/** The input message or error alert of a validation. zh-CN: 有效性的输入信息或出错警告. */
internal data class DvMessage(val title: String = "", val text: String = "", val style: String = Validations.STOP)

/**
 * One data validation (roadmap P2.5, D84) as given to `addValidation` and as read back by `validations`. [prompt] and
 * [error] are null when the input message or the error alert is off; [values] holds an explicit list, [formulas] the
 * formula texts (the list range, the operands, the custom formula).
 * zh-CN: 一条数据有效性 (路线图 P2.5, D84), 即 `addValidation` 收到的与 `validations` 读回的有效性. 输入信息或出错警告关闭时 [prompt] 与
 * [error] 为 null; [values] 为显式列表, [formulas] 为公式文本 (列表范围, 操作数, 自定义公式).
 */
internal data class DvRule(
    val type: String,
    val operator: String = Validations.BETWEEN,
    val formulas: List<String> = emptyList(),
    val values: List<String>? = null,
    val showDropdown: Boolean = true,
    val allowBlank: Boolean = true,
    val prompt: DvMessage? = null,
    val error: DvMessage? = DvMessage(),
    val description: String? = null,
) {

    /** The validation read back. zh-CN: 读回的有效性. */
    fun toMap(date1904: Boolean): Map<String, Any?> = buildMap {
        put("type", type)
        when (type) {
            Validations.UNKNOWN -> {
                put("description", description)
                return@buildMap
            }
            Validations.LIST -> {
                // `values` alone would be the values of the map being built. zh-CN: 单写 `values` 会指向正在构建的映射的值.
                val list = this@DvRule.values
                if (list != null) put("values", list) else put("formula", formulas[0])
                put("showDropdown", showDropdown)
            }
            Validations.CUSTOM -> put("formula", formulas[0])
            Validations.ANY -> Unit
            else -> {
                put("operator", operator)
                val keys = Validations.operandKeys(operator)
                keys.forEachIndexed { i, key -> put(key, Validations.operandValue(type, formulas[i], date1904)) }
            }
        }
        put("allowBlank", allowBlank)
        put("prompt", prompt?.let { mapOf("title" to it.title, "text" to it.text) } ?: false)
        put("error", error?.let { mapOf("title" to it.title, "text" to it.text, "style" to it.style) } ?: false)
    }

}

/**
 * Data validations of a sheet (roadmap P2.5, D84, D85, D86).
 *
 * Seven types as in Excel's dialog (`list`, `whole`, `decimal`, `date`, `time`, `textLength`, `custom`), plus `any`
 * (Excel's "Any value", an input message alone). A cell has at most one validation, so `addValidation` first takes its
 * cells out of the validations already there, the way Excel's dialog replaces them. Both file formats take every type.
 * xlsx is written straight into the worksheet XML; xls into the sheet's validation records, replacing the record block
 * as a whole (POI cannot remove a validation from it).
 * zh-CN: 工作表的数据有效性 (路线图 P2.5, D84, D85, D86).
 * 与 Excel 对话框相同的七种类型 (`list`, `whole`, `decimal`, `date`, `time`, `textLength`, `custom`), 另加 `any` (Excel 的 "任何值", 只有
 * 输入信息). 每个单元格至多一条有效性, 因此 `addValidation` 先把这些单元格从已有的有效性中去掉, 与 Excel 对话框的替换行为相同. 两种文件格式都
 * 支持全部类型. xlsx 直接写进工作表 XML; xls 写进工作表的有效性记录, 整块替换记录 (POI 无法从中删除单条有效性).
 */
internal object Validations {

    const val LIST = "list"
    const val WHOLE = "whole"
    const val DECIMAL = "decimal"
    const val DATE = "date"
    const val TIME = "time"
    const val TEXT_LENGTH = "textLength"
    const val CUSTOM = "custom"
    const val ANY = "any"
    const val UNKNOWN = "unknown"

    const val BETWEEN = "between"

    const val STOP = "stop"
    private const val WARNING = "warning"
    private const val INFO = "info"

    val TYPES = listOf(LIST, WHOLE, DECIMAL, DATE, TIME, TEXT_LENGTH, CUSTOM, ANY)

    private val COMPARED = setOf(WHOLE, DECIMAL, DATE, TIME, TEXT_LENGTH)

    private val OOXML_TYPES = mapOf(
        LIST to "list", WHOLE to "whole", DECIMAL to "decimal", DATE to "date", TIME to "time",
        TEXT_LENGTH to "textLength", CUSTOM to "custom", ANY to "none",
    )

    private val TYPE_NAMES = OOXML_TYPES.entries.associate { (name, ooxml) -> ooxml to name }

    private val XLS_TYPES = mapOf(
        ValidationType.ANY to ANY, ValidationType.INTEGER to WHOLE, ValidationType.DECIMAL to DECIMAL, ValidationType.LIST to LIST,
        ValidationType.DATE to DATE, ValidationType.TIME to TIME, ValidationType.TEXT_LENGTH to TEXT_LENGTH, ValidationType.FORMULA to CUSTOM,
    )

    private val OPERATORS: Map<String, String> = linkedMapOf(
        "between" to "between",
        "notBetween" to "notBetween",
        "eq" to "equal",
        "ne" to "notEqual",
        "gt" to "greaterThan",
        "lt" to "lessThan",
        "ge" to "greaterThanOrEqual",
        "le" to "lessThanOrEqual",
    )

    private val OPERATOR_NAMES: Map<String, String> = OPERATORS.entries.associate { (short, ooxml) -> ooxml to short }

    private val OPERATOR_INPUT: Map<String, String> = OPERATORS.keys.associateWith { it } + OPERATOR_NAMES

    private val XLS_OPERATORS: Map<String, Int> = mapOf(
        "between" to OperatorType.BETWEEN,
        "notBetween" to OperatorType.NOT_BETWEEN,
        "eq" to OperatorType.EQUAL,
        "ne" to OperatorType.NOT_EQUAL,
        "gt" to OperatorType.GREATER_THAN,
        "lt" to OperatorType.LESS_THAN,
        "ge" to OperatorType.GREATER_OR_EQUAL,
        "le" to OperatorType.LESS_OR_EQUAL,
    )

    private val XLS_OPERATOR_NAMES: Map<Int, String> = XLS_OPERATORS.entries.associate { (name, code) -> code to name }

    private val ERROR_STYLES: Map<String, String> = linkedMapOf(STOP to "stop", WARNING to "warning", INFO to "information")

    private val ERROR_STYLE_NAMES: Map<String, String> = ERROR_STYLES.entries.associate { (name, ooxml) -> ooxml to name }

    private val ERROR_STYLE_INPUT: Map<String, String> = ERROR_STYLES.keys.associateWith { it } + ("information" to INFO)

    private val XLS_ERROR_STYLES = mapOf(STOP to DataValidation.ErrorStyle.STOP, WARNING to DataValidation.ErrorStyle.WARNING, INFO to DataValidation.ErrorStyle.INFO)

    private val XLS_ERROR_STYLE_NAMES = XLS_ERROR_STYLES.entries.associate { (name, code) -> code to name }

    /** Excel's limits of the input message and the error alert. zh-CN: Excel 对输入信息与出错警告的长度限制. */
    private const val MAX_TITLE = 32
    private const val MAX_PROMPT = 255
    private const val MAX_ERROR = 225

    /** Longest explicit list, items joined by commas (Excel's limit). zh-CN: 显式列表以逗号连接后的最大长度 (Excel 的限制). */
    private const val MAX_LIST = 255

    private const val MAX_DESCRIPTION = 2000

    private val COMMON_KEYS = listOf("type", "allowBlank", "prompt", "error")

    /**
     * The members holding the operands of [operator], named as in Excel's dialog: `min` and `max` for `between` and
     * `notBetween`, `value` for `eq` and `ne`, `min` for `gt` and `ge`, `max` for `lt` and `le`.
     * zh-CN: [operator] 的操作数所在的成员, 名称与 Excel 对话框一致.
     */
    fun operandKeys(operator: String): List<String> = when (operator) {
        "between", "notBetween" -> listOf("min", "max")
        "eq", "ne" -> listOf("value")
        "gt", "ge" -> listOf("min")
        else -> listOf("max")
    }

    // ---------------------------------------------------------------- parse

    /** Reads a validation object of `addValidation`. zh-CN: 读取 `addValidation` 的有效性对象. */
    fun parse(value: Any?, label: String, date1904: Boolean): DvRule {
        val args = RuleArgs.of(value, label)
        val type = args.string("type") ?: throw XlsxFailure.invalid("${args.path("type")} is required; one of ${TYPES.joinToString(", ")}")
        if (type !in TYPES) throw XlsxFailure.invalid("${args.path("type")} \"$type\" is not one of ${TYPES.joinToString(", ")}")
        val base = DvRule(
            type = type,
            allowBlank = args.boolean("allowBlank") ?: true,
            prompt = message(args, "prompt", MAX_PROMPT, false, null),
            error = message(args, "error", MAX_ERROR, true, DvMessage()),
        )
        return when (type) {
            LIST -> {
                args.known(COMMON_KEYS + listOf("values", "formula", "showDropdown"))
                val showDropdown = args.boolean("showDropdown") ?: true
                when {
                    args.has("values") && args.has("formula") -> throw XlsxFailure.invalid("$label takes either values or formula, not both")
                    args.has("values") -> base.copy(values = values(args), showDropdown = showDropdown)
                    args.has("formula") -> base.copy(formulas = listOf(RuleValues.formula(args.required("formula"), args.path("formula"))), showDropdown = showDropdown)
                    else -> throw XlsxFailure.invalid("$label of type list needs values (an array) or formula (a range)")
                }
            }
            CUSTOM -> {
                args.known(COMMON_KEYS + listOf("formula"))
                base.copy(formulas = listOf(RuleValues.formula(args.required("formula"), args.path("formula"))))
            }
            ANY -> {
                args.known(COMMON_KEYS)
                base
            }
            else -> {
                args.known(COMMON_KEYS + listOf("operator", "value", "min", "max"))
                val operator = args.choice("operator", OPERATOR_INPUT) ?: BETWEEN
                val keys = operandKeys(operator)
                val given = listOf("value", "min", "max").filter { args.has(it) }
                val formulas = if (keys.size == 2) {
                    given.firstOrNull { it !in keys }?.let { throw XlsxFailure.invalid("${args.path(it)} is not used with operator \"$operator\"; give min and max") }
                    keys.map { operand(type, args.required(it), args.path(it), date1904) }
                } else {
                    val key = keys[0]
                    given.firstOrNull { it != key && it != "value" }?.let { throw XlsxFailure.invalid("${args.path(it)} is not used with operator \"$operator\"; give $key or value") }
                    if (given.size > 1) throw XlsxFailure.invalid("$label takes one of $key and value with operator \"$operator\", not both")
                    val member = given.firstOrNull() ?: throw XlsxFailure.invalid("${args.path(key)} is required with operator \"$operator\"")
                    listOf(operand(type, args.required(member), args.path(member), date1904))
                }
                base.copy(operator = operator, formulas = formulas)
            }
        }
    }

    private fun message(args: RuleArgs, key: String, maxText: Int, styled: Boolean, default: DvMessage?): DvMessage? {
        val value = args[key] ?: return default
        if (value == false) return null
        val message = RuleArgs.of(value, args.path(key))
        message.known(if (styled) listOf("title", "text", "style") else listOf("title", "text"))
        val title = message.string("title") ?: ""
        val text = message.string("text") ?: ""
        if (title.length > MAX_TITLE) throw XlsxFailure.invalid("${message.path("title")} has more than $MAX_TITLE characters")
        if (text.length > maxText) throw XlsxFailure.invalid("${message.path("text")} has more than $maxText characters")
        return DvMessage(title, text, if (styled) message.choice("style", ERROR_STYLE_INPUT) ?: STOP else STOP)
    }

    private fun values(args: RuleArgs): List<String> {
        val list = args.list("values")!!
        val label = args.path("values")
        if (list.isEmpty()) throw XlsxFailure.invalid("$label is empty")
        val values = list.mapIndexed { i, item ->
            val path = "$label[$i]"
            val text = when (item) {
                is String -> item
                is Number -> RuleValues.numberText(RuleArgs.number(item, path))
                else -> throw XlsxFailure.invalid("$path must be a String or a number, not ${RuleArgs.describe(item)}")
            }
            if (text.isEmpty()) throw XlsxFailure.invalid("$path is empty")
            if (text.contains(',') || text.contains('"')) {
                throw XlsxFailure.invalid("$path \"$text\" holds a comma or a quote, which an explicit list cannot; put the items in cells and give formula instead")
            }
            text
        }
        val length = values.sumOf { it.length } + values.size - 1
        if (length > MAX_LIST) throw XlsxFailure.invalid("$label joined by commas has $length characters, more than $MAX_LIST; put the items in cells and give formula instead")
        return values
    }

    private fun operand(type: String, value: Any, label: String, date1904: Boolean): String = when (type) {
        DATE -> RuleValues.dateOperand(value, label, date1904)
        TIME -> RuleValues.timeOperand(value, label, date1904)
        else -> when (value) {
            is String -> if (value.startsWith("=")) RuleValues.formula(value, label) else throw XlsxFailure.invalid("$label \"$value\" must be a number or a formula '=...'")
            else -> {
                val number = RuleArgs.number(value, label)
                if (type != DECIMAL && number != Math.floor(number)) throw XlsxFailure.invalid("$label ${RuleValues.numberText(number)} must be a whole number for type \"$type\"")
                if (type == TEXT_LENGTH && number < 0) throw XlsxFailure.invalid("$label ${RuleValues.numberText(number)} must not be negative for type \"$type\"")
                RuleValues.numberText(number)
            }
        }
    }

    /** An operand read back. zh-CN: 读回的操作数. */
    fun operandValue(type: String, formula: String, date1904: Boolean): Any = when (type) {
        DATE -> RuleValues.dateValue(formula, date1904)
        TIME -> RuleValues.timeValue(formula)
        else -> ConditionalFormats.pointValue(formula)
    }

    // ---------------------------------------------------------------- add

    /**
     * Adds [given] for [ranges] of [sheet], taking those cells out of other validations first. Function names are first
     * written as the file stores them (Q214 (a), Q234 (a), decision D409).
     * zh-CN: 为 [sheet] 的 [ranges] 添加 [given], 先把这些单元格从其他有效性中移出. 函数名先改成文件保存的写法 (Q214 (a), Q234 (a), 决策 D409).
     */
    fun add(workbook: Workbook, sheet: Sheet, ranges: List<CellRange>, given: DvRule, label: String, extension: Boolean = false) {
        val sheetIndex = workbook.getSheetIndex(sheet)
        val rule = given.copy(formulas = given.formulas.map { XlsFutureFunctions.prepare(workbook, it) })
        rule.formulas.forEachIndexed { i, formula ->
            val path = when (rule.type) {
                LIST, CUSTOM -> "$label.formula"
                else -> "$label.${operandKeys(rule.operator)[i]}"
            }
            val formulaType = if (rule.type == LIST) FormulaType.DATAVALIDATION_LIST else FormulaType.CELL
            RuleValues.check(workbook, sheetIndex, formula, formulaType, path)
        }
        when {
            workbook is XSSFWorkbook && sheet is XSSFSheet -> {
                clearXlsx(sheet, ranges)
                addXlsx(sheet, ranges, rule)
                // A copy of an x14 rule goes back into the extension (Q233 (b), D413). zh-CN: x14 规则的副本放回扩展 (Q233 (b), D413).
                if (extension) X14Rules.moveValidation(sheet.ctWorksheet, sheet.ctWorksheet.dataValidations.sizeOfDataValidationArray() - 1)
            }
            workbook is HSSFWorkbook && sheet is HSSFSheet -> {
                val records = xlsRecords(sheet)
                clearXls(records, ranges)
                records += xlsRecord(sheet, ranges, rule)
                replaceXls(sheet, records)
            }
            else -> throw XlsxFailure.unsupported("validations need an xlsx or xls workbook")
        }
    }

    private fun addXlsx(sheet: XSSFSheet, ranges: List<CellRange>, rule: DvRule) {
        val worksheet = sheet.ctWorksheet
        val validations = if (worksheet.isSetDataValidations) worksheet.dataValidations else worksheet.addNewDataValidations()
        val dv = validations.addNewDataValidation()
        dv.type = STDataValidationType.Enum.forString(OOXML_TYPES.getValue(rule.type))
        if (rule.type in COMPARED && rule.operator != BETWEEN) dv.operator = STDataValidationOperator.Enum.forString(OPERATORS.getValue(rule.operator))
        dv.allowBlank = rule.allowBlank
        // OOXML showDropDown = true hides the arrow. zh-CN: OOXML 的 showDropDown 为 true 表示隐藏箭头.
        if (rule.type == LIST && !rule.showDropdown) dv.showDropDown = true
        rule.prompt?.let {
            dv.showInputMessage = true
            if (it.title.isNotEmpty()) dv.promptTitle = it.title
            if (it.text.isNotEmpty()) dv.prompt = it.text
        }
        rule.error?.let {
            dv.showErrorMessage = true
            if (it.style != STOP) dv.errorStyle = STDataValidationErrorStyle.Enum.forString(ERROR_STYLES.getValue(it.style))
            if (it.title.isNotEmpty()) dv.errorTitle = it.title
            if (it.text.isNotEmpty()) dv.error = it.text
        }
        if (rule.values != null) {
            dv.formula1 = "\"" + rule.values.joinToString(",") + "\""
        } else {
            rule.formulas.getOrNull(0)?.let { dv.formula1 = it }
            rule.formulas.getOrNull(1)?.let { dv.formula2 = it }
        }
        dv.setSqref(ranges.map(RuleRanges::sqref))
        validations.count = validations.sizeOfDataValidationArray().toLong()
    }

    private fun xlsRecord(sheet: HSSFSheet, ranges: List<CellRange>, rule: DvRule): DVRecord =
        // POI parsed the formulas as text relative to the box of the ranges; the file holds offsets (D321).
        // zh-CN: POI 把公式解析为相对区域外接框的文本; 文件中存的是偏移 (D321).
        XlsRuleFormulas.storeValidation(validation(ranges, rule).createDVRecord(sheet))

    /**
     * [rule] for [ranges] as a POI validation that belongs to no sheet: what `xlsRecord` stores, and what the editor's
     * [RuleValidator] checks input against (roadmap Q180 (a), decision D371). Each bound is a formula, so POI evaluates
     * a number too (a bare number would leave POI nothing to compare with).
     * zh-CN: 把 [ranges] 的 [rule] 表示为不属于任何工作表的 POI 有效性: 即 `xlsRecord` 存储的内容, 也是编辑器的 [RuleValidator] 检查输入所依据的
     * (路线图 Q180 (a), 决策 D371). 每个界限都是公式, 所以数字也会被 POI 求值 (单纯的数字会让 POI 无从比较).
     */
    fun validation(ranges: List<CellRange>, rule: DvRule): HSSFDataValidation {
        val operator = XLS_OPERATORS.getValue(rule.operator)
        val f1 = rule.formulas.getOrNull(0)?.let { "=$it" }
        val f2 = rule.formulas.getOrNull(1)?.let { "=$it" }
        val constraint = when (rule.type) {
            LIST -> if (rule.values != null) DVConstraint.createExplicitListConstraint(rule.values.toTypedArray()) else DVConstraint.createFormulaListConstraint(rule.formulas[0])
            WHOLE -> DVConstraint.createNumericConstraint(ValidationType.INTEGER, operator, f1, f2)
            DECIMAL -> DVConstraint.createNumericConstraint(ValidationType.DECIMAL, operator, f1, f2)
            TEXT_LENGTH -> DVConstraint.createNumericConstraint(ValidationType.TEXT_LENGTH, operator, f1, f2)
            DATE -> DVConstraint.createDateConstraint(operator, f1, f2, null)
            TIME -> DVConstraint.createTimeConstraint(operator, f1, f2)
            CUSTOM -> DVConstraint.createCustomFormulaConstraint(rule.formulas[0])
            else -> DVConstraint.createNumericConstraint(ValidationType.ANY, OperatorType.BETWEEN, null, null)
        }
        val regions = CellRangeAddressList().apply { ranges.forEach { addCellRangeAddress(RuleRanges.address(it)) } }
        val validation = HSSFDataValidation(regions, constraint)
        validation.emptyCellAllowed = rule.allowBlank
        validation.suppressDropDownArrow = rule.type == LIST && !rule.showDropdown
        validation.showPromptBox = rule.prompt != null
        rule.prompt?.let { validation.createPromptBox(it.title, it.text) }
        validation.showErrorBox = rule.error != null
        rule.error?.let {
            validation.errorStyle = XLS_ERROR_STYLES.getValue(it.style)
            validation.createErrorBox(it.title, it.text)
        }
        return validation
    }

    // ---------------------------------------------------------------- xls record block

    /** The validation records of [sheet], in file order. zh-CN: [sheet] 的有效性记录, 按文件顺序. */
    internal fun xlsRecords(sheet: HSSFSheet): MutableList<DVRecord> {
        val table = sheet.sheet.records.firstOrNull { it is DataValidityTable } as DataValidityTable? ?: return mutableListOf()
        val records = ArrayList<DVRecord>()
        table.visitContainedRecords { if (it is DVRecord) records += it }
        return records
    }

    /**
     * Puts a new validation block holding [records] where the old one was. The sheet keeps its own reference to the
     * block it read, which this leaves behind, so everything here reads the records list and never
     * `HSSFSheet.getDataValidations`. An empty block writes nothing.
     * zh-CN: 在旧有效性块的位置放入含 [records] 的新块. 工作表自己保留着读入时那个块的引用, 替换后它会过期, 因此这里一律读取记录列表, 不用
     * `HSSFSheet.getDataValidations`. 空块不写出任何记录.
     */
    internal fun replaceXls(sheet: HSSFSheet, records: List<DVRecord>) {
        val internal = sheet.sheet
        var index = internal.records.indexOfFirst { it is DataValidityTable }
        if (index < 0) {
            if (records.isEmpty()) return
            // Lets POI insert a block at the right place among the sheet records. zh-CN: 让 POI 在工作表记录中的正确位置插入一个块.
            internal.getOrCreateDataValidityTable()
            index = internal.records.indexOfFirst { it is DataValidityTable }
            if (index < 0) throw XlsxFailure.internal("xls sheet has no data validation block after creating one")
        }
        val table = DataValidityTable()
        records.forEach(table::addDataValidation)
        internal.records[index] = table
    }

    // ---------------------------------------------------------------- read

    /** A validation of a sheet with the areas it applies to. zh-CN: 工作表中的一条有效性及其作用区域. */
    internal class Located(
        val ranges: List<CellRange>?,
        val rawRange: String,
        val rule: DvRule,
        /** The rule is kept in the x14 extension of the sheet (Q233 (b), D413). zh-CN: 规则保存在工作表的 x14 扩展中 (Q233 (b), D413). */
        val extension: Boolean = false,
    )

    fun list(workbook: Workbook, sheet: Sheet, limits: SheetLimits): List<Located> = when {
        workbook is XSSFWorkbook && sheet is XSSFSheet -> listXlsx(sheet, limits)
        workbook is HSSFWorkbook && sheet is HSSFSheet -> listXls(workbook, sheet, limits)
        else -> emptyList()
    }

    /** `[{ range, rule }]` of `validations`. zh-CN: `validations` 的 `[{ range, rule }]`. */
    fun read(workbook: Workbook, sheet: Sheet, limits: SheetLimits, date1904: Boolean): List<Map<String, Any?>> =
        list(workbook, sheet, limits).map { mapOf("range" to it.rawRange, "rule" to it.rule.toMap(date1904)) }

    private fun listXlsx(sheet: XSSFSheet, limits: SheetLimits): List<Located> {
        val worksheet = sheet.ctWorksheet
        val located = ArrayList<Located>()
        if (worksheet.isSetDataValidations) {
            for (dv in worksheet.dataValidations.dataValidationList) {
                val sqref = dv.sqref.orEmpty().map { it.toString() }
                val ranges = parseRanges(sqref, limits)
                located += Located(ranges, ranges?.let { RuleRanges.text(it, limits) } ?: sqref.joinToString(" "), xlsxRule(dv))
            }
        }
        // The x14 validations come after the 2007 ones, as in the file (Q233 (b), D413). zh-CN: x14 有效性排在 2007 有效性之后, 与文件中相同 (Q233 (b), D413).
        for (validation in X14Rules.validations(worksheet)) {
            val sqref = validation.sqref
            val ranges = parseRanges(sqref, limits)
            val rule = xlsxRule(X14Rules.dataValidation(validation)).let { if (it.type == UNKNOWN) it.copy(description = describe(validation.element.xmlText())) else it }
            located += Located(ranges, ranges?.let { RuleRanges.text(it, limits) } ?: sqref.joinToString(" "), rule, extension = true)
        }
        return located
    }

    private fun parseRanges(sqref: List<String>, limits: SheetLimits): List<CellRange>? = try {
        RuleRanges.fromSqref(sqref, limits).takeIf { it.isNotEmpty() }
    } catch (e: XlsxFailure) {
        null
    }

    private fun xlsxRule(dv: CTDataValidation): DvRule {
        val unknown = DvRule(UNKNOWN, description = describe(dv.xmlText()))
        val type = TYPE_NAMES[if (dv.isSetType) dv.type.toString() else "none"] ?: return unknown
        val operator = if (dv.isSetOperator) OPERATOR_NAMES[dv.operator.toString()] ?: return unknown else BETWEEN
        val f1 = if (dv.isSetFormula1) dv.formula1?.trim()?.takeIf { it.isNotEmpty() } else null
        val f2 = if (dv.isSetFormula2) dv.formula2?.trim()?.takeIf { it.isNotEmpty() } else null
        val base = DvRule(
            type = type,
            allowBlank = dv.isSetAllowBlank && dv.allowBlank,
            prompt = if (dv.isSetShowInputMessage && dv.showInputMessage) DvMessage(dv.promptTitle.orEmpty(), dv.prompt.orEmpty()) else null,
            error = if (dv.isSetShowErrorMessage && dv.showErrorMessage) {
                val style = if (dv.isSetErrorStyle) ERROR_STYLE_NAMES[dv.errorStyle.toString()] ?: STOP else STOP
                DvMessage(dv.errorTitle.orEmpty(), dv.error.orEmpty(), style)
            } else {
                null
            },
        )
        return when (type) {
            LIST -> {
                val formula = f1 ?: return unknown
                val showDropdown = !(dv.isSetShowDropDown && dv.showDropDown)
                if (formula.length >= 2 && formula.startsWith("\"") && formula.endsWith("\"")) {
                    base.copy(values = formula.substring(1, formula.length - 1).replace("\"\"", "\"").split(','), showDropdown = showDropdown)
                } else {
                    base.copy(formulas = listOf(formula), showDropdown = showDropdown)
                }
            }
            CUSTOM -> f1?.let { base.copy(formulas = listOf(it)) } ?: unknown
            ANY -> base
            else -> {
                val formulas = if (operandKeys(operator).size == 2) listOfNotNull(f1, f2) else listOfNotNull(f1)
                if (formulas.size != operandKeys(operator).size) unknown else base.copy(operator = operator, formulas = formulas)
            }
        }
    }

    private fun listXls(workbook: HSSFWorkbook, sheet: HSSFSheet, limits: SheetLimits): List<Located> = xlsRecords(sheet).map { record ->
        val list = record.cellRangeAddress
        val ranges = (0 until list.countRanges()).map { RuleRanges.fromAddress(list.getCellRangeAddress(it)) }
        Located(ranges, RuleRanges.text(ranges, limits), xlsRule(record, workbook))
    }

    private fun xlsRule(record: DVRecord, workbook: HSSFWorkbook): DvRule {
        val type = XLS_TYPES[record.dataType]
        val operator = XLS_OPERATOR_NAMES[record.conditionOperator]
        val unknown = DvRule(UNKNOWN, description = "xls data validation, data type ${record.dataType}, operator ${record.conditionOperator}")
        if (type == null || operator == null) return unknown
        val f1 = record.formula1
        val f2 = record.formula2
        val base = DvRule(
            type = type,
            allowBlank = record.emptyCellAllowed,
            prompt = if (record.showPromptOnCellSelected) DvMessage(text(record.promptTitle), text(record.promptText)) else null,
            error = if (record.showErrorOnInvalidValue) {
                DvMessage(text(record.errorTitle), text(record.errorText), XLS_ERROR_STYLE_NAMES[record.errorStyle] ?: STOP)
            } else {
                null
            },
        )
        val anchor = XlsRuleFormulas.anchor(record)
        fun formula(ptgs: Array<org.apache.poi.ss.formula.ptg.Ptg>?): String? = XlsRuleFormulas.text(workbook, ptgs, anchor)?.trim()?.takeIf { it.isNotEmpty() }
        return when (type) {
            LIST -> {
                val showDropdown = !record.suppressDropdownArrow
                if (record.listExplicitFormula) {
                    val ptg = f1?.singleOrNull() as? StringPtg ?: return unknown
                    base.copy(values = ptg.value.split('\u0000'), showDropdown = showDropdown)
                } else {
                    formula(f1)?.let { base.copy(formulas = listOf(it), showDropdown = showDropdown) } ?: unknown
                }
            }
            CUSTOM -> formula(f1)?.let { base.copy(formulas = listOf(it)) } ?: unknown
            ANY -> base
            else -> {
                val formulas = if (operandKeys(operator).size == 2) listOfNotNull(formula(f1), formula(f2)) else listOfNotNull(formula(f1))
                if (formulas.size != operandKeys(operator).size) unknown else base.copy(operator = operator, formulas = formulas)
            }
        }
    }

    /** BIFF8 writes an absent title or text as a single NUL. zh-CN: BIFF8 把缺失的标题或文本写成单个 NUL. */
    private fun text(value: String?): String = value?.takeIf { it != "\u0000" }.orEmpty()

    private fun describe(text: String): String = if (text.length <= MAX_DESCRIPTION) text else text.substring(0, MAX_DESCRIPTION) + "..."

    // ---------------------------------------------------------------- clear

    /**
     * Removes the cells of [cuts] from every validation of [sheet]; answers the number of validations that covered any of
     * them (each removed or narrowed).
     * zh-CN: 从 [sheet] 的每条有效性中去掉 [cuts] 的单元格; 返回覆盖到其中任何单元格的有效性条数 (每条或被删除, 或被缩小).
     */
    fun clear(workbook: Workbook, sheet: Sheet, cuts: List<CellRange>): Int = when {
        workbook is XSSFWorkbook && sheet is XSSFSheet -> clearXlsx(sheet, cuts)
        workbook is HSSFWorkbook && sheet is HSSFSheet -> {
            val records = xlsRecords(sheet)
            val count = clearXls(records, cuts)
            if (count > 0) replaceXls(sheet, records)
            count
        }
        else -> 0
    }

    private fun clearXlsx(sheet: XSSFSheet, cuts: List<CellRange>): Int {
        val worksheet = sheet.ctWorksheet
        var count = clearExtension(sheet, cuts)
        if (!worksheet.isSetDataValidations) return count
        val validations = worksheet.dataValidations
        for (i in validations.sizeOfDataValidationArray() - 1 downTo 0) {
            val dv = validations.getDataValidationArray(i)
            val ranges = parseRanges(dv.sqref.orEmpty().map { it.toString() }, SheetLimits.XLSX) ?: continue
            val rest = ConditionalFormats.cut(ranges, cuts) ?: continue
            count++
            if (rest.isEmpty()) {
                validations.removeDataValidation(i)
            } else {
                dv.setSqref(rest.map(RuleRanges::sqref))
                // The texts follow the new top-left corner (Q179 (a), D370). zh-CN: 文本随新的左上角移动 (Q179 (a), D370).
                XlsxRuleFormulas.reanchor(
                    sheet.workbook, sheet.workbook.getSheetIndex(sheet), ranges, rest,
                    { listOf(dv.formula1.takeIf { dv.isSetFormula1 }, dv.formula2.takeIf { dv.isSetFormula2 }) },
                ) { at, text -> if (at == 0) dv.formula1 = text else dv.formula2 = text }
            }
        }
        if (validations.sizeOfDataValidationArray() == 0) worksheet.unsetDataValidations() else validations.count = validations.sizeOfDataValidationArray().toLong()
        return count
    }

    /** [clearXlsx] for the x14 validations (Q233 (b), D413). zh-CN: x14 有效性的 [clearXlsx] (Q233 (b), D413). */
    private fun clearExtension(sheet: XSSFSheet, cuts: List<CellRange>): Int {
        val worksheet = sheet.ctWorksheet
        var count = 0
        var removed = false
        for (validation in X14Rules.validations(worksheet)) {
            val ranges = parseRanges(validation.sqref, SheetLimits.XLSX) ?: continue
            val rest = ConditionalFormats.cut(ranges, cuts) ?: continue
            count++
            if (rest.isEmpty()) {
                validation.remove()
                removed = true
            } else {
                validation.setSqref(rest.map(RuleRanges::sqref))
                XlsxRuleFormulas.reanchor(sheet.workbook, sheet.workbook.getSheetIndex(sheet), ranges, rest, { validation.formulas }) { at, text -> validation.setFormula(at, text) }
            }
        }
        if (removed) X14Rules.tidy(worksheet)
        return count
    }

    /** Narrows or drops the records in place; the caller writes the block back. zh-CN: 就地缩小或删除记录; 由调用方写回记录块. */
    private fun clearXls(records: MutableList<DVRecord>, cuts: List<CellRange>): Int {
        var count = 0
        val iterator = records.listIterator()
        while (iterator.hasNext()) {
            val record = iterator.next()
            val list = record.cellRangeAddress
            val ranges = (0 until list.countRanges()).map { RuleRanges.fromAddress(list.getCellRangeAddress(it)) }
            val rest = ConditionalFormats.cut(ranges, cuts) ?: continue
            count++
            if (rest.isEmpty()) {
                iterator.remove()
            } else {
                for (i in list.countRanges() - 1 downTo 0) list.remove(i)
                rest.forEach { list.addCellRangeAddress(RuleRanges.address(it)) }
            }
        }
        return count
    }

}

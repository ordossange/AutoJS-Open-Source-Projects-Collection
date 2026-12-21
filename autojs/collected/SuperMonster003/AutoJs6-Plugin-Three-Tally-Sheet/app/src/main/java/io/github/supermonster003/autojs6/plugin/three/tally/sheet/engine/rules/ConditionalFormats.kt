package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.XlsFutureFunctions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.record.CFRuleBase
import org.apache.poi.hssf.usermodel.HSSFConditionalFormattingRule
import org.apache.poi.hssf.usermodel.HSSFExtendedColor
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.ConditionType
import org.apache.poi.ss.usermodel.ConditionalFormattingThreshold
import org.apache.poi.ss.usermodel.ExtendedColor
import org.apache.poi.ss.usermodel.IconMultiStateFormatting
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfRule
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfvo
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDxf
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCfType
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCfvoType
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STConditionalFormattingOperator
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STIconSetType

/**
 * A threshold of a color scale, a data bar or an icon set: `type` is `min`, `max`, `num`, `percent`, `percentile` or
 * `formula`, [value] the formula text of the number or formula (absent for `min` and `max`), [gte] whether an icon
 * starts at the value itself (`>=`) or just above it (`>`).
 * zh-CN: 色阶, 数据条或图标集的阈值: `type` 为 `min`, `max`, `num`, `percent`, `percentile` 或 `formula`, [value] 为数字或公式的公式文本
 * (`min` 与 `max` 没有), [gte] 表示图标从该值本身 (`>=`) 还是从刚超过它 (`>`) 开始.
 */
internal data class CfPoint(val type: String, val value: String? = null, val gte: Boolean = true)

/**
 * One conditional format rule (roadmap P2.5, D84) as given to `addConditionalFormat` and as read back by
 * `conditionalFormats`: the members of [type] are filled and the rest keep their defaults. A rule the plugin cannot map
 * reads back as `type: 'unknown'` with a [description] of the original (D37).
 * zh-CN: 一条条件格式规则 (路线图 P2.5, D84), 即 `addConditionalFormat` 收到的与 `conditionalFormats` 读回的规则: 只填写 [type] 用到的
 * 成员, 其余保持默认值. 插件无法映射的规则读回为 `type: 'unknown'`, 并附原始规则的 [description] (D37).
 */
internal data class CfRule(
    val type: String,
    val priority: Int? = null,
    val stopIfTrue: Boolean = false,
    val style: RuleStyle = RuleStyle(),
    /** Short operator name of `cellIs`. zh-CN: `cellIs` 的简短运算符名称. */
    val operator: String? = null,
    /** Formula texts: the operands of `cellIs`, the formula of `expression`. zh-CN: 公式文本: `cellIs` 的操作数, `expression` 的公式. */
    val formulas: List<String> = emptyList(),
    val rank: Int = DEFAULT_RANK,
    val bottom: Boolean = false,
    val percent: Boolean = false,
    /** The colors of a color scale, or the one color of a data bar. zh-CN: 色阶的颜色, 或数据条的唯一颜色. */
    val colors: List<Int> = emptyList(),
    val points: List<CfPoint> = emptyList(),
    val showValue: Boolean = true,
    val iconSet: String? = null,
    val reverse: Boolean = false,
    val description: String? = null,
) {

    /** The rule read back. zh-CN: 读回的规则. */
    fun toMap(): Map<String, Any?> = buildMap {
        put("type", type)
        when (type) {
            ConditionalFormats.CELL_IS -> {
                put("operator", operator)
                if (operator in ConditionalFormats.TWO_OPERANDS) {
                    put("value", RuleValues.operandValue(formulas[0]))
                    put("value2", RuleValues.operandValue(formulas[1]))
                } else {
                    put("value", RuleValues.operandValue(formulas[0]))
                }
            }
            ConditionalFormats.EXPRESSION -> put("formula", formulas[0])
            ConditionalFormats.TOP10 -> {
                put("rank", rank)
                put("bottom", bottom)
                put("percent", percent)
            }
            ConditionalFormats.COLOR_SCALE -> {
                put("colors", colors.map(RuleArgs::hex))
                put("points", points.map { pointValue(it, false) })
            }
            ConditionalFormats.DATA_BAR -> {
                put("color", RuleArgs.hex(colors[0]))
                put("showValue", showValue)
                put("points", points.map { pointValue(it, false) })
            }
            ConditionalFormats.ICON_SET -> {
                put("set", iconSet)
                put("reverse", reverse)
                put("showValue", showValue)
                put("points", points.map { pointValue(it, true) })
            }
            ConditionalFormats.UNKNOWN -> put("description", description)
        }
        put("priority", priority)
        put("stopIfTrue", stopIfTrue)
        if (type in ConditionalFormats.STYLED || (type == ConditionalFormats.UNKNOWN && !style.isEmpty)) put("style", style.toMap())
    }

    private fun pointValue(point: CfPoint, icons: Boolean): Any = when (point.type) {
        ConditionalFormats.MIN, ConditionalFormats.MAX -> point.type
        else -> buildMap {
            put("type", point.type)
            put("value", ConditionalFormats.pointValue(point.value.orEmpty()))
            if (icons) put("gte", point.gte)
        }
    }

    companion object {
        const val DEFAULT_RANK = 10
    }

}

/**
 * Conditional formats of a sheet (roadmap P2.5, D84, D85, D86).
 *
 * xlsx takes all eight types, written straight into the worksheet XML the way Excel writes them (one
 * `conditionalFormatting` element per rule, the style as a `dxf` of the styles part). xls takes `cellIs` and
 * `expression`, the types of the BIFF8 conditional format records; `top10`, `duplicateValues`, `uniqueValues`, the
 * color scales, data bars and icon sets need xlsx and fail with `UNSUPPORTED` there, as does a style with `numFmt`.
 * BIFF8 records have no stop flag: Excel 97-2003 applies the first rule that holds and POI evaluates xls the same way, so
 * xls rules read back `stopIfTrue: true` and a given `stopIfTrue` is ignored there. Rules Excel 2007 and later saved
 * into an xls file (color scales, data bars, icon sets) read back all the same.
 *
 * Priorities: a lower number goes first. Without `priority` a rule goes last; with it, xlsx moves the rules at that
 * priority and after one down, and xls (where the priority is the position in the list) places the rule before the
 * block of rules at that position. Rules read back sorted by priority.
 * zh-CN: 工作表的条件格式 (路线图 P2.5, D84, D85, D86).
 * xlsx 支持全部八种类型, 按 Excel 的写法直接写进工作表 XML (每条规则一个 `conditionalFormatting` 元素, 样式为样式部件中的 `dxf`). xls
 * 支持 BIFF8 条件格式记录的类型 `cellIs` 与 `expression`; `top10`, `duplicateValues`, `uniqueValues`, 色阶, 数据条与图标集需要 xlsx, 在
 * xls 上报 `UNSUPPORTED`, 带 `numFmt` 的样式同样如此. BIFF8 记录没有停止标志: Excel 97-2003 只应用第一条成立的规则, POI 对 xls 也
 * 如此求值, 所以 xls 的规则读回 `stopIfTrue: true`, 给出的 `stopIfTrue` 在 xls 上被忽略. Excel 2007 及以后版本存入 xls 文件的规则
 * (色阶, 数据条, 图标集) 照常读回.
 * 优先级: 数字越小越先. 不给 `priority` 时规则排在最后; 给出时, xlsx 把该优先级及之后的规则依次后移, xls (优先级即列表中的位置) 把规则放到
 * 该位置所在的规则块之前. 规则按优先级排序读回.
 */
internal object ConditionalFormats {

    const val CELL_IS = "cellIs"
    const val EXPRESSION = "expression"
    const val TOP10 = "top10"
    const val DUPLICATE_VALUES = "duplicateValues"
    const val UNIQUE_VALUES = "uniqueValues"
    const val COLOR_SCALE = "colorScale"
    const val DATA_BAR = "dataBar"
    const val ICON_SET = "iconSet"
    const val UNKNOWN = "unknown"

    const val MIN = "min"
    const val MAX = "max"
    private const val NUM = "num"
    private const val PERCENT = "percent"
    private const val PERCENTILE = "percentile"
    private const val FORMULA = "formula"

    val TYPES = listOf(CELL_IS, EXPRESSION, TOP10, DUPLICATE_VALUES, UNIQUE_VALUES, COLOR_SCALE, DATA_BAR, ICON_SET)

    /** Types that carry a differential style. zh-CN: 带差异样式的类型. */
    val STYLED = setOf(CELL_IS, EXPRESSION, TOP10, DUPLICATE_VALUES, UNIQUE_VALUES)

    private val XLS_TYPES = setOf(CELL_IS, EXPRESSION)

    private val POINT_TYPES = listOf(MIN, MAX, NUM, PERCENT, PERCENTILE, FORMULA)

    /** Short operator names and their OOXML names. zh-CN: 简短运算符名称及其 OOXML 名称. */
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

    /** Accepted operator names: the short ones and the OOXML ones. zh-CN: 可接受的运算符名称: 简短名称与 OOXML 名称. */
    private val OPERATOR_INPUT: Map<String, String> = OPERATORS.keys.associateWith { it } + OPERATOR_NAMES

    val TWO_OPERANDS = setOf("between", "notBetween")

    private val XLS_OPERATORS: Map<String, Byte> = mapOf(
        "between" to ComparisonOperator.BETWEEN,
        "notBetween" to ComparisonOperator.NOT_BETWEEN,
        "eq" to ComparisonOperator.EQUAL,
        "ne" to ComparisonOperator.NOT_EQUAL,
        "gt" to ComparisonOperator.GT,
        "lt" to ComparisonOperator.LT,
        "ge" to ComparisonOperator.GE,
        "le" to ComparisonOperator.LE,
    )

    private val XLS_OPERATOR_NAMES: Map<Byte, String> = XLS_OPERATORS.entries.associate { (name, code) -> code to name }

    /** The icon sets of OOXML with their icon counts. zh-CN: OOXML 的图标集及其图标数. */
    val ICON_SETS: Map<String, Int> = linkedMapOf(
        "3Arrows" to 3, "3ArrowsGray" to 3, "3Flags" to 3, "3TrafficLights1" to 3, "3TrafficLights2" to 3, "3Signs" to 3,
        "3Symbols" to 3, "3Symbols2" to 3, "4Arrows" to 4, "4ArrowsGray" to 4, "4RedToBlack" to 4, "4Rating" to 4,
        "4TrafficLights" to 4, "5Arrows" to 5, "5ArrowsGray" to 5, "5Rating" to 5, "5Quarters" to 5,
    )

    private val ICON_SET_INPUT: Map<String, String> = ICON_SETS.keys.associateWith { it } + ("3TrafficLights" to "3TrafficLights1")

    const val DEFAULT_ICON_SET = "3TrafficLights1"

    /** Excel's default data bar color. zh-CN: Excel 默认的数据条颜色. */
    const val DEFAULT_BAR_COLOR = 0x638EC6

    private const val MAX_RANK = 1000

    private const val MAX_DESCRIPTION = 2000

    private val COMMON_KEYS = listOf("type", "priority", "stopIfTrue")

    // ---------------------------------------------------------------- parse

    /** Reads a rule object of `addConditionalFormat`. zh-CN: 读取 `addConditionalFormat` 的规则对象. */
    fun parse(value: Any?, label: String, date1904: Boolean): CfRule {
        val args = RuleArgs.of(value, label)
        val type = args.string("type") ?: throw XlsxFailure.invalid("${args.path("type")} is required; one of ${TYPES.joinToString(", ")}")
        if (type !in TYPES) throw XlsxFailure.invalid("${args.path("type")} \"$type\" is not one of ${TYPES.joinToString(", ")}")
        val priority = args.whole("priority", 1..Int.MAX_VALUE)
        val stopIfTrue = args.boolean("stopIfTrue") ?: false
        val style = if (type in STYLED) args["style"]?.let { RuleStyle.parse(it, args.path("style")) } ?: RuleStyle() else RuleStyle()
        val base = CfRule(type = type, priority = priority, stopIfTrue = stopIfTrue, style = style)
        return when (type) {
            CELL_IS -> {
                args.known(COMMON_KEYS + listOf("style", "operator", "value", "value2"))
                val operator = args.choice("operator", OPERATOR_INPUT) ?: "between"
                val formulas = mutableListOf(RuleValues.operand(args.required("value"), args.path("value"), date1904))
                if (operator in TWO_OPERANDS) {
                    formulas += RuleValues.operand(args.required("value2"), args.path("value2"), date1904)
                } else {
                    args.forbid("value2", "with operator \"$operator\"")
                }
                base.copy(operator = operator, formulas = formulas)
            }
            EXPRESSION -> {
                args.known(COMMON_KEYS + listOf("style", "formula"))
                base.copy(formulas = listOf(RuleValues.formula(args.required("formula"), args.path("formula"))))
            }
            TOP10 -> {
                args.known(COMMON_KEYS + listOf("style", "rank", "bottom", "percent"))
                val percent = args.boolean("percent") ?: false
                val rank = args.whole("rank", 1..(if (percent) 100 else MAX_RANK)) ?: CfRule.DEFAULT_RANK
                base.copy(rank = rank, bottom = args.boolean("bottom") ?: false, percent = percent)
            }
            DUPLICATE_VALUES, UNIQUE_VALUES -> {
                args.known(COMMON_KEYS + listOf("style"))
                base
            }
            COLOR_SCALE -> {
                args.known(COMMON_KEYS + listOf("colors", "points"))
                val colorList = args.list("colors") ?: throw XlsxFailure.invalid("${args.path("colors")} is required: two or three colors '#RRGGBB'")
                if (colorList.size !in 2..3) throw XlsxFailure.invalid("${args.path("colors")} must hold two or three colors, not ${colorList.size}")
                val colors = colorList.mapIndexed { i, it -> RuleArgs.color(it ?: "null", "${args.path("colors")}[$i]") }
                val points = points(args, colors.size, false) ?: defaultScalePoints(colors.size)
                base.copy(colors = colors, points = points)
            }
            DATA_BAR -> {
                args.known(COMMON_KEYS + listOf("color", "showValue", "points"))
                val points = points(args, 2, false) ?: listOf(CfPoint(MIN), CfPoint(MAX))
                base.copy(colors = listOf(args.color("color") ?: DEFAULT_BAR_COLOR), showValue = args.boolean("showValue") ?: true, points = points)
            }
            ICON_SET -> {
                args.known(COMMON_KEYS + listOf("set", "reverse", "showValue", "points"))
                val set = args.choice("set", ICON_SET_INPUT) ?: DEFAULT_ICON_SET
                val count = ICON_SETS.getValue(set)
                val points = points(args, count, true) ?: defaultIconPoints(count)
                base.copy(iconSet = set, reverse = args.boolean("reverse") ?: false, showValue = args.boolean("showValue") ?: true, points = points)
            }
            else -> throw IllegalStateException(type)
        }
    }

    private fun defaultScalePoints(count: Int): List<CfPoint> =
        if (count == 2) listOf(CfPoint(MIN), CfPoint(MAX)) else listOf(CfPoint(MIN), CfPoint(PERCENTILE, "50"), CfPoint(MAX))

    /** Excel's default thresholds of an icon set: percent 0, 33, 67 for three icons and so on. zh-CN: Excel 图标集的默认阈值. */
    private fun defaultIconPoints(count: Int): List<CfPoint> =
        (0 until count).map { CfPoint(PERCENT, Math.round(100.0 * it / count).toString()) }

    private fun points(args: RuleArgs, count: Int, icons: Boolean): List<CfPoint>? {
        val list = args.list("points") ?: return null
        val label = args.path("points")
        if (list.size != count) throw XlsxFailure.invalid("$label must hold $count thresholds, not ${list.size}")
        return list.mapIndexed { i, item -> point(item, "$label[$i]", icons) }
    }

    private fun point(value: Any?, label: String, icons: Boolean): CfPoint {
        if (value is String) {
            if (value == MIN || value == MAX) return CfPoint(value)
            throw XlsxFailure.invalid("$label \"$value\" is not 'min', 'max' or an object { type, value }")
        }
        val args = RuleArgs.of(value, label)
        args.known(if (icons) listOf("type", "value", "gte") else listOf("type", "value"))
        val type = args.choice("type", POINT_TYPES.associateWith { it }) ?: throw XlsxFailure.invalid("${args.path("type")} is required; one of ${POINT_TYPES.joinToString(", ")}")
        val gte = args.boolean("gte") ?: true
        if (type == MIN || type == MAX) {
            args.forbid("value", "with type \"$type\"")
            return CfPoint(type, gte = gte)
        }
        val raw = args.required("value")
        val path = args.path("value")
        val text = when {
            type == FORMULA -> RuleValues.formula(raw, path)
            raw is String && raw.startsWith("=") -> RuleValues.formula(raw, path)
            else -> {
                val number = RuleArgs.number(raw, path)
                if ((type == PERCENT || type == PERCENTILE) && (number < 0.0 || number > 100.0)) {
                    throw XlsxFailure.invalid("$path ${RuleValues.numberText(number)} must be from 0 to 100 for type \"$type\"")
                }
                RuleValues.numberText(number)
            }
        }
        return CfPoint(type, text, gte)
    }

    /** A threshold value read back: a number, or `'=' + formula`. zh-CN: 读回的阈值: 数字或 `'=' + 公式`. */
    fun pointValue(text: String): Any {
        val value = RuleValues.operandValue(text)
        return if (value is Double) value else "=" + text.trim()
    }

    /** Formula texts of [rule] to check before it is written, with their labels. zh-CN: [rule] 写入前要检查的公式文本及标签. */
    private fun formulas(rule: CfRule, label: String): List<Pair<String, String>> = buildList {
        when (rule.type) {
            CELL_IS -> rule.formulas.forEachIndexed { i, f -> add(f to "$label.${if (i == 0) "value" else "value2"}") }
            EXPRESSION -> add(rule.formulas[0] to "$label.formula")
        }
        rule.points.forEachIndexed { i, point ->
            if (point.value != null && RuleValues.operandValue(point.value) !is Double) add(point.value to "$label.points[$i].value")
        }
    }

    // ---------------------------------------------------------------- add

    /**
     * Adds [given] for [ranges] of [sheet]. Function names are first written as the file stores them (Q214 (a), Q234 (a),
     * decision D409), as cell formulas are: an xls needs its hidden names before the formula is parsed.
     * zh-CN: 为 [sheet] 的 [ranges] 添加 [given]. 函数名先改成文件保存的写法 (Q214 (a), Q234 (a), 决策 D409), 与单元格公式相同: xls 要在解析公式
     * 之前建好隐藏名称.
     */
    fun add(workbook: Workbook, sheet: Sheet, ranges: List<CellRange>, given: CfRule, label: String, extension: Boolean = false) {
        val sheetIndex = workbook.getSheetIndex(sheet)
        val rule = given.copy(
            formulas = given.formulas.map { XlsFutureFunctions.prepare(workbook, it) },
            points = given.points.map { point -> point.value?.let { point.copy(value = XlsFutureFunctions.prepare(workbook, it)) } ?: point },
        )
        for ((formula, path) in formulas(rule, label)) RuleValues.check(workbook, sheetIndex, formula, FormulaType.CELL, path)
        when {
            workbook is XSSFWorkbook && sheet is XSSFSheet -> {
                addXlsx(workbook, sheet, ranges, rule)
                // A copy of an x14 rule goes back into the extension (Q233 (b), D413). zh-CN: x14 规则的副本放回扩展 (Q233 (b), D413).
                if (extension) X14Rules.moveFormatting(workbook, sheet.ctWorksheet, sheet.ctWorksheet.sizeOfConditionalFormattingArray() - 1)
            }
            workbook is HSSFWorkbook && sheet is HSSFSheet -> addXls(workbook, sheet, ranges, rule, label)
            else -> throw XlsxFailure.unsupported("conditional formats need an xlsx or xls workbook")
        }
    }

    private fun addXlsx(workbook: XSSFWorkbook, sheet: XSSFSheet, ranges: List<CellRange>, rule: CfRule) {
        val worksheet = sheet.ctWorksheet
        val existing = worksheet.conditionalFormattingList.flatMap { it.cfRuleList }
        // x14 rules share the priorities (Q233 (b), D413). zh-CN: x14 规则共用优先级 (Q233 (b), D413).
        val extensions = X14Rules.formattings(worksheet).flatMap { it.rules }
        val priority = if (rule.priority == null) {
            maxOf(existing.maxOfOrNull { it.priority } ?: 0, extensions.maxOfOrNull { X14Rules.priority(it) ?: 0 } ?: 0) + 1
        } else {
            existing.filter { it.priority >= rule.priority }.forEach { it.priority = it.priority + 1 }
            extensions.forEach { x -> X14Rules.priority(x)?.takeIf { it >= rule.priority }?.let { X14Rules.setPriority(x, it + 1) } }
            rule.priority
        }
        val formatting = worksheet.addNewConditionalFormatting()
        formatting.setSqref(ranges.map(RuleRanges::sqref))
        val ct = formatting.addNewCfRule()
        ct.type = STCfType.Enum.forString(rule.type)
        ct.priority = priority
        if (rule.stopIfTrue) ct.stopIfTrue = true
        when (rule.type) {
            CELL_IS -> {
                ct.operator = STConditionalFormattingOperator.Enum.forString(OPERATORS.getValue(rule.operator!!))
                rule.formulas.forEach(ct::addFormula)
            }
            EXPRESSION -> ct.addFormula(rule.formulas[0])
            TOP10 -> {
                ct.rank = rule.rank.toLong()
                if (rule.bottom) ct.bottom = true
                if (rule.percent) ct.percent = true
            }
            COLOR_SCALE -> {
                val scale = ct.addNewColorScale()
                rule.points.forEach { cfvo(scale.addNewCfvo(), it, false) }
                rule.colors.forEach { scale.addNewColor().rgb = RuleStyle.argb(it) }
            }
            DATA_BAR -> {
                val bar = ct.addNewDataBar()
                rule.points.forEach { cfvo(bar.addNewCfvo(), it, false) }
                bar.addNewColor().rgb = RuleStyle.argb(rule.colors[0])
                if (!rule.showValue) bar.showValue = false
            }
            ICON_SET -> {
                val icons = ct.addNewIconSet()
                icons.iconSet = STIconSetType.Enum.forString(rule.iconSet)
                rule.points.forEach { cfvo(icons.addNewCfvo(), it, true) }
                if (rule.reverse) icons.reverse = true
                if (!rule.showValue) icons.showValue = false
            }
        }
        if (rule.type in STYLED && !rule.style.isEmpty) {
            ct.dxfId = (workbook.stylesSource.putDxf(rule.style.toDxf(workbook)) - 1).toLong()
        }
    }

    private fun cfvo(cfvo: CTCfvo, point: CfPoint, icons: Boolean) {
        cfvo.type = STCfvoType.Enum.forString(point.type)
        point.value?.let { cfvo.`val` = it }
        if (icons && !point.gte) cfvo.gte = false
    }

    private fun addXls(workbook: HSSFWorkbook, sheet: HSSFSheet, ranges: List<CellRange>, rule: CfRule, label: String) {
        if (rule.type !in XLS_TYPES) throw XlsxFailure.unsupported("conditional format type \"${rule.type}\" needs xlsx; xls takes ${XLS_TYPES.joinToString(", ")}")
        val formatting = sheet.sheetConditionalFormatting
        val created = when (rule.type) {
            CELL_IS -> {
                val code = XLS_OPERATORS.getValue(rule.operator!!)
                if (rule.formulas.size == 2) {
                    formatting.createConditionalFormattingRule(code, rule.formulas[0], rule.formulas[1])
                } else {
                    formatting.createConditionalFormattingRule(code, rule.formulas[0])
                }
            }
            else -> formatting.createConditionalFormattingRule(rule.formulas[0])
        }
        rule.style.applyTo(created, workbook, "$label.style")
        val regions = ranges.map(RuleRanges::address).toTypedArray()
        val count = formatting.numConditionalFormattings
        var insertAt = count
        if (rule.priority != null) {
            var position = 1
            for (i in 0 until count) {
                if (position >= rule.priority) {
                    insertAt = i
                    break
                }
                position += formatting.getConditionalFormattingAt(i).numberOfRules
            }
        }
        // POI parsed the formulas as text relative to the box of the ranges; the file holds offsets (D321).
        // zh-CN: POI 把公式解析为相对区域外接框的文本; 文件中存的是偏移 (D321).
        if (insertAt == count) {
            XlsRuleFormulas.storeFormatting(sheet, formatting.addConditionalFormatting(regions, created))
            return
        }
        // xls keeps the order of the list; rebuild it with the new rule in place. The copies of the other rules keep
        // their stored formulas. zh-CN: xls 按列表顺序生效, 重建列表并把新规则放到位. 其他规则的副本保留其已存储的公式.
        val existing = (0 until count).map { formatting.getConditionalFormattingAt(it) }
        for (i in count - 1 downTo 0) formatting.removeConditionalFormatting(i)
        existing.take(insertAt).forEach { formatting.addConditionalFormatting(it) }
        XlsRuleFormulas.storeFormatting(sheet, formatting.addConditionalFormatting(regions, created))
        existing.drop(insertAt).forEach { formatting.addConditionalFormatting(it) }
    }

    // ---------------------------------------------------------------- read

    /** A rule of a sheet with the areas it applies to. zh-CN: 工作表中的一条规则及其作用区域. */
    internal class Located(
        val ranges: List<CellRange>?,
        val rawRange: String,
        val rule: CfRule,
        val formattingIndex: Int,
        val ruleIndex: Int,
        /** The rule is kept in the x14 extension of the sheet (Q233 (b), D413). zh-CN: 规则保存在工作表的 x14 扩展中 (Q233 (b), D413). */
        val extension: Boolean = false,
    )

    /**
     * Formatting indexes of x14 rules start here, after any of the 2007 elements (Q233 (b), D413).
     * zh-CN: x14 规则的格式索引从这里开始, 排在 2007 元素的全部索引之后 (Q233 (b), D413).
     */
    const val EXTENSION_INDEX = 1 shl 20

    /** The rules of [sheet], sorted by priority. zh-CN: [sheet] 的规则, 按优先级排序. */
    fun list(workbook: Workbook, sheet: Sheet, limits: SheetLimits): List<Located> = when {
        workbook is XSSFWorkbook && sheet is XSSFSheet -> listXlsx(workbook, sheet, limits)
        workbook is HSSFWorkbook && sheet is HSSFSheet -> listXls(workbook, sheet, limits)
        else -> emptyList()
    }

    /** `[{ range, rule }]` of `conditionalFormats`. zh-CN: `conditionalFormats` 的 `[{ range, rule }]`. */
    fun read(workbook: Workbook, sheet: Sheet, limits: SheetLimits): List<Map<String, Any?>> =
        list(workbook, sheet, limits).map { mapOf("range" to it.rawRange, "rule" to it.rule.toMap()) }

    private fun listXlsx(workbook: XSSFWorkbook, sheet: XSSFSheet, limits: SheetLimits): List<Located> {
        val located = ArrayList<Located>()
        sheet.ctWorksheet.conditionalFormattingList.forEachIndexed { fi, formatting ->
            val sqref = formatting.sqref.orEmpty().map { it.toString() }
            val ranges = parseRanges(sqref, limits)
            val raw = ranges?.let { RuleRanges.text(it, limits) } ?: sqref.joinToString(" ")
            formatting.cfRuleList.forEachIndexed { ri, ct -> located += Located(ranges, raw, xlsxRule(ct, workbook), fi, ri) }
        }
        // The x14 rules share the priorities of the 2007 ones; the companions of data bars are no rules (Q233 (b), D413).
        // zh-CN: x14 规则与 2007 规则共用优先级; 数据条的配套规则不是规则 (Q233 (b), D413).
        val companions = X14Rules.companions(sheet.ctWorksheet)
        X14Rules.formattings(sheet.ctWorksheet).forEachIndexed { fi, formatting ->
            val ranges = parseRanges(formatting.sqref, limits)
            val raw = ranges?.let { RuleRanges.text(it, limits) } ?: formatting.sqref.joinToString(" ")
            formatting.rules.forEachIndexed { ri, rule ->
                if (X14Rules.isCompanion(rule, companions)) return@forEachIndexed
                val ct = X14Rules.cfRule(rule)
                located += Located(ranges, raw, xlsxRule(ct, workbook, X14Rules.dxf(rule), rule.xmlText()), EXTENSION_INDEX + fi, ri, extension = true)
            }
        }
        return located.sortedWith(compareBy { it.rule.priority ?: Int.MAX_VALUE })
    }

    private fun parseRanges(sqref: List<String>, limits: SheetLimits): List<CellRange>? = try {
        RuleRanges.fromSqref(sqref, limits).takeIf { it.isNotEmpty() }
    } catch (e: XlsxFailure) {
        null
    }

    /**
     * The rule of an xlsx `cfRule`; an x14 rule gives its inline style [inline] and its own XML [raw] (Q233 (b), D413).
     * zh-CN: xlsx `cfRule` 的规则; x14 规则给出其内联样式 [inline] 与其自身的 XML [raw] (Q233 (b), D413).
     */
    fun xlsxRule(ct: CTCfRule, workbook: XSSFWorkbook, inline: CTDxf? = null, raw: String? = null): CfRule {
        val priority = ct.priority
        val stopIfTrue = ct.isSetStopIfTrue && ct.stopIfTrue
        val style = when {
            inline != null -> RuleStyle.fromDxf(inline, workbook)
            ct.isSetDxfId -> RuleStyle.fromDxf(dxf(workbook, ct.dxfId), workbook)
            else -> RuleStyle()
        }
        val unknown = CfRule(UNKNOWN, priority, stopIfTrue, style, description = describe(raw ?: ct.xmlText()))
        val type = if (ct.isSetType) ct.type.toString() else return unknown
        val base = CfRule(type, priority, stopIfTrue, if (type in STYLED) style else RuleStyle())
        val formulas = ct.formulaList.toList()
        return when (type) {
            CELL_IS -> {
                val operator = if (ct.isSetOperator) OPERATOR_NAMES[ct.operator.toString()] else null
                val needed = if (operator in TWO_OPERANDS) 2 else 1
                if (operator == null || formulas.size != needed) unknown else base.copy(operator = operator, formulas = formulas)
            }
            EXPRESSION -> if (formulas.size == 1) base.copy(formulas = formulas) else unknown
            TOP10 -> base.copy(
                rank = if (ct.isSetRank) ct.rank.toInt() else CfRule.DEFAULT_RANK,
                bottom = ct.isSetBottom && ct.bottom,
                percent = ct.isSetPercent && ct.percent,
            )
            DUPLICATE_VALUES, UNIQUE_VALUES -> base
            COLOR_SCALE -> {
                if (!ct.isSetColorScale) return unknown
                val scale = ct.colorScale
                val colors = scale.colorList.map { RuleStyle.rgb(it, workbook) }
                val points = scale.cfvoList.map(::xlsxPoint)
                if (points.size !in 2..3 || colors.size != points.size || colors.any { it == null } || points.any { it == null }) unknown
                else base.copy(colors = colors.map { it!! }, points = points.map { it!! })
            }
            DATA_BAR -> {
                if (!ct.isSetDataBar) return unknown
                val bar = ct.dataBar
                val color = RuleStyle.rgb(bar.color, workbook)
                val points = bar.cfvoList.map(::xlsxPoint)
                if (color == null || points.size != 2 || points.any { it == null }) unknown
                else base.copy(colors = listOf(color), points = points.map { it!! }, showValue = !bar.isSetShowValue || bar.showValue)
            }
            ICON_SET -> {
                if (!ct.isSetIconSet) return unknown
                val icons = ct.iconSet
                val set = if (icons.isSetIconSet) icons.iconSet.toString() else DEFAULT_ICON_SET
                val points = icons.cfvoList.map(::xlsxPoint)
                if (ICON_SETS[set] != points.size || points.any { it == null }) unknown
                else base.copy(
                    iconSet = set,
                    points = points.map { it!! },
                    reverse = icons.isSetReverse && icons.reverse,
                    showValue = !icons.isSetShowValue || icons.showValue,
                )
            }
            else -> unknown
        }
    }

    private fun dxf(workbook: XSSFWorkbook, id: Long) = workbook.stylesSource.let { styles ->
        if (id < 0 || id >= styles._getDXfsSize()) null else styles.getDxfAt(id.toInt())
    }

    private fun xlsxPoint(cfvo: CTCfvo): CfPoint? {
        val type = cfvo.type?.toString() ?: return null
        if (type !in POINT_TYPES) return null
        val gte = !cfvo.isSetGte || cfvo.gte
        if (type == MIN || type == MAX) return CfPoint(type, gte = gte)
        val value = if (cfvo.isSetVal) cfvo.`val` else return null
        return CfPoint(type, value.trim().removePrefix("="), gte)
    }

    private fun describe(text: String): String {
        return if (text.length <= MAX_DESCRIPTION) text else text.substring(0, MAX_DESCRIPTION) + "..."
    }

    private fun listXls(workbook: HSSFWorkbook, sheet: HSSFSheet, limits: SheetLimits): List<Located> {
        val formatting = sheet.sheetConditionalFormatting
        val located = ArrayList<Located>()
        var position = 0
        for (fi in 0 until formatting.numConditionalFormattings) {
            val cf = formatting.getConditionalFormattingAt(fi)
            val records = XlsRuleFormulas.formatting(sheet, fi)
            val anchor = XlsRuleFormulas.anchor(cf.formattingRanges)
            val ranges = cf.formattingRanges.map(RuleRanges::fromAddress)
            val raw = RuleRanges.text(ranges, limits)
            for (ri in 0 until cf.numberOfRules) {
                position++
                val record = records.getRule(ri)
                located += Located(ranges, raw, xlsRule(cf.getRule(ri), record, XlsRuleFormulas.texts(workbook, record, anchor), workbook, position), fi, ri)
            }
        }
        return located
    }

    /**
     * The rule of an xls conditional format record ([record]), [formulas] being the texts of its two formulas (D321) and
     * [position] its priority.
     * zh-CN: xls 条件格式记录 ([record]) 的规则, [formulas] 为其两个公式的文本 (D321), [position] 即其优先级.
     */
    private fun xlsRule(rule: HSSFConditionalFormattingRule, record: CFRuleBase, formulas: Pair<String?, String?>, workbook: HSSFWorkbook, position: Int): CfRule {
        val stopIfTrue = rule.stopIfTrue
        val conditionType = rule.conditionType
        val unknown = CfRule(
            UNKNOWN, position, stopIfTrue, RuleStyle.fromHssf(rule, record, workbook),
            description = "xls conditional format, condition type ${conditionType?.id} (${conditionType?.type})",
        )
        val base = CfRule(CELL_IS, position, stopIfTrue)
        return when (conditionType) {
            ConditionType.CELL_VALUE_IS -> {
                val operator = XLS_OPERATOR_NAMES[rule.comparisonOperation] ?: return unknown
                val texts = listOfNotNull(formulas.first, formulas.second.takeIf { operator in TWO_OPERANDS })
                if (texts.size != (if (operator in TWO_OPERANDS) 2 else 1)) unknown
                else base.copy(operator = operator, formulas = texts, style = RuleStyle.fromHssf(rule, record, workbook))
            }
            ConditionType.FORMULA -> formulas.first?.let { base.copy(type = EXPRESSION, formulas = listOf(it), style = RuleStyle.fromHssf(rule, record, workbook)) } ?: unknown
            ConditionType.COLOR_SCALE -> {
                val scale = rule.colorScaleFormatting ?: return unknown
                val points = scale.thresholds.map(::xlsPoint)
                val colors = scale.colors.map { rgb(it) }
                if (points.size !in 2..3 || colors.size != points.size || points.any { it == null } || colors.any { it == null }) unknown
                else base.copy(type = COLOR_SCALE, colors = colors.map { it!! }, points = points.map { it!! })
            }
            ConditionType.DATA_BAR -> {
                val bar = rule.dataBarFormatting ?: return unknown
                val color = rgb(bar.color)
                val points = listOf(xlsPoint(bar.minThreshold), xlsPoint(bar.maxThreshold))
                if (color == null || points.any { it == null }) unknown
                else base.copy(type = DATA_BAR, colors = listOf(color), points = points.map { it!! }, showValue = !bar.isIconOnly)
            }
            ConditionType.ICON_SET -> {
                val icons = rule.multiStateFormatting ?: return unknown
                val set = icons.iconSet?.let { set -> ICON_SETS.keys.firstOrNull { IconMultiStateFormatting.IconSet.byName(it) == set } } ?: return unknown
                val points = icons.thresholds.map(::xlsPoint)
                if (ICON_SETS[set] != points.size || points.any { it == null }) unknown
                else base.copy(type = ICON_SET, iconSet = set, points = points.map { it!! }, reverse = icons.isReversed, showValue = !icons.isIconOnly)
            }
            else -> unknown
        }
    }

    private fun xlsPoint(threshold: ConditionalFormattingThreshold?): CfPoint? {
        val rangeType = threshold?.rangeType ?: return null
        val type = POINT_TYPES.firstOrNull { ConditionalFormattingThreshold.RangeType.byName(it) == rangeType } ?: return null
        if (type == MIN || type == MAX) return CfPoint(type)
        val formula = threshold.formula?.takeIf { it.isNotBlank() }
        val value = formula ?: threshold.value?.let { RuleValues.numberText(it) } ?: return null
        return CfPoint(type, value.trim().removePrefix("="))
    }

    private fun rgb(color: Any?): Int? {
        val extended = color as? ExtendedColor ?: return null
        if (extended is HSSFExtendedColor && extended.isAuto) return null
        val bytes = extended.rgb ?: return null
        if (bytes.size < 3) return null
        val offset = bytes.size - 3
        return ((bytes[offset].toInt() and 0xFF) shl 16) or ((bytes[offset + 1].toInt() and 0xFF) shl 8) or (bytes[offset + 2].toInt() and 0xFF)
    }

    // ---------------------------------------------------------------- clear

    /**
     * Removes the cells of [cuts] from every conditional format of [sheet]; answers the number of rules that covered any
     * of them (each removed or narrowed).
     * zh-CN: 从 [sheet] 的每个条件格式中去掉 [cuts] 的单元格; 返回覆盖到其中任何单元格的规则数 (每条或被删除, 或被缩小).
     */
    fun clear(workbook: Workbook, sheet: Sheet, cuts: List<CellRange>, limits: SheetLimits): Int = when {
        workbook is XSSFWorkbook && sheet is XSSFSheet -> clearXlsx(sheet, cuts, limits)
        workbook is HSSFWorkbook && sheet is HSSFSheet -> clearXls(sheet, cuts)
        else -> 0
    }

    /** [ranges] without the cells of [cuts], null when none of them meets a cut. zh-CN: [ranges] 去掉 [cuts] 的单元格, 都不相交时为 null. */
    fun cut(ranges: List<CellRange>, cuts: List<CellRange>): List<CellRange>? {
        if (ranges.none { range -> cuts.any { RuleRanges.meets(range, it) } }) return null
        return cuts.fold(ranges) { rest, cut -> rest.flatMap { RuleRanges.subtract(it, cut) } }
    }

    private fun clearXlsx(sheet: XSSFSheet, cuts: List<CellRange>, limits: SheetLimits): Int {
        val worksheet = sheet.ctWorksheet
        var count = 0
        for (i in worksheet.sizeOfConditionalFormattingArray() - 1 downTo 0) {
            val formatting = worksheet.getConditionalFormattingArray(i)
            val ranges = parseRanges(formatting.sqref.orEmpty().map { it.toString() }, limits) ?: continue
            val rest = cut(ranges, cuts) ?: continue
            count += formatting.sizeOfCfRuleArray()
            if (rest.isEmpty()) {
                worksheet.removeConditionalFormatting(i)
            } else {
                formatting.setSqref(rest.map(RuleRanges::sqref))
                // The texts follow the new top-left corner (Q179 (a), D370). zh-CN: 文本随新的左上角移动 (Q179 (a), D370).
                val workbook = sheet.workbook
                val sheetIndex = workbook.getSheetIndex(sheet)
                for (rule in formatting.cfRuleArray) {
                    XlsxRuleFormulas.reanchor(workbook, sheetIndex, ranges, rest, { rule.formulaArray.toList() }) { at, text -> rule.setFormulaArray(at, text) }
                }
            }
        }
        // The x14 rules, companions of data bars included so they keep the ranges of their 2007 rules (Q233 (b), D413).
        // zh-CN: x14 规则, 含数据条的配套规则, 使其区域与其 2007 规则保持一致 (Q233 (b), D413).
        val companions = X14Rules.companions(worksheet)
        var removed = false
        for (formatting in X14Rules.formattings(worksheet)) {
            val ranges = parseRanges(formatting.sqref, limits) ?: continue
            val rest = cut(ranges, cuts) ?: continue
            val rules = formatting.rules
            count += rules.count { !X14Rules.isCompanion(it, companions) }
            if (rest.isEmpty()) {
                formatting.remove()
                removed = true
            } else {
                formatting.setSqref(rest.map(RuleRanges::sqref))
                val workbook = sheet.workbook
                val sheetIndex = workbook.getSheetIndex(sheet)
                for (rule in rules) {
                    XlsxRuleFormulas.reanchor(workbook, sheetIndex, ranges, rest, { X14Rules.formulas(rule) }) { at, text -> X14Rules.setFormula(rule, at, text) }
                }
            }
        }
        if (removed) X14Rules.tidy(worksheet)
        return count
    }

    private fun clearXls(sheet: HSSFSheet, cuts: List<CellRange>): Int {
        val formatting = sheet.sheetConditionalFormatting
        var count = 0
        for (i in formatting.numConditionalFormattings - 1 downTo 0) {
            val cf = formatting.getConditionalFormattingAt(i)
            val rest = cut(cf.formattingRanges.map(RuleRanges::fromAddress), cuts) ?: continue
            count += cf.numberOfRules
            if (rest.isEmpty()) formatting.removeConditionalFormatting(i) else cf.formattingRanges = rest.map(RuleRanges::address).toTypedArray()
        }
        return count
    }

}

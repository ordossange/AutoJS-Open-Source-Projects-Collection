package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.ConditionalFormattingEvaluator
import org.apache.poi.ss.formula.EvaluationConditionalFormatRule
import org.apache.poi.ss.formula.WorkbookEvaluatorProvider
import org.apache.poi.ss.usermodel.BorderFormatting
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.ColorScaleFormatting
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.ConditionFilterData
import org.apache.poi.ss.usermodel.ConditionFilterType
import org.apache.poi.ss.usermodel.ConditionType
import org.apache.poi.ss.usermodel.ConditionalFormatting
import org.apache.poi.ss.usermodel.ConditionalFormattingRule
import org.apache.poi.ss.usermodel.DataBarFormatting
import org.apache.poi.ss.usermodel.ExcelNumberFormat
import org.apache.poi.ss.usermodel.FontFormatting
import org.apache.poi.ss.usermodel.IconMultiStateFormatting
import org.apache.poi.ss.usermodel.PatternFormatting
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfRule

/**
 * The conditional formats of a workbook evaluated cell by cell, for the viewer (roadmap P3.1, Q5 (a), D87). `cellIs`,
 * `expression`, `top10`, `duplicateValues` and `uniqueValues` are decided by POI's `ConditionalFormattingEvaluator`
 * (priorities and `stopIfTrue` included, xls stopping at the first rule that holds, D86); the differential styles of
 * the rules that match are merged, the rule of the higher priority winning each property. Color scales, data bars and
 * icon sets are approximated here from the numbers of the rule's rectangles: thresholds `min`, `max`, `num`, `percent` and `percentile` (PERCENTILE.INC) are computed,
 * a `formula` threshold counts only when it is a plain number, and a cell that is not a number gets nothing. Results of
 * POI are cached per cell, the numbers of a rule per sheet; [invalidate] drops them after an edit. Not thread-safe:
 * callers serialize on the workbook, as for every other call.
 * zh-CN: 逐单元格求值工作簿的条件格式, 供查看器使用 (路线图 P3.1, Q5 (a), D87). `cellIs`, `expression`, `top10`,
 * `duplicateValues` 与 `uniqueValues` 由 POI 的 `ConditionalFormattingEvaluator` 判定 (含优先级与 `stopIfTrue`, xls 在第一条成立的规则处停止, D86); 匹配规则的差异样式
 * 合并, 每个属性取优先级较高的规则. 色阶, 数据条与图标集在此按规则各矩形内的数字近似: 计算 `min`, `max`, `num`, `percent` 与
 * `percentile` (PERCENTILE.INC) 阈值, `formula` 阈值只在其为纯数字时生效, 非数字的单元格不得到任何效果. POI 的结果按单元格缓存,
 * 规则的数字按工作表缓存; 编辑后由 [invalidate] 丢弃. 非线程安全: 调用方与其他调用一样在工作簿上串行.
 */
internal class RuleEvaluator(private val workbook: Workbook, private val limits: SheetLimits) {

    /**
     * What the rules give one cell: the merged differential [style], the [color] of a color scale (`0xRRGGBB`), a data
     * [bar] and an [icon]; null members are absent.
     * zh-CN: 规则赋予一个单元格的效果: 合并后的差异样式 [style], 色阶的颜色 [color] (`0xRRGGBB`), 数据条 [bar] 与图标 [icon]; 为 null
     * 的成员表示没有.
     */
    data class Look(val style: RuleStyle?, val color: Int?, val bar: Bar?, val icon: Icon?)

    /** A data bar filling [fraction] (0 - 1) of the cell in [color]. zh-CN: 以 [color] 填充单元格 [fraction] (0 - 1) 的数据条. */
    data class Bar(val fraction: Double, val color: Int, val showValue: Boolean)

    /** Icon [index] (0-based, `reverse` applied) of the icon set [set]. zh-CN: 图标集 [set] 的第 [index] 个图标 (0 基, 已应用 `reverse`). */
    data class Icon(val set: String, val index: Int, val showValue: Boolean)

    private val evaluator = Evaluator(workbook, workbook.creationHelper.createFormulaEvaluator() as WorkbookEvaluatorProvider)

    /** The rules of each sheet by (formatting index, rule index). zh-CN: 每个工作表的规则, 以 (格式索引, 规则索引) 为键. */
    private val rules = HashMap<String, Map<Pair<Int, Int>, ConditionalFormats.Located>>()

    /** The sorted numbers of each rule's rectangles, per sheet. zh-CN: 每个工作表中各规则矩形内数字的有序数组. */
    private val numbers = HashMap<String, HashMap<Pair<Int, Int>, DoubleArray>>()

    /** The look of the cell at 1-based [row] and [column] of [sheet]; null when no rule gives it anything. zh-CN: [sheet] 中 1 基 [row] 行 [column] 列单元格的效果; 没有规则作用时为 null. */
    fun evaluate(sheet: Sheet, row: Int, column: Int): Look? {
        val matched = try {
            evaluator.getConditionalFormattingForCell(CellReference(sheet.sheetName, row - 1, column - 1, false, false))
        } catch (e: RuntimeException) {
            // A formula POI cannot evaluate leaves the cell plain. zh-CN: POI 无法求值的公式使单元格保持原样.
            return null
        }
        if (matched.isEmpty()) return null
        val located = located(sheet)
        var style: RuleStyle? = null
        var color: Int? = null
        var bar: Bar? = null
        var icon: Icon? = null
        for (match in matched) {
            val key = match.formattingIndex to match.ruleIndex
            val rule = located[key]?.rule ?: continue
            when (rule.type) {
                ConditionalFormats.COLOR_SCALE -> if (color == null) color = number(sheet, row, column)?.let { scaleColor(rule, it, values(sheet, key)) }
                ConditionalFormats.DATA_BAR -> if (bar == null) bar = number(sheet, row, column)?.let { dataBar(rule, it, values(sheet, key)) }
                ConditionalFormats.ICON_SET -> if (icon == null) icon = number(sheet, row, column)?.let { iconOf(rule, it, values(sheet, key)) }
                in ConditionalFormats.STYLED -> if (!rule.style.isEmpty) style = style?.let { merge(it, rule.style) } ?: rule.style
            }
        }
        return if (style == null && color == null && bar == null && icon == null) null else Look(style, color, bar, icon)
    }

    /**
     * Drops what was cached for [sheet], or for every sheet when null; call it after an edit of the sheet.
     * zh-CN: 丢弃 [sheet] (为 null 时为所有工作表) 的缓存; 在编辑该工作表后调用.
     */
    fun invalidate(sheet: Sheet? = null) {
        if (sheet == null) {
            rules.clear()
            numbers.clear()
        } else {
            rules.remove(sheet.sheetName)
            numbers.remove(sheet.sheetName)
        }
        // POI keeps one cache for the whole workbook. zh-CN: POI 对整个工作簿只有一份缓存.
        evaluator.clearAllCachedValues()
        evaluator.clearAllCachedFormats()
    }

    private fun located(sheet: Sheet): Map<Pair<Int, Int>, ConditionalFormats.Located> = rules.getOrPut(sheet.sheetName) {
        ConditionalFormats.list(workbook, sheet, limits).associateBy { it.formattingIndex to it.ruleIndex }
    }

    private fun values(sheet: Sheet, key: Pair<Int, Int>): DoubleArray = numbers.getOrPut(sheet.sheetName) { HashMap() }.getOrPut(key) {
        val ranges = located(sheet)[key]?.ranges ?: return@getOrPut DoubleArray(0)
        val found = ArrayList<Double>()
        for (range in ranges) {
            val first = maxOf(range.firstRow, sheet.firstRowNum + 1)
            val last = minOf(range.lastRow, sheet.lastRowNum + 1)
            for (r in first..last) {
                val row = sheet.getRow(r - 1) ?: continue
                val left = maxOf(range.firstColumn, row.firstCellNum + 1)
                val right = minOf(range.lastColumn, row.lastCellNum.toInt())
                for (c in left..right) numberOf(row.getCell(c - 1))?.let(found::add)
            }
        }
        found.toDoubleArray().also { it.sort() }
    }

    private fun number(sheet: Sheet, row: Int, column: Int): Double? = numberOf(sheet.getRow(row - 1)?.getCell(column - 1))

    private fun numberOf(cell: Cell?): Double? = when {
        cell == null -> null
        cell.cellType == CellType.NUMERIC -> cell.numericCellValue
        cell.cellType == CellType.FORMULA && cell.cachedFormulaResultType == CellType.NUMERIC -> cell.numericCellValue
        else -> null
    }

    private fun scaleColor(rule: CfRule, value: Double, values: DoubleArray): Int? {
        if (rule.colors.size != rule.points.size || rule.colors.size < 2) return null
        val thresholds = rule.points.map { threshold(it, values) ?: return null }
        if (value <= thresholds.first()) return rule.colors.first()
        if (value >= thresholds.last()) return rule.colors.last()
        for (i in 0 until thresholds.size - 1) {
            val low = thresholds[i]
            val high = thresholds[i + 1]
            if (value <= high) {
                val fraction = if (high > low) (value - low) / (high - low) else 0.0
                return blend(rule.colors[i], rule.colors[i + 1], fraction)
            }
        }
        return rule.colors.last()
    }

    private fun dataBar(rule: CfRule, value: Double, values: DoubleArray): Bar? {
        if (rule.points.size != 2) return null
        val low = threshold(rule.points[0], values) ?: return null
        val high = threshold(rule.points[1], values) ?: return null
        val fraction = when {
            high > low -> ((value - low) / (high - low)).coerceIn(0.0, 1.0)
            value >= high -> 1.0
            else -> 0.0
        }
        return Bar(fraction, rule.colors.firstOrNull() ?: ConditionalFormats.DEFAULT_BAR_COLOR, rule.showValue)
    }

    private fun iconOf(rule: CfRule, value: Double, values: DoubleArray): Icon? {
        val set = rule.iconSet ?: return null
        val count = ConditionalFormats.ICON_SETS[set] ?: rule.points.size
        if (rule.points.size != count || count < 2) return null
        var index = 0
        for (k in 1 until count) {
            val point = rule.points[k]
            val threshold = threshold(point, values) ?: return null
            if (if (point.gte) value >= threshold else value > threshold) index = k
        }
        return Icon(set, if (rule.reverse) count - 1 - index else index, rule.showValue)
    }

    private fun threshold(point: CfPoint, values: DoubleArray): Double? {
        if (values.isEmpty()) return null
        val min = values.first()
        val max = values.last()
        val number = point.value?.trim()?.toDoubleOrNull()
        return when (point.type) {
            ConditionalFormats.MIN -> min
            ConditionalFormats.MAX -> max
            "percent" -> number?.let { min + (max - min) * it / 100.0 }
            "percentile" -> number?.let { percentile(values, it / 100.0) }
            else -> number
        }
    }

    /** PERCENTILE.INC of sorted [values]. zh-CN: 有序 [values] 的 PERCENTILE.INC. */
    private fun percentile(values: DoubleArray, p: Double): Double {
        val rank = p.coerceIn(0.0, 1.0) * (values.size - 1)
        val below = Math.floor(rank).toInt()
        val above = minOf(below + 1, values.size - 1)
        return values[below] + (values[above] - values[below]) * (rank - below)
    }

    private fun blend(from: Int, to: Int, fraction: Double): Int {
        fun channel(shift: Int): Int {
            val a = (from shr shift) and 0xFF
            val b = (to shr shift) and 0xFF
            return (a + Math.round((b - a) * fraction).toInt()).coerceIn(0, 255) shl shift
        }
        return channel(16) or channel(8) or channel(0)
    }

    /** [higher] over [lower]: each property from the rule of the higher priority. zh-CN: [higher] 叠在 [lower] 之上: 每个属性取优先级较高的规则. */
    private fun merge(higher: RuleStyle, lower: RuleStyle): RuleStyle = RuleStyle(
        fontColor = higher.fontColor ?: lower.fontColor,
        bold = higher.bold ?: lower.bold,
        italic = higher.italic ?: lower.italic,
        fill = higher.fill ?: lower.fill,
        borders = lower.borders + higher.borders,
        numFmt = higher.numFmt ?: lower.numFmt,
    )

    /**
     * POI's evaluator with the formulas of xls rules as text. POI evaluates a formula text relative to the top-left corner
     * of the range that holds the cell, so each range of an xls rule becomes a rule of its own whose texts are anchored
     * there (D321). The texts of xlsx rules are anchored at the top-left corner of the box around all ranges (D322), so
     * each range of a rule with more than one, unless the rule compares the cells of all ranges (top 10, duplicates,
     * above average), becomes a rule of its own with its texts moved to that range's corner (Q179 (a), D370); other xlsx
     * rules are left to POI.
     * zh-CN: 让 xls 规则的公式以文本参与求值的 POI 求值器. POI 按包含该单元格的区域左上角求值公式文本, 因此 xls 规则的每个区域各自成为一条规则,
     * 其文本锚定在该处 (D321). xlsx 规则的文本锚定在全部区域外接框的左上角 (D322), 因此有多个区域的规则 (比较全部区域单元格的前 N 项, 重复值,
     * 高于平均值除外) 的每个区域各自成为一条规则, 文本移到该区域的左上角 (Q179 (a), D370); 其他 xlsx 规则交给 POI.
     */
    private class Evaluator(workbook: Workbook, provider: WorkbookEvaluatorProvider) : ConditionalFormattingEvaluator(workbook, provider) {

        private val xls = HashMap<String, List<EvaluationConditionalFormatRule>>()

        private val xlsx = HashMap<String, List<EvaluationConditionalFormatRule>>()

        override fun getRules(sheet: Sheet): List<EvaluationConditionalFormatRule> {
            if (sheet is XSSFSheet) return xlsxRules(sheet)
            if (sheet !is HSSFSheet) return super.getRules(sheet)
            return xls.getOrPut(sheet.sheetName) {
                val workbook = sheet.workbook as HSSFWorkbook
                val formatting = sheet.sheetConditionalFormatting
                val rules = ArrayList<EvaluationConditionalFormatRule>()
                for (fi in 0 until formatting.numConditionalFormattings) {
                    val cf = formatting.getConditionalFormattingAt(fi)
                    val records = XlsRuleFormulas.formatting(sheet, fi)
                    for (ri in 0 until cf.numberOfRules) {
                        for (region in cf.formattingRanges) {
                            val (formula1, formula2) = XlsRuleFormulas.texts(workbook, records.getRule(ri), XlsRuleFormulas.anchor(region))
                            val rule = Anchored(cf.getRule(ri), formula1, formula2)
                            rules += EvaluationConditionalFormatRule(workbookEvaluator, sheet, cf, fi, rule, ri, arrayOf(region))
                        }
                    }
                }
                rules.sorted()
            }
        }

        private fun xlsxRules(sheet: XSSFSheet): List<EvaluationConditionalFormatRule> = xlsx.getOrPut(sheet.sheetName) {
            val workbook = sheet.workbook
            val sheetIndex = workbook.getSheetIndex(sheet)
            val formatting = sheet.sheetConditionalFormatting
            val rules = ArrayList<EvaluationConditionalFormatRule>()
            for (fi in 0 until formatting.numConditionalFormattings) {
                val cf = formatting.getConditionalFormattingAt(fi)
                val regions = cf.formattingRanges
                val top = regions.minOfOrNull { it.firstRow } ?: 0
                val left = regions.minOfOrNull { it.firstColumn } ?: 0
                for (ri in 0 until cf.numberOfRules) {
                    val rule = cf.getRule(ri)
                    if (regions.size < 2 || !perCell(rule)) {
                        rules += EvaluationConditionalFormatRule(workbookEvaluator, sheet, cf, fi, rule, ri, regions)
                        continue
                    }
                    for (region in regions) {
                        fun moved(text: String?) =
                            text?.let { XlsxRuleFormulas.moved(workbook, sheetIndex, it, region.firstRow - top, region.firstColumn - left) }
                        val anchored = Anchored(rule, moved(rule.formula1), moved(rule.formula2))
                        rules += EvaluationConditionalFormatRule(workbookEvaluator, sheet, cf, fi, anchored, ri, arrayOf(region))
                    }
                }
            }
            rules += extensionRules(sheet, sheetIndex)
            rules.sorted()
        }

        /**
         * The x14 rules of [sheet] (Q233 (b), D413), keyed like `ConditionalFormats.list` and split by range as above.
         * Rules of types POI decides by a filter (top 10, duplicates) are left out: Excel keeps them in the 2007 elements.
         * zh-CN: [sheet] 的 x14 规则 (Q233 (b), D413), 键与 `ConditionalFormats.list` 相同, 按区域拆分的方式同上. POI 以筛选判定的类型 (前 N 项,
         * 重复值) 不在内: Excel 把它们保存在 2007 元素中.
         */
        private fun extensionRules(sheet: XSSFSheet, sheetIndex: Int): List<EvaluationConditionalFormatRule> {
            val worksheet = sheet.ctWorksheet
            val companions = X14Rules.companions(worksheet)
            val rules = ArrayList<EvaluationConditionalFormatRule>()
            X14Rules.formattings(worksheet).forEachIndexed { fi, formatting ->
                val regions = formatting.addresses.toTypedArray()
                if (regions.isEmpty()) return@forEachIndexed
                val holder = ExtensionFormatting(regions)
                val index = ConditionalFormats.EXTENSION_INDEX + fi
                val top = regions.minOf { it.firstRow }
                val left = regions.minOf { it.firstColumn }
                formatting.rules.forEachIndexed { ri, x ->
                    if (X14Rules.isCompanion(x, companions)) return@forEachIndexed
                    val ct = X14Rules.cfRule(x)
                    val type = EXTENSION_TYPES[ct.type?.toString()] ?: return@forEachIndexed
                    val texts = ct.formulaList
                    if (regions.size < 2 || type !in PER_CELL_TYPES) {
                        rules += EvaluationConditionalFormatRule(workbookEvaluator, sheet, holder, index, ExtensionRule(ct, type, texts.getOrNull(0), texts.getOrNull(1)), ri, regions)
                        return@forEachIndexed
                    }
                    for (region in regions) {
                        fun moved(text: String?) =
                            text?.let { XlsxRuleFormulas.moved(sheet.workbook, sheetIndex, it, region.firstRow - top, region.firstColumn - left) }
                        val rule = ExtensionRule(ct, type, moved(texts.getOrNull(0)), moved(texts.getOrNull(1)))
                        rules += EvaluationConditionalFormatRule(workbookEvaluator, sheet, holder, index, rule, ri, arrayOf(region))
                    }
                }
            }
            return rules
        }

        /** Whether [rule] tests each cell alone, so its ranges can be evaluated apart. zh-CN: [rule] 是否逐个单元格判定, 因而各区域可以分开求值. */
        private fun perCell(rule: ConditionalFormattingRule): Boolean = when (rule.conditionType) {
            ConditionType.CELL_VALUE_IS, ConditionType.FORMULA -> true
            ConditionType.FILTER -> rule.conditionFilterType !in AGGREGATE
            else -> false
        }

        override fun clearAllCachedFormats() {
            super.clearAllCachedFormats()
            xls.clear()
            xlsx.clear()
        }

        private companion object {
            val EXTENSION_TYPES = mapOf(
                ConditionalFormats.CELL_IS to ConditionType.CELL_VALUE_IS,
                ConditionalFormats.EXPRESSION to ConditionType.FORMULA,
                ConditionalFormats.COLOR_SCALE to ConditionType.COLOR_SCALE,
                ConditionalFormats.DATA_BAR to ConditionType.DATA_BAR,
                ConditionalFormats.ICON_SET to ConditionType.ICON_SET,
            )
            val PER_CELL_TYPES = setOf(ConditionType.CELL_VALUE_IS, ConditionType.FORMULA)
            val AGGREGATE = setOf(
                ConditionFilterType.TOP_10, ConditionFilterType.UNIQUE_VALUES, ConditionFilterType.DUPLICATE_VALUES,
                ConditionFilterType.ABOVE_AVERAGE,
            )
        }

    }

    /** The ranges of an x14 conditional formatting for POI's evaluator. zh-CN: 供 POI 求值器使用的 x14 条件格式区域. */
    private class ExtensionFormatting(private val regions: Array<CellRangeAddress>) : ConditionalFormatting {
        override fun getFormattingRanges(): Array<CellRangeAddress> = regions
        override fun setFormattingRanges(ranges: Array<CellRangeAddress>?) = throw UnsupportedOperationException()
        override fun setRule(idx: Int, cfRule: ConditionalFormattingRule?) = throw UnsupportedOperationException()
        override fun addRule(cfRule: ConditionalFormattingRule?) = throw UnsupportedOperationException()
        override fun getRule(idx: Int): ConditionalFormattingRule = throw UnsupportedOperationException()
        override fun getNumberOfRules(): Int = 0
    }

    /**
     * An x14 rule ([ct], its 2007 counterpart) for POI's evaluator, with the formula texts [first] and [second]; the
     * style comes from `ConditionalFormats.list`, so none is given here.
     * zh-CN: 供 POI 求值器使用的 x14 规则 ([ct] 为其 2007 对应形式), 公式文本为 [first] 与 [second]; 样式取自 `ConditionalFormats.list`, 因此这里不给.
     */
    private class ExtensionRule(private val ct: CTCfRule, private val type: ConditionType, private val first: String?, private val second: String?) : ConditionalFormattingRule {
        override fun getConditionType(): ConditionType = type
        override fun getComparisonOperation(): Byte = if (ct.isSetOperator) OPERATORS[ct.operator.toString()] ?: ComparisonOperator.NO_COMPARISON else ComparisonOperator.NO_COMPARISON
        override fun getFormula1(): String? = first
        override fun getFormula2(): String? = second
        override fun getText(): String? = if (ct.isSetText) ct.text else null
        override fun getPriority(): Int = ct.priority
        override fun getStopIfTrue(): Boolean = ct.isSetStopIfTrue && ct.stopIfTrue
        override fun getConditionFilterType(): ConditionFilterType? = null
        override fun getFilterConfiguration(): ConditionFilterData? = null
        override fun getNumberFormat(): ExcelNumberFormat? = null
        override fun getStripeSize(): Int = 0
        override fun getBorderFormatting(): BorderFormatting? = null
        override fun getFontFormatting(): FontFormatting? = null
        override fun getPatternFormatting(): PatternFormatting? = null
        override fun getDataBarFormatting(): DataBarFormatting? = null
        override fun getMultiStateFormatting(): IconMultiStateFormatting? = null
        override fun getColorScaleFormatting(): ColorScaleFormatting? = null
        override fun createBorderFormatting(): BorderFormatting = throw UnsupportedOperationException()
        override fun createFontFormatting(): FontFormatting = throw UnsupportedOperationException()
        override fun createPatternFormatting(): PatternFormatting = throw UnsupportedOperationException()

        private companion object {
            val OPERATORS: Map<String, Byte> = mapOf(
                "between" to ComparisonOperator.BETWEEN,
                "notBetween" to ComparisonOperator.NOT_BETWEEN,
                "equal" to ComparisonOperator.EQUAL,
                "notEqual" to ComparisonOperator.NOT_EQUAL,
                "greaterThan" to ComparisonOperator.GT,
                "lessThan" to ComparisonOperator.LT,
                "greaterThanOrEqual" to ComparisonOperator.GE,
                "lessThanOrEqual" to ComparisonOperator.LE,
            )
        }
    }

    /** [rule] with the formula texts [first] and [second]. zh-CN: 公式文本为 [first] 与 [second] 的 [rule]. */
    private class Anchored(rule: ConditionalFormattingRule, private val first: String?, private val second: String?) : ConditionalFormattingRule by rule {

        override fun getFormula1(): String? = first

        override fun getFormula2(): String? = second

    }

}

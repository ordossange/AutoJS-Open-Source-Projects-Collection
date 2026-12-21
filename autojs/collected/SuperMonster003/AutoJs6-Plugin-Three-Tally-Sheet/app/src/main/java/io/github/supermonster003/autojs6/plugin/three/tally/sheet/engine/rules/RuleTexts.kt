package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import org.apache.poi.hssf.record.CFRule12Record
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfRule
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfvo

/**
 * Every formula of the conditional formats and data validations of a workbook, for the sheet operations that rewrite
 * the references to a sheet they rename or remove (roadmap Q236 (b), decision D433). In an xlsx the formulas are texts:
 * the rule formulas and the thresholds (`cfvo`) of the 2007 elements, the two formulas of a 2007 validation, and every
 * `xm:f` of the x14 extensions (D413). In an xls they are tokens: `expr1`, `expr2`, the CF12 scale and the points of
 * color scales, data bars and icon sets of a conditional format rule, `formula1` and `formula2` of a validation record.
 * zh-CN: 工作簿中条件格式与数据有效性的每个公式, 供重命名或删除工作表时改写对该表的引用 (路线图 Q236 (b), 决策 D433). xlsx 中公式是文本: 2007
 * 元素中的规则公式与阈值 (`cfvo`), 2007 有效性的两个公式, 以及 x14 扩展中的每个 `xm:f` (D413). xls 中公式是记号: 条件格式规则的 `expr1`,
 * `expr2`, CF12 的 scale 与色阶, 数据条, 图标集各点的公式, 有效性记录的 `formula1` 与 `formula2`.
 */
internal object RuleTexts {

    /** One formula text of a rule on the 0-based sheet [sheet]; [set] writes a new text in its place. zh-CN: 0 基工作表 [sheet] 上一条规则的一段公式文本; [set] 在原处写入新文本. */
    class Text(val sheet: Int, val text: String, val set: (String) -> Unit)

    /** The formula texts of the rules of every sheet of [workbook]. zh-CN: [workbook] 每个工作表中规则的公式文本. */
    fun xlsx(workbook: XSSFWorkbook): List<Text> {
        val out = ArrayList<Text>()
        for (i in 0 until workbook.numberOfSheets) {
            val worksheet = workbook.getSheetAt(i).ctWorksheet
            for (cf in worksheet.conditionalFormattingArray) {
                for (rule in cf.cfRuleArray) {
                    rule.formulaArray.forEachIndexed { k, text -> out += Text(i, text) { rule.setFormulaArray(k, it) } }
                    for (cfvo in thresholds(rule)) {
                        if (cfvo.isSetVal) out += Text(i, cfvo.`val`) { cfvo.`val` = it }
                    }
                }
            }
            if (worksheet.isSetDataValidations) {
                for (dv in worksheet.dataValidations.dataValidationArray) {
                    if (dv.isSetFormula1) out += Text(i, dv.formula1) { dv.formula1 = it }
                    if (dv.isSetFormula2) out += Text(i, dv.formula2) { dv.formula2 = it }
                }
            }
            for (entry in X14Rules.formattings(worksheet) + X14Rules.validations(worksheet)) {
                for ((text, set) in X14Rules.formulaTexts(entry)) out += Text(i, text, set)
            }
        }
        return out
    }

    private fun thresholds(rule: CTCfRule): List<CTCfvo> = buildList {
        if (rule.isSetColorScale) addAll(rule.colorScale.cfvoArray)
        if (rule.isSetDataBar) addAll(rule.dataBar.cfvoArray)
        if (rule.isSetIconSet) addAll(rule.iconSet.cfvoArray)
    }

    /**
     * Replaces the tokens of every rule formula on the sheets of [workbook] but [skip] (0-based, -1 for none) by
     * [replace] (null keeps a token); a validation whose formulas change is rebuilt (D405).
     * zh-CN: 用 [replace] 替换 [workbook] 中除 [skip] (0 基, -1 表示不跳过) 以外各工作表上规则公式的记号 (返回 null 时保留该记号); 公式有变化的
     * 有效性按字节重建 (D405).
     */
    fun replaceXls(workbook: HSSFWorkbook, skip: Int, replace: (Ptg) -> Ptg?) {
        fun replaced(ptgs: Array<Ptg>?): Array<Ptg>? {
            ptgs ?: return null
            var changed = false
            val out = Array(ptgs.size) { k -> replace(ptgs[k])?.also { changed = true } ?: ptgs[k] }
            return if (changed) out else null
        }
        for (i in 0 until workbook.numberOfSheets) {
            if (i == skip) continue
            val sheet = workbook.getSheetAt(i)
            val table = sheet.sheet.conditionalFormattingTable
            for (k in 0 until table.size()) {
                val aggregate = table.get(k)
                for (r in 0 until aggregate.numberOfRules) {
                    val rule = aggregate.getRule(r)
                    replaced(rule.parsedExpression1)?.let { rule.parsedExpression1 = it }
                    replaced(rule.parsedExpression2)?.let { rule.parsedExpression2 = it }
                    if (rule !is CFRule12Record) continue
                    replaced(rule.parsedExpressionScale)?.let { rule.parsedExpressionScale = it }
                    val points = rule.colorGradientFormatting?.thresholds.orEmpty().toList() +
                        listOfNotNull(rule.dataBarFormatting?.thresholdMin, rule.dataBarFormatting?.thresholdMax) +
                        rule.multiStateFormatting?.thresholds.orEmpty().toList()
                    for (point in points) replaced(point.parsedExpression)?.let { point.parsedExpression = it }
                }
            }
            val records = Validations.xlsRecords(sheet)
            var changed = false
            val rebuilt = records.map { record ->
                val first = replaced(record.formula1)
                val second = replaced(record.formula2)
                if (first == null && second == null) return@map record
                changed = true
                XlsRuleFormulas.rebuildValidation(record, first ?: record.formula1, second ?: record.formula2, record.cellRangeAddress.cellRangeAddresses.toList())
            }
            if (changed) Validations.replaceXls(sheet, rebuilt)
        }
    }

}

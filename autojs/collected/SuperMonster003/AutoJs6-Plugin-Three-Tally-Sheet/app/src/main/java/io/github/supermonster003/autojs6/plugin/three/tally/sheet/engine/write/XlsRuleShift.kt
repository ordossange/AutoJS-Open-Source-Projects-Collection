package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.Validations
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.XlsRuleFormulas
import org.apache.poi.hssf.record.CFRule12Record
import org.apache.poi.hssf.record.CFRuleBase
import org.apache.poi.hssf.record.DVRecord
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.ptg.Area3DPtg
import org.apache.poi.ss.formula.ptg.AreaErrPtg
import org.apache.poi.ss.formula.ptg.AreaPtgBase
import org.apache.poi.ss.formula.ptg.DeletedArea3DPtg
import org.apache.poi.ss.formula.ptg.DeletedRef3DPtg
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.formula.ptg.Ref3DPtg
import org.apache.poi.ss.formula.ptg.RefErrorPtg
import org.apache.poi.ss.formula.ptg.RefPtgBase
import org.apache.poi.ss.util.CellRangeAddress

/**
 * Keeps the rules of an xls workbook right across a row or column insert or delete (roadmap Q180 (a), Q212 (a), decisions
 * D372, D405). In the file a relative component is an offset from the cell being evaluated (D321), but POI's
 * `FormulaShifter` moves `AreaN` offsets and the offsets of references to other sheets as if they were rows and columns
 * (an offset of -3 rows became -2, a reference to another sheet became `#REF!`), while it leaves `RefN` alone even when
 * the cell it points to moves; data validations it does not move at all. So [hold] keeps the formulas of every rule of
 * the workbook before the move, and [restore] puts them back moved the way Excel moves them ([RuleRefShift]). POI still
 * moves the ranges of conditional formats; [restore] moves those of validations as Excel does, dropping a validation
 * whose cells are all deleted.
 * zh-CN: 插入或删除行列时保持 xls 工作簿的规则正确 (路线图 Q180 (a), Q212 (a), 决策 D372, D405). 文件中的相对分量是相对被求值单元格的偏移
 * (D321), 但 POI 的 `FormulaShifter` 把 `AreaN` 的偏移与指向其他工作表的引用中的偏移当作行列移动 (行偏移 -3 变成 -2, 指向其他工作表的引用变成
 * `#REF!`), 却在 `RefN` 所指的单元格移动时也不改动它; 数据有效性它完全不移动. 因此 [hold] 在移动前保存工作簿中每条规则的公式, [restore] 按 Excel
 * 的方式移动后放回 ([RuleRefShift]). 条件格式的区域仍由 POI 移动; 有效性的区域由 [restore] 按 Excel 的方式移动, 单元格全部被删除的有效性随之删除.
 */
internal class XlsRuleShift private constructor(
    private val workbook: HSSFWorkbook,
    private val formats: List<HeldFormat>,
    private val validations: List<HeldValidations>,
) {

    /** The formulas of one conditional format rule of the sheet at [sheet] with the ranges of its format, as they were before the move. */
    private class HeldFormat(
        val sheet: Int,
        val ranges: List<CellRangeAddress>,
        val rule: CFRuleBase,
        val first: Array<Ptg>?,
        val second: Array<Ptg>?,
        val scale: Array<Ptg>?,
    )

    /** The validation records of the sheet at [sheet] as they were before the move. zh-CN: 移动前 [sheet] 处工作表的有效性记录. */
    private class HeldValidations(val sheet: Int, val records: List<DVRecord>)

    private val refs = RuleRefShift(ROWS, COLUMNS)

    /**
     * Puts back the formulas [hold] kept, moved for [s] on the sheet at [sheet], after POI moved the cells and ranges.
     * zh-CN: 在 POI 移动单元格与区域之后, 把 [hold] 保存的公式按工作表 [sheet] 上的 [s] 移动后放回.
     */
    fun restore(sheet: Int, s: RowColumnOps.Shift) {
        for (h in formats) {
            h.first?.let { h.rule.parsedExpression1 = moved(it, h.sheet, h.ranges, sheet, s) }
            h.second?.let { h.rule.parsedExpression2 = moved(it, h.sheet, h.ranges, sheet, s) }
            val rule = h.rule
            if (rule is CFRule12Record) h.scale?.let { rule.parsedExpressionScale = moved(it, h.sheet, h.ranges, sheet, s) }
        }
        for (h in validations) {
            var changed = false
            val records = h.records.mapNotNull { record ->
                val ranges = record.cellRangeAddress.cellRangeAddresses.toList()
                val after = if (h.sheet == sheet) ranges.mapNotNull { s.move(it) } else ranges
                if (after.isEmpty()) {
                    changed = true
                    return@mapNotNull null
                }
                val formulas = listOf(record.formula1, record.formula2)
                val moved = formulas.map { tokens -> tokens?.let { moved(it, h.sheet, ranges, sheet, s) } }
                val same = after.map { it.formatAsString() } == ranges.map { it.formatAsString() } &&
                    formulas.indices.all { i -> formulas[i]?.indices?.all { formulas[i]!![it] === moved[i]!![it] } ?: true }
                if (same) record else XlsRuleFormulas.rebuildValidation(record, moved[0], moved[1], after).also { changed = true }
            }
            if (changed) Validations.replaceXls(workbook.getSheetAt(h.sheet), records)
        }
    }

    private fun moved(ptgs: Array<Ptg>, ruleSheet: Int, ranges: List<CellRangeAddress>, moving: Int, s: RowColumnOps.Shift): Array<Ptg> =
        Array(ptgs.size) { i ->
            val ptg = ptgs[i]
            val target = when (ptg) {
                is Ref3DPtg -> sheetOf(ptg.externSheetIndex)
                is Area3DPtg -> sheetOf(ptg.externSheetIndex)
                is RefPtgBase, is AreaPtgBase -> ruleSheet
                else -> return@Array ptg
            }
            refs.moved(ptg, ruleSheet, target, ranges, moving, s, ::deleted)
        }

    private fun sheetOf(externSheet: Int): Int {
        val internal = workbook.internalWorkbook
        val first = internal.getFirstSheetIndexFromExternSheetIndex(externSheet)
        return if (first >= 0 && internal.getLastSheetIndexFromExternSheetIndex(externSheet) == first) first else -1
    }

    companion object {

        private const val ROWS = 0x10000

        private const val COLUMNS = 0x100

        /**
         * Keeps the formulas of every conditional format and validation of [workbook] before a move; null when there are none.
         * zh-CN: 在移动前保存 [workbook] 中每个条件格式与有效性的公式; 两者都没有时为 null.
         */
        fun hold(workbook: HSSFWorkbook): XlsRuleShift? {
            val formats = ArrayList<HeldFormat>()
            val validations = ArrayList<HeldValidations>()
            for (i in 0 until workbook.numberOfSheets) {
                val sheet = workbook.getSheetAt(i)
                val table = sheet.sheet.conditionalFormattingTable
                for (k in 0 until table.size()) {
                    val aggregate = table.get(k)
                    val ranges = aggregate.header.cellRanges.toList()
                    for (r in 0 until aggregate.numberOfRules) {
                        val rule = aggregate.getRule(r)
                        formats += HeldFormat(i, ranges, rule, rule.parsedExpression1, rule.parsedExpression2, (rule as? CFRule12Record)?.parsedExpressionScale)
                    }
                }
                val records = Validations.xlsRecords(sheet)
                if (records.isNotEmpty()) validations += HeldValidations(i, records)
            }
            return if (formats.isEmpty() && validations.isEmpty()) null else XlsRuleShift(workbook, formats, validations)
        }

        /** `#REF!` in place of [ptg]. zh-CN: 以 `#REF!` 代替 [ptg]. */
        private fun deleted(ptg: Ptg): Ptg = when (ptg) {
            is Ref3DPtg -> DeletedRef3DPtg(ptg.externSheetIndex)
            is Area3DPtg -> DeletedArea3DPtg(ptg.externSheetIndex)
            is AreaPtgBase -> AreaErrPtg()
            else -> RefErrorPtg()
        }.also { it.setClass(ptg.ptgClass) }

    }

}

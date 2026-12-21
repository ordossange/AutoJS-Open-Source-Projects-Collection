package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.X14Rules
import org.apache.poi.ss.formula.FormulaParser
import org.apache.poi.ss.formula.FormulaRenderer
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.formula.ptg.AreaErrPtg
import org.apache.poi.ss.formula.ptg.AreaPtgBase
import org.apache.poi.ss.formula.ptg.Deleted3DPxg
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.formula.ptg.Pxg3D
import org.apache.poi.ss.formula.ptg.RefErrorPtg
import org.apache.poi.ss.formula.ptg.RefPtgBase
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.xssf.usermodel.XSSFEvaluationWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook

/**
 * Moves the formulas of xlsx conditional formats and data validations across a row or column insert or delete the way
 * the xls side moves them (roadmap Q232 (a), decision D407). POI moves the texts of the conditional formats of the
 * moving sheet as it moves the formula of their top-left cell, leaves those of the other sheets as they were even when
 * they point at the moving sheet, and never touches the texts of validations, of which `RowColumnOps` only moves the
 * ranges. So [hold] keeps every text with the ranges of its rule before the move, and [restore] puts each back moved by
 * [RuleRefShift]: the text, relative to the top-left corner of the box around the ranges (D322), is turned into offsets
 * from the cell being evaluated, moved, and written relative to the corner of the moved ranges. The rules in the x14
 * extensions of a sheet are handled the same way (Q233 (b), D413).
 * zh-CN: 插入或删除行列时按 xls 一侧的方式移动 xlsx 条件格式与数据有效性的公式 (路线图 Q232 (a), 决策 D407). POI 移动所在工作表的条件格式文本时
 * 按其左上角单元格的公式移动, 其他工作表的条件格式即使指向所移动的工作表也保持原样, 有效性的文本则完全不动, `RowColumnOps` 只移动其区域. 因此
 * [hold] 在移动前保存每段文本及其规则的区域, [restore] 用 [RuleRefShift] 移动后放回: 相对区域外接框左上角的文本 (D322) 先转成相对被求值单元格
 * 的偏移, 移动后再按移动后区域的左上角写回. 工作表 x14 扩展中的规则同样处理 (Q233 (b), D413).
 */
internal class XlsxRuleShift private constructor(private val workbook: XSSFWorkbook, private val held: List<Held>) {

    /**
     * The texts of one rule of the sheet at [sheet] with the ranges of the rule, as they were before the move; [attached]
     * tells whether the rule is still in the sheet, [now] reads its ranges after the move, [set] writes a text.
     * zh-CN: 移动前 [sheet] 处工作表一条规则的文本及其区域; [attached] 表示规则是否仍在工作表中, [now] 读取移动后的区域, [set] 写入文本.
     */
    private class Held(
        val sheet: Int,
        val ranges: List<CellRangeAddress>,
        val texts: List<String?>,
        val attached: () -> Boolean,
        val now: () -> List<CellRangeAddress>,
        val set: (Int, String) -> Unit,
    )

    private val refs = RuleRefShift(ROWS, COLUMNS)

    /**
     * Puts back the texts [hold] kept, moved for [s] on the sheet at [sheet], after the cells and ranges moved.
     * zh-CN: 在单元格与区域移动之后, 把 [hold] 保存的文本按工作表 [sheet] 上的 [s] 移动后放回.
     */
    fun restore(sheet: Int, s: RowColumnOps.Shift) {
        val book = XSSFEvaluationWorkbook.create(workbook)
        for (h in held) {
            if (!h.attached()) continue
            val now = if (h.sheet == sheet) h.now() else h.ranges
            if (now.isEmpty()) continue
            h.texts.forEachIndexed { i, text ->
                if (text == null) return@forEachIndexed
                val moved = moved(book, h, text, now, sheet, s) ?: return@forEachIndexed
                // POI may have rewritten the texts of the moving sheet. zh-CN: POI 可能已改写所移动工作表中的文本.
                if (h.sheet == sheet || moved != text) h.set(i, moved)
            }
        }
    }

    /** [text] of [h] moved, null when POI cannot parse it. zh-CN: 移动后的 [h] 的 [text], POI 无法解析时为 null. */
    private fun moved(book: XSSFEvaluationWorkbook, h: Held, text: String, now: List<CellRangeAddress>, moving: Int, s: RowColumnOps.Shift): String? {
        val ptgs = try {
            FormulaParser.parse(text, book, FormulaType.CELL, h.sheet)
        } catch (e: RuntimeException) {
            return null
        }
        val fromRow = h.ranges.minOf { it.firstRow }
        val fromColumn = h.ranges.minOf { it.firstColumn }
        val toRow = now.minOf { it.firstRow }
        val toColumn = now.minOf { it.firstColumn }
        var changed = false
        val out = Array(ptgs.size) { k ->
            val ptg = ptgs[k]
            val target = target(ptg, h.sheet) ?: return@Array ptg
            val offsets = shifted(ptg, -fromRow, -fromColumn)
            val back = shifted(refs.moved(offsets, h.sheet, target, h.ranges, moving, s, ::deleted), toRow, toColumn)
            if (same(back, ptg)) ptg else back.also { changed = true }
        }
        if (!changed) return text
        return try {
            FormulaRenderer.toFormulaString(book, out)
        } catch (e: RuntimeException) {
            text
        }
    }

    /** The sheet [ptg] points at, -1 when it is not one sheet of this workbook, null when it is no reference. */
    private fun target(ptg: Ptg, ruleSheet: Int): Int? = when (ptg) {
        is Pxg3D -> if (ptg.externalWorkbookNumber > 0 || ptg.lastSheetName != null) -1 else workbook.getSheetIndex(ptg.sheetName)
        is RefPtgBase, is AreaPtgBase -> ruleSheet
        else -> null
    }

    companion object {

        private const val ROWS = 1 shl 20

        private const val COLUMNS = 1 shl 14

        /**
         * Keeps the texts of every conditional format and validation of [workbook] before a move; null when there are none.
         * zh-CN: 在移动前保存 [workbook] 中每个条件格式与有效性的文本; 两者都没有时为 null.
         */
        fun hold(workbook: XSSFWorkbook): XlsxRuleShift? {
            val held = ArrayList<Held>()
            for (i in 0 until workbook.numberOfSheets) {
                val worksheet = workbook.getSheetAt(i).ctWorksheet
                for (cf in worksheet.conditionalFormattingArray) {
                    val ranges = sqrefRanges(cf.sqref)
                    if (ranges.isEmpty()) continue
                    val attached = { worksheet.conditionalFormattingArray.any { it === cf } }
                    for (rule in cf.cfRuleArray) {
                        val texts = rule.formulaArray.toList()
                        if (texts.isEmpty()) continue
                        held += Held(i, ranges, texts, attached, { sqrefRanges(cf.sqref) }) { k, text -> rule.setFormulaArray(k, text) }
                    }
                }
                // The x14 rules, whose ranges RowColumnOps moves itself (Q233 (b), D413). zh-CN: x14 规则, 其区域由 RowColumnOps 自行移动 (Q233 (b), D413).
                for (formatting in X14Rules.formattings(worksheet)) {
                    val ranges = formatting.addresses
                    if (ranges.isEmpty()) continue
                    val attached = { X14Rules.formattings(worksheet).any { it.element === formatting.element } }
                    for (rule in formatting.rules) {
                        val texts = X14Rules.formulas(rule)
                        if (texts.isEmpty()) continue
                        held += Held(i, ranges, texts, attached, { formatting.addresses }) { k, text -> X14Rules.setFormula(rule, k, text) }
                    }
                }
                for (validation in X14Rules.validations(worksheet)) {
                    val ranges = validation.addresses
                    val texts = validation.formulas
                    if (ranges.isEmpty() || texts.all { it == null }) continue
                    val attached = { X14Rules.validations(worksheet).any { it.element === validation.element } }
                    held += Held(i, ranges, texts, attached, { validation.addresses }) { k, text -> validation.setFormula(k, text) }
                }
                if (!worksheet.isSetDataValidations) continue
                for (dv in worksheet.dataValidations.dataValidationArray) {
                    val ranges = sqrefRanges(dv.sqref)
                    val texts = listOf(dv.formula1.takeIf { dv.isSetFormula1 }, dv.formula2.takeIf { dv.isSetFormula2 })
                    if (ranges.isEmpty() || texts.all { it == null }) continue
                    val attached = { worksheet.isSetDataValidations && worksheet.dataValidations.dataValidationArray.any { it === dv } }
                    held += Held(i, ranges, texts, attached, { sqrefRanges(dv.sqref) }) { k, text -> if (k == 0) dv.formula1 = text else dv.formula2 = text }
                }
            }
            return if (held.isEmpty()) null else XlsxRuleShift(workbook, held)
        }

        private fun sqrefRanges(sqref: List<*>?): List<CellRangeAddress> =
            sqref.orEmpty().flatMap { it.toString().split(' ') }.filter { it.isNotBlank() }.mapNotNull { runCatching { CellRangeAddress.valueOf(it) }.getOrNull() }

        /**
         * [ptg] with [rows] and [columns] added to its relative components, wrapping at the sheet's edges; a whole column
         * keeps its rows and a whole row its columns (as `XlsxRuleFormulas` moves an anchor).
         * zh-CN: 给 [ptg] 的相对分量加上 [rows] 与 [columns], 在工作表边缘回绕; 整列保持其行, 整行保持其列 (与 `XlsxRuleFormulas` 移动锚点的方式相同).
         */
        private fun shifted(ptg: Ptg, rows: Int, columns: Int): Ptg = when (ptg) {
            is RefPtgBase -> if (!(ptg.isRowRelative && rows != 0) && !(ptg.isColRelative && columns != 0)) ptg else (ptg.copy() as RefPtgBase).also {
                if (it.isRowRelative) it.row = Math.floorMod(it.row + rows, ROWS)
                if (it.isColRelative) it.column = Math.floorMod(it.column + columns, COLUMNS)
            }
            is AreaPtgBase -> {
                val moveRows = rows != 0 && !(ptg.firstRow == 0 && ptg.lastRow == ROWS - 1) && (ptg.isFirstRowRelative || ptg.isLastRowRelative)
                val moveColumns = columns != 0 && !(ptg.firstColumn == 0 && ptg.lastColumn == COLUMNS - 1) && (ptg.isFirstColRelative || ptg.isLastColRelative)
                if (!moveRows && !moveColumns) ptg else (ptg.copy() as AreaPtgBase).also {
                    if (moveRows) {
                        if (it.isFirstRowRelative) it.firstRow = Math.floorMod(it.firstRow + rows, ROWS)
                        if (it.isLastRowRelative) it.lastRow = Math.floorMod(it.lastRow + rows, ROWS)
                    }
                    if (moveColumns) {
                        if (it.isFirstColRelative) it.firstColumn = Math.floorMod(it.firstColumn + columns, COLUMNS)
                        if (it.isLastColRelative) it.lastColumn = Math.floorMod(it.lastColumn + columns, COLUMNS)
                    }
                }
            }
            else -> ptg
        }

        /** Whether [a] and [b] are the same reference. zh-CN: [a] 与 [b] 是否为同一引用. */
        private fun same(a: Ptg, b: Ptg): Boolean = when {
            a === b -> true
            a.javaClass != b.javaClass -> false
            a is RefPtgBase && b is RefPtgBase -> a.row == b.row && a.column == b.column
            a is AreaPtgBase && b is AreaPtgBase -> a.firstRow == b.firstRow && a.lastRow == b.lastRow && a.firstColumn == b.firstColumn && a.lastColumn == b.lastColumn
            else -> false
        }

        /** `#REF!` in place of [ptg]. zh-CN: 以 `#REF!` 代替 [ptg]. */
        private fun deleted(ptg: Ptg): Ptg = when (ptg) {
            is Pxg3D -> Deleted3DPxg(ptg.externalWorkbookNumber, ptg.sheetName)
            is AreaPtgBase -> AreaErrPtg()
            else -> RefErrorPtg()
        }.also { it.setClass(ptg.ptgClass) }

    }

}

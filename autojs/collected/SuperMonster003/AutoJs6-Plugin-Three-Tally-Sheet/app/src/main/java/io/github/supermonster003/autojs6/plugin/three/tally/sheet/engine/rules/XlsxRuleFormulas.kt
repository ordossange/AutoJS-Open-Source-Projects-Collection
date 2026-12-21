package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import org.apache.poi.ss.formula.FormulaParser
import org.apache.poi.ss.formula.FormulaRenderer
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.formula.ptg.AreaPtgBase
import org.apache.poi.ss.formula.ptg.RefPtgBase
import org.apache.poi.xssf.usermodel.XSSFEvaluationWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook

/**
 * The anchor of xlsx rule formulas (roadmap Q179 (a), decision D370). The text of a conditional format or a data
 * validation is relative to the top-left corner of the box around all ranges of the rule (D322), so when that corner
 * moves the relative references have to move with it, or the rule tests other cells: cutting `B2:B3` out of `B2:B11`
 * turns `MOD(B2,2)=0` into `MOD(B4,2)=0`. The viewer needs the same move, because POI evaluates a text relative to the
 * top-left corner of the range that holds the cell. Absolute components stay; whole columns keep their rows and whole
 * rows their columns; positions wrap at the sheet's edges as Excel wraps them.
 * zh-CN: xlsx 规则公式的锚点 (路线图 Q179 (a), 决策 D370). 条件格式与数据有效性的文本相对于规则全部区域外接框的左上角 (D322), 所以这个角移动时
 * 相对引用要跟着移动, 否则规则检查的是别的单元格: 从 `B2:B11` 中截掉 `B2:B3` 后 `MOD(B2,2)=0` 要变成 `MOD(B4,2)=0`. 查看器也需要同样的移动,
 * 因为 POI 按包含该单元格的区域左上角求值文本. 绝对分量不动; 整列引用的行与整行引用的列不动; 位置在工作表边缘按 Excel 的方式回绕.
 */
internal object XlsxRuleFormulas {

    private const val ROWS = 1 shl 20

    private const val COLUMNS = 1 shl 14

    /**
     * [text], a rule formula of the sheet at [sheetIndex], rewritten for an anchor [rows] rows lower and [columns]
     * columns further right; [text] itself when no reference is relative, or when POI cannot parse or render it.
     * zh-CN: 把 [sheetIndex] 处工作表的规则公式 [text] 改写为相对下移 [rows] 行, 右移 [columns] 列的锚点; 没有相对引用, 或 POI 无法解析或
     * 输出时返回 [text] 本身.
     */
    fun moved(workbook: XSSFWorkbook, sheetIndex: Int, text: String, rows: Int, columns: Int): String {
        if ((rows == 0 && columns == 0) || text.isBlank()) return text
        val book = XSSFEvaluationWorkbook.create(workbook)
        val ptgs = try {
            FormulaParser.parse(text, book, FormulaType.CELL, sheetIndex)
        } catch (e: RuntimeException) {
            return text
        }
        var changed = false
        for (ptg in ptgs) {
            if (ptg is RefPtgBase) {
                if (ptg.isRowRelative && rows != 0) ptg.row = row(ptg.row, rows).also { changed = true }
                if (ptg.isColRelative && columns != 0) ptg.column = column(ptg.column, columns).also { changed = true }
            } else if (ptg is AreaPtgBase) {
                if (rows != 0 && !(ptg.firstRow == 0 && ptg.lastRow == ROWS - 1)) {
                    if (ptg.isFirstRowRelative) ptg.firstRow = row(ptg.firstRow, rows).also { changed = true }
                    if (ptg.isLastRowRelative) ptg.lastRow = row(ptg.lastRow, rows).also { changed = true }
                }
                if (columns != 0 && !(ptg.firstColumn == 0 && ptg.lastColumn == COLUMNS - 1)) {
                    if (ptg.isFirstColRelative) ptg.firstColumn = column(ptg.firstColumn, columns).also { changed = true }
                    if (ptg.isLastColRelative) ptg.lastColumn = column(ptg.lastColumn, columns).also { changed = true }
                }
            }
        }
        if (!changed) return text
        return try {
            FormulaRenderer.toFormulaString(book, ptgs)
        } catch (e: RuntimeException) {
            text
        }
    }

    /**
     * Moves the formulas [get] / [set] address after the ranges of a rule of the sheet at [sheetIndex] went from [from]
     * to [to] (both not empty), so the rule still tests the cells it tested.
     * zh-CN: 规则的区域从 [from] 变成 [to] (都不为空) 后, 移动 [get] / [set] 所指的公式, 使规则仍检查原来的单元格.
     */
    fun reanchor(
        workbook: XSSFWorkbook,
        sheetIndex: Int,
        from: List<CellRange>,
        to: List<CellRange>,
        get: () -> List<String?>,
        set: (Int, String) -> Unit,
    ) {
        val rows = to.minOf { it.firstRow } - from.minOf { it.firstRow }
        val columns = to.minOf { it.firstColumn } - from.minOf { it.firstColumn }
        if (rows == 0 && columns == 0) return
        get().forEachIndexed { i, text ->
            if (text != null) moved(workbook, sheetIndex, text, rows, columns).let { if (it != text) set(i, it) }
        }
    }

    private fun row(value: Int, rows: Int) = Math.floorMod(value + rows, ROWS)

    private fun column(value: Int, columns: Int) = Math.floorMod(value + columns, COLUMNS)

}

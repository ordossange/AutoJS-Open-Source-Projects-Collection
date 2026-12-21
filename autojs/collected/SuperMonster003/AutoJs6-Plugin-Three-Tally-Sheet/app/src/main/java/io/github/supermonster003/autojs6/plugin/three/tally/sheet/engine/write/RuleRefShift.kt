package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import org.apache.poi.ss.formula.ptg.AreaPtgBase
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.formula.ptg.RefPtgBase
import org.apache.poi.ss.util.CellRangeAddress

/**
 * Moves one reference of a rule formula across a row or column insert or delete the way Excel moves it (roadmap Q180 (a),
 * Q212 (a), Q213 (b), decisions D372, D405 - D407). The token holds every relative component as an offset from the cell
 * being evaluated, wrapping at [rowSize] rows and [columnSize] columns: the form xls stores (D321), and the form
 * [XlsxRuleShift] puts xlsx texts in for the move.
 *
 * An absolute component follows its row or column. For a relative one Excel adjusts each cell of the rule as a cell
 * formula (the offset changes when the cell and the cell it points to end up on different sides of the move) and splits
 * the rule where the cells disagree; one rule has one formula, so the reference takes what most cells of the rule get,
 * the top-left one first on a tie. One exception follows Excel as it is (Q213 (b)): when columns are inserted in the
 * sheet of the rule, a reference to another sheet keeps its column offsets, so the cell it points to moves with the rule
 * (`D6>Other!B6` on `D6:D8` becomes `E6>Other!C6` on `E6:E8`); deleting columns and moving rows keep that cell.
 * zh-CN: 插入或删除行列时按 Excel 的方式移动规则公式中的一个引用 (路线图 Q180 (a), Q212 (a), Q213 (b), 决策 D372, D405 - D407). 记号中的每个
 * 相对分量都是相对被求值单元格的偏移, 按 [rowSize] 行与 [columnSize] 列回绕: 即 xls 存储的形式 (D321), 也是 [XlsxRuleShift] 移动时把 xlsx 文本
 * 转成的形式.
 *
 * 绝对分量跟随其行列. 对于相对分量, Excel 把规则的每个单元格当作单元格公式调整 (单元格与其所指单元格落在移动的两侧时偏移改变), 在各单元格结果不同处
 * 拆分规则; 一条规则只有一个公式, 所以引用取规则中多数单元格的结果, 票数相同时优先左上角. 有一处例外照 Excel 的现状处理 (Q213 (b)): 在规则所在工作表
 * 插入列时, 指向其他工作表的引用保持列偏移, 所指单元格随规则移动 (`D6:D8` 上的 `D6>Other!B6` 变成 `E6:E8` 上的 `E6>Other!C6`); 删除列与移动行
 * 时保持所指单元格.
 */
internal class RuleRefShift(private val rowSize: Int, private val columnSize: Int) {

    /** A component of a reference along the moving axis: its value and whether it is an offset. zh-CN: 引用沿移动轴的分量: 值与是否为偏移. */
    private class Part(val value: Int, val relative: Boolean)

    /**
     * [ptg], a reference of a rule of the sheet at [ruleSheet] whose ranges were [ranges] before the move, pointing at
     * the sheet at [target] (-1 when it is not one sheet of this workbook), moved for [s] on the sheet at [moving]:
     * [ptg] itself when it stays, [deleted] of it when every cell it points to is deleted.
     * zh-CN: 把 [ptg] (移动前区域为 [ranges] 的 [ruleSheet] 处工作表的规则中的引用, 指向 [target] 处工作表, 不是本工作簿的单个工作表时为 -1)
     * 按 [moving] 处工作表上的 [s] 移动: 保持不变时返回 [ptg] 本身, 所指单元格全部被删除时返回 [deleted] 的结果.
     */
    fun moved(
        ptg: Ptg,
        ruleSheet: Int,
        target: Int,
        ranges: List<CellRangeAddress>,
        moving: Int,
        s: RowColumnOps.Shift,
        deleted: (Ptg) -> Ptg,
    ): Ptg {
        // Neither the cells of the rule nor the cells it points to move. zh-CN: 规则的单元格与其所指单元格都不移动.
        if (ruleSheet != moving && target != moving) return ptg
        val rows = s.axis == RowColumnOps.Axis.ROWS
        // Q213 (b): the offsets stay, so the cell pointed to moves with the rule. zh-CN: Q213 (b): 偏移不变, 所指单元格随规则移动.
        if (!rows && s.insert && target != moving) return ptg
        val size = if (rows) rowSize else columnSize
        val parts = parts(ptg, rows) ?: return ptg
        if (parts.none { it.relative } && target != moving) return ptg
        val votes = LinkedHashMap<List<Int>?, Long>()
        for (range in ranges.sortedBy { if (rows) it.firstRow else it.firstColumn }) {
            val (from, to) = if (rows) range.firstRow to range.lastRow else range.firstColumn to range.lastColumn
            val weight = (if (rows) range.lastColumn - range.firstColumn else range.lastRow - range.firstRow).toLong() + 1
            for (cell in from..to) {
                val movedCell = if (ruleSheet == moving) s.span(cell, cell)?.first ?: continue else cell
                val outcome = outcome(parts, cell, movedCell, target == moving, s, size)
                votes[outcome] = (votes[outcome] ?: 0L) + weight
            }
        }
        val chosen = votes.entries.maxByOrNull { it.value } ?: return ptg
        val values = chosen.key ?: return deleted(ptg)
        if (values == parts.map { it.value }) return ptg
        return withParts(ptg, rows, values)
    }

    /**
     * The stored values of [parts] for the cell at [cell] that moves to [movedCell], or null when what it points to is
     * deleted; [moves] tells whether the cells it points to move.
     * zh-CN: 位于 [cell] 并移到 [movedCell] 的单元格的 [parts] 存储值, 所指内容被删除时为 null; [moves] 表示所指单元格是否移动.
     */
    private fun outcome(parts: List<Part>, cell: Int, movedCell: Int, moves: Boolean, s: RowColumnOps.Shift, size: Int): List<Int>? {
        val points = parts.map { if (it.relative) Math.floorMod(cell + it.value, size) else it.value }
        val after = when {
            !moves -> points
            // A whole column (for rows) or a whole row (for columns) stays whole. zh-CN: 整列 (移动行时) 或整行 (移动列时) 保持完整.
            points.size == 2 && points[0] == 0 && points[1] == size - 1 -> points
            points.size == 1 -> s.span(points[0], points[0])?.let { listOf(it.first) } ?: return null
            points[0] > points[1] -> points
            else -> s.span(points[0], points[1])?.let { listOf(it.first, it.last) } ?: return null
        }
        return parts.mapIndexed { i, part -> if (part.relative) Math.floorMod(after[i] - movedCell, size) else after[i] }
    }

    private companion object {

        /** The components of [ptg] along rows or columns, null for a token without any. zh-CN: [ptg] 沿行或列的分量, 没有时为 null. */
        fun parts(ptg: Ptg, rows: Boolean): List<Part>? = when (ptg) {
            is RefPtgBase -> listOf(if (rows) Part(ptg.row, ptg.isRowRelative) else Part(ptg.column, ptg.isColRelative))
            is AreaPtgBase -> if (rows) {
                listOf(Part(ptg.firstRow, ptg.isFirstRowRelative), Part(ptg.lastRow, ptg.isLastRowRelative))
            } else {
                listOf(Part(ptg.firstColumn, ptg.isFirstColRelative), Part(ptg.lastColumn, ptg.isLastColRelative))
            }
            else -> null
        }

        fun withParts(ptg: Ptg, rows: Boolean, values: List<Int>): Ptg = when (ptg) {
            is RefPtgBase -> (ptg.copy() as RefPtgBase).also { if (rows) it.row = values[0] else it.column = values[0] }
            is AreaPtgBase -> (ptg.copy() as AreaPtgBase).also {
                if (rows) {
                    it.firstRow = values[0]
                    it.lastRow = values[1]
                } else {
                    it.firstColumn = values[0]
                    it.lastColumn = values[1]
                }
            }
            else -> ptg
        }

    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.RichTextString
import org.apache.poi.ss.usermodel.Sheet

/**
 * A 0-based inclusive cell area of one sheet, the unit the editor's commands work on.
 * zh-CN: 一个工作表中 0 基且包含两端的单元格区域, 编辑器命令的操作单位.
 */
internal data class CellArea(val firstRow: Int, val firstColumn: Int, val lastRow: Int, val lastColumn: Int) {

    init {
        require(firstRow in 0..lastRow && firstColumn in 0..lastColumn) { "area $firstRow, $firstColumn : $lastRow, $lastColumn is not normalized" }
    }

    val rows: IntRange get() = firstRow..lastRow

    val columns: IntRange get() = firstColumn..lastColumn

    val cellCount: Long get() = (lastRow - firstRow + 1).toLong() * (lastColumn - firstColumn + 1)

    operator fun contains(cell: Pair<Int, Int>): Boolean = cell.first in rows && cell.second in columns

    /** The areas share a cell. zh-CN: 两个区域有共同的单元格. */
    fun meets(other: CellArea): Boolean =
        firstRow <= other.lastRow && other.firstRow <= lastRow && firstColumn <= other.lastColumn && other.firstColumn <= lastColumn

    /** This area lies inside [other]. zh-CN: 本区域位于 [other] 之内. */
    fun within(other: CellArea): Boolean =
        firstRow >= other.firstRow && lastRow <= other.lastRow && firstColumn >= other.firstColumn && lastColumn <= other.lastColumn

    companion object {

        fun cell(row: Int, column: Int) = CellArea(row, column, row, column)

        /** The area spanned by two corners in any order. zh-CN: 任意顺序的两个角所围成的区域. */
        fun of(row1: Int, column1: Int, row2: Int, column2: Int) =
            CellArea(minOf(row1, row2), minOf(column1, column2), maxOf(row1, row2), maxOf(column1, column2))

    }

}

/**
 * The cells of an [area] as they were before a command, for undoing it without a checkpoint (roadmap P3.2, D134):
 * values (with formulas and their cached results) and style indices of the cells that existed, and which rows existed.
 * Cells in an array formula are refused, since only the whole array can change.
 * zh-CN: 命令执行之前 [area] 中单元格的状态, 用于不经检查点撤销该命令 (路线图 P3.2, D134): 已有单元格的值 (含公式及其缓存结果) 与样式索引,
 * 以及哪些行已存在. 拒绝数组公式中的单元格, 因为数组只能整体修改.
 */
internal class CellSnapshot private constructor(private val area: CellArea, private val rows: Map<Int, Map<Int, State>>) {

    /** Cells captured, for sizing the snapshot. zh-CN: 捕获的单元格数, 用于估计快照大小. */
    val cells: Int = rows.values.sumOf { it.size }

    private class State(
        val type: CellType,
        val cached: CellType,
        val number: Double,
        val text: RichTextString?,
        val bool: Boolean,
        val error: Byte,
        val formula: String?,
        val style: Int,
    )

    /**
     * Puts the cells back: [values] restores values and styles and removes the cells and rows the command created;
     * otherwise only the style indices change back (style commands) and created cells are removed.
     * zh-CN: 还原单元格: [values] 时还原值与样式, 并删除命令新建的单元格与行; 否则只还原样式索引 (样式命令), 并删除新建的单元格.
     */
    fun restore(sheet: Sheet, values: Boolean) {
        val workbook = sheet.workbook
        for (rowIndex in rowsOf(sheet)) {
            val row = sheet.getRow(rowIndex) ?: continue
            val before = rows[rowIndex]
            val created = row.filter { it.columnIndex in area.columns && (before == null || it.columnIndex !in before) }
            created.forEach { row.removeCell(it) }
            if (before == null) {
                if (row.physicalNumberOfCells == 0) sheet.removeRow(row)
                continue
            }
            for ((column, state) in before) {
                val cell = row.getCell(column) ?: row.createCell(column)
                if (values) put(cell, state)
                if (state.style in 0 until workbook.numCellStyles) cell.cellStyle = workbook.getCellStyleAt(state.style)
            }
        }
    }

    private fun rowsOf(sheet: Sheet): List<Int> {
        val span = area.lastRow - area.firstRow + 1
        // A tall area (whole columns) visits only the rows the sheet holds. zh-CN: 很高的区域 (整列) 只遍历工作表持有的行.
        return if (span > sheet.physicalNumberOfRows) {
            sheet.mapNotNull { row -> row.rowNum.takeIf { it in area.rows } } + rows.keys.filter { sheet.getRow(it) == null }
        } else {
            area.rows.toList()
        }
    }

    companion object {

        /** Captures [area] of [sheet]; `INVALID_ARGUMENT` for a cell of an array formula. zh-CN: 捕获 [sheet] 的 [area]; 数组公式中的单元格报 `INVALID_ARGUMENT`. */
        fun capture(sheet: Sheet, area: CellArea, limit: Int = Int.MAX_VALUE): CellSnapshot? {
            val rows = HashMap<Int, Map<Int, State>>()
            var count = 0
            val span = area.lastRow - area.firstRow + 1
            val source = if (span > sheet.physicalNumberOfRows) sheet.filter { it.rowNum in area.rows } else area.rows.mapNotNull { sheet.getRow(it) }
            for (row in source) {
                val cells = HashMap<Int, State>()
                for (cell in row) {
                    if (cell.columnIndex !in area.columns) continue
                    if (cell.isPartOfArrayFormulaGroup) {
                        throw XlsxFailure.invalid("${cell.address} is part of an array formula, which only changes as a whole")
                    }
                    if (++count > limit) return null
                    cells[cell.columnIndex] = state(cell)
                }
                rows[row.rowNum] = cells
            }
            return CellSnapshot(area, rows)
        }

        private fun state(cell: Cell): State {
            val type = cell.cellType
            val result = if (type == CellType.FORMULA) cell.cachedFormulaResultType else type
            return State(
                type = type,
                cached = result,
                number = if (result == CellType.NUMERIC) cell.numericCellValue else 0.0,
                text = if (result == CellType.STRING) cell.richStringCellValue else null,
                bool = result == CellType.BOOLEAN && cell.booleanCellValue,
                error = if (result == CellType.ERROR) cell.errorCellValue else 0,
                formula = if (type == CellType.FORMULA) cell.cellFormula else null,
                style = cell.cellStyle.index.toInt() and 0xFFFF,
            )
        }

        private fun put(cell: Cell, state: State) {
            if (state.formula != null) {
                cell.setCellFormula(state.formula)
                setValue(cell, state, state.cached)
                return
            }
            if (cell.cellType == CellType.FORMULA) cell.removeFormula()
            when (state.type) {
                CellType.BLANK -> cell.setBlank()
                else -> setValue(cell, state, state.type)
            }
        }

        private fun setValue(cell: Cell, state: State, type: CellType) {
            when (type) {
                CellType.NUMERIC -> cell.setCellValue(state.number)
                CellType.STRING -> cell.setCellValue(state.text)
                CellType.BOOLEAN -> cell.setCellValue(state.bool)
                CellType.ERROR -> cell.setCellErrorValue(state.error)
                else -> if (state.formula == null) cell.setBlank()
            }
        }

    }

}

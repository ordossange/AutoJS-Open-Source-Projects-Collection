package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Comments
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Links
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps.Axis
import org.apache.poi.hssf.usermodel.HSSFRichTextString
import org.apache.poi.ss.formula.FormulaShifter
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.RichTextString
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.xssf.usermodel.XSSFRichTextString
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRst

/**
 * A snapshot of the rows or columns ([axis]) [first]..[last] of [sheet], pasted [paste] rows further down or columns
 * further right: cell values and styles (formulas with their relative references moved), row heights or column widths,
 * hidden rows or columns and their styles, and the array formulas, merges, comments and links lying wholly inside the
 * block. Pictures are not copied.
 * zh-CN: [sheet] 的第 [first]..[last] 行或列 ([axis]) 的快照, 粘贴到向下或向右 [paste] 行或列处: 单元格值与样式 (公式的相对引用随之平移),
 * 行高或列宽, 隐藏的行列及其样式, 以及完全位于块内的数组公式, 合并, 批注与链接. 不复制图片.
 */
internal class BlockTemplate(
    private val sheet: Sheet,
    private val axis: Axis,
    private val first: Int,
    private val last: Int,
    private val refs: FillRefs,
) {

    private class CellSnap(val row: Int, val column: Int, val style: CellStyle, val type: CellType, val value: Any?, val ptgs: Array<Ptg>?)

    /** A row or column with its height or width (null for the default), hidden state and style. zh-CN: 一行或一列及其行高或列宽, 隐藏状态与样式. */
    private class LineSnap(val index: Int, val size: Int?, val hidden: Boolean, val style: CellStyle?)

    private class ArraySnap(val range: CellRangeAddress, val ptgs: Array<Ptg>)

    private val workbook = sheet.workbook

    private val index = workbook.getSheetIndex(sheet)

    private val extern = refs.text.shiftIndex(index)

    private val lines = ArrayList<LineSnap>()

    private val cells = ArrayList<CellSnap>()

    private val arrays = ArrayList<ArraySnap>()

    private val merges: List<CellRangeAddress>

    private val notes: List<Comments.Note>

    private val links: List<Links.Link>

    init {
        if (axis == Axis.ROWS) {
            val defaultHeight = sheet.defaultRowHeight
            for (r in first..last) {
                val row = sheet.getRow(r) ?: continue
                lines += LineSnap(r, row.height.toInt().takeIf { row.height != defaultHeight }, row.zeroHeight, if (row.isFormatted) row.rowStyle else null)
                for (cell in row) cells += snap(cell)
            }
        } else {
            val defaultWidth = sheet.defaultColumnWidth * 256
            for (c in first..last) {
                val width = sheet.getColumnWidth(c)
                val style = sheet.getColumnStyle(c)?.takeIf { it.index.toInt() != 0 }
                lines += LineSnap(c, width.takeIf { it != defaultWidth }, sheet.isColumnHidden(c), style)
            }
            for (row in sheet) {
                for (c in first..last) cells += snap(row.getCell(c) ?: continue)
            }
        }
        merges = sheet.mergedRegions.filter { inside(it) }
        notes = sheet.cellComments.entries.filter { within(it.key.row, it.key.column) }.map { (address, comment) ->
            Comments.Note(address.row, address.column, comment.string, comment.author, comment.isVisible)
        }
        links = sheet.hyperlinkList.filter { within(it.firstRow, it.firstColumn) }.map { Links.Link(it.firstRow, it.firstColumn, it.type, it.address, it.label) }
    }

    private fun within(row: Int, column: Int): Boolean = axis.pick(row, column) in first..last

    private fun inside(range: CellRangeAddress): Boolean = axis.bounds(range).let { (a, b) -> a >= first && b <= last }

    private fun snap(cell: Cell): CellSnap {
        val style = cell.cellStyle
        if (cell.isPartOfArrayFormulaGroup) {
            val range = cell.arrayFormulaRange
            if (inside(range)) {
                if (cell.rowIndex == range.firstRow && cell.columnIndex == range.firstColumn) {
                    parse(cell.cellFormula, FormulaType.ARRAY, cell.rowIndex)?.let { arrays += ArraySnap(range, it) }
                }
                return CellSnap(cell.rowIndex, cell.columnIndex, style, CellType.BLANK, null, null)
            }
            return cached(cell, style)
        }
        return when (cell.cellType) {
            CellType.FORMULA -> {
                val ptgs = parse(cell.cellFormula, FormulaType.CELL, cell.rowIndex) ?: return cached(cell, style)
                CellSnap(cell.rowIndex, cell.columnIndex, style, CellType.FORMULA, null, ptgs)
            }
            else -> cached(cell, style)
        }
    }

    /** The value of a cell, or the cached value of a formula that cannot be copied as one. zh-CN: 单元格的值, 或无法作为公式复制时的缓存值. */
    private fun cached(cell: Cell, style: CellStyle): CellSnap {
        val type = if (cell.cellType == CellType.FORMULA) cell.cachedFormulaResultType else cell.cellType
        val value: Any? = when (type) {
            CellType.STRING -> rich(cell.richStringCellValue)
            CellType.NUMERIC -> cell.numericCellValue
            CellType.BOOLEAN -> cell.booleanCellValue
            CellType.ERROR -> cell.errorCellValue
            else -> null
        }
        return CellSnap(cell.rowIndex, cell.columnIndex, style, if (value == null) CellType.BLANK else type, value, null)
    }

    private fun parse(formula: String, type: FormulaType, row: Int): Array<Ptg>? =
        runCatching { refs.text.parse(formula, type, index, row) }.getOrNull()

    /** Runs [block] with the formula checks of an xlsx workbook off (the formulas come from the workbook itself). zh-CN: 关闭 xlsx 公式校验后运行. */
    fun pasting(block: () -> Unit) {
        val xssf = workbook as? XSSFWorkbook
        val validation = xssf?.cellFormulaValidation
        xssf?.cellFormulaValidation = false
        try {
            block()
        } finally {
            if (validation != null) xssf.cellFormulaValidation = validation
        }
    }

    fun paste(shift: Int) {
        val version = workbook.spreadsheetVersion
        val rows = axis == Axis.ROWS
        val shifter = if (rows) {
            FormulaShifter.createForRowCopy(extern, sheet.sheetName, first, last, shift, version)
        } else {
            FormulaShifter.createForColumnCopy(extern, sheet.sheetName, first, last, shift, version)
        }
        val dr = if (rows) shift else 0
        val dc = if (rows) 0 else shift
        for (line in lines) {
            val at = line.index + shift
            if (rows) {
                val row = sheet.getRow(at) ?: sheet.createRow(at)
                line.size?.let { row.height = it.toShort() }
                if (line.hidden) row.zeroHeight = true
                line.style?.let { row.rowStyle = it }
            } else {
                line.size?.let { sheet.setColumnWidth(at, it) }
                if (line.hidden) sheet.setColumnHidden(at, true)
                line.style?.let { sheet.setDefaultColumnStyle(at, it) }
            }
        }
        for (c in cells) {
            val r = c.row + dr
            val row = sheet.getRow(r) ?: sheet.createRow(r)
            val cell = row.getCell(c.column + dc) ?: row.createCell(c.column + dc)
            cell.cellStyle = c.style
            when (c.type) {
                CellType.FORMULA -> cell.cellFormula = shifted(c.ptgs!!, shifter)
                CellType.STRING -> cell.setCellValue(rich(c.value as RichTextString))
                CellType.NUMERIC -> cell.setCellValue(c.value as Double)
                CellType.BOOLEAN -> cell.setCellValue(c.value as Boolean)
                CellType.ERROR -> cell.setCellErrorValue(c.value as Byte)
                else -> Unit
            }
        }
        for (array in arrays) {
            sheet.setArrayFormula(shifted(array.ptgs, shifter), moved(array.range, dr, dc))
        }
        for (merge in merges) sheet.addMergedRegionUnsafe(moved(merge, dr, dc))
        for (note in notes) {
            Comments.put(sheet, Comments.Note(note.row, note.column, rich(note.text), note.author, note.visible), note.row + dr, note.column + dc)
        }
        for (link in links) Links.put(sheet, link, link.row + dr, link.column + dc)
    }

    private fun shifted(ptgs: Array<Ptg>, shifter: FormulaShifter): String {
        val copy = Array(ptgs.size) { ptgs[it].copy() }
        shifter.adjustFormula(copy, extern)
        return refs.text.render(copy)
    }

    private companion object {

        fun moved(range: CellRangeAddress, dr: Int, dc: Int) =
            CellRangeAddress(range.firstRow + dr, range.lastRow + dr, range.firstColumn + dc, range.lastColumn + dc)

        /** A copy of rich text with its runs, unbound from any cell. zh-CN: 带格式段的富文本副本, 不绑定任何单元格. */
        fun rich(text: RichTextString): RichTextString = when (text) {
            is XSSFRichTextString -> XSSFRichTextString(text.ctRst.copy() as CTRst)
            is HSSFRichTextString -> {
                val copy = HSSFRichTextString(text.string)
                val runs = text.numFormattingRuns()
                for (i in 0 until runs) {
                    val start = text.getIndexOfFormattingRun(i)
                    val end = if (i + 1 < runs) text.getIndexOfFormattingRun(i + 1) else text.length()
                    if (end > start) copy.applyFont(start, end, text.getFontOfFormattingRun(i))
                }
                copy
            }
            else -> text
        }

    }

}

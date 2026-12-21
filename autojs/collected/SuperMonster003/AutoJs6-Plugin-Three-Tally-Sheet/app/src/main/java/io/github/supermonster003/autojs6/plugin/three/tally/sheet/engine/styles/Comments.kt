package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import org.apache.poi.ss.usermodel.RichTextString
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.util.CellAddress
import org.apache.poi.xssf.usermodel.XSSFRichTextString
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRst

/**
 * `setComment(ref, text, { author })` (roadmap D13, D36): sets the text (and author) of the comment of a cell, creating
 * it when missing; an empty text removes the comment. A new comment box spans three columns and four rows to the right
 * of the cell, as Excel draws it.
 * zh-CN: `setComment(ref, text, { author })` (路线图 D13, D36): 设置单元格批注的文本 (与作者), 没有时新建; 空文本删除批注. 新批注框
 * 与 Excel 的绘制一致, 在单元格右侧占三列四行.
 */
object Comments {

    fun set(sheet: Sheet, ref: CellRef, text: String, author: String?) {
        val address = CellAddress(ref.row - 1, ref.column - 1)
        val existing = sheet.getCellComment(address)
        if (text.isEmpty()) {
            if (existing != null) remove(sheet, ref)
            return
        }
        val rich = sheet.workbook.creationHelper.createRichTextString(text)
        if (existing != null) {
            existing.string = rich
            if (author != null) existing.author = author
            return
        }
        val row = sheet.getRow(ref.row - 1) ?: sheet.createRow(ref.row - 1)
        val cell = row.getCell(ref.column - 1) ?: row.createCell(ref.column - 1)
        val drawing = sheet.drawingPatriarch ?: sheet.createDrawingPatriarch()
        // The anchor's first cell is where XSSF files the new comment until it moves to the cell; the cell to the
        // right may hold a comment of its own, the cell itself holds none.
        // zh-CN: XSSF 先把新批注登记在锚点的首个单元格, 之后才移到目标单元格; 右侧单元格可能有自己的批注, 目标单元格没有.
        val right = ref.column < sheet.workbook.spreadsheetVersion.maxColumns &&
            sheet.getCellComment(CellAddress(ref.row - 1, ref.column)) == null
        val first = if (right) ref.column else ref.column - 1
        val anchor = sheet.workbook.creationHelper.createClientAnchor().apply {
            setCol1(first)
            row1 = ref.row - 1
            setCol2(minOf(first + BOX_COLUMNS, sheet.workbook.spreadsheetVersion.lastColumnIndex))
            row2 = minOf(ref.row - 1 + BOX_ROWS, sheet.workbook.spreadsheetVersion.lastRowIndex)
        }
        val comment = drawing.createCellComment(anchor)
        comment.string = rich
        if (author != null) comment.author = author
        cell.cellComment = comment
    }

    /** A comment taken off its cell (0-based [row] and [column]). zh-CN: 从单元格上取下的批注 (0 基 [row] 与 [column]). */
    class Note(val row: Int, val column: Int, val text: RichTextString, val author: String?, val visible: Boolean)

    /**
     * Removes the comments [take] accepts (0-based row and column) and answers them, in row and column order.
     * zh-CN: 删除 [take] 接受的批注 (0 基行列) 并返回它们, 按行列顺序.
     */
    fun take(sheet: Sheet, take: (row: Int, column: Int) -> Boolean): List<Note> {
        val notes = sheet.cellComments.entries.filter { take(it.key.row, it.key.column) }.sortedBy { it.key }.map { (address, comment) ->
            val text = comment.string.let { if (it is XSSFRichTextString) XSSFRichTextString(it.ctRst.copy() as CTRst) else it }
            Note(address.row, address.column, text, comment.author, comment.isVisible)
        }
        notes.forEach { remove(sheet, CellRef(it.row + 1, it.column + 1)) }
        return notes
    }

    /** Puts [note] on the cell at 0-based [row] and [column], which has no comment. zh-CN: 把 [note] 放到 0 基 [row] 与 [column] 处 (该处没有批注). */
    fun put(sheet: Sheet, note: Note, row: Int = note.row, column: Int = note.column) {
        set(sheet, CellRef(row + 1, column + 1), " ", note.author)
        val comment = sheet.getCellComment(CellAddress(row, column)) ?: return
        comment.string = note.text
        comment.isVisible = note.visible
    }

    /** Removes the comment of [ref], with the cell and row it may need for that. zh-CN: 删除 [ref] 的批注, 必要时临时创建单元格与行. */
    fun remove(sheet: Sheet, ref: CellRef) {
        val rowMissing = sheet.getRow(ref.row - 1) == null
        val row = sheet.getRow(ref.row - 1) ?: sheet.createRow(ref.row - 1)
        val cellMissing = row.getCell(ref.column - 1) == null
        val cell = row.getCell(ref.column - 1) ?: row.createCell(ref.column - 1)
        cell.removeCellComment()
        if (cellMissing) row.removeCell(cell)
        if (rowMissing) sheet.removeRow(row)
    }

    private const val BOX_COLUMNS = 3

    private const val BOX_ROWS = 4

}

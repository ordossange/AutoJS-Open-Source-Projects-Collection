package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import org.apache.poi.hssf.record.CellValueRecordInterface
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.ss.usermodel.Sheet

/**
 * Puts the cell records of an xls sheet back in the slots of their columns after cells moved along their rows
 * ([RowColumnOps] inserting or deleting columns calls it for every caller: scripts, the viewer's editor and the column
 * blocks of fill, decision D306 / Q167 (a)). POI's HSSFRow.shiftCellsRight / shiftCellsLeft give the record of a moved
 * cell its new column but leave it in the slot of the old column among the sheet's value records, so a cell created
 * later in that column (a write after inserting columns, a pasted copy of a column block) replaces the record and the
 * moved cell is lost on saving, and a moved cell whose type changes still holds its old value in the saved file.
 * zh-CN: 单元格沿行移动之后 ([RowColumnOps] 插入或删除列时为所有调用方调用: 脚本, 查看器的编辑器与填充的列块, 决策 D306 / Q167 (a)), 把
 * xls 工作表的单元格记录放回其所在列的槽位. POI 的 HSSFRow.shiftCellsRight / shiftCellsLeft 给移动后的单元格记录设了新列号, 却把记录留在
 * 工作表值记录中旧列的槽位上, 之后在该列新建的单元格 (插入列后的写入, 列块粘贴的副本) 会顶替这条记录, 保存时移动过的单元格丢失; 改变移动过
 * 的单元格的类型后, 保存的文件里仍是旧值.
 */
internal object HssfCellSlots {

    /**
     * Re-seats the records now at column [from] (0-based) or beyond, which moved by [delta] columns (positive to the
     * right); a no-op for other sheets.
     * zh-CN: 把现在位于第 [from] 列 (0 基) 及其右侧, 移动了 [delta] 列 (正数向右) 的记录放回原位; 其他工作表不做任何事.
     */
    fun reseat(sheet: Sheet, from: Int, delta: Int) {
        if (sheet !is HSSFSheet || delta == 0) return
        val internal = sheet.sheet
        val moved = ArrayList<CellValueRecordInterface>()
        internal.cellValueIterator.forEach { if (column(it) >= from) moved += it }
        // Moving right from the rightmost record and left from the leftmost, each record goes to a slot already vacated.
        // zh-CN: 向右移时从最右的记录开始, 向左移时从最左的开始, 每条记录都放进已经腾空的槽位.
        if (delta > 0) moved.sortByDescending { column(it) } else moved.sortBy { column(it) }
        for (record in moved) {
            val column = column(record)
            record.column = (column - delta).toShort()
            internal.removeValueRecord(record.row, record)
            record.column = column.toShort()
            internal.addValueRecord(record.row, record)
        }
    }

    private fun column(record: CellValueRecordInterface): Int = record.column.toInt() and 0xFFFF

}

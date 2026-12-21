package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps.Axis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFSheet
import java.util.Collections

/**
 * Expands the row structures of one sheet (roadmap P9.2, P9.3, D253): row conditions and row blocks, outer to inner. A
 * block with n items gets n - 1 copies of its rows right below it, with styles, heights, merges, comments and links;
 * areas ending on the block grow over the copies ([FillRefs.expand]) and relative references inside each copy move with
 * it. Rows of a false condition or an empty block are deleted at the end, in one pass from the bottom, after the
 * references falling wholly in them point at the last row ([FillRefs.repoint]). [expand] answers the data scope of each
 * row for the values.
 * zh-CN: 展开一个工作表的行方向结构 (路线图 P9.2, P9.3, D253): 行条件与行块, 由外到内. 有 n 项的块在其正下方得到 n - 1 份行副本, 带样式,
 * 行高, 合并, 批注与链接; 末端落在块上的区域扩展到各份副本 ([FillRefs.expand]), 每份副本中的相对引用随之平移. 条件为假或空块的行在最后
 * 自下而上一次删除, 删除前把整个落在其中的引用改指向最后一行 ([FillRefs.repoint]). [expand] 返回每行用于渲染值的数据作用域.
 */
internal class RowExpander(
    editor: BookEditor,
    private val sheet: Sheet,
    private val report: FillReport,
    private val refs: FillRefs,
    private val check: () -> Unit,
) {

    private val ops = RowColumnOps(editor)

    /** The scope of each row by 0-based index; null for the scope of the sheet. zh-CN: 每行 (0 基) 的作用域; null 表示工作表的作用域. */
    private val scopes = ArrayList<DataScope?>()

    /** Rows copied so far, for the report and the limits. zh-CN: 至今复制的行数. */
    var copied: Long = 0
        private set

    fun expand(roots: List<RowNode>, root: DataScope): (Int) -> DataScope? {
        expandAll(roots, root, 0)
        deleteMarked()
        return { row -> scopes.getOrNull(row) }
    }

    /** Siblings go from the bottom up, so that expanding one never moves those still to come. zh-CN: 同级自下而上, 展开一个不会移动尚未处理的. */
    private fun expandAll(nodes: List<RowNode>, scope: DataScope, offset: Int) {
        for (node in nodes.asReversed()) expandNode(node, scope, offset)
    }

    private fun expandNode(node: RowNode, scope: DataScope, offset: Int) {
        check()
        val first = node.first + offset
        val last = node.last + offset
        val lookup = scope.lookup(node.path)
        if (!lookup.found) {
            report.missing(node.path, sheet.sheetName, TemplateScanner.a1(first, CellReference(node.cell).col.toInt()))
            if (report.keep) {
                mark(first, last, DataScope.VERBATIM)
                return
            }
        }
        if (node.kind.conditional) {
            if (DataScope.truthy(lookup) != node.kind.inverted) expandAll(node.children, scope, offset) else mark(first, last, DELETE)
            return
        }
        val items = if (lookup.found) DataScope.items(lookup.value) else emptyList()
        val n = items.size
        if (n == 0) {
            mark(first, last, DELETE)
            return
        }
        val height = last - first + 1
        if (n > 1) copy(node, first, last, n)
        val indexed = lookup.value is List<*>
        for (k in n - 1 downTo 0) {
            check()
            val slot = scope.child(items[k], if (indexed) k else -1, n)
            val shift = k * height
            mark(first + shift, last + shift, slot)
            expandAll(node.children, slot, offset + shift)
        }
    }

    /**
     * Makes room for n - 1 copies of rows [first]..[last] right below them, grows the areas ending on the block, then
     * copies the rows (which then hold the grown absolute areas too).
     * zh-CN: 在 [first]..[last] 行正下方腾出 n - 1 份副本的位置, 扩展末端落在块上的区域, 然后复制这些行 (副本中也就带上了扩展后的绝对区域).
     */
    private fun copy(node: RowNode, first: Int, last: Int, n: Int) {
        val height = last - first + 1
        val count = (n - 1).toLong() * height
        val room = refs.max(Axis.ROWS).toLong() - last
        if (count > room) {
            throw XlsxFailure.limitExceeded("the block {{#${node.path.source}}} needs ${count + height} rows for its $n items; the sheet has room for ${room + height}")
                .at(sheet.sheetName, TemplateScanner.a1(first, CellReference(node.cell).col.toInt()))
        }
        val rows = count.toInt()
        ops.insert(sheet, Axis.ROWS, last + 2, rows)
        refs.inserted(sheet, Axis.ROWS, last + 1, rows)
        refs.expand(sheet, Axis.ROWS, first, last, rows) { row, _ -> row in first..last }
        if (last + 1 < scopes.size) scopes.addAll(last + 1, Collections.nCopies(rows, null))
        val template = BlockTemplate(sheet, Axis.ROWS, first, last, refs)
        template.pasting {
            for (k in 1 until n) {
                if (k and 0x3F == 0) check()
                template.paste(k * height)
            }
        }
        copied += count
    }

    private fun mark(first: Int, last: Int, scope: DataScope?) {
        while (scopes.size <= last) scopes += null
        for (row in first..last) scopes[row] = scope
    }

    /**
     * Deletes the rows marked [DELETE], from the bottom up, in runs. A run taking every data row of a table keeps the
     * first one blank, since a table needs a data row.
     * zh-CN: 自下而上按连续段删除标记为 [DELETE] 的行. 某段包含表格的全部数据行时保留第一行并清空, 因为表格至少要有一行数据.
     */
    private fun deleteMarked() {
        var runs = ArrayList<IntRange>()
        var row = scopes.size - 1
        while (row >= 0) {
            if (scopes[row] !== DELETE) {
                row--
                continue
            }
            var top = row
            while (top > 0 && scopes[top - 1] === DELETE) top--
            runs += top..row
            row = top - 1
        }
        if (runs.isEmpty()) return
        if (sheet is XSSFSheet) runs = keepTableRows(sheet, runs)
        refs.repoint(sheet, Axis.ROWS, runs)
        val last = sheet.lastRowNum
        var deleted = 0
        for (run in runs) {
            check()
            val count = run.last - run.first + 1
            ops.delete(sheet, Axis.ROWS, run.first + 1, count)
            refs.deleted(sheet, Axis.ROWS, run.first, count)
            scopes.subList(run.first, minOf(run.last + 1, scopes.size)).clear()
            deleted += count
        }
        // HSSF keeps the rows a shift vacates at the bottom as empty rows, which would still count in the sheet's extent.
        // zh-CN: HSSF 把移动后空出的底部行留作空行, 它们仍会计入工作表的范围.
        if (sheet is HSSFSheet) {
            for (r in last downTo maxOf(0, last - deleted + 1)) sheet.getRow(r)?.takeIf { it.physicalNumberOfCells == 0 }?.let { sheet.removeRow(it) }
        }
    }

    private fun keepTableRows(sheet: XSSFSheet, runs: List<IntRange>): ArrayList<IntRange> {
        var result = ArrayList(runs)
        for (table in sheet.tables) {
            val area = table.area ?: continue
            val top = area.firstCell.row
            val bottom = area.lastCell.row
            val firstData = top + table.headerRowCount
            val lastData = bottom - table.totalsRowCount
            if (firstData > lastData) continue
            val next = ArrayList<IntRange>()
            for (run in result) {
                val all = run.first <= firstData && run.last >= lastData
                val whole = run.first <= top && run.last >= bottom
                if (!all || whole) {
                    next += run
                    continue
                }
                if (run.last > firstData) next += (firstData + 1)..run.last
                if (run.first < firstData) next += run.first until firstData
                scopes[firstData] = DataScope.VERBATIM
                sheet.getRow(firstData)?.forEach { if (it.cellType != CellType.FORMULA) it.setBlank() }
            }
            result = next
        }
        result.sortByDescending { it.first }
        return result
    }

    private companion object {
        /** Marks rows to delete. zh-CN: 标记待删除的行. */
        val DELETE = DataScope(null, null)
    }

}

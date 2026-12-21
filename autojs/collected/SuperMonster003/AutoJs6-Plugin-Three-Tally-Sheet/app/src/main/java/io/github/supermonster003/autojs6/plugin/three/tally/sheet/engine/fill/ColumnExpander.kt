package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps.Axis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.usermodel.Sheet
import java.util.Collections

/**
 * Expands the column blocks (`{{>path}}`) and column conditions (`{{?>path}}` / `{{^>path}}`) of one sheet after its
 * rows (roadmap P9.3, D253). Columns are shared by every row, so the spans over the same columns, found again on the
 * expanded rows ([TemplateScanner.columnSpans]), repeat together: each row with a span evaluates it in its own row scope
 * (a block gives its items, a condition the row scope or nothing), the columns are copied for the largest count, with
 * widths, styles, merges, comments and links, and the cells of a row beyond its own count are cleared. Columns whose
 * spans all come out empty or false are deleted at the end, after the references falling wholly in them point at the
 * last column ([FillRefs.repoint]). Groups go from right to left, so that copying one never moves those still to come.
 * zh-CN: 在行展开之后展开一个工作表的列块 (`{{>path}}`) 与列条件 (`{{?>path}}` / `{{^>path}}`) (路线图 P9.3, D253). 列为各行共有, 所以
 * 在展开后的行上重新找到的同列跨度 ([TemplateScanner.columnSpans]) 一起复制: 每个含跨度的行在自己的行作用域中求值 (块给出各项, 条件给出行
 * 作用域或空), 按最大项数复制这些列 (带列宽, 样式, 合并, 批注与链接), 某行超出自身项数的单元格被清空. 所有跨度都为空或为假的列在最后删除,
 * 删除前把整个落在其中的引用改指向最后一列 ([FillRefs.repoint]). 各组自右向左处理, 复制一组不会移动尚未处理的.
 */
internal class ColumnExpander(
    editor: BookEditor,
    private val sheet: Sheet,
    private val report: FillReport,
    private val refs: FillRefs,
    private val check: () -> Unit,
) {

    private val ops = RowColumnOps(editor)

    /** A span on one row: the scope of each item, null for a span kept verbatim. zh-CN: 某一行上的跨度: 各项的作用域, 原样保留时为 null. */
    private class Occurrence(val items: List<DataScope>?)

    private class Group(val first: Int, val last: Int, val rows: Map<Int, Occurrence>) {
        val width: Int get() = last - first + 1
    }

    /** Copy [k] of [group]. zh-CN: [group] 的第 [k] 份. */
    private class Slot(val group: Group, val k: Int)

    /** The slot of each column by 0-based index, null outside the groups. zh-CN: 每列 (0 基) 所在的份, 组外为 null. */
    private val slots = ArrayList<Slot?>()

    /** Columns copied so far. zh-CN: 至今复制的列数. */
    var copied: Long = 0
        private set

    /**
     * Expands [spans] with [rowScope] giving the scope of each row; answers the scope of each cell (0-based row and
     * column) for the values, [DataScope.VERBATIM] for cells kept as they are.
     * zh-CN: 展开 [spans], [rowScope] 给出每行的作用域; 返回每个单元格 (0 基行列) 用于渲染值的作用域, 原样保留的单元格为 [DataScope.VERBATIM].
     */
    fun expand(spans: List<ColumnSpan>, rowScope: (Int) -> DataScope): (Int, Int) -> DataScope {
        val groups = spans.groupBy { it.first to it.last }.map { (key, list) ->
            Group(key.first, key.second, list.associate { it.row to occurrence(it, rowScope(it.row)) })
        }.sortedByDescending { it.first }
        for (group in groups) {
            check()
            val n = group.rows.values.maxOf { it.items?.size ?: 1 }
            when {
                n == 0 -> mark(group.first, group.last, Slot(group, DELETE))
                else -> {
                    if (n > 1) copy(group, n)
                    for (k in n - 1 downTo 0) mark(group.first + k * group.width, group.last + k * group.width, Slot(group, k))
                }
            }
        }
        clearBeyond()
        deleteMarked()
        return { row, column ->
            val slot = slots.getOrNull(column)
            val occurrence = slot?.group?.rows?.get(row)
            when {
                slot == null || occurrence == null -> rowScope(row)
                occurrence.items == null -> DataScope.VERBATIM
                else -> occurrence.items.getOrNull(slot.k) ?: rowScope(row)
            }
        }
    }

    private fun occurrence(span: ColumnSpan, scope: DataScope): Occurrence {
        if (scope === DataScope.VERBATIM) return Occurrence(null)
        val tag = span.tag
        val lookup = scope.lookup(tag.path)
        if (!lookup.found) {
            report.missing(tag.path, sheet.sheetName, TemplateScanner.a1(span.row, span.first))
            if (report.keep) return Occurrence(null)
        }
        if (tag.kind.conditional) {
            return Occurrence(if (DataScope.truthy(lookup) != tag.kind.inverted) listOf(scope) else emptyList())
        }
        val values = if (lookup.found) DataScope.items(lookup.value) else emptyList()
        val indexed = lookup.value is List<*>
        return Occurrence(values.mapIndexed { k, value -> scope.child(value, if (indexed) k else -1, values.size) })
    }

    /**
     * Makes room for n - 1 copies of the columns of [group] right after them, grows the areas ending on them, then copies
     * the columns.
     * zh-CN: 在 [group] 的列右侧腾出 n - 1 份副本的位置, 扩展末端落在这些列上的区域, 然后复制这些列.
     */
    private fun copy(group: Group, n: Int) {
        val first = group.first
        val last = group.last
        val width = group.width
        val count = (n - 1).toLong() * width
        val room = refs.max(Axis.COLUMNS).toLong() - last
        if (count > room) {
            val row = group.rows.keys.min()
            throw XlsxFailure.limitExceeded("the column block needs ${count + width} columns for $n items; the sheet has room for ${room + width}")
                .at(sheet.sheetName, TemplateScanner.a1(row, first))
        }
        val columns = count.toInt()
        ops.insert(sheet, Axis.COLUMNS, last + 2, columns)
        refs.inserted(sheet, Axis.COLUMNS, last + 1, columns)
        refs.expand(sheet, Axis.COLUMNS, first, last, columns) { _, column -> column in first..last }
        if (last + 1 < slots.size) slots.addAll(last + 1, Collections.nCopies<Slot?>(columns, null))
        val template = BlockTemplate(sheet, Axis.COLUMNS, first, last, refs)
        template.pasting {
            for (k in 1 until n) {
                if (k and 0x3F == 0) check()
                template.paste(k * width)
            }
        }
        copied += count
    }

    private fun mark(first: Int, last: Int, slot: Slot) {
        while (slots.size <= last) slots += null
        for (column in first..last) slots[column] = slot
    }

    /**
     * Clears the cells of a row beyond its own count: a block with fewer items than the others, a false condition next
     * to true ones, or the copies of a span kept verbatim.
     * zh-CN: 清空某行超出自身项数的单元格: 项数少于其他行的块, 与真条件同列的假条件, 以及原样保留的跨度的各份副本.
     */
    private fun clearBeyond() {
        for ((column, slot) in slots.withIndex()) {
            if (slot == null || slot.k == DELETE) continue
            for ((row, occurrence) in slot.group.rows) {
                val count = occurrence.items?.size ?: 1
                if (slot.k < count) continue
                sheet.getRow(row)?.getCell(column)?.setBlank()
            }
        }
    }

    private fun deleteMarked() {
        val runs = ArrayList<IntRange>()
        var column = slots.size - 1
        while (column >= 0) {
            if (slots[column]?.k != DELETE) {
                column--
                continue
            }
            var left = column
            while (left > 0 && slots[left - 1]?.k == DELETE) left--
            runs += left..column
            column = left - 1
        }
        if (runs.isEmpty()) return
        refs.repoint(sheet, Axis.COLUMNS, runs)
        for (run in runs) {
            check()
            val count = run.last - run.first + 1
            ops.delete(sheet, Axis.COLUMNS, run.first + 1, count)
            refs.deleted(sheet, Axis.COLUMNS, run.first, count)
            slots.subList(run.first, minOf(run.last + 1, slots.size)).clear()
        }
    }

    private companion object {
        /** The copy number marking columns to delete. zh-CN: 标记待删除列的份号. */
        const val DELETE = -1
    }

}

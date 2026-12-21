package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridCell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow

/**
 * A file shown through the `columns` of `xlsx.view(path, { columns })` (roadmap D12, D100): display column `i` is the
 * sheet column `map[i - 1]` with the title, width and alignment of `columns[i - 1]`. Frozen columns stay frozen while
 * the leading columns keep their order; merges survive when their columns stay adjacent.
 * zh-CN: 经 `xlsx.view(path, { columns })` 的 `columns` 显示的文件 (路线图 D12, D100): 显示列 `i` 是工作表列 `map[i - 1]`, 使用
 * `columns[i - 1]` 的标题, 宽度与对齐方式. 前导列保持原顺序时冻结列照旧冻结; 列仍相邻的合并区域保留.
 */
internal class ColumnSource(private val inner: ViewerSource, private val columns: List<MemoryColumn>, private val map: IntArray) : ViewerSource {

    init {
        require(columns.size == map.size && map.all { it >= 1 }) { "every column needs a sheet column" }
    }

    override val sheets: List<ViewerSheet> get() = inner.sheets

    override val limits: SheetLimits get() = inner.limits

    override val memory: Boolean get() = inner.memory

    override fun open(sheet: ViewerSheet): SheetContent = Content(inner.open(sheet))

    override fun close() = inner.close()

    private inner class Content(private val content: SheetContent) : SheetContent {

        override val sheet: ViewerSheet get() = content.sheet

        override val freezeRows: Int get() = content.freezeRows

        override val freezeColumns: Int
            get() {
                val frozen = content.freezeColumns
                var count = 0
                while (count < map.size && count < frozen && map[count] == count + 1) count++
                return count
            }

        override val merges: List<CellRange> get() = content.merges.mapNotNull(::remap)

        override val rowCount: Int get() = content.rowCount

        override val columnCount: Int get() = map.size

        override val complete: Boolean get() = content.complete

        override val styled: Boolean get() = content.styled

        override val truncated: Boolean get() = content.truncated

        override val sortLimit: Int get() = content.sortLimit

        override val defaultRowHeight: Float get() = content.defaultRowHeight

        override val defaultColumnWidth: Float get() = content.defaultColumnWidth

        override fun column(column: Int): ColumnSpec {
            val spec = columns[column - 1]
            val base = content.column(map[column - 1])
            return ColumnSpec(spec.title ?: base?.title ?: Ranges.columnLetters(map[column - 1]), spec.width ?: base?.width, spec.align ?: base?.align)
        }

        override fun rowSizes(): FloatArray? = content.rowSizes()

        override fun row(row: Int): GridRow = remap(content.row(row))

        override fun plainRow(row: Int): GridRow = remap(content.plainRow(row))

        override fun loadMore(): Boolean = content.loadMore()

        override val paged: Boolean get() = content.paged

        override fun reach(row: Int): Boolean = content.reach(row)

        override fun lateLayout(): Boolean = content.lateLayout()

        override fun close() = content.close()

        private fun remap(row: GridRow): GridRow {
            val cells = ArrayList<GridCell>(map.size)
            for (i in map.indices) {
                val cell = row.cell(map[i]) ?: continue
                cells += GridCell(
                    i + 1, cell.text, cell.value, cell.kind, cell.paint, cell.formula, cell.link, cell.comment, cell.commentAuthor,
                    cell.bar, cell.icon, cell.showText,
                )
            }
            return GridRow(row.row, cells.toTypedArray())
        }

        private fun remap(range: CellRange): CellRange? {
            val start = map.indexOf(range.firstColumn)
            if (start < 0) return null
            val width = range.lastColumn - range.firstColumn
            for (k in 1..width) if (start + k >= map.size || map[start + k] != range.firstColumn + k) return null
            return CellRange(range.firstRow, start + 1, range.lastRow, start + 1 + width)
        }

    }

}

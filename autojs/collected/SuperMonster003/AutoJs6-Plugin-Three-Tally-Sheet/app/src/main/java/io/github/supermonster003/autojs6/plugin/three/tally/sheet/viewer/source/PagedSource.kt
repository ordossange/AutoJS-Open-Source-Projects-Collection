package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RawRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetCursor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.CellKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridCell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes

/**
 * `PagedSource` (roadmap D38): a streamed workbook or a csv / tsv file read in pages of [PAGE_ROWS] rows as the grid
 * scrolls, for files beyond the full load limit and csv files not loaded whole (read-only or beyond it). Only values and number formats are drawn, no
 * styles, conditional formats, merges or comments (D95); the scroll range is the rows read so far and grows at the end.
 * At most [MAX_PAGES] pages stay in memory, an evicted page is read again from the start of the file. Reading ends at
 * the sheet limits of the format, so a csv of more than 1,048,576 rows shows its first rows ([truncated], D110).
 * zh-CN: `PagedSource` (路线图 D38): 流式工作簿或 csv / tsv 文件, 随网格滚动按每页 [PAGE_ROWS] 行读取, 用于超出整载上限的文件与未整份载入的 csv (只读或超出上限). 只绘制值与
 * 数字格式, 不绘制样式, 条件格式, 合并与批注 (D95); 滚动范围是已读取的行, 到底时续载. 内存中至多保留 [MAX_PAGES] 页, 被淘汰的页从文件开头重新读取.
 * 读取到格式的工作表上限即结束, 因此超过 1,048,576 行的 csv 显示其前面的行 ([truncated], D110).
 */
internal class PagedSource(val book: Book) : ViewerSource {

    private val values = CellValues(book.date1904)

    /** csv cells arrive as text (the viewer keeps leading zeros); numbers are recognized for alignment and sorting. zh-CN: csv 单元格按文本读入 (查看器保留前导零); 数字只用于对齐与排序. */
    private val csv = book is CsvBook

    override val sheets: List<ViewerSheet> = book.sheets.map { ViewerSheet(it.name, it.index, it.hidden) }

    override val limits: SheetLimits get() = book.limits

    override val format: String get() = book.format

    override fun open(sheet: ViewerSheet): SheetContent = Content(sheet)

    override fun close() = book.close()

    private inner class Content(override val sheet: ViewerSheet) : SheetContent {

        private val meta = book.sheets[sheet.index - 1]

        private val pages = object : LinkedHashMap<Int, Array<GridRow?>>(MAX_PAGES + 1, 0.75f, true) {
            override fun removeEldestEntry(eldest: MutableMap.MutableEntry<Int, Array<GridRow?>>): Boolean = size > MAX_PAGES
        }

        /** The cursor at the end of what was read. zh-CN: 位于已读内容末尾的游标. */
        private var frontier: SheetCursor? = null

        private var frontierPage = 0

        private var frontierCarry: RawRow? = null

        /** A second cursor for pages read again. zh-CN: 用于重读页面的第二个游标. */
        private var revisit: SheetCursor? = null

        private var revisitPage = -1

        private var revisitCarry: RawRow? = null

        override var rowCount = 0
            private set

        override var columnCount = 0
            private set

        override var complete = false
            private set

        override var truncated = false
            private set

        override var freezeRows = 0
            private set

        override var freezeColumns = 0
            private set

        override val merges: List<CellRange> get() = emptyList()

        override val styled: Boolean get() = false

        override val sortLimit: Int get() = PAGE_ROWS * MAX_PAGES

        override val paged: Boolean get() = true

        /**
         * The last row when the file states its used range exactly (the `dimension` of a workbook), else null; a jump
         * beyond it is answered at once (roadmap D173).
         * zh-CN: 文件准确给出已用范围 (工作簿的 `dimension`) 时为最后一行, 否则为 null; 超出它的跳转立即作答 (路线图 D173).
         */
        private val lastRow: Int? = if (meta.exact) meta.used?.lastRow ?: 0 else null

        init {
            loadMore()
        }

        override fun row(row: Int): GridRow {
            if (row < 1 || row > rowCount) return GridRow.empty(row)
            val index = (row - 1) / PAGE_ROWS
            val page = pages[index] ?: reread(index)
            return page?.get((row - 1) % PAGE_ROWS) ?: GridRow.empty(row)
        }

        override fun loadMore(): Boolean {
            val before = rowCount
            while (!complete && rowCount == before) {
                val cursor = frontier ?: book.cursor(meta, frontierPage * PAGE_ROWS + 1).also { frontier = it }
                val (page, carry) = read(cursor, frontierPage, frontierCarry)
                frontierCarry = carry
                if (page != null) {
                    pages[frontierPage] = page
                    frontierPage++
                }
                if (page == null || truncated) {
                    complete = true
                    cursor.close()
                    frontier = null
                }
            }
            return rowCount > before
        }

        /**
         * Reads up to [row]. Beyond a stated last row the answer comes without reading; when the last row is stated and
         * [row] lies more than [SKIP_PAGES] pages ahead, the pages in between are skipped: the cursor passes their rows
         * without converting them and they are read again when shown (roadmap D173).
         * zh-CN: 读取到 [row] 为止. 超出文件给出的最后一行时不经读取直接作答; 最后一行已知且 [row] 在 [SKIP_PAGES] 页之外时跳过中间的页:
         * 游标越过这些行而不转换, 显示时再重新读取 (路线图 D173).
         */
        override fun reach(row: Int): Boolean {
            if (row <= rowCount) return true
            val last = lastRow
            if (last != null && row > last) return false
            val page = (row - 1) / PAGE_ROWS
            if (last != null && !complete && page > frontierPage + SKIP_PAGES) {
                frontier?.close()
                frontier = book.cursor(meta, page * PAGE_ROWS + 1)
                frontierPage = page
                frontierCarry = null
            }
            return super.reach(row)
        }

        override fun lateLayout(): Boolean {
            if (csv) return false
            val layout = runCatching { book.layout(meta) }.getOrNull() ?: return false
            if (layout.freezeRows == freezeRows && layout.freezeColumns == freezeColumns) return false
            freezeRows = layout.freezeRows
            freezeColumns = layout.freezeColumns
            return true
        }

        private fun reread(index: Int): Array<GridRow?>? {
            // A page far ahead is reached by a new cursor, which passes the rows before it without converting them. zh-CN: 远处的页由新游标到达, 新游标越过其前的行而不转换.
            if (revisit == null || index < revisitPage || revisitPage < 0 || index > revisitPage + SKIP_PAGES) {
                revisit?.close()
                revisit = book.cursor(meta, index * PAGE_ROWS + 1)
                revisitPage = index
                revisitCarry = null
            }
            val cursor = revisit!!
            while (revisitPage <= index) {
                val (page, carry) = read(cursor, revisitPage, revisitCarry)
                revisitCarry = carry
                if (page == null) {
                    revisit?.close()
                    revisit = null
                    return null
                }
                pages[revisitPage] = page
                if (revisitPage++ == index) return page
            }
            return null
        }

        /** Reads page [index]; a null page means the cursor is exhausted. zh-CN: 读取第 [index] 页; 页为 null 表示游标已耗尽. */
        private fun read(cursor: SheetCursor, index: Int, carried: RawRow?): Pair<Array<GridRow?>?, RawRow?> {
            val first = index * PAGE_ROWS + 1
            val last = first + PAGE_ROWS - 1
            val rows = arrayOfNulls<GridRow>(PAGE_ROWS)
            var pending = carried
            var any = false
            while (true) {
                val raw = pending ?: next(cursor)
                pending = null
                if (raw == null) {
                    return (if (any) rows else null) to null
                }
                if (raw.row < first) continue
                if (raw.row > last) {
                    // Rows of a later page; an empty page in between still counts as read. zh-CN: 属于后面的页; 中间的空页也算已读.
                    return rows to raw
                }
                any = true
                rows[raw.row - first] = convert(raw)
                if (raw.row > rowCount) rowCount = raw.row
                raw.cells.lastOrNull()?.column?.let { if (it > columnCount) columnCount = it }
            }
        }

        /**
         * The next row of [cursor], null at the end; the sheet limits of the format end the content too ([truncated]).
         * zh-CN: [cursor] 的下一行, 结束时为 null; 到达格式的工作表上限同样结束内容 ([truncated]).
         */
        private fun next(cursor: SheetCursor): RawRow? = try {
            cursor.next()
        } catch (e: XlsxFailure) {
            if (e.code != XlsxErrorCodes.LIMIT_EXCEEDED) throw e
            truncated = true
            null
        }

        private fun convert(raw: RawRow): GridRow {
            val cells = ArrayList<GridCell>(raw.cells.size)
            for (data in raw.cells) {
                if (data.isBlank) continue
                val text = values.text(data)
                val kind = if (csv && data.type == XlsxContract.CELL_TYPE_STRING) {
                    if (CsvText.number(text) != null) CellKind.NUMBER else CellKind.TEXT
                } else {
                    PoiSource.kindOf(data.type)
                }
                cells += GridCell(data.column, text, values.value(data), kind, formula = data.formula)
            }
            return GridRow(raw.row, cells.toTypedArray())
        }

        override fun close() {
            frontier?.close()
            revisit?.close()
            frontier = null
            revisit = null
            pages.clear()
        }

    }

    companion object {

        const val PAGE_ROWS = 1000

        /** About 36 MB for pages of 20 text columns. zh-CN: 20 个文本列的页约占 36 MB. */
        const val MAX_PAGES = 20

        /**
         * Pages ahead of the reading position that are still read one by one; further pages are skipped (roadmap D173).
         * zh-CN: 读取位置之后仍逐页读取的页数; 更远的页被跳过 (路线图 D173).
         */
        const val SKIP_PAGES = 2

    }

}

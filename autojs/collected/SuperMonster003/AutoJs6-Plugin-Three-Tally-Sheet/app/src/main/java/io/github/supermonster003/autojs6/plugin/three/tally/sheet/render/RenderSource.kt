package io.github.supermonster003.autojs6.plugin.three.tally.sheet.render

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.CellKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.CellPaint
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridCell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.FileOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.SessionOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ColumnSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.MemoryTable
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PagedSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetContent
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSheet
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSource
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.Closeable
import java.io.File
import java.io.FilterInputStream
import java.io.InputStream

/**
 * The sheet a render draws (roadmap P10.2): the viewer's [content] of a file, of the rows of a script or of a workbook
 * handle, the [limits] of its format and the [caption] drawn above a rows table (`title`). Closing it closes what it
 * opened, never the book of a workbook handle.
 * zh-CN: 一次渲染所画的工作表 (路线图 P10.2): 文件, 脚本给出的行或工作簿句柄在查看器中的内容 [content], 其格式的上限 [limits], 以及画在行数组表格
 * 上方的标题 [caption] (`title`). 关闭时关闭它打开的对象, 但从不关闭工作簿句柄的工作簿.
 */
internal class RenderSource private constructor(
    val content: SheetContent,
    val limits: SheetLimits,
    val caption: String?,
    private val release: () -> Unit,
) : Closeable {

    override fun close() = release()

    companion object {

        /**
         * A file as the viewer opens it (`ViewerFiles.open`): the POI user model within the cells the heap holds, the
         * paged source beyond and for every csv, csv cells keeping their text. Password and format errors are those of
         * `open` / `read`.
         * zh-CN: 按查看器的方式打开文件 (`ViewerFiles.open`): 堆能容纳的单元格数以内为 POI 用户模型, 超出时以及所有 csv 为分页源, csv 单元格保留原文.
         * 密码与格式错误与 `open` / `read` 相同.
         */
        fun file(file: File, options: XlsxOptions, displayName: String?, op: Op?): RenderSource {
            val files = FileOptions.of(options)
            val request = BookOpener.Request(
                format = files.format, displayName = displayName, password = files.password, encoding = files.encoding, delimiter = files.delimiter,
                parse = CsvParse(numbers = false), maxCells = ViewerFiles.fullLoadCells(),
            )
            val book = BookOpener.open(file, request, op)
            val source: ViewerSource = try {
                if (book is PoiBook) PoiSource(book) else PagedSource(book)
            } catch (e: Throwable) {
                book.close()
                throw e
            }
            return open(source, options) { source.close() }
        }

        /**
         * The current state of a workbook handle, unsaved changes included; the caller holds the handle's lock while the
         * render reads it.
         * zh-CN: 工作簿句柄的当前状态 (含未保存的修改); 渲染读取期间由调用方持有句柄的锁.
         */
        fun book(book: Book, options: XlsxOptions): RenderSource {
            val source: ViewerSource = if (book is PoiBook) PoiSource(book, owns = false) else PagedSource(book)
            return open(source, options) {}
        }

        /**
         * The rows of a script (`sourceKind: 'rows'`): a JSON array of rows as Row Chunk encodes them, at most
         * `MAX_INPUT_DOCUMENT_BYTES`, laid out by `columns` / `columnSpecs` and `header` as `xlsx.view` lays them out.
         * Column titles, when there are any, form a bold first row that pages repeat (D348).
         * zh-CN: 脚本给出的行 (`sourceKind: 'rows'`): 按行块编码的 JSON 行数组, 至多 `MAX_INPUT_DOCUMENT_BYTES`, 按 `columns` / `columnSpecs` 与
         * `header` 排布, 与 `xlsx.view` 相同. 有列标题时, 标题成为加粗的第一行, 分页时重复 (D348).
         */
        fun rows(input: InputStream, options: XlsxOptions): RenderSource {
            val session = SessionOptions.of(null, options, false)
            val rows = try {
                RowJson.decode(Bounded(input, XlsxContract.MAX_INPUT_DOCUMENT_BYTES.toLong()))
            } catch (e: XlsxFailure) {
                if (e.code != XlsxErrorCodes.INTERNAL) throw e
                throw XlsxFailure.invalid("the rows input is not a valid JSON array of rows: ${e.detail ?: e.code}")
            }
            val content = RowsContent(MemoryTable.of(rows, session.columns, session.header))
            return RenderSource(content, SheetLimits.XLSX, session.title?.takeIf { it.isNotBlank() }) { content.close() }
        }

        private fun open(source: ViewerSource, options: XlsxOptions, release: () -> Unit): RenderSource {
            try {
                val sheet = SessionOptions.resolve(source.sheets, options.sheet())
                val content = source.open(sheet)
                return RenderSource(content, source.limits, null) {
                    try {
                        content.close()
                    } finally {
                        release()
                    }
                }
            } catch (e: Throwable) {
                release()
                throw e
            }
        }

    }

    /**
     * A memory table as a sheet: the column titles, if any, as a bold, frozen first row (D348), the rows below, values
     * without styles.
     * zh-CN: 作为工作表的内存表: 有列标题时为加粗并冻结的第一行 (D348), 其下为各行, 只画值不画样式.
     */
    private class RowsContent(private val table: MemoryTable) : SheetContent {

        private val titled = table.columns.any { it.title != null }

        private val offset = if (titled) 1 else 0

        override val sheet: ViewerSheet = ViewerSheet(SHEET_NAME, 1, false)

        override val freezeRows: Int get() = offset

        override val freezeColumns: Int get() = 0

        override val merges: List<CellRange> get() = emptyList()

        override val rowCount: Int get() = table.rows.size + offset

        override val columnCount: Int get() = table.columns.size

        override val styled: Boolean get() = false

        override fun column(column: Int): ColumnSpec? = table.columns.getOrNull(column - 1)?.let { ColumnSpec(null, it.width, it.align) }

        override fun row(row: Int): GridRow {
            if (titled && row == 1) {
                val cells = ArrayList<GridCell>(table.columns.size)
                table.columns.forEachIndexed { i, spec ->
                    val title = spec.title ?: return@forEachIndexed
                    if (title.isNotEmpty()) cells += GridCell(i + 1, title, title, CellKind.TEXT, TITLE)
                }
                return GridRow(row, cells.toTypedArray())
            }
            val source = table.rows.getOrNull(row - 1 - offset) ?: return GridRow.empty(row)
            val cells = ArrayList<GridCell>(table.columns.size)
            for (column in 1..table.columns.size) {
                val value = table.value(source, column) ?: continue
                cells += GridCell(column, MemoryTable.text(value), value, MemoryTable.kind(value))
            }
            return GridRow(row, cells.toTypedArray())
        }

    }

    /** Fails with `LIMIT_EXCEEDED` past [limit] bytes. zh-CN: 超过 [limit] 字节时以 `LIMIT_EXCEEDED` 失败. */
    private class Bounded(input: InputStream, private val limit: Long) : FilterInputStream(input) {

        private var count = 0L

        override fun read(): Int {
            val one = ByteArray(1)
            return if (read(one, 0, 1) <= 0) -1 else one[0].toInt() and 0xFF
        }

        override fun read(b: ByteArray, off: Int, len: Int): Int {
            val n = super.read(b, off, len)
            if (n > 0) {
                count += n
                if (count > limit) throw XlsxFailure.limitExceeded("the rows input is above ${limit / (1024 * 1024)} MiB of JSON")
            }
            return n
        }

    }

}

private const val SHEET_NAME = "Sheet1"

private val TITLE = CellPaint(bold = true)

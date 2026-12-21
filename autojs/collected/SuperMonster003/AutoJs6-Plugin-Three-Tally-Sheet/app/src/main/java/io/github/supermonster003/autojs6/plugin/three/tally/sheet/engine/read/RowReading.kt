package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.NumberedRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowChunk
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.HeaderMapper
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.ByteArrayOutputStream
import java.io.Closeable

/** How a read renders each cell (roadmap D6). zh-CN: 读取如何呈现每个单元格 (路线图 D6). */
enum class CellShape { VALUE, FORMATTED, DETAIL }

/**
 * The options of `readRows` / `streamRows` (roadmap D70). `from` / `to` bound the data rows (sheet row numbers; the
 * header row is the first row of the frame whatever `from` says); `limit` caps the rows this request answers (0 answers
 * an empty chunk); `blankRows` defaults to true for array rows and false for object rows; `trim` strips the white space
 * around string values and header names. `headerNames` names the columns of object rows without consuming a row, unless
 * `header` is also set, which then skips the header row of the frame.
 * zh-CN: `readRows` / `streamRows` 的选项 (路线图 D70). `from` / `to` 限定数据行 (工作表行号; 不论 `from` 如何, 表头行都是框架的首行);
 * `limit` 限定本次请求回答的行数 (0 回答空块); `blankRows` 对数组行默认为 true, 对对象行默认为 false; `trim` 去掉字符串值与表头名
 * 首尾的空白. `headerNames` 给对象行的列命名而不消耗一行, 除非同时设置了 `header`, 此时跳过框架的表头行.
 */
class ReadRequest(
    val sheet: SheetSelector,
    val range: CellRange?,
    val header: Boolean,
    val headerNames: List<String?>?,
    val shape: CellShape,
    val blankRows: Boolean,
    val trim: Boolean,
    val limit: Int,
    val from: Int?,
    val to: Int?,
    val parseNumbers: Boolean?,
    val parseBooleans: Boolean?,
) {

    val objects: Boolean get() = header || headerNames != null

    /** Everything that shapes the rows, but not where the page starts or how long it is. zh-CN: 决定行形态的全部选项, 不含页的起点与长度. */
    val signature: String
        get() = listOf(sheet, range, header, headerNames, shape, blankRows, trim, to, parseNumbers, parseBooleans).joinToString("|")

    /** The csv parse setting of this read over [base], or null when the request keeps it. zh-CN: 本次读取在 [base] 之上的 csv 解析设置, 请求未改时为 null. */
    fun csvParse(base: CsvParse): CsvParse? =
        if (parseNumbers == null && parseBooleans == null) null else CsvParse(parseNumbers ?: base.numbers, parseBooleans ?: base.booleans)

    companion object {

        fun of(options: XlsxOptions, limits: SheetLimits): ReadRequest {
            val cells = options.boolean(XlsxContract.KEY_CELLS, false)
            val formatted = options.boolean(XlsxContract.KEY_FORMATTED, false)
            if (cells && formatted) throw XlsxFailure.invalid("${XlsxContract.KEY_CELLS} and ${XlsxContract.KEY_FORMATTED} exclude each other")
            val header = options.boolean(XlsxContract.KEY_HEADER, false)
            val headerNames = options.stringArray(XlsxContract.KEY_HEADER_NAMES)
            if (headerNames != null) {
                if (headerNames.isEmpty()) throw XlsxFailure.invalid("${XlsxContract.KEY_HEADER_NAMES} is empty")
                if (headerNames.size > limits.maxColumns) {
                    throw XlsxFailure.invalid("${XlsxContract.KEY_HEADER_NAMES} holds ${headerNames.size} names, more than the ${limits.maxColumns} columns of the format")
                }
            }
            val objects = header || headerNames != null
            return ReadRequest(
                sheet = options.sheet(),
                range = options.range(limits),
                header = header,
                headerNames = headerNames,
                shape = if (cells) CellShape.DETAIL else if (formatted) CellShape.FORMATTED else CellShape.VALUE,
                blankRows = options.boolean(XlsxContract.KEY_BLANK_ROWS, !objects),
                trim = options.boolean(XlsxContract.KEY_TRIM, false),
                limit = options.int(XlsxContract.KEY_LIMIT, 0..Int.MAX_VALUE, Int.MAX_VALUE),
                from = options.row(XlsxContract.KEY_FROM, limits),
                to = options.row(XlsxContract.KEY_TO, limits),
                parseNumbers = if (options.has(XlsxContract.KEY_PARSE_NUMBERS)) options.boolean(XlsxContract.KEY_PARSE_NUMBERS, true) else null,
                parseBooleans = if (options.has(XlsxContract.KEY_PARSE_BOOLEANS)) options.boolean(XlsxContract.KEY_PARSE_BOOLEANS, false) else null,
            )
        }

    }

}

/**
 * The rectangle a read covers (roadmap D70). [lastColumn] null means each row keeps its own width from [firstColumn]
 * (a streamed sheet whose used range is not known). [known]: the frame starts at [firstRow] (an explicit range or the
 * used range); otherwise it starts at the first row holding a value.
 * zh-CN: 一次读取覆盖的矩形 (路线图 D70). [lastColumn] 为 null 表示每行从 [firstColumn] 起保持自身宽度 (已用范围未知的流式工作表).
 * [known]: 框架从 [firstRow] 开始 (显式范围或已用范围); 否则从第一个有值的行开始.
 */
class Frame(val firstRow: Int, val lastRow: Int, val firstColumn: Int, val lastColumn: Int?, val known: Boolean) {

    companion object {

        /**
         * The frame of [sheet] for [range]; null when the read has no rows (an empty sheet). A range of whole rows (`3:5`)
         * keeps the used columns, not all the columns of the format.
         * zh-CN: [sheet] 对 [range] 的框架; 读取没有行 (空工作表) 时为 null. 整行范围 (`3:5`) 只保留已用的列, 而不是格式的全部列.
         */
        fun of(sheet: SheetMeta, range: CellRange?, limits: SheetLimits): Frame? {
            val used = sheet.used
            if (range != null) {
                val wholeRows = range.firstColumn == 1 && range.lastColumn == limits.maxColumns
                val lastColumn = when {
                    !wholeRows -> range.lastColumn
                    sheet.exact -> used?.lastColumn ?: return null
                    else -> null
                }
                return Frame(range.firstRow, range.lastRow, range.firstColumn, lastColumn, known = true)
            }
            if (sheet.exact) {
                used ?: return null
                return Frame(used.firstRow, used.lastRow, used.firstColumn, used.lastColumn, known = true)
            }
            return Frame(1, limits.maxRows, 1, null, known = false)
        }

    }

}

/**
 * Turns the cells of one sheet row into an array row or an object row (host contract "Row Chunks", roadmap D6, D34,
 * D70). Object rows carry every column name, a missing cell as null; a ragged frame extends the names with
 * `__EMPTY_n` when a row is wider than the header.
 * zh-CN: 把工作表一行的单元格转换为数组行或对象行 (宿主契约 "Row Chunks", 路线图 D6, D34, D70). 对象行带全部列名, 缺失的单元格为 null;
 * 参差框架中某行比表头宽时, 以 `__EMPTY_n` 延伸列名.
 */
class RowShaper(
    private val values: CellValues,
    private val shape: CellShape,
    private val firstColumn: Int,
    private val lastColumn: Int?,
    headerRaw: List<String?>?,
) {

    private val raw: MutableList<String?>? = headerRaw?.toMutableList()

    private var names: List<String>? = raw?.let { HeaderMapper.names(it) }

    init {
        if (lastColumn != null) extend(lastColumn - firstColumn + 1)
    }

    /** No cell of the frame holds a value. zh-CN: 框架内没有单元格有值. */
    fun isBlank(cells: List<CellData>): Boolean = cells.none { inFrame(it) && !it.isBlank }

    fun shape(row: Int, cells: List<CellData>): Any {
        val end = lastColumn ?: (cells.filter { inFrame(it) && !it.isBlank }.maxOfOrNull { it.column } ?: (firstColumn - 1))
        val width = end - firstColumn + 1
        val slots = arrayOfNulls<CellData>(width)
        for (cell in cells) {
            val i = cell.column - firstColumn
            if (i in 0 until width) slots[i] = cell
        }
        if (raw == null) {
            val list = ArrayList<Any?>(width)
            for (i in 0 until width) list += value(slots[i], row, firstColumn + i)
            return list
        }
        if (lastColumn == null) extend(width)
        val keys = names!!
        val map = LinkedHashMap<String, Any?>(keys.size * 2)
        keys.forEachIndexed { i, key -> map[key] = value(slots.getOrNull(i), row, firstColumn + i) }
        return map
    }

    private fun inFrame(cell: CellData): Boolean = cell.column >= firstColumn && (lastColumn == null || cell.column <= lastColumn)

    private fun extend(width: Int) {
        val raw = raw ?: return
        if (width <= raw.size) return
        while (raw.size < width) raw += null
        names = HeaderMapper.names(raw)
    }

    private fun value(cell: CellData?, row: Int, column: Int): Any? = when (shape) {
        CellShape.VALUE -> values.value(cell)
        CellShape.FORMATTED -> values.formatted(cell)
        CellShape.DETAIL -> values.detail(cell, row, column)
    }

    companion object {

        /** The header names of [row] over the frame columns (displayed text). zh-CN: [row] 在框架列上的表头名 (显示文本). */
        fun headerTexts(row: RawRow?, frame: Frame, values: CellValues): List<String?> {
            val cells = row?.cells.orEmpty().filter { it.column >= frame.firstColumn && (frame.lastColumn == null || it.column <= frame.lastColumn) }
            val end = frame.lastColumn ?: (cells.filter { !it.isBlank }.maxOfOrNull { it.column } ?: (frame.firstColumn - 1))
            val texts = arrayOfNulls<String>(end - frame.firstColumn + 1)
            for (cell in cells) texts[cell.column - frame.firstColumn] = values.text(cell).ifEmpty { null }
            return texts.toList()
        }

    }

}

/**
 * The shaped rows of a read in sheet order with one row of look-ahead (roadmap D70). Blank rows inside the frame are
 * skipped, or with `blankRows` filled in up to the last row that holds a value (never after it); filling starts at
 * [expected] (the first data row of a known frame, or `from`), or at the first row holding a value when null.
 * zh-CN: 一次读取的已成形行, 按工作表顺序, 带一行预读 (路线图 D70). 框架内的空行被跳过, 或在 `blankRows` 时补齐到最后一个有值的行为止
 * (不会越过它); 补齐从 [expected] 开始 (已知框架的首个数据行, 或 `from`), 为 null 时从第一个有值的行开始.
 */
class ShapedRows(
    private val cursor: SheetCursor,
    private val shaper: RowShaper,
    private var expected: Int?,
    private val lastRow: Int,
    private val blankRows: Boolean,
    private var pushback: RawRow? = null,
) : Closeable {

    private var data: RawRow? = null

    private var peeked: NumberedRow? = null

    private var done = false

    fun peek(): NumberedRow? {
        if (peeked == null && !done) {
            peeked = advance()
            if (peeked == null) done = true
        }
        return peeked
    }

    fun next(): NumberedRow? = peek().also { peeked = null }

    private fun advance(): NumberedRow? {
        val row = nextData() ?: return null
        val pad = expected
        if (blankRows && pad != null && pad < row.row) {
            expected = pad + 1
            return NumberedRow(pad, shaper.shape(pad, emptyList()))
        }
        data = null
        expected = row.row + 1
        return NumberedRow(row.row, shaper.shape(row.row, row.cells))
    }

    private fun nextData(): RawRow? {
        data?.let { return it }
        while (true) {
            val row = pushback?.also { pushback = null } ?: cursor.next() ?: return null
            if (row.row > lastRow) return null
            if (shaper.isBlank(row.cells)) continue
            data = row
            return row
        }
    }

    override fun close() = cursor.close()

}

/**
 * Packs shaped rows into chunks (host contract "Row Chunks"): a chunk closes at its row budget or before the row that
 * would take it past [maxBytes]; that row is kept for the next chunk. A single row above [hardLimit] fails with
 * `LIMIT_EXCEEDED`.
 * zh-CN: 把已成形行打包为行块 (宿主契约 "Row Chunks"): 行块在行数用尽时, 或在会使其超过 [maxBytes] 的那一行之前结束; 该行留给下一块.
 * 单行超过 [hardLimit] 报 `LIMIT_EXCEEDED`.
 */
class RowPacker(
    private val maxBytes: Int = XlsxContract.ROW_CHUNK_BYTES,
    private val hardLimit: Int = XlsxContract.MAX_CHUNK_BYTES,
) {

    private class Encoded(val row: Int, val bytes: ByteArray)

    private var pending: Encoded? = null

    /** The row held over from the last chunk. zh-CN: 上一块留下的行. */
    val pendingRow: Int? get() = pending?.row

    fun pack(rows: ShapedRows, maxRows: Int, index: Int): RowChunk {
        val output = ByteArrayOutputStream()
        output.write('['.code)
        var count = 0
        var size = 2
        var rowStart = 0
        var lastRow = 0
        while (count < maxRows) {
            val row = pending ?: rows.next()?.let { Encoded(it.sheetRow, RowJson.encodeRow(it.value, it.sheetRow)) } ?: break
            pending = null
            if (count == 0) {
                if (row.bytes.size + 2 > hardLimit) {
                    throw XlsxFailure.limitExceeded("row ${row.row} encodes to ${row.bytes.size} bytes, above the $hardLimit bytes ceiling of one chunk")
                }
                rowStart = row.row
            } else if (size + 1 + row.bytes.size > maxBytes) {
                pending = row
                break
            } else {
                output.write(','.code)
                size += 1
            }
            output.write(row.bytes)
            size += row.bytes.size
            lastRow = row.row
            count++
        }
        output.write(']'.code)
        return RowChunk(index, rowStart, count, lastRow, output.toByteArray())
    }

    /** The sheet row of the next row to send, null when none is left (reads ahead). zh-CN: 下一个要发送的行的工作表行号, 没有时为 null (会预读). */
    fun nextRow(rows: ShapedRows): Int? = pending?.row ?: rows.peek()?.sheetRow

}

/**
 * Opens the shaped rows of a read (roadmap D70): finds the frame and the header row, then positions a cursor at the
 * first data row. [Opened.start] is the row an empty answer reports.
 * zh-CN: 打开一次读取的已成形行 (路线图 D70): 确定框架与表头行, 再把游标定位到首个数据行. [Opened.start] 是空应答报告的行号.
 */
object RowReading {

    class Opened(val rows: ShapedRows?, val start: Int)

    fun open(book: Book, sheet: SheetMeta, request: ReadRequest, op: Op? = null): Opened {
        val emptyStart = request.from ?: request.range?.firstRow ?: 1
        val frame = Frame.of(sheet, request.range, book.limits) ?: return Opened(null, emptyStart)
        val values = CellValues(book.date1904, request.trim)
        val parse = (book as? CsvBook)?.let { request.csvParse(it.parse) }
        val cursorAt: (Int) -> SheetCursor = { from ->
            if (book is CsvBook && parse != null) book.cursor(from, op, parse) else book.cursor(sheet, from, op)
        }
        var headerRaw: List<String?>? = request.headerNames
        var dataStart = frame.firstRow
        var padFrom: Int? = if (frame.known) frame.firstRow else null
        var reuse: SheetCursor? = null
        var pushback: RawRow? = null
        if (request.header) {
            val cursor = cursorAt(frame.firstRow)
            try {
                val headerAt: Int
                var headerRow: RawRow? = null
                if (frame.known) {
                    val first = cursor.next()
                    if (first != null && first.row == frame.firstRow) headerRow = first else pushback = first
                    headerAt = frame.firstRow
                } else {
                    val probe = RowShaper(values, request.shape, frame.firstColumn, frame.lastColumn, null)
                    while (true) {
                        val row = cursor.next() ?: break
                        if (!probe.isBlank(row.cells)) {
                            headerRow = row
                            break
                        }
                    }
                    headerAt = headerRow?.row ?: run {
                        cursor.close()
                        return Opened(null, emptyStart)
                    }
                }
                if (request.headerNames == null) headerRaw = RowShaper.headerTexts(headerRow, frame, values)
                dataStart = headerAt + 1
                padFrom = dataStart
                reuse = cursor
            } catch (e: Throwable) {
                cursor.close()
                throw e
            }
        }
        val first = maxOf(dataStart, request.from ?: dataStart)
        val last = minOf(frame.lastRow, request.to ?: Int.MAX_VALUE)
        if (request.from != null) padFrom = first
        if (first > last) {
            reuse?.close()
            return Opened(null, request.from ?: first)
        }
        val cursor = if (reuse != null && first == dataStart) reuse else {
            reuse?.close()
            pushback = null
            cursorAt(first)
        }
        val shaper = try {
            RowShaper(values, request.shape, frame.firstColumn, frame.lastColumn, headerRaw)
        } catch (e: Throwable) {
            cursor.close()
            throw e
        }
        return Opened(ShapedRows(cursor, shaper, padFrom, last, request.blankRows, pushback), first)
    }

}

/**
 * The paging state of `readRows` on one workbook (roadmap D70). The host repeats a read with `from = nextRow`; when the
 * request is otherwise the same and `from` continues the last page, the open cursor goes on instead of reading the
 * sheet again from the top. `hasMore` is true when the chunk stopped at `ROW_CHUNK_ROWS` / `ROW_CHUNK_BYTES` before
 * `limit` while the frame still has rows; reaching `limit` answers `hasMore` false.
 * zh-CN: 一个工作簿上 `readRows` 的分页状态 (路线图 D70). 宿主以 `from = nextRow` 重复读取; 请求其余部分相同且 `from` 接续上一页时,
 * 已打开的游标继续读取, 而不是从头再读工作表. 行块在达到 `limit` 之前停在 `ROW_CHUNK_ROWS` / `ROW_CHUNK_BYTES` 且框架仍有行时,
 * `hasMore` 为 true; 达到 `limit` 时 `hasMore` 为 false.
 */
class RowPages : Closeable {

    class Page(val chunk: RowChunk, val rowStart: Int, val hasMore: Boolean, val nextRow: Int)

    private class Entry(val signature: String, val rows: ShapedRows, val packer: RowPacker, var low: Int, var high: Int, var index: Int)

    private var entry: Entry? = null

    fun read(book: Book, request: ReadRequest, op: Op? = null): Page {
        val sheet = book.resolve(request.sheet)
        if (request.limit == 0) return empty(request.from ?: 1)
        val maxRows = minOf(request.limit, XlsxContract.ROW_CHUNK_ROWS)
        val signature = "${sheet.index}|${request.signature}"
        val from = request.from
        var current = entry?.takeIf { it.signature == signature && from != null && from in it.low..it.high }
        if (current == null) {
            close()
            val opened = RowReading.open(book, sheet, request, op)
            val rows = opened.rows ?: return empty(opened.start)
            current = Entry(signature, rows, RowPacker(), opened.start, opened.start, 0)
            entry = current
        }
        try {
            val chunk = current.packer.pack(current.rows, maxRows, current.index++)
            if (chunk.rowCount == 0) {
                close()
                return Page(chunk, current.low, false, current.low)
            }
            val next = if (chunk.rowCount < request.limit) current.packer.nextRow(current.rows) else current.packer.pendingRow
            val hasMore = next != null && chunk.rowCount < request.limit
            val after = chunk.lastRow + 1
            if (next == null && !hasMore && chunk.rowCount < request.limit) {
                close()
            } else {
                current.low = after
                current.high = maxOf(after, next ?: after)
            }
            return Page(chunk, chunk.rowStart, hasMore, next ?: after)
        } catch (e: Throwable) {
            close()
            throw e
        }
    }

    override fun close() {
        val current = entry ?: return
        entry = null
        runCatching { current.rows.close() }
    }

    private fun empty(start: Int): Page = Page(RowChunk(0, start, 0, 0, EMPTY), start, false, start)

    private companion object {

        val EMPTY = byteArrayOf('['.code.toByte(), ']'.code.toByte())

    }

}

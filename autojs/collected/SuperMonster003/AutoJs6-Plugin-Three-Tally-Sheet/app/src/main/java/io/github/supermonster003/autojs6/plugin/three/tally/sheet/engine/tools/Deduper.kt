package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.WorkbookCopier
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.OutputStream

/**
 * `dedupe` (roadmap P2.8, D93): removes the rows of one sheet whose key repeats an earlier (`keep: first`, default) or a
 * later (`keep: last`) row, and writes the workbook in its own format.
 *
 * The key is the values of `columns` (1-based; absent: every column) compared by type and value: a number and the text of
 * the number differ, csv fields are compared as text as written (`1.0` and `1` differ). Rows whose key cells are all empty
 * are kept. With `header` (default true) row 1 is a header and kept. The other rows keep their order and close up;
 * other sheets are copied unchanged. A workbook that loads in full keeps its styles, merges, rules and sheet settings
 * ([WorkbookCopier]: a merge over removed rows shrinks; formulas on the deduplicated sheet, and formulas reading it, keep
 * their cached values with a warning, since their references would point at other rows); a larger one is copied by value
 * with a warning. csv / tsv keep their encoding, delimiter, BOM and line end. An encrypted workbook stays encrypted with
 * its password (D90).
 * zh-CN: `dedupe` (路线图 P2.8, D93): 删除一个 sheet 中键与之前 (`keep: first`, 默认) 或之后 (`keep: last`) 的行重复的行, 并以原格式写出工作簿.
 *
 * 键是 `columns` (1 基; 缺省为全部列) 的值, 按类型与值比较: 数字与该数字的文本不同, csv 字段按原文比较 (`1.0` 与 `1` 不同). 键单元格全部为空的行
 * 保留. `header` (默认 true) 时第 1 行是表头, 保留. 其余行保持顺序并向上合拢; 其他 sheet 原样复制. 能完整载入的工作簿保留样式, 合并区域, 规则与
 * sheet 设置 ([WorkbookCopier]: 跨越被删行的合并区域收缩; 去重 sheet 上的公式以及读取它的公式保留缓存值并附警告, 因为其引用会指向别的行); 更大的
 * 工作簿按值复制并附警告. csv / tsv 保留编码, 分隔符, BOM 与换行符. 加密的工作簿以原密码保持加密 (D90).
 */
object Deduper {

    class Request(
        val sheet: SheetSelector = SheetSelector.FirstVisible,
        /** 1-based key columns, null for every column. zh-CN: 1 基的键列, null 为全部列. */
        val columns: IntArray? = null,
        val keep: String = XlsxContract.KEEP_FIRST,
        val header: Boolean = true,
        val password: String? = null,
        val displayName: String? = null,
    ) {

        companion object {

            fun of(options: XlsxOptions, displayName: String?): Request {
                val columns = options.intArray(XlsxContract.KEY_COLUMNS)
                if (columns != null) {
                    if (columns.isEmpty()) throw XlsxFailure.invalid("${XlsxContract.KEY_COLUMNS} names no column; leave it out to compare every column")
                    columns.firstOrNull { it < 1 || it > XlsxContract.MAX_COLUMNS_XLSX }?.let {
                        throw XlsxFailure.invalid("${XlsxContract.KEY_COLUMNS} holds $it, not a column number from 1 to ${XlsxContract.MAX_COLUMNS_XLSX}")
                    }
                }
                return Request(
                    sheet = options.sheet(),
                    columns = columns?.distinct()?.toIntArray(),
                    keep = options.choice(XlsxContract.KEY_KEEP, XlsxContract.KEEPS, XlsxContract.KEEP_FIRST) ?: XlsxContract.KEEP_FIRST,
                    header = options.boolean(XlsxContract.KEY_HEADER, true),
                    password = options.string(XlsxContract.KEY_PASSWORD),
                    displayName = displayName,
                )
            }

        }

    }

    /** The result document (with `removed`) and the rows removed. zh-CN: 结果文档 (带 `removed`) 与删除的行数. */
    class Outcome(val result: LinkedHashMap<String, Any?>, val removed: Int)

    /**
     * Deduplicates [source] (a file the tool may change: an encrypted package is decrypted in place) as [request] says and
     * writes the result to [out], which stays open.
     * zh-CN: 按 [request] 对 [source] (工具可以改动的文件: 加密包会被原地解密) 去重, 把结果写到 [out], [out] 保持打开.
     */
    fun run(source: File, request: Request, out: OutputStream, tempDir: File, op: Op? = null, progress: RowProgress? = null): Outcome {
        op?.checkCancelled()
        val book = BookOpener.open(
            source,
            BookOpener.Request(displayName = request.displayName, password = request.password, parse = ToolSupport.VERBATIM),
            op,
        )
        book.use {
            val meta = book.measure(book.resolve(request.sheet), op)
            request.columns?.firstOrNull { it > book.limits.maxColumns }?.let {
                throw XlsxFailure.invalid("${XlsxContract.KEY_COLUMNS} holds $it; a ${book.format} sheet has ${book.limits.maxColumns} columns")
            }
            val rows = (meta.used?.lastRow ?: 0).toLong()
            val all = if (book is PoiBook) rows else ToolSupport.rowsOf(book.sheets.map { if (it.index == meta.index) meta else it })
            progress?.total((rows + all).takeIf { it > 0 } ?: -1L)
            val removed = removed(book, meta, request, op, progress)
            // Nothing removed: a plain copy, whose formulas stay formulas. zh-CN: 没有删除的行时原样复制, 公式保持为公式.
            val map = if (removed.isEmpty()) null else RowMap.except(removed)
            val copied = ToolSupport.offset(progress, rows)
            val result = when (book) {
                is PoiBook -> copy(book, meta, map, out, tempDir, op, copied)
                is CsvBook -> text(book, meta, map, out, op, copied)
                else -> values(book, meta, map, out, tempDir, op, copied)
            }
            result[XlsxContract.KEY_REMOVED] = removed.size
            return Outcome(result, removed.size)
        }
    }

    /** The rows to remove, ascending. zh-CN: 要删除的行, 升序. */
    private fun removed(book: Book, meta: SheetMeta, request: Request, op: Op?, progress: RowProgress?): IntArray {
        val first = request.keep == XlsxContract.KEEP_FIRST
        val seen = HashMap<String, Int>()
        val removed = ArrayList<Int>()
        val cursor = if (book is CsvBook) book.cursor(1, op, ToolSupport.VERBATIM) else book.cursor(meta, 1, op)
        var read = 0L
        cursor.use {
            while (true) {
                val raw = it.next() ?: break
                if (++read % ValueSink.TICK_ROWS == 0L) {
                    op?.checkCancelled()
                    progress?.rows(raw.row.toLong())
                }
                if (request.header && raw.row == 1) continue
                val key = key(raw.cells, request.columns) ?: continue
                if (first) {
                    if (seen.putIfAbsent(key, raw.row) != null) removed += raw.row
                } else {
                    seen.put(key, raw.row)?.let(removed::add)
                }
            }
        }
        progress?.rows((meta.used?.lastRow ?: 0).toLong())
        return removed.toIntArray().also { it.sort() }
    }

    /**
     * The key of a row: the typed values of [columns] (or of every non-empty cell, with their columns), null when they are
     * all empty.
     * zh-CN: 一行的键: [columns] 的带类型值 (或每个非空单元格的带类型值及其列), 全部为空时为 null.
     */
    internal fun key(cells: List<CellData>, columns: IntArray?): String? {
        val key = StringBuilder()
        if (columns == null) {
            for (cell in cells) {
                if (cell.isBlank) continue
                if (key.isNotEmpty()) key.append(SEPARATOR)
                key.append(cell.column).append(':')
                value(cell, key)
            }
            return key.takeIf { it.isNotEmpty() }?.toString()
        }
        var any = false
        for ((i, column) in columns.withIndex()) {
            if (i > 0) key.append(SEPARATOR)
            val cell = find(cells, column)
            if (cell == null || cell.isBlank) continue
            any = true
            value(cell, key)
        }
        return if (any) key.toString() else null
    }

    private fun find(cells: List<CellData>, column: Int): CellData? {
        var low = 0
        var high = cells.size - 1
        while (low <= high) {
            val mid = (low + high) ushr 1
            val at = cells[mid].column
            when {
                at < column -> low = mid + 1
                at > column -> high = mid - 1
                else -> return cells[mid]
            }
        }
        return null
    }

    private fun value(cell: CellData, key: StringBuilder) {
        when (cell.type) {
            XlsxContract.CELL_TYPE_NUMBER, XlsxContract.CELL_TYPE_DATE -> key.append('n').append(if (cell.number == 0.0) 0.0 else cell.number)
            XlsxContract.CELL_TYPE_BOOLEAN -> key.append('b').append(cell.number != 0.0)
            XlsxContract.CELL_TYPE_ERROR -> key.append('e').append(cell.string)
            else -> key.append('s').append(cell.string)
        }
    }

    /** A workbook in memory: a filtered copy. zh-CN: 内存中的工作簿: 过滤复制. */
    private fun copy(book: PoiBook, meta: SheetMeta, map: RowMap?, out: OutputStream, tempDir: File, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
        val format = book.format
        val warnings = ArrayList<String>()
        val source = book.workbook
        val macros = format == XlsxContract.FORMAT_XLSM && (source as? XSSFWorkbook)?.isMacroEnabled == true
        val copier = WorkbookCopier.start(format == XlsxContract.FORMAT_XLS, warnings, op, progress, "the deduplicated workbook")
        try {
            copier.add(source, WorkbookCopier.Plan((0 until source.numberOfSheets).toList(), rows = map?.let { mapOf(meta.index - 1 to it) } ?: emptyMap(), rules = true, macros = macros))
            val workbook = copier.finish()
            return ToolSupport.writeWorkbook(workbook, format, ToolSupport.outputPassword(book, format), warnings, out, tempDir, op)
        } finally {
            runCatching { copier.workbook.close() }
        }
    }

    /** csv / tsv: the kept records in the source dialect. zh-CN: csv / tsv: 以源方言写出保留的记录. */
    private fun text(book: CsvBook, meta: SheetMeta, map: RowMap?, out: OutputStream, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
        val charset = Saver.textCharset(book)
        val sink = ValueSink.text(book.format, out, charset, book.dialect.delimiter, book.dialect.encoding.hasBom, Saver.lineEnd(book), op = op, progress = progress)
        try {
            sink.sheet(meta.name, meta.used?.lastColumn ?: 0)
            ValueSink.copyRows(book, meta, sink, map, op, ToolSupport.VERBATIM)
        } catch (e: Throwable) {
            ToolSupport.closeQuietly(sink)
            throw e
        }
        val size = sink.finish(File(""))
        val warnings = ArrayList<String>()
        if (sink.replaced > 0) warnings += "${sink.replaced} characters cannot be written in ${charset.name()} and were replaced"
        return ToolSupport.result(book.format, sink.sheets, size, warnings)
    }

    /** A streamed workbook: a value copy. zh-CN: 流式读取的工作簿: 按值复制. */
    private fun values(book: Book, meta: SheetMeta, map: RowMap?, out: OutputStream, tempDir: File, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
        val format = book.format
        if (format == XlsxContract.FORMAT_XLSM) {
            throw XlsxFailure.unsupported("the xlsm workbook is too large to load in full, so its macros cannot be kept; convert it to xlsx and dedupe that")
        }
        val warnings = arrayListOf(
            "the workbook is too large to load in full and was copied by value: formulas keep their results, " +
                "number formats stay, other styles, merges and sheet settings were not kept",
        )
        val sink = ValueSink.workbook(format, ToolSupport.outputPassword(book, format), out, op, progress)
        val names = OutputNames.UniqueSheets()
        try {
            for (sheet in book.sheets) {
                sink.sheet(names.take(sheet.name))
                ValueSink.copyRows(book, sheet, sink, if (sheet.index == meta.index) map else null, op)
            }
        } catch (e: Throwable) {
            ToolSupport.closeQuietly(sink)
            throw e
        }
        val size = sink.finish(tempDir)
        warnings += sink.warnings
        return ToolSupport.result(format, sink.sheets, size, warnings)
    }

    /** Separates the values of a key. zh-CN: 分隔键中各值的字符. */
    private val SEPARATOR = 0.toChar()

}

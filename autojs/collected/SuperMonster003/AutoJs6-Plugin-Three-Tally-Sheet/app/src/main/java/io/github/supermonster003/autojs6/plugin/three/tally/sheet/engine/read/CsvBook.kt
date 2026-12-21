package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvDialect
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.Rfc4180Parser
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.ByteArrayInputStream
import java.io.File

/**
 * A csv / tsv file as a workbook of one sheet (roadmap D16, D72, D73). Every read streams the file through
 * [Rfc4180Parser], whatever the mode: `full` only means the exact used range was scanned on open, `stream` scans it
 * when `info` / `sheetInfo` asks. The encoding and the delimiter are detected once on open (or taken from the
 * `encoding` / `delimiter` options); numbers and booleans are parsed by [parse], which `readRows` may override. The
 * sheet is named after the file (`displayName` without its extension, at most 31 characters) or `Sheet1`.
 * zh-CN: 作为单工作表工作簿的 csv / tsv 文件 (路线图 D16, D72, D73). 无论哪种模式, 每次读取都经 [Rfc4180Parser] 流式读取文件:
 * `full` 只表示打开时已扫描精确已用范围, `stream` 在 `info` / `sheetInfo` 请求时扫描. 编码与分隔符在打开时探测一次 (或取自
 * `encoding` / `delimiter` 选项); 数字与布尔值按 [parse] 解析, `readRows` 可以覆盖. 工作表以文件命名 (`displayName` 去掉扩展名,
 * 最多 31 个字符), 否则为 `Sheet1`.
 */
class CsvBook private constructor(
    val file: File,
    override val format: String,
    override val mode: String,
    val dialect: CsvDialect,
    val parse: CsvParse,
    private val sheetName: String,
    /** Cells to expect, from the sample. zh-CN: 按样本估算的单元格数. */
    val estimatedCells: Long,
) : Book {

    @Volatile
    private var used: CellRange? = null

    @Volatile
    private var exact = false

    override val date1904: Boolean get() = false

    override val limits: SheetLimits get() = SheetLimits.XLSX

    override val sizeBytes: Long = file.length()

    override val sheets: List<SheetMeta> get() = listOf(SheetMeta(sheetName, 1, false, used, exact))

    override fun infoExtras(): Map<String, Any?> = linkedMapOf(
        "encoding" to dialect.encoding.name,
        "delimiter" to dialect.delimiter.toString(),
        "hasBom" to dialect.encoding.hasBom,
    )

    override fun measure(sheet: SheetMeta, op: Op?): SheetMeta {
        if (!exact) {
            synchronized(this) {
                if (!exact) {
                    used = scan(op)
                    exact = true
                }
            }
        }
        return sheets[0]
    }

    override fun layout(sheet: SheetMeta, op: Op?): SheetLayout = SheetLayout(emptyList(), 0, 0, null)

    override fun cursor(sheet: SheetMeta, fromRow: Int, op: Op?): SheetCursor = cursor(fromRow, op, parse)

    /** Rows with a parse setting of their own (`readRows` options). zh-CN: 使用独立解析设置的行 (`readRows` 选项). */
    fun cursor(fromRow: Int, op: Op?, parse: CsvParse): SheetCursor {
        val parser = parser()
        return object : SheetCursor {
            override fun next(): RawRow? {
                while (true) {
                    op?.checkCancelled()
                    val record = parser.next() ?: return null
                    val row = parser.row
                    if (row < fromRow) continue
                    val cells = ArrayList<CellData>(record.size)
                    record.forEachIndexed { i, text -> parse.cell(i + 1, text)?.let { cells += it } }
                    return RawRow(row, cells)
                }
            }

            override fun close() = parser.close()
        }
    }

    override fun close() = Unit

    private fun parser(): Rfc4180Parser {
        val input = file.inputStream()
        return try {
            Rfc4180Parser(CsvText.reader(input, dialect.encoding), dialect.delimiter, limits)
        } catch (e: Throwable) {
            input.close()
            throw e
        }
    }

    /** The cells that hold text: rows and columns of non-empty fields. zh-CN: 含文本的单元格: 非空字段的行与列. */
    private fun scan(op: Op?): CellRange? = parser().use { parser ->
        var firstRow = Int.MAX_VALUE
        var lastRow = 0
        var firstColumn = Int.MAX_VALUE
        var lastColumn = 0
        while (true) {
            val record = parser.next() ?: break
            if ((parser.row and 0xFF) == 0) op?.checkCancelled()
            var first = 0
            var last = 0
            record.forEachIndexed { i, text ->
                if (text.isNotEmpty()) {
                    if (first == 0) first = i + 1
                    last = i + 1
                }
            }
            if (last == 0) continue
            firstRow = minOf(firstRow, parser.row)
            lastRow = parser.row
            firstColumn = minOf(firstColumn, first)
            lastColumn = maxOf(lastColumn, last)
        }
        if (lastRow == 0) null else CellRange(firstRow, firstColumn, lastRow, lastColumn)
    }

    companion object {

        private const val MAX_SHEET_NAME = 31

        private const val DEFAULT_SHEET_NAME = "Sheet1"

        /**
         * Opens [file]. [mode] `full` / `stream` is the mode decided by the caller from [estimate]; `full` scans the used
         * range now.
         * zh-CN: 打开 [file]. [mode] `full` / `stream` 是调用方按 [estimate] 决定的模式; `full` 立即扫描已用范围.
         */
        fun open(file: File, format: String, mode: String, dialect: CsvDialect, parse: CsvParse, displayName: String?, estimate: Long, op: Op? = null): CsvBook {
            val book = CsvBook(file, format, mode, dialect, parse, sheetName(displayName), estimate)
            if (mode == XlsxContract.MODE_FULL) book.measure(book.sheets[0], op)
            return book
        }

        /**
         * The dialect of [file] and its cell count estimated from the first 64 KiB: fields in the sample scaled by the
         * file size over the sample size.
         * zh-CN: [file] 的方言, 以及按前 64 KiB 估算的单元格数: 样本中的字段数按文件大小与样本大小之比放大.
         */
        fun probe(file: File, format: String, encoding: String?, delimiter: String?): Pair<CsvDialect, Long> {
            // Only the sample bytes are used after the file is closed. zh-CN: 文件关闭后只使用样本字节.
            val sample = file.inputStream().use { CsvText.sample(it) }
            val dialect = CsvText.dialect(sample, format, encoding, delimiter)
            var fields = 0L
            Rfc4180Parser(CsvText.reader(ByteArrayInputStream(sample.bytes, 0, sample.length), dialect.encoding), dialect.delimiter).use { parser ->
                while (true) {
                    val record = parser.next() ?: break
                    fields += record.count { it.isNotEmpty() }
                }
            }
            val size = file.length()
            val estimate = if (sample.complete || sample.length == 0) fields else (fields.toDouble() * size / sample.length).toLong()
            return dialect to estimate
        }

        fun sheetName(displayName: String?): String {
            val base = displayName?.substringAfterLast('/')?.substringAfterLast(92.toChar())?.let { name ->
                if (name.contains('.')) name.substringBeforeLast('.') else name
            }?.trim().orEmpty()
            // Excel forbids these in sheet names. zh-CN: Excel 的工作表名不允许这些字符.
            val clean = base.filter { it !in FORBIDDEN && it.code >= 32 }.trim('\'').trim()
            return clean.take(MAX_SHEET_NAME).ifEmpty { DEFAULT_SHEET_NAME }
        }

        private val FORBIDDEN = setOf(':', 92.toChar(), '/', '?', '*', '[', ']')

    }

}

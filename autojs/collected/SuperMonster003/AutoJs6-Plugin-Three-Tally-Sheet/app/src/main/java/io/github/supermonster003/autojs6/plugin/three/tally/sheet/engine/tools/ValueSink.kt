package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.ColumnAutoWidth
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.TextMeasurers
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.CellWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.BuiltinFormats
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.FormulaError
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.Closeable
import java.io.File
import java.io.OutputStream
import java.nio.charset.Charset
import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/**
 * Writes cell values row by row into a new output (roadmap P2.8, D89 / D92), for what a workbook copy
 * ([io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.WorkbookCopier]) cannot serve: text outputs, text inputs,
 * workbooks opened in mode `stream` and `merge` in mode `rows`. Values keep their type (numbers, dates with their
 * number format, strings, booleans, errors); formulas keep their cached results, other styles do not carry over. xlsx goes
 * through SXSSF (rows beyond a window of 100 go to compressed temporary files), xls is built in memory (at most
 * 65,536 rows and 256 columns, else `LIMIT_EXCEEDED`), ods is built in memory and exported by [OdsExporter] (at most
 * [OdsExporter.limit] cells, else `LIMIT_EXCEEDED`, roadmap P7.2), csv / tsv are written as the rows come. Workbook outputs get
 * column widths from the displayed text ([ColumnAutoWidth] rules, at most [ColumnAutoWidth.MAX_ROWS] rows per sheet).
 * Every [TICK_ROWS] rows the sink checks for cancellation and reports progress.
 * zh-CN: 把单元格值逐行写入新输出 (路线图 P2.8, D89 / D92), 用于工作簿复制无法处理的情况: 文本输出, 文本输入, 以 `stream` 模式打开的工作簿,
 * 以及 `rows` 模式的 `merge`. 值保留类型 (数字, 带数字格式的日期, 字符串, 布尔, 错误); 公式保留缓存结果, 其他样式不带过去. xlsx 经 SXSSF 写出 (100 行
 * 窗口之外的行进入压缩临时文件), xls 在内存中构建 (至多 65,536 行, 256 列, 否则报 `LIMIT_EXCEEDED`), ods 在内存中构建后由 [OdsExporter] 导出
 * (至多 [OdsExporter.limit] 个单元格, 否则报 `LIMIT_EXCEEDED`, 路线图 P7.2), csv / tsv 随行写出. 工作簿输出按显示文本设置
 * 列宽 (规则同 [ColumnAutoWidth], 每个 sheet 至多 [ColumnAutoWidth.MAX_ROWS] 行). 每 [TICK_ROWS] 行检查一次取消并报告进度.
 */
internal abstract class ValueSink(val format: String, protected val op: Op?, private val progress: RowProgress?) : Closeable {

    private val counts = ArrayList<SheetCount>()

    private var name: String? = null

    private var lastRow = 0

    private var lastColumn = 0

    /** Rows written so far over every sheet. zh-CN: 到目前为止在全部 sheet 中写出的行数. */
    var written = 0L
        private set

    /** Rows done before this sink, added to the progress it reports. zh-CN: 本输出之前已完成的行数, 计入报告的进度. */
    var base = 0L

    /** The sheets written, each with its last row and column. zh-CN: 写出的 sheet, 各带最后一行与最后一列. */
    val sheets: List<SheetCount>
        get() = counts + listOfNotNull(name?.let { SheetCount(it, lastRow, lastColumn) })

    /** Characters a csv / tsv output replaced with `?` (not in its charset). zh-CN: csv / tsv 输出替换为 `?` 的字符数 (不在其字符集中). */
    open val replaced: Int get() = 0

    /** Warnings of writing the output (an ods export), known after [finish]. zh-CN: 写出输出时的警告 (ods 导出), 在 [finish] 之后可知. */
    open val warnings: List<String> get() = emptyList()

    /**
     * Starts a sheet named [sheetName]; csv / tsv records are padded to [width] fields (the used columns of the
     * source, so trailing empty fields survive).
     * zh-CN: 开始名为 [sheetName] 的 sheet; csv / tsv 记录补齐到 [width] 个字段 (源的已用列数, 末尾的空字段因此得以保留).
     */
    fun sheet(sheetName: String, width: Int = 0) {
        name?.let {
            endSheet()
            counts += SheetCount(it, lastRow, lastColumn)
        }
        name = sheetName
        lastRow = 0
        lastColumn = 0
        startSheet(sheetName, width)
    }

    /**
     * Writes [cells] at 1-based [row], below the rows written so far; [date1904] is the date system of their source.
     * zh-CN: 把 [cells] 写在 1 基的第 [row] 行, 位于已写的行之下; [date1904] 为其来源的日期系统.
     */
    fun row(row: Int, cells: List<CellData>, date1904: Boolean) {
        if (name == null) sheet(DEFAULT_SHEET)
        writeRow(row, cells, date1904)
        lastRow = max(lastRow, row)
        for (cell in cells) if (!cell.isBlank && cell.column > lastColumn) lastColumn = cell.column
        if (++written % TICK_ROWS == 0L) {
            op?.checkCancelled()
            progress?.rows(base + written)
        }
    }

    /**
     * Writes what is left and answers the bytes written. The sink is closed afterwards, also on failure.
     * zh-CN: 写出剩余内容并返回写出的字节数. 之后关闭本输出, 失败时也关闭.
     */
    fun finish(tempDir: File): Long = try {
        if (name == null) sheet(DEFAULT_SHEET)
        endSheet()
        progress?.rows(base + written)
        op?.checkCancelled()
        complete(tempDir)
    } finally {
        close()
    }

    protected abstract fun startSheet(sheetName: String, width: Int)

    protected abstract fun writeRow(row: Int, cells: List<CellData>, date1904: Boolean)

    protected open fun endSheet() = Unit

    /** Writes what is left; answers the bytes written in all. zh-CN: 写出剩余内容; 返回总共写出的字节数. */
    protected abstract fun complete(tempDir: File): Long

    /** csv / tsv, written as the rows come; one sheet. zh-CN: csv / tsv, 随行写出; 只有一个 sheet. */
    private class TextSink(
        format: String,
        out: OutputStream,
        charset: Charset,
        delimiter: Char,
        bom: Boolean,
        lineEnd: String,
        private val formatted: Boolean,
        op: Op?,
        progress: RowProgress?,
    ) : ValueSink(format, op, progress) {

        private val counted = Saver.Counting(out, op)

        private val writer = CsvWriter(counted, charset, delimiter, bom, lineEnd = lineEnd)

        private val values = arrayOfNulls<CellValues>(2)

        private var width = 0

        private var next = 1

        private var started = false

        override val replaced: Int get() = writer.replaced

        override fun startSheet(sheetName: String, width: Int) {
            check(!started) { "a $format output holds one sheet" }
            started = true
            this.width = width
        }

        override fun writeRow(row: Int, cells: List<CellData>, date1904: Boolean) {
            while (next < row) {
                writer.writeRecord(arrayOfNulls<String>(width).asList())
                next++
            }
            val fields = arrayOfNulls<String>(max(width, cells.maxOfOrNull { it.column } ?: 0))
            for (cell in cells) fields[cell.column - 1] = text(cell, date1904)
            writer.writeRecord(fields.asList())
            next = row + 1
        }

        private fun text(cell: CellData, date1904: Boolean): String? {
            if (!formatted) return Saver.text(cell, date1904)
            val index = if (date1904) 1 else 0
            val format = values[index] ?: CellValues(date1904).also { values[index] = it }
            return format.formatted(cell)
        }

        override fun complete(tempDir: File): Long {
            writer.flush()
            return counted.count
        }

        override fun close() {
            runCatching { writer.flush() }
        }

    }

    /** xlsx through SXSSF, xls or ods in memory. zh-CN: xlsx 经 SXSSF, xls 或 ods 在内存中. */
    private class WorkbookSink(
        format: String,
        private val workbook: Workbook,
        private val password: String?,
        private val out: OutputStream,
        op: Op?,
        progress: RowProgress?,
    ) : ValueSink(format, op, progress) {

        private val limits = SheetLimits.forFormat(format)

        private val cellLimit = if (format == XlsxContract.FORMAT_ODS) OdsExporter.limit() else Long.MAX_VALUE

        private var cellCount = 0L

        private var exported: List<String> = emptyList()

        override val warnings: List<String> get() = exported

        private val formats = workbook.createDataFormat()

        private val styles = HashMap<String, CellStyle>()

        private val values = arrayOfNulls<CellValues>(2)

        private val font = workbook.getFontAt(0)

        private val points = font.fontHeightInPoints.toDouble()

        private val measurer = TextMeasurers.current()

        private val digit: Float = measurer.width("0", font.fontName, points, font.bold, font.italic).takeIf { it > 0f } ?: 7f

        private val widths = HashMap<Int, Double>()

        private var measured = 0

        private var sheet: Sheet? = null

        override fun startSheet(sheetName: String, width: Int) {
            sheet = try {
                workbook.createSheet(sheetName)
            } catch (e: IllegalArgumentException) {
                throw XlsxFailure.invalid("cannot add the sheet \"$sheetName\": ${e.message}")
            }
            widths.clear()
            measured = 0
        }

        override fun writeRow(row: Int, cells: List<CellData>, date1904: Boolean) {
            val sheet = sheet!!
            if (row > limits.maxRows) {
                if (cells.all { it.isBlank }) return
                throw XlsxFailure.limitExceeded("row $row is beyond the last row ${limits.maxRows} of $format").at(sheet.sheetName, CellRef(row, 1).toA1())
            }
            val target = sheet.createRow(row - 1)
            val measure = measured++ < ColumnAutoWidth.MAX_ROWS
            for (cell in cells) {
                if (cell.isBlank) continue
                if (cell.column > limits.maxColumns) {
                    throw XlsxFailure.limitExceeded("column ${cell.column} is beyond the last column ${limits.maxColumns} of $format")
                        .at(sheet.sheetName, CellRef(row, cell.column).toA1())
                }
                if (++cellCount > cellLimit) {
                    throw XlsxFailure.limitExceeded("the output holds more than the $cellLimit cells an ods save allows; write xlsx instead")
                        .at(sheet.sheetName, CellRef(row, cell.column).toA1())
                }
                val written = target.createCell(cell.column - 1)
                when (cell.type) {
                    XlsxContract.CELL_TYPE_NUMBER -> {
                        written.setCellValue(cell.number)
                        style(numberFormat(cell))?.let { written.cellStyle = it }
                    }
                    XlsxContract.CELL_TYPE_DATE -> {
                        written.setCellValue(if (date1904) cell.number + DAYS_1904 else cell.number)
                        written.cellStyle = style(numberFormat(cell) ?: CellWriter.DEFAULT_DATE_FORMAT)
                    }
                    XlsxContract.CELL_TYPE_BOOLEAN -> written.setCellValue(cell.number != 0.0)
                    XlsxContract.CELL_TYPE_ERROR -> {
                        val code = cell.string?.let { runCatching { FormulaError.forString(it).code }.getOrNull() }
                        if (code != null) written.setCellErrorValue(code) else written.setCellValue(cell.string.orEmpty())
                    }
                    else -> {
                        val text = cell.string.orEmpty()
                        if (text.length > CellWriter.MAX_TEXT) {
                            throw XlsxFailure.limitExceeded("a cell holds at most ${CellWriter.MAX_TEXT} characters, got ${text.length}")
                                .at(sheet.sheetName, CellRef(row, cell.column).toA1())
                        }
                        written.setCellValue(text)
                    }
                }
                if (measure) measure(cell, date1904)
            }
        }

        private fun numberFormat(cell: CellData): String? {
            val text = cell.formatString ?: BuiltinFormats.getBuiltinFormat(cell.formatIndex)
            return text?.takeUnless { it.isEmpty() || it.equals(GENERAL, ignoreCase = true) }
        }

        private fun style(format: String?): CellStyle? {
            format ?: return null
            return styles.getOrPut(format) {
                workbook.createCellStyle().also { it.dataFormat = formats.getFormat(format) }
            }
        }

        private fun measure(cell: CellData, date1904: Boolean) {
            val index = if (date1904) 1 else 0
            val format = values[index] ?: CellValues(date1904).also { values[index] = it }
            val text = format.text(cell)
            if (text.isEmpty()) return
            val pixels = text.split('\n').maxOf { measurer.width(it, font.fontName, points, font.bold, font.italic).toDouble() }
            val column = cell.column - 1
            if (pixels > (widths[column] ?: 0.0)) widths[column] = pixels
        }

        override fun endSheet() {
            val sheet = sheet ?: return
            for ((column, pixels) in widths) {
                val characters = min(ColumnAutoWidth.MAX_WIDTH, ceil((pixels + PADDING_PIXELS * digit / DIGIT_PIXELS) / digit * 256) / 256)
                sheet.setColumnWidth(column, (characters * 256).roundToInt())
            }
            widths.clear()
        }

        override fun complete(tempDir: File): Long {
            tempDir.mkdirs()
            val counted = Saver.Counting(out, op)
            if (format == XlsxContract.FORMAT_ODS) {
                exported = OdsExporter.write(workbook, counted, password, tempDir, op)
            } else {
                CryptoWriter.write(format, password, counted, tempDir, op) { workbook.write(it) }
            }
            counted.flush()
            return counted.count
        }

        override fun close() {
            (workbook as? SXSSFWorkbook)?.let { runCatching { it.dispose() } }
            runCatching { workbook.close() }
        }

    }

    companion object {

        /** Rows between progress reports. zh-CN: 两次进度报告之间的行数. */
        const val TICK_ROWS = 256L

        const val DEFAULT_SHEET = "Sheet1"

        private const val DAYS_1904 = 1462.0

        private const val GENERAL = "General"

        private const val PADDING_PIXELS = 5.0

        private const val DIGIT_PIXELS = 7.0

        private const val ROW_WINDOW = 100

        /**
         * A workbook sink of [format] (xlsx, xls or ods; a value copy holds no macros, so never xlsm) writing to [out],
         * encrypted with [password] when it is not null.
         * zh-CN: 写到 [out] 的 [format] (xlsx, xls 或 ods; 值复制不含宏, 因此不会是 xlsm) 工作簿输出, [password] 不为 null 时加密.
         */
        fun workbook(format: String, password: String?, out: OutputStream, op: Op?, progress: RowProgress?): ValueSink {
            require(format == XlsxContract.FORMAT_XLSX || format == XlsxContract.FORMAT_XLS || format == XlsxContract.FORMAT_ODS) {
                "a value copy writes xlsx, xls or ods, not $format"
            }
            val workbook: Workbook = when (format) {
                XlsxContract.FORMAT_XLS -> HSSFWorkbook()
                XlsxContract.FORMAT_ODS -> XSSFWorkbook()
                else -> SXSSFWorkbook(null, ROW_WINDOW, true, false)
            }
            return WorkbookSink(format, workbook, password, out, op, progress)
        }

        /**
         * A csv / tsv sink writing to [out] as the rows come; [formatted] writes the displayed text of numbers and
         * dates instead of plain values.
         * zh-CN: 随行写到 [out] 的 csv / tsv 输出; [formatted] 时数字与日期写显示文本而非普通值.
         */
        fun text(
            format: String,
            out: OutputStream,
            charset: Charset,
            delimiter: Char,
            bom: Boolean,
            lineEnd: String = CsvWriter.CRLF,
            formatted: Boolean = false,
            op: Op? = null,
            progress: RowProgress? = null,
        ): ValueSink = TextSink(format, out, charset, delimiter, bom, lineEnd, formatted, op, progress)

        /**
         * Copies the rows of [meta] in [book] into the current sheet of [sink]; with [map] only the rows it keeps, at the
         * rows it maps them to. A csv book is read with [parse] when given (verbatim text for a csv output).
         * zh-CN: 把 [book] 中 [meta] 的行复制到 [sink] 的当前 sheet; 给出 [map] 时只复制其保留的行, 放到其映射的行. 给出 [parse] 时以它读取 csv
         * (csv 输出用逐字文本).
         */
        fun copyRows(book: Book, meta: SheetMeta, sink: ValueSink, map: RowMap?, op: Op?, parse: CsvParse? = null) {
            val cursor = if (book is CsvBook && parse != null) book.cursor(1, op, parse) else book.cursor(meta, 1, op)
            cursor.use {
                while (true) {
                    val raw = it.next() ?: break
                    val at = if (map == null) raw.row else map.map(raw.row)
                    if (at < 0) continue
                    sink.row(at, raw.cells, book.date1904)
                }
            }
        }

    }

}

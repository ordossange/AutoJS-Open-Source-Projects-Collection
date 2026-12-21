package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.StreamXlsBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.StreamXlsxBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import org.apache.poi.ss.usermodel.Workbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.Closeable
import java.io.File
import java.io.OutputStream

/**
 * Progress of a tool (roadmap P2.8): [rows] receives the number of rows copied so far, counted over every sheet and
 * input; [total] the rows the tool expects in all, once it knows them (-1: unknown). A csv / tsv recode counts bytes
 * read instead of rows. The caller turns the two into a percentage.
 * zh-CN: 工具的进度 (路线图 P2.8): [rows] 收到到目前为止复制的行数, 计入每个 sheet 与每个输入; [total] 收到工具预计的总行数, 在工具得知时
 * 给出 (-1 为未知). csv / tsv 重编码以读取的字节数代替行数. 调用方据此换算百分比.
 */
fun interface RowProgress {

    fun rows(done: Long)

    fun total(rows: Long) = Unit

}

/** The rows, columns and name of one written sheet. zh-CN: 写出的一个 sheet 的名称, 行数与列数. */
class SheetCount(val name: String, val rows: Int, val cols: Int)

/**
 * What the tools of roadmap P2.8 share: opening an input in full for a copy, closing what was opened, writing a copied
 * workbook through [Saver], the password of an output (D90) and the result document.
 * zh-CN: 路线图 P2.8 的工具共用的部分: 为复制完整打开输入, 关闭已打开的内容, 经 [Saver] 写出复制的工作簿, 输出的密码 (D90) 与结果文档.
 */
internal object ToolSupport {

    /** csv parsing that keeps every field as text, so `007` and `1.50` stay as they are. zh-CN: 把每个字段都保留为文本的 csv 解析, `007` 与 `1.50` 因此保持原样. */
    val VERBATIM = CsvParse(numbers = false, booleans = false)

    fun isText(format: String?): Boolean = format == XlsxContract.FORMAT_CSV || format == XlsxContract.FORMAT_TSV

    fun isWorkbook(format: String?): Boolean = format == XlsxContract.FORMAT_XLSX || format == XlsxContract.FORMAT_XLSM ||
        format == XlsxContract.FORMAT_XLS || format == XlsxContract.FORMAT_ODS

    /** [request] in mode `full`. zh-CN: 模式为 `full` 的 [request]. */
    fun full(request: BookOpener.Request): BookOpener.Request = with(request) {
        BookOpener.Request(format, XlsxContract.MODE_FULL, displayName, password, encoding, delimiter, parse, zipBombCheck, maxCells)
    }

    /** [request] parsing csv fields with [parse]. zh-CN: 以 [parse] 解析 csv 字段的 [request]. */
    fun parsing(request: BookOpener.Request, parse: CsvParse): BookOpener.Request = with(request) {
        BookOpener.Request(format, mode, displayName, password, encoding, delimiter, parse, zipBombCheck, maxCells)
    }

    /**
     * [file] opened in full for writing: a POI workbook, or a csv file loaded into an xlsx overlay. Close it with
     * [close].
     * zh-CN: 为写入完整打开的 [file]: POI 工作簿, 或载入 xlsx 叠加层的 csv 文件. 用 [close] 关闭.
     */
    fun openEditor(file: File, request: BookOpener.Request, op: Op?): BookEditor {
        val book = BookOpener.open(file, full(request), op)
        return try {
            BookEditor.of(book, op).also { it.materialize(op) }
        } catch (e: Throwable) {
            runCatching { book.close() }
            throw e
        }
    }

    /** Closes [editor] and, for a csv overlay, the file it reads. zh-CN: 关闭 [editor], csv 叠加层还关闭其读取的文件. */
    fun close(editor: BookEditor?) {
        editor ?: return
        runCatching { editor.close() }
        editor.source?.let { runCatching { it.close() } }
    }

    fun closeQuietly(closeable: Closeable?) {
        closeable ?: return
        runCatching { closeable.close() }
    }

    /**
     * The password of a tool output (roadmap D90): a workbook output is encrypted with the password [book] was opened
     * with, a csv / tsv output is plain text (with the warning of [textWarning]).
     * zh-CN: 工具输出的密码 (路线图 D90): 工作簿输出以 [book] 打开时的密码加密, csv / tsv 输出为明文 (附 [textWarning] 的警告).
     */
    fun outputPassword(book: Book?, format: String): String? = if (isText(format)) null else book?.encryption?.password

    /** The warning of an encrypted [book] written as text, null otherwise. zh-CN: 加密的 [book] 写为文本时的警告, 其他情况为 null. */
    fun textWarning(book: Book?, format: String): String? = book?.let { CryptoWriter.saveWarning(it, format) }

    /**
     * Writes [workbook] (built by [io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.WorkbookCopier], same family as
     * [format]; an XSSF workbook for ods, which [Saver] exports) through [Saver.save]; [warnings] come first in the result.
     * [workbook] is not closed.
     * zh-CN: 经 [Saver.save] 写出 [workbook] (由 WorkbookCopier 构建, 与 [format] 同族; ods 用 XSSF 工作簿, 由 [Saver] 导出); [warnings]
     * 排在结果的前面. 不关闭 [workbook].
     */
    fun writeWorkbook(
        workbook: Workbook,
        format: String,
        password: String?,
        warnings: List<String>,
        out: OutputStream,
        tempDir: File,
        op: Op?,
    ): LinkedHashMap<String, Any?> {
        val editor = BookEditor.of(PoiBook.wrap(workbook, format, 0L), op)
        val result = Saver.save(editor, format, password, false, out, tempDir, op)
        result["warnings"] = warnings + (result["warnings"] as? List<*>).orEmpty().map { it.toString() }
        return result
    }

    /** The result document `{format, sheets: [{name, rows, cols}], sizeBytes, warnings}`. zh-CN: 结果文档 `{format, sheets: [{name, rows, cols}], sizeBytes, warnings}`. */
    fun result(format: String, sheets: List<SheetCount>, sizeBytes: Long, warnings: List<String>): LinkedHashMap<String, Any?> = linkedMapOf(
        "format" to format,
        "sheets" to sheets.map { linkedMapOf("name" to it.name, "rows" to it.rows, "cols" to it.cols) },
        "sizeBytes" to sizeBytes,
        "warnings" to warnings,
    )

    /** The rows [sheets] are expected to hold, for a percentage. zh-CN: [sheets] 预计包含的行数, 用于百分比. */
    fun rowsOf(sheets: List<SheetMeta>): Long = sheets.sumOf { (it.used?.lastRow ?: 0).toLong() }

    /**
     * The cells [book] is expected to hold, as [BookOpener] estimates them to choose between a full and a streamed load.
     * zh-CN: [book] 预计包含的单元格数, 与 [BookOpener] 选择完整载入或流式读取时的估计相同.
     */
    fun estimatedCells(book: Book): Long = when (book) {
        is StreamXlsxBook -> book.estimatedCells
        is StreamXlsBook -> book.estimatedCells
        is CsvBook -> book.estimatedCells
        else -> book.sheets.sumOf { it.used?.cellCount ?: 0L }
    }

    /** [progress] with [base] rows added to what it receives. zh-CN: 在收到的行数上加上 [base] 行的 [progress]. */
    fun offset(progress: RowProgress?, base: Long): RowProgress? = progress?.let { RowProgress { done -> it.rows(base + done) } }

    /**
     * The warning naming sheets renamed because their names were taken, null when none was.
     * zh-CN: 列出因名称被占用而改名的 sheet 的警告, 没有改名时为 null.
     */
    fun renamedWarning(renamed: List<Pair<String, String>>): String? {
        if (renamed.isEmpty()) return null
        val shown = renamed.take(SHOWN_RENAMES).joinToString(", ") { (wanted, given) -> "\"$wanted\" -> \"$given\"" }
        val more = if (renamed.size > SHOWN_RENAMES) " and ${renamed.size - SHOWN_RENAMES} more" else ""
        return "${renamed.size} sheets were renamed because their names were taken: $shown$more"
    }

    /** [cell] moved to 1-based [column]. zh-CN: 移到 1 基第 [column] 列的 [cell]. */
    fun at(cell: CellData, column: Int): CellData =
        if (column == cell.column) cell else CellData(column, cell.type, cell.number, cell.string, cell.formula, cell.style, cell.formatIndex, cell.formatString)

    private const val SHOWN_RENAMES = 5

    /**
     * The format of an output named [displayName] or else [fallback]; xlsm only when the source keeps macros
     * ([macros]), else xlsx.
     * zh-CN: 名为 [displayName] 的输出的格式, 否则为 [fallback]; 只有源保留宏 ([macros]) 时才是 xlsm, 否则为 xlsx.
     */
    fun outputFormat(requested: String?, fallback: String, macros: Boolean): String {
        val format = requested ?: fallback
        return if (format == XlsxContract.FORMAT_XLSM && !macros) XlsxContract.FORMAT_XLSX else format
    }

}

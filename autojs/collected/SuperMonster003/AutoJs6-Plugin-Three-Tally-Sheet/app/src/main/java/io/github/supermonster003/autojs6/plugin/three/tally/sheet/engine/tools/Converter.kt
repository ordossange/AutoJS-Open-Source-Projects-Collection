package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvRecode
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.DelimiterSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.EncodingDetector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.FileInputStream
import java.io.OutputStream
import java.nio.charset.Charset

/**
 * `convert` (roadmap P2.8, D89, P7.2): any of the six formats to any other.
 *
 * - csv / tsv to csv / tsv: recoded record by record ([CsvRecode]); `encoding`, `delimiter` and `bom` describe the
 *   output, the source dialect is sniffed (`sourceFormat` helps).
 * - csv / tsv to a workbook: `encoding` and `delimiter` describe the source, `parseNumbers` (default true) and
 *   `parseBooleans` turn fields into numbers and booleans, columns get widths from their text.
 * - a workbook to csv / tsv: the sheet of `sheet` / `sheetIndex` (default the first visible one) is written, the others
 *   are not (a warning says so; `split` by sheet writes one file per sheet); `encoding` (default UTF-8), `delimiter`,
 *   `bom` (default true) and `formatted` (displayed text instead of plain values) describe the output.
 * - a workbook to a workbook: a workbook that fits in memory is saved through [Saver] (styles, merges, formulas and the
 *   other sheet settings carry over; xls <-> xlsx through
 *   [io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.WorkbookCopier]; ods out through
 *   [io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter]); a larger one is copied by value
 *   ([ValueSink], with a warning). An ods source does the same with the ods full-load limit (D275). xlsm only from
 *   xlsm (`UNSUPPORTED` otherwise), xlsm to xlsx drops the macros.
 *
 * An encrypted source needs `password`; a workbook output keeps it, a csv / tsv output is plain text with a warning (D90).
 * zh-CN: `convert` (路线图 P2.8, D89, P7.2): 六种格式之间任意互转.
 *
 * - csv / tsv 转 csv / tsv: 逐条记录重编码 ([CsvRecode]); `encoding`, `delimiter` 与 `bom` 描述输出, 源的方言自动探测 (`sourceFormat` 可辅助).
 * - csv / tsv 转工作簿: `encoding` 与 `delimiter` 描述源, `parseNumbers` (默认 true) 与 `parseBooleans` 把字段转为数字与布尔, 列宽按文本设置.
 * - 工作簿转 csv / tsv: 写出 `sheet` / `sheetIndex` 指定的 sheet (默认第一个可见 sheet), 其他 sheet 不写 (附警告; 按 sheet `split` 可每个 sheet
 *   一个文件); `encoding` (默认 UTF-8), `delimiter`, `bom` (默认 true) 与 `formatted` (写显示文本而非普通值) 描述输出.
 * - 工作簿转工作簿: 放得进内存的工作簿经 [Saver] 保存 (样式, 合并, 公式与其他 sheet 设置都带过去; xls 与 xlsx 之间经 WorkbookCopier, 输出 ods 经
 *   OdsExporter); 更大的工作簿按值复制 ([ValueSink], 附警告). ods 源按 ods 整载上限同样处理 (D275). 只有 xlsm 能转为 xlsm
 *   (否则 `UNSUPPORTED`), xlsm 转 xlsx 时去掉宏.
 *
 * 加密的源需要 `password`; 工作簿输出沿用该密码, csv / tsv 输出为明文并附警告 (D90).
 */
object Converter {

    class Request(
        /** The target format. zh-CN: 目标格式. */
        val format: String,
        val sourceFormat: String? = null,
        val sourceEncoding: String? = null,
        val displayName: String? = null,
        val sheet: SheetSelector = SheetSelector.FirstVisible,
        val encoding: String? = null,
        val delimiter: String? = null,
        val bom: Boolean = true,
        val password: String? = null,
        val parseNumbers: Boolean = true,
        val parseBooleans: Boolean = false,
        val formatted: Boolean = false,
    ) {

        companion object {

            /** The request of a `convert` call; [displayName] names the input. zh-CN: `convert` 调用的请求; [displayName] 为输入的名称. */
            fun of(options: XlsxOptions, displayName: String?): Request = Request(
                format = options.format() ?: throw XlsxFailure.invalid("${XlsxContract.KEY_FORMAT} is missing"),
                sourceFormat = options.format(XlsxContract.KEY_SOURCE_FORMAT),
                sourceEncoding = options.string(XlsxContract.KEY_SOURCE_ENCODING),
                displayName = displayName,
                sheet = options.sheet(),
                encoding = options.string(XlsxContract.KEY_ENCODING),
                delimiter = options.string(XlsxContract.KEY_DELIMITER),
                bom = options.boolean(XlsxContract.KEY_BOM, true),
                password = options.string(XlsxContract.KEY_PASSWORD),
                parseNumbers = options.boolean(XlsxContract.KEY_PARSE_NUMBERS, true),
                parseBooleans = options.boolean(XlsxContract.KEY_PARSE_BOOLEANS, false),
                formatted = options.boolean(XlsxContract.KEY_FORMATTED, false),
            )

        }

    }

    /**
     * Converts [source] (a file the tool may change: an encrypted package is decrypted in place) as [request] says and
     * writes the result to [out], which stays open. Answers the result document `{format, sheets, sizeBytes, warnings}`.
     * zh-CN: 按 [request] 转换 [source] (工具可以改动的文件: 加密包会被原地解密), 把结果写到 [out], [out] 保持打开. 返回结果文档
     * `{format, sheets, sizeBytes, warnings}`.
     */
    fun run(source: File, request: Request, out: OutputStream, tempDir: File, op: Op? = null, progress: RowProgress? = null): LinkedHashMap<String, Any?> {
        op?.checkCancelled()
        val target = request.format
        val sniffed = FormatSniffer.sniff(source, request.sourceFormat, request.displayName)
        val textSource = !sniffed.encrypted && ToolSupport.isText(sniffed.format)
        if (textSource && ToolSupport.isText(target)) return recode(source, sniffed.format, request, out, op, progress)
        val book = BookOpener.open(
            source,
            BookOpener.Request(
                format = request.sourceFormat,
                displayName = request.displayName,
                password = request.password,
                encoding = if (textSource) request.sourceEncoding ?: request.encoding else null,
                delimiter = if (textSource) request.delimiter else null,
                parse = CsvParse(numbers = request.parseNumbers, booleans = request.parseBooleans),
            ),
            op,
        )
        if (book is PoiBook && !ToolSupport.isText(target)) return save(book, target, out, tempDir, op, progress)
        book.use {
            return if (ToolSupport.isText(target)) toText(book, request, out, op, progress) else toWorkbook(book, target, out, tempDir, op, progress)
        }
    }

    /** csv / tsv to csv / tsv. zh-CN: csv / tsv 转 csv / tsv. */
    private fun recode(source: File, sourceFormat: String, request: Request, out: OutputStream, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
        val target = request.format
        progress?.total(source.length())
        val counted = Saver.Counting(out, op)
        val result = FileInputStream(source).use { input ->
            CsvRecode.run(
                input,
                counted,
                CsvRecode.Request(
                    format = sourceFormat,
                    sourceEncoding = request.sourceEncoding,
                    encoding = request.encoding,
                    delimiter = request.delimiter ?: CsvText.defaultDelimiter(target).toString(),
                    bom = request.bom,
                ),
                op,
            ) { done -> progress?.rows(done) }
        }
        counted.flush()
        val warnings = ArrayList<String>()
        if (result.replaced > 0) warnings += "${result.replaced} characters cannot be written in ${result.encoding} and were replaced"
        if (result.openQuotes > 0) warnings += "${result.openQuotes} quoted fields were not closed before the end of their record or file"
        val format = if (result.delimiter == DelimiterSniffer.TAB) XlsxContract.FORMAT_TSV else XlsxContract.FORMAT_CSV
        val sheet = SheetCount(CsvBook.sheetName(request.displayName), result.records.toInt(), result.columns)
        return ToolSupport.result(format, listOf(sheet), counted.count, warnings)
    }

    /** A workbook in memory to a workbook, through [Saver]. zh-CN: 内存中的工作簿转工作簿, 经 [Saver]. */
    private fun save(book: PoiBook, target: String, out: OutputStream, tempDir: File, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
        val editor = try {
            BookEditor.of(book, op)
        } catch (e: Throwable) {
            ToolSupport.closeQuietly(book)
            throw e
        }
        try {
            val macros = (book.workbook as? XSSFWorkbook)?.isMacroEnabled == true
            if (target == XlsxContract.FORMAT_XLSM && !macros) throw xlsmOnly()
            val total = ToolSupport.rowsOf(book.sheets)
            progress?.total(total)
            val result = Saver.save(editor, target, ToolSupport.outputPassword(book, target), false, out, tempDir, op, progress)
            progress?.rows(total)
            return result
        } finally {
            ToolSupport.close(editor)
        }
    }

    /** A csv / tsv file or a streamed workbook to a workbook, by value. zh-CN: csv / tsv 文件或流式读取的工作簿按值转为工作簿. */
    private fun toWorkbook(book: Book, target: String, out: OutputStream, tempDir: File, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
        if (target == XlsxContract.FORMAT_XLSM) {
            throw if (book.format == XlsxContract.FORMAT_XLSM) {
                XlsxFailure.unsupported("the xlsm workbook is too large to load in full, so its macros cannot be copied; convert it to xlsx")
            } else {
                xlsmOnly()
            }
        }
        val warnings = ArrayList<String>()
        if (book !is CsvBook) {
            warnings += "the workbook is too large to load in full and was copied by value: formulas keep their results, " +
                "number formats stay, other styles, merges and sheet settings were not kept"
        }
        val sheets = book.sheets
        progress?.total(ToolSupport.rowsOf(sheets).takeIf { it > 0 } ?: -1L)
        val sink = ValueSink.workbook(target, ToolSupport.outputPassword(book, target), out, op, progress)
        val names = OutputNames.UniqueSheets()
        try {
            for (meta in sheets) {
                sink.sheet(names.take(meta.name))
                ValueSink.copyRows(book, meta, sink, null, op)
            }
        } catch (e: Throwable) {
            ToolSupport.closeQuietly(sink)
            throw e
        }
        val size = sink.finish(tempDir)
        warnings += sink.warnings
        return ToolSupport.result(target, sink.sheets, size, warnings)
    }

    /** A workbook to csv / tsv: one sheet, by value. zh-CN: 工作簿转 csv / tsv: 一个 sheet, 按值. */
    private fun toText(book: Book, request: Request, out: OutputStream, op: Op?, progress: RowProgress?): LinkedHashMap<String, Any?> {
        val target = request.format
        val meta = book.resolve(request.sheet)
        val warnings = ArrayList<String>()
        if (book.sheets.size > 1) {
            warnings += "only the sheet \"${meta.name}\" was written; a $target file holds one sheet (split by sheet writes one file per sheet)"
        }
        ToolSupport.textWarning(book, target)?.let(warnings::add)
        progress?.total(meta.used?.lastRow?.toLong()?.takeIf { it > 0 } ?: -1L)
        val sink = ValueSink.text(
            target,
            out,
            charset(request.encoding),
            request.delimiter?.let { CsvText.delimiter(it) } ?: CsvText.defaultDelimiter(target),
            request.bom,
            formatted = request.formatted,
            op = op,
            progress = progress,
        )
        try {
            sink.sheet(meta.name, meta.used?.lastColumn ?: 0)
            ValueSink.copyRows(book, meta, sink, null, op)
        } catch (e: Throwable) {
            ToolSupport.closeQuietly(sink)
            throw e
        }
        val size = sink.finish(File(""))
        if (sink.replaced > 0) warnings += "${sink.replaced} characters cannot be written in ${charset(request.encoding).name()} and were replaced"
        return ToolSupport.result(target, sink.sheets, size, warnings)
    }

    /** The charset of a csv / tsv output, UTF-8 by default. zh-CN: csv / tsv 输出的字符集, 默认 UTF-8. */
    internal fun charset(encoding: String?): Charset = if (encoding.isNullOrBlank()) Charsets.UTF_8 else EncodingDetector.forName(encoding)

    internal fun xlsmOnly(): XlsxFailure =
        XlsxFailure.unsupported("only a workbook opened from xlsm is saved as xlsm; a workbook without macros is saved as xlsx (roadmap D2, D33)")

}

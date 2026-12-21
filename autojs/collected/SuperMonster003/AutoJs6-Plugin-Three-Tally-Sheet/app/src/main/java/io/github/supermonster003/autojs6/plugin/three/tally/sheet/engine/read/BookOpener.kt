package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.BookEncryption
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.OoxmlCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.PasswordProbe
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsBooks
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File

/**
 * Opens a copied workbook file as a [Book] (roadmap P2.2): sniffs the format, estimates the cells of the whole
 * workbook from a streaming index (xlsx `dimension` / part size, xls `DIMENSIONS` / substream size, csv sample) and
 * picks the mode. `auto` loads the POI user model up to `MAX_CELLS_FULL_LOAD` cells and streams beyond; an explicit
 * `full` over the limit fails with `LIMIT_EXCEEDED` (an estimate is first replaced by a scan, so a file without a
 * dimension is not refused on a guess); `stream` never loads the user model. Encrypted workbooks need a password
 * (`PASSWORD_REQUIRED`, a wrong one `WRONG_PASSWORD`; roadmap P2.7): an encrypted xlsx / xlsm package is decrypted over
 * the copy first (D82), an encrypted xls is read through its `FilePass` record with the password; a password given for
 * a plain workbook is ignored. An ods workbook goes to [OdsBooks] (roadmap P7.1).
 * zh-CN: 把复制得到的工作簿文件打开为 [Book] (路线图 P2.2): 嗅探格式, 由流式索引估算整个工作簿的单元格数 (xlsx 的 `dimension` /
 * 部件大小, xls 的 `DIMENSIONS` / 子流大小, csv 样本) 并选择模式. `auto` 在 `MAX_CELLS_FULL_LOAD` 个单元格以内载入 POI 用户模型,
 * 超出则流式读取; 显式 `full` 超限报 `LIMIT_EXCEEDED` (估算值先以扫描结果替换, 不会因猜测拒绝没有维度的文件); `stream` 从不载入用户
 * 模型. 加密工作簿需要密码 (`PASSWORD_REQUIRED`, 密码错误报 `WRONG_PASSWORD`; 路线图 P2.7): 加密的 xlsx / xlsm 包先就地解密覆盖副本
 * (D82), 加密的 xls 带密码经其 `FilePass` 记录读取; 为普通工作簿给出的密码被忽略. ods 工作簿交给 [OdsBooks] (路线图 P7.1).
 */
object BookOpener {

    /** The `zipBombCheck` open option (not a contract key; roadmap P0.1). zh-CN: `zipBombCheck` 打开选项 (不是契约键; 路线图 P0.1). */
    const val KEY_ZIP_BOMB_CHECK = "zipBombCheck"

    class Request(
        val format: String? = null,
        val mode: String = XlsxContract.MODE_AUTO,
        val displayName: String? = null,
        val password: String? = null,
        val encoding: String? = null,
        val delimiter: String? = null,
        val parse: CsvParse = CsvParse(),
        val zipBombCheck: Boolean = true,
        val maxCells: Long = XlsxContract.MAX_CELLS_FULL_LOAD,
        /** [maxCells] was lowered to what the free Java heap holds (roadmap Q60). zh-CN: [maxCells] 已降为空闲 Java 堆能容纳的数量 (路线图 Q60). */
        val heapBound: Boolean = false,
    ) {

        companion object {

            fun of(options: XlsxOptions): Request = Request(
                format = options.format(),
                mode = options.mode(),
                displayName = options.string(XlsxContract.KEY_DISPLAY_NAME),
                password = options.string(XlsxContract.KEY_PASSWORD),
                encoding = options.string(XlsxContract.KEY_ENCODING),
                delimiter = options.string(XlsxContract.KEY_DELIMITER),
                parse = CsvParse(
                    numbers = options.boolean(XlsxContract.KEY_PARSE_NUMBERS, true),
                    booleans = options.boolean(XlsxContract.KEY_PARSE_BOOLEANS, false),
                ),
                zipBombCheck = options.boolean(KEY_ZIP_BOMB_CHECK, true),
            )

        }

    }

    fun open(file: File, request: Request, op: Op? = null): Book = openBounded(file, bounded(request), op)

    /** [request] with its cell limit lowered to the free Java heap (roadmap Q60). zh-CN: 单元格上限降到空闲 Java 堆的 [request] (路线图 Q60). */
    private fun bounded(request: Request): Request {
        if (request.mode == XlsxContract.MODE_STREAM) return request
        val limit = HeapBudget.bound(request.maxCells)
        if (limit >= request.maxCells) return request
        return Request(
            request.format, request.mode, request.displayName, request.password, request.encoding, request.delimiter,
            request.parse, request.zipBombCheck, limit, heapBound = true,
        )
    }

    private fun openBounded(file: File, request: Request, op: Op?): Book {
        var sniffed = FormatSniffer.sniff(file, request.format, request.displayName)
        if (sniffed.format == XlsxContract.FORMAT_ODS) return OdsBooks.open(file, request, sniffed.encrypted, op)
        var encryption: BookEncryption? = null
        if (sniffed.ooxmlEncrypted) {
            encryption = OoxmlCrypto.decryptInPlace(file, request.password, op)
            sniffed = FormatSniffer.sniff(file, request.format, request.displayName)
            if (sniffed.encrypted || (sniffed.format != XlsxContract.FORMAT_XLSX && sniffed.format != XlsxContract.FORMAT_XLSM)) {
                throw XlsxFailure.invalidFile("the encrypted package does not hold an xlsx or xlsm workbook")
            }
        }
        return when (sniffed.format) {
            XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV -> csv(file, sniffed.format, request, op)
            XlsxContract.FORMAT_XLS -> xls(file, request, op)
            else -> xlsx(file, sniffed.format, request, op).also { attach(it, encryption) }
        }
    }

    /** Records how [book] was decrypted (roadmap P2.7). zh-CN: 记下 [book] 的解密方式 (路线图 P2.7). */
    private fun attach(book: Book, encryption: BookEncryption?) {
        encryption ?: return
        when (book) {
            is PoiBook -> book.encryption = encryption
            is StreamXlsxBook -> book.encryption = encryption
            is StreamXlsBook -> book.encryption = encryption
        }
    }

    private fun csv(file: File, format: String, request: Request, op: Op?): Book {
        val (dialect, estimate) = CsvBook.probe(file, format, request.encoding, request.delimiter)
        val mode = decide(request, estimate)
        return CsvBook.open(file, format, mode, dialect, request.parse, request.displayName, estimate, op).also { book ->
            if (request.mode == XlsxContract.MODE_FULL) checkFull(book.measure(book.sheets[0], op).used?.cellCount ?: 0L, request)
        }
    }

    private fun xlsx(file: File, format: String, request: Request, op: Op?): Book {
        val index = StreamXlsxBook.open(file, format)
        try {
            if (request.mode == XlsxContract.MODE_STREAM) return index
            var cells = index.estimatedCells
            if (request.mode == XlsxContract.MODE_FULL) {
                if (cells > request.maxCells) cells = exactCells(index, op)
                checkFull(cells, request)
            } else if (cells > request.maxCells) {
                return index
            }
            index.close()
            return fullOrStream(request, { PoiBook.open(file, format, request.zipBombCheck) }, { StreamXlsxBook.open(file, format) })
        } catch (e: Throwable) {
            runCatching { index.close() }
            throw e
        }
    }

    private fun xls(file: File, request: Request, op: Op?): Book {
        val (index, password) = PasswordProbe.openXls(request.password) { StreamXlsBook.open(file, it) }
        val encryption = if (index.encrypted && password != null) BookEncryption(password, file.length()) else null
        try {
            if (request.mode == XlsxContract.MODE_STREAM) return index.also { attach(it, encryption) }
            var cells = index.estimatedCells
            if (request.mode == XlsxContract.MODE_FULL) {
                if (cells > request.maxCells) cells = exactCells(index, op)
                checkFull(cells, request)
            } else if (cells > request.maxCells) {
                return index.also { attach(it, encryption) }
            }
            index.close()
            return fullOrStream(request, { PoiBook.open(file, XlsxContract.FORMAT_XLS, request.zipBombCheck, password) }, { StreamXlsBook.open(file, password) })
                .also { attach(it, encryption) }
        } catch (e: Throwable) {
            runCatching { index.close() }
            throw e
        }
    }

    /** `auto` falls back to streaming when the user model does not fit. zh-CN: 用户模型放不下时 `auto` 回落为流式读取. */
    private inline fun fullOrStream(request: Request, full: () -> Book, stream: () -> Book): Book = try {
        full()
    } catch (e: XlsxFailure) {
        if (request.mode == XlsxContract.MODE_AUTO && e.code == XlsxErrorCodes.LIMIT_EXCEEDED) stream() else throw e
    }

    private fun exactCells(book: Book, op: Op?): Long = book.sheets.sumOf { book.measure(it, op).used?.cellCount ?: 0L }

    private fun decide(request: Request, estimate: Long): String = when (request.mode) {
        XlsxContract.MODE_FULL, XlsxContract.MODE_STREAM -> request.mode
        else -> if (estimate <= request.maxCells) XlsxContract.MODE_FULL else XlsxContract.MODE_STREAM
    }

    private fun checkFull(cells: Long, request: Request) {
        if (cells > request.maxCells) {
            val bound = if (request.heapBound) " with the free Java heap of this device" else ""
            throw XlsxFailure.limitExceeded("the workbook holds about $cells cells, more than the ${request.maxCells} a full load allows$bound; open it with mode 'stream'")
        }
    }

}

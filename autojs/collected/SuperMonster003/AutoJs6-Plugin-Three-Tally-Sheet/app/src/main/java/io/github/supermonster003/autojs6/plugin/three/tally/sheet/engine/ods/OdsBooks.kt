package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import com.github.miachm.sods.NotAnOdsException
import com.github.miachm.sods.OdsOptionParameters
import com.github.miachm.sods.OperationNotSupportedException
import com.github.miachm.sods.SodsException
import com.github.miachm.sods.SpreadSheet
import com.github.miachm.sods.WrongPasswordException
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.BookEncryption
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.PasswordProbe
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.HeapBudget
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.IOException
import java.util.logging.Level
import java.util.zip.ZipFile
import java.util.logging.Logger

/**
 * Opens an ods workbook (roadmap P7.1, P7.4): counts its cells with [OdsCellCounter] before SODS reads anything, then
 * either loads it in full as a [PoiBook] (read with SODS only through `SpreadSheet(File, options)`, D233, and converted
 * with [OdsImporter]; what the import dropped is listed in `info().warnings`) or reads it row by row as a
 * [StreamOdsBook] (D246).
 *
 * The full-load limit is the xlsx full-load limit (after the free heap bound of Q60) times [LOAD_FACTOR]: SODS holds the
 * whole document in its own model while the XSSF copy is built, so an ods file costs about twice the memory of an xlsx
 * file of the same cells (D245, D264). Mode `full` refuses a workbook over it with `LIMIT_EXCEEDED`, mode `stream` always
 * streams, and `auto` streams over the limit or when the full load runs out of heap (D275).
 *
 * An encrypted workbook is first decrypted by [OdsCrypto] to a plain package next to [open]'s file. A full load deletes
 * it once read, a streaming book reads it and deletes it on close; either book keeps the password, so a save writes it
 * encrypted again (roadmap P7.3).
 *
 * zh-CN: 打开 ods 工作簿 (路线图 P7.1, P7.4): SODS 读取之前先用 [OdsCellCounter] 数单元格, 然后或者整体载入为 [PoiBook] (只用
 * `SpreadSheet(File, options)` 经 SODS 读取, D233, 再经 [OdsImporter] 转换; 导入丢弃的内容列在 `info().warnings` 中), 或者作为
 * [StreamOdsBook] 逐行读取 (D246).
 *
 * 整载上限为 xlsx 整载上限 (经 Q60 的空闲堆约束之后) 乘以 [LOAD_FACTOR]: 构建 XSSF 副本时 SODS 仍在自身模型中持有整个文档, 同样单元格数的
 * ods 文件约占 xlsx 文件两倍的内存 (D245, D264). `full` 模式超过上限时报 `LIMIT_EXCEEDED`, `stream` 模式总是流式读取, `auto` 在超过上限或
 * 整载耗尽堆内存时改为流式读取 (D275).
 *
 * 加密的工作簿先由 [OdsCrypto] 解密为 [open] 所给文件旁的明文包. 整载读取后即删除它, 流式工作簿读取它并在关闭时删除; 两种工作簿都记下密码,
 * 保存时再次加密写出 (路线图 P7.3).
 */
object OdsBooks {

    /** The share of the xlsx full-load limit an ods workbook may use (D245). zh-CN: ods 工作簿可用的 xlsx 整载上限比例 (D245). */
    const val LOAD_FACTOR = 0.5

    fun open(file: File, request: BookOpener.Request, encrypted: Boolean, op: Op? = null): Book {
        if (!encrypted) return open(file, null, request, file.length(), op)
        val plain = File.createTempFile("ods-plain-", ".ods", file.absoluteFile.parentFile)
        var book: Book? = null
        try {
            OdsCrypto.decrypt(file, plain, request.password, op)
            book = open(plain, plain, request, file.length(), op)
            val encryption = BookEncryption(PasswordProbe.given(request.password)!!, file.length())
            when (book) {
                is PoiBook -> book.encryption = encryption
                is StreamOdsBook -> book.encryption = encryption
            }
            return book
        } finally {
            // A streaming book reads the plain package until it is closed. zh-CN: 流式工作簿在关闭之前一直读取明文包.
            if (book !is StreamOdsBook) plain.delete()
        }
    }

    /**
     * The plain package [file] opened in the mode of [request]; [sizeBytes] is the size of the opened file, [plain] the
     * decrypted copy a streaming book takes over (null for a plain file).
     * zh-CN: 按 [request] 的模式打开明文包 [file]; [sizeBytes] 为所打开文件的大小, [plain] 为流式工作簿接管的解密副本 (明文文件时为 null).
     */
    private fun open(file: File, plain: File?, request: BookOpener.Request, sizeBytes: Long, op: Op?): Book {
        val count = OdsCellCounter.count(file, op)
        op?.checkCancelled()
        val stream = when (request.mode) {
            XlsxContract.MODE_STREAM -> true
            XlsxContract.MODE_FULL -> false.also { checkLimit(count.cells, request) }
            else -> count.cells > limit(request)
        }
        if (stream) return StreamOdsBook.open(file, count, sizeBytes, plain)
        return try {
            load(file, count, sizeBytes, op)
        } catch (e: XlsxFailure) {
            if (request.mode != XlsxContract.MODE_FULL && e.code == XlsxErrorCodes.LIMIT_EXCEEDED) StreamOdsBook.open(file, count, sizeBytes, plain) else throw e
        }
    }

    /** Loads the plain package [file] in full; [sizeBytes] is the size of the opened file. zh-CN: 整体载入明文包 [file]; [sizeBytes] 为所打开文件的大小. */
    private fun load(file: File, count: OdsCellCount, sizeBytes: Long, op: Op?): PoiBook {
        val spread = read(file, null)
        op?.checkCancelled()
        val import = try {
            // The chart objects are read from the package itself (roadmap P7.6), SODS keeps no more than their frames.
            // zh-CN: 图表对象直接从包中读取 (路线图 P7.6), SODS 只保留它们的框.
            val zip = try {
                ZipFile(file)
            } catch (e: IOException) {
                throw XlsxFailure.invalidFile("the ods workbook cannot be read: ${e.message}", e)
            }
            zip.use { OdsImporter.import(spread, count, op, OdsObjects(it)) }
        } catch (e: OutOfMemoryError) {
            throw XlsxFailure.limitExceeded("the ods workbook does not fit in the free Java heap of this device")
        }
        return PoiBook.wrap(import.workbook, XlsxContract.FORMAT_ODS, sizeBytes).also { it.warnings = import.warnings }
    }

    /** The cell limit of an ods full load for [request]. zh-CN: [request] 下 ods 整载的单元格上限. */
    fun limit(request: BookOpener.Request): Long = (HeapBudget.bound(request.maxCells) * LOAD_FACTOR).toLong()

    private fun checkLimit(cells: Long, request: BookOpener.Request) {
        val limit = limit(request)
        if (cells <= limit) return
        val bound = if (request.heapBound || HeapBudget.bound(request.maxCells) < request.maxCells) " with the free Java heap of this device" else ""
        throw XlsxFailure.limitExceeded(
            "the ods workbook holds about $cells cells, more than the $limit an ods full load allows$bound; open it with mode 'stream'",
        )
    }

    /** Reads [file] with SODS, mapping its exceptions to contract errors (D233). zh-CN: 用 SODS 读取 [file], 并把其异常映射为契约错误 (D233). */
    internal fun read(file: File, password: String?): SpreadSheet {
        val options = OdsOptionParameters().apply {
            setLogger(SILENT)
            setLoadStyles(true)
            setLoadImages(true)
            // Charts are read by OdsChartReader; SODS would only hold them as opaque objects. zh-CN: 图表由 OdsChartReader 读取; SODS 只会把它们当作不透明对象持有.
            setLoadGraphs(false)
            setLoadMacros(false)
            PasswordProbe.given(password)?.let { setPassword(it) }
        }
        try {
            return SpreadSheet(file, options)
        } catch (e: WrongPasswordException) {
            throw if (PasswordProbe.given(password) == null) PasswordProbe.required() else PasswordProbe.wrong()
        } catch (e: OperationNotSupportedException) {
            throw XlsxFailure.unsupported("SODS cannot read this ods workbook: ${e.message}")
        } catch (e: NotAnOdsException) {
            throw XlsxFailure.invalidFile("not an ods workbook: ${e.message}", e)
        } catch (e: SodsException) {
            throw XlsxFailure.invalidFile("the ods workbook cannot be read: ${e.message}", e)
        } catch (e: IOException) {
            throw XlsxFailure.invalidFile("the ods workbook cannot be read: ${e.message}", e)
        } catch (e: OutOfMemoryError) {
            throw XlsxFailure.limitExceeded("the ods workbook does not fit in the free Java heap of this device")
        } catch (e: XlsxFailure) {
            throw e
        } catch (e: RuntimeException) {
            throw XlsxFailure.invalidFile("the ods workbook cannot be read: $e", e)
        }
    }

    /** SODS logs through `java.util.logging`; the plugin keeps it quiet. zh-CN: SODS 经 `java.util.logging` 记录日志, 插件让它保持安静. */
    private val SILENT: Logger = Logger.getAnonymousLogger().apply {
        level = Level.OFF
        useParentHandlers = false
    }

}

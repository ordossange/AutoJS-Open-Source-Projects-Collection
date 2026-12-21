package io.github.supermonster003.autojs6.plugin.three.tally.sheet.spike

import android.os.SystemClock
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.XlsCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.ReadRequest
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RowPages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.hssf.record.FilePassRecord
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

/**
 * The `pluginCrypto` spike item (roadmap P2.7): the plugin's own encryption code path in the build under test, so that a
 * release build shows whether R8 keeps what POI loads by name (the encryption builders) and whether the device offers the
 * ciphers (AES for xlsx agile, RC4 for xls CryptoAPI). For xlsx and xls each: `CryptoOps.encrypt`, the method written,
 * `BookOpener` without, with a wrong and with the right password in `full` and `stream` mode, `CryptoOps.decrypt` and
 * `CryptoWriter.write` (an encrypted save), comparing the rows with the plain workbook every time.
 * zh-CN: spike 条目 `pluginCrypto` (路线图 P2.7): 在受测构建中走插件自己的加密代码路径, 以便在 release 构建上看出 R8 是否保留了 POI 按名称
 * 加载的类 (加密构建器), 以及设备是否提供所需算法 (xlsx agile 用 AES, xls CryptoAPI 用 RC4). xlsx 与 xls 各一遍: `CryptoOps.encrypt`,
 * 写出的加密方式, `BookOpener` 不带密码, 带错误密码与带正确密码 (`full` 与 `stream` 模式), `CryptoOps.decrypt` 与 `CryptoWriter.write`
 * (加密保存), 每次都与明文工作簿的行比较.
 */
internal class PluginCryptoSpike(private val dir: File) {

    private var copies = 0

    fun run(): String = listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS).joinToString("; ") { roundTrip(it) }

    private fun roundTrip(format: String): String {
        val plain = File(dir, "plugin-plain.$format").apply { FileOutputStream(this).use { out -> sample(format).use { it.write(out) } } }
        val expected = open(plain, format, null).use(::content)
        check(expected.sumOf { it.second.size } == ROWS * 2) { "$format plain rows ${expected.map { it.second.size }}" }

        val encrypted = File(dir, "plugin-enc.$format")
        val encryptStart = SystemClock.elapsedRealtime()
        val outcome = FileOutputStream(encrypted).use { CryptoOps.encrypt(plain, plain.name, PASSWORD, it, dir) }
        val encryptMs = SystemClock.elapsedRealtime() - encryptStart
        check(outcome.format == format) { "$format encrypt answered ${outcome.format}" }
        val method = method(encrypted, format)
        check(method == if (format == XlsxContract.FORMAT_XLS) "cryptoAPI" else "agile/aes256/sha512") { "$format method $method" }

        check(failure { open(encrypted, format, null).close() } == XlsxErrorCodes.PASSWORD_REQUIRED) { "$format without a password" }
        check(failure { open(encrypted, format, "wrong").close() } == XlsxErrorCodes.WRONG_PASSWORD) { "$format with a wrong password" }
        for (mode in listOf(XlsxContract.MODE_FULL, XlsxContract.MODE_STREAM)) {
            val rows = open(encrypted, format, PASSWORD, mode).use(::content)
            check(rows == expected) { "$format $mode rows differ" }
        }

        val decrypted = File(dir, "plugin-dec.$format")
        val decryptStart = SystemClock.elapsedRealtime()
        FileOutputStream(decrypted).use { CryptoOps.decrypt(encrypted, encrypted.name, PASSWORD, it, dir) }
        val decryptMs = SystemClock.elapsedRealtime() - decryptStart
        check(method(decrypted, format) == null) { "$format decrypted file still encrypted" }
        check(open(decrypted, format, null).use(::content) == expected) { "$format decrypted rows differ" }

        val saved = File(dir, "plugin-save.$format")
        load(plain, format).use { workbook ->
            FileOutputStream(saved).use { out -> CryptoWriter.write(format, PASSWORD, out, dir) { workbook.write(it) } }
        }
        val savedMethod = method(saved, format)
        check(savedMethod == method) { "$format saved with $savedMethod" }
        check(open(saved, format, PASSWORD).use(::content) == expected) { "$format saved rows differ" }

        val leftovers = dir.list().orEmpty().filter { name -> INTERMEDIATE.any { name.startsWith(it) } }
        check(leftovers.isEmpty()) { "$format leftovers $leftovers" }
        val bytes = encrypted.length()
        listOf(plain, encrypted, decrypted, saved).forEach { it.delete() }
        return "$format $method encryptMs=$encryptMs decryptMs=$decryptMs bytes=$bytes"
    }

    /** Two sheets of [ROWS] rows with text, numbers and booleans. zh-CN: 两个各 [ROWS] 行的工作表, 含文本, 数字与布尔值. */
    private fun sample(format: String): Workbook {
        val workbook: Workbook = if (format == XlsxContract.FORMAT_XLS) HSSFWorkbook() else XSSFWorkbook()
        for (name in listOf("Alpha", "Beta")) {
            val sheet = workbook.createSheet(name)
            for (r in 0 until ROWS) {
                val row = sheet.createRow(r)
                row.createCell(0).setCellValue("$name-$r")
                row.createCell(1).setCellValue(r * 1.5)
                row.createCell(2).setCellValue(r % 2 == 0)
            }
        }
        return workbook
    }

    private fun load(file: File, format: String): Workbook =
        FileInputStream(file).use { if (format == XlsxContract.FORMAT_XLS) HSSFWorkbook(it) else XSSFWorkbook(it) }

    /** Opens a fresh copy of [file]: an encrypted package is decrypted over the copy. zh-CN: 打开 [file] 的新副本: 加密包会就地解密覆盖副本. */
    private fun open(file: File, format: String, password: String?, mode: String = XlsxContract.MODE_AUTO): Book {
        val copy = File(dir, "open-${++copies}.$format")
        file.copyTo(copy, overwrite = true)
        return try {
            BookOpener.open(copy, BookOpener.Request(mode = mode, displayName = copy.name, password = password))
        } catch (e: Throwable) {
            copy.delete()
            throw e
        }
    }

    private fun content(book: Book): List<Pair<String, List<Any?>>> = book.sheets.map { sheet ->
        val options = XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, XlsxContract.KEY_SHEET to sheet.name)))
        val page = RowPages().use { it.read(book, ReadRequest.of(options, book.limits)) }
        sheet.name to RowJson.decode(page.chunk.bytes)
    }

    private inline fun failure(block: () -> Unit): String? = try {
        block()
        null
    } catch (e: XlsxFailure) {
        e.code
    }

    private fun method(file: File, format: String): String? {
        if (format == XlsxContract.FORMAT_XLS) {
            return XlsCrypto.withPassword(PASSWORD) { FileInputStream(file).use { HSSFWorkbook(it) } }.use { workbook ->
                (workbook.internalWorkbook.findFirstRecordBySid(FilePassRecord.sid) as FilePassRecord?)?.encryptionInfo?.encryptionMode?.name
            }
        }
        val head = FileInputStream(file).use { input -> ByteArray(2).also { input.read(it) } }
        if (head[0] == 'P'.code.toByte() && head[1] == 'K'.code.toByte()) return null
        return POIFSFileSystem(file, true).use { fs ->
            val info = EncryptionInfo(fs)
            "${info.encryptionMode.name}/${info.header.cipherAlgorithm.name}/${info.header.hashAlgorithm.name}"
        }
    }

    private companion object {
        const val PASSWORD = "tally-p2-7"
        const val ROWS = 200
        val INTERMEDIATE = listOf("src-", "plain-", "enc-", "save-")
    }

}

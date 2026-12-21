package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.StreamXlsBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.StreamXlsxBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.IOException
import java.io.OutputStream

/**
 * The `run` operations `encrypt` and `decrypt` (roadmap P2.7, D15, D80) on a copied source file. xlsx / xlsm packages
 * are encrypted and decrypted as streams (agile AES-256 / SHA-512 when encrypting, see [OoxmlCrypto]) and never loaded
 * into the user model; xls workbooks are loaded into HSSF, which rewrites the whole record stream, so they are bound by
 * `MAX_CELLS_FULL_LOAD` (`LIMIT_EXCEEDED`). ods packages are encrypted and decrypted entry by entry through [OdsCrypto]
 * (ODF 1.2 AES-256-CBC when encrypting, roadmap P7.3). `encrypt` refuses a source that needs a password to open (`INVALID_ARGUMENT`,
 * decrypt it first) and csv / tsv (`UNSUPPORTED`); an xls protected only by the default key is encrypted anew. `decrypt`
 * copies a plain source unchanged with a warning and drops the default key of an xls. The result lists the sheets with
 * their rows and columns, like `csvRecode`.
 * zh-CN: 对复制得到的源文件执行 `run` 操作 `encrypt` 与 `decrypt` (路线图 P2.7, D15, D80). xlsx / xlsm 包以流方式加密与解密 (加密用
 * agile AES-256 / SHA-512, 见 [OoxmlCrypto]), 从不载入用户模型; xls 工作簿载入 HSSF, 由它重写整个记录流, 因此受
 * `MAX_CELLS_FULL_LOAD` 限制 (`LIMIT_EXCEEDED`). ods 包经 [OdsCrypto] 逐条目加密与解密 (加密用 ODF 1.2 AES-256-CBC, 路线图 P7.3).
 * `encrypt` 拒绝需要密码才能打开的源文件 (`INVALID_ARGUMENT`, 先解密) 与 csv / tsv
 * (`UNSUPPORTED`); 只受默认密钥保护的 xls 重新加密. `decrypt` 把未加密的源文件原样复制并附警告, 并去掉 xls 的默认密钥. 结果与
 * `csvRecode` 一样列出各工作表及其行数与列数.
 */
object CryptoOps {

    /** What an operation wrote. zh-CN: 操作写出的内容. */
    class Outcome(val format: String, val sheets: List<SheetMeta>, val warnings: List<String>) {

        /** The result document (`SheetResult` without `path`, which the host adds). zh-CN: 结果文档 (不含由宿主加入的 `path` 的 `SheetResult`). */
        fun document(sizeBytes: Long): LinkedHashMap<String, Any?> = linkedMapOf(
            "format" to format,
            "sheets" to sheets.map { linkedMapOf("name" to it.name, "rows" to (it.used?.lastRow ?: 0), "cols" to (it.used?.lastColumn ?: 0)) },
            "sizeBytes" to sizeBytes,
            "warnings" to warnings,
        )

    }

    fun encrypt(source: File, displayName: String?, password: String?, out: OutputStream, tempDir: File, op: Op? = null): Outcome {
        val key = PasswordProbe.given(password) ?: throw XlsxFailure.invalid("encrypt needs a non-empty password")
        val sniffed = FormatSniffer.sniff(source, null, displayName)
        if (sniffed.encrypted) throw alreadyEncrypted()
        return when (sniffed.format) {
            XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV -> throw textFormat()
            XlsxContract.FORMAT_XLS -> {
                val state = try {
                    xlsState(source, null, op)
                } catch (e: XlsxFailure) {
                    throw if (e.code == XlsxErrorCodes.PASSWORD_REQUIRED) alreadyEncrypted() else e
                }
                withHssf(source, null) { XlsCrypto.write(it, out, key, fresh = true) }
                Outcome(XlsxContract.FORMAT_XLS, state.sheets, emptyList())
            }
            XlsxContract.FORMAT_ODS -> {
                val sheets = OdsCrypto.sheets(source, op)
                OdsCrypto.encrypt(source, out, key, tempDir, op)
                Outcome(XlsxContract.FORMAT_ODS, sheets, emptyList())
            }
            else -> {
                val sheets = ooxmlSheets(source, sniffed.format, op)
                OoxmlCrypto.encrypt(source, out, key, tempDir, op)
                Outcome(sniffed.format, sheets, emptyList())
            }
        }
    }

    fun decrypt(source: File, displayName: String?, password: String?, out: OutputStream, tempDir: File, op: Op? = null): Outcome {
        val sniffed = FormatSniffer.sniff(source, null, displayName)
        if (sniffed.format == XlsxContract.FORMAT_ODS) return decryptOds(source, sniffed.encrypted, password, out, tempDir, op)
        if (sniffed.encrypted) {
            val plain = File.createTempFile("plain-", ".bin", tempDir)
            try {
                OoxmlCrypto.decrypt(source, plain, password, op)
                val inner = FormatSniffer.sniff(plain, null, displayName)
                if (inner.encrypted || (inner.format != XlsxContract.FORMAT_XLSX && inner.format != XlsxContract.FORMAT_XLSM)) {
                    throw XlsxFailure.invalidFile("the encrypted package does not hold an xlsx or xlsm workbook")
                }
                val sheets = ooxmlSheets(plain, inner.format, op)
                plain.inputStream().use { OoxmlCrypto.copy(it, out, op) }
                return Outcome(inner.format, sheets, emptyList())
            } finally {
                plain.delete()
            }
        }
        return when (sniffed.format) {
            XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV -> throw textFormat()
            XlsxContract.FORMAT_XLS -> {
                val state = xlsState(source, password, op)
                if (state.encrypted) {
                    withHssf(source, state.password) { XlsCrypto.write(it, out, null) }
                    Outcome(XlsxContract.FORMAT_XLS, state.sheets, emptyList())
                } else {
                    source.inputStream().use { OoxmlCrypto.copy(it, out, op) }
                    Outcome(XlsxContract.FORMAT_XLS, state.sheets, listOf(NOT_ENCRYPTED))
                }
            }
            else -> {
                val sheets = ooxmlSheets(source, sniffed.format, op)
                source.inputStream().use { OoxmlCrypto.copy(it, out, op) }
                Outcome(sniffed.format, sheets, listOf(NOT_ENCRYPTED))
            }
        }
    }

    private fun decryptOds(source: File, encrypted: Boolean, password: String?, out: OutputStream, tempDir: File, op: Op?): Outcome {
        if (!encrypted) {
            val sheets = OdsCrypto.sheets(source, op)
            source.inputStream().use { OoxmlCrypto.copy(it, out, op) }
            return Outcome(XlsxContract.FORMAT_ODS, sheets, listOf(NOT_ENCRYPTED))
        }
        val plain = File.createTempFile("plain-", ".ods", tempDir)
        try {
            OdsCrypto.decrypt(source, plain, password, op)
            val sheets = OdsCrypto.sheets(plain, op)
            plain.inputStream().use { OoxmlCrypto.copy(it, out, op) }
            return Outcome(XlsxContract.FORMAT_ODS, sheets, emptyList())
        } finally {
            plain.delete()
        }
    }

    /** An xls as its streaming index found it. zh-CN: 流式索引所见的 xls. */
    private class XlsState(val sheets: List<SheetMeta>, val encrypted: Boolean, val password: String?)

    /**
     * Reads the sheets of the xls [file] and checks that HSSF may load it. A [password] the default key makes
     * unnecessary is dropped (D82).
     * zh-CN: 读取 xls 文件 [file] 的工作表并检查 HSSF 能否载入它. 默认密钥即可打开时丢弃 [password] (D82).
     */
    private fun xlsState(file: File, password: String?, op: Op?): XlsState {
        val (index, key) = PasswordProbe.openXls(password) { StreamXlsBook.open(file, it) }
        index.use {
            val sheets = it.sheets.map { sheet -> it.measure(sheet, op) }
            val cells = sheets.sumOf { sheet -> sheet.used?.cellCount ?: 0L }
            if (cells > XlsxContract.MAX_CELLS_FULL_LOAD) {
                throw XlsxFailure.limitExceeded(
                    "the xls workbook holds $cells cells; xls encryption rewrites the loaded workbook, which allows ${XlsxContract.MAX_CELLS_FULL_LOAD}",
                )
            }
            return XlsState(sheets, it.encrypted, key)
        }
    }

    private fun ooxmlSheets(file: File, format: String, op: Op?): List<SheetMeta> =
        StreamXlsxBook.open(file, format).use { book -> book.sheets.map { book.measure(it, op) } }

    private inline fun <T> withHssf(file: File, password: String?, block: (HSSFWorkbook) -> T): T {
        val fs = try {
            POIFSFileSystem(file, true)
        } catch (e: IOException) {
            throw XlsxFailure.invalidFile("cannot read the xls workbook: ${e.message}", e)
        }
        return fs.use {
            val workbook = try {
                XlsCrypto.withPassword(password) { HSSFWorkbook(fs.root, true) }
            } catch (e: org.apache.poi.EncryptedDocumentException) {
                throw PasswordProbe.xls(e, password)
            }
            workbook.use(block)
        }
    }

    private fun alreadyEncrypted() = XlsxFailure.invalid("the workbook is already encrypted; decrypt it first")

    private fun textFormat() = XlsxFailure.unsupported("csv and tsv files cannot be encrypted")

    private const val NOT_ENCRYPTED = "the workbook is not encrypted; it was copied unchanged"

}

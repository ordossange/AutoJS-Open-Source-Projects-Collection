package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream

/**
 * Encryption on save (roadmap P2.7, D81) for the saver of P2.3: [savePassword] decides the password a save writes
 * with, [write] wraps the plain writer of the saver. A workbook opened with a password stays encrypted with it unless
 * the request removes it (`password` carried with a null value, Q16 (a), or an empty one) or replaces it; a plain
 * workbook is encrypted when the request carries a password. xlsx / xlsm are written plain to a temporary file and
 * encrypted from it with agile AES-256 / SHA-512 (a source in standard encryption is upgraded); xls is written by HSSF
 * with the password set, which keeps the `FilePass` method of an encrypted source and adds a CryptoAPI one to a plain
 * workbook; csv / tsv cannot be encrypted (`UNSUPPORTED` for a requested password, plain text for an inherited one,
 * see [saveWarning]).
 * zh-CN: 保存时的加密 (路线图 P2.7, D81), 供 P2.3 的保存器使用: [savePassword] 决定保存所用的密码, [write] 包裹保存器的明文写出.
 * 以密码打开的工作簿沿用该密码保持加密, 除非请求去除 (`password` 以 null 值携带, Q16 (a), 或为空串) 或更换; 普通工作簿在请求带密码
 * 时加密. xlsx / xlsm 先以明文写到临时文件, 再以 agile AES-256 / SHA-512 加密 (standard 加密的源文件随之升级); xls 由 HSSF 在设置
 * 密码后写出, 加密源文件沿用其 `FilePass` 方式, 普通工作簿加入 CryptoAPI 方式; csv / tsv 不能加密 (请求的密码报 `UNSUPPORTED`,
 * 沿用的密码则写成明文, 见 [saveWarning]).
 */
object CryptoWriter {

    /**
     * The password a save of [book] to [targetFormat] writes with, null for a plain file.
     * zh-CN: 把 [book] 保存为 [targetFormat] 时所用的密码, 写出明文时为 null.
     */
    fun savePassword(options: XlsxOptions, book: Book, targetFormat: String): String? {
        val requested = options.explicitNull(XlsxContract.KEY_PASSWORD) || options.has(XlsxContract.KEY_PASSWORD)
        val password = if (requested) PasswordProbe.given(options.string(XlsxContract.KEY_PASSWORD)) else book.encryption?.password
        if (password != null && isText(targetFormat)) {
            if (requested) throw XlsxFailure.unsupported("csv and tsv files cannot be encrypted")
            return null
        }
        return password
    }

    /**
     * The warning of a save that writes an encrypted workbook as csv / tsv text, null otherwise.
     * zh-CN: 把加密工作簿保存为 csv / tsv 文本时的警告, 其他情况为 null.
     */
    fun saveWarning(book: Book, targetFormat: String): String? =
        if (book.encryption != null && isText(targetFormat)) "the workbook was opened with a password; $targetFormat is written as plain text" else null

    /**
     * Writes the workbook through [writePlain] to [out] in [format], encrypted with [password] when it is not null.
     * For xls [writePlain] must be the `HSSFWorkbook.write` of the workbook, which reads the password while it runs.
     * zh-CN: 经 [writePlain] 把工作簿以 [format] 写到 [out], [password] 不为 null 时加密. 对 xls, [writePlain] 必须是该工作簿的
     * `HSSFWorkbook.write`, 它在执行期间读取密码.
     */
    fun write(format: String, password: String?, out: OutputStream, tempDir: File, op: Op? = null, writePlain: (OutputStream) -> Unit) {
        val key = PasswordProbe.given(password)
        when {
            format == XlsxContract.FORMAT_XLS -> XlsCrypto.guard { XlsCrypto.withPassword(key) { writePlain(out) } }
            key == null -> writePlain(out)
            isText(format) -> throw XlsxFailure.unsupported("csv and tsv files cannot be encrypted")
            else -> {
                val plain = File.createTempFile("save-", ".bin", tempDir)
                try {
                    FileOutputStream(plain).use(writePlain)
                    OoxmlCrypto.encrypt(plain, out, key, tempDir, op)
                } finally {
                    plain.delete()
                }
            }
        }
    }

    private fun isText(format: String) = format == XlsxContract.FORMAT_CSV || format == XlsxContract.FORMAT_TSV

}

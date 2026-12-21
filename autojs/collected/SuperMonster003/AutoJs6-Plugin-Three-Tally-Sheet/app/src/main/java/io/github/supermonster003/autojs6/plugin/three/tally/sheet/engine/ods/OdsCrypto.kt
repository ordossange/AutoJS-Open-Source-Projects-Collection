package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import com.github.miachm.sods.GenerateOdsException
import com.github.miachm.sods.NotAnOdsException
import com.github.miachm.sods.OperationNotSupportedException
import com.github.miachm.sods.SodsBridge
import com.github.miachm.sods.SodsException
import com.github.miachm.sods.WrongPasswordException
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.OoxmlCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.PasswordProbe
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import java.io.File
import java.io.IOException
import java.io.OutputStream

/**
 * Document encryption of ods packages (roadmap P7.3, D247, D279), through [SodsBridge] on whole package files: an
 * encrypted package is decrypted to a plain package file before anything reads it (the cell count of P7.1 reads the
 * plain `content.xml`), and a plain package written by [OdsExporter] is encrypted from its file, which keeps pictures and
 * every other entry. Reading takes the three methods LibreOffice writes (AES-256-CBC with PBKDF2 for ODF 1.2 / 1.3,
 * Blowfish CFB with PBKDF2 for ODF 1.1, and the whole package in AES-256-GCM with Argon2id for its 1.4 extended
 * default); writing uses AES-256-CBC with PBKDF2 (100,000 rounds), which LibreOffice opens (Excel opens no
 * password-protected ods, whoever wrote it). A missing or
 * wrong password answers `PASSWORD_REQUIRED` / `WRONG_PASSWORD`, a method or a cipher the device does not have answers
 * `UNSUPPORTED` naming it.
 *
 * zh-CN: ods 包的文档加密 (路线图 P7.3, D247, D279), 经 [SodsBridge] 处理整个包文件: 加密包在任何读取之前先解密为明文包文件 (P7.1 的
 * 单元格计数读取明文 `content.xml`), [OdsExporter] 写出的明文包再从文件加密, 图片与其他条目都得以保留. 读取支持 LibreOffice 写出的三种方式
 * (ODF 1.2 / 1.3 的 AES-256-CBC 加 PBKDF2, ODF 1.1 的 Blowfish CFB 加 PBKDF2, 以及其 1.4 扩展默认的 AES-256-GCM 加 Argon2id 整包加密);
 * 写出使用 AES-256-CBC 加 PBKDF2 (100,000 轮), LibreOffice 能打开 (Excel 不论谁写的带密码 ods 都打不开). 缺少或错误的密码报 `PASSWORD_REQUIRED` /
 * `WRONG_PASSWORD`, 设备不具备的方式或加密算法报 `UNSUPPORTED` 并写明其名称.
 */
object OdsCrypto {

    /**
     * Decrypts the encrypted package [source] into the plain package [target].
     * zh-CN: 把加密包 [source] 解密为明文包 [target].
     */
    fun decrypt(source: File, target: File, password: String?, op: Op? = null) {
        val key = PasswordProbe.given(password)
        try {
            SodsBridge.decryptPackage(source, key, target)
        } catch (e: WrongPasswordException) {
            throw if (key == null) PasswordProbe.required() else PasswordProbe.wrong()
        } catch (e: OperationNotSupportedException) {
            throw XlsxFailure.unsupported("the ods workbook is encrypted in a way this device cannot decrypt: ${e.message}")
        } catch (e: NotAnOdsException) {
            throw XlsxFailure.invalidFile("not an ods workbook: ${e.message}", e)
        } catch (e: SodsException) {
            throw XlsxFailure.invalidFile("the encrypted ods workbook cannot be read: ${e.message}", e)
        } catch (e: IOException) {
            throw XlsxFailure.invalidFile("the encrypted ods workbook cannot be read: ${e.message}", e)
        } catch (e: OutOfMemoryError) {
            throw XlsxFailure.limitExceeded("the encrypted ods workbook does not fit in the free Java heap of this device")
        }
        op?.checkCancelled()
    }

    /**
     * Writes the plain package [plain] to [out], which stays open, encrypted with [password]; [tempDir] holds the
     * encrypted package meanwhile.
     * zh-CN: 把明文包 [plain] 以 [password] 加密后写到 [out] ([out] 保持打开); 期间加密包放在 [tempDir].
     */
    fun encrypt(plain: File, out: OutputStream, password: String, tempDir: File, op: Op? = null) {
        val sealed = File.createTempFile("ods-sealed-", ".ods", tempDir)
        try {
            try {
                SodsBridge.encryptPackage(plain, password, sealed)
            } catch (e: OperationNotSupportedException) {
                throw XlsxFailure.unsupported("this device cannot encrypt an ods workbook: ${e.message}")
            } catch (e: GenerateOdsException) {
                throw XlsxFailure.unsupported("this device cannot encrypt an ods workbook with AES-256-CBC and PBKDF2: ${e.message}")
            } catch (e: OutOfMemoryError) {
                throw XlsxFailure.limitExceeded("the ods workbook does not fit in the free Java heap of this device for encryption; save it as xlsx")
            }
            op?.checkCancelled()
            sealed.inputStream().use { OoxmlCrypto.copy(it, out, op) }
        } finally {
            sealed.delete()
        }
    }

    /**
     * The sheets of the plain package [file] with their used extents (from the cell count of P7.1), for the results
     * of `encrypt` and `decrypt`.
     * zh-CN: 明文包 [file] 的各工作表及其已用范围 (取自 P7.1 的单元格计数), 供 `encrypt` 与 `decrypt` 的结果使用.
     */
    fun sheets(file: File, op: Op? = null): List<SheetMeta> = OdsCellCounter.count(file, op).sheets.mapIndexed { index, sheet ->
        val used = if (sheet.usedRows > 0 && sheet.usedColumns > 0) CellRange(1, 1, sheet.usedRows, sheet.usedColumns) else null
        SheetMeta(sheet.name, index + 1, false, used)
    }

}

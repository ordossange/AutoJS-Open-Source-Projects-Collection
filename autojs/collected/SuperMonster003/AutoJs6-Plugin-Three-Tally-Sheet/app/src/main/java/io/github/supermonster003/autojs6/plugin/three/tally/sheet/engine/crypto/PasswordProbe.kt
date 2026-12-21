package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.EncryptedDocumentException
import org.apache.poi.poifs.crypt.Decryptor
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.IOException
import java.security.GeneralSecurityException

/**
 * Tells the password failures apart (roadmap P2.7): an encrypted workbook opened without a password fails with
 * `PASSWORD_REQUIRED`, one opened with a password that does not match with `WRONG_PASSWORD`. An empty password counts
 * as none, as the host refuses blank passwords. OOXML containers are checked through their `EncryptionInfo` stream
 * (agile and standard encryption), xls workbooks through the exception HSSF throws while it reads the `FilePass` record.
 * zh-CN: 区分密码失败 (路线图 P2.7): 不带密码打开加密工作簿报 `PASSWORD_REQUIRED`, 密码不匹配报 `WRONG_PASSWORD`. 空密码视为没有密码,
 * 因为宿主拒绝空白密码. OOXML 容器经其 `EncryptionInfo` 流检查 (agile 与 standard 加密), xls 工作簿经 HSSF 读取 `FilePass` 记录时
 * 抛出的异常判断.
 */
object PasswordProbe {

    fun given(password: String?): String? = password?.takeIf { it.isNotEmpty() }

    fun required(): XlsxFailure = XlsxFailure(XlsxErrorCodes.PASSWORD_REQUIRED, "the workbook is encrypted; pass the password option")

    fun wrong(): XlsxFailure = XlsxFailure(XlsxErrorCodes.WRONG_PASSWORD, "the password does not open the workbook")

    /**
     * The decryptor of the encrypted OOXML container [fs], its password verified. An encryption POI cannot read (for
     * example rights management without a password key) fails with `UNSUPPORTED`, a damaged `EncryptionInfo` with
     * `INVALID_FILE`.
     * zh-CN: 加密 OOXML 容器 [fs] 的解密器, 密码已校验. POI 无法读取的加密方式 (例如没有密码密钥的权限管理) 报 `UNSUPPORTED`, 损坏的
     * `EncryptionInfo` 报 `INVALID_FILE`.
     */
    fun ooxml(fs: POIFSFileSystem, password: String?): Decryptor {
        val info = try {
            EncryptionInfo(fs)
        } catch (e: EncryptedDocumentException) {
            throw XlsxFailure.unsupported("the encryption of the workbook is not supported: ${e.message}")
        } catch (e: IOException) {
            throw XlsxFailure.invalidFile("the encryption info of the workbook is damaged: ${e.message}", e)
        } catch (e: RuntimeException) {
            throw XlsxFailure.invalidFile("the encryption info of the workbook is damaged: ${e.javaClass.simpleName}: ${e.message}", e)
        }
        val key = given(password) ?: throw required()
        val decryptor = info.decryptor
        val verified = try {
            decryptor.verifyPassword(key)
        } catch (e: GeneralSecurityException) {
            throw XlsxFailure.unsupported("the encryption of the workbook is not available on this device: ${e.message}")
        }
        if (!verified) throw wrong()
        return decryptor
    }

    /**
     * The failure an [EncryptedDocumentException] of HSSF stands for: HSSF falls back to the default key without a user
     * password, and that failing means a password is required.
     * zh-CN: HSSF 的 [EncryptedDocumentException] 对应的失败: 没有用户密码时 HSSF 改用默认密钥, 默认密钥不能解开即需要密码.
     */
    fun xls(e: EncryptedDocumentException, password: String?): XlsxFailure = if (given(password) == null) required() else wrong()

    /**
     * Opens an xls through [open], with [password] first. The default key opens an xls without a user password; such a
     * file counts as plain and a password given for it is ignored (D82), so a `WRONG_PASSWORD` is retried without the
     * password and stays when the workbook needs a password after all. Answers what [open] made and the password it took.
     * zh-CN: 经 [open] 打开 xls, 先用 [password]. 默认密钥无需用户密码即可打开 xls, 这样的文件视为普通文件, 为其给出的密码被忽略
     * (D82), 所以 `WRONG_PASSWORD` 时不带密码重试, 若工作簿确实需要密码则仍报 `WRONG_PASSWORD`. 返回 [open] 的结果与实际所用的密码.
     */
    inline fun <T> openXls(password: String?, open: (String?) -> T): Pair<T, String?> {
        val key = given(password)
        return try {
            open(key) to key
        } catch (e: XlsxFailure) {
            if (key == null || e.code != XlsxErrorCodes.WRONG_PASSWORD) throw e
            val plain = try {
                open(null)
            } catch (again: XlsxFailure) {
                throw if (again.code == XlsxErrorCodes.PASSWORD_REQUIRED) e else again
            }
            plain to null
        }
    }

}

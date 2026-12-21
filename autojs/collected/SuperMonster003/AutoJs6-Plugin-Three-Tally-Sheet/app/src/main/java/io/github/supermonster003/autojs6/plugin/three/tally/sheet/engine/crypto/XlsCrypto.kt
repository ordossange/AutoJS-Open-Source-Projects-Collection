package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.EncryptedDocumentException
import org.apache.poi.hssf.record.FilePassRecord
import org.apache.poi.hssf.record.crypto.Biff8EncryptionKey
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import java.io.OutputStream

/**
 * BIFF8 encryption of xls workbooks (roadmap P2.7, D15). HSSF reads the user password from a thread local
 * ([Biff8EncryptionKey]) when it opens the record stream and when it writes a workbook, so every use sets it for the
 * call and restores the previous value, also on the worker threads of the pool. Reading needs the key only while the
 * record stream is created (the decryptor keeps it); writing with a password keeps the `FilePass` record of an
 * encrypted source (CryptoAPI, binary RC4 or XOR) and adds a CryptoAPI one to a plain source, writing without a
 * password drops it (D81).
 * zh-CN: xls 工作簿的 BIFF8 加密 (路线图 P2.7, D15). HSSF 在打开记录流与写出工作簿时从线程局部量 ([Biff8EncryptionKey]) 读取用户密码,
 * 所以每次使用都在调用期间设置并恢复原值, 在工作池的线程上也如此. 读取只在创建记录流时需要密钥 (解密器会保留它); 带密码写出时保留
 * 加密源文件的 `FilePass` 记录 (CryptoAPI, 二进制 RC4 或 XOR), 普通源文件则加入 CryptoAPI 记录; 不带密码写出时去掉该记录 (D81).
 */
object XlsCrypto {

    /** Runs [block] with [password] as this thread's BIFF8 user password. zh-CN: 以 [password] 作为本线程的 BIFF8 用户密码执行 [block]. */
    inline fun <T> withPassword(password: String?, block: () -> T): T {
        val previous = Biff8EncryptionKey.getCurrentUserPassword()
        Biff8EncryptionKey.setCurrentUserPassword(PasswordProbe.given(password))
        try {
            return block()
        } finally {
            Biff8EncryptionKey.setCurrentUserPassword(previous)
        }
    }

    /**
     * Writes [workbook] to [out], encrypted with [password] or plain when it is null. [fresh] drops the `FilePass`
     * record the workbook was read with first, so the encryption is a new CryptoAPI one (`encrypt`, D15) instead of the
     * method of the source.
     * zh-CN: 把 [workbook] 写到 [out], 以 [password] 加密, 为 null 时写出明文. [fresh] 先去掉读取时带来的 `FilePass` 记录, 使加密成为
     * 新的 CryptoAPI 加密 (`encrypt`, D15), 而不沿用源文件的方式.
     */
    fun write(workbook: HSSFWorkbook, out: OutputStream, password: String?, fresh: Boolean = false) {
        if (fresh) dropFilePass(workbook)
        guard { withPassword(password) { workbook.write(out) } }
    }

    /**
     * Runs a write of HSSF, mapping a failure to set up the encryption to `UNSUPPORTED`.
     * zh-CN: 执行 HSSF 写出, 把加密设置失败映射为 `UNSUPPORTED`.
     */
    inline fun <T> guard(block: () -> T): T = try {
        block()
    } catch (e: EncryptedDocumentException) {
        throw XlsxFailure.unsupported("the xls encryption cannot be written on this device: ${e.message}")
    }

    private fun dropFilePass(workbook: HSSFWorkbook) {
        val internal = workbook.internalWorkbook
        val record = internal.findFirstRecordBySid(FilePassRecord.sid) ?: return
        internal.workbookRecordList.remove(record)
    }

}

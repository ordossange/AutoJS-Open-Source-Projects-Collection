package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.poifs.crypt.ChainingMode
import org.apache.poi.poifs.crypt.CipherAlgorithm
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.crypt.EncryptionMode
import org.apache.poi.poifs.crypt.HashAlgorithm
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.security.GeneralSecurityException

/**
 * Encryption of xlsx / xlsm packages (roadmap P2.7, D15): the encrypted package is an OLE2 container with the streams
 * `EncryptionInfo` and `EncryptedPackage`. Reading accepts what POI decrypts (agile and standard encryption), writing
 * always uses agile encryption with AES-256 and SHA-512. Both directions stream through files: decryption writes the
 * plain package to a file, encryption builds the container in a file-backed POIFS, so neither holds the workbook in
 * memory.
 * zh-CN: xlsx / xlsm 包的加密 (路线图 P2.7, D15): 加密包是带有 `EncryptionInfo` 与 `EncryptedPackage` 流的 OLE2 容器. 读取接受 POI
 * 能解密的方式 (agile 与 standard 加密), 写出一律用 AES-256 与 SHA-512 的 agile 加密. 两个方向都经文件流式处理: 解密把明文包写到文件,
 * 加密在以文件为后备的 POIFS 中构建容器, 都不在内存中持有整个工作簿.
 */
object OoxmlCrypto {

    /**
     * Decrypts the encrypted package [source] into [target] (`PASSWORD_REQUIRED`, `WRONG_PASSWORD` from
     * [PasswordProbe]).
     * zh-CN: 把加密包 [source] 解密到 [target] (`PASSWORD_REQUIRED`, `WRONG_PASSWORD` 来自 [PasswordProbe]).
     */
    fun decrypt(source: File, target: File, password: String?, op: Op? = null) {
        val fs = try {
            POIFSFileSystem(source, true)
        } catch (e: IOException) {
            throw XlsxFailure.invalidFile("cannot read the encrypted workbook: ${e.message}", e)
        }
        fs.use {
            val decryptor = PasswordProbe.ooxml(fs, password)
            val input = try {
                decryptor.getDataStream(fs)
            } catch (e: GeneralSecurityException) {
                throw XlsxFailure.unsupported("the encryption of the workbook is not available on this device: ${e.message}")
            }
            try {
                input.use { stream -> FileOutputStream(target).use { copy(stream, it, op) } }
            } catch (e: XlsxFailure) {
                throw e
            } catch (e: IOException) {
                throw XlsxFailure.invalidFile("cannot decrypt the workbook: ${e.message}", e)
            } catch (e: RuntimeException) {
                throw XlsxFailure.invalidFile("cannot decrypt the workbook: ${e.javaClass.simpleName}: ${e.message}", e)
            }
        }
    }

    /**
     * Decrypts the encrypted package [file] in place: the plain package replaces it, so whoever deletes [file] deletes
     * the plain text. Answers the encryption the workbook was opened through (D82).
     * zh-CN: 就地解密加密包 [file]: 明文包替换它, 删除 [file] 的一方即删除明文. 返回工作簿打开时所经的加密情况 (D82).
     */
    fun decryptInPlace(file: File, password: String?, op: Op? = null): BookEncryption {
        val sourceBytes = file.length()
        val plain = File.createTempFile("plain-", ".bin", file.parentFile)
        try {
            decrypt(file, plain, password, op)
            replace(plain, file)
        } finally {
            plain.delete()
        }
        return BookEncryption(PasswordProbe.given(password)!!, sourceBytes)
    }

    /**
     * Encrypts the plain package [plain] into [target] with agile AES-256 / SHA-512.
     * zh-CN: 以 agile AES-256 / SHA-512 把明文包 [plain] 加密到 [target].
     */
    fun encrypt(plain: File, target: File, password: String, op: Op? = null) {
        val key = PasswordProbe.given(password) ?: throw XlsxFailure.invalid("the password must not be empty")
        try {
            val info = EncryptionInfo(EncryptionMode.agile, CipherAlgorithm.aes256, HashAlgorithm.sha512, 256, 16, ChainingMode.cbc)
            val encryptor = info.encryptor
            encryptor.confirmPassword(key)
            POIFSFileSystem.create(target).use { fs ->
                encryptor.getDataStream(fs).use { out -> plain.inputStream().use { copy(it, out, op) } }
                fs.writeFilesystem()
            }
        } catch (e: XlsxFailure) {
            throw e
        } catch (e: GeneralSecurityException) {
            throw XlsxFailure.unsupported("agile encryption is not available on this device: ${e.message}")
        }
    }

    /**
     * Encrypts the plain package [plain] into [out], building the container in a temporary file of [tempDir].
     * zh-CN: 把明文包 [plain] 加密写到 [out], 容器在 [tempDir] 的临时文件中构建.
     */
    fun encrypt(plain: File, out: OutputStream, password: String, tempDir: File, op: Op? = null) {
        val container = File.createTempFile("enc-", ".bin", tempDir)
        try {
            encrypt(plain, container, password, op)
            container.inputStream().use { copy(it, out, op) }
        } finally {
            container.delete()
        }
    }

    internal fun copy(input: InputStream, output: OutputStream, op: Op?) {
        val buffer = ByteArray(BUFFER)
        while (true) {
            op?.checkCancelled()
            val count = input.read(buffer)
            if (count < 0) break
            output.write(buffer, 0, count)
        }
    }

    /** Moves [from] over [to]; `rename` replaces atomically on Android, the JVM tests on Windows delete first. zh-CN: 把 [from] 移到 [to] 上. */
    internal fun replace(from: File, to: File) {
        if (from.renameTo(to)) return
        to.delete()
        if (!from.renameTo(to)) throw XlsxFailure.io("cannot replace ${to.name} with the decrypted workbook")
    }

    private const val BUFFER = 64 * 1024

}

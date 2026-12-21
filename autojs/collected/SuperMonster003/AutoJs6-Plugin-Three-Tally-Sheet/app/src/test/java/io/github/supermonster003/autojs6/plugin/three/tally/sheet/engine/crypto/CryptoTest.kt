package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.ReadRequest
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RowPages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.XlsxFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.hssf.record.FilePassRecord
import org.apache.poi.hssf.record.crypto.Biff8EncryptionKey
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.poifs.crypt.ChainingMode
import org.apache.poi.poifs.crypt.CipherAlgorithm
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.crypt.EncryptionMode
import org.apache.poi.poifs.crypt.HashAlgorithm
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Roadmap P2.7 on the JVM: opening encrypted workbooks (xlsx agile with the default and the strongest parameters,
 * xlsx standard, xls CryptoAPI, binary RC4 and XOR, in `full` and `stream` mode) answers `PASSWORD_REQUIRED` without and
 * `WRONG_PASSWORD` with a wrong password and reads the same rows as the plain workbook with the right one; the default
 * key of xls and a password for a plain file are ignored; `encrypt` / `decrypt` round trips for xlsx and xls with their
 * refusals; the password a save writes with (D81) and the encrypting writer.
 * zh-CN: 路线图 P2.7 的 JVM 测试: 打开加密工作簿 (xlsx 的默认参数与最强参数 agile, xlsx standard, xls 的 CryptoAPI, 二进制 RC4 与
 * XOR, `full` 与 `stream` 模式) 时, 不带密码报 `PASSWORD_REQUIRED`, 密码错误报 `WRONG_PASSWORD`, 密码正确时读到与明文工作簿相同的
 * 行; xls 的默认密钥与为普通文件给出的密码被忽略; xlsx 与 xls 的 `encrypt` / `decrypt` 往返及其拒绝情形; 保存所用的密码 (D81) 与
 * 加密写出器.
 */
class CryptoTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private fun file(bytes: ByteArray, extension: String) = temp.newFile("book-${++files}.$extension").apply { writeBytes(bytes) }

    private val modes = listOf(XlsxContract.MODE_FULL, XlsxContract.MODE_STREAM)

    private fun open(bytes: ByteArray, extension: String, mode: String, password: String? = null): Book {
        val file = file(bytes, extension)
        return BookOpener.open(file, BookOpener.Request(mode = mode, displayName = file.name, password = password))
    }

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    /** Every sheet with its rows, as the reader answers them. zh-CN: 读取器回答的每个工作表及其行. */
    private fun content(book: Book): List<Pair<String, List<Any?>>> = book.sheets.map { sheet ->
        val page = RowPages().use { it.read(book, ReadRequest.of(options(XlsxContract.KEY_SHEET to sheet.name), book.limits)) }
        sheet.name to RowJson.decode(page.chunk.bytes)
    }

    private fun plainBytes(format: String) = XlsxFixtures.bytes(XlsxFixtures.multiSheet(format))

    private val expectedXlsx by lazy { open(plainBytes(XlsxContract.FORMAT_XLSX), "xlsx", XlsxContract.MODE_FULL).use(::content) }

    private val expectedXls by lazy { open(plainBytes(XlsxContract.FORMAT_XLS), "xls", XlsxContract.MODE_FULL).use(::content) }

    private fun encryptXlsx(plain: ByteArray, info: EncryptionInfo, password: String = PASSWORD): ByteArray = POIFSFileSystem().use { fs ->
        val encryptor = info.encryptor
        encryptor.confirmPassword(password)
        encryptor.getDataStream(fs).use { it.write(plain) }
        ByteArrayOutputStream().also { fs.writeFilesystem(it) }.toByteArray()
    }

    /** The multi-sheet xls encrypted with [mode] (null: CryptoAPI chosen by HSSF). zh-CN: 以 [mode] 加密的多工作表 xls (null: 由 HSSF 选 CryptoAPI). */
    private fun encryptXls(mode: EncryptionMode?, password: String = PASSWORD): ByteArray {
        val workbook = XlsxFixtures.multiSheet(XlsxContract.FORMAT_XLS) as HSSFWorkbook
        if (mode != null) workbook.internalWorkbook.workbookRecordList.add(1, FilePassRecord(mode))
        return XlsCrypto.withPassword(password) { XlsxFixtures.bytes(workbook) }
    }

    private fun xlsMode(bytes: ByteArray, password: String?): EncryptionMode? =
        XlsCrypto.withPassword(password) { HSSFWorkbook(ByteArrayInputStream(bytes)) }.use { workbook ->
            (workbook.internalWorkbook.findFirstRecordBySid(FilePassRecord.sid) as FilePassRecord?)?.encryptionInfo?.encryptionMode
        }

    private val encryptedXlsx by lazy {
        val plain = plainBytes(XlsxContract.FORMAT_XLSX)
        linkedMapOf(
            "agile default" to encryptXlsx(plain, EncryptionInfo(EncryptionMode.agile)),
            "agile aes256 sha512" to encryptXlsx(plain, EncryptionInfo(EncryptionMode.agile, CipherAlgorithm.aes256, HashAlgorithm.sha512, 256, 16, ChainingMode.cbc)),
            "standard" to encryptXlsx(plain, EncryptionInfo(EncryptionMode.standard)),
        )
    }

    private val encryptedXls by lazy {
        linkedMapOf(
            "cryptoAPI" to encryptXls(null),
            "binaryRC4" to encryptXls(EncryptionMode.binaryRC4),
            "xor" to encryptXls(EncryptionMode.xor),
        )
    }

    @Test
    fun `the xls fixtures carry the intended FilePass method`() {
        assertEquals(EncryptionMode.cryptoAPI, xlsMode(encryptedXls.getValue("cryptoAPI"), PASSWORD))
        assertEquals(EncryptionMode.binaryRC4, xlsMode(encryptedXls.getValue("binaryRC4"), PASSWORD))
        assertEquals(EncryptionMode.xor, xlsMode(encryptedXls.getValue("xor"), PASSWORD))
    }

    @Test
    fun `encrypted xlsx opens only with the right password and reads like the plain workbook`() {
        encryptedXlsx.forEach { (kind, bytes) ->
            modes.forEach { mode ->
                val label = "xlsx $kind / $mode"
                expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(bytes, "xlsx", mode) }
                expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(bytes, "xlsx", mode, password = "") }
                expectFailure(XlsxErrorCodes.WRONG_PASSWORD) { open(bytes, "xlsx", mode, password = "wrong") }
                open(bytes, "xlsx", mode, password = PASSWORD).use { book ->
                    assertEquals(label, mode, book.mode)
                    assertEquals(label, expectedXlsx, content(book))
                    val info = book.info()
                    assertEquals(label, true, info["encrypted"])
                    assertEquals(label, bytes.size.toLong(), info["sizeBytes"])
                    assertEquals(label, PASSWORD, book.encryption?.password)
                }
            }
        }
    }

    @Test
    fun `encrypted xls opens only with the right password and reads like the plain workbook`() {
        encryptedXls.forEach { (kind, bytes) ->
            modes.forEach { mode ->
                val label = "xls $kind / $mode"
                expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(bytes, "xls", mode) }
                expectFailure(XlsxErrorCodes.WRONG_PASSWORD) { open(bytes, "xls", mode, password = "wrong") }
                open(bytes, "xls", mode, password = PASSWORD).use { book ->
                    assertEquals(label, mode, book.mode)
                    assertEquals(label, expectedXls, content(book))
                    val info = book.info()
                    assertEquals(label, true, info["encrypted"])
                    assertEquals(label, bytes.size.toLong(), info["sizeBytes"])
                }
            }
        }
    }

    @Test
    fun `the default xls key and a password for a plain file are ignored`() {
        val velvet = encryptXls(null, password = DEFAULT_XLS_KEY)
        modes.forEach { mode ->
            listOf(null, "ignored").forEach { password ->
                open(velvet, "xls", mode, password).use { book ->
                    assertEquals(expectedXls, content(book))
                    assertEquals(false, book.info()["encrypted"])
                    assertNull(book.encryption)
                }
                open(plainBytes(XlsxContract.FORMAT_XLSX), "xlsx", mode, password).use { book ->
                    assertEquals(false, book.info()["encrypted"])
                    assertNull(book.encryption)
                }
            }
        }
    }

    @Test
    fun `an encrypted package that holds no workbook is an invalid file`() {
        val bytes = encryptXlsx("not a zip package".toByteArray(), EncryptionInfo(EncryptionMode.agile))
        expectFailure(XlsxErrorCodes.INVALID_FILE) { open(bytes, "xlsx", XlsxContract.MODE_AUTO, password = PASSWORD) }
    }

    private class Written(val outcome: CryptoOps.Outcome, val bytes: ByteArray)

    private fun encrypt(bytes: ByteArray, extension: String, password: String?): Written {
        val out = ByteArrayOutputStream()
        val outcome = CryptoOps.encrypt(file(bytes, extension), "source.$extension", password, out, temp.root)
        return Written(outcome, out.toByteArray())
    }

    private fun decrypt(bytes: ByteArray, extension: String, password: String?): Written {
        val out = ByteArrayOutputStream()
        val outcome = CryptoOps.decrypt(file(bytes, extension), "source.$extension", password, out, temp.root)
        return Written(outcome, out.toByteArray())
    }

    @Test
    fun `encrypt and decrypt round trip xlsx with agile AES-256 and SHA-512`() {
        val plain = plainBytes(XlsxContract.FORMAT_XLSX)
        val encrypted = encrypt(plain, "xlsx", PASSWORD)
        assertEquals(XlsxContract.FORMAT_XLSX, encrypted.outcome.format)
        assertTrue(encrypted.outcome.warnings.isEmpty())
        assertEquals(listOf("Sales", "Notes", "Numbers"), encrypted.outcome.sheets.map { it.name })
        POIFSFileSystem(ByteArrayInputStream(encrypted.bytes)).use { fs ->
            val info = EncryptionInfo(fs)
            assertEquals(EncryptionMode.agile, info.encryptionMode)
            assertEquals(CipherAlgorithm.aes256, info.header.cipherAlgorithm)
            assertEquals(HashAlgorithm.sha512, info.header.hashAlgorithm)
        }
        modes.forEach { mode ->
            expectFailure(XlsxErrorCodes.WRONG_PASSWORD) { open(encrypted.bytes, "xlsx", mode, password = "wrong") }
            open(encrypted.bytes, "xlsx", mode, password = PASSWORD).use { assertEquals(expectedXlsx, content(it)) }
        }
        val document = encrypted.outcome.document(encrypted.bytes.size.toLong())
        assertEquals(encrypted.bytes.size.toLong(), document["sizeBytes"])
        assertEquals(sheetSizes(plain, "xlsx"), document["sheets"])

        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { decrypt(encrypted.bytes, "xlsx", null) }
        expectFailure(XlsxErrorCodes.WRONG_PASSWORD) { decrypt(encrypted.bytes, "xlsx", "wrong") }
        val decrypted = decrypt(encrypted.bytes, "xlsx", PASSWORD)
        assertEquals(XlsxContract.FORMAT_XLSX, decrypted.outcome.format)
        assertTrue(decrypted.outcome.warnings.isEmpty())
        open(decrypted.bytes, "xlsx", XlsxContract.MODE_FULL).use { book ->
            assertEquals(expectedXlsx, content(book))
            assertEquals(false, book.info()["encrypted"])
        }
        assertArrayEquals(plain, decrypted.bytes)
    }

    /** `name`, `rows` and `cols` of every sheet of a plain workbook. zh-CN: 普通工作簿每个工作表的 `name`, `rows` 与 `cols`. */
    private fun sheetSizes(bytes: ByteArray, extension: String): List<Map<String, Any?>> = open(bytes, extension, XlsxContract.MODE_STREAM).use { book ->
        book.sheets.map { book.measure(it) }.map { mapOf("name" to it.name, "rows" to (it.used?.lastRow ?: 0), "cols" to (it.used?.lastColumn ?: 0)) }
    }

    @Test
    fun `encrypt and decrypt round trip xls with RC4 CryptoAPI`() {
        val plain = plainBytes(XlsxContract.FORMAT_XLS)
        val encrypted = encrypt(plain, "xls", PASSWORD)
        assertEquals(XlsxContract.FORMAT_XLS, encrypted.outcome.format)
        assertEquals(sheetSizes(plain, "xls"), encrypted.outcome.document(0)["sheets"])
        assertEquals(EncryptionMode.cryptoAPI, xlsMode(encrypted.bytes, PASSWORD))
        modes.forEach { mode ->
            expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(encrypted.bytes, "xls", mode) }
            expectFailure(XlsxErrorCodes.WRONG_PASSWORD) { open(encrypted.bytes, "xls", mode, password = "wrong") }
            open(encrypted.bytes, "xls", mode, password = PASSWORD).use { assertEquals(expectedXls, content(it)) }
        }

        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { decrypt(encrypted.bytes, "xls", null) }
        expectFailure(XlsxErrorCodes.WRONG_PASSWORD) { decrypt(encrypted.bytes, "xls", "wrong") }
        val decrypted = decrypt(encrypted.bytes, "xls", PASSWORD)
        assertTrue(decrypted.outcome.warnings.isEmpty())
        assertNull(xlsMode(decrypted.bytes, null))
        open(decrypted.bytes, "xls", XlsxContract.MODE_STREAM).use { book ->
            assertEquals(expectedXls, content(book))
            assertEquals(false, book.info()["encrypted"])
        }
    }

    @Test
    fun `decrypt reads every xls method and drops the default key`() {
        encryptedXls.forEach { (kind, bytes) ->
            val decrypted = decrypt(bytes, "xls", PASSWORD)
            assertNull(kind, xlsMode(decrypted.bytes, null))
            open(decrypted.bytes, "xls", XlsxContract.MODE_FULL).use { assertEquals(kind, expectedXls, content(it)) }
        }
        val velvet = decrypt(encryptXls(null, password = DEFAULT_XLS_KEY), "xls", "ignored")
        assertTrue(velvet.outcome.warnings.isEmpty())
        assertNull(xlsMode(velvet.bytes, null))
    }

    @Test
    fun `encrypt replaces the default xls key with a CryptoAPI password`() {
        val encrypted = encrypt(encryptXls(EncryptionMode.xor, password = DEFAULT_XLS_KEY), "xls", PASSWORD)
        assertEquals(EncryptionMode.cryptoAPI, xlsMode(encrypted.bytes, PASSWORD))
        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(encrypted.bytes, "xls", XlsxContract.MODE_FULL) }
        open(encrypted.bytes, "xls", XlsxContract.MODE_FULL, password = PASSWORD).use { assertEquals(expectedXls, content(it)) }
    }

    @Test
    fun `decrypt copies a plain workbook unchanged with a warning`() {
        listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS).forEach { format ->
            val plain = plainBytes(format)
            val copied = decrypt(plain, format, "unused")
            assertArrayEquals(format, plain, copied.bytes)
            assertEquals(format, 1, copied.outcome.warnings.size)
            assertEquals(format, 3, copied.outcome.sheets.size)
        }
    }

    @Test
    fun `encrypt and decrypt refuse what they cannot do`() {
        val xlsx = plainBytes(XlsxContract.FORMAT_XLSX)
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { encrypt(xlsx, "xlsx", null) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { encrypt(xlsx, "xlsx", "") }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { encrypt(encryptedXlsx.getValue("standard"), "xlsx", PASSWORD) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { encrypt(encryptedXls.getValue("binaryRC4"), "xls", PASSWORD) }
        val csv = "a,b\n1,2\n".toByteArray()
        expectFailure(XlsxErrorCodes.UNSUPPORTED) { encrypt(csv, "csv", PASSWORD) }
        expectFailure(XlsxErrorCodes.UNSUPPORTED) { decrypt(csv, "csv", PASSWORD) }
    }

    @Test
    fun `a save keeps, replaces or removes the password it was opened with`() {
        val encrypted = encryptedXlsx.getValue("agile default")
        open(encrypted, "xlsx", XlsxContract.MODE_FULL, password = PASSWORD).use { book ->
            assertEquals(PASSWORD, CryptoWriter.savePassword(options(), book, XlsxContract.FORMAT_XLSX))
            assertEquals("other", CryptoWriter.savePassword(options(XlsxContract.KEY_PASSWORD to "other"), book, XlsxContract.FORMAT_XLSX))
            assertNull(CryptoWriter.savePassword(options(XlsxContract.KEY_PASSWORD to null), book, XlsxContract.FORMAT_XLSX))
            assertNull(CryptoWriter.savePassword(options(XlsxContract.KEY_PASSWORD to ""), book, XlsxContract.FORMAT_XLSX))
            assertNull(CryptoWriter.savePassword(options(), book, XlsxContract.FORMAT_CSV))
            assertTrue(CryptoWriter.saveWarning(book, XlsxContract.FORMAT_CSV) != null)
            assertNull(CryptoWriter.saveWarning(book, XlsxContract.FORMAT_XLS))
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { CryptoWriter.savePassword(options(XlsxContract.KEY_PASSWORD to "x"), book, XlsxContract.FORMAT_TSV) }
        }
        open(plainBytes(XlsxContract.FORMAT_XLS), "xls", XlsxContract.MODE_FULL).use { book ->
            assertNull(CryptoWriter.savePassword(options(), book, XlsxContract.FORMAT_XLS))
            assertEquals("new", CryptoWriter.savePassword(options(XlsxContract.KEY_PASSWORD to "new"), book, XlsxContract.FORMAT_XLS))
        }
    }

    @Test
    fun `the saver keeps, replaces or removes the encryption through the password a save resolves`() {
        val cases = listOf(
            Triple(XlsxContract.FORMAT_XLSX, encryptedXlsx.getValue("standard"), expectedXlsx),
            Triple(XlsxContract.FORMAT_XLS, encryptedXls.getValue("binaryRC4"), expectedXls),
        )
        for ((format, source, expected) in cases) {
            val requests = listOf(options() to PASSWORD, options(XlsxContract.KEY_PASSWORD to "renewed") to "renewed", options(XlsxContract.KEY_PASSWORD to null) to null)
            for ((request, written) in requests) {
                val saved = open(source, format, XlsxContract.MODE_FULL, password = PASSWORD).use { book ->
                    val out = ByteArrayOutputStream()
                    Saver.save(BookEditor.of(book), null, CryptoWriter.savePassword(request, book, format), true, out, temp.newFolder(), null)
                    out.toByteArray()
                }
                val label = "$format ${written ?: "removed"}"
                if (written == null) {
                    if (format == XlsxContract.FORMAT_XLS) assertNull(label, xlsMode(saved, null))
                    open(saved, format, XlsxContract.MODE_FULL).use { assertEquals(label, expected, content(it)) }
                    continue
                }
                expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(saved, format, XlsxContract.MODE_FULL).close() }
                open(saved, format, XlsxContract.MODE_FULL, password = written).use { assertEquals(label, expected, content(it)) }
                if (format == XlsxContract.FORMAT_XLS) {
                    // An xls keeps the method of its source (D81). zh-CN: xls 沿用源文件的加密方式 (D81).
                    assertEquals(label, EncryptionMode.binaryRC4, xlsMode(saved, written))
                } else {
                    // A standard source is written as agile AES-256 / SHA-512 (D81). zh-CN: standard 源文件写成 agile AES-256 / SHA-512 (D81).
                    val info = POIFSFileSystem(ByteArrayInputStream(saved)).use { EncryptionInfo(it) }
                    assertEquals(label, EncryptionMode.agile, info.encryptionMode)
                    assertEquals(label, CipherAlgorithm.aes256, info.header.cipherAlgorithm)
                    assertEquals(label, HashAlgorithm.sha512, info.header.hashAlgorithm)
                }
            }
        }
    }

    @Test
    fun `an encrypted workbook saved across xlsx and xls is encrypted with the method of the target`() {
        // Roadmap D78 / D81: the converted copy has no source method to keep, so xls gets CryptoAPI and xlsx agile.
        // zh-CN: 路线图 D78 / D81: 转换出的副本没有可沿用的源文件方式, 所以 xls 用 CryptoAPI, xlsx 用 agile.
        val cases = listOf(
            Triple(XlsxContract.FORMAT_XLSX, encryptedXlsx.getValue("standard"), XlsxContract.FORMAT_XLS),
            Triple(XlsxContract.FORMAT_XLS, encryptedXls.getValue("binaryRC4"), XlsxContract.FORMAT_XLSX),
        )
        for ((format, source, target) in cases) {
            val written = listOf(false, true).map { keep ->
                open(source, format, XlsxContract.MODE_FULL, password = PASSWORD).use { book ->
                    val request = if (keep) options() else options(XlsxContract.KEY_PASSWORD to null)
                    val out = ByteArrayOutputStream()
                    Saver.save(BookEditor.of(book), target, CryptoWriter.savePassword(request, book, target), true, out, temp.newFolder(), null)
                    out.toByteArray()
                }
            }
            val (plain, saved) = written
            val label = "$format to $target"
            val expected = open(plain, target, XlsxContract.MODE_FULL).use(::content)
            expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(saved, target, XlsxContract.MODE_FULL).close() }
            open(saved, target, XlsxContract.MODE_FULL, password = PASSWORD).use { assertEquals(label, expected, content(it)) }
            if (target == XlsxContract.FORMAT_XLS) {
                assertEquals(label, EncryptionMode.cryptoAPI, xlsMode(saved, PASSWORD))
            } else {
                val info = POIFSFileSystem(ByteArrayInputStream(saved)).use { EncryptionInfo(it) }
                assertEquals(label, EncryptionMode.agile, info.encryptionMode)
                assertEquals(label, CipherAlgorithm.aes256, info.header.cipherAlgorithm)
            }
        }
        assertNull(Biff8EncryptionKey.getCurrentUserPassword())
    }

    @Test
    fun `the writer encrypts xlsx through a temporary file and xls through HSSF`() {
        val plain = plainBytes(XlsxContract.FORMAT_XLSX)
        val xlsx = ByteArrayOutputStream().also { out ->
            CryptoWriter.write(XlsxContract.FORMAT_XLSX, PASSWORD, out, temp.root) { it.write(plain) }
        }.toByteArray()
        open(xlsx, "xlsx", XlsxContract.MODE_FULL, password = PASSWORD).use { assertEquals(expectedXlsx, content(it)) }
        val unchanged = ByteArrayOutputStream().also { out ->
            CryptoWriter.write(XlsxContract.FORMAT_XLSX, null, out, temp.root) { it.write(plain) }
        }.toByteArray()
        assertArrayEquals(plain, unchanged)
        // The file-backed container stays mapped until a GC and Windows refuses to delete a mapped file (D83); the device
        // test checks that Android removes it. zh-CN: 文件后备的容器在 GC 前一直被映射, Windows 拒绝删除被映射的文件 (D83); 设备测试核对 Android 会删除它.
        val intermediate = if (WINDOWS) listOf("save-") else listOf("save-", "enc-")
        assertEquals(emptyList<String>(), temp.root.list()!!.filter { name -> intermediate.any { name.startsWith(it) } })

        val source = encryptedXls.getValue("binaryRC4")
        val workbook = XlsCrypto.withPassword(PASSWORD) { HSSFWorkbook(ByteArrayInputStream(source)) }
        workbook.use {
            val kept = ByteArrayOutputStream().also { out -> CryptoWriter.write(XlsxContract.FORMAT_XLS, "renewed", out, temp.root) { s -> it.write(s) } }.toByteArray()
            assertEquals(EncryptionMode.binaryRC4, xlsMode(kept, "renewed"))
            val removed = ByteArrayOutputStream().also { out -> CryptoWriter.write(XlsxContract.FORMAT_XLS, null, out, temp.root) { s -> it.write(s) } }.toByteArray()
            assertNull(xlsMode(removed, null))
            open(removed, "xls", XlsxContract.MODE_FULL).use { book -> assertEquals(expectedXls, content(book)) }
        }
        assertNull(Biff8EncryptionKey.getCurrentUserPassword())
        expectFailure(XlsxErrorCodes.UNSUPPORTED) {
            CryptoWriter.write(XlsxContract.FORMAT_CSV, PASSWORD, ByteArrayOutputStream(), temp.root) { it.write(1) }
        }
    }

    private companion object {
        const val PASSWORD = "tally-p2-7"
        const val DEFAULT_XLS_KEY = "VelvetSweatshop"
        val WINDOWS = File.separatorChar == '\\'
    }

}

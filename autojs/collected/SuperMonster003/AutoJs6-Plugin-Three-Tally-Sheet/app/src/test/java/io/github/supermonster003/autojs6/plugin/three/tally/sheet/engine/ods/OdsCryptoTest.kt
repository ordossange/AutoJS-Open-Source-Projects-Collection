package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import com.github.miachm.sods.SodsBridge
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFPicture
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.Base64
import java.util.zip.CRC32
import java.util.zip.ZipEntry
import java.util.zip.ZipFile
import java.util.zip.ZipOutputStream

/**
 * Encrypted ods workbooks (roadmap P7.3, D247, D279): the three methods LibreOffice writes open with the right password
 * only, a method the plugin does not know answers `UNSUPPORTED` naming it, ods written with a password is an encrypted
 * package that keeps its pictures, a save keeps the password a workbook was opened with (Q31 (c)), and `encrypt` /
 * `decrypt` / `convert` take ods.
 * zh-CN: 加密的 ods 工作簿 (路线图 P7.3, D247, D279): LibreOffice 写出的三种方式只在密码正确时打开, 插件不认识的方式报 `UNSUPPORTED` 并写明
 * 其名称, 带密码写出的 ods 是保留图片的加密包, 保存沿用工作簿打开时的密码 (Q31 (c)), `encrypt` / `decrypt` / `convert` 接受 ods.
 */
class OdsCryptoTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun `LibreOffice encrypted ods opens with the right password only`() {
        for (name in FIXTURES) {
            val file = fixture(name)
            assertTrue(name, SodsBridge.isEncrypted(file))
            open(file, PASSWORD).use { book ->
                assertEquals(name, XlsxContract.FORMAT_ODS, book.format)
                assertEquals(name, PASSWORD, book.encryption?.password)
                val sheet = book.workbook.getSheet("Secret")
                assertNotNull(name, sheet)
                assertTrue(name, sheet.getRow(0).getCell(0).stringCellValue.startsWith("secret "))
                assertEquals(name, 42.0, sheet.getRow(0).getCell(1).numericCellValue, 0.0)
            }
            expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(file, null) }
            expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(file, "") }
            expectFailure(XlsxErrorCodes.WRONG_PASSWORD) { open(file, "wrong-$PASSWORD") }
            assertEquals(name, listOf(file.name), file.parentFile.list()!!.toList())
        }
    }

    @Test
    fun `an encryption method the plugin does not know answers UNSUPPORTED naming it`() {
        val source = fixture("lo-encrypted-odf12.ods")
        val unknown = "http://www.w3.org/2001/04/xmlenc#tripledes-cbc"
        val file = File(temp.newFolder(), "tripledes.ods")
        rewrite(source, file) { name, bytes ->
            if (name == "META-INF/manifest.xml") bytes.toString(Charsets.UTF_8).replace(AES256_CBC, unknown).toByteArray() else bytes
        }
        val failure = expectFailure(XlsxErrorCodes.UNSUPPORTED) { open(file, PASSWORD) }
        assertTrue(failure.detail, failure.detail!!.contains(unknown))
        val decrypted = ByteArrayOutputStream()
        val again = expectFailure(XlsxErrorCodes.UNSUPPORTED) { CryptoOps.decrypt(file, file.name, PASSWORD, decrypted, temp.newFolder()) }
        assertTrue(again.detail, again.detail!!.contains(unknown))
    }

    @Test
    fun `ods written with a password is an encrypted package that keeps its pictures`() {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet("Locked")
        sheet.createRow(0).createCell(0).setCellValue("kept")
        val index = workbook.addPicture(PNG, Workbook.PICTURE_TYPE_PNG)
        val anchor = workbook.creationHelper.createClientAnchor().apply { setCol1(1); setRow1(2); setCol2(3); setRow2(5) }
        sheet.createDrawingPatriarch().createPicture(anchor, index)
        val tempDir = temp.newFolder()
        val out = ByteArrayOutputStream()
        assertTrue(OdsExporter.write(workbook, out, PASSWORD, tempDir).isEmpty())
        assertEquals(emptyList<String>(), tempDir.list()!!.toList())
        val file = File(temp.newFolder(), "locked.ods").apply { writeBytes(out.toByteArray()) }
        assertTrue(SodsBridge.isEncrypted(file))
        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(file, null) }
        open(file, PASSWORD).use { book ->
            val locked = book.workbook.getSheet("Locked")
            assertEquals("kept", locked.getRow(0).getCell(0).stringCellValue)
            val pictures = (locked as org.apache.poi.xssf.usermodel.XSSFSheet).drawingPatriarch.shapes.filterIsInstance<XSSFPicture>()
            assertEquals(1, pictures.size)
            assertTrue(pictures[0].pictureData.data.contentEquals(PNG))
        }
        val plain = ByteArrayOutputStream()
        OdsExporter.write(workbook, plain, null, tempDir)
        assertFalse(SodsBridge.isEncrypted(File(temp.newFolder(), "plain.ods").apply { writeBytes(plain.toByteArray()) }))
        workbook.close()
    }

    @Test
    fun `a save keeps the password the ods was opened with (Q31 c)`() {
        val file = fixture("lo-encrypted-odf11.ods")
        open(file, PASSWORD).use { book ->
            val password = CryptoWriter.savePassword(XlsxOptions(MapValues(emptyMap())), book, XlsxContract.FORMAT_ODS)
            assertEquals(PASSWORD, password)
            val removed = CryptoWriter.savePassword(XlsxOptions(MapValues(mapOf(XlsxContract.KEY_PASSWORD to null))), book, XlsxContract.FORMAT_ODS)
            assertNull(removed)
            val editor = BookEditor.of(book)
            editor.workbook.getSheet("Secret").getRow(0).getCell(1).setCellValue(43.0)
            val out = ByteArrayOutputStream()
            assertEquals(XlsxContract.FORMAT_ODS, Saver.save(editor, XlsxContract.FORMAT_ODS, password, false, out, temp.newFolder())["format"])
            val saved = File(temp.newFolder(), "saved.ods").apply { writeBytes(out.toByteArray()) }
            assertTrue(SodsBridge.isEncrypted(saved))
            open(saved, PASSWORD).use { assertEquals(43.0, it.workbook.getSheet("Secret").getRow(0).getCell(1).numericCellValue, 0.0) }
        }
    }

    @Test
    fun `encrypt and decrypt take ods`() {
        val workbook = XSSFWorkbook().apply { createSheet("Plain").createRow(0).createCell(0).setCellValue("open") }
        val plainBytes = ByteArrayOutputStream().also { OdsExporter.export(workbook, it) }.toByteArray()
        workbook.close()
        val plain = File(temp.newFolder(), "plain.ods").apply { writeBytes(plainBytes) }

        val sealedOut = ByteArrayOutputStream()
        val sealed = CryptoOps.encrypt(plain, plain.name, PASSWORD, sealedOut, temp.newFolder())
        assertEquals(XlsxContract.FORMAT_ODS, sealed.format)
        assertEquals(listOf("Plain"), sealed.sheets.map { it.name })
        assertTrue(sealed.warnings.isEmpty())
        val sealedFile = File(temp.newFolder(), "sealed.ods").apply { writeBytes(sealedOut.toByteArray()) }
        assertTrue(SodsBridge.isEncrypted(sealedFile))
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { CryptoOps.encrypt(sealedFile, sealedFile.name, PASSWORD, ByteArrayOutputStream(), temp.newFolder()) }

        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { CryptoOps.decrypt(sealedFile, sealedFile.name, null, ByteArrayOutputStream(), temp.newFolder()) }
        expectFailure(XlsxErrorCodes.WRONG_PASSWORD) { CryptoOps.decrypt(sealedFile, sealedFile.name, "nope", ByteArrayOutputStream(), temp.newFolder()) }
        val openedOut = ByteArrayOutputStream()
        val tempDir = temp.newFolder()
        val opened = CryptoOps.decrypt(sealedFile, sealedFile.name, PASSWORD, openedOut, tempDir)
        assertEquals(XlsxContract.FORMAT_ODS, opened.format)
        assertEquals(listOf("Plain"), opened.sheets.map { it.name })
        assertTrue(opened.warnings.isEmpty())
        assertEquals(emptyList<String>(), tempDir.list()!!.toList())
        val openedFile = File(temp.newFolder(), "opened.ods").apply { writeBytes(openedOut.toByteArray()) }
        assertFalse(SodsBridge.isEncrypted(openedFile))
        open(openedFile, null).use { assertEquals("open", it.workbook.getSheet("Plain").getRow(0).getCell(0).stringCellValue) }

        val fixture = fixture("lo-encrypted-latest.ods")
        val latest = CryptoOps.decrypt(fixture, fixture.name, PASSWORD, ByteArrayOutputStream(), temp.newFolder())
        assertTrue(latest.sheets.map { it.name }.contains("Secret"))

        val copy = ByteArrayOutputStream()
        val unchanged = CryptoOps.decrypt(plain, plain.name, null, copy, temp.newFolder())
        assertEquals(1, unchanged.warnings.size)
        assertTrue(copy.toByteArray().contentEquals(plainBytes))
    }

    @Test
    fun `convert keeps the password across xlsx and ods`() {
        val source = fixture("lo-encrypted-odf12.ods")
        val xlsx = ByteArrayOutputStream()
        val toXlsx = Converter.run(source, Converter.Request(format = XlsxContract.FORMAT_XLSX, displayName = source.name, password = PASSWORD), xlsx, temp.newFolder())
        assertEquals(XlsxContract.FORMAT_XLSX, toXlsx["format"])
        val xlsxFile = File(temp.newFolder(), "secret.xlsx").apply { writeBytes(xlsx.toByteArray()) }
        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { BookOpener.open(xlsxFile, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = xlsxFile.name)).close() }

        val ods = ByteArrayOutputStream()
        val toOds = Converter.run(xlsxFile, Converter.Request(format = XlsxContract.FORMAT_ODS, displayName = xlsxFile.name, password = PASSWORD), ods, temp.newFolder())
        assertEquals(XlsxContract.FORMAT_ODS, toOds["format"])
        val odsFile = File(temp.newFolder(), "secret.ods").apply { writeBytes(ods.toByteArray()) }
        assertTrue(SodsBridge.isEncrypted(odsFile))
        open(odsFile, PASSWORD).use { book ->
            assertEquals(42.0, book.workbook.getSheetAt(0).getRow(0).getCell(1).numericCellValue, 0.0)
        }
    }

    // ---------------------------------------------------------------- helpers

    /** A private copy of the fixture [name] alone in a new folder. zh-CN: 新文件夹里只有夹具 [name] 的私有副本. */
    private fun fixture(name: String): File {
        val source = RepositoryFiles.path("samples/fixtures/office/$name").toFile()
        return File(temp.newFolder(), name).also { source.copyTo(it) }
    }

    private fun open(file: File, password: String?): PoiBook =
        BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name, password = password)) as PoiBook

    /**
     * Copies [source] to [target] with [change] applied to each entry. Read with `ZipFile`: LibreOffice stores encrypted
     * entries uncompressed with a data descriptor, which `ZipInputStream` refuses (D264).
     * zh-CN: 把 [source] 复制为 [target], 每个条目经 [change] 处理. 用 `ZipFile` 读取: LibreOffice 把加密条目存为不压缩且带数据描述符,
     * `ZipInputStream` 读不了 (D264).
     */
    private fun rewrite(source: File, target: File, change: (String, ByteArray) -> ByteArray) {
        ZipFile(source).use { input ->
            ZipOutputStream(target.outputStream().buffered()).use { output ->
                for (entry in input.entries()) {
                    val bytes = change(entry.name, input.getInputStream(entry).use { it.readBytes() })
                    val copy = ZipEntry(entry.name)
                    if (entry.method == ZipEntry.STORED) {
                        copy.method = ZipEntry.STORED
                        copy.size = bytes.size.toLong()
                        copy.compressedSize = bytes.size.toLong()
                        copy.crc = CRC32().also { it.update(bytes) }.value
                    }
                    output.putNextEntry(copy)
                    output.write(bytes)
                    output.closeEntry()
                }
            }
        }
    }

    private fun expectFailure(code: String, block: () -> Unit): XlsxFailure {
        try {
            block()
        } catch (e: XlsxFailure) {
            assertEquals(e.toString(), code, e.code)
            return e
        }
        fail("expected $code")
        throw AssertionError()
    }

    private companion object {
        const val PASSWORD = "Tally-ODS-2026"
        const val AES256_CBC = "http://www.w3.org/2001/04/xmlenc#aes256-cbc"
        val FIXTURES = listOf("lo-encrypted-odf12.ods", "lo-encrypted-odf11.ods", "lo-encrypted-latest.ods")
        val PNG: ByteArray = Base64.getDecoder().decode("iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNk+M9QDwADhgGAWjR9awAAAABJRU5ErkJggg==")
    }
}

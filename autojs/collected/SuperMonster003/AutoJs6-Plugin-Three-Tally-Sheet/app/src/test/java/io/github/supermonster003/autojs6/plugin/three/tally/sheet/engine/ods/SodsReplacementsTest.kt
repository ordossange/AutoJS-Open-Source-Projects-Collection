package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import com.github.miachm.sods.OdsOptionParameters
import com.github.miachm.sods.Sheet
import com.github.miachm.sods.SpreadSheet
import com.github.miachm.sods.WrongPasswordException
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.CRC32
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

/**
 * Regression cases of the SODS replacement classes in sods-shaded/src/main/java (roadmap Q146 (a), D244): each gap of the
 * P6.2 spike has its own case, run against the checked-in libs/sods-shaded-<version>.jar.
 *
 * zh-CN: sods-shaded/src/main/java 中 SODS 替换类的回归用例 (路线图 Q146 (a), D244): P6.2 spike 发现的每处缺口各有一个用例,
 * 针对入库的 libs/sods-shaded-<版本>.jar 运行.
 */
class SodsReplacementsTest {

    @Test
    fun `formulas keep their OpenFormula text, references to other sheets included (Cell)`() {
        val lo = open("lo-features.ods")
        assertEquals("of:=SUM([.B1];[.B6])", lo.sheet("Values").getRange("B8").formula)
        assertEquals("of:=[\$Values.B1]*2", lo.sheet("Second").getRange("A2").formula)

        val excel = open("excel-features.ods")
        assertEquals("of:=SUM([.B1];[.B6])", excel.sheet("Values").getRange("B8").formula)
        assertEquals("of:=[Values.B1]*2", excel.sheet("Second").getRange("A2").formula)

        // Sheet names with spaces and decimal numbers survive a write and a read.
        // zh-CN: 带空格的表名与小数经写出再读回不变.
        val book = SpreadSheet()
        val sheet = Sheet("My Sheet", 2, 2)
        book.appendSheet(sheet)
        sheet.getRange("A1").value = 2.0
        sheet.getRange("B1").formula = "of:=[\$'My Sheet'.A1]*1.5"
        val read = SpreadSheet(ByteArrayInputStream(save(book)))
        assertEquals("of:=[\$'My Sheet'.A1]*1.5", read.sheet("My Sheet").getRange("B1").formula)
    }

    @Test
    fun `cell borders and wrapping are read from LibreOffice and Excel files (StylesParser)`() {
        for ((name, border) in listOf("lo-features.ods" to "0.74pt solid #000000", "excel-features.ods" to "thin solid #000000")) {
            val values = open(name).sheet("Values")
            val bordered = values.getRange("C8").style
            assertTrue(name, bordered.hasBorders())
            assertTrue(name, bordered.borders.isBorder)
            assertEquals(name, border, bordered.borders.borderProperties)
            assertTrue(name, values.getRange("C10").style.isWrap)
            assertFalse(name, values.getRange("C7").style.hasBorders())
            assertFalse(name, values.getRange("C7").style.isWrap)
        }
    }

    @Test
    fun `freeze panes are read wherever settings_xml sits in the package and by name (SettingsParser, OdsReader)`() {
        val book = SpreadSheet()
        val frozen = Sheet("Frozen", 10, 10).apply { freezeRows(3); freezeColumns(2) }
        val spaced = Sheet("My Sheet", 10, 10).apply { freezeRows(1) }
        book.appendSheet(frozen)
        book.appendSheet(spaced)
        val written = save(book)

        // SODS writes settings.xml after content.xml; LibreOffice puts it first when it converts a file.
        // zh-CN: SODS 把 settings.xml 写在 content.xml 之后; LibreOffice 转换文件时把它放在前面.
        for (settingsFirst in listOf(false, true)) {
            val read = SpreadSheet(ByteArrayInputStream(reorder(written, settingsFirst, decoy = true)))
            assertEquals("settingsFirst=$settingsFirst", 3, read.sheet("Frozen").frozenRows)
            assertEquals("settingsFirst=$settingsFirst", 2, read.sheet("Frozen").frozenColumns)
            assertEquals("settingsFirst=$settingsFirst", 1, read.sheet("My Sheet").frozenRows)
            assertEquals("settingsFirst=$settingsFirst", 0, read.sheet("My Sheet").frozenColumns)
        }

        // Files without views (LibreOffice headless, Excel) open without a freeze.
        // zh-CN: 没有视图设置的文件 (LibreOffice 无界面模式, Excel) 打开后没有冻结.
        for (name in listOf("lo-features.ods", "excel-features.ods")) {
            val values = open(name).sheet("Values")
            assertEquals(name, 0, values.frozenRows)
            assertEquals(name, 0, values.frozenColumns)
        }
    }

    @Test
    fun `row heights in points are converted to millimetres (ColumnStyle)`() {
        // The third row is 12 mm high: LibreOffice writes 1.199cm, Excel 34.05pt (read as 96.5 mm before).
        // zh-CN: 第三行高 12 mm: LibreOffice 写成 1.199cm, Excel 写成 34.05pt (此前读成 96.5 mm).
        for (name in listOf("lo-features.ods", "excel-features.ods")) {
            val height = open(name).sheet("Values").getRowHeight(2)
            assertNotNull(name, height)
            assertEquals(name, 12.0, height!!, 0.2)
        }
    }

    @Test
    fun `PBKDF2 matches RFC 6070 and keeps binary start keys (OdfEncryption)`() {
        val encryption = Class.forName("com.github.miachm.sods.OdfEncryption")
        val derive = encryption.getDeclaredMethod(
            "pbkdf2HmacSha1", ByteArray::class.java, ByteArray::class.java, Int::class.javaPrimitiveType, Int::class.javaPrimitiveType,
        ).apply { isAccessible = true }
        val loop = encryption.getDeclaredMethod(
            "pbkdf2WithMac", ByteArray::class.java, ByteArray::class.java, Int::class.javaPrimitiveType, Int::class.javaPrimitiveType,
        ).apply { isAccessible = true }

        for (method in listOf(derive, loop)) {
            assertEquals(
                "4b007901b765489abead49d926f721d065a429c1",
                hex(method.invoke(null, "password".toByteArray(), "salt".toByteArray(), 4096, 20) as ByteArray),
            )
            assertEquals(
                "3d2eec4fe41c849b80c8d83662c0e44a8b291a964cf2f07038",
                hex(method.invoke(null, "passwordPASSWORDpassword".toByteArray(), "saltSALTsaltSALTsaltSALTsaltSALTsalt".toByteArray(), 4096, 25) as ByteArray),
            )
            // A start key is a digest: bytes above 0x7f must not be re-encoded.
            // zh-CN: 起始密钥是摘要: 大于 0x7f 的字节不能被重新编码.
            val startKey = ByteArray(256) { it.toByte() }.filterIndexed { index, _ -> index % 7 == 0 }.toByteArray()
            val salt = ByteArray(16) { byteArrayOf(0x80.toByte(), 0xff.toByte(), 0x00, 0x7f)[it % 4] }
            assertEquals(
                "43446a8146dbd5a83192c9423e19f962d240c5cf7aee6c835cefb9c291dd02bd",
                hex(method.invoke(null, startKey, salt, 1000, 32) as ByteArray),
            )
        }
    }

    @Test
    fun `LibreOffice encrypted files open with the right password only (OdfEncryption)`() {
        for (name in listOf("lo-encrypted-odf12.ods", "lo-encrypted-odf11.ods", "lo-encrypted-latest.ods")) {
            val secret = open(name, PASSWORD).sheet("Secret")
            assertTrue(name, (secret.getRange("A1").value as String).startsWith("secret "))
            assertEquals(name, 42.0, (secret.getRange("B1").value as Number).toDouble(), 0.0)
            assertThrows(name, WrongPasswordException::class.java) { open(name, "wrong-$PASSWORD") }
            assertThrows(name, WrongPasswordException::class.java) { open(name) }
        }
    }

    private fun open(name: String, password: String? = null): SpreadSheet {
        val file: File = RepositoryFiles.path("samples/fixtures/office/$name").toFile()
        return SpreadSheet(file, OdsOptionParameters().apply { if (password != null) setPassword(password) })
    }

    private fun SpreadSheet.sheet(name: String): Sheet = sheets.first { it.name == name }

    private fun save(book: SpreadSheet): ByteArray = ByteArrayOutputStream().also { book.save(it) }.toByteArray()

    /**
     * Rewrites a package with settings.xml first or last, and with a decoy map of views in ooo:configuration-settings placed
     * before ooo:view-settings: a parser that takes the first map instead of the one named Views reads 9 frozen rows.
     */
    private fun reorder(bytes: ByteArray, settingsFirst: Boolean, decoy: Boolean): ByteArray {
        val entries = linkedMapOf<String, ByteArray>()
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                if (!entry.isDirectory) entries[entry.name] = zip.readBytes()
            }
        }
        var settings = String(entries.remove("settings.xml")!!, Charsets.UTF_8)
        if (decoy) {
            val decoyMap = "<config:config-item-set config:name=\"ooo:configuration-settings\">" +
                "<config:config-item-map-indexed config:name=\"Decoy\"><config:config-item-map-entry>" +
                "<config:config-item-map-named config:name=\"Tables\"><config:config-item-map-entry config:name=\"Frozen\">" +
                "<config:config-item config:name=\"VerticalSplitMode\" config:type=\"short\">2</config:config-item>" +
                "<config:config-item config:name=\"VerticalSplitPosition\" config:type=\"int\">9</config:config-item>" +
                "</config:config-item-map-entry></config:config-item-map-named></config:config-item-map-entry>" +
                "</config:config-item-map-indexed></config:config-item-set>"
            val start = settings.indexOf("<config:config-item-set config:name=\"ooo:view-settings\"")
            check(start > 0) { "no ooo:view-settings in the settings.xml written by SODS" }
            settings = settings.substring(0, start) + decoyMap + settings.substring(start)
        }
        val ordered = linkedMapOf<String, ByteArray>()
        ordered["mimetype"] = entries.remove("mimetype")!!
        if (settingsFirst) ordered["settings.xml"] = settings.toByteArray(Charsets.UTF_8)
        ordered.putAll(entries)
        if (!settingsFirst) ordered["settings.xml"] = settings.toByteArray(Charsets.UTF_8)

        val out = ByteArrayOutputStream()
        ZipOutputStream(out).use { zip ->
            for ((name, data) in ordered) {
                val entry = ZipEntry(name)
                if (name == "mimetype") {
                    entry.method = ZipEntry.STORED
                    entry.size = data.size.toLong()
                    entry.crc = CRC32().apply { update(data) }.value
                }
                zip.putNextEntry(entry)
                zip.write(data)
                zip.closeEntry()
            }
        }
        return out.toByteArray()
    }

    private fun hex(bytes: ByteArray): String = bytes.joinToString("") { "%02x".format(it) }

    private companion object {
        const val PASSWORD = "Tally-ODS-2026"
    }
}

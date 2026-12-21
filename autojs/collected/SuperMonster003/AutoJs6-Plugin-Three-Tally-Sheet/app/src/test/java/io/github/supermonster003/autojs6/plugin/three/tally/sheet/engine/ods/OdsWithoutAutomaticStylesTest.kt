package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import com.github.miachm.sods.SpreadSheet
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.CRC32
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

/**
 * Roadmap Q216 (a), decision D411: an ods whose content.xml has no `office:automatic-styles` (hand-written or minimal
 * packages of other programs; LibreOffice and Excel always write one, empty or not) is read like any other. SODS 1.10.1
 * looked for the style section past `office:body` and found no sheet; the replaced `OdsReader` stops at the body. The
 * streaming reader and the cell counter of P7.4 never looked for the section. Files written by LibreOffice and Excel
 * still give every sheet with its styles.
 * zh-CN: 路线图 Q216 (a), 决策 D411: content.xml 没有 `office:automatic-styles` 的 ods (手写的, 或其他程序写的最小包; LibreOffice 与 Excel
 * 总会写这个元素, 可以为空) 与其他 ods 一样读取. SODS 1.10.1 越过 `office:body` 查找样式部分, 结果没有工作表; 替换后的 `OdsReader` 在正文处停止.
 * P7.4 的流式读取器与单元格计数从不查找这一部分. LibreOffice 与 Excel 写的文件仍读出全部工作表及其样式.
 */
class OdsWithoutAutomaticStylesTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun `sods reads the sheets of a content_xml without automatic styles`() {
        for ((label, prolog) in PROLOGS) {
            val book = SpreadSheet(ByteArrayInputStream(minimal(prolog)))
            assertEquals(label, listOf("First", "Second"), book.sheets.map { it.name })
            assertEquals(label, "Name", book.sheets[0].getRange("A1").value)
            assertEquals(label, 42.0, (book.sheets[0].getRange("B1").value as Number).toDouble(), 0.0)
            assertEquals(label, "b", book.sheets[1].getRange("A1").value)
        }
    }

    @Test
    fun `full and streaming reads and the cell counter agree`() {
        for ((label, prolog) in PROLOGS) {
            val file = temp.newFile("minimal-${label.replace(' ', '-')}.ods").apply { writeBytes(minimal(prolog)) }
            val full = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).use(::contents)
            val stream = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_STREAM, displayName = file.name)).use { book ->
                assertTrue(label, book is StreamOdsBook)
                contents(book)
            }
            val expected = mapOf("First" to listOf("1:1 Name", "1:2 42.0"), "Second" to listOf("1:1 b"))
            assertEquals(label, expected, full)
            assertEquals(label, expected, stream)
            assertEquals(label, 3L, OdsCellCounter.count(file).cells)
        }
    }

    @Test
    fun `a minimal ods converts to xlsx with its sheets`() {
        val file = temp.newFile("minimal.ods").apply { writeBytes(minimal(PROLOGS.first().second)) }
        val out = ByteArrayOutputStream()
        val result = Converter.run(file, Converter.Request(XlsxContract.FORMAT_XLSX, displayName = file.name), out, temp.newFolder())
        assertEquals(listOf("First", "Second"), (result["sheets"] as List<*>).map { (it as Map<*, *>)["name"] })
    }

    @Test
    fun `files of LibreOffice and Excel give every sheet of their content_xml`() {
        val folder = RepositoryFiles.path("samples/fixtures/office").toFile()
        val files = folder.listFiles().orEmpty().filter { it.name.endsWith(".ods") && "encrypted" !in it.name }.sortedBy { it.name }
        assertTrue(files.map { it.name }.toString(), files.size >= 4)
        for (file in files) {
            val content = entry(file.readBytes(), "content.xml")
            assertTrue(file.name, "<office:automatic-styles" in content)
            val names = TABLE_NAME.findAll(content).map { it.groupValues[1] }.toList()
            assertTrue(file.name, names.isNotEmpty())
            assertEquals(file.name, names, SpreadSheet(file).sheets.map { it.name })
        }
        // The automatic styles are still read: the borders and wrapping of the features file.
        // zh-CN: 自动样式仍会读取: features 文件的边框与自动换行.
        val values = SpreadSheet(File(folder, "lo-features.ods")).sheets.first { it.name == "Values" }
        assertTrue(values.getRange("C8").style.hasBorders())
        assertTrue(values.getRange("C10").style.isWrap)
    }

    /** `row:column value` of every cell with a value, per sheet. zh-CN: 每个工作表中带值单元格的 `行:列 值`. */
    private fun contents(book: Book): Map<String, List<String>> = book.sheets.associate { sheet ->
        val cells = ArrayList<String>()
        book.cursor(sheet, 1).use { cursor ->
            while (true) {
                val row = cursor.next() ?: break
                for (cell in row.cells) {
                    if (cell.isBlank) continue
                    cells += "${row.row}:${cell.column} ${cell.string ?: cell.number}"
                }
            }
        }
        sheet.name to cells
    }

    private fun entry(bytes: ByteArray, name: String): String {
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                if (entry.name == name) return zip.readBytes().toString(Charsets.UTF_8)
            }
        }
        error("no $name")
    }

    private companion object {

        val TABLE_NAME = Regex("<table:table table:name=\"([^\"]*)\"")

        /** What comes before `office:body`: nothing, font declarations, scripts and font declarations. */
        val PROLOGS = listOf(
            "no prolog" to "",
            "font faces" to "<office:font-face-decls/>",
            "scripts and font faces" to "<office:scripts/><office:font-face-decls/>",
        )

        /** A package of mimetype, manifest and a content.xml with [prolog] and two sheets, no styles anywhere. */
        fun minimal(prolog: String): ByteArray {
            val content = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
                "<office:document-content xmlns:office=\"urn:oasis:names:tc:opendocument:xmlns:office:1.0\"" +
                " xmlns:table=\"urn:oasis:names:tc:opendocument:xmlns:table:1.0\"" +
                " xmlns:text=\"urn:oasis:names:tc:opendocument:xmlns:text:1.0\" office:version=\"1.3\">" +
                prolog +
                "<office:body><office:spreadsheet>" +
                "<table:table table:name=\"First\"><table:table-row>" +
                "<table:table-cell office:value-type=\"string\"><text:p>Name</text:p></table:table-cell>" +
                "<table:table-cell office:value-type=\"float\" office:value=\"42\"><text:p>42</text:p></table:table-cell>" +
                "</table:table-row></table:table>" +
                "<table:table table:name=\"Second\"><table:table-row>" +
                "<table:table-cell office:value-type=\"string\"><text:p>b</text:p></table:table-cell>" +
                "</table:table-row></table:table>" +
                "</office:spreadsheet></office:body></office:document-content>"
            val manifest = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>" +
                "<manifest:manifest xmlns:manifest=\"urn:oasis:names:tc:opendocument:xmlns:manifest:1.0\" manifest:version=\"1.3\">" +
                "<manifest:file-entry manifest:full-path=\"/\" manifest:media-type=\"application/vnd.oasis.opendocument.spreadsheet\"/>" +
                "<manifest:file-entry manifest:full-path=\"content.xml\" manifest:media-type=\"text/xml\"/>" +
                "</manifest:manifest>"
            val out = ByteArrayOutputStream()
            ZipOutputStream(out).use { zip ->
                val mimetype = "application/vnd.oasis.opendocument.spreadsheet".toByteArray(Charsets.US_ASCII)
                zip.putNextEntry(ZipEntry("mimetype").apply {
                    method = ZipEntry.STORED
                    size = mimetype.size.toLong()
                    crc = CRC32().apply { update(mimetype) }.value
                })
                zip.write(mimetype)
                zip.closeEntry()
                for ((name, text) in listOf("META-INF/manifest.xml" to manifest, "content.xml" to content)) {
                    zip.putNextEntry(ZipEntry(name))
                    zip.write(text.toByteArray(Charsets.UTF_8))
                    zip.closeEntry()
                }
            }
            return out.toByteArray()
        }

    }

}

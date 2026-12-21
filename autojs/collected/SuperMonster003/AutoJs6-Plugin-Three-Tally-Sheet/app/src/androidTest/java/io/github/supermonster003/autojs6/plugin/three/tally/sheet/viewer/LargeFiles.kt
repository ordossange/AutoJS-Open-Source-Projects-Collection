package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import org.apache.poi.ss.util.CellReference
import java.io.BufferedWriter
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStreamWriter
import java.util.zip.CRC32
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/**
 * Large test files for the viewer measurements ([ViewerLargeFileDeviceTest]) and the manual test files ([ViewerManualTestFiles]):
 * a plain OOXML workbook written straight through a zip stream (no POI, so generating a 1,000,000 cell workbook needs
 * little memory) and a csv of a given size.
 * zh-CN: 供查看器测量 ([ViewerLargeFileDeviceTest]) 与手测文件 ([ViewerManualTestFiles]) 使用的大文件: 直接经 zip 流写出的普通 OOXML
 * 工作簿 (不经 POI, 生成 100 万单元格的工作簿也只占少量内存) 与指定大小的 csv.
 */
internal object LargeFiles {

    const val COLUMNS = 20

    const val SHARED_STRINGS = 5_000

    /**
     * Writes a workbook of [rows] rows (a header row and data) by [COLUMNS] columns: an id, a text from 5,000 shared
     * strings, a date, numbers with two decimals and a percentage, and a note every fifth column.
     * zh-CN: 写出 [rows] 行 (表头行与数据) 乘 [COLUMNS] 列的工作簿: 编号, 取自 5000 个共享字符串的文本, 日期, 两位小数与百分比的数字, 每五列一个备注.
     */
    fun writeWorkbook(file: File, rows: Int) {
        val strings = List(SHARED_STRINGS) { "Item ${it + 1}" } + List(COLUMNS) { "Column ${it + 1}" } + List(SHARED_STRINGS) { "Note ${it + 1}" }
        ZipOutputStream(FileOutputStream(file).buffered(1 shl 16)).use { zip ->
            fun entry(name: String, text: String) {
                zip.putNextEntry(ZipEntry(name))
                zip.write(text.toByteArray(Charsets.UTF_8))
                zip.closeEntry()
            }
            entry("[Content_Types].xml", CONTENT_TYPES)
            entry("_rels/.rels", ROOT_RELS)
            entry("xl/workbook.xml", WORKBOOK)
            entry("xl/_rels/workbook.xml.rels", WORKBOOK_RELS)
            entry("xl/styles.xml", STYLES)
            zip.putNextEntry(ZipEntry("xl/sharedStrings.xml"))
            BufferedWriter(OutputStreamWriter(NoClose(zip), Charsets.UTF_8), 1 shl 16).use { out ->
                out.write("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?><sst xmlns="$MAIN" count="${strings.size}" uniqueCount="${strings.size}">""")
                strings.forEach { out.write("<si><t>"); out.write(it); out.write("</t></si>") }
                out.write("</sst>")
            }
            zip.closeEntry()
            zip.putNextEntry(ZipEntry("xl/worksheets/sheet1.xml"))
            BufferedWriter(OutputStreamWriter(NoClose(zip), Charsets.UTF_8), 1 shl 16).use { out ->
                val lastColumn = CellReference.convertNumToColString(COLUMNS - 1)
                out.write("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?><worksheet xmlns="$MAIN" xmlns:r="$REL">""")
                out.write("""<dimension ref="A1:$lastColumn$rows"/><sheetViews><sheetView workbookViewId="0"><pane ySplit="1" topLeftCell="A2" activePane="bottomLeft" state="frozen"/></sheetView></sheetViews><sheetData>""")
                val letters = List(COLUMNS) { CellReference.convertNumToColString(it) }
                for (r in 1..rows) {
                    out.write("<row r=\"$r\">")
                    for (c in 0 until COLUMNS) {
                        val ref = letters[c] + r
                        when {
                            r == 1 -> out.write("<c r=\"$ref\" t=\"s\"><v>${SHARED_STRINGS + c}</v></c>")
                            c == 0 -> out.write("<c r=\"$ref\"><v>${r - 1}</v></c>")
                            c == 1 -> out.write("<c r=\"$ref\" t=\"s\"><v>${r % SHARED_STRINGS}</v></c>")
                            c == 2 -> out.write("<c r=\"$ref\" s=\"1\"><v>${45000 + r % 3650}</v></c>")
                            c % 5 == 4 -> out.write("<c r=\"$ref\" t=\"s\"><v>${SHARED_STRINGS + COLUMNS + (r * 7 + c) % SHARED_STRINGS}</v></c>")
                            c % 5 == 3 -> out.write("<c r=\"$ref\" s=\"3\"><v>${(r * 31 + c) % 1000 / 1000.0}</v></c>")
                            else -> out.write("<c r=\"$ref\" s=\"2\"><v>${(r * 131L + c * 17L) % 1_000_000 / 100.0}</v></c>")
                        }
                    }
                    out.write("</row>")
                }
                out.write("</sheetData></worksheet>")
            }
            zip.closeEntry()
        }
    }

    /**
     * Writes an ods of [rows] rows (a header row and data) by [COLUMNS] columns, the columns of [writeWorkbook] (an id,
     * a text, a date, numbers with two decimals and a percentage, a note every fifth column) with a frozen header row,
     * written straight into `content.xml` like [writeWorkbook] (roadmap P7.4). Every cell carries its display text as
     * a spreadsheet application writes it.
     * zh-CN: 写出 [rows] 行 (表头行与数据) 乘 [COLUMNS] 列的 ods, 各列与 [writeWorkbook] 相同 (编号, 文本, 日期, 两位小数与百分比的数字,
     * 每五列一个备注), 表头行冻结, 与 [writeWorkbook] 一样直接写入 `content.xml` (路线图 P7.4). 每个单元格都像电子表格应用写出的那样带显示文本.
     */
    fun writeOds(file: File, rows: Int) {
        ZipOutputStream(FileOutputStream(file).buffered(1 shl 16)).use { zip ->
            val mime = ODS_MIME.toByteArray(Charsets.US_ASCII)
            zip.putNextEntry(ZipEntry("mimetype").apply {
                method = ZipEntry.STORED
                size = mime.size.toLong()
                compressedSize = mime.size.toLong()
                crc = CRC32().also { it.update(mime) }.value
            })
            zip.write(mime)
            zip.closeEntry()
            for ((name, text) in listOf("META-INF/manifest.xml" to ODS_MANIFEST, "settings.xml" to ODS_SETTINGS)) {
                zip.putNextEntry(ZipEntry(name))
                zip.write(text.toByteArray(Charsets.UTF_8))
                zip.closeEntry()
            }
            zip.putNextEntry(ZipEntry("content.xml"))
            BufferedWriter(OutputStreamWriter(NoClose(zip), Charsets.UTF_8), 1 shl 16).use { out ->
                out.write(ODS_CONTENT_HEAD)
                out.write("""<table:table table:name="Data"><table:table-column table:number-columns-repeated="$COLUMNS"/>""")
                for (r in 1..rows) {
                    out.write("<table:table-row>")
                    for (c in 0 until COLUMNS) {
                        when {
                            r == 1 -> out.odsText("Column ${c + 1}")
                            c == 0 -> out.odsValue("float", "value", "${r - 1}")
                            c == 1 -> out.odsText("Item ${r % SHARED_STRINGS + 1}")
                            c == 2 -> out.odsValue("date", "date-value", "2025-${(r % 12 + 1).toString().padStart(2, '0')}-${(r % 28 + 1).toString().padStart(2, '0')}")
                            c % 5 == 4 -> out.odsText("Note ${(r * 7 + c) % SHARED_STRINGS + 1}")
                            c % 5 == 3 -> out.odsValue("percentage", "value", "${(r * 31 + c) % 1000 / 1000.0}")
                            else -> out.odsValue("float", "value", "${(r * 131L + c * 17L) % 1_000_000 / 100.0}")
                        }
                    }
                    out.write("</table:table-row>")
                }
                out.write("</table:table></office:spreadsheet></office:body></office:document-content>")
            }
            zip.closeEntry()
        }
    }

    private fun BufferedWriter.odsText(value: String) {
        write("""<table:table-cell office:value-type="string"><text:p>""")
        write(value)
        write("</text:p></table:table-cell>")
    }

    private fun BufferedWriter.odsValue(type: String, attribute: String, value: String) {
        write("""<table:table-cell office:value-type="$type" office:$attribute="$value"><text:p>$value</text:p></table:table-cell>""")
    }

    /** Writes a csv of at least [bytes] bytes with a header row; returns the rows including the header. zh-CN: 写出至少 [bytes] 字节且带表头行的 csv, 返回含表头的行数. */
    fun writeCsv(file: File, bytes: Long): Int {
        var rows = 1
        val cities = listOf("Shanghai", "Beijing", "Shenzhen", "Hangzhou", "Chengdu", "Wuhan", "Xi'an", "Nanjing")
        BufferedWriter(OutputStreamWriter(FileOutputStream(file), Charsets.UTF_8), 1 shl 20).use { out ->
            out.write("id,name,date,amount,quantity,code,city,comment\n")
            var written = 0L
            while (written < bytes) {
                val n = rows
                val line = "$n,Item ${n % SHARED_STRINGS},2025-${(n % 12 + 1).toString().padStart(2, '0')}-${(n % 28 + 1).toString().padStart(2, '0')}," +
                    "${(n * 131L) % 1_000_000 / 100.0},${n % 97},${(n % 100_000).toString().padStart(6, '0')},${cities[n % cities.size]}," +
                    "\"Order note $n, packed and shipped\"\n"
                out.write(line)
                written += line.length
                rows++
            }
        }
        return rows
    }

    /** Keeps the zip stream open when a writer over one entry is closed. zh-CN: 关闭某个条目上的写入器时保持 zip 流打开. */
    private class NoClose(private val zip: ZipOutputStream) : java.io.OutputStream() {
        override fun write(b: Int) = zip.write(b)
        override fun write(b: ByteArray, off: Int, len: Int) = zip.write(b, off, len)
        override fun flush() = zip.flush()
        override fun close() = zip.flush()
    }

    private const val ODS_MIME = "application/vnd.oasis.opendocument.spreadsheet"

    private const val ODS_MANIFEST = """<?xml version="1.0" encoding="UTF-8"?><manifest:manifest xmlns:manifest="urn:oasis:names:tc:opendocument:xmlns:manifest:1.0" manifest:version="1.3"><manifest:file-entry manifest:full-path="/" manifest:version="1.3" manifest:media-type="application/vnd.oasis.opendocument.spreadsheet"/><manifest:file-entry manifest:full-path="content.xml" manifest:media-type="text/xml"/><manifest:file-entry manifest:full-path="settings.xml" manifest:media-type="text/xml"/></manifest:manifest>"""

    /** The header row frozen on the sheet "Data" (`VerticalSplitMode` 2 at row 1). zh-CN: 冻结 "Data" 表的表头行 (`VerticalSplitMode` 2, 位置第 1 行). */
    private const val ODS_SETTINGS = """<?xml version="1.0" encoding="UTF-8"?><office:document-settings xmlns:office="urn:oasis:names:tc:opendocument:xmlns:office:1.0" xmlns:config="urn:oasis:names:tc:opendocument:xmlns:config:1.0" xmlns:ooo="http://openoffice.org/2004/office" office:version="1.3"><office:settings><config:config-item-set config:name="ooo:view-settings"><config:config-item-map-indexed config:name="Views"><config:config-item-map-entry><config:config-item config:name="ViewId" config:type="string">view1</config:config-item><config:config-item-map-named config:name="Tables"><config:config-item-map-entry config:name="Data"><config:config-item config:name="HorizontalSplitMode" config:type="short">0</config:config-item><config:config-item config:name="HorizontalSplitPosition" config:type="int">0</config:config-item><config:config-item config:name="VerticalSplitMode" config:type="short">2</config:config-item><config:config-item config:name="VerticalSplitPosition" config:type="int">1</config:config-item></config:config-item-map-entry></config:config-item-map-named></config:config-item-map-entry></config:config-item-map-indexed></config:config-item-set></office:settings></office:document-settings>"""

    private const val ODS_CONTENT_HEAD = """<?xml version="1.0" encoding="UTF-8"?><office:document-content xmlns:office="urn:oasis:names:tc:opendocument:xmlns:office:1.0" xmlns:text="urn:oasis:names:tc:opendocument:xmlns:text:1.0" xmlns:table="urn:oasis:names:tc:opendocument:xmlns:table:1.0" office:version="1.3"><office:body><office:spreadsheet>"""

    private const val MAIN = "http://schemas.openxmlformats.org/spreadsheetml/2006/main"

    private const val REL = "http://schemas.openxmlformats.org/officeDocument/2006/relationships"

    private const val CONTENT_TYPES = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?><Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types"><Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/><Default Extension="xml" ContentType="application/xml"/><Override PartName="/xl/workbook.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml"/><Override PartName="/xl/worksheets/sheet1.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml"/><Override PartName="/xl/styles.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.styles+xml"/><Override PartName="/xl/sharedStrings.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.sharedStrings+xml"/></Types>"""

    private const val ROOT_RELS = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?><Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships"><Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="xl/workbook.xml"/></Relationships>"""

    private const val WORKBOOK = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?><workbook xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main" xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships"><sheets><sheet name="Data" sheetId="1" r:id="rId1"/></sheets></workbook>"""

    private const val WORKBOOK_RELS = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?><Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships"><Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet" Target="worksheets/sheet1.xml"/><Relationship Id="rId2" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles" Target="styles.xml"/><Relationship Id="rId3" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/sharedStrings" Target="sharedStrings.xml"/></Relationships>"""

    private const val STYLES = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?><styleSheet xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main"><numFmts count="1"><numFmt numFmtId="164" formatCode="yyyy-mm-dd"/></numFmts><fonts count="1"><font><sz val="11"/><name val="Calibri"/></font></fonts><fills count="2"><fill><patternFill patternType="none"/></fill><fill><patternFill patternType="gray125"/></fill></fills><borders count="1"><border><left/><right/><top/><bottom/><diagonal/></border></borders><cellStyleXfs count="1"><xf numFmtId="0" fontId="0" fillId="0" borderId="0"/></cellStyleXfs><cellXfs count="4"><xf numFmtId="0" fontId="0" fillId="0" borderId="0" xfId="0"/><xf numFmtId="164" fontId="0" fillId="0" borderId="0" xfId="0" applyNumberFormat="1"/><xf numFmtId="4" fontId="0" fillId="0" borderId="0" xfId="0" applyNumberFormat="1"/><xf numFmtId="10" fontId="0" fillId="0" borderId="0" xfId="0" applyNumberFormat="1"/></cellXfs></styleSheet>"""

}

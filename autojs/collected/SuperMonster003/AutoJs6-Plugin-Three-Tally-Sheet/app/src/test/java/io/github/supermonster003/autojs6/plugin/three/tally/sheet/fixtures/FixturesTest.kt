package io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import org.apache.poi.EncryptedDocumentException
import org.apache.poi.hssf.record.crypto.Biff8EncryptionKey
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.poifs.crypt.Decryptor
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.ss.usermodel.FormulaError
import org.apache.poi.ss.usermodel.SheetVisibility
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.File
import java.io.InputStream
import java.nio.ByteBuffer
import java.nio.charset.CharacterCodingException
import java.nio.charset.CodingErrorAction
import java.nio.file.Files
import java.util.zip.ZipFile

/**
 * The run time fixture generators of roadmap D43 against the committed samples and against POI reading them back (P0.4).
 * zh-CN: 路线图 D43 的运行时夹具生成器, 与入库样例对照, 并由 POI 读回核对 (P0.4).
 */
class FixturesTest {

    private val workbookFormats = listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)

    @Test
    fun `the csv mirror writes the committed csv and tsv samples byte for byte`() {
        mapOf(
            "sales.csv" to CsvFixtures.delimited(FixtureData.SALES).toByteArray(),
            "sales.tsv" to CsvFixtures.delimited(FixtureData.SALES, CsvFixtures.TAB).toByteArray(),
            "quoted.csv" to CsvFixtures.delimited(FixtureData.NOTES).toByteArray(),
            "irregular.csv" to CsvFixtures.irregular(),
        ).forEach { (name, bytes) ->
            assertArrayEquals(name, committed(name), bytes)
        }
    }

    @Test
    fun `the xlsx mirror holds the data of the committed xlsx samples`() {
        mapOf("minimal.xlsx" to FixtureData.MINIMAL, "multi-sheet.xlsx" to FixtureData.MULTI_SHEET).forEach { (name, sheets) ->
            val expected = XSSFWorkbook(ByteArrayInputStream(committed(name))).use(WorkbookSnapshot::of)
            workbookFormats.forEach { format ->
                val actual = WorkbookSnapshot.roundTrip(format, XlsxFixtures.tables(format, sheets)).use(WorkbookSnapshot::of)
                assertEquals("$name as $format", expected, actual)
            }
        }
        val sales = XSSFWorkbook(ByteArrayInputStream(committed("minimal.xlsx"))).use(WorkbookSnapshot::of).single().second
        assertEquals(listOf("s:Apple", "n:12.0", "n:3.5", "b:true", "d:45000.0"), sales[1])
        assertEquals(listOf("s:Total", "f:SUM(B2:B4)=n:50.0", "f:SUMPRODUCT(B2:B4,C2:C4)=n:111.5"), sales[4])
    }

    @Test
    fun `mixed workbooks keep every cell type`() {
        workbookFormats.forEach { format ->
            WorkbookSnapshot.roundTrip(format, XlsxFixtures.mixed(format)).use { workbook ->
                assertEquals(format, listOf("Hidden", "Types"), workbook.map { it.sheetName })
                assertEquals(format, SheetVisibility.HIDDEN, workbook.getSheetVisibility(0))
                assertEquals(format, 1, workbook.activeSheetIndex)
                val sheet = workbook.getSheet("Types")
                val cells = XlsxFixtures.MIXED_ROWS.indices.associate { r ->
                    sheet.getRow(r).getCell(0).stringCellValue to sheet.getRow(r).getCell(1)
                }
                assertEquals(format, XlsxFixtures.MIXED_ROWS, cells.keys.toList())
                fun snapshot(label: String) = WorkbookSnapshot.cell(cells.getValue(label))
                assertEquals("s:plain text", snapshot("string"))
                assertEquals("n:9.007199254740992E15", snapshot("big"))
                assertEquals(null, snapshot("styled blank"))
                assertEquals(CellType.BLANK, cells.getValue("styled blank").cellType)
                assertEquals("0.00", cells.getValue("styled blank").cellStyle.dataFormatString)
                assertEquals("e:${FormulaError.DIV0.code}", snapshot("error"))
                assertEquals("s:bold and plain", snapshot("rich text"))
                assertTrue(format, cells.getValue("rich text").richStringCellValue.numFormattingRuns() >= 1)
                assertEquals("f:B2*2=n:84.0", snapshot("formula number"))
                assertEquals("f:CONCATENATE(\"a\",\"b\")=s:ab", snapshot("formula string"))
                assertEquals("f:B2>40=b:true", snapshot("formula boolean"))
                assertEquals("f:1/0=e:${FormulaError.DIV0.code}", snapshot("formula error"))
                assertEquals("d:45000.0", snapshot("date"))
                assertEquals("d:45000.5", snapshot("date time"))
                assertEquals("d:0.75", snapshot("time"))
                assertFalse(DateUtil.isCellDateFormatted(cells.getValue("percent")))
                assertEquals("https://github.com/SuperMonster003/AutoJs6", cells.getValue("hyperlink").hyperlink.address)
                assertEquals("a comment", cells.getValue("comment").cellComment.string.string)
                assertEquals("s:橙子 🍊", snapshot("unicode"))
            }
        }
    }

    @Test
    fun `formulas carry cached results only when asked`() {
        workbookFormats.forEach { format ->
            WorkbookSnapshot.roundTrip(format, XlsxFixtures.formulas(format)).use { workbook ->
                assertNotNull(format, workbook.getName("Rate"))
                val results = workbook.getSheet("Formulas").map { WorkbookSnapshot.cell(it.getCell(1))!!.substringAfterLast('=') }
                assertEquals(
                    format,
                    listOf("n:250.0", "n:203.25", "n:101.5", "s:many", "n:200.0", "s:25%", "n:45000.0", "n:28.57", "n:5.0", "b:true", "e:${FormulaError.NA.code}"),
                    results,
                )
            }
        }
        val cached = XlsxFixtures.bytes(XlsxFixtures.formulas(XlsxContract.FORMAT_XLSX, cached = true))
        val uncached = XlsxFixtures.bytes(XlsxFixtures.formulas(XlsxContract.FORMAT_XLSX, cached = false))
        assertEquals(11, Regex("<f>").findAll(WorkbookSnapshot.zipEntryText(uncached, "xl/worksheets/sheet2.xml")!!).count())
        assertEquals(0, Regex("<v>").findAll(WorkbookSnapshot.zipEntryText(uncached, "xl/worksheets/sheet2.xml")!!).count() -
            Regex("<c [^>]*t=\"s\"").findAll(WorkbookSnapshot.zipEntryText(uncached, "xl/worksheets/sheet2.xml")!!).count())
        assertEquals(11, Regex("<f>[^<]*</f><v>").findAll(WorkbookSnapshot.zipEntryText(cached, "xl/worksheets/sheet2.xml")!!).count())
    }

    @Test
    fun `styles merges panes and filters survive a round trip`() {
        workbookFormats.forEach { format ->
            WorkbookSnapshot.roundTrip(format, XlsxFixtures.stylesAndMerges(format)).use { workbook ->
                val sheet = workbook.getSheet("Styles")
                assertEquals(format, XlsxFixtures.MERGED_REGIONS, sheet.mergedRegions.map { it.formatAsString() })
                val pane = sheet.paneInformation
                assertTrue(format, pane.isFreezePane)
                assertEquals(format, 1, pane.verticalSplitLeftColumn.toInt())
                assertEquals(format, 1, pane.horizontalSplitTopRow.toInt())
                assertTrue(format, sheet.isColumnHidden(5))
                assertTrue(format, sheet.getRow(12).zeroHeight)
                assertEquals(format, 20 * 256, sheet.getColumnWidth(0))
                assertEquals(format, 30f, sheet.getRow(0).heightInPoints)
                val title = sheet.getRow(0).getCell(0).cellStyle
                assertTrue(format, workbook.getFontAt(title.fontIndex).bold)
                val formats = (3 until 11).map { sheet.getRow(it).getCell(1).cellStyle.dataFormatString }
                assertTrue(format, formats.containsAll(listOf("0.00", "#,##0", "@")))
            }
        }
        val xml = WorkbookSnapshot.zipEntryText(XlsxFixtures.bytes(XlsxFixtures.stylesAndMerges()), "xl/worksheets/sheet1.xml")!!
        assertTrue(xml.contains("<autoFilter ref=\"A3:C11\""))
    }

    @Test
    fun `conditional formatting and validations survive a round trip`() {
        workbookFormats.forEach { format ->
            WorkbookSnapshot.roundTrip(format, XlsxFixtures.conditionalAndValidation(format)).use { workbook ->
                val sheet = workbook.getSheet("Rules")
                val formatting = sheet.sheetConditionalFormatting
                val colorScale = if (format == XlsxContract.FORMAT_XLS) 0 else 1
                assertEquals(format, 1 + colorScale, formatting.numConditionalFormattings)
                assertEquals(format, 2, formatting.getConditionalFormattingAt(0).numberOfRules)
                assertEquals(format, "A1:A20", formatting.getConditionalFormattingAt(0).formattingRanges.single().formatAsString())
                val validations = sheet.dataValidations
                assertEquals(format, XlsxFixtures.VALIDATIONS, validations.size)
                val list = validations.single { it.regions.cellRangeAddresses.single().formatAsString() == "B1:B20" }
                assertEquals(format, listOf("Yes", "No", "Maybe"), list.validationConstraint.explicitListValues.toList())
            }
        }
    }

    @Test
    fun `encrypted workbooks open only with the password`() {
        val expected = WorkbookSnapshot.roundTrip(XlsxContract.FORMAT_XLSX, XlsxFixtures.minimal()).use(WorkbookSnapshot::of)

        val xlsx = XlsxFixtures.encrypted(XlsxContract.FORMAT_XLSX)
        POIFSFileSystem(ByteArrayInputStream(xlsx)).use { fs ->
            assertTrue(fs.root.hasEntry("EncryptionInfo") && fs.root.hasEntry("EncryptedPackage"))
            val decryptor = Decryptor.getInstance(EncryptionInfo(fs))
            assertFalse(decryptor.verifyPassword("wrong"))
            assertTrue(decryptor.verifyPassword(XlsxFixtures.PASSWORD))
            assertEquals(expected, XSSFWorkbook(decryptor.getDataStream(fs)).use(WorkbookSnapshot::of))
        }
        assertThrows(Exception::class.java) { XSSFWorkbook(ByteArrayInputStream(xlsx)).close() }

        val xls = XlsxFixtures.encrypted(XlsxContract.FORMAT_XLS)
        assertThrows(EncryptedDocumentException::class.java) { HSSFWorkbook(ByteArrayInputStream(xls)).close() }
        withXlsPassword("wrong") { assertThrows(EncryptedDocumentException::class.java) { HSSFWorkbook(ByteArrayInputStream(xls)).close() } }
        withXlsPassword(XlsxFixtures.PASSWORD) {
            assertEquals(expected, HSSFWorkbook(ByteArrayInputStream(xls)).use(WorkbookSnapshot::of))
        }
    }

    @Test
    fun `the big table streams 100000 rows through SXSSF`() {
        val file = File.createTempFile("tally-big-", ".xlsx")
        try {
            val started = System.nanoTime()
            XlsxFixtures.bigTable(file)
            val millis = (System.nanoTime() - started) / 1_000_000
            val rows = ZipFile(file).use { zip ->
                zip.getInputStream(zip.getEntry("xl/worksheets/sheet1.xml")).use { countRows(it) }
            }
            assertEquals(XlsxFixtures.BIG_TABLE_ROWS + 1, rows)
            println("PASS big table: ${rows} rows, ${file.length() / 1024} KiB, ${millis} ms")
        } finally {
            assertTrue(file.delete())
        }
    }

    @Test
    fun `the macro enabled workbook carries its vbaProject bin`() {
        val bytes = XlsxFixtures.xlsm()
        val entries = WorkbookSnapshot.zipEntries(bytes)
        assertTrue(entries.keys.toString(), "xl/vbaProject.bin" in entries)
        POIFSFileSystem(ByteArrayInputStream(entries.getValue("xl/vbaProject.bin"))).close()
        assertTrue(entries.getValue("[Content_Types].xml").toString(Charsets.UTF_8).contains("application/vnd.ms-excel.sheet.macroEnabled.main+xml"))
        XSSFWorkbook(ByteArrayInputStream(bytes)).use { workbook ->
            assertTrue(workbook.isMacroEnabled)
            assertEquals(listOf("Sales"), workbook.map { it.sheetName })
        }
    }

    @Test
    fun `csv fixtures come in every encoding and shape of D43`() {
        val sales = CsvFixtures.delimited(FixtureData.SALES)

        val bom = CsvFixtures.utf8Bom()
        assertArrayEquals(CsvFixtures.UTF8_BOM, bom.copyOf(3))
        assertEquals(sales, String(bom, 3, bom.size - 3, Charsets.UTF_8))

        val gbk = CsvFixtures.gbk()
        assertThrows(CharacterCodingException::class.java) {
            Charsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(gbk))
        }
        assertEquals(CsvFixtures.delimited(CsvFixtures.CHINESE), String(gbk, CsvFixtures.GBK))
        assertTrue(gbk.size >= 150)

        val utf16 = CsvFixtures.utf16le()
        assertArrayEquals(CsvFixtures.UTF16LE_BOM, utf16.copyOf(2))
        assertEquals(CsvFixtures.delimited(FixtureData.SALES, CsvFixtures.TAB), String(utf16, 2, utf16.size - 2, Charsets.UTF_16LE))

        val semicolon = String(CsvFixtures.semicolon(), Charsets.UTF_8).split(CsvFixtures.CRLF)
        assertEquals(listOf("Item;Price;Note", "Apple;3,5;fresh", "Banana;1,25;\"a;b\"", "Orange;4;", ""), semicolon)

        val quoted = String(CsvFixtures.quotedNewlines(), Charsets.UTF_8)
        assertTrue(quoted.contains("multi line,\"first line${CsvFixtures.LF}second line\"${CsvFixtures.CRLF}"))
        assertTrue(quoted.contains("crlf,\"first${CsvFixtures.CRLF}second\"${CsvFixtures.CRLF}"))
        assertTrue(quoted.contains("cr,\"first${CsvFixtures.CR}second\"${CsvFixtures.CRLF}"))
        assertTrue(quoted.contains("quote,\"say \"\"hi\"\"\"${CsvFixtures.CRLF}"))
        assertTrue(quoted.endsWith("quotes only,\"\"\"\"\"\"${CsvFixtures.CRLF}"))

        val irregular = String(CsvFixtures.irregular(), Charsets.UTF_8).split(CsvFixtures.CRLF).dropLast(1)
        assertEquals(listOf(3, 1, 4, 1, 2), irregular.map { it.split(",").size })
        assertEquals("", irregular[3])
    }

    private fun committed(name: String): ByteArray = Files.readAllBytes(RepositoryFiles.path("samples/fixtures/$name"))

    private fun <T> withXlsPassword(password: String, block: () -> T): T {
        Biff8EncryptionKey.setCurrentUserPassword(password)
        try {
            return block()
        } finally {
            Biff8EncryptionKey.setCurrentUserPassword(null)
        }
    }

    /** Counts `<row ` in a streamed worksheet. zh-CN: 统计流式工作表中的 `<row `. */
    private fun countRows(input: InputStream): Int {
        val pattern = "<row ".toByteArray()
        val buffer = ByteArray(1 shl 16)
        var matched = 0
        var count = 0
        while (true) {
            val read = input.read(buffer)
            if (read < 0) return count
            for (i in 0 until read) {
                val byte = buffer[i]
                matched = when {
                    byte == pattern[matched] -> matched + 1
                    byte == pattern[0] -> 1
                    else -> 0
                }
                if (matched == pattern.size) {
                    count++
                    matched = 0
                }
            }
        }
    }

}

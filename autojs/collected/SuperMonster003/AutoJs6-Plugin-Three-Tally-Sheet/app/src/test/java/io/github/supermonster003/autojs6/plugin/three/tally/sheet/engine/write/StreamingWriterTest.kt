package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.nio.charset.Charset
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.zip.ZipFile

/**
 * The streaming writer of roadmap P2.3 (D79): many rows with shared styles, header rules, atomic chunks, formulas,
 * layout, encryption, csv / tsv output and the formats without a writer.
 * zh-CN: 路线图 P2.3 的流式写入器 (D79): 共用样式的大量行, 表头规则, 原子块, 公式, 版式, 加密, csv / tsv 输出, 以及没有写入器的格式.
 */
class StreamingWriterTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private class Written(val bytes: ByteArray, val result: Map<String, Any?>)

    /** Creates a writer whose csv / tsv output is [text]. zh-CN: 创建写入器, 其 csv / tsv 输出为 [text]. */
    private fun writer(text: ByteArrayOutputStream = ByteArrayOutputStream(), vararg entries: Pair<String, Any?>) =
        StreamingWriter.create(options(*entries)) { text }

    private fun finish(writer: StreamingWriter, text: ByteArrayOutputStream? = null): Written {
        val out = ByteArrayOutputStream()
        val result = writer.finish(out, temp.newFolder(), null)
        return Written(text?.toByteArray() ?: out.toByteArray(), result)
    }

    private fun open(bytes: ByteArray, extension: String, mode: String = XlsxContract.MODE_FULL, password: String? = null): Book {
        val file = temp.newFile("written-${++files}.$extension").apply { writeBytes(bytes) }
        return BookOpener.open(file, BookOpener.Request(mode = mode, displayName = file.name, password = password))
    }

    private fun cell(book: Book, ref: String, sheet: Int = 0): CellData? = book.cell(book.sheets[sheet], Ranges.cell(ref, book.limits))

    private fun style(json: String) = CellWriter.choice(json, null)

    private fun epochMillis(value: LocalDateTime) = value.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()

    private fun text(vararg codes: Int) = String(codes.map { it.toChar() }.toCharArray())

    @Suppress("UNCHECKED_CAST")
    private fun sheets(result: Map<String, Any?>) = result["sheets"] as List<Map<String, Any?>>

    private fun assertNumber(expected: Double, cell: CellData?, label: String) {
        assertEquals("$label type", XlsxContract.CELL_TYPE_NUMBER, cell?.type)
        assertEquals("$label value", expected, cell!!.number, 0.0)
    }

    private fun assertText(expected: String, cell: CellData?, label: String) {
        assertEquals("$label type", XlsxContract.CELL_TYPE_STRING, cell?.type)
        assertEquals("$label value", expected, cell!!.string)
    }

    @Test
    fun manyRowsShareTheirStylesAndReadBack() {
        val total = 100_000
        val chunk = 1_000
        val writer = writer()
        writer.addSheet(options(XlsxContract.KEY_NAME to "Rows", XlsxContract.KEY_HEADER_NAMES to listOf("id", "name", "even")))
        val bold = style("""{"font":{"bold":true}}""")
        for (start in 0 until total step chunk) {
            val rows = (start until start + chunk).map { listOf(it.toDouble(), "row $it", it % 2 == 0) }
            assertEquals((start + chunk).toLong(), writer.addRows(rows, bold))
        }
        val written = finish(writer)
        assertEquals("rowCount leaves out the header (D63)", total.toLong(), writer.rowCount)
        assertEquals(total + 1, sheets(written.result)[0]["rows"])
        assertEquals(3, sheets(written.result)[0]["cols"])
        assertEquals(written.bytes.size.toLong(), written.result["sizeBytes"])
        // One bold style serves every cell: the style table does not grow with the rows. SXSSF writes ZIP64 data
        // descriptors (POI default, Zip64Mode.Always), which readers of the central directory take, so ZipFile reads it.
        // zh-CN: 一个粗体样式服务所有单元格: 样式表不随行数增长. SXSSF 写出 ZIP64 数据描述符 (POI 默认 Zip64Mode.Always), 按中央目录
        // 读取的程序都能读取, 因此用 ZipFile 读.
        val file = temp.newFile("styles.xlsx").apply { writeBytes(written.bytes) }
        val styles = ZipFile(file).use { zip -> zip.getInputStream(zip.getEntry("xl/styles.xml")).use { it.readBytes() }.toString(Charsets.UTF_8) }
        val xfs = Regex("""<cellXfs count="(\d+)"""").find(styles)!!.groupValues[1].toInt()
        assertTrue("cell styles $xfs", xfs <= 3)
        open(written.bytes, XlsxContract.FORMAT_XLSX, XlsxContract.MODE_STREAM).use { book ->
            var rows = 0
            var last: CellData? = null
            book.cursor(book.sheets[0], 1).use { cursor ->
                while (true) {
                    val row = cursor.next() ?: break
                    rows++
                    last = row.cells.firstOrNull()
                }
            }
            assertEquals(total + 1, rows)
            assertNumber((total - 1).toDouble(), last, "last id")
            assertText("id", cell(book, "A1"), "header")
        }
    }

    @Test
    fun objectRowsTakeTheKeysOfTheFirstObjectAsHeader() {
        val writer = writer()
        writer.addRows(listOf(mapOf("a" to 1.0, "b" to "x"), mapOf("a" to 2.0)), CellWriter.Choice.NONE)
        // Later chunks keep the names of the first one, whatever the key order. zh-CN: 之后的块沿用第一块的列名, 与键的顺序无关.
        assertEquals(3L, writer.addRows(listOf(mapOf("b" to "y", "a" to 3.0)), CellWriter.Choice.NONE))
        val written = finish(writer)
        assertEquals("Sheet1", sheets(written.result)[0]["name"])
        assertEquals(4, sheets(written.result)[0]["rows"])
        open(written.bytes, XlsxContract.FORMAT_XLSX).use { book ->
            assertText("a", cell(book, "A1"), "A1")
            assertText("b", cell(book, "B1"), "B1")
            assertNumber(2.0, cell(book, "A3"), "A3")
            assertNumber(3.0, cell(book, "A4"), "A4")
            assertText("y", cell(book, "B4"), "B4")
        }
    }

    @Test
    fun headerFalseWritesNoHeaderRowInXlsx() {
        val writer = writer()
        // headerNames only order the columns. zh-CN: headerNames 只决定列序.
        val info = writer.addSheet(options(XlsxContract.KEY_NAME to "Named", XlsxContract.KEY_HEADER to false, XlsxContract.KEY_HEADER_NAMES to listOf("b", "a")))
        assertEquals(0, info["rows"])
        assertEquals(0, info["cols"])
        writer.addRows(listOf(mapOf("a" to 1.0, "b" to "x"), listOf("raw", 2.0)), CellWriter.Choice.NONE)
        // Without headerNames the keys of the first object row order the columns. zh-CN: 没有 headerNames 时由第一个对象行的键定列序.
        writer.addSheet(options(XlsxContract.KEY_NAME to "Keys", XlsxContract.KEY_HEADER to false))
        writer.addRows(listOf(mapOf("p" to 1.0, "q" to 2.0)), CellWriter.Choice.NONE)
        assertEquals("rowCount counts every sheet", 4L, writer.addRows(listOf(mapOf("q" to 4.0, "p" to 3.0)), CellWriter.Choice.NONE))
        // true keeps the header row. zh-CN: true 保留表头行.
        writer.addSheet(options(XlsxContract.KEY_NAME to "Kept", XlsxContract.KEY_HEADER to true))
        writer.addRows(listOf(mapOf("k" to 1.0)), CellWriter.Choice.NONE)
        val written = finish(writer)
        assertEquals(listOf(2, 2, 2), sheets(written.result).map { it["rows"] })
        open(written.bytes, XlsxContract.FORMAT_XLSX).use { book ->
            assertText("x", cell(book, "A1"), "Named!A1")
            assertNumber(1.0, cell(book, "B1"), "Named!B1")
            assertText("raw", cell(book, "A2"), "Named!A2")
            assertNumber(1.0, cell(book, "A1", 1), "Keys!A1")
            assertNumber(3.0, cell(book, "A2", 1), "Keys!A2")
            assertNumber(4.0, cell(book, "B2", 1), "Keys!B2")
            assertText("k", cell(book, "A1", 2), "Kept!A1")
            assertNumber(1.0, cell(book, "A2", 2), "Kept!A2")
        }
    }

    @Test
    fun headerFalseWritesNoHeaderRowInCsvAndTsv() {
        listOf(XlsxContract.FORMAT_CSV to ",", XlsxContract.FORMAT_TSV to "\t").forEach { (format, separator) ->
            val out = ByteArrayOutputStream()
            val named = writer(out, XlsxContract.KEY_FORMAT to format, XlsxContract.KEY_BOM to false)
            named.addSheet(options(XlsxContract.KEY_HEADER to false, XlsxContract.KEY_HEADER_NAMES to listOf("b", "a")))
            named.addRows(listOf(mapOf("a" to 1.0, "b" to "x"), mapOf("a" to 2.0)), CellWriter.Choice.NONE)
            val written = finish(named, out)
            assertEquals(format, "x${separator}1\r\n${separator}2\r\n", written.bytes.toString(Charsets.UTF_8))
            assertEquals(format, 2, sheets(written.result)[0]["rows"])
            val keysOut = ByteArrayOutputStream()
            val keys = writer(keysOut, XlsxContract.KEY_FORMAT to format, XlsxContract.KEY_BOM to false)
            keys.addSheet(options(XlsxContract.KEY_HEADER to false))
            keys.addRows(listOf(mapOf("p" to "1", "q" to "2")), CellWriter.Choice.NONE)
            keys.addRows(listOf(mapOf("q" to "4", "p" to "3")), CellWriter.Choice.NONE)
            assertEquals(format, "1${separator}2\r\n3${separator}4\r\n", finish(keys, keysOut).bytes.toString(Charsets.UTF_8))
        }
    }

    @Test
    fun aFailedChunkLeavesNoRow() {
        val writer = writer()
        writer.addRows(listOf(listOf(1.0), listOf(2.0)), CellWriter.Choice.NONE)
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { writer.addRows(listOf(listOf(3.0), "not a row"), CellWriter.Choice.NONE) }
        expectFailure(XlsxErrorCodes.FORMULA_ERROR) {
            writer.addRows(listOf(listOf(4.0), listOf(mapOf(XlsxContract.FIELD_FORMULA to "SUM(A1:A2"))), CellWriter.Choice.NONE)
        }
        assertEquals(2L, writer.rowCount)
        assertEquals(3L, writer.addRows(listOf(listOf(5.0)), CellWriter.Choice.NONE))
        val written = finish(writer)
        XSSFWorkbook(ByteArrayInputStream(written.bytes)).use { book ->
            assertTrue("no formula was kept, so no recalculation is asked for", !book.forceFormulaRecalculation)
        }
        open(written.bytes, XlsxContract.FORMAT_XLSX).use { book ->
            assertNumber(5.0, cell(book, "A3"), "A3")
            assertEquals(3, book.sheets[0].used?.lastRow)
        }
    }

    @Test
    fun formulasAreKeptAndMarkedForRecalculation() {
        val writer = writer()
        writer.addSheet(options(XlsxContract.KEY_NAME to "Data"))
        writer.addRows(listOf(listOf(1.0), listOf(2.0), listOf(mapOf(XlsxContract.FIELD_FORMULA to "SUM(A1:A2)"))), CellWriter.Choice.NONE)
        writer.addSheet(options(XlsxContract.KEY_NAME to "Sum"))
        writer.addRows(listOf(listOf(mapOf(XlsxContract.FIELD_FORMULA to "Data!A3*2"))), CellWriter.Choice.NONE)
        // A formula string is a string: the writer has no `formulas` flag. zh-CN: 公式字符串就是字符串: 写入器没有 `formulas` 标志.
        writer.addRows(listOf(listOf("=1+1")), CellWriter.Choice.NONE)
        val written = finish(writer)
        assertEquals(listOf("Data", "Sum"), sheets(written.result).map { it["name"] })
        XSSFWorkbook(ByteArrayInputStream(written.bytes)).use { book ->
            assertTrue("force recalculation", book.forceFormulaRecalculation)
            assertEquals("SUM(A1:A2)", book.getSheet("Data").getRow(2).getCell(0).cellFormula)
            assertEquals("Data!A3*2", book.getSheet("Sum").getRow(0).getCell(0).cellFormula)
            assertEquals("=1+1", book.getSheet("Sum").getRow(1).getCell(0).stringCellValue)
        }
    }

    @Test
    fun layoutOptionsApplyToTheSheet() {
        val writer = writer()
        val info = writer.addSheet(
            options(
                XlsxContract.KEY_NAME to "Layout",
                XlsxContract.KEY_HEADER_NAMES to listOf("Name", "Value"),
                XlsxContract.KEY_COLUMN_WIDTHS to """{"A":"auto","B":20}""",
                XlsxContract.KEY_FREEZE to """{"rows":1}""",
                XlsxContract.KEY_AUTO_FILTER to XlsxContract.AUTO_FILTER_USED_RANGE,
            ),
        )
        assertEquals("Layout", info["name"])
        assertEquals(1, info["rows"])
        assertEquals(mapOf("rows" to 1, "cols" to 0), info["freeze"])
        assertEquals(XlsxContract.AUTO_FILTER_USED_RANGE, info["autoFilter"])
        writer.addRows(listOf(listOf("a rather long name in column A", 1.0), listOf("short", 2.0)), CellWriter.Choice.NONE)
        val written = finish(writer)
        XSSFWorkbook(ByteArrayInputStream(written.bytes)).use { book ->
            val sheet = book.getSheet("Layout")
            assertEquals(20 * 256, sheet.getColumnWidth(1))
            assertTrue("auto width ${sheet.getColumnWidth(0)}", sheet.getColumnWidth(0) > 20 * 256)
        }
        open(written.bytes, XlsxContract.FORMAT_XLSX).use { book ->
            val layout = book.layout(book.sheets[0])
            assertEquals("the filter covers the written rows", "A1:B3", layout.autoFilter)
            assertEquals(1, layout.freezeRows)
            assertEquals(0, layout.freezeColumns)
        }
        // An explicit filter range applies at once. zh-CN: 明确的筛选区域立即生效.
        val ranged = writer()
        assertEquals("A1:C1", ranged.addSheet(options(XlsxContract.KEY_AUTO_FILTER to "a1:c1"))["autoFilter"])
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { ranged.addSheet(options(XlsxContract.KEY_COLUMN_WIDTHS to """{"A":256}""")) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { ranged.addSheet(options(XlsxContract.KEY_FREEZE to """{"top":1}""")) }
        ranged.discard()
    }

    @Test
    fun sheetNamesAreChecked() {
        val writer = writer()
        writer.addSheet(options(XlsxContract.KEY_NAME to "Data"))
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { writer.addSheet(options(XlsxContract.KEY_NAME to "data")) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { writer.addSheet(options(XlsxContract.KEY_NAME to "a/b")) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { writer.addSheet(options(XlsxContract.KEY_NAME to "x".repeat(32))) }
        assertEquals("Sheet1", writer.addSheet(options())["name"])
        assertEquals("index is 1-based", 3, writer.addSheet(options(XlsxContract.KEY_NAME to "Third"))["index"])
        assertEquals(listOf("Data", "Sheet1", "Third"), sheets(finish(writer).result).map { it["name"] })
    }

    @Test
    fun anEncryptedWorkbookOpensWithItsPassword() {
        val writer = writer(entries = arrayOf(XlsxContract.KEY_PASSWORD to "secret"))
        writer.addRows(listOf(listOf("hidden", 7.0)), CellWriter.Choice.NONE)
        val written = finish(writer)
        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(written.bytes, XlsxContract.FORMAT_XLSX) }
        open(written.bytes, XlsxContract.FORMAT_XLSX, password = "secret").use { book ->
            assertText("hidden", cell(book, "A1"), "A1")
            assertNumber(7.0, cell(book, "B1"), "B1")
        }
        // An empty password is no password. zh-CN: 空密码等于没有密码.
        val plain = writer(entries = arrayOf(XlsxContract.KEY_PASSWORD to ""))
        plain.addRows(listOf(listOf(1.0)), CellWriter.Choice.NONE)
        open(finish(plain).bytes, XlsxContract.FORMAT_XLSX).use { assertNumber(1.0, cell(it, "A1"), "A1") }
    }

    @Test
    fun csvIsWrittenAsRowsArrive() {
        val gbk = Charset.forName("GBK")
        val name = text(0x540D, 0x79F0)
        val value = text(0x7532)
        val out = ByteArrayOutputStream()
        val writer = writer(out, XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_CSV, XlsxContract.KEY_ENCODING to "GBK", XlsxContract.KEY_DELIMITER to ";")
        assertEquals(false, writer.workbook)
        writer.addSheet(options(XlsxContract.KEY_HEADER_NAMES to listOf(name, "n")))
        assertEquals(0L, writer.addRows(emptyList(), CellWriter.Choice.NONE))
        val moment = LocalDateTime.of(2024, 3, 15, 10, 30, 0)
        writer.addRows(
            listOf(
                listOf(value, 1.5, true),
                mapOf("n" to 2.0, name to "a;b"),
                listOf(RowDate(epochMillis(moment).toDouble()), mapOf(XlsxContract.FIELD_VALUE to 3.0, XlsxContract.FIELD_FORMULA to "1+2")),
                null,
            ),
            style("""{"font":{"bold":true}}"""),
        )
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { writer.addRows(listOf(listOf("kept out"), listOf(listOf(1.0))), CellWriter.Choice.NONE) }
        val written = finish(writer, out)
        assertEquals("$name;n\r\n$value;1.5;TRUE\r\n\"a;b\";2\r\n2024-03-15 10:30:00;3\r\n\r\n", written.bytes.toString(gbk))
        assertEquals(4L, writer.rowCount)
        assertEquals(written.bytes.size.toLong(), written.result["sizeBytes"])
        @Suppress("UNCHECKED_CAST")
        val warnings = written.result["warnings"] as List<String>
        assertEquals(2, warnings.size)
        assertTrue(warnings.toString(), warnings.any { "styles" in it } && warnings.any { "formulas" in it })
        expectFailure(XlsxErrorCodes.SESSION_CLOSED) { writer.addRows(listOf(listOf(1.0)), CellWriter.Choice.NONE) }
    }

    @Test
    fun tsvHasOneSheetWithoutLayout() {
        val out = ByteArrayOutputStream()
        val writer = writer(out, XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_TSV)
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { writer.addSheet(options(XlsxContract.KEY_FREEZE to """{"rows":1}""")) }
        writer.addSheet(options(XlsxContract.KEY_NAME to "Only"))
        expectFailure(XlsxErrorCodes.UNSUPPORTED) { writer.addSheet(options(XlsxContract.KEY_NAME to "Second")) }
        writer.addRows(listOf(listOf("a", "b c")), CellWriter.Choice.NONE)
        val written = finish(writer, out)
        assertEquals("Only", sheets(written.result)[0]["name"])
        assertArrayEquals(byteArrayOf(0xEF.toByte(), 0xBB.toByte(), 0xBF.toByte()), written.bytes.copyOf(3))
        assertEquals("a\tb c\r\n", written.bytes.copyOfRange(3, written.bytes.size).toString(Charsets.UTF_8))
    }

    @Test
    fun formatsWithoutAStreamingWriter() {
        expectFailure(XlsxErrorCodes.UNSUPPORTED_FORMAT) { writer(entries = arrayOf(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLS)) }
        expectFailure(XlsxErrorCodes.UNSUPPORTED) { writer(entries = arrayOf(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLSM)) }
        expectFailure(XlsxErrorCodes.UNSUPPORTED) {
            writer(entries = arrayOf(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_CSV, XlsxContract.KEY_PASSWORD to "secret"))
        }
    }

    /** What a [RowProgress] received. zh-CN: [RowProgress] 收到的内容. */
    private class Recorded : RowProgress {
        var total = -1L
        val rows = ArrayList<Long>()
        override fun total(rows: Long) {
            total = rows
        }

        override fun rows(done: Long) {
            rows += done
        }
    }

    /** Roadmap appendix D Q43 (a), D120. zh-CN: 路线图附录 D Q43 (a), D120. */
    @Test
    fun closingCountsTheRowsOfEverySheetAsTheyGoIntoThePackage() {
        for (password in listOf(null, "secret")) {
            val writer = writer(entries = arrayOf(XlsxContract.KEY_PASSWORD to password))
            writer.addSheet(options(XlsxContract.KEY_NAME to "First", XlsxContract.KEY_HEADER_NAMES to listOf("id", "note")))
            writer.addRows((1..2_500).map { listOf(it.toDouble(), "<row $it> & <rows/>") }, CellWriter.Choice.NONE)
            writer.addSheet(options(XlsxContract.KEY_NAME to "Second"))
            writer.addRows((1..1_500).map { listOf("<row>", it.toDouble()) }, CellWriter.Choice.NONE)
            val progress = Recorded()
            val result = writer.finish(ByteArrayOutputStream(), temp.newFolder(), null, progress)
            assertEquals("$password", listOf(2_501, 1_500), sheets(result).map { it["rows"] })
            assertEquals("$password", 4_001L, progress.total)
            assertEquals("$password: one count per row", (1L..4_001L).toList(), progress.rows)
        }
        val out = ByteArrayOutputStream()
        val csv = writer(out, XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_CSV)
        csv.addRows(listOf(listOf("a"), listOf("b")), CellWriter.Choice.NONE)
        val progress = Recorded()
        csv.finish(ByteArrayOutputStream(), temp.newFolder(), null, progress)
        assertEquals(2L, progress.total)
        assertEquals(listOf(2L), progress.rows)
    }

    @Test
    fun theRowCounterFindsRowElementsAcrossReads() {
        val xml = """<sheetData><row r="1"><c t="inlineStr"><is><t>&lt;row r="9"&gt;</t></is></c></row><row r="2"/><rows/><row>""" +
            """<c/></row><<row r="4"></row><rowBreaks/></sheetData>"""
        val bytes = xml.toByteArray(Charsets.UTF_8)
        for (step in listOf(1, 2, 3, 5, 7, bytes.size)) {
            var rows = 0
            StreamingWriter.RowCounter(ByteArrayInputStream(bytes)) { rows++ }.use { input ->
                val buffer = ByteArray(step)
                while (input.read(buffer, 0, step) >= 0) Unit
            }
            assertEquals("reads of $step bytes", 4, rows)
        }
        var single = 0
        StreamingWriter.RowCounter(ByteArrayInputStream(bytes)) { single++ }.use { input -> while (input.read() >= 0) Unit }
        assertEquals(4, single)
    }

    @Test
    fun aDiscardedWriterIsClosed() {
        val writer = writer()
        writer.addRows(listOf(listOf(1.0)), CellWriter.Choice.NONE)
        writer.discard()
        writer.discard()
        expectFailure(XlsxErrorCodes.SESSION_CLOSED) { writer.addRows(listOf(listOf(2.0)), CellWriter.Choice.NONE) }
        expectFailure(XlsxErrorCodes.SESSION_CLOSED) { writer.finish(ByteArrayOutputStream(), temp.newFolder(), null) }
        val finished = writer()
        finish(finished)
        expectFailure(XlsxErrorCodes.SESSION_CLOSED) { finished.addSheet(options()) }
    }

}

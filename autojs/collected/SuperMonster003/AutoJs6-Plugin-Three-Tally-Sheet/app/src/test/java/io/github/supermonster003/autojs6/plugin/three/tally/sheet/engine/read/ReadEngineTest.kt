package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellDates
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.CsvFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.FixtureData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.XlsxFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.hssf.record.DateWindow1904Record
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.nio.charset.StandardCharsets
import java.time.LocalDate
import java.time.ZoneId

/**
 * The reading side of roadmap P2.2 on runtime fixtures, for xlsx and xls in `full` and `stream` mode and for csv: every
 * value type, cached formula results, 1900 / 1904 dates, error cells, header mapping, range clipping, paging and the
 * full-load ceiling, `getCell` and `find`.
 * zh-CN: 路线图 P2.2 的读取一侧, 使用运行时夹具, 覆盖 xlsx 与 xls 的 `full` 与 `stream` 模式以及 csv: 每种值类型, 公式缓存结果,
 * 1900 / 1904 日期, 错误单元格, 表头映射, 范围裁剪, 分页与整载上限, `getCell` 与 `find`.
 */
class ReadEngineTest {

    @get:Rule
    val temp = TemporaryFolder()

    private data class Case(val format: String, val mode: String) {
        override fun toString() = "$format/$mode"
    }

    private val cases = listOf(
        Case(XlsxContract.FORMAT_XLSX, XlsxContract.MODE_FULL),
        Case(XlsxContract.FORMAT_XLSX, XlsxContract.MODE_STREAM),
        Case(XlsxContract.FORMAT_XLS, XlsxContract.MODE_FULL),
        Case(XlsxContract.FORMAT_XLS, XlsxContract.MODE_STREAM),
    )

    private var files = 0

    private fun file(bytes: ByteArray, extension: String) = temp.newFile("book-${++files}.$extension").apply { writeBytes(bytes) }

    private fun open(bytes: ByteArray, case: Case, maxCells: Long = XlsxContract.MAX_CELLS_FULL_LOAD): Book {
        val file = file(bytes, case.format)
        return BookOpener.open(file, BookOpener.Request(mode = case.mode, displayName = file.name, maxCells = maxCells))
    }

    private fun open(workbook: (String) -> Workbook, case: Case) = open(XlsxFixtures.bytes(workbook(case.format)), case)

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun request(book: Book, vararg entries: Pair<String, Any?>) = ReadRequest.of(options(*entries), book.limits)

    private fun page(book: Book, vararg entries: Pair<String, Any?>): RowPages.Page = RowPages().use { it.read(book, request(book, *entries)) }

    private fun rows(book: Book, vararg entries: Pair<String, Any?>): List<Any?> = RowJson.decode(page(book, *entries).chunk.bytes)

    /** Decodes one JSON document of `getCell`. zh-CN: 解码 `getCell` 的一个 JSON 文档. */
    private fun json(text: String): Any? = RowJson.decode("[$text]".toByteArray(StandardCharsets.UTF_8))[0]

    private fun date(serial: Double, date1904: Boolean = false) = RowDate(CellDates.serialToEpochMillis(serial, date1904)!!.toDouble())

    private fun midnight(date: LocalDate) = RowDate(date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli().toDouble())

    @Test
    fun `every value type reads alike in xlsx and xls, full and stream`() {
        val expected = linkedMapOf(
            "string" to "plain text",
            "integer" to 42.0,
            "negative" to -7.25,
            "big" to 9_007_199_254_740_992.0,
            "true" to true,
            "false" to false,
            "styled blank" to null,
            "error" to "#DIV/0!",
            "rich text" to "bold and plain",
            "formula number" to 84.0,
            "formula string" to "ab",
            "formula boolean" to true,
            "formula error" to "#DIV/0!",
            "date" to date(45_000.0),
            "date time" to date(45_000.5),
            "time" to date(0.75),
            "percent" to 0.25,
            "hyperlink" to "AutoJs6",
            "comment" to "noted",
            "unicode" to "橙子 🍊",
        )
        assertEquals(XlsxFixtures.MIXED_ROWS, expected.keys.toList())
        for (case in cases) {
            open(XlsxFixtures::mixed, case).use { book ->
                assertEquals("$case", case.mode, book.mode)
                assertEquals("$case", listOf("Hidden", "Types"), book.sheets.map { it.name })
                assertEquals("$case", listOf(true, false), book.sheets.map { it.hidden })
                val rows = rows(book).map { it as List<*> }
                assertEquals("$case: the first visible sheet", expected.keys.toList(), rows.map { it[0] })
                assertTrue("$case: two columns", rows.all { it.size == 2 })
                expected.forEach { (label, value) -> assertEquals("$case: $label", value, rows.first { it[0] == label }[1]) }

                val texts = rows(book, XlsxContract.KEY_FORMATTED to true).associate { (it as List<*>)[0] to it[1] }
                assertEquals("$case", "42", texts["integer"])
                assertEquals("$case", "25%", texts["percent"])
                assertEquals("$case", "TRUE", texts["true"])
                assertEquals("$case", "2023-03-15", texts["date"])
                assertEquals("$case", "18:00", texts["time"])
                assertEquals("$case", "84", texts["formula number"])
                assertNull("$case: a blank cell has no text", texts["styled blank"])

                val details = rows(book, XlsxContract.KEY_CELLS to true).associate { row ->
                    @Suppress("UNCHECKED_CAST")
                    val cells = row as List<Map<String, Any?>>
                    cells[0][XlsxContract.FIELD_VALUE] to cells[1]
                }
                fun detail(label: String) = details.getValue(label)
                assertEquals("$case", XlsxContract.CELL_TYPE_NUMBER, detail("formula number")[XlsxContract.FIELD_TYPE])
                assertEquals("$case", "B2*2", detail("formula number")[XlsxContract.FIELD_FORMULA])
                assertEquals("$case", "B10", detail("formula number")[XlsxContract.FIELD_REF])
                assertEquals("$case", XlsxContract.CELL_TYPE_STRING, detail("formula string")[XlsxContract.FIELD_TYPE])
                assertEquals("$case", XlsxContract.CELL_TYPE_BOOLEAN, detail("formula boolean")[XlsxContract.FIELD_TYPE])
                assertEquals("$case", XlsxContract.CELL_TYPE_ERROR, detail("formula error")[XlsxContract.FIELD_TYPE])
                assertEquals("$case", XlsxContract.CELL_TYPE_ERROR, detail("error")[XlsxContract.FIELD_TYPE])
                assertEquals("$case", XlsxContract.CELL_TYPE_DATE, detail("date")[XlsxContract.FIELD_TYPE])
                assertEquals("$case", XlsxContract.CELL_TYPE_BLANK, detail("styled blank")[XlsxContract.FIELD_TYPE])
                assertFalse("$case: a plain cell has no formula", detail("integer").containsKey(XlsxContract.FIELD_FORMULA))
            }
        }
    }

    @Test
    fun `formulas answer their cached results and keep their text`() {
        val expected = linkedMapOf(
            "Inputs!B2*(1+Rate)" to 250.0,
            "SUM(Inputs!B1:B3)" to 203.25,
            "AVERAGE(Inputs!B2:B3)" to 101.5,
            "IF(Inputs!B3>2,\"many\",\"few\")" to "many",
            "VLOOKUP(\"Base\",Inputs!A1:B3,2,FALSE)" to 200.0,
            "TEXT(Inputs!B1,\"0%\")" to "25%",
            "DATE(2023,3,15)" to 45_000.0,
            "ROUND(Inputs!B2/7,2)" to 28.57,
            "LEN(\"tally\")" to 5.0,
            "Inputs!B3=3" to true,
            "NA()" to "#N/A",
        )
        for (case in cases) {
            open({ format -> XlsxFixtures.formulas(format) }, case).use { book ->
                val rows = rows(book, XlsxContract.KEY_SHEET to "Formulas").map { it as List<*> }
                assertEquals("$case", expected.keys.toList(), rows.map { it[0] })
                expected.forEach { (formula, value) -> assertEquals("$case: $formula", value, rows.first { it[0] == formula }[1]) }
                @Suppress("UNCHECKED_CAST")
                val details = rows(book, XlsxContract.KEY_SHEET to "Formulas", XlsxContract.KEY_CELLS to true).map { it as List<Map<String, Any?>> }
                details.forEach { row ->
                    assertEquals("$case: the formula text", row[0][XlsxContract.FIELD_VALUE], row[1][XlsxContract.FIELD_FORMULA])
                }
            }
        }
    }

    @Test
    fun `a formula without a cached result reads as a blank cell that keeps its formula`() {
        for (mode in listOf(XlsxContract.MODE_FULL, XlsxContract.MODE_STREAM)) {
            val case = Case(XlsxContract.FORMAT_XLSX, mode)
            open({ format -> XlsxFixtures.formulas(format, cached = false) }, case).use { book ->
                @Suppress("UNCHECKED_CAST")
                val details = rows(book, XlsxContract.KEY_SHEET to "Formulas", XlsxContract.KEY_CELLS to true).map { it as List<Map<String, Any?>> }
                assertEquals("$case", 11, details.size)
                details.forEach { row ->
                    assertNull("$case", row[1][XlsxContract.FIELD_VALUE])
                    assertEquals("$case", XlsxContract.CELL_TYPE_BLANK, row[1][XlsxContract.FIELD_TYPE])
                    assertEquals("$case", row[0][XlsxContract.FIELD_VALUE], row[1][XlsxContract.FIELD_FORMULA])
                }
            }
        }
    }

    private fun datedWorkbook(format: String, date1904: Boolean): Workbook = XlsxFixtures.newWorkbook(format).also { workbook ->
        val style = workbook.createCellStyle().apply { dataFormat = FixtureData.DATE_FORMAT_INDEX }
        val sheet = workbook.createSheet("Dates")
        listOf(45_000.0, 45_000.25, 1.0).forEachIndexed { r, serial ->
            sheet.createRow(r).createCell(0).apply { setCellValue(serial); cellStyle = style }
        }
        if (date1904) {
            when (workbook) {
                is XSSFWorkbook -> workbook.ctWorkbook.let { (it.workbookPr ?: it.addNewWorkbookPr()).date1904 = true }
                is HSSFWorkbook -> (workbook.internalWorkbook.findFirstRecordBySid(DateWindow1904Record.sid) as DateWindow1904Record).windowing = 1
            }
        }
    }

    @Test
    fun `dates follow the 1900 and the 1904 date systems`() {
        for (case in cases) {
            for (date1904 in listOf(false, true)) {
                open(XlsxFixtures.bytes(datedWorkbook(case.format, date1904)), case).use { book ->
                    val label = "$case 1904=$date1904"
                    assertEquals(label, date1904, book.date1904)
                    assertEquals(label, if (date1904) 1904 else 1900, book.info()["dateSystem"])
                    val values = rows(book).map { (it as List<*>).single() }
                    assertEquals(label, listOf(45_000.0, 45_000.25, 1.0).map { date(it, date1904) }, values)
                    val first = if (date1904) LocalDate.of(2027, 3, 16) else LocalDate.of(2023, 3, 15)
                    assertEquals(label, midnight(first), values[0])
                    val day1 = if (date1904) LocalDate.of(1904, 1, 2) else LocalDate.of(1900, 1, 1)
                    assertEquals(label, midnight(day1), values[2])
                }
            }
        }
    }

    @Test
    fun `header rows map to object keys and range options clip the frame`() {
        val sales = listOf(
            listOf("Apple", 12.0, 3.5, true, date(45_000.0)),
            listOf("Banana", 30.0, 1.25, false, date(45_001.0)),
            listOf("橙子", 8.0, 4.0, true, date(45_002.0)),
            listOf("Total", 50.0, 111.5, null, null),
        )
        val keys = listOf("Item", "Quantity", "Price", "Paid", "Date")
        for (case in cases) {
            open({ format -> XlsxFixtures.minimal(format) }, case).use { book ->
                val objects = page(book, XlsxContract.KEY_HEADER to true)
                assertEquals("$case", 2, objects.rowStart)
                assertEquals("$case", sales.map { keys.zip(it).toMap() }, RowJson.decode(objects.chunk.bytes))
                assertEquals("$case: object rows keep the column order", keys, (RowJson.decode(objects.chunk.bytes)[0] as Map<*, *>).keys.toList())

                val named = rows(book, XlsxContract.KEY_HEADER_NAMES to listOf("name", null, "name"), XlsxContract.KEY_RANGE to "A2:C3")
                assertEquals(
                    "$case: headerNames name the columns of a headerless range",
                    listOf(
                        mapOf("name" to "Apple", "__EMPTY_1" to 12.0, "name_2" to 3.5),
                        mapOf("name" to "Banana", "__EMPTY_1" to 30.0, "name_2" to 1.25),
                    ),
                    named,
                )

                assertEquals("$case", listOf(listOf(12.0, 3.5), listOf(30.0, 1.25)), rows(book, XlsxContract.KEY_RANGE to "B2:C3"))
                val beyond = page(book, XlsxContract.KEY_RANGE to "D4:G6")
                assertEquals("$case: blank rows after the last value are not sent", 4, beyond.rowStart)
                assertEquals("$case", listOf(listOf(true, date(45_002.0), null, null)), RowJson.decode(beyond.chunk.bytes))
                assertEquals("$case: whole rows keep the used columns", listOf(sales[1], sales[2]), rows(book, XlsxContract.KEY_RANGE to "3:4"))
                val outside = page(book, XlsxContract.KEY_RANGE to "H10:J12")
                assertEquals("$case", 0, outside.chunk.rowCount)
                assertFalse("$case", outside.hasMore)

                val limited = page(book, XlsxContract.KEY_LIMIT to 2)
                assertEquals("$case", 2, limited.chunk.rowCount)
                assertFalse("$case: reaching the limit answers hasMore false", limited.hasMore)
                assertEquals("$case", 3, limited.nextRow)
                val from = page(book, XlsxContract.KEY_FROM to 3, XlsxContract.KEY_TO to 4)
                assertEquals("$case", 3, from.rowStart)
                assertEquals("$case", listOf(sales[1], sales[2]), RowJson.decode(from.chunk.bytes))
                assertEquals("$case", 0, page(book, XlsxContract.KEY_LIMIT to 0).chunk.rowCount)

                expectFailure(XlsxErrorCodes.SHEET_NOT_FOUND) { rows(book, XlsxContract.KEY_SHEET to "Missing") }
                expectFailure(XlsxErrorCodes.SHEET_NOT_FOUND) { rows(book, XlsxContract.KEY_SHEET_INDEX to 2) }
                expectFailure(XlsxErrorCodes.RANGE_INVALID) { rows(book, XlsxContract.KEY_RANGE to "A0:B2") }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { rows(book, XlsxContract.KEY_CELLS to true, XlsxContract.KEY_FORMATTED to true) }
            }
        }
    }

    @Test
    fun `pages stop at the row budget and continue from nextRow`() {
        val table = listOf("Long" to (1..2_500).map { listOf<Any?>(it) })
        for (case in cases) {
            open({ format -> XlsxFixtures.tables(format, table) }, case).use { book ->
                RowPages().use { pages ->
                    var from: Int? = null
                    val counts = ArrayList<Int>()
                    val values = ArrayList<Any?>()
                    while (true) {
                        val page = pages.read(book, request(book, *listOfNotNull(from?.let { XlsxContract.KEY_FROM to it }).toTypedArray()))
                        counts += page.chunk.rowCount
                        values.addAll(RowJson.decode(page.chunk.bytes).map { (it as List<*>).single() })
                        if (!page.hasMore) break
                        from = page.nextRow
                    }
                    assertEquals("$case", listOf(XlsxContract.ROW_CHUNK_ROWS, XlsxContract.ROW_CHUNK_ROWS, 500), counts)
                    assertEquals("$case", (1..2_500).map { it.toDouble() }, values)
                }
                RowPages().use { pages ->
                    // The host lowers limit by the rows it already holds (host contract "Row Chunks").
                    // zh-CN: 宿主按已收到的行数减少 limit (宿主契约 "Row Chunks").
                    val first = pages.read(book, request(book, XlsxContract.KEY_LIMIT to 1_500))
                    assertEquals("$case", XlsxContract.ROW_CHUNK_ROWS, first.chunk.rowCount)
                    assertTrue("$case", first.hasMore)
                    val second = pages.read(book, request(book, XlsxContract.KEY_LIMIT to 500, XlsxContract.KEY_FROM to first.nextRow))
                    assertEquals("$case", 1_001, second.rowStart)
                    assertEquals("$case", 500, second.chunk.rowCount)
                    assertFalse("$case", second.hasMore)
                    assertEquals("$case", 1_501, second.nextRow)
                }
            }
        }
    }

    @Test
    fun `a chunk closes before the row that would pass ROW_CHUNK_BYTES`() {
        val wide = "x".repeat(1_024)
        val table = listOf("Wide" to (1..600).map { listOf<Any?>(it, wide) })
        for (case in cases) {
            open({ format -> XlsxFixtures.tables(format, table) }, case).use { book ->
                val page = page(book)
                assertTrue("$case", page.chunk.bytes.size <= XlsxContract.ROW_CHUNK_BYTES)
                assertTrue("$case", page.chunk.rowCount in 400 until 600)
                assertTrue("$case", page.hasMore)
                assertEquals("$case", page.chunk.lastRow + 1, page.nextRow)
            }
        }
    }

    @Test
    fun `a full load beyond the cell ceiling fails while auto falls back to streaming`() {
        val bytes = XlsxFixtures.bytes(XlsxFixtures.multiSheet())
        val file = file(bytes, XlsxContract.FORMAT_XLSX)
        val failure = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) {
            BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, maxCells = 20))
        }
        assertTrue(failure.detail.orEmpty().contains("stream"))
        BookOpener.open(file, BookOpener.Request(maxCells = 20)).use { assertEquals(XlsxContract.MODE_STREAM, it.mode) }
        BookOpener.open(file, BookOpener.Request()).use { assertEquals(XlsxContract.MODE_FULL, it.mode) }
        val xls = file(XlsxFixtures.bytes(XlsxFixtures.multiSheet(XlsxContract.FORMAT_XLS)), XlsxContract.FORMAT_XLS)
        expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { BookOpener.open(xls, BookOpener.Request(mode = XlsxContract.MODE_FULL, maxCells = 20)) }
        BookOpener.open(xls, BookOpener.Request(maxCells = 20)).use { assertEquals(XlsxContract.MODE_STREAM, it.mode) }
        val csv = file(CsvFixtures.utf8Bom(), XlsxContract.FORMAT_CSV)
        expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { BookOpener.open(csv, BookOpener.Request(mode = XlsxContract.MODE_FULL, maxCells = 20)) }
        BookOpener.open(csv, BookOpener.Request(maxCells = 20)).use { assertEquals(XlsxContract.MODE_STREAM, it.mode) }
    }

    @Test
    fun `info and sheetInfo describe the sheets, merges and frozen panes`() {
        for (case in cases) {
            open({ format -> XlsxFixtures.multiSheet(format) }, case).use { book ->
                val info = book.info()
                assertEquals("$case", case.format, info["format"])
                assertEquals("$case", case.mode, info["mode"])
                @Suppress("UNCHECKED_CAST")
                val sheets = info["sheets"] as List<Map<String, Any?>>
                assertEquals("$case", listOf("Sales", "Notes", "Numbers"), sheets.map { it["name"] })
                assertEquals("$case", listOf("A1:E5", "A1:B4", "A1:B21"), sheets.map { it["dimension"] })
                assertEquals("$case", listOf(5, 4, 21), sheets.map { it["rows"] })
            }
            open({ format -> XlsxFixtures.stylesAndMerges(format) }, case).use { book ->
                val sheetInfo = book.sheetInfo(book.resolve(SheetSelector.FirstVisible))
                assertEquals("$case", XlsxFixtures.MERGED_REGIONS, sheetInfo["merges"])
                assertEquals("$case", mapOf("rows" to 1, "cols" to 1), sheetInfo["freeze"])
                val cell = json(CellQueries.cell(book, options(XlsxContract.KEY_REF to "A1", XlsxContract.KEY_CELLS to true))) as Map<*, *>
                assertEquals("$case", "A1:E1", cell[XlsxContract.FIELD_MERGED])
            }
        }
    }

    @Test
    fun `getCell answers the value, the text or the detail of one cell`() {
        for (case in cases) {
            open({ format -> XlsxFixtures.minimal(format) }, case).use { book ->
                assertEquals("$case", "12", CellQueries.cell(book, options(XlsxContract.KEY_REF to "B2")))
                assertEquals("$case", "\"Banana\"", CellQueries.cell(book, options(XlsxContract.KEY_ROW to 3, XlsxContract.KEY_COL to 1)))
                assertEquals("$case", "null", CellQueries.cell(book, options(XlsxContract.KEY_REF to "Z99")))
                assertEquals("$case", "\"TRUE\"", CellQueries.cell(book, options(XlsxContract.KEY_REF to "D2", XlsxContract.KEY_FORMATTED to true)))
                val total = json(CellQueries.cell(book, options(XlsxContract.KEY_REF to "B5", XlsxContract.KEY_CELLS to true))) as Map<*, *>
                assertEquals("$case", 50.0, total[XlsxContract.FIELD_VALUE])
                assertEquals("$case", "SUM(B2:B4)", total[XlsxContract.FIELD_FORMULA])
                assertEquals("$case", "B5", total[XlsxContract.FIELD_REF])
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { CellQueries.cell(book, options()) }
                expectFailure(XlsxErrorCodes.RANGE_INVALID) { CellQueries.cell(book, options(XlsxContract.KEY_ROW to 1, XlsxContract.KEY_COL to 0)) }
            }
        }
    }

    @Test
    fun `find matches displayed text in row-major order with offset, limit and regex`() {
        fun refs(found: CellQueries.Found) = RowJson.decode(found.results.toByteArray(StandardCharsets.UTF_8)).map { (it as Map<*, *>)["ref"] }
        for (case in cases) {
            open({ format -> XlsxFixtures.minimal(format) }, case).use { book ->
                assertEquals("$case", listOf("B1", "A3"), refs(CellQueries.find(book, options(XlsxContract.KEY_KEYWORD to "AN"))))
                assertEquals("$case", emptyList<Any?>(), refs(CellQueries.find(book, options(XlsxContract.KEY_KEYWORD to "AN", XlsxContract.KEY_CASE_SENSITIVE to true))))
                val regex = CellQueries.find(book, options(XlsxContract.KEY_KEYWORD to "^[0-9]+$", XlsxContract.KEY_REGEX to true))
                assertEquals("$case", listOf("B2", "B3", "B4", "C4", "B5"), refs(regex))
                assertFalse("$case", regex.hasMore)
                val paged = CellQueries.find(
                    book,
                    options(XlsxContract.KEY_KEYWORD to "^[0-9]+$", XlsxContract.KEY_REGEX to true, XlsxContract.KEY_OFFSET to 1, XlsxContract.KEY_LIMIT to 2),
                )
                assertEquals("$case", listOf("B3", "B4"), refs(paged))
                assertTrue("$case", paged.hasMore)
                assertEquals("$case", listOf("A2", "A3", "A5"), refs(CellQueries.find(book, options(XlsxContract.KEY_KEYWORD to "a", XlsxContract.KEY_RANGE to "A1:A5"))))
                val first = RowJson.decode(CellQueries.find(book, options(XlsxContract.KEY_KEYWORD to "apple")).results.toByteArray(StandardCharsets.UTF_8)).single()
                assertEquals("$case", mapOf("sheet" to "Sales", "ref" to "A2", "row" to 2.0, "col" to 1.0, "text" to "Apple"), first)
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { CellQueries.find(book, options(XlsxContract.KEY_KEYWORD to "(", XlsxContract.KEY_REGEX to true)) }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { CellQueries.find(book, options(XlsxContract.KEY_KEYWORD to "")) }
            }
        }
    }

    @Test
    fun `csv rows are rectangular once measured and ragged while streaming`() {
        val bytes = CsvFixtures.irregular()
        val full = BookOpener.open(file(bytes, XlsxContract.FORMAT_CSV), BookOpener.Request(mode = XlsxContract.MODE_FULL))
        full.use { book ->
            assertEquals(XlsxContract.MODE_FULL, book.mode)
            assertEquals(
                listOf(listOf("a", "b", "c", null), listOf(1.0, null, null, null), listOf(2.0, 3.0, 4.0, 5.0), listOf(null, null, null, null), listOf("x", "y", null, null)),
                rows(book),
            )
            assertEquals(
                listOf(
                    mapOf("a" to 1.0, "b" to null, "c" to null, "__EMPTY_1" to null),
                    mapOf("a" to 2.0, "b" to 3.0, "c" to 4.0, "__EMPTY_1" to 5.0),
                    mapOf("a" to "x", "b" to "y", "c" to null, "__EMPTY_1" to null),
                ),
                rows(book, XlsxContract.KEY_HEADER to true),
            )
            assertEquals(listOf(listOf("1")), rows(book, XlsxContract.KEY_RANGE to "A2:A2", XlsxContract.KEY_PARSE_NUMBERS to false))
        }
        val stream = BookOpener.open(file(bytes, XlsxContract.FORMAT_CSV), BookOpener.Request(mode = XlsxContract.MODE_STREAM))
        stream.use { book ->
            assertEquals(XlsxContract.MODE_STREAM, book.mode)
            assertEquals(
                "a streamed csv keeps the width of each row (roadmap D70)",
                listOf(listOf("a", "b", "c"), listOf(1.0), listOf(2.0, 3.0, 4.0, 5.0), emptyList<Any?>(), listOf("x", "y")),
                rows(book),
            )
            assertEquals(
                listOf(
                    mapOf("a" to 1.0, "b" to null, "c" to null),
                    mapOf("a" to 2.0, "b" to 3.0, "c" to 4.0, "__EMPTY_1" to 5.0),
                    mapOf("a" to "x", "b" to "y", "c" to null, "__EMPTY_1" to null),
                ),
                rows(book, XlsxContract.KEY_HEADER to true),
            )
            @Suppress("UNCHECKED_CAST")
            val sheet = (book.info()["sheets"] as List<Map<String, Any?>>).single()
            assertEquals("A1:D5", sheet["dimension"])
            assertEquals("measured once, the frame is rectangular", listOf(1.0, null, null, null), rows(book)[1])
        }
    }

}

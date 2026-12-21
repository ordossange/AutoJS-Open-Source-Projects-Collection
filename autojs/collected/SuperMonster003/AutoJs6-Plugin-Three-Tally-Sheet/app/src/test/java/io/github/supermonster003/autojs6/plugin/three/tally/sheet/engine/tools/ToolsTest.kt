package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.CsvFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.FixtureData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.WorkbookSnapshot
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.XlsxFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.IndexedColors
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * The tools of roadmap P2.8 on the JVM: `convert` (D89), `merge` in `sheets` (D91) and `rows` (D92) mode, `dedupe` (D93)
 * and `planSplit` / `split` (D94) with their row and sheet counts, the styles and merges a copy keeps, the password of an
 * output (D90, Q31 (a)), progress and cancellation.
 * zh-CN: 路线图 P2.8 工具的 JVM 测试: `convert` (D89), `sheets` (D91) 与 `rows` (D92) 两种模式的 `merge`, `dedupe` (D93), 以及 `planSplit` / `split`
 * (D94); 核对行数与 sheet 数, 复制保留的样式与合并区域, 输出的密码 (D90, Q31 (a)), 进度与取消.
 */
class ToolsTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private fun file(bytes: ByteArray, extension: String): File = temp.newFile("in-${++files}.$extension").apply { writeBytes(bytes) }

    private fun file(workbook: Workbook, extension: String): File = file(XlsxFixtures.bytes(workbook), extension)

    private fun csv(text: String, extension: String = "csv"): File = file(text.toByteArray(Charsets.UTF_8), extension)

    private val tempDir: File get() = temp.root.resolve("work").apply { mkdirs() }

    private fun sheets(result: Map<String, Any?>): List<Map<*, *>> = (result["sheets"] as List<*>).map { it as Map<*, *> }

    private fun warnings(result: Map<String, Any?>): List<String> = (result["warnings"] as List<*>).map { it.toString() }

    /** The records of a csv / tsv output without its BOM. zh-CN: 去掉 BOM 后的 csv / tsv 输出记录. */
    private fun lines(bytes: ByteArray): List<String> {
        val text = bytes.toString(Charsets.UTF_8).removePrefix(BOM)
        return text.split(CsvFixtures.CRLF).dropLastWhile(String::isEmpty)
    }

    private fun cancelled(): Op = Op(1, "test", null).apply { cancel() }

    /**
     * The solid fill of [style] as `RRGGBB`: a copy writes colors as RGB, so an indexed source color comes back as its
     * palette RGB.
     * zh-CN: [style] 的纯色填充, 形如 `RRGGBB`: 复制把颜色写为 RGB, 索引色的源颜色因而以调色板 RGB 返回.
     */
    private fun fill(style: CellStyle): String? {
        if (style.fillPattern != FillPatternType.SOLID_FOREGROUND) return null
        return (style.fillForegroundColorColor as? XSSFColor)?.rgb?.joinToString("") { "%02X".format(it) }
    }

    // convert

    @Test
    fun convertWritesOneSheetOfAWorkbookAsCsv() {
        val source = file(XlsxFixtures.multiSheet(), "xlsx")
        val out = ByteArrayOutputStream()
        val result = Converter.run(source, Converter.Request(XlsxContract.FORMAT_CSV, displayName = "multi.xlsx"), out, tempDir)
        val records = lines(out.toByteArray())
        assertEquals(FixtureData.SALES.size, records.size)
        assertEquals("Item,Quantity,Price,Paid,Date", records[0])
        assertEquals(1, sheets(result).size)
        assertTrue(warnings(result).toString(), warnings(result).any { "split by sheet" in it })
        val numbers = ByteArrayOutputStream()
        Converter.run(source, Converter.Request(XlsxContract.FORMAT_TSV, sheet = SheetSelector.Name("Numbers")), numbers, tempDir)
        assertEquals(FixtureData.NUMBERS.size, lines(numbers.toByteArray()).size)
    }

    @Test
    fun convertParsesCsvNumbersAndSetsColumnWidths() {
        val text = CsvFixtures.delimited(
            listOf(listOf<Any?>("Description", "Qty"), listOf<Any?>("a fairly long description of the first item", "12"), listOf<Any?>("short", "007")),
        )
        val out = ByteArrayOutputStream()
        val result = Converter.run(csv(text), Converter.Request(XlsxContract.FORMAT_XLSX, displayName = "items.csv"), out, tempDir)
        assertEquals(3, sheets(result).single()["rows"])
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, out.toByteArray()).use { workbook ->
            val sheet = workbook.getSheetAt(0)
            assertEquals(listOf("s:Description", "s:Qty"), WorkbookSnapshot.of(workbook).single().second[0])
            assertEquals("n:12.0", WorkbookSnapshot.cell(sheet.getRow(1).getCell(1)))
            assertTrue(sheet.getColumnWidth(0) > sheet.getColumnWidth(1))
        }
        val verbatim = ByteArrayOutputStream()
        Converter.run(csv(text), Converter.Request(XlsxContract.FORMAT_XLSX, displayName = "items.csv", parseNumbers = false), verbatim, tempDir)
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, verbatim.toByteArray()).use { workbook ->
            assertEquals("s:007", WorkbookSnapshot.cell(workbook.getSheetAt(0).getRow(2).getCell(1)))
        }
    }

    @Test
    fun convertKeepsStylesAndMergesBetweenWorkbookFormats() {
        val source = file(XlsxFixtures.stylesAndMerges(), "xlsx")
        val out = ByteArrayOutputStream()
        Converter.run(source, Converter.Request(XlsxContract.FORMAT_XLS), out, tempDir)
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLS, out.toByteArray()).use { workbook ->
            val sheet = workbook.getSheet("Styles")
            assertEquals(XlsxFixtures.MERGED_REGIONS, sheet.mergedRegions.map { it.formatAsString() })
            assertTrue(workbook.getFontAt(sheet.getRow(0).getCell(0).cellStyle.fontIndex).bold)
            assertTrue(sheet.isColumnHidden(5))
        }
    }

    @Test
    fun convertKeepsThePasswordOfAWorkbookAndWarnsForText() {
        val source = file(XlsxFixtures.encrypted(XlsxContract.FORMAT_XLSX), "xlsx")
        val out = ByteArrayOutputStream()
        Converter.run(source, Converter.Request(XlsxContract.FORMAT_XLSX, displayName = "secret.xlsx", password = XlsxFixtures.PASSWORD), out, tempDir)
        val again = file(out.toByteArray(), "xlsx")
        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { BookOpener.open(again, BookOpener.Request(displayName = "again.xlsx")) }
        BookOpener.open(again, BookOpener.Request(displayName = "again.xlsx", password = XlsxFixtures.PASSWORD)).use {
            assertEquals(listOf("Sales"), it.sheets.map { s -> s.name })
        }
        val text = ByteArrayOutputStream()
        val source2 = file(XlsxFixtures.encrypted(XlsxContract.FORMAT_XLSX), "xlsx")
        val result = Converter.run(source2, Converter.Request(XlsxContract.FORMAT_CSV, displayName = "secret.xlsx", password = XlsxFixtures.PASSWORD), text, tempDir)
        assertEquals(FixtureData.SALES.size, lines(text.toByteArray()).size)
        assertTrue(warnings(result).toString(), warnings(result).isNotEmpty())
    }

    // merge

    @Test
    fun mergeSheetsCopiesEverySheetRenamesTakenNamesAndKeepsStyles() {
        val inputs = listOf(
            Merger.Input(file(XlsxFixtures.multiSheet(), "xlsx"), "multi.xlsx"),
            Merger.Input(file(XlsxFixtures.minimal(), "xlsx"), "minimal.xlsx"),
            Merger.Input(file(XlsxFixtures.stylesAndMerges(), "xlsx"), "styles.xlsx"),
        )
        val out = ByteArrayOutputStream()
        val rows = ArrayList<Long>()
        val result = Merger.run(inputs, Merger.Request(XlsxContract.FORMAT_XLSX), out, tempDir, progress = RowProgress { rows += it })
        assertEquals(listOf("Sales", "Notes", "Numbers", "Sales (2)", "Styles"), sheets(result).map { it["name"] })
        assertTrue(warnings(result).toString(), warnings(result).any { "renamed" in it })
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, out.toByteArray()).use { workbook ->
            assertEquals(5, workbook.numberOfSheets)
            val snapshot = WorkbookSnapshot.of(workbook).toMap()
            assertEquals(snapshot["Sales"], snapshot["Sales (2)"])
            assertEquals(FixtureData.NUMBERS.size, snapshot.getValue("Numbers").size)
            val styles = workbook.getSheet("Styles")
            assertEquals(XlsxFixtures.MERGED_REGIONS, styles.mergedRegions.map { it.formatAsString() })
            assertTrue(workbook.getFontAt(styles.getRow(0).getCell(0).cellStyle.fontIndex).bold)
            assertEquals(14.toShort(), workbook.getFontAt(styles.getRow(0).getCell(0).cellStyle.fontIndex).fontHeightInPoints)
        }
        assertEquals(rows.sorted(), rows)
    }

    @Test
    fun mergeSheetsNamesSheetsPerInputAndRefusesText() {
        val inputs = listOf(
            Merger.Input(file(XlsxFixtures.minimal(), "xlsx")),
            Merger.Input(file(XlsxFixtures.multiSheet(XlsxContract.FORMAT_XLS), "xls")),
        )
        val out = ByteArrayOutputStream()
        val result = Merger.run(inputs, Merger.Request(XlsxContract.FORMAT_XLSX, sheetNames = listOf("First", "Second")), out, tempDir)
        assertEquals(listOf("First", "Second", "Second (2)", "Second (3)"), sheets(result).map { it["name"] })
        expectFailure(XlsxErrorCodes.UNSUPPORTED) { Merger.run(inputs, Merger.Request(XlsxContract.FORMAT_CSV), ByteArrayOutputStream(), tempDir) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { Merger.run(inputs.take(1), Merger.Request(XlsxContract.FORMAT_XLSX), ByteArrayOutputStream(), tempDir) }
    }

    @Test
    fun mergeRowsAlignsColumnsByHeader() {
        val first = csv(CsvFixtures.delimited(listOf(listOf<Any?>("Name", "Age"), listOf<Any?>("Ann", "30"), listOf<Any?>("Bob", "40"))))
        val second = csv(CsvFixtures.delimited(listOf(listOf<Any?>("Age", "Name", "City"), listOf<Any?>("50", "Cid", "Paris"))))
        val inputs = listOf(Merger.Input(first, "a.csv"), Merger.Input(second, "b.csv"))
        val out = ByteArrayOutputStream()
        val result = Merger.run(inputs, Merger.Request(XlsxContract.FORMAT_XLSX, mode = XlsxContract.MERGE_MODE_ROWS), out, tempDir)
        assertEquals(4, sheets(result).single()["rows"])
        assertEquals(3, sheets(result).single()["cols"])
        assertTrue(warnings(result).toString(), warnings(result).any { "City" in it })
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, out.toByteArray()).use { workbook ->
            assertEquals(
                listOf(
                    listOf("s:Name", "s:Age", "s:City"),
                    listOf("s:Ann", "n:30.0"),
                    listOf("s:Bob", "n:40.0"),
                    listOf("s:Cid", "n:50.0", "s:Paris"),
                ),
                WorkbookSnapshot.of(workbook).single().second,
            )
        }
        val text = ByteArrayOutputStream()
        Merger.run(inputs, Merger.Request(XlsxContract.FORMAT_CSV, mode = XlsxContract.MERGE_MODE_ROWS, header = false), text, tempDir)
        assertEquals(listOf("Name,Age", "Ann,30", "Bob,40", "Age,Name,City", "50,Cid,Paris"), lines(text.toByteArray()))
    }

    @Test
    fun mergeEncryptsWithTheFirstPassword() {
        val inputs = listOf(
            Merger.Input(file(XlsxFixtures.multiSheet(), "xlsx")),
            Merger.Input(file(XlsxFixtures.encrypted(XlsxContract.FORMAT_XLSX), "xlsx"), "secret.xlsx", XlsxFixtures.PASSWORD),
        )
        val out = ByteArrayOutputStream()
        val result = Merger.run(inputs, Merger.Request(XlsxContract.FORMAT_XLSX), out, tempDir)
        assertTrue(warnings(result).toString(), warnings(result).any { "password of input 2" in it })
        val merged = file(out.toByteArray(), "xlsx")
        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { BookOpener.open(merged, BookOpener.Request(displayName = "merged.xlsx")) }
        BookOpener.open(merged, BookOpener.Request(displayName = "merged.xlsx", password = XlsxFixtures.PASSWORD)).use { assertEquals(4, it.sheets.size) }
    }

    // dedupe

    /** Key / Value rows with duplicated keys, a bold header and a filled cell in row 5. zh-CN: 键重复的 Key / Value 行, 表头加粗, 第 5 行有填充. */
    private fun duplicates(): Workbook = XSSFWorkbook().also { workbook ->
        val sheet = workbook.createSheet("Data")
        val bold = workbook.createCellStyle().apply { setFont(workbook.createFont().apply { bold = true }) }
        val fill = workbook.createCellStyle().apply {
            fillForegroundColor = IndexedColors.LIGHT_GREEN.index
            fillPattern = FillPatternType.SOLID_FOREGROUND
        }
        listOf("a" to 1, "b" to 2, "a" to 3, "c" to 4, "b" to 5).forEachIndexed { i, (key, value) ->
            sheet.createRow(i + 1).apply {
                createCell(0).setCellValue(key)
                createCell(1).apply { setCellValue(value.toDouble()); if (key == "c") cellStyle = fill }
            }
        }
        sheet.createRow(0).apply {
            createCell(0).apply { setCellValue("Key"); cellStyle = bold }
            createCell(1).apply { setCellValue("Value"); cellStyle = bold }
        }
        sheet.addMergedRegion(org.apache.poi.ss.util.CellRangeAddress.valueOf("C5:D5"))
    }

    @Test
    fun dedupeKeepsTheFirstRowOfEachKeyWithItsStyle() {
        val source = file(duplicates(), "xlsx")
        val out = ByteArrayOutputStream()
        val outcome = Deduper.run(source, Deduper.Request(columns = intArrayOf(1)), out, tempDir)
        assertEquals(2, outcome.removed)
        assertEquals(4, sheets(outcome.result).single()["rows"])
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, out.toByteArray()).use { workbook ->
            val sheet = workbook.getSheetAt(0)
            assertEquals(
                listOf(listOf("s:Key", "s:Value"), listOf("s:a", "n:1.0"), listOf("s:b", "n:2.0"), listOf("s:c", "n:4.0")),
                WorkbookSnapshot.of(workbook).single().second,
            )
            assertTrue(workbook.getFontAt(sheet.getRow(0).getCell(0).cellStyle.fontIndex).bold)
            assertEquals(LIGHT_GREEN, fill(sheet.getRow(3).getCell(1).cellStyle))
            assertEquals(listOf("C4:D4"), sheet.mergedRegions.map { it.formatAsString() })
        }
    }

    @Test
    fun dedupeKeepsTheLastRowOrEveryDistinctRow() {
        val last = ByteArrayOutputStream()
        val outcome = Deduper.run(file(duplicates(), "xlsx"), Deduper.Request(columns = intArrayOf(1), keep = XlsxContract.KEEP_LAST), last, tempDir)
        assertEquals(2, outcome.removed)
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, last.toByteArray()).use { workbook ->
            assertEquals(listOf("s:a", "s:c", "s:b"), WorkbookSnapshot.of(workbook).single().second.drop(1).map { it[0] })
        }
        val all = Deduper.run(file(duplicates(), "xlsx"), Deduper.Request(), ByteArrayOutputStream(), tempDir)
        assertEquals(0, all.removed)
        assertEquals(6, sheets(all.result).single()["rows"])
    }

    @Test
    fun dedupeOfCsvKeepsFieldsVerbatim() {
        val source = csv(CsvFixtures.delimited(listOf(listOf<Any?>("k", "v"), listOf<Any?>("1", "x"), listOf<Any?>("1", "x"), listOf<Any?>("007", "y"))))
        val out = ByteArrayOutputStream()
        val outcome = Deduper.run(source, Deduper.Request(displayName = "data.csv"), out, tempDir)
        assertEquals(1, outcome.removed)
        assertEquals(listOf("k,v", "1,x", "007,y"), lines(out.toByteArray()))
    }

    // split

    private fun openFull(file: File, name: String) = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = name))

    private fun runSplit(book: io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book, plan: Splitter.Plan, progress: RowProgress? = null): Pair<Map<String, Any?>, List<ByteArray>> {
        val outs = plan.parts.map { ByteArrayOutputStream() }
        val result = Splitter.run(book, (book as? PoiBook)?.workbook, book as? CsvBook, plan, outs, tempDir, progress = progress)
        return result to outs.map { it.toByteArray() }
    }

    @Test
    fun splitBySheetWritesOneWorkbookPerSheet() {
        openFull(file(XlsxFixtures.multiSheet(), "xlsx"), "book.xlsx").use { book ->
            val plan = Splitter.plan(book, "book.xlsx", Splitter.Request(by = XlsxContract.SPLIT_BY_SHEET), macros = false)
            assertEquals(listOf("book-Sales.xlsx", "book-Notes.xlsx", "book-Numbers.xlsx"), plan.names)
            val (result, outputs) = runSplit(book, plan)
            assertEquals(plan.names, (result["outputs"] as List<*>).map { (it as Map<*, *>)["name"] })
            val expected = WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, XlsxFixtures.bytes(XlsxFixtures.multiSheet())).use(WorkbookSnapshot::of)
            outputs.forEachIndexed { i, bytes ->
                WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, bytes).use { workbook ->
                    assertEquals(listOf(expected[i]), WorkbookSnapshot.of(workbook))
                }
            }
        }
    }

    @Test
    fun splitByRowsRepeatsTheHeader() {
        openFull(file(XlsxFixtures.multiSheet(), "xlsx"), "book.xlsx").use { book ->
            val plan = Splitter.plan(book, "book.xlsx", Splitter.Request(sheet = SheetSelector.Name("Numbers"), by = XlsxContract.SPLIT_BY_ROWS, count = 6), macros = false)
            assertEquals(listOf("book-1.xlsx", "book-2.xlsx", "book-3.xlsx", "book-4.xlsx"), plan.names)
            val seen = ArrayList<Long>()
            var total = -1L
            val progress = object : RowProgress {
                override fun rows(done: Long) {
                    seen += done
                }

                override fun total(rows: Long) {
                    total = rows
                }
            }
            val (_, outputs) = runSplit(book, plan, progress)
            val sizes = outputs.map { bytes ->
                WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, bytes).use { workbook ->
                    val rows = WorkbookSnapshot.of(workbook).single().second
                    assertEquals(listOf("s:n", "s:square"), rows[0])
                    rows.size
                }
            }
            assertEquals(listOf(7, 7, 7, 3), sizes)
            assertEquals(24L, total)
            assertEquals(total, seen.last())
            assertEquals(seen.sorted(), seen)
            WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, outputs[1]).use { workbook ->
                assertEquals("n:7.0", WorkbookSnapshot.cell(workbook.getSheetAt(0).getRow(1).getCell(0)))
            }
        }
    }

    @Test
    fun splitByColumnGroupsRowsByValueAndKeepsStyles() {
        openFull(file(duplicates(), "xlsx"), "data.xlsx").use { book ->
            val plan = Splitter.plan(book, "data.xlsx", Splitter.Request(by = XlsxContract.SPLIT_BY_COLUMN, column = 1, namePattern = "{value}"), macros = false)
            assertEquals(listOf("a.xlsx", "b.xlsx", "c.xlsx"), plan.names)
            val (_, outputs) = runSplit(book, plan)
            WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, outputs[1]).use { workbook ->
                val sheet = workbook.getSheetAt(0)
                assertEquals(listOf(listOf("s:Key", "s:Value"), listOf("s:b", "n:2.0"), listOf("s:b", "n:5.0")), WorkbookSnapshot.of(workbook).single().second)
                assertTrue(workbook.getFontAt(sheet.getRow(0).getCell(0).cellStyle.fontIndex).bold)
            }
            WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, outputs[2]).use { workbook ->
                assertEquals(LIGHT_GREEN, fill(workbook.getSheetAt(0).getRow(1).getCell(1).cellStyle))
            }
        }
    }

    @Test
    fun splitOfCsvKeepsItsDialect() {
        val text = CsvFixtures.delimited((0..5).map { listOf<Any?>(if (it == 0) "id" else "$it", if (it == 0) "name" else "n$it") }, delimiter = ";")
        BookOpener.open(csv(text), BookOpener.Request(displayName = "data.csv", delimiter = ";")).use { book ->
            val plan = Splitter.plan(book, "data.csv", Splitter.Request(by = XlsxContract.SPLIT_BY_ROWS, count = 2), macros = false)
            assertEquals(listOf("data-1.csv", "data-2.csv", "data-3.csv"), plan.names)
            val (_, outputs) = runSplit(book, plan)
            assertEquals(listOf("id;name", "1;n1", "2;n2"), lines(outputs[0]))
            assertEquals(listOf("id;name", "5;n5"), lines(outputs[2]))
        }
    }

    @Test
    fun splitPlansRefuseTooManyOutputsAndDropXlsmWithoutMacros() {
        val rows = listOf(listOf<Any?>("n")) + (1..300).map { listOf<Any?>(it) }
        openFull(file(XlsxFixtures.tables(XlsxContract.FORMAT_XLSX, listOf("Big" to rows)), "xlsx"), "big.xlsx").use { book ->
            expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { Splitter.plan(book, "big.xlsx", Splitter.Request(by = XlsxContract.SPLIT_BY_ROWS, count = 1), macros = false) }
            expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { Splitter.plan(book, "big.xlsx", Splitter.Request(by = XlsxContract.SPLIT_BY_COLUMN, column = 1), macros = false) }
            val plan = Splitter.plan(book, "big.xlsx", Splitter.Request(by = XlsxContract.SPLIT_BY_ROWS, count = 100, namePattern = "{name}-{index}.xlsm"), macros = false)
            assertEquals(listOf("big-1.xlsx", "big-2.xlsx", "big-3.xlsx"), plan.names)
            assertTrue(plan.warnings.toString(), plan.warnings.any { "xlsm" in it })
        }
    }

    // header: false (Q30 (b), D112) and outputPassword (Q31 (c), D113)

    @Test
    fun splitByRowsWithoutAHeaderCountsRowOneAsData() {
        openFull(file(XlsxFixtures.multiSheet(), "xlsx"), "book.xlsx").use { book ->
            val request = Splitter.Request(sheet = SheetSelector.Name("Numbers"), by = XlsxContract.SPLIT_BY_ROWS, count = 6, header = false)
            val plan = Splitter.plan(book, "book.xlsx", request, macros = false)
            assertEquals(listOf("book-1.xlsx", "book-2.xlsx", "book-3.xlsx", "book-4.xlsx"), plan.names)
            assertEquals(listOf(6L, 6L, 6L, 3L), plan.parts.map { it.size })
            val (_, outputs) = runSplit(book, plan)
            val firsts = outputs.map { bytes ->
                WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, bytes).use { workbook -> WorkbookSnapshot.of(workbook).single().second.let { it.size to it[0][0] } }
            }
            assertEquals(listOf(6 to "s:n", 6 to "n:6.0", 6 to "n:12.0", 3 to "n:18.0"), firsts)
        }
        // The key comes from the options and is ignored by sheet. zh-CN: 键来自选项, 按 sheet 拆分时忽略.
        val options = XlsxOptions(MapValues(mapOf(XlsxContract.KEY_BY to XlsxContract.SPLIT_BY_SHEET, XlsxContract.KEY_HEADER to false)))
        assertFalse(Splitter.Request.of(options, SheetLimits.XLSX).header)
        openFull(file(XlsxFixtures.multiSheet(), "xlsx"), "book.xlsx").use { book ->
            assertEquals(3, Splitter.plan(book, "book.xlsx", Splitter.Request.of(options, SheetLimits.XLSX), macros = false).parts.size)
        }
    }

    @Test
    fun splitByColumnWithoutAHeaderGroupsRowOneByItsValue() {
        openFull(file(duplicates(), "xlsx"), "data.xlsx").use { book ->
            val plan = Splitter.plan(book, "data.xlsx", Splitter.Request(by = XlsxContract.SPLIT_BY_COLUMN, column = 1, namePattern = "{value}", header = false), macros = false)
            assertEquals(listOf("Key.xlsx", "a.xlsx", "b.xlsx", "c.xlsx"), plan.names)
            val (_, outputs) = runSplit(book, plan)
            WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, outputs[0]).use { workbook ->
                assertEquals(listOf(listOf("s:Key", "s:Value")), WorkbookSnapshot.of(workbook).single().second)
            }
            WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, outputs[2]).use { workbook ->
                assertEquals(listOf(listOf("s:b", "n:2.0"), listOf("s:b", "n:5.0")), WorkbookSnapshot.of(workbook).single().second)
            }
        }
    }

    @Test
    fun anOutputPasswordReplacesTheInheritedOneWithoutAWarning() {
        val inputs = listOf(
            Merger.Input(file(XlsxFixtures.multiSheet(), "xlsx")),
            Merger.Input(file(XlsxFixtures.encrypted(XlsxContract.FORMAT_XLSX), "xlsx"), "secret.xlsx", XlsxFixtures.PASSWORD),
        )
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val out = ByteArrayOutputStream()
            val result = Merger.run(inputs, Merger.Request(format, ownPassword = true, outputPassword = "other"), out, tempDir)
            assertFalse(warnings(result).toString(), warnings(result).any { "password" in it })
            val merged = file(out.toByteArray(), format)
            expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { BookOpener.open(merged, BookOpener.Request(displayName = "merged.$format")) }
            expectFailure(XlsxErrorCodes.WRONG_PASSWORD) { BookOpener.open(merged, BookOpener.Request(displayName = "merged.$format", password = XlsxFixtures.PASSWORD)) }
            BookOpener.open(merged, BookOpener.Request(displayName = "merged.$format", password = "other")).use { assertEquals(format, 4, it.sheets.size) }
        }
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_CSV)) {
            val out = ByteArrayOutputStream()
            val mode = if (format == XlsxContract.FORMAT_CSV) XlsxContract.MERGE_MODE_ROWS else XlsxContract.MERGE_MODE_SHEETS
            val result = Merger.run(inputs, Merger.Request(format, mode = mode, ownPassword = true, outputPassword = null), out, tempDir)
            assertFalse(warnings(result).toString(), warnings(result).any { "password" in it })
            BookOpener.open(file(out.toByteArray(), format), BookOpener.Request(displayName = "merged.$format")).use { assertTrue(it.sheets.isNotEmpty()) }
        }
    }

    @Test
    fun theOutputPasswordKeyIsReadFromTheOptions() {
        fun request(vararg entries: Pair<String, Any?>) = Merger.Request.of(XlsxOptions(MapValues(mapOf(*entries))), 2)
        val xlsx = XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLSX
        val csv = XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_CSV
        request(xlsx).let { assertFalse(it.ownPassword); assertEquals(null, it.outputPassword) }
        request(xlsx, XlsxContract.KEY_OUTPUT_PASSWORD to "pw").let { assertTrue(it.ownPassword); assertEquals("pw", it.outputPassword) }
        request(xlsx, XlsxContract.KEY_OUTPUT_PASSWORD to null).let { assertTrue(it.ownPassword); assertEquals(null, it.outputPassword) }
        request(xlsx, XlsxContract.KEY_OUTPUT_PASSWORD to "").let { assertTrue(it.ownPassword); assertEquals(null, it.outputPassword) }
        request(csv, XlsxContract.KEY_OUTPUT_PASSWORD to "").let { assertTrue(it.ownPassword); assertEquals(null, it.outputPassword) }
        request(csv, XlsxContract.KEY_OUTPUT_PASSWORD to null).let { assertTrue(it.ownPassword) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { request(csv, XlsxContract.KEY_OUTPUT_PASSWORD to "pw") }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_TSV, XlsxContract.KEY_OUTPUT_PASSWORD to "pw") }
    }

    // cancellation

    @Test
    fun everyToolStopsOnceCancelled() {
        val source = file(XlsxFixtures.multiSheet(), "xlsx")
        expectFailure(XlsxErrorCodes.CANCELLED) { Converter.run(source, Converter.Request(XlsxContract.FORMAT_CSV), ByteArrayOutputStream(), tempDir, cancelled()) }
        expectFailure(XlsxErrorCodes.CANCELLED) {
            Merger.run(listOf(Merger.Input(source), Merger.Input(source)), Merger.Request(XlsxContract.FORMAT_XLSX), ByteArrayOutputStream(), tempDir, cancelled())
        }
        expectFailure(XlsxErrorCodes.CANCELLED) { Deduper.run(source, Deduper.Request(), ByteArrayOutputStream(), tempDir, cancelled()) }
        openFull(source, "book.xlsx").use { book ->
            val plan = Splitter.plan(book, "book.xlsx", Splitter.Request(by = XlsxContract.SPLIT_BY_SHEET), macros = false)
            expectFailure(XlsxErrorCodes.CANCELLED) {
                Splitter.run(book, (book as PoiBook).workbook, null, plan, plan.parts.map { ByteArrayOutputStream() }, tempDir, cancelled())
            }
        }
        assertFalse(source.length() == 0L)
    }

    private companion object {

        val BOM = 0xFEFF.toChar().toString()

        /** The palette RGB of [IndexedColors.LIGHT_GREEN]. zh-CN: [IndexedColors.LIGHT_GREEN] 的调色板 RGB. */
        const val LIGHT_GREEN = "CCFFCC"

    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellDates
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.CsvFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.FixtureData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.XlsxFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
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
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.zip.ZipInputStream

/**
 * The writing side of roadmap P2.3 (stage 1): `writeRows` value types, header rules, cell objects, the `formulas` flag,
 * call styles and `dateFormat`, `setCells`, `setStyles`, limits, and `save` for xlsx, xls, xlsm and csv / tsv, each
 * written, saved and opened again.
 * zh-CN: 路线图 P2.3 的写入一侧 (阶段 1): `writeRows` 的值类型, 表头规则, 单元格对象, `formulas` 标志, 调用样式与 `dateFormat`, `setCells`,
 * `setStyles`, 上限, 以及 xlsx, xls, xlsm 与 csv / tsv 的 `save`; 每项都写入, 保存后重新打开核对.
 */
class WriteEngineTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val workbookFormats = listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)

    private var files = 0

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun file(bytes: ByteArray, extension: String) = temp.newFile("book-${++files}.$extension").apply { writeBytes(bytes) }

    private fun open(file: File, mode: String = XlsxContract.MODE_FULL): Book =
        BookOpener.open(file, BookOpener.Request(mode = mode, displayName = file.name))

    private fun open(bytes: ByteArray, extension: String, mode: String = XlsxContract.MODE_FULL): Book = open(file(bytes, extension), mode)

    private fun editor(bytes: ByteArray, extension: String): BookEditor = BookEditor.of(open(bytes, extension))

    private class Saved(val bytes: ByteArray, val result: Map<String, Any?>)

    private fun save(editor: BookEditor, format: String? = null, password: String? = null, evaluate: Boolean = true): Saved {
        val out = ByteArrayOutputStream()
        val result = Saver.save(editor, format, password, evaluate, out, temp.newFolder(), null)
        return Saved(out.toByteArray(), result)
    }

    /** Saves [editor] as [format] and opens the output. zh-CN: 把 [editor] 保存为 [format] 并打开输出. */
    private fun reopen(editor: BookEditor, format: String): Book = open(save(editor, format).bytes, format)

    private fun cell(book: Book, ref: String, sheet: Int = 0): CellData? = book.cell(book.sheets[sheet], Ranges.cell(ref, book.limits))

    private fun poi(bytes: ByteArray, format: String): Workbook =
        if (format == XlsxContract.FORMAT_XLS) HSSFWorkbook(ByteArrayInputStream(bytes)) else XSSFWorkbook(ByteArrayInputStream(bytes))

    private fun zipEntries(bytes: ByteArray): Map<String, ByteArray> = buildMap {
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                put(entry.name, zip.readBytes())
            }
        }
    }

    private fun epochMillis(value: LocalDateTime) = value.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()

    private fun assertNumber(expected: Double, cell: CellData?, label: String) {
        assertEquals("$label type", XlsxContract.CELL_TYPE_NUMBER, cell?.type)
        assertEquals("$label value", expected, cell!!.number, 0.0)
    }

    private fun assertText(expected: String, cell: CellData?, label: String) {
        assertEquals("$label type", XlsxContract.CELL_TYPE_STRING, cell?.type)
        assertEquals("$label value", expected, cell!!.string)
    }

    @Test
    fun everyValueTypeIsWrittenAndReadBack() {
        val moment = LocalDateTime.of(2024, 3, 15, 10, 30, 0)
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                val rows = listOf(
                    listOf(1.5, "text", true, RowDate(epochMillis(moment).toDouble()), null, 42.0),
                    listOf(-7.0, "", false),
                )
                assertEquals(format, 2, editor.writeRows(options(XlsxContract.KEY_ROW_START to 1), rows))
                val book = reopen(editor, format)
                book.use {
                    assertNumber(1.5, cell(it, "A1"), "$format A1")
                    assertText("text", cell(it, "B1"), "$format B1")
                    assertEquals("$format C1", XlsxContract.CELL_TYPE_BOOLEAN, cell(it, "C1")?.type)
                    val date = cell(it, "D1")!!
                    assertEquals("$format D1 type", XlsxContract.CELL_TYPE_DATE, date.type)
                    assertEquals("$format D1 value", epochMillis(moment), CellDates.serialToEpochMillis(date.number, false))
                    assertEquals("$format D1 format", CellWriter.DEFAULT_DATE_FORMAT, date.formatString)
                    assertTrue("$format E1 is empty", cell(it, "E1")?.isBlank ?: true)
                    assertNumber(42.0, cell(it, "F1"), "$format F1")
                    assertNumber(-7.0, cell(it, "A2"), "$format A2")
                    assertEquals("$format C2", XlsxContract.CELL_TYPE_BOOLEAN, cell(it, "C2")?.type)
                }
            }
        }
    }

    @Test
    fun headerRulesFollowTheHostContract() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                // header: true takes the keys of the first object row; later keys are ignored.
                // zh-CN: header 为 true 时取首个对象行的键; 之后出现的键被忽略.
                val objects = listOf(mapOf("name" to "a", "qty" to 1.0), mapOf("qty" to 2.0, "name" to "b", "extra" to "x"))
                assertEquals(3, editor.writeRows(options(XlsxContract.KEY_HEADER to true), objects))
                // headerNames without header fixes the column order: unlisted keys are ignored, missing names stay empty.
                // zh-CN: 不带 header 的 headerNames 只固定列序: 未列出的键被忽略, 没有键的名字留空.
                val names = listOf("qty", "missing", "name")
                assertEquals(1, editor.writeRows(options(XlsxContract.KEY_HEADER_NAMES to names), listOf(mapOf("name" to "c", "qty" to 3.0, "zzz" to 9.0))))
                // header with headerNames writes the names above array rows. zh-CN: header 与 headerNames 一起时在数组行之上写出名字.
                val start = options(XlsxContract.KEY_HEADER to true, XlsxContract.KEY_HEADER_NAMES to listOf("x", "y"), XlsxContract.KEY_ROW_START to 10)
                assertEquals(2, editor.writeRows(start, listOf(listOf(1.0, 2.0))))
                // No rows, nothing written. zh-CN: 没有行时不写入.
                assertEquals(0, editor.writeRows(options(XlsxContract.KEY_HEADER to true), emptyList()))
                reopen(editor, format).use {
                    assertText("name", cell(it, "A1"), "$format A1")
                    assertText("qty", cell(it, "B1"), "$format B1")
                    assertText("b", cell(it, "A3"), "$format A3")
                    assertNumber(2.0, cell(it, "B3"), "$format B3")
                    assertNull("$format C3", cell(it, "C3"))
                    assertNumber(3.0, cell(it, "A4"), "$format A4")
                    assertNull("$format B4", cell(it, "B4"))
                    assertText("c", cell(it, "C4"), "$format C4")
                    assertText("x", cell(it, "A10"), "$format A10")
                    assertNumber(2.0, cell(it, "B11"), "$format B11")
                    assertEquals(11, it.measure(it.sheets[0]).used?.lastRow)
                }
            }
        }
    }

    @Test
    fun cellObjectsAndTheFormulasFlag() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                val rows = listOf(
                    listOf(1.0, "=A1+1"),
                    listOf(2.0, mapOf(XlsxContract.FIELD_FORMULA to "A1*10", XlsxContract.FIELD_VALUE to 10.0)),
                    listOf(mapOf(XlsxContract.FIELD_VALUE to "bold", XlsxContract.FIELD_STYLE to mapOf("font" to mapOf("bold" to true)))),
                )
                editor.writeRows(options(XlsxContract.KEY_ROW_START to 1), rows)
                assertTrue(format, editor.cells.wroteFormulas)
                editor.writeRows(options(XlsxContract.KEY_ROW_START to 5, XlsxContract.KEY_FORMULAS to true), listOf(listOf("=SUM(A1:A2)")))
                val broken = expectFailure(XlsxErrorCodes.FORMULA_ERROR) {
                    editor.writeRows(options(XlsxContract.KEY_ROW_START to 7), listOf(listOf(null, mapOf(XlsxContract.FIELD_FORMULA to "SUM("))))
                }
                assertEquals("$format errorRef", "B7", broken.ref)
                assertEquals("$format errorSheet", "Sheet1", broken.sheet)
                val saved = save(editor, format)
                open(saved.bytes, format).use {
                    // Without formulas: true, "=A1+1" stays text. zh-CN: 不带 formulas: true 时 "=A1+1" 保持为文本.
                    assertText("=A1+1", cell(it, "B1"), "$format B1")
                    assertEquals("$format B2 formula", "A1*10", cell(it, "B2")?.formula)
                    assertNumber(10.0, cell(it, "B2"), "$format B2 cached")
                    assertEquals("$format A5 formula", "SUM(A1:A2)", cell(it, "A5")?.formula)
                    // The save evaluated the formulas (roadmap P2.4, D57). zh-CN: 保存时计算了公式 (路线图 P2.4, D57).
                    assertNumber(3.0, cell(it, "A5"), "$format A5 cached")
                }
                poi(saved.bytes, format).use { workbook ->
                    val style = workbook.getSheetAt(0).getRow(2).getCell(0).cellStyle
                    assertTrue("$format A3 bold", workbook.getFontAt(style.fontIndex).bold)
                    // Every cache is current, so Excel is not asked to recalculate; HSSF reads the flag back inverted
                    // (RecalcIdRecord), so only xlsx is checked.
                    // zh-CN: 每个缓存值都是最新的, 因此不要求 Excel 重算; HSSF 读回的标志是反的 (RecalcIdRecord), 因此只检查 xlsx.
                    if (format == XlsxContract.FORMAT_XLSX) assertFalse("$format recalculates on open", workbook.forceFormulaRecalculation)
                }
            }
        }
    }

    @Test
    fun callStylesAndDateFormatsDoNotGrowWithRows() {
        val style = """{"fill":"#FF0000","font":{"bold":true},"border":"thin"}"""
        val date = RowDate(epochMillis(LocalDateTime.of(2025, 1, 2, 0, 0)).toDouble())
        for (format in workbookFormats) {
            val counts = listOf(10, 1000).map { count ->
                BookEditor.create(format).use { editor ->
                    val rows = List(count) { listOf(it.toDouble(), date, "row $it") }
                    val chunk = options(XlsxContract.KEY_STYLE to style, XlsxContract.KEY_DATE_FORMAT to "yyyy/mm/dd")
                    editor.writeRows(chunk, rows.take(count / 2))
                    editor.writeRows(chunk, rows.drop(count / 2))
                    val saved = save(editor, format)
                    poi(saved.bytes, format).use { workbook ->
                        val cell = workbook.getSheetAt(0).getRow(count - 1).getCell(1)
                        assertEquals("$format date format", "yyyy/mm/dd", cell.cellStyle.dataFormatString)
                        assertTrue("$format bold", workbook.getFontAt(cell.cellStyle.fontIndex).bold)
                        assertEquals("$format fill", FillPatternType.SOLID_FOREGROUND, cell.cellStyle.fillPattern)
                        assertEquals("$format number cell keeps General", "General", workbook.getSheetAt(0).getRow(count - 1).getCell(0).cellStyle.dataFormatString)
                    }
                    editor.styles.count
                }
            }
            assertEquals("$format styles do not grow with rows", counts[0], counts[1])
        }
    }

    @Test
    fun setCellsAndSetStyles() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                val bold = editor.setStyles(options(XlsxContract.KEY_STYLE to """{"font":{"bold":true}}"""))
                assertEquals("$format registering again reuses the style", bold, editor.setStyles(options(XlsxContract.KEY_STYLE to """{"font":{"bold":true}}""")))
                val entries = """[{"ref":"B2","v":5},{"ref":"C3","f":"B2+1"},{"ref":"A1","v":"x","style":$bold},{"ref":"D4","v":{"${'$'}d":0}}]"""
                assertEquals(4, editor.setCells(options(XlsxContract.KEY_ENTRIES to entries)))
                // A registered style is overlaid on the range: A1 stays bold and gets the fill.
                // zh-CN: 已注册的样式叠加到范围上: A1 保持粗体并获得填充.
                val green = editor.setStyles(options(XlsxContract.KEY_STYLE to """{"fill":"#00FF00"}""", XlsxContract.KEY_RANGE to "A1:B2"))
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"A1","x":1}]""")) }
                val badRef = expectFailure(XlsxErrorCodes.RANGE_INVALID) { editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"1A","v":1}]""")) }
                assertEquals("1A", badRef.ref)
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { editor.setStyles(options()) }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) {
                    editor.setStyles(options(XlsxContract.KEY_STYLE to "{}", XlsxContract.KEY_STYLE_ID to green))
                }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { editor.setStyles(options(XlsxContract.KEY_STYLE to """{"font":{"bold":"yes"}}""")) }
                val saved = save(editor, format)
                open(saved.bytes, format).use {
                    assertNumber(5.0, cell(it, "B2"), "$format B2")
                    assertEquals("$format C3", "B2+1", cell(it, "C3")?.formula)
                    assertText("x", cell(it, "A1"), "$format A1")
                    assertEquals("$format D4", XlsxContract.CELL_TYPE_DATE, cell(it, "D4")?.type)
                }
                poi(saved.bytes, format).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    val a1 = sheet.getRow(0).getCell(0).cellStyle
                    assertTrue("$format A1 bold", workbook.getFontAt(a1.fontIndex).bold)
                    assertEquals("$format A1 fill", FillPatternType.SOLID_FOREGROUND, a1.fillPattern)
                    val b1 = sheet.getRow(0).getCell(1).cellStyle
                    assertFalse("$format B1 not bold", workbook.getFontAt(b1.fontIndex).bold)
                    assertEquals("$format B1 fill (created by the range)", FillPatternType.SOLID_FOREGROUND, b1.fillPattern)
                    assertEquals("$format C3 outside the range", FillPatternType.NO_FILL, sheet.getRow(2).getCell(2).cellStyle.fillPattern)
                }
            }
        }
    }

    @Test
    fun limitsAndRanges() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                expectFailure(XlsxErrorCodes.RANGE_INVALID) { editor.writeRows(options(XlsxContract.KEY_ROW_START to 0), listOf(listOf(1.0))) }
                val last = editor.limits.maxRows
                expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { editor.writeRows(options(XlsxContract.KEY_ROW_START to last), listOf(listOf(1.0), listOf(2.0))) }
                val wide = List(editor.limits.maxColumns + 1) { 1.0 }
                val beyond = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { editor.writeRows(options(XlsxContract.KEY_ROW_START to 1), listOf(wide)) }
                assertEquals(format, "Sheet1", beyond.sheet)
                val long = "x".repeat(CellWriter.MAX_TEXT + 1)
                val text = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { editor.writeRows(options(XlsxContract.KEY_ROW_START to 3), listOf(listOf(null, long))) }
                assertEquals(format, "B3", text.ref)
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { editor.writeRows(options(XlsxContract.KEY_ROW_START to 4), listOf(listOf(listOf(1.0)))) }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { editor.writeRows(options(XlsxContract.KEY_ROW_START to 4), listOf("not a row")) }
                expectFailure(XlsxErrorCodes.SHEET_NOT_FOUND) { editor.writeRows(options(XlsxContract.KEY_SHEET to "Nope"), listOf(listOf(1.0))) }
                // Writing the last row of the format works. zh-CN: 写入格式的最后一行可以成功.
                assertEquals(1, editor.writeRows(options(XlsxContract.KEY_ROW_START to last), listOf(listOf("end"))))
            }
        }
    }

    @Test
    fun savingChecksTheTargetFormat() {
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            editor.writeRows(options(), listOf(listOf("a", 1.0), listOf("b", 2.0)))
            val saved = save(editor)
            assertEquals(XlsxContract.FORMAT_XLSX, saved.result["format"])
            assertEquals(saved.bytes.size.toLong(), saved.result["sizeBytes"])
            assertEquals(listOf(mapOf("name" to "Sheet1", "rows" to 2, "cols" to 2)), saved.result["sheets"])
            assertEquals(emptyList<String>(), saved.result["warnings"])
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { save(editor, XlsxContract.FORMAT_XLSM) }
            // Saving across xlsx and xls converts the workbook (SheetEditTest covers the content).
            // zh-CN: 在 xlsx 与 xls 之间保存会转换工作簿 (内容由 SheetEditTest 覆盖).
            assertEquals(XlsxContract.FORMAT_XLS, save(editor, XlsxContract.FORMAT_XLS).result["format"])
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { save(editor, XlsxContract.FORMAT_CSV, password = "secret") }
            // Roadmap P7.2: ods is exported through OdsExporter (OdsExporterTest covers the content).
            // zh-CN: 路线图 P7.2: ods 经 OdsExporter 导出 (内容由 OdsExporterTest 覆盖).
            assertEquals(XlsxContract.FORMAT_ODS, save(editor, XlsxContract.FORMAT_ODS).result["format"])
        }
        expectFailure(XlsxErrorCodes.UNSUPPORTED) { BookEditor.create(XlsxContract.FORMAT_XLSM) }
        BookEditor.create(XlsxContract.FORMAT_XLS).use { editor ->
            assertEquals(XlsxContract.FORMAT_XLSX, save(editor, XlsxContract.FORMAT_XLSX).result["format"])
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { save(editor, XlsxContract.FORMAT_XLSM) }
            assertEquals(XlsxContract.FORMAT_XLS, save(editor).result["format"])
        }
    }

    @Test
    fun anOpenedWorkbookIsEditedInPlace() {
        for (format in workbookFormats) {
            val editor = editor(XlsxFixtures.bytes(XlsxFixtures.multiSheet(format)), format)
            editor.use {
                // Without rowStart a chunk goes below the used range. zh-CN: 不带 rowStart 时块写在已用范围之下.
                assertEquals(1, it.writeRows(options(XlsxContract.KEY_SHEET to "Sales"), listOf(listOf("Kiwi", 3.0))))
                assertEquals(1, it.writeRows(options(XlsxContract.KEY_SHEET_INDEX to 2, XlsxContract.KEY_ROW_START to 1), listOf(listOf("replaced"))))
                reopen(it, format).use { book ->
                    assertEquals(3, book.sheets.size)
                    assertText("Item", cell(book, "A1"), "$format Sales A1")
                    assertText("Kiwi", cell(book, "A6"), "$format Sales A6")
                    assertNumber(3.0, cell(book, "B6"), "$format Sales B6")
                    assertText("replaced", cell(book, "A1", sheet = 1), "$format Notes A1")
                }
            }
        }
    }

    @Test
    fun streamModeWorkbooksAreReadOnly() {
        val book = open(XlsxFixtures.bytes(XlsxFixtures.minimal()), XlsxContract.FORMAT_XLSX, XlsxContract.MODE_STREAM)
        book.use { expectFailure(XlsxErrorCodes.READ_ONLY) { BookEditor.of(it) } }
    }

    @Test
    fun xlsmKeepsItsMacrosAndXlsxDropsThem() {
        val editor = editor(XlsxFixtures.xlsm(), XlsxContract.FORMAT_XLSM)
        editor.use {
            assertEquals(XlsxContract.FORMAT_XLSM, it.format)
            it.writeRows(options(XlsxContract.KEY_ROW_START to 3), listOf(listOf("added")))
            val kept = save(it)
            assertEquals(XlsxContract.FORMAT_XLSM, kept.result["format"])
            val keptParts = zipEntries(kept.bytes)
            assertTrue("vbaProject.bin kept", "xl/vbaProject.bin" in keptParts)
            assertTrue(String(keptParts.getValue("[Content_Types].xml")).contains("macroEnabled"))
            val dropped = save(it, XlsxContract.FORMAT_XLSX)
            assertEquals(1, (dropped.result["warnings"] as List<*>).size)
            val parts = zipEntries(dropped.bytes)
            assertFalse("vbaProject.bin dropped", parts.keys.any { name -> name.contains("vbaProject", ignoreCase = true) })
            assertFalse(String(parts.getValue("[Content_Types].xml")).contains("macroEnabled"))
            assertFalse(parts.filterKeys { name -> name.endsWith(".rels") }.values.any { rels -> String(rels).contains("vbaProject") })
            open(dropped.bytes, XlsxContract.FORMAT_XLSX).use { book ->
                assertEquals(XlsxContract.FORMAT_XLSX, book.format)
                assertText("added", cell(book, "A3"), "xlsx A3")
            }
            open(kept.bytes, XlsxContract.FORMAT_XLSM).use { book -> assertText("added", cell(book, "A3"), "xlsm A3") }
        }
    }

    @Test
    fun csvAppendKeepsTheOriginalBytes() {
        // UTF-8 with BOM and CRLF. zh-CN: 带 BOM 的 UTF-8 与 CRLF.
        val utf8 = CsvFixtures.utf8Bom()
        editor(utf8, XlsxContract.FORMAT_CSV).use { editor ->
            assertEquals(1, editor.writeRows(options(), listOf(listOf("Kiwi", 3.0, 2.5, true, null))))
            assertFalse(editor.materialized)
            val saved = save(editor)
            assertEquals(XlsxContract.FORMAT_CSV, saved.result["format"])
            assertArrayEquals(utf8, saved.bytes.copyOf(utf8.size))
            // Records are as wide as the sheet (roadmap D56). zh-CN: 记录与工作表同宽 (路线图 D56).
            assertEquals("Kiwi,3,2.5,TRUE,\r\n", String(saved.bytes, utf8.size, saved.bytes.size - utf8.size, Charsets.UTF_8))
            assertEquals(listOf(mapOf("name" to "book-${files}", "rows" to 6, "cols" to 5)), saved.result["sheets"])
        }
        // UTF-16LE with tabs. zh-CN: 制表符分隔的 UTF-16LE.
        val utf16 = CsvFixtures.utf16le()
        editor(utf16, XlsxContract.FORMAT_TSV).use { editor ->
            editor.writeRows(options(), listOf(listOf("Kiwi", 3.0)))
            val saved = save(editor)
            assertArrayEquals(utf16, saved.bytes.copyOf(utf16.size))
            assertEquals("Kiwi\t3\t\t\t\r\n", String(saved.bytes, utf16.size, saved.bytes.size - utf16.size, Charsets.UTF_16LE))
        }
        // LF without a final line end, no BOM. zh-CN: LF 且没有结尾换行, 无 BOM.
        val bare = "a,b\n1,2".toByteArray()
        editor(bare, XlsxContract.FORMAT_CSV).use { editor ->
            editor.writeRows(options(), listOf(listOf("x, y", "say \"hi\"")))
            assertEquals("a,b\n1,2\n\"x, y\",\"say \"\"hi\"\"\"\n", String(save(editor).bytes, Charsets.UTF_8))
        }
        // Nothing written: the file is copied as it is. zh-CN: 没有写入时原样复制文件.
        editor(bare, XlsxContract.FORMAT_CSV).use { editor -> assertArrayEquals(bare, save(editor).bytes) }
    }

    @Test
    fun csvEditsAboveTheEndRewriteTheFile() {
        val utf8 = CsvFixtures.utf8Bom()
        editor(utf8, XlsxContract.FORMAT_CSV).use { editor ->
            assertEquals(1, editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"A2","v":"Pear"}]""")))
            assertTrue(editor.materialized)
            val text = String(save(editor).bytes, Charsets.UTF_8)
            val lines = text.removePrefix("\uFEFF").split("\r\n")
            assertTrue("BOM kept", text.startsWith("\uFEFF"))
            assertEquals("Item,Quantity,Price,Paid,Date", lines[0])
            assertEquals("Pear,12,3.5,TRUE,45000", lines[1])
            assertEquals("Total,50,111.5,,", lines[4])
            assertEquals("", lines[5])
        }
    }

    @Test
    fun csvConvertsToOtherFormats() {
        val bytes = "name,price\r\nApple,1.50\r\nBanana,007\r\n".toByteArray()
        // Unedited text goes over verbatim. zh-CN: 未编辑的文本按原文转出.
        editor(bytes, XlsxContract.FORMAT_CSV).use { editor ->
            val tsv = save(editor, XlsxContract.FORMAT_TSV)
            assertEquals(XlsxContract.FORMAT_TSV, tsv.result["format"])
            assertEquals("name\tprice\r\nApple\t1.50\r\nBanana\t007\r\n", String(tsv.bytes, Charsets.UTF_8))
        }
        editor(bytes, XlsxContract.FORMAT_CSV).use { editor ->
            editor.writeRows(options(), listOf(listOf("Cherry", 9.0)))
            open(save(editor, XlsxContract.FORMAT_XLSX).bytes, XlsxContract.FORMAT_XLSX).use { book ->
                assertText("name", cell(book, "A1"), "A1")
                assertNumber(1.5, cell(book, "B2"), "B2")
                assertText("Cherry", cell(book, "A4"), "A4")
                assertNumber(9.0, cell(book, "B4"), "B4")
            }
        }
        // A workbook saved as csv writes its first visible sheet with UTF-8, a BOM and CRLF.
        // zh-CN: 工作簿保存为 csv 时写出第一个可见工作表, 使用 UTF-8, BOM 与 CRLF.
        val workbook = editor(XlsxFixtures.bytes(XlsxFixtures.tables(XlsxContract.FORMAT_XLSX, FixtureData.MULTI_SHEET)), XlsxContract.FORMAT_XLSX)
        workbook.use {
            val csv = save(it, XlsxContract.FORMAT_CSV)
            val text = String(csv.bytes, Charsets.UTF_8)
            assertTrue(text.startsWith("\uFEFFItem,Quantity,Price,Paid,Date\r\nApple,12,3.5,TRUE,"))
            assertEquals(1, (csv.result["warnings"] as List<*>).size)
        }
    }

}

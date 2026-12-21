package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.formula

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.SheetOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.FormulaError
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFCell
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.time.LocalDate

/**
 * Formula evaluation (roadmap P2.4, D14, D57): the save with `evaluate`, `recalc` on a handle ([Evaluator]) and as a
 * `run` operation ([Recalc]), in xlsx and xls.
 * zh-CN: 公式计算 (路线图 P2.4, D14, D57): 带 `evaluate` 的保存, 句柄上的 `recalc` ([Evaluator]) 与作为 `run` 操作的 `recalc` ([Recalc]),
 * 覆盖 xlsx 与 xls.
 */
class EvaluatorTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val workbookFormats = listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)

    private var files = 0

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    /** A formula cell object; `'` stands for `"`. zh-CN: 公式单元格对象; `'` 代表 `"`. */
    private fun f(formula: String): Map<String, Any?> = mapOf(XlsxContract.FIELD_FORMULA to formula.replace('\'', '"'))

    private fun file(bytes: ByteArray, extension: String) = temp.newFile("book-${++files}.$extension").apply { writeBytes(bytes) }

    private fun open(bytes: ByteArray, extension: String, password: String? = null): Book {
        val file = file(bytes, extension)
        return BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name, password = password))
    }

    private class Saved(val bytes: ByteArray, val result: Map<String, Any?>) {
        @Suppress("UNCHECKED_CAST")
        val warnings: List<String> get() = result["warnings"] as List<String>
    }

    private fun save(editor: BookEditor, evaluate: Boolean = true): Saved {
        val out = ByteArrayOutputStream()
        val result = Saver.save(editor, null, null, evaluate, out, temp.newFolder(), null)
        return Saved(out.toByteArray(), result)
    }

    private fun cell(book: Book, ref: String, sheet: Int = 0): CellData? = book.cell(book.sheets[sheet], Ranges.cell(ref, book.limits))

    private fun poi(bytes: ByteArray, format: String): Workbook =
        if (format == XlsxContract.FORMAT_XLS) HSSFWorkbook(ByteArrayInputStream(bytes)) else XSSFWorkbook(ByteArrayInputStream(bytes))

    private fun newWorkbook(format: String): Workbook = if (format == XlsxContract.FORMAT_XLS) HSSFWorkbook() else XSSFWorkbook()

    private fun bytes(workbook: Workbook): ByteArray = ByteArrayOutputStream().also { out -> workbook.use { it.write(out) } }.toByteArray()

    private fun assertNumber(expected: Double, cell: CellData?, label: String) {
        assertEquals("$label type", XlsxContract.CELL_TYPE_NUMBER, cell?.type)
        assertEquals("$label value", expected, cell!!.number, 0.0)
    }

    private fun assertText(expected: String, cell: CellData?, label: String) {
        assertEquals("$label type", XlsxContract.CELL_TYPE_STRING, cell?.type)
        assertEquals("$label value", expected, cell!!.string)
    }

    /** Whether the formula cell [cell] has no cached value. zh-CN: 公式单元格 [cell] 是否没有缓存值. */
    private fun cleared(cell: org.apache.poi.ss.usermodel.Cell): Boolean = when (cell) {
        is XSSFCell -> !cell.ctCell.isSetV
        else -> cell.cachedFormulaResultType == CellType.STRING && cell.stringCellValue.isEmpty()
    }

    /**
     * A workbook built by POI: A1 = 1, B1 = A1*2 with the stale cached value 99.
     * zh-CN: 由 POI 构建的工作簿: A1 = 1, B1 = A1*2, 其缓存值为过时的 99.
     */
    private fun staleBook(format: String): ByteArray {
        val workbook = newWorkbook(format)
        val row = workbook.createSheet("Sheet1").createRow(0)
        row.createCell(0).setCellValue(1.0)
        row.createCell(1).apply {
            setCellFormula("A1*2")
            setCellValue(99.0)
        }
        return bytes(workbook)
    }

    @Test
    fun commonFunctionsAndCrossSheetReferencesAreEvaluatedOnSave() {
        val dateSerial = (LocalDate.of(2025, 1, 31).toEpochDay() + 25569).toDouble()
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                SheetOps(editor).apply(options(XlsxContract.KEY_SHEET_OP to XlsxContract.SHEET_OP_ADD, XlsxContract.KEY_NAME to "Data"))
                editor.writeRows(options(XlsxContract.KEY_SHEET to "Data", XlsxContract.KEY_ROW_START to 1), listOf(listOf(21.0), listOf(4.0)))
                editor.writeRows(
                    options(XlsxContract.KEY_ROW_START to 1),
                    listOf(
                        listOf(1.0, f("SUM(A1:A3)"), null, "a", 10.0),
                        listOf(2.0, f("VLOOKUP('b',D1:E3,2,FALSE)"), null, "b", 20.0),
                        listOf(3.0, f("IF(A1>1,'big','small')"), null, "c", 30.0),
                        listOf(null, f("TEXT(A3,'0.00')")),
                        listOf(null, f("DATE(2025,1,31)")),
                        listOf(null, f("YEAR(B5)*100+MONTH(B5)")),
                        listOf(null, f("TEXT(B5,'yyyy-mm-dd')")),
                        listOf(null, f("Data!A1*2")),
                        listOf(null, f("SUM(Data!A1:A2)")),
                    ),
                )
                assertTrue("$format writes mark the formulas stale", editor.stale)
                val saved = save(editor)
                assertFalse("$format the save evaluated them", editor.stale)
                assertEquals("$format warnings", emptyList<String>(), saved.warnings)
                open(saved.bytes, format).use {
                    assertNumber(6.0, cell(it, "B1"), "$format SUM")
                    assertNumber(20.0, cell(it, "B2"), "$format VLOOKUP")
                    assertText("small", cell(it, "B3"), "$format IF")
                    assertText("3.00", cell(it, "B4"), "$format TEXT")
                    assertNumber(dateSerial, cell(it, "B5"), "$format DATE")
                    assertNumber(202501.0, cell(it, "B6"), "$format YEAR / MONTH")
                    assertText("2025-01-31", cell(it, "B7"), "$format TEXT of a date")
                    assertNumber(42.0, cell(it, "B8"), "$format cross-sheet reference")
                    assertNumber(25.0, cell(it, "B9"), "$format cross-sheet range")
                    assertEquals("$format formula kept", "VLOOKUP(\"b\",D1:E3,2,FALSE)", cell(it, "B2")?.formula)
                }
                if (format == XlsxContract.FORMAT_XLSX) {
                    poi(saved.bytes, format).use { assertFalse("current caches need no recalculation on open", it.forceFormulaRecalculation) }
                }
            }
        }
    }

    @Test
    fun unsupportedFunctionsKeepTheirFormulasWithClearedCaches() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                editor.writeRows(
                    options(XlsxContract.KEY_ROW_START to 1),
                    listOf(
                        listOf(f("INFO('osversion')"), f("SUM(A4,1)")),
                        listOf(f("A1&'x'")),
                        listOf(f("CELL('width',A4)")),
                        listOf(f("1+1")),
                    ),
                )
                val saved = save(editor)
                assertEquals(
                    "$format warnings",
                    listOf(
                        "3 formulas use or depend on functions the plugin cannot evaluate (INFO, CELL); their cached values were cleared " +
                            "and Excel recalculates them on open (the first at 'Sheet1'!A1)",
                    ),
                    saved.warnings,
                )
                poi(saved.bytes, format).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    for (row in 0..2) {
                        val cell = sheet.getRow(row).getCell(0)
                        assertEquals("$format A${row + 1} keeps its formula", CellType.FORMULA, cell.cellType)
                        assertTrue("$format A${row + 1} has no cached value", cleared(cell))
                    }
                    assertEquals("$format formula text", "INFO(\"osversion\")", sheet.getRow(0).getCell(0).cellFormula)
                    assertEquals("$format A4", 2.0, sheet.getRow(3).getCell(0).numericCellValue, 0.0)
                    assertEquals("$format B1", 3.0, sheet.getRow(0).getCell(1).numericCellValue, 0.0)
                    // HSSF reads the flag back inverted (RecalcIdRecord), so only xlsx is checked.
                    // zh-CN: HSSF 读回的标志是反的 (RecalcIdRecord), 因此只检查 xlsx.
                    if (format == XlsxContract.FORMAT_XLSX) assertTrue("$format recalculates on open", workbook.forceFormulaRecalculation)
                }
                open(saved.bytes, format).use {
                    assertEquals("$format A1 formula read back", "INFO(\"osversion\")", cell(it, "A1")?.formula)
                    assertNumber(3.0, cell(it, "B1"), "$format B1 read back")
                }
            }
        }
    }

    @Test
    fun externalReferencesKeepTheirCachedValues() {
        for (format in workbookFormats) {
            val source = newWorkbook(format)
            val other = newWorkbook(format)
            other.createSheet("Sheet1").createRow(0).createCell(0).setCellValue(41.0)
            val row = source.createSheet("Sheet1").createRow(0)
            source.linkExternalWorkbook("other.$format", other)
            row.createCell(0).apply {
                setCellFormula("[other.$format]Sheet1!A1+1")
                setCellValue(42.0)
            }
            other.close()
            BookEditor.of(open(bytes(source), format)).use { editor ->
                editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"A2","v":5},{"ref":"B2","f":"A2*2"}]"""))
                val saved = save(editor)
                assertEquals(
                    "$format warnings",
                    listOf("1 formula refers to other workbooks and was not evaluated; it keeps its cached value (at 'Sheet1'!A1)"),
                    saved.warnings,
                )
                open(saved.bytes, format).use {
                    assertNumber(42.0, cell(it, "A1"), "$format external reference")
                    assertTrue("$format formula kept: ${cell(it, "A1")?.formula}", cell(it, "A1")?.formula.orEmpty().endsWith("Sheet1!A1+1"))
                    assertNumber(10.0, cell(it, "B2"), "$format B2")
                }
            }
        }
    }

    @Test
    fun circularReferencesAreStoredAsValueErrors() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                editor.writeRows(options(XlsxContract.KEY_ROW_START to 1), listOf(listOf(f("A1+1"), f("A1*2"), f("#REF!+1"), f("1/0"))))
                val saved = save(editor)
                assertEquals(
                    "$format warnings",
                    listOf("2 formulas are part of or depend on a circular reference; their cached values are #VALUE! (the first at 'Sheet1'!A1)"),
                    saved.warnings,
                )
                poi(saved.bytes, format).use { workbook ->
                    val row = workbook.getSheetAt(0).getRow(0)
                    val codes = (0..3).map { row.getCell(it).errorCellValue }
                    assertEquals(
                        "$format error codes",
                        listOf(FormulaError.VALUE.code, FormulaError.VALUE.code, FormulaError.REF.code, FormulaError.DIV0.code),
                        codes,
                    )
                }
                open(saved.bytes, format).use {
                    assertEquals("$format A1 type", XlsxContract.CELL_TYPE_ERROR, cell(it, "A1")?.type)
                    assertEquals("$format A1 text", "#VALUE!", cell(it, "A1")?.string)
                    assertEquals("$format C1 text", "#REF!", cell(it, "C1")?.string)
                }
            }
        }
    }

    @Test
    fun recalcUpdatesTheCachesAfterAnEdit() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                editor.writeRows(options(XlsxContract.KEY_ROW_START to 1), listOf(listOf(1.0, f("A1*2"))))
                val first = Evaluator.evaluate(editor)
                assertEquals("$format document", linkedMapOf("formulas" to 1, "evaluated" to 1, "warnings" to emptyList<String>()), first.document())
                assertFalse("$format stale", editor.stale)
                val b1 = { editor.workbook.getSheetAt(0).getRow(0).getCell(1).numericCellValue }
                assertEquals("$format B1", 2.0, b1(), 0.0)
                editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"A1","v":5}]"""))
                assertTrue("$format setCells marks the formulas stale", editor.stale)
                Evaluator.evaluate(editor)
                assertEquals("$format B1 after the edit", 10.0, b1(), 0.0)
                // The editor's own view reads the new cache. zh-CN: 编辑器自身的视图读到新的缓存值.
                assertNumber(10.0, cell(editor.view, "B1"), "$format B1 through the view")
            }
        }
    }

    @Test
    fun withoutEvaluateExcelRecalculatesOnOpen() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                editor.writeRows(options(XlsxContract.KEY_ROW_START to 1), listOf(listOf(1.0, f("A1*2"))))
                val saved = save(editor, evaluate = false)
                assertTrue("$format still stale", editor.stale)
                assertEquals("$format warnings", emptyList<String>(), saved.warnings)
                poi(saved.bytes, format).use { workbook ->
                    val b1 = workbook.getSheetAt(0).getRow(0).getCell(1)
                    assertEquals("$format formula", "A1*2", b1.cellFormula)
                    if (format == XlsxContract.FORMAT_XLSX) {
                        assertTrue("$format no cached value", cleared(b1))
                        assertTrue("$format recalculates on open", workbook.forceFormulaRecalculation)
                    } else {
                        assertEquals("$format no result yet", 0.0, b1.numericCellValue, 0.0)
                    }
                }
                // Converting carries the mark. zh-CN: 转换保留该标记.
                val out = ByteArrayOutputStream()
                Saver.save(editor, XlsxContract.FORMAT_XLSX, null, false, out, temp.newFolder(), null)
                poi(out.toByteArray(), XlsxContract.FORMAT_XLSX).use { assertTrue("$format to xlsx recalculates on open", it.forceFormulaRecalculation) }
            }
        }
    }

    @Test
    fun aWorkbookSavedWithoutValueEditsKeepsItsCaches() {
        for (format in workbookFormats) {
            BookEditor.of(open(staleBook(format), format)).use { editor ->
                assertFalse("$format an opened workbook is current", editor.stale)
                editor.setStyles(options(XlsxContract.KEY_STYLE to """{"font":{"bold":true}}""", XlsxContract.KEY_RANGE to "A1"))
                assertFalse("$format styles do not touch values", editor.stale)
                val styled = save(editor)
                open(styled.bytes, format).use { assertNumber(99.0, cell(it, "B1"), "$format the cached value it came with") }
                editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"C1","v":3}]"""))
                val edited = save(editor)
                open(edited.bytes, format).use { assertNumber(2.0, cell(it, "B1"), "$format evaluated after a value edit") }
            }
        }
    }

    @Test
    fun aCsvOverlayIsImportedOnlyForFormulas() {
        val text = "a,b\n1,2\n"
        open(text.toByteArray(), XlsxContract.FORMAT_CSV).let { book ->
            BookEditor.of(book).use { editor ->
                try {
                    editor.writeRows(options(XlsxContract.KEY_ROW_START to 3), listOf(listOf("x", "y")))
                    val saved = save(editor)
                    assertFalse("rows without formulas leave the file as it is", editor.materialized)
                    assertEquals(text + "x,y\n", String(saved.bytes))
                } finally {
                    editor.source?.close()
                }
            }
        }
        open(text.toByteArray(), XlsxContract.FORMAT_CSV).let { book ->
            BookEditor.of(book).use { editor ->
                try {
                    editor.writeRows(options(XlsxContract.KEY_ROW_START to 3), listOf(listOf(f("A2+B2"))))
                    val saved = save(editor)
                    assertTrue("a formula reads the records of the file", editor.materialized)
                    // Every record is as wide as the used range. zh-CN: 每条记录与已用范围同宽.
                    assertEquals(listOf("a,b", "1,2", "3,"), String(saved.bytes).lines().filter { it.isNotEmpty() })
                } finally {
                    editor.source?.close()
                }
            }
        }
    }

    @Test
    fun theRecalcRunOperationRewritesTheWorkbook() {
        for (format in workbookFormats) {
            val plain = file(staleBook(format), format)
            val out = ByteArrayOutputStream()
            val result = Recalc.run(file(plain.readBytes(), format), plain.name, null, out, temp.newFolder(), null)
            assertEquals("$format result format", format, result["format"])
            assertEquals("$format warnings", emptyList<String>(), result["warnings"])
            open(out.toByteArray(), format).use { assertNumber(2.0, cell(it, "B1"), "$format recalculated") }
            // An encrypted workbook is written back with the same password. zh-CN: 加密工作簿以同一密码写回.
            val encrypted = ByteArrayOutputStream()
            CryptoOps.encrypt(file(plain.readBytes(), format), plain.name, "secret", encrypted, temp.newFolder(), null)
            val again = ByteArrayOutputStream()
            Recalc.run(file(encrypted.toByteArray(), format), plain.name, "secret", again, temp.newFolder(), null)
            expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { open(again.toByteArray(), format).close() }
            open(again.toByteArray(), format, "secret").use { assertNumber(2.0, cell(it, "B1"), "$format recalculated with the password") }
        }
        val csv = "a,b\n1,2\n".toByteArray()
        val out = ByteArrayOutputStream()
        val result = Recalc.run(file(csv, XlsxContract.FORMAT_CSV), "rows.csv", null, out, temp.newFolder(), null)
        assertEquals(XlsxContract.FORMAT_CSV, result["format"])
        assertArrayEquals("a csv file has no formulas and is copied as is", csv, out.toByteArray())
    }

}

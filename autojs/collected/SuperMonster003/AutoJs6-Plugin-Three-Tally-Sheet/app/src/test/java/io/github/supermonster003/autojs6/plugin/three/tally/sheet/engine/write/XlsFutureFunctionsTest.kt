package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.hssf.record.SupBookRecord
import org.apache.poi.hssf.record.aggregates.FormulaRecordAggregate
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.ptg.AreaPtgBase
import org.apache.poi.ss.formula.ptg.FuncVarPtg
import org.apache.poi.ss.formula.ptg.NamePtg
import org.apache.poi.ss.formula.ptg.NameXPtg
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract as C
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream

/**
 * Roadmap Q168 / Q211: functions added since Excel 2007 stored the way Excel stores them. In xls a hidden function name
 * `_xlfn.<NAME>` called as an external function, references in reference class, whichever path wrote the formula
 * (cells, row and column shifts, files written with POI's add-in calls, copies between formats, fill); in xlsx the 2007
 * functions bare and the later ones with the prefix. The files these tests make were also recalculated in Excel 16 and
 * LibreOffice with `.python/office_check.py inspect --recalc` (roadmap appendix F).
 * zh-CN: 路线图 Q168 / Q211: Excel 2007 起新增的函数按 Excel 的方式保存. xls 中为以外部函数形式调用的隐藏函数名称 `_xlfn.<名字>`, 引用为
 * 引用类, 无论公式经哪条路径写入 (单元格, 行列移动, POI 以加载项调用写成的文件, 跨格式复制, 填充); xlsx 中 2007 的函数不带前缀, 之后的
 * 函数带前缀. 这些测试生成的文件也用 `.python/office_check.py inspect --recalc` 在 Excel 16 与 LibreOffice 中重算核对过 (路线图附录 F).
 */
class XlsFutureFunctionsTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(C.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun cells(editor: BookEditor, json: String) = editor.setCells(options(C.KEY_ENTRIES to json))

    private fun rowColumn(editor: BookEditor, kind: String, vararg entries: Pair<String, Any?>) =
        RowColumnOps(editor).apply(options(C.KEY_ROW_COLUMN_OP to kind, *entries))

    private fun save(editor: BookEditor, format: String): ByteArray {
        val out = ByteArrayOutputStream()
        Saver.save(editor, format, null, true, out, temp.newFolder(), null)
        return out.toByteArray()
    }

    private fun poi(bytes: ByteArray, format: String): Workbook =
        if (format == C.FORMAT_XLS) HSSFWorkbook(ByteArrayInputStream(bytes)) else XSSFWorkbook(ByteArrayInputStream(bytes))

    private fun open(bytes: ByteArray, format: String): BookEditor {
        val file = temp.newFile("book-${System.nanoTime()}.$format").apply { writeBytes(bytes) }
        return BookEditor.of(BookOpener.open(file, BookOpener.Request(mode = C.MODE_FULL, displayName = file.name)))
    }

    private fun cell(sheet: Sheet, ref: String): Cell = CellReference(ref).let { sheet.getRow(it.row).getCell(it.col.toInt()) }

    private fun formula(sheet: Sheet, ref: String): String = cell(sheet, ref).cellFormula

    /** The cached result of a formula cell. zh-CN: 公式单元格的缓存结果. */
    private fun result(sheet: Sheet, ref: String): Any = cell(sheet, ref).let {
        if (it.cachedFormulaResultType == CellType.NUMERIC) it.numericCellValue else it.stringCellValue
    }

    private fun tokens(sheet: HSSFSheet, ref: String): Array<Ptg> {
        val at = CellReference(ref)
        val formula = sheet.sheet.cellValueIterator.asSequence().filterIsInstance<FormulaRecordAggregate>()
            .first { it.row == at.row && it.column.toInt() == at.col.toInt() }
        return formula.formulaTokens
    }

    /**
     * Asserts that the formula at [ref] calls exactly [functions] (hidden names, in order) the way Excel encodes them.
     * zh-CN: 断言 [ref] 处的公式恰好按 Excel 的编码调用了 [functions] (隐藏名称, 按顺序).
     */
    private fun assertExcelCalls(workbook: Workbook, ref: String, vararg functions: String, sheetIndex: Int = 0) {
        val hssf = workbook as HSSFWorkbook
        val ptgs = tokens(hssf.getSheetAt(sheetIndex), ref)
        val names = ptgs.filterIsInstance<NamePtg>()
        assertEquals("$ref calls", functions.toList(), names.map { hssf.internalWorkbook.getNameRecord(it.index).nameText })
        for (name in names) {
            val record = hssf.internalWorkbook.getNameRecord(name.index)
            assertEquals("$ref ${record.nameText} flags", 0x000B, record.optionFlag.toInt())
            assertEquals("$ref ${record.nameText} global", 0, record.sheetNumber)
            assertEquals("$ref ${record.nameText} token class", Ptg.CLASS_REF, name.ptgClass)
        }
        assertEquals("$ref external calls", functions.size, ptgs.count { it is FuncVarPtg && it.functionIndex.toInt() == 255 })
        assertFalse("$ref add-in calls", ptgs.any { it is NameXPtg })
        for (area in ptgs.filterIsInstance<AreaPtgBase>()) assertEquals("$ref ${area.toFormulaString()} class", Ptg.CLASS_REF, area.ptgClass)
    }

    private fun noAddIn(workbook: Workbook) =
        assertFalse("no add-in book", (workbook as HSSFWorkbook).internalWorkbook.records.any { it is SupBookRecord && it.isAddInFunctions })

    private val newFunctionCells = """[
        {"ref":"A1","v":3},{"ref":"A2","v":5},
        {"ref":"B1","f":"IFERROR(AVERAGE(A1:A2),0)"},
        {"ref":"B2","f":"=SUMIFS(A1:A2,A1:A2,\">2\")"},
        {"ref":"B3","f":"STDEV.S(A1:A2)"},
        {"ref":"B4","f":"CONCAT(\"a\",\"b\")"},
        {"ref":"B5","f":"iferror(SUMIFS(A1:A2,A1:A2,\">2\"),-1)+1"},
        {"ref":"B6","f":"IF(A1>2,\"IFERROR(\",SUM(A1:A2))"},
        {"ref":"B7","f":"_xlfn.IFERROR(1/0,\"x\")"}
    ]"""

    @Test
    fun xlsCellsCallNewFunctionsTheWayExcelDoes() {
        BookEditor.create(C.FORMAT_XLS).use { editor ->
            cells(editor, newFunctionCells)
            poi(save(editor, C.FORMAT_XLS), C.FORMAT_XLS).use { workbook ->
                val sheet = workbook.getSheetAt(0)
                assertExcelCalls(workbook, "B1", "_xlfn.IFERROR")
                assertExcelCalls(workbook, "B2", "_xlfn.SUMIFS")
                assertExcelCalls(workbook, "B3", "_xlfn.STDEV.S")
                assertExcelCalls(workbook, "B4", "_xlfn.CONCAT")
                assertExcelCalls(workbook, "B5", "_xlfn.IFERROR", "_xlfn.SUMIFS")
                assertExcelCalls(workbook, "B6")
                assertExcelCalls(workbook, "B7", "_xlfn.IFERROR")
                noAddIn(workbook)
                assertEquals("_xlfn.IFERROR(AVERAGE(A1:A2),0)", formula(sheet, "B1"))
                assertEquals("_xlfn.IFERROR(_xlfn.SUMIFS(A1:A2,A1:A2,\">2\"),-1)+1", formula(sheet, "B5"))
                assertEquals("IF(A1>2,\"IFERROR(\",SUM(A1:A2))", formula(sheet, "B6"))
                assertEquals(listOf(4.0, 8.0, Math.sqrt(2.0), "ab", 9.0, "IFERROR(", "x"), (1..7).map { result(sheet, "B$it") })
                // One hidden name per function, however often it is called. zh-CN: 每个函数一个隐藏名称, 无论调用多少次.
                assertEquals(listOf("_xlfn.CONCAT", "_xlfn.IFERROR", "_xlfn.STDEV.S", "_xlfn.SUMIFS"), workbook.allNames.map { it.nameName }.sorted())
            }
        }
    }

    @Test
    fun xlsxStoresExcel2007FunctionsBareAndLaterOnesPrefixed() {
        BookEditor.create(C.FORMAT_XLSX).use { editor ->
            cells(editor, newFunctionCells)
            cells(editor, """[{"ref":"C1","f":"FILTER(A1:A2,A1:A2>3)"},{"ref":"C2","f":"_xlfn.SUM(A1:A2)"}]""")
            poi(save(editor, C.FORMAT_XLSX), C.FORMAT_XLSX).use { workbook ->
                val sheet = workbook.getSheetAt(0)
                assertEquals("IFERROR(AVERAGE(A1:A2),0)", formula(sheet, "B1"))
                assertEquals("SUMIFS(A1:A2,A1:A2,\">2\")", formula(sheet, "B2"))
                assertEquals("_xlfn.STDEV.S(A1:A2)", formula(sheet, "B3"))
                assertEquals("_xlfn.CONCAT(\"a\",\"b\")", formula(sheet, "B4"))
                assertEquals("IFERROR(SUMIFS(A1:A2,A1:A2,\">2\"),-1)+1", formula(sheet, "B5"))
                assertEquals("IFERROR(1/0,\"x\")", formula(sheet, "B7"))
                assertEquals("_xlfn._xlws.FILTER(A1:A2,A1:A2>3)", formula(sheet, "C1"))
                assertEquals("SUM(A1:A2)", formula(sheet, "C2"))
                assertEquals(listOf(4.0, 8.0, Math.sqrt(2.0), "ab", 9.0), (1..5).map { result(sheet, "B$it") })
            }
        }
    }

    @Test
    fun rowAndColumnShiftsKeepTheEncoding() {
        BookEditor.create(C.FORMAT_XLS).use { editor ->
            cells(editor, newFunctionCells)
            rowColumn(editor, C.ROW_COLUMN_OP_INSERT_COLUMNS, C.KEY_AT to 1)
            rowColumn(editor, C.ROW_COLUMN_OP_INSERT_ROWS, C.KEY_AT to 1)
            val bytes = save(editor, C.FORMAT_XLS)
            poi(bytes, C.FORMAT_XLS).use { workbook ->
                val sheet = workbook.getSheetAt(0)
                assertExcelCalls(workbook, "C2", "_xlfn.IFERROR")
                assertExcelCalls(workbook, "C6", "_xlfn.IFERROR", "_xlfn.SUMIFS")
                assertEquals("_xlfn.SUMIFS(B2:B3,B2:B3,\">2\")", formula(sheet, "C3"))
                assertEquals(listOf(4.0, 8.0, Math.sqrt(2.0), "ab", 9.0), (2..6).map { result(sheet, "C$it") })
            }
            // Shifts in a saved file opened again, deleting this time. zh-CN: 在保存后重新打开的文件里移动, 这次是删除.
            open(bytes, C.FORMAT_XLS).use { reopened ->
                rowColumn(reopened, C.ROW_COLUMN_OP_DELETE_COLUMNS, C.KEY_AT to 1)
                rowColumn(reopened, C.ROW_COLUMN_OP_DELETE_ROWS, C.KEY_AT to 1)
                poi(save(reopened, C.FORMAT_XLS), C.FORMAT_XLS).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertExcelCalls(workbook, "B2", "_xlfn.SUMIFS")
                    assertExcelCalls(workbook, "B5", "_xlfn.IFERROR", "_xlfn.SUMIFS")
                    assertEquals("_xlfn.SUMIFS(A1:A2,A1:A2,\">2\")", formula(sheet, "B2"))
                    assertEquals(listOf(4.0, 8.0, Math.sqrt(2.0), "ab", 9.0), (1..5).map { result(sheet, "B$it") })
                    assertEquals(4, workbook.allNames.count())
                }
            }
        }
    }

    @Test
    fun addInCallsWrittenByPoiAreEncodedOnSave() {
        // POI alone writes these as calls into an add-in, as earlier versions of the plugin did, and the array formula
        // as well. zh-CN: 单用 POI 时这些都写成加载项调用 (插件的早期版本也是如此), 数组公式同样.
        val legacy = HSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            sheet.createRow(0).createCell(0).setCellValue(3.0)
            sheet.createRow(1).createCell(0).setCellValue(5.0)
            sheet.getRow(0).createCell(1).cellFormula = "IFERROR(1/0,7)"
            sheet.getRow(1).createCell(1).cellFormula = "COUNTIFS(A1:A2,\">2\")"
            sheet.setArrayFormula("SUMIFS(A1:A2,A1:A2,\">2\")", CellRangeAddress.valueOf("C1:C2"))
            assertTrue(workbook.internalWorkbook.records.any { it is SupBookRecord && it.isAddInFunctions })
            ByteArrayOutputStream().also { workbook.write(it) }.toByteArray()
        }
        open(legacy, C.FORMAT_XLS).use { editor ->
            // Any change makes the save evaluate. zh-CN: 有改动时保存才会计算.
            cells(editor, """[{"ref":"A3","v":1}]""")
            poi(save(editor, C.FORMAT_XLS), C.FORMAT_XLS).use { workbook ->
                val sheet = workbook.getSheetAt(0)
                assertExcelCalls(workbook, "B1", "_xlfn.IFERROR")
                assertExcelCalls(workbook, "B2", "_xlfn.COUNTIFS")
                assertExcelCalls(workbook, "C1", "_xlfn.SUMIFS")
                assertEquals(listOf(7.0, 2.0, 8.0, 8.0), listOf("B1", "B2", "C1", "C2").map { result(sheet, it) })
                assertTrue("C2 still in the array", cell(sheet, "C2").isPartOfArrayFormulaGroup)
                assertEquals("C1:C2", cell(sheet, "C2").arrayFormulaRange.formatAsString())
            }
        }
    }

    @Test
    fun copiesBetweenFormatsStoreTheTargetsForm() {
        BookEditor.create(C.FORMAT_XLS).use { editor ->
            cells(editor, newFunctionCells)
            poi(save(editor, C.FORMAT_XLSX), C.FORMAT_XLSX).use { workbook ->
                val sheet = workbook.getSheetAt(0)
                assertEquals("IFERROR(AVERAGE(A1:A2),0)", formula(sheet, "B1"))
                assertEquals("_xlfn.STDEV.S(A1:A2)", formula(sheet, "B3"))
                assertEquals("IFERROR(SUMIFS(A1:A2,A1:A2,\">2\"),-1)+1", formula(sheet, "B5"))
            }
        }
        BookEditor.create(C.FORMAT_XLSX).use { editor ->
            cells(editor, newFunctionCells)
            poi(save(editor, C.FORMAT_XLS), C.FORMAT_XLS).use { workbook ->
                assertExcelCalls(workbook, "B1", "_xlfn.IFERROR")
                assertExcelCalls(workbook, "B3", "_xlfn.STDEV.S")
                assertExcelCalls(workbook, "B5", "_xlfn.IFERROR", "_xlfn.SUMIFS")
                noAddIn(workbook)
                assertEquals(listOf(4.0, 8.0, Math.sqrt(2.0), "ab", 9.0), (1..5).map { result(workbook.getSheetAt(0), "B$it") })
            }
        }
    }

    @Test
    fun fillRewritesKeepTheEncoding() {
        val support = FillTestSupport(temp)
        val editor = support.editor(C.FORMAT_XLS) { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            FillTestSupport.set(sheet, "B2", "{{>values}}{{.}}{{/values}}")
            // An add-in call as POI writes it, and a hidden name as the plugin writes it. zh-CN: POI 写成的加载项调用, 以及插件写成的隐藏名称.
            FillTestSupport.set(sheet, "C2", "=IFERROR(SUM(B2:B2),0)")
            FillTestSupport.set(sheet, "D2", "=" + XlsFutureFunctions.prepare(workbook, "SUMIFS(B2:B2,B2:B2,\">1\")"))
        }
        editor.use {
            support.fill(it, mapOf("values" to listOf(1.0, 2.0, 3.0)))
            support.saved(it, C.FORMAT_XLS).use { workbook ->
                val sheet = workbook.getSheetAt(0)
                assertEquals("_xlfn.IFERROR(SUM(B2:D2),0)", formula(sheet, "E2"))
                assertEquals("_xlfn.SUMIFS(B2:D2,B2:D2,\">1\")", formula(sheet, "F2"))
                assertExcelCalls(workbook, "E2", "_xlfn.IFERROR")
                assertExcelCalls(workbook, "F2", "_xlfn.SUMIFS")
                assertEquals(listOf(6.0, 5.0), listOf("E2", "F2").map { ref -> result(sheet, ref) })
            }
        }
    }

}

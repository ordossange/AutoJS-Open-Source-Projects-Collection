package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.hssf.usermodel.HSSFFont
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.Font
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFFont
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract as C
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream

/**
 * The layout keys of `writeRows` (host contract "Layout on writeRows", roadmap D64, appendix D Q22 (b)) as the host
 * sends them: on the last chunk of a sheet's write, with `from` and `hasHeader`; each case runs on xlsx and xls, saved
 * and opened again with POI.
 * zh-CN: 宿主所发送的 `writeRows` 版式键 (宿主契约 "Layout on writeRows", 路线图 D64, 附录 D Q22 (b)): 随一个工作表的写入的最后一块发送,
 * 带 `from` 与 `hasHeader`; 每个用例都在 xlsx 与 xls 上运行, 保存后用 POI 重新打开核对.
 */
class WriteLayoutTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val workbookFormats = listOf(C.FORMAT_XLSX, C.FORMAT_XLS)

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(C.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun saved(editor: BookEditor, format: String, check: (Workbook) -> Unit) {
        val out = ByteArrayOutputStream()
        Saver.save(editor, format, null, true, out, temp.newFolder(), null)
        val bytes = out.toByteArray()
        (if (format == C.FORMAT_XLS) HSSFWorkbook(ByteArrayInputStream(bytes)) else XSSFWorkbook(ByteArrayInputStream(bytes))).use(check)
    }

    private fun cellAt(sheet: Sheet, ref: String): Cell? = CellReference(ref).let { sheet.getRow(it.row)?.getCell(it.col.toInt()) }

    private fun style(sheet: Sheet, ref: String): CellStyle = cellAt(sheet, ref)?.cellStyle ?: sheet.workbook.getCellStyleAt(0)

    private fun font(sheet: Sheet, ref: String): Font = sheet.workbook.getFontAt(style(sheet, ref).fontIndex)

    private fun rgb(workbook: Workbook, font: Font): String? = when (font) {
        is XSSFFont -> font.xssfColor?.rgb?.joinToString("") { "%02X".format(it) }
        is HSSFFont -> font.getHSSFColor(workbook as HSSFWorkbook)?.triplet?.joinToString("") { "%02X".format(it) }
        else -> null
    }

    private fun autoFilter(sheet: Sheet): String? = when (sheet) {
        is XSSFSheet -> sheet.ctWorksheet.takeIf { it.isSetAutoFilter }?.autoFilter?.ref
        else -> sheet.workbook.allNames.firstOrNull { it.sheetIndex == sheet.workbook.getSheetIndex(sheet) && it.nameName == "_FilterDatabase" }
            ?.refersToFormula?.substringAfterLast('!')?.replace("$", "")
    }

    private val defaultWidth = 8 * 256

    @Test
    fun theLayoutAppliesToTheWrittenBlockInTheContractOrder() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                // First chunk: the header row and one row; the layout travels with the last chunk only.
                // zh-CN: 第一块: 表头行与一行; 版式只随最后一块发送.
                assertEquals(
                    2,
                    editor.writeRows(
                        options(C.KEY_ROW_START to 1, C.KEY_HEADER to true, C.KEY_HEADER_NAMES to arrayOf("Name", "Qty", "When"), C.KEY_DATE_FORMAT to "yyyy-mm-dd"),
                        listOf(listOf("alpha", 1.5, RowDate(0.0))),
                    ),
                )
                val answered = editor.writeRows(
                    options(
                        C.KEY_ROW_START to 3,
                        C.KEY_DATE_FORMAT to "yyyy-mm-dd",
                        C.KEY_STYLES to """{"header":{"font":{"bold":true},"fill":"#FFFF00"},"body":{"font":{"italic":true}},"columns":{"B":{"numFmt":"0.00","font":{"color":"#FF0000"}}}}""",
                        C.KEY_COLUMN_WIDTHS to """{"A":20,"C":"auto"}""",
                        C.KEY_ROW_HEIGHTS to """{"1":24}""",
                        C.KEY_MERGES to """["E1:F1"]""",
                        C.KEY_FREEZE to """{"rows":1,"cols":0}""",
                        C.KEY_AUTO_FILTER to C.AUTO_FILTER_USED_RANGE,
                        C.KEY_FROM to 1,
                        C.KEY_HAS_HEADER to true,
                    ),
                    listOf(listOf("beta, a much longer name", 2.25, RowDate(86_400_000.0)), listOf("gamma", 3.0, RowDate(172_800_000.0))),
                )
                assertEquals("$format rowCount keeps the rows of the chunk", 2, answered)
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    // Step 3 (header) over step 2 (column B) over nothing: the header row is not body.
                    // zh-CN: 第 3 步 (表头) 叠加在第 2 步 (B 列) 之上: 表头行不属于 body.
                    assertTrue("$format A1 bold", font(sheet, "A1").bold)
                    assertFalse("$format A1 is no body cell", font(sheet, "A1").italic)
                    assertEquals("$format A1 fill", FillPatternType.SOLID_FOREGROUND, style(sheet, "A1").fillPattern)
                    assertTrue("$format B1 bold", font(sheet, "B1").bold)
                    assertEquals("$format B1 keeps the column color", "FF0000", rgb(workbook, font(sheet, "B1")))
                    assertEquals("$format B1 number format of the column", "0.00", style(sheet, "B1").dataFormatString)
                    // Step 1 (body) under step 2 (column B).
                    // zh-CN: 第 1 步 (body) 在第 2 步 (B 列) 之下.
                    for (ref in listOf("A2", "A4", "C3")) {
                        assertTrue("$format $ref italic", font(sheet, ref).italic)
                        assertFalse("$format $ref not bold", font(sheet, ref).bold)
                        assertEquals("$format $ref no fill", FillPatternType.NO_FILL, style(sheet, ref).fillPattern)
                    }
                    assertTrue("$format B3 italic and red", font(sheet, "B3").italic && rgb(workbook, font(sheet, "B3")) == "FF0000")
                    assertEquals("$format B3 number format", "0.00", style(sheet, "B3").dataFormatString)
                    assertEquals("$format dates keep their format under styles.body", "yyyy-mm-dd", style(sheet, "C2").dataFormatString)
                    assertEquals("$format dates of the last chunk too", "yyyy-mm-dd", style(sheet, "C4").dataFormatString)
                    assertEquals("$format width A", 20 * 256, sheet.getColumnWidth(0))
                    assertTrue("$format auto width C", sheet.getColumnWidth(2) != defaultWidth)
                    assertEquals("$format width B untouched", sheet.defaultColumnWidth * 256, sheet.getColumnWidth(1))
                    assertEquals("$format row height", 24f, sheet.getRow(0).heightInPoints, 0f)
                    assertEquals("$format merges", listOf("E1:F1"), sheet.mergedRegions.map { it.formatAsString() })
                    assertEquals("$format frozen rows", 1, sheet.paneInformation.horizontalSplitPosition.toInt())
                    assertEquals("$format the '*' filter is the block", "A1:C4", autoFilter(sheet))
                }
            }
        }
    }

    @Test
    fun theStarKeysCoverTheBlockToTheLastUsedColumnOfTheSheet() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                editor.writeRows(options(C.KEY_ROW_START to 1), listOf(listOf("a", "b", "c", "d", "a wide fifth column"), listOf(1.0, 2.0, 3.0, 4.0, 5.0)))
                editor.writeRows(
                    options(
                        C.KEY_ROW_START to 4,
                        C.KEY_STYLES to """{"body":{"fill":"#00FF00"}}""",
                        C.KEY_COLUMN_WIDTHS to """{"*":"auto"}""",
                        C.KEY_AUTO_FILTER to C.AUTO_FILTER_USED_RANGE,
                        C.KEY_FROM to 4,
                        C.KEY_HAS_HEADER to false,
                    ),
                    listOf(listOf("x", "y with a much longer text"), listOf("z")),
                )
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format the '*' filter spans the used columns of the sheet", "A4:E5", autoFilter(sheet))
                    for (ref in listOf("A4", "E4", "B5", "E5")) assertEquals("$format $ref in the block", FillPatternType.SOLID_FOREGROUND, style(sheet, ref).fillPattern)
                    for (ref in listOf("A1", "E2", "A3", "A6")) assertEquals("$format $ref outside the block", FillPatternType.NO_FILL, style(sheet, ref).fillPattern)
                    assertNull("$format row 3 stays empty", sheet.getRow(2))
                    for (column in 0..4) assertTrue("$format '*' width of column $column", sheet.getColumnWidth(column) != defaultWidth)
                    assertTrue("$format column F is not in the block", sheet.getColumnWidth(5) == sheet.defaultColumnWidth * 256)
                }
            }
        }
    }

    @Test
    fun anEmptyBlockSkipsTheBlockStepsAndKeepsTheOthers() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                editor.writeRows(options(C.KEY_ROW_START to 1), listOf(listOf("kept", 1.0), listOf("kept", 2.0)))
                val layout = arrayOf(
                    C.KEY_STYLES to """{"header":{"font":{"bold":true}},"body":{"fill":"#00FF00"},"columns":{"A":{"font":{"italic":true}}}}""",
                    C.KEY_COLUMN_WIDTHS to """{"*":"auto"}""",
                    C.KEY_ROW_HEIGHTS to """{"3":30}""",
                    C.KEY_FREEZE to """{"rows":2,"cols":1}""",
                    C.KEY_AUTO_FILTER to C.AUTO_FILTER_USED_RANGE,
                    C.KEY_FROM to 3,
                    C.KEY_HAS_HEADER to false,
                )
                // The empty chunk the host sends when a sheet gets no rows.
                // zh-CN: 工作表没有行时宿主发送的空块.
                assertEquals(0, editor.writeRows(options(C.KEY_ROW_START to 3, *layout), emptyList()))
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    for (ref in listOf("A1", "B2")) {
                        assertEquals("$format $ref keeps its fill", FillPatternType.NO_FILL, style(sheet, ref).fillPattern)
                        assertFalse("$format $ref keeps its font", font(sheet, ref).italic || font(sheet, ref).bold)
                    }
                    assertNull("$format no filter", autoFilter(sheet))
                    assertEquals("$format no '*' width", sheet.defaultColumnWidth * 256, sheet.getColumnWidth(0))
                    assertEquals("$format row height still applies", 30f, sheet.getRow(2).heightInPoints, 0f)
                    assertEquals("$format freeze still applies", listOf(2, 1), sheet.paneInformation.let { listOf(it.horizontalSplitPosition.toInt(), it.verticalSplitPosition.toInt()) })
                }
            }
            // A header row alone: no body, the header and column styles apply.
            // zh-CN: 只有表头行: 没有 body, 表头与列样式照常应用.
            BookEditor.create(format).use { editor ->
                editor.writeRows(
                    options(
                        C.KEY_ROW_START to 1,
                        C.KEY_HEADER to true,
                        C.KEY_HEADER_NAMES to arrayOf("Name", "Qty"),
                        C.KEY_STYLES to """{"header":{"font":{"bold":true}},"body":{"fill":"#00FF00"},"columns":{"B":{"font":{"italic":true}}}}""",
                        C.KEY_FROM to 1,
                        C.KEY_HAS_HEADER to true,
                    ),
                    emptyList(),
                )
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertTrue("$format header bold", font(sheet, "A1").bold && font(sheet, "B1").bold)
                    assertTrue("$format column B over the header row", font(sheet, "B1").italic)
                    assertEquals("$format no body", FillPatternType.NO_FILL, style(sheet, "A1").fillPattern)
                    assertNull("$format no row below the header", sheet.getRow(1))
                }
            }
        }
    }

    @Test
    fun withoutLayoutKeysFromAndHasHeaderChangeNothing() {
        BookEditor.create(C.FORMAT_XLSX).use { editor ->
            editor.writeRows(options(C.KEY_ROW_START to 1, C.KEY_FROM to 1, C.KEY_HAS_HEADER to true), listOf(listOf("a", 1.0)))
            saved(editor, C.FORMAT_XLSX) { workbook ->
                val sheet = workbook.getSheetAt(0)
                assertNull(autoFilter(sheet))
                assertFalse(font(sheet, "A1").bold)
            }
        }
    }

    @Test
    fun aMalformedLayoutFailsBeforeAnyRowIsWritten() {
        val malformed = listOf(
            XlsxErrorCodes.INVALID_ARGUMENT to arrayOf(C.KEY_STYLES to """{"body":{"glow":true}}"""),
            XlsxErrorCodes.INVALID_ARGUMENT to arrayOf(C.KEY_STYLES to """{"footer":{"fill":"#FF0000"}}"""),
            XlsxErrorCodes.INVALID_ARGUMENT to arrayOf(C.KEY_STYLES to """{"columns":{"1A":{"fill":"#FF0000"}}}"""),
            XlsxErrorCodes.INVALID_ARGUMENT to arrayOf(C.KEY_COLUMN_WIDTHS to """{"*":"auto","A":3}"""),
            XlsxErrorCodes.INVALID_ARGUMENT to arrayOf(C.KEY_COLUMN_WIDTHS to """{"A":300}"""),
            XlsxErrorCodes.INVALID_ARGUMENT to arrayOf(C.KEY_ROW_HEIGHTS to """{"x":10}"""),
            XlsxErrorCodes.RANGE_INVALID to arrayOf(C.KEY_ROW_HEIGHTS to """{"0":10}"""),
            XlsxErrorCodes.INVALID_ARGUMENT to arrayOf(C.KEY_ROW_HEIGHTS to """{"1":410}"""),
            XlsxErrorCodes.RANGE_INVALID to arrayOf(C.KEY_MERGES to """["A0:B1"]"""),
            XlsxErrorCodes.INVALID_ARGUMENT to arrayOf(C.KEY_MERGES to """[3]"""),
            XlsxErrorCodes.INVALID_ARGUMENT to arrayOf(C.KEY_FREEZE to """{"rows":-1,"cols":0}"""),
            XlsxErrorCodes.RANGE_INVALID to arrayOf(C.KEY_AUTO_FILTER to "A1:B"),
            XlsxErrorCodes.RANGE_INVALID to arrayOf(C.KEY_AUTO_FILTER to "*", C.KEY_FROM to 0),
        )
        for (format in workbookFormats) {
            for ((code, keys) in malformed) {
                BookEditor.create(format).use { editor ->
                    val failure = expectFailure(code) { editor.writeRows(options(C.KEY_ROW_START to 1, *keys), listOf(listOf("a", 1.0))) }
                    assertEquals("$format ${keys.toList()} names the sheet", "Sheet1", failure.sheet)
                    assertNull("$format ${keys.toList()} wrote no row", editor.workbook.getSheetAt(0).getRow(0))
                }
            }
            // A merge that cannot be applied fails after the rows, like setSheetProps; the host then discards the output.
            // zh-CN: 无法应用的合并在写入行之后失败, 与 setSheetProps 相同; 宿主随后丢弃输出.
            BookEditor.create(format).use { editor ->
                val failure = expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) {
                    editor.writeRows(options(C.KEY_ROW_START to 1, C.KEY_MERGES to """["A1:B1","B1:C2"]""", C.KEY_FROM to 1), listOf(listOf("a", 1.0)))
                }
                assertEquals("Sheet1", failure.sheet)
            }
        }
    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.SheetProps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.hssf.usermodel.HSSFFont
import org.apache.poi.hssf.usermodel.HSSFPicture
import org.apache.poi.hssf.usermodel.HSSFRichTextString
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.SpreadsheetVersion
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.ClientAnchor
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.Font
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.IndexedColors
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.VerticalAlignment
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.AreaReference
import org.apache.poi.ss.util.CellAddress
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellRangeAddressList
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFFont
import org.apache.poi.xssf.usermodel.XSSFPicture
import org.apache.poi.xssf.usermodel.XSSFRichTextString
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract as C
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream

/**
 * The editing side of roadmap P2.3 (stage 2): every style class, sheet properties and pictures, sheet operations, row
 * and column operations (moving cells, formulas, merges, comments, links, pictures, column widths, filters, tables
 * and validations), clear and sort, and saving across xlsx and xls; each written, saved and opened again with POI.
 * zh-CN: 路线图 P2.3 的编辑一侧 (阶段 2): 全部样式类别, 工作表属性与图片, 工作表操作, 行列操作 (移动单元格, 公式, 合并区域, 批注, 链接,
 * 图片, 列宽, 筛选, 表格与有效性), 清除与排序, 以及 xlsx 与 xls 之间的保存; 每项都写入, 保存后用 POI 重新打开核对.
 */
class SheetEditTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val workbookFormats = listOf(C.FORMAT_XLSX, C.FORMAT_XLS)

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(C.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun props(editor: BookEditor, prop: String, vararg entries: Pair<String, Any?>) = SheetProps(editor).apply(options(C.KEY_PROP to prop, *entries))

    private fun rowColumn(editor: BookEditor, kind: String, vararg entries: Pair<String, Any?>) =
        RowColumnOps(editor).apply(options(C.KEY_ROW_COLUMN_OP to kind, *entries))

    private fun sheetOp(editor: BookEditor, kind: String, vararg entries: Pair<String, Any?>) = SheetOps(editor).apply(options(C.KEY_SHEET_OP to kind, *entries))

    private fun write(editor: BookEditor, rows: List<List<Any?>>, vararg entries: Pair<String, Any?>) =
        editor.writeRows(options(C.KEY_ROW_START to 1, *entries), rows)

    private fun cells(editor: BookEditor, json: String, vararg entries: Pair<String, Any?>) = editor.setCells(options(C.KEY_ENTRIES to json, *entries))

    private class Saved(val bytes: ByteArray, val warnings: List<String>)

    private fun save(editor: BookEditor, format: String): Saved {
        val out = ByteArrayOutputStream()
        val result = Saver.save(editor, format, null, true, out, temp.newFolder(), null)
        return Saved(out.toByteArray(), (result["warnings"] as List<*>).map { it.toString() })
    }

    private fun poi(bytes: ByteArray, format: String): Workbook =
        if (format == C.FORMAT_XLS) HSSFWorkbook(ByteArrayInputStream(bytes)) else XSSFWorkbook(ByteArrayInputStream(bytes))

    /** Saves [editor] as [format] and hands the output to [check] as a POI workbook. zh-CN: 把 [editor] 保存为 [format], 以 POI 工作簿交给 [check]. */
    private fun saved(editor: BookEditor, format: String, check: (Workbook) -> Unit) = poi(save(editor, format).bytes, format).use(check)

    private fun cellAt(sheet: Sheet, ref: String): Cell? = CellReference(ref).let { sheet.getRow(it.row)?.getCell(it.col.toInt()) }

    /** Number, text, boolean, `=formula`, or null for a blank or missing cell. zh-CN: 数字, 文本, 布尔, `=公式`, 空白或缺失单元格为 null. */
    private fun value(sheet: Sheet, ref: String): Any? {
        val cell = cellAt(sheet, ref) ?: return null
        return when (cell.cellType) {
            CellType.NUMERIC -> cell.numericCellValue
            CellType.STRING -> cell.stringCellValue.ifEmpty { null }
            CellType.BOOLEAN -> cell.booleanCellValue
            CellType.FORMULA -> "=" + cell.cellFormula
            else -> null
        }
    }

    private fun column(sheet: Sheet, column: String, rows: IntRange): List<Any?> = rows.map { value(sheet, "$column$it") }

    private fun merges(sheet: Sheet): List<String> = sheet.mergedRegions.map { it.formatAsString() }.sorted()

    private fun comment(sheet: Sheet, ref: String): String? = sheet.getCellComment(CellAddress(ref))?.string?.string

    private fun commentRefs(sheet: Sheet): List<String> = sheet.cellComments.keys.map { it.formatAsString() }.sorted()

    private fun linkRefs(sheet: Sheet): List<String> = sheet.hyperlinkList.map { CellAddress(it.firstRow, it.firstColumn).formatAsString() }.sorted()

    private fun pictures(sheet: Sheet): List<ClientAnchor> = when (sheet) {
        is XSSFSheet -> sheet.drawingPatriarch?.shapes.orEmpty().filterIsInstance<XSSFPicture>().map { it.clientAnchor }
        is HSSFSheet -> sheet.drawingPatriarch?.children.orEmpty().filterIsInstance<HSSFPicture>().map { it.anchor as ClientAnchor }
        else -> emptyList()
    }

    /** The first cell of each picture, as `A1`. zh-CN: 每张图片的首个单元格, 写作 `A1`. */
    private fun pictureCells(sheet: Sheet): List<String> = pictures(sheet).map { CellAddress(it.row1, it.col1.toInt()).formatAsString() }

    private fun autoFilter(sheet: Sheet): String? = when (sheet) {
        is XSSFSheet -> sheet.ctWorksheet.takeIf { it.isSetAutoFilter }?.autoFilter?.ref
        else -> sheet.workbook.allNames.firstOrNull { it.sheetIndex == sheet.workbook.getSheetIndex(sheet) && it.nameName == "_FilterDatabase" }
            ?.refersToFormula?.substringAfterLast('!')?.replace("$", "")
    }

    private fun rgb(workbook: Workbook, font: Font): String? = when (font) {
        is XSSFFont -> font.xssfColor?.rgb?.joinToString("") { "%02X".format(it) }
        is HSSFFont -> font.getHSSFColor(workbook as HSSFWorkbook)?.triplet?.joinToString("") { "%02X".format(it) }
        else -> null
    }

    @Test
    fun everyStyleClassIsWrittenAndReadBack() {
        val full = """{"font":{"name":"Arial","size":14,"bold":true,"italic":true,"underline":"double","strike":true,"color":"#FF0000"},""" +
            """"fill":"#FFFF00","border":{"top":{"style":"thick","color":"#0000FF"},"bottom":"dashed","left":"double","right":"hair"},""" +
            """"align":"left","valign":"top","wrap":true,"numFmt":"0.00%","indent":3,"rotation":45}"""
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                write(editor, listOf(listOf(0.25, 1.0, 2.0)))
                editor.setStyles(options(C.KEY_STYLE to full, C.KEY_RANGE to "A1"))
                editor.setStyles(options(C.KEY_STYLE to """{"rotation":255,"align":"centerAcross","valign":"distributed"}""", C.KEY_RANGE to "B1"))
                editor.setStyles(options(C.KEY_STYLE to """{"rotation":-30,"fill":"none","border":"mediumDashDotDot"}""", C.KEY_RANGE to "C1"))
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    val a1 = cellAt(sheet, "A1")!!.cellStyle
                    val font = workbook.getFontAt(a1.fontIndex)
                    assertEquals("$format font name", "Arial", font.fontName)
                    assertEquals("$format font size", 14, font.fontHeightInPoints.toInt())
                    assertTrue("$format bold / italic / strike", font.bold && font.italic && font.strikeout)
                    assertEquals("$format underline", Font.U_DOUBLE, font.underline)
                    assertEquals("$format font color", "FF0000", rgb(workbook, font))
                    assertEquals("$format fill", FillPatternType.SOLID_FOREGROUND, a1.fillPattern)
                    assertEquals("$format fill color", if (format == C.FORMAT_XLS) IndexedColors.YELLOW.index else IndexedColors.AUTOMATIC.index, if (format == C.FORMAT_XLS) a1.fillForegroundColor else IndexedColors.AUTOMATIC.index)
                    if (a1 is XSSFCellStyle) assertArrayEquals(byteArrayOf(-1, -1, 0), a1.fillForegroundXSSFColor.rgb)
                    assertEquals("$format borders", listOf(BorderStyle.THICK, BorderStyle.DASHED, BorderStyle.DOUBLE, BorderStyle.HAIR), listOf(a1.borderTop, a1.borderBottom, a1.borderLeft, a1.borderRight))
                    if (a1 is XSSFCellStyle) {
                        assertArrayEquals(byteArrayOf(0, 0, -1), a1.topBorderXSSFColor.rgb)
                    } else {
                        assertEquals("$format top border color", IndexedColors.BLUE.index, a1.topBorderColor)
                    }
                    assertEquals(HorizontalAlignment.LEFT, a1.alignment)
                    assertEquals(VerticalAlignment.TOP, a1.verticalAlignment)
                    assertTrue("$format wrap", a1.wrapText)
                    assertEquals("0.00%", a1.dataFormatString)
                    assertEquals(3, a1.indention.toInt())
                    assertEquals(45, a1.rotation.toInt())
                    val b1 = cellAt(sheet, "B1")!!.cellStyle
                    assertEquals("$format vertical text", 255, b1.rotation.toInt())
                    assertEquals(HorizontalAlignment.CENTER_SELECTION, b1.alignment)
                    assertEquals(VerticalAlignment.DISTRIBUTED, b1.verticalAlignment)
                    val c1 = cellAt(sheet, "C1")!!.cellStyle
                    // XSSF stores -30 degrees as 120 (90 + 30), HSSF as -30. zh-CN: XSSF 把 -30 度存为 120 (90 + 30), HSSF 存为 -30.
                    assertEquals("$format rotation -30", if (format == C.FORMAT_XLS) -30 else 120, c1.rotation.toInt())
                    assertEquals(FillPatternType.NO_FILL, c1.fillPattern)
                    assertEquals(BorderStyle.MEDIUM_DASH_DOT_DOT, c1.borderLeft)
                }
            }
        }
    }

    @Test
    fun sheetPropertiesAndPicturesAreWrittenAndReadBack() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                write(editor, listOf(listOf("Name", "Value", "Note"), listOf("alpha", 1.0, "a much longer note that widens its column"), listOf("beta", 2.0, "short")))
                props(editor, C.PROP_COLUMN_WIDTH, C.KEY_COLUMN to "A", C.KEY_WIDTH to 20.0)
                props(editor, C.PROP_COLUMN_WIDTH, C.KEY_COLUMN to "C", C.KEY_AUTO_WIDTH to true)
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { props(editor, C.PROP_COLUMN_WIDTH, C.KEY_COLUMN to "B", C.KEY_WIDTH to 300.0) }
                props(editor, C.PROP_ROW_HEIGHT, C.KEY_ROW to 2, C.KEY_HEIGHT to 30.0)
                props(editor, C.PROP_MERGE, C.KEY_RANGE to "D1:E2")
                props(editor, C.PROP_MERGE, C.KEY_RANGE to "G1:H1")
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { props(editor, C.PROP_MERGE, C.KEY_RANGE to "E2:F3") }
                props(editor, C.PROP_UNMERGE, C.KEY_RANGE to "G1")
                props(editor, C.PROP_FREEZE, C.KEY_ROWS to 1, C.KEY_COLS to 1)
                props(editor, C.PROP_AUTO_FILTER, C.KEY_RANGE to "A1:C3")
                props(editor, C.PROP_HYPERLINK, C.KEY_REF to "A5", C.KEY_URL to "https://example.com/x", C.KEY_LABEL to "Example")
                props(editor, C.PROP_HYPERLINK, C.KEY_REF to "B5", C.KEY_URL to "#Sheet1!C3")
                props(editor, C.PROP_HYPERLINK, C.KEY_REF to "C5", C.KEY_URL to "mailto:qa@example.com")
                props(editor, C.PROP_COMMENT, C.KEY_REF to "B2", C.KEY_TEXT to "check", C.KEY_AUTHOR to "QA")
                props(editor, C.PROP_COMMENT, C.KEY_REF to "B3", C.KEY_TEXT to "gone")
                props(editor, C.PROP_COMMENT, C.KEY_REF to "B3", C.KEY_TEXT to "")
                SheetProps(editor).addImage(options(C.KEY_ANCHOR_FROM to "D4", C.KEY_WIDTH to 64.0, C.KEY_HEIGHT to 32.0), AwtFreeScenario.PNG)
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format width A", 20 * 256, sheet.getColumnWidth(0))
                    assertTrue("$format autoWidth C widens", sheet.getColumnWidth(2) > 20 * 256)
                    assertEquals("$format row height", 30f, sheet.getRow(1).heightInPoints, 0f)
                    assertEquals("$format merges", listOf("D1:E2"), merges(sheet))
                    val pane = sheet.paneInformation
                    assertTrue("$format frozen", pane.isFreezePane)
                    assertEquals("$format frozen rows / cols", listOf(1, 1), listOf(pane.horizontalSplitPosition.toInt(), pane.verticalSplitPosition.toInt()))
                    assertEquals("$format filter", "A1:C3", autoFilter(sheet))
                    assertEquals("$format label", "Example", value(sheet, "A5"))
                    val links = sheet.hyperlinkList.associateBy { CellAddress(it.firstRow, it.firstColumn).formatAsString() }
                    assertEquals(HyperlinkType.URL, links.getValue("A5").type)
                    assertEquals("https://example.com/x", links.getValue("A5").address)
                    assertEquals(HyperlinkType.DOCUMENT, links.getValue("B5").type)
                    assertEquals(HyperlinkType.EMAIL, links.getValue("C5").type)
                    assertEquals("$format url shown in an empty cell", "#Sheet1!C3", value(sheet, "B5"))
                    assertEquals("check", comment(sheet, "B2"))
                    assertEquals("QA", sheet.getCellComment(CellAddress("B2")).author)
                    assertNull("$format empty text removes the comment", comment(sheet, "B3"))
                    assertEquals("$format picture", listOf("D4"), pictureCells(sheet))
                }
            }
        }
    }

    @Test
    fun sheetOperations() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                write(editor, listOf(listOf(1.0)))
                assertEquals(2, sheetOp(editor, C.SHEET_OP_ADD, C.KEY_NAME to "Data"))
                assertEquals(1, sheetOp(editor, C.SHEET_OP_ADD, C.KEY_NAME to "First", C.KEY_INDEX to 1))
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { sheetOp(editor, C.SHEET_OP_ADD, C.KEY_NAME to "data") }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { sheetOp(editor, C.SHEET_OP_ADD, C.KEY_NAME to "x".repeat(32)) }
                cells(editor, """[{"ref":"A1","v":21}]""", C.KEY_SHEET to "Data")
                cells(editor, """[{"ref":"B1","f":"Data!A1*2"}]""", C.KEY_SHEET to "Sheet1")
                assertEquals(3, sheetOp(editor, C.SHEET_OP_RENAME, C.KEY_SHEET to "Data", C.KEY_NAME to "Values"))
                // A link, comment and picture added since the workbook was made travel with the copy.
                // zh-CN: 工作簿生成之后新增的链接, 批注与图片随副本一起复制.
                props(editor, C.PROP_HYPERLINK, C.KEY_SHEET to "Sheet1", C.KEY_REF to "C1", C.KEY_URL to "https://example.com/copy")
                props(editor, C.PROP_COMMENT, C.KEY_SHEET to "Sheet1", C.KEY_REF to "D1", C.KEY_TEXT to "copied note")
                SheetProps(editor).addImage(options(C.KEY_SHEET to "Sheet1", C.KEY_ANCHOR_FROM to "E2", C.KEY_WIDTH to 20.0), AwtFreeScenario.PNG)
                assertEquals(4, sheetOp(editor, C.SHEET_OP_COPY, C.KEY_SHEET to "Sheet1", C.KEY_NAME to "Copy"))
                assertEquals(1, sheetOp(editor, C.SHEET_OP_MOVE, C.KEY_SHEET to "Copy", C.KEY_INDEX to 1))
                assertEquals(2, sheetOp(editor, C.SHEET_OP_SET_HIDDEN, C.KEY_SHEET to "First", C.KEY_HIDDEN to true))
                sheetOp(editor, C.SHEET_OP_SET_HIDDEN, C.KEY_SHEET to "Sheet1")
                sheetOp(editor, C.SHEET_OP_SET_HIDDEN, C.KEY_SHEET to "Values")
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { sheetOp(editor, C.SHEET_OP_SET_HIDDEN, C.KEY_SHEET to "Copy") }
                sheetOp(editor, C.SHEET_OP_SET_HIDDEN, C.KEY_SHEET to "Sheet1", C.KEY_HIDDEN to false)
                assertNull(sheetOp(editor, C.SHEET_OP_REMOVE, C.KEY_SHEET to "Values"))
                expectFailure(XlsxErrorCodes.SHEET_NOT_FOUND) { sheetOp(editor, C.SHEET_OP_REMOVE, C.KEY_SHEET to "Values") }
                saved(editor, format) { workbook ->
                    assertEquals("$format order", listOf("Copy", "First", "Sheet1"), (0 until workbook.numberOfSheets).map { workbook.getSheetName(it) })
                    assertEquals("$format hidden", listOf(false, true, false), (0 until workbook.numberOfSheets).map { workbook.isSheetHidden(it) })
                    assertEquals("$format copied value", 1.0, value(workbook.getSheetAt(0), "A1"))
                    for (name in listOf("Copy", "Sheet1")) {
                        val sheet = workbook.getSheet(name)
                        assertEquals("$format $name link", "https://example.com/copy", sheet.getHyperlink(0, 2)?.address)
                        assertEquals("$format $name comment", "copied note", sheet.getCellComment(CellAddress("D1"))?.string?.string)
                        assertEquals("$format $name picture", 1, pictures(sheet).size)
                    }
                    val formula = value(workbook.getSheet("Sheet1"), "B1") as String
                    assertTrue("$format a removed sheet becomes #REF!: $formula", formula.contains("#REF!"))
                }
            }
        }
    }

    @Test
    fun insertingAndDeletingRowsMovesEverything() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                write(editor, (1..5).map { listOf(it.toDouble(), "r$it") })
                cells(editor, """[{"ref":"A7","f":"SUM(A1:A5)"}]""")
                props(editor, C.PROP_MERGE, C.KEY_RANGE to "A9:B9")
                props(editor, C.PROP_COMMENT, C.KEY_REF to "A3", C.KEY_TEXT to "note 3")
                props(editor, C.PROP_HYPERLINK, C.KEY_REF to "B4", C.KEY_URL to "https://example.com/4")
                props(editor, C.PROP_ROW_HEIGHT, C.KEY_ROW to 5, C.KEY_HEIGHT to 25.0)
                props(editor, C.PROP_AUTO_FILTER, C.KEY_RANGE to "A1:B5")
                SheetProps(editor).addImage(options(C.KEY_ANCHOR_FROM to "D4", C.KEY_WIDTH to 20.0, C.KEY_HEIGHT to 20.0), AwtFreeScenario.PNG)
                assertEquals(1, rowColumn(editor, C.ROW_COLUMN_OP_INSERT_ROWS, C.KEY_AT to 3, C.KEY_COUNT to 2))
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format column A", listOf(1.0, 2.0, null, null, 3.0, 4.0, 5.0), column(sheet, "A", 1..7))
                    assertEquals("$format formula", "=SUM(A1:A7)", value(sheet, "A9"))
                    assertEquals("$format merges", listOf("A11:B11"), merges(sheet))
                    assertEquals("$format comments", listOf("A5"), commentRefs(sheet))
                    assertEquals("$format links", listOf("B6"), linkRefs(sheet))
                    assertEquals("$format row height", 25f, sheet.getRow(6).heightInPoints, 0f)
                    assertEquals("$format filter", "A1:B7", autoFilter(sheet))
                    assertEquals("$format picture", listOf("D6"), pictureCells(sheet))
                }
                rowColumn(editor, C.ROW_COLUMN_OP_DELETE_ROWS, C.KEY_AT to 3, C.KEY_COUNT to 2)
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format back", listOf(1.0, 2.0, 3.0, 4.0, 5.0, null, "=SUM(A1:A5)"), column(sheet, "A", 1..7))
                    assertEquals(listOf("A9:B9"), merges(sheet))
                    assertEquals(listOf("A3"), commentRefs(sheet))
                    assertEquals(listOf("B4"), linkRefs(sheet))
                    assertEquals("A1:B5", autoFilter(sheet))
                    assertEquals(listOf("D4"), pictureCells(sheet))
                }
                // Deleting the rows of a comment and a link removes them. zh-CN: 删除批注与链接所在的行会删除它们.
                rowColumn(editor, C.ROW_COLUMN_OP_DELETE_ROWS, C.KEY_AT to 3, C.KEY_COUNT to 2)
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format after deleting 3:4", listOf(1.0, 2.0, 5.0, null, "=SUM(A1:A3)"), column(sheet, "A", 1..5))
                    assertEquals(emptyList<String>(), commentRefs(sheet))
                    assertEquals(emptyList<String>(), linkRefs(sheet))
                    assertEquals(listOf("A7:B7"), merges(sheet))
                }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { rowColumn(editor, C.ROW_COLUMN_OP_INSERT_ROWS, C.KEY_AT to 1, C.KEY_COUNT to 0) }
            }
        }
    }

    @Test
    fun insertingAndDeletingColumnsMovesEverything() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                write(editor, listOf(listOf(1.0, 2.0, 3.0, 4.0, 5.0)))
                cells(editor, """[{"ref":"G1","f":"SUM(A1:E1)"}]""")
                props(editor, C.PROP_COMMENT, C.KEY_REF to "C2", C.KEY_TEXT to "c")
                props(editor, C.PROP_HYPERLINK, C.KEY_REF to "D2", C.KEY_URL to "https://example.com/d")
                props(editor, C.PROP_MERGE, C.KEY_RANGE to "A3:B3")
                props(editor, C.PROP_COLUMN_WIDTH, C.KEY_COLUMN to "C", C.KEY_WIDTH to 15.0)
                SheetProps(editor).addImage(options(C.KEY_ANCHOR_FROM to "D5", C.KEY_WIDTH to 20.0), AwtFreeScenario.PNG)
                rowColumn(editor, C.ROW_COLUMN_OP_INSERT_COLUMNS, C.KEY_AT to 2, C.KEY_COUNT to 2)
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format row 1", listOf(1.0, null, null, 2.0, 3.0, 4.0, 5.0, null, "=SUM(A1:G1)"), (0 until 9).map { value(sheet, CellReference.convertNumToColString(it) + "1") })
                    assertEquals("$format comments", listOf("E2"), commentRefs(sheet))
                    assertEquals("$format links", listOf("F2"), linkRefs(sheet))
                    assertEquals("$format a merge the insert falls into grows", listOf("A3:D3"), merges(sheet))
                    assertEquals("$format width", 15 * 256, sheet.getColumnWidth(4))
                    assertNotEquals("$format old width", 15 * 256, sheet.getColumnWidth(2))
                    assertEquals("$format picture", listOf("F5"), pictureCells(sheet))
                }
                rowColumn(editor, C.ROW_COLUMN_OP_DELETE_COLUMNS, C.KEY_AT to 2, C.KEY_COUNT to 2)
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format back", listOf(1.0, 2.0, 3.0, 4.0, 5.0, null, "=SUM(A1:E1)"), (0 until 7).map { value(sheet, CellReference.convertNumToColString(it) + "1") })
                    assertEquals(listOf("C2"), commentRefs(sheet))
                    assertEquals(listOf("D2"), linkRefs(sheet))
                    assertEquals(listOf("A3:B3"), merges(sheet))
                    assertEquals(15 * 256, sheet.getColumnWidth(2))
                    assertEquals(listOf("D5"), pictureCells(sheet))
                }
                rowColumn(editor, C.ROW_COLUMN_OP_DELETE_COLUMNS, C.KEY_AT to 3)
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format after deleting C", "=SUM(A1:D1)", value(sheet, "F1"))
                    assertEquals(emptyList<String>(), commentRefs(sheet))
                    assertEquals(listOf("C2"), linkRefs(sheet))
                }
            }
        }
    }

    /**
     * Q167 regression: on xls, POI left the records of moved cells in the slots of their old columns, so a write into an
     * inserted column replaced a moved cell and a moved cell whose type changed was saved with its old value. Covers a
     * new workbook and an xls opened from a file, both saved and read back.
     * zh-CN: Q167 回归: 在 xls 上, POI 把移动过的单元格记录留在旧列的槽位, 向插入的列写入会顶替移动过的单元格, 改变类型的移动单元格保存后仍是旧值.
     * 覆盖新建的工作簿与从文件打开的 xls, 都保存后读回.
     */
    @Test
    fun cellsMovedByColumnShiftsKeepTheirRecords() {
        val opened = temp.newFile("slots.xls").apply {
            BookEditor.create(C.FORMAT_XLS).use { editor ->
                write(editor, listOf(listOf("a", "b", "c", "d"), listOf(1.0, 2.0, 3.0, 4.0)))
                writeBytes(save(editor, C.FORMAT_XLS).bytes)
            }
        }
        val editors = workbookFormats.map { format ->
            format to {
                BookEditor.create(format).also { write(it, listOf(listOf("a", "b", "c", "d"), listOf(1.0, 2.0, 3.0, 4.0))) }
            }
        } + (C.FORMAT_XLS + " file" to { BookEditor.of(BookOpener.open(opened, BookOpener.Request(mode = C.MODE_FULL, displayName = opened.name))) })
        for ((label, open) in editors) {
            val format = if (label.startsWith(C.FORMAT_XLS)) C.FORMAT_XLS else C.FORMAT_XLSX
            open().use { editor ->
                rowColumn(editor, C.ROW_COLUMN_OP_INSERT_COLUMNS, C.KEY_AT to 2)
                cells(editor, """[{"ref":"B1","v":"new"},{"ref":"B2","v":9},{"ref":"C2","v":"two"}]""")
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$label insert then write, row 1", listOf("a", "new", "b", "c", "d"), (0 until 5).map { value(sheet, CellReference.convertNumToColString(it) + "1") })
                    assertEquals("$label insert then write, row 2", listOf(1.0, 9.0, "two", 3.0, 4.0), (0 until 5).map { value(sheet, CellReference.convertNumToColString(it) + "2") })
                }
                rowColumn(editor, C.ROW_COLUMN_OP_DELETE_COLUMNS, C.KEY_AT to 2, C.KEY_COUNT to 2)
                cells(editor, """[{"ref":"B1","v":5},{"ref":"C2","v":"x"},{"ref":"D1","v":true}]""")
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$label delete then change types, row 1", listOf("a", 5.0, "d", true, null), (0 until 5).map { value(sheet, CellReference.convertNumToColString(it) + "1") })
                    assertEquals("$label delete then change types, row 2", listOf(1.0, 3.0, "x", null, null), (0 until 5).map { value(sheet, CellReference.convertNumToColString(it) + "2") })
                }
            }
        }
    }

    /** P2.9 regression: a column shift used to leave no `<cols>`, and the next width call threw. zh-CN: P2.9 回归: 列移动后曾不留 `<cols>`, 下一次设列宽抛异常. */
    @Test
    fun columnWidthsCanBeSetAfterColumnShifts() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                write(editor, listOf(listOf("name", "qty", "price"), listOf("Apple", 3.0, 1.5)))
                rowColumn(editor, C.ROW_COLUMN_OP_INSERT_COLUMNS, C.KEY_AT to 1)
                rowColumn(editor, C.ROW_COLUMN_OP_DELETE_COLUMNS, C.KEY_AT to 1)
                props(editor, C.PROP_COLUMN_WIDTH, C.KEY_COLUMN to "A", C.KEY_WIDTH to 18.0)
                props(editor, C.PROP_COLUMN_WIDTH, C.KEY_COLUMN to "B", C.KEY_AUTO_WIDTH to true)
                props(editor, C.PROP_COLUMN_WIDTH, C.KEY_COLUMN to "C", C.KEY_WIDTH to 9.0)
                rowColumn(editor, C.ROW_COLUMN_OP_DELETE_COLUMNS, C.KEY_AT to 3)
                rowColumn(editor, C.ROW_COLUMN_OP_INSERT_COLUMNS, C.KEY_AT to 1)
                props(editor, C.PROP_COLUMN_WIDTH, C.KEY_COLUMN to "A", C.KEY_WIDTH to 7.0)
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format new A", 7 * 256, sheet.getColumnWidth(0))
                    assertEquals("$format old A moved to B", 18 * 256, sheet.getColumnWidth(1))
                    assertNotEquals("$format the deleted width is gone", 9 * 256, sheet.getColumnWidth(3))
                    if (sheet is XSSFSheet) assertEquals("$format one <cols>", 1, sheet.ctWorksheet.sizeOfColsArray())
                }
            }
        }
    }

    @Test
    fun tablesAndValidationsFollowInsertsAndDeletes() {
        BookEditor.create(C.FORMAT_XLSX).use { editor ->
            write(editor, listOf(listOf("Item", "Qty", "Price"), listOf("a", 1.0, 2.0), listOf("b", 2.0, 3.0), listOf("c", 3.0, 4.0)))
            val sheet = editor.workbook.getSheetAt(0) as XSSFSheet
            sheet.createTable(AreaReference("A1:C4", SpreadsheetVersion.EXCEL2007))
            val helper = sheet.dataValidationHelper
            sheet.addValidationData(helper.createValidation(helper.createExplicitListConstraint(arrayOf("x", "y")), CellRangeAddressList(1, 3, 4, 4)))
            rowColumn(editor, C.ROW_COLUMN_OP_INSERT_ROWS, C.KEY_AT to 3)
            rowColumn(editor, C.ROW_COLUMN_OP_INSERT_COLUMNS, C.KEY_AT to 2)
            saved(editor, C.FORMAT_XLSX) { workbook ->
                val table = (workbook.getSheetAt(0) as XSSFSheet).tables.single()
                assertEquals("A1:D5", table.area.formatAsString().replace("$", "").substringAfter('!'))
                assertEquals(4, table.columnCount)
                assertEquals("F2:F5", workbook.getSheetAt(0).dataValidations.single().regions.cellRangeAddresses.single().formatAsString())
            }
            rowColumn(editor, C.ROW_COLUMN_OP_DELETE_COLUMNS, C.KEY_AT to 2)
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { rowColumn(editor, C.ROW_COLUMN_OP_DELETE_ROWS, C.KEY_AT to 1) }
            saved(editor, C.FORMAT_XLSX) { workbook ->
                val table = (workbook.getSheetAt(0) as XSSFSheet).tables.single()
                assertEquals("A1:C5", table.area.formatAsString().replace("$", "").substringAfter('!'))
                assertEquals(listOf("Item", "Qty", "Price"), table.columns.map { it.name })
                assertEquals("E2:E5", workbook.getSheetAt(0).dataValidations.single().regions.cellRangeAddresses.single().formatAsString())
            }
            // Deleting every row of a table removes it. zh-CN: 删除表格的全部行会删除表格.
            rowColumn(editor, C.ROW_COLUMN_OP_DELETE_ROWS, C.KEY_AT to 1, C.KEY_COUNT to 5)
            saved(editor, C.FORMAT_XLSX) { workbook -> assertTrue((workbook.getSheetAt(0) as XSSFSheet).tables.isEmpty()) }
        }
    }

    @Test
    fun editsThatWouldBreakTheSheetAreRefused() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                write(editor, listOf(listOf(1.0), listOf(2.0)))
                editor.workbook.getSheetAt(0).setArrayFormula("A1:A2*2", CellRangeAddress.valueOf("C1:C2"))
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { rowColumn(editor, C.ROW_COLUMN_OP_DELETE_ROWS, C.KEY_AT to 2) }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { rowColumn(editor, C.ROW_COLUMN_OP_INSERT_ROWS, C.KEY_AT to 2) }
                expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { rowColumn(editor, C.ROW_COLUMN_OP_CLEAR, C.KEY_RANGE to "C2") }
                rowColumn(editor, C.ROW_COLUMN_OP_INSERT_ROWS, C.KEY_AT to 1)
                saved(editor, format) { workbook ->
                    val cell = cellAt(workbook.getSheetAt(0), "C2")!!
                    assertTrue("$format moved array formula", cell.isPartOfArrayFormulaGroup)
                    assertEquals("C2:C3", cell.arrayFormulaRange.formatAsString())
                }
                val last = if (format == C.FORMAT_XLS) 65_536 else 1_048_576
                val lastColumn = if (format == C.FORMAT_XLS) "IV" else "XFD"
                cells(editor, """[{"ref":"A$last","v":1},{"ref":"${lastColumn}1","v":1}]""")
                expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { rowColumn(editor, C.ROW_COLUMN_OP_INSERT_ROWS, C.KEY_AT to 5) }
                expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { rowColumn(editor, C.ROW_COLUMN_OP_INSERT_COLUMNS, C.KEY_AT to 5) }
            }
        }
    }

    @Test
    fun clearRemovesValuesMergesCommentsAndLinks() {
        for (format in workbookFormats) {
            BookEditor.create(format).use { editor ->
                write(editor, listOf(listOf("a", "b", "c"), listOf("d", "e", "f"), listOf("g", "h", "i")))
                props(editor, C.PROP_MERGE, C.KEY_RANGE to "B2:C2")
                props(editor, C.PROP_COMMENT, C.KEY_REF to "B3", C.KEY_TEXT to "x")
                props(editor, C.PROP_HYPERLINK, C.KEY_REF to "C3", C.KEY_URL to "https://example.com")
                props(editor, C.PROP_COMMENT, C.KEY_REF to "A1", C.KEY_TEXT to "kept")
                rowColumn(editor, C.ROW_COLUMN_OP_CLEAR, C.KEY_RANGE to "B2:C3")
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format kept", listOf("a", "d", "g"), column(sheet, "A", 1..3))
                    assertEquals("$format cleared", listOf("b", null, null), column(sheet, "B", 1..3))
                    assertEquals(emptyList<String>(), merges(sheet))
                    assertEquals(listOf("A1"), commentRefs(sheet))
                    assertEquals(emptyList<String>(), linkRefs(sheet))
                }
                rowColumn(editor, C.ROW_COLUMN_OP_CLEAR)
                saved(editor, format) { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("$format all cleared", listOf(null, null, null), column(sheet, "A", 1..3))
                    assertEquals(emptyList<String>(), commentRefs(sheet))
                }
            }
        }
    }

    @Test
    fun sortOrdersRowsStablyWithBlanksLast() {
        val rows = listOf(
            listOf("k", "v"),
            listOf(3.0, "c"),
            listOf("b", "x"),
            listOf(1.0, "a"),
            listOf(null, "blank"),
            listOf(true, "t"),
            listOf("A", "y"),
            listOf(1.0, "a2"),
        )
        val formulas = (2..8).joinToString(",", "[", "]") { """{"ref":"C$it","f":"LEN(B$it)"}""" }
        for (format in workbookFormats) {
            for (desc in listOf(false, true)) {
                BookEditor.create(format).use { editor ->
                    write(editor, rows)
                    cells(editor, formulas)
                    props(editor, C.PROP_COMMENT, C.KEY_REF to "A2", C.KEY_TEXT to "three")
                    props(editor, C.PROP_HYPERLINK, C.KEY_REF to "B3", C.KEY_URL to "https://example.com/x", C.KEY_LABEL to "x")
                    expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) {
                        rowColumn(editor, C.ROW_COLUMN_OP_SORT, C.KEY_RANGE to "A1:B8", C.KEY_COLUMN to "C", C.KEY_HAS_HEADER to true)
                    }
                    rowColumn(editor, C.ROW_COLUMN_OP_SORT, C.KEY_COLUMN to "A", C.KEY_HAS_HEADER to true, C.KEY_DESC to desc)
                    saved(editor, format) { workbook ->
                        val sheet = workbook.getSheetAt(0)
                        val expected = if (desc) listOf("t", "x", "y", "c", "a", "a2", "blank") else listOf("a", "a2", "c", "y", "x", "t", "blank")
                        assertEquals("$format desc=$desc", listOf("v") + expected, column(sheet, "B", 1..8))
                        assertEquals("$format formulas follow their rows", (2..8).map { "=LEN(B$it)" }, column(sheet, "C", 2..8))
                        assertEquals("three", comment(sheet, "A${2 + expected.indexOf("c")}"))
                        assertEquals(listOf("B${2 + expected.indexOf("x")}"), linkRefs(sheet))
                    }
                    props(editor, C.PROP_MERGE, C.KEY_RANGE to "B2:B3")
                    expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { rowColumn(editor, C.ROW_COLUMN_OP_SORT, C.KEY_COLUMN to "A", C.KEY_HAS_HEADER to true) }
                }
            }
        }
    }

    /** An xlsx workbook with one of everything the conversion carries. zh-CN: 包含转换所承载的每种内容的 xlsx 工作簿. */
    private fun richXlsx(editor: BookEditor) {
        write(editor, listOf(listOf("Item", "Qty", "Price"), listOf("a", 1.0, 2.5), listOf("b", 2.0, 3.5), listOf("c", 3.0, 4.5)))
        editor.setStyles(options(C.KEY_STYLE to """{"font":{"bold":true,"color":"#FF0000"},"fill":"#FFFF00","border":"thin"}""", C.KEY_RANGE to "A1:C1"))
        editor.setStyles(options(C.KEY_STYLE to """{"numFmt":"0.00"}""", C.KEY_RANGE to "C2:C4"))
        sheetOp(editor, C.SHEET_OP_ADD, C.KEY_NAME to "Data")
        cells(editor, """[{"ref":"A1","v":10}]""", C.KEY_SHEET to "Data")
        sheetOp(editor, C.SHEET_OP_SET_HIDDEN, C.KEY_SHEET to "Data")
        val workbook = editor.workbook
        workbook.createName().apply {
            nameName = "Qty"
            refersToFormula = "Sheet1!\$B\$2:\$B\$4"
        }
        cells(editor, """[{"ref":"B5","f":"SUM(Qty)"},{"ref":"C5","f":"Data!A1*2"},{"ref":"D5","f":"SUM(XFD1:XFD2)"}]""", C.KEY_SHEET to "Sheet1")
        val sheet = workbook.getSheet("Sheet1")
        val rich = XSSFRichTextString("RedBlack")
        rich.applyFont(0, 3, workbook.createFont().apply { color = IndexedColors.RED.index })
        sheet.createRow(9).createCell(0).setCellValue(rich)
        val helper = sheet.dataValidationHelper
        sheet.addValidationData(helper.createValidation(helper.createExplicitListConstraint(arrayOf("x", "y")), CellRangeAddressList(1, 3, 4, 4)))
        sheet.addValidationData(helper.createValidation(helper.createNumericConstraint(org.apache.poi.ss.usermodel.DataValidationConstraint.ValidationType.INTEGER, org.apache.poi.ss.usermodel.DataValidationConstraint.OperatorType.BETWEEN, "1", "10"), CellRangeAddressList(1, 3, 1, 1)))
        val formatting = sheet.sheetConditionalFormatting
        formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("B2:B4")), formatting.createConditionalFormattingRule(ComparisonOperator.GT, "1"))
        props(editor, C.PROP_MERGE, C.KEY_RANGE to "A7:B7")
        props(editor, C.PROP_COLUMN_WIDTH, C.KEY_COLUMN to "C", C.KEY_WIDTH to 18.0)
        props(editor, C.PROP_ROW_HEIGHT, C.KEY_ROW to 2, C.KEY_HEIGHT to 30.0)
        props(editor, C.PROP_FREEZE, C.KEY_ROWS to 1, C.KEY_COLS to 1)
        props(editor, C.PROP_AUTO_FILTER, C.KEY_RANGE to "A1:C4")
        props(editor, C.PROP_HYPERLINK, C.KEY_REF to "A8", C.KEY_URL to "https://example.com", C.KEY_LABEL to "site")
        props(editor, C.PROP_COMMENT, C.KEY_REF to "B2", C.KEY_TEXT to "qty note", C.KEY_AUTHOR to "QA")
        SheetProps(editor).addImage(options(C.KEY_ANCHOR_FROM to "E7", C.KEY_WIDTH to 64.0, C.KEY_HEIGHT to 32.0), AwtFreeScenario.PNG)
    }

    /** Checks what [richXlsx] built after a conversion. zh-CN: 核对 [richXlsx] 构建的内容在转换后的结果. */
    private fun assertRich(workbook: Workbook, label: String, formulaLost: Boolean) {
        assertEquals("$label sheets", listOf("Sheet1", "Data"), (0 until workbook.numberOfSheets).map { workbook.getSheetName(it) })
        assertTrue("$label hidden", workbook.isSheetHidden(1))
        val sheet = workbook.getSheet("Sheet1")
        val a1 = cellAt(sheet, "A1")!!.cellStyle
        val font = workbook.getFontAt(a1.fontIndex)
        assertTrue("$label bold", font.bold)
        assertEquals("$label font color", "FF0000", rgb(workbook, font))
        assertEquals("$label fill", FillPatternType.SOLID_FOREGROUND, a1.fillPattern)
        if (a1 is XSSFCellStyle) assertArrayEquals(byteArrayOf(-1, -1, 0), a1.fillForegroundXSSFColor.rgb) else assertEquals(IndexedColors.YELLOW.index, a1.fillForegroundColor)
        assertEquals("$label border", BorderStyle.THIN, a1.borderBottom)
        assertEquals("$label numFmt", "0.00", cellAt(sheet, "C2")!!.cellStyle.dataFormatString)
        assertFalse("$label plain cells stay unstyled", workbook.getFontAt(cellAt(sheet, "A2")!!.cellStyle.fontIndex).bold)
        assertEquals("$label name", "Sheet1!\$B\$2:\$B\$4", workbook.getName("Qty").refersToFormula)
        assertEquals("$label name formula", "=SUM(Qty)", value(sheet, "B5"))
        assertEquals("$label cross-sheet formula", "=Data!A1*2", value(sheet, "C5"))
        if (formulaLost) assertEquals("$label a formula xls cannot hold keeps its value", CellType.NUMERIC, cellAt(sheet, "D5")!!.cellType)
        assertEquals("$label merges", listOf("A7:B7"), merges(sheet))
        assertEquals("$label width", 18 * 256, sheet.getColumnWidth(2))
        assertEquals("$label row height", 30f, sheet.getRow(1).heightInPoints, 0f)
        assertTrue("$label frozen", sheet.paneInformation.isFreezePane)
        assertEquals("$label filter", "A1:C4", autoFilter(sheet))
        assertEquals("$label link", "https://example.com", sheet.getHyperlink(CellAddress("A8"))?.address)
        assertEquals("$label link label", "site", value(sheet, "A8"))
        assertEquals("$label comment", "qty note", comment(sheet, "B2"))
        assertEquals("$label comment author", "QA", sheet.getCellComment(CellAddress("B2")).author)
        assertEquals("$label picture", listOf("E7"), pictureCells(sheet))
        val validations = sheet.dataValidations.associate { it.regions.cellRangeAddresses.single().formatAsString() to it.validationConstraint }
        assertArrayEquals("$label list validation", arrayOf("x", "y"), validations.getValue("E2:E4").explicitListValues)
        assertEquals("$label numeric validation", "10", validations.getValue("B2:B4").formula2?.removePrefix("="))
        val rich = cellAt(sheet, "A10")!!.richStringCellValue
        assertEquals("RedBlack", rich.string)
        val runFont = when (rich) {
            is HSSFRichTextString -> workbook.getFontAt(rich.getFontAtIndex(0).toInt())
            is XSSFRichTextString -> rich.getFontAtIndex(0)
            else -> null
        }
        assertEquals("$label rich text run", "FF0000", runFont?.let { rgb(workbook, it) })
        assertEquals("$label value", 10.0, value(workbook.getSheet("Data"), "A1"))
    }

    @Test
    fun savingAcrossXlsxAndXlsConverts() {
        val xls = BookEditor.create(C.FORMAT_XLSX).use { editor ->
            richXlsx(editor)
            val saved = save(editor, C.FORMAT_XLS)
            assertTrue("the open workbook stays xlsx", editor.workbook is XSSFWorkbook)
            assertTrue(saved.warnings.toString(), saved.warnings.any { it.startsWith("1 formulas could not be written as xls formulas") && it.contains("'Sheet1'!D5") })
            assertTrue(saved.warnings.toString(), saved.warnings.any { it.contains("conditional formats") })
            poi(saved.bytes, C.FORMAT_XLS).use { assertRich(it, "xlsx to xls", formulaLost = true) }
            // The workbook still saves as xlsx with everything. zh-CN: 工作簿仍能完整地保存为 xlsx.
            saved(editor, C.FORMAT_XLSX) { assertEquals("SUM(XFD1:XFD2)", cellAt(it.getSheet("Sheet1"), "D5")!!.cellFormula) }
            saved.bytes
        }
        val file = temp.newFile("converted.xls").apply { writeBytes(xls) }
        BookEditor.of(BookOpener.open(file, BookOpener.Request(mode = C.MODE_FULL, displayName = file.name))).use { editor ->
            val saved = save(editor, C.FORMAT_XLSX)
            assertTrue(saved.warnings.toString(), saved.warnings.none { it.contains("formulas could not be written") })
            poi(saved.bytes, C.FORMAT_XLSX).use { assertRich(it, "xls to xlsx", formulaLost = true) }
        }
        BookEditor.create(C.FORMAT_XLSX).use { editor ->
            cells(editor, """[{"ref":"B70000","v":1}]""")
            val failure = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { save(editor, C.FORMAT_XLS) }
            assertEquals("B70000", failure.ref)
            cells(editor, """[{"ref":"B70000","v":null}]""")
        }
        // The 1904 date system carries over both ways. zh-CN: 1904 日期系统双向保留.
        XSSFWorkbook().use { source ->
            (source.ctWorkbook.workbookPr ?: source.ctWorkbook.addNewWorkbookPr()).date1904 = true
            assertTrue(source.isDate1904)
            source.createSheet("S").createRow(0).createCell(0).setCellValue(1.0)
            val warnings = ArrayList<String>()
            WorkbookCopier.copy(source, true, warnings).use { copy ->
                val out = ByteArrayOutputStream().also { copy.write(it) }
                HSSFWorkbook(ByteArrayInputStream(out.toByteArray())).use { assertTrue(it.internalWorkbook.isUsing1904DateWindowing) }
                WorkbookCopier.copy(copy, false, warnings).use { back -> assertTrue((back as XSSFWorkbook).isDate1904) }
            }
            assertEquals(emptyList<String>(), warnings)
        }
    }

}

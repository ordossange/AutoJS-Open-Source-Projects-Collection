package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import java.io.File
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DataValidation
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.IndexedColors
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellRangeAddressList
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/**
 * Copy and paste in the viewer's editor (roadmap P3.2, D142): moved formulas, styles within and across workbooks,
 * values only, tiles, merged regions, text from other apps with the input rules and data validation, and csv.
 * zh-CN: 查看器编辑器的复制与粘贴 (路线图 P3.2, D142): 公式偏移, 同一工作簿内与跨工作簿的样式, 仅粘贴值, 逐块铺满, 合并区域, 其他应用的文本 (输入规则与
 * 数据有效性), 以及 csv.
 */
class EditPasteTest {

    @get:Rule
    val temp = TemporaryFolder()

    /**
     * Data: A1 1, A2 2, A3 =SUM(A1:A2), B1 =A1*2 (bold, red fill), B2 =Other!A1+$A$1, B3 =SUM(A:A), C2 =A1, D1:E1 merged
     * "m", G1 "g" (italic); Other: A1 10, E2 7.
     */
    private fun book(xls: Boolean, build: (Workbook) -> Unit = {}): File {
        val workbook: Workbook = if (xls) HSSFWorkbook() else XSSFWorkbook()
        val data = workbook.createSheet("Data")
        val other = workbook.createSheet("Other")
        val bold = workbook.createCellStyle().apply {
            setFont(workbook.createFont().apply { bold = true })
            fillForegroundColor = IndexedColors.RED.index
            fillPattern = FillPatternType.SOLID_FOREGROUND
        }
        val italic = workbook.createCellStyle().apply { setFont(workbook.createFont().apply { italic = true }) }
        val row1 = data.createRow(0)
        row1.createCell(0).setCellValue(1.0)
        row1.createCell(1).apply {
            cellFormula = "A1*2"
            cellStyle = bold
        }
        row1.createCell(3).setCellValue("m")
        row1.createCell(6).apply {
            setCellValue("g")
            cellStyle = italic
        }
        data.addMergedRegion(CellRangeAddress(0, 0, 3, 4))
        val row2 = data.createRow(1)
        row2.createCell(0).setCellValue(2.0)
        row2.createCell(1).cellFormula = "Other!A1+\$A\$1"
        row2.createCell(2).cellFormula = "A1"
        val row3 = data.createRow(2)
        row3.createCell(0).cellFormula = "SUM(A1:A2)"
        row3.createCell(1).cellFormula = "SUM(A:A)"
        other.createRow(0).createCell(0).setCellValue(10.0)
        other.createRow(1).createCell(4).setCellValue(7.0)
        build(workbook)
        workbook.creationHelper.createFormulaEvaluator().evaluateAll()
        val file = temp.newFile(if (xls) "book${System.nanoTime()}.xls" else "book${System.nanoTime()}.xlsx")
        file.outputStream().use { workbook.write(it) }
        workbook.close()
        return file
    }

    private fun session(xls: Boolean, build: (Workbook) -> Unit = {}): EditSession =
        EditSession(BookEditor.of(PoiBook.open(book(xls, build), if (xls) "xls" else "xlsx", false)), temp.newFolder())

    private fun EditSession.cell(row: Int, column: Int, sheet: Int = 0): Cell? = editor.workbook.getSheetAt(sheet).getRow(row)?.getCell(column)

    private fun refused(reason: PasteRefused.Reason, block: () -> Unit) {
        try {
            block()
            fail("expected $reason")
        } catch (e: PasteRefused) {
            assertEquals(reason, e.reason)
        }
    }

    @Test
    fun fullPasteMovesFormulasAndKeepsStyles() {
        val session = session(xls = false)
        val clip = session.copy(0, CellArea(0, 1, 2, 1))
        assertEquals("2\n11\n6", clip.text)
        val change = session.paste(0, CellArea.cell(1, 5), clip, valuesOnly = false)
        assertEquals(CellArea(1, 5, 3, 5), change.area)
        assertEquals("E2*2", session.cell(1, 5)!!.cellFormula)
        // References to other sheets move as well (as in Excel). zh-CN: 指向其他工作表的引用同样偏移 (同 Excel).
        assertEquals("Other!E2+\$A\$1", session.cell(2, 5)!!.cellFormula)
        assertEquals(8.0, session.cell(2, 5)!!.numericCellValue, 0.0)
        assertEquals("SUM(E:E)", session.cell(3, 5)!!.cellFormula)
        assertEquals(session.cell(0, 1)!!.cellStyle.index, session.cell(1, 5)!!.cellStyle.index)

        // Pushed off the sheet: #REF!. zh-CN: 被移出工作表: #REF!.
        session.paste(0, CellArea.cell(0, 2), session.copy(0, CellArea.cell(1, 2)), valuesOnly = false)
        assertEquals("#REF!", session.cell(0, 2)!!.cellFormula)

        session.undo()
        assertNull(session.cell(0, 2))
        session.undo()
        assertNull(session.cell(1, 5))
        assertNull(session.cell(3, 5))
        session.redo()
        assertEquals("E2*2", session.cell(1, 5)!!.cellFormula)
        session.close()
    }

    @Test
    fun pasteIntoAnotherWorkbookLaysTheStyleSpecOver() {
        val source = session(xls = false)
        val target = session(xls = true)
        val clip = source.copy(0, CellArea(0, 1, 1, 1))
        target.paste(0, CellArea.cell(5, 2), clip, valuesOnly = false)
        val b1 = target.cell(5, 2)!!
        assertEquals("B6*2", b1.cellFormula)
        val workbook = target.editor.workbook
        assertTrue(workbook.getFontAt(b1.cellStyle.fontIndex).bold)
        assertEquals(FillPatternType.SOLID_FOREGROUND, b1.cellStyle.fillPattern)
        // The target has the sheet Other too, so the formula moves; a sheet it lacks would give the cached value.
        // zh-CN: 目标同样有 Other 工作表, 因此公式偏移; 目标没有的工作表会改写为缓存值.
        assertEquals("Other!B6+\$A\$1", target.cell(6, 2)!!.cellFormula)
        source.close()

        val bare = EditSession(BookEditor.of(PoiBook.open(bareBook(), "xlsx", false)), temp.newFolder())
        bare.paste(0, CellArea.cell(0, 0), clip, valuesOnly = false)
        // Moved one column left, A1 falls off the sheet. zh-CN: 左移一列, A1 被移出工作表.
        assertEquals("#REF!*2", bare.cell(0, 0)!!.cellFormula)
        assertEquals(CellType.NUMERIC, bare.cell(1, 0)!!.cellType)
        assertEquals(11.0, bare.cell(1, 0)!!.numericCellValue, 0.0)
        bare.close()
        target.close()
    }

    private fun bareBook(): File {
        val file = temp.newFile("bare.xlsx")
        XSSFWorkbook().use { workbook ->
            workbook.createSheet("Only")
            file.outputStream().use { workbook.write(it) }
        }
        return file
    }

    @Test
    fun valuesOnlyKeepsTheTargetStyle() {
        val session = session(xls = true)
        val italic = session.cell(0, 6)!!.cellStyle.index
        session.paste(0, CellArea.cell(0, 6), session.copy(0, CellArea.cell(0, 1)), valuesOnly = true)
        val g1 = session.cell(0, 6)!!
        assertEquals(CellType.NUMERIC, g1.cellType)
        assertEquals(2.0, g1.numericCellValue, 0.0)
        assertEquals(italic, g1.cellStyle.index)
        session.undo()
        assertEquals("g", session.cell(0, 6)!!.stringCellValue)
        session.close()
    }

    @Test
    fun aSelectionOfWholeCopiesIsTiled() {
        val session = session(xls = false)
        val clip = session.copy(0, CellArea(0, 0, 1, 0))
        session.paste(0, CellArea(0, 7, 3, 7), clip, valuesOnly = false)
        assertEquals(listOf(1.0, 2.0, 1.0, 2.0), (0..3).map { session.cell(it, 7)!!.numericCellValue })
        // Not a whole multiple: the copy is pasted once. zh-CN: 不是整数倍: 只粘贴一份.
        session.paste(0, CellArea(0, 8, 2, 8), clip, valuesOnly = false)
        assertEquals(2.0, session.cell(1, 8)!!.numericCellValue, 0.0)
        assertNull(session.cell(2, 8))
        session.close()
    }

    @Test
    fun mergedRegionsArePastedAndProtected() {
        val session = session(xls = false)
        val merged = session.copy(0, CellArea(0, 3, 0, 4))
        session.paste(0, CellArea.cell(4, 3), merged, valuesOnly = false)
        val sheet = session.editor.workbook.getSheetAt(0)
        assertTrue(sheet.mergedRegions.any { it.formatAsString() == "D5:E5" })
        assertEquals("m", session.cell(4, 3)!!.stringCellValue)
        session.undo()
        // Undone from a checkpoint, so the workbook is a new one. zh-CN: 经检查点撤销, 工作簿已是新的实例.
        assertFalse(session.editor.workbook.getSheetAt(0).mergedRegions.any { it.formatAsString() == "D5:E5" })

        val one = session.copy(0, CellArea.cell(0, 0))
        // E1 is the hidden part of D1:E1. zh-CN: E1 是 D1:E1 中被遮住的部分.
        refused(PasteRefused.Reason.MERGED_PART) { session.paste(0, CellArea.cell(0, 4), one, valuesOnly = false) }
        // D1 is the cell the region shows. zh-CN: D1 是该区域显示的单元格.
        session.paste(0, CellArea.cell(0, 3), one, valuesOnly = false)
        assertEquals(1.0, session.cell(0, 3)!!.numericCellValue, 0.0)
        // A merged copy may not overlap a region reaching outside. zh-CN: 合并的复制内容不能与伸出区域之外的合并区域重叠.
        refused(PasteRefused.Reason.MERGED_PART) { session.paste(0, CellArea.cell(0, 2), merged, valuesOnly = false) }

        val version = session.editor.workbook.spreadsheetVersion
        refused(PasteRefused.Reason.BEYOND_SHEET) {
            session.paste(0, CellArea.cell(version.lastRowIndex, 0), session.copy(0, CellArea(0, 0, 1, 0)), valuesOnly = false)
        }
        session.close()
    }

    @Test
    fun tabTextParsesAsSpreadsheetsWriteIt() {
        assertEquals(listOf(listOf("a", "b"), listOf("c", "x\ty\"z")), TabText.parse("a\tb\r\nc\t\"x\ty\"\"z\"\n"))
        assertEquals(listOf(listOf("line1\nline2", "q")), TabText.parse("\"line1\nline2\"\tq"))
        assertEquals(listOf(listOf("", ""), listOf("x")), TabText.parse("\t\nx"))
        assertEquals(emptyList<List<String>>(), TabText.parse(""))
        assertEquals(emptyList<List<String>>(), TabText.parse("\r\n"))
    }

    @Test
    fun textSkipsWhatTheCellsDoNotAccept() {
        val session = session(xls = false) { workbook ->
            val sheet = workbook.getSheetAt(0)
            val helper = sheet.dataValidationHelper
            val list = helper.createValidation(helper.createExplicitListConstraint(arrayOf("x", "y")), CellRangeAddressList(5, 6, 1, 1))
            list.errorStyle = DataValidation.ErrorStyle.STOP
            list.showErrorBox = true
            sheet.addValidationData(list)
        }
        val result = session.pasteText(0, 5, 1, "x\t=SUM(\nz\t5\n")
        assertEquals(2, result.skipped)
        assertEquals(CellArea(5, 1, 6, 2), result.change!!.area)
        assertEquals("x", session.cell(5, 1)!!.stringCellValue)
        assertNull(session.cell(5, 2))
        assertNull(session.cell(6, 1))
        assertEquals(5.0, session.cell(6, 2)!!.numericCellValue, 0.0)
        // Typed as in the cell editor (D137). zh-CN: 按单元格编辑器的输入方式解读 (D137).
        session.pasteText(0, 8, 0, "=A1+1\tTRUE\t007")
        assertEquals("A1+1", session.cell(8, 0)!!.cellFormula)
        assertEquals(2.0, session.cell(8, 0)!!.numericCellValue, 0.0)
        assertEquals(CellType.BOOLEAN, session.cell(8, 1)!!.cellType)
        session.undo()
        assertNull(session.cell(8, 0))
        session.undo()
        assertNull(session.cell(5, 1))
        assertNull(session.cell(6, 2))

        val none = session.pasteText(0, 5, 1, "z")
        assertNull(none.change)
        assertEquals(1, none.skipped)
        session.close()
    }

    @Test
    fun csvPastesResultsAndNotesStyles() {
        val file = temp.newFile("data.csv")
        file.writeText("a,b\n1,2\n")
        val csv = BookOpener.open(file, BookOpener.Request(displayName = "data.csv", parse = CsvParse(numbers = true))) as CsvBook
        val session = EditSession(EditEntry.csvEditor(csv), temp.newFolder())
        session.run(EditCommand.SetCell(0, 1, 2, session.input(0, 1, 2, "=A2+B2")))
        val clip = session.copy(0, CellArea.cell(1, 2))
        session.paste(0, CellArea.cell(2, 2), clip, valuesOnly = true)
        assertFalse(session.styled)
        assertEquals(CellType.NUMERIC, session.cell(2, 2)!!.cellType)
        assertEquals(3.0, session.cell(2, 2)!!.numericCellValue, 0.0)
        session.paste(0, CellArea.cell(3, 2), clip, valuesOnly = false)
        assertNotEquals(CellType.FORMULA, session.cell(3, 2)!!.cellType)
        assertTrue(session.styled)
        session.close()
    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvParse
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.XlsxFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PagedSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import java.io.File
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DataValidation
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.usermodel.WorkbookFactory
import org.apache.poi.ss.util.CellRangeAddressList
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/**
 * The viewer's editor without a device (roadmap P3.2, P3.3): input parsing, the command stack with snapshots and
 * checkpoints, recalculation, validation, the formula preview and saving xlsx, xls and csv.
 * zh-CN: 不依赖设备的查看器编辑器测试 (路线图 P3.2, P3.3): 输入解析, 带快照与检查点的命令栈, 重算, 数据有效性, 公式预览, 以及 xlsx, xls 与 csv 的保存.
 */
class EditSessionTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun workbookFile(xls: Boolean, build: (Workbook) -> Unit = {}): File {
        val workbook: Workbook = if (xls) HSSFWorkbook() else XSSFWorkbook()
        val sheet = workbook.createSheet("Data")
        sheet.createRow(0).createCell(0).setCellValue(1.0)
        sheet.createRow(1).createCell(0).setCellValue(2.0)
        sheet.createRow(2).createCell(0).cellFormula = "SUM(A1:A2)"
        workbook.creationHelper.createFormulaEvaluator().evaluateAll()
        build(workbook)
        val file = temp.newFile(if (xls) "book.xls" else "book.xlsx")
        file.outputStream().use { workbook.write(it) }
        workbook.close()
        return file
    }

    private fun session(file: File, format: String): EditSession =
        EditSession(BookEditor.of(PoiBook.open(file, format, false)), temp.newFolder())

    private fun EditSession.number(row: Int, column: Int, sheet: Int = 0): Double =
        editor.workbook.getSheetAt(sheet).getRow(row).getCell(column).numericCellValue

    private fun EditSession.set(row: Int, column: Int, text: String, sheet: Int = 0, allowWarning: Boolean = false) =
        run(EditCommand.SetCell(sheet, row, column, input(sheet, row, column, text)), allowWarning)

    private fun saved(session: EditSession, format: String? = null): File {
        val target = temp.newFile()
        target.outputStream().use { Saver.save(session.editor, format, null, true, it, temp.newFolder()) }
        return target
    }

    @Test
    fun inputFollowsSpreadsheetConventions() {
        assertEquals(CellInput.Blank, CellInput.parse("", csv = false))
        assertEquals(CellInput.Formula("A1+1"), CellInput.parse("=A1+1", csv = false))
        assertEquals(CellInput.Text("="), CellInput.parse("=", csv = false))
        assertEquals(CellInput.Text("007"), CellInput.parse("'007", csv = false))
        assertEquals(CellInput.Number(7.0), CellInput.parse("007", csv = false))
        assertEquals(CellInput.Text("12"), CellInput.parse("12", csv = false, format = "@"))
        assertEquals(CellInput.Bool(true), CellInput.parse("true", csv = false))
        assertEquals(CellInput.Number(1200.0, "#,##0"), CellInput.parse("1,200", csv = false))
        assertEquals(CellInput.Number(1200.5, "#,##0.00"), CellInput.parse("1,200.5", csv = false))
        assertEquals(CellInput.Number(1200.0), CellInput.parse("1,200", csv = false, format = "0.00"))
        assertEquals(CellInput.Number(0.125, "0.00%"), CellInput.parse("12.5%", csv = false))
        assertEquals(CellInput.Number(45974.0, "yyyy-mm-dd"), CellInput.parse("2025-11-13", csv = false))
        assertEquals(CellInput.Number(45974.5, "yyyy-mm-dd hh:mm"), CellInput.parse("2025/11/13 12:00", csv = false))
        assertEquals(CellInput.Number(45974.0), CellInput.parse("2025-11-13", csv = false, format = "d/m/yy", dated = true))
        assertEquals(CellInput.Number(0.75, "hh:mm"), CellInput.parse("18:00", csv = false))
        assertEquals(CellInput.Text("2025-02-30"), CellInput.parse("2025-02-30", csv = false))
        assertEquals(CellInput.Text("abc"), CellInput.parse("abc", csv = false))
        // csv fields stay text unless they read back as the same number. zh-CN: csv 字段保持文本, 除非能原样读回为同一个数字.
        assertEquals(CellInput.Number(12.5), CellInput.parse("12.5", csv = true))
        assertEquals(CellInput.Text("007"), CellInput.parse("007", csv = true))
        assertEquals(CellInput.Text("1.50"), CellInput.parse("1.50", csv = true))
        assertEquals(CellInput.Text("1,200"), CellInput.parse("1,200", csv = true))
        assertEquals(CellInput.Text("TRUE"), CellInput.parse("TRUE", csv = true))
    }

    @Test
    fun editTextParsesBackToTheSameValue() {
        val workbook = XSSFWorkbook()
        val sheet = workbook.createSheet()
        val row = sheet.createRow(0)
        val date = row.createCell(0).apply {
            setCellValue(45974.5)
            cellStyle = workbook.createCellStyle().apply { dataFormat = workbook.createDataFormat().getFormat("yyyy-mm-dd hh:mm") }
        }
        val percent = row.createCell(1).apply {
            setCellValue(0.125)
            cellStyle = workbook.createCellStyle().apply { dataFormat = workbook.createDataFormat().getFormat("0.00%") }
        }
        val formula = row.createCell(2).apply { cellFormula = "A1*2" }
        assertEquals("2025-11-13 12:00:00", CellInput.editText(date, false))
        assertEquals("12.5%", CellInput.editText(percent, false))
        assertEquals("=A1*2", CellInput.editText(formula, false))
        assertEquals(CellInput.Number(45974.5), CellInput.parse("2025-11-13 12:00:00", csv = false, format = "yyyy-mm-dd hh:mm", dated = true))
        workbook.close()
    }

    @Test
    fun xlsxValuesUndoRedoAndSave() = valuesUndoRedoAndSave(xls = false)

    @Test
    fun xlsValuesUndoRedoAndSave() = valuesUndoRedoAndSave(xls = true)

    private fun valuesUndoRedoAndSave(xls: Boolean) {
        val format = if (xls) "xls" else "xlsx"
        val session = session(workbookFile(xls), format)
        assertFalse(session.dirty)
        session.set(0, 0, "10")
        assertEquals(12.0, session.number(2, 0), 0.0)
        assertTrue(session.dirty)
        session.undo()
        assertEquals(1.0, session.number(0, 0), 0.0)
        assertEquals(3.0, session.number(2, 0), 0.0)
        assertFalse(session.dirty)
        session.redo()
        assertEquals(12.0, session.number(2, 0), 0.0)

        // Inserting moves the formula and is undone without a checkpoint. zh-CN: 插入行使公式下移, 撤销不需要检查点.
        session.run(EditCommand.Lines(0, RowColumnOps.Axis.ROWS, 1, 2, insert = true))
        assertEquals("SUM(A1:A4)", session.editor.workbook.getSheetAt(0).getRow(4).getCell(0).cellFormula)
        session.undo()
        assertEquals("SUM(A1:A2)", session.editor.workbook.getSheetAt(0).getRow(2).getCell(0).cellFormula)

        // Deleting is undone from a checkpoint, which replaces the editor. zh-CN: 删除行经检查点撤销, 编辑器被替换.
        val before = session.editor
        session.run(EditCommand.Lines(0, RowColumnOps.Axis.ROWS, 0, 1, insert = false))
        assertEquals(2.0, session.number(0, 0), 0.0)
        assertEquals(2.0, session.number(1, 0), 0.0)
        session.undo()
        assertTrue(session.editor !== before)
        assertEquals(10.0, session.number(0, 0), 0.0)
        assertEquals("SUM(A1:A2)", session.editor.workbook.getSheetAt(0).getRow(2).getCell(0).cellFormula)
        session.redo()
        assertEquals(2.0, session.number(0, 0), 0.0)
        session.undo()

        // Sheets. zh-CN: 工作表.
        session.run(EditCommand.AddSheet(null, "Extra", 0))
        assertEquals(2, session.editor.workbook.numberOfSheets)
        session.run(EditCommand.RenameSheet(1, "Notes"))
        session.run(EditCommand.MoveSheet(1, 0))
        assertEquals("Notes", session.editor.workbook.getSheetName(0))
        session.undo()
        session.undo()
        assertEquals("Extra", session.editor.workbook.getSheetName(1))
        session.undo()
        assertEquals(1, session.editor.workbook.numberOfSheets)
        session.redo()
        session.set(0, 1, "=Data!A3*2", sheet = 1)
        assertEquals(24.0, session.number(0, 1, sheet = 1), 0.0)
        session.run(EditCommand.DeleteSheet(1))
        assertEquals(1, session.editor.workbook.numberOfSheets)
        session.undo()
        assertEquals(2, session.editor.workbook.numberOfSheets)

        // Clearing keeps the style and is undone from a snapshot. zh-CN: 清除内容保留样式, 经快照撤销.
        session.run(EditCommand.Clear(0, CellArea(0, 0, 1, 0)))
        assertEquals(CellType.BLANK, session.editor.workbook.getSheetAt(0).getRow(0).getCell(0).cellType)
        assertEquals(0.0, session.number(2, 0), 0.0)
        session.undo()
        assertEquals(12.0, session.number(2, 0), 0.0)

        val file = saved(session)
        session.markSaved()
        assertFalse(session.dirty)
        WorkbookFactory.create(file).use { workbook ->
            assertEquals(2, workbook.numberOfSheets)
            val sheet = workbook.getSheet("Data")
            assertEquals(10.0, sheet.getRow(0).getCell(0).numericCellValue, 0.0)
            assertEquals(12.0, sheet.getRow(2).getCell(0).numericCellValue, 0.0)
            assertEquals(24.0, workbook.getSheet("Extra").getRow(0).getCell(1).numericCellValue, 0.0)
        }
        session.close()
    }

    @Test
    fun xlsxStylesOfARange() = stylesOfARange(xls = false)

    @Test
    fun xlsStylesOfARange() = stylesOfARange(xls = true)

    private fun stylesOfARange(xls: Boolean) {
        val format = if (xls) "xls" else "xlsx"
        val session = session(workbookFile(xls), format)
        val area = CellArea(0, 0, 2, 1)
        session.run(EditCommand.StyleRange(0, area, StylePatch.Spec(StyleSpec.parse(mapOf("font" to mapOf("bold" to true), "fill" to "#FFEE00", "align" to "center", "wrap" to true), "style"))))
        session.run(EditCommand.StyleRange(0, area, StylePatch.Borders(BorderPreset.OUTLINE)))
        session.run(EditCommand.StyleRange(0, CellArea.cell(0, 0), StylePatch.Spec(StyleSpec.numberFormat("#,##0.00"))))
        session.run(EditCommand.ColumnWidth(0, 1..1, 20 * 256))
        session.run(EditCommand.RowHeight(0, 0..0, 600))
        val state = session.styleState(0, 1, 1)
        assertTrue(state.bold)
        assertTrue(state.wrap)
        assertEquals("center", state.align)

        // Undoing a style removes the cells it made. zh-CN: 撤销样式会删除它新建的单元格.
        session.run(EditCommand.StyleRange(0, CellArea(5, 5, 6, 6), StylePatch.Spec(StyleSpec.parse(mapOf("font" to mapOf("italic" to true)), "style"))))
        assertTrue(session.editor.workbook.getSheetAt(0).getRow(5) != null)
        session.undo()
        assertNull(session.editor.workbook.getSheetAt(0).getRow(5))

        val file = saved(session)
        WorkbookFactory.create(file).use { workbook ->
            val sheet = workbook.getSheetAt(0)
            val corner = sheet.getRow(0).getCell(0).cellStyle
            val inner = sheet.getRow(1).getCell(1).cellStyle
            assertTrue(workbook.getFontAt(inner.fontIndex).bold)
            assertEquals(HorizontalAlignment.CENTER, inner.alignment)
            assertTrue(inner.wrapText)
            assertEquals(BorderStyle.THIN, corner.borderTop)
            assertEquals(BorderStyle.THIN, corner.borderLeft)
            assertEquals(BorderStyle.NONE, corner.borderBottom)
            assertEquals(BorderStyle.THIN, inner.borderRight)
            assertEquals(BorderStyle.NONE, inner.borderTop)
            assertEquals("#,##0.00", corner.dataFormatString)
            assertEquals(20 * 256, sheet.getColumnWidth(1))
            assertEquals(600.toShort(), sheet.getRow(0).height)
        }
        session.close()
    }

    @Test
    fun csvKeepsFieldsAndWritesValues() {
        val file = temp.newFile("data.csv")
        file.writeText("name,code,price\nA,007,1.50\nB,12,3\n")
        val csv = BookOpener.open(file, BookOpener.Request(displayName = "data.csv", parse = CsvParse(numbers = false))) as CsvBook
        val session = EditSession(EditEntry.csvEditor(csv), temp.newFolder())
        assertTrue(session.csv)
        session.set(3, 0, "C")
        session.set(3, 2, "=C3*2")
        assertEquals(6.0, session.number(3, 2), 0.0)
        session.run(EditCommand.StyleRange(0, CellArea.cell(0, 0), StylePatch.Spec(StyleSpec.parse(mapOf("font" to mapOf("bold" to true)), "style"))))
        assertTrue(session.styled)
        val out = saved(session)
        assertEquals("name,code,price\nA,007,1.50\nB,12,3\nC,,6\n", out.readText())
        session.close()
    }

    @Test
    fun xlsmKeepsItsMacrosOnSave() {
        val file = temp.newFile("book.xlsm")
        file.writeBytes(XlsxFixtures.xlsm())
        val session = session(file, "xlsm")
        assertTrue(session.macros)
        session.set(1, 1, "42")
        val out = saved(session, "xlsm")
        out.inputStream().use { input ->
            XSSFWorkbook(input).use { workbook ->
                assertTrue(workbook.isMacroEnabled)
                assertEquals(42.0, workbook.getSheetAt(0).getRow(1).getCell(1).numericCellValue, 0.0)
            }
        }
        session.close()
    }

    @Test
    fun validationRejectsAndPreviewEvaluates() {
        val file = workbookFile(xls = false) { workbook ->
            val sheet = workbook.getSheetAt(0)
            val helper = sheet.dataValidationHelper
            val stop = helper.createValidation(helper.createExplicitListConstraint(arrayOf("x", "y")), CellRangeAddressList(0, 0, 1, 1))
            stop.errorStyle = DataValidation.ErrorStyle.STOP
            stop.showErrorBox = true
            stop.createPromptBox("Pick", "x or y")
            stop.showPromptBox = true
            sheet.addValidationData(stop)
            val warning = helper.createValidation(helper.createIntegerConstraint(org.apache.poi.ss.usermodel.DataValidationConstraint.OperatorType.BETWEEN, "1", "9"), CellRangeAddressList(1, 1, 1, 1))
            warning.errorStyle = DataValidation.ErrorStyle.WARNING
            warning.showErrorBox = true
            sheet.addValidationData(warning)
        }
        val session = session(file, "xlsx")
        val rule = session.rule(0, 0, 1)!!
        assertEquals(listOf("x", "y"), rule.list)
        assertEquals("x or y", rule.prompt)
        assertTrue(session.set(0, 1, "z") is EditSession.Outcome.Rejected)
        assertFalse(session.canUndo)
        assertTrue(session.set(0, 1, "x") is EditSession.Outcome.Applied)
        assertTrue(session.set(1, 1, "20") is EditSession.Outcome.Rejected)
        assertTrue(session.set(1, 1, "20", allowWarning = true) is EditSession.Outcome.Applied)

        assertEquals(EditSession.Preview.Value("3"), session.preview(0, 3, 0, "SUM(A1:A2)"))
        assertEquals(EditSession.Preview.Value("x"), session.preview(0, 3, 0, "B1"))
        assertTrue(session.preview(0, 3, 0, "SUM(") is EditSession.Preview.Invalid)
        session.close()
    }

    @Test
    fun entryBlocksWhatTheEditorCannotHold() {
        val poi = PoiSource(PoiBook.open(workbookFile(xls = false), "xlsx", false))
        assertNull(EditEntry.block(poi, 1024, false, EditLimits.MAX_CELLS))
        assertEquals(EditLimits.Block.SESSION, EditEntry.block(poi, 1024, true, EditLimits.MAX_CELLS))
        assertEquals(EditLimits.Block.FILE_SIZE, EditEntry.block(poi, EditLimits.MAX_FILE_BYTES + 1, false, EditLimits.MAX_CELLS))
        poi.close()

        // A csv is counted up to what the device can edit now. zh-CN: csv 的单元格数统计到本机当前可编辑的上限为止.
        val file = temp.newFile("cells.csv")
        file.writeText("a,b,c\n1,2,3\n4,5,6\n")
        val csv = BookOpener.open(file, BookOpener.Request(displayName = "cells.csv", parse = CsvParse(numbers = false))) as CsvBook
        val paged = PagedSource(csv)
        assertNull(EditEntry.block(paged, file.length(), false, 9))
        assertEquals(EditLimits.Block.CELLS, EditEntry.block(paged, file.length(), false, 8))
        assertEquals(EditLimits.Block.FILE_SIZE, EditEntry.block(paged, EditLimits.MAX_FILE_BYTES + 1, false, 9))
        paged.close()
        assertEquals(EditLimits.Block.UNSUPPORTED, EditEntry.block(null, 0, false, 9))
    }

    @Test
    fun aWholeCsvLoadReportsItsProgressAndStopsWhenCancelled() {
        // The viewer's whole csv load (D465, Q263 (c)): the count, a rising progress up to 1, and a cancel within one row.
        // zh-CN: 查看器整份载入 csv (D465, Q263 (c)): 计数, 递增到 1 的进度, 以及一行之内生效的取消.
        val file = temp.newFile("progress.csv")
        file.bufferedWriter().use { out -> repeat(5000) { out.write("$it,text $it,${it * 2}\n") } }
        val csv = BookOpener.open(file, BookOpener.Request(displayName = "progress.csv")) as CsvBook
        var cells = 0L
        assertNull(EditEntry.block(PagedSource(csv), file.length(), false, EditLimits.MAX_CELLS) { cells = it })
        assertEquals(15_000L, cells)
        val shares = ArrayList<Float>()
        val editor = EditEntry.csvEditor(csv, null, { shares += it }, cells)
        assertTrue(shares.size > 2)
        assertEquals(shares.sorted(), shares)
        assertTrue(shares.first() < EditEntry.MAKE_SHARE)
        assertTrue(shares.last() > EditEntry.MAKE_SHARE && shares.last() <= 1f)
        assertEquals(9998.0, editor.workbook.getSheetAt(0).getRow(4999).getCell(2).numericCellValue, 0.0)
        editor.close()

        val op = Op(0, "test", null)
        val failure = runCatching {
            EditEntry.csvEditor(csv, op, { share -> if (share > 0.1f) op.cancel() }, cells)
        }.exceptionOrNull()
        assertEquals(XlsxErrorCodes.CANCELLED, (failure as XlsxFailure).code)
    }

    @Test
    fun historyAndCheckpointsAreBounded() {
        val session = session(workbookFile(xls = false), "xlsx")
        repeat(EditLimits.CHECKPOINTS + 2) { session.run(EditCommand.Lines(0, RowColumnOps.Axis.COLUMNS, 3, 1, insert = false)) }
        assertEquals(EditLimits.CHECKPOINTS, session.undoCount)
        repeat(EditLimits.HISTORY + 5) { session.set(5, 5, it.toString()) }
        assertEquals(EditLimits.HISTORY, session.undoCount)
        session.markSaved()
        session.undo()
        assertTrue(session.dirty)
        session.redo()
        assertFalse(session.dirty)
        while (session.canUndo) session.undo()
        // The oldest steps were dropped, so the state never matches the unsaved start again. zh-CN: 最早的步骤已丢弃, 状态不会再回到起点.
        assertTrue(session.dirty)
        session.close()
    }

}

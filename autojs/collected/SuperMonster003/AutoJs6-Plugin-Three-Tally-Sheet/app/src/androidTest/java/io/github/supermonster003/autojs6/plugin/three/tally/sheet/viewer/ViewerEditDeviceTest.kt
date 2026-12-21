package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.SystemClock
import android.view.InputDevice
import android.view.KeyEvent
import android.view.MotionEvent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.assertIsFocused
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTouchInput
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.BorderPreset
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.CellArea
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditCommand
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditSession
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.StylePatch
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.usermodel.WorkbookFactory
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * Roadmap P3.2 and P3.3 on a device, through the viewer's edit controller: values, rows, sheets, undo and redo, then
 * saving and reading back xlsx, xls and csv (encoding, delimiter and line ends kept); styles of a range with borders,
 * a number format, a column width and a row height; a read-only file saves only as a new file, whose extension picks
 * the format; a file opens editable and `ACTION_EDIT` too (roadmap P12.5); a file over 20 MB does not enter it (D132); on the grid, a long
 * press that drags on extends the range, and so does a tap with Shift held, whether the touch carries Shift or the
 * Shift key comes on its own (Q62).
 * zh-CN: 在设备上经查看器的编辑控制器验证路线图 P3.2 与 P3.3: 改值, 行, 工作表, 撤销与重做, 然后保存并读回 xlsx, xls 与 csv
 * (保留编码, 分隔符与换行符); 区域样式 (含边框, 数字格式, 列宽与行高); 只读文件只能另存为, 扩展名决定格式; `ACTION_EDIT` 打开后直接进入编辑器;
 * 超过 20 MB 的文件不进入编辑器 (D132); 在网格上长按后继续拖动扩展所选区域, 按住 Shift 点按也扩展, 不论 Shift 带在触摸事件里还是作为单独的按键 (Q62).
 */
@RunWith(AndroidJUnit4::class)
class ViewerEditDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val instrumentation
        get() = InstrumentationRegistry.getInstrumentation()

    private val context: Context
        get() = instrumentation.targetContext

    @Test
    fun xlsxValuesRowsSheetsUndoRedoAndSave() = valuesRowsSheetsUndoRedoAndSave(xls = false)

    @Test
    fun xlsValuesRowsSheetsUndoRedoAndSave() = valuesRowsSheetsUndoRedoAndSave(xls = true)

    private fun valuesRowsSheetsUndoRedoAndSave(xls: Boolean) {
        val file = scratch(if (xls) "book.xls" else "book.xlsx").apply { writeBook(this, xls) }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            ready(scenario)
            val model = model(scenario)
            val edit = model.edit
            // The file opens editable (roadmap P12.5); entering again is a no-op. zh-CN: 文件打开后即可编辑 (路线图 P12.5); 再次进入不做任何事.
            assertTrue(edit.editing)
            assertDone(result { done -> model.startEdit(done) })
            assertTrue(edit.editing)
            assertTrue(edit.state!!.writable)
            assertFalse(edit.state!!.dirty)
            compose.onNodeWithContentDescription(context.getString(R.string.viewer_edit_undo)).assertExists()

            // A value recalculates the formula below it. zh-CN: 改值后下方的公式重算.
            assertDone(result { done -> edit.setCell(0, 0, 0, "10", false, done) })
            assertEquals("12", text(model.document, 3, 1))
            assertTrue(edit.state!!.dirty)
            assertDone(result { done -> edit.undo(done) })
            assertEquals("3", text(model.document, 3, 1))
            assertFalse(edit.state!!.dirty)
            assertDone(result { done -> edit.redo(done) })
            assertEquals("12", text(model.document, 3, 1))

            // Rows: inserting moves the formula, deleting is undone from a checkpoint. zh-CN: 行: 插入使公式下移, 删除经检查点撤销.
            assertDone(result { done -> edit.run(EditCommand.Lines(0, RowColumnOps.Axis.ROWS, 1, 2, insert = true), done = done) })
            assertEquals("12", text(model.document, 5, 1))
            assertEquals("SUM(A1:A4)", formula(model.document, 5, 1))
            assertDone(result { done -> edit.undo(done) })
            assertDone(result { done -> edit.run(EditCommand.Lines(0, RowColumnOps.Axis.ROWS, 0, 1, insert = false), done = done) })
            assertEquals("2", text(model.document, 1, 1))
            assertDone(result { done -> edit.undo(done) })
            assertEquals("10", text(model.document, 1, 1))
            assertEquals("12", text(model.document, 3, 1))

            // A new sheet with a formula into the first one. zh-CN: 新工作表, 其公式引用第一个工作表.
            assertDone(result { done -> edit.run(EditCommand.AddSheet(null, "Extra", 0), done = done) })
            await(scenario) { m -> m.document.sheets.takeIf { it.size == 2 } }
            assertDone(result { done -> edit.setCell(1, 0, 1, "=Data!A3*2", false, done) })
            assertDone(result { done -> edit.undo(done) })
            assertTrue(edit.state!!.canRedo)
            assertDone(result { done -> edit.redo(done) })
            assertFalse(edit.state!!.canRedo)

            val saved = result { done -> edit.save(done) }
            assertTrue("saved: $saved", saved is EditController.Result.Saved)
            assertFalse(edit.state!!.dirty)
            scenario.onActivity { model(it).leaveEdit() }
            await(scenario) { m -> m.document.frame?.takeIf { !m.edit.editing && m.document.phase == ViewerDocument.Phase.Ready } }
        }
        WorkbookFactory.create(file, null, true).use { workbook ->
            assertEquals(listOf("Data", "Extra"), (0 until workbook.numberOfSheets).map { workbook.getSheetName(it) })
            val data = workbook.getSheet("Data")
            assertEquals(10.0, data.getRow(0).getCell(0).numericCellValue, 0.0)
            assertEquals("SUM(A1:A2)", data.getRow(2).getCell(0).cellFormula)
            assertEquals(12.0, data.getRow(2).getCell(0).numericCellValue, 0.0)
            assertEquals(24.0, workbook.getSheet("Extra").getRow(0).getCell(1).numericCellValue, 0.0)
        }
    }

    @Test
    fun xlsxStylesOfARangeSaveAndReadBack() = stylesOfARange(xls = false)

    @Test
    fun xlsStylesOfARangeSaveAndReadBack() = stylesOfARange(xls = true)

    private fun stylesOfARange(xls: Boolean) {
        val file = scratch(if (xls) "styles.xls" else "styles.xlsx").apply { writeBook(this, xls) }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            ready(scenario)
            val model = model(scenario)
            val edit = model.edit
            assertDone(result { done -> model.startEdit(done) })
            val area = CellArea(0, 0, 2, 1)
            val spec = StyleSpec.parse(mapOf("font" to mapOf("bold" to true), "fill" to "#FFEE00", "align" to "center", "wrap" to true), "style")
            assertDone(result { done -> edit.run(EditCommand.StyleRange(0, area, StylePatch.Spec(spec)), done = done) })
            assertDone(result { done -> edit.run(EditCommand.StyleRange(0, area, StylePatch.Borders(BorderPreset.OUTLINE)), done = done) })
            assertDone(result { done -> edit.run(EditCommand.StyleRange(0, CellArea.cell(0, 0), StylePatch.Spec(StyleSpec.numberFormat("#,##0.00"))), done = done) })
            assertEquals("1.00", text(model.document, 1, 1))
            assertDone(result { done -> edit.run(EditCommand.ColumnWidth(0, 1..1, 20 * 256), done = done) })
            assertDone(result { done -> edit.run(EditCommand.RowHeight(0, 0..0, 600), done = done) })
            // Undo and redo the row height. zh-CN: 撤销并重做行高.
            assertDone(result { done -> edit.undo(done) })
            assertDone(result { done -> edit.redo(done) })
            val style = callback<EditSession.StyleState?> { done -> edit.style(0, 1, 1, done) }!!
            assertTrue(style.bold)
            assertTrue(style.wrap)
            assertEquals("center", style.align)
            assertTrue(result { done -> edit.save(done) } is EditController.Result.Saved)
        }
        WorkbookFactory.create(file, null, true).use { workbook ->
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
    }

    @Test
    fun csvKeepsEncodingDelimiterAndLineEnds() {
        val cafe = "caf" + 233.toChar()
        val bom = byteArrayOf(0xEF.toByte(), 0xBB.toByte(), 0xBF.toByte())
        val file = scratch("semicolons.csv").apply { writeBytes(bom + "id;name\r\n007;$cafe\r\n1.5;b\r\n".toByteArray(Charsets.UTF_8)) }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            ready(scenario)
            val model = model(scenario)
            val edit = model.edit
            assertDone(result { done -> model.startEdit(done) })
            assertTrue(edit.state!!.csv)
            assertDone(result { done -> edit.setCell(0, 2, 1, "x", false, done) })
            assertDone(result { done -> edit.run(EditCommand.Lines(0, RowColumnOps.Axis.ROWS, 1, 1, insert = true), done = done) })
            assertDone(result { done -> edit.setCell(0, 1, 0, "2", false, done) })
            assertDone(result { done -> edit.setCell(0, 1, 1, "y", false, done) })
            assertEquals("x", text(model.document, 4, 2))
            assertDone(result { done -> edit.undo(done) })
            assertDone(result { done -> edit.undo(done) })
            assertEquals(null, text(model.document, 2, 1)?.takeIf { it.isNotEmpty() })
            assertDone(result { done -> edit.redo(done) })
            assertDone(result { done -> edit.redo(done) })
            assertEquals("y", text(model.document, 2, 2))
            // A style is kept only while editing; the first one shows a notice. zh-CN: 样式只在编辑期间保留; 第一次会显示提示.
            val styled = result { done -> edit.run(EditCommand.StyleRange(0, CellArea.cell(0, 0), StylePatch.Borders(BorderPreset.ALL)), done = done) }
            assertTrue((styled as EditController.Result.Done).styleNotice)
            assertTrue(result { done -> edit.save(done) } is EditController.Result.Saved)
        }
        val bytes = file.readBytes()
        assertTrue("the BOM stays", bytes.size > 3 && bytes.copyOfRange(0, 3).contentEquals(bom))
        assertEquals("id;name\r\n2;y\r\n007;$cafe\r\n1.5;x\r\n", String(bytes, 3, bytes.size - 3, Charsets.UTF_8))
    }

    @Test
    fun readOnlyFileSavesOnlyAsANewFile() {
        val file = scratch("locked.xlsx").apply { writeBook(this, xls = false) }
        val copy = scratch("copy.csv")
        assertTrue(file.setReadOnly())
        try {
            ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
                ready(scenario)
                val model = model(scenario)
                val edit = model.edit
                assertDone(result { done -> model.startEdit(done) })
                assertFalse(edit.state!!.writable)
                assertDone(result { done -> edit.setCell(0, 0, 1, "note", false, done) })
                assertEquals(EditController.Result.ReadOnly, result { done -> edit.save(done) })
                // The extension of the new file picks csv. zh-CN: 新文件的扩展名选定 csv.
                val saved = result { done -> model.saveEditAs(Uri.fromFile(copy), "xlsx", done) }
                assertTrue("saved: $saved", saved is EditController.Result.Saved)
                assertEquals("csv", edit.state!!.format)
                assertTrue(edit.state!!.writable)
                assertFalse(edit.state!!.dirty)
            }
            // A new csv starts with the UTF-8 BOM like the converter's (`bom` true by default); records keep the width of
            // the used range (D56). zh-CN: 新 csv 与转换一样以 UTF-8 BOM 开头 (`bom` 默认 true); 每条记录保持已用范围的宽度 (D56).
            val bytes = copy.readBytes()
            assertTrue("the BOM", bytes.size > 3 && bytes[0] == 0xEF.toByte() && bytes[1] == 0xBB.toByte() && bytes[2] == 0xBF.toByte())
            assertEquals("1,note\n2,\n3,\n", String(bytes, 3, bytes.size - 3, Charsets.UTF_8).replace("\r\n", "\n"))
            WorkbookFactory.create(file, null, true).use { workbook -> assertEquals(null, workbook.getSheetAt(0).getRow(0).getCell(1)) }
        } finally {
            file.setWritable(true)
        }
    }

    @Test
    fun actionEditEntersTheEditor() {
        val directory = context.getExternalFilesDir(null) ?: return
        val file = File(directory, "device-edit-intent.xlsx").apply { delete() }
        writeBook(file, xls = false)
        try {
            val intent = Intent(Intent.ACTION_EDIT, Uri.fromFile(file)).setClass(context, ThreeTallySheetViewerActivity::class.java)
            ActivityScenario.launch<ThreeTallySheetViewerActivity>(intent).use { scenario ->
                await(scenario) { m -> m.edit.state }
                val model = model(scenario)
                assertTrue(model.edit.state!!.writable)
                assertDone(result { done -> model.edit.setCell(0, 0, 0, "5", false, done) })
                assertTrue(result { done -> model.edit.save(done) } is EditController.Result.Saved)
            }
            WorkbookFactory.create(file, null, true).use { workbook ->
                assertEquals(5.0, workbook.getSheetAt(0).getRow(0).getCell(0).numericCellValue, 0.0)
                assertEquals(7.0, workbook.getSheetAt(0).getRow(2).getCell(0).numericCellValue, 0.0)
            }
        } finally {
            file.delete()
        }
    }

    @Test
    fun fileOverTheSizeLimitDoesNotEnterTheEditor() {
        val file = scratch("large.csv")
        val line = "1234567890,abcdefghijklmnopqrstuvwxyz,1234567890,abcdefghijklmnopqrstuvwxyz\n".toByteArray()
        FileOutputStream(file).buffered(1 shl 20).use { out ->
            var written = 0L
            while (written <= EditLimits.MAX_FILE_BYTES) {
                out.write(line)
                written += line.size
            }
        }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            ready(scenario)
            val model = model(scenario)
            val result = callback<EditController.Result>(READ_ALL_MS) { done -> model.startEdit(done) }
            assertEquals(EditLimits.Block.FILE_SIZE, (result as EditController.Result.Blocked).block)
            assertFalse(model.edit.editing)
        }
        file.delete()
    }

    @Test
    fun longPressThenDragExtendsTheRange() {
        val file = scratch("drag.xlsx")
        writeGrid(file)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            ready(scenario)
            val model = model(scenario)
            assertDone(result { done -> model.startEdit(done) })
            await(scenario) { m -> m.grid.geometry() }
            val b2 = cellCenter(scenario, 2, 2)
            val c3 = cellCenter(scenario, 3, 3)
            val grid = compose.onNodeWithTag(TAG_GRID)
            val paste = context.getString(R.string.viewer_edit_paste)

            // A long press on B2 that drags on to C3 selects B2:C3 and opens no menu. zh-CN: 在 B2 长按后拖到 C3: 选中 B2:C3, 不弹菜单.
            grid.performTouchInput {
                down(b2)
                advanceEventTime(viewConfiguration.longPressTimeoutMillis + LONG_PRESS_EXTRA_MS)
                moveTo(Offset(c3.x, b2.y))
                moveTo(c3)
                up()
            }
            compose.waitForIdle()
            assertEquals(CellRange(2, 2, 3, 3), range(scenario))
            compose.onNodeWithText(paste).assertDoesNotExist()

            // A long press released in place keeps the range and opens the menu. zh-CN: 原地长按松手: 保留所选区域并弹出菜单.
            grid.performTouchInput {
                down(c3)
                advanceEventTime(viewConfiguration.longPressTimeoutMillis + LONG_PRESS_EXTRA_MS)
                up()
            }
            compose.waitForIdle()
            compose.onNodeWithText(paste).assertExists()
            assertEquals(CellRange(2, 2, 3, 3), range(scenario))
        }
        file.delete()
    }

    @Test
    fun shiftTapExtendsTheRange() {
        val file = scratch("shift.xlsx")
        writeGrid(file)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            ready(scenario)
            val model = model(scenario)
            assertDone(result { done -> model.startEdit(done) })
            await(scenario) { m -> m.grid.geometry() }
            compose.waitForIdle()
            // Editing gives the grid key focus, so that it hears the Shift key. zh-CN: 进入编辑后网格持有按键焦点, 以便收到 Shift 键.
            compose.onNodeWithTag(TAG_GRID).assertIsFocused()

            // Shift held on a keyboard of the device: the touch itself carries it. zh-CN: 设备上的键盘按住 Shift: 触摸事件自身带着它.
            tapOnScreen(scenario, 2, 2, 0)
            assertEquals(CellRange(2, 2, 2, 2), range(scenario))
            tapOnScreen(scenario, 3, 3, KeyEvent.META_SHIFT_ON or KeyEvent.META_SHIFT_LEFT_ON)
            assertEquals(CellRange(2, 2, 3, 3), range(scenario))

            // Shift as a key and a touch without it, as scrcpy sends them. zh-CN: Shift 是按键, 触摸事件不带它, 与 scrcpy 发送的一样.
            tapOnScreen(scenario, 1, 1, 0)
            assertEquals(CellRange(1, 1, 1, 1), range(scenario))
            instrumentation.sendKeySync(KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_SHIFT_LEFT))
            tapOnScreen(scenario, 4, 2, 0)
            instrumentation.sendKeySync(KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_SHIFT_LEFT))
            assertEquals(CellRange(1, 1, 4, 2), range(scenario))

            // Once Shift is up a tap selects one cell again. zh-CN: 松开 Shift 后点按重新只选一个单元格.
            tapOnScreen(scenario, 3, 4, 0)
            assertEquals(CellRange(3, 4, 3, 4), range(scenario))

            // The focused grid leaves Back to the viewer: without changes one press closes it (roadmap P12.5).
            // zh-CN: 持有焦点的网格不拦返回键: 没有改动时按一次即关闭查看器 (路线图 P12.5).
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
            while (scenario.state != androidx.lifecycle.Lifecycle.State.DESTROYED) {
                if (SystemClock.uptimeMillis() > deadline) fail("the viewer is still " + scenario.state)
                SystemClock.sleep(POLL_MS)
            }
        }
        file.delete()
    }

    /** A 4 x 4 sheet of numbers. zh-CN: 4 x 4 的数字工作表. */
    private fun writeGrid(file: File) {
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Data")
            for (r in 0 until 4) {
                val row = sheet.createRow(r)
                for (c in 0 until 4) row.createCell(c).setCellValue((r * 4 + c).toDouble())
            }
            FileOutputStream(file).use { out -> workbook.write(out) }
        }
    }

    /**
     * Taps a cell (1-based) through the input system with [metaState], as an injected touch arrives.
     * zh-CN: 经输入系统以 [metaState] 点按单元格 (1 基), 与注入的触摸到达的方式相同.
     */
    private fun tapOnScreen(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, row: Int, column: Int, metaState: Int) {
        val center = cellCenter(scenario, row, column)
        val origin = compose.onNodeWithTag(TAG_GRID).fetchSemanticsNode().positionOnScreen
        val x = origin.x + center.x
        val y = origin.y + center.y
        val downTime = SystemClock.uptimeMillis()
        for (action in intArrayOf(MotionEvent.ACTION_DOWN, MotionEvent.ACTION_UP)) {
            val event = MotionEvent.obtain(downTime, SystemClock.uptimeMillis(), action, x, y, metaState)
            event.source = InputDevice.SOURCE_TOUCHSCREEN
            instrumentation.sendPointerSync(event)
            event.recycle()
        }
        compose.waitForIdle()
    }

    /** The center of a cell (1-based), in the grid's coordinates. zh-CN: 单元格 (1 基) 的中心, 以网格为坐标系. */
    private fun cellCenter(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, row: Int, column: Int): Offset {
        var center: Offset? = null
        scenario.onActivity { activity ->
            val grid = model(activity).grid
            val g = grid.geometry()!!
            center = Offset(
                (g.columnX(column, grid.scrollX) + g.columnX(column + 1, grid.scrollX)) / 2,
                (g.rowY(row, grid.scrollY) + g.rowY(row + 1, grid.scrollY)) / 2,
            )
        }
        return center!!
    }

    private fun range(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): CellRange? {
        var range: CellRange? = null
        scenario.onActivity { range = model(it).grid.range() }
        return range
    }

    private fun writeBook(file: File, xls: Boolean) {
        val workbook: Workbook = if (xls) HSSFWorkbook() else XSSFWorkbook()
        workbook.use {
            val sheet = it.createSheet("Data")
            sheet.createRow(0).createCell(0).setCellValue(1.0)
            sheet.createRow(1).createCell(0).setCellValue(2.0)
            sheet.createRow(2).createCell(0).cellFormula = "SUM(A1:A2)"
            it.creationHelper.createFormulaEvaluator().evaluateAll()
            FileOutputStream(file).use { out -> it.write(out) }
        }
    }

    private fun assertDone(result: EditController.Result) {
        assertTrue("expected Done, got $result" + ((result as? EditController.Result.Failed)?.error?.let { ": $it" } ?: ""), result is EditController.Result.Done)
    }

    private fun ready(scenario: ActivityScenario<ThreeTallySheetViewerActivity>) {
        await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
    }

    private fun model(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        var model: ViewerViewModel? = null
        scenario.onActivity { model = model(it) }
        return model!!
    }

    private fun model(activity: ThreeTallySheetViewerActivity): ViewerViewModel = ViewModelProvider(activity)[ViewerViewModel::class.java]

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            // The compose rule drives the frame clock: without this the screen does not recompose (an ACTION_EDIT never
            // reaches the editor). zh-CN: compose 规则驱动帧时钟: 不等待它, 界面不会重组 (ACTION_EDIT 永远进不了编辑器).
            compose.waitForIdle()
            var value: T? = null
            scenario.onActivity { value = probe(model(it)) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) {
                val m = model(scenario)
                fail("timed out; phase=" + m.document.phase + ", readOnly=" + m.readOnly + ", editing=" + m.edit.editing)
            }
            SystemClock.sleep(POLL_MS)
        }
    }

    /** Row [row] (1-based) read on the document thread. zh-CN: 在文档线程上读取的第 [row] 行 (1 基). */
    private fun row(document: ViewerDocument, row: Int): GridRow {
        val latch = CountDownLatch(1)
        var result: GridRow? = null
        document.withSource { _, content ->
            try {
                result = content!!.row(row)
            } finally {
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        return result!!
    }

    private fun text(document: ViewerDocument, row: Int, column: Int): String? = row(document, row).cell(column)?.text

    private fun formula(document: ViewerDocument, row: Int, column: Int): String? = row(document, row).cell(column)?.formula

    /** Runs an edit call on the main thread and waits for its result. zh-CN: 在主线程上执行编辑调用并等待其结果. */
    private fun result(call: (done: (EditController.Result) -> Unit) -> Unit): EditController.Result = callback(TIMEOUT_MS, call)

    /** Runs [call] on the main thread and waits for its callback. zh-CN: 在主线程上运行 [call] 并等待其回调. */
    private fun <T> callback(timeout: Long = TIMEOUT_MS, call: (done: (T) -> Unit) -> Unit): T {
        val latch = CountDownLatch(1)
        var result: Any? = null
        InstrumentationRegistry.getInstrumentation().runOnMainSync {
            call { value ->
                result = value
                latch.countDown()
            }
        }
        assertTrue(latch.await(timeout, TimeUnit.MILLISECONDS))
        @Suppress("UNCHECKED_CAST")
        return result as T
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-edit-$name").apply {
        setWritable(true)
        delete()
    }

    private companion object {

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

        /** Held past the long press timeout. zh-CN: 超过长按超时之后再按住的时间. */
        const val LONG_PRESS_EXTRA_MS = 200L

        /** Counting the cells of a large csv on a slow emulator. zh-CN: 在慢速模拟器上统计大 csv 的单元格数. */
        const val READ_ALL_MS = 300_000L

    }

}

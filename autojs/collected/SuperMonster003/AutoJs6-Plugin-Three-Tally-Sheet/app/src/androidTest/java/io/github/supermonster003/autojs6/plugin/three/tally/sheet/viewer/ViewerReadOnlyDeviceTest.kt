package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.ClipboardManager
import android.content.Context
import android.os.SystemClock
import android.view.KeyEvent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditLimits
import org.apache.poi.ss.usermodel.WorkbookFactory
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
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
 * Roadmap P12.5 on a device: a file opens editable at once (no "Edit" step, no checkpoint directory until the first
 * change); "Read-only mode" in the menu locks the input but keeps unsaved changes, range selection and copying, and
 * turning it off brings the editor back; a csv of any size within the whole load bounds opens editable (D465, Q263 (c)),
 * showing how far the load is, and Back during the load closes the viewer and stops it; a csv over the size or cell
 * bound is read-only with the mode dimmed, says why when it opens, and a tap on the mode tells why again; Back with
 * unsaved changes asks to save, drop or cancel.
 * zh-CN: 在设备上验证路线图 P12.5: 文件打开后立即可编辑 (没有 "编辑" 这一步, 第一次修改之前不建检查点目录); 菜单中的 "只读模式" 锁住输入, 但保留
 * 未保存的改动, 区域选择与复制, 关闭它后恢复编辑; 整份载入上限之内任意大小的 csv 都打开即可编辑 (D465, Q263 (c)), 载入时显示进度, 载入中按返回键
 * 关闭查看器并停止载入; 超过大小或单元格上限的 csv 只读且该项置灰, 打开时说明原因, 点按该项再次说明; 有未保存的改动时返回键询问保存, 不保存或取消.
 */
@RunWith(AndroidJUnit4::class)
class ViewerReadOnlyDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val instrumentation
        get() = InstrumentationRegistry.getInstrumentation()

    private val context: Context
        get() = instrumentation.targetContext

    @Test
    fun aFileOpensEditableAtOnce() {
        val file = scratch("open.xlsx").apply { writeGrid(this) }
        val before = checkpointDirectories()
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = ready(scenario)
            assertTrue(model.edit.editing)
            assertFalse(model.readOnly)
            assertTrue(model.document.frame!!.padded)
            compose.onNodeWithContentDescription(context.getString(R.string.viewer_edit_undo)).assertExists()
            compose.onNodeWithContentDescription(context.getString(R.string.viewer_edit_bold)).assertExists()
            // No "Edit" pencil and no "Done" check (Q258 (a)). zh-CN: 没有 "编辑" 铅笔与 "完成" 对勾 (Q258 (a)).
            compose.onNodeWithContentDescription(context.getString(R.string.viewer_edit)).assertDoesNotExist()
            compose.onNodeWithContentDescription(context.getString(R.string.viewer_edit_done)).assertDoesNotExist()
            // Viewing adds no checkpoint directory. zh-CN: 只查看不会多出检查点目录.
            assertEquals(before, checkpointDirectories())
        }
        file.delete()
    }

    @Test
    fun readOnlyModeLocksTheInputButKeepsTheChanges() {
        val file = scratch("lock.xlsx").apply { writeGrid(this) }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = ready(scenario)
            val edit = model.edit
            assertDone(result { done -> edit.setCell(0, 0, 0, "99", false, done) })
            assertTrue(edit.state!!.dirty)

            toggleReadOnly()
            await(scenario) { m -> m.document.frame?.takeIf { m.edit.readOnly && !it.padded } }
            assertTrue(model.readOnly)
            // Changing entries are locked, saving is not. zh-CN: 修改入口被锁住, 保存仍可用.
            compose.onNodeWithContentDescription(context.getString(R.string.viewer_edit_undo)).assertIsNotEnabled()
            compose.onNodeWithContentDescription(context.getString(R.string.viewer_edit_save)).assertIsEnabled()
            compose.onNodeWithContentDescription(context.getString(R.string.viewer_edit_bold)).assertDoesNotExist()

            // A long press that drags selects a range; the menu copies it and offers no paste. zh-CN: 长按拖动选择区域; 菜单可复制, 不提供粘贴.
            await(scenario) { m -> m.grid.geometry() }
            dragRange(scenario, CellRef(2, 2), CellRef(3, 3))
            assertEquals(CellRange(2, 2, 3, 3), range(scenario))
            longPress(scenario, CellRef(3, 3))
            compose.onNodeWithText(context.getString(R.string.viewer_edit_paste)).assertDoesNotExist()
            compose.onNodeWithText(context.getString(R.string.viewer_copy_range)).performClick()
            awaitClip("5\t6\n9\t10")

            // Off again: the editor and the change are back. zh-CN: 再次关闭: 编辑器与改动都还在.
            toggleReadOnly()
            await(scenario) { m -> m.document.frame?.takeIf { !m.edit.readOnly && it.padded } }
            assertTrue(edit.state!!.dirty)
            assertTrue(result { done -> edit.save(done) } is EditController.Result.Saved)
        }
        WorkbookFactory.create(file, null, true).use { assertEquals(99.0, it.getSheetAt(0).getRow(0).getCell(0).numericCellValue, 0.0) }
        file.delete()
    }

    @Test
    fun aCsvOverTheOldThresholdOpensEditableAtOnce() {
        // Over the 64 KiB of D451, which D465 removed. zh-CN: 超过 D451 的 64 KiB, 该阈值已由 D465 去掉.
        val file = scratch("large.csv")
        writeCsv(file, 160L * 1024)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = ready(scenario)
            await(scenario, LOAD_MS) { m -> if (m.edit.editing) Unit else null }
            assertFalse(model.edit.readOnly)
            assertFalse(model.readOnly)
            assertNull(model.edit.block)
            assertTrue(model.document.frame!!.padded)
            await(scenario) { m -> if (m.edit.progress == null) Unit else null }
            compose.onNodeWithText(context.getString(R.string.viewer_paged_note)).assertDoesNotExist()

            // The fields are the text of the file, copied in "Read-only mode" from the loaded csv. zh-CN: 字段就是文件中的文本, 在 "只读模式" 下从已载入的 csv 复制.
            toggleReadOnly()
            await(scenario) { m -> m.document.frame?.takeIf { m.edit.readOnly && !it.padded } }
            await(scenario) { m -> m.grid.geometry() }
            dragRange(scenario, CellRef(1, 1), CellRef(2, 2))
            longPress(scenario, CellRef(2, 2))
            compose.onNodeWithText(context.getString(R.string.viewer_copy_range)).performClick()
            awaitClip("r1c1\tr1c2\nr2c1\tr2c2")
        }
        file.delete()
    }

    @Test
    fun backWhileACsvLoadsWholeClosesTheViewerAndStopsTheLoad() {
        // Well within the cell bound of this device, so the load takes long (D465). zh-CN: 远在本机单元格上限之内, 因此载入耗时较长 (D465).
        val fields = minOf(ViewerFiles.fullLoadCells() / 2, 200_000L)
        val file = scratch("slow.csv")
        writeCsvFields(file, fields)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            // The cells are being made: the loading pane shows a progress. zh-CN: 正在生成单元格: 加载界面显示进度.
            val edit = await(scenario, LOAD_MS) { m -> m.edit.takeIf { (it.progress ?: 0f) > 0f } }
            assertEquals(ViewerDocument.Phase.Loading, model(scenario).document.phase)
            compose.onNodeWithTag(TAG_LOADING).assertExists()
            val back = SystemClock.uptimeMillis()
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            awaitDestroyed(scenario)
            // Stopped within moments instead of finishing the load. zh-CN: 很快停止, 而不是把载入做完.
            val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
            var progress: Float? = 0f
            while (progress != null && SystemClock.uptimeMillis() < deadline) {
                SystemClock.sleep(POLL_MS)
                instrumentation.runOnMainSync { progress = edit.progress }
            }
            assertNull("the load did not stop", progress)
            assertTrue(SystemClock.uptimeMillis() - back < TIMEOUT_MS)
        }
        file.delete()
    }

    @Test
    fun aCsvOverTheCellBoundOpensReadOnlyAndTellsWhy() {
        val file = scratch("many-cells.csv")
        writeCsvFields(file, EditLimits.MAX_CELLS + 4)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = ready(scenario)
            await(scenario, LOAD_MS) { m -> m.edit.block }
            assertEquals(EditLimits.Block.CELLS, model.edit.block)
            assertFalse(model.edit.editing)
            assertTrue(model.readOnly)
            assertFalse(model.document.frame!!.styled)
            // The note says why instead of "values only" (D465). zh-CN: 提示说明原因, 而不是 "只显示值" (D465).
            awaitText(context.getString(R.string.viewer_edit_blocked_cells))
            toggleReadOnly()
            compose.onNodeWithText(context.getString(R.string.viewer_edit_blocked_title)).assertExists()
            compose.onNodeWithText(context.getString(R.string.viewer_edit_ok)).performClick()
            assertFalse(model.edit.editing)
        }
        file.delete()
    }

    @Test
    fun aFileOverTheSizeLimitStaysReadOnlyAndTellsWhy() {
        val file = scratch("too-large.csv")
        writeCsv(file, EditLimits.MAX_FILE_BYTES + 1024)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = ready(scenario)
            await(scenario) { m -> m.edit.block }
            assertEquals(EditLimits.Block.FILE_SIZE, model.edit.block)
            assertTrue(model.readOnly)
            awaitText(context.getString(R.string.viewer_edit_blocked_size, (EditLimits.MAX_FILE_BYTES / (1024 * 1024)).toInt()))
            toggleReadOnly()
            compose.onNodeWithText(context.getString(R.string.viewer_edit_blocked_title)).assertExists()
            compose.onNodeWithText(context.getString(R.string.viewer_edit_ok)).performClick()
            assertFalse(model.edit.editing)
        }
        file.delete()
    }

    @Test
    fun backAsksAboutUnsavedChanges() {
        val file = scratch("back.xlsx").apply { writeGrid(this) }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = ready(scenario)
            assertDone(result { done -> model.edit.setCell(0, 0, 0, "7", false, done) })
            compose.waitForIdle()
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            compose.waitForIdle()
            compose.onNodeWithText(context.getString(R.string.viewer_edit_leave_title)).assertExists()
            compose.onNodeWithText(context.getString(R.string.viewer_cancel)).performClick()
            compose.waitForIdle()
            assertEquals(Lifecycle.State.RESUMED, scenario.state)
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            compose.waitForIdle()
            compose.onNodeWithText(context.getString(R.string.viewer_edit_discard)).performClick()
            awaitDestroyed(scenario)
        }
        // Dropped: the file is as it was. zh-CN: 已放弃: 文件保持原样.
        WorkbookFactory.create(file, null, true).use { assertEquals(0.0, it.getSheetAt(0).getRow(0).getCell(0).numericCellValue, 0.0) }
        file.delete()
    }

    @Test
    fun backWithoutChangesClosesTheViewer() {
        val file = scratch("close.xlsx").apply { writeGrid(this) }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            ready(scenario)
            compose.waitForIdle()
            instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
            awaitDestroyed(scenario)
        }
        file.delete()
    }

    // ---- Steps. zh-CN: 步骤. ----

    private fun toggleReadOnly() {
        compose.onNodeWithContentDescription(context.getString(R.string.viewer_more)).performClick()
        compose.waitForIdle()
        compose.onNodeWithTag(ViewerMenus.TAG_READ_ONLY).performClick()
        compose.waitForIdle()
    }

    private fun dragRange(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, from: CellRef, to: CellRef) {
        val start = cellCenter(scenario, from.row, from.column)
        val end = cellCenter(scenario, to.row, to.column)
        compose.onNodeWithTag(TAG_GRID).performTouchInput {
            down(start)
            advanceEventTime(viewConfiguration.longPressTimeoutMillis + LONG_PRESS_EXTRA_MS)
            moveTo(Offset(end.x, start.y))
            moveTo(end)
            up()
        }
        compose.waitForIdle()
    }

    private fun longPress(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, at: CellRef) {
        val center = cellCenter(scenario, at.row, at.column)
        compose.onNodeWithTag(TAG_GRID).performTouchInput {
            down(center)
            advanceEventTime(viewConfiguration.longPressTimeoutMillis + LONG_PRESS_EXTRA_MS)
            up()
        }
        compose.waitForIdle()
    }

    private fun awaitClip(expected: String) {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        var text: String? = null
        while (SystemClock.uptimeMillis() < deadline) {
            instrumentation.runOnMainSync {
                text = runCatching { context.getSystemService(ClipboardManager::class.java)?.primaryClip?.getItemAt(0)?.text?.toString() }.getOrNull()
            }
            if (text == expected) return
            SystemClock.sleep(POLL_MS * 2)
        }
        fail("clipboard: $text")
    }

    /** Waits for a snackbar (or any node) showing [text]. zh-CN: 等待显示 [text] 的提示条 (或任意节点). */
    private fun awaitText(text: String) {
        compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithText(text).fetchSemanticsNodes().isNotEmpty() }
    }

    private fun awaitDestroyed(scenario: ActivityScenario<ThreeTallySheetViewerActivity>) {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (scenario.state != Lifecycle.State.DESTROYED) {
            if (SystemClock.uptimeMillis() > deadline) fail("the viewer is still " + scenario.state)
            SystemClock.sleep(POLL_MS)
        }
    }

    // ---- Helpers. zh-CN: 辅助函数. ----

    private fun checkpointDirectories(): Int = File(context.cacheDir, "viewer-edit").listFiles()?.size ?: 0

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

    /** A csv of at least [bytes] bytes, four columns, cells `r<row>c<column>`. zh-CN: 至少 [bytes] 字节的 csv, 四列, 单元格为 `r<行>c<列>`. */
    private fun writeCsv(file: File, bytes: Long) {
        FileOutputStream(file).buffered(1 shl 20).use { out ->
            var written = 0L
            var row = 1
            while (written < bytes) {
                val line = (1..4).joinToString(",", postfix = "\n") { "r${row}c$it" }.toByteArray()
                out.write(line)
                written += line.size
                row++
            }
        }
    }

    /** A csv of [fields] one-digit fields, four a row. zh-CN: 含 [fields] 个一位数字段的 csv, 每行四个. */
    private fun writeCsvFields(file: File, fields: Long) {
        FileOutputStream(file).buffered(1 shl 20).use { out ->
            val line = "1,2,3,4\n".toByteArray()
            repeat(((fields + 3) / 4).toInt()) { out.write(line) }
        }
    }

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

    private fun assertDone(result: EditController.Result) {
        assertTrue("expected Done, got $result" + ((result as? EditController.Result.Failed)?.error?.let { ": $it" } ?: ""), result is EditController.Result.Done)
    }

    private fun ready(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        await(scenario, LOAD_MS) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
        return model(scenario)
    }

    private fun model(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        var model: ViewerViewModel? = null
        scenario.onActivity { model = model(it) }
        return model!!
    }

    private fun model(activity: ThreeTallySheetViewerActivity): ViewerViewModel = ViewModelProvider(activity)[ViewerViewModel::class.java]

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, timeout: Long = TIMEOUT_MS, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + timeout
        while (true) {
            compose.waitForIdle()
            var value: T? = null
            scenario.onActivity { value = probe(model(it)) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) {
                val m = model(scenario)
                fail("timed out; phase=" + m.document.phase + ", readOnly=" + m.readOnly + ", editing=" + m.edit.editing + ", block=" + m.edit.block)
            }
            SystemClock.sleep(POLL_MS)
        }
    }

    /** Runs an edit call on the main thread and waits for its result. zh-CN: 在主线程上执行编辑调用并等待其结果. */
    private fun result(call: (done: (EditController.Result) -> Unit) -> Unit): EditController.Result {
        val latch = CountDownLatch(1)
        var result: EditController.Result? = null
        instrumentation.runOnMainSync {
            call { value ->
                result = value
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        return result!!
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-read-only-$name").apply { delete() }

    private companion object {

        const val TIMEOUT_MS = 30_000L

        /** Opening and loading a 20 MB csv on a slow emulator. zh-CN: 在慢速模拟器上打开并载入 20 MB 的 csv. */
        const val LOAD_MS = 180_000L

        const val POLL_MS = 50L

        const val LONG_PRESS_EXTRA_MS = 200L

    }

}

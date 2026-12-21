package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.net.Uri
import android.os.SystemClock
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.OdsOverwrite
import org.apache.poi.ss.usermodel.WorkbookFactory
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * Roadmap P7.5 on a device: the editor asks before the first overwrite of each ods, listing what an ods save loses
 * (D240, Q135 (a)); cancelling writes nothing; once the user chose to overwrite anyway, the same file is not asked
 * again, also after reopening it; a copy saved as xlsx is not asked.
 * zh-CN: 在设备上验证路线图 P7.5: 编辑器在每个 ods 第一次覆盖前询问, 列出 ods 保存会丢失的内容 (D240, Q135 (a)); 取消不写文件;
 * 用户选择仍然覆盖后, 同一文件不再询问, 重新打开后也是如此; 另存为 xlsx 的副本不询问.
 */
@RunWith(AndroidJUnit4::class)
class ViewerOdsEditDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val title
        get() = context.getString(R.string.viewer_edit_ods_overwrite_title)

    @Before
    fun forget() {
        OdsOverwrite.clear(context)
    }

    @Test
    fun firstOverwriteAsksOnceAndCancelWritesNothing() {
        val file = fixture("first.ods")
        val original = file.readBytes()
        val modified = file.lastModified()
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = edit(scenario)
            assertDone(result { done -> model.edit.setCell(0, 9, 0, "7", false, done) })
            save()
            awaitDialog()
            // lo-features.ods drops the number format of B1 on opening. zh-CN: lo-features.ods 打开时丢弃 B1 的数字格式.
            compose.onNodeWithText(context.getString(R.string.viewer_edit_ods_loss_number_formats), substring = true).assertExists()
            compose.onNodeWithText(context.getString(R.string.viewer_edit_ods_overwrite_once)).assertExists()
            compose.onNodeWithText(context.getString(R.string.viewer_cancel)).performClick()
            compose.waitForIdle()
            assertNoDialog()
            assertTrue("still unsaved", model.edit.state!!.dirty)
            assertArrayEquals("cancel writes nothing", original, file.readBytes())
            assertEquals(modified, file.lastModified())

            // Not confirmed yet: asked again, then overwritten. zh-CN: 尚未确认: 再次询问, 然后覆盖.
            save()
            awaitDialog()
            compose.onNodeWithText(context.getString(R.string.viewer_edit_ods_overwrite_anyway)).performClick()
            await(scenario) { m -> true.takeIf { !m.edit.state!!.dirty } }
            assertNoDialog()
            assertFalse("overwritten", original.contentEquals(file.readBytes()))

            // The same file is not asked again. zh-CN: 同一文件不再询问.
            assertDone(result { done -> model.edit.setCell(0, 10, 0, "8", false, done) })
            save()
            await(scenario) { m -> true.takeIf { !m.edit.state!!.dirty } }
            assertNoDialog()
        }
        // Nor after reopening it. zh-CN: 重新打开后也不询问.
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = edit(scenario)
            assertDone(result { done -> model.edit.setCell(0, 11, 0, "9", false, done) })
            save()
            await(scenario) { m -> true.takeIf { !m.edit.state!!.dirty } }
            assertNoDialog()
        }
    }

    @Test
    fun copySavedAsXlsxIsNotAsked() {
        val file = fixture("second.ods")
        val original = file.readBytes()
        val copy = scratch("second.xlsx")
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val model = edit(scenario)
            assertDone(result { done -> model.edit.setCell(0, 9, 0, "7", false, done) })
            val saved = result { done -> model.saveEditAs(Uri.fromFile(copy), "xlsx", done) }
            assertTrue("saved: $saved", saved is EditController.Result.Saved)
            assertEquals("xlsx", model.edit.state!!.format)
            assertDone(result { done -> model.edit.setCell(0, 10, 0, "8", false, done) })
            save()
            await(scenario) { m -> true.takeIf { !m.edit.state!!.dirty } }
            assertNoDialog()
        }
        assertArrayEquals("the ods stays as it was", original, file.readBytes())
        WorkbookFactory.create(copy, null, true).use { workbook ->
            val sheet = workbook.getSheetAt(0)
            assertEquals(7.0, sheet.getRow(9).getCell(0).numericCellValue, 0.0)
            assertEquals(8.0, sheet.getRow(10).getCell(0).numericCellValue, 0.0)
        }
    }

    private fun edit(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
        val model = model(scenario)
        assertDone(result { done -> model.startEdit(done) })
        assertEquals("ods", model.edit.state!!.format)
        return model
    }

    private fun save() {
        compose.onNodeWithContentDescription(context.getString(R.string.viewer_edit_save)).performClick()
    }

    private fun awaitDialog() {
        compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithText(title).fetchSemanticsNodes().isNotEmpty() }
    }

    private fun assertNoDialog() {
        compose.waitForIdle()
        assertTrue("no overwrite dialog", compose.onAllNodesWithText(title).fetchSemanticsNodes().isEmpty())
    }

    private fun fixture(name: String): File = scratch(name).apply {
        InstrumentationRegistry.getInstrumentation().context.assets.open("office/lo-features.ods").use { input ->
            outputStream().use { input.copyTo(it) }
        }
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-ods-edit-$name").apply {
        setWritable(true)
        delete()
    }

    private fun assertDone(result: EditController.Result) {
        assertTrue("expected Done, got $result" + ((result as? EditController.Result.Failed)?.error?.let { ": $it" } ?: ""), result is EditController.Result.Done)
    }

    private fun model(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        var model: ViewerViewModel? = null
        scenario.onActivity { model = ViewModelProvider(it)[ViewerViewModel::class.java] }
        return model!!
    }

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            compose.waitForIdle()
            var value: T? = null
            scenario.onActivity { value = probe(ViewModelProvider(it)[ViewerViewModel::class.java]) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("timed out; phase=" + model(scenario).document.phase)
            SystemClock.sleep(POLL_MS)
        }
    }

    /** Runs an edit call on the main thread and waits for its result. zh-CN: 在主线程上执行编辑调用并等待其结果. */
    private fun result(call: (done: (EditController.Result) -> Unit) -> Unit): EditController.Result {
        val latch = CountDownLatch(1)
        var result: EditController.Result? = null
        InstrumentationRegistry.getInstrumentation().runOnMainSync {
            call { value ->
                result = value
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        return result!!
    }

    private companion object {

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

    }

}

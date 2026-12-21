package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.os.SystemClock
import android.view.KeyEvent
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.RecentFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.StorageAccess
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.SaveTarget
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * Roadmap P12.6 on a device: the menu icon opens the drawer with its items (the header names the file, its format and
 * sheet count); Back closes the drawer first; a file the viewer opens is recorded in the recent files, a result copy is
 * not; a recent file opens from the drawer, asking first about unsaved changes; "All recent files" removes and clears;
 * "Exit" closes the viewer; the real paths behind content URIs (Q265 (a)).
 * zh-CN: 在设备上验证路线图 P12.6: 面包图标打开抽屉及其各项 (头部显示文件名, 格式与工作表数); 返回键先关闭抽屉; 查看器打开的文件记入最近文件, 结果副本
 * 不记; 从抽屉打开最近文件, 有未保存的改动时先询问; "全部最近文件" 可移除与清空; "退出" 关闭查看器; content URI 背后的真实路径 (Q265 (a)).
 */
@RunWith(AndroidJUnit4::class)
class ViewerDrawerDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val instrumentation
        get() = InstrumentationRegistry.getInstrumentation()

    private val context: Context
        get() = instrumentation.targetContext

    private lateinit var saved: List<File>

    @Before
    fun keepRecents() {
        saved = RecentFiles.read(context)
        RecentFiles.clear(context)
    }

    @After
    fun restoreRecents() {
        RecentFiles.clear(context)
        saved.asReversed().forEach { RecentFiles.add(context, it) }
    }

    @Test
    fun theDrawerListsItsItemsAndBackClosesItFirst() {
        val file = scratch("drawer.xlsx").apply { writeBook(this, "Data", "Other") }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            await(scenario) { m -> m.edit.state }
            openDrawer()
            compose.onNodeWithTag(ViewerDrawer.TAG_HEADER).assertTextContains("drawer.xlsx")
            compose.onNodeWithTag(ViewerDrawer.TAG_HEADER).assertTextContains(context.resources.getQuantityString(R.plurals.wizard_input_sheets, 2, "XLSX", 2))
            for (tag in listOf(ViewerDrawer.TAG_SAVE_AS, ViewerExport.TAG_MENU, ViewerDrawer.TAG_OPEN, ViewerDrawer.TAG_RECENT_NONE, ViewerDrawer.TAG_HOME, ViewerDrawer.TAG_SETTINGS, ViewerDrawer.TAG_EXIT)) {
                compose.onNodeWithTag(tag, useUnmergedTree = true).assertExists()
            }
            // "Settings" and "Exit" share one row at the bottom (E4 of batch 14, step 20). zh-CN: "设置" 与 "退出" 在底部同一行 (批次 14 的 E4 第 20 步).
            val settings = compose.onNodeWithTag(ViewerDrawer.TAG_SETTINGS).getBoundsInRoot()
            val exit = compose.onNodeWithTag(ViewerDrawer.TAG_EXIT).getBoundsInRoot()
            assertEquals(settings.top, exit.top)
            assertTrue(settings.right <= exit.left || exit.right <= settings.left)
            // The top-right menu keeps the view and sheet items only (Q261 (a)). zh-CN: 右上角菜单只保留视图与工作表的项 (Q261 (a)).
            back()
            awaitGone(ViewerDrawer.TAG)
            assertEquals(Lifecycle.State.RESUMED, scenario.state)
            compose.onNodeWithTag(ViewerDrawer.TAG_OPEN_DRAWER).assertExists()
        }
        file.delete()
    }

    @Test
    fun aFileOpenedInTheViewerIsRecordedAndAResultCopyIsNot() {
        val file = scratch("recorded.xlsx").apply { writeBook(this, "Data") }
        val copy = scratch("copy.xlsx").apply { writeBook(this, "Data") }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            await(scenario) { m -> m.edit.state }
            awaitCondition { RecentFiles.read(context).any { it.absolutePath == file.absolutePath } }
        }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, copy, copy = true)).use { scenario ->
            // A result copy opens editable like any file (D460). zh-CN: 结果副本与其他文件一样打开即可编辑 (D460).
            val model = await(scenario) { m -> m.edit.state?.let { m } }
            assertFalse(model.readOnly)
            assertTrue(model.copy)
            SystemClock.sleep(SETTLE_MS)
            assertFalse(RecentFiles.read(context).any { it.absolutePath == copy.absolutePath })
            // The file shown is left out of the drawer's list. zh-CN: 抽屉的列表不含当前显示的文件.
            openDrawer()
            compose.onNodeWithTag("${ViewerDrawer.TAG_RECENT}.0").assertTextContains("recorded.xlsx")
        }
        file.delete()
        copy.delete()
    }

    @Test
    fun aRecentFileOpensFromTheDrawerAfterTheUnsavedQuestion() {
        val first = scratch("first.xlsx").apply { writeBook(this, "Data") }
        val second = scratch("second.xlsx").apply { writeBook(this, "Data") }
        RecentFiles.add(context, second)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, first)).use { scenario ->
            val model = await(scenario) { m -> m.edit.state?.let { m } }
            edit(model)
            openDrawer()
            compose.onNodeWithTag("${ViewerDrawer.TAG_RECENT}.0").performClick()
            // The deferred question: drop the changes. zh-CN: 延后打开的询问: 放弃改动.
            compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithText(context.getString(R.string.viewer_edit_deferred_message)).fetchSemanticsNodes().isNotEmpty() }
            compose.onNodeWithText(context.getString(R.string.viewer_edit_discard)).performClick()
            await(scenario) { m -> if (m.title == "second.xlsx" && m.edit.state != null) Unit else null }
            assertEquals(second.absolutePath, model.shownPath)
        }
        first.delete()
        second.delete()
    }

    @Test
    fun allRecentFilesRemovesAndClears() {
        val shown = scratch("shown.xlsx").apply { writeBook(this, "Data") }
        val files = (1..7).map { scratch("recent-$it.xlsx").apply { writeBook(this, "Data") } }
        files.forEach { RecentFiles.add(context, it) }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, shown)).use { scenario ->
            await(scenario) { m -> m.edit.state }
            openDrawer()
            // Five in the drawer, newest first (Q262 (a)). zh-CN: 抽屉里列 5 个, 最新的在前 (Q262 (a)).
            compose.onNodeWithTag("${ViewerDrawer.TAG_RECENT}.4", useUnmergedTree = true).assertExists()
            compose.onNodeWithTag("${ViewerDrawer.TAG_RECENT}.5", useUnmergedTree = true).assertDoesNotExist()
            compose.onNodeWithTag(ViewerDrawer.TAG_ALL_RECENT).performScrollTo().performClick()
            compose.waitUntil(TIMEOUT_MS) { compose.onAllNodesWithTag(ViewerDrawer.TAG_RECENT_DIALOG).fetchSemanticsNodes().isNotEmpty() }
            compose.onNodeWithTag("${ViewerDrawer.TAG_RECENT_LIST}.recent-1.xlsx.remove").performScrollTo().performClick()
            awaitCondition { RecentFiles.read(context).none { it.name == "recent-1.xlsx" } }
            compose.onNodeWithTag(ViewerDrawer.TAG_RECENT_CLEAR).performClick()
            awaitCondition { RecentFiles.read(context).isEmpty() }
            compose.onNodeWithTag(ViewerDrawer.TAG_RECENT_DIALOG_NONE).assertExists()
            compose.onNodeWithTag(ViewerDrawer.TAG_RECENT_CLOSE).performClick()
        }
        (files + shown).forEach { it.delete() }
    }

    @Test
    fun exitClosesTheViewer() {
        val file = scratch("exit.xlsx").apply { writeBook(this, "Data") }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            await(scenario) { m -> m.edit.state }
            openDrawer()
            // "Exit" is pinned below the scrolling items. zh-CN: "退出" 固定在可滚动的各项下方.
            compose.onNodeWithTag(ViewerDrawer.TAG_EXIT).performClick()
            val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
            while (scenario.state != Lifecycle.State.DESTROYED) {
                if (SystemClock.uptimeMillis() > deadline) fail("the viewer is still " + scenario.state)
                SystemClock.sleep(POLL_MS)
            }
        }
        file.delete()
    }

    @Test
    fun contentUrisResolveToTheirRealPaths() {
        @Suppress("DEPRECATION")
        val root = Environment.getExternalStorageDirectory().path
        assertEquals(File("/sdcard/a.xlsx"), RecentPaths.of(Uri.parse("file:///sdcard/a.xlsx")))
        assertEquals(
            File("/storage/emulated/0/Download/b c.xlsx"),
            RecentPaths.of(Uri.parse("content://com.android.externalstorage.documents/document/primary%3ADownload%2Fb%20c.xlsx")),
        )
        assertEquals(
            File("/storage/emulated/0/Download/d.csv"),
            RecentPaths.of(Uri.parse("content://com.android.providers.downloads.documents/document/raw%3A%2Fstorage%2Femulated%2F0%2FDownload%2Fd.csv")),
        )
        assertEquals(File("$root/Documents/e.xlsx"), RecentPaths.of(Uri.parse("content://org.autojs.autojs6.fileprovider/external_files/Documents/e.xlsx")))
        assertEquals(File("/data/x/f.xlsx"), RecentPaths.of(Uri.parse("content://org.autojs.autojs6.fileprovider/root_files/data/x/f.xlsx")))
        assertNull(RecentPaths.of(Uri.parse("content://com.android.providers.downloads.documents/document/msf%3A42")))
        assertNull(RecentPaths.of(Uri.parse("content://com.google.android.apps.docs.storage/document/acc%3D1%3Bdoc%3D2")))
        assertNull(RecentPaths.of(Uri.parse("content://org.example.fileprovider/external_files/g.xlsx")))
    }

    /**
     * A view grant of the system "Files" app is read-only: "Save" writes the real path when the plugin can write it
     * (E4 of batch 14, A5, D461), else the URI stays the target (and "Save" asks for a copy).
     * zh-CN: 系统 "文件" 应用给的查看授权只能读取: 插件能写入真实路径时 "保存" 写入该路径 (批次 14 的 E4 A5, D461), 否则目标仍是 URI (保存时要求另存).
     */
    @Test
    fun aReadOnlyGrantSavesToAWritableRealPath() {
        // No grant for this document: the plugin may read nothing of the external storage provider through it.
        // zh-CN: 该文档没有授权: 插件不能经它读写外部存储提供程序.
        val uri = Uri.parse("content://com.android.externalstorage.documents/document/primary%3ADownload%2Fsave-target.xlsx")
        val real = scratch("save-target.xlsx").apply { writeBook(this, "Data") }
        val local = ViewerFiles.saveTarget(context, uri, real)
        assertTrue(local is SaveTarget.Local)
        assertEquals(real, (local as SaveTarget.Local).file)
        assertTrue(ViewerFiles.saveTarget(context, uri, null) is SaveTarget.Remote)
        assertTrue(ViewerFiles.saveTarget(context, uri, scratch("missing.xlsx")) is SaveTarget.Remote)
        assertTrue(ViewerFiles.saveTarget(context, Uri.fromFile(real), real) is SaveTarget.Remote)
        real.delete()
    }

    /**
     * A URI without a path (Files by Google gives `content://com.google.android.apps.nbu.files.provider/2/<id>`) is
     * matched, with all files access, to the shared storage file of the same name whose bytes equal the viewer's copy
     * (E4 of batch 14, A5, D461); other bytes of the same size or another name match nothing.
     * zh-CN: 不含路径的 URI (Files by Google 给出 `content://com.google.android.apps.nbu.files.provider/2/<id>`) 在有所有文件访问时
     * 对应到同名且字节与查看器副本相同的共享存储文件 (批次 14 的 E4 A5, D461); 大小相同但字节不同或名称不同时不对应.
     */
    @Test
    fun aUriWithoutAPathIsMatchedToItsSharedStorageFile() {
        // Without the access the media store's Files collection hides the plugin's own xlsx files, and changing the app op
        // kills the process under test, so grant it before the run: adb shell appops set <package> MANAGE_EXTERNAL_STORAGE allow.
        // zh-CN: 没有该权限时媒体库的 Files 集合不显示插件自己的 xlsx 文件, 而修改该应用操作会结束被测进程, 所以在运行之前授予:
        // adb shell appops set <包名> MANAGE_EXTERNAL_STORAGE allow.
        assumeTrue("needs all files access, granted before the run", Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && StorageAccess.granted(context))
        @Suppress("DEPRECATION")
        val folder = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "tally-find-test")
        val name = "find-${SystemClock.uptimeMillis()}.xlsx"
        val real = File(folder.apply { mkdirs() }, name)
        try {
            writeBook(real, "Data")
            val uri = Uri.parse("content://io.github.supermonster003.example.none.provider/2/1")
            val copy = scratch("find-copy.xlsx").also { real.copyTo(it, overwrite = true) }
            // The media store indexes the new file when it is closed. zh-CN: 媒体库在新文件关闭时为其建立索引.
            awaitCondition { RecentPaths.find(context, uri, name, copy) == real }
            assertNull(RecentPaths.find(context, uri, name, copy, granted = false))
            val bytes = copy.readBytes().also { it[it.size - 1] = (it[it.size - 1] + 1).toByte() }
            val other = scratch("find-other.xlsx").apply { writeBytes(bytes) }
            assertNull(RecentPaths.find(context, uri, name, other))
            assertNull(RecentPaths.find(context, uri, "missing-$name", copy))
            copy.delete()
            other.delete()
        } finally {
            real.delete()
            folder.delete()
        }
    }

    // ---- Steps. zh-CN: 步骤. ----


    private fun openDrawer() {
        compose.onNodeWithTag(ViewerDrawer.TAG_OPEN_DRAWER).performClick()
        compose.waitUntil(TIMEOUT_MS) { runCatching { compose.onNodeWithTag(ViewerDrawer.TAG_HEADER).assertIsDisplayed() }.isSuccess }
        compose.waitForIdle()
    }

    private fun back() {
        instrumentation.sendKeyDownUpSync(KeyEvent.KEYCODE_BACK)
        compose.waitForIdle()
    }

    private fun edit(model: ViewerViewModel) {
        val latch = CountDownLatch(1)
        var result: EditController.Result? = null
        instrumentation.runOnMainSync {
            model.edit.setCell(0, 0, 0, "changed", false) {
                result = it
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        assertTrue("edited: $result", result is EditController.Result.Done)
    }

    /** A closed drawer keeps its content composed off screen. zh-CN: 抽屉关闭后其内容仍在屏幕外组合. */
    private fun awaitGone(tag: String) {
        compose.waitUntil(TIMEOUT_MS) {
            compose.onAllNodesWithTag(tag).fetchSemanticsNodes().isEmpty() || runCatching { compose.onNodeWithTag(tag).assertIsNotDisplayed() }.isSuccess
        }
    }

    private fun awaitCondition(condition: () -> Boolean) {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (!condition()) {
            if (SystemClock.uptimeMillis() > deadline) fail("condition not met")
            SystemClock.sleep(POLL_MS)
        }
    }

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            var value: T? = null
            scenario.onActivity { value = probe(ViewModelProvider(it)[ViewerViewModel::class.java]) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("the viewer did not reach the expected state")
            SystemClock.sleep(POLL_MS)
        }
    }

    private fun writeBook(file: File, vararg sheets: String) {
        XSSFWorkbook().use { workbook ->
            sheets.forEach { name -> workbook.createSheet(name).createRow(0).createCell(0).setCellValue(name) }
            FileOutputStream(file).use { workbook.write(it) }
        }
    }

    private fun scratch(name: String) = File(context.getExternalFilesDir(null), "drawer-test").apply { mkdirs() }.let { File(it, name) }.apply { delete() }

    private companion object {

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

        const val SETTLE_MS = 500L

    }

}

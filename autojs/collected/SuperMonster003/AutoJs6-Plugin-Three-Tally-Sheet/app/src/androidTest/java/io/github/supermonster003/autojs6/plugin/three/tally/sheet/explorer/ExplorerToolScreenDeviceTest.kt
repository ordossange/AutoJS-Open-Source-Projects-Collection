package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import android.app.Activity
import android.app.Instrumentation
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.SystemClock
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.isEnabled
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.StorageAccess
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.TAG_COPY_LABEL
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ThreeTallySheetViewerActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerDocument
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerEntry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerViewModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import org.autojs.plugin.explorer.api.ExplorerActionHostSessionKeys
import org.autojs.plugin.explorer.api.ExplorerActionIntentExtras
import org.junit.After
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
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
 * The tool screen of roadmap P3.5 opening its results (appendix D Q70 (b), D177 - D179), through a host session over a
 * local folder handed over in process. Without all files access a result opens as a copy, editable like any file (D460):
 * the screen says so, the viewer marks the copy, Save is refused and Save as writes a new file, and neither touches the result. With
 * access the result opens in place as before. The copies go when the screen closes, the copies of a killed process with
 * the screen folders older than a day.
 * zh-CN: 路线图 P3.5 的工具界面打开结果 (附录 D Q70 (b), D177 - D179), 宿主会话基于本地文件夹并在进程内交给界面. 没有所有文件访问权限时
 * 结果以副本打开, 与其他文件一样可以编辑 (D460): 界面给出说明, 查看器标明副本, 保存被拒绝, 另存为写入新文件, 两者都不改动结果. 有权限时结果照旧直接打开. 副本在界面
 * 关闭时删除, 被杀进程留下的副本与超过一天的界面目录一起删除.
 */
@RunWith(AndroidJUnit4::class)
class ExplorerToolScreenDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val instrumentation: Instrumentation
        get() = InstrumentationRegistry.getInstrumentation()

    private val testContext: Context
        get() = instrumentation.context

    private val context: Context
        get() = instrumentation.targetContext

    private val root: File by lazy { File(context.cacheDir, "explorer-screen-test") }

    private val screens: File by lazy { File(context.cacheDir, ExplorerToolViewModel.CACHE_DIR) }

    private lateinit var folder: File

    private lateinit var session: FolderHostSession

    private val storageAccess = ExplorerToolViewModel.storageAccess

    @Before
    fun setUp() {
        root.deleteRecursively()
        folder = File(root, "folder").apply { mkdirs() }
        session = FolderHostSession(folder, File(root, "staging").apply { mkdirs() })
    }

    @After
    fun tearDown() {
        ExplorerToolViewModel.storageAccess = storageAccess
        root.deleteRecursively()
    }

    @Test
    fun withoutAllFilesAccessAResultOpensAsACopy() {
        // The read-only AVD of the gate has no all files access; elsewhere the answer is set the same way.
        // zh-CN: 门禁用的只读 AVD 没有所有文件访问权限; 其他设备上以同样方式设定该结果.
        if (StorageAccess.granted(context)) ExplorerToolViewModel.storageAccess = { false }
        val monitor = instrumentation.addMonitor(ThreeTallySheetViewerActivity::class.java.name, null, false)
        var viewer: Activity? = null
        try {
            val result = File(folder, "sales-converted.xlsx")
            val copy: File
            val original: ByteArray
            ActivityScenario.launch<ExplorerToolActivity>(request(asset("sales.csv"))).use {
                runTool()
                assertTrue(session.pendingReads > 0)
                compose.onNodeWithTag(TAG_COPY_HINT).assertExists()
                original = result.readBytes()
                copy = copies().single()
                assertEquals(result.name, copy.name)
                assertArrayEquals(original, copy.readBytes())

                reveal(TAG_OPEN).performClick()
                viewer = instrumentation.waitForMonitorWithTimeout(monitor, TIMEOUT_MS) ?: throw AssertionError("the viewer did not open")
                val model = ready(viewer!!)
                assertTrue(model.copy)
                compose.waitUntil(TIMEOUT_MS) { exists(TAG_COPY_LABEL) }
                // It opens editable like any file (D460). zh-CN: 与其他文件一样打开即可编辑 (D460).
                compose.waitUntil(TIMEOUT_MS) { model.edit.state != null }
                assertFalse(model.readOnly)

                // Save is refused; Save as writes a new file and drops the mark. zh-CN: 保存被拒绝; 另存为写入新文件并去掉标记.
                assertDone(callback { done -> model.startEdit(done) })
                assertFalse(model.edit.state!!.writable)
                assertDone(callback { done -> model.edit.setCell(0, 1, 1, "copy edit", false, done) })
                assertEquals(EditController.Result.ReadOnly, callback { done -> model.edit.save(done) })
                val saved = File(root, "saved.xlsx")
                assertTrue(callback { done -> model.saveEditAs(Uri.fromFile(saved), "xlsx", done) } is EditController.Result.Saved)
                assertTrue(saved.length() > 0)
                compose.waitUntil(TIMEOUT_MS) { !exists(TAG_COPY_LABEL) }
                assertFalse(model.copy)
                assertArrayEquals("the result is unchanged", original, result.readBytes())
                assertArrayEquals("the copy is unchanged", original, copy.readBytes())

                // The viewer reads a copy of its own (D178), so the screen may go first. zh-CN: 查看器读取自己的副本 (D178), 界面可以先关闭.
                viewer!!.finish()
            }
            // Closing the screen deletes its folder with the copies. zh-CN: 关闭界面时删除其目录及其中的副本.
            awaitGone(copy)
            assertTrue(result.isFile)
        } finally {
            viewer?.takeUnless { it.isFinishing }?.finish()
            instrumentation.removeMonitor(monitor)
        }
    }

    @Test
    fun withAllFilesAccessAResultOpensInPlace() {
        ExplorerToolViewModel.storageAccess = { true }
        val monitor = instrumentation.addMonitor(ThreeTallySheetViewerActivity::class.java.name, null, false)
        var viewer: Activity? = null
        try {
            ActivityScenario.launch<ExplorerToolActivity>(request(asset("sales.csv"))).use {
                runTool()
                assertEquals(0, session.pendingReads)
                assertFalse(exists(TAG_COPY_HINT))
                assertEquals(emptyList<File>(), copies())
                reveal(TAG_OPEN).performClick()
                viewer = instrumentation.waitForMonitorWithTimeout(monitor, TIMEOUT_MS) ?: throw AssertionError("the viewer did not open")
                val model = ready(viewer!!)
                assertFalse(model.copy)
                assertFalse(exists(TAG_COPY_LABEL))
                viewer!!.finish()
            }
        } finally {
            viewer?.takeUnless { it.isFinishing }?.finish()
            instrumentation.removeMonitor(monitor)
        }
    }

    @Test
    fun toOdsAndToImageRunFromTheScreen() {
        ExplorerToolViewModel.storageAccess = { true }
        val monitor = instrumentation.addMonitor(ThreeTallySheetViewerActivity::class.java.name, null, false)
        var viewer: Activity? = null
        try {
            ActivityScenario.launch<ExplorerToolActivity>(request(asset("sales.csv"), ExplorerTool.TO_ODS)).use {
                runTool()
                assertTrue(File(folder, "sales-converted.ods").length() > 0)
                // An ods result opens in the viewer (roadmap P12.3). zh-CN: ods 结果在查看器中打开 (路线图 P12.3).
                reveal(TAG_OPEN).performClick()
                viewer = instrumentation.waitForMonitorWithTimeout(monitor, TIMEOUT_MS) ?: throw AssertionError("the viewer did not open")
                ready(viewer!!)
                viewer!!.finish()
            }
            ActivityScenario.launch<ExplorerToolActivity>(request(asset("multi-sheet.xlsx"), ExplorerTool.TO_IMAGE)).use {
                runTool()
                assertTrue(File(folder, "multi-sheet-image.png").length() > 0)
            }
        } finally {
            viewer?.takeUnless { it.isFinishing }?.finish()
            instrumentation.removeMonitor(monitor)
        }
    }

    @Test
    fun theViewerKeepsACopyOfItsOwn() {
        val source = File(root, "results-1/0/book.xlsx").apply { parentFile?.mkdirs() }
        testContext.assets.open("minimal.xlsx").use { input -> source.outputStream().use(input::copyTo) }
        val entry = ViewerFiles.writable(context, ViewerEntry(source, "book.xlsx", owns = false, copy = true))
        try {
            assertTrue(entry.owns)
            assertTrue(entry.copy)
            assertNotEquals(source, entry.file)
            assertArrayEquals(source.readBytes(), entry.file.readBytes())
            source.parentFile!!.deleteRecursively()
            assertTrue(entry.file.isFile)
        } finally {
            ViewerFiles.release(entry)
        }
    }

    @Test
    fun theFoldersOfKilledScreensGoAfterADay() {
        val stale = File(screens, "stale-screen-test")
        val recent = File(screens, "recent-screen-test")
        for (dir in listOf(stale, recent)) File(dir, "${ExplorerToolViewModel.RESULTS_DIR}-1/0/old.xlsx").apply { parentFile?.mkdirs() }.writeText("x")
        assertTrue(stale.setLastModified(System.currentTimeMillis() - 2 * DAY_MS))
        try {
            ActivityScenario.launch<ExplorerToolActivity>(request(asset("sales.csv"))).use {
                awaitStart()
                awaitGone(stale)
                assertTrue(recent.isDirectory)
            }
        } finally {
            stale.deleteRecursively()
            recent.deleteRecursively()
        }
    }

    private fun runTool() {
        awaitStart()
        reveal(TAG_START).performClick()
        compose.waitUntil(RUN_TIMEOUT_MS) { exists(TAG_DONE) || exists(TAG_FAILED) }
        assertFalse("the tool failed", exists(TAG_FAILED))
    }

    private fun awaitStart() = compose.waitUntil(TIMEOUT_MS) { compose.onAllNodes(hasTestTag(TAG_START) and isEnabled()).fetchSemanticsNodes().isNotEmpty() }

    private fun request(source: File, tool: ExplorerTool = ExplorerTool.TO_XLSX): Intent {
        val host = Bundle().apply { putBinder(ExplorerActionHostSessionKeys.BINDER, session.binder()) }
        return Intent(context, ExplorerToolActivity::class.java)
            .setData(Uri.fromFile(source))
            .putExtra(ExplorerActionIntentExtras.ACTION_ID, tool.id)
            .putExtra(ExplorerActionIntentExtras.DISPLAY_NAME, source.name)
            .putExtra(ExplorerActionIntentExtras.PARENT_DISPLAY_PATH, folder.absolutePath)
            .putExtra(ExplorerActionIntentExtras.HOST_SESSION, host)
    }

    /** The result copies of every open screen. zh-CN: 所有打开的界面的结果副本. */
    private fun copies(): List<File> = screens.listFiles().orEmpty()
        .flatMap { screen -> screen.listFiles().orEmpty().filter { it.name.startsWith(ExplorerToolViewModel.RESULTS_DIR + "-") } }
        .flatMap { dir -> dir.walkTopDown().filter { it.isFile }.toList() }

    private fun ready(activity: Activity): ViewerViewModel {
        var model: ViewerViewModel? = null
        instrumentation.runOnMainSync { model = ViewModelProvider(activity as ThreeTallySheetViewerActivity)[ViewerViewModel::class.java] }
        val viewer = model!!
        compose.waitUntil(TIMEOUT_MS) { viewer.document.phase == ViewerDocument.Phase.Ready }
        return viewer
    }

    private fun exists(tag: String): Boolean = compose.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty()

    private fun reveal(tag: String): SemanticsNodeInteraction = compose.onNodeWithTag(tag).performScrollTo()

    private fun awaitGone(file: File) {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (file.exists()) {
            if (SystemClock.uptimeMillis() > deadline) fail("${file.path} is still there")
            SystemClock.sleep(POLL_MS)
        }
    }

    private fun asset(name: String): File = File(root, "in/$name").also { file ->
        file.parentFile?.mkdirs()
        testContext.assets.open(name).use { input -> file.outputStream().use(input::copyTo) }
    }

    private fun assertDone(result: EditController.Result) {
        assertTrue("expected Done, got $result", result is EditController.Result.Done)
    }

    /** Runs [call] on the main thread and waits for its callback. zh-CN: 在主线程上运行 [call] 并等待其回调. */
    private fun <T> callback(call: (done: (T) -> Unit) -> Unit): T {
        val latch = CountDownLatch(1)
        var result: Any? = null
        instrumentation.runOnMainSync {
            call { value ->
                result = value
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        @Suppress("UNCHECKED_CAST")
        return result as T
    }

    private companion object {

        const val TIMEOUT_MS = 30_000L

        /** A conversion on a slow emulator. zh-CN: 在慢速模拟器上执行一次转换. */
        const val RUN_TIMEOUT_MS = 120_000L

        const val POLL_MS = 50L

        const val DAY_MS = 24L * 60 * 60 * 1000

    }

}

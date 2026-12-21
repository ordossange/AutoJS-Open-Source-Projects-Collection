package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.net.Uri
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.os.ParcelFileDescriptor
import android.os.SystemClock
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.MarshallingBinder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.service.ThreeTallySheetService
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.Selectable
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.ViewerSession
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.ViewerSessions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetContent
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.crypt.EncryptionMode
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.IXlsxViewerCallback
import org.autojs.plugin.xlsx.api.IXlsxViewerSession
import org.autojs.plugin.xlsx.api.XlsxActions
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.json.JSONArray
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

/**
 * Roadmap P3.4 on a device: `openViewer` sessions of rows and of files answer `getState`, `update`, `select` and
 * `close` as host contract "Viewer Sessions" says; file failures answer `openViewer`; an unclaimed session times out,
 * a later session replaces the earlier one, and a token is claimed once; the viewer Activity shows the claimed session
 * (appendix B.8: title, column specs, `selectable: 'row'`), reports taps as `select` events, follows `select` and
 * `update`, finishes on `close(finish)` and reports `closed` when the user leaves; a memory table saves as xlsx or csv.
 * The service runs in the test process, so the plugin and the session go through a [MarshallingBinder].
 * zh-CN: 在设备上验证路线图 P3.4: 行会话与文件会话按宿主契约 "Viewer Sessions" 应答 `getState`, `update`, `select` 与 `close`;
 * 文件失败作为 `openViewer` 的应答; 未认领的会话超时, 后来的会话取代先前的会话, 令牌只能认领一次; 查看器 Activity 显示认领的会话
 * (附录 B.8: 标题, 列定义, `selectable: 'row'`), 把点按作为 `select` 事件上报, 响应 `select` 与 `update`, 在 `close(finish)` 时
 * 结束, 用户离开时上报 `closed`; 内存表可另存为 xlsx 或 csv. 服务与测试同进程, 因此插件与会话都经 [MarshallingBinder] 调用.
 */
@RunWith(AndroidJUnit4::class)
class ViewerSessionDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    @After
    fun restoreClaimTimeout() {
        ViewerSessions.claimTimeoutMs = XlsxContract.VIEWER_CLAIM_TIMEOUT_MS
    }

    @Test
    fun rowSessionAnswersStateAndUpdates() = withPlugin { plugin ->
        val events = Events()
        val session = openRows(plugin, events, ORDERS, 2)
        val state = session.state.ok()
        val token = state.getString(XlsxContract.KEY_TOKEN)
        assertEquals(32, token?.length)
        assertFalse(state.getBoolean(XlsxContract.KEY_VISIBLE))
        assertEquals(ViewerSession.MEMORY_SHEET, state.getString(XlsxContract.KEY_SHEET))
        assertEquals(2, state.getInt(XlsxContract.KEY_ROWS))
        assertEquals(2, state.getInt(XlsxContract.KEY_COLS))

        // Chunk 1 appends, chunk 0 replaces. zh-CN: 第 1 块追加, 第 0 块替换.
        assertEquals(1, updateRows(session, """[{"name":"Cherry","total":7}]""", 1, index = 1).ok().getInt(XlsxContract.KEY_ROW_COUNT))
        assertEquals(3, session.state.ok().getInt(XlsxContract.KEY_ROWS))
        updateRows(session, """[{"name":"Only","total":1}]""", 1, index = 0).ok()
        assertEquals(1, session.state.ok().getInt(XlsxContract.KEY_ROWS))

        // A row session takes no file, and an update needs something. zh-CN: 行会话不接受文件, update 必须带内容.
        val csv = scratch("swap.csv").apply { writeText("a,b\n1,2\n") }
        assertCode(XlsxErrorCodes.INVALID_ARGUMENT, readOnly(csv).use { session.update(request(), it) })
        assertCode(XlsxErrorCodes.INVALID_ARGUMENT, session.update(request(), null))

        session.close(request(XlsxContract.KEY_FINISH to true))
        assertEquals(token to XlsxContract.REASON_FINISHED, events.closed())
        assertCode(XlsxErrorCodes.SESSION_CLOSED, session.state)
        assertCode(XlsxErrorCodes.SESSION_CLOSED, updateRows(session, ORDERS, 2))
        assertThrowsCode(XlsxErrorCodes.SESSION_CLOSED) { session.select(request(XlsxContract.KEY_ROW to 1)) }
        // close is idempotent. zh-CN: close 可重复调用.
        session.close(request(XlsxContract.KEY_FINISH to true))
        events.assertQuiet()
    }

    @Test
    fun closeWithoutFinishDetachesSilently() = withPlugin { plugin ->
        val events = Events()
        val session = openRows(plugin, events, ORDERS, 2)
        session.close(request())
        assertCode(XlsxErrorCodes.SESSION_CLOSED, session.state)
        events.assertQuiet()
    }

    @Test
    fun openViewerChecksItsOptions() = withPlugin { plugin ->
        val events = Events()
        val csv = scratch("options.csv").apply { writeText("a,b\n1,2\n") }
        // Rows take no descriptor, a file needs one. zh-CN: 行不带描述符, 文件必须带.
        assertThrowsCode(XlsxErrorCodes.INVALID_ARGUMENT) {
            readOnly(csv).use { plugin.openViewer(it, request(XlsxContract.KEY_SOURCE_KIND to XlsxContract.SOURCE_ROWS), events) }
        }
        assertThrowsCode(XlsxErrorCodes.INVALID_ARGUMENT) {
            plugin.openViewer(null, request(XlsxContract.KEY_SOURCE_KIND to XlsxContract.SOURCE_FILE), events)
        }
        assertThrowsCode(XlsxErrorCodes.INVALID_ARGUMENT) { plugin.openViewer(null, request(XlsxContract.KEY_SELECTABLE to "rows"), events) }
        assertThrowsCode(XlsxErrorCodes.RANGE_INVALID) {
            plugin.openViewer(null, request(XlsxContract.KEY_COLUMN_SPECS to """[{"key":"name","width":-1}]"""), events)
        }
        // Q35 (a): the strings 'row' and 'cell' are read as well. zh-CN: Q35 (a): 也接受字符串 'row' 与 'cell'.
        val cell = IXlsxViewerSession.Stub.asInterface(MarshallingBinder(plugin.openViewer(null, request(XlsxContract.KEY_SELECTABLE to "cell"), events).asBinder()))
        cell.close(request())
        events.assertQuiet()
    }

    @Test
    fun selectChecksItsRangeAndWaitsForTheViewer() = withPlugin { plugin ->
        val events = Events()
        val session = openRows(plugin, events, ORDERS, 2)
        assertThrowsCode(XlsxErrorCodes.INVALID_ARGUMENT) { session.select(request()) }
        assertThrowsCode(XlsxErrorCodes.RANGE_INVALID) { session.select(request(XlsxContract.KEY_ROW to 0)) }
        assertThrowsCode(XlsxErrorCodes.RANGE_INVALID) { session.select(request(XlsxContract.KEY_ROW to 1, XlsxContract.KEY_COL to 0)) }
        // A select before the viewer claims the session waits for it. zh-CN: 查看器认领会话之前的 select 等待查看器.
        session.select(request(XlsxContract.KEY_ROW to 2, XlsxContract.KEY_COL to 2))
        val token = session.state.ok().getString(XlsxContract.KEY_TOKEN)!!
        launchViewer(token).use { scenario ->
            assertEquals(CellRef(2, 2), await(scenario) { it.grid.selection?.takeIf { s -> s.row == 2 } })
            val state = session.state.ok()
            assertEquals(2, state.getInt(XlsxContract.KEY_ROW))
            assertEquals(2, state.getInt(XlsxContract.KEY_COL))
        }
        assertEquals(token to XlsxContract.REASON_CLOSED, events.closed())
    }

    @Test
    fun unclaimedSessionTimesOut() = withPlugin { plugin ->
        ViewerSessions.claimTimeoutMs = SHORT_CLAIM_MS
        val events = Events()
        val session = openRows(plugin, events, null, 0)
        val token = session.state.ok().getString(XlsxContract.KEY_TOKEN)!!
        assertEquals(token to XlsxContract.REASON_TIMEOUT, events.closed())
        assertCode(XlsxErrorCodes.SESSION_CLOSED, session.state)
        // A late viewer gets nothing and finishes, as does a wrong token. zh-CN: 迟到的查看器得不到会话并结束, 错误的令牌同样如此.
        launchViewer(token).use { scenario -> awaitDestroyed(scenario) }
        launchViewer("0".repeat(32)).use { scenario -> awaitDestroyed(scenario) }
        events.assertQuiet()
    }

    @Test
    fun viewerShowsRowsAndReportsSelection() = withPlugin { plugin ->
        val events = Events()
        val session = openRows(plugin, events, ORDERS, 2)
        val token = session.state.ok().getString(XlsxContract.KEY_TOKEN)!!
        launchViewer(token).use { scenario ->
            await(scenario) { it.document.frame?.takeIf { f -> f.rows == 2 && it.document.phase == ViewerDocument.Phase.Ready } }
            val model = model(scenario)
            assertEquals("Orders", model.title)
            assertEquals(Selectable.ROW, model.selectable)
            assertTrue(model.document.memory)
            assertEquals(listOf("Name", "total"), titles(model.document))
            assertEquals("Banana", rows(model.document, 2..2)[0].cell(1)?.text)
            val state = session.state.ok()
            assertTrue(state.getBoolean(XlsxContract.KEY_VISIBLE))
            assertEquals(2, state.getInt(XlsxContract.KEY_ROWS))
            assertEquals(2, state.getInt(XlsxContract.KEY_COLS))

            // A tap on the second row (roadmap D98). zh-CN: 点按第二行 (路线图 D98).
            InstrumentationRegistry.getInstrumentation().runOnMainSync { model.reportSelection(2, 1) }
            val (eventToken, event) = events.select()
            assertEquals(token, eventToken)
            assertEquals(ViewerSession.MEMORY_SHEET, event.getString(XlsxContract.KEY_SHEET))
            assertEquals(2, event.getInt(XlsxContract.KEY_ROW))
            assertEquals(1, event.getInt(XlsxContract.KEY_COL))
            val values = JSONArray(event.getString(XlsxContract.KEY_VALUES))
            assertEquals(2, values.length())
            assertEquals("Banana", values.getString(0))
            assertEquals(3.0, values.getDouble(1), 0.0)

            session.select(request(XlsxContract.KEY_ROW to 1))
            await(scenario) { it.grid.selection?.takeIf { s -> s.row == 1 } }
            assertEquals(1, session.state.ok().getInt(XlsxContract.KEY_ROW))

            // `state()` and `select` right after `update(rows)` see the new rows (device finding, P3.4).
            // zh-CN: 紧跟 `update(rows)` 的 `state()` 与 `select` 看到新的行 (真机联调发现, P3.4).
            updateRows(session, """[{"name":"A","total":1},{"name":"B","total":2},{"name":"C","total":3}]""", 3).ok()
            assertEquals(3, session.state.ok().getInt(XlsxContract.KEY_ROWS))
            session.select(request(XlsxContract.KEY_ROW to 3))
            assertEquals(3, session.state.ok().getInt(XlsxContract.KEY_ROW))
            await(scenario) { it.grid.selection?.takeIf { s -> s.row == 3 } }
            assertEquals(3, model.document.frame?.rows)
            assertEquals("C", rows(model.document, 3..3)[0].cell(1)?.text)
            assertEquals(3, session.state.ok().getInt(XlsxContract.KEY_ROW))

            session.close(request(XlsxContract.KEY_FINISH to true))
            assertEquals(token to XlsxContract.REASON_FINISHED, events.closed())
            awaitDestroyed(scenario)
        }
        events.assertQuiet()
    }

    @Test
    fun fileSessionOpensTheRequestedSheetAndColumns() = withPlugin { plugin ->
        val events = Events()
        val plain = scratch("book.xlsx").apply { writeBook(this) }
        val book = scratch("locked.xlsx").apply { encrypt(plain, this) }
        // File failures answer openViewer. zh-CN: 文件的失败作为 openViewer 的应答.
        assertThrowsCode(XlsxErrorCodes.PASSWORD_REQUIRED) { openFile(plugin, book, events) }
        assertThrowsCode(XlsxErrorCodes.SHEET_NOT_FOUND) { openFile(plugin, plain, events, XlsxContract.KEY_SHEET to "Missing") }
        assertThrowsCode(XlsxErrorCodes.INVALID_ARGUMENT) { openFile(plugin, plain, events, XlsxContract.KEY_COLUMN_SPECS to """[{"key":"name"}]""") }

        val session = openFile(
            plugin, book, events,
            XlsxContract.KEY_PASSWORD to PASSWORD,
            XlsxContract.KEY_SHEET to "Second",
            XlsxContract.KEY_COLUMNS to intArrayOf(2, 1),
            XlsxContract.KEY_TITLE to "Book",
            XlsxContract.KEY_SELECTABLE to "cell",
        )
        val state = session.state.ok()
        assertEquals("Second", state.getString(XlsxContract.KEY_SHEET))
        // A file session takes no rows. zh-CN: 文件会话不接受行.
        assertCode(XlsxErrorCodes.INVALID_ARGUMENT, updateRows(session, ORDERS, 2))
        val token = state.getString(XlsxContract.KEY_TOKEN)!!
        launchViewer(token).use { scenario ->
            val frame = await(scenario) { it.document.frame?.takeIf { f -> f.sheet.name == "Second" && it.document.phase == ViewerDocument.Phase.Ready } }
            val model = model(scenario)
            assertEquals("Book", model.title)
            assertFalse(model.document.memory)
            assertEquals(2, frame.columns)
            val first = rows(model.document, 1..1)[0]
            assertEquals("second B1", first.cell(1)?.text)
            assertEquals("second A1", first.cell(2)?.text)

            // Columns are sheet columns (roadmap D98): column A is shown second. zh-CN: 列号是工作表列号 (路线图 D98): A 列显示在第二列.
            session.select(request(XlsxContract.KEY_ROW to 1, XlsxContract.KEY_COL to 1))
            assertEquals(CellRef(1, 2), await(scenario) { it.grid.selection })
            assertEquals(1, session.state.ok().getInt(XlsxContract.KEY_COL))
            InstrumentationRegistry.getInstrumentation().runOnMainSync { model.reportSelection(1, 1) }
            val (_, event) = events.select()
            assertEquals(2, event.getInt(XlsxContract.KEY_COL))
            assertEquals("Second", event.getString(XlsxContract.KEY_SHEET))
            assertEquals(listOf("second B1", "second A1"), JSONArray(event.getString(XlsxContract.KEY_VALUES)).let { v -> listOf(v.getString(0), v.getString(1)) })

            // Another file; the session columns still pick B, then A. zh-CN: 换一个文件; 会话的 columns 仍选取 B 列, 然后 A 列.
            val csv = scratch("next.csv").apply { writeText("x,y\n1,2\n3,4\n") }
            readOnly(csv).use { session.update(request(XlsxContract.KEY_DISPLAY_NAME to "next.csv"), it) }.ok()
            await(scenario) { it.document.frame?.takeIf { f -> f.rows == 3 && it.document.phase == ViewerDocument.Phase.Ready } }
            assertEquals(listOf("y", "x"), rows(model.document, 1..1)[0].let { row -> listOf(row.cell(1)?.text, row.cell(2)?.text) })
        }
        assertEquals(token to XlsxContract.REASON_CLOSED, events.closed())
    }

    @Test
    fun laterSessionReplacesTheEarlierOne() = withPlugin { plugin ->
        val first = Events()
        val a = openRows(plugin, first, ORDERS, 2)
        val tokenA = a.state.ok().getString(XlsxContract.KEY_TOKEN)!!
        launchViewer(tokenA).use { scenario ->
            await(scenario) { it.document.frame?.takeIf { f -> f.rows == 2 } }

            val second = Events()
            val b = openRows(plugin, second, """[{"name":"Second","total":1}]""", 1, XlsxContract.KEY_TITLE to "Second")
            assertEquals(tokenA to XlsxContract.REASON_REPLACED, first.closed())
            assertCode(XlsxErrorCodes.SESSION_CLOSED, a.state)
            val tokenB = b.state.ok().getString(XlsxContract.KEY_TOKEN)!!
            // On top, the viewer gets the next session through onNewIntent (FLAG_ACTIVITY_SINGLE_TOP), as handle() claims it.
            // zh-CN: 查看器位于顶部时经 onNewIntent (FLAG_ACTIVITY_SINGLE_TOP) 得到下一个会话, 与 handle() 的认领方式相同.
            scenario.onActivity { activity ->
                val model = model(activity)
                val claimed = ViewerSessions.claim(tokenB, model)
                assertNotNull(claimed)
                assertTrue(model.adopt(claimed!!))
                // A token is claimed once. zh-CN: 令牌只能认领一次.
                assertNull(ViewerSessions.claim(tokenB, model))
            }
            await(scenario) { it.document.frame?.takeIf { f -> f.rows == 1 && it.title == "Second" } }
            assertTrue(b.state.ok().getBoolean(XlsxContract.KEY_VISIBLE))

            // A session claimed by another viewer finishes this one. zh-CN: 被另一个查看器认领的会话会结束这个查看器.
            val third = Events()
            val c = openRows(plugin, third, ORDERS, 2)
            assertEquals(tokenB to XlsxContract.REASON_REPLACED, second.closed())
            val tokenC = c.state.ok().getString(XlsxContract.KEY_TOKEN)!!
            launchViewer(tokenC).use { other ->
                await(other) { it.document.frame?.takeIf { f -> f.rows == 2 } }
                awaitDestroyed(scenario)
                c.close(request(XlsxContract.KEY_FINISH to true))
                assertEquals(tokenC to XlsxContract.REASON_FINISHED, third.closed())
                awaitDestroyed(other)
            }
            second.assertQuiet()
        }
        first.assertQuiet()
    }

    /**
     * Roadmap Q36 (b), D114: `openViewer` with `replaceToken` hands the new session to the viewer on screen at once; the
     * old session ends with `replaced` before the call returns, the Activity stays; refused takeovers (unknown token,
     * hidden viewer, unclaimed or closed session) answer `SESSION_CLOSED` and change nothing.
     * zh-CN: 路线图 Q36 (b), D114: 带 `replaceToken` 的 `openViewer` 立即把新会话交给屏幕上的查看器; 旧会话在调用返回之前以 `replaced`
     * 结束, Activity 保留; 被拒绝的接管 (未知令牌, 查看器不可见, 会话未认领或已关闭) 报 `SESSION_CLOSED`, 不改动任何会话.
     */
    @Test
    fun replaceTokenTakesOverTheViewerOnScreen() = withPlugin { plugin ->
        val first = Events()
        val a = openRows(plugin, first, ORDERS, 2)
        val tokenA = a.state.ok().getString(XlsxContract.KEY_TOKEN)!!
        launchViewer(tokenA).use { scenario ->
            await(scenario) { it.document.frame?.takeIf { f -> f.rows == 2 && it.document.phase == ViewerDocument.Phase.Ready } }
            var activity: ThreeTallySheetViewerActivity? = null
            scenario.onActivity { activity = it }

            // An unknown token changes nothing. zh-CN: 未知令牌不改动任何会话.
            val refused = Events()
            assertThrowsCode(XlsxErrorCodes.SESSION_CLOSED) { openRows(plugin, refused, null, 0, XlsxContract.KEY_REPLACE_TOKEN to "0".repeat(32)) }
            assertTrue(a.state.ok().getBoolean(XlsxContract.KEY_VISIBLE))

            // A file session takes over with its own options. zh-CN: 文件会话以自己的选项接管.
            val second = Events()
            val book = scratch("replace.xlsx").apply { writeBook(this) }
            val b = openFile(
                plugin, book, second,
                XlsxContract.KEY_REPLACE_TOKEN to tokenA,
                XlsxContract.KEY_SHEET to "Second",
                XlsxContract.KEY_TITLE to "Book",
                XlsxContract.KEY_SELECTABLE to "cell",
            )
            assertEquals(tokenA to XlsxContract.REASON_REPLACED, first.closedAlready())
            val stateB = b.state.ok()
            assertTrue(stateB.getBoolean(XlsxContract.KEY_VISIBLE))
            val tokenB = stateB.getString(XlsxContract.KEY_TOKEN)!!
            assertCode(XlsxErrorCodes.SESSION_CLOSED, a.state)
            await(scenario) { it.document.frame?.takeIf { f -> f.sheet.name == "Second" && it.title == "Book" && it.document.phase == ViewerDocument.Phase.Ready } }
            assertEquals(Selectable.CELL, model(scenario).selectable)
            assertEquals("second A1", rows(model(scenario).document, 1..1)[0].cell(1)?.text)
            assertEquals("Second", b.state.ok().getString(XlsxContract.KEY_SHEET))
            // A token handed over by a takeover is not claimed again. zh-CN: 接管交出的令牌不能再被认领.
            scenario.onActivity { assertNull(ViewerSessions.claim(tokenB, model(it))) }

            // A row session takes over empty and shows chunk 0 when it comes. zh-CN: 行会话接管时为空, 第 0 块到达后显示.
            val third = Events()
            val c = openRows(plugin, third, null, 0, XlsxContract.KEY_REPLACE_TOKEN to tokenB, XlsxContract.KEY_TITLE to "Rows")
            assertEquals(tokenB to XlsxContract.REASON_REPLACED, second.closedAlready())
            val stateC = c.state.ok()
            assertTrue(stateC.getBoolean(XlsxContract.KEY_VISIBLE))
            assertEquals(0, stateC.getInt(XlsxContract.KEY_ROWS))
            val tokenC = stateC.getString(XlsxContract.KEY_TOKEN)!!
            await(scenario) { it.document.frame?.takeIf { f -> f.rows == 0 && it.title == "Rows" && it.document.memory } }
            updateRows(c, ORDERS, 2).ok()
            await(scenario) { it.document.frame?.takeIf { f -> f.rows == 2 } }
            assertEquals(2, c.state.ok().getInt(XlsxContract.KEY_ROWS))

            // A hidden viewer is not taken over. zh-CN: 不可见的查看器不被接管.
            scenario.moveToState(Lifecycle.State.CREATED)
            assertFalse(c.state.ok().getBoolean(XlsxContract.KEY_VISIBLE))
            assertThrowsCode(XlsxErrorCodes.SESSION_CLOSED) { openRows(plugin, refused, null, 0, XlsxContract.KEY_REPLACE_TOKEN to tokenC) }
            scenario.moveToState(Lifecycle.State.RESUMED)
            assertTrue(c.state.ok().getBoolean(XlsxContract.KEY_VISIBLE))

            // Through all takeovers the Activity stayed. zh-CN: 多次接管期间 Activity 始终未变.
            scenario.onActivity { assertTrue(it === activity) }
            refused.assertQuiet()
            first.assertQuiet()
            second.assertQuiet()

            // A session closed by the host is not taken over. zh-CN: 宿主已关闭的会话不被接管.
            c.close(request())
            assertThrowsCode(XlsxErrorCodes.SESSION_CLOSED) { openRows(plugin, refused, null, 0, XlsxContract.KEY_REPLACE_TOKEN to tokenC) }
            third.assertQuiet()
        }

        // An unclaimed session is not taken over and stays current. zh-CN: 未认领的会话不被接管, 仍为当前会话.
        val fourth = Events()
        val d = openRows(plugin, fourth, ORDERS, 2)
        val tokenD = d.state.ok().getString(XlsxContract.KEY_TOKEN)!!
        val refused = Events()
        assertThrowsCode(XlsxErrorCodes.SESSION_CLOSED) { openRows(plugin, refused, null, 0, XlsxContract.KEY_REPLACE_TOKEN to tokenD) }
        launchViewer(tokenD).use { scenario ->
            await(scenario) { it.document.frame?.takeIf { f -> f.rows == 2 } }
            assertTrue(d.state.ok().getBoolean(XlsxContract.KEY_VISIBLE))
        }
        assertEquals(tokenD to XlsxContract.REASON_CLOSED, fourth.closed())
        refused.assertQuiet()
    }

    @Test
    fun memoryTableSavesAsXlsxAndCsv() = withPlugin { plugin ->
        val session = openRows(plugin, Events(), ORDERS, 2)
        val token = session.state.ok().getString(XlsxContract.KEY_TOKEN)!!
        launchViewer(token).use { scenario ->
            await(scenario) { it.document.frame?.takeIf { f -> f.rows == 2 } }
            val model = model(scenario)
            val csv = scratch("saved.csv")
            assertTrue(callback<Boolean> { done -> model.saveAs(Uri.fromFile(csv), XlsxContract.FORMAT_CSV, done) })
            val lines = csv.readText().trimStart { it.code == 0xFEFF }.lines().filter { it.isNotEmpty() }
            assertEquals(3, lines.size)
            assertEquals("Name,total", lines[0])
            assertTrue(lines[1], lines[1].startsWith("Apple,12.5"))
            assertTrue(lines[2], lines[2].startsWith("Banana,3"))

            val xlsx = scratch("saved.xlsx")
            assertTrue(callback<Boolean> { done -> model.saveAs(Uri.fromFile(xlsx), XlsxContract.FORMAT_XLSX, done) })
            xlsx.inputStream().use { input ->
                XSSFWorkbook(input).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals(ViewerSession.MEMORY_SHEET, sheet.sheetName)
                    assertEquals("Name", sheet.getRow(0).getCell(0).stringCellValue)
                    assertEquals("Apple", sheet.getRow(1).getCell(0).stringCellValue)
                    assertEquals(12.5, sheet.getRow(1).getCell(1).numericCellValue, 0.0)
                }
            }
        }
    }

    /** Callbacks of one session, re-marshalled the way the host receives them. zh-CN: 一个会话的回调, 按宿主收到的形式重新编组. */
    private class Events : IXlsxViewerCallback.Stub() {

        private val selects = LinkedBlockingQueue<Pair<String?, Bundle>>()

        private val closes = LinkedBlockingQueue<Pair<String?, String?>>()

        override fun onSelect(token: String?, event: Bundle?) {
            selects += token to remarshal(requireNotNull(event))
        }

        override fun onClosed(token: String?, reason: String?) {
            closes += token to reason
        }

        fun select(): Pair<String?, Bundle> = selects.poll(TIMEOUT_MS, TimeUnit.MILLISECONDS) ?: throw AssertionError("no select event")

        fun closed(): Pair<String?, String?> = closes.poll(TIMEOUT_MS, TimeUnit.MILLISECONDS) ?: throw AssertionError("no close event")

        /** A close event already sent, without waiting. zh-CN: 已发出的关闭事件, 不等待. */
        fun closedAlready(): Pair<String?, String?> = closes.poll() ?: throw AssertionError("no close event yet")

        fun assertQuiet() {
            SystemClock.sleep(QUIET_MS)
            assertTrue("unexpected close events: $closes", closes.isEmpty())
            assertTrue("unexpected select events: $selects", selects.isEmpty())
        }

    }

    /**
     * A row session as `xlsx.view(rows, { title: 'Orders', columns, selectable: 'row' })` opens it (appendix B.8), with
     * [json] as its first chunk.
     * zh-CN: 按 `xlsx.view(rows, { title: 'Orders', columns, selectable: 'row' })` 的方式打开的行会话 (附录 B.8), [json] 为第一块.
     */
    private fun openRows(plugin: IXlsxPlugin, events: Events, json: String?, count: Int, vararg extra: Pair<String, Any?>): IXlsxViewerSession {
        val options = request(
            XlsxContract.KEY_SOURCE_KIND to XlsxContract.SOURCE_ROWS,
            XlsxContract.KEY_TITLE to "Orders",
            XlsxContract.KEY_COLUMN_SPECS to ORDER_COLUMNS,
            XlsxContract.KEY_SELECTABLE to true,
            *extra,
        )
        val session = IXlsxViewerSession.Stub.asInterface(MarshallingBinder(plugin.openViewer(null, options, events).asBinder()))
        if (json != null) updateRows(session, json, count).ok()
        return session
    }

    private fun openFile(plugin: IXlsxPlugin, file: File, events: Events, vararg entries: Pair<String, Any?>): IXlsxViewerSession =
        readOnly(file).use { source ->
            IXlsxViewerSession.Stub.asInterface(MarshallingBinder(plugin.openViewer(source, request(*entries), events).asBinder()))
        }

    /** An `update` with [json] as row chunk [index], over a read-only descriptor. zh-CN: 以 [json] 为第 [index] 块行的 `update`, 经只读描述符传输. */
    private fun updateRows(session: IXlsxViewerSession, json: String, rows: Int, index: Int = 0): Bundle {
        val bytes = json.toByteArray(Charsets.UTF_8)
        val request = request(XlsxContract.KEY_CHUNK_INDEX to index).apply {
            putInt(XlsxContract.KEY_CHUNK_BYTES, bytes.size)
            putInt(XlsxContract.KEY_ROW_COUNT, rows)
        }
        val file = File(context.cacheDir, "device-session-chunk.json").apply { writeBytes(bytes) }
        try {
            return readOnly(file).use { session.update(request, it) }
        } finally {
            file.delete()
        }
    }

    private fun launchViewer(token: String): ActivityScenario<ThreeTallySheetViewerActivity> = ActivityScenario.launch(
        Intent(XlsxActions.VIEWER_ACTIVITY_ACTION)
            .setClass(context, ThreeTallySheetViewerActivity::class.java)
            .putExtra(XlsxActions.EXTRA_SESSION_TOKEN, token),
    )

    private fun writeBook(file: File) {
        XSSFWorkbook().use { workbook ->
            workbook.createSheet("Data").createRow(0).createCell(0).setCellValue("data A1")
            workbook.createSheet("Second").createRow(0).apply {
                createCell(0).setCellValue("second A1")
                createCell(1).setCellValue("second B1")
            }
            FileOutputStream(file).use { workbook.write(it) }
        }
    }

    private fun encrypt(plain: File, file: File) {
        POIFSFileSystem().use { fs ->
            val encryptor = EncryptionInfo(EncryptionMode.agile).encryptor
            encryptor.confirmPassword(PASSWORD)
            encryptor.getDataStream(fs).use { out -> plain.inputStream().use { it.copyTo(out) } }
            FileOutputStream(file).use { fs.writeFilesystem(it) }
        }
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
            var value: T? = null
            scenario.onActivity { value = probe(model(it)) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("timed out; phase=" + model(scenario).document.phase)
            SystemClock.sleep(POLL_MS)
        }
    }

    private fun awaitDestroyed(scenario: ActivityScenario<ThreeTallySheetViewerActivity>) {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (scenario.state != Lifecycle.State.DESTROYED) {
            if (SystemClock.uptimeMillis() > deadline) fail("the viewer is still ${scenario.state}")
            SystemClock.sleep(POLL_MS)
        }
    }

    /** Source rows [range] read on the document thread. zh-CN: 在文档线程上读取的源行 [range]. */
    private fun rows(document: ViewerDocument, range: IntRange): List<GridRow> = onDocument(document) { content -> range.map { content.row(it) } }

    private fun titles(document: ViewerDocument): List<String?> = onDocument(document) { content -> (1..content.columnCount).map { content.column(it)?.title } }

    private fun <T> onDocument(document: ViewerDocument, read: (SheetContent) -> T): T {
        val latch = CountDownLatch(1)
        val result = AtomicReference<T>()
        document.withSource { _, content ->
            try {
                result.set(read(content!!))
            } finally {
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        return result.get()
    }

    /** Runs [call] on the main thread and waits for its callback. zh-CN: 在主线程上运行 [call] 并等待其回调. */
    private fun <T> callback(call: (done: (T) -> Unit) -> Unit): T {
        val latch = CountDownLatch(1)
        val result = AtomicReference<T>()
        InstrumentationRegistry.getInstrumentation().runOnMainSync {
            call { value ->
                result.set(value)
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        return result.get()
    }

    private fun withPlugin(block: (IXlsxPlugin) -> Unit) {
        val binderReference = AtomicReference<IBinder>()
        val connected = CountDownLatch(1)
        val connection = object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName, service: IBinder) {
                binderReference.set(service)
                connected.countDown()
            }

            override fun onServiceDisconnected(name: ComponentName) = Unit
        }
        val explicit = Intent().setComponent(ComponentName(context.packageName, ThreeTallySheetService::class.java.name))
        assertTrue("bindService returned false", context.bindService(explicit, connection, Context.BIND_AUTO_CREATE))
        try {
            assertTrue("timed out waiting for the service", connected.await(10, TimeUnit.SECONDS))
            block(IXlsxPlugin.Stub.asInterface(MarshallingBinder(binderReference.get())))
        } finally {
            context.unbindService(connection)
        }
    }

    private fun readOnly(file: File): ParcelFileDescriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)

    private fun scratch(name: String) = File(context.cacheDir, "device-session-$name").apply { delete() }

    private fun request(vararg entries: Pair<String, Any?>): Bundle = Bundle().apply {
        putInt(XlsxContract.KEY_CONTRACT_VERSION, XlsxContract.CONTRACT_VERSION)
        entries.forEach { (key, value) ->
            when (value) {
                is String -> putString(key, value)
                is Int -> putInt(key, value)
                is Boolean -> putBoolean(key, value)
                is IntArray -> putIntArray(key, value)
                else -> error("unsupported request value for $key: $value")
            }
        }
    }

    private fun Bundle.ok(): Bundle = apply {
        assertNull("${getString(XlsxContract.KEY_ERROR_CODE)}: ${getString(XlsxContract.KEY_ERROR_MESSAGE)}", getString(XlsxContract.KEY_ERROR_CODE))
    }

    private fun assertCode(code: String, answer: Bundle) {
        assertEquals(answer.getString(XlsxContract.KEY_ERROR_MESSAGE), code, answer.getString(XlsxContract.KEY_ERROR_CODE))
    }

    private fun assertThrowsCode(code: String, call: () -> Unit) {
        try {
            call()
        } catch (e: RuntimeException) {
            assertEquals(e.message, code, XlsxErrorCodes.decode(e.message)?.first)
            return
        }
        fail("expected $code")
    }

    private companion object {

        const val ORDERS = """[{"name":"Apple","total":12.5},{"name":"Banana","total":3}]"""

        /** The columns of appendix B.8. zh-CN: 附录 B.8 的列定义. */
        const val ORDER_COLUMNS = """[{"key":"name","title":"Name","width":160},{"key":"total","align":"right"}]"""

        const val PASSWORD = "tally-p3-4"

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

        /** Long enough for events that should not come. zh-CN: 足以等到不应出现的事件. */
        const val QUIET_MS = 500L

        const val SHORT_CLAIM_MS = 300L

        fun remarshal(bundle: Bundle): Bundle {
            val parcel = Parcel.obtain()
            try {
                parcel.writeBundle(bundle)
                parcel.setDataPosition(0)
                return requireNotNull(parcel.readBundle(ViewerSessionDeviceTest::class.java.classLoader)).apply { size() }
            } finally {
                parcel.recycle()
            }
        }

    }

}

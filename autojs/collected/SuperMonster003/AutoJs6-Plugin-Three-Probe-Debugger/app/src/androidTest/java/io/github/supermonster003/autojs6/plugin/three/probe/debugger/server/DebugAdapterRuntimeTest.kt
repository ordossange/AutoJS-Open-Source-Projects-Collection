package io.github.supermonster003.autojs6.plugin.three.probe.debugger.server

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.os.Process
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.DapJson
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.DapServerEndpoint
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.debugsupport.FakeHostBrokerService
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.autojs.plugin.debug.adapter.api.IDebugAdapterCallback
import org.autojs.plugin.debug.adapter.api.IDebugAdapterSession
import org.autojs.plugin.debug.adapter.api.IDebugHostBroker
import org.autojs.plugin.debug.adapter.api.IDebugHostCallback
import org.autojs.plugin.debug.adapter.api.IDebugHostEventSink
import org.junit.After
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.IOException
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicLong

/**
 * The listener lifecycle of roadmap P3.1 against a fake host (decisions T94 - T97): the state machine stopped ->
 * starting -> running -> stopping -> stopped / failed with full status snapshots, `already_open`, configuration
 * updates (restart, label only, refused values, retry after a failure), `stop` / `close`, the user's stop,
 * `port_in_use`, unsupported contracts on both sides, a development connection tunnel through the host session
 * (roadmap P3.6), and a real host death: the fake broker
 * runs in the debug-only process `:fake_host`, the test kills it and the listener stays up until a new broker arrives.
 *
 * The runtime is created in the test process with its own settings directory and a recording foreground host, so the
 * plugin's real listener in `:debug_adapter` is never touched.
 *
 * zh-CN: 路线图 P3.1 的监听生命周期 (假宿主, 决策 T94 - T97): 状态机 stopped -> starting -> running -> stopping -> stopped / failed
 * 及完整状态快照, `already_open`, 配置更新 (重启, 只改标签, 拒绝的值, 失败后重试), `stop` / `close`, 用户的停止, `port_in_use`,
 * 双方契约版本不支持, 经宿主会话的开发连接隧道 (路线图 P3.6), 以及真实的宿主死亡: 假代理运行在仅 debug 构建才有的 `:fake_host` 进程, 测试结束该进程后监听保持开启,
 * 直到新的代理到来. 运行时在测试进程中创建, 使用独立的设置目录与记录用的前台宿主, 不会碰到插件在 `:debug_adapter` 中的真实监听.
 */
@RunWith(AndroidJUnit4::class)
class DebugAdapterRuntimeTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private lateinit var directory: File

    private lateinit var settings: ServerSettingsStore

    private lateinit var foreground: RecordingForeground

    private lateinit var runtime: DebugAdapterRuntime

    private val clock = AtomicLong(1_000L)

    private val fakeHosts = mutableListOf<FakeHostConnection>()

    @Before
    fun setUp() {
        directory = File(context.cacheDir, "runtime-test-${System.nanoTime()}").apply { mkdirs() }
        settings = ServerSettingsStore(directory)
        foreground = RecordingForeground()
        runtime = DebugAdapterRuntime(settings, foreground, DapServerEndpoint.FACTORY) { clock.incrementAndGet() }
    }

    @After
    fun tearDown() {
        runtime.shutdown()
        fakeHosts.forEach { runCatching { context.unbindService(it) } }
        directory.deleteRecursively()
    }

    @Test
    fun openServerStartsALoopbackListener() {
        val port = freePort()
        val relayPort = freePort(port)
        val callback = RecordingCallback()
        val session = open(callback, port, relayPort = relayPort)

        val starting = callback.expect(DebugAdapterContract.STATE_STARTING)
        assertEquals("ports exist only while running", 0, starting.getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT, -1))
        assertFalse("no error on a clean start", starting.containsKey(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))

        val running = callback.expect(DebugAdapterContract.STATE_RUNNING)
        assertEquals(port, running.getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT))
        // The Node.js Inspector relay listens next to the DAP port (roadmap P3.7). zh-CN: Node.js Inspector 中继与 DAP 端口一同监听 (路线图 P3.7).
        assertEquals(relayPort, running.getInt(DebugAdapterContract.KEY_STATUS_RELAY_PORT, -1))
        assertTrue(canConnect(relayPort))
        assertEquals(DebugAdapterContract.BIND_SCOPE_LOOPBACK, running.getString(DebugAdapterContract.KEY_STATUS_BIND_SCOPE))
        assertFalse(running.getBoolean(DebugAdapterContract.KEY_STATUS_TOKEN_MODE, true))
        assertArrayEquals(arrayOf("127.0.0.1:$port"), running.getStringArray(DebugAdapterContract.KEY_STATUS_ENDPOINTS))
        assertEquals(0, running.getInt(DebugAdapterContract.KEY_STATUS_ACTIVE_SESSION_COUNT, -1))
        assertTrue(running.getLong(DebugAdapterContract.KEY_STATUS_STARTED_AT) > 0L)
        assertTrue(running.getBoolean(DebugAdapterContract.KEY_STATUS_HOST_AVAILABLE, false))
        assertFalse(running.containsKey(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))

        assertEquals(1, foreground.entered.get())
        assertTrue("the port accepts connections on 127.0.0.1", canConnect(port))
        assertEquals(DebugAdapterContract.STATE_RUNNING, session.status.getString(DebugAdapterContract.KEY_STATUS_STATE))
        assertEquals(DebugAdapterContract.STATE_RUNNING, runtime.currentStatus.state)
        assertFalse(settings.userStopped)
    }

    @Test
    fun aSecondOpenWhileTheHostLivesFailsWithAlreadyOpen() {
        val callback = RecordingCallback()
        open(callback, freePort())
        callback.expectStarted()
        val error = assertThrows(IllegalStateException::class.java) { open(RecordingCallback(), freePort()) }
        assertTrue(error.message.orEmpty().startsWith(DebugAdapterContract.ERROR_ALREADY_OPEN))
        callback.expectSilence()
    }

    @Test
    fun aPortChangeRestartsTheListener() {
        val first = freePort()
        val callback = RecordingCallback()
        val session = open(callback, first)
        val before = callback.expectStarted()

        val second = freePort(except = first)
        session.updateConfig(Bundle().apply { putInt(DebugAdapterContract.KEY_SERVER_CONFIG_DAP_PORT, second) })
        val stopping = callback.expect(DebugAdapterContract.STATE_STOPPING)
        assertEquals(DebugAdapterContract.REASON_CONFIG_CHANGED, stopping.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        callback.expect(DebugAdapterContract.STATE_STARTING)
        val after = callback.expect(DebugAdapterContract.STATE_RUNNING)
        assertEquals(second, after.getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT))
        assertFalse("running clears the restart reason", after.containsKey(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        assertTrue(after.getLong(DebugAdapterContract.KEY_STATUS_STARTED_AT) > before.getLong(DebugAdapterContract.KEY_STATUS_STARTED_AT))
        assertTrue("the old port is closed", closesWithin(first))
        assertTrue(canConnect(second))
    }

    @Test
    fun aLabelChangeKeepsTheListener() {
        val port = freePort()
        val callback = RecordingCallback()
        val session = open(callback, port)
        val before = callback.expectStarted()
        session.updateConfig(Bundle().apply { putString(DebugAdapterContract.KEY_SERVER_CONFIG_HOST_LABEL, "Pixel") })
        val after = callback.expect(DebugAdapterContract.STATE_RUNNING)
        assertEquals(before.getLong(DebugAdapterContract.KEY_STATUS_STARTED_AT), after.getLong(DebugAdapterContract.KEY_STATUS_STARTED_AT))
        assertEquals(port, after.getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT))
        assertEquals(1, foreground.entered.get())
    }

    @Test
    fun refusedUpdatesLeaveTheListenerAlone() {
        val port = freePort()
        val callback = RecordingCallback()
        val session = open(callback, port)
        callback.expectStarted()
        val refused = listOf(
            Bundle().apply { putString(DebugAdapterContract.KEY_SERVER_CONFIG_BIND_SCOPE, "wan") },
            Bundle().apply { putInt(DebugAdapterContract.KEY_SERVER_CONFIG_DAP_PORT, 80) },
            Bundle().apply { putInt(DebugAdapterContract.KEY_SERVER_CONFIG_RELAY_PORT, port) },
            Bundle().apply { putString(DebugAdapterContract.KEY_SERVER_CONFIG_DAP_PORT, "8347") },
        )
        refused.forEach { update ->
            val error = assertThrows(IllegalArgumentException::class.java) { session.updateConfig(update) }
            assertTrue(error.message.orEmpty(), error.message.orEmpty().startsWith(DebugAdapterContract.ERROR_INVALID_CONFIG))
        }
        callback.expectSilence()
        assertEquals(DebugAdapterContract.STATE_RUNNING, runtime.currentStatus.state)
        assertEquals(port, runtime.currentStatus.dapPort)
        assertTrue(canConnect(port))
    }

    @Test
    fun aLanOpenFailsAndAValidUpdateRetries() {
        val port = freePort()
        val callback = RecordingCallback()
        // An unknown scope (LAN itself is valid since roadmap P3.5). zh-CN: 未知的范围 (局域网自路线图 P3.5 起有效).
        val session = open(callback, port) { putString(DebugAdapterContract.KEY_SERVER_CONFIG_BIND_SCOPE, "wan") }
        callback.expect(DebugAdapterContract.STATE_STARTING)
        val failed = callback.expect(DebugAdapterContract.STATE_FAILED)
        assertEquals(DebugAdapterContract.ERROR_INVALID_CONFIG, failed.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        assertEquals("unknown bind scope \"wan\"", failed.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR))
        assertFalse(canConnect(port))
        assertEquals("a failed start does not enter the foreground", 0, foreground.entered.get())

        session.updateConfig(Bundle().apply { putString(DebugAdapterContract.KEY_SERVER_CONFIG_BIND_SCOPE, DebugAdapterContract.BIND_SCOPE_LOOPBACK) })
        callback.expect(DebugAdapterContract.STATE_STARTING)
        callback.expect(DebugAdapterContract.STATE_RUNNING)
        assertTrue(canConnect(port))
    }

    @Test
    fun aTakenPortReportsPortInUse() {
        val holder = ServerSocket()
        val port: Int
        try {
            holder.bind(InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0))
            port = holder.localPort
            val callback = RecordingCallback()
            val session = open(callback, port)
            callback.expect(DebugAdapterContract.STATE_STARTING)
            val failed = callback.expect(DebugAdapterContract.STATE_FAILED)
            assertEquals(DebugAdapterContract.ERROR_PORT_IN_USE, failed.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
            assertTrue(failed.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR).orEmpty().contains("127.0.0.1:$port"))
            assertEquals(0, failed.getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT, -1))
            holder.close()

            // Any valid update retries a failed listener (decision T96). zh-CN: 任何有效的更新都会让失败的监听重试 (决策 T96).
            session.updateConfig(Bundle().apply { putString(DebugAdapterContract.KEY_SERVER_CONFIG_HOST_LABEL, "retry") })
            callback.expect(DebugAdapterContract.STATE_STARTING)
            val running = callback.expect(DebugAdapterContract.STATE_RUNNING)
            assertEquals(port, running.getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT))
        } finally {
            holder.close()
        }
    }

    @Test
    fun stopKeepsTheSessionAndRecordsTheUserStop() {
        val port = freePort()
        val callback = RecordingCallback()
        val session = open(callback, port)
        callback.expectStarted()

        session.stop(reason(DebugAdapterContract.REASON_USER_REQUEST))
        val stopping = callback.expect(DebugAdapterContract.STATE_STOPPING)
        assertEquals(DebugAdapterContract.REASON_USER_REQUEST, stopping.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        val stopped = callback.expect(DebugAdapterContract.STATE_STOPPED)
        assertEquals(DebugAdapterContract.REASON_USER_REQUEST, stopped.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        assertEquals(0, stopped.getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT, -1))
        assertFalse(stopped.containsKey(DebugAdapterContract.KEY_STATUS_STARTED_AT))
        assertTrue("decision T97", settings.userStopped)
        assertFalse(canConnect(port))
        assertEquals(DebugAdapterContract.STATE_STOPPED, session.status.getString(DebugAdapterContract.KEY_STATUS_STATE))

        // A stopped listener only keeps a new configuration. zh-CN: 已停止的监听只保存新配置.
        val other = freePort(except = port)
        session.updateConfig(Bundle().apply { putInt(DebugAdapterContract.KEY_SERVER_CONFIG_DAP_PORT, other) })
        assertEquals(DebugAdapterContract.STATE_STOPPED, callback.next().getString(DebugAdapterContract.KEY_STATUS_STATE))
        assertFalse(canConnect(other))

        session.close()
        callback.expect(DebugAdapterContract.STATE_STOPPED)
        val reopened = RecordingCallback()
        open(reopened, other)
        reopened.expect(DebugAdapterContract.STATE_STARTING)
        reopened.expect(DebugAdapterContract.STATE_RUNNING)
        assertFalse("reaching running clears the user stop", settings.userStopped)
    }

    @Test
    fun aStopWithoutAReasonCountsAsHostShutdown() {
        val callback = RecordingCallback()
        val session = open(callback, freePort())
        callback.expectStarted()
        session.stop(null)
        callback.expect(DebugAdapterContract.STATE_STOPPING)
        val stopped = callback.expect(DebugAdapterContract.STATE_STOPPED)
        assertEquals(DebugAdapterContract.REASON_HOST_SHUTDOWN, stopped.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        assertFalse(settings.userStopped)
    }

    @Test
    fun closeStopsTheListenerAndSilencesTheCallback() {
        val port = freePort()
        val callback = RecordingCallback()
        val session = open(callback, port)
        callback.expectStarted()
        session.close()
        callback.expect(DebugAdapterContract.STATE_STOPPING)
        val stopped = callback.expect(DebugAdapterContract.STATE_STOPPED)
        assertEquals(DebugAdapterContract.REASON_HOST_SHUTDOWN, stopped.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        assertFalse(canConnect(port))

        runtime.userStop()
        assertThrows(IllegalStateException::class.java) { session.updateConfig(Bundle()) }
        callback.expectSilence()
        assertEquals(DebugAdapterContract.STATE_STOPPED, session.status.getString(DebugAdapterContract.KEY_STATUS_STATE))
    }

    @Test
    fun theNotificationStopReportsUserRequest() {
        val callback = RecordingCallback()
        open(callback, freePort())
        callback.expectStarted()
        runtime.userStop()
        callback.expect(DebugAdapterContract.STATE_STOPPING)
        val stopped = callback.expect(DebugAdapterContract.STATE_STOPPED)
        assertEquals(DebugAdapterContract.REASON_USER_REQUEST, stopped.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        assertEquals(DebugAdapterRuntime.USER_STOP_DETAIL, stopped.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR))
        assertTrue(settings.userStopped)
    }

    @Test
    fun aBackgroundRestrictionWarningReachesTheHost() {
        foreground.warning = "background restricted"
        val callback = RecordingCallback()
        open(callback, freePort())
        callback.expectStarted()
        val event = requireNotNull(callback.events.poll(WAIT_SECONDS, TimeUnit.SECONDS)) { "no warning event" }
        assertEquals(DebugAdapterContract.EVENT_WARNING, event.getString(DebugAdapterContract.KEY_EVENT_TYPE))
        assertEquals("background restricted", event.getString(DebugAdapterContract.KEY_EVENT_TEXT))
        assertTrue(event.getLong(DebugAdapterContract.KEY_EVENT_TIMESTAMP) > 0L)
    }

    @Test
    fun unsupportedContractVersionsReturnAFailedSession() {
        val stringVersion = Bundle().apply { putString(DebugAdapterContract.KEY_CONTRACT_VERSION, "1") }
        val futureVersion = Bundle().apply { putInt(DebugAdapterContract.KEY_CONTRACT_VERSION, DebugAdapterContract.MAX_CONTRACT_VERSION + 1) }
        listOf(stringVersion, futureVersion).forEach { config ->
            val callback = RecordingCallback()
            val session = runtime.openSession(config, LocalBroker(), callback, Process.myUid(), null)
            val failed = callback.expect(DebugAdapterContract.STATE_FAILED)
            assertEquals(DebugAdapterContract.ERROR_UNSUPPORTED_CONTRACT, failed.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
            session.updateConfig(Bundle())
            session.stop(null)
            assertEquals(DebugAdapterContract.STATE_FAILED, session.status.getString(DebugAdapterContract.KEY_STATUS_STATE))
            session.close()
            callback.expectSilence()
        }
        assertEquals("the runtime itself is untouched", DebugAdapterContract.STATE_STOPPED, runtime.currentStatus.state)

        // A missing version counts as 1 (decision T95). zh-CN: 缺少版本视为 1 (决策 T95).
        val callback = RecordingCallback()
        runtime.openSession(Bundle().apply { putInt(DebugAdapterContract.KEY_SERVER_CONFIG_DAP_PORT, freePort()) }, LocalBroker(), callback, Process.myUid(), null)
        callback.expect(DebugAdapterContract.STATE_STARTING)
        callback.expect(DebugAdapterContract.STATE_RUNNING)
    }

    @Test
    fun aBrokerThatCannotServeFailsTheListener() {
        val future = LocalBroker { Bundle().apply { putInt(DebugAdapterContract.KEY_CONTRACT_VERSION, DebugAdapterContract.MAX_CONTRACT_VERSION + 1) } }
        val callback = RecordingCallback()
        val session = open(callback, freePort(), broker = future)
        callback.expect(DebugAdapterContract.STATE_STARTING)
        val failed = callback.expect(DebugAdapterContract.STATE_FAILED)
        assertEquals(DebugAdapterContract.ERROR_UNSUPPORTED_CONTRACT, failed.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        session.close()

        val broken = LocalBroker { throw IllegalStateException("broken host") }
        val second = RecordingCallback()
        open(second, freePort(), broker = broken)
        second.expect(DebugAdapterContract.STATE_STARTING)
        val internal = second.expect(DebugAdapterContract.STATE_FAILED)
        assertEquals(DebugAdapterContract.ERROR_INTERNAL, internal.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
    }

    @Test
    fun aTunnelCarriesADapSessionThroughTheHostSession() {
        val callback = RecordingCallback()
        val session = open(callback, freePort())
        callback.expectStarted()
        session.sendTunnelFrame(tunnelFrame(42L, DebugAdapterContract.TUNNEL_FRAME_OPEN) { putString(DebugAdapterContract.KEY_TUNNEL_CLIENT_NAME, "dev client") })
        callback.expectMatching("one tunnel session") { it.getInt(DebugAdapterContract.KEY_STATUS_ACTIVE_SESSION_COUNT, -1) == 1 }

        val initialize = "{\"seq\":1,\"type\":\"request\",\"command\":\"initialize\",\"arguments\":{\"adapterID\":\"autojs6\"}}"
        session.sendTunnelFrame(tunnelFrame(42L, DebugAdapterContract.TUNNEL_FRAME_MESSAGE) { putString(DebugAdapterContract.KEY_TUNNEL_PAYLOAD, initialize) })
        val answer = callback.nextFrame()
        assertEquals(42L, answer.getLong(DebugAdapterContract.KEY_TUNNEL_ID))
        assertEquals(DebugAdapterContract.TUNNEL_FRAME_MESSAGE, answer.getString(DebugAdapterContract.KEY_TUNNEL_FRAME_KIND))
        assertFalse(answer.getBoolean(DebugAdapterContract.KEY_TUNNEL_MORE, false))
        val response = DapJson.parseToJsonElement(answer.getString(DebugAdapterContract.KEY_TUNNEL_PAYLOAD)!!).jsonObject
        assertEquals("response", response["type"]?.jsonPrimitive?.content)
        assertEquals("initialize", response["command"]?.jsonPrimitive?.content)
        assertEquals("true", response["success"]?.jsonPrimitive?.content)

        // The host's close ends the session without an answer. zh-CN: 宿主的 close 结束会话, 不回帧.
        session.sendTunnelFrame(tunnelFrame(42L, DebugAdapterContract.TUNNEL_FRAME_CLOSE))
        callback.expectMatching("the tunnel session closed") { it.getInt(DebugAdapterContract.KEY_STATUS_ACTIVE_SESSION_COUNT, -1) == 0 }
        assertNull("the host's close is not answered", callback.frames.poll(SILENCE_MS, TimeUnit.MILLISECONDS))

        session.sendTunnelFrame(tunnelFrame(42L, DebugAdapterContract.TUNNEL_FRAME_MESSAGE) { putString(DebugAdapterContract.KEY_TUNNEL_PAYLOAD, "{}") })
        val notOpen = callback.nextFrame()
        assertEquals(DebugAdapterContract.TUNNEL_FRAME_CLOSE, notOpen.getString(DebugAdapterContract.KEY_TUNNEL_FRAME_KIND))
        assertEquals(DebugAdapterContract.ERROR_INTERNAL, notOpen.getString(DebugAdapterContract.KEY_ERROR_CODE))

        // Without a running listener a tunnel is answered with a close frame. zh-CN: 监听未运行时, 隧道得到一个 close 帧.
        runtime.userStop()
        callback.expect(DebugAdapterContract.STATE_STOPPING)
        callback.expect(DebugAdapterContract.STATE_STOPPED)
        session.sendTunnelFrame(tunnelFrame(43L, DebugAdapterContract.TUNNEL_FRAME_OPEN))
        val idle = callback.nextFrame()
        assertEquals(43L, idle.getLong(DebugAdapterContract.KEY_TUNNEL_ID))
        assertEquals(DebugAdapterContract.TUNNEL_FRAME_CLOSE, idle.getString(DebugAdapterContract.KEY_TUNNEL_FRAME_KIND))
        assertEquals(DebugAdapterContract.ERROR_INTERNAL, idle.getString(DebugAdapterContract.KEY_ERROR_CODE))
        assertEquals(DebugAdapterRuntime.TUNNEL_NO_LISTENER_DETAIL, idle.getString(DebugAdapterContract.KEY_ERROR_MESSAGE))
        session.sendTunnelFrame(tunnelFrame(43L, DebugAdapterContract.TUNNEL_FRAME_CLOSE))
        session.sendTunnelFrame(Bundle())
        assertNull("a close and a frame without id stay unanswered", callback.frames.poll(SILENCE_MS, TimeUnit.MILLISECONDS))
    }

    @Test
    fun aHostDeathKeepsTheListenerUntilTheHostReturns() {
        val port = freePort()
        val relayPort = freePort(port)
        val firstHost = bindFakeHost()
        val firstCallback = RecordingCallback()
        open(firstCallback, port, broker = IDebugHostBroker.Stub.asInterface(firstHost.binder()), relayPort = relayPort)
        val running = firstCallback.expectStarted()
        assertTrue(running.getBoolean(DebugAdapterContract.KEY_STATUS_HOST_AVAILABLE, false))

        firstHost.kill()
        val died = firstCallback.expectMatching("host unavailable") { !it.getBoolean(DebugAdapterContract.KEY_STATUS_HOST_AVAILABLE, true) }
        assertEquals("the listener stays up", DebugAdapterContract.STATE_RUNNING, died.getString(DebugAdapterContract.KEY_STATUS_STATE))
        assertEquals(DebugAdapterContract.REASON_HOST_DIED, died.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        assertEquals(port, died.getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT))
        assertTrue("the port still accepts connections", canConnect(port))
        // The probe connection is a DAP session until it closes: the count goes to 1 and back to 0.
        // zh-CN: 探测连接在关闭前算一个 DAP 会话: 计数先变为 1, 再回到 0.
        firstCallback.expectMatching("the probe session closed") {
            it.getInt(DebugAdapterContract.KEY_STATUS_ACTIVE_SESSION_COUNT, -1) == 0
        }
        assertFalse(runtime.currentStatus.hostAvailable)

        // The host comes back with a new broker: no already_open, the listener is kept and the host is available again.
        // zh-CN: 宿主带着新代理回来: 不报 already_open, 监听沿用, 宿主重新可用.
        val secondHost = bindFakeHost()
        val secondCallback = RecordingCallback()
        // The same configuration, relay port included, keeps the listener. zh-CN: 配置相同 (含中继端口) 时沿用监听.
        open(secondCallback, port, broker = IDebugHostBroker.Stub.asInterface(secondHost.binder()), relayPort = relayPort)
        val back = secondCallback.expect(DebugAdapterContract.STATE_RUNNING)
        assertTrue(back.getBoolean(DebugAdapterContract.KEY_STATUS_HOST_AVAILABLE, false))
        assertFalse(back.containsKey(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        assertEquals(
            "the listener was not restarted",
            running.getLong(DebugAdapterContract.KEY_STATUS_STARTED_AT),
            back.getLong(DebugAdapterContract.KEY_STATUS_STARTED_AT),
        )
        assertEquals(1, foreground.entered.get())
        firstCallback.expectSilence()
    }

    // Roadmap P4.2 (decision T147): the settings screen saves, then asks the runtime to reload. A new port restarts the
    // listener there and then; the same values keep it; ports the host gave in `openServer` stay above the saved ones.
    // zh-CN: 路线图 P4.2 (决策 T147): 设置页保存后请运行时重新加载. 端口变化当即重启监听; 值不变时保持监听; 宿主在 `openServer` 中给出的端口
    // 优先于保存的设置.
    @Test
    fun reloadedSettingsRestartTheListenerOnTheNewPort() {
        val first = freePort()
        val relay = freePort(first)
        settings.save(ServerConfig(dapPort = first, relayPort = relay))
        val callback = RecordingCallback()
        openFromSettings(callback)
        assertEquals(first, callback.expectStarted().getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT))

        val second = freePort(except = first)
        settings.save(ServerConfig(dapPort = second, relayPort = relay))
        val answers = LinkedBlockingQueue<Boolean>()
        runtime.reloadSettings { answers.add(it) }
        assertEquals(true, answers.poll(WAIT_SECONDS, TimeUnit.SECONDS))
        val stopping = callback.expect(DebugAdapterContract.STATE_STOPPING)
        assertEquals(DebugAdapterContract.REASON_CONFIG_CHANGED, stopping.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE))
        callback.expect(DebugAdapterContract.STATE_STARTING)
        assertEquals(second, callback.expect(DebugAdapterContract.STATE_RUNNING).getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT))
        assertTrue("the old port is closed", closesWithin(first))
        assertTrue(canConnect(second))

        runtime.reloadSettings { answers.add(it) }
        assertEquals(false, answers.poll(WAIT_SECONDS, TimeUnit.SECONDS))
        assertTrue(canConnect(second))
    }

    @Test
    fun portsFromTheHostStayAboveTheSavedSettings() {
        val port = freePort()
        val callback = RecordingCallback()
        open(callback, port)
        callback.expectStarted()
        settings.save(ServerConfig(dapPort = freePort(except = port), relayPort = freePort(except = port)))
        val answers = LinkedBlockingQueue<Boolean>()
        runtime.reloadSettings { answers.add(it) }
        assertEquals(false, answers.poll(WAIT_SECONDS, TimeUnit.SECONDS))
        assertTrue(canConnect(port))
        assertEquals(port, runtime.currentStatus.dapPort)
    }

    @Test
    fun withoutAnOpenSessionAReloadOnlyAnswers() {
        val answers = LinkedBlockingQueue<Boolean>()
        runtime.reloadSettings { answers.add(it) }
        assertEquals(false, answers.poll(WAIT_SECONDS, TimeUnit.SECONDS))
        assertEquals(DebugAdapterContract.STATE_STOPPED, runtime.currentStatus.state)
    }

    // Roadmap P4.1 (decision T145): the screens observe snapshots; a new observer gets the current one at once.
    // zh-CN: 路线图 P4.1 (决策 T145): 界面观察快照; 新的观察者立即收到当前快照.
    @Test
    fun snapshotObserversFollowTheListener() {
        val snapshots = LinkedBlockingQueue<RuntimeSnapshot>()
        val observer = DebugAdapterRuntime.SnapshotObserver { snapshots.add(it) }
        runtime.addSnapshotObserver(observer)
        val first = snapshots.poll(WAIT_SECONDS, TimeUnit.SECONDS)!!
        assertEquals(DebugAdapterContract.STATE_STOPPED, first.state)
        assertFalse(first.hostConnected)

        val port = freePort()
        val callback = RecordingCallback()
        open(callback, port)
        callback.expectStarted()
        val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(WAIT_SECONDS)
        var running: RuntimeSnapshot? = null
        while (running == null && System.nanoTime() < deadline) {
            running = snapshots.poll(100, TimeUnit.MILLISECONDS)?.takeIf { it.isRunning }
        }
        assertEquals(port, running!!.dapPort)
        assertTrue(running.hostConnected)
        assertEquals(emptyList<SessionSnapshot>(), running.sessions)

        runtime.removeSnapshotObserver(observer)
        snapshots.clear()
        runtime.reloadSettings()
        assertNull("a removed observer hears nothing", snapshots.poll(500, TimeUnit.MILLISECONDS))
    }

    private fun openFromSettings(callback: RecordingCallback): IDebugAdapterSession {
        val config = Bundle().apply { putInt(DebugAdapterContract.KEY_CONTRACT_VERSION, DebugAdapterContract.CONTRACT_VERSION) }
        return runtime.openSession(config, LocalBroker(), callback, Process.myUid(), null)
    }

    private fun open(
        callback: RecordingCallback,
        port: Int,
        broker: IDebugHostBroker = LocalBroker(),
        relayPort: Int = freePort(port),
        extra: Bundle.() -> Unit = {},
    ): IDebugAdapterSession {
        val config = Bundle().apply {
            putInt(DebugAdapterContract.KEY_CONTRACT_VERSION, DebugAdapterContract.CONTRACT_VERSION)
            putInt(DebugAdapterContract.KEY_SERVER_CONFIG_DAP_PORT, port)
            // The relay binds its own ephemeral port, so a service on the default port 8348 does not matter.
            // zh-CN: 中继绑定自己的临时端口, 所以默认端口 8348 上的服务不受影响.
            putInt(DebugAdapterContract.KEY_SERVER_CONFIG_RELAY_PORT, relayPort)
            extra()
        }
        return runtime.openSession(config, broker, callback, Process.myUid(), null)
    }

    private fun reason(code: String): Bundle = Bundle().apply { putString(DebugAdapterContract.KEY_ERROR_CODE, code) }

    private fun tunnelFrame(id: Long, kind: String, extra: Bundle.() -> Unit = {}): Bundle = Bundle().apply {
        putLong(DebugAdapterContract.KEY_TUNNEL_ID, id)
        putString(DebugAdapterContract.KEY_TUNNEL_FRAME_KIND, kind)
        extra()
    }

    private fun bindFakeHost(): FakeHostConnection {
        val connection = FakeHostConnection()
        val intent = Intent().setComponent(ComponentName(context.packageName, FakeHostBrokerService::class.java.name))
        assertTrue("bindService returned false", context.bindService(intent, connection, Context.BIND_AUTO_CREATE))
        fakeHosts += connection
        return connection
    }

    private class FakeHostConnection : ServiceConnection {

        private val binders = LinkedBlockingQueue<IBinder>()

        @Volatile
        private var current: IBinder? = null

        /**
         * The live broker binder; a binder of a fake host that already died is skipped (the system restarts the service).
         * zh-CN: 存活的代理 binder; 已死亡的假宿主的 binder 会被跳过 (系统会重启该服务).
         */
        fun binder(): IBinder {
            current?.takeIf { it.isBinderAlive }?.let { return it }
            val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(WAIT_SECONDS)
            while (System.nanoTime() < deadline) {
                val candidate = binders.poll(100, TimeUnit.MILLISECONDS) ?: continue
                if (!candidate.isBinderAlive) continue
                assertNull("the fake host lives in another process", candidate.queryLocalInterface(IDebugHostBroker.DESCRIPTOR))
                current = candidate
                return candidate
            }
            throw AssertionError("the fake host did not bind within $WAIT_SECONDS s")
        }

        fun kill() {
            val data = Parcel.obtain()
            try {
                binder().transact(FakeHostBrokerService.TRANSACTION_DIE, data, null, IBinder.FLAG_ONEWAY)
            } finally {
                data.recycle()
            }
        }

        override fun onServiceConnected(name: ComponentName, service: IBinder) {
            binders.add(service)
        }

        override fun onServiceDisconnected(name: ComponentName) = Unit

    }

    private class RecordingForeground : ForegroundHost {

        val entered = AtomicInteger()

        @Volatile
        var warning: String? = null

        override fun enter(): String? {
            entered.incrementAndGet()
            return warning
        }

    }

    private class LocalBroker(private val info: () -> Bundle = { brokerInfo() }) : IDebugHostBroker.Stub() {

        override fun getBrokerInfo(): Bundle = info()

        override fun dispatch(request: Bundle?, callback: IDebugHostCallback?) = Unit

        override fun subscribe(sink: IDebugHostEventSink?) = Unit

        override fun destroy(reason: Bundle?) {
            fail("the plugin never destroys the broker")
        }

    }

    private class RecordingCallback : IDebugAdapterCallback.Stub() {

        val statuses = LinkedBlockingQueue<Bundle>()

        val events = LinkedBlockingQueue<Bundle>()

        val frames = LinkedBlockingQueue<Bundle>()

        override fun onStatus(status: Bundle?) {
            status?.let(statuses::add)
        }

        override fun onEvent(event: Bundle?) {
            event?.let(events::add)
        }

        override fun onTunnelFrame(frame: Bundle?) {
            frame?.let(frames::add)
        }

        fun next(): Bundle = requireNotNull(statuses.poll(WAIT_SECONDS, TimeUnit.SECONDS)) { "no status within $WAIT_SECONDS s" }

        fun nextFrame(): Bundle = requireNotNull(frames.poll(WAIT_SECONDS, TimeUnit.SECONDS)) { "no tunnel frame within $WAIT_SECONDS s" }

        /**
         * The next status must be [state]; every status is a full snapshot. zh-CN: 下一个状态必须是 [state]; 每个状态都是完整快照.
         */
        fun expect(state: String): Bundle {
            val status = next()
            assertEquals(state, status.getString(DebugAdapterContract.KEY_STATUS_STATE))
            assertTrue(status.containsKey(DebugAdapterContract.KEY_STATUS_DAP_PORT))
            assertTrue(status.containsKey(DebugAdapterContract.KEY_STATUS_HOST_AVAILABLE))
            return status
        }

        /**
         * A fresh start: `starting`, then the `running` snapshot it returns. zh-CN: 一次全新的启动: 先 `starting`, 再返回 `running` 快照.
         */
        fun expectStarted(): Bundle {
            expect(DebugAdapterContract.STATE_STARTING)
            return expect(DebugAdapterContract.STATE_RUNNING)
        }

        fun expectMatching(what: String, predicate: (Bundle) -> Boolean): Bundle {
            val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(WAIT_SECONDS)
            while (System.nanoTime() < deadline) {
                val status = statuses.poll(100, TimeUnit.MILLISECONDS) ?: continue
                if (predicate(status)) return status
            }
            throw AssertionError("no status with $what within $WAIT_SECONDS s")
        }

        fun expectSilence() {
            assertNull("no further status", statuses.poll(SILENCE_MS, TimeUnit.MILLISECONDS))
        }

    }

    private companion object {

        const val WAIT_SECONDS = 10L

        const val SILENCE_MS = 300L

        fun brokerInfo(): Bundle = Bundle().apply {
            putInt(DebugAdapterContract.KEY_CONTRACT_VERSION, DebugAdapterContract.CONTRACT_VERSION)
            putString(DebugAdapterContract.KEY_BROKER_ID, "local-broker")
            putLong(DebugAdapterContract.KEY_BROKER_HOST_VERSION_CODE, 6641L)
        }

        fun freePort(except: Int = -1): Int {
            while (true) {
                val port = ServerSocket(0, 1, InetAddress.getByName("127.0.0.1")).use { it.localPort }
                if (port != except) return port
            }
        }

        fun canConnect(port: Int): Boolean = try {
            Socket().use { it.connect(InetSocketAddress(InetAddress.getByName("127.0.0.1"), port), 1_000) }
            true
        } catch (_: IOException) {
            false
        }

        /**
         * The thread blocked in accept may hold the old listening socket for a moment after the restart, so a slow
         * emulator can still take a connection then (CI API 33, Q243): poll until the port refuses, for up to [timeoutMs].
         * zh-CN: 重启后, 阻塞在 accept 的线程可能还短暂持有旧的监听套接字, 慢的模拟器上这时仍能连上 (CI API 33, Q243):
         * 限时轮询, 直到端口拒绝连接.
         */
        fun closesWithin(port: Int, timeoutMs: Long = 5_000): Boolean {
            val deadline = System.currentTimeMillis() + timeoutMs
            while (canConnect(port)) {
                if (System.currentTimeMillis() > deadline) return false
                Thread.sleep(50)
            }
            return true
        }

    }

}

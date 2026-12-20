package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import android.os.Bundle
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.debugsupport.ScriptedHostBroker
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.DapEndpoint
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.EndpointListener
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.HostBroker
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.ServerConfig
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.SessionSnapshot
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract as C
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.net.InetAddress
import java.net.ServerSocket
import java.util.concurrent.atomic.AtomicInteger

/**
 * What the plugin's screens and pause notices learn about a debug session (roadmap P4.1 / P4.3, decisions T145 and
 * T149), against the scripted host: the client, the transport and the script of a session; a stop records the thread
 * with the file and line of its top frame; "Continue" from the phone continues the thread and the editor sees
 * `continued`; a paused UI thread carries the moment it continues by itself and is cleared when it does.
 * zh-CN: 插件界面与暂停通知能得知的调试会话信息 (路线图 P4.1 / P4.3, 决策 T145 与 T149), 使用脚本化宿主: 会话的客户端, 通道与脚本; 停下时记录线程
 * 及其顶层帧的文件与行; 手机上的 "继续" 让线程继续, 编辑器收到 `continued`; 暂停的界面线程带有自动继续的时刻, 自动继续后清除.
 */
@RunWith(AndroidJUnit4::class)
class DapPauseSnapshotTest {

    private val brokers = mutableListOf<ScriptedHostBroker>()

    private val endpoints = mutableListOf<DapEndpoint>()

    private val clients = mutableListOf<TestDapClient>()

    private val changes = AtomicInteger()

    private val listener = object : EndpointListener {
        override fun onSessionCountChanged(count: Int) = Unit
        override fun onAdapterEvent(event: Bundle) = Unit
        override fun onSessionsChanged() {
            changes.incrementAndGet()
        }
    }

    @After
    fun tearDown() {
        clients.forEach { it.close() }
        endpoints.forEach { it.close() }
        brokers.forEach { it.shutdown() }
    }

    @Test
    fun aStopIsRecordedWithItsLocationAndContinuedFromThePhone() = continuedFromThePhone(lateAnswerMs = 0L)

    /**
     * Q232 A (T309): the host's `continued` of the phone's Continue arrives before the answer (here the answer is held
     * back): the client gets that event, still only once.
     * zh-CN: Q232 A (T309): 手机 "继续" 对应的宿主 `continued` 先于应答到达 (这里有意推迟应答): 客户端收到该事件, 仍然只有一次.
     */
    @Test
    fun theContinueOfThePhoneReachesTheClientOnceWhenItsAnswerIsLate() = continuedFromThePhone(lateAnswerMs = 300L)

    /**
     * The phone's Continue is not the client's request, so the client gets exactly one `continued` (Q232 A, T309): sent at
     * the answer when the host's event comes later (the scripted host answers first), or the host's event when the answer
     * is late.
     * zh-CN: 手机的 "继续" 不是客户端的请求, 所以客户端恰好收到一个 `continued` (Q232 A, T309): 宿主事件较晚时在应答时发出 (脚本化宿主先应答),
     * 应答较晚时就是宿主事件.
     */
    private fun continuedFromThePhone(lateAnswerMs: Long) {
        val scripted = ScriptedHostBroker()
        scripted.answerLate(C.METHOD_THREAD_CONTINUE, lateAnswerMs)
        val endpoint = openEndpoint(scripted)
        val client = connect(endpoint.dapPort)
        val idle = awaitSession(endpoint) { it.phase == SessionSnapshot.PHASE_IDLE }
        assertEquals(SessionSnapshot.TRANSPORT_LOOPBACK, idle.transport)
        assertEquals("3-Probe instrumented test", idle.clientName)

        client.start("launch", json("program" to DEMO_PATH)) {
            ok("setBreakpoints", json("source" to json("path" to DEMO_PATH, "name" to "demo.js"), "breakpoints" to listOf(json("line" to 9))))
        }
        val stop = client.awaitEvent("stopped").obj("body")!!
        val threadId = stop.int("threadId")!!
        val paused = awaitSession(endpoint) { session -> session.pauses.any { it.line != null } }
        assertEquals(SessionSnapshot.PHASE_DEBUGGING, paused.phase)
        assertEquals("demo.js", paused.scriptName)
        assertEquals(C.ENGINE_RHINO, paused.engine)
        val pause = paused.pauses.single()
        assertEquals(threadId, pause.threadId)
        assertEquals("breakpoint", pause.reason)
        assertEquals("demo.js", pause.sourceName)
        assertEquals(9, pause.line)
        assertEquals(false, pause.uiThread)
        assertTrue("every change is announced", changes.get() > 0)

        endpoint.continueThread(paused.id, threadId)
        assertEquals(threadId, client.awaitEvent("continued").obj("body")!!.int("threadId"))
        assertNotNull(scripted.awaitCall(C.METHOD_THREAD_CONTINUE))
        awaitSession(endpoint) { it.pauses.isEmpty() }
        assertEquals(0, client.awaitEvent("exited").obj("body")!!.int("exitCode"))
        client.awaitEvent("terminated")
        assertEquals("one continued: ${client.eventNames()}", 1, client.eventNames().count { it == "continued" })
    }

    @Test
    fun aPausedUiThreadCarriesItsDeadlineUntilItContinuesByItself() {
        val endpoint = openEndpoint(ScriptedHostBroker())
        val client = connect(endpoint.dapPort)
        client.start("launch", json("program" to "${ScriptedHostBroker.SCRIPTS_DIR}/${ScriptedHostBroker.UI_LOOP_NAME}", "uiThreadPauseTimeoutMs" to 1500))
        val threadId = client.awaitEvent("thread").obj("body")!!.int("threadId")!!
        val before = System.currentTimeMillis()
        assertEquals(true, client.call("pause", json("threadId" to threadId)).boolean("success"))
        client.awaitEvent("stopped")
        val pause = awaitSession(endpoint) { it.pauses.isNotEmpty() }.pauses.single()
        assertEquals(true, pause.uiThread)
        val deadline = assertNotNull(pause.autoContinueAt)
        assertTrue("the deadline lies within the timeout: ${deadline - before}", deadline - before in 1..2_500)

        client.awaitEvent("continued", timeoutMs = 5_000L)
        awaitSession(endpoint) { it.pauses.isEmpty() }
        assertEquals(true, client.call("terminate").boolean("success"))
    }

    @Test
    fun anEndedSessionLeavesTheList() {
        val endpoint = openEndpoint(ScriptedHostBroker())
        val client = connect(endpoint.dapPort)
        awaitSession(endpoint) { it.phase == SessionSnapshot.PHASE_IDLE }
        client.call("disconnect")
        val deadline = System.nanoTime() + WAIT_NANOS
        while (endpoint.sessionSnapshots().isNotEmpty() && System.nanoTime() < deadline) Thread.sleep(50)
        assertEquals(emptyList<SessionSnapshot>(), endpoint.sessionSnapshots())
    }

    private fun openEndpoint(scripted: ScriptedHostBroker): DapEndpoint {
        brokers += scripted
        val endpoint = DapServerEndpoint.factory(LIMITS, AdapterSupport.CURRENT)
            .open(ServerConfig(dapPort = freePort(), relayPort = freePort()), HostBroker.connect(scripted), listener)
        endpoints += endpoint
        return endpoint
    }

    private fun connect(port: Int): TestDapClient = TestDapClient(port).also { client ->
        clients += client
        assertEquals(true, client.initialize(supportsVariableType = true).boolean("success"))
    }

    private fun TestDapClient.start(command: String, arguments: JsonObject, configure: TestDapClient.() -> Unit = {}) {
        ok(command, arguments)
        awaitEvent("initialized")
        configure()
        ok("setExceptionBreakpoints", json("filters" to emptyList<String>()))
        ok("configurationDone")
    }

    private fun TestDapClient.ok(command: String, arguments: JsonObject? = null): JsonObject {
        val response = call(command, arguments)
        assertEquals("$command answered ${response.string("message")}", true, response.boolean("success"))
        return response.obj("body") ?: JsonObject(emptyMap())
    }

    private fun awaitSession(endpoint: DapEndpoint, accept: (SessionSnapshot) -> Boolean): SessionSnapshot {
        val deadline = System.nanoTime() + WAIT_NANOS
        while (System.nanoTime() < deadline) {
            endpoint.sessionSnapshots().singleOrNull()?.takeIf(accept)?.let { return it }
            Thread.sleep(25)
        }
        throw AssertionError("no matching session, last: ${endpoint.sessionSnapshots()}")
    }

    private fun <T> assertNotNull(value: T?): T {
        assertNotNull(null, value)
        return value!!
    }

    private companion object {

        const val WAIT_NANOS = 5_000_000_000L

        const val DEMO_PATH = "${ScriptedHostBroker.SCRIPTS_DIR}/${ScriptedHostBroker.DEMO_NAME}"

        val LIMITS = DapServerLimits(
            handshakeTimeoutMs = 10_000,
            writeStallTimeoutMs = 10_000,
            terminateGraceMs = 5_000,
            rejectReadTimeoutMs = 2_000,
            sweepIntervalMs = 100,
            lingerMs = 500,
        )

        fun freePort(): Int = ServerSocket(0, 1, InetAddress.getByName("127.0.0.1")).use { it.localPort }

        fun json(vararg pairs: Pair<String, Any?>): JsonObject =
            JsonObject(pairs.filter { it.second != null }.associate { (key, value) -> key to element(value) })

        fun element(value: Any?): JsonElement = when (value) {
            null -> JsonNull
            is JsonElement -> value
            is String -> JsonPrimitive(value)
            is Number -> JsonPrimitive(value)
            is Boolean -> JsonPrimitive(value)
            is List<*> -> JsonArray(value.map(::element))
            else -> throw IllegalArgumentException("unsupported JSON value ${value.javaClass.name}")
        }

    }

}

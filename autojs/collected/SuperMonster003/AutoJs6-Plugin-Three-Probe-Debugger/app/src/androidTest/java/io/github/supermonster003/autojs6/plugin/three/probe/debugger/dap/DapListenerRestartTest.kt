package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import android.os.Bundle
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.debugsupport.ScriptedHostBroker
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.DapEndpoint
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.EndpointListener
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.HostBroker
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.ServerConfig
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.net.InetAddress
import java.net.ServerSocket

/**
 * A listener restarted for new settings keeps the debug events of its sessions (roadmap P7.1). The restart opens the
 * new endpoint on the same host broker while the old endpoint closes its channel later (at once without sessions, or
 * after the linger time), and the broker holds one sink that `subscribe(null)` clears whoever subscribed it. Before the
 * fix the old channel's late unsubscribe cleared the new channel's sink, so every session after a restart stalled after
 * `initialized` (XQ-AT72 rarely, OnePlus OPD2413 and Xiaomi Pad 23046RP50C on API 35 nearly always, 2026-11-16).
 * zh-CN: 为新设置而重启的监听保留其会话的调试事件 (路线图 P7.1). 重启在同一个宿主代理上打开新端点, 旧端点稍后才关闭其通道 (没有会话时立即, 否则在
 * 驻留时间之后), 而代理只持有一个接收端, `subscribe(null)` 不论是谁订阅的都会清除. 修复之前旧通道迟到的取消订阅清除了新通道的接收端, 重启之后的每个
 * 会话都停在 `initialized` 之后 (XQ-AT72 偶发, API 35 的 OnePlus OPD2413 与小米平板 23046RP50C 几乎必现, 2026-11-16).
 */
@RunWith(AndroidJUnit4::class)
class DapListenerRestartTest {

    private val brokers = mutableListOf<ScriptedHostBroker>()

    private val endpoints = mutableListOf<DapEndpoint>()

    private val clients = mutableListOf<TestDapClient>()

    private val listener = object : EndpointListener {
        override fun onSessionCountChanged(count: Int) = Unit
        override fun onAdapterEvent(event: Bundle) = Unit
    }

    @After
    fun tearDown() {
        clients.forEach { it.close() }
        endpoints.forEach { it.close() }
        brokers.forEach { it.shutdown() }
    }

    @Test
    fun aSessionOnTheRestartedListenerStillGetsItsEvents() {
        val scripted = ScriptedHostBroker().also { brokers += it }
        val host = HostBroker.connect(scripted)
        val old = open(host)
        val restarted = open(host)
        old.close()
        // Past the linger time and a few sweeps, so the old channel has surely closed. zh-CN: 超过驻留时间与几次巡检, 旧通道必已关闭.
        Thread.sleep(LIMITS.lingerMs + LIMITS.sweepIntervalMs * 5)
        assertTrue("the restarted listener's sink is still subscribed", scripted.hasSink)

        val client = connect(restarted.dapPort)
        client.ok("launch", json("program" to DEMO_PATH))
        client.awaitEvent("initialized")
        client.ok("setBreakpoints", json("source" to json("path" to DEMO_PATH, "name" to "demo.js"), "breakpoints" to listOf(json("line" to 9))))
        client.ok("setExceptionBreakpoints", json("filters" to emptyList<String>()))
        client.ok("configurationDone")
        val threadId = client.awaitEvent("stopped").obj("body")!!.int("threadId")!!
        client.ok("continue", json("threadId" to threadId))
        assertEquals(0, client.awaitEvent("exited").obj("body")!!.int("exitCode"))
    }

    @Test
    fun aListenerThatStopsForGoodStillUnsubscribes() {
        val scripted = ScriptedHostBroker().also { brokers += it }
        val endpoint = open(HostBroker.connect(scripted))
        assertTrue(scripted.hasSink)
        endpoint.close()
        Thread.sleep(LIMITS.lingerMs + LIMITS.sweepIntervalMs * 5)
        assertFalse("nothing followed it, so its sink is gone", scripted.hasSink)
    }

    private fun open(host: HostBroker): DapEndpoint =
        DapServerEndpoint.factory(LIMITS, AdapterSupport.CURRENT)
            .open(ServerConfig(dapPort = freePort(), relayPort = freePort()), host, listener)
            .also { endpoints += it }

    private fun connect(port: Int): TestDapClient = TestDapClient(port).also { client ->
        clients += client
        assertEquals(true, client.initialize(supportsVariableType = true).boolean("success"))
    }

    private fun TestDapClient.ok(command: String, arguments: JsonObject? = null): JsonObject {
        val response = call(command, arguments)
        assertEquals("$command answered ${response.string("message")}", true, response.boolean("success"))
        return response.obj("body") ?: JsonObject(emptyMap())
    }

    private companion object {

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

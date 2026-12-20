package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import android.os.Bundle
import android.util.Base64
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.debugsupport.FakeNodeInspector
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
import kotlinx.serialization.json.jsonObject
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract as C
import org.autojs.plugin.debug.adapter.api.DebugAdapterFields as F
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.ByteArrayOutputStream
import java.io.Closeable
import java.io.DataInputStream
import java.io.EOFException
import java.io.IOException
import java.io.InputStream
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketTimeoutException
import java.security.MessageDigest
import java.util.Collections
import kotlin.random.Random

/**
 * Roadmap P3.7: Node.js launches through the Inspector relay, end to end over real sockets against the scripted host
 * broker and its fake Inspector (decision T115, Q68 = A, Q69 = A). The device check with the real host and the Node.js
 * runtime plugin is `tools/e2e/check_p37_node_relay.py`.
 * zh-CN: 路线图 P3.7: 经 Inspector 中继启动 Node.js 脚本, 经真实套接字对可编程假宿主代理及其假 Inspector 做端到端验证 (决策 T115,
 * Q68 = A, Q69 = A). 对真实宿主与 Node.js 运行时插件的设备检查见 `tools/e2e/check_p37_node_relay.py`.
 */
@RunWith(AndroidJUnit4::class)
class NodeInspectorRelayTest {

    private val brokers = mutableListOf<ScriptedHostBroker>()

    private val endpoints = mutableListOf<DapEndpoint>()

    private val closeables = mutableListOf<Closeable>()

    private val adapterEvents: MutableList<Bundle> = Collections.synchronizedList(ArrayList())

    private val listener = object : EndpointListener {
        override fun onSessionCountChanged(count: Int) = Unit
        override fun onAdapterEvent(event: Bundle) {
            adapterEvents += event
        }
    }

    @After
    fun tearDown() {
        closeables.forEach { runCatching { it.close() } }
        endpoints.forEach { it.close() }
        brokers.forEach { it.shutdown() }
    }

    @Test
    fun launchPausesOnTheFirstLineThroughTheRelay() {
        val scripted = ScriptedHostBroker()
        val endpoint = openEndpoint(scripted)
        val client = connect(endpoint.dapPort)
        client.ok("launch", json("program" to NODE_PATH))
        val announced = client.awaitEvent(NODE_EVENT).body()
        assertEquals(C.PROTOCOL_CDP, announced.string("protocol"))
        assertEquals("127.0.0.1", announced.string("host"))
        assertEquals(endpoint.relayPort, announced.int("port"))
        val targetId = announced.string("targetId")!!
        assertTrue(targetId, targetId.startsWith("${C.ENGINE_NODE}:"))
        assertEquals(NODE_NAME, announced.string("name"))
        assertEquals("exec-${targetId.substringAfter(':')}", announced.string("executionId"))
        val inspector = scripted.nodeInspector(targetId)!!
        assertEquals(inspector.entryUrl, announced.string("entryUrl"))
        assertTrue(inspector.entryUrl.startsWith("file://${announced.string("remoteRoot")}/"))
        assertEquals(30_000L, announced.long("waitForFrontendTimeoutMs"))
        assertEquals("fail", announced.string("waitTimeoutAction"))
        val notice = client.output { it.string("category") == DapOut.CATEGORY_IMPORTANT }
        assertTrue(notice.toString(), notice.string("output")!!.contains("adb forward tcp:${endpoint.relayPort} tcp:${endpoint.relayPort}"))
        client.awaitEvent("initialized")
        val names = client.eventNames()
        assertTrue("$names", names.indexOf(NODE_EVENT) < names.indexOf("initialized"))
        client.ok("setExceptionBreakpoints", json("filters" to emptyList<String>()))
        client.ok("configurationDone")

        // HTTP passes through: the Inspector builds the WebSocket address from the front end's own Host header.
        // zh-CN: HTTP 原样转发: Inspector 按前端自己的 Host 头生成 WebSocket 地址.
        val list = httpGet(endpoint.relayPort, "/json/list")
        assertEquals(200, list.status)
        val entry = DapJson.parseToJsonElement(list.body).let { it as JsonArray }.single().jsonObject
        assertEquals("ws://127.0.0.1:${endpoint.relayPort}/${inspector.id}", entry.string("webSocketDebuggerUrl"))
        assertEquals(1, inspector.httpRequests.get())

        val socket = WebSocketClient.open(endpoint.relayPort, "/${inspector.id}").also { closeables += it }
        // A frame written in two pieces reaches the Inspector in one write (Q68 = A). zh-CN: 分两次写出的帧以一次写出到达 Inspector (Q68 = A).
        socket.send("""{"id":1,"method":"Runtime.enable"}""", split = true)
        socket.send("""{"id":2,"method":"Debugger.enable"}""", split = true)
        socket.send("""{"id":3,"method":"Runtime.runIfWaitingForDebugger"}""")
        val paused = socket.awaitMessage { it.string("method") == "Debugger.paused" }
        val frame = paused.obj("params")!!.array("callFrames")!!.first().jsonObject
        assertEquals(0, frame.obj("location")!!.int("lineNumber"))
        assertEquals(inspector.entryUrl, frame.string("url"))
        assertEquals(1, inspector.frontends.get())
        assertEquals(0, inspector.splitFrames.get())
        assertEquals(listOf("Runtime.enable", "Debugger.enable", "Runtime.runIfWaitingForDebugger"), inspector.methods.toList())
        assertAttached(client)

        // The relay disconnects after the default context ends, not after the other one (Q69 = A).
        // zh-CN: 中继在默认上下文结束后断开, 另一个上下文结束时不断开 (Q69 = A).
        resumeToTheEnd(socket)
        client.awaitExit(0)
        assertNoRoute(endpoint.relayPort)
    }

    /**
     * Roadmap Q238: an upgrade on the connection of earlier requests is a front end like the one of
     * [launchPausesOnTheFirstLineThroughTheRelay], which opens a connection of its own.
     * zh-CN: 路线图 Q238: 先前请求所在连接上的升级, 与 [launchPausesOnTheFirstLineThroughTheRelay] 中另开连接的前端一样.
     */
    @Test
    fun anUpgradeOnAKeptConnectionIsAFrontEnd() {
        val scripted = ScriptedHostBroker()
        val endpoint = openEndpoint(scripted)
        val client = connect(endpoint.dapPort)
        val inspector = launchNode(client, scripted)
        val kept = KeptConnection(endpoint.relayPort).also { closeables += it }
        assertTrue(kept.get("/json/version").body.contains("Browser"))
        val entry = (DapJson.parseToJsonElement(kept.get("/json/list").body) as JsonArray).single().jsonObject
        assertEquals("ws://127.0.0.1:${endpoint.relayPort}/${inspector.id}", entry.string("webSocketDebuggerUrl"))
        assertEquals(2, inspector.httpRequests.get())
        assertEquals(0, inspector.frontends.get())

        val handshake = Handshake(endpoint.relayPort, "/${inspector.id}")
        // The head arrives in pieces. zh-CN: 请求头分几次到达.
        kept.send(handshake.request.take(5), handshake.request.drop(5).dropLast(2), handshake.request.takeLast(2))
        val socket = handshake.complete(kept.socket).also { closeables += it }
        socket.send("""{"id":1,"method":"Runtime.enable"}""", split = true)
        socket.send("""{"id":2,"method":"Debugger.enable"}""", split = true)
        socket.send("""{"id":3,"method":"Runtime.runIfWaitingForDebugger"}""")
        val paused = socket.awaitMessage { it.string("method") == "Debugger.paused" }
        assertEquals(inspector.entryUrl, paused.obj("params")!!.array("callFrames")!!.first().jsonObject.string("url"))
        assertAttached(client)
        assertEquals(1, inspector.frontends.get())
        assertEquals("one write per frame (Q68 = A)", 0, inspector.splitFrames.get())
        resumeToTheEnd(socket)
        client.awaitExit(0)
        assertNoRoute(endpoint.relayPort)
    }

    /**
     * Roadmap Q238: requests read at once, with bodies that look like an upgrade, are answered in order before the real one.
     * zh-CN: 路线图 Q238: 一次读到的多个请求 (正文看起来像升级请求) 按顺序应答之后, 才轮到真正的升级请求.
     */
    @Test
    fun requestsReadTogetherAreAnsweredBeforeTheUpgrade() {
        val scripted = ScriptedHostBroker()
        val endpoint = openEndpoint(scripted)
        val client = connect(endpoint.dapPort)
        val inspector = launchNode(client, scripted)
        inspector.httpAnswerMs = 200
        val kept = KeptConnection(endpoint.relayPort).also { closeables += it }
        val handshake = Handshake(endpoint.relayPort, "/${inspector.id}")
        val decoy = handshake.request
        val chunks = "${decoy.length.toString(16)}$CRLF$decoy${CRLF}0$CRLF$CRLF"
        kept.send(
            kept.request("/json/version", "Content-Length: ${decoy.length}") + decoy +
                kept.request("/json/list", "Transfer-Encoding: chunked") + chunks + CRLF + kept.request("/json/version") + handshake.request,
        )
        for (expected in listOf("Browser", inspector.id, "Browser")) {
            val answer = kept.answer()
            assertEquals(200, answer.status)
            assertTrue(answer.body, answer.body.contains(expected))
        }
        val socket = handshake.complete(kept.socket).also { closeables += it }
        assertEquals(listOf(decoy, chunks, ""), inspector.httpBodies.toList())
        assertAttached(client)
        assertEquals(1, inspector.frontends.get())
        socket.send("""{"id":1,"method":"Runtime.enable"}""")
        socket.awaitMessage { it.long("id") == 1L }
        client.ok("disconnect")
        assertTrue(client.awaitEnd())
        assertTrue("the front end is disconnected", socket.awaitEnd())
        assertNoRoute(endpoint.relayPort)
    }

    /**
     * Roadmap Q238: what is no WebSocket upgrade goes through as before: the relay answers byte for byte what the Inspector
     * answers itself.
     * zh-CN: 路线图 Q238: 不是 WebSocket 升级的请求照旧透传: 中继的应答与 Inspector 自己的应答逐字节相同.
     */
    @Test
    fun plainHttpOnAKeptConnectionIsUnchanged() {
        val scripted = ScriptedHostBroker()
        val endpoint = openEndpoint(scripted)
        val client = connect(endpoint.dapPort)
        val inspector = launchNode(client, scripted)
        fun both(body: (KeptConnection) -> List<Any>) {
            val answers = listOf(endpoint.relayPort, inspector.port).map { port ->
                KeptConnection(port, authority = "127.0.0.1:${endpoint.relayPort}").use(body)
            }
            assertEquals(answers[1], answers[0])
            assertTrue("${answers[0]}", answers[0].isNotEmpty())
        }
        both { kept ->
            val first = kept.request("/json/list")
            kept.send(first.take(9), first.drop(9))
            val answers = mutableListOf<Any>(kept.answer().text)
            answers += kept.get("/json/version").text
            kept.send(CRLF + kept.request("/json", "Content-Length: 5") + "hello")
            answers += kept.answer().text
            // The Inspector ends a connection with 400. zh-CN: Inspector 以 400 结束连接.
            kept.send(kept.request("/json/list", "Content-Length: 5", method = "POST") + "hello")
            answers + kept.rest()
        }
        both { kept -> listOf(kept.get("/json/list").text, kept.get("/nowhere").text) }
        both { kept -> listOf(kept.get("/json/list").text, kept.apply { send(Handshake(endpoint.relayPort, "/nobody").request) }.rest()) }
        // Another protocol is asked for: the rest of the connection is not read any more. zh-CN: 请求换成别的协议: 该连接余下的部分不再解析.
        both { kept ->
            kept.send(kept.request("/json/list", "Connection: Upgrade", "Upgrade: h2c"))
            listOf(kept.answer().text, kept.get("/json/version").text)
        }
        assertEquals(0, inspector.frontends.get())
        // The answer comes after every event sent before it. zh-CN: 应答排在此前发出的全部事件之后.
        client.ok("threads")
        val outputs = client.events.mapNotNull { it.body().string("output") }
        assertFalse("$outputs", outputs.any { it.trimEnd() == DapTexts.FRONTEND_ATTACHED })
        client.ok("disconnect")
        assertTrue(client.awaitEnd())
    }

    /**
     * Roadmap Q238: the upgrade goes to the script it names, like on a connection of its own, and leaves the script that
     * answered the plain HTTP.
     * zh-CN: 路线图 Q238: 升级请求到达它所指的脚本, 与另开连接时相同, 并离开应答普通 HTTP 的脚本.
     */
    @Test
    fun anUpgradeOnAKeptConnectionFindsTheScriptItNames() {
        val scripted = ScriptedHostBroker()
        val endpoint = openEndpoint(scripted)
        val oldest = connect(endpoint.dapPort)
        val oldestInspector = launchNode(oldest, scripted)
        val named = connect(endpoint.dapPort)
        val namedInspector = launchNode(named, scripted)
        val kept = KeptConnection(endpoint.relayPort).also { closeables += it }
        assertTrue("plain HTTP goes to the oldest waiting script", kept.get("/json/list").body.contains(oldestInspector.id))
        val handshake = Handshake(endpoint.relayPort, "/${namedInspector.id}")
        kept.send(handshake.request)
        val socket = handshake.complete(kept.socket).also { closeables += it }
        assertAttached(named)
        assertEquals(1, namedInspector.frontends.get())
        assertEquals(0, oldestInspector.frontends.get())
        oldest.ok("disconnect")
        assertTrue(oldest.awaitEnd())
        socket.send("""{"id":1,"method":"Runtime.enable"}""")
        socket.awaitMessage { it.long("id") == 1L }
        named.ok("disconnect")
        assertTrue(named.awaitEnd())
        assertTrue("the front end is disconnected", socket.awaitEnd())
        assertNoRoute(endpoint.relayPort)
    }

    @Test
    fun aLaunchWithoutAFrontEndFailsAfterTheWait() {
        val scripted = ScriptedHostBroker().apply { nodeWaitForFrontendMs = 600L }
        val endpoint = openEndpoint(scripted)
        val client = connect(endpoint.dapPort)
        client.ok("launch", json("program" to DEMO_PATH, "engine" to C.ENGINE_NODE))
        assertEquals(600L, client.awaitEvent(NODE_EVENT).body().long("waitForFrontendTimeoutMs"))
        assertTrue(client.output { it.string("category") == DapOut.CATEGORY_IMPORTANT }.string("output")!!.contains("within 1 s"))
        val error = client.output { it.string("category") == C.OUTPUT_CATEGORY_STDERR }
        assertTrue(error.toString(), error.string("output")!!.contains("waiting for a debugger"))
        client.awaitExit(1)
        assertNoRoute(endpoint.relayPort)
    }

    /** Roadmap Q235 / Q236. zh-CN: 路线图 Q235 / Q236. */
    @Test
    fun theClientSaysHowLongTheScriptWaits() {
        val wait = "waitForFrontendTimeoutMs"
        val scripted = ScriptedHostBroker()
        val endpoint = openEndpoint(scripted)
        val client = connect(endpoint.dapPort)
        client.ok("launch", json("program" to NODE_PATH, wait to 120_000))
        assertEquals(120_000L, client.awaitEvent(NODE_EVENT).body().long(wait))
        assertTrue(client.output { it.string("category") == DapOut.CATEGORY_IMPORTANT }.string("output")!!.contains("within 120 s"))
        client.ok("disconnect")

        // Longer than the runtime waits: the host's ceiling. zh-CN: 超过运行时的上限时按宿主的上限.
        val longest = connect(endpoint.dapPort)
        longest.ok("launch", json("program" to NODE_PATH, wait to 3_600_000))
        assertEquals(600_000L, longest.awaitEvent(NODE_EVENT).body().long(wait))
        longest.ok("disconnect")

        // A host from before Q236 ignores the argument: the event tells the wait that applies.
        // zh-CN: Q236 之前的宿主忽略这个参数: 事件里是实际的时长.
        scripted.nodeWaitArgument = false
        val old = connect(endpoint.dapPort)
        old.ok("launch", json("program" to NODE_PATH, wait to 120_000))
        assertEquals(30_000L, old.awaitEvent(NODE_EVENT).body().long(wait))
        assertTrue(old.output { it.string("category") == DapOut.CATEGORY_IMPORTANT }.string("output")!!.contains("within 30 s"))
        old.ok("disconnect")
    }

    @Test
    fun nodeLaunchesNeedTheHostFeature() {
        val scripted = ScriptedHostBroker(features = ScriptedHostBroker.DEFAULT_FEATURES - C.FEATURE_NODE_LAUNCH)
        val client = connect(openEndpoint(scripted).dapPort)
        // An explicit engine is refused by the adapter. zh-CN: 明确指定引擎时由适配器拒绝.
        client.refused("launch", json("program" to DEMO_PATH, "engine" to C.ENGINE_NODE), C.DEBUG_ERROR_ENGINE_UNAVAILABLE, ID_ENGINE_UNAVAILABLE)
            .also { assertEquals(DapTexts.NODE_LAUNCH_UNAVAILABLE.text, it.string("format")) }
        assertTrue(scripted.calls(C.METHOD_TARGET_LAUNCH).isEmpty())
        // With engine auto the host decides from the file name and refuses. zh-CN: 引擎为 auto 时由宿主按文件名判断并拒绝.
        client.refused("launch", json("program" to NODE_PATH), C.DEBUG_ERROR_ENGINE_UNAVAILABLE, ID_ENGINE_UNAVAILABLE)
        assertFalse(client.eventNames().contains(NODE_EVENT))
        client.ok("launch", json("program" to DEMO_PATH))
        client.awaitEvent("initialized")
    }

    @Test
    fun disconnectEndsTheScriptAndTheFrontEnd() {
        val scripted = ScriptedHostBroker()
        val endpoint = openEndpoint(scripted)
        val client = connect(endpoint.dapPort)
        val inspector = launchNode(client, scripted)
        val socket = WebSocketClient.open(endpoint.relayPort, "/${inspector.id}").also { closeables += it }
        socket.send("""{"id":1,"method":"Runtime.enable"}""")
        socket.awaitMessage { it.long("id") == 1L }
        client.ok("disconnect")
        assertTrue("disconnect ends the DAP connection", client.awaitEnd())
        // A launch ends its targets on disconnect. zh-CN: launch 会话在 disconnect 时结束其目标.
        assertTrue(scripted.calls(C.METHOD_TARGET_DETACH).any { it.arguments.boolean(F.TERMINATE_DEBUGGEE) == true })
        assertTrue("the front end is disconnected", socket.awaitEnd())
        assertNoRoute(endpoint.relayPort)
    }

    @Test
    fun restartAnnouncesTheNewInspector() {
        val scripted = ScriptedHostBroker()
        val endpoint = openEndpoint(scripted)
        val client = connect(endpoint.dapPort)
        val first = launchNode(client, scripted)
        client.ok("restart")
        val announced = client.awaitEvent(NODE_EVENT).body()
        val second = scripted.nodeInspector(announced.string("targetId")!!)!!
        assertNotEquals(first.id, second.id)
        assertEquals(endpoint.relayPort, announced.int("port"))
        val list = httpGet(endpoint.relayPort, "/json/list")
        assertEquals(200, list.status)
        assertEquals(listOf(second.id), (DapJson.parseToJsonElement(list.body) as JsonArray).map { it.jsonObject.string("id") })
        client.ok("disconnect")
        assertTrue(client.awaitEnd())
    }

    @Test
    fun aTakenRelayPortKeepsRhinoWorking() {
        ServerSocket(0, 1, LOOPBACK).use { taken ->
            val scripted = ScriptedHostBroker()
            val endpoint = openEndpoint(scripted, taken.localPort)
            assertEquals(0, endpoint.relayPort)
            val warning = synchronized(adapterEvents) { adapterEvents.toList() }.single { it.getString(C.KEY_EVENT_TYPE) == C.EVENT_WARNING }
            assertTrue(warning.getString(C.KEY_EVENT_TEXT).orEmpty(), warning.getString(C.KEY_EVENT_TEXT).orEmpty().contains("port ${taken.localPort}"))
            val client = connect(endpoint.dapPort)
            client.refused("launch", json("program" to NODE_PATH), C.DEBUG_ERROR_LAUNCH_FAILED, ID_LAUNCH_FAILED)
                .also { assertEquals(DapTexts.relayUnavailable(), it.string("format")) }
            // The adapter stops the Node.js target the host started. zh-CN: 适配器停掉宿主已启动的 Node.js 目标.
            assertTrue(scripted.awaitCall(C.METHOD_TARGET_TERMINATE)!!.arguments.string(F.TARGET_ID)!!.startsWith("${C.ENGINE_NODE}:"))
            client.ok("launch", json("program" to DEMO_PATH))
            client.awaitEvent("initialized")
            client.ok("configurationDone")
            client.awaitExit(0)
        }
    }

    // Helpers. zh-CN: 辅助函数.

    private fun openEndpoint(scripted: ScriptedHostBroker, relayPort: Int = freePort()): DapEndpoint {
        brokers += scripted
        val endpoint = DapServerEndpoint.factory(LIMITS, AdapterSupport.CURRENT)
            .open(ServerConfig(dapPort = freePort(relayPort), relayPort = relayPort), HostBroker.connect(scripted), listener)
        endpoints += endpoint
        return endpoint
    }

    private fun connect(port: Int): TestDapClient = TestDapClient(port).also { client ->
        closeables += client
        assertEquals(true, client.initialize(supportsVariableType = true).boolean("success"))
    }

    /** Launches the Node.js demo and configures it; returns its fake Inspector. zh-CN: 启动 Node.js 示例并完成配置; 返回它的假 Inspector. */
    private fun launchNode(client: TestDapClient, scripted: ScriptedHostBroker): FakeNodeInspector {
        client.ok("launch", json("program" to NODE_PATH))
        val targetId = client.awaitEvent(NODE_EVENT).body().string("targetId")!!
        client.awaitEvent("initialized")
        client.ok("configurationDone")
        return scripted.nodeInspector(targetId) ?: throw AssertionError("no fake Inspector for $targetId")
    }

    /** The relay answers 503 once no Node.js script waits (the route closes with the target). zh-CN: 没有等待中的 Node.js 脚本后中继回复 503 (路由随目标关闭). */
    private fun assertNoRoute(relayPort: Int) {
        val deadline = System.currentTimeMillis() + 5_000
        while (true) {
            val answer = httpGet(relayPort, "/json/list")
            if (answer.status == 503) {
                assertTrue(answer.body, answer.body.contains(DapTexts.RELAY_NO_ROUTE))
                return
            }
            if (System.currentTimeMillis() > deadline) throw AssertionError("the relay still answers ${answer.status}")
            Thread.sleep(50)
        }
    }

    private fun assertAttached(client: TestDapClient) {
        client.findEvent("output") { it.body().string("output")?.trimEnd() == DapTexts.FRONTEND_ATTACHED }
    }

    /** Resumes the paused script; its end is the relay's (Q69 = A). zh-CN: 继续已暂停的脚本; 由中继收尾 (Q69 = A). */
    private fun resumeToTheEnd(socket: WebSocketClient) {
        socket.send("""{"id":4,"method":"Debugger.resume"}""")
        val destroyed = mutableListOf<Long>()
        var closeCode: Int? = null
        while (true) {
            val next = socket.next() ?: break
            when (next.opcode) {
                OPCODE_TEXT -> {
                    val message = DapJson.parseToJsonElement(next.text()).jsonObject
                    if (message.string("method") == "Runtime.executionContextDestroyed") destroyed += message.obj("params")!!.long("executionContextId")!!
                }
                OPCODE_CLOSE -> closeCode = next.closeCode()
            }
        }
        assertEquals(listOf(2L, 1L), destroyed)
        assertEquals(1000, closeCode)
    }

    private class HttpAnswer(val status: Int, val text: String, val body: String)

    private fun httpGet(port: Int, path: String): HttpAnswer = KeptConnection(port).use { it.get(path) }

    /**
     * A connection that stays open between requests, as clients with a connection pool keep it; an answer ends with its
     * Content-Length, without one with the connection.
     * zh-CN: 在请求之间保持打开的连接, 即带连接池的客户端的做法; 应答到 Content-Length 为止, 没有时到连接结束为止.
     */
    private class KeptConnection(port: Int, private val authority: String = "127.0.0.1:$port") : Closeable {

        val socket = Socket().apply {
            connect(InetSocketAddress(LOOPBACK, port), 2_000)
            soTimeout = 5_000
            tcpNoDelay = true
        }

        fun request(path: String, vararg headers: String, method: String = "GET"): String =
            (listOf("$method $path HTTP/1.1", "Host: $authority") + headers).joinToString(CRLF) + CRLF + CRLF

        /** Sends [pieces] with a pause between them. zh-CN: 发送 [pieces], 片段之间停顿. */
        fun send(vararg pieces: String) = pieces.forEachIndexed { index, piece ->
            if (index > 0) Thread.sleep(SPLIT_PAUSE_MS)
            socket.getOutputStream().write(piece.toByteArray(Charsets.ISO_8859_1))
        }

        fun answer(): HttpAnswer {
            val head = HttpHead.read(socket.getInputStream(), 16 * 1024) ?: throw AssertionError("no answer")
            val length = head.header("content-length")?.toInt()
            val body = if (length == null) rest() else String(ByteArray(length).also { DataInputStream(socket.getInputStream()).readFully(it) }, Charsets.UTF_8)
            return HttpAnswer(head.status ?: 0, String(head.bytes, Charsets.ISO_8859_1) + body, body)
        }

        fun get(path: String): HttpAnswer {
            send(request(path))
            return answer()
        }

        /** Everything up to the end of the connection. zh-CN: 直到连接结束的全部内容. */
        fun rest(): String = String(socket.getInputStream().readBytes(), Charsets.UTF_8)

        override fun close() {
            runCatching { socket.close() }
        }

    }

    /** The opening handshake of a WebSocket. zh-CN: WebSocket 的开始握手. */
    private class Handshake(port: Int, path: String) {

        private val key = Base64.encodeToString(Random.nextBytes(16), Base64.NO_WRAP)

        val request = "GET $path HTTP/1.1${CRLF}Host: 127.0.0.1:$port${CRLF}Upgrade: websocket${CRLF}Connection: Upgrade$CRLF" +
            "Sec-WebSocket-Key: $key${CRLF}Sec-WebSocket-Version: 13$CRLF$CRLF"

        /** Reads the answer to [request]. zh-CN: 读取对 [request] 的应答. */
        fun complete(socket: Socket): WebSocketClient {
            val head = HttpHead.read(socket.getInputStream(), 16 * 1024) ?: throw AssertionError("no upgrade answer")
            assertEquals(String(head.bytes, Charsets.ISO_8859_1), 101, head.status)
            val expected = Base64.encodeToString(
                MessageDigest.getInstance("SHA-1").digest((key + WS_GUID).toByteArray(Charsets.ISO_8859_1)), Base64.NO_WRAP,
            )
            assertEquals(expected, head.header("Sec-WebSocket-Accept"))
            return WebSocketClient(socket)
        }

    }

    private fun TestDapClient.ok(command: String, arguments: JsonObject? = null): JsonObject {
        val response = call(command, arguments)
        assertEquals("$command answered ${response.string("message")} ${response.obj("body")}", true, response.boolean("success"))
        return response.obj("body") ?: JsonObject(emptyMap())
    }

    private fun TestDapClient.refused(command: String, arguments: JsonObject?, code: String, id: Int): JsonObject {
        val response = call(command, arguments)
        assertEquals("$command should fail: ${response.obj("body")}", false, response.boolean("success"))
        assertEquals(command, code, response.string("message"))
        val error = response.obj("body")!!.obj("error")!!
        assertEquals("$command error id", id, error.int("id"))
        return error
    }

    private fun TestDapClient.output(accept: (JsonObject) -> Boolean): JsonObject =
        awaitEvent("output") { accept(it.body()) }.body()

    private fun TestDapClient.awaitExit(exitCode: Int) {
        assertEquals(exitCode, awaitEvent("exited").body().int("exitCode"))
        awaitEvent("terminated")
    }

    private fun JsonObject.body(): JsonObject = obj("body") ?: JsonObject(emptyMap())

    /**
     * A minimal WebSocket client (RFC 6455): masked text frames out, unmasked frames in.
     * zh-CN: 最小的 WebSocket 客户端 (RFC 6455): 发出带掩码的文本帧, 读入不带掩码的帧.
     */
    private class WebSocketClient(private val socket: Socket) : Closeable {

        private val input: InputStream = socket.getInputStream()

        class Frame(val opcode: Int, val payload: ByteArray) {
            fun text(): String = String(payload, Charsets.UTF_8)
            fun closeCode(): Int? = if (payload.size >= 2) ((payload[0].toInt() and 0xff) shl 8) or (payload[1].toInt() and 0xff) else null
        }

        /** Sends one text frame; [split] writes it in two pieces with a pause between them. zh-CN: 发送一个文本帧; [split] 时分两段写出, 中间停顿. */
        fun send(text: String, split: Boolean = false) {
            val payload = text.toByteArray(Charsets.UTF_8)
            require(payload.size < 126)
            val mask = Random.nextBytes(4)
            val frame = ByteArrayOutputStream()
            frame.write(0x80 or OPCODE_TEXT)
            frame.write(0x80 or payload.size)
            frame.write(mask)
            for (i in payload.indices) frame.write(payload[i].toInt() xor mask[i and 3].toInt())
            val bytes = frame.toByteArray()
            val output = socket.getOutputStream()
            if (split) {
                output.write(bytes, 0, 3)
                output.flush()
                Thread.sleep(SPLIT_PAUSE_MS)
                output.write(bytes, 3, bytes.size - 3)
            } else {
                output.write(bytes)
            }
            output.flush()
        }

        /** The next frame, or null when the stream ends. zh-CN: 下一帧; 流结束时返回 null. */
        fun next(): Frame? {
            val b0 = input.read()
            if (b0 < 0) return null
            val b1 = readByte()
            var length = (b1 and 0x7f).toLong()
            if (length == 126L) length = ((readByte() shl 8) or readByte()).toLong()
            if (length == 127L) {
                length = 0
                repeat(8) { length = (length shl 8) or readByte().toLong() }
            }
            val payload = ByteArray(length.toInt())
            var done = 0
            while (done < payload.size) {
                val read = input.read(payload, done, payload.size - done)
                if (read < 0) throw EOFException("the stream ended inside a frame")
                done += read
            }
            return Frame(b0 and 0x0f, payload)
        }

        /** The next text message that [accept] takes. zh-CN: 下一条被 [accept] 接受的文本消息. */
        fun awaitMessage(accept: (JsonObject) -> Boolean): JsonObject {
            while (true) {
                val frame = next() ?: throw AssertionError("the WebSocket ended")
                if (frame.opcode != OPCODE_TEXT) continue
                val message = DapJson.parseToJsonElement(frame.text()).jsonObject
                if (accept(message)) return message
            }
        }

        /** Reads until the stream ends; false when it stays open. zh-CN: 一直读到流结束; 一直不结束时返回 false. */
        fun awaitEnd(): Boolean {
            while (true) {
                try {
                    next() ?: return true
                } catch (_: SocketTimeoutException) {
                    return false
                } catch (_: IOException) {
                    return true
                }
            }
        }

        private fun readByte(): Int {
            val value = input.read()
            if (value < 0) throw EOFException("the stream ended inside a frame")
            return value
        }

        override fun close() {
            runCatching { socket.close() }
        }

        companion object {

            fun open(port: Int, path: String): WebSocketClient {
                val socket = Socket()
                socket.connect(InetSocketAddress(LOOPBACK, port), 2_000)
                socket.soTimeout = 5_000
                socket.tcpNoDelay = true
                val handshake = Handshake(port, path)
                socket.getOutputStream().write(handshake.request.toByteArray(Charsets.ISO_8859_1))
                return handshake.complete(socket)
            }

        }

    }

    private companion object {

        val LIMITS = DapServerLimits(
            handshakeTimeoutMs = 10_000,
            writeStallTimeoutMs = 10_000,
            terminateGraceMs = 5_000,
            rejectReadTimeoutMs = 2_000,
            sweepIntervalMs = 100,
            lingerMs = 500,
        )

        val LOOPBACK: InetAddress = InetAddress.getByAddress(byteArrayOf(127, 0, 0, 1))

        val CRLF = Char(13).toString() + Char(10).toString()

        /** The custom DAP event of decision T115 (`docs/dev/dap-server.md`). zh-CN: 决策 T115 的自定义 DAP 事件 (`docs/dev/dap-server.md`). */
        const val NODE_EVENT = "autojs6.nodeInspector"

        const val NODE_NAME = "app.mjs"

        const val NODE_PATH = "${ScriptedHostBroker.SCRIPTS_DIR}/$NODE_NAME"

        const val DEMO_PATH = "${ScriptedHostBroker.SCRIPTS_DIR}/${ScriptedHostBroker.DEMO_NAME}"

        const val ID_LAUNCH_FAILED = 2018

        const val ID_ENGINE_UNAVAILABLE = 2019

        const val OPCODE_TEXT = 1

        const val OPCODE_CLOSE = 8

        const val SPLIT_PAUSE_MS = 80L

        const val WS_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"

        fun freePort(except: Int = -1): Int {
            while (true) {
                val port = ServerSocket(0, 1, LOOPBACK).use { it.localPort }
                if (port != except) return port
            }
        }

        /** A JSON object; null values are left out. zh-CN: JSON 对象; 值为 null 的键省略. */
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

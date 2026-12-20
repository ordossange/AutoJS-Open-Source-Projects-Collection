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
import kotlinx.serialization.json.jsonObject
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract as C
import org.autojs.plugin.debug.adapter.api.DebugAdapterFields as F
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.net.InetAddress
import java.net.ServerSocket

/**
 * Roadmap P3.8 end to end over real sockets against the scripted host broker: child scripts join the parent session
 * as "<script> / <thread>" threads by default; with `childSessions: true` and a client that supports `startDebugging`
 * the adapter asks the client for a child session, which attaches to the held child by `targetId`; a client without
 * `supportsStartDebuggingRequest`, an AutoJs6 without `child_sessions` and a refused `startDebugging` fall back to
 * joining. A Node.js launch (Q99 B) adopts its Rhino children when AutoJs6 offers `node_child_targets`.
 * zh-CN: 路线图 P3.8, 经真实套接字对可编程假宿主代理做端到端验证: 子脚本默认以 "<脚本> / <线程>" 线程并入父会话; 启动配置 `childSessions: true`
 * 且客户端支持 `startDebugging` 时, 适配器请客户端启动子会话, 子会话按 `targetId` 附加被持有的子脚本; 客户端没有
 * `supportsStartDebuggingRequest`, AutoJs6 没有 `child_sessions`, 或 `startDebugging` 被拒绝时, 回落为并入. Node.js 启动 (Q99 B) 在 AutoJs6
 * 提供 `node_child_targets` 时收养其 Rhino 子脚本.
 */
@RunWith(AndroidJUnit4::class)
class DapChildSessionTest {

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
    fun childScriptsJoinTheParentSessionByDefault() {
        val scripted = ScriptedHostBroker()
        val parent = connect(open(scripted), startDebugging = false)
        parent.start(json("program" to LOOP_PATH, "childSessions" to true)) {
            val pending = ok("setBreakpoints", json("source" to CHILD_SOURCE, "breakpoints" to listOf(json("line" to 9)))).array("breakpoints")!!.objects().single()
            assertEquals("pending", pending.string("reason"))
        }
        assertTrue(parent.outputTexts().any { "does not support the startDebugging request" in it })
        assertNull("the broker is not asked to hold children", scripted.calls(C.METHOD_TARGET_LAUNCH).single().arguments[F.CHILD_SESSIONS])
        val loopId = scripted.targetIds(ScriptedHostBroker.LOOP_NAME).single()

        scripted.spawnChild(loopId, CHILD_NAME)
        val placed = parent.awaitEvent("breakpoint").body().obj("breakpoint")!!
        assertEquals(true, placed.boolean("verified"))
        assertEquals(9, placed.int("line"))
        val stop = parent.awaitEvent("stopped") { it.body().string("reason") == "breakpoint" }.body()
        val childThread = stop.int("threadId")!!
        val names = parent.ok("threads").array("threads")!!.objects().associate { it.int("id") to it.string("name") }
        assertEquals("$CHILD_NAME / script thread", names[childThread])
        assertTrue(names.values.contains("${ScriptedHostBroker.LOOP_NAME} (script thread)"))
        val top = parent.ok("stackTrace", json("threadId" to childThread)).array("stackFrames")!!.objects().first()
        assertEquals(CHILD_PATH, top.obj("source")?.string("path"))
        assertEquals(9, top.int("line"))

        parent.ok("continue", json("threadId" to childThread))
        parent.awaitEvent("thread") { it.body().string("reason") == "exited" && it.body().int("threadId") == childThread }
        assertEquals(C.TARGET_STATE_EXITED, scripted.targetState(scripted.targetIds(CHILD_NAME).single()))
        assertFalse("the child's end does not end the parent session", parent.eventNames().contains("terminated"))
        assertTrue("no child session is asked for", parent.reverseRequests.isEmpty())
        parent.ok("disconnect", json("terminateDebuggee" to true))
    }

    @Test
    fun aClientThatSupportsStartDebuggingGetsAChildSession() {
        val scripted = ScriptedHostBroker()
        val port = open(scripted)
        val parent = connect(port, startDebugging = true)
        parent.start(
            json(
                "program" to LOOP_PATH, "childSessions" to true, "host" to "192.0.2.1", "port" to 8347,
                "localRoot" to "/home/me/scripts", "remoteRoot" to ScriptedHostBroker.SCRIPTS_DIR, "stopOnEntry" to false,
            ),
        )
        assertEquals(true, scripted.calls(C.METHOD_TARGET_LAUNCH).single().arguments.boolean(F.CHILD_SESSIONS))
        assertFalse(parent.outputTexts().any { "child scripts join this session" in it })
        val loopId = scripted.targetIds(ScriptedHostBroker.LOOP_NAME).single()

        val childId = scripted.spawnChild(loopId, CHILD_NAME)
        val request = parent.awaitReverseRequest("startDebugging")
        val arguments = request.obj("arguments")!!
        assertEquals("attach", arguments.string("request"))
        val configuration = arguments.obj("configuration")!!
        assertEquals(childId, configuration.string("targetId"))
        assertEquals(CHILD_NAME, configuration.string("name"))
        assertEquals("the front end keys of the parent are repeated", "192.0.2.1", configuration.string("host"))
        assertEquals(8347, configuration.int("port"))
        assertEquals("/home/me/scripts", configuration.string("localRoot"))
        assertEquals(true, configuration.boolean("childSessions"))
        assertNull("launch-only keys are left out", configuration["program"])
        assertNull(configuration["stopOnEntry"])
        assertEquals(C.TARGET_STATE_HELD, scripted.targetState(childId))

        // What a client does on startDebugging: a new connection that attaches. zh-CN: 客户端收到 startDebugging 后的做法: 新连接并附加.
        val child = connect(port, startDebugging = true)
        // The roots point at a computer folder this test does not have. zh-CN: 根目录指向本测试没有的电脑文件夹.
        child.start(JsonObject(configuration.filterKeys { it != "localRoot" && it != "remoteRoot" })) {
            val placed = ok("setBreakpoints", json("source" to CHILD_SOURCE, "breakpoints" to listOf(json("line" to 9)))).array("breakpoints")!!.objects().single()
            assertEquals(true, placed.boolean("verified"))
        }
        parent.answer(request, success = true)
        val stop = child.awaitEvent("stopped") { it.body().string("reason") == "breakpoint" }.body()
        val childThread = stop.int("threadId")!!
        assertEquals("$CHILD_NAME (script thread)", child.ok("threads").array("threads")!!.objects().single().string("name"))
        assertFalse(
            "the child's thread is not part of the parent session",
            parent.ok("threads").array("threads")!!.objects().any { it.int("id") == childThread },
        )

        child.ok("continue", json("threadId" to childThread))
        assertEquals(0, child.awaitEvent("exited").body().int("exitCode"))
        child.awaitEvent("terminated")
        assertFalse(parent.eventNames().contains("terminated"))
        assertFalse("a successful startDebugging leaves no notice", parent.outputTexts().any { "did not start a debug session" in it })
        child.ok("disconnect")
        parent.ok("disconnect", json("terminateDebuggee" to true))
    }

    @Test
    fun anAutoJs6WithoutChildSessionsFallsBackToJoining() {
        val scripted = ScriptedHostBroker(features = ScriptedHostBroker.DEFAULT_FEATURES - C.FEATURE_CHILD_SESSIONS)
        val parent = connect(open(scripted), startDebugging = true)
        parent.start(json("program" to LOOP_PATH, "childSessions" to true))
        assertTrue(parent.outputTexts().any { "cannot give child scripts debug sessions of their own" in it })
        assertNull(scripted.calls(C.METHOD_TARGET_LAUNCH).single().arguments[F.CHILD_SESSIONS])

        val loopThread = parent.awaitEvent("thread").body().int("threadId")
        scripted.spawnChild(scripted.targetIds(ScriptedHostBroker.LOOP_NAME).single(), LOOPING_CHILD)
        val childThread = parent.awaitEvent("thread") { it.body().string("reason") == "started" }.body().int("threadId")
        assertTrue(childThread != loopThread)
        assertEquals("$LOOPING_CHILD / script thread", threadName(parent, childThread))
        assertTrue(parent.reverseRequests.isEmpty())
        parent.ok("disconnect", json("terminateDebuggee" to true))
    }

    @Test
    fun aRefusedStartDebuggingJoinsTheChildAfterTheHold() {
        val scripted = ScriptedHostBroker().apply { childHoldTimeoutMs = 1_000L }
        val parent = connect(open(scripted), startDebugging = true)
        parent.start(json("program" to LOOP_PATH, "childSessions" to true))
        parent.awaitEvent("thread")
        val loopId = scripted.targetIds(ScriptedHostBroker.LOOP_NAME).single()
        val childId = scripted.spawnChild(loopId, LOOPING_CHILD)
        val request = parent.awaitReverseRequest("startDebugging")
        parent.answer(request, success = false, message = "no child sessions here")
        val notice = parent.awaitEvent("output") { "did not start a debug session for the child script $LOOPING_CHILD" in it.body().string("output").orEmpty() }
        assertTrue("the client's reason is shown", "no child sessions here" in notice.body().string("output").orEmpty())
        assertEquals(C.TARGET_STATE_HELD, scripted.targetState(childId))

        val childThread = parent.awaitEvent("thread", timeoutMs = 5_000L) { it.body().string("reason") == "started" }.body().int("threadId")
        assertEquals("the child joined the parent's broker session", scripted.controllerOf(loopId), scripted.controllerOf(childId))
        assertEquals("$LOOPING_CHILD / script thread", threadName(parent, childThread))
        parent.ok("disconnect", json("terminateDebuggee" to true))
    }

    @Test
    fun rhinoChildrenOfANodeLaunchJoinItsSession() {
        // Roadmap Q99 B: the launch asks for them when AutoJs6 offers it. zh-CN: 路线图 Q99 B: AutoJs6 提供时启动请求就要求它们.
        val scripted = ScriptedHostBroker()
        val parent = connect(open(scripted), startDebugging = false)
        parent.ok("launch", json("program" to NODE_PATH, "engine" to C.ENGINE_NODE))
        parent.awaitEvent("initialized")
        parent.ok("configurationDone")
        assertEquals(true, scripted.calls(C.METHOD_TARGET_LAUNCH).single().arguments.boolean(F.NODE_CHILD_TARGETS))
        val nodeId = scripted.targetIds(NODE_NAME).single()
        val childId = scripted.spawnChild(nodeId, LOOPING_CHILD)
        val childThread = parent.awaitEvent("thread") { it.body().string("reason") == "started" }.body().int("threadId")
        assertEquals("$LOOPING_CHILD / script thread", threadName(parent, childThread))
        assertEquals(scripted.controllerOf(nodeId), scripted.controllerOf(childId))
        parent.ok("disconnect", json("terminateDebuggee" to true))

        // An older AutoJs6 is not asked; the child stays a top-level target. zh-CN: 较旧的 AutoJs6 不被要求; 子脚本仍是顶层目标.
        val old = ScriptedHostBroker(features = ScriptedHostBroker.DEFAULT_FEATURES - C.FEATURE_NODE_CHILD_TARGETS)
        val client = connect(open(old), startDebugging = false)
        client.ok("launch", json("program" to NODE_PATH, "engine" to C.ENGINE_NODE))
        assertNull(old.calls(C.METHOD_TARGET_LAUNCH).single().arguments[F.NODE_CHILD_TARGETS])
        val orphan = old.spawnChild(old.targetIds(NODE_NAME).single(), LOOPING_CHILD)
        assertNull(old.controllerOf(orphan))
        client.ok("disconnect", json("terminateDebuggee" to true))
    }

    private fun open(scripted: ScriptedHostBroker): Int {
        brokers += scripted
        val endpoint = DapServerEndpoint.factory(LIMITS, AdapterSupport.CURRENT)
            .open(ServerConfig(dapPort = freePort(), relayPort = freePort()), HostBroker.connect(scripted), listener)
        endpoints += endpoint
        return endpoint.dapPort
    }

    private fun connect(port: Int, startDebugging: Boolean): TestDapClient = TestDapClient(port).also { client ->
        clients += client
        assertEquals(true, client.initialize(supportsStartDebuggingRequest = startDebugging).boolean("success"))
    }

    /** Launches (or attaches, with `targetId`), configures, then lets the script run. zh-CN: 启动 (带 `targetId` 时附加), 配置, 然后让脚本运行. */
    private fun TestDapClient.start(arguments: JsonObject, configure: TestDapClient.() -> Unit = {}) {
        ok(if (arguments.containsKey("targetId")) "attach" else "launch", arguments)
        awaitEvent("initialized")
        configure()
        ok("configurationDone")
    }

    private fun TestDapClient.ok(command: String, arguments: JsonObject? = null): JsonObject {
        val response = call(command, arguments)
        assertEquals("$command answered ${response.string("message")} ${response.obj("body")}", true, response.boolean("success"))
        return response.obj("body") ?: JsonObject(emptyMap())
    }

    private fun threadName(client: TestDapClient, threadId: Int?): String? =
        client.ok("threads").array("threads")!!.objects().firstOrNull { it.int("id") == threadId }?.string("name")

    private fun JsonObject.body(): JsonObject = obj("body") ?: JsonObject(emptyMap())

    private fun JsonArray.objects(): List<JsonObject> = map { it.jsonObject }

    private companion object {

        val LIMITS = DapServerLimits(
            handshakeTimeoutMs = 10_000,
            writeStallTimeoutMs = 10_000,
            terminateGraceMs = 5_000,
            rejectReadTimeoutMs = 2_000,
            sweepIntervalMs = 100,
            lingerMs = 500,
        )

        const val CHILD_NAME = "child.js"

        const val CHILD_PATH = "${ScriptedHostBroker.SCRIPTS_DIR}/$CHILD_NAME"

        const val NODE_NAME = "main.mjs"

        const val NODE_PATH = "${ScriptedHostBroker.SCRIPTS_DIR}/$NODE_NAME"

        /** A child that runs until it is paused, so its thread stays listed. zh-CN: 一直运行直到被暂停的子脚本, 其线程一直在列表里. */
        const val LOOPING_CHILD = "child-loop.js"

        const val LOOP_PATH = "${ScriptedHostBroker.SCRIPTS_DIR}/${ScriptedHostBroker.LOOP_NAME}"

        val CHILD_SOURCE = json("path" to CHILD_PATH, "name" to CHILD_NAME)

        fun freePort(): Int = ServerSocket(0, 1, InetAddress.getByName("127.0.0.1")).use { it.localPort }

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

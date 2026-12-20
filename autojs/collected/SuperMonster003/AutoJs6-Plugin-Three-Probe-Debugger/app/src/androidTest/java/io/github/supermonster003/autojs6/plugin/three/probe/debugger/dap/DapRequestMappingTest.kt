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
import kotlinx.serialization.json.jsonPrimitive
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract as C
import org.autojs.plugin.debug.adapter.api.DebugAdapterFields as F
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.net.InetAddress
import java.net.ServerSocket

/**
 * Roadmap P3.3: every DAP request and event of the request mapping, end to end over a real socket against the
 * scripted host broker of the debug build (one example of each D10 capability, Rhino JS), plus one debugging round
 * trip over a development connection tunnel (roadmap P3.6). The device acceptance with
 * the real host waits for roadmap P2.3 / P1.7.
 * zh-CN: 路线图 P3.3: 请求映射的全部 DAP 请求与事件, 经真实套接字对 debug 构建的可编程假宿主代理做端到端验证 (D10 每项能力各一例, Rhino JS),
 * 另有一次经开发连接隧道的调试往返 (路线图 P3.6).
 * 对真实宿主的设备验收要等路线图 P2.3 / P1.7.
 */
@RunWith(AndroidJUnit4::class)
class DapRequestMappingTest {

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
    fun initializeAnnouncesTheMappedRequests() {
        val client = TestDapClient(open()).also { clients += it }
        val capabilities = client.initialize(supportsVariableType = true).obj("body")!!
        for (flag in MAPPED_FLAGS) assertEquals(flag, true, capabilities.boolean(flag))
        assertEquals(true, capabilities.boolean("supportsLoadedSourcesRequest"))
        assertEquals(listOf("."), capabilities.array("completionTriggerCharacters")!!.texts())
        val filters = capabilities.array("exceptionBreakpointFilters")!!.objects()
        assertEquals(listOf("all", "uncaught"), filters.map { it.string("filter") })
        assertEquals(listOf(false, true), filters.map { it.boolean("default") ?: false })
        // A broker without loaded sources: no capability and no `loadedSource` events. zh-CN: 代理不支持已加载源时: 无该能力, 也不发 `loadedSource` 事件.
        val plain = TestDapClient(open(ScriptedHostBroker(features = ScriptedHostBroker.DEFAULT_FEATURES - C.FEATURE_LOADED_SOURCES))).also { clients += it }
        assertNull(plain.initialize(supportsVariableType = true).obj("body")!!["supportsLoadedSourcesRequest"])
        plain.start("launch", json("program" to DEMO_PATH))
        plain.awaitExit(0)
        assertFalse(plain.eventNames().contains("loadedSource"))
    }

    @Test
    fun launchStopsAtBreakpointsAndInspectsTheProgram() {
        val scripted = ScriptedHostBroker()
        val client = connect(open(scripted))
        val demo = json("path" to DEMO_PATH, "name" to "demo.js")
        var placed = emptyList<JsonObject>()
        client.start("launch", json("program" to DEMO_PATH)) {
            placed = ok("setBreakpoints", json("source" to demo, "breakpoints" to listOf(json("line" to 9), json("line" to 7), json("line" to 40))))
                .array("breakpoints")!!.objects()
            assertEquals(listOf(true, true, false), placed.map { it.boolean("verified") })
            assertEquals(listOf(9, 7, 40), placed.map { it.int("line") })
            assertEquals("failed", placed[2].string("reason"))
            assertEquals("line 40 has no code", placed[2].string("message"))
            val pending = ok("setBreakpoints", json("source" to json("path" to "/sdcard/Scripts/other.js"), "breakpoints" to listOf(json("line" to 2))))
                .array("breakpoints")!!.objects().single()
            assertEquals(false, pending.boolean("verified"))
            assertEquals("pending", pending.string("reason"))
            val locations = ok("breakpointLocations", json("source" to demo, "line" to 1, "endLine" to 5)).array("breakpoints")!!.objects()
            assertEquals(listOf(1, 2, 3, 4, 5), locations.map { it.int("line") })
        }

        val started = client.awaitEvent("thread").obj("body")!!
        assertEquals("started", started.string("reason"))
        assertEquals(2, started.int("threadId"))
        val start = client.output()
        assertEquals("start$LF", start.string("output"))
        assertEquals("console", start.string("category"))
        assertEquals(5, start.int("line"))
        assertEquals(DEMO_PATH, start.obj("source")?.string("path"))
        val stop = client.stopped("breakpoint")
        assertEquals(2, stop.int("threadId"))
        assertEquals(true, stop.boolean("allThreadsStopped"))
        assertEquals(listOf(placed[0].int("id").toString()), stop.array("hitBreakpointIds")!!.texts())

        val threads = client.ok("threads").array("threads")!!.objects()
        assertEquals(listOf(2), threads.map { it.int("id") })
        assertEquals("demo.js (script thread)", threads.single().string("name"))

        val trace = client.ok("stackTrace", json("threadId" to 2))
        assertEquals(2, trace.int("totalFrames"))
        val frames = trace.array("stackFrames")!!.objects()
        assertEquals(listOf(21, 23), frames.map { it.int("id") })
        assertEquals(listOf("(script)", "require"), frames.map { it.string("name") })
        assertEquals(9, frames[0].int("line"))
        assertEquals(DEMO_PATH, frames[0].obj("source")?.string("path"))
        assertEquals("subtle", frames[1].string("presentationHint"))
        // Q59: a pathless built-in source is fetched by reference. zh-CN: Q59: 没有路径的内置源按引用获取.
        val builtin = frames[1].obj("source")!!
        assertNull(builtin["path"])
        assertEquals(ScriptedHostBroker.BUILTIN_REFERENCE, builtin.int("sourceReference"))
        assertEquals("AutoJs6 built-in module", builtin.string("origin"))
        assertEquals("deemphasize", builtin.string("presentationHint"))
        assertTrue(client.ok("source", json("source" to builtin, "sourceReference" to builtin.int("sourceReference"))).string("content")!!.isNotEmpty())

        val scopes = client.ok("scopes", json("frameId" to 21)).array("scopes")!!.objects()
        assertEquals(listOf("Local", "Global"), scopes.map { it.string("name") })
        assertEquals(listOf(210, 211), scopes.map { it.int("variablesReference") })
        assertEquals("locals", scopes[0].string("presentationHint"))
        assertEquals(3, scopes[0].int("namedVariables"))
        assertEquals(listOf(false, true), scopes.map { it.boolean("expensive") })

        val locals = client.variables(json("variablesReference" to 210))
        assertEquals(listOf("count", "items", "obj"), locals.map { it.string("name") })
        assertEquals("1", locals[0].string("value"))
        assertEquals("number", locals[0].string("type"))
        assertEquals("Array(250)", locals[1].string("value"))
        assertEquals(212, locals[1].int("variablesReference"))
        assertEquals(250, locals[1].int("indexedVariables"))
        assertEquals(213, locals[2].int("variablesReference"))
        val page = client.variables(json("variablesReference" to 212, "filter" to "indexed", "start" to 100, "count" to 100))
        assertEquals(100, page.size)
        assertEquals("[100]", page[0].string("name"))
        assertEquals("10000", page[0].string("value"))
        // Q56: a getter is listed as [Getter] and never called. zh-CN: Q56: getter 列为 [Getter], 从不调用.
        val members = client.variables(json("variablesReference" to 213))
        assertEquals(listOf("lazy", "name"), members.map { it.string("name") })
        assertEquals("[Getter]", members[0].string("value"))
        assertEquals("function", members[0].string("type"))
        assertEquals(listOf("readOnly"), members[0].obj("presentationHint")?.array("attributes")?.texts())
        assertEquals(QUOTED_PROBE, members[1].string("value"))
        val globals = client.variables(json("variablesReference" to 211))
        assertEquals(DapMapping.MAX_ALL_VARIABLES + 1, globals.size)
        assertEquals("g0999", globals[DapMapping.MAX_ALL_VARIABLES - 1].string("name"))
        assertEquals("...", globals.last().string("name"))
        assertEquals(0, globals.last().int("variablesReference"))

        assertEquals("2", client.evaluate("count + 1", "watch"))
        // Q58: hover takes names and property paths only and calls no getter. zh-CN: Q58: 悬停只接受名字与属性路径, 不调用 getter.
        for (expression in listOf("count + 1", "obj.lazy")) {
            val refusal = client.refused("evaluate", json("expression" to expression, "context" to "hover"), C.DEBUG_ERROR_EVALUATION_SIDE_EFFECT, 2013)
            assertEquals(DapTexts.HOVER_REFUSED.text, refusal.string("format"))
            assertEquals(false, refusal.boolean("showUser"))
        }
        assertEquals(QUOTED_PROBE, client.evaluate("obj.name", "hover"))
        val failed = client.refused("evaluate", json("expression" to "nope", "context" to "repl"), C.DEBUG_ERROR_EVALUATION_FAILED, 2011)
        assertTrue(failed.string("format")!!.startsWith("ReferenceError"))
        client.refused("evaluate", json("expression" to "while (true) {}", "context" to "repl"), C.DEBUG_ERROR_EVALUATION_TIMEOUT, 2012)
        // Q57: evaluation runs the function without stopping at its breakpoint (line 7). zh-CN: Q57: 求值执行函数但不在其断点 (第 7 行) 停下.
        assertEquals("8", client.evaluate("work(4)"))
        assertEquals("1", client.evaluate("count"))

        client.ok("stepIn", json("threadId" to 2))
        client.stopped("step")
        val inWork = client.frames(2)
        assertEquals(listOf(22, 21, 23), inWork.map { it.int("id") })
        assertEquals(listOf(7, 9, 12), inWork.map { it.int("line") })
        assertEquals("1", client.evaluate("n", frameId = 22))
        client.ok("stepOut", json("threadId" to 2))
        client.stopped("step")
        assertEquals(10, client.frames(2).first().int("line"))
        assertEquals("2", client.evaluate("count"))

        val set = client.ok("setVariable", json("variablesReference" to 210, "name" to "count", "value" to "5"))
        assertEquals("5", set.string("value"))
        assertEquals("number", set.string("type"))
        val getter = client.refused("setVariable", json("variablesReference" to 213, "name" to "lazy", "value" to "1"), C.DEBUG_ERROR_INVALID_ARGUMENTS, 2010)
        assertEquals(true, getter.boolean("showUser"))
        val members2 = client.ok("completions", json("text" to "obj.", "column" to 5)).array("targets")!!.objects()
        assertEquals(listOf("lazy", "name"), members2.map { it.string("label") })
        assertEquals(listOf(5, 5), members2.map { it.int("start") })
        assertEquals(listOf(0, 0), members2.map { it.int("length") })
        val names = client.ok("completions", json("text" to "co", "column" to 3)).array("targets")!!.objects()
        assertEquals(listOf("count", "console"), names.map { it.string("label") })
        assertEquals(listOf("variable", "module"), names.map { it.string("type") })

        // Q232 A (T307): the response says the thread goes on; no `continued` follows the client's own calls.
        // zh-CN: Q232 A (T307): 应答表示线程继续; 客户端自己的调用之后没有 `continued`.
        assertEquals(true, client.ok("continue", json("threadId" to 2)).boolean("allThreadsContinued"))
        assertEquals("done 5$LF", client.output().string("output"))
        val exited = client.awaitEvent("thread").obj("body")!!
        assertEquals("exited", exited.string("reason"))
        assertEquals(2, exited.int("threadId"))
        client.awaitExit(0)
        assertEquals(C.TARGET_STATE_EXITED, scripted.targetState("rhino:2"))
        assertFalse("no continued: ${client.eventNames()}", "continued" in client.eventNames())
    }

    @Test
    fun contentLaunchRunsLogPointsAndConditionsOnAPathlessSource() {
        val client = connect(open())
        val source = json("name" to "demo.js")
        client.start("launch", json("content" to ScriptedHostBroker.DEMO_TEXT, "program" to "demo.js")) {
            val placed = ok(
                "setBreakpoints",
                json(
                    "source" to source,
                    "breakpoints" to listOf(
                        json("line" to 5, "logMessage" to "count is {count}"),
                        json("line" to 9, "condition" to "nope"),
                        json("line" to 10, "condition" to "count - 1"),
                    ),
                ),
            ).array("breakpoints")!!.objects()
            assertEquals(listOf(true, true, true), placed.map { it.boolean("verified") })
        }

        assertEquals("count is 1$LF", client.output().string("output"))
        assertEquals("start$LF", client.output().string("output"))
        val failed = client.stopped("breakpoint")
        assertEquals("Paused on breakpoint: the condition failed", failed.string("description"))
        assertTrue(failed.string("text")!!.startsWith("ReferenceError"))
        val threadId = failed.int("threadId")!!
        val frame = client.frames(threadId).first()
        assertEquals(9, frame.int("line"))
        // Q59: text sources have no path; the client reads them by sourceReference. zh-CN: Q59: 文本源没有路径, 客户端按 sourceReference 读取.
        val frameSource = frame.obj("source")!!
        assertNull(frameSource["path"])
        assertEquals("demo.js", frameSource.string("name"))
        assertEquals("AutoJs6 text source", frameSource.string("origin"))
        val reference = frameSource.int("sourceReference")!!
        assertTrue(reference > 0)
        val content = client.ok("source", json("source" to frameSource, "sourceReference" to reference))
        assertEquals(ScriptedHostBroker.DEMO_TEXT, content.string("content"))

        client.ok("continue", json("threadId" to threadId))
        client.stopped("breakpoint")
        assertEquals(10, client.frames(threadId).first().int("line"))
        client.ok("continue", json("threadId" to threadId))
        assertEquals("done 2$LF", client.output { it.string("output")!!.startsWith("done") }.string("output"))
        client.awaitExit(0)
    }

    @Test
    fun textSourcesMapBackToTheClientFile() {
        // Roadmap P3.4: a text launch named after an absolute client path comes back as that file.
        // zh-CN: 路线图 P3.4: 以客户端绝对路径命名的文本启动换回该文件.
        val client = TestDapClient(open()).also { clients += it }
        assertEquals(true, client.initialize(supportsVariableType = true).obj("body")!!.boolean("supportsLoadedSourcesRequest"))
        val local = "C:" + BACKSLASH + "work" + BACKSLASH + ScriptedHostBroker.DEMO_NAME
        client.start("launch", json("content" to ScriptedHostBroker.DEMO_TEXT, "program" to local)) {
            val placed = ok("setBreakpoints", json("source" to json("path" to "c:/work/demo.js", "name" to "demo.js"), "breakpoints" to listOf(json("line" to 9))))
                .array("breakpoints")!!.objects()
            assertEquals(listOf(true), placed.map { it.boolean("verified") })
        }

        val loaded = client.awaitEvent("loadedSource").body()
        assertEquals("new", loaded.string("reason"))
        assertEquals(json("name" to "demo.js", "path" to local, "origin" to "AutoJs6 text source"), loaded.obj("source"))
        val stop = client.stopped("breakpoint")
        val threadId = stop.int("threadId")!!
        val frames = client.frames(threadId)
        assertEquals(9, frames[0].int("line"))
        assertEquals(json("name" to "demo.js", "path" to local, "origin" to "AutoJs6 text source"), frames[0].obj("source"))
        // justMyCode presentation: the built-in frame stays subtle and keeps its reference. zh-CN: justMyCode 表现: 内置帧保持置灰并保留引用.
        assertEquals("subtle", frames[1].string("presentationHint"))
        val builtin = frames[1].obj("source")!!
        assertEquals("deemphasize", builtin.string("presentationHint"))
        assertEquals(ScriptedHostBroker.BUILTIN_REFERENCE, builtin.int("sourceReference"))
        assertNull(builtin["path"])
        val sources = client.ok("loadedSources").array("sources")!!.objects()
        assertEquals(listOf(local), sources.map { it.string("path") })
        assertEquals(listOf(null), sources.map { it["sourceReference"] })

        client.ok("continue", json("threadId" to threadId))
        assertEquals("done 2$LF", client.output { it.string("output")!!.startsWith("done") }.string("output"))
        client.awaitExit(0)
    }

    @Test
    fun rootsMapFileLaunchesBothWays() {
        val client = connect(open())
        val local = "D:/proj/" + ScriptedHostBroker.DEMO_NAME
        client.start("launch", json("program" to local, "localRoot" to "D:/proj", "remoteRoot" to ScriptedHostBroker.SCRIPTS_DIR)) {
            val placed = ok("setBreakpoints", json("source" to json("path" to local), "breakpoints" to listOf(json("line" to 9))))
                .array("breakpoints")!!.objects().single()
            assertEquals(true, placed.boolean("verified"))
        }

        assertEquals(local, client.output().obj("source")?.string("path"))
        val stop = client.stopped("breakpoint")
        val frame = client.frames(stop.int("threadId")!!).first()
        assertEquals(9, frame.int("line"))
        assertEquals(local, frame.obj("source")?.string("path"))
        assertNull(frame.obj("source")!!["sourceReference"])
        client.ok("setBreakpoints", json("source" to json("path" to local), "breakpoints" to emptyList<Any>()))
        client.ok("continue", json("threadId" to stop.int("threadId")))
        client.awaitExit(0)
    }

    @Test
    fun hitConditionsPauseAndStepsOnARunningLoop() {
        val client = connect(open())
        val loop = json("path" to LOOP_PATH)
        client.start("launch", json("program" to LOOP_PATH)) {
            val placed = ok("setBreakpoints", json("source" to loop, "breakpoints" to listOf(json("line" to 3, "hitCondition" to "3"))))
                .array("breakpoints")!!.objects().single()
            assertEquals(true, placed.boolean("verified"))
        }
        val stop = client.stopped("breakpoint")
        val threadId = stop.int("threadId")!!
        assertEquals("2", client.evaluate("ticks", "watch"))

        client.ok("setBreakpoints", json("source" to loop, "breakpoints" to emptyList<Any>()))
        client.ok("continue", json("threadId" to threadId))
        client.ok("pause", json("threadId" to threadId))
        client.stopped("pause")
        client.ok("next", json("threadId" to threadId))
        client.stopped("step")
        client.ok("terminate")
        client.awaitExit(0)
        assertFalse("no continued: ${client.eventNames()}", "continued" in client.eventNames())
    }

    /**
     * Q232 A (T307 / T308): AutoJs6 answers a continue or a step after its `continued` and, often enough, after the next
     * `stopped` (two Binder callbacks); with the answers held back here the client still gets every response before the stop
     * it caused and never a `continued` for its own continue / next / stepIn / stepOut.
     * zh-CN: Q232 A (T307 / T308): AutoJs6 对继续或单步的应答晚于它的 `continued`, 也常晚于下一次 `stopped` (两条 Binder 回调); 这里有意推迟应答,
     * 客户端仍在每次停下之前收到引起它的应答, 并且自己的 continue / next / stepIn / stepOut 之后从不收到 `continued`.
     */
    @Test
    fun responsesComeBeforeTheStopsTheyCauseAndTheClientsOwnCallsSendNoContinued() {
        val scripted = ScriptedHostBroker()
        for (method in listOf(C.METHOD_THREAD_CONTINUE, C.METHOD_THREAD_NEXT, C.METHOD_THREAD_STEP_IN, C.METHOD_THREAD_STEP_OUT)) {
            scripted.answerLate(method, LATE_ANSWER_MS)
        }
        val client = connect(open(scripted))
        val loop = json("path" to LOOP_PATH)
        client.start("launch", json("program" to LOOP_PATH)) {
            ok("setBreakpoints", json("source" to loop, "breakpoints" to listOf(json("line" to 3))))
        }
        val threadId = client.stopped("breakpoint").int("threadId")!!
        var stepsAndBreakpoints = 0
        val commands = listOf("continue", "next", "stepIn", "next", "stepOut", "continue")
        repeat(ROUNDS) { round ->
            val command = commands[round % commands.size]
            val before = client.events.size
            client.ok(command, json("threadId" to threadId))
            val during = client.events.drop(before).map { it.string("event") }
            assertFalse("round $round $command: a stop came before the response: $during", "stopped" in during)
            val stop = client.awaitEvent("stopped").body()
            assertEquals(threadId, stop.int("threadId"))
            if (stop.string("reason") == "step" || stop.string("reason") == "breakpoint") stepsAndBreakpoints++
        }
        assertEquals(ROUNDS, stepsAndBreakpoints)
        client.ok("terminate")
        client.awaitExit(0)
        assertFalse("no continued: ${client.eventNames()}", "continued" in client.eventNames())
    }

    @Test
    fun theMainThreadPauseIsAnnouncedAndEndsByItself() {
        val client = connect(open())
        client.start("launch", json("program" to "/sdcard/Scripts/ui-loop.js", "uiThreadPauseTimeoutMs" to 1000))
        val threadId = client.awaitEvent("thread").obj("body")!!.int("threadId")!!
        assertEquals("main (UI)", client.ok("threads").array("threads")!!.objects().single().string("name"))
        client.ok("pause", json("threadId" to threadId))
        client.stopped("pause")
        client.findEvent("output") { it.body().string("output") == DapTexts.uiThreadPaused(1000) + LF }
            .also { assertEquals("important", it.body().string("category")) }
        val continued = client.awaitEvent("continued", timeoutMs = 4_000L).body()
        assertEquals(threadId, continued.int("threadId"))
        assertEquals(true, continued.boolean("allThreadsContinued"))
        client.findEvent("output") { it.body().string("output") == DapTexts.UI_THREAD_RESUMED + LF }
        client.ok("terminate")
        client.awaitExit(0)
    }

    @Test
    fun exceptionsStopAtTheThrowPointOrEndTheScript() {
        val port = open()
        val client = connect(port)
        client.start("launch", json("program" to THROWS_PATH), filters = listOf("uncaught"))
        val stop = client.stopped("exception")
        assertEquals("Paused on exception", stop.string("description"))
        assertEquals(ScriptedHostBroker.THROWS_ERROR, stop.string("text"))
        val threadId = stop.int("threadId")!!
        // Q31.3 (a): the top frame is the throw point. zh-CN: Q31.3 (a): 栈顶就是抛出点.
        assertEquals(3, client.frames(threadId).first().int("line"))
        val info = client.ok("exceptionInfo", json("threadId" to threadId))
        assertEquals("TypeError", info.string("exceptionId"))
        assertEquals("unhandled", info.string("breakMode"))
        val details = info.obj("details")!!
        assertEquals("TypeError", details.string("typeName"))
        assertEquals("org.mozilla.javascript.EcmaError", details.string("javaClassName"))
        assertEquals("NullPointerException", details.array("innerException")!!.objects().single().string("typeName"))
        assertEquals("undefined", client.evaluate("value"))
        client.ok("continue", json("threadId" to threadId))
        assertEquals(ScriptedHostBroker.THROWS_ERROR + LF, client.output { it.string("category") == "stderr" }.string("output"))
        client.awaitExit(1)

        val unfiltered = connect(port)
        unfiltered.start("launch", json("program" to THROWS_PATH))
        assertEquals("before$LF", unfiltered.output().string("output"))
        assertEquals(ScriptedHostBroker.THROWS_ERROR + LF, unfiltered.output { it.string("category") == "stderr" }.string("output"))
        unfiltered.awaitExit(1)
        assertTrue(unfiltered.eventNames().none { it == "stopped" })
    }

    @Test
    fun restartRelaunchesWithoutEndingTheSession() {
        val scripted = ScriptedHostBroker()
        val client = connect(open(scripted))
        client.start("launch", json("program" to DEMO_PATH, "stopOnEntry" to true))
        assertEquals(2, client.stopped("entry").int("threadId"))
        client.ok("restart")
        val again = client.awaitEvent("stopped") { it.body().int("threadId") == 3 }.body()
        assertEquals("entry", again.string("reason"))
        assertEquals(2, scripted.calls(C.METHOD_TARGET_LAUNCH).size)
        assertEquals(1, scripted.calls(C.METHOD_TARGET_TERMINATE).size)
        assertEquals(C.TARGET_STATE_EXITED, scripted.targetState("rhino:2"))
        assertEquals(1, client.eventNames().count { it == "initialized" })
        assertTrue(client.eventNames().none { it == "terminated" || it == "exited" })
        client.ok("terminate")
        client.awaitExit(0)
        client.ok("disconnect")
    }

    @Test
    fun disconnectEndsALaunchedScript() {
        val scripted = ScriptedHostBroker()
        val client = connect(open(scripted))
        client.start("launch", json("program" to LOOP_PATH))
        client.awaitEvent("thread")
        client.ok("disconnect")
        assertEquals(true, scripted.awaitCall(C.METHOD_TARGET_DETACH)!!.arguments.boolean(F.TERMINATE_DEBUGGEE))
        assertEquals(C.TARGET_STATE_EXITED, scripted.targetState("rhino:2"))
    }

    @Test
    fun attachControlsOneRunningScriptAtATime() {
        val scripted = ScriptedHostBroker()
        val port = open(scripted)
        val first = connect(port)
        first.start("attach", json("targetName" to ScriptedHostBroker.BACKGROUND_NAME))
        val threads = first.ok("threads").array("threads")!!.objects()
        assertEquals(listOf(1), threads.map { it.int("id") })
        assertEquals("background-loop.js (script thread)", threads.single().string("name"))
        first.ok("pause", json("threadId" to 1))
        assertEquals(1, first.stopped("pause").int("threadId"))

        val second = connect(port)
        val taken = second.refused("attach", json("targetName" to ScriptedHostBroker.BACKGROUND_NAME), C.DEBUG_ERROR_ALREADY_CONTROLLED, 2001)
        assertEquals(true, taken.boolean("showUser"))

        first.ok("disconnect")
        val detach = scripted.awaitCall(C.METHOD_TARGET_DETACH)!!
        assertEquals(false, detach.arguments.boolean(F.TERMINATE_DEBUGGEE))
        assertEquals(C.TARGET_STATE_RUNNING, scripted.targetState("rhino:1"))
        assertNull(scripted.controllerOf("rhino:1"))

        second.ok("attach", json("targetName" to ScriptedHostBroker.BACKGROUND_NAME))
        second.awaitEvent("initialized")
        assertNotNull(scripted.controllerOf("rhino:1"))
    }

    @Test
    fun attachWaitsForAScriptToStart() {
        val scripted = ScriptedHostBroker()
        val port = open(scripted)
        val client = connect(port)
        val seq = client.request("attach", json("targetName" to "later-loop.js", "waitForTarget" to true, "waitTimeoutMs" to 5_000))
        assertNotNull(scripted.awaitCall(C.METHOD_TARGET_ATTACH))
        val targetId = scripted.spawn("later-loop.js")
        assertEquals(true, client.response(seq).boolean("success"))
        client.awaitEvent("initialized")
        assertNotNull(scripted.controllerOf(targetId))

        val late = connect(port)
        late.refused("attach", json("targetName" to "never.js", "waitForTarget" to true, "waitTimeoutMs" to 300), C.DEBUG_ERROR_WAIT_TIMEOUT, 2017)
    }

    @Test
    fun nodeTargetsCannotBeAttached() {
        // Launching a Node.js script goes through the relay (roadmap P3.7, NodeInspectorRelayTest); attaching to one
        // is refused before the host is asked.
        // zh-CN: 启动 Node.js 脚本经中继进行 (路线图 P3.7, NodeInspectorRelayTest); 附加到 Node.js 目标在询问宿主之前就被拒绝.
        val scripted = ScriptedHostBroker()
        val client = connect(open(scripted))
        client.refused("attach", json("targetId" to "node:5"), C.DEBUG_ERROR_NOT_ATTACHABLE, 2020)
            .also { assertEquals(DapTexts.NODE_NOT_ATTACHABLE.text, it.string("format")) }
        assertTrue(scripted.calls(C.METHOD_TARGET_ATTACH).isEmpty())
        assertFalse(client.eventNames().contains("initialized"))

        client.ok("launch", json("program" to DEMO_PATH))
        client.awaitEvent("initialized")
    }

    @Test
    fun brokerErrorsKeepTheirIds() {
        val scripted = ScriptedHostBroker()
        val client = connect(open(scripted))
        val missing = client.refused("launch", json("program" to "/sdcard/Scripts/missing.js"), C.DEBUG_ERROR_LAUNCH_FAILED, 2018)
        assertEquals("Cannot find the script /sdcard/Scripts/missing.js", missing.string("format"))
        assertEquals(true, missing.boolean("showUser"))

        client.start("launch", json("program" to LOOP_PATH))
        val threadId = client.awaitEvent("thread").body().int("threadId")!!
        val running = client.refused("stackTrace", json("threadId" to threadId), C.DEBUG_ERROR_NOT_STOPPED, 2004)
        assertEquals(DapTexts.NOT_STOPPED, running.string("format"))
        assertEquals(false, running.boolean("showUser"))
        client.refused("scopes", json("frameId" to 999), C.DEBUG_ERROR_NO_SUCH_FRAME, 2006)
        client.refused("variables", json("variablesReference" to 99_999), C.DEBUG_ERROR_NO_SUCH_REFERENCE, 2007)
        client.refused("source", json("sourceReference" to 4_242), C.DEBUG_ERROR_NO_SUCH_SOURCE, 2008)
        client.refused("stackTrace", JsonObject(emptyMap()), DapError.CODE_INVALID_REQUEST, DapError.ID_INVALID_REQUEST)

        scripted.on(C.METHOD_STACK_FRAMES) { ScriptedHostBroker.Answer.Error(C.ERROR_INTERNAL, "scripted failure") }
        client.refused("stackTrace", json("threadId" to threadId), C.ERROR_INTERNAL, 2022)
        scripted.on(C.METHOD_THREADS_LIST) { ScriptedHostBroker.Answer.Error("strange_code", "scripted failure") }
        client.refused("threads", null, "strange_code", DapMapping.ID_BROKER_OTHER)
        client.ok("terminate")
        client.awaitExit(0)
    }

    @Test
    fun hostEventsReachTheClient() {
        val scripted = ScriptedHostBroker()
        val client = connect(open(scripted))
        client.start("launch", json("program" to LOOP_PATH))
        val sessionId = scripted.awaitCall(C.METHOD_TARGET_LAUNCH)!!.sessionId
        client.awaitEvent("thread")

        val body = json(F.CATEGORY to C.OUTPUT_CATEGORY_CONSOLE, F.LEVEL to C.OUTPUT_LEVEL_WARN, F.OUTPUT to "careful")
        scripted.emit(C.DEBUG_EVENT_OUTPUT, "rhino:2", sessionId, body, dropped = 7)
        val notice = client.output()
        assertEquals("important", notice.string("category"))
        assertEquals(DapTexts.droppedEvents(7) + LF, notice.string("output"))
        val warning = client.output()
        assertEquals("stderr", warning.string("category"))
        assertEquals("careful$LF", warning.string("output"))

        scripted.emit(C.DEBUG_EVENT_BREAKPOINT_CHANGED, "rhino:2", sessionId, json(F.BREAKPOINT to json(F.ID to 77, F.VERIFIED to true, F.LINE to 4)))
        val changed = client.awaitEvent("breakpoint").body()
        assertEquals("changed", changed.string("reason"))
        val breakpoint = changed.obj("breakpoint")!!
        assertEquals(77, breakpoint.int("id"))
        assertEquals(true, breakpoint.boolean("verified"))
        assertEquals(4, breakpoint.int("line"))

        // D10 `debugger` statements arrive as a stop reason of their own. zh-CN: D10 的 `debugger` 语句以单独的停止原因到达.
        scripted.emit(C.DEBUG_EVENT_STOPPED, "rhino:2", sessionId, json(F.REASON to C.STOP_REASON_DEBUGGER_STATEMENT, F.THREAD_ID to 2, F.ALL_THREADS_STOPPED to true))
        val statement = client.stopped("pause")
        assertEquals("Paused on debugger statement", statement.string("description"))
        assertEquals(true, statement.boolean("allThreadsStopped"))
        client.ok("terminate")
        client.awaitExit(0)
    }

    @Test
    fun dataBreakpointsAreOfferedOnlyWithTheHostFeature() {
        // Roadmap P10.2d: the default scripted broker is a host before P10.2c (no `data_breakpoints`); one that lists the
        // reserved methods without the feature is treated the same way.
        // zh-CN: 路线图 P10.2d: 默认的可编程代理相当于 P10.2c 之前的宿主 (没有 `data_breakpoints`); 只列出保留方法而没有特性的代理同样处理.
        for (scripted in listOf(ScriptedHostBroker(), ScriptedHostBroker(methods = ScriptedHostBroker.DEFAULT_METHODS + C.RESERVED_METHODS))) {
            val client = TestDapClient(open(scripted)).also { clients += it }
            assertNull(client.initialize(supportsVariableType = true).obj("body")!!["supportsDataBreakpoints"])
            client.refused("dataBreakpointInfo", json("variablesReference" to 210, "name" to "count"), DapError.CODE_UNSUPPORTED_REQUEST, DapError.ID_UNSUPPORTED_REQUEST)
            client.refused("setDataBreakpoints", json("breakpoints" to emptyList<JsonObject>()), DapError.CODE_UNSUPPORTED_REQUEST, DapError.ID_UNSUPPORTED_REQUEST)
            assertTrue(scripted.calls(C.METHOD_BREAKPOINTS_DATA_INFO).isEmpty())
        }
    }

    @Test
    fun dataBreakpointsRoundTripThroughTheHost() {
        // Roadmap P10.2d: the scripted host answers the two data breakpoint methods as AutoJs6 does (protocol v1, "Data
        // Breakpoints") and sends the stop and the end of a watch as events.
        // zh-CN: 路线图 P10.2d: 可编程宿主按 AutoJs6 的方式 (协议 v1 "Data Breakpoints") 应答两个数据断点方法, 并以事件发送停下与监视结束.
        val scripted = ScriptedHostBroker(
            methods = ScriptedHostBroker.DEFAULT_METHODS + C.RESERVED_METHODS,
            features = ScriptedHostBroker.DEFAULT_FEATURES + C.FEATURE_DATA_BREAKPOINTS,
        )
        scripted.on(C.METHOD_BREAKPOINTS_DATA_INFO) { call ->
            val name = call.arguments.string(F.NAME)
            ScriptedHostBroker.Answer.Result(
                if (name == "count") {
                    json(F.DATA_ID to "rhino-2/data-1", F.DESCRIPTION to "count", F.ACCESS_TYPES to listOf(C.DATA_ACCESS_TYPE_WRITE))
                } else {
                    json(F.DATA_ID to JsonNull, F.DESCRIPTION to "Cannot watch $name: it is an accessor property", F.ACCESS_TYPES to emptyList<String>(), F.REASON to "accessor")
                },
            )
        }
        scripted.on(C.METHOD_BREAKPOINTS_SET_DATA) { call ->
            val answered = call.arguments.array(F.BREAKPOINTS)!!.objects().mapIndexed { index, entry ->
                when {
                    entry.string(F.ACCESS_TYPE) == C.DATA_ACCESS_TYPE_READ ->
                        json(F.ID to 91 + index, F.VERIFIED to false, F.REASON to C.BREAKPOINT_REASON_FAILED, F.MESSAGE to DapTexts.DATA_BREAKPOINT_UNSUPPORTED_ACCESS_TYPE)
                    entry.string(F.DATA_ID) == "rhino-2/data-1" -> json(F.ID to 91 + index, F.VERIFIED to true)
                    else -> json(F.ID to 91 + index, F.VERIFIED to false, F.REASON to C.BREAKPOINT_REASON_FAILED, F.MESSAGE to DapTexts.DATA_BREAKPOINT_UNKNOWN_DATA_ID)
                }
            }
            ScriptedHostBroker.Answer.Result(json(F.BREAKPOINTS to answered))
        }
        val port = open(scripted)
        val client = TestDapClient(port).also { clients += it }
        assertEquals(true, client.initialize(supportsVariableType = true).obj("body")!!.boolean("supportsDataBreakpoints"))
        client.start("launch", json("program" to DEMO_PATH)) {
            ok("setBreakpoints", json("source" to json("path" to DEMO_PATH), "breakpoints" to listOf(json("line" to 9))))
        }
        val threadId = client.stopped("breakpoint").int("threadId")!!
        val frameId = client.frames(threadId).first().int("id")!!
        val locals = client.ok("scopes", json("frameId" to frameId)).array("scopes")!!.objects().first().int("variablesReference")!!

        // A local variable: the same reference as in `variables`. zh-CN: 局部变量: 引用与 `variables` 相同.
        val watchable = client.ok("dataBreakpointInfo", json("variablesReference" to locals, "name" to "count", "frameId" to frameId))
        assertEquals("rhino-2/data-1", watchable.string("dataId"))
        assertEquals("count", watchable.string("description"))
        assertEquals(listOf("write"), watchable.array("accessTypes")!!.texts())
        assertEquals(false, watchable.boolean("canPersist"))
        assertEquals(json(F.VARIABLES_REFERENCE to locals, F.NAME to "count"), scripted.calls(C.METHOD_BREAKPOINTS_DATA_INFO).single().arguments)
        val accessor = client.ok("dataBreakpointInfo", json("variablesReference" to locals, "name" to "lazy"))
        assertEquals(JsonNull, accessor["dataId"])
        assertEquals("Cannot watch lazy: it is an accessor property", accessor.string("description"))
        // The expression form is answered by the plugin. zh-CN: 表达式形式由插件应答.
        val expression = client.ok("dataBreakpointInfo", json("name" to "count + 1", "frameId" to frameId))
        assertEquals(JsonNull, expression["dataId"])
        assertTrue(expression.string("description")!!.startsWith("Cannot watch count + 1:"))
        assertEquals(2, scripted.calls(C.METHOD_BREAKPOINTS_DATA_INFO).size)

        val placed = client.ok(
            "setDataBreakpoints",
            json(
                "breakpoints" to listOf(
                    json("dataId" to "rhino-2/data-1", "accessType" to "write", "condition" to "${'$'}newValue > 1", "hitCondition" to "2"),
                    json("dataId" to "rhino-2/data-9"),
                    json("dataId" to "rhino-2/data-1", "accessType" to "read"),
                ),
            ),
        ).array("breakpoints")!!.objects()
        assertEquals(listOf(91, 92, 93), placed.map { it.int("id") })
        assertEquals(listOf(true, false, false), placed.map { it.boolean("verified") })
        assertEquals(DapTexts.dataBreakpointMessage(DapTexts.DATA_BREAKPOINT_UNKNOWN_DATA_ID), placed[1].string("message"))
        assertEquals(DapTexts.dataBreakpointMessage(DapTexts.DATA_BREAKPOINT_UNSUPPORTED_ACCESS_TYPE), placed[2].string("message"))
        assertNull(placed[0]["line"])
        val sent = scripted.calls(C.METHOD_BREAKPOINTS_SET_DATA).single().arguments.array(F.BREAKPOINTS)!!.objects()
        assertEquals(
            json(F.DATA_ID to "rhino-2/data-1", F.ACCESS_TYPE to "write", F.CONDITION to "${'$'}newValue > 1", F.HIT_CONDITION to "2"),
            sent[0],
        )

        // The host's stop of a data breakpoint, sent as AutoJs6 would after a write. zh-CN: 宿主的数据断点停下, 按 AutoJs6 写入后的方式发送.
        val sessionId = scripted.awaitCall(C.METHOD_TARGET_LAUNCH)!!.sessionId
        scripted.emit(
            C.DEBUG_EVENT_STOPPED, "rhino:2", sessionId,
            json(
                F.REASON to C.STOP_REASON_DATA_BREAKPOINT, F.THREAD_ID to threadId, F.ALL_THREADS_STOPPED to true, F.TEXT to "count",
                F.DESCRIPTION to "Paused on data breakpoint: count was set to 2 at line 9", F.HIT_BREAKPOINT_IDS to listOf(91),
            ),
        )
        val stop = client.stopped("data breakpoint")
        assertEquals("count", stop.string("text"))
        assertEquals("Paused on data breakpoint: count was set to 2 at line 9", stop.string("description"))
        assertEquals(listOf("91"), stop.array("hitBreakpointIds")!!.texts())

        scripted.emit(
            C.DEBUG_EVENT_BREAKPOINT_CHANGED, "rhino:2", sessionId,
            json(F.REASON to "changed", F.BREAKPOINT to json(F.ID to 91, F.VERIFIED to false, F.REASON to C.BREAKPOINT_REASON_FAILED, F.MESSAGE to DapTexts.DATA_BREAKPOINT_GONE)),
        )
        val gone = client.awaitEvent("breakpoint").body()
        assertEquals("changed", gone.string("reason"))
        val ended = gone.obj("breakpoint")!!
        assertEquals(91, ended.int("id"))
        assertEquals(false, ended.boolean("verified"))
        assertEquals(DapTexts.dataBreakpointMessage(DapTexts.DATA_BREAKPOINT_GONE), ended.string("message"))
        client.ok("terminate")
        client.awaitExit(0)
    }

    @Test
    fun largePayloadsTravelThroughPipes() {
        val scripted = ScriptedHostBroker(maxInlineJsonBytes = 1_024)
        val client = connect(open(scripted))
        val big = buildString {
            append(ScriptedHostBroker.DEMO_TEXT)
            repeat(200) { append("// padding line ").append(it).append(LF) }
        }
        assertTrue(big.length > 3_000)
        client.start("launch", json("content" to big, "program" to "big.js", "stopOnEntry" to true))
        assertTrue(scripted.awaitCall(C.METHOD_TARGET_LAUNCH)!!.viaPipe)
        val threadId = client.stopped("entry").int("threadId")!!
        val source = client.frames(threadId).first().obj("source")!!
        assertEquals(DapMapping.MAX_ALL_VARIABLES + 1, client.variables(json("variablesReference" to threadId * 100 + 11)).size)
        assertEquals(big, client.ok("source", json("source" to source, "sourceReference" to source.int("sourceReference"))).string("content"))
        client.ok("terminate")
        client.awaitExit(0)
    }

    @Test
    fun aTunnelSessionDebugsLikeASocketSession() {
        // Roadmap P3.6: the same session over a development connection tunnel; requests arrive in parts of 512 bytes
        // and the client name of the tunnel stands in for a client that does not name itself.
        // zh-CN: 路线图 P3.6: 同一会话实现经开发连接隧道运行; 请求以 512 字节的分片到达, 客户端未自报名称时以隧道的客户端名称代替.
        val scripted = ScriptedHostBroker()
        val endpoint = openEndpoint(scripted)
        val tunnel = TestTunnel(endpoint, 77L, partBytes = 512).open("VS Code (development connection)")
        val client = TestDapClient(tunnel).also { clients += it }
        assertEquals(true, client.call("initialize", json("adapterID" to "autojs6", "linesStartAt1" to true, "supportsVariableType" to true)).boolean("success"))
        val demo = json("path" to DEMO_PATH)
        client.start("launch", json("program" to DEMO_PATH)) {
            val placed = ok("setBreakpoints", json("source" to demo, "breakpoints" to listOf(json("line" to 9)))).array("breakpoints")!!.objects()
            assertEquals(listOf(true), placed.map { it.boolean("verified") })
        }
        assertEquals("VS Code (development connection)", scripted.awaitCall(C.METHOD_TARGET_LAUNCH)!!.clientName)
        val threadId = client.stopped("breakpoint").int("threadId")!!
        assertEquals(listOf(threadId), client.ok("threads").array("threads")!!.objects().map { it.int("id") })
        assertEquals(9, client.frames(threadId).first().int("line"))
        client.ok("continue", json("threadId" to threadId))
        client.awaitExit(0)
        client.ok("disconnect")
        assertTrue("disconnect ends the tunnel", client.awaitEnd())
        assertNull(tunnel.closeFrame!!.getString(C.KEY_ERROR_CODE))
    }

    // Helpers. zh-CN: 辅助函数.

    private fun open(scripted: ScriptedHostBroker = ScriptedHostBroker()): Int = openEndpoint(scripted).dapPort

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

    /**
     * Launches or attaches, configures between `initialized` and `configurationDone` as DAP requires, then lets the
     * script run.
     * zh-CN: 启动或附加, 按 DAP 要求在 `initialized` 与 `configurationDone` 之间完成配置, 然后让脚本运行.
     */
    private fun TestDapClient.start(
        command: String,
        arguments: JsonObject,
        filters: List<String> = emptyList(),
        configure: TestDapClient.() -> Unit = {},
    ) {
        ok(command, arguments)
        awaitEvent("initialized")
        configure()
        ok("setExceptionBreakpoints", json("filters" to filters))
        ok("configurationDone")
    }

    private fun TestDapClient.ok(command: String, arguments: JsonObject? = null): JsonObject {
        val response = call(command, arguments)
        assertEquals("$command answered ${response.string("message")} ${response.obj("body")}", true, response.boolean("success"))
        return response.obj("body") ?: JsonObject(emptyMap())
    }

    /** The `error` of a refused request. zh-CN: 被拒请求的 `error`. */
    private fun TestDapClient.refused(command: String, arguments: JsonObject?, code: String, id: Int): JsonObject {
        val response = call(command, arguments)
        assertEquals("$command should fail: ${response.obj("body")}", false, response.boolean("success"))
        assertEquals(command, code, response.string("message"))
        val error = response.obj("body")!!.obj("error")!!
        assertEquals("$command error id", id, error.int("id"))
        return error
    }

    private fun TestDapClient.evaluate(expression: String, context: String = "repl", frameId: Int? = null): String =
        ok("evaluate", json("expression" to expression, "context" to context, "frameId" to frameId)).string("result")!!

    private fun TestDapClient.frames(threadId: Int): List<JsonObject> =
        ok("stackTrace", json("threadId" to threadId)).array("stackFrames")!!.objects()

    private fun TestDapClient.variables(arguments: JsonObject): List<JsonObject> = ok("variables", arguments).array("variables")!!.objects()

    private fun TestDapClient.stopped(reason: String): JsonObject {
        val body = awaitEvent("stopped").body()
        assertEquals("stopped: $body", reason, body.string("reason"))
        return body
    }

    /** The body of the next `output` event whose body [accept] takes. zh-CN: 下一个正文被 [accept] 接受的 `output` 事件的正文. */
    private fun TestDapClient.output(accept: (JsonObject) -> Boolean = { true }): JsonObject =
        awaitEvent("output") { accept(it.body()) }.body()

    private fun TestDapClient.awaitExit(exitCode: Int) {
        assertEquals(exitCode, awaitEvent("exited").body().int("exitCode"))
        awaitEvent("terminated")
    }

    private fun JsonObject.body(): JsonObject = obj("body") ?: JsonObject(emptyMap())

    private fun JsonArray.objects(): List<JsonObject> = map { it.jsonObject }

    private fun JsonArray.texts(): List<String> = map { it.jsonPrimitive.content }

    private companion object {

        val LIMITS = DapServerLimits(
            handshakeTimeoutMs = 10_000,
            writeStallTimeoutMs = 10_000,
            terminateGraceMs = 5_000,
            rejectReadTimeoutMs = 2_000,
            sweepIntervalMs = 100,
            lingerMs = 500,
        )

        val LF = Char(10).toString()

        /** Q232 A: how late the scripted host answers continues and steps. zh-CN: Q232 A: 脚本化宿主对继续与单步推迟应答的时间. */
        const val LATE_ANSWER_MS = 150L

        const val ROUNDS = 24

        val BACKSLASH = Char(92).toString()

        val QUOTED_PROBE = "${'"'}probe${'"'}"

        const val DEMO_PATH = "${ScriptedHostBroker.SCRIPTS_DIR}/${ScriptedHostBroker.DEMO_NAME}"

        const val LOOP_PATH = "${ScriptedHostBroker.SCRIPTS_DIR}/${ScriptedHostBroker.LOOP_NAME}"

        const val THROWS_PATH = "${ScriptedHostBroker.SCRIPTS_DIR}/${ScriptedHostBroker.THROWS_NAME}"

        val MAPPED_FLAGS = listOf(
            "supportsConfigurationDoneRequest", "supportsConditionalBreakpoints", "supportsHitConditionalBreakpoints",
            "supportsLogPoints", "supportsEvaluateForHovers", "supportsClipboardContext", "supportsSetVariable",
            "supportsRestartRequest", "supportsTerminateRequest", "supportTerminateDebuggee",
            "supportsDelayedStackTraceLoading", "supportsExceptionInfoRequest", "supportsCompletionsRequest",
            "supportsBreakpointLocationsRequest",
        )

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

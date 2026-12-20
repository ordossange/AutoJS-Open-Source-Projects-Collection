package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.BrokerInfo
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract as C
import org.autojs.plugin.debug.adapter.api.DebugAdapterFields as F
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Roadmap P3.3: the pure parts of the request mapping (arguments, bodies, error ids) that the end-to-end test on a
 * device does not reach: zero-based positions, refusals, broker features that are missing, odd broker answers.
 * zh-CN: 路线图 P3.3: 请求映射中设备端到端测试覆盖不到的纯函数部分 (参数, 事件体, 错误编号): 从 0 起算的位置, 拒绝, 代理未声明的特性, 不寻常的代理应答.
 */
class DapMappingTest {

    private val bare = BrokerInfo()

    private val full = BrokerInfo(
        features = setOf(C.FEATURE_JUST_MY_CODE, C.FEATURE_UI_THREAD_PAUSE),
        exceptionFilters = listOf(C.EXCEPTION_FILTER_ALL, C.EXCEPTION_FILTER_UNCAUGHT),
        evaluateContexts = setOf(C.EVALUATE_CONTEXT_HOVER, C.EVALUATE_CONTEXT_WATCH, C.EVALUATE_CONTEXT_CLIPBOARD),
    )

    private val zeroBased = DapPositions(linesStartAt1 = false, columnsStartAt1 = false)

    private val typed = DapClientInfo(supportsVariableType = true)

    @Test
    fun launchPassesTheProgramAndTheAnnouncedOptions() {
        val plan = DapMapping.launch(
            json(
                "program" to "/sdcard/Scripts/a.js", "engine" to C.ENGINE_RHINO, "stopOnEntry" to true, "stopAllThreads" to false,
                "justMyCode" to true, "uiThreadPauseTimeoutMs" to 0, "localRoot" to "D:/work",
            ),
            full,
        ) as DebugStart.Plan
        assertEquals(C.METHOD_TARGET_LAUNCH, plan.method)
        assertTrue(plan.terminateOnDisconnect)
        val expected = json(
            F.PROGRAM to "/sdcard/Scripts/a.js", F.ENGINE to C.ENGINE_RHINO, F.STOP_ON_ENTRY to true, F.STOP_ALL_THREADS to false,
            F.JUST_MY_CODE to true, F.UI_THREAD_PAUSE_TIMEOUT_MS to 0,
        )
        assertEquals(expected, plan.arguments)
        // Without the broker features the options are left out instead of failing. zh-CN: 代理未声明特性时省略选项, 不报错.
        val plain = DapMapping.launch(json("program" to "a.js", "justMyCode" to true, "uiThreadPauseTimeoutMs" to 500), bare) as DebugStart.Plan
        assertEquals(json(F.PROGRAM to "a.js"), plain.arguments)
    }

    @Test
    fun launchNamesTextSourcesAfterTheProgram() {
        val named = DapMapping.launch(json("content" to "log(1)", "program" to "D:/work/sub/b.js", "terminateOnDisconnect" to false), bare) as DebugStart.Plan
        assertEquals(json(F.CONTENT to "log(1)", F.NAME to "b.js"), named.arguments)
        assertFalse(named.terminateOnDisconnect)
        val windows = DapMapping.launch(json("content" to "", "program" to "C:" + BACKSLASH + "x" + BACKSLASH + "c.js"), bare) as DebugStart.Plan
        assertEquals("c.js", windows.arguments[F.NAME]?.jsonPrimitive?.content)
        val anonymous = DapMapping.launch(json("content" to "1"), bare) as DebugStart.Plan
        assertEquals("script.js", anonymous.arguments[F.NAME]?.jsonPrimitive?.content)
        val project = DapMapping.launch(json("project" to "/sdcard/Scripts/p", "program" to "main.js"), bare) as DebugStart.Plan
        assertEquals(json(F.PROJECT to "/sdcard/Scripts/p"), project.arguments)
    }

    @Test
    fun launchPassesNodeOnlyWhenTheBrokerLaunchesIt() {
        // Roadmap P3.7: without `node_launch` the plugin explains instead of waiting for the broker's refusal.
        // zh-CN: 路线图 P3.7: 没有 `node_launch` 时由插件说明原因, 不等代理拒绝.
        val refused = (DapMapping.launch(json("program" to "a.js", "engine" to C.ENGINE_NODE), full) as DebugStart.Refused).error
        assertEquals(DapTexts.NODE_LAUNCH_UNAVAILABLE, refused)
        assertEquals(C.DEBUG_ERROR_ENGINE_UNAVAILABLE, refused.code)
        val node = BrokerInfo(features = setOf(C.FEATURE_NODE_LAUNCH))
        val plan = DapMapping.launch(json("program" to "/sdcard/Scripts/a.mjs", "engine" to C.ENGINE_NODE), node) as DebugStart.Plan
        assertEquals(json(F.PROGRAM to "/sdcard/Scripts/a.mjs", F.ENGINE to C.ENGINE_NODE), plan.arguments)
    }

    @Test
    fun launchRefusesWhatItCannotMap() {
        for (arguments in listOf(
            json("stopOnEntry" to true),
            json("program" to "a.js", "engine" to "v8"),
            json("program" to 7),
            json("program" to "a.js", "stopOnEntry" to "yes"),
            json("program" to "a.js", "uiThreadPauseTimeoutMs" to -1),
        )) {
            val error = (DapMapping.launch(arguments, full) as DebugStart.Refused).error
            assertEquals(arguments.toString(), DapError.CODE_INVALID_REQUEST, error.code)
            assertEquals(DapError.ID_INVALID_REQUEST, error.id)
        }
    }

    @Test
    fun wholeDecimalsPassAsIntegers() {
        // Decision T302 (gap G1): LSP4IJ sends a child session's uiThreadPauseTimeoutMs as 60000.0; a fraction is still refused.
        // zh-CN: 决策 T302 (缺口 G1): LSP4IJ 把子会话的 uiThreadPauseTimeoutMs 发成 60000.0; 非整值仍被拒绝.
        val launch = DapMapping.launch(json("program" to "a.js", "uiThreadPauseTimeoutMs" to 60000.0), full) as DebugStart.Plan
        assertEquals(json(F.PROGRAM to "a.js", F.UI_THREAD_PAUSE_TIMEOUT_MS to 60_000L), launch.arguments)
        val text = "{\"targetName\":\"a.js\",\"waitForTarget\":true,\"waitTimeoutMs\":6e4,\"uiThreadPauseTimeoutMs\":0.0}"
        val attach = DapMapping.attach(DapJson.parseToJsonElement(text).jsonObject, full) as DebugStart.Plan
        assertEquals(
            json(F.TARGET_NAME to "a.js", F.WAIT_FOR_TARGET to true, F.WAIT_TIMEOUT_MS to 60_000L, F.UI_THREAD_PAUSE_TIMEOUT_MS to 0L),
            attach.arguments,
        )
        for ((arguments, key) in listOf(
            json("program" to "a.js", "uiThreadPauseTimeoutMs" to 1.5) to "uiThreadPauseTimeoutMs",
            json("program" to "a.js", "uiThreadPauseTimeoutMs" to 1e19) to "uiThreadPauseTimeoutMs",
        )) {
            val error = (DapMapping.launch(arguments, full) as DebugStart.Refused).error
            assertEquals(arguments.toString(), DapError.ID_INVALID_REQUEST, error.id)
            assertTrue(error.text, error.text.contains("$key must be an integer"))
        }
        val fraction = (DapMapping.attach(json("targetName" to "a.js", "waitForTarget" to true, "waitTimeoutMs" to 2.5), bare) as DebugStart.Refused).error
        assertTrue(fraction.text, fraction.text.contains("waitTimeoutMs must be an integer"))
    }

    @Test
    fun attachCapsTheWaitAndRefusesNodeTargets() {
        val plan = DapMapping.attach(json("targetName" to "a.js", "waitForTarget" to true, "waitTimeoutMs" to 10 * C.MAX_TARGET_WAIT_MS), bare) as DebugStart.Plan
        assertEquals(C.METHOD_TARGET_ATTACH, plan.method)
        assertFalse(plan.terminateOnDisconnect)
        assertEquals(json(F.TARGET_NAME to "a.js", F.WAIT_FOR_TARGET to true, F.WAIT_TIMEOUT_MS to C.MAX_TARGET_WAIT_MS), plan.arguments)
        // An id wins over a name; a wait timeout without waitForTarget is ignored. zh-CN: id 优先于名字; 没有 waitForTarget 时忽略等待时长.
        val byId = DapMapping.attach(json("targetId" to "rhino:3", "targetName" to "a.js", "waitTimeoutMs" to 5), bare) as DebugStart.Plan
        assertEquals(json(F.TARGET_ID to "rhino:3"), byId.arguments)
        assertEquals(DapTexts.NODE_NOT_ATTACHABLE, (DapMapping.attach(json("targetId" to "node:1"), bare) as DebugStart.Refused).error)
        val zero = (DapMapping.attach(json("waitForTarget" to true, "waitTimeoutMs" to 0), bare) as DebugStart.Refused).error
        assertEquals(DapError.CODE_INVALID_REQUEST, zero.code)
    }

    @Test
    fun childSessionsReachTheBrokerOnlyWhenBothSidesSupportThem() {
        // Roadmap P3.8. zh-CN: 路线图 P3.8.
        val arguments = json(
            "program" to "/sdcard/Scripts/a.js", "childSessions" to true, "debugChildScripts" to true, "host" to "192.0.2.1",
            "token" to "t", "localRoot" to "D:/work", "remoteRoot" to "/sdcard/Scripts", "stopOnEntry" to true,
        )
        val available = DapMapping.launch(arguments, bare, children = ChildSessionSupport.AVAILABLE) as DebugStart.Plan
        assertEquals(true, available.arguments[F.CHILD_SESSIONS]?.jsonPrimitive?.content?.toBooleanStrict())
        assertTrue(available.childSessions)
        assertNull(available.childFallback)
        assertEquals(
            setOf("childSessions", "debugChildScripts", "host", "token", "localRoot", "remoteRoot"),
            available.childConfiguration.keys,
        )
        assertFalse("the plan never prints the token", available.toString().contains("token"))
        for (missing in listOf(ChildSessionSupport.CLIENT_LACKS_START_DEBUGGING, ChildSessionSupport.HOST_LACKS_CHILD_SESSIONS)) {
            val fallback = DapMapping.launch(arguments, bare, children = missing) as DebugStart.Plan
            assertNull(fallback.arguments[F.CHILD_SESSIONS])
            assertFalse(fallback.childSessions)
            assertEquals(missing, fallback.childFallback)
            assertTrue(fallback.childConfiguration.isEmpty())
        }
        // Not asked for: no fallback notice. zh-CN: 没有要求时不提示回落.
        val merged = DapMapping.attach(json("targetId" to "rhino:2"), bare, children = ChildSessionSupport.CLIENT_LACKS_START_DEBUGGING) as DebugStart.Plan
        assertNull(merged.childFallback)
        val start = DapMapping.startDebuggingArguments(available.childConfiguration, "rhino:5", "child.js")
        assertEquals("attach", start["request"]?.jsonPrimitive?.content)
        val configuration = start["configuration"] as JsonObject
        assertEquals("rhino:5", configuration["targetId"]?.jsonPrimitive?.content)
        assertEquals("child.js", configuration["name"]?.jsonPrimitive?.content)
        assertEquals("192.0.2.1", configuration["host"]?.jsonPrimitive?.content)
    }

    @Test
    fun exceptionFiltersKeepOnlyAnnouncedOnesInRequestOrder() {
        val arguments = json(
            "filters" to listOf(C.EXCEPTION_FILTER_UNCAUGHT, "future", C.EXCEPTION_FILTER_UNCAUGHT),
            "filterOptions" to listOf(json("filterId" to C.EXCEPTION_FILTER_ALL), json("filterId" to "other")),
        )
        assertEquals(json(F.FILTERS to listOf(C.EXCEPTION_FILTER_UNCAUGHT, C.EXCEPTION_FILTER_ALL)), DapMapping.exceptionFiltersArguments(arguments, full))
        assertEquals(json(F.FILTERS to emptyList<String>()), DapMapping.exceptionFiltersArguments(arguments, bare))
    }

    @Test
    fun evaluateContextsFallBackToRepl() {
        assertEquals(C.EVALUATE_CONTEXT_HOVER, DapMapping.evaluateContext("hover", full))
        assertEquals(C.EVALUATE_CONTEXT_WATCH, DapMapping.evaluateContext("watch", full))
        assertEquals(C.EVALUATE_CONTEXT_CLIPBOARD, DapMapping.evaluateContext("clipboard", full))
        // Q58: hover is refused (null) rather than run as repl when the broker cannot promise no side effects.
        // zh-CN: Q58: 代理不能保证无副作用时悬停被拒绝 (null), 不按 repl 运行.
        assertNull(DapMapping.evaluateContext("hover", bare))
        for (context in listOf("watch", "clipboard", "variables", "repl", null, "future")) {
            assertEquals("$context", C.EVALUATE_CONTEXT_REPL, DapMapping.evaluateContext(context, bare))
        }
    }

    @Test
    fun zeroBasedClientsGetShiftedPositions() {
        val arguments = json(
            "source" to json("path" to "/sdcard/Scripts/a.js"),
            "breakpoints" to listOf(
                json("line" to 0, "column" to 0, "condition" to "x > 1", "hitCondition" to " ", "logMessage" to ""),
                json("column" to 4),
            ),
        )
        val host = DapMapping.setBreakpointsArguments(arguments, zeroBased).getOrThrow()
        assertEquals(json(F.PATH to "/sdcard/Scripts/a.js"), host.obj(F.SOURCE))
        assertEquals(listOf(json(F.LINE to 1, F.COLUMN to 1, F.CONDITION to "x > 1")), host.array(F.BREAKPOINTS)!!.objects())
        val placed = DapMapping.breakpointsBody(
            json(F.BREAKPOINTS to listOf(json(F.ID to 4, F.VERIFIED to true, F.LINE to 3, F.COLUMN to 2, F.REASON to "odd"))),
            zeroBased,
        ).array("breakpoints")!!.objects().single()
        assertEquals(json("id" to 4, "verified" to true, "line" to 2, "column" to 1), placed)
        val completions = DapMapping.completionsArguments(json("text" to "a.b", "column" to 3, "line" to 0), zeroBased).getOrThrow()
        assertEquals(json(F.TEXT to "a.b", F.COLUMN to 4, F.LINE to 1), completions)
    }

    @Test
    fun legacyLinesStillPlaceBreakpoints() {
        val host = DapMapping.setBreakpointsArguments(json("source" to json("name" to "a.js"), "lines" to listOf(3, "4", 5)), DapPositions()).getOrThrow()
        assertEquals(listOf(3, 5), host.array(F.BREAKPOINTS)!!.objects().map { it.int(F.LINE) })
        assertTrue(DapMapping.setBreakpointsArguments(json("source" to json("sourceReference" to 0)), DapPositions()).isFailure)
    }

    @Test
    fun sourcesPreferTheReference() {
        assertEquals(json(F.SOURCE_REFERENCE to 9), DapMapping.sourceArguments(json("sourceReference" to 9, "source" to json("path" to "/a.js"))).getOrThrow())
        assertEquals(json(F.SOURCE_REFERENCE to 8), DapMapping.sourceArguments(json("sourceReference" to 0, "source" to json("sourceReference" to 8))).getOrThrow())
        assertEquals(json(F.SOURCE to json(F.PATH to "/a.js")), DapMapping.sourceArguments(json("source" to json("path" to "/a.js"))).getOrThrow())
        assertTrue(DapMapping.sourceArguments(json()).isFailure)
        val client = DapMapping.clientSource(json(F.NAME to "x.js", F.SOURCE_REFERENCE to 0, F.ORIGIN to C.SOURCE_ORIGIN_EVAL, F.INTERNAL to false))
        assertEquals(json("name" to "x.js", "origin" to "eval code"), client)
    }

    @Test
    fun textLaunchesMapTheirSourceBackToTheProgram() {
        val program = "C:" + BACKSLASH + "work" + BACKSLASH + "demo.js"
        val plan = DapMapping.launch(json("content" to "log(1)", "program" to program), bare) as DebugStart.Plan
        assertEquals(json(F.CONTENT to "log(1)", F.NAME to "demo.js"), plan.arguments)
        val paths = plan.paths
        // Roadmap P3.4: the text source comes back as the client's file, without a sourceReference.
        // zh-CN: 路线图 P3.4: 文本源换回客户端的文件, 不带 sourceReference.
        val text = json(F.NAME to "demo.js", F.SOURCE_REFERENCE to 3, F.ORIGIN to C.SOURCE_ORIGIN_REMOTE, F.INTERNAL to false)
        assertEquals(json("name" to "demo.js", "path" to program, "origin" to "AutoJs6 text source"), DapMapping.clientSource(text, paths))
        val frames = DapMapping.stackTraceBody(
            json(
                F.STACK_FRAMES to listOf(
                    json(F.ID to 1, F.NAME to "main", F.SOURCE to text, F.LINE to 2, F.COLUMN to 1),
                    json(
                        F.ID to 2, F.NAME to "require", F.LINE to 9, F.COLUMN to 1, F.PRESENTATION_HINT to "subtle",
                        F.SOURCE to json(F.NAME to "demo.js", F.SOURCE_REFERENCE to 4, F.ORIGIN to C.SOURCE_ORIGIN_BUILTIN, F.INTERNAL to true),
                    ),
                ),
            ),
            DapPositions(), paths,
        ).array("stackFrames")!!.objects()
        assertEquals(program, frames[0].obj("source")!!.string("path"))
        // Built-in modules keep their reference and stay de-emphasized even when their display name matches.
        // zh-CN: 内置模块即使显示名相同也保留引用, 并保持置灰.
        assertEquals(
            json("name" to "demo.js", "sourceReference" to 4, "origin" to "AutoJs6 built-in module", "presentationHint" to "deemphasize"),
            frames[1].obj("source"),
        )
        assertEquals("subtle", frames[1].string("presentationHint"))
        // Client paths of the text source go to the broker as its name. zh-CN: 文本源的客户端路径以源名发给代理.
        val host = DapMapping.setBreakpointsArguments(json("source" to json("path" to "c:/WORK/demo.js", "name" to "demo.js"), "breakpoints" to listOf(json("line" to 2))), DapPositions(), paths).getOrThrow()
        assertEquals(json(F.NAME to "demo.js"), host.obj(F.SOURCE))
        assertEquals(json(F.SOURCE to json(F.NAME to "demo.js")), DapMapping.sourceArguments(json("source" to json("path" to program)), paths).getOrThrow())
        assertEquals(json(F.SOURCE_REFERENCE to 3), DapMapping.sourceArguments(json("sourceReference" to 3, "source" to json("path" to program)), paths).getOrThrow())
        // No program or a relative one names no client file: no entry; a file launch maps nothing.
        // zh-CN: 没有 program 或 program 为相对路径时不指向客户端文件, 不加条目; 文件启动不做映射.
        assertSame(DapSourcePaths.NONE, (DapMapping.launch(json("content" to "1"), bare) as DebugStart.Plan).paths)
        assertSame(DapSourcePaths.NONE, (DapMapping.launch(json("content" to "1", "program" to "demo.js"), bare) as DebugStart.Plan).paths)
        assertSame(DapSourcePaths.NONE, (DapMapping.launch(json("content" to "1", "program" to "C:demo.js"), bare) as DebugStart.Plan).paths)
        assertSame(DapSourcePaths.NONE, (DapMapping.launch(json("program" to "/sdcard/a.js"), bare) as DebugStart.Plan).paths)
        val unc = BACKSLASH + BACKSLASH + "server" + BACKSLASH + "demo.js"
        assertEquals(json(F.NAME to "demo.js"), DapMapping.hostSource(json("path" to unc), (DapMapping.launch(json("content" to "1", "program" to unc), bare) as DebugStart.Plan).paths))
    }

    @Test
    fun aHostWithSourceNamesGetsTextSourcesByTheirFullName() {
        // Roadmap Q104 B. zh-CN: 路线图 Q104 B.
        val names = BrokerInfo(features = setOf(C.FEATURE_SOURCE_NAMES))
        val program = "C:" + BACKSLASH + "work" + BACKSLASH + "demo.js"
        val paths = (DapMapping.launch(json("content" to "log(1)", "program" to program), names) as DebugStart.Plan).paths
        val host = DapMapping.setBreakpointsArguments(json("source" to json("path" to program, "name" to "demo.js"), "breakpoints" to listOf(json("line" to 2))), DapPositions(), paths).getOrThrow()
        assertEquals(json(F.SOURCE_NAME to "demo.js"), host.obj(F.SOURCE))
        val text = json(F.NAME to "demo.js", F.SOURCE_NAME to "demo.js", F.SOURCE_REFERENCE to 3, F.ORIGIN to C.SOURCE_ORIGIN_REMOTE, F.INTERNAL to false)
        assertEquals(program, DapMapping.clientSource(text, paths).string("path"))
        val other = json(F.NAME to "demo.js", F.SOURCE_NAME to "\$remote/lib/demo.js", F.SOURCE_REFERENCE to 4, F.ORIGIN to C.SOURCE_ORIGIN_REMOTE, F.INTERNAL to false)
        assertEquals("a source that only shares the display name keeps its reference", 4, DapMapping.clientSource(other, paths).int("sourceReference"))
        // A file source sends its path whatever the feature says. zh-CN: 文件源无论有无特性都发送路径.
        assertEquals(json(F.PATH to "/sdcard/a.js"), DapMapping.hostSource(json("path" to "/sdcard/a.js"), paths))
    }

    @Test
    fun nodeLaunchesAskForTheirRhinoChildrenWhenTheHostOffersThem() {
        // Roadmap Q99 B. zh-CN: 路线图 Q99 B.
        val node = BrokerInfo(features = setOf(C.FEATURE_NODE_LAUNCH, C.FEATURE_NODE_CHILD_TARGETS))
        val explicit = DapMapping.launch(json("program" to "/sdcard/a.mjs", "engine" to C.ENGINE_NODE), node) as DebugStart.Plan
        assertEquals(true, explicit.arguments[F.NODE_CHILD_TARGETS]?.jsonPrimitive?.content?.toBooleanStrict())
        val auto = DapMapping.launch(json("program" to "/sdcard/a.mjs"), node) as DebugStart.Plan
        assertEquals("AutoJs6 decides the engine of auto", true, auto.arguments[F.NODE_CHILD_TARGETS]?.jsonPrimitive?.content?.toBooleanStrict())
        val rhino = DapMapping.launch(json("program" to "/sdcard/a.js", "engine" to C.ENGINE_RHINO), node) as DebugStart.Plan
        assertNull(rhino.arguments[F.NODE_CHILD_TARGETS])
        val old = DapMapping.launch(json("program" to "/sdcard/a.mjs", "engine" to C.ENGINE_NODE), BrokerInfo(features = setOf(C.FEATURE_NODE_LAUNCH))) as DebugStart.Plan
        assertNull("an older host is not asked", old.arguments[F.NODE_CHILD_TARGETS])
    }

    @Test
    fun launchesSayHowLongANodeScriptWaitsForAFrontEnd() {
        // Roadmap Q235 / Q236. zh-CN: 路线图 Q235 / Q236.
        val node = BrokerInfo(features = setOf(C.FEATURE_NODE_LAUNCH))
        fun wait(vararg pairs: Pair<String, Any?>): Long? {
            val plan = DapMapping.launch(json("program" to "/sdcard/a.mjs", *pairs), node) as DebugStart.Plan
            return plan.arguments[F.INSPECTOR_WAIT_FOR_FRONTEND_TIMEOUT_MS]?.jsonPrimitive?.content?.toLong()
        }
        assertEquals(120_000L, wait("engine" to C.ENGINE_NODE, "waitForFrontendTimeoutMs" to 120_000))
        assertEquals("AutoJs6 decides the engine of auto", 120_000L, wait("waitForFrontendTimeoutMs" to 120_000))
        assertEquals("whole-valued decimals count as integers (T302)", 120_000L, wait("waitForFrontendTimeoutMs" to 120_000.0))
        assertEquals("AutoJs6 caps the value", 3_600_000L, wait("waitForFrontendTimeoutMs" to 3_600_000))
        assertNull("without it AutoJs6 uses its default", wait("engine" to C.ENGINE_NODE))
        assertNull(wait("engine" to C.ENGINE_NODE, "waitForFrontendTimeoutMs" to 0))
        assertNull("a Rhino script does not wait", wait("engine" to C.ENGINE_RHINO, "waitForFrontendTimeoutMs" to 120_000))
        for ((value, reason) in listOf<Pair<Any, String>>(-1 to "must not be negative", "120000" to "must be an integer", 0.5 to "must be an integer")) {
            val refused = DapMapping.launch(json("program" to "/sdcard/a.mjs", "waitForFrontendTimeoutMs" to value), node) as DebugStart.Refused
            assertEquals(DapTexts.invalidRequest("waitForFrontendTimeoutMs $reason"), refused.error)
        }
        // A child session attaches and never starts a Node.js script. zh-CN: 子会话只附加, 不会启动 Node.js 脚本.
        assertFalse("waitForFrontendTimeoutMs" in DapMapping.CHILD_CONFIGURATION_KEYS)
    }

    @Test
    fun fileLaunchesSendMappedProgramsAndProjects() {
        val roots = arrayOf<Pair<String, Any?>>("localRoot" to "D:" + BACKSLASH + "proj", "remoteRoot" to "/sdcard/Scripts/proj")
        val program = DapMapping.launch(json("program" to "d:/proj/main.js", *roots), bare) as DebugStart.Plan
        assertEquals(json(F.PROGRAM to "/sdcard/Scripts/proj/main.js"), program.arguments)
        val project = DapMapping.launch(json("project" to "D:" + BACKSLASH + "proj", *roots), bare) as DebugStart.Plan
        assertEquals(json(F.PROJECT to "/sdcard/Scripts/proj"), project.arguments)
        // Device paths and names that map to a text source go unchanged. zh-CN: 设备路径与换成文本源名的路径原样发送.
        val device = DapMapping.launch(json("program" to "/sdcard/Scripts/other.js", *roots), bare) as DebugStart.Plan
        assertEquals(json(F.PROGRAM to "/sdcard/Scripts/other.js"), device.arguments)
        val text = DapMapping.launch(json("program" to "D:/x.js", "pathMappings" to listOf(json("localPath" to "D:/x.js", "remoteName" to "x.js"))), bare) as DebugStart.Plan
        assertEquals(json(F.PROGRAM to "D:/x.js"), text.arguments)
    }

    @Test
    fun rootsAndPathMappingsMapFilesBothWays() {
        val plan = DapMapping.attach(
            json(
                "targetName" to "main.js", "localRoot" to "D:/proj", "remoteRoot" to "/sdcard/Scripts/proj",
                "pathMappings" to listOf(json("localPath" to "D:/shared/u.js", "remoteName" to "/sdcard/lib/u.js")),
            ),
            bare, primaryStorage = "/storage/emulated/0",
        ) as DebugStart.Plan
        assertEquals(json(F.TARGET_NAME to "main.js"), plan.arguments)
        val paths = plan.paths
        val host = DapMapping.setBreakpointsArguments(json("source" to json("path" to "D:/proj/lib/m.js")), DapPositions(), paths).getOrThrow()
        assertEquals(json(F.PATH to "/sdcard/Scripts/proj/lib/m.js"), host.obj(F.SOURCE))
        val shared = DapMapping.breakpointLocationsArguments(json("source" to json("path" to "D:/shared/u.js"), "line" to 1), DapPositions(), paths).getOrThrow()
        assertEquals(json(F.PATH to "/sdcard/lib/u.js"), shared.obj(F.SOURCE))
        // A path outside the roots goes unchanged. zh-CN: 根目录以外的路径原样发送.
        val outside = DapMapping.setBreakpointsArguments(json("source" to json("path" to "/sdcard/other.js")), DapPositions(), paths).getOrThrow()
        assertEquals(json(F.PATH to "/sdcard/other.js"), outside.obj(F.SOURCE))
        val placed = DapMapping.breakpointsBody(
            json(
                F.BREAKPOINTS to listOf(
                    json(
                        F.ID to 1, F.VERIFIED to true, F.LINE to 3,
                        F.SOURCE to json(F.NAME to "m.js", F.PATH to "/storage/emulated/0/Scripts/proj/lib/m.js", F.ORIGIN to C.SOURCE_ORIGIN_FILE),
                    ),
                ),
            ),
            DapPositions(), paths,
        ).array("breakpoints")!!.objects().single()
        assertEquals(json("name" to "m.js", "path" to "D:/proj/lib/m.js"), placed.obj("source"))
        val output = DapMapping.outputBody(
            json(F.OUTPUT to "x", F.SOURCE to json(F.NAME to "u.js", F.PATH to "/storage/emulated/0/lib/u.js", F.ORIGIN to C.SOURCE_ORIGIN_FILE), F.LINE to 1),
            DapPositions(), paths,
        )!!
        assertEquals("D:/shared/u.js", output.obj("source")!!.string("path"))
        val event = DapMapping.breakpointEventBody(
            json(F.BREAKPOINT to json(F.ID to 2, F.VERIFIED to false, F.SOURCE to json(F.NAME to "x.js", F.PATH to "/storage/emulated/0/x.js"))),
            DapPositions(), paths,
        )!!
        assertEquals("/storage/emulated/0/x.js", event.obj("breakpoint")!!.obj("source")!!.string("path"))
    }

    @Test
    fun pathMappingsEntriesNeedBothFields() {
        for (entries in listOf(listOf(json("localPath" to "D:/a.js")), listOf(json("remoteName" to "a.js")), listOf("D:/a.js"), listOf(json("localPath" to "", "remoteName" to "a.js")))) {
            val error = (DapMapping.launch(json("program" to "/sdcard/a.js", "pathMappings" to entries), bare) as DebugStart.Refused).error
            assertEquals(entries.toString(), DapError.CODE_INVALID_REQUEST, error.code)
        }
        assertEquals(DapError.CODE_INVALID_REQUEST, (DapMapping.attach(json("targetName" to "a.js", "pathMappings" to "D:/a.js"), bare) as DebugStart.Refused).error.code)
        // An empty table and a lone root map nothing. zh-CN: 空表与单独的根目录不做映射.
        assertSame(DapSourcePaths.NONE, (DapMapping.attach(json("pathMappings" to emptyList<Any>(), "remoteRoot" to "/sdcard"), bare) as DebugStart.Plan).paths)
    }

    @Test
    fun loadedSourcesAreMappedLikeFrames() {
        val paths = (DapMapping.launch(json("content" to "1", "program" to "/home/u/demo.js"), bare) as DebugStart.Plan).paths
        val sources = DapMapping.loadedSourcesBody(
            json(
                F.SOURCES to listOf(
                    json(F.NAME to "demo.js", F.SOURCE_REFERENCE to 1, F.ORIGIN to C.SOURCE_ORIGIN_REMOTE),
                    json(F.NAME to "a.js", F.PATH to "/storage/emulated/0/a.js", F.ORIGIN to C.SOURCE_ORIGIN_FILE),
                    "odd",
                ),
            ),
            paths,
        ).array("sources")!!.objects()
        assertEquals(listOf(json("name" to "demo.js", "path" to "/home/u/demo.js", "origin" to "AutoJs6 text source"), json("name" to "a.js", "path" to "/storage/emulated/0/a.js")), sources)
        assertEquals(json("sources" to emptyList<Any>()), DapMapping.loadedSourcesBody(json(), paths))
        val loaded = DapMapping.loadedSourceBody(json(F.REASON to C.CHANGE_REASON_NEW, F.SOURCE to json(F.NAME to "demo.js", F.SOURCE_REFERENCE to 1, F.ORIGIN to C.SOURCE_ORIGIN_REMOTE)), paths)
        assertEquals(json("reason" to "new", "source" to json("name" to "demo.js", "path" to "/home/u/demo.js", "origin" to "AutoJs6 text source")), loaded)
        assertNull(DapMapping.loadedSourceBody(json(F.REASON to "future", F.SOURCE to json(F.NAME to "a.js")), paths))
        assertNull(DapMapping.loadedSourceBody(json(F.REASON to C.CHANGE_REASON_REMOVED), paths))
    }

    @Test
    fun variablesShowTypesOnlyToClientsThatAskForThem() {
        val host = json(F.NAME to "lazy", F.VALUE to "[Getter]", F.TYPE to "function", F.READ_ONLY to true, F.VARIABLES_REFERENCE to 0)
        val withType = DapMapping.variable(host, typed)
        assertEquals("function", withType.string("type"))
        assertEquals(listOf("readOnly"), withType.obj("presentationHint")!!.array("attributes")!!.texts())
        assertNull(DapMapping.variable(host, DapClientInfo())["type"])
        assertNull(DapMapping.evaluateBody(json(F.RESULT to "1", F.TYPE to "number"), null)["type"])
        assertEquals(
            json(F.VARIABLES_REFERENCE to 5, F.FILTER to "indexed", F.START to 10, F.COUNT to C.MAX_VARIABLES_PAGE),
            DapMapping.variablesPage(5, "indexed", 10, 10_000),
        )
        assertEquals(json(F.VARIABLES_REFERENCE to 5, F.COUNT to 1), DapMapping.variablesPage(5, "future", 0, 0))
    }

    @Test
    fun completionsDropUnknownTypesAndExtraItems() {
        val items = (0 until C.MAX_COMPLETION_ITEMS + 5).map { json(F.LABEL to "n$it", F.TYPE to if (it == 0) "property" else "getter") }
        val targets = DapMapping.completionsBody(json(F.ITEMS to items + json(F.TYPE to "variable")), DapPositions()).array("targets")!!.objects()
        assertEquals(C.MAX_COMPLETION_ITEMS, targets.size)
        assertEquals("property", targets[0].string("type"))
        assertNull(targets[1]["type"])
    }

    @Test
    fun exceptionInfoFallsBackAndLimitsTheCauseChain() {
        var details = json(F.TYPE_NAME to "Cause9")
        for (depth in 8 downTo 0) details = json(F.TYPE_NAME to "Cause$depth", F.INNER_EXCEPTION to listOf(details))
        val body = DapMapping.exceptionInfoBody(json(F.BREAK_MODE to "userUnhandled", F.DETAILS to details))
        assertEquals("Error", body.string("exceptionId"))
        assertEquals(C.BREAK_MODE_ALWAYS, body.string("breakMode"))
        var level = body.obj("details")
        var depth = 0
        while (true) {
            assertEquals("Cause$depth", level!!.string("typeName"))
            level = level.array("innerException")?.objects()?.single() ?: break
            depth++
        }
        assertEquals(8, depth)
    }

    @Test
    fun stoppedReasonsBecomeDapReasons() {
        fun stopped(reason: String?, description: String? = null) = DapMapping.stoppedBody(json(F.REASON to reason, F.DESCRIPTION to description, F.THREAD_ID to 3))
        assertEquals(json("reason" to "pause", "description" to "Paused on debugger statement", "threadId" to 3), stopped(C.STOP_REASON_DEBUGGER_STATEMENT))
        assertEquals(json("reason" to "breakpoint", "description" to "Paused on breakpoint: the condition failed", "threadId" to 3), stopped(C.STOP_REASON_CONDITION_ERROR))
        assertEquals(json("reason" to "data breakpoint", "threadId" to 3), stopped(C.STOP_REASON_DATA_BREAKPOINT))
        assertEquals(json("reason" to "exception", "description" to "mine", "threadId" to 3), stopped(C.STOP_REASON_EXCEPTION, "mine"))
        assertEquals(json("reason" to C.STOP_REASON_PAUSE, "threadId" to 3), stopped(null))
        assertEquals(json("reason" to C.STOP_REASON_STEP, "threadId" to 3), stopped(C.STOP_REASON_STEP))
        // String ids are not DAP breakpoint ids; allThreadsStopped false is left out. zh-CN: 字符串 id 不是 DAP 断点 id; allThreadsStopped 为 false 时省略.
        val hits = DapMapping.stoppedBody(json(F.REASON to C.STOP_REASON_BREAKPOINT, F.HIT_BREAKPOINT_IDS to listOf(1, "2"), F.ALL_THREADS_STOPPED to false))
        assertEquals(json("reason" to "breakpoint", "hitBreakpointIds" to listOf(1)), hits)
        assertNull(DapMapping.stoppedBody(json(F.REASON to C.STOP_REASON_BREAKPOINT, F.HIT_BREAKPOINT_IDS to listOf("x")))["hitBreakpointIds"])
    }

    @Test
    fun outputKeepsSplitPartsWhole() {
        val warn = DapMapping.outputBody(json(F.CATEGORY to C.OUTPUT_CATEGORY_CONSOLE, F.LEVEL to C.OUTPUT_LEVEL_ERROR, F.OUTPUT to "x", F.LINE to 1), zeroBased)!!
        assertEquals(json("category" to "stderr", "output" to "x$LF", "line" to 0), warn)
        assertEquals("console", DapMapping.outputBody(json(F.CATEGORY to "telemetry", F.OUTPUT to "y$LF"), DapPositions())!!.string("category"))
        assertEquals("y$LF", DapMapping.outputBody(json(F.OUTPUT to "y$LF"), DapPositions())!!.string("output"))
        val part = "z".repeat(C.MAX_OUTPUT_EVENT_BYTES)
        assertEquals(part, DapMapping.outputBody(json(F.CATEGORY to C.OUTPUT_CATEGORY_STDOUT, F.OUTPUT to part), DapPositions())!!.string("output"))
        assertNull(DapMapping.outputBody(json(F.CATEGORY to C.OUTPUT_CATEGORY_STDOUT), DapPositions()))
    }

    @Test
    fun threadAndExitEventsNeedTheirFields() {
        assertEquals(json("reason" to "started", "threadId" to 4), DapMapping.threadBody(true, json(F.THREAD to json(F.THREAD_ID to 4))))
        assertEquals(json("reason" to "exited", "threadId" to 4), DapMapping.threadBody(false, json(F.THREAD_ID to 4)))
        assertNull(DapMapping.threadBody(true, json(F.THREAD_ID to 4)))
        assertEquals(json("threadId" to 0), DapMapping.continuedBody(json(F.ALL_THREADS_CONTINUED to false)))
        assertEquals(3, DapMapping.exitCode(json(F.EXIT_CODE to 3, F.ERROR to "boom")))
        assertEquals(1, DapMapping.exitCode(json(F.ERROR to "boom")))
        assertEquals(0, DapMapping.exitCode(json(F.ERROR to "")))
        assertNull(DapMapping.breakpointEventBody(json(F.ID to 1), DapPositions()))
    }

    @Test
    fun eachUiThreadContinueReasonHasItsOwnConsoleLine() {
        assertEquals(DapTexts.UI_THREAD_RESUMED, DapMapping.continueNotice(C.CONTINUE_REASON_UI_THREAD_TIMEOUT))
        // Q143 B (T178): a UI thread kept running is not reported as a timeout. zh-CN: 保持运行的 UI 线程不再报告为超时.
        assertEquals(DapTexts.UI_THREAD_KEPT_RUNNING, DapMapping.continueNotice(C.CONTINUE_REASON_UI_THREAD_KEPT_RUNNING))
        assertTrue(C.CONTINUE_REASON_UI_THREAD_KEPT_RUNNING in C.CONTINUE_REASONS)
        assertNull("a continue the client asked for", DapMapping.continueNotice(C.CONTINUE_REASON_REQUEST))
        assertNull("a reason of a later contract", DapMapping.continueNotice("later_reason"))
        assertNull(DapMapping.continueNotice(null))
        assertEquals(json("threadId" to 4), DapMapping.continuedBody(json(F.THREAD_ID to 4, F.REASON to C.CONTINUE_REASON_UI_THREAD_KEPT_RUNNING)))
    }

    @Test
    fun brokerErrorsKeepCodesIdsAndHostText() {
        assertEquals(2001, DapMapping.errorId(C.DEBUG_ERROR_ALREADY_CONTROLLED))
        assertEquals(2022, DapMapping.errorId(C.ERROR_INTERNAL))
        assertEquals(DapMapping.ID_BROKER_OTHER, DapMapping.errorId("future_code"))
        assertEquals(C.DEBUG_ERRORS, DapMapping.BROKER_ERROR_IDS.keys)
        assertEquals((2001..2022).toList(), DapMapping.BROKER_ERROR_IDS.values.sorted())

        // Q84: the host text passes unchanged apart from control characters. zh-CN: Q84: 宿主文字除控制字符外原样转发.
        val noisy = BrokerReply.Failed(C.DEBUG_ERROR_LAUNCH_FAILED, "  Cannot find" + Char(7) + " a.js" + LF + "at line 1" + TAB + "! ")
        val launch = DapMapping.brokerError(DapCommands.LAUNCH, noisy)
        assertEquals(DapError(2018, C.DEBUG_ERROR_LAUNCH_FAILED, "Cannot find a.js" + LF + "at line 1" + TAB + "!", showUser = true), launch)
        assertFalse(DapMapping.brokerError(DapCommands.STACK_TRACE, noisy).showUser)
        val empty = DapMapping.brokerError(DapCommands.SET_VARIABLE, BrokerReply.Failed("future_code", Char(1).toString()))
        assertEquals(DapError(DapMapping.ID_BROKER_OTHER, "future_code", "${DapTexts.PREFIX} AutoJs6 answered future_code", showUser = true), empty)

        assertEquals(DapTexts.NOT_STOPPED, DapMapping.brokerError(DapCommands.STACK_TRACE, BrokerReply.Failed(C.DEBUG_ERROR_NOT_STOPPED, "running")).text)
        assertEquals(DapTexts.NO_TARGET, DapMapping.brokerError(DapCommands.THREADS, BrokerReply.Failed(C.DEBUG_ERROR_DETACHED, "gone")).text)
        assertEquals(DapTexts.HOVER_REFUSED, DapMapping.brokerError(DapCommands.EVALUATE, BrokerReply.Failed(C.DEBUG_ERROR_EVALUATION_SIDE_EFFECT, "getter")))
        val offline = DapMapping.brokerError(DapCommands.TERMINATE, BrokerReply.Failed(BrokerChannel.LOCAL_HOST_UNAVAILABLE, "AutoJs6 is not connected"))
        assertEquals(DapTexts.HOST_UNAVAILABLE.copy(showUser = true), offline)
        assertEquals(DapTexts.SESSION_ENDING, DapMapping.brokerError(DapCommands.NEXT, BrokerReply.Failed(BrokerChannel.LOCAL_SESSION_CLOSED, "ended")))
    }

    private fun JsonArray.objects(): List<JsonObject> = map { it.jsonObject }

    private fun JsonArray.texts(): List<String> = map { it.jsonPrimitive.content }

    private companion object {

        val LF = Char(10).toString()

        val TAB = Char(9).toString()

        val BACKSLASH = Char(92).toString()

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

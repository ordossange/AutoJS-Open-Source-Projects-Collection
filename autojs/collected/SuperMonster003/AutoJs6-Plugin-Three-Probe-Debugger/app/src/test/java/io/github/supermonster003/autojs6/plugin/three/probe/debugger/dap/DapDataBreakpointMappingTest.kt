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
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Roadmap P10.2d (Q34 A): the DAP side of data breakpoints against the answers of a fake host broker (protocol v1, "Data
 * Breakpoints"): the capability only with feature `data_breakpoints`, `dataBreakpointInfo` for a watchable place, a place
 * that cannot be watched and the expression form, `setDataBreakpoints` with its arguments and every failure code, the stop
 * and the `breakpoint` event of a data breakpoint that stopped watching.
 * zh-CN: 路线图 P10.2d (Q34 A): 用假宿主代理的应答 (协议 v1 "Data Breakpoints") 验证数据断点的 DAP 一侧: 只在有特性 `data_breakpoints` 时声明能力,
 * 可监视的位置, 不能监视的位置与表达式形式的 `dataBreakpointInfo`, `setDataBreakpoints` 的参数与每种失败代码, 停下, 以及停止监视后的 `breakpoint` 事件.
 */
class DapDataBreakpointMappingTest {

    private val dataMethods = setOf(C.METHOD_BREAKPOINTS_DATA_INFO, C.METHOD_BREAKPOINTS_SET_DATA)

    private val baseMethods = setOf(C.METHOD_TARGET_LAUNCH, C.METHOD_TARGET_ATTACH, C.METHOD_BREAKPOINTS_SET, C.METHOD_VARIABLES_LIST)

    private val dataHost = BrokerInfo(methods = baseMethods + dataMethods, features = setOf(C.FEATURE_DATA_BREAKPOINTS))

    private fun JsonObject.flags(): Set<String> = filterValues { it == JsonPrimitive(true) }.keys

    // Capabilities. zh-CN: 能力.

    @Test
    fun theCapabilityNeedsTheFeatureAndBothMethods() {
        val support = AdapterSupport.CURRENT
        assertTrue("supportsDataBreakpoints" in DapCapabilities.build(dataHost, support).flags())
        assertTrue(support.serves(DapCommands.DATA_BREAKPOINT_INFO, dataHost))
        assertTrue(support.serves(DapCommands.SET_DATA_BREAKPOINTS, dataHost))

        // A host before P10.2c may list the reserved methods but has no feature: nothing is offered, requests are unsupported.
        // zh-CN: P10.2c 之前的宿主可能列出保留的方法但没有特性: 不提供能力, 请求按不支持处理.
        val withoutFeature = dataHost.copy(features = emptySet())
        assertFalse("supportsDataBreakpoints" in DapCapabilities.build(withoutFeature, support).flags())
        assertFalse(support.serves(DapCommands.DATA_BREAKPOINT_INFO, withoutFeature))
        assertFalse(support.serves(DapCommands.SET_DATA_BREAKPOINTS, withoutFeature))

        val withoutMethods = dataHost.copy(methods = baseMethods)
        assertFalse("supportsDataBreakpoints" in DapCapabilities.build(withoutMethods, support).flags())
        val onlyInfo = dataHost.copy(methods = baseMethods + C.METHOD_BREAKPOINTS_DATA_INFO)
        assertFalse("supportsDataBreakpoints" in DapCapabilities.build(onlyInfo, support).flags())

        // A build before P10.2d does not map them even with a host that serves them. zh-CN: P10.2d 之前的构建不映射, 即使宿主提供.
        assertFalse("supportsDataBreakpoints" in DapCapabilities.build(dataHost, AdapterSupport.CONTRACT_ADDITIONS).flags())
        assertFalse(AdapterSupport.CONTRACT_ADDITIONS.serves(DapCommands.SET_DATA_BREAKPOINTS, dataHost))

        // Write watches only: no byte or mode capabilities. zh-CN: 只监视写入: 不声明字节与模式能力.
        val capabilities = DapCapabilities.build(dataHost, support)
        assertNull(capabilities["supportsDataBreakpointBytes"])
        assertNull(capabilities["breakpointModes"])
        assertEquals(listOf(C.FEATURE_DATA_BREAKPOINTS), DapCommands.requiredFeatures(DapCommands.DATA_BREAKPOINT_INFO))
        assertTrue(DapCommands.requiredFeatures(DapCommands.SET_BREAKPOINTS).isEmpty())
    }

    // dataBreakpointInfo. zh-CN: dataBreakpointInfo.

    @Test
    fun infoOfAWatchablePlaceAsksTheHostWithTheSameReference() {
        val request = json("variablesReference" to 210, "name" to "x", "frameId" to 21)
        assertNull(DapMapping.dataBreakpointInfoLocal(request))
        // The container reference passes through as in `variables`; frameId has no effect. zh-CN: 容器引用与 `variables` 一样原样传递; frameId 不起作用.
        assertEquals(json(F.VARIABLES_REFERENCE to 210, F.NAME to "x"), DapMapping.dataBreakpointInfoArguments(request).getOrThrow())
        val body = DapMapping.dataBreakpointInfoBody(
            json(F.DATA_ID to "7/data-1", F.DESCRIPTION to "o.x", F.ACCESS_TYPES to listOf(C.DATA_ACCESS_TYPE_WRITE)),
        )
        assertEquals(
            json("dataId" to "7/data-1", "description" to "o.x", "accessTypes" to listOf("write"), "canPersist" to false),
            body,
        )
        // Array elements are named by their index. zh-CN: 数组元素以下标命名.
        assertEquals(json(F.VARIABLES_REFERENCE to 212, F.NAME to "1"), DapMapping.dataBreakpointInfoArguments(json("variablesReference" to 212, "name" to "1")).getOrThrow())
        // Unknown access types are dropped. zh-CN: 不认识的访问类型被丢弃.
        val odd = DapMapping.dataBreakpointInfoBody(json(F.DATA_ID to "d", F.DESCRIPTION to "g", F.ACCESS_TYPES to listOf("write", "execute", 3)))
        assertEquals(listOf("write"), odd.array("accessTypes")!!.texts())
    }

    @Test
    fun infoOfAPlaceThatCannotBeWatchedPassesTheHostDescription() {
        val body = DapMapping.dataBreakpointInfoBody(
            json(
                F.DATA_ID to JsonNull, F.DESCRIPTION to "Cannot watch o.size: it is an accessor property",
                F.ACCESS_TYPES to emptyList<String>(), F.REASON to "accessor",
            ),
        )
        assertEquals(JsonNull, body["dataId"])
        assertEquals("Cannot watch o.size: it is an accessor property", body.string("description"))
        assertEquals(emptyList<String>(), body.array("accessTypes")!!.texts())
        assertEquals(false, body.boolean("canPersist"))
        assertNull("the host's reason code is not DAP", body["reason"])
        // Access types of an unwatchable place are not offered. zh-CN: 不能监视的位置不提供访问类型.
        val inconsistent = DapMapping.dataBreakpointInfoBody(json(F.DATA_ID to JsonNull, F.DESCRIPTION to "no", F.ACCESS_TYPES to listOf("write")))
        assertTrue(inconsistent.array("accessTypes")!!.isEmpty())
        // A numeric dataId is not one of the host's opaque strings. zh-CN: 数字形式的 dataId 不是宿主的不透明字符串.
        assertEquals(JsonNull, DapMapping.dataBreakpointInfoBody(json(F.DATA_ID to 5, F.DESCRIPTION to "x"))["dataId"])
    }

    @Test
    fun infoInTheExpressionFormIsAnsweredWithoutTheHost() {
        for (request in listOf(
            json("name" to "o.x", "frameId" to 21),
            json("name" to "o.x"),
            json("name" to "x", "variablesReference" to 0),
            json("name" to "0x1000", "asAddress" to true),
            json("name" to "x", "variablesReference" to 210, "asAddress" to true),
        )) {
            val local = DapMapping.dataBreakpointInfoLocal(request)
            assertNotNull(request.toString(), local)
            assertEquals(JsonNull, local!!["dataId"])
            assertTrue(local.string("description")!!.startsWith("Cannot watch " + request.string("name") + ":"))
            assertEquals(emptyList<String>(), local.array("accessTypes")!!.texts())
            assertEquals(false, local.boolean("canPersist"))
        }
        // Without a name the request is refused. zh-CN: 没有名字时拒绝请求.
        assertNull(DapMapping.dataBreakpointInfoLocal(json("variablesReference" to 210)))
        assertEquals("dataBreakpointInfo needs a name", DapMapping.dataBreakpointInfoArguments(json("variablesReference" to 210)).exceptionOrNull()?.message)
    }

    // setDataBreakpoints. zh-CN: setDataBreakpoints.

    @Test
    fun setPassesTheWholeListWithConditionsAndHitConditions() {
        val arguments = DapMapping.setDataBreakpointsArguments(
            json(
                "breakpoints" to listOf(
                    json("dataId" to "7/data-1", "accessType" to "write", "condition" to "${'$'}newValue > 2", "hitCondition" to ">= 3"),
                    json("dataId" to "7/data-2", "condition" to "  ", "hitCondition" to ""),
                    json("dataId" to "7/data-3", "accessType" to "read"),
                ),
            ),
        ).getOrThrow()
        assertEquals(
            json(
                F.BREAKPOINTS to listOf(
                    json(F.DATA_ID to "7/data-1", F.ACCESS_TYPE to "write", F.CONDITION to "${'$'}newValue > 2", F.HIT_CONDITION to ">= 3"),
                    json(F.DATA_ID to "7/data-2"),
                    json(F.DATA_ID to "7/data-3", F.ACCESS_TYPE to "read"),
                ),
            ),
            arguments,
        )
        // An empty or missing list removes every data breakpoint. zh-CN: 空列表或缺少列表即删除全部数据断点.
        assertEquals(json(F.BREAKPOINTS to emptyList<JsonObject>()), DapMapping.setDataBreakpointsArguments(json("breakpoints" to emptyList<JsonObject>())).getOrThrow())
        assertEquals(json(F.BREAKPOINTS to emptyList<JsonObject>()), DapMapping.setDataBreakpointsArguments(json()).getOrThrow())
        // An entry without a dataId refuses the request instead of shifting the answer order. zh-CN: 缺少 dataId 的项拒绝整个请求, 以免应答顺序错位.
        assertEquals(
            "every data breakpoint needs a dataId",
            DapMapping.setDataBreakpointsArguments(json("breakpoints" to listOf(json("dataId" to "a"), json("accessType" to "write")))).exceptionOrNull()?.message,
        )
        assertTrue(DapMapping.setDataBreakpointsArguments(json("breakpoints" to listOf("a"))).isFailure)
    }

    @Test
    fun setAnswersEveryEntryInOrderWithReadableFailures() {
        val failures = listOf(
            DapTexts.DATA_BREAKPOINT_UNKNOWN_DATA_ID, DapTexts.DATA_BREAKPOINT_UNSUPPORTED_ACCESS_TYPE,
            DapTexts.DATA_BREAKPOINT_INVALID_HIT_CONDITION, DapTexts.DATA_BREAKPOINT_LIMIT, DapTexts.DATA_BREAKPOINT_NOT_STOPPED,
            DapTexts.DATA_BREAKPOINT_GONE, "missing ) after condition",
        )
        val host = json(
            F.BREAKPOINTS to listOf(json(F.ID to 4, F.VERIFIED to true)) +
                failures.mapIndexed { index, code -> json(F.ID to 5 + index, F.VERIFIED to false, F.REASON to C.BREAKPOINT_REASON_FAILED, F.MESSAGE to code) },
        )
        val answered = DapMapping.dataBreakpointsBody(host).array("breakpoints")!!.objects()
        assertEquals((4..11).toList(), answered.map { it.int("id") })
        assertEquals(json("id" to 4, "verified" to true), answered[0])
        for ((index, breakpoint) in answered.drop(1).withIndex()) {
            assertEquals(false, breakpoint.boolean("verified"))
            assertEquals("failed", breakpoint.string("reason"))
            assertNull("no line", breakpoint["line"])
            assertNull("no source", breakpoint["source"])
            assertEquals(DapTexts.dataBreakpointMessage(failures[index]), breakpoint.string("message"))
        }
        assertTrue(answered[4].string("message")!!.contains("32"))
        // The parser message of a condition passes unchanged. zh-CN: 条件的解析错误原样转发.
        assertEquals("missing ) after condition", answered.last().string("message"))
        for (code in failures.dropLast(1)) assertFalse(code, DapTexts.dataBreakpointMessage(code) == code)
    }

    // Stops and events. zh-CN: 停下与事件.

    @Test
    fun aDataBreakpointStopNamesThePlaceAndTheHitIds() {
        val stop = DapMapping.stoppedBody(
            json(
                F.REASON to C.STOP_REASON_DATA_BREAKPOINT, F.THREAD_ID to 2, F.TEXT to "o.x",
                F.DESCRIPTION to "Paused on data breakpoint: o.x was set to 7 at line 4 (written 2 times)",
                F.HIT_BREAKPOINT_IDS to listOf(7, 3), F.ALL_THREADS_STOPPED to true,
            ),
        )
        assertEquals("data breakpoint", stop.string("reason"))
        assertEquals("o.x", stop.string("text"))
        assertEquals("Paused on data breakpoint: o.x was set to 7 at line 4 (written 2 times)", stop.string("description"))
        assertEquals(listOf("7", "3"), stop.array("hitBreakpointIds")!!.texts())
        assertEquals(2, stop.int("threadId"))
        // A condition that fails to evaluate is still a breakpoint stop. zh-CN: 条件求值出错仍按断点停下处理.
        assertEquals("breakpoint", DapMapping.stoppedBody(json(F.REASON to C.STOP_REASON_CONDITION_ERROR, F.HIT_BREAKPOINT_IDS to listOf(7))).string("reason"))
    }

    @Test
    fun aDataBreakpointThatStopsWatchingBecomesAChangedBreakpointEvent() {
        val event = DapMapping.breakpointEventBody(
            json(
                F.REASON to "changed",
                F.BREAKPOINT to json(F.ID to 7, F.VERIFIED to false, F.REASON to C.BREAKPOINT_REASON_FAILED, F.MESSAGE to DapTexts.DATA_BREAKPOINT_GONE),
            ),
            DapPositions(),
        )!!
        assertEquals("changed", event.string("reason"))
        val breakpoint = event.obj("breakpoint")!!
        assertEquals(7, breakpoint.int("id"))
        assertEquals(false, breakpoint.boolean("verified"))
        assertEquals("failed", breakpoint.string("reason"))
        assertEquals(DapTexts.dataBreakpointMessage(DapTexts.DATA_BREAKPOINT_GONE), breakpoint.string("message"))
        assertNull(breakpoint["line"])
        // A line breakpoint keeps the host's message even when it looks like a code. zh-CN: 行断点保留宿主的说明, 即使它看起来像代码.
        val line = DapMapping.breakpointEventBody(
            json(F.BREAKPOINT to json(F.ID to 3, F.VERIFIED to false, F.LINE to 4, F.MESSAGE to "gone")),
            DapPositions(),
        )!!
        assertEquals("gone", line.obj("breakpoint")!!.string("message"))
    }

    private fun JsonArray.objects(): List<JsonObject> = map { it.jsonObject }

    private fun JsonArray.texts(): List<String> = map { it.jsonPrimitive.content }

    private companion object {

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

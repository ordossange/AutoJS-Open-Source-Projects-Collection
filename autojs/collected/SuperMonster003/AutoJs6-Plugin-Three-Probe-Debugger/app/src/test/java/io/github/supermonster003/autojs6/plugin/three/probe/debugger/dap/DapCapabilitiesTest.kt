package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.BrokerInfo
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Roadmap P3.2: `initialize` capabilities are what the plugin maps and the host broker announces, nothing more.
 * zh-CN: 路线图 P3.2: `initialize` 的能力只包含插件能映射且宿主代理声明了的部分.
 */
class DapCapabilitiesTest {

    private val everything = AdapterSupport(
        requests = DapCommands.ALL,
        features = setOf(
            DebugAdapterContract.FEATURE_CONDITIONAL_BREAKPOINTS,
            DebugAdapterContract.FEATURE_HIT_CONDITIONAL_BREAKPOINTS,
            DebugAdapterContract.FEATURE_LOG_POINTS,
            DebugAdapterContract.FEATURE_SET_VARIABLE,
            DebugAdapterContract.FEATURE_LOADED_SOURCES,
            DebugAdapterContract.FEATURE_EXCEPTION_INFO,
            DebugAdapterContract.FEATURE_COMPLETIONS,
            DebugAdapterContract.FEATURE_BREAKPOINT_LOCATIONS,
        ),
    )

    private val fullBroker = BrokerInfo(
        methods = setOf(
            DebugAdapterContract.METHOD_TARGET_LAUNCH, DebugAdapterContract.METHOD_TARGET_ATTACH,
            DebugAdapterContract.METHOD_TARGET_CONFIGURATION_DONE, DebugAdapterContract.METHOD_TARGET_DETACH,
            DebugAdapterContract.METHOD_TARGET_TERMINATE, DebugAdapterContract.METHOD_SESSION_CLOSE,
            DebugAdapterContract.METHOD_BREAKPOINTS_SET, DebugAdapterContract.METHOD_BREAKPOINTS_LOCATIONS,
            DebugAdapterContract.METHOD_EXCEPTIONS_SET_FILTERS, DebugAdapterContract.METHOD_THREADS_LIST,
            DebugAdapterContract.METHOD_THREAD_PAUSE, DebugAdapterContract.METHOD_THREAD_CONTINUE,
            DebugAdapterContract.METHOD_THREAD_NEXT, DebugAdapterContract.METHOD_THREAD_STEP_IN,
            DebugAdapterContract.METHOD_THREAD_STEP_OUT, DebugAdapterContract.METHOD_STACK_FRAMES,
            DebugAdapterContract.METHOD_STACK_SCOPES, DebugAdapterContract.METHOD_VARIABLES_LIST,
            DebugAdapterContract.METHOD_VARIABLES_SET, DebugAdapterContract.METHOD_EVALUATE,
            DebugAdapterContract.METHOD_COMPLETIONS, DebugAdapterContract.METHOD_EXCEPTION_INFO,
            DebugAdapterContract.METHOD_SOURCES_LIST, DebugAdapterContract.METHOD_SOURCES_CONTENT,
        ),
        features = everything.features,
        exceptionFilters = listOf(
            DebugAdapterContract.EXCEPTION_FILTER_UNCAUGHT,
            "future-filter",
            DebugAdapterContract.EXCEPTION_FILTER_ALL,
            DebugAdapterContract.EXCEPTION_FILTER_UNCAUGHT,
        ),
        evaluateContexts = setOf(DebugAdapterContract.EVALUATE_CONTEXT_HOVER, DebugAdapterContract.EVALUATE_CONTEXT_CLIPBOARD),
    )

    private fun JsonObject.flags(): Set<String> = filterValues { it == JsonPrimitive(true) }.keys

    private fun filters(capabilities: JsonObject): List<JsonObject> =
        (capabilities["exceptionBreakpointFilters"] as JsonArray).map { it as JsonObject }

    @Test
    fun `the transport build offers no capability even with a full broker`() {
        val capabilities = DapCapabilities.build(fullBroker, AdapterSupport.TRANSPORT_ONLY)
        assertEquals(emptySet<String>(), capabilities.flags())
        assertTrue(filters(capabilities).isEmpty())
        assertNull(capabilities["completionTriggerCharacters"])
    }

    @Test
    fun `a full mapping with a full broker offers every capability`() {
        val capabilities = DapCapabilities.build(fullBroker, everything)
        assertEquals(
            setOf(
                "supportsConfigurationDoneRequest", "supportsConditionalBreakpoints", "supportsHitConditionalBreakpoints",
                "supportsLogPoints", "supportsEvaluateForHovers", "supportsClipboardContext", "supportsSetVariable",
                "supportsRestartRequest", "supportsTerminateRequest", "supportTerminateDebuggee",
                "supportsDelayedStackTraceLoading", "supportsLoadedSourcesRequest", "supportsExceptionInfoRequest",
                "supportsCompletionsRequest", "supportsBreakpointLocationsRequest",
            ),
            capabilities.flags(),
        )
        val filters = filters(capabilities)
        assertEquals(listOf("uncaught", "all"), filters.map { it.string("filter") })
        assertEquals(listOf(true, false), filters.map { it.boolean("default") })
        assertEquals(DapCapabilities.FILTER_LABEL_UNCAUGHT, filters[0].string("label"))
        assertEquals(DapCapabilities.FILTER_LABEL_ALL, filters[1].string("label"))
    }

    @Test
    fun `a broker without methods trims everything that needs them`() {
        val bare = BrokerInfo(features = everything.features, exceptionFilters = fullBroker.exceptionFilters)
        val capabilities = DapCapabilities.build(bare, everything)
        assertEquals(setOf("supportsConfigurationDoneRequest"), capabilities.flags())
        assertTrue(filters(capabilities).isEmpty())
    }

    @Test
    fun `missing features and contexts trim their capabilities`() {
        val capabilities = DapCapabilities.build(fullBroker.copy(features = emptySet(), evaluateContexts = emptySet()), everything)
        val flags = capabilities.flags()
        for (name in listOf(
            "supportsConditionalBreakpoints", "supportsHitConditionalBreakpoints", "supportsLogPoints",
            "supportsEvaluateForHovers", "supportsClipboardContext", "supportsSetVariable", "supportsLoadedSourcesRequest",
            "supportsExceptionInfoRequest", "supportsCompletionsRequest", "supportsBreakpointLocationsRequest",
        )) {
            assertFalse(name, name in flags)
        }
        assertTrue("supportsTerminateRequest" in flags)
        assertTrue("supportsRestartRequest" in flags)
    }

    @Test
    fun `restart needs both terminate and launch`() {
        val noLaunch = fullBroker.copy(methods = fullBroker.methods - DebugAdapterContract.METHOD_TARGET_LAUNCH)
        val flags = DapCapabilities.build(noLaunch, everything).flags()
        assertFalse("supportsRestartRequest" in flags)
        assertTrue("supportsTerminateRequest" in flags)
        assertTrue("attach still gives disconnect a debuggee", "supportTerminateDebuggee" in flags)
    }

    @Test
    fun `required methods cover every mapped command except the handshake ones`() {
        for (command in DapCommands.ALL - setOf(DapCommands.INITIALIZE, DapCommands.DISCONNECT, DapCommands.CONFIGURATION_DONE)) {
            assertTrue(command, DapCommands.requiredMethods(command).isNotEmpty())
        }
    }

}

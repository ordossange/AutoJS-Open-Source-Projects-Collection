package io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.lsp4j

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.MemoryConnection
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.RoundTripScenario
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.SpikeReport
import org.eclipse.lsp4j.debug.Capabilities
import org.eclipse.lsp4j.debug.DisassembleArguments
import org.eclipse.lsp4j.debug.DisassembleResponse
import org.eclipse.lsp4j.debug.ExceptionBreakpointsFilter
import org.eclipse.lsp4j.debug.InitializeRequestArguments
import org.eclipse.lsp4j.debug.Source
import org.eclipse.lsp4j.debug.StackFrame
import org.eclipse.lsp4j.debug.StackTraceArguments
import org.eclipse.lsp4j.debug.StackTraceResponse
import org.eclipse.lsp4j.debug.StoppedEventArguments
import org.eclipse.lsp4j.debug.launch.DSPLauncher
import org.eclipse.lsp4j.debug.services.IDebugProtocolClient
import org.eclipse.lsp4j.debug.services.IDebugProtocolServer
import org.eclipse.lsp4j.jsonrpc.MessageConsumer
import org.eclipse.lsp4j.jsonrpc.ResponseErrorException
import org.eclipse.lsp4j.jsonrpc.debug.messages.DebugResponseMessage
import org.eclipse.lsp4j.jsonrpc.messages.ResponseError
import java.util.concurrent.CompletableFuture
import java.util.concurrent.ExecutionException
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import java.util.function.Function

/**
 * The round trip with `org.eclipse.lsp4j.debug` 1.0.0 (roadmap P0.3): both ends use DSPLauncher, so requests travel
 * through lsp4j's reflective service endpoints and Gson. lsp4j writes a response when the returned future completes,
 * so the events that must follow a response (`initialized` after initialize, `stopped` after launch) are sent from an
 * outgoing message wrapper once that response has been written.
 * zh-CN: 使用 `org.eclipse.lsp4j.debug` 1.0.0 的回环 (路线图 P0.3): 两端都用 DSPLauncher, 请求经 lsp4j 基于反射的服务端点与
 * Gson 传递. lsp4j 在返回的 future 完成时才写出响应, 所以必须跟在响应之后的事件 (initialize 之后的 `initialized`, launch
 * 之后的 `stopped`) 由出站消息包装器在该响应写出后发送.
 */
internal object Lsp4jRoundTrip {

    fun run(connection: MemoryConnection = MemoryConnection()): SpikeReport.Run {
        val executor = Executors.newCachedThreadPool { runnable -> Thread(runnable, "probe-spike-lsp4j").apply { isDaemon = true } }
        try {
            val adapter = Adapter()
            val adapterLauncher = DSPLauncher.createServerLauncher(
                adapter, connection.toAdapter.input, connection.toClient.output, executor,
                Function { downstream -> MessageConsumer { message -> downstream.consume(message); adapter.afterOutgoing(message) } },
            )
            adapter.client = adapterLauncher.remoteProxy
            val client = Client()
            val clientLauncher = DSPLauncher.createClientLauncher(
                client, connection.toClient.input, connection.toAdapter.output, executor, Function.identity(),
            )
            adapterLauncher.startListening()
            clientLauncher.startListening()
            val observed = client.play(clientLauncher.remoteProxy, adapter)
            return SpikeReport.Run(observed, connection.toAdapter.transcript().size + connection.toClient.transcript().size)
        } finally {
            connection.close()
            executor.shutdown()
            executor.awaitTermination(5, TimeUnit.SECONDS)
        }
    }

    private class Adapter : IDebugProtocolServer {

        lateinit var client: IDebugProtocolClient

        @Volatile var clientId: String? = null
        @Volatile var linesStartAt1: Boolean? = null
        @Volatile var program: String? = null
        @Volatile var launchTimeoutMs: Long? = null
        @Volatile var stackTraceThreadId: Int? = null

        override fun initialize(args: InitializeRequestArguments): CompletableFuture<Capabilities> {
            clientId = args.clientID
            linesStartAt1 = args.linesStartAt1
            return CompletableFuture.completedFuture(capabilities())
        }

        override fun launch(args: MutableMap<String, Any>): CompletableFuture<Void> {
            program = args["program"] as? String
            // Gson reads free-form numbers as Double; integers above 2^53 would lose precision here.
            // zh-CN: Gson 把任意 JSON 中的数字读成 Double; 超过 2^53 的整数在这里会丢失精度.
            launchTimeoutMs = ((args[RoundTripScenario.LAUNCH_OPTIONS_KEY] as? Map<*, *>)?.get(RoundTripScenario.LAUNCH_TIMEOUT_KEY) as? Number)?.toLong()
            return CompletableFuture.completedFuture(null)
        }

        override fun stackTrace(args: StackTraceArguments): CompletableFuture<StackTraceResponse> {
            stackTraceThreadId = args.threadId
            val frames = RoundTripScenario.FRAMES.map { frame ->
                StackFrame().apply {
                    id = frame.id
                    name = frame.name
                    source = Source().apply {
                        name = RoundTripScenario.SOURCE_NAME
                        path = RoundTripScenario.PROGRAM
                    }
                    line = frame.line
                    column = frame.column
                }
            }
            return CompletableFuture.completedFuture(
                StackTraceResponse().apply {
                    stackFrames = frames.toTypedArray()
                    totalFrames = frames.size
                },
            )
        }

        override fun disassemble(args: DisassembleArguments): CompletableFuture<DisassembleResponse> =
            CompletableFuture<DisassembleResponse>().apply {
                completeExceptionally(ResponseErrorException(ResponseError(1, "${RoundTripScenario.UNSUPPORTED_COMMAND} is not supported", null)))
            }

        /** Runs after lsp4j wrote an outgoing message. zh-CN: 在 lsp4j 写出一条出站消息后运行. */
        fun afterOutgoing(message: Any) {
            if (message !is DebugResponseMessage) return
            when (message.method) {
                "initialize" -> client.initialized()
                "launch" -> client.stopped(
                    StoppedEventArguments().apply {
                        reason = RoundTripScenario.STOP_REASON
                        description = RoundTripScenario.STOP_DESCRIPTION
                        threadId = RoundTripScenario.THREAD_ID
                        hitBreakpointIds = arrayOf(RoundTripScenario.BREAKPOINT_ID)
                    },
                )
            }
        }

        private fun capabilities() = Capabilities().apply {
            supportsConfigurationDoneRequest = true
            supportsConditionalBreakpoints = true
            supportsHitConditionalBreakpoints = true
            supportsEvaluateForHovers = true
            exceptionBreakpointFilters = arrayOf(
                ExceptionBreakpointsFilter().apply {
                    filter = RoundTripScenario.EXCEPTION_FILTER
                    label = RoundTripScenario.EXCEPTION_FILTER_LABEL
                    default_ = true
                },
            )
            supportsLogPoints = true
            supportsTerminateRequest = true
            supportsANSIStyling = true
        }

    }

    private class Client : IDebugProtocolClient {

        private val initializedEvents = AtomicInteger()

        private val initialized = CompletableFuture<Unit>()

        private val stopped = CompletableFuture<StoppedEventArguments>()

        override fun initialized() {
            initializedEvents.incrementAndGet()
            initialized.complete(Unit)
        }

        override fun stopped(args: StoppedEventArguments) {
            stopped.complete(args)
        }

        fun play(server: IDebugProtocolServer, adapter: Adapter): RoundTripScenario.Observed {
            val capabilities = server.initialize(
                InitializeRequestArguments().apply {
                    clientID = RoundTripScenario.CLIENT_ID
                    clientName = RoundTripScenario.CLIENT_NAME
                    adapterID = RoundTripScenario.ADAPTER_ID
                    linesStartAt1 = true
                    columnsStartAt1 = true
                    pathFormat = RoundTripScenario.PATH_FORMAT
                    supportsANSIStyling = true
                },
            ).await()
            initialized.await()
            server.launch(
                mapOf(
                    "program" to RoundTripScenario.PROGRAM,
                    RoundTripScenario.LAUNCH_OPTIONS_KEY to mapOf(RoundTripScenario.LAUNCH_TIMEOUT_KEY to RoundTripScenario.LAUNCH_TIMEOUT_MS),
                ),
            ).await()
            val stoppedEvent = stopped.await()
            val stackTrace = server.stackTrace(StackTraceArguments().apply { threadId = stoppedEvent.threadId ?: 0 }).await()
            val unsupported = try {
                server.disassemble(DisassembleArguments().apply { memoryReference = "0x0"; instructionCount = 1 }).await()
                null
            } catch (failure: ExecutionException) {
                (failure.cause as? ResponseErrorException)?.responseError?.message ?: failure.cause?.toString()
            }
            val filters = capabilities.exceptionBreakpointFilters.orEmpty()
            val frames = stackTrace.stackFrames.orEmpty()
            return RoundTripScenario.Observed(
                adapterClientId = adapter.clientId,
                adapterLinesStartAt1 = adapter.linesStartAt1,
                adapterProgram = adapter.program,
                adapterLaunchTimeoutMs = adapter.launchTimeoutMs,
                adapterStackTraceThreadId = adapter.stackTraceThreadId,
                supportsConfigurationDone = capabilities.supportsConfigurationDoneRequest,
                supportsAnsiStyling = capabilities.supportsANSIStyling,
                exceptionFilters = filters.map { it.filter },
                exceptionFilterDefaults = filters.map { it.default_ },
                initializedEvents = initializedEvents.get(),
                stoppedReason = stoppedEvent.reason,
                stoppedDescription = stoppedEvent.description,
                stoppedThreadId = stoppedEvent.threadId,
                hitBreakpointIds = stoppedEvent.hitBreakpointIds.orEmpty().toList(),
                frames = frames.map { RoundTripScenario.Frame(it.id, it.name, it.line, it.column) },
                framePaths = frames.map { it.source?.path },
                totalFrames = stackTrace.totalFrames,
                unsupportedSuccess = unsupported == null,
                unsupportedMessage = unsupported,
            )
        }

    }

    private fun <T> CompletableFuture<T>.await(): T = get(10, TimeUnit.SECONDS)

}

package io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.kotlinx

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.MemoryConnection
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.RoundTripScenario
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.SpikeReport
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.longOrNull
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonObject
import java.io.IOException
import java.util.concurrent.TimeUnit

/**
 * The round trip with the hand-written kotlinx.serialization codec (roadmap P0.3): a single adapter thread reads
 * frames and answers in order (response first, then the event), and the client runs on the caller's thread.
 * zh-CN: 使用手写 kotlinx.serialization 编解码的回环 (路线图 P0.3): 单个适配器线程读取帧并按顺序应答 (先响应后事件),
 * 客户端在调用者线程上运行.
 */
internal object KotlinxRoundTrip {

    fun run(connection: MemoryConnection = MemoryConnection()): SpikeReport.Run {
        val adapter = Adapter(DapFrameReader(connection.toAdapter.input), DapFrameWriter(connection.toClient.output))
        val adapterThread = Thread(adapter::serve, "probe-spike-kotlinx-adapter").apply {
            isDaemon = true
            start()
        }
        try {
            val client = Client(DapFrameReader(connection.toClient.input), DapFrameWriter(connection.toAdapter.output))
            val observed = client.play(adapter)
            return SpikeReport.Run(observed, connection.toAdapter.transcript().size + connection.toClient.transcript().size)
        } finally {
            connection.toAdapter.output.close()
            adapterThread.join(TimeUnit.SECONDS.toMillis(5))
            connection.toClient.output.close()
        }
    }

    private class Adapter(private val reader: DapFrameReader, private val writer: DapFrameWriter) {

        private var nextSeq = 1

        @Volatile var clientId: String? = null
        @Volatile var linesStartAt1: Boolean? = null
        @Volatile var program: String? = null
        @Volatile var launchTimeoutMs: Long? = null
        @Volatile var stackTraceThreadId: Int? = null

        fun serve() {
            while (true) {
                val frame = reader.read() ?: return
                val request = DapJson.decodeFromString(DapMessage.serializer(), frame) as? DapRequest ?: continue
                when (request.command) {
                    "initialize" -> {
                        val arguments = request.decode(InitializeRequestArguments.serializer())
                        clientId = arguments.clientID
                        linesStartAt1 = arguments.linesStartAt1
                        respond(request, Capabilities.serializer(), CAPABILITIES)
                        emit("initialized", null)
                    }
                    "launch" -> {
                        val arguments = request.arguments?.jsonObject ?: JsonObject(emptyMap())
                        program = arguments["program"]?.jsonPrimitive?.contentOrNull
                        launchTimeoutMs = arguments[RoundTripScenario.LAUNCH_OPTIONS_KEY]?.jsonObject
                            ?.get(RoundTripScenario.LAUNCH_TIMEOUT_KEY)?.jsonPrimitive?.longOrNull
                        respond(request, null)
                        emit(
                            "stopped",
                            DapJson.encodeToJsonElement(
                                StoppedEventBody.serializer(),
                                StoppedEventBody(
                                    reason = RoundTripScenario.STOP_REASON,
                                    description = RoundTripScenario.STOP_DESCRIPTION,
                                    threadId = RoundTripScenario.THREAD_ID,
                                    hitBreakpointIds = listOf(RoundTripScenario.BREAKPOINT_ID),
                                ),
                            ),
                        )
                    }
                    "stackTrace" -> {
                        val arguments = request.decode(StackTraceArguments.serializer())
                        stackTraceThreadId = arguments.threadId
                        val frames = RoundTripScenario.FRAMES.map { frame ->
                            StackFrame(
                                id = frame.id,
                                name = frame.name,
                                source = Source(name = RoundTripScenario.SOURCE_NAME, path = RoundTripScenario.PROGRAM),
                                line = frame.line,
                                column = frame.column,
                            )
                        }
                        respond(request, StackTraceResponseBody.serializer(), StackTraceResponseBody(frames, frames.size))
                    }
                    else -> fail(request, "${request.command} is not supported")
                }
            }
        }

        private fun <T> respond(request: DapRequest, serializer: KSerializer<T>, body: T) =
            respond(request, DapJson.encodeToJsonElement(serializer, body))

        private fun respond(request: DapRequest, body: JsonElement?) = send(
            DapResponse(seq = nextSeq++, requestSeq = request.seq, success = true, command = request.command, body = body),
        )

        private fun fail(request: DapRequest, message: String) = send(
            DapResponse(seq = nextSeq++, requestSeq = request.seq, success = false, command = request.command, message = message),
        )

        private fun emit(event: String, body: JsonElement?) = send(DapEvent(seq = nextSeq++, event = event, body = body))

        private fun send(message: DapMessage) = writer.write(DapJson.encodeToString(DapMessage.serializer(), message))

    }

    private class Client(private val reader: DapFrameReader, private val writer: DapFrameWriter) {

        private var nextSeq = 1

        private val pendingEvents = ArrayDeque<DapEvent>()

        private var initializedEvents = 0

        fun play(adapter: Adapter): RoundTripScenario.Observed {
            val capabilities = request(
                "initialize",
                DapJson.encodeToJsonElement(
                    InitializeRequestArguments.serializer(),
                    InitializeRequestArguments(
                        clientID = RoundTripScenario.CLIENT_ID,
                        clientName = RoundTripScenario.CLIENT_NAME,
                        adapterID = RoundTripScenario.ADAPTER_ID,
                        linesStartAt1 = true,
                        columnsStartAt1 = true,
                        pathFormat = RoundTripScenario.PATH_FORMAT,
                        supportsANSIStyling = true,
                    ),
                ),
            ).decodeBody(Capabilities.serializer())
            awaitEvent("initialized")
            request(
                "launch",
                buildJsonObject {
                    put("program", RoundTripScenario.PROGRAM)
                    putJsonObject(RoundTripScenario.LAUNCH_OPTIONS_KEY) {
                        put(RoundTripScenario.LAUNCH_TIMEOUT_KEY, JsonPrimitive(RoundTripScenario.LAUNCH_TIMEOUT_MS))
                    }
                },
            )
            val stopped = awaitEvent("stopped").body?.let { DapJson.decodeFromJsonElement(StoppedEventBody.serializer(), it) }
            val stackTrace = request(
                "stackTrace",
                DapJson.encodeToJsonElement(StackTraceArguments.serializer(), StackTraceArguments(threadId = stopped?.threadId ?: 0)),
            ).decodeBody(StackTraceResponseBody.serializer())
            val unsupported = request(RoundTripScenario.UNSUPPORTED_COMMAND, buildJsonObject {
                put("memoryReference", "0x0")
                put("instructionCount", 1)
            })
            return RoundTripScenario.Observed(
                adapterClientId = adapter.clientId,
                adapterLinesStartAt1 = adapter.linesStartAt1,
                adapterProgram = adapter.program,
                adapterLaunchTimeoutMs = adapter.launchTimeoutMs,
                adapterStackTraceThreadId = adapter.stackTraceThreadId,
                supportsConfigurationDone = capabilities?.supportsConfigurationDoneRequest,
                supportsAnsiStyling = capabilities?.supportsANSIStyling,
                exceptionFilters = capabilities?.exceptionBreakpointFilters.orEmpty().map { it.filter },
                exceptionFilterDefaults = capabilities?.exceptionBreakpointFilters.orEmpty().map { it.default },
                initializedEvents = initializedEvents,
                stoppedReason = stopped?.reason,
                stoppedDescription = stopped?.description,
                stoppedThreadId = stopped?.threadId,
                hitBreakpointIds = stopped?.hitBreakpointIds.orEmpty(),
                frames = stackTrace?.stackFrames.orEmpty().map { RoundTripScenario.Frame(it.id, it.name, it.line, it.column) },
                framePaths = stackTrace?.stackFrames.orEmpty().map { it.source?.path },
                totalFrames = stackTrace?.totalFrames,
                unsupportedSuccess = unsupported.success,
                unsupportedMessage = unsupported.message,
            )
        }

        private fun request(command: String, arguments: JsonElement?): DapResponse {
            val seq = nextSeq++
            writer.write(DapJson.encodeToString(DapMessage.serializer(), DapRequest(seq = seq, command = command, arguments = arguments)))
            while (true) {
                when (val message = next()) {
                    is DapResponse -> if (message.requestSeq == seq) return message
                    is DapEvent -> pendingEvents.addLast(message)
                    is DapRequest -> Unit
                }
            }
        }

        private fun awaitEvent(name: String): DapEvent {
            while (true) {
                val queued = pendingEvents.firstOrNull { it.event == name }
                if (queued != null) {
                    pendingEvents.remove(queued)
                    if (name == "initialized") initializedEvents++
                    return queued
                }
                when (val message = next()) {
                    is DapEvent -> pendingEvents.addLast(message)
                    else -> Unit
                }
            }
        }

        private fun next(): DapMessage {
            val frame = reader.read() ?: throw IOException("The adapter closed the connection")
            return DapJson.decodeFromString(DapMessage.serializer(), frame)
        }

    }

    private fun <T> DapRequest.decode(serializer: KSerializer<T>): T =
        DapJson.decodeFromJsonElement(serializer, arguments ?: JsonObject(emptyMap()))

    private fun <T> DapResponse.decodeBody(serializer: KSerializer<T>): T? = body?.let { DapJson.decodeFromJsonElement(serializer, it) }

    private val CAPABILITIES = Capabilities(
        supportsConfigurationDoneRequest = true,
        supportsConditionalBreakpoints = true,
        supportsHitConditionalBreakpoints = true,
        supportsEvaluateForHovers = true,
        exceptionBreakpointFilters = listOf(
            ExceptionBreakpointsFilter(filter = RoundTripScenario.EXCEPTION_FILTER, label = RoundTripScenario.EXCEPTION_FILTER_LABEL, default = true),
        ),
        supportsLogPoints = true,
        supportsTerminateRequest = true,
        supportsANSIStyling = true,
    )

}

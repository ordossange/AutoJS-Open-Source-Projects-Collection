package io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.kotlinx

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement

/**
 * A hand-written subset of the DAP 1.71 schema with kotlinx.serialization: the envelope is a sealed class whose
 * discriminator is the protocol's own `type` field, `arguments` and `body` stay [JsonElement] until the command or
 * event name selects their type. Optional properties are nullable with a null default and are omitted on the wire.
 * Only the types of this round trip exist; roadmap P1 would grow the set request by request (about 40 requests and
 * 15 events in the scope of roadmap section 5).
 * zh-CN: 用 kotlinx.serialization 手写的 DAP 1.71 模式子集: 信封是以协议自身的 `type` 字段为判别字段的密封类,
 * `arguments` 与 `body` 保持为 [JsonElement], 由命令名或事件名决定具体类型. 可选属性为可空且默认 null, 线路上省略.
 * 这里只有本次回环用到的类型; 路线图 P1 逐个请求扩充 (路线图第 5 节范围内约 40 个请求与 15 个事件).
 */
internal val DapJson: Json = Json {
    classDiscriminator = "type"
    ignoreUnknownKeys = true
    explicitNulls = false
    encodeDefaults = false
}

@Serializable
internal sealed class DapMessage {
    abstract val seq: Int
}

@Serializable
@SerialName("request")
internal data class DapRequest(
    override val seq: Int,
    val command: String,
    val arguments: JsonElement? = null,
) : DapMessage()

@Serializable
@SerialName("response")
internal data class DapResponse(
    override val seq: Int,
    @SerialName("request_seq") val requestSeq: Int,
    val success: Boolean,
    val command: String,
    val message: String? = null,
    val body: JsonElement? = null,
) : DapMessage()

@Serializable
@SerialName("event")
internal data class DapEvent(
    override val seq: Int,
    val event: String,
    val body: JsonElement? = null,
) : DapMessage()

@Serializable
internal data class InitializeRequestArguments(
    val clientID: String? = null,
    val clientName: String? = null,
    val adapterID: String,
    val locale: String? = null,
    val linesStartAt1: Boolean? = null,
    val columnsStartAt1: Boolean? = null,
    val pathFormat: String? = null,
    val supportsVariableType: Boolean? = null,
    val supportsVariablePaging: Boolean? = null,
    val supportsRunInTerminalRequest: Boolean? = null,
    val supportsMemoryReferences: Boolean? = null,
    val supportsProgressReporting: Boolean? = null,
    val supportsInvalidatedEvent: Boolean? = null,
    val supportsMemoryEvent: Boolean? = null,
    val supportsArgsCanBeInterpretedByShell: Boolean? = null,
    val supportsStartDebuggingRequest: Boolean? = null,
    val supportsANSIStyling: Boolean? = null,
)

@Serializable
internal data class ExceptionBreakpointsFilter(
    val filter: String,
    val label: String,
    val description: String? = null,
    val default: Boolean? = null,
    val supportsCondition: Boolean? = null,
    val conditionDescription: String? = null,
)

@Serializable
internal data class Capabilities(
    val supportsConfigurationDoneRequest: Boolean? = null,
    val supportsFunctionBreakpoints: Boolean? = null,
    val supportsConditionalBreakpoints: Boolean? = null,
    val supportsHitConditionalBreakpoints: Boolean? = null,
    val supportsEvaluateForHovers: Boolean? = null,
    val exceptionBreakpointFilters: List<ExceptionBreakpointsFilter>? = null,
    val supportsSetVariable: Boolean? = null,
    val supportsLoadedSourcesRequest: Boolean? = null,
    val supportsLogPoints: Boolean? = null,
    val supportsTerminateRequest: Boolean? = null,
    val supportsExceptionInfoRequest: Boolean? = null,
    val supportsANSIStyling: Boolean? = null,
)

@Serializable
internal data class Source(
    val name: String? = null,
    val path: String? = null,
    val sourceReference: Int? = null,
    val presentationHint: String? = null,
)

@Serializable
internal data class StackFrame(
    val id: Int,
    val name: String,
    val source: Source? = null,
    val line: Int,
    val column: Int,
    val endLine: Int? = null,
    val endColumn: Int? = null,
    val canRestart: Boolean? = null,
    val presentationHint: String? = null,
)

@Serializable
internal data class StackTraceArguments(
    val threadId: Int,
    val startFrame: Int? = null,
    val levels: Int? = null,
)

@Serializable
internal data class StackTraceResponseBody(
    val stackFrames: List<StackFrame>,
    val totalFrames: Int? = null,
)

@Serializable
internal data class StoppedEventBody(
    val reason: String,
    val description: String? = null,
    val threadId: Int? = null,
    val preserveFocusHint: Boolean? = null,
    val text: String? = null,
    val allThreadsStopped: Boolean? = null,
    val hitBreakpointIds: List<Int>? = null,
)

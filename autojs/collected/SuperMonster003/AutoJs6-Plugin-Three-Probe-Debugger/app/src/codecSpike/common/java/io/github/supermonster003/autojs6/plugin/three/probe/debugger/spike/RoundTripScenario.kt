package io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike

/**
 * The fixed DAP exchange both codecs of roadmap P0.3 (T14, Q30) play over in-memory pipes with the `Content-Length`
 * framing of the protocol: initialize (response, then the `initialized` event), launch (response, then a `stopped`
 * event) and stackTrace. Each codec decodes what it receives into [Observed], so the same [failures] judge both.
 * zh-CN: 路线图 P0.3 (T14, Q30) 的两种编解码在内存管道上按协议的 `Content-Length` 分帧完成的同一段 DAP 交互: initialize
 * (响应, 然后是 `initialized` 事件), launch (响应, 然后是 `stopped` 事件) 与 stackTrace. 两种编解码都把收到的内容解码成
 * [Observed], 由同一组 [failures] 判定.
 */
object RoundTripScenario {

    const val CLIENT_ID = "probe-spike"
    const val CLIENT_NAME = "3-Probe codec spike"
    const val ADAPTER_ID = "autojs6"
    const val PATH_FORMAT = "path"
    const val PROGRAM = "/storage/emulated/0/Scripts/spike.js"
    const val SOURCE_NAME = "spike.js"

    /**
     * A nested, adapter-specific launch attribute: DAP leaves launch arguments to the adapter, so a codec must carry
     * free-form JSON and keep integers integral.
     * zh-CN: 嵌套的适配器私有 launch 属性: DAP 把 launch 参数留给适配器定义, 编解码必须承载任意 JSON 并保持整数为整数.
     */
    const val LAUNCH_OPTIONS_KEY = "autojs6"
    const val LAUNCH_TIMEOUT_KEY = "timeoutMs"
    const val LAUNCH_TIMEOUT_MS = 30_000L

    const val EXCEPTION_FILTER = "uncaught"
    const val EXCEPTION_FILTER_LABEL = "Uncaught exceptions"
    const val THREAD_ID = 1
    const val STOP_REASON = "breakpoint"
    const val STOP_DESCRIPTION = "Paused on breakpoint"
    const val BREAKPOINT_ID = 7
    const val UNSUPPORTED_COMMAND = "disassemble"

    /**
     * Frame names include a quote and two CJK characters (U+6309 U+94AE): `Content-Length` counts UTF-8 bytes, not
     * characters, and the codec must escape the quote.
     * zh-CN: 帧名包含一个引号与两个汉字 (U+6309 U+94AE): `Content-Length` 按 UTF-8 字节计数而非字符, 编解码还必须转义引号.
     */
    val FRAMES: List<Frame> = listOf(
        Frame(id = 1000, name = buildString { append("onClick ").append('"'); appendCodePoint(0x6309); appendCodePoint(0x94AE); append('"') }, line = 12, column = 5),
        Frame(id = 1001, name = "<main>", line = 30, column = 1),
    )

    data class Frame(val id: Int, val name: String, val line: Int, val column: Int)

    /**
     * What one run saw: the adapter side (decoded requests) and the client side (decoded responses and events).
     * zh-CN: 一次运行的观察结果: 适配器一侧 (解码出的请求) 与客户端一侧 (解码出的响应与事件).
     */
    data class Observed(
        val adapterClientId: String?,
        val adapterLinesStartAt1: Boolean?,
        val adapterProgram: String?,
        val adapterLaunchTimeoutMs: Long?,
        val adapterStackTraceThreadId: Int?,
        val supportsConfigurationDone: Boolean?,
        val supportsAnsiStyling: Boolean?,
        val exceptionFilters: List<String>,
        val exceptionFilterDefaults: List<Boolean?>,
        val initializedEvents: Int,
        val stoppedReason: String?,
        val stoppedDescription: String?,
        val stoppedThreadId: Int?,
        val hitBreakpointIds: List<Int>,
        val frames: List<Frame>,
        val framePaths: List<String?>,
        val totalFrames: Int?,
        val unsupportedSuccess: Boolean?,
        val unsupportedMessage: String?,
    )

    /**
     * Every difference between [observed] and the scenario; empty when the codec carried everything.
     * zh-CN: [observed] 与场景的全部差异; 编解码完整传递时为空.
     */
    fun failures(observed: Observed): List<String> = buildList {
        fun check(name: String, expected: Any?, actual: Any?) {
            if (expected != actual) add("$name: expected <$expected> but was <$actual>")
        }
        check("adapter clientID", CLIENT_ID, observed.adapterClientId)
        check("adapter linesStartAt1", true, observed.adapterLinesStartAt1)
        check("adapter program", PROGRAM, observed.adapterProgram)
        check("adapter launch timeout", LAUNCH_TIMEOUT_MS, observed.adapterLaunchTimeoutMs)
        check("adapter stackTrace threadId", THREAD_ID, observed.adapterStackTraceThreadId)
        check("supportsConfigurationDoneRequest", true, observed.supportsConfigurationDone)
        check("supportsANSIStyling (DAP 1.69)", true, observed.supportsAnsiStyling)
        check("exception filters", listOf(EXCEPTION_FILTER), observed.exceptionFilters)
        check("exception filter defaults", listOf<Boolean?>(true), observed.exceptionFilterDefaults)
        check("initialized events", 1, observed.initializedEvents)
        check("stopped reason", STOP_REASON, observed.stoppedReason)
        check("stopped description", STOP_DESCRIPTION, observed.stoppedDescription)
        check("stopped threadId", THREAD_ID, observed.stoppedThreadId)
        check("hit breakpoints", listOf(BREAKPOINT_ID), observed.hitBreakpointIds)
        check("frames", FRAMES, observed.frames)
        check("frame paths", FRAMES.map { PROGRAM }, observed.framePaths)
        check("totalFrames", FRAMES.size, observed.totalFrames)
        check("unsupported request success", false, observed.unsupportedSuccess)
        check("unsupported request message", "$UNSUPPORTED_COMMAND is not supported", observed.unsupportedMessage)
    }

}

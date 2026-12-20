package io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.kotlinx.DapJson
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.kotlinx.DapMessage
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.kotlinx.KotlinxRoundTrip
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.lsp4j.Lsp4jRoundTrip
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The DAP codec comparison of roadmap P0.3 (T14, Q30) on the JVM: both codecs complete the scenario, write valid
 * frames, and write the same JSON for the same messages, so either one interoperates with any DAP client.
 * zh-CN: 路线图 P0.3 (T14, Q30) 的 DAP 编解码对比 (JVM 部分): 两种编解码都完成场景, 写出合法的帧, 并对相同消息写出相同的
 * JSON, 因此任一种都能与任何 DAP 客户端互通.
 */
class CodecRoundTripTest {

    private val lsp4j: Recorded by lazy { record { Lsp4jRoundTrip.run(it) } }

    private val kotlinx: Recorded by lazy { record { KotlinxRoundTrip.run(it) } }

    @Test
    fun `lsp4j completes the round trip`() {
        assertEquals(emptyList<String>(), RoundTripScenario.failures(lsp4j.run.observed))
    }

    @Test
    fun `the hand-written kotlinx codec completes the round trip`() {
        assertEquals(emptyList<String>(), RoundTripScenario.failures(kotlinx.run.observed))
    }

    @Test
    fun `both codecs write well-formed frames in protocol order`() {
        listOf("lsp4j" to lsp4j, "kotlinx" to kotlinx).forEach { (codec, recorded) ->
            listOf(recorded.toAdapter, recorded.toClient).forEach { messages ->
                val sequence = messages.map { it.getInt("seq") }
                assertEquals("$codec: seq starts at 1 and increases by 1 per direction", (1..messages.size).toList(), sequence)
                messages.forEach { message -> assertNoNull(codec, message) }
            }
            assertEquals(
                "$codec: messages from the client",
                listOf("request initialize", "request launch", "request stackTrace", "request ${RoundTripScenario.UNSUPPORTED_COMMAND}"),
                recorded.toAdapter.map { it.describe() },
            )
            assertEquals(
                "$codec: messages from the adapter (each event follows the response it belongs to)",
                listOf(
                    "response initialize 1 true", "event initialized", "response launch 2 true", "event stopped",
                    "response stackTrace 3 true", "response ${RoundTripScenario.UNSUPPORTED_COMMAND} 4 false",
                ),
                recorded.toClient.map { it.describe() },
            )
        }
    }

    @Test
    fun `both codecs write the same JSON for every successful message`() {
        // Error responses are compared separately: their optional parts differ by design.
        // zh-CN: 错误响应单独比较: 其可选部分按设计不同.
        val lsp4jMessages = (lsp4j.toAdapter + lsp4j.toClient).filterNot { it.isErrorResponse() }
        val kotlinxMessages = (kotlinx.toAdapter + kotlinx.toClient).filterNot { it.isErrorResponse() }
        assertEquals(lsp4jMessages.size, kotlinxMessages.size)
        lsp4jMessages.zip(kotlinxMessages).forEach { (written, handWritten) ->
            assertEquals(written.describe(), written.normalized(), handWritten.normalized())
        }
        val lsp4jError = lsp4j.toClient.single { it.isErrorResponse() }
        val kotlinxError = kotlinx.toClient.single { it.isErrorResponse() }
        assertEquals(kotlinxError.getString("message"), lsp4jError.getString("message"))
    }

    @Test
    fun `the hand-written model reads every frame lsp4j writes`() {
        (lsp4j.frames.toAdapter + lsp4j.frames.toClient).forEach { frame ->
            val message = DapJson.decodeFromString(DapMessage.serializer(), frame)
            assertTrue(message.seq > 0)
        }
    }

    private fun assertNoNull(codec: String, value: Any?, path: String = "$") {
        when (value) {
            JSONObject.NULL -> throw AssertionError("$codec writes an explicit null at $path")
            is JSONObject -> value.keys().forEach { key -> assertNoNull(codec, value.get(key), "$path.$key") }
            is JSONArray -> (0 until value.length()).forEach { index -> assertNoNull(codec, value.get(index), "$path[$index]") }
        }
    }

    /**
     * Plain maps and lists for comparison; the compile classpath sees the org.json API of android.jar, which has no toMap.
     * zh-CN: 转成普通 Map 与 List 以便比较; 编译类路径看到的是 android.jar 的 org.json API, 其中没有 toMap.
     */
    private fun Any?.normalized(): Any? = when (this) {
        is JSONObject -> keys().asSequence().associateWith { key -> get(key).normalized() }
        is JSONArray -> (0 until length()).map { index -> get(index).normalized() }
        else -> this
    }

    private fun JSONObject.describe(): String = when (getString("type")) {
        "request" -> "request ${getString("command")}"
        "response" -> "response ${getString("command")} ${getInt("request_seq")} ${getBoolean("success")}"
        "event" -> "event ${getString("event")}"
        else -> "unknown ${getString("type")}"
    }

    private fun JSONObject.isErrorResponse(): Boolean = getString("type") == "response" && !getBoolean("success")

    private class Frames(val toAdapter: List<String>, val toClient: List<String>)

    private class Recorded(val run: SpikeReport.Run, val frames: Frames) {
        val toAdapter: List<JSONObject> = frames.toAdapter.map { JSONObject(it) }
        val toClient: List<JSONObject> = frames.toClient.map { JSONObject(it) }
    }

    private fun record(roundTrip: (MemoryConnection) -> SpikeReport.Run): Recorded {
        val connection = MemoryConnection()
        val run = roundTrip(connection)
        return Recorded(run, Frames(parseFrames(connection.toAdapter.transcript()), parseFrames(connection.toClient.transcript())))
    }

    /**
     * Splits a transcript into frame bodies and checks that every `Content-Length` counts the UTF-8 bytes of its body.
     * zh-CN: 把字节记录切分成帧正文, 并检查每个 `Content-Length` 都等于正文的 UTF-8 字节数.
     */
    private fun parseFrames(bytes: ByteArray): List<String> {
        val bodies = mutableListOf<String>()
        var position = 0
        while (position < bytes.size) {
            val headerEnd = (position..bytes.size - 4).firstOrNull { index ->
                bytes[index] == CR && bytes[index + 1] == LF && bytes[index + 2] == CR && bytes[index + 3] == LF
            } ?: throw AssertionError("unterminated header at byte $position")
            val header = String(bytes, position, headerEnd - position, Charsets.US_ASCII)
            val length = header.substringAfter("Content-Length:").trim().toInt()
            val bodyStart = headerEnd + 4
            assertTrue("Content-Length $length exceeds the transcript", bodyStart + length <= bytes.size)
            val body = String(bytes, bodyStart, length, Charsets.UTF_8)
            assertEquals("Content-Length counts UTF-8 bytes", length, body.toByteArray(Charsets.UTF_8).size)
            JSONObject(body)
            bodies += body
            position = bodyStart + length
        }
        return bodies
    }

    private companion object {
        const val CR: Byte = 13
        const val LF: Byte = 10
    }

}

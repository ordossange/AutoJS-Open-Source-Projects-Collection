package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.put
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Decoding of client messages, the error answer layout and the client info of `initialize` (roadmap P3.2).
 * zh-CN: 客户端消息的解码, 错误应答的结构与 `initialize` 的客户端信息 (路线图 P3.2).
 */
class DapMessagesTest {

    private fun decode(text: String) = DapCodec.decode(text.toByteArray(Charsets.UTF_8))

    private fun parse(bytes: ByteArray): JsonObject = DapJson.parseToJsonElement(bytes.toString(Charsets.UTF_8)).jsonObject

    @Test
    fun `requests decode with and without arguments`() {
        val request = decode("{\"seq\":7,\"type\":\"request\",\"command\":\"initialize\",\"arguments\":{\"clientID\":\"vscode\"}}")
        assertEquals(DapIncoming.Request(7, "initialize", buildJsonObject { put("clientID", "vscode") }), request)
        assertEquals(DapIncoming.Request(8, "threads", DapCodec.EMPTY), decode("{\"seq\":8,\"type\":\"request\",\"command\":\"threads\"}"))
        assertEquals(
            DapIncoming.Request(9, "threads", DapCodec.EMPTY),
            decode("{\"seq\":9,\"type\":\"request\",\"command\":\"threads\",\"arguments\":null,\"extra\":1}"),
        )
    }

    @Test
    fun `whole decimals read as integers, fractions and out of range numbers do not`() {
        // Decision T302 (gap G1): LSP4J (Gson) clients send integers of a startDebugging configuration back as decimals.
        // zh-CN: 决策 T302 (缺口 G1): 基于 LSP4J (Gson) 的客户端把 startDebugging 配置里的整数回传成小数.
        val values = DapJson.parseToJsonElement(
            "{\"a\":60000.0,\"b\":6e4,\"c\":2.50E1,\"d\":-0.0,\"e\":9223372036854775807,\"f\":-9.223372036854775808e18," +
                "\"g\":1.5,\"h\":6.00001e4,\"i\":1e19,\"j\":9223372036854775808.0,\"k\":\"60000\",\"l\":true,\"m\":null,\"n\":1e-400}",
        ).jsonObject
        assertEquals(60_000L, values.long("a"))
        assertEquals(60_000L, values.long("b"))
        assertEquals(25L, values.long("c"))
        assertEquals(0L, values.long("d"))
        assertEquals(Long.MAX_VALUE, values.long("e"))
        assertEquals(Long.MIN_VALUE, values.long("f"))
        for (key in listOf("g", "h", "i", "j", "k", "l", "m", "n", "absent")) assertNull(key, values.long(key))
        assertEquals(60_000, values.int("a"))
        assertNull(values.int("e"))
        assertEquals(DapIncoming.Request(3, "threads", DapCodec.EMPTY), decode("{\"seq\":3.0,\"type\":\"request\",\"command\":\"threads\"}"))
    }

    @Test
    fun `requests with a usable seq but wrong fields are bad requests`() {
        assertTrue(decode("{\"seq\":1,\"type\":\"request\"}") is DapIncoming.BadRequest)
        assertTrue(decode("{\"seq\":1,\"type\":\"request\",\"command\":\"\"}") is DapIncoming.BadRequest)
        val bad = decode("{\"seq\":2,\"type\":\"request\",\"command\":\"next\",\"arguments\":[1]}")
        assertEquals(DapIncoming.BadRequest(2, "next", "\"arguments\" is not an object"), bad)
    }

    @Test
    fun `bodies that are not DAP messages are invalid`() {
        for (text in listOf(
            "not json",
            "[1,2]",
            "\"text\"",
            "{}",
            "{\"seq\":1,\"type\":\"event\",\"event\":\"output\"}",
            "{\"seq\":1,\"type\":\"other\"}",
            "{\"type\":\"request\",\"command\":\"threads\"}",
            "{\"seq\":\"1\",\"type\":\"request\",\"command\":\"threads\"}",
            "{\"seq\":1.5,\"type\":\"request\",\"command\":\"threads\"}",
            "{\"seq\":1,\"type\":\"response\",\"command\":\"runInTerminal\"}",
        )) {
            assertTrue(text, decode(text) is DapIncoming.Invalid)
        }
    }

    @Test
    fun `responses to reverse requests decode`() {
        val response = decode("{\"seq\":3,\"type\":\"response\",\"request_seq\":12,\"command\":\"runInTerminal\",\"success\":true,\"body\":{\"processId\":5}}")
        response as DapIncoming.Response
        assertEquals(12L, response.requestSeq)
        assertTrue(response.success)
        assertEquals("runInTerminal", response.command)
    }

    @Test
    fun `encode puts seq first and replaces a stray seq`() {
        val encoded = DapCodec.encode(buildJsonObject { put("seq", 99); put("type", "event"); put("event", "output") }, 4)
        val text = encoded.toString(Charsets.UTF_8)
        assertTrue(text, text.startsWith("{\"seq\":4,"))
        assertEquals(JsonPrimitive(4), parse(encoded)["seq"])
    }

    @Test
    fun `error answers carry the code as message and the text in body error`() {
        val request = DapIncoming.Request(5, "launch", DapCodec.EMPTY)
        val error = DapOut.error(request, DapTexts.NOT_SUPPORTED_YET)
        assertEquals(JsonPrimitive(false), error["success"])
        assertEquals(JsonPrimitive(5L), error["request_seq"])
        assertEquals(JsonPrimitive("launch"), error["command"])
        assertEquals(JsonPrimitive(DapError.CODE_NOT_SUPPORTED_YET), error["message"])
        val body = error.obj("body")!!.obj("error")!!
        assertEquals(DapError.ID_NOT_SUPPORTED_YET.toLong(), body.long("id"))
        assertEquals(DapTexts.NOT_SUPPORTED_YET.text, body.string("format"))
        assertEquals(true, body.boolean("showUser"))
    }

    @Test
    fun `adapter texts are ASCII without braces and error ids are unique`() {
        val errors = listOf(
            DapTexts.NOT_INITIALIZED, DapTexts.UNSUPPORTED_REQUEST, DapTexts.TOO_MANY_SESSIONS, DapTexts.HOST_UNAVAILABLE,
            DapTexts.ALREADY_INITIALIZED, DapTexts.NOT_SUPPORTED_YET, DapTexts.SESSION_ENDING, DapTexts.invalidRequest("a {b}"),
        )
        assertEquals(errors.size, errors.map { it.id }.toSet().size)
        assertEquals(errors.size, errors.map { it.code }.toSet().size)
        val texts = errors.map { it.text } + listOf(
            DapTexts.notDap("x"), DapTexts.handshakeTimeout(30_000), DapTexts.SERVER_STOPPING,
            DapTexts.hostLost("host_died"), DapTexts.hostLost("host_shutdown"), DapTexts.hostLost("other"),
            DapTexts.broken(DapFramingException(DapFramingException.Kind.MALFORMED, "empty header")),
        )
        for (text in texts) {
            assertTrue(text, text.all { it.code in 0x20..0x7e })
            assertFalse(text, text.contains('{') || text.contains('}'))
            assertTrue(text, text.startsWith(DapTexts.PREFIX))
        }
    }

    @Test
    fun `output events end with a line break`() {
        val event = DapOut.output(DapOut.CATEGORY_IMPORTANT, "line")
        assertEquals("line\n", event.obj("body")!!.string("output"))
        assertEquals("line\n", DapOut.output(DapOut.CATEGORY_CONSOLE, "line\n").obj("body")!!.string("output"))
        assertNull(DapOut.terminated()["body"])
    }

    @Test
    fun `client info takes DAP defaults and cleans names`() {
        val defaults = DapClientInfo.from(DapCodec.EMPTY)
        assertTrue(defaults.linesStartAt1)
        assertTrue(defaults.columnsStartAt1)
        assertEquals(DapClientInfo.PATH_FORMAT_PATH, defaults.pathFormat)
        assertNull(defaults.brokerClientName)
        val info = DapClientInfo.from(
            buildJsonObject {
                put("clientID", "vscode")
                put("clientName", " Visual\u0007 Studio Code ")
                put("linesStartAt1", false)
                put("columnsStartAt1", false)
                put("pathFormat", "uri")
                put("supportsStartDebuggingRequest", true)
            },
        )
        assertEquals("Visual Studio Code", info.clientName)
        assertEquals("Visual Studio Code", info.brokerClientName)
        assertFalse(info.linesStartAt1)
        assertFalse(info.columnsStartAt1)
        assertEquals(DapClientInfo.PATH_FORMAT_URI, info.pathFormat)
        assertTrue(info.supportsStartDebuggingRequest)
        assertEquals(DapClientInfo.PATH_FORMAT_PATH, DapClientInfo.from(buildJsonObject { put("pathFormat", "odd") }).pathFormat)
        val wide = DapClientInfo.from(buildJsonObject { put("clientName", "中".repeat(200)) })
        assertEquals(85, wide.brokerClientName!!.length)
        assertEquals("ab", DapClientInfo.truncateUtf8("ab😀", 5))
    }

}

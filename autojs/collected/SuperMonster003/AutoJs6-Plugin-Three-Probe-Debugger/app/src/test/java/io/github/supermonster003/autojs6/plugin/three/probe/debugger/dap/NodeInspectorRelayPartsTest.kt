package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonObject
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract as C
import org.autojs.plugin.debug.adapter.api.DebugAdapterFields as F
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.EOFException
import java.io.IOException

/**
 * Roadmap P3.7: the pure parts of the Node.js Inspector relay (the host's launch answer, HTTP heads, WebSocket framing,
 * the CDP context watch of Q69 = A) that the end-to-end test on a device does not reach.
 * zh-CN: 路线图 P3.7: Node.js Inspector 中继中设备端到端测试覆盖不到的纯函数部分 (宿主的 launch 应答, HTTP 头部, WebSocket 分帧,
 * Q69 = A 的 CDP 上下文观察).
 */
class NodeInspectorRelayPartsTest {

    @Test
    fun theLaunchAnswerGivesTheInspector() {
        val inspector = NodeInspector.from(answer()).getOrThrow()
        assertEquals("node:3", inspector.targetId)
        assertEquals("app.mjs", inspector.name)
        assertEquals("exec-3", inspector.executionId)
        assertEquals("127.0.0.1", inspector.host)
        assertEquals(40123, inspector.port)
        assertEquals("file:///data/user/0/x/files/executions/3/app.mjs", inspector.entryUrl)
        assertEquals("/data/user/0/x/files/executions/3", inspector.remoteRoot)
        assertEquals(30_000L, inspector.waitForFrontendTimeoutMs)
        assertEquals("fail", inspector.waitTimeoutAction)
        // Only the address is required. zh-CN: 只有地址是必需的.
        val bare = NodeInspector.from(answer(node = { put(F.INSPECTOR_HOST, "::1"); put(F.INSPECTOR_PORT, 9229) }, name = null)).getOrThrow()
        assertNull(bare.name)
        assertNull(bare.entryUrl)
        assertNull(bare.waitForFrontendTimeoutMs)
    }

    @Test
    fun aLaunchAnswerWithoutAUsableInspectorIsRefused() {
        val cases = mapOf(
            "no targetId" to buildJsonObject { putJsonObject(F.NODE) { put(F.INSPECTOR_HOST, "127.0.0.1"); put(F.INSPECTOR_PORT, 9229) } },
            "no node object" to buildJsonObject { putJsonObject(F.TARGET) { put(F.TARGET_ID, "node:1") } },
            "no inspectorHost" to answer(node = { put(F.INSPECTOR_PORT, 9229) }),
            "inspectorHost is not a loopback address" to answer(node = { put(F.INSPECTOR_HOST, "192.168.1.5"); put(F.INSPECTOR_PORT, 9229) }),
            "no valid inspectorPort" to answer(node = { put(F.INSPECTOR_HOST, "127.0.0.1"); put(F.INSPECTOR_PORT, 70_000) }),
        )
        for ((reason, result) in cases) {
            val failure = NodeInspector.from(result).exceptionOrNull()
            assertEquals(reason, reason, failure?.message)
        }
    }

    @Test
    fun onlyLoopbackHostsAreReached() {
        for (host in listOf("127.0.0.1", "127.9.0.1", "::1", "[::1]", "localhost", "LOCALHOST")) assertTrue(host, NodeInspector.isLoopback(host))
        for (host in listOf("0.0.0.0", "10.0.2.2", "128.0.0.1", "127.0.0", "example.com", "::", "")) assertFalse(host, NodeInspector.isLoopback(host))
    }

    @Test
    fun httpHeadsAreReadUpToTheEmptyLine() {
        val text = "GET /abc HTTP/1.1${CRLF}Host: 127.0.0.1:8348${CRLF}Upgrade: WebSocket${CRLF}Connection: keep-alive, Upgrade$CRLF$CRLF{rest}"
        val input = ByteArrayInputStream(text.toByteArray(Charsets.ISO_8859_1))
        val head = HttpHead.read(input, 1024)!!
        assertEquals("/abc", head.path)
        assertEquals("127.0.0.1:8348", head.header("host"))
        assertTrue(head.isWebSocketUpgrade)
        assertEquals("{rest}", String(input.readBytes(), Charsets.ISO_8859_1))
        assertFalse(HttpHead.read(ByteArrayInputStream("GET /json HTTP/1.1$CRLF$CRLF".toByteArray()), 1024)!!.isWebSocketUpgrade)
        assertEquals(101, HttpHead.read(ByteArrayInputStream("HTTP/1.1 101 Switching Protocols$CRLF$CRLF".toByteArray()), 1024)!!.status)
        // A stream that ends before any byte has no head; one that ends inside a head or runs too long fails.
        // zh-CN: 第一个字节之前就结束的流没有头部; 在头部中间结束或过长的流报错.
        assertNull(HttpHead.read(ByteArrayInputStream(ByteArray(0)), 1024))
        assertThrows(EOFException::class.java) { HttpHead.read(ByteArrayInputStream("GET / HTTP/1.1$CRLF".toByteArray()), 1024) }
        assertThrows(IOException::class.java) { HttpHead.read(ByteArrayInputStream(ByteArray(2048) { 'a'.code.toByte() }), 1024) }
    }

    @Test
    fun webSocketFramesAreReadWhole() {
        val text = """{"id":1,"method":"Runtime.enable"}"""
        val mask = byteArrayOf(0x11, 0x22, 0x33, 0x44)
        val masked = frame(text.toByteArray(), mask)
        val plain = frame(ByteArray(300) { 'x'.code.toByte() }, null)
        val input = ByteArrayInputStream(masked + plain)
        val first = WsFrames.read(input, 4096) as WsFrames.Whole
        assertArrayEquals(masked, first.bytes)
        assertTrue(first.isFinalText)
        assertEquals(text, first.text())
        val second = WsFrames.read(input, 4096) as WsFrames.Whole
        assertEquals(300L, second.payloadLength)
        assertEquals("x".repeat(300), second.text())
        assertNull(WsFrames.read(input, 4096))
        // Above the buffering limit only the header is read; the payload is copied afterwards.
        // zh-CN: 超过缓冲上限时只读帧头; 负载随后复制.
        val large = ByteArrayInputStream(plain)
        val head = WsFrames.read(large, 64) as WsFrames.Large
        assertEquals(4, head.header.size)
        val out = ByteArrayOutputStream()
        WsFrames.copyPayload(large, out, head.payloadLength)
        assertEquals(300, out.size())
        assertThrows(EOFException::class.java) { WsFrames.read(ByteArrayInputStream(masked.copyOf(masked.size - 3)), 4096) }
        assertArrayEquals(byteArrayOf(0x88.toByte(), 0x02, 0x03, 0xE8.toByte()), WsFrames.CLOSE_NORMAL)
    }

    @Test
    fun theWatchEndsWithTheDefaultContext() {
        val watch = CdpContextWatch()
        assertFalse(watch.onInspectorText("""{"id":1,"result":{}}"""))
        assertFalse(watch.onInspectorText(created(2, false)))
        assertFalse(watch.onInspectorText(created(1, true)))
        assertFalse("another context ends", watch.onInspectorText(destroyed(2)))
        assertFalse(watch.onInspectorText("""{"method":"Debugger.resumed","params":{}}"""))
        assertTrue("the default context ends", watch.onInspectorText(destroyed(1)))
        // Without any created context every destroyed context counts. zh-CN: 没有见过任何创建的上下文时, 任一上下文的销毁都算.
        assertTrue(CdpContextWatch().onInspectorText(destroyed(7)))
        assertFalse(CdpContextWatch().onInspectorText("""{"method":"Runtime.executionContextDestroyed""""))
    }

    private fun answer(
        node: (kotlinx.serialization.json.JsonObjectBuilder.() -> Unit)? = null,
        name: String? = "app.mjs",
    ): JsonObject = buildJsonObject {
        putJsonObject(F.TARGET) {
            put(F.TARGET_ID, "node:3")
            name?.let { put(F.NAME, it) }
        }
        put(F.PROTOCOL, C.PROTOCOL_CDP)
        putJsonObject(F.NODE) {
            if (node != null) {
                node()
            } else {
                put(F.EXECUTION_ID, "exec-3")
                put(F.INSPECTOR_HOST, "127.0.0.1")
                put(F.INSPECTOR_PORT, 40123)
                put(F.INSPECTOR_ENTRY_URL, "file:///data/user/0/x/files/executions/3/app.mjs")
                put(F.INSPECTOR_REMOTE_ROOT, "/data/user/0/x/files/executions/3")
                put(F.INSPECTOR_WAIT_FOR_FRONTEND_TIMEOUT_MS, 30_000L)
                put(F.INSPECTOR_WAIT_TIMEOUT_ACTION, "fail")
            }
        }
    }

    private fun frame(payload: ByteArray, mask: ByteArray?): ByteArray {
        val out = ByteArrayOutputStream()
        out.write(0x81)
        val maskBit = if (mask != null) 0x80 else 0
        when {
            payload.size < 126 -> out.write(maskBit or payload.size)
            else -> {
                out.write(maskBit or 126)
                out.write(payload.size shr 8)
                out.write(payload.size and 0xff)
            }
        }
        if (mask != null) {
            out.write(mask)
            for (i in payload.indices) out.write(payload[i].toInt() xor mask[i and 3].toInt())
        } else {
            out.write(payload)
        }
        return out.toByteArray()
    }

    private fun created(id: Int, isDefault: Boolean) =
        """{"method":"Runtime.executionContextCreated","params":{"context":{"id":$id,"origin":"","name":"n","auxData":{"isDefault":$isDefault}}}}"""

    private fun destroyed(id: Int) = """{"method":"Runtime.executionContextDestroyed","params":{"executionContextId":$id}}"""

    private companion object {
        val CRLF = Char(13).toString() + Char(10).toString()
    }

}

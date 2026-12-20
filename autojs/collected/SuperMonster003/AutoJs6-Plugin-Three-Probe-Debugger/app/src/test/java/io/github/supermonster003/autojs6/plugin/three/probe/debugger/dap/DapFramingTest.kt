package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.InputStream

/**
 * The DAP base protocol of roadmap P3.2: `Content-Length` framing, the 16 MiB ceiling and the refusal of malformed
 * headers, without reading a body that is too large.
 * zh-CN: 路线图 P3.2 的 DAP 基础协议: `Content-Length` 分帧, 16 MiB 上限与畸形头部的拒绝, 超长正文不会被读取.
 */
class DapFramingTest {

    private fun reader(vararg chunks: ByteArray, max: Int = DapWire.MAX_MESSAGE_BYTES) =
        DapFrameReader(ByteArrayInputStream(chunks.fold(ByteArray(0)) { all, next -> all + next }), max)

    private fun ascii(text: String) = text.toByteArray(Charsets.US_ASCII)

    private fun expect(kind: DapFramingException.Kind, frame: DapFrameReader): DapFramingException =
        assertThrows(DapFramingException::class.java) { frame.read() }.also { assertEquals(kind, it.kind) }

    @Test
    fun `frames round trip and the stream ends between frames`() {
        val first = "{\"seq\":1}".toByteArray()
        val second = "{\"text\":\"é中\"}".toByteArray(Charsets.UTF_8)
        val frames = reader(DapWire.encode(first), DapWire.encode(second))
        assertArrayEquals(first, frames.read())
        assertArrayEquals(second, frames.read())
        assertNull(frames.read())
    }

    @Test
    fun `the encoded header counts bytes, not characters`() {
        val body = "中".toByteArray(Charsets.UTF_8)
        val frame = DapWire.encode(body)
        assertEquals("Content-Length: 3\r\n\r\n", String(frame, 0, frame.size - 3, Charsets.US_ASCII))
    }

    @Test
    fun `other header fields are ignored and the field name is case insensitive`() {
        val frames = reader(ascii("Content-Type: application/vscode-jsonrpc; charset=utf-8\r\ncontent-length:\t2\r\n\r\n{}"))
        assertArrayEquals(ascii("{}"), frames.read())
    }

    @Test
    fun `a body of exactly the limit is read`() {
        val body = ByteArray(1024) { 'x'.code.toByte() }
        assertArrayEquals(body, reader(DapWire.encode(body), max = 1024).read())
    }

    @Test
    fun `a declared length above the limit is refused before the body is read`() {
        val endless = object : InputStream() {
            private val header = ascii("Content-Length: ${DapWire.MAX_MESSAGE_BYTES + 1}\r\n\r\n")
            private var index = 0
            var bodyBytesRead = 0

            override fun read(): Int {
                if (index < header.size) return header[index++].toInt()
                bodyBytesRead++
                return 'x'.code
            }
        }
        val error = expect(DapFramingException.Kind.TOO_LARGE, DapFrameReader(endless))
        assertEquals(DapWire.MAX_MESSAGE_BYTES + 1L, error.declaredLength)
        // Only the read-ahead buffer may have touched the body. zh-CN: 最多只有预读缓冲碰过正文.
        assertTrue("${endless.bodyBytesRead} body bytes read", endless.bodyBytesRead <= 64 * 1024)
    }

    @Test
    fun `malformed headers are refused`() {
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("\r\n{}")))
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("Content-Type: x\r\n\r\n{}")))
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("Content-Length: 2\n\n{}")))
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("Content-Length: -2\r\n\r\n{}")))
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("Content-Length: 2x\r\n\r\n{}")))
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("Content-Length: \r\n\r\n{}")))
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("Content-Length: 2\r\nContent-Length: 3\r\n\r\n{}")))
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("no colon here\r\n\r\n{}")))
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("Content-Length: 99999999999999999999\r\n\r\n")))
        expect(DapFramingException.Kind.MALFORMED, reader(byteArrayOf(0x43, 0x00, 0x0d, 0x0a, 0x0d, 0x0a)))
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("X-Long: ${"a".repeat(DapWire.MAX_HEADER_LINE_BYTES)}\r\n\r\n")))
        val many = (1..DapWire.MAX_HEADER_LINES + 1).joinToString("") { "X-$it: v\r\n" }
        expect(DapFramingException.Kind.MALFORMED, reader(ascii("${many}Content-Length: 2\r\n\r\n{}")))
    }

    @Test
    fun `a stream that ends inside a frame is truncated`() {
        expect(DapFramingException.Kind.TRUNCATED, reader(ascii("Content-Len")))
        expect(DapFramingException.Kind.TRUNCATED, reader(ascii("Content-Length: 2\r\n")))
        expect(DapFramingException.Kind.TRUNCATED, reader(ascii("Content-Length: 5\r\n\r\n{}")))
    }

}

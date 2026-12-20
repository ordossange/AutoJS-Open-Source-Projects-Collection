package io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike.kotlinx

import java.io.EOFException
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream

/**
 * The base protocol of DAP written by hand: `Content-Length: <bytes>` CRLF CRLF, then the UTF-8 JSON body. Other
 * header fields are read and ignored, as the specification allows.
 * zh-CN: 手写的 DAP 基础协议: `Content-Length: <字节数>` CRLF CRLF, 然后是 UTF-8 JSON 正文. 其他头字段按规范读取后忽略.
 */
internal class DapFrameWriter(private val output: OutputStream) {

    fun write(json: String) {
        val body = json.toByteArray(Charsets.UTF_8)
        val header = (CONTENT_LENGTH + ": " + body.size + CRLF + CRLF).toByteArray(Charsets.US_ASCII)
        synchronized(this) {
            output.write(header)
            output.write(body)
            output.flush()
        }
    }

}

internal class DapFrameReader(private val input: InputStream, private val maxBodyBytes: Int = MAX_BODY_BYTES) {

    /**
     * The next body, or null at the end of the stream between frames.
     * zh-CN: 下一帧的正文; 在帧之间遇到流结束时返回 null.
     */
    fun read(): String? {
        var length = -1
        while (true) {
            val line = readHeaderLine() ?: return null
            if (line.isEmpty()) break
            val colon = line.indexOf(':')
            if (colon > 0 && line.substring(0, colon).trim().equals(CONTENT_LENGTH, ignoreCase = true)) {
                length = line.substring(colon + 1).trim().toIntOrNull() ?: throw IOException("Invalid Content-Length")
            }
        }
        if (length !in 0..maxBodyBytes) throw IOException("Content-Length out of range: $length")
        val body = ByteArray(length)
        var filled = 0
        while (filled < length) {
            val count = input.read(body, filled, length - filled)
            if (count < 0) throw EOFException("Stream ended inside a frame body")
            filled += count
        }
        return String(body, Charsets.UTF_8)
    }

    private fun readHeaderLine(): String? {
        val line = StringBuilder()
        while (true) {
            val next = input.read()
            if (next < 0) {
                if (line.isEmpty()) return null
                throw EOFException("Stream ended inside a header")
            }
            if (next == CR) {
                if (input.read() != LF) throw IOException("Header line without LF")
                return line.toString()
            }
            if (line.length >= MAX_HEADER_CHARS) throw IOException("Header line too long")
            line.append(next.toChar())
        }
    }

    private companion object {
        const val MAX_HEADER_CHARS = 1024
        const val MAX_BODY_BYTES = 16 * 1024 * 1024
    }

}

private const val CONTENT_LENGTH = "Content-Length"

private const val CR = 13

private const val LF = 10

private val CRLF = charArrayOf(CR.toChar(), LF.toChar()).concatToString()

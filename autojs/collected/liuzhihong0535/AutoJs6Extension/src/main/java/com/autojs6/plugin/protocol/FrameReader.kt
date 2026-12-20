package com.autojs6.plugin.protocol

import java.io.InputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder

class FrameReader(private val input: InputStream) {
    private val headerBuf = ByteArray(8)

    fun readFrame(): Frame {
        readFully(headerBuf, 8)
        val bb = ByteBuffer.wrap(headerBuf).order(ByteOrder.BIG_ENDIAN)
        val length = bb.int
        val type = bb.int
        if (length <= 0 || length > 64 * 1024 * 1024) throw RuntimeException("Invalid frame length: $length")

        val payload = ByteArray(length)
        readFully(payload, length)
        return Frame(type, payload)
    }

    private fun readFully(buf: ByteArray, len: Int) {
        var offset = 0
        while (offset < len) {
            val read = input.read(buf, offset, len - offset)
            if (read == -1) throw RuntimeException("Connection closed")
            offset += read
        }
    }
}

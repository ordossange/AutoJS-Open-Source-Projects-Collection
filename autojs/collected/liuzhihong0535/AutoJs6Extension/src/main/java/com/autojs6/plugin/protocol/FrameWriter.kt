package com.autojs6.plugin.protocol

import java.io.OutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder

object FrameWriter {
    fun buildJsonFrame(msg: Message): ByteArray {
        val json = msg.toJson()
        return buildFrame(1, json.toByteArray(Charsets.UTF_8))
    }

    fun buildBinaryFrame(data: ByteArray): ByteArray {
        return buildFrame(2, data)
    }

    private fun buildFrame(type: Int, payload: ByteArray): ByteArray {
        val header = ByteBuffer.allocate(8).order(ByteOrder.BIG_ENDIAN)
        header.putInt(payload.size)
        header.putInt(type)
        val frame = ByteArray(8 + payload.size)
        System.arraycopy(header.array(), 0, frame, 0, 8)
        System.arraycopy(payload, 0, frame, 8, payload.size)
        return frame
    }

    fun writeFrame(output: OutputStream, frame: ByteArray) {
        output.write(frame)
        output.flush()
    }
}

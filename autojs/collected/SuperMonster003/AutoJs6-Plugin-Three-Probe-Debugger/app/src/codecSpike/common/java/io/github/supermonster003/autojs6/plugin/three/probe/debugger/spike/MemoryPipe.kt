package io.github.supermonster003.autojs6.plugin.three.probe.debugger.spike

import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.util.concurrent.LinkedBlockingQueue
import kotlin.math.min

/**
 * One direction of an in-memory connection for the codec spike (roadmap P0.3). Unlike `PipedInputStream` it does not
 * fail when the writing thread ends, which matters for lsp4j's pooled threads, and it keeps a copy of every byte so
 * the JVM tests can check the frames on the wire.
 * zh-CN: 编解码 spike (路线图 P0.3) 用的内存连接的一个方向. 与 `PipedInputStream` 不同, 写入线程结束后读取不会失败 (lsp4j
 * 使用线程池, 这一点很重要); 它还保留每个字节的副本, 供 JVM 测试检查线路上的帧.
 */
class MemoryPipe {

    private val chunks = LinkedBlockingQueue<ByteArray>()

    private val transcript = ByteArrayOutputStream()

    /** Bytes written so far. zh-CN: 到目前为止写入的字节. */
    fun transcript(): ByteArray = synchronized(transcript) { transcript.toByteArray() }

    val output: OutputStream = object : OutputStream() {

        override fun write(b: Int) = write(byteArrayOf(b.toByte()), 0, 1)

        override fun write(b: ByteArray, off: Int, len: Int) {
            if (len <= 0) return
            synchronized(transcript) { transcript.write(b, off, len) }
            chunks.put(b.copyOfRange(off, off + len))
        }

        override fun close() = chunks.put(END)

    }

    val input: InputStream = object : InputStream() {

        private var current = ByteArray(0)

        private var position = 0

        override fun read(): Int {
            val one = ByteArray(1)
            return if (read(one, 0, 1) < 0) -1 else one[0].toInt() and 0xFF
        }

        override fun read(b: ByteArray, off: Int, len: Int): Int {
            if (len == 0) return 0
            while (position >= current.size) {
                if (current === END) return -1
                current = chunks.take()
                position = 0
            }
            val count = min(len, current.size - position)
            System.arraycopy(current, position, b, off, count)
            position += count
            return count
        }

        override fun available(): Int = current.size - position

    }

    private companion object {
        /** End of stream marker, compared by identity. zh-CN: 流结束标记, 按引用比较. */
        val END = ByteArray(0)
    }

}

/**
 * A full-duplex in-memory connection between a DAP client and an adapter.
 * zh-CN: DAP 客户端与适配器之间的全双工内存连接.
 */
class MemoryConnection {

    val toAdapter = MemoryPipe()

    val toClient = MemoryPipe()

    fun close() {
        toAdapter.output.close()
        toClient.output.close()
    }

}

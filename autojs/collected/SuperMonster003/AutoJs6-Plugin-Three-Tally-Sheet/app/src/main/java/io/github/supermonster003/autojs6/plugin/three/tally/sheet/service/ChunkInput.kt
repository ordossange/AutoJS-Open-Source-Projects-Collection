package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.os.Build
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.os.SharedMemory
import android.system.ErrnoException
import android.system.Os
import android.system.OsConstants
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxOps

/**
 * Receives the row chunk of a `writeRows` or writer `addRows` request (host contract "Row Chunks", roadmap D31): the read-only shared memory
 * region `chunkMemory` when the request carries one, otherwise exactly `chunkBytes` bytes from offset 0 of the input
 * descriptor (an unlinked read-only temporary file). The decoded rows must match the `rowCount` the host announced.
 * zh-CN: 接收 `writeRows` 或写入器 `addRows` 请求的行块 (宿主契约 "Row Chunks", 路线图 D31): 请求带 `chunkMemory` 时从该只读共享内存区域读取, 否则从输入
 * 描述符 (已解除链接的只读临时文件) 偏移 0 处恰好读取 `chunkBytes` 字节. 解码出的行数必须与宿主声明的 `rowCount` 一致.
 */
internal object ChunkInput {

    fun rows(request: Bundle?, options: XlsxOptions, input: ParcelFileDescriptor?, op: String = XlsxOps.WRITE_ROWS): List<Any?> {
        val chunkBytes = options.int(XlsxContract.KEY_CHUNK_BYTES) ?: throw XlsxFailure.invalid("$op needs ${XlsxContract.KEY_CHUNK_BYTES}")
        RowJson.requireChunkBytes(chunkBytes)
        val bytes = shared(request, chunkBytes) ?: input?.let { read(it, chunkBytes) }
            ?: throw XlsxFailure.invalid("$op needs ${XlsxContract.KEY_CHUNK_MEMORY} or an input descriptor")
        val rows = RowJson.decode(bytes, chunkBytes)
        options.int(XlsxContract.KEY_ROW_COUNT)?.let { announced ->
            if (announced != rows.size) throw XlsxFailure.internal("the chunk holds ${rows.size} rows, the request announced $announced")
        }
        return rows
    }

    @Suppress("DEPRECATION")
    private fun shared(request: Bundle?, chunkBytes: Int): ByteArray? {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O_MR1) return null
        val memory = request?.getParcelable<SharedMemory>(XlsxContract.KEY_CHUNK_MEMORY) ?: return null
        return memory.use {
            if (it.size < chunkBytes) throw XlsxFailure.io("the shared chunk holds ${it.size} bytes, fewer than the $chunkBytes announced")
            val buffer = it.mapReadOnly()
            try {
                ByteArray(chunkBytes).also { bytes -> buffer.get(bytes) }
            } finally {
                SharedMemory.unmap(buffer)
            }
        }
    }

    private fun read(input: ParcelFileDescriptor, chunkBytes: Int): ByteArray {
        val bytes = ByteArray(chunkBytes)
        val fd = input.fileDescriptor
        var done = 0
        var sequential = false
        while (done < chunkBytes) {
            val count = try {
                if (sequential) Os.read(fd, bytes, done, chunkBytes - done) else Os.pread(fd, bytes, done, chunkBytes - done, done.toLong())
            } catch (e: ErrnoException) {
                if (!sequential && e.errno == OsConstants.ESPIPE) {
                    sequential = true
                    continue
                }
                throw XlsxFailure.io("reading the row chunk failed: ${e.message}", e)
            }
            if (count <= 0) throw XlsxFailure.io("the row chunk ended after $done of $chunkBytes bytes")
            done += count
        }
        return bytes
    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.os.Build
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.os.SharedMemory
import android.system.ErrnoException
import android.system.Os
import android.system.OsConstants
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowChunk
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.Closeable
import java.io.File
import java.io.FileOutputStream

/**
 * Hands row chunks to the host (host contract "Row Chunks", roadmap D31). With `sharedMemory` (API 27+) a chunk goes
 * into a read-only [SharedMemory] region (`chunkMemory`); otherwise a `readRows` chunk is written from offset 0 into the
 * fallback descriptor the host passed, and a streamed chunk into an unlinked temporary file opened read-only
 * (`chunkFd`). Every chunk is stamped with `chunkIndex`, `rowStart`, `rowCount` and `chunkBytes`. The returned
 * [Closeable] is the plugin's copy of the carrier: a reply is written after the call returns, so a `readRows` region is
 * closed on the next call or on close of the workbook, and a streamed one when `onRows` has returned.
 * zh-CN: 把行块交给宿主 (宿主契约 "Row Chunks", 路线图 D31). 带 `sharedMemory` (API 27+) 时行块放进只读 [SharedMemory] 区域
 * (`chunkMemory`); 否则 `readRows` 的行块从偏移 0 写进宿主传入的回落描述符, 流式行块写进以只读方式打开, 已解除链接的临时文件
 * (`chunkFd`). 每个行块都标上 `chunkIndex`, `rowStart`, `rowCount` 与 `chunkBytes`. 返回的 [Closeable] 是插件持有的载体副本:
 * 应答在调用返回之后才写出, 因此 `readRows` 的区域在下一次调用或工作簿关闭时关闭, 流式区域在 `onRows` 返回后关闭.
 */
internal object ChunkDelivery {

    /** The plugin side can hand out shared memory. zh-CN: 插件一侧可以提供共享内存. */
    val sharedMemoryAvailable: Boolean get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1

    /**
     * Puts a `readRows` chunk into [answer]: shared memory when [shared], otherwise [fallback]. Answers the region to
     * close later, null for the descriptor path.
     * zh-CN: 把 `readRows` 的行块放进 [answer]: [shared] 时用共享内存, 否则用 [fallback]. 返回稍后要关闭的区域, 描述符路径返回 null.
     */
    fun intoAnswer(chunk: RowChunk, answer: Bundle, shared: Boolean, fallback: ParcelFileDescriptor?): Closeable? {
        stamp(chunk, answer)
        if (shared && sharedMemoryAvailable) {
            val region = runCatching { region(chunk.bytes) }.getOrElse { error ->
                if (fallback == null) throw XlsxFailure.of(error)
                null
            }
            if (region != null) {
                answer.putParcelable(XlsxContract.KEY_CHUNK_MEMORY, region)
                return region
            }
        }
        fallback ?: throw XlsxFailure.invalid("readRows needs a fallback descriptor when shared memory is not used")
        write(fallback, chunk.bytes)
        return null
    }

    /**
     * A streamed chunk as the Bundle of `onRows` plus the carrier to close once the callback returned.
     * zh-CN: 流式行块: `onRows` 的 Bundle, 以及回调返回后要关闭的载体.
     */
    fun forStream(chunk: RowChunk, shared: Boolean, directory: File, version: Int): Pair<Bundle, Closeable> {
        val bundle = Answers.success(version)
        stamp(chunk, bundle)
        if (shared && sharedMemoryAvailable) {
            val region = runCatching { region(chunk.bytes) }.getOrNull()
            if (region != null) {
                bundle.putParcelable(XlsxContract.KEY_CHUNK_MEMORY, region)
                return bundle to region
            }
        }
        val descriptor = unlinkedReadOnly(directory, chunk.bytes)
        bundle.putParcelable(XlsxContract.KEY_CHUNK_FD, descriptor)
        return bundle to descriptor
    }

    private fun stamp(chunk: RowChunk, bundle: Bundle) {
        bundle.putInt(XlsxContract.KEY_CHUNK_INDEX, chunk.index)
        bundle.putInt(XlsxContract.KEY_ROW_START, chunk.rowStart)
        bundle.putInt(XlsxContract.KEY_ROW_COUNT, chunk.rowCount)
        bundle.putInt(XlsxContract.KEY_CHUNK_BYTES, chunk.bytes.size)
    }

    /** A read-only region holding [bytes]. zh-CN: 存放 [bytes] 的只读区域. */
    private fun region(bytes: ByteArray): SharedMemory {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O_MR1) throw XlsxFailure.unsupported("shared memory needs API 27")
        val memory = SharedMemory.create("tally-rows", maxOf(bytes.size, 1))
        try {
            val buffer = memory.mapReadWrite()
            try {
                buffer.put(bytes)
            } finally {
                SharedMemory.unmap(buffer)
            }
            memory.setProtect(OsConstants.PROT_READ)
            return memory
        } catch (e: Throwable) {
            memory.close()
            throw e
        }
    }

    /** Writes [bytes] at offset 0 without moving the descriptor's offset. zh-CN: 在偏移 0 写入 [bytes], 不移动描述符的偏移. */
    private fun write(descriptor: ParcelFileDescriptor, bytes: ByteArray) {
        try {
            var done = 0
            while (done < bytes.size) {
                val written = Os.pwrite(descriptor.fileDescriptor, bytes, done, bytes.size - done, done.toLong())
                if (written <= 0) throw XlsxFailure.io("the fallback descriptor accepted no bytes")
                done += written
            }
        } catch (e: ErrnoException) {
            throw XlsxFailure.io("writing the row chunk failed: ${e.message}", e)
        }
    }

    private fun unlinkedReadOnly(directory: File, bytes: ByteArray): ParcelFileDescriptor {
        directory.mkdirs()
        val file = File.createTempFile("chunk-", ".json", directory)
        try {
            FileOutputStream(file).use { it.write(bytes) }
            return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
        } finally {
            file.delete()
        }
    }

}

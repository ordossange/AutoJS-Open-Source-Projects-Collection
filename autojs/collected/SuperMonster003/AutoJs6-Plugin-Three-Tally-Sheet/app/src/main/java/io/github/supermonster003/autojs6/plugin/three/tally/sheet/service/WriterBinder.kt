package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.system.Os
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.JsonDocuments
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Handle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.CellWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.StreamingWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxBundles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.IXlsxWriter
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * The Binder face of a [StreamingWriter] (roadmap P2.3, D79), owned by the token that created it. `addSheet` and
 * `addRows` run on the calling thread; `close` completes the file on the worker pool as an operation whose completion
 * carries `result` and then releases the writer, so a later `abort` (the host closing its client) does nothing. `abort`
 * before `close`, or the handle closing with its token, drops the writer and empties its output; while `close` runs it
 * cancels the operation instead. The writer holds its own copy of the output descriptor until it is released.
 * zh-CN: [StreamingWriter] 的 Binder 接口 (路线图 P2.3, D79), 归创建它的令牌所有. `addSheet` 与 `addRows` 在调用线程上执行; `close`
 * 作为操作在工作池上完成文件, 完成通知带 `result`, 随后释放写入器, 因此之后的 `abort` (宿主关闭其客户端) 不做任何事. 在 `close` 之前
 * `abort`, 或句柄随其令牌关闭时, 丢弃写入器并清空其输出; `close` 执行期间则改为取消该操作. 写入器在释放前持有输出描述符的副本.
 */
internal class WriterBinder(
    private val engine: TallyEngine,
    private val token: String,
    private val guard: CallerGuard,
    private val writer: StreamingWriter,
    private val output: ParcelFileDescriptor,
    private val version: Int,
) : IXlsxWriter.Stub(), Handle {

    private val lock = Any()

    @Volatile
    private var closed = false

    /** `close` started; the operation releases the writer when it ends. zh-CN: `close` 已开始; 操作结束时释放写入器. */
    @Volatile
    private var closing = false

    override val busy: Boolean get() = engine.ops.isRunning(this)

    override fun addSheet(options: Bundle?): Bundle = respond(options) { opts, answer ->
        answer.putString(XlsxContract.KEY_SHEET_INFO, JsonDocuments.document(writer.addSheet(opts)))
    }

    override fun addRows(request: Bundle?, input: ParcelFileDescriptor?): Bundle = try {
        respond(request) { options, answer ->
            val style = CellWriter.choice(options.string(XlsxContract.KEY_STYLE), options.int(XlsxContract.KEY_STYLE_ID))
            val rows = ChunkInput.rows(request, options, input, ADD_ROWS)
            answer.putInt(XlsxContract.KEY_ROW_COUNT, writer.addRows(rows, style).coerceAtMost(Int.MAX_VALUE.toLong()).toInt())
        }
    } finally {
        input.closeQuietly()
    }

    override fun close(request: Bundle?, callback: IXlsxProgressCallback?): Long {
        var duplicate: ParcelFileDescriptor? = null
        try {
            guard.check()
            try {
                XlsxBundles.checkRequestSize(request)
                val options = XlsxBundles.options(request)
                val version = options.contractVersion()
                callback ?: throw XlsxFailure.invalid("close needs a progress callback")
                synchronized(lock) {
                    checkOpen()
                    engine.registry.touch(this)
                    val copy = output.dup().also { duplicate = it }
                    val task = SaveTask(engine, engine.ops.start(token, this), version, copy, callback, fresh = writer.workbook, done = { release(truncate = false) }) { out, op, progress ->
                        synchronized(lock) { writer.finish(out, engine.registry.tempDirectory(token), op, progress) }
                    }
                    closing = true
                    try {
                        val id = task.start()
                        duplicate = null
                        return id
                    } catch (e: Throwable) {
                        // A close that did not start may be sent again. zh-CN: 未能启动的 close 可以重新发送.
                        closing = false
                        throw e
                    }
                }
            } catch (e: Throwable) {
                throw Answers.rethrow(e)
            }
        } finally {
            duplicate.closeQuietly()
        }
    }

    /**
     * Contract version 2 (roadmap P8.3, D251): `writer.addChart` adds a chart to the current sheet of an xlsx writer
     * (`UNSUPPORTED` for csv and tsv); its series keep references only, with empty caches.
     * zh-CN: 契约版本 2 (路线图 P8.3, D251): `writer.addChart` 把图表加到 xlsx 写入器的当前工作表 (csv 与 tsv 报 `UNSUPPORTED`);
     * 其系列只保留引用, 缓存为空.
     */
    override fun addChart(request: Bundle?): Bundle = respond(request) { opts, answer ->
        val chart = writer.addChart(opts)
        answer.putInt(XlsxContract.KEY_INDEX, chart.index)
        answer.putString(XlsxContract.KEY_NAME, chart.name)
    }

    override fun abort() {
        guard.check()
        closeHandle()
    }

    override fun closeHandle() {
        engine.ops.cancelOwnedBy(this)
        // A running close ends its operation and releases the writer then. zh-CN: 正在执行的 close 结束其操作时释放写入器.
        if (closing) return
        release(truncate = true)
    }

    private fun release(truncate: Boolean) {
        synchronized(lock) {
            if (closed) return
            closed = true
            runCatching { writer.discard() }
            if (truncate) runCatching { Os.ftruncate(output.fileDescriptor, 0) }
            runCatching { output.close() }
        }
        engine.registry.unregister(this)
    }

    private inline fun respond(request: Bundle?, crossinline block: (XlsxOptions, Bundle) -> Unit): Bundle {
        guard.check()
        return Answers.answer(request) { options, answer ->
            synchronized(lock) {
                checkOpen()
                engine.registry.touch(this)
                block(options, answer)
            }
        }
    }

    private fun checkOpen() {
        if (closed) throw XlsxFailure.sessionClosed("the writer is closed")
        if (closing) throw XlsxFailure.sessionClosed("the writer is closing")
    }

    private companion object {

        const val ADD_ROWS = "addRows"

        fun ParcelFileDescriptor?.closeQuietly() {
            runCatching { this?.close() }
        }

    }

}

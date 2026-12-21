package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.os.IBinder
import android.os.ParcelFileDescriptor
import android.os.RemoteException
import android.system.Os
import android.system.OsConstants
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.JsonDocuments
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.ProgressThrottle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxOps
import java.io.BufferedOutputStream
import java.io.FileOutputStream
import java.io.OutputStream

/**
 * One long operation that writes a file to the host's output descriptor (`save` and the writer's `close`): runs
 * [work] on the worker pool, answers `onComplete { result }` with the JSON of what [work] returned, or empties the
 * output and answers `onError` (`CANCELLED` once cancelled). The death of the callback binder cancels it. [fresh] false
 * keeps what the output already holds (a csv writer has written its records there); [done] runs once the task ends.
 * [work] reports the rows it has written to the [RowProgress] it gets (stage `save`, at most once per
 * `PROGRESS_THROTTLE_MS`); one report of 100 % follows before `onComplete` (roadmap appendix D Q43 (a), D120).
 * zh-CN: 一个向宿主输出描述符写文件的长操作 (`save` 与写入器的 `close`): 在工作池中运行 [work], 以 [work] 返回内容的 JSON 应答
 * `onComplete { result }`, 或清空输出并应答 `onError` (已取消时为 `CANCELLED`). 回调 Binder 死亡时取消本操作. [fresh] 为 false 时
 * 保留输出中已有的内容 (csv 写入器已把记录写在那里); [done] 在任务结束时运行. [work] 把已写出的行数报告给它收到的 [RowProgress]
 * (阶段 `save`, 每 `PROGRESS_THROTTLE_MS` 至多一次); `onComplete` 之前再报告一次 100 % (路线图附录 D Q43 (a), D120).
 */
internal class SaveTask(
    private val engine: TallyEngine,
    private val op: Op,
    private val version: Int,
    private val output: ParcelFileDescriptor,
    private val callback: IXlsxProgressCallback,
    private val fresh: Boolean = true,
    private val done: () -> Unit = {},
    private val work: (OutputStream, Op, RowProgress) -> Map<String, Any?>,
) : IBinder.DeathRecipient {

    private val progress = ProgressReporter(engine, op, version, callback, XlsxOps.SAVE, finishes = true)

    fun link() = callback.asBinder().linkToDeath(this, 0)

    override fun binderDied() {
        engine.ops.cancel(op.id, op.token)
    }

    fun run() {
        try {
            op.checkCancelled()
            // The host passes an empty temporary file; truncating guards against leftovers. zh-CN: 宿主传入空的临时文件; 截断以防残留内容.
            if (fresh) runCatching {
                Os.ftruncate(output.fileDescriptor, 0)
                Os.lseek(output.fileDescriptor, 0, OsConstants.SEEK_SET)
            }
            val out = BufferedOutputStream(FileOutputStream(output.fileDescriptor), BUFFER_BYTES)
            val result = work(out, op, progress)
            out.flush()
            runCatching { output.fileDescriptor.sync() }
            op.checkCancelled()
            progress.finish()
            callback.onComplete(op.id, Answers.success(version).apply { putString(XlsxContract.KEY_RESULT, JsonDocuments.document(result)) })
        } catch (e: Throwable) {
            runCatching { Os.ftruncate(output.fileDescriptor, 0) }
            if (e !is RemoteException) {
                val error = if (op.cancelled) XlsxFailure.cancelled("operation ${op.id} was cancelled") else e
                runCatching { callback.onError(op.id, Answers.failure(version, error)) }
            }
        } finally {
            runCatching { output.close() }
            runCatching { done() }
            engine.ops.finish(op)
            runCatching { callback.asBinder().unlinkToDeath(this, 0) }
        }
    }

    /**
     * Starts the task: links it to the callback and submits it, finishing [op] when either fails.
     * zh-CN: 启动任务: 关联回调并提交, 任一步失败时结束 [op].
     */
    fun start(): Long {
        try {
            link()
            engine.pool.submit(this::run)
        } catch (e: Throwable) {
            engine.ops.finish(op)
            throw e
        }
        return op.id
    }

    companion object {

        internal const val BUFFER_BYTES = 64 * 1024

    }

}

/**
 * One `split` (roadmap P2.8, D94): like [SaveTask] with one output per part of the plan. Every output is emptied
 * before [work] runs and again when it fails or is cancelled; progress is reported by rows (stage `split`) at most once
 * per `PROGRESS_THROTTLE_MS`. The outputs are closed when the task ends.
 * zh-CN: 一次 `split` (路线图 P2.8, D94): 与 [SaveTask] 相同, 只是计划的每部分一个输出. [work] 运行之前清空每个输出, 失败或被取消时再次清空;
 * 按行报告进度 (阶段 `split`), 每 `PROGRESS_THROTTLE_MS` 至多一次. 任务结束时关闭各输出.
 */
internal class SplitTask(
    private val engine: TallyEngine,
    private val op: Op,
    private val version: Int,
    private val outputs: List<ParcelFileDescriptor>,
    private val callback: IXlsxProgressCallback,
    /** The progress stage: `split`, or `renderImage` for the render of a workbook (P10.2). zh-CN: 进度阶段: `split`, 工作簿渲染 (P10.2) 为 `renderImage`. */
    private val stage: String = XlsxOps.SPLIT,
    private val work: (List<OutputStream>, Op, RowProgress) -> Map<String, Any?>,
) : IBinder.DeathRecipient {

    private val progress = ProgressReporter(engine, op, version, callback, stage)

    override fun binderDied() {
        engine.ops.cancel(op.id, op.token)
    }

    fun run() {
        try {
            op.checkCancelled()
            outputs.forEach { output ->
                runCatching {
                    Os.ftruncate(output.fileDescriptor, 0)
                    Os.lseek(output.fileDescriptor, 0, OsConstants.SEEK_SET)
                }
            }
            val streams = outputs.map { BufferedOutputStream(FileOutputStream(it.fileDescriptor), SaveTask.BUFFER_BYTES) }
            val result = work(streams, op, progress)
            streams.forEach { it.flush() }
            outputs.forEach { runCatching { it.fileDescriptor.sync() } }
            op.checkCancelled()
            callback.onComplete(op.id, Answers.success(version).apply { putString(XlsxContract.KEY_RESULT, JsonDocuments.document(result)) })
        } catch (e: Throwable) {
            outputs.forEach { runCatching { Os.ftruncate(it.fileDescriptor, 0) } }
            if (e !is RemoteException) {
                val error = if (op.cancelled) XlsxFailure.cancelled("operation ${op.id} was cancelled") else e
                runCatching { callback.onError(op.id, Answers.failure(version, error)) }
            }
        } finally {
            outputs.forEach { runCatching { it.close() } }
            engine.ops.finish(op)
            runCatching { callback.asBinder().unlinkToDeath(this, 0) }
        }
    }

    /** Starts the task, finishing [op] when linking or submitting fails. zh-CN: 启动任务, 关联或提交失败时结束 [op]. */
    fun start(): Long {
        try {
            callback.asBinder().linkToDeath(this, 0)
            engine.pool.submit(this::run)
        } catch (e: Throwable) {
            engine.ops.finish(op)
            throw e
        }
        return op.id
    }

}

/**
 * Progress by rows for one operation, sent as `onProgress { percent, stage, current, total }` at most once per
 * `PROGRESS_THROTTLE_MS`; the percentage is -1 until the total is known. Counts that go back (a merge falling back to a
 * value copy, a save whose conversion already counted the rows) are not shown. With [finishes] the reports stop at 99 %
 * and [finish] sends the one report of 100 %, after the last step (an encryption, say) is done. A callback that cannot be
 * reached cancels the operation.
 * zh-CN: 一个操作的按行进度, 以 `onProgress { percent, stage, current, total }` 发出, 每 `PROGRESS_THROTTLE_MS` 至多一次; 总数未知时
 * 百分比为 -1. 回退的计数 (回落为按值复制的合并, 转换时已计过行的保存) 不显示. [finishes] 为 true 时报告止于 99 %, 由 [finish] 在
 * 最后一步 (例如加密) 完成后发出唯一一次 100 %. 回调不可达时取消操作.
 */
internal class ProgressReporter(
    private val engine: TallyEngine,
    private val op: Op,
    private val version: Int,
    private val callback: IXlsxProgressCallback,
    private val stage: String,
    private val finishes: Boolean = false,
    private val throttle: ProgressThrottle = ProgressThrottle(),
) : RowProgress {

    private var total = -1L

    private var shown = 0L

    private var complete = false

    override fun total(rows: Long) {
        total = rows
    }

    override fun rows(done: Long) {
        if (done < shown) return
        shown = done
        if (!throttle.ready()) return
        send(if (total > 0) (done * 100 / total).toInt().coerceIn(0, if (finishes) 99 else 100) else -1, done, total)
    }

    /** The report of 100 % before the operation completes. zh-CN: 操作完成前的 100 % 报告. */
    fun finish() {
        if (complete || !throttle.ready(final = true)) return
        complete = true
        val all = if (total > 0) maxOf(total, shown) else shown
        send(100, all, all)
    }

    private fun send(percent: Int, current: Long, of: Long) {
        val bundle = Answers.success(version).apply {
            putInt(XlsxContract.KEY_PERCENT, percent)
            putString(XlsxContract.KEY_STAGE, stage)
            putLong(XlsxContract.KEY_CURRENT, current)
            putLong(XlsxContract.KEY_TOTAL, of)
        }
        try {
            callback.onProgress(op.id, bundle)
        } catch (_: RemoteException) {
            engine.ops.cancel(op.id, op.token)
        }
    }

}

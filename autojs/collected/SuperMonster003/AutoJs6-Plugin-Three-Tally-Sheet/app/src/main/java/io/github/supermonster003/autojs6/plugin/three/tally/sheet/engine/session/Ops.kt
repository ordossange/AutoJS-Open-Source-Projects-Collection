package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong

/**
 * One asynchronous operation (`run`, `streamRows`, `split`, `save`, writer `close`). Loops call [checkCancelled] per
 * row or per block, so `cancel` stops them within one step (roadmap P2.1); [onCancel] hooks run once on cancellation
 * (for example to wake a stream waiting for acknowledgements).
 * zh-CN: 一个异步操作. 循环按行或按块调用 [checkCancelled], 因此 `cancel` 在一步之内生效 (路线图 P2.1); [onCancel] 钩子在取消时
 * 运行一次 (例如唤醒等待确认的流).
 */
class Op(val id: Long, val token: String, val owner: Any?) {

    @Volatile
    var cancelled = false
        private set

    private val hooks = ArrayList<() -> Unit>()

    fun checkCancelled() {
        if (cancelled) throw XlsxFailure(XlsxErrorCodes.CANCELLED, "operation $id was cancelled")
    }

    fun onCancel(hook: () -> Unit) {
        val runNow = synchronized(hooks) {
            if (!cancelled) hooks += hook
            cancelled
        }
        if (runNow) runCatching(hook)
    }

    internal fun cancel() {
        val pending = synchronized(hooks) {
            if (cancelled) return
            cancelled = true
            hooks.toList().also { hooks.clear() }
        }
        pending.forEach { runCatching(it) }
    }

}

/**
 * Operation ids unique in the plugin process (greater than 0) and the cancellation registry.
 * zh-CN: 插件进程内唯一的操作 id (大于 0) 与取消登记.
 */
class Ops {

    private val next = AtomicLong(1)

    private val running = ConcurrentHashMap<Long, Op>()

    fun start(token: String, owner: Any? = null): Op = Op(next.getAndIncrement(), token, owner).also { running[it.id] = it }

    fun finish(op: Op) {
        running.remove(op.id, op)
    }

    /** Cancels [id] when it belongs to [token]; stale ids are ignored. zh-CN: 取消属于 [token] 的 [id]; 过期 id 忽略. */
    fun cancel(id: Long, token: String) {
        running[id]?.takeIf { it.token == token }?.cancel()
    }

    fun cancelOwnedBy(owner: Any) {
        running.values.filter { it.owner === owner }.forEach { it.cancel() }
    }

    fun cancelToken(token: String) {
        running.values.filter { it.token == token }.forEach { it.cancel() }
    }

    fun cancelAll() {
        running.values.forEach { it.cancel() }
    }

    fun get(id: Long): Op? = running[id]

    fun isRunning(owner: Any): Boolean = running.values.any { it.owner === owner }

}

/**
 * At most one progress report per [intervalMs] (`PROGRESS_THROTTLE_MS`); the final 100 % always passes.
 * zh-CN: 每 [intervalMs] 最多一次进度报告 (`PROGRESS_THROTTLE_MS`); 最终的 100 % 总会通过.
 */
class ProgressThrottle(
    private val intervalMs: Long = XlsxContract.PROGRESS_THROTTLE_MS,
    private val clock: () -> Long = System::currentTimeMillis,
) {

    private var last = Long.MIN_VALUE

    fun ready(final: Boolean = false): Boolean {
        val now = clock()
        if (!final && last != Long.MIN_VALUE && now - last < intervalMs) return false
        last = now
        return true
    }

}

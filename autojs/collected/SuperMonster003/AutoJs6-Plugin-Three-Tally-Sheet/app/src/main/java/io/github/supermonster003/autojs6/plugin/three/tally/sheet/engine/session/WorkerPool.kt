package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session

import org.autojs.plugin.xlsx.api.XlsxContract
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.ThreadFactory
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

/**
 * The global pool of the long operations (roadmap D22): [threads] run at once (`MAX_CONCURRENT_OPERATIONS`), the rest
 * wait in submission order. Synchronous calls (`readRows`, `getCell`, `find`) stay on the Binder thread and take no
 * slot, so a script reading one workbook inside the stream of another never waits for the pool.
 * zh-CN: 长操作的全局工作池 (路线图 D22): 同时运行 [threads] 个 (`MAX_CONCURRENT_OPERATIONS`), 其余按提交顺序等待. 同步调用
 * (`readRows`, `getCell`, `find`) 留在 Binder 线程, 不占名额, 因此脚本在一个工作簿的流中读取另一个工作簿时不必等待工作池.
 */
class WorkerPool(threads: Int = XlsxContract.MAX_CONCURRENT_OPERATIONS) {

    private val counter = AtomicInteger()

    private val executor = ThreadPoolExecutor(
        threads, threads, 30, TimeUnit.SECONDS, LinkedBlockingQueue(),
        ThreadFactory { task -> Thread(task, "tally-worker-" + counter.incrementAndGet()).apply { isDaemon = true } },
    ).apply { allowCoreThreadTimeOut(true) }

    fun submit(task: () -> Unit) {
        executor.execute(task)
    }

    /** Operations waiting for a slot. zh-CN: 等待名额的操作数. */
    val queued: Int get() = executor.queue.size

    val active: Int get() = executor.activeCount

}

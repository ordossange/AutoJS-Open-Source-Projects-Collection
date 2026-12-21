package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.content.Context
import android.system.ErrnoException
import android.system.Os
import android.system.OsConstants
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.HandleRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.HostToken
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Ops
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.TempFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.WorkerPool
import java.io.File
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService
import java.util.concurrent.TimeUnit

/**
 * The engine state of the plugin process (roadmap P2.1, D71): one handle registry, one operation registry and one
 * worker pool shared by the signed and the packaged entry, so the ceilings and the two concurrent operations hold for
 * the process. Temporary files live in `cache/xlsx/<token>/`; the root is emptied when the process starts. A watchdog
 * runs every [WATCH_INTERVAL_MS]: it closes idle handles and treats a token whose process is gone (`kill(pid, 0)`
 * answering `ESRCH`) as dead, cancelling its operations and closing its handles.
 * zh-CN: 插件进程的引擎状态 (路线图 P2.1, D71): 签名入口与打包入口共用一个句柄登记, 一个操作登记与一个工作池, 因此上限与两个并发
 * 操作对整个进程成立. 临时文件放在 `cache/xlsx/<token>/`; 进程启动时清空根目录. 守护任务每 [WATCH_INTERVAL_MS] 运行一次: 关闭空闲
 * 句柄, 并把进程已不存在 (`kill(pid, 0)` 返回 `ESRCH`) 的令牌视为死亡, 取消其操作并关闭其句柄.
 */
internal class TallyEngine private constructor(val tempRoot: File) {

    val registry = HandleRegistry(tempRoot)

    val ops = Ops()

    val pool = WorkerPool()

    private val watchdog: ScheduledExecutorService = Executors.newSingleThreadScheduledExecutor { task ->
        Thread(task, "tally-watchdog").apply { isDaemon = true }
    }

    init {
        tempRoot.listFiles()?.forEach { TempFiles.deleteTree(it) }
        tempRoot.mkdirs()
        watchdog.scheduleWithFixedDelay({
            runCatching {
                registry.sweep()
                reapDeadTokens(::processAlive)
            }
        }, WATCH_INTERVAL_MS, WATCH_INTERVAL_MS, TimeUnit.MILLISECONDS)
    }

    /**
     * Closes every token whose host process [alive] denies; answers the closed tokens. Tests inject [alive].
     * zh-CN: 关闭 [alive] 判定宿主进程已不存在的令牌, 返回被关闭的令牌. 测试可注入 [alive].
     */
    fun reapDeadTokens(alive: (Int) -> Boolean): List<String> {
        val dead = registry.tokens().filter { token -> HostToken.pid(token)?.let { !alive(it) } ?: false }
        dead.forEach(::closeToken)
        return dead
    }

    /** Cancels the operations and closes the handles of [token]. zh-CN: 取消 [token] 的操作并关闭其句柄. */
    fun closeToken(token: String) {
        ops.cancelToken(token)
        registry.closeToken(token)
    }

    companion object {

        const val WATCH_INTERVAL_MS = 60_000L

        @Volatile
        private var instance: TallyEngine? = null

        fun get(context: Context): TallyEngine = instance ?: synchronized(this) {
            instance ?: TallyEngine(File(context.applicationContext.cacheDir, "xlsx")).also { instance = it }
        }

        /** `kill(pid, 0)`: only `ESRCH` means gone (`EPERM` means alive under another uid). zh-CN: 只有 `ESRCH` 表示进程已不存在. */
        fun processAlive(pid: Int): Boolean = try {
            Os.kill(pid, 0)
            true
        } catch (e: ErrnoException) {
            e.errno != OsConstants.ESRCH
        }

    }

}

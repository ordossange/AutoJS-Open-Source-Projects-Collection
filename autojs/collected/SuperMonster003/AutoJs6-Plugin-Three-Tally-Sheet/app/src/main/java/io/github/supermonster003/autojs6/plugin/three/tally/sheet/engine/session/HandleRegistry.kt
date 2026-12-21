package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.util.concurrent.ConcurrentHashMap

/**
 * Something the plugin holds open for a host: a workbook, a writer or a viewer session (roadmap P2.1, D22).
 * zh-CN: 插件为宿主保持打开的对象: 工作簿, 写入器或查看器会话 (路线图 P2.1, D22).
 */
interface Handle {

    /** Releases the resources; called once, by the registry or by the handle owner. zh-CN: 释放资源; 只调用一次. */
    fun closeHandle()

    /** True while an operation of the handle runs, so the idle sweep leaves it alone. zh-CN: 有操作运行时为 true, 空闲清理跳过. */
    val busy: Boolean get() = false

}

/**
 * The handles of every host, keyed by the host token (calling uid and pid, see [HostToken]).
 *
 * - Ceilings (appendix D Q10 (a)): at most [maxPerToken] handles per token and [maxTotal] in the process; beyond either
 *   `register` fails with `TOO_MANY_HANDLES`. The host enforces `MAX_OPEN_WORKBOOKS` per script itself.
 * - Idle timeout (appendix D Q11 (a)): a handle without a call for [idleTimeoutMs] that runs no operation is closed by
 *   [sweep]; a later call fails with `SESSION_CLOSED`.
 * - Token death: [closeToken] closes every handle of the token and deletes its temporary directory
 *   `cache/xlsx/<token>/` ([tempRoot]).
 *
 * zh-CN: 所有宿主的句柄, 按宿主令牌 (调用方 uid 与 pid, 见 [HostToken]) 分组.
 * - 上限 (附录 D Q10 (a)): 每个令牌最多 [maxPerToken] 个, 整个进程最多 [maxTotal] 个, 超出任一上限 `register` 报
 *   `TOO_MANY_HANDLES`. 每个脚本的 `MAX_OPEN_WORKBOOKS` 由宿主自行执行.
 * - 空闲超时 (附录 D Q11 (a)): [idleTimeoutMs] 内没有调用且没有运行中操作的句柄由 [sweep] 关闭; 之后的调用报 `SESSION_CLOSED`.
 * - 令牌死亡: [closeToken] 关闭该令牌的全部句柄并删除其临时目录 `cache/xlsx/<token>/` ([tempRoot]).
 */
class HandleRegistry(
    private val tempRoot: File,
    private val maxPerToken: Int = XlsxContract.MAX_PLUGIN_HANDLES,
    private val maxTotal: Int = XlsxContract.MAX_PLUGIN_HANDLES,
    private val idleTimeoutMs: Long = DEFAULT_IDLE_TIMEOUT_MS,
    private val clock: () -> Long = System::currentTimeMillis,
) {

    private class Entry(val token: String, val handle: Handle, @Volatile var lastUsed: Long)

    private val entries = LinkedHashMap<Handle, Entry>()

    /**
     * One lock per token directory: the binder death of a host and an explicit close may delete the same directory at
     * once (3-tally batch 4); [TempFiles.deleteTree] tolerates that too.
     * zh-CN: 每个令牌目录一把锁: 宿主 Binder 死亡与显式关闭可能同时删除同一目录 (3-tally 批次 4); [TempFiles.deleteTree] 本身也容忍这种情况.
     */
    private val directoryLocks = ConcurrentHashMap<String, Any>()

    fun register(token: String, handle: Handle) {
        synchronized(entries) {
            checkCapacityLocked(token)
            entries[handle] = Entry(token, handle, clock())
        }
    }

    /**
     * Fails with `TOO_MANY_HANDLES` when [token] could not register one more handle, so `open` refuses before copying
     * the file; [register] checks again.
     * zh-CN: [token] 无法再登记一个句柄时报 `TOO_MANY_HANDLES`, 使 `open` 在复制文件之前就拒绝; [register] 会再次检查.
     */
    fun checkCapacity(token: String) {
        synchronized(entries) { checkCapacityLocked(token) }
    }

    private fun checkCapacityLocked(token: String) {
        val ofToken = entries.values.count { it.token == token }
        if (ofToken >= maxPerToken) {
            throw XlsxFailure(XlsxErrorCodes.TOO_MANY_HANDLES, "the host already holds $ofToken open handles (ceiling $maxPerToken)")
        }
        if (entries.size >= maxTotal) {
            throw XlsxFailure(XlsxErrorCodes.TOO_MANY_HANDLES, "the plugin already holds ${entries.size} open handles (ceiling $maxTotal)")
        }
    }

    /** Marks a call; answers false when the handle is no longer registered. zh-CN: 记录一次调用; 句柄已不在登记中时返回 false. */
    fun touch(handle: Handle): Boolean {
        val entry = synchronized(entries) { entries[handle] } ?: return false
        entry.lastUsed = clock()
        return true
    }

    /** Forgets a handle its owner closed. zh-CN: 移除已由所有者关闭的句柄. */
    fun unregister(handle: Handle) {
        synchronized(entries) { entries.remove(handle) }
    }

    fun count(token: String? = null): Int = synchronized(entries) {
        if (token == null) entries.size else entries.values.count { it.token == token }
    }

    fun tokens(): Set<String> = synchronized(entries) { entries.values.mapTo(LinkedHashSet()) { it.token } }

    /** The temporary directory of [token], created on demand. zh-CN: [token] 的临时目录, 按需创建. */
    fun tempDirectory(token: String): File = File(tempRoot, token).apply { mkdirs() }

    /** Closes every handle of [token] and deletes its temporary directory. zh-CN: 关闭 [token] 的全部句柄并删除其临时目录. */
    fun closeToken(token: String) {
        val closing = synchronized(entries) {
            entries.values.filter { it.token == token }.onEach { entries.remove(it.handle) }
        }
        closeAll(closing)
        deleteDirectory(token)
    }

    /** Closes every handle of every token and empties [tempRoot]. zh-CN: 关闭所有令牌的全部句柄并清空 [tempRoot]. */
    fun closeEverything() {
        val closing = synchronized(entries) { entries.values.toList().also { entries.clear() } }
        closeAll(closing)
        tempRoot.listFiles()?.forEach { deleteDirectory(it.name) }
    }

    /** Closes the idle handles; answers how many. zh-CN: 关闭空闲句柄, 返回个数. */
    fun sweep(): Int {
        val now = clock()
        val closing = synchronized(entries) {
            entries.values.filter { !it.handle.busy && now - it.lastUsed >= idleTimeoutMs }.onEach { entries.remove(it.handle) }
        }
        closeAll(closing)
        return closing.size
    }

    private fun deleteDirectory(token: String) {
        val lock = directoryLocks.computeIfAbsent(token) { Any() }
        try {
            synchronized(lock) { TempFiles.deleteTree(File(tempRoot, token)) }
        } finally {
            directoryLocks.remove(token, lock)
        }
    }

    private fun closeAll(closing: List<Entry>) {
        // Newest first, like the host closes the handles of a script. zh-CN: 后开先关, 与宿主关闭脚本句柄的顺序一致.
        closing.asReversed().forEach { runCatching { it.handle.closeHandle() } }
    }

    companion object {

        /** Appendix D Q11 (a). zh-CN: 附录 D Q11 (a). */
        const val DEFAULT_IDLE_TIMEOUT_MS = 30 * 60 * 1000L

    }

}

/**
 * The identity of a host process: its uid and pid as Binder reports them. The pid is part of it, so a restarted host
 * gets a new token and the handles of the dead process can be told apart.
 * zh-CN: 宿主进程的身份: Binder 报告的 uid 与 pid. 包含 pid, 因此重启后的宿主得到新令牌, 死去进程的句柄可以区分开.
 */
object HostToken {

    /**
     * [packaged] callers get the prefix `k`, so the two entries never share a token, even for one uid (roadmap D71).
     * zh-CN: [packaged] 调用方带前缀 `k`, 因此两个入口永不共用令牌, 即使 uid 相同 (路线图 D71).
     */
    fun of(uid: Int, pid: Int, packaged: Boolean = false): String = (if (packaged) "k" else "") + "u${uid}p$pid"

    fun pid(token: String): Int? = token.substringAfter('p', "").toIntOrNull()

}

/**
 * Deleting temporary trees that another thread may be deleting at the same time. Kotlin's `File.deleteRecursively`
 * walks with `FileTreeWalk`, whose directory state asserts that the directory still exists; with assertions enabled a
 * concurrent delete then throws `AssertionError`, which escapes `runCatching`-free callers and ends the process.
 * zh-CN: 删除可能同时被另一线程删除的临时目录树. Kotlin 的 `File.deleteRecursively` 经 `FileTreeWalk` 遍历, 其目录状态断言目录仍然存在;
 * 启用断言时并发删除会抛出 `AssertionError`, 没有捕获的调用方会因此结束进程.
 */
object TempFiles {

    /**
     * Deletes [file] and everything below it, bottom up; never throws. Answers whether [file] is gone afterwards,
     * whoever deleted it.
     * zh-CN: 自底向上删除 [file] 及其下全部内容, 从不抛出异常. 返回之后 [file] 是否已不存在, 无论由谁删除.
     */
    fun deleteTree(file: File): Boolean {
        // On Windows (the JVM unit tests) an entry another thread is deleting or listing stays visible as "delete pending"
        // until its last handle closes, so the parent can briefly refuse removal; Linux unlinks at once. A few fresh passes
        // absorb that window. zh-CN: 在 Windows (JVM 单元测试) 上, 另一线程正在删除或列举的条目在最后一个句柄关闭前以 "删除挂起"
        // 状态仍可见, 父目录因此可能短暂拒绝删除; Linux 立即解除链接. 重新执行几轮即可越过这个窗口.
        repeat(DELETE_PASSES) {
            if (deletePass(file)) return true
            Thread.yield()
        }
        return false
    }

    private fun deletePass(file: File): Boolean {
        // listFiles answers null for a file, a missing directory and an unreadable one alike. zh-CN: 对文件, 不存在的目录与不可读的目录, listFiles 都返回 null.
        file.listFiles()?.forEach { deletePass(it) }
        return file.delete() || !file.exists()
    }

    private const val DELETE_PASSES = 8

}

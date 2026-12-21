package com.autotreajs.cxx.api

import android.os.Looper
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArraySet
import java.util.concurrent.atomic.AtomicLong

/**
 * TreaJsThreadsModule - 多线程/协程API
 * 对应AutoX的 threads 模块
 * 提供协程调度、线程池、锁、同步机制
 *
 * 兼容性: Android 7 (API 24) - Android 15
 */
class TreaJsThreadsModule {

    private val threadIdGen = AtomicLong(1)
    private val threads = ConcurrentHashMap<Long, ThreadInfo>()

    /** 所有被管理的协程 scope，用于整体回收 */
    private val managedScopes = CopyOnWriteArraySet<CoroutineScope>()

    /** 并发锁 - 替代 auto.waitFor() 的同步原语 */
    private val mutexes = ConcurrentHashMap<String, Any>()

    data class ThreadInfo(
        val id: Long,
        val scope: CoroutineScope,
        val job: Job,
        val name: String
    )

    // ---- 基础线程API ----

    /** 启动一个后台协程，返回 threadId */
    fun start(action: () -> Unit): Long {
        val id = threadIdGen.getAndIncrement()
        val name = "TreaJs-thread-$id"
        val scope = CoroutineScope(Dispatchers.Default + CoroutineName(name))
        managedScopes.add(scope)
        val job = scope.launch {
            try {
                action()
            } catch (e: Exception) {
                // 静默失败 - 脚本异常不崩溃
            }
        }
        threads[id] = ThreadInfo(id, scope, job, name)
        return id
    }

    /** 等待指定线程执行完毕 */
    fun join(threadId: Long) {
        val info = threads[threadId] ?: return
        runBlocking {
            runCatching { info.job.join() }
        }
    }

    /** 中断指定线程 */
    fun interrupt(threadId: Long) {
        val info = threads[threadId] ?: return
        runCatching { info.job.cancel() }
    }

    /** 在当前线程上休眠 */
    fun sleep(ms: Long) {
        if (ms <= 0) return
        try {
            Thread.sleep(ms)
        } catch (_: InterruptedException) {
            Thread.currentThread().interrupt()
        }
    }

    /** 返回当前线程 id (long) */
    fun currentThread(): Long {
        return Thread.currentThread().id
    }

    /** 当前是否在主线程 */
    fun isMainThread(): Boolean {
        return Looper.myLooper() == Looper.getMainLooper()
    }

    /** 在主线程执行 */
    fun runOnMainThread(action: () -> Unit) {
        if (isMainThread()) {
            action()
        } else {
            android.os.Handler(Looper.getMainLooper()).post(action)
        }
    }

    /** 关闭指定线程并清理 */
    fun stop(threadId: Long) {
        val info = threads.remove(threadId) ?: return
        managedScopes.remove(info.scope)
        runCatching {
            runBlocking {
                info.job.cancelAndJoin()
            }
        }
    }

    /** 关闭所有线程 */
    fun stopAll() {
        threads.keys.toList().forEach { stop(it) }
    }

    // ---- 同步原语 ----

    /** 获取一个命名锁对象 */
    fun lock(name: String): Any {
        return mutexes.getOrPut(name) { Any() }
    }

    /** 命名同步块 - 使用内置锁 */
    fun synchronized(name: String, block: () -> Unit) {
        kotlin.synchronized(lock(name)) { block() }
    }

    /** 移除命名锁 */
    fun unlock(name: String) {
        mutexes.remove(name)
    }

    // ---- 并发工具 ----

    /** 并行执行多个任务，全部完成后返回 */
    fun parallel(tasks: List<() -> Unit>) {
        val scope = CoroutineScope(Dispatchers.Default)
        runBlocking {
            tasks.map { action ->
                scope.launch {
                    runCatching { action() }
                }
            }.forEach { it.join() }
        }
    }

    /** 创建原子计数器 */
    fun atomicLong(initial: Long = 0): AtomicLong = AtomicLong(initial)

    // --- JS绑定用 ---

    fun createJsObject(): Any {
        val module = this
        return object {
            fun start(fn: () -> Unit) = module.start(fn)
            fun join(id: Long) = module.join(id)
            fun interrupt(id: Long) = module.interrupt(id)
            fun stop(id: Long) = module.stop(id)
            fun stopAll() = module.stopAll()
            fun sleep(ms: Long) = module.sleep(ms)
            fun currentThread() = module.currentThread()
            fun isMain() = module.isMainThread()
            fun runOnMain(fn: () -> Unit) = module.runOnMainThread(fn)
            fun atomic(initial: Long = 0) = module.atomicLong(initial)
            fun parallel(tasks: List<() -> Unit>) = module.parallel(tasks)
            fun lock(name: String) = module.lock(name)
            fun synchronized(name: String, fn: () -> Unit) = module.synchronized(name, fn)
        }
    }
}

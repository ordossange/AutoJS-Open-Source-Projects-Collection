package com.autotreajs.cxx.api

import android.os.Handler
import android.os.Looper
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong

/**
 * TreaJsTimersModule - 定时器API
 * 对应AutoX的 timers 和 loopers
 *
 * 设计: JS侧setTimeout/setInterval通过Node消息调用本模块，
 * 触发时本模块通过Node消息回调JS侧执行具体callback。
 *
 * 兼容性: Android 7 (API 24) - Android 15
 */
class TreaJsTimersModule(
    private val mainHandler: Handler = Handler(Looper.getMainLooper())
) {
    private val timerIdGen = AtomicLong(1)
    private val timers = ConcurrentHashMap<Long, TimerEntry>()

    /** 由TreaJsRuntime注入，定时器触发时回传消息 */
    var onTimerFired: ((timerId: Long, repeat: Boolean) -> Unit)? = null

    private class TimerEntry(
        val id: Long,
        var repeat: Boolean = false
    )

    /** 延迟执行一次，返回 timerId */
    fun setTimeout(delayMs: Long): Long {
        val id = timerIdGen.getAndIncrement()
        timers[id] = TimerEntry(id)
        mainHandler.postDelayed({
            timers.remove(id)
            onTimerFired?.invoke(id, false)
        }, delayMs.coerceAtLeast(0))
        return id
    }

    /** 每隔 intervalMs 重复执行，返回 timerId */
    fun setInterval(intervalMs: Long): Long {
        if (intervalMs <= 0) return setTimeout(0)
        val id = timerIdGen.getAndIncrement()
        timers[id] = TimerEntry(id, repeat = true)
        scheduleIntervalRun(id, intervalMs)
        return id
    }

    private fun scheduleIntervalRun(id: Long, intervalMs: Long) {
        if (!timers.containsKey(id)) return
        mainHandler.postDelayed({
            if (timers.containsKey(id)) {
                onTimerFired?.invoke(id, true)
                scheduleIntervalRun(id, intervalMs)
            }
        }, intervalMs)
    }

    fun clearTimeout(id: Long) {
        timers.remove(id)
    }

    fun clearInterval(id: Long) = clearTimeout(id)

    fun clearAll() {
        timers.keys.toList().forEach { timers.remove(it) }
    }

    fun activeCount(): Int = timers.size
}

package com.autotreajs.cxx.util

import java.text.SimpleDateFormat
import java.util.Collections
import java.util.Date
import java.util.Locale

/**
 * 统一的日志收集器 - 用于 UI 展示脚本运行日志
 *
 * 支持分级日志（log/warn/error/info/success），并保存有限条数的历史记录。
 * 线程安全，可在任何线程调用。
 */
object LogCollector {

    /**
     * 单条日志条目
     */
    data class LogEntry(
        val level: String,       // "log" | "warn" | "error" | "info" | "success"
        val message: String,
        val time: String = TIME_FORMAT.format(Date())
    ) {
        override fun toString(): String = "[$level] $time $message"
    }

    private val TIME_FORMAT = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())
    private const val MAX_LOGS = 500
    private val logs = Collections.synchronizedList(mutableListOf<LogEntry>())

    // ==================== 核心 API ====================

    fun add(entry: LogEntry) {
        synchronized(logs) {
            logs.add(entry)
            if (logs.size > MAX_LOGS) {
                logs.removeAt(0)
            }
        }
    }

    fun log(msg: String) = add(LogEntry("log", msg))
    fun info(msg: String) = add(LogEntry("info", msg))
    fun warn(msg: String) = add(LogEntry("warn", msg))
    fun error(msg: String) = add(LogEntry("error", msg))
    fun success(msg: String) = add(LogEntry("success", msg))

    /**
     * 返回当前日志的快照（拷贝，避免并发修改异常）
     */
    fun getLogs(): List<LogEntry> = synchronized(logs) { logs.toList() }

    fun clear() = synchronized(logs) { logs.clear() }

    fun size(): Int = synchronized(logs) { logs.size }

    /**
     * 以纯文本形式导出（用于写入文件或调试）
     */
    fun dump(): String = synchronized(logs) {
        logs.joinToString("\n") { it.toString() }
    }
}

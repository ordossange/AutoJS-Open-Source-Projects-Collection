package com.autotreajs.cxx.api

import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import com.autotreajs.cxx.floaty.ConsoleFloatyWindow
import java.io.OutputStreamWriter
import java.nio.charset.StandardCharsets
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * TreaJsConsoleModule - 控制台API
 * 对应AutoX的 console 对象
 */
class TreaJsConsoleModule(private val context: Context) {
    private val mainHandler = Handler(Looper.getMainLooper())
    private val logs = mutableListOf<LogEntry>()
    private val logListeners = mutableListOf<(LogEntry) -> Unit>()
    private val listenersLock = Any()
    private var logFile: OutputStreamWriter? = null
    private val logFileLock = Any()

    // 控制台标题设置（供LogViewerActivity读取）
    @Volatile
    var currentTitle: String = "控制台日志"
        private set

    data class LogEntry(
        val level: String,
        val message: String,
        val timestamp: Long = System.currentTimeMillis()
    )

    fun log(message: String) {
        addLog("LOG", message)
    }

    fun info(message: String) {
        addLog("INFO", message)
    }

    fun warn(message: String) {
        addLog("WARN", message)
    }

    fun error(message: String) {
        addLog("ERROR", message)
    }

    fun debug(message: String) {
        addLog("DEBUG", message)
    }

    fun verbose(message: String) {
        addLog("VERBOSE", message)
    }

    private fun addLog(level: String, message: String) {
        val entry = LogEntry(level, message)
        synchronized(logs) {
            logs.add(entry)
            if (logs.size > 1000) {
                logs.removeAt(0)
            }
        }
        notifyListeners(entry)
        writeToFile(entry)
    }

    private fun notifyListeners(entry: LogEntry) {
        val listeners = synchronized(listenersLock) {
            logListeners.toList()
        }
        for (listener in listeners) {
            try { listener(entry) } catch (_: Exception) {}
        }
    }

    private fun writeToFile(entry: LogEntry) {
        synchronized(logFileLock) {
            // 写前重试一次 - 单次失败不切文件，避免日志被分片
            if (!writeEntryToOpenFile(entry)) {
                try { logFile?.close() } catch (_: Exception) {}
                logFile = null
                if (!openLogFile()) return@synchronized
                if (!writeEntryToOpenFile(entry)) {
                    // 仍然失败：关闭文件句柄，放弃本条写入
                    try { logFile?.close() } catch (_: Exception) {}
                    logFile = null
                }
            }
        }
    }

    private fun openLogFile(): Boolean {
        return try {
            val dir = java.io.File(context.getExternalFilesDir(null), "logs")
            if (!dir.exists() && !dir.mkdirs()) return false
            val logFileName = "treajs_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())}.log"
            val fos = java.io.FileOutputStream(java.io.File(dir, logFileName), true)
            logFile = OutputStreamWriter(fos, StandardCharsets.UTF_8)
            true
        } catch (_: Exception) {
            logFile = null
            false
        }
    }

    private fun writeEntryToOpenFile(entry: LogEntry): Boolean {
        val writer = logFile ?: return false
        return try {
            writer.write("[${entry.level}] ${entry.message}\n")
            writer.flush()
            true
        } catch (_: Exception) {
            false
        }
    }

    fun show() {
        // 跳转到日志界面
        val intent = android.content.Intent(
            context,
            com.autotreajs.cxx.ui.LogViewerActivity::class.java
        ).apply {
            addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }

    fun hide() {
        // 发送广播通知LogViewerActivity关闭
        try {
            val intent = Intent("com.autotreajs.cxx.CLOSE_LOG_VIEWER")
            context.sendBroadcast(intent)
        } catch (e: Exception) {
            // 如果没有LogViewerActivity在运行，忽略
        }
    }

    fun rawInput(): String {
        return synchronized(logs) {
            logs.joinToString("\n") { "[${it.level}] ${it.message}" }
        }
    }

    fun clear() {
        synchronized(logs) {
            logs.clear()
        }
    }

    fun setTitle(title: String) {
        currentTitle = title
        mainHandler.post { ConsoleFloatyWindow.instance?.setCustomTitle(title) }
        // 保持广播通知LogViewerActivity
        try {
            val intent = Intent("com.autotreajs.cxx.UPDATE_LOG_TITLE").apply {
                putExtra("title", title)
            }
            context.sendBroadcast(intent)
        } catch (e: Exception) { /* 忽略 */ }
    }

    // 控制台浮窗尺寸/位置状态
    private var consoleWidth: Int = 320
    private var consoleHeight: Int = 200
    private var consoleX: Int = 80
    private var consoleY: Int = -1  // -1 表示未设置

    fun setSize(width: Int, height: Int) {
        consoleWidth = if (width > 0) width else consoleWidth
        consoleHeight = if (height > 0) height else consoleHeight
        mainHandler.post { ConsoleFloatyWindow.instance?.resize(consoleWidth, consoleHeight) }
    }

    fun setPosition(x: Int, y: Int) {
        consoleX = x
        consoleY = y
        mainHandler.post { ConsoleFloatyWindow.instance?.updatePosition(consoleX, consoleY) }
    }

    fun getSize(): Map<String, Int> {
        return mapOf("width" to consoleWidth, "height" to consoleHeight)
    }

    fun getPosition(): Map<String, Int> {
        return mapOf("x" to consoleX, "y" to consoleY)
    }

    fun getLogs(): List<LogEntry> = synchronized(logs) {
        logs.toList()
    }

    fun addLogListener(listener: (LogEntry) -> Unit) {
        synchronized(listenersLock) {
            logListeners.add(listener)
        }
    }

    fun removeLogListener(listener: (LogEntry) -> Unit) {
        synchronized(listenersLock) {
            logListeners.remove(listener)
        }
    }

    /**
     * 原子地注册监听器并返回当前已有日志。
     * 用于解决 UI 启动时 “先 getLogs 后 addLogListener” 之间的窗口期丢日志问题：
     * 在该方法内将“读 logs 列表快照 + 注册 listener”放在同一把锁内完成。
     */
    fun registerListenerAndSnapshot(listener: (LogEntry) -> Unit): List<LogEntry> {
        synchronized(logs) {
            synchronized(listenersLock) {
                logListeners.add(listener)
                return logs.toList()
            }
        }
    }

    fun destroy() {
        synchronized(logFileLock) {
            try { logFile?.close() } catch (_: Exception) {}
            logFile = null
        }
        synchronized(listenersLock) {
            logListeners.clear()
        }
    }

    // --- JS绑定用 ---

    fun createJsObject(engine: com.autotreajs.cxx.core.TreaJsScriptEngine): Any {
        return object {
            fun log(msg: String) = this@TreaJsConsoleModule.log(msg)
            fun info(msg: String) = this@TreaJsConsoleModule.info(msg)
            fun warn(msg: String) = this@TreaJsConsoleModule.warn(msg)
            fun error(msg: String) = this@TreaJsConsoleModule.error(msg)
            fun assert(test: Boolean, msg: String) {
                if (!test) this@TreaJsConsoleModule.error(msg)
            }
            fun clear() = this@TreaJsConsoleModule.clear()
            fun show() = this@TreaJsConsoleModule.show()
            fun hide() = this@TreaJsConsoleModule.hide()
            fun print(msg: String) = this@TreaJsConsoleModule.log(msg)
            fun rawInput(): String = this@TreaJsConsoleModule.rawInput()
        }
    }
}

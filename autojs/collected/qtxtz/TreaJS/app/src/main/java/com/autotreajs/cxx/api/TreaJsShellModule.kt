package com.autotreajs.cxx.api

import java.io.BufferedReader
import java.io.BufferedWriter
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.nio.charset.StandardCharsets
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ExecutorService
import java.util.concurrent.atomic.AtomicLong

/**
 * TreaJsShellModule - Shell命令执行API
 * 对应AutoX的 shell() 和 ScriptShell
 * 支持一次性命令执行和持久Shell会话
 *
 * 兼容性: Android 7 (API 24) - Android 15
 */
class TreaJsShellModule(
    private val executor: ExecutorService
) {
    data class ShellResult(
        val code: Int = -1,
        val output: String = "",
        val error: String = ""
    ) {
        val isSuccess: Boolean get() = code == 0
    }

    /** 超时时间（秒）- 防止命令长时间阻塞 */
    private val commandTimeoutSec = 30L

    /** 危险命令关键词 */  
    private val dangerousPatterns = listOf(
        Regex("rm\\s+-rf\\s+/"),           // rm -rf /
        Regex("dd\\s+if=.*of=/dev/"),      // dd 写入设备
        Regex("mkfs\\.\\w+"),              // 格式化文件系统
        Regex(">\\s*/dev/"),               // 写入设备文件
        Regex("reboot"),                   // 重启/关机
        Regex("shutdown"),
        Regex("halt"),
    )

    fun exec(command: String, withRoot: Boolean = false): ShellResult {
        return try {
            // 安全检查：拒绝危险命令
            for (pattern in dangerousPatterns) {
                if (pattern.containsMatchIn(command)) {
                    return ShellResult(-1, "", "Blocked dangerous command: $command")
                }
            }
            val cmd = if (withRoot) arrayOf("su", "-c", command) else arrayOf("sh", "-c", command)
            val process = Runtime.getRuntime().exec(cmd)
            
            // 先读取流再 waitFor，防止 stdout/stderr 缓冲区满导致死锁
            val output = BufferedReader(InputStreamReader(process.inputStream, StandardCharsets.UTF_8)).readText()
            val error = BufferedReader(InputStreamReader(process.errorStream, StandardCharsets.UTF_8)).readText()
            
            // 超时保护
            val completed = process.waitFor(commandTimeoutSec, java.util.concurrent.TimeUnit.SECONDS)
            if (!completed) {
                process.destroyForcibly()
                return ShellResult(-1, output.trim(), "Command timed out after ${commandTimeoutSec}s")
            }
            
            val exitCode = process.exitValue()
            process.destroy()
            ShellResult(exitCode, output.trim(), error.trim())
        } catch (e: Exception) {
            ShellResult(-1, "", e.message ?: "Unknown error")
        }
    }

    fun isRootAvailable(): Boolean {
        return try {
            val process = Runtime.getRuntime().exec(arrayOf("su", "-c", "id"))
            val exitCode = process.waitFor()
            process.destroy()
            exitCode == 0
        } catch (e: Exception) {
            false
        }
    }

    fun execAsync(command: String, withRoot: Boolean = false, callback: (ShellResult) -> Unit) {
        executor.execute {
            val result = exec(command, withRoot)
            callback(result)
        }
    }

    /**
     * 对 shell 参数进行转义，防止命令注入
     * 将单引号替换为 '\''（结束引号 + 转义引号 + 重新开始引号）
     */
    private fun shellEscape(arg: String): String {
        return "'${arg.replace("'", "'\\''")}'"
    }

    fun inputText(text: String) {
        exec("input text ${shellEscape(text)}")
    }

    fun inputKeyEvent(keyCode: Int) {
        exec("input keyevent $keyCode")
    }

    fun inputTap(x: Int, y: Int) {
        exec("input tap $x $y")
    }

    fun inputSwipe(x1: Int, y1: Int, x2: Int, y2: Int, duration: Int = 300) {
        exec("input swipe $x1 $y1 $x2 $y2 $duration")
    }

    fun screencap(path: String): Boolean {
        val result = exec("screencap -p ${shellEscape(path)}")
        return result.isSuccess
    }

    fun screencap(): ShellResult = exec("screencap -p")

    fun amStart(packageName: String, activity: String? = null): Boolean {
        val cmd = if (activity != null) {
            "am start -n ${shellEscape(packageName)}/${shellEscape(activity)}"
        } else {
            "am start ${shellEscape(packageName)}"
        }
        return exec(cmd).isSuccess
    }

    fun amForceStop(packageName: String): Boolean {
        return exec("am force-stop ${shellEscape(packageName)}").isSuccess
    }

    fun pmInstall(apkPath: String): Boolean {
        return exec("pm install -r ${shellEscape(apkPath)}").isSuccess
    }

    fun pmUninstall(packageName: String): Boolean {
        return exec("pm uninstall ${shellEscape(packageName)}").isSuccess
    }

    fun pmListPackages(): List<String> {
        val result = exec("pm list packages")
        return result.output.lines()
            .filter { it.startsWith("package:") }
            .map { it.removePrefix("package:").trim() }
    }

    fun settingsPut(table: String, key: String, value: String): Boolean {
        return exec("settings put ${shellEscape(table)} ${shellEscape(key)} ${shellEscape(value)}").isSuccess
    }

    fun settingsGet(table: String, key: String): String {
        return exec("settings get ${shellEscape(table)} ${shellEscape(key)}").output.trim()
    }

    fun dumpsys(service: String): String {
        return exec("dumpsys ${shellEscape(service)}").output
    }

    // ---- 持久Shell会话 ----

    private val sessionIdGen = AtomicLong(1)
    private val sessions = ConcurrentHashMap<Long, ShellSession>()

    /**
     * 持久Shell会话 - 可复用进程，多次exec
     * 兼容性: API 24+ Runtime.exec 稳定可用
     */
    class ShellSession internal constructor(
        private val process: Process,
        private val writer: BufferedWriter,
        private val reader: BufferedReader,
        private val errorReader: BufferedReader
    ) {
        @Volatile
        private var alive = true

        /** 发送命令并等待输出 */
        @Synchronized
        fun exec(command: String): ShellResult {
            if (!alive) return ShellResult(-1, "", "Session closed")
            return try {
                writer.write(command)
                writer.newLine()
                writer.flush()

                // 发送 exit 标记行以识别命令结束
                val marker = "__SHELL_EXIT_MARKER_${System.nanoTime()}__"
                writer.write("echo $marker")
                writer.newLine()
                writer.flush()

                val sb = StringBuilder()
                val errSb = StringBuilder()

                // 读取输出直到标记出现
                var line: String?
                var markerFound = false
                // 超时读取: 最多30秒
                val deadline = System.currentTimeMillis() + 30_000
                while (System.currentTimeMillis() < deadline) {
                    line = reader.readLine()
                    if (line == null) break
                    if (line == marker) { markerFound = true; break }
                    sb.appendLine(line)
                }

                // 非阻塞读取 stderr
                while (errorReader.ready()) {
                    line = errorReader.readLine()
                    if (line != null) errSb.appendLine(line)
                }

                ShellResult(
                    code = if (markerFound) 0 else -1,
                    output = sb.toString().trimEnd(),
                    error = errSb.toString().trimEnd()
                )
            } catch (e: Exception) {
                alive = false
                ShellResult(-1, "", e.message ?: "Session error")
            }
        }

        fun isAlive(): Boolean = alive && process.isAlive

        fun close() {
            if (!alive) return
            alive = false
            runCatching { writer.write("exit"); writer.newLine(); writer.flush() }
            runCatching { writer.close() }
            runCatching { reader.close() }
            runCatching { errorReader.close() }
            runCatching { process.destroy() }
        }
    }

    companion object {
        fun createSession(root: Boolean = false): ShellSession? {
            return try {
                val shell = if (root) "su" else "sh"
                val process = ProcessBuilder(shell)
                    .redirectErrorStream(false)
                    .start()

                ShellSession(
                    process = process,
                    writer = BufferedWriter(OutputStreamWriter(process.outputStream, StandardCharsets.UTF_8)),
                    reader = BufferedReader(InputStreamReader(process.inputStream, StandardCharsets.UTF_8)),
                    errorReader = BufferedReader(InputStreamReader(process.errorStream, StandardCharsets.UTF_8))
                )
            } catch (e: Exception) {
                null
            }
        }
    }

    /** 创建持久Shell会话，返回sessionId */
    fun createShell(root: Boolean = false): Long {
        val session = createSession(root) ?: return -1
        val id = sessionIdGen.getAndIncrement()
        sessions[id] = session
        return id
    }

    /** 在持久会话中执行命令 */
    fun execInSession(sessionId: Long, command: String): ShellResult {
        val session = sessions[sessionId] ?: return ShellResult(-1, "", "Session not found: $sessionId")
        return session.exec(command)
    }

    /** 关闭并回收持久会话 */
    fun closeSession(sessionId: Long) {
        sessions.remove(sessionId)?.close()
    }

    /** 检查会话是否存活 */
    fun isSessionAlive(sessionId: Long): Boolean {
        return sessions[sessionId]?.isAlive() == true
    }

    /** 回收所有会话 */
    fun recycleAllSessions() {
        sessions.values.toList().forEach { it.close() }
        sessions.clear()
    }

    // --- JS绑定用 ---

    fun createJsObject(engine: com.autotreajs.cxx.core.TreaJsScriptEngine): Any {
        val module = this
        return object {
            operator fun invoke(cmd: String): Any {
                val result = module.exec(cmd)
                return if (result.isSuccess) result.output else result.error
            }

            fun exec(cmd: String) = module.exec(cmd)
            fun root(cmd: String) = module.exec(cmd, withRoot = true)
            fun isRoot() = module.isRootAvailable()
            fun input(cmd: String) = module.exec("input $cmd")
            fun tap(x: Int, y: Int) = module.inputTap(x, y)
            fun swipe(x1: Int, y1: Int, x2: Int, y2: Int, dur: Int = 300) =
                module.inputSwipe(x1, y1, x2, y2, dur)
            fun text(text: String) = module.inputText(text)
            fun keyEvent(code: Int) = module.inputKeyEvent(code)
            fun screencap(path: String) = module.screencap(path)

            // 持久会话
            fun createShell(root: Boolean = false) = module.createShell(root)
            fun execSession(id: Long, cmd: String) = module.execInSession(id, cmd)
            fun closeSession(id: Long) = module.closeSession(id)
        }
    }
}

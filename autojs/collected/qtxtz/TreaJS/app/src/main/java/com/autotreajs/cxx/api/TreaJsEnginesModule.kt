package com.autotreajs.cxx.api

import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong

/**
 * TreaJsEnginesModule - 脚本引擎管理API
 * 对应AutoX的 engines 模块 - 从JS脚本中动态启动/停止另一个脚本
 *
 * 架构: 所有脚本统一通过现有 Node.js 引擎执行，不引入额外引擎。
 * executeAction 由 TreaJsRuntime 注入，运行时调用 executeScript/stopScript。
 *
 * 兼容性: Android 7 (API 24) - Android 15
 */
class TreaJsEnginesModule {
    private val engineIdGen = AtomicLong(1)
    private val runningEngines = ConcurrentHashMap<Long, SubScriptInfo>()

    /** 由 TreaJsRuntime 注入 */
    var executeAction: ((action: String, scriptId: String, code: String?) -> Unit)? = null

    data class SubScriptInfo(
        val id: Long,
        val name: String,
        val source: String,
        val startTime: Long = System.currentTimeMillis()
    ) {
        val elapsedMs: Long get() = System.currentTimeMillis() - startTime
    }

    /** 执行一段JS代码 (通过 Node.js 引擎) */
    fun execScript(name: String, code: String): Long {
        val id = engineIdGen.getAndIncrement()
        runningEngines[id] = SubScriptInfo(id, name, code)
        executeAction?.invoke("execute", name, code)
        return id
    }

    /** 执行JS文件 */
    fun execScriptFile(path: String): Long {
        return try {
            val file = java.io.File(path)
            if (!file.exists() || !file.isFile) return -1
            val code = file.readText(charset("UTF-8"))
            execScript(file.name, code)
        } catch (_: Exception) {
            -1
        }
    }

    /** 停止指定子脚本 */
    fun stop(engineId: Long) {
        val info = runningEngines.remove(engineId) ?: return
        executeAction?.invoke("stop", info.name, null)
    }

    /** 停止所有子脚本 */
    fun stopAll() {
        runningEngines.values.toList().forEach { executeAction?.invoke("stop", it.name, null) }
        runningEngines.clear()
    }

    /** 脚本完成时由 Runtime 回调清理 */
    fun onScriptCompleted(scriptId: Long) {
        runningEngines.remove(scriptId)
    }

    /** 获取正在运行的子脚本列表 */
    fun all(): List<Map<String, Any>> {
        return runningEngines.values.map {
            mapOf(
                "id" to it.id,
                "name" to it.name,
                "source" to it.source,
                "startTime" to it.startTime,
                "elapsed" to it.elapsedMs
            )
        }
    }

    fun count(): Int = runningEngines.size

    fun destroy() { stopAll() }
}

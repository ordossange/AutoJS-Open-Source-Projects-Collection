package com.autotreajs.cxx.core

import android.content.Context
import com.autotreajs.cxx.service.TreaJsAccessibilityService
import org.json.JSONObject

/**
 * TreaJsScriptEngine - JS 脚本引擎封装
 * 仅作为向 [TreaJsNodeEngine] 派发执行任务的薄壳，不再有"伪解析"回退路径。
 */
class TreaJsScriptEngine(private val scriptId: String = "") {

    /**
     * 发送一段脚本到 Node.js 引擎执行。
     * 引擎未就绪时直接返回失败，不再伪造回退执行（避免污染 runningScripts 状态）。
     */
    fun evaluate(script: String): Pair<Boolean, String> {
        if (!TreaJsNodeEngine.isNodeRunning()) {
            return false to "Node.js engine not running"
        }
        if (script.isBlank()) {
            return false to "Empty script"
        }

        val effectiveId = scriptId.ifEmpty { "eval_${System.currentTimeMillis()}" }
        val payload = JSONObject().apply {
            put("action", "execute")
            put("data", JSONObject().apply {
                put("scriptId", effectiveId)
                put("code", script)
            })
        }.toString()

        return try {
            TreaJsNodeEngine.sendToNode(payload)
            true to "OK"
        } catch (e: Exception) {
            false to "Send failed: ${e.message}"
        }
    }

    fun close() {
        // 引擎无独立资源，保留方法签名兼容旧调用
    }
}

/**
 * TreaJsJQuery - 控件查找/操作的轻量包装。
 * 节点查找会返回 [android.view.accessibility.AccessibilityNodeInfo]，
 * 调用方在使用完毕后需调用 [releaseNode] 释放，避免悬空引用 / 内存泄漏。
 */
class TreaJsJQuery(
    @Suppress("unused") private val engine: TreaJsScriptEngine,
    @Suppress("unused") private val ctx: Context
) {
    private var cachedNode: android.view.accessibility.AccessibilityNodeInfo? = null

    fun click(text: String): Boolean {
        val svc = TreaJsAccessibilityService.getInstance() ?: return false
        return try {
            svc.findAndClick(text)
        } finally {
            releaseNode()
        }
    }

    /**
     * 按文本查找节点。返回的节点生命周期归调用方所有，
     * 调用方在不再使用时必须调用 [releaseNode] 或 [AccessibilityNodeInfo.recycle]。
     */
    fun find(text: String): android.view.accessibility.AccessibilityNodeInfo? {
        val svc = TreaJsAccessibilityService.getInstance() ?: return null
        releaseNode()
        cachedNode = svc.findNode(text)
        return cachedNode
    }

    fun sleep(ms: Long) {
        if (ms <= 0) return
        try {
            Thread.sleep(ms)
        } catch (_: InterruptedException) {
            Thread.currentThread().interrupt()
        }
    }

    fun releaseNode() {
        try {
            cachedNode?.recycle()
        } catch (_: Exception) {
        } finally {
            cachedNode = null
        }
    }
}

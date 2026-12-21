package com.autotreajs.cxx.api

import android.os.Handler
import java.util.concurrent.ConcurrentHashMap

/**
 * TreaJsEventsModule - 事件系统API
 * 对应AutoX的 events 对象 - 支持广播/按键监听/通知监听等
 */
class TreaJsEventsModule(
    private val handler: Handler
) {
    private val listeners = ConcurrentHashMap<String, MutableList<(Any?) -> Unit>>()

    fun on(event: String, callback: (Any?) -> Unit) {
        listeners.getOrPut(event) { mutableListOf() }.add(callback)
    }

    fun once(event: String, callback: (Any?) -> Unit) {
        // 显式创建一个 callback 引用，保证 removeSelf 时回调引用的就是它本身
        var selfRef: ((Any?) -> Unit)? = null
        val wrapper: (Any?) -> Unit = { data ->
            try { callback(data) } finally {
                // 只触发一次：触发后立即移除自身
                selfRef?.let { listeners[event]?.remove(it) }
            }
        }
        selfRef = wrapper
        listeners.getOrPut(event) { mutableListOf() }.add(wrapper)
    }

    fun off(event: String, callback: (Any?) -> Unit) {
        listeners[event]?.remove(callback)
    }

    fun emit(event: String, data: Any? = null) {
        // 先复制再触发，避免在回调中修改列表造成 ConcurrentModificationException
        val toFire = listeners[event]?.toList() ?: return
        handler.post {
            toFire.forEach { it(data) }
        }
    }

    fun removeAllListeners(event: String? = null) {
        if (event != null) {
            listeners.remove(event)
        } else {
            listeners.clear()
        }
    }

    fun hasListener(event: String): Boolean {
        return listeners[event]?.isNotEmpty() == true
    }

    fun listenerCount(event: String): Int {
        return listeners[event]?.size ?: 0
    }

    // --- 按键事件 ---

    fun onKeyDown(keyName: String, callback: () -> Unit) {
        on("key_down_$keyName") { callback() }
    }

    fun onKeyUp(keyName: String, callback: () -> Unit) {
        on("key_up_$keyName") { callback() }
    }

    // --- 通知事件 ---

    fun onNotification(callback: (Map<String, String>) -> Unit) {
        on("notification") { data ->
            (data as? Map<*, *>)?.let {
                val map = mutableMapOf<String, String>()
                it.forEach { (k, v) -> map[k.toString()] = v.toString() }
                callback(map)
            }
        }
    }

    // --- 吐司事件 ---

    fun onToast(callback: (String) -> Unit) {
        on("toast") { data ->
            (data as? String)?.let { callback(it) }
        }
    }

    // --- JS绑定用 ---

    fun createJsObject(engine: com.autotreajs.cxx.core.TreaJsScriptEngine): Any {
        return object {
            fun on(event: String, callback: (Any?) -> Unit) = this@TreaJsEventsModule.on(event, callback)
            fun once(event: String, callback: (Any?) -> Unit) = this@TreaJsEventsModule.once(event, callback)
            fun off(event: String, callback: (Any?) -> Unit) = this@TreaJsEventsModule.off(event, callback)
            fun emit(event: String, data: Any?) = this@TreaJsEventsModule.emit(event, data)
        }
    }
}

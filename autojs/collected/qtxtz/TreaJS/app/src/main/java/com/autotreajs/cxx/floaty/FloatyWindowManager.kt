package com.autotreajs.cxx.floaty

/**
 * FloatyWindowManager - 悬浮窗管理器
 * 管理所有悬浮窗实例，提供注册 / 注销 / 批量关闭能力
 */
object FloatyWindowManager {

    private val lock = Any()
    private val windows = mutableListOf<FloatyWindow>()

    fun registerWindow(window: FloatyWindow) {
        synchronized(lock) {
            windows.add(window)
        }
    }

    fun unregisterWindow(window: FloatyWindow) {
        synchronized(lock) {
            windows.remove(window)
        }
    }

    fun closeAll() {
        synchronized(lock) {
            windows.toList().forEach { it.hide() }
            windows.clear()
        }
    }
}

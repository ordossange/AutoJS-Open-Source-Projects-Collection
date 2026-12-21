package com.autotreajs.cxx.core

import android.content.Context

/**
 * TreaJsRuntime 的全局单例持有者
 *
 * TreaJsRuntime 是实例类，需要在应用启动时（如 MainActivity.onCreate）初始化一次。
 * 之后 UI 层通过此对象访问共享实例，避免每次都新建 Runtime 实例。
 */
object TreaJsRuntimeHolder {

    @Volatile
    private var instance: TreaJsRuntime? = null

    /**
     * 初始化全局 Runtime 实例（幂等，多次调用安全）。
     *
     * 优先复用 [com.autotreajs.cxx.core.TreaJsApp] 已初始化的全局 runtime，
     * 这样 UI 层、悬浮球、广播接收器、TreaJsApp 自己都指向同一个实例，
     * 避免"点击运行按钮/悬浮球但脚本实际未执行"的隐患。
     */
    @Suppress("DEPRECATION")
    fun init(context: Context): TreaJsRuntime {
        // 1. 优先取 TreaJsApp 的全局 runtime（Application 生命周期内的真实实例）
        val app = context.applicationContext as? com.autotreajs.cxx.core.TreaJsApp
        if (app != null) {
            try {
                val appRuntime = app.runtime
                // 确保 TreaJsApp 的 runtime 至少完成了轻型初始化
                if (!appRuntime.isLightReady) {
                    appRuntime.initializeLight()
                }
                // 若 TreaJsApp 的重型初始化（Node 引擎）尚未完成，则立刻补一次
                //（initializeNode 内部有 isRunning 判重，多线程重复调用安全）
                if (!TreaJsNodeEngine.isNodeRunning()) {
                    appRuntime.initializeNode()
                }
                instance = appRuntime
                return appRuntime
            } catch (_: Exception) {}
        }

        // 2. fallback：在 TreaJsApp 不可用的环境下自建（例如单元测试）
        val current = instance
        if (current != null) return current
        return synchronized(this) {
            val existing = instance
            if (existing != null) existing
            else {
                val created = TreaJsRuntime(context.applicationContext)
                created.initialize()
                instance = created
                created
            }
        }
    }

    /**
     * 获取当前 Runtime 实例（可能为 null，需要确保 init 已调用）
     */
    fun get(): TreaJsRuntime? = instance

    /**
     * 确保已初始化后再执行脚本。若尚未初始化则先在当前 context 上初始化。
     */
    fun ensureAndExecute(context: Context, code: String, path: String = "untitled.js"): TreaJsRuntime {
        val runtime = init(context)
        runtime.executeScript(path, code)
        return runtime
    }

    /**
     * 销毁 Runtime（一般在应用退出时调用）
     */
    fun destroy() {
        instance?.destroy()
        instance = null
    }
}

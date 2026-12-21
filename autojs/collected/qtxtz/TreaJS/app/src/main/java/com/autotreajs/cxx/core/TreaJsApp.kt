package com.autotreajs.cxx.core

import android.app.Application
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import com.autotreajs.cxx.service.TreaJsFloatyService
import com.autotreajs.cxx.ui.MainActivity
import com.autotreajs.cxx.util.PrefUtils

class TreaJsApp : Application() {

    companion object {
        @Volatile
        private var instance: TreaJsApp? = null
        private val initLock = Any()
        private val destroyLock = Any()
        @Volatile private var destroyed = false

        @JvmStatic
        fun getInstance(): TreaJsApp = instance
            ?: throw IllegalStateException("TreaJsApp not initialized")

        /**
         * 线程安全 + 可重入的初始化入口。
         * - 多线程并发调用时只有第一个会真正执行初始化
         * - 已被销毁后再次调用会重建实例状态
         */
        @JvmStatic
        fun initInstance(app: Application) {
            if (instance === app && !destroyed) return
            synchronized(initLock) {
                if (destroyed) {
                    // 已被销毁过的 Application 不再接收
                    return
                }
                if (instance == null) {
                    instance = app as? TreaJsApp ?: return
                }
                if (instance === app) {
                    if (!instance!!::runtime.isInitialized) {
                        instance!!.initializeApp()
                    }
                }
            }
        }

        // Actions
        const val ACTION_EXECUTE_SCRIPT = "com.autotreajs.cxx.EXECUTE_SCRIPT"
        const val ACTION_STOP_SCRIPT = "com.autotreajs.cxx.STOP_SCRIPT"
        const val ACTION_SHOW_FLOATY = "com.autotreajs.cxx.SHOW_FLOATY"
        const val ACTION_HIDE_FLOATY = "com.autotreajs.cxx.HIDE_FLOATY"
        const val EXTRA_SCRIPT_PATH = "script_path"
        const val EXTRA_SCRIPT_CONTENT = "script_content"
    }

    lateinit var runtime: TreaJsRuntime
        private set

    override fun onCreate() {
        super.onCreate()
        initInstance(this)
    }

    /**
     * 统一的初始化入口 - 轻型初始化在主线，重型任务异步延迟执行
     */
    private fun initializeApp() {
        if (::runtime.isInitialized) return
        try {
            // 轻量初始化：Pref + Runtime 模块创建
            PrefUtils.init(this)
            runtime = TreaJsRuntime(this)
            runtime.initializeLight() // 仅创建模块，不启动 Node.js

            // 注册广播（系统必须当期注册）
            try {
                registerReceiver(scriptReceiver, IntentFilter().apply {
                    addAction(ACTION_EXECUTE_SCRIPT)
                    addAction(ACTION_STOP_SCRIPT)
                    addAction(ACTION_SHOW_FLOATY)
                    addAction(ACTION_HIDE_FLOATY)
                }, Context.RECEIVER_NOT_EXPORTED)
            } catch (_: Exception) {}

            val bootFilter = IntentFilter().apply {
                addAction(Intent.ACTION_BOOT_COMPLETED)
                addAction("android.intent.action.QUICKBOOT_POWERON")
                addAction("com.htc.intent.action.QUICKBOOT_POWERON")
            }
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(bootReceiver, bootFilter, Context.RECEIVER_EXPORTED)
                } else {
                    registerReceiver(bootReceiver, bootFilter)
                }
            } catch (_: Exception) {}

            // 重型初始化延迟到后台线程
            scheduleHeavyInit()
        } catch (_: Exception) {}
    }

    /**
     * 延迟重型初始化：Node.js 引擎启动 + 电池优化检测
     * 延迟 800ms 确保主界面已渲染，避免卡顿白屏
     */
    private fun scheduleHeavyInit() {
        val bgThread = Thread({
            try {
                Thread.sleep(800) // 等主界面渲染完
                runtime.initializeNode()
                // 电池优化：仅在后台检测状态，不弹窗打断用户
                checkBatteryOptimizationSilent()
                // 悬浮球不再在 Application 启动阶段自动显示，
                // 改为由 MainActivity 在 Splash 结束后按需启动，
                // 避免"软件还没启动成功悬浮球就已经显示"的问题。
            } catch (_: Exception) {}
        }, "Init-Heavy").apply {
            priority = Thread.NORM_PRIORITY
            isDaemon = true
        }
        bgThread.start()
    }

    /**
     * 静默检测电池优化状态 - 不弹窗，仅记录
     * 弹窗请求通过设置页面入口触发
     */
    private fun checkBatteryOptimizationSilent() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            try {
                val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
                if (!pm.isIgnoringBatteryOptimizations(packageName)) {
                    PrefUtils.batteryOptimizationNeeded = true
                }
            } catch (_: Exception) {}
        }
    }

    /**
     * 显式请求电池优化豁免 - 仅在用户主动操作时调用
     */
    fun requestBatteryOptimizationExemption() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            try {
                val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
                if (!pm.isIgnoringBatteryOptimizations(packageName)) {
                    try {
                        val intent = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
                            data = Uri.parse("package:$packageName")
                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        }
                        startActivity(intent)
                        PrefUtils.batteryOptimizationNeeded = false
                    } catch (_: Exception) {}
                }
            } catch (_: Exception) {}
        }
    }

    /**
     * 自动启动悬浮窗前台服务
     * 必须先检查悬浮窗权限，避免无权限时 addView 导致崩溃
     */
    private fun autoStartFloatService() {
        if (!com.autotreajs.cxx.permission.PermissionManager.hasOverlayPermission(this)) {
            return
        }
        try {
            TreaJsFloatyService.showCircularMenu(this)
        } catch (e: Exception) {
            // 静默失败 - 悬浮窗非核心功能
        }
    }

    /**
     * 开机自启接收器
     */
    private val bootReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            if (intent?.action == Intent.ACTION_BOOT_COMPLETED ||
                intent?.action == "android.intent.action.QUICKBOOT_POWERON" ||
                intent?.action == "com.htc.intent.action.QUICKBOOT_POWERON") {
                // 开机后自动启动悬浮窗服务
                autoStartFloatService()
            }
        }
    }

    private val scriptReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            intent ?: return
            when (intent.action) {
                ACTION_EXECUTE_SCRIPT -> {
                    val scriptPath = intent.getStringExtra(EXTRA_SCRIPT_PATH) ?: return
                    val scriptContent = intent.getStringExtra(EXTRA_SCRIPT_CONTENT)
                    runtime.executeScript(scriptPath, scriptContent)
                }
                ACTION_STOP_SCRIPT -> {
                    val scriptPath = intent.getStringExtra(EXTRA_SCRIPT_PATH) ?: return
                    runtime.stopScript(scriptPath)
                }
                ACTION_SHOW_FLOATY -> {
                    if (com.autotreajs.cxx.permission.PermissionManager.hasOverlayPermission(this@TreaJsApp)) {
                        TreaJsFloatyService.showCircularMenu(this@TreaJsApp)
                    }
                }
                ACTION_HIDE_FLOATY -> {
                    TreaJsFloatyService.hideCircularMenu(this@TreaJsApp)
                }
            }
        }
    }

    /**
     * 注意：Android 文档明确说明 onTerminate() 在真实设备上从不调用，
     * 仅在模拟器测试环境触发。实际清理依赖系统进程回收。
     * 如需可靠清理，应在关键 Service/Activity 的 onDestroy 中调用 destroy()。
     */
    override fun onTerminate() {
        destroy()
        super.onTerminate()
    }

    /**
     * 内存压力回调 - 系统内存紧张时释放非关键资源
     */
    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        when (level) {
            TRIM_MEMORY_RUNNING_MODERATE,
            TRIM_MEMORY_RUNNING_LOW,
            TRIM_MEMORY_RUNNING_CRITICAL -> {
                // 建议垃圾回收
                System.runFinalization()
                System.gc()
            }
            TRIM_MEMORY_UI_HIDDEN,
            TRIM_MEMORY_BACKGROUND,
            TRIM_MEMORY_MODERATE,
            TRIM_MEMORY_COMPLETE -> {
                // 后台状态：释放尽可能多的内存
                if (::runtime.isInitialized) {
                    try { runtime.trimMemory() } catch (_: Exception) {}
                }
                System.runFinalization()
                System.gc()
            }
        }
    }

    override fun onLowMemory() {
        super.onLowMemory()
        if (::runtime.isInitialized) {
            try { runtime.trimMemory() } catch (_: Exception) {}
        }
        System.runFinalization()
        System.gc()
    }

    /**
     * 主动销毁入口 - 可在 Activity/Service.onDestroy 中调用
     * 重复调用安全：内部基于 [destroyed] 标记短路。
     */
    fun destroy() {
        synchronized(destroyLock) {
            if (destroyed) return
            destroyed = true

            // runtime.destroy() 内部已会清理 console/floaty 等子模块，
            // 不在这里重复调用以避免双重关闭。
            if (::runtime.isInitialized) {
                try { runtime.destroy() } catch (_: Exception) {}
            }
            try { unregisterReceiver(scriptReceiver) } catch (_: Exception) {}
            try { unregisterReceiver(bootReceiver) } catch (_: Exception) {}
        }
    }
}

package com.autotreajs.cxx.core

import android.content.Context
import android.util.Log
import java.io.File

/**
 * TreaJsNodeEngine - Node.js 引擎 JNI 桥接
 * 通过 nodejs-mobile 的 libnode.so 启动真正的 Node.js 进程
 *
 * 通信机制：
 * - Kotlin -> Node.js: nativeSendToNode() JNI 调用
 * - Node.js -> Kotlin: nativeCallback() 由 C++ 端回调
 */
object TreaJsNodeEngine {
    private const val TAG = "TreaJsNodeEngine"
    private const val NODE_PROJECT_DIR = "nodejs-project"

    private var nodeThread: Thread? = null
    @Volatile private var isRunning = false
    /**
     * Node.js 上报 "ready" 之后置 true；用于 sendToNode 判断是否真正可发消息。
     * 之前仅靠 isRunning，会把消息投递给尚未初始化完的 JNI 通道。
     */
    @Volatile private var isNodeReady = false
    private var channelListener: ((String) -> Unit)? = null

    /**
     * 初始化锁 - 防止 start() 被多线程同时调用
     */
    private val startLock = Any()

    /**
     * 消息队列 - 暂存等待发送给 Node.js 的消息
     * 使用 CopyOnWriteArrayList 避免读写并发问题：
     * - sendToNode 频繁写
     * - onMessageFromNode 极少读（仅在 ready 时 flush）
     */
    private val pendingMessages = java.util.concurrent.CopyOnWriteArrayList<String>()

    init {
        try {
            // 加载顺序至关重要：依赖库必须在前
            // libc++_shared.so (C++ 运行时) → libnode.so (Node.js) → libtreajs_node_bridge.so (JNI 桥接)
            // 违规顺序会导致 native 方法 UnsatisfiedLinkError
            System.loadLibrary("c++_shared")
            System.loadLibrary("node")
            System.loadLibrary("treajs_node_bridge")
            Log.i(TAG, "Node.js JNI bridge loaded successfully")
        } catch (e: UnsatisfiedLinkError) {
            Log.w(TAG, "Native libraries unavailable, Node.js disabled: ${e.message}")
        }
    }

    /**
     * 检查 libnode.so 是否可用
     */
    fun isAvailable(): Boolean {
        return try {
            nativeIsNodeAvailable()
        } catch (e: UnsatisfiedLinkError) {
            Log.w(TAG, "libnode.so not loaded: ${e.message}")
            false
        }
    }

    /**
     * 启动 Node.js 引擎 - 线程安全
     */
    fun start(context: Context, scriptEntry: String = "main.js") {
        synchronized(startLock) {
            if (isRunning) {
                Log.w(TAG, "Node.js already running")
                return
            }

            // 复制 assets/nodejs-project/ 到应用文件目录
            val projectDir = prepareNodeProject(context, scriptEntry)
            if (projectDir == null) {
                Log.e(TAG, "Failed to prepare node project directory")
                return
            }

            isRunning = true
            nodeThread = Thread({
                try {
                    // 第一个参数约定为可执行文件名（node），无实际作用但 JNI 侧会按需读取
                    // 使用入口脚本绝对路径直接执行，不再拼接到 -e require
                    val entryFile = File(projectDir, scriptEntry)
                    if (!entryFile.exists()) {
                        Log.e(TAG, "Entry script not found: ${entryFile.absolutePath}")
                        isRunning = false
                        return@Thread
                    }
                    val argv = arrayOf(
                        "node",
                        entryFile.absolutePath
                    )
                    Log.i(TAG, "Starting Node.js in ${projectDir.absolutePath} with entry=${entryFile.absolutePath}")
                    val exitCode = nativeStartNode(argv)
                    Log.i(TAG, "Node.js exited with code $exitCode")
                } catch (e: Exception) {
                    Log.e(TAG, "Node.js runtime error: ${e.message}", e)
                } finally {
                    isRunning = false
                    isNodeReady = false
                }
            }, "NodeJS-Main").apply {
                isDaemon = false
                priority = Thread.NORM_PRIORITY
            }

            nodeThread?.start()

            // 不在主线程上同步等待 Node.js 就绪：
            // Node 真正就绪时会通过 channelListener 上报 "ready" 消息，
            // 而 pendingMessages 队列会保证未就绪期间发出去的消息不丢。
            // 这样 TreaJsApp.onCreate 等主线程入口不会被 3 秒等待阻塞。
        }
    }

    /**
     * 停止 Node.js 引擎
     */
    fun stop() {
        synchronized(startLock) {
            // 直接通过 JNI 发送 shutdown，绕过 pendingMessages 缓冲区
            // 避免 Node 未就绪时 shutdown 入队后被 pendingMessages.clear() 误清除
            try {
                nativeSendToNode(
                    JsBridge.jsonEncode(mapOf(
                        "action" to "shutdown",
                        "data" to emptyMap<String, Any>()
                    ))
                )
            } catch (_: Exception) {
                // Node 进程可能已不在运行，忽略
            }
            isRunning = false
            isNodeReady = false
            nodeThread?.interrupt()
            nodeThread = null
            pendingMessages.clear()
        }
    }

    /**
     * 向 Node.js 发送消息。
     * - Node 尚未启动（isRunning == false）：消息安全入队，等 runtime.initializeNode 完成
     * - Node 已启动但尚未就绪（isNodeReady == false）：消息入队，等 ready 消息 flush
     * - Node 已就绪：通过 JNI 立刻发送
     *
     * 这样即使用户在应用刚启动就点击运行按钮，脚本也不会被静默丢弃。
     */
    fun sendToNode(message: String) {
        android.util.Log.d(TAG, "sendToNode: isRunning=$isRunning, isNodeReady=$isNodeReady, message前80字=${message.take(80)}")
        if (!isRunning || !isNodeReady) {
            pendingMessages.add(message)
            android.util.Log.d(TAG, "消息入队, 队列大小=${pendingMessages.size}")
            return
        }
        try {
            nativeSendToNode(message)
        } catch (e: UnsatisfiedLinkError) {
            Log.w(TAG, "nativeSendToNode JNI unavailable: ${e.message}")
        } catch (e: Exception) {
            Log.e(TAG, "sendToNode error: ${e.message}")
        }
    }

    /**
     * 设置消息通道监听器 - 接收来自 Node.js 的消息
     */
    fun setChannelListener(listener: (String) -> Unit) {
        channelListener = listener
    }

    fun isNodeRunning(): Boolean = isRunning

    /**
     * 内存压力时丢弃待发送消息，防止 OOM
     */
    fun dropPendingMessages() {
        pendingMessages.clear()
    }

    /**
     * 来自 C++ 的回调 - 当 Node.js 发送消息时调用
     * 这个方法会被 node_bridge.cpp 中的 JNI 代码回调
     *
     * 注意：
     * 1) 必须是 @JvmStatic 且对 JNI 可见（非 private、非 internal），
     *    否则 JVM 字节码中可能被 name mangling 或被访问控制隐藏，
     *    native 侧 GetStaticMethodID 按原名查找会失败。
     * 2) 非线程安全（方法体内只访问主线程或自身原子字段，无问题）。
     */
    @JvmStatic
    fun onMessageFromNode(message: String) {
        android.util.Log.d(TAG, "onMessageFromNode: ${message.take(150)}")
        // 检测到 Node 上报 "ready" 时，先 flush 队列再下发给业务侧，
        // 保证先发到 Node 的“execute”等消息不会因为未就绪而丢失。
        try {
            val obj = org.json.JSONObject(message)
            if (obj.optString("type") == "ready") {
                isNodeReady = true
                if (pendingMessages.isNotEmpty()) {
                    Log.d(TAG, "Flushing ${pendingMessages.size} pending messages on ready")
                    val toSend = pendingMessages.toList()
                    pendingMessages.clear()
                    toSend.forEach {
                        try { nativeSendToNode(it) } catch (_: Exception) {}
                    }
                }
            }
        } catch (_: Exception) {
            // 忽略 JSON 解析失败，仍正常下发
        }
        channelListener?.invoke(message)
    }

    /**
     * 准备 Node.js 项目目录
     */
    private fun prepareNodeProject(context: Context, scriptEntry: String): File? {
        return try {
            val targetDir = File(context.filesDir, NODE_PROJECT_DIR)
            val needsUpdate = shouldUpdateAssets(context, targetDir)
            if (needsUpdate) {
                targetDir.deleteRecursively()
                targetDir.mkdirs()
                copyAssetFolder(context.assets, NODE_PROJECT_DIR, targetDir.absolutePath)
                markAssetsUpdated(context)
                Log.i(TAG, "Node.js project updated and copied to ${targetDir.absolutePath}")
            } else {
                Log.d(TAG, "Node.js project dir exists and is up to date at ${targetDir.absolutePath}")
            }
            targetDir
        } catch (e: Exception) {
            Log.e(TAG, "Failed to prepare node project: ${e.message}", e)
            null
        }
    }

    private fun shouldUpdateAssets(context: Context, targetDir: File): Boolean {
        if (!targetDir.exists()) return true
        val currentVersion = try {
            val info = context.packageManager.getPackageInfo(context.packageName, 0)
            info.longVersionCode
        } catch (_: Exception) {
            0L
        }
        val prefs = context.getSharedPreferences("treajs_node_engine", Context.MODE_PRIVATE)
        val lastVersion = prefs.getLong("assets_version_code", -1L)
        return lastVersion != currentVersion
    }

    private fun markAssetsUpdated(context: Context) {
        val currentVersion = try {
            val info = context.packageManager.getPackageInfo(context.packageName, 0)
            info.longVersionCode
        } catch (_: Exception) {
            0L
        }
        context.getSharedPreferences("treajs_node_engine", Context.MODE_PRIVATE)
            .edit()
            .putLong("assets_version_code", currentVersion)
            .apply()
    }

    private fun copyAssetFolder(
        assets: android.content.res.AssetManager,
        fromPath: String,
        toPath: String
    ) {
        try {
            val files = assets.list(fromPath)
            if (files == null || files.isEmpty()) {
                // 是文件，复制
                File(toPath).parentFile?.mkdirs()
                assets.open(fromPath).use { input ->
                    java.io.FileOutputStream(toPath).use { output ->
                        input.copyTo(output)
                    }
                }
            } else {
                File(toPath).mkdirs()
                for (file in files) {
                    copyAssetFolder(assets, "$fromPath/$file", "$toPath/$file")
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error copying $fromPath: ${e.message}")
        }
    }

    // JNI native methods
    @JvmStatic private external fun nativeStartNode(arguments: Array<String>): Int
    @JvmStatic private external fun nativeIsNodeAvailable(): Boolean
    @JvmStatic private external fun nativeSendToNode(message: String)
    @JvmStatic private external fun nativeIsNodeReady(): Boolean
}

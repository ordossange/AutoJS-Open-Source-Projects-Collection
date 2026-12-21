package com.autotreajs.cxx.core

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.ViewGroup
import com.autotreajs.cxx.api.*
import com.autotreajs.cxx.util.LogCollector
import kotlinx.coroutines.suspendCancellableCoroutine
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors
import kotlin.coroutines.resume

class TreaJsRuntime(private val context: Context) {

    private val TAG = "TreaJsRuntime"
    private val mainHandler = Handler(Looper.getMainLooper())
    private val scriptExecutor = Executors.newSingleThreadExecutor { r ->
        Thread(r, "TreaJs-Script").apply { isDaemon = true }
    }
    /**
     * 专用于可能阻塞的 auto.* / 图色重计算操作，使用固定大小线程池防止无限膨胀
     */
    private val blockingExecutor = Executors.newFixedThreadPool(4) { r ->
        Thread(r, "TreaJs-Block").apply { isDaemon = true }
    }
    /**
     * 正在派发到 Node.js 的脚本 id 集合。
     * 仅用于在派发失败/完成时及时清理，避免无限累积。
     */
    private val runningScripts = ConcurrentHashMap.newKeySet<String>()

    /**
     * 等待脚本执行结果的回调表。key 为 scriptId，
     * 由 [dispatchScript] 注册，由 [handleNodeMessage] 的 "scriptResult" 分支消费。
     */
    private val scriptResultCallbacks = ConcurrentHashMap<String, (String?) -> Unit>()

    /**
     * 是否已完成轻型初始化（即 [initializeLight] 已成功返回）。
     * 供外部在不触碰 lateinit backing field 的前提下安全判断状态。
     */
    @Volatile
    var isLightReady: Boolean = false; private set

    lateinit var appApi: TreaJsAppModule; private set
    lateinit var deviceApi: TreaJsDeviceModule; private set
    lateinit var filesApi: TreaJsFilesModule; private set
    lateinit var eventsApi: TreaJsEventsModule; private set
    lateinit var uiApi: TreaJsUiModule; private set
    lateinit var consoleApi: TreaJsConsoleModule; private set
    lateinit var shellApi: TreaJsShellModule; private set
    lateinit var floatyApi: TreaJsFloatyModule; private set
    lateinit var imagesApi: TreaJsImagesModule; private set
    lateinit var modelsApi: TreaJsModelsModule; private set
    lateinit var timersApi: TreaJsTimersModule; private set
    lateinit var threadsApi: TreaJsThreadsModule; private set
    lateinit var keyboardApi: TreaJsKeyboardModule; private set
    lateinit var dialogsApi: TreaJsDialogsModule; private set
    lateinit var enginesApi: TreaJsEnginesModule; private set
    lateinit var clipboardApi: TreaJsClipboardModule; private set
    lateinit var sensorsApi: TreaJsSensorsModule; private set
    lateinit var cryptoApi: TreaJsCryptoModule; private set
    lateinit var httpApi: TreaJsHttpModule; private set
    lateinit var mediaApi: TreaJsMediaModule; private set

    /**
     * 轻型初始化 - 仅创建 API 模块实例，不启动 Node.js
     * 在主线程 Application.onCreate 中调用，耗时 < 5ms
     */
    fun initializeLight() {
        try {
            appApi = TreaJsAppModule(context, mainHandler)
            deviceApi = TreaJsDeviceModule(context, mainHandler)
            filesApi = TreaJsFilesModule(context)
            eventsApi = TreaJsEventsModule(mainHandler)
            uiApi = TreaJsUiModule(context, mainHandler)
            consoleApi = TreaJsConsoleModule(context)
            shellApi = TreaJsShellModule(scriptExecutor)
            floatyApi = TreaJsFloatyModule(context, mainHandler)
            imagesApi = TreaJsImagesModule(context, mainHandler)
            modelsApi = TreaJsModelsModule(context, mainHandler)
            timersApi = TreaJsTimersModule(mainHandler).also { t ->
                t.onTimerFired = { timerId, repeat ->
                    if (TreaJsNodeEngine.isNodeRunning()) {
                        TreaJsNodeEngine.sendToNode(JSONObject().apply {
                            put("type", "timerFired")
                            put("timerId", timerId)
                            put("repeat", repeat)
                        }.toString())
                    }
                }
            }
            threadsApi = TreaJsThreadsModule()
            keyboardApi = TreaJsKeyboardModule(context)
            dialogsApi = TreaJsDialogsModule(context, mainHandler)
            enginesApi = TreaJsEnginesModule().also { e ->
                e.executeAction = { action, scriptId, code ->
                    when (action) {
                        "execute" -> executeScript(scriptId, code)
                        "stop" -> stopScript(scriptId)
                    }
                }
            }
            clipboardApi = TreaJsClipboardModule(context, mainHandler)
            sensorsApi = TreaJsSensorsModule(context)
            cryptoApi = TreaJsCryptoModule()
            httpApi = TreaJsHttpModule().also { h ->
                h.onRequestComplete = { id, code, respHeaders, body, error ->
                    if (TreaJsNodeEngine.isNodeRunning()) {
                        TreaJsNodeEngine.sendToNode(JSONObject().apply {
                            put("type", "httpResult")
                            put("requestId", id)
                            put("statusCode", code)
                            put("headers", respHeaders)
                            put("body", body)
                            if (error != null) put("error", error)
                        }.toString())
                    }
                }
                h.onDownloadComplete = { id, path, success, error ->
                    if (TreaJsNodeEngine.isNodeRunning()) {
                        TreaJsNodeEngine.sendToNode(JSONObject().apply {
                            put("type", "downloadResult")
                            put("requestId", id)
                            put("path", path)
                            put("success", success)
                            if (error != null) put("error", error)
                        }.toString())
                    }
                }
            }
            mediaApi = TreaJsMediaModule(context)
            isLightReady = true
        } catch (_: Exception) {}
    }

    /**
     * 重型初始化 - 启动 Node.js 引擎，在后台线程中执行
     * 幂等：重复调用安全；内部依赖 TreaJsNodeEngine.start() 的 startLock 同步保护
     */
    fun initializeNode() {
        try {
            TreaJsNodeEngine.setChannelListener { handleNodeMessage(it) }
            if (TreaJsNodeEngine.isAvailable()) {
                TreaJsNodeEngine.start(context, "main.js")
            } else {
                if (isLightReady) {
                    consoleApi.log("Node.js engine not available - libnode.so missing. Using fallback mode.")
                }
            }
        } catch (_: Exception) {}
    }

    @Deprecated("Use initializeLight() + initializeNode() instead", ReplaceWith(""))
    fun initialize() {
        initializeLight()
        initializeNode()
    }

    private fun handleNodeMessage(message: String) {
        try {
            val json = JSONObject(message)
            val msgType = json.optString("type")
            android.util.Log.d(TAG, "handleNodeMessage type=$msgType, message=${message.take(120)}")
            when (msgType) {
                "ready" -> {
                    val v = json.optJSONObject("versions")
                    Log.i(TAG, "Node.js ${v?.optString("node")} ready (${json.optString("arch")})")
                    consoleApi.log("Node.js ${v?.optString("node")} engine ready")
                }
                "scriptResult" -> {
                    val scriptId = json.optString("scriptId", "")
                    val err = json.optJSONObject("error")
                    runningScripts.remove(scriptId)
                    // 通知等待中的调用方（如 EditorScreen.executeScript）脚本已结束
                    val cb = scriptResultCallbacks.remove(scriptId)
                    if (err != null) {
                        val errMsg = "Script error: ${err.optString("message")}"
                        consoleApi.error(errMsg)
                        LogCollector.error(errMsg)
                        cb?.invoke(errMsg)
                    } else {
                        val msg = "Script completed: $scriptId"
                        consoleApi.log(msg)
                        LogCollector.success(msg)
                        cb?.invoke(null)
                    }
                }
                "console" -> {
                    val msg = json.optString("message", "")
                    val level = json.optString("level", "log")
                    when (level) {
                        "error" -> { consoleApi.error(msg); LogCollector.error(msg) }
                        "warn" -> { consoleApi.warn(msg); LogCollector.warn(msg) }
                        "info" -> { consoleApi.info(msg); LogCollector.info(msg) }
                        "debug" -> { consoleApi.debug(msg); LogCollector.info(msg) }
                        else -> { consoleApi.log(msg); LogCollector.log(msg) }
                    }
                }
                "apiCall" -> handleApiCall(json)
                "apiError" -> {
                    val errMsg = "Node.js API error: ${json.optString("message", "unknown")}"
                    consoleApi.error(errMsg)
                    LogCollector.error(errMsg)
                }
                "error" -> {
                    val errMsg = "Node.js error: ${json.optString("message", "unknown")}"
                    consoleApi.error(errMsg)
                    LogCollector.error(errMsg)
                }
                "scriptStopped" -> {
                    val sid = json.optString("scriptId", "")
                    runningScripts.remove(sid)
                    scriptResultCallbacks.remove(sid)?.invoke("Script was stopped")
                }
                "allScriptsStopped" -> {
                    runningScripts.clear()
                    scriptResultCallbacks.values.forEach { it.invoke("All scripts stopped") }
                    scriptResultCallbacks.clear()
                }
                "shutdown" -> Log.i(TAG, "Node.js shutdown acknowledged")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Node message parse error: ${e.message}")
        }
    }

    /**
     * Node.js 调用 Kotlin API 的统一入口。
     * 设计原则：
     * - 默认全部 post 到主线程，脚本在主线程顺序执行
     * - 仅明确的重操作（shell、图色、阻塞等待）派发到后台线程，完成后主线程回包
     */
    private fun handleApiCall(json: JSONObject) {
        val api = json.optString("apiName")
        val method = json.optString("method")
        val args = json.optJSONArray("args")
        val requestId = json.optString("requestId", "")

        // ---- 重操作异步执行，避免阻塞主线程 ----
        if (isHeavyApi(api, method)) {
            blockingExecutor.execute {
                try {
                    val result = dispatchApi(api, method, args)
                    mainHandler.post {
                        buildApiResult(api, method, result, null, requestId)
                    }
                } catch (e: Exception) {
                    Log.e(TAG, "API dispatch error: ${e.message}")
                    mainHandler.post {
                        buildApiResult(api, method, null, e.message ?: e::class.java.simpleName, requestId)
                    }
                }
            }
            return
        }

        // ---- 默认：主线程顺序执行 ----
        mainHandler.post {
            try {
                val result = dispatchApi(api, method, args)
                buildApiResult(api, method, result, null, requestId)
            } catch (e: Exception) {
                Log.e(TAG, "API dispatch error: ${e.message}")
                LogCollector.error("API dispatch error: ${e.message ?: e::class.java.simpleName}")
                buildApiResult(api, method, null, e.message ?: e::class.java.simpleName, requestId)
            }
        }
    }

    /** 重计算/阻塞 API - 异步执行防止卡主线程 */
    private fun isHeavyApi(api: String, method: String): Boolean {
        return when (api) {
            "shell" -> true
            "auto" -> true
            "images" -> true
            "models" -> true
            "http" -> method !in setOf("cancelAll")  // HTTP 网络 IO
            "media" -> method in setOf("startRecording", "stopRecording", "playAudio")  // 媒体 IO
            else -> false
        }
    }

    /** 统一派发入口 - 根据 apiName 转发 */
    private fun dispatchApi(api: String, method: String, args: JSONArray?): Any? {
        return when (api) {
            "app" -> dispatchApp(method, args)
            "device" -> dispatchDevice(method, args)
            "ui" -> dispatchUi(method, args)
            "shell" -> dispatchShell(method, args)
            "auto" -> dispatchAuto(method, args)
            "floaty" -> dispatchFloaty(method, args)
            "files" -> dispatchFiles(method, args)
            "events" -> dispatchEvents(method, args)
            "console" -> dispatchConsole(method, args)
            "images" -> dispatchImages(method, args)
            "models" -> dispatchModels(method, args)
            "timers" -> dispatchTimers(method, args)
            "threads" -> dispatchThreads(method, args)
            "keyboard" -> dispatchKeyboard(method, args)
            "dialogs" -> dispatchDialogs(method, args)
            "engines" -> dispatchEngines(method, args)
            "clipboard" -> dispatchClipboard(method, args)
            "sensors" -> dispatchSensors(method, args)
            "crypto" -> dispatchCrypto(method, args)
            "http" -> dispatchHttp(method, args)
            "media" -> dispatchMedia(method, args)
            else -> null
        }
    }

    /** 构建并发送 API 回执消息 */
    private fun buildApiResult(apiName: String, method: String, result: Any?, error: String?, requestId: String) {
        try {
            val resp = JSONObject().apply {
                put("type", "apiResult")
                put("apiName", apiName)
                put("method", method)
                if (requestId.isNotEmpty()) put("requestId", requestId)
                if (error != null) put("error", error)
                when (result) {
                    null -> put("result", JSONObject.NULL)
                    is JSONObject, is JSONArray -> put("result", result)
                    is CharSequence, is Number, is Boolean -> put("result", result)
                    is List<*> -> put("result", JSONArray(result))
                    is Map<*, *> -> put("result", JSONObject(result as Map<*, *>))
                    else -> put("result", result.toString())
                }
            }
            TreaJsNodeEngine.sendToNode(resp.toString())
        } catch (_: Exception) {}
    }

    private fun dispatchApp(method: String, args: JSONArray?): Any? {
        val pkg = args?.optString(0) ?: ""
        return when (method) {
            "launch" -> appApi.launchApp(pkg)
            "openAppSetting" -> appApi.openAppSetting(pkg)
            "uninstall" -> appApi.uninstallApp(pkg)
            "getPackageName" -> appApi.getPackageName(pkg)
            "isInstalled" -> appApi.isInstalled(pkg)
            "toast" -> { appApi.toast(pkg); null }
            "getInstalledApps" -> appApi.getInstalledApps(args?.optBoolean(0, false) ?: false)
            "currentPackage" -> appApi.getCurrentPackage()
            else -> null
        }
    }

    private fun dispatchDevice(method: String, args: JSONArray?): Any? {
        return when (method) {
            "width" -> deviceApi.getScreenWidth()
            "height" -> deviceApi.getScreenHeight()
            "sdkInt" -> deviceApi.getDeviceInfo().sdkInt
            "release" -> deviceApi.getDeviceInfo().release
            "brand" -> deviceApi.getDeviceInfo().brand
            "model" -> deviceApi.getDeviceInfo().model
            "isScreenOn" -> deviceApi.isScreenOn()
            "vibrate" -> { deviceApi.vibrate(args?.optLong(0) ?: 500L); null }
            "wakeUp" -> { deviceApi.wakeUp(); null }
            "captureScreen" -> deviceApi.captureScreen()
            "info" -> {
                val info = deviceApi.getDeviceInfo()
                mapOf(
                    "brand" to info.brand,
                    "model" to info.model,
                    "product" to info.product,
                    "device" to info.device,
                    "board" to info.board,
                    "manufacturer" to info.manufacturer,
                    "sdkInt" to info.sdkInt,
                    "release" to info.release,
                    "screenWidth" to info.screenWidth,
                    "screenHeight" to info.screenHeight,
                    "density" to info.density,
                    "androidId" to info.androidId,
                    "serial" to info.serial,
                    "fingerprint" to info.fingerprint,
                    "isRooted" to info.isRooted,
                    "cpuAbi" to info.cpuAbi
                )
            }
            "battery" -> deviceApi.getBatteryLevel()
            "isCharging" -> deviceApi.isCharging()
            "isNetworkAvailable" -> deviceApi.isNetworkAvailable()
            "networkType" -> deviceApi.getNetworkType()
            "totalMemory" -> deviceApi.getTotalMemory()
            "availableMemory" -> deviceApi.getAvailableMemory()
            "keepScreenOn" -> {
                // 仅在 Activity 上有效
                val activity = appApi.currentActivity
                runCatching {
                    activity?.runOnUiThread {
                        activity.window.addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                    }
                }
                null
            }
            "cancelKeepScreenOn" -> {
                val activity = appApi.currentActivity
                runCatching {
                    activity?.runOnUiThread {
                        activity.window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
                    }
                }
                null
            }
            else -> null
        }
    }

    private fun dispatchUi(method: String, args: JSONArray? = null): Any? {
        return when (method) {
            "close" -> { uiApi.close(); null }
            "toast" -> { appApi.toast(args?.optString(0) ?: ""); null }
            "showTemplate" -> {
                uiApi.showTemplate(
                    args?.optString(0) ?: "vue3",
                    args?.optString(1) ?: "{}"
                )
                null
            }
            "listTemplates" -> {
                val arr = com.autotreajs.cxx.ui.UiTemplateActivity.TEMPLATE_ROUTES.keys.toList()
                org.json.JSONArray(arr).toString()
            }
            else -> null
        }
    }

    private fun dispatchShell(method: String, args: JSONArray?): Any? {
        return when (method) {
            "exec" -> shellApi.exec(args?.optString(0) ?: "").output
            "execFull" -> shellApi.exec(args?.optString(0) ?: "").toString()
            "isRootAvailable" -> shellApi.isRootAvailable()
            "amStart" -> shellApi.amStart(
                args?.optString(0) ?: "",
                args?.optString(1, null)?.takeIf { it.isNotBlank() }
            )
            "amForceStop" -> shellApi.amForceStop(args?.optString(0) ?: "")
            "pmInstall" -> shellApi.pmInstall(args?.optString(0) ?: "")
            "pmListPackages" -> shellApi.pmListPackages()
            "inputText" -> { shellApi.inputText(args?.optString(0) ?: ""); null }
            "inputKeyEvent" -> { shellApi.inputKeyEvent(args?.optInt(0) ?: 0); null }
            else -> null
        }
    }

    private fun dispatchAuto(method: String, args: JSONArray?): Any? {
        return try {
            val svc = com.autotreajs.cxx.service.TreaJsAccessibilityService.getInstance()
            when (method) {
                "click" -> {
                    val firstArg = args?.opt(0)
                    if (firstArg is String) {
                        svc?.findAndClick(firstArg) == true
                    } else if (firstArg is Number && args?.length() ?: 0 >= 2) {
                        svc?.click(args?.optInt(0) ?: 0, args?.optInt(1) ?: 0) == true
                    } else {
                        svc?.findAndClick(args?.optString(0) ?: "") == true
                    }
                }
                "longClick" -> {
                    svc?.longClick(
                        args?.optInt(0) ?: 0,
                        args?.optInt(1) ?: 0,
                        args?.optLong(2) ?: 800L
                    ) == true
                }
                "swipe" -> {
                    svc?.swipe(
                        args?.optInt(0) ?: 100, args?.optInt(1) ?: 500,
                        args?.optInt(2) ?: 100, args?.optInt(3) ?: 100,
                        args?.optLong(4) ?: 300L
                    ) == true
                }
                "gesture" -> {
                    val points = mutableListOf<Pair<Int, Int>>()
                    for (i in 0 until (args?.length() ?: 0) step 2) {
                        if (i + 1 < (args?.length() ?: 0)) {
                            points.add(Pair(args?.optInt(i) ?: 0, args?.optInt(i + 1) ?: 0))
                        }
                    }
                    if (points.size >= 2) {
                        val first = points.first()
                        val last = points.last()
                        svc?.swipe(first.first, first.second, last.first, last.second, 300L) == true
                    } else false
                }
                "waitFor" -> {
                    svc?.waitFor(args?.optString(0) ?: "", args?.optLong(1) ?: 5000L) == true
                }
                "exists" -> svc?.exists(args?.optString(0) ?: "") == true
                "findAll" -> {
                    val text = args?.optString(0) ?: ""
                    val nodes = svc?.findAllNodes(text) ?: emptyList()
                    nodes.map { node -> nodeInfoToMap(node).also { try { node.recycle() } catch (_: Exception) {} } }
                }
                "selector" -> {
                    // 构建 UiSelector 并执行查找/点击
                    val sel = buildSelectorFromArgs(args)
                    val action = args?.optString(14) ?: "findOne"
                    when (action) {
                        "findOne" -> {
                            val node = svc?.findNode(sel)
                            if (node != null) nodeInfoToMap(node).also { try { node.recycle() } catch (_: Exception) {} } else null
                        }
                        "findAll" -> {
                            val nodes = svc?.findAllNodes(sel) ?: emptyList()
                            nodes.map { n -> nodeInfoToMap(n).also { try { n.recycle() } catch (_: Exception) {} } }
                        }
                        "click" -> svc?.findAndClick(sel) == true
                        "exists" -> {
                            val node = svc?.findNode(sel)
                            if (node != null) { try { node.recycle() } catch (_: Exception) {}; true } else false
                        }
                        else -> null
                    }
                }
                "input" -> svc?.inputText(args?.optString(0) ?: "") == true
                "scrollForward" -> svc?.scrollForward() == true
                "scrollBackward" -> svc?.scrollBackward() == true
                "back" -> svc?.pressBack() == true
                "home" -> svc?.pressHome() == true
                "recents" -> svc?.pressRecents() == true
                "notifications" -> svc?.openNotifications() == true
                "quickSettings" -> svc?.openQuickSettings() == true
                "lockScreen" -> svc?.lockScreen() == true
                "findOne" -> {
                    val text = args?.optString(0) ?: ""
                    val node = svc?.findNode(text)
                    if (node != null) nodeInfoToMap(node).also { try { node.recycle() } catch (_: Exception) {} } else null
                }
                "exists" -> svc?.exists(args?.optString(0) ?: "") == true
                "press" -> {
                    svc?.longClick(
                        args?.optInt(0) ?: 0,
                        args?.optInt(1) ?: 0,
                        args?.optLong(2) ?: 200L
                    ) == true
                }
                else -> null
            }
        } catch (e: Exception) {
            consoleApi.error("auto.$method 错误: ${e.message}")
            null
        }
    }

    private fun dispatchTimers(method: String, args: JSONArray?): Any? {
        return when (method) {
            "setTimeout" -> timersApi.setTimeout(args?.optLong(0) ?: 0L)
            "setInterval" -> timersApi.setInterval(args?.optLong(0) ?: 0L)
            "clearTimeout" -> { timersApi.clearTimeout(args?.optLong(0) ?: 0L); null }
            "clearInterval" -> { timersApi.clearInterval(args?.optLong(0) ?: 0L); null }
            else -> null
        }
    }

    private fun dispatchThreads(method: String, args: JSONArray?): Any? {
        return when (method) {
            "start" -> threadsApi.start { /* 由JS侧提供回调，这里通过Node消息触发 */ }
            "stop" -> { threadsApi.stop(args?.optLong(0) ?: 0L); null }
            "sleep" -> { threadsApi.sleep(args?.optLong(0) ?: 0L); null }
            "currentThread" -> threadsApi.currentThread()
            "isMain" -> threadsApi.isMainThread()
            else -> null
        }
    }

    private fun dispatchKeyboard(method: String, args: JSONArray?): Any? {
        return when (method) {
            "input" -> keyboardApi.inputText(args?.optString(0) ?: "")
            "press" -> keyboardApi.pressKeyCode(args?.optInt(0) ?: 0)
            "down" -> keyboardApi.downKeyCode(args?.optInt(0) ?: 0)
            "up" -> keyboardApi.upKeyCode(args?.optInt(0) ?: 0)
            "longPress" -> keyboardApi.longPress(args?.optInt(0) ?: 0)
            "paste" -> keyboardApi.paste()
            "copy" -> keyboardApi.copy()
            "cut" -> keyboardApi.cut()
            "selectAll" -> keyboardApi.selectAll()
            "up" -> keyboardApi.up()
            "down" -> keyboardApi.down()
            "left" -> keyboardApi.left()
            "right" -> keyboardApi.right()
            "enter" -> keyboardApi.enter()
            "back" -> keyboardApi.back()
            "home" -> keyboardApi.home()
            "delete" -> keyboardApi.delete()
            "tab" -> keyboardApi.tab()
            else -> null
        }
    }

    private fun dispatchDialogs(method: String, args: JSONArray?): Any? {
        return when (method) {
            "alert" -> { dialogsApi.alert(
                args?.optString(0) ?: "提示",
                args?.optString(1) ?: ""
            ); null }
            "confirm" -> dialogsApi.confirm(
                args?.optString(0) ?: "确认",
                args?.optString(1) ?: ""
            )
            "rawInput" -> dialogsApi.rawInput(
                args?.optString(0) ?: "输入",
                args?.optString(1) ?: "",
                args?.optString(2) ?: ""
            )
            "select" -> dialogsApi.select(
                args?.optString(0) ?: "请选择",
                args?.optJSONArray(1)?.let { arr ->
                    (0 until arr.length()).map { arr.getString(it) }
                } ?: emptyList(),
                args?.optInt(2) ?: -1
            )
            else -> null
        }
    }

    private fun dispatchEngines(method: String, args: JSONArray?): Any? {
        return when (method) {
            "execScript" -> enginesApi.execScript(
                args?.optString(0) ?: "script",
                args?.optString(1) ?: ""
            )
            "execScriptFile" -> enginesApi.execScriptFile(args?.optString(0) ?: "")
            "stop" -> { enginesApi.stop(args?.optLong(0) ?: 0L); null }
            "stopAll" -> { enginesApi.stopAll(); null }
            "all" -> enginesApi.all()
            else -> null
        }
    }

    private fun dispatchClipboard(method: String, args: JSONArray?): Any? {
        return when (method) {
            "set" -> { clipboardApi.setClip(args?.optString(0) ?: ""); null }
            "get" -> clipboardApi.getClip()
            "has" -> clipboardApi.hasClip()
            "clear" -> { clipboardApi.clearClip(); null }
            else -> null
        }
    }

    private fun dispatchSensors(method: String, args: JSONArray?): Any? {
        return when (method) {
            "list" -> sensorsApi.getSensorList()
            "getDefault" -> sensorsApi.getDefaultSensor(args?.optInt(0) ?: 1)
            "accelerometer" -> sensorsApi.getAccelerometer()?.toList()
            "gyroscope" -> sensorsApi.getGyroscope()?.toList()
            "orientation" -> sensorsApi.getOrientation()?.toList()
            "light" -> sensorsApi.getLight()
            "proximity" -> sensorsApi.getProximity()
            "pressure" -> sensorsApi.getPressure()
            "temperature" -> sensorsApi.getTemperature()
            "humidity" -> sensorsApi.getHumidity()
            "gravity" -> sensorsApi.getGravity()?.toList()
            "stepCount" -> sensorsApi.getStepCount()
            else -> null
        }
    }

    private fun dispatchCrypto(method: String, args: JSONArray?): Any? {
        return when (method) {
            "md5" -> cryptoApi.md5(args?.optString(0) ?: "")
            "sha1" -> cryptoApi.sha1(args?.optString(0) ?: "")
            "sha256" -> cryptoApi.sha256(args?.optString(0) ?: "")
            "sha512" -> cryptoApi.sha512(args?.optString(0) ?: "")
            "random" -> cryptoApi.randomString(args?.optInt(0) ?: 16)
            "uuid" -> cryptoApi.uuid()
            "base64Encode" -> cryptoApi.base64Encode(args?.optString(0) ?: "")
            "base64Decode" -> cryptoApi.base64Decode(args?.optString(0) ?: "")
            "aesEncrypt" -> cryptoApi.aesEncrypt(
                args?.optString(0) ?: "",
                args?.optString(1) ?: "",
                args?.optString(2) ?: ""
            )
            "aesDecrypt" -> cryptoApi.aesDecrypt(
                args?.optString(0) ?: "",
                args?.optString(1) ?: "",
                args?.optString(2) ?: ""
            )
            else -> null
        }
    }

    private fun dispatchHttp(method: String, args: JSONArray?): Any? {
        return when (method) {
            "get" -> {
                val url = args?.optString(0) ?: ""
                val headers = args?.optJSONObject(1)?.let { obj ->
                    val map = mutableMapOf<String, String>()
                    obj.keys().forEach { map[it] = obj.getString(it) }
                    map
                }
                val resp = httpApi.get(url, headers)
                mapOf(
                    "statusCode" to resp.statusCode,
                    "headers" to resp.headers,
                    "body" to resp.body,
                    "ok" to resp.ok
                )
            }
            "post" -> {
                val url = args?.optString(0) ?: ""
                val body = args?.optString(1) ?: ""
                val ct = args?.optString(2) ?: "application/json; charset=utf-8"
                val headers = args?.optJSONObject(3)?.let { obj ->
                    val map = mutableMapOf<String, String>()
                    obj.keys().forEach { map[it] = obj.getString(it) }
                    map
                }
                val resp = httpApi.post(url, body, ct, headers)
                mapOf(
                    "statusCode" to resp.statusCode,
                    "headers" to resp.headers,
                    "body" to resp.body,
                    "ok" to resp.ok
                )
            }
            "postForm" -> {
                val url = args?.optString(0) ?: ""
                val form = args?.optJSONObject(1)?.let { obj ->
                    val map = mutableMapOf<String, String>()
                    obj.keys().forEach { map[it] = obj.getString(it) }
                    map
                } ?: emptyMap()
                val resp = httpApi.postForm(url, form)
                mapOf(
                    "statusCode" to resp.statusCode,
                    "headers" to resp.headers,
                    "body" to resp.body,
                    "ok" to resp.ok
                )
            }
            "put" -> {
                val url = args?.optString(0) ?: ""
                val body = args?.optString(1) ?: ""
                val ct = args?.optString(2) ?: "application/json; charset=utf-8"
                val headers = args?.optJSONObject(3)?.let { obj ->
                    val map = mutableMapOf<String, String>()
                    obj.keys().forEach { map[it] = obj.getString(it) }
                    map
                }
                val resp = httpApi.put(url, body, ct, headers)
                mapOf("statusCode" to resp.statusCode, "headers" to resp.headers, "body" to resp.body, "ok" to resp.ok)
            }
            "delete" -> {
                val url = args?.optString(0) ?: ""
                val headers = args?.optJSONObject(1)?.let { obj ->
                    val map = mutableMapOf<String, String>()
                    obj.keys().forEach { map[it] = obj.getString(it) }
                    map
                }
                val resp = httpApi.delete(url, headers)
                mapOf("statusCode" to resp.statusCode, "headers" to resp.headers, "body" to resp.body, "ok" to resp.ok)
            }
            "download" -> httpApi.download(
                args?.optString(0) ?: "",
                args?.optString(1) ?: ""
            )
            "upload" -> {
                val url = args?.optString(0) ?: ""
                val path = args?.optString(1) ?: ""
                val fieldName = args?.optString(2) ?: "file"
                val resp = httpApi.upload(url, path, fieldName)
                mapOf("statusCode" to resp.statusCode, "headers" to resp.headers, "body" to resp.body, "ok" to resp.ok)
            }
            "cancelAll" -> { httpApi.cancelAll(); null }
            else -> null
        }
    }

    private fun dispatchMedia(method: String, args: JSONArray?): Any? {
        return when (method) {
            "startRecording" -> mediaApi.startRecording(
                args?.optString(0) ?: "",
                args?.optInt(1) ?: 16000,
                args?.optInt(2) ?: 1,
                args?.optInt(3) ?: 16
            )
            "stopRecording" -> mediaApi.stopRecording()
            "playAudio" -> mediaApi.playAudio(
                args?.optString(0) ?: "",
                (args?.optDouble(1) ?: 1.0).toFloat(),
                args?.optBoolean(2) ?: false
            )
            "stopAudio" -> { mediaApi.stopAudio(args?.optString(0) ?: ""); null }
            "stopAllAudio" -> { mediaApi.stopAllAudio(); null }
            "getDuration" -> mediaApi.getAudioDuration(args?.optString(0) ?: "")
            "playRingtone" -> { mediaApi.playRingtone(args?.optString(0) ?: "notification"); null }
            else -> null
        }
    }

    private fun dispatchFloaty(method: String, args: JSONArray?): Any? {
        return when (method) {
            "show" -> { floatyApi.showFloatyWindow(); null }
            "hide" -> { floatyApi.hideFloatyWindow(); null }
            "close" -> { floatyApi.close(); null }
            "rawWindow" -> floatyApi.rawWindow(
                args?.optString(0) ?: "",
                args?.optInt(1) ?: 100,
                args?.optInt(2) ?: 200,
                args?.optInt(3) ?: ViewGroup.LayoutParams.WRAP_CONTENT,
                args?.optInt(4) ?: ViewGroup.LayoutParams.WRAP_CONTENT,
                (args?.optDouble(5) ?: 14.0).toFloat(),
                args?.optString(6) ?: "#FFFFFF",
                args?.optString(7) ?: "#CC333333",
                (args?.optDouble(8) ?: 8.0).toFloat(),
                args?.optInt(9) ?: 12,
                (args?.optDouble(10) ?: 0.9).toFloat(),
                args?.optBoolean(11, true) ?: true
            )
            "updateRawWindow" -> floatyApi.updateRawWindow(
                args?.optLong(0) ?: 0L,
                args?.optString(1) ?: ""
            )
            "closeRawWindow" -> { floatyApi.closeRawWindow(args?.optLong(0) ?: 0L); null }
            "moveRawWindow" -> {
                floatyApi.moveRawWindow(
                    args?.optLong(0) ?: 0L,
                    args?.optInt(1) ?: 0,
                    args?.optInt(2) ?: 0
                ); null
            }
            else -> null
        }
    }

    private fun dispatchFiles(method: String, args: JSONArray?): Any? {
        return try {
            val path = args?.optString(0) ?: ""
            val content = args?.optString(1) ?: ""
            when (method) {
                "read" -> filesApi.readFile(path)
                "write" -> { filesApi.writeFile(path, content); null }
                "append" -> { filesApi.appendFile(path, content); null }
                "exists" -> filesApi.exists(path)
                "list" -> filesApi.listDir(path)
                "remove" -> filesApi.remove(path)
                "rename" -> filesApi.rename(path, content)
                "copy" -> filesApi.copy(path, args?.optString(1) ?: "")
                "move" -> filesApi.move(path, args?.optString(1) ?: "")
                "size" -> filesApi.getSize(path)
                "isDir" -> filesApi.isDir(path)
                "isFile" -> filesApi.isFile(path)
                "mkdirs" -> filesApi.mkdirs(path)
                "sdcard" -> filesApi.getSdcardPath()
                "extState" -> filesApi.getExtStorageState()
                "canWriteSdcard" -> filesApi.canWriteSdcard()
                "baseDir" -> filesApi.getBaseDir()
                "readBytes" -> {
                    val bytes = filesApi.readFileBytes(path)
                    // 以 base64 返回避免直接传 Binary 在 JS 侧被损坏
                    android.util.Base64.encodeToString(bytes, android.util.Base64.NO_WRAP)
                }
                "writeBytes" -> {
                    val b64 = args?.optString(1) ?: ""
                    val bytes = android.util.Base64.decode(b64, android.util.Base64.DEFAULT)
                    val out = filesApi.resolveFileForWrite(path)
                    out.parentFile?.mkdirs()
                    java.io.FileOutputStream(out).use { it.write(bytes) }
                    null
                }
                else -> null
            }
        } catch (e: Exception) {
            consoleApi.error("files.$method 错误: ${e.message}")
            null
        }
    }

    private fun dispatchEvents(method: String, args: JSONArray?): Any? {
        return when (method) {
            "emit" -> { eventsApi.emit(args?.optString(0) ?: "", args?.opt(1)); null }
            else -> null
        }
    }

    private fun dispatchConsole(method: String, args: JSONArray?): Any? {
        return when (method) {
            "show" -> { consoleApi.show(); null }
            "hide" -> { consoleApi.hide(); null }
            "clear" -> { consoleApi.clear(); LogCollector.clear(); null }
            "rawInput" -> consoleApi.rawInput()
            "setTitle" -> { consoleApi.setTitle(args?.optString(0) ?: ""); null }
            "setSize" -> {
                val w = args?.optInt(0) ?: 0
                val h = args?.optInt(1) ?: 0
                consoleApi.setSize(w, h)
                null
            }
            "setPosition" -> {
                val x = args?.optInt(0) ?: 0
                val y = args?.optInt(1) ?: 0
                consoleApi.setPosition(x, y)
                null
            }
            "getSize" -> consoleApi.getSize()
            "getPosition" -> consoleApi.getPosition()
            else -> null
        }
    }

    // ==================== 脚本执行 ====================

    /**
     * 派发脚本到 Node.js 执行（fire-and-forget，不等待结果）。
     *
     * @param path    脚本路径/标识符
     * @param content 脚本内容；为 null 时从文件系统读取 [path]
     */
    fun executeScript(path: String, content: String? = null) {
        if (content == null) {
            scriptExecutor.execute {
                val code = try {
                    filesApi.readFile(path)
                } catch (e: Exception) {
                    mainHandler.post { consoleApi.error("Script error: ${e.message}") }
                    return@execute
                }
                mainHandler.post { dispatchScript(path, code) }
            }
        } else {
            dispatchScript(path, content)
        }
    }

    /**
     * 派发脚本并挂起等待 Node.js 回传 [scriptResult]。
     *
     * 用于 EditorScreen 等需要确切知道脚本何时执行完毕的调用方。
     *
     * @param path    脚本标识符
     * @param content 脚本内容
     * @return null 表示执行成功；非空字符串为错误信息
     */
    suspend fun executeScriptAndWait(path: String, content: String): String? {
        return suspendCancellableCoroutine { cont ->
            scriptResultCallbacks[path] = { error ->
                if (cont.isActive) cont.resume(error)
            }
            dispatchScript(path, content)
        }
    }

    /**
     * 将一段脚本发送到 Node.js 引擎，不检查就绪状态。
     *
     * [TreaJsNodeEngine.sendToNode] 在 Node 未就绪时会自动将消息缓冲到
     * [TreaJsNodeEngine.pendingMessages]，Node 就绪后由 [TreaJsNodeEngine.onMessageFromNode]
     * 一次性 flush。因此无论何时点击运行按钮，脚本都不会丢失。
     */
    private fun dispatchScript(path: String, code: String) {
        android.util.Log.d("TreaJsRuntime", "dispatchScript: path=$path, codeLen=${code.length}, nodeRunning=${TreaJsNodeEngine.isNodeRunning()}")
        runningScripts.add(path)
        try {
            // 净化代码：移除 \\r (Windows换行), 移除 BOM 头, 移除零宽字符
            val cleanCode = code
                .replace("\r\n", "\n")
                .replace("\r", "\n")
                .replace("\uFEFF", "")
                .replace("\u200B", "")  // 零宽空格
                .replace("\u200C", "")  // 零宽非连接符
                .replace("\u200D", "")  // 零宽连接符
            TreaJsNodeEngine.sendToNode(JSONObject().apply {
                put("action", "execute")
                put("data", JSONObject().apply {
                    put("scriptId", path)
                    put("code", cleanCode)
                })
            }.toString())
        } catch (e: Exception) {
            runningScripts.remove(path)
            scriptResultCallbacks.remove(path)?.invoke(e.message ?: "Failed to send script")
            consoleApi.error("Script dispatch failed: ${e.message}")
        }
    }

    fun stopScript(path: String) {
        try {
            TreaJsNodeEngine.sendToNode(JSONObject().apply {
                put("action", "stop")
                put("data", JSONObject().apply { put("scriptId", path) })
            }.toString())
        } catch (_: Exception) {}
        runningScripts.remove(path)
        scriptResultCallbacks.remove(path)?.invoke("Script was stopped")
    }

    fun stopAllScripts() {
        try {
            TreaJsNodeEngine.sendToNode(JSONObject().apply {
                put("action", "stopAll")
                put("data", JSONObject())
            }.toString())
        } catch (_: Exception) {}
        runningScripts.clear()
        scriptResultCallbacks.values.forEach { it.invoke("All scripts stopped") }
        scriptResultCallbacks.clear()
    }

    fun destroy() {
        stopAllScripts()
        if (::consoleApi.isInitialized) {
            try { consoleApi.destroy() } catch (_: Exception) {}
        }
        if (::floatyApi.isInitialized) {
            try { floatyApi.close() } catch (_: Exception) {}
        }
        if (::imagesApi.isInitialized) {
            try { imagesApi.releaseAll() } catch (_: Exception) {}
        }
        if (::modelsApi.isInitialized) {
            try {
                modelsApi.listModels().forEach { modelsApi.unloadModel(it.id) }
            } catch (_: Exception) {}
        }
        if (::shellApi.isInitialized) {
            try { shellApi.recycleAllSessions() } catch (_: Exception) {}
        }
        if (::timersApi.isInitialized) {
            try { timersApi.clearAll() } catch (_: Exception) {}
        }
        if (::threadsApi.isInitialized) {
            try { threadsApi.stopAll() } catch (_: Exception) {}
        }
        if (::enginesApi.isInitialized) {
            try { enginesApi.destroy() } catch (_: Exception) {}
        }
        if (::sensorsApi.isInitialized) {
            try { sensorsApi.destroy() } catch (_: Exception) {}
        }
        if (::httpApi.isInitialized) {
            try { httpApi.cancelAll() } catch (_: Exception) {}
        }
        if (::mediaApi.isInitialized) {
            try { mediaApi.destroy() } catch (_: Exception) {}
        }
        try { ScreenCaptureHelper.destroy() } catch (_: Exception) {}
        TreaJsNodeEngine.stop()
        scriptExecutor.shutdownNow()
        blockingExecutor.shutdownNow()
        runningScripts.clear()
    }

    /**
     * 内存修剪 - 释放可回收的非关键缓存
     */
    fun trimMemory() {
        if (::imagesApi.isInitialized) {
            try { imagesApi.releaseAll() } catch (_: Exception) {}
        }
        runningScripts.clear()
        TreaJsNodeEngine.dropPendingMessages()
    }

    // ==================== 图色 / 模型 ====================

    /**
     * 图色 API 派发 - 由外层 handleApiCall 路由到 blockingExecutor，
     * 这里直接执行即可
     */
    private fun dispatchImages(method: String, args: JSONArray?): Any? {
        return try {
            when (method) {
                "read" -> {
                    val p = args?.optString(0) ?: ""
                    // read 返回 Bitmap，序列化为 base64 路径（避免 Node 端处理 Android Bitmap）
                    val bmp = imagesApi.read(p)
                    if (bmp == null) null else mapOf(
                        "path" to p,
                        "width" to bmp.width,
                        "height" to bmp.height,
                        "base64" to (imagesApi.toBase64(bmp, "png", 80) ?: "")
                    )
                }
                "release" -> { imagesApi.release(args?.optString(0) ?: ""); null }
                "releaseAll" -> { imagesApi.releaseAll(); null }
                "captureScreen" -> {
                    val p = args?.optString(0, null)?.takeIf { !it.isNullOrBlank() }
                    val saved = imagesApi.captureScreen(p)
                    if (saved == null) null else mapOf(
                        "path" to saved,
                        "width" to deviceApi.getScreenWidth(),
                        "height" to deviceApi.getScreenHeight()
                    )
                }
                "captureScreenBase64" -> {
                    val fmt = args?.optString(1, "png") ?: "png"
                    val q = args?.optInt(2, 80) ?: 80
                    val p = imagesApi.captureScreen(null) ?: return null
                    val bmp = imagesApi.read(p) ?: return null
                    imagesApi.toBase64(bmp, fmt, q)
                }
                "pixel" -> {
                    val p = args?.optString(0) ?: ""
                    val x = args?.optInt(1) ?: 0
                    val y = args?.optInt(2) ?: 0
                    val bmp = imagesApi.read(p) ?: return null
                    imagesApi.pixel(bmp, x, y)
                }
                "clip" -> {
                    val p = args?.optString(0) ?: ""
                    val x = args?.optInt(1) ?: 0
                    val y = args?.optInt(2) ?: 0
                    val w = args?.optInt(3) ?: 0
                    val h = args?.optInt(4) ?: 0
                    val bmp = imagesApi.read(p) ?: return null
                    val out = imagesApi.clip(bmp, x, y, w, h) ?: return null
                    mapOf(
                        "width" to out.width, "height" to out.height,
                        "base64" to (imagesApi.toBase64(out, "png", 80) ?: "")
                    )
                }
                "findColor" -> {
                    val p = args?.optString(0) ?: ""
                    val color = args?.optString(1) ?: ""
                    val thr = args?.optInt(2, 4) ?: 4
                    val bmp = imagesApi.read(p) ?: return null
                    val pt = imagesApi.findColor(bmp, color, thr)
                    pt?.let { mapOf("x" to it.x, "y" to it.y) }
                }
                "findColorInRegion" -> {
                    val p = args?.optString(0) ?: ""
                    val color = args?.optString(1) ?: ""
                    val x = args?.optInt(2) ?: 0
                    val y = args?.optInt(3) ?: 0
                    val w = args?.optInt(4) ?: 0
                    val h = args?.optInt(5) ?: 0
                    val thr = args?.optInt(6, 4) ?: 4
                    val bmp = imagesApi.read(p) ?: return null
                    val pt = imagesApi.findColorInRegion(bmp, color, x, y, w, h, thr)
                    pt?.let { mapOf("x" to it.x, "y" to it.y) }
                }
                "findColorEquals" -> {
                    val p = args?.optString(0) ?: ""
                    val color = args?.optString(1) ?: ""
                    val x = args?.optInt(2) ?: 0
                    val y = args?.optInt(3) ?: 0
                    val w = args?.optInt(4) ?: 0
                    val h = args?.optInt(5) ?: 0
                    val bmp = imagesApi.read(p) ?: return null
                    val pt = imagesApi.findColorEquals(bmp, color, x, y, w, h)
                    pt?.let { mapOf("x" to it.x, "y" to it.y) }
                }
                "findAllPointsForColor" -> {
                    val p = args?.optString(0) ?: ""
                    val color = args?.optString(1) ?: ""
                    val thr = args?.optInt(2, 4) ?: 4
                    val x = args?.optInt(3, 0) ?: 0
                    val y = args?.optInt(4, 0) ?: 0
                    val w = args?.optInt(5, -1) ?: -1
                    val h = args?.optInt(6, -1) ?: -1
                    val bmp = imagesApi.read(p) ?: return null
                    imagesApi.findAllPointsForColor(bmp, color, thr, x, y, w, h)
                        .map { mapOf("x" to it.x, "y" to it.y) }
                }
                "findMultiColors" -> {
                    val p = args?.optString(0) ?: ""
                    val first = args?.optString(1) ?: ""
                    val arr = args?.optJSONArray(2)
                    val thr = args?.optInt(3, 4) ?: 4
                    val x = args?.optInt(4, 0) ?: 0
                    val y = args?.optInt(5, 0) ?: 0
                    val w = args?.optInt(6, -1) ?: -1
                    val h = args?.optInt(7, -1) ?: -1
                    val points = mutableListOf<Triple<Int, Int, String>>()
                    if (arr != null) {
                        for (i in 0 until arr.length()) {
                            val sub = arr.optJSONArray(i) ?: continue
                            val dx = sub.optInt(0)
                            val dy = sub.optInt(1)
                            val c = sub.optString(2)
                            points.add(Triple(dx, dy, c))
                        }
                    }
                    val bmp = imagesApi.read(p) ?: return null
                    val pt = imagesApi.findMultiColors(bmp, first, points, thr, x, y, w, h)
                    pt?.let { mapOf("x" to it.x, "y" to it.y) }
                }
                "findImage" -> {
                    val imgPath = args?.optString(0) ?: ""
                    val tplPath = args?.optString(1) ?: ""
                    val thr = args?.optDouble(2, 0.9) ?: 0.9
                    val region = args?.optJSONArray(3)
                    val reg = if (region != null && region.length() >= 4)
                        intArrayOf(region.optInt(0), region.optInt(1), region.optInt(2), region.optInt(3))
                    else null
                    val img = imagesApi.read(imgPath) ?: return null
                    val tpl = imagesApi.read(tplPath) ?: return null
                    val pt = imagesApi.findImage(img, tpl, thr, reg)
                    pt?.let { mapOf("x" to it.x, "y" to it.y) }
                }
                "findImageInRegion" -> {
                    val imgPath = args?.optString(0) ?: ""
                    val tplPath = args?.optString(1) ?: ""
                    val x = args?.optInt(2) ?: 0
                    val y = args?.optInt(3) ?: 0
                    val w = args?.optInt(4) ?: 0
                    val h = args?.optInt(5) ?: 0
                    val thr = args?.optDouble(6, 0.9) ?: 0.9
                    val img = imagesApi.read(imgPath) ?: return null
                    val tpl = imagesApi.read(tplPath) ?: return null
                    val pt = imagesApi.findImageInRegion(img, tpl, x, y, w, h, thr)
                    pt?.let { mapOf("x" to it.x, "y" to it.y) }
                }
                "save" -> {
                    val p = args?.optString(0) ?: ""
                    val out = args?.optString(1) ?: ""
                    val fmt = args?.optString(2, "png") ?: "png"
                    val q = args?.optInt(3, 100) ?: 100
                    val bmp = imagesApi.read(p) ?: return null
                    imagesApi.save(bmp, out, fmt, q)
                }
                "toBase64" -> {
                    val p = args?.optString(0) ?: ""
                    val fmt = args?.optString(1, "png") ?: "png"
                    val q = args?.optInt(2, 100) ?: 100
                    val bmp = imagesApi.read(p) ?: return null
                    imagesApi.toBase64(bmp, fmt, q)
                }
                "parseColor" -> TreaJsImagesModule.parseColorInternalStatic(args?.optString(0) ?: "")
                "isSimilar" -> {
                    val c1 = args?.optInt(0) ?: 0
                    val c2 = args?.optInt(1) ?: 0
                    val thr = args?.optInt(2, 4) ?: 4
                    val algo = args?.optString(3, "diff") ?: "diff"
                    imagesApi.isSimilar(c1, c2, thr, algo)
                }
                "colorToHex" -> imagesApi.colorToHex(args?.optInt(0) ?: 0)
                "colorRed" -> imagesApi.colorRed(args?.optInt(0) ?: 0)
                "colorGreen" -> imagesApi.colorGreen(args?.optInt(0) ?: 0)
                "colorBlue" -> imagesApi.colorBlue(args?.optInt(0) ?: 0)
                else -> {
                    consoleApi.warn("未实现的 images.$method")
                    null
                }
            }
        } catch (e: Exception) {
            consoleApi.error("images.$method 错误: ${e.message}")
            null
        }
    }

    private fun dispatchModels(method: String, args: JSONArray?): Any? {
        return try {
            when (method) {
                "loadModel" -> {
                    val id = args?.optString(0) ?: ""
                    val path = args?.optString(1) ?: ""
                    val cfgJson = args?.optJSONObject(2)
                    val cfg = if (cfgJson != null) {
                        val map = mutableMapOf<String, Any?>()
                        val keys = cfgJson.keys()
                        while (keys.hasNext()) {
                            val k = keys.next()
                            map[k] = cfgJson.get(k)
                        }
                        map
                    } else emptyMap()
                    val info = modelsApi.loadModel(id, path, cfg) ?: return null
                    modelInfoToMap(info)
                }
                "unloadModel" -> modelsApi.unloadModel(args?.optString(0) ?: "")
                "listModels" -> modelsApi.listModels().map { modelInfoToMap(it) }
                "getModel" -> {
                    val info = modelsApi.getModel(args?.optString(0) ?: "") ?: return null
                    modelInfoToMap(info)
                }
                "listBackends" -> modelsApi.listBackends()
                "detect" -> {
                    val id = args?.optString(0) ?: ""
                    val imgPath = args?.optString(1) ?: ""
                    val thr = args?.optDouble(2, 0.5)?.toFloat() ?: 0.5f
                    val region = args?.optJSONArray(3)
                    val reg = if (region != null && region.length() >= 4)
                        intArrayOf(region.optInt(0), region.optInt(1), region.optInt(2), region.optInt(3))
                    else null
                    val bmp = imagesApi.read(imgPath) ?: return emptyList<Map<String, Any>>()
                    modelsApi.detect(id, bmp, thr, reg)
                }
                "ocr" -> {
                    val id = args?.optString(0) ?: ""
                    val imgPath = args?.optString(1) ?: ""
                    val bmp = imagesApi.read(imgPath) ?: return emptyList<Map<String, Any>>()
                    modelsApi.ocr(id, bmp)
                }
                "classify" -> {
                    val id = args?.optString(0) ?: ""
                    val imgPath = args?.optString(1) ?: ""
                    val bmp = imagesApi.read(imgPath) ?: return emptyList<Map<String, Any>>()
                    modelsApi.classify(id, bmp).map { mapOf("label" to it.first, "confidence" to it.second) }
                }
                else -> {
                    consoleApi.warn("未实现的 models.$method")
                    null
                }
            }
        } catch (e: Exception) {
            consoleApi.error("models.$method 错误: ${e.message}")
            null
        }
    }

    // ==================== 节点工具方法 ====================

    /** 将 AccessibilityNodeInfo 转为 Map */
    private fun nodeInfoToMap(node: android.view.accessibility.AccessibilityNodeInfo): Map<String, Any?> {
        val bounds = android.graphics.Rect()
        node.getBoundsInScreen(bounds)
        return mapOf(
            "text" to (node.text?.toString() ?: ""),
            "desc" to (node.contentDescription?.toString() ?: ""),
            "className" to (node.className?.toString() ?: ""),
            "packageName" to (node.packageName?.toString() ?: ""),
            "viewId" to (node.viewIdResourceName ?: ""),
            "isClickable" to node.isClickable,
            "isLongClickable" to node.isLongClickable,
            "isEnabled" to node.isEnabled,
            "isCheckable" to node.isCheckable,
            "isChecked" to node.isChecked,
            "isFocusable" to node.isFocusable,
            "isFocused" to node.isFocused,
            "isScrollable" to node.isScrollable,
            "isPassword" to node.isPassword,
            "isSelected" to node.isSelected,
            "isVisibleToUser" to node.isVisibleToUser,
            "bounds" to mapOf("left" to bounds.left, "top" to bounds.top, "right" to bounds.right, "bottom" to bounds.bottom),
            "childCount" to node.childCount
        )
    }

    /** 从 JSONArray 构建 UiSelector（位置0-13为过滤条件, 14为action） */
    private fun buildSelectorFromArgs(args: org.json.JSONArray?): com.autotreajs.cxx.service.UiSelector {
        val sel = com.autotreajs.cxx.service.UiSelector()
        if (args == null) return sel

        // 位置 0: 文本 (string)  / 位置 1: 文本匹配模式 (0=contains,1=equals,2=startsWith,3=endsWith,4=matches)
        if (args.length() > 0 && !args.isNull(0)) {
            val text = args.optString(0, "")
            val mode = args.optInt(1, 0)
            if (text.isNotEmpty()) when (mode) {
                1 -> sel.text(text)
                2 -> sel.textStartsWith(text)
                3 -> sel.textEndsWith(text)
                4 -> sel.textMatches(text)
                else -> sel.textContains(text)
            }
        }
        // 位置 2: 描述 / 位置 3: 描述匹配模式
        if (args.length() > 2 && !args.isNull(2)) {
            val desc = args.optString(2, "")
            val mode = args.optInt(3, 0)
            if (desc.isNotEmpty()) when (mode) {
                1 -> sel.desc(desc)
                2 -> sel.descStartsWith(desc)
                3 -> sel.descEndsWith(desc)
                4 -> sel.descMatches(desc)
                else -> sel.descContains(desc)
            }
        }
        // 位置 4: id / 位置 5: id匹配模式
        if (args.length() > 4 && !args.isNull(4)) {
            val id = args.optString(4, "")
            val mode = args.optInt(5, 0)
            if (id.isNotEmpty()) when (mode) {
                1 -> sel.id(id)
                2 -> sel.idStartsWith(id)
                3 -> sel.idEndsWith(id)
                4 -> sel.idMatches(id)
                else -> sel.idContains(id)
            }
        }
        // 位置 6: className / 位置 7: className匹配模式
        if (args.length() > 6 && !args.isNull(6)) {
            val cn = args.optString(6, "")
            val mode = args.optInt(7, 0)
            if (cn.isNotEmpty()) when (mode) {
                1 -> sel.className(cn)
                2 -> sel.classNameStartsWith(cn)
                3 -> sel.classNameEndsWith(cn)
                4 -> sel.classNameMatches(cn)
                else -> sel.classNameContains(cn)
            }
        }
        // 位置 8: packageName / 位置 9: packageName匹配模式(仅0=equals,1=contains)
        if (args.length() > 8 && !args.isNull(8)) {
            val pkg = args.optString(8, "")
            val mode = args.optInt(9, 0)
            if (pkg.isNotEmpty()) {
                if (mode == 1) sel.packageNameContains(pkg) else sel.packageName(pkg)
            }
        }
        // 位置 10: clickable (0=不限, 1=true, 2=false)
        if (args.length() > 10) when (args.optInt(10, 0)) {
            1 -> sel.clickable(true)
            2 -> sel.clickable(false)
        }
        // 位置 11: enabled
        if (args.length() > 11) when (args.optInt(11, 0)) {
            1 -> sel.enabled(true)
            2 -> sel.enabled(false)
        }
        // 位置 12: scrollable
        if (args.length() > 12) when (args.optInt(12, 0)) {
            1 -> sel.scrollable(true)
            2 -> sel.scrollable(false)
        }
        // 位置 13: depthMin
        if (args.length() > 13 && !args.isNull(13)) {
            sel.depth(args.optInt(13, 0))
        }
        return sel
    }

    companion object {

        /**
         * 将 ModelInfo 转为 Map 便于 JSONObject 序列化。
         * 若结构有调整请保持 JS 端 models.get() 的字段一致。
         */
        private fun modelInfoToMap(info: TreaJsModelsModule.ModelInfo): Map<String, Any?> {
            return mapOf(
                "id" to info.id,
                "type" to info.type.name,
                "task" to info.task.name,
                "path" to info.path,
                "inputSize" to info.inputSize,
                "classes" to info.classes,
                "loadedAt" to info.loadedAt
            )
        }
    }
}

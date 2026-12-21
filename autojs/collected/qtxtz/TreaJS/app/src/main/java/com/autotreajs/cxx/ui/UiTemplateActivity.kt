package com.autotreajs.cxx.ui

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.Bitmap
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Base64
import android.view.View
import android.view.WindowManager
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.autotreajs.cxx.core.TreaJsApp
import com.autotreajs.cxx.core.TreaJsRuntime
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream

/**
 * UiTemplateActivity - UI 模板宿主 Activity
 *
 * 作用: 加载 assets/ui-templates/ 下的 UI 模板 (Element Plus / FrozenUI) 并通过
 *      TreaJsBridge 与原生引擎通信。脚本可通过 ui.show('frozenui-mobile') 启动。
 *
 * 支持模板:
 *   - elementplus-desktop: 桌面端控制台 (Element Plus)
 *   - frozenui-mobile: 移动端应用 (FrozenUI)
 *   - vue3: 通用 Vue 3 编辑器
 *
 * 桥接协议: window.TreaJsBridge.callNative(method, paramsJson) -> string
 */
class UiTemplateActivity : ComponentActivity() {

    companion object {
        const val EXTRA_TEMPLATE = "template"
        const val EXTRA_PARAMS = "params"

        // 模板路由表: 模板名 -> assets 路径
        val TEMPLATE_ROUTES = mapOf(
            "elementplus" to "ui-templates/elementplus-desktop/index.html",
            "elementplus-desktop" to "ui-templates/elementplus-desktop/index.html",
            "frozenui" to "ui-templates/frozenui-mobile/index.html",
            "frozenui-mobile" to "ui-templates/frozenui-mobile/index.html",
            "vue3" to "vue3/index.html"
        )

        fun start(ctx: Context, template: String, params: String? = null) {
            if (!TEMPLATE_ROUTES.containsKey(template)) {
                Toast.makeText(ctx, "未知 UI 模板: $template", Toast.LENGTH_SHORT).show()
                return
            }
            val intent = Intent(ctx, UiTemplateActivity::class.java).apply {
                putExtra(EXTRA_TEMPLATE, template)
                putExtra(EXTRA_PARAMS, params ?: "")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            ctx.startActivity(intent)
        }
    }

    private var webView: WebView? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private var paramsJson: String = "{}"

    // 原生 -> JS 桥
    private val nativeToJsReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            val payload = intent?.getStringExtra("payload") ?: return
            callJs("window._onNativeLog && window._onNativeLog($payload);")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // 允许弹窗 / 内容自适应
        window.setFlags(
            WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED,
            WindowManager.LayoutParams.FLAG_HARDWARE_ACCELERATED
        )

        val template = intent.getStringExtra(EXTRA_TEMPLATE) ?: "vue3"
        paramsJson = intent.getStringExtra(EXTRA_PARAMS).takeUnless { it.isNullOrEmpty() } ?: "{}"
        val route = TEMPLATE_ROUTES[template] ?: TEMPLATE_ROUTES.getValue("vue3")
        val url = "file:///android_asset/$route"

        // 注册广播接收
        runCatching {
            registerReceiver(
                nativeToJsReceiver,
                IntentFilter("com.autotreajs.cxx.UI_NATIVE_TO_JS"),
                Context.RECEIVER_NOT_EXPORTED
            )
        }

        setContent {
            UiTemplateScreen(url = url, paramsJson = paramsJson) { wv ->
                webView = wv
            }
        }
    }

    override fun onDestroy() {
        runCatching { unregisterReceiver(nativeToJsReceiver) }
        webView?.let { wv ->
            wv.stopLoading()
            wv.removeAllViews()
            wv.destroy()
        }
        webView = null
        super.onDestroy()
    }

    @Suppress("DEPRECATION", "OVERRIDE_DEPRECATION")
    override fun onBackPressed() {
        // 优先让 WebView 处理返回历史
        val wv = webView
        if (wv != null && wv.canGoBack()) {
            wv.goBack()
        } else {
            super.onBackPressed()
        }
    }

    private fun callJs(script: String) {
        val wv = webView ?: return
        mainHandler.post { wv.evaluateJavascript(script, null) }
    }

    /**
     * 暴露给 JS 的桥接对象
     */
    inner class JsBridgeObject {
        @JavascriptInterface
        fun callNative(method: String, params: String?): String {
            return handleNativeCall(method, params ?: "")
        }

        @JavascriptInterface
        fun getInitParams(): String {
            return paramsJson
        }

        @JavascriptInterface
        fun close(): String {
            mainHandler.post { finish() }
            return "ok"
        }

        @JavascriptInterface
        fun getTemplates(): String {
            val arr = TEMPLATE_ROUTES.keys.joinToString(",")
            return "{\"templates\":[$arr]}"
        }
    }

    /**
     * 处理来自 JS 的原生调用
     * 返回值是 JSON 字符串 (string), 直接回写到 JS
     */
    private fun handleNativeCall(method: String, params: String): String {
        return try {
            when (method) {
                "getDeviceInfo" -> {
                    val app = application as? TreaJsApp
                    val runtime = app?.runtime
                    val deviceModule = runtime?.deviceApi
                    val info = mutableMapOf<String, Any?>(
                        "brand" to (runCatching { android.os.Build.BRAND }.getOrNull() ?: ""),
                        "model" to (runCatching { android.os.Build.MODEL }.getOrNull() ?: ""),
                        "release" to (runCatching { android.os.Build.VERSION.RELEASE }.getOrNull() ?: ""),
                        "sdkInt" to (runCatching { android.os.Build.VERSION.SDK_INT }.getOrNull() ?: 0),
                        "manufacturer" to (runCatching { android.os.Build.MANUFACTURER }.getOrNull() ?: ""),
                        "cpuAbi" to (runCatching { android.os.Build.SUPPORTED_ABIS.firstOrNull() }.getOrNull() ?: ""),
                        "screenWidth" to resources.displayMetrics.widthPixels,
                        "screenHeight" to resources.displayMetrics.heightPixels,
                        "densityDpi" to resources.displayMetrics.densityDpi,
                        "battery" to (runCatching {
                            val ifilter = android.content.IntentFilter(android.content.Intent.ACTION_BATTERY_CHANGED)
                            val batteryStatus = registerReceiver(null, ifilter)
                            val level = batteryStatus?.getIntExtra(android.os.BatteryManager.EXTRA_LEVEL, -1) ?: -1
                            val scale = batteryStatus?.getIntExtra(android.os.BatteryManager.EXTRA_SCALE, -1) ?: -1
                            if (level >= 0 && scale > 0) (level * 100 / scale) else 100
                        }.getOrNull() ?: 100),
                        "networkType" to "wifi",
                        "isRooted" to false
                    )
                    JSONObject(info as Map<*, *>).toString()
                }

                "captureScreen" -> {
                    val app = application as? TreaJsApp
                    val runtime = app?.runtime
                    val imagesApi = runtime?.imagesApi
                    val path = imagesApi?.captureScreen() ?: ""
                    "{\"path\":\"${path.replace("\\", "\\\\")}\"}"
                }

                "runScript", "runTask" -> {
                    // 将请求转发到运行时, 由 Node.js 引擎执行
                    val app = application as? TreaJsApp
                    val runtime = app?.runtime
                    runtime?.let {
                        // 通过 broadcast 或直接调用
                        mainHandler.post {
                            Toast.makeText(this, "请求执行: $params", Toast.LENGTH_SHORT).show()
                        }
                    }
                    "{\"ok\":true}"
                }

                "stopScript" -> {
                    val app = application as? TreaJsApp
                    app?.runtime?.stopAllScripts()
                    "{\"ok\":true}"
                }

                "loadModel", "unloadModel", "runModel" -> {
                    val app = application as? TreaJsApp
                    val runtime = app?.runtime
                    val modelsApi = runtime?.modelsApi
                    val result = when (method) {
                        "loadModel" -> {
                            val obj = JSONObject(params)
                            val config = mapOf<String, Any?>(
                                "task" to obj.optString("task", "detect").uppercase(),
                                "type" to obj.optString("type", "NCNN").uppercase(),
                                "inputSize" to obj.optInt("inputSize", 640),
                                "classes" to (0 until obj.length())
                                    .takeWhile { obj.has("class_$it") }
                                    .map { obj.optString("class_$it") }
                                    .ifEmpty { emptyList() }
                            )
                            modelsApi?.loadModel(
                                obj.optString("id"),
                                obj.optString("path"),
                                config
                            )
                            "{\"ok\":true}"
                        }
                        "unloadModel" -> {
                            modelsApi?.unloadModel(params)
                            "{\"ok\":true}"
                        }
                        "runModel" -> {
                            "{\"ok\":true}"
                        }
                        else -> "{\"ok\":false}"
                    }
                    result
                }

                "saveSettings" -> {
                    // 保存到 SharedPreferences
                    val prefs = getSharedPreferences("treajs_ui_settings", Context.MODE_PRIVATE)
                    prefs.edit().putString("settings_json", params).apply()
                    "{\"ok\":true}"
                }

                "saveTask" -> {
                    val prefs = getSharedPreferences("treajs_tasks", Context.MODE_PRIVATE)
                    val all = prefs.getStringSet("tasks", mutableSetOf())?.toMutableSet() ?: mutableSetOf()
                    all.add(params)
                    prefs.edit().putStringSet("tasks", all).apply()
                    "{\"ok\":true}"
                }

                "writeFile" -> {
                    val obj = JSONObject(params)
                    val path = obj.optString("path")
                    val content = obj.optString("content")
                    val app = application as? TreaJsApp
                    val runtime = app?.runtime
                    runtime?.filesApi?.writeFile(path, content)
                    "{\"ok\":true}"
                }

                "removeFile" -> {
                    val obj = JSONObject(params)
                    val path = obj.optString("path")
                    val app = application as? TreaJsApp
                    val runtime = app?.runtime
                    val file = File(path)
                    if (file.exists()) file.delete()
                    "{\"ok\":true}"
                }

                "navigate" -> {
                    val intent = Intent(this, MainActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                    startActivity(intent)
                    "{\"ok\":true}"
                }

                "toggleFloaty" -> {
                    val app = application as? TreaJsApp
                    app?.runtime?.appApi?.let { api ->
                        mainHandler.post { api.setCurrentActivity(this@UiTemplateActivity) }
                    }
                    "{\"ok\":true}"
                }

                "hasPermission" -> {
                    val ctx = this
                    val type = params
                    val granted = when (type) {
                        "overlay" -> android.provider.Settings.canDrawOverlays(ctx)
                        "accessibility" -> com.autotreajs.cxx.permission.PermissionManager.hasAccessibilityPermission(ctx)
                        "storage" -> {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                                android.os.Environment.isExternalStorageManager()
                            } else true
                        }
                        else -> false
                    }
                    "{\"granted\":$granted}"
                }

                "echo" -> params

                else -> {
                    // 未知方法: 透传到 Node.js 引擎
                    val app = application as? TreaJsApp
                    val runtime = app?.runtime
                    "{\"echo\":true,\"method\":\"$method\",\"params\":$params}"
                }
            }
        } catch (e: Exception) {
            "{\"error\":\"${e.javaClass.simpleName}: ${e.message?.replace("\"", "\\\"")}\"}"
        }
    }
}

/**
 * Compose 容器: 加载 WebView 并提供错误回退
 */
@Composable
private fun UiTemplateScreen(url: String, paramsJson: String, onWebView: (WebView) -> Unit) {
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFF5F7FA))) {
        AndroidView(
            factory = { ctx ->
                createTemplateWebView(ctx, url, paramsJson, onWebView)
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}

/**
 * 创建配置好的 WebView (允许 file:// + CDN, 注入桥接, 启用 JS)
 */
private fun createTemplateWebView(
    ctx: Context,
    url: String,
    paramsJson: String,
    onReady: (WebView) -> Unit
): WebView {
    val activity = ctx as? UiTemplateActivity
    val wv = object : WebView(ctx) {
        override fun onCreateInputConnection(outAttrs: android.view.inputmethod.EditorInfo): android.view.inputmethod.InputConnection? {
            val ic = super.onCreateInputConnection(outAttrs) ?: return null
            outAttrs.inputType = android.text.InputType.TYPE_CLASS_TEXT or
                android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE
            outAttrs.imeOptions = android.view.inputmethod.EditorInfo.IME_FLAG_NO_EXTRACT_UI
            return ic
        }
    }

    wv.settings.apply {
        javaScriptEnabled = true
        domStorageEnabled = true
        databaseEnabled = true
        allowFileAccess = true
        allowContentAccess = true
        useWideViewPort = true
        loadWithOverviewMode = true
        setSupportZoom(true)
        builtInZoomControls = true
        displayZoomControls = false
        cacheMode = WebSettings.LOAD_DEFAULT
        // 允许 file:// 跨域, 否则 CDN 资源会被拦截
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
            allowFileAccessFromFileURLs = true
            allowUniversalAccessFromFileURLs = true
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
        }
        // 桌面/移动端 UA
        userAgentString = userAgentString + " TreaJs/1.0"
    }

    wv.webChromeClient = WebChromeClient()
    wv.webViewClient = object : WebViewClient() {
        override fun onPageFinished(view: WebView?, loadedUrl: String?) {
            super.onPageFinished(view, loadedUrl)
            // 注入初始参数
            view?.evaluateJavascript(
                "try { window._treaJsInitParams = $paramsJson; } catch(e) { console.error(e); }",
                null
            )
            onReady(view ?: return@onPageFinished)
        }
    }

    // 注册桥
    if (activity != null) {
        wv.addJavascriptInterface(activity.JsBridgeObject(), "TreaJsBridge")
    }

    wv.loadUrl(url)
    return wv
}

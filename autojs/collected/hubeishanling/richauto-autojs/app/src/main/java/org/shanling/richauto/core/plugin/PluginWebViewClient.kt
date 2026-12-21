package org.shanling.richauto.core.plugin

import android.content.Context
import android.util.Log
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebViewClient
import org.shanling.richauto.engine.module.ScriptRegistry
import java.io.ByteArrayInputStream

/**
 * 插件WebView客户端
 * 拦截资源请求，从脚本注册器中加载资源
 * 支持加密插件（EncryptedScriptRegistry）和开发模式（FileSystemScriptRegistry）
 */
class PluginWebViewClient(
    private val registry: ScriptRegistry,
    private val baseDir: String = "",
    private val context: Context? = null
) : WebViewClient() {

    private val TAG = "PluginWebViewClient"

    /**
     * 拦截 loadUrl 调用，支持 XML url 属性
     * 如果是 file:// 协议的本地文件，尝试从加密数据中加载
     */
    @Deprecated("Use shouldOverrideUrlLoading(WebView, WebResourceRequest) instead")
    override fun shouldOverrideUrlLoading(view: android.webkit.WebView?, url: String?): Boolean {
        if (url == null) return false
        
        Log.d(TAG, "拦截 loadUrl: $url")
        
        // 如果是 file:// 协议的本地文件，尝试从加密数据中加载
        if (url.startsWith("file://")) {
            val filePath = extractFilePath(url)
            Log.d(TAG, "尝试从加密数据加载: $filePath")
            
            // 检查文件是否存在于加密数据中
            if (registry.hasFile(filePath)) {
                Log.d(TAG, "文件存在于加密数据中，转换为 memory:// 加载")
                
                // 从加密数据中读取 HTML 内容
                val htmlContent = registry.getDecryptedScript(filePath)
                if (htmlContent != null) {
                    // 提取目录路径作为 baseURL
                    val baseUrl = if (filePath.contains("/")) {
                        val dir = filePath.substringBeforeLast("/")
                        "memory://$dir/"
                    } else {
                        "memory://"
                    }
                    
                    Log.d(TAG, "使用 baseURL: $baseUrl")
                    
                    // 使用 loadDataWithBaseURL 加载
                    view?.loadDataWithBaseURL(
                        baseUrl,
                        htmlContent,
                        "text/html",
                        "UTF-8",
                        null
                    )
                    return true // 已处理，不再继续
                }
            }
            
            Log.w(TAG, "文件不在加密数据中，使用默认处理: $filePath")
        }
        
        return false
    }
    
    override fun shouldOverrideUrlLoading(
        view: android.webkit.WebView?,
        request: WebResourceRequest?
    ): Boolean {
        return shouldOverrideUrlLoading(view, request?.url?.toString())
    }

    override fun shouldInterceptRequest(
        view: android.webkit.WebView?,
        request: WebResourceRequest?
    ): WebResourceResponse? {
        val url = request?.url?.toString() ?: return null
        
        Log.d(TAG, "拦截资源请求: $url")
        
        // 处理 richauto:// 协议（加载 SDK 文件）
        if (url.startsWith("richauto://")) {
            Log.d(TAG, "加载-拦截资源请求: $url")
            return loadAutojsResource(url)
        }
        
        // 只拦截本地资源（memory://或相对路径）
        if (!shouldInterceptUrl(url)) {
            Log.d(TAG, "不拦截外部资源: $url")
            return super.shouldInterceptRequest(view, request)
        }
        
        // 提取文件路径
        val filePath = extractFilePath(url)
        Log.d(TAG, "提取文件路径: $filePath")
        
        // 从注册器获取解密的内容
        return loadResourceFromRegistry(filePath)
    }

    /**
     * 加载 richauto:// 协议资源（SDK文件）
     */
    private fun loadAutojsResource(url: String): WebResourceResponse? {
        try {
            // 映射 richauto:// URL 到 assets 路径
            val assetPath = when {
                url.contains("/sdk/v1.js") -> "web/dist/autojs.sdk.v1.js"
                url.contains("/events.js") || url.contains("/events.min.js") -> "web/dist/events.min@3.3.0.js"
                else -> {
                    Log.w(TAG, "未知的 richauto:// 资源: $url")
                    return null
                }
            }
            
            // 尝试获取 Context
            val ctx = context ?: registry.getContext() ?: run {
                // 尝试通过反射获取 Application context
                try {
                    val activityThreadClass = Class.forName("android.app.ActivityThread")
                    val currentApplicationMethod = activityThreadClass.getMethod("currentApplication")
                    currentApplicationMethod.invoke(null) as? Context
                } catch (e: Exception) {
                    Log.e(TAG, "无法通过反射获取 Context", e)
                    null
                }
            }
            
            if (ctx == null) {
                Log.e(TAG, "无法获取 Context，无法加载 assets 资源")
                return null
            }
            
            val inputStream = ctx.assets.open(assetPath)
            Log.d(TAG, "加载 richauto:// 资源成功: $url -> $assetPath")
            
            return WebResourceResponse(
                "application/javascript",
                "UTF-8",
                inputStream
            )
        } catch (e: Exception) {
            Log.e(TAG, "加载 richauto:// 资源失败: $url", e)
            return null
        }
    }

    /**
     * 判断是否应该拦截此URL
     */
    private fun shouldInterceptUrl(url: String): Boolean {
        return when {
            url.startsWith("memory://") -> true
            url.startsWith("file://") -> true
            url.startsWith("richauto://") -> true
            url.startsWith("http://") -> false
            url.startsWith("https://") -> false
            url.startsWith("data:") -> false
            else -> true // 相对路径
        }
    }

    /**
     * 从URL提取文件路径
     */
    private fun extractFilePath(url: String): String {
        var path = when {
            url.startsWith("memory://") -> url.removePrefix("memory://")
            url.startsWith("file://") -> {
                // file:///data/user/0/xxx/files/web/index.html
                val filePath = url.removePrefix("file://")
                
                // 尝试提取相对路径（查找常见的项目目录）
                when {
                    filePath.contains("/files/") -> {
                        // 提取 /files/ 之后的路径
                        filePath.substringAfter("/files/")
                    }
                    filePath.contains("/sdcard/") -> {
                        // 提取 /sdcard/脚本目录/ 之后的路径
                        val afterSdcard = filePath.substringAfter("/sdcard/")
                        // 尝试找到第一个 / 之后的内容（跳过脚本目录名）
                        if (afterSdcard.contains("/")) {
                            afterSdcard.substringAfter("/")
                        } else {
                            afterSdcard
                        }
                    }
                    else -> {
                        // 默认：移除所有前导斜杠，取最后的相对路径部分
                        filePath.trimStart('/')
                    }
                }
            }
            else -> url
        }
        
        // 移除前导斜杠
        while (path.startsWith("/")) {
            path = path.substring(1)
        }
        
        // 移除查询参数和锚点
        path = path.split("?")[0].split("#")[0]
        
        // 处理相对路径（如果设置了 baseDir 且路径不包含它）
        if (baseDir.isNotEmpty() && !path.startsWith(baseDir)) {
            path = if (baseDir.endsWith("/")) "$baseDir$path" else "$baseDir/$path"
        }
        
        return path
    }

    /**
     * 从注册器加载资源
     */
    private fun loadResourceFromRegistry(filePath: String): WebResourceResponse? {
        // 判断是文本文件还是二进制文件
        val mimeType = getMimeType(filePath)
        val isTextFile = isTextMimeType(mimeType)
        
        return try {
            if (isTextFile) {
                // 文本文件
                val content = registry.getDecryptedScript(filePath)
                if (content != null) {
                    Log.d(TAG, "加载文本资源成功: $filePath (${content.length} 字符)")
                    WebResourceResponse(
                        mimeType,
                        "UTF-8",
                        ByteArrayInputStream(content.toByteArray())
                    )
                } else {
                    Log.w(TAG, "资源不存在: $filePath")
                    null
                }
            } else {
                // 二进制文件
                val bytes = registry.getDecryptedBytes(filePath)
                if (bytes != null) {
                    Log.d(TAG, "加载二进制资源成功: $filePath (${bytes.size} 字节)")
                    WebResourceResponse(
                        mimeType,
                        null,
                        ByteArrayInputStream(bytes)
                    )
                } else {
                    Log.w(TAG, "资源不存在: $filePath")
                    null
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "加载资源失败: $filePath", e)
            null
        }
    }

    /**
     * 根据文件扩展名获取MIME类型
     */
    private fun getMimeType(filePath: String): String {
        val extension = filePath.substringAfterLast('.', "").lowercase()
        return when (extension) {
            // 文本文件
            "html", "htm" -> "text/html"
            "css" -> "text/css"
            "js", "mjs" -> "application/javascript"
            "json" -> "application/json"
            "xml" -> "application/xml"
            "txt" -> "text/plain"
            "md" -> "text/markdown"
            
            // 图片
            "png" -> "image/png"
            "jpg", "jpeg" -> "image/jpeg"
            "gif" -> "image/gif"
            "svg" -> "image/svg+xml"
            "webp" -> "image/webp"
            "ico" -> "image/x-icon"
            
            // 字体
            "ttf" -> "font/ttf"
            "otf" -> "font/otf"
            "woff" -> "font/woff"
            "woff2" -> "font/woff2"
            "eot" -> "application/vnd.ms-fontobject"
            
            // Vue等
            "vue" -> "text/html"
            
            else -> "application/octet-stream"
        }
    }

    /**
     * 判断是否是文本MIME类型
     */
    private fun isTextMimeType(mimeType: String): Boolean {
        return mimeType.startsWith("text/") || 
               mimeType == "application/javascript" ||
               mimeType == "application/json" ||
               mimeType == "application/xml" ||
               mimeType == "image/svg+xml"
    }
}




package org.shanling.richauto.engine.module

import android.util.Log
import org.mozilla.javascript.commonjs.module.provider.ModuleSource
import org.mozilla.javascript.commonjs.module.provider.ModuleSourceProviderBase
import java.io.StringReader
import java.net.URI

/**
 * 脚本注册器接口
 * 支持从加密数据或文件系统读取脚本和资源
 */
interface ScriptRegistry {
    /**
     * 获取解密的脚本内容（文本）
     */
    fun getDecryptedScript(path: String): String?
    
    /**
     * 获取解密的二进制内容（可选实现）
     */
    fun getDecryptedBytes(path: String): ByteArray? = null
    
    /**
     * 检查文件是否存在（可选实现）
     */
    fun hasFile(path: String): Boolean = getDecryptedScript(path) != null
    
    /**
     * 获取 Android Context（可选实现）
     */
    fun getContext(): android.content.Context? = null
}

/**
 * 内存模块源提供器
 * 从加密的脚本注册器中加载脚本，完全不落盘
 */
class MemoryModuleSourceProvider(
    private val scriptRegistry: ScriptRegistry,
    private val baseUri: URI = URI("memory:///")
) : ModuleSourceProviderBase() {
    
    private val TAG = "MemoryModuleProvider"
    
    override fun loadSource(
        uri: URI,
        base: URI?,
        validator: Any?
    ): ModuleSource? {
        Log.d(TAG, "loadSource: uri=$uri, base=$base")
        
        // 先根据 base 解析出绝对 URI（支持 ./ 和 ../ 相对模块）
        val resolvedUri = resolveUri(uri, base)
        
        // 提取脚本路径（转换为注册器键值）
        val scriptPath = extractScriptPath(resolvedUri)
        Log.d(TAG, "提取脚本路径: $scriptPath (resolvedUri=$resolvedUri)")
        
        // 从注册器获取解密的脚本
        val scriptContent = scriptRegistry.getDecryptedScript(scriptPath)
        if (scriptContent == null) {
            Log.w(TAG, "脚本未找到: $scriptPath")
            return null
        }
        
        Log.d(TAG, "脚本加载成功: $scriptPath (${scriptContent.length} 字符)")
        
        // 返回模块源
        return ModuleSource(
            StringReader(scriptContent),
            null,
            resolvedUri,
            baseUri,
            validator
        )
    }
    
    /**
     * 从URI中提取脚本路径
     */
    private fun extractScriptPath(uri: URI): String {
        var path = (uri.normalize().path ?: uri.schemeSpecificPart ?: "")
        
        // 移除前导斜杠
        while (path.startsWith("/")) {
            path = path.substring(1)
        }
        
        // 添加.js扩展名（如果没有）
        if (!path.endsWith(".js", ignoreCase = true)) {
            path = "$path.js"
        }
        
        return path
    }

    private fun resolveUri(uri: URI, base: URI?): URI {
        return try {
            when {
                uri.isAbsolute -> uri.normalize()
                base != null -> base.resolve(uri).normalize()
                else -> baseUri.resolve(uri).normalize()
            }
        } catch (_: Throwable) {
            // 回退：尽量拼接为 memory:///path
            val p = uri.path ?: uri.schemeSpecificPart ?: ""
            val safe = if (p.startsWith("/")) p.substring(1) else p
            URI("memory:///" + safe)
        }
    }
    
    override fun loadFromPrivilegedLocations(
        moduleId: String,
        validator: Any?
    ): ModuleSource? {
        Log.d(TAG, "loadFromPrivilegedLocations: moduleId=$moduleId")
        
        // 尝试不同的路径变体
        val paths = listOf(
            moduleId,
            "$moduleId.js",
            "index.js"
        )
        
        for (path in paths) {
            val content = scriptRegistry.getDecryptedScript(path)
            if (content != null) {
                Log.d(TAG, "从特权位置加载: $path")
                val uri = URI("$baseUri$path")
                return ModuleSource(
                    StringReader(content),
                    null,
                    uri,
                    baseUri,
                    validator
                )
            }
        }
        
        return null
    }
    
    override fun loadFromFallbackLocations(
        moduleId: String,
        validator: Any?
    ): ModuleSource? {
        Log.d(TAG, "loadFromFallbackLocations: moduleId=$moduleId")
        return null
    }
    
    override fun loadFromUri(
        uri: URI,
        base: URI?,
        validator: Any?
    ): ModuleSource? {
        Log.d(TAG, "loadFromUri: uri=$uri, base=$base")
        return loadSource(uri, base, validator)
    }
}


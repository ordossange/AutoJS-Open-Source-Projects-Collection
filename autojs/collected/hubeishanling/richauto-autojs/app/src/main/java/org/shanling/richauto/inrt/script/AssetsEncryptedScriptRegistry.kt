package org.shanling.richauto.inrt.script

import android.content.Context
import android.util.Log
import org.shanling.richauto.engine.module.ScriptRegistry
import java.io.IOException

/**
 * Assets 加密脚本注册器
 * 从 assets 中读取打包的脚本资源
 */
class AssetsEncryptedScriptRegistry(
    private val context: Context,
    private val assetsDir: String = "project"
) : ScriptRegistry {

    private val TAG = "AssetsScriptRegistry"

    override fun getDecryptedScript(path: String): String? {
        return try {
            val fullPath = if (path.startsWith("/")) path.substring(1) else path
            val assetPath = "$assetsDir/$fullPath"
            
            Log.d(TAG, "尝试从 assets 读取: $assetPath")
            
            val inputStream = context.assets.open(assetPath)
            val content = inputStream.bufferedReader().use { it.readText() }
            
            Log.d(TAG, "成功读取: $assetPath (${content.length} 字符)")
            content
        } catch (e: IOException) {
            Log.w(TAG, "无法从 assets 读取: $path", e)
            null
        }
    }

    override fun getDecryptedBytes(path: String): ByteArray? {
        return try {
            val fullPath = if (path.startsWith("/")) path.substring(1) else path
            val assetPath = "$assetsDir/$fullPath"
            
            Log.d(TAG, "尝试从 assets 读取字节: $assetPath")
            
            val inputStream = context.assets.open(assetPath)
            val bytes = inputStream.readBytes()
            
            Log.d(TAG, "成功读取字节: $assetPath (${bytes.size} 字节)")
            bytes
        } catch (e: IOException) {
            Log.w(TAG, "无法从 assets 读取字节: $path", e)
            null
        }
    }

    override fun hasFile(path: String): Boolean {
        return try {
            val fullPath = if (path.startsWith("/")) path.substring(1) else path
            val assetPath = "$assetsDir/$fullPath"
            
            context.assets.open(assetPath).close()
            true
        } catch (e: IOException) {
            false
        }
    }

    override fun getContext(): Context {
        return context
    }
}

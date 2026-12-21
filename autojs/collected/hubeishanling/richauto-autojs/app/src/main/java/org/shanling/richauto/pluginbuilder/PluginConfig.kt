package org.shanling.richauto.pluginbuilder

import org.json.JSONObject
import java.io.File

/**
 * 插件配置类
 * Created for AutoJs6 Plugin Build System
 */
data class PluginConfig(
    var pluginName: String = "",
    var packageName: String = "",
    var version: String = "1.0.0",
    var versionCode: Int = 1,
    var author: String = "",
    var description: String = "",
    var sourcePath: String = "",
    var mainScript: String = "index.js"
) {
    
    companion object {
        const val CONFIG_FILE_NAME = "plugin.json"
        
        /**
         * 从JSON字符串解析配置
         */
        @JvmStatic
        fun fromJson(json: String): PluginConfig {
            val obj = JSONObject(json)
            return PluginConfig(
                pluginName = obj.optString("name", ""),
                packageName = obj.optString("packageName", ""),
                version = obj.optString("version", "1.0.0"),
                versionCode = obj.optInt("versionCode", 1),
                author = obj.optString("author", ""),
                description = obj.optString("description", ""),
                mainScript = obj.optString("mainScript", "index.js")
            )
        }
        
        /**
         * 从项目目录读取配置
         */
        @JvmStatic
        fun fromProjectDir(projectDir: String): PluginConfig? {
            val configFile = File(projectDir, CONFIG_FILE_NAME)
            if (!configFile.exists()) {
                return null
            }
            return try {
                fromJson(configFile.readText())
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }
    }
    
    /**
     * 转换为JSON字符串
     */
    fun toJson(): String {
        return JSONObject().apply {
            put("name", pluginName)
            put("packageName", packageName)
            put("version", version)
            put("versionCode", versionCode)
            put("author", author)
            put("description", description)
            put("mainScript", mainScript)
        }.toString(2)
    }
    
    /**
     * 验证配置是否有效
     */
    fun validate(): Boolean {
        if (pluginName.isBlank()) {
            android.util.Log.e("PluginConfig", "验证失败: 插件名称为空")
            return false
        }
        if (packageName.isBlank()) {
            android.util.Log.e("PluginConfig", "验证失败: 包名为空")
            return false
        }
        if (!isValidPackageName(packageName)) {
            android.util.Log.e("PluginConfig", "验证失败: 包名格式无效: $packageName")
            return false
        }
        if (version.isBlank()) {
            android.util.Log.e("PluginConfig", "验证失败: 版本号为空")
            return false
        }
        // 注意: sourcePath 不在这里验证，因为它在 buildPlugin() 中已经验证过了
        return true
    }
    
    /**
     * 验证包名格式
     */
    private fun isValidPackageName(pkg: String): Boolean {
        if (pkg.isEmpty()) {
            android.util.Log.e("PluginConfig", "包名为空")
            return false
        }
        val parts = pkg.split(".")
        if (parts.size < 2) {
            android.util.Log.e("PluginConfig", "包名必须至少包含两个部分，用.分隔: $pkg")
            return false
        }
        parts.forEachIndexed { index, part ->
            if (part.isEmpty()) {
                android.util.Log.e("PluginConfig", "包名第${index + 1}部分为空: $pkg")
                return false
            }
            if (!part[0].isLetter()) {
                android.util.Log.e("PluginConfig", "包名第${index + 1}部分必须以字母开头: '$part' in $pkg")
                return false
            }
            if (!part.all { it.isLetterOrDigit() || it == '_' }) {
                android.util.Log.e("PluginConfig", "包名第${index + 1}部分包含非法字符: '$part' in $pkg")
                return false
            }
        }
        return true
    }
}



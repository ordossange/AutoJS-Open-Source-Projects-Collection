package com.autotreajs.cxx.util

import android.content.Context
import android.content.SharedPreferences
import java.io.File

/**
 * 统一的应用偏好设置管理
 * 管理主题、脚本目录、编辑器设置等
 */
object PrefUtils {
    private const val PREF_NAME = "treajs_prefs"
    private lateinit var prefs: SharedPreferences
    private lateinit var appContext: Context

    private var defaultScriptDirPath: String = ""

    fun init(context: Context) {
        appContext = context.applicationContext
        prefs = appContext.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        if (defaultScriptDirPath.isEmpty()) {
            // Android 11+ getExternalFilesDir 可靠，低版本可能返回 null
            val ext = context.getExternalFilesDir(null)
                ?: context.filesDir
                ?: context.getDir("scripts", Context.MODE_PRIVATE)
            val raw = File(ext, "scripts").absolutePath
            // 正规化路径，消除 .. 等相对引用
            defaultScriptDirPath = runCatching { File(raw).canonicalPath }.getOrDefault(raw)
            val dir = File(defaultScriptDirPath)
            if (!dir.exists()) {
                val created = dir.mkdirs()
                android.util.Log.d("PrefUtils", "创建默认脚本目录: $defaultScriptDirPath, 成功=$created")
            }
        }
    }

    // ============= 主题相关 =============

    var darkMode: Boolean
        get() = prefs.getBoolean("dark_mode", true)
        set(value) = prefs.edit().putBoolean("dark_mode", value).apply()

    // ============= 脚本目录 =============

    var scriptDirPath: String
        get() {
            val raw = prefs.getString("script_dir_path", null) ?: defaultScriptDirPath
            return runCatching { File(raw).canonicalPath }.getOrDefault(raw)
        }
        set(value) {
            val normalized = runCatching { File(value).canonicalPath }.getOrDefault(value)
            prefs.edit().putString("script_dir_path", normalized).apply()
            val dir = File(normalized)
            if (!dir.exists()) dir.mkdirs()
        }

    // ============= 悬浮窗位置 =============

    var floatingWindowX: Int
        get() = prefs.getInt("floating_window_x", -1)
        set(value) = prefs.edit().putInt("floating_window_x", value).apply()

    var floatingWindowY: Int
        get() = prefs.getInt("floating_window_y", -1)
        set(value) = prefs.edit().putInt("floating_window_y", value).apply()

    // ============= 编辑器设置 =============

    /** 编辑器字体大小 */
    var editorFontSize: Int
        get() = prefs.getInt("editor_font_size", 14)
        set(value) = prefs.edit().putInt("editor_font_size", value).apply()

    /** 是否显示行号 */
    var editorShowLineNumbers: Boolean
        get() = prefs.getBoolean("editor_line_numbers", true)
        set(value) = prefs.edit().putBoolean("editor_line_numbers", value).apply()

    /** 是否启用自动保存 */
    var editorAutoSave: Boolean
        get() = prefs.getBoolean("editor_auto_save", true)
        set(value) = prefs.edit().putBoolean("editor_auto_save", value).apply()

    /** 自动保存间隔（秒） */
    var editorAutoSaveInterval: Int
        get() = prefs.getInt("editor_auto_save_interval", 30)
        set(value) = prefs.edit().putInt("editor_auto_save_interval", value).apply()

    /** 制表符宽度 */
    var editorTabSize: Int
        get() = prefs.getInt("editor_tab_size", 4)
        set(value) = prefs.edit().putInt("editor_tab_size", value).apply()

    /** 是否启用自动格式化 */
    var editorAutoFormat: Boolean
        get() = prefs.getBoolean("editor_auto_format", false)
        set(value) = prefs.edit().putBoolean("editor_auto_format", value).apply()

    // ============= 运行设置 =============

    /** 脚本运行超时时间（秒），0 表示不限制 */
    var scriptTimeout: Int
        get() = prefs.getInt("script_timeout", 0)
        set(value) = prefs.edit().putInt("script_timeout", value).apply()

    /** 运行前是否确认 */
    var confirmBeforeRun: Boolean
        get() = prefs.getBoolean("confirm_before_run", false)
        set(value) = prefs.edit().putBoolean("confirm_before_run", value).apply()

    /** 运行完成后是否显示通知 */
    var notifyOnComplete: Boolean
        get() = prefs.getBoolean("notify_on_complete", true)
        set(value) = prefs.edit().putBoolean("notify_on_complete", value).apply()

    // ============= 文件排序 =============

    enum class SortMode(val value: Int) {
        DATE_DESC(0),
        DATE_ASC(1),
        NAME_ASC(2),
        NAME_DESC(3),
        SIZE_DESC(4),
        SIZE_ASC(5);

        companion object {
            fun fromInt(value: Int): SortMode = values().firstOrNull { it.value == value } ?: DATE_DESC
        }
    }

    var sortMode: SortMode
        get() = SortMode.fromInt(prefs.getInt("sort_mode", SortMode.DATE_DESC.value))
        set(value) = prefs.edit().putInt("sort_mode", value.value).apply()

    // ============= 悬浮窗 =============

    /** 是否在应用启动时显示悬浮窗 */
    var autoShowFloaty: Boolean
        get() = prefs.getBoolean("auto_show_floaty", true)
        set(value) = prefs.edit().putBoolean("auto_show_floaty", value).apply()

    /** 是否需要请求电池优化豁免 */
    var batteryOptimizationNeeded: Boolean
        get() = prefs.getBoolean("battery_opt_needed", false)
        set(value) = prefs.edit().putBoolean("battery_opt_needed", value).apply()

    // ============= 通用方法 =============

    fun getBoolean(key: String, default: Boolean): Boolean = prefs.getBoolean(key, default)
    fun putBoolean(key: String, value: Boolean) = prefs.edit().putBoolean(key, value).apply()

    fun getInt(key: String, default: Int): Int = prefs.getInt(key, default)
    fun putInt(key: String, value: Int) = prefs.edit().putInt(key, value).apply()

    fun getString(key: String, default: String? = null): String? = prefs.getString(key, default)
    fun putString(key: String, value: String?) = prefs.edit().putString(key, value).apply()

    /** 重置所有设置为默认值 */
    fun resetAll() {
        prefs.edit().clear().apply()
        File(defaultScriptDirPath).mkdirs()
    }

    /** 获取默认脚本目录（应用专属外部存储） */
    fun getDefaultScriptDir(): String = defaultScriptDirPath
}

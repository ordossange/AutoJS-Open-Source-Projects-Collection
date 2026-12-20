/*
 * 免责声明：仅供个人学习、技术研究及合法用途；完整声明见 README。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.content.Context
import java.util.Locale

internal object AssistantPreferences {
    private fun prefs(context: Context) = context.getSharedPreferences("assistant", Context.MODE_PRIVATE)
    fun fastProfile(context: Context): String = prefs(context).getString("fast_profile", "") ?: ""
    fun complexProfile(context: Context): String = prefs(context).getString("complex_profile", "") ?: ""
    fun setRouting(context: Context, complex: Boolean, id: String) {
        prefs(context).edit().putString(if (complex) "complex_profile" else "fast_profile", id).apply()
    }
    fun screenOcr(context: Context): Boolean = prefs(context).getBoolean("window_ocr", true)
    fun setScreenOcr(context: Context, value: Boolean) {
        prefs(context).edit().putBoolean("window_ocr", value).apply()
    }
    // New visual mode defaults on for explicitly initiated dynamic tasks.
    fun visualScreenshot(context: Context): Boolean = prefs(context).getBoolean("task_visual_screenshot_v1", true)
    fun setVisualScreenshot(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean("task_visual_screenshot_v1", enabled).apply()
    }
    fun mode(context: Context): String = prefs(context).getString("execution_mode_v3", "autonomous") ?: "autonomous"
    fun setMode(context: Context, value: String) {
        if (value in setOf("manual", "smart", "autonomous")) prefs(context).edit().putString("execution_mode_v3", value).apply()
    }
    fun dynamicUi(context: Context): Boolean = prefs(context).getBoolean("dynamic_ui_v3", true)
    fun setDynamicUi(context: Context, enabled: Boolean) {
        prefs(context).edit().putBoolean("dynamic_ui_v3", enabled).apply()
    }
    fun powerSaver(context: Context): Boolean = prefs(context).getBoolean("agent_power_saver", false)
    fun setPowerSaver(context: Context, value: Boolean) {
        prefs(context).edit().putBoolean("agent_power_saver", value).apply()
    }
    fun autoReply(context: Context): Boolean = prefs(context).getBoolean("auto_reply", false)
    fun setAutoReply(context: Context, value: Boolean) {
        prefs(context).edit().putBoolean("auto_reply", value).apply()
    }
    fun language(context: Context): String = prefs(context).getString("language", "system") ?: "system"
    fun setLanguage(context: Context, value: String) {
        if (value in setOf("system", "zh", "en")) prefs(context).edit().putString("language", value).apply()
    }
    fun english(context: Context): Boolean = when (language(context)) {
        "en" -> true
        "zh" -> false
        else -> Locale.getDefault().language == "en"
    }
}

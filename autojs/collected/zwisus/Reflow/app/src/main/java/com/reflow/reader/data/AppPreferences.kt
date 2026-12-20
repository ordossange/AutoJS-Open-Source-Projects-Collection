package com.reflow.reader.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class AppPreferences(context: Context) {
    private val prefs = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadDraft(): String = prefs.getString(KEY_DRAFT, "").orEmpty()

    fun saveDraft(text: String) {
        prefs.edit().putString(KEY_DRAFT, text).apply()
    }

    fun loadRules(): List<RuleScheme> {
        val raw = prefs.getString(KEY_RULES, null) ?: return defaultRules()
        val parsed = runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val item = array.optJSONObject(i) ?: continue
                    val id = item.optString("id")
                    val name = item.optString("name")
                    val pattern = item.optString("pattern")
                    val replacement = item.optString("replacement")
                    val mode = when (item.optString("mode")) {
                        RuleMode.PLAIN.name -> RuleMode.PLAIN
                        "plain" -> RuleMode.PLAIN
                        else -> RuleMode.REGEX
                    }
                    if (id.isNotBlank() && name.isNotBlank()) {
                        add(RuleScheme(id, name, pattern, replacement, mode))
                    }
                }
            }
        }.getOrNull().orEmpty()
        return parsed.ifEmpty { defaultRules() }
    }

    fun saveRules(rules: List<RuleScheme>) {
        val array = JSONArray()
        rules.forEach { rule ->
            array.put(
                JSONObject()
                    .put("id", rule.id)
                    .put("name", rule.name)
                    .put("pattern", rule.pattern)
                    .put("replacement", rule.replacement)
                    .put("mode", rule.mode.name)
            )
        }
        prefs.edit().putString(KEY_RULES, array.toString()).apply()
    }

    fun loadCurrentRuleId(): String? = prefs.getString(KEY_CURRENT_RULE, null)

    fun saveCurrentRuleId(id: String) {
        prefs.edit().putString(KEY_CURRENT_RULE, id).apply()
    }

    fun isFloatyEnabled(): Boolean = prefs.getBoolean(KEY_FLOATY, false)

    fun setFloatyEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_FLOATY, enabled).apply()
    }

    fun loadSpeechRate(): Float = prefs.getFloat(KEY_SPEECH_RATE, 1.0f).coerceIn(0.6f, 2.0f)

    fun saveSpeechRate(rate: Float) {
        prefs.edit().putFloat(KEY_SPEECH_RATE, rate.coerceIn(0.6f, 2.0f)).apply()
    }

    fun loadDockRight(): Boolean = prefs.getBoolean(KEY_DOCK_RIGHT, false)

    fun saveDockRight(right: Boolean) {
        prefs.edit().putBoolean(KEY_DOCK_RIGHT, right).apply()
    }

    fun loadDockY(): Int = prefs.getInt(KEY_DOCK_Y, -1)

    fun saveDockY(y: Int) {
        prefs.edit().putInt(KEY_DOCK_Y, y).apply()
    }

    companion object {
        private const val PREFS_NAME = "reflow_prefs"
        private const val KEY_DRAFT = "draft_text"
        private const val KEY_RULES = "rules_json"
        private const val KEY_CURRENT_RULE = "current_rule_id"
        private const val KEY_FLOATY = "floaty_enabled"
        private const val KEY_SPEECH_RATE = "speech_rate"
        private const val KEY_DOCK_RIGHT = "dock_right"
        private const val KEY_DOCK_Y = "dock_y"

        fun defaultRules(): List<RuleScheme> = listOf(
            RuleScheme(
                id = "chapter-demo",
                name = "章节标题整理",
                pattern = "^第(\\d+)章[ \\t]*",
                replacement = "【 第 \$1 节 】",
                mode = RuleMode.REGEX,
            ),
            RuleScheme(
                id = "comment-demo",
                name = "清理 HTML 注释",
                pattern = "<!--[\\s\\S]*?-->\\n*",
                replacement = "",
                mode = RuleMode.REGEX,
            ),
            RuleScheme(
                id = "plain-demo",
                name = "多词组批量替换",
                pattern = "旧词语A\n需要删除的废话\n旧词语B",
                replacement = "新词语A\n\n新词语B",
                mode = RuleMode.PLAIN,
            ),
        )
    }
}

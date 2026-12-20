/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

internal data class AppAdapter(
    val pkg: String,
    val revision: Int,
    val minVersion: Long,
    val maxVersion: Long,
    val headerHints: List<String>,
    val sendIds: List<String>,
    val scrollIds: List<String>,
    val searchIds: List<String> = emptyList()
)

internal object AdapterRegistry {
    private const val KEY = "rules"
    private fun prefs(context: Context) = context.getSharedPreferences("agent_adapters", Context.MODE_PRIVATE)
    private val known = setOf("com.tencent.mm", "com.tencent.mobileqq",
        "com.ss.android.ugc.aweme", "com.zhiliaoapp.musically")
    private val semanticTitles = listOf("title", "nickname", "header", "toolbar", "chat_name")
    private val defaults = known.associateWith {
        AppAdapter(it, 1, 0L, Long.MAX_VALUE, semanticTitles, emptyList(), emptyList())
    }
    private fun hints(obj: JSONObject, name: String): List<String> {
        val a = obj.optJSONArray(name) ?: return emptyList()
        require(a.length() <= 16)
        return (0 until a.length()).map {
            a.getString(it).trim().lowercase().also { value ->
                require(value.length in 2..100 && value.matches(Regex("[a-z0-9_./:-]+")))
            }
        }.distinct()
    }
    fun decode(raw: String): Map<String, AppAdapter> {
        require(raw.length <= 32768)
        val array = JSONObject(raw).getJSONArray("adapters")
        require(array.length() in 1..4)
        val result = linkedMapOf<String, AppAdapter>()
        for (i in 0 until array.length()) {
            val o = array.getJSONObject(i)
            val pkg = o.getString("package")
            require(pkg in known && pkg !in result)
            val min = o.getLong("minVersion")
            val max = o.getLong("maxVersion")
            val revision = o.getInt("revision")
            require(revision > 0 && min >= 0 && max >= min)
            val header = hints(o, "headerHints")
            // An imported header rule must retain a semantic title role.
            require(header.isNotEmpty() && header.all { h -> semanticTitles.any { h.contains(it) } })
            result[pkg] = AppAdapter(pkg, revision, min, max, header,
                hints(o, "sendIds"), hints(o, "scrollIds"), hints(o,"searchIds"))
        }
        return result
    }
    fun import(context: Context, raw: String): Int {
        val rules = decode(raw)
        require(prefs(context).edit().putString(KEY, raw).commit()) { "Adapter save failed" }
        return rules.size
    }
    fun reset(context: Context) { prefs(context).edit().remove(KEY).apply() }
    fun forApp(context: Context, pkg: String): AppAdapter? {
        val imported = prefs(context).getString(KEY, null)?.let { runCatching { decode(it)[pkg] }.getOrNull() }
        if (imported != null) {
            val version = runCatching { context.packageManager.getPackageInfo(pkg, 0).longVersionCode }.getOrNull()
            if (version != null && version in imported.minVersion..imported.maxVersion) return imported
        }
        return defaults[pkg]
    }
    fun headerMatches(adapter: AppAdapter?, node: NodeSummary): Boolean {
        val hints = adapter?.headerHints ?: semanticTitles
        return !node.editable && hints.any { node.id.contains(it, true) }
    }
    fun searchMatches(adapter: AppAdapter?, node: NodeSummary): Boolean =
        node.enabled && (adapter?.searchIds?.any { node.id.equals(it,true) } == true ||
            ReplyNavigationPolicy.searchHint(node.label,node.id))
    fun sendMatches(adapter: AppAdapter?, node: NodeSummary): Boolean =
        node.clickable && node.enabled && AssistantRules.isSendLabel(node.label) &&
            (adapter == null || adapter.sendIds.isEmpty() || adapter.sendIds.any { node.id.equals(it, true) })
    fun scrollMatches(adapter: AppAdapter?, node: NodeSummary): Boolean =
        node.scrollable && node.enabled &&
            (adapter == null || adapter.scrollIds.isEmpty() || adapter.scrollIds.any { node.id.equals(it, true) })
}

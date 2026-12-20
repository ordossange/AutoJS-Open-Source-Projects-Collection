/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.atomic.AtomicLong

internal object TaskCheckpoint {
    private fun prefs(context: Context) = context.getSharedPreferences("agent_checkpoint", Context.MODE_PRIVATE)
    private val epoch = AtomicLong(0)
    fun token(): Long = epoch.get()
    data class Saved(val steps: List<TaskStep>, val uncertain: Boolean, val completed: Int = 0)
    fun save(context: Context, steps: List<TaskStep>, uncertain: Boolean, expectedEpoch: Long, completed: Int = 0): Boolean {
        if (epoch.get() != expectedEpoch) return false
        val array = JSONArray()
        steps.forEach { array.put(JSONObject().put("action", it.kind.name).put("package", it.pkg)) }
        val raw = JSONObject().put("time", System.currentTimeMillis())
            .put("completed", completed).put("epoch", expectedEpoch).put("uncertain", uncertain).put("steps", array).toString()
        val store = prefs(context)
        val written = store.edit().putString("record", raw).commit()
        if (epoch.get() != expectedEpoch) {
            if (store.getString("record", null) == raw) store.edit().remove("record").apply()
            return false
        }
        return written
    }
    fun load(context: Context): Saved? = runCatching {
        val raw = prefs(context).getString("record", null) ?: return null
        val obj = JSONObject(raw)
        val age = System.currentTimeMillis() - obj.getLong("time")
        if (age !in 0L..86_400_000L) return null
        val a = obj.getJSONArray("steps")
        require(a.length() in 1..6)
        Saved((0 until a.length()).map { i ->
            val v = a.getJSONObject(i)
            TaskStep(TaskKind.valueOf(v.getString("action")), v.getString("package"))
        }, obj.getBoolean("uncertain"), obj.optInt("completed", 0).coerceIn(0, 6))
    }.getOrNull()
    fun clear(context: Context) { epoch.incrementAndGet(); prefs(context).edit().remove("record").apply() }
}

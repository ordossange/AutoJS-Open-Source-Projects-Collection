/* SPDX-License-Identifier: Apache-2.0 */
/* 免责声明：仅供个人学习、技术研究及合法用途。 */
package org.openmobile.agent

import org.json.JSONObject
import org.json.JSONTokener

internal data class DynamicUiDecision(val action: String, val node: Int = -1, val text: String = "", val pkg: String = "",
                                      val x: Int = -1, val y: Int = -1, val x2: Int = -1, val y2: Int = -1, val result: String = "", val memo: String = "") {
    companion object {
        fun parse(raw: String, nodeCount: Int): DynamicUiDecision? = runCatching {
            val cleaned = raw.trim().removePrefix("```json").removePrefix("```").removeSuffix("```").trim()
            if (cleaned.length !in 2..12000 || !cleaned.startsWith("{") || !cleaned.endsWith("}")) return null
            val tokener = JSONTokener(cleaned)
            val obj = tokener.nextValue() as? JSONObject ?: return null
            if (tokener.nextClean() != '\u0000') return null
            if (obj.keys().asSequence().any { it !in setOf("action", "node", "text", "package","x","y","x2","y2","result","memo") }) return null
            fun integer(k: String): Int {
                if (!obj.has(k)) return -1
                val n = obj.get(k) as? Number ?: error("Not numeric")
                require(n.toDouble() == n.toInt().toDouble())
                return n.toInt()
            }
            val action = obj.getString("action").lowercase()
            val result = if (obj.has("result")) obj.get("result") as? String ?: return null else ""
            if (result.length > 1000 || result.isNotEmpty() && action !in setOf("done","stop")) return null
            val memo = if (obj.has("memo")) obj.get("memo") as? String ?: return null else ""
            if (memo.length > 4000 || (action == "remember" && memo.isBlank()) || (memo.isNotEmpty() && action !in setOf("remember","open","done"))) return null
            val node = integer("node")
            val text = if (obj.has("text")) obj.get("text") as? String ?: return null else ""
            val pkg = if (obj.has("package")) obj.get("package") as? String ?: return null else ""
            val x = integer("x"); val y = integer("y"); val x2 = integer("x2"); val y2 = integer("y2")
            if ((action == "open") != pkg.isNotBlank() || pkg.length > 200) return null
            if (!DynamicUiPolicy.actionAllowed(action, node, nodeCount) ||
                (action == "input" && (text.isBlank() || text.length > 2000)) || (action != "input" && text.isNotEmpty())) return null
            when (action) {
                "tap" -> if (!DynamicUiPolicy.validPoint(x,y) || obj.has("x2") || obj.has("y2")) return null
                "swipe" -> if (!DynamicUiPolicy.validSwipe(x,y,x2,y2)) return null
                else -> if (listOf("x","y","x2","y2").any { obj.has(it) }) return null
            }
            DynamicUiDecision(action, node, text, pkg, x,y,x2,y2,result,memo)
        }.getOrNull()
    }
}

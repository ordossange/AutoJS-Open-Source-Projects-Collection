/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import org.json.JSONObject

internal enum class TaskKind { OPEN, READ, SCROLL }
internal data class TaskStep(val kind: TaskKind, val pkg: String)
internal object LocalTaskPlans {
    // Known commands only; no arbitrary coordinates, shell or generated message sends.
    fun parse(command: String, installed: List<Pair<String,String>>): List<TaskStep>? {
        val clauses = command.trim().split(Regex("""\s*(?:然后|接着|之后|;\s*|；|,\s*then\b|\bthen\b)\s*""", RegexOption.IGNORE_CASE))
        if (clauses.size !in 2..6) return null
        val result = mutableListOf<TaskStep>()
        var target: String? = null
        for (clause in clauses) {
            val c = clause.trim().trim('，', ',', '。', '.')
            if (Regex("""^(?:打开|启动|open\s+|launch\s+)""", RegexOption.IGNORE_CASE).containsMatchIn(c)) {
                val app = AssistantRules.app(c, installed) ?: return null
                val name = c.replaceFirst(Regex("""^(?:打开|启动|open\s+|launch\s+)\s*""", RegexOption.IGNORE_CASE), "").trim()
                // Exact labels or known aliases, not a substring from a different instruction.
                if (!AssistantRules.matchesAppName(name, app)) return null
                target = app.second; result.add(TaskStep(TaskKind.OPEN, app.second))
            } else if (c in setOf("读取界面", "查看界面", "读取当前界面") || c.equals("read screen", true)) {
                result.add(TaskStep(TaskKind.READ, target ?: return null))
            } else if (c in setOf("向下滚动", "下滑", "滚动一次") || c.equals("scroll once", true)) {
                result.add(TaskStep(TaskKind.SCROLL, target ?: return null))
            } else return null
        }
        return result.takeIf { it.firstOrNull()?.kind == TaskKind.OPEN }
    }

    fun decode(raw: String, allowed: Set<String>, allowRead: Boolean, allowScroll: Boolean): List<TaskStep> {
        val json = JSONObject(raw.trim().removePrefix("```json").removePrefix("```").removeSuffix("```").trim())
        require(json.optString("status") == "ok") { "Unsupported task" }
        val a = json.optJSONArray("steps") ?: error("Missing steps")
        require(a.length() in 1..6) { "Invalid step count" }
        var current: String? = null
        return (0 until a.length()).map { i ->
            val item = a.getJSONObject(i)
            val pkg = item.optString("package")
            require(pkg in allowed) { "App outside authorization" }
            val kind = when (item.optString("action")) {
                "open" -> TaskKind.OPEN
                "read" -> TaskKind.READ.also { require(allowRead && current == pkg) }
                "scroll" -> TaskKind.SCROLL.also { require(allowScroll && current == pkg) }
                else -> error("Unsupported action")
            }
            if (kind == TaskKind.OPEN) current = pkg
            TaskStep(kind, pkg)
        }.also {
            require(it.first().kind == TaskKind.OPEN)
            require(it.count { step -> step.kind == TaskKind.SCROLL } <= 1) { "Unspecified repeated scroll" }
        }
    }
}

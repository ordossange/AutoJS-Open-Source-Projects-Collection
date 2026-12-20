/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

internal enum class UiKind { CLICK, INPUT, SCROLL_DOWN, SCROLL_UP, READ }
internal data class UiStep(val kind: UiKind, val text: String = "")

/** Explicit local clauses only; never interpret model output as authorization. */
internal object ExplicitUiPlan {
    fun parse(canonical: String): List<UiStep>? {
        val clauses = DeviceIntent.clauses(canonical)
        if (clauses.size !in 2..6 || !clauses.first().startsWith("打开")) return null
        return clauses.drop(1).map { raw ->
            val s = raw.trim().trimEnd('。', '.', '！', '!')
            when {
                s.startsWith("点击") -> UiStep(UiKind.CLICK, DeviceIntent.literal(s.removePrefix("点击").trim()) ?: return null)
                s.startsWith("输入") -> UiStep(UiKind.INPUT, DeviceIntent.literal(s.removePrefix("输入").trim()) ?: return null)
                s in setOf("下滑", "向下滚动", "滚动一次") -> UiStep(UiKind.SCROLL_DOWN)
                s in setOf("上滑", "向上滚动") -> UiStep(UiKind.SCROLL_UP)
                s in setOf("读取界面", "查看界面", "读取当前界面") -> UiStep(UiKind.READ)
                else -> return null
            }
        }
    }
}

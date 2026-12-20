/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import org.junit.Assert.*
import org.junit.Test

class AgentCoreTest {
    private val apps = listOf("QQ" to "com.tencent.mobileqq", "抖音" to "com.ss.android.ugc.aweme")
    @Test fun explicitMessageAndGreetingStayLocal() {
        assertEquals("你好！", AssistantRules.localMessage("打开QQ，给小明打个招呼"))
        assertEquals("今天见", AssistantRules.localMessage("打开QQ，给小明发送：“今天见”"))
        assertNull(AssistantRules.localMessage("不要发送消息"))
    }
    @Test fun boundedLocalPlan() {
        val plan = LocalTaskPlans.parse("打开QQ，然后读取界面，然后打开抖音", apps)!!
        assertEquals(listOf(TaskKind.OPEN, TaskKind.READ, TaskKind.OPEN), plan.map { it.kind })
        assertNull(LocalTaskPlans.parse("打开QQ，然后发送消息", apps))
        assertNull(LocalTaskPlans.parse("打开QQ然后打开未知应用", apps))
    }
    @Test fun rejectUnauthorizedPlan() {
        val allowed = setOf("com.tencent.mobileqq")
        val plan = """{"status":"ok","steps":[{"action":"open","package":"com.tencent.mobileqq"},{"action":"read","package":"com.tencent.mobileqq"}]}"""
        assertEquals(2, LocalTaskPlans.decode(plan, allowed, true, false).size)
        assertTrue(runCatching { LocalTaskPlans.decode(plan, allowed, false, false) }.isFailure)
        val send = """{"status":"ok","steps":[{"action":"send","package":"com.tencent.mobileqq"}]}"""
        assertTrue(runCatching { LocalTaskPlans.decode(send, allowed, true, true) }.isFailure)
    }
    @Test fun nearestRankPercentiles() {
        assertEquals(50L, AgentMetrics.percentile((1L..100L).toList(), .5))
        assertEquals(95L, AgentMetrics.percentile((1L..100L).toList(), .95))
    }
}

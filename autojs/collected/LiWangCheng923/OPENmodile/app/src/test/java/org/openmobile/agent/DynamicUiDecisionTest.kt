/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import org.junit.Assert.*
import org.junit.Test
class DynamicUiDecisionTest {
    @Test fun parseOnlyOneAction() {
        assertEquals(DynamicUiDecision("click", 1), DynamicUiDecision.parse("""{"action":"click","node":1}""", 2))
        assertEquals(DynamicUiDecision("input", 0, "天气"), DynamicUiDecision.parse("""{"action":"input","node":0,"text":"天气"}""", 1))
        assertEquals(DynamicUiDecision("done"), DynamicUiDecision.parse("""{"action":"done"}""", 1))
        assertEquals(DynamicUiDecision("back"), DynamicUiDecision.parse("""{"action":"back"}""", 1))
        assertEquals(DynamicUiDecision("open", pkg = "com.tencent.mm"),
            DynamicUiDecision.parse("""{"action":"open","package":"com.tencent.mm"}""", 1))
        assertNull(DynamicUiDecision.parse("""{"action":"open"}""", 1))
        assertNull(DynamicUiDecision.parse("""{"action":"click","node":0,"package":"com.tencent.mm"}""", 1))
        assertNull(DynamicUiDecision.parse("""{"action":"send","node":0}""", 1))
        assertNull(DynamicUiDecision.parse("""{"action":"click","node":1}""", 1))
        assertNull(DynamicUiDecision.parse("""{"action":"click","node":0,"text":"hello"}""", 1))
        assertNull(DynamicUiDecision.parse("""{"action":"click","node":0,"command":"shell"}""", 1))
        assertNull(DynamicUiDecision.parse("""{"action":"click","node":0.2}""", 1))
        assertNull(DynamicUiDecision.parse("""{"action":"click","node":"0"}""", 1))
        assertNull(DynamicUiDecision.parse("""{"action":"click","node":0} {"action":"done"}""", 1))
        assertNull(DynamicUiDecision.parse("""{"action":"input","node":0}""", 1))
    }
    @Test fun gestureParsing() {
        assertEquals(DynamicUiDecision("tap",x=500,y=200), DynamicUiDecision.parse("""{"action":"tap","x":500,"y":200}""",0))
        assertEquals(DynamicUiDecision("swipe",x=500,y=800,x2=500,y2=200), DynamicUiDecision.parse("""{"action":"swipe","x":500,"y":800,"x2":500,"y2":200}""",0))
        assertNull(DynamicUiDecision.parse("""{"action":"tap","x":1001,"y":200}""",0))
        assertNull(DynamicUiDecision.parse("""{"action":"tap","x":5,"y":200,"x2":4}""",0))
        assertNull(DynamicUiDecision.parse("""{"action":"swipe","x":1,"y":1,"x2":2,"y2":2}""",0))
        assertNull(DynamicUiDecision.parse("""{"action":"click","node":0,"x":5}""",1))
        assertEquals(DynamicUiDecision("long_click",0), DynamicUiDecision.parse("""{"action":"long_click","node":0}""",1))
    }
    @Test fun crossAppMemory() {
        val apps = listOf("QQ" to "com.tencent.mobileqq", "微信" to "com.tencent.mm", "笔记" to "com.example.notes")
        val route = AssistantRules.dynamicRoute("先打开QQ搜索lyx再打开微信，接着打开笔记，再返回QQ",apps,apps[0])
        assertEquals(listOf(apps[0],apps[1],apps[2],apps[0]),route)
        assertEquals(listOf(apps[0]),AssistantRules.dynamicRoute("打开QQ，搜索微信",apps,apps[0]))
        assertEquals(listOf(apps[0]),AssistantRules.dynamicRoute("打开QQ，发送：“再打开微信”",apps,apps[0]))
        assertEquals(listOf(apps[0],apps[1]),AssistantRules.dynamicRoute("打开QQ，然后发送到微信",apps,apps[0]))
        assertEquals(DynamicUiDecision("remember",memo="天气 8°C"),DynamicUiDecision.parse("""{"action":"remember","memo":"天气 8°C"}""",0))
        assertEquals(DynamicUiDecision("open",pkg="com.tencent.mm",memo="联系人已找到"),DynamicUiDecision.parse("""{"action":"open","package":"com.tencent.mm","memo":"联系人已找到"}""",0))
        assertNull(DynamicUiDecision.parse("""{"action":"remember"}""",0))
    }
    @Test fun naturalAppCommand() {
        val apps = listOf("QQ" to "com.tencent.mobileqq")
        val app = AssistantRules.commandApp("在QQ搜索lyx", apps)
        assertEquals("com.tencent.mobileqq", app?.second)
        assertEquals("打开QQ，搜索lyx", AssistantRules.canonicalCommand("在QQ搜索lyx", app))
        assertEquals("com.tencent.mobileqq", AssistantRules.commandApp("打开QQ搜索lyx", apps)?.second)
    }
    @Test fun authorizedScope() {
        val apps = listOf("QQ" to "com.tencent.mobileqq", "微信" to "com.tencent.mm", "音乐" to "com.example.music")
        val first = apps[0]
        assertEquals(listOf(first, apps[1]), AssistantRules.dynamicScope("打开QQ，搜索联系人，然后打开微信，查看聊天列表", apps, first))
        assertEquals(listOf(first), AssistantRules.dynamicScope("打开QQ，搜索微信", apps, first))
        assertNull(AssistantRules.dynamicScope("打开QQ，然后打开不存在的应用", apps, first))
        assertEquals(listOf(first), AssistantRules.dynamicScope("打开QQ，在搜索页面查找联系人", apps, first))
    }
}

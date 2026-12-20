/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import org.junit.Assert.*
import org.junit.Test

class AssistantRulesTest {
    @Test fun installedAliasesOnly() {
        val apps = listOf("QQ" to "com.tencent.mobileqq", "抖音" to "com.ss.android.ugc.aweme")
        assertEquals("com.tencent.mobileqq", AssistantRules.app("打开QQ，给小明打个招呼", apps)?.second)
        assertEquals("com.ss.android.ugc.aweme", AssistantRules.app("Open Douyin", apps)?.second)
        assertNull(AssistantRules.app("打开微信", apps))
    }
    @Test fun explicitRecipient() {
        assertEquals("小明", AssistantRules.recipient("打开QQ，给小明打个招呼"))
        assertEquals("Alex", AssistantRules.recipient("Open QQ, say hi to Alex"))
        assertNull(AssistantRules.recipient("回复当前聊天"))
    }
    @Test fun videoProgressMustBeExplicit() {
        assertEquals(1f, AssistantRules.playbackFraction("视频进度", 100f, 0f, 100f)!!, .0001f)
        assertNull(AssistantRules.playbackFraction("loading", 100f, 0f, 100f))
        assertNull(AssistantRules.playbackFraction("playback progress", 10f, 0f, 0f))
    }
    @Test fun sendLabelMustBeExact() {
        assertTrue(AssistantRules.isSendLabel("发送"))
        assertTrue(AssistantRules.isSendLabel("Send"))
        assertFalse(AssistantRules.isSendLabel("发送验证码"))
        assertTrue(AssistantRules.looksSensitive("请提供验证码"))
    }
    @Test fun commonCommandRouting() {
        val apps = listOf("QQ" to "com.tencent.mobileqq", "微信" to "com.tencent.mm")
        val app = AssistantRules.commandApp("打开微信给小明发送“打开 QQ”", apps)
        assertEquals("com.tencent.mm", app?.second)
        assertEquals("打开微信，给小明发送“打开 QQ”", AssistantRules.canonicalCommand("打开微信给小明发送“打开 QQ”", app))
        assertNull(AssistantRules.commandApp("打开不存在的应用，给小明发送“QQ”", apps))
        assertEquals("小明", AssistantRules.recipient("打开微信，给小明发条消息：收到"))
        assertEquals("收到", AssistantRules.localMessage("打开微信，给小明发条消息：收到"))
        assertEquals("你好", AssistantRules.localMessage("打开QQ，给小明发送“你好”"))
        assertEquals("收到", AssistantRules.localMessage("打开QQ，给小明回复“收到”"))
        assertNull(AssistantRules.localMessage("打开QQ，给小明不要发送“你好”"))
        assertTrue(DeviceIntent.isCommand("打开微信"))
        assertFalse(DeviceIntent.isCommand("如何打开微信？"))
    }
    @Test fun explicitUiPlanUsesQuotedLiterals() {
        val steps = ExplicitUiPlan.parse("打开微信，然后点击“搜索”，然后输入“天气”")!!
        assertEquals(listOf(UiKind.CLICK, UiKind.INPUT), steps.map { it.kind })
        assertEquals("搜索", steps[0].text)
        assertEquals("天气", steps[1].text)
        assertNull(ExplicitUiPlan.parse("打开微信，然后点击搜索"))
        assertNull(ExplicitUiPlan.parse("打开微信，然后点击“搜索”，然后发送消息"))
        assertNull(ExplicitUiPlan.parse("打开微信，然后点击“搜索”，然后打开QQ"))
    }
    @Test fun shortNameMessaging() {
        val apps = listOf("QQ" to "com.tencent.mobileqq")
        val command = "打开qq给lyx发个消息"
        val target = AssistantRules.commandApp(command, apps)
        val canonical = AssistantRules.canonicalCommand(command, target)
        assertEquals("com.tencent.mobileqq", target?.second)
        assertEquals("打开QQ，给lyx发个消息", canonical)
        assertEquals("lyx", AssistantRules.recipient(canonical))
        assertTrue(AssistantRules.hasMessageIntent(canonical))
        assertTrue(AssistantRules.needsMessageContent(canonical))
        assertEquals("lyx(11.28)", AssistantRules.recipient("打开QQ，给lyx(11.28)发个消息"))
        assertEquals("你好", AssistantRules.localMessage("打开QQ，给lyx发个消息“你好”"))
        assertFalse(AssistantRules.needsMessageContent("打开QQ，给lyx发个消息“你好”"))
        assertEquals(1, ContactNameMatcher.rank("lyx", "lyx(11.28)"))
        assertEquals(-2, ContactNameMatcher.choose("lyx", listOf("lyx(11.28)", "lyx(12.01)")))
    }
    @Test fun contactSimilarityThreshold() {
        assertEquals(80, ContactNameMatcher.similarity("alice", "alixe"))
        assertEquals(1, ContactNameMatcher.rank("alice", "alixe"))
        assertEquals(0, ContactNameMatcher.rank("alex", "alix"))
        assertEquals(-2, ContactNameMatcher.choose("alice", listOf("alixe", "alice1")))
        assertEquals(100, ContactNameMatcher.similarity("lyx", "lyx(11.28)"))
    }
}

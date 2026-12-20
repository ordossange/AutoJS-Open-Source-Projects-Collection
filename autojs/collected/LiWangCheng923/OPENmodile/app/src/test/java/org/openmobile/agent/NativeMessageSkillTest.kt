/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import org.junit.Assert.*
import org.junit.Test

class NativeMessageSkillTest {
    @Test fun crossAppMessageUsesLiteralSkill() {
        val raw="打开QQ，然后找到小明，给他发你好"
        val simple=ReplyIntent.parse(raw)!!
        assertEquals(ReplyIntent.QQ,simple.pkg)
        assertEquals("小明",simple.contact)
        assertEquals("你好",simple.literal)
        val plan=NativeMessageSkill.plan(simple,raw)
        assertEquals("qq-send-message",plan.id(simple.pkg))
        assertFalse(plan.needsModel())
    }
    @Test fun draftOnlyRouteDoesNotBecomeOrdinaryChat() {
        val raw="把输入框里的文字发出去"
        assertEquals(ContextIntent.Kind.SEND_DRAFT,ContextIntent.classify(raw))
        assertTrue(ContextIntent.device(ContextIntent.classify(raw)))
        val plan=NativeMessageSkill.plan(ReplyIntent.forKnownContact("QA",ReplyIntent.QQ,"hello")!!,raw)
        assertEquals(NativeMessageSkill.Body.DRAFT,plan.body)
        assertFalse(plan.needsModel())
    }
    @Test fun techniqueMustRemainUsableAndUnknownNeverRepeats() {
        assertEquals("tap",NativeMessageSkill.preferredMethod(ReplyIntent.QQ,true,true,true,null))
        assertEquals("click",NativeMessageSkill.preferredMethod(ReplyIntent.QQ,true,false,true,"tap"))
        assertFalse(NativeMessageSkill.canFallback(true,true,true))
        assertFalse(NativeMessageSkill.canFallback(false,false,true))
    }
    @Test fun literalContentNotUsedAsNavigationGoal() {
        val p=ReplyIntent.parse("微信上给小明发送：打开QQ")!!
        assertEquals(ReplyIntent.WECHAT,p.pkg)
        assertEquals("打开QQ",NativeMessageSkill.plan(p,"微信上给小明发送：打开QQ").localText)
    }
}

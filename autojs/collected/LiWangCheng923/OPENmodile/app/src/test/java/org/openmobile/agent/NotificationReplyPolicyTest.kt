/* 免责声明：仅供个人学习及合法研究。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import org.junit.Assert.*
import org.junit.Test

class NotificationReplyPolicyTest {
    @Test fun directReplyRequiresStructuredSingleContact() {
        assertTrue(NotificationReplyPolicy.directIdentity("lyx",true,"lyx",listOf("lyx"),true))
        assertFalse(NotificationReplyPolicy.directIdentity("lyx",false,"lyx",listOf("lyx"),true))
        assertFalse(NotificationReplyPolicy.directIdentity("lyx",true,"lyx",listOf("lyx","小明"),true))
        assertFalse(NotificationReplyPolicy.directIdentity("lyx",true,"lyx",listOf("lyx"),false))
    }
    @Test fun noDirectReplyOnWrongAction() {
        assertTrue(NotificationReplyPolicy.replyAction(1,"回复",1,1,true,true,false))
        assertFalse(NotificationReplyPolicy.replyAction(2,"回复",1,1,true,true,false))
        assertFalse(NotificationReplyPolicy.replyAction(1,"回复",1,1,true,true,true))
    }
    @Test fun exactNotificationOnly() {
        val now=1800000000000L
        val pkg=ReplyIntent.QQ
        assertTrue(NotificationReplyPolicy.eligible(pkg,pkg,true,false,false,now-1,now,"lyx","lyx"))
        assertFalse(NotificationReplyPolicy.eligible(pkg,pkg,true,false,false,now-1,now,"lyx","lyx (同学)"))
        assertFalse(NotificationReplyPolicy.eligible(pkg,pkg,true,true,false,now-1,now,"lyx","lyx"))
        assertFalse(NotificationReplyPolicy.eligible(pkg,pkg,true,false,false,now-NotificationReplyPolicy.MAX_AGE_MS-1,now,"lyx","lyx"))
    }
    @Test fun duplicateNotificationIdentityRejected() {
        assertEquals(-2,NotificationReplyPolicy.uniqueIndex(listOf(true,true)))
        assertEquals(0,NotificationReplyPolicy.uniqueIndex(listOf(true,false)))
        assertEquals(-1,NotificationReplyPolicy.uniqueIndex(emptyList()))
    }
}

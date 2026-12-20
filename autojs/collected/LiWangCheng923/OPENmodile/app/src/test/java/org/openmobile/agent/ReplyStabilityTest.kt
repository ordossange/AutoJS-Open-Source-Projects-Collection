/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import org.junit.Assert.*
import org.junit.Test

class ReplyStabilityTest {
    @Test fun stoppedDoesNotDispatch() {
        val t=ReplyTaskTrace(1,1000,0)
        t.finish(10,ReplyTaskTrace.STOP,"stop")
        assertFalse(t.dispatch(11))
    }
    @Test fun postDispatchStopRecordsUnknown() {
        val t=ReplyTaskTrace(1,1000,0)
        assertTrue(t.dispatch(1))
        assertFalse(t.dispatch(2))
        t.finish(20,ReplyTaskTrace.STOP,"stop")
        assertEquals(ReplyTaskTrace.UNKNOWN,t.outcome())
    }
    @Test fun newMessageIsRequired() {
        val expected="self\u0000hello"
        val prior="other\u0000hi"
        assertEquals(ReplyEvidence.LOCAL_CONFIRMED,ReplyEvidence.verifyTail(true,true,listOf(prior),listOf(prior,expected),expected,false))
        assertEquals(ReplyEvidence.UNKNOWN,ReplyEvidence.verifyTail(true,true,listOf(prior,expected),listOf(prior,expected),expected,false))
    }
    @Test fun locatorChangeIsInvalid() {
        assertFalse(ReplyPathPolicy.locator(listOf(1,2),"old","class",listOf(1,2),"new","class"))
        assertTrue(ReplyPathPolicy.locator(listOf(1,2),"old","class",listOf(1,2),"old","class"))
    }
}

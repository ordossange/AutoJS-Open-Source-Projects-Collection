/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent
import org.junit.Assert.*
import org.junit.Test
class ContextIntentTest {
    @Test fun pronounsRouteToExecution(){
        assertEquals(ContextIntent.Kind.REPLY_REF,ContextIntent.classify("帮我回复他"))
        assertEquals(ContextIntent.Kind.REPLY_PREVIOUS,ContextIntent.classify("给刚才那个人发条消息"))
        assertEquals(ContextIntent.Kind.SCREEN_MESSAGES,ContextIntent.classify("他刚才说了什么？"))
    }
    @Test fun noGuessWhenCurrentChatUnknown(){
        assertNull(ContextIntent.selectTarget(ContextIntent.Kind.REPLY_REF,ReplyIntent.QQ,"",false,1000,ReplyIntent.WECHAT,"old",null))
        assertEquals("old",ContextIntent.selectTarget(ContextIntent.Kind.REPLY_REF,"com.browser","",false,1000,ReplyIntent.WECHAT,"old",null)?.name)
    }
    @Test fun completeOrDispatchedTaskCannotResume(){
        assertFalse(ContextIntent.canResumeNamed("completed",false,1000,"lyx",ReplyIntent.QQ))
        assertFalse(ContextIntent.canResumeNamed("unknown",true,1000,"lyx",ReplyIntent.QQ))
        assertTrue(ContextIntent.canResumeNamed("paused",false,1000,"lyx",ReplyIntent.QQ))
    }
    @Test fun retryAliasesUseDeviceRoute(){
        for(text in listOf("重新尝试","重试","再试一次","重试刚才的任务","try again")){
            assertEquals(ContextIntent.Kind.CONTINUE,ContextIntent.classify(text))
            assertTrue(ContextIntent.device(ContextIntent.classify(text)))
        }
        assertFalse(ContextIntent.device(ContextIntent.classify("不要重试")))
    }
    @Test fun confirmedRecheckDoesNotMarkNewDispatch(){
        val trace=ReplyTaskTrace(1,0,0)
        trace.rechecked(1)
        assertTrue(trace.verified())
        assertFalse(trace.dispatched())
        trace.finish(2,ReplyTaskTrace.OK,"rechecked")
        assertEquals(ReplyTaskTrace.OK,trace.outcome())
    }
}

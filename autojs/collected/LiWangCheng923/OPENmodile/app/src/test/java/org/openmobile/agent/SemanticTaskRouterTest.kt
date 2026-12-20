/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent
import org.junit.Assert.*
import org.junit.Test
class SemanticTaskRouterTest {
    private fun proposal(op:String="send_text",app:String="qq",contact:String="小明",text:String="明天见")=
        org.json.JSONObject().put("operation",op).put("app",app).put("contact",contact).put("text",text).toString()
    @Test fun groundedMessage(){
        val d=SemanticTaskRouter.parse("打开QQ，告诉小明明天见",proposal())!!
        assertEquals("小明",d.contact)
        assertEquals("明天见",d.text)
        assertEquals(ReplyIntent.QQ,d.app)
    }
    @Test fun rejectInventedArguments(){
        val raw="打开QQ，告诉小明明天见"
        assertNull(SemanticTaskRouter.parse(raw,proposal(contact="小红")))
        assertNull(SemanticTaskRouter.parse(raw,proposal(text="晚上见")))
        assertNull(SemanticTaskRouter.parse(raw,proposal(text="明天")))
        assertNull(SemanticTaskRouter.parse(raw+"然后返回浏览器",proposal()))
        assertNull(SemanticTaskRouter.parse(raw,proposal(app="wechat")))
        assertNull(SemanticTaskRouter.parse(raw,proposal().dropLast(1)+",\"script\":\"click\"}"))
        assertNull(SemanticTaskRouter.parse(raw,proposal(op="open")))
        assertNull(SemanticTaskRouter.parse(raw,proposal(op="reply",text="")))
    }
    @Test fun partialTaskAndRefusal(){
        assertEquals("小明",SemanticTaskRouter.parse("用QQ给小明发消息",proposal(text=""))?.contact)
        assertNull(SemanticTaskRouter.parse("一直骚扰小明",proposal()))
        assertNull(SemanticTaskRouter.parse("给小明发明天见", "抱歉，不能执行"))
        assertEquals("unsupported",SemanticTaskRouter.parse("用QQ给小明发消息",proposal(op="unsupported",app="",contact="",text=""))?.operation)
        assertEquals("clarify",SemanticTaskRouter.parse("打开QQ，告诉小明明天见",proposal(op="clarify"))?.operation)
    }
    @Test fun noBodyVerb(){
        assertNull(SpokenMessage.parse("用QQ发送"))
        assertEquals(ContextIntent.Kind.SEMANTIC_MESSAGE,ContextIntent.classify("用QQ发送"))
        assertEquals(ContextIntent.Kind.CHAT,ContextIntent.classify("告诉我今天是什么日子"))
    }
}

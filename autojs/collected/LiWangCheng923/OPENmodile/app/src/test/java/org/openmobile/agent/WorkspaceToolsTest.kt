/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import org.junit.Assert.*
import org.junit.Test

class WorkspaceToolsTest {
    @Test fun pricingUsesMillionTokenUnits() {
        assertEquals(5.0,WorkspaceTools.estimate(1_000_000,1_000_000,2.0,3.0)!!,0.000001)
        assertNull(WorkspaceTools.estimate(0,0,2.0,3.0))
        assertNull(WorkspaceTools.estimate(1,2,null,3.0))
        assertNull(WorkspaceTools.estimate(1,2,-1.0,3.0))
    }
    @Test fun exportPreservesConversationText() {
        val c=Conversation(profileId="local",title="测试")
        val md=WorkspaceTools.exportMarkdown(c,listOf(Message(role="user",text="你好\n世界",profileId="local")))
        assertTrue(md.startsWith("# 测试"))
        assertTrue(md.contains("你好\n世界"))
        assertEquals("新对话",WorkspaceTools.title("  "))
    }
}

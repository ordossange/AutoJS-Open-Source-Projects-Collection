/* SPDX-License-Identifier: Apache-2.0 */
/* 免责声明：仅供个人学习、技术研究及合法用途。 */
package org.openmobile.agent
import org.junit.Test
import org.junit.Assert.*
class GoalProtocolTest {
    @Test fun planAndAction() {
        val frame = GoalFrame.parse("""{"plan":[{"package":"com.example.app","goal":"find item"}],"action":"click","node":0}""",1)
        assertNotNull(frame)
        assertEquals("find item",frame!!.plan!!.first().goal)
        assertEquals("click",frame.decision!!.action)
    }
    @Test fun checksReferences() {
        assertNotNull(GoalFrame.parse("""{"action":"checkpoint","nodes":[0],"result":"visible item"}""",1))
        assertNull(GoalFrame.parse("""{"action":"checkpoint","nodes":[1],"result":"invalid"}""",1))
        assertNull(GoalFrame.parse("""{"action":"checkpoint","nodes":[0,0],"result":"duplicate"}""",1))
        assertNull(GoalFrame.parse("""{"action":"checkpoint","nodes":[0.5],"result":"invalid"}""",1))
        assertNull(GoalFrame.parse("""{"action":"checkpoint","result":"no evidence"}""",1))
        assertNotNull(GoalFrame.parse("""{"action":"checkpoint","input_evidence":true,"result":"entered"}""",0))
    }
    @Test fun rejectsExtraFields() {
        assertNull(GoalFrame.parse("""{"plan":[{"package":"com.example.app","goal":"find","extra":"bad"}],"action":"back"}""",1))
        assertNull(GoalFrame.parse("""{"action":"checkpoint","nodes":[0],"result":"visible","unknown":true}""",1))
        assertNull(GoalFrame.parse("""{"action":"checkpoint","nodes":[0],"result":"visible"} extra""",1))
    }
    @Test fun ocrAndReview() {
        val frame=GoalFrame.parse("""{"action":"checkpoint","ocr_quote":"visible text","result":"observed"}""",0)
        assertEquals("visible text",frame!!.ocrQuote)
        assertNotNull(GoalReview.parse("""{"status":"supported","reason":"observations support outcome"}"""))
        assertNull(GoalReview.parse("""{"status":"success","reason":"not allowed"}"""))
        assertNull(GoalReview.parse("""{"status":"supported","reason":"x","action":"click"}"""))
        assertNull(GoalReview.parse("""{"status":"missing","reason":""}"""))
    }
    @Test fun checkpointWithNextAction() {
        val frame=GoalFrame.parse("""{"action":"checkpoint","nodes":[0],"result":"found","next":{"action":"open","package":"com.example.notes"}}""",1)
        assertTrue(frame!!.checkpoint)
        assertEquals("open",frame.decision!!.action)
        assertNull(GoalFrame.parse("""{"action":"checkpoint","nodes":[0],"result":"found","next":{"action":"click","node":1}}""",1))
        assertNull(GoalFrame.parse("""{"action":"checkpoint","nodes":[0],"result":"found","next":{"action":"tap","x":100,"y":100}}""",1))
        assertFalse(GoalFrame.parse("""{"action":"back"}""",1)!!.checkpoint)
    }
}

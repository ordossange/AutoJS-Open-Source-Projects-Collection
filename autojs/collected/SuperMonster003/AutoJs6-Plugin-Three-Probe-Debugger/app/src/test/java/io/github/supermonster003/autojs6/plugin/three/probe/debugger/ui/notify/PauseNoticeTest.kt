package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.notify

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PauseSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.SessionSnapshot
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Test

/**
 * Which pause notices a runtime snapshot asks for (roadmap P4.3, decision T149): only debugging sessions, one per paused
 * thread, the newest stops first and at most four; the tag names the session and the thread, the fingerprint changes
 * with every new stop.
 * zh-CN: 运行时快照需要哪些暂停通知 (路线图 P4.3, 决策 T149): 只看正在调试的会话, 每个暂停的线程一条, 最新的停下优先, 至多四条; 标签包含会话与线程,
 * 指纹随每次新的停下而变化.
 */
class PauseNoticeTest {

    @Test
    fun `paused threads of debugging sessions become notices, newest first`() {
        val snapshot = RuntimeSnapshot(
            sessions = listOf(
                session(1, SessionSnapshot.PHASE_DEBUGGING, pause(2, serial = 3, source = "main.js", line = 12), pause(5, serial = 1)),
                session(2, SessionSnapshot.PHASE_IDLE, pause(1, serial = 9)),
                session(3, SessionSnapshot.PHASE_DEBUGGING, pause(1, serial = 2, ui = true, autoContinueAt = 5_000L)),
            ),
        )
        val notices = PauseNotice.of(snapshot)
        assertEquals(listOf("pause-s1-t2", "pause-s3-t1", "pause-s1-t5"), notices.map { it.tag })
        assertEquals("main.js:12", notices[0].location)
        assertEquals("script-1", notices[0].scriptName)
        assertEquals("editor-3", notices[1].clientName)
        assertNull(notices[2].location)
    }

    @Test
    fun `at most four notices, the oldest stops are left out`() {
        val pauses = (1..6).map { pause(it, serial = it.toLong()) }.toTypedArray()
        val notices = PauseNotice.of(RuntimeSnapshot(sessions = listOf(session(7, SessionSnapshot.PHASE_DEBUGGING, *pauses))))
        assertEquals(PauseNotice.MAX_NOTICES, notices.size)
        assertEquals(listOf(6, 5, 4, 3), notices.map { it.pause.threadId })
    }

    @Test
    fun `a location without a line keeps the source name`() {
        val notice = PauseNotice.of(RuntimeSnapshot(sessions = listOf(session(1, SessionSnapshot.PHASE_DEBUGGING, pause(1, serial = 1, source = "lib.js")))))
        assertEquals("lib.js", notice.single().location)
    }

    @Test
    fun `a new stop of the same thread changes the fingerprint`() {
        val first = PauseNotice(1, "a.js", null, pause(1, serial = 1, source = "a.js", line = 3))
        val again = PauseNotice(1, "a.js", null, pause(1, serial = 1, source = "a.js", line = 3))
        val next = PauseNotice(1, "a.js", null, pause(1, serial = 2, source = "a.js", line = 4))
        assertEquals(first.fingerprint, again.fingerprint)
        assertNotEquals(first.fingerprint, next.fingerprint)
        assertEquals(first.tag, next.tag)
    }

    private fun session(id: Int, phase: String, vararg pauses: PauseSnapshot) = SessionSnapshot(
        id = id,
        transport = SessionSnapshot.TRANSPORT_LOOPBACK,
        clientName = "editor-$id",
        phase = phase,
        scriptName = "script-$id",
        pauses = pauses.toList(),
    )

    private fun pause(thread: Int, serial: Long, source: String? = null, line: Int? = null, ui: Boolean = false, autoContinueAt: Long? = null) =
        PauseSnapshot(threadId = thread, serial = serial, reason = "breakpoint", sourceName = source, line = line, uiThread = ui, autoContinueAt = autoContinueAt)

}

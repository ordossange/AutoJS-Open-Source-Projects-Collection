package io.github.supermonster003.autojs6.plugin.three.probe.debugger.server

import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The runtime snapshot the plugin's screens read across processes (roadmap P4.1, decision T145): it survives the JSON
 * round trip, carries what the status page shows and never a token or a pairing key digest; and the layering of the
 * host's configuration overrides that a settings reload keeps (roadmap P4.2, decision T147).
 * zh-CN: 插件界面跨进程读取的运行时快照 (路线图 P4.1, 决策 T145): 经 JSON 往返后不变, 包含状态页显示的内容, 绝不包含令牌或配对密钥摘要; 以及重新
 * 加载设置时保留的宿主配置覆盖的叠加规则 (路线图 P4.2, 决策 T147).
 */
class RuntimeSnapshotTest {

    private val status = ServerStatus(
        state = DebugAdapterContract.STATE_RUNNING,
        dapPort = 8347,
        relayPort = 8348,
        bindScope = DebugAdapterContract.BIND_SCOPE_LAN,
        tokenMode = false,
        endpoints = listOf("127.0.0.1:8347", "192.168.1.20:8347"),
        startedAt = 42L,
    )

    private val client = PairedClient(
        id = "c1",
        keyDigest = "a".repeat(64),
        address = "192.168.1.30",
        clientId = "vscode",
        clientName = "Visual Studio Code",
        firstPairedAt = 10L,
        lastSeenAt = 20L,
    )

    private val session = SessionSnapshot(
        id = 3,
        transport = SessionSnapshot.TRANSPORT_LAN,
        address = "192.168.1.30",
        clientName = "Visual Studio Code",
        phase = SessionSnapshot.PHASE_DEBUGGING,
        scriptName = "main.js",
        engine = "rhino",
        pauses = listOf(PauseSnapshot(threadId = 1, serial = 4, reason = "breakpoint", sourceName = "main.js", line = 8, uiThread = true, autoContinueAt = 99L)),
    )

    @Test
    fun `a snapshot survives the JSON round trip`() {
        val snapshot = RuntimeSnapshot.of(status, hostConnected = true, sessions = listOf(session), paired = listOf(client))
        assertEquals(snapshot, RuntimeSnapshot.decode(snapshot.encode()))
        assertTrue(snapshot.isRunning)
        assertTrue(snapshot.hostConnected)
        assertEquals(PairedSnapshot("c1", "Visual Studio Code", "192.168.1.30", 10L, 20L), snapshot.paired.single())
    }

    /**
     * Q160 A (decision T174): the pending pairing request reaches the home page with the snapshot.
     * zh-CN: Q160 A (决策 T174): 待确认的配对请求随快照到达首页.
     */
    @Test
    fun `a pending pairing request survives the JSON round trip`() {
        val request = PairingRequest(7, "Visual Studio Code", "192.168.1.31", 1_000_000L)
        val snapshot = RuntimeSnapshot.of(status, hostConnected = true, sessions = listOf(session), paired = emptyList(), pairing = request)
        assertEquals(request, RuntimeSnapshot.decode(snapshot.encode())?.pairing)
        assertNull(RuntimeSnapshot.decode(RuntimeSnapshot.of(status, hostConnected = true, sessions = emptyList(), paired = emptyList()).encode())?.pairing)
    }

    @Test
    fun `the snapshot carries no key digest`() {
        val text = RuntimeSnapshot.of(status, hostConnected = true, sessions = emptyList(), paired = listOf(client)).encode()
        assertFalse(text.contains("a".repeat(64)))
        assertFalse(text.contains("keyDigest"))
        assertFalse(text.contains("token\""))
    }

    @Test
    fun `a paired client without a name shows its client id`() {
        val snapshot = PairedSnapshot.of(client.copy(clientName = " "))
        assertEquals("vscode", snapshot.name)
    }

    @Test
    fun `unknown keys and broken text are tolerated`() {
        assertEquals(RuntimeSnapshot(dapPort = 1), RuntimeSnapshot.decode("""{"dapPort":1,"future":true}"""))
        assertNull(RuntimeSnapshot.decode("not json"))
    }

    @Test
    fun `later overrides win field by field`() {
        val host = ServerConfigOverrides(dapPort = 9000, bindScope = DebugAdapterContract.BIND_SCOPE_LAN, hostLabel = "AutoJs6")
        val update = ServerConfigOverrides(dapPort = 9100, tokenMode = true)
        assertEquals(
            ServerConfigOverrides(dapPort = 9100, bindScope = DebugAdapterContract.BIND_SCOPE_LAN, tokenMode = true, hostLabel = "AutoJs6"),
            host.then(update),
        )
        assertEquals(host, host.then(ServerConfigOverrides()))
    }

}

package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/**
 * The pure rules of the status page (roadmap P4.1, decision T146): which guidance shows first for each combination of
 * AutoJs6 and the listener state, the LAN endpoints behind the QR code, the `adb forward` commands and the countdown of
 * a paused UI thread.
 * zh-CN: 状态页的纯规则 (路线图 P4.1, 决策 T146): AutoJs6 与监听状态的各种组合下优先显示哪条引导, 二维码对应的局域网端点, `adb forward`
 * 命令, 以及暂停的界面线程的倒计时.
 */
class StatusRulesTest {

    private val required = 6641L

    private val current = HostPackage(installed = true, versionCode = required)

    @Test
    fun `AutoJs6 comes first, then its version`() {
        val running = RuntimeSnapshot(state = DebugAdapterContract.STATE_RUNNING)
        assertEquals(StatusProblem.HOST_MISSING, StatusRules.problem(HostPackage(false), running, required))
        assertEquals(StatusProblem.HOST_TOO_OLD, StatusRules.problem(HostPackage(true, required - 1), running, required))
        assertEquals(StatusProblem.NONE, StatusRules.problem(HostPackage(true, required + 10), running, required))
    }

    @Test
    fun `no snapshot yet means the page is still connecting to the service`() {
        assertEquals(StatusProblem.CONNECTING, StatusRules.problem(current, null, required))
    }

    @Test
    fun `every listener state has its own guidance`() {
        fun problem(state: String, hostAvailable: Boolean = true, lastErrorCode: String? = null) =
            StatusRules.problem(current, RuntimeSnapshot(state = state, hostAvailable = hostAvailable, lastErrorCode = lastErrorCode), required)

        assertEquals(StatusProblem.NONE, problem(DebugAdapterContract.STATE_RUNNING))
        assertEquals(StatusProblem.HOST_UNAVAILABLE, problem(DebugAdapterContract.STATE_RUNNING, hostAvailable = false))
        assertEquals(StatusProblem.STARTING, problem(DebugAdapterContract.STATE_STARTING))
        assertEquals(StatusProblem.STARTING, problem(DebugAdapterContract.STATE_STOPPING))
        assertEquals(StatusProblem.FAILED, problem(DebugAdapterContract.STATE_FAILED, lastErrorCode = DebugAdapterContract.ERROR_PORT_IN_USE))
        assertEquals(StatusProblem.SERVICE_OFF, problem(DebugAdapterContract.STATE_STOPPED))
        assertEquals(StatusProblem.SERVICE_OFF, problem(DebugAdapterContract.STATE_STOPPED, lastErrorCode = DebugAdapterContract.REASON_HOST_SHUTDOWN))
        assertEquals(StatusProblem.USER_STOPPED, problem(DebugAdapterContract.STATE_STOPPED, lastErrorCode = DebugAdapterContract.REASON_USER_REQUEST))
    }

    @Test
    fun `only the LAN endpoints of a running listener get a QR code`() {
        val endpoints = listOf("127.0.0.1:8347", "192.168.1.20:8347", "10.0.2.15:8347")
        assertEquals(
            listOf("192.168.1.20:8347", "10.0.2.15:8347"),
            StatusRules.lanEndpoints(RuntimeSnapshot(state = DebugAdapterContract.STATE_RUNNING, endpoints = endpoints)),
        )
        assertEquals(emptyList<String>(), StatusRules.lanEndpoints(RuntimeSnapshot(state = DebugAdapterContract.STATE_STOPPED, endpoints = endpoints)))
        assertEquals(emptyList<String>(), StatusRules.lanEndpoints(null))
    }

    @Test
    fun `adb forward covers the relay only while it listens`() {
        assertEquals(
            listOf("adb forward tcp:8347 tcp:8347", "adb forward tcp:8348 tcp:8348"),
            StatusRules.adbForwardCommands(8347, 8348),
        )
        assertEquals(listOf("adb forward tcp:9000 tcp:9000"), StatusRules.adbForwardCommands(9000, 0))
        assertEquals(emptyList<String>(), StatusRules.adbForwardCommands(0, 0))
    }

    @Test
    fun `the countdown rounds up and stops at zero`() {
        assertNull(StatusRules.secondsLeft(null, 1_000L))
        assertEquals(5L, StatusRules.secondsLeft(10_000L, 5_000L))
        assertEquals(5L, StatusRules.secondsLeft(10_000L, 5_001L))
        assertEquals(1L, StatusRules.secondsLeft(10_000L, 9_999L))
        assertEquals(0L, StatusRules.secondsLeft(10_000L, 10_000L))
        assertEquals(0L, StatusRules.secondsLeft(10_000L, 12_000L))
    }

    @Test
    fun `the keep running text follows the maker or the brand`() {
        assertEquals(PhoneSystem.HYPEROS, StatusRules.phoneSystem("Xiaomi", "Xiaomi"))
        assertEquals(PhoneSystem.HYPEROS, StatusRules.phoneSystem("Xiaomi", "Redmi"))
        assertEquals(PhoneSystem.HYPEROS, StatusRules.phoneSystem("unknown", "POCO"))
        assertEquals(PhoneSystem.COLOROS, StatusRules.phoneSystem("OnePlus", "OnePlus"))
        assertEquals(PhoneSystem.COLOROS, StatusRules.phoneSystem("OPPO", "OPPO"))
        assertEquals(PhoneSystem.COLOROS, StatusRules.phoneSystem("realme", "realme"))
        assertEquals(PhoneSystem.OTHER, StatusRules.phoneSystem("Sony", "Sony"))
        assertEquals(PhoneSystem.OTHER, StatusRules.phoneSystem("Google", "google"))
        assertEquals(PhoneSystem.OTHER, StatusRules.phoneSystem(null, null))
    }

}

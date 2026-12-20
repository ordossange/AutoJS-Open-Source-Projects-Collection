package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.settings

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.settings.ListenerSettingsRules.PortInput
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * The port input of the listener settings (roadmap P4.2, decision T147): digits only, within the contract range, and
 * never the port of the other listener; the same limits as `invalid_config` of the runtime, so a saved value always
 * starts.
 * zh-CN: 监听设置的端口输入 (路线图 P4.2, 决策 T147): 只接受数字, 在契约范围内, 且不与另一个监听的端口相同; 与运行时 `invalid_config`
 * 的限制一致, 因此保存的值总能启动.
 */
class ListenerSettingsRulesTest {

    @Test
    fun `ports in the contract range are accepted`() {
        assertEquals(PortInput.Valid(DebugAdapterContract.MIN_PORT), ListenerSettingsRules.port("${DebugAdapterContract.MIN_PORT}", 8348))
        assertEquals(PortInput.Valid(DebugAdapterContract.MAX_PORT), ListenerSettingsRules.port("${DebugAdapterContract.MAX_PORT}", 8348))
        assertEquals(PortInput.Valid(9000), ListenerSettingsRules.port(" 9000 ", 8348))
    }

    @Test
    fun `text, empty input and out of range ports are refused`() {
        val invalid = PortInput.Invalid(R.string.settings_port_invalid)
        listOf("", " ", "80a", "-1", "+8347", "8347.0", "123456", "${DebugAdapterContract.MIN_PORT - 1}", "${DebugAdapterContract.MAX_PORT + 1}", "0").forEach {
            assertEquals("input [$it]", invalid, ListenerSettingsRules.port(it, 8348))
        }
    }

    @Test
    fun `the port of the other listener is refused`() {
        assertEquals(PortInput.Invalid(R.string.settings_port_same), ListenerSettingsRules.port("8348", 8348))
    }

    /**
     * Q160 A (decision T175): only the switch from loopback to the LAN checks the notifications; turned-off notifications
     * come before a turned-off channel.
     * zh-CN: Q160 A (决策 T175): 只有从回环切到局域网时检查通知; 通知关闭先于通道关闭.
     */
    @Test
    fun `switching to the LAN checks the notifications and the pairing channel`() {
        val loopback = DebugAdapterContract.BIND_SCOPE_LOOPBACK
        val lan = DebugAdapterContract.BIND_SCOPE_LAN
        assertEquals(LanPairingIssue.NOTIFICATIONS_OFF, ListenerSettingsRules.lanPairingIssue(loopback, lan, notificationsGranted = false, channelBlocked = true))
        assertEquals(LanPairingIssue.CHANNEL_OFF, ListenerSettingsRules.lanPairingIssue(loopback, lan, notificationsGranted = true, channelBlocked = true))
        assertEquals(LanPairingIssue.NONE, ListenerSettingsRules.lanPairingIssue(loopback, lan, notificationsGranted = true, channelBlocked = false))
        assertEquals("staying on the LAN", LanPairingIssue.NONE, ListenerSettingsRules.lanPairingIssue(lan, lan, notificationsGranted = false, channelBlocked = true))
        assertEquals("back to loopback", LanPairingIssue.NONE, ListenerSettingsRules.lanPairingIssue(lan, loopback, notificationsGranted = false, channelBlocked = true))
    }

}

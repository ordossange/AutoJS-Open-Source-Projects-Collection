package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.settings

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ComposeTestActivity
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.ProbeAppTheme
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.ScreenChecks
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.ClassRule
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestRule
import org.junit.runner.RunWith
import java.util.concurrent.CopyOnWriteArrayList

/**
 * Q160 A (decision T175): the hint after the listener switched to the LAN while the pairing question cannot pop up. Turned
 * off notifications offer "Allow", a turned-off `dap_pairing` channel names the category and offers the notification
 * settings; "Later" closes without acting. No text is cut in either theme.
 * zh-CN: Q160 A (决策 T175): 监听切到局域网而配对询问无法弹出时的提示. 通知关闭时给出 "允许", `dap_pairing` 通道关闭时写出类别名并给出通知设置;
 * "稍后" 关闭而不做任何事. 两种主题下文字都不被截断.
 */
@RunWith(AndroidJUnit4::class)
class LanCheckDialogDeviceTest {

    @get:Rule
    val compose = createAndroidComposeRule<ComposeTestActivity>()

    private val calls = CopyOnWriteArrayList<String>()

    private var issue by mutableStateOf<LanPairingIssue?>(null)

    private var dark by mutableStateOf(false)

    @Before
    fun setUp() {
        ScreenChecks.settleOrientation(compose) { compose.activity }
    }

    private fun show() {
        compose.setContent {
            ProbeAppTheme(ScreenChecks.palette(dark)) {
                // The settings screen under the dialog; an empty activity root would measure 0 wide. zh-CN: 对话框下面的设置页; 空的 Activity 根宽度为 0.
                Surface(Modifier.fillMaxSize()) { }
                issue?.let { LanCheckDialog(it, onDismissRequest = { calls += "later"; issue = null }, onConfirm = { calls += "confirm ${it.name}"; issue = null }) }
            }
        }
    }

    @Test
    fun eachIssueHasItsTextAndItsButton() {
        show()
        for ((current, message, confirm) in listOf(
            Triple(LanPairingIssue.NOTIFICATIONS_OFF, text(R.string.settings_lan_check_notifications), text(R.string.status_notifications_allow)),
            Triple(LanPairingIssue.CHANNEL_OFF, text(R.string.settings_lan_check_channel, text(R.string.pairing_channel_name)), text(R.string.settings_lan_check_open)),
        )) {
            issue = current
            compose.onNodeWithTag("probe.dialog.lanCheck").assertIsDisplayed()
            compose.onNodeWithTag("probe.dialog.lanCheck.message").assertTextEquals(message)
            compose.onNodeWithTag("probe.dialog.lanCheck.confirm").assertTextEquals(confirm)
            compose.onNodeWithTag("probe.dialog.lanCheck.confirm").performClick()
            compose.waitForIdle()
            compose.onNodeWithTag("probe.dialog.lanCheck").assertDoesNotExist()
        }
        issue = LanPairingIssue.CHANNEL_OFF
        compose.onNodeWithTag("probe.dialog.lanCheck.cancel").assertTextEquals(text(R.string.update_later)).performClick()
        compose.waitForIdle()
        assertEquals(listOf("confirm NOTIFICATIONS_OFF", "confirm CHANNEL_OFF", "later"), calls.toList())
    }

    @Test
    fun noTextIsCutInEitherTheme() {
        show()
        for (isDark in listOf(false, true)) {
            dark = isDark
            for (current in listOf(LanPairingIssue.NOTIFICATIONS_OFF, LanPairingIssue.CHANNEL_OFF)) {
                issue = current
                ScreenChecks.assertNoTextCut(compose, "lan-check ${current.name} dark=$isDark")
            }
        }
    }

    private fun text(id: Int, vararg args: Any): String = compose.activity.getString(id, *args)

    companion object {

        /** Landscape runs freeze the display before any activity starts. zh-CN: 横屏运行在任何 Activity 启动之前固定显示方向. */
        @get:ClassRule
        @JvmStatic
        val orientation: TestRule = ScreenChecks.orientation()

    }

}

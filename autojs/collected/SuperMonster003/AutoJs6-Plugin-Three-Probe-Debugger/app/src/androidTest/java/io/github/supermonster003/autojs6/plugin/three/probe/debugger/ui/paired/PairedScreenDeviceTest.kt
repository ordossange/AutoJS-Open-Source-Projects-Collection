package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.paired

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ComposeTestActivity
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairedSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.ProbeAppTheme
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.ScreenChecks
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.ClassRule
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestRule
import org.junit.runner.RunWith
import java.util.concurrent.CopyOnWriteArrayList

/**
 * The paired computers (roadmap P4.2, decision T148): the list with the last address and both dates, revoking only
 * after the confirmation that states the consequence, no revoking while the runtime is unreachable, the empty state
 * and the token mode note; no text is cut in either theme.
 * zh-CN: 已配对的电脑 (路线图 P4.2, 决策 T148): 列表含最近地址与两个日期, 撤销须先经说明后果的确认, 运行时不可达时不能撤销, 空状态与令牌模式说明;
 * 两种主题下都没有被截断的文字.
 */
@RunWith(AndroidJUnit4::class)
class PairedScreenDeviceTest {

    @get:Rule
    val compose = createAndroidComposeRule<ComposeTestActivity>()

    private val revoked = CopyOnWriteArrayList<String>()

    private var snapshot by mutableStateOf(RuntimeSnapshot(state = DebugAdapterContract.STATE_RUNNING, paired = PAIRED))

    private var connected by mutableStateOf(true)

    private var dark by mutableStateOf(false)

    @Before
    fun setUp() {
        ScreenChecks.settleOrientation(compose) { compose.activity }
        compose.setContent {
            ProbeAppTheme(ScreenChecks.palette(dark)) {
                PairedScreen(snapshot = snapshot, connected = connected, onBack = {}, onRevoke = { revoked += it }, onHoldChange = {})
            }
        }
    }

    @Test
    fun revokingAsksFirst() {
        compose.onNodeWithText("Visual Studio Code").assertIsDisplayed()
        compose.onNodeWithText("192.168.1.30").assertExists()
        compose.onNodeWithTag("probe.paired.c1.revoke").performClick()
        compose.onNodeWithTag("probe.paired.revokeDialog.cancel").performClick()
        compose.waitForIdle()
        assertEquals(emptyList<String>(), revoked.toList())

        compose.onNodeWithTag("probe.paired.c2.revoke").performClick()
        compose.onNodeWithTag("probe.paired.revokeDialog.message").assertIsDisplayed()
        compose.onNodeWithTag("probe.paired.revokeDialog.confirm").performClick()
        compose.waitForIdle()
        assertEquals(listOf("c2"), revoked.toList())
        compose.onNodeWithTag("probe.paired.revokeDialog.confirm").assertDoesNotExist()
    }

    @Test
    fun anUnreachableRuntimeCannotRevoke() {
        connected = false
        compose.onNodeWithTag("probe.paired.c1.revoke").assertIsNotEnabled()
    }

    @Test
    fun theEmptyListAndTheTokenModeExplainThemselves() {
        snapshot = RuntimeSnapshot(state = DebugAdapterContract.STATE_RUNNING, tokenMode = true)
        compose.onNodeWithTag("probe.paired.tokenNote").assertIsDisplayed()
        compose.onNodeWithTag("probe.emptyState").assertIsDisplayed()
        snapshot = RuntimeSnapshot(state = DebugAdapterContract.STATE_RUNNING, paired = PAIRED)
        compose.onNodeWithTag("probe.paired.tokenNote").assertDoesNotExist()
        compose.onNodeWithTag("probe.emptyState").assertDoesNotExist()
    }

    @Test
    fun noTextIsCutInEitherTheme() {
        for (isDark in listOf(false, true)) {
            dark = isDark
            snapshot = RuntimeSnapshot(state = DebugAdapterContract.STATE_RUNNING, paired = PAIRED)
            ScreenChecks.assertNoTextCut(compose, "paired dark=$isDark")
            ScreenChecks.capture(compose, "paired", isDark)
            snapshot = RuntimeSnapshot(state = DebugAdapterContract.STATE_RUNNING)
            ScreenChecks.assertNoTextCut(compose, "paired-empty dark=$isDark")
        }
    }

    companion object {

        /** Landscape runs freeze the display before any activity starts. zh-CN: 横屏运行在任何 Activity 启动之前固定显示方向. */
        @get:ClassRule
        @JvmStatic
        val orientation: TestRule = ScreenChecks.orientation()

        private val PAIRED = listOf(
            PairedSnapshot("c1", "Visual Studio Code", "192.168.1.30", 1_762_000_000_000L, 1_763_200_000_000L),
            PairedSnapshot("c2", "nvim-dap on a long named workstation in the lab", "192.168.1.45", 1_762_500_000_000L, 1_763_100_000_000L),
        )
    }

}

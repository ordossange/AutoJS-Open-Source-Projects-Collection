package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * The stored copy of the host appearance as a new process starts from it (Splash Q4).
 * zh-CN: 新进程起步时使用的宿主外观保存副本 (Splash Q4).
 */
class HostAppearanceStoreTest {

    @Test
    fun `a new process takes the system's night mode for an AutoJs6 that follows the system`() {
        listOf(false, true).forEach { system ->
            listOf(false, true).forEach { stored ->
                val following = HostAppearance("en", stored, -0x2153, -0x10000, followsSystem = true)
                assertEquals(following.copy(dark = system), following.atProcessStart { system })
                val fixed = HostAppearance("en", stored, -0x2153, -0x10000)
                assertEquals(fixed, fixed.atProcessStart { system })
            }
        }
    }
}

package com.securitycenter.systemhelper.core.accessibility

import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * The accessibility settings guide names the running app (feedback-680 P16.3).
 * zh-CN: 无障碍设置引导使用当前应用的名称 (feedback-680 P16.3).
 */
class A11ySettingsGuideMessageTest {

    @Test
    fun packagedAppIsNamedByItsOwnLabel() {
        assertEquals("Please choose F680P16Auto", A11ySettingsGuideMessage.of("Please choose", "F680P16Auto", "SystemHelper"))
    }

    @Test
    fun hostKeepsItsName() {
        assertEquals("请选择 SystemHelper", A11ySettingsGuideMessage.of("请选择", "SystemHelper", "SystemHelper"))
    }

    @Test
    fun missingOrBlankLabelFallsBackToAppName() {
        assertEquals("请选择 SystemHelper", A11ySettingsGuideMessage.of("请选择", null, "SystemHelper"))
        assertEquals("请选择 SystemHelper", A11ySettingsGuideMessage.of("请选择", "  ", "SystemHelper"))
    }

    @Test
    fun labelIsTrimmed() {
        assertEquals("Please choose My App", A11ySettingsGuideMessage.of("Please choose", " My App ", "SystemHelper"))
    }

}

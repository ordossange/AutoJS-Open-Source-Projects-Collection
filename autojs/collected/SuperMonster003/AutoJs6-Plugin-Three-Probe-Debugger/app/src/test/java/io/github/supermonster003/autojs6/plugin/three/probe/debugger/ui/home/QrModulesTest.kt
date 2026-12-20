package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The QR code of the LAN address on the status page (roadmap P4.1, decision T151): a square module matrix without a
 * margin (the composable draws the quiet zone), the same for the same text, and no code for text that cannot be encoded.
 * zh-CN: 状态页局域网地址的二维码 (路线图 P4.1, 决策 T151): 不带边距的方形模块矩阵 (静区由界面绘制), 相同文本结果相同, 无法编码的文本不生成.
 */
class QrModulesTest {

    @Test
    fun `an address becomes a small square matrix`() {
        val modules = assertNotNull(QrModules.encode("192.168.100.200:8347"))
        // Version 1 or 2 at level M (21 or 25 modules), the finder pattern starts in the corner. zh-CN: M 级的版本 1 或 2, 定位图形从角上开始.
        assertTrue(modules.size == 21 || modules.size == 25)
        modules.forEach { row -> assertEquals(modules.size, row.size) }
        assertTrue((0 until 7).all { modules[0][it] && modules[it][0] })
        assertTrue(modules[1][1].not())
    }

    @Test
    fun `the same text gives the same matrix`() {
        val first = QrModules.encode("10.0.2.15:8347")!!
        val second = QrModules.encode("10.0.2.15:8347")!!
        assertTrue(first.indices.all { first[it].contentEquals(second[it]) })
    }

    @Test
    fun `empty text has no code`() {
        assertNull(QrModules.encode(""))
    }

    private fun <T> assertNotNull(value: T?): T {
        assertNotNull(null, value)
        return value!!
    }

}

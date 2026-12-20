package io.github.supermonster003.autojs6.plugin.three.probe.debugger.server

import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The pure configuration rules of roadmap P3.1: the security floor of decision T94 (no LAN and no token mode before
 * pairing), port ranges, the contract range of decision T95, partial updates and which changes restart the listener
 * (decision T96), and the UTF-8 truncation of status errors and event texts.
 * zh-CN: 路线图 P3.1 的纯配置规则: 决策 T94 的安全底线 (配对之前不提供局域网与令牌模式), 端口范围, 决策 T95 的契约版本范围, 部分更新
 * 以及哪些改动会重启监听 (决策 T96), 状态错误与事件文本的 UTF-8 截断.
 */
class ServerConfigRulesTest {

    @Test
    fun `the defaults are valid and bind loopback only`() {
        val config = ServerConfig()
        assertNull(ServerConfigRules.problem(config))
        assertEquals(DebugAdapterContract.DEFAULT_DAP_PORT, config.dapPort)
        assertEquals(DebugAdapterContract.DEFAULT_RELAY_PORT, config.relayPort)
        assertEquals(DebugAdapterContract.BIND_SCOPE_LOOPBACK, config.bindScope)
        assertFalse(config.tokenMode)
    }

    @Test
    fun `LAN and the token mode are valid since pairing exists (P3_5)`() {
        assertNull(ServerConfigRules.problem(ServerConfig(bindScope = DebugAdapterContract.BIND_SCOPE_LAN)))
        assertNull(ServerConfigRules.problem(ServerConfig(tokenMode = true)))
        assertNull(ServerConfigRules.problem(ServerConfig(bindScope = DebugAdapterContract.BIND_SCOPE_LAN, tokenMode = true)))
    }

    @Test
    fun `ports must be inside the contract range and differ`() {
        val low = DebugAdapterContract.MIN_PORT
        val high = DebugAdapterContract.MAX_PORT
        assertNull(ServerConfigRules.problem(ServerConfig(dapPort = low, relayPort = high)))
        assertTrue(ServerConfigRules.problem(ServerConfig(dapPort = low - 1)).orEmpty().startsWith("the DAP port"))
        assertTrue(ServerConfigRules.problem(ServerConfig(relayPort = high + 1)).orEmpty().startsWith("the relay port"))
        assertTrue(ServerConfigRules.problem(ServerConfig(dapPort = 9000, relayPort = 9000)).orEmpty().contains("both 9000"))
    }

    @Test
    fun `unknown bind scopes and long labels are refused`() {
        val unknown = ServerConfigRules.problem(ServerConfig(bindScope = "x".repeat(200))).orEmpty()
        assertTrue(unknown.startsWith("unknown bind scope"))
        assertTrue("the echoed value is cut", unknown.length < 100)

        val limit = DebugAdapterContract.MAX_HOST_LABEL_CHARS
        assertNull(ServerConfigRules.problem(ServerConfig(hostLabel = "a".repeat(limit))))
        // Code points count, not UTF-16 units. zh-CN: 按码点计数, 不按 UTF-16 单元.
        assertNull(ServerConfigRules.problem(ServerConfig(hostLabel = "😀".repeat(limit))))
        assertTrue(ServerConfigRules.problem(ServerConfig(hostLabel = "a".repeat(limit + 1))).orEmpty().contains("host label"))
    }

    @Test
    fun `requireValid throws invalid_config with the code first`() {
        val error = assertThrows(ControlPlaneException::class.java) {
            ServerConfigRules.requireValid(ServerConfig(bindScope = "wan"))
        }
        assertEquals(DebugAdapterContract.ERROR_INVALID_CONFIG, error.code)
        assertEquals("${DebugAdapterContract.ERROR_INVALID_CONFIG}: unknown bind scope \"wan\"", error.message)
        assertTrue("crosses Binder as IllegalArgumentException", error is IllegalArgumentException)
        val valid = ServerConfig(hostLabel = "Pixel")
        assertEquals(valid, ServerConfigRules.requireValid(valid))
    }

    @Test
    fun `a missing contract version counts as version 1`() {
        assertTrue(ServerConfigRules.contractSupported(null))
        assertTrue(ServerConfigRules.contractSupported(DebugAdapterContract.CONTRACT_VERSION))
        assertTrue(ServerConfigRules.contractSupported(DebugAdapterContract.MIN_CONTRACT_VERSION))
        assertTrue(ServerConfigRules.contractSupported(DebugAdapterContract.MAX_CONTRACT_VERSION))
        assertFalse(ServerConfigRules.contractSupported(DebugAdapterContract.MIN_CONTRACT_VERSION - 1))
        assertFalse(ServerConfigRules.contractSupported(DebugAdapterContract.MAX_CONTRACT_VERSION + 1))
    }

    @Test
    fun `partial updates keep the fields they do not name`() {
        val base = ServerConfig(dapPort = 9100, relayPort = 9101, hostLabel = "Tablet", startReason = "manual")
        assertEquals(base, ServerConfigOverrides().applyTo(base))
        val updated = ServerConfigOverrides(dapPort = 9200, hostLabel = "Phone").applyTo(base)
        assertEquals(base.copy(dapPort = 9200, hostLabel = "Phone"), updated)
    }

    @Test
    fun `only ports, the bind scope and the token mode restart the listener`() {
        val base = ServerConfig(dapPort = 9100, relayPort = 9101)
        assertTrue(base.sameListener(base.copy(hostLabel = "Phone", startReason = "auto_start")))
        assertFalse(base.sameListener(base.copy(dapPort = 9102)))
        assertFalse(base.sameListener(base.copy(relayPort = 9102)))
        assertFalse(base.sameListener(base.copy(bindScope = DebugAdapterContract.BIND_SCOPE_LAN)))
        assertFalse(base.sameListener(base.copy(tokenMode = true)))
    }

    @Test
    fun `UTF-8 truncation never splits a code point`() {
        assertEquals("short", truncateUtf8("short", 16))
        assertEquals("abcd", truncateUtf8("abcdef", 4))
        // Two bytes each. zh-CN: 每个两字节.
        assertEquals("éé", truncateUtf8("ééé", 5))
        // Three bytes each. zh-CN: 每个三字节.
        assertEquals("中", truncateUtf8("中文", 5))
        // Four bytes: a surrogate pair stays whole. zh-CN: 四字节: 代理对保持完整.
        assertEquals("", truncateUtf8("😀", 3))
        assertEquals("😀", truncateUtf8("😀😀", 7))
        val long = "中".repeat(2_000)
        assertEquals(DebugAdapterContract.MAX_ERROR_MESSAGE_BYTES / 3, truncateUtf8(long, DebugAdapterContract.MAX_ERROR_MESSAGE_BYTES).length)
    }

}

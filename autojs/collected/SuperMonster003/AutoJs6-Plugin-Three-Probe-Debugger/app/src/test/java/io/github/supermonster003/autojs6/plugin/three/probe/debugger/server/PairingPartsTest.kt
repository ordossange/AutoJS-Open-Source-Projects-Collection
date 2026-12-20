package io.github.supermonster003.autojs6.plugin.three.probe.debugger.server

import io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap.DapAdmission
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.InetAddress

/**
 * Roadmap P3.5 and decision T144: tokens, pairing key digests, the failure limiter, peer address aliases and the
 * admission of a TCP peer.
 * zh-CN: 路线图 P3.5 与决策 T144: 令牌, 配对密钥摘要, 失败限速, 对端地址别名与 TCP 对端的准入.
 */
class PairingPartsTest {

    @Test
    fun `tokens are 256 random bits in hex and compare exactly`() {
        val token = PairingTokens.generate()
        assertEquals(64, token.length)
        assertTrue(PairingTokens.isWellFormed(token))
        assertNotEquals(token, PairingTokens.generate())
        assertTrue(PairingTokens.matches(token, token))
        assertFalse(PairingTokens.matches(token, null))
        assertFalse(PairingTokens.matches(token, ""))
        assertFalse(PairingTokens.matches(token, token.dropLast(1)))
        assertFalse(PairingTokens.matches(token, token.uppercase()))
        assertFalse(PairingTokens.matches(token, token.dropLast(1) + if (token.last() == '0') '1' else '0'))
        assertFalse(PairingTokens.isWellFormed(token.uppercase()))
        assertFalse(PairingTokens.isWellFormed(token + "0"))
    }

    @Test
    fun `a pairing key is kept as its SHA-256 in hex`() {
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad", PairingTokens.digest("abc"))
        val key = PairingTokens.generate()
        val digest = PairingTokens.digest(key)
        assertTrue(PairingTokens.isWellFormed(digest))
        assertNotEquals(key, digest)
        assertEquals(digest, PairingTokens.digest(key))
    }

    @Test
    fun `a peer address alias applies only to its address and can be cleared`() {
        val pc = InetAddress.getByAddress(byteArrayOf(192.toByte(), 168.toByte(), 3, 222.toByte()))
        val other = InetAddress.getByAddress(byteArrayOf(192.toByte(), 168.toByte(), 3, 7))
        try {
            assertEquals(pc, PeerAddressOverride.apply(pc))
            PeerAddressOverride.set("192.168.3.222", "198.51.100.7")
            assertEquals("198.51.100.7", PeerAddressOverride.apply(pc).hostAddress)
            assertEquals(other, PeerAddressOverride.apply(other))
        } finally {
            PeerAddressOverride.clear()
        }
        assertEquals(pc, PeerAddressOverride.apply(pc))
    }

    @Test
    fun `three failures block for 30 s, later failures double the block up to 15 min, a success clears it`() {
        var now = 0L
        val limiter = FailureLimiter({ now })
        val address = "192.168.1.20"
        assertEquals(0L, limiter.failure(address))
        assertEquals(0L, limiter.failure(address))
        assertEquals(0L, limiter.blockedForMs(address))
        assertEquals(30_000L, limiter.failure(address))
        assertEquals(30_000L, limiter.blockedForMs(address))
        now += 30_000L
        assertEquals(0L, limiter.blockedForMs(address))
        assertEquals("after a block one failure blocks again", 60_000L, limiter.failure(address))
        now += 60_000L
        val blocks = (1..6).map { limiter.failure(address).also { now += it } }
        assertEquals(listOf(120_000L, 240_000L, 480_000L, 900_000L, 900_000L, 900_000L), blocks)
        limiter.success(address)
        assertEquals(0L, limiter.blockedForMs(address))
        assertEquals("a success starts over", 0L, limiter.failure(address))
        assertEquals("other addresses are not affected", 0L, limiter.blockedForMs("192.168.1.21"))
    }

    @Test
    fun `loopback is trusted unless the token mode is on, other peers are LAN clients`() {
        val loopback = InetAddress.getByAddress(byteArrayOf(127, 0, 0, 1))
        val lan = InetAddress.getByAddress(byteArrayOf(192.toByte(), 168.toByte(), 1, 20))
        assertEquals(DapAdmission.Trusted, DapAdmission.of(loopback, tokenMode = false))
        assertEquals(DapAdmission.Lan("192.168.1.20"), DapAdmission.of(lan, tokenMode = false))
        assertEquals(DapAdmission.Token("127.0.0.1"), DapAdmission.of(loopback, tokenMode = true))
        assertEquals(DapAdmission.Token("192.168.1.20"), DapAdmission.of(lan, tokenMode = true))
    }

    @Test
    fun `a tunnel lets in the IP literal of its computer but never loopback, a name or a malformed address`() {
        assertEquals("192.168.1.20", DapAdmission.tunnelPeerAddress("192.168.1.20"))
        assertEquals("surrounding blanks are ignored", "198.51.100.7", DapAdmission.tunnelPeerAddress(" 198.51.100.7 "))
        assertEquals("an IPv4-mapped IPv6 address counts as IPv4", "192.168.1.20", DapAdmission.tunnelPeerAddress("::ffff:192.168.1.20"))
        assertEquals(DapAdmission.addressText(InetAddress.getByName("2001:db8::7")), DapAdmission.tunnelPeerAddress("2001:db8::7"))
        assertNull("an old host sends none", DapAdmission.tunnelPeerAddress(null))
        assertNull(DapAdmission.tunnelPeerAddress(""))
        assertNull("adb forward: the loopback rule applies", DapAdmission.tunnelPeerAddress("127.0.0.1"))
        assertNull(DapAdmission.tunnelPeerAddress("127.8.9.10"))
        assertNull(DapAdmission.tunnelPeerAddress("::1"))
        assertNull(DapAdmission.tunnelPeerAddress("0.0.0.0"))
        assertNull("never a name lookup", DapAdmission.tunnelPeerAddress("localhost"))
        assertNull(DapAdmission.tunnelPeerAddress("cafe.bad"))
        assertNull("a part above 255", DapAdmission.tunnelPeerAddress("999.1.1.1"))
        assertNull(DapAdmission.tunnelPeerAddress("192.168.1"))
        assertNull(DapAdmission.tunnelPeerAddress("192.168.1.20:7347"))
        assertNull(DapAdmission.tunnelPeerAddress("2001:db8::zz"))
    }

}

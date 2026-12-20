package io.github.supermonster003.autojs6.plugin.three.probe.debugger.dap

import android.os.Bundle
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.debugsupport.ScriptedHostBroker
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.DapEndpoint
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.EndpointListener
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.FailureLimiter
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.HostBroker
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingAnswer
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingPrompter
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingRequest
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingStore
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingSupport
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingTokens
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.ServerConfig
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.DataInputStream
import java.io.File
import java.net.Inet4Address
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.NetworkInterface
import java.net.ServerSocket
import java.net.Socket
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicInteger

/**
 * Roadmap P3.5 with the pairing keys of decision T144 (Q122 B), over real sockets: a LAN client is let in at its
 * `launch` / `attach`; an unpaired one is refused on the DAP port and the relay port, "allow and remember" hands it a
 * pairing key that lets it in without asking, also from another address, until the record is revoked (then it has to be
 * confirmed again); a wrong key is rate limited; "only this time" and no answer ask every time (except the child session
 * such a client asks for, roadmap P3.8); the token mode refuses everything before the token and blocks an address after
 * repeated wrong tokens. A LAN client is this device connecting to its own non-loopback IPv4 address; "another address"
 * is a loopback connection the endpoint sees as 198.51.100.7 (`PairingSupport.peerAddress`); the phone prompt is a
 * scripted stand-in.
 * zh-CN: 路线图 P3.5 加决策 T144 (Q122 B) 的配对密钥 (真实套接字): 局域网客户端在其 `launch` / `attach` 时放行; 未配对的在 DAP 端口与中继端口
 * 都被拒绝, "允许并记住" 给它一个配对密钥, 凭密钥不再询问 (换了地址也一样), 直到记录被撤销 (之后需要重新确认); 错误密钥受限速; "仅本次" 与
 * 无人应答每次都要询问 (这样的客户端请求的子会话除外, 路线图 P3.8); 令牌模式在出示令牌前拒绝一切, 多次令牌错误后封锁该地址. 局域网客户端即本设备
 * 连接自己的非回环 IPv4 地址; "另一个地址" 是端点视为 198.51.100.7 的回环连接 (`PairingSupport.peerAddress`); 手机提示由脚本替身代替.
 */
@RunWith(AndroidJUnit4::class)
class DapPairingTest {

    private class ManualPrompter : PairingPrompter {
        val shown = CopyOnWriteArrayList<PairingRequest>()
        val dismissed = CopyOnWriteArrayList<Int>()
        override fun show(request: PairingRequest) {
            shown += request
        }

        override fun dismiss(requestId: Int) {
            dismissed += requestId
        }

        fun awaitShown(count: Int): PairingRequest {
            val deadline = System.currentTimeMillis() + 5_000
            while (shown.size < count) {
                if (System.currentTimeMillis() > deadline) throw AssertionError("expected $count pairing requests, saw ${shown.size}")
                Thread.sleep(20)
            }
            return shown[count - 1]
        }
    }

    private val events = CopyOnWriteArrayList<String>()

    /** Q160 A (decision T174). zh-CN: Q160 A (决策 T174). */
    private val sessionChanges = AtomicInteger()

    private val listener = object : EndpointListener {
        override fun onSessionCountChanged(count: Int) = Unit
        override fun onSessionsChanged() {
            sessionChanges.incrementAndGet()
        }
        override fun onAdapterEvent(event: Bundle) {
            events += event.getString(DebugAdapterContract.KEY_EVENT_TYPE).orEmpty()
        }
    }

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    private lateinit var directory: File

    private lateinit var store: PairingStore

    private val prompter = ManualPrompter()

    /** Peer addresses the endpoint sees as other addresses. zh-CN: 端点视为其他地址的对端地址. */
    private val aliases = ConcurrentHashMap<String, InetAddress>()

    private val brokers = mutableListOf<ScriptedHostBroker>()

    private val endpoints = mutableListOf<DapEndpoint>()

    private val clients = mutableListOf<TestDapClient>()

    @Before
    fun setUp() {
        directory = File(context.cacheDir, "pairing-test-${System.nanoTime()}").apply { mkdirs() }
        store = PairingStore(directory)
    }

    @After
    fun tearDown() {
        clients.forEach { it.close() }
        endpoints.forEach { it.close() }
        brokers.forEach { it.shutdown() }
        directory.deleteRecursively()
    }

    private fun open(
        scope: String = DebugAdapterContract.BIND_SCOPE_LAN,
        tokenMode: Boolean = false,
        confirmTimeoutMs: Long = 30_000L,
        limiter: FailureLimiter = FailureLimiter(::monotonicMillis),
    ): DapEndpoint {
        val scripted = ScriptedHostBroker().also { brokers += it }
        val support = PairingSupport(store, prompter, limiter, confirmTimeoutMs) { peer -> aliases[peer.hostAddress] ?: peer }
        val config = ServerConfig(dapPort = freePort(), relayPort = freePort(), bindScope = scope, tokenMode = tokenMode)
        return DapServerEndpoint.factory(pairing = support).open(config, HostBroker.connect(scripted), listener).also { endpoints += it }
    }

    private fun client(endpoint: DapEndpoint, address: InetAddress, readTimeoutMs: Int = 5_000) =
        TestDapClient(endpoint.dapPort, readTimeoutMs, address).also { clients += it }

    /** A client that answered `initialize` (always answered since decision T144). zh-CN: 已完成 `initialize` 的客户端 (自决策 T144 起总会应答). */
    private fun initialized(endpoint: DapEndpoint, address: InetAddress, clientId: String = "vscode", startDebugging: Boolean = false): TestDapClient {
        val client = client(endpoint, address)
        val answer = client.call("initialize", initializeArguments(clientId, startDebugging))
        assertEquals("initialize answered ${answer.string("message")}", true, answer.boolean("success"))
        return client
    }

    private fun initializeArguments(clientId: String = "vscode", startDebugging: Boolean = false) =
        json("clientID" to clientId, "clientName" to "Visual Studio Code", "adapterID" to "autojs6", "supportsStartDebuggingRequest" to startDebugging)

    private fun launchArguments(vararg extra: Pair<String, Any?>) =
        json("content" to ScriptedHostBroker.DEMO_TEXT, "program" to "demo.js", *extra)

    /** The `autojs6.pairingKey` events this client got, by action. zh-CN: 该客户端收到的 `autojs6.pairingKey` 事件的动作. */
    private fun pairingKeyActions(client: TestDapClient): List<String?> =
        client.events.filter { it.string("event") == "autojs6.pairingKey" }.map { it.obj("body")?.string("action") }

    private fun keyOf(client: TestDapClient): String =
        client.findEvent("autojs6.pairingKey") { it.obj("body")?.string("action") == "store" }.obj("body")!!.string("key")!!

    @Test
    fun anUnpairedLanClientIsRefusedOnBothPorts() {
        val lan = lanAddress()
        val endpoint = open()
        assertEquals("the relay refuses an unpaired LAN peer", 403, relayStatus(endpoint, lan))
        assertEquals("loopback is trusted while the token mode is off", 503, relayStatus(endpoint, TestDapClient.LOOPBACK))

        val client = initialized(endpoint, lan)
        assertEquals("nothing but launch / attach before the client is let in", DapError.CODE_PAIRING_REQUIRED, TestDapClient.errorCode(client.call("threads")))
        assertTrue("the phone is not asked before launch / attach", prompter.shown.isEmpty())
        val launch = client.request("launch", launchArguments())
        val request = prompter.awaitShown(1)
        assertEquals(lan.hostAddress, request.address)
        assertEquals("Visual Studio Code", request.clientName)
        assertEquals("nothing is handled before the phone answers", DapError.CODE_PAIRING_PENDING, TestDapClient.errorCode(client.call("threads")))
        assertTrue(client.outputTexts().any { it.contains("confirm this computer on the phone") })
        assertTrue(DebugAdapterContract.EVENT_PAIRING_REQUESTED in events)

        endpoint.answerPairing(request.id, PairingAnswer.DENY)
        assertEquals(DapError.CODE_PAIRING_REFUSED, TestDapClient.errorCode(client.response(launch)))
        assertTrue("a refused client is disconnected", client.awaitEnd())
        assertTrue(request.id in prompter.dismissed)
        assertTrue(pairingKeyActions(client).isEmpty())
        assertTrue(store.clients().isEmpty())
        assertEquals(403, relayStatus(endpoint, lan))
    }

    /**
     * Decision T144: "allow and remember" hands out a key; the key lets the computer in without asking, from its own
     * address and from another one; a wrong key asks the phone and tells the client to forget it; revoking the record
     * ends its sessions and the old key asks again.
     * zh-CN: 决策 T144: "允许并记住" 下发密钥; 凭密钥不再询问, 原地址与另一个地址都一样; 错误密钥会询问手机并让客户端忘掉它; 撤销记录会结束
     * 其会话, 旧密钥再来时重新询问.
     */
    @Test
    fun aPairingKeyLetsTheComputerInFromAnyAddressUntilItIsRevoked() {
        val lan = lanAddress()
        aliases[TestDapClient.LOOPBACK.hostAddress!!] = InetAddress.getByName(OTHER_ADDRESS)
        val endpoint = open()
        val first = initialized(endpoint, lan)
        val launch = first.request("launch", launchArguments("savesPairingKey" to true))
        endpoint.answerPairing(prompter.awaitShown(1).id, PairingAnswer.ALLOW_AND_REMEMBER)
        assertEquals(true, first.response(launch).boolean("success"))
        val key = keyOf(first)
        assertTrue(PairingTokens.isWellFormed(key))
        assertFalse("a front end that saves the key does not get it printed", first.outputTexts().any { key in it })
        val record = store.clients().single()
        assertEquals(lan.hostAddress, record.address)
        assertEquals("vscode", record.clientId)
        assertEquals("only the digest is stored", PairingTokens.digest(key), record.keyDigest)
        assertFalse(File(directory, PairingStore.CLIENTS_FILE).readText().contains(key))
        awaitEvent(DebugAdapterContract.EVENT_CLIENT_PAIRED)
        assertEquals("the relay admits the address of a paired session", 503, relayStatus(endpoint, lan))

        val sameAddress = initialized(endpoint, lan, clientId = "jetbrains")
        assertEquals("the key, not the client id, lets it in", true, sameAddress.call("launch", launchArguments("pairingKey" to key)).boolean("success"))
        // Keeps the sessions within the limit of four. zh-CN: 使会话数不超过四个的上限.
        assertEquals(true, sameAddress.call("disconnect", json("terminateDebuggee" to true)).boolean("success"))
        val moved = initialized(endpoint, TestDapClient.LOOPBACK)
        assertEquals("the key works from another address", true, moved.call("launch", launchArguments("pairingKey" to key)).boolean("success"))
        assertEquals("a paired computer is not asked again", 1, prompter.shown.size)
        assertEquals(OTHER_ADDRESS, store.clients().single().address)
        assertEquals("the relay follows the new address", 503, relayStatus(endpoint, TestDapClient.LOOPBACK))

        val wrong = initialized(endpoint, lan)
        val wrongLaunch = wrong.request("launch", launchArguments("pairingKey" to "0".repeat(64)))
        endpoint.answerPairing(prompter.awaitShown(2).id, PairingAnswer.DENY)
        assertEquals("an unknown key asks the phone", DapError.CODE_PAIRING_REFUSED, TestDapClient.errorCode(wrong.response(wrongLaunch)))
        assertEquals(listOf<String?>("forget"), pairingKeyActions(wrong))
        wrong.close()
        sameAddress.close()

        store.revoke(record.id)
        endpoint.revokeClient(record)
        for (session in listOf(first, moved)) {
            assertTrue(session.awaitEnd())
            assertTrue(session.outputTexts().any { it.contains("removed from the paired computers") })
            assertEquals("forget", pairingKeyActions(session).last())
        }
        awaitEvent(DebugAdapterContract.EVENT_CLIENT_REVOKED)
        first.close()
        moved.close()
        awaitSessions(endpoint, 0)

        val again = initialized(endpoint, TestDapClient.LOOPBACK)
        val againLaunch = again.request("launch", launchArguments("pairingKey" to key))
        endpoint.answerPairing(prompter.awaitShown(3).id, PairingAnswer.DENY)
        assertEquals("a revoked key asks again", DapError.CODE_PAIRING_REFUSED, TestDapClient.errorCode(again.response(againLaunch)))
    }

    /**
     * Gap G5 (2026-11-16): a LAN computer let in by its pairing key reaches the Inspector of the Node.js script it
     * launched through the relay at the phone's LAN address, also after the configuration a VS Code client sends. The
     * 503 VS Code saw came from the computer's HTTP proxy (HTTP_PROXY without the phone in NO_PROXY), not from the relay.
     * zh-CN: 缺口 G5 (2026-11-16): 凭配对密钥放行的局域网电脑, 经手机局域网地址上的中继到达它所启动的 Node.js 脚本的 Inspector, 在 VS Code
     * 客户端发出配置请求之后也是如此. VS Code 看到的 503 来自电脑的 HTTP 代理 (HTTP_PROXY 的 NO_PROXY 不含手机), 不是中继.
     */
    @Test
    fun aPairedLanComputerReachesTheInspectorOfItsNodeLaunchThroughTheRelay() {
        val lan = lanAddress()
        val endpoint = open()
        val key = store.pair(lan.hostAddress!!, "vscode", "Visual Studio Code").key
        val client = initialized(endpoint, lan, startDebugging = true)
        val launch = client.call("launch", json(
            "program" to NODE_PROGRAM, "engine" to DebugAdapterContract.ENGINE_NODE, "stopOnEntry" to true,
            "pairingKey" to key, "savesPairingKey" to true,
        ))
        assertEquals("launch answered ${launch.string("message")}", true, launch.boolean("success"))
        assertTrue("a paired computer is not asked", prompter.shown.isEmpty())
        val announced = client.findEvent(NODE_EVENT).obj("body")!!
        assertEquals(endpoint.relayPort, announced.int("port"))
        client.findEvent("initialized")
        for (command in listOf("configurationDone", "threads")) {
            assertEquals(command, true, client.call(command).boolean("success"))
        }
        val version = relayGet(endpoint, lan, "/json/version")
        assertEquals("/json/version from the LAN address", 200, version.first)
        val list = relayGet(endpoint, lan, "/json/list")
        assertEquals("/json/list from the LAN address", 200, list.first)
        assertTrue("the Inspector lists the script", list.second.contains("webSocketDebuggerUrl"))
        assertEquals(true, client.call("disconnect", json("terminateDebuggee" to true)).boolean("success"))
        assertTrue(client.awaitEnd())
    }

    /**
     * Q131 (recommendation A): a client that does not say it saves the key gets it once as an `important` line to copy.
     * zh-CN: Q131 (推荐 A): 没有声明自行保存密钥的客户端会收到一次可抄写的 `important` 输出.
     */
    @Test
    fun aClientThatDoesNotSaveTheKeyGetsItAsALineToCopy() {
        val lan = lanAddress()
        val endpoint = open()
        val generic = initialized(endpoint, lan, clientId = "nvim-dap")
        val attach = generic.request("attach", json("targetId" to "rhino:404"))
        endpoint.answerPairing(prompter.awaitShown(1).id, PairingAnswer.ALLOW_AND_REMEMBER)
        generic.response(attach)
        val key = keyOf(generic)
        assertTrue(generic.outputTexts().any { "\"pairingKey\": \"$key\"" in it })
        val later = initialized(endpoint, lan, clientId = "nvim-dap")
        assertEquals(true, later.call("launch", launchArguments("pairingKey" to key)).boolean("success"))
        assertEquals(1, prompter.shown.size)
    }

    /**
     * Decision T144: wrong keys count as failures of the address (the phone's refusal too) and block it like wrong tokens.
     * zh-CN: 决策 T144: 错误密钥计为该地址的失败 (手机的拒绝也算), 与错误令牌一样会封锁该地址.
     */
    @Test
    fun wrongPairingKeysBlockTheAddress() {
        val lan = lanAddress()
        val endpoint = open()
        val first = initialized(endpoint, lan)
        val firstLaunch = first.request("launch", launchArguments("pairingKey" to "1".repeat(64)))
        endpoint.answerPairing(prompter.awaitShown(1).id, PairingAnswer.DENY)
        assertEquals(DapError.CODE_PAIRING_REFUSED, TestDapClient.errorCode(first.response(firstLaunch)))
        assertTrue(first.awaitEnd())

        val second = initialized(endpoint, lan)
        assertEquals("the third failure blocks at once", DapError.CODE_PAIRING_REFUSED, TestDapClient.errorCode(second.call("launch", launchArguments("pairingKey" to "not-a-key"))))
        assertEquals(listOf<String?>("forget"), pairingKeyActions(second))
        assertTrue(second.awaitEnd())
        assertEquals("a blocked address is not asked on the phone", 1, prompter.shown.size)
        awaitEvent(DebugAdapterContract.EVENT_WARNING)
        assertTrue("a blocked address is closed before anything is read", closedAtOnce(endpoint.dapPort, lan))
        assertEquals(403, relayStatus(endpoint, lan))
    }

    /**
     * Q160 A (decision T174): the request the phone is asked is the endpoint's pending pairing, which the home page shows
     * with the three answers, until it is answered; asking and answering both reach the sessions listener, so the
     * snapshot of the home page follows.
     * zh-CN: Q160 A (决策 T174): 手机被询问的请求就是端点的待确认配对 (首页把它与三个回答一起显示), 直到被回答; 询问与回答都会通知会话监听器,
     * 首页的快照随之更新.
     */
    @Test
    fun thePendingRequestStaysUntilItIsAnswered() {
        val lan = lanAddress()
        val endpoint = open()
        assertNull(endpoint.pendingPairing())
        val client = initialized(endpoint, lan)
        val launch = client.request("launch", launchArguments())
        val request = prompter.awaitShown(1)
        assertEquals(request, endpoint.pendingPairing())
        val asked = sessionChanges.get()
        assertTrue("asking reached the listener", asked > 0)
        endpoint.answerPairing(request.id, PairingAnswer.ALLOW_ONCE)
        assertEquals(true, client.response(launch).boolean("success"))
        assertNull(endpoint.pendingPairing())
        assertTrue("answering reached the listener", sessionChanges.get() > asked)
    }

    @Test
    fun onlyThisTimeAndNoAnswerAskEveryTime() {
        val lan = lanAddress()
        val endpoint = open(confirmTimeoutMs = 1_000L)
        val once = initialized(endpoint, lan)
        val launch = once.request("launch", launchArguments("savesPairingKey" to true))
        endpoint.answerPairing(prompter.awaitShown(1).id, PairingAnswer.ALLOW_ONCE)
        assertEquals(true, once.response(launch).boolean("success"))
        assertTrue("only this time remembers nothing", store.clients().isEmpty())
        assertTrue("only this time hands out no key", pairingKeyActions(once).isEmpty())

        val late = initialized(endpoint, lan)
        val lateLaunch = late.request("launch", launchArguments())
        val request = prompter.awaitShown(2)
        val started = System.currentTimeMillis()
        assertEquals(DapError.CODE_PAIRING_REFUSED, TestDapClient.errorCode(late.response(lateLaunch)))
        assertTrue("no answer counts as a refusal after the deadline", System.currentTimeMillis() - started in 500L..5_000L)
        assertTrue(request.id in prompter.dismissed)
        endpoint.answerPairing(request.id, PairingAnswer.ALLOW_AND_REMEMBER)
        assertTrue("a late answer changes nothing", store.clients().isEmpty())
    }

    /**
     * Roadmap P3.5: a client that leaves while the phone asks has taken the question away when it gets the `disconnect`
     * answer, so a connection that follows at once (a restart from the editor) is asked instead of refused as "another
     * computer waits"; leaving is not counted as a failure (E4 on XQ-AT72, 2026-11-16).
     * zh-CN: 路线图 P3.5: 手机提问期间离开的客户端, 在收到 `disconnect` 应答时问题已被撤下, 因此紧接着到来的连接 (编辑器里的重启) 会被询问,
     * 而不是以 "另一台电脑正在等待" 被拒绝; 离开不计为失败 (2026-11-16 XQ-AT72 的 E4).
     */
    @Test
    fun aClientThatLeavesWhileThePhoneAsksTakesTheQuestionAwayBeforeItsAnswer() {
        val lan = lanAddress()
        val endpoint = open()
        repeat(3) { index ->
            val leaving = initialized(endpoint, lan)
            leaving.request("launch", launchArguments())
            val request = prompter.awaitShown(index + 1)
            assertEquals(true, leaving.call("disconnect").boolean("success"))
            assertTrue("the question is gone before the disconnect answer", request.id in prompter.dismissed)
        }
        val next = initialized(endpoint, lan)
        val launch = next.request("launch", launchArguments())
        endpoint.answerPairing(prompter.awaitShown(4).id, PairingAnswer.ALLOW_ONCE)
        assertEquals("leaving three times is no failure", true, next.response(launch).boolean("success"))
    }

    /**
     * Roadmap P3.8: the child session that a computer allowed only once asks for joins without a second prompt; another
     * client on that computer is still asked.
     * zh-CN: 路线图 P3.8: 仅本次允许的电脑请求的子会话不再弹出确认; 同一电脑上的其他客户端仍要询问.
     */
    @Test
    fun aChildSessionOfAComputerAllowedOnceIsNotAskedAgain() {
        val lan = lanAddress()
        val endpoint = open()
        val scripted = brokers.last()
        val parent = initialized(endpoint, lan, startDebugging = true)
        val loop = "${ScriptedHostBroker.SCRIPTS_DIR}/${ScriptedHostBroker.LOOP_NAME}"
        val launch = parent.request("launch", json("program" to loop, "childSessions" to true))
        endpoint.answerPairing(prompter.awaitShown(1).id, PairingAnswer.ALLOW_ONCE)
        assertEquals(true, parent.response(launch).boolean("success"))
        assertEquals(true, parent.call("configurationDone").boolean("success"))
        val childId = scripted.spawnChild(scripted.targetIds(ScriptedHostBroker.LOOP_NAME).single(), "child.js")
        val request = parent.awaitReverseRequest("startDebugging")

        val other = initialized(endpoint, lan, clientId = "jetbrains", startDebugging = true)
        val otherAttach = other.request("attach", json("targetId" to childId))
        endpoint.answerPairing(prompter.awaitShown(2).id, PairingAnswer.DENY)
        assertEquals("another client is asked", DapError.CODE_PAIRING_REFUSED, TestDapClient.errorCode(other.response(otherAttach)))

        val child = initialized(endpoint, lan, startDebugging = true)
        assertEquals("the child session is not asked", true, child.call("attach", json("targetId" to childId)).boolean("success"))
        assertEquals(2, prompter.shown.size)
        parent.answer(request, success = true)
        assertEquals(true, child.call("disconnect").boolean("success"))
        assertEquals(true, parent.call("disconnect", json("terminateDebuggee" to true)).boolean("success"))
    }

    /**
     * Decision T144: a child session of a computer paired by key gets the key in its `startDebugging` configuration.
     * zh-CN: 决策 T144: 凭密钥配对的电脑的子会话在 `startDebugging` 配置里得到密钥.
     */
    @Test
    fun theChildConfigurationCarriesThePairingKey() {
        val lan = lanAddress()
        val endpoint = open()
        val scripted = brokers.last()
        val pairing = initialized(endpoint, lan, startDebugging = true)
        val first = pairing.request("launch", launchArguments("savesPairingKey" to true))
        endpoint.answerPairing(prompter.awaitShown(1).id, PairingAnswer.ALLOW_AND_REMEMBER)
        assertEquals(true, pairing.response(first).boolean("success"))
        val key = keyOf(pairing)
        assertEquals(true, pairing.call("disconnect", json("terminateDebuggee" to true)).boolean("success"))

        val parent = initialized(endpoint, lan, startDebugging = true)
        val loop = "${ScriptedHostBroker.SCRIPTS_DIR}/${ScriptedHostBroker.LOOP_NAME}"
        assertEquals(true, parent.call("launch", json("program" to loop, "childSessions" to true, "pairingKey" to key, "savesPairingKey" to true)).boolean("success"))
        assertEquals(true, parent.call("configurationDone").boolean("success"))
        scripted.spawnChild(scripted.targetIds(ScriptedHostBroker.LOOP_NAME).single(), "child.js")
        val request = parent.awaitReverseRequest("startDebugging")
        val configuration = request.obj("arguments")!!.obj("configuration")!!
        assertEquals(key, configuration.string("pairingKey"))
        assertEquals(true, configuration.boolean("savesPairingKey"))
        assertNull("the program of the parent is not repeated", configuration.string("program"))
        parent.answer(request, success = false, message = "test")
        assertEquals(true, parent.call("disconnect", json("terminateDebuggee" to true)).boolean("success"))
        assertEquals(1, prompter.shown.size)
    }

    /**
     * Q137 A (T179): the relay lets in the computer of an open development connection tunnel session at the address the
     * host passed with the tunnel's `open` frame, without pairing (the host authenticated the connection), until the
     * tunnel closes; not without the address (an older host), not for a loopback address, and not in the token mode.
     * zh-CN: Q137 A (T179): 中继按宿主随隧道 `open` 帧交来的地址放行未关闭的开发连接隧道会话的电脑, 无需配对 (宿主已认证该连接), 直到隧道关闭;
     * 没有地址 (较旧的宿主), 回环地址, 以及令牌模式下都不放行.
     */
    @Test
    fun aTunnelSessionLetsItsComputerReachTheRelay() {
        aliases[TestDapClient.LOOPBACK.hostAddress!!] = InetAddress.getByName(OTHER_ADDRESS)
        val loopback = TestDapClient.LOOPBACK
        val endpoint = open()
        assertEquals("no session vouches for the address yet", 403, relayStatus(endpoint, loopback))

        val old = TestTunnel(endpoint, 1L).open()
        awaitSessions(endpoint, 1)
        assertEquals("an older host sends no address", 403, relayStatus(endpoint, loopback))
        val local = TestTunnel(endpoint, 2L).open(peerAddress = "127.0.0.1")
        awaitSessions(endpoint, 2)
        assertEquals("a loopback peer came over adb forward", 403, relayStatus(endpoint, loopback))

        val tunnel = TestTunnel(endpoint, 3L).open(peerAddress = OTHER_ADDRESS)
        awaitSessions(endpoint, 3)
        assertEquals("admitted (503: no Inspector yet)", 503, relayStatus(endpoint, loopback))
        assertTrue("the phone is never asked", prompter.shown.isEmpty())
        tunnel.hostClose()
        awaitSessions(endpoint, 2)
        assertEquals("the tunnel took the admission along", 403, relayStatus(endpoint, loopback))
        old.hostClose()
        local.hostClose()

        val tokenEndpoint = open(tokenMode = true)
        TestTunnel(tokenEndpoint, 4L).open(peerAddress = OTHER_ADDRESS).also { awaitSessions(tokenEndpoint, 1) }
        assertEquals("the address is no token", 403, relayStatus(tokenEndpoint, loopback))
    }

    /**
     * Roadmap Q238: an upgrade on a kept connection is refused like a new connection once no session vouches for the
     * address any more, although the connection was let in.
     * zh-CN: 路线图 Q238: 不再有会话为该地址担保之后, 保活连接上的升级请求与新连接一样被拒绝, 即使这条连接先前已放行.
     */
    @Test
    fun anUpgradeOnAKeptConnectionNeedsASessionStill() {
        aliases[TestDapClient.LOOPBACK.hostAddress!!] = InetAddress.getByName(OTHER_ADDRESS)
        val endpoint = open()
        val script = TestDapClient(TestTunnel(endpoint, 1L).open()).also { clients += it }
        assertEquals(true, script.call("initialize", initializeArguments()).boolean("success"))
        assertEquals(true, script.call("launch", json("program" to NODE_PROGRAM, "engine" to DebugAdapterContract.ENGINE_NODE)).boolean("success"))
        val targetId = script.findEvent(NODE_EVENT).obj("body")!!.string("targetId")!!
        val inspector = brokers.last().nodeInspector(targetId)!!
        fun upgrades(vouchingId: Long, vouch: Boolean): Int = Socket().use { socket ->
            val vouching = TestTunnel(endpoint, vouchingId).open(peerAddress = OTHER_ADDRESS)
            awaitSessions(endpoint, 2)
            socket.connect(InetSocketAddress(TestDapClient.LOOPBACK, endpoint.relayPort), 2_000)
            socket.soTimeout = 5_000
            val (input, output) = socket.getInputStream() to socket.getOutputStream()
            output.write("GET /json/list HTTP/1.1\r\nHost: 127.0.0.1\r\n\r\n".toByteArray(Charsets.US_ASCII))
            val list = HttpHead.read(input, 16 * 1024)!!
            assertEquals(200, list.status)
            DataInputStream(input).readFully(ByteArray(list.header("content-length")!!.toInt()))
            if (!vouch) vouching.hostClose().also { awaitSessions(endpoint, 1) }
            val upgrade = "GET /${inspector.id} HTTP/1.1\r\nHost: 127.0.0.1\r\nUpgrade: websocket\r\nConnection: Upgrade\r\n" +
                "Sec-WebSocket-Key: dGhlIHNhbXBsZSBub25jZQ==\r\nSec-WebSocket-Version: 13\r\n\r\n"
            output.write(upgrade.toByteArray(Charsets.US_ASCII))
            val status = HttpHead.read(input, 16 * 1024)!!.status!!
            if (vouch) vouching.hostClose().also { awaitSessions(endpoint, 1) } else assertEquals("the connection ends", -1, input.read())
            status
        }
        assertEquals(403, upgrades(2L, vouch = false))
        assertEquals("a new connection is refused too", 403, relayStatus(endpoint, TestDapClient.LOOPBACK))
        assertEquals(0, inspector.frontends.get())
        assertEquals(101, upgrades(3L, vouch = true))
        assertEquals(1, inspector.frontends.get())
    }

    @Test
    fun theTokenModeNeedsTheTokenAndBlocksAnAddressAfterRepeatedFailures() {
        val endpoint = open(scope = DebugAdapterContract.BIND_SCOPE_LOOPBACK, tokenMode = true)
        val token = store.token()
        val loopback = TestDapClient.LOOPBACK
        assertEquals("the token mode trusts no address by default", 403, relayStatus(endpoint, loopback))

        val good = initialized(endpoint, loopback)
        assertEquals(DapError.CODE_TOKEN_REQUIRED, TestDapClient.errorCode(good.call("threads")))
        val launched = good.call("launch", launchArguments("token" to token))
        assertEquals(true, launched.boolean("success"))
        assertEquals("the relay admits an address with a session that showed the token", 503, relayStatus(endpoint, loopback))
        assertEquals(true, good.call("disconnect", json("terminateDebuggee" to true)).boolean("success"))
        assertTrue(good.awaitEnd())

        repeat(3) { attempt ->
            val bad = initialized(endpoint, loopback)
            val wrong = if (attempt == 0) json("content" to "1", "program" to "x.js") else json("content" to "1", "program" to "x.js", "token" to "0".repeat(64))
            assertEquals(DapError.CODE_TOKEN_REJECTED, TestDapClient.errorCode(bad.call("launch", wrong)))
            assertTrue("a wrong token closes the connection", bad.awaitEnd())
        }
        awaitEvent(DebugAdapterContract.EVENT_WARNING)
        assertEquals(1, events.count { it == DebugAdapterContract.EVENT_WARNING })
        assertTrue("a blocked address is closed before anything is read", closedAtOnce(endpoint.dapPort, loopback))
        assertEquals(403, relayStatus(endpoint, loopback))
    }

    /** Sessions end once their clients close too. zh-CN: 客户端也关闭后会话才结束. */
    private fun awaitSessions(endpoint: DapEndpoint, count: Int) {
        val deadline = System.currentTimeMillis() + 5_000
        while (endpoint.activeSessionCount != count) {
            if (System.currentTimeMillis() > deadline) throw AssertionError("expected $count sessions, saw ${endpoint.activeSessionCount}")
            Thread.sleep(20)
        }
    }

    private fun awaitEvent(type: String) {
        val deadline = System.currentTimeMillis() + 5_000
        while (type !in events) {
            if (System.currentTimeMillis() > deadline) throw AssertionError("no $type event; saw $events")
            Thread.sleep(20)
        }
    }

    private companion object {

        /** TEST-NET-2: the address a moved computer is seen at. zh-CN: TEST-NET-2: 换了地址的电脑被视为的地址. */
        const val OTHER_ADDRESS = "198.51.100.7"

        const val NODE_EVENT = "autojs6.nodeInspector"

        /** A Node.js script of the scripted broker (never read). zh-CN: 可编程假宿主的 Node.js 脚本 (从不读取). */
        const val NODE_PROGRAM = "${ScriptedHostBroker.SCRIPTS_DIR}/probe-g5.mjs"

        fun json(vararg pairs: Pair<String, Any?>): JsonObject = JsonObject(pairs.associate { (key, value) ->
            key to when (value) {
                is String -> JsonPrimitive(value)
                is Boolean -> JsonPrimitive(value)
                is Number -> JsonPrimitive(value)
                else -> throw IllegalArgumentException(key)
            }
        })

        fun freePort(): Int = ServerSocket(0, 1, InetAddress.getByName("127.0.0.1")).use { it.localPort }

        /** This device's first non-loopback IPv4 address; skips the test without one. zh-CN: 本设备第一个非回环 IPv4 地址; 没有时跳过用例. */
        fun lanAddress(): InetAddress {
            val address = NetworkInterface.getNetworkInterfaces().toList()
                .filter { it.isUp && !it.isLoopback }
                .flatMap { it.inetAddresses.toList() }
                .firstOrNull { it is Inet4Address && !it.isLoopbackAddress && !it.isLinkLocalAddress }
            assumeTrue("the device has no non-loopback IPv4 address", address != null)
            return address!!
        }

        /** True when the server closes a fresh connection from [address] without sending anything. zh-CN: 服务端不发任何内容就关闭来自 [address] 的新连接时为 true. */
        fun closedAtOnce(port: Int, address: InetAddress): Boolean = Socket().use { socket ->
            socket.connect(InetSocketAddress(address, port), 2_000)
            socket.soTimeout = 3_000
            try {
                socket.getInputStream().read() == -1
            } catch (_: java.net.SocketTimeoutException) {
                false
            } catch (_: java.net.SocketException) {
                true
            }
        }

        /** The status and body of a GET of [path] through the relay from [address]. zh-CN: 从 [address] 经中继 GET [path] 的状态与正文. */
        fun relayGet(endpoint: DapEndpoint, address: InetAddress, path: String): Pair<Int, String> = Socket().use { socket ->
            socket.connect(InetSocketAddress(address, endpoint.relayPort), 2_000)
            socket.soTimeout = 5_000
            socket.getOutputStream().write("GET $path HTTP/1.1\r\nHost: ${address.hostAddress}:${endpoint.relayPort}\r\n\r\n".toByteArray(Charsets.US_ASCII))
            val input = socket.getInputStream()
            val head = HttpHead.read(input, 16 * 1024) ?: return@use 0 to ""
            val body = ByteArray(head.header("content-length")?.toInt() ?: 0).also { DataInputStream(input).readFully(it) }
            (head.status ?: 0) to String(body, Charsets.UTF_8)
        }

        /** The HTTP status the relay answers `/json/list` from [address] with; 0 when it closed without one. zh-CN: 中继对来自 [address] 的 `/json/list` 的 HTTP 状态; 未答就关闭时为 0. */
        fun relayStatus(endpoint: DapEndpoint, address: InetAddress): Int = Socket().use { socket ->
            socket.connect(InetSocketAddress(address, endpoint.relayPort), 2_000)
            socket.soTimeout = 5_000
            socket.getOutputStream().write("GET /json/list HTTP/1.1\r\nHost: 127.0.0.1\r\nConnection: close\r\n\r\n".toByteArray(Charsets.US_ASCII))
            val line = socket.getInputStream().bufferedReader(Charsets.US_ASCII).readLine().orEmpty()
            line.split(" ").getOrNull(1)?.toIntOrNull() ?: 0
        }

    }

}

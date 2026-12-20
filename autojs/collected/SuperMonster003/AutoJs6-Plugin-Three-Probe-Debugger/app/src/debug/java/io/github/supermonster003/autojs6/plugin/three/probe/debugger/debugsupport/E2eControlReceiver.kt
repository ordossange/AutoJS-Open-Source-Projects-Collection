package io.github.supermonster003.autojs6.plugin.three.probe.debugger.debugsupport

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Process
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.DebugAdapterRuntime
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingStore
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PeerAddressOverride
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.ServerSettingsStore
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import org.autojs.plugin.debug.adapter.api.IDebugAdapterCallback
import org.autojs.plugin.debug.adapter.api.IDebugAdapterSession
import org.autojs.plugin.debug.adapter.api.IDebugHostBroker
import org.autojs.plugin.debug.adapter.api.IDebugHostCallback
import org.autojs.plugin.debug.adapter.api.IDebugHostEventSink
import java.util.concurrent.Executors
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit

/**
 * Lets the computer-side end-to-end scripts (`tools/e2e/`) open and close the real listener of `:debug_adapter` with
 * a local stand-in broker, without AutoJs6: `adb shell am broadcast -n <package>/.debugsupport.E2eControlReceiver -a
 * <action> [--es broker scripted] [--es scope lan] [--ez tokenMode true]`. The default broker only announces itself (the transport checks of P3.2);
 * `broker=scripted` uses [ScriptedHostBroker] (the request mapping of P3.3), freshly created on each open that changes
 * or restarts it. Debug builds only; the receiver requires `android.permission.DUMP`, which `adb shell` holds and apps
 * do not. The result line is `ok state=<state> port=<port> broker=<kind>` or `error <text>`. Decision T144 adds `ALIAS`
 * (see a computer at another address), `PAIR` (store a paired record without the phone) and `REVOKE`. Roadmap P7.2
 * adds `KILL`: the `:debug_adapter` process kills itself shortly after answering, as the low memory killer would. Q232 A
 * (T309) adds `CONTINUE`: the Continue action of a pause notice for `--ei thread <id>`.
 * zh-CN: 让电脑端的端到端脚本 (`tools/e2e/`) 不经 AutoJs6, 用本地替身代理打开与关闭 `:debug_adapter` 中的真实监听:
 * `adb shell am broadcast -n <包名>/.debugsupport.E2eControlReceiver -a <action> [--es broker scripted] [--es scope lan] [--ez tokenMode true]`. 默认代理只做自我声明
 * (P3.2 的传输检查); `broker=scripted` 使用 [ScriptedHostBroker] (P3.3 的请求映射), 每次切换或重开时新建. 仅 debug 构建;
 * 接收器要求 `android.permission.DUMP`, `adb shell` 持有而应用没有. 结果行为 `ok state=<状态> port=<端口> broker=<类型>` 或 `error <说明>`.
 * 决策 T144 增加 `ALIAS` (把电脑看作来自另一个地址), `PAIR` (不经手机保存一条配对记录) 与 `REVOKE`. 路线图 P7.2 增加 `KILL`:
 * `:debug_adapter` 进程应答后不久自行结束, 与低内存杀手的效果相同. Q232 A (T309) 增加 `CONTINUE`: 对 `--ei thread <id>` 执行暂停通知的 "继续".
 */
class E2eControlReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val pending = goAsync()
        val appContext = context.applicationContext
        val action = intent.action
        val kind = intent.getStringExtra(EXTRA_BROKER) ?: BROKER_LOCAL
        // Roadmap P3.5: the bind scope and the token mode of this open (host overrides, nothing is saved).
        // zh-CN: 路线图 P3.5: 本次打开的监听范围与令牌模式 (宿主覆盖值, 不保存).
        val scope = intent.getStringExtra(EXTRA_SCOPE) ?: DebugAdapterContract.BIND_SCOPE_LOOPBACK
        val tokenMode = intent.getBooleanExtra(EXTRA_TOKEN_MODE, false)
        worker.execute {
            val (code, data) = try {
                when {
                    kind != BROKER_LOCAL && kind != BROKER_SCRIPTED -> RESULT_ERROR to "error unknown broker"
                    action == ACTION_OPEN -> open(appContext, kind, scope, tokenMode)
                    action == ACTION_CLOSE -> close()
                    action == ACTION_SETTINGS -> saveSettings(appContext, intent)
                    action == ACTION_ALIAS -> alias(intent)
                    action == ACTION_PAIR -> pair(appContext, intent)
                    action == ACTION_REVOKE -> revoke(appContext, intent)
                    action == ACTION_KILL -> kill()
                    action == ACTION_CONTINUE -> continueThread(appContext, intent)
                    else -> RESULT_ERROR to "error unknown action"
                }
            } catch (error: RuntimeException) {
                RESULT_ERROR to "error ${error.javaClass.simpleName}: ${error.message.orEmpty().take(200)}"
            }
            pending.setResult(code, data, null)
            pending.finish()
        }
    }

    /**
     * Q232 A (T309): what the Continue action of a pause notice does (`PauseActionReceiver`), for the paused thread
     * `--ei thread <id>` of whichever session has it; device scripts may not tap the notice (they never touch the screen).
     * zh-CN: Q232 A (T309): 与暂停通知的 "继续" 按钮 (`PauseActionReceiver`) 相同, 作用于 `--ei thread <id>` 所指的暂停线程, 不论它属于哪个会话;
     * 设备脚本不点按通知 (从不触碰屏幕).
     */
    private fun continueThread(context: Context, intent: Intent): Pair<Int, String> {
        val thread = intent.getIntExtra(EXTRA_THREAD, -1)
        if (thread < 0) return RESULT_ERROR to "error no thread"
        val runtime = DebugAdapterRuntime.get(context)
        val snapshots = LinkedBlockingQueue<RuntimeSnapshot>()
        val observer = DebugAdapterRuntime.SnapshotObserver { snapshots.offer(it) }
        runtime.addSnapshotObserver(observer)
        val snapshot = try {
            snapshots.poll(WAIT_SECONDS, TimeUnit.SECONDS)
        } finally {
            runtime.removeSnapshotObserver(observer)
        } ?: return RESULT_ERROR to "error no snapshot within $WAIT_SECONDS s"
        val session = snapshot.sessions.firstOrNull { session -> session.pauses.any { it.threadId == thread } }
            ?: return RESULT_ERROR to "error thread $thread is not paused"
        runtime.continueThread(session.id, thread)
        return RESULT_OK to "ok continue session=${session.id} thread=$thread"
    }

    /**
     * Roadmap P7.2: SIGKILL for this process once the answer is on its way (`run-as ... kill` cannot reach it on every
     * Android version).
     * zh-CN: 路线图 P7.2: 应答发出后对本进程发出 SIGKILL (`run-as ... kill` 并非在每个 Android 版本上都能做到).
     */
    private fun kill(): Pair<Int, String> {
        val pid = Process.myPid()
        Thread({
            Thread.sleep(KILL_DELAY_MS)
            Process.killProcess(pid)
        }, "probe-e2e-kill").apply { isDaemon = true }.start()
        return RESULT_OK to "ok killing pid=$pid"
    }

    private fun open(context: Context, kind: String, scope: String, tokenMode: Boolean): Pair<Int, String> {
        session?.let { current ->
            val status = current.status
            if (kind == brokerKind && status.getString(DebugAdapterContract.KEY_STATUS_STATE) == DebugAdapterContract.STATE_RUNNING &&
                status.getString(DebugAdapterContract.KEY_STATUS_BIND_SCOPE) == scope &&
                status.getBoolean(DebugAdapterContract.KEY_STATUS_TOKEN_MODE) == tokenMode
            ) {
                return RESULT_OK to describe(status)
            }
            close()
        }
        val broker = if (kind == BROKER_SCRIPTED) ScriptedHostBroker().also { scripted = it } else LocalBroker
        brokerKind = kind
        val recorder = StatusRecorder()
        val config = Bundle().apply {
            putInt(DebugAdapterContract.KEY_CONTRACT_VERSION, DebugAdapterContract.CONTRACT_VERSION)
            putString(DebugAdapterContract.KEY_SERVER_CONFIG_BIND_SCOPE, scope)
            putBoolean(DebugAdapterContract.KEY_SERVER_CONFIG_TOKEN_MODE, tokenMode)
        }
        val opened = try {
            DebugAdapterRuntime.get(context).openSession(config, broker, recorder, Process.myUid(), null)
        } catch (error: IllegalStateException) {
            return RESULT_ERROR to "error ${error.message.orEmpty().take(200)}"
        }
        session = opened
        val status = recorder.awaitSettled() ?: return RESULT_ERROR to "error no running or failed status within $WAIT_SECONDS s"
        val state = status.getString(DebugAdapterContract.KEY_STATUS_STATE)
        return (if (state == DebugAdapterContract.STATE_RUNNING) RESULT_OK else RESULT_ERROR) to describe(status)
    }

    /**
     * Roadmap P3.5: saves the bind scope and the token mode the next open without overrides uses (AutoJs6's own
     * `openServer`, for the device checks with the real host); only the extras given change.
     * zh-CN: 路线图 P3.5: 保存下次不带覆盖值的打开所用的监听范围与令牌模式 (AutoJs6 自己的 `openServer`, 用于真实宿主的设备检查); 只改给出的 extra.
     */
    private fun saveSettings(context: Context, intent: Intent): Pair<Int, String> {
        val store = ServerSettingsStore(context)
        val saved = store.load()
        val scope = intent.getStringExtra(EXTRA_SCOPE) ?: saved.bindScope
        if (scope != DebugAdapterContract.BIND_SCOPE_LOOPBACK && scope != DebugAdapterContract.BIND_SCOPE_LAN) return RESULT_ERROR to "error unknown scope"
        val tokenMode = if (intent.hasExtra(EXTRA_TOKEN_MODE)) intent.getBooleanExtra(EXTRA_TOKEN_MODE, false) else saved.tokenMode
        store.save(saved.copy(bindScope = scope, tokenMode = tokenMode))
        if (!intent.getBooleanExtra(EXTRA_RELOAD, false)) return RESULT_OK to "ok saved scope=$scope tokenMode=$tokenMode"
        // Roadmap P7.1: like saving on the settings page (decision T147), the running listener of AutoJs6's session
        // restarts with the new values. zh-CN: 路线图 P7.1: 与在设置页保存相同 (决策 T147), AutoJs6 会话中运行的监听按新值重启.
        val restarted = LinkedBlockingQueue<Boolean>()
        DebugAdapterRuntime.get(context).reloadSettings { restarted.offer(it) }
        val answer = restarted.poll(WAIT_SECONDS, TimeUnit.SECONDS) ?: return RESULT_ERROR to "error no reload answer within $WAIT_SECONDS s"
        return RESULT_OK to "ok saved scope=$scope tokenMode=$tokenMode restarted=$answer"
    }

    /**
     * Decision T144: makes the endpoint see the computer at `--es from` as `--es to` (both numeric IPv4), or forgets
     * every alias with `--ez clear true`; the device check of a pairing key from "another address" uses it.
     * zh-CN: 决策 T144: 让端点把 `--es from` 处的电脑看作 `--es to` (都是数字 IPv4 地址), 或用 `--ez clear true` 清除全部别名; 用于
     * 检查配对密钥在 "另一个地址" 上的设备检查.
     */
    private fun alias(intent: Intent): Pair<Int, String> {
        if (intent.getBooleanExtra(EXTRA_CLEAR, false)) {
            PeerAddressOverride.clear()
            return RESULT_OK to "ok aliases cleared"
        }
        val from = intent.getStringExtra(EXTRA_FROM) ?: return RESULT_ERROR to "error no from"
        val to = intent.getStringExtra(EXTRA_TO) ?: return RESULT_ERROR to "error no to"
        if (!isNumericIpv4(from) || !isNumericIpv4(to)) return RESULT_ERROR to "error numeric IPv4 addresses only"
        PeerAddressOverride.set(from, to)
        return RESULT_OK to "ok alias set"
    }

    /**
     * Decision T144: stores a paired record for the computer at `--es from` as "allow and remember" would, without the
     * phone, and answers `ok record=<id> key=<key>`. The key goes only to the calling script (the broadcast result), never
     * to a log; the script must not print it.
     * zh-CN: 决策 T144: 像 "允许并记住" 那样为 `--es from` 处的电脑保存一条配对记录 (不经手机), 应答 `ok record=<id> key=<key>`. 密钥只交给
     * 调用的脚本 (广播结果), 不进日志; 脚本不得打印它.
     */
    private fun pair(context: Context, intent: Intent): Pair<Int, String> {
        val from = intent.getStringExtra(EXTRA_FROM)?.takeIf(::isNumericIpv4) ?: return RESULT_ERROR to "error numeric IPv4 address in from"
        val created = PairingStore(context).pair(from, intent.getStringExtra(EXTRA_CLIENT_ID) ?: "probe-e2e", "3-Probe e2e")
        return RESULT_OK to "ok record=${created.record.id} key=${created.key}"
    }

    /**
     * Decision T144: revokes the record `--es record` like the management screen does (its sessions end).
     * zh-CN: 决策 T144: 像管理界面那样撤销记录 `--es record` (其会话随之结束).
     */
    private fun revoke(context: Context, intent: Intent): Pair<Int, String> {
        val id = intent.getStringExtra(EXTRA_RECORD) ?: return RESULT_ERROR to "error no record"
        DebugAdapterRuntime.get(context).revokePairedClient(id)
        return RESULT_OK to "ok revoked"
    }

    private fun isNumericIpv4(text: String): Boolean {
        val parts = text.split('.')
        return parts.size == 4 && parts.all { part -> part.isNotEmpty() && part.length <= 3 && part.all(Char::isDigit) && part.toInt() <= 255 }
    }

    private fun close(): Pair<Int, String> {
        val current = session
        session = null
        runCatching { current?.close() }
        scripted?.shutdown()
        scripted = null
        return RESULT_OK to "ok state=closed port=0"
    }

    private fun describe(status: Bundle): String {
        val state = status.getString(DebugAdapterContract.KEY_STATUS_STATE)
        val port = status.getInt(DebugAdapterContract.KEY_STATUS_DAP_PORT, 0)
        val prefix = if (state == DebugAdapterContract.STATE_RUNNING) "ok" else "error"
        val error = status.getString(DebugAdapterContract.KEY_STATUS_LAST_ERROR_CODE)?.let { " lastError=$it" }.orEmpty()
        val scope = status.getString(DebugAdapterContract.KEY_STATUS_BIND_SCOPE)
        val endpoints = status.getStringArray(DebugAdapterContract.KEY_STATUS_ENDPOINTS)?.size ?: 0
        return "$prefix state=$state port=$port broker=$brokerKind scope=$scope endpoints=$endpoints$error"
    }

    private class StatusRecorder : IDebugAdapterCallback.Stub() {

        private val statuses = LinkedBlockingQueue<Bundle>()

        override fun onStatus(status: Bundle?) {
            status?.let(statuses::offer)
        }

        override fun onEvent(event: Bundle?) = Unit

        override fun onTunnelFrame(frame: Bundle?) = Unit

        fun awaitSettled(): Bundle? {
            val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(WAIT_SECONDS)
            while (true) {
                val remaining = deadline - System.nanoTime()
                if (remaining <= 0) return null
                val status = statuses.poll(remaining, TimeUnit.NANOSECONDS) ?: return null
                when (status.getString(DebugAdapterContract.KEY_STATUS_STATE)) {
                    DebugAdapterContract.STATE_RUNNING, DebugAdapterContract.STATE_FAILED -> return status
                }
            }
        }

    }

    /**
     * A broker in this process that only announces itself; the DAP requests of later roadmap stages are not served.
     * zh-CN: 本进程内只做自我声明的代理; 不提供后续路线图阶段的 DAP 请求.
     */
    private object LocalBroker : IDebugHostBroker.Stub() {

        override fun getBrokerInfo(): Bundle = Bundle().apply {
            putInt(DebugAdapterContract.KEY_CONTRACT_VERSION, DebugAdapterContract.CONTRACT_VERSION)
            putString(DebugAdapterContract.KEY_BROKER_ID, "e2e-local-${Process.myPid()}")
            putLong(DebugAdapterContract.KEY_BROKER_HOST_VERSION_CODE, FakeHostBrokerService.HOST_VERSION_CODE)
            putStringArray(
                DebugAdapterContract.KEY_BROKER_EXCEPTION_FILTERS,
                arrayOf(DebugAdapterContract.EXCEPTION_FILTER_ALL, DebugAdapterContract.EXCEPTION_FILTER_UNCAUGHT),
            )
        }

        override fun dispatch(request: Bundle?, callback: IDebugHostCallback?) = Unit

        override fun subscribe(sink: IDebugHostEventSink?) = Unit

        override fun destroy(reason: Bundle?) = Unit

    }

    companion object {

        const val ACTION_OPEN = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.e2e.OPEN"

        const val ACTION_CLOSE = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.e2e.CLOSE"

        /** Roadmap P3.5: saves `--es scope` / `--ez tokenMode` as the plugin's settings. zh-CN: 路线图 P3.5: 把 `--es scope` / `--ez tokenMode` 保存为插件设置. */
        const val ACTION_SETTINGS = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.e2e.SETTINGS"

        /** Decision T144: `--es from <a> --es to <b>` or `--ez clear true`. zh-CN: 决策 T144: `--es from <a> --es to <b>` 或 `--ez clear true`. */
        const val ACTION_ALIAS = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.e2e.ALIAS"

        /** Decision T144: `--es from <address> [--es clientId <id>]`. zh-CN: 决策 T144: `--es from <地址> [--es clientId <id>]`. */
        const val ACTION_PAIR = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.e2e.PAIR"

        /** Decision T144: `--es record <id>`. zh-CN: 决策 T144: `--es record <id>`. */
        const val ACTION_REVOKE = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.e2e.REVOKE"

        /** Roadmap P7.2: the listener process kills itself. zh-CN: 路线图 P7.2: 监听进程自行结束. */
        const val ACTION_KILL = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.e2e.KILL"

        private const val KILL_DELAY_MS = 500L

        /**
         * Q232 A (T309): `--ei thread <id>`, the Continue action of a pause notice for that thread.
         * zh-CN: Q232 A (T309): `--ei thread <id>`, 对该线程执行暂停通知的 "继续".
         */
        const val ACTION_CONTINUE = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.e2e.CONTINUE"

        const val EXTRA_THREAD = "thread"

        const val EXTRA_CLIENT_ID = "clientId"

        const val EXTRA_RECORD = "record"

        const val EXTRA_FROM = "from"

        const val EXTRA_TO = "to"

        const val EXTRA_CLEAR = "clear"

        const val EXTRA_BROKER = "broker"

        const val BROKER_LOCAL = "local"

        const val BROKER_SCRIPTED = "scripted"

        /** Roadmap P3.5: `loopback` (default) or `lan`. zh-CN: 路线图 P3.5: `loopback` (默认) 或 `lan`. */
        const val EXTRA_SCOPE = "scope"

        /** Roadmap P3.5: boolean, the token mode (default off). zh-CN: 路线图 P3.5: 布尔值, 令牌模式 (默认关). */
        const val EXTRA_TOKEN_MODE = "tokenMode"

        /**
         * Roadmap P7.1: boolean with `SETTINGS`, restart the running listener with the saved values (default off).
         * zh-CN: 路线图 P7.1: 与 `SETTINGS` 一起使用的布尔值, 按保存的值重启运行中的监听 (默认关).
         */
        const val EXTRA_RELOAD = "reload"

        const val RESULT_OK = 1

        const val RESULT_ERROR = 2

        private const val WAIT_SECONDS = 10L

        private val worker = Executors.newSingleThreadExecutor { task -> Thread(task, "probe-e2e-control").apply { isDaemon = true } }

        /** Touched only on [worker]. zh-CN: 只在 [worker] 上访问. */
        private var session: IDebugAdapterSession? = null

        /** Touched only on [worker]. zh-CN: 只在 [worker] 上访问. */
        private var brokerKind = BROKER_LOCAL

        /** Touched only on [worker]. zh-CN: 只在 [worker] 上访问. */
        private var scripted: ScriptedHostBroker? = null

    }

}

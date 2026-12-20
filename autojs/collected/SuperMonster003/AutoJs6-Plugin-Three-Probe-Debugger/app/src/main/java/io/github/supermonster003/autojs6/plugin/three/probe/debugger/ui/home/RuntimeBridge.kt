package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.os.RemoteException
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingAnswer
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.service.UiBridgeService

/**
 * The screens' side of [UiBridgeService] (roadmap P4.1 / P4.2, decision T145): bound while the activity is started,
 * [snapshot] is Compose state on the main thread. Commands sent while unbound are dropped (the screens disable their
 * buttons until [connected]).
 * zh-CN: [UiBridgeService] 在界面一侧的对应物 (路线图 P4.1 / P4.2, 决策 T145): 在 Activity 启动期间绑定, [snapshot] 是主线程上的 Compose 状态.
 * 未绑定时发出的命令会被丢弃 (界面在 [connected] 之前禁用相应按钮).
 */
internal class RuntimeBridge(context: Context) {

    private val context = context.applicationContext

    var snapshot by mutableStateOf<RuntimeSnapshot?>(null)
        private set

    var connected by mutableStateOf(false)
        private set

    private var service: Messenger? = null

    private var bound = false

    private var nextRequest = 1

    private val pending = HashMap<Int, (Int) -> Unit>()

    private val incoming = Messenger(Handler(Looper.getMainLooper()) { message ->
        when (message.what) {
            UiBridgeService.MSG_SNAPSHOT -> {
                message.data?.getString(UiBridgeService.KEY_SNAPSHOT)?.let(RuntimeSnapshot::decode)?.let { snapshot = it }
            }
            UiBridgeService.MSG_APPLIED, UiBridgeService.MSG_ROTATED -> pending.remove(message.arg1)?.invoke(message.arg2)
        }
        true
    })

    private val connection = object : ServiceConnection {

        override fun onServiceConnected(name: ComponentName?, binder: IBinder?) {
            service = binder?.let(::Messenger)
            connected = service != null
            send(Message.obtain(null, UiBridgeService.MSG_SUBSCRIBE))
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            // The `:debug_adapter` process died; the binding brings it back. zh-CN: `:debug_adapter` 进程已结束; 绑定会把它拉起.
            service = null
            connected = false
            pending.clear()
        }

    }

    fun bind() {
        if (bound) return
        bound = context.bindService(Intent(context, UiBridgeService::class.java), connection, Context.BIND_AUTO_CREATE)
    }

    fun unbind() {
        if (!bound) return
        send(Message.obtain(null, UiBridgeService.MSG_UNSUBSCRIBE))
        runCatching { context.unbindService(connection) }
        bound = false
        service = null
        connected = false
        pending.clear()
    }

    /** [onDone] gets true when the running listener restarted. zh-CN: 运行中的监听被重启时 [onDone] 收到 true. */
    fun applySettings(onDone: (Boolean) -> Unit) {
        request(UiBridgeService.MSG_APPLY_SETTINGS) { onDone(it == 1) }
    }

    fun rotateToken(onDone: () -> Unit) {
        request(UiBridgeService.MSG_ROTATE_TOKEN) { onDone() }
    }

    fun revoke(recordId: String) {
        send(Message.obtain(null, UiBridgeService.MSG_REVOKE).apply { data = Bundle().apply { putString(UiBridgeService.KEY_RECORD, recordId) } })
    }

    fun continueThread(sessionId: Int, threadId: Int) {
        send(Message.obtain(null, UiBridgeService.MSG_CONTINUE, sessionId, threadId))
    }

    /** Q160 A (decision T174): the home page's answer to a pairing request. zh-CN: Q160 A (决策 T174): 首页对配对请求的回答. */
    fun answerPairing(requestId: Int, answer: PairingAnswer) {
        send(Message.obtain(null, UiBridgeService.MSG_ANSWER_PAIRING, requestId, answer.ordinal))
    }

    private fun request(what: Int, onReply: (Int) -> Unit) {
        val id = nextRequest++
        pending[id] = onReply
        if (!send(Message.obtain(null, what, id, 0))) pending.remove(id)
    }

    private fun send(message: Message): Boolean {
        val target = service ?: return false
        message.replyTo = incoming
        return try {
            target.send(message)
            true
        } catch (_: RemoteException) {
            false
        }
    }

}

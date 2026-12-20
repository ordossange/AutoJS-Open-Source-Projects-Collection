package io.github.supermonster003.autojs6.plugin.three.probe.debugger.service

import android.app.Service
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.os.RemoteException
import android.util.Log
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.DebugAdapterRuntime
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingAnswer
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import java.util.concurrent.CopyOnWriteArraySet

/**
 * The bridge between the plugin's screens in the default process and the runtime of the `:debug_adapter` process
 * (roadmap P4.1 / P4.2, decision T145). Not exported, so only this app binds it; binding starts the process, whose
 * runtime then reports `stopped` until AutoJs6 opens the service. A subscriber gets every [RuntimeSnapshot] as JSON (no
 * token, no pairing key); the commands apply the saved settings, revoke a paired computer, make a new token,
 * continue a paused thread and answer a pairing request (Q160 A). The screens stay in their own process, so a fault there never ends a debug session.
 * zh-CN: 默认进程中的插件界面与 `:debug_adapter` 进程中运行时之间的桥接 (路线图 P4.1 / P4.2, 决策 T145). 不导出, 只有本应用能绑定; 绑定会
 * 启动该进程, 其运行时在 AutoJs6 打开服务之前报告 `stopped`. 订阅者以 JSON 收到每个 [RuntimeSnapshot] (不含令牌与配对密钥); 命令包括应用
 * 已保存的设置, 撤销已配对的电脑, 生成新令牌, 继续暂停的线程与回答配对请求 (Q160 A). 界面留在自己的进程里, 那里出错不会结束调试会话.
 */
class UiBridgeService : Service() {

    private val runtime by lazy { DebugAdapterRuntime.get(this) }

    private val subscribers = CopyOnWriteArraySet<Messenger>()

    private val observer = DebugAdapterRuntime.SnapshotObserver { snapshot -> broadcast(snapshot) }

    private val messenger by lazy { Messenger(Handler(Looper.getMainLooper(), ::handle)) }

    override fun onBind(intent: Intent?): IBinder = messenger.binder

    override fun onDestroy() {
        runtime.removeSnapshotObserver(observer)
        subscribers.clear()
        super.onDestroy()
    }

    private fun handle(message: Message): Boolean {
        val replyTo = message.replyTo
        when (message.what) {
            MSG_SUBSCRIBE -> if (replyTo != null) {
                subscribers += replyTo
                // Adding the observer again hands every subscriber the current snapshot. zh-CN: 重新添加观察者会把当前快照交给每个订阅者.
                runtime.removeSnapshotObserver(observer)
                runtime.addSnapshotObserver(observer)
            }
            MSG_UNSUBSCRIBE -> if (replyTo != null) {
                subscribers -= replyTo
                if (subscribers.isEmpty()) runtime.removeSnapshotObserver(observer)
            }
            MSG_APPLY_SETTINGS -> {
                val request = message.arg1
                runtime.reloadSettings { restarted -> reply(replyTo, MSG_APPLIED, request, if (restarted) 1 else 0) }
            }
            MSG_REVOKE -> message.data?.getString(KEY_RECORD)?.let(runtime::revokePairedClient)
            MSG_ROTATE_TOKEN -> {
                val request = message.arg1
                runtime.rotateToken { reply(replyTo, MSG_ROTATED, request, 0) }
            }
            MSG_CONTINUE -> runtime.continueThread(message.arg1, message.arg2)
            MSG_ANSWER_PAIRING -> PairingAnswer.entries.getOrNull(message.arg2)?.let { runtime.answerPairing(message.arg1, it) }
            else -> return false
        }
        return true
    }

    private fun broadcast(snapshot: RuntimeSnapshot) {
        if (subscribers.isEmpty()) return
        val text = snapshot.encode()
        for (subscriber in subscribers) {
            val message = Message.obtain(null, MSG_SNAPSHOT).apply { data = Bundle().apply { putString(KEY_SNAPSHOT, text) } }
            if (!send(subscriber, message)) subscribers -= subscriber
        }
    }

    private fun reply(target: Messenger?, what: Int, request: Int, value: Int) {
        target ?: return
        send(target, Message.obtain(null, what, request, value))
    }

    private fun send(target: Messenger, message: Message): Boolean = try {
        target.send(message)
        true
    } catch (error: RemoteException) {
        Log.i(TAG, "A screen went away (${error.javaClass.simpleName})")
        false
    }

    internal companion object {

        private const val TAG = "ProbeUiBridge"

        /** `replyTo` subscribes to [MSG_SNAPSHOT]. zh-CN: `replyTo` 订阅 [MSG_SNAPSHOT]. */
        const val MSG_SUBSCRIBE = 1

        const val MSG_UNSUBSCRIBE = 2

        /** To a subscriber: [KEY_SNAPSHOT] holds the JSON. zh-CN: 发给订阅者: [KEY_SNAPSHOT] 为 JSON. */
        const val MSG_SNAPSHOT = 3

        /** `arg1` request id; answered with [MSG_APPLIED] (`arg2` 1 = the listener restarted). zh-CN: `arg1` 为请求 id; 以 [MSG_APPLIED] 回答. */
        const val MSG_APPLY_SETTINGS = 4

        const val MSG_APPLIED = 5

        /** [KEY_RECORD] names the paired record. zh-CN: [KEY_RECORD] 为配对记录 id. */
        const val MSG_REVOKE = 6

        /** `arg1` request id; answered with [MSG_ROTATED]. zh-CN: `arg1` 为请求 id; 以 [MSG_ROTATED] 回答. */
        const val MSG_ROTATE_TOKEN = 7

        const val MSG_ROTATED = 8

        /** `arg1` session id, `arg2` thread id. zh-CN: `arg1` 为会话 id, `arg2` 为线程 id. */
        const val MSG_CONTINUE = 9

        /**
         * Q160 A (decision T174): the home page answers the pending pairing request; `arg1` request id, `arg2` the
         * [PairingAnswer] ordinal.
         * zh-CN: Q160 A (决策 T174): 首页回答待确认的配对请求; `arg1` 为请求 id, `arg2` 为 [PairingAnswer] 的序号.
         */
        const val MSG_ANSWER_PAIRING = 10

        const val KEY_SNAPSHOT = "snapshot"

        const val KEY_RECORD = "record"

    }

}

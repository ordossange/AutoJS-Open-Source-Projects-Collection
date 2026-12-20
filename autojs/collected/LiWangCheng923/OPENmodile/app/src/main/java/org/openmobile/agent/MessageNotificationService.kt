/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import android.app.Notification
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.RemoteInput
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Process
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * No notification history, background AI calls or automatic sends. Read active notifications only
 * in an explicit named task, after both OS permission and this app's opt-in.
 */
class MessageNotificationService : NotificationListenerService() {
    override fun onListenerConnected() {
        super.onListenerConnected()
        live = this
        _connected.value = true
    }
    override fun onListenerDisconnected() {
        if (live === this) { live = null; _connected.value = false }
        super.onListenerDisconnected()
    }
    override fun onDestroy() {
        if (live === this) { live = null; _connected.value = false }
        super.onDestroy()
    }

    internal data class Candidate(
        val key: String, val pkg: String, val contact: String, val posted: Long,
        val context: String, val direct: Notification.Action?, val entry: PendingIntent?,
        val fingerprint: String
    )
    internal data class Lookup(val candidate: Candidate?, val reason: String)

    companion object {
        @Volatile private var live: MessageNotificationService? = null
        private val _connected = MutableStateFlow(false)
        val connected = _connected.asStateFlow()

        private fun prefs(c: Context) = c.getSharedPreferences("notification_reply", Context.MODE_PRIVATE)
        fun enabled(c: Context) = prefs(c).getBoolean("enabled", false)
        fun setEnabled(c: Context, enabled: Boolean) { prefs(c).edit().putBoolean("enabled", enabled).apply() }
        fun granted(c: Context): Boolean = runCatching {
            c.getSystemService(NotificationManager::class.java)
                .isNotificationListenerAccessGranted(ComponentName(c, MessageNotificationService::class.java))
        }.getOrDefault(false)

        internal fun lookup(c: Context, pkg: String, requested: String): Lookup {
            if (!LocalSettings(c).accepted || !enabled(c)) return Lookup(null, "通知辅助未开启")
            if (!granted(c)) return Lookup(null, "系统通知使用权未授权")
            val service = live ?: return Lookup(null, "通知监听尚未连接")
            val active = runCatching { service.activeNotifications }.getOrNull()
                ?: return Lookup(null, "系统未返回活动通知")
            val now = System.currentTimeMillis()
            val candidates = active.asSequence()
                .filter { it.packageName == pkg }
                .mapNotNull { runCatching { parse(it, pkg, requested, now) }.getOrNull() }
                .toList()
            return when(val index=NotificationReplyPolicy.uniqueIndex(candidates.map { true })) {
                -1 -> Lookup(null, "没有精确匹配的活动会话通知")
                -2 -> Lookup(null, "多个通知匹配同一名称，改用聊天搜索")
                else -> Lookup(candidates[index], "已找到唯一活动通知")
            }
        }

        private fun parse(sbn: StatusBarNotification, pkg: String, requested: String, now: Long): Candidate? {
            val n = sbn.notification
            val e = n.extras ?: return null
            val conv = e.getCharSequence(Notification.EXTRA_CONVERSATION_TITLE)?.toString().orEmpty()
            val title = e.getCharSequence(Notification.EXTRA_TITLE)?.toString().orEmpty()
            val messages = Notification.MessagingStyle.Message
                .getMessagesFromBundleArray(e.getParcelableArray(Notification.EXTRA_MESSAGES))
            val incoming = messages.mapNotNull { it.senderPerson?.name?.toString() ?: it.sender?.toString() }
            val latestIncoming = messages.lastOrNull()?.let { it.senderPerson != null || it.sender != null } == true
            // Conversation title wins; ordinary title is only safe as a navigation hint.
            val identity = conv.ifBlank { title.ifBlank { incoming.lastOrNull().orEmpty() } }
            if (!NotificationReplyPolicy.eligible(sbn.packageName, pkg, sbn.user == Process.myUserHandle(),
                    n.flags and Notification.FLAG_GROUP_SUMMARY != 0,
                    sbn.isOngoing, sbn.postTime, now, requested, identity)) return null
            if (e.getBoolean(Notification.EXTRA_IS_GROUP_CONVERSATION, false)) return null
            val directIdentity = NotificationReplyPolicy.directIdentity(requested,
                e.containsKey(Notification.EXTRA_IS_GROUP_CONVERSATION) &&
                    !e.getBoolean(Notification.EXTRA_IS_GROUP_CONVERSATION),
                conv, incoming, latestIncoming)
            val direct = if (!directIdentity) null else n.actions.orEmpty().filter { action ->
                val pending = action.actionIntent ?: return@filter false
                val inputs = action.remoteInputs.orEmpty()
                NotificationReplyPolicy.replyAction(action.semanticAction, action.title?.toString()?.trim().orEmpty(),
                    inputs.count { it.allowFreeFormInput }, inputs.size + action.dataOnlyRemoteInputs.orEmpty().size,
                    pending.creatorPackage == pkg,
                    Build.VERSION.SDK_INT < 31 || !pending.isImmutable,
                    Build.VERSION.SDK_INT >= 31 && action.isAuthenticationRequired)
            }.singleOrNull()
            val data = if (directIdentity) messages.takeLast(12).mapNotNull { m ->
                val text = m.text?.toString()?.trim()?.take(1000).orEmpty()
                if (text.isBlank() || m.dataUri != null) null else
                    "[${if(m.senderPerson == null && m.sender == null) "self" else "other"}] $text"
            }.joinToString("\n").takeLast(6500) else ""
            val entry = n.contentIntent?.takeIf { it.creatorPackage == pkg && (Build.VERSION.SDK_INT >= 31 && it.isActivity) }
            // This signature is in-memory only, rechecked before dispatch; the ledger persists no message text.
            val fingerprint = listOf(sbn.key, sbn.postTime.toString(), identity, data,
                direct?.remoteInputs?.singleOrNull()?.resultKey.orEmpty()).joinToString("\u0000")
            return Candidate(sbn.key, pkg, identity, sbn.postTime, data, direct, entry, fingerprint)
        }

        internal fun fresh(c: Context, prior: Candidate, requireDirect: Boolean): Candidate? {
            val current = lookup(c, prior.pkg, prior.contact).candidate ?: return null
            return current.takeIf { it.key == prior.key && it.fingerprint == prior.fingerprint &&
                if (requireDirect) it.direct != null && it.direct.actionIntent == prior.direct?.actionIntent
                else it.entry != null && it.entry == prior.entry }
        }

        /** Calling this is a SEND dispatch. A return from PendingIntent is not delivery evidence. */
        internal fun submit(c: Context, candidate: Candidate, text: String) {
            val action = requireNotNull(candidate.direct)
            val inputs = action.remoteInputs
            val input = requireNotNull(inputs.singleOrNull())
            val fill = Intent()
            RemoteInput.addResultsToIntent(inputs, fill, Bundle().apply { putCharSequence(input.resultKey, text) })
            RemoteInput.setResultsSource(fill, RemoteInput.SOURCE_FREE_FORM_INPUT)
            action.actionIntent.send(c, 0, fill)
        }
    }
}

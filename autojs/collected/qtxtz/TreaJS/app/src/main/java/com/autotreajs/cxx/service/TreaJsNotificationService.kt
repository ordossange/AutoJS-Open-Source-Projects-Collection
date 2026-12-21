package com.autotreajs.cxx.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import androidx.core.app.NotificationCompat
import com.autotreajs.cxx.core.TreaJsApp
import com.autotreajs.cxx.ui.MainActivity

/**
 * TreaJsNotificationService - 通知监听服务
 * 监听系统通知并触发 events.on("notification") 回调
 * 同时提供脚本运行的持久通知
 */
class TreaJsNotificationService : NotificationListenerService() {

    companion object {
        const val CHANNEL_ID = "treajs_notification"
        const val NOTIFICATION_ID = 1002
        const val ACTION_START = "com.autotreajs.cxx.NOTIFICATION_START"
        const val ACTION_STOP = "com.autotreajs.cxx.NOTIFICATION_STOP"

        @Volatile
        private var instance: TreaJsNotificationService? = null

        fun getInstance(): TreaJsNotificationService? = instance
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        createChannel()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> {
                startForeground(NOTIFICATION_ID, buildNotification())
            }
            ACTION_STOP -> {
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
            }
        }
        return START_STICKY
    }

    override fun onListenerConnected() {
        super.onListenerConnected()
        // 通知监听已连接
        TreaJsApp.getInstance().runtime.consoleApi
            .log("Notification listener connected")
    }

    override fun onListenerDisconnected() {
        super.onListenerDisconnected()
        instance = null
        // 尝试重新绑定
        requestRebind(android.content.ComponentName(this, TreaJsNotificationService::class.java))
    }

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        sbn ?: return
        try {
            val extras = sbn.notification.extras
            val title = extras.getString(Notification.EXTRA_TITLE) ?: ""
            val text = extras.getString(Notification.EXTRA_TEXT) ?: ""
            val packageName = sbn.packageName

            val data = mapOf(
                "package" to packageName,
                "title" to (title.toString()),
                "text" to (text.toString()),
                "id" to sbn.id.toString(),
                "postTime" to sbn.postTime.toString(),
                "isClearable" to sbn.isClearable.toString(),
                "tag" to (sbn.tag ?: ""),
            )

            // 触发事件回调
            TreaJsApp.getInstance().runtime.eventsApi.emit("notification", data)

            // 同时记录日志
            TreaJsApp.getInstance().runtime.consoleApi
                .info("Notification: [$packageName] $title - $text")
        } catch (e: Exception) {
            // 忽略解析错误
        }
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification?) {
        // 通知被移除时触发
        sbn ?: return
        TreaJsApp.getInstance().runtime.eventsApi.emit("notification_removed", mapOf(
            "package" to sbn.packageName,
            "id" to sbn.id.toString(),
            "tag" to (sbn.tag ?: "")
        ))
    }

    override fun onBind(intent: Intent?): IBinder? {
        return super.onBind(intent)
    }

    override fun onDestroy() {
        instance = null
        super.onDestroy()
    }

    private fun createChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "TreaJs通知",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "TreaJs脚本运行通知"
                setShowBadge(false)
            }
            (getSystemService(NOTIFICATION_SERVICE) as NotificationManager)
                .createNotificationChannel(channel)
        }
    }

    private fun buildNotification(): Notification {
        val pendingIntent = PendingIntent.getActivity(
            this, 0, Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("TreaJs")
            .setContentText("脚本引擎运行中")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentIntent(pendingIntent)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }
}

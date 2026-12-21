package com.autotreajs.cxx.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.autotreajs.cxx.floaty.CircularMenu
import com.autotreajs.cxx.floaty.MenuActionCallback
import com.autotreajs.cxx.core.TreaJsApp
import com.autotreajs.cxx.core.TreaJsRuntimeHolder
import com.autotreajs.cxx.ui.MainActivity

class TreaJsFloatyService : Service() {

    companion object {
        const val ACTION_SHOW_CIRCULAR_MENU = "com.autotreajs.cxx.SHOW_CIRCULAR_MENU"
        const val ACTION_HIDE_CIRCULAR_MENU = "com.autotreajs.cxx.HIDE_CIRCULAR_MENU"
        const val NOTIFICATION_CHANNEL_ID = "treajs_floaty_channel"
        const val NOTIFICATION_ID = 1001

        fun showCircularMenu(context: Context) {
            if (!com.autotreajs.cxx.permission.PermissionManager.hasOverlayPermission(context)) {
                return
            }
            try {
                val intent = Intent(context, TreaJsFloatyService::class.java).apply {
                    action = ACTION_SHOW_CIRCULAR_MENU
                }
                ContextCompat.startForegroundService(context, intent)
            } catch (e: Exception) {
                // 静默失败 - 启动服务失败不影响主流程
            }
        }

        fun hideCircularMenu(context: Context) {
            try {
                val intent = Intent(context, TreaJsFloatyService::class.java).apply {
                    action = ACTION_HIDE_CIRCULAR_MENU
                }
                ContextCompat.startForegroundService(context, intent)
            } catch (e: Exception) {
                // 静默失败
            }
        }
    }

    private var circularMenu: CircularMenu? = null

    private val menuCallback = object : MenuActionCallback {
        override fun onToast(message: String) {
            runCatching { TreaJsApp.getInstance().runtime.appApi.toast(message) }
        }
        override fun onStopAllScripts() {
            runCatching { TreaJsApp.getInstance().runtime.stopAllScripts() }
        }
        override fun onExecuteScript(scriptPath: String, code: String) {
            android.util.Log.d("FloatyService", "onExecuteScript 收到: path=$scriptPath, codeLen=${code.length}")
            try {
                val runtime = TreaJsRuntimeHolder.init(this@TreaJsFloatyService)
                android.util.Log.d("FloatyService", "runtime获取成功, isLightReady=${runtime.isLightReady}, nodeRunning=${com.autotreajs.cxx.core.TreaJsNodeEngine.isNodeRunning()}")
                runtime.executeScript(scriptPath, code)
                android.util.Log.d("FloatyService", "executeScript调用完成")
            } catch (e: Exception) {
                android.util.Log.e("FloatyService", "悬浮球执行脚本失败: ${e.message}", e)
                com.autotreajs.cxx.util.LogCollector.error("悬浮球执行脚本失败: ${e.message}")
            }
        }
        override fun onConsoleLog(message: String) {
            runCatching { TreaJsApp.getInstance().runtime.consoleApi.log(message) }
        }
    }

    override fun onCreate() {
        try {
            super.onCreate()
            createNotificationChannel()
            startForeground(NOTIFICATION_ID, buildNotification())
        } catch (_: Exception) {}
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // START_STICKY 重建时 intent 可能为 null，服务已存在则无需操作
        if (intent == null) {
            return START_STICKY
        }
        when (intent.action) {
            ACTION_SHOW_CIRCULAR_MENU -> {
                if (!com.autotreajs.cxx.permission.PermissionManager.hasOverlayPermission(this)) {
                    return START_STICKY
                }
                if (circularMenu == null) {
                    try {
                        circularMenu = CircularMenu(this, menuCallback)
                        circularMenu?.show()
                    } catch (e: Exception) {
                        circularMenu = null
                    }
                }
            }
            ACTION_HIDE_CIRCULAR_MENU -> {
                try {
                    circularMenu?.hide()
                } catch (e: Exception) {
                    // 静默失败
                }
                circularMenu = null
            }
        }
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        circularMenu?.hide()
        circularMenu = null
        super.onDestroy()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            try {
                val channel = NotificationChannel(
                    NOTIFICATION_CHANNEL_ID,
                    "悬浮窗服务",
                    NotificationManager.IMPORTANCE_LOW
                ).apply {
                    description = "TreaJs悬浮窗服务运行中"
                    setShowBadge(false)
                }
                val manager = getSystemService(NotificationManager::class.java)
                manager.createNotificationChannel(channel)
            } catch (_: Exception) {}
        }
    }

    private fun buildNotification(): Notification {
        return try {
            val pendingIntent = PendingIntent.getActivity(
                this,
                0,
                Intent(this, MainActivity::class.java),
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            NotificationCompat.Builder(this, NOTIFICATION_CHANNEL_ID)
                .setContentTitle("TreaJs")
                .setContentText("自动化服务运行中")
                .setSmallIcon(android.R.drawable.ic_menu_manage)
                .setOngoing(true)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setContentIntent(pendingIntent)
                .build()
        } catch (e: Exception) {
            NotificationCompat.Builder(this, "")
                .setContentTitle("TreaJs")
                .setSmallIcon(android.R.drawable.ic_menu_manage)
                .build()
        }
    }
}

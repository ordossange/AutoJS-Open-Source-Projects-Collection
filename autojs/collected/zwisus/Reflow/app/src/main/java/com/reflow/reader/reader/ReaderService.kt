package com.reflow.reader.reader

import android.Manifest
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationManagerCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat

/**
 * Keeps the process alive and exposes transport controls while Reflow is speaking.
 * The actual TextToSpeech instance lives in [ReaderEngine] so the Activity, the
 * notification actions and the foreground service all drive the same state machine.
 */
class ReaderService : Service() {
    override fun onCreate() {
        super.onCreate()
        isRunning = true
        ReaderNotifications.ensureChannel(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_PAUSE -> ReaderEngine.pause()
            ACTION_RESUME -> ReaderEngine.resume()
            ACTION_STOP -> {
                ReaderEngine.stop()
                stopSelf()
                return START_NOT_STICKY
            }

            else -> {
                val state = ReaderEngine.state
                if (state.isActive) {
                    promoteToForeground(state)
                } else {
                    stopSelf()
                }
            }
        }
        return START_NOT_STICKY
    }

    private fun promoteToForeground(state: ReaderUiState) {
        val type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
        } else {
            0
        }
        ServiceCompat.startForeground(
            this,
            ReaderNotifications.NOTIFICATION_ID,
            ReaderNotifications.build(this, state),
            type,
        )
    }

    override fun onDestroy() {
        isRunning = false
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        const val ACTION_SYNC = "com.reflow.reader.action.SYNC"
        const val ACTION_PAUSE = "com.reflow.reader.action.PAUSE"
        const val ACTION_RESUME = "com.reflow.reader.action.RESUME"
        const val ACTION_STOP = "com.reflow.reader.action.STOP"

        @Volatile
        var isRunning: Boolean = false
            private set

        /**
         * Called by [ReaderEngine] after every meaningful state transition. Active
         * reading states are promoted to a foreground service; leaving them removes
         * the notification immediately.
         */
        fun onStateChanged(context: Context, state: ReaderUiState) {
            if (state.isActive) {
                val intent = Intent(context, ReaderService::class.java).setAction(ACTION_SYNC)
                if (!isRunning) {
                    ContextCompat.startForegroundService(context, intent)
                } else {
                    ReaderNotifications.ensureChannel(context)
                    val notificationsAllowed =
                        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                            ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.POST_NOTIFICATIONS,
                            ) == PackageManager.PERMISSION_GRANTED
                    if (notificationsAllowed) {
                        NotificationManagerCompat.from(context)
                            .notify(ReaderNotifications.NOTIFICATION_ID, ReaderNotifications.build(context, state))
                    }
                }
            } else if (isRunning) {
                context.stopService(Intent(context, ReaderService::class.java))
            }
        }
    }
}

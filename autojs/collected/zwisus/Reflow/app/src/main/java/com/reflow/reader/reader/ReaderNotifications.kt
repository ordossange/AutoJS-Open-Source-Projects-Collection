package com.reflow.reader.reader

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Color
import androidx.core.app.NotificationCompat
import com.reflow.reader.MainActivity
import com.reflow.reader.R

object ReaderNotifications {
    const val CHANNEL_ID = "reflow_reader_playback"
    const val NOTIFICATION_ID = 4101

    fun ensureChannel(context: Context) {
        val manager = context.getSystemService(NotificationManager::class.java) ?: return
        val channel = NotificationChannel(
            CHANNEL_ID,
            "朗读播放",
            NotificationManager.IMPORTANCE_LOW,
        ).apply {
            description = "朗读进度、暂停与继续控制"
            setShowBadge(false)
            lockscreenVisibility = Notification.VISIBILITY_PUBLIC
        }
        manager.createNotificationChannel(channel)
    }

    fun build(context: Context, state: ReaderUiState): Notification {
        ensureChannel(context)
        val title: String
        val body: String
        when (state.phase) {
            ReaderPhase.PLAYING -> {
                title = "正在朗读 · ${state.index + 1} / ${state.total}"
                body = state.currentSegment.previewForNotification()
            }

            ReaderPhase.PAUSED -> {
                title = "已暂停 · ${state.index + 1} / ${state.total}"
                body = state.currentSegment.previewForNotification() + " · 点按继续"
            }

            ReaderPhase.PREPARING -> {
                title = "正在准备朗读…"
                body = "正在合成本段语音"
            }

            else -> {
                title = "Reflow 朗读"
                body = "返回 Reflow 继续整理文本"
            }
        }

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setColor(Color.rgb(31, 90, 75))
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setContentIntent(appPendingIntent(context))
            .setOnlyAlertOnce(true)
            .setSilent(true)
            .setOngoing(true)
            .setShowWhen(false)
            .setCategory(NotificationCompat.CATEGORY_TRANSPORT)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)

        if (state.phase == ReaderPhase.PLAYING || state.phase == ReaderPhase.PAUSED) {
            builder.setProgress(state.total, state.index, false)
        } else {
            builder.setProgress(0, 0, state.phase == ReaderPhase.PREPARING)
        }

        if (state.phase == ReaderPhase.PLAYING) {
            builder.addAction(
                R.drawable.ic_pause,
                "暂停",
                servicePendingIntent(context, ReaderService.ACTION_PAUSE, 11),
            )
        } else if (state.phase == ReaderPhase.PAUSED) {
            builder.addAction(
                R.drawable.ic_play,
                "继续",
                servicePendingIntent(context, ReaderService.ACTION_RESUME, 12),
            )
        }
        if (state.phase != ReaderPhase.IDLE && state.phase != ReaderPhase.FINISHED) {
            builder.addAction(
                R.drawable.ic_stop,
                "停止",
                servicePendingIntent(context, ReaderService.ACTION_STOP, 13),
            )
        }
        return builder.build()
    }

    private fun appPendingIntent(context: Context): PendingIntent {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_SINGLE_TOP or
                Intent.FLAG_ACTIVITY_REORDER_TO_FRONT
        }
        return PendingIntent.getActivity(
            context,
            10,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    private fun servicePendingIntent(
        context: Context,
        action: String,
        requestCode: Int,
    ): PendingIntent {
        val intent = Intent(context, ReaderService::class.java).setAction(action)
        return PendingIntent.getService(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    private fun String?.previewForNotification(): String {
        val compact = this.orEmpty().replace(Regex("\\s+"), " ").trim()
        return if (compact.length > 110) compact.take(110) + "…" else compact
    }
}

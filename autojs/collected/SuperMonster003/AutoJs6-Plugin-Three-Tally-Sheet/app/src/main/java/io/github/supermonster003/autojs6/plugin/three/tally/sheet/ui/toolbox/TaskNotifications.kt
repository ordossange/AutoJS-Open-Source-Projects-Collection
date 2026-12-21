package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R

/**
 * The notification channel of the toolbox tasks (roadmap D41, P4.1, P4.2): created when the plugin process starts, so
 * the settings can open it before the first task; the task service posts its progress and results on it.
 * zh-CN: 工具箱任务的通知渠道 (路线图 D41, P4.1, P4.2): 插件进程启动时创建, 以便第一个任务之前设置页就能打开它; 任务服务在其上发布进度与结果.
 */
internal object TaskNotifications {

    /** The channel of the toolbox tasks. zh-CN: 工具箱任务的通知渠道. */
    const val CHANNEL_TASKS = "toolbox_tasks"

    /** Creates the channel; creating it again only refreshes its localized name. zh-CN: 创建通知渠道; 重复创建只会刷新其本地化名称. */
    fun createChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val channel = NotificationChannel(CHANNEL_TASKS, context.getString(R.string.notification_channel_tasks), NotificationManager.IMPORTANCE_LOW).apply {
            setShowBadge(false)
        }
        runCatching { manager(context)?.createNotificationChannel(channel) }
    }

    fun canNotify(context: Context): Boolean = Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

    fun manager(context: Context): NotificationManager? = context.getSystemService(NotificationManager::class.java)

}

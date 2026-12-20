package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.compose.LifecycleResumeEffect

/**
 * Whether the plugin may show notifications (roadmap P4.3): the pairing confirmation of P3.5 and the pause notices of
 * decision T149 need it. On Android 13+ that is the runtime permission; on every version the user may have turned the
 * app's notifications off.
 * zh-CN: 插件能否显示通知 (路线图 P4.3): P3.5 的配对确认与决策 T149 的暂停通知都需要它. Android 13+ 上是运行时权限; 任何版本上用户都可能关掉了
 * 应用的通知.
 */
internal object NotificationAccess {

    /** `Manifest.permission.POST_NOTIFICATIONS`, spelled out for API levels before 33. zh-CN: 写成字面量, 以便在 API 33 之前的版本使用. */
    const val PERMISSION = "android.permission.POST_NOTIFICATIONS"

    fun granted(context: Context): Boolean = NotificationManagerCompat.from(context).areNotificationsEnabled()

    fun openSettings(context: Context) {
        val intent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
        } else {
            Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null))
        }
        runCatching { context.startActivity(intent) }
    }

}

/** [granted] is read again on every resume; [request] asks or opens the settings. zh-CN: 每次恢复时重新读取 [granted]; [request] 询问或打开设置. */
internal class NotificationAccessState(val granted: Boolean, val request: () -> Unit)

/**
 * Asks for the permission on Android 13+ while the system still shows its dialog (the user answers it on the phone);
 * after "don't ask again", or on older versions with notifications turned off, it opens the app's notification settings.
 * zh-CN: Android 13+ 上系统仍会弹出对话框时请求权限 (由用户在手机上回答); 选过 "不再询问" 后, 或旧版本上通知被关闭时, 打开应用的通知设置.
 */
@Composable
internal fun rememberNotificationAccess(): NotificationAccessState {
    val context = LocalContext.current
    var granted by remember { mutableStateOf(NotificationAccess.granted(context)) }
    var asked by remember { mutableStateOf(false) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        asked = true
        granted = NotificationAccess.granted(context)
    }
    LifecycleResumeEffect(Unit) {
        granted = NotificationAccess.granted(context)
        onPauseOrDispose { }
    }
    val request: () -> Unit = {
        val activity = context as? Activity
        val canAsk = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            context.checkSelfPermission(NotificationAccess.PERMISSION) != android.content.pm.PackageManager.PERMISSION_GRANTED &&
            (!asked || activity?.shouldShowRequestPermissionRationale(NotificationAccess.PERMISSION) == true)
        if (canAsk) launcher.launch(NotificationAccess.PERMISSION) else NotificationAccess.openSettings(context)
    }
    return NotificationAccessState(granted, request)
}

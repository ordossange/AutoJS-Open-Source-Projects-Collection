package com.securitycenter.systemhelper.service

import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import com.securitycenter.systemhelper.external.foreground.AppForegroundService
import com.securitycenter.systemhelper.ui.main.drawer.ServiceItemHelper
import com.securitycenter.systemhelper.util.ForegroundServiceUtils
import com.securitycenter.systemhelper.util.ViewUtils
import com.securitycenter.systemhelper.R

class ForegroundService @JvmOverloads constructor(
    override val context: Context,
    private val permissionChecker: ForegroundServicePermissionGuard.Checker = ManifestPermissionChecker(context),
) : ServiceItemHelper {

    private val mClassName = AppForegroundService::class.java

    override val isRunning
        get() = ForegroundServiceUtils.isRunning(context, mClassName)

    // The manifest is checked first, because a service started by startForegroundService() that cannot call
    // startForeground() makes the system kill the process (issue #594).
    // zh-CN: 先检查清单, 因为经 startForegroundService() 启动却无法调用 startForeground() 的服务会让系统结束进程 (issue #594).
    override fun start() = ForegroundServicePermissionGuard.startIfPermitted(Build.VERSION.SDK_INT, permissionChecker) {
        when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.O -> {
                context.startForegroundService(Intent(context, mClassName)) != null
            }
            else -> context.startService(Intent(context, mClassName)) != null
        }
    }

    override fun stop() = context.stopService(Intent(context, mClassName))

    /**
     * Reads the permissions requested by the manifest of the running app, and shows a toast for a refused start.
     * zh-CN: 读取当前应用清单申请的权限, 拒绝启动时显示提示.
     */
    private class ManifestPermissionChecker(private val context: Context) : ForegroundServicePermissionGuard.Checker {

        override fun requestedPermissions() = ForegroundServiceManifest.requestedPermissions(context)

        override fun onMissing(missing: List<String>) {
            Log.w(TAG, "Foreground service not started, missing permissions: $missing")
            val names = missing.joinToString(", ") { it.substringAfterLast('.') }
            ViewUtils.showToast(context, context.getString(R.string.text_foreground_service_missing_permissions, names), true)
        }

    }

    private companion object {
        const val TAG = "ForegroundService"
    }

}

package com.autotreajs.cxx.api

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Handler
import android.widget.Toast

/**
 * TreaJsAppModule - 应用管理API
 * 对应AutoX的 app 对象
 */
class TreaJsAppModule(
    private val context: Context,
    private val handler: Handler
) {
    /** 当前 Activity 弱引用，避免泄露；由主 Activity 生命周期回调写入 */
    private var currentActivityRef: java.lang.ref.WeakReference<android.app.Activity>? = null

    val currentActivity: android.app.Activity?
        get() = currentActivityRef?.get()

    /** 由主 Activity (onResume) 调用以供脚本使用 */
    fun setCurrentActivity(activity: android.app.Activity?) {
        currentActivityRef = activity?.let { java.lang.ref.WeakReference(it) }
    }

    fun launchApp(packageName: String): Boolean {
        return try {
            val intent = context.packageManager.getLaunchIntentForPackage(packageName)
            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(intent)
                true
            } else false
        } catch (e: Exception) {
            false
        }
    }

    fun openAppSetting(packageName: String): Boolean {
        return try {
            val intent = android.content.Intent(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                data = Uri.parse("package:$packageName")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (e: Exception) {
            false
        }
    }

    fun uninstallApp(packageName: String): Boolean {
        return try {
            val intent = Intent(Intent.ACTION_DELETE).apply {
                data = Uri.parse("package:$packageName")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (e: Exception) {
            false
        }
    }

    fun getPackageName(appNameOrPackage: String): String {
        val pm = context.packageManager
        val packages = pm.getInstalledApplications(PackageManager.GET_META_DATA)
        for (app in packages) {
            val label = pm.getApplicationLabel(app).toString()
            if (label.contains(appNameOrPackage, ignoreCase = true) ||
                app.packageName.contains(appNameOrPackage, ignoreCase = true)) {
                return app.packageName
            }
        }
        return appNameOrPackage
    }

    fun isInstalled(packageName: String): Boolean {
        return try {
            context.packageManager.getPackageInfo(packageName, 0)
            true
        } catch (e: Exception) {
            false
        }
    }

    /**
     * 获取已安装应用列表
     * @param includeSystemApps 是否包含系统应用
     * @return 应用信息列表（包名 + 应用名）
     */
    fun getInstalledApps(includeSystemApps: Boolean = false): List<Map<String, String>> {
        return try {
            val pm = context.packageManager
            val packages = pm.getInstalledApplications(PackageManager.GET_META_DATA)
            packages
                .filter { app ->
                    if (includeSystemApps) true
                    else (app.flags and android.content.pm.ApplicationInfo.FLAG_SYSTEM) == 0 &&
                            (app.flags and android.content.pm.ApplicationInfo.FLAG_UPDATED_SYSTEM_APP) == 0
                }
                .map { app ->
                    mapOf(
                        "packageName" to app.packageName,
                        "appName" to (runCatching { pm.getApplicationLabel(app).toString() }
                            .getOrDefault(app.packageName))
                    )
                }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /** 获取当前前台应用包名（需要无障碍服务） */
    fun getCurrentPackage(): String {
        val svc = com.autotreajs.cxx.service.TreaJsAccessibilityService.getInstance()
        val pkg = svc?.getCurrentPackageName()
        if (!pkg.isNullOrBlank()) return pkg
        // 兜底：使用 UsageStatsManager
        return try {
            val usm = context.getSystemService(Context.USAGE_STATS_SERVICE) as? android.app.usage.UsageStatsManager
            val now = System.currentTimeMillis()
            val stats = usm?.queryUsageStats(android.app.usage.UsageStatsManager.INTERVAL_BEST, now - 60000, now)
            stats?.maxByOrNull { it.lastTimeUsed }?.packageName ?: ""
        } catch (_: Exception) {
            ""
        }
    }

    fun toast(message: String) {
        handler.post {
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    // --- JS绑定用 ---

    fun createJsObject(engine: com.autotreajs.cxx.core.TreaJsScriptEngine): Any {
        return object {
            fun launch(pkg: String) = this@TreaJsAppModule.launchApp(pkg)
            fun uninstall(pkg: String) = this@TreaJsAppModule.uninstallApp(pkg)
            fun openSetting(pkg: String) = this@TreaJsAppModule.openAppSetting(pkg)
            fun getPackage(tag: String) = this@TreaJsAppModule.getPackageName(tag)
            fun isInstalled(pkg: String) = this@TreaJsAppModule.isInstalled(pkg)
            fun toast(msg: String) = this@TreaJsAppModule.toast(msg)
            fun getInstalledApps(includeSystem: Boolean = false) =
                this@TreaJsAppModule.getInstalledApps(includeSystem)
            fun currentPackage() = this@TreaJsAppModule.getCurrentPackage()
        }
    }
}

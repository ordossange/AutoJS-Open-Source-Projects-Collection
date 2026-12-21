package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui

import android.content.Context
import android.os.Build
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.NotificationAccess
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.RecentFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolboxPreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.update.AppUpdateStore
import java.io.File

/**
 * The settings the home screen device tests touch (roadmap P4.1): [prepare] saves the toolbox, recent files, update and
 * appearance preferences, turns the automatic update check off, grants the notification permission (API 33+, so a
 * start does not ask) and makes an empty working folder; [restore] puts the preferences back and deletes the folder.
 * The notification permission stays granted: revoking a runtime permission kills the process under test. Adapted from
 * 3-Paper PDF.
 * zh-CN: 首页设备测试会触及的设置 (路线图 P4.1): [prepare] 保存工具箱, 最近文件, 更新与外观偏好, 关闭自动更新检查, 授予通知权限 (API 33+,
 * 使开始时不再询问), 并建立空的工作目录; [restore] 还原偏好并删除该目录. 通知权限保持授予: 撤销运行时权限会结束被测进程. 改编自 3-Paper PDF.
 */
internal class ToolboxTestEnvironment(name: String) {

    val context: Context get() = InstrumentationRegistry.getInstrumentation().targetContext

    /** The working folder of the test, under the cache. zh-CN: 测试的工作目录, 位于缓存下. */
    val root = File(InstrumentationRegistry.getInstrumentation().targetContext.cacheDir, name)

    private var saved: Map<String, Map<String, Any?>> = emptyMap()

    fun prepare() {
        saved = FILES.associateWith { file -> prefs(file).all.toMap() }
        AppUpdateStore.of(context).automaticChecks = false
        NotificationAccess.markAsked(context)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            InstrumentationRegistry.getInstrumentation().uiAutomation.grantRuntimePermission(context.packageName, NotificationAccess.PERMISSION)
        }
        root.deleteRecursively()
        root.mkdirs()
    }

    fun restore() {
        FILES.forEach { file ->
            val editor = prefs(file).edit().clear()
            saved[file].orEmpty().forEach { (key, value) ->
                when (value) {
                    is Boolean -> editor.putBoolean(key, value)
                    is Int -> editor.putInt(key, value)
                    is Long -> editor.putLong(key, value)
                    is Float -> editor.putFloat(key, value)
                    is String -> editor.putString(key, value)
                    is Set<*> -> editor.putStringSet(key, value.filterIsInstance<String>().toSet())
                }
            }
            editor.commit()
        }
        root.deleteRecursively()
    }

    private fun prefs(file: String) = context.getSharedPreferences(file, Context.MODE_PRIVATE)

    private companion object {
        val FILES = listOf(ToolboxPreferences.FILE, RecentFiles.FILE, AppUpdateStore.FILE, AppearancePreferences.FILE)
    }

}

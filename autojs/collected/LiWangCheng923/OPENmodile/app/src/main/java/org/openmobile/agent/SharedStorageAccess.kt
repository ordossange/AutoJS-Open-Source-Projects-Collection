/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Environment
import android.provider.Settings
import android.view.WindowManager
import java.io.File

internal object ScreenshotPrivacy {
    private fun prefs(c: Context)=c.getSharedPreferences("capture_privacy",Context.MODE_PRIVATE)
    // System screenshots of this app are allowed by default. No task screenshot is triggered here.
    fun blocking(c: Context)=prefs(c).getBoolean("block_screenshots",false)
    fun set(activity: Activity,value: Boolean) {
        prefs(activity).edit().putBoolean("block_screenshots",value).apply()
        apply(activity)
    }
    fun apply(activity: Activity) {
        if(blocking(activity))activity.window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        else activity.window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
    }
}

internal object SharedStorageAccess {
    private fun prefs(c: Context)=c.getSharedPreferences("shared_storage_permission",Context.MODE_PRIVATE)
    fun granted()=Environment.isExternalStorageManager()
    fun shouldOffer(c: Context)=!granted()&&!prefs(c).getBoolean("offered_v1",false)
    fun markOffered(c: Context){prefs(c).edit().putBoolean("offered_v1",true).apply()}
    fun requestIntent(c: Context)=Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,Uri.parse("package:"+c.packageName))
    fun fallbackIntent()=Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)
    @Suppress("DEPRECATION")
    private fun root()=Environment.getExternalStorageDirectory().canonicalFile
    fun rootUri(): Uri {
        check(granted()){"请先允许管理所有文件"}
        return Uri.fromFile(root())
    }
    fun isShared(uri: Uri)=uri.scheme=="file"
    /** Only primary shared storage; skip Android, hidden directories, and symlink escapes. */
    fun checkedFile(uri: Uri, directory: Boolean?=null): File {
        check(granted()){"文件管理权限已撤销，请重新授权"}
        require(uri.scheme=="file"&&uri.authority.isNullOrEmpty()){"非法文件路径"}
        val base=root()
        val original=File(requireNotNull(uri.path)).absoluteFile
        val canonical=original.canonicalFile
        require(canonical.path==original.path){"不访问符号链接或重定向路径"}
        require(canonical==base||canonical.path.startsWith(base.path+File.separator)){"不在共享存储目录"}
        val relative=canonical.relativeTo(base)
        require(SharedStoragePolicy.allowedRelative(relative.path)){"不访问 Android 应用目录或隐藏路径"}
        if(directory==true)require(canonical.isDirectory&&canonical.canRead()){"目录不可读"}
        if(directory==false)require(canonical.isFile&&canonical.canRead()){"文件不可读"}
        return canonical
    }
}

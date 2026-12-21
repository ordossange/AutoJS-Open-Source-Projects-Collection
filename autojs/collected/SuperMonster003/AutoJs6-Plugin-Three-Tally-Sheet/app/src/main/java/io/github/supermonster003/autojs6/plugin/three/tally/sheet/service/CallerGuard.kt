package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.content.Context
import android.content.pm.PackageManager
import android.os.Binder
import android.os.Process
import org.autojs.plugin.xlsx.api.XlsxActions

/**
 * Who may call the XLSX service (roadmap Q20 (b), D60). The manifest permission already limits the signed entry to apps
 * holding `org.autojs.permission.PLUGIN`; this guard additionally requires the calling uid to own the AutoJs6 host
 * package and to be signed like this plugin. The packaged entry serves any app holding the normal permission
 * `org.autojs.plugin.xlsx.permission.RUNTIME`, and [forCaller] binds a returned handle to the uid that opened it, so
 * one packaged app cannot use the handles of another. Calls from the plugin's own uid (the instrumentation runner)
 * pass only in debug builds.
 * zh-CN: 谁可以调用 XLSX 服务 (路线图 Q20 (b), D60). 清单权限已把签名入口限于持有 `org.autojs.permission.PLUGIN` 的应用; 本守卫
 * 另外要求调用方 uid 拥有 AutoJs6 宿主包并与本插件同签名. 打包入口服务任何持有普通权限 `org.autojs.plugin.xlsx.permission.RUNTIME`
 * 的应用, [forCaller] 把返回的句柄绑定到打开它的 uid, 因此一个打包应用不能使用另一个的句柄. 来自插件自身 uid 的调用 (仪器测试
 * 运行器) 只在 debug 构建中放行.
 */
internal class CallerGuard(
    private val context: Context,
    private val allowOwnUid: Boolean,
    val packaged: Boolean = false,
    private val ownerUid: Int? = null,
) {

    private val packageManager: PackageManager = context.applicationContext.packageManager

    /**
     * Must run on the Binder thread of the call, before any dispatch, so the calling uid is the caller's.
     * zh-CN: 必须在该调用的 Binder 线程上, 在任何分派之前运行, 这样调用方 uid 才是调用方的.
     */
    fun check() {
        val uid = Binder.getCallingUid()
        if (ownerUid != null && uid != ownerUid) {
            throw SecurityException("The XLSX handle belongs to another uid")
        }
        if (uid == Process.myUid()) {
            if (allowOwnUid) return
            throw SecurityException("The XLSX service does not serve its own uid")
        }
        if (packaged) {
            if (context.checkPermission(XlsxActions.PACKAGED_PERMISSION, Binder.getCallingPid(), uid) != PackageManager.PERMISSION_GRANTED) {
                throw SecurityException("The caller lacks the XLSX runtime permission")
            }
            return
        }
        val packages = packageManager.getPackagesForUid(uid).orEmpty()
        if (packages.none { it in HOST_PACKAGES }) {
            throw SecurityException("The XLSX service only serves the AutoJs6 host")
        }
        if (packageManager.checkSignatures(uid, Process.myUid()) != PackageManager.SIGNATURE_MATCH) {
            throw SecurityException("The caller is not signed like the XLSX plugin")
        }
    }

    /** Checks the caller and answers a guard bound to its uid. zh-CN: 检查调用方, 返回绑定其 uid 的守卫. */
    fun forCaller(): CallerGuard {
        check()
        return CallerGuard(context, allowOwnUid, packaged, Binder.getCallingUid())
    }

    companion object {

        /**
         * Packages whose uid may use the signed entry; the Plugin Center authorization lives on the host side.
         * zh-CN: 其 uid 可以使用签名入口的包; 插件中心的授权在宿主一侧.
         */
        val HOST_PACKAGES: Set<String> = setOf("org.autojs.autojs6")

    }

}

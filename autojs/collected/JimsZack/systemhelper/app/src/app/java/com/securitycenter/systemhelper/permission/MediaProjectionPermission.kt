package com.securitycenter.systemhelper.permission

import android.content.Context
import com.securitycenter.systemhelper.app.AppOps.isProjectMediaAccessGranted
import com.securitycenter.systemhelper.permission.Base.PROJECT_MEDIA_PERMISSION
import com.securitycenter.systemhelper.ui.main.drawer.CommandBasedPermissionItemHelper
import com.securitycenter.systemhelper.ui.main.drawer.IPermissionItem.Companion.ACTION

class MediaProjectionPermission(override val context: Context) : CommandBasedPermissionItemHelper {

    override fun has() = isProjectMediaAccessGranted(context)

    override fun getCommand(action: ACTION): String {
        val actionString = when (action) {
            ACTION.REQUEST -> "allow"
            ACTION.REVOKE -> "ignore"
        }
        return "appops set ${context.packageName} $PROJECT_MEDIA_PERMISSION $actionString"
    }

}
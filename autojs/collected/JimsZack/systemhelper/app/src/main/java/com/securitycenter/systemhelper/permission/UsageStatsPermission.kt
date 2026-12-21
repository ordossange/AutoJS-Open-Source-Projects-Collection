package com.securitycenter.systemhelper.permission

import android.content.Context
import com.securitycenter.systemhelper.app.AppOps.isUsageStatsPermissionGranted
import com.securitycenter.systemhelper.ui.main.drawer.PermissionItemHelper
import com.securitycenter.systemhelper.util.IntentUtils

class UsageStatsPermission(override val context: Context) : PermissionItemHelper {

    override fun has() = isUsageStatsPermissionGranted(context)

    override fun request() = false.also { config() }

    override fun revoke() = false.also { config() }

    fun config() = IntentUtils.requestAppUsagePermission(context)

}
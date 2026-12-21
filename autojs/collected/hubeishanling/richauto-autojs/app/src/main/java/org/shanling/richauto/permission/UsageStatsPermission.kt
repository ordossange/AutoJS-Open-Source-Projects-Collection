package org.shanling.richauto.permission

import android.content.Context
import org.shanling.richauto.app.AppOps.isUsageStatsPermissionGranted
import org.shanling.richauto.ui.main.drawer.PermissionItemHelper
import org.shanling.richauto.util.IntentUtils

class UsageStatsPermission(override val context: Context) : PermissionItemHelper {

    override fun has() = isUsageStatsPermissionGranted(context)

    override fun request() = false.also { config() }

    override fun revoke() = false.also { config() }

    fun config() = IntentUtils.requestAppUsagePermission(context)

}
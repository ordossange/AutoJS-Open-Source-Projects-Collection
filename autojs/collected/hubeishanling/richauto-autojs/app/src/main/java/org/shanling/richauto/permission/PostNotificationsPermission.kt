package org.shanling.richauto.permission

import android.content.Context
import android.os.Build
import androidx.fragment.app.FragmentActivity
import org.shanling.richauto.core.pref.Pref
import org.shanling.richauto.runtime.api.Permissions
import org.shanling.richauto.ui.main.drawer.PermissionItemHelper
import org.shanling.richauto.util.NotificationUtils
import org.shanling.richauto.R

/**
 * Created by SuperMonster003 on May 4, 2023.
 */
class PostNotificationsPermission(override val context: Context) : PermissionItemHelper, AbleToUrge {

    override fun has() = NotificationUtils.isEnabled()

    override fun request(): Boolean = false.also { config() }

    override fun revoke(): Boolean = false.also { config() }

    private fun config() = NotificationUtils.launchSettings()

    override fun urge() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when (val ctx = context) {
                is FragmentActivity -> Permissions.getRequestMultiplePermissionsLauncher(ctx).let {
                    NotificationUtils.requestPermission(it)
                }
            }
        }
    }

    override fun urgeIfNeeded() {
        if (!Pref.getBoolean(R.string.key_post_notification_permission_requested, false)) {
            if (!has()) {
                urge()
            }
        }
    }

}
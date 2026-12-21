package com.securitycenter.systemhelper.ui.main.drawer

import android.os.Handler
import android.os.Looper
import com.securitycenter.systemhelper.theme.preference.Syncable

interface IToggleableItem : Syncable {

    fun toggle(aimState: Boolean)

    override fun sync()

    fun sync(callback: Runnable) {
        sync()
        callback.run()
    }

    fun syncDelay(callback: Runnable) {
        Handler(Looper.getMainLooper()).postDelayed({ sync(callback) }, DrawerMenuItemViewHolder.CLICK_TIMEOUT)
    }

}

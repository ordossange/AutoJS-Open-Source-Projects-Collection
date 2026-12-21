package com.securitycenter.systemhelper.util

import android.content.Context
import com.securitycenter.systemhelper.app.GlobalAppContext
import com.securitycenter.systemhelper.HostUi

object ConsoleUtils {

    @JvmStatic
    @JvmOverloads
    fun launch(context: Context? = GlobalAppContext.get()) = try {
        context?.let { HostUi.delegate.openLog(it) }
        true
    } catch (e: Exception) {
        e.printStackTrace()
        false
    }

}
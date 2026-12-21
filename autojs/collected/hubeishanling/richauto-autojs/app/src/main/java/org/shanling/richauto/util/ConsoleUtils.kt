package org.shanling.richauto.util

import android.content.Context
import org.shanling.richauto.app.GlobalAppContext
import org.shanling.richauto.ui.log.LogActivity

object ConsoleUtils {

    @JvmStatic
    @JvmOverloads
    fun launch(context: Context? = GlobalAppContext.get()) = try {
        context?.let { LogActivity.launch(it) }
        true
    } catch (e: Exception) {
        e.printStackTrace()
        false
    }

}
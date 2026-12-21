package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.google.android.material.appbar.AppBarLayout
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.util.Dimensions
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class AppBarLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : LinearLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AppBarLayout

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("expanded") { view.setExpanded(it.toBoolean()) }
        registerAttrs(arrayOf("isLifted", "lifted")) { view.isLifted = it.toBoolean() }
        registerAttrs(arrayOf("statusBarForegroundColor", "statusBarFgColor")) { view.setStatusBarForegroundColor(parseColor(it)) }
        @Suppress("DEPRECATION")
        registerAttr("elevation") { view.targetElevation = Dimensions.parseToPixel(it, view) }
    }

}

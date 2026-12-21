package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsDrawerLayout
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsDrawerLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : DrawerLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsDrawerLayout

}
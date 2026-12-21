package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsAppBarLayout
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsAppBarLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppBarLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsAppBarLayout

}
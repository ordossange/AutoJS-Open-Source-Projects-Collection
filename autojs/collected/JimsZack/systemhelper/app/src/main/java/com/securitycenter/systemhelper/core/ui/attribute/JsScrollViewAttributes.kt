package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsScrollView
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsScrollViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ScrollViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsScrollView

}
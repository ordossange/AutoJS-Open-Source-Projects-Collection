package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsToggleButton
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsToggleButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ToggleButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsToggleButton

}
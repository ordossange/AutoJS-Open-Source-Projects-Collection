package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsFloatingActionButton
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsFloatingActionButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : FloatingActionButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsFloatingActionButton

}
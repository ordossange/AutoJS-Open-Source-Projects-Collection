package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsToggleButton
import org.shanling.richauto.runtime.ScriptRuntime

class JsToggleButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ToggleButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsToggleButton

}
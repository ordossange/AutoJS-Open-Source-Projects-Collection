package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsSwitch
import org.shanling.richauto.runtime.ScriptRuntime

class JsSwitchAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SwitchCompatAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsSwitch

}
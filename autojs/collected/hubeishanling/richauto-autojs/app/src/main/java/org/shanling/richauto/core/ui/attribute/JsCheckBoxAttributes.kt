package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsCheckBox
import org.shanling.richauto.runtime.ScriptRuntime

class JsCheckBoxAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppCompatCheckBoxAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCheckBox

}
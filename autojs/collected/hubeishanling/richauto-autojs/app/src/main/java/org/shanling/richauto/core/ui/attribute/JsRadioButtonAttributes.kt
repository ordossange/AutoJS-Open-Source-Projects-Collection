package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsRadioButton
import org.shanling.richauto.runtime.ScriptRuntime

class JsRadioButtonAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RadioButtonAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRadioButton

}
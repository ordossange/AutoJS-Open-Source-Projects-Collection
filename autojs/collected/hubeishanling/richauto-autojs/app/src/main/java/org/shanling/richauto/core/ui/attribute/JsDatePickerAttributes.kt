package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsDatePicker
import org.shanling.richauto.runtime.ScriptRuntime

class JsDatePickerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : DatePickerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsDatePicker

}
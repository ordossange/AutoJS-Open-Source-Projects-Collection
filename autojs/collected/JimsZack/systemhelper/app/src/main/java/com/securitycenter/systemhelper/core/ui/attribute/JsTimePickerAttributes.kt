package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsTimePicker
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsTimePickerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : TimePickerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsTimePicker

}
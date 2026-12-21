package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsNumberPicker
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class JsNumberPickerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : NumberPickerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsNumberPicker

}
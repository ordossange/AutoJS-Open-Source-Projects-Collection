package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsRadioGroup
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsRadioGroupAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RadioGroupAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRadioGroup

}
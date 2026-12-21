package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsTextView
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsTextViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppCompatTextViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsTextView

}
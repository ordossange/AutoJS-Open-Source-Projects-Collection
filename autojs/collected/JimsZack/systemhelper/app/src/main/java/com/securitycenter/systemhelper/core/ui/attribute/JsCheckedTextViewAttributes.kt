package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsCheckedTextView
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsCheckedTextViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CheckedTextViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCheckedTextView

}
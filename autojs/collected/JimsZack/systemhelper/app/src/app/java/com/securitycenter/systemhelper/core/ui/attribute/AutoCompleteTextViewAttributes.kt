package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import android.widget.AutoCompleteTextView
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class AutoCompleteTextViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : EditTextAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AutoCompleteTextView

}

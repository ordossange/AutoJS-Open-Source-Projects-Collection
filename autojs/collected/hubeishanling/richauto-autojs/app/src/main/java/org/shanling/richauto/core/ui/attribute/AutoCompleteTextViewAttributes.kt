package org.shanling.richauto.core.ui.attribute

import android.view.View
import android.widget.AutoCompleteTextView
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.runtime.ScriptRuntime

open class AutoCompleteTextViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : EditTextAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AutoCompleteTextView

}

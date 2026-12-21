package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsTextView
import org.shanling.richauto.runtime.ScriptRuntime

class JsTextViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppCompatTextViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsTextView

}
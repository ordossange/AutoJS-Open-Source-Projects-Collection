package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsCheckedTextView
import org.shanling.richauto.runtime.ScriptRuntime

class JsCheckedTextViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CheckedTextViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCheckedTextView

}
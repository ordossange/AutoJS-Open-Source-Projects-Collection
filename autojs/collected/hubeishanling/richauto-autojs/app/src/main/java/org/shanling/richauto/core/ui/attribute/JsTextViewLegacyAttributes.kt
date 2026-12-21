package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsTextViewLegacy
import org.shanling.richauto.runtime.ScriptRuntime

class JsTextViewLegacyAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : AppCompatTextViewLegacyAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsTextViewLegacy

}
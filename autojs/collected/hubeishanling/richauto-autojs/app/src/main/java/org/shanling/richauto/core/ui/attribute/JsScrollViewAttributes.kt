package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsScrollView
import org.shanling.richauto.runtime.ScriptRuntime

class JsScrollViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ScrollViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsScrollView

}
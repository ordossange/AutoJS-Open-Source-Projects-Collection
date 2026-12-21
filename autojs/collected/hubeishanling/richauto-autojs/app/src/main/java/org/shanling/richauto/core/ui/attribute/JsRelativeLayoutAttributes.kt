package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsRelativeLayout
import org.shanling.richauto.runtime.ScriptRuntime

class JsRelativeLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RelativeLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRelativeLayout

}
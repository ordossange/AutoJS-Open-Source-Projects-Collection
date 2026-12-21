package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsViewFlipper
import org.shanling.richauto.runtime.ScriptRuntime

class JsViewFlipperAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewFlipperAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsViewFlipper

}
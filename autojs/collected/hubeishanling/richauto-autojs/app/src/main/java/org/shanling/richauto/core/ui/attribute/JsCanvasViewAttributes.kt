package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.widget.JsCanvasView
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.runtime.ScriptRuntime

class JsCanvasViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : TextureViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCanvasView

}
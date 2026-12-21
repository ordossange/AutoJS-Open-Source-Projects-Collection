package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsSeekBar
import org.shanling.richauto.runtime.ScriptRuntime

class JsSeekBarAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SeekBarAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsSeekBar

}

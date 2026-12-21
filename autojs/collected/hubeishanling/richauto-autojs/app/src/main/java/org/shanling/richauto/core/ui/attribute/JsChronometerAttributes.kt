package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsChronometer
import org.shanling.richauto.runtime.ScriptRuntime

class JsChronometerAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ChronometerAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsChronometer

}
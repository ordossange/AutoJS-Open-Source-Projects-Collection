package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsDrawerLayout
import org.shanling.richauto.runtime.ScriptRuntime

class JsDrawerLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : DrawerLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsDrawerLayout

}
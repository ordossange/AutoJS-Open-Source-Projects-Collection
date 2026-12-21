package org.shanling.richauto.core.ui.attribute

import android.view.View
import android.widget.AdapterView
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.runtime.ScriptRuntime

open class AdapterViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewGroupAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AdapterView<*>

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("selection") { view.setSelection(it.toInt()) }
    }

}

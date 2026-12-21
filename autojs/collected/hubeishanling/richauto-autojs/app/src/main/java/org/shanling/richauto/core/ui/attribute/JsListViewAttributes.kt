package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsListView
import org.shanling.richauto.groundwork.WrapContentLinearLayoutManager
import org.shanling.richauto.runtime.ScriptRuntime

open class JsListViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RecyclerViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsListView

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("orientation") { view.layoutManager = WrapContentLinearLayoutManager(view.context, LinearLayoutAttributes.ORIENTATIONS[it], false) }
    }

}
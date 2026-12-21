package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsViewSwitcher
import org.shanling.richauto.runtime.ScriptRuntime

class JsViewSwitcherInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewSwitcherInflater<JsViewSwitcher>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsViewSwitcher> = object : ViewCreator<JsViewSwitcher> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsViewSwitcher {
            return JsViewSwitcher(context)
        }
    }

}
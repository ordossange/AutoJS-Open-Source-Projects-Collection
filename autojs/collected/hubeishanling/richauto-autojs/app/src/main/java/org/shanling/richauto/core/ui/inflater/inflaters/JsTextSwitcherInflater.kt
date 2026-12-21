package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsTextSwitcher
import org.shanling.richauto.runtime.ScriptRuntime

class JsTextSwitcherInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : TextSwitcherInflater<JsTextSwitcher>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsTextSwitcher> = object : ViewCreator<JsTextSwitcher> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsTextSwitcher {
            return JsTextSwitcher(context)
        }
    }

}
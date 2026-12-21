package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsSwitch
import org.shanling.richauto.runtime.ScriptRuntime

class JsSwitchInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : SwitchCompatInflater<JsSwitch>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsSwitch> = object : ViewCreator<JsSwitch> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsSwitch {
            return JsSwitch(context)
        }
    }

}
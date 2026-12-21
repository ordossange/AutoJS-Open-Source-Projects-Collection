package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsToggleButton
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsToggleButtonInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ToggleButtonInflater<JsToggleButton>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsToggleButton> = object : ViewCreator<JsToggleButton> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsToggleButton {
            return JsToggleButton(context)
        }
    }

}
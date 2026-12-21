package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsFloatingActionButton
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsFloatingActionButtonInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : FloatingActionButtonInflater<JsFloatingActionButton>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsFloatingActionButton> = object : ViewCreator<JsFloatingActionButton> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsFloatingActionButton {
            return JsFloatingActionButton(context)
        }
    }

}
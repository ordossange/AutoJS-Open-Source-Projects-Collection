package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsViewSwitcher
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsViewSwitcherInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewSwitcherInflater<JsViewSwitcher>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsViewSwitcher> = object : ViewCreator<JsViewSwitcher> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsViewSwitcher {
            return JsViewSwitcher(context)
        }
    }

}
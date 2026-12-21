package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.securitycenter.systemhelper.AutoJs
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsConsoleView
import com.securitycenter.systemhelper.core.ui.widget.JsGlobalConsoleView
import com.securitycenter.systemhelper.runtime.ScriptRuntime

/**
 * Created by SuperMonster003 on Sep 8, 2026.
 */
class JsGlobalConsoleViewInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : JsConsoleViewInflater(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsConsoleView> = object : ViewCreator<JsConsoleView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsConsoleView {
            return JsGlobalConsoleView(context).also { it.setConsole(AutoJs.instance.globalConsole) }
        }
    }

}

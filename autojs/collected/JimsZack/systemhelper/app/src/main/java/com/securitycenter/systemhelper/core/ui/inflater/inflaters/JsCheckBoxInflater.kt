package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsCheckBox
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsCheckBoxInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AppCompatCheckBoxInflater<JsCheckBox>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsCheckBox> = object : ViewCreator<JsCheckBox> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsCheckBox {
            return JsCheckBox(context)
        }
    }

}
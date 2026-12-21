package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsRadioGroup
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsRadioGroupInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : RadioGroupInflater<JsRadioGroup>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsRadioGroup> = object : ViewCreator<JsRadioGroup> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsRadioGroup {
            return JsRadioGroup(context)
        }
    }

}
package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.RadioButton
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsRadioButton
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsRadioButtonInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : RadioButtonInflater(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in RadioButton> = object : ViewCreator<RadioButton> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsRadioButton {
            return JsRadioButton(context)
        }
    }

}
package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsTimePicker
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsTimePickerInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : TimePickerInflater<JsTimePicker>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsTimePicker> = object : ViewCreator<JsTimePicker> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsTimePicker {
            return JsTimePicker(context)
        }
    }

}
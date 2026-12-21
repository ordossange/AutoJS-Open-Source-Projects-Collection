package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsDatePicker
import org.shanling.richauto.runtime.ScriptRuntime

class JsDatePickerInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : DatePickerInflater<JsDatePicker>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsDatePicker> = object : ViewCreator<JsDatePicker> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsDatePicker {
            return JsDatePicker(context)
        }
    }

}
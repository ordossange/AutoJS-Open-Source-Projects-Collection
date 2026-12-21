package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsRelativeLayout
import org.shanling.richauto.runtime.ScriptRuntime

class JsRelativeLayoutInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : RelativeLayoutInflater<JsRelativeLayout>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsRelativeLayout> = object : ViewCreator<JsRelativeLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsRelativeLayout {
            return JsRelativeLayout(context)
        }
    }

}
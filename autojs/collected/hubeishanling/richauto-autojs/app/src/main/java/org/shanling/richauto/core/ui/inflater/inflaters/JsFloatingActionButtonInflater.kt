package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsFloatingActionButton
import org.shanling.richauto.runtime.ScriptRuntime

class JsFloatingActionButtonInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : FloatingActionButtonInflater<JsFloatingActionButton>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsFloatingActionButton> = object : ViewCreator<JsFloatingActionButton> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsFloatingActionButton {
            return JsFloatingActionButton(context)
        }
    }

}
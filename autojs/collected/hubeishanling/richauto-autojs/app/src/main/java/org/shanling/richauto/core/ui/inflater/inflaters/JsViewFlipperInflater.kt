package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsViewFlipper
import org.shanling.richauto.runtime.ScriptRuntime

class JsViewFlipperInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewFlipperInflater<JsViewFlipper>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsViewFlipper> = object : ViewCreator<JsViewFlipper> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsViewFlipper {
            return JsViewFlipper(context)
        }
    }

}
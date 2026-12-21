package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsToolbar
import org.shanling.richauto.runtime.ScriptRuntime
import org.shanling.richauto.R

/**
 * Created by Stardust on Nov 5, 2017.
 * Transformed by SuperMonster003 on May 20, 2023.
 */
class JsToolbarInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ToolbarInflater<JsToolbar>(scriptRuntime, resourceParser) {

    override fun getCreator() = object : ViewCreator<JsToolbar> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsToolbar {
            return View.inflate(context, R.layout.js_toolbar, null) as JsToolbar
        }
    }

}
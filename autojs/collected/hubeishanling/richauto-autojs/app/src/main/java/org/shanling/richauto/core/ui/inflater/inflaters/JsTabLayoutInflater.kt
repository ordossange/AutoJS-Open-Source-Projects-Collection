package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsTabLayout
import org.shanling.richauto.runtime.ScriptRuntime
import org.shanling.richauto.R

/**
 * Transformed by SuperMonster003 on May 20, 2023.
 */
class JsTabLayoutInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : TabLayoutInflater<JsTabLayout>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsTabLayout> = object : ViewCreator<JsTabLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsTabLayout {
            return View.inflate(context, R.layout.js_tablayout, null) as JsTabLayout
        }
    }

}
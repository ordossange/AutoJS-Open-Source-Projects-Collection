package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsGridView
import org.shanling.richauto.runtime.ScriptRuntime

/**
 * Created by Stardust on Mar 30, 2018.
 * Transformed by SuperMonster003 on May 20, 2023.
 */
class JsGridViewInflater<V : JsGridView>(private val scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : JsListViewInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<JsGridView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsGridView {
            return JsGridView(context).apply { initWithScriptRuntime(scriptRuntime) }
        }
    }

}
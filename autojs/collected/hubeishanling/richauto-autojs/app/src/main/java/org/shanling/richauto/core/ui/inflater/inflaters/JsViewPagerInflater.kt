package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.core.ui.widget.JsViewPager
import org.shanling.richauto.runtime.ScriptRuntime

class JsViewPagerInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewPagerInflater<JsViewPager>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsViewPager> = object : ViewCreator<JsViewPager> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsViewPager {
            return JsViewPager(context)
        }
    }

}
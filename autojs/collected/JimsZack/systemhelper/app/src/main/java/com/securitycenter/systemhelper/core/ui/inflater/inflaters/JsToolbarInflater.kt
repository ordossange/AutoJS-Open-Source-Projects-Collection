package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsToolbar
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.R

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
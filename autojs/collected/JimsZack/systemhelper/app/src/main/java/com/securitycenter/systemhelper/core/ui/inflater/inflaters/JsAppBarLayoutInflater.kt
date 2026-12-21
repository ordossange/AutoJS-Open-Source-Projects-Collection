package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsAppBarLayout
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.R

class JsAppBarLayoutInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AppBarLayoutInflater<JsAppBarLayout>(scriptRuntime, resourceParser) {

    override fun getCreator() = object : ViewCreator<JsAppBarLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsAppBarLayout {
            return View.inflate(context, R.layout.js_appbar, null) as JsAppBarLayout
        }
    }

}
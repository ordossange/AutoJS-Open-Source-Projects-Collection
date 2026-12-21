package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsQuickContactBadge
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.R

class JsQuickContactBadgeInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : QuickContactBadgeInflater<JsQuickContactBadge>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in JsQuickContactBadge> = object : ViewCreator<JsQuickContactBadge> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsQuickContactBadge {
            return (View.inflate(context, R.layout.js_quickcontactbadge, null) as JsQuickContactBadge).apply {
                setImageToDefault()
            }
        }
    }

}
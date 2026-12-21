package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsQuickContactBadge
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsQuickContactBadgeAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : QuickContactBadgeAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsQuickContactBadge

}
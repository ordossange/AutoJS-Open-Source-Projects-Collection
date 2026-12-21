package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsSearchView
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsSearchViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SearchViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsSearchView

}
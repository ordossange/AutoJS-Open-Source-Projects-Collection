package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsCardView
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsCardViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : CardViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsCardView

}
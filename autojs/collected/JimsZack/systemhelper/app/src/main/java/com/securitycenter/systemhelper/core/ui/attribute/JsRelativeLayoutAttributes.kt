package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsRelativeLayout
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsRelativeLayoutAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RelativeLayoutAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRelativeLayout

}
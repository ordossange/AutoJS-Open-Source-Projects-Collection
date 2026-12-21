package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsViewFlipper
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsViewFlipperAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewFlipperAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsViewFlipper

}
package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsRatingBar
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsRatingBarAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RatingBarAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsRatingBar

}
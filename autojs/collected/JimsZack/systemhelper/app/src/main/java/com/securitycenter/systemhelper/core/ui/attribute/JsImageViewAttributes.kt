package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsImageView
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class JsImageViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : RoundedImageViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsImageView

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttrs(arrayOf("isCircle", "circle")) { view.isCircle = true }
    }

}
package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsImageSwitcher
import com.securitycenter.systemhelper.runtime.ScriptRuntime

class JsImageSwitcherAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ImageSwitcherAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsImageSwitcher

}
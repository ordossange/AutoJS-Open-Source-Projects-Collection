package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.widget.JsWebView
import com.securitycenter.systemhelper.runtime.ScriptRuntime

/**
 * Created by SuperMonster003 on May 20, 2023.
 */
class JsWebViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : WebViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsWebView

}
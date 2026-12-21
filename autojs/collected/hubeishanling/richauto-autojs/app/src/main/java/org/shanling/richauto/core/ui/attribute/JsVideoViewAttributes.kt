package org.shanling.richauto.core.ui.attribute

import android.view.View
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.widget.JsVideoView
import org.shanling.richauto.runtime.ScriptRuntime

class JsVideoViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : VideoViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as JsVideoView

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttrs(arrayOf("controller", "mediaController", "isControllerEnabled", "controllerEnabled", "enableController", "isMediaControllerEnabled", "mediaControllerEnabled", "enableMediaController")) {
            when (it) {
                "null", "false" -> view.clearMediaController()
                "true" -> view.resetMediaController()
            }
        }
    }

}
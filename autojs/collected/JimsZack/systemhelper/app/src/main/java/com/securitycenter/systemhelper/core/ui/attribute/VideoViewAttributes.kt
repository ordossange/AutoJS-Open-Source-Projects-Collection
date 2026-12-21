package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import android.widget.VideoView
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.util.Strings
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class VideoViewAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : SurfaceViewAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as VideoView

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttrs(arrayOf("videoPath", "path", "src")) { view.setVideoPath(Strings.parsePath(view, it) ?: return@registerAttrs) }
    }

}

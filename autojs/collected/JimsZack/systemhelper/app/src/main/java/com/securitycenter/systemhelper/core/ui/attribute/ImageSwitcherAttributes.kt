package com.securitycenter.systemhelper.core.ui.attribute

import android.net.Uri
import android.view.View
import android.widget.ImageSwitcher
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.util.Strings
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class ImageSwitcherAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ViewSwitcherAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as ImageSwitcher

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttrs(arrayOf("imageDrawable", "drawable")) { view.setImageDrawable(drawables.parse(view, it)) }
        registerAttrs(arrayOf("imageResource", "resource")) { view.setImageResource(it.toInt()) }
        registerAttrs(arrayOf("imageURI", "uri")) { view.setImageURI(Uri.parse(Strings.parse(view, it))) }
    }

}

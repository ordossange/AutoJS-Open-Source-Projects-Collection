package com.securitycenter.systemhelper.core.ui.attribute

import android.view.View
import android.widget.AbsSeekBar
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class AbsSeekBarAttributes(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser, view: View) : ProgressBarAttributes(scriptRuntime, resourceParser, view) {

    override val view = super.view as AbsSeekBar

    override fun onRegisterAttrs(scriptRuntime: ScriptRuntime) {
        super.onRegisterAttrs(scriptRuntime)

        registerAttr("keyProgressIncrement") { view.keyProgressIncrement = it.toInt() }
        registerAttr("splitTrack") { view.splitTrack = it.toBoolean() }
        registerAttr("thumb") { view.thumb = drawables.parse(view, it) }
        registerAttr("thumbOffset") { view.thumbOffset = it.toInt() }
        registerAttr("thumbTintList") { view.thumbTintList = parseColorStateList(it) }
        registerAttr("tickMark") { view.tickMark = drawables.parse(view, it) }
        registerAttr("tickMarkTintList") { view.tickMarkTintList = parseColorStateList(it) }
    }
}

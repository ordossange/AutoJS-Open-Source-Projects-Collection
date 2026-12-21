package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.ToggleButton
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class ToggleButtonInflater<V : ToggleButton>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : CompoundButtonInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<ToggleButton> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): ToggleButton {
            return ToggleButton(context)
        }
    }

}

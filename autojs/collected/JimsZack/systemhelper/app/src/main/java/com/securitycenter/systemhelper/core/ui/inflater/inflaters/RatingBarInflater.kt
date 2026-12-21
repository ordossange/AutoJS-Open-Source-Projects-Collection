package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.RatingBar
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class RatingBarInflater<V : RatingBar>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : AbsSeekBarInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<RatingBar> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): RatingBar {
            return RatingBar(context)
        }
    }

}

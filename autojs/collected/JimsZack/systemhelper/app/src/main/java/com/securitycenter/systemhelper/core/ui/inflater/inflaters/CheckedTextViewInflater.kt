package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import android.widget.CheckedTextView
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class CheckedTextViewInflater<V : CheckedTextView>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : TextViewInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<CheckedTextView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): CheckedTextView {
            return CheckedTextView(context)
        }
    }

}

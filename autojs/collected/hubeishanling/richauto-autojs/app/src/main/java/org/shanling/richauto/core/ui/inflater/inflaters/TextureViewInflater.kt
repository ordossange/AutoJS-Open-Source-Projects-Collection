package org.shanling.richauto.core.ui.inflater.inflaters

import android.content.Context
import android.view.TextureView
import android.view.ViewGroup
import org.shanling.richauto.core.ui.inflater.ResourceParser
import org.shanling.richauto.core.ui.inflater.ViewCreator
import org.shanling.richauto.runtime.ScriptRuntime

open class TextureViewInflater<V: TextureView>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser): BaseViewInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<TextureView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): TextureView {
            return TextureView(context)
        }
    }

}

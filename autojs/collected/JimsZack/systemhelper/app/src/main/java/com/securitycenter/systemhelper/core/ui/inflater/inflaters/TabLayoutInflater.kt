package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.google.android.material.tabs.TabLayout
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class TabLayoutInflater<V: TabLayout>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser): HorizontalScrollViewInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<TabLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): TabLayout {
            return TabLayout(context)
        }
    }

}

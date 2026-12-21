package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import androidx.drawerlayout.widget.DrawerLayout
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.runtime.ScriptRuntime

open class DrawerLayoutInflater<V : DrawerLayout>(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : ViewGroupInflater<V>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<in V> = object : ViewCreator<DrawerLayout> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): DrawerLayout {
            return DrawerLayout(context)
        }
    }

}

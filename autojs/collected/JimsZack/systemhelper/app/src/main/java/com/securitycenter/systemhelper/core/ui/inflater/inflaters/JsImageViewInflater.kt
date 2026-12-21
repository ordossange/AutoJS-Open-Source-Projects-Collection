package com.securitycenter.systemhelper.core.ui.inflater.inflaters

import android.content.Context
import android.view.ViewGroup
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.ViewCreator
import com.securitycenter.systemhelper.core.ui.widget.JsImageView
import com.securitycenter.systemhelper.runtime.ScriptRuntime

/**
 * Created by Stardust on Nov 30, 2017.
 * Transformed by SuperMonster003 on May 20, 2023.
 */
class JsImageViewInflater(scriptRuntime: ScriptRuntime, resourceParser: ResourceParser) : RoundedImageViewInflater<JsImageView>(scriptRuntime, resourceParser) {

    override fun getCreator(): ViewCreator<JsImageView> = object : ViewCreator<JsImageView> {
        override fun create(context: Context, attrs: HashMap<String, String>, parent: ViewGroup?): JsImageView {
            return JsImageView(context).also { it.drawables = drawables }
        }
    }

}
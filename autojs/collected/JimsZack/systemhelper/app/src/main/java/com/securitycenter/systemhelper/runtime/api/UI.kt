package com.securitycenter.systemhelper.runtime.api

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.View
import com.securitycenter.systemhelper.core.ui.inflater.DynamicLayoutInflater
import com.securitycenter.systemhelper.core.ui.inflater.ResourceParser
import com.securitycenter.systemhelper.core.ui.inflater.util.Drawables
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsBrief
import com.securitycenter.systemhelper.rhino.ProxyObject
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.runtime.resource.RuntimeResourceScope.Stage
import com.securitycenter.systemhelper.util.RhinoUtils.newNativeObject
import org.mozilla.javascript.Scriptable
import java.util.concurrent.ConcurrentHashMap

/**
 * Created by Stardust on May 14, 2017.
 * Modified by SuperMonster003 as of Dec 5, 2021.
 * Transformed by SuperMonster003 on May 20, 2023.
 */
class UI(context: Context, private val scriptRuntime: ScriptRuntime) : ProxyObject() {

    var isAndroidLayout: Boolean? = null
        internal set

    val widgets by lazy { newNativeObject(scriptRuntime.topLevelScope) }

    var view: View? = null

    var bindingContext: Any?
        get() = mProperties["bindingContext"]
        set(context) {
            context?.let { mProperties["bindingContext"] = it } ?: mProperties.remove("bindingContext")
        }

    val resourceParser = ResourceParser(object : Drawables() {
        override fun decodeImage(context: Context, path: String?): Drawable? {
            return super.decodeImage(context, scriptRuntime.files.path(path))
        }
    })

    val layoutInflater = DynamicLayoutInflater(resourceParser, scriptRuntime).also {
        it.context = context
    }

    private val mProperties = ConcurrentHashMap<String, Any>().also {
        it["layoutInflater"] = layoutInflater
    }

    override fun getClassName(): String = UI::class.java.simpleName

    override fun get(key: String, start: Scriptable) = when {
        key == "view" -> view
        mProperties.containsKey(key) -> mProperties[key]
        else -> super.get(key, start)
    }

    override fun put(key: String, start: Scriptable, value: Any?) {
        when {
            key == "view" -> {
                require(value is View?) {
                    "Property \"ui.view\" must be a View instead of ${value.jsBrief()}"
                }
                view = value
            }
            mProperties.containsKey(key) -> value?.let { mProperties[key] = it } ?: mProperties.remove(key)
            else -> super.put(key, start, value)
        }
    }

    init {
        scriptRuntime.resourceScope.own(Stage.UI, "ui.recycle") { recycle() }
    }

    fun recycle() {
        layoutInflater.privateContext = null
    }

}

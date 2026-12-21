package com.securitycenter.systemhelper.engine

import android.content.Context

object NodeJavaScriptEngineFactory {
    fun create(context: Context): JavaScriptEngine = NodePluginJavaScriptEngine(context)
}

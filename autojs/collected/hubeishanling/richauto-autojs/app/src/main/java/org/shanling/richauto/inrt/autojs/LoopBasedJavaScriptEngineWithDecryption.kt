package org.shanling.richauto.inrt.autojs

import android.content.Context
import org.shanling.richauto.engine.LoopBasedJavaScriptEngine
import org.shanling.richauto.runtime.ScriptRuntime
import org.shanling.richauto.script.ScriptSource

class LoopBasedJavaScriptEngineWithDecryption(scriptRuntime: ScriptRuntime, context: Context) : LoopBasedJavaScriptEngine(scriptRuntime, context) {

    override fun execute(source: ScriptSource?, callback: ExecuteCallback?) {
        super.execute(source, callback)
    }

}
package com.securitycenter.systemhelper.runtime.api.modules

import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.runtime.api.ScriptPromiseAdapter
import com.securitycenter.systemhelper.util.RhinoUtils.callFunction

internal fun ScriptPromiseAdapter.toJsPromise(scriptRuntime: ScriptRuntime): Any {
    return requireNotNull(
        callFunction(
            scriptRuntime,
            scriptRuntime.js_ResultAdapter,
            "promise",
            arrayOf(this),
        ),
    )
}

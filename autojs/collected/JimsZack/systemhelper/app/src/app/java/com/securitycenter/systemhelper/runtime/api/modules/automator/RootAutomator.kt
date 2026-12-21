package com.securitycenter.systemhelper.runtime.api.modules.automator

import com.securitycenter.systemhelper.rhino.ArgumentGuards
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.runtime.api.WrappedShizuku
import com.securitycenter.systemhelper.runtime.exception.WrappedIllegalArgumentException
import com.securitycenter.systemhelper.util.RootUtils
import org.mozilla.javascript.Scriptable

@Suppress("unused")
class RootAutomator(private val scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    fun construct(vararg args: Any?): Scriptable = ensureArgumentsAtMost(args, 1) {
        if (!RootUtils.isRootAvailable() && !WrappedShizuku.isOperational()) {
            throw RuntimeException("RootAutomator must be instantiated with root access or shizuku access")
        }
        when (it.size) {
            0 -> RootAutomatorNativeObject(scriptRuntime)
            1 -> RootAutomatorNativeObject(scriptRuntime, it[0])
            else -> throw WrappedIllegalArgumentException("Invalid arguments length ${it.size} for RootAutomator constructor")
        }
    }

}

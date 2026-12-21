package org.shanling.richauto.runtime.api.augment.global

import org.shanling.richauto.annotation.RhinoRuntimeFunctionInterface
import org.shanling.richauto.runtime.ScriptRuntime
import org.shanling.richauto.runtime.api.augment.Augmentable
import org.shanling.richauto.runtime.api.augment.util.Util

@Suppress("unused", "UNUSED_PARAMETER")
class Legacy(scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime) {

    override val selfAssignmentFunctions = listOf(
        ::isObject.name,
        ::isObjectSpecies.name,
    )

    companion object {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun isObject(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Boolean = ensureArgumentsLength(args, 1) {
            Util.isObject(it)
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun isObjectSpecies(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Boolean = ensureArgumentsLength(args, 1) {
            Util.isObject(it)
        }

    }

}
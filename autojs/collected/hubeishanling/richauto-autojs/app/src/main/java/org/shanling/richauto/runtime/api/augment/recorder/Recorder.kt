package org.shanling.richauto.runtime.api.augment.recorder

import org.shanling.richauto.runtime.ScriptRuntime
import org.shanling.richauto.runtime.api.augment.Augmentable
import org.shanling.richauto.runtime.api.augment.Invokable

class Recorder(private val scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime), Invokable {

    override fun invoke(vararg args: Any?): Double = ensureArgumentsAtMost(args, 2) {
        val (key, timestamp) = it
        scriptRuntime.recorder.shortcut(key, timestamp)
    }

}
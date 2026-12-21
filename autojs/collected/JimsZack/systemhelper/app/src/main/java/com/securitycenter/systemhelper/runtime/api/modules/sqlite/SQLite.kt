package com.securitycenter.systemhelper.runtime.api.modules.sqlite

import com.securitycenter.systemhelper.annotation.RhinoRuntimeFunctionInterface
import com.securitycenter.systemhelper.core.database.Database
import com.securitycenter.systemhelper.core.database.Database.DatabaseCallback
import com.securitycenter.systemhelper.rhino.ArgumentGuards
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.isJsNullish
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsBrief
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsSanitize
import com.securitycenter.systemhelper.rhino.extension.AnyExtensions.jsTryToJava
import com.securitycenter.systemhelper.rhino.extension.ScriptableObjectExtensions.inquire
import com.securitycenter.systemhelper.runtime.ScriptRuntime
import com.securitycenter.systemhelper.runtime.api.SQLite.Companion.DEFAULT_READ_ONLY
import com.securitycenter.systemhelper.runtime.api.SQLite.Companion.DEFAULT_VERSION
import com.securitycenter.systemhelper.util.RhinoUtils.coerceBoolean
import com.securitycenter.systemhelper.util.RhinoUtils.coerceIntNumber
import com.securitycenter.systemhelper.util.RhinoUtils.coerceString
import com.securitycenter.systemhelper.util.RhinoUtils.newNativeObject
import org.mozilla.javascript.NativeObject

class SQLite(private val scriptRuntime: ScriptRuntime) : ArgumentGuards() {

    fun invoke(vararg args: Any?): Database = ensureArgumentsLengthInRange(args, 1..3) { argList ->
        open(scriptRuntime, argList)
    }

    companion object : ArgumentGuards() {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun open(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Database = ensureArgumentsLengthInRange(args, 1..3) { argList ->
            val (databaseFilePath, options, callback) = argList

            val filePath = coerceString(databaseFilePath, "")
            require(filePath.isNotEmpty()) { "Argument databaseFilePath of sqlite.open() must not be empty" }

            val niceOptions = if (options.isJsNullish()) newNativeObject(scriptRuntime.topLevelScope) else options
            require(niceOptions is NativeObject) { "Argument \"options\" ${options.jsBrief()} for sqlite.open() must be a JavaScript Object" }

            val niceCallback = callback.jsSanitize()?.jsTryToJava<DatabaseCallback>()
            require(niceCallback is DatabaseCallback?) { "Argument \"callback\" ${callback.jsBrief()} for sqlite.open() must be a DatabaseCallback" }

            scriptRuntime.sqlite.open(
                databaseFilePath = filePath,
                version = niceOptions.inquire("version", ::coerceIntNumber, DEFAULT_VERSION),
                readOnly = niceOptions.inquire("readOnly", ::coerceBoolean, DEFAULT_READ_ONLY),
                callback = niceCallback,
            )
        }

    }

}

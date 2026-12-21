package com.securitycenter.systemhelper.model.script

import com.securitycenter.systemhelper.script.JavaScriptSource
import com.securitycenter.systemhelper.script.JvmSourceKind
import com.securitycenter.systemhelper.script.LuaScriptSource
import com.securitycenter.systemhelper.script.PythonScriptSource
import com.securitycenter.systemhelper.util.FileUtils
import java.io.File

/** Keeps script pickers aligned with the engines admitted by the current host build. */
internal object ScriptFileFilterPolicy {

    fun accepts(file: File, pythonEnabled: Boolean): Boolean {
        return file.isDirectory ||
            JavaScriptSource.isJavaScriptFileName(file.name) ||
            JvmSourceKind.fromFileName(file.name) != null ||
            LuaScriptSource.isLuaFileName(file.name) ||
            file.name.endsWith(FileUtils.TYPE.AUTO.extension, ignoreCase = true) ||
            (pythonEnabled && file.name.endsWith(".${PythonScriptSource.EXTENSION}", ignoreCase = true))
    }
}

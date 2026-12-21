package com.securitycenter.systemhelper.script

import com.securitycenter.systemhelper.pio.PFiles
import com.securitycenter.systemhelper.util.FileUtils
import com.securitycenter.systemhelper.util.WorkingDirectoryUtils
import java.io.Serializable

/**
 * Created by Stardust on Apr 2, 2017.
 * Modified by SuperMonster003 as of Oct 3, 2022.
 */
abstract class ScriptSource @JvmOverloads constructor(
    private val sourceName: String,
    val extension: String = FileUtils.TYPE.JAVASCRIPT.extension,
) : Serializable {

    var overriddenFullPath: String? = null

    var originUri: String? = null

    val originPath: String?
        get() = overriddenFullPath

    var prefix: String? = null

    val name
        get() = overriddenFullPath?.let { PFiles.getNameWithoutExtension(it) } ?: sourceName

    val fullName
        get() = "$name.$extension"

    val fullPath: String
        get() = originPath ?: originUri ?: toString()

    val elegantPath: String
        get() {
            val displayPath = PFiles.getElegantPath(fullPath, WorkingDirectoryUtils.path, true)
            return if (overriddenFullPath != null) "$displayPath [cache]" else displayPath
        }

    abstract val engineName: String?

}

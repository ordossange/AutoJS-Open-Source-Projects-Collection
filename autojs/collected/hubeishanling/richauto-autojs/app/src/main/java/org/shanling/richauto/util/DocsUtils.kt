package org.shanling.richauto.util

import org.shanling.richauto.core.pref.Pref
import org.shanling.richauto.util.StringUtils.key
import org.shanling.richauto.R

object DocsUtils {

    private val docsUrlBody
        get() = Pref.getStringOrNull(R.string.key_documentation_source).let {
            when (it == null || isLocal(it)) {
                true -> "file:///android_asset/docs/"
                else -> "https://docs.autojs6.com"
            }
        }

    @JvmStatic
    fun getUrl(suffix: String) = "${docsUrlBody.replace(Regex("/$"), "")}/${suffix.replace(Regex("^/"), "")}"

    private fun isLocal(source: String) = source == key(R.string.key_documentation_source_local)

}
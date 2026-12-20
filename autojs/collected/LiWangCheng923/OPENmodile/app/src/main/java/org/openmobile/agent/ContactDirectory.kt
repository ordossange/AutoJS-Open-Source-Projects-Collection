/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.text.Normalizer
import java.util.Locale

internal data class ContactBinding(val alias: String,val fullName: String,val pkg: String,val style: String="",val manual: Boolean=false)
internal object ContactDirectory {
    val apps = linkedMapOf(ReplyIntent.QQ to "QQ", ReplyIntent.WECHAT to "微信")
    private fun prefs(c: Context) = c.getSharedPreferences("reply_directory_v1",Context.MODE_PRIVATE)
    private fun norm(s: String) = Normalizer.normalize(s.trim(),Normalizer.Form.NFKC).lowercase(Locale.ROOT)
    fun allowed(c: Context): Set<String> = apps.keys.filter { prefs(c).getBoolean("allow_$it",true) }.toSet()
    fun setAllowed(c: Context,pkg: String,enabled: Boolean) { if(pkg in apps) prefs(c).edit().putBoolean("allow_$pkg",enabled).apply() }
    fun preferred(c: Context): String = prefs(c).getString("default","").orEmpty().takeIf { it in apps }.orEmpty()
    fun setPreferred(c: Context,pkg: String) { if(pkg.isEmpty() || pkg in apps) prefs(c).edit().putString("default",pkg).apply() }
    fun returnMode(c: Context): String = prefs(c).getString("return","origin").orEmpty().takeIf { it in setOf("origin","stay","home") } ?: "origin"
    fun setReturnMode(c: Context,mode: String) { if(mode in setOf("origin","stay","home")) prefs(c).edit().putString("return",mode).apply() }
    @Synchronized fun list(c: Context): List<ContactBinding> {
        val a=runCatching { JSONArray(prefs(c).getString("bindings","[]")) }.getOrElse { JSONArray() }
        return (0 until a.length()).mapNotNull { i ->
            val o=a.optJSONObject(i) ?: return@mapNotNull null
            val b=ContactBinding(o.optString("alias"),o.optString("full"),o.optString("pkg"),o.optString("style"),o.optBoolean("manual"))
            b.takeIf { it.pkg in apps && it.alias.isNotBlank() && it.fullName.isNotBlank() }
        }
    }
    fun matching(c: Context,name: String): List<ContactBinding> = list(c).filter { norm(it.alias)==norm(name) || norm(it.fullName)==norm(name) }
    @Synchronized private fun save(c: Context,rows: List<ContactBinding>) {
        val a=JSONArray()
        rows.takeLast(300).forEach { b -> a.put(JSONObject().put("alias",b.alias).put("full",b.fullName).put("pkg",b.pkg).put("style",b.style).put("manual",b.manual)) }
        prefs(c).edit().putString("bindings",a.toString()).apply()
    }
    @Synchronized fun put(c: Context,b: ContactBinding) {
        require(b.pkg in apps && b.alias.isNotBlank() && b.alias.length<=80 && b.fullName.isNotBlank() && b.fullName.length<=160 && b.style.length<=500)
        val rows=list(c)
        if(!b.manual && rows.any { it.manual && norm(it.alias)==norm(b.alias) && it.pkg==b.pkg }) return
        // Distinct same-name contacts remain independently visible to the user.
        save(c, rows.filterNot { norm(it.alias)==norm(b.alias) && it.pkg==b.pkg && (b.manual || norm(it.fullName)==norm(b.fullName)) }+b)
    }
    @Synchronized fun remove(c: Context,b: ContactBinding) { save(c,list(c).filterNot { it==b }) }
}

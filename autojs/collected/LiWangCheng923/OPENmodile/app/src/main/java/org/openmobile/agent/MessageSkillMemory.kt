/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import android.content.Context
import java.security.MessageDigest

/** Bounded per-version successful send technique cache. No content, contact or coordinates stored. */
internal object MessageSkillMemory {
    private const val LIMIT=48
    private fun prefs(c: Context)=c.getSharedPreferences("native_skill_methods_v1",Context.MODE_PRIVATE)
    fun key(c: Context,pkg: String,shape: String): String? {
        if(pkg !in setOf(ReplyIntent.QQ,ReplyIntent.WECHAT)||shape.isBlank())return null
        val version=runCatching{c.packageManager.getPackageInfo(pkg,0).longVersionCode}.getOrDefault(0L)
        if(version<=0)return null
        val digest=MessageDigest.getInstance("SHA-256").digest(shape.toByteArray(Charsets.UTF_8))
            .take(12).joinToString(""){"%02x".format(it.toInt() and 255)}
        return "$pkg:$version:$digest"
    }
    fun method(c: Context,key: String?): String?=key?.let{prefs(c).getString(it,null)?.substringBefore(':')?.takeIf{m->m in setOf("click","tap")}}
    @Synchronized fun remember(c: Context,key: String?,method: String?) {
        if(key==null||method !in setOf("tap","click"))return
        val p=prefs(c);val edit=p.edit()
        val oldest=p.all.entries.filter{it.key!=key}.sortedBy{(it.value as? String)?.substringAfter(':')?.toLongOrNull()?:0L}
        oldest.take((oldest.size+1-LIMIT).coerceAtLeast(0)).forEach{edit.remove(it.key)}
        edit.putString(key,"$method:${System.currentTimeMillis()}").apply()
    }
    fun invalidate(c: Context,key: String?){if(key!=null)prefs(c).edit().remove(key).apply()}
    fun count(c: Context)=prefs(c).all.size
    fun clear(c: Context){prefs(c).edit().clear().apply()}
}

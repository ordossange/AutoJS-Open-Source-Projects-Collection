/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.content.Context
import java.security.MessageDigest
import java.util.Calendar
import org.json.JSONArray
import org.json.JSONObject

internal data class ContactRule(val pkg: String, val contact: String, val persona: String, val seconds: Int, val hourly: Int, val startHour: Int = 0, val endHour: Int = 24)
internal object ReplyRules {
    private fun prefs(c: Context) = c.getSharedPreferences("reply_rule", Context.MODE_PRIVATE)
    fun load(c: Context): ContactRule? {
        val p = prefs(c)
        val pkg = p.getString("pkg", "").orEmpty()
        val contact = p.getString("contact", "").orEmpty()
        if (pkg.isBlank() || contact.isBlank()) return null
        return ContactRule(pkg, contact, p.getString("persona", "").orEmpty(),
            p.getInt("seconds", 15).coerceIn(1, 3600), p.getInt("hourly", 12).coerceIn(1, 60),
            p.getInt("startHour", 0).coerceIn(0, 23), p.getInt("endHour", 24).coerceIn(1, 24))
    }
    fun save(c: Context, rule: ContactRule) {
        require(rule.pkg in setOf("com.tencent.mobileqq", "com.tencent.mm") &&
            rule.contact.isNotBlank() && rule.contact.length <= 80 &&
            rule.persona.length <= 500 && rule.seconds in 1..3600 && rule.hourly in 1..60 && rule.startHour in 0..23 && rule.endHour in 1..24 && rule.startHour < rule.endHour)
        prefs(c).edit().putString("pkg", rule.pkg).putString("contact", rule.contact)
            .putString("persona", rule.persona).putInt("seconds", rule.seconds)
            .putInt("hourly", rule.hourly).putInt("startHour", rule.startHour).putInt("endHour", rule.endHour).apply()
    }
    fun clear(c: Context) { prefs(c).edit().clear().apply() }
}
internal object ReplyLedger {
    private fun hash(s: String): String = MessageDigest.getInstance("SHA-256")
        .digest(s.toByteArray(Charsets.UTF_8)).joinToString("") { "%02x".format(it.toInt() and 255) }
    data class Ticket(val id: String,val at: Long,val digest: String,val last: Long,val hour: Long,val count: Int,val previousDigest: String,val recent: String?)
    @Synchronized fun reserveTicket(c: Context,pkg: String,contact: String,text: String,rule: ContactRule?): Pair<String,Ticket?> {
        val p=c.getSharedPreferences("send_ledger",Context.MODE_PRIVATE)
        val id=hash("$pkg\u0000$contact")
        val last=p.getLong("$id.last",0);val hour=p.getLong("$id.hour",0);val count=p.getInt("$id.count",0)
        val digest=p.getString("$id.digest","").orEmpty();val recent=p.getString("$id.recent",null)
        val result=reserveDetailed(c,pkg,contact,text,rule)
        return result to if(result=="ok")Ticket(id,p.getLong("$id.last",0),hash(text),last,hour,count,digest,recent) else null
    }
    @Synchronized fun releaseRejected(c: Context,t: Ticket?): Boolean {
        if(t==null)return false
        val p=c.getSharedPreferences("send_ledger",Context.MODE_PRIVATE);val id=t.id
        if(p.getLong("$id.last",0)!=t.at||p.getString("$id.digest","")!=t.digest)return false
        val e=p.edit().putLong("$id.last",t.last).putLong("$id.hour",t.hour).putInt("$id.count",t.count).putString("$id.digest",t.previousDigest)
        if(t.recent==null)e.remove("$id.recent") else e.putString("$id.recent",t.recent)
        return e.commit()
    }
    // Reserve before any send click. Unknown results are intentionally not automatically retried.
    @Synchronized fun reserve(c: Context, pkg: String, contact: String, text: String, rule: ContactRule?): Boolean =
        reserveDetailed(c,pkg,contact,text,rule)=="ok"
    @Synchronized fun reserveDetailed(c: Context,pkg: String,contact: String,text: String,rule: ContactRule?): String {
        val prefs = c.getSharedPreferences("send_ledger", Context.MODE_PRIVATE)
        val id = hash("$pkg\u0000$contact")
        val digest = hash(text)
        val now = System.currentTimeMillis()
        if (rule != null && Calendar.getInstance().get(Calendar.HOUR_OF_DAY) !in rule.startHour until rule.endHour) return "联系人设置的允许时段之外"
        val recent = runCatching { JSONArray(prefs.getString("$id.recent", "[]")) }.getOrElse { JSONArray() }
        val kept = mutableListOf<Pair<String, Long>>()
        for (i in 0 until recent.length()) {
            val item = recent.optJSONObject(i) ?: continue
            val time = item.optLong("time", -1L)
            val value = item.optString("digest")
            if (time > now) return "设备时间早于发送防重记录"
            if (time >= 0L && now - time < 120000L) kept.add(value to time)
        }
        if (kept.any { it.first == digest }) return "同一聊天近期已保留相同消息的发送记录"
        val last = prefs.getLong("$id.last", 0)
        val start = prefs.getLong("$id.hour", 0)
        val count = prefs.getInt("$id.count", 0)
        val same = prefs.getString("$id.digest", "") == digest
        if (!SendGate.allowed(now, last, start, count, same,
                (rule?.seconds ?: 2) * 1000L, rule?.hourly ?: 60)) return when{
                    last>now||start>now->"设备时间与发送记录冲突"
                    same&&last>0&&now-last<120000L->"同一聊天近期已尝试发送相同消息"
                    last>0&&now-last<(rule?.seconds?:2)*1000L->"与上次发送间隔过短"
                    else->"联系人发送频率已达设置上限"
                }
        val reset = start == 0L || now - start >= 3600000L
        val newRecent = JSONArray()
        (kept.takeLast(63) + (digest to now)).forEach { (value, time) ->
            newRecent.put(JSONObject().put("digest", value).put("time", time))
        }
        val saved=prefs.edit().putLong("$id.last", now).putString("$id.digest", digest)
            .putString("$id.recent", newRecent.toString())
            .putLong("$id.hour", if (reset) now else start)
            .putInt("$id.count", if (reset) 1 else count + 1).commit()
        return if(saved)"ok" else "发送防重记录无法写入本地存储"
    }
}

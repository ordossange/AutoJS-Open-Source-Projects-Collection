/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import android.content.Context
import android.os.SystemClock
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

internal data class ReplyLogEntry(val ms: Long,val stage: String,val status: String,val method: String,val reason: String)
internal data class ReplyLogReport(val id: Long,val time: Long,val ms: Long,val outcome: String,val stage: String,
    val reason: String,val models: Int,val screenshots: Int,val captured: Int,val omitted: Int,val entries: List<ReplyLogEntry>)

internal object ReplyTaskJournal {
    private const val LIMIT=40
    private val _reports=MutableStateFlow<List<ReplyLogReport>>(emptyList())
    val reports=_reports.asStateFlow()
    private val _current=MutableStateFlow<ReplyLogReport?>(null)
    val current=_current.asStateFlow()
    private var active: ReplyTaskTrace?=null
    private var loaded=false
    private var lastFlush=0L
    private var lastStage=""
    private fun prefs(c: Context)=c.getSharedPreferences("named_reply_trace_v1",Context.MODE_PRIVATE)
    fun now()=SystemClock.elapsedRealtime()
    private fun snapshot(t: ReplyTaskTrace)=ReplyLogReport(t.id,t.wallTime,t.elapsed(),t.outcome(),t.stage(),t.reason(),
        t.models(),t.screenshots(),t.captured(),t.omitted(),t.events().map{ReplyLogEntry(it.ms,it.stage,it.status,it.method,it.reason)})
    private fun encode(r: ReplyLogReport)=JSONObject().put("id",r.id).put("time",r.time).put("ms",r.ms).put("outcome",r.outcome)
        .put("stage",r.stage).put("reason",r.reason).put("models",r.models).put("shots",r.screenshots).put("captured",r.captured)
        .put("omitted",r.omitted).put("entries",JSONArray().apply{r.entries.forEach{e->put(JSONObject().put("ms",e.ms).put("stage",e.stage)
            .put("status",e.status).put("method",e.method).put("reason",e.reason))}})
    private fun decode(o: JSONObject): ReplyLogReport {
        val a=o.optJSONArray("entries")?:JSONArray()
        return ReplyLogReport(o.optLong("id"),o.optLong("time"),o.optLong("ms"),o.optString("outcome"),o.optString("stage"),
            o.optString("reason"),o.optInt("models"),o.optInt("shots"),o.optInt("captured"),o.optInt("omitted"),
            (0 until minOf(a.length(),ReplyTaskTrace.MAX_EVENTS)).mapNotNull{i->a.optJSONObject(i)?.let{
                ReplyLogEntry(it.optLong("ms"),it.optString("stage"),it.optString("status"),it.optString("method"),it.optString("reason"))
            }})
    }
    @Synchronized fun load(c: Context) {
        if(loaded)return
        loaded=true
        val p=prefs(c)
        val arr=runCatching{JSONArray(p.getString("reports","[]"))}.getOrElse{JSONArray()}
        val rows=(0 until minOf(arr.length(),LIMIT)).mapNotNull{i->arr.optJSONObject(i)?.let{runCatching{decode(it)}.getOrNull()}}
        val abandoned=p.getString("active",null)?.let{runCatching{decode(JSONObject(it))}.getOrNull()}
        _reports.value=(listOfNotNull(abandoned?.copy(outcome=ReplyTaskTrace.UNKNOWN,reason="应用进程中断，任务结果未核实"))+rows).take(LIMIT)
        if(abandoned!=null)save(c)
    }
    private fun save(c: Context) {
        prefs(c).edit().putString("reports",JSONArray().apply{_reports.value.forEach{put(encode(it))}}.toString())
            .remove("active").apply()
    }
    @Synchronized fun start(c: Context): ReplyTaskTrace {
        load(c)
        active?.let{finish(c,it,ReplyTaskTrace.STOP,"开始新任务")}
        val t=ReplyTaskTrace(UUID.randomUUID().mostSignificantBits,System.currentTimeMillis(),now())
        active=t;lastFlush=0L;lastStage="";step(c,t,ReplyTaskTrace.ROUTE,ReplyTaskTrace.START,"本地解析","收到用户主动回复任务")
        return t
    }
    @Synchronized fun step(c: Context,t: ReplyTaskTrace?,stage: String,status: String,method: String,reason: String){
        if(t==null||active!==t||!t.active())return
        val last=t.events().lastOrNull()
        val prior=t.stage()
        t.step(now(),stage,status,method,reason)
        if(t.events().lastOrNull()!==last || prior!=stage || status==ReplyTaskTrace.FAIL || status==ReplyTaskTrace.UNKNOWN)update(c,t)
    }
    @Synchronized fun update(c: Context,t: ReplyTaskTrace?){
        if(t==null||active!==t||!t.active())return
        val row=snapshot(t);_current.value=row
        // Save only compact stage metadata. Never persist commands, contacts, message text, screenshots or model payloads.
        val at=now()
        if(row.stage!=lastStage || at-lastFlush>=350L || t.dispatched()&&row.stage==ReplyTaskTrace.SEND){
            lastFlush=at;lastStage=row.stage;prefs(c).edit().putString("active",encode(row).toString()).apply()
        }
    }
    @Synchronized fun finish(c: Context,t: ReplyTaskTrace?,outcome: String,reason: String){
        if(t==null||active!==t||!t.active())return
        t.finish(now(),outcome,reason)
        _reports.value=(listOf(snapshot(t))+_reports.value).take(LIMIT)
        active=null;_current.value=null;save(c)
    }
    @Synchronized fun clear(c: Context){
        load(c)
        _reports.value=emptyList();save(c)
        lastStage="";active?.let{update(c,it)}
    }
}

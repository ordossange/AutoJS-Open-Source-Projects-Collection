/* 免责声明：仅供个人学习、技术研究及合法用途。 SPDX-License-Identifier: Apache-2.0 */
package org.openmobile.agent

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/** Only verified navigation edges, never a contact row, draft, or send action. */
internal data class ReplyPathEdge(val from: String,val to: String,val path: List<Int>,val id: String,val cls: String,val search: Boolean)
internal object ReplyPathStore {
    private const val LIMIT=64
    private var loaded=false
    private val edges=linkedMapOf<String,ReplyPathEdge>()
    private fun prefs(c: Context)=c.getSharedPreferences("reply_nav_edges_v1",Context.MODE_PRIVATE)
    @Synchronized private fun load(c: Context){
        if(loaded)return
        loaded=true
        val a=runCatching{JSONArray(prefs(c).getString("edges","[]"))}.getOrElse{JSONArray()}
        for(i in 0 until minOf(a.length(),LIMIT)){
            val o=a.optJSONObject(i)?:continue
            val p=o.optJSONArray("path")?:continue
            val e=ReplyPathEdge(o.optString("from"),o.optString("to"),(0 until p.length()).map{p.optInt(it,-1)},
                o.optString("id"),o.optString("cls"),o.optBoolean("search"))
            if(ReplyPathPolicy.cacheable(e.from)&&ReplyPathPolicy.cacheable(e.to)&&e.path.isNotEmpty()&&e.path.size<=40&&e.path.all{it>=0})edges[e.from]=e
        }
    }
    @Synchronized fun get(c: Context,key: String): ReplyPathEdge?{load(c);return edges[key]}
    private fun persist(c: Context){
        prefs(c).edit().putString("edges",JSONArray().apply{edges.values.forEach{e->
            put(JSONObject().put("from",e.from).put("to",e.to).put("path",JSONArray(e.path)).put("id",e.id)
                .put("cls",e.cls).put("search",e.search))
        }}.toString()).apply()
    }
    @Synchronized fun remember(c: Context,verified: List<ReplyPathEdge>){
        load(c);if(verified.isEmpty())return
        verified.filter{ReplyPathPolicy.cacheable(it.from)&&ReplyPathPolicy.cacheable(it.to)&&it.path.isNotEmpty()}.forEach{e->edges.remove(e.from);edges[e.from]=e}
        while(edges.size>LIMIT)edges.remove(edges.keys.first())
        persist(c)
    }
    @Synchronized fun invalidate(c: Context,key: String){load(c);if(edges.remove(key)!=null)persist(c)}
    @Synchronized fun clear(c: Context){load(c);edges.clear();prefs(c).edit().remove("edges").apply()}
    @Synchronized fun count(c: Context): Int{load(c);return edges.size}
}

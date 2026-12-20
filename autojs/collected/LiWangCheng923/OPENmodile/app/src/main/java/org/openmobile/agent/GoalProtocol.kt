/* SPDX-License-Identifier: Apache-2.0 */
/* 免责声明：仅供个人学习、技术研究及合法用途。 */
package org.openmobile.agent

import org.json.JSONObject
import org.json.JSONTokener

/** Extended protocol only for complex dynamic execution. Dedicated reply paths keep their old parser. */
internal data class GoalFrame(val plan: List<GoalLedger.Stage>?, val decision: DynamicUiDecision?,
                              val evidenceNodes: List<Int> = emptyList(), val inputEvidence: Boolean = false,
                              val claim: String = "", val ocrQuote: String = "", val checkpoint: Boolean = false) {
    companion object {
        fun parse(raw: String, nodeCount: Int): GoalFrame? = runCatching {
            val clean = raw.trim().removePrefix("```json").removePrefix("```").removeSuffix("```").trim()
            require(clean.length in 2..20000)
            val tokener = JSONTokener(clean)
            val obj = tokener.nextValue() as? JSONObject ?: return null
            require(tokener.nextClean() == '\u0000')
            val plan = if (obj.has("plan")) {
                val a = obj.getJSONArray("plan")
                require(a.length() in 1..20)
                (0 until a.length()).map { i ->
                    val item = a.getJSONObject(i)
                    require(item.keys().asSequence().toSet() == setOf("package", "goal"))
                    GoalLedger.Stage(item.get("package") as String, item.get("goal") as String)
                }
            } else null
            obj.remove("plan")
            if (obj.getString("action") == "checkpoint") {
                require(obj.keys().asSequence().all { it in setOf("action", "nodes", "input_evidence", "result", "ocr_quote", "next") })
                val a = obj.optJSONArray("nodes")
                require(!obj.has("nodes") || a != null)
                require((a?.length() ?: 0) <= 4)
                val ids = (0 until (a?.length() ?: 0)).map { i ->
                    val n = a!!.get(i) as? Number ?: error("non-numeric reference")
                    require(n.toDouble() == n.toInt().toDouble() && n.toInt() in 0 until nodeCount)
                    n.toInt()
                }
                require(ids.distinct().size == ids.size)
                val input = if(obj.has("input_evidence")) obj.get("input_evidence") as Boolean else false
                val claim = obj.get("result") as String
                val quote = if(obj.has("ocr_quote")) obj.get("ocr_quote") as String else ""
                require(quote.length <= 260 && (quote.isEmpty() || quote.isNotBlank()) && (ids.size + (if(quote.isNotBlank()) 1 else 0)) <= 4)
                require(claim.isNotBlank() && claim.length <= 500 && (ids.isNotEmpty() || input || quote.isNotBlank()))
                // Only one ordinary, non-coordinate action may follow a grounded checkpoint.
                // The executor still checks app scope, current stage and live target.
                val next = if (obj.has("next")) {
                    val action = DynamicUiDecision.parse(obj.getJSONObject("next").toString(),nodeCount) ?: return null
                    require(action.action in setOf("open","click","input","scroll_down","scroll_up","back","done","stop"))
                    action
                } else null
                GoalFrame(plan, next, ids, input, claim, quote, true)
            } else GoalFrame(plan, DynamicUiDecision.parse(obj.toString(), nodeCount) ?: return null)
        }.getOrNull()
    }
}

internal data class GoalReview(val status: String, val reason: String) {
    companion object {
        fun parse(raw: String): GoalReview? = runCatching {
            val clean = raw.trim().removePrefix("```json").removePrefix("```").removeSuffix("```").trim()
            require(clean.length in 2..4000)
            val tokener = JSONTokener(clean)
            val obj = tokener.nextValue() as? JSONObject ?: return null
            require(tokener.nextClean() == '\u0000' && obj.keys().asSequence().toSet() == setOf("status","reason"))
            val status = obj.get("status") as String
            val reason = obj.get("reason") as String
            require(status in setOf("supported","missing","uncertain") && reason.isNotBlank() && reason.length <= 1000)
            GoalReview(status,reason)
        }.getOrNull()
    }
}

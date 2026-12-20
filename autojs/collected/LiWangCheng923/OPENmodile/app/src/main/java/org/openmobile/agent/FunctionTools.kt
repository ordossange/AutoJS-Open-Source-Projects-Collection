/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.content.Context
import kotlinx.coroutines.*
import okhttp3.HttpUrl.Companion.toHttpUrlOrNull
import org.json.JSONArray
import org.json.JSONObject
import java.time.ZonedDateTime

internal data class ToolRequest(val id: String, val name: String, val args: JSONObject)
internal data class ToolResult(val id: String, val content: String)

internal object SearchSettings {
    private fun prefs(c: Context) = c.getSharedPreferences("tool_search", Context.MODE_PRIVATE)
    fun endpoint(c: Context): String = prefs(c).getString("endpoint", "").orEmpty()
    fun validate(raw: String): String {
        val u = raw.trim().toHttpUrlOrNull() ?: error("Invalid HTTPS search URL")
        require(u.isHttps && u.username.isEmpty() && u.password.isEmpty() && u.query == null && u.fragment == null)
        return u.toString()
    }
    fun save(c: Context, raw: String) {
        prefs(c).edit().putString("endpoint", if (raw.isBlank()) "" else validate(raw)).apply()
    }
}

internal class FunctionTools(private val api: ModelApi, private val approved: String, private val searchEndpoint: String) {
    private val searchEnabled = searchEndpoint.isNotBlank() && approved.length <= 1000 &&
        !approved.contains("\n") && !approved.contains("\r") && !AssistantRules.looksSensitive(approved)
    private fun spec(name: String, description: String, parameters: JSONObject): JSONObject =
        JSONObject().put("type", "function").put("function",
            JSONObject().put("name", name).put("description", description).put("parameters", parameters))
    fun schemas(): JSONArray {
        val time = JSONObject().put("type", "object").put("properties", JSONObject()).put("additionalProperties", false)
        val array = JSONArray().put(spec("local_time", "Get current local date, time and zone on the device.", time))
        if (searchEnabled) {
            val query = JSONObject().put("type", "string").put("enum", JSONArray().put(approved))
            val args = JSONObject().put("type", "object").put("properties", JSONObject().put("query", query))
                .put("required", JSONArray().put("query")).put("additionalProperties", false)
            array.put(spec("search_web", "Search the configured service using exactly the approved current user question.", args))
        }
        return array
    }
    fun validate(request: ToolRequest) {
        require(FunctionToolGate.allowedName(request.name, searchEnabled))
        when (request.name) {
            "local_time" -> require(request.args.length() == 0)
            "search_web" -> require(request.args.length() == 1 && request.args.opt("query") is String &&
                FunctionToolGate.validSearch(request.args.getString("query"), approved, searchEnabled))
        }
    }
    suspend fun run(calls: List<ToolRequest>): List<ToolResult> = coroutineScope {
        require(calls.size in 1..4 && calls.map { it.id }.distinct().size == calls.size)
        calls.forEach(::validate)
        // No foreground-control tool is exposed in this registry. Independent read-only calls can overlap.
        require(calls.count { it.name == "search_web" } <= 1)
        TaskScheduler.independent(calls.map { request ->
            suspend {
                val result = try {
                    withTimeout(15_000L) {
                        when (request.name) {
                            "local_time" -> ZonedDateTime.now().toString()
                            "search_web" -> api.searchJson(searchEndpoint, approved)
                            else -> error("Unknown tool")
                        }
                    }
                } catch (e: TimeoutCancellationException) { "TOOL_ERROR: timed out" }
                catch (e: CancellationException) { throw e }
                catch (_: Exception) { "TOOL_ERROR: request failed" }
                ToolResult(request.id, result.take(16000))
            }
        })
    }
}

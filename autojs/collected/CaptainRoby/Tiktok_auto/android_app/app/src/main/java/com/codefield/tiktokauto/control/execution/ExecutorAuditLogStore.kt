package com.codefield.tiktokauto.control.execution

import android.content.Context
import org.json.JSONObject
import java.io.File

object ExecutorAuditLogStore {
    private const val MAX_PERSISTED_EVENTS = 200
    private const val DEFAULT_RESTORE_LIMIT = 20

    @Volatile
    private var initialized = false
    private lateinit var appContext: Context
    private val lock = Any()

    fun initialize(context: Context) {
        if (initialized) {
            return
        }
        synchronized(lock) {
            if (initialized) {
                return
            }
            appContext = context.applicationContext
            initialized = true
        }
    }

    fun restoreRecent(limit: Int = DEFAULT_RESTORE_LIMIT): List<ExecutorAuditEvent> {
        if (!initialized) {
            return emptyList()
        }
        synchronized(lock) {
            return readAllLocked().take(limit)
        }
    }

    fun append(event: ExecutorAuditEvent) {
        if (!initialized) {
            return
        }
        synchronized(lock) {
            val merged = listOf(event) + readAllLocked().take(MAX_PERSISTED_EVENTS - 1)
            writeAllLocked(merged)
        }
    }

    fun clear() {
        if (!initialized) {
            return
        }
        synchronized(lock) {
            logFile().writeText("", Charsets.UTF_8)
        }
    }

    fun exportAsPlainText(limit: Int = MAX_PERSISTED_EVENTS): String {
        if (!initialized) {
            return "审计日志尚未初始化。"
        }
        synchronized(lock) {
            val events = readAllLocked().take(limit)
            if (events.isEmpty()) {
                return "当前没有可导出的审计事件。"
            }
            return buildString {
                appendLine("获客执行器审计日志")
                appendLine("events=${events.size}")
                appendLine()
                events.groupBy { it.sessionId ?: "未归档" }.forEach { (sessionId, sessionEvents) ->
                    appendLine("== 会话: $sessionId ==")
                    sessionEvents.forEach { event ->
                        append(event.timestampMs)
                        append(" | ")
                        append(event.kind)
                        append(" | ")
                        append(event.title)
                        if (!event.detail.isNullOrBlank()) {
                            append(" | ")
                            append(event.detail)
                        }
                        appendLine()
                    }
                    appendLine()
                }
            }
        }
    }

    private fun logFile(): File {
        return File(appContext.filesDir, "executor_audit_log.jsonl")
    }

    private fun readAllLocked(): List<ExecutorAuditEvent> {
        val file = logFile()
        if (!file.exists()) {
            return emptyList()
        }
        return file.readLines(Charsets.UTF_8).mapNotNull { line ->
            if (line.isBlank()) {
                return@mapNotNull null
            }
            runCatching {
                val json = JSONObject(line)
                ExecutorAuditEvent(
                    timestampMs = json.optLong("timestamp_ms"),
                    kind = json.optString("kind"),
                    title = json.optString("title"),
                    detail = json.optString("detail").ifBlank { null },
                    sessionId = json.optString("session_id").ifBlank { null },
                )
            }.getOrNull()
        }
    }

    private fun writeAllLocked(events: List<ExecutorAuditEvent>) {
        val payload = buildString {
            events.forEach { event ->
                append(
                    JSONObject()
                        .put("timestamp_ms", event.timestampMs)
                        .put("kind", event.kind)
                        .put("title", event.title)
                        .put("detail", event.detail ?: "")
                        .put("session_id", event.sessionId ?: "")
                        .toString(),
                )
                appendLine()
            }
        }
        logFile().writeText(payload, Charsets.UTF_8)
    }
}

/*
 * 免责声明：仅供个人学习、技术研究及合法用途。
 * SPDX-License-Identifier: Apache-2.0
 */
package org.openmobile.agent

import android.os.SystemClock
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.ceil

internal data class LatencyRow(val name: String, val count: Int, val p50: Long, val p95: Long)
internal data class RuntimeCounts(val requests: Long = 0, val plans: Long = 0,
                                  val completed: Long = 0, val stopped: Long = 0)
internal object AgentMetrics {
    private val _counts = MutableStateFlow(RuntimeCounts())
    val counts = _counts.asStateFlow()
    @Synchronized fun request() { _counts.value = _counts.value.copy(requests = _counts.value.requests + 1) }
    @Synchronized fun planStarted() { _counts.value = _counts.value.copy(plans = _counts.value.plans + 1) }
    @Synchronized fun planFinished(ok: Boolean) {
        val c = _counts.value
        _counts.value = if (ok) c.copy(completed = c.completed + 1) else c.copy(stopped = c.stopped + 1)
    }
    private const val LIMIT = 128
    private val samples = linkedMapOf<String, ArrayDeque<Long>>()
    private val _rows = MutableStateFlow<List<LatencyRow>>(emptyList())
    val rows = _rows.asStateFlow()
    fun now() = SystemClock.elapsedRealtime()
    internal fun percentile(values: List<Long>, fraction: Double): Long {
        if (values.isEmpty()) return 0
        val sorted = values.sorted()
        return sorted[(ceil(sorted.size * fraction).toInt() - 1).coerceIn(0, sorted.lastIndex)]
    }
    @Synchronized fun record(name: String, ms: Long) {
        val values = samples.getOrPut(name) { ArrayDeque() }
        if (values.size >= LIMIT) values.removeFirst()
        values.addLast(ms.coerceAtLeast(0))
        _rows.value = samples.map { (k, v) ->
            val list = v.toList()
            LatencyRow(k, list.size, percentile(list, .5), percentile(list, .95))
        }
    }
    @Synchronized fun clear() { samples.clear(); _rows.value = emptyList(); _counts.value = RuntimeCounts() }
}

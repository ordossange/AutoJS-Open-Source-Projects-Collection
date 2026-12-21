package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * How many cells the free Java heap can hold as a POI user model (roadmap D110, Q60). The plugin declares
 * `largeHeap` (Q37), so a low end device can grow its heap far enough that a full load of a huge workbook no longer
 * fails with an `OutOfMemoryError` but spends so long collecting that the finalizer watchdog ends the process; full
 * loads are therefore bounded by the free heap before they start. [enabled] is set by the application, so JVM unit
 * tests keep the plain `MAX_CELLS_FULL_LOAD`.
 * zh-CN: 空闲的 Java 堆能以 POI 用户模型容纳多少单元格 (路线图 D110, Q60). 插件声明了 `largeHeap` (Q37), 低端设备的堆可以长得足够大,
 * 整载超大工作簿时不再以 `OutOfMemoryError` 失败, 而是长时间回收内存, 直到终结器看门狗结束进程; 因此整载在开始之前就按空闲堆设限. [enabled]
 * 由应用类设置, JVM 单元测试仍按普通的 `MAX_CELLS_FULL_LOAD`.
 */
object HeapBudget {

    /** Java heap a loaded cell takes at the peak of loading, measured on Sony G8441 (D110). zh-CN: 载入峰值时每个单元格占用的 Java 堆, 在 Sony G8441 上实测 (D110). */
    const val BYTES_PER_CELL = 750.0

    /** Share of the free heap a full load opened by a script or tool may take. zh-CN: 脚本或工具发起的整载可占用的空闲堆比例. */
    const val LOAD_SHARE = 0.9

    @Volatile
    var enabled: Boolean = false

    /** Cells [share] of the free heap holds, at most `MAX_CELLS_FULL_LOAD`. zh-CN: 空闲堆的 [share] 能容纳的单元格数, 最多 `MAX_CELLS_FULL_LOAD`. */
    fun cells(share: Double): Long {
        val runtime = Runtime.getRuntime()
        return cells(runtime.maxMemory(), runtime.totalMemory() - runtime.freeMemory(), share)
    }

    /** [cells] for a heap of [maxMemory] bytes with [used] bytes taken. zh-CN: 堆共 [maxMemory] 字节, 已用 [used] 字节时的 [cells]. */
    fun cells(maxMemory: Long, used: Long, share: Double): Long =
        ((maxMemory - used).coerceAtLeast(0L) * share / BYTES_PER_CELL).toLong().coerceAtMost(XlsxContract.MAX_CELLS_FULL_LOAD)

    /** [requested] bounded by the free heap when [enabled]. zh-CN: [enabled] 时按空闲堆收紧的 [requested]. */
    fun bound(requested: Long): Long = if (enabled) minOf(requested, cells(LOAD_SHARE)) else requested

}

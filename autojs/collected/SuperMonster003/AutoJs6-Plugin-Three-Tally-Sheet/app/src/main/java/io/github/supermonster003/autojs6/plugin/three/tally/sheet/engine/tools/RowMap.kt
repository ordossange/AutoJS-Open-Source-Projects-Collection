package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

/**
 * Which source rows a filtered copy keeps and where they land (roadmap P2.8, D93); rows are 1-based. The kept rows form
 * ascending runs, each mapped onto the next free target rows, so the target rows are always 1, 2, 3 and so on without
 * gaps. A split output keeps the header row and the rows of its part, `dedupe` keeps every row it does not remove.
 * zh-CN: 筛选复制保留哪些源行以及它们落在哪里 (路线图 P2.8, D93); 行号 1 基. 保留的行组成递增的段, 每段映射到下一批空闲的目标行, 所以目标行
 * 总是 1, 2, 3 等且没有空缺. 拆分的一个输出保留表头行与它那一部分的行, `dedupe` 保留它没有去掉的每一行.
 */
class RowMap private constructor(
    private val starts: IntArray,
    private val ends: IntArray,
    private val targets: IntArray,
) {

    /** No row is kept. zh-CN: 没有保留任何行. */
    val isEmpty: Boolean get() = starts.isEmpty()

    /** The number of kept rows before an open tail. zh-CN: 开放尾段之前保留的行数. */
    val size: Int
        get() = if (starts.isEmpty()) 0 else {
            val last = starts.lastIndex
            if (ends[last] == Int.MAX_VALUE) targets[last] - 1 else targets[last] + ends[last] - starts[last]
        }

    /** The target row of source [row], -1 when it is not kept. zh-CN: 源行 [row] 的目标行, 未保留时为 -1. */
    fun map(row: Int): Int {
        val i = segmentOf(row)
        return if (i < 0 || row > ends[i]) -1 else targets[i] + (row - starts[i])
    }

    /** The first kept source row at or after [row], -1 when none. zh-CN: [row] 及其之后的第一个保留源行, 没有时为 -1. */
    fun ceiling(row: Int): Int {
        val i = segmentOf(row)
        if (i >= 0 && row <= ends[i]) return row
        val next = i + 1
        return if (next < starts.size) starts[next] else -1
    }

    /** The last kept source row at or before [row], -1 when none. zh-CN: [row] 及其之前的最后一个保留源行, 没有时为 -1. */
    fun floor(row: Int): Int {
        val i = segmentOf(row)
        if (i < 0) return -1
        return if (row <= ends[i]) row else ends[i]
    }

    /**
     * The target rows of the kept source rows within [first]..[last], null when none of them is kept.
     * zh-CN: [first]..[last] 中保留的源行对应的目标行, 一个都没保留时为 null.
     */
    fun span(first: Int, last: Int): IntRange? {
        val from = ceiling(first)
        val to = floor(last)
        if (from < 0 || to < 0 || from > to) return null
        return map(from)..map(to)
    }

    /** The index of the last segment starting at or before [row], -1 when none. zh-CN: 起点不晚于 [row] 的最后一段的下标, 没有时为 -1. */
    private fun segmentOf(row: Int): Int {
        var low = 0
        var high = starts.size - 1
        var found = -1
        while (low <= high) {
            val mid = (low + high) ushr 1
            if (starts[mid] <= row) {
                found = mid
                low = mid + 1
            } else {
                high = mid - 1
            }
        }
        return found
    }

    /**
     * Collects ascending runs of kept rows; adjoining runs join. [add] with `last` = [Int.MAX_VALUE] keeps every row from
     * `first` on (an open tail).
     * zh-CN: 收集递增的保留行段, 相邻的段合并. `last` 为 [Int.MAX_VALUE] 的 [add] 保留 `first` 起的每一行 (开放尾段).
     */
    class Builder {

        private val starts = ArrayList<Int>()

        private val ends = ArrayList<Int>()

        fun add(first: Int, last: Int): Builder {
            require(first in 1..last) { "bad row run $first..$last" }
            val end = ends.lastOrNull()
            require(end == null || (end != Int.MAX_VALUE && first > end)) { "row runs must ascend" }
            if (end != null && first == end + 1) ends[ends.lastIndex] = last else {
                starts.add(first)
                ends.add(last)
            }
            return this
        }

        fun build(): RowMap {
            val targets = IntArray(starts.size)
            var next = 1
            for (i in starts.indices) {
                targets[i] = next
                if (ends[i] != Int.MAX_VALUE) next += ends[i] - starts[i] + 1
            }
            return RowMap(starts.toIntArray(), ends.toIntArray(), targets)
        }

    }

    companion object {

        /**
         * Every row up to [last] except the ascending 1-based rows in [removed].
         * zh-CN: 不超过 [last] 且不在递增的 1 基行号 [removed] 中的每一行.
         */
        fun except(removed: IntArray, last: Int = Int.MAX_VALUE): RowMap {
            val builder = Builder()
            var next = 1
            for (row in removed) {
                require(row >= next) { "removed rows must ascend" }
                if (row > next) builder.add(next, row - 1)
                next = row + 1
            }
            if (next <= last) builder.add(next, last)
            return builder.build()
        }

    }

}

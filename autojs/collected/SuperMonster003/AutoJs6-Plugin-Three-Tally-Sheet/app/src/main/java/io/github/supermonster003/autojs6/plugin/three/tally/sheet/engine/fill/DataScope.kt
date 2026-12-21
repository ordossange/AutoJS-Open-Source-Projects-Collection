package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate

/**
 * One frame of the scope chain: the data root, or the item of a block. [index] is 0 or more for a loop item (the frame
 * answers the loop variables), -1 for the root and for a block over a single value.
 * zh-CN: 作用域链的一层: 数据根, 或块的一项. 循环项的 [index] 为 0 或更大 (该层提供循环变量), 根与单值块为 -1.
 */
internal class DataScope(val value: Any?, val parent: DataScope?, val index: Int = -1, val count: Int = 0) {

    /** The result of a lookup: [found] is false for a missing key or index. zh-CN: 查找结果: 键或下标不存在时 [found] 为 false. */
    class Lookup(val found: Boolean, val value: Any?) {
        companion object {
            val MISSING = Lookup(false, null)
        }
    }

    fun child(value: Any?, index: Int, count: Int) = DataScope(value, this, index, count)

    fun lookup(path: FillPath): Lookup {
        var current: Any? = when (val head = path.head) {
            FillPath.Head.Current -> value
            is FillPath.Head.Variable -> return variable(head.name)
            is FillPath.Head.Key -> {
                var frame: DataScope? = this
                var hit: Lookup = Lookup.MISSING
                while (frame != null) {
                    val map = frame.value as? Map<*, *>
                    if (map != null && map.containsKey(head.name)) {
                        hit = Lookup(true, map[head.name])
                        break
                    }
                    frame = frame.parent
                }
                if (!hit.found) return hit
                hit.value
            }
            is FillPath.Head.Subscript -> {
                val first = step(value, head.step)
                if (!first.found) return first
                first.value
            }
        }
        for (step in path.steps) {
            val next = step(current, step)
            if (!next.found) return next
            current = next.value
        }
        return Lookup(true, current)
    }

    private fun step(value: Any?, step: FillPath.Step): Lookup = when (step) {
        is FillPath.Step.Key -> (value as? Map<*, *>)?.let { if (it.containsKey(step.name)) Lookup(true, it[step.name]) else null } ?: Lookup.MISSING
        is FillPath.Step.Index -> element(value, step.index)
        is FillPath.Step.VariableIndex -> {
            val number = variable(step.name).value as? Double
            if (number == null) Lookup.MISSING else element(value, number.toInt())
        }
    }

    private fun element(value: Any?, index: Int): Lookup {
        val list = value as? List<*> ?: return Lookup.MISSING
        val at = if (index < 0) list.size + index else index
        return if (at in list.indices) Lookup(true, list[at]) else Lookup.MISSING
    }

    private fun variable(name: String): Lookup {
        var frame: DataScope? = this
        while (frame != null && frame.index < 0) frame = frame.parent
        frame ?: return Lookup.MISSING
        return Lookup(true, when (name) {
            FillPath.INDEX -> frame.index.toDouble()
            FillPath.NUMBER -> (frame.index + 1).toDouble()
            FillPath.FIRST -> frame.index == 0
            FillPath.LAST -> frame.index == frame.count - 1
            else -> return Lookup.MISSING
        })
    }

    companion object {

        /**
         * Marks rows and cells kept as written (`missing: 'keep'` on a block whose path is missing): they are not rendered.
         * zh-CN: 标记原样保留的行与单元格 (`missing: 'keep'` 且块的路径缺失): 不渲染.
         */
        val VERBATIM = DataScope(null, null)

        /**
         * JavaScript-like truthiness: false, null, 0, NaN, "", an empty array and a missing value are false; objects
         * (even empty ones) and dates are true.
         * zh-CN: 类似 JavaScript 的真假: false, null, 0, NaN, 空串, 空数组与缺失为假; 对象 (包括空对象) 与日期为真.
         */
        fun truthy(lookup: Lookup): Boolean = lookup.found && truthy(lookup.value)

        fun truthy(value: Any?): Boolean = when (value) {
            null -> false
            is Boolean -> value
            is Double -> value != 0.0 && !value.isNaN()
            is Number -> value.toDouble().let { it != 0.0 && !it.isNaN() }
            is CharSequence -> value.isNotEmpty()
            is List<*> -> value.isNotEmpty()
            is RowDate -> true
            else -> true
        }

        /**
         * The items a block repeats: each element of an array, the value once when it is truthy otherwise, none when
         * falsy. A conditional repeats its body once (without a new scope value) when the test passes.
         * zh-CN: 块复制的各项: 数组的每个元素; 否则值为真时一项, 为假时没有. 条件块在测试通过时复制一次 (不压入新的作用域值).
         */
        fun items(value: Any?): List<Any?> = when {
            value is List<*> -> value
            truthy(value) -> listOf(value)
            else -> emptyList()
        }

    }

}

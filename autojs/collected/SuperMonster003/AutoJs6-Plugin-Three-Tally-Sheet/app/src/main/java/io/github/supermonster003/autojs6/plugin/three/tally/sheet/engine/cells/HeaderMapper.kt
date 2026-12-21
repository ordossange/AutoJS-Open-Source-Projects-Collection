package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells

/**
 * Column names of an object row (host contract "Row Chunks", roadmap D34). The names come from the first row of the
 * range or from the request's `headerNames`. A blank name (absent, empty or white space only) becomes `__EMPTY_n`,
 * where n counts the blank names of the header from 1; a name seen before gets the first free suffix of `_2`, `_3` and
 * so on, so the keys are unique even when a header already holds a suffixed name (`a`, `a_2`, `a` gives `a`, `a_2`,
 * `a_3`). The plugin applies the naming, so every engine of the host receives the same keys.
 * zh-CN: 对象行的列名 (宿主契约 "Row Chunks", 路线图 D34). 列名取自范围的第一行或请求的 `headerNames`. 空白名 (缺失, 空串或
 * 只有空白) 变为 `__EMPTY_n`, n 从 1 起数表头里的空白名; 已出现过的名字取 `_2`, `_3` 等后缀中第一个未被占用的, 因此表头本来就有
 * 带后缀的名字时键仍唯一 (`a`, `a_2`, `a` 得到 `a`, `a_2`, `a_3`). 命名由插件完成, 宿主的各引擎收到相同的键.
 */
object HeaderMapper {

    const val EMPTY_PREFIX = "__EMPTY_"

    fun names(header: List<String?>): List<String> {
        val used = HashSet<String>(header.size * 2)
        var blanks = 0
        return header.map { raw ->
            val base = if (raw == null || raw.isBlank()) EMPTY_PREFIX + (++blanks) else raw
            var name = base
            var suffix = 2
            while (!used.add(name)) name = base + "_" + suffix++
            name
        }
    }

}

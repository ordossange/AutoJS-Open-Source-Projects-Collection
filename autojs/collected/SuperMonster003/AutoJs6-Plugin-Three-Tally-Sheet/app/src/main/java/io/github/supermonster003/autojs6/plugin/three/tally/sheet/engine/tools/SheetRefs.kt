package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

import org.apache.poi.ss.formula.SheetNameFormatter
import java.util.Locale

/**
 * The sheet names in formula text (roadmap P2.8, D91 / D93). A merge renames the sheets of later inputs whose names are
 * taken, so their formulas must follow ([rename]); a filtered copy (split, dedupe) must know whether a formula reads a
 * sheet whose rows moved ([names]). The scanner skips string literals, error literals (`#REF!`) and bracketed parts
 * (structured references, external workbook indexes), and leaves references into other workbooks alone.
 * zh-CN: 公式文本中的 sheet 名 (路线图 P2.8, D91 / D93). 合并时后面输入中名称被占用的 sheet 会改名, 它们的公式要随之改写 ([rename]); 筛选复制
 * (拆分, 去重) 要知道公式是否读取了行已移动的 sheet ([names]). 扫描时跳过字符串字面量, 错误字面量 (`#REF!`) 与方括号部分 (结构化引用, 外部
 * 工作簿序号), 指向其他工作簿的引用保持不变.
 */
object SheetRefs {

    private val BACKSLASH = 92.toChar()

    /** The lowercase names of the sheets [formula] refers to. zh-CN: [formula] 引用的 sheet 的小写名称. */
    fun names(formula: String): Set<String> {
        val found = LinkedHashSet<String>()
        scan(formula) { name ->
            found.add(name.lowercase(Locale.ROOT))
            null
        }
        return found
    }

    /**
     * [formula] with each sheet name found in [renames] (keys lowercase) replaced, quoted when the new name needs it.
     * zh-CN: 把 [formula] 中出现在 [renames] (键为小写) 里的 sheet 名替换掉, 新名称需要时加引号.
     */
    fun rename(formula: String, renames: Map<String, String>): String {
        if (renames.isEmpty()) return formula
        return scan(formula) { renames[it.lowercase(Locale.ROOT)] } ?: formula
    }

    /** [name] as written before `!`. zh-CN: 写在 `!` 之前的 [name]. */
    fun quote(name: String): String = SheetNameFormatter.format(name)

    /**
     * Calls [visit] for every sheet name; a non-null answer replaces the name. Returns the new text, or null when nothing
     * was replaced.
     * zh-CN: 对每个 sheet 名调用 [visit]; 非 null 的返回值替换该名称. 返回新文本, 没有替换时返回 null.
     */
    private fun scan(f: String, visit: (String) -> String?): String? {
        val out = StringBuilder(f.length + 16)
        var changed = false
        var external = false
        var i = 0
        val n = f.length
        while (i < n) {
            val c = f[i]
            when {
                c == '"' -> {
                    val end = stringEnd(f, i)
                    out.append(f, i, end)
                    i = end
                    external = false
                }
                c == '[' -> {
                    val end = bracketEnd(f, i)
                    out.append(f, i, end)
                    i = end
                    external = true
                }
                c == '\'' -> {
                    val end = quotedEnd(f, i)
                    val raw = f.substring(i + 1, (end - 1).coerceAtLeast(i + 1)).replace("''", "'")
                    if (end < n && f[end] == '!' && !external && !raw.startsWith("[")) {
                        val colon = raw.indexOf(':')
                        val first = if (colon > 0) raw.substring(0, colon) else raw
                        val second = if (colon > 0) raw.substring(colon + 1) else null
                        val a = visit(first)
                        val b = second?.let { visit(it) }
                        if (a != null || b != null) {
                            changed = true
                            out.append(sheetText(a ?: first, second?.let { b ?: it }))
                        } else {
                            out.append(f, i, end)
                        }
                    } else {
                        out.append(f, i, end)
                    }
                    i = end
                    external = false
                }
                isStart(c) && (i == 0 || (!isPart(f[i - 1]) && f[i - 1] != '#')) -> {
                    val end = identifierEnd(f, i)
                    var secondStart = -1
                    var secondEnd = -1
                    if (end + 1 < n && f[end] == ':' && isStart(f[end + 1])) {
                        val e = identifierEnd(f, end + 1)
                        if (e < n && f[e] == '!') {
                            secondStart = end + 1
                            secondEnd = e
                        }
                    }
                    val bang = if (secondEnd >= 0) secondEnd else end
                    if (bang < n && f[bang] == '!' && !external) {
                        val first = f.substring(i, end)
                        val second = if (secondStart >= 0) f.substring(secondStart, secondEnd) else null
                        val a = visit(first)
                        val b = second?.let { visit(it) }
                        if (a != null || b != null) {
                            changed = true
                            out.append(sheetText(a ?: first, second?.let { b ?: it }))
                        } else {
                            out.append(f, i, bang)
                        }
                        i = bang
                    } else {
                        out.append(f, i, bang)
                        i = bang
                    }
                    external = false
                }
                else -> {
                    out.append(c)
                    i++
                    external = false
                }
            }
        }
        return if (changed) out.toString() else null
    }

    /** One sheet or a 3D span of two, quoted together when either needs it. zh-CN: 单个 sheet 或两个 sheet 的三维范围, 任一需要时整体加引号. */
    private fun sheetText(first: String, second: String?): String {
        if (second == null) return quote(first)
        val plain = quote(first) == first && quote(second) == second
        if (plain) return "$first:$second"
        return "'" + first.replace("'", "''") + ":" + second.replace("'", "''") + "'"
    }

    private fun isStart(c: Char): Boolean = Character.isLetter(c) || c == '_' || c == BACKSLASH

    private fun isPart(c: Char): Boolean = Character.isLetterOrDigit(c) || c == '_' || c == '.' || c == BACKSLASH

    private fun identifierEnd(f: String, start: Int): Int {
        var i = start + 1
        while (i < f.length && isPart(f[i])) i++
        return i
    }

    /** The index after the closing quote of the string starting at [start]. zh-CN: 从 [start] 开始的字符串的结束引号之后的下标. */
    private fun stringEnd(f: String, start: Int): Int {
        var i = start + 1
        while (i < f.length) {
            if (f[i] == '"') {
                if (i + 1 < f.length && f[i + 1] == '"') i += 2 else return i + 1
            } else {
                i++
            }
        }
        return f.length
    }

    /** The index after the closing quote of the quoted name starting at [start]. zh-CN: 从 [start] 开始的带引号名称的结束引号之后的下标. */
    private fun quotedEnd(f: String, start: Int): Int {
        var i = start + 1
        while (i < f.length) {
            if (f[i] == '\'') {
                if (i + 1 < f.length && f[i + 1] == '\'') i += 2 else return i + 1
            } else {
                i++
            }
        }
        return f.length
    }

    /** The index after the matching `]`; `'` escapes the next character inside. zh-CN: 匹配的 `]` 之后的下标; 其中 `'` 转义下一个字符. */
    private fun bracketEnd(f: String, start: Int): Int {
        var depth = 0
        var i = start
        while (i < f.length) {
            when (f[i]) {
                '\'' -> i++
                '[' -> depth++
                ']' -> {
                    depth--
                    if (depth == 0) return i + 1
                }
            }
            i++
        }
        return f.length
    }

}

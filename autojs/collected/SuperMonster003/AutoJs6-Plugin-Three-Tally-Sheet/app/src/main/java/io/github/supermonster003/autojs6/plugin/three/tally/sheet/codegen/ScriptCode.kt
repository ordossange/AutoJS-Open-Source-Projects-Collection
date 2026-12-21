package io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen

/**
 * A complete script (roadmap D254): [code] runs as is in AutoJs6, [suggestedName] is the file name offered to the host's
 * "new script" entry and [api] names the call it makes, for example `xlsx.convert`.
 * zh-CN: 一个完整的脚本 (路线图 D254): [code] 可在 AutoJs6 中直接运行, [suggestedName] 是交给宿主 "新建脚本" 入口的建议文件名, [api] 为其调用的方法,
 * 例如 `xlsx.convert`.
 */
internal data class GeneratedScript(val code: String, val suggestedName: String, val api: String)

/**
 * JavaScript source text for the generated scripts (roadmap D254): literals in the style of the plugin's samples
 * (single-quoted strings, `{ key: value }` objects in insertion order, `null` entries left out) and calls that break
 * their arguments across indented lines when one line would be longer than [LINE_WIDTH].
 * zh-CN: 生成脚本的 JavaScript 源码 (路线图 D254): 与插件示例同风格的字面量 (单引号字符串, 按插入顺序的 `{ key: value }` 对象, 省略 `null`
 * 项), 以及单行超过 [LINE_WIDTH] 时把参数分行缩进的调用.
 */
internal object ScriptCode {

    const val LINE_WIDTH = 100

    private const val INDENT = "    "

    private val LINE_SEPARATOR = Char(0x2028)

    private val PARAGRAPH_SEPARATOR = Char(0x2029)

    private val IDENTIFIER = Regex("[A-Za-z_$][A-Za-z0-9_$]*")

    /** Source text written as is (a variable, an expression). zh-CN: 原样写出的源码 (变量, 表达式). */
    class Raw(val source: String) {
        override fun toString() = source
    }

    /**
     * `prefix callee(arguments);`, one argument per indented line when the single line would be longer than [LINE_WIDTH].
     * zh-CN: `prefix callee(arguments);`, 单行超过 [LINE_WIDTH] 时每个参数占一行并缩进.
     */
    fun statement(prefix: String, callee: String, arguments: List<Any?>): String {
        val single = arguments.joinToString(", ", prefix = "$prefix$callee(", postfix = ");") { literal(it) }
        if (single.length <= LINE_WIDTH || arguments.isEmpty()) return single
        // A lone object or array opens on the call line: `f({` ... `});`. zh-CN: 唯一的对象或数组参数在调用行展开: `f({` ... `});`.
        val only = arguments.singleOrNull()
        if (only is Map<*, *> || only is Iterable<*>) return "$prefix$callee(" + expanded(only, 0) + ");"
        return arguments.joinToString(",\n", prefix = "$prefix$callee(\n", postfix = "\n);") { INDENT + pretty(it, INDENT.length) }
    }

    fun literal(value: Any?): String = when (value) {
        null -> "null"
        is Raw -> value.source
        is String -> string(value)
        is Boolean -> value.toString()
        is Int, is Long, is Short, is Byte -> value.toString()
        is Float -> number(value.toDouble())
        is Double -> number(value)
        is Map<*, *> -> entries(value).joinToString(", ", prefix = "{ ", postfix = " }") { (key, item) -> key(key) + ": " + literal(item) }.let { if (it == "{  }") "{}" else it }
        is Iterable<*> -> value.joinToString(", ", prefix = "[", postfix = "]") { literal(it) }
        is Array<*> -> literal(value.asList())
        is IntArray -> literal(value.asList())
        else -> throw IllegalArgumentException("unsupported value type: ${value::class.java.name}")
    }

    /**
     * [literal], or for objects and arrays that do not fit in [LINE_WIDTH] at column [column], one entry per line,
     * indented one step deeper than [indent], the indentation of the line the value starts on.
     * zh-CN: [literal]; 在第 [column] 列放不下的对象与数组改为每项一行, 比所在行的缩进 [indent] 多缩进一级.
     */
    fun pretty(value: Any?, column: Int = 0, indent: Int = column): String {
        val single = literal(value)
        if (column + single.length <= LINE_WIDTH) return single
        return expanded(value, indent)
    }

    /**
     * Objects and arrays one entry per line, one step deeper than [indent], the closing bracket at [indent]; the entries
     * go through [pretty].
     * zh-CN: 对象与数组每项一行, 比 [indent] 多缩进一级, 右括号在 [indent]; 各项经 [pretty].
     */
    private fun expanded(value: Any?, indent: Int): String {
        val single = literal(value)
        val inner = " ".repeat(indent) + INDENT
        val close = " ".repeat(indent)
        return when (value) {
            is Map<*, *> -> {
                val items = entries(value)
                if (items.isEmpty()) single else items.joinToString(",\n", prefix = "{\n", postfix = "\n$close}") { (key, item) ->
                    val name = key(key) + ": "
                    inner + name + pretty(item, inner.length + name.length, inner.length)
                }
            }
            is Iterable<*> -> {
                val items = value.toList()
                if (items.isEmpty()) single else items.joinToString(",\n", prefix = "[\n", postfix = "\n$close]") { inner + pretty(it, inner.length) }
            }
            else -> single
        }
    }

    /** A `//` comment line; line breaks of [text] become spaces. zh-CN: 一行 `//` 注释; [text] 中的换行改为空格. */
    fun comment(text: String): String = "// " + text.replace(Regex("[\\r\\n\\u2028\\u2029]+"), " ").trim()

    private fun entries(map: Map<*, *>): List<Pair<Any?, Any?>> = map.entries.filter { it.value != null }.map { it.key to it.value }

    private fun key(key: Any?): String {
        val text = key as? String ?: throw IllegalArgumentException("object keys must be strings: $key")
        return if (IDENTIFIER.matches(text)) text else string(text)
    }

    private fun number(value: Double): String {
        require(value.isFinite()) { "numbers must be finite: $value" }
        return if (value == Math.rint(value) && kotlin.math.abs(value) < 1e15) value.toLong().toString() else value.toString()
    }

    private fun string(value: String): String = buildString(value.length + 2) {
        append('\'')
        for (char in value) {
            when (char) {
                '\'' -> append("\\'")
                '\\' -> append("\\\\")
                '\n' -> append("\\n")
                '\r' -> append("\\r")
                '\t' -> append("\\t")
                LINE_SEPARATOR, PARAGRAPH_SEPARATOR -> append(unicodeEscape(char))
                else -> if (char < ' ') append(unicodeEscape(char)) else append(char)
            }
        }
        append('\'')
    }

    private fun unicodeEscape(char: Char): String = "\\u" + char.code.toString(16).padStart(4, '0')

}

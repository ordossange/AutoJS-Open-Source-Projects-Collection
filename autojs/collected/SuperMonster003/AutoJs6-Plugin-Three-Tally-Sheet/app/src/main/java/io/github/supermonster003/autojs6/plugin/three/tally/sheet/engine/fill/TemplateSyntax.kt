package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure

/**
 * The kind of a template tag (roadmap appendix B.10, D238).
 * zh-CN: 模板标记的种类 (路线图附录 B.10, D238).
 */
internal enum class TagKind(val sigil: String) {

    /** `{{path}}`: a value. zh-CN: 值. */
    VALUE(""),

    /** `{{#path}}`: a row block, repeated per item. zh-CN: 行块, 按项复制. */
    ROWS("#"),

    /** `{{>path}}`: a column block, repeated per item to the right. zh-CN: 列块, 按项向右复制. */
    COLUMNS(">"),

    /** `{{?path}}`: kept when the value is truthy (rows, or text inside one cell). zh-CN: 值为真时保留 (行, 或单元格内的文字). */
    WHEN("?"),

    /** `{{^path}}`: kept when the value is falsy. zh-CN: 值为假时保留. */
    UNLESS("^"),

    /** `{{?>path}}`: columns kept when the value is truthy. zh-CN: 值为真时保留的列. */
    COLUMN_WHEN("?>"),

    /** `{{^>path}}`: columns kept when the value is falsy. zh-CN: 值为假时保留的列. */
    COLUMN_UNLESS("^>"),

    /** `{{/path}}`: closes the block or condition opened with the same path. zh-CN: 关闭以同一路径打开的块或条件. */
    CLOSE("/"),

    /** `{{image:path}}`: a picture placed over the cell. zh-CN: 放在单元格上的图片. */
    IMAGE("image:");

    val opens: Boolean get() = this != VALUE && this != CLOSE && this != IMAGE

    /** Opens a structure that runs across rows (or a fragment inside one cell for `?` / `^`). zh-CN: 打开行方向的结构. */
    val rowward: Boolean get() = this == ROWS || this == WHEN || this == UNLESS

    val columnward: Boolean get() = this == COLUMNS || this == COLUMN_WHEN || this == COLUMN_UNLESS

    val conditional: Boolean get() = this == WHEN || this == UNLESS || this == COLUMN_WHEN || this == COLUMN_UNLESS

    val inverted: Boolean get() = this == UNLESS || this == COLUMN_UNLESS

}

/**
 * One piece of a lexed text: literal [Text] copied from the source range [start, end), or a [Tag].
 * zh-CN: 词法分析后文本的一段: 从源范围 [start, end) 原样复制的 [Text], 或一个 [Tag].
 */
internal sealed class Piece(val start: Int, val end: Int)

internal class Text(start: Int, end: Int, val text: String) : Piece(start, end)

internal class Tag(start: Int, end: Int, val kind: TagKind, val path: FillPath) : Piece(start, end) {

    /** The tag as written, for messages. zh-CN: 标记的原文, 用于消息. */
    val source: String get() = "{{${kind.sigil}${path.source}}}"

}

/**
 * A data path: `name`, `user.name`, `list[0].id`, `map["a.b"]`, `items[$index]`, `.`, `$index`, `$number`, `$first`,
 * `$last`. The first step looks the name up through the scope chain, later steps navigate strictly.
 * zh-CN: 数据路径. 第一步沿作用域链查找名称, 后续步骤严格导航.
 */
internal class FillPath(val source: String, val head: Head, val steps: List<Step>) {

    sealed class Head {
        /** `.`: the current item. zh-CN: 当前项. */
        object Current : Head()

        /** A key looked up through the scope chain. zh-CN: 沿作用域链查找的键. */
        class Key(val name: String) : Head()

        /** A loop variable. zh-CN: 循环变量. */
        class Variable(val name: String) : Head()

        /** A subscript of the current item (`[0]`). zh-CN: 当前项的下标 (`[0]`). */
        class Subscript(val step: Step) : Head()
    }

    sealed class Step {
        class Key(val name: String) : Step()

        class Index(val index: Int) : Step()

        /** `[$index]` and the other loop variables used as an index. zh-CN: 用作下标的循环变量. */
        class VariableIndex(val name: String) : Step()
    }

    override fun toString(): String = source

    companion object {

        const val INDEX = "\$index"

        const val NUMBER = "\$number"

        const val FIRST = "\$first"

        const val LAST = "\$last"

        val VARIABLES = setOf(INDEX, NUMBER, FIRST, LAST)

        private const val FORBIDDEN = ".[]{}"

        /**
         * Parses [text] (already trimmed); [where] names the place for errors.
         * zh-CN: 解析 [text] (已去除两端空白); [where] 用于错误消息.
         */
        fun parse(text: String, where: () -> String): FillPath {
            if (text.isEmpty()) throw syntax("an empty path", where)
            if (text == ".") return FillPath(text, Head.Current, emptyList())
            var i = 0
            val head: Head
            if (text[0] == '[') {
                val (step, next) = subscript(text, 0, where)
                head = Head.Subscript(step)
                i = next
            } else {
                val end = keyEnd(text, 0)
                val name = text.substring(0, end).trim()
                if (name.isEmpty()) throw syntax("the path '$text' starts with '${text[0]}'", where)
                head = if (name in VARIABLES) Head.Variable(name) else Head.Key(name)
                i = end
            }
            val steps = ArrayList<Step>()
            while (i < text.length) {
                when (text[i]) {
                    '.' -> {
                        val end = keyEnd(text, i + 1)
                        val name = text.substring(i + 1, end).trim()
                        if (name.isEmpty()) throw syntax("the path '$text' has an empty name after '.'", where)
                        steps += Step.Key(name)
                        i = end
                    }
                    '[' -> {
                        val (step, next) = subscript(text, i, where)
                        steps += step
                        i = next
                    }
                    else -> throw syntax("unexpected '${text[i]}' in the path '$text'", where)
                }
            }
            if (head is Head.Variable && steps.isNotEmpty()) throw syntax("the loop variable ${head.name} has no members", where)
            return FillPath(text, head, steps)
        }

        private fun keyEnd(text: String, from: Int): Int {
            var i = from
            while (i < text.length && text[i] !in FORBIDDEN) i++
            return i
        }

        private fun subscript(text: String, open: Int, where: () -> String): Pair<Step, Int> {
            var i = open + 1
            while (i < text.length && text[i] == ' ') i++
            if (i >= text.length) throw syntax("the path '$text' has an unclosed '['", where)
            val quote = text[i]
            val step: Step
            if (quote == '"' || quote == '\'') {
                val close = text.indexOf(quote, i + 1)
                if (close < 0) throw syntax("the path '$text' has an unclosed quote", where)
                step = Step.Key(text.substring(i + 1, close))
                i = close + 1
            } else {
                val close = text.indexOf(']', i)
                if (close < 0) throw syntax("the path '$text' has an unclosed '['", where)
                val inner = text.substring(i, close).trim()
                step = when {
                    inner in VARIABLES -> Step.VariableIndex(inner)
                    inner.toIntOrNull() != null -> Step.Index(inner.toInt())
                    else -> throw syntax("'[$inner]' in the path '$text' is neither a whole number, a quoted key nor a loop variable", where)
                }
                i = close
            }
            while (i < text.length && text[i] == ' ') i++
            if (i >= text.length || text[i] != ']') throw syntax("the path '$text' has an unclosed '['", where)
            return step to i + 1
        }

    }

}

/**
 * Splits texts into [Piece]s. `\{{` is a literal `{{`; a `{{` without `}}` is a syntax error.
 * zh-CN: 把文本切成 [Piece]. `\{{` 是字面的 `{{`; 没有 `}}` 的 `{{` 是语法错误.
 */
internal object TemplateLexer {

    /** [text] holds no tag and no escape, the fast path for most cells. zh-CN: [text] 不含标记与转义, 大多数单元格走这条快路径. */
    fun plain(text: String): Boolean = text.indexOf("{{") < 0

    fun lex(text: String, where: () -> String): List<Piece> {
        val pieces = ArrayList<Piece>()
        var textStart = 0
        var i = 0
        while (i < text.length) {
            if (text[i] == '\\' && text.startsWith("{{", i + 1)) {
                if (i > textStart) pieces += Text(textStart, i, text.substring(textStart, i))
                // The `{{` stays as text; the next text piece starts at it. zh-CN: `{{` 作为文字保留, 下一段文字从它开始.
                textStart = i + 1
                i += 3
                continue
            }
            if (text.startsWith("{{", i)) {
                val close = text.indexOf("}}", i + 2)
                if (close < 0) throw syntax("'{{' at character ${i + 1} has no closing '}}' (write \\{{ for a literal '{{')", where)
                if (i > textStart) pieces += Text(textStart, i, text.substring(textStart, i))
                pieces += tag(text.substring(i + 2, close), i, close + 2, where)
                i = close + 2
                textStart = i
                continue
            }
            i++
        }
        if (text.length > textStart) pieces += Text(textStart, text.length, text.substring(textStart))
        return pieces
    }

    private fun tag(inner: String, start: Int, end: Int, where: () -> String): Tag {
        val body = inner.trim()
        if (body.isEmpty()) throw syntax("an empty placeholder {{}}", where)
        val kind = when {
            body.startsWith("?>") -> TagKind.COLUMN_WHEN
            body.startsWith("^>") -> TagKind.COLUMN_UNLESS
            body.startsWith("#") -> TagKind.ROWS
            body.startsWith(">") -> TagKind.COLUMNS
            body.startsWith("?") -> TagKind.WHEN
            body.startsWith("^") -> TagKind.UNLESS
            body.startsWith("/") -> TagKind.CLOSE
            body.startsWith(TagKind.IMAGE.sigil) -> TagKind.IMAGE
            else -> TagKind.VALUE
        }
        val pathText = body.substring(kind.sigil.length).trim()
        if (pathText.isEmpty()) throw syntax("the tag {{$body}} has no path", where)
        return Tag(start, end, kind, FillPath.parse(pathText, where))
    }

}

/** A template syntax error at the place [where] names. zh-CN: [where] 所指位置的模板语法错误. */
internal fun syntax(detail: String, where: () -> String): XlsxFailure = XlsxFailure.invalid("template: $detail${where().let { if (it.isEmpty()) "" else " ($it)" }}")

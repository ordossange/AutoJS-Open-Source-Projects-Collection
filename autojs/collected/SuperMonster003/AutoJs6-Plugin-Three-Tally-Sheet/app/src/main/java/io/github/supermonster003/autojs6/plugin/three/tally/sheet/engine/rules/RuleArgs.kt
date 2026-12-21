package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure

/**
 * Reads the members of a rule object (roadmap P2.5, appendix B.7) decoded from JSON, with the same conventions and error
 * texts as the style specs of P2.3: an unknown member, a value of the wrong type and a value out of range fail with
 * `INVALID_ARGUMENT` and name the member by its path (`rule.style.font.color`). A member that is absent or `null` is
 * not given.
 * zh-CN: 读取由 JSON 解码得到的规则对象 (路线图 P2.5, 附录 B.7) 的成员, 约定与错误文案与 P2.3 的样式规格相同: 未知成员, 类型错误的值与
 * 超出范围的值报 `INVALID_ARGUMENT`, 并以路径 (`rule.style.font.color`) 指明成员. 缺失或为 `null` 的成员视为未给出.
 */
internal class RuleArgs(val map: Map<*, *>, val label: String) {

    operator fun get(key: String): Any? = map[key]

    fun has(key: String): Boolean = map[key] != null

    fun path(key: String): String = "$label.$key"

    /** Fails when the object has members outside [known]. zh-CN: 对象含 [known] 之外的成员时报错. */
    fun known(known: Collection<String>) {
        val extra = map.keys.map { it.toString() }.filter { it !in known }
        if (extra.isNotEmpty()) throw XlsxFailure.invalid("$label does not know ${extra.joinToString(", ")}; known: ${known.joinToString(", ")}")
    }

    /** Fails when [key] is given although [reason] rules it out. zh-CN: [reason] 不允许却给出了 [key] 时报错. */
    fun forbid(key: String, reason: String) {
        if (has(key)) throw XlsxFailure.invalid("${path(key)} is not used $reason")
    }

    fun required(key: String): Any = map[key] ?: throw XlsxFailure.invalid("${path(key)} is required")

    fun string(key: String): String? = map[key]?.let { string(it, path(key)) }

    fun boolean(key: String): Boolean? = map[key]?.let { boolean(it, path(key)) }

    fun whole(key: String, range: IntRange): Int? = map[key]?.let { whole(it, range, path(key)) }

    fun color(key: String): Int? = map[key]?.let { color(it, path(key)) }

    fun <T> choice(key: String, allowed: Map<String, T>): T? = map[key]?.let { choice(it, allowed, path(key)) }

    fun list(key: String): List<*>? = map[key]?.let { it as? List<*> ?: throw XlsxFailure.invalid("${path(key)} must be an array, not ${describe(it)}") }

    fun obj(key: String): RuleArgs? = map[key]?.let { of(it, path(key)) }

    companion object {

        fun of(value: Any?, label: String): RuleArgs =
            RuleArgs(value as? Map<*, *> ?: throw XlsxFailure.invalid("$label must be an object, not ${describe(value)}"), label)

        fun string(value: Any, label: String): String = value as? String ?: throw XlsxFailure.invalid("$label must be a String, not ${describe(value)}")

        fun boolean(value: Any, label: String): Boolean = value as? Boolean ?: throw XlsxFailure.invalid("$label must be a Boolean, not ${describe(value)}")

        fun whole(value: Any, range: IntRange, label: String): Int {
            val number = (value as? Number)?.toDouble() ?: throw XlsxFailure.invalid("$label must be a whole number, not ${describe(value)}")
            if (!number.isFinite() || number != Math.floor(number) || number < range.first || number > range.last) {
                throw XlsxFailure.invalid("$label ${RuleValues.numberText(number)} must be a whole number from ${range.first} to ${range.last}")
            }
            return number.toInt()
        }

        fun number(value: Any, label: String): Double {
            val number = (value as? Number)?.toDouble() ?: throw XlsxFailure.invalid("$label must be a number, not ${describe(value)}")
            if (!number.isFinite()) throw XlsxFailure.invalid("$label must be a finite number")
            return number
        }

        /** A color `'#RRGGBB'` as `0xRRGGBB`. zh-CN: 颜色 `'#RRGGBB'`, 返回 `0xRRGGBB`. */
        fun color(value: Any, label: String): Int {
            val text = value as? String ?: throw XlsxFailure.invalid("$label must be a color '#RRGGBB', not ${describe(value)}")
            if (text.length != 7 || text[0] != '#' || text.drop(1).any { Character.digit(it, 16) < 0 }) {
                throw XlsxFailure.invalid("$label \"$text\" is not a color '#RRGGBB'")
            }
            return text.substring(1).toInt(16)
        }

        fun <T> choice(value: Any, allowed: Map<String, T>, label: String): T {
            val text = value as? String ?: throw XlsxFailure.invalid("$label must be a String, not ${describe(value)}")
            return allowed[text] ?: throw XlsxFailure.invalid("$label \"$text\" is not one of ${allowed.keys.joinToString(", ")}")
        }

        fun hex(color: Int): String = "#" + String.format("%06X", color and 0xFFFFFF)

        fun describe(value: Any?): String = value?.javaClass?.simpleName ?: "null"

    }

}

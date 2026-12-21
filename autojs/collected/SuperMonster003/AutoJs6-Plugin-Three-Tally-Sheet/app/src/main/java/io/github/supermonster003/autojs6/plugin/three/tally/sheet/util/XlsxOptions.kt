package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * Typed, validated access to the keys of a request (host contract "Conventions", roadmap D30). Keys the plugin does not
 * know are ignored, so later contract versions can append optional keys; a known key with a wrong type or value fails
 * with `INVALID_ARGUMENT`, a malformed or out-of-format range, column or row with `RANGE_INVALID`.
 *
 * Whole numbers are accepted as `Int`, `Long`, `Short` or `Byte` within the Int range, or as an integral finite
 * `Double` / `Float`, so a request stays valid whichever number type the host's option conversion picks for a script
 * number (roadmap D50). Decimal numbers are accepted as any finite number type.
 *
 * zh-CN: 对请求键的类型化校验访问 (宿主契约 "Conventions", 路线图 D30). 插件不认识的键一律忽略, 以便后续契约版本追加可选键;
 * 已知键的类型或取值错误报 `INVALID_ARGUMENT`, 格式错误或超出格式的范围, 列或行报 `RANGE_INVALID`. 整数接受 Int 范围内的
 * `Int`, `Long`, `Short`, `Byte`, 以及取整数值的有限 `Double` / `Float`, 因此无论宿主把脚本数字转换成哪种数字类型, 请求都有效
 * (路线图 D50). 小数接受任何有限的数字类型.
 */
class XlsxOptions(private val values: XlsxValues) {

    fun contractVersion(): Int {
        val version = int(XlsxContract.KEY_CONTRACT_VERSION) ?: throw XlsxFailure.invalid("request carries no ${XlsxContract.KEY_CONTRACT_VERSION}")
        if (!XlsxContract.supportsContractVersion(version)) {
            throw XlsxFailure.unsupported(
                "contract version $version is outside ${XlsxContract.MIN_CONTRACT_VERSION}..${XlsxContract.MAX_CONTRACT_VERSION}",
            )
        }
        return version
    }

    /** The request carries [key] with a non-null value. zh-CN: 请求带有值不为 null 的 [key]. */
    fun has(key: String): Boolean = values[key] != null

    /**
     * The request carries [key] with a null value (`password: null` on save, roadmap P2.7, Q16).
     * zh-CN: 请求以 null 值携带 [key] (保存时的 `password: null`, 路线图 P2.7, Q16).
     */
    fun explicitNull(key: String): Boolean = values.contains(key) && values[key] == null

    fun string(key: String): String? = typed(key, "a String")

    fun boolean(key: String, default: Boolean): Boolean = typed<Boolean>(key, "a Boolean") ?: default

    fun int(key: String): Int? {
        val value = values[key] ?: return null
        val whole: Long = when (value) {
            is Int -> return value
            is Long -> value
            is Short -> value.toLong()
            is Byte -> value.toLong()
            is Double, is Float -> {
                val number = (value as Number).toDouble()
                if (!number.isFinite() || number != Math.floor(number)) throw XlsxFailure.invalid("$key must be a whole number: $number")
                if (number < Int.MIN_VALUE || number > Int.MAX_VALUE) throw XlsxFailure.invalid("$key $number is outside the Int range")
                number.toLong()
            }
            else -> throw XlsxFailure.invalid("$key must be a whole number, not ${value::class.java.simpleName}")
        }
        if (whole < Int.MIN_VALUE || whole > Int.MAX_VALUE) throw XlsxFailure.invalid("$key $whole is outside the Int range")
        return whole.toInt()
    }

    fun int(key: String, range: IntRange, default: Int): Int {
        val value = int(key) ?: return default
        if (value !in range) throw XlsxFailure.invalid("$key $value is outside ${range.first}..${range.last}")
        return value
    }

    fun double(key: String): Double? {
        val value = values[key] ?: return null
        val number = when (value) {
            is Double, is Float, is Int, is Long, is Short, is Byte -> (value as Number).toDouble()
            else -> throw XlsxFailure.invalid("$key must be a number, not ${value::class.java.simpleName}")
        }
        if (!number.isFinite()) throw XlsxFailure.invalid("$key must be finite: $number")
        return number
    }

    fun stringArray(key: String): List<String?>? {
        val value = values[key] ?: return null
        return when {
            value is Array<*> && value.isArrayOf<String>() -> value.map { it as String? }
            value is List<*> && value.all { it == null || it is String } -> value.map { it as String? }
            else -> throw XlsxFailure.invalid("$key must be a String array")
        }
    }

    fun intArray(key: String): IntArray? {
        val value = values[key] ?: return null
        return value as? IntArray ?: throw XlsxFailure.invalid("$key must be an Int array, not ${value::class.java.simpleName}")
    }

    fun choice(key: String, allowed: Collection<String>, default: String?): String? {
        val value = string(key) ?: return default
        if (value !in allowed) throw XlsxFailure.invalid("$key \"$value\" is not one of ${allowed.sorted().joinToString(", ")}")
        return value
    }

    /**
     * A format of `XlsxContract.FORMATS` (contract version 2 added `ods`, read and written through the ODS bridge of
     * roadmap P7.1 / P7.2).
     * zh-CN: `XlsxContract.FORMATS` 中的一种格式 (契约版本 2 新增了 `ods`, 经路线图 P7.1 / P7.2 的 ODS 桥读写).
     */
    fun format(key: String = XlsxContract.KEY_FORMAT): String? = choice(key, XlsxContract.FORMATS, null)

    fun mode(): String = choice(XlsxContract.KEY_MODE, XlsxContract.MODES, XlsxContract.MODE_AUTO) ?: XlsxContract.MODE_AUTO

    /** An A1 range (`A1:D20`, `B:B`, `3:3`, `B4`), see [Ranges.parse]. zh-CN: A1 范围, 见 [Ranges.parse]. */
    fun range(limits: SheetLimits, key: String = XlsxContract.KEY_RANGE): CellRange? = string(key)?.let { Ranges.parse(it, limits) }

    /** A column by its letters (`C`, `AA`). zh-CN: 以字母表示的列. */
    fun column(limits: SheetLimits, key: String = XlsxContract.KEY_COLUMN): Int? = string(key)?.let { Ranges.columnIndex(it, limits) }

    /** A 1-based sheet row (`from`, `to`, `row`, `rowStart`). zh-CN: 1 基的工作表行号. */
    fun row(key: String, limits: SheetLimits): Int? {
        val row = int(key) ?: return null
        if (row < 1) throw XlsxFailure.rangeInvalid("$key $row: rows count from 1")
        if (row > limits.maxRows) throw XlsxFailure.rangeInvalid("$key $row is beyond the last row ${limits.maxRows} of the format")
        return row
    }

    /**
     * The sheet a request addresses: `sheet` (name) or `sheetIndex` (1-based), never both; with neither, the first
     * visible sheet. Whether the sheet exists (`SHEET_NOT_FOUND`) is up to the workbook.
     * zh-CN: 请求所指的工作表: `sheet` (名称) 或 `sheetIndex` (1 基), 不能同时给出; 都没有时为第一个可见工作表. 工作表是否存在
     * (`SHEET_NOT_FOUND`) 由工作簿判断.
     */
    fun sheet(): SheetSelector {
        val name = string(XlsxContract.KEY_SHEET)
        val index = int(XlsxContract.KEY_SHEET_INDEX)
        return when {
            name != null && index != null -> throw XlsxFailure.invalid("${XlsxContract.KEY_SHEET} and ${XlsxContract.KEY_SHEET_INDEX} exclude each other")
            name != null -> {
                if (name.isEmpty()) throw XlsxFailure.invalid("${XlsxContract.KEY_SHEET} is empty")
                SheetSelector.Name(name)
            }
            index != null -> {
                if (index < 1) throw XlsxFailure.invalid("${XlsxContract.KEY_SHEET_INDEX} $index: sheets count from 1")
                SheetSelector.Index(index)
            }
            else -> SheetSelector.FirstVisible
        }
    }

    private inline fun <reified T : Any> typed(key: String, description: String): T? {
        val value = values[key] ?: return null
        return value as? T ?: throw XlsxFailure.invalid("$key must be $description, not ${value::class.java.simpleName}")
    }

}

sealed interface SheetSelector {

    data class Name(val name: String) : SheetSelector

    /** 1-based. zh-CN: 1 基. */
    data class Index(val index: Int) : SheetSelector

    data object FirstVisible : SheetSelector

}

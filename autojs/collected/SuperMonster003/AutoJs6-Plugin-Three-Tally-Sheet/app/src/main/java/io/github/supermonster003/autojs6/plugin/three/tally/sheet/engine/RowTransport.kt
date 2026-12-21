package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.InputStreamReader
import java.io.Reader
import java.nio.charset.CharacterCodingException
import java.nio.charset.CodingErrorAction
import java.nio.charset.StandardCharsets
import java.util.Date

/**
 * A date value of a row chunk, `{"$d": epochMillis}` on the wire (host contract "Row Chunks", roadmap D31). The
 * conversion between the instant and a cell serial lives in `CellDates` (appendix D Q7 (a)).
 * zh-CN: 行块中的日期值, 线上格式为 `{"$d": epochMillis}` (宿主契约 "Row Chunks", 路线图 D31). 时刻与单元格序列号之间的换算在
 * `CellDates` 中 (附录 D Q7 (a)).
 */
data class RowDate(val epochMillis: Double)

/** One row of a read and the sheet row it came from. zh-CN: 读取得到的一行及其所在的工作表行号. */
data class NumberedRow(val sheetRow: Int, val value: Any?)

/**
 * One encoded chunk: `rowStart` is the sheet row of its first row and `lastRow` that of its last one, so a paged read
 * answers `nextRow = lastRow + 1` even when blank rows were skipped.
 * zh-CN: 编码好的一块: `rowStart` 是第一行所在的工作表行号, `lastRow` 是最后一行的行号, 因此即使跳过了空行, 分页读取也能答复
 * `nextRow = lastRow + 1`.
 */
class RowChunk(val index: Int, val rowStart: Int, val rowCount: Int, val lastRow: Int, val bytes: ByteArray)

/**
 * The plugin half of the UTF-8 JSON row chunks of roadmap D31, matching the host's `RowTransport` (host contract
 * "Row Chunks"). The plugin encodes the rows it reads and decodes the rows the host sends for writing.
 *
 * Values: `null`, strings, booleans and finite numbers as JSON; integral numbers up to 2^53 - 1 without a fraction;
 * [RowDate] and `java.util.Date` as `{"$d": epochMillis}`; lists and arrays as JSON arrays; maps as JSON objects (cells
 * mode `CellDetail` objects, object rows). Decoding answers `List`, `LinkedHashMap`, `Double`, `String`, `Boolean`,
 * `null` and [RowDate]; only a value position is read as a date, so in an object row a column named `$d` is an
 * ordinary column, and `{"$d": n, ...}` with further members stays an object. Nesting is limited to
 * [MAX_VALUE_DEPTH] levels with the row as level 1, like the host.
 *
 * Errors: a value the encoder cannot write (NaN, infinities, other types) is a plugin defect and fails with
 * `INTERNAL`, so the cell codec of roadmap P2.2 maps such cells (for example a corrupt `NaN` value) before encoding;
 * malformed JSON or UTF-8 from the host fails with `INTERNAL`, a read failure with `IO_ERROR`, and a chunk above
 * `MAX_CHUNK_BYTES` with `LIMIT_EXCEEDED`.
 *
 * The codec is written by hand: the plugin ships no JSON library (the platform `org.json` and `android.util.JsonReader`
 * are stubs in JVM tests), and the format is small and fixed.
 *
 * zh-CN: 路线图 D31 的 UTF-8 JSON 行块的插件一侧, 与宿主 `RowTransport` 一致 (宿主契约 "Row Chunks"). 插件编码读出的行, 解码
 * 宿主为写入发来的行.
 * 值: `null`, 字符串, 布尔与有限数字按 JSON 原样; 不超过 2^53 - 1 的整数不带小数部分; [RowDate] 与 `java.util.Date` 为
 * `{"$d": epochMillis}`; List 与数组为 JSON 数组; Map 为 JSON 对象 (cells 模式的 `CellDetail` 对象, 对象行). 解码得到 `List`,
 * `LinkedHashMap`, `Double`, `String`, `Boolean`, `null` 与 [RowDate]; 只有值位置会解码为日期, 所以对象行中名为 `$d` 的列是普通
 * 列, 带其他成员的 `{"$d": n, ...}` 仍是对象. 嵌套最多 [MAX_VALUE_DEPTH] 层, 行本身算第 1 层, 与宿主相同.
 * 错误: 编码器无法写出的值 (NaN, 无穷大, 其他类型) 是插件缺陷, 报 `INTERNAL`, 因此路线图 P2.2 的单元格编解码要在编码前映射这类
 * 单元格 (例如损坏文件中的 `NaN` 值); 宿主发来的 JSON 或 UTF-8 格式错误报 `INTERNAL`, 读取失败报 `IO_ERROR`, 超过
 * `MAX_CHUNK_BYTES` 的块报 `LIMIT_EXCEEDED`.
 * 编解码器为手写: 插件不带 JSON 库 (平台的 `org.json` 与 `android.util.JsonReader` 在 JVM 测试中是桩), 且格式小而固定.
 */
object RowJson {

    const val MAX_VALUE_DEPTH = 64

    /** Largest integer a JavaScript number holds exactly. zh-CN: JavaScript 数字能精确表示的最大整数. */
    const val MAX_SAFE_INTEGER = 9_007_199_254_740_991L

    private val BACKSLASH: Char = 92.toChar()

    private const val HEX = "0123456789abcdef"

    fun encodeRow(row: Any?, sheetRow: Int): ByteArray {
        val text = StringBuilder(128)
        try {
            when {
                row == null -> throw InvalidValue("is null, not an array or an object")
                isArrayLike(row) -> writeArray(text, row, 1)
                row is Map<*, *> -> writeObject(text, row, 1)
                else -> throw InvalidValue("is ${describe(row)}, not an array or an object")
            }
        } catch (e: InvalidValue) {
            throw XlsxFailure.internal("row $sheetRow${e.path()} ${e.reason}")
        }
        return text.toString().toByteArray(StandardCharsets.UTF_8)
    }

    fun decode(bytes: ByteArray): List<Any?> = decode(ByteArrayInputStream(bytes))

    fun decode(bytes: ByteArray, chunkBytes: Int): List<Any?> {
        requireChunkBytes(chunkBytes)
        if (bytes.size < chunkBytes) throw XlsxFailure.io("the chunk holds ${bytes.size} bytes, fewer than the $chunkBytes announced")
        return decode(ByteArrayInputStream(bytes, 0, chunkBytes))
    }

    fun decode(input: InputStream): List<Any?> {
        val decoder = StandardCharsets.UTF_8.newDecoder()
            .onMalformedInput(CodingErrorAction.REPORT)
            .onUnmappableCharacter(CodingErrorAction.REPORT)
        return try {
            Parser(InputStreamReader(input, decoder)).chunk()
        } catch (e: CharacterCodingException) {
            throw malformed("the chunk is not valid UTF-8 (${e.javaClass.simpleName})")
        } catch (e: IOException) {
            throw XlsxFailure.io("cannot read the row chunk: ${e.message}", e)
        }
    }

    fun requireChunkBytes(chunkBytes: Int) {
        if (chunkBytes > XlsxContract.MAX_CHUNK_BYTES) {
            throw XlsxFailure.limitExceeded("a row chunk of $chunkBytes bytes is above the ${XlsxContract.MAX_CHUNK_BYTES} bytes ceiling")
        }
        if (chunkBytes < 2) throw malformed("chunkBytes is $chunkBytes")
    }

    // Encoding. zh-CN: 编码.

    private fun writeValue(out: StringBuilder, value: Any?, depth: Int) {
        when {
            value == null -> out.append("null")
            value is CharSequence -> writeString(out, value.toString())
            value is Char -> writeString(out, value.toString())
            value is Boolean -> out.append(value.toString())
            value is RowDate -> writeDate(out, value.epochMillis)
            value is Date -> writeDate(out, value.time.toDouble())
            value is Int || value is Long || value is Short || value is Byte || value is Double || value is Float ->
                writeNumber(out, (value as Number).toDouble())
            isArrayLike(value) -> writeArray(out, value, depth + 1)
            value is Map<*, *> -> writeObject(out, value, depth + 1)
            else -> throw InvalidValue("is ${describe(value)}, which a row chunk cannot carry")
        }
    }

    private fun writeNumber(out: StringBuilder, number: Double) {
        if (number.isNaN() || number.isInfinite()) throw InvalidValue("is $number; NaN and infinite numbers cannot be encoded")
        if (number == Math.floor(number) && Math.abs(number) <= MAX_SAFE_INTEGER) out.append(number.toLong()) else out.append(number.toString())
    }

    private fun writeDate(out: StringBuilder, millis: Double) {
        if (millis.isNaN() || millis.isInfinite()) throw InvalidValue("is an invalid date")
        out.append('{')
        writeString(out, XlsxContract.FIELD_DATE)
        out.append(':')
        writeNumber(out, millis)
        out.append('}')
    }

    private fun writeArray(out: StringBuilder, value: Any, depth: Int) {
        checkEncodeDepth(depth)
        out.append('[')
        var index = 0
        val items: Iterator<Any?> = when (value) {
            is Iterable<*> -> value.iterator()
            is Array<*> -> value.iterator()
            else -> throw InvalidValue("is ${describe(value)}, not an array")
        }
        for (item in items) {
            if (index > 0) out.append(',')
            try {
                writeValue(out, item, depth)
            } catch (e: InvalidValue) {
                throw e.at("[$index]")
            }
            index++
        }
        out.append(']')
    }

    private fun writeObject(out: StringBuilder, value: Map<*, *>, depth: Int) {
        checkEncodeDepth(depth)
        out.append('{')
        var first = true
        for ((key, item) in value) {
            key ?: continue
            if (!first) out.append(',')
            first = false
            writeString(out, key.toString())
            out.append(':')
            try {
                writeValue(out, item, depth)
            } catch (e: InvalidValue) {
                throw e.at("[\"$key\"]")
            }
        }
        out.append('}')
    }

    private fun writeString(out: StringBuilder, text: String) {
        out.append('"')
        var index = 0
        while (index < text.length) {
            val c = text[index]
            when {
                c == '"' || c == BACKSLASH -> out.append(BACKSLASH).append(c)
                c.code < 0x20 -> when (c.code) {
                    0x08 -> out.append(BACKSLASH).append('b')
                    0x09 -> out.append(BACKSLASH).append('t')
                    0x0A -> out.append(BACKSLASH).append('n')
                    0x0C -> out.append(BACKSLASH).append('f')
                    0x0D -> out.append(BACKSLASH).append('r')
                    else -> escapeUnit(out, c)
                }
                c.isHighSurrogate() && index + 1 < text.length && text[index + 1].isLowSurrogate() -> {
                    out.append(c).append(text[index + 1])
                    index++
                }
                // A lone surrogate has no UTF-8 form; the escape keeps it intact. zh-CN: 孤立代理项没有 UTF-8 形式, 用转义保留.
                c.isSurrogate() -> escapeUnit(out, c)
                else -> out.append(c)
            }
            index++
        }
        out.append('"')
    }

    private fun escapeUnit(out: StringBuilder, c: Char) {
        val code = c.code
        out.append(BACKSLASH).append('u')
            .append(HEX[(code shr 12) and 0xF]).append(HEX[(code shr 8) and 0xF])
            .append(HEX[(code shr 4) and 0xF]).append(HEX[code and 0xF])
    }

    private fun checkEncodeDepth(depth: Int) {
        if (depth > MAX_VALUE_DEPTH) throw InvalidValue("is nested deeper than $MAX_VALUE_DEPTH levels")
    }

    private fun isArrayLike(value: Any): Boolean = value is Iterable<*> || value is Array<*>

    private fun describe(value: Any): String = when (value) {
        is CharSequence -> "a string"
        is Number -> "a number of type ${value.javaClass.simpleName}"
        is Boolean -> "a boolean"
        else -> "a value of type " + value.javaClass.simpleName.ifEmpty { value.javaClass.name }
    }

    private class InvalidValue(val reason: String) : RuntimeException(reason, null, false, false) {
        private val segments = ArrayList<String>()
        fun at(segment: String): InvalidValue = apply { segments += segment }
        fun path(): String = segments.asReversed().joinToString("")
    }

    // Decoding. zh-CN: 解码.

    private fun malformed(detail: String) = XlsxFailure.internal("malformed row chunk: $detail")

    private class Parser(private val reader: Reader) {

        private val buffer = CharArray(8192)

        private var limit = 0

        private var position = 0

        private var consumed = 0L

        fun chunk(): List<Any?> {
            skipWhitespace()
            if (peek() != '['.code) throw malformed("a row chunk must be a JSON array")
            next()
            val rows = ArrayList<Any?>()
            skipWhitespace()
            if (peek() == ']'.code) {
                next()
            } else {
                while (true) {
                    skipWhitespace()
                    rows.add(when (peek()) {
                        '['.code -> array(1)
                        '{'.code -> obj(1, rowLevel = true)
                        else -> throw malformed("row ${rows.size} of the chunk is neither an array nor an object")
                    })
                    if (separator(']') == ']') break
                }
            }
            skipWhitespace()
            if (peek() != -1) throw malformed("data follows the row array at offset ${offset()}")
            return rows
        }

        private fun value(depth: Int): Any? {
            skipWhitespace()
            return when (val c = peek()) {
                'n'.code -> literal("null", null)
                't'.code -> literal("true", true)
                'f'.code -> literal("false", false)
                '"'.code -> string()
                '['.code -> array(depth + 1)
                '{'.code -> obj(depth + 1, rowLevel = false)
                -1 -> throw malformed("the chunk ends inside a value")
                else -> if (c == '-'.code || c in '0'.code..'9'.code) number() else throw malformed("unexpected character at offset ${offset()}")
            }
        }

        private fun array(depth: Int): List<Any?> {
            checkDepth(depth)
            next()
            val items = ArrayList<Any?>()
            skipWhitespace()
            if (peek() == ']'.code) {
                next()
                return items
            }
            while (true) {
                items.add(value(depth))
                if (separator(']') == ']') return items
            }
        }

        private fun obj(depth: Int, rowLevel: Boolean): Any {
            checkDepth(depth)
            next()
            val entries = LinkedHashMap<String, Any?>()
            skipWhitespace()
            if (peek() == '}'.code) {
                next()
                return entries
            }
            var first = true
            while (true) {
                skipWhitespace()
                if (peek() != '"'.code) throw malformed("an object key must be a string at offset ${offset()}")
                val name = string()
                skipWhitespace()
                if (next() != ':'.code) throw malformed("a colon must follow an object key at offset ${offset()}")
                skipWhitespace()
                val c = peek()
                if (first && !rowLevel && name == XlsxContract.FIELD_DATE && (c == '-'.code || c in '0'.code..'9'.code)) {
                    val millis = number()
                    skipWhitespace()
                    if (peek() == '}'.code) {
                        next()
                        return RowDate(millis)
                    }
                    entries[name] = millis
                } else {
                    entries[name] = value(depth)
                }
                first = false
                if (separator('}') == '}') return entries
            }
        }

        /** Reads `,` or [close] after a member; answers the character read. zh-CN: 读取成员后的 `,` 或 [close]. */
        private fun separator(close: Char): Char {
            skipWhitespace()
            return when (val c = next()) {
                ','.code -> ','
                close.code -> close
                -1 -> throw malformed("the chunk ends before '$close'")
                else -> throw malformed("expected ',' or '$close' at offset ${offset() - 1}, found '${c.toChar()}'")
            }
        }

        private fun string(): String {
            next()
            val text = StringBuilder()
            while (true) {
                val c = next()
                when {
                    c == -1 -> throw malformed("the chunk ends inside a string")
                    c == '"'.code -> return text.toString()
                    c == BACKSLASH.code -> text.append(escape())
                    c < 0x20 -> throw malformed("a control character inside a string at offset ${offset() - 1}")
                    else -> text.append(c.toChar())
                }
            }
        }

        private fun escape(): Char = when (val c = next()) {
            '"'.code -> '"'
            BACKSLASH.code -> BACKSLASH
            '/'.code -> '/'
            'b'.code -> 8.toChar()
            'f'.code -> 12.toChar()
            'n'.code -> 10.toChar()
            'r'.code -> 13.toChar()
            't'.code -> 9.toChar()
            'u'.code -> {
                var code = 0
                repeat(4) {
                    val digit = Character.digit(next(), 16)
                    if (digit < 0) throw malformed("a broken unicode escape at offset ${offset() - 1}")
                    code = code * 16 + digit
                }
                code.toChar()
            }
            else -> throw malformed("an invalid escape at offset ${offset() - 1}" + if (c >= 0) " ('${c.toChar()}')" else "")
        }

        private fun number(): Double {
            val text = StringBuilder()
            if (peek() == '-'.code) text.append(next().toChar())
            if (peek() == '0'.code) text.append(next().toChar()) else digits(text)
            if (peek() == '.'.code) {
                text.append(next().toChar())
                digits(text)
            }
            if (peek() == 'e'.code || peek() == 'E'.code) {
                text.append(next().toChar())
                if (peek() == '+'.code || peek() == '-'.code) text.append(next().toChar())
                digits(text)
            }
            val value = text.toString().toDouble()
            if (value.isInfinite()) throw malformed("the number $text is out of range")
            return value
        }

        private fun digits(text: StringBuilder) {
            if (peek() !in '0'.code..'9'.code) throw malformed("a digit is expected at offset ${offset()}")
            while (peek() in '0'.code..'9'.code) text.append(next().toChar())
        }

        private fun literal(word: String, value: Any?): Any? {
            for (expected in word) {
                if (next() != expected.code) throw malformed("expected '$word' at offset ${offset() - 1}")
            }
            return value
        }

        private fun checkDepth(depth: Int) {
            if (depth > MAX_VALUE_DEPTH) throw malformed("values are nested deeper than $MAX_VALUE_DEPTH levels")
        }

        private fun skipWhitespace() {
            while (true) {
                when (peek()) {
                    0x20, 0x09, 0x0A, 0x0D -> next()
                    else -> return
                }
            }
        }

        private fun fill(): Boolean {
            if (position < limit) return true
            consumed += limit
            position = 0
            limit = reader.read(buffer, 0, buffer.size).coerceAtLeast(0)
            return limit > 0
        }

        private fun peek(): Int = if (fill()) buffer[position].code else -1

        private fun next(): Int = if (fill()) buffer[position++].code else -1

        /** Characters (UTF-16 units) consumed so far. zh-CN: 已读取的字符数 (UTF-16 单元). */
        private fun offset(): Long = consumed + position

    }

}

/**
 * Packs encoded rows into chunks like the host's `RowChunker` (host contract "Row Chunks"): a chunk closes at
 * [maxRows] rows or before the row that would take it past [maxBytes]; a single row above [maxBytes] travels alone;
 * a single row above [hardLimit] fails with `LIMIT_EXCEEDED`.
 * zh-CN: 与宿主 `RowChunker` 一样把编码后的行装入块 (宿主契约 "Row Chunks"): 满 [maxRows] 行或下一行会使块超过 [maxBytes] 时收块;
 * 单行超过 [maxBytes] 时单独成块; 单行超过 [hardLimit] 报 `LIMIT_EXCEEDED`.
 */
class RowChunker(
    private val rows: Iterator<NumberedRow>,
    private val maxRows: Int = XlsxContract.ROW_CHUNK_ROWS,
    private val maxBytes: Int = XlsxContract.ROW_CHUNK_BYTES,
    private val hardLimit: Int = XlsxContract.MAX_CHUNK_BYTES,
    firstIndex: Int = 0,
) : Iterator<RowChunk> {

    private class Encoded(val sheetRow: Int, val bytes: ByteArray)

    private var pending: Encoded? = null

    private var chunkIndex = firstIndex

    init {
        require(maxRows >= 1 && maxBytes >= 2 && hardLimit >= maxBytes) { "chunk limits $maxRows rows, $maxBytes / $hardLimit bytes" }
    }

    override fun hasNext(): Boolean = pending != null || rows.hasNext()

    override fun next(): RowChunk {
        if (!hasNext()) throw NoSuchElementException()
        val output = ByteArrayOutputStream()
        output.write('['.code)
        var count = 0
        var size = 2
        var rowStart = 0
        var lastRow = 0
        while (count < maxRows) {
            val row = pending ?: if (rows.hasNext()) encodeNext() else break
            pending = null
            if (count == 0) {
                if (row.bytes.size + 2 > hardLimit) {
                    throw XlsxFailure.limitExceeded("row ${row.sheetRow} encodes to ${row.bytes.size} bytes, above the $hardLimit bytes ceiling of one chunk")
                }
                rowStart = row.sheetRow
            } else if (size + 1 + row.bytes.size > maxBytes) {
                pending = row
                break
            } else {
                output.write(','.code)
                size += 1
            }
            output.write(row.bytes)
            size += row.bytes.size
            lastRow = row.sheetRow
            count++
        }
        output.write(']'.code)
        return RowChunk(chunkIndex++, rowStart, count, lastRow, output.toByteArray())
    }

    private fun encodeNext(): Encoded {
        val row = rows.next()
        return Encoded(row.sheetRow, RowJson.encodeRow(row.value, row.sheetRow))
    }

}

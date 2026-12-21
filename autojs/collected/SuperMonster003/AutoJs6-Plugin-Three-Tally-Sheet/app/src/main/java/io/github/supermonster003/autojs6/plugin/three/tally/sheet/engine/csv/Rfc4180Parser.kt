package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.Closeable
import java.io.Reader

/**
 * A streaming RFC 4180 parser (roadmap D16, P2.6): fields separated by [delimiter], records ended by CRLF, LF or CR,
 * fields in double quotes may hold delimiters and line breaks, `""` inside quotes is one quote. It is lenient the way
 * Excel is: a quote inside an unquoted field is a plain character, text after a closing quote is appended to the
 * field, and a quote left open at the end of the input closes there (counted in [warnings]). Records may have any
 * number of fields; the reading side pads the missing ones with null.
 *
 * Every record is one sheet row: [next] answers the fields of the next record and [row] its 1-based number. An empty
 * line answers an empty list, so row numbers stay in step with the lines of the file. A field longer than
 * `MAX_CHUNK_BYTES` characters (an unclosed quote over a large file, mostly) fails with `LIMIT_EXCEEDED` instead of
 * running out of memory; so do more rows or columns than an xlsx sheet holds.
 *
 * zh-CN: 流式 RFC 4180 解析器 (路线图 D16, P2.6): 字段以 [delimiter] 分隔, 记录以 CRLF, LF 或 CR 结束, 双引号内的字段可以含分隔符
 * 与换行, 引号内的 `""` 表示一个引号. 与 Excel 一样宽松: 未加引号字段中的引号是普通字符, 闭合引号后的文本接到字段末尾, 到输入
 * 结束仍未闭合的引号在该处闭合 (计入 [warnings]). 记录的字段数不限; 读取一侧用 null 补齐缺少的字段. 每条记录是一行: [next] 回答
 * 下一条记录的字段, [row] 为其 1 基行号. 空行回答空列表, 使行号与文件的行保持一致. 长于 `MAX_CHUNK_BYTES` 个字符的字段 (多半是
 * 大文件中未闭合的引号) 报 `LIMIT_EXCEEDED`, 而不是耗尽内存; 行数或列数超过 xlsx 工作表上限时同样如此.
 */
class Rfc4180Parser(
    private val reader: Reader,
    val delimiter: Char,
    private val limits: SheetLimits = SheetLimits.XLSX,
    private val maxFieldChars: Int = XlsxContract.MAX_CHUNK_BYTES,
) : Closeable {

    private val buffer = CharArray(BUFFER_CHARS)
    private var length = 0
    private var position = 0
    private var ended = false
    private val field = StringBuilder()

    /** The 1-based row of the record [next] answered last, 0 before the first. zh-CN: [next] 最近回答的记录的 1 基行号, 首条之前为 0. */
    var row: Int = 0
        private set

    /** Quotes left open at the end of the input. zh-CN: 到输入结束仍未闭合的引号数. */
    var warnings: Int = 0
        private set

    init {
        require(delimiter != '"' && delimiter != '\r' && delimiter != '\n') { "invalid delimiter" }
    }

    /**
     * The fields of the next record, an empty list for an empty line, null at the end of the input.
     * zh-CN: 下一条记录的字段, 空行为空列表, 输入结束时为 null.
     */
    fun next(): List<String>? {
        if (!fill()) return null
        if (row >= limits.maxRows) throw XlsxFailure.limitExceeded("the text has more than ${limits.maxRows} rows")
        row++
        val fields = ArrayList<String>()
        if (lineBreak()) return fields
        while (true) {
            readField()
            if (fields.size >= limits.maxColumns) throw XlsxFailure.limitExceeded("row $row has more than ${limits.maxColumns} fields").at(null, "$row")
            fields += field.toString()
            if (!fill()) return fields
            val c = buffer[position]
            if (c == delimiter) {
                position++
                if (!fill()) {
                    fields += ""
                    return fields
                }
                continue
            }
            // A line break (readField stops only at a delimiter, a line break or the end). zh-CN: 换行 (readField 只停在分隔符, 换行或结尾).
            lineBreak()
            return fields
        }
    }

    override fun close() {
        reader.close()
    }

    /** Consumes a line break at the position; true when there was one. zh-CN: 消耗当前位置的换行; 有换行时为 true. */
    private fun lineBreak(): Boolean {
        val c = buffer[position]
        if (c == '\n') {
            position++
            return true
        }
        if (c == '\r') {
            position++
            if (fill() && buffer[position] == '\n') position++
            return true
        }
        return false
    }

    private fun readField() {
        field.setLength(0)
        if (!fill()) return
        if (buffer[position] != '"') {
            readPlain()
            return
        }
        position++
        while (true) {
            if (!fill()) {
                warnings++
                return
            }
            // Copy the run up to the next quote at once. zh-CN: 一次复制到下一个引号之前的整段.
            val start = position
            while (position < length && buffer[position] != '"') position++
            append(start, position)
            if (position == length) continue
            position++
            if (fill() && buffer[position] == '"') {
                field.append('"')
                position++
                continue
            }
            // The closing quote; any text up to the delimiter joins the field. zh-CN: 闭合引号; 到分隔符为止的文本并入字段.
            readPlain()
            return
        }
    }

    private fun readPlain() {
        while (fill()) {
            val start = position
            while (position < length) {
                val c = buffer[position]
                if (c == delimiter || c == '\n' || c == '\r') break
                position++
            }
            append(start, position)
            if (position < length) return
        }
    }

    private fun append(start: Int, end: Int) {
        if (end <= start) return
        if (field.length + (end - start) > maxFieldChars) {
            throw XlsxFailure.limitExceeded("a field of row $row is longer than $maxFieldChars characters; check for an unclosed quote").at(null, "$row")
        }
        field.appendRange(buffer, start, end)
    }

    /** Makes sure a character is buffered; false at the end. zh-CN: 确保缓冲区里有字符; 到结尾时为 false. */
    private fun fill(): Boolean {
        if (position < length) return true
        if (ended) return false
        while (true) {
            val count = reader.read(buffer, 0, buffer.size)
            if (count < 0) {
                ended = true
                length = 0
                position = 0
                return false
            }
            if (count > 0) {
                length = count
                position = 0
                return true
            }
        }
    }

    companion object {

        private const val BUFFER_CHARS = 16 * 1024

    }

}

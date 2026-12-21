package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv

import java.io.BufferedWriter
import java.io.Closeable
import java.io.OutputStream
import java.io.OutputStreamWriter
import java.nio.charset.Charset
import java.nio.charset.CharsetEncoder
import java.nio.charset.CodingErrorAction

/**
 * Writes RFC 4180 csv (roadmap D16, P2.6). A field is quoted when [quoteAll] is set or it holds the delimiter, a quote,
 * a line break or leading / trailing white space; quotes inside are doubled; records end with [lineEnd] (CRLF by
 * default). With [bom] a Unicode encoding starts with its byte order mark (UTF-8 by default, so Excel opens the file
 * without mojibake); a plain `UTF-16` writes UTF-16LE with a mark, as Excel does. A character the encoding cannot hold
 * becomes `?` and counts in [replaced]. A null field is empty and never quoted.
 * zh-CN: 写出 RFC 4180 csv (路线图 D16, P2.6). 设置 [quoteAll], 或字段含分隔符, 引号, 换行或首尾空白时加引号; 字段内的引号加倍;
 * 记录以 [lineEnd] 结束 (默认 CRLF). [bom] 时 Unicode 编码以字节顺序标记开头 (默认 UTF-8, 使 Excel 打开不乱码); 普通的 `UTF-16`
 * 与 Excel 一样写为带标记的 UTF-16LE. 编码无法容纳的字符写为 `?` 并计入 [replaced]. null 字段为空且不加引号.
 */
class CsvWriter(
    output: OutputStream,
    charset: Charset = Charsets.UTF_8,
    val delimiter: Char = ',',
    bom: Boolean = true,
    private val quoteAll: Boolean = false,
    private val lineEnd: String = CRLF,
) : Closeable {

    val charset: Charset = if (charset.name().equals("UTF-16", ignoreCase = true)) Charsets.UTF_16LE else charset

    /** The mark written first, if any. zh-CN: 首先写出的标记 (如果有). */
    val bomWritten: Boolean

    /** Characters replaced by `?`. zh-CN: 被替换为 `?` 的字符数. */
    var replaced: Int = 0
        private set

    /** Records written. zh-CN: 已写出的记录数. */
    var records: Long = 0
        private set

    private val unicode = this.charset.name().uppercase().startsWith("UTF-")

    private val check: CharsetEncoder? = if (unicode) null else this.charset.newEncoder()

    private val writer: BufferedWriter

    init {
        require(delimiter != '"' && delimiter != '\r' && delimiter != '\n') { "invalid delimiter" }
        val forceBom = charset.name().equals("UTF-16", ignoreCase = true)
        val mark = when (this.charset) {
            Charsets.UTF_8 -> byteArrayOf(0xEF.toByte(), 0xBB.toByte(), 0xBF.toByte())
            Charsets.UTF_16LE -> byteArrayOf(0xFF.toByte(), 0xFE.toByte())
            Charsets.UTF_16BE -> byteArrayOf(0xFE.toByte(), 0xFF.toByte())
            else -> null
        }
        bomWritten = mark != null && (bom || forceBom)
        if (bomWritten) output.write(mark)
        val encoder = this.charset.newEncoder()
            .onMalformedInput(CodingErrorAction.REPLACE)
            .onUnmappableCharacter(CodingErrorAction.REPLACE)
        if (encoder.canEncode('?')) encoder.replaceWith("?".toByteArray(this.charset))
        writer = BufferedWriter(OutputStreamWriter(output, encoder), 64 * 1024)
    }

    fun writeRecord(fields: List<String?>) {
        fields.forEachIndexed { index, field ->
            if (index > 0) writer.write(delimiter.code)
            if (field != null) writeField(field)
        }
        writer.write(lineEnd)
        records++
    }

    fun flush() {
        writer.flush()
    }

    override fun close() {
        writer.close()
    }

    private fun writeField(raw: String) {
        val field = encodable(raw)
        if (quoteAll || needsQuotes(field)) {
            writer.write('"'.code)
            var start = 0
            while (true) {
                val quote = field.indexOf('"', start)
                if (quote < 0) {
                    writer.write(field, start, field.length - start)
                    break
                }
                writer.write(field, start, quote + 1 - start)
                writer.write('"'.code)
                start = quote + 1
            }
            writer.write('"'.code)
        } else {
            writer.write(field)
        }
    }

    private fun needsQuotes(field: String): Boolean {
        if (field.isEmpty()) return false
        if (field[0] == ' ' || field[0] == '\t' || field[field.length - 1] == ' ' || field[field.length - 1] == '\t') return true
        for (c in field) {
            if (c == delimiter || c == '"' || c == '\r' || c == '\n') return true
        }
        return false
    }

    private fun encodable(field: String): String {
        val encoder = check ?: return field
        if (encoder.canEncode(field)) return field
        val text = StringBuilder(field.length)
        var i = 0
        while (i < field.length) {
            val point = field.codePointAt(i)
            val length = Character.charCount(point)
            val unit = field.substring(i, i + length)
            if (encoder.canEncode(unit)) text.append(unit) else {
                text.append('?')
                replaced++
            }
            i += length
        }
        return text.toString()
    }

    companion object {

        const val CRLF = "\r\n"

        /** A line end a request names: `CRLF`, `LF` or `CR` in any case. zh-CN: 请求指定的行尾: 任意大小写的 `CRLF`, `LF` 或 `CR`. */
        fun lineEnd(name: String?): String? = when (name?.uppercase()) {
            null -> null
            "CRLF" -> CRLF
            "LF" -> "\n"
            "CR" -> "\r"
            else -> null
        }

    }

}

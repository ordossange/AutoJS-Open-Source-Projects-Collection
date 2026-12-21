package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.ByteArrayInputStream
import java.io.FilterInputStream
import java.io.InputStream
import java.io.InputStreamReader
import java.io.Reader
import java.io.SequenceInputStream
import java.nio.ByteBuffer
import java.nio.CharBuffer
import java.nio.charset.CodingErrorAction

/**
 * How a csv / tsv text is written: its [encoding] and [delimiter], with the confidence of the delimiter guess
 * ([delimiterConfidence], 1 when the request named it).
 * zh-CN: csv / tsv 文本的写法: 编码 [encoding] 与分隔符 [delimiter], 以及分隔符猜测的把握 ([delimiterConfidence], 请求指定时为 1).
 */
class CsvDialect(val encoding: DetectedEncoding, val delimiter: Char, val delimiterConfidence: Double) {

    fun document(format: String): LinkedHashMap<String, Any?> = linkedMapOf(
        "format" to format,
        "encoding" to encoding.name,
        "delimiter" to delimiter.toString(),
        "hasBom" to encoding.hasBom,
        "confidence" to encoding.confidence,
        "delimiterConfidence" to delimiterConfidence,
    )

}

/**
 * How csv fields become cells (roadmap D35): with [numbers] a plain decimal number of at most 15 significant digits and
 * without extra leading zeros becomes a number; with [booleans] `TRUE` / `FALSE` in any case become booleans; an empty
 * field is no cell.
 * zh-CN: csv 字段如何成为单元格 (路线图 D35): [numbers] 时, 不超过 15 位有效数字且没有多余前导零的普通十进制数成为数字;
 * [booleans] 时, 任意大小写的 `TRUE` / `FALSE` 成为布尔; 空字段不成为单元格.
 */
data class CsvParse(val numbers: Boolean = true, val booleans: Boolean = false) {

    fun cell(column: Int, text: String): CellData? {
        if (text.isEmpty()) return null
        if (numbers) CsvText.number(text)?.let { return CellData.number(column, it, 0, null, false) }
        if (booleans) {
            if (text.equals("TRUE", ignoreCase = true)) return CellData.boolean(column, true)
            if (text.equals("FALSE", ignoreCase = true)) return CellData.boolean(column, false)
        }
        return CellData.string(column, text)
    }

}

/**
 * Sampling, dialect detection and decoding of csv / tsv input (roadmap D16, P2.6).
 * zh-CN: csv / tsv 输入的采样, 写法探测与解码 (路线图 D16, P2.6).
 */
object CsvText {

    const val MAX_SIGNIFICANT_DIGITS = 15

    // Character classes instead of escapes keep the pattern free of backslashes. zh-CN: 用字符类代替转义, 模式中不含反斜杠.
    private val NUMBER = Regex("-?(0|[1-9][0-9]*)([.][0-9]+)?([eE][-+]?[0-9]+)?")

    /** The number a csv field stands for under `parseNumbers`, or null. zh-CN: `parseNumbers` 下 csv 字段表示的数字, 或 null. */
    fun number(text: String): Double? {
        if (text.length > 64 || !NUMBER.matches(text)) return null
        val mantissa = text.removePrefix("-").substringBefore('e').substringBefore('E').replace(".", "")
        val significant = mantissa.trimStart('0').length.coerceAtLeast(1)
        if (significant > MAX_SIGNIFICANT_DIGITS) return null
        val value = text.toDoubleOrNull() ?: return null
        return if (value.isFinite()) value else null
    }

    /** The default delimiter of a format: tab for tsv, else the comma. zh-CN: 格式的默认分隔符: tsv 为 tab, 其余为逗号. */
    fun defaultDelimiter(format: String?): Char = if (format == XlsxContract.FORMAT_TSV) DelimiterSniffer.TAB else ','

    /**
     * A delimiter a request names: one character other than a quote or a line break; `\t` written out also means tab.
     * zh-CN: 请求指定的分隔符: 引号与换行以外的单个字符; 写作 `\t` 两个字符时也表示 tab.
     */
    fun delimiter(text: String): Char {
        val value = if (text.length == 2 && text[0].code == 92 && text[1] == 't') DelimiterSniffer.TAB.toString() else text
        if (value.length != 1 || value[0] == '"' || value[0] == '\r' || value[0] == '\n') {
            throw XlsxFailure.invalid("the delimiter must be one character other than a quote or a line break")
        }
        return value[0]
    }

    /**
     * Reads up to [EncodingDetector.SAMPLE_BYTES] bytes of [input] and answers the sample with a stream that replays it
     * before the rest, so pipes work as well as files.
     * zh-CN: 读取 [input] 至多 [EncodingDetector.SAMPLE_BYTES] 字节, 回答样本以及先重放样本再接续其余部分的流, 因此管道与文件都可用.
     */
    fun sample(input: InputStream): Sample {
        val buffer = ByteArray(EncodingDetector.SAMPLE_BYTES)
        var length = 0
        while (length < buffer.size) {
            val count = input.read(buffer, length, buffer.size - length)
            if (count < 0) break
            length += count
        }
        val complete = length < buffer.size || run {
            // Peek one more byte to know whether the sample is the whole input. zh-CN: 多读一字节以判断样本是否就是全部输入.
            val next = input.read()
            if (next < 0) true else {
                return Sample(buffer, length, false, SequenceInputStream(ByteArrayInputStream(buffer, 0, length), SequenceInputStream(ByteArrayInputStream(byteArrayOf(next.toByte())), input)))
            }
        }
        return Sample(buffer, length, complete, SequenceInputStream(ByteArrayInputStream(buffer, 0, length), input))
    }

    class Sample(val bytes: ByteArray, val length: Int, val complete: Boolean, val stream: InputStream)

    /**
     * The dialect of [sample]: the named [encoding] or the detected one, the named [delimiter] or the sniffed one (the
     * format default when sniffing finds none).
     * zh-CN: [sample] 的写法: 指定的 [encoding] 或探测结果, 指定的 [delimiter] 或嗅探结果 (嗅探无结果时用格式默认值).
     */
    fun dialect(sample: Sample, format: String?, encoding: String?, delimiter: String?): CsvDialect {
        val detected = if (encoding.isNullOrBlank()) {
            EncodingDetector.detect(sample.bytes, sample.length, sample.complete)
        } else {
            EncodingDetector.named(EncodingDetector.forName(encoding), sample.bytes, sample.length)
        }
        if (!delimiter.isNullOrEmpty()) return CsvDialect(detected, delimiter(delimiter), 1.0)
        val text = decodeSample(sample, detected)
        val candidates = if (format == XlsxContract.FORMAT_TSV) listOf(DelimiterSniffer.TAB) + (DelimiterSniffer.CANDIDATES - DelimiterSniffer.TAB) else DelimiterSniffer.CANDIDATES
        val sniffed = DelimiterSniffer.sniff(text, sample.complete, candidates)
        return if (sniffed.confidence > 0) CsvDialect(detected, sniffed.delimiter, sniffed.confidence) else CsvDialect(detected, defaultDelimiter(format), 0.0)
    }

    /** A decoding reader over [stream] that skips the mark. zh-CN: [stream] 上跳过标记的解码读取器. */
    fun reader(stream: InputStream, encoding: DetectedEncoding): Reader {
        var skip = encoding.bomLength
        while (skip > 0) {
            val skipped = stream.skip(skip.toLong())
            if (skipped <= 0) {
                if (stream.read() < 0) break
                skip--
            } else skip -= skipped.toInt()
        }
        val decoder = encoding.charset.newDecoder()
            .onMalformedInput(CodingErrorAction.REPLACE)
            .onUnmappableCharacter(CodingErrorAction.REPLACE)
        return InputStreamReader(stream, decoder).buffered(64 * 1024)
    }

    private fun decodeSample(sample: Sample, encoding: DetectedEncoding): String {
        val decoder = encoding.charset.newDecoder()
            .onMalformedInput(CodingErrorAction.REPLACE)
            .onUnmappableCharacter(CodingErrorAction.REPLACE)
        val bom = encoding.bomLength.coerceAtMost(sample.length)
        val output = CharBuffer.allocate(sample.length + 16)
        decoder.decode(ByteBuffer.wrap(sample.bytes, bom, sample.length - bom), output, sample.complete)
        if (sample.complete) decoder.flush(output)
        output.flip()
        return output.toString()
    }

}

/** Counts the bytes read through it, for progress. zh-CN: 统计经过它读取的字节数, 用于进度. */
class CountingInputStream(input: InputStream) : FilterInputStream(input) {

    @Volatile
    var count: Long = 0L
        private set

    override fun read(): Int = super.read().also { if (it >= 0) count++ }

    override fun read(b: ByteArray, off: Int, len: Int): Int = super.read(b, off, len).also { if (it > 0) count += it }

    override fun skip(n: Long): Long = super.skip(n).also { if (it > 0) count += it }

    override fun markSupported(): Boolean = false

}

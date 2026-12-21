package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.mozilla.universalchardet.UniversalDetector
import java.nio.ByteBuffer
import java.nio.CharBuffer
import java.nio.charset.Charset
import java.nio.charset.CodingErrorAction
import java.nio.charset.IllegalCharsetNameException
import java.nio.charset.UnsupportedCharsetException

/**
 * The encoding of a text file: [charset], the canonical [name] answered to scripts, the length of the byte order mark
 * to skip ([bomLength], 0 without one) and how sure the detector is ([confidence], 0 to 1).
 * zh-CN: 文本文件的编码: [charset], 回答给脚本的规范名 [name], 需跳过的字节顺序标记长度 ([bomLength], 没有时为 0), 以及探测的
 * 把握 ([confidence], 0 到 1).
 */
class DetectedEncoding(val charset: Charset, val name: String, val bomLength: Int, val confidence: Double) {

    val hasBom: Boolean get() = bomLength > 0

}

/**
 * Detects the encoding of csv / tsv text (roadmap D16, D72, P2.6) in this order: a byte order mark (UTF-8, UTF-16LE /
 * BE), UTF-16 without a mark by the share of zero bytes, strict UTF-8 validation of the sample (pure ASCII counts as
 * UTF-8), juniversalchardet (GB18030 for GBK text, Big5, Shift_JIS, windows-125x and so on), and finally the default csv
 * encoding of [defaultEncoding] (roadmap appendix D Q42 (b)): a sample that gets this far is not valid UTF-8, so reading
 * it as UTF-8 cannot be right, and juniversalchardet gives no answer for short text (a GB18030 file of 27 bytes).
 *
 * Confidence: 1 for a mark or pure ASCII, 0.99 for valid UTF-8 with other characters, 0.9 for UTF-16 by zero bytes,
 * 0.8 for a juniversalchardet answer, 0.2 for the default encoding.
 *
 * zh-CN: 按以下顺序探测 csv / tsv 文本的编码 (路线图 D16, D72, P2.6): 字节顺序标记 (UTF-8, UTF-16LE / BE), 按零字节比例识别
 * 不带标记的 UTF-16, 对样本做严格 UTF-8 校验 (纯 ASCII 视为 UTF-8), juniversalchardet (GBK 文本得到 GB18030, 以及 Big5, Shift_JIS,
 * windows-125x 等), 最后回落为 [defaultEncoding] 给出的默认 csv 编码 (路线图附录 D Q42 (b)): 走到这一步的样本不是合法的 UTF-8,
 * 按 UTF-8 读取必然出错, 而 juniversalchardet 对很短的文本 (27 字节的 GB18030 文件) 不给结论. 把握: 标记或纯 ASCII 为 1, 含其他字符的
 * 有效 UTF-8 为 0.99, 按零字节识别的 UTF-16 为 0.9, juniversalchardet 的结果为 0.8, 默认编码为 0.2.
 */
object EncodingDetector {

    /** Bytes of the sample the detectors look at. zh-CN: 探测所看的样本字节数. */
    const val SAMPLE_BYTES = 64 * 1024

    const val CONFIDENCE_CERTAIN = 1.0
    const val CONFIDENCE_UTF8 = 0.99
    const val CONFIDENCE_UTF16 = 0.9
    const val CONFIDENCE_CHARDET = 0.8
    const val CONFIDENCE_FALLBACK = 0.2

    /** The default csv encoding until the settings page has one (roadmap D41). zh-CN: 设置页提供之前的默认 csv 编码 (路线图 D41). */
    val GB18030: Charset = Charset.forName("GB18030")

    /**
     * Where the encoding of a sample that is not valid UTF-8 and that juniversalchardet cannot place comes from: the
     * default csv encoding of the settings page (roadmap D41, appendix D Q42 (b)). It answers [GB18030] until P4.1 makes
     * the setting and replaces this source with one that reads it; a source that fails falls back to [GB18030] too. An
     * `encoding` named by the request does not come here.
     * zh-CN: 样本不是合法 UTF-8 且 juniversalchardet 无法判断时所用编码的来源: 设置页的默认 csv 编码 (路线图 D41, 附录 D Q42 (b)).
     * P4.1 做出设置项之前它返回 [GB18030], 届时换成读取设置项的来源; 来源出错时同样回落 [GB18030]. 请求指定的 `encoding` 不经过这里.
     */
    @Volatile
    var defaultEncoding: () -> Charset = { GB18030 }

    /**
     * [complete] tells that [sample] holds the whole file, so a truncated multi-byte sequence at its end is an error
     * rather than the cut of the sample. UTF-16 without a byte order mark is looked for before UTF-8: its Latin text is
     * valid UTF-8 byte by byte, zeros included.
     * zh-CN: [complete] 表示 [sample] 是整个文件, 因此末尾不完整的多字节序列是错误, 而不是样本截断造成的. 无字节顺序标记的 UTF-16
     * 先于 UTF-8 判断: 其中的拉丁文本逐字节看 (包括零字节) 也是合法的 UTF-8.
     */
    fun detect(sample: ByteArray, length: Int = sample.size, complete: Boolean = false): DetectedEncoding {
        bom(sample, length)?.let { return it }
        utf16ByZeros(sample, length)?.let { return it }
        if (isAscii(sample, length)) return DetectedEncoding(Charsets.UTF_8, "UTF-8", 0, CONFIDENCE_CERTAIN)
        if (isUtf8(sample, length, complete)) return DetectedEncoding(Charsets.UTF_8, "UTF-8", 0, CONFIDENCE_UTF8)
        chardet(sample, length)?.let { return it }
        val fallback = runCatching(defaultEncoding).getOrDefault(GB18030)
        return DetectedEncoding(fallback, fallback.name(), 0, CONFIDENCE_FALLBACK)
    }

    /** The byte order mark at the start of [sample], if any. zh-CN: [sample] 开头的字节顺序标记 (如果有). */
    fun bom(sample: ByteArray, length: Int = sample.size): DetectedEncoding? {
        fun at(i: Int) = if (i < length) sample[i].toInt() and 0xFF else -1
        return when {
            at(0) == 0xEF && at(1) == 0xBB && at(2) == 0xBF -> DetectedEncoding(Charsets.UTF_8, "UTF-8", 3, CONFIDENCE_CERTAIN)
            at(0) == 0xFF && at(1) == 0xFE -> DetectedEncoding(Charsets.UTF_16LE, "UTF-16LE", 2, CONFIDENCE_CERTAIN)
            at(0) == 0xFE && at(1) == 0xFF -> DetectedEncoding(Charsets.UTF_16BE, "UTF-16BE", 2, CONFIDENCE_CERTAIN)
            else -> null
        }
    }

    /**
     * An encoding a request names (`encoding`, `sourceEncoding`); unknown names fail with `INVALID_ARGUMENT`. A plain
     * `UTF-16` reads with the mark's byte order and writes as UTF-16LE with a mark, as Excel does.
     * zh-CN: 请求指定的编码 (`encoding`, `sourceEncoding`); 未知名称报 `INVALID_ARGUMENT`. 普通的 `UTF-16` 读取时按标记的字节序,
     * 写出时与 Excel 一样为带标记的 UTF-16LE.
     */
    fun forName(name: String): Charset = try {
        Charset.forName(name.trim())
    } catch (_: IllegalCharsetNameException) {
        throw XlsxFailure.invalid("\"$name\" is not an encoding name")
    } catch (_: UnsupportedCharsetException) {
        throw XlsxFailure.invalid("the encoding \"$name\" is not supported on this device")
    } catch (_: IllegalArgumentException) {
        throw XlsxFailure.invalid("\"$name\" is not an encoding name")
    }

    /**
     * The encoding of a named charset for reading: the mark of [sample] still decides the byte order of UTF-16 and is
     * skipped when it matches the charset.
     * zh-CN: 读取时指定字符集的编码: [sample] 的标记仍决定 UTF-16 的字节序, 与字符集相符时跳过标记.
     */
    fun named(charset: Charset, sample: ByteArray, length: Int = sample.size): DetectedEncoding {
        val mark = bom(sample, length)
        val canonical = charset.name().uppercase()
        return when {
            mark != null && (mark.charset == charset || (canonical == "UTF-16" && mark.charset != Charsets.UTF_8)) ->
                DetectedEncoding(mark.charset, mark.name, mark.bomLength, CONFIDENCE_CERTAIN)
            canonical == "UTF-16" -> DetectedEncoding(Charsets.UTF_16BE, "UTF-16BE", 0, CONFIDENCE_CERTAIN)
            else -> DetectedEncoding(charset, charset.name(), 0, CONFIDENCE_CERTAIN)
        }
    }

    private fun isAscii(sample: ByteArray, length: Int): Boolean {
        for (i in 0 until length) {
            val b = sample[i].toInt()
            if (b < 0 || b == 0) return false
        }
        return true
    }

    private fun isUtf8(sample: ByteArray, length: Int, complete: Boolean): Boolean {
        val decoder = Charsets.UTF_8.newDecoder()
            .onMalformedInput(CodingErrorAction.REPORT)
            .onUnmappableCharacter(CodingErrorAction.REPORT)
        val input = ByteBuffer.wrap(sample, 0, length)
        val output = CharBuffer.allocate(4096)
        while (true) {
            val result = decoder.decode(input, output, complete)
            if (result.isError) return false
            if (result.isOverflow) {
                output.clear()
                continue
            }
            break
        }
        if (complete) {
            output.clear()
            if (decoder.flush(output).isError) return false
            return !input.hasRemaining()
        }
        // A cut sequence of at most 3 bytes may remain at the end of the sample. zh-CN: 样本末尾可能残留至多 3 字节的截断序列.
        return input.remaining() <= 3
    }

    private fun utf16ByZeros(sample: ByteArray, length: Int): DetectedEncoding? {
        val pairs = length / 2
        if (pairs < 4) return null
        var evenZeros = 0
        var oddZeros = 0
        for (i in 0 until pairs * 2 step 2) {
            if (sample[i].toInt() == 0) evenZeros++
            if (sample[i + 1].toInt() == 0) oddZeros++
        }
        return when {
            oddZeros * 10 >= pairs * 3 && evenZeros * 20 < pairs -> DetectedEncoding(Charsets.UTF_16LE, "UTF-16LE", 0, CONFIDENCE_UTF16)
            evenZeros * 10 >= pairs * 3 && oddZeros * 20 < pairs -> DetectedEncoding(Charsets.UTF_16BE, "UTF-16BE", 0, CONFIDENCE_UTF16)
            else -> null
        }
    }

    private fun chardet(sample: ByteArray, length: Int): DetectedEncoding? {
        val detector = UniversalDetector(null)
        detector.handleData(sample, 0, length)
        detector.dataEnd()
        val name = detector.detectedCharset ?: return null
        val charset = runCatching { Charset.forName(name) }.getOrNull() ?: return null
        return DetectedEncoding(charset, charset.name(), 0, CONFIDENCE_CHARDET)
    }

}

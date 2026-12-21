package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import java.nio.charset.StandardCharsets

/**
 * JSON documents of request options (a style spec, the `entries` of `setCells`, layout keys) as plain values, decoded by
 * the row codec: objects are `LinkedHashMap`, numbers `Double`, and `{"$d": epochMillis}` in a value position is a
 * `RowDate`. A document above `MAX_DOCUMENT_BYTES` fails with `LIMIT_EXCEEDED`, malformed JSON with `INVALID_ARGUMENT`.
 * zh-CN: 请求选项中的 JSON 文档 (样式规格, `setCells` 的 `entries`, 版式键) 转为普通值, 由行编解码器解码: 对象为 `LinkedHashMap`, 数字为
 * `Double`, 值位置上的 `{"$d": epochMillis}` 为 `RowDate`. 超过 `MAX_DOCUMENT_BYTES` 的文档报 `LIMIT_EXCEEDED`, JSON 格式错误报
 * `INVALID_ARGUMENT`.
 */
object JsonValues {

    fun parse(text: String, label: String): Any? {
        val bytes = text.toByteArray(StandardCharsets.UTF_8)
        if (bytes.size > XlsxContract.MAX_DOCUMENT_BYTES) {
            throw XlsxFailure.limitExceeded("'$label' is ${bytes.size} bytes of JSON, above ${XlsxContract.MAX_DOCUMENT_BYTES}")
        }
        // The document as the only value of the only row, so an object is a value (not an object row).
        // zh-CN: 文档作为唯一一行的唯一值, 使对象按值解析 (而不是对象行).
        val wrapped = ByteArray(bytes.size + 4)
        wrapped[0] = '['.code.toByte()
        wrapped[1] = '['.code.toByte()
        System.arraycopy(bytes, 0, wrapped, 2, bytes.size)
        wrapped[wrapped.size - 2] = ']'.code.toByte()
        wrapped[wrapped.size - 1] = ']'.code.toByte()
        val rows = try {
            RowJson.decode(wrapped)
        } catch (e: XlsxFailure) {
            throw XlsxFailure.invalid("'$label' is not valid JSON: ${e.detail ?: e.code}")
        }
        val row = rows.singleOrNull() as? List<*>
        if (row == null || row.size != 1) throw XlsxFailure.invalid("'$label' is not one JSON value")
        return row[0]
    }

    /** A JSON object document. zh-CN: JSON 对象文档. */
    fun map(text: String, label: String): Map<String, Any?> {
        @Suppress("UNCHECKED_CAST")
        return parse(text, label) as? Map<String, Any?> ?: throw XlsxFailure.invalid("'$label' must be a JSON object")
    }

    /** A JSON array document. zh-CN: JSON 数组文档. */
    fun list(text: String, label: String): List<Any?> =
        parse(text, label) as? List<Any?> ?: throw XlsxFailure.invalid("'$label' must be a JSON array")

}

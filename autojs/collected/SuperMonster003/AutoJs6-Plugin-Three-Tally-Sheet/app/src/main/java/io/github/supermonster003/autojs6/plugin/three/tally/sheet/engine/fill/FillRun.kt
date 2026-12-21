package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.PasswordProbe
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.JsonValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.ByteArrayInputStream
import java.io.File
import java.io.FilterInputStream
import java.io.InputStream
import java.io.OutputStream
import java.io.SequenceInputStream
import java.util.Collections

/**
 * The `fill` run operation (roadmap P9.4, D253, D260): opens the template (xlsx, xlsm, xls or ods; an ods template is
 * read into a POI workbook by the ODS bridge of roadmap P7.1 and filled like any other, appendix D Q150 (a)), fills it
 * with [TemplateFiller] and writes it through [Saver.save] in the requested format (ods through the ODS bridge of roadmap
 * P7.2), evaluated unless `evaluate` is false. The data is the inline `data` JSON or, without it, the second input; the
 * images follow, one input per reference of `images`. The output keeps the template's password unless `outputPassword`
 * is given (null or an empty string writes plain text). The result is the document of [Saver.save] with the warnings of
 * the template's load (`ODS_LOSSY` of an ods template) and of the fill first.
 * zh-CN: `fill` run 操作 (路线图 P9.4, D253, D260): 打开模板 (xlsx, xlsm, xls 或 ods; ods 模板由路线图 P7.1 的 ODS 桥读成 POI 工作簿,
 * 与其他模板一样填充, 附录 D Q150 (a)), 由 [TemplateFiller] 填充, 再经 [Saver.save] 以请求的格式写出 (ods 经路线图 P7.2 的 ODS 桥),
 * 除非 `evaluate` 为 false, 写出前先计算. 数据是随请求的 `data` JSON, 不带时是第二个输入; 其后是图片, `images` 的每个引用对应一个输入.
 * 输出沿用模板的密码, 除非给出 `outputPassword` (null 或空串输出明文). 结果是 [Saver.save] 的文档, 模板载入的警告 (ods 模板的
 * `ODS_LOSSY`) 与填充的警告排在前面.
 */
internal object FillRun {

    /**
     * The checked options of a `fill`, made before the operation gets an id: a bad option, a csv / tsv target, too many
     * images or inline data that is not a JSON object within `MAX_DOCUMENT_BYTES` refuse the request.
     * zh-CN: 一次 `fill` 经检查的选项, 在操作获得 id 之前生成: 选项错误, 目标为 csv / tsv, 图片过多, 或随请求的数据不是不超过
     * `MAX_DOCUMENT_BYTES` 的 JSON 对象时拒绝请求.
     */
    class Request(
        /** The target format; null for the template's own. zh-CN: 目标格式; null 表示沿用模板的格式. */
        val format: String?,
        val data: Map<*, *>?,
        val images: List<String>,
        val missing: String = XlsxContract.MISSING_BLANK,
        val dateFormat: String? = null,
        val evaluate: Boolean = true,
        val password: String? = null,
        /** Whether the request sets the output password; [outputPassword] null then writes plain text. zh-CN: 请求是否给出输出密码. */
        val ownOutputPassword: Boolean = false,
        val outputPassword: String? = null,
    ) {

        /** Inputs: the template, the data unless inline, the images. zh-CN: 输入: 模板, 数据 (随请求时没有), 图片. */
        val inputs: Int get() = 1 + (if (data == null) 1 else 0) + images.size

        /** The input of the data, -1 when it is inline. zh-CN: 数据所在的输入, 随请求时为 -1. */
        val dataInput: Int get() = if (data == null) 1 else -1

        /** The input of the first image. zh-CN: 第一张图片所在的输入. */
        val firstImageInput: Int get() = if (data == null) 2 else 1

        companion object {

            fun of(options: XlsxOptions): Request {
                val images = options.stringArray(XlsxContract.KEY_IMAGES).orEmpty().map {
                    it ?: throw XlsxFailure.invalid("${XlsxContract.KEY_IMAGES} must not hold null")
                }
                if (images.size > XlsxContract.MAX_FILL_IMAGES) {
                    throw XlsxFailure.limitExceeded("a fill takes at most ${XlsxContract.MAX_FILL_IMAGES} images, got ${images.size}")
                }
                val format = options.format()
                if (format == XlsxContract.FORMAT_CSV || format == XlsxContract.FORMAT_TSV) {
                    throw XlsxFailure.unsupportedFormat("a fill writes a workbook (xlsx, xlsm, xls or ods), not $format (D260)")
                }
                val data = options.string(XlsxContract.KEY_DATA)?.let { text ->
                    JsonValues.parse(text, XlsxContract.KEY_DATA) as? Map<*, *>
                        ?: throw XlsxFailure.invalid("'${XlsxContract.KEY_DATA}' must be a JSON object")
                }
                val own = options.has(XlsxContract.KEY_OUTPUT_PASSWORD) || options.explicitNull(XlsxContract.KEY_OUTPUT_PASSWORD)
                return Request(
                    format = format,
                    data = data,
                    images = images,
                    missing = options.choice(XlsxContract.KEY_MISSING, XlsxContract.MISSINGS, XlsxContract.MISSING_BLANK)!!,
                    dateFormat = options.string(XlsxContract.KEY_DATE_FORMAT),
                    evaluate = options.boolean(XlsxContract.KEY_EVALUATE, true),
                    password = options.string(XlsxContract.KEY_PASSWORD),
                    ownOutputPassword = own,
                    outputPassword = if (own) PasswordProbe.given(options.string(XlsxContract.KEY_OUTPUT_PASSWORD)) else null,
                )
            }

        }

    }

    /**
     * Fills [template] (a temporary copy the caller owns; an encrypted package is decrypted in place, [displayName] names
     * it) into [out], which stays open. [data] opens the data input (called only without inline data), [image] opens image
     * input k (0-based, in the order of `images`); [progress] gets the sheets filled and their count.
     * zh-CN: 把 [template] (调用方持有的临时副本; 加密包会被就地解密, [displayName] 是其名称) 填充后写入 [out], [out] 保持打开. [data] 打开
     * 数据输入 (只在请求不带数据时调用), [image] 打开第 k 个图片输入 (0 基, 顺序同 `images`); [progress] 收到已填充的工作表数与总数.
     */
    fun run(
        template: File,
        displayName: String?,
        request: Request,
        data: () -> InputStream,
        image: (Int) -> InputStream,
        out: OutputStream,
        tempDir: File,
        op: Op? = null,
        progress: ((done: Long, total: Long) -> Unit)? = null,
    ): LinkedHashMap<String, Any?> {
        op?.checkCancelled()
        checkTemplate(template, displayName)
        val values = request.data ?: data().use { decode(it) }
        op?.checkCancelled()
        val book = BookOpener.open(template, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = displayName, password = request.password), op)
        val editor = try {
            BookEditor.of(book, op)
        } catch (e: Throwable) {
            runCatching { book.close() }
            throw e
        }
        try {
            val images = request.images.takeIf { it.isNotEmpty() }?.let { references -> { report: FillReport -> FillImages(references, image, report) } }
            val options = FillOptions(values, request.missing, request.dateFormat, images)
            val report = TemplateFiller(editor, options, op, progress).fill()
            val password = if (request.ownOutputPassword) request.outputPassword else editor.poi.encryption?.password
            val result = Saver.save(editor, request.format, password, request.evaluate, out, tempDir, op)
            @Suppress("UNCHECKED_CAST")
            val saved = result["warnings"] as List<String>
            result["warnings"] = editor.poi.warnings + report.all() + saved
            return result
        } finally {
            runCatching { editor.close() }
            editor.source?.let { runCatching { it.close() } }
        }
    }

    /**
     * A template is a workbook (xlsx, xlsm, xls or ods): csv and tsv files have no cells to copy structure from (D260).
     * zh-CN: 模板必须是工作簿 (xlsx, xlsm, xls 或 ods): csv 与 tsv 文件不能作模板 (D260).
     */
    private fun checkTemplate(template: File, displayName: String?) {
        val format = FormatSniffer.sniff(template, null, displayName).format
        if (format == XlsxContract.FORMAT_CSV || format == XlsxContract.FORMAT_TSV) {
            throw XlsxFailure.unsupportedFormat("a template is an xlsx, xlsm, xls or ods workbook; the input reads as $format (D260)")
        }
    }

    /**
     * Decodes the data input, a UTF-8 JSON object of at most `MAX_INPUT_DOCUMENT_BYTES`, as the only value of the only
     * row of a row chunk (as [JsonValues] does), so objects are `LinkedHashMap`, numbers `Double` and `{"$d": ms}` dates.
     * zh-CN: 解码数据输入 (不超过 `MAX_INPUT_DOCUMENT_BYTES` 的 UTF-8 JSON 对象), 与 [JsonValues] 一样作为行块中唯一一行的唯一一个值, 因此
     * 对象为 `LinkedHashMap`, 数字为 `Double`, 日期为 `{"$d": ms}`.
     */
    fun decode(input: InputStream): Map<*, *> {
        val wrapped = SequenceInputStream(
            Collections.enumeration(
                listOf(ByteArrayInputStream(OPEN), Bounded(input, XlsxContract.MAX_INPUT_DOCUMENT_BYTES.toLong()), ByteArrayInputStream(CLOSE)),
            ),
        )
        val rows = try {
            RowJson.decode(wrapped)
        } catch (e: XlsxFailure) {
            if (e.code != XlsxErrorCodes.INTERNAL) throw e
            throw XlsxFailure.invalid("the data input is not valid JSON: ${e.detail ?: e.code}")
        }
        val row = rows.singleOrNull() as? List<*>
        if (row == null || row.size != 1) throw XlsxFailure.invalid("the data input is not one JSON value")
        return row[0] as? Map<*, *> ?: throw XlsxFailure.invalid("the data input must be a JSON object")
    }

    private val OPEN = "[[".toByteArray()

    private val CLOSE = "]]".toByteArray()

    /** Fails with `LIMIT_EXCEEDED` past [limit] bytes. zh-CN: 超过 [limit] 字节时以 `LIMIT_EXCEEDED` 失败. */
    private class Bounded(input: InputStream, private val limit: Long) : FilterInputStream(input) {

        private var count = 0L

        override fun read(): Int {
            val one = ByteArray(1)
            return if (read(one, 0, 1) <= 0) -1 else one[0].toInt() and 0xFF
        }

        override fun read(b: ByteArray, off: Int, len: Int): Int {
            val n = super.read(b, off, len)
            if (n > 0) {
                count += n
                if (count > limit) throw XlsxFailure.limitExceeded("the data input is above ${limit / (1024 * 1024)} MiB of JSON")
            }
            return n
        }

    }

}

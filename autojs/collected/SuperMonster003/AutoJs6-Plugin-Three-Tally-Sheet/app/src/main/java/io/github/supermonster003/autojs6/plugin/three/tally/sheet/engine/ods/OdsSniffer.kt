package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SniffedFormat
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.InputStream
import java.util.zip.ZipFile

/**
 * Recognises OpenDocument spreadsheets by the `mimetype` entry of the zip package (roadmap P7.1): an ods is `ods`,
 * encrypted when its manifest holds `manifest:encryption-data` (per entry, or for the `encrypted-package` of ODF 1.4);
 * an ods template (.ots) and other OpenDocument files are refused.
 *
 * zh-CN: 按 zip 包的 `mimetype` 条目识别 OpenDocument 电子表格 (路线图 P7.1): ods 为 `ods`, 清单含 `manifest:encryption-data`
 * (逐条目加密, 或 ODF 1.4 的 `encrypted-package`) 时为加密; ods 模板 (.ots) 与其他 OpenDocument 文件被拒绝.
 */
object OdsSniffer {

    const val MIMETYPE = "mimetype"

    const val MEDIA_TYPE = "application/vnd.oasis.opendocument.spreadsheet"

    const val TEMPLATE_MEDIA_TYPE = "application/vnd.oasis.opendocument.spreadsheet-template"

    const val MANIFEST = "META-INF/manifest.xml"

    private const val ODF_PREFIX = "application/vnd.oasis.opendocument."

    private const val ENCRYPTION_DATA = "encryption-data"

    private const val MAX_MIMETYPE_BYTES = 256

    private const val MAX_MANIFEST_BYTES = 4 shl 20

    /**
     * The format of a zip package with a `mimetype` entry, or null when it has none (an OOXML package).
     * zh-CN: 含 `mimetype` 条目的 zip 包的格式; 没有该条目 (OOXML 包) 时为 null.
     */
    fun sniff(zip: ZipFile): SniffedFormat? {
        val entry = zip.getEntry(MIMETYPE) ?: return null
        val type = zip.getInputStream(entry).use { read(it, MAX_MIMETYPE_BYTES) }.toString(Charsets.US_ASCII).trim()
        return format(type) { zip.getEntry(MANIFEST)?.let { manifest -> zip.getInputStream(manifest).use { encrypted(it) } } == true }
    }

    /**
     * The format from the `mimetype` text of a package read as a stream (the head of a file); whether it is encrypted
     * is not known there and is reported as false.
     * zh-CN: 由按流读取的包 (文件开头) 的 `mimetype` 文本得出格式; 此时无法得知是否加密, 报 false.
     */
    fun sniffHead(mimetype: InputStream): SniffedFormat = format(read(mimetype, MAX_MIMETYPE_BYTES).toString(Charsets.US_ASCII).trim()) { false }

    /** True when a manifest declares encrypted entries. zh-CN: 清单声明了加密条目时为 true. */
    fun encrypted(manifest: InputStream): Boolean = read(manifest, MAX_MANIFEST_BYTES).toString(Charsets.UTF_8).contains(ENCRYPTION_DATA)

    private inline fun format(type: String, encrypted: () -> Boolean): SniffedFormat = when {
        type == MEDIA_TYPE -> SniffedFormat(XlsxContract.FORMAT_ODS, encrypted())
        type == TEMPLATE_MEDIA_TYPE -> throw XlsxFailure.unsupportedFormat("ods templates (.ots) are not supported; save the file as ods")
        type.startsWith(ODF_PREFIX) -> throw XlsxFailure.invalidFile("the file is an OpenDocument file, but not a spreadsheet ($type)")
        else -> throw XlsxFailure.invalidFile("the zip file is not a workbook (mimetype ${type.take(80)})")
    }

    private fun read(input: InputStream, limit: Int): ByteArray {
        val buffer = ByteArray(limit)
        var length = 0
        while (length < limit) {
            val count = input.read(buffer, length, limit - length)
            if (count < 0) break
            length += count
        }
        return buffer.copyOf(length)
    }

}

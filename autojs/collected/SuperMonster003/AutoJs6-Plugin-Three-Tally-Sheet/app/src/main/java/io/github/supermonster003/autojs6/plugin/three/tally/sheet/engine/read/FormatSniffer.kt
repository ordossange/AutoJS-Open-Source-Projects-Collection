package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.util.zip.ZipFile
import java.util.zip.ZipInputStream

/**
 * What [FormatSniffer] found: the [format] to read the file as, and whether it is an encrypted container.
 * zh-CN: [FormatSniffer] 的结论: 按哪种格式 ([format]) 读取文件, 以及是否为加密容器.
 */
class SniffedFormat(val format: String, val encrypted: Boolean = false) {

    /** An encrypted OOXML package (an OLE2 container with `EncryptionInfo`). zh-CN: 加密的 OOXML 包 (含 `EncryptionInfo` 的 OLE2 容器). */
    val ooxmlEncrypted: Boolean get() = encrypted && format != XlsxContract.FORMAT_ODS

}

/**
 * Format dispatch by magic number and extension (roadmap D33, P2.2): an OOXML zip (`PK`) is xlsx or xlsm by its
 * content types, an OpenDocument zip is ods by its `mimetype` entry ([OdsSniffer], roadmap P7.1); an OLE2 compound file (`D0 CF 11 E0`) is xls (a `Workbook` stream), an encrypted OOXML package
 * (`EncryptionInfo`) or an unsupported legacy file (`Book`, Excel 5 / 95); anything else is csv / tsv text. A zip or
 * OLE2 file that is not a workbook fails with `INVALID_FILE`. The extension (or the `format` option) only chooses
 * between csv and tsv and between xlsx and xlsm; it never overrides the magic number.
 * zh-CN: 按魔数与扩展名分派格式 (路线图 D33, P2.2): OOXML zip (`PK`) 按内容类型判为 xlsx 或 xlsm, OpenDocument zip 按 `mimetype`
 * 条目判为 ods ([OdsSniffer], 路线图 P7.1); OLE2 复合文件 (`D0 CF 11 E0`)
 * 判为 xls (含 `Workbook` 流), 加密的 OOXML 包 (`EncryptionInfo`) 或不支持的旧文件 (`Book`, Excel 5 / 95); 其余为 csv / tsv 文本.
 * 不是工作簿的 zip 或 OLE2 文件报 `INVALID_FILE`. 扩展名 (或 `format` 选项) 只在 csv 与 tsv, xlsx 与 xlsm 之间选择, 不覆盖魔数.
 */
object FormatSniffer {

    private val ZIP_MAGIC = byteArrayOf(0x50, 0x4B)

    private val OLE2_MAGIC = byteArrayOf(0xD0.toByte(), 0xCF.toByte(), 0x11, 0xE0.toByte(), 0xA1.toByte(), 0xB1.toByte(), 0x1A, 0xE1.toByte())

    private const val CONTENT_TYPES = "[Content_Types].xml"

    private const val MAX_CONTENT_TYPES_BYTES = 1 shl 20

    /** The extension of [name] in lower case, or null. zh-CN: [name] 的小写扩展名, 或 null. */
    fun extension(name: String?): String? = name?.substringAfterLast('/')?.substringAfterLast('.', "")?.lowercase()?.takeIf { it.isNotEmpty() }

    /** The text format a name or a requested format picks. zh-CN: 名称或请求格式选定的文本格式. */
    fun textFormat(requested: String?, displayName: String?): String = when {
        requested == XlsxContract.FORMAT_TSV || requested == XlsxContract.FORMAT_CSV -> requested
        extension(displayName) == XlsxContract.FORMAT_TSV -> XlsxContract.FORMAT_TSV
        else -> XlsxContract.FORMAT_CSV
    }

    fun sniff(file: File, requested: String?, displayName: String?): SniffedFormat {
        val head = ByteArray(8)
        val count = file.inputStream().use { input -> readFully(input, head) }
        return when {
            count >= 2 && head.startsWith(ZIP_MAGIC) -> zipFormat(file, requested, displayName)
            count >= 8 && head.startsWith(OLE2_MAGIC) -> ole2(file)
            else -> SniffedFormat(textFormat(requested, displayName))
        }
    }

    /**
     * Sniffing from the head of a stream (the `sniff` operation, whose input may be a pipe): a zip is told apart by its
     * content types as long as they come first, as Excel, LibreOffice and POI write them.
     * zh-CN: 从流的开头嗅探 (`sniff` 操作的输入可能是管道): 只要内容类型位于开头 (Excel, LibreOffice 与 POI 都如此写), 即可区分 zip.
     */
    fun sniffHead(head: ByteArray, length: Int, requested: String?, displayName: String?): SniffedFormat = when {
        length >= 2 && head.startsWith(ZIP_MAGIC) -> zipHeadFormat(head, length, requested, displayName)
        length >= 8 && head.startsWith(OLE2_MAGIC) -> SniffedFormat(XlsxContract.FORMAT_XLS)
        else -> SniffedFormat(textFormat(requested, displayName))
    }

    private fun zipFormat(file: File, requested: String?, displayName: String?): SniffedFormat {
        val types = try {
            ZipFile(file).use { zip ->
                OdsSniffer.sniff(zip)?.let { return it }
                val entry = zip.getEntry(CONTENT_TYPES) ?: throw XlsxFailure.invalidFile("the zip file is not a workbook (no $CONTENT_TYPES)")
                zip.getInputStream(entry).use { readText(it) }
            }
        } catch (e: IOException) {
            throw XlsxFailure.invalidFile("the file starts like a zip file but cannot be read as one: ${e.message}", e)
        }
        return SniffedFormat(ooxmlFormat(types, requested, displayName))
    }

    private fun zipHeadFormat(head: ByteArray, length: Int, requested: String?, displayName: String?): SniffedFormat {
        val types = try {
            ZipInputStream(head.inputStream(0, length)).use { zip ->
                var found: String? = null
                while (true) {
                    val entry = zip.nextEntry ?: break
                    if (entry.name == OdsSniffer.MIMETYPE) return OdsSniffer.sniffHead(zip)
                    if (entry.name == CONTENT_TYPES) {
                        found = readText(zip)
                        break
                    }
                }
                found
            }
        } catch (_: IOException) {
            null
        }
        if (types == null) {
            // Content types beyond the sample: trust the name. zh-CN: 内容类型不在样本内: 按名称判断.
            return SniffedFormat(
                when {
                    requested == XlsxContract.FORMAT_ODS || extension(displayName) == XlsxContract.FORMAT_ODS -> XlsxContract.FORMAT_ODS
                    requested == XlsxContract.FORMAT_XLSM || extension(displayName) == XlsxContract.FORMAT_XLSM -> XlsxContract.FORMAT_XLSM
                    else -> XlsxContract.FORMAT_XLSX
                },
            )
        }
        return SniffedFormat(ooxmlFormat(types, requested, displayName))
    }

    @Suppress("UNUSED_PARAMETER")
    private fun ooxmlFormat(types: String, requested: String?, displayName: String?): String = when {
        types.contains("ms-excel.sheet.macroEnabled.main+xml") || types.contains("ms-excel.template.macroEnabled.main+xml") -> XlsxContract.FORMAT_XLSM
        types.contains("spreadsheetml.sheet.main+xml") || types.contains("spreadsheetml.template.main+xml") -> XlsxContract.FORMAT_XLSX
        else -> throw XlsxFailure.invalidFile("the zip file is an Office document, but not a workbook")
    }

    private fun ole2(file: File): SniffedFormat {
        val names = try {
            POIFSFileSystem(file, true).use { fs -> fs.root.entryNames.toSet() }
        } catch (e: IOException) {
            throw XlsxFailure.invalidFile("the file starts like an OLE2 compound file but cannot be read as one: ${e.message}", e)
        } catch (e: RuntimeException) {
            throw XlsxFailure.invalidFile("the OLE2 compound file is damaged: ${e.message}", e)
        }
        return when {
            "EncryptionInfo" in names -> SniffedFormat(XlsxContract.FORMAT_XLSX, encrypted = true)
            "Workbook" in names || "WORKBOOK" in names -> SniffedFormat(XlsxContract.FORMAT_XLS)
            "Book" in names -> throw XlsxFailure.unsupportedFormat("Excel 5 / 95 workbooks (BIFF5) are not supported; save the file as xls or xlsx")
            else -> throw XlsxFailure.invalidFile("the OLE2 compound file is not a workbook")
        }
    }

    private fun readText(input: InputStream): String {
        val buffer = ByteArray(MAX_CONTENT_TYPES_BYTES)
        val count = readFully(input, buffer)
        return String(buffer, 0, count, Charsets.UTF_8)
    }

    private fun readFully(input: InputStream, buffer: ByteArray): Int {
        var length = 0
        while (length < buffer.size) {
            val count = input.read(buffer, length, buffer.size - length)
            if (count < 0) break
            length += count
        }
        return length
    }

    private fun ByteArray.startsWith(prefix: ByteArray): Boolean = size >= prefix.size && prefix.indices.all { this[it] == prefix[it] }

}

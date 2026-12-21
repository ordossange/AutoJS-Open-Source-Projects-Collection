package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import com.fasterxml.aalto.stax.InputFactoryImpl
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.shaded.javax.xml.stream.XMLInputFactory
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamConstants
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamException
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamReader
import org.apache.poi.ss.usermodel.BuiltinFormats
import java.io.Closeable
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.util.zip.ZipFile

/**
 * StAX access to the parts of an OOXML package (roadmap D52): aalto-xml through the relocated StAX API, with DTDs and
 * external entities off.
 * zh-CN: 对 OOXML 包各部件的 StAX 访问 (路线图 D52): 经重定位 StAX API 使用 aalto-xml, 关闭 DTD 与外部实体.
 */
internal object Xml {

    private val factory: XMLInputFactory by lazy {
        InputFactoryImpl().apply {
            runCatching { setProperty(XMLInputFactory.SUPPORT_DTD, false) }
            runCatching { setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false) }
            runCatching { setProperty(XMLInputFactory.IS_COALESCING, true) }
        }
    }

    fun reader(input: InputStream): XMLStreamReader = synchronized(factory) { factory.createXMLStreamReader(input) }

    fun attribute(reader: XMLStreamReader, localName: String): String? {
        for (i in 0 until reader.attributeCount) {
            if (reader.getAttributeLocalName(i) == localName) return reader.getAttributeValue(i)
        }
        return null
    }

    /** An attribute in a namespace other than none (`r:id`). zh-CN: 带命名空间的属性 (`r:id`). */
    fun namespacedAttribute(reader: XMLStreamReader, localName: String): String? {
        for (i in 0 until reader.attributeCount) {
            if (reader.getAttributeLocalName(i) == localName && !reader.getAttributeNamespace(i).isNullOrEmpty()) return reader.getAttributeValue(i)
        }
        return null
    }

    /** Skips the element the reader stands on, up to its end tag. zh-CN: 跳过读取器所在的元素, 直到其结束标签. */
    fun skip(reader: XMLStreamReader) {
        var depth = 1
        while (depth > 0 && reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> depth++
                XMLStreamConstants.END_ELEMENT -> depth--
            }
        }
    }

    /**
     * The text of a rich text container (`si`, `is`): every `t`, phonetic runs (`rPh`) left out, `_xHHHH_` escapes
     * decoded. The reader stands on the container's start tag and ends on its end tag.
     * zh-CN: 富文本容器 (`si`, `is`) 的文本: 全部 `t`, 不含注音 (`rPh`), 解码 `_xHHHH_` 转义. 读取器位于容器的开始标签, 结束于其结束标签.
     */
    fun richText(reader: XMLStreamReader): String {
        val text = StringBuilder()
        var depth = 1
        while (depth > 0 && reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> when (reader.localName) {
                    "rPh" -> skip(reader)
                    "t" -> text.append(reader.elementText)
                    else -> depth++
                }
                XMLStreamConstants.END_ELEMENT -> depth--
            }
        }
        return unescape(text.toString())
    }

    /** Decodes the `_xHHHH_` escapes OOXML uses for control characters. zh-CN: 解码 OOXML 表示控制字符的 `_xHHHH_` 转义. */
    fun unescape(text: String): String {
        if (!text.contains("_x")) return text
        val out = StringBuilder(text.length)
        var i = 0
        while (i < text.length) {
            if (i + 7 <= text.length && text[i] == '_' && text[i + 1] == 'x' && text[i + 6] == '_') {
                val code = text.substring(i + 2, i + 6).toIntOrNull(16)
                if (code != null) {
                    out.append(code.toChar())
                    i += 7
                    continue
                }
            }
            out.append(text[i])
            i++
        }
        return out.toString()
    }

}

/**
 * Number formats of an OOXML workbook: `cellXfs` in order with the `numFmtId` of each, custom `numFmts`, built-in
 * formats from POI.
 * zh-CN: OOXML 工作簿的数字格式: 按顺序的 `cellXfs` 及其 `numFmtId`, 自定义 `numFmts`, 内置格式取自 POI.
 */
internal class XlsxStyles(private val xfFormats: IntArray, private val custom: Map<Int, String>) {

    fun formatIndex(style: Int): Int = if (style in xfFormats.indices) xfFormats[style] else 0

    fun formatString(formatIndex: Int): String = custom[formatIndex] ?: BuiltinFormats.getBuiltinFormat(formatIndex) ?: "General"

    companion object {

        val EMPTY = XlsxStyles(IntArray(0), emptyMap())

        fun read(input: InputStream): XlsxStyles {
            val formats = ArrayList<Int>()
            val custom = HashMap<Int, String>()
            val reader = Xml.reader(input)
            try {
                var inCellXfs = false
                while (reader.hasNext()) {
                    when (reader.next()) {
                        XMLStreamConstants.START_ELEMENT -> when (reader.localName) {
                            "numFmt" -> {
                                val id = Xml.attribute(reader, "numFmtId")?.toIntOrNull()
                                val code = Xml.attribute(reader, "formatCode")
                                if (id != null && code != null) custom[id] = code
                            }
                            "cellXfs" -> inCellXfs = true
                            "xf" -> if (inCellXfs) formats += Xml.attribute(reader, "numFmtId")?.toIntOrNull() ?: 0
                        }
                        XMLStreamConstants.END_ELEMENT -> if (reader.localName == "cellXfs") inCellXfs = false
                    }
                }
            } finally {
                reader.close()
            }
            return XlsxStyles(formats.toIntArray(), custom)
        }

    }

}

/**
 * One sheet of an OOXML package as listed by the workbook part: name, visibility, part path (null for a sheet whose
 * part is missing), whether it is a chart sheet, the used range from `dimension` or a scan, and the frozen panes seen
 * before `sheetData`.
 * zh-CN: 工作簿部件列出的一个工作表: 名称, 可见性, 部件路径 (部件缺失时为 null), 是否为图表工作表, 取自 `dimension` 或扫描的已用
 * 范围, 以及在 `sheetData` 之前读到的冻结窗格.
 */
internal class XlsxSheetEntry(
    val name: String,
    val hidden: Boolean,
    val path: String?,
    val chart: Boolean,
    var used: CellRange?,
    var exact: Boolean,
    val partBytes: Long,
    val freezeRows: Int,
    val freezeColumns: Int,
) {

    /** Cells to expect for the full / stream decision. zh-CN: 用于整载 / 流式判定的预计单元格数. */
    val estimatedCells: Long get() = if (exact) used?.cellCount ?: 0L else partBytes.coerceAtLeast(0L) / BYTES_PER_CELL

    companion object {

        /** Uncompressed bytes per cell of a typical sheet part. zh-CN: 典型工作表部件中每个单元格的解压后字节数. */
        const val BYTES_PER_CELL = 17L

        /** Parts below this size are scanned for an exact used range. zh-CN: 小于此大小的部件扫描得到精确已用范围. */
        const val SCAN_BYTES = 64 * 1024L

    }

}

/**
 * The package level of an OOXML workbook read without POI's user model (roadmap D52): the workbook part from the
 * package relationships, its sheets and their parts, the shared strings and styles parts, and the 1904 date flag.
 * zh-CN: 不经 POI 用户模型读取的 OOXML 工作簿包级信息 (路线图 D52): 由包关系找到工作簿部件, 其工作表与部件, 共享字符串与样式
 * 部件, 以及 1904 日期标志.
 */
internal class XlsxPackage private constructor(
    val zip: ZipFile,
    val date1904: Boolean,
    val sheets: List<XlsxSheetEntry>,
    val sharedStringsPath: String?,
    val stylesPath: String?,
) : Closeable {

    fun input(path: String): InputStream {
        val entry = zip.getEntry(path) ?: throw XlsxFailure.invalidFile("the workbook part $path is missing")
        return zip.getInputStream(entry)
    }

    override fun close() {
        zip.close()
    }

    companion object {

        private const val WORKBOOK_DEFAULT = "xl/workbook.xml"

        fun open(file: File, limits: SheetLimits = SheetLimits.XLSX): XlsxPackage {
            val zip = try {
                ZipFile(file)
            } catch (e: IOException) {
                throw XlsxFailure.invalidFile("cannot read the workbook as a zip file: ${e.message}", e)
            }
            try {
                return read(zip, limits)
            } catch (e: Throwable) {
                runCatching { zip.close() }
                throw when (e) {
                    is XlsxFailure -> e
                    is XMLStreamException -> XlsxFailure.invalidFile("the workbook XML is malformed: ${e.message}", e)
                    is IOException -> XlsxFailure.invalidFile("cannot read the workbook: ${e.message}", e)
                    else -> e
                }
            }
        }

        private fun read(zip: ZipFile, limits: SheetLimits): XlsxPackage {
            val workbookPath = relationships(zip, "_rels/.rels", "").entries.firstOrNull { it.value.type.endsWith("/officeDocument") }?.value?.target
                ?: WORKBOOK_DEFAULT
            if (zip.getEntry(workbookPath) == null) throw XlsxFailure.invalidFile("the workbook part $workbookPath is missing")
            val directory = workbookPath.substringBeforeLast('/', "")
            val rels = relationships(zip, (if (directory.isEmpty()) "" else "$directory/") + "_rels/" + workbookPath.substringAfterLast('/') + ".rels", directory)
            var date1904 = false
            val listed = ArrayList<Triple<String, Boolean, String?>>()
            zip.getInputStream(zip.getEntry(workbookPath)).use { input ->
                val reader = Xml.reader(input)
                try {
                    while (reader.hasNext()) {
                        if (reader.next() != XMLStreamConstants.START_ELEMENT) continue
                        when (reader.localName) {
                            "workbookPr" -> Xml.attribute(reader, "date1904")?.let { date1904 = it == "1" || it.equals("true", ignoreCase = true) }
                            "sheet" -> {
                                val name = Xml.attribute(reader, "name") ?: continue
                                val state = Xml.attribute(reader, "state")
                                listed += Triple(name, state == "hidden" || state == "veryHidden", Xml.namespacedAttribute(reader, "id"))
                            }
                        }
                    }
                } finally {
                    reader.close()
                }
            }
            val sheets = listed.map { (name, hidden, id) ->
                val rel = id?.let { rels[it] }
                val path = rel?.target?.takeIf { zip.getEntry(it) != null }
                val chart = rel != null && !rel.type.endsWith("/worksheet")
                val entry = path?.let { zip.getEntry(it) }
                if (path == null || chart) {
                    XlsxSheetEntry(name, hidden, path, chart, null, true, 0L, 0, 0)
                } else {
                    head(zip, path, name, hidden, entry?.size ?: -1L, limits)
                }
            }
            val sharedStrings = rels.values.firstOrNull { it.type.endsWith("/sharedStrings") }?.target?.takeIf { zip.getEntry(it) != null }
            val styles = rels.values.firstOrNull { it.type.endsWith("/styles") }?.target?.takeIf { zip.getEntry(it) != null }
            return XlsxPackage(zip, date1904, sheets, sharedStrings, styles)
        }

        /** Reads a sheet part up to `sheetData`: `dimension` and the frozen pane. zh-CN: 读取工作表部件直到 `sheetData`: `dimension` 与冻结窗格. */
        private fun head(zip: ZipFile, path: String, name: String, hidden: Boolean, size: Long, limits: SheetLimits): XlsxSheetEntry {
            var dimension: CellRange? = null
            var freezeRows = 0
            var freezeColumns = 0
            zip.getInputStream(zip.getEntry(path)).use { input ->
                val reader = Xml.reader(input)
                try {
                    loop@ while (reader.hasNext()) {
                        if (reader.next() != XMLStreamConstants.START_ELEMENT) continue
                        when (reader.localName) {
                            "dimension" -> dimension = Xml.attribute(reader, "ref")?.let { runCatching { Ranges.parse(it, limits) }.getOrNull() }
                            "pane" -> {
                                val state = Xml.attribute(reader, "state")
                                if (state == "frozen" || state == "frozenSplit") {
                                    freezeColumns = Xml.attribute(reader, "xSplit")?.toDoubleOrNull()?.toInt() ?: 0
                                    freezeRows = Xml.attribute(reader, "ySplit")?.toDoubleOrNull()?.toInt() ?: 0
                                }
                            }
                            "sheetData" -> break@loop
                        }
                    }
                } finally {
                    reader.close()
                }
            }
            val single = dimension?.let { it.rowCount == 1 && it.columnCount == 1 && it.firstRow == 1 && it.firstColumn == 1 } ?: true
            return if (!single) {
                XlsxSheetEntry(name, hidden, path, false, dimension, true, size, freezeRows, freezeColumns)
            } else if (size in 0..XlsxSheetEntry.SCAN_BYTES) {
                val used = XlsxSheetReader.scanUsed(zip.getInputStream(zip.getEntry(path)), limits)
                XlsxSheetEntry(name, hidden, path, false, used, true, size, freezeRows, freezeColumns)
            } else {
                XlsxSheetEntry(name, hidden, path, false, null, false, size, freezeRows, freezeColumns)
            }
        }

        private class Relationship(val type: String, val target: String)

        private fun relationships(zip: ZipFile, path: String, base: String): Map<String, Relationship> {
            val entry = zip.getEntry(path) ?: return emptyMap()
            val result = LinkedHashMap<String, Relationship>()
            zip.getInputStream(entry).use { input ->
                val reader = Xml.reader(input)
                try {
                    while (reader.hasNext()) {
                        if (reader.next() != XMLStreamConstants.START_ELEMENT || reader.localName != "Relationship") continue
                        if (Xml.attribute(reader, "TargetMode") == "External") continue
                        val id = Xml.attribute(reader, "Id") ?: continue
                        val type = Xml.attribute(reader, "Type") ?: continue
                        val target = Xml.attribute(reader, "Target") ?: continue
                        result[id] = Relationship(type, resolve(base, target))
                    }
                } finally {
                    reader.close()
                }
            }
            return result
        }

        private fun resolve(base: String, target: String): String {
            val raw = if (target.startsWith("/")) target.substring(1) else if (base.isEmpty()) target else "$base/$target"
            val parts = ArrayList<String>()
            for (segment in raw.split('/')) {
                when (segment) {
                    "", "." -> Unit
                    ".." -> if (parts.isNotEmpty()) parts.removeAt(parts.size - 1)
                    else -> parts += segment
                }
            }
            return parts.joinToString("/")
        }

    }

}

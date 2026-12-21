package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Xml
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamConstants
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamException
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamReader
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.util.zip.ZipFile

/**
 * One sheet of an ods package as SODS will lay it out (roadmap P7.1, D245, D273).
 * zh-CN: ods 包中的一个工作表, 按 SODS 将给出的布局 (路线图 P7.1, D245, D273).
 *
 * @property rows rows SODS appends for the sheet (a trailing row group repeated more than 10,000 times is left out).
 * zh-CN: SODS 为该工作表追加的行数 (末尾重复超过 10,000 次的行组不计).
 * @property usedRows rows up to the last one holding a value, formula, comment, picture, merge or a styled cell; the
 * import reads no row beyond. zh-CN: 直到最后一个含值, 公式, 批注, 图片, 合并或带样式单元格的行; 导入不读之后的行.
 * @property usedColumns the same for columns. zh-CN: 列的同一含义.
 * @property cells the cells the import creates. zh-CN: 导入将创建的单元格数.
 * @property dropped cells with content in groups repeated more than 10,000 times, which SODS drops.
 * zh-CN: 重复超过 10,000 次的组中带内容的单元格, SODS 会丢弃.
 * @property numberFormats number cells whose number format is not the general one (SODS reads no number format).
 * zh-CN: 数字格式不是常规格式的数字单元格 (SODS 不读取数字格式).
 * @property links hyperlinks in cells (SODS reads none). zh-CN: 单元格中的超链接 (SODS 不读取).
 * @property validations cells with a data validation (SODS reads none). zh-CN: 带数据有效性的单元格 (SODS 不读取).
 * @property frames frames holding an embedded object (charts and other objects), in document order (roadmap P7.6).
 * zh-CN: 含嵌入对象的框 (图表与其他对象), 按文档顺序 (路线图 P7.6).
 * @property hidden the table style of the sheet hides it (`table:display="false"`). zh-CN: 工作表的表格样式将其隐藏 (`table:display="false"`).
 * @property streamUsed the used range the streaming reader gives (roadmap P7.4, D246): the smallest range holding every cell
 * with a value, a formula or text, with repeated rows and cells at their real place and expanded whatever their count,
 * within the xlsx sheet size; null when there is none. zh-CN: 流式读取器给出的已用范围 (路线图 P7.4, D246): 包含全部带值, 公式或文本的
 * 单元格的最小范围, 重复的行与单元格不论次数都在其实际位置展开, 以 xlsx 工作表尺寸为界; 没有时为 null.
 */
class OdsSheetCount(
    val name: String,
    val rows: Int,
    val usedRows: Int,
    val usedColumns: Int,
    val cells: Long,
    val dropped: Long,
    val numberFormats: Long = 0L,
    val links: Long = 0L,
    val validations: Long = 0L,
    val frames: List<OdsObjectFrame> = emptyList(),
    val hidden: Boolean = false,
    val streamUsed: CellRange? = null,
)

/**
 * A `draw:frame` holding a `draw:object` (roadmap P7.6): a chart, or another embedded object such as a formula.
 * zh-CN: 含 `draw:object` 的 `draw:frame` (路线图 P7.6): 图表, 或公式等其他嵌入对象.
 *
 * @property name `draw:name`, null when the frame has none (LibreOffice writes none). zh-CN: `draw:name`, 没有时为 null (LibreOffice 不写).
 * @property href the package folder of the object, without `./` and the trailing `/` (`Object 1`, `column-clustered`).
 * zh-CN: 对象在包内的目录, 去掉 `./` 与末尾的 `/` (`Object 1`, `column-clustered`).
 * @property x `svg:x`, from the top left of [anchorRow] / [anchorColumn], or of the sheet for a frame of `table:shapes`.
 * zh-CN: `svg:x`, 从 [anchorRow] / [anchorColumn] 单元格左上角算起; `table:shapes` 中的框从工作表左上角算起.
 * @property anchorRow the 0-based row of the cell holding the frame, null for a frame of the sheet. zh-CN: 框所在单元格的 0 基行号, 工作表级的框为 null.
 * @property anchorColumn the 0-based column of that cell. zh-CN: 该单元格的 0 基列号.
 */
class OdsObjectFrame(
    val name: String?,
    val href: String,
    val x: String?,
    val y: String?,
    val width: String?,
    val height: String?,
    val anchorRow: Int?,
    val anchorColumn: Int?,
)

/**
 * The sheets of an ods package, with the named ranges and auto filters of the document (SODS reads neither).
 * zh-CN: ods 包的各工作表, 以及文档中的命名区域与自动筛选 (SODS 都不读取).
 */
class OdsCellCount(val sheets: List<OdsSheetCount>, val namedRanges: Int = 0, val filters: Int = 0) {

    val cells: Long get() = sheets.sumOf { it.cells }

    val dropped: Long get() = sheets.sumOf { it.dropped }

}

/**
 * Counts the cells of an ods package before it is opened (roadmap P7.1, D245): a small StAX scan of `content.xml` that
 * follows the rules of the SODS sheet parser (replaced in sods-shaded, D273), so the full-load limit is checked without
 * building the SODS model and the import knows the used extent of every sheet. A row group repeated more than 10,000
 * times takes its place only when a row follows, a cell group repeated more than 10,000 times is dropped but keeps its
 * place, covered cells take their place. A cell is used when it holds a value, a formula, a comment or a picture, or
 * carries a style (a styled run that ends its row with more than one cell is the formatting of the rest of the row and
 * not used). The same pass counts the content SODS does not read, for `ODS_LOSSY`: number formats other than the general
 * one on number cells (from the data styles of `content.xml` and `styles.xml`), hyperlinks, data validations, named ranges and auto
 * filters. For the streaming reader of P7.4 (D246, [StreamOdsBook]) it also finds the hidden sheets and the used range of
 * the values ([OdsSheetCount.streamUsed]).
 *
 * zh-CN: 在打开 ods 包之前统计其单元格 (路线图 P7.1, D245): 对 `content.xml` 的小型 StAX 扫描, 遵循 SODS 工作表解析器 (在 sods-shaded 中
 * 替换, D273) 的规则, 这样无需构建 SODS 模型即可检查整载上限, 导入也知道每个工作表的已用范围. 重复超过 10,000 次的行组仅在其后还有行时
 * 占位, 重复超过 10,000 次的单元格组被丢弃但保留位置, 被覆盖的单元格占位. 单元格含值, 公式, 批注或图片, 或带样式时算作已用 (结束一行且
 * 多于一个单元格的带样式连续段是该行其余部分的格式, 不算已用). 同一次扫描为 `ODS_LOSSY` 统计 SODS 不读取的内容: 数字单元格上常规以外的数字
 * 格式 (取自 `content.xml` 与 `styles.xml` 的数据样式), 超链接, 数据有效性, 命名区域与自动筛选. 为 P7.4 的流式读取器 (D246, [StreamOdsBook]),
 * 同一次扫描还找出隐藏的工作表与值的已用范围 ([OdsSheetCount.streamUsed]).
 */
object OdsCellCounter {

    const val CONTENT = "content.xml"

    const val STYLES = "styles.xml"

    /** SODS drops row, column and cell groups repeated more than this many times. zh-CN: SODS 丢弃重复超过此次数的行, 列与单元格组. */
    const val BUGGED_COUNT = 10_000

    private const val TABLE_NS = "urn:oasis:names:tc:opendocument:xmlns:table:1.0"

    private const val OFFICE_NS = "urn:oasis:names:tc:opendocument:xmlns:office:1.0"

    private const val STYLE_NS = "urn:oasis:names:tc:opendocument:xmlns:style:1.0"

    private const val NUMBER_NS = "urn:oasis:names:tc:opendocument:xmlns:datastyle:1.0"

    private const val TEXT_NS = "urn:oasis:names:tc:opendocument:xmlns:text:1.0"

    private const val DRAW_NS = "urn:oasis:names:tc:opendocument:xmlns:drawing:1.0"

    private const val SVG_NS = "urn:oasis:names:tc:opendocument:xmlns:svg-compatible:1.0"

    private const val XLINK_NS = "http://www.w3.org/1999/xlink"

    private const val CANCEL_CHECK_ROWS = 256

    /** Counts the cells of the plain (decrypted) ods package [file]. zh-CN: 统计明文 (已解密) ods 包 [file] 的单元格. */
    fun count(file: File, op: Op? = null): OdsCellCount = try {
        ZipFile(file).use { zip ->
            val entry = zip.getEntry(CONTENT) ?: throw XlsxFailure.invalidFile("the ods package has no $CONTENT")
            val styles = zip.getEntry(STYLES)?.let { styles -> zip.getInputStream(styles).use { DocumentState().apply { scanStyles(it) } } }
            zip.getInputStream(entry).use { count(it, op, styles) }
        }
    } catch (e: IOException) {
        throw XlsxFailure.invalidFile("cannot read the ods package: ${e.message}", e)
    }

    /**
     * Counts the cells of a `content.xml` stream; [styles] holds the data styles and common cell styles read from
     * `styles.xml` (Excel writes its number styles there, LibreOffice into `content.xml`).
     * zh-CN: 统计 `content.xml` 流中的单元格; [styles] 是从 `styles.xml` 读到的数据样式与公共单元格样式 (Excel 把数字样式写在那里,
     * LibreOffice 写在 `content.xml`).
     */
    internal fun count(content: InputStream, op: Op? = null, styles: DocumentState? = null): OdsCellCount {
        val reader = Xml.reader(content)
        try {
            val document = styles ?: DocumentState()
            val sheets = ArrayList<OdsSheetCount>()
            while (reader.hasNext()) {
                if (reader.next() != XMLStreamConstants.START_ELEMENT) continue
                when (reader.namespaceURI) {
                    TABLE_NS -> when (reader.localName) {
                        "table" -> sheets += table(reader, document, op)
                        else -> document.tableElement(reader)
                    }
                    STYLE_NS -> document.styleElement(reader)
                    NUMBER_NS -> if (reader.localName == "number-style") document.numberStyle(reader)
                }
            }
            return OdsCellCount(sheets, document.namedRanges, document.filters)
        } catch (e: XMLStreamException) {
            throw XlsxFailure.invalidFile("cannot read the ods content: ${e.message}", e)
        } finally {
            runCatching { reader.close() }
        }
    }

    /** One `table:table`; the reader stands on its start tag and ends on its end tag. zh-CN: 一个 `table:table`; 读取器位于其开始标签, 结束于其结束标签. */
    private fun table(reader: XMLStreamReader, document: DocumentState, op: Op?): OdsSheetCount {
        val sheet = SheetState(Xml.attribute(reader, "name").orEmpty(), Xml.attribute(reader, "style-name")?.let { document.hiddenTable(it) } == true)
        var depth = 1
        while (depth > 0 && reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> when {
                    // A frame of `table:shapes`, placed from the top left of the sheet. zh-CN: `table:shapes` 中的框, 从工作表左上角定位.
                    reader.namespaceURI == DRAW_NS && reader.localName == "frame" -> frame(reader, null, null)?.let { sheet.frames += it }
                    reader.namespaceURI != TABLE_NS -> Xml.skip(reader)
                    reader.localName == "table-row" -> {
                        row(reader, sheet, document)
                        if (++sheet.rowElements % CANCEL_CHECK_ROWS == 0) op?.checkCancelled()
                    }
                    // Columns, row groups, header rows and the like hold rows, named ranges of the sheet or nothing the
                    // count needs. zh-CN: 列, 行组, 标题行等元素包含行, 工作表的命名区域, 或不含计数需要的内容.
                    else -> {
                        document.tableElement(reader)
                        depth++
                    }
                }
                XMLStreamConstants.END_ELEMENT -> depth--
            }
        }
        return sheet.result()
    }

    /** One `table:table-row`; the reader stands on its start tag and ends on its end tag. zh-CN: 一个 `table:table-row`; 读取器位于其开始标签, 结束于其结束标签. */
    private fun row(reader: XMLStreamReader, sheet: SheetState, document: DocumentState) {
        val repeat = repeat(reader, "number-rows-repeated")
        // The real place of the row group, whatever SODS drops (the streaming reader, D246). zh-CN: 行组的实际位置, 不受 SODS 丢弃的影响 (流式读取器, D246).
        val start = sheet.position
        sheet.position += repeat
        val dropped = repeat > BUGGED_COUNT
        if (dropped) {
            sheet.pendingRows += repeat
        } else {
            sheet.rows += sheet.pendingRows
            sheet.pendingRows = 0L
        }
        val top = sheet.rows
        var column = 0L
        // The last styled run of the row, used unless it ends the row with more than one cell.
        // zh-CN: 该行最后一个带样式的连续段, 除非它以多于一个单元格结束该行, 否则算作已用.
        var styledEnd = 0L
        var styledRepeat = 0L
        while (reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> {
                    if (reader.namespaceURI != TABLE_NS) {
                        Xml.skip(reader)
                        continue
                    }
                    when (reader.localName) {
                        "covered-table-cell" -> {
                            column += repeat(reader, "number-columns-repeated")
                            Xml.skip(reader)
                        }
                        "table-cell" -> {
                            val columns = repeat(reader, "number-columns-repeated")
                            val rowsSpanned = repeat(reader, "number-rows-spanned")
                            val columnsSpanned = repeat(reader, "number-columns-spanned")
                            val style = Xml.attribute(reader, "style-name")
                            val valueType = valueType(reader)
                            val validated = Xml.attribute(reader, "content-validation-name") != null
                            val links = links(reader, sheet, top, column)
                            val content = valueType != null || links >= 0L
                            if (valueType != null || sheet.cellText) sheet.content(start, repeat, column, columns)
                            if (styledRepeat > 0L) {
                                sheet.use(top, repeat, styledEnd)
                                styledRepeat = 0L
                            }
                            val cells = repeat * columns
                            val huge = columns > BUGGED_COUNT || dropped
                            val capped = minOf(columns, BUGGED_COUNT.toLong()) * minOf(repeat, BUGGED_COUNT.toLong())
                            // Counted whatever the cell holds: SODS drops every validation, also on empty unstyled cells.
                            // zh-CN: 不论单元格内容如何都计数: SODS 丢弃所有有效性, 空的无样式单元格上的也一样.
                            if (validated) sheet.validations += if (huge) capped else cells
                            when {
                                huge -> if (content) sheet.dropped += capped
                                content -> {
                                    sheet.cells += cells
                                    sheet.use(top, repeat, column + columns)
                                    if (rowsSpanned > 1L || columnsSpanned > 1L) sheet.use(top, maxOf(repeat, rowsSpanned), column + maxOf(columns, columnsSpanned))
                                    if (valueType == "float" && style != null && document.formatted(style)) sheet.numberFormats += cells
                                    if (links > 0L) sheet.links += links * cells
                                }
                                style != null -> {
                                    sheet.styledCells += cells
                                    styledEnd = column + columns
                                    styledRepeat = columns
                                }
                            }
                            column += columns
                        }
                        else -> Xml.skip(reader)
                    }
                }
                XMLStreamConstants.END_ELEMENT -> break
            }
        }
        if (styledRepeat == 1L) sheet.use(top, repeat, styledEnd) else if (styledRepeat > 1L) sheet.styledCells -= repeat * styledRepeat
        if (!dropped) sheet.rows += repeat
    }

    /**
     * The `office:value-type` of the cell, `formula` for a formula without one, null for neither.
     * zh-CN: 单元格的 `office:value-type`; 只有公式时为 `formula`, 两者都没有时为 null.
     */
    private fun valueType(reader: XMLStreamReader): String? {
        var formula = false
        for (i in 0 until reader.attributeCount) {
            val name = reader.getAttributeLocalName(i)
            val namespace = reader.getAttributeNamespace(i)
            if (name == "value-type" && namespace == OFFICE_NS) return reader.getAttributeValue(i)
            if (name == "formula" && namespace == TABLE_NS) formula = true
        }
        return if (formula) "formula" else null
    }

    /**
     * The hyperlinks (`text:a`) the cell holds, -1 when it holds no element (text, a comment, a picture); the reader
     * ends on the cell's end tag. A frame holding an object is added to [sheet] with the cell at [row] / [column].
     * [SheetState.cellText] tells whether the cell holds text as the SODS sheet parser reads it (roadmap P7.4): characters,
     * a space, a tab or a line break in a paragraph (`text:p`, `text:h`, at any depth outside comments and frames), or a
     * second paragraph.
     * zh-CN: 单元格中的超链接 (`text:a`) 数; 不含任何元素 (文本, 批注, 图片) 时为 -1; 读取器结束于单元格的结束标签. 含对象的框连同
     * [row] / [column] 处的单元格加入 [sheet]. [SheetState.cellText] 表示单元格是否含 SODS 工作表解析器读取的文本 (路线图 P7.4):
     * 段落 (`text:p`, `text:h`, 批注与框之外的任意深度) 中的字符, 空格, 制表符或换行, 或者第二个段落.
     */
    private fun links(reader: XMLStreamReader, sheet: SheetState, row: Long, column: Long): Long {
        var links = -1L
        var depth = 1
        var text = false
        // The depth of the paragraph being read and of the comment or frame being passed over, 0 outside.
        // zh-CN: 正在读取的段落与正在跳过的批注或框的深度, 在其外为 0.
        var paragraph = 0
        var ignored = 0
        var paragraphs = 0
        while (depth > 0 && reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> {
                    if (links < 0L) links = 0L
                    if (depth == 1 && reader.localName == "frame" && reader.namespaceURI == DRAW_NS) {
                        frame(reader, row.toIndex(), column.toIndex())?.let { sheet.frames += it }
                        continue
                    }
                    if (reader.localName == "a" && reader.namespaceURI == TEXT_NS) links++
                    depth++
                    if (ignored == 0 && !text) {
                        val namespace = reader.namespaceURI
                        val name = reader.localName
                        if (paragraph == 0) {
                            when {
                                namespace == OFFICE_NS && name == "annotation" || namespace == DRAW_NS && name == "frame" -> ignored = depth
                                namespace == TEXT_NS && (name == "p" || name == "h") -> {
                                    paragraph = depth
                                    if (++paragraphs > 1) text = true
                                }
                            }
                        } else if (namespace == TEXT_NS) {
                            when (name) {
                                "s", "tab" -> if (textCount(reader) > 0) text = true
                                "line-break" -> text = true
                            }
                        }
                    }
                }
                XMLStreamConstants.CHARACTERS, XMLStreamConstants.CDATA, XMLStreamConstants.SPACE ->
                    if (paragraph > 0 && ignored == 0 && reader.textLength > 0) text = true
                XMLStreamConstants.END_ELEMENT -> {
                    if (depth == ignored) ignored = 0
                    if (depth == paragraph) paragraph = 0
                    depth--
                }
            }
        }
        sheet.cellText = text
        return links
    }

    /**
     * The `text:c` of a `text:s` or `text:tab` as SODS reads it: 1 when missing or not a number.
     * zh-CN: SODS 读取的 `text:s` 或 `text:tab` 的 `text:c`: 缺失或不是数字时为 1.
     */
    internal fun textCount(reader: XMLStreamReader): Int = Xml.attribute(reader, "c")?.takeIf { it.isNotEmpty() }?.toIntOrNull() ?: 1

    private fun Long.toIndex(): Int = coerceAtMost(Int.MAX_VALUE.toLong()).toInt()

    /**
     * One `draw:frame`: an [OdsObjectFrame] when it holds a `draw:object` with a link, else null (a picture, a text box);
     * the reader stands on its start tag and ends on its end tag.
     * zh-CN: 一个 `draw:frame`: 含带链接的 `draw:object` 时为 [OdsObjectFrame], 否则为 null (图片, 文本框); 读取器位于其开始标签,
     * 结束于其结束标签.
     */
    private fun frame(reader: XMLStreamReader, row: Int?, column: Int?): OdsObjectFrame? {
        var name: String? = null
        var x: String? = null
        var y: String? = null
        var width: String? = null
        var height: String? = null
        for (i in 0 until reader.attributeCount) {
            val value = reader.getAttributeValue(i)
            when (reader.getAttributeNamespace(i)) {
                DRAW_NS -> if (reader.getAttributeLocalName(i) == "name") name = value.takeIf { it.isNotBlank() }
                SVG_NS -> when (reader.getAttributeLocalName(i)) {
                    "x" -> x = value
                    "y" -> y = value
                    "width" -> width = value
                    "height" -> height = value
                }
            }
        }
        var href: String? = null
        var depth = 1
        while (depth > 0 && reader.hasNext()) {
            when (reader.next()) {
                XMLStreamConstants.START_ELEMENT -> {
                    if (depth == 1 && href == null && reader.localName == "object" && reader.namespaceURI == DRAW_NS) {
                        href = (0 until reader.attributeCount)
                            .firstOrNull { reader.getAttributeLocalName(it) == "href" && reader.getAttributeNamespace(it) == XLINK_NS }
                            ?.let { reader.getAttributeValue(it) }
                    }
                    depth++
                }
                XMLStreamConstants.END_ELEMENT -> depth--
            }
        }
        val folder = href?.let { objectFolder(it) } ?: return null
        return OdsObjectFrame(name, folder, x, y, width, height, row, column)
    }

    /**
     * The package folder of an object link (`./Object 1`, `Object 1/`), null for a link out of the package.
     * zh-CN: 对象链接 (`./Object 1`, `Object 1/`) 在包内的目录; 指向包外的链接为 null.
     */
    internal fun objectFolder(href: String): String? {
        val path = href.trim().removePrefix("./").trimEnd('/')
        if (path.isEmpty() || path.startsWith("/") || path.startsWith("../") || path.contains("://")) return null
        return path
    }

    private fun repeat(reader: XMLStreamReader, name: String): Long =
        Xml.attribute(reader, name)?.toLongOrNull()?.coerceAtLeast(1L) ?: 1L

    /** Styles, named ranges and filters of the document. zh-CN: 文档的样式, 命名区域与筛选. */
    internal class DocumentState {

        /** Cell style name to data style name. zh-CN: 单元格样式名到数据样式名. */
        private val dataStyles = HashMap<String, String>()

        /** Number styles other than the general one. zh-CN: 常规以外的数字样式. */
        private val formattedNumberStyles = HashSet<String>()

        /** Table styles that hide their sheet (`table:display="false"`). zh-CN: 隐藏其工作表的表格样式 (`table:display="false"`). */
        private val hiddenTableStyles = HashSet<String>()

        /** The table style whose properties come next, null after any other style. zh-CN: 接下来是其属性的表格样式; 其他样式之后为 null. */
        private var tableStyle: String? = null

        var namedRanges = 0
        var filters = 0

        /** Reads the data styles and common cell styles of a `styles.xml` stream. zh-CN: 读取 `styles.xml` 流中的数据样式与公共单元格样式. */
        internal fun scanStyles(input: InputStream) {
            val reader = Xml.reader(input)
            try {
                while (reader.hasNext()) {
                    if (reader.next() != XMLStreamConstants.START_ELEMENT) continue
                    when (reader.namespaceURI) {
                        STYLE_NS -> styleElement(reader)
                        NUMBER_NS -> if (reader.localName == "number-style") numberStyle(reader)
                    }
                }
            } catch (e: XMLStreamException) {
                throw XlsxFailure.invalidFile("cannot read the ods styles: ${e.message}", e)
            } finally {
                runCatching { reader.close() }
            }
        }

        fun formatted(cellStyle: String): Boolean = dataStyles[cellStyle]?.let { it in formattedNumberStyles } == true

        fun hiddenTable(tableStyle: String): Boolean = tableStyle in hiddenTableStyles

        /** An element of the style namespace; the reader stays on its start tag. zh-CN: 样式命名空间的元素; 读取器停在其开始标签. */
        fun styleElement(reader: XMLStreamReader) {
            when (reader.localName) {
                "style" -> cellStyle(reader)
                "table-properties" -> tableStyle?.let { if (Xml.attribute(reader, "display") == "false") hiddenTableStyles += it }
                "default-style" -> tableStyle = null
            }
        }

        fun cellStyle(reader: XMLStreamReader) {
            val family = Xml.attribute(reader, "family")
            tableStyle = if (family == "table") Xml.attribute(reader, "name") else null
            if (family != "table-cell") return
            val name = Xml.attribute(reader, "name") ?: return
            val data = Xml.attribute(reader, "data-style-name") ?: return
            dataStyles[name] = data
        }

        /**
         * A `number:number-style`: general when its only part is a `number:number` without decimal places or grouping.
         * zh-CN: 一个 `number:number-style`: 唯一的部分是不带小数位与千位分隔的 `number:number` 时为常规格式.
         */
        fun numberStyle(reader: XMLStreamReader) {
            val name = Xml.attribute(reader, "name")
            var general = true
            var parts = 0
            var depth = 1
            while (depth > 0 && reader.hasNext()) {
                when (reader.next()) {
                    XMLStreamConstants.START_ELEMENT -> {
                        if (depth == 1) {
                            parts++
                            val plainNumber = reader.localName == "number" && reader.namespaceURI == NUMBER_NS &&
                                Xml.attribute(reader, "decimal-places") == null && Xml.attribute(reader, "grouping") != "true"
                            if (!plainNumber) general = false
                        }
                        depth++
                    }
                    XMLStreamConstants.END_ELEMENT -> depth--
                }
            }
            if (name != null && (!general || parts != 1)) formattedNumberStyles += name
        }

        /** A named range or expression, or a database range; the reader stays on its start tag. zh-CN: 命名区域或命名表达式, 或数据库区域; 读取器停在其开始标签. */
        fun tableElement(reader: XMLStreamReader) {
            when (reader.localName) {
                "named-range", "named-expression" -> namedRanges++
                "database-range" -> if (Xml.attribute(reader, "display-filter-buttons") == "true") filters++
            }
        }

    }

    private class SheetState(val name: String, val hidden: Boolean) {

        /** The real 0-based row after the rows read so far. zh-CN: 已读各行之后的实际 0 基行号. */
        var position = 0L

        /** Whether the cell [links] read last holds text. zh-CN: [links] 最近读取的单元格是否含文本. */
        var cellText = false

        private var firstRow = Long.MAX_VALUE
        private var lastRow = 0L
        private var firstColumn = Long.MAX_VALUE
        private var lastColumn = 0L

        var rows = 0L
        var pendingRows = 0L
        var usedRows = 0L
        var usedColumns = 0L
        var cells = 0L
        var styledCells = 0L
        var dropped = 0L
        var numberFormats = 0L
        var links = 0L
        var validations = 0L
        var rowElements = 0
        val frames = ArrayList<OdsObjectFrame>()

        fun use(top: Long, rowCount: Long, columnEnd: Long) {
            usedRows = maxOf(usedRows, top + rowCount)
            usedColumns = maxOf(usedColumns, columnEnd)
        }

        /**
         * Cells with content at the real 0-based [row] / [column], [rowCount] by [columnCount], cut to the xlsx sheet size.
         * zh-CN: 实际 0 基位置 [row] / [column] 处 [rowCount] 行 [columnCount] 列的带内容单元格, 截到 xlsx 工作表尺寸.
         */
        fun content(row: Long, rowCount: Long, column: Long, columnCount: Long) {
            val limits = SheetLimits.XLSX
            if (row >= limits.maxRows || column >= limits.maxColumns) return
            firstRow = minOf(firstRow, row + 1)
            lastRow = maxOf(lastRow, minOf(row + rowCount, limits.maxRows.toLong()))
            firstColumn = minOf(firstColumn, column + 1)
            lastColumn = maxOf(lastColumn, minOf(column + columnCount, limits.maxColumns.toLong()))
        }

        private fun streamUsed(): CellRange? =
            if (lastRow == 0L) null else CellRange(firstRow.toInt(), firstColumn.toInt(), lastRow.toInt(), lastColumn.toInt())

        fun result(): OdsSheetCount = OdsSheetCount(
            name,
            rows.coerceAtMost(Int.MAX_VALUE.toLong()).toInt(),
            usedRows.coerceAtMost(Int.MAX_VALUE.toLong()).toInt(),
            usedColumns.coerceAtMost(Int.MAX_VALUE.toLong()).toInt(),
            cells + styledCells,
            dropped,
            numberFormats,
            links,
            validations,
            frames,
            hidden,
            streamUsed(),
        )

    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import com.github.miachm.sods.Borders
import com.github.miachm.sods.Color
import com.github.miachm.sods.ConditionalFormat
import com.github.miachm.sods.OfficeAnnotation
import com.github.miachm.sods.OfficePercentage
import com.github.miachm.sods.SheetImage
import com.github.miachm.sods.SodsBridge
import com.github.miachm.sods.SpreadSheet
import com.github.miachm.sods.Style
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.PasswordProbe
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.HeapBudget
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.CfRule
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.ConditionalFormats
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleStyle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.X14Rules
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Images
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFCellStyle
import org.apache.poi.hssf.usermodel.HSSFClientAnchor
import org.apache.poi.hssf.usermodel.HSSFComment
import org.apache.poi.hssf.usermodel.HSSFPicture
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.hssf.util.HSSFColor
import org.apache.poi.ss.formula.SheetNameFormatter
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellStyle
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.Font
import org.apache.poi.ss.usermodel.FormulaError
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.VerticalAlignment
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.util.Units
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFFont
import org.apache.poi.xssf.usermodel.XSSFGraphicFrame
import org.apache.poi.xssf.usermodel.XSSFPicture
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.poi.xssf.usermodel.extensions.XSSFCellBorder
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import java.io.File
import java.io.FilterOutputStream
import java.io.IOException
import java.io.OutputStream
import java.time.Duration
import java.util.Locale
import java.util.TreeSet
import kotlin.math.roundToInt
import kotlin.math.roundToLong

/**
 * Writes any POI workbook as an ods package (roadmap P7.2, D276), the mirror of [OdsImporter]: every sheet is built in
 * one pass through [SodsBridge.SheetBuilder] and SODS writes the package. What ods cannot hold, or SODS cannot write, is
 * dropped and counted by kind into one `ODS_LOSSY` warning; formulas go out as OpenFormula (`of:=`, D274), and a formula
 * [OdsFormula] cannot convert keeps its cached value with an `ODS_FORMULA_KEPT_VALUE` warning.
 *
 * - Values: numbers, text, booleans; a number with a date format becomes a date (whole days with a date only format), a
 *   date-time, or a duration (a time only format below one day, or an elapsed `[h]` format, not negative); a number with
 *   a `%` format becomes a percentage; error values become their text. Number formats other than the defaults the
 *   import gives each value type, rich text runs and error cells count as losses.
 * - Styles: font (bold, italic, underline, strike-through, color, size and family where they differ from the default
 *   font), solid fill, borders, horizontal and vertical alignment, wrapping and the text format `@`.
 * - Structure: merges (one overlapping an earlier one is dropped), comments, column widths (every column of the used
 *   extent gets its width, so the sheet looks as it does in Excel), hidden rows and columns, row heights that differ
 *   from the default, column default styles, pictures (anchored at their top left cell), freeze panes, tab colors,
 *   hidden sheets, and `cellIs` / `expression` conditional formats with the base cell of their relative references
 *   (D278). Hyperlinks, data validations, named ranges, auto filters, drawings other than pictures and charts, other
 *   conditional format types and sheet protection count as losses.
 * - Charts: written as ODF chart objects by [OdsChartWriter] (roadmap P7.6); a chart it cannot write counts into
 *   `charts`, one it writes without some of its parts into `chart details`.
 *
 * SODS builds the whole document in its own model before it writes, next to the POI workbook already in memory, so a
 * save is refused with `LIMIT_EXCEEDED` above [limit] cells (D277).
 *
 * zh-CN: 把任意 POI 工作簿写为 ods 包 (路线图 P7.2, D276), 与 [OdsImporter] 对称: 每个工作表经 [SodsBridge.SheetBuilder] 一次构建, 由 SODS
 * 写出整个包. ods 容纳不了或 SODS 写不出的内容被丢弃, 按种类计入一条 `ODS_LOSSY` 警告; 公式以 OpenFormula (`of:=`, D274) 写出,
 * [OdsFormula] 转换不了的公式保留其缓存值并给出 `ODS_FORMULA_KEPT_VALUE` 警告.
 * - 值: 数字, 文本, 布尔值; 带日期格式的数字成为日期 (只含日期的格式且为整天时), 日期时间, 或时长 (只含时间的格式且小于一天, 或 `[h]` 累计格式,
 *   不为负); 带 `%` 格式的数字成为百分比; 错误值写为其文本. 导入为各值类型给出的默认格式以外的数字格式, 富文本分段与错误单元格计为损失.
 * - 样式: 字体 (粗体, 斜体, 下划线, 删除线, 颜色, 与默认字体不同的字号与字体名), 纯色填充, 边框, 水平与垂直对齐, 自动换行与文本格式 `@`.
 * - 结构: 合并区域 (与之前的重叠者被丢弃), 批注, 列宽 (已用范围内的每一列都写出宽度, 使工作表与在 Excel 中看起来一致), 隐藏的行与列,
 *   与默认值不同的行高, 列的默认样式, 图片 (锚定在其左上角单元格), 冻结窗格, 标签颜色, 隐藏的工作表, 以及带相对引用基准单元格的
 *   `cellIs` / `expression` 条件格式 (D278). 超链接, 数据有效性, 命名范围, 自动筛选, 图片与图表以外的绘图, 其他类型的条件格式与工作表保护计为损失.
 * - 图表: 由 [OdsChartWriter] 写为 ODF 图表对象 (路线图 P7.6); 无法写出的图表计入 `charts`, 写出时丢失部分内容的图表计入 `chart details`.
 *
 * SODS 先在自身模型中构建整个文档再写出, 与已在内存中的 POI 工作簿并存, 因此超过 [limit] 个单元格时以 `LIMIT_EXCEEDED` 拒绝保存 (D277).
 */
object OdsExporter {

    /** The share of the xlsx full-load limit an ods save may use (D277). zh-CN: ods 保存可用的 xlsx 整载上限比例 (D277). */
    const val SAVE_FACTOR = 0.5

    const val RICH_TEXT = "rich text"
    const val ERROR_VALUES = "error values"
    const val COVERED_VALUES = "values in cells covered by merges"
    const val OVERLAPPING_MERGES = "overlapping merges"
    const val DRAWINGS = "drawings other than pictures"
    const val SHEET_PROTECTION = "sheet protections"

    /** The cell limit of an ods save. zh-CN: ods 保存的单元格上限. */
    fun limit(): Long = (HeapBudget.bound(XlsxContract.MAX_CELLS_FULL_LOAD) * SAVE_FACTOR).toLong()

    /**
     * Writes [workbook] as ods to [out], which stays open, and returns the warnings; above [maxCells] cells the save is
     * refused with `LIMIT_EXCEEDED`.
     * zh-CN: 把 [workbook] 以 ods 写到 [out] ([out] 保持打开), 返回警告; 超过 [maxCells] 个单元格时以 `LIMIT_EXCEEDED` 拒绝保存.
     */
    fun export(workbook: Workbook, out: OutputStream, op: Op? = null, maxCells: Long = limit()): List<String> {
        if (workbook is SXSSFWorkbook) throw XlsxFailure.unsupported("a streamed workbook cannot be saved as ods; write xlsx and convert it")
        checkLimit(workbook, maxCells)
        val run = Run(workbook, op)
        val spread = try {
            SpreadSheet().also { spread -> for (i in 0 until workbook.numberOfSheets) spread.appendSheet(run.sheet(workbook.getSheetAt(i), i)) }
        } catch (e: OutOfMemoryError) {
            throw XlsxFailure.limitExceeded("the workbook does not fit in the free Java heap of this device as ods; save it as xlsx")
        }
        op?.checkCancelled()
        try {
            spread.save(NonClosing(out))
        } catch (e: OutOfMemoryError) {
            throw XlsxFailure.limitExceeded("the workbook does not fit in the free Java heap of this device as ods; save it as xlsx")
        } catch (e: IOException) {
            throw e
        } catch (e: XlsxFailure) {
            throw e
        } catch (e: RuntimeException) {
            throw IOException("SODS cannot write the ods workbook: $e", e)
        }
        return run.warnings()
    }

    /**
     * Writes [workbook] as ods to [out], which stays open, encrypted with [password] when it is not null ([tempDir] holds
     * the plain package meanwhile; [OdsCrypto] encrypts it from the file, roadmap P7.3, D279), and returns the warnings.
     * Every ods output of the plugin goes through here.
     * zh-CN: 把 [workbook] 以 ods 写到 [out] ([out] 保持打开), [password] 不为 null 时加密 (期间明文包放在 [tempDir], 由 [OdsCrypto]
     * 从文件加密, 路线图 P7.3, D279), 返回警告.
     * 插件的所有 ods 输出都经过这里.
     */
    fun write(workbook: Workbook, out: OutputStream, password: String?, tempDir: File, op: Op? = null): List<String> {
        val key = PasswordProbe.given(password) ?: return export(workbook, out, op)
        val plain = File.createTempFile("ods-plain-", ".ods", tempDir)
        try {
            val warnings = plain.outputStream().buffered().use { export(workbook, it, op) }
            op?.checkCancelled()
            OdsCrypto.encrypt(plain, out, key, tempDir, op)
            return warnings
        } finally {
            plain.delete()
        }
    }

    private fun checkLimit(workbook: Workbook, limit: Long) {
        var cells = 0L
        for (sheet in workbook) for (row in sheet) cells += row.physicalNumberOfCells
        if (cells <= limit) return
        val bound = if (HeapBudget.bound(XlsxContract.MAX_CELLS_FULL_LOAD) < XlsxContract.MAX_CELLS_FULL_LOAD) " with the free Java heap of this device" else ""
        throw XlsxFailure.limitExceeded("the workbook holds $cells cells, more than the $limit an ods save allows$bound; save it as xlsx")
    }

    /** The ODF border of a POI border side, null for none. zh-CN: POI 边框对应的 ODF 边框, 无边框时为 null. */
    fun border(style: BorderStyle?, rgb: Int?): String? {
        val (width, line) = when (style) {
            null, BorderStyle.NONE -> return null
            BorderStyle.THIN -> THIN to "solid"
            BorderStyle.MEDIUM -> MEDIUM to "solid"
            BorderStyle.THICK -> THICK to "solid"
            BorderStyle.HAIR, BorderStyle.DOTTED -> THIN to "dotted"
            BorderStyle.DASHED -> THIN to "dashed"
            BorderStyle.MEDIUM_DASHED -> MEDIUM to "dashed"
            BorderStyle.DASH_DOT -> THIN to "dash-dot"
            BorderStyle.MEDIUM_DASH_DOT, BorderStyle.SLANTED_DASH_DOT -> MEDIUM to "dash-dot"
            BorderStyle.DASH_DOT_DOT -> THIN to "dash-dot-dot"
            BorderStyle.MEDIUM_DASH_DOT_DOT -> MEDIUM to "dash-dot-dot"
            BorderStyle.DOUBLE -> MEDIUM to "double"
        }
        return "$width $line #%06x".format(Locale.ROOT, rgb ?: 0)
    }

    /**
     * The value kind a number with [format] (a date format when [date]) takes in ods, from the parts of the format.
     * zh-CN: 带 [format] 的数字 ([date] 表示日期格式) 在 ods 中的值种类, 依据格式中的各部分.
     */
    internal fun numberKind(format: String?, date: Boolean, value: Double): NumberKind {
        val text = stripLiterals(format ?: "")
        if (!date) return if (text.contains('%')) NumberKind.PERCENT else NumberKind.NUMBER
        val elapsed = ELAPSED.containsMatchIn(text)
        val plain = ELAPSED.replace(text, "").replace(AM_PM, "").lowercase(Locale.ROOT)
        val hasTime = elapsed || plain.contains('h') || plain.contains('s')
        val hasDate = plain.contains('y') || plain.contains('d') || (!hasTime && plain.contains('m'))
        return when {
            (elapsed || !hasDate) && hasTime && value >= 0.0 && (elapsed || value < 1.0) -> NumberKind.DURATION
            !hasTime && value == Math.floor(value) -> NumberKind.DATE
            else -> NumberKind.DATE_TIME
        }
    }

    /** Text of a format without quoted parts, escapes and colors / conditions. zh-CN: 去掉引号部分, 转义与颜色 / 条件后的格式文本. */
    private fun stripLiterals(format: String): String {
        val out = StringBuilder(format.length)
        var i = 0
        while (i < format.length) {
            val c = format[i]
            when (c) {
                '"' -> {
                    val end = format.indexOf('"', i + 1)
                    i = if (end < 0) format.length else end + 1
                    continue
                }
                '\\', '_', '*' -> {
                    i += 2
                    continue
                }
                '[' -> {
                    val end = format.indexOf(']', i + 1)
                    val inner = if (end < 0) "" else format.substring(i + 1, end)
                    if (ELAPSED_INNER.matches(inner)) out.append('[').append(inner).append(']')
                    i = if (end < 0) format.length else end + 1
                    continue
                }
                ';' -> break
                else -> out.append(c)
            }
            i++
        }
        return out.toString()
    }

    /** How a number goes out (D276). zh-CN: 数字的写出方式 (D276). */
    internal enum class NumberKind(val formats: Set<String>) {
        NUMBER(setOf("general")),
        PERCENT(setOf("0.00%")),
        DATE(setOf("yyyy-mm-dd", "yyyy\\-mm\\-dd")),
        DATE_TIME(setOf("yyyy-mm-dd hh:mm:ss", "yyyy\\-mm\\-dd hh:mm:ss", "yyyy\\-mm\\-dd\\ hh:mm:ss")),
        DURATION(setOf("[h]:mm:ss")),
    }

    private class Run(private val workbook: Workbook, private val op: Op?) {

        private val losses = LinkedHashMap<String, Long>()

        private var keptFormulas = 0L

        private var firstKept: String? = null

        private val styles = HashMap<Int, Style?>()

        private val variants = HashMap<VariantKey, Style?>()

        private val defaultFont: Font = workbook.getFontAt(0)

        private val date1904 = when (workbook) {
            is XSSFWorkbook -> workbook.isDate1904
            is HSSFWorkbook -> workbook.internalWorkbook.isUsing1904DateWindowing
            else -> false
        }

        private val limits = SheetLimits.forFormat(if (workbook is HSSFWorkbook) XlsxContract.FORMAT_XLS else XlsxContract.FORMAT_XLSX)

        private var visited = 0

        fun loss(kind: String, count: Long = 1L) {
            if (count > 0) losses[kind] = (losses[kind] ?: 0L) + count
        }

        fun warnings(): List<String> = listOfNotNull(
            OdsImporter.lossy(losses),
            firstKept?.let {
                XlsxWarningCodes.encode(XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE, "$keptFormulas formulas could not be converted and keep their cached values, the first at $it")
            },
        )

        fun sheet(source: Sheet, index: Int): com.github.miachm.sods.Sheet {
            op?.checkCancelled()
            val comments = comments(source)
            val pictures = pictures(source)
            val merges = source.mergedRegions.filter { it.firstRow >= 0 && it.firstColumn >= 0 && it.numberOfCells >= 2 }.sortedWith(compareBy({ it.firstRow }, { it.firstColumn }))
            var rows = 0
            var columns = 0
            for (row in source) {
                if (row.lastCellNum > 0) columns = maxOf(columns, row.lastCellNum.toInt())
                rows = maxOf(rows, row.rowNum + 1)
            }
            for (merge in merges) {
                rows = maxOf(rows, merge.lastRow + 1)
                columns = maxOf(columns, merge.lastColumn + 1)
            }
            for ((row, cells) in comments) {
                rows = maxOf(rows, row + 1)
                columns = maxOf(columns, cells.lastKey() + 1)
            }
            for (picture in pictures) {
                rows = maxOf(rows, picture.row + 1)
                columns = maxOf(columns, picture.column + 1)
            }
            columns = maxOf(columns, lastAttributedColumn(source) + 1, 1)
            val located = located(source)
            // A bounded rule range past the cells widens the sheet so its empty cells keep the rule, unless that would make the
            // sheet larger than CF_EXTENT_CELLS (or than the cells already make it); whole rows or columns stay clipped.
            // zh-CN: 超出单元格范围的有界规则范围会扩大工作表, 让其中的空单元格保留规则, 除非这样会使工作表超过 CF_EXTENT_CELLS (或单元格本身已达到的大小);
            // 整行或整列的范围仍按已用范围裁剪.
            val extent = maxOf(rows.toLong() * columns, CF_EXTENT_CELLS)
            for (item in located) for (range in item.ranges.orEmpty()) {
                if (range.lastRow >= limits.maxRows || range.lastColumn >= limits.maxColumns) continue
                val wider = maxOf(rows, range.lastRow).toLong() * maxOf(columns, range.lastColumn)
                if (wider > extent) continue
                rows = maxOf(rows, range.lastRow)
                columns = maxOf(columns, range.lastColumn)
            }
            val target = com.github.miachm.sods.Sheet(source.sheetName, 0, columns)
            val builder = SodsBridge.SheetBuilder(target)
            for (merge in merges) builder.merge(merge.firstRow, merge.firstColumn, merge.lastRow - merge.firstRow + 1, merge.lastColumn - merge.firstColumn + 1)
            val columnStyles = IntArray(columns) { source.getColumnStyle(it)?.index?.toInt() ?: -1 }
            columns(source, builder, columns, columnStyles)
            val rules = rules(source, located, rows, columns)
            val anchors = pictures.groupBy { it.row }.mapValues { (_, list) -> list.map { it.column }.toSortedSet() }
            val visit = TreeSet<Int>()
            for (row in source) visit += row.rowNum
            visit += comments.keys
            visit += anchors.keys
            for (rule in rules) for (range in rule.ranges) for (r in range.firstRow..range.lastRow) visit += r
            for (r in visit) row(source, builder, r, columns, columnStyles, comments[r], anchors[r], rules)
            builder.finish()
            loss(OVERLAPPING_MERGES, builder.droppedMerges().toLong())
            for (picture in pictures) target.addImage(picture.image)
            for (chart in charts(source)) target.addChart(chart)
            sheetExtras(source, target, index)
            return target
        }

        // ---------------------------------------------------------------- rows and cells

        private fun row(
            source: Sheet,
            builder: SodsBridge.SheetBuilder,
            r: Int,
            columns: Int,
            columnStyles: IntArray,
            comments: Map<Int, String>?,
            anchors: Set<Int>?,
            rules: List<Rule>,
        ) {
            val row = source.getRow(r)
            val height = row?.takeIf { it.height != source.defaultRowHeight && !it.zeroHeight }?.let { it.heightInPoints * 25.4 / 72.0 }
            builder.row(r, height, row?.zeroHeight == true)
            val rowStyle = row?.takeIf { it.isFormatted }?.rowStyle?.index?.toInt()
            val segments = segments(rules, r, columns)
            val points = TreeSet<Int>()
            if (row != null) for (cell in row) if (cell.columnIndex < columns) points += cell.columnIndex
            comments?.keys?.let(points::addAll)
            anchors?.let(points::addAll)
            var next = 0
            for (c in points) {
                gap(builder, next, c, rowStyle, columnStyles, segments)
                point(builder, row?.getCell(c), c, comments?.get(c), rowStyle ?: columnStyles[c], segments, source.sheetName, r)
                next = c + 1
            }
            gap(builder, next, columns, rowStyle, columnStyles, segments)
        }

        /**
         * Empty cells from [from] until [until] that need a style: all of them in a formatted row, those under a
         * conditional format otherwise. zh-CN: 从 [from] 到 [until] 之间需要样式的空单元格: 带格式的行全部需要, 否则只有条件格式覆盖的.
         */
        private fun gap(builder: SodsBridge.SheetBuilder, from: Int, until: Int, rowStyle: Int?, columnStyles: IntArray, segments: List<Segment>) {
            if (from >= until) return
            var c = from
            while (c < until) {
                val covered = segments.any { c in it.first..it.last }
                if (rowStyle == null && !covered) {
                    c = segments.filter { it.first > c }.minOfOrNull { it.first }?.coerceAtMost(until) ?: until
                    continue
                }
                val styleIndex = rowStyle ?: columnStyles[c]
                val keys = ruleKeys(segments, c)
                var end = c + 1
                while (end < until && (rowStyle ?: columnStyles[end]) == styleIndex && ruleKeys(segments, end) == keys &&
                    (rowStyle != null || segments.any { end in it.first..it.last })
                ) end++
                variant(styleIndex, false, keys)?.let { builder.blank(c, end - c, it) }
                c = end
            }
        }

        private fun point(builder: SodsBridge.SheetBuilder, cell: Cell?, c: Int, comment: String?, fallbackStyle: Int, segments: List<Segment>, sheet: String, r: Int) {
            if (++visited % CANCEL_CHECK_CELLS == 0) op?.checkCancelled()
            val keys = ruleKeys(segments, c)
            val annotation = comment?.let { OfficeAnnotation(it, null) }
            if (cell == null) {
                val style = variant(fallbackStyle, false, keys)
                if (annotation != null) builder.cell(c, null, null, style, annotation) else builder.blank(c, 1, style)
                return
            }
            val styleIndex = cell.cellStyle?.index?.toInt() ?: fallbackStyle
            var formula: String? = null
            var type = cell.cellType
            if (type == CellType.FORMULA) {
                val excel = cell.cellFormula
                formula = if (cell.isPartOfArrayFormulaGroup) null else OdsFormula.toOdf(excel)
                if (formula == null) {
                    keptFormulas++
                    if (firstKept == null) firstKept = "${SheetNameFormatter.format(sheet)}!${Ranges.columnLetters(c + 1)}${r + 1}"
                }
                type = cell.cachedFormulaResultType
            }
            var iso = false
            val value: Any? = when (type) {
                CellType.NUMERIC -> {
                    val (number, isoDate) = number(cell.numericCellValue, cell.cellStyle)
                    iso = isoDate
                    number
                }
                CellType.STRING -> {
                    val text = cell.richStringCellValue
                    if (formula == null && text.numFormattingRuns() > 0) loss(RICH_TEXT)
                    text.string
                }
                CellType.BOOLEAN -> cell.booleanCellValue
                CellType.ERROR -> {
                    if (cell.cellType != CellType.FORMULA || formula == null) loss(ERROR_VALUES)
                    runCatching { FormulaError.forInt(cell.errorCellValue).string }.getOrDefault("#N/A")
                }
                else -> null
            }
            val written = builder.cell(c, value, formula, variant(styleIndex, iso, keys), annotation)
            if (!written && (value != null || formula != null || annotation != null)) loss(COVERED_VALUES)
        }

        /** The ods value of a number in [style], and whether it takes the ISO date style. zh-CN: [style] 中数字的 ods 值, 以及是否使用 ISO 日期样式. */
        private fun number(value: Double, style: CellStyle?): Pair<Any?, Boolean> {
            if (!value.isFinite()) return null to false
            val format = style?.dataFormatString
            val date = style != null && DateUtil.isADateFormat(style.dataFormat.toInt(), format) && DateUtil.isValidExcelDate(value)
            val kind = numberKind(format, date, value)
            val normalized = format?.lowercase(Locale.ROOT)
            if (normalized != null && normalized != "@" && normalized !in NumberKind.NUMBER.formats && normalized !in kind.formats) loss(OdsImporter.NUMBER_FORMATS)
            return when (kind) {
                NumberKind.NUMBER -> value to false
                NumberKind.PERCENT -> OfficePercentage(value) to false
                NumberKind.DURATION -> Duration.ofMillis((value * MILLIS_PER_DAY).roundToLong()) to false
                NumberKind.DATE -> DateUtil.getLocalDateTime(value, date1904).toLocalDate() to true
                NumberKind.DATE_TIME -> DateUtil.getLocalDateTime(value, date1904, true) to false
            }
        }

        // ---------------------------------------------------------------- columns

        /**
         * The last column (from 0, within [ATTRIBUTE_COLUMNS]) with a width, hidden flag or style of its own, -1 for none.
         * zh-CN: 带自身宽度, 隐藏标记或样式的最后一列 (从 0 起, [ATTRIBUTE_COLUMNS] 以内), 没有时为 -1.
         */
        private fun lastAttributedColumn(sheet: Sheet): Int {
            if (sheet is XSSFSheet) {
                val cols = sheet.ctWorksheet.colsList.flatMap { it.colList }
                return cols.filter { it.isSetWidth || it.hidden || it.isSetStyle }.maxOfOrNull { minOf(it.max, ATTRIBUTE_COLUMNS.toLong()).toInt() - 1 } ?: -1
            }
            val default = sheet.defaultColumnWidth * 256
            for (c in ATTRIBUTE_COLUMNS - 1 downTo 0) {
                if (sheet.getColumnWidth(c) != default || sheet.isColumnHidden(c) || sheet.getColumnStyle(c) != null) return c
            }
            return -1
        }

        /** Every column of the sheet with its width, hidden flag and default style, in runs. zh-CN: 工作表每一列的宽度, 隐藏标记与默认样式, 按连续段写出. */
        private fun columns(source: Sheet, builder: SodsBridge.SheetBuilder, columns: Int, columnStyles: IntArray) {
            var c = 0
            while (c < columns) {
                val width = width(source, c)
                val hidden = source.isColumnHidden(c)
                var end = c + 1
                while (end < columns && width(source, end) == width && source.isColumnHidden(end) == hidden && columnStyles[end] == columnStyles[c]) end++
                builder.columns(end - c, width, hidden, columnStyles[c].takeIf { it >= 0 }?.let(::style))
                c = end
            }
        }

        /** Width in millimetres, rounded to hundredths. zh-CN: 宽度 (毫米), 舍入到百分位. */
        private fun width(sheet: Sheet, column: Int): Double = (sheet.getColumnWidthInPixels(column) * 25.4 / 96.0 * 100.0).roundToInt() / 100.0

        // ---------------------------------------------------------------- styles

        private data class VariantKey(val style: Int, val iso: Boolean, val rules: List<Int>)

        private lateinit var currentRules: List<Rule>

        /**
         * The style of POI style [index] (-1 for none) with the ISO date style when [iso] and the conditions of [keys].
         * zh-CN: POI 样式 [index] (-1 为无) 的样式, [iso] 时带 ISO 日期样式, 并带 [keys] 的条件.
         */
        private fun variant(index: Int, iso: Boolean, keys: List<Int>): Style? {
            if (!iso && keys.isEmpty()) return if (index < 0) null else style(index)
            return variants.getOrPut(VariantKey(index, iso, keys.map { currentRules[it].id })) {
                val base = if (index < 0) null else style(index)
                val copy = (base?.clone() as Style?) ?: Style()
                if (iso) copy.dataStyle = ISO_DATE
                for (key in keys) copy.addCondition(currentRules[key].condition)
                if (copy.isDefault) null else copy
            }
        }

        private fun style(index: Int): Style? = styles.getOrPut(index) { convert(workbook.getCellStyleAt(index)) }

        private fun convert(source: CellStyle): Style? {
            val style = Style()
            val font = workbook.getFontAt(source.fontIndex)
            style.isBold = font.bold
            style.isItalic = font.italic
            style.isUnderline = font.underline != Font.U_NONE
            style.isLineThrough = font.strikeout
            fontColor(font)?.takeIf { it != 0 }?.let { style.fontColor = color(it) }
            if (font.fontHeightInPoints != defaultFont.fontHeightInPoints) style.fontSize = font.fontHeightInPoints.toInt()
            if (font.fontName != defaultFont.fontName) style.fontFamily = font.fontName
            if (source.fillPattern != FillPatternType.NO_FILL) rgb(source.fillForegroundColorColor)?.let { style.backgroundColor = color(it) }
            borders(source)?.let { style.borders = it }
            style.textAligment = when (source.alignment) {
                HorizontalAlignment.LEFT -> Style.TEXT_ALIGMENT.Left
                HorizontalAlignment.CENTER, HorizontalAlignment.CENTER_SELECTION -> Style.TEXT_ALIGMENT.Center
                HorizontalAlignment.RIGHT -> Style.TEXT_ALIGMENT.Right
                else -> null
            }
            style.verticalTextAligment = when (source.verticalAlignment) {
                VerticalAlignment.TOP -> Style.VERTICAL_TEXT_ALIGMENT.Top
                VerticalAlignment.CENTER -> Style.VERTICAL_TEXT_ALIGMENT.Middle
                else -> null
            }
            style.isWrap = source.wrapText
            if (source.dataFormatString == "@") style.dataStyle = "@"
            return if (style.isDefault) null else style
        }

        private fun fontColor(font: Font): Int? = when (font) {
            is XSSFFont -> rgb(font.xssfColor)
            else -> (workbook as? HSSFWorkbook)?.let { rgb(it.customPalette.getColor(font.color)) }
        }

        private fun borders(source: CellStyle): Borders? {
            fun side(style: BorderStyle, xssf: XSSFCellBorder.BorderSide, hssf: Short): String? {
                val rgb = when (source) {
                    is XSSFCellStyle -> rgb(source.getBorderColor(xssf))
                    is HSSFCellStyle -> (workbook as? HSSFWorkbook)?.let { rgb(it.customPalette.getColor(hssf)) }
                    else -> null
                }
                return border(style, rgb)
            }
            val top = side(source.borderTop, XSSFCellBorder.BorderSide.TOP, source.topBorderColor)
            val bottom = side(source.borderBottom, XSSFCellBorder.BorderSide.BOTTOM, source.bottomBorderColor)
            val left = side(source.borderLeft, XSSFCellBorder.BorderSide.LEFT, source.leftBorderColor)
            val right = side(source.borderRight, XSSFCellBorder.BorderSide.RIGHT, source.rightBorderColor)
            if (top == null && bottom == null && left == null && right == null) return null
            return Borders(top != null, top, bottom != null, bottom, left != null, left, right != null, right)
        }

        private fun rgb(color: org.apache.poi.ss.usermodel.Color?): Int? = when (color) {
            is XSSFColor -> if (color.isAuto) null else (color.rgbWithTint ?: color.rgb)?.let(::pack)
            is HSSFColor -> if (color.index == HSSFColor.HSSFColorPredefined.AUTOMATIC.index) null else color.triplet?.let {
                (it[0].toInt() shl 16) or (it[1].toInt() shl 8) or it[2].toInt()
            }
            else -> null
        }

        private fun pack(bytes: ByteArray): Int? {
            if (bytes.size < 3) return null
            val o = bytes.size - 3
            return ((bytes[o].toInt() and 0xFF) shl 16) or ((bytes[o + 1].toInt() and 0xFF) shl 8) or (bytes[o + 2].toInt() and 0xFF)
        }

        private fun color(rgb: Int): Color = Color((rgb shr 16) and 0xFF, (rgb shr 8) and 0xFF, rgb and 0xFF)

        // ---------------------------------------------------------------- conditional formats

        /** A conditional format rule with its areas (from 0, clipped to the sheet). zh-CN: 条件格式规则及其区域 (从 0 起, 截至工作表范围). */
        private class Rule(val id: Int, val ranges: List<Area>, val condition: ConditionalFormat)

        /** A rectangle with corners from 0, inclusive. zh-CN: 两角从 0 起且包含在内的矩形. */
        private class Area(val firstRow: Int, val firstColumn: Int, val lastRow: Int, val lastColumn: Int)

        /** Columns [first]..[last] of a row under rule [rule] (an index into the rules). zh-CN: 一行中规则 [rule] (规则列表的下标) 覆盖的 [first]..[last] 列. */
        private class Segment(val first: Int, val last: Int, val rule: Int)

        private var nextRuleId = 0

        /** The conditional formats of [source], none when they cannot be read. zh-CN: [source] 的条件格式, 读不出时为空. */
        private fun located(source: Sheet): List<ConditionalFormats.Located> = try {
            ConditionalFormats.list(workbook, source, limits)
        } catch (_: RuntimeException) {
            emptyList()
        } catch (_: XlsxFailure) {
            emptyList()
        }

        private fun rules(source: Sheet, located: List<ConditionalFormats.Located>, rows: Int, columns: Int): List<Rule> {
            val rules = ArrayList<Rule>()
            for (item in located) {
                val ranges = item.ranges
                val raw = ranges?.let { condition(item.rule) }
                val style = applyStyle(item.rule.style)
                if (ranges.isNullOrEmpty() || raw == null || style == null) {
                    loss(OdsImporter.CONDITIONAL_FORMATS)
                    continue
                }
                val clipped = ranges.mapNotNull { range ->
                    val lastRow = minOf(range.lastRow, rows) - 1
                    val lastColumn = minOf(range.lastColumn, columns) - 1
                    if (range.firstRow - 1 > lastRow || range.firstColumn - 1 > lastColumn) null
                    else Area(range.firstRow - 1, range.firstColumn - 1, lastRow, lastColumn)
                }
                if (clipped.isEmpty()) continue
                val base = ranges.first()
                val address = "${odfSheet(source.sheetName)}.${Ranges.columnLetters(base.firstColumn)}${base.firstRow}"
                rules += Rule(nextRuleId++, clipped, SodsBridge.condition(style, raw, address))
            }
            currentRules = rules
            return rules
        }

        /** The ODF condition of [rule], null for one ods cannot hold. zh-CN: [rule] 对应的 ODF 条件, ods 容纳不了时为 null. */
        private fun condition(rule: CfRule): String? {
            val operands = rule.formulas.map { OdsFormula.toOdf(it)?.removePrefix(OdsFormula.PREFIX) ?: return null }
            return when (rule.type) {
                ConditionalFormats.CELL_IS -> when (rule.operator) {
                    "between" -> operands.takeIf { it.size == 2 }?.let { "cell-content-is-between(${it[0]},${it[1]})" }
                    "notBetween" -> operands.takeIf { it.size == 2 }?.let { "cell-content-is-not-between(${it[0]},${it[1]})" }
                    else -> {
                        val operator = OPERATORS[rule.operator] ?: return null
                        operands.singleOrNull()?.let { "cell-content()$operator$it" }
                    }
                }
                ConditionalFormats.EXPRESSION -> operands.singleOrNull()?.let { "is-true-formula($it)" }
                else -> null
            }
        }

        private fun applyStyle(rule: RuleStyle): Style? {
            val style = Style()
            rule.fontColor?.let { style.fontColor = color(it) }
            rule.bold?.let { style.isBold = it }
            rule.italic?.let { style.isItalic = it }
            rule.fill?.let { style.backgroundColor = color(it) }
            return if (style.isDefault) null else style
        }

        private fun segments(rules: List<Rule>, r: Int, columns: Int): List<Segment> {
            if (rules.isEmpty()) return emptyList()
            val segments = ArrayList<Segment>()
            for ((index, rule) in rules.withIndex()) {
                for (range in rule.ranges) {
                    if (r in range.firstRow..range.lastRow && range.firstColumn < columns) segments += Segment(range.firstColumn, minOf(range.lastColumn, columns - 1), index)
                }
            }
            return segments
        }

        private fun ruleKeys(segments: List<Segment>, c: Int): List<Int> {
            if (segments.isEmpty()) return emptyList()
            var keys: MutableList<Int>? = null
            for (segment in segments) {
                if (c in segment.first..segment.last) {
                    if (keys == null) keys = ArrayList(2)
                    if (segment.rule !in keys) keys += segment.rule
                }
            }
            return keys?.apply { sort() } ?: emptyList()
        }

        // ---------------------------------------------------------------- comments, pictures and the rest

        private fun comments(sheet: Sheet): Map<Int, java.util.TreeMap<Int, String>> {
            val result = java.util.TreeMap<Int, java.util.TreeMap<Int, String>>()
            val comments = try {
                sheet.cellComments
            } catch (_: RuntimeException) {
                emptyMap()
            }
            for ((address, comment) in comments) {
                val text = comment.string?.string
                if (text.isNullOrEmpty()) continue
                result.getOrPut(address.row) { java.util.TreeMap() }[address.column] = text
            }
            return result
        }

        private class Picture(val row: Int, val column: Int, val image: SheetImage)

        private fun pictures(sheet: Sheet): List<Picture> {
            val result = ArrayList<Picture>()
            when (sheet) {
                is XSSFSheet -> {
                    val drawing = sheet.drawingPatriarch ?: return result
                    val shapes = drawing.shapes
                    loss(DRAWINGS, shapes.count { it !is XSSFPicture && it !is XSSFGraphicFrame }.toLong())
                    for (picture in shapes.filterIsInstance<XSSFPicture>()) {
                        val anchor = picture.clientAnchor
                        val data = picture.pictureData
                        if (anchor == null || data == null) {
                            loss(OdsImporter.PICTURES)
                            continue
                        }
                        val emu = Units.EMU_PER_PIXEL.toDouble()
                        result += picture(sheet, anchor.row1, anchor.col1.toInt(), anchor.dx1 / emu, anchor.dy1 / emu, anchor.row2, anchor.col2.toInt(), anchor.dx2 / emu, anchor.dy2 / emu, data.data, data.mimeType)
                            ?: continue
                    }
                }
                is HSSFSheet -> {
                    val drawing = sheet.drawingPatriarch ?: return result
                    loss(DRAWINGS, drawing.children.count { it !is HSSFPicture && it !is HSSFComment }.toLong())
                    for (picture in drawing.children.filterIsInstance<HSSFPicture>()) {
                        val anchor = picture.anchor as? HSSFClientAnchor
                        val data = picture.pictureData
                        if (anchor == null || data == null) {
                            loss(OdsImporter.PICTURES)
                            continue
                        }
                        val c1 = anchor.col1.toInt()
                        val c2 = anchor.col2.toInt()
                        result += picture(
                            sheet, anchor.row1, c1, anchor.dx1 / 1024.0 * Images.columnPixels(sheet, c1), anchor.dy1 / 256.0 * Images.rowPixels(sheet, anchor.row1),
                            anchor.row2, c2, anchor.dx2 / 1024.0 * Images.columnPixels(sheet, c2), anchor.dy2 / 256.0 * Images.rowPixels(sheet, anchor.row2), data.data, data.mimeType,
                        ) ?: continue
                    }
                }
            }
            return result
        }

        private fun picture(sheet: Sheet, row1: Int, col1: Int, dx1: Double, dy1: Double, row2: Int, col2: Int, dx2: Double, dy2: Double, data: ByteArray?, mime: String?): Picture? {
            if (data == null || data.isEmpty() || row1 < 0 || col1 < 0) {
                loss(OdsImporter.PICTURES)
                return null
            }
            var width = dx2 - dx1
            for (c in col1 until col2) width += Images.columnPixels(sheet, c)
            var height = dy2 - dy1
            for (r in row1 until row2) height += Images.rowPixels(sheet, r)
            val image = SheetImage(data, mime ?: "image/png")
            image.anchorRow = row1
            image.anchorColumn = col1
            image.x = mm(dx1.coerceAtLeast(0.0))
            image.y = mm(dy1.coerceAtLeast(0.0))
            image.width = mm(width.coerceAtLeast(1.0))
            image.height = mm(height.coerceAtLeast(1.0))
            return Picture(row1, col1, image)
        }

        private fun mm(pixels: Double): String = "%.3fmm".format(Locale.ROOT, pixels * 25.4 / 96.0)

        /**
         * The charts of [sheet] as ODF chart objects (roadmap P7.6) at their pixel rectangles; a chart that is not written
         * counts into `charts`, one that loses parts into `chart details`. Charts exist only in xlsx workbooks here.
         * zh-CN: [sheet] 的图表, 作为位于其像素矩形处的 ODF 图表对象 (路线图 P7.6); 未写出的图表计入 `charts`, 丢失部分内容的图表计入
         * `chart details`. 这里只有 xlsx 工作簿含图表.
         */
        private fun charts(sheet: Sheet): List<SodsBridge.ChartObject> {
            if (sheet !is XSSFSheet || workbook !is XSSFWorkbook || sheet.drawingPatriarch == null) return emptyList()
            val models = try {
                Charts.read(workbook, sheet, limits)
            } catch (e: Exception) {
                loss(OdsImporter.CHARTS, Charts.frames(sheet).size.toLong())
                return emptyList()
            }
            val result = ArrayList<SodsBridge.ChartObject>()
            for (model in models) {
                op?.checkCancelled()
                val anchor = model.anchor
                val width = mm((anchor?.width ?: Charts.DEFAULT_WIDTH).coerceAtLeast(1.0))
                val height = mm((anchor?.height ?: Charts.DEFAULT_HEIGHT).coerceAtLeast(1.0))
                val parts = try {
                    OdsChartWriter.write(model, width, height, limits) { name -> if (name == null) sheet.sheetName else workbook.getSheet(name)?.sheetName }
                } catch (e: Exception) {
                    null
                }
                if (parts == null) {
                    loss(OdsImporter.CHARTS)
                    continue
                }
                if (parts.details.isNotEmpty()) loss(OdsImporter.CHART_DETAILS)
                val chart = SodsBridge.ChartObject(parts.content, parts.styles)
                chart.width = width
                chart.height = height
                chart.x = mm((anchor?.x ?: 0.0).coerceAtLeast(0.0))
                chart.y = mm((anchor?.y ?: 0.0).coerceAtLeast(0.0))
                result += chart
            }
            return result
        }

        private fun sheetExtras(source: Sheet, target: com.github.miachm.sods.Sheet, index: Int) {
            loss(OdsImporter.HYPERLINKS, runCatching { source.hyperlinkList.size.toLong() }.getOrDefault(0L))
            // The x14 validations are lost too (Q233 (b), D413). zh-CN: x14 有效性同样丢失 (Q233 (b), D413).
            val extensions = if (source is XSSFSheet) X14Rules.validations(source.ctWorksheet).size else 0
            loss(OdsImporter.VALIDATIONS, runCatching { source.dataValidations.size.toLong() }.getOrDefault(0L) + extensions)
            if (source is XSSFSheet && source.ctWorksheet.isSetAutoFilter) loss(OdsImporter.AUTO_FILTERS)
            if (source.protect) loss(SHEET_PROTECTION)
            if (index == 0) {
                loss(OdsImporter.NAMED_RANGES, workbook.allNames.count { !it.nameName.startsWith("_") && !it.isFunctionName }.toLong())
                if (workbook is HSSFWorkbook) loss(OdsImporter.AUTO_FILTERS, workbook.allNames.count { it.nameName.equals("_FilterDatabase", true) }.toLong())
            }
            source.paneInformation?.takeIf { it.isFreezePane }?.let { pane ->
                if (pane.horizontalSplitPosition > 0) target.freezeRows(pane.horizontalSplitPosition.toInt())
                if (pane.verticalSplitPosition > 0) target.freezeColumns(pane.verticalSplitPosition.toInt())
            }
            if (source is XSSFSheet) source.tabColor?.let(::rgb)?.let { target.tabColor = color(it) }
            if (workbook.isSheetHidden(index) || workbook.isSheetVeryHidden(index)) target.hideSheet()
        }

        /** A sheet name as an ODF cell address takes it. zh-CN: ODF 单元格地址中的工作表名. */
        private fun odfSheet(name: String): String = if (PLAIN_NAME.matches(name)) name else "'" + name.replace("'", "''") + "'"

    }

    /** Leaves the stream of the caller open (SODS closes the stream it writes to). zh-CN: 保持调用方的流打开 (SODS 会关闭其写入的流). */
    private class NonClosing(out: OutputStream) : FilterOutputStream(out) {

        override fun write(b: ByteArray, off: Int, len: Int) {
            out.write(b, off, len)
        }

        @Throws(IOException::class)
        override fun close() {
            flush()
        }

    }

    private const val THIN = "0.74pt"

    private const val MEDIUM = "1.76pt"

    private const val THICK = "2.49pt"

    private const val ISO_DATE = "YYYY-MM-DD"

    private const val MILLIS_PER_DAY = 86_400_000.0

    /** Columns beyond the used extent that may still carry a width, hidden flag or style. zh-CN: 已用范围之外仍可带宽度, 隐藏标记或样式的列数. */
    private const val ATTRIBUTE_COLUMNS = 1024

    private const val CANCEL_CHECK_CELLS = 4096

    /** The sheet size a conditional-format range may widen a small sheet to. zh-CN: 条件格式范围可把小工作表扩到的大小. */
    private const val CF_EXTENT_CELLS = 65_536L

    private val OPERATORS = mapOf("lt" to "<", "le" to "<=", "gt" to ">", "ge" to ">=", "eq" to "=", "ne" to "!=")

    private val ELAPSED = Regex("\\[(h+|m+|s+)]", RegexOption.IGNORE_CASE)

    private val ELAPSED_INNER = Regex("h+|m+|s+", RegexOption.IGNORE_CASE)

    private val AM_PM = Regex("am/pm|a/p", RegexOption.IGNORE_CASE)

    private val PLAIN_NAME = Regex("[A-Za-z_][A-Za-z0-9_]*")

}

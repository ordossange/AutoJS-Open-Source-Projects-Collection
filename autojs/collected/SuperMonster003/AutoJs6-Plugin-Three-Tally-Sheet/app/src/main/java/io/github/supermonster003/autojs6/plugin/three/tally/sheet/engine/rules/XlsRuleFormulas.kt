package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import org.apache.poi.hssf.model.HSSFFormulaParser
import org.apache.poi.hssf.record.CFRuleBase
import org.apache.poi.hssf.record.DVRecord
import org.apache.poi.hssf.record.RecordInputStream
import org.apache.poi.hssf.record.aggregates.CFRecordsAggregate
import org.apache.poi.hssf.usermodel.HSSFSheet
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.ptg.Area3DPtg
import org.apache.poi.ss.formula.ptg.AreaNPtg
import org.apache.poi.ss.formula.ptg.AreaPtg
import org.apache.poi.ss.formula.ptg.AreaPtgBase
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.formula.ptg.Ref3DPtg
import org.apache.poi.ss.formula.ptg.RefNPtg
import org.apache.poi.ss.formula.ptg.RefPtg
import org.apache.poi.ss.formula.ptg.RefPtgBase
import org.apache.poi.ss.formula.Formula
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellRangeAddressList
import org.apache.poi.util.LittleEndianByteArrayInputStream
import org.apache.poi.util.LittleEndianOutputStream
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream

/**
 * The formulas of xls conditional formats and data validations between the form BIFF8 stores and the text the plugin
 * shows (Q144 (a), D321 - D323). In the file every relative component of a reference is an offset from the cell being
 * evaluated: rows wrap at 65,536, columns at 256 (65,535 and 255 mean -1), for `RefN` / `AreaN` tokens as for `Ref3D` /
 * `Area3D`; absolute components hold the row or column itself. Excel and LibreOffice read it so, and Excel writes
 * relative 2D references as `RefN` / `AreaN`. POI instead parses a text into `Ref` / `Area` tokens holding the cell
 * itself with relative flags, which those programs then read as offsets, so 1.0.0 showed `MOD(B2,2)=0` on `B2:B11` as
 * `MOD(C3,2)=0`.
 *
 * The text side is POI's form anchored at the top-left corner of the box around all ranges of the rule (lowest first
 * row, lowest first column), which is the anchor Excel uses in xlsx and in its object model, and the anchor the xlsx
 * side of the plugin hands to Excel verbatim. [toFile] turns parsed text into the file form before a rule is stored,
 * [toPoi] / [text] turn stored tokens back. Records stay in the file form in memory, so cutting a range out of a rule
 * needs no new anchor, and a workbook the plugin does not touch is written back as it was read. Every relative
 * component is read as an offset, also in `Ref` / `Area` tokens: a file of 1.0.0 therefore reads back as Excel and
 * LibreOffice show it.
 *
 * zh-CN: xls 条件格式与数据有效性的公式在 BIFF8 存储形式与插件显示的文本之间转换 (Q144 (a), D321 - D323). 文件中引用的每个相对分量都是相对
 * 被求值单元格的偏移: 行按 65,536 回绕, 列按 256 回绕 (65,535 与 255 表示 -1), `RefN` / `AreaN` 与 `Ref3D` / `Area3D` 记号都是如此;
 * 绝对分量存放行列本身. Excel 与 LibreOffice 都这样读取, Excel 也把相对二维引用写成 `RefN` / `AreaN`. POI 则把文本解析成存放单元格本身并带
 * 相对标志的 `Ref` / `Area` 记号, 这两个程序会把它当作偏移读取, 所以 1.0.0 在 `B2:B11` 上的 `MOD(B2,2)=0` 显示为 `MOD(C3,2)=0`.
 *
 * 文本一侧是 POI 的形式, 锚定在规则全部区域外接框的左上角 (最小首行, 最小首列), 即 Excel 在 xlsx 与对象模型中使用的锚点, 也是插件 xlsx 一侧原样
 * 交给 Excel 的锚点. [toFile] 在存储规则前把解析后的文本转成文件形式, [toPoi] / [text] 再转回来. 记录在内存中保持文件形式, 因此从规则中
 * 裁掉区域不需要新锚点, 插件未改动的工作簿按读入时的样子写回. 每个相对分量都按偏移读取, `Ref` / `Area` 记号也一样: 因此 1.0.0 的文件读回
 * 时与 Excel 和 LibreOffice 的显示一致.
 */
internal object XlsRuleFormulas {

    private const val ROWS = 0xFFFF

    private const val COLUMNS = 0xFF

    /** BIFF8 record header (type, size) and the option flags of a DV record. zh-CN: BIFF8 记录头 (类型, 长度) 与 DV 记录的选项标志. */
    private const val DV_TEXTS_AT = 8

    /** A 0-based cell the formula text is relative to. zh-CN: 公式文本所相对的 0 基单元格. */
    class Anchor(val row: Int, val column: Int)

    /** The top-left corner of the box around [regions]. zh-CN: [regions] 外接框的左上角. */
    fun anchor(regions: Array<out CellRangeAddress>): Anchor = Anchor(regions.minOf { it.firstRow }, regions.minOf { it.firstColumn })

    /** The top-left corner of [region]. zh-CN: [region] 的左上角. */
    fun anchor(region: CellRangeAddress): Anchor = Anchor(region.firstRow, region.firstColumn)

    // ---------------------------------------------------------------- tokens

    /**
     * [ptgs] of POI's form, relative to [anchor], in the file form; tokens without a relative component are kept.
     * zh-CN: 把相对 [anchor] 的 POI 形式 [ptgs] 转成文件形式; 没有相对分量的记号保持不变.
     */
    fun toFile(ptgs: Array<Ptg>, anchor: Anchor): Array<Ptg> = Array(ptgs.size) { fileToken(ptgs[it], anchor) }

    /**
     * [ptgs] of the file form in POI's form relative to [anchor]; every relative component is read as an offset.
     * zh-CN: 把文件形式的 [ptgs] 转成相对 [anchor] 的 POI 形式; 每个相对分量都按偏移读取.
     */
    fun toPoi(ptgs: Array<Ptg>, anchor: Anchor): Array<Ptg> = Array(ptgs.size) { poiToken(ptgs[it], anchor) }

    /**
     * The text of [ptgs] of the file form relative to [anchor]; null when there is no formula.
     * zh-CN: 文件形式的 [ptgs] 相对 [anchor] 的文本; 没有公式时为 null.
     */
    fun text(workbook: HSSFWorkbook, ptgs: Array<Ptg>?, anchor: Anchor): String? =
        ptgs?.takeIf { it.isNotEmpty() }?.let { HSSFFormulaParser.toFormulaString(workbook, toPoi(it, anchor)) }

    private fun fileToken(ptg: Ptg, anchor: Anchor): Ptg = when {
        ptg is RefNPtg || ptg is AreaNPtg -> ptg
        ptg is Ref3DPtg && relative(ptg) -> ptg.copy().also { ref ->
            if (ref.isRowRelative) ref.row = (ref.row - anchor.row) and ROWS
            if (ref.isColRelative) ref.column = (ref.column - anchor.column) and COLUMNS
        }
        ptg is RefPtg && relative(ptg) -> RefNPtg(LittleEndianByteArrayInputStream(ByteArray(4))).also { ref ->
            ref.setClass(ptg.ptgClass)
            ref.isRowRelative = ptg.isRowRelative
            ref.isColRelative = ptg.isColRelative
            ref.row = if (ptg.isRowRelative) (ptg.row - anchor.row) and ROWS else ptg.row
            ref.column = if (ptg.isColRelative) (ptg.column - anchor.column) and COLUMNS else ptg.column
        }
        ptg is Area3DPtg && relative(ptg) -> ptg.copy().also { offsets(it, ptg, -anchor.row, -anchor.column) }
        ptg is AreaPtg && relative(ptg) -> AreaNPtg(LittleEndianByteArrayInputStream(ByteArray(8))).also { area ->
            area.setClass(ptg.ptgClass)
            offsets(area, ptg, -anchor.row, -anchor.column)
        }
        else -> ptg
    }

    private fun poiToken(ptg: Ptg, anchor: Anchor): Ptg = when {
        ptg is Ref3DPtg -> if (!relative(ptg)) ptg else ptg.copy().also { ref ->
            if (ref.isRowRelative) ref.row = (ref.row + anchor.row) and ROWS
            if (ref.isColRelative) ref.column = (ref.column + anchor.column) and COLUMNS
        }
        ptg is RefNPtg || (ptg is RefPtg && relative(ptg)) -> {
            val ref = ptg as RefPtgBase
            RefPtg(
                if (ref.isRowRelative) (ref.row + anchor.row) and ROWS else ref.row,
                if (ref.isColRelative) (ref.column + anchor.column) and COLUMNS else ref.column,
                ref.isRowRelative,
                ref.isColRelative,
            ).also { it.setClass(ptg.ptgClass) }
        }
        ptg is Area3DPtg -> if (!relative(ptg)) ptg else ptg.copy().also { offsets(it, ptg, anchor.row, anchor.column) }
        ptg is AreaNPtg || (ptg is AreaPtg && relative(ptg)) -> {
            val area = ptg as AreaPtgBase
            fun row(value: Int, relative: Boolean) = if (relative) (value + anchor.row) and ROWS else value
            fun column(value: Int, relative: Boolean) = if (relative) (value + anchor.column) and COLUMNS else value
            AreaPtg(
                row(area.firstRow, area.isFirstRowRelative), row(area.lastRow, area.isLastRowRelative),
                column(area.firstColumn, area.isFirstColRelative), column(area.lastColumn, area.isLastColRelative),
                area.isFirstRowRelative, area.isLastRowRelative, area.isFirstColRelative, area.isLastColRelative,
            ).also { it.setClass(ptg.ptgClass) }
        }
        else -> ptg
    }

    /** Copies the corners of [from] into [to], adding [rows] / [columns] to the relative components. zh-CN: 把 [from] 的角复制到 [to], 相对分量加上 [rows] / [columns]. */
    private fun offsets(to: AreaPtgBase, from: AreaPtgBase, rows: Int, columns: Int) {
        to.isFirstRowRelative = from.isFirstRowRelative
        to.isLastRowRelative = from.isLastRowRelative
        to.isFirstColRelative = from.isFirstColRelative
        to.isLastColRelative = from.isLastColRelative
        to.firstRow = if (from.isFirstRowRelative) (from.firstRow + rows) and ROWS else from.firstRow
        to.lastRow = if (from.isLastRowRelative) (from.lastRow + rows) and ROWS else from.lastRow
        to.firstColumn = if (from.isFirstColRelative) (from.firstColumn + columns) and COLUMNS else from.firstColumn
        to.lastColumn = if (from.isLastColRelative) (from.lastColumn + columns) and COLUMNS else from.lastColumn
    }

    private fun relative(ref: RefPtgBase) = ref.isRowRelative || ref.isColRelative

    private fun relative(area: AreaPtgBase) = area.isFirstRowRelative || area.isLastRowRelative || area.isFirstColRelative || area.isLastColRelative

    // ---------------------------------------------------------------- conditional formats

    /** The records of the conditional format at [index] of [sheet]. zh-CN: [sheet] 中第 [index] 个条件格式的记录. */
    fun formatting(sheet: HSSFSheet, index: Int): CFRecordsAggregate = sheet.sheet.conditionalFormattingTable.get(index)

    /**
     * Puts the formulas of every rule of the conditional format at [index] of [sheet], just parsed by POI, in the file form.
     * zh-CN: 把 [sheet] 中第 [index] 个条件格式里每条规则刚由 POI 解析的公式转成文件形式.
     */
    fun storeFormatting(sheet: HSSFSheet, index: Int) {
        val aggregate = formatting(sheet, index)
        val anchor = anchor(aggregate.header.cellRanges)
        for (i in 0 until aggregate.numberOfRules) {
            val rule = aggregate.getRule(i)
            rule.parsedExpression1?.let { rule.parsedExpression1 = toFile(it, anchor) }
            rule.parsedExpression2?.let { rule.parsedExpression2 = toFile(it, anchor) }
        }
    }

    /** The texts of the two formulas of [rule] relative to [anchor]. zh-CN: [rule] 两个公式相对 [anchor] 的文本. */
    fun texts(workbook: HSSFWorkbook, rule: CFRuleBase, anchor: Anchor): Pair<String?, String?> =
        text(workbook, rule.parsedExpression1, anchor) to text(workbook, rule.parsedExpression2, anchor)

    // ---------------------------------------------------------------- validations

    /** The anchor of the text of [record]. zh-CN: [record] 文本的锚点. */
    fun anchor(record: DVRecord): Anchor = anchor(record.cellRangeAddress.cellRangeAddresses)

    /**
     * [record], just built by POI, with its formulas in the file form.
     * zh-CN: 把 POI 刚建立的 [record] 的公式转成文件形式.
     */
    fun storeValidation(record: DVRecord): DVRecord {
        val anchor = anchor(record)
        val formulas = listOf(record.formula1.orEmpty(), record.formula2.orEmpty())
        val stored = formulas.map { toFile(it, anchor) }
        if (formulas.indices.all { i -> formulas[i].indices.all { formulas[i][it] === stored[i][it] } }) return record
        return rebuildValidation(record, stored[0], stored[1], record.cellRangeAddress.cellRangeAddresses.toList())
    }

    /**
     * [record] with the formulas [formula1] / [formula2] (null for none) and the ranges [ranges], everything else kept.
     * The fields of a DV record cannot be set and its constructor drops the IME mode bits of the option flags, so the
     * record is serialized, its formulas and range list written anew after the four texts, and the bytes read again; the
     * formulas may change their size (Q212 (a), Q214 (a)).
     * zh-CN: 把 [record] 的公式换成 [formula1] / [formula2] (null 表示没有), 区域换成 [ranges], 其余保持不变. DV 记录的字段不能修改, 其构造函数还会
     * 丢掉选项标志中的输入法模式位, 因此把记录序列化, 在四段文本之后重新写入公式与区域列表, 再读回字节; 公式的长度可以改变 (Q212 (a), Q214 (a)).
     */
    fun rebuildValidation(record: DVRecord, formula1: Array<Ptg>?, formula2: Array<Ptg>?, ranges: List<CellRangeAddress>): DVRecord {
        val bytes = record.serialize()
        var at = DV_TEXTS_AT
        // Prompt title, error title, prompt text, error text. zh-CN: 输入信息标题, 出错标题, 输入信息文本, 出错文本.
        repeat(4) {
            val chars = u16(bytes, at)
            val wide = (bytes[at + 2].toInt() and 1) != 0
            at += 3 + chars * (if (wide) 2 else 1)
        }
        val buffer = ByteArrayOutputStream(bytes.size + 64)
        buffer.write(bytes, 0, at)
        val out = LittleEndianOutputStream(buffer)
        for (tokens in listOf(formula1, formula2)) {
            val reserved = u16(bytes, at + 2)
            at += 4 + u16(bytes, at)
            // As DVRecord writes them: the token bytes only. zh-CN: 与 DVRecord 的写法相同: 只写记号字节.
            val formula = Formula.create(tokens)
            out.writeShort(formula.encodedTokenSize)
            out.writeShort(reserved)
            formula.serializeTokens(out)
        }
        val list = CellRangeAddressList()
        ranges.forEach(list::addCellRangeAddress)
        list.serialize(out)
        out.flush()
        val rebuilt = buffer.toByteArray()
        val length = rebuilt.size - 4
        rebuilt[2] = length.toByte()
        rebuilt[3] = (length shr 8).toByte()
        val input = RecordInputStream(ByteArrayInputStream(rebuilt))
        input.nextRecord()
        return DVRecord(input)
    }

    private fun Array<Ptg>?.orEmpty(): Array<Ptg> = this ?: emptyArray()

    private fun u16(bytes: ByteArray, at: Int) = (bytes[at].toInt() and 0xFF) or ((bytes[at + 1].toInt() and 0xFF) shl 8)

}

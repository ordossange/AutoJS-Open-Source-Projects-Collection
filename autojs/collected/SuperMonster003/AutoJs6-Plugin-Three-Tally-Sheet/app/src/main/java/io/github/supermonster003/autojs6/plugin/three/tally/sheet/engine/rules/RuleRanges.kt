package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.util.CellRangeAddress

/**
 * The areas a rule applies to (roadmap P2.5, D85). A rule covers one or more rectangles (`sqref` in xlsx, a range list
 * in xls). `clearRules(range)` works like Excel's "Clear Rules from Selected Cells": each rectangle loses the part inside
 * the range and keeps the rest as up to four rectangles, and a rule left without any is removed. Rules read back with
 * their rectangles joined by spaces (`'A1:B9 D1:D9'`), the order of the file.
 * zh-CN: 规则作用的区域 (路线图 P2.5, D85). 一条规则覆盖一个或多个矩形 (xlsx 的 `sqref`, xls 的范围列表). `clearRules(range)` 与 Excel
 * 的 "清除所选单元格的规则" 相同: 每个矩形去掉范围内的部分, 其余部分保留为至多四个矩形, 一个矩形也不剩的规则被删除. 规则读回时各矩形
 * 以空格连接 (`'A1:B9 D1:D9'`), 顺序与文件一致.
 */
internal object RuleRanges {

    /** [area] without [cut]: [area] itself when they do not meet, else up to four pieces. zh-CN: [area] 去掉 [cut] 后的部分. */
    fun subtract(area: CellRange, cut: CellRange): List<CellRange> {
        if (!meets(area, cut)) return listOf(area)
        val pieces = ArrayList<CellRange>(4)
        if (area.firstRow < cut.firstRow) pieces += CellRange(area.firstRow, area.firstColumn, cut.firstRow - 1, area.lastColumn)
        if (area.lastRow > cut.lastRow) pieces += CellRange(cut.lastRow + 1, area.firstColumn, area.lastRow, area.lastColumn)
        val top = maxOf(area.firstRow, cut.firstRow)
        val bottom = minOf(area.lastRow, cut.lastRow)
        if (area.firstColumn < cut.firstColumn) pieces += CellRange(top, area.firstColumn, bottom, cut.firstColumn - 1)
        if (area.lastColumn > cut.lastColumn) pieces += CellRange(top, cut.lastColumn + 1, bottom, area.lastColumn)
        return pieces
    }

    fun meets(a: CellRange, b: CellRange): Boolean =
        a.firstRow <= b.lastRow && b.firstRow <= a.lastRow && a.firstColumn <= b.lastColumn && b.firstColumn <= a.lastColumn

    /** Rectangles of an xlsx `sqref` list (`['A1:B2 D4', 'F1']`). zh-CN: xlsx `sqref` 列表中的矩形. */
    fun fromSqref(sqref: List<*>?, limits: SheetLimits): List<CellRange> =
        sqref.orEmpty().flatMap { it.toString().split(' ') }.filter { it.isNotBlank() }.map { Ranges.parse(it, limits) }

    /** An xlsx `sqref` entry: corners always written out (`B1:B1048576`), the way Excel writes them. zh-CN: xlsx `sqref` 条目. */
    fun sqref(range: CellRange): String =
        if (range.firstRow == range.lastRow && range.firstColumn == range.lastColumn) range.first.toA1() else range.first.toA1() + ":" + range.last.toA1()

    fun fromAddress(address: CellRangeAddress): CellRange =
        CellRange(address.firstRow + 1, address.firstColumn + 1, address.lastRow + 1, address.lastColumn + 1)

    fun address(range: CellRange): CellRangeAddress =
        CellRangeAddress(range.firstRow - 1, range.lastRow - 1, range.firstColumn - 1, range.lastColumn - 1)

    /** The `range` of a rule read back. zh-CN: 读回规则的 `range`. */
    fun text(ranges: List<CellRange>, limits: SheetLimits): String = ranges.joinToString(" ") { it.toA1(limits) }

    /** Most rectangles one `range` may name. zh-CN: 一个 `range` 至多可列出的矩形数. */
    const val MAX_AREAS = 1024

    /**
     * Parses the `range` of a rule: one or more rectangles separated by spaces (`'A1:B9 D1:D9'`), at most [MAX_AREAS].
     * zh-CN: 解析规则的 `range`: 以空格分隔的一个或多个矩形 (`'A1:B9 D1:D9'`), 至多 [MAX_AREAS] 个.
     */
    fun parse(text: String, limits: SheetLimits): List<CellRange> {
        val parts = text.split(' ').filter { it.isNotBlank() }
        if (parts.isEmpty()) throw XlsxFailure.rangeInvalid("\"$text\" is not a range")
        if (parts.size > MAX_AREAS) throw XlsxFailure.limitExceeded("a rule range names ${parts.size} rectangles, more than $MAX_AREAS")
        return parts.map { Ranges.parse(it, limits) }
    }

}

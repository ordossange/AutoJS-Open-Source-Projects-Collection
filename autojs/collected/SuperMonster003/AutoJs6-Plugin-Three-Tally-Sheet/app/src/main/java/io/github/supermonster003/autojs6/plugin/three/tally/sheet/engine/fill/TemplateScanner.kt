package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.util.CellReference
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * A row-direction structure of a sheet: a row block (`{{#path}}`) or a row condition (`{{?path}}` / `{{^path}}` across
 * cells) over the 0-based rows [first, last], with the structures nested in it.
 * zh-CN: 工作表的行方向结构: 行块 (`{{#path}}`) 或跨单元格的行条件 (`{{?path}}` / `{{^path}}`), 覆盖 0 基的 [first, last] 行,
 * 以及嵌套在其中的结构.
 */
internal class RowNode(
    val kind: TagKind,
    val path: FillPath,
    val first: Int,
    val last: Int,
    /** The cell of the opening tag, like B2. zh-CN: 开始标记所在单元格, 如 B2. */
    val cell: String,
    val children: List<RowNode>,
)

/**
 * The template structure of one sheet: its name and its row structures. Column blocks are found again after the rows
 * are expanded ([ColumnExpander]); the scan only checks them.
 * zh-CN: 一个工作表的模板结构: 名称与行方向结构. 列块在行展开之后重新查找 ([ColumnExpander]), 扫描只做检查.
 */
internal class SheetTemplate(
    /** The leading `{{#path}}` of a sheet per item. zh-CN: "每项一个 sheet" 开头的 `{{#path}}`. */
    val perItem: Tag?,
    /** The name pieces after [perItem] (and without its optional closing tag); null for a name without tags. zh-CN: [perItem] 之后的名称片段. */
    val name: List<Piece>?,
    val roots: List<RowNode>,
    /** The sheet holds any tag in its cells. zh-CN: 工作表单元格中含有标记. */
    val tagged: Boolean,
    val columns: Boolean,
)

/**
 * A column block or column condition ([tag]) opened on column [first] and closed on column [last] of 0-based [row].
 * zh-CN: 在 0 基 [row] 行的 [first] 列开始, [last] 列结束的列块或列条件 ([tag]).
 */
internal class ColumnSpan(val row: Int, val first: Int, val last: Int, val tag: Tag)

/**
 * Lexes and pairs every tag of a sheet (roadmap P9.1): pairs nest, a closing tag repeats the path of its opening tag,
 * blocks nest at most [XlsxContract.MAX_FILL_DEPTH] deep, row structures never share a row with a sibling, column blocks
 * open and close on one row and never nest or overlap, an in-cell condition holds no block, and an image placeholder
 * stands alone in its cell. Errors are `INVALID_ARGUMENT` with the sheet and cell.
 * zh-CN: 对工作表的每个标记做词法分析与配对 (路线图 P9.1): 配对相互嵌套, 结束标记重复开始标记的路径, 块至多嵌套
 * [XlsxContract.MAX_FILL_DEPTH] 层, 同级的行方向结构不共用一行, 列块在同一行开始和结束且不嵌套, 不重叠, 单元格内的条件不含块, 图片占位符
 * 独占单元格. 错误为 `INVALID_ARGUMENT`, 带工作表与单元格.
 */
internal object TemplateScanner {

    private class Open(val tag: Tag, val row: Int, val column: Int) {
        val children = ArrayList<RowNode>()
        var holdsStructure = false
        val cell: String get() = a1(row, column)
    }

    fun scan(sheet: Sheet): SheetTemplate {
        val sheetName = sheet.sheetName
        val (perItem, name) = scanName(sheetName)
        val stack = ArrayList<Open>()
        val roots = ArrayList<RowNode>()
        val spans = ArrayList<ColumnSpan>()
        var tagged = false
        for (row in sheet) {
            for (cell in row) {
                val text = textOf(cell) ?: continue
                if (TemplateLexer.plain(text)) continue
                val r = cell.rowIndex
                val c = cell.columnIndex
                val pieces = located(sheetName, r, c) { TemplateLexer.lex(text) { "" } }
                if (pieces.none { it is Tag }) continue
                tagged = true
                checkImage(pieces, sheetName, r, c)
                for (piece in pieces) {
                    val tag = piece as? Tag ?: continue
                    when {
                        tag.kind.opens -> {
                            if (tag.kind == TagKind.ROWS || tag.kind == TagKind.COLUMNS) {
                                val depth = stack.count { it.tag.kind == TagKind.ROWS || it.tag.kind == TagKind.COLUMNS } + 1
                                if (depth > XlsxContract.MAX_FILL_DEPTH) {
                                    throw fail("${tag.source} nests blocks $depth deep, above ${XlsxContract.MAX_FILL_DEPTH}", sheetName, r, c)
                                }
                            }
                            if (tag.kind.columnward && stack.any { it.tag.kind.columnward }) {
                                throw fail("${tag.source} opens inside the column block ${stack.last { it.tag.kind.columnward }.let { "${it.tag.source} at ${it.cell}" }}; column blocks do not nest", sheetName, r, c)
                            }
                            stack += Open(tag, r, c)
                        }
                        tag.kind == TagKind.CLOSE -> close(tag, stack, roots, spans, sheetName, r, c)
                    }
                }
            }
        }
        stack.lastOrNull()?.let { throw fail("${it.tag.source} is never closed with {{/${it.tag.path.source}}}", sheetName, it.row, it.column) }
        checkSpans(spans, sheetName)
        return SheetTemplate(perItem, name, roots, tagged, spans.isNotEmpty())
    }

    private fun close(tag: Tag, stack: ArrayList<Open>, roots: ArrayList<RowNode>, spans: ArrayList<ColumnSpan>, sheet: String, r: Int, c: Int) {
        val open = stack.removeLastOrNull() ?: throw fail("${tag.source} closes nothing", sheet, r, c)
        if (open.tag.path.source != tag.path.source) {
            throw fail("${tag.source} does not close ${open.tag.source} opened at ${open.cell}", sheet, r, c)
        }
        val sameCell = open.row == r && open.column == c
        val parent = stack.lastOrNull()
        when (open.tag.kind) {
            TagKind.WHEN, TagKind.UNLESS -> if (sameCell) {
                if (open.holdsStructure) throw fail("the condition ${open.tag.source} inside one cell holds a block; conditions inside a cell hold only text and values", sheet, r, c)
                return
            } else {
                attach(RowNode(open.tag.kind, open.tag.path, open.row, r, open.cell, open.children), parent, roots, sheet)
            }
            TagKind.ROWS -> attach(RowNode(TagKind.ROWS, open.tag.path, open.row, r, open.cell, open.children), parent, roots, sheet)
            else -> {
                if (open.row != r) throw fail("the column block ${open.tag.source} opened at ${open.cell} must close on the same row", sheet, r, c)
                if (open.children.isNotEmpty() || open.holdsStructure) {
                    throw fail("the column block ${open.tag.source} opened at ${open.cell} holds a row block or condition", sheet, r, c)
                }
                spans += ColumnSpan(r, open.column, c, open.tag)
            }
        }
        parent?.holdsStructure = true
    }

    private fun attach(node: RowNode, parent: Open?, roots: ArrayList<RowNode>, sheet: String) {
        val siblings = parent?.children ?: roots
        val previous = siblings.lastOrNull()
        if (previous != null && previous.last >= node.first) {
            throw XlsxFailure.invalid("template: the blocks opened at ${previous.cell} and ${node.cell} share row ${node.first + 1}; nest one in the other or move one").at(sheet, node.cell)
        }
        siblings += node
    }

    /** Column blocks over the same columns repeat together; others must not overlap. zh-CN: 同列的列块一起复制; 其他列块不能重叠. */
    private fun checkSpans(spans: List<ColumnSpan>, sheet: String) {
        val distinct = spans.distinctBy { it.first to it.last }
        for (i in distinct.indices) {
            for (j in i + 1 until distinct.size) {
                val a = distinct[i]
                val b = distinct[j]
                if (a.first <= b.last && b.first <= a.last) {
                    throw XlsxFailure.invalid(
                        "template: the column blocks at ${a1(a.row, a.first)} (${columns(a)}) and ${a1(b.row, b.first)} (${columns(b)}) overlap; column blocks repeat the same columns or none in common",
                    ).at(sheet, a1(b.row, b.first))
                }
            }
        }
    }

    /**
     * The column blocks and column conditions of a sheet whose rows are expanded (P9.3): the scan has checked them, so
     * this only pairs the tags of each row again. Rows may have been copied or deleted since, so the row structures are
     * not scanned again.
     * zh-CN: 行已展开的工作表中的列块与列条件 (P9.3): 扫描时已检查过, 这里只在每行内重新配对标记. 行可能已被复制或删除, 所以不再扫描行方向结构.
     */
    fun columnSpans(sheet: Sheet): List<ColumnSpan> {
        val spans = ArrayList<ColumnSpan>()
        val open = ArrayList<Pair<Tag, Int>>()
        for (row in sheet) {
            open.clear()
            for (cell in row) {
                val text = textOf(cell) ?: continue
                if (TemplateLexer.plain(text)) continue
                val pieces = runCatching { TemplateLexer.lex(text) { "" } }.getOrNull() ?: continue
                for (piece in pieces) {
                    val tag = piece as? Tag ?: continue
                    when {
                        tag.kind.opens -> open += tag to cell.columnIndex
                        tag.kind == TagKind.CLOSE -> {
                            val at = open.indexOfLast { it.first.path.source == tag.path.source }
                            if (at < 0) continue
                            val (opening, column) = open[at]
                            while (open.size > at) open.removeAt(open.size - 1)
                            if (opening.kind.columnward) spans += ColumnSpan(row.rowNum, column, cell.columnIndex, opening)
                        }
                    }
                }
            }
        }
        return spans
    }

    private fun columns(span: ColumnSpan) ="${CellReference.convertNumToColString(span.first)}:${CellReference.convertNumToColString(span.last)}"

    /** An image placeholder takes its cell alone (structural tags and conditions aside). zh-CN: 图片占位符独占单元格 (结构标记与条件除外). */
    private fun checkImage(pieces: List<Piece>, sheet: String, r: Int, c: Int) {
        if (pieces.none { it is Tag && it.kind == TagKind.IMAGE }) return
        val values = pieces.count { it is Tag && (it.kind == TagKind.IMAGE || it.kind == TagKind.VALUE) }
        val text = pieces.any { it is Text && it.text.isNotBlank() }
        if (values > 1 || text) throw fail("an image placeholder must be alone in its cell", sheet, r, c)
    }

    /**
     * The sheet name: an optional leading `{{#path}}` (a sheet per item, optionally closed by `{{/path}}` at the end)
     * and `{{path}}` values.
     * zh-CN: sheet 名: 可选的开头 `{{#path}}` (每项一个 sheet, 可在末尾用 `{{/path}}` 关闭) 与 `{{path}}` 值.
     */
    private fun scanName(name: String): Pair<Tag?, List<Piece>?> {
        if (TemplateLexer.plain(name)) return null to null
        val pieces = try {
            TemplateLexer.lex(name) { "in the sheet name" }
        } catch (e: XlsxFailure) {
            throw e.at(name)
        }
        if (pieces.none { it is Tag }) return null to null
        val first = pieces.first() as? Tag
        val perItem = first?.takeIf { it.kind == TagKind.ROWS }
        var rest = if (perItem != null) pieces.drop(1) else pieces
        val last = rest.lastOrNull() as? Tag
        if (perItem != null && last != null && last.kind == TagKind.CLOSE && last.path.source == perItem.path.source) rest = rest.dropLast(1)
        rest.filterIsInstance<Tag>().firstOrNull { it.kind != TagKind.VALUE }?.let {
            throw XlsxFailure.invalid("template: the sheet name '$name' holds ${it.source}; a sheet name takes {{#path}} at its start and {{path}} values").at(name)
        }
        return perItem to rest
    }

    /** The text of a string cell, null for other cells. zh-CN: 字符串单元格的文本, 其他单元格为 null. */
    fun textOf(cell: Cell): String? = if (cell.cellType == CellType.STRING) cell.stringCellValue else null

    fun a1(row: Int, column: Int): String = CellReference(row, column).formatAsString(false)

    private fun fail(detail: String, sheet: String, r: Int, c: Int): XlsxFailure = XlsxFailure.invalid("template: $detail").at(sheet, a1(r, c))

    private inline fun <T> located(sheet: String, r: Int, c: Int, block: () -> T): T = try {
        block()
    } catch (e: XlsxFailure) {
        throw if (e.ref != null) e else e.at(sheet, a1(r, c))
    }

}

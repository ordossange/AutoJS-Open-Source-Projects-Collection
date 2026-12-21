package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.CellWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.Sheet
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * Places the picture of an `{{image:path}}` placeholder over its cell (roadmap P9.4).
 * zh-CN: 把 `{{image:path}}` 占位符的图片放到其单元格上 (路线图 P9.4).
 */
internal fun interface ImageSink {
    /**
     * Places the picture [value] names (a reference string or an image object) over [cell]; answers why it cannot,
     * null when placed.
     * zh-CN: 把 [value] (引用字符串或图片对象) 所指的图片放到 [cell] 上; 无法放置时返回原因, 放置成功返回 null.
     */
    fun place(cell: Cell, value: Any): String?
}

/**
 * The last pass of a fill (roadmap P9.1): renders the tags of each string cell in its scope. A cell holding a single
 * value placeholder (structural tags aside) takes the value with its type: a number, a boolean, a date (date format
 * kept, or the `dateFormat` option, or `yyyy-mm-dd hh:mm:ss`), null (cleared, style kept) or a `{ f }` formula; a
 * placeholder among other text turns into text, keeping the rich text runs of the template. `{{?path}}` / `{{^path}}`
 * pairs inside one cell keep or drop their text.
 * zh-CN: 填充的最后一遍 (路线图 P9.1): 在各自的作用域中渲染每个字符串单元格的标记. 单元格只有一个值占位符 (结构标记除外) 时按类型
 * 写入: 数字, 布尔, 日期 (沿用已有的日期格式, 或 `dateFormat` 选项, 或 `yyyy-mm-dd hh:mm:ss`), null (清空, 保留样式) 或 `{ f }`
 * 公式; 与其他文字混排的占位符转成文本, 保留模板的富文本格式段. 单元格内的 `{{?path}}` / `{{^path}}` 配对保留或删除其中的文字.
 */
internal class CellRenderer(
    private val editor: BookEditor,
    private val report: FillReport,
    dateFormat: String?,
    private val images: ImageSink?,
) {

    private val text = FillText(dateFormat, editor.poi.date1904)

    private val dateSpec: StyleSpec? = dateFormat?.let { StyleSpec.numberFormat(it, XlsxContract.KEY_DATE_FORMAT) }

    private sealed class Out {
        class Literal(val text: String, val source: Int) : Out()
        class Value(val tag: Tag, val value: Any?) : Out()
        class Image(val tag: Tag, val value: Any?) : Out()
    }

    private class Context(val pieces: List<Piece>, val partner: IntArray, val source: String, val scope: DataScope, val sheet: String, val cell: String)

    /** Rendered cells. zh-CN: 渲染过的单元格数. */
    var rendered: Long = 0
        private set

    /**
     * Renders every string cell of [sheet] in the scope [scopeAt] gives (0-based row and column);
     * [DataScope.VERBATIM] or null leaves the cell as it is.
     * zh-CN: 在 [scopeAt] 给出的作用域 (0 基行列) 中渲染 [sheet] 的每个字符串单元格; [DataScope.VERBATIM] 或 null 时保持原样.
     */
    fun renderSheet(sheet: Sheet, check: () -> Unit, scopeAt: (row: Int, column: Int) -> DataScope?) {
        val cells = ArrayList<Cell>()
        for (row in sheet) {
            for (cell in row) {
                val source = TemplateScanner.textOf(cell) ?: continue
                if (!TemplateLexer.plain(source)) cells += cell
            }
        }
        for ((i, cell) in cells.withIndex()) {
            if (i and 0xFF == 0) check()
            val scope = scopeAt(cell.rowIndex, cell.columnIndex) ?: continue
            if (scope === DataScope.VERBATIM) continue
            render(cell, scope)
        }
    }

    fun render(cell: Cell, scope: DataScope) {
        val source = TemplateScanner.textOf(cell) ?: return
        if (TemplateLexer.plain(source)) return
        val sheetName = cell.sheet.sheetName
        val ref = TemplateScanner.a1(cell.rowIndex, cell.columnIndex)
        located(sheetName, ref) {
            val pieces = TemplateLexer.lex(source) { "" }
            val context = Context(pieces, pair(pieces), source, scope, sheetName, ref)
            val out = ArrayList<Out>()
            emit(context, 0, pieces.size, out)
            write(cell, context, out)
        }
        rendered++
    }

    /** The index of the closing tag paired inside the cell with each opening tag, -1 for other pieces. zh-CN: 每个开始标记在单元格内配对的结束标记下标. */
    private fun pair(pieces: List<Piece>): IntArray {
        val partner = IntArray(pieces.size) { -1 }
        val stack = ArrayList<Int>()
        for ((i, piece) in pieces.withIndex()) {
            val tag = piece as? Tag ?: continue
            if (tag.kind.opens) {
                stack += i
            } else if (tag.kind == TagKind.CLOSE) {
                val top = stack.lastOrNull() ?: continue
                if ((pieces[top] as Tag).path.source == tag.path.source) {
                    stack.removeAt(stack.size - 1)
                    partner[top] = i
                    partner[i] = top
                }
            }
        }
        return partner
    }

    private fun emit(context: Context, from: Int, to: Int, out: MutableList<Out>) {
        var i = from
        while (i < to) {
            val piece = context.pieces[i]
            if (piece is Text) {
                out += Out.Literal(piece.text, piece.start)
                i++
                continue
            }
            val tag = piece as Tag
            when {
                tag.kind == TagKind.VALUE || tag.kind == TagKind.IMAGE -> {
                    val lookup = context.scope.lookup(tag.path)
                    when {
                        lookup.found -> out += if (tag.kind == TagKind.VALUE) Out.Value(tag, lookup.value) else Out.Image(tag, lookup.value)
                        else -> {
                            report.missing(tag.path, context.sheet, context.cell)
                            if (report.keep) out += Out.Literal(context.source.substring(tag.start, tag.end), tag.start)
                        }
                    }
                }
                (tag.kind == TagKind.WHEN || tag.kind == TagKind.UNLESS) && context.partner[i] > i -> {
                    val close = context.partner[i]
                    val lookup = context.scope.lookup(tag.path)
                    if (!lookup.found) report.missing(tag.path, context.sheet, context.cell)
                    when {
                        !lookup.found && report.keep -> {
                            out += Out.Literal(context.source.substring(tag.start, context.pieces[close].end), tag.start)
                        }
                        DataScope.truthy(lookup) != tag.kind.inverted -> emit(context, i + 1, close, out)
                    }
                    i = close + 1
                    continue
                }
                // Tags of blocks and conditions that span cells, rows or columns render as nothing.
                // zh-CN: 跨单元格, 行或列的块与条件的标记渲染为空.
                else -> Unit
            }
            i++
        }
    }

    private fun write(cell: Cell, context: Context, out: List<Out>) {
        val image = out.firstOrNull { it is Out.Image } as Out.Image?
        if (image != null) {
            cell.setBlank()
            val value = image.value ?: return
            val failure = images?.place(cell, value) ?: if (images == null) "the request gives no images" else return
            val reference = ((value as? Map<*, *>)?.get(FillImages.KEY_PATH) ?: value).toString()
            report.imageFailed(reference, failure, context.sheet, context.cell)
            when (report.missing) {
                XlsxContract.MISSING_ERROR -> throw XlsxFailure.invalid("template: ${image.tag.source} cannot place '$reference': $failure")
                XlsxContract.MISSING_KEEP -> cell.setCellValue(context.source.substring(image.tag.start, image.tag.end))
            }
            return
        }
        val meaningful = out.filter { it !is Out.Literal || it.text.isNotEmpty() }
        val single = meaningful.singleOrNull() as? Out.Value
        if (single != null) {
            typed(cell, single)
            return
        }
        if (meaningful.isEmpty()) {
            cell.setBlank()
            return
        }
        val runs = SourceRuns.of(cell.richStringCellValue)
        val builder = StringBuilder()
        val spans = if (runs != null) ArrayList<Triple<Int, Int, Int>>() else null
        for (o in out) {
            when (o) {
                is Out.Literal -> {
                    val start = builder.length
                    builder.append(o.text)
                    if (spans != null) {
                        var from = start
                        var run = runs!!.runAt(o.source)
                        for (k in 1 until o.text.length) {
                            val next = runs.runAt(o.source + k)
                            if (next != run) {
                                spans += Triple(from, start + k, run)
                                from = start + k
                                run = next
                            }
                        }
                        spans += Triple(from, builder.length, run)
                    }
                }
                is Out.Value -> {
                    val start = builder.length
                    builder.append(
                        text.of(o.value)
                            ?: throw XlsxFailure.invalid("template: ${o.tag.source} is an object or an array; text takes a number, a string, a boolean, a date or null"),
                    )
                    spans?.add(Triple(start, builder.length, runs!!.runAt(o.tag.start)))
                }
                is Out.Image -> Unit
            }
            if (builder.length > CellWriter.MAX_TEXT) {
                throw XlsxFailure.limitExceeded("template: the filled text has more than ${CellWriter.MAX_TEXT} characters")
            }
        }
        if (builder.isEmpty()) {
            cell.setBlank()
            return
        }
        val result = builder.toString()
        if (runs != null) cell.setCellValue(runs.build(result, spans!!)) else cell.setCellValue(result)
    }

    private fun typed(cell: Cell, out: Out.Value) {
        val value = out.value
        if (value is List<*>) {
            throw XlsxFailure.invalid("template: ${out.tag.source} is an array; a cell takes one value (use {{#${out.tag.path.source}}} to repeat rows)")
        }
        val dateFormat = if (dateSpec != null && !editor.styles.isDateStyle(cell.cellStyle)) dateSpec else null
        editor.cells.write(cell.sheet, cell.rowIndex + 1, cell.columnIndex + 1, value, CellWriter.Write(dateFormat = dateFormat))
    }

    private inline fun located(sheet: String, ref: String, block: () -> Unit) = try {
        block()
    } catch (e: XlsxFailure) {
        throw if (e.ref != null) e else e.at(sheet, ref)
    }

}

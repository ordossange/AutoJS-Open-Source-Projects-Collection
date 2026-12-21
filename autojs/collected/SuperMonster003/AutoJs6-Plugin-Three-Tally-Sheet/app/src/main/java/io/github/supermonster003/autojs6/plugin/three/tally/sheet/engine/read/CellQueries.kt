package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.ByteArrayOutputStream
import java.nio.charset.StandardCharsets
import java.util.regex.Pattern
import java.util.regex.PatternSyntaxException

/**
 * JSON documents carried inline in answer bundles (host contract "JSON Documents"), encoded like row values.
 * zh-CN: 内联在应答 Bundle 中的 JSON 文档 (宿主契约 "JSON Documents"), 与行值同样编码.
 */
object JsonDocuments {

    fun document(value: Map<String, Any?>): String = String(RowJson.encodeRow(value, 0), StandardCharsets.UTF_8)

    fun list(value: List<Any?>): String = String(RowJson.encodeRow(value, 0), StandardCharsets.UTF_8)

    /** One value: the inside of a one-element array. zh-CN: 单个值: 单元素数组的内部. */
    fun value(value: Any?): String = list(listOf(value)).let { it.substring(1, it.length - 1) }

}

/**
 * `getCell` and `find` (roadmap P2.2, D70).
 * zh-CN: `getCell` 与 `find` (路线图 P2.2, D70).
 */
object CellQueries {

    class Found(val results: String, val hasMore: Boolean)

    /**
     * The JSON of the cell at `ref` (or `row` / `col`): its value, its displayed text with `formatted`, or its
     * `CellDetail` plus `merged` with `cells`.
     * zh-CN: `ref` (或 `row` / `col`) 处单元格的 JSON: 值, `formatted` 时为显示文本, `cells` 时为 `CellDetail` 加 `merged`.
     */
    fun cell(book: Book, options: XlsxOptions): String {
        val cells = options.boolean(XlsxContract.KEY_CELLS, false)
        val formatted = options.boolean(XlsxContract.KEY_FORMATTED, false)
        if (cells && formatted) throw XlsxFailure.invalid("${XlsxContract.KEY_CELLS} and ${XlsxContract.KEY_FORMATTED} exclude each other")
        val sheet = book.resolve(options.sheet())
        val ref = reference(options, book)
        val values = CellValues(book.date1904, options.boolean(XlsxContract.KEY_TRIM, false))
        val cell = book.cell(sheet, ref)
        val value: Any? = when {
            cells -> {
                val merged = book.layout(sheet).merges.firstOrNull { ref in it }?.toA1(book.limits)
                values.detail(cell, ref.row, ref.column, merged, withMerged = true)
            }
            formatted -> values.formatted(cell)
            else -> values.value(cell)
        }
        return JsonDocuments.value(value)
    }

    /**
     * Cells of one sheet whose displayed text contains `keyword` (or matches it as a regular expression with `regex`;
     * case-insensitive unless `caseSensitive`), in row-major order within `range`. `offset` matches are skipped, at most
     * `limit` (default `DEFAULT_FIND_LIMIT`, at most `MAX_FIND_RESULTS`) answered; `hasMore` tells that more match, also
     * when the results stopped at `MAX_DOCUMENT_BYTES`.
     * zh-CN: 一个工作表中显示文本包含 `keyword` (`regex` 时按正则表达式匹配; 除非 `caseSensitive` 否则不区分大小写) 的单元格, 在 `range`
     * 内按行优先顺序. 跳过 `offset` 个匹配, 最多回答 `limit` 个 (默认 `DEFAULT_FIND_LIMIT`, 至多 `MAX_FIND_RESULTS`); 还有更多匹配时
     * `hasMore` 为 true, 结果因 `MAX_DOCUMENT_BYTES` 停止时也是如此.
     */
    fun find(book: Book, options: XlsxOptions): Found {
        val keyword = options.string(XlsxContract.KEY_KEYWORD) ?: throw XlsxFailure.invalid("${XlsxContract.KEY_KEYWORD} is missing")
        if (keyword.isEmpty()) throw XlsxFailure.invalid("${XlsxContract.KEY_KEYWORD} is empty")
        val caseSensitive = options.boolean(XlsxContract.KEY_CASE_SENSITIVE, false)
        val matches: (String) -> Boolean = if (options.boolean(XlsxContract.KEY_REGEX, false)) {
            val flags = if (caseSensitive) 0 else Pattern.CASE_INSENSITIVE or Pattern.UNICODE_CASE
            val pattern = try {
                Pattern.compile(keyword, flags)
            } catch (e: PatternSyntaxException) {
                throw XlsxFailure.invalid("${XlsxContract.KEY_KEYWORD} is not a valid regular expression: ${e.description}")
            }
            { text -> pattern.matcher(text).find() }
        } else {
            { text -> text.contains(keyword, ignoreCase = !caseSensitive) }
        }
        val offset = options.int(XlsxContract.KEY_OFFSET, 0..Int.MAX_VALUE, 0)
        val limit = options.int(XlsxContract.KEY_LIMIT, 0..XlsxContract.MAX_FIND_RESULTS, XlsxContract.DEFAULT_FIND_LIMIT)
        val sheet = book.resolve(options.sheet())
        val range = options.range(book.limits)
        val values = CellValues(book.date1904)
        val output = ByteArrayOutputStream()
        output.write('['.code)
        var skipped = 0
        var count = 0
        var hasMore = false
        book.cursor(sheet, range?.firstRow ?: 1).use { cursor ->
            scan@ while (true) {
                val row = cursor.next() ?: break
                if (range != null && row.row > range.lastRow) break
                val cells = if (row.cells.zipWithNext().all { (a, b) -> a.column < b.column }) row.cells else row.cells.sortedBy { it.column }
                for (cell in cells) {
                    if (cell.isBlank) continue
                    if (range != null && (cell.column < range.firstColumn || cell.column > range.lastColumn)) continue
                    val text = values.text(cell)
                    if (!matches(text)) continue
                    if (skipped < offset) {
                        skipped++
                        continue
                    }
                    if (count == limit) {
                        hasMore = true
                        break@scan
                    }
                    val entry = RowJson.encodeRow(
                        linkedMapOf(
                            "sheet" to sheet.name,
                            "ref" to CellRef(row.row, cell.column).toA1(),
                            "row" to row.row,
                            "col" to cell.column,
                            "text" to text,
                        ),
                        row.row,
                    )
                    if (output.size() + entry.size + 2 > XlsxContract.MAX_DOCUMENT_BYTES) {
                        hasMore = true
                        break@scan
                    }
                    if (count > 0) output.write(','.code)
                    output.write(entry)
                    count++
                }
            }
        }
        output.write(']'.code)
        return Found(String(output.toByteArray(), StandardCharsets.UTF_8), hasMore)
    }

    private fun reference(options: XlsxOptions, book: Book): CellRef {
        options.string(XlsxContract.KEY_REF)?.let { return Ranges.cell(it, book.limits) }
        val row = options.row(XlsxContract.KEY_ROW, book.limits)
        val column = options.int(XlsxContract.KEY_COL)
        if (row == null || column == null) throw XlsxFailure.invalid("${XlsxContract.KEY_REF} is missing")
        if (column < 1 || column > book.limits.maxColumns) throw XlsxFailure.rangeInvalid("${XlsxContract.KEY_COL} $column is outside 1..${book.limits.maxColumns}")
        return CellRef(row, column)
    }

}

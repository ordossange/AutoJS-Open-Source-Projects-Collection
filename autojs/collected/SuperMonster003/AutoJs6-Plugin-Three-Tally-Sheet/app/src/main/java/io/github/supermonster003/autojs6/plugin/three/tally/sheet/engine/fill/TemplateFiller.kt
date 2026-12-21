package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.SheetOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * The options of a fill: the [data] object, the `missing` policy, the `dateFormat` of dates in text, and the [images].
 * zh-CN: 一次填充的选项: 数据对象 [data], `missing` 策略, 文本中日期的 `dateFormat`, 以及图片 [images].
 */
internal class FillOptions(
    val data: Map<*, *>,
    val missing: String = XlsxContract.MISSING_BLANK,
    val dateFormat: String? = null,
    val images: ((FillReport) -> ImageSink)? = null,
)

/**
 * Fills a template workbook with data (roadmap P9, D238, D253): scans and checks every sheet first, then expands in the
 * order of D253, a sheet per item, row conditions and row blocks (outer to inner), column blocks and conditions, values
 * and pictures; formulas, names, conditional formats, validations, tables and charts follow the copied rows and columns.
 * The caller saves the workbook (evaluating it, D253).
 * zh-CN: 用数据填充模板工作簿 (路线图 P9, D238, D253): 先扫描并检查全部工作表, 然后按 D253 的顺序展开: 每项一个 sheet, 行条件与行块
 * (由外到内), 列块与列条件, 值与图片; 公式, 名称, 条件格式, 有效性, 表格与图表随复制的行列扩展. 由调用方保存工作簿 (并计算, D253).
 */
internal class TemplateFiller(
    private val editor: BookEditor,
    private val options: FillOptions,
    private val op: Op? = null,
    /** Gets the sheets filled and their count after each sheet. zh-CN: 每填完一个工作表收到已填充数与总数. */
    private val progress: ((done: Long, total: Long) -> Unit)? = null,
) {

    val report = FillReport(options.missing)

    private val text = FillText(options.dateFormat, editor.poi.date1904)

    private val renderer = CellRenderer(editor, report, options.dateFormat, options.images?.invoke(report))

    private val workbook: Workbook get() = editor.workbook

    /** The references kept in step with copied and deleted rows and columns, made when first needed. zh-CN: 首次需要时创建. */
    private val refs by lazy { FillRefs(workbook) }

    /** Rows copied by row blocks, for the report. zh-CN: 行块复制的行数. */
    var copiedRows: Long = 0
        private set

    /** Columns copied by column blocks, for the report. zh-CN: 列块复制的列数. */
    var copiedColumns: Long = 0
        private set

    /** Sheets added for the items of sheets per item. zh-CN: 为 "每项一个 sheet" 新增的工作表数. */
    var copiedSheets: Int = 0
        private set

    private class Job(val sheet: Sheet, val template: SheetTemplate, val scope: DataScope)

    fun fill(): FillReport {
        val root = DataScope(options.data, null)
        val sheets = (0 until workbook.numberOfSheets).map { workbook.getSheetAt(it) }
        val templates = sheets.map { TemplateScanner.scan(it) }
        val jobs = ArrayList<Job>()
        for ((sheet, template) in sheets.zip(templates)) {
            checkCancelled()
            val perItem = template.perItem
            if (perItem != null) {
                jobs += perItemSheets(sheet, template, perItem, root)
                continue
            }
            if (template.name != null) rename(sheet, render(template.name, root, sheet.sheetName))
            jobs += Job(sheet, template, root)
        }
        if (jobs.any { it.template.roots.isNotEmpty() || it.template.columns }) refs.unshare()
        val total = jobs.size.toLong()
        for ((k, job) in jobs.withIndex()) {
            checkCancelled()
            fillSheet(job.sheet, job.template, job.scope)
            progress?.invoke(k + 1L, total)
        }
        editor.valuesEdited()
        return report
    }

    /**
     * A sheet per item (D253, first): the template sheet takes the first item and its name, a copy right after it each
     * further item; no item removes the sheet. A missing path with `missing: 'keep'` leaves the sheet as written.
     * zh-CN: 每项一个 sheet (D253, 最先展开): 模板工作表取第一项及其名称, 其后每项一个紧随其后的副本; 没有项时删除该工作表. 路径缺失且
     * `missing: 'keep'` 时工作表保持原样.
     */
    private fun perItemSheets(sheet: Sheet, template: SheetTemplate, tag: Tag, root: DataScope): List<Job> {
        val source = sheet.sheetName
        val lookup = root.lookup(tag.path)
        if (!lookup.found) {
            report.missing(tag.path, source, null)
            if (report.keep) return emptyList()
        }
        val items = if (lookup.found) DataScope.items(lookup.value) else emptyList()
        val ops = SheetOps(editor)
        if (items.isEmpty()) {
            try {
                ops.remove(workbook.getSheetIndex(sheet))
            } catch (e: XlsxFailure) {
                throw XlsxFailure.invalid("template: ${tag.source} has no items, and its sheet cannot be removed: ${e.message}").at(source)
            }
            return emptyList()
        }
        val n = items.size
        val indexed = lookup.value is List<*>
        val scopes = items.mapIndexed { k, item -> root.child(item, if (indexed) k else -1, n) }
        val pieces = template.name.orEmpty()
        rename(sheet, render(pieces, scopes[0], source))
        val jobs = arrayListOf(Job(sheet, template, scopes[0]))
        for (k in 1 until n) {
            checkCancelled()
            val at = workbook.getSheetIndex(sheet)
            val name = SheetNames.unique(workbook, SheetNames.sanitize(render(pieces, scopes[k], source)), -1)
            val copy = ops.copy(at, name)
            ops.move(copy - 1, at + k + 1)
            jobs += Job(workbook.getSheetAt(at + k), template, scopes[k])
            copiedSheets++
        }
        return jobs
    }

    private fun fillSheet(sheet: Sheet, template: SheetTemplate, scope: DataScope) {
        var rows: (Int) -> DataScope? = { null }
        if (template.roots.isNotEmpty()) {
            val expander = RowExpander(editor, sheet, report, refs, ::checkCancelled)
            rows = expander.expand(template.roots, scope)
            copiedRows += expander.copied
        }
        val rowScope = { row: Int -> rows(row) ?: scope }
        var cells: (Int, Int) -> DataScope = { row, _ -> rowScope(row) }
        if (template.columns) {
            val spans = TemplateScanner.columnSpans(sheet)
            if (spans.isNotEmpty()) {
                val expander = ColumnExpander(editor, sheet, report, refs, ::checkCancelled)
                cells = expander.expand(spans, rowScope)
                copiedColumns += expander.copied
            }
        }
        renderer.renderSheet(sheet, ::checkCancelled, cells)
    }

    /**
     * Renders the pieces of a sheet name in [scope]; [source] is the name the pieces come from.
     * zh-CN: 在 [scope] 中渲染 sheet 名的片段; [source] 是片段所在的原名称.
     */
    private fun render(pieces: List<Piece>, scope: DataScope, source: String): String {
        val name = StringBuilder()
        for (piece in pieces) {
            when (piece) {
                is Text -> name.append(piece.text)
                is Tag -> {
                    val lookup = scope.lookup(piece.path)
                    if (!lookup.found) {
                        report.missing(piece.path, source, null)
                        if (report.keep) name.append(source, piece.start, piece.end)
                        continue
                    }
                    name.append(
                        text.of(lookup.value)
                            ?: throw XlsxFailure.invalid("template: ${piece.source} in the sheet name is ${FillText.kind(lookup.value)}; a sheet name takes text").at(source),
                    )
                }
            }
        }
        return name.toString()
    }

    /** Gives [sheet] [name], made valid and unique. zh-CN: 把 [sheet] 命名为 [name] (先使其合法且唯一). */
    private fun rename(sheet: Sheet, name: String) {
        val index = workbook.getSheetIndex(sheet)
        val unique = SheetNames.unique(workbook, SheetNames.sanitize(name), index)
        // The rules that refer to the sheet follow, as with sheetOps (Q236 (b), D433). zh-CN: 引用该表的规则随之改写, 与 sheetOps 相同 (Q236 (b), D433).
        if (unique != sheet.sheetName) SheetOps.setName(workbook, index, unique)
    }

    private fun checkCancelled() {
        op?.checkCancelled()
    }

}

/**
 * Valid and unique sheet names for filled names: `[]:*?/\` become `_`, a leading or trailing `'` too, at most 31
 * characters, "Sheet" for an empty name, "History" (reserved by Excel) gets a number, and a taken name gets " (2)",
 * " (3)" and so on.
 * zh-CN: 为填充出的名称生成合法且唯一的 sheet 名: `[]:*?/\` 换成 `_`, 首尾的 `'` 也是, 至多 31 个字符, 空名为 "Sheet", "History"
 * (Excel 保留) 加编号, 已被占用的名称加 " (2)", " (3)" 等.
 */
internal object SheetNames {

    private const val INVALID = "[]:*?/\\"

    fun sanitize(name: String): String {
        val chars = name.map { if (it in INVALID || it.code < 0x20) '_' else it }.toCharArray()
        if (chars.isNotEmpty() && chars[0] == '\'') chars[0] = '_'
        if (chars.isNotEmpty() && chars[chars.size - 1] == '\'') chars[chars.size - 1] = '_'
        val text = cut(String(chars).trim(), XlsxContract.MAX_SHEET_NAME_CHARS)
        return text.ifEmpty { "Sheet" }
    }

    /** [name], or [name] with " (n)", free in [workbook] apart from sheet [except]. zh-CN: 在 [workbook] 中 (除 [except] 外) 未被占用的名称. */
    fun unique(workbook: Workbook, name: String, except: Int): String {
        fun taken(candidate: String): Boolean {
            if (candidate.equals("History", ignoreCase = true)) return true
            val index = workbook.getSheetIndex(candidate)
            return index >= 0 && index != except
        }
        if (!taken(name)) return name
        var n = 2
        while (true) {
            val suffix = " ($n)"
            val candidate = cut(name, XlsxContract.MAX_SHEET_NAME_CHARS - suffix.length).trimEnd() + suffix
            if (!taken(candidate)) return candidate
            n++
        }
    }

    /** At most [max] UTF-16 units, not splitting a surrogate pair. zh-CN: 至多 [max] 个 UTF-16 单元, 不拆开代理对. */
    private fun cut(text: String, max: Int): String {
        if (text.length <= max) return text
        var end = max
        if (Character.isHighSurrogate(text[end - 1])) end--
        return text.substring(0, end)
    }

}

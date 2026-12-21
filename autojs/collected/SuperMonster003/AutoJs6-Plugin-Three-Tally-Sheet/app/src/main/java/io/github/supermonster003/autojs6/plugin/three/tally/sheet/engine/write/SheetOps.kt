package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.RuleTexts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.SheetRefs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ooxml.PartRelations
import org.apache.poi.ss.formula.ExternSheetReferenceToken
import org.apache.poi.ss.formula.FormulaRenderingWorkbook
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.formula.ptg.ErrPtg
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.formula.ptg.Pxg
import org.apache.poi.ss.formula.ptg.Pxg3D
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.model.Comments
import org.apache.poi.xssf.usermodel.HyperlinkRelations
import org.apache.poi.xssf.usermodel.XSSFComment
import org.apache.poi.xssf.usermodel.XSSFPivotTable
import org.apache.poi.xssf.usermodel.XSSFRelation
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFTable
import org.apache.poi.xssf.usermodel.XSSFVMLDrawing
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.xmlbeans.XmlCursor
import org.apache.xmlbeans.XmlObject
import org.autojs.plugin.xlsx.api.XlsxContract
import java.util.Locale
import javax.xml.namespace.QName

/**
 * `sheetOps` (roadmap P2.3): add, remove, rename, copy, move and hide or show a sheet. Answers the 1-based index of the
 * sheet afterwards (the added, renamed, copied, moved or hidden sheet), null after `remove`.
 *
 * - Names: 1 to 31 characters, none of `\ / ? * [ ] :`, not starting or ending with `'`, unique regardless of case.
 * - `add` puts the sheet at `index` (default last); `copy` appends the copy (default name `Name (2)`).
 * - Removing or hiding the last visible sheet fails with `INVALID_ARGUMENT`; the active and first shown tab move to a
 *   visible sheet.
 * - `remove` turns references to the sheet in formulas, names and rules of the workbook into `#REF!` first, as Excel
 *   does; `rename` rewrites the sheet name in them (rules: Q236 (b), D433, [setName]).
 * - An xlsx copy gets its own comments and tables; pivot tables and header or footer pictures are not copied.
 *
 * zh-CN: `sheetOps` (路线图 P2.3): 新建, 删除, 重命名, 复制, 移动, 隐藏或显示工作表. 返回操作后该工作表 (新建, 重命名, 复制, 移动或隐藏的
 * 工作表) 的 1 基索引, `remove` 之后为 null. 名称 1 到 31 个字符, 不含 `\ / ? * [ ] :`, 不以 `'` 开头或结尾, 不区分大小写地唯一. `add`
 * 把工作表放到 `index` (默认最后); `copy` 把副本追加到最后 (默认名称 `Name (2)`). 删除或隐藏最后一个可见工作表报 `INVALID_ARGUMENT`;
 * 活动标签与首个显示的标签移到可见工作表上. `remove` 先像 Excel 那样把工作簿公式, 名称与规则中对该表的引用改为 `#REF!`, `rename` 在其中改写
 * 表名 (规则: Q236 (b), D433, [setName]). xlsx 副本有自己的批注
 * 与表格; 数据透视表与页眉页脚图片不复制.
 */
class SheetOps(private val editor: BookEditor) {

    private val workbook: Workbook get() = editor.workbook

    fun apply(options: XlsxOptions, op: Op? = null): Int? {
        val kind = options.choice(XlsxContract.KEY_SHEET_OP, XlsxContract.SHEET_OPS, null)
            ?: throw XlsxFailure.invalid("sheetOps needs ${XlsxContract.KEY_SHEET_OP}")
        editor.materialize(op)
        try {
            if (kind == XlsxContract.SHEET_OP_ADD) return add(options.string(XlsxContract.KEY_NAME), options.int(XlsxContract.KEY_INDEX))
            val index = editor.view.resolve(options.sheet()).index - 1
            val name = workbook.getSheetName(index)
            try {
                return when (kind) {
                    XlsxContract.SHEET_OP_REMOVE -> remove(index).let { null }
                    XlsxContract.SHEET_OP_RENAME -> rename(index, options.string(XlsxContract.KEY_NAME) ?: throw XlsxFailure.invalid("rename needs ${XlsxContract.KEY_NAME}"))
                    XlsxContract.SHEET_OP_COPY -> copy(index, options.string(XlsxContract.KEY_NAME))
                    XlsxContract.SHEET_OP_MOVE -> move(index, options.int(XlsxContract.KEY_INDEX) ?: throw XlsxFailure.invalid("move needs ${XlsxContract.KEY_INDEX}"))
                    XlsxContract.SHEET_OP_SET_HIDDEN -> setHidden(index, options.boolean(XlsxContract.KEY_HIDDEN, true))
                    else -> throw XlsxFailure.invalid("unknown ${XlsxContract.KEY_SHEET_OP} '$kind'")
                }
            } catch (e: XlsxFailure) {
                throw if (e.sheet == null) e.at(name, e.ref) else e
            }
        } finally {
            editor.valuesEdited()
        }
    }

    fun add(name: String?, index: Int?): Int {
        val count = workbook.numberOfSheets
        val at = index ?: (count + 1)
        if (at !in 1..count + 1) throw XlsxFailure.invalid("${XlsxContract.KEY_INDEX} $at is outside 1..${count + 1}")
        val checked = name?.let { checkName(it, -1) } ?: unique { "Sheet$it" }
        workbook.createSheet(checked)
        if (at != count + 1) workbook.setSheetOrder(checked, at - 1)
        settleTabs()
        return at
    }

    fun remove(index: Int) {
        if (isVisible(index) && visibleCount() == 1) throw XlsxFailure.invalid("the last visible sheet cannot be removed")
        if (workbook.numberOfSheets == 1) throw XlsxFailure.invalid("the only sheet cannot be removed")
        dropReferences(index)
        workbook.removeSheetAt(index)
        settleTabs()
    }

    fun rename(index: Int, name: String): Int {
        val checked = checkName(name, index)
        if (checked != workbook.getSheetName(index)) setName(workbook, index, checked)
        return index + 1
    }

    fun copy(index: Int, name: String?): Int {
        val source = workbook.getSheetName(index)
        val checked = name?.let { checkName(it, -1) } ?: unique { n -> copyName(source, n + 1) }
        when (val book = workbook) {
            is XSSFWorkbook -> copyXssf(book, index, checked)
            is HSSFWorkbook -> {
                book.cloneSheet(index)
                book.setSheetName(book.numberOfSheets - 1, checked)
            }
            else -> throw XlsxFailure.unsupported("copying a sheet of ${book::class.java.simpleName}")
        }
        val copied = workbook.getSheetAt(workbook.numberOfSheets - 1)
        copied.isSelected = false
        settleTabs()
        return workbook.numberOfSheets
    }

    fun move(index: Int, to: Int): Int {
        val count = workbook.numberOfSheets
        if (to !in 1..count) throw XlsxFailure.invalid("${XlsxContract.KEY_INDEX} $to is outside 1..$count")
        if (to - 1 != index) workbook.setSheetOrder(workbook.getSheetName(index), to - 1)
        settleTabs()
        return to
    }

    fun setHidden(index: Int, hidden: Boolean): Int {
        if (hidden) {
            if (!isVisible(index)) return index + 1
            if (visibleCount() == 1) throw XlsxFailure.invalid("the last visible sheet cannot be hidden")
            workbook.getSheetAt(index).isSelected = false
        }
        workbook.setSheetHidden(index, hidden)
        settleTabs()
        return index + 1
    }

    /**
     * Copies sheet [index] of an xlsx workbook to the end as [name]: the parts `cloneSheet` would share are taken off the
     * source while it clones, its links are bound to relationships first, and the comments and tables are then rebuilt on
     * the copy.
     * zh-CN: 把 xlsx 工作簿的第 [index] 个工作表以 [name] 复制到最后: 克隆期间先从源表拆下 `cloneSheet` 会共用的部件, 并先把其链接绑定到关系上,
     * 之后在副本上重建批注与表格.
     */
    private fun copyXssf(book: XSSFWorkbook, index: Int, name: String) {
        val source = book.getSheetAt(index)
        val detached = PartRelations.detach(
            source,
            { it is Comments || it is XSSFVMLDrawing || it is XSSFTable || it is XSSFPivotTable },
            { type -> XSSFRelation.getInstance(type) },
        )
        HyperlinkRelations.bind(source)
        val copy = try {
            book.cloneSheet(index, name)
        } finally {
            PartRelations.attach(source, detached)
        }
        val ct = copy.ctWorksheet
        if (ct.isSetTableParts) ct.unsetTableParts()
        if (ct.isSetLegacyDrawingHF) ct.unsetLegacyDrawingHF()
        copyComments(source, copy)
        copyTables(book, source, copy)
    }

    private fun copyComments(source: XSSFSheet, copy: XSSFSheet) {
        val comments = source.cellComments
        if (comments.isEmpty()) return
        val drawing = copy.createDrawingPatriarch()
        for ((address, comment) in comments.entries.sortedBy { it.key }) {
            val anchor = (comment as XSSFComment).clientAnchor
            val created = drawing.createCellComment(copy.workbook.creationHelper.createClientAnchor().apply {
                setCol1(address.column)
                row1 = address.row
                setCol2(anchor.col2.toInt())
                row2 = anchor.row2
                dx1 = anchor.dx1
                dy1 = anchor.dy1
                dx2 = anchor.dx2
                dy2 = anchor.dy2
            })
            created.string = comment.string
            comment.author?.let { created.author = it }
            created.isVisible = comment.isVisible
            created.address = address
        }
    }

    private fun copyTables(book: XSSFWorkbook, source: XSSFSheet, copy: XSSFSheet) {
        val names = book.sheetIterator().asSequence().flatMap { (it as XSSFSheet).tables }.map { it.name.lowercase() }.toMutableSet()
        for (table in source.tables) {
            val created = copy.createTable(null)
            val id = created.ctTable.id
            created.ctTable.set(table.ctTable.copy())
            created.ctTable.id = id
            var n = 2
            var tableName: String
            do {
                tableName = "${table.name}_${n++}"
            } while (tableName.lowercase() in names)
            names += tableName.lowercase()
            created.name = tableName
            created.displayName = tableName
        }
    }

    /**
     * Turns the references to sheet [index] in the formulas of the other sheets, in the names and in the conditional
     * formats and data validations of the other sheets into `#REF!`.
     * zh-CN: 把其他工作表的公式, 名称, 以及其他工作表的条件格式与数据有效性中对第 [index] 个工作表的引用改为 `#REF!`.
     */
    private fun dropReferences(index: Int) {
        val removed = workbook.getSheetName(index)
        val parsing = FormulaText.of(workbook) ?: return
        for (sheetIndex in 0 until workbook.numberOfSheets) {
            if (sheetIndex == index) continue
            val sheet = workbook.getSheetAt(sheetIndex)
            if (sheet is XSSFSheet) {
                for (row in sheet.ctWorksheet.sheetData.rowList) {
                    for (c in row.cList) {
                        if (!c.isSetF) continue
                        val text = c.f.stringValue
                        if (text.isNullOrEmpty() || !mentions(text, removed)) continue
                        val rowIndex = (row.r - 1).toInt()
                        parsing.rewrite(text, FormulaType.CELL, sheetIndex, rowIndex, removed)?.let { c.f.stringValue = it }
                    }
                }
            } else {
                for (row in sheet) {
                    for (cell in row) {
                        if (cell.cellType != CellType.FORMULA || cell.isPartOfArrayFormulaGroup) continue
                        val text = cell.cellFormula
                        if (!mentions(text, removed)) continue
                        parsing.rewrite(text, FormulaType.CELL, sheetIndex, row.rowNum, removed)?.let { cell.cellFormula = it }
                    }
                }
            }
        }
        for (name in workbook.allNames) {
            if (name.sheetIndex == index) continue
            val text = name.refersToFormula ?: continue
            if (!mentions(text, removed)) continue
            parsing.rewrite(text, FormulaType.NAMEDRANGE, name.sheetIndex, -1, removed)?.let { name.refersToFormula = it }
        }
        // The rules of the other sheets, as Excel 16 does: each reference to the sheet becomes `#REF!` and the rule stays
        // where it is, an x14 rule in its extension (Q236 (b), D433).
        // zh-CN: 其他工作表的规则, 与 Excel 16 相同: 每个指向该表的引用变为 `#REF!`, 规则留在原处, x14 规则仍在扩展中 (Q236 (b), D433).
        when (val book = workbook) {
            is XSSFWorkbook -> {
                for (rule in RuleTexts.xlsx(book)) {
                    if (rule.sheet == index || !mentions(rule.text, removed)) continue
                    parsing.rewrite(rule.text, FormulaType.CELL, rule.sheet, -1, removed)?.let(rule.set)
                }
                // Chart formulas too (Q250 (a), D434); Excel also rebuilds the caches, which stay here.
                // zh-CN: 图表公式同样处理 (Q250 (a), D434); Excel 还会重建缓存, 这里保留缓存.
                for ((node, text) in chartFormulas(book)) {
                    if (!mentions(text, removed)) continue
                    parsing.rewrite(text, FormulaType.CELL, 0, -1, removed)?.let { setTextOf(node, it) }
                }
            }
            is HSSFWorkbook -> RuleTexts.replaceXls(book, index) { ptg -> if (refersTo(parsing.rendering, ptg, removed)) ErrPtg.REF_INVALID else null }
        }
    }

    private fun mentions(formula: String, sheet: String): Boolean = formula.contains(sheet, ignoreCase = true) ||
        formula.contains(sheet.replace("'", "''"), ignoreCase = true)

    /** [text] with the references to [sheet] as `#REF!`, or null when it has none or cannot be parsed. zh-CN: 引用 [sheet] 处改为 `#REF!` 的 [text]; 没有此类引用或无法解析时为 null. */
    private fun FormulaText.rewrite(text: String, type: FormulaType, sheetIndex: Int, rowIndex: Int, sheet: String): String? {
        val ptgs = runCatching { parse(text, type, sheetIndex, rowIndex) }.getOrNull() ?: return null
        var changed = false
        for (i in ptgs.indices) {
            if (refersTo(rendering, ptgs[i], sheet)) {
                ptgs[i] = ErrPtg.REF_INVALID
                changed = true
            }
        }
        if (!changed) return null
        return runCatching { render(ptgs) }.getOrNull()
    }

    private fun refersTo(rendering: FormulaRenderingWorkbook, ptg: Ptg, sheet: String): Boolean = when (ptg) {
        is Pxg -> ptg.externalWorkbookNumber < 1 &&
            (ptg.sheetName.equals(sheet, ignoreCase = true) || (ptg is Pxg3D && ptg.lastSheetName?.equals(sheet, ignoreCase = true) == true))
        // An xls names a sheet of its own as an external sheet without a workbook. zh-CN: xls 把本工作簿的工作表表示为不带工作簿名的外部工作表.
        is ExternSheetReferenceToken -> rendering.getExternalSheet(ptg.externSheetIndex).let { it == null || it.workbookName == null } &&
            (rendering.getSheetFirstNameByExternSheet(ptg.externSheetIndex).equals(sheet, ignoreCase = true) ||
                rendering.getSheetLastNameByExternSheet(ptg.externSheetIndex)?.equals(sheet, ignoreCase = true) == true)
        else -> false
    }

    private fun isVisible(index: Int): Boolean = !workbook.isSheetHidden(index) && !workbook.isSheetVeryHidden(index)

    private fun visibleCount(): Int = (0 until workbook.numberOfSheets).count { isVisible(it) }

    /**
     * Keeps the active tab and the first shown tab on visible sheets, and only visible sheets selected.
     * zh-CN: 让活动标签与首个显示的标签位于可见工作表上, 且只有可见工作表处于选中状态.
     */
    private fun settleTabs() {
        val count = workbook.numberOfSheets
        if (count == 0) return
        val firstVisible = (0 until count).firstOrNull { isVisible(it) } ?: return
        var active = workbook.activeSheetIndex
        if (active !in 0 until count || !isVisible(active)) {
            active = firstVisible
            workbook.setActiveSheet(active)
        }
        for (i in 0 until count) {
            if (!isVisible(i)) workbook.getSheetAt(i).isSelected = false
        }
        if ((0 until count).none { workbook.getSheetAt(it).isSelected }) workbook.getSheetAt(active).isSelected = true
        val first = workbook.firstVisibleTab
        if (first !in 0 until count || !isVisible(first)) workbook.firstVisibleTab = firstVisible
    }

    /**
     * [name] when it is a valid sheet name no sheet but [self] (0-based, -1 for none) uses.
     * zh-CN: [name] 是有效的工作表名, 且除 [self] (0 基, 无则为 -1) 外没有工作表使用时返回它.
     */
    private fun checkName(name: String, self: Int): String {
        if (name.isEmpty() || name.length > XlsxContract.MAX_SHEET_NAME_CHARS) {
            throw XlsxFailure.invalid("a sheet name has 1 to ${XlsxContract.MAX_SHEET_NAME_CHARS} characters, \"$name\" has ${name.length}")
        }
        name.firstOrNull { it in FORBIDDEN }?.let { throw XlsxFailure.invalid("a sheet name cannot contain '$it': \"$name\"") }
        if (name.startsWith('\'') || name.endsWith('\'')) throw XlsxFailure.invalid("a sheet name cannot start or end with an apostrophe: \"$name\"")
        for (i in 0 until workbook.numberOfSheets) {
            if (i != self && workbook.getSheetName(i).equals(name, ignoreCase = true)) {
                throw XlsxFailure.invalid("a sheet named \"${workbook.getSheetName(i)}\" already exists")
            }
        }
        return name
    }

    /** The first of [candidate] (1, 2, ...) no sheet uses. zh-CN: [candidate] (1, 2, ...) 中第一个未被使用的名称. */
    private fun unique(candidate: (Int) -> String): String {
        var n = 1
        while (true) {
            val name = candidate(n++)
            if ((0 until workbook.numberOfSheets).none { workbook.getSheetName(it).equals(name, ignoreCase = true) }) return name
        }
    }

    private fun copyName(source: String, n: Int): String {
        val suffix = " ($n)"
        return source.take(XlsxContract.MAX_SHEET_NAME_CHARS - suffix.length) + suffix
    }

    companion object {

        private const val FORBIDDEN = "\\/?*[]:"

        /**
         * Gives the 0-based sheet [index] of [workbook] [name], a valid name no other sheet uses. POI rewrites the cell
         * formulas and names that refer to the sheet; the formulas of the conditional formats and data validations of
         * every sheet, the 2007 elements and the x14 extensions alike, follow here as they do in Excel 16: the sheet name
         * is replaced and quoted when it needs it (`'My Data'!B2`, `'It''s'!B2`), the rules stay where they are (Q236 (b),
         * D433). POI leaves out the names scoped to other sheets and the charts of other sheets, and on the sheet itself
         * it replaces the name in chart formulas without quoting it; those follow here the same way (Q250 (a), D434). In
         * an xls the references go through the sheet index and follow by themselves.
         * zh-CN: 把 [workbook] 的 0 基工作表 [index] 命名为 [name] (合法且未被其他工作表使用). 引用该表的单元格公式与名称由 POI 改写; 各工作表的
         * 条件格式与数据有效性公式 (2007 元素与 x14 扩展都一样) 在这里像 Excel 16 那样随之改写: 替换表名, 需要时加引号 (`'My Data'!B2`,
         * `'It''s'!B2`), 规则留在原处 (Q236 (b), D433). POI 漏掉了范围为其他工作表的名称与其他工作表上的图表, 本表图表公式中的表名也只是替换而
         * 不加引号; 这些在这里同样改写 (Q250 (a), D434). xls 中的引用经工作表索引, 自然随之改变.
         */
        internal fun setName(workbook: Workbook, index: Int, name: String) {
            val old = workbook.getSheetName(index)
            if (name == old) return
            if (workbook !is XSSFWorkbook) {
                workbook.setSheetName(index, name)
                return
            }
            val renames = mapOf(old.lowercase(Locale.ROOT) to name)
            for (rule in RuleTexts.xlsx(workbook)) {
                val renamed = SheetRefs.rename(rule.text, renames)
                if (renamed != rule.text) rule.set(renamed)
            }
            val charts = chartFormulas(workbook)
            val names = workbook.allNames.filter { it.sheetIndex >= 0 && it.sheetIndex != index }.mapNotNull { n -> n.refersToFormula?.let { n to it } }
            workbook.setSheetName(index, name)
            for ((node, text) in charts) {
                val renamed = SheetRefs.rename(text, renames)
                if (renamed != text || textOf(node) != text) setTextOf(node, renamed)
            }
            for ((n, text) in names) {
                val renamed = SheetRefs.rename(text, renames)
                if (renamed != text) n.refersToFormula = renamed
            }
        }

        /** The chart formula namespaces: DrawingML charts and their 2012 extensions. zh-CN: 图表公式的命名空间: DrawingML 图表及其 2012 扩展. */
        private val CHART_FORMULAS = setOf(
            QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "f"),
            QName("http://schemas.microsoft.com/office/drawing/2012/chart", "f"),
        )

        /**
         * Every formula (`c:f`, `c15:f`) of the charts on the sheets of [book] with its text (Q250 (a), D434).
         * zh-CN: [book] 各工作表上图表的每个公式 (`c:f`, `c15:f`) 及其文本 (Q250 (a), D434).
         */
        internal fun chartFormulas(book: XSSFWorkbook): List<Pair<XmlObject, String>> {
            val out = ArrayList<Pair<XmlObject, String>>()
            for (sheet in book.sheetIterator().asSequence().filterIsInstance<XSSFSheet>()) {
                val drawing = sheet.drawingPatriarch ?: continue
                for (chart in drawing.charts) {
                    // A cursor, since typed children of chart parts the lite schemas lack cannot be selected.
                    // zh-CN: 用游标遍历, 因为精简 schema 中没有的图表子元素类型无法用 select 取得.
                    chart.ctChartSpace.newCursor().use { c ->
                        while (c.hasNextToken()) {
                            if (c.toNextToken() == XmlCursor.TokenType.START && c.name in CHART_FORMULAS) out += c.getObject() to c.textValue
                        }
                    }
                }
            }
            return out
        }

        internal fun textOf(node: XmlObject): String = node.newCursor().use { it.textValue }

        internal fun setTextOf(node: XmlObject, value: String) = node.newCursor().use { it.textValue = value }

    }

}

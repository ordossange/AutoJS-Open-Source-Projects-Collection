package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillRun
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.SheetOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditCommand
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditSession
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Roadmap Q236 (b), decision D433: renaming or removing a sheet rewrites the references to it in the formulas of the
 * conditional formats and data validations of the other sheets, as Excel 16 does. The expected rules are those the
 * plugin reads from the files Excel 16 saved after doing the same to `excel-x14-rules.xlsx` (`run_scenarios.ps1` and
 * `excel_scale_threshold.ps1` in the shared notes of the task): renamed, the sheet name is replaced and quoted where it
 * needs it (`'My Other'`, `'It''s'`, a name outside ASCII as it is); removed, each reference becomes `#REF!`; in both
 * cases the rules stay where they were (x14 extension or 2007 elements). Covered paths: the script's `sheetOps`, the
 * viewer's editor (`EditSession`), a sheet per item of `fill`; xlsx, xls and ods.
 * zh-CN: 路线图 Q236 (b), 决策 D433: 重命名或删除工作表时, 其他工作表的条件格式与数据有效性公式中对该表的引用像 Excel 16 那样随之改写. 期望的规则是
 * 插件从 Excel 16 对 `excel-x14-rules.xlsx` 做同样操作后保存的文件中读到的规则 (任务共享笔记中的 `run_scenarios.ps1` 与
 * `excel_scale_threshold.ps1`): 重命名时替换表名, 需要时加引号 (`'My Other'`, `'It''s'`, 非 ASCII 名称照原样); 删除时每个引用变为 `#REF!`;
 * 两种情况下规则都留在原处 (x14 扩展或 2007 元素). 覆盖的路径: 脚本的 `sheetOps`, 查看器的编辑器 (`EditSession`), `fill` 的每项一个工作表;
 * xlsx, xls 与 ods.
 */
class SheetRenameRulesTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private val cf = XlsxContract.RULE_CONDITIONAL_FORMAT

    private val dv = XlsxContract.RULE_VALIDATION

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun resource(name: String): File = temp.newFile("${++files}-$name").apply {
        writeBytes(this@SheetRenameRulesTest.javaClass.getResourceAsStream(name)!!.use { it.readBytes() })
    }

    private fun open(file: File): BookEditor = BookEditor.of(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)))

    private fun saved(editor: BookEditor, format: String? = null, extension: String = format ?: "xlsx"): File {
        val out = ByteArrayOutputStream()
        Saver.save(editor, format, null, true, out, temp.newFolder(), null)
        return temp.newFile("saved-${++files}.$extension").apply { writeBytes(out.toByteArray()) }
    }

    /** Copies [file] to the folder of `TALLY_Q236_DIR`, when set, for the Excel 16 check. zh-CN: 设置了 `TALLY_Q236_DIR` 时把 [file] 复制过去, 供 Excel 16 核对. */
    private fun keep(file: File, name: String) {
        val dir = System.getenv("TALLY_Q236_DIR") ?: return
        file.copyTo(File(dir, name), overwrite = true)
    }

    private fun sheetOp(editor: BookEditor, kind: String, vararg entries: Pair<String, Any?>) =
        SheetOps(editor).apply(options(XlsxContract.KEY_SHEET_OP to kind, *entries))

    private fun rename(editor: BookEditor, sheet: String, name: String) = sheetOp(editor, XlsxContract.SHEET_OP_RENAME, XlsxContract.KEY_SHEET to sheet, XlsxContract.KEY_NAME to name)

    private fun remove(editor: BookEditor, sheet: String) = sheetOp(editor, XlsxContract.SHEET_OP_REMOVE, XlsxContract.KEY_SHEET to sheet)

    private fun add(editor: BookEditor, kind: String, sheet: String, range: String, rule: String) =
        Rules.add(editor, options(XlsxContract.KEY_RULE_KIND to kind, XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE to rule, XlsxContract.KEY_SHEET to sheet))

    /**
     * Every rule of every sheet as `sheet CF|DV range type formulas points`, an x14 rule marked `x14`, sorted (Excel
     * reorders the elements when it saves).
     * zh-CN: 每个工作表的每条规则, 形如 `sheet CF|DV range type formulas points`, x14 规则标 `x14`, 排序后返回 (Excel 保存时会调整元素顺序).
     */
    private fun rules(workbook: Workbook): List<String> {
        val limits = if (workbook is HSSFWorkbook) SheetLimits.XLS else SheetLimits.XLSX
        return (0 until workbook.numberOfSheets).flatMap { i ->
            val sheet = workbook.getSheetAt(i)
            val formats = ConditionalFormats.list(workbook, sheet, limits).map {
                val points = it.rule.points.joinToString(" ") { p -> "${p.type}:${p.value}" }
                listOf("${sheet.sheetName} CF${if (it.extension) " x14" else ""} ${it.rawRange} ${it.rule.type}", it.rule.formulas.joinToString(" | "), points).filter { p -> p.isNotEmpty() }.joinToString(" ")
            }
            val validations = Validations.list(workbook, sheet, limits).map {
                "${sheet.sheetName} DV${if (it.extension) " x14" else ""} ${it.rawRange} ${it.rule.type} ${it.rule.formulas.joinToString(" | ")}".trim()
            }
            formats + validations
        }.sorted()
    }

    private fun rules(file: File): List<String> =
        BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).use { rules((it as PoiBook).workbook) }

    /**
     * Applies [change] to the workbook at [fixture] through the script's `sheetOps` and checks the rules against the file
     * [excel] Excel 16 saved after the same change, before and after saving.
     * zh-CN: 经脚本的 `sheetOps` 对 [fixture] 的工作簿做 [change], 并在保存前后把规则与 Excel 16 做同样改动后保存的 [excel] 比较.
     */
    private fun likeExcel(fixture: String, excel: String, change: (BookEditor) -> Unit) {
        val expected = rules(resource(excel))
        open(resource(fixture)).use { editor ->
            change(editor)
            assertEquals("in memory", expected, rules(editor.workbook))
            val file = saved(editor)
            keep(file, "plugin-$excel")
            assertEquals("saved", expected, rules(file))
        }
    }

    // ---------------------------------------------------------------- xlsx, against Excel 16

    @Test
    fun renamingToANameWithASpaceQuotesItInTheRulesOfBothKinds() =
        likeExcel("excel-x14-rules.xlsx", "excel-x14-renamed-space.xlsx") { rename(it, "Other", "My Other") }

    @Test
    fun renamingToANameWithAnApostropheDoublesIt() =
        likeExcel("excel-x14-rules.xlsx", "excel-x14-renamed-quote.xlsx") { rename(it, "Other", "It's") }

    @Test
    fun renamingToANameOutsideAsciiLeavesItUnquoted() =
        likeExcel("excel-x14-rules.xlsx", "excel-x14-renamed-cjk.xlsx") { rename(it, "Other", "数据表") }

    @Test
    fun renamingTheSheetOtherRulesReadRewritesThoseRules() =
        likeExcel("excel-x14-rules.xlsx", "excel-x14-renamed-data.xlsx") { rename(it, "Data", "Q1 Data") }

    @Test
    fun removingASheetTurnsTheReferencesToItIntoRefErrors() =
        likeExcel("excel-x14-rules.xlsx", "excel-x14-deleted-other.xlsx") { remove(it, "Other") }

    @Test
    fun removingTheSheetOtherRulesReadTurnsThoseIntoRefErrors() =
        likeExcel("excel-x14-rules.xlsx", "excel-x14-deleted-data.xlsx") { remove(it, "Data") }

    @Test
    fun theFormulaPointOfAColorScaleFollowsARename() =
        likeExcel("excel-x14-scale.xlsx", "excel-x14-scale-renamed.xlsx") { rename(it, "Other", "My Other") }

    @Test
    fun theFormulaPointOfAColorScaleBecomesARefErrorWithItsSheet() =
        likeExcel("excel-x14-scale.xlsx", "excel-x14-scale-deleted.xlsx") { remove(it, "Other") }

    // ---------------------------------------------------------------- rules the plugin writes (2007 elements in xlsx, records in xls)

    /**
     * A workbook of [format] with rules on Data reading Other (a formula, two operands, the formula point of a color
     * scale, three validations) and a rule on Other reading Data, all added through `addRule`.
     * zh-CN: [format] 格式的工作簿, Data 上有读取 Other 的规则 (公式, 两个操作数, 色阶的公式点, 三条有效性), Other 上有读取 Data 的规则, 都经
     * `addRule` 添加.
     */
    private fun pluginRules(format: String): BookEditor = BookEditor.create(format).also { editor ->
        editor.workbook.createSheet("Data").createRow(0).createCell(0).cellFormula = "Other!B6+1"
        editor.workbook.createSheet("Other")
        add(editor, cf, "Data", "D6:D8", """{"type":"expression","formula":"D6>Other!B6","style":{"fill":"#FF0000"}}""")
        add(editor, cf, "Data", "B2:B10", """{"type":"cellIs","operator":"between","value":"=Other!${'$'}B${'$'}2","value2":"=Other!${'$'}B${'$'}4","style":{"fill":"#00FF00"}}""")
        // xls takes cellIs and expression rules only. zh-CN: xls 只接受 cellIs 与 expression 规则.
        if (format != XlsxContract.FORMAT_XLS) add(editor, cf, "Data", "K1:K5", """{"type":"colorScale","colors":["#F8696B","#63BE7B"],"points":[{"type":"formula","value":"=Other!${'$'}B${'$'}1"},"max"]}""")
        add(editor, cf, "Data", "E2:E10", """{"type":"expression","formula":"E2<>E1","style":{"fill":"#0000FF"}}""")
        add(editor, dv, "Data", "F2:F10", """{"type":"custom","formula":"F2>Other!B2"}""")
        add(editor, dv, "Data", "J2:J5", """{"type":"list","formula":"=Other!${'$'}A${'$'}1:${'$'}A${'$'}3"}""")
        add(editor, dv, "Data", "G2:G10", """{"type":"whole","operator":"between","min":"=Other!${'$'}B${'$'}1","max":"=Other!${'$'}B${'$'}10"}""")
        add(editor, cf, "Other", "C1:C5", """{"type":"expression","formula":"C1>Data!${'$'}A${'$'}3","style":{"fill":"#FF0000"}}""")
    }

    /** The rules of [pluginRules] with Other written as [other] (null: removed) and Data as [data]. */
    private fun pluginExpected(other: String?, xls: Boolean = false, data: String = "Data"): List<String> {
        val o = { ref: String -> if (other == null) "#REF!" else "$other!$ref" }
        val list = mutableListOf(
            "$data CF D6:D8 expression D6>${o("B6")}",
            "$data CF B2:B10 cellIs ${o("\$B\$2")} | ${o("\$B\$4")}",
            "$data CF E2:E10 expression E2<>E1",
            "$data DV F2:F10 custom F2>${o("B2")}",
            "$data DV J2:J5 list ${o("\$A\$1:\$A\$3")}",
            "$data DV G2:G10 whole ${o("\$B\$1")} | ${o("\$B\$10")}",
        )
        if (!xls) list += "$data CF K1:K5 colorScale formula:${o("\$B\$1")} max:null"
        if (other != null) list += "${other.removeSurrounding("'").replace("''", "'")} CF C1:C5 expression C1>$data!\$A\$3"
        return list.sorted()
    }

    @Test
    fun theRulesThePluginWritesInAnXlsxFollowARenameAndARemoval() {
        pluginRules(XlsxContract.FORMAT_XLSX).use { editor ->
            assertEquals(pluginExpected("Other"), rules(editor.workbook))
            rename(editor, "Other", "It's")
            assertEquals(pluginExpected("'It''s'"), rules(editor.workbook))
            keep(saved(editor), "plugin-2007-renamed.xlsx")
            remove(editor, "It's")
            assertEquals(pluginExpected(null), rules(editor.workbook))
            assertEquals("#REF!+1", editor.workbook.getSheet("Data").getRow(0).getCell(0).cellFormula)
            val file = saved(editor)
            keep(file, "plugin-2007-removed.xlsx")
            assertEquals(pluginExpected(null), rules(file))
        }
    }

    @Test
    fun theRulesOfAnXlsFollowARenameAndARemoval() {
        pluginRules(XlsxContract.FORMAT_XLS).use { editor ->
            assertEquals(pluginExpected("Other", xls = true), rules(editor.workbook))
            // The tokens of an xls name the sheet by its index: a rename needs nothing more. zh-CN: xls 的记号按索引指向工作表, 重命名无需另做处理.
            rename(editor, "Other", "My Other")
            assertEquals(pluginExpected("'My Other'", xls = true), rules(editor.workbook))
            val renamed = saved(editor, XlsxContract.FORMAT_XLS)
            keep(renamed, "plugin-renamed.xls")
            assertEquals(pluginExpected("'My Other'", xls = true), rules(renamed))
            remove(editor, "My Other")
            assertEquals(pluginExpected(null, xls = true), rules(editor.workbook))
            val removed = saved(editor, XlsxContract.FORMAT_XLS)
            keep(removed, "plugin-removed.xls")
            assertEquals(pluginExpected(null, xls = true), rules(removed))
        }
    }

    @Test
    fun theRulesOfAnOdsFollowARenameAndARemoval() {
        val source = pluginRules(XlsxContract.FORMAT_XLSX).use { saved(it, XlsxContract.FORMAT_ODS) }
        val before = rules(source)
        open(source).use { editor ->
            rename(editor, "Other", "My Other")
            val renamed = saved(editor, XlsxContract.FORMAT_ODS)
            keep(renamed, "plugin-renamed.ods")
            assertEquals("renamed", before.map { it.replace("Other!", "'My Other'!").replace(Regex("^Other "), "My Other ") }.sorted(), rules(renamed))
        }
        open(source).use { editor ->
            remove(editor, "Other")
            val removed = saved(editor, XlsxContract.FORMAT_ODS)
            keep(removed, "plugin-removed.ods")
            val expected = before.filterNot { it.startsWith("Other ") }.map { it.replace(Regex("Other!\\$?[A-Z]+\\$?[0-9]+(:\\$?[A-Z]+\\$?[0-9]+)?"), "#REF!") }.sorted()
            assertEquals("removed", expected, rules(removed))
        }
    }

    // ---------------------------------------------------------------- the editor and fill

    @Test
    fun theEditorRenamesAndRemovesSheetsLikeExcel() {
        val original = rules(resource("excel-x14-rules.xlsx"))
        val renamed = rules(resource("excel-x14-renamed-quote.xlsx"))
        val removed = rules(resource("excel-x14-deleted-other.xlsx"))
        EditSession(open(resource("excel-x14-rules.xlsx")), temp.newFolder()).use { session ->
            session.run(EditCommand.RenameSheet(1, "It's"))
            assertEquals("renamed", renamed, rules(session.editor.workbook))
            session.undo()
            assertEquals("rename undone", original, rules(session.editor.workbook))
            session.redo()
            assertEquals("rename redone", renamed, rules(session.editor.workbook))
            session.run(EditCommand.DeleteSheet(1))
            assertEquals("removed", removed, rules(session.editor.workbook))
            session.undo()
            assertEquals("removal undone", renamed, rules(session.editor.workbook))
            session.redo()
            assertEquals("removal redone", removed, rules(session.editor.workbook))
            val file = saved(session.editor)
            keep(file, "plugin-editor.xlsx")
            assertEquals("saved", removed, rules(file))
        }
    }

    @Test
    fun aSheetPerItemOfFillRenamesTheRulesThatReadIt() {
        val template = BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            editor.workbook.createSheet("Summary")
            editor.workbook.createSheet("{{#people}}{{name}}").createRow(0).createCell(0).setCellValue("{{age}}")
            add(editor, cf, "Summary", "A1:A3", """{"type":"expression","formula":"A1>'{{#people}}{{name}}'!${'$'}A${'$'}1","style":{"fill":"#FF0000"}}""")
            add(editor, dv, "Summary", "B1:B3", """{"type":"custom","formula":"B1<'{{#people}}{{name}}'!${'$'}A${'$'}1"}""")
            saved(editor)
        }
        val data = mapOf("people" to listOf(mapOf("name" to "Ann Lee", "age" to 30.0), mapOf("name" to "Bob", "age" to 40.0)))
        val out = ByteArrayOutputStream()
        FillRun.run(template, template.name, FillRun.Request(null, data, emptyList()), { error("inline data") }, { error("no images") }, out, temp.newFolder(), null, null)
        val file = temp.newFile("filled-${++files}.xlsx").apply { writeBytes(out.toByteArray()) }
        keep(file, "plugin-filled.xlsx")
        assertEquals(
            listOf(
                "Summary CF A1:A3 expression A1>'Ann Lee'!\$A\$1",
                "Summary DV B1:B3 custom B1<'Ann Lee'!\$A\$1",
            ),
            rules(file),
        )
    }

    @Test
    fun aSheetOfFillWithoutItemsTurnsTheRulesThatReadItIntoRefErrors() {
        val template = BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            editor.workbook.createSheet("Summary")
            editor.workbook.createSheet("{{#people}}{{name}}").createRow(0).createCell(0).setCellValue("{{age}}")
            add(editor, cf, "Summary", "A1:A3", """{"type":"expression","formula":"A1>'{{#people}}{{name}}'!${'$'}A${'$'}1","style":{"fill":"#FF0000"}}""")
            saved(editor)
        }
        val out = ByteArrayOutputStream()
        FillRun.run(template, template.name, FillRun.Request(null, mapOf("people" to emptyList<Any?>()), emptyList()), { error("inline data") }, { error("no images") }, out, temp.newFolder(), null, null)
        val file = temp.newFile("filled-${++files}.xlsx").apply { writeBytes(out.toByteArray()) }
        assertEquals(listOf("Summary CF A1:A3 expression A1>#REF!"), rules(file))
    }

    // ---------------------------------------------------------------- names and charts POI leaves out (Q250 (a), D434)

    /**
     * The chart formulas, names (`name@scope`) and cell formulas of [workbook], sorted.
     * zh-CN: [workbook] 的图表公式, 名称 (`name@scope`) 与单元格公式, 排序后返回.
     */
    private fun references(workbook: Workbook): List<String> {
        val book = workbook as XSSFWorkbook
        val charts = SheetOps.chartFormulas(book).map { "chart ${it.second}" }
        val names = book.allNames.map { "name ${it.nameName}@${it.sheetIndex} ${it.refersToFormula}" }
        val cells = (0 until book.numberOfSheets).flatMap { i ->
            book.getSheetAt(i).flatMap { row -> row.filter { it.cellType == CellType.FORMULA }.map { "cell ${book.getSheetName(i)}!${it.address} ${it.cellFormula}" } }
        }
        return (charts + names + cells).sorted()
    }

    /** Reads the charts of every sheet as the viewer does, which must not fail. zh-CN: 像查看器那样读取每个工作表的图表, 不得失败. */
    private fun readCharts(workbook: Workbook): Int {
        val book = workbook as XSSFWorkbook
        return (0 until book.numberOfSheets).sumOf { Charts.read(book, book.getSheetAt(it), SheetLimits.XLSX).size }
    }

    @Test
    fun renamingASheetRewritesTheChartsAndNamesOfOtherSheetsLikeExcel() {
        val excel = resource("excel-sheet-charts-renamed.xlsx")
        val expected = BookOpener.open(excel, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = excel.name)).use { references((it as PoiBook).workbook) }
        open(resource("excel-sheet-charts.xlsx")).use { editor ->
            rename(editor, "Data", "Q1 Data")
            assertEquals("in memory", expected, references(editor.workbook))
            val file = saved(editor)
            keep(file, "plugin-charts-renamed.xlsx")
            BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).use { book ->
                val workbook = (book as PoiBook).workbook
                assertEquals("saved", expected, references(workbook))
                assertEquals(2, readCharts(workbook))
            }
        }
    }

    @Test
    fun removingASheetTurnsTheChartFormulasThatReadItIntoRefErrors() {
        open(resource("excel-sheet-charts.xlsx")).use { editor ->
            remove(editor, "Data")
            // Excel 16 writes the same formulas (and rebuilds the caches, which the plugin keeps). zh-CN: Excel 16 写出同样的公式 (另外重建缓存, 插件保留缓存).
            val expected = listOf("cell Summary!A1 SUM(#REF!)", "chart #REF!", "chart #REF!", "name Local@0 #REF!", "name Top@-1 #REF!")
            assertEquals("in memory", expected, references(editor.workbook))
            val file = saved(editor)
            keep(file, "plugin-charts-removed.xlsx")
            BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).use { book ->
                val workbook = (book as PoiBook).workbook
                assertEquals("saved", expected, references(workbook))
                assertEquals(1, readCharts(workbook))
            }
        }
    }

    @Test
    fun renamingOnlyTheCaseOfASheetRewritesItsRules() {
        open(resource("excel-x14-rules.xlsx")).use { editor ->
            rename(editor, "Other", "OTHER")
            val expected = rules(resource("excel-x14-rules.xlsx")).map { it.replace("Other!", "OTHER!").replace(Regex("^Other "), "OTHER ") }.sorted()
            assertEquals(expected, rules(editor.workbook))
            assertEquals(listOf("Data", "OTHER"), (0 until editor.workbook.numberOfSheets).map { editor.workbook.getSheetName(it) })
        }
    }

}

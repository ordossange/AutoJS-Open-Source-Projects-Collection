package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsImporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings.SaveWarnings.Note
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings.SaveWarnings.Text
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings.SaveWarnings.Value
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.ss.SpreadsheetVersion
import org.apache.poi.ss.util.AreaReference
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream

/**
 * The editor's save notes in the user's language (roadmap appendix D Q188 (a)): every sentence [Saver.save] can write
 * and every item of the "not kept in" list of the conversion across xlsx and xls has a translation, other warnings and
 * items stay as the engine wrote them, and the engine sources hold no warning the dialog does not know: a new or changed
 * sentence, or a new item, fails here until [SaveWarnings] and the strings of all 11 values directories translate it.
 * zh-CN: 编辑器以用户的语言显示保存提示 (路线图附录 D Q188 (a)): [Saver.save] 可能写出的每个句子, 以及 xlsx 与 xls 之间转换的 "未保留" 列表中的
 * 每个项目都有译文, 其他警告与项目保持引擎原文; 引擎源码中没有对话框不认识的警告: 新增或改动的句子, 或新增的项目, 在 [SaveWarnings] 与 11 个
 * values 目录的字符串翻译它之前, 本测试失败.
 */
class SaveWarningsTest {

    @get:Rule
    val temp = TemporaryFolder()

    // ----- sentences -----

    @Test
    fun `the conversion across xlsx and xls`() {
        assertEquals(
            Note(
                Text.of(R.string.viewer_edit_warning_not_kept, "xls"),
                listOf(Text.of(R.string.viewer_edit_warning_item_charts_drawings), Text.of(R.string.viewer_edit_warning_item_sheet_protection)),
            ),
            parse("not kept in the xls copy: charts and drawings other than pictures, sheet protection"),
        )
        assertEquals(Text.of(R.string.viewer_edit_warning_not_kept, "xlsx"), parse("not kept in the xlsx copy: pivot tables").line)
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_formulas_lost, "xls", 1L, Value("'Sheet 1'!B2"))),
            parse("1 formulas could not be written as xls formulas and keep their last values (the first at 'Sheet 1'!B2)"),
        )
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_formulas_valued, 12L, Value("'A (1)'!C3"))),
            parse("12 formulas keep their last values: the rows or sheets they read are not all in this output (the first at 'A (1)'!C3)"),
        )
        assertEquals(Note(Text.of(R.string.viewer_edit_warning_macros_between)), parse("the macros were dropped: they do not carry over between xls and xlsx"))
    }

    @Test
    fun `macros, text files, passwords and ods`() {
        assertEquals(Note(Text.of(R.string.viewer_edit_warning_macros_xlsx)), parse("the macros were dropped: xlsx cannot hold them; save as xlsm to keep them"))
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_one_sheet, Value("Q \"3\""), "tsv")),
            parse("only the sheet \"Q \"3\"\" was written; a tsv file holds one sheet"),
        )
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_replaced, Value("GBK"), 7L)),
            parse("7 characters the encoding GBK cannot hold were written as '?'"),
        )
        assertEquals(Note(Text.of(R.string.viewer_edit_warning_plain_text, "csv")), parse("the workbook was opened with a password; csv is written as plain text"))
        assertEquals(Note(Text.of(R.string.viewer_edit_warning_ods_stale)), parse(Saver.ODS_STALE))
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_ods_formulas, 2L, Value("Sheet1.A1"))),
            parse(XlsxWarningCodes.encode(XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE, "2 formulas could not be converted and keep their cached values, the first at Sheet1.A1")),
        )
    }

    @Test
    fun `ods losses list every kind with its count`() {
        val note = parse(XlsxWarningCodes.encode(XlsxWarningCodes.ODS_LOSSY, "${OdsImporter.HYPERLINKS} 3, ${OdsExporter.RICH_TEXT} 1, something new 2"))
        assertEquals(Text.of(R.string.viewer_edit_warning_ods_lossy), note.line)
        assertEquals(
            listOf(
                Text.of(R.string.viewer_edit_ods_loss_item, Text.of(R.string.viewer_edit_ods_loss_hyperlinks), 3L),
                Text.of(R.string.viewer_edit_ods_loss_item, Text.of(R.string.viewer_edit_ods_loss_rich_text), 1L),
                Text.of(R.string.viewer_edit_ods_loss_item, Value("something new"), 2L),
            ),
            note.items,
        )
        (OdsImporter.LOSS_KINDS + listOf(OdsExporter.RICH_TEXT, OdsExporter.ERROR_VALUES, OdsExporter.COVERED_VALUES, OdsExporter.OVERLAPPING_MERGES, OdsExporter.DRAWINGS, OdsExporter.SHEET_PROTECTION)).forEach { kind ->
            val item = parse(XlsxWarningCodes.encode(XlsxWarningCodes.ODS_LOSSY, "$kind 4")).items.single()
            assertFalse("$kind has a label", item.args.first() is Value)
        }
    }

    @Test
    fun `formula evaluation in the singular and the plural`() {
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_unsupported_functions, Value("INFO, CELL"), 3L, Value("'Sheet1'!A1"))),
            parse(
                "3 formulas use or depend on functions the plugin cannot evaluate (INFO, CELL); their cached values were cleared " +
                    "and Excel recalculates them on open (the first at 'Sheet1'!A1)",
            ),
        )
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_unsupported_functions, Value("INFO"), 1L, Value("'Sheet1'!A1"))),
            parse("1 formula uses or depends on functions the plugin cannot evaluate (INFO); its cached value was cleared and Excel recalculates it on open (at 'Sheet1'!A1)"),
        )
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_unevaluable, Value("error code 5 (odd); really"), 2L, Value("'S'!B9"))),
            parse("2 formulas could not be evaluated (error code 5 (odd); really); their cached values were cleared and Excel recalculates them on open (the first at 'S'!B9)"),
        )
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_unevaluable, Value("null"), 1L, Value("'S'!A1"))),
            parse("1 formula could not be evaluated (null); its cached value was cleared and Excel recalculates it on open (at 'S'!A1)"),
        )
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_external, 1L, Value("'Sheet1'!A1"))),
            parse("1 formula refers to other workbooks and was not evaluated; it keeps its cached value (at 'Sheet1'!A1)"),
        )
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_external, 4L, Value("'Sheet1'!A1"))),
            parse("4 formulas refer to other workbooks and were not evaluated; they keep their cached values (the first at 'Sheet1'!A1)"),
        )
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_circular, 2L, Value("'Sheet1'!A1"))),
            parse("2 formulas are part of or depend on a circular reference; their cached values are #VALUE! (the first at 'Sheet1'!A1)"),
        )
        assertEquals(
            Note(Text.of(R.string.viewer_edit_warning_circular, 1L, Value("'Sheet1'!A1"))),
            parse("1 formula is part of or depends on a circular reference; its cached value is #VALUE! (at 'Sheet1'!A1)"),
        )
    }

    // ----- items -----

    @Test
    fun `names of one kind share a line and unknown items stay as written`() {
        val note = parse(
            "not kept in the xls copy: names that cannot be written (Total), merges beyond the sheet, names that cannot be written (Tax), " +
                "something the plugin added later, names an earlier input already defines (Rate)",
        )
        assertEquals(
            listOf(
                Text.of(R.string.viewer_edit_warning_item_names_unwritable, Value("Total, Tax")),
                Text.of(R.string.viewer_edit_warning_item_merges_beyond),
                Text.plain("something the plugin added later"),
                Text.of(R.string.viewer_edit_warning_item_names_defined, Value("Rate")),
            ),
            note.items,
        )
        assertEquals(Text.of(R.string.viewer_edit_warning_item_conditional_formats_format, "xlsx"), SaveWarnings.item("conditional formats xlsx cannot hold"))
        assertNull(SaveWarnings.item("conditional formats ods cannot hold"))
    }

    @Test
    fun `every item the conversion drops has a translation`() {
        val items = DROPPED.findAll(source(COPIER)).map { it.groupValues[1] }.toList()
        assertTrue("the copier drops items: $items", items.size >= 20)
        assertEquals("every item the copier drops is a string literal", source(COPIER).lines().count { "dropped += " in it || "dropped.add(" in it }, items.size)
        items.forEach { template ->
            assertFalse("'$template' must not contain the separator of the list", template.contains(SaveWarnings.ITEM_SEPARATOR))
            expand(template).forEach { item -> assertNotNull("no translation for the item '$item' (WorkbookCopier: \"$template\")", SaveWarnings.item(item)) }
        }
    }

    // ----- what stays as written -----

    @Test
    fun `other warnings stay as the engine wrote them`() {
        listOf(
            "something new",
            "not kept in the merged file: sheet protection",
            "formulas could not be written as xls formulas and keep their last values (the first at A1)",
            XlsxWarningCodes.encode(XlsxWarningCodes.CHART_UNSUPPORTED_TYPE, "charts 2"),
            XlsxWarningCodes.encode(XlsxWarningCodes.ODS_LOSSY, "no count here"),
        ).forEach { warning ->
            assertNull(warning, SaveWarnings.parse(warning))
            assertEquals(Note(Text.plain(warning)), SaveWarnings.note(warning))
        }
    }

    // ----- the engine -----

    /**
     * Every place in the engine sources that adds a warning [Saver.save] can return is one the dialog knows: a new one, a
     * removed one or a changed sentence fails here.
     * zh-CN: 引擎源码中每个添加 [Saver.save] 可能返回的警告的位置都是对话框认识的: 新增, 删除或改动句子都会使这里失败.
     */
    @Test
    fun `the engine adds no warning the dialog does not know`() {
        val found = HashMap<String, Int>()
        SITES.forEach { (file, fragments) ->
            source(file).lines().forEachIndexed { index, line ->
                if (!SITE.containsMatchIn(line) || line.trim().startsWith("*") || line.trim().startsWith("//")) return@forEachIndexed
                val matched = fragments.filter { line.contains(it) }
                assertTrue(
                    "$file:${index + 1} adds a warning the editor's save dialog does not know: ${line.trim()}\n" +
                        "Translate it in SaveWarnings (all 11 values directories) and list it in SaveWarningsTest.SITES",
                    matched.size == 1,
                )
                found.merge("$file|${matched.single()}", 1, Int::plus)
            }
        }
        SITES.forEach { (file, fragments) -> fragments.forEach { assertTrue("$file no longer has \"$it\": update SaveWarnings", "$file|$it" in found) } }
        assertTrue(source(CRYPTO).contains(PLAIN_TEXT))
        FIXED.forEach { (file, fragments) -> fragments.forEach { assertTrue("$file no longer has \"$it\": update SaveWarnings", source(file).contains(it)) } }
    }

    @Test
    fun `real saves of the engine read in the user's language`() {
        // xlsx -> xls: a drawing, a protected sheet and a table. zh-CN: xlsx 转 xls: 绘图, 受保护的工作表与表格对象.
        val book = XSSFWorkbook().apply {
            val sheet = createSheet("Data")
            for (r in 0..2) sheet.createRow(r).apply { createCell(0).setCellValue(if (r == 0) "Name" else "n$r"); createCell(1).setCellValue(r.toDouble()) }
            sheet.createDrawingPatriarch().createSimpleShape(creationHelper.createClientAnchor().apply { setCol1(3); row1 = 1; setCol2(5); row2 = 4 })
            sheet.createTable(AreaReference("A1:B3", SpreadsheetVersion.EXCEL2007))
            sheet.protectSheet("p")
            createSheet("Other").createRow(0).createCell(0).setCellValue("x")
        }
        val xls = warnings(book, XlsxContract.FORMAT_XLS)
        val copy = xls.map(SaveWarnings::note).single { it.line.id == R.string.viewer_edit_warning_not_kept }
        assertEquals("xls", copy.line.args.single())
        assertTrue(copy.items.toString(), Text.of(R.string.viewer_edit_warning_item_charts_drawings) in copy.items)
        assertTrue(copy.items.toString(), Text.of(R.string.viewer_edit_warning_item_sheet_protection) in copy.items)
        assertTrue(copy.items.toString(), Text.of(R.string.viewer_edit_warning_item_tables) in copy.items)
        assertKnown(xls)

        // Two sheets -> csv. zh-CN: 两个工作表转 csv.
        val csv = warnings(book, XlsxContract.FORMAT_CSV)
        assertTrue(csv.toString(), csv.map(SaveWarnings::note).any { it.line == Text.of(R.string.viewer_edit_warning_one_sheet, Value("Data"), "csv") })
        assertKnown(csv)

        // A hyperlink -> ods. zh-CN: 超链接转 ods.
        val linked = XSSFWorkbook().apply {
            val cell = createSheet("Links").createRow(0).createCell(0)
            cell.setCellValue("site")
            cell.setHyperlink(creationHelper.createHyperlink(HyperlinkType.URL).apply { address = "https://example.com/" })
        }
        val ods = warnings(linked, XlsxContract.FORMAT_ODS)
        assertTrue(ods.toString(), ods.map(SaveWarnings::note).any { it.line.id == R.string.viewer_edit_warning_ods_lossy })
        assertKnown(ods)

        // Formulas the plugin cannot evaluate, and a circular reference. zh-CN: 插件无法计算的公式与循环引用.
        BookEditor.create(XlsxContract.FORMAT_XLSX).use { editor ->
            editor.writeRows(options(), listOf(listOf(f("INFO(\"osversion\")"), f("C1+1"), f("B1*2"))))
            val evaluated = save(editor, null)
            assertEquals(
                evaluated.toString(),
                listOf(R.string.viewer_edit_warning_unsupported_functions, R.string.viewer_edit_warning_circular),
                evaluated.map { SaveWarnings.note(it).line.id },
            )
        }
    }

    // ----- strings -----

    @Test
    fun `every language has the same placeholders and SaveWarnings uses every string`() {
        val reference = RepositoryFiles.strings("values").filterKeys { it.startsWith(PREFIX) }
        assertTrue(reference.size >= 30)
        LOCALES.forEach { directory ->
            val localized = RepositoryFiles.strings(directory)
            reference.forEach { (name, english) ->
                val text = localized[name]
                assertNotNull("$directory/$name", text)
                assertEquals("$directory/$name placeholders", PLACEHOLDER.findAll(english).map { it.value }.sorted().toList(), PLACEHOLDER.findAll(text!!).map { it.value }.sorted().toList())
                if (directory != "values-en") assertFalse("$directory/$name is not translated", text == english)
            }
        }
        val used = Regex("""R\.string\.($PREFIX\w+)""").findAll(RepositoryFiles.text(SAVE_WARNINGS)).map { it.groupValues[1] }.toSet()
        assertEquals("strings SaveWarnings does not use, or uses without a resource", reference.keys, used)
    }

    // ----- helpers -----

    private fun parse(warning: String): Note = SaveWarnings.parse(warning) ?: throw AssertionError("not recognized: $warning")

    private fun assertKnown(warnings: List<String>) {
        assertTrue("the engine wrote warnings", warnings.isNotEmpty())
        warnings.forEach { warning ->
            val note = SaveWarnings.parse(warning)
            assertNotNull("not recognized: $warning", note)
            note!!.items.forEach { item ->
                val known = item.id != null && (item.id != R.string.viewer_edit_ods_loss_item || item.args.first() is Text)
                assertTrue("an item of '$warning' is not recognized: $item", known)
            }
        }
    }

    private fun warnings(book: XSSFWorkbook, format: String): List<String> {
        val file = temp.newFile("book-${++files}.xlsx")
        file.outputStream().use { book.write(it) }
        val opened = BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name))
        return BookEditor.of(opened).use { save(it, format) }
    }

    @Suppress("UNCHECKED_CAST")
    private fun save(editor: BookEditor, format: String?): List<String> {
        val result = Saver.save(editor, format, null, true, ByteArrayOutputStream(), temp.newFolder(), null)
        return result["warnings"] as List<String>
    }

    private fun options() = XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, XlsxContract.KEY_ROW_START to 1)))

    private fun f(formula: String): Map<String, Any?> = mapOf(XlsxContract.FIELD_FORMULA to formula)

    private var files = 0

    private fun source(file: String): String = RepositoryFiles.text("$ENGINE/$file")

    /** [template] with its placeholders filled in every way the copier fills them. zh-CN: 按复制器的各种填法填好占位符的 [template]. */
    private fun expand(template: String): List<String> {
        var items = listOf(template.replace("\${name.nameName}", "Total"))
        if ("\$family" in template) items = items.flatMap { item -> listOf("xls", "xlsx").map { item.replace("\$family", it) } }
        items.forEach { assertFalse("'$template' has a placeholder this test does not know", '$' in it) }
        return items
    }

    private companion object {
        const val ENGINE = "app/src/main/java/io/github/supermonster003/autojs6/plugin/three/tally/sheet/engine"
        const val SAVE_WARNINGS = "app/src/main/java/io/github/supermonster003/autojs6/plugin/three/tally/sheet/ui/warnings/SaveWarnings.kt"
        const val COPIER = "write/WorkbookCopier.kt"
        const val CRYPTO = "crypto/CryptoWriter.kt"
        const val PREFIX = "viewer_edit_warning_"
        const val PLAIN_TEXT = "\"the workbook was opened with a password; \$targetFormat is written as plain text\""

        val LOCALES = listOf("values-en", "values-zh", "values-zh-rHK", "values-zh-rTW", "values-ja", "values-ko", "values-fr", "values-es", "values-ru", "values-ar")

        val PLACEHOLDER = Regex("""%\d+\$[sd]""")

        val DROPPED = Regex("""dropped \+= "((?:[^"\\]|\\.)*)"""")

        /** A line that adds a warning. zh-CN: 添加警告的代码行. */
        val SITE = Regex("""warnings \+= |warnings\.add\(|warnings\.addAll\(|warnings::add|XlsxWarningCodes\.encode\(""")

        /**
         * The files whose warnings [Saver.save] returns, each with a fragment of every line that adds one; [SaveWarnings]
         * translates each of them.
         * zh-CN: [Saver.save] 返回其警告的文件, 以及其中每个添加警告的代码行的片段; [SaveWarnings] 翻译了其中每一个.
         */
        val SITES: List<Pair<String, List<String>>> = listOf(
            "write/Saver.kt" to listOf(
                "Evaluator.evaluate(editor, op).warnings",
                "CryptoWriter.saveWarning(editor.poi, target)",
                "the macros were dropped: they do not carry over between xls and xlsx",
                "the macros were dropped: xlsx cannot hold them; save as xlsm to keep them",
                "only the sheet \\\"\${meta.name}\\\" was written; a \$target file holds one sheet",
                "characters the encoding \${writer.charset.name()} cannot hold were written as '?'",
                "warnings += ODS_STALE",
                "warnings += OdsExporter.write(",
            ),
            COPIER to listOf(
                "formulas could not be written as \$family formulas and keep their last values (the first at \$firstLost)",
                "formulas keep their last values: the rows or sheets they read are not all in this output (the first at \$firstValued)",
                "\"not kept in \$label: \${dropped.joinToString(\", \")}\"",
            ),
            "formula/Evaluator.kt" to listOf(
                "\${pick(n, \"uses or depends\", \"use or depend\")} on functions the plugin cannot evaluate (\${functions.joinToString(\", \")}); \" +",
                "\${count(n)} could not be evaluated (\$reason); \" +",
                "\${pick(n, \"refers\", \"refer\")} to other workbooks and \${pick(n, \"was\", \"were\")} not evaluated; \" +",
                "\${pick(n, \"is part of or depends\", \"are part of or depend\")} on a circular reference; \" +",
            ),
            "ods/OdsExporter.kt" to listOf(
                "XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE, \"\$keptFormulas formulas could not be converted and keep their cached values, the first at \$it\"",
            ),
            "ods/OdsImporter.kt" to listOf(
                "XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE, \"\$keptFormulas formulas could not be converted and keep their cached values, the first at \$it\"",
                "XlsxWarningCodes.encode(XlsxWarningCodes.ODS_LOSSY, parts.joinToString(\", \"))",
            ),
        )

        /**
         * The rest of the sentences the lines of [SITES] start, which the dialog's patterns follow.
         * zh-CN: [SITES] 中各行开头的句子的其余部分, 对话框的模式依照它们.
         */
        val FIXED: List<Pair<String, List<String>>> = listOf(
            "formula/Evaluator.kt" to listOf(
                "\"\${pick(n, \"its cached value was\", \"their cached values were\")} cleared and Excel recalculates \${pick(n, \"it\", \"them\")} on open (\${first(n)} \$firstUnsupported)\"",
                "\"\${pick(n, \"its cached value was\", \"their cached values were\")} cleared and Excel recalculates \${pick(n, \"it\", \"them\")} on open (\${first(n)} \$firstUnevaluable)\"",
                "\"\${pick(n, \"it keeps its cached value\", \"they keep their cached values\")} (\${first(n)} \$firstExternal)\"",
                "\"\${pick(n, \"its cached value is\", \"their cached values are\")} #VALUE! (\${first(n)} \$firstCircular)\"",
                "private fun count(n: Int) = if (n == 1) \"1 formula\" else \"\$n formulas\"",
                "private fun first(n: Int) = if (n == 1) \"at\" else \"the first at\"",
            ),
            COPIER to listOf("label ?: \"the \${if (xls) \"xls\" else \"xlsx\"} copy\""),
            "ods/OdsImporter.kt" to listOf("\"\$kind \$it\"", "\"\$kind \$n\""),
        )
    }

}

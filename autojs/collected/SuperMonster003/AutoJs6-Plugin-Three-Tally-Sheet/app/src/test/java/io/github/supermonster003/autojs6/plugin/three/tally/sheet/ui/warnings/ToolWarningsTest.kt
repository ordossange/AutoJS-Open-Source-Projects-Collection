package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartReader
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillPath
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillReport
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Merger
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Splitter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.XlsxFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderWarnings
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.SheetImages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings.SaveWarnings.Note
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings.SaveWarnings.Text
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings.SaveWarnings.Value
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatAnchor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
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
import java.io.File

/**
 * The notes of the tools, the template fill and the renderer in the user's language (roadmap appendix D Q242 (a),
 * D439): every sentence the toolbox, the viewer's "Export as image" and the plugin's file manager tool page can show has
 * a translation in [SaveWarnings], in the singular and the plural where the engine writes both, other warnings stay as
 * the engine wrote them, and the sources of `engine/tools`, `engine/fill`, `render`, `engine/chart/ChartModel` and
 * `ui/toolbox/SheetImages` hold no warning [SaveWarnings] does not know: a new or changed sentence fails here until it
 * and the strings of all 11 values directories translate it.
 * zh-CN: 以用户的语言显示工具, 模板填充与渲染器的注意事项 (路线图附录 D Q242 (a), D439): 工具箱, 查看器 "导出为图片" 与插件内文件管理器工具页可能
 * 显示的每个句子在 [SaveWarnings] 中都有译文 (引擎写出单复数两种形式的, 两种都有), 其他警告保持引擎原文; `engine/tools`, `engine/fill`, `render`,
 * `engine/chart/ChartModel` 与 `ui/toolbox/SheetImages` 的源码中没有 [SaveWarnings] 不认识的警告: 新增或改动的句子在它与 11 个 values 目录的字符串
 * 翻译之前, 本测试失败.
 */
class ToolWarningsTest {

    @get:Rule
    val temp = TemporaryFolder()

    // ----- tools -----

    @Test
    fun `conversions, recodes and copies by value`() {
        assertEquals(Note(Text.of(R.string.viewer_edit_warning_replaced, Value("GB18030"), 3L)), parse("3 characters cannot be written in GB18030 and were replaced"))
        assertEquals(Note(Text.of(R.string.viewer_edit_warning_replaced, Value("UTF-8"), 1L)), parse("1 characters cannot be written in UTF-8 and were replaced"))
        assertEquals(Note(Text.of(R.string.tool_warning_replaced_output, 4L)), parse("4 characters cannot be written in the output encoding and were replaced"))
        assertEquals(Note(Text.of(R.string.tool_warning_open_quotes, 2L)), parse("2 quoted fields were not closed before the end of their record or file"))
        assertEquals(
            Note(Text.of(R.string.tool_warning_by_value)),
            parse(
                "the workbook is too large to load in full and was copied by value: formulas keep their results, " +
                    "number formats stay, other styles, merges and sheet settings were not kept",
            ),
        )
        assertEquals(
            Note(Text.of(R.string.tool_warning_by_value_inputs)),
            parse(
                "the inputs are too large to load in full together and were copied by value: formulas keep their results, " +
                    "number formats stay, other styles, merges and sheet settings were not kept",
            ),
        )
        assertEquals(
            Note(Text.of(R.string.tool_warning_one_sheet_split, Value("Q \"3\""), "tsv")),
            parse("only the sheet \"Q \"3\"\" was written; a tsv file holds one sheet (split by sheet writes one file per sheet)"),
        )
    }

    @Test
    fun `merges in the singular and the plural`() {
        assertEquals(Note(Text.of(R.string.tool_warning_inputs_plain_text, "csv")), parse("some inputs were opened with a password; csv is written as plain text"))
        assertEquals(
            Note(Text.of(R.string.tool_warning_output_password, 2L)),
            parse("the output is encrypted with the password of input 2, the first input opened with a password"),
        )
        assertEquals(
            Note(
                Text.of(R.string.tool_warning_renamed, 2L),
                listOf(
                    Text.of(R.string.tool_warning_renamed_item, Value("Sales"), Value("Sales (2)")),
                    Text.of(R.string.tool_warning_renamed_item, Value("A, \"B\""), Value("A, \"B\" (2)")),
                ),
            ),
            parse("2 sheets were renamed because their names were taken: \"Sales\" -> \"Sales (2)\", \"A, \"B\"\" -> \"A, \"B\" (2)\""),
        )
        val more = parse(
            "7 sheets were renamed because their names were taken: \"a\" -> \"a (2)\", \"b\" -> \"b (2)\", \"c\" -> \"c (2)\", " +
                "\"d\" -> \"d (2)\", \"e\" -> \"e (2)\" and 2 more",
        )
        assertEquals(Text.of(R.string.tool_warning_renamed, 7L), more.line)
        assertEquals(6, more.items.size)
        assertEquals(Text.of(R.string.tool_warning_renamed_item, Value("e"), Value("e (2)")), more.items[4])
        assertEquals(Text.of(R.string.tool_warning_renamed_more, 2L), more.items[5])
        assertEquals(
            Note(Text.of(R.string.tool_warning_macros_first, 1L, "2, 3")),
            parse("only the macros of input 1 were kept; the macros of input 2, 3 were not"),
        )
        assertEquals(Note(Text.of(R.string.tool_warning_macros_none, "xlsx", "2")), parse("xlsx holds no macros; the macros of input 2 were not kept"))
        assertEquals(
            Note(Text.of(R.string.tool_warning_header_added, 3L, Value("City (old)"), 2L)),
            parse(
                "the inputs do not share one header: 3 columns were added for header texts the first input does not have " +
                    "(the first: \"City (old)\" from input 2), and rows without them leave them empty",
            ),
        )
        assertEquals(
            Note(Text.of(R.string.tool_warning_header_matched)),
            parse("the inputs do not share one header: columns were matched by header text, and rows of inputs without some of them leave them empty"),
        )
        assertEquals(
            Note(Text.of(R.string.tool_warning_not_kept_merged), listOf(Text.of(R.string.viewer_edit_warning_item_pivot_tables), Text.of(R.string.viewer_edit_warning_item_names_defined, Value("Rate")))),
            parse("not kept in the merged workbook: pivot tables, names an earlier input already defines (Rate)"),
        )
    }

    @Test
    fun `splits and dedupes`() {
        assertEquals(Note(Text.of(R.string.tool_warning_split_no_macros)), parse("the workbook keeps no macros, so the outputs are xlsx instead of xlsm (roadmap D2, D33)"))
        assertEquals(Note(Text.of(R.string.tool_warning_split_header_only)), parse("the sheet has no rows below its header, so the plan has no outputs"))
        assertEquals(Note(Text.of(R.string.tool_warning_split_empty)), parse("the sheet has no rows, so the plan has no outputs"))
        assertEquals(
            Note(Text.of(R.string.tool_warning_not_kept_output, Value("book-East.xls")), listOf(Text.of(R.string.viewer_edit_warning_item_sheet_protection))),
            parse("not kept in the output book-East.xls: sheet protection"),
        )
        assertEquals(
            Note(Text.of(R.string.tool_warning_not_kept_deduplicated), listOf(Text.of(R.string.viewer_edit_warning_item_charts_drawings))),
            parse("not kept in the deduplicated workbook: charts and drawings other than pictures"),
        )
    }

    // ----- template fill -----

    @Test
    fun `template fills`() {
        assertEquals(
            Note(Text.of(R.string.tool_warning_template_missing, Value("customer.name"), Value("'Sales (1)'!B2"))),
            parse(XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_MISSING_VALUE, "customer.name (first at 'Sales (1)'!B2)")),
        )
        assertEquals(
            Note(Text.of(R.string.tool_warning_template_missing, Value("region"), Text.of(R.string.tool_warning_template_sheet_name, Value("'{{region}}'")))),
            parse(XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_MISSING_VALUE, "region (first at the name of the sheet '{{region}}')")),
        )
        mapOf(
            "the request gives no images" to Text.of(R.string.tool_warning_template_image_none),
            "no image input matches it" to Text.of(R.string.tool_warning_template_image_unmatched),
            "cannot read the image input: broken pipe" to Text.of(R.string.tool_warning_template_image_read, Value("broken pipe")),
            "cannot decode the image: bad header: 0x00" to Text.of(R.string.tool_warning_template_image_decode, Value("bad header: 0x00")),
            "the picture is over 20 MiB" to Value("the picture is over 20 MiB"),
        ).forEach { (reason, expected) ->
            assertEquals(
                reason,
                Note(Text.of(R.string.tool_warning_template_image, Value("photos/a b.png"), expected, Value("'S'!C3"))),
                parse(XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_IMAGE_FAILED, "photos/a b.png: $reason (first at 'S'!C3)")),
            )
        }
        assertEquals(
            Note(Text.of(R.string.tool_warning_template_cover, Value("logo.png"), Value("'Sheet1'!A1"))),
            parse(XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_IMAGE_FAILED, "logo.png: xls cannot crop a picture, so 'cover' is drawn as 'contain' ('Sheet1'!A1)")),
        )
        assertEquals(Note(Text.of(R.string.tool_warning_template_dropped, 12L)), parse("12 more template warnings were dropped"))
    }

    // ----- renders -----

    @Test
    fun `renders and drawings`() {
        val picture = Text.of(R.string.tool_warning_object_picture_named, 2L, Value("Logo \"1\""))
        mapOf(
            "emf pictures are not drawn" to Text.of(R.string.tool_warning_placeholder_format, "emf"),
            "unknown pictures are not drawn" to Text.of(R.string.tool_warning_placeholder_format_unknown),
            "the png picture does not decode" to Text.of(R.string.tool_warning_placeholder_undecodable, "png"),
            "the unknown picture does not decode" to Text.of(R.string.tool_warning_placeholder_undecodable_unknown),
        ).forEach { (why, reason) ->
            assertEquals(
                why,
                Note(Text.of(R.string.tool_warning_placeholder, picture, Value("Q: 1"), reason)),
                parse(XlsxWarningCodes.encode(XlsxWarningCodes.RENDER_PLACEHOLDER, "picture 2 \"Logo \"1\"\" on sheet \"Q: 1\": $why")),
            )
        }
        mapOf(
            "the chart type is not supported" to R.string.tool_warning_placeholder_chart_type,
            "the chart could not be read" to R.string.tool_warning_placeholder_chart_unreadable,
            "the chart could not be drawn" to R.string.tool_warning_placeholder_chart_failed,
        ).forEach { (why, reason) ->
            assertEquals(
                why,
                Note(Text.of(R.string.tool_warning_placeholder, Text.of(R.string.tool_warning_object_chart, 1L), Value("Data"), Text.of(reason))),
                parse(XlsxWarningCodes.encode(XlsxWarningCodes.RENDER_PLACEHOLDER, "chart 1 on sheet \"Data\": $why")),
            )
        }
        assertEquals(
            Note(Text.of(R.string.tool_warning_chart_unsupported, Text.of(R.string.tool_warning_object_chart_named, 3L, Value("Sales")), Value("Data"), Value("stockChart, surfaceChart"))),
            parse(XlsxWarningCodes.encode(XlsxWarningCodes.CHART_UNSUPPORTED_TYPE, "chart 3 \"Sales\" on sheet \"Data\": stockChart, surfaceChart")),
        )
        assertEquals(Note(Text.of(R.string.tool_warning_scaled_down, "1.37x", "2x")), parse(SheetImages.scaledDownWarning(2.0, 1.37)))
        assertEquals(Note(Text.of(R.string.tool_warning_scaled_down, "0.5x", "1.5x")), parse(SheetImages.scaledDownWarning(1.5, 0.5)))
    }

    @Test
    fun `details the screens do not know stay as the engine wrote them`() {
        listOf(
            XlsxWarningCodes.encode(XlsxWarningCodes.RENDER_PLACEHOLDER, "picture 1 on sheet \"Data\": something new"),
            XlsxWarningCodes.encode(XlsxWarningCodes.RENDER_PLACEHOLDER, "shape 1 on sheet \"Data\": the chart could not be drawn"),
            XlsxWarningCodes.encode(XlsxWarningCodes.CHART_UNSUPPORTED_TYPE, "charts 2"),
            XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_MISSING_VALUE, "customer.name"),
            XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_IMAGE_FAILED, "logo.png"),
            "${SheetImages.SCALED_DOWN}: drawn smaller",
            "the sheet has no rows at all",
            "only the macros of input 1 were kept; the macros of input some were not",
        ).forEach { warning ->
            assertNull(warning, SaveWarnings.parse(warning))
            assertEquals(Note(Text.plain(warning)), SaveWarnings.note(warning))
        }
    }

    // ----- real runs -----

    @Test
    fun `real tool runs read in the user's language`() {
        // Two sheets to csv. zh-CN: 两个工作表转 csv.
        val multi = file(XlsxFixtures.multiSheet(), "xlsx")
        val csv = warnings(Converter.run(multi, Converter.Request(XlsxContract.FORMAT_CSV, displayName = "multi.xlsx"), ByteArrayOutputStream(), temp.newFolder()))
        assertTrue(csv.toString(), csv.map(SaveWarnings::note).any { it.line.id == R.string.tool_warning_one_sheet_split })
        assertKnown(csv)

        // Sheets of the same name, and a drawing xls cannot hold. zh-CN: 同名的工作表, 以及 xls 无法容纳的绘图.
        val drawn = XSSFWorkbook().apply {
            val sheet = createSheet("Sales")
            sheet.createRow(0).createCell(0).setCellValue("x")
            sheet.createDrawingPatriarch().createSimpleShape(creationHelper.createClientAnchor().apply { setCol1(2); row1 = 1; setCol2(4); row2 = 3 })
        }
        val merged = warnings(
            Merger.run(
                listOf(Merger.Input(file(XlsxFixtures.multiSheet(), "xlsx"), "multi.xlsx"), Merger.Input(file(drawn, "xlsx"), "drawn.xlsx")),
                Merger.Request(XlsxContract.FORMAT_XLS),
                ByteArrayOutputStream(),
                temp.newFolder(),
            ),
        )
        val notes = merged.map(SaveWarnings::note)
        assertTrue(merged.toString(), notes.any { it.line.id == R.string.tool_warning_renamed })
        assertTrue(merged.toString(), notes.any { it.line == Text.of(R.string.tool_warning_not_kept_merged) && Text.of(R.string.viewer_edit_warning_item_charts_drawings) in it.items })
        assertKnown(merged)

        // Rows of inputs with different headers. zh-CN: 表头不同的输入按行合并.
        val a = csv("Name,Age\r\nAnn,30\r\n")
        val b = csv("Age,Name,City\r\n50,Cid,Paris\r\n")
        val rows = warnings(
            Merger.run(
                listOf(Merger.Input(a, "a.csv"), Merger.Input(b, "b.csv")),
                Merger.Request(XlsxContract.FORMAT_XLSX, mode = XlsxContract.MERGE_MODE_ROWS),
                ByteArrayOutputStream(),
                temp.newFolder(),
            ),
        )
        assertEquals(rows.toString(), Note(Text.of(R.string.tool_warning_header_added, 1L, Value("City"), 2L)), SaveWarnings.note(rows.single()))

        // A sheet with only its header splits into nothing. zh-CN: 只有表头的工作表拆分不出内容.
        val header = csv("Name,Age\r\n")
        BookOpener.open(header, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = "header.csv")).use { book ->
            val plan = Splitter.plan(book, "header.csv", Splitter.Request(by = XlsxContract.SPLIT_BY_ROWS, count = 10, header = true), macros = false)
            assertEquals(listOf(Note(Text.of(R.string.tool_warning_split_header_only))), plan.warnings.map(SaveWarnings::note))
        }
    }

    @Test
    fun `real fills and renders read in the user's language`() {
        // A cell tag and a sheet name tag without data. zh-CN: 没有数据的单元格标记与工作表名称标记.
        val support = FillTestSupport(temp)
        val report = support.fill(support.cells(XlsxContract.FORMAT_XLSX, "{{region}}", "B2" to "{{customer.name}}"), emptyMap())
        val filled = report.all()
        assertEquals(filled.toString(), 2, filled.size)
        assertKnown(filled)
        assertTrue(filled.toString(), filled.map(SaveWarnings::note).any { note -> note.line.args.any { it == Text.of(R.string.tool_warning_template_sheet_name, Value("'{{region}}'")) } })

        // Pictures that cannot be placed, and warnings over the limit. zh-CN: 无法放置的图片, 以及超出上限的警告.
        val images = FillReport(XlsxContract.MISSING_BLANK).apply {
            imageFailed("a.png", "no image input matches it", "Sheet1", "A1")
            imageFailed("b.png", "the request gives no images", "Sheet1", "A2")
            repeat(FillReport.MAX_WARNINGS + 3) { missing(FillPath.parse("k$it") { "A$it" }, "Sheet1", "C$it") }
        }.all()
        // 2 + MAX_WARNINGS + 3 warnings, of which MAX_WARNINGS are kept. zh-CN: 共 2 + MAX_WARNINGS + 3 条, 保留 MAX_WARNINGS 条.
        assertEquals(FillReport.MAX_WARNINGS + 1, images.size)
        assertEquals("5 more template warnings were dropped", images.last())
        assertKnown(images)

        // A picture the viewer does not decode, one of no format, an unsupported chart and an unreadable one.
        // zh-CN: 查看器不解码的图片, 没有格式的图片, 不受支持的图表与无法读取的图表.
        val anchor = FloatAnchor.Absolute(0f, 0f, 10f, 10f)
        val rendered = RenderWarnings("Data").apply {
            known(SheetFloat(1, FloatKind.PICTURE, anchor, name = "Logo", format = "emf"))
            known(SheetFloat(2, FloatKind.PICTURE, anchor))
            known(SheetFloat(3, FloatKind.CHART, anchor, name = "Sales", chart = ChartReader.unsupported("no plot area")))
            known(SheetFloat(4, FloatKind.CHART, anchor))
        }.list
        assertEquals(rendered.toString(), 5, rendered.size)
        assertKnown(rendered)
        assertKnown(listOf(SheetImages.scaledDownWarning(SheetImages.DEFAULT_SCALE, 0.75)))
    }

    // ----- the engine -----

    /**
     * Every place in the sources of the tools, the fill, the renderer and [SheetImages] that adds a warning is one
     * [SaveWarnings] knows: a new one, a removed one or a changed sentence fails here.
     * zh-CN: 工具, 填充, 渲染器与 [SheetImages] 的源码中每个添加警告的位置都是 [SaveWarnings] 认识的: 新增, 删除或改动句子都会使这里失败.
     */
    @Test
    fun `the tools, the fill and the renderer add no warning the screens do not know`() {
        val found = HashMap<String, Int>()
        SITES.forEach { (file, fragments) ->
            source(file).lines().forEachIndexed { index, line ->
                val trimmed = line.trim()
                if (!SITE.containsMatchIn(line) || trimmed.startsWith("*") || trimmed.startsWith("//")) return@forEachIndexed
                val matched = fragments.filter { line.contains(it) }
                assertTrue(
                    "$file:${index + 1} adds a warning the tool screens do not know: $trimmed\n" +
                        "Translate it in SaveWarnings (all 11 values directories) and list it in ToolWarningsTest.SITES",
                    matched.size == 1,
                )
                found.merge("$file|${matched.single()}", 1, Int::plus)
            }
        }
        SITES.forEach { (file, fragments) -> fragments.forEach { assertTrue("$file no longer has \"$it\": update SaveWarnings", "$file|$it" in found) } }
        FIXED.forEach { (file, fragments) -> fragments.forEach { assertTrue("$file no longer has \"$it\": update SaveWarnings", source(file).contains(it)) } }
    }

    // ----- strings -----

    @Test
    fun `every language has the tool strings with the same placeholders and SaveWarnings uses every one`() {
        val reference = RepositoryFiles.strings("values").filterKeys { it.startsWith(PREFIX) }
        assertTrue(reference.keys.toString(), reference.size >= 40)
        LOCALES.forEach { directory ->
            val localized = RepositoryFiles.strings(directory)
            reference.forEach { (name, english) ->
                val text = localized[name]
                assertNotNull("$directory/$name", text)
                assertEquals("$directory/$name placeholders", PLACEHOLDER.findAll(english).map { it.value }.sorted().toList(), PLACEHOLDER.findAll(text!!).map { it.value }.sorted().toList())
                if (directory != "values-en" && name != "${PREFIX}renamed_item") assertFalse("$directory/$name is not translated", text == english)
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
            note!!.items.forEach { item -> assertTrue("an item of '$warning' is not recognized: $item", item.id != null) }
        }
    }

    @Suppress("UNCHECKED_CAST")
    private fun warnings(result: Map<String, Any?>): List<String> = (result["warnings"] as List<*>).map { it.toString() }

    private var files = 0

    private fun file(workbook: org.apache.poi.ss.usermodel.Workbook, extension: String): File =
        temp.newFile("in-${++files}.$extension").apply { writeBytes(XlsxFixtures.bytes(workbook)) }

    private fun csv(text: String): File = temp.newFile("in-${++files}.csv").apply { writeText(text, Charsets.UTF_8) }

    private fun source(file: String): String = RepositoryFiles.text("$ROOT/$file")

    private companion object {
        const val ROOT = "app/src/main/java/io/github/supermonster003/autojs6/plugin/three/tally/sheet"
        const val SAVE_WARNINGS = "$ROOT/ui/warnings/SaveWarnings.kt"
        const val PREFIX = "tool_warning_"

        val LOCALES = listOf("values-en", "values-zh", "values-zh-rHK", "values-zh-rTW", "values-ja", "values-ko", "values-fr", "values-es", "values-ru", "values-ar")

        val PLACEHOLDER = Regex("""%\d+\$[sd]""")

        /** A line that adds a warning or a reason. zh-CN: 添加警告或原因的代码行. */
        val SITE = Regex(
            """warnings \+= |warnings\.add\(|warnings\.addAll\(|warnings::add|notes \+= |notes::add|XlsxWarningCodes\.encode\(|""" +
                """val warnings = arrayListOf\(|report\.warn\(|placeholder\(float, |add\(model\.warning|Loaded\(null, |\) return "|exported = |""" +
                """"warnings" to |\["warnings"\] = """,
        )

        /** [text] with `@` for `$`, so the fragments read as the sources. zh-CN: 把 `@` 换成 `$` 的 [text], 使片段与源码一致. */
        fun k(text: String): String = text.replace('@', '$')

        /**
         * The files whose warnings the tool screens show, each with a fragment of every line that adds one (or a reason
         * of one); [SaveWarnings] translates each of them.
         * zh-CN: 工具界面显示其警告的文件, 以及其中每个添加警告 (或警告原因) 的代码行的片段; [SaveWarnings] 翻译了其中每一个.
         */
        val SITES: List<Pair<String, List<String>>> = listOf(
            "engine/tools/Converter.kt" to listOf(
                k("""characters cannot be written in @{result.encoding} and were replaced"""),
                k("""quoted fields were not closed before the end of their record or file"""),
                k(""""the workbook is too large to load in full and was copied by value: formulas keep their results, " +"""),
                k("""warnings += sink.warnings"""),
                k("""was written; a @target file holds one sheet (split by sheet writes one file per sheet)""""),
                k("""ToolSupport.textWarning(book, target)?.let(warnings::add)"""),
                k("""characters cannot be written in @{charset(request.encoding).name()} and were replaced"""),
            ),
            "engine/tools/Deduper.kt" to listOf(
                k("""characters cannot be written in @{charset.name()} and were replaced"""),
                k("""val warnings = arrayListOf("""),
                k("""warnings += sink.warnings"""),
            ),
            "engine/tools/Merger.kt" to listOf(
                k(""""some inputs were opened with a password; @format is written as plain text""""),
                k(""""the output is encrypted with the password of input @{first.index + 1}, the first input opened with a password""""),
                k("""ToolSupport.renamedWarning(copier.renamed)?.let(notes::add)"""),
                k("""notes += if (target == XlsxContract.FORMAT_XLSM) {"""),
                k(""""the inputs are too large to load in full together and were copied by value: formulas keep their results, " +"""),
                k("""ToolSupport.renamedWarning(renamed)?.let(warnings::add)"""),
                k("""warnings += sink.warnings"""),
                k("""layout.warning?.let(warnings::add)"""),
                k("""characters cannot be written in UTF-8 and were replaced"""),
            ),
            "engine/tools/Splitter.kt" to listOf(
                k(""""the workbook keeps no macros, so the outputs are xlsx instead of xlsm (roadmap D2, D33)""""),
                k("""warnings += if (header) "the sheet has no rows below its header, so the plan has no outputs" else "the sheet has no rows, so the plan has no outputs""""),
                k(""""warnings" to plan.warnings"""),
                k("""ToolSupport.textWarning(book, format)?.let(warnings::add)"""),
                k(""""the workbook is too large to load in full and was copied by value: formulas keep their results, " +"""),
                k("""warnings += sink.warnings"""),
                k("""characters cannot be written in the output encoding and were replaced"""),
            ),
            "engine/tools/ToolSupport.kt" to listOf(
                k("""result["warnings"] = warnings + (result["warnings"] as? List<*>).orEmpty().map { it.toString() }"""),
                k(""""warnings" to warnings,"""),
            ),
            "engine/tools/ValueSink.kt" to listOf(
                k("""exported = OdsExporter.write(workbook, counted, password, tempDir, op)"""),
            ),
            "engine/fill/FillReport.kt" to listOf(
                k("""XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_MISSING_VALUE, "@{path.source} (first at @where)")"""),
                k("""XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_IMAGE_FAILED, "@reference: @reason (first at @{place(sheet, cell)})")"""),
                k("""if (warnings.size < MAX_WARNINGS) warnings += text else dropped++"""),
            ),
            "engine/fill/FillImages.kt" to listOf(
                k("""if (index < 0) return "no image input matches it""""),
                k(""""@{spec.path}: xls cannot crop a picture, so 'cover' is drawn as 'contain' (@{FillReport.place(sheet.sheetName, cellRef(cell))})""""),
                k("""Loaded(null, e.message ?: e.code)"""),
                k("""Loaded(null, "cannot read the image input: @{e.message}")"""),
                k("""Loaded(null, "cannot decode the image: @{e.message}")"""),
            ),
            "engine/fill/FillRun.kt" to listOf(
                k("""result["warnings"] = editor.poi.warnings + report.all() + saved"""),
            ),
            "render/OffscreenFloats.kt" to listOf(
                k("""on sheet \"@sheet\": @why""""),
                k("""placeholder(float, "@{float.format ?: "unknown"} pictures are not drawn")"""),
                k("""add(model.warning(sheet))"""),
                k("""placeholder(float, "the chart type is not supported")"""),
                k("""placeholder(float, "the chart could not be read")"""),
                k("""placeholder(float, "the @{float.format ?: "unknown"} picture does not decode")"""),
                k("""placeholder(float, "the chart could not be drawn")"""),
            ),
            "render/SheetRenderer.kt" to listOf(
                k(""""warnings" to warnings.list"""),
            ),
            "engine/chart/ChartModel.kt" to listOf(
                k("""fun warning(sheet: String): String? = if (supported) null else XlsxWarningCodes.encode("""),
            ),
            "ui/toolbox/SheetImages.kt" to listOf(
                k("""warnings += scaledDownWarning(asked, best)"""),
                k("""warnings += warningsOf(renderer.render("""),
            ),
        )

        /**
         * The rest of the sentences the lines of [SITES] start or pass on, which the patterns of [SaveWarnings] follow.
         * zh-CN: [SITES] 中各行开头或传递的句子的其余部分, [SaveWarnings] 的模式依照它们.
         */
        val FIXED: List<Pair<String, List<String>>> = listOf(
            "engine/tools/Converter.kt" to listOf(k(""""number formats stay, other styles, merges and sheet settings were not kept"""")),
            "engine/tools/Deduper.kt" to listOf(
                k(""""the workbook is too large to load in full and was copied by value: formulas keep their results, " +"""),
                k(""""number formats stay, other styles, merges and sheet settings were not kept","""),
                k(""""the deduplicated workbook""""),
            ),
            "engine/tools/Merger.kt" to listOf(
                k(""""number formats stay, other styles, merges and sheet settings were not kept""""),
                k(""""the merged workbook""""),
                k(""""only the macros of input @{macrosFrom + 1} were kept; the macros of input @{macrosLeft.joinToString(", ")} were not""""),
                k(""""@target holds no macros; the macros of input @{macrosLeft.joinToString(", ")} were not kept""""),
                k("""added > 0 -> "the inputs do not share one header: @added columns were added for header texts the first input does not have " +"""),
                k(""""(the first: @firstAdded), and rows without them leave them empty""""),
                k("""differ -> "the inputs do not share one header: columns were matched by header text, and rows of inputs without some of them leave them empty""""),
                k(""""\"@{key.substringBefore(OCCURRENCE)}\" from input @{probe.index + 1}""""),
            ),
            "engine/tools/Splitter.kt" to listOf(
                k(""""number formats stay, other styles, merges and sheet settings were not kept""""),
                k(""""the output @{part.name}""""),
            ),
            "engine/tools/ToolSupport.kt" to listOf(
                k("""renamed.take(SHOWN_RENAMES).joinToString(", ") { (wanted, given) -> "\"@wanted\" -> \"@given\"" }"""),
                k("""" and @{renamed.size - SHOWN_RENAMES} more""""),
                k(""""@{renamed.size} sheets were renamed because their names were taken: @shown@more""""),
            ),
            "engine/fill/FillReport.kt" to listOf(
                k(""""@dropped more template warnings were dropped""""),
                k(""""the name of the sheet @quoted""""),
            ),
            "engine/fill/CellRenderer.kt" to listOf(k("""if (images == null) "the request gives no images" else return""")),
            "render/OffscreenFloats.kt" to listOf(
                k("""val kind = if (float.kind == FloatKind.PICTURE) "picture" else "chart""""),
                k(""""@kind @{float.index}@{float.name?.let { " \"@it\"" } ?: ""} on sheet \"@sheet\": @why""""),
            ),
            "engine/chart/ChartModel.kt" to listOf(
                k(""""chart @index@{name?.let { " \"@it\"" } ?: ""} on sheet \"@sheet\": @{unsupported.joinToString(", ").ifEmpty { "unknown" }}""""),
            ),
            "ui/toolbox/SheetImages.kt" to listOf(
                k(""""@SCALED_DOWN: drawn at scale @used instead of @asked to stay within the image limits""""),
                k("""const val SCALED_DOWN = "SCALED_DOWN""""),
            ),
        )
    }

}

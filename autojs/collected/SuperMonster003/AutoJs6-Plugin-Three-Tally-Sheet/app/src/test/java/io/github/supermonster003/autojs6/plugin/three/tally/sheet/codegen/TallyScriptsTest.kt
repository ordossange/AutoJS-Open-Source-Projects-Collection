package io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.SheetImages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolResult
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

/**
 * Snapshots of the nine "Script code" places (roadmap P12.4, D254, D384): the seven toolbox wizards, the viewer's image
 * export and the editor's chart insertion, plus the paths, the planned outputs and the literals they rest on.
 * zh-CN: 九处 "脚本代码" 的快照 (路线图 P12.4, D254, D384): 七个工具箱向导, 查看器图片导出与编辑器插入图表, 以及它们依赖的路径, 计划输出与字面量.
 */
class TallyScriptsTest {

    @get:Rule
    val temp = TemporaryFolder()

    private object Texts : ScriptTexts {
        override fun title(tool: String) = "equivalent of \"$tool\""
        override fun picked(name: String) = "$name was picked"
        override fun password(name: String) = "password of $name"
        override fun outputPassword() = "output password"
        override fun valuesOnly() = "values only"
        override fun savedFile() = "saved file"
    }

    private val docs = "/storage/emulated/0/Documents"

    private fun source(path: String, password: String? = null) = ToolSource("file://$path", path.substringAfterLast('/'), password)

    private fun code(vararg lines: String) = lines.joinToString("\n", postfix = "\n")

    @Test
    fun convert() {
        val script = TallyScripts.wizard(
            "Convert",
            listOf(ToolSource("file:///storage/emulated/0/Download/sales.xlsx", "sales.xlsx")),
            ToolOptions.Convert(format = XlsxContract.FORMAT_CSV, sheet = SheetSelector.Name("Q1"), encoding = "GB18030", bom = false),
            ScriptOutput("$docs/3-Tally Sheet/sales-converted.csv"),
            Texts,
        )
        assertEquals(
            code(
                "// 3-Tally Sheet: equivalent of \"Convert\"",
                "let result = xlsx.convert(",
                "    '/storage/emulated/0/Download/sales.xlsx',",
                "    '/storage/emulated/0/Documents/3-Tally Sheet/sales-converted.csv',",
                // No byte order mark is written in GB18030 anyway. zh-CN: GB18030 本来就不写字节顺序标记.
                "    { sheet: 'Q1', encoding: 'GB18030' }",
                ");",
                "console.log(JSON.stringify(result));",
            ),
            script.code,
        )
        assertEquals("sales-converted.js", script.suggestedName)
        assertEquals("xlsx.convert", script.api)
    }

    @Test
    fun convertLeavesTheDefaultsOut() {
        val script = TallyScripts.wizard(
            "Convert",
            listOf(source("/sdcard/a.csv")),
            ToolOptions.Convert(format = XlsxContract.FORMAT_XLSX),
            ScriptOutput("/sdcard/a.xlsx"),
            Texts,
        )
        assertTrue(script.code, script.code.contains("let result = xlsx.convert('/sdcard/a.csv', '/sdcard/a.xlsx');\n"))
        val plain = TallyScripts.wizard("Convert", listOf(source("/sdcard/a.xlsx")), ToolOptions.Convert(format = XlsxContract.FORMAT_CSV, bom = false), ScriptOutput("/sdcard/a.csv"), Texts)
        assertTrue(plain.code, plain.code.contains("let result = xlsx.convert('/sdcard/a.xlsx', '/sdcard/a.csv', { bom: false });\n"))
    }

    @Test
    fun merge() {
        val script = TallyScripts.wizard(
            "Merge",
            listOf(source("$docs/a.xlsx"), ToolSource("content://com.android.providers.downloads.documents/document/msf%3A42", "b.xlsx", "secret")),
            ToolOptions.Merge(mode = XlsxContract.MERGE_MODE_ROWS, format = XlsxContract.FORMAT_XLSX, header = false, ownPassword = true, password = "out"),
            ScriptOutput("$docs/a-merged.xlsx"),
            Texts,
        )
        assertEquals(
            code(
                "// 3-Tally Sheet: equivalent of \"Merge\"",
                "// b.xlsx was picked",
                "const PASSWORD = ''; // password of b.xlsx",
                "const OUTPUT_PASSWORD = ''; // output password",
                "let result = xlsx.merge(",
                "    ['/storage/emulated/0/Documents/a.xlsx', '/storage/emulated/0/Download/b.xlsx'],",
                "    '/storage/emulated/0/Documents/a-merged.xlsx',",
                "    { mode: 'rows', header: false, passwords: [null, PASSWORD], outputPassword: OUTPUT_PASSWORD }",
                ");",
                "console.log(JSON.stringify(result));",
            ),
            script.code,
        )
        assertTrue("passwords never reach the code (Q217 (a))", !script.code.contains("secret") && !script.code.contains("'out'"))
    }

    @Test
    fun split() {
        val script = TallyScripts.wizard(
            "Split",
            listOf(source("$docs/big.xlsx")),
            ToolOptions.Split(by = XlsxContract.SPLIT_BY_ROWS, sheet = SheetSelector.Index(2), count = 100),
            ScriptOutput("$docs/big-split"),
            Texts,
        )
        assertEquals(
            code(
                "// 3-Tally Sheet: equivalent of \"Split\"",
                "let result = xlsx.split(",
                "    '/storage/emulated/0/Documents/big.xlsx',",
                "    '/storage/emulated/0/Documents/big-split',",
                "    { by: { rows: 100 }, sheet: 2 }",
                ");",
                "console.log(JSON.stringify(result));",
            ),
            script.code,
        )
        assertEquals("big-split.js", script.suggestedName)
        val byColumn = TallyScripts.wizard(
            "Split",
            listOf(source("$docs/big.xlsx")),
            ToolOptions.Split(by = XlsxContract.SPLIT_BY_COLUMN, column = 28, header = false),
            ScriptOutput("$docs/big-split"),
            Texts,
        )
        assertTrue(byColumn.code, byColumn.code.contains("    { by: { column: 'AB' }, header: false }\n"))
        val bySheet = TallyScripts.wizard("Split", listOf(source("/sdcard/big.xlsx")), ToolOptions.Split(by = XlsxContract.SPLIT_BY_SHEET), ScriptOutput("/sdcard/big-split"), Texts)
        assertTrue(bySheet.code, bySheet.code.contains("let result = xlsx.split('/sdcard/big.xlsx', '/sdcard/big-split');\n"))
    }

    @Test
    fun recode() {
        val script = TallyScripts.wizard(
            "CSV recode",
            listOf(source("$docs/export.txt")),
            ToolOptions.Recode(encoding = "UTF-16LE", sourceEncoding = "UTF-8", delimiter = ";", bom = false),
            ScriptOutput("$docs/export-utf-16le.csv"),
            Texts,
        )
        assertEquals(
            code(
                "// 3-Tally Sheet: equivalent of \"CSV recode\"",
                "let result = xlsx.convert(",
                "    '/storage/emulated/0/Documents/export.txt',",
                "    '/storage/emulated/0/Documents/export-utf-16le.csv',",
                "    {",
                "        sourceEncoding: 'UTF-8',",
                "        encoding: 'UTF-16LE',",
                "        delimiter: ';',",
                "        bom: false,",
                "        sourceFormat: 'csv'",
                "    }",
                ");",
                "console.log(JSON.stringify(result));",
            ),
            script.code,
        )
    }

    @Test
    fun dedupe() {
        val script = TallyScripts.wizard(
            "Remove duplicates",
            listOf(source("$docs/list.xlsx")),
            ToolOptions.Dedupe(columns = intArrayOf(1, 3), keep = XlsxContract.KEEP_LAST),
            ScriptOutput("$docs/list-deduped.xlsx"),
            Texts,
        )
        assertEquals(
            code(
                "// 3-Tally Sheet: equivalent of \"Remove duplicates\"",
                "let result = xlsx.dedupe(",
                "    '/storage/emulated/0/Documents/list.xlsx',",
                "    '/storage/emulated/0/Documents/list-deduped.xlsx',",
                "    { columns: ['A', 'C'], keep: 'last' }",
                ");",
                "console.log(JSON.stringify(result));",
            ),
            script.code,
        )
    }

    @Test
    fun fill() {
        val script = TallyScripts.wizard(
            "Fill template",
            listOf(source("$docs/invoice.xlsx"), source("$docs/invoice.json")),
            ToolOptions.Fill(missing = XlsxContract.MISSING_KEEP, ownPassword = true),
            ScriptOutput("$docs/invoice-filled.xlsx"),
            Texts,
        )
        assertEquals(
            code(
                "// 3-Tally Sheet: equivalent of \"Fill template\"",
                "let data = JSON.parse(files.read('/storage/emulated/0/Documents/invoice.json'));",
                "let result = xlsx.fill(",
                "    '/storage/emulated/0/Documents/invoice.xlsx',",
                "    '/storage/emulated/0/Documents/invoice-filled.xlsx',",
                "    data,",
                "    { outputPassword: null, missing: 'keep' }",
                ");",
                "console.log(JSON.stringify(result));",
            ),
            script.code,
        )
        assertEquals("xlsx.fill", script.api)
    }

    @Test
    fun renderAsDrawnAfterAScaleDown() {
        val script = TallyScripts.wizard(
            "Convert to image",
            listOf(source("$docs/report.xlsx")),
            ToolOptions.Render(sheetIndex = 2, range = "A1:F300", scale = 2.0, headings = true, pages = true),
            ScriptOutput("$docs/report-images/report-image.png", pages = true),
            Texts,
            listOf(SheetImages.scaledDownWarning(2.0, 1.25)),
        )
        assertEquals(
            code(
                "// 3-Tally Sheet: equivalent of \"Convert to image\"",
                "let result = xlsx.renderImage(",
                "    '/storage/emulated/0/Documents/report.xlsx',",
                "    '/storage/emulated/0/Documents/report-images/report-image.png',",
                "    { sheet: 2, range: 'A1:F300', scale: 1.25, headers: true, pages: true }",
                ");",
                "console.log(JSON.stringify(result));",
            ),
            script.code,
        )
        // A single image of a run that could page needs no pages; scale 1 is the default of the script API (D378).
        // zh-CN: 可以分页但只画出一张的结果不需要 pages; 比例 1 是脚本 API 的默认值 (D378).
        val single = TallyScripts.wizard(
            "Convert to image",
            listOf(source("/sdcard/report.xlsx")),
            ToolOptions.Render(sheetIndex = 1, scale = 1.0, pages = true),
            ScriptOutput("/sdcard/report-image.png"),
            Texts,
        )
        assertTrue(single.code, single.code.contains("let result = xlsx.renderImage('/sdcard/report.xlsx', '/sdcard/report-image.png');\n"))
    }

    @Test
    fun export() {
        val script = TallyScripts.export(
            tool = "Export as image",
            input = ScriptInput("content://com.android.externalstorage.documents/document/primary%3ADocuments%2Fbig%20data.xlsx", "big data.xlsx", encrypted = true),
            sheetIndex = 1,
            range = "A1:H5000",
            scale = 1.5,
            headings = false,
            output = ScriptOutput("$docs/3-Tally Sheet/big data-image.png"),
            valuesOnly = true,
            texts = Texts,
        )
        assertEquals(
            code(
                "// 3-Tally Sheet: equivalent of \"Export as image\"",
                "// values only",
                "const PASSWORD = ''; // password of big data.xlsx",
                "let result = xlsx.renderImage(",
                "    '/storage/emulated/0/Documents/big data.xlsx',",
                "    '/storage/emulated/0/Documents/3-Tally Sheet/big data-image.png',",
                "    { range: 'A1:H5000', scale: 1.5, password: PASSWORD }",
                ");",
                "console.log(JSON.stringify(result));",
            ),
            script.code,
        )
        assertEquals("big data-image.js", script.suggestedName)
    }

    @Test
    fun chart() {
        val spec = """{"type":"column","title":"Sales","categories":"Data!A2:A13","series":[{"name":"Data!B1","values":"Data!B2:B13"}],""" +
            """"legend":"bottom","dataLabels":false,"anchor":{"from":"E2","width":480,"height":288}}"""
        val script = TallyScripts.chart("Insert chart", ScriptInput("$docs/sales.xlsx", "sales.xlsx"), "Data", spec, Texts)
        assertEquals(
            code(
                "// 3-Tally Sheet: equivalent of \"Insert chart\"",
                "// saved file",
                "let workbook = xlsx.open('/storage/emulated/0/Documents/sales.xlsx');",
                "let chart = workbook.sheet('Data').addChart({",
                "    type: 'column',",
                "    title: 'Sales',",
                "    categories: 'Data!A2:A13',",
                "    series: [{ name: 'Data!B1', values: 'Data!B2:B13' }],",
                "    anchor: { from: 'E2', width: 480, height: 288 },",
                "    legend: 'bottom',",
                "    dataLabels: false",
                "});",
                "workbook.save();",
                "workbook.close();",
                "console.log(JSON.stringify(chart));",
            ),
            script.code,
        )
        assertEquals("sales.js", script.suggestedName)
        assertEquals("sheet.addChart", script.api)
        val locked = TallyScripts.chart("Insert chart", ScriptInput("$docs/sales.xlsx", "sales.xlsx", encrypted = true), "Data", """{"type":"pie","series":[{"values":"B2:B4"}]}""", Texts)
        assertTrue(locked.code, locked.code.contains("let workbook = xlsx.open('/storage/emulated/0/Documents/sales.xlsx', { password: PASSWORD });\n"))
    }

    @Test
    fun pathsOfFilesAndSharedStorageDocuments() {
        assertEquals("/storage/emulated/0/Download/a b.xlsx", TallyScripts.pathOf("file:///storage/emulated/0/Download/a%20b.xlsx"))
        assertEquals("/data/local/tmp/x.csv", TallyScripts.pathOf("/data/local/tmp/x.csv"))
        assertEquals(
            "/storage/emulated/0/Documents/1+1 report.xlsx",
            TallyScripts.pathOf("content://com.android.externalstorage.documents/tree/primary%3ADocuments/document/primary%3ADocuments%2F1%2B1%20report.xlsx"),
        )
        assertNull(TallyScripts.pathOf("content://com.android.externalstorage.documents/document/1A2B-3C4D%3Areport.xlsx"))
        assertNull(TallyScripts.pathOf("content://com.android.providers.downloads.documents/document/msf%3A42"))
        assertNull(TallyScripts.pathOf(null))
    }

    @Test
    fun plannedOutputsTakeTheNamesTheRunWouldTake() {
        val folder = temp.newFolder("out")
        val sources = listOf(ToolSource("file:///x/a.xlsx", "a.xlsx"))
        val convert = ToolOptions.Convert(format = XlsxContract.FORMAT_CSV)
        assertEquals(File(folder, "a-converted.csv").absolutePath, TallyScripts.plannedOutput(sources, convert, folder).path)
        File(folder, "a-converted.csv").writeText("")
        assertEquals(File(folder, "a-converted-2.csv").absolutePath, TallyScripts.plannedOutput(sources, convert, folder).path)
        assertEquals(File(folder, "a-split").absolutePath, TallyScripts.plannedOutput(sources, ToolOptions.Split(by = XlsxContract.SPLIT_BY_SHEET), folder).path)
        File(folder, "a-split").mkdirs()
        assertEquals(File(folder, "a-split-2").absolutePath, TallyScripts.plannedOutput(sources, ToolOptions.Split(by = XlsxContract.SPLIT_BY_SHEET), folder).path)
        val pages = TallyScripts.plannedOutput(sources, ToolOptions.Render(pages = true), folder)
        assertEquals(File(folder, "a-images/a-image.png").absolutePath, pages.path)
        assertTrue(pages.pages)
        val single = TallyScripts.plannedOutput(sources, ToolOptions.Render(pages = false, format = XlsxContract.IMAGE_FORMAT_WEBP), folder)
        assertEquals(File(folder, "a-image.webp").absolutePath, single.path)
        assertEquals(File(folder, "a-filled.xlsx").absolutePath, TallyScripts.plannedOutput(sources, ToolOptions.Fill(), folder).path)
        assertEquals(File(folder, "a-gb18030.csv").absolutePath, TallyScripts.plannedOutput(listOf(ToolSource("file:///x/a.txt", "a.txt")), ToolOptions.Recode("GB18030"), folder).path)
    }

    @Test
    fun resultOutputsNameThePagesFromTheFirst() {
        val folder = File("/storage/emulated/0/Documents/a-images")
        val paged = ToolResult(listOf(File(folder, "a-image-1.png"), File(folder, "a-image-2.png")), folder, emptyList())
        val pages = TallyScripts.resultOutput(ToolOptions.Render(), paged)
        assertEquals(File(folder, "a-image.png").absolutePath, pages.path)
        assertTrue(pages.pages)
        val split = ToolResult(listOf(File("/d/a-split/a-1.xlsx")), File("/d/a-split"), emptyList())
        assertEquals(File("/d/a-split").absolutePath, TallyScripts.resultOutput(ToolOptions.Split(by = XlsxContract.SPLIT_BY_ROWS, count = 1), split).path)
        val one = TallyScripts.resultOutput(ToolOptions.Render(), ToolResult(listOf(File("/d/a-image.png")), null, emptyList()))
        assertEquals(File("/d/a-image.png").absolutePath, one.path)
        assertTrue(!one.pages)
    }

    @Test
    fun literals() {
        assertEquals("'it\\'s a \\\\ b\\n'", ScriptCode.literal("it's a \\ b\n"))
        assertEquals("'\\u2028'", ScriptCode.literal(Char(0x2028).toString()))
        assertEquals("{ a: 1, 'b-c': [true, null], d: 2.5 }", ScriptCode.literal(linkedMapOf("a" to 1, "b-c" to listOf(true, null), "d" to 2.5, "e" to null)))
        assertEquals("{}", ScriptCode.literal(emptyMap<String, Any>()))
        assertEquals("let x = f(1, 'two');", ScriptCode.statement("let x = ", "f", listOf(1, "two")))
    }

    /**
     * A value that does not fit after its key is indented by the line it starts on, not by the key's width.
     * zh-CN: 键后放不下的值按其所在行缩进, 而不是按键的宽度.
     */
    @Test
    fun nestedValuesIndentByTheirLine() {
        val series = listOf(
            linkedMapOf("name" to "Data!\$B\$1", "values" to "Data!\$B\$2:\$B\$13"),
            linkedMapOf("name" to "Data!\$C\$1", "values" to "Data!\$C\$2:\$C\$13"),
        )
        assertEquals(
            listOf(
                "let chart = sheet.addChart({",
                "    type: 'column',",
                "    series: [",
                "        { name: 'Data!\$B\$1', values: 'Data!\$B\$2:\$B\$13' },",
                "        { name: 'Data!\$C\$1', values: 'Data!\$C\$2:\$C\$13' }",
                "    ]",
                "});",
            ).joinToString("\n"),
            ScriptCode.statement("let chart = ", "sheet.addChart", listOf(linkedMapOf("type" to "column", "series" to series))),
        )
    }

    @Test
    fun largeCodeTravelsAsAContentUri() {
        assertEquals(AutoJs6Scripts.Transport.Inline, AutoJs6Scripts.transportOf("console.log(1);"))
        assertEquals(AutoJs6Scripts.Transport.ContentUri, AutoJs6Scripts.transportOf("a".repeat(AutoJs6Scripts.MAX_CODE_BYTES + 1)))
        assertEquals(AutoJs6Scripts.Transport.TooLarge(AutoJs6Scripts.MAX_CODE_URI_BYTES + 1), AutoJs6Scripts.transportOf("a".repeat(AutoJs6Scripts.MAX_CODE_URI_BYTES + 1)))
    }

}

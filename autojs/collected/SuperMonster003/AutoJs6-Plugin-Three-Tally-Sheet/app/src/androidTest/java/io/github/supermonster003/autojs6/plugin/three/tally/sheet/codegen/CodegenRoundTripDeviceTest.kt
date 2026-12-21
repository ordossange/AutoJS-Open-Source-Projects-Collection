package io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Environment
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.SheetImages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolResult
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolRunner
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ExportSettings
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerExport
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.ChartForm
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.ChartForms
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.WorkbookFactory
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.concurrent.atomic.AtomicLong

/**
 * The device round trip of the generated scripts (roadmap P12.4): each of the nine "Script code" places writes its
 * result through the plugin's own path (the toolbox runner for the seven wizards, the viewer's drawing of an open book
 * for the image export, the editor's chart command for the chart insertion), then the script generated for the same
 * choices runs in AutoJs6 and must write the same content. It runs in three steps driven by
 * `.python/device_codegen_roundtrip.py`: this class with `-e codegenPhase prepare` (inputs, plugin results, the scripts
 * and `manifest.json` under `Documents/3-Tally Sheet/codegen-roundtrip/`), the host runs every script, then this class
 * with `-e codegenPhase verify` compares the results and writes `verify.json`. Without the argument both tests skip.
 * csv results are compared byte for byte, workbooks cell by cell, images pixel for pixel, charts by their models.
 * zh-CN: 生成脚本的设备往返测试 (路线图 P12.4): 九处 "脚本代码" 各自经插件自己的路径写出结果 (七个向导用工具箱执行器, 图片导出用查看器对已打开工作簿
 * 的绘制, 插入图表用编辑器的图表命令), 再在 AutoJs6 中运行按同样选择生成的脚本, 两者内容须一致. 由 `.python/device_codegen_roundtrip.py` 分三步驱动:
 * 本类带 `-e codegenPhase prepare` (在 `Documents/3-Tally Sheet/codegen-roundtrip/` 下生成输入, 插件结果, 脚本与 `manifest.json`), 宿主逐个运行脚本,
 * 再以 `-e codegenPhase verify` 比较结果并写出 `verify.json`. 不带参数时两个测试都跳过. csv 按字节比较, 工作簿按单元格, 图片按像素, 图表按模型.
 */
@RunWith(AndroidJUnit4::class)
class CodegenRoundTripDeviceTest {

    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val phase: String? get() = InstrumentationRegistry.getArguments().getString(PHASE)

    @Suppress("DEPRECATION")
    private val base: File get() = File(Environment.getExternalStorageDirectory(), "Documents/3-Tally Sheet/codegen-roundtrip")

    private val inputs get() = File(base, "in")

    private val plugin get() = File(base, "plugin")

    private val scripts get() = File(base, "script")

    private val done get() = File(base, "done")

    private val texts get() = ResourceScriptTexts(context.resources)

    private val ids = AtomicLong()

    private fun op() = Op(ids.incrementAndGet(), "codegen-roundtrip", null)

    /** One place: its id, how its results compare and the result paths on both sides. zh-CN: 一处: id, 比较方式与两侧结果的路径. */
    private class Case(val id: String, val compare: String, val plugin: File, val script: File, val code: GeneratedScript)

    @Test
    fun prepare() {
        assumeTrue("run by .python/device_codegen_roundtrip.py", phase == "prepare")
        base.deleteRecursively()
        listOf(inputs, plugin, scripts, done).forEach { assertTrue("cannot create $it", it.mkdirs()) }
        writeInputs()
        val cases = ArrayList<Case>()
        val sales = File(inputs, "sales.xlsx")
        cases += wizard("convert", ToolKind.CONVERT, listOf(sales), ToolOptions.Convert(format = XlsxContract.FORMAT_CSV, sheet = SheetSelector.Name("Q2"), encoding = "GB18030", bom = false), BYTES)
        cases += wizard("merge", ToolKind.MERGE, listOf(File(inputs, "a.xlsx"), File(inputs, "b.xlsx")), ToolOptions.Merge(mode = XlsxContract.MERGE_MODE_ROWS, format = XlsxContract.FORMAT_XLSX), CELLS)
        cases += wizard("split", ToolKind.SPLIT, listOf(sales), ToolOptions.Split(by = XlsxContract.SPLIT_BY_ROWS, sheet = SheetSelector.Name("Q1"), count = 2), FOLDER)
        cases += wizard("recode", ToolKind.RECODE, listOf(File(inputs, "data.csv")), ToolOptions.Recode(encoding = "GB18030", sourceEncoding = "UTF-8", delimiter = ";"), BYTES)
        cases += wizard("dedupe", ToolKind.DEDUPE, listOf(File(inputs, "dupes.xlsx")), ToolOptions.Dedupe(columns = intArrayOf(1), keep = XlsxContract.KEEP_LAST), CELLS)
        cases += wizard("fill", ToolKind.FILL, listOf(File(inputs, "template.xlsx"), File(inputs, "data.json")), ToolOptions.Fill(missing = XlsxContract.MISSING_KEEP), CELLS)
        cases += wizard(
            "render", ToolKind.RENDER, listOf(sales),
            ToolOptions.Render(sheetIndex = 2, range = "A1:C4", scale = 2.0, headings = true, pages = false), PIXELS,
        )
        cases += export(sales)
        cases += chart()
        val manifest = JSONArray()
        cases.forEach { case ->
            val script = File(scripts, "${case.id}.js")
            val marker = File(done, "${case.id}.txt")
            // The generated code runs as it is; one line after it marks the end of the run. zh-CN: 生成的代码原样运行; 其后一行标记运行结束.
            script.writeText(case.code.code + "files.write(${ScriptCode.literal(marker.absolutePath)}, 'ok');\n")
            manifest.put(
                JSONObject().put("id", case.id).put("compare", case.compare).put("plugin", case.plugin.absolutePath)
                    .put("script", case.script.absolutePath).put("code", script.absolutePath).put("done", marker.absolutePath),
            )
        }
        File(base, "manifest.json").writeText(manifest.toString(2))
    }

    @Test
    fun verify() {
        assumeTrue("run by .python/device_codegen_roundtrip.py", phase == "verify")
        val manifest = JSONArray(File(base, "manifest.json").readText())
        val report = JSONArray()
        var failed = 0
        for (i in 0 until manifest.length()) {
            val entry = manifest.getJSONObject(i)
            val id = entry.getString("id")
            val problem = runCatching {
                if (!File(entry.getString("done")).isFile) "the script did not finish"
                else compare(entry.getString("compare"), File(entry.getString("plugin")), File(entry.getString("script")))
            }.getOrElse { "${it::class.java.simpleName}: ${it.message}" }
            if (problem != null) failed++
            report.put(JSONObject().put("id", id).put("result", if (problem == null) "PASS" else "FAIL").put("detail", problem ?: ""))
        }
        File(base, "verify.json").writeText(report.toString(2))
        assertTrue("$failed of ${manifest.length()} round trips differ: $report", failed == 0)
    }

    // ---- The plugin side. zh-CN: 插件一侧. ----

    private fun wizard(id: String, kind: ToolKind, files: List<File>, options: ToolOptions, compare: String): Case {
        val sources = files.map { ToolSource.of(Uri.fromFile(it), it.name) }
        val folder = File(plugin, id).apply { mkdirs() }
        val result: ToolResult = ToolRunner.of(context, File(context.cacheDir, "codegen-roundtrip-work")).run(kind, sources, options, folder, op(), RowProgress { })
        val written = result.folder ?: result.files.single()
        val target = File(File(scripts, id), written.name)
        val code = TallyScripts.wizard(context.getString(kind.title), sources, options, ScriptOutput(target.absolutePath), texts, result.warnings)
        return Case(id, compare, written, target, code)
    }

    /** The viewer's export: the drawing of an open book (as `ViewerExport.draw` on the document thread). zh-CN: 查看器导出: 绘制已打开的工作簿 (同文档线程上的 `ViewerExport.draw`). */
    private fun export(file: File): Case {
        val folder = File(plugin, "export").apply { mkdirs() }
        val settings = ExportSettings(used = true, range = "", scale = 1.5, headings = false)
        val name = ToolRunner.imageName(folder, file.name, settings.format)
        val values = ViewerExport.values(settings, 1, name)
        val op = op()
        val result = BookOpener.open(file, BookOpener.Request(displayName = file.name), op).use { book ->
            RenderSource.book(book, XlsxOptions(MapValues(values))).use { render ->
                SheetImages.draw(render, values, op, RowProgress { }, scaleDown = false) { pages -> ToolRunner.writeImages(pages, folder, name, file.name, op) }
            }
        }
        val written = result.files.single()
        val target = File(File(scripts, "export"), written.name)
        val code = TallyScripts.export(
            context.getString(R.string.viewer_export_image), ScriptInput(Uri.fromFile(file).toString(), file.name), 1, null, settings.scale, settings.headings,
            ScriptOutput(target.absolutePath), valuesOnly = false, texts = texts,
        )
        return Case("export", PIXELS, written, target, code)
    }

    /** The editor's insertion: `ChartAdd` on the editor of the book, then a save. zh-CN: 编辑器插入: 在工作簿的编辑器上执行 `ChartAdd`, 然后保存. */
    private fun chart(): Case {
        val source = File(inputs, "chart.xlsx")
        val limits = SheetLimits.XLSX
        val form = ChartForm(title = "Sales", range = "A1:C7", firstRow = true, firstColumn = true, legend = XlsxContract.CHART_LEGEND_BOTTOM)
        val spec = ChartForms.insertSpec(form, checkNotNull(ChartForms.layout(form, "Data", limits).layout), ChartForms.place(form, "Data", limits))
        val written = File(File(plugin, "chart").apply { mkdirs() }, "chart.xlsx")
        val op = op()
        BookEditor.of(PoiBook.open(source, XlsxContract.FORMAT_XLSX, false)).use { editor ->
            ChartOps.add(editor, ChartForms.options(0, spec, null))
            written.outputStream().use { Saver.save(editor, null, null, true, it, context.cacheDir, op) }
        }
        // The script adds the chart to a copy in place. zh-CN: 脚本在副本上原地添加图表.
        val target = File(File(scripts, "chart").apply { mkdirs() }, "chart.xlsx")
        source.copyTo(target, overwrite = true)
        val code = TallyScripts.chart(context.getString(R.string.viewer_edit_chart_insert), ScriptInput(target.absolutePath, target.name), "Data", spec, texts)
        return Case("chart", CHARTS, written, target, code)
    }

    // ---- Inputs. zh-CN: 输入. ----

    private fun writeInputs() {
        workbook(File(inputs, "sales.xlsx")) { workbook ->
            listOf("Q1", "Q2").forEachIndexed { s, name ->
                val sheet = workbook.createSheet(name)
                listOf(listOf("Item", "Qty", "Note"), listOf("苹果", 3 + s, "red"), listOf("Pear", 5 + s, "绿"), listOf("Plum", 7 + s, ""), listOf("Fig", 9 + s, "x"))
                    .forEachIndexed { r, values -> row(sheet, r, values) }
            }
        }
        workbook(File(inputs, "a.xlsx")) { row(it.createSheet("Data"), 0, listOf("Name", "Qty")); row(it.getSheet("Data"), 1, listOf("x", 1)) }
        workbook(File(inputs, "b.xlsx")) { row(it.createSheet("Data"), 0, listOf("Name", "Qty")); row(it.getSheet("Data"), 1, listOf("y", 2)) }
        workbook(File(inputs, "dupes.xlsx")) { workbook ->
            val sheet = workbook.createSheet("Data")
            listOf(listOf("Key", "Value"), listOf("a", 1), listOf("b", 2), listOf("a", 3), listOf("c", 4), listOf("b", 5)).forEachIndexed { r, values -> row(sheet, r, values) }
        }
        workbook(File(inputs, "template.xlsx")) { workbook ->
            val sheet = workbook.createSheet("Invoice")
            row(sheet, 0, listOf("Invoice {{no}}"))
            row(sheet, 1, listOf("{{customer}}"))
            row(sheet, 2, listOf("{{missing}}"))
        }
        File(inputs, "data.json").writeText("""{"no": "A-7", "customer": "张三"}""")
        File(inputs, "data.csv").writeText("Name;City\r\n张三;北京\r\nAda;London\r\n", Charsets.UTF_8)
        workbook(File(inputs, "chart.xlsx")) { workbook ->
            val sheet = workbook.createSheet("Data")
            row(sheet, 0, listOf("Month", "North", "South"))
            listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun").forEachIndexed { r, month -> row(sheet, r + 1, listOf(month, (r + 1) * 2, (r + 1) * 3)) }
        }
    }

    private fun workbook(file: File, fill: (XSSFWorkbook) -> Unit) {
        XSSFWorkbook().use { workbook ->
            fill(workbook)
            file.outputStream().use(workbook::write)
        }
    }

    private fun row(sheet: org.apache.poi.ss.usermodel.Sheet, index: Int, values: List<Any>) {
        val row = sheet.createRow(index)
        values.forEachIndexed { c, value ->
            when (value) {
                is Number -> row.createCell(c).setCellValue(value.toDouble())
                else -> row.createCell(c).setCellValue(value.toString())
            }
        }
    }

    // ---- Comparisons. zh-CN: 比较. ----

    /** Null when [plugin] and [script] hold the same content, otherwise what differs. zh-CN: [plugin] 与 [script] 内容相同时为 null, 否则为差异. */
    private fun compare(how: String, plugin: File, script: File): String? {
        if (!script.exists()) return "the script wrote nothing at ${script.absolutePath}"
        return when (how) {
            BYTES -> if (plugin.readBytes().contentEquals(script.readBytes())) null else "bytes differ: ${plugin.length()} vs ${script.length()}"
            CELLS -> cells(plugin).let { expected -> cells(script).let { actual -> if (expected == actual) null else "cells differ: $expected vs $actual" } }
            FOLDER -> {
                val expected = plugin.list().orEmpty().sorted()
                val actual = script.list().orEmpty().sorted()
                if (expected != actual) "files differ: $expected vs $actual"
                else expected.firstNotNullOfOrNull { name -> compare(CELLS, File(plugin, name), File(script, name))?.let { "$name: $it" } }
            }
            PIXELS -> pixels(plugin, script)
            CHARTS -> charts(plugin).let { expected -> charts(script).let { actual -> if (expected == actual) null else "charts differ: $expected vs $actual" } }
            else -> "unknown comparison $how"
        }
    }

    private fun cells(file: File): List<Pair<String, List<List<String>>>> = WorkbookFactory.create(file, null, true).use { workbook ->
        workbook.map { sheet ->
            sheet.sheetName to sheet.map { row -> (0 until row.lastCellNum.toInt().coerceAtLeast(0)).map { c -> row.getCell(c)?.let(::value) ?: "" } }
        }
    }

    private fun value(cell: Cell): String = when (val type = if (cell.cellType == CellType.FORMULA) cell.cachedFormulaResultType else cell.cellType) {
        CellType.NUMERIC -> "n:" + cell.numericCellValue
        CellType.STRING -> "s:" + cell.stringCellValue
        CellType.BOOLEAN -> "b:" + cell.booleanCellValue
        CellType.BLANK -> ""
        else -> type.name
    }

    private fun pixels(plugin: File, script: File): String? {
        val expected = decode(plugin)
        val actual = decode(script)
        return when {
            expected.width != actual.width || expected.height != actual.height -> "sizes differ: ${expected.width} x ${expected.height} vs ${actual.width} x ${actual.height}"
            !expected.sameAs(actual) -> "pixels differ at ${expected.width} x ${expected.height}"
            else -> null
        }
    }

    private fun decode(file: File): Bitmap = checkNotNull(BitmapFactory.decodeFile(file.absolutePath)) { "not an image: $file" }

    private fun charts(file: File): List<String> = XSSFWorkbook(file.inputStream()).use { workbook ->
        Charts.read(workbook, workbook.getSheet("Data") as XSSFSheet, SheetLimits.XLSX).map { it.toString() }
    }

    private companion object {
        const val PHASE = "codegenPhase"
        const val BYTES = "bytes"
        const val CELLS = "cells"
        const val FOLDER = "folder"
        const val PIXELS = "pixels"
        const val CHARTS = "charts"
    }

}

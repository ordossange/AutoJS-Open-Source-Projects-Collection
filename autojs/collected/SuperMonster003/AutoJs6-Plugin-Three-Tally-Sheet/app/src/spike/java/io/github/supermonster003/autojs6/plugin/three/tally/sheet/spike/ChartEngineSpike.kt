package io.github.supermonster003.autojs6.plugin.three.tally.sheet.spike

import android.content.Context
import android.os.SystemClock
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.CellWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.SheetOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.StreamingWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicLong
import java.util.zip.ZipFile
import org.autojs.plugin.xlsx.api.XlsxContract as C

/**
 * The chart items of roadmap P8.1 - P8.3 on the engine of the release build (R8): `addChart` writes the 11 charts of the
 * CHARTS spec of `.python/office_check.py` (titles are the spec ids) and a file of options, `updateChart` and
 * `removeChart` change copies of the Excel and LibreOffice fixtures, `getCharts` reads the 3D fixtures, and the streaming
 * writer adds a chart over 100,000 rows, its peak Java heap compared with the same run without the chart (appendix F).
 * The files go to `getExternalFilesDir("spike-out")` for `office_check.py inspect`.
 * zh-CN: 路线图 P8.1 - P8.3 的图表条目, 运行在 release 构建 (R8) 的引擎上: `addChart` 写出 `.python/office_check.py` CHARTS 规格的
 * 11 个图表 (标题为规格 id) 与一份选项文件, `updateChart` 与 `removeChart` 修改 Excel 与 LibreOffice 夹具的副本, `getCharts` 读取三维
 * 夹具, 流式写入器在 10 万行上加一个图表, 并与不加图表的同样运行比较 Java 堆峰值 (附录 F). 文件写到
 * `getExternalFilesDir("spike-out")`, 供 `office_check.py inspect` 核对.
 */
internal class ChartEngineSpike(private val context: Context, private val dir: File) {

    private val out: File = (context.getExternalFilesDir("spike-out") ?: File(dir, "spike-out")).apply { mkdirs() }

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(C.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    // ---- items ----------------------------------------------------------------------------------------------------

    /** `addChart` for every CHARTS id plus the options file, read back with `getCharts`. zh-CN: 为每个 CHARTS id 调用 `addChart` 并写出选项文件, 用 `getCharts` 读回. */
    fun write(): String {
        val start = SystemClock.elapsedRealtime()
        val file = File(out, "engine-charts.xlsx")
        editor().use { editor ->
            SheetOps(editor).apply(options(C.KEY_SHEET_OP to C.SHEET_OP_ADD, C.KEY_NAME to "Charts"))
            SPECS.forEachIndexed { i, (id, body) ->
                val model = ChartOps.add(editor, options(C.KEY_SHEET to "Charts", C.KEY_CHART to """{$body,"title":"$id","anchor":"${grid(i)}"}"""))
                check(model.index == i + 1 && model.name == "Chart ${i + 1}") { "$id index=${model.index} name=${model.name}" }
            }
            save(editor, file)
        }
        val options = File(out, "engine-options.xlsx")
        editor().use { editor ->
            OPTION_SPECS.forEach { ChartOps.add(editor, options(C.KEY_SHEET to "Data", C.KEY_CHART to it)) }
            save(editor, options)
        }
        val ms = SystemClock.elapsedRealtime() - start
        val types = open(file).use { book -> infos(book, "Charts").map { "${it["title"]}=${it["type"]}" } }
        val expected = SPECS.map { (id, _) -> "$id=${TYPES.getValue(id)}" }
        check(types == expected) { "read=$types" }
        val optionCount = open(options).use { book -> infos(book, "Data").size }
        check(optionCount == OPTION_SPECS.size) { "options read=$optionCount" }
        return "charts=${types.size} options=$optionCount ms=$ms bytes=${file.length()}+${options.length()}"
    }

    /**
     * `updateChart` and `removeChart` on a copy of a fixture: chart 1 becomes a smooth line over East, chart 6 (pie)
     * becomes a doughnut, chart 2 is removed and a column chart is added.
     * zh-CN: 在夹具副本上调用 `updateChart` 与 `removeChart`: 图表 1 改为基于 East 的平滑折线图, 图表 6 (饼图) 改为圆环图, 删除图表 2
     * 并新加一个柱形图.
     */
    fun change(name: String): String {
        val start = SystemClock.elapsedRealtime()
        val source = File(dir, name).apply { context.assets.open("office/$name").use { input -> outputStream().use { input.copyTo(it) } } }
        val file = File(out, "engine-changed-$name")
        open(source).use { book ->
            BookEditor.of(book).use { editor ->
                val sheet = C.KEY_SHEET to "Charts"
                ChartOps.update(editor, options(sheet, C.KEY_INDEX to 1, C.KEY_CHART to """{"type":"line","series":[{"name":"Data!D1","values":"Data!D2:D7"}],"smooth":true}"""))
                ChartOps.update(editor, options(sheet, C.KEY_INDEX to 6, C.KEY_CHART to """{"type":"doughnut","holeSize":35}"""))
                ChartOps.remove(editor, options(sheet, C.KEY_INDEX to 2))
                ChartOps.add(editor, options(sheet, C.KEY_CHART to """{"type":"column","categories":"Data!A2:A7","series":[{"name":"Data!C1","values":"Data!C2:C7"}],"title":"added","anchor":"A70:H85"}"""))
                save(editor, file)
            }
        }
        val ms = SystemClock.elapsedRealtime() - start
        val read = open(file).use { book -> infos(book, "Charts") }
        val types = read.map { it["type"] }
        check(read.size == 11) { "charts=${read.size}" }
        check(types.first() == "line" && read.first()["title"] == "column-clustered") { "first=${read.first()}" }
        check(types[4] == "doughnut") { "fifth=${read[4]}" }
        check(read.last()["title"] == "added" && types.last() == "column") { "last=${read.last()}" }
        check(read.none { it["title"] == "column-stacked" }) { "chart 2 was not removed" }
        return "charts=${read.size} ms=$ms types=${types.joinToString(",")}"
    }

    /** `getCharts` on a 3D fixture: the 3D variants are supported, surface and stock are not. zh-CN: 对三维夹具调用 `getCharts`: 三维变体受支持, 曲面图与股价图不受支持. */
    fun read3d(name: String): String {
        val start = SystemClock.elapsedRealtime()
        val source = File(dir, name).apply { context.assets.open("office/$name").use { input -> outputStream().use { input.copyTo(it) } } }
        val read = open(source).use { book -> infos(book, "Charts") }
        val ms = SystemClock.elapsedRealtime() - start
        val text = read.map { "${it["title"]}=${it["type"]}/${if (it["threeD"] == true) "3d" else "2d"}/${if (it["supported"] == true) "ok" else "unsupported"}" }
        val supported = read.filter { it["supported"] == true }
        check(supported.size == 4 && supported.all { it["threeD"] == true }) { "read=$text" }
        check(read.filter { it["supported"] != true }.all { it["type"] == "other" }) { "read=$text" }
        return "charts=${read.size} ms=$ms ${text.joinToString(" ")}"
    }

    /**
     * P8.3: 100,000 rows through the streaming writer with and without one chart over all of them; the peak Java heap of
     * each run (sampled every 5 ms after a GC) goes in appendix F. The sample counts garbage not yet collected, and a run
     * after another finds a heap the first one grew, so three rounds alternate the order and the medians are compared.
     * zh-CN: P8.3: 用流式写入器写 10 万行, 分别带与不带一个覆盖全部行的图表; 每次运行的 Java 堆峰值 (GC 后每 5 毫秒采样一次) 写入附录 F.
     * 采样包含尚未回收的垃圾, 后一次运行面对的是前一次撑大的堆, 所以交替顺序跑三轮, 比较中位数.
     */
    fun writer(): String {
        val runs = listOf(true, false, false, true, true, false).map { chart ->
            chart to stream(if (chart) File(out, "engine-writer-100k.xlsx") else File(dir, "writer-plain-100k.xlsx"), chart)
        }
        val plain = summary(runs.filter { !it.first }.map { it.second })
        val charted = summary(runs.filter { it.first }.map { it.second })
        val file = File(out, "engine-writer-100k.xlsx")
        val reference = "Rows!" + DOLLAR + "B" + DOLLAR + "2:" + DOLLAR + "B" + DOLLAR + (ROWS + 1)
        val parts = ZipFile(file).use { zip ->
            zip.entries().asSequence().filter { it.name.matches(Regex("xl/charts/chart\\d+\\.xml")) }.map { entry ->
                zip.getInputStream(entry).use { it.readBytes().toString(Charsets.UTF_8) }
            }.toList()
        }
        check(parts.size == 1 && reference in parts[0]) { "chart parts=${parts.size} reference $reference" }
        check("<c:pt " !in parts[0]) { "the Writer chart has cached points" }
        return "rows=$ROWS plain=[$plain] chart=[$charted] bytes=${file.length()}"
    }

    // ---- helpers ----------------------------------------------------------------------------------------------------

    private class Run(val ms: Long, val base: Long, val peak: Long)

    private fun summary(runs: List<Run>): String {
        val deltas = runs.map { it.peak - it.base }.sorted()
        return "ms=${runs.joinToString("/") { it.ms.toString() }} baseMB=${runs.joinToString("/") { mb(it.base) }} " +
            "peakMB=${runs.joinToString("/") { mb(it.peak) }} deltaMB=${runs.joinToString("/") { mb(it.peak - it.base) }} medianDeltaMB=${mb(deltas[deltas.size / 2])}"
    }

    private fun stream(file: File, chart: Boolean): Run {
        val runtime = Runtime.getRuntime()
        runtime.gc()
        SystemClock.sleep(200)
        val base = runtime.totalMemory() - runtime.freeMemory()
        val peakBytes = AtomicLong(base)
        val running = AtomicBoolean(true)
        val sampler = Thread {
            while (running.get()) {
                peakBytes.accumulateAndGet(runtime.totalMemory() - runtime.freeMemory()) { a, b -> maxOf(a, b) }
                SystemClock.sleep(5)
            }
        }.apply { start() }
        val start = SystemClock.elapsedRealtime()
        val writer = StreamingWriter.create(options()) { ByteArrayOutputStream() }
        try {
            FileOutputStream(file).buffered().use { out ->
                writer.addSheet(options(C.KEY_NAME to "Rows"))
                writer.addRows(listOf(listOf("id", "value")), CellWriter.Choice.NONE)
                if (chart) {
                    val model = writer.addChart(options(C.KEY_CHART to """{"type":"line","title":"Rows","series":[{"name":"B1","values":"B2:B${ROWS + 1}"}],"anchor":"D2:K20"}"""))
                    check(model.index == 1) { "index=${model.index}" }
                }
                for (first in 0 until ROWS step 1_000) {
                    writer.addRows((first until first + 1_000).map { listOf(it.toDouble(), (it % 997).toDouble()) }, CellWriter.Choice.NONE)
                }
                writer.finish(out, dir, null)
            }
        } catch (e: Throwable) {
            writer.discard()
            throw e
        } finally {
            running.set(false)
            sampler.join()
        }
        val ms = SystemClock.elapsedRealtime() - start
        return Run(ms, base, peakBytes.get())
    }

    private fun mb(bytes: Long) = "%.1f".format(bytes / 1048576.0)

    private fun editor(): BookEditor {
        val editor = BookEditor.create(C.FORMAT_XLSX)
        SheetOps(editor).apply(options(C.KEY_SHEET_OP to C.SHEET_OP_RENAME, C.KEY_SHEET to "Sheet1", C.KEY_NAME to "Data"))
        editor.writeRows(options(C.KEY_SHEET to "Data", C.KEY_ROW_START to 1), DATA)
        SheetOps(editor).apply(options(C.KEY_SHEET_OP to C.SHEET_OP_ADD, C.KEY_NAME to "Other"))
        editor.writeRows(options(C.KEY_SHEET to "Other", C.KEY_ROW_START to 1), OTHER)
        return editor
    }

    private fun save(editor: BookEditor, file: File) {
        FileOutputStream(file).use { Saver.save(editor, C.FORMAT_XLSX, null, true, it, dir, null) }
    }

    private fun open(file: File): Book = BookOpener.open(file, BookOpener.Request(mode = C.MODE_FULL, displayName = file.name))

    private fun infos(book: Book, sheet: String) = ChartOps.read(book, (book as? PoiBook)?.workbook, options(C.KEY_SHEET to sheet))

    private fun grid(index: Int): String {
        val start = (index % 3) * 9
        val top = (index / 3) * 16 + 1
        return "${'A' + start}$top:${'A' + start + 7}${top + 14}"
    }

    companion object {

        private val DOLLAR = Char(36).toString()

        private const val ROWS = 100_000

        private val DATA: List<Any?> = listOf<Any?>(listOf("Month", "North", "South", "East", null, "X", "Y", "Size")) + listOf(
            listOf("Jan", 12.0, 8.0, 5.0, null, 1.5, 3.0, 10.0),
            listOf("Feb", 18.0, 11.0, 9.0, null, 2.5, 7.0, 25.0),
            listOf("Mar", 15.0, 14.0, 7.0, null, 3.0, 4.0, 15.0),
            listOf("Apr", 22.0, 13.0, 12.0, null, 4.5, 9.0, 30.0),
            listOf("May", 27.0, 16.0, 10.0, null, 5.0, 6.0, 20.0),
            listOf("Jun", 25.0, 21.0, 14.0, null, 6.5, 8.0, 12.0),
        )

        private val OTHER: List<Any?> = listOf<Any?>(listOf("Week", "Target")) +
            listOf(20.0, 20.0, 22.0, 24.0, 26.0, 28.0).mapIndexed { i, v -> listOf("W${i + 1}", v) }

        private const val THREE = """"categories":"Data!A2:A7","series":[{"name":"Data!B1","values":"Data!B2:B7"},{"name":"Data!C1","values":"Data!C2:C7"},{"name":"Data!D1","values":"Data!D2:D7"}]"""
        private const val ONE = """"categories":"Data!A2:A7","series":[{"name":"Data!B1","values":"Data!B2:B7"}]"""
        private const val XY = """"series":[{"name":"Data!G1","x":"Data!F2:F7","values":"Data!G2:G7"}]"""
        private const val BUBBLE = """"series":[{"name":"Data!H1","x":"Data!F2:F7","values":"Data!G2:G7","size":"Data!H2:H7"}]"""

        /** The CHARTS ids of office_check.py with their spec bodies. zh-CN: office_check.py 的 CHARTS id 及其规格主体. */
        private val SPECS = listOf(
            "column-clustered" to """"type":"column",$THREE""",
            "column-stacked" to """"type":"column",$THREE,"stacked":true""",
            "bar-percent" to """"type":"bar",$THREE,"stacked":"percent"""",
            "line" to """"type":"line",$THREE""",
            "line-smooth" to """"type":"line",$THREE,"smooth":true""",
            "pie" to """"type":"pie",$ONE""",
            "doughnut" to """"type":"doughnut",$ONE""",
            "area" to """"type":"area",$THREE""",
            "scatter" to """"type":"scatter",$XY""",
            "radar" to """"type":"radar",$THREE""",
            "bubble" to """"type":"bubble",$BUBBLE""",
        )

        private val TYPES = mapOf(
            "column-clustered" to "column", "column-stacked" to "column", "bar-percent" to "bar", "line" to "line", "line-smooth" to "line",
            "pie" to "pie", "doughnut" to "doughnut", "area" to "area", "scatter" to "scatter", "radar" to "radar", "bubble" to "bubble",
        )

        private val OPTION_SPECS = listOf(
            """{"type":"column",$THREE,"stacked":true,"title":"Stacked","dataLabels":true}""",
            """{"type":"bar",$THREE,"stacked":"percent","legend":"bottom"}""",
            """{"type":"line",$THREE,"stacked":true,"smooth":true,"legend":"top"}""",
            """{"type":"area",$THREE,"stacked":"percent","legend":false}""",
            """{"type":"doughnut",$ONE,"holeSize":30,"legend":"left","dataLabels":true}""",
            """{"type":"column",$ONE,"axes":{"x":{"title":"Month"},"y":{"title":"Units","min":0,"max":40}}}""",
            """{"type":"scatter",$XY,"smooth":true,"axes":{"x":{"min":1,"max":7},"y":{"title":"Y value"}}}""",
            """{"type":"line","categories":"A2:A7","series":[{"name":"B1","values":"B2:B7","color":"#FF8800"},{"name":"Other!B1","values":"Other!B2:B7"},{"name":"Plan","values":"C2:C7"}]}""",
            """{"type":"pie",$ONE,"varyColors":false,"dataLabels":true}""",
            """{"type":"radar",$THREE,"legend":"bottom","axes":{"y":{"min":0,"max":30}}}""",
            """{"type":"bubble",$BUBBLE,"dataLabels":true,"anchor":{"from":"A40","width":600,"height":360}}""",
        )
    }

}

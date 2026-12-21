package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.os.SystemClock
import android.util.Log
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditEntry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PagedSource
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream

/**
 * Roadmap P12.5 measurements on a device (appendix F): how long a file takes to open read-only (the viewer before
 * P12.5: no editor) and editable (the editor takes over the loaded workbook), for a small workbook, about 100,000 cells
 * and about 5 MB; and how long a csv of 10,000 to 1,000,000 fields takes to load whole for editing, which share of it
 * making the cells takes ([EditEntry.MAKE_SHARE]) and how much Java heap it takes. Since D465 (Q263 (c)) every csv
 * within the whole load bounds opens editable, so the editable rounds time that load. Each case writes
 * `files/open-times/<case>.json` in the external files directory and logs it under `TallyOpenTimes`. Runs only with the
 * instrumentation argument `tallyOpenTimes true`.
 * zh-CN: 在设备上测量路线图 P12.5 (附录 F): 文件以只读打开 (P12.5 之前的查看器: 没有编辑器) 与以可编辑打开 (编辑器接管已载入的工作簿) 各需多久,
 * 文件为小工作簿, 约 10 万单元格与约 5 MB; 以及 1 万到 100 万字段的 csv 整份载入以供编辑的耗时, 其中生成单元格所占的比例
 * ([EditEntry.MAKE_SHARE]) 与 Java 堆占用. 自 D465 (Q263 (c)) 起整份载入上限之内的 csv 都打开即可编辑, 因此可编辑的几轮计的就是这次载入.
 * 每个用例把结果写到外部文件目录的 `files/open-times/<用例>.json` 并以 `TallyOpenTimes` 记录日志. 只在仪器参数 `tallyOpenTimes true` 时运行.
 */
@RunWith(AndroidJUnit4::class)
class ViewerOpenTimeDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun requireArgument() {
        assumeTrue("needs the instrumentation argument $ARGUMENT true", InstrumentationRegistry.getArguments().getString(ARGUMENT) == "true")
    }

    @Test
    fun smallWorkbook() = openTimes("small", scratch("export.xlsx").apply { writeExport(this) })

    @Test
    fun workbookOf100kCells() = openTimes("xlsx-100k", scratch("large-100k.xlsx").apply { LargeFiles.writeWorkbook(this, 5_000) })

    @Test
    fun workbookOf5Mb() = openTimes("xlsx-5mb", scratch("large-5mb.xlsx").apply { LargeFiles.writeWorkbook(this, ROWS_5MB) })

    /** csvs: read-only stays paged, editable parses them whole (D465). zh-CN: csv: 只读时仍分页, 可编辑时整份解析 (D465). */
    @Test
    fun csvOf2kFields() = openTimes("csv-2k", scratch("fields-2k.csv").apply { writeCsv(this, 2_000) })

    @Test
    fun csvOf10kFields() = openTimes("csv-10k", scratch("fields-10k.csv").apply { writeCsv(this, 10_000) })

    @Test
    fun csvOf50kFields() = openTimes("csv-50k", scratch("fields-50k.csv").apply { writeCsv(this, 50_000) })

    @Test
    fun csvLoadedWhole() {
        val results = JSONArray()
        for (fields in intArrayOf(10_000, 25_000, 50_000, 100_000, 500_000, 1_000_000)) {
            val file = scratch("fields-$fields.csv")
            writeCsv(file, fields)
            System.gc()
            val runtime = Runtime.getRuntime()
            val usedBefore = runtime.totalMemory() - runtime.freeMemory()
            val started = SystemClock.uptimeMillis()
            val source = ViewerFiles.open(ViewerEntry(file, file.name, owns = false), null)
            val opened = SystemClock.uptimeMillis()
            var cells = 0L
            val block = EditEntry.block(source, file.length(), false, ViewerFiles.fullLoadCells()) { cells = it }
            val counted = SystemClock.uptimeMillis()
            val row = JSONObject().put("fields", fields).put("bytes", file.length()).put("pagedOpenMs", opened - started).put("countMs", counted - opened)
            if (block == null) {
                // When the cells are made: the progress reaches the share of making them (D465). zh-CN: 单元格生成完毕之时: 进度到达生成所占的比例 (D465).
                var made = 0L
                val editor = EditEntry.csvEditor((source as PagedSource).book as CsvBook, null, { share ->
                    if (made == 0L && share >= EditEntry.MAKE_SHARE) made = SystemClock.uptimeMillis()
                }, cells)
                val loaded = SystemClock.uptimeMillis()
                val usedAfter = runtime.totalMemory() - runtime.freeMemory()
                row.put("loadMs", loaded - counted).put("heapMb", (usedAfter - usedBefore) / MB).put("totalMs", loaded - started)
                if (made > 0) row.put("makeMs", made - counted).put("makeShare", (made - counted).toDouble() / (loaded - counted).coerceAtLeast(1))
                editor.close()
            } else {
                row.put("block", block.name)
            }
            source.close()
            row.put("maxHeapMb", runtime.maxMemory() / MB).put("fullLoadCells", ViewerFiles.fullLoadCells())
            results.put(row)
            file.delete()
        }
        report("csv-load", JSONObject().put("cases", results))
    }

    private fun openTimes(label: String, file: File) {
        val readOnly = ArrayList<Long>()
        val editable = ArrayList<Long>()
        var styled = true
        var padded = false
        var checkpoints = 0
        for (round in 0 until ROUNDS) {
            for (only in booleanArrayOf(true, false)) {
                System.gc()
                val started = SystemClock.uptimeMillis()
                ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file, readOnly = only)).use { scenario ->
                    val frame = await(scenario) { m ->
                        m.document.frame?.takeIf { m.document.phase == ViewerDocument.Phase.Ready && (only && m.readOnly || !only && (m.edit.editing || m.edit.block != null)) }
                    }
                    val elapsed = SystemClock.uptimeMillis() - started
                    if (only) readOnly += elapsed else editable += elapsed
                    styled = frame.styled
                    if (!only) {
                        padded = frame.padded
                        checkpoints = File(context.cacheDir, "viewer-edit").listFiles()?.count { it.isDirectory } ?: 0
                    }
                }
            }
        }
        report(
            label,
            JSONObject().put("bytes", file.length()).put("styled", styled).put("editablePadded", padded)
                .put("readOnlyMs", JSONArray(readOnly)).put("editableMs", JSONArray(editable))
                .put("readOnlyMedianMs", readOnly.sorted()[readOnly.size / 2]).put("editableMedianMs", editable.sorted()[editable.size / 2])
                .put("checkpointDirectoriesWhileOpen", checkpoints),
        )
        file.delete()
    }

    private fun report(label: String, json: JSONObject) {
        val directory = File(context.getExternalFilesDir(null), "open-times").apply { mkdirs() }
        File(directory, "$label.json").writeText(json.toString(2))
        Log.i(TAG, "$label: $json")
        assertTrue(json.length() > 0)
    }

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + OPEN_TIMEOUT_MS
        while (true) {
            var value: T? = null
            scenario.onActivity { value = probe(ViewModelProvider(it)[ViewerViewModel::class.java]) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) throw AssertionError("the viewer did not open")
            SystemClock.sleep(POLL_MS)
        }
    }

    /** The `export.xlsx` of the E4 lists: Data!A1:E21, a bold header, prices and dates. zh-CN: E4 清单中的 `export.xlsx`: Data!A1:E21, 加粗表头, 价格与日期. */
    private fun writeExport(file: File) {
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Data")
            val bold = workbook.createCellStyle().apply { setFont(workbook.createFont().apply { bold = true }) }
            val price = workbook.createCellStyle().apply { dataFormat = workbook.createDataFormat().getFormat("0.00") }
            val date = workbook.createCellStyle().apply { dataFormat = workbook.createDataFormat().getFormat("yyyy-mm-dd") }
            val header = sheet.createRow(0)
            listOf("Item", "Qty", "Price", "Date", "Note").forEachIndexed { i, text -> header.createCell(i).apply { setCellValue(text); cellStyle = bold } }
            for (r in 1..20) {
                val row = sheet.createRow(r)
                row.createCell(0).setCellValue("Item $r")
                row.createCell(1).setCellValue(r.toDouble())
                row.createCell(2).apply { setCellValue(r * 1.25); cellStyle = price }
                row.createCell(3).apply { setCellValue(45_000.0 + r); cellStyle = date }
                row.createCell(4).setCellValue("Note $r")
            }
            FileOutputStream(file).use { workbook.write(it) }
        }
    }

    /** A csv of [fields] fields, ten a row. zh-CN: 含 [fields] 个字段的 csv, 每行十个. */
    private fun writeCsv(file: File, fields: Int) {
        FileOutputStream(file).buffered(1 shl 20).use { out ->
            for (row in 1..fields / CSV_COLUMNS) {
                out.write((1..CSV_COLUMNS).joinToString(",", postfix = "\n") { if (it % 2 == 0) "${row * it}" else "Text $row-$it" }.toByteArray())
            }
        }
    }

    private fun scratch(name: String) = File(context.cacheDir, "open-time-$name").apply { delete() }

    private companion object {

        const val ARGUMENT = "tallyOpenTimes"

        const val TAG = "TallyOpenTimes"

        const val ROUNDS = 3

        /** Rows of [LargeFiles.writeWorkbook] for about 5 MB. zh-CN: [LargeFiles.writeWorkbook] 生成约 5 MB 所需的行数. */
        const val ROWS_5MB = 50_000

        const val CSV_COLUMNS = 10

        const val MB = 1024L * 1024

        const val OPEN_TIMEOUT_MS = 300_000L

        const val POLL_MS = 20L

    }

}

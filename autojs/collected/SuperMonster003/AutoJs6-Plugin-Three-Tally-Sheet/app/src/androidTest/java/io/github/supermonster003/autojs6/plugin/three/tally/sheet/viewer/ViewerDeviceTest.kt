package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.SystemClock
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.crypt.EncryptionMode
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit

/**
 * Roadmap P3.1 on a device: the viewer opens a styled fixture through the toolbox handle and shows its visible sheets
 * with the expected cell text, number formats, merges, freeze panes, links, comments, data bars and formulas; sorting
 * and searching work on the open sheet; a csv keeps its text (D101) in a paged source (D95); an encrypted workbook asks
 * for its password without changing the original; a file URI into the plugin data directory is refused; a csv beyond
 * the sheet limits shows its first 1,048,576 rows and the free heap bounds the full load (D110).
 * zh-CN: 在设备上验证路线图 P3.1: 查看器经工具箱句柄打开带样式的夹具, 显示其可见工作表, 单元格文本, 数字格式, 合并, 冻结窗格, 链接,
 * 批注, 数据条与公式符合预期; 在打开的工作表上排序与搜索可用; csv 在分页源中保留原文 (D101, D95); 加密工作簿请求密码且不改动原文件;
 * 指向插件数据目录的 file URI 被拒绝; 超出工作表上限的 csv 显示前 1,048,576 行, 剩余堆限制整载的单元格数 (D110).
 */
@RunWith(AndroidJUnit4::class)
class ViewerDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun styledWorkbookShowsVisibleSheetsAndCells() {
        val file = scratch("styled.xlsx").apply { writeStyled(this) }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
            val model = model(scenario)
            val document = model.document
            assertEquals(listOf("Data", "Hidden", "Second"), document.sheets.map { it.name })
            assertEquals(listOf(false, true, false), document.sheets.map { it.hidden })
            val frame = document.frame!!
            assertEquals("Data", frame.sheet.name)
            assertEquals(1, frame.freezeRows)
            assertEquals(1, frame.freezeColumns)
            assertTrue(frame.merges.any { it == CellRange(8, 1, 8, 3) })
            assertTrue(frame.styled)

            val rows = rows(document, 1..10)
            assertEquals("Name", rows[0].cell(1)?.text)
            assertEquals("1.50", rows[1].cell(2)?.text)
            assertEquals("note", rows[1].cell(1)?.comment)
            assertEquals("Tester", rows[1].cell(1)?.commentAuthor)
            assertEquals("Merged", rows[7].cell(1)?.text)
            assertEquals("https://example.com/", rows[8].cell(1)?.link)
            for (row in 2..6) assertNotNull("data bar on B$row", rows[row - 1].cell(2)?.bar)
            assertEquals("SUM(B2:B6)", rows[9].cell(2)?.formula)
            assertEquals("22.50", rows[9].cell(2)?.text)

            compose.onNodeWithText("Second").assertExists()
            compose.onNodeWithText("Hidden").assertDoesNotExist()

            val found = callback<CellRef?> { done -> document.search("name_3", null, true, done) }
            assertEquals(CellRef(4, 1), found)

            // Roadmap D175: a sheet held whole counts the matches (A2:A6) and wraps around both ways.
            // zh-CN: 路线图 D175: 整体载入的工作表统计匹配项 (A2:A6), 两个方向都会绕回.
            fun count(query: String, from: CellRef?, forward: Boolean): Pair<CellRef?, String?> = callback { done ->
                document.search(query, from, forward) { cell -> done(cell to document.matchCount?.let { "${it.index}/${it.total}" }) }
            }
            assertEquals(CellRef(2, 1) to "1/5", count("name_", null, true))
            assertEquals(CellRef(3, 1) to "2/5", count("name_", CellRef(2, 1), true))
            assertEquals(CellRef(6, 1) to "5/5", count("name_", CellRef(2, 1), false))
            assertEquals(CellRef(2, 1) to "1/5", count("name_", CellRef(6, 1), true))
            assertEquals(CellRef(1, 1) to "1/6", count("NAME", null, true))
            assertEquals(null to "0/0", count("absent", null, true))

            // Roadmap D176: a drag sets a column width and fitting measures the rows shown, both in the view only.
            // zh-CN: 路线图 D176: 拖动设定列宽, 适应列宽测量已显示的行, 都只改视图.
            val density = context.resources.displayMetrics.density
            await(scenario) { it.document.peek(10) }
            fun width(expected: (Float) -> Boolean): Float = await(scenario) { m -> m.document.frame?.columnAxis?.size(2)?.takeIf(expected) }
            InstrumentationRegistry.getInstrumentation().runOnMainSync { document.setColumnWidth(2, 20f) }
            width { kotlin.math.abs(it - 20f * density) < 0.5f }
            InstrumentationRegistry.getInstrumentation().runOnMainSync { document.fitColumn(2) }
            val fitted = width { it > 20f * density + 0.5f }
            assertTrue("fitted width $fitted", fitted >= ViewerDocument.MIN_AUTO_WIDTH * density - 0.5f && fitted <= ViewerDocument.MAX_VIEW_WIDTH * density)

            // Descending by B: the frozen header stays, then B10 (22.5), B6 (7.5) ... and the blank B cells last (D97).
            // zh-CN: 按 B 列降序: 冻结的表头不动, 然后是 B10 (22.5), B6 (7.5) ..., B 列为空的行排在最后 (D97).
            assertTrue(callback<Boolean> { done -> document.sort(2, false, done) })
            val sorted = await(scenario) { it.document.frame?.takeIf { f -> f.sorted } }
            assertEquals(1, sorted.sourceRow(1))
            assertEquals(10, sorted.sourceRow(2))
            assertEquals(6, sorted.sourceRow(3))
            assertEquals(3, sorted.displayRow(6))
            assertEquals(2, sorted.sourceRow(7))
            assertEquals(setOf(7, 8, 9), (8..10).map { sorted.sourceRow(it) }.toSet())

            scenario.onActivity { model(it).document.selectSheet(document.sheets[2]) }
            val second = await(scenario) { it.document.frame?.takeIf { f -> f.sheet.name == "Second" } }
            assertEquals("Second sheet", rows(document, 1..1)[0].cell(1)?.text)
            assertFalse(second.sorted)
        }
    }

    @Test
    fun csvKeepsTextInPagedSource() {
        val file = scratch("codes.csv").apply { writeText("id,name\n007,a\n008,b\n") }
        // Read-only, so the csv stays in its paged source (an editable csv is parsed whole, roadmap P12.5).
        // zh-CN: 以只读打开, csv 留在分页来源中 (可编辑的 csv 整份解析, 路线图 P12.5).
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file, readOnly = true)).use { scenario ->
            val frame = await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
            assertFalse(frame.styled)
            assertEquals(3, frame.rows)
            val rows = rows(model(scenario).document, 1..3)
            assertEquals("007", rows[1].cell(1)?.text)
            assertEquals("b", rows[2].cell(2)?.text)
        }
    }

    @Test
    fun csvBeyondTheSheetLimitsShowsItsFirstRows() {
        val limit = 1_048_576
        val file = scratch("tall.csv")
        file.bufferedWriter().use { out -> repeat(limit + 10) { out.write("${it % 10}\n") } }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
            val document = model(scenario).document
            // Reading stops at the last row a sheet holds (D110). zh-CN: 读取止于工作表能容纳的最后一行 (D110).
            assertEquals(null, callback<Int?>(READ_ALL_MS) { done -> document.reach(limit + 1, done) })
            val frame = await(scenario) { it.document.frame?.takeIf { f -> f.complete } }
            assertTrue("marked as truncated", frame.truncated)
            assertEquals(limit, frame.rows)
            assertEquals(limit, callback<Int?> { done -> document.reach(limit, done) })
            assertEquals("5", rows(document, limit..limit)[0].cell(1)?.text)
        }
        file.delete()
    }

    @Test
    fun heapBoundsTheFullLoad() {
        val mib = 1024L * 1024
        // D110: 60% of the free heap at 750 bytes a cell, at most MAX_CELLS_FULL_LOAD. zh-CN: D110: 剩余堆的 60%, 每个单元格 750 字节, 至多 MAX_CELLS_FULL_LOAD.
        assertEquals(144_284L, ViewerFiles.fullLoadCells(192 * mib, 20 * mib))
        assertEquals(412_719L, ViewerFiles.fullLoadCells(512 * mib, 20 * mib))
        assertEquals(1_000_000L, ViewerFiles.fullLoadCells(4096 * mib, 20 * mib))
        assertEquals(0L, ViewerFiles.fullLoadCells(192 * mib, 200 * mib))
    }

    @Test
    fun encryptedWorkbookAsksForThePassword() {
        val plain = scratch("plain.xlsx").apply { writeStyled(this) }
        val file = scratch("encrypted.xlsx")
        POIFSFileSystem().use { fs ->
            val encryptor = EncryptionInfo(EncryptionMode.agile).encryptor
            encryptor.confirmPassword(PASSWORD)
            encryptor.getDataStream(fs).use { out -> plain.inputStream().use { it.copyTo(out) } }
            FileOutputStream(file).use { fs.writeFilesystem(it) }
        }
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
            val asked = await(scenario) { it.document.phase as? ViewerDocument.Phase.Password }
            assertFalse(asked.wrong)
            scenario.onActivity { model(it).submitPassword("wrong") }
            await(scenario) { (it.document.phase as? ViewerDocument.Phase.Password)?.takeIf { p -> p.wrong } }
            scenario.onActivity { model(it).submitPassword(PASSWORD) }
            await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
            assertEquals("1.50", rows(model(scenario).document, 2..2)[0].cell(2)?.text)
        }
        assertTrue("the original stays encrypted", FormatSniffer.sniff(file, null, file.name).encrypted)
    }

    @Test
    fun fileUriIntoPluginDataIsRefused() {
        val file = scratch("private.csv").apply { writeText("a,b\n1,2\n") }
        val intent = Intent(Intent.ACTION_VIEW, Uri.fromFile(file)).setClass(context, ThreeTallySheetViewerActivity::class.java)
        ActivityScenario.launch<ThreeTallySheetViewerActivity>(intent).use { scenario ->
            val failed = await(scenario) { it.document.phase as? ViewerDocument.Phase.Failed }
            assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, failed.failure.code)
        }
    }

    /**
     * Roadmap P7.5: an ods reaches the viewer through `ACTION_VIEW` by its type alone (a name without an extension) and
     * by its name alone (an unspecific type), the way a file manager hands it over (host D311).
     * zh-CN: 路线图 P7.5: ods 经 `ACTION_VIEW` 进入查看器, 只凭类型 (名称不带扩展名) 或只凭名称 (类型不具体) 均可, 与文件管理器的交付方式一致 (宿主 D311).
     */
    @Test
    fun odsOpensThroughActionViewByTypeOrName() {
        val directory = File(context.getExternalFilesDir(null), "device-viewer-ods").apply { deleteRecursively(); mkdirs() }
        try {
            for ((name, type) in listOf("book" to ODS_MIME, "my.book.ods" to "application/octet-stream")) {
                val file = File(directory, name)
                InstrumentationRegistry.getInstrumentation().context.assets.open("office/lo-features.ods").use { input ->
                    file.outputStream().use { input.copyTo(it) }
                }
                val intent = Intent(Intent.ACTION_VIEW).setDataAndType(Uri.fromFile(file), type)
                    .setClass(context, ThreeTallySheetViewerActivity::class.java)
                ActivityScenario.launch<ThreeTallySheetViewerActivity>(intent).use { scenario ->
                    await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
                    val model = model(scenario)
                    assertEquals(name, listOf("Values", "Second", "Hidden"), model.document.sheets.map { it.name })
                    assertEquals(name, "1234.5", rows(model.document, 1..1)[0].cell(2)?.text)
                }
                assertTrue("the original stays in place", file.isFile)
            }
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun addressesParse() {
        assertEquals(null to "B12", parseAddress(" B12 "))
        assertEquals("Sheet2" to "A1", parseAddress("Sheet2!A1"))
        assertEquals("My 'q' sheet" to "A1", parseAddress("'My ''q'' sheet'!\$A\$1:B2"))
        assertEquals(null, parseAddress("Sheet2!"))
        assertEquals(null, parseAddress("!A1"))
    }

    private fun writeStyled(file: File) {
        XSSFWorkbook().use { workbook ->
            val data = workbook.createSheet("Data")
            workbook.createSheet("Hidden").createRow(0).createCell(0).setCellValue("hidden")
            workbook.createSheet("Second").createRow(0).createCell(0).setCellValue("Second sheet")
            workbook.setSheetHidden(1, true)
            val decimal = workbook.createCellStyle().apply { dataFormat = workbook.createDataFormat().getFormat("0.00") }
            data.createRow(0).apply {
                createCell(0).setCellValue("Name")
                createCell(1).setCellValue("Amount")
            }
            for (i in 1..5) {
                data.createRow(i).apply {
                    createCell(0).setCellValue("name_$i")
                    createCell(1).apply {
                        setCellValue(i * 1.5)
                        cellStyle = decimal
                    }
                }
            }
            data.createFreezePane(1, 1)
            data.createRow(7).createCell(0).setCellValue("Merged")
            data.addMergedRegion(CellRangeAddress(7, 7, 0, 2))
            data.createRow(8).createCell(0).apply {
                setCellValue("link")
                hyperlink = workbook.creationHelper.createHyperlink(HyperlinkType.URL).apply { address = "https://example.com/" }
            }
            data.createRow(9).createCell(1).apply {
                cellFormula = "SUM(B2:B6)"
                cellStyle = decimal
            }
            val drawing = data.createDrawingPatriarch()
            val anchor = workbook.creationHelper.createClientAnchor().apply {
                setCol1(1)
                setCol2(3)
                row1 = 1
                row2 = 4
            }
            data.getRow(1).getCell(0).cellComment = drawing.createCellComment(anchor).apply {
                string = workbook.creationHelper.createRichTextString("note")
                author = "Tester"
            }
            val formatting = data.sheetConditionalFormatting
            val bar = formatting.createConditionalFormattingRule(XSSFColor(byteArrayOf(0x63, 0xBE.toByte(), 0x7B), null))
            formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("B2:B6")), bar)
            workbook.creationHelper.createFormulaEvaluator().evaluateAll()
            FileOutputStream(file).use { workbook.write(it) }
        }
    }

    private fun model(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        var model: ViewerViewModel? = null
        scenario.onActivity { model = model(it) }
        return model!!
    }

    private fun model(activity: ThreeTallySheetViewerActivity): ViewerViewModel = ViewModelProvider(activity)[ViewerViewModel::class.java]

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            var value: T? = null
            scenario.onActivity { value = probe(model(it)) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("timed out; phase=" + model(scenario).document.phase)
            SystemClock.sleep(POLL_MS)
        }
    }

    /** Source rows [range] read on the document thread. zh-CN: 在文档线程上读取的源行 [range]. */
    private fun rows(document: ViewerDocument, range: IntRange): List<GridRow> {
        val latch = CountDownLatch(1)
        var rows: List<GridRow> = emptyList()
        document.withSource { _, content ->
            try {
                rows = range.map { content!!.row(it) }
            } finally {
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        return rows
    }

    /** Runs [call] on the main thread and waits for its callback. zh-CN: 在主线程上运行 [call] 并等待其回调. */
    private fun <T> callback(timeout: Long = TIMEOUT_MS, call: (done: (T) -> Unit) -> Unit): T {
        val latch = CountDownLatch(1)
        var result: Any? = null
        InstrumentationRegistry.getInstrumentation().runOnMainSync {
            call { value ->
                result = value
                latch.countDown()
            }
        }
        assertTrue(latch.await(timeout, TimeUnit.MILLISECONDS))
        @Suppress("UNCHECKED_CAST")
        return result as T
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-viewer-$name").apply { delete() }

    private companion object {

        const val PASSWORD = "tally-p3-1"

        const val ODS_MIME = "application/vnd.oasis.opendocument.spreadsheet"

        const val TIMEOUT_MS = 30_000L

        const val POLL_MS = 50L

        /** Reading a csv of a million rows on a slow emulator. zh-CN: 在慢速模拟器上读完百万行的 csv. */
        const val READ_ALL_MS = 300_000L

    }

}

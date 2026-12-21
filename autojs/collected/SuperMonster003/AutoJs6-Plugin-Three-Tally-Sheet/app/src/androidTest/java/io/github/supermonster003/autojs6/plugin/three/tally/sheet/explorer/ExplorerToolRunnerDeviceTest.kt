package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import android.content.Context
import android.graphics.BitmapFactory
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Merger
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.usermodel.DataFormatter
import org.apache.poi.ss.usermodel.WorkbookFactory
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.explorer.api.ExplorerActionProtocol
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.After
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.nio.charset.Charset

/**
 * The file manager tools of roadmap P3.5 on a device, through a host session that writes into a local folder the way
 * the host does (reservations, `OUTPUT_CONFLICT_FAIL` refusals, a staging area, output batches and trees): every tool
 * on the committed samples, the names next to the source with numbering on a clash (appendix D Q2 (a)), one batch for
 * a split and a folder past `MAX_OUTPUT_BATCH_ENTRIES` sheets, encrypted inputs, and nothing left behind by a
 * cancellation or a refused commit.
 * zh-CN: 在设备上经一个按宿主方式写入本地文件夹的宿主会话 (预留, `OUTPUT_CONFLICT_FAIL` 拒绝, 暂存区, 输出批与目录树) 验证路线图 P3.5
 * 的文件管理器工具: 每个工具处理入库样例, 结果名称在源文件旁边并在冲突时编号 (附录 D Q2 (a)), 拆分作为一个输出批, 超过
 * `MAX_OUTPUT_BATCH_ENTRIES` 个 sheet 时放进文件夹, 加密输入, 以及取消或提交被拒时不留下任何内容.
 */
@RunWith(AndroidJUnit4::class)
class ExplorerToolRunnerDeviceTest {

    private val testContext: Context
        get() = InstrumentationRegistry.getInstrumentation().context

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val root: File by lazy { File(context.cacheDir, "explorer-device-test") }

    private lateinit var folder: File

    private lateinit var session: FolderHostSession

    private lateinit var runner: ExplorerToolRunner

    private var ops = 0L

    @Before
    fun setUp() {
        root.deleteRecursively()
        folder = File(root, "folder").apply { mkdirs() }
        session = FolderHostSession(folder, File(root, "staging").apply { mkdirs() })
        runner = ExplorerToolRunner(HostOutput(session), File(root, "tmp").apply { mkdirs() })
    }

    @After
    fun tearDown() {
        root.deleteRecursively()
    }

    @Test
    fun convertToXlsxNamesTheResultAfterTheSourceAndNumbersIt() {
        val source = asset("sales.csv")
        val first = runner.convert(source, "sales.csv", Converter.Request(format = XlsxContract.FORMAT_XLSX, displayName = "sales.csv"), ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS)
        assertEquals(listOf("sales-converted.xlsx"), first.published.map { it.name })
        assertEquals(File(folder, "sales-converted.xlsx").absolutePath, first.published.single().path)
        File(folder, "sales-converted.xlsx").inputStream().use { XSSFWorkbook(it) }.use { workbook ->
            val sheet = workbook.getSheetAt(0)
            assertEquals("Item", sheet.getRow(0).getCell(0).stringCellValue)
            assertEquals(12.0, sheet.getRow(1).getCell(1).numericCellValue, 0.0)
        }
        // The taken name is refused and the next number is reserved, as the script API names it.
        // zh-CN: 已占用的名称被拒绝, 预留下一个编号, 与脚本 API 的命名方式一致.
        val second = runner.convert(source, "sales.csv", Converter.Request(format = XlsxContract.FORMAT_XLSX, displayName = "sales.csv"), ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS)
        assertEquals(listOf("sales-converted-2.xlsx"), second.published.map { it.name })
        assertEquals(1, session.refused)
        assertEquals(setOf("sales-converted.xlsx", "sales-converted-2.xlsx"), names())
        assertStagingEmpty()
    }

    @Test
    fun convertToCsvTakesTheChosenSheetAndRecodeKeepsTheText() {
        val workbook = asset("multi-sheet.xlsx")
        val expected = workbook.inputStream().use { XSSFWorkbook(it) }.use { DataFormatter().formatCellValue(it.getSheetAt(1).getRow(0).getCell(0)) }
        val csv = runner.convert(
            workbook, "multi-sheet.xlsx",
            Converter.Request(format = XlsxContract.FORMAT_CSV, displayName = "multi-sheet.xlsx", sheet = SheetSelector.Index(2), encoding = "UTF-8", bom = false),
            ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS,
        )
        assertEquals(listOf("multi-sheet-converted.csv"), csv.published.map { it.name })
        assertTrue(File(folder, "multi-sheet-converted.csv").readText().startsWith(expected))

        val source = asset("sales.csv")
        val recoded = runner.convert(
            source, "sales.csv",
            Converter.Request(format = XlsxContract.FORMAT_CSV, sourceFormat = XlsxContract.FORMAT_CSV, displayName = "sales.csv", sourceEncoding = "UTF-8", encoding = "GB18030", bom = false),
            ExplorerToolRunner.recodeOperation("GB18030"), op(), NO_PROGRESS,
        )
        assertEquals(listOf("sales-gb18030.csv"), recoded.published.map { it.name })
        assertEquals(lines(source.readText(Charsets.UTF_8)), lines(File(folder, "sales-gb18030.csv").readText(Charset.forName("GB18030"))))
        assertStagingEmpty()
    }

    @Test
    fun mergeWritesOneFileAndAnEncryptedResultNeedsItsPassword() {
        val merged = runner.merge(
            listOf(Merger.Input(asset("minimal.xlsx"), "minimal.xlsx", null), Merger.Input(asset("multi-sheet.xlsx"), "multi-sheet.xlsx", null)),
            Merger.Request(format = XlsxContract.FORMAT_XLSX, mode = XlsxContract.MERGE_MODE_SHEETS, ownPassword = true, outputPassword = PASSWORD),
            op(), NO_PROGRESS,
        )
        assertEquals(listOf("minimal-merged.xlsx"), merged.published.map { it.name })
        val encrypted = File(folder, "minimal-merged.xlsx")

        // An encrypted input: refused without or with a wrong password, converted with the right one (on fresh copies,
        // since the engine decrypts in place). zh-CN: 加密输入: 没有密码或密码错误时被拒绝, 密码正确时完成转换 (在新副本上, 因为引擎原地解密).
        for ((password, code) in listOf(null to XlsxErrorCodes.PASSWORD_REQUIRED, "wrong" to XlsxErrorCodes.WRONG_PASSWORD)) {
            val failure = assertThrows(XlsxFailure::class.java) {
                runner.convert(copy(encrypted), "minimal-merged.xlsx", Converter.Request(format = XlsxContract.FORMAT_CSV, displayName = "minimal-merged.xlsx", password = password), ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS)
            }
            assertEquals(code, failure.code)
        }
        assertEquals(setOf("minimal-merged.xlsx"), names())
        val csv = runner.convert(
            copy(encrypted), "minimal-merged.xlsx",
            Converter.Request(format = XlsxContract.FORMAT_CSV, displayName = "minimal-merged.xlsx", sheet = SheetSelector.Index(1), password = PASSWORD),
            ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS,
        )
        assertEquals(listOf("minimal-merged-converted.csv"), csv.published.map { it.name })

        // Rows mode appends the rows of both files under one header. zh-CN: 行模式把两个文件的行追加到同一个表头下.
        val rows = runner.merge(
            listOf(Merger.Input(asset("sales.csv"), "sales.csv", null), Merger.Input(asset("sales.tsv"), "sales.tsv", null)),
            Merger.Request(format = XlsxContract.FORMAT_CSV, mode = XlsxContract.MERGE_MODE_ROWS, header = true),
            op(), NO_PROGRESS,
        )
        assertEquals(listOf("sales-merged.csv"), rows.published.map { it.name })
        val text = lines(File(folder, "sales-merged.csv").readText())
        assertEquals(1 + 2 * (lines(asset("sales.csv").readText()).size - 1), text.size)
        assertStagingEmpty()
    }

    @Test
    fun splitPublishesTheSheetsTogetherOrInAFolder() {
        val progress = Progress()
        val single = runner.splitSheets(asset("minimal.xlsx"), "minimal.xlsx", null, op(), progress)
        assertEquals(1, single.files)
        assertEquals(0, session.batches)

        val batch = runner.splitSheets(asset("multi-sheet.xlsx"), "multi-sheet.xlsx", null, op(), progress)
        assertEquals(3, batch.files)
        assertEquals(3, batch.published.size)
        assertEquals(1, session.batches)
        assertTrue(batch.published.all { it.name.startsWith("multi-sheet") && it.name.endsWith(".xlsx") && File(folder, it.name).isFile })
        assertTrue(progress.total > 0 && progress.done == progress.total)

        val sheets = ExplorerActionProtocol.MAX_OUTPUT_BATCH_ENTRIES + 1
        val wide = File(root, "wide.xlsx")
        XSSFWorkbook().use { workbook ->
            repeat(sheets) { index -> workbook.createSheet("S${index + 1}").createRow(0).createCell(0).setCellValue(index + 1.0) }
            wide.outputStream().use(workbook::write)
        }
        val many = runner.splitSheets(wide, "wide.xlsx", null, op(), NO_PROGRESS)
        assertEquals("wide-sheets", many.folder?.name)
        assertEquals(sheets, many.files)
        assertEquals(sheets, File(folder, "wide-sheets").list().orEmpty().count { it.endsWith(".xlsx") })
        assertEquals(1, session.batches)
        assertStagingEmpty()
    }

    @Test
    fun odsIsWrittenAndReadByEveryWorkbookTool() {
        val workbook = asset("multi-sheet.xlsx")
        val expected = workbook.inputStream().use { XSSFWorkbook(it) }.use { DataFormatter().formatCellValue(it.getSheetAt(1).getRow(0).getCell(0)) }
        val converted = runner.convert(
            workbook, "multi-sheet.xlsx", Converter.Request(format = XlsxContract.FORMAT_ODS, displayName = "multi-sheet.xlsx"),
            ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS,
        )
        assertEquals(listOf("multi-sheet-converted.ods"), converted.published.map { it.name })
        val ods = File(folder, "multi-sheet-converted.ods")
        val name = ods.name
        assertEquals("PK", String(ods.readBytes().copyOf(2), Charsets.US_ASCII))

        // The ods goes back to xlsx and csv, splits into ods files and merges with an xlsx (roadmap P12.3).
        // zh-CN: ods 可再转回 xlsx 与 csv, 拆分为 ods 文件, 并与 xlsx 合并 (路线图 P12.3).
        val xlsx = runner.convert(copy(ods), name, Converter.Request(format = XlsxContract.FORMAT_XLSX, displayName = name), ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS)
        assertEquals(listOf("multi-sheet-converted-converted.xlsx"), xlsx.published.map { it.name })
        File(folder, "multi-sheet-converted-converted.xlsx").inputStream().use { XSSFWorkbook(it) }.use { book ->
            assertEquals(3, book.numberOfSheets)
            assertEquals(expected, DataFormatter().formatCellValue(book.getSheetAt(1).getRow(0).getCell(0)))
        }
        val csv = runner.convert(
            copy(ods), name,
            Converter.Request(format = XlsxContract.FORMAT_CSV, displayName = name, sheet = SheetSelector.Index(2), encoding = "UTF-8", bom = false),
            ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS,
        )
        assertEquals(listOf("multi-sheet-converted-converted.csv"), csv.published.map { it.name })
        assertTrue(File(folder, "multi-sheet-converted-converted.csv").readText().startsWith(expected))
        val split = runner.splitSheets(copy(ods), name, null, op(), NO_PROGRESS)
        assertEquals(3, split.files)
        assertTrue(split.published.all { it.name.endsWith(".ods") && File(folder, it.name).isFile })
        val merged = runner.merge(
            listOf(Merger.Input(copy(ods), name, null), Merger.Input(asset("minimal.xlsx"), "minimal.xlsx", null)),
            Merger.Request(format = XlsxContract.FORMAT_ODS, mode = XlsxContract.MERGE_MODE_SHEETS, ownPassword = true, outputPassword = PASSWORD),
            op(), NO_PROGRESS,
        )
        assertEquals(listOf("multi-sheet-converted-merged.ods"), merged.published.map { it.name })
        val encrypted = File(folder, "multi-sheet-converted-merged.ods")
        val failure = assertThrows(XlsxFailure::class.java) {
            runner.convert(copy(encrypted), encrypted.name, Converter.Request(format = XlsxContract.FORMAT_XLSX, displayName = encrypted.name), ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS)
        }
        assertEquals(XlsxErrorCodes.PASSWORD_REQUIRED, failure.code)
        val opened = runner.convert(
            copy(encrypted), encrypted.name, Converter.Request(format = XlsxContract.FORMAT_XLSX, displayName = encrypted.name, password = PASSWORD),
            ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS,
        )
        // The password carries over to the converted workbook. zh-CN: 密码沿用到转换后的工作簿.
        WorkbookFactory.create(File(opened.published.single().path), PASSWORD, true).use { assertEquals(4, it.numberOfSheets) }
        assertStagingEmpty()
    }

    @Test
    fun toImageDrawsOneImageOrPagesOrAScaledDownImage() {
        // A small sheet is one image named after the source. zh-CN: 小 sheet 为一张以源文件命名的图片.
        val progress = Progress()
        val small = runner.toImage(asset("multi-sheet.xlsx"), "multi-sheet.xlsx", ExplorerToolRunner.ImageRequest(2, null, null), op(), progress)
        assertEquals(listOf("multi-sheet-image.png"), small.published.map { it.name })
        assertTrue(small.warnings.toString(), small.warnings.isEmpty())
        val bounds = bounds(File(folder, "multi-sheet-image.png"))
        assertTrue("${bounds.first} x ${bounds.second}", bounds.first > 0 && bounds.second > 0)
        assertTrue(progress.total > 0 && progress.done == progress.total)
        val csv = runner.toImage(asset("sales.csv"), "sales.csv", ExplorerToolRunner.ImageRequest(null, null, "UTF-8"), op(), NO_PROGRESS)
        assertEquals(listOf("sales-image.png"), csv.published.map { it.name })

        // A tall sheet is cut into pages published together, every page within the side limit.
        // zh-CN: 很高的 sheet 切成若干页一起发布, 每页都在边长上限内.
        val tall = sheet("tall.xlsx", rows = 1200, columns = 3)
        val batches = session.batches
        val pagesProgress = Progress()
        val paged = runner.toImage(tall, "tall.xlsx", ExplorerToolRunner.ImageRequest(1, null, null), op(), pagesProgress)
        assertTrue("${paged.files} pages", paged.files >= 2)
        assertEquals((1..paged.files).map { "tall-image-$it.png" }, paged.published.map { it.name })
        assertEquals(batches + 1, session.batches)
        paged.published.forEach { assertTrue(it.name, bounds(File(folder, it.name)).second <= XlsxContract.MAX_RENDER_SIDE) }
        assertEquals(1200L, pagesProgress.total)
        assertEquals(pagesProgress.total, pagesProgress.done)

        // A sheet too wide for the side limit at the asked scale is drawn at the largest scale that fits, with a warning.
        // zh-CN: 按所请求比例宽度超出边长上限的 sheet 以可容纳的最大比例绘制, 并给出警告.
        val wide = sheet("wide-columns.xlsx", rows = 3, columns = 220)
        val scaled = runner.toImage(wide, "wide-columns.xlsx", ExplorerToolRunner.ImageRequest(1, null, null), op(), NO_PROGRESS)
        assertEquals(listOf("wide-columns-image.png"), scaled.published.map { it.name })
        assertTrue(scaled.warnings.toString(), scaled.warnings.any { it.startsWith(ExplorerToolRunner.SCALED_DOWN + ": ") })
        assertTrue(bounds(File(folder, "wide-columns-image.png")).first <= XlsxContract.MAX_RENDER_SIDE)

        // A wrong sheet fails and leaves nothing. zh-CN: sheet 不存在时失败, 不留下任何内容.
        val before = names()
        val missing = assertThrows(XlsxFailure::class.java) {
            runner.toImage(asset("minimal.xlsx"), "minimal.xlsx", ExplorerToolRunner.ImageRequest(9, null, null), op(), NO_PROGRESS)
        }
        assertEquals(XlsxErrorCodes.SHEET_NOT_FOUND, missing.code)
        assertEquals(before, names())
        assertStagingEmpty()
    }

    @Test
    fun toImagePutsMorePagesThanABatchHoldsInAFolder() {
        val source = File(root, "pages.xlsx")
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("S1")
            // 22000 rows of 409 points (the tallest a row can be) at scale 0.25 make 130 - 190 narrow pages, more than a
            // batch holds and fewer than MAX_RENDER_PAGES. zh-CN: 22000 行 409 磅 (行高上限) 在比例 0.25 时为 130 - 190 个窄页,
            // 多于一批能容纳的数量, 少于 MAX_RENDER_PAGES.
            repeat(22000) { index -> sheet.createRow(index).apply { heightInPoints = 409f }.createCell(0).setCellValue(index + 1.0) }
            source.outputStream().use(workbook::write)
        }
        val request = ExplorerToolRunner.ImageRequest(1, null, null, scale = XlsxContract.MIN_RENDER_SCALE)
        val outcome = runner.toImage(source, "pages.xlsx", request, op(), NO_PROGRESS)
        assertEquals("pages-images", outcome.folder?.name)
        assertTrue("${outcome.files} pages", outcome.files > ExplorerActionProtocol.MAX_OUTPUT_BATCH_ENTRIES)
        assertEquals(outcome.files, File(folder, "pages-images").list().orEmpty().count { it.endsWith(".png") })
        assertStagingEmpty()
    }

    @Test
    fun aCancelledOrRefusedRunLeavesNothingInTheFolder() {
        val cancelled = op().apply { cancel() }
        val failure = assertThrows(XlsxFailure::class.java) {
            runner.convert(asset("sales.csv"), "sales.csv", Converter.Request(format = XlsxContract.FORMAT_XLSX), ExplorerToolRunner.CONVERT_OPERATION, cancelled, NO_PROGRESS)
        }
        assertEquals(XlsxErrorCodes.CANCELLED, failure.code)
        assertThrows(XlsxFailure::class.java) { runner.splitSheets(asset("multi-sheet.xlsx"), "multi-sheet.xlsx", null, cancelled, NO_PROGRESS) }

        session.refuseCommits = true
        val refused = assertThrows(OutputFailure::class.java) {
            runner.convert(asset("sales.csv"), "sales.csv", Converter.Request(format = XlsxContract.FORMAT_XLSX), ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS)
        }
        assertEquals(FolderHostSession.FULL, refused.message)
        assertEquals(FolderHostSession.FULL, ToolFailure.of(refused).details)
        assertTrue(session.aborted >= 2)
        assertEquals(emptySet<String>(), names())
        assertStagingEmpty()
    }

    @Test
    fun withoutAllFilesAccessEveryFileResultIsCopiedBeforeItIsPublished() {
        // Without copies (all files access) nothing is copied. zh-CN: 没有副本 (有所有文件访问权限) 时不复制任何内容.
        val direct = runner.convert(asset("sales.csv"), "sales.csv", Converter.Request(format = XlsxContract.FORMAT_XLSX), ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS)
        assertNull(direct.published.single().copy)
        assertEquals(0, session.pendingReads)

        val copies = ResultCopies(File(root, "copies"))
        val copying = ExplorerToolRunner(HostOutput(session), File(root, "tmp"), copies)
        val converted = copying.convert(asset("sales.csv"), "sales.csv", Converter.Request(format = XlsxContract.FORMAT_XLSX), ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS)
        val result = converted.published.single()
        assertEquals("sales-converted-2.xlsx", result.name)
        assertCopyOf(File(result.path), result.copy, copies)
        assertEquals(1, session.pendingReads)

        val merged = copying.merge(
            listOf(Merger.Input(asset("sales.csv"), "sales.csv", null), Merger.Input(asset("sales.tsv"), "sales.tsv", null)),
            Merger.Request(format = XlsxContract.FORMAT_CSV, mode = XlsxContract.MERGE_MODE_ROWS, header = true),
            op(), NO_PROGRESS,
        ).published.single()
        assertCopyOf(File(merged.path), merged.copy, copies)

        // The sheets of one batch are copied while they are verified. zh-CN: 同一批的 sheet 在核对时复制.
        val batch = copying.splitSheets(asset("multi-sheet.xlsx"), "multi-sheet.xlsx", null, op(), NO_PROGRESS)
        assertEquals(3, batch.published.size)
        batch.published.forEach { assertCopyOf(File(it.path), it.copy, copies) }
        assertEquals(3, batch.published.mapNotNull { it.copy?.parentFile }.toSet().size)

        // A folder of sheets is not copied (the file manager opens it). zh-CN: sheet 文件夹不复制 (由文件管理器打开).
        val wide = File(root, "wide.xlsx")
        XSSFWorkbook().use { workbook ->
            repeat(ExplorerActionProtocol.MAX_OUTPUT_BATCH_ENTRIES + 1) { index -> workbook.createSheet("S${index + 1}").createRow(0).createCell(0).setCellValue(index + 1.0) }
            wide.outputStream().use(workbook::write)
        }
        val reads = session.pendingReads
        val folderOutcome = copying.splitSheets(wide, "wide.xlsx", null, op(), NO_PROGRESS)
        assertTrue(folderOutcome.published.isEmpty())
        assertEquals(reads, session.pendingReads)

        // A host that will not give the file back still gets it published, only without a copy (no "Open").
        // zh-CN: 宿主不交回文件时结果照常发布, 只是没有副本 (不显示 "打开").
        session.refusePendingReads = true
        val unread = copying.convert(asset("sales.csv"), "sales.csv", Converter.Request(format = XlsxContract.FORMAT_CSV), ExplorerToolRunner.CONVERT_OPERATION, op(), NO_PROGRESS)
        assertNull(unread.published.single().copy)
        assertTrue(File(unread.published.single().path).isFile)
        assertStagingEmpty()

        // A failed run drops its copies (the tool screen calls discard). zh-CN: 失败的执行丢弃其副本 (由工具界面调用 discard).
        copies.discard()
        assertFalse(copies.dir.exists())
        assertTrue(File(result.path).isFile)
    }

    private fun assertCopyOf(published: File, copy: File?, copies: ResultCopies) {
        assertNotNull("${published.name} has a copy", copy)
        assertTrue(copy!!.path.startsWith(copies.dir.path + File.separator))
        assertEquals(published.name, copy.name)
        assertArrayEquals(published.readBytes(), copy.readBytes())
    }

    private fun op() = Op(++ops, "explorer-test", this)

    private fun names(): Set<String> = folder.list().orEmpty().toSet()

    private fun assertStagingEmpty() = assertEquals(emptyList<String>(), session.staging.list().orEmpty().toList())

    private fun lines(text: String): List<String> = text.removePrefix(BOM).split('\n').map { it.trimEnd('\r') }.filter { it.isNotEmpty() }

    private fun asset(name: String): File = File(root, "in/${ops + 1}-$name").also { file ->
        file.parentFile?.mkdirs()
        testContext.assets.open(name).use { input -> file.outputStream().use(input::copyTo) }
    }

    private fun sheet(name: String, rows: Int, columns: Int): File = File(root, name).also { file ->
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("S1")
            repeat(rows) { r -> sheet.createRow(r).let { row -> repeat(columns) { c -> row.createCell(c).setCellValue(r * 1000.0 + c) } } }
            file.outputStream().use(workbook::write)
        }
    }

    private fun bounds(file: File): Pair<Int, Int> {
        val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(file.path, options)
        return options.outWidth to options.outHeight
    }

    private fun copy(file: File): File = File(root, "in/copy-${System.nanoTime()}-${file.name}").also { file.copyTo(it) }

    private class Progress : RowProgress {

        var total = -1L

        var done = 0L

        override fun rows(done: Long) {
            this.done = done
        }

        override fun total(rows: Long) {
            total = rows
        }

    }

    private companion object {

        const val PASSWORD = "tally-p3"

        const val BOM = "\uFEFF"

        val NO_PROGRESS = RowProgress { }

    }

}

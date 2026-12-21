package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.CsvFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.WorkbookSnapshot
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.nio.charset.Charset

/**
 * The toolbox runner of roadmap P4.2 on the JVM: result names next to each other in the output folder (appendix D
 * Q2 (a)) without replacing a file, the split folder, the rows a deduplication removes, and that a failure or a
 * cancellation leaves neither a result, a temporary file nor the copies of the inputs behind.
 * zh-CN: 路线图 P4.2 工具箱执行器的 JVM 测试: 结果在输出目录中按附录 D Q2 (a) 命名且不覆盖已有文件, 拆分文件夹, 去重删除的行数,
 * 以及失败或取消时不留下结果, 临时文件与输入副本.
 */
class ToolRunnerTest {

    @get:Rule
    val temp = TemporaryFolder()

    private val inputs: File get() = temp.root.resolve("inputs").apply { mkdirs() }

    private val output: File get() = temp.root.resolve("output")

    private val work: File get() = temp.root.resolve("work")

    private val runner: ToolRunner get() = ToolRunner({ source -> File(source.location).inputStream() }, work)

    private fun source(name: String, text: String, charset: Charset = Charsets.UTF_8): ToolSource {
        val file = File(inputs, name).apply { writeBytes(text.toByteArray(charset)) }
        return ToolSource(file.absolutePath, name)
    }

    private fun op(): Op = Op(1, "test", null)

    private fun csv(vararg rows: String): String = rows.joinToString("") { it + CsvFixtures.CRLF }

    /** The records of a text result without its BOM. zh-CN: 去掉 BOM 后的文本结果记录. */
    private fun lines(file: File, charset: Charset = Charsets.UTF_8): List<String> =
        file.readBytes().toString(charset).removePrefix(BOM).split(CsvFixtures.CRLF).dropLastWhile(String::isEmpty)

    private fun names(folder: File): List<String> = folder.list().orEmpty().sorted()

    private fun assertNothingLeft() {
        assertEquals("the output folder is empty", emptyList<String>(), names(output))
        assertFalse("the copies of the inputs are removed", work.exists())
    }

    @Test
    fun convertIsNamedAfterTheSourceAndNeverReplacesAFile() {
        val data = source("data.csv", csv("Item,Qty", "Apple,3", "Pear,5"))
        val options = ToolOptions.Convert(XlsxContract.FORMAT_XLSX)
        val first = runner.run(ToolKind.CONVERT, listOf(data), options, output, op(), RowProgress { })
        val second = runner.run(ToolKind.CONVERT, listOf(data), options, output, op(), RowProgress { })
        assertEquals(listOf("data-converted.xlsx"), first.files.map(File::getName))
        assertEquals(listOf("data-converted-2.xlsx"), second.files.map(File::getName))
        assertNull(first.folder)
        assertEquals(first.files.single().absolutePath, first.displayPath)
        assertEquals(listOf("data-converted-2.xlsx", "data-converted.xlsx"), names(output))
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, first.files.single().readBytes()).use { workbook ->
            val rows = WorkbookSnapshot.of(workbook).single().second
            assertEquals(3, rows.size)
            assertEquals(listOf("s:Item", "s:Qty"), rows[0])
        }
        assertFalse(work.exists())
    }

    @Test
    fun recodeKeepsTsvAndNamesTheResultAfterTheEncoding() {
        val text = csv("名称\t数量", "苹果\t3")
        val list = source("list.tsv", text)
        val result = runner.run(ToolKind.RECODE, listOf(list), ToolOptions.Recode("GB18030", sourceEncoding = "UTF-8", bom = false), output, op(), RowProgress { })
        val file = result.files.single()
        assertEquals("list-gb18030.tsv", file.name)
        assertTrue(file.readBytes().contentEquals(text.toByteArray(Charset.forName("GB18030"))))
        assertEquals("a csv source stays csv", XlsxContract.FORMAT_CSV, ToolRunner.recodeFormat("data.txt"))
    }

    @Test
    fun mergeByRowsWritesOneFileNamedAfterTheFirstInput() {
        val a = source("a.csv", csv("Name,Qty", "x,1"))
        val b = source("b.csv", csv("Qty,Name", "2,y"))
        val options = ToolOptions.Merge(XlsxContract.MERGE_MODE_ROWS, XlsxContract.FORMAT_CSV, header = true)
        val result = runner.run(ToolKind.MERGE, listOf(a, b), options, output, op(), RowProgress { })
        val file = result.files.single()
        assertEquals("a-merged.csv", file.name)
        assertEquals(listOf("Name,Qty", "x,1", "y,2"), lines(file))
    }

    @Test
    fun splitWritesThePartsIntoANewFolderAndCountsTheProgressAcrossThem() {
        val rows = (1..10).map { "r$it,$it" }.toTypedArray()
        val data = source("data.csv", csv("Key,Value", *rows))
        var total = -1L
        val seen = ArrayList<Long>()
        val progress = object : RowProgress {
            override fun rows(done: Long) {
                seen += done
            }

            override fun total(rows: Long) {
                total = rows
            }
        }
        val options = ToolOptions.Split(XlsxContract.SPLIT_BY_ROWS, count = 4, header = true)
        val result = runner.run(ToolKind.SPLIT, listOf(data), options, output, op(), progress)
        val folder = checkNotNull(result.folder)
        assertEquals("data${ToolRunner.SPLIT_SUFFIX}", folder.name)
        assertEquals(folder.absolutePath, result.displayPath)
        assertEquals(3, result.files.size)
        assertEquals(names(folder), result.files.map(File::getName).sorted())
        result.files.forEach { assertEquals("Key,Value", lines(it).first()) }
        assertEquals(listOf(4, 4, 2), result.files.map { lines(it).size - 1 })
        assertTrue(total > 0)
        assertEquals(total, seen.last())
        assertEquals(seen.sorted(), seen)
        val again = runner.run(ToolKind.SPLIT, listOf(data), options, output, op(), RowProgress { })
        assertEquals("data${ToolRunner.SPLIT_SUFFIX}-2", checkNotNull(again.folder).name)
    }

    @Test
    fun dedupeReportsTheRemovedRowsAndThePreviewAgrees() {
        val dup = source("dup.csv", csv("K,V", "a,1", "b,2", "a,1", "a,3"))
        val all = ToolOptions.Dedupe()
        val byKey = ToolOptions.Dedupe(columns = intArrayOf(1), keep = XlsxContract.KEEP_LAST)
        assertEquals(1, runner.previewDedupe(dup, all, op()))
        assertEquals(2, runner.previewDedupe(dup, byKey, op()))
        assertFalse("a preview writes nothing", output.exists())
        val result = runner.run(ToolKind.DEDUPE, listOf(dup), byKey, output, op(), RowProgress { })
        val file = result.files.single()
        assertEquals("dup-deduped.csv", file.name)
        assertEquals(2, result.removed)
        assertEquals(listOf("K,V", "b,2", "a,3"), lines(file))
    }

    @Test
    fun aFailedConversionLeavesNothingBehind() {
        // A text file named .xlsx is read as csv by its content (roadmap D33), so the damaged file is a zip.
        // zh-CN: 名为 .xlsx 的文本文件按内容读作 csv (路线图 D33), 所以损坏文件用 zip.
        val damaged = File(inputs, "bad.xlsx").apply { writeBytes(byteArrayOf(0x50, 0x4B, 0x03, 0x04) + ByteArray(64) { 0x7F }) }
        val bad = ToolSource(damaged.absolutePath, damaged.name)
        try {
            runner.run(ToolKind.CONVERT, listOf(bad), ToolOptions.Convert(XlsxContract.FORMAT_CSV), output, op(), RowProgress { })
            fail("a damaged workbook converts")
        } catch (_: XlsxFailure) {
        }
        assertNothingLeft()
    }

    @Test
    fun aCancelledSplitRemovesItsFolder() {
        val rows = (1..10).map { "r$it,$it" }.toTypedArray()
        val data = source("data.csv", csv("Key,Value", *rows))
        val op = op()
        var calls = 0
        val cancelAfterTheFirstPart = RowProgress { if (++calls > 1) op.cancel() }
        expectFailure(XlsxErrorCodes.CANCELLED) {
            runner.run(ToolKind.SPLIT, listOf(data), ToolOptions.Split(XlsxContract.SPLIT_BY_ROWS, count = 4), output, op, cancelAfterTheFirstPart)
        }
        assertNothingLeft()
    }

    @Test
    fun anInputThatCannotBeReadLeavesNothingBehind() {
        val missing = ToolSource(File(inputs, "missing.csv").absolutePath, "missing.csv")
        try {
            runner.run(ToolKind.DEDUPE, listOf(missing), ToolOptions.Dedupe(), output, op(), RowProgress { })
            fail("a missing input is read")
        } catch (_: java.io.IOException) {
        }
        assertNothingLeft()
    }

    /**
     * The template fill wizard (roadmap P12.2, D379): the template filled with the JSON data file is written next to the
     * other results as `<stem>-filled.<format>`, in the template's format unless another is chosen; a missing value under
     * the `error` policy fails and leaves nothing.
     * zh-CN: 模板填充向导 (路线图 P12.2, D379): 用 JSON 数据文件填充的模板以 `<stem>-filled.<格式>` 写在输出目录中, 未另选格式时沿用模板格式;
     * `error` 策略下缺值时失败且不留下任何内容.
     */
    @Test
    fun fillWritesTheTemplateFilledWithTheDataFile() {
        val template = File(inputs, "invoice.xlsx")
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Sheet1")
            sheet.createRow(0).createCell(0).setCellValue("Invoice {{no}}")
            sheet.createRow(1).createCell(0).setCellValue("{{customer}}")
            template.outputStream().use(workbook::write)
        }
        val templateSource = ToolSource(template.absolutePath, template.name)
        val data = source("data.json", """{"no": "A-7", "customer": "Ada"}""")
        var total = -1L
        val result = runner.run(
            ToolKind.FILL, listOf(templateSource, data), ToolOptions.Fill(), output, op(),
            object : RowProgress {
                override fun rows(done: Long) = Unit

                override fun total(rows: Long) {
                    total = rows
                }
            },
        )
        assertEquals("invoice-filled.xlsx", result.files.single().name)
        assertEquals("one sheet is filled", 1L, total)
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, result.files.single().readBytes()).use { workbook ->
            val rows = WorkbookSnapshot.of(workbook).single().second
            assertEquals(listOf("s:Invoice A-7"), rows[0])
            assertEquals(listOf("s:Ada"), rows[1])
        }
        val ods = runner.run(ToolKind.FILL, listOf(templateSource, data), ToolOptions.Fill(format = XlsxContract.FORMAT_ODS), output, op(), RowProgress { })
        assertEquals("invoice-filled.ods", ods.files.single().name)
        val partial = source("partial.json", """{"no": "A-8"}""")
        val blank = runner.run(ToolKind.FILL, listOf(templateSource, partial), ToolOptions.Fill(), output, op(), RowProgress { })
        assertTrue(blank.warnings.toString(), blank.warnings.any { it.contains("customer") })
        val before = names(output)
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) {
            runner.run(ToolKind.FILL, listOf(templateSource, partial), ToolOptions.Fill(missing = XlsxContract.MISSING_ERROR), output, op(), RowProgress { })
        }
        assertEquals("a failed fill leaves nothing", before, names(output))
        assertFalse(work.exists())
    }

    private companion object {

        val BOM = 0xFEFF.toChar().toString()

    }

}

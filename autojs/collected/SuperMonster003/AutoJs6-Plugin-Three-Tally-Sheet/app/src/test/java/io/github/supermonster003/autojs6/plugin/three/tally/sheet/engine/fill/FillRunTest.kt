package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.set
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsImporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.WorkbookSnapshot
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.XlsxFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.InputStream
import java.util.zip.CRC32
import java.util.zip.Deflater
import java.util.zip.DeflaterOutputStream

/**
 * The `fill` run operation (roadmap P9.4, D253, D260): the options checked before an id, template and target formats
 * (xlsx, xlsm, xls and ods through the ODS bridge of P7.1 / P7.2, appendix D Q150 (a); csv / tsv refused), the data input channel and its limit, image inputs,
 * `outputPassword`, `evaluate`, progress and cancellation.
 * zh-CN: `fill` run 操作 (路线图 P9.4, D253, D260): 返回 id 之前检查的选项, 模板与目标格式 (xlsx, xlsm, xls, 以及经 P7.1 / P7.2 的 ODS 桥
 * 读写的 ods, 附录 D Q150 (a); 拒绝 csv / tsv), 数据输入通道及其上限, 图片输入, `outputPassword`, `evaluate`, 进度与取消.
 */
class FillRunTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private val tempDir: File get() = temp.root.resolve("work").apply { mkdirs() }

    private fun options(vararg pairs: Pair<String, Any?>): XlsxOptions = XlsxOptions(MapValues(mapOf(*pairs)))

    private fun request(vararg pairs: Pair<String, Any?>): FillRun.Request = FillRun.Request.of(options(*pairs))

    private fun file(bytes: ByteArray, name: String): File = temp.newFolder("in-${++files}").resolve(name).apply { writeBytes(bytes) }

    /** A template in [format] whose first sheet "Sheet1" [build] fills. zh-CN: 以 [format] 保存, 由 [build] 填写首个工作表 "Sheet1" 的模板. */
    private fun template(format: String, build: (Workbook, Sheet) -> Unit): File {
        val workbook = XlsxFixtures.newWorkbook(format)
        build(workbook, workbook.createSheet("Sheet1"))
        return file(XlsxFixtures.bytes(workbook), "template.$format")
    }

    private fun invoice(@Suppress("UNUSED_PARAMETER") workbook: Workbook, sheet: Sheet) {
        set(sheet, "A1", "Invoice {{no}}")
        set(sheet, "A3", "{{#items}}{{name}}")
        set(sheet, "B3", "{{qty}}")
        set(sheet, "C3", "{{price}}{{/items}}")
        set(sheet, "D3", "=B3*C3")
        set(sheet, "D4", "=SUM(D3:D3)")
    }

    private val invoiceData = mapOf(
        "no" to "A-7",
        "items" to listOf(
            mapOf("name" to "Pen", "qty" to 2.0, "price" to 1.5),
            mapOf("name" to "Book", "qty" to 1.0, "price" to 12.0),
        ),
    )

    private class Outcome(val result: Map<String, Any?>, val bytes: ByteArray) {
        val format: String get() = result["format"] as String
        val warnings: List<String> get() = (result["warnings"] as List<*>).map { it.toString() }
        fun workbook(): Workbook = WorkbookSnapshot.open(format, bytes)
    }

    private fun run(
        template: File,
        request: FillRun.Request,
        data: () -> InputStream = { error("the data input is not read for inline data") },
        images: List<ByteArray> = emptyList(),
        op: Op? = null,
        progress: ((Long, Long) -> Unit)? = null,
    ): Outcome {
        val out = ByteArrayOutputStream()
        val result = FillRun.run(template, template.name, request, data, { k -> ByteArrayInputStream(images[k]) }, out, tempDir, op, progress)
        return Outcome(result, out.toByteArray())
    }

    private fun text(sheet: Sheet, ref: String): String? {
        val at = CellReference(ref)
        return sheet.getRow(at.row)?.getCell(at.col.toInt())?.stringCellValue
    }

    private fun number(sheet: Sheet, ref: String): Double {
        val at = CellReference(ref)
        return sheet.getRow(at.row).getCell(at.col.toInt()).numericCellValue
    }

    // Options checked before an id. zh-CN: 返回 id 之前检查的选项.

    @Test
    fun inlineDataCountsOneInputLess() {
        val inline = request(XlsxContract.KEY_DATA to """{"a":1}""", XlsxContract.KEY_IMAGES to listOf("x.png", "y.png"))
        assertEquals(3, inline.inputs)
        assertEquals(-1, inline.dataInput)
        assertEquals(1, inline.firstImageInput)
        val channel = request(XlsxContract.KEY_IMAGES to listOf("x.png"))
        assertEquals(3, channel.inputs)
        assertEquals(1, channel.dataInput)
        assertEquals(2, channel.firstImageInput)
        assertEquals(2, request().inputs)
    }

    @Test
    fun defaultsFollowTheContract() {
        val plain = request()
        assertNull(plain.format)
        assertEquals(XlsxContract.MISSING_BLANK, plain.missing)
        assertTrue(plain.evaluate)
        assertFalse(plain.ownOutputPassword)
        val set = request(XlsxContract.KEY_MISSING to XlsxContract.MISSING_KEEP, XlsxContract.KEY_EVALUATE to false, XlsxContract.KEY_DATE_FORMAT to "yyyy/MM/dd")
        assertEquals(XlsxContract.MISSING_KEEP, set.missing)
        assertFalse(set.evaluate)
        assertEquals("yyyy/MM/dd", set.dateFormat)
    }

    @Test
    fun badMissingPolicyFails() {
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { request(XlsxContract.KEY_MISSING to "skip") }
    }

    @Test
    fun csvAndTsvTargetsFailWithUnsupportedFormat() {
        for (format in listOf(XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV)) {
            expectFailure(XlsxErrorCodes.UNSUPPORTED_FORMAT) { request(XlsxContract.KEY_FORMAT to format) }
        }
    }

    @Test
    fun odsTargetIsWrittenThroughTheOdsBridge() {
        // The ODS bridge of roadmap P7.1 / P7.2 fills a workbook template into ods; ods templates are below.
        // zh-CN: 路线图 P7.1 / P7.2 的 ODS 桥让工作簿模板可以填充为 ods; ods 模板见下.
        assertEquals(XlsxContract.FORMAT_ODS, request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_ODS).format)
        for (from in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val out = run(template(from, ::invoice), FillRun.Request(XlsxContract.FORMAT_ODS, invoiceData, emptyList()))
            assertEquals(from, XlsxContract.FORMAT_ODS, out.format)
            val again = file(out.bytes, "filled.ods")
            (BookOpener.open(again, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = again.name)) as PoiBook).use { book ->
                val sheet = book.workbook.getSheet("Sheet1")
                assertEquals(from, "Invoice A-7", text(sheet, "A1"))
                assertEquals(from, "Book", text(sheet, "A4"))
                assertEquals(from, 15.0, number(sheet, "D5"), 0.0)
            }
        }
    }

    @Test
    fun inlineDataMustBeAnObject() {
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { request(XlsxContract.KEY_DATA to "[1,2]") }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { request(XlsxContract.KEY_DATA to "{\"a\":") }
    }

    @Test
    fun inlineDataAboveTheDocumentLimitFails() {
        val big = "{\"a\":\"" + "x".repeat(XlsxContract.MAX_DOCUMENT_BYTES) + "\"}"
        expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { request(XlsxContract.KEY_DATA to big) }
    }

    @Test
    fun moreThan64ImagesFailWithLimitExceeded() {
        val e = expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { request(XlsxContract.KEY_IMAGES to (0..XlsxContract.MAX_FILL_IMAGES).map { "img$it.png" }) }
        assertTrue(e.message, "${XlsxContract.MAX_FILL_IMAGES}" in e.message!!)
        // The template, the data input (no inline data) and one input per image (D260).
        // zh-CN: 模板, 数据输入 (请求不带数据) 与每张图片一个输入 (D260).
        assertEquals(XlsxContract.MAX_FILL_IMAGES + 2, request(XlsxContract.KEY_IMAGES to (1..XlsxContract.MAX_FILL_IMAGES).map { "img$it.png" }).inputs)
    }

    @Test
    fun nullImageReferenceFails() {
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { request(XlsxContract.KEY_IMAGES to listOf("a.png", null)) }
    }

    @Test
    fun outputPasswordHasThreeMeanings() {
        assertFalse(request().ownOutputPassword)
        request(XlsxContract.KEY_OUTPUT_PASSWORD to "new").let {
            assertTrue(it.ownOutputPassword)
            assertEquals("new", it.outputPassword)
        }
        for (plain in listOf(null, "")) {
            request(XlsxContract.KEY_OUTPUT_PASSWORD to plain).let {
                assertTrue(it.ownOutputPassword)
                assertNull(it.outputPassword)
            }
        }
    }

    // Formats. zh-CN: 格式.

    @Test
    fun eachWorkbookFormatFillsIntoItself() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLSM, XlsxContract.FORMAT_XLS)) {
            val out = run(template(format, ::invoice), FillRun.Request(null, invoiceData, emptyList()))
            assertEquals(format, format, out.format)
            out.workbook().use { workbook ->
                val sheet = workbook.getSheet("Sheet1")
                assertEquals(format, "Invoice A-7", text(sheet, "A1"))
                assertEquals(format, "Book", text(sheet, "A4"))
                assertEquals(format, 15.0, number(sheet, "D5"), 0.0)
            }
        }
    }

    @Test
    fun crossFormatOutputs() {
        val pairs = listOf(
            XlsxContract.FORMAT_XLSX to XlsxContract.FORMAT_XLS,
            XlsxContract.FORMAT_XLS to XlsxContract.FORMAT_XLSX,
            XlsxContract.FORMAT_XLSM to XlsxContract.FORMAT_XLSX,
        )
        for ((from, to) in pairs) {
            val out = run(template(from, ::invoice), FillRun.Request(to, invoiceData, emptyList()))
            assertEquals("$from -> $to", to, out.format)
            out.workbook().use { workbook ->
                val sheet = workbook.getSheet("Sheet1")
                assertEquals("$from -> $to", "Pen", text(sheet, "A3"))
                assertEquals("$from -> $to", 15.0, number(sheet, "D5"), 0.0)
            }
        }
        // Only a workbook opened from xlsm is saved as xlsm, as for every save (D2, D33).
        // zh-CN: 与所有保存一样, 只有从 xlsm 打开的工作簿才保存为 xlsm (D2, D33).
        for (from in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            expectFailure(XlsxErrorCodes.UNSUPPORTED) { run(template(from, ::invoice), FillRun.Request(XlsxContract.FORMAT_XLSM, invoiceData, emptyList())) }
        }
    }

    @Test
    fun xlsmTemplateKeepsItsMacros() {
        val source = file(XlsxFixtures.xlsm(), "macros.xlsm")
        val out = run(source, FillRun.Request(null, emptyMap<String, Any?>(), emptyList()))
        assertEquals(XlsxContract.FORMAT_XLSM, out.format)
        out.workbook().use { assertTrue((it as XSSFWorkbook).isMacroEnabled) }
    }

    @Test
    fun csvTemplateFailsWithUnsupportedFormat() {
        for (name in listOf("template.csv", "template.tsv")) {
            val source = file("{{name}},{{qty}}\r\n".toByteArray(), name)
            expectFailure(XlsxErrorCodes.UNSUPPORTED_FORMAT) { run(source, FillRun.Request(XlsxContract.FORMAT_XLSX, mapOf("name" to "a"), emptyList())) }
        }
    }

    /** The invoice template written as ods by the ODS bridge (roadmap P7.2). zh-CN: 由 ODS 桥 (路线图 P7.2) 写成 ods 的发票模板. */
    private fun odsInvoice(password: String? = null): File {
        val workbook = XSSFWorkbook()
        invoice(workbook, workbook.createSheet("Sheet1"))
        val out = ByteArrayOutputStream()
        workbook.use { OdsExporter.write(it, out, password, tempDir) }
        return file(out.toByteArray(), "template.ods")
    }

    /** Reads a filled ods output through the ODS bridge. zh-CN: 经 ODS 桥读取填充后的 ods 输出. */
    private fun odsBook(bytes: ByteArray, password: String? = null): PoiBook {
        val again = file(bytes, "filled.ods")
        return BookOpener.open(again, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = again.name, password = password)) as PoiBook
    }

    @Test
    fun odsTemplateFillsIntoEveryWorkbookFormat() {
        // An ods template is read into a POI workbook and filled like any other (appendix D Q150 (a)).
        // zh-CN: ods 模板读成 POI 工作簿后与其他模板一样填充 (附录 D Q150 (a)).
        for (to in listOf(null, XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val out = run(odsInvoice(), FillRun.Request(to, invoiceData, emptyList()))
            val format = to ?: XlsxContract.FORMAT_ODS
            assertEquals("ods -> $format", format, out.format)
            val check = { sheet: Sheet ->
                assertEquals("ods -> $format", "Invoice A-7", text(sheet, "A1"))
                assertEquals("ods -> $format", "Pen", text(sheet, "A3"))
                assertEquals("ods -> $format", "Book", text(sheet, "A4"))
                assertEquals("ods -> $format", "SUM(D3:D4)", sheet.getRow(4).getCell(3).cellFormula)
                assertEquals("ods -> $format", 15.0, number(sheet, "D5"), 0.0)
            }
            if (to == null) odsBook(out.bytes).use { check(it.workbook.getSheet("Sheet1")) } else out.workbook().use { check(it.getSheet("Sheet1")) }
        }
    }

    @Test
    fun odsTemplateReportsWhatItsLoadDropped() {
        // The LibreOffice fixture holds a chart and number formats the import drops: ODS_LOSSY comes first in the result.
        // zh-CN: LibreOffice 夹具含导入时丢弃的图表与数字格式: ODS_LOSSY 排在结果的最前面.
        val source = file(RepositoryFiles.path("samples/fixtures/office/lo-features.ods").toFile().readBytes(), "lo-features.ods")
        val out = run(source, FillRun.Request(XlsxContract.FORMAT_XLSX, emptyMap<String, Any?>(), emptyList()))
        assertEquals(XlsxContract.FORMAT_XLSX, out.format)
        val first = XlsxWarningCodes.decode(out.warnings.first())
        assertEquals(XlsxWarningCodes.ODS_LOSSY, first?.first)
        assertTrue(first?.second, first!!.second.contains(OdsImporter.NUMBER_FORMATS))
    }

    @Test
    fun encryptedOdsTemplateKeepsItsPassword() {
        val out = run(odsInvoice(PASSWORD), FillRun.Request(null, invoiceData, emptyList(), password = PASSWORD))
        assertEquals(XlsxContract.FORMAT_ODS, out.format)
        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { odsBook(out.bytes).close() }
        odsBook(out.bytes, PASSWORD).use { assertEquals("Invoice A-7", text(it.workbook.getSheet("Sheet1"), "A1")) }
        val plain = run(odsInvoice(PASSWORD), FillRun.Request(null, invoiceData, emptyList(), password = PASSWORD, ownOutputPassword = true))
        odsBook(plain.bytes).use { assertEquals("Book", text(it.workbook.getSheet("Sheet1"), "A4")) }
    }

    // Data channel. zh-CN: 数据通道.

    @Test
    fun dataInputFillsLikeInlineData() {
        val json = """{"no":"B-1","items":[{"name":"Cup","qty":3,"price":2}]}"""
        val out = run(template(XlsxContract.FORMAT_XLSX, ::invoice), FillRun.Request(null, null, emptyList()), data = { ByteArrayInputStream(json.toByteArray()) })
        out.workbook().use { workbook ->
            val sheet = workbook.getSheet("Sheet1")
            assertEquals("Invoice B-1", text(sheet, "A1"))
            assertEquals(6.0, number(sheet, "D3"), 0.0)
        }
    }

    @Test
    fun twoMebibytesOfDataGoThroughTheInput() {
        val json = StringBuilder("{\"no\":\"big\",\"items\":[")
        var n = 0
        while (json.length < 2 * 1024 * 1024) {
            if (n > 0) json.append(',')
            json.append("{\"name\":\"item-").append(n).append('-').append("x".repeat(180)).append("\",\"qty\":1,\"price\":").append(n % 10).append('}')
            n++
        }
        json.append("]}")
        val bytes = json.toString().toByteArray()
        assertTrue(bytes.size >= 2 * 1024 * 1024)
        val out = run(template(XlsxContract.FORMAT_XLSX, ::invoice), FillRun.Request(null, null, emptyList(), evaluate = false), data = { ByteArrayInputStream(bytes) })
        out.workbook().use { workbook ->
            val sheet = workbook.getSheet("Sheet1")
            assertEquals("item-${n - 1}-" + "x".repeat(180), text(sheet, "A${n + 2}"))
            assertEquals("SUM(D3:D${n + 2})", sheet.getRow(n + 2).getCell(3).cellFormula)
        }
    }

    @Test
    fun dataInputAbove64MiBFailsWithLimitExceeded() {
        // Whitespace keeps the parser from holding the data. zh-CN: 用空白避免解析器保存数据.
        val head = "{\"a\":".toByteArray()
        val total = XlsxContract.MAX_INPUT_DOCUMENT_BYTES.toLong() + 16
        val input = object : InputStream() {
            var position = 0L
            override fun read(): Int = if (position >= total) -1 else (if (position < head.size) head[position.toInt()].toInt() else ' '.code).also { position++ }
            override fun read(b: ByteArray, off: Int, len: Int): Int {
                if (position >= total) return -1
                val n = minOf(len.toLong(), total - position).toInt()
                for (i in 0 until n) b[off + i] = (if (position + i < head.size) head[(position + i).toInt()] else ' '.code.toByte())
                position += n
                return n
            }
        }
        expectFailure(XlsxErrorCodes.LIMIT_EXCEEDED) { FillRun.decode(input) }
    }

    @Test
    fun dataInputMustBeOneJsonObject() {
        for (json in listOf("[1,2]", "\"text\"", "{\"a\":", "{} {}", "")) {
            expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { FillRun.decode(ByteArrayInputStream(json.toByteArray())) }
        }
        assertEquals(mapOf("a" to 1.0), FillRun.decode(ByteArrayInputStream(" {\"a\": 1} ".toByteArray())))
    }

    @Test
    fun dataInputOfAnObjectInTheTemplateFails() {
        val source = template(XlsxContract.FORMAT_XLSX, ::invoice)
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) {
            run(source, FillRun.Request(null, null, emptyList()), data = { ByteArrayInputStream("[]".toByteArray()) })
        }
    }

    // Images. zh-CN: 图片.

    private fun pictures(workbook: Workbook): Int = workbook.allPictures.size

    @Test
    fun imageInputsArePlacedByReference() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val source = template(format) { _, sheet ->
                set(sheet, "A1", "{{image:logo}}")
                set(sheet, "B1", "{{name}}")
            }
            val out = run(source, FillRun.Request(null, mapOf("logo" to "logo.png", "name" to "Ann"), listOf("logo.png")), images = listOf(png(4, 2)))
            out.workbook().use { workbook ->
                assertEquals(format, 1, pictures(workbook))
                assertEquals(format, "Ann", text(workbook.getSheet("Sheet1"), "B1"))
            }
            assertTrue(format, out.warnings.none { it.startsWith(XlsxWarningCodes.TEMPLATE_IMAGE_FAILED) })
        }
    }

    @Test
    fun unmatchedOrBrokenImagesWarnAndFollowMissing() {
        val source = template(XlsxContract.FORMAT_XLSX) { _, sheet ->
            set(sheet, "A1", "{{image:logo}}")
            set(sheet, "A2", "{{image:photo}}")
        }
        val data = mapOf("logo" to "./logo.png", "photo" to "photo.png")
        val out = run(source, FillRun.Request(null, data, listOf("logo.png", "photo.png")), images = listOf(png(1, 1), "not a picture".toByteArray()))
        assertEquals(out.warnings.toString(), 2, out.warnings.count { it.startsWith(XlsxWarningCodes.TEMPLATE_IMAGE_FAILED) })
        out.workbook().use { assertEquals(0, pictures(it)) }
    }

    @Test
    fun sixtyFourImagesInOneFill() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val source = template(format) { _, sheet ->
                set(sheet, "A1", "{{#pics}}{{n}}")
                set(sheet, "B1", "{{image:p}}")
                set(sheet, "C1", "{{/pics}}")
            }
            val references = (1..XlsxContract.MAX_FILL_IMAGES).map { "pic-$it.png" }
            val data = mapOf("pics" to references.mapIndexed { k, p -> mapOf("n" to k + 1.0, "p" to p) })
            val images = references.indices.map { png(2 + it, 3) }
            val opened = HashSet<Int>()
            val out = ByteArrayOutputStream()
            val result = FillRun.run(
                source, source.name, FillRun.Request(null, data, references), { error("inline") },
                { k -> opened += k; ByteArrayInputStream(images[k]) }, out, tempDir,
            )
            assertEquals(format, references.indices.toSet(), opened)
            WorkbookSnapshot.open(format, out.toByteArray()).use { workbook ->
                assertEquals(format, XlsxContract.MAX_FILL_IMAGES, pictures(workbook))
                assertEquals(format, 64.0, number(workbook.getSheet("Sheet1"), "A64"), 0.0)
            }
            assertTrue(format, (result["warnings"] as List<*>).isEmpty())
        }
    }

    @Test
    fun anImageUsedTwiceIsReadOnce() {
        val source = template(XlsxContract.FORMAT_XLSX) { _, sheet ->
            set(sheet, "A1", "{{image:logo}}")
            set(sheet, "A2", "{{image:logo}}")
        }
        var reads = 0
        val out = ByteArrayOutputStream()
        FillRun.run(
            source, source.name, FillRun.Request(null, mapOf("logo" to "logo.png"), listOf("logo.png")), { error("inline") },
            { reads++; ByteArrayInputStream(png(3, 3)) }, out, tempDir,
        )
        assertEquals(1, reads)
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, out.toByteArray()).use { assertEquals(1, pictures(it)) }
    }

    // Passwords. zh-CN: 密码.

    private fun opens(bytes: ByteArray, format: String, password: String?): Boolean {
        val again = file(bytes, "again.$format")
        return try {
            BookOpener.open(again, BookOpener.Request(displayName = again.name, password = password)).use { true }
        } catch (e: io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure) {
            if (e.code != XlsxErrorCodes.PASSWORD_REQUIRED && e.code != XlsxErrorCodes.WRONG_PASSWORD) throw e
            false
        }
    }

    @Test
    fun encryptedTemplateKeepsItsPassword() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val source = file(XlsxFixtures.encrypted(format), "secret.$format")
            val out = run(source, FillRun.Request(null, emptyMap<String, Any?>(), emptyList(), password = XlsxFixtures.PASSWORD))
            assertFalse(format, opens(out.bytes, format, null))
            assertTrue(format, opens(out.bytes, format, XlsxFixtures.PASSWORD))
        }
    }

    @Test
    fun outputPasswordReplacesOrDropsThePassword() {
        val format = XlsxContract.FORMAT_XLSX
        val replaced = run(
            file(XlsxFixtures.encrypted(format), "secret.xlsx"),
            FillRun.Request(null, emptyMap<String, Any?>(), emptyList(), password = XlsxFixtures.PASSWORD, ownOutputPassword = true, outputPassword = "other"),
        )
        assertFalse(opens(replaced.bytes, format, XlsxFixtures.PASSWORD))
        assertTrue(opens(replaced.bytes, format, "other"))
        for (plain in listOf(request(XlsxContract.KEY_OUTPUT_PASSWORD to null), request(XlsxContract.KEY_OUTPUT_PASSWORD to ""))) {
            val request = FillRun.Request(null, emptyMap<String, Any?>(), emptyList(), password = XlsxFixtures.PASSWORD, ownOutputPassword = plain.ownOutputPassword, outputPassword = plain.outputPassword)
            val out = run(file(XlsxFixtures.encrypted(format), "secret.xlsx"), request)
            assertTrue(opens(out.bytes, format, null))
        }
    }

    @Test
    fun plainTemplateCanBeWrittenEncrypted() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val out = run(template(format, ::invoice), FillRun.Request(null, invoiceData, emptyList(), ownOutputPassword = true, outputPassword = "p9"))
            assertFalse(format, opens(out.bytes, format, null))
            assertTrue(format, opens(out.bytes, format, "p9"))
        }
    }

    @Test
    fun encryptedTemplateWithoutItsPasswordFails() {
        val source = file(XlsxFixtures.encrypted(XlsxContract.FORMAT_XLSX), "secret.xlsx")
        expectFailure(XlsxErrorCodes.PASSWORD_REQUIRED) { run(source, FillRun.Request(null, emptyMap<String, Any?>(), emptyList())) }
    }

    // Evaluation, warnings, progress and cancellation. zh-CN: 计算, 警告, 进度与取消.

    @Test
    fun evaluateFalseLeavesTheRecalculationToExcel() {
        val out = run(template(XlsxContract.FORMAT_XLSX, ::invoice), FillRun.Request(null, invoiceData, emptyList(), evaluate = false))
        out.workbook().use { assertTrue((it as XSSFWorkbook).forceFormulaRecalculation) }
        val evaluated = run(template(XlsxContract.FORMAT_XLSX, ::invoice), FillRun.Request(null, invoiceData, emptyList()))
        evaluated.workbook().use { assertEquals(15.0, number(it.getSheet("Sheet1"), "D5"), 0.0) }
    }

    @Test
    fun fillWarningsComeFirst() {
        val source = template(XlsxContract.FORMAT_XLSX) { _, sheet -> set(sheet, "A1", "{{nobody}}") }
        val out = run(source, FillRun.Request(XlsxContract.FORMAT_XLS, emptyMap<String, Any?>(), emptyList()))
        assertTrue(out.warnings.toString(), out.warnings.first().startsWith(XlsxWarningCodes.TEMPLATE_MISSING_VALUE))
        val sheets = out.result["sheets"] as List<*>
        assertEquals("Sheet1", (sheets[0] as Map<*, *>)["name"])
        assertTrue((out.result["sizeBytes"] as Number).toLong() > 0)
    }

    @Test
    fun progressCountsTheSheets() {
        val source = template(XlsxContract.FORMAT_XLSX) { workbook, sheet ->
            set(sheet, "A1", "{{a}}")
            set(workbook.createSheet("Two"), "A1", "{{b}}")
            set(workbook.createSheet("{{#people}}{{name}}"), "A1", "{{name}}")
        }
        val calls = ArrayList<Pair<Long, Long>>()
        val people = listOf(mapOf("name" to "Ann"), mapOf("name" to "Bob"))
        run(source, FillRun.Request(null, mapOf("a" to 1.0, "b" to 2.0, "people" to people), emptyList()), progress = { done, total -> calls += done to total })
        assertEquals(listOf(1L to 4L, 2L to 4L, 3L to 4L, 4L to 4L), calls)
    }

    @Test
    fun cancelledFillFails() {
        val op = Op(1, "test", null).apply { cancel() }
        expectFailure(XlsxErrorCodes.CANCELLED) { run(template(XlsxContract.FORMAT_XLSX, ::invoice), FillRun.Request(null, invoiceData, emptyList()), op = op) }
    }

    @Test
    fun cancellingDuringTheFillStops() {
        val op = Op(1, "test", null)
        val source = template(XlsxContract.FORMAT_XLSX) { workbook, sheet ->
            set(sheet, "A1", "{{a}}")
            set(workbook.createSheet("Two"), "A1", "{{b}}")
        }
        expectFailure(XlsxErrorCodes.CANCELLED) {
            run(source, FillRun.Request(null, mapOf("a" to 1.0, "b" to 2.0), emptyList()), op = op, progress = { _, _ -> op.cancel() })
        }
    }

    companion object {

        private const val PASSWORD = "fill-ods"

        /** An RGB PNG of [width] x [height] gray pixels. zh-CN: [width] x [height] 灰色像素的 RGB PNG. */
        fun png(width: Int, height: Int): ByteArray {
            val out = ByteArrayOutputStream()
            out.write(byteArrayOf(0x89.toByte(), 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A))
            fun int(value: Int) = byteArrayOf((value ushr 24).toByte(), (value ushr 16).toByte(), (value ushr 8).toByte(), value.toByte())
            fun chunk(type: String, data: ByteArray) {
                out.write(int(data.size))
                val head = type.toByteArray(Charsets.ISO_8859_1)
                out.write(head)
                out.write(data)
                val crc = CRC32().apply { update(head); update(data) }
                out.write(int(crc.value.toInt()))
            }
            chunk("IHDR", int(width) + int(height) + byteArrayOf(8, 2, 0, 0, 0))
            val raw = ByteArrayOutputStream()
            repeat(height) {
                raw.write(0)
                repeat(width * 3) { raw.write(0x80) }
            }
            val packed = ByteArrayOutputStream()
            DeflaterOutputStream(packed, Deflater()).use { it.write(raw.toByteArray()) }
            chunk("IDAT", packed.toByteArray())
            chunk("IEND", ByteArray(0))
            return out.toByteArray()
        }

    }

}

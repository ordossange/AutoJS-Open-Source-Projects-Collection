package io.github.supermonster003.autojs6.plugin.three.tally.sheet.spike

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.os.Build
import android.os.SystemClock
import android.util.Log
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.BuildConfig
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.AndroidLog4jContextFactory
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.PoiRuntime
import io.github.supermonster003.shaded.javax.xml.stream.XMLInputFactory
import io.github.supermonster003.shaded.javax.xml.stream.XMLOutputFactory
import io.github.supermonster003.shaded.javax.xml.stream.XMLStreamConstants
import org.apache.logging.log4j.LogManager
import org.apache.poi.EncryptedDocumentException
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.hssf.record.FilePassRecord
import org.apache.poi.hssf.record.crypto.Biff8EncryptionKey
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.openxml4j.opc.OPCPackage
import org.apache.poi.openxml4j.opc.PackageAccess
import org.apache.poi.openxml4j.util.ZipSecureFile
import org.apache.poi.poifs.crypt.CipherAlgorithm
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.crypt.EncryptionMode
import org.apache.poi.poifs.crypt.HashAlgorithm
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.DataFormatter
import org.apache.poi.ss.usermodel.DataValidationConstraint
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.IndexedColors
import org.apache.poi.ss.usermodel.PatternFormatting
import org.apache.poi.ss.usermodel.TableStyleType
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.usermodel.WorkbookFactory
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.ss.util.CellRangeAddressList
import org.apache.poi.util.XMLHelper
import org.apache.poi.xssf.eventusermodel.ReadOnlySharedStringsTable
import org.apache.poi.xssf.eventusermodel.XSSFReader
import org.apache.poi.xssf.eventusermodel.XSSFSheetXMLHandler
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFBuiltinTableStyle
import org.apache.poi.xssf.usermodel.XSSFCellStyle
import org.apache.poi.xssf.usermodel.XSSFComment
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.xmlbeans.XmlObject
import org.xml.sax.InputSource
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.StringReader
import java.io.StringWriter
import java.nio.file.Files
import java.time.LocalDate
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
import javax.crypto.Cipher
import kotlin.math.abs

/**
 * The spike checklist of roadmap P0.1. Every item logs `TALLY_SPIKE|<name>|<PASS / FAIL / INFO>|<ms>|<detail>`; INFO items
 * record facts for later items without counting as a failure. The last line is `TALLY_SPIKE|DONE|pass=<n>|fail=<n>|...`.
 * When [only] is not null, just the items it names run.
 * zh-CN: 路线图 P0.1 的 spike 清单. 每项输出 `TALLY_SPIKE|<名称>|<PASS / FAIL / INFO>|<毫秒>|<详情>`; INFO 项只记录供后续条目参考的
 * 事实, 不计为失败. 最后一行为 `TALLY_SPIKE|DONE|pass=<n>|fail=<n>|...`. [only] 不为 null 时只运行其中列出的条目.
 */
internal class PoiSpike(private val context: Context, private val only: Set<String>? = null) {

    private val dir = File(context.cacheDir, "spike").apply {
        deleteRecursively()
        mkdirs()
    }
    private val png: ByteArray by lazy { createPng() }
    private var passed = 0
    private var failed = 0

    fun runAll(): String {
        Log.i(TAG, "TALLY_SPIKE|START|api=${Build.VERSION.SDK_INT}|buildType=${BuildConfig.BUILD_TYPE}")
        item("log4j", ::log4j)
        item("coldOpen", ::coldOpen)
        item("stax", ::stax)
        item("xssfFull") { features(XSSFWorkbook(), "features.xlsx") }
        item("hssfFull") { features(HSSFWorkbook(), "features.xls") }
        item("evaluateAll", ::evaluateAll)
        item("sxssf100k", ::sxssf)
        item("sax100k", ::sax)
        item("agile", ::agile)
        item("xlsRc4", ::xlsRc4)
        item("pluginCrypto") { PluginCryptoSpike(dir).run() }
        item("pluginOds") { PluginOdsSpike(context, dir).run() }
        item("zipSecure", ::zipSecure)
        item("liteSchema", ::liteSchema)
        info("awtProbe", ::awtProbe)
        // Roadmap P6.2: SODS through libs/sods-shaded-<version>.jar. zh-CN: 路线图 P6.2: 经 libs/sods-shaded-<版本>.jar 使用 SODS.
        val sods by lazy { SodsSpike(context, dir) { png } }
        item("sodsReadLo") { sods.read("office/lo-features.ods") }
        item("sodsReadExcel") { sods.read("office/excel-features.ods") }
        item("sodsWrite") { sods.write() }
        item("sodsRoundTrip") { sods.roundTrip() }
        item("sodsCrypto") { sods.crypto() }
        item("sods200k") { sods.large() }
        item("pluginOds200k") { sods.pluginLarge() }
        // Roadmap P6.3: XDDF charts. zh-CN: 路线图 P6.3: XDDF 图表.
        val charts by lazy { ChartSpike(context, dir) }
        item("chartWrite") { charts.write() }
        item("chartReadLo") { charts.read("lo-charts.xlsx") }
        item("chartReadExcel") { charts.read("excel-charts.xlsx") }
        item("chartRead3dLo") { charts.read("lo-charts-3d.xlsx") }
        item("chartRead3dExcel") { charts.read("excel-charts-3d.xlsx") }
        item("chartWriter100k") { charts.writer() }
        // Roadmap P8.1 - P8.3: the chart engine (addChart, getCharts, updateChart, removeChart, writer.addChart).
        // zh-CN: 路线图 P8.1 - P8.3: 图表引擎 (addChart, getCharts, updateChart, removeChart, writer.addChart).
        val engineCharts by lazy { ChartEngineSpike(context, dir) }
        item("chartEngineWrite") { engineCharts.write() }
        item("chartEngineChangeLo") { engineCharts.change("lo-charts.xlsx") }
        item("chartEngineChangeExcel") { engineCharts.change("excel-charts.xlsx") }
        item("chartEngineRead3dExcel") { engineCharts.read3d("excel-charts-3d.xlsx") }
        item("chartEngineRead3dLo") { engineCharts.read3d("lo-charts-3d.xlsx") }
        item("chartEngineWriter100k") { engineCharts.writer() }
        val runtime = Runtime.getRuntime()
        val summary = "pass=$passed|fail=$failed|heapMaxMB=${runtime.maxMemory() shr 20}"
        Log.i(TAG, "TALLY_SPIKE|DONE|$summary")
        dir.deleteRecursively()
        return "3-Tally Sheet POI spike done: $summary"
    }

    // ---- items ----------------------------------------------------------------------------------------------------

    private fun log4j(): String {
        val factory = LogManager.getFactory()
        check(factory is AndroidLog4jContextFactory) { "factory=${factory.javaClass.name}" }
        val logger = LogManager.getLogger("spike")
        check(!logger.isInfoEnabled && logger.isWarnEnabled) { "levels info=${logger.isInfoEnabled} warn=${logger.isWarnEnabled}" }
        logger.warn("spike warning {}", 1)
        return "factory=android levelInfo=off levelWarn=on"
    }

    private fun coldOpen(): String {
        val t0 = SystemClock.elapsedRealtime()
        val first = context.assets.open("minimal.xlsx").use { XSSFWorkbook(it) }
        val firstMs = SystemClock.elapsedRealtime() - t0
        first.use { wb ->
            val sheet = wb.getSheet("Sales")
            check(sheet.getRow(1).getCell(0).stringCellValue == "Apple") { "A2" }
            check(sheet.getRow(4).getCell(1).numericCellValue == 50.0) { "B5 cached value" }
            check(sheet.getRow(3).getCell(0).stringCellValue == "橙子") { "A4 unicode" }
        }
        val t1 = SystemClock.elapsedRealtime()
        context.assets.open("multi-sheet.xlsx").use { XSSFWorkbook(it) }.use { wb ->
            check(wb.numberOfSheets == 3) { "sheets=${wb.numberOfSheets}" }
            check(wb.getSheet("Notes").getRow(2).getCell(1).stringCellValue == "first line\nsecond line") { "multi line" }
        }
        val secondMs = SystemClock.elapsedRealtime() - t1
        return "firstOpenMs=$firstMs secondOpenMs=$secondMs"
    }

    private fun stax(): String {
        val input = XMLInputFactory.newInstance()
        val output = XMLOutputFactory.newInstance()
        check(input.javaClass.name.startsWith("com.fasterxml.aalto")) { "input=${input.javaClass.name}" }
        check(output.javaClass.name.startsWith("com.fasterxml.aalto")) { "output=${output.javaClass.name}" }
        val reader = input.createXMLStreamReader(StringReader("<a><b x='1'/><b/></a>"))
        var elements = 0
        while (reader.hasNext()) if (reader.next() == XMLStreamConstants.START_ELEMENT) elements++
        check(elements == 3) { "elements=$elements" }
        val written = StringWriter().also { sink ->
            output.createXMLStreamWriter(sink).apply {
                writeStartElement("t")
                writeCharacters("x<y")
                writeEndElement()
                flush()
            }
        }.toString()
        check(written.endsWith("<t>x&lt;y</t>")) { "written=$written" }
        // The XMLBeans reader starts on the first element itself, not on START_DOCUMENT.
        // zh-CN: XMLBeans 的读取器一开始就停在第一个元素上, 而不是 START_DOCUMENT.
        val beans = XmlObject.Factory.parse("<a><b/><c/></a>").newXMLStreamReader()
        var beanElements = if (beans.eventType == XMLStreamConstants.START_ELEMENT) 1 else 0
        while (beans.hasNext()) if (beans.next() == XMLStreamConstants.START_ELEMENT) beanElements++
        check(beanElements == 3) { "xmlbeans elements=$beanElements" }
        return "factories=aalto xmlbeansToStax=ok"
    }

    private fun features(created: Workbook, name: String): String {
        val file = File(dir, name)
        created.use { wb ->
            buildFeatures(wb)
            FileOutputStream(file).use { wb.write(it) }
        }
        return WorkbookFactory.create(file, null, true).use { verifyFeatures(it) } + " bytes=${file.length()}"
    }

    private fun evaluateAll(): String = listOf("xssf" to XSSFWorkbook(), "hssf" to HSSFWorkbook()).joinToString(" ") { (label, created) ->
        created.use { wb ->
            buildFeatures(wb)
            wb.creationHelper.createFormulaEvaluator().evaluateAll()
            val row = wb.getSheet("Calc").getRow(0)
            fun number(col: Int) = row.getCell(col).numericCellValue
            fun text(col: Int) = row.getCell(col).stringCellValue
            check(number(0) == 50.0) { "$label SUM=${number(0)}" }
            check(abs(number(1) - 50.0 / 3) < 1e-9) { "$label AVERAGE=${number(1)}" }
            check(text(2) == "big") { "$label IF=${text(2)}" }
            check(number(3) == 30.0) { "$label VLOOKUP=${number(3)}" }
            check(text(4) == "Cherry") { "$label INDEX/MATCH=${text(4)}" }
            check(text(5) == "2026-11-12") { "$label TEXT=${text(5)}" }
            check(number(6) == 144.0) { "$label SUMPRODUCT=${number(6)}" }
            check(abs(number(7) - 16.67) < 1e-9) { "$label ROUND=${number(7)}" }
            check(number(8) == 2.0) { "$label COUNTIF=${number(8)}" }
            check(text(9) == "Apple-Banana") { "$label CONCATENATE=${text(9)}" }
            check(number(10) == 2026.0) { "$label YEAR=${number(10)}" }
            "$label=11/11"
        }
    }

    private fun sxssf(): String {
        val file = File(dir, BIG_FILE)
        val tempDir = PoiRuntime.tempDirectory(context)
        val wb = SXSSFWorkbook(100)
        var tempFilesDuringWrite: Int
        try {
            val dateStyle = wb.createCellStyle().apply { dataFormat = wb.createDataFormat().getFormat("yyyy-mm-dd") }
            val sheet = wb.createSheet("Big")
            val header = sheet.createRow(0)
            listOf("n", "name", "value", "flag", "date").forEachIndexed { i, s -> header.createCell(i).setCellValue(s) }
            val base = LocalDate.of(2026, 1, 1)
            for (i in 1..ROWS) {
                val row = sheet.createRow(i)
                row.createCell(0).setCellValue(i.toDouble())
                row.createCell(1).setCellValue("item-$i")
                row.createCell(2).setCellValue(i * 0.5)
                row.createCell(3).setCellValue(i % 2 == 0)
                row.createCell(4).apply {
                    setCellValue(base.plusDays((i % 365).toLong()))
                    cellStyle = dateStyle
                }
            }
            tempFilesDuringWrite = tempDir.walk().count { it.isFile }
            FileOutputStream(file).use { wb.write(it) }
        } finally {
            wb.close()
        }
        val tempFilesAfterClose = tempDir.walk().count { it.isFile }
        check(tempFilesDuringWrite > 0) { "no temporary file under ${tempDir.path}" }
        // java.nio.file through core library desugaring on API 24 - 25. zh-CN: API 24 - 25 上经核心库脱糖的 java.nio.file.
        val size = Files.size(file.toPath())
        return "rows=$ROWS bytes=$size tempFilesDuringWrite=$tempFilesDuringWrite tempFilesAfterClose=$tempFilesAfterClose"
    }

    private fun sax(): String {
        val file = File(dir, BIG_FILE)
        check(file.isFile) { "sxssf100k output missing" }
        var rows = 0
        var lastName = ""
        var lastDate = ""
        // Baseline: inflate and tokenize the sheet XML with an empty handler, to split the read time into XML parsing
        // and the cell handler (shared strings, styles, DataFormatter).
        // zh-CN: 基线: 用空处理器解压并解析工作表 XML, 把读取耗时拆成 XML 解析与单元格处理 (共享字符串, 样式, DataFormatter) 两部分.
        val rawStart = System.nanoTime()
        OPCPackage.open(file, PackageAccess.READ).use { pkg ->
            XSSFReader(pkg).sheetsData.next().use { stream ->
                val xmlReader = XMLHelper.newXMLReader()
                xmlReader.contentHandler = org.xml.sax.helpers.DefaultHandler()
                xmlReader.parse(InputSource(stream))
            }
        }
        val rawMs = (System.nanoTime() - rawStart) / 1_000_000
        val fullStart = System.nanoTime()
        OPCPackage.open(file, PackageAccess.READ).use { pkg ->
            val reader = XSSFReader(pkg)
            val strings = ReadOnlySharedStringsTable(pkg)
            val handler = object : XSSFSheetXMLHandler.SheetContentsHandler {
                override fun startRow(rowNum: Int) {
                    rows++
                }

                override fun endRow(rowNum: Int) = Unit

                override fun cell(cellReference: String?, formattedValue: String?, comment: XSSFComment?) {
                    when (cellReference?.firstOrNull()) {
                        'B' -> lastName = formattedValue.orEmpty()
                        'E' -> lastDate = formattedValue.orEmpty()
                    }
                }
            }
            reader.sheetsData.next().use { stream ->
                val xmlReader = XMLHelper.newXMLReader()
                xmlReader.contentHandler = XSSFSheetXMLHandler(reader.stylesTable, null, strings, handler, DataFormatter(), false)
                xmlReader.parse(InputSource(stream))
            }
        }
        val fullMs = (System.nanoTime() - fullStart) / 1_000_000
        check(rows == ROWS + 1) { "rows=$rows" }
        check(lastName == "item-$ROWS") { "last name=$lastName" }
        val expectedDate = LocalDate.of(2026, 1, 1).plusDays((ROWS % 365).toLong()).toString()
        check(lastDate == expectedDate) { "last date=$lastDate expected=$expectedDate" }
        val runtime = Runtime.getRuntime()
        return "rows=$rows rawParseMs=$rawMs fullMs=$fullMs heapUsedMB=${(runtime.totalMemory() - runtime.freeMemory()) shr 20}"
    }

    private fun agile(): String = listOf(
        "agileDefault" to EncryptionInfo(EncryptionMode.agile),
        "agileAes256" to EncryptionInfo(EncryptionMode.agile, CipherAlgorithm.aes256, HashAlgorithm.sha512, -1, -1, null),
    ).joinToString(" ") { (label, info) ->
        val file = File(dir, "$label.xlsx")
        POIFSFileSystem().use { fs ->
            val encryptor = info.encryptor
            encryptor.confirmPassword(PASSWORD)
            XSSFWorkbook().use { wb ->
                wb.createSheet("Secret").createRow(0).createCell(0).setCellValue("hidden")
                encryptor.getDataStream(fs).use { wb.write(it) }
            }
            FileOutputStream(file).use { fs.writeFilesystem(it) }
        }
        WorkbookFactory.create(file, PASSWORD, true).use { wb ->
            check(wb is XSSFWorkbook) { "$label opened as ${wb.javaClass.name}" }
            check(wb.getSheetAt(0).getRow(0).getCell(0).stringCellValue == "hidden") { "$label value" }
        }
        val wrong = runCatching { WorkbookFactory.create(file, "wrong", true).close() }.exceptionOrNull()
        check(wrong is EncryptedDocumentException) { "$label wrong password gave $wrong" }
        "$label=${info.header.cipherAlgorithm}/${info.header.hashAlgorithm}"
    }

    private fun xlsRc4(): String {
        check(runCatching { Cipher.getInstance("RC4") }.isSuccess) { "no RC4 cipher" }
        val modes = listOf("cryptoApi" to null, "binaryRc4" to EncryptionMode.binaryRC4)
        return modes.joinToString(" ") { (label, mode) ->
            val file = File(dir, "$label.xls")
            HSSFWorkbook().use { wb ->
                wb.createSheet("Secret").createRow(0).createCell(0).setCellValue("hidden")
                // Without a FilePassRecord HSSF writes RC4 CryptoAPI; a binary RC4 record placed first is kept on write.
                // zh-CN: 没有 FilePassRecord 时 HSSF 写 RC4 CryptoAPI; 预先放入的二进制 RC4 记录在写出时保留.
                mode?.let { wb.internalWorkbook.workbookRecordList.add(1, FilePassRecord(it)) }
                Biff8EncryptionKey.setCurrentUserPassword(PASSWORD)
                try {
                    FileOutputStream(file).use { wb.write(it) }
                } finally {
                    Biff8EncryptionKey.setCurrentUserPassword(null)
                }
            }
            WorkbookFactory.create(file, PASSWORD, true).use { wb ->
                check(wb is HSSFWorkbook) { "$label opened as ${wb.javaClass.name}" }
                check(wb.getSheetAt(0).getRow(0).getCell(0).stringCellValue == "hidden") { "$label value" }
            }
            val wrong = runCatching { WorkbookFactory.create(file, "wrong", true).close() }.exceptionOrNull()
            check(wrong is EncryptedDocumentException) { "$label wrong password gave $wrong" }
            "$label=ok"
        }
    }

    private fun zipSecure(): String {
        val defaults = PoiRuntime.zipSecureDefaults()
        val file = File(dir, "inflated.xlsx")
        ZipOutputStream(FileOutputStream(file)).use { out ->
            ZipInputStream(context.assets.open("minimal.xlsx")).use { input ->
                generateSequence { input.nextEntry }.forEach { entry ->
                    out.putNextEntry(ZipEntry(entry.name))
                    if (entry.name == "xl/worksheets/sheet1.xml") {
                        // 3 MB of whitespace inside sheetData compresses about 1000 to 1, below the default ratio 0.01.
                        // zh-CN: sheetData 中 3 MB 空白的压缩比约 1000 比 1, 低于默认比值 0.01.
                        val sheet = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n" +
                            "<worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\"><sheetData>" +
                            "<row r=\"1\"><c r=\"A1\"><v>1</v></c></row>" + " ".repeat(3_000_000) + "</sheetData></worksheet>"
                        out.write(sheet.toByteArray())
                    } else {
                        input.copyTo(out)
                    }
                    out.closeEntry()
                }
            }
        }
        val blocked = runCatching { WorkbookFactory.create(file, null, true).close() }.exceptionOrNull()
        val message = generateSequence(blocked) { it.cause }.mapNotNull { it.message }.joinToString(" / ")
        check(blocked != null && message.contains("Zip bomb", ignoreCase = true)) { "default thresholds did not block: $blocked" }
        val ratio = ZipSecureFile.getMinInflateRatio()
        ZipSecureFile.setMinInflateRatio(0.0)
        try {
            WorkbookFactory.create(file, null, true).use { wb ->
                check(wb.getSheetAt(0).getRow(0).getCell(0).numericCellValue == 1.0) { "relaxed open value" }
            }
        } finally {
            ZipSecureFile.setMinInflateRatio(ratio)
        }
        return "defaults=${defaults.entries.joinToString(",") { "${it.key}:${it.value}" }} blockedByDefault=true openedWithRatio0=true"
    }

    /**
     * Roadmap D26: poi-ooxml-lite lacks about 60 spreadsheetml types that poi-ooxml references (R8 missing_rules.txt), among
     * them CTGradientFill, CTCellStyles and CTFilterColumn, which Excel writes into ordinary files. The user API must still
     * read and round-trip such a file; walking every element with XmlCursor.getObject() and calling the gradient accessor
     * record what instantiating those types directly does.
     * zh-CN: 路线图 D26: poi-ooxml-lite 缺少约 60 个 poi-ooxml 引用的 spreadsheetml 类型 (R8 missing_rules.txt), 其中包括 Excel
     * 会写进普通文件的 CTGradientFill, CTCellStyles 与 CTFilterColumn. 用户 API 仍须能读取并原样回写这样的文件; 用 XmlCursor.getObject()
     * 遍历全部元素并调用渐变访问器, 记录直接实例化这些类型时的表现.
     */
    private fun liteSchema(): String {
        val base = ByteArrayOutputStream().also { sink ->
            XSSFWorkbook().use { wb ->
                val sheet = wb.createSheet("Lite")
                listOf(listOf("name", "qty"), listOf("x", "1"), listOf("y", "2")).forEachIndexed { r, values ->
                    val row = sheet.createRow(r)
                    values.forEachIndexed { c, value ->
                        if (r > 0 && c == 1) row.createCell(c).setCellValue(value.toDouble()) else row.createCell(c).setCellValue(value)
                    }
                }
                sheet.setAutoFilter(CellRangeAddress.valueOf("A1:B3"))
                wb.write(sink)
            }
        }.toByteArray()
        val parts = readZip(base)
        val styles = parts.getValue("xl/styles.xml").toString(Charsets.UTF_8)
        val fills = Regex("<fills count=\"(\\d+)\"").find(styles) ?: error("styles.xml has no <fills count>")
        val gradientFillId = fills.groupValues[1].toInt()
        val xfs = Regex("<cellXfs count=\"(\\d+)\"").find(styles) ?: error("styles.xml has no <cellXfs count>")
        val gradientXf = xfs.groupValues[1].toInt()
        val gradientXfElement = "<xf numFmtId=\"0\" fontId=\"0\" fillId=\"$gradientFillId\" borderId=\"0\" xfId=\"0\" applyFill=\"true\"/>"
        parts["xl/styles.xml"] = styles.replace(fills.value, "<fills count=\"${gradientFillId + 1}\"")
            .replace("</fills>", "$GRADIENT_FILL</fills>")
            .replace(xfs.value, "<cellXfs count=\"${gradientXf + 1}\"")
            .replace("</cellXfs>", "$gradientXfElement</cellXfs>" + if ("<cellStyles" in styles) "" else CELL_STYLES)
            .also { check(it.contains("gradientFill") && it.contains("cellStyles")) { "styles.xml patch did not apply" } }
            .toByteArray(Charsets.UTF_8)
        parts["xl/worksheets/sheet1.xml"] = parts.getValue("xl/worksheets/sheet1.xml").toString(Charsets.UTF_8)
            .replace(Regex("<autoFilter ref=\"A1:B3\"\\s*/>"), FILTERED_AUTO_FILTER)
            // POI writes s="0" on every cell; the style index is replaced, not added twice.
            // zh-CN: POI 给每个单元格都写 s="0"; 这里替换样式序号, 而不是再加一个.
            .replace(Regex("<c r=\"A2\"[^>]*>")) { tag ->
                tag.value.replace(Regex(" s=\"\\d+\""), "").replace("<c r=\"A2\"", "<c r=\"A2\" s=\"$gradientXf\"")
            }
            .also { check(it.contains("filterColumn") && it.contains("s=\"$gradientXf\"")) { "sheet1.xml patch did not apply" } }
            .toByteArray(Charsets.UTF_8)
        val patched = writeZip(parts)
        lateinit var walkResult: WalkResult
        lateinit var gradientAccessor: String
        val saved = XSSFWorkbook(patched.inputStream()).use { wb ->
            val sheet = wb.getSheet("Lite")
            val formatter = DataFormatter()
            var cells = 0
            sheet.forEach { row ->
                row.forEach { cell ->
                    formatter.formatCellValue(cell)
                    val style = cell.cellStyle as XSSFCellStyle
                    style.fillForegroundColorColor
                    style.fillPattern
                    style.font.bold
                    style.borderTop
                    cells++
                }
            }
            check(cells == 6) { "cells=$cells" }
            check(sheet.ctWorksheet.autoFilter.ref == "A1:B3") { "autoFilter ref" }
            walkResult = walk(sheet.ctWorksheet).merge(walk(wb.stylesSource.ctStylesheet))
            // CTGradientFill is absent from poi-ooxml-lite, so the generated accessor can only be reached reflectively.
            // CTGradientFill 不在 poi-ooxml-lite 中, 生成的访问器只能通过反射调用.
            gradientAccessor = runCatching<Any?> {
                val ctFill = wb.stylesSource.getFillAt(gradientFillId).ctFill
                val gradient = ctFill.javaClass.getMethod("getGradientFill").invoke(ctFill)
                gradient?.javaClass?.getMethod("getDegree")?.invoke(gradient)
            }.fold({ "degree=$it" }, { t ->
                val cause = if (t is java.lang.reflect.InvocationTargetException) t.targetException else t
                cause.javaClass.simpleName
            })
            sheet.getRow(2).getCell(1).setCellValue(3.0)
            ByteArrayOutputStream().also { wb.write(it) }.toByteArray()
        }
        var preserved = 0
        ZipInputStream(saved.inputStream()).use { input ->
            generateSequence { input.nextEntry }.forEach { entry ->
                val text = input.readBytes().toString(Charsets.UTF_8)
                if (entry.name == "xl/styles.xml" && "gradientFill" in text && "cellStyles" in text) preserved++
                if (entry.name == "xl/worksheets/sheet1.xml" && "filterColumn" in text) preserved++
            }
        }
        check(preserved == 2) { "round trip dropped unknown elements: preserved=$preserved" }
        XSSFWorkbook(saved.inputStream()).use { check(it.getSheet("Lite").getRow(2).getCell(1).numericCellValue == 3.0) { "edited value" } }
        return "userApi=ok roundTrip=preserved walkedElements=${walkResult.elements} walkErrors=${walkResult.errors}" +
            (walkResult.firstError?.let { " firstWalkError=$it" } ?: "") + " gradientAccessor=$gradientAccessor"
    }

    private data class WalkResult(val elements: Int, val errors: Int, val firstError: String?) {
        fun merge(other: WalkResult) = WalkResult(elements + other.elements, errors + other.errors, firstError ?: other.firstError)
    }

    private fun walk(root: XmlObject): WalkResult {
        var elements = 0
        var errors = 0
        var firstError: String? = null
        val cursor = root.newCursor()
        try {
            while (!cursor.toNextToken().isNone) {
                if (!cursor.isStart) continue
                elements++
                runCatching { cursor.getObject()?.schemaType()?.name }.onFailure {
                    errors++
                    if (firstError == null) firstError = "${cursor.name?.localPart}:${it.javaClass.simpleName}:${it.message}"
                }
            }
        } finally {
            cursor.close()
        }
        return WalkResult(elements, errors, firstError)
    }

    private fun readZip(source: ByteArray): LinkedHashMap<String, ByteArray> = LinkedHashMap<String, ByteArray>().also { parts ->
        ZipInputStream(source.inputStream()).use { input ->
            generateSequence { input.nextEntry }.forEach { entry -> parts[entry.name] = input.readBytes() }
        }
    }

    private fun writeZip(parts: Map<String, ByteArray>): ByteArray = ByteArrayOutputStream().also { sink ->
        ZipOutputStream(sink).use { out ->
            parts.forEach { (name, bytes) ->
                out.putNextEntry(ZipEntry(name))
                out.write(bytes)
                out.closeEntry()
            }
        }
    }.toByteArray()

    private fun awtProbe(): String {
        val formatter = DataFormatter()
        val simple = formatter.formatRawCellContents(1234.5, 164, "#,##0.00")
        val conditional = runCatching { formatter.formatRawCellContents(150.0, 165, "[>=100]0.00;0.0") }
        val colored = runCatching { formatter.formatRawCellContents(-5.0, 166, "#,##0;[Red]-#,##0") }
        fun describe(result: Result<String>) = result.fold({ it }, { "${it.javaClass.simpleName}:${it.message}" })
        return "simple=$simple conditional=${describe(conditional)} colored=${describe(colored)}"
    }

    // ---- workbook content -----------------------------------------------------------------------------------------

    private fun buildFeatures(wb: Workbook) {
        val helper = wb.creationHelper
        val bold = wb.createFont().apply {
            bold = true
            fontHeightInPoints = 14.toShort()
        }
        val header = wb.createCellStyle().apply {
            setFont(bold)
            fillForegroundColor = IndexedColors.LIGHT_YELLOW.index
            fillPattern = FillPatternType.SOLID_FOREGROUND
            borderBottom = BorderStyle.THIN
            alignment = HorizontalAlignment.CENTER
            wrapText = true
        }
        val money = wb.createCellStyle().apply { dataFormat = helper.createDataFormat().getFormat("#,##0.00") }
        val date = wb.createCellStyle().apply { dataFormat = helper.createDataFormat().getFormat("yyyy-mm-dd") }

        val data = wb.createSheet("Data")
        data.createRow(0).createCell(0).apply {
            setCellValue("Sales report")
            cellStyle = header
        }
        data.addMergedRegion(CellRangeAddress(0, 0, 0, 3))
        val head = data.createRow(1)
        listOf("Item", "Qty", "Price", "Date").forEachIndexed { i, s ->
            head.createCell(i).apply {
                setCellValue(s)
                cellStyle = header
            }
        }
        listOf("Apple" to 12, "Banana" to 30, "Cherry" to 8).forEachIndexed { i, (item, qty) ->
            val row = data.createRow(2 + i)
            row.createCell(0).setCellValue(item)
            row.createCell(1).setCellValue(qty.toDouble())
            row.createCell(2).apply {
                setCellValue(1.5 * (i + 1))
                cellStyle = money
            }
            row.createCell(3).apply {
                setCellValue(LocalDate.of(2026, 11, 12 + i))
                cellStyle = date
            }
        }

        val formatting = data.sheetConditionalFormatting
        val greater = formatting.createConditionalFormattingRule(ComparisonOperator.GT, "10")
        greater.createPatternFormatting().apply {
            fillBackgroundColor = IndexedColors.LIGHT_GREEN.index
            fillPattern = PatternFormatting.SOLID_FOREGROUND
        }
        greater.createFontFormatting().setFontStyle(false, true)
        formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("B3:B5")), greater)
        val even = formatting.createConditionalFormattingRule("MOD(ROW(),2)=0")
        even.createPatternFormatting().apply {
            fillBackgroundColor = IndexedColors.GREY_25_PERCENT.index
            fillPattern = PatternFormatting.SOLID_FOREGROUND
        }
        formatting.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("A3:D5")), even)

        val validation = data.dataValidationHelper
        data.addValidationData(
            validation.createValidation(
                validation.createExplicitListConstraint(arrayOf("Apple", "Banana", "Cherry")),
                CellRangeAddressList(2, 4, 0, 0),
            ).apply { showErrorBox = true },
        )
        data.addValidationData(
            validation.createValidation(
                validation.createIntegerConstraint(DataValidationConstraint.OperatorType.BETWEEN, "0", "1000"),
                CellRangeAddressList(2, 4, 1, 1),
            ),
        )

        val pictureIndex = wb.addPicture(png, Workbook.PICTURE_TYPE_PNG)
        val anchor = helper.createClientAnchor().apply {
            setCol1(5)
            setRow1(1)
            setCol2(7)
            setRow2(5)
        }
        data.createDrawingPatriarch().createPicture(anchor, pictureIndex)

        val calc = wb.createSheet("Calc")
        val formulas = listOf(
            "SUM(Data!B3:B5)",
            "AVERAGE(Data!B3:B5)",
            "IF(A1>40,\"big\",\"small\")",
            "VLOOKUP(\"Banana\",Data!A3:C5,2,FALSE)",
            "INDEX(Data!A3:A5,MATCH(8,Data!B3:B5,0))",
            "TEXT(Data!D3,\"yyyy-mm-dd\")",
            "SUMPRODUCT(Data!B3:B5,Data!C3:C5)",
            "ROUND(B1,2)",
            "COUNTIF(Data!B3:B5,\">10\")",
            "CONCATENATE(Data!A3,\"-\",Data!A4)",
            "YEAR(Data!D4)",
        )
        val calcRow = calc.createRow(0)
        formulas.forEachIndexed { i, formula -> calcRow.createCell(i).cellFormula = formula }

        val notes = wb.createSheet("Notes")
        val noted = notes.createRow(0).createCell(0)
        noted.setCellValue("多语言 ✓ العربية")
        val commentAnchor = helper.createClientAnchor().apply {
            setCol1(1)
            setRow1(0)
            setCol2(3)
            setRow2(3)
        }
        noted.cellComment = notes.createDrawingPatriarch().createCellComment(commentAnchor).apply {
            string = helper.createRichTextString("note")
            author = "spike"
        }
        notes.createRow(1).createCell(0).apply {
            setCellValue("link")
            hyperlink = helper.createHyperlink(HyperlinkType.URL).apply { address = "https://example.com" }
        }
        notes.setColumnWidth(0, 30 * 256)
        notes.createFreezePane(0, 1)
    }

    private fun verifyFeatures(wb: Workbook): String {
        check(wb.numberOfSheets == 3) { "sheets=${wb.numberOfSheets}" }
        val data = wb.getSheet("Data")
        check(data.numMergedRegions == 1 && data.getMergedRegion(0).formatAsString() == "A1:D1") { "merged" }
        val titleStyle = data.getRow(0).getCell(0).cellStyle
        check(wb.getFontAt(titleStyle.fontIndex).bold) { "bold font" }
        check(titleStyle.fillForegroundColor == IndexedColors.LIGHT_YELLOW.index) { "fill=${titleStyle.fillForegroundColor}" }
        check(data.getRow(2).getCell(2).cellStyle.dataFormatString == "#,##0.00") { "money format" }
        check(data.getRow(2).getCell(3).localDateTimeCellValue.toLocalDate() == LocalDate.of(2026, 11, 12)) { "date" }
        val formatting = data.sheetConditionalFormatting
        check(formatting.numConditionalFormattings == 2) { "conditional formats=${formatting.numConditionalFormattings}" }
        val validations = data.dataValidations
        check(validations.size == 2) { "validations=${validations.size}" }
        check(validations.any { it.validationConstraint.explicitListValues?.contains("Banana") == true }) { "list validation" }
        val pictures = wb.allPictures
        check(pictures.size == 1 && pictures[0].data.contentEquals(png)) { "pictures=${pictures.size}" }
        val calc = wb.getSheet("Calc").getRow(0)
        check(calc.getCell(3).cellFormula == "VLOOKUP(\"Banana\",Data!A3:C5,2,FALSE)") { "formula=${calc.getCell(3).cellFormula}" }
        val notes = wb.getSheet("Notes")
        check(notes.getRow(0).getCell(0).stringCellValue == "多语言 ✓ العربية") { "unicode" }
        check(notes.getRow(0).getCell(0).cellComment?.string?.string == "note") { "comment" }
        check(notes.getRow(1).getCell(0).hyperlink?.address == "https://example.com") { "hyperlink" }
        // Built-in table styles come from presetTableStyles.xml next to XSSFBuiltinTableStyle (class-relative resource).
        // zh-CN: 内置表格样式来自 XSSFBuiltinTableStyle 同目录的 presetTableStyles.xml (相对类的资源).
        val tableStyle = if (wb is XSSFWorkbook) {
            check(XSSFBuiltinTableStyle.TableStyleMedium2.style.getStyle(TableStyleType.headerRow) != null) { "built-in table style" }
            " tableStyle=builtin"
        } else ""
        return "sheets=3 merged=1 cf=2 dv=2 pictures=1 comment=1 link=1$tableStyle"
    }

    // ---- helpers --------------------------------------------------------------------------------------------------

    private fun createPng(): ByteArray {
        val bitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888).apply { eraseColor(Color.rgb(32, 160, 96)) }
        return ByteArrayOutputStream().use { out ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            bitmap.recycle()
            out.toByteArray()
        }
    }

    private fun item(name: String, block: () -> String) = record(name, counted = true, block)

    private fun info(name: String, block: () -> String) = record(name, counted = false, block)

    private fun record(name: String, counted: Boolean, block: () -> String) {
        if (only != null && name !in only) return
        val start = SystemClock.elapsedRealtime()
        val (ok, detail) = try {
            true to block()
        } catch (t: Throwable) {
            Log.e(TAG, "$name failed", t)
            false to "${t.javaClass.name}: ${t.message}"
        }
        val ms = SystemClock.elapsedRealtime() - start
        val status = when {
            !counted -> "INFO"
            ok -> "PASS".also { passed++ }
            else -> "FAIL".also { failed++ }
        }
        val clean = detail.replace('|', '/').replace('\n', ' ').replace('\r', ' ').take(600)
        Log.i(TAG, "TALLY_SPIKE|$name|$status|$ms|$clean")
    }

    private companion object {
        const val TAG = "TALLY_SPIKE"
        const val ROWS = 100_000
        const val BIG_FILE = "big.xlsx"
        const val PASSWORD = "tally-spike"
        const val GRADIENT_FILL = "<fill><gradientFill degree=\"90\"><stop position=\"0\"><color rgb=\"FFFF0000\"/></stop>" +
            "<stop position=\"1\"><color rgb=\"FF0000FF\"/></stop></gradientFill></fill>"
        const val CELL_STYLES = "<cellStyles count=\"1\"><cellStyle name=\"Normal\" xfId=\"0\" builtinId=\"0\"/></cellStyles>"
        const val FILTERED_AUTO_FILTER = "<autoFilter ref=\"A1:B3\"><filterColumn colId=\"0\"><filters><filter val=\"x\"/></filters>" +
            "</filterColumn></autoFilter>"
    }

}

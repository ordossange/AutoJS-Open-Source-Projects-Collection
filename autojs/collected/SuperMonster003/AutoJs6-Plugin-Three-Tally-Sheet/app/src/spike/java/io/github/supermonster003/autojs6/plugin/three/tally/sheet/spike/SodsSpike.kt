package io.github.supermonster003.autojs6.plugin.three.tally.sheet.spike

import android.content.Context
import android.os.SystemClock
import com.github.miachm.sods.Borders
import com.github.miachm.sods.Chart
import com.github.miachm.sods.ChartSeries
import com.github.miachm.sods.ConditionalFormat
import com.github.miachm.sods.OdsOptionParameters
import com.github.miachm.sods.OfficeAnnotationBuilder
import com.github.miachm.sods.OfficeCurrency
import com.github.miachm.sods.OfficePercentage
import com.github.miachm.sods.Sheet
import com.github.miachm.sods.SpreadSheet
import com.github.miachm.sods.Style
import com.github.miachm.sods.WrongPasswordException
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsBooks
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.HeapBudget
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import org.apache.poi.openxml4j.opc.OPCPackage
import org.apache.poi.openxml4j.opc.PackageAccess
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.FileOutputStream
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.Currency
import java.util.Locale
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicLong
import javax.crypto.Cipher
import javax.crypto.Mac
import kotlin.math.abs
import com.github.miachm.sods.Color as OdsColor

/**
 * The SODS items of roadmap P6.2 (D233, D244, D247): SODS 1.10.1 from `libs/sods-shaded-<version>.jar`, whose StAX
 * references point at the API and the aalto implementation inside `libs/poi-shaded-<poi>.jar`. Files meant for the
 * external check (`.python/office_check.py inspect`) go to `getExternalFilesDir("spike-out")`, which
 * `run_poi_spike.py --pull` copies to the PC before it uninstalls the spike package.
 * zh-CN: 路线图 P6.2 的 SODS 条目 (D233, D244, D247): 来自 `libs/sods-shaded-<版本>.jar` 的 SODS 1.10.1, 其 StAX 引用指向
 * `libs/poi-shaded-<poi>.jar` 里的 API 与 aalto 实现. 供外部核对 (`.python/office_check.py inspect`) 的文件写到
 * `getExternalFilesDir("spike-out")`, `run_poi_spike.py --pull` 在卸载 spike 包之前把它复制到 PC.
 */
internal class SodsSpike(private val context: Context, private val dir: File, private val png: () -> ByteArray) {

    private val out: File = (context.getExternalFilesDir("spike-out") ?: File(dir, "spike-out")).apply {
        deleteRecursively()
        mkdirs()
    }

    // ---- items ----------------------------------------------------------------------------------------------------

    /** Reads one feature fixture of P6.4. zh-CN: 读 P6.4 的一个功能夹具. */
    fun read(asset: String): String {
        val start = SystemClock.elapsedRealtime()
        val book = context.assets.open(asset).use { SpreadSheet(it) }
        val ms = SystemClock.elapsedRealtime() - start
        return "openMs=$ms ${verify(book).summary(strict = true)}"
    }

    /** Writes the feature layout with SODS, reads it back, and writes an encrypted copy. zh-CN: 用 SODS 写出功能布局, 读回, 并写一份加密副本. */
    fun write(): String {
        val book = buildFeatures()
        val plain = File(out, "sods-write.ods")
        val start = SystemClock.elapsedRealtime()
        FileOutputStream(plain).use { book.save(it) }
        val saveMs = SystemClock.elapsedRealtime() - start
        val reread = verify(SpreadSheet(plain)).summary(strict = true)
        book.setDocumentPassword(PASSWORD)
        val encrypted = File(out, "sods-write-encrypted.ods")
        val encryptStart = SystemClock.elapsedRealtime()
        FileOutputStream(encrypted).use { book.save(it) }
        val encryptMs = SystemClock.elapsedRealtime() - encryptStart
        val decryptStart = SystemClock.elapsedRealtime()
        val decrypted = SpreadSheet(encrypted, OdsOptionParameters().apply { setPassword(PASSWORD) })
        val decryptMs = SystemClock.elapsedRealtime() - decryptStart
        check(decrypted.getSheet("Values").getRange("B7").value == MIXED) { "encrypted copy B7" }
        val wrong = runCatching { SpreadSheet(encrypted, OdsOptionParameters().apply { setPassword("wrong") }) }
            .exceptionOrNull()
        check(wrong is WrongPasswordException) { "wrong password gave ${wrong?.javaClass?.name}" }
        return "saveMs=$saveMs bytes=${plain.length()} encryptedSaveMs=$encryptMs encryptedOpenMs=$decryptMs " +
            "encryptedBytes=${encrypted.length()} reread: $reread"
    }

    /** Opens a fixture, saves it with SODS and compares what survived. zh-CN: 打开夹具, 用 SODS 另存, 比较保留下来的内容. */
    fun roundTrip(): String = listOf("lo" to "office/lo-features.ods", "excel" to "office/excel-features.ods").joinToString(" ; ") { (label, asset) ->
        val before = verify(context.assets.open(asset).use { SpreadSheet(it) })
        val saved = File(out, "sods-roundtrip-$label.ods")
        FileOutputStream(saved).use { stream -> context.assets.open(asset).use { SpreadSheet(it) }.save(stream) }
        val after = verify(SpreadSheet(saved))
        val lost = before.ok.filter { it !in after.ok }
        check(after.missingCore().isEmpty()) { "$label core lost: ${after.missingCore()}" }
        "$label before=${before.ok.size} after=${after.ok.size}/${after.total()} lost=${lost.joinToString(",").ifEmpty { "-" }} " +
            "formula=${after.formula} second=${after.secondFormula}"
    }

    /** Opens the three encrypted LibreOffice fixtures and probes the JCA names SODS asks for. zh-CN: 打开三个 LibreOffice 加密夹具, 探测 SODS 需要的 JCA 名称. */
    fun crypto(): String {
        val probes = CIPHERS.joinToString(",") { name -> "$name=" + availability { Cipher.getInstance(name) } } +
            ",HmacSHA1=" + availability { Mac.getInstance("HmacSHA1") } +
            ",java.util.Base64=" + availability { Class.forName("java.util.Base64") }
        val failures = ArrayList<String>()
        val results = ENCRYPTED.joinToString(" ") { (label, asset) ->
            // LibreOffice stores the encrypted entries uncompressed with a data descriptor, which ZipInputStream cannot
            // read: SODS must get a File (its zip file path), so the asset is copied first. zh-CN: LibreOffice 把加密条目以不压缩
            // 加数据描述符的方式存储, ZipInputStream 读不了: SODS 必须拿到 File (走它的 zip 文件路径), 所以先把资产复制出来.
            val file = File(dir, asset.substringAfter('/'))
            context.assets.open(asset).use { input -> file.outputStream().use { input.copyTo(it) } }
            val start = SystemClock.elapsedRealtime()
            val opened = runCatching {
                val book = SpreadSheet(file, OdsOptionParameters().apply { setPassword(PASSWORD) })
                val sheet = checkNotNull(book.getSheet("Secret")) { "no sheet Secret: ${book.sheets.map { it.name }}" }
                check(sheet.getRange("A1").value == "secret " + SECRET) { "A1=${sheet.getRange("A1").value}" }
                check((sheet.getRange("B1").value as Number).toDouble() == 42.0) { "B1=${sheet.getRange("B1").value}" }
            }
            val ms = SystemClock.elapsedRealtime() - start
            val wrong = runCatching { SpreadSheet(file, OdsOptionParameters().apply { setPassword("wrong") }) }.exceptionOrNull()
            val none = runCatching { SpreadSheet(file) }.exceptionOrNull()
            // The stream path, for the record. zh-CN: 流路径, 仅作记录.
            val stream = runCatching {
                context.assets.open(asset).use { SpreadSheet(it, OdsOptionParameters().apply { setPassword(PASSWORD) }) }
            }.fold({ "sheets=${it.sheets.size}" }, { it.javaClass.simpleName })
            file.delete()
            if (opened.isFailure) failures += label
            if (wrong !is WrongPasswordException) failures += "$label/wrong"
            if (none !is WrongPasswordException) failures += "$label/none"
            "$label=" + opened.fold({ "ok/${ms}ms" }, { describe(it) }) +
                " wrong=${wrong?.javaClass?.simpleName} none=${none?.javaClass?.simpleName} stream=$stream"
        }
        check(failures.isEmpty()) { "failed=${failures.joinToString(",")} $results probes: $probes" }
        return "$results probes: $probes"
    }

    /**
     * Memory and time of 200,000 cells (10,000 x 20, half numbers, half distinct strings): SODS load, the bridge into
     * an XSSF user model (D233) while the SODS model is still alive, the way back to SODS with a save, and a plain XSSF
     * load of the same cells for comparison. The coefficient is the ratio of the two peaks per cell (D245).
     * zh-CN: 20 万单元格 (10,000 x 20, 一半数字一半互不相同的字符串) 的内存与耗时: SODS 载入, SODS 模型仍在时转成 XSSF 用户模型 (D233),
     * 转回 SODS 并保存, 以及同样单元格的 xlsx 直接用 XSSF 载入作对照. 系数为两者每单元格峰值之比 (D245).
     */
    fun large(): String {
        val ods = File(dir, "large.ods")
        val xlsx = File(dir, "large.xlsx")
        val writeMs = writeLargeFiles(ods, xlsx)
        val cells = LARGE_ROWS.toLong() * LARGE_COLUMNS
        val base = settle()
        val heapMax = Runtime.getRuntime().maxMemory()
        val xlsxLimit = HeapBudget.cells(HeapBudget.LOAD_SHARE)

        var book: SpreadSheet? = null
        val sodsLoad = sample { book = SpreadSheet(ods) }
        val sodsRetained = settle() - base
        // Timed run; its workbook is closed at once so no reference outlives it. zh-CN: 计时的一次; 其工作簿立即关闭, 不留引用.
        val bridge = sample { toXssf(book!!).close() }
        settle()
        // The sampled peak counts garbage the collector has not reclaimed yet (the heap grows while there is room), so
        // the bridge runs a second time with a collection every 1,000 rows: the largest used heap after those
        // collections approximates the live peak. zh-CN: 采样峰值包含回收器尚未回收的垃圾 (还有余地时堆会继续长), 所以桥再跑一次,
        // 每 1,000 行回收一次: 这些回收之后已用堆的最大值近似于存活峰值.
        var livePeak = 0L
        var bridged: XSSFWorkbook? = toXssf(book!!) { rows ->
            if (rows % 1000 == 0) livePeak = maxOf(livePeak, collect())
        }
        livePeak = maxOf(livePeak, collect()) - base
        book = null
        val bridgeRetained = settle() - base
        val saved = File(dir, "large-saved.ods")
        val save = sample { FileOutputStream(saved).use { stream -> toSods(bridged!!).save(stream) } }
        bridged?.close()
        bridged = null
        check(SpreadSheet(saved).getSheet(0).maxRows == LARGE_ROWS) { "saved rows" }

        val xssfBase = settle()
        var pkg: OPCPackage? = null
        var direct: XSSFWorkbook? = null
        val xssfLoad = sample {
            pkg = OPCPackage.open(xlsx, PackageAccess.READ)
            direct = XSSFWorkbook(pkg)
        }
        val xssfRetained = settle() - xssfBase
        check(direct!!.getSheetAt(0).lastRowNum == LARGE_ROWS - 1) { "xlsx rows" }
        pkg?.revert()
        direct = null

        val odsPeak = maxOf(sodsLoad.peak, bridge.peak) - base
        val xlsxPeak = xssfLoad.peak - xssfBase
        val odsPerCell = odsPeak.toDouble() / cells
        val xlsxPerCell = xlsxPeak.toDouble() / cells
        val coefficient = xlsxPerCell / odsPerCell
        val liveCoefficient = xssfRetained.toDouble() / livePeak
        val odsBytes = ods.length()
        val xlsxBytes = xlsx.length()
        ods.delete()
        xlsx.delete()
        saved.delete()
        return "cells=$cells odsBytes=$odsBytes xlsxBytes=$xlsxBytes writeBothMs=$writeMs heapMaxMB=${heapMax shr 20} " +
            "sodsLoadMs=${sodsLoad.ms} sodsPeakMB=${mb(sodsLoad.peak - base)} sodsRetainedMB=${mb(sodsRetained)} " +
            "bridgeMs=${bridge.ms} bridgePeakMB=${mb(bridge.peak - base)} bridgeLivePeakMB=${mb(livePeak)} " +
            "bridgeRetainedMB=${mb(bridgeRetained)} " +
            "saveBackMs=${save.ms} saveBackPeakMB=${mb(save.peak - base)} " +
            "xssfLoadMs=${xssfLoad.ms} xssfPeakMB=${mb(xlsxPeak)} xssfRetainedMB=${mb(xssfRetained)} " +
            "odsBytesPerCell=${fmt(odsPerCell)} xlsxBytesPerCell=${fmt(xlsxPerCell)} coefficient=${fmt(coefficient)} " +
            "liveBytesPerCell=${fmt(livePeak.toDouble() / cells)}/${fmt(xssfRetained.toDouble() / cells)} " +
            "liveCoefficient=${fmt(liveCoefficient)} xlsxLimitCells=$xlsxLimit odsLimitCells=${(xlsxLimit * coefficient).toLong()}"
    }

    /**
     * The plugin's own ods path on the same 200,000 cells (roadmap P7.1 / P7.2, D277): `BookOpener` (cell count, SODS
     * load, row by row import) and `OdsExporter.export` (row by row sheet builder, SODS save), each with its sampled
     * peak, against a plain XSSF load of the same cells. A save peak above the load peak keeps the separate save limit
     * of D277.
     * zh-CN: 同样 20 万单元格上插件自己的 ods 路径 (路线图 P7.1 / P7.2, D277): `BookOpener` (单元格计数, SODS 载入, 逐行导入) 与
     * `OdsExporter.export` (逐行构建工作表, SODS 保存) 各自的采样峰值, 与同样单元格的 xlsx 直接用 XSSF 载入对照. 保存峰值高于载入峰值时
     * 维持 D277 单独的保存上限.
     */
    fun pluginLarge(): String {
        val ods = File(dir, "plugin-large.ods")
        val xlsx = File(dir, "plugin-large.xlsx")
        writeLargeFiles(ods, xlsx)
        val cells = LARGE_ROWS.toLong() * LARGE_COLUMNS
        val xlsxLimit = HeapBudget.cells(HeapBudget.LOAD_SHARE)
        val base = settle()
        var book: PoiBook? = null
        val load = sample { book = BookOpener.open(ods, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = ods.name)) as PoiBook }
        val loaded = settle() - base
        val saved = File(dir, "plugin-large-saved.ods")
        var warnings = 0
        val save = sample { warnings = FileOutputStream(saved).use { OdsExporter.export(book!!.workbook, it) }.size }
        book?.close()
        book = null
        check(SpreadSheet(saved).getSheet(0).maxRows == LARGE_ROWS) { "saved rows" }

        val xssfBase = settle()
        var pkg: OPCPackage? = null
        var direct: XSSFWorkbook? = null
        val xssfLoad = sample {
            pkg = OPCPackage.open(xlsx, PackageAccess.READ)
            direct = XSSFWorkbook(pkg)
        }
        check(direct!!.getSheetAt(0).lastRowNum == LARGE_ROWS - 1) { "xlsx rows" }
        pkg?.revert()
        direct = null
        val loadPeak = load.peak - base
        val savePeak = save.peak - base
        val xlsxPeak = xssfLoad.peak - xssfBase
        listOf(ods, xlsx, saved).forEach { it.delete() }
        return "cells=$cells heapMaxMB=${Runtime.getRuntime().maxMemory() shr 20} " +
            "loadMs=${load.ms} loadPeakMB=${mb(loadPeak)} loadedMB=${mb(loaded)} " +
            "saveMs=${save.ms} savePeakMB=${mb(savePeak)} saveWarnings=$warnings " +
            "xssfLoadMs=${xssfLoad.ms} xssfPeakMB=${mb(xlsxPeak)} " +
            "loadCoefficient=${fmt(xlsxPeak.toDouble() / loadPeak)} saveCoefficient=${fmt(xlsxPeak.toDouble() / savePeak)} " +
            "xlsxLimitCells=$xlsxLimit odsLoadLimitCells=${OdsBooks.limit(BookOpener.Request(mode = XlsxContract.MODE_FULL))} " +
            "odsSaveLimitCells=${OdsExporter.limit()}"
    }

    // ---- feature layout of samples/fixtures/office (FEATURES in .python/office_check.py) ----------------------------

    private class Checks {
        val ok = ArrayList<String>()
        val missing = ArrayList<String>()
        val notes = ArrayList<String>()
        var formula: String? = null
        var secondFormula: String? = null

        fun check(name: String, block: () -> Boolean) {
            val result = try {
                block()
            } catch (t: Throwable) {
                notes += "$name:${t.javaClass.simpleName}"
                false
            }
            if (result) ok += name else missing += name
        }

        fun total() = ok.size + missing.size

        fun missingCore() = missing.filter { it in CORE }

        fun summary(strict: Boolean): String {
            val text = "features=${ok.size}/${total()} missing=${missing.joinToString(",").ifEmpty { "-" }} " +
                "formula=$formula second=$secondFormula ${notes.joinToString(" ")}"
            if (strict) check(missingCore().isEmpty()) { "core missing: ${missingCore()} / $text" }
            return text
        }
    }

    private fun verify(book: SpreadSheet): Checks = Checks().apply {
        check("sheets") { book.sheets.map { it.name } == listOf("Values", "Second", "Hidden") }
        val values = book.getSheet("Values")
        fun value(a1: String): Any? = values.getRange(a1).value
        fun style(a1: String): Style = values.getRange(a1).style
        check("float") { (value("B1") as Number).toDouble() == 1234.5 }
        check("date") {
            when (val date = value("B2")) {
                is LocalDate -> date == LocalDate.of(2026, 11, 18)
                is LocalDateTime -> date.toLocalDate() == LocalDate.of(2026, 11, 18)
                else -> false
            }
        }
        check("time") { (value("B3") as? Duration)?.seconds == 13L * 3600 + 45 * 60 + 30 }
        check("boolean") { value("B4") == true }
        check("percentage") { (value("B5") as? OfficePercentage)?.value == 0.125 }
        check("currency") { (value("B6") as? OfficeCurrency)?.value == 99.95 }
        check("string") { value("B7") == MIXED }
        check("multiline") { value("B9") == MULTILINE }
        check("formulaValue") { abs((value("B8") as Number).toDouble() - 1334.45) < 1e-6 }
        formula = values.getRange("B8").formula
        notes += "B2=${value("B2")?.javaClass?.simpleName} B3=${value("B3")?.javaClass?.simpleName}"
        val second = book.getSheet("Second")
        check("crossSheetFormula") { (second.getRange("A2").value as Number).toDouble() == 2469.0 }
        secondFormula = second.getRange("A2").formula
        check("hiddenSheet") { book.getSheet("Hidden").isHidden }
        check("bold") { style("C1").isBold }
        check("italic") { style("C2").isItalic }
        check("underline") { style("C3").isUnderline }
        check("strike") { style("C4").isLineThrough }
        check("font") { style("C5").fontFamily == "Times New Roman" && style("C5").fontSize == 14 }
        check("fontColor") { style("C6").fontColor.toString().equals("#ff0000", ignoreCase = true) }
        check("fill") { style("C7").backgroundColor.toString().equals("#ffff00", ignoreCase = true) }
        check("border") { style("C8").hasBorders() }
        check("align") {
            style("C9").textAligment == Style.TEXT_ALIGMENT.Center && style("C9").verticalTextAligment == Style.VERTICAL_TEXT_ALIGMENT.Top
        }
        check("wrap") { style("C10").isWrap }
        check("merge") { values.getRange("D1").mergedCells.any { it.row == 0 && it.column == 3 && it.numRows == 2 && it.numColumns == 2 } }
        check("columnWidth") { abs(values.getColumnWidth(0)!! - 30) < 1 && abs(values.getColumnWidth(1)!! - 40) < 1 }
        check("rowHeight") { abs(values.getRowHeight(2)!! - 12) < 0.5 }
        notes += "widthA=${values.getColumnWidth(0)} heightRow3=${values.getRowHeight(2)}"
        check("hiddenColumn") { values.columnIsHidden(5) }
        check("hiddenRow") { values.rowIsHidden(11) }
        check("comment") { values.getRange("B1").annotation?.msg == "批注 comment" }
        check("picture") { values.images.any { it.anchorRow == 1 && it.anchorColumn == 6 } }
        notes += "images=${values.images.joinToString(";") { "${it.mimeType}@${it.anchorRow},${it.anchorColumn}" }}"
        check("chart") { values.charts.isNotEmpty() }
        notes += "charts=${values.charts.joinToString(";") { "${it.type}/${it.series.size}" }}"
        check("conditional") { (19..28).any { values.getRange(it, 1).style.conditions.isNotEmpty() } }
        check("tabColor") { values.tabColor.toString().equals("#c00000", ignoreCase = true) }
        check("freeze") { values.frozenRows == 1 && values.frozenColumns == 1 }
    }

    private fun buildFeatures(): SpreadSheet {
        val book = SpreadSheet()
        val values = Sheet("Values", 30, 12)
        book.appendSheet(values)
        fun put(a1: String, value: Any?) = values.getRange(a1).setValue(value)
        fun styled(a1: String, text: String, block: Style.() -> Unit) {
            put(a1, text)
            values.getRange(a1).setStyle(Style().apply(block))
        }
        listOf("float", "date", "time", "boolean", "percentage", "currency", "string", "formula", "multiline")
            .forEachIndexed { i, label -> put("A${i + 1}", label) }
        put("B1", 1234.5)
        put("B2", LocalDate.of(2026, 11, 18))
        put("B3", Duration.ofSeconds(13L * 3600 + 45 * 60 + 30))
        put("B4", true)
        put("B5", OfficePercentage(0.125))
        put("B6", OfficeCurrency(Currency.getInstance("EUR"), 99.95))
        put("B7", MIXED)
        put("B8", 1334.45)
        // SODS keeps a formula verbatim unless it starts with `of:`, which it strips together with every `[`, `]` and `.`.
        // The bracketed OpenFormula text without the prefix is what LibreOffice reads back (checked with office_check.py).
        // zh-CN: SODS 原样保留公式, 除非以 `of:` 开头 (此时连同所有 `[`, `]`, `.` 一起去掉). 不带前缀的方括号 OpenFormula 文本才能被
        // LibreOffice 读回 (用 office_check.py 核对).
        values.getRange("B8").setFormula("=SUM([.B1];[.B6])")
        put("B9", MULTILINE)
        styled("C1", "bold") { setBold(true) }
        styled("C2", "italic") { setItalic(true) }
        styled("C3", "underline") { setUnderline(true) }
        styled("C4", "strike") { setLineThrough(true) }
        styled("C5", "Times New Roman 14") {
            setFontFamily("Times New Roman")
            setFontSize(14)
        }
        styled("C6", "red font") { setFontColor(OdsColor(255, 0, 0)) }
        styled("C7", "yellow fill") { setBackgroundColor(OdsColor(255, 255, 0)) }
        styled("C8", "thin border") { setBorders(Borders(true)) }
        styled("C9", "center top") {
            setTextAligment(Style.TEXT_ALIGMENT.Center)
            setVerticalTextAligment(Style.VERTICAL_TEXT_ALIGMENT.Top)
        }
        styled("C10", "a long text that wraps inside the cell") { setWrap(true) }
        put("D1", "merged D1:E2")
        values.getRange("D1:E2").merge()
        values.setColumnWidth(0, 30.0)
        values.setColumnWidth(1, 40.0)
        values.setRowHeight(2, 12.0)
        put("F1", "hidden column")
        values.hideColumn(5)
        put("A12", "hidden row")
        values.hideRow(11)
        values.getRange("B1").setAnnotation(OfficeAnnotationBuilder().apply { setMsg("批注 comment") }.build())
        values.addImage(values.getRange("G2"), png(), "image/png").apply {
            setWidth("10mm")
            setHeight("10mm")
        }
        listOf("Item", "Q1", "Q2").forEachIndexed { i, s -> values.getRange(13, i).setValue(s) }
        listOf(Triple("Apple", 10, 12), Triple("Banana", 7, 9), Triple("Cherry", 13, 11), Triple("Durian", 4, 6))
            .forEachIndexed { i, (name, q1, q2) ->
                values.getRange(14 + i, 0).setValue(name)
                values.getRange(14 + i, 1).setValue(q1.toDouble())
                values.getRange(14 + i, 2).setValue(q2.toDouble())
            }
        values.addChart(Chart().apply {
            setType("bar")
            setTitle("Quarterly")
            setCategoriesRangeAddress("Values.A15:Values.A18")
            setX("4.5cm")
            setY("7cm")
            setWidth("9cm")
            setHeight("6cm")
            listOf("B", "C").forEach { column ->
                addSeries(ChartSeries().apply {
                    setValuesRangeAddress("Values.${column}15:Values.${column}18")
                    setLabelRangeAddress("Values.${column}14")
                })
            }
        })
        put("A20", "conditional > 5")
        for (i in 0 until 10) values.getRange(19 + i, 1).setValue((i + 1).toDouble())
        values.getRange("B20:B29").setStyle(Style().apply {
            addCondition(ConditionalFormat.conditionWhenValueIsGreater(Style().apply { setBackgroundColor(OdsColor("#FFC7CE")) }, 5.0))
        })
        values.setTabColor(OdsColor("#C00000"))
        values.freezeRows(1)
        values.freezeColumns(1)
        val second = Sheet("Second", 3, 3)
        book.appendSheet(second)
        second.getRange("A1").setValue("second sheet")
        second.getRange("A2").setValue(2469.0)
        second.getRange("A2").setFormula("=[" + DOLLAR + "Values.B1]*2")
        // What SODS returns for the LibreOffice fixture, kept to see how both programs read it.
        // zh-CN: SODS 读 LibreOffice 夹具时返回的写法, 保留下来看两个程序如何读它.
        second.getRange("B1").setValue("as read by SODS")
        second.getRange("B2").setValue(2469.0)
        second.getRange("B2").setFormula("=" + DOLLAR + "ValuesB1*2")
        val hidden = Sheet("Hidden", 1, 1)
        book.appendSheet(hidden)
        hidden.getRange("A1").setValue("hidden sheet")
        hidden.hideSheet()
        return book
    }

    // ---- 200,000 cells --------------------------------------------------------------------------------------------

    private class Sample(val ms: Long, val peak: Long)

    /** Runs [block] while a thread samples the used heap every 2 ms. zh-CN: 运行 [block], 同时由一个线程每 2 ms 采样一次已用堆. */
    private fun sample(block: () -> Unit): Sample {
        val runtime = Runtime.getRuntime()
        fun used() = runtime.totalMemory() - runtime.freeMemory()
        val peak = AtomicLong(used())
        val running = AtomicBoolean(true)
        val sampler = Thread({
            while (running.get()) {
                peak.accumulateAndGet(used(), ::maxOf)
                Thread.sleep(2)
            }
        }, "heap-sampler").apply { start() }
        val start = SystemClock.elapsedRealtime()
        try {
            block()
        } finally {
            running.set(false)
            sampler.join()
        }
        return Sample(SystemClock.elapsedRealtime() - start, maxOf(peak.get(), used()))
    }

    private fun settle(): Long {
        val runtime = Runtime.getRuntime()
        repeat(3) {
            System.gc()
            System.runFinalization()
            Thread.sleep(150)
        }
        return runtime.totalMemory() - runtime.freeMemory()
    }

    private fun largeValue(row: Int, column: Int): Any =
        if (column < LARGE_COLUMNS / 2) row * LARGE_COLUMNS + column + 0.5 else "r${row}c$column"

    private fun writeLargeFiles(ods: File, xlsx: File): Long {
        val start = SystemClock.elapsedRealtime()
        val sheet = Sheet("Large", LARGE_ROWS, LARGE_COLUMNS)
        sheet.dataRange.setValues(Array(LARGE_ROWS) { r -> Array<Any?>(LARGE_COLUMNS) { c -> largeValue(r, c) } })
        FileOutputStream(ods).use { stream -> SpreadSheet().apply { appendSheet(sheet) }.save(stream) }
        val wb = SXSSFWorkbook(100)
        try {
            val target = wb.createSheet("Large")
            for (r in 0 until LARGE_ROWS) {
                val row = target.createRow(r)
                for (c in 0 until LARGE_COLUMNS) {
                    when (val value = largeValue(r, c)) {
                        is Double -> row.createCell(c).setCellValue(value)
                        else -> row.createCell(c).setCellValue(value.toString())
                    }
                }
            }
            FileOutputStream(xlsx).use { wb.write(it) }
        } finally {
            wb.close()
        }
        return SystemClock.elapsedRealtime() - start
    }

    private fun collect(): Long {
        val runtime = Runtime.getRuntime()
        System.gc()
        return runtime.totalMemory() - runtime.freeMemory()
    }

    /** Values only, one SODS row range at a time. zh-CN: 只转值, 每次一个 SODS 行范围. */
    private fun toXssf(book: SpreadSheet, onRow: (Int) -> Unit = {}): XSSFWorkbook {
        val wb = XSSFWorkbook()
        for (sheet in book.sheets) {
            val target = wb.createSheet(sheet.name)
            val columns = sheet.maxColumns
            for (r in 0 until sheet.maxRows) {
                val row = target.createRow(r)
                val line = sheet.getRange(r, 0, 1, columns).values[0]
                onRow(r + 1)
                for (c in line.indices) {
                    when (val value = line[c]) {
                        null -> Unit
                        is Number -> row.createCell(c).setCellValue(value.toDouble())
                        is Boolean -> row.createCell(c).setCellValue(value)
                        else -> row.createCell(c).setCellValue(value.toString())
                    }
                }
            }
        }
        return wb
    }

    private fun toSods(wb: XSSFWorkbook): SpreadSheet {
        val book = SpreadSheet()
        for (i in 0 until wb.numberOfSheets) {
            val source = wb.getSheetAt(i)
            val rows = source.lastRowNum + 1
            val columns = (0 until rows).maxOf { source.getRow(it)?.lastCellNum?.toInt() ?: 0 }
            val sheet = Sheet(source.sheetName, rows, columns)
            sheet.dataRange.setValues(Array(rows) { r ->
                val row = source.getRow(r)
                Array<Any?>(columns) { c ->
                    row?.getCell(c)?.let { cell ->
                        when (cell.cellType) {
                            CellType.NUMERIC -> cell.numericCellValue
                            CellType.BOOLEAN -> cell.booleanCellValue
                            else -> cell.stringCellValue
                        }
                    }
                }
            })
            book.appendSheet(sheet)
        }
        return book
    }

    // ---- helpers --------------------------------------------------------------------------------------------------

    private fun availability(block: () -> Any): String = runCatching { block(); "ok" }.getOrElse { it.javaClass.simpleName }

    private fun describe(t: Throwable): String {
        val root = generateSequence(t) { it.cause }.last()
        return "${t.javaClass.simpleName}(${root.javaClass.simpleName}: ${root.message?.take(80)})"
    }

    private fun mb(bytes: Long): String = String.format(Locale.ROOT, "%.1f", bytes / 1048576.0)

    private fun fmt(value: Double): String = String.format(Locale.ROOT, "%.2f", value)

    private companion object {
        val CORE = setOf("sheets", "float", "date", "time", "boolean", "percentage", "currency", "string", "multiline", "formulaValue")
        const val PASSWORD = "Tally-ODS-2026"
        const val SECRET = "机密"
        const val MIXED = "混合 text 繁體 かな"
        val MULTILINE = "first line" + Char(10) + "second line"
        val DOLLAR = Char(36).toString()
        val CIPHERS = listOf("Blowfish/CFB/NoPadding", "AES/CBC/ISO10126Padding", "AES/GCM/NoPadding")
        val ENCRYPTED = listOf(
            "blowfishCfb" to "office/lo-encrypted-odf11.ods",
            "aes256Cbc" to "office/lo-encrypted-odf12.ods",
            "aes256GcmArgon2id" to "office/lo-encrypted-latest.ods",
        )
        const val LARGE_ROWS = 10_000
        const val LARGE_COLUMNS = 20
    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.Charts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DataFormatter
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File

/**
 * Writes the ods files the external check opens in LibreOffice and Excel (roadmap P7.2 / P7.3 acceptance, through
 * `.python/office_check.py`): both feature fixtures imported and saved again (`--spec features`), a workbook of common
 * formulas whose results POI computed (`--recalc --cell`), the same workbook encrypted (`--password`) and an xlsx
 * converted to ods by `convert`. `checks.txt` lists one `file|Sheet!A1=expected` per line for the formula files. Runs
 * only when the environment variable `TALLY_ODS_DIR` names the output directory, so ordinary test runs skip it:
 * `TALLY_ODS_DIR=<dir> ./gradlew :app:testDebugUnitTest --tests '*OdsOfficeSamplesTest*'`.
 * zh-CN: 写出外部核对在 LibreOffice 与 Excel 中打开的 ods 文件 (路线图 P7.2 / P7.3 验收, 经 `.python/office_check.py`): 两个功能夹具导入后再
 * 保存 (`--spec features`), 一个由 POI 算出结果的常用公式工作簿 (`--recalc --cell`), 同一工作簿的加密版本 (`--password`), 以及经 `convert`
 * 由 xlsx 转成的 ods. `checks.txt` 为公式文件每行列出一条 `文件|Sheet!A1=期望值`. 只在环境变量 `TALLY_ODS_DIR` 指定输出目录时运行,
 * 平常的测试运行会跳过它.
 */
class OdsOfficeSamplesTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun writeTheOdsSamplesForTheOfficePrograms() {
        val target = System.getenv(ENV_DIR)
        assumeTrue("set $ENV_DIR to write the ods samples", !target.isNullOrBlank())
        val directory = File(target!!).apply { mkdirs() }

        for ((fixture, name) in ROUND_TRIPS + CHART_ROUND_TRIPS) {
            val source = File(temp.newFolder(), fixture).also { RepositoryFiles.path("samples/fixtures/office/$fixture").toFile().copyTo(it) }
            open(source, null).use { book ->
                File(directory, name).outputStream().use { OdsExporter.write(book.workbook, it, null, temp.newFolder()) }
            }
        }

        val checks = StringBuilder()
        // One chart of each type added with addChart (roadmap P7.6); office_check.py counts the "chart=" lines.
        // zh-CN: 用 addChart 添加的每种类型各一个图表 (路线图 P7.6); office_check.py 按 "chart=" 行计数.
        XSSFWorkbook().use { workbook ->
            val sheet = workbook.createSheet("Data")
            CHART_DATA.forEachIndexed { r, values ->
                val row = sheet.createRow(r)
                values.forEachIndexed { c, v -> if (v is Double) row.createCell(c).setCellValue(v) else row.createCell(c).setCellValue(v as String) }
            }
            for ((type, spec) in CHART_SPECS) {
                Charts.add(workbook, sheet, ChartSpec.parse(spec, SheetLimits.XLSX), SheetLimits.XLSX)
                checks.append(CHARTS).append("|chart=").append(type).append('\n')
            }
            File(directory, CHARTS).outputStream().use { assertTrue(OdsExporter.write(workbook, it, null, temp.newFolder()).isEmpty()) }
        }

        formulas().use { workbook ->
            val expected = expected(workbook)
            File(directory, FORMULAS).outputStream().use { assertTrue(OdsExporter.write(workbook, it, null, temp.newFolder()).isEmpty()) }
            File(directory, ENCRYPTED).outputStream().use { OdsExporter.write(workbook, it, PASSWORD, temp.newFolder()) }
            for (file in listOf(FORMULAS, ENCRYPTED)) {
                expected.forEach { (ref, value) -> checks.append(file).append('|').append(ref).append('=').append(value).append('\n') }
            }
            open(File(directory, ENCRYPTED), PASSWORD).use { book -> assertEquals(expected, expected(book.workbook)) }
            open(File(directory, FORMULAS), null).use { book -> assertEquals(expected, expected(book.workbook)) }
        }

        val xlsx = File(temp.newFolder(), "converted.xlsx")
        formulas().use { workbook -> xlsx.outputStream().use { workbook.write(it) } }
        val converted = ByteArrayOutputStream()
        val result = Converter.run(xlsx, Converter.Request(format = XlsxContract.FORMAT_ODS, displayName = xlsx.name), converted, temp.newFolder())
        assertEquals(XlsxContract.FORMAT_ODS, result["format"])
        File(directory, CONVERTED).writeBytes(converted.toByteArray())
        open(File(directory, CONVERTED), null).use { book ->
            expected(book.workbook).forEach { (ref, value) -> checks.append(CONVERTED).append('|').append(ref).append('=').append(value).append('\n') }
        }
        File(directory, "checks.txt").writeText(checks.toString(), Charsets.UTF_8)
    }

    /**
     * Sheets `Data` and `My Data` with values and sheet `Calc` with one common formula per row in column B.
     * zh-CN: 含值的 `Data` 与 `My Data` 工作表, 以及在 B 列每行一个常用公式的 `Calc` 工作表.
     */
    private fun formulas(): Workbook {
        val workbook = XSSFWorkbook()
        val data = workbook.createSheet("Data")
        for (r in 0 until 5) {
            val row = data.createRow(r)
            row.createCell(0).setCellValue((r + 1).toDouble())
            row.createCell(1).setCellValue(('a' + r).toString())
            row.createCell(2).setCellValue((r + 1) * 10.0)
        }
        workbook.createSheet("My Data").createRow(0).createCell(0).setCellValue(7.0)
        val calc = workbook.createSheet("Calc")
        FORMULA_ROWS.forEachIndexed { r, formula ->
            val row = calc.createRow(r)
            row.createCell(0).setCellValue(formula)
            row.createCell(1).cellFormula = formula
        }
        workbook.creationHelper.createFormulaEvaluator().evaluateAll()
        return workbook
    }

    /** `Calc!B<n>` to the cached result as office_check takes it. zh-CN: `Calc!B<n>` 到 office_check 所接受形式的缓存结果. */
    private fun expected(workbook: Workbook): Map<String, String> {
        val calc = workbook.getSheet("Calc")
        val formatter = DataFormatter()
        return (0..calc.lastRowNum).associate { r ->
            val cell = calc.getRow(r).getCell(1)
            val value = when (cell.cachedFormulaResultType) {
                CellType.NUMERIC -> formatter.formatRawCellContents(cell.numericCellValue, -1, "General").let { if (it.contains('E')) cell.numericCellValue.toString() else it }
                CellType.BOOLEAN -> cell.booleanCellValue.toString()
                CellType.STRING -> cell.stringCellValue
                else -> error("Calc!B${r + 1} cached ${cell.cachedFormulaResultType}")
            }
            "Calc!B${r + 1}" to value
        }
    }

    private fun open(file: File, password: String?): PoiBook =
        BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name, password = password)) as PoiBook

    private companion object {
        const val ENV_DIR = "TALLY_ODS_DIR"
        const val PASSWORD = "Tally-ODS-2026"
        const val FORMULAS = "plugin-formulas.ods"
        const val ENCRYPTED = "plugin-formulas-encrypted.ods"
        const val CONVERTED = "plugin-converted.ods"
        val ROUND_TRIPS = listOf("lo-features.ods" to "plugin-roundtrip-lo-features.ods", "excel-features.ods" to "plugin-roundtrip-excel-features.ods")
        val CHART_ROUND_TRIPS = listOf("lo-charts.ods" to "plugin-roundtrip-lo-charts.ods", "excel-charts.ods" to "plugin-roundtrip-excel-charts.ods")
        const val CHARTS = "plugin-charts.ods"
        val CHART_DATA = listOf(
            listOf("Month", "North", "South", "Size"),
            listOf("Jan", 1.0, 5.0, 9.0),
            listOf("Feb", 2.0, 6.0, 10.0),
            listOf("Mar", 3.0, 7.0, 11.0),
            listOf("Apr", 4.0, 8.0, 12.0),
        )
        private const val SERIES = """[{"name":"B1","values":"B2:B5"},{"name":"C1","values":"C2:C5"}]"""
        val CHART_SPECS = listOf(
            "column" to """{"type":"column","title":"column","categories":"A2:A5","series":$SERIES,"anchor":{"from":"F2"}}""",
            "bar" to """{"type":"bar","title":"bar","categories":"A2:A5","series":$SERIES,"stacked":true,"anchor":{"from":"F20"}}""",
            "line" to """{"type":"line","title":"line","categories":"A2:A5","series":$SERIES,"smooth":true,"anchor":{"from":"F38"}}""",
            "area" to """{"type":"area","title":"area","categories":"A2:A5","series":$SERIES,"stacked":"percent","anchor":{"from":"F56"}}""",
            "pie" to """{"type":"pie","title":"pie","categories":"A2:A5","series":[{"name":"B1","values":"B2:B5"}],"anchor":{"from":"P2"}}""",
            "doughnut" to """{"type":"doughnut","title":"doughnut","categories":"A2:A5","series":[{"name":"B1","values":"B2:B5"}],"anchor":{"from":"P20"}}""",
            "scatter" to """{"type":"scatter","title":"scatter","series":[{"name":"C1","x":"B2:B5","values":"C2:C5"}],"anchor":{"from":"P38"}}""",
            "bubble" to """{"type":"bubble","title":"bubble","series":[{"name":"C1","x":"B2:B5","values":"C2:C5","size":"D2:D5"}],"anchor":{"from":"P56"}}""",
            "radar" to """{"type":"radar","title":"radar","categories":"A2:A5","series":$SERIES,"anchor":{"from":"Z2"}}""",
        )
        val FORMULA_ROWS = listOf(
            "SUM(Data!A1:A5)",
            "AVERAGE(Data!C1:C5)",
            "IF(Data!A1>0,\"pos\",\"neg\")",
            "Data!B1&\"-\"&Data!B2",
            "CONCATENATE(\"x\",Data!A2)",
            "VLOOKUP(3,Data!A1:C5,3,FALSE)",
            "INDEX(Data!C1:C5,MATCH(\"d\",Data!B1:B5,0))",
            "'My Data'!A1*2",
            "ROUND(10/3,2)",
            "COUNTIF(Data!C1:C5,\">25\")",
            "SUMIF(Data!A1:A5,\">2\",Data!C1:C5)",
            "IFERROR(1/0,\"div\")",
            "AND(TRUE,NOT(FALSE))",
            "SUM(Data!\$A\$1:\$A\$3)",
            "Data!C2*50%",
            "DATE(2026,11,20)",
            "LEN(\"中文text\")",
            "MAX(Data!A1:A5,Data!C1)",
            "SUMPRODUCT(Data!A1:A5,Data!C1:C5)",
            "\"say \"\"hi\"\"\"",
            "SUM(Data!A:A)",
            "ISBLANK(Data!D1)",
            "(-Data!A2)^2+MOD(7,3)",
            "Data!A1<>Data!A2",
            "UPPER(Data!B3)&LOWER(\"X\")",
        )
    }

}

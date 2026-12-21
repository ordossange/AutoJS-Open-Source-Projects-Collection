package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillTestSupport.Companion.set
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.XlsxFixtures
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.io.FileInputStream

/**
 * Writes the filled workbooks of roadmap P9.2 - P9.4 that Excel and LibreOffice recalculate (`.python/fill_office_check.py`):
 * an invoice (xlsx and xls), a block of two rows, an empty array, 1,000 items, orders with their lines, a monthly cross
 * tab, conditional sections, one payslip sheet per person and two cross-format outputs, each through [FillRun.run] with
 * `evaluate` on. `checks.json` lists every formula cell with the value POI evaluated, which the script compares with the
 * value after the office program recalculated. Runs only when the environment variable `TALLY_FILL_OFFICE_DIR` names the
 * output directory, so ordinary test runs skip it:
 * `$env:TALLY_FILL_OFFICE_DIR='<dir>'; .\gradlew.bat :app:testDebugUnitTest --tests '*FillOfficeSamplesTest*'`, then
 * `py -3.12 -I .python/fill_office_check.py <dir>`.
 * zh-CN: 写出路线图 P9.2 - P9.4 的填充结果, 供 Excel 与 LibreOffice 重算 (`.python/fill_office_check.py`): 发票 (xlsx 与 xls), 两行的块,
 * 空数组, 1000 项, 订单含明细, 月度交叉表, 条件段, 每人一张工资条, 以及两个跨格式输出, 均经 [FillRun.run] 且开启 `evaluate`.
 * `checks.json` 列出每个公式单元格及 POI 求得的值, 由脚本与办公软件重算后的值比较. 只在环境变量 `TALLY_FILL_OFFICE_DIR` 指定输出目录时
 * 运行, 平常的测试运行会跳过它.
 */
class FillOfficeSamplesTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun writeTheFilledSamplesForTheOfficePrograms() {
        val target = System.getenv(ENV_DIR)
        assumeTrue("set $ENV_DIR to write the fill samples", !target.isNullOrBlank())
        val directory = File(target!!).apply { mkdirs() }
        val checks = JSONObject()
        fun sample(name: String, format: String, data: Map<String, Any?>, to: String = format, build: (Workbook) -> Unit) {
            val workbook = XlsxFixtures.newWorkbook(format)
            build(workbook)
            val template = temp.newFolder().resolve("template.$format").apply { writeBytes(XlsxFixtures.bytes(workbook)) }
            val output = File(directory, "$name.$to")
            val request = FillRun.Request.of(XlsxOptions(MapValues(mapOf(XlsxContract.KEY_FORMAT to to, XlsxContract.KEY_DATA to JSONObject(data).toString()))))
            val result = output.outputStream().use { out ->
                FillRun.run(template, template.name, request, { error("inline data") }, { error("no images") }, out, temp.newFolder())
            }
            assertEquals(name, to, result["format"])
            val cells = formulaValues(output, to)
            assertTrue("$name has formulas", cells.length() > 0)
            checks.put(output.name, JSONObject().put("cells", cells))
        }
        val firstSheet = { build: (Workbook, Sheet) -> Unit -> { workbook: Workbook -> build(workbook, workbook.createSheet("Sheet1")) } }

        // P9.2. zh-CN: P9.2.
        sample("invoice", XlsxContract.FORMAT_XLSX, mapOf("no" to "INV-7", "items" to items(3)), build = firstSheet(::invoice))
        sample("invoice", XlsxContract.FORMAT_XLS, mapOf("no" to "INV-7", "items" to items(3)), build = firstSheet(::invoice))
        sample("two-rows", XlsxContract.FORMAT_XLSX, mapOf("people" to (1..3).map { mapOf("name" to "P$it", "qty" to it.toDouble(), "mail" to "p$it@x") }), build = firstSheet { _, sheet ->
            set(sheet, "A1", "Name")
            set(sheet, "A2", "{{#people}}{{name}}")
            set(sheet, "B2", "{{qty}}")
            set(sheet, "A3", "Mail {{mail}}")
            set(sheet, "B3", "{{/people}}")
            set(sheet, "C2", "=B2*2")
            set(sheet, "A4", "Total")
            set(sheet, "B4", "=SUM(B2:B3)")
            set(sheet, "C4", "=SUM(C2:C3)")
        })
        sample("empty", XlsxContract.FORMAT_XLSX, mapOf("no" to "0", "items" to emptyList<Any>()), build = firstSheet(::invoice))
        sample("thousand", XlsxContract.FORMAT_XLSX, mapOf("no" to "1k", "items" to items(1_000)), build = firstSheet(::invoice))

        // P9.3. zh-CN: P9.3.
        val orders = listOf(
            mapOf("id" to "1", "note" to "gift", "lines" to listOf(mapOf("sku" to "a", "qty" to 1.0), mapOf("sku" to "b", "qty" to 2.0))),
            mapOf("id" to "2", "lines" to listOf(mapOf("sku" to "c", "qty" to 5.0))),
        )
        sample("orders", XlsxContract.FORMAT_XLSX, mapOf("orders" to orders), build = firstSheet(::orders))
        sample("orders", XlsxContract.FORMAT_XLS, mapOf("orders" to orders), build = firstSheet(::orders))
        val cross = mapOf(
            "months" to listOf("Jan", "Feb", "Mar"),
            "products" to listOf(mapOf("name" to "A", "sales" to listOf(1.0, 2.0, 3.0)), mapOf("name" to "B", "sales" to listOf(4.0, 5.0, 6.0))),
        )
        sample("cross", XlsxContract.FORMAT_XLSX, cross, build = firstSheet(::crossTab))
        sample("cross", XlsxContract.FORMAT_XLS, cross, build = firstSheet(::crossTab))
        sample("sections", XlsxContract.FORMAT_XLSX, mapOf("vip" to false, "amount" to 40.0), build = firstSheet { _, sheet ->
            set(sheet, "A1", "{{?vip}}Discount")
            set(sheet, "B1", "=B3*0.1")
            set(sheet, "C1", "{{/vip}}")
            set(sheet, "A2", "{{^vip}}Fee")
            set(sheet, "B2", 5.0)
            set(sheet, "C2", "{{/vip}}")
            set(sheet, "A3", "Amount")
            set(sheet, "B3", "{{amount}}")
            set(sheet, "A4", "Due")
            set(sheet, "B4", "=B3+SUM(B1:B2)")
        })
        val staff = listOf(
            mapOf("name" to "Ann", "items" to listOf(mapOf("label" to "Base", "amount" to 100.0), mapOf("label" to "Bonus", "amount" to 20.0))),
            mapOf("name" to "Bob", "items" to listOf(mapOf("label" to "Base", "amount" to 90.0), mapOf("label" to "Bonus", "amount" to 10.0), mapOf("label" to "Extra", "amount" to 5.0))),
        )
        sample("payslips", XlsxContract.FORMAT_XLSX, mapOf("staff" to staff)) { workbook ->
            val sheet = workbook.createSheet("{{#staff}}{{name}}")
            set(sheet, "A1", "{{name}}")
            set(sheet, "A3", "{{#items}}{{label}}")
            set(sheet, "B3", "{{amount}}{{/items}}")
            set(sheet, "A4", "Total")
            set(sheet, "B4", "=SUM(B3:B3)")
            set(workbook.createSheet("Summary"), "A1", "='{{#staff}}{{name}}'!B4")
        }

        // P9.4 cross-format outputs. zh-CN: P9.4 跨格式输出.
        sample("invoice-from-xls", XlsxContract.FORMAT_XLS, mapOf("no" to "X", "items" to items(4)), to = XlsxContract.FORMAT_XLSX, build = firstSheet(::invoice))
        sample("invoice-from-xlsm", XlsxContract.FORMAT_XLSM, mapOf("no" to "Y", "items" to items(4)), to = XlsxContract.FORMAT_XLSX, build = firstSheet(::invoice))

        File(directory, "checks.json").writeText(JSONObject().put("producer", "FillOfficeSamplesTest").put("files", checks).toString(1), Charsets.UTF_8)
    }

    private fun invoice(workbook: Workbook, sheet: Sheet) {
        set(sheet, "A1", "Invoice {{no}}")
        set(sheet, "A3", "Item")
        set(sheet, "B3", "Qty")
        set(sheet, "C3", "Price")
        set(sheet, "D3", "Amount")
        set(sheet, "A4", "{{#items}}{{name}}")
        set(sheet, "B4", "{{qty}}")
        set(sheet, "C4", "{{price}}{{/items}}")
        set(sheet, "D4", "=B4*C4")
        set(sheet, "C5", "Total")
        set(sheet, "D5", "=SUM(D4:D4)")
        set(sheet, "C6", "Tax")
        set(sheet, "D6", "=ROUND(D5*0.1,2)")
        set(sheet, "C7", "Average")
        // POI writes Excel 2007+ functions such as IFERROR into xls as add-in calls that Excel (#NAME?) and LibreOffice
        // (#ADDIN?) do not recognize, even without filling (Q168), so the xls template spells the guard with BIFF8 functions.
        // zh-CN: POI 把 IFERROR 等 Excel 2007 起的函数作为加载项调用写进 xls, 即使不填充, Excel (#NAME?) 与 LibreOffice (#ADDIN?)
        // 也不认 (Q168), 所以 xls 模板用 BIFF8 已有的函数写这个保护.
        set(sheet, "D7", if (workbook is HSSFWorkbook) "=IF(COUNT(D4:D4)=0,0,AVERAGE(D4:D4))" else "=IFERROR(AVERAGE(D4:D4),0)")
    }

    private fun orders(@Suppress("UNUSED_PARAMETER") workbook: Workbook, sheet: Sheet) {
        set(sheet, "A3", "{{#orders}}Order {{id}}")
        set(sheet, "A4", "{{?note}}Note {{note}}")
        set(sheet, "B4", "{{/note}}")
        set(sheet, "A5", "{{#lines}}{{sku}}")
        set(sheet, "B5", "{{qty}}{{/lines}}")
        set(sheet, "A6", "Subtotal")
        set(sheet, "B6", "=SUM(B5:B5)")
        set(sheet, "C6", "{{/orders}}")
        set(sheet, "A7", "Total")
        set(sheet, "B7", "=SUMIF(A3:A6,\"Subtotal\",B3:B6)")
        set(sheet, "C7", "=COUNTA(A3:A6)")
    }

    private fun crossTab(@Suppress("UNUSED_PARAMETER") workbook: Workbook, sheet: Sheet) {
        set(sheet, "A1", "Product")
        set(sheet, "B1", "{{>months}}{{.}}{{/months}}")
        set(sheet, "C1", "Total")
        set(sheet, "A2", "{{#products}}{{name}}")
        set(sheet, "B2", "{{>sales}}{{.}}{{/sales}}{{/products}}")
        set(sheet, "C2", "=SUM(B2:B2)")
        set(sheet, "A3", "Total")
        set(sheet, "B3", "=SUM(B2:B2)")
        set(sheet, "C3", "=SUM(C2:C2)")
    }

    private fun items(count: Int): List<Map<String, Any>> =
        (1..count).map { mapOf("name" to "Item $it", "qty" to ((it - 1) % 5 + 1).toDouble(), "price" to 1.25 + it % 3) }

    /** Every formula cell of [file] as `Sheet!A1` -> the value POI cached. zh-CN: [file] 的每个公式单元格 -> POI 缓存的值. */
    private fun formulaValues(file: File, format: String): JSONObject {
        val cells = JSONObject()
        val workbook: Workbook = FileInputStream(file).use { if (format == XlsxContract.FORMAT_XLS) HSSFWorkbook(it) else XSSFWorkbook(it) }
        workbook.use {
            for (sheet in it) {
                for (row in sheet) {
                    for (cell in row) {
                        if (cell.cellType != CellType.FORMULA) continue
                        val ref = "${sheet.sheetName}!${CellReference(cell.rowIndex, cell.columnIndex).formatAsString()}"
                        when (cell.cachedFormulaResultType) {
                            CellType.NUMERIC -> cells.put(ref, cell.numericCellValue)
                            CellType.STRING -> cells.put(ref, cell.stringCellValue)
                            CellType.BOOLEAN -> cells.put(ref, cell.booleanCellValue)
                            else -> error("$ref in ${file.name} has no cached value (${cell.cachedFormulaResultType})")
                        }
                    }
                }
            }
        }
        return cells
    }

    private companion object {
        const val ENV_DIR = "TALLY_FILL_OFFICE_DIR"
    }

}

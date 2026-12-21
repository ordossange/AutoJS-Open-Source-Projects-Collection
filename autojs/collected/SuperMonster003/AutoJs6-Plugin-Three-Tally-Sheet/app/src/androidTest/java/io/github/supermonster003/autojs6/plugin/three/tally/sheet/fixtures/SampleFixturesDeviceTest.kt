package io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures

import android.content.Context
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.fasterxml.aalto.stax.InputFactoryImpl
import com.fasterxml.aalto.stax.OutputFactoryImpl
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.PoiRuntime
import io.github.supermonster003.shaded.javax.xml.stream.XMLInputFactory
import io.github.supermonster003.shaded.javax.xml.stream.XMLOutputFactory
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

/**
 * The committed samples (`samples/fixtures/`, packaged as androidTest assets) on a device (roadmap P0.4): the shaded POI
 * opens the xls and xlsx samples with the same cells, the csv / tsv samples hold the same header, and the process wide
 * configuration of [PoiRuntime] is in effect (the aalto StAX factories, SXSSF temporary files under `cache/poifiles`).
 * The engine tests of roadmap P2 build on this.
 * zh-CN: 已提交样例 (`samples/fixtures/`, 作为 androidTest 资产打包) 的设备验证 (路线图 P0.4): 重定位后的 POI 打开 xls 与
 * xlsx 样例, 单元格一致; csv / tsv 样例的表头相同; [PoiRuntime] 的进程级配置生效 (aalto StAX 工厂, SXSSF 临时文件位于
 * `cache/poifiles`). 路线图 P2 的引擎测试以此为基础.
 */
@RunWith(AndroidJUnit4::class)
class SampleFixturesDeviceTest {

    private val testContext: Context
        get() = InstrumentationRegistry.getInstrumentation().context

    private val targetContext: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private fun asset(name: String): ByteArray = testContext.assets.open(name).use { it.readBytes() }

    private fun open(name: String): Workbook = testContext.assets.open(name).use { input ->
        if (name.endsWith(".xls")) HSSFWorkbook(input) else XSSFWorkbook(input)
    }

    /** Sheet name to rows of `type:value` cells, as `WorkbookSnapshot` of the JVM tests. zh-CN: 工作表名到 `类型:值` 单元格行, 同 JVM 测试的 `WorkbookSnapshot`. */
    private fun snapshot(workbook: Workbook): List<Pair<String, List<List<String?>>>> = workbook.map { sheet ->
        sheet.sheetName to (0..sheet.lastRowNum).map { r ->
            val row = sheet.getRow(r) ?: return@map emptyList()
            (0 until row.lastCellNum.coerceAtLeast(0)).map { c -> row.getCell(c)?.let(::cell) }
        }
    }

    private fun cell(cell: Cell): String? = when (cell.cellType) {
        CellType.BLANK -> null
        CellType.FORMULA -> "f:${cell.cellFormula}=" + value(cell, cell.cachedFormulaResultType)
        else -> value(cell, cell.cellType)
    }

    private fun value(cell: Cell, type: CellType): String = when (type) {
        CellType.STRING -> "s:${cell.stringCellValue}"
        CellType.BOOLEAN -> "b:${cell.booleanCellValue}"
        CellType.ERROR -> "e:${cell.errorCellValue}"
        CellType.NUMERIC -> (if (DateUtil.isCellDateFormatted(cell)) "d:" else "n:") + cell.numericCellValue
        else -> "?:$type"
    }

    @Test
    fun xlsAndXlsxSamplesHoldTheSameCells() {
        mapOf("minimal" to listOf("Sales"), "multi-sheet" to listOf("Sales", "Notes", "Numbers")).forEach { (name, sheets) ->
            val xlsx = open("$name.xlsx").use(::snapshot)
            val xls = open("$name.xls").use(::snapshot)
            assertEquals(name, sheets, xlsx.map { it.first })
            assertEquals(name, xlsx, xls)
        }
        val sales = open("minimal.xlsx").use(::snapshot).single().second
        assertEquals(listOf("s:Item", "s:Quantity", "s:Price", "s:Paid", "s:Date"), sales.first())
        assertEquals(listOf("s:Apple", "n:12.0", "n:3.5", "b:true", "d:45000.0"), sales[1])
        assertEquals("f:SUM(B2:B4)=n:50.0", sales.last()[1])
    }

    @Test
    fun delimitedSamplesHoldTheHeaderOfTheWorkbooks() {
        val crlf = 13.toChar().toString() + 10.toChar()
        val csv = asset("sales.csv").toString(Charsets.UTF_8).split(crlf)
        val tsv = asset("sales.tsv").toString(Charsets.UTF_8).split(crlf)
        assertEquals(listOf("Item", "Quantity", "Price", "Paid", "Date"), csv.first().split(","))
        assertEquals(csv.map { it.split(",") }, tsv.map { it.split(9.toChar()) })
        assertEquals("rows and the empty field after the last CRLF", 6, csv.size)
    }

    @Test
    fun poiRuntimeIsInstalledInThePluginProcess() {
        assertEquals(InputFactoryImpl::class.java, XMLInputFactory.newInstance()::class.java)
        assertEquals(OutputFactoryImpl::class.java, XMLOutputFactory.newInstance()::class.java)

        val temp = PoiRuntime.tempDirectory(targetContext)
        val output = File(targetContext.cacheDir, "device-streaming.xlsx")
        val rows = 2_000
        val started = System.nanoTime()
        SXSSFWorkbook(100).use { workbook ->
            val sheet = workbook.createSheet("Big")
            repeat(rows) { r ->
                val row = sheet.createRow(r)
                row.createCell(0).setCellValue(r.toDouble())
                row.createCell(1).setCellValue("row $r")
                row.createCell(2).cellFormula = "A${r + 1}*2"
            }
            // Rows beyond the window are flushed to a temporary file of POI. zh-CN: 超出窗口的行写入 POI 的临时文件.
            val flushed = temp.listFiles().orEmpty().filter { it.name.startsWith("poi-sxssf-sheet") }
            assertTrue("SXSSF temporary files under $temp: ${temp.listFiles()?.map { it.name }}", flushed.isNotEmpty())
            output.outputStream().use(workbook::write)
        }
        val elapsed = (System.nanoTime() - started) / 1_000_000
        XSSFWorkbook(output).use { workbook ->
            val sheet = workbook.getSheet("Big")
            assertEquals(rows - 1, sheet.lastRowNum)
            assertEquals("row ${rows - 1}", sheet.getRow(rows - 1).getCell(1).stringCellValue)
            assertEquals("A${rows}*2", sheet.getRow(rows - 1).getCell(2).cellFormula)
        }
        println("PASS streaming write: $rows rows, ${output.length() / 1024} KiB, $elapsed ms")
        output.delete()
    }

}

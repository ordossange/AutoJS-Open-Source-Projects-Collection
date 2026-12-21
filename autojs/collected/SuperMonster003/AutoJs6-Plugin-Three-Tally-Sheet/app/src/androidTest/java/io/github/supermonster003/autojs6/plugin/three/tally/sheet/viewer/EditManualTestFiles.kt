package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.DataValidation
import org.apache.poi.ss.usermodel.DataValidationConstraint
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.usermodel.IndexedColors
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellRangeAddressList
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.Assert.assertEquals
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.nio.charset.Charset

/**
 * Writes the files of the manual editor test (roadmap P3.2, P3.3, E4: editing, sheets, styles and saving on API 31 / 35)
 * into the directory `edit-test` of the plugin's external files, where `.python/device_edit_manual_files.py` copies them
 * to the shared Download directory and opens them in the viewer:
 * - `edit.xlsx` and `edit.xls`: sheet Data (30 orders, header row frozen, number / date formats, a formula column, a total,
 *   a list validation (Open / Done / Hold), a whole number validation that stops (Qty 1 - 100) and a decimal one that only
 *   warns (Price >= 0)), sheet Summary (formulas over Data) and an empty sheet;
 * - `semicolon.csv`: UTF-8 with a BOM, `;` delimited, CRLF line ends, leading zeros and non-ASCII text;
 * - `gbk.csv`: GBK encoded, `,` delimited, LF line ends, Chinese text;
 * - `big.csv`: about 21 MB (over the editor's 20 MB limit: the viewer opens it, the editor shows the reason).
 * Runs only with the instrumentation argument `tallyEditFiles true`.
 * zh-CN: 把编辑器手测 (路线图 P3.2, P3.3, E4: 在 API 31 / 35 上编辑, 工作表操作, 样式与保存) 的文件写到插件外部文件目录的 `edit-test` 下,
 * `.python/device_edit_manual_files.py` 再把它们复制到共享的 Download 目录并在查看器中打开: `edit.xlsx` 与 `edit.xls`: 工作表 Data
 * (30 条订单, 冻结表头行, 数字 / 日期格式, 公式列, 合计, 列表有效性 (Open / Done / Hold), 阻止输入的整数有效性 (Qty 1 - 100) 与只警告的小数有效性
 * (Price >= 0)), 工作表 Summary (引用 Data 的公式) 与一个空工作表; `semicolon.csv`: 带 BOM 的 UTF-8, `;` 分隔, CRLF 换行, 含前导零与非 ASCII 文本;
 * `gbk.csv`: GBK 编码, `,` 分隔, LF 换行, 含中文; `big.csv`: 约 21 MB (超过编辑器的 20 MB 上限: 查看器能打开, 编辑器显示原因).
 * 只在仪器参数 `tallyEditFiles true` 时运行.
 */
@RunWith(AndroidJUnit4::class)
class EditManualTestFiles {

    private val context: Context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun onlyOnRequest() {
        assumeTrue("pass -e $ARGUMENT true to write the manual edit test files", InstrumentationRegistry.getArguments().getString(ARGUMENT) == "true")
    }

    @Test
    fun writeManualEditFiles() {
        val directory = File(context.getExternalFilesDir(null), DIRECTORY).apply {
            deleteRecursively()
            mkdirs()
        }
        writeBook(XSSFWorkbook(), File(directory, "edit.xlsx"))
        writeBook(HSSFWorkbook(), File(directory, "edit.xls"))
        writeSemicolon(File(directory, "semicolon.csv"))
        writeGbk(File(directory, "gbk.csv"))
        LargeFiles.writeCsv(File(directory, "big.csv"), BIG_CSV_BYTES)
        val names = directory.list().orEmpty().sorted()
        assertEquals(listOf("big.csv", "edit.xls", "edit.xlsx", "gbk.csv", "semicolon.csv"), names)
        Log.i(TAG, names.joinToString { "$it ${File(directory, it).length()}" })
    }

    private fun writeBook(workbook: Workbook, file: File) {
        workbook.use {
            val formats = workbook.createDataFormat()
            val header = workbook.createCellStyle().apply {
                setFont(workbook.createFont().apply { bold = true })
                fillForegroundColor = IndexedColors.PALE_BLUE.index
                fillPattern = FillPatternType.SOLID_FOREGROUND
                alignment = HorizontalAlignment.CENTER
            }
            val money = workbook.createCellStyle().apply { dataFormat = formats.getFormat("#,##0.00") }
            val date = workbook.createCellStyle().apply { dataFormat = formats.getFormat("yyyy-mm-dd") }

            val data = workbook.createSheet("Data")
            data.createRow(0).apply {
                TITLES.forEachIndexed { c, title -> createCell(c).apply { setCellValue(title); cellStyle = header } }
            }
            for (r in 1..ROWS) {
                val row = data.createRow(r)
                row.createCell(0).setCellValue(r.toDouble())
                row.createCell(1).setCellValue(if (r % 3 == 0) "${ITEMS[r % ITEMS.size]} $r" else "Item $r")
                row.createCell(2).setCellValue(((r * 7) % 20 + 1).toDouble())
                row.createCell(3).apply { setCellValue(r * 1.25); cellStyle = money }
                row.createCell(4).apply { cellFormula = "C${r + 1}*D${r + 1}"; cellStyle = money }
                row.createCell(5).apply { setCellValue(45900.0 + r); cellStyle = date }
                row.createCell(6).setCellValue(STATUS[r % STATUS.size])
                if (r % 5 == 0) row.createCell(7).setCellValue("Note $r")
            }
            data.createRow(ROWS + 2).apply {
                createCell(3).setCellValue("Total")
                createCell(4).apply { cellFormula = "SUM(E2:E${ROWS + 1})"; cellStyle = money }
            }
            intArrayOf(8, 16, 8, 12, 12, 12, 10, 16).forEachIndexed { c, chars -> data.setColumnWidth(c, chars * 256) }
            data.createFreezePane(0, 1)
            validations(data)

            val summary = workbook.createSheet("Summary")
            summary.createRow(0).apply {
                createCell(0).setCellValue("Total")
                createCell(1).apply { cellFormula = "SUM(Data!E2:E${ROWS + 1})"; cellStyle = money }
            }
            summary.createRow(1).apply {
                createCell(0).setCellValue("Done")
                createCell(1).cellFormula = "COUNTIF(Data!G2:G${ROWS + 1},\"Done\")"
            }
            summary.setColumnWidth(0, 12 * 256)
            summary.setColumnWidth(1, 14 * 256)
            workbook.createSheet("Empty")
            workbook.creationHelper.createFormulaEvaluator().evaluateAll()
            file.outputStream().use { workbook.write(it) }
        }
    }

    private fun validations(sheet: Sheet) {
        val helper = sheet.dataValidationHelper
        fun add(constraint: DataValidationConstraint, column: Int, style: Int, title: String, message: String) {
            val validation = helper.createValidation(constraint, CellRangeAddressList(1, ROWS, column, column))
            validation.errorStyle = style
            validation.showErrorBox = true
            validation.createErrorBox(title, message)
            sheet.addValidationData(validation)
        }
        add(helper.createExplicitListConstraint(STATUS), 6, DataValidation.ErrorStyle.STOP, "Status", "Choose Open, Done or Hold.")
        add(
            helper.createIntegerConstraint(DataValidationConstraint.OperatorType.BETWEEN, "1", "100"), 2,
            DataValidation.ErrorStyle.STOP, "Qty", "Qty must be a whole number from 1 to 100.",
        )
        add(
            helper.createDecimalConstraint(DataValidationConstraint.OperatorType.GREATER_OR_EQUAL, "0", null), 3,
            DataValidation.ErrorStyle.WARNING, "Price", "Price is usually not negative.",
        )
    }

    private fun writeSemicolon(file: File) {
        val out = StringBuilder("code;name;amount\r\n")
        for (r in 1..20) {
            val name = when (r % 3) {
                0 -> text(0x4E2D, 0x6587) + " $r"
                1 -> "caf" + 233.toChar() + " $r"
                else -> "item $r"
            }
            out.append(r.toString().padStart(3, '0')).append(';').append(name).append(';').append(r * 1.5).append("\r\n")
        }
        file.writeBytes(byteArrayOf(0xEF.toByte(), 0xBB.toByte(), 0xBF.toByte()) + out.toString().toByteArray(Charsets.UTF_8))
    }

    private fun writeGbk(file: File) {
        val cities = listOf(text(0x5317, 0x4EAC), text(0x4E0A, 0x6D77), text(0x5E7F, 0x5DDE))
        val out = StringBuilder("id,city,note\n")
        for (r in 1..20) out.append(r).append(',').append(cities[r % cities.size]).append(',').append(text(0x6D4B, 0x8BD5)).append(' ').append(r).append('\n')
        file.writeBytes(out.toString().toByteArray(Charset.forName("GBK")))
    }

    private fun text(vararg codes: Int): String = String(codes, 0, codes.size)

    private companion object {

        const val TAG = "EditManualTestFiles"

        const val ARGUMENT = "tallyEditFiles"

        const val DIRECTORY = "edit-test"

        const val ROWS = 30

        const val BIG_CSV_BYTES = 21L * 1024 * 1024

        val TITLES = listOf("No", "Item", "Qty", "Price", "Total", "Date", "Status", "Note")

        val STATUS = arrayOf("Open", "Done", "Hold")

        val ITEMS = listOf("Pen", "Notebook", "Paper", "Stapler")

    }

}

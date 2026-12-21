package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.apache.poi.common.usermodel.HyperlinkType
import org.apache.poi.poifs.crypt.EncryptionInfo
import org.apache.poi.poifs.crypt.EncryptionMode
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.apache.poi.ss.usermodel.BorderStyle
import org.apache.poi.ss.usermodel.ComparisonOperator
import org.apache.poi.ss.usermodel.FillPatternType
import org.apache.poi.ss.usermodel.Font
import org.apache.poi.ss.usermodel.HorizontalAlignment
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.xssf.usermodel.XSSFColor
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.junit.Assert.assertEquals
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream

/**
 * Writes the files of the manual viewer test (roadmap P3.1, E4: scrolling, freeze, sort and search on API 31 / 35) into
 * the directory `manual-test` of the plugin's external files, where `.python/device_viewer_manual_files.py` opens them in
 * the viewer with a VIEW intent (the plugin reads its own external files without a storage permission):
 * - `orders.xlsx`: sheet Orders (400 rows by 21 columns, header row and two columns frozen, number / date / percent formats,
 *   Chinese and Latin text, a mixed column for sorting, leading zero codes, links, a comment, long notes, formulas,
 *   conditional formats), Summary (merged title, formulas), a hidden sheet, Wide (300 rows by 100 columns, two rows and one
 *   column frozen) and an empty sheet;
 * - `locked.xlsx`: the same workbook encrypted (agile) with the password `open`;
 * - `text.csv`: 300 rows with leading zeros, Chinese text, quoted commas and line breaks;
 * - `large-1m.xlsx`: 1,000,000 cells (50,000 rows by 20 columns, the full load limit);
 * - `paged.csv`: about 20 MB (paged display, D95).
 * Runs only with the instrumentation argument `tallyManualFiles true`.
 * zh-CN: 把查看器手测 (路线图 P3.1, E4: 在 API 31 / 35 上滚动, 冻结, 排序与搜索) 的文件写到插件外部文件目录的 `manual-test` 下,
 * `.python/device_viewer_manual_files.py` 再以 VIEW intent 在查看器中打开它们 (插件读自己的外部文件不需要存储权限):
 * `orders.xlsx`: 工作表 Orders (400 行 x 21 列, 冻结表头行与两列, 数字 / 日期 / 百分比格式, 中英文文本, 用于排序的混合列, 前导零编码, 链接,
 * 批注, 长备注, 公式, 条件格式), Summary (合并的标题, 公式), 一个隐藏工作表, Wide (300 行 x 100 列, 冻结两行一列) 与一个空工作表;
 * `locked.xlsx`: 同一工作簿以密码 `open` 加密 (agile); `text.csv`: 300 行, 含前导零, 中文, 带引号的逗号与换行; `large-1m.xlsx`:
 * 100 万单元格 (50000 行 x 20 列, 即整载上限); `paged.csv`: 约 20 MB (分页显示, D95). 只在仪器参数 `tallyManualFiles true` 时运行.
 */
@RunWith(AndroidJUnit4::class)
class ViewerManualTestFiles {

    private val context: Context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun onlyOnRequest() {
        assumeTrue("pass -e $ARGUMENT true to write the manual test files", InstrumentationRegistry.getArguments().getString(ARGUMENT) == "true")
    }

    @Test
    fun writeManualTestFiles() {
        val directory = File(context.getExternalFilesDir(null), DIRECTORY).apply {
            deleteRecursively()
            mkdirs()
        }
        val orders = ByteArrayOutputStream().also { writeOrders(it) }.toByteArray()
        File(directory, "orders.xlsx").writeBytes(orders)
        POIFSFileSystem().use { fs ->
            val encryptor = EncryptionInfo(EncryptionMode.agile).encryptor
            encryptor.confirmPassword(PASSWORD)
            encryptor.getDataStream(fs).use { it.write(orders) }
            FileOutputStream(File(directory, "locked.xlsx")).use { fs.writeFilesystem(it) }
        }
        writeText(File(directory, "text.csv"))
        LargeFiles.writeWorkbook(File(directory, "large-1m.xlsx"), LARGE_ROWS)
        LargeFiles.writeCsv(File(directory, "paged.csv"), PAGED_CSV_BYTES)
        val names = directory.list().orEmpty().sorted()
        assertEquals(listOf("large-1m.xlsx", "locked.xlsx", "orders.xlsx", "paged.csv", "text.csv"), names)
        Log.i(TAG, names.joinToString { "$it ${File(directory, it).length()}" })
    }

    private fun writeOrders(out: ByteArrayOutputStream) {
        XSSFWorkbook().use { workbook ->
            val formats = workbook.createDataFormat()
            val header = workbook.createCellStyle().apply {
                setFont(workbook.createFont().apply { bold = true })
                setFillForegroundColor(XSSFColor(byteArrayOf(0xDD.toByte(), 0xEB.toByte(), 0xF7.toByte()), null))
                fillPattern = FillPatternType.SOLID_FOREGROUND
                borderBottom = BorderStyle.MEDIUM
                alignment = HorizontalAlignment.CENTER
            }
            val date = workbook.createCellStyle().apply { dataFormat = formats.getFormat("yyyy-mm-dd") }
            val money = workbook.createCellStyle().apply { dataFormat = formats.getFormat("#,##0.00") }
            val percent = workbook.createCellStyle().apply { dataFormat = formats.getFormat("0.0%") }
            val linkStyle = workbook.createCellStyle().apply {
                setFont(workbook.createFont().apply { underline = Font.U_SINGLE; setColor(XSSFColor(byteArrayOf(0x05, 0x63, 0xC1.toByte()), null)) })
            }

            val orders = workbook.createSheet("Orders")
            val titles = listOf("No", "Customer", "City", "Date", "Qty", "Price", "Total", "Rate", "Paid", "Code", "Mixed", "Link", "Note") +
                List(8) { "Q${it + 1}" }
            orders.createRow(0).apply {
                heightInPoints = 24f
                titles.forEachIndexed { c, title -> createCell(c).apply { setCellValue(title); cellStyle = header } }
            }
            for (r in 1..ORDER_ROWS) {
                val row = orders.createRow(r)
                row.createCell(0).setCellValue(r.toDouble())
                row.createCell(1).setCellValue("${CUSTOMERS[r % CUSTOMERS.size]} $r")
                row.createCell(2).setCellValue(CITIES[r % CITIES.size])
                row.createCell(3).apply { setCellValue(45000.0 + (r * 37) % 700); cellStyle = date }
                row.createCell(4).setCellValue(((r * 13) % 50 + 1).toDouble())
                row.createCell(5).apply { setCellValue((r * 977 % 500_000) / 100.0); cellStyle = money }
                row.createCell(6).apply { cellFormula = "E${r + 1}*F${r + 1}"; cellStyle = money }
                row.createCell(7).apply { setCellValue((r * 31 % 1000) / 1000.0); cellStyle = percent }
                row.createCell(8).setCellValue(r % 3 != 0)
                row.createCell(9).setCellValue((r * 53 % 10_000).toString().padStart(6, '0'))
                when (r % 6) {
                    0 -> row.createCell(10).setCellValue((r % 17).toDouble())
                    1 -> row.createCell(10).setCellValue(MIXED_TEXT[r % MIXED_TEXT.size])
                    2 -> Unit
                    3 -> row.createCell(10).setCellValue(r % 4 == 1)
                    4 -> row.createCell(10).cellFormula = "1/0"
                    else -> row.createCell(10).setCellValue("00${r % 100}")
                }
                if (r % 10 == 1) {
                    row.createCell(11).apply {
                        setCellValue("order $r")
                        hyperlink = workbook.creationHelper.createHyperlink(HyperlinkType.URL).apply { address = "https://example.com/order/$r" }
                        cellStyle = linkStyle
                    }
                }
                if (r % 7 == 0) row.createCell(12).setCellValue(LONG_NOTE + r)
                for (q in 0 until 8) {
                    row.createCell(13 + q).apply { setCellValue(((r * 101 + q * 37) % 100_000) / 10.0); cellStyle = money }
                }
            }
            val comment = orders.createDrawingPatriarch().createCellComment(workbook.creationHelper.createClientAnchor().apply {
                row1 = 1; setCol1(1); row2 = 4; setCol2(4)
            })
            comment.string = workbook.creationHelper.createRichTextString("VIP customer, call before delivery")
            comment.author = "3-Tally"
            orders.getRow(1).getCell(1).cellComment = comment
            orders.createFreezePane(2, 1)
            orders.setColumnWidth(12, 60 * 256)
            val rules = orders.sheetConditionalFormatting
            rules.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("G2:G${ORDER_ROWS + 1}")),
                rules.createConditionalFormattingColorScaleRule().apply {
                    // POI adds the three color slots without values; set red, yellow and green as Excel does.
                    // zh-CN: POI 只加了三个空的颜色槽, 按 Excel 的默认填上红, 黄, 绿.
                    colorScaleFormatting.setColors(arrayOf(
                        XSSFColor(byteArrayOf(0xF8.toByte(), 0x69, 0x6B), null),
                        XSSFColor(byteArrayOf(0xFF.toByte(), 0xEB.toByte(), 0x84.toByte()), null),
                        XSSFColor(byteArrayOf(0x63, 0xBE.toByte(), 0x7B), null),
                    ))
                })
            rules.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("E2:E${ORDER_ROWS + 1}")),
                rules.createConditionalFormattingRule(XSSFColor(byteArrayOf(0x63, 0x8E.toByte(), 0xC6.toByte()), null)))
            rules.addConditionalFormatting(arrayOf(CellRangeAddress.valueOf("H2:H${ORDER_ROWS + 1}")),
                rules.createConditionalFormattingRule(ComparisonOperator.GT, "0.8").apply {
                    createFontFormatting().apply { setFontColor(XSSFColor(byteArrayOf(0xC0.toByte(), 0, 0), null)); setFontStyle(false, true) }
                })

            val summary = workbook.createSheet("Summary")
            summary.createRow(0).apply {
                heightInPoints = 30f
                createCell(0).apply {
                    setCellValue("Summary 汇总")
                    cellStyle = workbook.createCellStyle().apply {
                        setFont(workbook.createFont().apply { bold = true; fontHeightInPoints = 16 })
                        alignment = HorizontalAlignment.CENTER
                    }
                }
            }
            summary.addMergedRegion(CellRangeAddress(0, 0, 0, 5))
            listOf("Orders" to "COUNT(Orders!A2:A${ORDER_ROWS + 1})", "Qty" to "SUM(Orders!E2:E${ORDER_ROWS + 1})",
                "Total" to "SUM(Orders!G2:G${ORDER_ROWS + 1})", "Average rate" to "AVERAGE(Orders!H2:H${ORDER_ROWS + 1})").forEachIndexed { i, (label, formula) ->
                summary.createRow(i + 2).apply {
                    createCell(0).setCellValue(label)
                    createCell(1).apply { cellFormula = formula; cellStyle = if (label == "Average rate") percent else money }
                }
            }

            workbook.createSheet("Hidden").createRow(0).createCell(0).setCellValue("hidden")
            workbook.setSheetHidden(workbook.getSheetIndex("Hidden"), true)

            val wide = workbook.createSheet("Wide")
            for (r in 0 until WIDE_ROWS) {
                val row = wide.createRow(r)
                for (c in 0 until WIDE_COLUMNS) {
                    val cell = row.createCell(c)
                    when {
                        r == 0 -> cell.apply { setCellValue("Group ${c / 10 + 1}"); cellStyle = header }
                        r == 1 -> cell.apply { setCellValue("C${c + 1}"); cellStyle = header }
                        c == 0 -> cell.setCellValue("Row ${r - 1}")
                        else -> cell.setCellValue(((r * 17 + c * 29) % 10_000).toDouble())
                    }
                }
            }
            wide.createFreezePane(1, 2)
            workbook.createSheet("Empty")

            workbook.creationHelper.createFormulaEvaluator().evaluateAll()
            workbook.write(out)
        }
    }

    private fun writeText(file: File) {
        file.bufferedWriter(Charsets.UTF_8).use { out ->
            out.write("id,code,name,city,amount,note\n")
            for (r in 1..TEXT_ROWS) {
                val note = when (r % 5) {
                    0 -> "\"comma, inside\""
                    1 -> "\"two\nlines\""
                    2 -> "备注 $r"
                    else -> ""
                }
                out.write("$r,${(r * 7).toString().padStart(5, '0')},${CUSTOMERS[r % CUSTOMERS.size]},${CITIES[r % CITIES.size]},${(r * 313 % 10_000) / 100.0},$note\n")
            }
        }
    }

    private companion object {

        const val TAG = "TallyManualFiles"

        const val ARGUMENT = "tallyManualFiles"

        const val DIRECTORY = "manual-test"

        const val PASSWORD = "open"

        const val ORDER_ROWS = 400

        const val WIDE_ROWS = 300

        const val WIDE_COLUMNS = 100

        const val TEXT_ROWS = 300

        const val LARGE_ROWS = 50_000

        const val PAGED_CSV_BYTES = 20L * 1024 * 1024

        const val LONG_NOTE = "A long note that is wider than the automatic column width cap of 400 dp, so the cell is cut at the edge, row "

        val CUSTOMERS = listOf("张三", "李四", "王五", "Zoe", "alice", "Bob", "陈小明", "O'Neil")

        val CITIES = listOf("上海", "北京", "深圳", "Hangzhou", "成都", "Wuhan", "Xi'an")

        val MIXED_TEXT = listOf("apple", "Banana", "苹果", "zebra")

    }

}

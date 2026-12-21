package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.graphics.Bitmap
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.os.Debug
import android.os.IBinder
import android.os.Parcel
import android.os.ParcelFileDescriptor
import android.os.Process
import android.os.SystemClock
import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.MarshallingBinder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.OoxmlCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.XlsCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.HostToken
import org.apache.poi.hssf.record.FilePassRecord
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.openxml4j.util.ZipSecureFile
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbookType
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.autojs.plugin.xlsx.api.XlsxOps
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference
import kotlin.math.max

/**
 * Template filling (roadmap P9.2 - P9.4) through the `run` operation `fill` over Binder on a device. P9.2: an invoice, a
 * block of two rows, an empty array and 10,000 items (time and Java heap peak logged as `TALLY_FILL|tenThousand|...` for
 * appendix F); P9.3: orders with their lines, a monthly cross tab, conditional sections and one payslip sheet per person;
 * P9.4: xlsx / xlsm / xls / ods templates filled into their own and another format (ods read and written through the ODS
 * bridge of roadmap P7.1 / P7.2, an ods template's `ODS_LOSSY` first in the result), csv refused, 64 images through the inputs, 2 MiB of data through the data input, inline data near the
 * document limit, the output password, and a cancelled fill that leaves an empty output and no intermediates. Every
 * workbook is checked with POI on the device, formulas by the values the plugin evaluated. The services run in the test
 * process, so every call goes through a [MarshallingBinder].
 * zh-CN: 在设备上经 Binder 以 `run` 操作 `fill` 验证模板填充 (路线图 P9.2 - P9.4). P9.2: 发票, 两行的块, 空数组与 1 万项 (耗时与 Java 堆
 * 峰值以 `TALLY_FILL|tenThousand|...` 写入日志, 供附录 F); P9.3: 订单含明细, 月度交叉表, 条件段, 每人一张工资条; P9.4: xlsx / xlsm / xls
 * / ods 模板填充为自身格式与另一种格式 (ods 经路线图 P7.1 / P7.2 的 ODS 桥读写, ods 模板的 `ODS_LOSSY` 排在结果最前面), 拒绝 csv, 经输入传入 64 张图片, 经数据输入传入 2 MiB 数据,
 * 接近文档上限的随请求数据, 输出密码, 以及取消后输出为空且不留中间文件. 每个工作簿都在设备上用 POI 核对, 公式核对插件计算的值. 服务与
 * 测试同进程, 因此每次调用都经 [MarshallingBinder].
 */
@RunWith(AndroidJUnit4::class)
class FillDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val token: String
        get() = HostToken.of(Process.myUid(), Process.myPid())

    private val tokenDirectory: File
        get() = File(File(context.cacheDir, "xlsx"), token)

    // P9.2 row blocks. zh-CN: P9.2 行块.

    @Test
    fun invoiceKeepsItsTotals() {
        withPlugin { plugin ->
            val template = template("invoice.xlsx", XlsxContract.FORMAT_XLSX, ::invoice)
            val output = scratch("invoice-out.xlsx")
            try {
                val data = JSONObject().put("no", "INV-7").put("items", items(3)).toString()
                val document = result(fill(plugin, template, output, data))
                assertEquals(XlsxContract.FORMAT_XLSX, document.getString("format"))
                assertEquals(output.length(), document.getLong("sizeBytes"))
                assertEquals(0, document.getJSONArray("warnings").length())
                book(output, XlsxContract.FORMAT_XLSX).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("Invoice INV-7", text(sheet, "A1"))
                    assertEquals(listOf("Item 1", "Item 2", "Item 3", "Total", "Tax"), (4..8).map { text(sheet, if (it < 7) "A$it" else "C$it") })
                    assertEquals("=SUM(D4:D6)", text(sheet, "D7"))
                    assertEquals(amount(3), number(sheet, "D7"), 1e-9)
                    assertEquals(amount(3) * 0.1, number(sheet, "D8"), 1e-9)
                }
                assertEquals(emptyList<String>(), leftovers())
            } finally {
                template.delete()
                output.delete()
            }
        }
    }

    @Test
    fun blockOfTwoRowsRepeatsBothRows() {
        withPlugin { plugin ->
            val template = template("two-rows.xlsx", XlsxContract.FORMAT_XLSX) { _, sheet ->
                set(sheet, "A1", "Name")
                set(sheet, "A2", "{{#people}}{{name}}")
                set(sheet, "B2", "{{qty}}")
                set(sheet, "A3", "Mail {{mail}}")
                set(sheet, "B3", "{{/people}}")
                set(sheet, "A4", "Total")
                set(sheet, "B4", "=SUM(B2:B3)")
            }
            val output = scratch("two-rows-out.xlsx")
            try {
                val people = JSONArray()
                for (n in 1..3) people.put(JSONObject().put("name", "P$n").put("qty", n).put("mail", "p$n@x"))
                result(fill(plugin, template, output, JSONObject().put("people", people).toString()))
                book(output, XlsxContract.FORMAT_XLSX).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals(listOf("P1", "Mail p1@x", "P2", "Mail p2@x", "P3", "Mail p3@x", "Total"), (2..8).map { text(sheet, "A$it") })
                    assertEquals("=SUM(B2:B7)", text(sheet, "B8"))
                    assertEquals(6.0, number(sheet, "B8"), 0.0)
                }
            } finally {
                template.delete()
                output.delete()
            }
        }
    }

    @Test
    fun emptyArrayDeletesTheBlockRows() {
        withPlugin { plugin ->
            val template = template("empty.xls", XlsxContract.FORMAT_XLS, ::invoice)
            val output = scratch("empty-out.xls")
            try {
                result(fill(plugin, template, output, JSONObject().put("no", "0").put("items", JSONArray()).toString()))
                book(output, XlsxContract.FORMAT_XLS).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals(listOf("Total", "Tax"), listOf(text(sheet, "C4"), text(sheet, "C5")))
                    assertTrue(text(sheet, "D4").toString(), (text(sheet, "D4") as String).startsWith("=SUM(D"))
                    assertEquals(0.0, number(sheet, "D4"), 0.0)
                    assertNull(sheet.getRow(5))
                }
            } finally {
                template.delete()
                output.delete()
            }
        }
    }

    /** 10,000 items through the data input (about 450 KB of JSON). zh-CN: 1 万项经数据输入 (约 450 KB 的 JSON). */
    @Test
    fun tenThousandItems() {
        val count = 10_000
        withPlugin { plugin ->
            val template = template("ten-thousand.xlsx", XlsxContract.FORMAT_XLSX, ::invoice)
            val data = scratch("ten-thousand.json")
            val output = scratch("ten-thousand-out.xlsx")
            try {
                data.writeText(JSONObject().put("no", "10k").put("items", items(count)).toString(), Charsets.UTF_8)
                val probe = Probe().apply { start() }
                val started = SystemClock.elapsedRealtime()
                val document = try {
                    result(fill(plugin, template, output, null, inputs = listOf(data)))
                } finally {
                    probe.finish()
                }
                val ms = SystemClock.elapsedRealtime() - started
                Log.i(
                    TAG,
                    "TALLY_FILL|tenThousand|api=${Build.VERSION.SDK_INT}|items=$count|dataBytes=${data.length()}|ms=$ms|${probe.describe()}" +
                        "|outBytes=${output.length()}",
                )
                assertEquals(0, document.getJSONArray("warnings").length())
                book(output, XlsxContract.FORMAT_XLSX).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals("Item $count", text(sheet, "A${count + 3}"))
                    assertEquals("=SUM(D4:D${count + 3})", text(sheet, "D${count + 4}"))
                    assertEquals(amount(count), number(sheet, "D${count + 4}"), 1e-6)
                }
            } finally {
                template.delete()
                data.delete()
                output.delete()
            }
        }
    }

    // P9.3 nested, column and condition blocks, one sheet per item. zh-CN: P9.3 嵌套块, 列块, 条件块, 每项一张工作表.

    @Test
    fun ordersWithTheirLines() {
        withPlugin { plugin ->
            val template = template("orders.xlsx", XlsxContract.FORMAT_XLSX) { _, sheet ->
                set(sheet, "A1", "Orders")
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
            }
            val output = scratch("orders-out.xlsx")
            try {
                val orders = JSONArray()
                    .put(JSONObject().put("id", "1").put("note", "gift").put("lines", lines("a" to 1, "b" to 2)))
                    .put(JSONObject().put("id", "2").put("lines", lines("c" to 5)))
                result(fill(plugin, template, output, JSONObject().put("orders", orders).toString()))
                book(output, XlsxContract.FORMAT_XLSX).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals(listOf("Order 1", "Note gift", "a", "b", "Subtotal", "Order 2", "c", "Subtotal", "Total"), (3..11).map { text(sheet, "A$it") })
                    assertEquals(listOf(3.0, 5.0, 8.0), listOf("B7", "B10", "B11").map { number(sheet, it) })
                    assertEquals("=SUMIF(A3:A10,\"Subtotal\",B3:B10)", text(sheet, "B11"))
                }
            } finally {
                template.delete()
                output.delete()
            }
        }
    }

    @Test
    fun monthlyCrossTab() {
        withPlugin { plugin ->
            val template = template("cross.xls", XlsxContract.FORMAT_XLS, ::crossTab)
            val output = scratch("cross-out.xls")
            try {
                val products = JSONArray()
                    .put(JSONObject().put("name", "A").put("sales", JSONArray().put(1).put(2).put(3)))
                    .put(JSONObject().put("name", "B").put("sales", JSONArray().put(4).put(5).put(6)))
                val data = JSONObject().put("months", JSONArray().put("Jan").put("Feb").put("Mar")).put("products", products)
                result(fill(plugin, template, output, data.toString()))
                book(output, XlsxContract.FORMAT_XLS).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals(listOf("Product", "Jan", "Feb", "Mar", "Total"), listOf("A1", "B1", "C1", "D1", "E1").map { text(sheet, it) })
                    assertEquals(listOf(5.0, 7.0, 9.0, 6.0, 15.0, 21.0), listOf("B4", "C4", "D4", "E2", "E3", "E4").map { number(sheet, it) })
                    assertEquals("=SUM(B2:D2)", text(sheet, "E2"))
                }
            } finally {
                template.delete()
                output.delete()
            }
        }
    }

    @Test
    fun conditionalSections() {
        withPlugin { plugin ->
            val template = template("sections.xlsx", XlsxContract.FORMAT_XLSX) { _, sheet ->
                set(sheet, "A1", "Customer {{name}}")
                set(sheet, "A2", "{{?vip}}VIP since {{since}}")
                set(sheet, "B2", "{{/vip}}")
                set(sheet, "A3", "{{^vip}}Regular")
                set(sheet, "B3", "{{/vip}}")
                set(sheet, "A4", "Status: {{?paid}}paid{{/paid}}{{^paid}}open{{/paid}}")
                set(sheet, "A5", "End")
            }
            val output = scratch("sections-out.xlsx")
            try {
                result(fill(plugin, template, output, JSONObject().put("name", "Ann").put("vip", true).put("since", 2020).put("paid", true).toString()))
                book(output, XlsxContract.FORMAT_XLSX).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals(listOf("Customer Ann", "VIP since 2020", "Status: paid", "End"), (1..4).map { text(sheet, "A$it") })
                }
                result(fill(plugin, template, output, JSONObject().put("name", "Bob").put("vip", false).toString()))
                book(output, XlsxContract.FORMAT_XLSX).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals(listOf("Customer Bob", "Regular", "Status: open", "End"), (1..4).map { text(sheet, "A$it") })
                }
            } finally {
                template.delete()
                output.delete()
            }
        }
    }

    @Test
    fun onePayslipPerPerson() {
        withPlugin { plugin ->
            val template = workbookTemplate("payslips.xlsx", XlsxContract.FORMAT_XLSX) { workbook ->
                val sheet = workbook.createSheet("{{#staff}}{{name}}")
                set(sheet, "A1", "{{name}}")
                set(sheet, "A3", "{{#items}}{{label}}")
                set(sheet, "B3", "{{amount}}{{/items}}")
                set(sheet, "A4", "Total")
                set(sheet, "B4", "=SUM(B3:B3)")
                set(workbook.createSheet("Summary"), "A1", "Payroll")
            }
            val output = scratch("payslips-out.xlsx")
            try {
                val staff = JSONArray()
                    .put(JSONObject().put("name", "Ann").put("items", pay("Base" to 100, "Bonus" to 20)))
                    .put(JSONObject().put("name", "Bob").put("items", pay("Base" to 90, "Bonus" to 10, "Extra" to 5)))
                val document = result(fill(plugin, template, output, JSONObject().put("staff", staff).toString()))
                assertEquals(listOf("Ann", "Bob", "Summary"), sheetNames(document))
                book(output, XlsxContract.FORMAT_XLSX).use { workbook ->
                    assertEquals(120.0, number(workbook.getSheet("Ann"), "B5"), 0.0)
                    assertEquals("=SUM(B3:B5)", text(workbook.getSheet("Bob"), "B6"))
                    assertEquals(105.0, number(workbook.getSheet("Bob"), "B6"), 0.0)
                }
            } finally {
                template.delete()
                output.delete()
            }
        }
    }

    // P9.4 formats, images, data channel, passwords, cancellation. zh-CN: P9.4 格式, 图片, 数据通道, 密码, 取消.

    @Test
    fun eachTemplateFormatIntoItsOwnAndAnotherFormat() {
        val pairs = listOf(
            XlsxContract.FORMAT_XLSX to XlsxContract.FORMAT_XLSX,
            XlsxContract.FORMAT_XLSM to XlsxContract.FORMAT_XLSM,
            XlsxContract.FORMAT_XLS to XlsxContract.FORMAT_XLS,
            XlsxContract.FORMAT_XLSX to XlsxContract.FORMAT_XLS,
            XlsxContract.FORMAT_XLS to XlsxContract.FORMAT_XLSX,
            XlsxContract.FORMAT_XLSM to XlsxContract.FORMAT_XLSX,
            XlsxContract.FORMAT_ODS to XlsxContract.FORMAT_ODS,
            XlsxContract.FORMAT_ODS to XlsxContract.FORMAT_XLSX,
            XlsxContract.FORMAT_XLSX to XlsxContract.FORMAT_ODS,
        )
        withPlugin { plugin ->
            for ((from, to) in pairs) {
                val template = template("format.$from", from, ::invoice)
                val output = scratch("format-out.$to")
                try {
                    val data = JSONObject().put("no", "$from-$to").put("items", items(2)).toString()
                    val document = result(fill(plugin, template, output, data, XlsxContract.KEY_FORMAT to to))
                    assertEquals("$from -> $to", to, document.getString("format"))
                    book(output, to).use { workbook ->
                        val sheet = workbook.getSheetAt(0)
                        assertEquals("$from -> $to", "Invoice $from-$to", text(sheet, "A1"))
                        assertEquals("$from -> $to", amount(2), number(sheet, "D6"), 1e-9)
                        if (to == XlsxContract.FORMAT_XLSM) assertTrue((workbook as XSSFWorkbook).isMacroEnabled)
                    }
                } finally {
                    template.delete()
                    output.delete()
                }
            }
        }
    }

    @Test
    fun csvIsRefusedAndOdsTargetsAreWritten() {
        withPlugin { plugin ->
            val template = template("refused.xlsx", XlsxContract.FORMAT_XLSX, ::invoice)
            val csv = scratch("refused.csv").apply { writeText("a,b\r\n1,2\r\n") }
            val output = scratch("refused-out.xlsx")
            try {
                val data = JSONObject().put("items", items(1)).toString()
                // Targets are checked before the operation gets an id (D260, D266). zh-CN: 目标在操作获得 id 之前检查 (D260, D266).
                for (format in listOf(XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV)) {
                    val error = assertThrows(RuntimeException::class.java) { fill(plugin, template, output, data, XlsxContract.KEY_FORMAT to format) }
                    assertEquals(format, XlsxErrorCodes.UNSUPPORTED_FORMAT, XlsxErrorCodes.decode(error.message)?.first)
                }
                // The ODS bridge of roadmap P7.1 / P7.2 writes an ods target. zh-CN: 路线图 P7.1 / P7.2 的 ODS 桥写出 ods 目标.
                val odsOutput = scratch("refused-out.ods")
                try {
                    assertEquals(XlsxContract.FORMAT_ODS, result(fill(plugin, template, odsOutput, data, XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_ODS)).getString("format"))
                    assertTrue(odsOutput.length() > 0)
                } finally {
                    odsOutput.delete()
                }
                // Templates are read by the operation. zh-CN: 模板由操作读取.
                assertEquals(XlsxErrorCodes.UNSUPPORTED_FORMAT, fill(plugin, csv, output, data, XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLSX).getString(XlsxContract.KEY_ERROR_CODE))
                assertEquals(0L, output.length())
                assertEquals(emptyList<String>(), leftovers())
            } finally {
                template.delete()
                csv.delete()
                output.delete()
            }
        }
    }

    @Test
    fun odsTemplateListsWhatItsLoadDropped() {
        // The LibreOffice fixture holds number formats the ods import drops (appendix D Q150 (a)); its chart is converted
        // since roadmap P7.6.
        // zh-CN: LibreOffice 夹具含 ods 导入时丢弃的数字格式 (附录 D Q150 (a)); 其中的图表自路线图 P7.6 起会被转换.
        withPlugin { plugin ->
            val template = scratch("lo-features.ods")
            InstrumentationRegistry.getInstrumentation().context.assets.open("office/lo-features.ods").use { input -> template.outputStream().use { input.copyTo(it) } }
            val output = scratch("lo-features-out.xlsx")
            try {
                val document = result(fill(plugin, template, output, "{}", XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLSX))
                assertEquals(XlsxContract.FORMAT_XLSX, document.getString("format"))
                val first = XlsxWarningCodes.decode(document.getJSONArray("warnings").getString(0))
                assertEquals(XlsxWarningCodes.ODS_LOSSY, first?.first)
                assertTrue(first!!.second, first.second.contains("number formats"))
                book(output, XlsxContract.FORMAT_XLSX).use { assertTrue(it.numberOfSheets > 0) }
                assertEquals(emptyList<String>(), leftovers())
            } finally {
                template.delete()
                output.delete()
            }
        }
    }

    @Test
    fun sixtyFourImagesThroughTheInputs() {
        withPlugin { plugin ->
            val template = template("pictures.xlsx", XlsxContract.FORMAT_XLSX) { _, sheet ->
                set(sheet, "A1", "{{#pics}}{{n}}")
                set(sheet, "B1", "{{image:p}}")
                set(sheet, "C1", "{{/pics}}")
            }
            val pictures = (0 until XlsxContract.MAX_FILL_IMAGES).map { png(it) }
            val output = scratch("pictures-out.xlsx")
            try {
                val references = pictures.map { it.name }
                val pics = JSONArray()
                references.forEachIndexed { i, name -> pics.put(JSONObject().put("n", i + 1).put("p", name)) }
                val data = JSONObject().put("pics", pics).toString()
                val document = result(fill(plugin, template, output, data, XlsxContract.KEY_IMAGES to references.toTypedArray(), inputs = pictures))
                assertEquals(document.getJSONArray("warnings").toString(), 0, document.getJSONArray("warnings").length())
                book(output, XlsxContract.FORMAT_XLSX).use { workbook ->
                    assertEquals(XlsxContract.MAX_FILL_IMAGES, workbook.allPictures.size)
                    assertEquals(64.0, number(workbook.getSheetAt(0), "A64"), 0.0)
                }
                // One image more is refused before the operation gets an id. zh-CN: 多一张图片在操作获得 id 之前被拒绝.
                val extra = pictures + png(XlsxContract.MAX_FILL_IMAGES)
                val error = assertThrows(RuntimeException::class.java) {
                    fill(plugin, template, output, data, XlsxContract.KEY_IMAGES to extra.map { it.name }.toTypedArray(), inputs = extra)
                }
                assertEquals(XlsxErrorCodes.LIMIT_EXCEEDED, XlsxErrorCodes.decode(error.message)?.first)
                extra.last().delete()
            } finally {
                template.delete()
                pictures.forEach { it.delete() }
                output.delete()
            }
        }
    }

    @Test
    fun twoMebibytesOfDataThroughTheDataInput() {
        withPlugin { plugin ->
            val template = template("big-data.xlsx", XlsxContract.FORMAT_XLSX) { _, sheet ->
                set(sheet, "A1", "{{#rows}}{{n}}")
                set(sheet, "B1", "{{note}}{{/rows}}")
            }
            val data = scratch("big-data.json")
            val output = scratch("big-data-out.xlsx")
            try {
                val note = "x".repeat(2_000)
                val rows = JSONArray()
                for (n in 1..1_100) rows.put(JSONObject().put("n", n).put("note", "$n $note"))
                data.writeText(JSONObject().put("rows", rows).toString(), Charsets.UTF_8)
                assertTrue("${data.length()} bytes", data.length() > 2L * 1024 * 1024)
                result(fill(plugin, template, output, null, XlsxContract.KEY_EVALUATE to false, inputs = listOf(data)))
                book(output, XlsxContract.FORMAT_XLSX).use { workbook ->
                    val sheet = workbook.getSheetAt(0)
                    assertEquals(1_100.0, number(sheet, "A1100"), 0.0)
                    assertEquals("1100 $note", text(sheet, "B1100"))
                }
            } finally {
                template.delete()
                data.delete()
                output.delete()
            }
        }
    }

    /** Inline data counts against `MAX_DOCUMENT_BYTES`, not the options limit (D253). zh-CN: 随请求的数据按文档上限计, 不按选项上限. */
    @Test
    fun inlineDataNearTheDocumentLimit() {
        withPlugin { plugin ->
            val template = template("inline.xlsx", XlsxContract.FORMAT_XLSX) { _, sheet ->
                set(sheet, "A1", "{{#rows}}{{note}}{{/rows}}")
            }
            val output = scratch("inline-out.xlsx")
            try {
                val rows = JSONArray()
                for (n in 1..200) rows.put(JSONObject().put("note", "$n ${"y".repeat(1_000)}"))
                val data = JSONObject().put("rows", rows).toString()
                assertTrue("${data.length} chars", data.length > 3 * XlsxContract.MAX_OPTIONS_BYTES && data.length < XlsxContract.MAX_DOCUMENT_BYTES)
                result(fill(plugin, template, output, data))
                book(output, XlsxContract.FORMAT_XLSX).use { workbook -> assertEquals("200 ${"y".repeat(1_000)}", text(workbook.getSheetAt(0), "A200")) }
                // Above the document limit the request is refused. zh-CN: 超过文档上限时拒绝请求.
                val tooLarge = JSONObject().put("note", "z".repeat(XlsxContract.MAX_DOCUMENT_BYTES)).toString()
                val error = assertThrows(RuntimeException::class.java) { fill(plugin, template, output, tooLarge) }
                assertNotNull(XlsxErrorCodes.decode(error.message)?.first)
            } finally {
                template.delete()
                output.delete()
            }
        }
    }

    @Test
    fun outputPasswordEncryptsAndTheTemplatePasswordCarriesOver() {
        withPlugin { plugin ->
            for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
                val template = template("secret.$format", format, ::invoice)
                val encrypted = scratch("secret-enc.$format")
                val again = scratch("secret-again.$format")
                val plain = scratch("secret-plain.$format")
                try {
                    val data = JSONObject().put("no", "S").put("items", items(2)).toString()
                    result(fill(plugin, template, encrypted, data, XlsxContract.KEY_OUTPUT_PASSWORD to PASSWORD))
                    assertTrue(format, encryptedWith(encrypted, format))
                    // The encrypted output as a template: its password carries over, null drops it. zh-CN: 加密输出作模板: 沿用其密码, null 去掉密码.
                    val names = arrayOf("secret.$format")
                    result(fill(plugin, encrypted, again, data, XlsxContract.KEY_PASSWORD to PASSWORD, names = names))
                    assertTrue(format, encryptedWith(again, format))
                    result(fill(plugin, encrypted, plain, data, XlsxContract.KEY_PASSWORD to PASSWORD, XlsxContract.KEY_OUTPUT_PASSWORD to null, names = names))
                    assertTrue(format, !encryptedWith(plain, format))
                    book(again, format, PASSWORD).use { assertEquals(format, amount(2), number(it.getSheetAt(0), "D6"), 1e-9) }
                    val refused = fill(plugin, encrypted, plain, data, names = names)
                    assertEquals(format, XlsxErrorCodes.PASSWORD_REQUIRED, refused.getString(XlsxContract.KEY_ERROR_CODE))
                } finally {
                    listOf(template, encrypted, again, plain).forEach { it.delete() }
                }
            }
        }
    }

    @Test
    fun cancelledFillLeavesAnEmptyOutput() {
        withPlugin { plugin ->
            val template = workbookTemplate("cancel.xlsx", XlsxContract.FORMAT_XLSX) { workbook ->
                set(workbook.createSheet("First"), "A1", "{{no}}")
                invoice(workbook, workbook.createSheet("Items"))
            }
            val data = scratch("cancel.json")
            val output = scratch("cancel-out.xlsx")
            try {
                data.writeText(JSONObject().put("no", "C").put("items", items(20_000)).toString(), Charsets.UTF_8)
                val answer = fill(plugin, template, output, null, inputs = listOf(data)) { opId -> plugin.cancel(opId) }
                assertEquals(XlsxErrorCodes.CANCELLED, answer.getString(XlsxContract.KEY_ERROR_CODE))
                assertEquals("the cancelled output is truncated", 0L, output.length())
                assertEquals(emptyList<String>(), leftovers())
            } finally {
                template.delete()
                data.delete()
                output.delete()
            }
        }
    }

    // Templates and data. zh-CN: 模板与数据.

    private fun invoice(@Suppress("UNUSED_PARAMETER") workbook: Workbook, sheet: Sheet) {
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
        set(sheet, "D6", "=D5*0.1")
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

    /** Items 1..[count]: qty 1 - 5 in turn, price 1.25. zh-CN: 第 1..[count] 项: 数量依次为 1 - 5, 单价 1.25. */
    private fun items(count: Int): JSONArray = JSONArray().apply {
        for (n in 1..count) put(JSONObject().put("name", "Item $n").put("qty", (n - 1) % 5 + 1).put("price", 1.25))
    }

    private fun amount(count: Int): Double = (1..count).sumOf { ((it - 1) % 5 + 1) * 1.25 }

    private fun lines(vararg lines: Pair<String, Int>) = JSONArray().apply { lines.forEach { (sku, qty) -> put(JSONObject().put("sku", sku).put("qty", qty)) } }

    private fun pay(vararg items: Pair<String, Int>) = JSONArray().apply { items.forEach { (label, amount) -> put(JSONObject().put("label", label).put("amount", amount)) } }

    private fun png(index: Int): File = scratch("picture-$index.png").apply {
        val bitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888)
        try {
            bitmap.eraseColor(Color.rgb(index * 3 % 256, 255 - index * 3 % 256, 128))
            FileOutputStream(this).use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
        } finally {
            bitmap.recycle()
        }
    }

    private fun template(name: String, format: String, build: (Workbook, Sheet) -> Unit): File =
        workbookTemplate(name, format) { build(it, it.createSheet("Sheet1")) }

    private fun workbookTemplate(name: String, format: String, build: (Workbook) -> Unit): File {
        val file = scratch(name)
        val workbook: Workbook = when (format) {
            XlsxContract.FORMAT_XLS -> HSSFWorkbook()
            XlsxContract.FORMAT_XLSM -> XSSFWorkbook(XSSFWorkbookType.XLSM)
            else -> XSSFWorkbook()
        }
        workbook.use {
            build(it)
            FileOutputStream(file).use { out ->
                // An ods template is written by the ODS bridge of roadmap P7.2. zh-CN: ods 模板由路线图 P7.2 的 ODS 桥写出.
                if (format == XlsxContract.FORMAT_ODS) OdsExporter.write(it, out, null, context.cacheDir) else it.write(out)
            }
        }
        return file
    }

    private fun set(sheet: Sheet, ref: String, value: Any) {
        val at = CellReference(ref)
        val row = sheet.getRow(at.row) ?: sheet.createRow(at.row)
        val cell = row.getCell(at.col.toInt()) ?: row.createCell(at.col.toInt())
        when {
            value is String && value.startsWith("=") -> cell.cellFormula = value.substring(1)
            value is Number -> cell.setCellValue(value.toDouble())
            else -> cell.setCellValue(value.toString())
        }
    }

    // Reading the outputs. zh-CN: 读取输出.

    private fun book(file: File, format: String, password: String? = null): Workbook = when {
        format == XlsxContract.FORMAT_ODS -> (BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = "$format.ods", password = password)) as PoiBook).workbook
        format == XlsxContract.FORMAT_XLS -> XlsCrypto.withPassword(password) { FileInputStream(file).use { HSSFWorkbook(it) } }
        password != null -> {
            val plain = scratch("decrypted-${file.name}")
            try {
                OoxmlCrypto.decrypt(file, plain, password)
                anyRatio { FileInputStream(plain).use { XSSFWorkbook(it) } }
            } finally {
                plain.delete()
            }
        }
        else -> anyRatio { FileInputStream(file).use { XSSFWorkbook(it) } }
    }

    /**
     * Reads an output of the plugin without POI's zip bomb ratio: the long repeated texts of the data channel cases
     * compress far below it.
     * zh-CN: 读取插件的输出时不检查 POI 的压缩比 (防 zip 炸弹): 数据通道用例中重复的长文本压缩后远低于该比例.
     */
    private fun <T> anyRatio(read: () -> T): T {
        val ratio = ZipSecureFile.getMinInflateRatio()
        ZipSecureFile.setMinInflateRatio(0.0)
        try {
            return read()
        } finally {
            ZipSecureFile.setMinInflateRatio(ratio)
        }
    }

    private fun encryptedWith(file: File, format: String): Boolean {
        if (format == XlsxContract.FORMAT_XLS) {
            return XlsCrypto.withPassword(PASSWORD) { FileInputStream(file).use { HSSFWorkbook(it) } }.use { workbook ->
                workbook.internalWorkbook.findFirstRecordBySid(FilePassRecord.sid) != null
            }
        }
        val head = FileInputStream(file).use { input -> ByteArray(2).also { input.read(it) } }
        return !(head[0] == 'P'.code.toByte() && head[1] == 'K'.code.toByte())
    }

    private fun cell(sheet: Sheet, ref: String): Cell? = CellReference(ref).let { sheet.getRow(it.row)?.getCell(it.col.toInt()) }

    /** Formulas as `=text`, numbers as Double, strings as String, blanks as null. zh-CN: 公式为 `=文本`, 数字为 Double, 字符串为 String, 空白为 null. */
    private fun text(sheet: Sheet, ref: String): Any? {
        val cell = cell(sheet, ref) ?: return null
        return when (cell.cellType) {
            CellType.FORMULA -> "=" + cell.cellFormula
            CellType.NUMERIC -> cell.numericCellValue
            CellType.STRING -> cell.stringCellValue
            CellType.BOOLEAN -> cell.booleanCellValue
            else -> null
        }
    }

    /** A number, or the cached result of a formula. zh-CN: 数字, 或公式的缓存结果. */
    private fun number(sheet: Sheet, ref: String): Double {
        val cell = requireNotNull(cell(sheet, ref)) { "no cell $ref" }
        if (cell.cellType == CellType.FORMULA) assertEquals(ref, CellType.NUMERIC, cell.cachedFormulaResultType)
        return cell.numericCellValue
    }

    private fun sheetNames(document: JSONObject): List<String> {
        val sheets = document.getJSONArray("sheets")
        return (0 until sheets.length()).map { sheets.getJSONObject(it).getString("name") }
    }

    // Binder plumbing (as in ToolsDeviceTest). zh-CN: Binder 部分 (同 ToolsDeviceTest).

    private fun scratch(name: String) = File(context.cacheDir, "device-fill-$name").apply { delete() }

    /**
     * `run` with the op `fill`: [template] first, [inputs] after it (the data input, then the images); [data] is the inline
     * JSON, null to send none. [names] are the display names of the leading inputs (the template's own name by default).
     * zh-CN: 以 `fill` 操作 `run`: 先是 [template], 其后是 [inputs] (数据输入, 然后是图片); [data] 是随请求的 JSON, null 表示不带. [names]
     * 是前几个输入的显示名称 (默认是模板自己的名称).
     */
    private fun fill(
        plugin: IXlsxPlugin,
        template: File,
        output: File,
        data: String?,
        vararg entries: Pair<String, Any?>,
        inputs: List<File> = emptyList(),
        names: Array<String> = arrayOf(template.name.removePrefix("device-fill-")),
        onFirstProgress: ((Long) -> Unit)? = null,
    ): Bundle {
        val all = listOf<Pair<String, Any?>>(XlsxContract.KEY_OP to XlsxOps.FILL, XlsxContract.KEY_DISPLAY_NAMES to names) +
            (if (data != null) listOf(XlsxContract.KEY_DATA to data) else emptyList()) + entries
        return runOp(plugin, request(*all.toTypedArray()), listOf(template) + inputs, output, onFirstProgress)
    }

    private fun runOp(plugin: IXlsxPlugin, request: Bundle, inputs: List<File>, output: File, onFirstProgress: ((Long) -> Unit)?): Bundle {
        val end = AtomicReference<Bundle>()
        val done = CountDownLatch(1)
        var reported = false
        val callback = object : IXlsxProgressCallback.Stub() {
            override fun onProgress(opId: Long, progress: Bundle) {
                if (!reported) {
                    reported = true
                    onFirstProgress?.invoke(opId)
                }
            }

            override fun onComplete(opId: Long, result: Bundle) {
                end.set(remarshal(result))
                done.countDown()
            }

            override fun onError(opId: Long, error: Bundle) {
                end.set(remarshal(error))
                done.countDown()
            }
        }
        val sources = inputs.map { ParcelFileDescriptor.open(it, ParcelFileDescriptor.MODE_READ_ONLY) }
        val target = ParcelFileDescriptor.open(output, WRITE)
        try {
            assertTrue(plugin.run(request, sources.toTypedArray(), arrayOf(target), callback) > 0)
        } finally {
            sources.forEach { it.close() }
            target.close()
        }
        assertTrue("the operation ends within 300 s", done.await(300, TimeUnit.SECONDS))
        return end.get()
    }

    private fun request(vararg entries: Pair<String, Any?>): Bundle = Bundle().apply {
        putInt(XlsxContract.KEY_CONTRACT_VERSION, XlsxContract.CONTRACT_VERSION)
        entries.forEach { (key, value) ->
            when (value) {
                null -> putString(key, null)
                is String -> putString(key, value)
                is Int -> putInt(key, value)
                is Boolean -> putBoolean(key, value)
                is Array<*> -> putStringArray(key, value.map { it as String }.toTypedArray())
                else -> error("unsupported request value for $key: $value")
            }
        }
    }

    private fun result(answer: Bundle): JSONObject = JSONObject(answer.ok().getString(XlsxContract.KEY_RESULT)!!)

    private fun Bundle.ok(): Bundle = apply {
        assertNull("${getString(XlsxContract.KEY_ERROR_CODE)}: ${getString(XlsxContract.KEY_ERROR_MESSAGE)}", getString(XlsxContract.KEY_ERROR_CODE))
    }

    private fun remarshal(bundle: Bundle): Bundle {
        val parcel = Parcel.obtain()
        try {
            parcel.writeBundle(bundle)
            parcel.setDataPosition(0)
            return requireNotNull(parcel.readBundle(javaClass.classLoader)).apply { size() }
        } finally {
            parcel.recycle()
        }
    }

    private fun leftovers(): List<String> = tokenDirectory.list().orEmpty().filter { name -> INTERMEDIATE.any { name.startsWith(it) } }

    private fun withPlugin(block: (IXlsxPlugin) -> Unit) {
        // Left-overs of an earlier test whose unbind has not reached the service yet. zh-CN: 先前测试解绑尚未到达服务时的残留.
        TallyEngine.get(context).closeToken(token)
        val binderReference = AtomicReference<IBinder>()
        val connected = CountDownLatch(1)
        val connection = object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName, service: IBinder) {
                binderReference.set(service)
                connected.countDown()
            }

            override fun onServiceDisconnected(name: ComponentName) = Unit
        }
        val explicit = Intent().setComponent(ComponentName(context.packageName, ThreeTallySheetService::class.java.name))
        assertTrue("bindService returned false", context.bindService(explicit, connection, Context.BIND_AUTO_CREATE))
        try {
            assertTrue("timed out waiting for the service", connected.await(10, TimeUnit.SECONDS))
            block(IXlsxPlugin.Stub.asInterface(MarshallingBinder(binderReference.get())))
        } finally {
            context.unbindService(connection)
        }
    }

    /** Samples the Java and native heap of this process. zh-CN: 采样本进程的 Java 堆与原生堆. */
    private class Probe : Thread("tally-fill-probe") {

        @Volatile
        private var running = true

        private val runtime = Runtime.getRuntime()

        private val baseline = runtime.totalMemory() - runtime.freeMemory()

        private var java = baseline

        private var native = Debug.getNativeHeapAllocatedSize()

        override fun run() {
            while (running) {
                sample()
                sleep(PROBE_STEP_MS)
            }
        }

        private fun sample() {
            java = max(java, runtime.totalMemory() - runtime.freeMemory())
            native = max(native, Debug.getNativeHeapAllocatedSize())
        }

        fun finish() {
            running = false
            join(PROBE_STEP_MS * 20)
            sample()
        }

        fun describe(): String =
            "javaBaselineKb=${baseline / 1024}|javaPeakKb=${java / 1024}|javaMaxKb=${runtime.maxMemory() / 1024}|nativePeakKb=${native / 1024}"

    }

    private companion object {
        const val TAG = "FillDeviceTest"
        const val PASSWORD = "p9-device"
        const val PROBE_STEP_MS = 10L
        const val WRITE = ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_READ_WRITE
        val INTERMEDIATE = listOf("src-", "plain-", "enc-", "save-")
    }

}

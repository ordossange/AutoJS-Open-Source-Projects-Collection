package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.os.ParcelFileDescriptor
import android.os.Process
import android.os.SharedMemory
import android.system.OsConstants
import androidx.annotation.RequiresApi
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.MarshallingBinder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.HostToken
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.IXlsxRowCallback
import org.autojs.plugin.xlsx.api.IXlsxWorkbook
import org.autojs.plugin.xlsx.api.IXlsxWriter
import org.autojs.plugin.xlsx.api.XlsxCapabilityKeys
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.autojs.plugin.xlsx.api.XlsxOps
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileInputStream
import java.util.Collections
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

/**
 * The service, handle and operation model of roadmap P2.1 and the reads of P2.2 / P2.6 through Binder on a device: binding
 * and capabilities, every read of an opened fixture, the handle ceiling (64 per token on the plugin side, appendix D Q10;
 * the host enforces 16 per script), token death emptying the temporary directory, a 2 MB row chunk over shared memory and
 * over a descriptor, `sniff` and `csvRecode` through `run`, cancelling a recode, and the packaged entry (Q20 (b)).
 *
 * The services run in the test process, so every call goes through a [MarshallingBinder] and callbacks re-marshal the
 * Bundle they receive, the way the host sees it.
 *
 * zh-CN: 在设备上经 Binder 验证路线图 P2.1 的服务, 句柄与任务模型, 以及 P2.2 / P2.6 的读取: 绑定与能力, 已打开夹具的每种读取, 句柄上限
 * (插件一侧每令牌 64 个, 附录 D Q10; 宿主按脚本限 16 个), 令牌死亡后临时目录清空, 2 MB 行块经共享内存与描述符往返, 经 `run` 的
 * `sniff` 与 `csvRecode`, 取消转码, 以及打包入口 (Q20 (b)). 服务与测试同进程, 因此每次调用都经 [MarshallingBinder], 回调把收到的
 * Bundle 再编组一次, 与宿主看到的一致.
 */
@RunWith(AndroidJUnit4::class)
class XlsxServiceDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val token: String
        get() = HostToken.of(Process.myUid(), Process.myPid())

    private val tokenDirectory: File
        get() = File(File(context.cacheDir, "xlsx"), token)

    @Test
    fun bindsAndAdvertisesOnlyWhatWorks() {
        withPlugin { plugin ->
            assertEquals(ThreeTallySheetContract.PLUGIN_ID, plugin.info.id)
            val capabilities = plugin.capabilities
            assertEquals(ThreeTallySheetContract.CONTRACT_VERSION, capabilities.getInt(XlsxCapabilityKeys.CONTRACT_VERSION))
            assertEquals(ThreeTallySheetContract.MAX_CONTRACT_VERSION, capabilities.getInt(XlsxCapabilityKeys.MAX_CONTRACT_VERSION))
            assertArrayEquals(arrayOf("xlsx", "xlsm", "xls", "csv", "tsv", "ods"), capabilities.getStringArray(XlsxCapabilityKeys.FORMATS_READ))
            assertArrayEquals(arrayOf("xlsx", "xlsm", "xls", "csv", "tsv", "ods"), capabilities.getStringArray(XlsxCapabilityKeys.FORMATS_WRITE))
            assertArrayEquals(ThreeTallySheetContract.FEATURES.toTypedArray(), capabilities.getStringArray(XlsxCapabilityKeys.FEATURES))
            // Shared memory is offered from API 27 (SharedMemory.setProtect). zh-CN: 自 API 27 起提供共享内存.
            assertEquals(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1, capabilities.getBoolean(XlsxCapabilityKeys.SHARED_MEMORY))
            assertEquals(XlsxContract.MAX_CELLS_FULL_LOAD, capabilities.getLong(XlsxCapabilityKeys.MAX_CELLS_FULL_LOAD))
            assertEquals(ThreeTallySheetContract.POI_VERSION, capabilities.getString(XlsxCapabilityKeys.POI_VERSION))
        }
    }

    @Test
    fun anOpenedFixtureAnswersEveryRead() {
        withPlugin { plugin ->
            val workbook = open(plugin, asset("sales.csv"), XlsxContract.KEY_DISPLAY_NAME to "sales.csv")
            try {
                assertTrue("the copy lives in the token directory", tokenDirectory.listFiles().orEmpty().any { it.name.startsWith("wb-") })
                val info = JSONObject(workbook.info.ok().getString(XlsxContract.KEY_INFO)!!)
                assertEquals("csv", info.getString("format"))
                assertEquals("UTF-8", info.getString("encoding"))
                assertEquals(",", info.getString("delimiter"))
                assertEquals(1, info.getJSONArray("sheets").length())

                val sheet = JSONObject(workbook.getSheetInfo(request()).ok().getString(XlsxContract.KEY_SHEET_INFO)!!)
                assertEquals("sales", sheet.getString("name"))
                assertEquals(5, sheet.getInt("rows"))
                assertEquals(5, sheet.getInt("cols"))
                assertEquals("A1:E5", sheet.getString("dimension"))

                assertEquals(SALES_ROWS, readAll(workbook, shared = false))
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) assertEquals(SALES_ROWS, readAll(workbook, shared = true))
                for (shared in listOf(false, true)) {
                    val streamed = stream(workbook, shared, XlsxContract.KEY_BATCH to 2)
                    assertEquals("shared $shared", SALES_ROWS, streamed.rows)
                    assertEquals(listOf(0, 1, 2), streamed.indices)
                    assertEquals(5L, streamed.total)
                    val expected = if (shared && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) XlsxContract.KEY_CHUNK_MEMORY else XlsxContract.KEY_CHUNK_FD
                    assertEquals(setOf(expected), streamed.carriers)
                }

                val cell = workbook.getCell(request(XlsxContract.KEY_REF to "B2")).ok().getString(XlsxContract.KEY_VALUE)!!
                assertEquals(12.0, JSONArray("[$cell]").getDouble(0), 0.0)
                val found = workbook.find(request(XlsxContract.KEY_KEYWORD to "banana")).ok()
                val results = JSONArray(found.getString(XlsxContract.KEY_RESULTS)!!)
                assertEquals(1, results.length())
                assertEquals("A3", results.getJSONObject(0).getString("ref"))
                assertFalse(found.getBoolean(XlsxContract.KEY_HAS_MORE))

                // setCells needs its entries. zh-CN: setCells 需要 entries.
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, workbook.setCells(request()).getString(XlsxContract.KEY_ERROR_CODE))
            } finally {
                workbook.close()
            }
            assertEquals(XlsxErrorCodes.SESSION_CLOSED, workbook.info.getString(XlsxContract.KEY_ERROR_CODE))
            assertTrue("closing deletes the copy", tokenDirectory.listFiles().orEmpty().none { it.name.startsWith("wb-") })
        }
    }

    @Test
    fun everyCommittedSampleOpensThroughBinder() {
        withPlugin { plugin ->
            for (name in listOf("minimal.xlsx", "multi-sheet.xlsx", "minimal.xls", "multi-sheet.xls", "quoted.csv", "irregular.csv", "sales.tsv")) {
                val workbook = open(plugin, asset(name), XlsxContract.KEY_DISPLAY_NAME to name)
                try {
                    val info = JSONObject(workbook.info.ok().getString(XlsxContract.KEY_INFO)!!)
                    assertEquals(name, name.substringAfterLast('.'), info.getString("format"))
                    assertTrue(name, readAll(workbook, shared = false).isNotEmpty())
                } finally {
                    workbook.close()
                }
            }
        }
    }

    @Test
    fun theHandleBeyondTheTokenCeilingIsRefused() {
        withPlugin { plugin ->
            val sample = asset("sales.csv")
            val opened = ArrayList<IXlsxWorkbook>()
            try {
                repeat(XlsxContract.MAX_PLUGIN_HANDLES) { opened += open(plugin, sample) }
                val error = assertThrows(IllegalStateException::class.java) { open(plugin, sample) }
                assertEquals(XlsxErrorCodes.TOO_MANY_HANDLES, XlsxErrorCodes.decode(error.message)?.first)
                assertEquals("the refused open leaves no copy", XlsxContract.MAX_PLUGIN_HANDLES, tokenDirectory.listFiles().orEmpty().count { it.name.startsWith("wb-") })
            } finally {
                opened.forEach { it.close() }
            }
            open(plugin, sample).close()
        }
    }

    @Test
    fun aDeadTokenLeavesAnEmptyTemporaryDirectory() {
        withPlugin { plugin ->
            val workbook = open(plugin, asset("sales.csv"))
            val streamed = stream(workbook, shared = false)
            assertEquals(SALES_ROWS, streamed.rows)
            assertTrue(tokenDirectory.listFiles().orEmpty().isNotEmpty())
            // The watchdog asks the kernel whether the host pid lives; here every pid is reported dead.
            // zh-CN: 看门狗向内核询问宿主 pid 是否存在; 这里把每个 pid 都报告为已死.
            val reaped = TallyEngine.get(context).reapDeadTokens { false }
            assertTrue("$reaped", token in reaped)
            assertTrue("the token directory is gone or empty", !tokenDirectory.exists() || tokenDirectory.listFiles().orEmpty().isEmpty())
            assertEquals(XlsxErrorCodes.SESSION_CLOSED, workbook.info.getString(XlsxContract.KEY_ERROR_CODE))
        }
    }

    @Test
    fun aTwoMegabyteRowTravelsThroughSharedMemoryAndTheDescriptorAlike() {
        val payload = buildString { while (length < 2 * 1024 * 1024) append("Tally 表格 row-chunk ").append(length).append(';') }
        val file = File(context.cacheDir, "device-wide-row.csv").apply { writeText("1,\"$payload\"\r\n", Charsets.UTF_8) }
        try {
            withPlugin { plugin ->
                val workbook = open(plugin, file)
                try {
                    val byDescriptor = readPage(workbook, shared = false)
                    assertEquals(1, byDescriptor.answer.getInt(XlsxContract.KEY_ROW_COUNT))
                    assertFalse(byDescriptor.answer.getBoolean(XlsxContract.KEY_HAS_MORE))
                    assertTrue("${byDescriptor.bytes.size} bytes", byDescriptor.bytes.size > 2 * 1024 * 1024)
                    assertTrue(byDescriptor.bytes.size > XlsxContract.ROW_CHUNK_BYTES)
                    assertEquals(listOf(listOf(1.0, payload)), RowJson.decode(byDescriptor.bytes))
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
                        val byMemory = readPage(workbook, shared = true)
                        assertNotNull(byMemory.carrier)
                        assertArrayEquals("both paths carry the same bytes", byDescriptor.bytes, byMemory.bytes)
                    }
                    for (shared in listOf(false, true)) {
                        val streamed = stream(workbook, shared)
                        assertEquals("shared $shared", listOf(listOf(1.0, payload)), streamed.rows)
                        assertArrayEquals(byDescriptor.bytes, streamed.chunks.single())
                    }
                } finally {
                    workbook.close()
                }
            }
        } finally {
            file.delete()
        }
    }

    @Test
    fun aCreatedWorkbookIsWrittenSavedAndOpenedAgain() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val saved = File(context.cacheDir, "device-created.$format")
            try {
                withPlugin { plugin ->
                    val workbook = IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.create(request(XlsxContract.KEY_FORMAT to format)).asBinder()))
                    try {
                        val first = writeChunk(workbook, """[["Item","Qty"],["Apple",12]]""", 2, shared = false, XlsxContract.KEY_ROW_START to 1)
                        assertEquals(format, 2, first.ok().getInt(XlsxContract.KEY_ROW_COUNT))
                        // Object rows below the used range, over shared memory where the device has it.
                        // zh-CN: 对象行写在已用范围之下, 设备支持时经共享内存传输.
                        val second = writeChunk(workbook, """[{"Qty":3,"Item":"Kiwi"}]""", 1, shared = true, XlsxContract.KEY_HEADER_NAMES to arrayOf("Item", "Qty"))
                        assertEquals(format, 1, second.ok().getInt(XlsxContract.KEY_ROW_COUNT))
                        val cells = workbook.setCells(request(XlsxContract.KEY_ENTRIES to """[{"ref":"C2","v":"note"}]""")).ok()
                        assertEquals(1, cells.getInt(XlsxContract.KEY_ROW_COUNT))
                        val style = workbook.setStyles(request(XlsxContract.KEY_STYLE to """{"font":{"bold":true}}""", XlsxContract.KEY_RANGE to "A1:B1")).ok()
                        assertTrue(style.getInt(XlsxContract.KEY_STYLE_ID) > 0)
                        val end = save(workbook, saved, request()).ok()
                        val result = JSONObject(end.getString(XlsxContract.KEY_RESULT)!!)
                        assertEquals(format, result.getString("format"))
                        assertEquals(saved.length(), result.getLong("sizeBytes"))
                        assertEquals(3, result.getJSONArray("sheets").getJSONObject(0).getInt("rows"))
                    } finally {
                        workbook.close()
                    }
                    val reopened = open(plugin, saved, XlsxContract.KEY_DISPLAY_NAME to saved.name)
                    try {
                        val rows = readAll(reopened, shared = false).map { it as List<*> }
                        assertEquals(format, 3, rows.size)
                        assertEquals(listOf("Item", "Qty"), rows[0].take(2))
                        assertEquals(listOf("Apple", 12.0, "note"), rows[1].take(3))
                        assertEquals(listOf("Kiwi", 3.0), rows[2].take(2))
                    } finally {
                        reopened.close()
                    }
                }
            } finally {
                saved.delete()
            }
        }
    }

    @Test
    fun theLastWriteRowsChunkAppliesItsLayout() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val saved = File(context.cacheDir, "device-layout.$format")
            try {
                withPlugin { plugin ->
                    val workbook = IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.create(request(XlsxContract.KEY_FORMAT to format)).asBinder()))
                    try {
                        writeChunk(workbook, """[["Item","Qty"],["Apple",12]]""", 2, shared = false, XlsxContract.KEY_ROW_START to 1).ok()
                        // The last chunk carries the layout of the whole write, the way the host sends it (appendix D Q22 (b));
                        // the "*" widths measure the block with Paint on the device.
                        // zh-CN: 最后一块带整次写入的版式, 与宿主的发送方式一致 (附录 D Q22 (b)); "*" 列宽在设备上用 Paint 测量区块.
                        val last = writeChunk(
                            workbook,
                            """[["Kiwi",3],["Pear",5]]""",
                            2,
                            shared = true,
                            XlsxContract.KEY_ROW_START to 3,
                            XlsxContract.KEY_FROM to 1,
                            XlsxContract.KEY_HAS_HEADER to true,
                            XlsxContract.KEY_STYLES to """{"header":{"font":{"bold":true},"fill":"#DDEEFF"},"columns":{"B":{"numFmt":"0.00"}}}""",
                            XlsxContract.KEY_COLUMN_WIDTHS to """{"*":"auto"}""",
                            XlsxContract.KEY_ROW_HEIGHTS to """{"1":24}""",
                            XlsxContract.KEY_MERGES to """["D1:E1"]""",
                            XlsxContract.KEY_FREEZE to """{"rows":1,"cols":0}""",
                            XlsxContract.KEY_AUTO_FILTER to XlsxContract.AUTO_FILTER_USED_RANGE,
                        ).ok()
                        assertEquals(format, 2, last.getInt(XlsxContract.KEY_ROW_COUNT))
                        save(workbook, saved, request()).ok()
                    } finally {
                        workbook.close()
                    }
                    val reopened = open(plugin, saved, XlsxContract.KEY_DISPLAY_NAME to saved.name)
                    try {
                        val sheet = JSONObject(reopened.getSheetInfo(request()).ok().getString(XlsxContract.KEY_SHEET_INFO)!!)
                        assertEquals(format, "A1:B4", sheet.getString("autoFilter"))
                        assertEquals(format, 1, sheet.getJSONObject("freeze").getInt("rows"))
                        assertEquals(format, 0, sheet.getJSONObject("freeze").getInt("cols"))
                        assertEquals(format, "D1:E1", sheet.getJSONArray("merges").getString(0))
                        val rows = readAll(reopened, shared = false).map { (it as List<*>).take(2) }
                        assertEquals(format, listOf(listOf("Item", "Qty"), listOf("Apple", 12.0), listOf("Kiwi", 3.0), listOf("Pear", 5.0)), rows)
                    } finally {
                        reopened.close()
                    }
                }
            } finally {
                saved.delete()
            }
        }
    }

    @Test
    fun runSniffsAndRecodes() {
        withPlugin { plugin ->
            val sniffed = runOp(plugin, request(XlsxContract.KEY_OP to XlsxOps.SNIFF, XlsxContract.KEY_DISPLAY_NAMES to arrayOf("sales.csv")), asset("sales.csv"), null)
            val sniff = JSONObject(sniffed.ok().getString(XlsxContract.KEY_RESULT)!!)
            assertEquals("csv", sniff.getString("format"))
            assertEquals("UTF-8", sniff.getString("encoding"))
            assertEquals(",", sniff.getString("delimiter"))

            val output = File(context.cacheDir, "device-recoded.csv")
            try {
                val request = request(
                    XlsxContract.KEY_OP to XlsxOps.CSV_RECODE,
                    XlsxContract.KEY_ENCODING to "GB18030",
                    XlsxContract.KEY_DELIMITER to ";",
                    XlsxContract.KEY_BOM to false,
                )
                val recoded = JSONObject(runOp(plugin, request, asset("sales.csv"), output).ok().getString(XlsxContract.KEY_RESULT)!!)
                assertEquals(5, recoded.getJSONArray("sheets").getJSONObject(0).getInt("rows"))
                assertEquals(output.length(), recoded.getLong("sizeBytes"))
                val expected = asset("sales.csv").readText(Charsets.UTF_8).replace(',', ';')
                assertEquals(expected, String(output.readBytes(), charset("GB18030")))
            } finally {
                output.delete()
            }
        }
    }

    /**
     * Roadmap P2.4: `recalc` on a handle stores the results and reports what POI cannot evaluate; a value edit saved with
     * `evaluate: false` leaves stale caches, which the `recalc` run operation brings up to date.
     * zh-CN: 路线图 P2.4: 句柄上的 `recalc` 存入结果并报告 POI 无法计算的公式; 以 `evaluate: false` 保存的值改动留下过时的缓存值,
     * 由 `recalc` run 操作更新.
     */
    @Test
    fun formulasAreEvaluatedOnAHandleAndByTheRecalcRunOperation() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val saved = File(context.cacheDir, "device-formulas.$format")
            val stale = File(context.cacheDir, "device-formulas-stale.$format")
            val output = File(context.cacheDir, "device-formulas-recalc.$format")
            try {
                withPlugin { plugin ->
                    val workbook = IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.create(request(XlsxContract.KEY_FORMAT to format)).asBinder()))
                    try {
                        // N is one of the functions POI does not evaluate. zh-CN: N 是 POI 不计算的函数之一.
                        writeChunk(
                            workbook, """[[1,"=A1*2","=N(A1)"],[2,"=SUM(A1:A2)"]]""", 2, shared = false,
                            XlsxContract.KEY_ROW_START to 1, XlsxContract.KEY_FORMULAS to true,
                        ).ok()
                        val recalc = JSONObject(workbook.recalc(request()).ok().getString(XlsxContract.KEY_RESULT)!!)
                        assertEquals(format, 3, recalc.getInt("formulas"))
                        assertEquals(format, 2, recalc.getInt("evaluated"))
                        val warnings = recalc.getJSONArray("warnings")
                        assertEquals(format, 1, warnings.length())
                        assertTrue(warnings.getString(0), warnings.getString(0).contains("cannot evaluate (N)"))
                        assertEquals(format, listOf(listOf(1.0, 2.0), listOf(2.0, 3.0)), readAll(workbook, shared = false).map { (it as List<*>).take(2) })
                        save(workbook, saved, request()).ok()
                    } finally {
                        workbook.close()
                    }
                    val reopened = open(plugin, saved, XlsxContract.KEY_DISPLAY_NAME to saved.name)
                    try {
                        reopened.setCells(request(XlsxContract.KEY_ENTRIES to """[{"ref":"A1","v":5}]""")).ok()
                        save(reopened, stale, request(XlsxContract.KEY_EVALUATE to false)).ok()
                    } finally {
                        reopened.close()
                    }
                    val run = runOp(plugin, request(XlsxContract.KEY_OP to XlsxOps.RECALC, XlsxContract.KEY_DISPLAY_NAMES to arrayOf(stale.name)), stale, output)
                    val result = JSONObject(run.ok().getString(XlsxContract.KEY_RESULT)!!)
                    assertEquals(format, result.getString("format"))
                    assertEquals(output.length(), result.getLong("sizeBytes"))
                    assertEquals(format, 1, result.getJSONArray("warnings").length())
                    val recalculated = open(plugin, output, XlsxContract.KEY_DISPLAY_NAME to output.name)
                    try {
                        assertEquals(format, listOf(listOf(5.0, 10.0), listOf(2.0, 7.0)), readAll(recalculated, shared = false).map { (it as List<*>).take(2) })
                    } finally {
                        recalculated.close()
                    }
                }
            } finally {
                saved.delete()
                stale.delete()
                output.delete()
            }
        }
    }

    @Test
    fun cancellingARecodeTruncatesItsOutput() {
        val input = File(context.cacheDir, "device-long.csv")
        val output = File(context.cacheDir, "device-long-out.csv")
        input.bufferedWriter(Charsets.UTF_8).use { writer ->
            var n = 0
            while (n < 200_000) writer.write("${n++},\"备注, 第 $n 行\",${n * 1.25}\r\n")
        }
        try {
            withPlugin { plugin ->
                val request = request(XlsxContract.KEY_OP to XlsxOps.CSV_RECODE, XlsxContract.KEY_ENCODING to "GB18030")
                val answer = runOp(plugin, request, input, output) { opId -> plugin.cancel(opId) }
                assertEquals(XlsxErrorCodes.CANCELLED, answer.getString(XlsxContract.KEY_ERROR_CODE))
                assertEquals("the cancelled output is truncated", 0L, output.length())
            }
        } finally {
            input.delete()
            output.delete()
        }
    }

    @Test
    fun theStreamingWriterWritesAHundredThousandRows() {
        val total = 100_000
        val chunk = 1_000
        val output = File(context.cacheDir, "device-streamed.xlsx")
        try {
            withPlugin { plugin ->
                val writer = createWriter(plugin, output, request())
                val info = JSONObject(writer.addSheet(request(XlsxContract.KEY_NAME to "Rows", XlsxContract.KEY_HEADER_NAMES to arrayOf("id", "name"))).ok().getString(XlsxContract.KEY_SHEET_INFO)!!)
                assertEquals("Rows", info.getString("name"))
                assertEquals(1, info.getInt("rows"))
                for (start in 0 until total step chunk) {
                    val json = JSONArray().apply { for (n in start until start + chunk) put(JSONArray().put(n).put("row $n")) }.toString()
                    val answer = addRows(writer, json, chunk, shared = start % 2000 == 0, XlsxContract.KEY_STYLE to """{"font":{"bold":true}}""")
                    assertEquals(start + chunk, answer.ok().getInt(XlsxContract.KEY_ROW_COUNT))
                }
                val result = JSONObject(closeWriter(writer).ok().getString(XlsxContract.KEY_RESULT)!!)
                assertEquals(total + 1, result.getJSONArray("sheets").getJSONObject(0).getInt("rows"))
                assertEquals(output.length(), result.getLong("sizeBytes"))
                // The writer is released once it closes, so the host's abort is a no-op. zh-CN: 写入器关闭后即释放, 宿主的 abort 不做任何事.
                writer.abort()
                assertEquals(XlsxErrorCodes.SESSION_CLOSED, writer.addSheet(request()).getString(XlsxContract.KEY_ERROR_CODE))
                assertEquals(result.getLong("sizeBytes"), output.length())

                val reopened = open(plugin, output, XlsxContract.KEY_DISPLAY_NAME to output.name, XlsxContract.KEY_MODE to XlsxContract.MODE_STREAM)
                try {
                    val streamed = stream(reopened, shared = false)
                    assertEquals(total + 1L, streamed.total)
                    assertEquals(total + 1, streamed.rows.size)
                    assertEquals(listOf("id", "name"), streamed.rows.first())
                    assertEquals(listOf((total - 1).toDouble(), "row ${total - 1}"), streamed.rows.last())
                } finally {
                    reopened.close()
                }
            }
        } finally {
            output.delete()
        }
    }

    /**
     * Roadmap P8.1 - P8.3: `addChart`, `updateChart`, `removeChart` and `getCharts` of a workbook and `addChart` of the
     * streaming writer through the Binder; xls workbooks, csv writers and mode `stream` answer `UNSUPPORTED`.
     * zh-CN: 路线图 P8.1 - P8.3: 经 Binder 调用工作簿的 `addChart`, `updateChart`, `removeChart`, `getCharts` 与流式写入器的
     * `addChart`; xls 工作簿, csv 写入器与 `stream` 模式返回 `UNSUPPORTED`.
     */
    @Test
    fun chartsTravelThroughTheBinders() {
        val saved = File(context.cacheDir, "device-charts.xlsx")
        val streamed = File(context.cacheDir, "device-charts-writer.xlsx")
        val csv = File(context.cacheDir, "device-charts-writer.csv")
        try {
            withPlugin { plugin ->
                val workbook = IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.create(request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLSX)).asBinder()))
                try {
                    writeChunk(workbook, """[["Month","North","South"],["Jan",12,8],["Feb",18,11],["Mar",15,14]]""", 4, shared = false, XlsxContract.KEY_ROW_START to 1).ok()
                    val column = """{"type":"column","title":"Sales","categories":"A2:A4","series":[{"name":"B1","values":"B2:B4"},{"name":"C1","values":"C2:C4"}]}"""
                    val first = workbook.addChart(request(XlsxContract.KEY_CHART to column)).ok()
                    assertEquals(1, first.getInt(XlsxContract.KEY_INDEX))
                    assertEquals("Chart 1", first.getString(XlsxContract.KEY_NAME))
                    val pie = """{"type":"pie","categories":"A2:A4","series":[{"values":"B2:B4"}]}"""
                    assertEquals(2, workbook.addChart(request(XlsxContract.KEY_CHART to pie)).ok().getInt(XlsxContract.KEY_INDEX))
                    val bad = workbook.addChart(request(XlsxContract.KEY_CHART to """{"type":"funnel","series":[{"values":"B2:B4"}]}"""))
                    assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, bad.getString(XlsxContract.KEY_ERROR_CODE))
                    assertTrue(bad.getString(XlsxContract.KEY_ERROR_MESSAGE).orEmpty(), "chart.type" in bad.getString(XlsxContract.KEY_ERROR_MESSAGE).orEmpty())
                    val updated = workbook.updateChart(request(XlsxContract.KEY_INDEX to 1, XlsxContract.KEY_CHART to """{"type":"line","smooth":true}""")).ok()
                    assertEquals(1, updated.getInt(XlsxContract.KEY_INDEX))
                    workbook.removeChart(request(XlsxContract.KEY_INDEX to 2)).ok()
                    assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, workbook.removeChart(request(XlsxContract.KEY_INDEX to 2)).getString(XlsxContract.KEY_ERROR_CODE))
                    checkLine(JSONArray(workbook.getCharts(request()).ok().getString(XlsxContract.KEY_CHARTS)!!))
                    save(workbook, saved, request()).ok()
                } finally {
                    workbook.close()
                }
                val reopened = open(plugin, saved, XlsxContract.KEY_DISPLAY_NAME to saved.name)
                try {
                    checkLine(JSONArray(reopened.getCharts(request()).ok().getString(XlsxContract.KEY_CHARTS)!!))
                } finally {
                    reopened.close()
                }
                val stream = open(plugin, saved, XlsxContract.KEY_DISPLAY_NAME to saved.name, XlsxContract.KEY_MODE to XlsxContract.MODE_STREAM)
                try {
                    assertEquals(XlsxErrorCodes.UNSUPPORTED, stream.getCharts(request()).getString(XlsxContract.KEY_ERROR_CODE))
                } finally {
                    stream.close()
                }
                val xls = IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.create(request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLS)).asBinder()))
                try {
                    assertEquals(XlsxErrorCodes.UNSUPPORTED, xls.addChart(request(XlsxContract.KEY_CHART to """{"type":"pie","series":[{"values":"B2:B4"}]}""")).getString(XlsxContract.KEY_ERROR_CODE))
                } finally {
                    xls.close()
                }

                // The streaming writer: the chart comes before the rows it shows (D251). zh-CN: 流式写入器: 图表先于它显示的行加入 (D251).
                val writer = createWriter(plugin, streamed, request())
                writer.addSheet(request(XlsxContract.KEY_NAME to "Rows", XlsxContract.KEY_HEADER_NAMES to arrayOf("id", "value"))).ok()
                val line = """{"type":"line","categories":"A2:A1001","series":[{"name":"B1","values":"B2:B1001"}]}"""
                val chart = writer.addChart(request(XlsxContract.KEY_CHART to line)).ok()
                assertEquals(1, chart.getInt(XlsxContract.KEY_INDEX))
                assertEquals("Chart 1", chart.getString(XlsxContract.KEY_NAME))
                val json = JSONArray().apply { for (n in 0 until 1_000) put(JSONArray().put(n).put(n * 0.5)) }.toString()
                addRows(writer, json, 1_000, shared = false).ok()
                closeWriter(writer).ok()
                val written = open(plugin, streamed, XlsxContract.KEY_DISPLAY_NAME to streamed.name)
                try {
                    val charts = JSONArray(written.getCharts(request()).ok().getString(XlsxContract.KEY_CHARTS)!!)
                    assertEquals(1, charts.length())
                    val info = charts.getJSONObject(0)
                    assertEquals("line", info.getString("type"))
                    assertEquals("Rows!\$A\$2:\$A\$1001", info.getString("categories"))
                    assertEquals("Rows!\$B\$2:\$B\$1001", info.getJSONArray("series").getJSONObject(0).getString("values"))
                    assertEquals("Rows!\$B\$1", info.getJSONArray("series").getJSONObject(0).getString("name"))
                } finally {
                    written.close()
                }
                val text = createWriter(plugin, csv, request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_CSV))
                try {
                    assertEquals(XlsxErrorCodes.UNSUPPORTED, text.addChart(request(XlsxContract.KEY_CHART to line)).getString(XlsxContract.KEY_ERROR_CODE))
                } finally {
                    text.abort()
                }
            }
        } finally {
            saved.delete()
            streamed.delete()
            csv.delete()
        }
    }

    /** The one chart left by [chartsTravelThroughTheBinders]: the column chart updated to a smooth line. zh-CN: [chartsTravelThroughTheBinders] 留下的唯一图表: 柱形图更新为平滑折线. */
    private fun checkLine(charts: JSONArray) {
        assertEquals(1, charts.length())
        val info = charts.getJSONObject(0)
        assertEquals(1, info.getInt("index"))
        assertEquals("Chart 1", info.getString("name"))
        assertEquals("line", info.getString("type"))
        assertEquals("Sales", info.getString("title"))
        assertTrue(info.getBoolean("supported"))
        val series = info.getJSONArray("series")
        assertEquals(2, series.length())
        assertTrue(series.getJSONObject(0).getString("values"), series.getJSONObject(0).getString("values").endsWith("!\$B\$2:\$B\$4"))
        assertTrue(series.getJSONObject(1).getString("values"), series.getJSONObject(1).getString("values").endsWith("!\$C\$2:\$C\$4"))
        assertTrue(info.getString("categories"), info.getString("categories").endsWith("!\$A\$2:\$A\$4"))
    }

    /** Roadmap appendix D Q12 (b): `addSheet` with `header` false writes no header row. zh-CN: 路线图附录 D Q12 (b): `addSheet` 的 `header` 为 false 时不写表头行. */
    @Test
    fun aWriterSheetWithoutHeaderWritesObjectRowsOnly() {
        val output = File(context.cacheDir, "device-headerless.csv")
        try {
            withPlugin { plugin ->
                val writer = createWriter(plugin, output, request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_CSV, XlsxContract.KEY_BOM to false))
                val info = JSONObject(
                    writer.addSheet(request(XlsxContract.KEY_HEADER to false, XlsxContract.KEY_HEADER_NAMES to arrayOf("name", "id"))).ok().getString(XlsxContract.KEY_SHEET_INFO)!!,
                )
                assertEquals(0, info.getInt("rows"))
                assertEquals(2, addRows(writer, """[{"id":1,"name":"a"},{"id":2,"name":"b"}]""", 2, shared = false).ok().getInt(XlsxContract.KEY_ROW_COUNT))
                val result = JSONObject(closeWriter(writer).ok().getString(XlsxContract.KEY_RESULT)!!)
                assertEquals(2, result.getJSONArray("sheets").getJSONObject(0).getInt("rows"))
                assertEquals("a,1\r\nb,2\r\n", output.readText(Charsets.UTF_8))
            }
        } finally {
            output.delete()
        }
    }

    @Test
    fun anAbortedWriterEmptiesItsOutput() {
        val output = File(context.cacheDir, "device-aborted.csv")
        try {
            withPlugin { plugin ->
                val writer = createWriter(plugin, output, request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_CSV))
                writer.addSheet(request()).ok()
                assertEquals("a csv file holds one sheet", XlsxErrorCodes.UNSUPPORTED, writer.addSheet(request()).getString(XlsxContract.KEY_ERROR_CODE))
                assertEquals(2, addRows(writer, """[["a",1],["b",2]]""", 2, shared = false).ok().getInt(XlsxContract.KEY_ROW_COUNT))
                writer.abort()
                assertEquals("the aborted output is truncated", 0L, output.length())
                assertEquals(XlsxErrorCodes.SESSION_CLOSED, addRows(writer, """[["c",3]]""", 1, shared = false).getString(XlsxContract.KEY_ERROR_CODE))
                writer.abort()
            }
        } finally {
            output.delete()
        }
    }

    @Test
    fun thePackagedEntryServesItsOwnToken() {
        val intent = Intent(ThreeTallySheetContract.PACKAGED_SERVICE_ACTION).addCategory(ThreeTallySheetContract.SERVICE_CATEGORY).setPackage(context.packageName)
        @Suppress("DEPRECATION")
        val matches = context.packageManager.queryIntentServices(intent, PackageManager.GET_META_DATA)
        val serviceInfo = matches.single().serviceInfo
        assertEquals(ThreeTallySheetPackagedService::class.java.name, serviceInfo.name)
        assertEquals(ThreeTallySheetContract.PACKAGED_PERMISSION, serviceInfo.permission)
        assertTrue(serviceInfo.exported)
        withBoundService(serviceInfo.name) { binder ->
            val plugin = IXlsxPlugin.Stub.asInterface(MarshallingBinder(binder))
            val workbook = open(plugin, asset("sales.csv"))
            try {
                assertEquals(SALES_ROWS, readAll(workbook, shared = false))
                val packagedDirectory = File(File(context.cacheDir, "xlsx"), HostToken.of(Process.myUid(), Process.myPid(), packaged = true))
                assertTrue("the packaged entry keeps its own token", packagedDirectory.listFiles().orEmpty().any { it.name.startsWith("wb-") })
            } finally {
                workbook.close()
            }
        }
    }

    private class Page(val answer: Bundle, val bytes: ByteArray, val carrier: String?)

    private class Streamed(val rows: List<Any?>, val chunks: List<ByteArray>, val indices: List<Int>, val total: Long, val carriers: Set<String>)

    /** One `readRows` page; the descriptor path writes into a scratch file. zh-CN: 一页 `readRows`; 描述符路径写入临时文件. */
    private fun readPage(workbook: IXlsxWorkbook, shared: Boolean, vararg entries: Pair<String, Any?>): Page {
        val scratch = File.createTempFile("device-chunk-", ".json", context.cacheDir)
        try {
            val answer = if (shared) {
                workbook.readRows(request(XlsxContract.KEY_SHARED_MEMORY to true, *entries), null)
            } else {
                ParcelFileDescriptor.open(scratch, ParcelFileDescriptor.MODE_READ_WRITE).use { fallback ->
                    workbook.readRows(request(*entries), fallback)
                }
            }.ok()
            val size = answer.getInt(XlsxContract.KEY_CHUNK_BYTES)
            if (shared) {
                val bytes = Regions.read(answer, XlsxContract.KEY_CHUNK_MEMORY, size)
                return Page(answer, requireNotNull(bytes) { "no shared memory region" }, XlsxContract.KEY_CHUNK_MEMORY)
            }
            return Page(answer, scratch.readBytes().copyOf(size), null)
        } finally {
            scratch.delete()
        }
    }

    private fun readAll(workbook: IXlsxWorkbook, shared: Boolean): List<Any?> {
        val rows = ArrayList<Any?>()
        var from: Int? = null
        while (true) {
            val page = readPage(workbook, shared, *listOfNotNull(from?.let { XlsxContract.KEY_FROM to it }).toTypedArray())
            rows.addAll(RowJson.decode(page.bytes))
            if (!page.answer.getBoolean(XlsxContract.KEY_HAS_MORE)) return rows
            from = page.answer.getInt(XlsxContract.KEY_NEXT_ROW)
        }
    }

    /** `streamRows` with an acknowledgement per chunk. zh-CN: 每个行块都确认的 `streamRows`. */
    private fun stream(workbook: IXlsxWorkbook, shared: Boolean, vararg entries: Pair<String, Any?>): Streamed {
        val rows = Collections.synchronizedList(ArrayList<Any?>())
        val chunks = Collections.synchronizedList(ArrayList<ByteArray>())
        val indices = Collections.synchronizedList(ArrayList<Int>())
        val carriers = Collections.synchronizedSet(LinkedHashSet<String>())
        val end = AtomicReference<Bundle>()
        val done = CountDownLatch(1)
        val callback = object : IXlsxRowCallback.Stub() {
            override fun onRows(opId: Long, chunk: Bundle) {
                // The carrier closes once this returns, so the bytes are read here. zh-CN: 本方法返回后载体即关闭, 因此在此读取字节.
                val received = remarshal(chunk)
                val size = received.getInt(XlsxContract.KEY_CHUNK_BYTES)
                val bytes = Regions.read(received, XlsxContract.KEY_CHUNK_MEMORY, size)?.also { carriers += XlsxContract.KEY_CHUNK_MEMORY }
                    ?: descriptorBytes(received, size).also { carriers += XlsxContract.KEY_CHUNK_FD }
                chunks += bytes
                indices += received.getInt(XlsxContract.KEY_CHUNK_INDEX)
                rows.addAll(RowJson.decode(bytes))
                workbook.ackRows(opId, received.getInt(XlsxContract.KEY_CHUNK_INDEX))
            }

            override fun onEnd(opId: Long, result: Bundle) {
                end.set(remarshal(result))
                done.countDown()
            }

            override fun onError(opId: Long, error: Bundle) {
                end.set(remarshal(error))
                done.countDown()
            }
        }
        val request = if (shared) request(XlsxContract.KEY_SHARED_MEMORY to true, *entries) else request(*entries)
        assertTrue(workbook.streamRows(request, callback) > 0)
        assertTrue("the stream ends within 60 s", done.await(60, TimeUnit.SECONDS))
        val total = end.get().ok().getLong(XlsxContract.KEY_ROW_COUNT)
        return Streamed(rows.toList(), chunks.toList(), indices.toList(), total, carriers.toSet())
    }

    /**
     * `run` with one input and an optional output; [onFirstProgress] runs on the first progress report. Answers the
     * Bundle of `onComplete` or `onError`.
     * zh-CN: 一个输入, 可选一个输出的 `run`; 第一次进度报告时运行 [onFirstProgress]. 返回 `onComplete` 或 `onError` 的 Bundle.
     */
    private fun runOp(plugin: IXlsxPlugin, request: Bundle, input: File, output: File?, onFirstProgress: ((Long) -> Unit)? = null): Bundle {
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
        val source = ParcelFileDescriptor.open(input, ParcelFileDescriptor.MODE_READ_ONLY)
        val target = output?.let {
            ParcelFileDescriptor.open(it, ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_READ_WRITE)
        }
        try {
            assertTrue(plugin.run(request, arrayOf(source), target?.let { arrayOf(it) } ?: emptyArray(), callback) > 0)
        } finally {
            source.close()
            target?.close()
        }
        assertTrue("the operation ends within 120 s", done.await(120, TimeUnit.SECONDS))
        if (onFirstProgress != null) assertTrue("a progress report arrived", reported)
        return end.get()
    }

    /**
     * `writeRows` with [json] as the row chunk, over shared memory when [shared] and the device has it, otherwise over a
     * read-only descriptor, the way the host sends it.
     * zh-CN: 以 [json] 为行块调用 `writeRows`; [shared] 且设备支持时经共享内存, 否则经只读描述符, 与宿主的发送方式一致.
     */
    private fun writeChunk(workbook: IXlsxWorkbook, json: String, rows: Int, shared: Boolean, vararg entries: Pair<String, Any?>): Bundle {
        val bytes = json.toByteArray(Charsets.UTF_8)
        val request = request(*entries).apply {
            putInt(XlsxContract.KEY_CHUNK_BYTES, bytes.size)
            putInt(XlsxContract.KEY_ROW_COUNT, rows)
        }
        if (shared) Regions.write(request, XlsxContract.KEY_CHUNK_MEMORY, bytes)?.let { region ->
            return region.use { workbook.writeRows(request, null) }
        }
        val file = File(context.cacheDir, "device-chunk.json").apply { writeBytes(bytes) }
        try {
            return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { workbook.writeRows(request, it) }
        } finally {
            file.delete()
        }
    }

    /** `createWriter` into [output], opened the way the host opens it. zh-CN: `createWriter` 写入 [output], 打开方式与宿主一致. */
    private fun createWriter(plugin: IXlsxPlugin, output: File, request: Bundle): IXlsxWriter {
        val target = ParcelFileDescriptor.open(output, ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_READ_WRITE)
        // The plugin keeps its own copy of the descriptor. zh-CN: 插件保留描述符的副本.
        return target.use { IXlsxWriter.Stub.asInterface(MarshallingBinder(plugin.createWriter(it, request).asBinder())) }
    }

    /** `addRows` with [json] as the row chunk, carried like [writeChunk]. zh-CN: 以 [json] 为行块调用 `addRows`, 传输方式同 [writeChunk]. */
    private fun addRows(writer: IXlsxWriter, json: String, rows: Int, shared: Boolean, vararg entries: Pair<String, Any?>): Bundle {
        val bytes = json.toByteArray(Charsets.UTF_8)
        val request = request(*entries).apply {
            putInt(XlsxContract.KEY_CHUNK_BYTES, bytes.size)
            putInt(XlsxContract.KEY_ROW_COUNT, rows)
        }
        if (shared) Regions.write(request, XlsxContract.KEY_CHUNK_MEMORY, bytes)?.let { region ->
            return region.use { writer.addRows(request, null) }
        }
        val file = File(context.cacheDir, "device-writer-chunk.json").apply { writeBytes(bytes) }
        try {
            return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { writer.addRows(request, it) }
        } finally {
            file.delete()
        }
    }

    /** The writer's `close`; answers the Bundle of `onComplete` or `onError`. zh-CN: 写入器的 `close`; 返回 `onComplete` 或 `onError` 的 Bundle. */
    private fun closeWriter(writer: IXlsxWriter): Bundle {
        val end = AtomicReference<Bundle>()
        val done = CountDownLatch(1)
        val callback = object : IXlsxProgressCallback.Stub() {
            override fun onProgress(opId: Long, progress: Bundle) = Unit

            override fun onComplete(opId: Long, result: Bundle) {
                end.set(remarshal(result))
                done.countDown()
            }

            override fun onError(opId: Long, error: Bundle) {
                end.set(remarshal(error))
                done.countDown()
            }
        }
        assertTrue(writer.close(request(), callback) > 0)
        assertTrue("the writer closes within 120 s", done.await(120, TimeUnit.SECONDS))
        return end.get()
    }

    /** `save` into [output]; answers the Bundle of `onComplete` or `onError`. zh-CN: `save` 到 [output]; 返回 `onComplete` 或 `onError` 的 Bundle. */
    private fun save(workbook: IXlsxWorkbook, output: File, request: Bundle): Bundle {
        val end = AtomicReference<Bundle>()
        val done = CountDownLatch(1)
        val callback = object : IXlsxProgressCallback.Stub() {
            override fun onProgress(opId: Long, progress: Bundle) = Unit

            override fun onComplete(opId: Long, result: Bundle) {
                end.set(remarshal(result))
                done.countDown()
            }

            override fun onError(opId: Long, error: Bundle) {
                end.set(remarshal(error))
                done.countDown()
            }
        }
        val target = ParcelFileDescriptor.open(output, ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_READ_WRITE)
        try {
            assertTrue(workbook.save(request, target, callback) > 0)
        } finally {
            target.close()
        }
        assertTrue("the save ends within 120 s", done.await(120, TimeUnit.SECONDS))
        return end.get()
    }

    private fun open(plugin: IXlsxPlugin, file: File, vararg entries: Pair<String, Any?>): IXlsxWorkbook =
        ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { source ->
            IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.open(source, request(*entries)).asBinder()))
        }

    private fun asset(name: String): File = File(context.cacheDir, "device-$name").apply {
        if (!exists()) InstrumentationRegistry.getInstrumentation().context.assets.open(name).use { input -> outputStream().use { input.copyTo(it) } }
    }

    private fun request(vararg entries: Pair<String, Any?>): Bundle = Bundle().apply {
        putInt(XlsxContract.KEY_CONTRACT_VERSION, XlsxContract.CONTRACT_VERSION)
        entries.forEach { (key, value) ->
            when (value) {
                is String -> putString(key, value)
                is Int -> putInt(key, value)
                is Long -> putLong(key, value)
                is Boolean -> putBoolean(key, value)
                is Array<*> -> putStringArray(key, value.map { it as String }.toTypedArray())
                else -> error("unsupported request value for $key: $value")
            }
        }
    }

    private fun Bundle.ok(): Bundle = apply {
        assertNull("${getString(XlsxContract.KEY_ERROR_CODE)}: ${getString(XlsxContract.KEY_ERROR_MESSAGE)}", getString(XlsxContract.KEY_ERROR_CODE))
    }

    /** What the host receives: the Bundle written to a Parcel and read back. zh-CN: 宿主收到的形式: 写入 Parcel 再读回的 Bundle. */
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

    private fun descriptorBytes(bundle: Bundle, size: Int): ByteArray {
        @Suppress("DEPRECATION")
        val descriptor = requireNotNull(bundle.getParcelable<ParcelFileDescriptor>(XlsxContract.KEY_CHUNK_FD)) { "no chunk descriptor" }
        return descriptor.use { FileInputStream(it.fileDescriptor).use { input -> input.readNBytesCompat(size) } }
    }

    private fun FileInputStream.readNBytesCompat(size: Int): ByteArray {
        val bytes = ByteArray(size)
        var done = 0
        while (done < size) {
            val read = read(bytes, done, size - done)
            if (read < 0) break
            done += read
        }
        assertEquals("the descriptor holds the announced bytes", size, done)
        return bytes
    }

    private fun withPlugin(block: (IXlsxPlugin) -> Unit) = withBoundService(ThreeTallySheetService::class.java.name) { binder ->
        block(IXlsxPlugin.Stub.asInterface(MarshallingBinder(binder)))
    }

    private fun withBoundService(className: String, block: (IBinder) -> Unit) {
        // Left-overs of an earlier test whose unbind has not reached the service yet. zh-CN: 先前测试解绑尚未到达服务时的残留.
        TallyEngine.get(context).closeToken(token)
        TallyEngine.get(context).closeToken(HostToken.of(Process.myUid(), Process.myPid(), packaged = true))
        val binderReference = AtomicReference<IBinder>()
        val connected = CountDownLatch(1)
        val connection = object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName, service: IBinder) {
                binderReference.set(service)
                connected.countDown()
            }

            override fun onServiceDisconnected(name: ComponentName) = Unit
        }
        val explicit = Intent().setComponent(ComponentName(context.packageName, className))
        assertTrue("bindService returned false", context.bindService(explicit, connection, Context.BIND_AUTO_CREATE))
        try {
            assertTrue("timed out waiting for $className", connected.await(10, TimeUnit.SECONDS))
            block(binderReference.get())
        } finally {
            context.unbindService(connection)
        }
    }

    /** Shared memory exists from API 27. zh-CN: 共享内存自 API 27 起可用. */
    private object Regions {

        fun read(bundle: Bundle, key: String, size: Int): ByteArray? =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) Api27.read(bundle, key, size) else null

        /**
         * Puts [bytes] into a read-only region under [key]; answers the region to close after the call, or null below API 27.
         * zh-CN: 把 [bytes] 放入只读区域并以 [key] 放进 [bundle]; 返回调用后要关闭的区域, API 27 以下返回 null.
         */
        fun write(bundle: Bundle, key: String, bytes: ByteArray): AutoCloseable? =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) Api27.write(bundle, key, bytes) else null

        @RequiresApi(Build.VERSION_CODES.O_MR1)
        private object Api27 {

            fun write(bundle: Bundle, key: String, bytes: ByteArray): AutoCloseable {
                val region = SharedMemory.create("tally-test-chunk", bytes.size)
                val buffer = region.mapReadWrite()
                try {
                    buffer.put(bytes)
                } finally {
                    SharedMemory.unmap(buffer)
                }
                region.setProtect(OsConstants.PROT_READ)
                bundle.putParcelable(key, region)
                return region
            }

            fun read(bundle: Bundle, key: String, size: Int): ByteArray? {
                @Suppress("DEPRECATION")
                val memory = bundle.getParcelable<SharedMemory>(key) ?: return null
                return memory.use { region ->
                    assertTrue("the region holds the announced bytes", region.size >= size)
                    val buffer = region.mapReadOnly()
                    try {
                        ByteArray(size).also { buffer.get(it) }
                    } finally {
                        SharedMemory.unmap(buffer)
                    }
                }
            }

        }

    }

    private companion object {

        val SALES_ROWS: List<Any?> = listOf(
            listOf("Item", "Quantity", "Price", "Paid", "Date"),
            listOf("Apple", 12.0, 3.5, "TRUE", 45000.0),
            listOf("Banana", 30.0, 1.25, "FALSE", 45001.0),
            listOf("橙子", 8.0, 4.0, "TRUE", 45002.0),
            listOf("Total", 50.0, 111.5, null, null),
        )

    }

}

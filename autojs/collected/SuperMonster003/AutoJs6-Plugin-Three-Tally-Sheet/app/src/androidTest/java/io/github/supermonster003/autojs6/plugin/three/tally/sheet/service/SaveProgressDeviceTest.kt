package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.os.ParcelFileDescriptor
import android.os.Process
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.MarshallingBinder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.HostToken
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.IXlsxWorkbook
import org.autojs.plugin.xlsx.api.IXlsxWriter
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxOps
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.Collections
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

/**
 * Roadmap appendix D Q43 (a), D120: `save` and the writer's `close` report progress through Binder, stage `save`, the
 * rows written so far of all rows, at most once per `PROGRESS_THROTTLE_MS`, then exactly one report of 100 % with
 * `current == total` before `onComplete`. Covers an xlsx writer of two sheets (rows counted as SXSSF puts them into the
 * package), a csv writer, a created workbook saved as csv, xlsx and xls (a copy across formats), and a csv file saved with
 * appended rows (the copy of the file plus the overlay).
 *
 * zh-CN: 路线图附录 D Q43 (a), D120: `save` 与写入器的 `close` 经 Binder 报告进度, 阶段 `save`, 已写行数 / 总行数, 每
 * `PROGRESS_THROTTLE_MS` 至多一次, `onComplete` 之前恰好一次 `current == total` 的 100 % 报告. 覆盖两个工作表的 xlsx 写入器 (行在 SXSSF
 * 写入包时计数), csv 写入器, 新建工作簿另存为 csv, xlsx 与 xls (跨格式复制), 以及追加行后保存的 csv 文件 (复制原文件加叠加层).
 */
@RunWith(AndroidJUnit4::class)
class SaveProgressDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val token: String
        get() = HostToken.of(Process.myUid(), Process.myPid())

    @Test
    fun anXlsxWriterReportsTheRowsItPutsIntoThePackage() {
        val output = scratch("writer.xlsx")
        try {
            withPlugin { plugin ->
                val writer = createWriter(plugin, output, request())
                for ((name, rows) in listOf("First" to 30_000, "Second" to 20_000)) {
                    writer.addSheet(request(XlsxContract.KEY_NAME to name, XlsxContract.KEY_HEADER_NAMES to arrayOf("id", "name"))).ok()
                    for (start in 0 until rows step CHUNK) {
                        val json = JSONArray().apply { for (n in start until start + CHUNK) put(JSONArray().put(n).put("$name $n")) }.toString()
                        addRows(writer, json, CHUNK).ok()
                    }
                }
                val run = Collected()
                assertTrue(writer.close(request(), run.callback) > 0)
                val result = run.result()
                val sheets = result.getJSONArray("sheets")
                assertEquals(30_001, sheets.getJSONObject(0).getInt("rows"))
                assertEquals(20_001, sheets.getJSONObject(1).getInt("rows"))
                run.assertReports(50_002L)
            }
        } finally {
            output.delete()
        }
    }

    @Test
    fun aCsvWriterReportsAllItsRowsWhenItCloses() {
        val output = scratch("writer.csv")
        try {
            withPlugin { plugin ->
                val writer = createWriter(plugin, output, request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_CSV))
                writer.addSheet(request(XlsxContract.KEY_HEADER_NAMES to arrayOf("name", "qty"))).ok()
                addRows(writer, """[["a",1],["b",2],["c",3]]""", 3).ok()
                val run = Collected()
                assertTrue(writer.close(request(), run.callback) > 0)
                assertEquals(4, run.result().getJSONArray("sheets").getJSONObject(0).getInt("rows"))
                run.assertReports(4L)
            }
        } finally {
            output.delete()
        }
    }

    @Test
    fun aCreatedWorkbookReportsItsRowsInEveryFormat() {
        val rows = 3_000
        withPlugin { plugin ->
            val workbook = IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.create(request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLSX)).asBinder()))
            try {
                val json = JSONArray().apply { for (n in 1..rows) put(JSONArray().put(n).put("row $n")) }.toString()
                writeRows(workbook, json, rows, XlsxContract.KEY_ROW_START to 1).ok()
                for (format in listOf(XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
                    val output = scratch("created.$format")
                    try {
                        val run = save(workbook, output, request(XlsxContract.KEY_FORMAT to format))
                        val result = run.result()
                        assertEquals(format, result.getString("format"))
                        assertEquals(format, output.length(), result.getLong("sizeBytes"))
                        run.assertReports(rows.toLong(), format)
                    } finally {
                        output.delete()
                    }
                }
            } finally {
                workbook.close()
            }
        }
    }

    @Test
    fun aCsvFileWithAppendedRowsReportsTheCopyAndTheOverlay() {
        val input = scratch("source.csv")
        val output = scratch("appended.csv")
        input.bufferedWriter(Charsets.UTF_8).use { writer ->
            writer.write("id,name\r\n")
            for (n in 1..1_000) writer.write("$n,row $n\r\n")
        }
        try {
            withPlugin { plugin ->
                val workbook = ParcelFileDescriptor.open(input, ParcelFileDescriptor.MODE_READ_ONLY).use { source ->
                    IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.open(source, request(XlsxContract.KEY_DISPLAY_NAME to input.name)).asBinder()))
                }
                try {
                    writeRows(workbook, """[[1001,"row 1001"],[1002,"row 1002"]]""", 2, XlsxContract.KEY_ROW_START to 1_002).ok()
                    val run = save(workbook, output, request())
                    assertEquals(1_003, run.result().getJSONArray("sheets").getJSONObject(0).getInt("rows"))
                    run.assertReports(1_003L)
                    assertEquals(1_003, output.readText(Charsets.UTF_8).trimEnd().lines().size)
                } finally {
                    workbook.close()
                }
            }
        } finally {
            input.delete()
            output.delete()
        }
    }

    /**
     * The progress reports and the end of one operation, the Bundles re-marshalled the way the host gets them.
     * zh-CN: 一个操作的进度报告与结束应答, Bundle 按宿主收到的方式再编组.
     */
    private inner class Collected {

        val reports: MutableList<Bundle> = Collections.synchronizedList(ArrayList())

        private val end = AtomicReference<Bundle>()

        private val done = CountDownLatch(1)

        val callback = object : IXlsxProgressCallback.Stub() {
            override fun onProgress(opId: Long, progress: Bundle) {
                reports += remarshal(progress)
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

        fun result(): JSONObject {
            assertTrue("the operation ends within 120 s", done.await(120, TimeUnit.SECONDS))
            return JSONObject(end.get().ok().getString(XlsxContract.KEY_RESULT)!!)
        }

        /**
         * Every report has stage `save` and counts that do not go back; the last one, and only it, is 100 % with
         * [rows] as both counts.
         * zh-CN: 每条报告的阶段为 `save` 且计数不回退; 最后一条且只有它是 100 %, 两个计数都等于 [rows].
         */
        fun assertReports(rows: Long, label: String = "") {
            val all = synchronized(reports) { reports.toList() }
            assertTrue("$label: at least the report of 100 %", all.isNotEmpty())
            var current = -1L
            var percent = -1
            for (report in all) {
                assertEquals(label, XlsxOps.SAVE, report.getString(XlsxContract.KEY_STAGE))
                assertTrue("$label: the rows do not go back", report.getLong(XlsxContract.KEY_CURRENT) >= current)
                assertTrue("$label: the percentage does not go back", report.getInt(XlsxContract.KEY_PERCENT) >= percent)
                current = report.getLong(XlsxContract.KEY_CURRENT)
                percent = report.getInt(XlsxContract.KEY_PERCENT)
            }
            assertEquals("$label: one report of 100 %", 1, all.count { it.getInt(XlsxContract.KEY_PERCENT) == 100 })
            val last = all.last()
            assertEquals(label, 100, last.getInt(XlsxContract.KEY_PERCENT))
            assertEquals(label, rows, last.getLong(XlsxContract.KEY_CURRENT))
            assertEquals(label, rows, last.getLong(XlsxContract.KEY_TOTAL))
        }

    }

    private fun save(workbook: IXlsxWorkbook, output: File, request: Bundle): Collected {
        val run = Collected()
        ParcelFileDescriptor.open(output, WRITE).use { target -> assertTrue(workbook.save(request, target, run.callback) > 0) }
        return run
    }

    private fun createWriter(plugin: IXlsxPlugin, output: File, request: Bundle): IXlsxWriter =
        ParcelFileDescriptor.open(output, WRITE).use { target -> IXlsxWriter.Stub.asInterface(MarshallingBinder(plugin.createWriter(target, request).asBinder())) }

    private fun addRows(writer: IXlsxWriter, json: String, rows: Int): Bundle = chunk(json, rows) { request, source -> writer.addRows(request, source) }

    private fun writeRows(workbook: IXlsxWorkbook, json: String, rows: Int, vararg entries: Pair<String, Any?>): Bundle =
        chunk(json, rows, *entries) { request, source -> workbook.writeRows(request, source) }

    /** A row chunk over a read-only descriptor, the way the host sends it. zh-CN: 经只读描述符发送行块, 与宿主的发送方式一致. */
    private fun chunk(json: String, rows: Int, vararg entries: Pair<String, Any?>, call: (Bundle, ParcelFileDescriptor) -> Bundle): Bundle {
        val bytes = json.toByteArray(Charsets.UTF_8)
        val request = request(*entries).apply {
            putInt(XlsxContract.KEY_CHUNK_BYTES, bytes.size)
            putInt(XlsxContract.KEY_ROW_COUNT, rows)
        }
        val file = scratch("chunk.json").apply { writeBytes(bytes) }
        try {
            return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { call(request, it) }
        } finally {
            file.delete()
        }
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-progress-$name").apply { delete() }

    private fun request(vararg entries: Pair<String, Any?>): Bundle = Bundle().apply {
        putInt(XlsxContract.KEY_CONTRACT_VERSION, XlsxContract.CONTRACT_VERSION)
        entries.forEach { (key, value) ->
            when (value) {
                is String -> putString(key, value)
                is Int -> putInt(key, value)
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

    private companion object {
        const val CHUNK = 5_000
        const val WRITE = ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_READ_WRITE
    }

}

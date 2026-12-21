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
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.HostToken
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.IXlsxWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.autojs.plugin.xlsx.api.XlsxOps
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

/**
 * The tools of roadmap P2.8 through Binder on a device: `run` merges the committed `multi-sheet.xlsx` and `minimal.xls`
 * samples into one xlsx (mode `sheets`, the taken name `Sales` becomes `Sales (2)`), `planSplit` / `split` on the merged
 * workbook split it back by sheet and every output holds the rows of its source sheet; splitting one sheet by rows
 * repeats the header in every output, and with `header: false` (Q30 (b), D112) counts row 1 as data; a `split` whose plan
 * was replaced by a write answers `INVALID_ARGUMENT`; `outputPassword` of a merge (Q31 (c), D113) encrypts the output
 * with itself, and a csv target refuses it. The services run in the test process, so every call goes through a
 * [MarshallingBinder].
 * zh-CN: 在设备上经 Binder 验证路线图 P2.8 的工具: `run` 把入库的 `multi-sheet.xlsx` 与 `minimal.xls` 样例合并为一个 xlsx (`sheets`
 * 模式, 被占用的名称 `Sales` 改为 `Sales (2)`), 在合并后的工作簿上 `planSplit` / `split` 按 sheet 拆回, 每个输出都是其来源 sheet 的
 * 行; 按行拆分一个 sheet 时每个输出都重复表头, `header: false` (Q30 (b), D112) 时第 1 行按数据计; 计划被写入取代后的 `split` 返回
 * `INVALID_ARGUMENT`; 合并的 `outputPassword` (Q31 (c), D113) 以其自身加密输出, csv 目标拒绝它. 服务与测试同进程, 因此每次调用都经
 * [MarshallingBinder].
 */
@RunWith(AndroidJUnit4::class)
class ToolsDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val token: String
        get() = HostToken.of(Process.myUid(), Process.myPid())

    private val tokenDirectory: File
        get() = File(File(context.cacheDir, "xlsx"), token)

    @Test
    fun mergeTwoSamplesAndSplitThemBack() {
        withPlugin { plugin ->
            val first = asset("multi-sheet.xlsx")
            val second = asset("minimal.xls")
            val expected = contents(plugin, first, "multi-sheet.xlsx") + contents(plugin, second, "minimal.xls")
            val merged = scratch("merged.xlsx")
            val parts = ArrayList<File>()
            try {
                val request = request(
                    XlsxContract.KEY_OP to XlsxOps.MERGE,
                    XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLSX,
                    XlsxContract.KEY_DISPLAY_NAMES to arrayOf("multi-sheet.xlsx", "minimal.xls"),
                )
                val document = result(runOp(plugin, request, listOf(first, second), merged))
                assertEquals(listOf("Sales", "Notes", "Numbers", "Sales (2)"), sheetNames(document))
                assertEquals(merged.length(), document.getLong("sizeBytes"))
                assertTrue(document.getJSONArray("warnings").toString(), document.getJSONArray("warnings").toString().contains("renamed"))
                val renamed = expected.mapIndexed { i, (name, rows) -> (if (i == 3) "Sales (2)" else name) to rows }
                assertEquals(renamed, contents(plugin, merged, "merged.xlsx"))

                val workbook = open(plugin, merged, XlsxContract.KEY_DISPLAY_NAME to "merged.xlsx")
                try {
                    val plan = workbook.planSplit(request(XlsxContract.KEY_BY to XlsxContract.SPLIT_BY_SHEET)).ok()
                    val names = plan.getStringArray(XlsxContract.KEY_PLAN)!!.toList()
                    assertEquals(listOf("merged-Sales.xlsx", "merged-Notes.xlsx", "merged-Numbers.xlsx", "merged-Sales (2).xlsx"), names)
                    names.forEach { parts += scratch(it) }
                    val split = result(split(workbook, plan.getString(XlsxContract.KEY_PLAN_ID)!!, parts))
                    val outputs = split.getJSONArray("outputs")
                    assertEquals(names.size, outputs.length())
                    for ((i, part) in parts.withIndex()) {
                        val output = outputs.getJSONObject(i)
                        assertEquals(names[i], output.getString("name"))
                        assertEquals(names[i], part.length(), output.getLong("sizeBytes"))
                        assertEquals(names[i], listOf(renamed[i]), contents(plugin, part, names[i]))
                    }
                } finally {
                    workbook.close()
                }
            } finally {
                merged.delete()
                parts.forEach { it.delete() }
            }
            assertEquals("no intermediate file remains", emptyList<String>(), leftovers())
        }
    }

    @Test
    fun splitByRowsRepeatsTheHeaderAndAReplacedPlanIsRefused() {
        withPlugin { plugin ->
            val source = asset("multi-sheet.xlsx")
            val numbers = contents(plugin, source, "multi-sheet.xlsx").first { it.first == "Numbers" }.second
            val parts = ArrayList<File>()
            val workbook = open(plugin, source, XlsxContract.KEY_DISPLAY_NAME to "multi-sheet.xlsx")
            try {
                val plan = workbook.planSplit(
                    request(XlsxContract.KEY_SHEET to "Numbers", XlsxContract.KEY_BY to XlsxContract.SPLIT_BY_ROWS, XlsxContract.KEY_COUNT to 8),
                ).ok()
                val names = plan.getStringArray(XlsxContract.KEY_PLAN)!!.toList()
                assertEquals(listOf("multi-sheet-1.xlsx", "multi-sheet-2.xlsx", "multi-sheet-3.xlsx"), names)
                names.forEach { parts += scratch(it) }
                result(split(workbook, plan.getString(XlsxContract.KEY_PLAN_ID)!!, parts))
                val rows = parts.mapIndexed { i, part -> contents(plugin, part, names[i]).single().second }
                rows.forEach { assertEquals(numbers.first(), it.first()) }
                assertEquals(listOf(9, 9, 5), rows.map { it.size })
                assertEquals(numbers.drop(1), rows.flatMap { it.drop(1) })

                // A write replaces the plan; INVALID_ARGUMENT crosses Binder as IllegalArgumentException.
                // zh-CN: 写入使计划作废; INVALID_ARGUMENT 经 Binder 以 IllegalArgumentException 抛出.
                val replaced = workbook.planSplit(request(XlsxContract.KEY_BY to XlsxContract.SPLIT_BY_SHEET)).ok()
                workbook.setCells(request(XlsxContract.KEY_ENTRIES to """[{"ref":"A1","v":"changed"}]""")).ok()
                val stale = replaced.getStringArray(XlsxContract.KEY_PLAN)!!.map { scratch("stale-$it") }
                try {
                    val error = assertThrows(IllegalArgumentException::class.java) { split(workbook, replaced.getString(XlsxContract.KEY_PLAN_ID)!!, stale) }
                    assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, XlsxErrorCodes.decode(error.message)?.first)
                } finally {
                    stale.forEach { it.delete() }
                }
            } finally {
                workbook.close()
                parts.forEach { it.delete() }
            }
        }
    }

    @Test
    fun splitWithoutAHeaderAndMergeWithAnOutputPassword() {
        withPlugin { plugin ->
            val source = asset("multi-sheet.xlsx")
            val second = asset("minimal.xls")
            val expected = contents(plugin, source, "multi-sheet.xlsx") + contents(plugin, second, "minimal.xls")
            val numbers = expected.first { it.first == "Numbers" }.second
            val parts = ArrayList<File>()
            val merged = scratch("own-password.xlsx")
            val text = scratch("own-password.csv")
            try {
                // Q30 (b), D112: header false counts row 1 as data, so 21 rows by 8 are 8 + 8 + 5 without a repeated header.
                // zh-CN: Q30 (b), D112: header 为 false 时第 1 行按数据计, 21 行每 8 行一份为 8 + 8 + 5, 不重复表头.
                val workbook = open(plugin, source, XlsxContract.KEY_DISPLAY_NAME to "multi-sheet.xlsx")
                try {
                    val plan = workbook.planSplit(
                        request(XlsxContract.KEY_SHEET to "Numbers", XlsxContract.KEY_BY to XlsxContract.SPLIT_BY_ROWS, XlsxContract.KEY_COUNT to 8, XlsxContract.KEY_HEADER to false),
                    ).ok()
                    val names = plan.getStringArray(XlsxContract.KEY_PLAN)!!.toList()
                    assertEquals(listOf("multi-sheet-1.xlsx", "multi-sheet-2.xlsx", "multi-sheet-3.xlsx"), names)
                    names.forEach { parts += scratch(it) }
                    result(split(workbook, plan.getString(XlsxContract.KEY_PLAN_ID)!!, parts))
                    val rows = parts.mapIndexed { i, part -> contents(plugin, part, names[i]).single().second }
                    assertEquals(listOf(8, 8, 5), rows.map { it.size })
                    assertEquals(numbers, rows.flatten())
                } finally {
                    workbook.close()
                }

                // Q31 (c), D113: outputPassword encrypts the merged workbook with itself and drops the inherited-password warning.
                // zh-CN: Q31 (c), D113: outputPassword 以其自身加密合并结果, 不再有沿用输入密码的警告.
                val inputs = listOf(source, second)
                val names = arrayOf("multi-sheet.xlsx", "minimal.xls")
                val document = result(
                    runOp(
                        plugin,
                        request(XlsxContract.KEY_OP to XlsxOps.MERGE, XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLSX, XlsxContract.KEY_DISPLAY_NAMES to names, XlsxContract.KEY_OUTPUT_PASSWORD to "device"),
                        inputs,
                        merged,
                    ),
                )
                assertTrue(document.getJSONArray("warnings").toString(), !document.getJSONArray("warnings").toString().contains("password"))
                val refused = assertThrows(IllegalStateException::class.java) { open(plugin, merged, XlsxContract.KEY_DISPLAY_NAME to "merged.xlsx").close() }
                assertEquals(XlsxErrorCodes.PASSWORD_REQUIRED, XlsxErrorCodes.decode(refused.message)?.first)
                val renamed = expected.mapIndexed { i, (name, rows) -> (if (i == 3) "Sales (2)" else name) to rows }
                assertEquals(renamed, contents(plugin, merged, "merged.xlsx", "device"))

                // A csv target refuses a password up front and accepts an explicit null. zh-CN: csv 目标事先拒绝密码, 接受显式 null.
                val csv = arrayOf(XlsxContract.KEY_OP to XlsxOps.MERGE, XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_CSV, XlsxContract.KEY_MERGE_MODE to XlsxContract.MERGE_MODE_ROWS, XlsxContract.KEY_DISPLAY_NAMES to names)
                val error = assertThrows(IllegalArgumentException::class.java) { runOp(plugin, request(*csv, XlsxContract.KEY_OUTPUT_PASSWORD to "device"), inputs, text) }
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, XlsxErrorCodes.decode(error.message)?.first)
                val plain = result(runOp(plugin, request(*csv, XlsxContract.KEY_OUTPUT_PASSWORD to null), inputs, text))
                assertTrue(plain.getJSONArray("warnings").toString(), !plain.getJSONArray("warnings").toString().contains("password"))
                assertTrue(text.length() > 0)
            } finally {
                parts.forEach { it.delete() }
                merged.delete()
                text.delete()
            }
            assertEquals("no intermediate file remains", emptyList<String>(), leftovers())
        }
    }

    private fun contents(plugin: IXlsxPlugin, file: File, name: String, password: String? = null): List<Pair<String, List<Any?>>> {
        val workbook = open(plugin, file, *listOfNotNull(XlsxContract.KEY_DISPLAY_NAME to name, password?.let { XlsxContract.KEY_PASSWORD to it }).toTypedArray())
        try {
            val info = JSONObject(workbook.info.ok().getString(XlsxContract.KEY_INFO)!!)
            val sheets = info.getJSONArray("sheets")
            return (0 until sheets.length()).map { index ->
                val sheet = sheets.getJSONObject(index).getString("name")
                sheet to readAll(workbook, sheet)
            }
        } finally {
            workbook.close()
        }
    }

    private fun readAll(workbook: IXlsxWorkbook, sheet: String): List<Any?> {
        val rows = ArrayList<Any?>()
        var from: Int? = null
        while (true) {
            val scratch = File.createTempFile("device-tools-chunk-", ".json", context.cacheDir)
            try {
                val entries = listOfNotNull(XlsxContract.KEY_SHEET to sheet, from?.let { XlsxContract.KEY_FROM to it })
                val answer = ParcelFileDescriptor.open(scratch, ParcelFileDescriptor.MODE_READ_WRITE).use { fallback ->
                    workbook.readRows(request(*entries.toTypedArray()), fallback)
                }.ok()
                rows.addAll(RowJson.decode(scratch.readBytes().copyOf(answer.getInt(XlsxContract.KEY_CHUNK_BYTES))))
                if (!answer.getBoolean(XlsxContract.KEY_HAS_MORE)) return rows
                from = answer.getInt(XlsxContract.KEY_NEXT_ROW)
            } finally {
                scratch.delete()
            }
        }
    }

    private fun sheetNames(document: JSONObject): List<String> {
        val sheets = document.getJSONArray("sheets")
        return (0 until sheets.length()).map { sheets.getJSONObject(it).getString("name") }
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-tools-$name").apply { delete() }

    private fun callback(end: AtomicReference<Bundle>, done: CountDownLatch) = object : IXlsxProgressCallback.Stub() {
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

    /** `run` with [inputs] and one output; answers the Bundle of `onComplete` or `onError`. zh-CN: 多个输入一个输出的 `run`. */
    private fun runOp(plugin: IXlsxPlugin, request: Bundle, inputs: List<File>, output: File): Bundle {
        val end = AtomicReference<Bundle>()
        val done = CountDownLatch(1)
        val sources = inputs.map { ParcelFileDescriptor.open(it, ParcelFileDescriptor.MODE_READ_ONLY) }
        val target = ParcelFileDescriptor.open(output, WRITE)
        try {
            assertTrue(plugin.run(request, sources.toTypedArray(), arrayOf(target), callback(end, done)) > 0)
        } finally {
            sources.forEach { it.close() }
            target.close()
        }
        assertTrue("the operation ends within 120 s", done.await(120, TimeUnit.SECONDS))
        return end.get()
    }

    /** `split` of the plan [planId] into [outputs]; answers the Bundle of `onComplete` or `onError`. zh-CN: 按计划 [planId] 拆分到 [outputs]. */
    private fun split(workbook: IXlsxWorkbook, planId: String, outputs: List<File>): Bundle {
        val end = AtomicReference<Bundle>()
        val done = CountDownLatch(1)
        val targets = outputs.map { ParcelFileDescriptor.open(it, WRITE) }
        try {
            assertTrue(workbook.split(request(XlsxContract.KEY_PLAN_ID to planId), targets.toTypedArray(), callback(end, done)) > 0)
        } finally {
            targets.forEach { it.close() }
        }
        assertTrue("the split ends within 120 s", done.await(120, TimeUnit.SECONDS))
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

    private companion object {
        const val WRITE = ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_READ_WRITE
        val INTERMEDIATE = listOf("src-", "plain-", "enc-", "save-")
    }

}

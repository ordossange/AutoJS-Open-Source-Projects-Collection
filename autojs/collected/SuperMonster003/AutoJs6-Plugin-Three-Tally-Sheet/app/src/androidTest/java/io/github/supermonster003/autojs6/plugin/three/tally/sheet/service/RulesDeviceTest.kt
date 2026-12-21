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
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.IXlsxWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileInputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

/**
 * Roadmap P2.5 through Binder on a device: `addRule` adds conditional formats (all eight types in xlsx, `cellIs` and
 * `expression` in xls, the others refused with `UNSUPPORTED`) and validations to a created workbook, `getRules` reads
 * them back, `clearRules` cuts a range out of them, and `save` writes them to a file that POI and the plugin read back
 * the same; a workbook opened in mode `stream` and a csv workbook refuse rules as D85 says. The services run in the test
 * process, so every call goes through a [MarshallingBinder].
 * zh-CN: 在设备上经 Binder 验证路线图 P2.5: `addRule` 为新建的工作簿添加条件格式 (xlsx 八种类型, xls 为 `cellIs` 与 `expression`,
 * 其余报 `UNSUPPORTED`) 与数据有效性, `getRules` 读回, `clearRules` 从中去掉一个范围, `save` 写成文件后由 POI 与插件读回一致;
 * 以 `stream` 模式打开的工作簿与 csv 工作簿按 D85 拒绝规则. 服务与测试同进程, 因此每次调用都经 [MarshallingBinder].
 */
@RunWith(AndroidJUnit4::class)
class RulesDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val token: String
        get() = HostToken.of(Process.myUid(), Process.myPid())

    @Test
    fun rulesAreAddedReadClearedAndSaved() {
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)) {
            val saved = scratch("saved.$format")
            try {
                withPlugin { plugin ->
                    val formats = if (format == XlsxContract.FORMAT_XLSX) CONDITIONAL_FORMATS else CONDITIONAL_FORMATS.take(2)
                    val workbook = IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.create(request(XlsxContract.KEY_FORMAT to format)).asBinder()))
                    val before: List<Pair<String, String>>
                    try {
                        val entries = (1..10).joinToString(",", "[", "]") { """{"ref":"A$it","v":$it}""" }
                        workbook.setCells(request(XlsxContract.KEY_ENTRIES to entries)).ok()
                        formats.forEach { rule -> workbook.addRule(rule(CF, "A1:A10", rule)).ok() }
                        if (format == XlsxContract.FORMAT_XLS) {
                            for (rule in CONDITIONAL_FORMATS.drop(2)) assertEquals(rule, XlsxErrorCodes.UNSUPPORTED, workbook.addRule(rule(CF, "A1:A10", rule)).errorCode())
                        }
                        VALIDATIONS.forEach { (range, rule) -> workbook.addRule(rule(DV, range, rule)).ok() }
                        val types = rules(workbook, CF).map { it.getJSONObject("rule").getString("type") }
                        assertEquals(format, formats.map { JSONObject(it).getString("type") }, types)
                        assertEquals(format, VALIDATIONS.map { it.first }, rules(workbook, DV).map { it.getString("range") })

                        // One rule of each kind loses A1:A2; the list validation on B1:B5 is not touched.
                        // zh-CN: 每条条件格式与 A 列的有效性去掉 A1:A2; B1:B5 的列表有效性不受影响.
                        val cleared = workbook.clearRules(request(XlsxContract.KEY_RANGE to "A1:A2")).ok()
                        assertEquals(format, formats.size + 1, cleared.getInt(XlsxContract.KEY_COUNT))
                        assertTrue(format, rules(workbook, CF).all { it.getString("range") == "A3:A10" })
                        assertEquals(format, listOf("A3:A10", "B1:B5"), rules(workbook, DV).map { it.getString("range") })
                        val none = workbook.clearRules(request(XlsxContract.KEY_RANGE to "Z1", XlsxContract.KEY_RULE_KIND to CF)).ok()
                        assertEquals(format, 0, none.getInt(XlsxContract.KEY_COUNT))
                        before = listOf(CF, DV).map { it to workbook.getRules(request(XlsxContract.KEY_RULE_KIND to it)).ok().getString(XlsxContract.KEY_RULES)!! }
                        save(workbook, saved, request()).ok()
                    } finally {
                        workbook.close()
                    }
                    // POI sees the rules in the file. zh-CN: POI 能在文件中看到这些规则.
                    poi(saved, format).use { book ->
                        val sheet = book.getSheetAt(0)
                        assertEquals(format, formats.size, sheet.sheetConditionalFormatting.numConditionalFormattings)
                        assertEquals(format, 2, sheet.dataValidations.size)
                    }
                    val reopened = open(plugin, saved, XlsxContract.KEY_DISPLAY_NAME to saved.name)
                    try {
                        for ((kind, json) in before) {
                            val after = reopened.getRules(request(XlsxContract.KEY_RULE_KIND to kind)).ok().getString(XlsxContract.KEY_RULES)!!
                            assertEquals("$format $kind", JSONArray(json).toString(), JSONArray(after).toString())
                        }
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
    fun streamAndTextWorkbooksRefuseRules() {
        withPlugin { plugin ->
            val streaming = open(plugin, asset("multi-sheet.xlsx"), XlsxContract.KEY_DISPLAY_NAME to "multi-sheet.xlsx", XlsxContract.KEY_MODE to XlsxContract.MODE_STREAM)
            try {
                assertEquals(XlsxErrorCodes.READ_ONLY, streaming.addRule(rule(CF, "A1", CONDITIONAL_FORMATS[1])).errorCode())
                assertEquals(XlsxErrorCodes.UNSUPPORTED, streaming.getRules(request(XlsxContract.KEY_RULE_KIND to CF)).errorCode())
                assertEquals(XlsxErrorCodes.READ_ONLY, streaming.clearRules(request(XlsxContract.KEY_RANGE to "A1")).errorCode())
            } finally {
                streaming.close()
            }
            val csv = open(plugin, asset("sales.csv"), XlsxContract.KEY_DISPLAY_NAME to "sales.csv")
            try {
                assertEquals(XlsxErrorCodes.UNSUPPORTED, csv.addRule(rule(DV, "A1", VALIDATIONS[0].second)).errorCode())
                assertEquals("[]", csv.getRules(request(XlsxContract.KEY_RULE_KIND to DV)).ok().getString(XlsxContract.KEY_RULES))
                assertEquals(0, csv.clearRules(request(XlsxContract.KEY_RANGE to "A1:B2")).ok().getInt(XlsxContract.KEY_COUNT))
            } finally {
                csv.close()
            }
            val full = open(plugin, asset("multi-sheet.xlsx"), XlsxContract.KEY_DISPLAY_NAME to "multi-sheet.xlsx")
            try {
                assertEquals("[]", full.getRules(request(XlsxContract.KEY_RULE_KIND to CF)).ok().getString(XlsxContract.KEY_RULES))
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, full.getRules(request()).errorCode())
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, full.addRule(rule(CF, "A1", """{"type":"sparkle"}""")).errorCode())
                assertEquals(XlsxErrorCodes.RANGE_INVALID, full.addRule(rule(CF, "A1:", CONDITIONAL_FORMATS[1])).errorCode())
            } finally {
                full.close()
            }
        }
    }

    private fun rule(kind: String, range: String, rule: String): Bundle =
        request(XlsxContract.KEY_RULE_KIND to kind, XlsxContract.KEY_RANGE to range, XlsxContract.KEY_RULE to rule)

    private fun rules(workbook: IXlsxWorkbook, kind: String): List<JSONObject> {
        val array = JSONArray(workbook.getRules(request(XlsxContract.KEY_RULE_KIND to kind)).ok().getString(XlsxContract.KEY_RULES)!!)
        return List(array.length()) { array.getJSONObject(it) }
    }

    private fun poi(file: File, format: String): Workbook =
        FileInputStream(file).use { input -> if (format == XlsxContract.FORMAT_XLSX) XSSFWorkbook(input) else HSSFWorkbook(input) }

    private fun scratch(name: String) = File(context.cacheDir, "device-rules-$name").apply { delete() }

    /** `save` to [output]; answers the Bundle of `onComplete` or `onError`. zh-CN: 保存到 [output]; 返回 `onComplete` 或 `onError` 的 Bundle. */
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
                else -> error("unsupported request value for $key: $value")
            }
        }
    }

    private fun Bundle.ok(): Bundle = apply {
        assertNull("${getString(XlsxContract.KEY_ERROR_CODE)}: ${getString(XlsxContract.KEY_ERROR_MESSAGE)}", getString(XlsxContract.KEY_ERROR_CODE))
    }

    private fun Bundle.errorCode(): String? = getString(XlsxContract.KEY_ERROR_CODE)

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
        const val CF = XlsxContract.RULE_CONDITIONAL_FORMAT
        const val DV = XlsxContract.RULE_VALIDATION

        /** The first two are the xls subset (D86). zh-CN: 前两条是 xls 支持的子集 (D86). */
        val CONDITIONAL_FORMATS = listOf(
            """{"type":"cellIs","operator":"between","value":3,"value2":7,"style":{"font":{"color":"#9C0006","bold":true},"fill":"#FFC7CE","border":"thin"}}""",
            """{"type":"expression","formula":"MOD(A1,2)=0","style":{"fill":"#C6EFCE"}}""",
            """{"type":"top10","rank":3,"bottom":true,"style":{"fill":"#FFEB9C"}}""",
            """{"type":"duplicateValues","style":{"fill":"#FFC7CE"}}""",
            """{"type":"uniqueValues","style":{"fill":"#C6EFCE"}}""",
            """{"type":"colorScale","colors":["#F8696B","#FFEB84","#63BE7B"]}""",
            """{"type":"dataBar","color":"#638EC6"}""",
            """{"type":"iconSet","set":"3Arrows"}""",
        )

        val VALIDATIONS = listOf(
            "A1:A10" to """{"type":"whole","operator":"between","min":1,"max":100,"prompt":{"title":"Qty","text":"1 - 100"},"error":{"style":"warning","text":"Out of range"}}""",
            "B1:B5" to """{"type":"list","values":["Yes","No"]}""",
        )
    }

}

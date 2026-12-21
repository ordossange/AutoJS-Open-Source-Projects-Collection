package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.graphics.Bitmap
import android.graphics.Color
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.os.ParcelFileDescriptor
import android.os.Process
import android.os.SystemClock
import android.util.Log
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.lifecycle.ViewModelProvider
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.MarshallingBinder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.HostToken
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ThreeTallySheetViewerActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerDocument
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerViewModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart.ChartRenderer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.IXlsxWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.autojs.plugin.xlsx.api.XlsxOps
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference
import java.util.zip.CRC32
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/**
 * ods on a device (roadmap P7.1 - P7.4, P7.6): both fixture flavours (LibreOffice and Excel) answer the reads through the
 * binder (`info`, `sheetInfo`, `getCell`, `readRows` with `cells: true`, `find`, `recalc`) and save back to ods; a
 * workbook beyond the ods limit answers `LIMIT_EXCEEDED` in `full` mode before anything is loaded and opens with the
 * streaming reader in `auto` and `stream` mode (P7.4); the three encryption methods of the
 * LibreOffice fixtures open with the right password only, a save keeps the password and `encrypt` / `decrypt` take ods;
 * the viewer shows both flavours styled and asks for the password of an encrypted one, and draws the eleven charts of
 * both chart fixtures (P7.6). Timings go to logcat under `TALLY_ODS`.
 * zh-CN: 设备上的 ods (路线图 P7.1 - P7.4, P7.6): 两种口味的夹具 (LibreOffice 与 Excel) 经 binder 回答各项读取 (`info`, `sheetInfo`, `getCell`,
 * 带 `cells: true` 的 `readRows`, `find`, `recalc`) 并保存回 ods; 超出 ods 上限的工作簿在 `full` 模式下于载入任何内容之前报 `LIMIT_EXCEEDED`,
 * 在 `auto` 与 `stream` 模式下由流式读取器打开 (P7.4); LibreOffice
 * 夹具的三种加密方式只在密码正确时打开, 保存沿用密码, `encrypt` / `decrypt` 接受 ods; 查看器带样式显示两种口味, 并为加密文件询问密码,
 * 画出两个图表夹具的十一个图表 (P7.6). 耗时以 `TALLY_ODS` 写入 logcat.
 */
@RunWith(AndroidJUnit4::class)
class OdsDeviceTest {

    @get:Rule
    val compose = createEmptyComposeRule()

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val token: String
        get() = HostToken.of(Process.myUid(), Process.myPid())

    private val tokenDirectory: File
        get() = File(File(context.cacheDir, "xlsx"), token)

    @Test
    fun bothFixtureFlavoursAnswerEveryReadAndSaveBack() {
        withPlugin { plugin ->
            for (name in FLAVOURS) {
                val saved = scratch("saved-$name")
                val started = SystemClock.elapsedRealtime()
                val workbook = open(plugin, asset("office/$name"), XlsxContract.KEY_DISPLAY_NAME to name)
                Log.i(TAG, "open $name ${SystemClock.elapsedRealtime() - started} ms")
                try {
                    val info = JSONObject(workbook.info.ok().getString(XlsxContract.KEY_INFO)!!)
                    assertEquals(name, XlsxContract.FORMAT_ODS, info.getString("format"))
                    val sheets = info.getJSONArray("sheets")
                    assertEquals(name, listOf("Values", "Second", "Hidden"), (0 until sheets.length()).map { sheets.getJSONObject(it).getString("name") })

                    val sheet = JSONObject(workbook.getSheetInfo(request(XlsxContract.KEY_SHEET to "Values")).ok().getString(XlsxContract.KEY_SHEET_INFO)!!)
                    assertEquals(name, "Values", sheet.getString("name"))
                    assertTrue(name, sheet.getInt("rows") >= 12)
                    val merges = sheet.getJSONArray("merges")
                    assertTrue(name, (0 until merges.length()).any { merges.getString(it) == "D1:E2" })

                    assertEquals(name, 1234.5, number(workbook, "B1"), 1e-9)
                    assertEquals(name, 1334.45, number(workbook, "B8"), 1e-9)
                    val cells = readPage(workbook, XlsxContract.KEY_CELLS to "true", XlsxContract.KEY_SHEET to "Values")
                    assertTrue(name, cells.contains("SUM(B1,B6)"))

                    val found = workbook.find(request(XlsxContract.KEY_KEYWORD to "second line")).ok()
                    val results = JSONArray(found.getString(XlsxContract.KEY_RESULTS)!!)
                    assertEquals(name, "B9", results.getJSONObject(0).getString("ref"))

                    val recalc = JSONObject(workbook.recalc(request()).ok().getString(XlsxContract.KEY_RESULT)!!)
                    assertTrue(name, recalc.getInt("formulas") >= 1)
                    assertEquals(name, 1334.45, number(workbook, "B8"), 1e-9)

                    workbook.setCells(request(XlsxContract.KEY_ENTRIES to """[{"ref":"B6","v":100}]""")).ok()
                    val result = JSONObject(save(workbook, saved, request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_ODS)).ok().getString(XlsxContract.KEY_RESULT)!!)
                    assertEquals(name, XlsxContract.FORMAT_ODS, result.getString("format"))
                } finally {
                    workbook.close()
                }
                val reopened = open(plugin, saved, XlsxContract.KEY_DISPLAY_NAME to saved.name)
                try {
                    assertEquals(name, 1234.5, number(reopened, "B1"), 1e-9)
                    assertEquals(name, 1334.5, number(reopened, "B8"), 1e-9)
                } finally {
                    reopened.close()
                    saved.delete()
                }
            }
        }
    }

    @Test
    fun anOdsBeyondTheLimitStreamsUnlessFullModeIsAsked() {
        val file = scratch("beyond.ods")
        try {
            writeRepeated(file, groups = 40)
            withPlugin { plugin ->
                val refused = SystemClock.elapsedRealtime()
                assertEquals(XlsxErrorCodes.LIMIT_EXCEEDED, openFailure(plugin, file, null, XlsxContract.KEY_MODE to XlsxContract.MODE_FULL))
                Log.i(TAG, "refuse full ${SystemClock.elapsedRealtime() - refused} ms")
                for (mode in listOf(XlsxContract.MODE_AUTO, XlsxContract.MODE_STREAM)) {
                    val started = SystemClock.elapsedRealtime()
                    val workbook = open(plugin, file, XlsxContract.KEY_DISPLAY_NAME to file.name, XlsxContract.KEY_MODE to mode)
                    try {
                        val info = JSONObject(workbook.info.ok().getString(XlsxContract.KEY_INFO)!!)
                        assertEquals(mode, XlsxContract.MODE_STREAM, info.getString("mode"))
                        assertEquals(mode, 1.0, number(workbook, "CV400000", "Big"), 0.0)
                    } finally {
                        workbook.close()
                    }
                    Log.i(TAG, "stream $mode ${SystemClock.elapsedRealtime() - started} ms")
                }
            }
        } finally {
            file.delete()
        }
    }

    @Test
    fun encryptedOdsOpensWithItsPasswordOnlyAndStaysEncrypted() {
        withPlugin { plugin ->
            for (name in ENCRYPTED) {
                val file = asset("office/$name")
                assertEquals(name, XlsxErrorCodes.PASSWORD_REQUIRED, openFailure(plugin, file, null))
                assertEquals(name, XlsxErrorCodes.WRONG_PASSWORD, openFailure(plugin, file, "wrong-$PASSWORD"))
                val saved = scratch("saved-$name")
                val started = SystemClock.elapsedRealtime()
                val workbook = open(plugin, file, XlsxContract.KEY_DISPLAY_NAME to name, XlsxContract.KEY_PASSWORD to PASSWORD)
                Log.i(TAG, "open $name ${SystemClock.elapsedRealtime() - started} ms")
                try {
                    assertEquals(name, 42.0, number(workbook, "B1", "Secret"), 0.0)
                    val saveStarted = SystemClock.elapsedRealtime()
                    save(workbook, saved, request(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_ODS)).ok()
                    Log.i(TAG, "save encrypted $name ${SystemClock.elapsedRealtime() - saveStarted} ms")
                } finally {
                    workbook.close()
                }
                assertEquals(name, XlsxErrorCodes.PASSWORD_REQUIRED, openFailure(plugin, saved, null))
                val reopened = open(plugin, saved, XlsxContract.KEY_DISPLAY_NAME to saved.name, XlsxContract.KEY_PASSWORD to PASSWORD)
                try {
                    assertEquals(name, 42.0, number(reopened, "B1", "Secret"), 0.0)
                } finally {
                    reopened.close()
                    saved.delete()
                }
            }

            val plain = asset("office/lo-features.ods")
            val sealed = scratch("sealed.ods")
            val opened = scratch("opened.ods")
            try {
                val encrypt = runOp(plugin, cryptRequest(XlsxOps.ENCRYPT, plain.name, PASSWORD), plain, sealed)
                assertEquals(XlsxContract.FORMAT_ODS, result(encrypt).getString("format"))
                assertEquals(XlsxErrorCodes.PASSWORD_REQUIRED, openFailure(plugin, sealed, null))
                val decrypt = runOp(plugin, cryptRequest(XlsxOps.DECRYPT, sealed.name, PASSWORD), sealed, opened)
                assertEquals(XlsxContract.FORMAT_ODS, result(decrypt).getString("format"))
                val workbook = open(plugin, opened, XlsxContract.KEY_DISPLAY_NAME to opened.name)
                try {
                    assertEquals(1234.5, number(workbook, "B1"), 1e-9)
                } finally {
                    workbook.close()
                }
            } finally {
                sealed.delete()
                opened.delete()
            }
            assertEquals(emptyList<String>(), tokenDirectory.list().orEmpty().filter { it.startsWith("ods-") })
        }
    }

    @Test
    fun theViewerDrawsTheChartsOfBothFlavours() {
        val renderer = ChartRenderer(CHART_DENSITY)
        for (name in CHART_FIXTURES) {
            val file = scratch("charts-$name").apply { asset("office/$name").copyTo(this, overwrite = true) }
            try {
                ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
                    await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
                    val document = model(scenario).document
                    assertEquals(name, listOf("Data", "Charts"), document.sheets.map { it.name })
                    scenario.onActivity { model(it).document.selectSheet(document.sheets[1]) }
                    val frame = await(scenario) { it.document.frame?.takeIf { f -> f.sheet.name == "Charts" && it.document.phase == ViewerDocument.Phase.Ready } }
                    val read = frame.floats.filter { it.float.kind == FloatKind.CHART }.map { it.float.chart as? ChartModel }
                    assertEquals(name, emptyList<Int>(), read.indices.filter { read[it] == null })
                    val models = read.requireNoNulls()
                    assertEquals(name, CHART_TITLES, models.map { it.title })
                    assertTrue(name, models.map { it.type }.containsAll(listOf(XlsxContract.CHART_TYPE_COLUMN, XlsxContract.CHART_TYPE_LINE, XlsxContract.CHART_TYPE_PIE)))
                    for (model in models) {
                        val started = SystemClock.elapsedRealtime()
                        val bitmap = renderer.render(model, CHART_WIDTH, CHART_HEIGHT)
                        try {
                            assertTrue("$name ${model.title} draws nothing", inked(bitmap) > INK_MIN)
                        } finally {
                            bitmap.recycle()
                        }
                        Log.i(TAG, "draw $name ${model.title} ${SystemClock.elapsedRealtime() - started} ms")
                    }
                }
            } finally {
                file.delete()
            }
        }
    }

    @Test
    fun theViewerShowsBothFlavoursStyledAndAsksForThePassword() {
        for (name in FLAVOURS) {
            val file = scratch("view-$name").apply { asset("office/$name").copyTo(this, overwrite = true) }
            try {
                ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, file)).use { scenario ->
                    await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
                    val document = model(scenario).document
                    assertEquals(name, listOf("Values", "Second", "Hidden"), document.sheets.map { it.name })
                    assertEquals(name, listOf(false, false, true), document.sheets.map { it.hidden })
                    val frame = document.frame!!
                    assertTrue(name, frame.styled)
                    assertTrue(name, frame.merges.any { it == CellRange(1, 4, 2, 5) })
                    val rows = rows(document, 1..8)
                    // The 0.00 data style of B1 is not imported (D245) and counts into ODS_LOSSY. zh-CN: B1 的 0.00 数字样式不导入 (D245), 计入 ODS_LOSSY.
                    assertEquals(name, "1234.5", rows[0].cell(2)?.text)
                    assertEquals(name, "bold", rows[0].cell(3)?.text)
                    assertEquals(name, "SUM(B1,B6)", rows[7].cell(2)?.formula)
                }
            } finally {
                file.delete()
            }
        }
        val encrypted = scratch("view-encrypted.ods").apply { asset("office/lo-encrypted-odf12.ods").copyTo(this, overwrite = true) }
        try {
            ActivityScenario.launch<ThreeTallySheetViewerActivity>(ViewerFiles.viewIntent(context, encrypted)).use { scenario ->
                val asked = await(scenario) { it.document.phase as? ViewerDocument.Phase.Password }
                assertFalse(asked.wrong)
                scenario.onActivity { model(it).submitPassword("wrong") }
                await(scenario) { (it.document.phase as? ViewerDocument.Phase.Password)?.takeIf { p -> p.wrong } }
                scenario.onActivity { model(it).submitPassword(PASSWORD) }
                await(scenario) { it.document.frame?.takeIf { _ -> it.document.phase == ViewerDocument.Phase.Ready } }
                assertEquals("42", rows(model(scenario).document, 1..1)[0].cell(2)?.text)
            }
        } finally {
            encrypted.delete()
        }
    }

    // ---------------------------------------------------------------- helpers

    /**
     * An ods whose rows repeat a hundred filled cells, [groups] times ten thousand rows: a few kilobytes that hold
     * [groups] million cells.
     * zh-CN: 行内重复一百个有值单元格, 共 [groups] 组每组一万行的 ods: 几 KB 的文件含 [groups] 百万个单元格.
     */
    private fun writeRepeated(file: File, groups: Int) {
        val rows = (1..groups).joinToString("") {
            """<table:table-row table:number-rows-repeated="10000"><table:table-cell office:value-type="float" office:value="1" table:number-columns-repeated="100"/></table:table-row>"""
        }
        val content = """<?xml version="1.0" encoding="UTF-8"?>""" +
            """<office:document-content xmlns:office="urn:oasis:names:tc:opendocument:xmlns:office:1.0" xmlns:table="urn:oasis:names:tc:opendocument:xmlns:table:1.0" office:version="1.2">""" +
            """<office:body><office:spreadsheet><table:table table:name="Big"><table:table-column table:number-columns-repeated="100"/>$rows</table:table></office:spreadsheet></office:body></office:document-content>"""
        val manifest = """<?xml version="1.0" encoding="UTF-8"?>""" +
            """<manifest:manifest xmlns:manifest="urn:oasis:names:tc:opendocument:xmlns:manifest:1.0" manifest:version="1.2">""" +
            """<manifest:file-entry manifest:full-path="/" manifest:media-type="$MIME"/>""" +
            """<manifest:file-entry manifest:full-path="content.xml" manifest:media-type="text/xml"/></manifest:manifest>"""
        ZipOutputStream(file.outputStream().buffered()).use { zip ->
            val mime = MIME.toByteArray()
            zip.putNextEntry(ZipEntry("mimetype").apply {
                method = ZipEntry.STORED
                size = mime.size.toLong()
                compressedSize = mime.size.toLong()
                crc = CRC32().also { it.update(mime) }.value
            })
            zip.write(mime)
            zip.closeEntry()
            zip.putNextEntry(ZipEntry("content.xml"))
            zip.write(content.toByteArray())
            zip.closeEntry()
            zip.putNextEntry(ZipEntry("META-INF/manifest.xml"))
            zip.write(manifest.toByteArray())
            zip.closeEntry()
        }
    }

    /** Sampled pixels darker than light grey. zh-CN: 抽样像素中比浅灰更深的个数. */
    private fun inked(bitmap: Bitmap): Int {
        var count = 0
        for (y in 0 until bitmap.height step 2) for (x in 0 until bitmap.width step 2) {
            val p = bitmap.getPixel(x, y)
            if (Color.red(p) + Color.green(p) + Color.blue(p) < INK_SUM) count++
        }
        return count
    }

    private fun number(workbook: IXlsxWorkbook, ref: String, sheet: String = "Values"): Double {
        val value = workbook.getCell(request(XlsxContract.KEY_REF to ref, XlsxContract.KEY_SHEET to sheet)).ok().getString(XlsxContract.KEY_VALUE)!!
        return JSONArray("[$value]").getDouble(0)
    }

    /** The JSON text of the first `readRows` page. zh-CN: 第一页 `readRows` 的 JSON 文本. */
    private fun readPage(workbook: IXlsxWorkbook, vararg entries: Pair<String, Any?>): String {
        val scratch = File.createTempFile("device-chunk-", ".json", context.cacheDir)
        try {
            val answer = ParcelFileDescriptor.open(scratch, ParcelFileDescriptor.MODE_READ_WRITE).use { fallback ->
                workbook.readRows(request(*entries), fallback)
            }.ok()
            return scratch.readBytes().copyOf(answer.getInt(XlsxContract.KEY_CHUNK_BYTES)).toString(Charsets.UTF_8)
        } finally {
            scratch.delete()
        }
    }

    private fun cryptRequest(op: String, name: String, password: String?): Bundle {
        val entries = listOfNotNull(XlsxContract.KEY_OP to op, XlsxContract.KEY_DISPLAY_NAMES to arrayOf(name), password?.let { XlsxContract.KEY_PASSWORD to it })
        return request(*entries.toTypedArray())
    }

    private fun result(answer: Bundle): JSONObject = JSONObject(answer.ok().getString(XlsxContract.KEY_RESULT)!!)

    private fun openFailure(plugin: IXlsxPlugin, file: File, password: String?, vararg extra: Pair<String, Any?>): String? {
        val entries = listOfNotNull(XlsxContract.KEY_DISPLAY_NAME to file.name, password?.let { XlsxContract.KEY_PASSWORD to it }) + extra
        val error = assertThrows(IllegalStateException::class.java) { open(plugin, file, *entries.toTypedArray()).close() }
        assertTrue("the refused open leaves no copy", tokenDirectory.listFiles().orEmpty().none { it.name.startsWith("wb-") })
        return XlsxErrorCodes.decode(error.message)?.first
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-ods-$name").apply { delete() }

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
            workbook.save(request, target, callback)
        } catch (e: IllegalStateException) {
            return Bundle().apply { putString(XlsxContract.KEY_ERROR_CODE, XlsxErrorCodes.decode(e.message)?.first) }
        } finally {
            target.close()
        }
        assertTrue("the save ends within 120 s", done.await(120, TimeUnit.SECONDS))
        return end.get()
    }

    private fun runOp(plugin: IXlsxPlugin, request: Bundle, input: File, output: File): Bundle {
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
        val source = ParcelFileDescriptor.open(input, ParcelFileDescriptor.MODE_READ_ONLY)
        val target = ParcelFileDescriptor.open(output, ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_READ_WRITE)
        try {
            assertTrue(plugin.run(request, arrayOf(source), arrayOf(target), callback) > 0)
        } finally {
            source.close()
            target.close()
        }
        assertTrue("the operation ends within 120 s", done.await(120, TimeUnit.SECONDS))
        return end.get()
    }

    private fun open(plugin: IXlsxPlugin, file: File, vararg entries: Pair<String, Any?>): IXlsxWorkbook =
        ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY).use { source ->
            IXlsxWorkbook.Stub.asInterface(MarshallingBinder(plugin.open(source, request(*entries)).asBinder()))
        }

    private fun asset(name: String): File = File(context.cacheDir, "device-" + name.substringAfterLast('/')).apply {
        if (!exists()) InstrumentationRegistry.getInstrumentation().context.assets.open(name).use { input -> outputStream().use { input.copyTo(it) } }
    }

    private fun request(vararg entries: Pair<String, Any?>): Bundle = Bundle().apply {
        putInt(XlsxContract.KEY_CONTRACT_VERSION, XlsxContract.CONTRACT_VERSION)
        entries.forEach { (key, value) ->
            when (value) {
                null -> putString(key, null)
                "true" -> putBoolean(key, true)
                is String -> putString(key, value)
                is Int -> putInt(key, value)
                is Array<*> -> putStringArray(key, value.map { it as String }.toTypedArray())
                else -> error("unsupported request value for $key: $value")
            }
        }
    }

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

    private fun withPlugin(block: (IXlsxPlugin) -> Unit) {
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

    private fun model(scenario: ActivityScenario<ThreeTallySheetViewerActivity>): ViewerViewModel {
        var model: ViewerViewModel? = null
        scenario.onActivity { model = model(it) }
        return model!!
    }

    private fun model(activity: ThreeTallySheetViewerActivity): ViewerViewModel = ViewModelProvider(activity)[ViewerViewModel::class.java]

    private fun <T : Any> await(scenario: ActivityScenario<ThreeTallySheetViewerActivity>, probe: (ViewerViewModel) -> T?): T {
        val deadline = SystemClock.uptimeMillis() + TIMEOUT_MS
        while (true) {
            var value: T? = null
            scenario.onActivity { value = probe(model(it)) }
            value?.let { return it }
            if (SystemClock.uptimeMillis() > deadline) fail("timed out; phase=" + model(scenario).document.phase)
            SystemClock.sleep(POLL_MS)
        }
    }

    private fun rows(document: ViewerDocument, range: IntRange): List<GridRow> {
        val latch = CountDownLatch(1)
        var rows: List<GridRow> = emptyList()
        document.withSource { _, content ->
            try {
                rows = range.map { content!!.row(it) }
            } finally {
                latch.countDown()
            }
        }
        assertTrue(latch.await(TIMEOUT_MS, TimeUnit.MILLISECONDS))
        return rows
    }

    private companion object {
        const val TAG = "TALLY_ODS"
        const val PASSWORD = "Tally-ODS-2026"
        const val MIME = "application/vnd.oasis.opendocument.spreadsheet"
        const val TIMEOUT_MS = 60_000L
        const val POLL_MS = 50L
        val FLAVOURS = listOf("lo-features.ods", "excel-features.ods")
        val ENCRYPTED = listOf("lo-encrypted-odf12.ods", "lo-encrypted-odf11.ods", "lo-encrypted-latest.ods")
        val CHART_FIXTURES = listOf("lo-charts.ods", "excel-charts.ods")
        val CHART_TITLES = listOf("column-clustered", "column-stacked", "bar-percent", "line", "line-smooth", "pie", "doughnut", "area", "scatter", "radar", "bubble")
        const val CHART_DENSITY = 2f
        const val CHART_WIDTH = 960
        const val CHART_HEIGHT = 576
        const val INK_SUM = 600
        const val INK_MIN = 200
    }

}

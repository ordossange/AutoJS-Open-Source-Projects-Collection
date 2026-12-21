package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.graphics.BitmapFactory
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.os.ParcelFileDescriptor
import android.os.Process
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.MarshallingBinder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.OoxmlCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.HostToken
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.autojs.plugin.xlsx.api.IXlsxPlugin
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.IXlsxWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.autojs.plugin.xlsx.api.XlsxOps
import org.json.JSONArray
import org.json.JSONObject
import org.junit.AfterClass
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicReference

/**
 * `planRenderImage` / `renderImage` through Binder on a device (roadmap P10.2 / P10.3, D252, D345 - D349): a file, the rows
 * of a script and a workbook handle (its unsaved changes included) render, an ods through the book opener too; png, jpg
 * and webp carry their magic bytes and the sizes of the result are those of the decoded files; password, sheet and range
 * errors are those of `open` / `readRows`; a render beyond the ceilings answers `LIMIT_EXCEEDED` with the largest scale
 * that fits; 50 000 rows page within the ceilings with continuous rows and no merged region cut, and a cancelled paged
 * render empties every page; a write retires the plan of a workbook. The services run in the test process, so every call
 * goes through a [MarshallingBinder].
 * zh-CN: 在设备上经 Binder 验证 `planRenderImage` / `renderImage` (路线图 P10.2 / P10.3, D252, D345 - D349): 文件, 脚本给出的行与工作簿句柄
 * (含未保存的修改) 都能渲染, ods 同样经 BookOpener; png, jpg 与 webp 带有各自的文件头, 结果中的尺寸与解码后的文件一致; 密码, sheet 与 range 的
 * 错误与 `open` / `readRows` 相同; 超出上限的渲染返回带可容纳最大比例的 `LIMIT_EXCEEDED`; 5 万行在上限内分页, 行连续且合并区域不被切开, 取消分页渲染
 * 后各页均被清空; 写入使工作簿的计划作废. 服务与测试同进程, 因此每次调用都经 [MarshallingBinder].
 */
@RunWith(AndroidJUnit4::class)
class RenderImageDeviceTest {

    private val context: Context
        get() = InstrumentationRegistry.getInstrumentation().targetContext

    private val token: String
        get() = HostToken.of(Process.myUid(), Process.myPid())

    private val tokenDirectory: File
        get() = File(File(context.cacheDir, "xlsx"), token)

    @Test
    fun aFileRendersInEveryFormatWithTheSizesOfItsFiles() {
        withPlugin { plugin ->
            val source = asset("multi-sheet.xlsx")
            val cases = listOf(
                Triple(XlsxContract.IMAGE_FORMAT_PNG, "numbers.png", arrayOf<Pair<String, Any?>>()),
                Triple(XlsxContract.IMAGE_FORMAT_JPG, "numbers.jpg", arrayOf<Pair<String, Any?>>(XlsxContract.KEY_IMAGE_FORMAT to XlsxContract.IMAGE_FORMAT_JPG, XlsxContract.KEY_QUALITY to 80)),
                Triple(XlsxContract.IMAGE_FORMAT_WEBP, "numbers.webp", arrayOf<Pair<String, Any?>>(XlsxContract.KEY_OUTPUT_NAME to "numbers.webp")),
            )
            val sizes = ArrayList<Pair<Int, Int>>()
            for ((format, name, extra) in cases) {
                val output = scratch(name)
                try {
                    val request = request(
                        XlsxContract.KEY_OP to XlsxOps.RENDER_IMAGE, XlsxContract.KEY_SHEET to "Numbers",
                        XlsxContract.KEY_DISPLAY_NAMES to arrayOf("multi-sheet.xlsx"), *extra,
                    )
                    val document = result(runOp(plugin, request, listOf(source), listOf(output)))
                    assertEquals(name, format, document.getString("format"))
                    assertEquals(name, "[]", document.getJSONArray("warnings").toString())
                    val page = document.getJSONArray("pages").let { assertEquals(name, 1, it.length()); it.getJSONObject(0) }
                    assertEquals(name, 1, page.getInt("index"))
                    assertTrue(name, page.getString("range").startsWith("A1:"))
                    checkFile(name, output, format, page)
                    checkRowHeights(name, page)
                    sizes += page.getInt("width") to page.getInt("height")
                } finally {
                    output.delete()
                }
            }
            assertEquals("the format does not change the size", 1, sizes.distinct().size)
            assertEquals("no intermediate file remains", emptyList<String>(), leftovers())
        }
    }

    @Test
    fun theRowsOfAScriptAndAWorkbookWithUnsavedChangesRender() {
        withPlugin { plugin ->
            val rows = scratch("rows.json").apply { writeText("""[["Name","Score"],["Alice",3],["Bob",4.5],["Carol",null],["Dan",true]]""") }
            val output = scratch("rows.png")
            try {
                fun rendered(vararg entries: Pair<String, Any?>): JSONObject {
                    val request = request(XlsxContract.KEY_OP to XlsxOps.RENDER_IMAGE, XlsxContract.KEY_SOURCE_KIND to XlsxContract.SOURCE_ROWS, *entries)
                    val page = result(runOp(plugin, request, listOf(rows), listOf(output))).getJSONArray("pages").getJSONObject(0)
                    checkFile("rows", output, XlsxContract.IMAGE_FORMAT_PNG, page)
                    return page
                }
                val captioned = rendered(XlsxContract.KEY_HEADER to true, XlsxContract.KEY_TITLE to "Scores")
                val titled = rendered(XlsxContract.KEY_HEADER to true)
                val plain = rendered(XlsxContract.KEY_HEADER to false)
                // D348: the titles take the place of the first row; the caption adds its line above the table.
                // zh-CN: D348: 列标题占据第一行的位置; 标题说明在表格上方增加一行.
                assertEquals("A1:B5", plain.getString("range"))
                assertEquals("A1:B5", titled.getString("range"))
                assertEquals(plain.getInt("height"), titled.getInt("height"))
                assertEquals(CAPTION_DP, captioned.getInt("height") - titled.getInt("height"))
                val specs = """[{"key":2,"title":"Score","align":"right"},{"key":"A","title":"Name","width":120}]"""
                val laid = rendered(XlsxContract.KEY_COLUMN_SPECS to specs, XlsxContract.KEY_RANGE to "A1:B3")
                assertEquals("A1:B3", laid.getString("range"))
                assertTrue(laid.toString(), laid.getInt("width") > 120)
            } finally {
                rows.delete()
                output.delete()
            }

            val first = scratch("workbook-1.png")
            val second = scratch("workbook-2.png")
            val workbook = open(plugin, asset("multi-sheet.xlsx"), XlsxContract.KEY_DISPLAY_NAME to "multi-sheet.xlsx")
            try {
                val before = result(renderWorkbook(workbook, request(XlsxContract.KEY_SHEET to "Numbers"), listOf(first))).getJSONArray("pages").getJSONObject(0)
                checkFile("before", first, XlsxContract.IMAGE_FORMAT_PNG, before)
                checkRowHeights("before", before)
                // An unsaved cell far to the right widens the used range and the image. zh-CN: 右侧远处未保存的单元格使已用范围与图片变宽.
                workbook.setCells(request(XlsxContract.KEY_SHEET to "Numbers", XlsxContract.KEY_ENTRIES to """[{"ref":"J1","v":"a long text far to the right"}]""")).ok()
                val after = result(renderWorkbook(workbook, request(XlsxContract.KEY_SHEET to "Numbers"), listOf(second))).getJSONArray("pages").getJSONObject(0)
                checkFile("after", second, XlsxContract.IMAGE_FORMAT_PNG, after)
                assertTrue(after.getString("range"), after.getString("range").matches(Regex("A1:J\\d+")))
                assertTrue("$before -> $after", after.getInt("width") > before.getInt("width"))
                assertEquals(before.getInt("height"), after.getInt("height"))
            } finally {
                workbook.close()
                first.delete()
                second.delete()
            }
            assertEquals("no intermediate file remains", emptyList<String>(), leftovers())
        }
    }

    @Test
    fun anOdsRendersThroughTheBookOpener() {
        withPlugin { plugin ->
            val output = scratch("ods.png")
            try {
                val request = request(XlsxContract.KEY_OP to XlsxOps.RENDER_IMAGE, XlsxContract.KEY_DISPLAY_NAMES to arrayOf("lo-features.ods"))
                val document = result(runOp(plugin, request, listOf(asset("office/lo-features.ods")), listOf(output)))
                checkFile("ods", output, XlsxContract.IMAGE_FORMAT_PNG, document.getJSONArray("pages").getJSONObject(0))
            } finally {
                output.delete()
            }
        }
    }

    @Test
    fun passwordSheetAndRangeErrorsAreThoseOfOpenAndRead() {
        withPlugin { plugin ->
            val plain = asset("multi-sheet.xlsx")
            val encrypted = scratch("encrypted.xlsx").apply { OoxmlCrypto.encrypt(plain, this, PASSWORD) }
            val output = scratch("errors.png")
            try {
                fun renderCode(file: File, vararg entries: Pair<String, Any?>): String? =
                    runOp(plugin, request(XlsxContract.KEY_OP to XlsxOps.RENDER_IMAGE, XlsxContract.KEY_DISPLAY_NAMES to arrayOf("book.xlsx"), *entries), listOf(file), listOf(output))
                        .getString(XlsxContract.KEY_ERROR_CODE)
                fun openCode(vararg entries: Pair<String, Any?>): String? = try {
                    open(plugin, encrypted, XlsxContract.KEY_DISPLAY_NAME to "book.xlsx", *entries).close()
                    null
                } catch (e: IllegalStateException) {
                    XlsxErrorCodes.decode(e.message)?.first
                }
                assertEquals(XlsxErrorCodes.PASSWORD_REQUIRED, openCode())
                assertEquals(openCode(), renderCode(encrypted))
                assertEquals(XlsxErrorCodes.WRONG_PASSWORD, openCode(XlsxContract.KEY_PASSWORD to "wrong"))
                assertEquals(openCode(XlsxContract.KEY_PASSWORD to "wrong"), renderCode(encrypted, XlsxContract.KEY_PASSWORD to "wrong"))
                assertNull(renderCode(encrypted, XlsxContract.KEY_PASSWORD to PASSWORD))
                assertTrue(output.length() > 0)

                val workbook = open(plugin, plain, XlsxContract.KEY_DISPLAY_NAME to "multi-sheet.xlsx")
                try {
                    val addressing = listOf(
                        XlsxContract.KEY_SHEET to "Missing",
                        XlsxContract.KEY_RANGE to "A1:XFE2",
                        XlsxContract.KEY_RANGE to "not a range",
                    )
                    for (entry in addressing) {
                        val read = readCode(workbook, entry)
                        assertNotNull(entry.toString(), read)
                        assertEquals(entry.toString(), read, renderCode(plain, entry))
                        assertEquals(entry.toString(), read, workbook.planRenderImage(request(entry)).getString(XlsxContract.KEY_ERROR_CODE))
                        assertEquals("a failed render leaves an empty output", 0L, output.length())
                    }
                    assertEquals(XlsxErrorCodes.SHEET_NOT_FOUND, readCode(workbook, XlsxContract.KEY_SHEET to "Missing"))
                    assertEquals(XlsxErrorCodes.RANGE_INVALID, readCode(workbook, XlsxContract.KEY_RANGE to "A1:XFE2"))
                } finally {
                    workbook.close()
                }

                // Options out of range are refused before the operation starts. zh-CN: 越界的选项在操作开始之前即被拒绝.
                val refused = assertThrows(IllegalArgumentException::class.java) { renderCode(plain, XlsxContract.KEY_SCALE to 9.0) }
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, XlsxErrorCodes.decode(refused.message)?.first)
            } finally {
                encrypted.delete()
                output.delete()
            }
            assertEquals("no intermediate file remains", emptyList<String>(), leftovers())
        }
    }

    @Test
    fun aRenderBeyondTheCeilingsNamesTheLargestScaleThatFits() {
        withPlugin { plugin ->
            val source = asset("multi-sheet.xlsx")
            val workbook = open(plugin, source, XlsxContract.KEY_DISPLAY_NAME to "multi-sheet.xlsx")
            try {
                val wide = arrayOf<Pair<String, Any?>>(XlsxContract.KEY_SHEET to "Numbers", XlsxContract.KEY_RANGE to "A1:ZZ21")
                val refused = workbook.planRenderImage(request(*wide, XlsxContract.KEY_SCALE to 4.0))
                assertEquals(XlsxErrorCodes.LIMIT_EXCEEDED, refused.getString(XlsxContract.KEY_ERROR_CODE))
                assertTrue(refused.containsKey(XlsxContract.KEY_MAX_SCALE))
                val best = refused.getDouble(XlsxContract.KEY_MAX_SCALE)
                assertTrue("$best", best >= XlsxContract.MIN_RENDER_SCALE && best < 4.0)
                val fits = JSONArray(workbook.planRenderImage(request(*wide, XlsxContract.KEY_SCALE to best)).ok().getString(XlsxContract.KEY_RENDER_PLAN)!!)
                assertTrue(fits.getJSONObject(0).getInt("width") <= XlsxContract.MAX_RENDER_SIDE)
                assertEquals(XlsxErrorCodes.LIMIT_EXCEEDED, workbook.planRenderImage(request(*wide, XlsxContract.KEY_SCALE to best + 0.01)).getString(XlsxContract.KEY_ERROR_CODE))

                // The run answers the same scale. zh-CN: run 返回相同的比例.
                val run = runOp(
                    plugin,
                    request(XlsxContract.KEY_OP to XlsxOps.PLAN_RENDER_IMAGE, XlsxContract.KEY_DISPLAY_NAMES to arrayOf("multi-sheet.xlsx"), *wide, XlsxContract.KEY_SCALE to 4.0),
                    listOf(source),
                    emptyList(),
                )
                assertEquals(XlsxErrorCodes.LIMIT_EXCEEDED, run.getString(XlsxContract.KEY_ERROR_CODE))
                assertEquals(best, run.getDouble(XlsxContract.KEY_MAX_SCALE), 0.0)

                // Without a scale that fits there is no maxScale. zh-CN: 没有可容纳的比例时不带 maxScale.
                val hopeless = workbook.planRenderImage(request(XlsxContract.KEY_SHEET to "Numbers", XlsxContract.KEY_RANGE to "B1:XFD21"))
                assertEquals(XlsxErrorCodes.LIMIT_EXCEEDED, hopeless.getString(XlsxContract.KEY_ERROR_CODE))
                assertFalse(hopeless.containsKey(XlsxContract.KEY_MAX_SCALE))
            } finally {
                workbook.close()
            }
        }
    }

    @Test
    fun fiftyThousandRowsPageWithinTheCeilingsWithoutGapsOrCutMerges() {
        withPlugin { plugin ->
            val source = fiftyThousand()
            val planned = runOp(plugin, request(XlsxContract.KEY_OP to XlsxOps.PLAN_RENDER_IMAGE, *LARGE), listOf(source), emptyList()).ok()
            val plan = JSONArray(planned.getString(XlsxContract.KEY_RENDER_PLAN)!!)
            val planId = planned.getString(XlsxContract.KEY_PLAN_ID)!!
            val n = plan.length()
            assertTrue("$n pages", n in 2..XlsxContract.MAX_RENDER_PAGES)
            var expected = 1
            for (k in 0 until n) {
                val page = plan.getJSONObject(k)
                val width = page.getInt("width")
                val height = page.getInt("height")
                assertEquals(k + 1, page.getInt("index"))
                assertEquals("rows-${k + 1}.png", page.getString("name"))
                assertTrue("page ${k + 1}: $width x $height", width <= XlsxContract.MAX_RENDER_SIDE && height <= XlsxContract.MAX_RENDER_SIDE)
                assertTrue("page ${k + 1}: $width x $height", width.toLong() * height <= XlsxContract.MAX_RENDER_PIXELS)
                val (first, last) = rows(page.getString("range"))
                assertEquals("page ${k + 1} continues the rows", expected, first)
                assertTrue(last >= first)
                // No merged region straddles the cut after this page. zh-CN: 没有合并区域跨越本页之后的切点.
                if (k < n - 1) assertTrue("page ${k + 1} ends inside a merge at row $last", MERGES.none { it <= last && last < it + MERGE_ROWS - 1 })
                expected = last + 1
            }
            assertEquals("the pages cover every row", LARGE_ROWS + 1, expected - 1)

            val outputs = (1..n).map { scratch("rows-$it.png") }
            try {
                val document = result(runOp(plugin, request(XlsxContract.KEY_OP to XlsxOps.RENDER_IMAGE, *LARGE, XlsxContract.KEY_PLAN_ID to planId), listOf(source), outputs))
                val pages = document.getJSONArray("pages")
                assertEquals(n, pages.length())
                for (k in 0 until n) {
                    val page = pages.getJSONObject(k)
                    assertEquals(plan.getJSONObject(k).getInt("width"), page.getInt("width"))
                    assertEquals(plan.getJSONObject(k).getInt("height"), page.getInt("height"))
                    assertEquals(plan.getJSONObject(k).getString("range"), page.getString("range"))
                    checkFile("rows-${k + 1}.png", outputs[k], XlsxContract.IMAGE_FORMAT_PNG, page)
                }
                // A plan whose layout keys changed is stale, even when the pages stay the same. zh-CN: 布局键改变后计划即失效, 即使各页不变.
                val stale = runOp(plugin, request(XlsxContract.KEY_OP to XlsxOps.RENDER_IMAGE, *LARGE, XlsxContract.KEY_MAX_ROWS to 2000, XlsxContract.KEY_PLAN_ID to planId), listOf(source), outputs)
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, stale.getString(XlsxContract.KEY_ERROR_CODE))
                assertTrue(outputs.all { it.length() == 0L })
            } finally {
                outputs.forEach { it.delete() }
            }
            assertEquals("no intermediate file remains", emptyList<String>(), leftovers())
        }
    }

    @Test
    fun aCancelledPagedRenderEmptiesEveryPage() {
        withPlugin { plugin ->
            val source = fiftyThousand()
            val planned = runOp(plugin, request(XlsxContract.KEY_OP to XlsxOps.PLAN_RENDER_IMAGE, *LARGE), listOf(source), emptyList()).ok()
            val n = JSONArray(planned.getString(XlsxContract.KEY_RENDER_PLAN)!!).length()
            val outputs = (1..n).map { scratch("cancel-$it.png") }
            val written = AtomicBoolean(false)
            try {
                val request = request(XlsxContract.KEY_OP to XlsxOps.RENDER_IMAGE, *LARGE, XlsxContract.KEY_PLAN_ID to planned.getString(XlsxContract.KEY_PLAN_ID))
                val answer = runOp(plugin, request, listOf(source), outputs) { opId ->
                    // Cancel once the first page is on disk. zh-CN: 第一页写出后取消.
                    if (outputs[0].length() > 0 && written.compareAndSet(false, true)) plugin.cancel(opId)
                }
                assertTrue("a page was written before the cancel", written.get())
                assertEquals(XlsxErrorCodes.CANCELLED, answer.getString(XlsxContract.KEY_ERROR_CODE))
                assertEquals("every page is emptied", List(n) { 0L }, outputs.map { it.length() })
            } finally {
                outputs.forEach { it.delete() }
            }
            assertEquals("no intermediate file remains", emptyList<String>(), leftovers())
        }
    }

    @Test
    fun aWorkbookPlanPagesItsRowsAndAWriteRetiresIt() {
        withPlugin { plugin ->
            val workbook = open(plugin, asset("multi-sheet.xlsx"), XlsxContract.KEY_DISPLAY_NAME to "multi-sheet.xlsx")
            val layout = arrayOf<Pair<String, Any?>>(
                XlsxContract.KEY_SHEET to "Numbers", XlsxContract.KEY_PAGES to true, XlsxContract.KEY_MAX_ROWS to 5, XlsxContract.KEY_OUTPUT_NAME to "numbers.png",
            )
            val outputs = ArrayList<File>()
            try {
                val planned = workbook.planRenderImage(request(*layout)).ok()
                val plan = JSONArray(planned.getString(XlsxContract.KEY_RENDER_PLAN)!!)
                val planId = planned.getString(XlsxContract.KEY_PLAN_ID)!!
                val n = plan.length()
                assertTrue("$n pages: $plan", n >= 2)
                checkRowHeights("page 1", plan.getJSONObject(0))
                var expected = 1
                for (k in 0 until n) {
                    val page = plan.getJSONObject(k)
                    assertEquals("numbers-${k + 1}.png", page.getString("name"))
                    val (first, last) = rows(page.getString("range"))
                    assertEquals(expected, first)
                    assertTrue("page ${k + 1} has at most 5 rows", last - first + 1 in 1..5)
                    expected = last + 1
                }
                (1..n).forEach { outputs += scratch("numbers-$it.png") }

                // The layout keys must be those of the plan, and one output per page. zh-CN: 布局键须与计划一致, 每页一个输出.
                val changed = assertThrows(IllegalArgumentException::class.java) {
                    renderWorkbook(workbook, request(*layout, XlsxContract.KEY_MAX_ROWS to 6, XlsxContract.KEY_PLAN_ID to planId), outputs)
                }
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, XlsxErrorCodes.decode(changed.message)?.first)
                val short = assertThrows(IllegalArgumentException::class.java) {
                    renderWorkbook(workbook, request(*layout, XlsxContract.KEY_PLAN_ID to planId), outputs.dropLast(1))
                }
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, XlsxErrorCodes.decode(short.message)?.first)

                // Style keys may differ from the plan. zh-CN: 样式键可以与计划不同.
                val document = result(
                    renderWorkbook(workbook, request(*layout, XlsxContract.KEY_PLAN_ID to planId, XlsxContract.KEY_GRID_LINES to false, XlsxContract.KEY_BACKGROUND to "#FFFFEE"), outputs),
                )
                val pages = document.getJSONArray("pages")
                assertEquals(n, pages.length())
                for (k in 0 until n) {
                    assertEquals(plan.getJSONObject(k).getInt("height"), pages.getJSONObject(k).getInt("height"))
                    checkFile("numbers-${k + 1}.png", outputs[k], XlsxContract.IMAGE_FORMAT_PNG, pages.getJSONObject(k))
                }

                // More than one page without a plan fails in the operation. zh-CN: 不带计划且多于一页时在操作中失败.
                val single = renderWorkbook(workbook, request(*layout), outputs.take(1))
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, single.getString(XlsxContract.KEY_ERROR_CODE))
                assertEquals(0L, outputs[0].length())

                // A write retires the plan. zh-CN: 写入使计划作废.
                val next = workbook.planRenderImage(request(*layout)).ok()
                workbook.setCells(request(XlsxContract.KEY_SHEET to "Numbers", XlsxContract.KEY_ENTRIES to """[{"ref":"A1","v":"changed"}]""")).ok()
                val stale = assertThrows(IllegalArgumentException::class.java) {
                    renderWorkbook(workbook, request(*layout, XlsxContract.KEY_PLAN_ID to next.getString(XlsxContract.KEY_PLAN_ID)), outputs)
                }
                assertEquals(XlsxErrorCodes.INVALID_ARGUMENT, XlsxErrorCodes.decode(stale.message)?.first)
            } finally {
                workbook.close()
                outputs.forEach { it.delete() }
            }
        }
    }

    @Test
    fun aTransparentBackgroundStaysTransparentInPngAndTurnsWhiteInJpg() {
        withPlugin { plugin ->
            val rows = scratch("blank.json").apply { writeText("""[["a","b"],["c","d"]]""") }
            val png = scratch("blank.png")
            val jpg = scratch("blank.jpg")
            try {
                val style = arrayOf<Pair<String, Any?>>(
                    XlsxContract.KEY_OP to XlsxOps.RENDER_IMAGE, XlsxContract.KEY_SOURCE_KIND to XlsxContract.SOURCE_ROWS,
                    XlsxContract.KEY_BACKGROUND to "#00000000", XlsxContract.KEY_GRID_LINES to false,
                )
                result(runOp(plugin, request(*style), listOf(rows), listOf(png)))
                result(runOp(plugin, request(*style, XlsxContract.KEY_IMAGE_FORMAT to XlsxContract.IMAGE_FORMAT_JPG), listOf(rows), listOf(jpg)))
                val clear = BitmapFactory.decodeFile(png.path)
                val white = BitmapFactory.decodeFile(jpg.path)
                try {
                    assertEquals(0, clear.getPixel(1, 1) ushr 24)
                    // D349: jpg has no alpha, so the background is laid over white. zh-CN: D349: jpg 没有透明度, 背景叠加在白色上.
                    val pixel = white.getPixel(1, 1)
                    assertTrue(Integer.toHexString(pixel), listOf(16, 8, 0).all { (pixel ushr it and 0xFF) >= 250 })
                } finally {
                    clear.recycle()
                    white.recycle()
                }
            } finally {
                rows.delete()
                png.delete()
                jpg.delete()
            }
        }
    }

    // ---- helpers ---------------------------------------------------------------------------------------------------

    /** Checks the magic bytes of [file] and that its decoded size and length are those of [page]. zh-CN: 核对文件头, 解码尺寸与长度. */
    private fun checkFile(label: String, file: File, format: String, page: JSONObject) {
        val head = file.inputStream().use { input -> ByteArray(12).also { assertEquals(label, 12, input.read(it)) } }
        val magic = when (format) {
            XlsxContract.IMAGE_FORMAT_PNG -> head[0] == 0x89.toByte() && String(head, 1, 3, Charsets.US_ASCII) == "PNG"
            XlsxContract.IMAGE_FORMAT_JPG -> head[0] == 0xFF.toByte() && head[1] == 0xD8.toByte() && head[2] == 0xFF.toByte()
            else -> String(head, 0, 4, Charsets.US_ASCII) == "RIFF" && String(head, 8, 4, Charsets.US_ASCII) == "WEBP"
        }
        assertTrue("$label is $format", magic)
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(file.path, bounds)
        assertEquals(label, page.getInt("width"), bounds.outWidth)
        assertEquals(label, page.getInt("height"), bounds.outHeight)
        assertEquals(label, file.length(), page.getLong("sizeBytes"))
    }

    /** The first and the last row of an A1 range. zh-CN: A1 范围的首行与末行. */
    /**
     * Checks that the rows of [page], rendered at scale 1 (one pixel per dp, whatever the screen density), are drawn with
     * a height: multi-sheet.xlsx has no `<sheetFormatPr>`, whose rows POI reads 0 high (decision D352).
     *
     * zh-CN: 检查按比例 1 渲染 (每 dp 一个像素, 与屏幕密度无关) 的 [page] 各行画出了高度: multi-sheet.xlsx 没有 `<sheetFormatPr>`, POI 把其行读成
     * 0 高 (决策 D352).
     */
    private fun checkRowHeights(label: String, page: JSONObject) {
        val (first, last) = rows(page.getString("range"))
        val least = ((last - first + 1) * MIN_ROW_DP).toInt()
        assertTrue("$label: ${page.getInt("height")} px for rows $first - $last", page.getInt("height") >= least)
    }

    private fun rows(range: String): Pair<Int, Int> {
        val match = requireNotNull(Regex("[A-Z]+(\\d+):[A-Z]+(\\d+)").matchEntire(range)) { range }
        return match.groupValues[1].toInt() to match.groupValues[2].toInt()
    }

    private fun readCode(workbook: IXlsxWorkbook, entry: Pair<String, Any?>): String? {
        val scratch = File.createTempFile("device-render-chunk-", ".json", context.cacheDir)
        try {
            return ParcelFileDescriptor.open(scratch, ParcelFileDescriptor.MODE_READ_WRITE).use { fallback ->
                workbook.readRows(request(entry), fallback)
            }.getString(XlsxContract.KEY_ERROR_CODE)
        } finally {
            scratch.delete()
        }
    }

    /**
     * 50 000 data rows under a frozen header, three columns, a merged block of [MERGE_ROWS] rows in column C at each of
     * [MERGES]; written once for the class.
     * zh-CN: 冻结表头下 5 万行数据, 三列, 在 [MERGES] 的每个位置于 C 列合并 [MERGE_ROWS] 行; 整个测试类只写一次.
     */
    private fun fiftyThousand(): File {
        val file = File(context.cacheDir, "device-render-rows-50k.xlsx")
        if (file.exists()) return file
        val partial = File(context.cacheDir, "device-render-rows-50k.partial")
        SXSSFWorkbook(200).use { workbook ->
            val sheet = workbook.createSheet("Rows")
            sheet.createRow(0).apply {
                createCell(0).setCellValue("No")
                createCell(1).setCellValue("Name")
                createCell(2).setCellValue("Value")
            }
            for (i in 1..LARGE_ROWS) {
                val row = sheet.createRow(i)
                row.createCell(0).setCellValue(i.toDouble())
                row.createCell(1).setCellValue("row $i")
                row.createCell(2).setCellValue(i * 1.5)
            }
            MERGES.forEach { first -> sheet.addMergedRegion(CellRangeAddress(first - 1, first + MERGE_ROWS - 2, 2, 2)) }
            sheet.createFreezePane(0, 1)
            FileOutputStream(partial).use { workbook.write(it) }
            workbook.dispose()
        }
        assertTrue(partial.renameTo(file))
        return file
    }

    private fun scratch(name: String) = File(context.cacheDir, "device-render-$name").apply { delete() }

    private fun callback(end: AtomicReference<Bundle>, done: CountDownLatch, hook: ((Long) -> Unit)?) = object : IXlsxProgressCallback.Stub() {
        override fun onProgress(opId: Long, progress: Bundle) {
            hook?.invoke(opId)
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

    /** `run` with [inputs] and [outputs]; answers the Bundle of `onComplete` or `onError`. zh-CN: 多个输入与输出的 `run`. */
    private fun runOp(plugin: IXlsxPlugin, request: Bundle, inputs: List<File>, outputs: List<File>, hook: ((Long) -> Unit)? = null): Bundle {
        val end = AtomicReference<Bundle>()
        val done = CountDownLatch(1)
        val sources = inputs.map { ParcelFileDescriptor.open(it, ParcelFileDescriptor.MODE_READ_ONLY) }
        val targets = outputs.map { ParcelFileDescriptor.open(it, WRITE) }
        try {
            assertTrue(plugin.run(request, sources.toTypedArray(), targets.toTypedArray(), callback(end, done, hook)) > 0)
        } finally {
            sources.forEach { it.close() }
            targets.forEach { it.close() }
        }
        assertTrue("the operation ends within $TIMEOUT_S s", done.await(TIMEOUT_S, TimeUnit.SECONDS))
        return end.get()
    }

    /** `renderImage` of a workbook into [outputs]; answers the Bundle of `onComplete` or `onError`. zh-CN: 工作簿的 `renderImage`. */
    private fun renderWorkbook(workbook: IXlsxWorkbook, request: Bundle, outputs: List<File>): Bundle {
        val end = AtomicReference<Bundle>()
        val done = CountDownLatch(1)
        val targets = outputs.map { ParcelFileDescriptor.open(it, WRITE) }
        try {
            assertTrue(workbook.renderImage(request, targets.toTypedArray(), callback(end, done, null)) > 0)
        } finally {
            targets.forEach { it.close() }
        }
        assertTrue("the render ends within $TIMEOUT_S s", done.await(TIMEOUT_S, TimeUnit.SECONDS))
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
                is String -> putString(key, value)
                is Int -> putInt(key, value)
                is Double -> putDouble(key, value)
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

    companion object {
        private const val WRITE = ParcelFileDescriptor.MODE_CREATE or ParcelFileDescriptor.MODE_TRUNCATE or ParcelFileDescriptor.MODE_READ_WRITE
        private val INTERMEDIATE = listOf("src-", "plain-", "enc-", "save-")
        private const val PASSWORD = "render-device"
        private const val TIMEOUT_S = 300L

        /** The caption line at scale 1 (RenderPlanner.CAPTION). zh-CN: 比例 1 时的标题行 (RenderPlanner.CAPTION). */
        private const val CAPTION_DP = 28
        private const val MIN_ROW_DP = 15f
        private const val LARGE_ROWS = 50_000
        private const val MERGE_ROWS = 3

        /** First rows of the merged blocks of the 50 000-row fixture. zh-CN: 5 万行夹具中各合并块的首行. */
        private val MERGES = (50..LARGE_ROWS - MERGE_ROWS step 997).toList()

        private val LARGE = arrayOf<Pair<String, Any?>>(
            XlsxContract.KEY_DISPLAY_NAMES to arrayOf("rows-50k.xlsx"), XlsxContract.KEY_SCALE to 0.5, XlsxContract.KEY_PAGES to true,
            XlsxContract.KEY_OUTPUT_NAME to "rows.png",
        )

        @JvmStatic
        @AfterClass
        fun deleteTheLargeFixture() {
            val context = InstrumentationRegistry.getInstrumentation().targetContext
            File(context.cacheDir, "device-render-rows-50k.xlsx").delete()
        }
    }

}

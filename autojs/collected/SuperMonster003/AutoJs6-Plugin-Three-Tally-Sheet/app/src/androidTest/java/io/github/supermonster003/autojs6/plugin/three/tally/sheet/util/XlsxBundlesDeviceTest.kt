package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

import android.os.Bundle
import android.os.Parcel
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/**
 * The Bundle side of requests and answers on a real framework (roadmap P0.4): answers survive a parcel round trip,
 * request Bundles validate like the JVM maps of `XlsxOptionsTest` (including the number types of roadmap D50), and
 * oversized requests fail with `LIMIT_EXCEEDED`.
 * zh-CN: 在真实框架上验证请求与应答的 Bundle 一侧 (路线图 P0.4): 应答经 parcel 往返不变, 请求 Bundle 的校验与 `XlsxOptionsTest`
 * 中 JVM Map 的校验一致 (含路线图 D50 的数字类型), 超大请求报 `LIMIT_EXCEEDED`.
 */
@RunWith(AndroidJUnit4::class)
class XlsxBundlesDeviceTest {

    /** Writes [bundle] into a parcel and reads it back, as Binder does. zh-CN: 像 Binder 那样把 [bundle] 写入 parcel 再读回. */
    private fun roundTrip(bundle: Bundle): Bundle {
        val parcel = Parcel.obtain()
        return try {
            parcel.writeBundle(bundle)
            parcel.setDataPosition(0)
            requireNotNull(parcel.readBundle(javaClass.classLoader)).apply { keySet() }
        } finally {
            parcel.recycle()
        }
    }

    private fun assertCode(code: String, block: () -> Unit) {
        assertEquals(code, assertThrows(XlsxFailure::class.java) { block() }.code)
    }

    private fun request(build: Bundle.() -> Unit): XlsxOptions = XlsxBundles.options(roundTrip(Bundle().apply(build)))

    @Test
    fun answersSurviveAParcelRoundTrip() {
        val answer = XlsxBundles.toBundle(
            mapOf(
                XlsxContract.KEY_CONTRACT_VERSION to XlsxContract.CONTRACT_VERSION,
                "absent" to null,
                "rows" to 3L,
                "ratio" to 0.5,
                "ok" to true,
                "widths" to doubleArrayOf(8.43, 20.0),
                "names" to arrayOf("Sales", null, "Notes"),
                "nested" to mapOf("sheet" to "Sales", "index" to 1, "hidden" to false),
            ),
        )
        val read = roundTrip(answer)
        assertEquals(setOf(XlsxContract.KEY_CONTRACT_VERSION, "rows", "ratio", "ok", "widths", "names", "nested"), read.keySet())
        assertEquals(XlsxContract.CONTRACT_VERSION, read.getInt(XlsxContract.KEY_CONTRACT_VERSION))
        assertEquals(3L, read.getLong("rows"))
        assertEquals(0.5, read.getDouble("ratio"), 0.0)
        assertTrue(read.getBoolean("ok"))
        assertArrayEquals(doubleArrayOf(8.43, 20.0), read.getDoubleArray("widths"), 0.0)
        assertArrayEquals(arrayOf("Sales", null, "Notes"), read.getStringArray("names"))
        val nested = requireNotNull(read.getBundle("nested"))
        assertEquals("Sales", nested.getString("sheet"))
        assertEquals(1, nested.getInt("index"))
        assertFalse(nested.getBoolean("hidden", true))

        val values = XlsxBundles.values(read)
        assertEquals(read.keySet(), values.keys)
        assertNull(values["absent"])
        assertThrows(IllegalArgumentException::class.java) { XlsxBundles.toBundle(mapOf("list" to listOf(1, 2))) }
        assertThrows(IllegalArgumentException::class.java) { XlsxBundles.toBundle(mapOf("numbers" to arrayOf(1, 2))) }
    }

    @Test
    fun requestBundlesValidateLikeMaps() {
        val options = request {
            putInt(XlsxContract.KEY_CONTRACT_VERSION, XlsxContract.CONTRACT_VERSION)
            putString(XlsxContract.KEY_SHEET, "Sales")
            putString(XlsxContract.KEY_RANGE, "A1:D20")
            putString(XlsxContract.KEY_COLUMN, "C")
            putString(XlsxContract.KEY_FORMAT, XlsxContract.FORMAT_XLS)
            putString(XlsxContract.KEY_MODE, XlsxContract.MODE_STREAM)
            putStringArray("headers", arrayOf("Item", null))
            putIntArray("columns", intArrayOf(1, 3))
            putString("laterOptionalKey", "ignored")
        }
        assertEquals(XlsxContract.CONTRACT_VERSION, options.contractVersion())
        assertEquals(SheetSelector.Name("Sales"), options.sheet())
        assertEquals(CellRange(1, 1, 20, 4), options.range(SheetLimits.XLSX))
        assertEquals(3, options.column(SheetLimits.XLS))
        assertEquals(XlsxContract.FORMAT_XLS, options.format())
        assertEquals(XlsxContract.MODE_STREAM, options.mode())
        assertEquals(listOf("Item", null), options.stringArray("headers"))
        assertArrayEquals(intArrayOf(1, 3), options.intArray("columns"))

        assertCode(XlsxErrorCodes.INVALID_ARGUMENT) { XlsxBundles.options(Bundle()).contractVersion() }
        assertCode(XlsxErrorCodes.INVALID_ARGUMENT) { XlsxBundles.options(null).contractVersion() }
        assertCode(XlsxErrorCodes.UNSUPPORTED) { request { putInt(XlsxContract.KEY_CONTRACT_VERSION, XlsxContract.MAX_CONTRACT_VERSION + 1) }.contractVersion() }
        assertCode(XlsxErrorCodes.RANGE_INVALID) { request { putString(XlsxContract.KEY_RANGE, "A1:IW1") }.range(SheetLimits.XLS) }
        assertCode(XlsxErrorCodes.INVALID_ARGUMENT) { request { putString(XlsxContract.KEY_SHEET, "a"); putInt(XlsxContract.KEY_SHEET_INDEX, 1) }.sheet() }
        assertCode(XlsxErrorCodes.INVALID_ARGUMENT) { request { putString(XlsxContract.KEY_MODE, "lazy") }.mode() }
    }

    @Test
    fun wholeNumbersArriveInAnyNumberType() {
        // Roadmap D50: the host may convert a script number to Int, Long or Double. zh-CN: 路线图 D50: 宿主可能把脚本数字转换为 Int, Long 或 Double.
        val whole = listOf<Bundle.() -> Unit>(
            { putInt(XlsxContract.KEY_SHEET_INDEX, 2) },
            { putLong(XlsxContract.KEY_SHEET_INDEX, 2L) },
            { putDouble(XlsxContract.KEY_SHEET_INDEX, 2.0) },
            { putFloat(XlsxContract.KEY_SHEET_INDEX, 2.0f) },
            { putShort(XlsxContract.KEY_SHEET_INDEX, 2) },
            { putByte(XlsxContract.KEY_SHEET_INDEX, 2) },
        )
        whole.forEach { assertEquals(SheetSelector.Index(2), request(it).sheet()) }
        assertEquals(65_536, request { putDouble(XlsxContract.KEY_FROM, 65_536.0) }.row(XlsxContract.KEY_FROM, SheetLimits.XLS))
        assertCode(XlsxErrorCodes.INVALID_ARGUMENT) { request { putDouble(XlsxContract.KEY_SHEET_INDEX, 2.5) }.sheet() }
        assertCode(XlsxErrorCodes.INVALID_ARGUMENT) { request { putLong(XlsxContract.KEY_SHEET_INDEX, Int.MAX_VALUE + 1L) }.sheet() }
        assertCode(XlsxErrorCodes.INVALID_ARGUMENT) { request { putDouble(XlsxContract.KEY_SHEET_INDEX, Double.NaN) }.sheet() }
        assertCode(XlsxErrorCodes.INVALID_ARGUMENT) { request { putString(XlsxContract.KEY_SHEET_INDEX, "2") }.sheet() }
        assertCode(XlsxErrorCodes.RANGE_INVALID) { request { putLong(XlsxContract.KEY_FROM, 1_048_577L) }.row(XlsxContract.KEY_FROM, SheetLimits.XLSX) }
        assertEquals(0.25, requireNotNull(request { putFloat("ratio", 0.25f) }.double("ratio")), 0.0)
    }

    @Test
    fun oversizedRequestsFailWithLimitExceeded() {
        XlsxBundles.checkRequestSize(null)
        XlsxBundles.checkRequestSize(Bundle().apply { putString(XlsxContract.KEY_RANGE, "A1:XFD1048576") })
        // Parcels store strings as UTF-16, so 40000 characters take about 80 KB. zh-CN: parcel 以 UTF-16 存字符串, 40000 个字符约 80 KB.
        val large = Bundle().apply { putString("text", "x".repeat(40_000)) }
        assertTrue(XlsxBundles.parcelSize(large) > XlsxContract.MAX_OPTIONS_BYTES)
        assertCode(XlsxErrorCodes.LIMIT_EXCEEDED) { XlsxBundles.checkRequestSize(large) }
    }

}

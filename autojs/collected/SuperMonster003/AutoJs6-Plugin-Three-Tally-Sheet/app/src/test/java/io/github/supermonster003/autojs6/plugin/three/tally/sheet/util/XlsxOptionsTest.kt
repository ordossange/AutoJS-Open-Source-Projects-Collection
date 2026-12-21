package io.github.supermonster003.autojs6.plugin.three.tally.sheet.util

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

/**
 * Option validation of a request (host contract "Conventions", roadmap D30, D50) and the failure model.
 * zh-CN: 请求选项校验 (宿主契约 "Conventions", 路线图 D30, D50) 与失败模型.
 */
class XlsxOptionsTest {

    private fun options(vararg entries: Pair<String, Any?>) = XlsxOptions(MapValues(mapOf(*entries)))

    @Test
    fun `the contract version is required and must be supported`() {
        listOf<Any>(1, 1L, 1.0, 1.0f).forEach { assertEquals(1, options(XlsxContract.KEY_CONTRACT_VERSION to it).contractVersion()) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options().contractVersion() }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_CONTRACT_VERSION to "1").contractVersion() }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_CONTRACT_VERSION to 1.5).contractVersion() }
        // Roadmap D266: the plugin reports maximum contract version 2, so requests of a contract 2 host pass.
        // zh-CN: 路线图 D266: 插件报告的最大契约版本是 2, 契约 2 宿主的请求可以通过.
        assertEquals(2, options(XlsxContract.KEY_CONTRACT_VERSION to 2).contractVersion())
        val newer = expectFailure(XlsxErrorCodes.UNSUPPORTED) { options(XlsxContract.KEY_CONTRACT_VERSION to 3).contractVersion() }
        assertEquals("UNSUPPORTED: contract version 3 is outside 1..2", newer.message)
        expectFailure(XlsxErrorCodes.UNSUPPORTED) { options(XlsxContract.KEY_CONTRACT_VERSION to 0).contractVersion() }
    }

    @Test
    fun `unknown keys are ignored`() {
        val options = options(XlsxContract.KEY_CONTRACT_VERSION to 1, "futureKey" to Any(), "futureFlag" to "x")
        assertEquals(1, options.contractVersion())
        assertEquals(SheetSelector.FirstVisible, options.sheet())
        assertEquals(XlsxContract.MODE_AUTO, options.mode())
    }

    @Test
    fun `D50 whole numbers arrive in any number type`() {
        listOf<Any>(7, 7L, 7.toShort(), 7.toByte(), 7.0, 7.0f).forEach { assertEquals("$it", 7, options("x" to it).int("x")) }
        assertEquals(Int.MAX_VALUE, options("x" to Int.MAX_VALUE.toLong()).int("x"))
        assertEquals(Int.MIN_VALUE, options("x" to Int.MIN_VALUE.toDouble()).int("x"))
        assertEquals(0, options("x" to -0.0).int("x"))
        assertNull(options().int("x"))
        assertNull(options("x" to null).int("x"))
        listOf<Any>(
            7.5, 7.5f, Double.NaN, Double.POSITIVE_INFINITY, Int.MAX_VALUE + 1L, Int.MIN_VALUE - 1L, 2_147_483_648.0, 1e300, "7", true,
            intArrayOf(7),
        ).forEach { expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options("x" to it).int("x") } }
        assertEquals(5, options("x" to 5).int("x", 1..10, 3))
        assertEquals(3, options().int("x", 1..10, 3))
        assertEquals("INVALID_ARGUMENT: x 11 is outside 1..10", expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options("x" to 11).int("x", 1..10, 3) }.message)
    }

    @Test
    fun `decimal numbers accept every finite number type`() {
        listOf<Any>(2, 2L, 2.0f, 2.0, 2.toShort(), 2.toByte()).forEach { assertEquals(2.0, options("x" to it).double("x")!!, 0.0) }
        assertEquals(0.25, options("x" to 0.25f).double("x")!!, 0.0)
        assertNull(options().double("x"))
        listOf<Any>(Double.NaN, Float.NEGATIVE_INFINITY, "2", false).forEach { expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options("x" to it).double("x") } }
    }

    @Test
    fun `strings, booleans and arrays are typed`() {
        assertEquals("a", options("s" to "a").string("s"))
        assertNull(options().string("s"))
        assertEquals("INVALID_ARGUMENT: s must be a String, not Integer", expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options("s" to 1).string("s") }.message)
        assertTrue(options("b" to true).boolean("b", false))
        assertFalse(options().boolean("b", false))
        assertTrue(options("b" to null).boolean("b", true))
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options("b" to "true").boolean("b", false) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options("b" to 1).boolean("b", false) }

        assertEquals(listOf("a", null), options("a" to arrayOf("a", null)).stringArray("a"))
        assertEquals(listOf("a", null), options("a" to listOf("a", null)).stringArray("a"))
        assertEquals(emptyList<String?>(), options("a" to emptyArray<String>()).stringArray("a"))
        assertNull(options().stringArray("a"))
        listOf<Any>(arrayOf(1), listOf(1), "a", intArrayOf(1)).forEach { expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options("a" to it).stringArray("a") } }

        assertArrayEquals(intArrayOf(1, 2), options("i" to intArrayOf(1, 2)).intArray("i"))
        assertNull(options().intArray("i"))
        listOf<Any>(arrayOf(1), listOf(1), longArrayOf(1)).forEach { expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options("i" to it).intArray("i") } }
    }

    @Test
    fun `choices, formats and modes`() {
        // Every contract format is a valid choice; ods too since the ODS bridge (roadmap P7.1).
        // zh-CN: 契约中的每种格式都是有效选项; ODS 桥 (路线图 P7.1) 之后 ods 也是.
        XlsxContract.FORMATS.forEach { assertEquals(it, options(XlsxContract.KEY_FORMAT to it).format()) }
        assertNull(options().format())
        assertEquals(XlsxContract.FORMAT_ODS, options(XlsxContract.KEY_SOURCE_FORMAT to XlsxContract.FORMAT_ODS).format(XlsxContract.KEY_SOURCE_FORMAT))
        val failure = expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_FORMAT to "numbers").format() }
        assertTrue(failure.message!!, failure.message!!.startsWith("INVALID_ARGUMENT: format \"numbers\" is not one of "))
        assertEquals(XlsxContract.FORMAT_CSV, options(XlsxContract.KEY_SOURCE_FORMAT to "csv").format(XlsxContract.KEY_SOURCE_FORMAT))
        assertEquals(XlsxContract.MODE_AUTO, options().mode())
        assertEquals(XlsxContract.MODE_STREAM, options(XlsxContract.KEY_MODE to XlsxContract.MODE_STREAM).mode())
        assertEquals(XlsxContract.MODE_FULL, options(XlsxContract.KEY_MODE to XlsxContract.MODE_FULL).mode())
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_MODE to "lazy").mode() }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_MODE to 1).mode() }
        assertEquals("b", options("c" to "b").choice("c", setOf("a", "b"), "a"))
        assertEquals("a", options().choice("c", setOf("a", "b"), "a"))
    }

    @Test
    fun `ranges, columns and rows follow the format limits`() {
        assertEquals(CellRange(1, 1, 20, 4), options(XlsxContract.KEY_RANGE to "A1:D20").range(SheetLimits.XLSX))
        assertNull(options().range(SheetLimits.XLSX))
        expectFailure(XlsxErrorCodes.RANGE_INVALID) { options(XlsxContract.KEY_RANGE to "A1:IW1").range(SheetLimits.XLS) }
        expectFailure(XlsxErrorCodes.RANGE_INVALID) { options(XlsxContract.KEY_RANGE to "nonsense").range(SheetLimits.XLSX) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_RANGE to 5).range(SheetLimits.XLSX) }
        assertEquals(CellRange(2, 2, 3, 3), options(XlsxContract.KEY_MERGES to "B2:C3").range(SheetLimits.XLSX, XlsxContract.KEY_MERGES))

        assertEquals(3, options(XlsxContract.KEY_COLUMN to "C").column(SheetLimits.XLSX))
        assertNull(options().column(SheetLimits.XLSX))
        expectFailure(XlsxErrorCodes.RANGE_INVALID) { options(XlsxContract.KEY_COLUMN to "C1").column(SheetLimits.XLSX) }
        expectFailure(XlsxErrorCodes.RANGE_INVALID) { options(XlsxContract.KEY_COLUMN to "IW").column(SheetLimits.XLS) }

        assertEquals(65_536, options(XlsxContract.KEY_FROM to 65_536.0).row(XlsxContract.KEY_FROM, SheetLimits.XLS))
        assertNull(options().row(XlsxContract.KEY_FROM, SheetLimits.XLSX))
        assertEquals("RANGE_INVALID: from 0: rows count from 1", expectFailure(XlsxErrorCodes.RANGE_INVALID) { options(XlsxContract.KEY_FROM to 0).row(XlsxContract.KEY_FROM, SheetLimits.XLSX) }.message)
        expectFailure(XlsxErrorCodes.RANGE_INVALID) { options(XlsxContract.KEY_FROM to 65_537).row(XlsxContract.KEY_FROM, SheetLimits.XLS) }
        expectFailure(XlsxErrorCodes.RANGE_INVALID) { options(XlsxContract.KEY_FROM to 1_048_577L).row(XlsxContract.KEY_FROM, SheetLimits.XLSX) }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_FROM to 1.5).row(XlsxContract.KEY_FROM, SheetLimits.XLSX) }
    }

    @Test
    fun `a sheet is chosen by name or 1-based index, never both`() {
        assertEquals(SheetSelector.FirstVisible, options().sheet())
        assertEquals(SheetSelector.Name("Sales"), options(XlsxContract.KEY_SHEET to "Sales").sheet())
        assertEquals("names are exact", SheetSelector.Name(" "), options(XlsxContract.KEY_SHEET to " ").sheet())
        assertEquals(SheetSelector.Index(2), options(XlsxContract.KEY_SHEET_INDEX to 2.0).sheet())
        assertEquals(SheetSelector.Index(1), options(XlsxContract.KEY_SHEET to null, XlsxContract.KEY_SHEET_INDEX to 1).sheet())
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_SHEET to "a", XlsxContract.KEY_SHEET_INDEX to 1).sheet() }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_SHEET to "").sheet() }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_SHEET_INDEX to 0).sheet() }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_SHEET_INDEX to -1).sheet() }
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { options(XlsxContract.KEY_SHEET to 1).sheet() }
    }

    @Test
    fun `failures carry their code and map to binder exceptions`() {
        assertEquals("INVALID_ARGUMENT: x", XlsxFailure.invalid("x").message)
        assertEquals(XlsxErrorCodes.INVALID_ARGUMENT to "x", XlsxErrorCodes.decode(XlsxFailure.invalid("x").message!!))
        assertTrue(XlsxFailure.invalid("x").toBinderException() is IllegalArgumentException)
        assertTrue(XlsxFailure.rangeInvalid("x").toBinderException() is IllegalArgumentException)
        assertTrue(XlsxFailure(XlsxErrorCodes.STORAGE_PERMISSION_DENIED).toBinderException() is SecurityException)
        val others = XlsxErrorCodes.ALL - XlsxErrorCodes.HOST_ONLY -
            setOf(XlsxErrorCodes.INVALID_ARGUMENT, XlsxErrorCodes.RANGE_INVALID, XlsxErrorCodes.STORAGE_PERMISSION_DENIED)
        assertTrue(others.size >= 15)
        others.forEach { code ->
            val exception = XlsxFailure(code, "detail").toBinderException()
            assertTrue(code, exception is IllegalStateException)
            assertEquals(XlsxErrorCodes.encode(code, "detail"), exception.message)
        }
        val io = java.io.IOException("disk")
        assertTrue(XlsxFailure.io("x", io).cause === io)
        assertEquals(XlsxErrorCodes.UNSUPPORTED to "NOT_IMPLEMENTED: read", XlsxErrorCodes.decode(XlsxFailure.unsupported("NOT_IMPLEMENTED: read").message!!))
        XlsxErrorCodes.HOST_ONLY.forEach { code -> assertThrows(IllegalArgumentException::class.java) { XlsxFailure(code) } }
        assertThrows(IllegalArgumentException::class.java) { XlsxFailure("NOT_A_CODE") }
    }

}

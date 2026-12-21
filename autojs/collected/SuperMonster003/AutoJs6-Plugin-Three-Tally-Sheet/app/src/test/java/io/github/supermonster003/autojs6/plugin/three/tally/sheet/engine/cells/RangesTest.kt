package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * A1 notation and column letters (host contract "Conventions", roadmap D34, P0.4).
 * zh-CN: A1 写法与列字母 (宿主契约 "Conventions", 路线图 D34, P0.4).
 */
class RangesTest {

    @Test
    fun `column letters and indexes convert both ways`() {
        val known = mapOf(
            1 to "A", 26 to "Z", 27 to "AA", 52 to "AZ", 53 to "BA", 702 to "ZZ", 703 to "AAA", 256 to "IV", 16_384 to "XFD",
            Int.MAX_VALUE to "FXSHRXW",
        )
        known.forEach { (index, letters) -> assertEquals(letters, Ranges.columnLetters(index)) }
        known.filterKeys { it <= XlsxContract.MAX_COLUMNS_XLSX }.forEach { (index, letters) -> assertEquals(index, Ranges.columnIndex(letters)) }
        for (index in 1..XlsxContract.MAX_COLUMNS_XLSX) assertEquals(index, Ranges.columnIndex(Ranges.columnLetters(index)))
        assertEquals("lower case is accepted", 16_384, Ranges.columnIndex("xfd"))
        assertEquals(256, Ranges.columnIndex("IV", SheetLimits.XLS))
    }

    @Test
    fun `columns beyond the format or malformed letters are RANGE_INVALID`() {
        listOf("XFE", "", "A1", "1", "AAAAAAAA", "\$A", "A-").forEach { letters ->
            expectFailure(XlsxErrorCodes.RANGE_INVALID) { Ranges.columnIndex(letters) }
        }
        val failure = expectFailure(XlsxErrorCodes.RANGE_INVALID) { Ranges.columnIndex("IW", SheetLimits.XLS) }
        assertTrue(failure.message!!.contains("beyond the last column IV"))
        assertTrue(failure.toBinderException() is IllegalArgumentException)
        assertTrue(failure.message!!.startsWith("RANGE_INVALID: "))
    }

    @Test
    fun `ranges parse in every A1 form and normalize`() {
        assertEquals(CellRange(1, 1, 20, 4), Ranges.parse("A1:D20"))
        assertEquals("reversed corners", CellRange(1, 1, 20, 4), Ranges.parse("D20:A1"))
        assertEquals("crossed corners", CellRange(1, 1, 20, 4), Ranges.parse("A20:D1"))
        assertEquals(CellRange(1, 2, XlsxContract.MAX_ROWS_XLSX, 2), Ranges.parse("B:B"))
        assertEquals(CellRange(1, 2, XlsxContract.MAX_ROWS_XLSX, 4), Ranges.parse("D:B"))
        assertEquals(CellRange(3, 1, 3, XlsxContract.MAX_COLUMNS_XLSX), Ranges.parse("3:3"))
        assertEquals(CellRange(3, 1, 5, XlsxContract.MAX_COLUMNS_XLSX), Ranges.parse("5:3"))
        assertEquals(CellRange(4, 2, 4, 2), Ranges.parse("B4"))
        assertEquals("absolute markers", CellRange(1, 1, 2, 2), Ranges.parse("\$A\$1:\$B\$2"))
        assertEquals(CellRange(1, 1, 2, 2), Ranges.parse("A\$1:\$B2"))
        assertEquals(CellRange(3, 1, 5, XlsxContract.MAX_COLUMNS_XLSX), Ranges.parse("\$3:\$5"))
        assertEquals(CellRange(1, 2, XlsxContract.MAX_ROWS_XLSX, 4), Ranges.parse("\$B:\$D"))
        assertEquals("surrounding white space", CellRange(1, 1, 2, 2), Ranges.parse("  a1:b2 "))
        assertEquals(CellRange(1, 1, XlsxContract.MAX_ROWS_XLSX, XlsxContract.MAX_COLUMNS_XLSX), Ranges.parse("A1:XFD1048576"))
        assertEquals(CellRange(1, 1, XlsxContract.MAX_ROWS_XLS, XlsxContract.MAX_COLUMNS_XLS), Ranges.parse("A1:IV65536", SheetLimits.XLS))
        assertEquals(CellRange(1, 3, XlsxContract.MAX_ROWS_XLS, 3), Ranges.parse("C:C", SheetLimits.XLS))
    }

    @Test
    fun `malformed or out-of-format ranges are RANGE_INVALID`() {
        listOf(
            "", " ", "A0", "0:1", "A1:B", "B:2", "Sheet1!A1", "A1:B2:C3", "A 1", "1A", "A\$", "\$", "\$\$A1", "A1048577", "XFE1",
            "A99999999999", "A1:", ":B2", "A1-B2", "A1,B2", "-1:2", "A1.5",
        ).forEach { text ->
            expectFailure(XlsxErrorCodes.RANGE_INVALID) { Ranges.parse(text) }
        }
        listOf("A65537", "IW1", "A1:IW1", "65537:65537", "IW:IW").forEach { text ->
            expectFailure(XlsxErrorCodes.RANGE_INVALID) { Ranges.parse(text, SheetLimits.XLS) }
            Ranges.parse(text)
        }
        expectFailure(XlsxErrorCodes.RANGE_INVALID) { Ranges.cell("A:A") }
        expectFailure(XlsxErrorCodes.RANGE_INVALID) { Ranges.cell("3") }
    }

    @Test
    fun `ranges print back in A1 notation`() {
        mapOf(
            "A1:D20" to "A1:D20", "D20:A1" to "A1:D20", "B4" to "B4", "B:D" to "B:D", "3:5" to "3:5", "\$A\$1:\$B\$2" to "A1:B2",
            "A1:A1" to "A1", "A1:XFD1048576" to "A1:XFD1048576", "A1:A1048576" to "A:A", "A1:XFD1" to "1:1",
        ).forEach { (text, a1) ->
            assertEquals(text, a1, Ranges.parse(text).toA1())
        }
        assertEquals("C:C", Ranges.parse("C1:C65536", SheetLimits.XLS).toA1(SheetLimits.XLS))
        assertEquals("C1:C65536", Ranges.parse("C1:C65536", SheetLimits.XLS).toA1(SheetLimits.XLSX))
        assertEquals("B4", CellRef(4, 2).toA1())
    }

    @Test
    fun `range geometry`() {
        val range = Ranges.parse("B2:D11")
        assertEquals(10, range.rowCount)
        assertEquals(3, range.columnCount)
        assertEquals(30L, range.cellCount)
        assertEquals(CellRef(2, 2), range.first)
        assertEquals(CellRef(11, 4), range.last)
        assertTrue(CellRef(5, 3) in range)
        assertFalse(CellRef(1, 3) in range)
        assertFalse(CellRef(5, 5) in range)
        assertEquals(17_179_869_184L, Ranges.parse("A:XFD").cellCount)
        assertEquals(SheetLimits.XLS, SheetLimits.forFormat(XlsxContract.FORMAT_XLS))
        listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLSM, XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV, null).forEach {
            assertEquals(SheetLimits.XLSX, SheetLimits.forFormat(it))
        }
    }

}

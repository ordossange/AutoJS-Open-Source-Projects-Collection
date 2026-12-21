package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.expectFailure
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/**
 * The helpers of the roadmap P2.8 tools: output names and the Q2 (a) sibling name ([OutputNames]), the row map of a
 * filtered copy ([RowMap]) and the sheet names in formula text ([SheetRefs]).
 * zh-CN: 路线图 P2.8 工具的辅助部分: 输出名称与 Q2 (a) 的同目录名称 ([OutputNames]), 筛选复制的行映射 ([RowMap]), 以及公式文本中的 sheet 名
 * ([SheetRefs]).
 */
class ToolHelpersTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun outputNamesFillPatternsAndMakeSafeFileNames() {
        assertEquals("csv", OutputNames.formatOf("Report.CSV"))
        assertNull(OutputNames.formatOf("notes.txt"))
        assertEquals("report", OutputNames.stem("dir/sub/report.xlsx"))
        assertEquals("output", OutputNames.stem(null))
        assertEquals("report-3-a_b.xlsx", OutputNames.fileName(OutputNames.fill("{name}-{index}-{value}", "report", 3, "a/b"), "xlsx"))
        assertEquals("report-(blank).csv", OutputNames.fileName(OutputNames.fill("{name}-{value}", "report", 1, "  "), "csv"))
        // The extension of the pattern wins. zh-CN: 模式的扩展名优先.
        assertEquals("x-1.tsv", OutputNames.fileName(OutputNames.fill("x-{index}.tsv", "r", 1, null), "xlsx"))
        assertEquals("a{1}b", OutputNames.fill("a{1}b", "r", 1, null))
        assertEquals(OutputNames.MAX_VALUE_CHARS, OutputNames.fill("{value}", "r", 1, "x".repeat(150)).length)
        expectFailure(XlsxErrorCodes.INVALID_ARGUMENT) { OutputNames.fill("{name}-{sheet}", "r", 1, null) }
        val long = OutputNames.fileName(LONG_CHAR.repeat(200), "xlsx")
        assertTrue(long, long.toByteArray(Charsets.UTF_8).size <= OutputNames.MAX_NAME_BYTES && long.endsWith(".xlsx"))
    }

    @Test
    fun outputNamesStayDistinctIgnoringCase() {
        val files = OutputNames.Unique()
        assertEquals(listOf("A.xlsx", "a-2.xlsx", "a-3.xlsx"), listOf("A.xlsx", "a.xlsx", "a.xlsx").map(files::take))
        val sheets = OutputNames.UniqueSheets()
        assertEquals("Sales", sheets.take("Sales"))
        assertEquals("sales (2)", sheets.take("sales"))
        assertEquals("a_b_c_", sheets.take("a/b[c]"))
        assertEquals("x".repeat(OutputNames.MAX_SHEET_NAME), sheets.take("x".repeat(40)))
        assertEquals("x".repeat(27) + " (2)", sheets.take("x".repeat(40)))
        assertEquals("Sheet", OutputNames.sheetName("''"))
    }

    @Test
    fun siblingNamesAreNumberedWhenTaken() {
        assertEquals("report-merged.xlsx", OutputNames.siblingName("dir/report.xlsx", "merged", "xlsx") { false })
        val taken = setOf("report-merged.xlsx", "report-merged-2.xlsx")
        assertEquals("report-merged-3.xlsx", OutputNames.siblingName("report.xlsx", "merged", "xlsx") { it in taken })
        val source = temp.newFile("data.csv")
        temp.newFile("data-dedupe.csv")
        assertEquals(temp.root.resolve("data-dedupe-2.csv").absolutePath, OutputNames.sibling(source, "dedupe", "csv").absolutePath)
    }

    @Test
    fun rowMapJoinsRunsAndMapsRowsWithoutGaps() {
        val map = RowMap.Builder().add(1, 1).add(5, 7).add(8, 9).build()
        assertEquals(6, map.size)
        assertEquals(listOf(1, -1, 2, 6, -1), listOf(1, 2, 5, 9, 10).map(map::map))
        assertEquals(5, map.ceiling(2))
        assertEquals(1, map.floor(4))
        assertEquals(2..4, map.span(3, 7))
        assertNull(map.span(2, 4))
        assertThrows(IllegalArgumentException::class.java) { RowMap.Builder().add(5, 6).add(3, 4) }
    }

    @Test
    fun rowMapExceptSkipsRemovedRows() {
        val open = RowMap.except(intArrayOf(2, 4))
        assertEquals(listOf(1, -1, 2, -1, 3, 98), listOf(1, 2, 3, 4, 5, 100).map(open::map))
        val closed = RowMap.except(intArrayOf(2, 4), last = 6)
        assertEquals(4, closed.size)
        assertEquals(-1, closed.map(7))
    }

    @Test
    fun sheetRefsFindAndRenameSheetNames() {
        val formula = "SUM(Sales!A1:A3)+'My Sheet'!B2&\"Fake!A1\"+[1]Ext!A1+SUM(Jan:Mar!B1)"
        assertEquals(setOf("sales", "my sheet", "jan", "mar"), SheetRefs.names(formula))
        assertEquals("'Sales (2)'!A1+'Sales (2)'!B2", SheetRefs.rename("Sales!A1+'Sales'!B2", mapOf("sales" to "Sales (2)")))
        assertEquals("Notes!A1", SheetRefs.rename("Notes!A1", mapOf("sales" to "Sales (2)")))
        assertEquals("\"Sales!A1\"", SheetRefs.rename("\"Sales!A1\"", mapOf("sales" to "Other")))
    }

    private companion object {

        /** A two-byte UTF-8 character. zh-CN: UTF-8 中占两个字节的字符. */
        val LONG_CHAR = 0xE9.toChar().toString()

    }

}

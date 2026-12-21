package io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures

/**
 * The tables of the committed samples, mirrored from `.python/generate_fixtures.py` (roadmap D43, P0.4). [FixturesTest]
 * checks the mirror against the checked-in csv / tsv / xlsx bytes, so both generators describe the same data.
 * Cell values: `null` or "" is an empty cell, [String], [Boolean], [Int] and [Double] are plain values, [Formula] has its
 * cached result, [DateSerial] is a date serial with the built-in date format 14.
 * zh-CN: 已入库样例的表格数据, 照搬 `.python/generate_fixtures.py` (路线图 D43, P0.4). [FixturesTest] 用入库的 csv / tsv / xlsx 字节核对这份
 * 副本, 两个生成器因而描述同一份数据. 单元格取值: `null` 或 "" 为空单元格, [String], [Boolean], [Int], [Double] 为普通值, [Formula] 带缓存
 * 结果, [DateSerial] 为使用内置日期格式 14 的日期序列号.
 */
internal object FixtureData {

    data class Formula(val formula: String, val cached: Number)

    data class DateSerial(val serial: Int)

    /** Built-in number format 14 (m/d/yy, shown in the locale date form). zh-CN: 内置数字格式 14 (按区域显示的日期). */
    const val DATE_FORMAT_INDEX: Short = 14

    private val NEWLINE = 10.toChar().toString()

    val SALES: List<List<Any?>> = listOf(
        listOf("Item", "Quantity", "Price", "Paid", "Date"),
        listOf("Apple", 12, 3.5, true, DateSerial(45_000)),
        listOf("Banana", 30, 1.25, false, DateSerial(45_001)),
        listOf("橙子", 8, 4.0, true, DateSerial(45_002)),
        listOf("Total", Formula("SUM(B2:B4)", 50), Formula("SUMPRODUCT(B2:B4,C2:C4)", 111.5), "", ""),
    )

    val NOTES: List<List<Any?>> = listOf(
        listOf("Key", "Value"),
        listOf("empty", ""),
        listOf("multi line", "first line${NEWLINE}second line"),
        listOf("quote", "say \"hi\""),
    )

    val NUMBERS: List<List<Any?>> = listOf(listOf<Any?>("n", "square")) +
        (1..20).map { i -> listOf(i, Formula("A${i + 1}*A${i + 1}", i * i)) }

    val IRREGULAR: List<List<Any?>> = listOf(
        listOf("a", "b", "c"),
        listOf("1"),
        listOf("2", "3", "4", "5"),
        listOf(),
        listOf("x", "y"),
    )

    /** Sheets of `minimal.*`. zh-CN: `minimal.*` 的工作表. */
    val MINIMAL: List<Pair<String, List<List<Any?>>>> = listOf("Sales" to SALES)

    /** Sheets of `multi-sheet.*`. zh-CN: `multi-sheet.*` 的工作表. */
    val MULTI_SHEET: List<Pair<String, List<List<Any?>>>> = listOf("Sales" to SALES, "Notes" to NOTES, "Numbers" to NUMBERS)

}

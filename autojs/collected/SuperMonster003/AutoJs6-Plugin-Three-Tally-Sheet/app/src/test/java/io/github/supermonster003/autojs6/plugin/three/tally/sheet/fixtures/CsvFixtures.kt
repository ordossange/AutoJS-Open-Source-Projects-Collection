package io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.FixtureData.DateSerial
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.FixtureData.Formula
import java.nio.charset.Charset

/**
 * Delimited text in the encodings and shapes the csv reader has to handle (roadmap D43, P0.4), generated at run time.
 * [delimited] writes exactly what `.python/generate_fixtures.py` writes, so the committed csv / tsv samples are its output.
 * zh-CN: csv 读取器要处理的各种编码与形态的分隔文本 (路线图 D43, P0.4), 在运行时生成. [delimited] 的输出与 `.python/generate_fixtures.py`
 * 完全一致, 入库的 csv / tsv 样例就是它的结果.
 */
internal object CsvFixtures {

    val CR = 13.toChar().toString()
    val LF = 10.toChar().toString()
    val CRLF = CR + LF
    val TAB = 9.toChar().toString()

    val UTF8_BOM = byteArrayOf(0xEF.toByte(), 0xBB.toByte(), 0xBF.toByte())
    val UTF16LE_BOM = byteArrayOf(0xFF.toByte(), 0xFE.toByte())

    val GBK: Charset = Charset.forName("GBK")

    /**
     * Rows of a Chinese price list, long enough for an encoding detector to tell GBK from other code pages.
     * zh-CN: 中文价目表的行, 长度足以让编码探测器把 GBK 与其他代码页区分开.
     */
    val CHINESE: List<List<Any?>> = listOf(
        listOf("名称", "数量", "单价", "产地", "备注"),
        listOf("苹果", 12, 3.5, "山东烟台", "红富士, 脆甜多汁"),
        listOf("香蕉", 30, 1.25, "海南", "整箱购买另有优惠"),
        listOf("橙子", 8, 4.0, "江西赣州", "脐橙, 当季新货"),
        listOf("葡萄", 5, 12.0, "新疆吐鲁番", "无籽, 冷藏保存"),
        listOf("西瓜", 2, 25.0, "宁夏中卫", "硒砂瓜, 皮薄瓤红"),
        listOf("合计", 57, "", "", "以上价格均含税"),
    )

    /**
     * The Python `delimited` function: formulas give their cached value, dates their serial, booleans TRUE / FALSE; a
     * field with the delimiter, a quote, CR or LF is quoted with doubled quotes; every row ends with CRLF.
     * zh-CN: 即 Python 的 `delimited` 函数: 公式取缓存值, 日期取序列号, 布尔为 TRUE / FALSE; 含分隔符, 引号, CR 或 LF 的字段加引号并双写引号;
     * 每行以 CRLF 结尾.
     */
    fun delimited(rows: List<List<Any?>>, delimiter: String = ",", lineEnd: String = CRLF): String = buildString {
        rows.forEach { row ->
            append(row.joinToString(delimiter) { field(it, delimiter) })
            append(lineEnd)
        }
    }

    fun utf8Bom(): ByteArray = UTF8_BOM + delimited(FixtureData.SALES).toByteArray(Charsets.UTF_8)

    fun gbk(): ByteArray = delimited(CHINESE).toByteArray(GBK)

    /** What Excel writes as "Unicode text": UTF-16LE with a BOM, tab separated. zh-CN: Excel 的 "Unicode 文本": 带 BOM 的 UTF-16LE, 制表符分隔. */
    fun utf16le(): ByteArray = UTF16LE_BOM + delimited(FixtureData.SALES, TAB).toByteArray(Charsets.UTF_16LE)

    /**
     * The form of locales with a decimal comma: semicolons between fields, commas inside numbers, so the numbers are quoted
     * only when they also contain a semicolon.
     * zh-CN: 小数点为逗号的区域格式: 字段之间用分号, 数字里用逗号, 只有同时含分号时才加引号.
     */
    fun semicolon(): ByteArray = delimited(
        listOf(
            listOf("Item", "Price", "Note"),
            listOf("Apple", "3,5", "fresh"),
            listOf("Banana", "1,25", "a;b"),
            listOf("Orange", "4", ""),
        ),
        delimiter = ";",
    ).toByteArray(Charsets.UTF_8)

    /** Quoted fields holding LF, CRLF, a lone CR and quotes. zh-CN: 引号内含 LF, CRLF, 单独 CR 与引号的字段. */
    fun quotedNewlines(): ByteArray = delimited(
        FixtureData.NOTES + listOf(
            listOf("crlf", "first${CRLF}second"),
            listOf("cr", "first${CR}second"),
            listOf("quotes only", "\"\""),
        ),
    ).toByteArray(Charsets.UTF_8)

    /** Rows of 3, 1, 4, 0 and 2 fields. zh-CN: 字段数分别为 3, 1, 4, 0, 2 的行. */
    fun irregular(): ByteArray = delimited(FixtureData.IRREGULAR).toByteArray(Charsets.UTF_8)

    private fun field(value: Any?, delimiter: String): String {
        val plain = when (value) {
            null -> ""
            is Formula -> value.cached.toString()
            is DateSerial -> value.serial.toString()
            true -> "TRUE"
            false -> "FALSE"
            else -> value.toString()
        }
        return if (plain.contains(delimiter) || plain.contains('"') || plain.contains(LF) || plain.contains(CR)) {
            "\"" + plain.replace("\"", "\"\"") + "\""
        } else {
            plain
        }
    }

}

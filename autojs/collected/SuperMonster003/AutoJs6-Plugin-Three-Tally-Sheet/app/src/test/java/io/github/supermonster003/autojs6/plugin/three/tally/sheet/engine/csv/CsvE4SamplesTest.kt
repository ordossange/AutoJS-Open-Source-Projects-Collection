package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv

import org.junit.Assert.assertEquals
import org.junit.Assume.assumeTrue
import org.junit.Test
import java.io.ByteArrayInputStream
import java.io.File

/**
 * Writes the csv files the maintainer opens once in Excel and WPS (roadmap P2.6, appendix E E4) through the same
 * [CsvRecode] path as the `csvRecode` operation. Runs only when the environment variable `TALLY_E4_DIR` names the output
 * directory, so ordinary test runs skip it:
 * `$env:TALLY_E4_DIR='<dir>'; .\gradlew.bat :app:testDebugUnitTest --tests '*CsvE4SamplesTest*'`.
 * zh-CN: 经与 `csvRecode` 操作相同的 [CsvRecode] 路径写出维护者在 Excel 与 WPS 中各打开一次的 csv 文件 (路线图 P2.6, 附录 E 的 E4).
 * 只在环境变量 `TALLY_E4_DIR` 指定输出目录时运行, 平常的测试运行会跳过它.
 */
class CsvE4SamplesTest {

    @Test
    fun writeTheSamplesForExcelAndWps() {
        val target = System.getenv(ENV_DIR)
        assumeTrue("set $ENV_DIR to write the E4 samples", !target.isNullOrBlank())
        val directory = File(target!!).apply { mkdirs() }
        val source = SOURCE.toByteArray(Charsets.UTF_8)
        for (sample in SAMPLES) {
            val file = File(directory, sample.name)
            val result = file.outputStream().buffered().use { output ->
                CsvRecode.run(ByteArrayInputStream(source), output, CsvRecode.Request(null, "UTF-8", sample.encoding, sample.delimiter, sample.bom), null)
            }
            assertEquals(sample.name, 6L, result.records)
            assertEquals(sample.name, 0, result.replaced)
        }
        File(directory, "README.txt").writeText(README, Charsets.UTF_8)
    }

    private class Sample(val name: String, val encoding: String, val delimiter: String, val bom: Boolean)

    private companion object {

        const val ENV_DIR = "TALLY_E4_DIR"

        val SAMPLES = listOf(
            Sample("e4-utf8-bom-comma.csv", "UTF-8", ",", bom = true),
            Sample("e4-gb18030-comma.csv", "GB18030", ",", bom = false),
            Sample("e4-utf16le-tab.csv", "UTF-16", "\t", bom = true),
        )

        /** Six records: quotes, a line break and a delimiter inside fields, CJK text. zh-CN: 六条记录: 字段内的引号, 换行与分隔符, 中日韩文字. */
        val SOURCE = listOf(
            "编号,姓名,城市,金额,备注,日期",
            "1,张三,北京,1234.5,\"含逗号, 的备注\",2026-11-12",
            "2,李四,上海,88,\"他说 \"\"你好\"\"\",2026-11-13",
            "3,王五,广州,0.25,\"第一行\r\n第二行\",2026-11-14",
            "4,赵六,深圳,-17,繁體字 與 かな,2026-11-15",
            "5,Smith,New York,1e3,plain text,2026-11-16",
        ).joinToString("\r\n", postfix = "\r\n")

        val README = listOf(
            "3-Tally Sheet P2.6 E4: open each csv once in Excel and once in WPS (double-click, no import wizard).",
            "zh-CN: 3-Tally Sheet P2.6 E4: 每个 csv 用 Excel 与 WPS 各双击打开一次 (不走导入向导).",
            "",
            "Expected in all three files / 三个文件都应看到:",
            "- 6 rows x 6 columns; the header is 编号 姓名 城市 金额 备注 日期.",
            "- Row 2 备注: 含逗号, 的备注 (one cell, comma kept).",
            "- Row 3 备注: 他说 \"你好\" (quotes kept).",
            "- Row 4 备注: two lines in one cell (第一行 / 第二行).",
            "- Row 5 备注: 繁體字 與 かな.",
            "- No mojibake anywhere. 任何位置都没有乱码.",
            "",
            "Files / 文件:",
            "- e4-utf8-bom-comma.csv: UTF-8 with BOM, comma (the plugin default).",
            "- e4-gb18030-comma.csv: GB18030 without BOM, comma (Excel reads it as the Windows ANSI code page, GBK on zh-CN).",
            "- e4-utf16le-tab.csv: UTF-16LE with BOM, tab (Excel's \"Unicode text\").",
            "",
        ).joinToString("\r\n")

    }

}

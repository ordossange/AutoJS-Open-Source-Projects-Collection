package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto

import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

/**
 * Writes the encrypted workbooks the maintainer opens once in Excel (roadmap P2.7, appendix E E4) through the same
 * [CryptoOps.encrypt] path as the `encrypt` operation: an xlsx (agile AES-256 / SHA-512) and an xls (RC4 CryptoAPI).
 * Runs only when the environment variable `TALLY_E4_DIR` names the output directory, so ordinary test runs skip it:
 * `$env:TALLY_E4_DIR='<dir>'; .\gradlew.bat :app:testDebugUnitTest --tests '*CryptoE4SamplesTest*'`.
 * zh-CN: 经与 `encrypt` 操作相同的 [CryptoOps.encrypt] 路径写出维护者在 Excel 中打开一次的加密工作簿 (路线图 P2.7, 附录 E 的 E4):
 * 一个 xlsx (agile AES-256 / SHA-512) 与一个 xls (RC4 CryptoAPI). 只在环境变量 `TALLY_E4_DIR` 指定输出目录时运行, 平常的测试运行会
 * 跳过它.
 */
class CryptoE4SamplesTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun writeTheEncryptedSamplesForExcel() {
        val target = System.getenv(ENV_DIR)
        assumeTrue("set $ENV_DIR to write the E4 samples", !target.isNullOrBlank())
        val directory = File(target!!).apply { mkdirs() }
        for ((format, name) in SAMPLES) {
            val plain = temp.newFile("plain.$format")
            plain.outputStream().use { out -> sample(format).use { it.write(out) } }
            val outcome = File(directory, name).outputStream().use { CryptoOps.encrypt(plain, plain.name, PASSWORD, it, temp.root) }
            assertEquals(name, format, outcome.format)
            assertEquals(name, listOf(SHEET_DATA, SHEET_SECOND), outcome.sheets.map { it.name })
        }
        File(directory, "README.txt").writeText(README, Charsets.UTF_8)
    }

    private fun sample(format: String): Workbook {
        val workbook: Workbook = if (format == XlsxContract.FORMAT_XLS) HSSFWorkbook() else XSSFWorkbook()
        val data = workbook.createSheet(SHEET_DATA)
        ROWS.forEachIndexed { r, values ->
            val row = data.createRow(r)
            values.forEachIndexed { c, value ->
                val cell = row.createCell(c)
                when (value) {
                    is Number -> cell.setCellValue(value.toDouble())
                    else -> cell.setCellValue(value.toString())
                }
            }
        }
        workbook.createSheet(SHEET_SECOND).createRow(0).createCell(0).setCellValue("第二个工作表 / second sheet")
        return workbook
    }

    private companion object {

        const val ENV_DIR = "TALLY_E4_DIR"
        const val PASSWORD = "Tally-E4-2026"
        const val SHEET_DATA = "加密样例"
        const val SHEET_SECOND = "Second"

        val SAMPLES = listOf(
            XlsxContract.FORMAT_XLSX to "e4-encrypted-agile.xlsx",
            XlsxContract.FORMAT_XLS to "e4-encrypted-cryptoapi.xls",
        )

        val ROWS = listOf(
            listOf("编号", "姓名", "金额"),
            listOf(1, "张三", 1234.5),
            listOf(2, "李四", 88),
            listOf(3, "繁體字 與 かな", -17),
        )

        val README = listOf(
            "3-Tally Sheet P2.7 E4: open each workbook once in Excel (double-click).",
            "zh-CN: 3-Tally Sheet P2.7 E4: 每个工作簿用 Excel 双击打开一次.",
            "",
            "Password / 密码: $PASSWORD",
            "",
            "Expected in both files / 两个文件都应看到:",
            "- Excel asks for the password before opening; a wrong password is refused. Excel 打开前要求输入密码, 输错被拒绝.",
            "- Sheet 加密样例: 4 rows x 3 columns, header 编号 姓名 金额; rows 1 张三 1234.5 / 2 李四 88 / 3 繁體字 與 かな -17.",
            "- Sheet Second: A1 = 第二个工作表 / second sheet.",
            "- No mojibake, no repair prompt. 没有乱码, 没有 \"修复\" 提示.",
            "",
            "Files / 文件:",
            "- e4-encrypted-agile.xlsx: xlsx encrypted by the plugin with agile AES-256 / SHA-512 (File > Info shows it is protected by a password).",
            "- e4-encrypted-cryptoapi.xls: xls (Excel 97-2003) encrypted by the plugin with RC4 CryptoAPI.",
            "",
        ).joinToString("\r\n")

    }

}

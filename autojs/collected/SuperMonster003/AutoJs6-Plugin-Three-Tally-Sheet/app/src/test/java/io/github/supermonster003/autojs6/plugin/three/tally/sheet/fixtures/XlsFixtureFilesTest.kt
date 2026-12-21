package io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.RepositoryFiles
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

/**
 * The committed xls samples (roadmap D43, P0.4). The Gradle task `generateXlsFixtures` runs this class with the system
 * property [WRITE_PROPERTY] pointing at `samples/fixtures`, which writes the files; every other run checks that the
 * committed bytes are what the generator writes, and that they hold the data of the xlsx samples.
 * zh-CN: 入库的 xls 样例 (路线图 D43, P0.4). Gradle 任务 `generateXlsFixtures` 运行本类并以系统属性 [WRITE_PROPERTY] 指向
 * `samples/fixtures`, 由此写出文件; 其他运行核对入库字节与生成器的输出一致, 且数据与 xlsx 样例相同.
 */
class XlsFixtureFilesTest {

    @Test
    fun `the committed xls samples are the output of generateXlsFixtures`() {
        val output = System.getProperty(WRITE_PROPERTY)?.let(::File)
        SAMPLES.forEach { (name, sheets) ->
            val bytes = generate(sheets)
            assertArrayEquals("$name: the generator is deterministic", bytes, generate(sheets))
            if (output != null) {
                check(output.isDirectory || output.mkdirs()) { "cannot create $output" }
                output.resolve(name).writeBytes(bytes)
                println("PASS wrote $name: ${bytes.size} bytes")
            } else {
                val committed = RepositoryFiles.path("samples/fixtures/$name")
                assertTrue("missing $committed; run `gradlew :app:generateXlsFixtures`", Files.isRegularFile(committed))
                assertArrayEquals("$name is stale; run `gradlew :app:generateXlsFixtures`", bytes, Files.readAllBytes(committed))
            }
        }
    }

    @Test
    fun `the xls samples hold the data of the xlsx samples`() {
        assumeTrue("the samples are being written", System.getProperty(WRITE_PROPERTY) == null)
        SAMPLES.keys.forEach { name ->
            val xls = Files.newInputStream(RepositoryFiles.path("samples/fixtures/$name")).use { input ->
                HSSFWorkbook(input).use(WorkbookSnapshot::of)
            }
            val xlsx = Files.newInputStream(RepositoryFiles.path("samples/fixtures/${name}x")).use { input ->
                XSSFWorkbook(input).use(WorkbookSnapshot::of)
            }
            assertEquals(name, xlsx, xls)
        }
    }

    private fun generate(sheets: List<Pair<String, List<List<Any?>>>>): ByteArray =
        XlsxFixtures.bytes(XlsxFixtures.tables(XlsxContract.FORMAT_XLS, sheets))

    companion object {

        const val WRITE_PROPERTY = "tally.fixtures.write"

        val SAMPLES = linkedMapOf("minimal.xls" to FixtureData.MINIMAL, "multi-sheet.xls" to FixtureData.MULTI_SHEET)

    }

}

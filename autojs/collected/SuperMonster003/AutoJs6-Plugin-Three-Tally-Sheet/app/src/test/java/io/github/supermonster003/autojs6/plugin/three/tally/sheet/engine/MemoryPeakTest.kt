package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.ReadRequest
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RowPages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.FixtureData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.lang.management.ManagementFactory
import java.lang.management.MemoryType
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit

/**
 * The memory bounds of roadmap P2.2 and P2.6 (appendix E E1), measured in a child JVM whose heap is capped, so the
 * numbers are those of the read alone: a generated 100,000-row xlsx (10 columns, 1,000,010 cells, shared strings as
 * Excel writes them) refuses `full` with `LIMIT_EXCEEDED` and streams to the end under `-Xmx64m`; a generated 100 MB csv
 * streams to the end under `-Xmx32m`. The fixtures are written to a temporary folder and never kept. Each run appends
 * its numbers to `build/reports/memory-peak/E1.txt`.
 * zh-CN: 路线图 P2.2 与 P2.6 的内存上限 (附录 E 的 E1), 在限制了堆大小的子 JVM 中测量, 因此数字只属于读取本身: 生成的 10 万行 xlsx
 * (10 列, 1,000,010 个单元格, 与 Excel 一样使用共享字符串) 以 `full` 打开报 `LIMIT_EXCEEDED`, 在 `-Xmx64m` 下流式读完; 生成的
 * 100 MB csv 在 `-Xmx32m` 下流式读完. 夹具写在临时目录且不保留. 每次运行把数字追加到 `build/reports/memory-peak/E1.txt`.
 */
class MemoryPeakTest {

    @get:Rule
    val temp = TemporaryFolder()

    private class Probe(val rows: Long, val limit: String, val mode: String, val peak: Long, val live: Long, val millis: Long, val last: String)

    private fun probe(kind: String, file: File, heapMb: Int): Probe {
        val java = File(System.getProperty("java.home"), "bin/java").path
        // The classpath of the test JVM goes in an argument file: a Windows command line holds 32 K characters.
        // zh-CN: 测试 JVM 的 classpath 写入参数文件: Windows 命令行最多 32 K 个字符.
        val classpath = System.getProperty("java.class.path").replace('\\', '/')
        val arguments = temp.newFile("$kind.args").apply { writeText("-cp\n\"$classpath\"\n") }
        val output = temp.newFile("$kind.out")
        val process = ProcessBuilder(
            java, "-Xmx${heapMb}m", "-XX:+UseSerialGC", "-Dfile.encoding=UTF-8", "@${arguments.path}",
            MemoryPeakProbe::class.java.name, kind, file.path,
        ).redirectErrorStream(true).redirectOutput(output).start()
        assertTrue("the $kind probe ends within 10 minutes", process.waitFor(10, TimeUnit.MINUTES).also { if (!it) process.destroyForcibly() })
        val text = output.readText()
        assertEquals("the $kind probe under -Xmx${heapMb}m: ${text.take(4000)}", 0, process.exitValue())
        val line = text.lineSequence().first { it.startsWith(MemoryPeakProbe.PREFIX) }
        val fields = line.removePrefix(MemoryPeakProbe.PREFIX).trim().split(' ').associate { it.substringBefore('=') to it.substringAfter('=') }
        val probe = Probe(
            fields.getValue("rows").toLong(), fields.getValue("limit"), fields.getValue("mode"), fields.getValue("peak").toLong(),
            fields.getValue("live").toLong(), fields.getValue("ms").toLong(), fields.getValue("last"),
        )
        File("build/reports/memory-peak").apply { mkdirs() }.resolve("E1.txt").appendText(
            "%s %s: %,d bytes, %,d rows, mode %s, full %s, -Xmx%dm, heap peak %.1f MiB, live after GC %.1f MiB, %,d ms%n".format(
                LocalDateTime.now().withNano(0), kind, file.length(), probe.rows, probe.mode, probe.limit, heapMb,
                probe.peak / MIB, probe.live / MIB, probe.millis,
            ),
        )
        return probe
    }

    @Test
    fun `a 100,000-row xlsx refuses full and streams under 64 MB`() {
        val file = temp.newFile("big.xlsx")
        val rows = 100_000
        SXSSFWorkbook(null, 200, true, true).use { workbook ->
            val sheet = workbook.createSheet("Orders")
            val dateStyle = workbook.createCellStyle().apply { dataFormat = FixtureData.DATE_FORMAT_INDEX }
            sheet.createRow(0).apply { HEADER.forEachIndexed { c, name -> createCell(c).setCellValue(name) } }
            for (n in 1..rows) {
                sheet.createRow(n).apply {
                    createCell(0).setCellValue(n.toDouble())
                    createCell(1).setCellValue("Customer $n")
                    createCell(2).setCellValue(CITIES[n % CITIES.size])
                    createCell(3).setCellValue(n * 1.25)
                    createCell(4).setCellValue(n % 3 == 0)
                    createCell(5).apply { setCellValue((45_000 + n % 3_650).toDouble()); cellStyle = dateStyle }
                    createCell(6).setCellValue((n % 97).toDouble())
                    createCell(7).setCellValue("备注 $n")
                    createCell(8).cellFormula = "A${n + 1}*2"
                    createCell(9).setCellValue(n / 7.0)
                }
            }
            file.outputStream().buffered().use { workbook.write(it) }
        }
        val probe = probe("xlsx", file, heapMb = 64)
        assertEquals("full refuses more than ${XlsxContract.MAX_CELLS_FULL_LOAD} cells", XlsxErrorCodes.LIMIT_EXCEEDED, probe.limit)
        assertEquals(XlsxContract.MODE_STREAM, probe.mode)
        assertEquals(rows + 1L, probe.rows)
        assertEquals("the last row is the last one written", "$rows", probe.last)
        assertTrue(probe.peak < 64L * 1024 * 1024)
    }

    @Test
    fun `a 100 MB csv streams under 32 MB`() {
        val file = temp.newFile("big.csv")
        var rows = 0L
        file.outputStream().buffered(1 shl 16).writer(Charsets.UTF_8).use { writer ->
            writer.write(HEADER.joinToString(",") + "\r\n")
            rows++
            while (rows < Int.MAX_VALUE) {
                val n = rows
                writer.write("$n,Customer $n,${CITIES[(n % CITIES.size).toInt()]},${n * 1.25},${n % 3 == 0L},2023-03-15,${n % 97},\"备注, 第 $n 行\",${n * 2},${n / 7.0}\r\n")
                rows++
                if ((rows and 0x3FF) == 0L) {
                    writer.flush()
                    if (file.length() >= CSV_BYTES) break
                }
            }
        }
        assertTrue(file.length() >= CSV_BYTES)
        val probe = probe("csv", file, heapMb = 32)
        assertEquals(XlsxContract.MODE_STREAM, probe.mode)
        assertEquals(rows, probe.rows)
        assertEquals("${rows - 1}", probe.last)
        assertTrue(probe.peak < 32L * 1024 * 1024)
    }

    private companion object {

        const val MIB = 1024.0 * 1024.0

        const val CSV_BYTES = 100L * 1024 * 1024

        val HEADER = listOf("id", "customer", "city", "amount", "paid", "date", "quantity", "note", "code", "ratio")

        val CITIES = listOf("北京", "上海", "广州", "深圳", "杭州", "成都", "Wuhan", "Xi'an")

    }

}

/**
 * The child side of [MemoryPeakTest]: `xlsx <file>` tries `full` and then streams; `csv <file>` streams. Prints one line
 * `MEMORY-PEAK rows=.. limit=.. mode=.. peak=.. live=.. ms=.. last=..` where `peak` sums the heap pools' peaks and `live`
 * is the most heap in use after the collections forced every 10 pages.
 * zh-CN: [MemoryPeakTest] 的子进程一侧: `xlsx <file>` 先尝试 `full` 再流式读取; `csv <file>` 流式读取. 输出一行
 * `MEMORY-PEAK rows=.. limit=.. mode=.. peak=.. live=.. ms=.. last=..`, 其中 `peak` 为各堆池峰值之和, `live` 为每 10 页强制回收后
 * 堆占用的最大值.
 */
object MemoryPeakProbe {

    const val PREFIX = "MEMORY-PEAK"

    @JvmStatic
    fun main(args: Array<String>) {
        val kind = args[0]
        val file = File(args[1])
        val started = System.nanoTime()
        val limit = if (kind != "xlsx") "skipped" else try {
            BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)).close()
            "opened"
        } catch (e: XlsxFailure) {
            e.code
        }
        var rows = 0L
        var pages = 0
        var live = 0L
        var last = ""
        val memory = ManagementFactory.getMemoryMXBean()
        val mode = BookOpener.open(file, BookOpener.Request(displayName = file.name)).use { book ->
            RowPages().use { reader ->
                var from: Int? = null
                while (true) {
                    val entries = mutableMapOf<String, Any?>(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION)
                    if (from != null) entries[XlsxContract.KEY_FROM] = from
                    val page = reader.read(book, ReadRequest.of(XlsxOptions(MapValues(entries)), book.limits))
                    rows += page.chunk.rowCount
                    if (++pages % 10 == 0) {
                        System.gc()
                        live = maxOf(live, memory.heapMemoryUsage.used)
                    }
                    if (!page.hasMore) {
                        val decoded = RowJson.decode(page.chunk.bytes)
                        val first = (decoded.lastOrNull() as? List<*>)?.firstOrNull()
                        last = if (first is Double) first.toLong().toString() else first.toString()
                        break
                    }
                    from = page.nextRow
                }
            }
            book.mode
        }
        val peak = ManagementFactory.getMemoryPoolMXBeans().filter { it.type == MemoryType.HEAP }.sumOf { it.peakUsage.used }
        val millis = (System.nanoTime() - started) / 1_000_000
        println("$PREFIX rows=$rows limit=$limit mode=$mode peak=$peak live=$live ms=$millis last=$last")
    }

}

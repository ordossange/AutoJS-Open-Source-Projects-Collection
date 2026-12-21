package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream
import org.apache.poi.ss.util.CellReference
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/**
 * Roadmap D173: a paged sheet answers a jump beyond the last row its `dimension` states without reading, skips the
 * pages far before a jump target and reads them again when they are shown; without a stated last row it reads on.
 * zh-CN: 路线图 D173: 分页工作表对超出 `dimension` 所给最后一行的跳转不经读取直接作答, 跳转目标之前较远的页被跳过, 显示时再重新读取;
 * 没有已知的最后一行时继续读取.
 */
class PagedSourceTest {

    @get:Rule
    val temp = TemporaryFolder()

    @Test
    fun statedLastRowAnswersBeyondItAtOnce() {
        open(workbook("stated.xlsx", ROWS, dimension = true)).use { content ->
            assertTrue(content.paged)
            assertEquals(PagedSource.PAGE_ROWS, content.rowCount)
            assertFalse(content.reach(ROWS + 1))
            assertFalse(content.reach(ROWS * 10))
            // Nothing was read for the answer. zh-CN: 作答时没有读取.
            assertEquals(PagedSource.PAGE_ROWS, content.rowCount)
            assertFalse(content.complete)
        }
    }

    @Test
    fun farPagesAreSkippedAndReadAgainWhenShown() {
        open(workbook("skip.xlsx", ROWS, dimension = true)).use { content ->
            val target = ROWS - 500
            assertTrue(content.reach(target))
            assertEquals("the page of the target is read", (target - 1) / PagedSource.PAGE_ROWS * PagedSource.PAGE_ROWS + PagedSource.PAGE_ROWS, content.rowCount)
            assertEquals(cell(target, 1), content.row(target).cell(1)?.text)
            assertEquals(cell(target, COLUMNS), content.row(target).cell(COLUMNS)?.text)
            // A skipped page comes back when shown, then the pages around it. zh-CN: 被跳过的页在显示时读回, 其前后的页亦然.
            for (row in listOf(5_500, 5_501, 4_999, 1_500, 11_000, 2)) {
                assertEquals("row $row", cell(row, 2), content.row(row).cell(2)?.text)
            }
            while (content.loadMore()) Unit
            assertTrue(content.complete)
            assertEquals(ROWS, content.rowCount)
            assertEquals(cell(ROWS, 1), content.row(ROWS).cell(1)?.text)
            assertEquals(COLUMNS, content.columnCount)
        }
    }

    @Test
    fun withoutAStatedLastRowThePagesAreRead() {
        open(workbook("unstated.xlsx", ROWS, dimension = false)).use { content ->
            assertTrue(content.reach(ROWS - 10))
            assertEquals(cell(ROWS - 10, 3), content.row(ROWS - 10).cell(3)?.text)
            assertFalse(content.reach(ROWS + 1))
            assertTrue(content.complete)
            assertEquals(ROWS, content.rowCount)
            assertEquals(cell(7_777, 1), content.row(7_777).cell(1)?.text)
        }
    }

    @Test
    fun csvReadsUpToTheTarget() {
        val file = temp.newFile("rows.csv")
        file.bufferedWriter().use { out -> for (r in 1..ROWS) out.write("${cell(r, 1)},${cell(r, 2)}\n") }
        val source = PagedSource(BookOpener.open(file, BookOpener.Request(displayName = file.name, mode = XlsxContract.MODE_STREAM)))
        source.open(source.sheets.first()).use { content ->
            assertTrue(content.reach(ROWS))
            assertEquals(cell(ROWS, 2), content.row(ROWS).cell(2)?.text)
            assertFalse(content.reach(ROWS + 1))
            assertEquals(ROWS, content.rowCount)
        }
        source.close()
    }

    private fun open(file: File): SheetContent {
        val source = PagedSource(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_STREAM)))
        val content = source.open(source.sheets.first())
        return object : SheetContent by content {
            override fun close() {
                content.close()
                source.close()
            }
        }
    }

    /** Text cells `r<row>c<column>` of [rows] rows by [COLUMNS] columns, with or without a `dimension`. zh-CN: [rows] 行 x [COLUMNS] 列的文本单元格. */
    private fun workbook(name: String, rows: Int, dimension: Boolean): File {
        val file = temp.newFile(name)
        ZipOutputStream(file.outputStream().buffered()).use { zip ->
            fun entry(path: String, text: String) {
                zip.putNextEntry(ZipEntry(path))
                zip.write(text.toByteArray(Charsets.UTF_8))
                zip.closeEntry()
            }
            entry("[Content_Types].xml", CONTENT_TYPES)
            entry("_rels/.rels", ROOT_RELS)
            entry("xl/workbook.xml", WORKBOOK)
            entry("xl/_rels/workbook.xml.rels", WORKBOOK_RELS)
            val sheet = StringBuilder(rows * 120)
            sheet.append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?><worksheet xmlns="$MAIN">""")
            if (dimension) sheet.append("""<dimension ref="A1:${CellReference.convertNumToColString(COLUMNS - 1)}$rows"/>""")
            sheet.append("<sheetData>")
            for (r in 1..rows) {
                sheet.append("<row r=\"").append(r).append("\">")
                for (c in 1..COLUMNS) {
                    sheet.append("<c r=\"").append(CellReference.convertNumToColString(c - 1)).append(r).append("\" t=\"inlineStr\"><is><t>")
                        .append(cell(r, c)).append("</t></is></c>")
                }
                sheet.append("</row>")
            }
            sheet.append("</sheetData></worksheet>")
            entry("xl/worksheets/sheet1.xml", sheet.toString())
        }
        return file
    }

    private fun cell(row: Int, column: Int) = "r${row}c$column"

    private companion object {

        const val ROWS = 12_000

        const val COLUMNS = 3

        const val MAIN = "http://schemas.openxmlformats.org/spreadsheetml/2006/main"

        const val CONTENT_TYPES = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?><Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types"><Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/><Default Extension="xml" ContentType="application/xml"/><Override PartName="/xl/workbook.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml"/><Override PartName="/xl/worksheets/sheet1.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml"/></Types>"""

        const val ROOT_RELS = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?><Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships"><Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="xl/workbook.xml"/></Relationships>"""

        const val WORKBOOK = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?><workbook xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main" xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships"><sheets><sheet name="Data" sheetId="1" r:id="rId1"/></sheets></workbook>"""

        const val WORKBOOK_RELS = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?><Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships"><Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet" Target="worksheets/sheet1.xml"/></Relationships>"""

    }

}

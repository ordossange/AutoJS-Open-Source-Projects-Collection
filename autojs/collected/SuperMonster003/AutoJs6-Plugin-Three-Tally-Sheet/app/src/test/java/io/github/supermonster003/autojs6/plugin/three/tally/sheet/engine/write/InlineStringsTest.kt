package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillRun
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Merger
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures.WorkbookSnapshot
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditCommand
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditSession
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.streaming.SXSSFWorkbook
import org.apache.poi.xssf.usermodel.XSSFCell
import org.apache.poi.xssf.usermodel.XSSFRichTextString
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellType
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.ZipFile

/**
 * Roadmap Q229 (a), decision D412: text cells kept as inline strings (`t="inlineStr"`, as `createWriter` and some other
 * programs write them) take new text from `set`, `fill`, the viewer's editor and the tools: before, POI wrote the new
 * text next to the inline one and every reader kept the old text. Workbooks come from the plugin's own `createWriter`,
 * from POI's streaming writer and from inline elements with rich text runs.
 * zh-CN: 路线图 Q229 (a), 决策 D412: 以内联字符串保存的文字单元格 (`t="inlineStr"`, `createWriter` 与部分其他程序这样写) 可以由 `set`, `fill`,
 * 查看器的编辑器与工具写入新文字: 此前 POI 把新文字写在内联文字旁边, 读取时仍得到旧文字. 工作簿来自插件自己的 `createWriter`, POI 的流式写入器,
 * 以及带富文本段的内联元素.
 */
class InlineStringsTest {

    @get:Rule
    val temp = TemporaryFolder()

    private var files = 0

    private fun options(vararg entries: Pair<String, Any?>) =
        XlsxOptions(MapValues(mapOf(XlsxContract.KEY_CONTRACT_VERSION to ThreeTallySheetContract.CONTRACT_VERSION, *entries)))

    private fun file(bytes: ByteArray, name: String = "inline-${++files}.xlsx"): File = temp.newFolder().resolve(name).apply { writeBytes(bytes) }

    /** An xlsx written by the plugin's `createWriter` with [rows] on sheet `Data`. zh-CN: 由插件的 `createWriter` 写出的 xlsx, 工作表 `Data` 含 [rows]. */
    private fun written(rows: List<List<Any?>>): File {
        val writer = StreamingWriter.create(options(XlsxContract.KEY_FORMAT to XlsxContract.FORMAT_XLSX)) { ByteArrayOutputStream() }
        writer.addSheet(options(XlsxContract.KEY_NAME to "Data", XlsxContract.KEY_HEADER to false))
        writer.addRows(rows, CellWriter.Choice.NONE)
        val out = ByteArrayOutputStream()
        writer.finish(out, temp.newFolder(), null)
        return file(out.toByteArray())
    }

    /** An xlsx of POI's streaming writer with inline strings, [build] filling sheet `Sheet1`. */
    private fun streamed(build: (org.apache.poi.ss.usermodel.Sheet) -> Unit): File {
        val workbook = SXSSFWorkbook(null, 100, true, false)
        build(workbook.createSheet("Sheet1"))
        val out = ByteArrayOutputStream()
        workbook.write(out)
        workbook.close()
        return file(out.toByteArray())
    }

    /** The XML of a sheet, read through the central directory (streamed packages use data descriptors). */
    private fun sheetXml(bytes: ByteArray, sheet: Int = 1): String {
        val zip = temp.newFile("zip-${++files}.xlsx").apply { writeBytes(bytes) }
        return ZipFile(zip).use { it.getInputStream(it.getEntry("xl/worksheets/sheet$sheet.xml")).readBytes().toString(Charsets.UTF_8) }
    }

    private fun text(workbook: Workbook, ref: String, sheet: Int = 0): String {
        val at = CellReference(ref)
        return workbook.getSheetAt(sheet).getRow(at.row).getCell(at.col.toInt()).stringCellValue
    }

    private fun editor(file: File): BookEditor = BookEditor.of(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)))

    private fun save(editor: BookEditor, format: String? = null): ByteArray {
        val out = ByteArrayOutputStream()
        Saver.save(editor, format, null, true, out, temp.newFolder())
        return out.toByteArray()
    }

    @Test
    fun theCreateWriterWritesInlineStrings() {
        val bytes = written(listOf(listOf("Old", 1.0), listOf("{{name}}", 2.0))).readBytes()
        assertTrue(sheetXml(bytes), "t=\"inlineStr\"" in sheetXml(bytes))
    }

    @Test
    fun setReplacesTheTextOfInlineStringCells() {
        val source = written(listOf(listOf("Old", 1.0), listOf("Keep", 2.0)))
        val bytes = editor(source).use { editor ->
            assertEquals(1, editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"A1","v":"New"}]""", XlsxContract.KEY_SHEET to "Data")))
            assertEquals("New", text(editor.workbook, "A1"))
            save(editor)
        }
        assertFalse(sheetXml(bytes), "inlineStr" in sheetXml(bytes))
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, bytes).use { workbook ->
            assertEquals("New", text(workbook, "A1"))
            assertEquals("Keep", text(workbook, "A2"))
            assertEquals(2.0, workbook.getSheetAt(0).getRow(1).getCell(1).numericCellValue, 0.0)
        }
        // A number over an inline string. zh-CN: 用数字覆盖内联字符串.
        val numbered = editor(file(bytes)).use { editor ->
            editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"A2","v":7}]""", XlsxContract.KEY_SHEET to "Data"))
            save(editor)
        }
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, numbered).use { assertEquals(7.0, it.getSheetAt(0).getRow(1).getCell(0).numericCellValue, 0.0) }
    }

    @Test
    fun richInlineTextKeepsItsRunsAndOpeningDoesNotCountAsAnEdit() {
        val workbook = XSSFWorkbook()
        val cell = workbook.createSheet("Rich").createRow(0).createCell(0) as XSSFCell
        val bold = workbook.createFont().apply { this.bold = true }
        val rich = XSSFRichTextString("Bold plain").apply { applyFont(0, 4, bold) }
        cell.ctCell.t = STCellType.INLINE_STR
        cell.ctCell.addNewIs().set(rich.ctRst)
        workbook.getSheetAt(0).getRow(0).createCell(1).setCellValue("shared")
        val source = file(ByteArrayOutputStream().also { workbook.write(it) }.toByteArray())
        workbook.close()
        assertTrue("t=\"inlineStr\"" in sheetXml(source.readBytes()))

        editor(source).use { editor ->
            assertFalse("converting is no edit", editor.stale || editor.chartsStale)
            val converted = editor.workbook.getSheetAt(0).getRow(0).getCell(0) as XSSFCell
            assertEquals(STCellType.S, converted.ctCell.t)
            assertEquals("Bold plain", converted.stringCellValue)
            assertEquals(2, converted.richStringCellValue.numFormattingRuns())
            assertTrue(converted.richStringCellValue.getFontAtIndex(0).bold)
            val saved = save(editor)
            WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, saved).use { again ->
                val back = again.getSheetAt(0).getRow(0).getCell(0)
                assertEquals("Bold plain", back.stringCellValue)
                assertEquals(2, back.richStringCellValue.numFormattingRuns())
                assertEquals("shared", text(again, "B1"))
            }
        }
    }

    @Test
    fun fillReplacesPlaceholdersInInlineStringCells() {
        val template = streamed { sheet ->
            sheet.createRow(0).createCell(0).setCellValue("Invoice {{no}}")
            val row = sheet.createRow(2)
            row.createCell(0).setCellValue("{{#items}}{{name}}")
            row.createCell(1).setCellValue("{{qty}}{{/items}}")
        }
        assertTrue("t=\"inlineStr\"" in sheetXml(template.readBytes()))
        val data = mapOf("no" to "A-7", "items" to listOf(mapOf("name" to "Pen", "qty" to 2.0), mapOf("name" to "Book", "qty" to 1.0)))
        val out = ByteArrayOutputStream()
        FillRun.run(template, template.name, FillRun.Request(null, data, emptyList()), { error("inline data") }, { error("no images") }, out, temp.newFolder(), null, null)
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, out.toByteArray()).use { workbook ->
            assertEquals("Invoice A-7", text(workbook, "A1"))
            assertEquals("Pen", text(workbook, "A3"))
            assertEquals("Book", text(workbook, "A4"))
            assertEquals(2.0, workbook.getSheetAt(0).getRow(2).getCell(1).numericCellValue, 0.0)
        }
    }

    /**
     * The xlsm invoice template of `.python/device_regression.py`: inline strings and no shared strings part at all.
     * zh-CN: `.python/device_regression.py` 的 xlsm 发票模板: 只有内联字符串, 完全没有共享字符串部件.
     */
    private fun inlineXlsm(): File {
        val main = "http://schemas.openxmlformats.org/spreadsheetml/2006/main"
        val rel = "http://schemas.openxmlformats.org/officeDocument/2006/relationships"
        val pkg = "http://schemas.openxmlformats.org/package/2006/relationships"
        val head = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>"""
        fun text(ref: String, value: String) = """<c r="$ref" t="inlineStr"><is><t>$value</t></is></c>"""
        val rows = listOf(
            text("A1", "Invoice {{no}}"),
            text("A3", "{{#items}}{{name}}") + text("B3", "{{qty}}{{/items}}") + """<c r="C3"><f>B3*2</f></c>""",
        )
        val sheet = head + """<worksheet xmlns="$main"><sheetData><row r="1">${rows[0]}</row><row r="3">${rows[1]}</row></sheetData></worksheet>"""
        val parts = linkedMapOf(
            "[Content_Types].xml" to head + """<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">""" +
                """<Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/><Default Extension="xml" ContentType="application/xml"/>""" +
                """<Override PartName="/xl/workbook.xml" ContentType="application/vnd.ms-excel.sheet.macroEnabled.main+xml"/>""" +
                """<Override PartName="/xl/worksheets/sheet1.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml"/></Types>""",
            "_rels/.rels" to head + """<Relationships xmlns="$pkg"><Relationship Id="rId1" Type="$rel/officeDocument" Target="xl/workbook.xml"/></Relationships>""",
            "xl/workbook.xml" to head + """<workbook xmlns="$main" xmlns:r="$rel"><sheets><sheet name="Invoice" sheetId="1" r:id="rId1"/></sheets></workbook>""",
            "xl/_rels/workbook.xml.rels" to head + """<Relationships xmlns="$pkg"><Relationship Id="rId1" Type="$rel/worksheet" Target="worksheets/sheet1.xml"/></Relationships>""",
            "xl/worksheets/sheet1.xml" to sheet,
        )
        val out = ByteArrayOutputStream()
        java.util.zip.ZipOutputStream(out).use { zip ->
            for ((name, body) in parts) {
                zip.putNextEntry(java.util.zip.ZipEntry(name))
                zip.write(body.toByteArray(Charsets.UTF_8))
                zip.closeEntry()
            }
        }
        return file(out.toByteArray(), "invoice-${++files}.xlsm")
    }

    @Test
    fun aMacroTemplateWithInlineStringsAndNoSharedStringsPartIsFilledAndEdited() {
        val template = inlineXlsm()
        val data = mapOf("no" to "M-1", "items" to listOf(mapOf("name" to "Pen", "qty" to 3.0), mapOf("name" to "Ink", "qty" to 4.0)))
        val out = ByteArrayOutputStream()
        FillRun.run(template, template.name, FillRun.Request(null, data, emptyList()), { error("inline data") }, { error("no images") }, out, temp.newFolder(), null, null)
        val filled = file(out.toByteArray(), "filled-${++files}.xlsm")
        editor(filled).use { editor ->
            assertEquals("Invoice M-1", text(editor.workbook, "A1"))
            assertEquals(listOf("Pen", "Ink"), listOf("A3", "A4").map { text(editor.workbook, it) })
            assertEquals(4.0, editor.workbook.getSheetAt(0).getRow(3).getCell(1).numericCellValue, 0.0)
        }
        // `set` on the template itself. zh-CN: 直接在模板上 `set`.
        val bytes = editor(template).use { editor ->
            editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"A1","v":"Renamed"}]""", XlsxContract.KEY_SHEET to "Invoice"))
            save(editor)
        }
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, bytes).use { workbook ->
            assertEquals("Renamed", text(workbook, "A1"))
            assertEquals("{{#items}}{{name}}", text(workbook, "A3"))
        }
    }

    @Test
    fun theViewerEditorSavesNewTextOfInlineStringCells() {
        val source = written(listOf(listOf("Old", "Second")))
        val session = EditSession(BookEditor.of(PoiBook.open(source, XlsxContract.FORMAT_XLSX, false)), temp.newFolder())
        session.use {
            it.run(EditCommand.SetCell(0, 0, 0, it.input(0, 0, 0, "Typed")))
            assertEquals("Typed", text(it.editor.workbook, "A1"))
            // Undo and redo go through snapshots of the cell. zh-CN: 撤销与重做经由单元格快照.
            it.undo()
            assertEquals("Old", text(it.editor.workbook, "A1"))
            it.redo()
            val bytes = save(it.editor)
            WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, bytes).use { workbook ->
                assertEquals("Typed", text(workbook, "A1"))
                assertEquals("Second", text(workbook, "B1"))
            }
        }
    }

    @Test
    fun toolCopiesOfInlineStringsKeepTheirTextAndCanBeEdited() {
        val source = written(listOf(listOf("Name", "Qty"), listOf("Pen", 2.0)))
        for (format in listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS, XlsxContract.FORMAT_ODS, XlsxContract.FORMAT_CSV)) {
            val out = ByteArrayOutputStream()
            Converter.run(source, Converter.Request(format, displayName = source.name), out, temp.newFolder())
            if (format == XlsxContract.FORMAT_CSV) {
                val text = out.toByteArray().toString(Charsets.UTF_8)
                assertTrue(text, "Name,Qty" in text && "Pen," in text)
                continue
            }
            val copy = file(out.toByteArray(), "copy.$format")
            val edited = editor(copy).use { editor ->
                assertEquals(format, "Pen", editor.view.cell(editor.view.sheets[0], CellRef(2, 1))?.string)
                editor.setCells(options(XlsxContract.KEY_ENTRIES to """[{"ref":"A2","v":"Book"}]"""))
                save(editor)
            }
            BookOpener.open(file(edited, "edited.$format"), BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = "edited.$format")).use { book ->
                assertEquals(format, "Book", book.cell(book.sheets[0], CellRef(2, 1))?.string)
                assertEquals(format, "Name", book.cell(book.sheets[0], CellRef(1, 1))?.string)
            }
        }
        val merged = ByteArrayOutputStream()
        Merger.run(listOf(Merger.Input(source, "a.xlsx"), Merger.Input(written(listOf(listOf("Other"))), "b.xlsx")), Merger.Request(XlsxContract.FORMAT_XLSX), merged, temp.newFolder())
        WorkbookSnapshot.open(XlsxContract.FORMAT_XLSX, merged.toByteArray()).use { workbook ->
            assertEquals("Pen", text(workbook, "A2", 0))
            assertEquals("Other", text(workbook, "A1", 1))
        }
    }

    @Test
    fun convertingAWorkbookWithoutInlineStringsChangesNothing() {
        val workbook = XSSFWorkbook()
        workbook.createSheet("S").createRow(0).createCell(0).setCellValue("shared")
        assertEquals(0, InlineStrings.share(workbook))
        val streamed = XSSFWorkbook(ByteArrayInputStream(streamed { it.createRow(0).createCell(0).setCellValue("x") }.readBytes()))
        assertEquals(1, InlineStrings.share(streamed))
        assertEquals(0, InlineStrings.share(streamed))
        assertEquals("x", text(streamed, "A1"))
        streamed.close()
        workbook.close()
    }

}

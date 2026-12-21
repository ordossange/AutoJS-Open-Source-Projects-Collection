package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.time.LocalDateTime
import java.time.ZoneId

/**
 * Builds template workbooks in xlsx and xls, fills them and reads the result, for the fill tests.
 * zh-CN: 为填充测试构建 xlsx 与 xls 模板工作簿, 执行填充并读取结果.
 */
internal class FillTestSupport(private val temp: TemporaryFolder) {

    private var files = 0

    fun workbook(format: String): Workbook = if (format == XlsxContract.FORMAT_XLS) HSSFWorkbook() else XSSFWorkbook()

    /** Opens the workbook [build] makes, saved in [format], as an editor. zh-CN: 把 [build] 构建并以 [format] 保存的工作簿打开为编辑器. */
    fun editor(format: String = XlsxContract.FORMAT_XLSX, build: (Workbook) -> Unit): BookEditor {
        val workbook = workbook(format)
        build(workbook)
        val bytes = ByteArrayOutputStream().also { workbook.write(it) }.toByteArray()
        workbook.close()
        val file = temp.newFile("template-${++files}.$format").apply { writeBytes(bytes) }
        return BookEditor.of(BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = file.name)))
    }

    /** A one-sheet template with the given cells (A1 -> value). zh-CN: 含给定单元格 (A1 -> 值) 的单工作表模板. */
    fun cells(format: String = XlsxContract.FORMAT_XLSX, name: String = "Sheet1", vararg cells: Pair<String, Any?>): BookEditor = editor(format) { workbook ->
        val sheet = workbook.createSheet(name)
        for ((ref, value) in cells) set(sheet, ref, value)
    }

    fun fill(
        editor: BookEditor,
        data: Map<String, Any?>,
        missing: String = XlsxContract.MISSING_BLANK,
        dateFormat: String? = null,
        images: ((FillReport) -> ImageSink)? = null,
    ): FillReport = TemplateFiller(editor, FillOptions(data, missing, dateFormat, images)).fill()

    /** Saves [editor] (evaluating formulas) and opens the bytes again. zh-CN: 保存 [editor] (计算公式) 并重新打开. */
    fun saved(editor: BookEditor, format: String? = null): Workbook {
        val out = ByteArrayOutputStream()
        Saver.save(editor, format, null, true, out, temp.newFolder(), null)
        val target = format ?: editor.format
        val input = ByteArrayInputStream(out.toByteArray())
        return if (target == XlsxContract.FORMAT_XLS) HSSFWorkbook(input) else XSSFWorkbook(input)
    }

    companion object {

        val FORMATS = listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS)

        fun set(sheet: Sheet, ref: String, value: Any?) {
            val at = CellReference(ref)
            val row = sheet.getRow(at.row) ?: sheet.createRow(at.row)
            val cell = row.getCell(at.col.toInt()) ?: row.createCell(at.col.toInt())
            when (value) {
                null -> cell.setBlank()
                is String -> if (value.startsWith("=")) cell.cellFormula = value.substring(1) else cell.setCellValue(value)
                is Number -> cell.setCellValue(value.toDouble())
                is Boolean -> cell.setCellValue(value)
                else -> error("unsupported $value")
            }
        }

        fun cell(sheet: Sheet, ref: String): Cell? = CellReference(ref).let { sheet.getRow(it.row)?.getCell(it.col.toInt()) }

        /** The value of a cell as a test reads it: text, number, boolean, `=formula` or null. zh-CN: 测试读取的单元格值. */
        fun value(sheet: Sheet, ref: String): Any? {
            val cell = cell(sheet, ref) ?: return null
            return when (cell.cellType) {
                CellType.STRING -> cell.stringCellValue
                CellType.NUMERIC -> cell.numericCellValue
                CellType.BOOLEAN -> cell.booleanCellValue
                CellType.FORMULA -> "=" + cell.cellFormula
                else -> null
            }
        }

        fun date(year: Int, month: Int, day: Int, hour: Int = 0, minute: Int = 0): RowDate =
            RowDate(LocalDateTime.of(year, month, day, hour, minute).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli().toDouble())

    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.fixtures

import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DateUtil
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.ByteArrayInputStream
import java.io.InputStream
import java.util.zip.ZipInputStream

/**
 * A format neutral text form of a workbook's cells, so samples written by different tools can be compared.
 * zh-CN: 与格式无关的工作簿单元格文本形式, 用于比较不同工具写出的样例.
 */
internal object WorkbookSnapshot {

    /** Sheet name to rows; a cell is `type:value`, an absent cell `null`. zh-CN: 工作表名到行; 单元格为 `类型:值`, 缺失为 `null`. */
    fun of(workbook: Workbook): List<Pair<String, List<List<String?>>>> = workbook.map { sheet ->
        sheet.sheetName to (0..sheet.lastRowNum).map { r ->
            val row = sheet.getRow(r) ?: return@map emptyList()
            (0 until row.lastCellNum.coerceAtLeast(0)).map { c -> row.getCell(c)?.let(::cell) }
        }
    }

    fun cell(cell: Cell): String? = when (cell.cellType) {
        CellType.BLANK -> null
        CellType.FORMULA -> "f:${cell.cellFormula}=" + value(cell, cell.cachedFormulaResultType)
        else -> value(cell, cell.cellType)
    }

    private fun value(cell: Cell, type: CellType): String = when (type) {
        CellType.STRING -> "s:${cell.stringCellValue}"
        CellType.BOOLEAN -> "b:${cell.booleanCellValue}"
        CellType.ERROR -> "e:${cell.errorCellValue}"
        CellType.NUMERIC -> (if (DateUtil.isCellDateFormatted(cell)) "d:" else "n:") + cell.numericCellValue
        else -> "?:$type"
    }

    fun open(format: String, bytes: ByteArray): Workbook = open(format, ByteArrayInputStream(bytes))

    fun open(format: String, input: InputStream): Workbook = when (format) {
        XlsxContract.FORMAT_XLS -> HSSFWorkbook(input)
        else -> XSSFWorkbook(input)
    }

    /** Writes, closes and reads back [workbook]. zh-CN: 写出, 关闭并读回 [workbook]. */
    fun roundTrip(format: String, workbook: Workbook): Workbook = open(format, XlsxFixtures.bytes(workbook))

    /** The text of one entry of an OOXML package. zh-CN: OOXML 包中一个条目的文本. */
    fun zipEntryText(bytes: ByteArray, name: String): String? = zipEntries(bytes)[name]?.toString(Charsets.UTF_8)

    fun zipEntries(bytes: ByteArray): Map<String, ByteArray> = buildMap {
        ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
            generateSequence { zip.nextEntry }.forEach { entry -> put(entry.name, zip.readBytes()) }
        }
    }

}

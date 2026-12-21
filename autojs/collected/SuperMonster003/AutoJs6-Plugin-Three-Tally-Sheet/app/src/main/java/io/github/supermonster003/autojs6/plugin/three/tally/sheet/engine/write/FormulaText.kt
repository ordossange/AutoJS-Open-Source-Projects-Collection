package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write

import org.apache.poi.hssf.model.HSSFFormulaParser
import org.apache.poi.hssf.usermodel.HSSFEvaluationWorkbook
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.ss.formula.FormulaParser
import org.apache.poi.ss.formula.FormulaRenderer
import org.apache.poi.ss.formula.FormulaRenderingWorkbook
import org.apache.poi.ss.formula.FormulaShifter
import org.apache.poi.ss.formula.FormulaType
import org.apache.poi.ss.formula.ptg.Ptg
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFEvaluationWorkbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook

/**
 * Parsing formula text into tokens and rendering tokens back, for one workbook family (xlsx or xls).
 * zh-CN: 一种工作簿格式 (xlsx 或 xls) 的公式文本解析为记号, 以及记号渲染回文本.
 */
internal abstract class FormulaText(val workbook: Workbook, val rendering: FormulaRenderingWorkbook) {

    abstract fun parse(text: String, type: FormulaType, sheetIndex: Int, rowIndex: Int): Array<Ptg>

    fun render(ptgs: Array<Ptg>): String = FormulaRenderer.toFormulaString(rendering, ptgs)

    /**
     * [text] of a cell on row [from] (0-based) as it reads when copied to row [to], relative references moved; null
     * when it cannot be parsed.
     * zh-CN: 第 [from] 行 (0 基) 单元格的公式 [text] 复制到第 [to] 行后的写法, 相对引用随之移动; 无法解析时为 null.
     */
    fun copiedToRow(text: String, sheetIndex: Int, from: Int, to: Int): String? {
        if (from == to) return text
        val ptgs = runCatching { parse(text, FormulaType.CELL, sheetIndex, from) }.getOrNull() ?: return null
        val shifter = FormulaShifter.createForRowCopy(sheetIndex, workbook.getSheetName(sheetIndex), from, from, to - from, workbook.spreadsheetVersion)
        if (!shifter.adjustFormula(ptgs, sheetIndex)) return text
        return runCatching { render(ptgs) }.getOrNull()
    }

    /**
     * The index [FormulaShifter]s know sheet [sheetIndex] by: the sheet index in xlsx, the external sheet index in xls.
     * zh-CN: [FormulaShifter] 识别工作表 [sheetIndex] 所用的索引: xlsx 中为工作表索引, xls 中为外部工作表索引.
     */
    open fun shiftIndex(sheetIndex: Int): Int = sheetIndex

    /**
     * [text], a formula of [type] on row [rowIndex] (0-based) of sheet [sheetIndex], adjusted by [shifter] as POI adjusts
     * the formulas of the cells it moves; null when it cannot be parsed.
     * zh-CN: 把工作表 [sheetIndex] 第 [rowIndex] 行 (0 基) 上类型为 [type] 的公式 [text] 按 POI 调整其所移动单元格公式的方式用 [shifter]
     * 调整; 无法解析时为 null.
     */
    fun shifted(text: String, type: FormulaType, sheetIndex: Int, rowIndex: Int, shifter: FormulaShifter): String? {
        val ptgs = runCatching { parse(text, type, sheetIndex, rowIndex) }.getOrNull() ?: return null
        if (!shifter.adjustFormula(ptgs, shiftIndex(sheetIndex))) return text
        return runCatching { render(ptgs) }.getOrNull()
    }

    companion object {

        fun of(workbook: Workbook): FormulaText? = when (workbook) {
            is XSSFWorkbook -> {
                val evaluation = XSSFEvaluationWorkbook.create(workbook)
                object : FormulaText(workbook, evaluation) {
                    override fun parse(text: String, type: FormulaType, sheetIndex: Int, rowIndex: Int): Array<Ptg> =
                        FormulaParser.parse(text, evaluation, type, sheetIndex, rowIndex)
                }
            }
            is HSSFWorkbook -> object : FormulaText(workbook, HSSFEvaluationWorkbook.create(workbook)) {
                override fun parse(text: String, type: FormulaType, sheetIndex: Int, rowIndex: Int): Array<Ptg> =
                    HSSFFormulaParser.parse(text, workbook, type, sheetIndex)

                override fun shiftIndex(sheetIndex: Int): Int = workbook.internalWorkbook.checkExternSheet(sheetIndex).toInt()
            }
            else -> null
        }

    }

}

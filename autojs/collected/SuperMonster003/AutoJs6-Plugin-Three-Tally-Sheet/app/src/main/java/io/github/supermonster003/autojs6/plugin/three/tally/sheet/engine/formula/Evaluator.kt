package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.formula

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.ss.formula.CollaboratingWorkbooksEnvironment
import org.apache.poi.ss.formula.FormulaParseException
import org.apache.poi.ss.formula.eval.NotImplementedException
import org.apache.poi.ss.formula.eval.NotImplementedFunctionException
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.FormulaError
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.ss.util.CellReference
import org.apache.poi.xssf.usermodel.XSSFCell
import org.autojs.plugin.xlsx.api.XlsxErrorCodes

/**
 * Evaluates every formula of a workbook with POI's `FormulaEvaluator` and stores the results as the cached values
 * (roadmap P2.4, D14, D57): the evaluation of a save with `evaluate` and of `recalc`. Cross-sheet references are
 * evaluated; what POI cannot evaluate never fails the call:
 *
 * - a function POI does not implement (and every formula depending on one): the formula is kept, its cached value is
 *   cleared, the workbook is marked to be recalculated when Excel opens it, and a warning names the functions;
 * - a reference to another workbook: the formula is not evaluated and keeps its cached value, with a warning;
 * - another formula POI cannot evaluate (a stored formula it cannot parse, an unimplemented construct, a result with an
 *   error code Excel does not know): handled like an unsupported function;
 * - a circular reference: POI answers an error code Excel does not know, which is stored as `#VALUE!` (appendix D
 *   Q13 (a)), with a warning; other errors (`#REF!`, `#DIV/0!`, `#N/A`, ...) are stored as Excel's own codes.
 *
 * Any other failure of the evaluator is `FORMULA_ERROR` with the sheet and cell (`errorSheet` / `errorRef`).
 *
 * zh-CN: 用 POI 的 `FormulaEvaluator` 计算工作簿中的每个公式, 并把结果存为缓存值 (路线图 P2.4, D14, D57): 带 `evaluate` 的保存与 `recalc`
 * 所做的计算. 跨工作表引用照常计算; POI 无法计算的内容从不使调用失败:
 * - POI 未实现的函数 (以及依赖它的每个公式): 保留公式, 清空其缓存值, 把工作簿标记为在 Excel 打开时重算, 并给出列出这些函数的警告;
 * - 引用其他工作簿: 不计算该公式, 保留其缓存值, 并给出警告;
 * - POI 无法计算的其他公式 (无法解析的已存公式, 未实现的构造, 结果为 Excel 不认识的错误码): 与不支持的函数同样处理;
 * - 循环引用: POI 给出 Excel 不认识的错误码, 存为 `#VALUE!` (附录 D Q13 (a)), 并给出警告; 其他错误 (`#REF!`, `#DIV/0!`, `#N/A` 等)
 *   按 Excel 自己的错误码存储.
 * 计算器的其他失败为 `FORMULA_ERROR`, 带工作表与单元格 (`errorSheet` / `errorRef`).
 */
object Evaluator {

    /**
     * The outcome of one evaluation: [formulas] formula cells, [evaluated] of them with a fresh cached value, [cleared]
     * of them with the cached value cleared.
     * zh-CN: 一次计算的结果: [formulas] 个公式单元格, 其中 [evaluated] 个得到新的缓存值, [cleared] 个的缓存值被清空.
     */
    class Result(val formulas: Int, val evaluated: Int, val cleared: Int, val warnings: List<String>) {

        /** The `result` document of `recalc` on a handle. zh-CN: 句柄上 `recalc` 的 `result` 文档. */
        fun document(): LinkedHashMap<String, Any?> = linkedMapOf("formulas" to formulas, "evaluated" to evaluated, "warnings" to warnings)

        companion object {
            val NONE = Result(0, 0, 0, emptyList())
        }

    }

    /**
     * Evaluates the formulas of [editor] and clears its [BookEditor.stale] mark. A csv or tsv overlay that holds no
     * formula is left as it is (its file is not imported, roadmap D56).
     * zh-CN: 计算 [editor] 的公式, 并清除其 [BookEditor.stale] 标记. 不含公式的 csv 或 tsv 叠加层保持原样 (不导入其文件, 路线图 D56).
     */
    fun evaluate(editor: BookEditor, op: Op? = null): Result {
        if (editor.source != null && !editor.materialized) {
            if (!editor.cells.wroteFormulas) {
                editor.stale = false
                return Result.NONE
            }
            // Formulas of the overlay may refer to the records of the file. zh-CN: 叠加层的公式可能引用文件中的记录.
            editor.materialize(op)
        }
        val result = try {
            evaluate(editor.workbook, op)
        } finally {
            editor.edited()
        }
        editor.stale = false
        return result
    }

    /** Evaluates every formula of [workbook]. zh-CN: 计算 [workbook] 中的每个公式. */
    fun evaluate(workbook: Workbook, op: Op? = null): Result {
        val evaluator = workbook.creationHelper.createFormulaEvaluator()
        val tally = Tally()
        for (index in 0 until workbook.numberOfSheets) {
            val sheet = workbook.getSheetAt(index)
            for (row in sheet) {
                op?.checkCancelled()
                for (cell in row) {
                    if (cell.cellType != CellType.FORMULA) continue
                    tally.formulas++
                    val type = try {
                        evaluator.evaluateFormulaCell(cell)
                    } catch (e: RuntimeException) {
                        tally.failed(cell, e)
                        continue
                    } catch (e: StackOverflowError) {
                        throw XlsxFailure(
                            XlsxErrorCodes.FORMULA_ERROR,
                            "the chain of formulas this cell depends on is too deep to evaluate; save with evaluate: false to keep the cached values",
                        ).at(cell.sheet.sheetName, ref(cell))
                    }
                    tally.evaluated++
                    if (type == CellType.ERROR) tally.checkError(cell)
                }
            }
        }
        if (tally.cleared > 0) workbook.setForceFormulaRecalculation(true)
        return Result(tally.formulas, tally.evaluated, tally.cleared, tally.warnings())
    }

    /** Cell [cell] in A1 notation without the sheet. zh-CN: [cell] 的 A1 写法, 不含工作表. */
    private fun ref(cell: Cell): String = CellReference(cell.rowIndex, cell.columnIndex).formatAsString(false)

    /** [cell] with its sheet, for warnings. zh-CN: 带工作表的 [cell], 用于警告. */
    private fun located(cell: Cell): String = "'" + cell.sheet.sheetName.replace("'", "''") + "'!" + ref(cell)

    /** The first throwable of type [T] in the cause chain of [e]. zh-CN: [e] 的原因链中第一个 [T] 类型的异常. */
    private inline fun <reified T : Throwable> causeOf(e: Throwable): T? {
        var current: Throwable? = e
        var depth = 0
        while (current != null && depth++ < MAX_CAUSES) {
            if (current is T) return current
            current = current.cause.takeIf { it !== current }
        }
        return null
    }

    /**
     * Clears the cached value of the formula cell [cell]: an xlsx cell loses its value (`<v>`) and type, an xls cell,
     * which always holds one, gets the empty text.
     * zh-CN: 清空公式单元格 [cell] 的缓存值: xlsx 单元格去掉值 (`<v>`) 与类型; xls 单元格总有缓存值, 设为空文本.
     */
    internal fun clear(cell: Cell) {
        if (cell is XSSFCell) {
            val ct = cell.ctCell
            if (ct.isSetV) ct.unsetV()
            if (ct.isSetT) ct.unsetT()
        } else {
            cell.setCellValue("")
        }
    }

    /** What one evaluation met. zh-CN: 一次计算中遇到的情况. */
    private class Tally {

        var formulas = 0
        var evaluated = 0
        var cleared = 0

        val functions = LinkedHashSet<String>()
        var unsupported = 0
        var firstUnsupported: String? = null

        var external = 0
        var firstExternal: String? = null

        var unevaluable = 0
        var firstUnevaluable: String? = null
        var reason: String? = null

        var circular = 0
        var firstCircular: String? = null

        fun failed(cell: Cell, e: RuntimeException) {
            if (causeOf<CollaboratingWorkbooksEnvironment.WorkbookNotFoundException>(e) != null) {
                // The cached value stays: evaluateFormulaCell failed before it stored anything.
                // zh-CN: 缓存值保持不变: evaluateFormulaCell 在写入任何内容之前就失败了.
                if (external++ == 0) firstExternal = located(cell)
                return
            }
            val function = causeOf<NotImplementedFunctionException>(e)
            when {
                function != null -> {
                    function.functionName?.let { functions += it }
                    if (unsupported++ == 0) firstUnsupported = located(cell)
                }
                causeOf<NotImplementedException>(e) != null || causeOf<FormulaParseException>(e) != null -> {
                    if (unevaluable++ == 0) {
                        firstUnevaluable = located(cell)
                        reason = (causeOf<FormulaParseException>(e) ?: rootOf(e)).message?.take(MAX_REASON)
                    }
                }
                else -> throw XlsxFailure(XlsxErrorCodes.FORMULA_ERROR, "cannot evaluate =${formula(cell)}: ${rootOf(e).message ?: rootOf(e).javaClass.simpleName}", e)
                    .at(cell.sheet.sheetName, ref(cell))
            }
            clear(cell)
            cleared++
        }

        /**
         * Replaces an error code Excel does not know: a circular reference is stored as `#VALUE!`; any other such code
         * leaves the cell unevaluated (cache cleared, recalculated on open), like a formula POI cannot evaluate.
         * zh-CN: 替换 Excel 不认识的错误码: 循环引用存为 `#VALUE!`; 其他此类错误码使该单元格按未计算处理 (清空缓存, 打开时重算),
         * 与 POI 无法计算的公式相同.
         */
        fun checkError(cell: Cell) {
            val code = cell.errorCellValue
            if (code.toInt() in EXCEL_ERRORS) return
            if (code == FormulaError.CIRCULAR_REF.code) {
                cell.setCellErrorValue(FormulaError.VALUE.code)
                if (circular++ == 0) firstCircular = located(cell)
                return
            }
            if (unevaluable++ == 0) {
                firstUnevaluable = located(cell)
                reason = "error code $code"
            }
            clear(cell)
            evaluated--
            cleared++
        }

        fun warnings(): List<String> {
            val warnings = ArrayList<String>()
            if (unsupported > 0) {
                val n = unsupported
                warnings += "${count(n)} ${pick(n, "uses or depends", "use or depend")} on functions the plugin cannot evaluate (${functions.joinToString(", ")}); " +
                    "${pick(n, "its cached value was", "their cached values were")} cleared and Excel recalculates ${pick(n, "it", "them")} on open (${first(n)} $firstUnsupported)"
            }
            if (unevaluable > 0) {
                val n = unevaluable
                warnings += "${count(n)} could not be evaluated ($reason); " +
                    "${pick(n, "its cached value was", "their cached values were")} cleared and Excel recalculates ${pick(n, "it", "them")} on open (${first(n)} $firstUnevaluable)"
            }
            if (external > 0) {
                val n = external
                warnings += "${count(n)} ${pick(n, "refers", "refer")} to other workbooks and ${pick(n, "was", "were")} not evaluated; " +
                    "${pick(n, "it keeps its cached value", "they keep their cached values")} (${first(n)} $firstExternal)"
            }
            if (circular > 0) {
                val n = circular
                warnings += "${count(n)} ${pick(n, "is part of or depends", "are part of or depend")} on a circular reference; " +
                    "${pick(n, "its cached value is", "their cached values are")} #VALUE! (${first(n)} $firstCircular)"
            }
            return warnings
        }

        private fun count(n: Int) = if (n == 1) "1 formula" else "$n formulas"

        private fun pick(n: Int, one: String, many: String) = if (n == 1) one else many

        private fun first(n: Int) = if (n == 1) "at" else "the first at"

        private fun formula(cell: Cell): String = runCatching { cell.cellFormula }.getOrDefault("?")

        private fun rootOf(e: Throwable): Throwable {
            var current = e
            var depth = 0
            while (depth++ < MAX_CAUSES) current = current.cause?.takeIf { it !== current } ?: break
            return current
        }

    }

    /** The error codes Excel stores: `#NULL!`, `#DIV/0!`, `#VALUE!`, `#REF!`, `#NAME?`, `#NUM!`, `#N/A`. zh-CN: Excel 存储的错误码. */
    private val EXCEL_ERRORS = setOf(0x00, 0x07, 0x0F, 0x17, 0x1D, 0x24, 0x2A)

    private const val MAX_CAUSES = 32

    private const val MAX_REASON = 200

}

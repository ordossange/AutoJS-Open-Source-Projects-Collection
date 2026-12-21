package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * The four chart methods of a workbook handle (roadmap P8.1, P8.2, D258): xls, csv and tsv workbooks answer
 * `UNSUPPORTED`, a workbook opened in mode `stream` answers `getCharts` with `UNSUPPORTED` (the binder makes the changes
 * `READ_ONLY` before they get here).
 * zh-CN: 工作簿句柄的四个图表方法 (路线图 P8.1, P8.2, D258): xls, csv 与 tsv 工作簿报 `UNSUPPORTED`, 以 `stream` 模式打开的工作簿
 * `getCharts` 报 `UNSUPPORTED` (增删改在到达这里之前已由 binder 报 `READ_ONLY`).
 */
internal object ChartOps {

    private val NO_CHARTS = setOf(XlsxContract.FORMAT_XLS, XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV)

    /** `addChart`: answers the model of the new chart (index and name). zh-CN: `addChart`: 返回新图表的模型 (序号与名称). */
    fun add(editor: BookEditor, options: XlsxOptions): ChartModel {
        val meta = editor.view.resolve(options.sheet())
        return change(editor, meta) { workbook, sheet ->
            Charts.add(workbook, sheet, spec(options, editor, "addChart"), editor.limits)
        }
    }

    /** `getCharts`: the `ChartInfo` documents of the sheet; [workbook] is the POI workbook in memory. zh-CN: `getCharts`: 工作表的 `ChartInfo` 文档; [workbook] 为内存中的 POI 工作簿. */
    fun read(book: Book, workbook: Workbook?, options: XlsxOptions): List<Map<String, Any?>> {
        val meta = book.resolve(options.sheet())
        checkFormat(book.format)
        if (book.mode == XlsxContract.MODE_STREAM) throw XlsxFailure.unsupported("charts are not read in mode 'stream'; open the workbook in mode 'full'")
        val xssf = workbook as? XSSFWorkbook ?: throw XlsxFailure.unsupported("this workbook holds no charts")
        return try {
            Charts.read(xssf, xssf.getSheetAt(meta.index - 1), book.limits).map { it.info(book.limits) }
        } catch (e: XlsxFailure) {
            throw e.at(meta.name)
        }
    }

    /** `removeChart`. zh-CN: `removeChart`. */
    fun remove(editor: BookEditor, options: XlsxOptions) {
        val meta = editor.view.resolve(options.sheet())
        change(editor, meta) { _, sheet -> Charts.remove(sheet, index(options, "removeChart")) }
    }

    /** `updateChart`: answers the model of the updated chart. zh-CN: `updateChart`: 返回更新后图表的模型. */
    fun update(editor: BookEditor, options: XlsxOptions): ChartModel {
        val meta = editor.view.resolve(options.sheet())
        return change(editor, meta) { workbook, sheet ->
            val index = index(options, "updateChart")
            Charts.update(workbook, sheet, index, spec(options, editor, "updateChart"), editor.limits)
        }
    }

    private inline fun <T> change(editor: BookEditor, meta: SheetMeta, block: (XSSFWorkbook, XSSFSheet) -> T): T {
        checkFormat(editor.format)
        val workbook = editor.workbook as? XSSFWorkbook ?: throw XlsxFailure.unsupported("this workbook holds no charts")
        try {
            return block(workbook, editor.sheet(meta) as XSSFSheet)
        } catch (e: XlsxFailure) {
            throw e.at(meta.name)
        } finally {
            editor.edited()
        }
    }

    private fun checkFormat(format: String) {
        if (format in NO_CHARTS) throw XlsxFailure.unsupported("$format files hold no charts; save the workbook as xlsx first")
    }

    private fun spec(options: XlsxOptions, editor: BookEditor, op: String): ChartSpec {
        val text = options.string(XlsxContract.KEY_CHART) ?: throw XlsxFailure.invalid("$op needs ${XlsxContract.KEY_CHART}")
        return ChartSpec.parse(text, editor.limits)
    }

    private fun index(options: XlsxOptions, op: String): Int =
        options.int(XlsxContract.KEY_INDEX) ?: throw XlsxFailure.invalid("$op needs ${XlsxContract.KEY_INDEX}")

}

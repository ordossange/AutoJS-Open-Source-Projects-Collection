package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.JsonValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.apache.poi.ss.usermodel.Workbook
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * The rule operations of a workbook (roadmap P2.5, D37, D84 - D86). `addRule` adds a conditional format or a data
 * validation (`ruleKind`) for the rectangles of `range` on one sheet; `getRules` answers the rules of one kind of a sheet
 * as `[{ range, rule }]` (conditional formats by priority, validations in file order); `clearRules` takes `range` out of
 * the rules of one kind, or of both without `ruleKind`, and answers how many rules it changed or removed. Text workbooks
 * (csv / tsv) hold no rules: adding answers `UNSUPPORTED`, reading answers `[]` and clearing 0.
 * zh-CN: 工作簿的规则操作 (路线图 P2.5, D37, D84 - D86). `addRule` 为一个工作表上 `range` 的各矩形添加条件格式或数据有效性
 * (`ruleKind`); `getRules` 以 `[{ range, rule }]` 返回工作表中某一类规则 (条件格式按优先级, 数据有效性按文件顺序); `clearRules`
 * 从某一类规则 (不带 `ruleKind` 时为两类) 中去掉 `range`, 返回改动或删除的规则数. 文本工作簿 (csv / tsv) 不含规则: 添加返回
 * `UNSUPPORTED`, 读取返回 `[]`, 清除返回 0.
 */
internal object Rules {

    /** `addRule`: `ruleKind`, `range` and the JSON `rule` on the sheet of the request. zh-CN: `addRule`: 请求所指工作表上的 `ruleKind`, `range` 与 JSON `rule`. */
    fun add(editor: BookEditor, options: XlsxOptions) {
        val kind = kind(options) ?: throw XlsxFailure.invalid("addRule needs ${XlsxContract.KEY_RULE_KIND}")
        val rangeText = options.string(XlsxContract.KEY_RANGE) ?: throw XlsxFailure.invalid("addRule needs ${XlsxContract.KEY_RANGE}")
        val ruleText = options.string(XlsxContract.KEY_RULE) ?: throw XlsxFailure.invalid("addRule needs ${XlsxContract.KEY_RULE}")
        val meta = editor.view.resolve(options.sheet())
        if (editor.source != null) throw XlsxFailure.unsupported("${editor.format} files hold no ${noun(kind)}s; save the workbook as xlsx first")
        val ranges = RuleRanges.parse(rangeText, editor.limits)
        val value = JsonValues.parse(ruleText, XlsxContract.KEY_RULE)
        val workbook = editor.workbook
        val sheet = editor.sheet(meta)
        val date1904 = editor.view.date1904
        try {
            when (kind) {
                XlsxContract.RULE_CONDITIONAL_FORMAT ->
                    ConditionalFormats.add(workbook, sheet, ranges, ConditionalFormats.parse(value, XlsxContract.KEY_RULE, date1904), XlsxContract.KEY_RULE)
                else ->
                    Validations.add(workbook, sheet, ranges, Validations.parse(value, XlsxContract.KEY_RULE, date1904), XlsxContract.KEY_RULE)
            }
        } catch (e: XlsxFailure) {
            throw e.at(meta.name)
        } finally {
            editor.edited()
        }
    }

    /**
     * `getRules`: the rules of `ruleKind` on the sheet of the request; [workbook] is null for a text workbook.
     * zh-CN: `getRules`: 请求所指工作表上 `ruleKind` 类的规则; 文本工作簿的 [workbook] 为 null.
     */
    fun read(book: Book, workbook: Workbook?, options: XlsxOptions): List<Map<String, Any?>> {
        val kind = kind(options) ?: throw XlsxFailure.invalid("getRules needs ${XlsxContract.KEY_RULE_KIND}")
        val meta = book.resolve(options.sheet())
        workbook ?: return emptyList()
        val sheet = workbook.getSheetAt(meta.index - 1)
        return when (kind) {
            XlsxContract.RULE_CONDITIONAL_FORMAT -> ConditionalFormats.read(workbook, sheet, book.limits)
            else -> Validations.read(workbook, sheet, book.limits, book.date1904)
        }
    }

    /**
     * `clearRules`: takes `range` (one or more rectangles) out of the rules of `ruleKind`, or of both kinds; answers the
     * rules changed or removed, each counted once.
     * zh-CN: `clearRules`: 从 `ruleKind` 类 (或两类) 规则中去掉 `range` (一个或多个矩形); 返回改动或删除的规则数, 每条只计一次.
     */
    fun clear(editor: BookEditor, options: XlsxOptions): Int {
        val kind = kind(options)
        val rangeText = options.string(XlsxContract.KEY_RANGE) ?: throw XlsxFailure.invalid("clearRules needs ${XlsxContract.KEY_RANGE}")
        val meta = editor.view.resolve(options.sheet())
        val cuts = RuleRanges.parse(rangeText, editor.limits)
        if (editor.source != null) return 0
        val workbook = editor.workbook
        val sheet = editor.sheet(meta)
        var count = 0
        try {
            if (kind == null || kind == XlsxContract.RULE_CONDITIONAL_FORMAT) count += ConditionalFormats.clear(workbook, sheet, cuts, editor.limits)
            if (kind == null || kind == XlsxContract.RULE_VALIDATION) count += Validations.clear(workbook, sheet, cuts)
        } catch (e: XlsxFailure) {
            throw e.at(meta.name)
        } finally {
            if (count > 0) editor.edited()
        }
        return count
    }

    private fun kind(options: XlsxOptions): String? = options.choice(XlsxContract.KEY_RULE_KIND, XlsxContract.RULE_KINDS, null)

    private fun noun(kind: String): String = if (kind == XlsxContract.RULE_CONDITIONAL_FORMAT) "conditional format" else "validation"

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxWarningCodes

/**
 * The `missing` policy of a fill and the warnings it collects: one `TEMPLATE_MISSING_VALUE` per path (naming the first
 * cell), one `TEMPLATE_IMAGE_FAILED` per image reference, at most [MAX_WARNINGS] in all.
 * zh-CN: 一次填充的 `missing` 策略与它收集的警告: 每个路径一条 `TEMPLATE_MISSING_VALUE` (写明首个单元格), 每个图片引用一条
 * `TEMPLATE_IMAGE_FAILED`, 总共至多 [MAX_WARNINGS] 条.
 */
internal class FillReport(val missing: String) {

    init {
        require(missing in XlsxContract.MISSINGS) { "unknown missing policy $missing" }
    }

    private val seenPaths = HashSet<String>()

    private val seenImages = HashSet<String>()

    val warnings = ArrayList<String>()

    /** Warnings dropped above [MAX_WARNINGS]. zh-CN: 超过 [MAX_WARNINGS] 而丢弃的警告数. */
    var dropped = 0
        private set

    val keep: Boolean get() = missing == XlsxContract.MISSING_KEEP

    /**
     * Handles a missing [path] at [cell] of [sheet] (a cell like A1, or null for a sheet name): fails for `error`,
     * otherwise records a warning once per path.
     * zh-CN: 处理 [sheet] 中 [cell] 处缺失的 [path] (单元格如 A1, sheet 名时为 null): `error` 时失败, 否则每个路径记一次警告.
     */
    fun missing(path: FillPath, sheet: String, cell: String?) {
        val where = place(sheet, cell)
        if (missing == XlsxContract.MISSING_ERROR) {
            throw XlsxFailure.invalid("template: the data has no '${path.source}' ($where)").at(sheet, cell)
        }
        if (seenPaths.add(path.source)) add(XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_MISSING_VALUE, "${path.source} (first at $where)"))
    }

    /** An image reference without an input, or an input that cannot be decoded. zh-CN: 没有输入或无法解码的图片引用. */
    fun imageFailed(reference: String, reason: String, sheet: String, cell: String?) {
        if (seenImages.add(reference)) {
            add(XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_IMAGE_FAILED, "$reference: $reason (first at ${place(sheet, cell)})"))
        }
    }

    fun warn(text: String) = add(text)

    private fun add(text: String) {
        if (warnings.size < MAX_WARNINGS) warnings += text else dropped++
    }

    /** The warnings, with a closing note when some were dropped. zh-CN: 警告列表, 有丢弃时末尾附一条说明. */
    fun all(): List<String> = if (dropped == 0) warnings else warnings + "$dropped more template warnings were dropped"

    companion object {

        const val MAX_WARNINGS = 100

        fun place(sheet: String, cell: String?): String {
            val quoted = "'${sheet.replace("'", "''")}'"
            return if (cell == null) "the name of the sheet $quoted" else "$quoted!$cell"
        }

    }

}

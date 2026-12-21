package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import android.content.Context
import androidx.annotation.StringRes
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsImporter
import org.autojs.plugin.xlsx.api.XlsxWarningCodes

/**
 * Overwriting an ods the editor opened (roadmap P7.5, D240, Q135 (a)): the editor holds the workbook as xlsx, so the
 * first overwrite of each file is asked first, listing what an ods save loses; the files the user chose to overwrite
 * anyway are remembered (the newest [MAX_FILES]). Scripts are not asked: `workbook.save()` reports the same losses in
 * its `ODS_LOSSY` warning.
 * zh-CN: 覆盖编辑器打开的 ods (路线图 P7.5, D240, Q135 (a)): 编辑器以 xlsx 形式持有工作簿, 因此每个文件第一次覆盖前先询问, 列出 ods
 * 保存会丢失的内容; 用户选择 "仍然覆盖" 的文件会被记住 (最近的 [MAX_FILES] 个). 脚本不询问: `workbook.save()` 在 `ODS_LOSSY`
 * 警告中报告同样的损失.
 */
internal object OdsOverwrite {

    /** One kind of content an ods save loses; [kind] is the engine's English name. zh-CN: ods 保存丢失的一类内容; [kind] 为引擎的英文名称. */
    class Loss(val kind: String, val count: Long)

    /** Formulas that could not be converted and keep only their values. zh-CN: 无法转换, 只保留值的公式. */
    const val FORMULAS = "formulas keeping their values"

    /** The names of the kinds the dialog knows, in its order; other kinds are shown as the engine wrote them. zh-CN: 对话框认识的种类的名称及其顺序; 其他种类按引擎写出的原文显示. */
    val LABELS: Map<String, Int> = linkedMapOf(
        OdsImporter.NUMBER_FORMATS to R.string.viewer_edit_ods_loss_number_formats,
        OdsImporter.HYPERLINKS to R.string.viewer_edit_ods_loss_hyperlinks,
        OdsImporter.VALIDATIONS to R.string.viewer_edit_ods_loss_validations,
        OdsImporter.NAMED_RANGES to R.string.viewer_edit_ods_loss_named_ranges,
        OdsImporter.AUTO_FILTERS to R.string.viewer_edit_ods_loss_auto_filters,
        OdsImporter.CONDITIONAL_FORMATS to R.string.viewer_edit_ods_loss_conditional_formats,
        OdsImporter.PICTURES to R.string.viewer_edit_ods_loss_pictures,
        OdsImporter.CHARTS to R.string.viewer_edit_ods_loss_charts,
        OdsImporter.CHART_DETAILS to R.string.viewer_edit_ods_loss_chart_details,
        OdsImporter.EMBEDDED_OBJECTS to R.string.viewer_edit_ods_loss_embedded_objects,
        OdsImporter.REPEATED_CELLS to R.string.viewer_edit_ods_loss_repeated_cells,
        OdsImporter.RENAMED_SHEETS to R.string.viewer_edit_ods_loss_renamed_sheets,
        OdsExporter.RICH_TEXT to R.string.viewer_edit_ods_loss_rich_text,
        OdsExporter.ERROR_VALUES to R.string.viewer_edit_ods_loss_error_values,
        OdsExporter.COVERED_VALUES to R.string.viewer_edit_ods_loss_covered_values,
        OdsExporter.OVERLAPPING_MERGES to R.string.viewer_edit_ods_loss_overlapping_merges,
        OdsExporter.DRAWINGS to R.string.viewer_edit_ods_loss_drawings,
        OdsExporter.SHEET_PROTECTION to R.string.viewer_edit_ods_loss_sheet_protection,
        FORMULAS to R.string.viewer_edit_ods_loss_formulas,
    )

    /** The string of [kind], or null for a kind the dialog shows as written. zh-CN: [kind] 的字符串, 对话框按原文显示的种类为 null. */
    @StringRes
    fun label(kind: String): Int? = LABELS[kind]

    private const val PREFERENCES = "viewer-edit"

    private const val KEY_CONFIRMED = "ods-overwrite-confirmed"

    private const val MAX_FILES = 200

    private val PART = Regex("^(.*\\S) (\\d+)$")

    private val LEADING_COUNT = Regex("^(\\d+) ")

    /** The key of [target] in the remembered list. zh-CN: [target] 在记录列表中的键. */
    fun key(target: SaveTarget): String = when (target) {
        is SaveTarget.Remote -> target.uri.toString()
        is SaveTarget.Local -> "file:" + runCatching { target.file.canonicalPath }.getOrDefault(target.file.absolutePath)
    }

    fun confirmed(context: Context, key: String): Boolean = key in read(context)

    /** Remembers that overwriting [key] was confirmed (document thread). zh-CN: 记住已确认覆盖 [key] (文档线程). */
    fun confirm(context: Context, key: String) {
        val keys = read(context).filter { it != key }.toMutableList()
        keys += key
        while (keys.size > MAX_FILES) keys.removeAt(0)
        prefs(context).edit().putString(KEY_CONFIRMED, keys.joinToString("\n")).commit()
    }

    /** Forgets every confirmation (tests). zh-CN: 清除全部确认记录 (测试用). */
    fun clear(context: Context) {
        prefs(context).edit().clear().commit()
    }

    /**
     * The losses that the `ODS_LOSSY` and `ODS_FORMULA_KEPT_VALUE` warnings in [warnings] list, added up by kind; known
     * kinds come in [LABELS] order, then the others as they first appear.
     * zh-CN: [warnings] 中 `ODS_LOSSY` 与 `ODS_FORMULA_KEPT_VALUE` 警告列出的损失, 按种类相加; 已知种类按 [LABELS] 排序, 其余按首次出现的顺序排在后面.
     */
    fun losses(warnings: List<String>): List<Loss> {
        val sums = LinkedHashMap<String, Long>()
        fun add(kind: String, count: Long) {
            if (count > 0) sums[kind] = (sums[kind] ?: 0L) + count
        }
        for (warning in warnings) {
            val (code, detail) = XlsxWarningCodes.decode(warning) ?: continue
            when (code) {
                XlsxWarningCodes.ODS_LOSSY -> detail.split(",").forEach { part ->
                    PART.matchEntire(part.trim())?.let { add(it.groupValues[1], it.groupValues[2].toLongOrNull() ?: 0L) }
                }
                XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE -> LEADING_COUNT.find(detail.trim())?.let { add(FORMULAS, it.groupValues[1].toLongOrNull() ?: 0L) }
            }
        }
        val known = LABELS.keys.mapNotNull { kind -> sums[kind]?.let { Loss(kind, it) } }
        val others = sums.filterKeys { it !in LABELS }.map { (kind, count) -> Loss(kind, count) }
        return known + others
    }

    /** Whether [warning] is one that [losses] counts. zh-CN: [warning] 是否为 [losses] 统计的警告. */
    fun isLoss(warning: String): Boolean = XlsxWarningCodes.decode(warning)?.first.let {
        it == XlsxWarningCodes.ODS_LOSSY || it == XlsxWarningCodes.ODS_FORMULA_KEPT_VALUE
    }

    private fun read(context: Context): List<String> =
        prefs(context).getString(KEY_CONFIRMED, null)?.split('\n')?.filter { it.isNotEmpty() }.orEmpty()

    private fun prefs(context: Context) = context.applicationContext.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)

}

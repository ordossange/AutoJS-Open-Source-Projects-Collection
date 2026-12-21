package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R

/**
 * The seven tools of the standalone toolbox, each a wizard on one engine operation: the five tools of roadmap P4.2 on the
 * tool operations of P2.8, the template fill on P6.2 and the image drawing on P10 (roadmap P12.2). [id] is the route
 * argument and the suffix of the test tags; [multiple] tools take several inputs in order.
 * zh-CN: 独立工具箱的七个工具, 每个都是一个引擎操作上的向导: 路线图 P4.2 的五个工具 (P2.8 的工具操作), 模板填充 (P6.2) 与转为图片 (P10)
 * (路线图 P12.2). [id] 是路由参数与测试标签的后缀; [multiple] 的工具按顺序接受多个输入.
 */
internal enum class ToolKind(
    val id: String,
    @param:StringRes val title: Int,
    @param:StringRes val summary: Int,
    @param:DrawableRes val icon: Int,
    val multiple: Boolean = false,
) {

    CONVERT("convert", R.string.toolbox_convert, R.string.toolbox_convert_summary, R.drawable.ic_swap_horiz_24),

    MERGE("merge", R.string.toolbox_merge, R.string.toolbox_merge_summary, R.drawable.ic_call_merge_24, multiple = true),

    SPLIT("split", R.string.toolbox_split, R.string.toolbox_split_summary, R.drawable.ic_call_split_24),

    RECODE("recode", R.string.toolbox_recode, R.string.toolbox_recode_summary, R.drawable.ic_translate_24),

    DEDUPE("dedupe", R.string.toolbox_dedupe, R.string.toolbox_dedupe_summary, R.drawable.ic_filter_list_24),

    /** A template workbook filled with a JSON data file (D379). zh-CN: 以 JSON 数据文件填充模板工作簿 (D379). */
    FILL("fill", R.string.toolbox_fill, R.string.toolbox_fill_summary, R.drawable.ic_description_24),

    /** One sheet drawn as images (D380). zh-CN: 把一个 sheet 绘制为图片 (D380). */
    RENDER("render", R.string.toolbox_render, R.string.toolbox_render_summary, R.drawable.ic_image_24),

    ;

    /** Recoding takes csv / tsv files only; the other tools take every format. zh-CN: 转码只接受 csv / tsv, 其他工具接受全部格式. */
    val textOnly: Boolean get() = this == RECODE

    /** A template is a workbook: csv and tsv files have no cells to copy from (D260). zh-CN: 模板必须是工作簿: csv 与 tsv 不能作模板 (D260). */
    val workbookOnly: Boolean get() = this == FILL

    companion object {

        fun of(id: String?): ToolKind? = entries.firstOrNull { it.id == id }

    }

}

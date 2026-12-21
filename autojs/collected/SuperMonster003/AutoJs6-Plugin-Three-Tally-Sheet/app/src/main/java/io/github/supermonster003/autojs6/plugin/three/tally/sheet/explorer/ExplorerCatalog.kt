package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import android.os.Bundle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import org.autojs.plugin.explorer.api.ExplorerActionCatalogKeys
import org.autojs.plugin.explorer.api.ExplorerActionValues
import org.autojs.plugin.xlsx.api.XlsxContract

/**
 * The file manager tools of roadmap P3.5: the id, the label, where the host shows the entry, which files it applies to
 * and its rank. Every tool opens [ExplorerToolActivity], which asks for the options, shows the progress and writes the
 * results next to the selected files through the host session (appendix D Q2 (a)).
 *
 * The tools match files by extension only: phones and Windows often give `.csv` the MIME type of xls
 * (`application/vnd.ms-excel`), so a MIME type in the catalog would offer "convert to csv" for csv files too.
 * zh-CN: 路线图 P3.5 的文件管理器工具: id, 标签, 宿主在何处显示入口, 适用的文件与排序. 每个工具都打开 [ExplorerToolActivity], 由它询问选项,
 * 显示进度, 并经宿主会话把结果写到选中文件旁边 (附录 D Q2 (a)).
 *
 * 工具只按扩展名匹配文件: 手机与 Windows 常把 `.csv` 的 MIME 类型记为 xls 的 (`application/vnd.ms-excel`), 目录里写 MIME 类型会让 csv
 * 文件也出现 "转换为 csv".
 */
internal enum class ExplorerTool(
    val id: String,
    val labelResourceName: String,
    val labelFallback: String,
    val placement: Int,
    val cardinality: Int,
    val priority: Int,
    val extensions: List<String>,
) {

    /** csv, tsv, xls, xlsm or ods to xlsx. zh-CN: csv, tsv, xls, xlsm 或 ods 转为 xlsx. */
    TO_XLSX(
        "to-xlsx", "explorer_action_to_xlsx", "Convert to xlsx",
        ExplorerActionValues.PLACEMENT_OVERFLOW, ExplorerActionValues.CARDINALITY_SINGLE, 90,
        listOf(XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV, XlsxContract.FORMAT_XLS, XlsxContract.FORMAT_XLSM, XlsxContract.FORMAT_ODS),
    ),

    /**
     * xlsx, xlsm, xls, csv or tsv to ods (roadmap P12.3, D239). zh-CN: xlsx, xlsm, xls, csv 或 tsv 转为 ods (路线图 P12.3, D239).
     */
    TO_ODS(
        "to-ods", "explorer_action_to_ods", "Convert to ods",
        ExplorerActionValues.PLACEMENT_OVERFLOW, ExplorerActionValues.CARDINALITY_SINGLE, 85,
        listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLSM, XlsxContract.FORMAT_XLS, XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV),
    ),

    /** One sheet of a workbook, or a tsv file, to csv. zh-CN: 工作簿的一个 sheet 或 tsv 文件转为 csv. */
    TO_CSV(
        "to-csv", "explorer_action_to_csv", "Convert to csv",
        ExplorerActionValues.PLACEMENT_OVERFLOW, ExplorerActionValues.CARDINALITY_SINGLE, 80,
        listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLSM, XlsxContract.FORMAT_XLS, XlsxContract.FORMAT_TSV, XlsxContract.FORMAT_ODS),
    ),

    /**
     * The used range of one sheet as png images, paged automatically when one image would exceed the limits (roadmap
     * P12.3, D239, D252). zh-CN: 一个 sheet 的已用区域转为 png 图片, 单张超限时自动分页 (路线图 P12.3, D239, D252).
     */
    TO_IMAGE(
        "to-image", "explorer_action_to_image", "Convert to image",
        ExplorerActionValues.PLACEMENT_OVERFLOW, ExplorerActionValues.CARDINALITY_SINGLE, 75,
        listOf(
            XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLSM, XlsxContract.FORMAT_XLS,
            XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV, XlsxContract.FORMAT_ODS,
        ),
    ),

    /** Merges the selected files (the host shows it from two on, like the PDF merge). zh-CN: 合并选中的文件 (与 PDF 合并一样, 宿主从两个起显示). */
    MERGE(
        "merge", "explorer_action_merge", "Merge selected",
        ExplorerActionValues.PLACEMENT_SELECTION_TOOLBAR, ExplorerActionValues.CARDINALITY_MULTIPLE, 100,
        listOf(
            XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLSM, XlsxContract.FORMAT_XLS,
            XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV, XlsxContract.FORMAT_ODS,
        ),
    ),

    /** One file per sheet. zh-CN: 每个 sheet 一个文件. */
    SPLIT_SHEETS(
        "split-sheets", "explorer_action_split_sheets", "Split sheets",
        ExplorerActionValues.PLACEMENT_OVERFLOW, ExplorerActionValues.CARDINALITY_SINGLE, 70,
        listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLSM, XlsxContract.FORMAT_XLS, XlsxContract.FORMAT_ODS),
    ),

    /** csv or tsv text in another encoding. zh-CN: csv 或 tsv 文本换一种编码. */
    CSV_RECODE(
        "csv-recode", "explorer_action_csv_recode", "Change csv encoding",
        ExplorerActionValues.PLACEMENT_OVERFLOW, ExplorerActionValues.CARDINALITY_SINGLE, 60,
        listOf(XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV),
    ),
    ;

    companion object {

        fun of(id: String?): ExplorerTool? = entries.firstOrNull { it.id == id }

    }

}

/**
 * The Explorer Action catalog of the plugin (protocol 28): the menu group named after the plugin and one action per
 * [ExplorerTool]. The actions create their results in the folder of the selected files (`ACCESS_CREATE_IN_PARENT`)
 * through the host session and write nothing through the host's sibling output (`OUTPUT_NONE`).
 * zh-CN: 插件的 Explorer Action 目录 (协议 28): 以插件命名的菜单组, 每个 [ExplorerTool] 一个动作. 动作经宿主会话在选中文件所在的文件夹中创建
 * 结果 (`ACCESS_CREATE_IN_PARENT`), 不经宿主的同级输出写入 (`OUTPUT_NONE`).
 */
internal object ExplorerCatalog {

    const val MENU_GROUP_LABEL_RESOURCE_NAME = "app_name"

    const val MENU_GROUP_LABEL_FALLBACK = "3-Tally Sheet"

    fun catalog(): Bundle = Bundle().apply {
        putInt(ExplorerActionCatalogKeys.PROTOCOL_VERSION, ThreeTallySheetContract.EXPLORER_PROTOCOL_VERSION)
        putString(ExplorerActionCatalogKeys.MENU_GROUP_LABEL_RESOURCE_NAME, MENU_GROUP_LABEL_RESOURCE_NAME)
        putString(ExplorerActionCatalogKeys.MENU_GROUP_LABEL_FALLBACK, MENU_GROUP_LABEL_FALLBACK)
        putParcelableArrayList(ExplorerActionCatalogKeys.ACTIONS, ArrayList(ExplorerTool.entries.map(::action)))
    }

    fun action(tool: ExplorerTool): Bundle = Bundle().apply {
        putString(ExplorerActionCatalogKeys.ID, tool.id)
        putString(ExplorerActionCatalogKeys.LABEL_RESOURCE_NAME, tool.labelResourceName)
        putString(ExplorerActionCatalogKeys.LABEL_FALLBACK, tool.labelFallback)
        putString(ExplorerActionCatalogKeys.ACTIVITY_CLASS_NAME, ExplorerToolActivity::class.java.name)
        putInt(ExplorerActionCatalogKeys.PRESENTATION, ExplorerActionValues.PRESENTATION_ACTIVITY)
        putInt(ExplorerActionCatalogKeys.PRIORITY, tool.priority)
        putInt(ExplorerActionCatalogKeys.TARGET_KIND, ExplorerActionValues.TARGET_FILE)
        putInt(ExplorerActionCatalogKeys.CARDINALITY, tool.cardinality)
        putInt(ExplorerActionCatalogKeys.ACCESS_MODE, ExplorerActionValues.ACCESS_CREATE_IN_PARENT)
        putInt(ExplorerActionCatalogKeys.PLACEMENT, tool.placement)
        putStringArrayList(ExplorerActionCatalogKeys.MIME_TYPES, arrayListOf())
        putStringArrayList(ExplorerActionCatalogKeys.EXTENSIONS, ArrayList(tool.extensions))
        putInt(ExplorerActionCatalogKeys.OUTPUT_MODE, ExplorerActionValues.OUTPUT_NONE)
    }

}

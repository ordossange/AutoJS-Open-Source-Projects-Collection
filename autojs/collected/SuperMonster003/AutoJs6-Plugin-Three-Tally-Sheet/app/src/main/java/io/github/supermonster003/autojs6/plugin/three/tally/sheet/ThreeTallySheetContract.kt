package io.github.supermonster003.autojs6.plugin.three.tally.sheet

import org.autojs.plugin.explorer.api.ExplorerActionPluginActions
import org.autojs.plugin.explorer.api.ExplorerActionProtocol
import org.autojs.plugin.xlsx.api.XlsxActions
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxIds
import org.autojs.plugin.xlsx.api.XlsxOps

/**
 * Identity and contract constants of the plugin (roadmap 5.5). JVM tests keep them equal to the build resources, the
 * Manifest and the README sources.
 * zh-CN: 插件的身份与契约常量 (路线图 5.5 节). JVM 测试保证其与构建资源, Manifest 及 README 源一致.
 */
object ThreeTallySheetContract {

    const val PLUGIN_ID = XlsxIds.PLUGIN_ID
    const val ENGINE = XlsxIds.ENGINE
    const val VARIANT = XlsxIds.VARIANT_DEFAULT

    const val INFO_ACTION = XlsxActions.INFO
    const val INFO_CATEGORY = PLUGIN_ID

    const val SERVICE_ACTION = XlsxActions.SERVICE_ACTION
    const val SERVICE_CATEGORY = XlsxActions.SERVICE_CATEGORY
    const val PLUGIN_PERMISSION = XlsxActions.PLUGIN_PERMISSION

    const val VIEWER_ACTION = XlsxActions.VIEWER_ACTIVITY_ACTION

    /**
     * The packaged-app entry (roadmap Q20 (b)): a service and a viewer alias behind the normal permission
     * [PACKAGED_PERMISSION], which a packaged script app declares in its own manifest.
     * zh-CN: 打包应用入口 (路线图 Q20 (b)): 受普通权限 [PACKAGED_PERMISSION] 保护的服务与查看器别名, 打包后的脚本应用在自己的
     * manifest 中声明该权限.
     */
    const val PACKAGED_SERVICE_ACTION = XlsxActions.PACKAGED_SERVICE_ACTION
    const val PACKAGED_PERMISSION = XlsxActions.PACKAGED_PERMISSION
    const val PACKAGED_VIEWER_ACTION = XlsxActions.PACKAGED_VIEWER_ACTIVITY_ACTION

    /**
     * The types the viewer opens through `ACTION_VIEW` (roadmap 5.5, D10; ods since 1.1.0, P7.5). Intent filters match types case sensitively and
     * the framework hands out lower-case types (`Intent.normalizeMimeType`, `MimeTypeMap`), so xlsm is written in lower
     * case, not as the registered `macroEnabled` (roadmap D51).
     * zh-CN: 查看器经 `ACTION_VIEW` 打开的类型 (路线图 5.5 节, D10; ods 自 1.1.0 起, P7.5). intent filter 匹配类型时区分大小写, 框架给出的类型是小写
     * (`Intent.normalizeMimeType`, `MimeTypeMap`), 所以 xlsm 写成小写, 不用注册名中的 `macroEnabled` (路线图 D51).
     */
    val VIEWER_MIME_TYPES: List<String> = listOf(
        "text/csv",
        "text/comma-separated-values",
        "text/tab-separated-values",
        "application/vnd.ms-excel",
        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
        "application/vnd.ms-excel.sheet.macroenabled.12",
        "application/vnd.oasis.opendocument.spreadsheet",
    )

    /** File name extensions of the viewer path patterns. zh-CN: 查看器路径模式的扩展名. */
    val VIEWER_EXTENSIONS: List<String> = listOf("csv", "tsv", "xls", "xlsx", "xlsm", "ods")

    const val EXPLORER_ACTION = ExplorerActionPluginActions.EXPLORER_ACTION
    const val EXPLORER_PROTOCOL_VERSION = ExplorerActionProtocol.VERSION

    /**
     * The host build the plugin requires: 6642, the local build of host 6.8.1 with xlsx contract version 2 and the other
     * 1.1.0 host items (roadmap D45, D234, D466; 1.0.0 required 6641, D229).
     * zh-CN: 插件要求的宿主构建号: 6642, 即带 xlsx 契约版本 2 与其他 1.1.0 宿主条目的宿主 6.8.1 本地构建号 (路线图 D45, D234, D466;
     * 1.0.0 要求 6641, D229).
     */
    const val REQUIRED_HOST_VERSION = 6642L

    /**
     * The baseline xlsx contract version the plugin reports (roadmap D29, D266): 1, which every host with the contract
     * understands, although the staged AAR is contract version 2. Contract 2 is only the maximum ([MAX_CONTRACT_VERSION]);
     * its operations stay behind feature bits the plugin declares when they work (roadmap P7 - P9).
     * zh-CN: 插件报告的基线 xlsx 契约版本 (路线图 D29, D266): 1, 所有带契约的宿主都认得, 尽管暂存的 AAR 已是契约版本 2. 契约 2
     * 只作为最大版本 ([MAX_CONTRACT_VERSION]); 其操作由特性位把关, 插件在功能可用后才声明 (路线图 P7 - P9).
     */
    const val CONTRACT_VERSION = XlsxContract.MIN_CONTRACT_VERSION

    /** The newest contract version whose AIDL the plugin implements (roadmap D266). zh-CN: 插件已实现其 AIDL 的最新契约版本 (路线图 D266). */
    const val MAX_CONTRACT_VERSION = XlsxContract.MAX_CONTRACT_VERSION

    /**
     * Operations the plugin implements end to end; every other operation answers `UNSUPPORTED: NOT_IMPLEMENTED: <op>`
     * (a workbook opened in stream mode answers its writes and `save` with `READ_ONLY`). Roadmap P2.1 / P2.2 / P2.6 / P2.7:
     * open, the reads and the `run` operations `sniff`, `csvRecode`, `encrypt` and `decrypt`; P2.3: create, the cell
     * writes, styles, sheet properties, images, sheet and row / column operations, save and the streaming writer
     * (`createWriter`); P2.5: the conditional
     * format and validation rules (`addRule`, `getRules`, `clearRules`); P2.4: `recalc` on a handle and as a `run` operation;
     * P2.8: the `run` operations `convert`, `merge` and `dedupe`, and `planSplit` / `split` on a handle; P3.4: `openViewer`;
     * P9.4: the `run` operation `fill`; P10.2 / P10.3: `planRenderImage` / `renderImage` as `run` operations and on a handle.
     * zh-CN: 插件已端到端实现的操作; 其余操作返回 `UNSUPPORTED: NOT_IMPLEMENTED: <op>` (以流模式打开的工作簿对写入与 `save`
     * 返回 `READ_ONLY`). 路线图 P2.1 / P2.2 / P2.6 / P2.7: 打开, 各读取操作, 以及 `run` 操作 `sniff`, `csvRecode`, `encrypt` 与
     * `decrypt`; P2.3: 新建, 单元格写入, 样式, 工作表属性, 图片, 工作表与行列操作, 保存, 以及流式写入器 (`createWriter`); P2.5: 条件格式与
     * 数据有效性规则
     * (`addRule`, `getRules`, `clearRules`); P2.4: 句柄上与作为 `run` 操作的 `recalc`; P2.8: `run` 操作 `convert`, `merge` 与 `dedupe`,
     * 以及句柄上的 `planSplit` / `split`; P3.4: `openViewer`; P9.4: `run` 操作 `fill`; P10.2 / P10.3: 作为 `run` 操作与句柄方法的
 * `planRenderImage` / `renderImage`.
     */
    val IMPLEMENTED_OPS: List<String> = listOf(
        XlsxOps.OPEN,
        XlsxOps.INFO,
        XlsxOps.SHEET_INFO,
        XlsxOps.READ_ROWS,
        XlsxOps.STREAM_ROWS,
        XlsxOps.GET_CELL,
        XlsxOps.FIND,
        XlsxOps.SNIFF,
        XlsxOps.CSV_RECODE,
        XlsxOps.CREATE,
        XlsxOps.WRITE_ROWS,
        XlsxOps.SET_CELLS,
        XlsxOps.SET_STYLES,
        XlsxOps.SET_SHEET_PROPS,
        XlsxOps.ADD_IMAGE,
        XlsxOps.SHEET_OPS,
        XlsxOps.ROW_COLUMN_OPS,
        XlsxOps.SAVE,
        XlsxOps.CREATE_WRITER,
        XlsxOps.ENCRYPT,
        XlsxOps.DECRYPT,
        XlsxOps.ADD_RULE,
        XlsxOps.GET_RULES,
        XlsxOps.CLEAR_RULES,
        XlsxOps.CONVERT,
        XlsxOps.MERGE,
        XlsxOps.DEDUPE,
        XlsxOps.PLAN_SPLIT,
        XlsxOps.SPLIT,
        XlsxOps.RECALC,
        XlsxOps.OPEN_VIEWER,
        XlsxOps.FILL,
        XlsxOps.PLAN_RENDER_IMAGE,
        XlsxOps.RENDER_IMAGE,
    )

    /** The bundled Apache POI (roadmap D26), reported as `xlsxPoiVersion`. zh-CN: 内置的 Apache POI (路线图 D26), 以 `xlsxPoiVersion` 报告. */
    const val POI_VERSION = "5.5.1"

    /** Formats the reader opens (roadmap P2.2, P2.6, P7.1; ods also in stream mode since P7.4). zh-CN: 读取器可打开的格式 (路线图 P2.2, P2.6, P7.1; ods 自 P7.4 起也可流式读取). */
    val FORMATS_READ: List<String> = listOf(
        XlsxContract.FORMAT_XLSX,
        XlsxContract.FORMAT_XLSM,
        XlsxContract.FORMAT_XLS,
        XlsxContract.FORMAT_CSV,
        XlsxContract.FORMAT_TSV,
        XlsxContract.FORMAT_ODS,
    )

    /**
     * Formats the plugin writes (roadmap P2.3, P7.2): `save` writes all six (xlsm only for a workbook opened from xlsm,
     * D33), the streaming writer xlsx, csv and tsv (ods is refused, Q138).
     * zh-CN: 插件可写的格式 (路线图 P2.3, P7.2): `save` 可写全部六种 (xlsm 仅限从 xlsm 打开的工作簿, D33), 流式写入器可写 xlsx, csv 与 tsv
     * (ods 被拒绝, Q138).
     */
    val FORMATS_WRITE: List<String> = listOf(
        XlsxContract.FORMAT_XLSX,
        XlsxContract.FORMAT_XLSM,
        XlsxContract.FORMAT_XLS,
        XlsxContract.FORMAT_CSV,
        XlsxContract.FORMAT_TSV,
        XlsxContract.FORMAT_ODS,
    )

    /**
     * Optional features (`XlsxContract.FEATURES`), each added by the roadmap item that implements it (P2.3 - P2.7, P3.4 `viewer`,
     * P7.3 `odsEncryption`, P8.1 `charts`, P8.3 `writerCharts`, P9.4 `fill`, P10.2 `renderImage`).
     * zh-CN: 可选特性 (`XlsxContract.FEATURES`), 由实现它的路线图条目 (P2.3 - P2.7, P3.4 `viewer`, P7.3 `odsEncryption`, P8.1 `charts`,
     * P8.3 `writerCharts`, P9.4 `fill`, P10.2 `renderImage`) 各自加入.
     */
    val FEATURES: List<String> = listOf(
        XlsxContract.FEATURE_ENCRYPTION_AGILE,
        XlsxContract.FEATURE_ENCRYPTION_RC4,
        XlsxContract.FEATURE_FORMULA_EVALUATION,
        XlsxContract.FEATURE_CONDITIONAL_FORMATS,
        XlsxContract.FEATURE_VALIDATIONS,
        XlsxContract.FEATURE_IMAGES,
        XlsxContract.FEATURE_STREAM_WRITE,
        XlsxContract.FEATURE_VIEWER,
        XlsxContract.FEATURE_VIEWER_REPLACE,
        XlsxContract.FEATURE_ODS_ENCRYPTION,
        XlsxContract.FEATURE_CHARTS,
        XlsxContract.FEATURE_WRITER_CHARTS,
        XlsxContract.FEATURE_FILL,
        XlsxContract.FEATURE_RENDER_IMAGE,
    )

    /** Detail of operations not implemented yet. zh-CN: 尚未实现的操作的详情. */
    const val NOT_IMPLEMENTED = "NOT_IMPLEMENTED"

    /** The plugin instruction resource of the Plugin Center. zh-CN: 插件中心使用的插件说明资源. */
    const val INSTRUCTION_REFERENCE = "@raw/plugin_instruction"

}

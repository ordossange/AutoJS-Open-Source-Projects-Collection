package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.BookEncryption
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import java.io.Closeable

/**
 * A sheet as the `info` document lists it. [used] is the used range (null for an empty sheet); a streamed sheet whose
 * file carries no dimension has [used] estimated from what was read so far, see [exact].
 * zh-CN: `info` 文档列出的工作表. [used] 是已用范围 (空表为 null); 文件不带维度的流式工作表, [used] 是按已读内容的估计, 见 [exact].
 */
class SheetMeta(
    val name: String,
    /** 1-based. zh-CN: 1 基. */
    val index: Int,
    val hidden: Boolean,
    val used: CellRange?,
    val exact: Boolean = true,
) {

    fun document(limits: SheetLimits): LinkedHashMap<String, Any?> = linkedMapOf<String, Any?>(
        "name" to name,
        "index" to index,
        "rows" to (used?.lastRow ?: 0),
        "cols" to (used?.lastColumn ?: 0),
    ).apply {
        // Absent for an empty sheet (host contract "JSON Documents"). zh-CN: 空工作表不带此键 (宿主契约 "JSON Documents").
        used?.let { put("dimension", it.toA1(limits)) }
        put("hidden", hidden)
    }

}

/** Layout facts of `sheetInfo`. zh-CN: `sheetInfo` 的布局信息. */
class SheetLayout(val merges: List<CellRange>, val freezeRows: Int, val freezeColumns: Int, val autoFilter: String?)

/**
 * Rows of one sheet in ascending order from a given row; rows without cells may be absent.
 * zh-CN: 从指定行起按升序给出一个工作表的行; 没有单元格的行可以缺席.
 */
interface SheetCursor : Closeable {

    fun next(): RawRow?

}

/**
 * An open workbook as the reading side sees it (roadmap P2.2): the user model of POI in `full` mode, a streaming reader
 * in `stream` mode, or a csv / tsv file. Calls on one book are serialized by the workbook binder.
 * zh-CN: 读取一侧看到的已打开工作簿 (路线图 P2.2): `full` 模式为 POI 用户模型, `stream` 模式为流式读取器, 或 csv / tsv 文件. 同一
 * 工作簿的调用由工作簿 Binder 串行化.
 */
interface Book : Closeable {

    val format: String

    /** `full` or `stream`. zh-CN: `full` 或 `stream`. */
    val mode: String

    val date1904: Boolean

    val limits: SheetLimits

    val sizeBytes: Long

    val sheets: List<SheetMeta>

    /**
     * The encryption the workbook was opened through, null for a workbook opened without a password (roadmap P2.7).
     * zh-CN: 工作簿打开时所经的加密, 不带密码打开的工作簿为 null (路线图 P2.7).
     */
    val encryption: BookEncryption? get() = null

    /** Extra members of the `info` document (csv encoding and delimiter). zh-CN: `info` 文档的附加成员 (csv 的编码与分隔符). */
    fun infoExtras(): Map<String, Any?> = emptyMap()

    fun layout(sheet: SheetMeta, op: Op? = null): SheetLayout

    /** Rows of [sheet] from [fromRow] on. zh-CN: [sheet] 自 [fromRow] 起的行. */
    fun cursor(sheet: SheetMeta, fromRow: Int, op: Op? = null): SheetCursor

    /** One cell; the default walks a cursor. zh-CN: 单个单元格; 默认实现遍历游标. */
    fun cell(sheet: SheetMeta, ref: CellRef, op: Op? = null): CellData? = cursor(sheet, ref.row, op).use { cursor ->
        while (true) {
            val row = cursor.next() ?: return null
            if (row.row > ref.row) return null
            if (row.row == ref.row) return row.cells.firstOrNull { it.column == ref.column }
        }
        @Suppress("UNREACHABLE_CODE")
        null
    }

    /**
     * [sheet] with an exact used range: a streamed sheet whose file carries no usable dimension is scanned once and the
     * result cached (roadmap D52, D53, D72). Readers that hold exact ranges answer [sheet] itself.
     * zh-CN: 带精确已用范围的 [sheet]: 文件没有可用维度的流式工作表扫描一次并缓存结果 (路线图 D52, D53, D72). 持有精确范围的读取器
     * 直接回答 [sheet].
     */
    fun measure(sheet: SheetMeta, op: Op? = null): SheetMeta = sheet

    fun info(): LinkedHashMap<String, Any?> = linkedMapOf<String, Any?>(
        "format" to format,
        "mode" to mode,
        "sheets" to sheets.map { measure(it).document(limits) },
        "sizeBytes" to (encryption?.sourceBytes ?: sizeBytes),
        "encrypted" to (encryption != null),
    ).apply {
        putAll(infoExtras())
        put("dateSystem", if (date1904) 1904 else 1900)
    }

    fun sheetInfo(sheet: SheetMeta, op: Op? = null): LinkedHashMap<String, Any?> {
        val layout = layout(sheet, op)
        return measure(sheet, op).document(limits).apply {
            put("merges", layout.merges.map { it.toA1(limits) })
            if (layout.freezeRows > 0 || layout.freezeColumns > 0) put("freeze", linkedMapOf("rows" to layout.freezeRows, "cols" to layout.freezeColumns))
            layout.autoFilter?.let { put("autoFilter", it) }
        }
    }

    fun resolve(selector: SheetSelector): SheetMeta = when (selector) {
        is SheetSelector.Name -> sheets.firstOrNull { it.name == selector.name }
            ?: sheets.firstOrNull { it.name.equals(selector.name, ignoreCase = true) }
            ?: throw XlsxFailure.sheetNotFound("no sheet named \"${selector.name}\"").at(selector.name)
        is SheetSelector.Index -> sheets.getOrNull(selector.index - 1)
            ?: throw XlsxFailure.sheetNotFound("sheet index ${selector.index} is beyond the ${sheets.size} sheets")
        SheetSelector.FirstVisible -> sheets.firstOrNull { !it.hidden } ?: sheets.firstOrNull()
            ?: throw XlsxFailure.sheetNotFound("the workbook has no sheet")
    }

}

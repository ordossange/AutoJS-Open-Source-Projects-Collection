package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.res.Resources
import android.graphics.Bitmap
import android.os.Build
import android.os.PersistableBundle
import android.os.SystemClock
import android.view.ViewConfiguration
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.StyleSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.SheetFrame
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerExport
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerViewModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridEdge
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridEditing
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridHit
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSheet
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import kotlin.math.max
import kotlin.math.roundToInt

/** A cell open in the cell editor, at 0-based [sheet], [row], [column]. zh-CN: 在单元格编辑器中打开的单元格, 位于 0 基 [sheet], [row], [column]. */
internal class CellEdit(val sheet: Int, val row: Int, val column: Int, val address: String, val info: EditController.CellInfo)

/** What the color dialog colors. zh-CN: 颜色对话框所设置的对象. */
internal enum class ColorTarget { FONT, FILL }

/**
 * The state of the editor screen (roadmap P3.2, P3.3): which dialog is open, the style of the active cell for the
 * toolbar, and the gestures of the grid. Grid positions here are the 1-based display rows and columns; while the content
 * can be changed the grid is not sorted, so they are the sheet's rows and columns. Range selection and copying work in
 * "Read-only mode" too (roadmap P12.5); [close] closes the viewer.
 * zh-CN: 编辑界面的状态 (路线图 P3.2, P3.3): 打开了哪个对话框, 工具栏显示的活动单元格样式, 以及网格的手势. 这里的网格位置是 1 基显示行与列;
 * 内容可修改时网格不排序, 因此它们就是工作表的行与列. "只读模式" 下同样可以选择区域与复制 (路线图 P12.5); [close] 关闭查看器.
 */
internal class EditUi(val model: ViewerViewModel, private val context: Context, private val message: (String) -> Unit, private val close: () -> Unit) {

    private val resources: Resources get() = context.resources

    val edit: EditController get() = model.edit

    private val document get() = model.document

    private val grid get() = model.grid

    /** The cell editor dialog. zh-CN: 单元格编辑对话框. */
    var cell by mutableStateOf<CellEdit?>(null)

    /** Why the file cannot be edited. zh-CN: 文件无法编辑的原因. */
    var blocked by mutableStateOf<EditLimits.Block?>(null)

    /** The "save changes" dialog of closing the viewer (roadmap P12.5). zh-CN: 关闭查看器时的 "保存更改" 对话框 (路线图 P12.5). */
    var leaving by mutableStateOf(false)

    /** The format chooser of "save as". zh-CN: "另存为" 的格式选择. */
    var formats by mutableStateOf(false)

    /** Notes of the last save. zh-CN: 上次保存的提示. */
    var warnings by mutableStateOf<List<String>?>(null)

    /** The question before overwriting an ods, with what the overwrite loses (D240). zh-CN: 覆盖 ods 之前的询问, 附覆盖会丢失的内容 (D240). */
    var odsLosses by mutableStateOf<List<OdsOverwrite.Loss>?>(null)

    /** The 1-based index of the sheet whose tab menu is open. zh-CN: 打开了标签菜单的工作表的 1 基索引. */
    var sheetMenu by mutableStateOf<Int?>(null)

    var renaming by mutableStateOf<ViewerSheet?>(null)

    var deleting by mutableStateOf<ViewerSheet?>(null)

    /** The custom number format dialog, with the format it starts from. zh-CN: 自定义数字格式对话框及其初始格式. */
    var customFormat by mutableStateOf<String?>(null)

    var color by mutableStateOf<ColorTarget?>(null)

    /** The style of the active cell. zh-CN: 活动单元格的样式. */
    var style by mutableStateOf<EditSession.StyleState?>(null)

    /** The insert / edit chart dialog (roadmap P8.6). zh-CN: 插入 / 编辑图表对话框 (路线图 P8.6). */
    var chart by mutableStateOf<ChartDialogState?>(null)

    /** Runs after the next successful save, such as leaving the editor. zh-CN: 下一次保存成功后执行, 例如退出编辑器. */
    var afterSave: (() -> Unit)? = null

    /** The format chosen for "save as" while the system file picker is open. zh-CN: 系统文件选择器打开期间, "另存为" 所选的格式. */
    var saving: String? = null

    private var brokenNoted = false

    /** The losses of an ods overwrite are being counted. zh-CN: 正在统计 ods 覆盖的损失. */
    private var checkingOds = false

    private var lastKey: Any? = null

    private var lastTime = 0L

    fun start() = model.startEdit(::handle)

    /** Shows what a command, save or entry did. zh-CN: 显示命令, 保存或进入编辑的结果. */
    fun handle(result: EditController.Result) {
        when (result) {
            is EditController.Result.Done -> {
                if (result.styleNotice) message(resources.getString(R.string.viewer_edit_style_not_saved))
                if (result.skipped > 0) message(resources.getString(R.string.viewer_edit_paste_skipped, result.skipped))
            }
            is EditController.Result.Rejected -> message(result.rule.error ?: resources.getString(R.string.viewer_edit_invalid_value))
            is EditController.Result.Blocked -> blocked = result.block
            is EditController.Result.Failed -> {
                afterSave = null
                message(failure(result.error))
            }
            is EditController.Result.Saved -> {
                message(resources.getString(R.string.viewer_saved))
                if (result.warnings.isNotEmpty()) warnings = result.warnings
                val after = afterSave
                afterSave = null
                after?.invoke()
            }
            EditController.Result.ReadOnly -> {
                message(resources.getString(R.string.viewer_edit_read_only))
                formats = true
            }
        }
        if (edit.state?.broken == true && !brokenNoted) {
            brokenNoted = true
            message(resources.getString(R.string.viewer_edit_broken))
        }
    }

    fun failure(error: Throwable): String {
        if (error is PasteRefused) {
            return resources.getString(
                when (error.reason) {
                    PasteRefused.Reason.BEYOND_SHEET -> R.string.viewer_edit_paste_beyond
                    PasteRefused.Reason.MERGED_PART -> R.string.viewer_edit_paste_merged
                },
            )
        }
        val failure = error as? XlsxFailure
        if (failure?.code == XlsxErrorCodes.LIMIT_EXCEEDED) return resources.getString(R.string.viewer_edit_range_too_large)
        return resources.getString(R.string.viewer_edit_failed, failure?.detail ?: error.message ?: error.javaClass.simpleName)
    }

    // ----- commands -----

    fun undo() = edit.undo { result ->
        if (result is EditController.Result.Done) reveal(result.change)
        handle(result)
    }

    fun redo() = edit.redo { result ->
        if (result is EditController.Result.Done) reveal(result.change)
        handle(result)
    }

    /** Selects the cells an undo or redo changed. zh-CN: 选中撤销或重做改动的单元格. */
    private fun reveal(change: EditSession.Change?) {
        // A checkpoint restore or a chart command may remove or renumber the charts. zh-CN: 从检查点还原或图表命令可能删除图表或改变其序号.
        if (change?.kind == ChangeKind.SHEETS || change?.kind == ChangeKind.CHARTS) grid.selectedFloat = null
        val area = change?.area ?: return
        grid.select(area.firstRow + 1, area.firstColumn + 1)
        if (area.cellCount > 1) grid.anchor = CellRef(area.lastRow + 1, area.lastColumn + 1)
        grid.reveal(area.firstRow + 1, area.firstColumn + 1)
    }

    fun save() {
        val state = edit.state ?: return
        when {
            !state.writable -> {
                message(resources.getString(R.string.viewer_edit_read_only))
                formats = true
            }
            // The first overwrite of each ods asks first (roadmap P7.5, D240). zh-CN: 每个 ods 第一次覆盖前先询问 (路线图 P7.5, D240).
            state.format == XlsxContract.FORMAT_ODS -> {
                if (checkingOds) return
                checkingOds = true
                edit.odsLosses { losses ->
                    checkingOds = false
                    if (losses == null) edit.save(::handle) else odsLosses = losses
                }
            }
            else -> edit.save(::handle)
        }
    }

    /** "Overwrite anyway" of the ods question: saves and remembers the choice for this file. zh-CN: ods 询问的 "仍然覆盖": 保存并记住对这个文件的选择. */
    fun overwriteOds() {
        odsLosses = null
        edit.save(true, ::handle)
    }

    /** "Save as" of the ods question. zh-CN: ods 询问的 "另存为". */
    fun saveOdsAs() {
        odsLosses = null
        formats = true
    }

    /** Cancel of the ods question: nothing is written, and no later step of a save runs. zh-CN: ods 询问的 "取消": 不写任何内容, 保存后的后续步骤也不执行. */
    fun cancelOds() {
        odsLosses = null
        afterSave = null
    }

    /**
     * Closes the viewer (Back, close), asking first to save, drop or keep unsaved changes (roadmap P12.5).
     * zh-CN: 关闭查看器 (返回键, 关闭), 有未保存的改动时先询问保存, 不保存或取消 (路线图 P12.5).
     */
    fun exit(then: (() -> Unit)? = null) {
        next = then
        if (edit.state?.dirty == true) leaving = true else closeNow()
    }

    /**
     * Closes the viewer at once, dropping unsaved changes, after what [exit] was asked to do next (the drawer's "Home").
     * zh-CN: 立即关闭查看器, 放弃未保存的改动; 关闭前先做 [exit] 要求的下一步 (抽屉的 "首页").
     */
    fun closeNow() {
        val then = next
        next = null
        then?.invoke()
        close()
    }

    /** What [closeNow] does before closing. zh-CN: [closeNow] 关闭前要做的事. */
    private var next: (() -> Unit)? = null

    /**
     * Turns "Read-only mode" on or off and says so (roadmap P12.5, Q259 (a)); content that cannot be edited tells why.
     * zh-CN: 开启或关闭 "只读模式" 并提示一句 (路线图 P12.5, Q259 (a)); 无法编辑的内容说明原因.
     */
    fun toggleReadOnly() {
        val on = !(edit.readOnly || !edit.editing)
        model.setReadOnly(on) { result ->
            if (result is EditController.Result.Done) {
                message(resources.getString(if (on) R.string.viewer_read_only_on else R.string.viewer_read_only_off))
            } else {
                handle(result)
            }
        }
    }

    fun run(command: EditCommand) = edit.run(command, done = ::handle)

    private fun sheet0(): Int? = document.frame?.sheet?.index?.minus(1)

    /** The selected range as a 0-based area. zh-CN: 以 0 基区域表示的所选区域. */
    fun area(): CellArea? {
        val range = grid.range() ?: return null
        return CellArea(range.firstRow - 1, range.firstColumn - 1, range.lastRow - 1, range.lastColumn - 1)
    }

    private inline fun onRange(block: (Int, CellArea) -> EditCommand) {
        val sheet = sheet0() ?: return
        val area = area() ?: return
        run(block(sheet, area))
    }

    fun clear() = onRange { sheet, area -> EditCommand.Clear(sheet, area) }

    // ----- clipboard (D142) -----

    private val clipboard: ClipboardManager? get() = context.getSystemService(ClipboardManager::class.java)

    /**
     * Copies the selected range: the editor keeps the cells (values, formulas, styles) and the system clipboard gets
     * their display texts, tab separated, with the copy's id, so a paste can tell its own copy from text of other apps.
     * zh-CN: 复制所选区域: 编辑器保留这些单元格 (值, 公式, 样式), 系统剪贴板得到以制表符分隔的显示文本并带上这份复制的 id, 粘贴时据此区分本编辑器的
     * 复制与其他应用的文本.
     */
    fun copy() {
        val sheet = sheet0() ?: return
        val area = area() ?: return
        if (!edit.editing) {
            copyText()
            return
        }
        edit.copy(sheet, area) { clip, error ->
            if (clip == null) {
                if (error != null) message(failure(error))
                return@copy
            }
            EditClipboard.clip = clip
            val text = clip.text
            // Too long for the system clipboard: an empty text still marks the copy as the latest one.
            // zh-CN: 太长放不进系统剪贴板: 放一段空文本, 仍把这份复制标记为最新的一份.
            val data = ClipData.newPlainText(resources.getString(R.string.viewer_copy), text.orEmpty())
            data.description.extras = PersistableBundle().apply { putLong(CLIP_ID, clip.id) }
            val placed = runCatching { clipboard?.setPrimaryClip(data) }.isSuccess && clipboard != null
            when {
                text == null || !placed -> message(resources.getString(R.string.viewer_edit_copy_internal))
                Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU -> message(resources.getString(R.string.viewer_copied))
            }
        }
    }

    /**
     * Copies the shown texts of the selected range when no editor holds the content (a large or paged file, a script's
     * table, roadmap P12.5); a paged sheet copies at most [ViewerExport.MAX_PAGED_ROWS] rows, like "Export as image".
     * zh-CN: 没有编辑器持有内容时 (大文件或分页文件, 脚本的表格, 路线图 P12.5) 复制所选区域的显示文本; 分页工作表与 "导出为图片" 一样至多复制
     * [ViewerExport.MAX_PAGED_ROWS] 行.
     */
    private fun copyText() {
        val range = grid.range() ?: return
        document.rangeText(range, EditLimits.MAX_RANGE_CELLS, ViewerExport.MAX_PAGED_ROWS) { text ->
            if (text == null) {
                message(resources.getString(R.string.viewer_edit_range_too_large))
                return@rangeText
            }
            val placed = runCatching { clipboard?.setPrimaryClip(ClipData.newPlainText(resources.getString(R.string.viewer_copy), text)) }.isSuccess && clipboard != null
            when {
                !placed -> message(resources.getString(R.string.viewer_edit_range_too_large))
                Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU -> message(resources.getString(R.string.viewer_copied))
            }
        }
    }

    /**
     * Pastes at the selected range: the editor's own copy when it is still the latest one on the system clipboard
     * (whole, or [valuesOnly]), otherwise the clipboard's text from the top-left selected cell on.
     * zh-CN: 粘贴到所选区域: 编辑器自己的复制仍是系统剪贴板上最新的一份时粘贴它 (完整或 [valuesOnly]), 否则从所选区域左上角开始粘贴剪贴板中的文本.
     */
    fun paste(valuesOnly: Boolean) {
        val sheet = sheet0() ?: return
        val area = area() ?: return
        val primary = runCatching { clipboard?.primaryClip }.getOrNull()
        val clip = EditClipboard.clip
        // An image or other non-text item would coerce to its uri. zh-CN: 图片等非文本条目会被转换为其 uri, 因此只取文本.
        val text = runCatching {
            primary?.takeIf { it.itemCount > 0 }?.let { data ->
                val item = data.getItemAt(0)
                item.text?.toString() ?: item.coerceToText(context)?.toString()?.takeIf { data.description.hasMimeType("text/*") }
            }
        }.getOrNull()
        val id = runCatching { primary?.description?.extras?.getLong(CLIP_ID, 0L) }.getOrNull()
        val pasted = { result: EditController.Result ->
            if (result is EditController.Result.Done) reveal(result.change)
            handle(result)
        }
        if (clip != null && (id == clip.id || clip.text?.isNotEmpty() == true && text == clip.text)) {
            edit.paste(sheet, area, clip, valuesOnly, pasted)
            return
        }
        if (text.isNullOrEmpty()) {
            message(resources.getString(R.string.viewer_edit_paste_empty))
            return
        }
        edit.pasteText(sheet, area.firstRow, area.firstColumn, text, pasted)
    }

    fun insertRows(below: Boolean) = onRange { sheet, area ->
        EditCommand.Lines(sheet, RowColumnOps.Axis.ROWS, if (below) area.lastRow + 1 else area.firstRow, area.lastRow - area.firstRow + 1, true)
    }

    fun insertColumns(right: Boolean) = onRange { sheet, area ->
        EditCommand.Lines(sheet, RowColumnOps.Axis.COLUMNS, if (right) area.lastColumn + 1 else area.firstColumn, area.lastColumn - area.firstColumn + 1, true)
    }

    fun deleteRows() = onRange { sheet, area ->
        EditCommand.Lines(sheet, RowColumnOps.Axis.ROWS, area.firstRow, area.lastRow - area.firstRow + 1, false)
    }

    fun deleteColumns() = onRange { sheet, area ->
        EditCommand.Lines(sheet, RowColumnOps.Axis.COLUMNS, area.firstColumn, area.lastColumn - area.firstColumn + 1, false)
    }

    fun fitWidth() = onRange { sheet, area -> EditCommand.ColumnWidth(sheet, area.columns, null) }

    fun defaultHeight() = onRange { sheet, area -> EditCommand.RowHeight(sheet, area.rows, -1) }

    /** Lays a style spec (as scripts write it) over the selected range. zh-CN: 把样式描述 (与脚本的写法相同) 叠加到所选区域. */
    fun applyStyle(spec: Map<String, Any>) {
        val parsed = try {
            StyleSpec.parse(spec, "style")
        } catch (e: Exception) {
            message(failure(e))
            return
        }
        onRange { sheet, area -> EditCommand.StyleRange(sheet, area, StylePatch.Spec(parsed)) }
    }

    /** Sets the number format of the selected range; false when [format] is not valid. zh-CN: 设置所选区域的数字格式; [format] 无效时返回 false. */
    fun applyFormat(format: String): Boolean {
        val parsed = try {
            StyleSpec.numberFormat(format)
        } catch (_: Exception) {
            return false
        }
        onRange { sheet, area -> EditCommand.StyleRange(sheet, area, StylePatch.Spec(parsed)) }
        return true
    }

    fun applyBorders(preset: BorderPreset) = onRange { sheet, area -> EditCommand.StyleRange(sheet, area, StylePatch.Borders(preset)) }

    /** Reads the style of the active cell for the toolbar. zh-CN: 读取活动单元格的样式供工具栏显示. */
    fun loadStyle() {
        val sheet = sheet0()
        val selected = grid.selection
        if (sheet == null || selected == null) {
            style = null
            return
        }
        edit.style(sheet, selected.row - 1, selected.column - 1) { style = it }
    }

    // ----- charts (roadmap P8.6, D239) -----

    /**
     * Why charts cannot be inserted or changed, or null: xls, csv and tsv workbooks hold no charts the editor can change,
     * and saving to xls, csv or tsv drops them (D336); [forDelete] skips the second, as deleting loses nothing more.
     * zh-CN: 无法插入或修改图表的原因, 或 null: xls, csv 与 tsv 工作簿中没有编辑器可修改的图表, 保存为 xls, csv 或 tsv 时图表会丢失 (D336);
     * [forDelete] 跳过后者, 因为删除不会再多丢什么.
     */
    fun chartBlock(forDelete: Boolean = false): String? {
        val state = edit.state ?: return null
        if (state.book in NO_CHART_FORMATS) return resources.getString(R.string.viewer_edit_chart_unavailable, state.book)
        if (!forDelete && state.format in NO_CHART_FORMATS) return resources.getString(R.string.viewer_edit_chart_unavailable_target, state.format)
        return null
    }

    /** The chart selected on the grid, or null. zh-CN: 网格上选中的图表, 或 null. */
    fun selectedChart(): SheetFloat? {
        val index = grid.selectedFloat ?: return null
        return document.frame?.floats?.firstOrNull { it.float.index == index && it.float.kind == FloatKind.CHART }?.float
    }

    /** Opens the insert chart dialog over the selected range. zh-CN: 以所选区域打开插入图表对话框. */
    fun insertChart() {
        chartBlock()?.let {
            message(it)
            return
        }
        val frame = document.frame ?: return
        val limits = SheetLimits.forFormat(edit.state?.book)
        val home = frame.sheet.name
        val form = ChartForms.insert(grid.range(), home, usedRows(frame), usedColumns(frame), limits)
        chart = ChartDialogState(frame.sheet.index - 1, home, null, form, limits)
    }

    /** Opens the edit chart dialog on the selected chart. zh-CN: 在选中的图表上打开编辑图表对话框. */
    fun editChart() {
        chartBlock()?.let {
            message(it)
            return
        }
        val frame = document.frame ?: return
        val model = selectedChart()?.chart as? ChartModel ?: return
        when {
            model.index == 0 -> message(resources.getString(R.string.viewer_edit_chart_grouped))
            !model.supported -> message(resources.getString(R.string.viewer_edit_chart_unsupported))
            else -> {
                val limits = SheetLimits.forFormat(edit.state?.book)
                val home = frame.sheet.name
                chart = ChartDialogState(
                    frame.sheet.index - 1, home, model.index, ChartForms.edit(model, home, limits), limits,
                    flattened = model.groups.size > 1 || model.threeD,
                )
            }
        }
    }

    /** Deletes the selected chart. zh-CN: 删除选中的图表. */
    fun deleteChart() {
        chartBlock(forDelete = true)?.let {
            message(it)
            return
        }
        val model = selectedChart()?.chart as? ChartModel ?: return
        if (model.index == 0) {
            message(resources.getString(R.string.viewer_edit_chart_grouped))
            return
        }
        val sheet = sheet0() ?: return
        grid.selectedFloat = null
        run(ChartRemove(sheet, model.index))
    }

    /** OK of the chart dialog: applies [spec] (null when editing changed nothing). zh-CN: 图表对话框的 "确定": 应用 [spec] (编辑而未改动时为 null). */
    fun submitChart(state: ChartDialogState, spec: String?) {
        chart = null
        if (spec == null) return
        val index = state.index
        if (index != null) {
            run(ChartUpdate(state.sheet, index, spec))
            return
        }
        val from = ChartForms.place(state.form, state.home, state.limits)
        edit.run(ChartAdd(state.sheet, spec)) { result ->
            if (result is EditController.Result.Done) grid.reveal(from.row, from.column)
            handle(result)
        }
    }

    fun closeChart() {
        chart = null
    }

    /** Draws the preview of the chart dialog; see [EditController.chartPreview]. zh-CN: 绘制图表对话框的预览; 见 [EditController.chartPreview]. */
    fun chartPreview(state: ChartDialogState, spec: String?, width: Int, height: Int, density: Float, done: (Bitmap?, String?) -> Unit) =
        edit.chartPreview(state.sheet, spec, state.index, width, height, density, done)

    // ----- sheets -----

    fun addSheet() {
        val current = sheet0() ?: return
        run(EditCommand.AddSheet(null, null, current))
    }

    fun renameSheet(sheet: ViewerSheet, name: String) = run(EditCommand.RenameSheet(sheet.index - 1, name))

    fun deleteSheet(sheet: ViewerSheet) = run(EditCommand.DeleteSheet(sheet.index - 1))

    /** Moves [sheet] to the place of the visible sheet [beside]. zh-CN: 把 [sheet] 移到可见工作表 [beside] 的位置. */
    fun moveSheet(sheet: ViewerSheet, beside: ViewerSheet) = run(EditCommand.MoveSheet(sheet.index - 1, beside.index - 1))

    /** Whether [name] can name [sheet]: 1 to 31 characters Excel allows, unique without case. zh-CN: [name] 能否用作 [sheet] 的名称: 1 至 31 个 Excel 允许的字符, 不区分大小写时唯一. */
    fun validSheetName(sheet: ViewerSheet, name: String): Boolean {
        if (name.isBlank() || name.length > 31) return false
        if (name.startsWith("'") || name.endsWith("'")) return false
        if (name.any { it in SHEET_NAME_CHARS || it.isISOControl() }) return false
        return document.sheets.none { it.index != sheet.index && it.name.equals(name, ignoreCase = true) }
    }

    // ----- cells -----

    /** Opens the cell editor on the active cell. zh-CN: 在活动单元格上打开单元格编辑器. */
    fun openCell() {
        val selected = grid.selection ?: return
        openCell(selected.row, selected.column)
    }

    fun openCell(row: Int, column: Int) {
        val frame = document.frame ?: return
        // A merged area is edited through its top left cell. zh-CN: 合并区域经其左上角单元格编辑.
        val merge = frame.mergeAt(row, column)
        val r = merge?.firstRow ?: row
        val c = merge?.firstColumn ?: column
        val sheet = frame.sheet.index - 1
        edit.cell(sheet, r - 1, c - 1) { info ->
            if (info != null && edit.editing) cell = CellEdit(sheet, r - 1, c - 1, Ranges.columnLetters(c) + r, info)
        }
    }

    // ----- gestures -----

    /**
     * A tap while editing: a cell is selected (with Shift the range extends to it) and a second tap on it opens the
     * cell editor; a header selects its column or row, and a double tap on the edge between two headers fits the
     * column width or resets the row height.
     * zh-CN: 编辑时的点按: 选中单元格 (按住 Shift 时把所选区域扩展到该单元格), 再次点按打开单元格编辑器; 点按标题选中整列或整行, 双击两个标题之间的边线自动调整列宽或恢复默认行高.
     */
    fun tap(hit: GridHit, offset: Offset, shift: Boolean) {
        val frame = document.frame ?: return
        val edge = if (hit is GridHit.Cell) null else grid.edge(offset.x, offset.y)
        val key: Any = edge ?: hit
        val now = SystemClock.uptimeMillis()
        val again = key == lastKey && now - lastTime <= ViewConfiguration.getDoubleTapTimeout()
        lastKey = if (again) null else key
        lastTime = now
        when (hit) {
            is GridHit.Cell -> when {
                again -> openCell(hit.row, hit.column)
                shift && grid.selection != null -> grid.anchor = CellRef(hit.row, hit.column)
                grid.selection == CellRef(hit.row, hit.column) && grid.anchor == null -> openCell(hit.row, hit.column)
                else -> grid.select(hit.row, hit.column)
            }
            is GridHit.ColumnHeader -> if (again && edge is GridEdge.Column) {
                sheet0()?.let { run(EditCommand.ColumnWidth(it, (edge.column - 1)..(edge.column - 1), null)) }
            } else if (!again) {
                selectColumn(frame, hit.column)
            }
            is GridHit.RowHeader -> if (again && edge is GridEdge.Row) {
                sheet0()?.let { run(EditCommand.RowHeight(it, (edge.row - 1)..(edge.row - 1), -1)) }
            } else if (!again) {
                selectRow(frame, hit.row)
            }
        }
    }

    /** Selects [column] down to the used rows. zh-CN: 选中 [column] 到已用行为止. */
    fun selectColumn(frame: SheetFrame, column: Int) {
        grid.selection = CellRef(1, column)
        grid.anchor = CellRef(usedRows(frame), column)
    }

    /** Selects [row] across the used columns. zh-CN: 选中 [row] 到已用列为止. */
    fun selectRow(frame: SheetFrame, row: Int) {
        grid.selection = CellRef(row, 1)
        grid.anchor = CellRef(row, usedColumns(frame))
    }

    /**
     * Range selection and resizing through the grid. Read-only content selects ranges the same way (roadmap P12.5) but
     * resizes only columns, in the view (D176).
     * zh-CN: 经网格选择区域与调整尺寸. 只读内容以同样方式选择区域 (路线图 P12.5), 但只能调整列宽, 只改视图 (D176).
     */
    val gridEditing = object : GridEditing {

        override val resizesRows: Boolean get() = edit.editable

        override fun press(hit: GridHit) {
            val frame = document.frame ?: return
            val range = grid.range()
            when (hit) {
                is GridHit.Cell -> if (range == null || hit.row !in range.firstRow..range.lastRow || hit.column !in range.firstColumn..range.lastColumn) {
                    grid.select(hit.row, hit.column)
                }
                is GridHit.ColumnHeader -> if (range == null || hit.column !in range.firstColumn..range.lastColumn || range.firstRow != 1) {
                    selectColumn(frame, hit.column)
                }
                is GridHit.RowHeader -> if (range == null || hit.row !in range.firstRow..range.lastRow || range.firstColumn != 1) {
                    selectRow(frame, hit.row)
                }
            }
        }

        override fun extend(hit: GridHit) {
            val frame = document.frame ?: return
            when (hit) {
                is GridHit.Cell -> grid.anchor = CellRef(hit.row, hit.column)
                is GridHit.ColumnHeader -> grid.anchor = CellRef(grid.anchor?.row ?: usedRows(frame), hit.column)
                is GridHit.RowHeader -> grid.anchor = CellRef(hit.row, grid.anchor?.column ?: usedColumns(frame))
            }
        }

        override fun resize(edge: GridEdge, size: Float) {
            val dp = size / grid.density
            if (!edit.editable) {
                if (edge is GridEdge.Column) document.setColumnWidth(edge.column, dp)
                return
            }
            val sheet = sheet0() ?: return
            val range = grid.range()
            when (edge) {
                is GridEdge.Column -> {
                    // A whole-column selection that holds the edge resizes all its columns. zh-CN: 包含该边线的整列选择会调整其中所有列.
                    val columns = if (range != null && edge.column in range.firstColumn..range.lastColumn && range.firstRow == 1) {
                        range.firstColumn..range.lastColumn
                    } else {
                        edge.column..edge.column
                    }
                    val units = PoiSource.widthUnits(dp).coerceIn(MIN_WIDTH_UNITS, MAX_WIDTH_UNITS)
                    run(EditCommand.ColumnWidth(sheet, (columns.first - 1)..(columns.last - 1), units))
                }
                is GridEdge.Row -> {
                    val rows = if (range != null && edge.row in range.firstRow..range.lastRow && range.firstColumn == 1) {
                        range.firstRow..range.lastRow
                    } else {
                        edge.row..edge.row
                    }
                    val twips = (dp * TWIPS_PER_DP).roundToInt().coerceIn(MIN_ROW_TWIPS, MAX_ROW_TWIPS)
                    run(EditCommand.RowHeight(sheet, (rows.first - 1)..(rows.last - 1), twips))
                }
            }
        }

    }

    companion object {

        /** Workbooks of these formats hold no charts the editor can change (D336). zh-CN: 这些格式的工作簿没有编辑器可修改的图表 (D336). */
        private val NO_CHART_FORMATS = setOf(XlsxContract.FORMAT_XLS, XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV)

        /** Characters Excel does not allow in sheet names. zh-CN: Excel 不允许出现在工作表名中的字符. */
        private val SHEET_NAME_CHARS = setOf('[', ']', ':', '*', '?', '/', 92.toChar())

        /** The extra of the system clip that names the editor's copy. zh-CN: 系统剪贴内容中标明编辑器复制的附加项. */
        private const val CLIP_ID = "io.github.supermonster003.autojs6.plugin.three.tally.sheet.CLIP_ID"

        private const val TWIPS_PER_DP = 15f

        /** One character. zh-CN: 一个字符. */
        private const val MIN_WIDTH_UNITS = 256

        /** 255 characters, Excel's widest column. zh-CN: 255 个字符, Excel 的最大列宽. */
        private const val MAX_WIDTH_UNITS = 255 * 256

        /** 6 dp. zh-CN: 6 dp. */
        private const val MIN_ROW_TWIPS = 90

        /** 409 points, Excel's tallest row. zh-CN: 409 磅, Excel 的最大行高. */
        private const val MAX_ROW_TWIPS = 409 * 20

        /** The rows of the used range, without the empty rows the editor adds. zh-CN: 已用范围的行数, 不含编辑器追加的空行. */
        fun usedRows(frame: SheetFrame): Int = max(1, frame.rows - if (frame.padded) PoiSource.EDIT_ROWS else 0)

        fun usedColumns(frame: SheetFrame): Int = max(1, frame.columns - if (frame.padded) PoiSource.EDIT_COLUMNS else 0)

    }

}

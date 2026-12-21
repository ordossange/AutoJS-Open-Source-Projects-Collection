package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Context
import android.os.Handler
import android.os.Looper
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.GeneratedScript
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.ResourceScriptTexts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.ScriptCodeDialog
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.ScriptInput
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.TallyScripts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.SheetImages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolResult
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolRunner
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolboxFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolboxPreferences
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.WizardViewModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.rememberStorageAccess
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.scaleLabel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings.WarningNotes
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PagedSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSource
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.util.Locale
import java.util.concurrent.atomic.AtomicLong
import kotlin.coroutines.resume
import kotlin.math.max
import kotlin.math.min
import kotlinx.coroutines.suspendCancellableCoroutine

/**
 * What the viewer can draw of its document (roadmap P12.1, D383): [FULL] a workbook loaded whole, by the used range of
 * the sheet or a range; [PAGED] a file paged for its size, by a range of at most [ViewerExport.MAX_PAGED_ROWS] rows and
 * values only. The views of a script (`xlsx.view` of rows or columns) are not drawn.
 * zh-CN: 查看器能把其文档画成什么 (路线图 P12.1, D383): [FULL] 整载的工作簿, 按工作表的已用范围或一个范围; [PAGED] 因体积而分页打开的文件, 按至多
 * [ViewerExport.MAX_PAGED_ROWS] 行的范围, 只画值. 脚本的视图 (`xlsx.view` 的行或列) 不提供导出.
 */
internal enum class ExportKind { FULL, PAGED }

/**
 * The choices of the export dialog: the used range ([used]) or the range [range] in file rows, the [scale] (pixels per
 * dp), the row and column [headings], the image [format] and [pages] by rows.
 * zh-CN: 导出对话框的选项: 已用范围 ([used]) 或按文件行号的范围 [range], 缩放 [scale] (每 dp 的像素数), 行列表头 [headings], 图片格式 [format],
 * 以及是否按行分页 [pages].
 */
internal data class ExportSettings(
    val used: Boolean,
    val range: String,
    val scale: Double = SheetImages.DEFAULT_SCALE,
    val headings: Boolean = false,
    val format: String = XlsxContract.IMAGE_FORMAT_PNG,
    val pages: Boolean = false,
)

/**
 * The viewer's "Export as image" (roadmap P12.1): which document can be drawn, the range it starts from, the check of
 * the range and the drawing itself on the document thread through [SheetImages], written as [ToolRunner.writeImages]
 * writes the image wizard's results (D380).
 * zh-CN: 查看器的 "导出为图片" (路线图 P12.1): 哪些文档可以绘制, 初始范围, 范围检查, 以及经 [SheetImages] 在文档线程上的绘制, 写出方式与图片向导的结果
 * 相同 ([ToolRunner.writeImages], D380).
 */
internal object ViewerExport {

    /** The most rows drawn of a paged file (roadmap P12.1). zh-CN: 分页打开的文件最多绘制的行数 (路线图 P12.1). */
    const val MAX_PAGED_ROWS = 5000

    const val TAG = "viewer.export"

    const val TAG_MENU = "viewer.menu.export"

    private val ids = AtomicLong()

    private val main by lazy { Handler(Looper.getMainLooper()) }

    fun kindOf(source: ViewerSource?): ExportKind? = when (source) {
        is PoiSource -> ExportKind.FULL
        is PagedSource -> ExportKind.PAGED
        else -> null
    }

    private fun bookOf(source: ViewerSource?): Book? = when (source) {
        is PoiSource -> source.book
        is PagedSource -> source.book
        else -> null
    }

    /**
     * The range the dialog starts from, in file rows: the selection ([selection] in display rows, a sorted view mapped
     * back to the rows of the file); without one, for a paged file, the first [MAX_PAGED_ROWS] rows read so far.
     * zh-CN: 对话框的初始范围, 按文件行号: 选区 ([selection] 为显示行号, 排序后的视图映射回文件行号); 没有选区时, 分页打开的文件取已读入的前
     * [MAX_PAGED_ROWS] 行.
     */
    fun initialRange(frame: SheetFrame, selection: CellRange?, kind: ExportKind): String {
        if (selection != null) {
            var first = Int.MAX_VALUE
            var last = 0
            val rows = selection.firstRow..min(selection.lastRow, selection.firstRow + MAX_SCAN_ROWS)
            for (row in rows) {
                val source = frame.sourceRow(row)
                first = min(first, source)
                last = max(last, source)
            }
            return CellRange(first, selection.firstColumn, max(first, last), selection.lastColumn).toA1()
        }
        if (kind == ExportKind.FULL) return ""
        return CellRange(1, 1, min(max(1, frame.rows), MAX_PAGED_ROWS), max(1, frame.columns)).toA1()
    }

    /** What is wrong with [settings] for [kind] in [limits], or null. zh-CN: [settings] 对 [kind] 在 [limits] 下的问题, 没有时为 null. */
    fun problem(settings: ExportSettings, kind: ExportKind, limits: SheetLimits): RangeProblem? {
        if (settings.used && kind == ExportKind.FULL) return null
        val text = settings.range.trim()
        if (text.isEmpty()) return RangeProblem.MISSING
        val range = runCatching { Ranges.parse(text, limits) }.getOrNull() ?: return RangeProblem.INVALID
        if (kind == ExportKind.PAGED && range.rowCount > MAX_PAGED_ROWS) return RangeProblem.TOO_MANY_ROWS
        return null
    }

    enum class RangeProblem { MISSING, INVALID, TOO_MANY_ROWS }

    /**
     * The `renderImage` options of [settings] for sheet [sheetIndex] (1-based), named [outputName].
     * zh-CN: [settings] 对第 [sheetIndex] 个工作表 (1 基) 的 `renderImage` 选项, 以 [outputName] 命名.
     */
    fun values(settings: ExportSettings, sheetIndex: Int, outputName: String): LinkedHashMap<String, Any?> = linkedMapOf<String, Any?>(
        XlsxContract.KEY_SHEET_INDEX to sheetIndex,
        XlsxContract.KEY_PAGES to settings.pages,
        XlsxContract.KEY_SCALE to settings.scale,
        XlsxContract.KEY_HEADINGS to settings.headings,
        XlsxContract.KEY_IMAGE_FORMAT to settings.format,
        XlsxContract.KEY_OUTPUT_NAME to outputName,
    ).apply {
        if (!settings.used) put(XlsxContract.KEY_RANGE, settings.range.trim())
    }

    /**
     * Draws sheet [sheetIndex] of the open document as [settings] say into [folder] on the document thread, without
     * scaling down (an image beyond the limits fails with `LIMIT_EXCEEDED`, so the dialog can offer pages); [progress]
     * (0 to 1) and [done] are called on the main thread. Answers the operation, for cancelling.
     * zh-CN: 在文档线程上按 [settings] 把已打开文档的第 [sheetIndex] 个工作表画进 [folder], 不自动缩小 (超出上限时以 `LIMIT_EXCEEDED` 失败, 对话框
     * 因此可以提供分页); [progress] (0 到 1) 与 [done] 在主线程上调用. 返回操作对象, 用于取消.
     */
    fun draw(
        document: ViewerDocument,
        sheetIndex: Int,
        displayName: String,
        settings: ExportSettings,
        folder: File,
        progress: (Float) -> Unit,
        done: (Result<ToolResult>) -> Unit,
    ): Op {
        val op = Op(ids.incrementAndGet(), "viewer-export", null)
        document.withSource { source, _ ->
            val result = runCatching {
                val book = bookOf(source) ?: throw XlsxFailure.unsupported("this view cannot be drawn")
                if (!folder.isDirectory && !folder.mkdirs()) throw XlsxFailure.invalid("cannot create ${folder.absolutePath}")
                val name = ToolRunner.imageName(folder, displayName, settings.format)
                val values = values(settings, sheetIndex, name)
                val rows = object : RowProgress {
                    private var total = -1L
                    private var shown = -1
                    override fun total(rows: Long) {
                        total = rows
                    }

                    override fun rows(done: Long) {
                        if (total <= 0) return
                        val percent = (done * 100 / total).toInt().coerceIn(0, 100)
                        if (percent == shown) return
                        shown = percent
                        main.post { progress(percent / 100f) }
                    }
                }
                RenderSource.book(book, XlsxOptions(MapValues(values))).use { render ->
                    SheetImages.draw(render, values, op, rows, scaleDown = false) { pages -> ToolRunner.writeImages(pages, folder, name, displayName, op) }
                }
            }
            main.post { done(result) }
        }
        return op
    }

    /**
     * What [document] can be drawn as, asked on the document thread (the source changes with a load or an edit).
     * zh-CN: [document] 能否导出为图片, 在文档线程上询问 (来源随加载或编辑而变化).
     */
    suspend fun kindOf(document: ViewerDocument): ExportKind? = suspendCancellableCoroutine { continuation ->
        document.withSource { source, _ ->
            val kind = kindOf(source)
            main.post { if (continuation.isActive) continuation.resume(kind) }
        }
    }

    /** Whether writing to [folder] needs all files access: anything outside the app's own folders. zh-CN: 写入 [folder] 是否需要所有文件访问权限: 应用自身目录之外的位置都需要. */
    fun needsAccess(context: Context, folder: File): Boolean {
        val path = runCatching { folder.canonicalPath }.getOrDefault(folder.absolutePath)
        val own = listOfNotNull(context.filesDir.parentFile, context.getExternalFilesDir(null)?.parentFile, context.externalCacheDir?.parentFile)
        return own.none { base -> runCatching { base.canonicalPath }.getOrNull()?.let { path == it || path.startsWith(it + File.separator) } == true }
    }

    private const val MAX_SCAN_ROWS = 100_000

}

/** Where the dialog stands. zh-CN: 对话框所处的阶段. */
private sealed interface ExportPhase {

    data object Choosing : ExportPhase

    class Drawing(val op: Op, val share: Boolean) : ExportPhase

    /** The image is beyond the limits; [paged] when it was drawn by pages already. zh-CN: 图片超出上限; [paged] 表示已经按分页绘制. */
    class Limit(val paged: Boolean, val maxScale: Double?, val share: Boolean) : ExportPhase

    class Failed(val message: String) : ExportPhase

    class Saved(val result: ToolResult) : ExportPhase

}

/**
 * The "Export as image" dialog of the viewer (roadmap P12.1): range, scale, headings, format and pages, then "Save" (the
 * output folder of the toolbox, `Documents/3-Tally Sheet` by default) or "Share" (through the toolbox FileProvider).
 * An image beyond the limits offers to draw by pages instead. With [unsaved] changes the image shows them, and the dialog
 * says that "Script code" reads the saved file (roadmap P12.5).
 * zh-CN: 查看器的 "导出为图片" 对话框 (路线图 P12.1): 范围, 缩放, 表头, 格式与分页, 然后 "保存" (工具箱的输出文件夹, 默认 `Documents/3-Tally Sheet`)
 * 或 "分享" (经工具箱的 FileProvider). 图片超出上限时提供改为分页绘制. 有未保存的改动 ([unsaved]) 时图片包含这些改动, 对话框说明 "脚本代码" 读取的是
 * 已保存的文件 (路线图 P12.5).
 */
@Composable
internal fun ExportImageDialog(
    document: ViewerDocument,
    frame: SheetFrame,
    kind: ExportKind,
    selection: CellRange?,
    displayName: String,
    input: ScriptInput,
    unsaved: Boolean = false,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    val resources = LocalResources.current
    val storage = rememberStorageAccess()
    // A workbook starts from the used range, the selection waiting in the range field. zh-CN: 工作簿默认已用范围, 选区预先填在范围输入框中.
    var settings by remember { mutableStateOf(ExportSettings(used = kind == ExportKind.FULL, range = ViewerExport.initialRange(frame, selection, kind))) }
    var phase by remember { mutableStateOf<ExportPhase>(ExportPhase.Choosing) }
    var progress by remember { mutableFloatStateOf(0f) }
    val folder = remember { ToolboxPreferences.outputFolder(context) }
    val needsAccess = !storage.granted && ViewerExport.needsAccess(context, folder)
    val problem = ViewerExport.problem(settings, kind, frame.limits)
    var code by remember { mutableStateOf<GeneratedScript?>(null) }
    val title = stringResource(R.string.viewer_export_image)

    // The script of the current choices (roadmap P12.4): `renderImage` on the file, saved where "Save" would save.
    // zh-CN: 当前选择对应的脚本 (路线图 P12.4): 对文件调用 `renderImage`, 保存位置与 "保存" 相同.
    fun script(): GeneratedScript = TallyScripts.export(
        tool = title,
        input = input,
        sheetIndex = frame.sheet.index,
        range = if (settings.used && kind == ExportKind.FULL) null else settings.range.trim(),
        scale = settings.scale,
        headings = settings.headings,
        output = TallyScripts.plannedImage(folder, displayName, settings.format, settings.pages),
        valuesOnly = kind == ExportKind.PAGED,
        texts = ResourceScriptTexts(resources),
    )

    DisposableEffect(Unit) {
        onDispose { (phase as? ExportPhase.Drawing)?.op?.cancel() }
    }

    fun start(share: Boolean, chosen: ExportSettings = settings) {
        val target = if (share) ToolboxFiles.shareFolder(context) else folder
        progress = 0f
        val op = ViewerExport.draw(document, frame.sheet.index, displayName, chosen, target, { progress = it }) { result ->
            val running = phase as? ExportPhase.Drawing
            if (running == null || running.share != share) return@draw
            result.onSuccess { done ->
                if (share) {
                    ToolboxFiles.share(context, done.files)
                    onDismiss()
                } else {
                    phase = ExportPhase.Saved(done)
                }
            }.onFailure { e ->
                if (share) target.deleteRecursively()
                phase = when {
                    e is XlsxFailure && e.code == XlsxErrorCodes.LIMIT_EXCEEDED -> ExportPhase.Limit(chosen.pages, e.maxScale, share)
                    e is XlsxFailure && e.code == XlsxErrorCodes.CANCELLED -> ExportPhase.Choosing
                    else -> ExportPhase.Failed((e as? XlsxFailure)?.let { it.detail ?: it.code } ?: e.toString())
                }
            }
        }
        phase = ExportPhase.Drawing(op, share)
    }

    val drawing = phase is ExportPhase.Drawing
    AlertDialog(
        onDismissRequest = { if (!drawing) onDismiss() },
        modifier = Modifier.testTag(ViewerExport.TAG),
        title = { Text(stringResource(R.string.viewer_export_image)) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                when (val current = phase) {
                    is ExportPhase.Saved -> SavedResult(current.result)
                    else -> {
                        ExportChoices(settings, kind, problem, enabled = !drawing) { settings = it }
                        if (unsaved) {
                            Text(
                                stringResource(R.string.viewer_export_unsaved),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.testTag("${ViewerExport.TAG}.unsaved"),
                            )
                        }
                        if (!needsAccess) {
                            Text(
                                stringResource(R.string.viewer_export_destination, folder.absolutePath),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        } else {
                            Text(stringResource(R.string.viewer_export_access, folder.absolutePath), style = MaterialTheme.typography.bodySmall)
                            TextButton(onClick = storage.request, modifier = Modifier.testTag("${ViewerExport.TAG}.grant")) { Text(stringResource(R.string.home_storage_grant)) }
                        }
                        if (current !is ExportPhase.Drawing) {
                            TextButton(onClick = { code = script() }, enabled = problem == null, modifier = Modifier.testTag("${ViewerExport.TAG}.code")) {
                                Text(stringResource(R.string.codegen_script_code))
                            }
                        }
                        when (current) {
                            is ExportPhase.Drawing -> {
                                Text(stringResource(R.string.viewer_export_drawing), style = MaterialTheme.typography.bodyMedium)
                                LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().testTag("${ViewerExport.TAG}.progress"))
                            }
                            is ExportPhase.Limit -> LimitNotice(current) {
                                val paged = settings.copy(pages = true)
                                settings = paged
                                start(current.share, paged)
                            }
                            is ExportPhase.Failed -> Text(
                                stringResource(R.string.viewer_export_failed, current.message),
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.testTag("${ViewerExport.TAG}.failed"),
                            )
                            else -> Unit
                        }
                    }
                }
            }
        },
        confirmButton = {
            when (val current = phase) {
                is ExportPhase.Saved -> TextButton(onClick = onDismiss, modifier = Modifier.testTag("${ViewerExport.TAG}.done")) { Text(stringResource(R.string.viewer_edit_done)) }
                is ExportPhase.Drawing -> TextButton(onClick = { current.op.cancel() }, modifier = Modifier.testTag("${ViewerExport.TAG}.stop")) { Text(stringResource(R.string.viewer_cancel)) }
                else -> TextButton(
                    onClick = { start(share = false) },
                    enabled = problem == null && !needsAccess,
                    modifier = Modifier.testTag("${ViewerExport.TAG}.save"),
                ) { Text(stringResource(R.string.viewer_export_save)) }
            }
        },
        dismissButton = {
            when (val current = phase) {
                is ExportPhase.Saved -> current.result.files.singleOrNull()?.let { file ->
                    TextButton(onClick = { ToolboxFiles.open(context, file) }, modifier = Modifier.testTag("${ViewerExport.TAG}.open")) { Text(stringResource(R.string.viewer_open)) }
                }
                is ExportPhase.Drawing -> Unit
                else -> Row {
                    TextButton(onClick = onDismiss, modifier = Modifier.testTag("${ViewerExport.TAG}.cancel")) { Text(stringResource(R.string.viewer_cancel)) }
                    TextButton(
                        onClick = { start(share = true) },
                        enabled = problem == null,
                        modifier = Modifier.testTag("${ViewerExport.TAG}.share"),
                    ) { Text(stringResource(R.string.toolbox_task_share)) }
                }
            }
        },
    )
    code?.let { ScriptCodeDialog(it) { code = null } }
}

@Composable
private fun ExportChoices(settings: ExportSettings, kind: ExportKind, problem: ViewerExport.RangeProblem?, enabled: Boolean, onChange: (ExportSettings) -> Unit) {
    val tag = ViewerExport.TAG
    Text(stringResource(R.string.wizard_render_range), style = MaterialTheme.typography.titleSmall)
    if (kind == ExportKind.FULL) {
        Choice(stringResource(R.string.viewer_export_used_range), settings.used, enabled, "$tag.used") { onChange(settings.copy(used = true)) }
        Choice(stringResource(R.string.viewer_export_selection), !settings.used, enabled, "$tag.selection") { onChange(settings.copy(used = false)) }
    } else {
        Text(stringResource(R.string.viewer_export_paged_note, ViewerExport.MAX_PAGED_ROWS), style = MaterialTheme.typography.bodySmall)
    }
    if (!settings.used || kind == ExportKind.PAGED) {
        val error = when (problem) {
            ViewerExport.RangeProblem.MISSING, ViewerExport.RangeProblem.INVALID -> stringResource(R.string.viewer_export_range_invalid)
            ViewerExport.RangeProblem.TOO_MANY_ROWS -> stringResource(R.string.viewer_export_range_rows, ViewerExport.MAX_PAGED_ROWS)
            null -> null
        }
        OutlinedTextField(
            value = settings.range,
            onValueChange = { onChange(settings.copy(range = it)) },
            enabled = enabled,
            singleLine = true,
            isError = error != null,
            label = { Text(stringResource(R.string.wizard_render_range)) },
            supportingText = error?.let { { Text(it) } },
            modifier = Modifier.fillMaxWidth().testTag("$tag.range"),
        )
    }
    Text(stringResource(R.string.wizard_render_scale), style = MaterialTheme.typography.titleSmall)
    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        WizardViewModel.RENDER_SCALES.forEachIndexed { index, scale ->
            FilterChip(
                selected = settings.scale == scale,
                onClick = { onChange(settings.copy(scale = scale)) },
                enabled = enabled,
                label = { Text(scaleLabel(scale)) },
                modifier = Modifier.testTag("$tag.scale.$index"),
            )
        }
    }
    Text(stringResource(R.string.wizard_render_format), style = MaterialTheme.typography.titleSmall)
    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        WizardViewModel.IMAGE_FORMATS.forEach { format ->
            FilterChip(
                selected = settings.format == format,
                onClick = { onChange(settings.copy(format = format)) },
                enabled = enabled,
                label = { Text(format.uppercase(Locale.ROOT)) },
                modifier = Modifier.testTag("$tag.format.$format"),
            )
        }
    }
    Check(stringResource(R.string.wizard_render_headings), settings.headings, enabled, "$tag.headings") { onChange(settings.copy(headings = it)) }
    Check(stringResource(R.string.wizard_render_pages), settings.pages, enabled, "$tag.pages") { onChange(settings.copy(pages = it)) }
}

@Composable
private fun Choice(label: String, selected: Boolean, enabled: Boolean, tag: String, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = selected, enabled = enabled, role = Role.RadioButton, onClick = onClick)
            .testTag(tag),
    ) {
        RadioButton(selected = selected, onClick = null, enabled = enabled)
        Text(label, modifier = Modifier.padding(start = 8.dp))
    }
}

@Composable
private fun Check(label: String, checked: Boolean, enabled: Boolean, tag: String, onChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(value = checked, enabled = enabled, role = Role.Checkbox, onValueChange = onChange)
            .testTag(tag),
    ) {
        Checkbox(checked = checked, onCheckedChange = null, enabled = enabled)
        Text(label, modifier = Modifier.padding(start = 8.dp))
    }
}

@Composable
private fun LimitNotice(limit: ExportPhase.Limit, onPages: () -> Unit) {
    val tag = ViewerExport.TAG
    if (!limit.paged) {
        Text(stringResource(R.string.viewer_export_limit), color = MaterialTheme.colorScheme.error, modifier = Modifier.testTag("$tag.limit"))
        TextButton(onClick = onPages, modifier = Modifier.testTag("$tag.to_pages")) { Text(stringResource(R.string.viewer_export_to_pages)) }
    } else {
        // A scale below the smallest choice cannot be chosen, so only a smaller range helps. zh-CN: 低于最小选项的缩放无法选择, 只能缩小范围.
        val text = limit.maxScale?.takeIf { it >= WizardViewModel.RENDER_SCALES.first() }?.let { stringResource(R.string.viewer_export_limit_pages_scale, scaleLabel(it)) }
            ?: stringResource(R.string.viewer_export_limit_pages)
        Text(text, color = MaterialTheme.colorScheme.error, modifier = Modifier.testTag("$tag.limit"))
    }
}

@Composable
private fun SavedResult(result: ToolResult) {
    val folder = result.folder
    val text = if (folder != null) {
        stringResource(R.string.viewer_export_saved_pages, result.files.size, folder.absolutePath)
    } else {
        stringResource(R.string.viewer_export_saved, result.files.single().absolutePath)
    }
    Text(text, modifier = Modifier.testTag("${ViewerExport.TAG}.saved"))
    // In the user's language (Q242 (a)). zh-CN: 以用户的语言显示 (Q242 (a)).
    if (result.warnings.isNotEmpty()) WarningNotes(result.warnings, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

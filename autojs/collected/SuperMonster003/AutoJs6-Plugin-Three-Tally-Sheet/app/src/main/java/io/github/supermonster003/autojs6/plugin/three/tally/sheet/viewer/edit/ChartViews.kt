package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.ChartScriptButton
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartSpec
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartStacking
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.DialogDefaults
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.TallyDialog
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.disabledIf
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerIcons
import kotlinx.coroutines.delay
import kotlinx.coroutines.suspendCancellableCoroutine
import org.autojs.plugin.xlsx.api.XlsxContract
import kotlin.coroutines.resume

/**
 * The open chart dialog (roadmap P8.6, D239): inserting on the 0-based [sheet] named [home] when [index] is null,
 * otherwise editing the chart at 1-based [index]. [flattened]: the chart combines plots or is 3-D, which a change
 * redraws as one 2-D chart.
 * zh-CN: 打开中的图表对话框 (路线图 P8.6, D239): [index] 为 null 时在名为 [home] 的 0 基工作表 [sheet] 上插入, 否则编辑 1 基序号 [index] 的图表.
 * [flattened]: 该图表为组合图或 3-D 图, 修改后会重画为单个 2-D 图表.
 */
internal class ChartDialogState(
    val sheet: Int,
    val home: String,
    val index: Int?,
    val initial: ChartForm,
    val limits: SheetLimits,
    val flattened: Boolean = false,
) {

    val editing: Boolean get() = index != null

    var form by mutableStateOf(initial)

    /** The less used fields are shown; editing starts with them shown, as they hold the anchor. zh-CN: 显示不常用的字段; 编辑时它们含锚点, 默认展开. */
    var more by mutableStateOf(index != null)

    /**
     * What the fields give: the spec to apply and preview (null when editing changed nothing, which previews the chart
     * as it is), or the problem that keeps them from giving one.
     * zh-CN: 字段给出的结果: 要应用并预览的规格 (编辑而未改动时为 null, 此时预览图表原样), 或使字段无法给出规格的问题.
     */
    fun draft(form: ChartForm = this.form): Draft {
        if (index == null) {
            val laid = ChartForms.layout(form, home, limits)
            val layout = laid.layout ?: return Draft(null, laid.problem)
            return Draft(ChartForms.insertSpec(form, layout, ChartForms.place(form, home, limits)), null)
        }
        val laid = if (form.range.isBlank()) null else ChartForms.layout(form, home, limits)
        val problem = laid?.problem ?: ChartForms.anchorProblem(form, limits)
        if (problem != null) return Draft(null, problem)
        return Draft(ChartForms.updateSpec(initial, form, laid?.layout), null)
    }

    class Draft(val spec: String?, val problem: ChartForms.Problem?)

}

/** The width of the key column, so the values line up. zh-CN: 键列的宽度, 使各值对齐. */
private val KEY_WIDTH = 96.dp

/** The preview waits this long after the last change. zh-CN: 预览在最后一次修改后等待的时长. */
private const val PREVIEW_DELAY_MS = 250L

/**
 * The insert / edit chart dialog (roadmap P8.6, D239): type, title, data range, series by columns or rows and whether
 * the first row / column holds names or categories, with the less used fields (legend, data labels, stacking, smooth
 * lines and, when editing, the top left cell and the size) folded under "More options"; a preview drawn by
 * `ChartRenderer` follows the fields.
 * zh-CN: 插入 / 编辑图表对话框 (路线图 P8.6, D239): 类型, 标题, 数据区域, 系列按列或按行, 以及首行 / 首列是否为名称或分类; 不常用的字段 (图例,
 * 数据标签, 堆叠, 平滑线, 以及编辑时的左上角单元格与尺寸) 折叠在 "更多选项" 下; 由 `ChartRenderer` 绘制的预览随字段更新.
 */
@Composable
internal fun ChartDialog(ui: EditUi, state: ChartDialogState) {
    val form = state.form
    val draft = remember(form) { state.draft(form) }
    var previewError by remember(state) { mutableStateOf<String?>(null) }
    TallyDialog(
        title = stringResource(if (state.editing) R.string.viewer_edit_chart_edit else R.string.viewer_edit_chart_insert),
        onDismissRequest = ui::closeChart,
        confirmText = stringResource(R.string.viewer_edit_ok),
        onConfirm = { ui.submitChart(state, draft.spec) },
        dismissText = stringResource(R.string.viewer_cancel),
        confirmEnabled = draft.problem == null && previewError == null,
        tag = TAG,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = DialogDefaults.contentPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ChartPreview(ui, state, draft) { previewError = it }
            if (state.flattened) {
                Text(stringResource(R.string.viewer_edit_chart_flattened), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Field(stringResource(R.string.viewer_edit_chart_type)) {
                Picker(
                    value = form.type,
                    options = ChartForms.TYPES,
                    label = { stringResource(typeLabel(it)) },
                    tag = "$TAG.type",
                ) { state.form = form.copy(type = it) }
            }
            Field(stringResource(R.string.viewer_edit_chart_title)) {
                OutlinedTextField(
                    value = form.title,
                    onValueChange = { state.form = form.copy(title = it) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    modifier = Modifier.fillMaxWidth().testTag("$TAG.title"),
                )
            }
            Field(stringResource(R.string.viewer_edit_chart_range)) {
                OutlinedTextField(
                    value = form.range,
                    onValueChange = { state.form = form.copy(range = it) },
                    singleLine = true,
                    placeholder = { if (state.editing) Text(stringResource(R.string.viewer_edit_chart_range_kept)) },
                    isError = draft.problem.isDataProblem(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii, imeAction = ImeAction.Next, autoCorrectEnabled = false),
                    modifier = Modifier.fillMaxWidth().testTag("$TAG.range"),
                )
            }
            val dataFields = !state.editing || form.range.isNotBlank()
            Field(stringResource(R.string.viewer_edit_chart_series)) {
                Column {
                    Radio(stringResource(R.string.viewer_edit_chart_by_columns), !form.byRows, dataFields) { state.form = form.copy(byRows = false) }
                    Radio(stringResource(R.string.viewer_edit_chart_by_rows), form.byRows, dataFields) { state.form = form.copy(byRows = true) }
                    Check(stringResource(firstRowLabel(form)), form.firstRow, dataFields, "$TAG.first_row") { state.form = form.copy(firstRow = it) }
                    Check(stringResource(firstColumnLabel(form)), form.firstColumn, dataFields, "$TAG.first_column") { state.form = form.copy(firstColumn = it) }
                }
            }
            draft.problem?.let { problem ->
                Text(stringResource(problemLabel(problem)), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error, modifier = Modifier.testTag("$TAG.problem"))
            }
            MoreToggle(state.more) { state.more = it }
            if (state.more) MoreFields(state, form, draft)
            // Roadmap P12.4 (tally-p12-ui): the script of the insertion. zh-CN: 路线图 P12.4 (tally-p12-ui): 插入图表的脚本.
            if (!state.editing) ChartScriptButton(ui.model.scriptInput(state.home), state.home, draft.spec)
        }
    }
}

@Composable
private fun MoreFields(state: ChartDialogState, form: ChartForm, draft: ChartDialogState.Draft) {
    Field(stringResource(R.string.viewer_edit_chart_legend)) {
        Picker(
            value = form.legend,
            options = ChartForms.LEGENDS,
            label = { stringResource(legendLabel(it)) },
            tag = "$TAG.legend",
        ) { state.form = form.copy(legend = it) }
    }
    if (form.stackable) {
        Field(stringResource(R.string.viewer_edit_chart_stacking)) {
            Picker(
                value = form.stacking,
                options = ChartStacking.entries,
                label = { stackingLabel(it) },
                tag = "$TAG.stacking",
            ) { state.form = form.copy(stacking = it) }
        }
    }
    Field("") {
        Column {
            Check(stringResource(R.string.viewer_edit_chart_data_labels), form.dataLabels, true, "$TAG.data_labels") { state.form = form.copy(dataLabels = it) }
            if (form.smoothable) Check(stringResource(R.string.viewer_edit_chart_smooth), form.smooth, true, "$TAG.smooth") { state.form = form.copy(smooth = it) }
        }
    }
    if (state.editing) {
        val sizeProblem = draft.problem == ChartForms.Problem.SIZE_INVALID
        Field(stringResource(R.string.viewer_edit_chart_from)) {
            OutlinedTextField(
                value = form.from,
                onValueChange = { state.form = form.copy(from = it) },
                singleLine = true,
                isError = draft.problem == ChartForms.Problem.FROM_INVALID,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii, imeAction = ImeAction.Next, autoCorrectEnabled = false),
                modifier = Modifier.fillMaxWidth().testTag("$TAG.from"),
            )
        }
        Field(stringResource(R.string.viewer_edit_chart_width)) {
            OutlinedTextField(
                value = form.width,
                onValueChange = { state.form = form.copy(width = it) },
                singleLine = true,
                isError = sizeProblem,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth().testTag("$TAG.width"),
            )
        }
        Field(stringResource(R.string.viewer_edit_chart_height)) {
            OutlinedTextField(
                value = form.height,
                onValueChange = { state.form = form.copy(height = it) },
                singleLine = true,
                isError = sizeProblem,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                modifier = Modifier.fillMaxWidth().testTag("$TAG.height"),
            )
        }
    }
}

/**
 * The preview: the spec of [draft] drawn on the document thread at the size of the box, a moment after the last
 * change; [onError] gets what keeps the engine from drawing it (null once it draws).
 * zh-CN: 预览: 在最后一次修改片刻之后, 在文档线程上按方框尺寸绘制 [draft] 的规格; [onError] 得到引擎无法绘制的原因 (能绘制时为 null).
 */
@Composable
private fun ChartPreview(ui: EditUi, state: ChartDialogState, draft: ChartDialogState.Draft, onError: (String?) -> Unit) {
    val form = state.form
    val width = form.width.trim().toDoubleOrNull()?.takeIf { state.editing && it in 1.0..ChartSpec.MAX_PIXELS } ?: ChartSpec.DEFAULT_WIDTH
    val height = form.height.trim().toDoubleOrNull()?.takeIf { state.editing && it in 1.0..ChartSpec.MAX_PIXELS } ?: ChartSpec.DEFAULT_HEIGHT
    val ratio = (width / height).toFloat().coerceIn(1f / 3f, 3f)
    var image by remember(state) { mutableStateOf<ImageBitmap?>(null) }
    var error by remember(state) { mutableStateOf<String?>(null) }
    val shape = RoundedCornerShape(8.dp)
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(ratio)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, shape)
            .background(Color.White, shape)
            .padding(1.dp)
            .testTag("$TAG.preview"),
        contentAlignment = Alignment.Center,
    ) {
        val pixels = with(LocalDensity.current) { maxWidth.roundToPx() to maxHeight.roundToPx() }
        val (w, h) = pixels
        val problem = draft.problem
        LaunchedEffect(draft.spec, problem, w, h) {
            if (problem != null || w <= 0 || h <= 0) return@LaunchedEffect
            delay(PREVIEW_DELAY_MS)
            val (bitmap, failure) = suspendCancellableCoroutine { continuation ->
                ui.chartPreview(state, draft.spec, w, h, (w / width).toFloat()) { b: Bitmap?, e: String? ->
                    if (continuation.isActive) continuation.resume(b to e)
                }
            }
            image = bitmap?.asImageBitmap()
            error = failure
            onError(failure)
        }
        val shown = image
        when {
            problem != null -> Unit
            error != null -> Text(
                stringResource(R.string.viewer_edit_chart_preview_failed, error.orEmpty()),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(16.dp).testTag("$TAG.preview_error"),
            )
            shown != null -> Image(shown, contentDescription = null, contentScale = ContentScale.Fit, modifier = Modifier.fillMaxSize().testTag("$TAG.preview_image"))
        }
    }
}

/** A key and its value, the values of all keys lined up. zh-CN: 一个键及其值, 各键的值对齐. */
@Composable
private fun Field(key: String, content: @Composable () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(
            key,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.width(KEY_WIDTH).padding(end = 8.dp),
        )
        Box(modifier = Modifier.weight(1f)) { content() }
    }
}

@Composable
private fun <T> Picker(value: T, options: List<T>, label: @Composable (T) -> String, tag: String, onPick: (T) -> Unit) {
    var open by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { open = true }, modifier = Modifier.testTag(tag)) {
            Text(label(value))
            Spacer(Modifier.width(4.dp))
            Icon(ViewerIcons.Down, contentDescription = null, modifier = Modifier.size(18.dp))
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            options.forEachIndexed { i, option ->
                DropdownMenuItem(
                    text = { Text(label(option)) },
                    onClick = {
                        open = false
                        onPick(option)
                    },
                    modifier = Modifier.testTag("$tag.$i"),
                )
            }
        }
    }
}

@Composable
private fun Radio(label: String, selected: Boolean, enabled: Boolean, onSelect: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 40.dp)
            .selectable(selected = selected, enabled = enabled, role = Role.RadioButton, onClick = onSelect),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = null, enabled = enabled)
        Spacer(Modifier.width(8.dp))
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.disabledIf(!enabled))
    }
}

@Composable
private fun Check(label: String, checked: Boolean, enabled: Boolean, tag: String, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 40.dp)
            .toggleable(value = checked, enabled = enabled, role = Role.Checkbox, onValueChange = onChange)
            .testTag(tag),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(checked = checked, onCheckedChange = null, enabled = enabled)
        Spacer(Modifier.width(8.dp))
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.disabledIf(!enabled))
    }
}

/** Folds the less used fields. zh-CN: 折叠不常用的字段. */
@Composable
private fun MoreToggle(open: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 40.dp)
            .clickable { onChange(!open) }
            .testTag("$TAG.more"),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(stringResource(R.string.viewer_more), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1f))
        Icon(if (open) ViewerIcons.Up else ViewerIcons.Down, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
    }
}

private fun ChartForms.Problem?.isDataProblem(): Boolean =
    this == ChartForms.Problem.RANGE_INVALID || this == ChartForms.Problem.NO_DATA || this == ChartForms.Problem.BUBBLE_PAIRS || this == ChartForms.Problem.TOO_MANY_SERIES

internal fun typeLabel(type: String): Int = when (type) {
    XlsxContract.CHART_TYPE_BAR -> R.string.viewer_edit_chart_type_bar
    XlsxContract.CHART_TYPE_LINE -> R.string.viewer_edit_chart_type_line
    XlsxContract.CHART_TYPE_AREA -> R.string.viewer_edit_chart_type_area
    XlsxContract.CHART_TYPE_PIE -> R.string.viewer_edit_chart_type_pie
    XlsxContract.CHART_TYPE_DOUGHNUT -> R.string.viewer_edit_chart_type_doughnut
    XlsxContract.CHART_TYPE_SCATTER -> R.string.viewer_edit_chart_type_scatter
    XlsxContract.CHART_TYPE_BUBBLE -> R.string.viewer_edit_chart_type_bubble
    XlsxContract.CHART_TYPE_RADAR -> R.string.viewer_edit_chart_type_radar
    else -> R.string.viewer_edit_chart_type_column
}

private fun legendLabel(legend: String?): Int = when (legend) {
    XlsxContract.CHART_LEGEND_TOP -> R.string.viewer_edit_chart_legend_top
    XlsxContract.CHART_LEGEND_BOTTOM -> R.string.viewer_edit_chart_legend_bottom
    XlsxContract.CHART_LEGEND_LEFT -> R.string.viewer_edit_chart_legend_left
    null -> R.string.viewer_edit_chart_legend_none
    else -> R.string.viewer_edit_chart_legend_right
}

@Composable
private fun stackingLabel(stacking: ChartStacking): String = when (stacking) {
    ChartStacking.NONE -> stringResource(R.string.viewer_edit_chart_stacking_none)
    ChartStacking.STACKED -> stringResource(R.string.viewer_edit_chart_stacking_stacked)
    ChartStacking.PERCENT -> stringResource(R.string.viewer_edit_chart_stacking_percent, 100)
}

/** By columns the first row holds the names, by rows the categories (x values of scatter and bubble). zh-CN: 按列时首行为名称, 按行时为分类 (scatter 与 bubble 为 x 值). */
private fun firstRowLabel(form: ChartForm): Int = when {
    !form.byRows -> R.string.viewer_edit_chart_first_row_names
    form.xy -> R.string.viewer_edit_chart_first_row_x
    else -> R.string.viewer_edit_chart_first_row_categories
}

private fun firstColumnLabel(form: ChartForm): Int = when {
    form.byRows -> R.string.viewer_edit_chart_first_column_names
    form.xy -> R.string.viewer_edit_chart_first_column_x
    else -> R.string.viewer_edit_chart_first_column_categories
}

private fun problemLabel(problem: ChartForms.Problem): Int = when (problem) {
    ChartForms.Problem.RANGE_INVALID -> R.string.viewer_edit_chart_problem_range
    ChartForms.Problem.NO_DATA -> R.string.viewer_edit_chart_problem_no_data
    ChartForms.Problem.BUBBLE_PAIRS -> R.string.viewer_edit_chart_problem_bubble
    ChartForms.Problem.TOO_MANY_SERIES -> R.string.viewer_edit_chart_problem_series
    ChartForms.Problem.FROM_INVALID -> R.string.viewer_edit_chart_problem_from
    ChartForms.Problem.SIZE_INVALID -> R.string.viewer_edit_chart_problem_size
}

/** The test tag of the chart dialog. zh-CN: 图表对话框的测试标签. */
internal const val CHART_DIALOG_TAG = "tally.chart"

private const val TAG = CHART_DIALOG_TAG

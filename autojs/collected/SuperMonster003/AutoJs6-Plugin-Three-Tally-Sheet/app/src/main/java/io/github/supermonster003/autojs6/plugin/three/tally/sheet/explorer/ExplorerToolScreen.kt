package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.Gb18030Hint
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings.WarningNotes
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerIcons
import org.autojs.plugin.xlsx.api.XlsxContract
import java.util.Locale

/**
 * The screen of a file manager tool (roadmap P3.5): the selected files (a password field for an encrypted one), the
 * options of the tool, the progress with a cancel button, and the results with their paths. [onOpen] opens a result in
 * the viewer: the result itself when this plugin can read it, else its copy (appendix D Q70 (b)); a folder of
 * sheets is opened from the file manager.
 * zh-CN: 文件管理器工具的界面 (路线图 P3.5): 选中的文件 (加密文件带密码输入框), 工具的选项, 带取消按钮的进度, 以及结果与其路径. [onOpen]
 * 在查看器中打开结果: 本插件能读取时打开结果本身, 否则打开其副本 (附录 D Q70 (b)); sheet 文件夹从文件管理器打开.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ExplorerToolScreen(model: ExplorerToolViewModel, onOpen: (ResultView) -> Unit, onClose: () -> Unit) {
    val tool = model.tool
    // StandaloneActivity exposes the tags as resource IDs, so the host's end to end test finds them through UiAutomation.
    // zh-CN: StandaloneActivity 把标签作为资源 ID 暴露, 宿主的端到端测试经 UiAutomation 找到它们.
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (tool != null) stringResource(labelOf(tool)) else stringResource(R.string.app_name), maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    IconButton(onClick = onClose) { Icon(ViewerIcons.Close, contentDescription = stringResource(R.string.explorer_close)) }
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            when (val phase = model.phase) {
                ExplorerToolViewModel.Phase.Inspecting -> Busy(stringResource(R.string.explorer_reading))
                ExplorerToolViewModel.Phase.Ready -> Ready(model)
                ExplorerToolViewModel.Phase.Running -> Running(model)
                is ExplorerToolViewModel.Phase.Done -> Done(phase, onOpen, onClose)
                is ExplorerToolViewModel.Phase.Failed -> Failed(phase, model::retry, onClose)
            }
        }
    }
}

@StringRes
internal fun labelOf(tool: ExplorerTool): Int = when (tool) {
    ExplorerTool.TO_XLSX -> R.string.explorer_action_to_xlsx
    ExplorerTool.TO_ODS -> R.string.explorer_action_to_ods
    ExplorerTool.TO_CSV -> R.string.explorer_action_to_csv
    ExplorerTool.TO_IMAGE -> R.string.explorer_action_to_image
    ExplorerTool.MERGE -> R.string.explorer_action_merge
    ExplorerTool.SPLIT_SHEETS -> R.string.explorer_action_split_sheets
    ExplorerTool.CSV_RECODE -> R.string.explorer_action_csv_recode
}

@Composable
private fun Busy(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 3.dp)
        Spacer(Modifier.width(12.dp))
        Text(text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.testTag(TAG_BUSY))
    }
}

@Composable
private fun SectionTitle(@StringRes text: Int) {
    Text(stringResource(text), style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
}

@Composable
private fun Ready(model: ExplorerToolViewModel) {
    val tool = model.tool ?: return
    SectionTitle(R.string.explorer_files)
    model.inputs.forEach { input -> InputRow(model, input) }
    model.parentPath?.let { Text(stringResource(R.string.explorer_folder, it), style = MaterialTheme.typography.bodySmall) }
    Text(stringResource(R.string.explorer_output_note), style = MaterialTheme.typography.bodySmall)
    HorizontalDivider()
    SectionTitle(R.string.explorer_options)
    when (tool) {
        ExplorerTool.TO_XLSX, ExplorerTool.TO_ODS -> if (model.inputs.first().text) SourceEncoding(model)
        ExplorerTool.TO_IMAGE -> {
            val first = model.inputs.first()
            if (first.text) SourceEncoding(model) else SheetChoice(model, first)
            Text(stringResource(R.string.explorer_image_note), style = MaterialTheme.typography.bodySmall)
        }
        ExplorerTool.TO_CSV -> {
            val first = model.inputs.first()
            if (first.text) SourceEncoding(model) else SheetChoice(model, first)
            TargetEncoding(model)
        }
        ExplorerTool.CSV_RECODE -> {
            SourceEncoding(model)
            TargetEncoding(model)
        }
        ExplorerTool.MERGE -> MergeOptions(model)
        ExplorerTool.SPLIT_SHEETS -> {
            val sheets = model.inputs.first().sheets.size
            if (sheets > 0) Text(stringResource(R.string.explorer_split_summary, sheets))
        }
    }
    Button(onClick = model::run, enabled = model.canStart, modifier = Modifier.fillMaxWidth().testTag(TAG_START)) {
        Text(stringResource(R.string.explorer_start))
    }
}

@Composable
private fun InputRow(model: ExplorerToolViewModel, input: ExplorerToolViewModel.Input) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        val format = input.format?.uppercase(Locale.ROOT)
        Text(
            if (format != null) "${input.target.displayName}  ($format)" else input.target.displayName,
            style = MaterialTheme.typography.bodyLarge,
        )
        val error = input.error
        when {
            error != null -> FailureText(error)
            input.locked -> PasswordField(input, onUnlock = { model.unlock(input, it) })
            input.encrypted && input.password != null -> Text(stringResource(R.string.explorer_unlocked), style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun PasswordField(input: ExplorerToolViewModel.Input, onUnlock: (String) -> Unit) {
    var password by rememberSaveable(input.target.uri.toString()) { mutableStateOf("") }
    Text(stringResource(R.string.explorer_locked), style = MaterialTheme.typography.bodySmall)
    Row(verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(stringResource(R.string.explorer_password)) },
            singleLine = true,
            isError = input.wrongPassword,
            supportingText = if (input.wrongPassword) {
                { Text(stringResource(R.string.explorer_wrong_password)) }
            } else {
                null
            },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            enabled = !input.unlocking,
            modifier = Modifier.weight(1f),
        )
        Spacer(Modifier.width(8.dp))
        TextButton(onClick = { onUnlock(password) }, enabled = !input.unlocking && password.isNotEmpty()) {
            Text(stringResource(R.string.explorer_unlock))
        }
    }
}

@Composable
private fun SheetChoice(model: ExplorerToolViewModel, input: ExplorerToolViewModel.Input) {
    if (input.sheets.isEmpty()) return
    Choice(
        label = stringResource(R.string.explorer_sheet),
        value = model.sheet.toString(),
        options = input.sheets.map { sheet ->
            sheet.index.toString() to if (sheet.hidden) stringResource(R.string.explorer_sheet_hidden, sheet.name) else sheet.name
        },
        onSelect = { model.sheet = it.toInt() },
    )
}

@Composable
private fun SourceEncoding(model: ExplorerToolViewModel) {
    val detected = model.inputs.first().detectedEncoding.orEmpty()
    val auto = stringResource(R.string.explorer_encoding_auto, detected)
    Choice(
        label = stringResource(R.string.explorer_source_encoding),
        value = model.sourceEncoding ?: AUTO,
        options = listOf(AUTO to auto) + model.encodings().map { it to it },
        onSelect = { model.sourceEncoding = it.takeIf { name -> name != AUTO } },
    )
}

@Composable
private fun TargetEncoding(model: ExplorerToolViewModel) {
    Choice(
        label = stringResource(R.string.explorer_target_encoding),
        value = model.targetEncoding,
        options = model.encodings().map { it to it },
        onSelect = model::selectTargetEncoding,
    )
    Gb18030Hint(model.targetEncoding)
    if (model.bomOffered) Check(stringResource(R.string.explorer_bom), model.bom) { model.bom = it }
}

@Composable
private fun MergeOptions(model: ExplorerToolViewModel) {
    Text(stringResource(R.string.explorer_merge_mode), style = MaterialTheme.typography.labelLarge)
    Radio(stringResource(R.string.explorer_merge_mode_sheets), model.mergeMode == XlsxContract.MERGE_MODE_SHEETS) {
        model.selectMergeMode(XlsxContract.MERGE_MODE_SHEETS)
    }
    Radio(stringResource(R.string.explorer_merge_mode_rows), model.mergeMode == XlsxContract.MERGE_MODE_ROWS) {
        model.selectMergeMode(XlsxContract.MERGE_MODE_ROWS)
    }
    if (model.mergeMode == XlsxContract.MERGE_MODE_ROWS) {
        Check(stringResource(R.string.explorer_merge_header), model.mergeHeader) { model.mergeHeader = it }
    }
    Choice(
        label = stringResource(R.string.explorer_format),
        value = model.mergeFormat,
        options = model.mergeFormats.map { it to it.uppercase(Locale.ROOT) },
        onSelect = { model.mergeFormat = it },
    )
    if (!model.mergePasswordOffered) return
    Text(stringResource(R.string.explorer_output_password), style = MaterialTheme.typography.labelLarge)
    if (model.inputs.any { it.encrypted }) {
        Radio(stringResource(R.string.explorer_password_keep), model.passwordMode == ExplorerToolViewModel.PasswordMode.KEEP) {
            model.passwordMode = ExplorerToolViewModel.PasswordMode.KEEP
        }
    }
    Radio(stringResource(R.string.explorer_password_none), model.passwordMode == ExplorerToolViewModel.PasswordMode.NONE) {
        model.passwordMode = ExplorerToolViewModel.PasswordMode.NONE
    }
    Radio(stringResource(R.string.explorer_password_set), model.passwordMode == ExplorerToolViewModel.PasswordMode.SET) {
        model.passwordMode = ExplorerToolViewModel.PasswordMode.SET
    }
    if (model.passwordMode == ExplorerToolViewModel.PasswordMode.SET) {
        OutlinedTextField(
            value = model.newPassword,
            onValueChange = { model.newPassword = it },
            label = { Text(stringResource(R.string.explorer_new_password)) },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun Running(model: ExplorerToolViewModel) {
    Text(stringResource(if (model.cancelling) R.string.explorer_cancelling else R.string.explorer_running), style = MaterialTheme.typography.bodyLarge)
    val progress = model.progress
    if (progress >= 0f) {
        LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
    } else {
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
    }
    OutlinedButton(onClick = model::cancel, enabled = !model.cancelling, modifier = Modifier.fillMaxWidth().testTag(TAG_CANCEL)) {
        Text(stringResource(R.string.explorer_cancel))
    }
}

@Composable
private fun Done(phase: ExplorerToolViewModel.Phase.Done, onOpen: (ResultView) -> Unit, onClose: () -> Unit) {
    val outcome = phase.outcome
    Text(stringResource(R.string.explorer_done), style = MaterialTheme.typography.titleMedium, modifier = Modifier.testTag(TAG_DONE))
    val folder = outcome.folder
    val views = outcome.published.map(phase::viewOf)
    if (folder != null) {
        Text(stringResource(R.string.explorer_done_folder, folder.name, outcome.files))
        Result(folder, view = null, onOpen)
    } else {
        Text(stringResource(R.string.explorer_done_files, outcome.files))
        outcome.published.forEachIndexed { index, result -> Result(result, views[index], onOpen) }
    }
    if (views.any { it?.copy == true }) {
        Text(stringResource(R.string.explorer_open_copy_hint), style = MaterialTheme.typography.bodySmall, modifier = Modifier.testTag(TAG_COPY_HINT))
    }
    if (folder != null || views.any { it == null }) {
        Text(stringResource(R.string.explorer_open_hint), style = MaterialTheme.typography.bodySmall)
    }
    if (outcome.warnings.isNotEmpty()) Warnings(outcome.warnings)
    Button(onClick = onClose, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.explorer_close)) }
}

@Composable
private fun Result(result: Published, view: ResultView?, onOpen: (ResultView) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(result.name, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.testTag(TAG_RESULT))
            if (result.path != result.name) Text(result.path, style = MaterialTheme.typography.bodySmall)
        }
        if (view != null) TextButton(onClick = { onOpen(view) }, modifier = Modifier.testTag(TAG_OPEN)) { Text(stringResource(R.string.explorer_open)) }
    }
}

@Composable
private fun Warnings(warnings: List<String>) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    Text(
        stringResource(R.string.explorer_warnings, warnings.size),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .padding(vertical = 4.dp)
            .testTag(TAG_WARNINGS),
    )
    // In the user's language (Q242 (a)); scripts still get the engine's English. zh-CN: 以用户的语言显示 (Q242 (a)); 脚本得到的仍是引擎的英文.
    if (expanded) WarningNotes(warnings)
}

@Composable
private fun Failed(phase: ExplorerToolViewModel.Phase.Failed, onRetry: () -> Unit, onClose: () -> Unit) {
    Text(stringResource(R.string.explorer_failed), style = MaterialTheme.typography.titleMedium, modifier = Modifier.testTag(TAG_FAILED))
    FailureText(phase.failure)
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        if (phase.canRetry) {
            OutlinedButton(onClick = onRetry, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.explorer_back)) }
        }
        Button(onClick = onClose, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.explorer_close)) }
    }
}

@Composable
private fun FailureText(failure: ToolFailure) {
    Text(stringResource(failure.message, *failure.args.toTypedArray()), color = MaterialTheme.colorScheme.error, modifier = Modifier.testTag(TAG_ERROR))
    failure.details?.let { Text(stringResource(R.string.explorer_error_detail, it), style = MaterialTheme.typography.bodySmall) }
}

@Composable
private fun Choice(label: String, value: String, options: List<Pair<String, String>>, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Box {
            OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
                Text(options.firstOrNull { it.first == value }?.second ?: value, modifier = Modifier.weight(1f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                Icon(ViewerIcons.Down, contentDescription = null)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                options.forEach { (key, text) ->
                    DropdownMenuItem(text = { Text(text) }, onClick = {
                        expanded = false
                        onSelect(key)
                    })
                }
            }
        }
    }
}

@Composable
private fun Radio(text: String, selected: Boolean, onSelect: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = selected, onClick = onSelect, role = Role.RadioButton),
    ) {
        RadioButton(selected = selected, onClick = null)
        Spacer(Modifier.width(8.dp))
        Text(text)
    }
}

@Composable
private fun Check(text: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(value = checked, onValueChange = onChange, role = Role.Checkbox),
    ) {
        Checkbox(checked = checked, onCheckedChange = null)
        Spacer(Modifier.width(8.dp))
        Text(text)
    }
}

private const val AUTO = ""

/** Test tags of the screen (resource IDs for UiAutomation). zh-CN: 界面的测试标签 (供 UiAutomation 使用的资源 ID). */
internal const val TAG_BUSY = "explorer-busy"
internal const val TAG_START = "explorer-start"
internal const val TAG_CANCEL = "explorer-cancel"
internal const val TAG_DONE = "explorer-done"
internal const val TAG_WARNINGS = "explorer-warnings"
internal const val TAG_RESULT = "explorer-result"
internal const val TAG_OPEN = "explorer-open"
internal const val TAG_COPY_HINT = "explorer-copy-hint"
internal const val TAG_FAILED = "explorer-failed"
internal const val TAG_ERROR = "explorer-error"

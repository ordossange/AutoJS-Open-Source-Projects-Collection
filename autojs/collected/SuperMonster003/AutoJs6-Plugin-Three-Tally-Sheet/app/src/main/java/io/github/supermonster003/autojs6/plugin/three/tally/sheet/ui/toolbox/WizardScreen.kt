package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.GeneratedScript
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.ResourceScriptTexts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.ScriptCodeDialog
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.TallyScripts
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.Choice
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.ChoiceDialog
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.MultiChoiceDialog
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.SectionHeader
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.SettingsRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.SwitchRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.TallyDialog
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.TallyScreen
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.files.BrowseMode
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.files.FileBrowser
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.settings.encodingNote
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings.WarningNotes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.util.Locale
import kotlin.math.roundToInt

/**
 * One toolbox wizard (roadmap P4.2): the inputs (the plugin's file browser or the system picker; merge keeps several in
 * order), the options of the tool, the output folder and the start; once started the screen follows the task, which
 * continues in [ToolTaskService] when the screen is left, and ends with opening or sharing the result.
 * zh-CN: 一个工具箱向导 (路线图 P4.2): 输入 (插件文件浏览器或系统选择器; 合并按顺序保留多个), 工具选项, 输出目录与开始; 开始后界面跟随任务,
 * 离开界面时任务在 [ToolTaskService] 中继续, 最后可打开或分享结果.
 */
@Composable
internal fun WizardScreen(model: WizardViewModel, onBack: () -> Unit) {
    val context = LocalContext.current
    val resources = LocalResources.current
    val kind = model.kind
    val storage = rememberStorageAccess()
    var browsing by rememberSaveable { mutableStateOf<String?>(null) }
    var dialog by rememberSaveable { mutableStateOf<String?>(null) }
    var restricted by remember { mutableStateOf(backgroundRestricted(context)) }
    LifecycleResumeEffect(Unit) {
        restricted = backgroundRestricted(context)
        onPauseOrDispose { }
    }
    val pickOne = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri -> if (uri != null) model.addUris(listOf(uri)) }
    val pickMany = rememberLauncherForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { uris -> model.addUris(uris) }
    val pickData = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri -> if (uri != null) model.setDataUri(uri) }
    val askNotifications = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { model.start() }
    val start: () -> Unit = {
        if (NotificationAccess.shouldAsk(context)) {
            NotificationAccess.markAsked(context)
            runCatching { askNotifications.launch(NotificationAccess.PERMISSION) }.onFailure { model.start() }
        } else {
            model.start()
        }
    }

    when (browsing) {
        BROWSE_INPUT -> {
            FileBrowser(
                mode = if (kind.multiple) BrowseMode.SHEETS else BrowseMode.SHEET,
                title = stringResource(if (kind.multiple) R.string.wizard_add_files else R.string.wizard_choose_file),
                onDismiss = { browsing = null },
                onPick = { files ->
                    browsing = null
                    model.addFiles(files)
                },
                start = model.inputs.lastOrNull()?.source?.let(::localFile)?.parentFile,
                onSystemPicker = {
                    browsing = null
                    runCatching { if (kind.multiple) pickMany.launch(ToolboxFiles.PICKER_TYPES) else pickOne.launch(ToolboxFiles.PICKER_TYPES) }
                },
                onRequestAccess = storage.request,
                accessGeneration = storage.generation,
            )
            return
        }
        BROWSE_DATA -> {
            FileBrowser(
                mode = BrowseMode.DATA,
                title = stringResource(R.string.wizard_choose_data),
                onDismiss = { browsing = null },
                onPick = { files ->
                    browsing = null
                    files.firstOrNull()?.let(model::setDataFile)
                },
                start = (model.fillData?.source ?: model.inputs.firstOrNull()?.source)?.let(::localFile)?.parentFile,
                onSystemPicker = {
                    browsing = null
                    runCatching { pickData.launch(ToolboxFiles.DATA_PICKER_TYPES) }
                },
                onRequestAccess = storage.request,
                accessGeneration = storage.generation,
            )
            return
        }
        BROWSE_FOLDER -> {
            FileBrowser(
                mode = BrowseMode.FOLDER,
                title = stringResource(R.string.wizard_output_folder),
                onDismiss = { browsing = null },
                onPick = { folders ->
                    browsing = null
                    folders.firstOrNull()?.let { model.folder = it }
                },
                start = model.folder,
                onRequestAccess = storage.request,
                accessGeneration = storage.generation,
            )
            return
        }
    }

    val task = model.task
    var code by remember { mutableStateOf<GeneratedScript?>(null) }
    val title = stringResource(kind.title)
    TallyScreen(
        title = title,
        onBack = onBack,
        bottomBar = {
            if (task == null) {
                StartBar(model, onStart = start) {
                    // The planned output: the names the run would take if it started now (roadmap P12.4).
                    // zh-CN: 计划的输出: 若现在开始, 执行将使用的名称 (路线图 P12.4).
                    val sources = model.sources()
                    val options = model.options()
                    code = TallyScripts.wizard(title, sources, options, TallyScripts.plannedOutput(sources, options, model.folder), ResourceScriptTexts(resources))
                }
            }
        },
    ) { padding ->
        if (task != null) {
            TaskView(
                task = task,
                modifier = Modifier.padding(padding),
                onAgain = model::edit,
                onRetry = {
                    model.edit()
                    start()
                },
                onFinish = onBack,
            )
            return@TallyScreen
        }
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).testTag("tally.wizard")) {
            if (restricted) {
                item(key = "restricted") {
                    NoticeCard(
                        text = stringResource(R.string.wizard_background_restricted),
                        action = stringResource(R.string.wizard_background_restricted_open),
                        onAction = { openAppDetails(context) },
                        tag = "tally.wizard.restricted",
                    )
                }
            }
            if (!storage.granted) {
                item(key = "storage") {
                    NoticeCard(
                        text = stringResource(R.string.wizard_storage_denied),
                        action = stringResource(R.string.home_storage_grant),
                        onAction = storage.request,
                        tag = "tally.wizard.storage",
                    )
                }
            }
            item(key = "summary") {
                Text(
                    text = stringResource(kind.summary),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                )
            }
            item(key = "inputs-header") {
                SectionHeader(
                    stringResource(
                        when {
                            kind.multiple -> R.string.wizard_inputs_ordered
                            kind == ToolKind.FILL -> R.string.wizard_template
                            else -> R.string.wizard_input
                        },
                    ),
                )
            }
            if (model.inputs.isEmpty()) {
                item(key = "inputs-empty") {
                    Text(
                        text = stringResource(if (kind.textOnly) R.string.wizard_input_empty_text else R.string.wizard_input_empty),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp).testTag("tally.wizard.empty"),
                    )
                }
            }
            itemsIndexed(model.inputs, key = { _, input -> "input-${input.key}" }) { index, input ->
                InputRow(
                    input = input,
                    index = index,
                    count = model.inputs.size,
                    multiple = kind.multiple,
                    textOnly = kind.textOnly,
                    workbookOnly = kind.workbookOnly,
                    onUnlock = { dialog = "$DIALOG_UNLOCK${input.key}" },
                    onMove = { by -> model.move(input, by) },
                    onRemove = { model.remove(input) },
                )
            }
            item(key = "add") {
                SettingsRow(
                    title = stringResource(
                        when {
                            kind.multiple -> R.string.wizard_add_files
                            model.inputs.isEmpty() -> R.string.wizard_choose_file
                            else -> R.string.wizard_change_file
                        },
                    ),
                    icon = R.drawable.ic_add_24,
                    showChevron = false,
                    onClick = { browsing = BROWSE_INPUT },
                    enabled = !kind.multiple || model.inputs.size < XlsxContract.MAX_MERGE_INPUTS,
                    modifier = Modifier.testTag("tally.wizard.add"),
                )
            }
            if (kind == ToolKind.FILL) {
                item(key = "data-header") { SectionHeader(stringResource(R.string.wizard_data)) }
                item(key = "data") { DataRow(model.fillData, onRemove = model::removeData) }
                item(key = "data-choose") {
                    SettingsRow(
                        title = stringResource(if (model.fillData == null) R.string.wizard_choose_data else R.string.wizard_change_data),
                        icon = R.drawable.ic_add_24,
                        showChevron = false,
                        onClick = { browsing = BROWSE_DATA },
                        modifier = Modifier.testTag("tally.wizard.data.choose"),
                    )
                }
            }
            item(key = "options-header") { SectionHeader(stringResource(R.string.wizard_options)) }
            item(key = "options") {
                Column {
                    when (kind) {
                        ToolKind.CONVERT -> ConvertOptions(model) { dialog = it }
                        ToolKind.MERGE -> MergeOptions(model) { dialog = it }
                        ToolKind.SPLIT -> SplitOptions(model) { dialog = it }
                        ToolKind.RECODE -> RecodeOptions(model) { dialog = it }
                        ToolKind.DEDUPE -> DedupeOptions(model) { dialog = it }
                        ToolKind.FILL -> FillOptions(model) { dialog = it }
                        ToolKind.RENDER -> RenderOptions(model) { dialog = it }
                    }
                }
            }
            item(key = "output-header") { SectionHeader(stringResource(R.string.wizard_output)) }
            item(key = "folder") {
                SettingsRow(
                    title = stringResource(R.string.wizard_output_folder),
                    summary = model.folder.absolutePath,
                    icon = R.drawable.ic_folder_24,
                    onClick = { browsing = BROWSE_FOLDER },
                    modifier = Modifier.testTag("tally.wizard.folder"),
                )
            }
            item(key = "naming") {
                Text(
                    text = stringResource(
                        when (kind) {
                            ToolKind.SPLIT -> R.string.wizard_output_naming_split
                            ToolKind.RENDER -> R.string.wizard_output_naming_render
                            else -> R.string.wizard_output_naming
                        },
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                )
            }
            item(key = "end") { Spacer(Modifier.height(24.dp)) }
        }
    }

    WizardDialogs(model, dialog) { dialog = null }
    code?.let { ScriptCodeDialog(it) { code = null } }
}

@Composable
private fun StartBar(model: WizardViewModel, onStart: () -> Unit, onCode: () -> Unit) {
    val blocker = model.blocker
    Surface(tonalElevation = 3.dp) {
        Column(
            modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (blocker != null) {
                Text(
                    text = stringResource(blockerText(blocker)),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.testTag("tally.wizard.blocker"),
                )
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                // "Script code" (roadmap P12.4, D254): the call the run makes. zh-CN: "脚本代码" (路线图 P12.4, D254): 本次执行对应的调用.
                OutlinedButton(onClick = onCode, enabled = blocker == null, modifier = Modifier.testTag("tally.wizard.code")) {
                    Text(stringResource(R.string.codegen_script_code))
                }
                Button(onClick = onStart, enabled = blocker == null, modifier = Modifier.weight(1f).testTag("tally.wizard.start")) {
                    Text(stringResource(R.string.wizard_start))
                }
            }
        }
    }
}

private fun blockerText(blocker: WizardViewModel.Blocker): Int = when (blocker) {
    WizardViewModel.Blocker.NO_INPUT -> R.string.wizard_blocker_no_input
    WizardViewModel.Blocker.READING -> R.string.wizard_blocker_reading
    WizardViewModel.Blocker.UNREADABLE -> R.string.wizard_blocker_unreadable
    WizardViewModel.Blocker.LOCKED -> R.string.wizard_blocker_locked
    WizardViewModel.Blocker.MERGE_COUNT -> R.string.wizard_blocker_merge_count
    WizardViewModel.Blocker.NOT_TEXT -> R.string.wizard_blocker_not_text
    WizardViewModel.Blocker.SPLIT_ROWS -> R.string.wizard_blocker_split_rows
    WizardViewModel.Blocker.PASSWORD -> R.string.wizard_blocker_password
    WizardViewModel.Blocker.NOT_WORKBOOK -> R.string.wizard_blocker_not_workbook
    WizardViewModel.Blocker.NO_DATA -> R.string.wizard_blocker_no_data
    WizardViewModel.Blocker.DATA_READING -> R.string.wizard_blocker_data_reading
    WizardViewModel.Blocker.DATA_INVALID -> R.string.wizard_blocker_data_invalid
    WizardViewModel.Blocker.RANGE -> R.string.wizard_blocker_range
}

@Composable
private fun NoticeCard(text: String, action: String, onAction: () -> Unit, tag: String) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).fillMaxWidth().testTag(tag),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(text, style = MaterialTheme.typography.bodyMedium)
            OutlinedButton(onClick = onAction, modifier = Modifier.testTag("$tag.open")) { Text(action) }
        }
    }
}

@Composable
private fun InputRow(
    input: WizardInput,
    index: Int,
    count: Int,
    multiple: Boolean,
    textOnly: Boolean,
    workbookOnly: Boolean,
    onUnlock: () -> Unit,
    onMove: (Int) -> Unit,
    onRemove: () -> Unit,
) {
    val info = input.info
    val failure = input.failure
    val notText = textOnly && info != null && !info.text
    val notWorkbook = workbookOnly && info != null && info.text
    val summary = when {
        failure != null -> stringResource(failure.message)
        info == null -> stringResource(R.string.wizard_input_reading)
        info.locked -> stringResource(R.string.wizard_input_locked)
        notText -> stringResource(R.string.wizard_input_not_text)
        notWorkbook -> stringResource(R.string.wizard_input_not_workbook)
        else -> describe(info)
    }
    val warn = failure != null || info?.locked == true || notText || notWorkbook
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (info?.locked == true) Modifier.clickable(role = Role.Button, onClick = onUnlock) else Modifier)
            .padding(start = 24.dp, end = 8.dp, top = 8.dp, bottom = 8.dp)
            .testTag("tally.wizard.input.$index"),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painterResource(if (warn) R.drawable.ic_warning_24 else R.drawable.ic_table_24),
            contentDescription = null,
            tint = if (warn) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(24.dp),
        )
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(input.name, style = MaterialTheme.typography.bodyLarge, maxLines = 1, overflow = TextOverflow.MiddleEllipsis)
            Text(
                text = summary,
                style = MaterialTheme.typography.bodySmall,
                color = if (warn) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.testTag("tally.wizard.input.$index.summary"),
            )
            failure?.details?.let { details ->
                Text(details, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
        if (info?.locked == true) {
            TextButton(onClick = onUnlock, modifier = Modifier.testTag("tally.wizard.input.$index.unlock")) { Text(stringResource(R.string.wizard_input_unlock)) }
        }
        if (multiple) {
            IconButton(onClick = { onMove(-1) }, enabled = index > 0, modifier = Modifier.testTag("tally.wizard.input.$index.up")) {
                Icon(painterResource(R.drawable.ic_arrow_upward_24), contentDescription = stringResource(R.string.wizard_input_up, input.name))
            }
            IconButton(onClick = { onMove(1) }, enabled = index < count - 1, modifier = Modifier.testTag("tally.wizard.input.$index.down")) {
                Icon(painterResource(R.drawable.ic_arrow_downward_24), contentDescription = stringResource(R.string.wizard_input_down, input.name))
            }
        }
        IconButton(onClick = onRemove, modifier = Modifier.testTag("tally.wizard.input.$index.remove")) {
            Icon(painterResource(R.drawable.ic_close_24), contentDescription = stringResource(R.string.wizard_input_remove, input.name))
        }
    }
}

/**
 * `XLSX, 3 sheets` or `CSV, UTF-8, comma`; the count reads as how many sheets, not which one (Q260 (a)).
 * zh-CN: `XLSX, 3 个工作表` 或 `CSV, UTF-8, 逗号`; 数字读作工作表的个数, 而不是第几张 (Q260 (a)).
 */
@Composable
private fun describe(info: InputInfo): String {
    val format = formatLabel(info.format)
    val csv = info.csv
    return if (csv != null) {
        stringResource(R.string.wizard_input_text, format, encodingLabel(csv), delimiterLabel(csv.delimiter))
    } else {
        pluralStringResource(R.plurals.wizard_input_sheets, info.sheets.size, format, info.sheets.size)
    }
}

@Composable
private fun encodingLabel(csv: CsvInfo): String =
    if (csv.bom) stringResource(R.string.wizard_encoding_with_bom, csv.encoding) else csv.encoding

@Composable
private fun delimiterLabel(delimiter: Char): String = when (delimiter) {
    ',' -> stringResource(R.string.wizard_delimiter_comma)
    '\t' -> stringResource(R.string.wizard_delimiter_tab)
    ';' -> stringResource(R.string.wizard_delimiter_semicolon)
    '|' -> stringResource(R.string.wizard_delimiter_pipe)
    else -> "\"$delimiter\""
}

private fun formatLabel(format: String) = format.uppercase(Locale.ROOT)

@Composable
private fun formatChoice(format: String) = Choice(
    formatLabel(format),
    stringResource(
        when (format) {
            XlsxContract.FORMAT_XLSX -> R.string.wizard_format_xlsx
            XlsxContract.FORMAT_XLS -> R.string.wizard_format_xls
            XlsxContract.FORMAT_ODS -> R.string.wizard_format_ods
            XlsxContract.FORMAT_CSV -> R.string.wizard_format_csv
            else -> R.string.wizard_format_tsv
        },
    ),
)

private fun isUnicode(encoding: String?) = encoding != null && encoding.uppercase(Locale.ROOT).startsWith("UTF")

// ---- Options of each tool. zh-CN: 各工具的选项. ----

/**
 * The sheet the tool reads, always shown (Q260 (a)): with one sheet it names it and cannot be changed, with more a tap
 * chooses one.
 * zh-CN: 工具读取的工作表, 始终显示 (Q260 (a)): 只有一张时显示其名称且不可更改, 多张时点按选择.
 */
@Composable
private fun SheetRow(model: WizardViewModel, open: (String) -> Unit) {
    val sheets = model.sheets
    if (sheets.isEmpty()) return
    SettingsRow(
        title = stringResource(R.string.wizard_sheet),
        summary = model.chosenSheet?.name,
        onClick = if (sheets.size > 1) ({ open(DIALOG_SHEET) }) else null,
        modifier = Modifier.testTag("tally.wizard.sheet"),
    )
}

@Composable
private fun HeaderRow(model: WizardViewModel, summary: Int) {
    SwitchRow(
        title = stringResource(R.string.wizard_header),
        summary = stringResource(summary),
        checked = model.header,
        onToggle = {
            model.header = it
            model.optionsChanged()
        },
        modifier = Modifier.testTag("tally.wizard.header"),
    )
}

@Composable
private fun SourceEncodingRow(model: WizardViewModel, open: (String) -> Unit) {
    val csv = model.firstInfo?.csv ?: return
    SettingsRow(
        title = stringResource(R.string.wizard_source_encoding),
        summary = model.sourceEncoding ?: stringResource(R.string.wizard_detected, encodingLabel(csv)),
        onClick = { open(DIALOG_SOURCE_ENCODING) },
        modifier = Modifier.testTag("tally.wizard.sourceEncoding"),
    )
}

@Composable
private fun BomRow(model: WizardViewModel) {
    SwitchRow(
        title = stringResource(R.string.wizard_bom),
        summary = stringResource(R.string.wizard_bom_summary),
        checked = model.bom,
        onToggle = { model.bom = it },
        modifier = Modifier.testTag("tally.wizard.bom"),
    )
}

@Composable
private fun ConvertOptions(model: WizardViewModel, open: (String) -> Unit) {
    val info = model.firstInfo
    val format = model.convertFormat
    SettingsRow(
        title = stringResource(R.string.wizard_target_format),
        summary = format?.let(::formatLabel) ?: stringResource(R.string.wizard_after_input),
        enabled = info?.locked == false,
        onClick = { open(DIALOG_FORMAT) },
        modifier = Modifier.testTag("tally.wizard.format"),
    )
    if (info == null || info.locked || format == null) return
    val textOut = format in WizardViewModel.TEXT_FORMATS
    if (info.text) SourceEncodingRow(model, open)
    if (!info.text && textOut) {
        SheetRow(model, open)
        Note(stringResource(R.string.wizard_convert_one_sheet))
    }
    if (textOut) {
        SettingsRow(
            title = stringResource(R.string.wizard_target_encoding),
            summary = model.outputEncoding,
            onClick = { open(DIALOG_OUTPUT_ENCODING) },
            modifier = Modifier.testTag("tally.wizard.encoding"),
        )
        Gb18030Hint(model.outputEncoding, Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
        if (isUnicode(model.outputEncoding)) BomRow(model)
    }
}

@Composable
private fun MergeOptions(model: WizardViewModel, open: (String) -> Unit) {
    SettingsRow(
        title = stringResource(R.string.wizard_merge_mode),
        summary = stringResource(if (model.mergeMode == XlsxContract.MERGE_MODE_SHEETS) R.string.wizard_merge_sheets else R.string.wizard_merge_rows),
        onClick = { open(DIALOG_MERGE_MODE) },
        modifier = Modifier.testTag("tally.wizard.mergeMode"),
    )
    SettingsRow(
        title = stringResource(R.string.wizard_target_format),
        summary = formatLabel(model.mergeFormat),
        onClick = { open(DIALOG_MERGE_FORMAT) },
        modifier = Modifier.testTag("tally.wizard.format"),
    )
    if (model.mergeMode == XlsxContract.MERGE_MODE_ROWS) HeaderRow(model, R.string.wizard_header_merge)
    if (model.mergeFormat in WizardViewModel.WORKBOOK_FORMATS) PasswordRows(model, open)
}

/** The password of a written workbook: keep the input's, none or a new one. zh-CN: 写出工作簿的密码: 沿用输入的, 不加密或新密码. */
@Composable
private fun PasswordRows(model: WizardViewModel, open: (String) -> Unit) {
    SettingsRow(
        title = stringResource(R.string.wizard_password),
        summary = stringResource(passwordText(model.passwordChoice)),
        onClick = { open(DIALOG_PASSWORD) },
        modifier = Modifier.testTag("tally.wizard.password"),
    )
    if (model.passwordChoice == PasswordChoice.SET) {
        OutlinedTextField(
            value = model.outputPassword,
            onValueChange = { model.outputPassword = it },
            label = { Text(stringResource(R.string.wizard_password_new)) },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp).testTag("tally.wizard.password.text"),
        )
    }
}

private fun passwordText(choice: PasswordChoice) = when (choice) {
    PasswordChoice.KEEP -> R.string.wizard_password_keep
    PasswordChoice.NONE -> R.string.wizard_password_none
    PasswordChoice.SET -> R.string.wizard_password_set
}

@Composable
private fun SplitOptions(model: WizardViewModel, open: (String) -> Unit) {
    SettingsRow(
        title = stringResource(R.string.wizard_split_by),
        summary = stringResource(splitText(model.splitBy)),
        onClick = { open(DIALOG_SPLIT_BY) },
        modifier = Modifier.testTag("tally.wizard.splitBy"),
    )
    if (model.splitBy == XlsxContract.SPLIT_BY_SHEET) return
    SheetRow(model, open)
    if (model.splitBy == XlsxContract.SPLIT_BY_ROWS) {
        OutlinedTextField(
            value = model.splitCount,
            onValueChange = { value -> model.splitCount = value.filter { it.isDigit() }.take(MAX_COUNT_DIGITS) },
            label = { Text(stringResource(R.string.wizard_split_rows)) },
            isError = model.splitRows == null,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp).testTag("tally.wizard.count"),
        )
    } else {
        SettingsRow(
            title = stringResource(R.string.wizard_split_column),
            summary = model.chosenSheet?.columnLabel(model.splitColumn) ?: stringResource(R.string.wizard_after_input),
            enabled = model.chosenSheet != null,
            onClick = { open(DIALOG_COLUMN) },
            modifier = Modifier.testTag("tally.wizard.column"),
        )
    }
    HeaderRow(model, R.string.wizard_header_split)
}

private fun splitText(by: String) = when (by) {
    XlsxContract.SPLIT_BY_SHEET -> R.string.wizard_split_by_sheet
    XlsxContract.SPLIT_BY_ROWS -> R.string.wizard_split_by_rows
    else -> R.string.wizard_split_by_column
}

@Composable
private fun RecodeOptions(model: WizardViewModel, open: (String) -> Unit) {
    val csv = model.firstInfo?.csv
    if (csv != null) {
        Text(
            text = stringResource(
                R.string.wizard_recode_detected,
                encodingLabel(csv),
                (csv.confidence * PERCENT).roundToInt().coerceIn(0, PERCENT),
                delimiterLabel(csv.delimiter),
            ),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp).testTag("tally.wizard.detected"),
        )
        SourceEncodingRow(model, open)
    }
    SettingsRow(
        title = stringResource(R.string.wizard_target_encoding),
        summary = model.recodeEncoding ?: stringResource(R.string.wizard_after_input),
        enabled = csv != null,
        onClick = { open(DIALOG_RECODE_ENCODING) },
        modifier = Modifier.testTag("tally.wizard.encoding"),
    )
    if (csv != null) Gb18030Hint(model.recodeEncoding, Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
    if (csv != null && isUnicode(model.recodeEncoding)) BomRow(model)
}

@Composable
private fun DedupeOptions(model: WizardViewModel, open: (String) -> Unit) {
    SheetRow(model, open)
    val sheet = model.chosenSheet
    SettingsRow(
        title = stringResource(R.string.wizard_dedupe_columns),
        summary = if (model.dedupeColumns.isEmpty()) {
            stringResource(R.string.wizard_dedupe_columns_all)
        } else {
            model.dedupeColumns.sorted().joinToString(", ") { sheet?.columnLabel(it) ?: it.toString() }
        },
        enabled = sheet != null && sheet.columns > 0,
        onClick = { open(DIALOG_COLUMNS) },
        modifier = Modifier.testTag("tally.wizard.columns"),
    )
    SettingsRow(
        title = stringResource(R.string.wizard_dedupe_keep),
        summary = stringResource(if (model.keep == XlsxContract.KEEP_FIRST) R.string.wizard_dedupe_keep_first else R.string.wizard_dedupe_keep_last),
        onClick = { open(DIALOG_KEEP) },
        modifier = Modifier.testTag("tally.wizard.keep"),
    )
    HeaderRow(model, R.string.wizard_header_dedupe)
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        OutlinedButton(
            onClick = model::runPreview,
            enabled = model.first?.ready == true && !model.previewing,
            modifier = Modifier.testTag("tally.wizard.preview"),
        ) { Text(stringResource(R.string.wizard_dedupe_preview)) }
        Spacer(Modifier.width(16.dp))
        val preview = model.preview
        val failure = model.previewFailure
        val text = when {
            model.previewing -> stringResource(R.string.wizard_dedupe_previewing)
            preview != null -> stringResource(R.string.wizard_dedupe_preview_result, preview)
            failure != null -> stringResource(failure.message)
            else -> null
        }
        if (text != null) {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = if (failure != null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f).testTag("tally.wizard.preview.result"),
            )
        }
    }
}

/**
 * The JSON data file of a fill (D379): its name and the number of top-level keys, or why it cannot be used.
 * zh-CN: 填充的 JSON 数据文件 (D379): 名称与顶层键数, 或无法使用的原因.
 */
@Composable
private fun DataRow(data: WizardData?, onRemove: () -> Unit) {
    if (data == null) {
        Text(
            text = stringResource(R.string.wizard_data_empty),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp).testTag("tally.wizard.data.empty"),
        )
        return
    }
    val failure = data.failure
    val keys = data.keys
    val summary = when {
        failure != null -> stringResource(failure.message)
        keys == null -> stringResource(R.string.wizard_input_reading)
        else -> stringResource(R.string.wizard_data_summary, keys)
    }
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 24.dp, end = 8.dp, top = 8.dp, bottom = 8.dp).testTag("tally.wizard.data"),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painterResource(if (failure != null) R.drawable.ic_warning_24 else R.drawable.ic_description_24),
            contentDescription = null,
            tint = if (failure != null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(24.dp),
        )
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(data.name, style = MaterialTheme.typography.bodyLarge, maxLines = 1, overflow = TextOverflow.MiddleEllipsis)
            Text(
                text = summary,
                style = MaterialTheme.typography.bodySmall,
                color = if (failure != null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.testTag("tally.wizard.data.summary"),
            )
            failure?.details?.let { details ->
                Text(details, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
        }
        IconButton(onClick = onRemove, modifier = Modifier.testTag("tally.wizard.data.remove")) {
            Icon(painterResource(R.drawable.ic_close_24), contentDescription = stringResource(R.string.wizard_input_remove, data.name))
        }
    }
}

@Composable
private fun FillOptions(model: WizardViewModel, open: (String) -> Unit) {
    SettingsRow(
        title = stringResource(R.string.wizard_fill_missing),
        summary = stringResource(missingText(model.fillMissing)),
        onClick = { open(DIALOG_MISSING) },
        modifier = Modifier.testTag("tally.wizard.missing"),
    )
    SettingsRow(
        title = stringResource(R.string.wizard_target_format),
        summary = model.fillFormat?.let(::formatLabel) ?: sameFormatText(model.firstInfo),
        onClick = { open(DIALOG_FILL_FORMAT) },
        modifier = Modifier.testTag("tally.wizard.format"),
    )
    PasswordRows(model, open)
    Note(stringResource(R.string.wizard_fill_images_note))
}

@Composable
private fun sameFormatText(info: InputInfo?): String =
    stringResource(R.string.wizard_fill_format_same) + info?.let { " (${formatLabel(it.format)})" }.orEmpty()

private fun missingText(policy: String) = when (policy) {
    XlsxContract.MISSING_KEEP -> R.string.wizard_fill_missing_keep
    XlsxContract.MISSING_ERROR -> R.string.wizard_fill_missing_error
    else -> R.string.wizard_fill_missing_blank
}

private fun missingNote(policy: String) = when (policy) {
    XlsxContract.MISSING_KEEP -> R.string.wizard_fill_missing_keep_note
    XlsxContract.MISSING_ERROR -> R.string.wizard_fill_missing_error_note
    else -> R.string.wizard_fill_missing_blank_note
}

@Composable
private fun RenderOptions(model: WizardViewModel, open: (String) -> Unit) {
    if (model.firstInfo?.text == true) SourceEncodingRow(model, open) else SheetRow(model, open)
    val valid = model.renderRangeValid
    OutlinedTextField(
        value = model.renderRange,
        onValueChange = { model.renderRange = it.take(MAX_RANGE_CHARS) },
        label = { Text(stringResource(R.string.wizard_render_range)) },
        supportingText = { Text(stringResource(if (valid) R.string.wizard_render_range_hint else R.string.wizard_blocker_range)) },
        isError = !valid,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp).testTag("tally.wizard.range"),
    )
    SettingsRow(
        title = stringResource(R.string.wizard_render_scale),
        summary = scaleLabel(model.renderScale),
        onClick = { open(DIALOG_SCALE) },
        modifier = Modifier.testTag("tally.wizard.scale"),
    )
    SwitchRow(
        title = stringResource(R.string.wizard_render_headings),
        summary = stringResource(R.string.wizard_render_headings_summary),
        checked = model.renderHeadings,
        onToggle = { model.renderHeadings = it },
        modifier = Modifier.testTag("tally.wizard.headings"),
    )
    SettingsRow(
        title = stringResource(R.string.wizard_render_format),
        summary = formatLabel(model.renderFormat),
        onClick = { open(DIALOG_IMAGE_FORMAT) },
        modifier = Modifier.testTag("tally.wizard.imageFormat"),
    )
    SwitchRow(
        title = stringResource(R.string.wizard_render_pages),
        summary = stringResource(R.string.wizard_render_pages_summary),
        checked = model.renderPages,
        onToggle = { model.renderPages = it },
        modifier = Modifier.testTag("tally.wizard.pages"),
    )
}

/** `2x`, `1.5x`. zh-CN: `2x`, `1.5x`. */
internal fun scaleLabel(scale: Double): String = (if (scale % 1.0 == 0.0) scale.toInt().toString() else scale.toString()) + "x"

private fun imageFormatNote(format: String) = when (format) {
    XlsxContract.IMAGE_FORMAT_JPG -> R.string.wizard_image_jpg
    XlsxContract.IMAGE_FORMAT_WEBP -> R.string.wizard_image_webp
    else -> R.string.wizard_image_png
}

@Composable
private fun Note(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
    )
}

// ---- Dialogs. zh-CN: 对话框. ----

@Composable
private fun WizardDialogs(model: WizardViewModel, dialog: String?, close: () -> Unit) {
    if (dialog == null) return
    val encodings = ToolboxPreferences.ENCODINGS
    val encodingChoices = encodings.map { Choice(it, stringResource(encodingNote(it))) }
    when (dialog) {
        DIALOG_FORMAT -> {
            val targets = model.convertTargets
            ChoiceDialog(
                title = stringResource(R.string.wizard_target_format),
                options = targets.map { formatChoice(it) },
                selectedIndex = targets.indexOf(model.convertFormat).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.convertFormat = targets[index]
                    close()
                },
                tag = "tally.dialog.format",
            )
        }
        DIALOG_MERGE_FORMAT -> {
            val formats = model.mergeFormats
            ChoiceDialog(
                title = stringResource(R.string.wizard_target_format),
                options = formats.map { formatChoice(it) },
                selectedIndex = formats.indexOf(model.mergeFormat).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.mergeFormat = formats[index]
                    close()
                },
                tag = "tally.dialog.format",
            )
        }
        DIALOG_FILL_FORMAT -> {
            val formats = model.fillFormats
            ChoiceDialog(
                title = stringResource(R.string.wizard_target_format),
                options = formats.map { format ->
                    format?.let { formatChoice(it) } ?: Choice(stringResource(R.string.wizard_fill_format_same), model.firstInfo?.let { formatLabel(it.format) })
                },
                selectedIndex = formats.indexOf(model.fillFormat).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.fillFormat = formats[index]
                    close()
                },
                tag = "tally.dialog.format",
            )
        }
        DIALOG_MISSING -> {
            val policies = WizardViewModel.MISSING_POLICIES
            ChoiceDialog(
                title = stringResource(R.string.wizard_fill_missing),
                options = policies.map { Choice(stringResource(missingText(it)), stringResource(missingNote(it))) },
                selectedIndex = policies.indexOf(model.fillMissing).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.fillMissing = policies[index]
                    close()
                },
                tag = "tally.dialog.missing",
            )
        }
        DIALOG_SCALE -> {
            val scales = WizardViewModel.RENDER_SCALES
            ChoiceDialog(
                title = stringResource(R.string.wizard_render_scale),
                message = stringResource(R.string.wizard_render_scale_note),
                options = scales.map { Choice(scaleLabel(it), if (it == SheetImages.DEFAULT_SCALE) stringResource(R.string.wizard_render_scale_default) else null) },
                selectedIndex = scales.indexOf(model.renderScale).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.renderScale = scales[index]
                    close()
                },
                tag = "tally.dialog.scale",
            )
        }
        DIALOG_IMAGE_FORMAT -> {
            val formats = WizardViewModel.IMAGE_FORMATS
            ChoiceDialog(
                title = stringResource(R.string.wizard_render_format),
                options = formats.map { Choice(formatLabel(it), stringResource(imageFormatNote(it))) },
                selectedIndex = formats.indexOf(model.renderFormat).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.renderFormat = formats[index]
                    close()
                },
                tag = "tally.dialog.imageFormat",
            )
        }
        DIALOG_MERGE_MODE -> {
            val modes = listOf(XlsxContract.MERGE_MODE_SHEETS, XlsxContract.MERGE_MODE_ROWS)
            ChoiceDialog(
                title = stringResource(R.string.wizard_merge_mode),
                options = listOf(
                    Choice(stringResource(R.string.wizard_merge_sheets), stringResource(R.string.wizard_merge_sheets_note)),
                    Choice(stringResource(R.string.wizard_merge_rows), stringResource(R.string.wizard_merge_rows_note)),
                ),
                selectedIndex = modes.indexOf(model.mergeMode).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.chooseMergeMode(modes[index])
                    close()
                },
                tag = "tally.dialog.mergeMode",
            )
        }
        DIALOG_PASSWORD -> {
            val choices = PasswordChoice.entries
            ChoiceDialog(
                title = stringResource(R.string.wizard_password),
                options = choices.map { Choice(stringResource(passwordText(it))) },
                selectedIndex = choices.indexOf(model.passwordChoice),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.passwordChoice = choices[index]
                    close()
                },
                tag = "tally.dialog.password",
            )
        }
        DIALOG_SPLIT_BY -> {
            val modes = model.splitModes
            ChoiceDialog(
                title = stringResource(R.string.wizard_split_by),
                options = modes.map { Choice(stringResource(splitText(it))) },
                selectedIndex = modes.indexOf(model.splitBy).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.splitBy = modes[index]
                    close()
                },
                tag = "tally.dialog.splitBy",
            )
        }
        DIALOG_SHEET -> {
            val sheets = model.sheets
            ChoiceDialog(
                title = stringResource(R.string.wizard_sheet),
                options = sheets.map { Choice(it.name, if (it.hidden) stringResource(R.string.wizard_sheet_hidden) else null) },
                selectedIndex = sheets.indexOf(model.chosenSheet).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.sheet = sheets[index].index
                    model.splitColumn = 1
                    model.dedupeColumns = emptySet()
                    model.optionsChanged()
                    close()
                },
                tag = "tally.dialog.sheet",
            )
        }
        DIALOG_COLUMN -> {
            val sheet = model.chosenSheet ?: return close()
            val columns = (1..sheet.columns.coerceAtLeast(1)).toList()
            ChoiceDialog(
                title = stringResource(R.string.wizard_split_column),
                options = columns.map { Choice(sheet.columnLabel(it)) },
                selectedIndex = columns.indexOf(model.splitColumn).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.splitColumn = columns[index]
                    close()
                },
                tag = "tally.dialog.column",
            )
        }
        DIALOG_COLUMNS -> {
            val sheet = model.chosenSheet ?: return close()
            val columns = (1..sheet.columns).toList()
            MultiChoiceDialog(
                title = stringResource(R.string.wizard_dedupe_columns),
                message = stringResource(R.string.wizard_dedupe_columns_message),
                options = columns.map { Choice(sheet.columnLabel(it)) },
                selected = model.dedupeColumns.map { it - 1 }.toSet(),
                onDismissRequest = close,
                onConfirm = { chosen ->
                    model.dedupeColumns = chosen.map { it + 1 }.toSet()
                    model.optionsChanged()
                    close()
                },
                tag = "tally.dialog.columns",
            )
        }
        DIALOG_KEEP -> {
            val keeps = WizardViewModel.KEEPS
            ChoiceDialog(
                title = stringResource(R.string.wizard_dedupe_keep),
                options = listOf(Choice(stringResource(R.string.wizard_dedupe_keep_first)), Choice(stringResource(R.string.wizard_dedupe_keep_last))),
                selectedIndex = keeps.indexOf(model.keep).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    model.keep = keeps[index]
                    model.optionsChanged()
                    close()
                },
                tag = "tally.dialog.keep",
            )
        }
        DIALOG_SOURCE_ENCODING -> {
            val csv = model.firstInfo?.csv ?: return close()
            ChoiceDialog(
                title = stringResource(R.string.wizard_source_encoding),
                message = stringResource(R.string.wizard_source_encoding_message),
                options = listOf(Choice(stringResource(R.string.wizard_detected, encodingLabel(csv)))) + encodingChoices,
                selectedIndex = model.sourceEncoding?.let { encodings.indexOf(it) + 1 }?.coerceAtLeast(0) ?: 0,
                onDismissRequest = close,
                onConfirm = { index ->
                    model.sourceEncoding = if (index == 0) null else encodings[index - 1]
                    model.optionsChanged()
                    close()
                },
                tag = "tally.dialog.sourceEncoding",
            )
        }
        DIALOG_OUTPUT_ENCODING, DIALOG_RECODE_ENCODING -> {
            val recode = dialog == DIALOG_RECODE_ENCODING
            val current = if (recode) model.recodeEncoding else model.outputEncoding
            ChoiceDialog(
                title = stringResource(R.string.wizard_target_encoding),
                options = encodingChoices,
                selectedIndex = encodings.indexOf(current).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    if (recode) model.recodeEncoding = encodings[index] else model.outputEncoding = encodings[index]
                    close()
                },
                tag = "tally.dialog.encoding",
            )
        }
        else -> {
            val key = dialog.removePrefix(DIALOG_UNLOCK).toIntOrNull()
            val input = model.inputs.firstOrNull { it.key == key } ?: return close()
            UnlockDialog(input.name, onDismiss = close) { password ->
                model.unlock(input, password)
                close()
            }
        }
    }
}

@Composable
private fun UnlockDialog(name: String, onDismiss: () -> Unit, onUnlock: (String) -> Unit) {
    var password by rememberSaveable { mutableStateOf("") }
    TallyDialog(
        title = stringResource(R.string.wizard_unlock_title),
        onDismissRequest = onDismiss,
        confirmText = stringResource(R.string.ui_dialog_confirm),
        onConfirm = { if (password.isNotEmpty()) onUnlock(password) },
        dismissText = stringResource(R.string.ui_dialog_cancel),
        confirmEnabled = password.isNotEmpty(),
        tag = "tally.dialog.unlock",
    ) {
        Text(
            text = stringResource(R.string.wizard_unlock_message, name),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = 24.dp),
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(stringResource(R.string.wizard_password)) },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp).testTag("tally.dialog.unlock.text"),
        )
    }
}

// ---- The task. zh-CN: 任务. ----

/**
 * The started task: progress and cancel while it runs, then the result (path, removed rows, warnings) with open, share
 * and run again, or the failure with retry.
 * zh-CN: 已开始的任务: 运行时显示进度与取消, 之后显示结果 (路径, 删除的行数, 警告) 及打开, 分享与再次执行, 或显示失败及重试.
 */
@Composable
private fun TaskView(task: ToolTask, modifier: Modifier, onAgain: () -> Unit, onRetry: () -> Unit, onFinish: () -> Unit) {
    val context = LocalContext.current
    val resources = LocalResources.current
    var code by remember(task) { mutableStateOf<GeneratedScript?>(null) }
    val title = stringResource(task.kind.title)
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 24.dp, vertical = 16.dp).testTag("tally.wizard.task"),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(task.title, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.MiddleEllipsis)
        when (val state = task.state) {
            ToolTask.State.Queued, ToolTask.State.Running -> {
                Text(
                    stringResource(if (state == ToolTask.State.Queued) R.string.toolbox_task_queued else R.string.toolbox_task_running),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.testTag("tally.wizard.running"),
                )
                TaskProgress(task)
                Text(stringResource(R.string.wizard_running_note), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                OutlinedButton(onClick = task::cancel, modifier = Modifier.testTag("tally.wizard.cancel")) { Text(stringResource(R.string.ui_dialog_cancel)) }
            }
            is ToolTask.State.Done -> {
                val result = state.result
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.testTag("tally.wizard.done")) {
                    Icon(painterResource(R.drawable.ic_check_circle_24), contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.toolbox_task_done), style = MaterialTheme.typography.bodyLarge)
                }
                ResultFacts(result)
                if (task.kind == ToolKind.RENDER) result.files.firstOrNull()?.let { ImagePreview(it) }
                HorizontalDivider()
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    val single = result.files.singleOrNull()
                    if (single != null && ToolboxFiles.isSheet(single)) {
                        Button(onClick = { ToolboxFiles.openInViewer(context, single) }, modifier = Modifier.testTag("tally.wizard.open")) {
                            Text(stringResource(R.string.toolbox_task_open))
                        }
                    } else if (single != null && task.kind == ToolKind.RENDER) {
                        Button(onClick = { ToolboxFiles.open(context, single) }, modifier = Modifier.testTag("tally.wizard.open")) {
                            Text(stringResource(R.string.toolbox_task_open))
                        }
                    }
                    OutlinedButton(onClick = { ToolboxFiles.share(context, result.files) }, modifier = Modifier.testTag("tally.wizard.share")) {
                        Text(stringResource(R.string.toolbox_task_share))
                    }
                    // The script that writes the same result (roadmap P12.4), with the paths of this run.
                    // zh-CN: 写出同样结果的脚本 (路线图 P12.4), 使用本次执行的路径.
                    OutlinedButton(
                        onClick = {
                            val output = TallyScripts.resultOutput(task.options, result)
                            code = TallyScripts.wizard(title, task.sources, task.options, output, ResourceScriptTexts(resources), result.warnings)
                        },
                        modifier = Modifier.testTag("tally.wizard.result.code"),
                    ) { Text(stringResource(R.string.codegen_script_code)) }
                    TextButton(onClick = onAgain, modifier = Modifier.testTag("tally.wizard.again")) { Text(stringResource(R.string.wizard_again)) }
                    TextButton(onClick = onFinish, modifier = Modifier.testTag("tally.wizard.finish")) { Text(stringResource(R.string.wizard_finish)) }
                }
            }
            is ToolTask.State.Failed -> {
                val failure = state.failure
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.testTag("tally.wizard.failed")) {
                    Icon(painterResource(R.drawable.ic_warning_24), contentDescription = null, tint = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(failure.message), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.error)
                }
                failure.details?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = onRetry, modifier = Modifier.testTag("tally.wizard.retry")) { Text(stringResource(R.string.wizard_retry)) }
                    TextButton(onClick = onAgain, modifier = Modifier.testTag("tally.wizard.again")) { Text(stringResource(R.string.wizard_edit)) }
                }
            }
        }
    }
    code?.let { ScriptCodeDialog(it) { code = null } }
}

@Composable
internal fun TaskProgress(task: ToolTask, modifier: Modifier = Modifier) {
    val progress = task.progress
    if (task.state == ToolTask.State.Running && progress >= 0f) {
        LinearProgressIndicator(progress = { progress }, modifier = modifier.fillMaxWidth().testTag("tally.task.progress"))
    } else {
        LinearProgressIndicator(modifier = modifier.fillMaxWidth().testTag("tally.task.progress"))
    }
}

@Composable
private fun ResultFacts(result: ToolResult) {
    Text(
        text = stringResource(if (result.folder != null) R.string.toolbox_task_saved_folder else R.string.toolbox_task_saved, result.displayPath),
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.testTag("tally.wizard.result.path"),
    )
    if (result.folder != null) {
        Text(
            text = stringResource(R.string.toolbox_task_parts, result.files.size),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.testTag("tally.wizard.result.parts"),
        )
    }
    result.removed?.let { removed ->
        Text(
            text = stringResource(R.string.toolbox_task_removed, removed),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.testTag("tally.wizard.result.removed"),
        )
    }
    if (result.warnings.isNotEmpty()) {
        Text(stringResource(R.string.toolbox_task_warnings), style = MaterialTheme.typography.titleSmall)
        // In the user's language (Q242 (a)); scripts still get the engine's English. zh-CN: 以用户的语言显示 (Q242 (a)); 脚本得到的仍是引擎的英文.
        WarningNotes(result.warnings.take(MAX_WARNINGS), color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/**
 * The first image of a drawing (D380), decoded at a reduced size on a background thread so a large page does not run
 * out of memory.
 * zh-CN: 绘制结果的第一张图片 (D380), 在后台线程按缩小的尺寸解码, 以免大页面耗尽内存.
 */
@Composable
private fun ImagePreview(file: File) {
    val bitmap by produceState<ImageBitmap?>(null, file) {
        value = withContext(Dispatchers.IO) { decodePreview(file)?.asImageBitmap() }
    }
    val image = bitmap ?: return
    Image(
        bitmap = image,
        contentDescription = stringResource(R.string.wizard_render_preview, file.name),
        contentScale = ContentScale.Fit,
        alignment = Alignment.TopStart,
        modifier = Modifier.fillMaxWidth().heightIn(max = PREVIEW_HEIGHT.dp).testTag("tally.wizard.result.preview"),
    )
}

private fun decodePreview(file: File): Bitmap? = runCatching {
    val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeFile(file.path, bounds)
    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return@runCatching null
    var sample = 1
    while (bounds.outWidth / sample > PREVIEW_PIXELS || bounds.outHeight / sample > PREVIEW_PIXELS * 2) sample *= 2
    BitmapFactory.decodeFile(file.path, BitmapFactory.Options().apply { inSampleSize = sample })
}.getOrNull()

// ---- Helpers. zh-CN: 辅助. ----

/** The local file of [source], null for a document of the system picker. zh-CN: [source] 对应的本地文件, 系统选择器的文档为 null. */
private fun localFile(source: ToolSource): File? = source.uri.takeIf { it.scheme == "file" }?.path?.let(::File)

/**
 * Whether the system restricts the plugin in the background (HyperOS sets it for new apps), which silently drops the
 * foreground service of the tasks.
 * zh-CN: 系统是否在后台限制插件 (HyperOS 对新装应用默认如此), 这会静默忽略任务的前台服务.
 */
private fun backgroundRestricted(context: Context): Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.P &&
    runCatching { context.getSystemService(ActivityManager::class.java)?.isBackgroundRestricted == true }.getOrDefault(false)

private fun openAppDetails(context: Context) {
    runCatching {
        context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null)))
    }
}

private const val BROWSE_INPUT = "input"

private const val BROWSE_FOLDER = "folder"

private const val BROWSE_DATA = "data"

private const val DIALOG_FILL_FORMAT = "fillFormat"

private const val DIALOG_MISSING = "missing"

private const val DIALOG_SCALE = "scale"

private const val DIALOG_IMAGE_FORMAT = "imageFormat"

private const val MAX_RANGE_CHARS = 32

/** The width the preview is decoded at, in pixels (twice the height at most). zh-CN: 预览解码的宽度像素数 (高度至多两倍). */
private const val PREVIEW_PIXELS = 1080

private const val PREVIEW_HEIGHT = 480

private const val DIALOG_FORMAT = "format"

private const val DIALOG_MERGE_FORMAT = "mergeFormat"

private const val DIALOG_MERGE_MODE = "mergeMode"

private const val DIALOG_PASSWORD = "password"

private const val DIALOG_SPLIT_BY = "splitBy"

private const val DIALOG_SHEET = "sheet"

private const val DIALOG_COLUMN = "column"

private const val DIALOG_COLUMNS = "columns"

private const val DIALOG_KEEP = "keep"

private const val DIALOG_SOURCE_ENCODING = "sourceEncoding"

private const val DIALOG_OUTPUT_ENCODING = "outputEncoding"

private const val DIALOG_RECODE_ENCODING = "recodeEncoding"

private const val DIALOG_UNLOCK = "unlock:"

private const val PERCENT = 100

private const val MAX_COUNT_DIGITS = 7

private const val MAX_WARNINGS = 20

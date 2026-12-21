package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.res.Resources
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContract
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.disabledIf
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings.SaveWarnings
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.fileName
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridHit
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSheet
import kotlinx.coroutines.android.awaitFrame
import kotlinx.coroutines.delay
import org.apache.poi.ss.usermodel.DataValidation
import org.autojs.plugin.xlsx.api.XlsxContract
import java.text.SimpleDateFormat
import java.util.Currency
import java.util.Locale
import java.util.TimeZone

/**
 * The style toolbar (roadmap P3.3): edit the cell, bold, italic, underline, font and fill colors, alignments, wrap,
 * number formats and borders, applied to the selected range; then insert chart, and edit / delete chart in front
 * while a chart is selected (roadmap P8.6). The chart buttons of a workbook that cannot hold charts stay dimmed but
 * tell why when tapped (D336).
 * zh-CN: 样式工具栏 (路线图 P3.3): 编辑单元格, 粗体, 斜体, 下划线, 字体颜色与填充色, 对齐, 自动换行, 数字格式与边框, 作用于所选区域; 其后是插入图表,
 * 选中图表时最前面还有编辑 / 删除图表 (路线图 P8.6). 工作簿无法容纳图表时, 图表按钮置灰, 点按时说明原因 (D336).
 */
@Composable
internal fun StyleToolbar(ui: EditUi) {
    val model = ui.model
    val selection = model.grid.selection
    val version = model.document.version
    val sheet = model.document.frame?.sheet?.index
    LaunchedEffect(selection, model.grid.anchor, version, sheet) { ui.loadStyle() }
    val style = ui.style
    val enabled = selection != null
    var menu by remember { mutableStateOf<String?>(null) }
    Surface(tonalElevation = 1.dp, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (ui.selectedChart() != null) {
                val dimmed = LocalContentColor.current.disabledIf(ui.chartBlock() != null)
                IconButton(onClick = ui::editChart) { Icon(EditIcons.Edit, contentDescription = stringResource(R.string.viewer_edit_chart_edit), tint = dimmed) }
                IconButton(onClick = ui::deleteChart) {
                    Icon(EditIcons.Delete, contentDescription = stringResource(R.string.viewer_edit_chart_delete), tint = LocalContentColor.current.disabledIf(ui.chartBlock(forDelete = true) != null))
                }
                VerticalDivider(modifier = Modifier.size(1.dp, 24.dp))
            }
            IconButton(onClick = ui::openCell, enabled = enabled) { Icon(EditIcons.Edit, contentDescription = stringResource(R.string.viewer_edit_cell)) }
            VerticalDivider(modifier = Modifier.size(1.dp, 24.dp))
            Toggle("B", style?.bold == true, enabled, R.string.viewer_edit_bold, weight = FontWeight.Bold) {
                ui.applyStyle(mapOf("font" to mapOf("bold" to it)))
            }
            Toggle("I", style?.italic == true, enabled, R.string.viewer_edit_italic, italic = true) {
                ui.applyStyle(mapOf("font" to mapOf("italic" to it)))
            }
            Toggle("U", style?.underline == true, enabled, R.string.viewer_edit_underline, underline = true) {
                ui.applyStyle(mapOf("font" to mapOf("underline" to it)))
            }
            IconButton(onClick = { ui.color = ColorTarget.FONT }, enabled = enabled) { Icon(EditIcons.TextColor, contentDescription = stringResource(R.string.viewer_edit_font_color)) }
            IconButton(onClick = { ui.color = ColorTarget.FILL }, enabled = enabled) { Icon(EditIcons.Fill, contentDescription = stringResource(R.string.viewer_edit_fill_color)) }
            VerticalDivider(modifier = Modifier.size(1.dp, 24.dp))
            Box {
                val icon = when (style?.align) {
                    "center", "centerAcross" -> EditIcons.AlignCenter
                    "right" -> EditIcons.AlignRight
                    else -> EditIcons.AlignLeft
                }
                IconButton(onClick = { menu = MENU_ALIGN }, enabled = enabled) { Icon(icon, contentDescription = stringResource(R.string.viewer_edit_align)) }
                DropdownMenu(expanded = menu == MENU_ALIGN, onDismissRequest = { menu = null }) {
                    for ((key, text) in ALIGN_ITEMS) {
                        Choice(text, style?.align == key) {
                            menu = null
                            ui.applyStyle(mapOf("align" to key))
                        }
                    }
                }
            }
            Box {
                val icon = when (style?.valign) {
                    "top" -> EditIcons.AlignTop
                    "middle" -> EditIcons.AlignMiddle
                    else -> EditIcons.AlignBottom
                }
                IconButton(onClick = { menu = MENU_VALIGN }, enabled = enabled) { Icon(icon, contentDescription = stringResource(R.string.viewer_edit_valign)) }
                DropdownMenu(expanded = menu == MENU_VALIGN, onDismissRequest = { menu = null }) {
                    for ((key, text) in VALIGN_ITEMS) {
                        Choice(text, style?.valign == key) {
                            menu = null
                            ui.applyStyle(mapOf("valign" to key))
                        }
                    }
                }
            }
            IconToggleButton(checked = style?.wrap == true, onCheckedChange = { ui.applyStyle(mapOf("wrap" to it)) }, enabled = enabled) {
                Icon(EditIcons.Wrap, contentDescription = stringResource(R.string.viewer_edit_wrap))
            }
            VerticalDivider(modifier = Modifier.size(1.dp, 24.dp))
            Box {
                TextButton(onClick = { menu = MENU_FORMAT }, enabled = enabled) { Text("123", fontWeight = FontWeight.Medium) }
                DropdownMenu(expanded = menu == MENU_FORMAT, onDismissRequest = { menu = null }) {
                    val presets = numberFormats()
                    for ((text, format) in presets) {
                        Choice(text, style?.numFmt == format) {
                            menu = null
                            ui.applyFormat(format)
                        }
                    }
                    Choice(R.string.viewer_edit_format_custom, style != null && presets.none { it.second == style.numFmt }) {
                        menu = null
                        ui.customFormat = style?.numFmt ?: "General"
                    }
                }
            }
            Box {
                IconButton(onClick = { menu = MENU_BORDERS }, enabled = enabled) { Icon(EditIcons.Borders, contentDescription = stringResource(R.string.viewer_edit_borders)) }
                DropdownMenu(expanded = menu == MENU_BORDERS, onDismissRequest = { menu = null }) {
                    Item(R.string.viewer_edit_borders_all) {
                        menu = null
                        ui.applyBorders(BorderPreset.ALL)
                    }
                    Item(R.string.viewer_edit_borders_outline) {
                        menu = null
                        ui.applyBorders(BorderPreset.OUTLINE)
                    }
                    Item(R.string.viewer_edit_borders_none) {
                        menu = null
                        ui.applyBorders(BorderPreset.NONE)
                    }
                }
            }
            VerticalDivider(modifier = Modifier.size(1.dp, 24.dp))
            IconButton(onClick = ui::insertChart) {
                Icon(EditIcons.Chart, contentDescription = stringResource(R.string.viewer_edit_chart_insert), tint = LocalContentColor.current.disabledIf(ui.chartBlock() != null))
            }
        }
    }
}

/**
 * The cell menu while editing, for a long press on [hit]: edit, copy, paste (whole or values only), clear, insert and
 * delete rows or columns, fit the width and reset the height of the selected range (D142: copy and paste act on the
 * whole selection), and insert a chart from it (roadmap P8.6).
 * zh-CN: 编辑时长按 [hit] 弹出的单元格菜单: 编辑, 复制, 粘贴 (完整或仅值), 清除内容, 插入与删除行或列, 自动调整所选区域的列宽与恢复默认行高
 * (D142: 复制与粘贴作用于整个所选区域), 以及以所选区域插入图表 (路线图 P8.6).
 */
@Composable
internal fun ColumnScope.EditMenu(ui: EditUi, hit: GridHit, dismiss: () -> Unit) {
    fun act(block: () -> Unit): () -> Unit = {
        dismiss()
        block()
    }
    val rows = hit !is GridHit.ColumnHeader
    val columns = hit !is GridHit.RowHeader
    if (hit is GridHit.Cell) Item(R.string.viewer_edit_cell, act(ui::openCell))
    Item(R.string.viewer_copy, act(ui::copy))
    Item(R.string.viewer_edit_paste, act { ui.paste(false) })
    Item(R.string.viewer_edit_paste_values, act { ui.paste(true) })
    Item(R.string.viewer_edit_clear, act(ui::clear))
    HorizontalDivider()
    if (rows) {
        Item(R.string.viewer_edit_insert_above, act { ui.insertRows(false) })
        Item(R.string.viewer_edit_insert_below, act { ui.insertRows(true) })
    }
    if (columns) {
        Item(R.string.viewer_edit_insert_left, act { ui.insertColumns(false) })
        Item(R.string.viewer_edit_insert_right, act { ui.insertColumns(true) })
    }
    if (rows) Item(R.string.viewer_edit_delete_rows, act(ui::deleteRows))
    if (columns) Item(R.string.viewer_edit_delete_columns, act(ui::deleteColumns))
    HorizontalDivider()
    if (columns) Item(R.string.viewer_edit_fit_width, act(ui::fitWidth))
    if (rows) Item(R.string.viewer_edit_default_height, act(ui::defaultHeight))
    HorizontalDivider()
    // A workbook that cannot hold charts dims the item, which still tells why (D336). zh-CN: 无法容纳图表的工作簿把此项置灰, 点按仍说明原因 (D336).
    DropdownMenuItem(
        text = { Text(stringResource(R.string.viewer_edit_chart_insert_menu), color = LocalContentColor.current.disabledIf(ui.chartBlock() != null)) },
        onClick = act(ui::insertChart),
    )
}

/**
 * The sheet tabs while editing: every visible sheet (also a single one), a tap on the current tab opens its menu
 * (rename, delete, move) and "+" adds a sheet. A csv or tsv file has one sheet and no menu.
 * zh-CN: 编辑时的工作表标签: 列出全部可见工作表 (只有一个时也显示), 点按当前标签打开其菜单 (重命名, 删除, 移动), "+" 新建工作表. csv 或 tsv
 * 文件只有一个工作表, 没有菜单.
 */
@Composable
internal fun EditSheetTabs(ui: EditUi, onSelect: (ViewerSheet) -> Unit) {
    val document = ui.model.document
    val csv = ui.edit.state?.csv != false
    val visible = document.sheets.filter { !it.hidden }
    val current = document.frame?.sheet?.index
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 8.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        visible.forEachIndexed { position, sheet ->
            Box {
                FilterChip(
                    selected = sheet.index == current,
                    onClick = {
                        when {
                            sheet.index != current -> onSelect(sheet)
                            !csv -> ui.sheetMenu = sheet.index
                        }
                    },
                    label = { Text(sheet.name, maxLines = 1, style = MaterialTheme.typography.labelLarge.copy(textDirection = TextDirection.Content)) },
                )
                DropdownMenu(expanded = ui.sheetMenu == sheet.index, onDismissRequest = { ui.sheetMenu = null }) {
                    Item(R.string.viewer_edit_rename_sheet) {
                        ui.sheetMenu = null
                        ui.renaming = sheet
                    }
                    if (visible.size > 1) {
                        Item(R.string.viewer_edit_delete_sheet) {
                            ui.sheetMenu = null
                            ui.deleting = sheet
                        }
                    }
                    visible.getOrNull(position - 1)?.let { before ->
                        Item(R.string.viewer_edit_move_left) {
                            ui.sheetMenu = null
                            ui.moveSheet(sheet, before)
                        }
                    }
                    visible.getOrNull(position + 1)?.let { after ->
                        Item(R.string.viewer_edit_move_right) {
                            ui.sheetMenu = null
                            ui.moveSheet(sheet, after)
                        }
                    }
                }
            }
        }
        if (!csv) {
            IconButton(onClick = ui::addSheet, modifier = Modifier.size(36.dp)) {
                Icon(EditIcons.Add, contentDescription = stringResource(R.string.viewer_edit_new_sheet))
            }
        }
    }
}

/**
 * The dialogs of the editor: the cell editor, why a file cannot be edited, unsaved changes (on leaving or when another
 * file waits to open), save notes, the save as format, sheet rename and delete, custom number format and colors.
 * zh-CN: 编辑器的对话框: 单元格编辑器, 文件无法编辑的原因, 未保存的改动 (退出时或有其他文件等待打开时), 保存提示, 另存为格式, 工作表重命名与删除,
 * 自定义数字格式与颜色.
 */
@Composable
internal fun EditDialogs(ui: EditUi) {
    val model = ui.model
    val create = rememberLauncherForActivityResult(CreateTyped()) { uri ->
        val format = ui.saving
        ui.saving = null
        if (uri == null || format == null) {
            ui.afterSave = null
            return@rememberLauncherForActivityResult
        }
        model.saveEditAs(uri, format, ui::handle)
    }

    ui.cell?.let { CellDialog(ui, it) }

    ui.chart?.let { ChartDialog(ui, it) }

    ui.blocked?.let { block ->
        AlertDialog(
            onDismissRequest = { ui.blocked = null },
            title = { Text(stringResource(R.string.viewer_edit_blocked_title)) },
            text = {
                Text(blockMessage(LocalResources.current, block))
            },
            confirmButton = { TextButton(onClick = { ui.blocked = null }) { Text(stringResource(R.string.viewer_edit_ok)) } },
        )
    }

    // Closing the viewer with unsaved changes (roadmap P12.5). zh-CN: 有未保存的改动时关闭查看器 (路线图 P12.5).
    if (ui.leaving) {
        UnsavedDialog(
            message = stringResource(R.string.viewer_edit_leave_message),
            onSave = {
                ui.leaving = false
                ui.afterSave = ui::closeNow
                ui.save()
            },
            onDiscard = {
                ui.leaving = false
                ui.closeNow()
            },
            onCancel = { ui.leaving = false },
        )
    }

    if (model.deferred != null) {
        UnsavedDialog(
            message = stringResource(R.string.viewer_edit_deferred_message),
            onSave = {
                ui.afterSave = { model.resolveDeferred(true) }
                ui.save()
            },
            onDiscard = { model.resolveDeferred(true) },
            onCancel = { model.resolveDeferred(false) },
        )
    }

    ui.odsLosses?.let { losses -> OdsOverwriteDialog(ui, losses) }

    ui.warnings?.let { warnings -> SaveWarningsDialog(warnings) { ui.warnings = null } }

    if (ui.formats) {
        val macros = ui.edit.state?.macros == true
        val choices = listOfNotNull(
            XlsxContract.FORMAT_XLSX,
            XlsxContract.FORMAT_XLSM.takeIf { macros },
            XlsxContract.FORMAT_XLS,
            XlsxContract.FORMAT_ODS,
            XlsxContract.FORMAT_CSV,
            XlsxContract.FORMAT_TSV,
        )
        AlertDialog(
            onDismissRequest = {
                ui.formats = false
                ui.afterSave = null
            },
            title = { Text(stringResource(R.string.viewer_edit_save_format)) },
            text = {
                Column {
                    choices.forEach { format ->
                        Text(
                            text = ".$format",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    ui.formats = false
                                    ui.saving = format
                                    val base = model.title?.let { if (it.contains('.')) it.substringBeforeLast('.') else it }
                                    create.launch(MIMES.getValue(format) to fileName(base, format))
                                }
                                .padding(vertical = 12.dp),
                        )
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = {
                    ui.formats = false
                    ui.afterSave = null
                }) { Text(stringResource(R.string.viewer_cancel)) }
            },
        )
    }

    ui.renaming?.let { sheet -> RenameDialog(ui, sheet) }

    ui.deleting?.let { sheet ->
        AlertDialog(
            onDismissRequest = { ui.deleting = null },
            title = { Text(stringResource(R.string.viewer_edit_delete_sheet)) },
            text = { Text(stringResource(R.string.viewer_edit_delete_sheet_confirm, sheet.name)) },
            confirmButton = {
                TextButton(onClick = {
                    ui.deleting = null
                    ui.deleteSheet(sheet)
                }) { Text(stringResource(R.string.viewer_edit_delete_sheet)) }
            },
            dismissButton = { TextButton(onClick = { ui.deleting = null }) { Text(stringResource(R.string.viewer_cancel)) } },
        )
    }

    ui.customFormat?.let { initial -> FormatDialog(ui, initial) }

    ui.color?.let { target -> ColorDialog(ui, target) }
}

/**
 * The notes of a save (roadmap appendix D Q188 (a)): each engine warning in the user's language through [SaveWarnings],
 * with the items of a list indented under it; a warning or item it does not know is shown as the engine wrote it.
 * zh-CN: 保存的提示 (路线图附录 D Q188 (a)): 每条引擎警告经 [SaveWarnings] 以用户的语言显示, 列表中的项目缩进列在其下; 不认识的警告或项目按引擎原文显示.
 */
@Composable
internal fun SaveWarningsDialog(warnings: List<String>, onDismiss: () -> Unit) {
    val resources = LocalResources.current
    val notes = remember(warnings, resources) { warnings.map { SaveWarnings.show(resources, it) } }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.viewer_edit_save_warnings_title)) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()).testTag(SAVE_WARNINGS_TAG),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                notes.forEach { note ->
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(note.line, style = MaterialTheme.typography.bodyMedium)
                        note.items.forEach { item -> Text(item, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(start = 12.dp)) }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.viewer_edit_ok)) } },
    )
}

/** The test tag of the notes in [SaveWarningsDialog]. zh-CN: [SaveWarningsDialog] 中提示列表的测试标签. */
internal const val SAVE_WARNINGS_TAG = "tally.edit.save_warnings"

/**
 * The question before the first overwrite of an ods (roadmap P7.5, D240, Q135 (a)): what the save loses, with "Save as"
 * as the default button, "Overwrite anyway" and cancel.
 * zh-CN: 第一次覆盖 ods 之前的询问 (路线图 P7.5, D240, Q135 (a)): 列出保存会丢失的内容, 默认按钮为 "另存为", 另有 "仍然覆盖" 与取消.
 */
@Composable
private fun OdsOverwriteDialog(ui: EditUi, losses: List<OdsOverwrite.Loss>) {
    AlertDialog(
        onDismissRequest = ui::cancelOds,
        title = { Text(stringResource(R.string.viewer_edit_ods_overwrite_title)) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(stringResource(R.string.viewer_edit_ods_overwrite_message))
                if (losses.isEmpty()) {
                    Text(stringResource(R.string.viewer_edit_ods_overwrite_none), style = MaterialTheme.typography.bodyMedium)
                } else {
                    Column(modifier = Modifier.padding(start = 8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        losses.forEach { loss ->
                            val name = OdsOverwrite.label(loss.kind)?.let { stringResource(it) } ?: loss.kind
                            Text(stringResource(R.string.viewer_edit_ods_loss_item, name, loss.count), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
                Text(stringResource(R.string.viewer_edit_ods_overwrite_once), style = MaterialTheme.typography.bodySmall)
            }
        },
        confirmButton = { TextButton(onClick = ui::saveOdsAs) { Text(stringResource(R.string.viewer_edit_save_as)) } },
        dismissButton = {
            Row {
                TextButton(onClick = ui::cancelOds) { Text(stringResource(R.string.viewer_cancel)) }
                TextButton(onClick = ui::overwriteOds) { Text(stringResource(R.string.viewer_edit_ods_overwrite_anyway)) }
            }
        },
    )
}

@Composable
private fun UnsavedDialog(message: String, onSave: () -> Unit, onDiscard: () -> Unit, onCancel: () -> Unit) {
    AlertDialog(
        onDismissRequest = onCancel,
        title = { Text(stringResource(R.string.viewer_edit_leave_title)) },
        text = { Text(message) },
        confirmButton = { TextButton(onClick = onSave) { Text(stringResource(R.string.viewer_edit_save)) } },
        dismissButton = {
            Row {
                TextButton(onClick = onDiscard) { Text(stringResource(R.string.viewer_edit_discard)) }
                TextButton(onClick = onCancel) { Text(stringResource(R.string.viewer_cancel)) }
            }
        },
    )
}

/**
 * The cell editor: the text (a formula starts with `=` and shows its result as typed), the prompt and the list of a
 * validation rule, a date picker for date cells, and the alert of a rule the value breaks.
 * zh-CN: 单元格编辑器: 文本 (以 `=` 开头的公式在输入时显示结果), 数据有效性规则的提示与列表, 日期单元格的日期选择器, 以及值违反规则时的警告.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CellDialog(ui: EditUi, cell: CellEdit) {
    val info = cell.info
    val rule = info.rule
    var value by remember(cell) { mutableStateOf(TextFieldValue(info.text, TextRange(info.text.length))) }
    var rejected by remember(cell) { mutableStateOf<EditSession.Rule?>(null) }
    var failed by remember(cell) { mutableStateOf<String?>(null) }
    var preview by remember(cell) { mutableStateOf<EditSession.Preview?>(null) }
    var picking by remember(cell) { mutableStateOf(false) }
    var listOpen by remember(cell) { mutableStateOf(false) }
    val focus = remember { FocusRequester() }
    val text = value.text

    LaunchedEffect(cell) {
        awaitFrame()
        runCatching { focus.requestFocus() }
    }
    LaunchedEffect(text) {
        rejected = null
        failed = null
        if (!text.startsWith("=") || text.length < 2) {
            preview = null
            return@LaunchedEffect
        }
        delay(PREVIEW_DELAY)
        ui.edit.preview(cell.sheet, cell.row, cell.column, text.substring(1)) { preview = it }
    }

    fun submit(allowWarning: Boolean) {
        ui.edit.setCell(cell.sheet, cell.row, cell.column, text, allowWarning) { result ->
            when (result) {
                is EditController.Result.Rejected -> rejected = result.rule
                is EditController.Result.Failed -> failed = ui.failure(result.error)
                else -> {
                    ui.cell = null
                    ui.handle(result)
                }
            }
        }
    }

    val warning = rejected?.takeIf { it.errorStyle != DataValidation.ErrorStyle.STOP }
    AlertDialog(
        onDismissRequest = { ui.cell = null },
        title = { Text(cell.address, style = MaterialTheme.typography.titleLarge.copy(textDirection = TextDirection.Ltr)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                rule?.prompt?.let { prompt ->
                    Text(
                        text = rule.promptTitle?.let { "$it: $prompt" } ?: prompt,
                        style = MaterialTheme.typography.bodySmall.copy(textDirection = TextDirection.Content),
                    )
                }
                OutlinedTextField(
                    value = value,
                    onValueChange = { value = it },
                    maxLines = 6,
                    isError = rejected != null || failed != null || preview is EditSession.Preview.Invalid,
                    textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Content),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focus),
                )
                when (val current = preview) {
                    is EditSession.Preview.Value -> Text(stringResource(R.string.viewer_edit_preview, current.text), style = MaterialTheme.typography.bodyMedium)
                    is EditSession.Preview.Invalid -> Text(
                        stringResource(R.string.viewer_edit_preview_invalid, current.message),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                    )
                    is EditSession.Preview.Unsupported -> Text(stringResource(R.string.viewer_edit_preview_unsupported), style = MaterialTheme.typography.bodyMedium)
                    null -> Unit
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    rule?.list?.takeIf { it.isNotEmpty() }?.let { items ->
                        Box {
                            TextButton(onClick = { listOpen = true }) { Text(stringResource(R.string.viewer_edit_choose)) }
                            DropdownMenu(expanded = listOpen, onDismissRequest = { listOpen = false }) {
                                items.forEach { item ->
                                    DropdownMenuItem(text = { Text(item, style = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Content)) }, onClick = {
                                        listOpen = false
                                        value = TextFieldValue(item, TextRange(item.length))
                                    })
                                }
                            }
                        }
                    }
                    if (info.dated) TextButton(onClick = { picking = true }) { Text(stringResource(R.string.viewer_edit_pick_date)) }
                }
                rejected?.let { broken ->
                    Text(
                        text = listOfNotNull(broken.errorTitle, broken.error ?: stringResource(R.string.viewer_edit_invalid_value)).joinToString(": "),
                        style = MaterialTheme.typography.bodyMedium.copy(textDirection = TextDirection.Content),
                        color = MaterialTheme.colorScheme.error,
                    )
                }
                failed?.let { Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = {
            if (warning != null) {
                TextButton(onClick = { submit(true) }) { Text(stringResource(R.string.viewer_edit_continue)) }
            } else {
                TextButton(onClick = { submit(false) }, enabled = preview !is EditSession.Preview.Invalid && rejected == null) {
                    Text(stringResource(R.string.viewer_edit_ok))
                }
            }
        },
        dismissButton = { TextButton(onClick = { ui.cell = null }) { Text(stringResource(R.string.viewer_cancel)) } },
    )

    if (picking) {
        val iso = remember { SimpleDateFormat(ISO_DATE, Locale.ROOT).apply { timeZone = TimeZone.getTimeZone("UTC") } }
        val initial = remember(cell) { runCatching { iso.parse(text.trim())?.time }.getOrNull() }
        val state = rememberDatePickerState(initialSelectedDateMillis = initial)
        DatePickerDialog(
            onDismissRequest = { picking = false },
            confirmButton = {
                TextButton(onClick = {
                    picking = false
                    state.selectedDateMillis?.let {
                        val date = iso.format(java.util.Date(it))
                        value = TextFieldValue(date, TextRange(date.length))
                    }
                }) { Text(stringResource(R.string.viewer_edit_ok)) }
            },
            dismissButton = { TextButton(onClick = { picking = false }) { Text(stringResource(R.string.viewer_cancel)) } },
        ) {
            DatePicker(state = state)
        }
    }
}

@Composable
private fun RenameDialog(ui: EditUi, sheet: ViewerSheet) {
    var name by remember(sheet) { mutableStateOf(TextFieldValue(sheet.name, TextRange(0, sheet.name.length))) }
    val focus = remember { FocusRequester() }
    val valid = ui.validSheetName(sheet, name.text.trim())
    val submit = {
        if (valid) {
            ui.renaming = null
            if (name.text.trim() != sheet.name) ui.renameSheet(sheet, name.text.trim())
        }
    }
    LaunchedEffect(sheet) {
        awaitFrame()
        runCatching { focus.requestFocus() }
    }
    AlertDialog(
        onDismissRequest = { ui.renaming = null },
        title = { Text(stringResource(R.string.viewer_edit_rename_sheet)) },
        text = {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text(stringResource(R.string.viewer_edit_sheet_name)) },
                singleLine = true,
                isError = !valid,
                supportingText = if (valid) null else {
                    { Text(stringResource(R.string.viewer_edit_sheet_name_invalid)) }
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { submit() }),
                modifier = Modifier.focusRequester(focus),
            )
        },
        confirmButton = { TextButton(onClick = submit, enabled = valid) { Text(stringResource(R.string.viewer_edit_ok)) } },
        dismissButton = { TextButton(onClick = { ui.renaming = null }) { Text(stringResource(R.string.viewer_cancel)) } },
    )
}

@Composable
private fun FormatDialog(ui: EditUi, initial: String) {
    var text by remember(initial) { mutableStateOf(initial) }
    var invalid by remember { mutableStateOf(false) }
    val submit = {
        if (ui.applyFormat(text.trim())) ui.customFormat = null else invalid = true
    }
    AlertDialog(
        onDismissRequest = { ui.customFormat = null },
        title = { Text(stringResource(R.string.viewer_edit_number_format)) },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = {
                    text = it
                    invalid = false
                },
                singleLine = true,
                isError = invalid,
                supportingText = if (invalid) {
                    { Text(stringResource(R.string.viewer_edit_format_invalid)) }
                } else {
                    null
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii, imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { submit() }),
                textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
            )
        },
        confirmButton = { TextButton(onClick = submit, enabled = text.isNotBlank()) { Text(stringResource(R.string.viewer_edit_ok)) } },
        dismissButton = { TextButton(onClick = { ui.customFormat = null }) { Text(stringResource(R.string.viewer_cancel)) } },
    )
}

/** The palette and a `#RRGGBB` field; the fill also offers "no fill". zh-CN: 调色板与 `#RRGGBB` 输入框; 填充色另有 "无填充". */
@Composable
private fun ColorDialog(ui: EditUi, target: ColorTarget) {
    var text by remember(target) { mutableStateOf("#") }
    val valid = text.length == 7 && text[0] == '#' && text.drop(1).all { Character.digit(it, 16) >= 0 }
    fun apply(color: String) {
        ui.color = null
        ui.applyStyle(if (target == ColorTarget.FONT) mapOf("font" to mapOf("color" to color)) else mapOf("fill" to color))
    }
    AlertDialog(
        onDismissRequest = { ui.color = null },
        title = { Text(stringResource(if (target == ColorTarget.FONT) R.string.viewer_edit_font_color else R.string.viewer_edit_fill_color)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                PALETTE.chunked(PALETTE_COLUMNS).forEach { line ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        line.forEach { rgb ->
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(Color(0xFF000000 or rgb.toLong()), CircleShape)
                                    .border(1.dp, MaterialTheme.colorScheme.outline, CircleShape)
                                    .clickable { apply(hex(rgb)) },
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it.take(7) },
                    label = { Text(stringResource(R.string.viewer_edit_custom_color)) },
                    singleLine = true,
                    isError = text.length > 1 && !valid,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii, imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { if (valid) apply(text.uppercase(Locale.ROOT)) }),
                    textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
                )
                if (target == ColorTarget.FILL) {
                    TextButton(onClick = { apply("none") }) { Text(stringResource(R.string.viewer_edit_no_fill)) }
                }
            }
        },
        confirmButton = { TextButton(onClick = { apply(text.uppercase(Locale.ROOT)) }, enabled = valid) { Text(stringResource(R.string.viewer_edit_ok)) } },
        dismissButton = { TextButton(onClick = { ui.color = null }) { Text(stringResource(R.string.viewer_cancel)) } },
    )
}

@Composable
private fun Item(text: Int, onClick: () -> Unit) {
    DropdownMenuItem(text = { Text(stringResource(text)) }, onClick = onClick)
}

@Composable
private fun Choice(text: Int, checked: Boolean, onClick: () -> Unit) {
    DropdownMenuItem(
        text = { Text(stringResource(text)) },
        trailingIcon = { if (checked) Icon(EditIcons.Done, contentDescription = null, modifier = Modifier.size(18.dp)) },
        onClick = onClick,
    )
}

@Composable
private fun Toggle(
    label: String,
    checked: Boolean,
    enabled: Boolean,
    description: Int,
    weight: FontWeight = FontWeight.Normal,
    italic: Boolean = false,
    underline: Boolean = false,
    onChange: (Boolean) -> Unit,
) {
    val name = stringResource(description)
    IconToggleButton(checked = checked, onCheckedChange = onChange, enabled = enabled) {
        Text(
            text = label,
            fontWeight = if (weight == FontWeight.Normal) FontWeight.Medium else weight,
            fontStyle = if (italic) FontStyle.Italic else FontStyle.Normal,
            textDecoration = if (underline) TextDecoration.Underline else null,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.semantics { contentDescription = name },
        )
    }
}

/** The number format presets with their format codes. zh-CN: 数字格式预设及其格式代码. */
private fun numberFormats(): List<Pair<Int, String>> = listOf(
    R.string.viewer_edit_format_general to "General",
    R.string.viewer_edit_format_number to "0.00",
    R.string.viewer_edit_format_thousands to "#,##0",
    R.string.viewer_edit_format_percent to "0.00%",
    R.string.viewer_edit_format_currency to currencyFormat(),
    R.string.viewer_edit_format_date to "yyyy-mm-dd",
    R.string.viewer_edit_format_time to "hh:mm:ss",
    R.string.viewer_edit_format_text to "@",
)

/** The currency format of the device's locale, `$` when it has none. zh-CN: 本机区域的货币格式, 没有货币时使用 `$`. */
private fun currencyFormat(): String {
    val symbol = runCatching { Currency.getInstance(Locale.getDefault()).getSymbol(Locale.getDefault()) }.getOrNull()?.takeIf { it.isNotBlank() } ?: "$"
    return "\"" + symbol.replace("\"", "") + "\"#,##0.00"
}

private fun hex(rgb: Int): String = "#" + String.format(Locale.ROOT, "%06X", rgb and 0xFFFFFF)

/** `ACTION_CREATE_DOCUMENT` with the MIME type and name given at launch. zh-CN: 启动时给出 MIME 类型与文件名的 `ACTION_CREATE_DOCUMENT`. */
private class CreateTyped : ActivityResultContract<Pair<String, String>, Uri?>() {

    override fun createIntent(context: Context, input: Pair<String, String>): Intent =
        Intent(Intent.ACTION_CREATE_DOCUMENT)
            .addCategory(Intent.CATEGORY_OPENABLE)
            .setType(input.first)
            .putExtra(Intent.EXTRA_TITLE, input.second)

    override fun parseResult(resultCode: Int, intent: Intent?): Uri? = if (resultCode == Activity.RESULT_OK) intent?.data else null

}

private const val MENU_ALIGN = "align"

private const val MENU_VALIGN = "valign"

private const val MENU_FORMAT = "format"

private const val MENU_BORDERS = "borders"

private const val PREVIEW_DELAY = 300L

private const val ISO_DATE = "yyyy-MM-dd"

private const val PALETTE_COLUMNS = 6

private val PALETTE = listOf(
    0x000000, 0x434343, 0x7F7F7F, 0xBFBFBF, 0xD9D9D9, 0xFFFFFF,
    0xC00000, 0xFF0000, 0xFFC000, 0xFFFF00, 0x92D050, 0x00B050,
    0x00B0F0, 0x0070C0, 0x002060, 0x7030A0, 0xF4B183, 0xBDD7EE,
)

private val ALIGN_ITEMS = listOf(
    "general" to R.string.viewer_edit_align_general,
    "left" to R.string.viewer_edit_align_left,
    "center" to R.string.viewer_edit_align_center,
    "right" to R.string.viewer_edit_align_right,
)

private val VALIGN_ITEMS = listOf(
    "top" to R.string.viewer_edit_valign_top,
    "middle" to R.string.viewer_edit_valign_middle,
    "bottom" to R.string.viewer_edit_valign_bottom,
)

private val MIMES = mapOf(
    XlsxContract.FORMAT_XLSX to "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
    XlsxContract.FORMAT_XLSM to "application/vnd.ms-excel.sheet.macroEnabled.12",
    XlsxContract.FORMAT_XLS to "application/vnd.ms-excel",
    XlsxContract.FORMAT_CSV to "text/csv",
    XlsxContract.FORMAT_TSV to "text/tab-separated-values",
    XlsxContract.FORMAT_ODS to "application/vnd.oasis.opendocument.spreadsheet",
)

/**
 * Why content cannot be edited, as the dialog of "Read-only mode" and the note of a csv beyond the whole load bounds
 * say it (roadmap P12.5, D465).
 * zh-CN: 内容无法编辑的原因, 用于 "只读模式" 的对话框与超出整份载入上限的 csv 的提示 (路线图 P12.5, D465).
 */
internal fun blockMessage(resources: Resources, block: EditLimits.Block): String = when (block) {
    EditLimits.Block.SESSION -> resources.getString(R.string.viewer_edit_blocked_session)
    EditLimits.Block.FILE_SIZE -> resources.getString(R.string.viewer_edit_blocked_size, (EditLimits.MAX_FILE_BYTES / (1024 * 1024)).toInt())
    EditLimits.Block.CELLS -> resources.getString(R.string.viewer_edit_blocked_cells)
    EditLimits.Block.PAGED -> resources.getString(R.string.viewer_edit_blocked_paged)
    EditLimits.Block.UNSUPPORTED -> resources.getString(R.string.viewer_edit_blocked_unsupported)
}

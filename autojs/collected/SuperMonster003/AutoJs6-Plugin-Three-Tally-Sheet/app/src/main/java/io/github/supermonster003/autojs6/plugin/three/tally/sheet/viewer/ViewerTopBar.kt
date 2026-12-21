package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.disabledIf
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditIcons
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditUi

/**
 * The top bar of the viewer (roadmap P12.5, P12.6, Q261 (a)): one bar whether the content can be changed or not. The
 * menu icon opening the drawer, the title (with `*` while there are unsaved changes, and the label of a result copy),
 * undo, redo and save while an editor holds the content, search, and the menu: go to cell, freeze panes, new sheet and
 * "Read-only mode". Saving as, exporting and closing are in the drawer. On a narrow screen search moves to the top of the
 * menu (D449).
 * zh-CN: 查看器的顶栏 (路线图 P12.5, P12.6, Q261 (a)): 内容能否修改都用同一个顶栏. 打开抽屉的面包图标, 标题 (有未保存的改动时带 `*`, 结果副本带标签),
 * 编辑器持有内容时的撤销, 重做与保存, 搜索, 以及菜单: 跳到单元格, 冻结窗格, 新建工作表与 "只读模式". 另存为, 导出与关闭在抽屉里. 窄屏时搜索移到
 * 菜单的第一项 (D449).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ViewerTopBar(
    model: ViewerViewModel,
    ui: EditUi,
    ready: Boolean,
    onDrawer: () -> Unit,
    onSearch: () -> Unit,
    onGoto: () -> Unit,
) {
    val document = model.document
    val edit = model.edit
    val state = edit.state
    val frame = document.frame
    var overflow by remember { mutableStateOf(false) }
    val narrow = with(LocalDensity.current) { LocalWindowInfo.current.containerSize.width.toDp() } < NARROW_DP.dp
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = onDrawer, modifier = Modifier.testTag(ViewerDrawer.TAG_OPEN_DRAWER)) { Icon(ViewerIcons.Menu, contentDescription = stringResource(R.string.viewer_drawer_open)) }
        },
        title = {
            Column {
                Text(
                    text = (if (state?.dirty == true) "* " else "") + model.title.orEmpty(),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.titleLarge.copy(textDirection = TextDirection.Content),
                )
                // A copy of a file manager result (appendix D Q70 (b)); the tag is a resource id for the host's flow test.
                // zh-CN: 文件管理器结果的副本 (附录 D Q70 (b)); 标签作为资源 id 供宿主流程测试查找.
                if (model.copy) {
                    Text(
                        text = stringResource(R.string.viewer_copy_label),
                        maxLines = 1,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.semantics { testTagsAsResourceId = true }.testTag(TAG_COPY_LABEL),
                    )
                }
            }
        },
        actions = {
            if (!ready || frame == null) return@TopAppBar
            if (state != null) {
                val editable = edit.editable
                IconButton(onClick = ui::undo, enabled = editable && state.canUndo) { Icon(EditIcons.Undo, contentDescription = stringResource(R.string.viewer_edit_undo)) }
                IconButton(onClick = ui::redo, enabled = editable && state.canRedo) { Icon(EditIcons.Redo, contentDescription = stringResource(R.string.viewer_edit_redo)) }
                IconButton(onClick = ui::save, enabled = state.dirty) { Icon(EditIcons.Save, contentDescription = stringResource(R.string.viewer_edit_save)) }
            }
            if (!narrow) IconButton(onClick = onSearch) { Icon(ViewerIcons.Search, contentDescription = stringResource(R.string.viewer_search)) }
            Box {
                IconButton(onClick = { overflow = true }) { Icon(ViewerIcons.More, contentDescription = stringResource(R.string.viewer_more)) }
                DropdownMenu(expanded = overflow, onDismissRequest = { overflow = false }) {
                    fun act(block: () -> Unit): () -> Unit = {
                        overflow = false
                        block()
                    }
                    if (narrow) Item(R.string.viewer_search, onClick = act(onSearch))
                    Item(R.string.viewer_goto, onClick = act(onGoto))
                    val frozen = frame.freezeRows > 0 || frame.freezeColumns > 0
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.viewer_freeze)) },
                        trailingIcon = { Checkbox(checked = frozen, onCheckedChange = null) },
                        onClick = act {
                            model.grid.selection = null
                            model.grid.anchor = null
                            document.setFreeze(!frozen)
                        },
                    )
                    if (edit.editable && state?.csv == false) Item(R.string.viewer_edit_new_sheet, onClick = act(ui::addSheet))
                    ReadOnlyItem(model, onClick = act(ui::toggleReadOnly))
                }
            }
        },
    )
}

/**
 * "Read-only mode" (roadmap P12.5, Q259 (a)): checked while the content is read-only; dimmed when it cannot be edited at
 * all, and a tap then tells why (the texts of `viewer_edit_blocked_*`).
 * zh-CN: "只读模式" (路线图 P12.5, Q259 (a)): 内容只读时勾选; 完全无法编辑时置灰, 点按说明原因 (`viewer_edit_blocked_*` 的文案).
 */
@Composable
internal fun ReadOnlyItem(model: ViewerViewModel, onClick: () -> Unit) {
    val edit = model.edit
    val locked = edit.block != null
    DropdownMenuItem(
        text = { Text(stringResource(R.string.viewer_read_only), color = LocalContentColor.current.disabledIf(locked)) },
        trailingIcon = { Checkbox(checked = model.readOnly, onCheckedChange = null, enabled = !locked) },
        onClick = onClick,
        modifier = Modifier.testTag(ViewerMenus.TAG_READ_ONLY),
    )
}

@Composable
private fun Item(text: Int, tag: String? = null, onClick: () -> Unit) {
    DropdownMenuItem(text = { Text(stringResource(text)) }, onClick = onClick, modifier = if (tag != null) Modifier.testTag(tag) else Modifier)
}

/** Test tags of the viewer's bars and menus. zh-CN: 查看器栏与菜单的测试标签. */
internal object ViewerMenus {

    const val TAG_READ_ONLY = "viewer.menu.read_only"

}

/** Narrower screens put search into the menu (D449). zh-CN: 更窄的屏幕把搜索放进菜单 (D449). */
private const val NARROW_DP = 400

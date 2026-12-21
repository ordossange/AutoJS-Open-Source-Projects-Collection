package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import java.io.File
import java.util.Locale

/**
 * What the drawer offers for the content shown (roadmap P12.6, D45x): a null action hides its item. A script session
 * cannot be switched to another file, so it has no "Open a spreadsheet", recent files or "Home"; a memory table saves as
 * a new xlsx or csv file instead of "Save as".
 * zh-CN: 抽屉为当前内容提供的项 (路线图 P12.6, D45x): 为 null 的动作隐藏对应的项. 脚本会话不能切换到别的文件, 所以没有 "打开表格", 最近文件与
 * "首页"; 内存表以 "另存为 xlsx / csv" 代替 "另存为".
 */
internal class DrawerActions(
    val saveAs: (() -> Unit)?,
    val saveTable: ((String) -> Unit)?,
    val export: (() -> Unit)?,
    val openSheet: (() -> Unit)?,
    val openRecent: ((File) -> Unit)?,
    val allRecents: () -> Unit,
    val home: (() -> Unit)?,
    val settings: () -> Unit,
    val exit: () -> Unit,
)

/**
 * The side drawer of the viewer (roadmap P12.6, Q261 (a), Q262 (a)): a header with the file name, its format and sheet
 * count and a read-only mark; "Save as" and "Export as image"; "Open a spreadsheet", the five latest recent files other
 * than the one shown and "All recent files"; "Home"; "Settings" and "Exit" stay at the bottom, side by side in one row.
 * It scrolls when the screen is low (landscape) and comes from the right in a right-to-left language.
 * zh-CN: 查看器的侧拉抽屉 (路线图 P12.6, Q261 (a), Q262 (a)): 头部为文件名, 格式与工作表数及只读标记; "另存为" 与 "导出为图片"; "打开表格", 除当前
 * 文件外最近的 5 个文件与 "全部最近文件"; "首页"; "设置" 与 "退出" 并排成一行固定在底部. 屏幕较矮 (横屏) 时可以滚动, 从右到左的语言中从右侧滑出.
 */
@Composable
internal fun ViewerDrawerSheet(model: ViewerViewModel, recents: List<File>, actions: DrawerActions) {
    ModalDrawerSheet(modifier = Modifier.testTag(ViewerDrawer.TAG)) {
        Column(modifier = Modifier.fillMaxHeight()) {
            Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                DrawerHeader(model)
                HorizontalDivider(modifier = Modifier.padding(horizontal = 28.dp, vertical = 8.dp))
                actions.saveAs?.let { Item(R.string.viewer_edit_save_as, R.drawable.ic_file_24, ViewerDrawer.TAG_SAVE_AS, it) }
                actions.saveTable?.let { save ->
                    Item(R.string.viewer_save_as_xlsx, R.drawable.ic_file_24, ViewerDrawer.TAG_SAVE_XLSX) { save("xlsx") }
                    Item(R.string.viewer_save_as_csv, R.drawable.ic_file_24, ViewerDrawer.TAG_SAVE_CSV) { save("csv") }
                }
                actions.export?.let { Item(R.string.viewer_export_image, R.drawable.ic_image_24, ViewerExport.TAG_MENU, it) }
                if (actions.openSheet != null || actions.openRecent != null || actions.home != null) {
                    HorizontalDivider(modifier = Modifier.padding(horizontal = 28.dp, vertical = 8.dp))
                }
                actions.openSheet?.let { Item(R.string.home_open_sheet, R.drawable.ic_folder_open_24, ViewerDrawer.TAG_OPEN, it) }
                actions.openRecent?.let { open -> RecentSection(recents, open, actions.allRecents) }
                actions.home?.let { Item(R.string.viewer_drawer_home, R.drawable.ic_apps_24, ViewerDrawer.TAG_HOME, it) }
                Spacer(modifier = Modifier.height(8.dp))
            }
            HorizontalDivider(modifier = Modifier.padding(horizontal = 28.dp))
            Spacer(modifier = Modifier.height(8.dp))
            // One row, so a low (landscape) screen keeps room for the items above (E4 of batch 14, step 20).
            // zh-CN: 排成一行, 较矮 (横屏) 的屏幕上为上面的各项留出空间 (批次 14 的 E4 第 20 步).
            Row(modifier = Modifier.padding(horizontal = 12.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                BottomItem(R.string.settings_title, R.drawable.ic_settings_24, ViewerDrawer.TAG_SETTINGS, actions.settings)
                BottomItem(R.string.viewer_drawer_exit, R.drawable.ic_close_24, ViewerDrawer.TAG_EXIT, actions.exit)
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

/**
 * The file name, then its format and sheet count, and "Read-only" while the content cannot be changed.
 * zh-CN: 文件名, 其下为格式与工作表数, 内容不能修改时带 "只读".
 */
@Composable
private fun DrawerHeader(model: ViewerViewModel) {
    val document = model.document
    val sheets = document.sheets.size
    val format = model.format?.uppercase(Locale.ROOT)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 28.dp, end = 16.dp, top = 24.dp, bottom = 8.dp)
            .semantics(mergeDescendants = true) { heading() }
            .testTag(ViewerDrawer.TAG_HEADER),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = model.title.orEmpty(),
            style = MaterialTheme.typography.titleMedium.copy(textDirection = TextDirection.Content),
            maxLines = 2,
            overflow = TextOverflow.MiddleEllipsis,
        )
        val summary = when {
            format != null && sheets > 0 -> pluralStringResource(R.plurals.wizard_input_sheets, sheets, format, sheets)
            else -> format
        }
        if (summary != null) {
            Text(summary, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        val marks = listOfNotNull(
            stringResource(R.string.viewer_drawer_read_only).takeIf { model.readOnly },
            stringResource(R.string.viewer_copy_label).takeIf { model.copy },
        )
        if (marks.isNotEmpty()) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                marks.forEach { mark ->
                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.small) {
                        Text(
                            mark,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        )
                    }
                }
            }
        }
    }
}

/**
 * "Recent files": the five latest ones other than the file shown, then "All recent files" while there is any.
 * zh-CN: "最近文件": 除当前文件外最近的 5 个, 有最近文件时其后为 "全部最近文件".
 */
@Composable
private fun RecentSection(recents: List<File>, open: (File) -> Unit, all: () -> Unit) {
    Text(
        text = stringResource(R.string.home_recent),
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(start = 28.dp, end = 16.dp, top = 12.dp, bottom = 4.dp).semantics { heading() },
    )
    if (recents.isEmpty()) {
        Text(
            text = stringResource(R.string.viewer_drawer_recent_none),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 28.dp, vertical = 8.dp).testTag(ViewerDrawer.TAG_RECENT_NONE),
        )
        return
    }
    recents.take(ViewerDrawer.RECENT_SHOWN).forEachIndexed { index, file ->
        NavigationDrawerItem(
            label = {
                Column {
                    Text(file.name, style = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Content), maxLines = 1, overflow = TextOverflow.MiddleEllipsis)
                    Text(
                        file.parent.orEmpty(),
                        style = MaterialTheme.typography.bodySmall.copy(textDirection = TextDirection.Content),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.MiddleEllipsis,
                    )
                }
            },
            icon = { Icon(painterResource(R.drawable.ic_table_24), contentDescription = null) },
            selected = false,
            onClick = { open(file) },
            modifier = Modifier.padding(horizontal = 12.dp).heightIn(min = 56.dp).testTag("${ViewerDrawer.TAG_RECENT}.$index"),
        )
    }
    Item(R.string.viewer_drawer_all_recent, R.drawable.ic_history_24, ViewerDrawer.TAG_ALL_RECENT, all)
}

@Composable
private fun Item(@StringRes text: Int, @DrawableRes icon: Int, tag: String, onClick: () -> Unit) {
    NavigationDrawerItem(
        label = { Text(stringResource(text)) },
        icon = { Icon(painterResource(icon), contentDescription = null) },
        selected = false,
        onClick = onClick,
        modifier = Modifier.padding(horizontal = 12.dp).testTag(tag),
    )
}

/** "Settings" or "Exit": half of the bottom row. zh-CN: "设置" 或 "退出": 底部一行的一半. */
@Composable
private fun RowScope.BottomItem(@StringRes text: Int, @DrawableRes icon: Int, tag: String, onClick: () -> Unit) {
    NavigationDrawerItem(
        label = { Text(stringResource(text), maxLines = 1, overflow = TextOverflow.Ellipsis) },
        icon = { Icon(painterResource(icon), contentDescription = null) },
        selected = false,
        onClick = onClick,
        modifier = Modifier.weight(1f).testTag(tag),
    )
}

/**
 * "All recent files" (Q262 (a)): up to 20 files, each can be opened or removed, and the list can be cleared.
 * zh-CN: "全部最近文件" (Q262 (a)): 最多 20 个文件, 每个都可以打开或移除, 也可以清空列表.
 */
@Composable
internal fun RecentFilesDialog(recents: List<File>, onOpen: (File) -> Unit, onRemove: (File) -> Unit, onClear: () -> Unit, onDismiss: () -> Unit) {
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.home_recent)) },
        text = {
            if (recents.isEmpty()) {
                Text(stringResource(R.string.viewer_drawer_recent_none), modifier = Modifier.testTag(ViewerDrawer.TAG_RECENT_DIALOG_NONE))
            } else {
                LazyColumn(modifier = Modifier.testTag(ViewerDrawer.TAG_RECENT_LIST)) {
                    items(recents, key = { it.absolutePath }) { file ->
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                            TextButton(onClick = { onOpen(file) }, modifier = Modifier.weight(1f).testTag("${ViewerDrawer.TAG_RECENT_LIST}.${file.name}")) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Text(file.name, style = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Content), maxLines = 1, overflow = TextOverflow.MiddleEllipsis)
                                    Text(
                                        file.parent.orEmpty(),
                                        style = MaterialTheme.typography.bodySmall.copy(textDirection = TextDirection.Content),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        overflow = TextOverflow.MiddleEllipsis,
                                    )
                                }
                            }
                            IconButton(onClick = { onRemove(file) }, modifier = Modifier.testTag("${ViewerDrawer.TAG_RECENT_LIST}.${file.name}.remove")) {
                                Icon(
                                    painterResource(R.drawable.ic_close_24),
                                    contentDescription = stringResource(R.string.home_recent_remove, isolated(file.name, rtl)),
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss, modifier = Modifier.testTag(ViewerDrawer.TAG_RECENT_CLOSE)) { Text(stringResource(R.string.viewer_close)) } },
        dismissButton = {
            if (recents.isNotEmpty()) {
                TextButton(onClick = onClear, modifier = Modifier.testTag(ViewerDrawer.TAG_RECENT_CLEAR)) { Text(stringResource(R.string.home_recent_clear)) }
            }
        },
        modifier = Modifier.testTag(ViewerDrawer.TAG_RECENT_DIALOG),
    )
}

/** A file name inside a sentence of a right-to-left language, isolated (D421). zh-CN: 从右到左语言的句子里的文件名, 加以隔离 (D421). */
internal fun isolated(name: String, rtl: Boolean): String = if (rtl) "${Char(0x2068)}$name${Char(0x2069)}" else name

/** Test tags and limits of the drawer. zh-CN: 抽屉的测试标签与上限. */
internal object ViewerDrawer {

    const val TAG = "viewer.drawer"

    const val TAG_OPEN_DRAWER = "viewer.bar.drawer"

    const val TAG_HEADER = "viewer.drawer.header"

    const val TAG_SAVE_AS = "viewer.drawer.save_as"

    const val TAG_SAVE_XLSX = "viewer.drawer.save_xlsx"

    const val TAG_SAVE_CSV = "viewer.drawer.save_csv"

    const val TAG_OPEN = "viewer.drawer.open"

    const val TAG_RECENT = "viewer.drawer.recent"

    const val TAG_RECENT_NONE = "viewer.drawer.recent.none"

    const val TAG_RECENT_DIALOG_NONE = "viewer.recent.none"

    const val TAG_ALL_RECENT = "viewer.drawer.all_recent"

    const val TAG_HOME = "viewer.drawer.home"

    const val TAG_SETTINGS = "viewer.drawer.settings"

    const val TAG_EXIT = "viewer.drawer.exit"

    const val TAG_RECENT_DIALOG = "viewer.recent"

    const val TAG_RECENT_LIST = "viewer.recent.list"

    const val TAG_RECENT_CLEAR = "viewer.recent.clear"

    const val TAG_RECENT_CLOSE = "viewer.recent.close"

    /** Recent files listed in the drawer itself (Q262 (a)). zh-CN: 抽屉里直接列出的最近文件数 (Q262 (a)). */
    const val RECENT_SHOWN = 5

}

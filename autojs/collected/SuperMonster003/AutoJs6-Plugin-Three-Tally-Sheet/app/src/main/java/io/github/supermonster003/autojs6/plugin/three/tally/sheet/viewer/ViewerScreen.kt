package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.files.BrowseMode
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.files.FileBrowser
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.home.HomeActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.home.SettingsActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.RecentFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolboxFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.rememberStorageAccess
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditDialogs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditIcons
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditMenu
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditSheetTabs
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditUi
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.StyleToolbar
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.blockMessage
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridCell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridHit
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.PlacedFloat
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.TableGrid
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.Selectable
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.FloatKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSheet
import java.io.File
import java.util.Locale
import kotlin.math.max
import kotlin.math.roundToInt
import kotlinx.coroutines.android.awaitFrame
import kotlinx.coroutines.launch
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes

private class CellMenu(val hit: GridHit, val offset: Offset)

/** The menu of a long pressed picture (roadmap P8.4). zh-CN: 长按图片时的菜单 (路线图 P8.4). */
private class FloatMenu(val float: SheetFloat, val offset: Offset)

/**
 * Asks where to save a picture, with its own MIME type and file name (roadmap P8.4).
 * zh-CN: 询问图片的保存位置, 使用图片自己的 MIME 类型与文件名 (路线图 P8.4).
 */
private class CreatePicture : ActivityResultContract<SheetFloat, Uri?>() {

    override fun createIntent(context: Context, input: SheetFloat): Intent = Intent(Intent.ACTION_CREATE_DOCUMENT)
        .addCategory(Intent.CATEGORY_OPENABLE)
        .setType(input.mimeType)
        .putExtra(Intent.EXTRA_TITLE, input.fileName)

    override fun parseResult(resultCode: Int, intent: Intent?): Uri? = if (resultCode == Activity.RESULT_OK) intent?.data else null

}

private class TextDialog(val title: String, val body: String)

private class Bubble(val cell: CellRef, val author: String?, val text: String, val offset: Offset, val scrollX: Double, val scrollY: Double)

private class Jump(val sheet: Int, val ref: CellRef)

/**
 * The viewer screen (roadmap P3.1): the top bar ([ViewerTopBar]); the grid with the cell menu and comment bubbles; the
 * info bar of the selected cell or range; the sheet tabs (hidden sheets are not listed); the password dialog and the
 * failure page. A file that can be edited opens editable (roadmap P12.5): the style toolbar, the cell menu, the sheet
 * tabs and the editor dialogs come from the `edit` package. In "Read-only mode" and for content that cannot be edited
 * the grid keeps range selection, and the cell menu copies, shows formulas, links and comments and sorts the view.
 * zh-CN: 查看器界面 (路线图 P3.1): 顶栏 ([ViewerTopBar]); 网格及其单元格菜单与批注气泡; 选中单元格或区域的信息栏; 工作表标签 (不列出隐藏的工作表);
 * 密码对话框与失败页. 能编辑的文件打开后即可编辑 (路线图 P12.5): 样式工具栏, 单元格菜单, 工作表标签与编辑器对话框来自 `edit` 包. "只读模式" 下以及
 * 无法编辑的内容, 网格仍可选择区域, 单元格菜单可复制, 查看公式, 链接与批注, 并对视图排序.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
internal fun ViewerScreen(model: ViewerViewModel, onClose: () -> Unit) {
    val document = model.document
    val grid = model.grid
    val context = LocalContext.current
    val resources = LocalResources.current
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val phase = document.phase
    val frame = document.frame
    var searchOpen by rememberSaveable { mutableStateOf(false) }
    var query by rememberSaveable { mutableStateOf("") }
    var overflow by remember { mutableStateOf(false) }
    var gotoOpen by rememberSaveable { mutableStateOf(false) }
    // Roadmap P12.1: what the open document can be drawn as, and the selection the export dialog starts from.
    // zh-CN: 路线图 P12.1: 已打开的文档能否导出为图片, 以及导出对话框的初始选区.
    var exportKind by remember { mutableStateOf<ExportKind?>(null) }
    var exportOpen by remember { mutableStateOf(false) }
    var exportSelection by remember { mutableStateOf<CellRange?>(null) }
    var menu by remember { mutableStateOf<CellMenu?>(null) }
    var floatMenu by remember { mutableStateOf<FloatMenu?>(null) }
    var savingPicture by rememberSaveable { mutableStateOf(-1) }
    var textDialog by remember { mutableStateOf<TextDialog?>(null) }
    var bubble by remember { mutableStateOf<Bubble?>(null) }
    var pendingJump by remember { mutableStateOf<Jump?>(null) }
    var sortedNoted by rememberSaveable { mutableStateOf(false) }
    var pagedNoted by rememberSaveable { mutableStateOf(false) }
    var truncatedNoted by rememberSaveable { mutableStateOf(false) }
    val focus = remember { FocusRequester() }

    fun message(text: String) {
        scope.launch {
            snackbar.currentSnackbarData?.dismiss()
            snackbar.showSnackbar(text)
        }
    }

    val ui = remember(model) { EditUi(model, context, ::message, onClose) }
    // The content can be changed now (roadmap P12.5). zh-CN: 内容当前可以修改 (路线图 P12.5).
    val editing = model.edit.editable

    // Roadmap P12.6: the drawer, the plugin's file browser and the full list of recent files.
    // zh-CN: 路线图 P12.6: 抽屉, 插件自带的文件浏览器与完整的最近文件列表.
    val drawer = rememberDrawerState(DrawerValue.Closed)
    var browsing by rememberSaveable { mutableStateOf(false) }
    var allRecents by rememberSaveable { mutableStateOf(false) }
    var recentsVersion by remember { mutableIntStateOf(0) }
    val storage = rememberStorageAccess()
    val shownPath = model.shownPath
    val recents = remember(recentsVersion, drawer.isOpen, allRecents, storage.generation, shownPath) {
        RecentFiles.read(context).filter { it.absolutePath != shownPath }
    }
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) model.switchTo(uri, runCatching { context.contentResolver.getType(uri) }.getOrNull())
    }

    fun closeDrawer(then: () -> Unit) {
        scope.launch { drawer.close() }
        then()
    }

    // Roadmap P3.4: a memory table is saved as a new xlsx or csv file. zh-CN: 路线图 P3.4: 内存表另存为新的 xlsx 或 csv 文件.
    fun saved(ok: Boolean) = message(resources.getString(if (ok) R.string.viewer_saved else R.string.viewer_save_failed))
    val saveXlsx = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument(MIME_XLSX)) { uri ->
        if (uri != null) model.saveAs(uri, XlsxContract.FORMAT_XLSX, ::saved)
    }
    val saveCsv = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument(MIME_CSV)) { uri ->
        if (uri != null) model.saveAs(uri, XlsxContract.FORMAT_CSV, ::saved)
    }
    // Roadmap P8.4: a picture is saved with the bytes it has in the file. zh-CN: 路线图 P8.4: 图片按其在文件中的字节保存.
    val savePicture = rememberLauncherForActivityResult(CreatePicture()) { uri ->
        val float = document.frame?.floats?.firstOrNull { it.float.index == savingPicture }?.float
        savingPicture = -1
        if (uri != null && float != null) model.savePicture(uri, float, ::saved)
    }

    fun cellAt(row: Int, column: Int): GridCell? {
        val current = document.frame ?: return null
        return document.peek(current.sourceRow(row))?.cell(column)
    }

    fun copy(text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(resources.getString(R.string.viewer_copy), text))
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) message(resources.getString(R.string.viewer_copied))
    }

    fun jump(ref: CellRef) {
        document.reach(ref.row) { display ->
            val current = document.frame ?: return@reach
            if (display == null) {
                message(resources.getString(R.string.viewer_goto_beyond, ref.row))
                return@reach
            }
            val column = ref.column.coerceAtMost(max(1, current.columns))
            grid.frame = current
            grid.select(display, column)
            grid.reveal(display, column)
        }
    }

    /** Goes to `A1`, `Sheet2!A1` or `'My sheet'!A1:B2`; false when the text is not an address. zh-CN: 跳到 `A1`, `Sheet2!A1` 或 `'My sheet'!A1:B2`; 文本不是地址时返回 false. */
    fun goTo(text: String): Boolean {
        val current = document.frame ?: return false
        val address = parseAddress(text) ?: return false
        val ref = runCatching { Ranges.cell(address.second, current.limits) }.getOrNull() ?: return false
        val name = address.first
        if (name == null || name.equals(current.sheet.name, ignoreCase = true)) {
            jump(ref)
            return true
        }
        val sheet = document.sheets.firstOrNull { !it.hidden && it.name.equals(name, ignoreCase = true) } ?: return false
        pendingJump = Jump(sheet.index, ref)
        bubble = null
        grid.reset()
        document.selectSheet(sheet)
        return true
    }

    fun openLink(link: String) {
        if (link.startsWith("#")) {
            if (!goTo(link.substring(1))) message(resources.getString(R.string.viewer_link_failed))
            return
        }
        val uri = Uri.parse(link.trim())
        if (uri.scheme?.lowercase(Locale.ROOT) !in LINK_SCHEMES) {
            message(resources.getString(R.string.viewer_link_failed))
            return
        }
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, uri))
        } catch (_: ActivityNotFoundException) {
            message(resources.getString(R.string.viewer_link_failed))
        } catch (_: SecurityException) {
            message(resources.getString(R.string.viewer_link_failed))
        }
    }

    fun search(forward: Boolean) {
        if (query.isEmpty()) return
        document.search(query, grid.selection, forward) { found ->
            if (found == null) {
                message(resources.getString(R.string.viewer_search_not_found))
                return@search
            }
            document.frame?.let { grid.frame = it }
            bubble = null
            grid.select(found.row, found.column)
            grid.reveal(found.row, found.column)
        }
    }

    fun sortBy(column: Int, ascending: Boolean) {
        val limit = document.frame?.sortLimit ?: return
        document.sort(column, ascending) { sorted ->
            if (!sorted) {
                message(resources.getString(R.string.viewer_sort_too_many, limit))
                return@sort
            }
            grid.selection = null
            bubble = null
            val sortedFrame = document.frame
            if (sortedFrame != null && !sortedFrame.complete) {
                // Roadmap D174: a paged sheet sorts the rows read so far. zh-CN: 路线图 D174: 分页工作表只对已读入的行排序.
                message(resources.getString(R.string.viewer_sorted_loaded_note, sortedFrame.rows - sortedFrame.freezeRows))
            } else if (!sortedNoted) {
                sortedNoted = true
                message(resources.getString(R.string.viewer_sorted_note))
            }
        }
    }

    // Keyed on the phase too: the format and the memory flag of the document arrive with Ready, after the first frame.
    // zh-CN: 同时以阶段为键: 文档的格式与内存标志随 Ready 到达, 晚于第一帧.
    LaunchedEffect(frame, phase) {
        val current = frame ?: return@LaunchedEffect
        pendingJump?.let { if (it.sheet == current.sheet.index) {
            pendingJump = null
            jump(it.ref)
        } }
        if (current.truncated && !truncatedNoted) {
            // Roadmap D110: a csv beyond the sheet limits shows its first rows. zh-CN: 路线图 D110: 超出工作表上限的 csv 显示前面的行.
            truncatedNoted = true
            message(resources.getString(R.string.viewer_truncated_note, current.rows))
        } else if (phase == ViewerDocument.Phase.Ready && !current.styled && !document.memory && !pagedNoted) {
            pagedNoted = true
            // A csv or tsv beyond the whole load bounds opens read-only and says why (D465); others say they show values only.
            // zh-CN: 超出整份载入上限的 csv 或 tsv 以只读打开并说明原因 (D465); 其他文件说明只显示值.
            val why = model.edit.block
            val overBounds = document.format in TEXT_FORMATS && (why == EditLimits.Block.CELLS || why == EditLimits.Block.FILE_SIZE)
            message(if (overBounds) blockMessage(resources, why!!) else resources.getString(R.string.viewer_paged_note))
        }
    }

    LaunchedEffect(phase, frame?.generation) {
        exportKind = if (phase == ViewerDocument.Phase.Ready && frame != null) ViewerExport.kindOf(document) else null
    }

    LaunchedEffect(searchOpen) {
        if (!searchOpen) return@LaunchedEffect
        awaitFrame()
        runCatching { focus.requestFocus() }
    }

    val switchable = !model.scripted
    val drawerActions = DrawerActions(
        saveAs = if (model.edit.state != null) ({ closeDrawer { ui.formats = true } }) else null,
        saveTable = if (model.edit.state == null && document.memory) ({ format ->
            closeDrawer { if (format == "csv") saveCsv.launch(fileName(model.title, "csv")) else saveXlsx.launch(fileName(model.title, "xlsx")) }
        }) else null,
        export = if (exportKind != null) ({
            closeDrawer {
                exportSelection = grid.range()
                exportOpen = true
            }
        }) else null,
        openSheet = if (switchable) ({ closeDrawer { browsing = true } }) else null,
        openRecent = if (switchable) ({ file -> closeDrawer { model.switchTo(file) } }) else null,
        allRecents = { closeDrawer { allRecents = true } },
        // "Home" leaves this file for the toolbox home (D457). zh-CN: "首页" 离开当前文件, 回到工具箱首页 (D457).
        home = if (switchable) ({ closeDrawer { ui.exit { context.startActivity(Intent(context, HomeActivity::class.java)) } } }) else null,
        settings = { closeDrawer { context.startActivity(SettingsActivity.intent(context)) } },
        exit = { closeDrawer { ui.exit() } },
    )

    // Back closes the viewer, asking first about unsaved changes (roadmap P12.5). zh-CN: 返回键关闭查看器, 有未保存的改动时先询问 (路线图 P12.5).
    BackHandler(enabled = !searchOpen) { ui.exit() }

    BackHandler(enabled = searchOpen) { searchOpen = false }

    // Back closes the open drawer first (roadmap P12.6). zh-CN: 抽屉打开时返回键先关闭抽屉 (路线图 P12.6).
    BackHandler(enabled = drawer.isOpen) { scope.launch { drawer.close() } }

    ModalNavigationDrawer(
        drawerState = drawer,
        // Only the menu icon opens the drawer: a swipe from the edge would fight the grid's scrolling (D454).
        // zh-CN: 只有面包图标能打开抽屉: 从边缘滑出的手势会与网格的滚动冲突 (D454).
        gesturesEnabled = drawer.isOpen,
        drawerContent = { ViewerDrawerSheet(model, recents, drawerActions) },
    ) {
        Scaffold(
            topBar = {
                if (searchOpen) {
                    TopAppBar(
                        navigationIcon = {
                            IconButton(onClick = { searchOpen = false }) { Icon(ViewerIcons.Close, contentDescription = stringResource(R.string.viewer_cancel)) }
                        },
                        title = {
                            TextField(
                                value = query,
                                onValueChange = { query = it },
                                singleLine = true,
                                placeholder = { Text(stringResource(R.string.viewer_search_hint), maxLines = 1) },
                                suffix = document.matchCount?.takeIf { it.query == query && it.frame === frame }?.let { count ->
                                    {
                                        // Roadmap D175: the place of the match among all matches. zh-CN: 路线图 D175: 当前匹配项在全部匹配项中的位置.
                                        val description = stringResource(R.string.viewer_search_count_description, count.index, count.total)
                                        Text(
                                            stringResource(R.string.viewer_search_count, count.index, count.total),
                                            maxLines = 1,
                                            modifier = Modifier.semantics { contentDescription = description },
                                        )
                                    }
                                },
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                                keyboardActions = KeyboardActions(onSearch = { search(true) }),
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .focusRequester(focus),
                            )
                        },
                        actions = {
                            IconButton(onClick = { search(false) }) { Icon(ViewerIcons.Up, contentDescription = stringResource(R.string.viewer_search_previous)) }
                            IconButton(onClick = { search(true) }) { Icon(ViewerIcons.Down, contentDescription = stringResource(R.string.viewer_search_next)) }
                        },
                    )
                } else {
                    ViewerTopBar(
                        model = model,
                        ui = ui,
                        ready = phase == ViewerDocument.Phase.Ready,
                        onDrawer = { scope.launch { drawer.open() } },
                        onSearch = { searchOpen = true },
                        onGoto = { gotoOpen = true },
                    )
                }
            },
            snackbarHost = { SnackbarHost(snackbar) },
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
            ) {
                if (document.busy || document.loadingMore || model.edit.busy) {
                    // Turning "Read-only mode" off loads a csv whole with a known progress (D465). zh-CN: 关闭 "只读模式" 时 csv 整份载入, 进度已知 (D465).
                    val loaded = model.edit.progress
                    if (loaded != null) {
                        LinearProgressIndicator(progress = { loaded }, modifier = Modifier.fillMaxWidth())
                    } else {
                        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    }
                } else {
                    Spacer(modifier = Modifier.height(4.dp))
                }
                if (editing && phase == ViewerDocument.Phase.Ready && frame != null) StyleToolbar(ui)
                when (phase) {
                    is ViewerDocument.Phase.Failed -> FailurePane(phase.failure, onClose)
                    ViewerDocument.Phase.Ready -> if (frame != null) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                        ) {
                            if (frame.rows == 0 || frame.columns == 0) {
                                Text(
                                    text = stringResource(R.string.viewer_empty_sheet),
                                    modifier = Modifier.align(Alignment.Center),
                                    style = MaterialTheme.typography.bodyLarge,
                                )
                            } else {
                                TableGrid(
                                    document = document,
                                    frame = frame,
                                    state = grid,
                                    highlightRow = model.selectable == Selectable.ROW,
                                    onTap = { hit, offset, shift ->
                                        if (editing) {
                                            bubble = null
                                            val ref = (hit as? GridHit.Cell)?.let { CellRef(it.row, it.column) }
                                            val first = ref != null && !shift && (grid.selection != ref || grid.anchor != null)
                                            ui.tap(hit, offset, shift)
                                            // The tap that selects a cell shows its comment while editing too (roadmap P12.5).
                                            // zh-CN: 编辑时选中单元格的那次点按同样显示其批注 (路线图 P12.5).
                                            if (first && grid.selection == ref) {
                                                val cell = cellAt(ref.row, ref.column)
                                                val comment = cell?.comment
                                                if (comment != null) bubble = Bubble(ref, cell.commentAuthor, comment, offset, grid.scrollX, grid.scrollY)
                                            }
                                        } else when (hit) {
                                            is GridHit.Cell -> {
                                                val ref = CellRef(hit.row, hit.column)
                                                bubble = null
                                                if (shift && grid.selection != null) {
                                                    // Shift extends the range while read-only too (roadmap P12.5). zh-CN: 只读时 Shift 同样扩展所选区域 (路线图 P12.5).
                                                    grid.anchor = ref
                                                    return@TableGrid
                                                }
                                                val cell = cellAt(hit.row, hit.column)
                                                val again = grid.selection == ref && grid.anchor == null
                                                grid.select(hit.row, hit.column)
                                                model.reportSelection(hit.row, hit.column)
                                                val link = cell?.link
                                                val comment = cell?.comment
                                                if (again && link != null) {
                                                    openLink(link)
                                                } else if (comment != null) {
                                                    bubble = Bubble(ref, cell.commentAuthor, comment, offset, grid.scrollX, grid.scrollY)
                                                }
                                            }
                                            // A header selects its column or row; its menu (sort) opens on a long press (roadmap P12.5).
                                            // zh-CN: 点按标题选中整列或整行; 其菜单 (排序) 改为长按打开 (路线图 P12.5).
                                            is GridHit.ColumnHeader -> {
                                                bubble = null
                                                ui.selectColumn(frame, hit.column)
                                            }
                                            is GridHit.RowHeader -> {
                                                bubble = null
                                                ui.selectRow(frame, hit.row)
                                                model.reportSelection(hit.row, 1)
                                            }
                                        }
                                    },
                                    onLongPress = { hit, offset ->
                                        // The press already selected the cell or range. zh-CN: 按下时已选中单元格或区域.
                                        bubble = null
                                        menu = CellMenu(hit, offset)
                                    },
                                    modifier = Modifier.fillMaxSize().testTag(TAG_GRID),
                                    // Range selection works read-only too (roadmap P12.5, E4 A2). zh-CN: 只读时同样可以选择区域 (路线图 P12.5, E4 A2).
                                    editing = ui.gridEditing,
                                    shiftKeys = !searchOpen,
                                    onFloatTap = { _: PlacedFloat, _: Offset -> bubble = null },
                                    // Charts and editing keep the cell menu. zh-CN: 图表与编辑时仍用单元格菜单.
                                    onFloatLongPress = if (editing) null else { placed: PlacedFloat, offset: Offset ->
                                        bubble = null
                                        if (placed.float.kind == FloatKind.PICTURE) {
                                            floatMenu = FloatMenu(placed.float, offset)
                                        } else {
                                            grid.hit(offset.x, offset.y)?.let { hit ->
                                                if (hit is GridHit.Cell) grid.selection = CellRef(hit.row, hit.column)
                                                menu = CellMenu(hit, offset)
                                            }
                                        }
                                    },
                                )
                            }
                            if (!editing) floatMenu?.let { current ->
                                Box(modifier = Modifier.offset { IntOffset(current.offset.x.roundToInt(), current.offset.y.roundToInt()) }.size(0.dp)) {
                                    DropdownMenu(expanded = true, onDismissRequest = { floatMenu = null }) {
                                        MenuItem(R.string.viewer_save_picture) {
                                            floatMenu = null
                                            savingPicture = current.float.index
                                            savePicture.launch(current.float)
                                        }
                                    }
                                }
                            }
                            if (editing) menu?.let { current ->
                                Box(modifier = Modifier.offset { IntOffset(current.offset.x.roundToInt(), current.offset.y.roundToInt()) }.size(0.dp)) {
                                    DropdownMenu(expanded = true, onDismissRequest = { menu = null }) {
                                        EditMenu(ui = ui, hit = current.hit, dismiss = { menu = null })
                                        // A link or comment stays reachable while editing (roadmap P12.5). zh-CN: 编辑时仍可打开链接与查看批注 (路线图 P12.5).
                                        val hit = current.hit
                                        val cell = if (hit is GridHit.Cell) cellAt(hit.row, hit.column) else null
                                        if (cell?.link != null || cell?.comment != null) HorizontalDivider()
                                        cell?.link?.let { link ->
                                            MenuItem(R.string.viewer_open_link) {
                                                menu = null
                                                openLink(link)
                                            }
                                        }
                                        cell?.comment?.let { comment ->
                                            MenuItem(R.string.viewer_view_comment) {
                                                menu = null
                                                textDialog = TextDialog(cell.commentAuthor ?: resources.getString(R.string.viewer_comment), comment)
                                            }
                                        }
                                    }
                                }
                            }
                            if (!editing) menu?.let { current ->
                                Box(modifier = Modifier.offset { IntOffset(current.offset.x.roundToInt(), current.offset.y.roundToInt()) }.size(0.dp)) {
                                    DropdownMenu(expanded = true, onDismissRequest = { menu = null }) {
                                        val hit = current.hit
                                        val sortColumn = when (hit) {
                                            is GridHit.Cell -> hit.column
                                            is GridHit.ColumnHeader -> hit.column
                                            is GridHit.RowHeader -> null
                                        }
                                        val rowCells = when (hit) {
                                            is GridHit.Cell -> document.peek(frame.sourceRow(hit.row))
                                            is GridHit.RowHeader -> document.peek(frame.sourceRow(hit.row))
                                            is GridHit.ColumnHeader -> null
                                        }
                                        // Read-only content copies a selected range too (roadmap P12.5). zh-CN: 只读内容同样可以复制所选区域 (路线图 P12.5).
                                        val range = grid.range()
                                        if (range != null && range.cellCount > 1) {
                                            MenuItem(R.string.viewer_copy_range) {
                                                menu = null
                                                ui.copy()
                                            }
                                        }
                                        if (hit is GridHit.Cell) {
                                            val cell = rowCells?.cell(hit.column)
                                            MenuItem(R.string.viewer_copy_cell) {
                                                menu = null
                                                copy(cell?.text.orEmpty())
                                            }
                                            MenuItem(R.string.viewer_copy_row) {
                                                menu = null
                                                copy(rowCells?.tabText(frame.columns).orEmpty())
                                            }
                                            cell?.formula?.let { formula ->
                                                MenuItem(R.string.viewer_view_formula) {
                                                    menu = null
                                                    textDialog = TextDialog(resources.getString(R.string.viewer_formula), "=$formula")
                                                }
                                            }
                                            cell?.link?.let { link ->
                                                MenuItem(R.string.viewer_open_link) {
                                                    menu = null
                                                    openLink(link)
                                                }
                                            }
                                            cell?.comment?.let { comment ->
                                                MenuItem(R.string.viewer_view_comment) {
                                                    menu = null
                                                    val author = cell.commentAuthor
                                                    textDialog = TextDialog(author ?: resources.getString(R.string.viewer_comment), comment)
                                                }
                                            }
                                            HorizontalDivider()
                                        }
                                        if (hit is GridHit.RowHeader) {
                                            MenuItem(R.string.viewer_copy_row) {
                                                menu = null
                                                copy(rowCells?.tabText(frame.columns).orEmpty())
                                            }
                                        }
                                        if (sortColumn != null) {
                                            MenuItem(R.string.viewer_sort_ascending) {
                                                menu = null
                                                sortBy(sortColumn, true)
                                            }
                                            MenuItem(R.string.viewer_sort_descending) {
                                                menu = null
                                                sortBy(sortColumn, false)
                                            }
                                            if (frame.sorted) {
                                                MenuItem(R.string.viewer_sort_clear) {
                                                    menu = null
                                                    grid.selection = null
                                                    document.clearSort()
                                                }
                                            }
                                            // Widens a column that shows #### to its values, in the view only (roadmap D176).
                                            // zh-CN: 把显示 #### 的列加宽到能显示其值, 只改视图 (路线图 D176).
                                            MenuItem(R.string.viewer_edit_fit_width) {
                                                menu = null
                                                document.fitColumn(sortColumn)
                                            }
                                        }
                                    }
                                }
                            }
                            bubble?.let { current ->
                                if (grid.selection == current.cell && grid.scrollX == current.scrollX && grid.scrollY == current.scrollY) {
                                    CommentBubble(current) { bubble = null }
                                }
                            }
                        }
                        InfoBar(model, frame, ::openLink, onEdit = if (editing) ui::openCell else null)
                        if (editing) {
                            EditSheetTabs(ui) { sheet ->
                                bubble = null
                                grid.reset()
                                document.selectSheet(sheet)
                            }
                        } else {
                            SheetTabs(model) { sheet ->
                                bubble = null
                                grid.reset()
                                document.selectSheet(sheet)
                            }
                        }
                    }
                    else -> LoadingPane(model.edit.progress)
                }
            }
        }
    }

    (phase as? ViewerDocument.Phase.Password)?.let { password ->
        PasswordDialog(password.wrong, onSubmit = model::submitPassword, onCancel = onClose)
    }

    val exportFrame = frame
    val kind = exportKind
    if (exportOpen && exportFrame != null && kind != null) {
        ExportImageDialog(
            document, exportFrame, kind, exportSelection, model.title ?: exportFrame.sheet.name, model.scriptInput(exportFrame.sheet.name),
            unsaved = model.edit.state?.dirty == true,
            onDismiss = { exportOpen = false },
        )
    }

    if (gotoOpen) {
        GotoDialog(onDismiss = { gotoOpen = false }, onGo = { text ->
            goTo(text).also { if (it) gotoOpen = false }
        })
    }

    textDialog?.let { current ->
        AlertDialog(
            onDismissRequest = { textDialog = null },
            title = { Text(current.title, style = MaterialTheme.typography.titleLarge.copy(textDirection = TextDirection.Content)) },
            text = { SelectionContainer { Text(current.body, style = MaterialTheme.typography.bodyMedium.copy(textDirection = TextDirection.Content)) } },
            confirmButton = { TextButton(onClick = { textDialog = null }) { Text(stringResource(R.string.viewer_close)) } },
            dismissButton = {
                TextButton(onClick = {
                    copy(current.body)
                    textDialog = null
                }) { Text(stringResource(R.string.viewer_copy)) }
            },
        )
    }

    if (allRecents) {
        RecentFilesDialog(
            recents = recents,
            onOpen = { file ->
                allRecents = false
                model.switchTo(file)
            },
            onRemove = { file ->
                RecentFiles.remove(context, file)
                recentsVersion++
            },
            onClear = {
                RecentFiles.clear(context)
                recentsVersion++
            },
            onDismiss = { allRecents = false },
        )
    }

    EditDialogs(ui)

    if (browsing) {
        FileBrowser(
            mode = BrowseMode.SHEET,
            title = stringResource(R.string.home_open_sheet),
            onDismiss = { browsing = false },
            onPick = { files ->
                browsing = false
                files.firstOrNull()?.let(model::switchTo)
            },
            start = model.shownPath?.let { File(it).parentFile } ?: recents.firstOrNull()?.parentFile,
            onSystemPicker = {
                browsing = false
                runCatching { pick.launch(ToolboxFiles.PICKER_TYPES) }
            },
            onRequestAccess = storage.request,
            accessGeneration = storage.generation,
        )
    }
}

@Composable
private fun MenuItem(text: Int, onClick: () -> Unit) {
    DropdownMenuItem(text = { Text(stringResource(text)) }, onClick = onClick)
}

/**
 * The address and content of the selected cell (a formula cell shows its value and its formula), the address of a
 * selected range (roadmap P12.5); while editing ([onEdit]), a tap opens the cell editor.
 * zh-CN: 选中单元格的地址与内容 (公式单元格显示值与公式), 选中区域时显示区域地址 (路线图 P12.5); 编辑时 ([onEdit]) 点按打开单元格编辑器.
 */
@Composable
private fun InfoBar(model: ViewerViewModel, frame: SheetFrame, onLink: (String) -> Unit, onEdit: (() -> Unit)? = null) {
    val document = model.document
    @Suppress("UNUSED_VARIABLE")
    val version = document.version
    val selection = model.grid.selection
    val sourceRow = selection?.let { frame.sourceRow(it.row) }
    val cell = if (selection != null && sourceRow != null) document.peek(sourceRow)?.cell(selection.column) else null
    // Without a selection the bar shows the used range (with "+" while a paged source has more rows to read).
    // zh-CN: 没有选择时显示已用区域 (分页源还有未读的行时带 "+").
    val range = model.grid.range()
    // The empty rows and columns of an editable grid (roadmap P12.5) are not part of the used range.
    // zh-CN: 可编辑网格追加的空行与空列 (路线图 P12.5) 不属于已用区域.
    val usedRows = frame.rows - if (frame.padded) PoiSource.EDIT_ROWS else 0
    val usedColumns = frame.columns - if (frame.padded) PoiSource.EDIT_COLUMNS else 0
    val address = when {
        // A sorted view shows the cell only: its rows are not a range of the sheet. zh-CN: 排序的视图只显示单元格: 其行不是工作表的一个区域.
        selection != null && sourceRow != null && range != null && range.cellCount > 1 && !frame.sorted -> range.toA1()
        selection != null && sourceRow != null -> Ranges.columnLetters(selection.column) + sourceRow
        usedRows > 0 && usedColumns > 0 -> "A1:" + Ranges.columnLetters(usedColumns) + usedRows + (if (frame.complete) "" else "+")
        else -> ""
    }
    // A formula cell shows its value and then its formula dimmed, so a value shown as #### can be read here (roadmap D176).
    // zh-CN: 公式单元格先显示值, 再以浅色显示公式, 网格中显示为 #### 的值也能在这里看到 (路线图 D176).
    val formula = cell?.formula
    val value = cell?.text.orEmpty()
    val dimmed = MaterialTheme.colorScheme.onSurfaceVariant
    val content = buildAnnotatedString {
        append(value)
        if (formula != null) {
            if (value.isNotEmpty()) append("  ")
            pushStyle(SpanStyle(color = dimmed))
            append("=$formula")
            pop()
        }
    }
    Surface(
        tonalElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onEdit != null && selection != null) Modifier.clickable(onClick = onEdit) else Modifier),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = address,
                modifier = Modifier.widthIn(min = 48.dp),
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Medium, textDirection = TextDirection.Ltr),
                maxLines = 1,
            )
            Text(
                text = content,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyMedium.copy(textDirection = TextDirection.Content),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            val link = cell?.link
            if (link != null) {
                IconButton(onClick = { onLink(link) }, modifier = Modifier.size(32.dp)) {
                    Icon(ViewerIcons.Link, contentDescription = stringResource(R.string.viewer_open_link))
                }
            } else {
                Spacer(modifier = Modifier.size(32.dp))
            }
        }
    }
}

/** Tabs of the visible sheets, shown when there is more than one. zh-CN: 可见工作表的标签, 多于一个时显示. */
@Composable
private fun SheetTabs(model: ViewerViewModel, onSelect: (ViewerSheet) -> Unit) {
    val document = model.document
    val visible = document.sheets.filter { !it.hidden }
    if (visible.size < 2) return
    val current = document.frame?.sheet?.index
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 8.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        visible.forEach { sheet ->
            FilterChip(
                selected = sheet.index == current,
                onClick = { if (sheet.index != current) onSelect(sheet) },
                label = { Text(sheet.name, maxLines = 1, style = MaterialTheme.typography.labelLarge.copy(textDirection = TextDirection.Content)) },
            )
        }
    }
}

@Composable
private fun CommentBubble(bubble: Bubble, onDismiss: () -> Unit) {
    val gap = with(LocalDensity.current) { 12.dp.roundToPx() }
    val position = remember(bubble) { BubblePosition(IntOffset(bubble.offset.x.roundToInt(), bubble.offset.y.roundToInt()), gap) }
    Popup(popupPositionProvider = position, onDismissRequest = onDismiss, properties = PopupProperties(focusable = false, dismissOnClickOutside = true)) {
        Surface(
            shape = MaterialTheme.shapes.medium,
            tonalElevation = 3.dp,
            shadowElevation = 4.dp,
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            modifier = Modifier.widthIn(max = 280.dp),
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                bubble.author?.let {
                    Text(it, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold, textDirection = TextDirection.Content))
                }
                Text(bubble.text, style = MaterialTheme.typography.bodyMedium.copy(textDirection = TextDirection.Content), maxLines = 12, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

/** Places the bubble below the touch, or above it when it does not fit. zh-CN: 把气泡放在触点下方, 放不下时放在上方. */
private class BubblePosition(private val point: IntOffset, private val gap: Int) : PopupPositionProvider {

    override fun calculatePosition(anchorBounds: IntRect, windowSize: IntSize, layoutDirection: LayoutDirection, popupContentSize: IntSize): IntOffset {
        val x = (anchorBounds.left + point.x - popupContentSize.width / 2).coerceIn(0, max(0, windowSize.width - popupContentSize.width))
        val below = anchorBounds.top + point.y + gap
        val y = if (below + popupContentSize.height <= windowSize.height) below else (anchorBounds.top + point.y - gap - popupContentSize.height).coerceAtLeast(0)
        return IntOffset(x, y)
    }

}

/**
 * "Opening file" with a spinner; a csv or tsv being loaded whole shows how far it is ([progress], D465). Back still
 * closes the viewer and stops the load.
 * zh-CN: "正在打开文件" 与转圈的进度指示; 正在整份载入的 csv 或 tsv 显示进度 ([progress], D465). 返回键仍可关闭查看器并停止载入.
 */
@Composable
private fun LoadingPane(progress: Float?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .testTag(TAG_LOADING),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (progress != null) CircularProgressIndicator(progress = { progress }) else CircularProgressIndicator()
        Spacer(modifier = Modifier.height(16.dp))
        Text(stringResource(R.string.viewer_loading), style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun FailurePane(failure: XlsxFailure, onClose: () -> Unit) {
    val message = when (failure.code) {
        XlsxErrorCodes.INVALID_FILE -> stringResource(R.string.viewer_error_invalid)
        XlsxErrorCodes.IO_ERROR -> stringResource(R.string.viewer_error_io)
        XlsxErrorCodes.LIMIT_EXCEEDED -> stringResource(R.string.viewer_error_limit)
        XlsxErrorCodes.UNSUPPORTED_FORMAT, XlsxErrorCodes.UNSUPPORTED -> stringResource(R.string.viewer_error_unsupported)
        else -> stringResource(R.string.viewer_error_other, failure.code)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(stringResource(R.string.viewer_error_title), style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
        Text(message, style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Center)
        Button(onClick = onClose) { Text(stringResource(R.string.viewer_close)) }
    }
}

@Composable
private fun PasswordDialog(wrong: Boolean, onSubmit: (String) -> Unit, onCancel: () -> Unit) {
    var text by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onCancel,
        title = { Text(stringResource(R.string.viewer_password_title)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(stringResource(R.string.viewer_password_message))
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text(stringResource(R.string.viewer_password_hint)) },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { if (text.isNotEmpty()) onSubmit(text) }),
                    isError = wrong,
                    supportingText = if (wrong) {
                        { Text(stringResource(R.string.viewer_password_wrong)) }
                    } else {
                        null
                    },
                )
            }
        },
        confirmButton = { TextButton(onClick = { onSubmit(text) }, enabled = text.isNotEmpty()) { Text(stringResource(R.string.viewer_open)) } },
        dismissButton = { TextButton(onClick = onCancel) { Text(stringResource(R.string.viewer_cancel)) } },
    )
}

@Composable
private fun GotoDialog(onDismiss: () -> Unit, onGo: (String) -> Boolean) {
    var text by rememberSaveable { mutableStateOf("") }
    var invalid by remember { mutableStateOf(false) }
    val submit = { invalid = !onGo(text.trim()) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.viewer_goto)) },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = {
                    text = it
                    invalid = false
                },
                placeholder = { Text(stringResource(R.string.viewer_goto_hint)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii, imeAction = ImeAction.Go),
                keyboardActions = KeyboardActions(onGo = { submit() }),
                isError = invalid,
                supportingText = if (invalid) {
                    { Text(stringResource(R.string.viewer_goto_invalid)) }
                } else {
                    null
                },
            )
        },
        confirmButton = { TextButton(onClick = submit, enabled = text.isNotBlank()) { Text(stringResource(R.string.viewer_goto)) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.viewer_cancel)) } },
    )
}

/**
 * Splits `Sheet!A1`, `'My sheet'!A1:B2` or `A1` into the sheet name (null when absent) and the first cell of the
 * reference without `$` marks.
 * zh-CN: 把 `Sheet!A1`, `'My sheet'!A1:B2` 或 `A1` 拆成工作表名 (没有时为 null) 与引用的第一个单元格 (去掉 `$` 标记).
 */
internal fun parseAddress(text: String): Pair<String?, String>? {
    val trimmed = text.trim()
    if (trimmed.isEmpty()) return null
    val bang = trimmed.lastIndexOf('!')
    val sheetPart = if (bang >= 0) trimmed.substring(0, bang).trim() else null
    val cell = (if (bang >= 0) trimmed.substring(bang + 1) else trimmed).substringBefore(':').replace("$", "").trim()
    if (cell.isEmpty()) return null
    val sheet = sheetPart?.let {
        if (it.length >= 2 && it.startsWith("'") && it.endsWith("'")) it.substring(1, it.length - 1).replace("''", "'") else it
    }
    if (sheet != null && sheet.isEmpty()) return null
    return sheet to cell
}

private val LINK_SCHEMES = setOf("http", "https", "mailto", "tel", "ftp")

private val TEXT_FORMATS = setOf(XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV)

private const val MIME_XLSX = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"

private const val MIME_CSV = "text/csv"

/** Test tag of the grid. zh-CN: 网格的测试标签. */
internal const val TAG_GRID = "viewer-grid"

/** The "Opening file" pane (D465). zh-CN: "正在打开文件" 界面 (D465). */
internal const val TAG_LOADING = "viewer-loading"

/** The label of a read-only result copy in the top bar. zh-CN: 顶栏中只读结果副本的标签. */
internal const val TAG_COPY_LABEL = "viewer-copy-label"

/** `/`, `:`, `*`, `?`, `"`, `<`, `>`, `|` and the backslash. zh-CN: `/`, `:`, `*`, `?`, `"`, `<`, `>`, `|` 与反斜杠. */
private val UNSAFE_NAME_CHARS: Set<Char> = setOf('/', ':', '*', '?', '"', '<', '>', '|', 92.toChar())

/**
 * The suggested name of a saved memory table: its title without characters file names cannot hold, else `table`.
 * zh-CN: 另存内存表时建议的文件名: 去掉文件名不能含有的字符后的标题, 否则为 `table`.
 */
internal fun fileName(title: String?, extension: String): String {
    val base = title?.map { if (it in UNSAFE_NAME_CHARS || it.isISOControl()) '_' else it }?.joinToString("")?.trim()?.take(100)
        ?.takeIf { it.isNotEmpty() } ?: "table"
    return "$base.$extension"
}

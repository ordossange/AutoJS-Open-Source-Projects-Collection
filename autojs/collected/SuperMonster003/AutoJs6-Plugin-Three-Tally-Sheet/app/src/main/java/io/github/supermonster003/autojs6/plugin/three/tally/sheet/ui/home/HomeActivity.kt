package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.BuildConfig
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.StandaloneActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.TallyScreen
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.SectionHeader
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.SettingsRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.TopBarAction
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.files.BrowseMode
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.files.FileBrowser
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.release.ReleaseHistoryAssets
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.release.ReleaseHistoryScreen
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.release.loadReleaseHistory
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.settings.SettingsScreen
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.RecentFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.TaskProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolTask
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolTasks
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolboxFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.WizardScreen
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.WizardViewModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.rememberStorageAccess
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.update.AppUpdateController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.update.AppUpdateStore
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.update.UpdateDialogs
import java.io.File

/**
 * The standalone toolbox (roadmap D41, P4.1, P4.2): one activity whose navigation graph holds the home screen (all
 * files access guide, the toolbox tasks, opening a spreadsheet, the five tools and the recent files), one wizard per
 * tool, the settings and the release history. Update results show over every destination. The launcher aliases of P0.3
 * all start it.
 * zh-CN: 独立工具箱 (路线图 D41, P4.1, P4.2): 一个 Activity, 其导航图包含首页 (所有文件访问引导, 工具箱任务, 打开表格, 五个工具与最近文件),
 * 每个工具一个向导, 设置与发行历史. 更新结果显示在任何目的地之上. P0.3 的启动器 alias 都启动它.
 */
class HomeActivity : StandaloneActivity() {

    private lateinit var updates: AppUpdateController

    private var settingsHolds = false

    /** The navigation of the current content; device tests read the destination through it. zh-CN: 当前内容的导航; 设备测试经它读取目的地. */
    internal var navigation: NavHostController? = null
        private set

    override fun onCreate(savedInstanceState: Bundle?) {
        updates = AppUpdateController(AppUpdateStore.of(this), BuildConfig.VERSION_CODE.toLong())
        super.onCreate(savedInstanceState)
    }

    override fun onDestroy() {
        if (isFinishing) updates.cancel()
        super.onDestroy()
    }

    // A settings dialog or an update dialog is not interrupted by an appearance change.
    // zh-CN: 设置对话框或更新对话框不因外观变化而被打断.
    override fun holdsAppearance(): Boolean = settingsHolds || updates.state != null

    @Composable
    override fun Content() {
        val navigation = rememberNavController().also { this.navigation = it }
        NavHost(navController = navigation, startDestination = ROUTE_HOME) {
            composable(ROUTE_HOME) {
                // The automatic update check, at most every 12 hours (roadmap D41). zh-CN: 自动更新检查, 每 12 小时至多一次 (路线图 D41).
                LaunchedEffect(Unit) { updates.checkAutomaticallyIfDue() }
                HomeScreen(
                    onSettings = { navigation.navigate(ROUTE_SETTINGS) { launchSingleTop = true } },
                    onTool = { kind -> navigation.navigate(toolRoute(kind)) { launchSingleTop = true } },
                )
            }
            composable(ROUTE_TOOL) { entry ->
                val kind = ToolKind.of(entry.arguments?.getString(ARG_KIND)) ?: ToolKind.CONVERT
                // The wizard lives as long as its back stack entry. zh-CN: 向导的生命周期与其返回栈条目一致.
                val model = remember(entry) { ViewModelProvider(entry)[WizardViewModel::class.java].also { it.init(kind) } }
                WizardScreen(model, onBack = dropUnlessResumed { navigation.popBackStack() })
            }
            composable(ROUTE_SETTINGS) {
                SettingsScreen(
                    activity = this@HomeActivity,
                    updates = updates,
                    onBack = dropUnlessResumed { navigation.popBackStack() },
                    onReleaseHistory = { navigation.navigate(ROUTE_HISTORY) { launchSingleTop = true } },
                    onHoldChange = { settingsHolds = it },
                )
            }
            composable(ROUTE_HISTORY) {
                val entries = remember { releaseHistory() }
                ReleaseHistoryScreen(entries, onBack = dropUnlessResumed { navigation.popBackStack() })
            }
        }
        UpdateDialogs(
            updates,
            onOpenRelease = { url -> runCatching { startActivity(Intent(Intent.ACTION_VIEW, url.toUri())) } },
            onReleaseHistory = { navigation.openOnce(ROUTE_HISTORY) },
        )
    }

    private fun releaseHistory() = loadReleaseHistory(ReleaseHistoryAssets.candidatesFor(resources.configuration.locales[0])) { path ->
        assets.open(path).use { it.readBytes().toString(Charsets.UTF_8) }
    }

    private fun NavHostController.openOnce(route: String) {
        if (currentBackStackEntry?.destination?.route != route) navigate(route) { launchSingleTop = true }
    }

    internal companion object {
        const val ROUTE_HOME = "home"
        const val ROUTE_SETTINGS = "settings"
        const val ROUTE_HISTORY = "history"
        const val ARG_KIND = "kind"
        const val ROUTE_TOOL = "tool/{$ARG_KIND}"

        fun toolRoute(kind: ToolKind) = "tool/${kind.id}"
    }

}

/**
 * The home screen: the all files access card while it is missing, the toolbox tasks until they are dismissed, opening a
 * spreadsheet (the plugin's file browser, with the system picker as the other way), the five tools, then the recent
 * files. The list reloads on every resume.
 * zh-CN: 首页: 缺少所有文件访问权限时显示授权卡片, 工具箱任务 (直到被移除), 打开表格 (插件自带的文件浏览器, 系统选择器为另一途径), 五个工具,
 * 然后是最近文件. 每次恢复时重新加载列表.
 */
@Composable
private fun HomeScreen(onSettings: () -> Unit, onTool: (ToolKind) -> Unit) {
    val context = LocalContext.current
    val storage = rememberStorageAccess()
    var browsing by rememberSaveable { mutableStateOf(false) }
    var reload by remember { mutableIntStateOf(0) }
    LifecycleResumeEffect(Unit) {
        reload++
        onPauseOrDispose { }
    }
    val recents = remember(reload, storage.generation) { RecentFiles.read(context) }
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) ToolboxFiles.openUriInViewer(context, uri)
    }

    if (browsing) {
        FileBrowser(
            mode = BrowseMode.SHEET,
            title = stringResource(R.string.home_open_sheet),
            onDismiss = { browsing = false },
            onPick = { files ->
                browsing = false
                files.firstOrNull()?.let { file ->
                    RecentFiles.add(context, file)
                    reload++
                    ToolboxFiles.openInViewer(context, file)
                }
            },
            start = recents.firstOrNull()?.parentFile,
            onSystemPicker = {
                browsing = false
                runCatching { pick.launch(ToolboxFiles.PICKER_TYPES) }
            },
            onRequestAccess = storage.request,
            accessGeneration = storage.generation,
        )
        return
    }

    TallyScreen(
        title = stringResource(R.string.app_name),
        actions = { TopBarAction(R.drawable.ic_settings_24, stringResource(R.string.settings_title), "tally.home.settings", onSettings) },
    ) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).testTag("tally.home")) {
            if (!storage.granted) {
                item(key = "storage") { StorageCard(storage.request) }
            }
            val tasks = ToolTasks.tasks.asReversed()
            if (tasks.isNotEmpty()) {
                item(key = "tasks-header") { SectionHeader(stringResource(R.string.home_tasks)) }
                items(tasks, key = { "task-${it.id}" }) { task ->
                    TaskCard(task, onDismiss = { ToolTasks.dismiss(context, task) })
                }
            }
            item(key = "open-header") { SectionHeader(stringResource(R.string.home_files)) }
            item(key = "open") {
                SettingsRow(
                    title = stringResource(R.string.home_open_sheet),
                    summary = stringResource(R.string.home_open_sheet_summary),
                    icon = R.drawable.ic_folder_open_24,
                    onClick = { browsing = true },
                    modifier = Modifier.testTag("tally.home.open"),
                )
            }
            item(key = "tools-header") { SectionHeader(stringResource(R.string.home_toolbox)) }
            items(ToolKind.entries, key = { "tool-${it.id}" }) { kind ->
                SettingsRow(
                    title = stringResource(kind.title),
                    summary = stringResource(kind.summary),
                    icon = kind.icon,
                    onClick = { onTool(kind) },
                    modifier = Modifier.testTag("tally.home.tool.${kind.id}"),
                )
            }
            item(key = "recent") {
                Row(verticalAlignment = Alignment.Bottom) {
                    SectionHeader(stringResource(R.string.home_recent), modifier = Modifier.weight(1f))
                    if (recents.isNotEmpty()) {
                        TextButton(
                            onClick = { RecentFiles.clear(context); reload++ },
                            modifier = Modifier.padding(end = 8.dp).testTag("tally.home.recent.clear"),
                        ) {
                            Text(stringResource(R.string.home_recent_clear))
                        }
                    }
                }
            }
            if (recents.isEmpty()) {
                item(key = "recent-empty") {
                    Text(
                        text = stringResource(R.string.home_recent_empty),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp).testTag("tally.home.recent.empty"),
                    )
                }
            }
            items(recents, key = { "recent-${it.absolutePath}" }) { file ->
                RecentRow(
                    file = file,
                    onOpen = {
                        RecentFiles.add(context, file)
                        reload++
                        ToolboxFiles.openInViewer(context, file)
                    },
                    onRemove = {
                        RecentFiles.remove(context, file)
                        reload++
                    },
                )
            }
            item(key = "end") { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun StorageCard(onGrant: () -> Unit) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).fillMaxWidth().testTag("tally.home.storage"),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(stringResource(R.string.home_storage_title), style = MaterialTheme.typography.titleSmall)
            Text(stringResource(R.string.home_storage_denied), style = MaterialTheme.typography.bodyMedium)
            Button(onClick = onGrant, modifier = Modifier.testTag("tally.home.storage.grant")) { Text(stringResource(R.string.home_storage_grant)) }
        }
    }
}

@Composable
private fun RecentRow(file: File, onOpen: () -> Unit, onRemove: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onOpen)
            .padding(start = 24.dp, end = 8.dp, top = 8.dp, bottom = 8.dp)
            .testTag("tally.home.recent.${file.name}"),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(painterResource(R.drawable.ic_table_24), contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(file.name, style = MaterialTheme.typography.bodyLarge, maxLines = 1, overflow = TextOverflow.MiddleEllipsis)
            Text(
                text = file.parent.orEmpty(),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.MiddleEllipsis,
            )
        }
        IconButton(onClick = onRemove, modifier = Modifier.testTag("tally.home.recent.${file.name}.remove")) {
            Icon(painterResource(R.drawable.ic_close_24), contentDescription = stringResource(R.string.home_recent_remove, file.name))
        }
    }
}

/**
 * A toolbox task on the home screen: the tool, the first input and the state; progress and cancel while it runs, open
 * (a single spreadsheet), share and dismiss when it ended.
 * zh-CN: 首页上的一个工具箱任务: 工具, 第一个输入与状态; 运行时显示进度与取消, 结束后可打开 (单个表格), 分享与移除.
 */
@Composable
private fun TaskCard(task: ToolTask, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val tag = "tally.home.task.${task.id}"
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = MaterialTheme.shapes.medium,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp).fillMaxWidth().testTag(tag),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(task.kind.icon), contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(24.dp))
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(stringResource(task.kind.title), style = MaterialTheme.typography.titleSmall)
                    val title = if (task.inputCount > 1) stringResource(R.string.home_task_inputs, task.title, task.inputCount - 1) else task.title
                    Text(title, style = MaterialTheme.typography.bodySmall, maxLines = 1, overflow = TextOverflow.MiddleEllipsis)
                }
            }
            when (val state = task.state) {
                ToolTask.State.Queued, ToolTask.State.Running -> {
                    Text(
                        stringResource(if (state == ToolTask.State.Queued) R.string.toolbox_task_queued else R.string.toolbox_task_running),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.testTag("$tag.state"),
                    )
                    TaskProgress(task)
                    Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                        TextButton(onClick = task::cancel, modifier = Modifier.testTag("$tag.cancel")) { Text(stringResource(R.string.ui_dialog_cancel)) }
                    }
                }
                is ToolTask.State.Done -> {
                    val result = state.result
                    Text(
                        stringResource(if (result.folder != null) R.string.toolbox_task_saved_folder else R.string.toolbox_task_saved, result.displayPath),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.testTag("$tag.state"),
                    )
                    result.removed?.let { Text(stringResource(R.string.toolbox_task_removed, it), style = MaterialTheme.typography.bodySmall) }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End), modifier = Modifier.fillMaxWidth()) {
                        TextButton(onClick = onDismiss, modifier = Modifier.testTag("$tag.dismiss")) { Text(stringResource(R.string.home_task_dismiss)) }
                        OutlinedButton(onClick = { ToolboxFiles.share(context, result.files) }, modifier = Modifier.testTag("$tag.share")) {
                            Text(stringResource(R.string.toolbox_task_share))
                        }
                        val sheet = result.files.singleOrNull()?.takeIf { ToolboxFiles.isSheet(it) }
                        if (sheet != null) {
                            Button(onClick = { ToolboxFiles.openInViewer(context, sheet) }, modifier = Modifier.testTag("$tag.open")) {
                                Text(stringResource(R.string.toolbox_task_open))
                            }
                        }
                    }
                }
                is ToolTask.State.Failed -> {
                    val failure = state.failure
                    Text(
                        stringResource(failure.message),
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (failure.cancelled) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.error,
                        modifier = Modifier.testTag("$tag.state"),
                    )
                    failure.details?.takeUnless { failure.cancelled }?.let {
                        Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 3, overflow = TextOverflow.Ellipsis)
                    }
                    Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                        TextButton(onClick = onDismiss, modifier = Modifier.testTag("$tag.dismiss")) { Text(stringResource(R.string.home_task_dismiss)) }
                    }
                }
            }
        }
    }
}

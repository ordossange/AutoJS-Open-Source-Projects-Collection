package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.settings

import android.os.Build
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDirection
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.BuildConfig
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingStore
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.ServerConfig
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.ServerSettingsStore
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.StandaloneActivity
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.AppearancePreferences
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.HostAppearanceReader
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.LauncherIconMode
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.LauncherIcons
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.appearance.ThemeColorValue
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.Choice
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.ChoiceDialog
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.DialogDefaults
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.Hairline
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.MessageDialog
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.MultiChoiceDialog
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.ProbeDialog
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.ProbeScreen
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.SectionHeader
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.SettingsRow
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.SwitchRow
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.ThemeColorDialog
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.copyToClipboard
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home.NotificationAccess
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home.rememberNotificationAccess
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.pairing.PairingAlerts
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.update.AppUpdateController
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.update.AppUpdateStore
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract
import java.util.Locale

private enum class SettingsDialog { LANGUAGE, DARK_MODE, THEME_COLOR, LAUNCHER_ICON, DAP_PORT, RELAY_PORT, SCOPE, TOKEN, IGNORED, LAN_CHECK }

/**
 * Q160 A (decision T175): what keeps the pairing question of a LAN computer from popping up on the phone.
 * zh-CN: Q160 A (决策 T175): 使局域网电脑的配对询问无法在手机上弹出的原因.
 */
internal enum class LanPairingIssue { NONE, NOTIFICATIONS_OFF, CHANNEL_OFF }

/**
 * Pure rules of the listener settings (roadmap P4.2, decision T147), covered by the JVM tests.
 * zh-CN: 监听设置的纯规则 (路线图 P4.2, 决策 T147), 由 JVM 测试覆盖.
 */
internal object ListenerSettingsRules {

    /** The port in [text], or the text resource of the problem. zh-CN: [text] 中的端口, 或问题的文字资源. */
    sealed interface PortInput {
        data class Valid(val port: Int) : PortInput
        data class Invalid(@param:StringRes val problem: Int) : PortInput
    }

    fun port(text: String, otherPort: Int): PortInput {
        val value = text.trim()
        if (value.isEmpty() || value.length > 5 || !value.all { it in '0'..'9' }) return PortInput.Invalid(R.string.settings_port_invalid)
        val port = value.toInt()
        if (port !in DebugAdapterContract.MIN_PORT..DebugAdapterContract.MAX_PORT) return PortInput.Invalid(R.string.settings_port_invalid)
        if (port == otherPort) return PortInput.Invalid(R.string.settings_port_same)
        return PortInput.Valid(port)
    }

    /**
     * Q160 A (decision T175): switching the listening scope from loopback to the LAN checks the notifications first;
     * other changes check nothing.
     * zh-CN: Q160 A (决策 T175): 监听范围从回环切到局域网时先检查通知; 其他修改不检查.
     */
    fun lanPairingIssue(previousScope: String, nextScope: String, notificationsGranted: Boolean, channelBlocked: Boolean): LanPairingIssue = when {
        nextScope != DebugAdapterContract.BIND_SCOPE_LAN || previousScope == DebugAdapterContract.BIND_SCOPE_LAN -> LanPairingIssue.NONE
        !notificationsGranted -> LanPairingIssue.NOTIFICATIONS_OFF
        channelBlocked -> LanPairingIssue.CHANNEL_OFF
        else -> LanPairingIssue.NONE
    }

}

/**
 * The settings destination (roadmap P4.2, decision T147, standalone settings specification): appearance (language,
 * night mode, theme color, launcher icon; the first three follow AutoJs6 by default, the language list also offers the
 * system language), the listener (DAP port, Node.js relay port, listening scope, token mode and the token; a change is
 * saved and applied at once, a running listener restarts on a new port, scope or token mode and the snackbar says so),
 * notifications and about (version, release history, the update check). [onHoldChange] tells the activity while a
 * dialog is open, so an appearance change does not recreate the screen under it.
 * zh-CN: 设置目的地 (路线图 P4.2, 决策 T147, 独立设置规范): 外观 (语言, 夜间模式, 主题色, 启动器图标; 前三项默认跟随 AutoJs6, 语言列表另有
 * "跟随系统"), 监听 (DAP 端口, Node.js 中继端口, 监听范围, 令牌模式与令牌; 修改后立即保存并生效, 端口, 范围或令牌模式变化时运行中的监听
 * 重启并以提示条告知), 通知与关于 (版本, 发行历史, 更新检查). 对话框打开期间经 [onHoldChange] 告知 Activity, 外观变化不会在其下重建界面.
 */
@Composable
internal fun SettingsScreen(
    activity: StandaloneActivity,
    updates: AppUpdateController,
    connected: Boolean,
    onApplyListener: (onDone: (Boolean) -> Unit) -> Unit,
    onRotateToken: (onDone: () -> Unit) -> Unit,
    onBack: () -> Unit,
    onReleaseHistory: () -> Unit,
    onHoldChange: (Boolean) -> Unit,
) {
    val snackbar = remember { SnackbarHostState() }
    var revision by remember { mutableIntStateOf(0) }
    var message by remember { mutableStateOf<String?>(null) }
    var dialog by rememberSaveable { mutableStateOf<SettingsDialog?>(null) }
    val notifications = rememberNotificationAccess()
    var fullScreenOff by remember { mutableStateOf(PairingAlerts.fullScreenNeedsGrant(activity)) }
    var channelOff by remember { mutableStateOf(PairingAlerts.channelBlocked(activity)) }
    LifecycleResumeEffect(Unit) {
        // Read again on return from the system settings. zh-CN: 从系统设置返回时重新读取.
        fullScreenOff = PairingAlerts.fullScreenNeedsGrant(activity)
        channelOff = PairingAlerts.channelBlocked(activity)
        onPauseOrDispose { }
    }
    LaunchedEffect(dialog) { onHoldChange(dialog != null) }
    DisposableEffect(Unit) { onDispose { onHoldChange(false) } }
    val pending = message
    LaunchedEffect(pending) {
        if (pending != null) {
            snackbar.showSnackbar(pending)
            message = null
        }
    }
    val listenerStore = remember { ServerSettingsStore(activity) }
    val listener = remember(revision) { listenerStore.load() }
    val saveListener: (ServerConfig) -> Unit = { next ->
        if (next != listenerStore.load()) {
            listenerStore.save(next)
            revision++
            onApplyListener { restarted ->
                message = activity.getString(if (restarted) R.string.settings_listener_restarted else R.string.settings_listener_saved)
            }
        }
    }

    val appearancePreferences = remember(revision) { AppearancePreferences.read(activity) }
    val labels = SettingsLabels(activity)
    ProbeScreen(title = stringResource(R.string.settings_title), onBack = onBack, snackbarHostState = snackbar) { padding ->
        key(revision) {
            Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).testTag("probe.settings")) {
                SectionHeader(stringResource(R.string.settings_appearance))
                SettingsRow(stringResource(R.string.settings_language), summary = labels.languageSummary(appearancePreferences.language), icon = R.drawable.ic_language_24,
                    onClick = { dialog = SettingsDialog.LANGUAGE }, modifier = Modifier.testTag("probe.settings.language"))
                Hairline()
                SettingsRow(stringResource(R.string.settings_night_mode), summary = labels.darkModeSummary(appearancePreferences.darkMode), icon = R.drawable.ic_dark_mode_24,
                    onClick = { dialog = SettingsDialog.DARK_MODE }, modifier = Modifier.testTag("probe.settings.night"))
                Hairline()
                SettingsRow(stringResource(R.string.settings_theme_color), summary = labels.colorSummary(appearancePreferences.color), icon = R.drawable.ic_palette_24,
                    onClick = { dialog = SettingsDialog.THEME_COLOR }, modifier = Modifier.testTag("probe.settings.color"))
                Hairline()
                SettingsRow(stringResource(R.string.settings_launcher_icon), summary = stringResource(iconLabel(LauncherIcons.current(activity))), icon = R.drawable.ic_apps_24,
                    onClick = { dialog = SettingsDialog.LAUNCHER_ICON }, modifier = Modifier.testTag("probe.settings.icon"))

                SectionHeader(stringResource(R.string.settings_listener))
                SettingsRow(stringResource(R.string.settings_dap_port), summary = stringResource(R.string.settings_port_summary, listener.dapPort, DebugAdapterContract.DEFAULT_DAP_PORT),
                    icon = R.drawable.ic_settings_ethernet_24, onClick = { dialog = SettingsDialog.DAP_PORT }, modifier = Modifier.testTag("probe.settings.dapPort"))
                Hairline()
                SettingsRow(stringResource(R.string.settings_relay_port), summary = stringResource(R.string.settings_relay_port_summary, listener.relayPort, DebugAdapterContract.DEFAULT_RELAY_PORT),
                    icon = R.drawable.ic_settings_ethernet_24, onClick = { dialog = SettingsDialog.RELAY_PORT }, modifier = Modifier.testTag("probe.settings.relayPort"))
                Hairline()
                SettingsRow(stringResource(R.string.settings_scope),
                    summary = stringResource(if (listener.bindScope == DebugAdapterContract.BIND_SCOPE_LAN) R.string.scope_lan else R.string.scope_loopback),
                    icon = R.drawable.ic_lan_24, onClick = { dialog = SettingsDialog.SCOPE }, modifier = Modifier.testTag("probe.settings.scope"))
                Hairline()
                SwitchRow(stringResource(R.string.settings_token_mode), listener.tokenMode, { on -> saveListener(listener.copy(tokenMode = on)) },
                    summary = stringResource(R.string.settings_token_mode_summary), icon = R.drawable.ic_lock_24, modifier = Modifier.testTag("probe.settings.tokenMode"))
                if (listener.tokenMode) {
                    Hairline()
                    SettingsRow(stringResource(R.string.settings_token), summary = stringResource(R.string.settings_token_summary), icon = R.drawable.ic_key_24,
                        onClick = { dialog = SettingsDialog.TOKEN }, modifier = Modifier.testTag("probe.settings.token"))
                }
                if (!connected) {
                    Text(
                        stringResource(R.string.settings_listener_offline),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                    )
                }

                SectionHeader(stringResource(R.string.settings_notifications))
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU || !notifications.granted) {
                    SettingsRow(stringResource(R.string.settings_notification_permission),
                        summary = stringResource(if (notifications.granted) R.string.settings_permission_granted else R.string.settings_notification_missing),
                        summaryColor = if (notifications.granted) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.error,
                        icon = R.drawable.ic_notifications_24, showChevron = !notifications.granted,
                        onClick = if (notifications.granted) null else notifications.request, modifier = Modifier.testTag("probe.settings.notificationPermission"))
                    Hairline()
                }
                SettingsRow(stringResource(R.string.settings_notification_channels), summary = stringResource(R.string.settings_notification_channels_summary),
                    icon = R.drawable.ic_notifications_24, onClick = { NotificationAccess.openSettings(activity) }, modifier = Modifier.testTag("probe.settings.notificationChannels"))
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                    // Q160 A (decision T173): Android 14+ lets the user turn full-screen notifications off.
                    // zh-CN: Q160 A (决策 T173): Android 14+ 上用户可以关闭全屏通知.
                    Hairline()
                    SettingsRow(stringResource(R.string.settings_full_screen),
                        summary = stringResource(if (fullScreenOff) R.string.settings_full_screen_off else R.string.settings_full_screen_on),
                        summaryColor = if (fullScreenOff) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                        icon = R.drawable.ic_notifications_24, showChevron = fullScreenOff,
                        onClick = if (fullScreenOff) ({ PairingAlerts.openFullScreenSettings(activity) }) else null, modifier = Modifier.testTag("probe.settings.fullScreen"))
                }

                SectionHeader(stringResource(R.string.settings_about))
                SettingsRow(stringResource(R.string.settings_version),
                    summary = stringResource(R.string.settings_version_value, BuildConfig.VERSION_NAME, BuildConfig.VERSION_CODE),
                    icon = R.drawable.ic_info_24, showChevron = false, modifier = Modifier.testTag("probe.settings.version"))
                Hairline()
                SettingsRow(stringResource(R.string.release_history), summary = stringResource(R.string.settings_release_history_summary), icon = R.drawable.ic_history_24,
                    onClick = onReleaseHistory, modifier = Modifier.testTag("probe.settings.releaseHistory"))
                Hairline()
                SettingsRow(stringResource(R.string.update_check), summary = stringResource(R.string.settings_update_summary), icon = R.drawable.ic_update_24,
                    onClick = updates::checkManually, modifier = Modifier.testTag("probe.settings.update"))
                Hairline()
                val store = remember { AppUpdateStore.of(activity) }
                var automatic by remember { mutableStateOf(store.automaticChecks) }
                SwitchRow(stringResource(R.string.update_automatic), automatic, { automatic = it; store.automaticChecks = it },
                    summary = stringResource(R.string.update_automatic_summary), icon = R.drawable.ic_refresh_24, modifier = Modifier.testTag("probe.settings.autoUpdate"))
                Hairline()
                val ignored = store.ignoredTags.size
                SettingsRow(stringResource(R.string.update_ignored),
                    summary = if (ignored == 0) stringResource(R.string.update_ignored_none) else stringResource(R.string.update_ignored_count, ignored),
                    icon = R.drawable.ic_close_24, enabled = ignored > 0, onClick = { dialog = SettingsDialog.IGNORED }, modifier = Modifier.testTag("probe.settings.ignored"))
                Spacer(Modifier.height(24.dp))
            }
        }
    }

    val close = { dialog = null }
    val saveAppearance: (AppearancePreferences) -> Unit = { next ->
        if (next != AppearancePreferences.read(activity)) {
            if (next.save(activity)) {
                revision++
                activity.applyAppearanceChange()
            } else {
                message = activity.getString(R.string.settings_save_failed)
            }
        }
    }
    when (dialog) {
        null -> Unit
        SettingsDialog.LANGUAGE -> {
            val current = AppearancePreferences.read(activity)
            ChoiceDialog(
                title = stringResource(R.string.settings_language),
                options = AppearancePreferences.LANGUAGES.map { Choice(labels.languageLabel(it), labels.followNote(it == AppearancePreferences.FOLLOW_HOST)) },
                selectedIndex = AppearancePreferences.LANGUAGES.indexOf(current.language).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index -> close(); saveAppearance(current.copy(language = AppearancePreferences.LANGUAGES[index])) },
                tag = "probe.dialog.language",
            )
        }
        SettingsDialog.DARK_MODE -> {
            val current = AppearancePreferences.read(activity)
            ChoiceDialog(
                title = stringResource(R.string.settings_night_mode),
                options = AppearancePreferences.DARK_MODES.map { Choice(labels.darkModeLabel(it), labels.followNote(it == AppearancePreferences.FOLLOW_HOST)) },
                selectedIndex = AppearancePreferences.DARK_MODES.indexOf(current.darkMode).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index -> close(); saveAppearance(current.copy(darkMode = AppearancePreferences.DARK_MODES[index])) },
                tag = "probe.dialog.night",
            )
        }
        SettingsDialog.THEME_COLOR -> {
            val current = AppearancePreferences.read(activity)
            ThemeColorDialog(
                currentColor = current.color,
                hostColor = HostAppearanceReader.cached(activity)?.primary ?: AppearancePreferences.DEFAULT_COLOR,
                onDismissRequest = close,
                onConfirm = { color -> close(); saveAppearance(current.copy(color = color)) },
            )
        }
        SettingsDialog.LAUNCHER_ICON -> ChoiceDialog(
            title = stringResource(R.string.settings_launcher_icon),
            options = LauncherIconMode.entries.map { mode ->
                Choice(stringResource(iconLabel(mode)), when (mode) {
                    LauncherIconMode.AUTO -> stringResource(R.string.launcher_icon_auto_note)
                    LauncherIconMode.TRANSPARENT -> stringResource(R.string.launcher_icon_transparent_note)
                    else -> null
                })
            },
            selectedIndex = LauncherIcons.current(activity).ordinal,
            onDismissRequest = close,
            onConfirm = { index ->
                close()
                val result = runCatching { LauncherIcons.select(activity, LauncherIconMode.entries[index]) }
                revision++
                message = activity.getString(if (result.isSuccess) R.string.launcher_icon_applied_note else R.string.launcher_icon_failed)
            },
            tag = "probe.dialog.icon",
        )
        SettingsDialog.DAP_PORT -> PortDialog(
            title = stringResource(R.string.settings_dap_port),
            message = stringResource(R.string.settings_dap_port_message),
            current = listener.dapPort,
            defaultPort = DebugAdapterContract.DEFAULT_DAP_PORT,
            otherPort = listener.relayPort,
            onDismissRequest = close,
            onConfirm = { port -> close(); saveListener(listener.copy(dapPort = port)) },
            tag = "probe.dialog.dapPort",
        )
        SettingsDialog.RELAY_PORT -> PortDialog(
            title = stringResource(R.string.settings_relay_port),
            message = stringResource(R.string.settings_relay_port_message),
            current = listener.relayPort,
            defaultPort = DebugAdapterContract.DEFAULT_RELAY_PORT,
            otherPort = listener.dapPort,
            onDismissRequest = close,
            onConfirm = { port -> close(); saveListener(listener.copy(relayPort = port)) },
            tag = "probe.dialog.relayPort",
        )
        SettingsDialog.SCOPE -> {
            val scopes = listOf(DebugAdapterContract.BIND_SCOPE_LOOPBACK, DebugAdapterContract.BIND_SCOPE_LAN)
            ChoiceDialog(
                title = stringResource(R.string.settings_scope),
                options = listOf(
                    Choice(stringResource(R.string.scope_loopback), stringResource(R.string.scope_loopback_note)),
                    Choice(stringResource(R.string.scope_lan), stringResource(R.string.scope_lan_note)),
                ),
                selectedIndex = scopes.indexOf(listener.bindScope).coerceAtLeast(0),
                onDismissRequest = close,
                onConfirm = { index ->
                    close()
                    val issue = ListenerSettingsRules.lanPairingIssue(listener.bindScope, scopes[index], notifications.granted, PairingAlerts.channelBlocked(activity))
                    saveListener(listener.copy(bindScope = scopes[index]))
                    if (scopes[index] == DebugAdapterContract.BIND_SCOPE_LAN) PairingAlerts.ensureChannel(activity)
                    if (issue != LanPairingIssue.NONE) dialog = SettingsDialog.LAN_CHECK
                },
                tag = "probe.dialog.scope",
            )
        }
        SettingsDialog.TOKEN -> TokenDialog(
            activity = activity,
            onRotate = onRotateToken,
            onCopied = { message = activity.getString(R.string.ui_copied) },
            onDismissRequest = close,
        )
        SettingsDialog.IGNORED -> {
            val store = AppUpdateStore.of(activity)
            val tags = store.ignoredTags.sorted()
            MultiChoiceDialog(
                title = stringResource(R.string.update_ignored),
                message = stringResource(R.string.update_ignored_message),
                options = tags.map { Choice(it) },
                selected = emptySet(),
                onDismissRequest = close,
                onConfirm = { chosen -> close(); store.stopIgnoring(chosen.map(tags::get)); revision++ },
                confirmText = stringResource(R.string.update_stop_ignoring),
                requireOne = true,
                tag = "probe.dialog.ignored",
            )
        }
        SettingsDialog.LAN_CHECK -> {
            val notificationsOff = !notifications.granted
            if (!notificationsOff && !channelOff) {
                // Fixed in the system settings meanwhile. zh-CN: 已在系统设置中解决.
                LaunchedEffect(Unit) { close() }
            } else {
                LanCheckDialog(
                    issue = if (notificationsOff) LanPairingIssue.NOTIFICATIONS_OFF else LanPairingIssue.CHANNEL_OFF,
                    onDismissRequest = close,
                    onConfirm = {
                        close()
                        if (notificationsOff) notifications.request() else PairingAlerts.openChannelSettings(activity)
                    },
                )
            }
        }
    }
}

/**
 * Q160 A (decision T175): shown after the listener switched to the LAN while the pairing question cannot pop up; "Allow"
 * asks for the notification permission (or opens the settings), "Open notification settings" the `dap_pairing` channel.
 * zh-CN: Q160 A (决策 T175): 监听切到局域网而配对询问无法弹出时显示; "允许" 请求通知权限 (或打开设置), "打开通知设置" 打开 `dap_pairing` 通道.
 */
@Composable
internal fun LanCheckDialog(issue: LanPairingIssue, onDismissRequest: () -> Unit, onConfirm: () -> Unit) {
    val channelOff = issue == LanPairingIssue.CHANNEL_OFF
    MessageDialog(
        title = stringResource(R.string.settings_lan_check_title),
        message = if (channelOff) {
            stringResource(R.string.settings_lan_check_channel, stringResource(R.string.pairing_channel_name))
        } else {
            stringResource(R.string.settings_lan_check_notifications)
        },
        onDismissRequest = onDismissRequest,
        onConfirm = onConfirm,
        confirmText = stringResource(if (channelOff) R.string.settings_lan_check_open else R.string.status_notifications_allow),
        dismissText = stringResource(R.string.update_later),
        tag = "probe.dialog.lanCheck",
    )
}

/**
 * A port with "select, then confirm": the draft is only checked while typing; confirm stays disabled until it is a
 * port in range that differs from [otherPort] (specification section 8).
 * zh-CN: "先输入后确定" 的端口: 输入时只检查草稿; 草稿是范围内且不同于 [otherPort] 的端口之前, 确定按钮保持禁用 (规范第 8 节).
 */
@Composable
private fun PortDialog(
    title: String,
    message: String,
    current: Int,
    defaultPort: Int,
    otherPort: Int,
    onDismissRequest: () -> Unit,
    onConfirm: (Int) -> Unit,
    tag: String,
) {
    var text by rememberSaveable { mutableStateOf(current.toString()) }
    val input = ListenerSettingsRules.port(text, otherPort)
    ProbeDialog(
        title = title,
        onDismissRequest = onDismissRequest,
        confirmText = stringResource(R.string.ui_dialog_confirm),
        onConfirm = { (input as? ListenerSettingsRules.PortInput.Valid)?.let { onConfirm(it.port) } },
        dismissText = stringResource(R.string.ui_dialog_cancel),
        confirmEnabled = input is ListenerSettingsRules.PortInput.Valid,
        neutralText = if (current != defaultPort) stringResource(R.string.settings_port_default, defaultPort) else null,
        onNeutral = if (current != defaultPort && defaultPort != otherPort) ({ onConfirm(defaultPort) }) else null,
        tag = tag,
    ) {
        Column(modifier = Modifier.padding(horizontal = DialogDefaults.contentPadding)) {
            Text(message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            OutlinedTextField(
                value = text,
                onValueChange = { text = it.filter { char -> char in '0'..'9' }.take(5) },
                label = { Text(stringResource(R.string.settings_port_input)) },
                isError = input is ListenerSettingsRules.PortInput.Invalid,
                supportingText = (input as? ListenerSettingsRules.PortInput.Invalid)?.let { invalid ->
                    { Text(stringResource(invalid.problem, DebugAdapterContract.MIN_PORT, DebugAdapterContract.MAX_PORT)) }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                textStyle = MaterialTheme.typography.bodyLarge.copy(fontFamily = FontFamily.Monospace, textDirection = TextDirection.Ltr),
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 8.dp).testTag("$tag.input"),
            )
        }
    }
}

/**
 * The pairing token of the token mode (roadmap P3.5, decision T147): shown in full, copied as sensitive, and replaced on
 * request (sessions already let in keep running, new connections need the new token).
 * zh-CN: 令牌模式的配对令牌 (路线图 P3.5, 决策 T147): 完整显示, 以敏感内容复制, 可按需更换 (已放行的会话继续, 新连接需要新令牌).
 */
@Composable
private fun TokenDialog(activity: StandaloneActivity, onRotate: (() -> Unit) -> Unit, onCopied: () -> Unit, onDismissRequest: () -> Unit) {
    val store = remember { PairingStore(activity) }
    var token by remember { mutableStateOf(store.token()) }
    var rotating by remember { mutableStateOf(false) }
    ProbeDialog(
        title = stringResource(R.string.settings_token),
        onDismissRequest = onDismissRequest,
        confirmText = stringResource(R.string.ui_copy),
        onConfirm = {
            if (copyToClipboard(activity, activity.getString(R.string.settings_token), token, sensitive = true)) onCopied()
            onDismissRequest()
        },
        dismissText = stringResource(R.string.ui_dialog_close),
        neutralText = stringResource(R.string.settings_token_rotate),
        onNeutral = {
            if (!rotating) {
                rotating = true
                onRotate {
                    token = store.token()
                    rotating = false
                }
            }
        },
        tag = "probe.dialog.token",
    ) {
        Column(modifier = Modifier.padding(horizontal = DialogDefaults.contentPadding)) {
            Text(stringResource(R.string.settings_token_message), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                token,
                style = MaterialTheme.typography.bodyLarge.copy(fontFamily = FontFamily.Monospace, textDirection = TextDirection.Ltr),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(vertical = 12.dp).testTag("probe.dialog.token.value"),
            )
        }
    }
}

/** Summaries and labels of the appearance rows. zh-CN: 外观各行的摘要与标签. */
private class SettingsLabels(private val activity: StandaloneActivity) {

    @Composable
    fun followNote(isFollow: Boolean): String? =
        if (isFollow && HostAppearanceReader.cached(activity) == null) stringResource(R.string.settings_follow_autojs6_unavailable) else null

    @Composable
    fun languageSummary(value: String): String = when (value) {
        AppearancePreferences.FOLLOW_HOST -> stringResource(R.string.settings_follow_autojs6_summary, languageLabel(activity.appearance.language))
        else -> languageLabel(value)
    }

    @Composable
    fun darkModeSummary(value: String): String = when (value) {
        AppearancePreferences.FOLLOW_HOST -> stringResource(
            R.string.settings_follow_autojs6_summary,
            stringResource(if (activity.appearance.dark) R.string.settings_dark_mode_dark else R.string.settings_dark_mode_light),
        )
        else -> darkModeLabel(value)
    }

    @Composable
    fun colorSummary(color: Int?): String =
        if (color == null) stringResource(R.string.settings_follow_autojs6_summary, ThemeColorValue.hex(activity.appearance.primary)) else ThemeColorValue.hex(color)

    @Composable
    fun languageLabel(value: String): String = when (value) {
        AppearancePreferences.FOLLOW_HOST -> stringResource(R.string.settings_follow_autojs6)
        AppearancePreferences.FOLLOW_SYSTEM -> stringResource(R.string.settings_follow_system)
        "zh-Hans" -> stringResource(R.string.settings_language_zh_hans)
        "zh-Hant-HK" -> stringResource(R.string.settings_language_zh_hant_hk)
        "zh-Hant-TW" -> stringResource(R.string.settings_language_zh_hant_tw)
        "en" -> stringResource(R.string.settings_language_en)
        "fr" -> stringResource(R.string.settings_language_fr)
        "es" -> stringResource(R.string.settings_language_es)
        "ja" -> stringResource(R.string.settings_language_ja)
        "ko" -> stringResource(R.string.settings_language_ko)
        "ru" -> stringResource(R.string.settings_language_ru)
        "ar" -> stringResource(R.string.settings_language_ar)
        else -> Locale.forLanguageTag(value).getDisplayName(Locale.forLanguageTag(value)).ifBlank { value }
    }

    @Composable
    fun darkModeLabel(value: String): String = when (value) {
        AppearancePreferences.FOLLOW_SYSTEM -> stringResource(R.string.settings_follow_system)
        AppearancePreferences.LIGHT -> stringResource(R.string.settings_dark_mode_light)
        AppearancePreferences.DARK -> stringResource(R.string.settings_dark_mode_dark)
        else -> stringResource(R.string.settings_follow_autojs6)
    }

}

@StringRes
private fun iconLabel(mode: LauncherIconMode): Int = when (mode) {
    LauncherIconMode.LIGHT -> R.string.launcher_icon_light
    LauncherIconMode.DARK -> R.string.launcher_icon_dark
    LauncherIconMode.AUTO -> R.string.launcher_icon_auto
    LauncherIconMode.TRANSPARENT -> R.string.launcher_icon_transparent
}

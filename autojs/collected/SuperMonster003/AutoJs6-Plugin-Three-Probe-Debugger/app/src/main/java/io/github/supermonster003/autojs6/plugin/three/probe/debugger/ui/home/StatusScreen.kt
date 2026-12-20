package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingAnswer
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairingRequest
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PauseSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.SessionSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.LocalProbePalette
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.CopyLine
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.Expandable
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.Hairline
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.KeyValue
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.KeyValueBlock
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.ProbeScreen
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.RowDefaults
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.SectionHeader
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.TopBarAction
import org.autojs.plugin.debug.adapter.api.DebugAdapterContract

/**
 * Everything the status page shows (roadmap P4.1, decision T146); [now] drives the countdown of a paused UI thread.
 * zh-CN: 状态页显示的全部内容 (路线图 P4.1, 决策 T146); [now] 用于暂停的界面线程的倒计时.
 */
internal data class StatusUiState(
    val host: HostPackage,
    val snapshot: RuntimeSnapshot?,
    val notificationsGranted: Boolean,
    val requiredHostVersion: Long,
    val requiredHostVersionName: String,
    val now: Long = System.currentTimeMillis(),
    val backgroundRestricted: Boolean = false,
    val phoneSystem: PhoneSystem = PhoneSystem.OTHER,
) {
    val problem: StatusProblem get() = StatusRules.problem(host, snapshot, requiredHostVersion)
}

/** What the status page asks its activity to do. zh-CN: 状态页请 Activity 执行的动作. */
internal class StatusActions(
    val onPaired: () -> Unit,
    val onSettings: () -> Unit,
    val onOpenAutoJs6: () -> Unit,
    val onGetAutoJs6: () -> Unit,
    val onAllowNotifications: () -> Unit,
    val onAppInfo: () -> Unit,
    val onContinue: (sessionId: Int, threadId: Int) -> Unit,
    val onCopy: (String) -> Unit,
    /** Q160 A (decision T174). zh-CN: Q160 A (决策 T174). */
    val onAnswerPairing: (requestId: Int, answer: PairingAnswer) -> Unit = { _, _ -> },
)

/**
 * The home destination (roadmap P4.1, decision T146): the service state with what to do when it is not running, the
 * listening details as an aligned block, how to connect (addresses, the QR code of the LAN address; USB, VSCode,
 * JetBrains and other clients folded), and the open debug sessions with the script, the transport and where a script
 * is paused. Without the notification permission (Android 13+) a hint comes first, and so does one while Android
 * restricts the plugin's background activity; how to keep the plugin running on this system is folded under the
 * service (roadmap P7.2). A LAN computer waiting for the phone comes before everything, with the three answers of the
 * notification (Q160 A, decision T174).
 * zh-CN: 首页目的地 (路线图 P4.1, 决策 T146): 服务状态及未运行时该怎么做, 对齐成块的监听信息, 连接方式 (地址, 局域网地址的二维码; USB, VSCode,
 * JetBrains 与其他客户端折叠), 以及打开的调试会话 (脚本, 通道与暂停位置). 没有通知权限 (Android 13+) 时首先显示提示, Android 限制插件后台活动时
 * 同样如此; 在本系统上如何保持插件运行折叠在服务一节下 (路线图 P7.2). 等待手机确认的局域网电脑排在最前, 带有通知里的三个回答
 * (Q160 A, 决策 T174).
 */
@Composable
internal fun StatusScreen(state: StatusUiState, actions: StatusActions, snackbar: SnackbarHostState? = null) {
    ProbeScreen(
        title = stringResource(R.string.app_name),
        singleLineTitle = true,
        snackbarHostState = snackbar,
        actions = {
            TopBarAction(R.drawable.ic_computer_24, stringResource(R.string.paired_title), "probe.home.paired", actions.onPaired)
            TopBarAction(R.drawable.ic_settings_24, stringResource(R.string.settings_title), "probe.home.settings", actions.onSettings)
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .testTag("probe.home"),
        ) {
            state.snapshot?.pairing?.let { PairingRequestCard(it, state.now, actions.onAnswerPairing) }
            if (!state.notificationsGranted) NotificationHint(actions.onAllowNotifications)
            if (state.backgroundRestricted) BackgroundHint(actions.onAppInfo)
            ServiceSection(state, actions)
            val snapshot = state.snapshot
            if (state.problem == StatusProblem.NONE || state.problem == StatusProblem.HOST_UNAVAILABLE) {
                if (snapshot != null) ConnectSection(snapshot, actions)
            }
            if (snapshot != null && snapshot.isRunning) SessionsSection(snapshot, state.now, actions)
            Spacer(Modifier.height(32.dp))
        }
    }
}

/**
 * Q160 A (decision T174): the pairing request the phone is asked now, with the answers of the notification, so a phone
 * whose notification does not reach the user (no permission, the channel turned off, MIUI not popping it up) can answer
 * here.
 * zh-CN: Q160 A (决策 T174): 手机当前被询问的配对请求, 带有通知里的回答, 使通知没有送达 (没有权限, 通道被关闭, MIUI 不弹出) 的手机也能在这里回答.
 */
@Composable
private fun PairingRequestCard(request: PairingRequest, now: Long, onAnswer: (Int, PairingAnswer) -> Unit) {
    val palette = LocalProbePalette.current
    val seconds = ((request.deadlineAt - now + 999L) / 1_000L).coerceAtLeast(0L).toInt()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = RowDefaults.horizontalPadding, end = RowDefaults.horizontalPadding, top = 12.dp)
            .testTag("probe.home.pairing"),
    ) {
        Row(verticalAlignment = Alignment.Top) {
            Icon(painterResource(R.drawable.ic_computer_24), contentDescription = null, tint = Color(palette.warning), modifier = Modifier.size(RowDefaults.iconSize))
            Spacer(Modifier.width(RowDefaults.iconSlot - RowDefaults.iconSize))
            Column(Modifier.weight(1f)) {
                Text(stringResource(R.string.pairing_notification_title), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                val secondary = MaterialTheme.colorScheme.onSurfaceVariant
                Text(stringResource(R.string.pairing_screen_client, request.clientName), style = MaterialTheme.typography.bodyMedium, color = secondary)
                Text(stringResource(R.string.pairing_screen_address, request.address), style = MaterialTheme.typography.bodyMedium, color = secondary)
                Text(stringResource(R.string.pairing_screen_warning), style = MaterialTheme.typography.bodyMedium, color = secondary, modifier = Modifier.padding(top = 4.dp))
                Text(stringResource(R.string.pairing_screen_countdown, seconds), style = MaterialTheme.typography.bodyMedium, color = secondary,
                    modifier = Modifier.padding(top = 4.dp).testTag("probe.home.pairing.countdown"))
            }
        }
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(start = RowDefaults.iconSlot, top = 8.dp),
        ) {
            Button(onClick = { onAnswer(request.id, PairingAnswer.ALLOW_AND_REMEMBER) }, modifier = Modifier.testTag("probe.home.pairing.remember")) {
                Text(stringResource(R.string.pairing_action_allow_remember))
            }
            OutlinedButton(onClick = { onAnswer(request.id, PairingAnswer.ALLOW_ONCE) }, modifier = Modifier.testTag("probe.home.pairing.once")) {
                Text(stringResource(R.string.pairing_action_allow_once))
            }
            TextButton(onClick = { onAnswer(request.id, PairingAnswer.DENY) }, modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("probe.home.pairing.deny")) {
                Text(stringResource(R.string.pairing_action_deny))
            }
        }
    }
}

@Composable
private fun NotificationHint(onAllow: () -> Unit) {
    val palette = LocalProbePalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = RowDefaults.horizontalPadding, end = 12.dp, top = 12.dp)
            .testTag("probe.home.notificationHint"),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(painterResource(R.drawable.ic_notifications_24), contentDescription = null, tint = Color(palette.warning), modifier = Modifier.size(RowDefaults.iconSize))
        Spacer(Modifier.width(RowDefaults.iconSlot - RowDefaults.iconSize))
        Column(Modifier.weight(1f)) {
            Text(stringResource(R.string.status_notifications_off_title), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
            Text(stringResource(R.string.status_notifications_off_body), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        TextButton(onClick = onAllow, modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("probe.home.notificationAllow")) {
            Text(stringResource(R.string.status_notifications_allow))
        }
    }
}

/**
 * Shown while `ActivityManager.isBackgroundRestricted` holds (HyperOS sets it for new apps): Android may then ignore the
 * foreground service and stop the listener in the background (roadmap P7.2).
 * zh-CN: `ActivityManager.isBackgroundRestricted` 成立时显示 (HyperOS 对新装应用默认如此): 此时 Android 可能忽略前台服务, 在后台停止监听 (路线图 P7.2).
 */
@Composable
private fun BackgroundHint(onAppInfo: () -> Unit) {
    val palette = LocalProbePalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = RowDefaults.horizontalPadding, end = 12.dp, top = 12.dp)
            .testTag("probe.home.backgroundHint"),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(painterResource(R.drawable.ic_battery_24), contentDescription = null, tint = Color(palette.warning), modifier = Modifier.size(RowDefaults.iconSize))
        Spacer(Modifier.width(RowDefaults.iconSlot - RowDefaults.iconSize))
        Column(Modifier.weight(1f)) {
            Text(stringResource(R.string.status_background_restricted_title), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
            Text(stringResource(R.string.status_background_restricted_body), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        TextButton(onClick = onAppInfo, modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("probe.home.backgroundSettings")) {
            Text(stringResource(R.string.status_background_settings))
        }
    }
}

/**
 * How to keep the plugin and AutoJs6 running on this system (roadmap P7.2), folded: the battery setting everywhere,
 * "Autostart" on HyperOS, and on ColorOS the separate "Auto launch" list, which no API can read.
 * zh-CN: 在本系统上如何让插件与 AutoJs6 保持运行 (路线图 P7.2), 折叠显示: 各系统的电池设置, HyperOS 的 "自启动", 以及 ColorOS 上单独的 "自动启动"
 * 总表 (没有 API 可以读取它).
 */
@Composable
private fun KeepRunning(system: PhoneSystem, onAppInfo: () -> Unit) {
    Expandable(
        stringResource(R.string.status_keep_running_title),
        "probe.home.keepRunning",
        summary = stringResource(R.string.status_keep_running_summary),
        icon = R.drawable.ic_battery_24,
    ) {
        GuideText(
            stringResource(
                when (system) {
                    PhoneSystem.HYPEROS -> R.string.status_keep_running_hyperos
                    PhoneSystem.COLOROS -> R.string.status_keep_running_coloros
                    PhoneSystem.OTHER -> R.string.status_keep_running_other
                },
            ),
        )
        TextButton(
            onClick = onAppInfo,
            modifier = Modifier.padding(start = RowDefaults.horizontalPadding - 12.dp).defaultMinSize(minHeight = 48.dp).testTag("probe.home.keepRunning.appInfo"),
        ) { Text(stringResource(R.string.status_keep_running_app_info)) }
    }
}

@Composable
private fun ServiceSection(state: StatusUiState, actions: StatusActions) {
    val palette = LocalProbePalette.current
    val problem = state.problem
    val snapshot = state.snapshot
    SectionHeader(stringResource(R.string.status_section_service))
    val (title, color) = when (problem) {
        StatusProblem.NONE -> stringResource(R.string.status_state_running) to Color(palette.success)
        StatusProblem.HOST_UNAVAILABLE -> stringResource(R.string.status_state_host_unavailable) to Color(palette.warning)
        StatusProblem.STARTING -> stringResource(R.string.status_state_starting) to MaterialTheme.colorScheme.onSurfaceVariant
        StatusProblem.CONNECTING -> stringResource(R.string.status_state_connecting) to MaterialTheme.colorScheme.onSurfaceVariant
        StatusProblem.FAILED -> stringResource(R.string.status_state_failed) to MaterialTheme.colorScheme.error
        StatusProblem.HOST_MISSING -> stringResource(R.string.status_state_host_missing) to MaterialTheme.colorScheme.error
        StatusProblem.HOST_TOO_OLD -> stringResource(R.string.status_state_host_too_old) to MaterialTheme.colorScheme.error
        StatusProblem.USER_STOPPED -> stringResource(R.string.status_state_user_stopped) to MaterialTheme.colorScheme.onSurfaceVariant
        StatusProblem.SERVICE_OFF -> stringResource(R.string.status_state_off) to MaterialTheme.colorScheme.onSurfaceVariant
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {}
            .padding(horizontal = RowDefaults.horizontalPadding, vertical = 8.dp)
            .testTag("probe.home.state.${problem.name.lowercase()}"),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(12.dp).background(color, CircleShape))
        Spacer(Modifier.width(16.dp))
        Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
    }
    val guide = when (problem) {
        StatusProblem.HOST_MISSING -> stringResource(R.string.status_guide_host_missing, state.requiredHostVersionName)
        StatusProblem.HOST_TOO_OLD -> stringResource(R.string.status_guide_host_too_old, state.host.versionCode, state.requiredHostVersionName, state.requiredHostVersion)
        StatusProblem.SERVICE_OFF -> stringResource(R.string.status_guide_service_off)
        StatusProblem.USER_STOPPED -> stringResource(R.string.status_guide_user_stopped)
        StatusProblem.STARTING -> stringResource(R.string.status_guide_starting)
        StatusProblem.CONNECTING -> stringResource(R.string.status_guide_connecting)
        StatusProblem.HOST_UNAVAILABLE -> stringResource(R.string.status_guide_host_unavailable)
        StatusProblem.FAILED -> failureText(snapshot)
        StatusProblem.NONE -> null
    }
    if (guide != null) {
        Text(
            guide,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth().padding(start = RowDefaults.horizontalPadding + 28.dp, end = RowDefaults.horizontalPadding, bottom = 8.dp).testTag("probe.home.guide"),
        )
    }
    when (problem) {
        StatusProblem.HOST_MISSING, StatusProblem.HOST_TOO_OLD -> GuideButton(stringResource(R.string.status_button_get_autojs6), "probe.home.getAutoJs6", actions.onGetAutoJs6)
        StatusProblem.SERVICE_OFF, StatusProblem.USER_STOPPED -> GuideButton(stringResource(R.string.status_button_open_autojs6), "probe.home.openAutoJs6", actions.onOpenAutoJs6)
        StatusProblem.FAILED -> GuideButton(stringResource(R.string.status_button_settings), "probe.home.openSettings", actions.onSettings)
        else -> Unit
    }
    if (snapshot != null && snapshot.isRunning) {
        Spacer(Modifier.height(4.dp))
        KeyValueBlock(
            listOf(
                KeyValue(stringResource(R.string.status_key_dap_port), snapshot.dapPort.toString(), monospace = true),
                KeyValue(stringResource(R.string.status_key_relay_port), if (snapshot.relayPort > 0) snapshot.relayPort.toString() else stringResource(R.string.status_value_relay_off), monospace = snapshot.relayPort > 0),
                KeyValue(stringResource(R.string.status_key_scope), stringResource(if (snapshot.bindScope == DebugAdapterContract.BIND_SCOPE_LAN) R.string.scope_lan else R.string.scope_loopback)),
                KeyValue(stringResource(R.string.status_key_admission), stringResource(admissionText(snapshot))),
                KeyValue(stringResource(R.string.status_key_paired), snapshot.paired.size.toString()),
            ),
            modifier = Modifier.testTag("probe.home.details"),
        )
    }
    if (problem != StatusProblem.HOST_MISSING && problem != StatusProblem.HOST_TOO_OLD) {
        Spacer(Modifier.height(4.dp))
        KeepRunning(state.phoneSystem, actions.onAppInfo)
    }
}

@Composable
private fun GuideButton(label: String, tag: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.padding(start = RowDefaults.horizontalPadding + 28.dp, top = 4.dp, bottom = 8.dp).defaultMinSize(minHeight = 48.dp).testTag(tag),
    ) { Text(label) }
}

private fun admissionText(snapshot: RuntimeSnapshot): Int = when {
    snapshot.tokenMode -> R.string.admission_token
    snapshot.bindScope == DebugAdapterContract.BIND_SCOPE_LAN -> R.string.admission_pairing
    else -> R.string.admission_loopback
}

@Composable
private fun failureText(snapshot: RuntimeSnapshot?): String = when (snapshot?.lastErrorCode) {
    DebugAdapterContract.ERROR_PORT_IN_USE -> stringResource(R.string.status_guide_failed_port)
    DebugAdapterContract.ERROR_INVALID_CONFIG -> stringResource(R.string.status_guide_failed_config)
    else -> stringResource(R.string.status_guide_failed, snapshot?.lastErrorCode ?: "-")
}

@Composable
private fun ConnectSection(snapshot: RuntimeSnapshot, actions: StatusActions) {
    SectionHeader(stringResource(R.string.status_section_connect))
    val lan = StatusRules.lanEndpoints(snapshot)
    val copy = stringResource(R.string.ui_copy)
    KeyValueBlock(
        buildList {
            add(KeyValue(stringResource(R.string.status_key_address_device), "127.0.0.1:${snapshot.dapPort}", monospace = true))
            lan.forEach { add(KeyValue(stringResource(R.string.status_key_address_lan), it, monospace = true)) }
        },
        modifier = Modifier.testTag("probe.home.addresses"),
    )
    if (lan.isNotEmpty()) {
        var selected by rememberSaveable(lan) { mutableStateOf(lan.first()) }
        if (selected !in lan) selected = lan.first()
        Column(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp, bottom = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (lan.size > 1) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(horizontal = RowDefaults.horizontalPadding)) {
                    lan.forEach { endpoint ->
                        FilterChip(selected = endpoint == selected, onClick = { selected = endpoint }, label = { Text(endpoint.substringBefore(':')) })
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
            QrCode(selected, stringResource(R.string.status_qr_description, selected), modifier = Modifier.testTag("probe.home.qr"))
            Text(
                stringResource(R.string.status_qr_hint, selected),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = RowDefaults.horizontalPadding, vertical = 8.dp),
            )
        }
    }
    Spacer(Modifier.height(4.dp))
    Expandable(stringResource(R.string.status_connect_usb_title), "probe.home.usb", summary = stringResource(R.string.status_connect_usb_summary), icon = R.drawable.ic_link_24) {
        Text(
            stringResource(R.string.status_connect_usb_body, snapshot.dapPort),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = RowDefaults.horizontalPadding),
        )
        StatusRules.adbForwardCommands(snapshot.dapPort, snapshot.relayPort).forEachIndexed { index, command ->
            CopyLine(command, copy, actions.onCopy, tag = "probe.home.usb.copy.$index")
        }
    }
    Hairline()
    Expandable(stringResource(R.string.status_connect_vscode_title), "probe.home.vscode", icon = R.drawable.ic_computer_24) {
        GuideText(stringResource(R.string.status_connect_vscode_body))
    }
    Hairline()
    Expandable(stringResource(R.string.status_connect_jetbrains_title), "probe.home.jetbrains", icon = R.drawable.ic_computer_24) {
        GuideText(stringResource(R.string.status_connect_jetbrains_body))
    }
    Hairline()
    Expandable(stringResource(R.string.status_connect_other_title), "probe.home.other", icon = R.drawable.ic_settings_ethernet_24) {
        GuideText(stringResource(R.string.status_connect_other_body))
    }
}

@Composable
private fun GuideText(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(horizontal = RowDefaults.horizontalPadding),
    )
}

@Composable
private fun SessionsSection(snapshot: RuntimeSnapshot, now: Long, actions: StatusActions) {
    SectionHeader(stringResource(R.string.status_section_sessions))
    if (snapshot.sessions.isEmpty()) {
        Text(
            stringResource(R.string.status_sessions_none),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = RowDefaults.horizontalPadding, vertical = 8.dp).testTag("probe.home.sessions.none"),
        )
        return
    }
    snapshot.sessions.forEachIndexed { index, session ->
        if (index > 0) Hairline()
        SessionRow(session, now, actions)
    }
}

@Composable
private fun SessionRow(session: SessionSnapshot, now: Long, actions: StatusActions) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = RowDefaults.rowMinHeight)
            .padding(horizontal = RowDefaults.horizontalPadding, vertical = RowDefaults.verticalPadding)
            .testTag("probe.home.session.${session.id}"),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(painterResource(R.drawable.ic_bug_report_24), contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(RowDefaults.iconSize))
        Spacer(Modifier.width(RowDefaults.iconSlot - RowDefaults.iconSize))
        Column(Modifier.weight(1f).semantics(mergeDescendants = true) {}) {
            val title = when (session.phase) {
                SessionSnapshot.PHASE_CONNECTING -> stringResource(R.string.session_phase_connecting)
                SessionSnapshot.PHASE_PAIRING -> stringResource(R.string.session_phase_pairing)
                SessionSnapshot.PHASE_IDLE -> stringResource(R.string.session_phase_idle)
                SessionSnapshot.PHASE_ENDING -> stringResource(R.string.session_phase_ending)
                else -> session.scriptName ?: stringResource(R.string.session_script_unnamed)
            }
            Text(title, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
            Text(transportText(session), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 4.dp))
            if (session.phase == SessionSnapshot.PHASE_DEBUGGING) {
                if (session.pauses.isEmpty()) {
                    Text(stringResource(R.string.session_running), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 2.dp))
                }
            }
        }
    }
    session.pauses.forEach { pause -> PauseLine(session, pause, now, actions) }
}

@Composable
private fun PauseLine(session: SessionSnapshot, pause: PauseSnapshot, now: Long, actions: StatusActions) {
    val palette = LocalProbePalette.current
    val location = pause.sourceName?.let { name -> pause.line?.let { "$name:$it" } ?: name }
    val text = when {
        pause.uiThread -> StatusRules.secondsLeft(pause.autoContinueAt, now)?.let { stringResource(R.string.session_ui_paused_left, it) }
            ?: stringResource(R.string.session_ui_paused)
        location != null -> stringResource(R.string.session_paused_at, location)
        else -> stringResource(R.string.session_paused)
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = RowDefaults.textStart, end = 12.dp, bottom = 8.dp)
            .testTag("probe.home.session.${session.id}.pause.${pause.threadId}"),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(text, style = MaterialTheme.typography.bodyMedium, color = Color(palette.warning))
            if (pause.uiThread && location != null) {
                Text(stringResource(R.string.session_paused_at, location), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        TextButton(
            onClick = { actions.onContinue(session.id, pause.threadId) },
            modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("probe.home.session.${session.id}.continue.${pause.threadId}"),
        ) { Text(stringResource(R.string.session_continue)) }
    }
}

@Composable
private fun transportText(session: SessionSnapshot): String {
    val client = session.clientName?.takeIf { it.isNotBlank() } ?: stringResource(R.string.session_client_unknown)
    val transport = when (session.transport) {
        SessionSnapshot.TRANSPORT_TUNNEL -> stringResource(R.string.session_transport_tunnel)
        SessionSnapshot.TRANSPORT_LAN -> stringResource(R.string.session_transport_lan, session.address ?: "-")
        SessionSnapshot.TRANSPORT_TOKEN -> stringResource(R.string.session_transport_token, session.address ?: "-")
        else -> stringResource(R.string.session_transport_loopback)
    }
    return stringResource(R.string.session_client_transport, client, transport)
}

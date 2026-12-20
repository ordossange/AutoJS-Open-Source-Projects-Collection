package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.paired

import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.PairedSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.server.RuntimeSnapshot
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.EmptyState
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.Hairline
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.KeyValue
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.KeyValueBlock
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.MessageDialog
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.ProbeScreen
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components.RowDefaults
import java.text.DateFormat
import java.util.Date

/**
 * The paired computers (roadmap P4.2, decision T148): the computers a "allow and remember" on the phone stored, with the
 * editor's name, the last address and the first and last connection; revoking one ends its debug sessions and it has
 * to be confirmed on the phone again. [onHoldChange] keeps an appearance change from recreating the screen under the
 * confirmation dialog.
 * zh-CN: 已配对的电脑 (路线图 P4.2, 决策 T148): 在手机上选 "允许并记住" 保存的电脑, 显示编辑器名称, 最近地址与首次和最近连接时间; 撤销后其调试
 * 会话结束, 下次需要在手机上重新确认. [onHoldChange] 防止外观变化在确认对话框下重建界面.
 */
@Composable
internal fun PairedScreen(
    snapshot: RuntimeSnapshot?,
    connected: Boolean,
    onBack: () -> Unit,
    onRevoke: (String) -> Unit,
    onHoldChange: (Boolean) -> Unit,
) {
    var revoking by rememberSaveable { mutableStateOf<String?>(null) }
    LaunchedEffect(revoking) { onHoldChange(revoking != null) }
    val records = snapshot?.paired.orEmpty().sortedByDescending { it.lastSeenAt }
    ProbeScreen(title = stringResource(R.string.paired_title), onBack = onBack) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).testTag("probe.paired")) {
            if (snapshot?.tokenMode == true) {
                Text(
                    stringResource(R.string.paired_token_mode_note),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = RowDefaults.horizontalPadding, vertical = 12.dp).testTag("probe.paired.tokenNote"),
                )
            }
            if (records.isEmpty()) {
                EmptyState(
                    title = stringResource(R.string.paired_empty_title),
                    body = stringResource(R.string.paired_empty_body),
                    icon = R.drawable.ic_computer_24,
                )
                return@Column
            }
            Text(
                stringResource(R.string.paired_intro),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = RowDefaults.horizontalPadding, vertical = 12.dp),
            )
            records.forEachIndexed { index, record ->
                if (index > 0) Hairline()
                PairedRow(record, enabled = connected, onRevoke = { revoking = record.id })
            }
            Spacer(Modifier.height(24.dp))
        }
    }
    val target = records.firstOrNull { it.id == revoking }
    if (revoking != null && target == null) revoking = null
    if (target != null) {
        MessageDialog(
            title = stringResource(R.string.paired_revoke_title, target.name),
            message = stringResource(R.string.paired_revoke_message),
            onDismissRequest = { revoking = null },
            onConfirm = {
                revoking = null
                onRevoke(target.id)
            },
            confirmText = stringResource(R.string.paired_revoke),
            tag = "probe.paired.revokeDialog",
        )
    }
}

@Composable
private fun PairedRow(record: PairedSnapshot, enabled: Boolean, onRevoke: () -> Unit) {
    val format = DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = RowDefaults.rowMinHeight)
            .padding(start = RowDefaults.horizontalPadding, end = 12.dp, top = RowDefaults.verticalPadding, bottom = RowDefaults.verticalPadding)
            .testTag("probe.paired.${record.id}"),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(painterResource(R.drawable.ic_computer_24), contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(RowDefaults.iconSize))
        Spacer(Modifier.width(RowDefaults.iconSlot - RowDefaults.iconSize))
        Column(Modifier.weight(1f).semantics(mergeDescendants = true) {}) {
            Text(record.name, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
            Spacer(Modifier.height(4.dp))
            KeyValueBlock(
                listOf(
                    KeyValue(stringResource(R.string.paired_key_address), record.address, monospace = true),
                    KeyValue(stringResource(R.string.paired_key_last), format.format(Date(record.lastSeenAt))),
                    KeyValue(stringResource(R.string.paired_key_first), format.format(Date(record.firstPairedAt))),
                ),
                modifier = Modifier.padding(start = 0.dp),
                inset = 0.dp,
            )
        }
        TextButton(onClick = onRevoke, enabled = enabled, modifier = Modifier.defaultMinSize(minHeight = 48.dp).testTag("probe.paired.${record.id}.revoke")) {
            Text(stringResource(R.string.paired_revoke))
        }
    }
}

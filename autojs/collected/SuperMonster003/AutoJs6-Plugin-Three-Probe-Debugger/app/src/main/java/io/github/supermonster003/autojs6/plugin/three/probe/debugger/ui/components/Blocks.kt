package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.components

import android.content.ClipData
import android.content.ClipDescription
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.os.PersistableBundle
import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.probe.debugger.R

/** One line of a [KeyValueBlock]; [monospace] values are addresses, ports and commands. zh-CN: [KeyValueBlock] 的一行; [monospace] 用于地址, 端口与命令. */
internal data class KeyValue(val key: String, val value: String, val monospace: Boolean = false, val valueColor: Color = Color.Unspecified)

/**
 * Key-value lines aligned as one block (the maintainer's dialog preference, 2026-11): the keys take the width of the
 * longest one, at most 45% of the row, and the values start at the same column and wrap. The lines merge into one
 * accessibility node each.
 * zh-CN: 对齐成块的键值行 (维护者的对话框偏好, 2026-11): 键列取最长键的宽度, 至多占行宽的 45%, 值从同一列开始并可换行. 每行合并为一个无障碍节点.
 */
@Composable
internal fun KeyValueBlock(rows: List<KeyValue>, modifier: Modifier = Modifier, inset: Dp = RowDefaults.horizontalPadding) {
    Layout(
        modifier = modifier.fillMaxWidth().padding(horizontal = inset, vertical = 4.dp),
        content = {
            rows.forEach { row ->
                Text(row.key, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(
                    row.value,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = if (row.monospace) FontFamily.Monospace else FontFamily.Default,
                        textDirection = if (row.monospace) TextDirection.Ltr else TextDirection.Content,
                    ),
                    color = if (row.valueColor == Color.Unspecified) MaterialTheme.colorScheme.onSurface else row.valueColor,
                )
            }
        },
    ) { measurables, constraints ->
        val gap = 16.dp.roundToPx()
        val lineGap = 6.dp.roundToPx()
        val width = constraints.maxWidth
        val keys = measurables.filterIndexed { index, _ -> index % 2 == 0 }
        val values = measurables.filterIndexed { index, _ -> index % 2 == 1 }
        val keyLimit = (width * 0.45f).toInt()
        val keyPlaceables = keys.map { it.measure(Constraints(maxWidth = keyLimit)) }
        val keyColumn = keyPlaceables.maxOfOrNull { it.width } ?: 0
        val valueWidth = (width - keyColumn - gap).coerceAtLeast(0)
        val valuePlaceables = values.map { it.measure(Constraints(maxWidth = valueWidth)) }
        var height = 0
        val tops = keyPlaceables.indices.map { index ->
            val top = height
            height += maxOf(keyPlaceables[index].height, valuePlaceables[index].height) + if (index < keyPlaceables.lastIndex) lineGap else 0
            top
        }
        layout(width, height) {
            keyPlaceables.forEachIndexed { index, key ->
                key.placeRelative(0, tops[index])
                valuePlaceables[index].placeRelative(keyColumn + gap, tops[index])
            }
        }
    }
}

/**
 * A section that starts collapsed (the maintainer's preference: rarely used items fold away): a 56 dp header row with
 * an optional icon, the title, an optional summary and the expand arrow; the whole row toggles.
 * zh-CN: 默认折叠的分区 (维护者偏好: 不常用的项折叠起来): 56 dp 的标题行, 含可选图标, 标题, 可选摘要与展开箭头; 整行切换展开.
 */
@Composable
internal fun Expandable(
    title: String,
    tag: String,
    modifier: Modifier = Modifier,
    summary: String? = null,
    @DrawableRes icon: Int? = null,
    initiallyExpanded: Boolean = false,
    content: @Composable ColumnScope.() -> Unit,
) {
    var expanded by rememberSaveable(tag) { mutableStateOf(initiallyExpanded) }
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(value = expanded, role = Role.DropdownList, onValueChange = { expanded = it })
                .semantics(mergeDescendants = true) {}
                .defaultMinSize(minHeight = if (summary == null) RowDefaults.singleLineRowMinHeight else RowDefaults.rowMinHeight)
                .padding(horizontal = RowDefaults.horizontalPadding, vertical = RowDefaults.verticalPadding)
                .testTag(tag),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (icon != null) {
                Icon(painterResource(icon), contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(RowDefaults.iconSize))
                Spacer(Modifier.width(RowDefaults.iconSlot - RowDefaults.iconSize))
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                if (summary != null) {
                    Text(summary, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 4.dp))
                }
            }
            Spacer(Modifier.width(16.dp))
            Icon(
                painterResource(if (expanded) R.drawable.ic_expand_less_24 else R.drawable.ic_expand_more_24),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(RowDefaults.iconSize),
            )
        }
        if (expanded) {
            Column(modifier = Modifier.fillMaxWidth().padding(start = if (icon != null) RowDefaults.textStart - RowDefaults.horizontalPadding else 0.dp, bottom = 8.dp)) {
                content()
            }
        }
    }
}

/**
 * A monospace line (a command or an address) with a copy button; [sensitive] marks the clip so Android 13+ hides
 * its preview (the token).
 * zh-CN: 带复制按钮的等宽行 (命令或地址); [sensitive] 标记剪贴内容, Android 13+ 不显示其预览 (令牌).
 */
@Composable
internal fun CopyLine(text: String, copyLabel: String, onCopy: (String) -> Unit, modifier: Modifier = Modifier, tag: String? = null) {
    Row(
        modifier = modifier.fillMaxWidth().padding(start = RowDefaults.horizontalPadding, end = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text,
            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Monospace, textDirection = TextDirection.Ltr),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f),
        )
        IconButton(onClick = { onCopy(text) }, modifier = if (tag != null) Modifier.testTag(tag) else Modifier) {
            Icon(painterResource(R.drawable.ic_content_copy_24), contentDescription = copyLabel, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

/** Puts [text] on the clipboard; returns false when the system refused. zh-CN: 把 [text] 放到剪贴板; 系统拒绝时返回 false. */
internal fun copyToClipboard(context: Context, label: String, text: String, sensitive: Boolean = false): Boolean = runCatching {
    val clip = ClipData.newPlainText(label, text)
    if (sensitive && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        clip.description.extras = PersistableBundle().apply { putBoolean(ClipDescription.EXTRA_IS_SENSITIVE, true) }
    }
    context.getSystemService(ClipboardManager::class.java).setPrimaryClip(clip)
}.isSuccess

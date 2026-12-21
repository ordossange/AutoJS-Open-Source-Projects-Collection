package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.warnings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp

/**
 * The notes of a tool run in the user's language (roadmap appendix D Q242 (a), D439): each engine warning through
 * [SaveWarnings], the items of a list indented under it; a warning or item it does not know stays as the engine wrote
 * it. The toolbox result page, the viewer's "Export as image" and the plugin's file manager tool page show their notes
 * with it.
 * zh-CN: 以用户的语言显示工具执行的注意事项 (路线图附录 D Q242 (a), D439): 每条引擎警告经 [SaveWarnings] 显示, 列表中的项目缩进列在其下; 不认识的
 * 警告或项目按引擎原文显示. 工具箱结果页, 查看器 "导出为图片" 与插件内文件管理器工具页都用它显示注意事项.
 */
@Composable
internal fun WarningNotes(
    warnings: List<String>,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.bodySmall,
    color: Color = Color.Unspecified,
) {
    val resources = LocalResources.current
    val notes = remember(warnings, resources) { warnings.map { SaveWarnings.show(resources, it) } }
    Column(modifier = modifier.testTag(WARNING_NOTES_TAG), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        notes.forEach { note ->
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(note.line, style = style, color = color)
                note.items.forEach { item -> Text(item, style = style, color = color, modifier = Modifier.padding(start = 12.dp)) }
            }
        }
    }
}

/** The test tag of [WarningNotes]. zh-CN: [WarningNotes] 的测试标签. */
internal const val WARNING_NOTES_TAG = "tally.warnings"

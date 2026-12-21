package io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen

import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R

/** The test tag of [ChartScriptButton]. zh-CN: [ChartScriptButton] 的测试标签. */
internal const val CHART_SCRIPT_TAG = "viewer.edit.chart.code"

/**
 * The "Script code" entry of the editor's "Insert chart" dialog (roadmap P12.4): the `addChart` call of the chart [spec]
 * the dialog gives (null while the fields have a problem) on sheet [sheet] of [input]. The dialog itself belongs to the
 * editor (`viewer/edit/ChartViews`), which only places this button.
 * zh-CN: 编辑器 "插入图表" 对话框的 "脚本代码" 入口 (路线图 P12.4): 对话框给出的图表规格 [spec] (字段有问题时为 null) 在 [input] 的工作表 [sheet] 上的
 * `addChart` 调用. 对话框本身属于编辑器 (`viewer/edit/ChartViews`), 那里只放置这个按钮.
 */
@Composable
internal fun ChartScriptButton(input: ScriptInput, sheet: String, spec: String?) {
    val resources = LocalResources.current
    var code by remember { mutableStateOf<GeneratedScript?>(null) }
    val title = stringResource(R.string.viewer_edit_chart_insert)
    TextButton(
        onClick = { if (spec != null) code = TallyScripts.chart(title, input, sheet, spec, ResourceScriptTexts(resources)) },
        enabled = spec != null,
        modifier = Modifier.testTag(CHART_SCRIPT_TAG),
    ) { Text(stringResource(R.string.codegen_script_code)) }
    code?.let { ScriptCodeDialog(it) { code = null } }
}

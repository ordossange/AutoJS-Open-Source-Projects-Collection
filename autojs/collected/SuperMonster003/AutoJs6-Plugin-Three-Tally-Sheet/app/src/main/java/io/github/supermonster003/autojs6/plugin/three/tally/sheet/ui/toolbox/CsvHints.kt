package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.edit
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import java.util.Locale

/**
 * The one-time hint shown when a csv is to be written in GB18030 (appendix D Q145 (b), D381): a recent Excel decodes a
 * csv without a byte order mark as UTF-8 when the file is opened by a double click, so the hint says how to open it
 * (Data > From Text/CSV with code page 936) or to write UTF-8 with a mark instead. It stays until acknowledged, once per
 * installation for the wizards and the file manager together.
 * zh-CN: 选择以 GB18030 写出 csv 时显示的一次性提示 (附录 D Q145 (b), D381): 新版 Excel 双击打开不带字节顺序标记的 csv 时按 UTF-8 解码,
 * 所以提示说明正确的打开方式 (数据 > 从文本/CSV, 选择 936 代码页), 或改为写出带标记的 UTF-8. 确认之前一直显示, 向导与文件管理器合计每次安装
 * 只出现一次.
 */
internal object CsvHints {

    /** In [ToolboxPreferences.FILE]. zh-CN: 位于 [ToolboxPreferences.FILE]. */
    internal const val KEY_GB18030_SEEN = "gb18030HintSeen"

    private val CHINESE_LEGACY = setOf("gb18030", "gbk", "gb2312")

    /** GB18030 and the encodings it extends. zh-CN: GB18030 及其所扩展的编码. */
    fun wanted(encoding: String?): Boolean = encoding?.lowercase(Locale.ROOT) in CHINESE_LEGACY

    fun seen(context: Context): Boolean = prefs(context).getBoolean(KEY_GB18030_SEEN, false)

    fun markSeen(context: Context) = prefs(context).edit { putBoolean(KEY_GB18030_SEEN, true) }

    private fun prefs(context: Context) = context.applicationContext.getSharedPreferences(ToolboxPreferences.FILE, Context.MODE_PRIVATE)

}

/** The GB18030 hint for a csv written in [encoding], nothing once acknowledged. zh-CN: 以 [encoding] 写出 csv 时的 GB18030 提示, 确认后不再显示. */
@Composable
internal fun Gb18030Hint(encoding: String?, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var seen by remember { mutableStateOf(CsvHints.seen(context)) }
    if (seen || !CsvHints.wanted(encoding)) return
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = MaterialTheme.shapes.medium,
        modifier = modifier.fillMaxWidth().testTag("tally.hint.gb18030"),
    ) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 8.dp, top = 12.dp, bottom = 4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = stringResource(R.string.toolbox_gb18030_hint),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.padding(end = 8.dp),
            )
            TextButton(
                onClick = {
                    CsvHints.markSeen(context)
                    seen = true
                },
                modifier = Modifier.align(Alignment.End).testTag("tally.hint.gb18030.ok"),
            ) { Text(stringResource(R.string.toolbox_gb18030_hint_ok)) }
        }
    }
}

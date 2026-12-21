package io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.res.Resources
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.DialogDefaults
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.components.TallyDialog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** The comment texts of [ScriptTexts] from the string resources of the screen. zh-CN: 取自界面字符串资源的 [ScriptTexts] 注释文本. */
internal class ResourceScriptTexts(private val resources: Resources) : ScriptTexts {

    override fun title(tool: String): String = resources.getString(R.string.codegen_note_title, tool)

    override fun picked(name: String): String = resources.getString(R.string.codegen_note_picked, name)

    override fun password(name: String): String = resources.getString(R.string.codegen_note_password, name)

    override fun outputPassword(): String = resources.getString(R.string.codegen_note_output_password)

    override fun valuesOnly(): String = resources.getString(R.string.codegen_note_values_only)

    override fun savedFile(): String = resources.getString(R.string.codegen_note_saved_file)

}

/** The test tags of [ScriptCodeDialog]. zh-CN: [ScriptCodeDialog] 的测试标签. */
internal object ScriptCodeTags {

    const val DIALOG = "tally.code"
    const val TEXT = "$DIALOG.text"
    const val NEW_SCRIPT = "$DIALOG.new_script"
    const val COPIED = "$DIALOG.copied"
    const val MESSAGE = "$DIALOG.message"

    /** "Copy" is the confirm button of the dialog. zh-CN: "复制" 是对话框的确认按钮. */
    const val COPY = "$DIALOG.confirm"
    const val CLOSE = "$DIALOG.cancel"

}

/**
 * The "Script code" dialog (roadmap P12.4, D254): the script in monospace, selectable; "Copy" puts it on the clipboard,
 * "New script in AutoJs6" (only when [AutoJs6Scripts.isAvailable]) hands it to the host's editor and closes the dialog
 * when the host took it. The host shows its own message when it refuses a script; the dialog reports what fails before
 * that.
 * zh-CN: "脚本代码" 对话框 (路线图 P12.4, D254): 以等宽字体显示脚本, 可选择; "复制" 放入剪贴板, "在 AutoJs6 中新建脚本" (只在
 * [AutoJs6Scripts.isAvailable] 时显示) 交给宿主的编辑器, 宿主接收后关闭对话框. 宿主拒绝脚本时自己提示; 此前的失败由对话框报告.
 */
@Composable
internal fun ScriptCodeDialog(script: GeneratedScript, onDismiss: () -> Unit) {
    val context = LocalContext.current
    val available = remember { AutoJs6Scripts.isAvailable(context) }
    val scope = rememberCoroutineScope()
    var copied by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<Int?>(null) }
    var pending by remember { mutableStateOf<File?>(null) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        // The host answers once the editor has the code, or with the reason it refused. zh-CN: 编辑器拿到代码后宿主应答, 或给出拒绝原因.
        val error = result.data?.getStringExtra(AutoJs6Scripts.EXTRA_ERROR)
        Log.i(TAG, "CREATE_SCRIPT answered: " + (error ?: if (result.resultCode == Activity.RESULT_OK) "accepted" else "cancelled"))
        AutoJs6Scripts.cleanUp(pending)
        pending = null
        if (result.resultCode == Activity.RESULT_OK && error == null) onDismiss()
    }
    val source = stringResource(R.string.app_name)
    TallyDialog(
        title = stringResource(R.string.codegen_script_code),
        onDismissRequest = onDismiss,
        confirmText = stringResource(R.string.codegen_copy),
        onConfirm = {
            context.getSystemService(ClipboardManager::class.java)?.setPrimaryClip(ClipData.newPlainText(script.suggestedName, script.code))
            copied = true
        },
        dismissText = stringResource(R.string.viewer_close),
        tag = ScriptCodeTags.DIALOG,
    ) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            modifier = Modifier.fillMaxWidth().padding(horizontal = DialogDefaults.contentPadding),
        ) {
            SelectionContainer {
                Text(
                    script.code.trimEnd(),
                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace, textDirection = TextDirection.Ltr),
                    softWrap = false,
                    modifier = Modifier.horizontalScroll(rememberScrollState()).padding(12.dp).testTag(ScriptCodeTags.TEXT),
                )
            }
        }
        if (available) {
            OutlinedButton(
                onClick = {
                    message = null
                    // Prepared on an IO thread, launched on the main thread. zh-CN: 在 IO 线程准备, 在主线程启动.
                    scope.launch(Dispatchers.Main.immediate) {
                        val request = withContext(Dispatchers.IO) { runCatching { AutoJs6Scripts.intentOf(context, script, source) } }.getOrElse {
                            Log.w(TAG, "cannot prepare the script", it)
                            message = R.string.codegen_failed
                            return@launch
                        }
                        when (request) {
                            is AutoJs6Scripts.Request.TooLarge -> message = R.string.codegen_too_large
                            is AutoJs6Scripts.Request.Ready -> try {
                                pending = request.file
                                launcher.launch(request.intent)
                            } catch (e: RuntimeException) {
                                // ActivityNotFoundException or SecurityException (no PLUGIN permission) above all.
                                // zh-CN: 主要是找不到入口 (ActivityNotFoundException) 或缺少 PLUGIN 权限 (SecurityException).
                                Log.w(TAG, "CREATE_SCRIPT not sent", e)
                                AutoJs6Scripts.cleanUp(request.file)
                                pending = null
                                message = R.string.codegen_failed
                            }
                        }
                    }
                },
                modifier = Modifier.padding(horizontal = DialogDefaults.contentPadding, vertical = 8.dp).testTag(ScriptCodeTags.NEW_SCRIPT),
            ) { Text(stringResource(R.string.codegen_new_script)) }
        }
        if (copied) {
            Text(
                stringResource(R.string.codegen_copied),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = DialogDefaults.contentPadding, vertical = 4.dp).testTag(ScriptCodeTags.COPIED),
            )
        }
        message?.let {
            Text(
                stringResource(it),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(horizontal = DialogDefaults.contentPadding, vertical = 4.dp).testTag(ScriptCodeTags.MESSAGE),
            )
        }
    }
}

private const val TAG = "TallyScriptCode"

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import android.os.Bundle
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.StandaloneActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.ToolboxFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerFiles

/**
 * The screen of the file manager tools (roadmap P3.5): the host starts it with `org.autojs.plugin.EXPLORER_ACTION_EXECUTE`
 * for every action of [ExplorerCatalog]; [ExplorerToolViewModel] keeps the state and the work across configuration
 * changes, so an appearance change may recreate the screen even while a tool runs. A result opens in the viewer: in
 * place with all files access, else as a copy the viewer marks (appendix D Q70 (b), editable since D460).
 * zh-CN: 文件管理器工具的界面 (路线图 P3.5): 宿主以 `org.autojs.plugin.EXPLORER_ACTION_EXECUTE` 为 [ExplorerCatalog] 的每个动作启动它;
 * [ExplorerToolViewModel] 在配置变更后保留状态与正在进行的工作, 所以工具运行时外观变化也可以重建界面. 结果在查看器中打开: 有所有文件访问
 * 权限时直接打开, 否则以查看器标明的副本打开 (附录 D Q70 (b), D460 起可编辑).
 */
class ExplorerToolActivity : StandaloneActivity() {

    private val model: ExplorerToolViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        model.start(ToolRequest.of(intent))
    }

    @Composable
    override fun Content() {
        ExplorerToolScreen(
            model = model,
            onOpen = { view ->
                // An image result (to-image) opens with another app. zh-CN: 图片结果 (to-image) 用其他应用打开.
                if (ToolboxFiles.isSheet(view.file)) {
                    runCatching { startActivity(ViewerFiles.viewIntent(this, view.file, view.name, copy = view.copy)) }
                } else {
                    ToolboxFiles.open(this, view.file)
                }
            },
            onClose = ::finish,
        )
    }

}

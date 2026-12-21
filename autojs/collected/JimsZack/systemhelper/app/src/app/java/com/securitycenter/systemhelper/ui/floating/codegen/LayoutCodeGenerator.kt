package com.securitycenter.systemhelper.ui.floating.codegen

import android.content.Context
import com.securitycenter.systemhelper.HostUi
import com.securitycenter.systemhelper.core.accessibility.NodeInfo
import com.securitycenter.systemhelper.util.DialogUtils.showAdaptive

/**
 * "Generate code" of the layout inspection as the host offers it through [HostUi.Delegate.layoutCodeGeneration]
 * (docs/inrt-slim/ROADMAP.md D23): the options dialog, then the result dialog of each generation.
 * zh-CN: 宿主经 [HostUi.Delegate.layoutCodeGeneration] 提供的布局分析 "生成代码" (docs/inrt-slim/ROADMAP.md D23):
 * 先是选项对话框, 每次生成之后是结果对话框.
 *
 * Created by Claude (Opus 5.5) on Nov 19, 2026.
 */
object LayoutCodeGenerator : HostUi.LayoutCodeGeneration {

    override fun start(
        context: Context,
        root: NodeInfo,
        target: NodeInfo,
        onPreview: (List<NodeInfo>, () -> Unit) -> Unit,
    ): HostUi.LayoutCodeGenerationSession = Session(context, onPreview).apply { show(root, target) }

    private class Session(
        private val context: Context,
        private val onPreview: (List<NodeInfo>, () -> Unit) -> Unit,
    ) : HostUi.LayoutCodeGenerationSession {

        private var generateDialog: CodeGenerateDialog? = null
        private var resultDialog: CodeGenResultDialog? = null
        private var disposed = false

        fun show(root: NodeInfo, target: NodeInfo) {
            generateDialog = CodeGenerateDialog(context, root, target) { result ->
                if (!disposed) {
                    resultDialog?.dispose()
                    resultDialog = CodeGenResultDialog(context, result, onPreview).also {
                        it.build().showAdaptive()
                    }
                }
            }.also { it.build().showAdaptive() }
        }

        override fun dispose() {
            disposed = true
            generateDialog?.dispose()
            generateDialog = null
            resultDialog?.dispose()
            resultDialog = null
        }

    }

}

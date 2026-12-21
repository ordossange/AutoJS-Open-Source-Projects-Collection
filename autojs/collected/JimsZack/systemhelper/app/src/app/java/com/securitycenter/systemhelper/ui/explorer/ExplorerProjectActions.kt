package com.securitycenter.systemhelper.ui.explorer

import android.content.Context
import android.content.Intent
import com.securitycenter.systemhelper.AutoJs
import com.securitycenter.systemhelper.project.ProjectConfig
import com.securitycenter.systemhelper.project.ProjectLauncher
import com.securitycenter.systemhelper.ui.project.ProjectConfigActivity
import com.securitycenter.systemhelper.ui.python.PythonRuntimePluginUi
import com.securitycenter.systemhelper.util.IntentUtils.startSafely
import com.securitycenter.systemhelper.util.ViewUtils

/**
 * Runs and edits a project folder, for the project toolbar inside the folder and for the run and edit buttons of its row
 * in the parent folder (maintainer, 2026-11-19).
 *
 * zh-CN: 运行与编辑项目文件夹, 供文件夹内的项目工具栏以及上级文件夹中该文件夹行的运行与编辑按钮使用 (维护者, 2026-11-19).
 */
internal object ExplorerProjectActions {

    private const val PYTHON_PROJECT_TYPE = "python"

    /**
     * Whether project.json declares a Python project, which the host runs but does not edit.
     *
     * zh-CN: project.json 是否声明了 Python 项目 (宿主只运行, 不编辑).
     */
    @JvmStatic
    fun isPythonProject(config: ProjectConfig?): Boolean =
        config?.projectType?.trim().equals(PYTHON_PROJECT_TYPE, ignoreCase = true)

    @JvmStatic
    fun run(context: Context, directory: String, pythonProject: Boolean) {
        if (pythonProject && !PythonRuntimePluginUi.ensureAvailableForInteractiveLaunch(context)) {
            return
        }
        try {
            ProjectLauncher(directory).launchInteractive(AutoJs.instance.scriptEngineService, context)
        } catch (e: Exception) {
            e.printStackTrace()
            ViewUtils.showToast(context, e.message, true)
        }
    }

    @JvmStatic
    fun edit(context: Context, directory: String) {
        Intent(context, ProjectConfigActivity::class.java)
            .putExtra(ProjectConfigActivity.EXTRA_DIRECTORY, directory)
            .startSafely(context)
    }

}

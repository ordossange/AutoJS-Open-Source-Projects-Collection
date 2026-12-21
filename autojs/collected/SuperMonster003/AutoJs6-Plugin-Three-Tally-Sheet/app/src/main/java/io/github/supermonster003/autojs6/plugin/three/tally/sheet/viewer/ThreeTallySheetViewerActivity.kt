package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.AppearanceActivity
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.TallyTheme
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.ViewerSessions
import org.autojs.plugin.xlsx.api.XlsxActions

/**
 * The viewer entry (roadmap 5.5, D32, P3.1): `org.autojs.plugin.XLSX_VIEWER_OPEN` from the host with a session token,
 * `ACTION_VIEW` with the csv, tsv, xls, xlsx, xlsm and ods types from file managers and other apps, and the in-process
 * handle of the toolbox result page. All three show the same Compose viewer. A session token is claimed once (roadmap
 * P3.4); a later session reaches the same Activity through `onNewIntent` when it is on top (`FLAG_ACTIVITY_SINGLE_TOP`).
 * `ACTION_VIEW` and `ACTION_EDIT` both open a file editable when it can be (roadmap P12.5); while the editor has unsaved
 * changes, a new intent waits until the user saves or drops them.
 * zh-CN: 查看器入口 (路线图 5.5, D32, P3.1): 宿主带会话令牌发来的 `org.autojs.plugin.XLSX_VIEWER_OPEN`, 文件管理器与其他应用发来的
 * csv, tsv, xls, xlsx, xlsm, ods 类型 `ACTION_VIEW`, 以及工具箱结果页的进程内句柄. 三者显示同一个 Compose 查看器. 会话令牌只能认领一次
 * (路线图 P3.4); Activity 位于顶部时, 后来的会话经 `onNewIntent` 到达同一个 Activity (`FLAG_ACTIVITY_SINGLE_TOP`).
 * 文件能编辑时 `ACTION_VIEW` 与 `ACTION_EDIT` 都以可编辑状态打开 (路线图 P12.5); 编辑器有未保存的改动时, 新的 intent 等到用户保存或放弃改动之后再打开.
 *
 * The appearance (language, night mode, theme color) follows the plugin settings like the toolbox screens (roadmap
 * D153); a change never recreates the screen while the editor has unsaved changes, it applies at the next resume after
 * they were saved or dropped (the editor itself survives the recreation in the view model, roadmap P12.5).
 * zh-CN: 外观 (语言, 夜间模式, 主题色) 与工具箱界面一样跟随插件设置 (路线图 D153); 编辑器有未保存的改动期间外观变化不重建界面,
 * 改动保存或放弃后的下一次恢复时生效 (编辑器本身保存在视图模型中, 重建后仍在, 路线图 P12.5).
 */
class ThreeTallySheetViewerActivity : AppearanceActivity() {

    private val model: ViewerViewModel by viewModels()

    override fun holdsAppearance(): Boolean = model.edit.state?.dirty == true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!model.started && !handle(intent)) {
            finish()
            return
        }
        model.finisher = ::finish
        setContent {
            TallyTheme {
                ViewerScreen(model, onClose = ::finish)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        model.setVisible(true)
    }

    override fun onStop() {
        super.onStop()
        // A recreation (an appearance or configuration change) keeps the view on screen: the next instance starts at
        // once with the same model, so a script session never sees it hidden in between (D467, Q277).
        // zh-CN: 重建 (外观或配置变化) 时视图仍在屏幕上: 下一个实例立即以同一模型启动, 因此脚本会话不会在其间看到它被隐藏 (D467, Q277).
        if (!isChangingConfigurations) model.setVisible(false)
    }

    override fun onDestroy() {
        model.finisher = null
        super.onDestroy()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (handle(intent)) setIntent(intent)
    }

    /** Opens what [intent] carries; false when it carries nothing the viewer can show. zh-CN: 打开 [intent] 携带的内容; 没有可显示的内容时返回 false. */
    private fun handle(intent: Intent?): Boolean {
        val opening = opening(intent) ?: return false
        if (model.edit.state?.dirty == true) {
            model.defer(opening)
            return true
        }
        return opening.open()
    }

    /**
     * What [intent] opens, or null. A session token is claimed at once, so the host does not time out while the user
     * decides about unsaved changes.
     * zh-CN: [intent] 要打开的内容, 或 null. 会话令牌立即认领, 以免用户决定如何处理未保存的改动时宿主超时.
     */
    private fun opening(intent: Intent?): ViewerViewModel.Opening? {
        intent ?: return null
        val local = try {
            ViewerFiles.local(intent.getStringExtra(ViewerFiles.EXTRA_LOCAL))
        } catch (e: RuntimeException) {
            Log.w(TAG, "unreadable extras", e)
            null
        }
        val data = intent.data
        val action = intent.action
        return when {
            action == XlsxActions.VIEWER_ACTIVITY_ACTION || action == XlsxActions.PACKAGED_VIEWER_ACTIVITY_ACTION -> {
                val token = runCatching { intent.getStringExtra(XlsxActions.EXTRA_SESSION_TOKEN) }.getOrNull()
                val session = ViewerSessions.claim(token, model) ?: return null
                ViewerViewModel.Opening({ model.adopt(session) }, { session.viewClosed() })
            }
            local != null -> ViewerViewModel.Opening({
                model.openLocal(local)
                true
            }, {})
            (action == Intent.ACTION_VIEW || action == Intent.ACTION_EDIT) && data != null -> {
                val type = intent.type
                ViewerViewModel.Opening({
                    model.openUri(data, type)
                    true
                }, {})
            }
            else -> null
        }
    }

    private companion object {

        const val TAG = "TallyViewer"

    }

}

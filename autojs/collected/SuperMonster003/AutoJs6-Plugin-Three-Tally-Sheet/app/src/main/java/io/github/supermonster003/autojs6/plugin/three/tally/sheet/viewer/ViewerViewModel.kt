package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.app.Application
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.codegen.ScriptInput
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.CellWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.StreamingWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.RecentFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.MapValues
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditController
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.EditLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit.SaveTarget
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridState
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.OpenedFile
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.Selectable
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.SessionView
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.ViewState
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session.ViewerSession
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.MemorySource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.MemoryTable
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.OutputStream
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Keeps the open document of the viewer across configuration changes and deletes its copied file when the viewer is
 * gone (roadmap P3.1), and plays the viewer side of a script's session (roadmap P3.4): it shows the rows or file of
 * the session, follows `update` and `select`, reports taps as `select` events and ends the session when the user
 * closes the viewer or opens something else.
 * zh-CN: 在配置变化之间保留查看器打开的文档, 查看器结束时删除复制的文件 (路线图 P3.1), 并担任脚本会话的查看器一侧 (路线图 P3.4):
 * 显示会话的行或文件, 响应 `update` 与 `select`, 把点按作为 `select` 事件上报, 用户关闭查看器或打开其他内容时结束会话.
 */
internal class ViewerViewModel(application: Application) : AndroidViewModel(application), SessionView {

    private val density = application.resources.displayMetrics.density

    val document = ViewerDocument(density)

    val grid = GridState(density)

    /** The cell editor (roadmap P3.2, P3.3). zh-CN: 单元格编辑器 (路线图 P3.2, P3.3). */
    val edit = EditController(application, document, grid)

    /**
     * The content is read-only now (roadmap P12.5): "Read-only mode" is on, or no editor holds it (it cannot be edited,
     * or it opened read-only and the mode was not turned off yet).
     * zh-CN: 内容当前只读 (路线图 P12.5): "只读模式" 已开启, 或没有编辑器持有它 (无法编辑, 或以只读打开且尚未关闭只读模式).
     */
    val readOnly: Boolean get() = edit.readOnly || !edit.editing

    /**
     * Something to open that waits while the editor has unsaved changes: [open] it once they are saved or dropped, or
     * [cancel] it.
     * zh-CN: 编辑器有未保存的改动时等待打开的内容: 改动保存或放弃后 [open], 或者 [cancel].
     */
    class Opening(val open: () -> Boolean, val cancel: () -> Unit)

    /** The [Opening] that waits for the user (main thread). zh-CN: 等待用户决定的 [Opening] (主线程). */
    var deferred by mutableStateOf<Opening?>(null)
        private set

    /** The title shown in the top bar: the file name or the session title. zh-CN: 顶栏显示的标题: 文件名或会话标题. */
    var title by mutableStateOf<String?>(null)
        private set

    /**
     * The file shown is a copy of a file manager result (appendix D Q70 (b), D178); it opens editable (D460) and "Save"
     * never writes back.
     * zh-CN: 显示的是文件管理器结果的副本 (附录 D Q70 (b), D178); 它打开即可编辑 (D460), "保存" 从不回写.
     */
    var copy by mutableStateOf(false)
        private set

    /**
     * The format of the content shown (`xlsx`, `csv`, ...), for the drawer's header (roadmap P12.6); null for a script's
     * memory table.
     * zh-CN: 当前内容的格式 (`xlsx`, `csv` 等), 供抽屉头部显示 (路线图 P12.6); 脚本的内存表为 null.
     */
    val format: String?
        get() = edit.state?.format ?: document.format

    /**
     * A script session shows the content: the viewer cannot switch to another file (roadmap P12.6).
     * zh-CN: 当前显示的是脚本会话的内容: 查看器不能切换到别的文件 (路线图 P12.6).
     */
    val scripted: Boolean
        get() = edit.block == EditLimits.Block.SESSION

    /** What a tap reports to the session. zh-CN: 点按向会话上报的对象. */
    var selectable by mutableStateOf(Selectable.NONE)
        private set

    /** An intent was handled; a recreated activity does not open it again. zh-CN: 已处理过 intent; 重建的 Activity 不再重复打开. */
    var started = false
        private set

    /** Finishes the current Activity; set while one is alive. zh-CN: 结束当前 Activity; 有存活的 Activity 时设置. */
    var finisher: (() -> Unit)? = null
        set(value) {
            field = value
            if (value != null && finishPending) {
                finishPending = false
                value()
            }
        }

    private var finishPending = false

    private val main = Handler(Looper.getMainLooper())

    @Volatile
    private var entry: ViewerEntry? = null

    /** Where "Save" writes; null for a script session (main thread). zh-CN: "保存" 写入的位置; 脚本会话为 null (主线程). */
    private var origin: SaveTarget? = null

    /** The password the file opened with. zh-CN: 打开文件所用的密码. */
    @Volatile
    private var password: String? = null

    /** How the file opens, again after a password (roadmap P12.5). zh-CN: 文件的打开方式, 输入密码后再次使用 (路线图 P12.5). */
    private var start = EditController.Start.EDIT

    /**
     * The file recorded in the recent files once it opened (roadmap P12.6, Q265): a real path the plugin can read, never
     * a result copy, a temporary copy or a script session.
     * zh-CN: 打开成功后记入最近文件的文件 (路线图 P12.6, Q265): 插件能读取的真实路径; 结果副本, 临时副本与脚本会话都不记.
     */
    private var recent: File? = null

    /** Counts [load] calls, so a late [Located] of an earlier file is dropped (main thread). zh-CN: [load] 的调用次数, 用于丢弃之前文件迟到的 [Located] (主线程). */
    private var loads = 0

    /**
     * The path of the file shown, when it has one the plugin can read (roadmap P12.6): the drawer leaves it out of the
     * recent files and the file browser starts in its folder.
     * zh-CN: 当前文件在插件能读取时的路径 (路线图 P12.6): 抽屉的最近文件不列出它, 文件浏览器从它所在的文件夹开始.
     */
    var shownPath by mutableStateOf<String?>(null)
        private set

    /** The session shown; main thread. zh-CN: 当前显示的会话; 主线程. */
    @Volatile
    private var session: ViewerSession? = null

    @Volatile
    private var visible = false

    @Volatile
    private var cleared = false

    /** [adopt] is running; read by `sessionState` on binder threads. zh-CN: [adopt] 正在运行; 由 binder 线程上的 `sessionState` 读取. */
    @Volatile
    private var adopting = false

    private val rowsPending = AtomicBoolean(false)

    /** A `select` that waits for the debounced reload of rows (main thread). zh-CN: 等待行的防抖重载的 `select` (主线程). */
    private var deferredSelect: IntArray? = null

    /**
     * The last `select` (source row, shown column or 0) the grid has not shown yet; [sessionState] reports it, so `state()`
     * right after `select` agrees with it even while the main thread is busy (any thread).
     * zh-CN: 网格尚未显示的最近一次 `select` (源行, 显示列或 0); [sessionState] 报告它, 使紧跟 `select` 的 `state()` 在主线程忙时也与之一致 (任意线程).
     */
    @Volatile
    private var requestedSelect: IntArray? = null

    /**
     * Opens a content or file URI from `ACTION_VIEW` or `ACTION_EDIT`; both open editable when the file can be edited
     * (roadmap P12.5), a csv or tsv of any size within the whole load bounds included (D465).
     * zh-CN: 打开 `ACTION_VIEW` 或 `ACTION_EDIT` 发来的 content 或 file URI; 文件能编辑时两者都以可编辑状态打开 (路线图 P12.5), 包括整份载入上限之内
     * 任意大小的 csv 或 tsv (D465).
     */
    fun openUri(uri: Uri, mime: String?) {
        endSession()
        abandonEdit()
        started = true
        val context = getApplication<Application>()
        title = null
        val real = RecentPaths.of(uri)
        // A view grant of the system "Files" app is read-only; "Save" then writes the real path when it can (D461).
        // zh-CN: 系统 "文件" 应用给的查看授权只能读取; 这时 "保存" 在能写入时写入真实路径 (D461).
        origin = ViewerFiles.saveTarget(context, uri, real)
        copy = false
        start = EditController.Start.EDIT
        recent = real
        shownPath = recent?.path
        var name: String? = null
        // A URI without a path (Files by Google and other apps' providers) is matched to its file once copied (D461).
        // zh-CN: 不含路径的 URI (Files by Google 等其他应用的提供程序) 在复制后再对应到它的文件 (D461).
        val locate: ((ViewerEntry) -> Located?)? = if (real != null) null else { copied ->
            RecentPaths.find(context, uri, name, copied.file)?.let { found -> Located(ViewerFiles.saveTarget(context, uri, found), found) }
        }
        load(null, locate) {
            name = ViewerFiles.displayName(context, uri)
            title(name)
            ViewerFiles.copy(context, uri, mime)
        }
    }

    /** Where "Save" writes and the recent file, found after the content was copied. zh-CN: 内容复制后找到的 "保存" 位置与最近文件. */
    private class Located(val target: SaveTarget, val file: File)

    /**
     * Opens a file of this plugin handed over by the toolbox or the file manager tools; a result [copy][ViewerEntry.copy]
     * has nowhere to save but "Save as".
     * zh-CN: 打开工具箱或文件管理器工具交来的本插件文件; 结果副本 ([ViewerEntry.copy]) 只能 "另存为".
     */
    fun openLocal(local: ViewerEntry) {
        endSession()
        abandonEdit()
        started = true
        val context = getApplication<Application>()
        title = local.displayName
        origin = if (local.copy) null else SaveTarget.Local(local.file)
        copy = local.copy
        // A result copy opens editable like any file, saved through "Save as" (D460, replaces D446).
        // zh-CN: 结果副本与其他文件一样打开即可编辑, 经 "另存为" 保存 (D460, 取代 D446).
        start = if (local.readOnly) EditController.Start.VIEW else EditController.Start.EDIT
        recent = local.file.takeIf { !local.copy && !local.owns }
        shownPath = recent?.path
        load(null) { ViewerFiles.writable(context, local) }
    }

    /**
     * Opens [file] from the drawer (a recent file or "Open a spreadsheet", roadmap P12.6), once unsaved changes are saved
     * or dropped (the question of [defer]).
     * zh-CN: 从抽屉打开 [file] (最近文件或 "打开表格", 路线图 P12.6), 有未保存的改动时先经 [defer] 询问保存或放弃.
     */
    fun switchTo(file: File) = switchTo { openLocal(ViewerEntry(file, file.name, owns = false)) }

    /** Opens [uri] picked with the system picker from the drawer, as [switchTo]. zh-CN: 打开在抽屉里用系统选择器选取的 [uri], 同 [switchTo]. */
    fun switchTo(uri: Uri, mime: String?) = switchTo { openUri(uri, mime) }

    private fun switchTo(open: () -> Unit) {
        val opening = Opening({
            open()
            true
        }, {})
        if (edit.state?.dirty == true) defer(opening) else opening.open()
    }

    /**
     * The file the "Script code" of the viewer reads (roadmap P12.4): where it was opened from (unknown for a result
     * copy), its name and whether it needed a password.
     * zh-CN: 查看器 "脚本代码" 读取的文件 (路线图 P12.4): 打开时的位置 (结果副本为未知), 名称, 以及是否需要密码.
     */
    fun scriptInput(fallbackName: String): ScriptInput {
        val location = when (val target = origin) {
            is SaveTarget.Remote -> target.uri.toString()
            is SaveTarget.Local -> target.file.absolutePath
            null -> null
        }
        return ScriptInput(location, title ?: fallbackName, !password.isNullOrEmpty())
    }

    /** Opens the file again with [password]. zh-CN: 用 [password] 重新打开文件. */
    fun submitPassword(password: String) {
        val current = entry ?: return
        load(password) { current }
    }

    /**
     * Loads the entry [resolve] gives (document thread); [locate] may then find where "Save" writes and the recent file
     * (a URI without a path, D461), before an encrypted copy is decrypted in place.
     * zh-CN: 载入 [resolve] 给出的条目 (文档线程); 之后 [locate] 可以找出 "保存" 的位置与最近文件 (不含路径的 URI, D461), 在加密副本原地解密之前进行.
     */
    private fun load(password: String?, locate: ((ViewerEntry) -> Located?)? = null, resolve: () -> ViewerEntry) {
        this.password = password
        grid.reset()
        var target = origin
        val how = start
        val name = title
        val token = edit.reset()
        var record = recent
        val context = getApplication<Application>()
        val loading = ++loads
        document.load {
            val next = resolve()
            swap(next)
            locate?.invoke(next)?.let { found ->
                target = found.target
                record = found.file
                main.post {
                    if (loading == loads) {
                        origin = found.target
                        recent = found.file
                        shownPath = found.file.path
                    }
                }
            }
            // The file opens editable at once when it can be (roadmap P12.5, Q258 (a)). zh-CN: 文件能编辑时打开后立即可编辑 (路线图 P12.5, Q258 (a)).
            edit.attach(ViewerFiles.open(next, password), target, next, password, name, how, token).also {
                // Recorded once it opened (roadmap P12.6). zh-CN: 打开成功后再记入最近文件 (路线图 P12.6).
                if (record != null && record.isFile) RecentFiles.add(context, record)
            }
        }
    }

    /** Makes [next] the entry and deletes the previous copy; document thread. zh-CN: 把 [next] 设为当前条目并删除之前的副本; 文档线程. */
    private fun swap(next: ViewerEntry?) {
        val previous = entry
        if (next !== previous) {
            entry = next
            ViewerFiles.release(previous)
        }
    }

    private fun title(name: String?) {
        main.post { title = name }
    }

    // Editing (roadmap P3.2). zh-CN: 编辑 (路线图 P3.2).

    /**
     * Enters the editor when it does not hold the content yet (it does after an editable file opened, roadmap P12.5);
     * [done] gets [EditController.Result.Blocked] when the content cannot be edited.
     * zh-CN: 编辑器尚未持有内容时进入编辑器 (可编辑的文件打开后已经持有, 路线图 P12.5); 内容无法编辑时 [done] 得到 [EditController.Result.Blocked].
     */
    fun startEdit(done: (EditController.Result) -> Unit) {
        edit.enter(origin, { entry }, session != null, password, title, done)
    }

    /**
     * Turns "Read-only mode" [on] or off (roadmap P12.5, Q259 (a)): with the editor it only locks or unlocks the input;
     * without it, turning it off loads the content for editing (a large csv), which a limit may refuse. [done] gets
     * [EditController.Result.Blocked] when the content cannot be edited.
     * zh-CN: 开启或关闭 "只读模式" (路线图 P12.5, Q259 (a)): 有编辑器时只锁住或解锁输入; 没有编辑器时, 关闭它会载入内容以供编辑 (大 csv),
     * 可能被上限拦下. 内容无法编辑时 [done] 得到 [EditController.Result.Blocked].
     */
    fun setReadOnly(on: Boolean, done: (EditController.Result) -> Unit) {
        val block = edit.block
        when {
            block != null -> done(EditController.Result.Blocked(block))
            edit.editing -> edit.setReadOnly(on, done)
            !on -> startEdit(done)
        }
    }

    /**
     * Leaves the editor and shows the file again: the one the last save wrote, else the file as it was opened (the
     * unsaved changes are dropped).
     * zh-CN: 退出编辑器并重新显示文件: 上次保存写出的文件, 否则为打开时的文件 (未保存的改动被放弃).
     */
    fun leaveEdit() {
        if (!edit.editing) return
        edit.leave()
        grid.anchor = null
        document.load(quiet = true, sheet = document.frame?.sheet?.index) {
            val saved = edit.close()
            val next = saved ?: entry ?: throw XlsxFailure.io("the file is gone")
            swap(next)
            ViewerFiles.open(next, password)
        }
    }

    /** Saves as [uri]; later saves go there. zh-CN: 另存为 [uri]; 之后的保存写入该位置. */
    fun saveEditAs(uri: Uri, fallback: String, done: (EditController.Result) -> Unit) {
        val name = ViewerFiles.displayName(getApplication(), uri)
        edit.saveAs(uri, name, fallback) { result ->
            if (result is EditController.Result.Saved) {
                origin = SaveTarget.Remote(uri)
                copy = false
                // The new file is the one shown, and a recent file when it has a path (roadmap P12.6).
                // zh-CN: 新文件成为当前文件, 有路径时也记入最近文件 (路线图 P12.6).
                val saved = RecentPaths.of(uri)?.takeIf { it.isFile }
                shownPath = saved?.path
                recent = saved
                saved?.let { RecentFiles.add(getApplication(), it) }
                result.name?.let { title = it }
            }
            done(result)
        }
    }

    /** Drops the editor without showing its file, before something else opens. zh-CN: 在打开其他内容之前丢弃编辑器, 不显示其文件. */
    private fun abandonEdit() {
        val waiting = deferred
        deferred = null
        waiting?.cancel?.invoke()
        if (!edit.editing && !edit.busy) return
        edit.leave()
        grid.anchor = null
        document.withSource { _, _ -> ViewerFiles.release(edit.close()) }
    }

    /** Holds [next] until the user saves or drops the changes. zh-CN: 保留 [next], 直到用户保存或放弃改动. */
    fun defer(next: Opening) {
        val previous = deferred
        deferred = next
        previous?.cancel?.invoke()
    }

    /** Opens the [deferred] content ([proceed]) or cancels it. zh-CN: 打开 [deferred] 的内容 ([proceed]) 或取消它. */
    fun resolveDeferred(proceed: Boolean) {
        val waiting = deferred ?: return
        deferred = null
        if (proceed) waiting.open() else waiting.cancel()
    }

    // Script sessions (roadmap P3.4). zh-CN: 脚本会话 (路线图 P3.4).

    /** Shows [next], which the Activity claimed; false when it ended meanwhile. zh-CN: 显示 Activity 认领的 [next]; 其间已结束时返回 false. */
    fun adopt(next: ViewerSession): Boolean {
        // Until the document starts loading the new content, `state()` of the new session must not report the frame of
        // the previous one. zh-CN: 在文档开始加载新内容之前, 新会话的 `state()` 不能报告之前内容的帧.
        adopting = true
        try {
            val adoption = next.adopt(this) ?: return false
            abandonEdit()
            val previous = session
            session = next
            if (previous != null && previous !== next) previous.viewClosed()
            started = true
            origin = null
            copy = false
            recent = null
            shownPath = null
            password = null
            // A script's table stays read-only (D133, roadmap P12.5). zh-CN: 脚本的表格保持只读 (D133, 路线图 P12.5).
            edit.lock(EditLimits.Block.SESSION)
            title = next.options.title ?: next.options.displayName
            selectable = next.options.selectable
            grid.reset()
            requestedSelect = adoption.select
            when {
                adoption.file != null -> showFile(adoption.file)
                // A takeover (D114) by a row session clears the previous content until chunk 0 arrives. zh-CN: 行会话接管 (D114) 时清空之前的内容, 直到第 0 块到达.
                adoption.rows || (previous != null && next.options.rows) -> showRows(next, quiet = false)
            }
            adoption.select?.let(::applySelect)
            return true
        } finally {
            adopting = false
        }
    }

    private fun showRows(target: ViewerSession, quiet: Boolean) {
        document.load(quiet) {
            swap(null)
            MemorySource(target.table() ?: MemoryTable.of(emptyList(), target.options.columns, false), ViewerSession.MEMORY_SHEET)
        }
    }

    private fun showFile(file: OpenedFile) {
        grid.reset()
        document.load(sheet = file.sheet) {
            swap(file.entry)
            file.source
        }
    }

    override fun onSessionRows(session: ViewerSession) {
        if (!rowsPending.compareAndSet(false, true)) return
        main.postDelayed({
            rowsPending.set(false)
            val select = deferredSelect
            deferredSelect = null
            if (!cleared && this.session === session) {
                showRows(session, quiet = true)
                select?.let(::applySelect)
            } else if (select != null) {
                settle(select)
            }
        }, ROWS_DEBOUNCE_MS)
    }

    override fun onSessionFile(session: ViewerSession, file: OpenedFile) {
        main.post {
            if (cleared || this.session !== session) file.release() else showFile(file)
        }
    }

    override fun onSessionSelect(session: ViewerSession, row: Int, column: Int?) {
        val request = intArrayOf(row, column ?: 0)
        requestedSelect = request
        main.post {
            if (cleared || this.session !== session) return@post settle(request)
            // A `select` right after `update(rows)` waits for the reload, so it reaches the new rows. zh-CN: 紧跟 `update(rows)` 的 `select` 等待重载, 以便选中新的行.
            if (rowsPending.get()) deferredSelect = request else applySelect(request)
        }
    }

    override fun onSessionFinish(session: ViewerSession) {
        main.post {
            if (this.session !== session) return@post
            finishActivity()
        }
    }

    override fun onSessionTakeOver(previous: ViewerSession, next: ViewerSession) {
        main.post {
            when {
                // The user closed the viewer or opened something else meanwhile. zh-CN: 其间用户关闭了查看器或打开了其他内容.
                cleared || session !== previous -> next.viewClosed()
                // The host closed [next] with `finish` before the viewer adopted it. zh-CN: 查看器接收 [next] 之前宿主以 `finish` 关闭了它.
                !adopt(next) -> {
                    endSession()
                    finishActivity()
                }
            }
        }
    }

    override fun sessionVisible(): Boolean = visible

    private fun finishActivity() {
        val finish = finisher
        if (finish != null) finish() else finishPending = true
    }

    override fun sessionState(): ViewState {
        // A frame shown while a new content loads belongs to the previous one. zh-CN: 新内容加载期间显示的帧属于之前的内容.
        val adopting = adopting
        val frame = document.frame.takeUnless { adopting || document.phase == ViewerDocument.Phase.Loading }
        val selection = grid.selection
        val request = requestedSelect
        val row = when {
            request != null -> request[0]
            frame != null && selection != null -> frame.sourceRow(selection.row)
            else -> 0
        }
        val column = if (request != null) request[1].takeIf { it > 0 } ?: selection?.column ?: 1 else selection?.column ?: 0
        val stale = adopting || rowsPending.get() || document.loading()
        return ViewState(frame?.sheet?.name, row, column, frame?.rows ?: 0, frame?.columns ?: 0, visible, stale)
    }

    /**
     * Selects the source row of [request] (and its shown column, 0 for the current one) once its rows are read.
     * zh-CN: 读取到 [request] 的源行后选中它 (以及其显示列, 0 表示当前列).
     */
    private fun applySelect(request: IntArray) {
        document.reach(request[0]) { display ->
            if (display != null) {
                val shown = request[1].takeIf { it > 0 } ?: grid.selection?.column ?: 1
                grid.frame = document.frame
                grid.selection = CellRef(display, shown)
                grid.reveal(display, shown)
            }
            settle(request)
        }
    }

    /** The grid shows [request] now, or never will. zh-CN: 网格已显示 [request], 或不会再显示. */
    private fun settle(request: IntArray) {
        if (requestedSelect === request) requestedSelect = null
    }

    /**
     * Reports a tap on display [row], [column] (1 for the row header) to the session as a `select` event.
     * zh-CN: 把显示行 [row], 列 [column] (行号列为 1) 上的点按作为 `select` 事件上报给会话.
     */
    fun reportSelection(row: Int, column: Int) {
        val target = session ?: return
        if (target.options.selectable == Selectable.NONE || !target.hostOpen) return
        val frame = document.frame ?: return
        val source = frame.sourceRow(row)
        val sheet = frame.sheet.name
        document.rowValues(source) { values -> target.reportSelect(sheet, source, column, values) }
    }

    fun setVisible(shown: Boolean) {
        visible = shown
    }

    /**
     * Saves the memory table shown as a new xlsx or csv file at [uri] (roadmap P3.4: a memory table cannot be saved,
     * only saved as); [done] gets the outcome on the main thread.
     * zh-CN: 把显示的内存表另存为 [uri] 处的新 xlsx 或 csv 文件 (路线图 P3.4: 内存表不能保存, 只能另存为); [done] 在主线程上得到结果.
     */
    fun saveAs(uri: Uri, format: String, done: (Boolean) -> Unit) {
        val resolver = getApplication<Application>().contentResolver
        val cacheDir = getApplication<Application>().cacheDir
        document.withSource { source, _ ->
            val table = (source as? MemorySource)?.table
            val ok = table != null && runCatching {
                val out: OutputStream = runCatching { resolver.openOutputStream(uri, "wt") }.getOrNull()
                    ?: resolver.openOutputStream(uri, "w") ?: error("no output stream for $uri")
                out.use { writeTable(table, format, it, cacheDir) }
            }.onFailure { Log.w(TAG, "save as failed", it) }.isSuccess
            main.post { done(ok) }
        }
    }

    /**
     * Saves the bytes of picture [float] as they are in the file to [uri] (roadmap P8.4).
     * zh-CN: 把图片 [float] 在文件中的原始字节保存到 [uri] (路线图 P8.4).
     */
    fun savePicture(uri: Uri, float: SheetFloat, done: (Boolean) -> Unit) {
        val resolver = getApplication<Application>().contentResolver
        document.withSource { _, content ->
            val ok = runCatching {
                val bytes = content?.pictureData(float) ?: error("no data for picture ${float.index}")
                val out: OutputStream = runCatching { resolver.openOutputStream(uri, "wt") }.getOrNull()
                    ?: resolver.openOutputStream(uri, "w") ?: error("no output stream for $uri")
                out.use { it.write(bytes) }
            }.onFailure { Log.w(TAG, "save picture failed", it) }.isSuccess
            main.post { done(ok) }
        }
    }

    private fun writeTable(table: MemoryTable, format: String, out: OutputStream, cacheDir: java.io.File) {
        val writer = StreamingWriter.create(XlsxOptions(MapValues(mapOf(XlsxContract.KEY_FORMAT to format)))) { out }
        try {
            writer.addSheet(XlsxOptions(MapValues(mapOf(XlsxContract.KEY_NAME to ViewerSession.MEMORY_SHEET, XlsxContract.KEY_HEADER to false))))
            writer.addRows(listOf(table.columns.map { it.title ?: it.key }), CellWriter.Choice.NONE)
            table.rows.chunked(SAVE_BATCH).forEach { batch ->
                writer.addRows(batch.map { row -> (1..table.columns.size).map { cell(table.value(row, it)) } }, CellWriter.Choice.NONE)
            }
            writer.finish(out, cacheDir, null)
        } catch (e: Throwable) {
            runCatching { writer.discard() }
            throw e
        }
    }

    /** A value the writer takes as a plain cell. zh-CN: 写入器作为普通单元格接受的值. */
    private fun cell(value: Any?): Any? = when (value) {
        is Map<*, *>, is List<*> -> MemoryTable.text(value)
        is Double -> value.takeIf { it.isFinite() }
        is Float -> value.takeIf { it.isFinite() }?.toDouble()
        else -> value
    }

    /** The user moved on from the session (closed it, or opened something else). zh-CN: 用户离开了会话 (关闭它或打开其他内容). */
    private fun endSession() {
        val current = session ?: return
        session = null
        selectable = Selectable.NONE
        current.viewClosed()
    }

    override fun onCleared() {
        cleared = true
        // Back while a csv loads whole stops the load (D465). zh-CN: csv 整份载入时按返回键会停止载入 (D465).
        edit.cancelLoad()
        endSession()
        val waiting = deferred
        deferred = null
        waiting?.cancel?.invoke()
        edit.leave()
        document.close {
            ViewerFiles.release(edit.close())
            ViewerFiles.release(entry)
            entry = null
        }
    }

    private companion object {

        const val TAG = "TallyViewer"

        /** Row chunks of one `update` arrive back to back; show them once. zh-CN: 一次 `update` 的行块接连到达; 只显示一次. */
        const val ROWS_DEBOUNCE_MS = 50L

        const val SAVE_BATCH = 1000

    }

}

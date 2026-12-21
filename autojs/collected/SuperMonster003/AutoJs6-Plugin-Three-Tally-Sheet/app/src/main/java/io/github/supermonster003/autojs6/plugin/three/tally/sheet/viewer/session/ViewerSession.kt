package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session

import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.RemoteException
import android.util.Log
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowJson
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.service.Answers
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerEntry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.MemoryTable
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSource
import org.autojs.plugin.xlsx.api.IXlsxViewerCallback
import org.autojs.plugin.xlsx.api.XlsxContract
import java.nio.charset.StandardCharsets
import java.security.MessageDigest
import java.security.SecureRandom
import java.util.Date

/**
 * An opened file of a session, owned by whoever holds it last: the session until the viewer adopts it, then the viewer.
 * zh-CN: 会话打开的文件, 归最后持有者所有: 查看器认领之前归会话, 之后归查看器.
 */
internal class OpenedFile(val source: ViewerSource, val entry: ViewerEntry, val sheet: Int) {

    fun release() {
        runCatching { source.close() }
        ViewerFiles.release(entry)
    }

}

/** What `getState` reports of the viewer. zh-CN: `getState` 报告的查看器状态. */
internal class ViewState(
    val sheet: String?,
    val row: Int,
    val col: Int,
    val rows: Int,
    val cols: Int,
    val visible: Boolean,
    /** The viewer still reads the content last given (its rows and columns are older). zh-CN: 查看器仍在读取最近给出的内容 (行列数是旧的). */
    val stale: Boolean = false,
)

/** The content a viewer starts with after adopting a session. zh-CN: 查看器认领会话后首先显示的内容. */
internal class Adoption(val file: OpenedFile?, val rows: Boolean, val select: IntArray?)

/**
 * The viewer side of a session (the view model). Calls arrive on any thread.
 * zh-CN: 会话的查看器一侧 (视图模型). 调用可能来自任何线程.
 */
internal interface SessionView {

    /** The rows of a memory table changed. zh-CN: 内存表的行发生了变化. */
    fun onSessionRows(session: ViewerSession)

    /** [file] replaces the content; the view owns it from now on. zh-CN: [file] 取代当前内容; 此后归视图所有. */
    fun onSessionFile(session: ViewerSession, file: OpenedFile)

    /** The host selects the 1-based source [row] (and [column] when not null). zh-CN: 宿主选中 1 基源行 [row] (以及非 null 时的 [column]). */
    fun onSessionSelect(session: ViewerSession, row: Int, column: Int?)

    /** The host finished the viewer (`close` with `finish`), or a later session took over. zh-CN: 宿主结束了查看器 (带 `finish` 的 `close`), 或后来的会话接手. */
    fun onSessionFinish(session: ViewerSession)

    /**
     * [next] takes over this view from [previous], which ended with `replaced` (roadmap Q36 (b), D114); any thread.
     * zh-CN: [next] 从 [previous] 手里接管本视图, [previous] 已以 `replaced` 结束 (路线图 Q36 (b), D114); 任意线程.
     */
    fun onSessionTakeOver(previous: ViewerSession, next: ViewerSession)

    /** Whether the view is on screen (`state().visible`); any thread. zh-CN: 视图是否在屏幕上 (`state().visible`); 任意线程. */
    fun sessionVisible(): Boolean

    fun sessionState(): ViewState

}

/**
 * One `openViewer` session (roadmap P3.4, host contract "Viewer Sessions"): a random token the Activity claims within
 * `VIEWER_CLAIM_TIMEOUT_MS`, the content (a memory table of row chunks, or an opened file), and the event stream to the
 * host's [callback], which ends exactly once with `onClosed`. `close` without `finish` ends the stream silently and
 * leaves the viewer to the user, also before the claim (a script that exits right after `xlsx.view`); host death does the
 * same.
 * zh-CN: 一个 `openViewer` 会话 (路线图 P3.4, 宿主契约 "Viewer Sessions"): Activity 须在 `VIEWER_CLAIM_TIMEOUT_MS` 内认领的随机令牌,
 * 内容 (由行块组成的内存表, 或已打开的文件), 以及发往宿主 [callback] 的事件流, 事件流以 `onClosed` 结束且只结束一次. 不带 `finish`
 * 的 `close` 静默结束事件流, 查看器留给用户, 认领之前也是如此 (脚本在 `xlsx.view` 之后立即退出); 宿主进程死亡时同样处理.
 */
internal class ViewerSession(
    val hostToken: String,
    val version: Int,
    val options: SessionOptions,
    private val callback: IXlsxViewerCallback,
    file: OpenedFile?,
) {

    val token: String = ByteArray(TOKEN_BYTES).also { RANDOM.nextBytes(it) }.joinToString("") { "%02x".format(it) }

    private val tokenBytes = token.toByteArray(StandardCharsets.US_ASCII)

    private val lock = Any()

    /** The host may call and receives events. zh-CN: 宿主可以调用并接收事件. */
    @Volatile
    var hostOpen = true
        private set

    private var claimed = false

    private var released = false

    private var view: SessionView? = null

    private var rows: ArrayList<Any?>? = if (options.rows) ArrayList() else null

    private var file: OpenedFile? = file

    private var pendingSelect: IntArray? = null

    /** How the next file of `update` is read. zh-CN: `update` 的下一个文件的读取方式. */
    @Volatile
    var fileOptions: FileOptions = options.file

    /** The session this one replaced, until the claim. zh-CN: 本会话取代的会话, 保留到认领时. */
    internal var replaces: ViewerSession? = null

    /**
     * The view a takeover handed this session to, until the view adopts it (roadmap Q36 (b), D114).
     * zh-CN: 接管时本会话交给的视图, 直到该视图接收本会话 (路线图 Q36 (b), D114).
     */
    @Volatile
    private var assigned: SessionView? = null

    internal val timeout = Runnable { expire() }

    private val death = IBinder.DeathRecipient { endHost(null, false) }

    init {
        callback.asBinder().linkToDeath(death, 0)
    }

    fun matches(candidate: String): Boolean = MessageDigest.isEqual(tokenBytes, candidate.toByteArray(StandardCharsets.US_ASCII))

    /** True once: the first Activity with the token gets the session. zh-CN: 只成功一次: 第一个持有令牌的 Activity 得到会话. */
    fun claim(): Boolean = synchronized(lock) {
        if (claimed || released) false else true.also { claimed = true }
    }

    /**
     * Claims the session for [view] at once, without the claim timeout (roadmap Q36 (b), D114); false when it was claimed
     * or ended.
     * zh-CN: 立即为 [view] 认领本会话, 不计认领超时 (路线图 Q36 (b), D114); 已被认领或已结束时为 false.
     */
    fun assign(view: SessionView): Boolean = synchronized(lock) {
        if (claimed || released || !hostOpen) return false
        claimed = true
        assigned = view
        true
    }

    /** Hands the content to [view]; null when the session ended before. zh-CN: 把内容交给 [view]; 会话已先行结束时为 null. */
    fun adopt(view: SessionView): Adoption? = synchronized(lock) {
        assigned = null
        if (released) return null
        this.view = view
        val opened = file
        file = null
        Adoption(opened, opened == null && rows != null, pendingSelect.also { pendingSelect = null })
    }

    fun viewOf(): SessionView? = synchronized(lock) { view }

    /** Chunk 0 replaces the rows, later chunks append (host contract "Viewer Sessions"). zh-CN: 第 0 块替换行, 之后的块追加 (宿主契约 "Viewer Sessions"). */
    fun updateRows(index: Int, chunk: List<Any?>) {
        var drop: OpenedFile? = null
        val target: SessionView?
        synchronized(lock) {
            checkOpen()
            val limit = SheetLimits.XLSX.maxRows.toLong() + if (options.header) 1 else 0
            val current = rows
            if (index == 0 || current == null) {
                if (chunk.size > limit) throw tooMany(chunk.size.toLong(), limit)
                rows = ArrayList(chunk)
                drop = file
                file = null
            } else {
                if (current.size.toLong() + chunk.size > limit) throw tooMany(current.size.toLong() + chunk.size, limit)
                current.addAll(chunk)
            }
            target = view
        }
        drop?.release()
        target?.onSessionRows(this)
    }

    /** [next] replaces the content; it is released when the session has ended. zh-CN: [next] 取代当前内容; 会话已结束时将其释放. */
    fun updateFile(next: OpenedFile) {
        var drop: OpenedFile? = null
        var target: SessionView? = null
        var open = false
        synchronized(lock) {
            if (!hostOpen || released) {
                drop = next
            } else {
                open = true
                rows = null
                target = view
                if (target == null) {
                    drop = file
                    file = next
                }
            }
        }
        drop?.release()
        if (!open) throw closed()
        target?.onSessionFile(this, next)
    }

    /** The memory table now, or null for a file. zh-CN: 当前的内存表, 文件时为 null. */
    fun table(): MemoryTable? {
        val copy = synchronized(lock) { rows?.let { ArrayList(it) } } ?: return null
        return MemoryTable.of(copy, options.columns, options.header)
    }

    /**
     * Selects source [row] and source [column] (roadmap D98); a column a file's `columns` leave out selects the row only.
     * zh-CN: 选中源行 [row] 与源列 [column] (路线图 D98); 文件的 `columns` 未包含的列只选中行.
     */
    fun select(row: Int, column: Int?) {
        val shown = column?.let(::shownColumn)
        val target = synchronized(lock) {
            checkOpen()
            view.also { if (it == null) pendingSelect = intArrayOf(row, shown ?: 0) }
        }
        target?.onSessionSelect(this, row, shown)
    }

    /**
     * The source column of shown [column] (roadmap D98): its place in `columns` for rows, the sheet column a file's
     * `columns` pick.
     * zh-CN: 显示列 [column] 对应的源列号 (路线图 D98): 行会话为其在 `columns` 中的序号, 文件为 `columns` 选取的工作表列.
     */
    fun sourceColumn(column: Int): Int =
        if (options.rows) column else options.columns?.getOrNull(column - 1)?.let { SessionOptions.letterIndex(it.key) } ?: column

    /** The shown column of source [column], or null when a file's `columns` leave it out. zh-CN: 源列 [column] 的显示列号, 文件的 `columns` 未包含时为 null. */
    fun shownColumn(column: Int): Int? {
        val columns = options.columns
        if (options.rows || columns == null) return column
        return columns.indexOfFirst { SessionOptions.letterIndex(it.key) == column }.takeIf { it >= 0 }?.plus(1)
    }

    /**
     * Sends a `select` event (roadmap D98): [row] is the 1-based source row, [column] the 1-based shown column (sent as
     * its source column), [values] the shown values of the row.
     * zh-CN: 发送 `select` 事件 (路线图 D98): [row] 为 1 基源行号, [column] 为 1 基显示列号 (以其源列号发出), [values] 为该行显示的
     * 各列的值.
     */
    fun reportSelect(sheet: String?, row: Int, column: Int, values: List<Any?>) {
        if (!hostOpen || options.selectable == Selectable.NONE) return
        val event = Answers.success(version).apply {
            sheet?.let { putString(XlsxContract.KEY_SHEET, it) }
            putInt(XlsxContract.KEY_ROW, row)
            putInt(XlsxContract.KEY_COL, sourceColumn(column))
            putString(XlsxContract.KEY_VALUES, valuesJson(values, row))
        }
        try {
            callback.onSelect(token, event)
        } catch (e: RemoteException) {
            Log.w(TAG, "select event failed", e)
            endHost(null, false)
        }
    }

    fun state(): Bundle {
        val answer = Answers.success(version)
        answer.putString(XlsxContract.KEY_TOKEN, token)
        val state = viewOf()?.sessionState() ?: pendingState()
        // While the viewer still reads a memory table, its size comes from the session, so `state()` right after
        // `update(rows)` agrees with the update; before the first chunk (a takeover, D114) it is empty, not the frame of
        // the content the viewer showed before. zh-CN: 查看器仍在读取内存表时, 行列数取自会话, 使紧跟 `update(rows)` 的 `state()` 与更新
        // 一致; 第一块到达之前 (接管, D114) 为空, 而不是查看器之前所显示内容的帧.
        val pendingRows = state.stale && options.rows
        val table = if (pendingRows) table() else null
        answer.putBoolean(XlsxContract.KEY_VISIBLE, state.visible)
        (if (pendingRows) MEMORY_SHEET else state.sheet)?.let { answer.putString(XlsxContract.KEY_SHEET, it) }
        answer.putInt(XlsxContract.KEY_ROW, state.row)
        answer.putInt(XlsxContract.KEY_COL, if (state.col > 0) sourceColumn(state.col) else 0)
        answer.putInt(XlsxContract.KEY_ROWS, table?.rows?.size ?: if (pendingRows) 0 else state.rows)
        answer.putInt(XlsxContract.KEY_COLS, table?.columns?.size ?: if (pendingRows) 0 else state.cols)
        return answer
    }

    private fun pendingState(): ViewState {
        // A takeover hands the session to a viewer on screen, which adopts it on the main thread. zh-CN: 接管把会话交给屏幕上的查看器, 后者在主线程上接收它.
        val visible = assigned?.sessionVisible() == true
        table()?.let { return ViewState(MEMORY_SHEET, 0, 0, it.rows.size, it.columns.size, visible) }
        val name = synchronized(lock) { file?.let { opened -> opened.source.sheets.firstOrNull { it.index == opened.sheet }?.name } }
        return ViewState(name, 0, 0, 0, 0, visible)
    }

    /**
     * Ends the host's side once: [reason] (null for a silent detach) goes out as `onClosed`; [finish] also finishes the
     * viewer, or makes the claim fail when no viewer adopted the session yet.
     * zh-CN: 结束宿主一侧 (只结束一次): [reason] (静默断开时为 null) 以 `onClosed` 发出; [finish] 同时结束查看器, 尚无查看器认领时令
     * 认领失败.
     */
    fun endHost(reason: String?, finish: Boolean) {
        val target: SessionView?
        synchronized(lock) {
            if (!hostOpen) return
            hostOpen = false
            target = view
        }
        if (reason != null) {
            try {
                callback.onClosed(token, reason)
            } catch (e: RemoteException) {
                Log.w(TAG, "close event failed", e)
            }
        }
        runCatching { callback.asBinder().unlinkToDeath(death, 0) }
        if (finish) {
            if (target != null) target.onSessionFinish(this) else release()
        }
    }

    /** A later `openViewer` took over (reason `replaced`). zh-CN: 后来的 `openViewer` 接手 (原因 `replaced`). */
    fun replaced() {
        endHost(XlsxContract.REASON_REPLACED, false)
        if (synchronized(lock) { !claimed }) release()
    }

    /** The viewer of this session is gone (reason `closed`). zh-CN: 本会话的查看器已结束 (原因 `closed`). */
    fun viewClosed() {
        endHost(XlsxContract.REASON_CLOSED, false)
        val drop = synchronized(lock) {
            view = null
            assigned = null
            released = true
            rows = null
            file.also { file = null }
        }
        drop?.release()
        ViewerSessions.forget(this)
    }

    /**
     * Drops a session that never became current (a refused takeover): no event, no content kept.
     * zh-CN: 丢弃从未成为当前会话的会话 (被拒绝的接管): 不发事件, 不保留内容.
     */
    fun discard() {
        endHost(null, false)
        release()
    }

    private fun expire() {
        if (synchronized(lock) { claimed || released }) return
        endHost(XlsxContract.REASON_TIMEOUT, false)
        release()
        ViewerSessions.forget(this)
    }

    /** Drops content no viewer took. zh-CN: 丢弃没有查看器接收的内容. */
    private fun release() {
        val drop = synchronized(lock) {
            released = true
            rows = null
            file.also { file = null }
        }
        drop?.release()
    }

    private fun checkOpen() {
        if (!hostOpen) throw closed()
    }

    private fun closed() = XlsxFailure.sessionClosed("the viewer session is closed")

    private fun tooMany(count: Long, limit: Long) = XlsxFailure.limitExceeded("$count rows exceed the $limit rows a viewer shows")

    companion object {

        private const val TAG = "TallyViewerSession"

        private const val TOKEN_BYTES = 16

        /** The sheet name of a memory table. zh-CN: 内存表的工作表名. */
        const val MEMORY_SHEET = "Sheet1"

        /** Largest `values` JSON of an event before long texts are cut. zh-CN: 事件 `values` JSON 的上限, 超出时截短长文本. */
        const val MAX_VALUES_BYTES = 256 * 1024

        private const val CUT_TEXT = 1000

        private val RANDOM = SecureRandom()

        /**
         * The `values` JSON of an event: values `RowJson` cannot carry become null (non-finite numbers) or text; past
         * [MAX_VALUES_BYTES] texts are cut to [CUT_TEXT] characters, and an empty array is sent when even that is too large.
         * zh-CN: 事件的 `values` JSON: `RowJson` 无法携带的值变为 null (非有限数字) 或文本; 超过 [MAX_VALUES_BYTES] 时文本截为
         * [CUT_TEXT] 个字符, 仍然过大时发送空数组.
         */
        fun valuesJson(values: List<Any?>, row: Int): String {
            val plain = values.map { plain(it, 0, Int.MAX_VALUE) }
            val full = RowJson.encodeRow(plain, row)
            if (full.size <= MAX_VALUES_BYTES) return String(full, StandardCharsets.UTF_8)
            val cut = RowJson.encodeRow(values.map { plain(it, 0, CUT_TEXT) }, row)
            return if (cut.size <= MAX_VALUES_BYTES) String(cut, StandardCharsets.UTF_8) else "[]"
        }

        private fun plain(value: Any?, depth: Int, maxText: Int): Any? = when (value) {
            null, is Boolean -> value
            is CharSequence -> value.toString().let { if (it.length > maxText) it.substring(0, maxText) else it }
            is Double -> value.takeIf { it.isFinite() }
            is Float -> value.takeIf { it.isFinite() }?.toDouble()
            is Int, is Long, is Short, is Byte -> value
            is RowDate -> value.takeIf { it.epochMillis.isFinite() }
            is Date -> value
            is List<*> -> if (depth >= RowJson.MAX_VALUE_DEPTH - 2) value.toString() else value.map { plain(it, depth + 1, maxText) }
            is Map<*, *> -> if (depth >= RowJson.MAX_VALUE_DEPTH - 2) value.toString() else value.entries.associate { it.key.toString() to plain(it.value, depth + 1, maxText) }
            is Number -> value.toDouble().takeIf { it.isFinite() }
            else -> value.toString()
        }

    }

}

/**
 * The sessions of this process (roadmap P3.4): one current session, which a later `openViewer` replaces; the claim by
 * token cancels the timeout and finishes the viewer of the replaced session when another Activity took over.
 * zh-CN: 本进程的会话 (路线图 P3.4): 只有一个当前会话, 后来的 `openViewer` 取代它; 按令牌认领时取消超时, 若接手的是另一个 Activity,
 * 则结束被取代会话的查看器.
 */
internal object ViewerSessions {

    private val main = Handler(Looper.getMainLooper())

    private var current: ViewerSession? = null

    /** `VIEWER_CLAIM_TIMEOUT_MS`; tests shorten it. zh-CN: `VIEWER_CLAIM_TIMEOUT_MS`; 测试会缩短它. */
    @Volatile
    internal var claimTimeoutMs: Long = XlsxContract.VIEWER_CLAIM_TIMEOUT_MS

    fun open(session: ViewerSession) {
        val previous = synchronized(this) {
            current.also {
                current = session
                session.replaces = it
                it?.replaces = null
            }
        }
        previous?.replaced()
        main.postDelayed(session.timeout, claimTimeoutMs)
    }

    /**
     * Whether [replaceToken] names the current session, still open, with its viewer on screen (roadmap Q36 (b), D114).
     * zh-CN: [replaceToken] 是否为当前会话, 且该会话仍未关闭, 其查看器在屏幕上 (路线图 Q36 (b), D114).
     */
    fun canTakeOver(replaceToken: String): Boolean = synchronized(this) { takeable(replaceToken) != null }

    /**
     * Hands [session] to the viewer on screen of the current session [replaceToken] at once (roadmap Q36 (b), D114): the
     * current session ends with `replaced` before this returns, the viewer stays and shows [session], with no claim
     * timeout. False, with nothing changed, when [replaceToken] is not the current session, it is closed, or its viewer
     * is gone or hidden.
     * zh-CN: 立即把 [session] 交给当前会话 [replaceToken] 在屏幕上的查看器 (路线图 Q36 (b), D114): 当前会话在返回之前以 `replaced`
     * 结束, 查看器保留并显示 [session], 不计认领超时. [replaceToken] 不是当前会话, 该会话已关闭, 或其查看器已不在或不可见时返回
     * false, 不改动任何会话.
     */
    fun takeOver(replaceToken: String, session: ViewerSession): Boolean {
        val previous: ViewerSession
        val view: SessionView
        synchronized(this) {
            previous = takeable(replaceToken) ?: return false
            view = previous.viewOf() ?: return false
            if (!session.assign(view)) return false
            current = session
            session.replaces = null
            previous.replaces = null
        }
        previous.replaced()
        view.onSessionTakeOver(previous, session)
        return true
    }

    private fun takeable(replaceToken: String): ViewerSession? =
        current?.takeIf { it.matches(replaceToken) && it.hostOpen && it.viewOf()?.sessionVisible() == true }

    /** The session of [token] for [view], or null (unknown, claimed or ended). zh-CN: [view] 按 [token] 认领的会话, 否则为 null (未知, 已认领或已结束). */
    fun claim(token: String?, view: SessionView): ViewerSession? {
        if (token.isNullOrEmpty()) return null
        val session: ViewerSession
        val previous: ViewerSession?
        synchronized(this) {
            session = current?.takeIf { it.matches(token) } ?: return null
            if (!session.claim()) return null
            previous = session.replaces
            session.replaces = null
        }
        main.removeCallbacks(session.timeout)
        previous?.viewOf()?.takeIf { it !== view }?.onSessionFinish(previous)
        return session
    }

    /** The host [hostToken] unbound: its session goes on without events. zh-CN: 宿主 [hostToken] 解除了绑定: 其会话继续, 不再发事件. */
    fun detachHost(hostToken: String) {
        synchronized(this) { current?.takeIf { it.hostToken == hostToken } }?.endHost(null, false)
    }

    fun forget(session: ViewerSession) {
        synchronized(this) { if (current === session) current = null }
        main.removeCallbacks(session.timeout)
    }

}

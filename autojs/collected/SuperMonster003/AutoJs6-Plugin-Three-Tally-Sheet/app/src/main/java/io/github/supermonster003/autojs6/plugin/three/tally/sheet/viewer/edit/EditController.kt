package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import android.app.Application
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.ods.OdsExporter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerDocument
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerEntry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart.ChartRenderer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridState
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PagedSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSource
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.FileNotFoundException
import java.io.IOException
import java.io.OutputStream
import java.util.Locale
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

/**
 * Where "Save" writes: the content or file URI the viewer opened, or a file of this plugin from the toolbox.
 * zh-CN: "保存" 写入的位置: 查看器打开的 content 或 file URI, 或工具箱交来的本插件文件.
 */
internal sealed interface SaveTarget {

    class Remote(val uri: Uri) : SaveTarget

    class Local(val file: File) : SaveTarget

}

/**
 * The cell editor of the viewer (roadmap P3.2, P3.3): enters editing on the open document, runs commands through an
 * [EditSession] on the document thread and saves through a temporary file, so a failed save leaves the target as it
 * was. [state] (main thread) is null while the viewer only shows the file.
 * zh-CN: 查看器的单元格编辑器 (路线图 P3.2, P3.3): 在打开的文档上进入编辑, 在文档线程上经 [EditSession] 执行命令, 保存时先写临时文件,
 * 保存失败时目标保持原样. [state] (主线程) 为 null 表示查看器只在显示文件.
 */
internal class EditController(
    private val app: Application,
    private val document: ViewerDocument,
    private val grid: GridState,
) {

    /**
     * What the edit UI shows: unsaved changes, undo and redo, whether the content came from csv or tsv ([csv]: one sheet,
     * no sheet commands), whether "Save" writes text ([text]: styles are not kept), whether the target is [writable],
     * the [format] "Save" writes, the [book] format the workbook was opened from and whether the workbook has [macros].
     * zh-CN: 编辑界面显示的状态: 是否有未保存的改动, 撤销与重做, 内容是否来自 csv 或 tsv ([csv]: 只有一张工作表, 不提供工作表命令), "保存"
     * 是否写出文本 ([text]: 不保留样式), 目标是否 [writable], "保存" 写出的 [format], 工作簿打开时的格式 [book], 以及工作簿是否含 [macros].
     */
    class State(
        val dirty: Boolean,
        val canUndo: Boolean,
        val canRedo: Boolean,
        val csv: Boolean,
        val text: Boolean,
        val writable: Boolean,
        val format: String,
        val macros: Boolean,
        val broken: Boolean,
        val book: String = format,
    )

    /** The outcome of an edit request (main thread). zh-CN: 一次编辑请求的结果 (主线程). */
    sealed interface Result {

        /**
         * The request was carried out; [change] tells what it changed, [styleNotice] that a style change will not be
         * saved to csv or tsv (shown once) and [skipped] how many cells a paste of text left out (D142).
         * zh-CN: 请求已执行; [change] 说明改动了什么, [styleNotice] 表示样式改动不会保存到 csv 或 tsv (只提示一次), [skipped] 为文本粘贴跳过的
         * 单元格数 (D142).
         */
        class Done(val change: EditSession.Change? = null, val styleNotice: Boolean = false, val skipped: Int = 0) : Result

        /** A data validation rule refused the value. zh-CN: 数据有效性规则拒绝了该值. */
        class Rejected(val rule: EditSession.Rule) : Result

        /** The content cannot be edited (D132, D133). zh-CN: 内容无法编辑 (D132, D133). */
        class Blocked(val block: EditLimits.Block) : Result

        class Failed(val error: Throwable) : Result

        /** The file was saved; [name] is the new display name after "Save as". zh-CN: 文件已保存; [name] 为 "另存为" 之后的新显示名. */
        class Saved(val warnings: List<String>, val name: String?) : Result

        /** The target refused writing; "Save as" is left. zh-CN: 目标拒绝写入; 只能 "另存为". */
        data object ReadOnly : Result

    }

    /** A cell as the cell editor opens it. zh-CN: 单元格编辑器打开时看到的单元格. */
    class CellInfo(
        val text: String,
        val rule: EditSession.Rule?,
        val dated: Boolean,
        val style: EditSession.StyleState,
    )

    var state by mutableStateOf<State?>(null)
        private set

    /** Requests are running on the document thread. zh-CN: 有请求正在文档线程上执行. */
    var busy by mutableStateOf(false)
        private set

    val editing: Boolean get() = state != null

    /**
     * Why the open content cannot be edited (roadmap P12.5): it stays read-only, and "Read-only mode" is checked and
     * dimmed; null when it can be edited (main thread).
     * zh-CN: 打开的内容无法编辑的原因 (路线图 P12.5): 内容保持只读, "只读模式" 勾选且置灰; 能编辑时为 null (主线程).
     */
    var block by mutableStateOf<EditLimits.Block?>(null)
        private set

    /**
     * "Read-only mode" (roadmap P12.5, Q259 (a)): not remembered, a file opens editable. While it is on the content cannot
     * be changed, but selection, copying, search and export work, and unsaved changes stay in memory and can be saved
     * (main thread). Content without an editor (opened with "Read-only mode" on) shows it on until it is turned off.
     * zh-CN: "只读模式" (路线图 P12.5, Q259 (a)): 不记忆, 文件打开时可编辑. 开启时内容不能修改, 但仍可选择, 复制, 搜索与导出, 未保存的改动留在
     * 内存里, 仍可保存 (主线程). 没有编辑器的内容 (以开启 "只读模式" 的状态打开) 在关闭它之前显示为开启.
     */
    var readOnly by mutableStateOf(false)
        private set

    /** The content can be changed now. zh-CN: 内容当前可以修改. */
    val editable: Boolean get() = state != null && !readOnly

    private val main = Handler(Looper.getMainLooper())

    /** Requests in flight (main thread). zh-CN: 进行中的请求数 (主线程). */
    private var pending = 0

    /** Bumped by [leave], so late results do not bring the edit state back (main thread). zh-CN: 由 [leave] 递增, 迟到的结果因此不会恢复编辑状态 (主线程). */
    private var epoch = 0

    // Document thread. zh-CN: 文档线程.

    private var session: EditSession? = null

    private var checkpoints: File? = null

    private var target: SaveTarget? = null

    private var writable = false

    private var format = XlsxContract.FORMAT_XLSX

    private var password: String? = null

    private var name: String? = null

    /** The file the last save wrote, which the viewer shows after editing. zh-CN: 上次保存写出的文件, 结束编辑后查看器显示它. */
    private var latest: ViewerEntry? = null

    private var noticed = false

    /** The warnings of opening the file; an ods import lists what it dropped (D245). zh-CN: 打开文件时的警告; ods 导入列出了丢弃的内容 (D245). */
    private var opened: List<String> = emptyList()

    /** "Save as" wrote the target as ods in this session, so overwriting it is not asked (D240). zh-CN: 本次编辑中 "另存为" 以 ods 写出了目标, 覆盖它时不再询问 (D240). */
    private var wroteOds = false

    /**
     * [readOnly] as the document thread sees it: the grid then shows no empty rows and columns for typing (roadmap P12.5).
     * zh-CN: 文档线程看到的 [readOnly]: 此时网格不显示供输入的空行与空列 (路线图 P12.5).
     */
    private var locked = false

    /**
     * How [attach] treats a file it opens (roadmap P12.5): [EDIT] makes it editable when it can be, a csv or tsv of any
     * size within the whole load bounds included (D465, Q263 (c)); [VIEW] opens it with "Read-only mode" on
     * ([ViewerFiles.viewIntent] with `readOnly`).
     * zh-CN: [attach] 如何对待它打开的文件 (路线图 P12.5): [EDIT] 能编辑时即可编辑, 包括整份载入上限之内任意大小的 csv 或 tsv (D465, Q263 (c));
     * [VIEW] 以开启 "只读模式" 的状态打开 ([ViewerFiles.viewIntent] 带 `readOnly`).
     */
    enum class Start { EDIT, VIEW }

    /**
     * How far a csv or tsv being loaded whole for editing is, 0 - 1; null when no such load runs (main thread, D465).
     * zh-CN: 正在整份载入以供编辑的 csv 或 tsv 的进度, 0 - 1; 没有这类载入时为 null (主线程, D465).
     */
    var progress by mutableStateOf<Float?>(null)
        private set

    /** The whole csv load in flight, which [cancelLoad] stops (D465). zh-CN: 进行中的 csv 整份载入, [cancelLoad] 可停止它 (D465). */
    @Volatile
    private var loading: Op? = null

    /**
     * Stops a whole csv load when the viewer closes (Back during "Opening file", D465): the document thread gives up
     * within one row instead of finishing a load nobody sees.
     * zh-CN: 查看器关闭时停止 csv 整份载入 (在 "正在打开文件" 时按返回键, D465): 文档线程在一行之内放弃, 不再完成无人查看的载入.
     */
    fun cancelLoad() {
        loading?.cancel()
    }

    /**
     * Runs [load] with an [Op] that [cancelLoad] cancels and a progress report for [progress] when [csv]; clears both
     * afterwards (document thread).
     * zh-CN: 以 [cancelLoad] 可取消的 [Op] 运行 [load], [csv] 时还提供写入 [progress] 的进度报告; 结束后清除两者 (文档线程).
     */
    private fun <T> loadingCsv(csv: Boolean, load: (Op?, ((Float) -> Unit)?) -> T): T {
        if (!csv) return load(null, null)
        val op = Op(0, LOAD_TOKEN, this)
        loading = op
        var shown = 0f
        val report: (Float) -> Unit = { share ->
            if (share - shown >= PROGRESS_STEP) {
                shown = share
                main.post { if (loading === op) progress = share }
            }
        }
        main.post { if (loading === op) progress = 0f }
        try {
            return load(op, report)
        } finally {
            loading = null
            main.post { if (loading == null) progress = null }
        }
    }

    /** Forgets the previous content before another one opens; answers the token [attach] checks (main thread). zh-CN: 打开另一份内容之前忘掉之前的内容; 返回 [attach] 校验的令牌 (主线程). */
    fun reset(): Int {
        leave()
        return epoch
    }

    /** Marks the content as one that cannot be edited, such as a table of a script session (main thread). zh-CN: 标明内容无法编辑, 例如脚本会话的表格 (主线程). */
    fun lock(why: EditLimits.Block) {
        leave()
        block = why
    }

    /**
     * Makes [source], just opened from [file] on the document thread, editable at once (roadmap P12.5, Q258 (a)): the
     * editor takes over the loaded workbook, so opening reads the file once; a csv or tsv within the whole load bounds
     * is parsed whole whatever its size, reporting [progress] and stopped by [cancelLoad] (D465, Q263 (c), replaces the
     * size threshold of D451). Answers the source the viewer shows: an editing source over that workbook, or [source]
     * itself when it stays read-only ([block] tells why when it cannot be edited at all). [token] comes from [reset].
     * zh-CN: 让刚在文档线程上从 [file] 打开的 [source] 立即可编辑 (路线图 P12.5, Q258 (a)): 编辑器接管已载入的工作簿, 因此打开时只读一次文件;
     * 整份载入上限之内的 csv 或 tsv 不论大小都整份解析, 期间报告 [progress], 可由 [cancelLoad] 停止 (D465, Q263 (c), 取代 D451 的大小阈值).
     * 返回查看器显示的来源: 基于该工作簿的编辑来源, 或保持只读时的 [source] 本身 (完全无法编辑时 [block] 说明原因). [token] 来自 [reset].
     */
    fun attach(source: ViewerSource, target: SaveTarget?, file: ViewerEntry, password: String?, displayName: String?, start: Start, token: Int): ViewerSource {
        val bytes = file.file.length()
        if (start == Start.VIEW) {
            // Read-only by choice: turning the mode off enters the editor. zh-CN: 因选择而只读: 关闭只读模式时再进入编辑器.
            val why = runCatching { EditEntry.block(source, bytes, false, ViewerFiles.fullLoadCells()) }.getOrDefault(EditLimits.Block.UNSUPPORTED)
            main.post { if (token == epoch) if (why != null) block = why else readOnly = true }
            return source
        }
        val csv = source is PagedSource && source.book is CsvBook
        val editor = try {
            loadingCsv(csv) { op, report ->
                var cells = 0L
                val why = try {
                    EditEntry.block(source, bytes, false, ViewerFiles.fullLoadCells(), op) { cells = it }
                } catch (e: Exception) {
                    if (cancelled(e)) throw e
                    EditLimits.Block.UNSUPPORTED
                }
                val made = if (why != null) {
                    null
                } else if (!csv) {
                    EditEntry.editor(source)
                } else {
                    try {
                        EditEntry.editor(source, op, report, cells)
                    } catch (e: Throwable) {
                        // A field over the cell text limit, or the heap ran short: the csv stays paged and read-only.
                        // zh-CN: 字段超过单元格文本上限, 或堆不足: csv 保持分页只读.
                        if (cancelled(e)) throw e
                        Log.w(TAG, "loading the csv whole failed", e)
                        null
                    }
                }
                if (made == null) {
                    val reason = why ?: EditLimits.Block.UNSUPPORTED
                    main.post { if (token == epoch) block = reason }
                }
                made
            }
        } catch (e: Throwable) {
            // Cancelled (the viewer closed): the paged source is closed here, nobody shows it.
            // zh-CN: 已取消 (查看器已关闭): 分页来源在这里关闭, 不会再显示它.
            if (csv) runCatching { source.close() }
            throw e
        } ?: return source
        val canWrite = target != null && canWrite(target)
        val created = try {
            open(editor, target, canWrite, password, displayName ?: file.displayName)
        } catch (e: Throwable) {
            runCatching { editor.close() }
            throw e
        }
        // A csv was parsed into the editor's workbook; its paged reader is done. zh-CN: csv 已解析进编辑器的工作簿; 其分页读取器不再需要.
        if (source is PagedSource) source.close()
        val snapshot = snapshot()
        main.post { if (token == epoch) state = snapshot }
        return PoiSource(created.editor.poi, owns = false, editing = true)
    }

    /**
     * Turns "Read-only mode" [on] or off while the editor holds the content (roadmap P12.5): the changes stay, only the
     * input is locked; the grid drops or regains the empty rows and columns for typing.
     * zh-CN: 编辑器持有内容时开启或关闭 "只读模式" (路线图 P12.5): 改动保留, 只锁住输入; 网格去掉或恢复供输入的空行与空列.
     */
    fun setReadOnly(on: Boolean, done: (Result) -> Unit) {
        if (block != null || state == null || readOnly == on) return
        readOnly = on
        submit(done) { _ ->
            locked = on
            val s = session ?: return@submit null to Result.Done()
            refresh(s) to Result.Done()
        }
    }

    /**
     * Enters editing on the open document. [target] is where "Save" writes (null: only "Save as"), [entry] gives the
     * file the viewer reads (document thread), [scriptSession] tells a script session shows the content (D133) and
     * [password] opened it. [done] gets [Result.Blocked] when the content cannot be edited.
     * zh-CN: 在打开的文档上进入编辑. [target] 为 "保存" 写入的位置 (null 表示只能 "另存为"), [entry] 给出查看器读取的文件 (文档线程),
     * [scriptSession] 表示内容来自脚本会话 (D133), [password] 为打开时所用的密码. 内容无法编辑时 [done] 得到 [Result.Blocked].
     */
    fun enter(target: SaveTarget?, entry: () -> ViewerEntry?, scriptSession: Boolean, password: String?, displayName: String?, done: (Result) -> Unit) {
        if (state != null) {
            done(Result.Done())
            return
        }
        if (busy) return
        val canWrite = target != null && canWrite(target)
        val started = epoch
        submit({ result ->
            // Turning "Read-only mode" off loaded the content (roadmap P12.5); a block keeps the mode on, dimmed.
            // zh-CN: 关闭 "只读模式" 时载入了内容 (路线图 P12.5); 被拦下时保持开启并置灰.
            if (started == epoch) {
                if (result is Result.Blocked) block = result.block else if (state != null) readOnly = false
            }
            done(result)
        }) { source ->
            val file = entry()
            val csv = !scriptSession && source is PagedSource && source.book is CsvBook
            // A csv loads whole with a progress (D465). zh-CN: csv 整份载入时显示进度 (D465).
            val editor = loadingCsv(csv) { op, report ->
                var cells = 0L
                val block = when {
                    scriptSession -> EditLimits.Block.SESSION
                    file == null || source == null -> EditLimits.Block.UNSUPPORTED
                    else -> EditEntry.block(source, file.file.length(), false, ViewerFiles.fullLoadCells(), op) { cells = it }
                }
                if (block != null) null to block else EditEntry.editor(source!!, op, report, cells) to null
            }.let { (made, block) -> made ?: return@submit null to Result.Blocked(block!!) }
            val created = try {
                open(editor, target, canWrite, password, displayName ?: file?.displayName)
            } catch (e: Throwable) {
                runCatching { editor.close() }
                throw e
            }
            refresh(created) to Result.Done()
        }
    }

    /**
     * Starts the [EditSession] over [editor] on the document thread; its checkpoint directory is made at the first
     * checkpoint, so a file that is only viewed adds nothing to the cache (roadmap P12.5).
     * zh-CN: 在文档线程上以 [editor] 开始 [EditSession]; 检查点目录在第一个检查点时才建立, 只查看的文件不会在缓存里多出内容 (路线图 P12.5).
     */
    private fun open(editor: BookEditor, target: SaveTarget?, canWrite: Boolean, password: String?, displayName: String?): EditSession {
        val directory = File(app.cacheDir, CHECKPOINT_DIRECTORY)
        if (directory.isDirectory) sweep(directory)
        val dir = File(directory, UUID.randomUUID().toString())
        active += dir.path
        val created = try {
            EditSession(editor, dir)
        } catch (e: Throwable) {
            active -= dir.path
            throw e
        }
        session = created
        checkpoints = dir
        this.target = target
        writable = canWrite
        format = editor.format
        this.password = password ?: editor.poi.encryption?.password
        name = displayName
        noticed = false
        opened = editor.poi.warnings
        wroteOds = false
        locked = false
        return created
    }

    /** Runs [command]; see [EditSession.run]. zh-CN: 执行 [command]; 见 [EditSession.run]. */
    fun run(command: EditCommand, allowWarning: Boolean = false, done: (Result) -> Unit) = submit(done) { _ ->
        val s = session ?: return@submit null to Result.Done()
        when (val outcome = s.run(command, allowWarning)) {
            is EditSession.Outcome.Rejected -> null to Result.Rejected(outcome.rule)
            is EditSession.Outcome.Applied -> applied(s, outcome.change, restyled = false)
        }
    }

    /** [change] done by a command; [restyled]: a paste that also changed styles. zh-CN: 命令完成的 [change]; [restyled]: 同时改动了样式的粘贴. */
    private fun applied(s: EditSession, change: EditSession.Change, restyled: Boolean, skipped: Int = 0): Pair<ViewerDocument.Refresh?, Result> {
        val styled = restyled || change.kind == ChangeKind.STYLE || change.kind == ChangeKind.LAYOUT
        val notice = styled && format in TEXT_FORMATS && !noticed
        if (notice) noticed = true
        return refresh(s, change) to Result.Done(change, notice, skipped)
    }

    /**
     * Copies [area] of the 0-based [sheet] for pasting (D142); [done] gets the copy, or the error, or neither when
     * editing ended.
     * zh-CN: 复制 0 基工作表 [sheet] 的 [area] 以备粘贴 (D142); [done] 得到这份复制或错误, 编辑已结束时两者都为 null.
     */
    fun copy(sheet: Int, area: CellArea, done: (CellClip?, Throwable?) -> Unit) {
        document.withSource { _, _ ->
            val copied = session?.let { s -> runCatching { s.copy(sheet, area) } }
            main.post { done(copied?.getOrNull(), copied?.exceptionOrNull()) }
        }
    }

    /** Pastes [clip] for the selection [selected]; see [EditSession.paste]. zh-CN: 把 [clip] 粘贴到选区 [selected]; 见 [EditSession.paste]. */
    fun paste(sheet: Int, selected: CellArea, clip: CellClip, valuesOnly: Boolean, done: (Result) -> Unit) = submit(done) { _ ->
        val s = session ?: return@submit null to Result.Done()
        applied(s, s.paste(sheet, selected, clip, valuesOnly), restyled = !valuesOnly)
    }

    /** Pastes text of the system clipboard from the 0-based cell on; see [EditSession.pasteText]. zh-CN: 从 0 基单元格开始粘贴系统剪贴板的文本; 见 [EditSession.pasteText]. */
    fun pasteText(sheet: Int, row: Int, column: Int, text: String, done: (Result) -> Unit) = submit(done) { _ ->
        val s = session ?: return@submit null to Result.Done()
        val pasted = s.pasteText(sheet, row, column, text)
        val change = pasted.change ?: return@submit null to Result.Done(skipped = pasted.skipped)
        applied(s, change, restyled = false, skipped = pasted.skipped)
    }

    /**
     * Sets the 0-based cell to what was typed as [text]; the cell's format decides how it is read.
     * zh-CN: 把 0 基单元格设为输入的 [text]; 如何解读由单元格的格式决定.
     */
    fun setCell(sheet: Int, row: Int, column: Int, text: String, allowWarning: Boolean, done: (Result) -> Unit) = submit(done) { _ ->
        val s = session ?: return@submit null to Result.Done()
        when (val outcome = s.run(EditCommand.SetCell(sheet, row, column, s.input(sheet, row, column, text)), allowWarning)) {
            is EditSession.Outcome.Rejected -> null to Result.Rejected(outcome.rule)
            is EditSession.Outcome.Applied -> refresh(s, outcome.change) to Result.Done(outcome.change)
        }
    }

    fun undo(done: (Result) -> Unit) = submit(done) { _ ->
        val s = session ?: return@submit null to Result.Done()
        val change = s.undo() ?: return@submit null to Result.Done()
        refresh(s, change) to Result.Done(change)
    }

    fun redo(done: (Result) -> Unit) = submit(done) { _ ->
        val s = session ?: return@submit null to Result.Done()
        val change = s.redo() ?: return@submit null to Result.Done()
        refresh(s, change) to Result.Done(change)
    }

    /** Reads the 0-based cell for the cell editor; [done] gets null when editing ended. zh-CN: 为单元格编辑器读取 0 基单元格; 编辑已结束时 [done] 得到 null. */
    fun cell(sheet: Int, row: Int, column: Int, done: (CellInfo?) -> Unit) {
        document.withSource { _, _ ->
            val s = session
            val info = if (s == null) null else runCatching {
                CellInfo(s.editText(sheet, row, column), s.rule(sheet, row, column), s.formatOf(sheet, row, column).second, s.styleState(sheet, row, column))
            }.getOrNull()
            main.post { done(info) }
        }
    }

    /** The style of the 0-based cell for the toolbar. zh-CN: 供工具栏使用的 0 基单元格样式. */
    fun style(sheet: Int, row: Int, column: Int, done: (EditSession.StyleState?) -> Unit) {
        document.withSource { _, _ ->
            val style = session?.let { s -> runCatching { s.styleState(sheet, row, column) }.getOrNull() }
            main.post { done(style) }
        }
    }

    /** Evaluates [formula] (without `=`) as if it were in the 0-based cell. zh-CN: 把 [formula] (不含 `=`) 当作位于 0 基单元格中求值. */
    fun preview(sheet: Int, row: Int, column: Int, formula: String, done: (EditSession.Preview?) -> Unit) {
        document.withSource { _, _ ->
            val preview = session?.let { s ->
                try {
                    s.preview(sheet, row, column, formula)
                } catch (e: Exception) {
                    EditSession.Preview.Invalid(e.message ?: e.javaClass.simpleName)
                }
            }
            main.post { done(preview) }
        }
    }

    /**
     * Draws the chart [spec] gives on the 0-based [sheet] (over the chart at 1-based [index] when editing) at [width] x
     * [height] pixels and [density] pixels per sheet dp, for the chart dialog (roadmap P8.6); [done] gets the bitmap,
     * or what keeps the engine from drawing it, or neither when editing ended.
     * zh-CN: 为图表对话框 (路线图 P8.6) 绘制 [spec] 在 0 基工作表 [sheet] 上给出的图表 (编辑时覆盖在 1 基序号 [index] 的图表上), 尺寸为 [width] x
     * [height] 像素, 每个工作表 dp 为 [density] 像素; [done] 得到位图, 或引擎无法绘制的原因, 编辑已结束时两者都为 null.
     */
    fun chartPreview(sheet: Int, spec: String?, index: Int?, width: Int, height: Int, density: Float, done: (Bitmap?, String?) -> Unit) {
        document.withSource { _, _ ->
            val s = session
            val (bitmap, error) = if (s == null) {
                null to null
            } else {
                try {
                    ChartRenderer(density).render(ChartForms.preview(s.editor, sheet, spec, index), width, height) to null
                } catch (e: XlsxFailure) {
                    null to (e.detail ?: e.message ?: e.javaClass.simpleName)
                } catch (e: RuntimeException) {
                    null to (e.message ?: e.javaClass.simpleName)
                } catch (_: OutOfMemoryError) {
                    null to "out of memory"
                }
            }
            main.post { done(bitmap, error) }
        }
    }

    /** Saves to the file the viewer opened. zh-CN: 保存到查看器打开的文件. */
    fun save(done: (Result) -> Unit) = save(false, done)

    /**
     * Saves to the file the viewer opened. [confirmedOds]: the user chose to overwrite the ods anyway, which is
     * remembered once the save succeeds (D240).
     * zh-CN: 保存到查看器打开的文件. [confirmedOds]: 用户选择了仍然覆盖 ods, 保存成功后记住这一选择 (D240).
     */
    fun save(confirmedOds: Boolean, done: (Result) -> Unit) = submit(done) { _ ->
        val s = session ?: return@submit null to Result.Done()
        val to = target
        if (to == null || !writable) return@submit null to Result.ReadOnly
        val ods = format == XlsxContract.FORMAT_ODS
        val asked = ods && (confirmedOds || wroteOds || runCatching { OdsOverwrite.confirmed(app, OdsOverwrite.key(to)) }.getOrDefault(false))
        val written = write(s, to, format, false)
        val saved = written.second as? Result.Saved ?: return@submit written
        if (confirmedOds) runCatching { OdsOverwrite.confirm(app, OdsOverwrite.key(to)) }
        if (!asked) return@submit written
        // The losses were just listed, or the user chose not to be asked again: the save does not list them once more (D335).
        // zh-CN: 损失刚列出过, 或用户选择了不再询问: 保存不再重复列出 (D335).
        written.first to Result.Saved(saved.warnings.filterNot(OdsOverwrite::isLoss), saved.name)
    }

    /**
     * What overwriting the ods the editor opened loses, when "Save" asks first (roadmap P7.5, D240, Q135 (a)): the
     * losses of opening it plus those of writing the current workbook as ods, added up by kind. [done] gets null when
     * "Save" need not ask: the target is not a writable ods, "Save as" wrote it as ods in this session, or the user
     * already chose to overwrite this file. The list may be empty when nothing countable is lost.
     * zh-CN: 覆盖编辑器打开的 ods 会丢失什么, 用于 "保存" 先询问的情形 (路线图 P7.5, D240, Q135 (a)): 打开时的损失加上把当前工作簿写为 ods
     * 的损失, 按种类相加. 不需要询问时 [done] 得到 null: 目标不是可写的 ods, 本次编辑中 "另存为" 以 ods 写出了它, 或用户已经选择过覆盖这个文件.
     * 没有可计数的损失时列表可以为空.
     */
    fun odsLosses(done: (List<OdsOverwrite.Loss>?) -> Unit) {
        document.withSource { _, _ ->
            // A check that fails still asks, with nothing listed. zh-CN: 检查失败时照样询问, 不列出内容.
            val losses = runCatching { odsLossesNow() }.getOrElse { emptyList() }
            main.post { done(losses) }
        }
    }

    private fun odsLossesNow(): List<OdsOverwrite.Loss>? {
        val s = session ?: return null
        val to = target ?: return null
        if (format != XlsxContract.FORMAT_ODS || !writable || wroteOds || OdsOverwrite.confirmed(app, OdsOverwrite.key(to))) return null
        // A trial write counts what the export drops; when it fails the save reports the failure itself.
        // zh-CN: 试写一次以统计导出丢弃的内容; 试写失败时由保存自行报告失败.
        val written = try {
            OdsExporter.export(s.editor.workbook, Discard)
        } catch (e: Exception) {
            emptyList()
        }
        return OdsOverwrite.losses(opened + written)
    }

    /**
     * Saves as a new file at [uri] named [displayName]; its extension picks the format, [fallback] when it has none
     * the viewer knows. Later saves go to [uri].
     * zh-CN: 另存为 [uri] 处名为 [displayName] 的新文件; 扩展名决定格式, 查看器不认识的扩展名使用 [fallback]. 之后的保存写入 [uri].
     */
    fun saveAs(uri: Uri, displayName: String?, fallback: String, done: (Result) -> Unit) = submit(done) { _ ->
        val s = session ?: return@submit null to Result.Done()
        write(s, SaveTarget.Remote(uri), formatOf(displayName) ?: fallback, true, displayName)
    }

    /** Leaves editing at once on the main thread; [close] follows on the document thread. zh-CN: 在主线程上立即退出编辑; 随后在文档线程上调用 [close]. */
    fun leave() {
        epoch++
        state = null
        block = null
        readOnly = false
    }

    /**
     * Closes the session on the document thread and hands over the file the last save wrote (the caller shows or
     * deletes it).
     * zh-CN: 在文档线程上关闭会话, 交出上次保存写出的文件 (由调用方显示或删除).
     */
    fun close(): ViewerEntry? {
        runCatching { session?.close() }
        session = null
        checkpoints?.let { dir ->
            dir.listFiles()?.forEach { it.delete() }
            dir.delete()
            active -= dir.path
        }
        checkpoints = null
        target = null
        val saved = latest
        latest = null
        return saved
    }

    // ----- internals -----

    /**
     * Runs [change] on the document thread through [ViewerDocument.edit]; [done] gets its result and [state] the
     * session's state on the main thread.
     * zh-CN: 经 [ViewerDocument.edit] 在文档线程上执行 [change]; [done] 在主线程上得到其结果, [state] 得到会话状态.
     */
    private fun submit(done: (Result) -> Unit, change: (ViewerSource?) -> Pair<ViewerDocument.Refresh?, Result>) {
        val started = epoch
        pending++
        busy = true
        var result: Result = Result.Done()
        var snapshot: State? = null
        document.edit(grid.visibleRows(), { source ->
            try {
                val (refresh, outcome) = change(source)
                result = outcome
                refresh
            } finally {
                snapshot = snapshot()
            }
        }) { failure ->
            pending--
            busy = pending > 0
            if (started == epoch) state = snapshot
            done(if (failure != null) Result.Failed(failure) else result)
        }
    }

    private fun snapshot(): State? {
        val s = session ?: return null
        return State(
            dirty = s.dirty,
            canUndo = s.canUndo,
            canRedo = s.canRedo,
            csv = s.csv,
            text = format in TEXT_FORMATS,
            writable = target != null && writable,
            format = format,
            macros = s.macros,
            broken = s.broken,
            book = s.editor.format,
        )
    }

    private fun refresh(s: EditSession, change: EditSession.Change? = null) = ViewerDocument.Refresh(
        source = PoiSource(s.editor.poi, owns = false, editing = !locked),
        sheet = change?.sheet?.plus(1),
        measure = change != null && (change.kind == ChangeKind.STRUCTURE || change.kind == ChangeKind.SHEETS),
    )

    /**
     * Writes the workbook as [format] into a temporary file, then copies it over [to]. [asNew] makes [to] the target
     * of later saves.
     * zh-CN: 把工作簿以 [format] 写入临时文件, 再复制到 [to]. [asNew] 使 [to] 成为之后保存的目标.
     */
    private fun write(s: EditSession, to: SaveTarget, format: String, asNew: Boolean, displayName: String? = null): Pair<ViewerDocument.Refresh?, Result> {
        val shown = if (asNew) displayName ?: name else name
        val temp = ViewerFiles.temp(app, withExtension(shown, format))
        val report = try {
            val scratch = File(app.cacheDir, SAVE_DIRECTORY).apply { mkdirs() }
            temp.file.outputStream().buffered().use { out ->
                Saver.save(s.editor, format, if (format in TEXT_FORMATS) null else password, true, out, scratch)
            }
        } catch (e: Throwable) {
            ViewerFiles.release(temp)
            throw e
        }
        try {
            copy(temp.file, to)
        } catch (e: SecurityException) {
            ViewerFiles.release(temp)
            if (!asNew) writable = false
            return null to Result.ReadOnly
        } catch (e: Throwable) {
            ViewerFiles.release(temp)
            throw e
        }
        s.markSaved()
        ViewerFiles.release(latest)
        latest = temp
        if (asNew) {
            target = to
            writable = true
            this.format = format
            name = shown
            noticed = false
            wroteOds = format == XlsxContract.FORMAT_ODS
        }
        @Suppress("UNCHECKED_CAST")
        val warnings = (report["warnings"] as? List<String>).orEmpty()
        return refresh(s) to Result.Saved(warnings, if (asNew) shown else null)
    }

    /** Copies [file] over [to]: a local file is replaced through a sibling, so it is never half written. zh-CN: 把 [file] 复制到 [to]: 本地文件经同目录临时文件替换, 不会只写一半. */
    private fun copy(file: File, to: SaveTarget) {
        val local = when (to) {
            is SaveTarget.Local -> to.file
            is SaveTarget.Remote -> if (to.uri.scheme == "file") File(to.uri.path ?: throw XlsxFailure.invalid("the file URI has no path")) else null
        }
        if (local != null) {
            replace(file, local)
            return
        }
        val uri = (to as SaveTarget.Remote).uri
        val resolver = app.contentResolver
        // "wt" truncates; some providers know only "w". zh-CN: "wt" 会截断; 有的提供方只认 "w".
        val out: OutputStream = try {
            resolver.openOutputStream(uri, "wt")
        } catch (e: FileNotFoundException) {
            null
        } catch (e: IllegalArgumentException) {
            null
        } catch (e: UnsupportedOperationException) {
            null
        } ?: resolver.openOutputStream(uri, "w") ?: throw XlsxFailure.io("the provider returned no output stream")
        try {
            out.use { stream -> file.inputStream().use { it.copyTo(stream, COPY_BUFFER) } }
        } catch (e: IOException) {
            throw XlsxFailure.io("writing the file failed", e)
        }
    }

    private fun replace(file: File, target: File) {
        val sibling = File(target.parentFile, "." + target.name + "." + UUID.randomUUID() + ".tmp")
        try {
            val renamed = runCatching {
                file.copyTo(sibling, overwrite = true, bufferSize = COPY_BUFFER)
                sibling.renameTo(target)
            }.getOrDefault(false)
            if (!renamed) {
                // The directory does not take new files: overwrite in place. zh-CN: 目录不允许新建文件: 原地覆盖.
                if (!target.canWrite()) throw SecurityException("cannot write " + target.name)
                try {
                    file.copyTo(target, overwrite = true, bufferSize = COPY_BUFFER)
                } catch (e: IOException) {
                    throw XlsxFailure.io("writing the file failed", e)
                }
            }
        } finally {
            sibling.delete()
        }
    }

    private fun canWrite(target: SaveTarget): Boolean = when (target) {
        is SaveTarget.Local -> target.file.canWrite()
        is SaveTarget.Remote -> when (target.uri.scheme) {
            "file" -> target.uri.path?.let { File(it).canWrite() } == true
            "content" -> app.checkCallingOrSelfUriPermission(target.uri, Intent.FLAG_GRANT_WRITE_URI_PERMISSION) == PackageManager.PERMISSION_GRANTED
            else -> false
        }
    }

    companion object {

        private const val CHECKPOINT_DIRECTORY = "viewer-edit"

        private const val SAVE_DIRECTORY = "viewer-save"

        private const val COPY_BUFFER = 256 * 1024

        private const val STALE_MILLIS = 24L * 60 * 60 * 1000

        private const val TAG = "TallyViewerEdit"

        /** The token of the [Op] of a whole csv load (D465). zh-CN: csv 整份载入所用 [Op] 的令牌 (D465). */
        private const val LOAD_TOKEN = "viewer-csv-load"

        /** The least change of [progress] that is shown. zh-CN: 显示出来的 [progress] 最小变化. */
        private const val PROGRESS_STEP = 0.01f

        /** [e] stops a whole csv load because the viewer closed (D465). zh-CN: [e] 表示查看器已关闭, csv 整份载入因此停止 (D465). */
        private fun cancelled(e: Throwable) = e is XlsxFailure && e.code == XlsxErrorCodes.CANCELLED

        private val TEXT_FORMATS = setOf(XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV)

        /** Checkpoint directories in use by any viewer of the process. zh-CN: 本进程中任一查看器正在使用的检查点目录. */
        private val active: MutableSet<String> = ConcurrentHashMap.newKeySet()

        /** The format the extension of [name] names, or null. zh-CN: [name] 的扩展名所指的格式, 或 null. */
        fun formatOf(name: String?): String? = when (name?.substringAfterLast('.', "")?.lowercase(Locale.ROOT)) {
            "xlsx" -> XlsxContract.FORMAT_XLSX
            "xlsm" -> XlsxContract.FORMAT_XLSM
            "xls" -> XlsxContract.FORMAT_XLS
            "csv" -> XlsxContract.FORMAT_CSV
            "tsv" -> XlsxContract.FORMAT_TSV
            "ods" -> XlsxContract.FORMAT_ODS
            else -> null
        }

        /** [name] with an extension that names [format]. zh-CN: 带有表示 [format] 的扩展名的 [name]. */
        fun withExtension(name: String?, format: String): String {
            val base = name?.takeIf { it.isNotBlank() } ?: "book"
            if (formatOf(base) == format) return base
            return base + "." + format
        }

        /** An output that drops what is written, for the trial ods write. zh-CN: 丢弃写入内容的输出, 用于试写 ods. */
        private object Discard : OutputStream() {

            override fun write(b: Int) = Unit

            override fun write(b: ByteArray, off: Int, len: Int) = Unit

        }

        /** Removes checkpoints of a viewer that did not finish (a killed process). zh-CN: 删除未正常结束的查看器 (进程被杀) 留下的检查点. */
        private fun sweep(directory: File) {
            val now = System.currentTimeMillis()
            directory.listFiles()?.forEach { file ->
                if (file.path !in active && now - file.lastModified() > STALE_MILLIS) file.deleteRecursively()
            }
        }

    }

}

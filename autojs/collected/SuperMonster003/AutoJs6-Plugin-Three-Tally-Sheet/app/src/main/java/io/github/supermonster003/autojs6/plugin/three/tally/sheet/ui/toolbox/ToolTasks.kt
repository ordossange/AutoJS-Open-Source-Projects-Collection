package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import android.content.Context
import android.media.MediaScannerConnection
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Ops
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import java.io.File
import java.util.concurrent.Executors

/**
 * One toolbox run (roadmap P4.2): the tool, its inputs and options and the folder the result goes to. [state] and
 * [progress] change on the main thread; [progress] is a fraction, or [INDETERMINATE] while the total is not known.
 * zh-CN: 一次工具箱执行 (路线图 P4.2): 工具, 输入与选项, 以及结果所在目录. [state] 与 [progress] 在主线程上变化; [progress] 为比例,
 * 总数未知时为 [INDETERMINATE].
 */
internal class ToolTask(
    val id: Int,
    val kind: ToolKind,
    /** The first input's name, shown by the home card and the notification. zh-CN: 第一个输入的名称, 首页卡片与通知显示它. */
    val title: String,
    val inputCount: Int,
    internal val sources: List<ToolSource>,
    internal val options: ToolOptions,
    val folder: File,
) {

    sealed interface State {
        data object Queued : State
        data object Running : State
        class Done(val result: ToolResult) : State
        class Failed(val failure: TaskFailure) : State
    }

    var state by mutableStateOf<State>(State.Queued)
        internal set

    var progress by mutableFloatStateOf(INDETERMINATE)
        internal set

    val finished: Boolean get() = state is State.Done || state is State.Failed

    @Volatile
    internal var cancelled = false
        private set

    @Volatile
    internal var op: Op? = null

    /** Stops the task; a queued task fails with `CANCELLED` without starting. zh-CN: 停止任务; 排队中的任务不启动, 直接以 `CANCELLED` 失败. */
    fun cancel() {
        cancelled = true
        op?.let { ToolTasks.cancel(it) }
    }

    companion object {

        const val INDETERMINATE = -1f

    }

}

/**
 * The toolbox task queue (roadmap P4.2): one task at a time, in the order started, on one background thread of the plugin
 * process, kept running by [ToolTaskService] after the wizard is left. Each task runs [ToolRunner] under its own engine
 * operation, so cancelling stops it within one row or block; a single sheet result joins the recent files and the media
 * store. [tasks] (main thread) lists the tasks until the home screen or the wizard dismisses them.
 * zh-CN: 工具箱任务队列 (路线图 P4.2): 在插件进程的一个后台线程上按开始顺序一次执行一个任务, 离开向导后由 [ToolTaskService] 保持运行.
 * 每个任务在自己的引擎操作下运行 [ToolRunner], 因此取消在一行或一块之内生效; 单个表格结果加入最近文件与媒体库. [tasks] (主线程)
 * 列出任务, 直到首页或向导将其移除.
 */
internal object ToolTasks {

    private const val TOKEN = "toolbox"

    /** Progress is posted to the main thread at most this often. zh-CN: 进度至多以此间隔发送到主线程. */
    private const val PROGRESS_INTERVAL_MILLIS = 100L

    private val main = Handler(Looper.getMainLooper())

    private val ops = Ops()

    private val executor = Executors.newSingleThreadExecutor { runnable ->
        Thread(runnable, "3-tally-toolbox").apply { isDaemon = true }
    }

    private var nextId = 1

    private val observers = LinkedHashSet<() -> Unit>()

    val tasks = mutableStateListOf<ToolTask>()

    val active: List<ToolTask> get() = tasks.filter { !it.finished }

    /** The folder of the copies a task works on. zh-CN: 任务所用副本的目录. */
    fun workDirectory(context: Context, id: Int): File = File(context.applicationContext.cacheDir, "toolbox/work/task-$id")

    /** Queues a task (main thread) and makes sure the foreground service runs. zh-CN: 排入一个任务 (主线程) 并确保前台服务在运行. */
    fun submit(context: Context, kind: ToolKind, sources: List<ToolSource>, options: ToolOptions, folder: File): ToolTask {
        require(sources.isNotEmpty()) { "no input" }
        val app = context.applicationContext
        val task = ToolTask(nextId++, kind, sources.first().displayName, sources.size, sources, options, folder)
        tasks += task
        changed()
        ToolTaskService.start(app)
        executor.execute { execute(app, task) }
        return task
    }

    fun find(id: Int): ToolTask? = tasks.firstOrNull { it.id == id }

    /** Removes a finished task from the list with its notification. zh-CN: 从列表中移除一个已结束的任务及其通知. */
    fun dismiss(context: Context, task: ToolTask) {
        if (!task.finished || !tasks.remove(task)) return
        ToolTaskService.withdraw(context.applicationContext, task.id)
        changed()
    }

    /** Calls [observer] on the main thread after every change of a task. zh-CN: 每次任务变化后在主线程上调用 [observer]. */
    fun observe(observer: () -> Unit) {
        observers += observer
    }

    fun stopObserving(observer: () -> Unit) {
        observers -= observer
    }

    internal fun cancel(op: Op) = ops.cancel(op.id, TOKEN)

    private fun changed() {
        observers.toList().forEach { it() }
    }

    private fun post(block: () -> Unit) {
        main.post {
            block()
            changed()
        }
    }

    private fun execute(app: Context, task: ToolTask) {
        if (task.cancelled) {
            post { task.state = ToolTask.State.Failed(TaskFailure.cancelled()) }
            return
        }
        post { task.state = ToolTask.State.Running }
        val op = ops.start(TOKEN, task)
        task.op = op
        if (task.cancelled) ops.cancel(op.id, TOKEN)
        val outcome = try {
            val result = ToolRunner.of(app, workDirectory(app, task.id)).run(task.kind, task.sources, task.options, task.folder, op, progressOf(task))
            publish(app, result)
            ToolTask.State.Done(result)
        } catch (e: Throwable) {
            if (e is VirtualMachineError && e !is OutOfMemoryError) throw e
            ToolTask.State.Failed(if (task.cancelled) TaskFailure.cancelled() else TaskFailure.of(e))
        } finally {
            task.op = null
            ops.finish(op)
        }
        post {
            if (outcome is ToolTask.State.Done) task.progress = 1f
            task.state = outcome
        }
    }

    /**
     * The progress of [task] as a fraction of the total rows, when the tool states one; posted at most every
     * [PROGRESS_INTERVAL_MILLIS].
     * zh-CN: [task] 的进度, 为总行数 (工具给出时) 的比例; 至多每 [PROGRESS_INTERVAL_MILLIS] 发送一次.
     */
    private fun progressOf(task: ToolTask): RowProgress = object : RowProgress {

        @Volatile
        private var total = -1L

        private var last = 0L

        override fun total(rows: Long) {
            total = rows
        }

        override fun rows(done: Long) {
            val now = SystemClock.uptimeMillis()
            if (now - last < PROGRESS_INTERVAL_MILLIS) return
            last = now
            val total = total
            val fraction = if (total > 0) (done.toFloat() / total).coerceIn(0f, 1f) else ToolTask.INDETERMINATE
            main.post {
                if (task.state == ToolTask.State.Running) {
                    task.progress = fraction
                    changed()
                }
            }
        }

    }

    /**
     * Makes the results visible: a single sheet joins the recent files, every result is passed to the media scanner (so
     * a computer connected by USB sees it).
     * zh-CN: 让结果可见: 单个表格加入最近文件, 每个结果都交给媒体扫描 (这样经 USB 连接的电脑能看到它).
     */
    private fun publish(app: Context, result: ToolResult) {
        result.files.singleOrNull()?.takeIf { ToolboxFiles.isSheet(it) }?.let { RecentFiles.add(app, it) }
        val paths = result.files.map { it.absolutePath }.toTypedArray()
        if (paths.isNotEmpty()) runCatching { MediaScannerConnection.scanFile(app, paths, null, null) }
    }

}

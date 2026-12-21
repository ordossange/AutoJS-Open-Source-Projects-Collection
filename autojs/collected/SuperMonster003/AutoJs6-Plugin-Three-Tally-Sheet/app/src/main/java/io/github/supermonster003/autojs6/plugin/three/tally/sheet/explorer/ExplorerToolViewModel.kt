package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import android.app.Application
import android.content.Context
import android.os.Binder
import android.os.Handler
import android.os.Looper
import android.os.RemoteException
import android.os.SystemClock
import androidx.annotation.VisibleForTesting
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.EncodingDetector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.SheetMeta
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Merger
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.StorageAccess
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.autojs.plugin.explorer.api.IExplorerActionHostSession
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.FileNotFoundException
import java.nio.charset.Charset
import java.util.UUID
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

/**
 * The state of one file manager tool screen (roadmap P3.5), kept across configuration changes: reading the selected
 * files (format, sheets, encoding, password), the options of the tool, the progress and the outcome. The host has no
 * progress screen of its own (as for 3-Paper, appendix D Q70 there), so this screen shows it and the results go next to
 * the selected files through the host session (appendix D Q2 (a)). The selected files are copied into the cache first
 * (the engine reads files); an encrypted one gets a fresh copy for every read, as the engine decrypts in place. Engine
 * and host calls run on one worker thread; the state lives on the main thread.
 * zh-CN: 一个文件管理器工具界面的状态 (路线图 P3.5), 在配置变更后保留: 读取选中的文件 (格式, sheet, 编码, 密码), 工具的选项, 进度与结果.
 * 宿主没有自己的进度界面 (与 3-Paper 相同, 见其附录 D Q70), 因此由本界面显示进度, 结果经宿主会话写到选中文件旁边 (附录 D Q2 (a)). 选中的
 * 文件先复制到缓存 (引擎读取的是文件); 加密文件每次读取都用新副本, 因为引擎会原地解密. 引擎与宿主调用在一个工作线程上运行, 状态都在主线程上.
 */
internal class ExplorerToolViewModel(application: Application) : AndroidViewModel(application) {

    sealed interface Phase {
        data object Inspecting : Phase
        data object Ready : Phase
        data object Running : Phase

        /**
         * [readable] holds the paths of the results this plugin can read in place (all files access).
         * zh-CN: [readable] 为本插件能直接读取的结果路径 (所有文件访问权限).
         */
        class Done(val outcome: ExplorerToolRunner.Outcome, val readable: Set<String>) : Phase {

            /**
             * How [result] opens in the viewer: its copy when there is one (no all files access, appendix D Q70
             * (b)), else the result itself when readable; null when neither (the file manager opens it).
             * zh-CN: [result] 在查看器中的打开方式: 有副本时用副本 (没有所有文件访问权限, 附录 D Q70 (b)), 否则在可读时用结果本身;
             * 两者都没有时为 null (由文件管理器打开).
             */
            fun viewOf(result: Published): ResultView? = when {
                result.copy != null -> ResultView(result.name, result.copy, copy = true)
                result.path in readable -> ResultView(result.name, File(result.path), copy = false)
                else -> null
            }

        }

        /** [canRetry]: back to the options is possible (the host session still works). zh-CN: [canRetry]: 可以回到选项 (宿主会话仍可用). */
        class Failed(val failure: ToolFailure, val canRetry: Boolean) : Phase
    }

    /** The password of a merged workbook (appendix D Q31). zh-CN: 合并所得工作簿的密码 (附录 D Q31). */
    enum class PasswordMode {
        /** That of the first encrypted input (Q31 (a)). zh-CN: 沿用第一个加密输入的密码 (Q31 (a)). */
        KEEP,

        /** No password (`outputPassword: null`, Q31 (c)). zh-CN: 不加密 (`outputPassword: null`, Q31 (c)). */
        NONE,

        /** A new password (`outputPassword`, Q31 (c)). zh-CN: 新密码 (`outputPassword`, Q31 (c)). */
        SET,
    }

    /** One selected file and what reading it found. zh-CN: 一个选中的文件及读取它的结果. */
    class Input(val target: ToolTarget) {

        /** The format read from its content, null until read. zh-CN: 按内容判定的格式, 读取之前为 null. */
        var format by mutableStateOf<String?>(null)
            internal set

        var encrypted by mutableStateOf(false)
            internal set

        /** It opens only with a password not given yet. zh-CN: 需要尚未给出的密码才能打开. */
        var locked by mutableStateOf(false)
            internal set

        var wrongPassword by mutableStateOf(false)
            internal set

        var unlocking by mutableStateOf(false)
            internal set

        /** The password it opened with. zh-CN: 打开它所用的密码. */
        var password by mutableStateOf<String?>(null)
            internal set

        var sheets by mutableStateOf<List<SheetMeta>>(emptyList())
            internal set

        /** The detected encoding of a csv / tsv file. zh-CN: csv / tsv 文件探测到的编码. */
        var detectedEncoding by mutableStateOf<String?>(null)
            internal set

        var error by mutableStateOf<ToolFailure?>(null)
            internal set

        /** The local copy, never changed (worker thread). zh-CN: 本地副本, 从不改动 (工作线程). */
        @Volatile
        internal var file: File? = null

        val text: Boolean get() = format == XlsxContract.FORMAT_CSV || format == XlsxContract.FORMAT_TSV

        val usable: Boolean get() = format != null && !locked && error == null

    }

    private val main = Handler(Looper.getMainLooper())
    private val worker: ExecutorService = Executors.newSingleThreadExecutor { runnable ->
        Thread(runnable, "3-tally-explorer").apply { isDaemon = true }
    }

    private val cacheRoot = File(application.cacheDir, CACHE_DIR)
    private val sessionDir = File(cacheRoot, UUID.randomUUID().toString())

    private var started = false
    private var runs = 0L

    @Volatile
    private var session: IExplorerActionHostSession? = null

    /** Kept so the host can tell when this process dies (`attachClient`). zh-CN: 保留它, 宿主借此得知本进程死亡 (`attachClient`). */
    private var client: Binder? = null

    @Volatile
    private var op: Op? = null

    var tool by mutableStateOf<ExplorerTool?>(null)
        private set

    var parentPath by mutableStateOf<String?>(null)
        private set

    val inputs = mutableStateListOf<Input>()

    var phase by mutableStateOf<Phase>(Phase.Inspecting)
        private set

    /** From 0 to 1, or a negative value while the total is unknown. zh-CN: 0 到 1, 总量未知时为负值. */
    var progress by mutableFloatStateOf(-1f)
        private set

    var cancelling by mutableStateOf(false)
        private set

    /** The sheet to convert to csv, 1-based. zh-CN: 要转换为 csv 的 sheet, 1 基. */
    var sheet by mutableIntStateOf(1)

    /** The encoding of a csv / tsv source, null for the detected one. zh-CN: csv / tsv 源的编码, null 为探测到的编码. */
    var sourceEncoding by mutableStateOf<String?>(null)

    var targetEncoding by mutableStateOf(UTF_8)

    /** A byte order mark on a Unicode csv output. zh-CN: Unicode csv 输出带字节顺序标记. */
    var bom by mutableStateOf(true)

    var mergeMode by mutableStateOf(XlsxContract.MERGE_MODE_SHEETS)
        private set

    var mergeHeader by mutableStateOf(true)

    var mergeFormat by mutableStateOf(XlsxContract.FORMAT_XLSX)

    var passwordMode by mutableStateOf(PasswordMode.NONE)

    var newPassword by mutableStateOf("")

    /** The merge output can carry a password: a workbook (xlsx, xls or ods). zh-CN: 合并输出可以带密码: 输出为工作簿 (xlsx, xls 或 ods). */
    val mergePasswordOffered: Boolean get() = mergeFormat in MERGE_FORMATS

    val mergeFormats: List<String>
        get() = if (mergeMode == XlsxContract.MERGE_MODE_ROWS) MERGE_FORMATS + XlsxContract.FORMAT_CSV else MERGE_FORMATS

    /** A Unicode target, where a byte order mark means something. zh-CN: Unicode 目标编码, 字节顺序标记对它才有意义. */
    val bomOffered: Boolean get() = targetEncoding.startsWith("UTF-", ignoreCase = true)

    val canStart: Boolean
        get() {
            val current = tool ?: return false
            if (phase != Phase.Ready || inputs.isEmpty() || inputs.any { !it.usable }) return false
            return when (current) {
                ExplorerTool.MERGE -> inputs.size >= 2 && !(mergePasswordOffered && passwordMode == PasswordMode.SET && newPassword.isEmpty())
                ExplorerTool.TO_CSV, ExplorerTool.TO_IMAGE -> inputs.first().text || inputs.first().sheets.any { it.index == sheet }
                else -> true
            }
        }

    /** The encodings offered: the common ones and the detected or default one. zh-CN: 提供的编码: 常用编码, 以及探测到的或默认的编码. */
    fun encodings(): List<String> {
        val extra = listOfNotNull(inputs.firstOrNull()?.detectedEncoding, defaultEncodingName())
        return (ENCODINGS + extra).distinctBy { it.lowercase() }
    }

    fun selectMergeMode(mode: String) {
        mergeMode = mode
        if (mode == XlsxContract.MERGE_MODE_SHEETS && mergeFormat !in MERGE_FORMATS) mergeFormat = XlsxContract.FORMAT_XLSX
    }

    fun selectTargetEncoding(name: String) {
        targetEncoding = name
    }

    /** Starts once with the file manager request [request]. zh-CN: 以文件管理器请求 [request] 启动, 只执行一次. */
    fun start(request: ToolRequest?) {
        if (started) return
        started = true
        if (request == null) {
            phase = Phase.Failed(ToolFailure(R.string.explorer_error_no_files), canRetry = false)
            return
        }
        tool = request.tool
        parentPath = request.parentDisplayPath
        val host = ToolRequest.hostSessionOf(request.session)
        if (host == null) {
            phase = Phase.Failed(ToolFailure(R.string.explorer_error_no_session), canRetry = false)
            return
        }
        when {
            request.tool == ExplorerTool.MERGE && request.targets.size > XlsxContract.MAX_MERGE_INPUTS -> {
                phase = Phase.Failed(ToolFailure(R.string.explorer_error_too_many_inputs, args = listOf(XlsxContract.MAX_MERGE_INPUTS)), canRetry = false)
                return
            }
            request.tool == ExplorerTool.MERGE && request.targets.size < 2 -> {
                phase = Phase.Failed(ToolFailure(R.string.explorer_error_merge_needs_two), canRetry = false)
                return
            }
        }
        val targets = if (request.tool == ExplorerTool.MERGE) request.targets else request.targets.take(1)
        val entries = targets.map(::Input)
        inputs += entries
        val binder = Binder()
        client = binder
        worker.execute {
            // The host aborts what this process left open if it dies. zh-CN: 本进程死亡时宿主中止它留下的未完成输出.
            runCatching { host.attachClient(binder) }
            session = host
            sweepStale()
            entries.forEachIndexed { index, input ->
                val found = inspect(index, input.target)
                main.post { apply(input, found) }
            }
            main.post { if (phase == Phase.Inspecting) ready() }
        }
    }

    /** Opens the locked [input] with [password]. zh-CN: 用 [password] 打开已锁定的 [input]. */
    fun unlock(input: Input, password: String) {
        if (!input.locked || input.unlocking || password.isEmpty()) return
        input.unlocking = true
        input.wrongPassword = false
        val index = inputs.indexOf(input)
        val source = input.file
        val format = input.format
        worker.execute {
            val found = try {
                val copy = scratchCopy(source ?: throw FileNotFoundException(input.target.displayName), "unlock-$index")
                try {
                    Inspection(format = format, encrypted = true, sheets = sheetsOf(copy, input.target.displayName, password), password = password)
                } finally {
                    copy.parentFile?.deleteRecursively()
                }
            } catch (e: XlsxFailure) {
                if (e.code == XlsxErrorCodes.WRONG_PASSWORD || e.code == XlsxErrorCodes.PASSWORD_REQUIRED) {
                    Inspection(format = format, encrypted = true, locked = true, wrongPassword = true)
                } else {
                    Inspection(format = format, encrypted = true, error = ToolFailure.of(e))
                }
            } catch (e: Throwable) {
                Inspection(format = format, encrypted = true, error = ToolFailure.of(e))
            }
            main.post {
                input.unlocking = false
                apply(input, found)
                if (input.sheets.isNotEmpty() && inputs.firstOrNull() === input) sheet = firstVisible(input.sheets)
            }
        }
    }

    /** Runs the tool with the current options. zh-CN: 按当前选项执行工具. */
    fun run() {
        if (!canStart) return
        val current = tool ?: return
        val host = session ?: return
        val job = Job(
            tool = current,
            inputs = inputs.map { JobInput(it.file, it.target.displayName, it.format, it.encrypted, it.password) },
            sheet = sheet,
            sourceEncoding = sourceEncoding,
            targetEncoding = targetEncoding,
            bom = bom && bomOffered,
            mergeMode = mergeMode,
            mergeHeader = mergeHeader,
            mergeFormat = mergeFormat,
            passwordMode = if (mergePasswordOffered) passwordMode else PasswordMode.NONE,
            newPassword = newPassword,
        )
        val runOp = Op(++runs, OP_TOKEN, this)
        op = runOp
        cancelling = false
        progress = -1f
        phase = Phase.Running
        // Without all files access the results are copied for the viewer (appendix D Q70 (b), D177); they stay until the
        // screen closes. zh-CN: 没有所有文件访问权限时复制结果供查看器打开 (附录 D Q70 (b), D177); 副本保留到界面关闭.
        val copies = if (storageAccess(getApplication())) null else ResultCopies(File(sessionDir, "$RESULTS_DIR-${runOp.id}"))
        worker.execute {
            val runDir = File(sessionDir, "run-${runOp.id}")
            val result = try {
                val tempDir = File(runDir, "tmp").apply { mkdirs() }
                val outcome = execute(job, ExplorerToolRunner(HostOutput(host), tempDir, copies), runDir, runOp, Progress(runOp))
                val readable = (outcome.published.map { it.path } + listOfNotNull(outcome.folder?.path))
                    .filterTo(LinkedHashSet()) { path -> runCatching { File(path).canRead() }.getOrDefault(false) }
                Phase.Done(outcome, readable)
            } catch (e: Throwable) {
                copies?.discard()
                val failure = if (runOp.cancelled) ToolFailure(R.string.explorer_error_cancelled, XlsxErrorCodes.CANCELLED) else ToolFailure.of(e)
                Phase.Failed(failure, canRetry = e !is RemoteException)
            } finally {
                runDir.deleteRecursively()
            }
            main.post {
                if (op === runOp) {
                    op = null
                    cancelling = false
                    phase = result
                }
            }
        }
    }

    fun cancel() {
        val current = op ?: return
        cancelling = true
        current.cancel()
    }

    /** Back to the options after a failure. zh-CN: 失败后回到选项. */
    fun retry() {
        val failed = phase as? Phase.Failed ?: return
        if (failed.canRetry && inputs.isNotEmpty()) phase = Phase.Ready
    }

    override fun onCleared() {
        op?.cancel()
        val host = session
        worker.execute {
            host?.let { runCatching { it.close() } }
            sessionDir.deleteRecursively()
        }
        worker.shutdown()
    }

    private fun ready() {
        phase = Phase.Ready
        val first = inputs.firstOrNull() ?: return
        if (first.sheets.isNotEmpty()) sheet = firstVisible(first.sheets)
        when (tool) {
            ExplorerTool.CSV_RECODE -> {
                // Unicode to the default csv encoding of the settings, anything else to UTF-8.
                // zh-CN: Unicode 转为设置中的默认 csv 编码, 其他转为 UTF-8.
                val detected = first.detectedEncoding
                val unicode = detected?.startsWith("UTF-", ignoreCase = true) == true
                var target = if (unicode) defaultEncodingName() else UTF_8
                if (target.equals(detected, ignoreCase = true)) target = FALLBACK_LOCAL_ENCODING
                targetEncoding = target
            }
            ExplorerTool.MERGE -> passwordMode = if (inputs.any { it.encrypted }) PasswordMode.KEEP else PasswordMode.NONE
            else -> Unit
        }
    }

    private fun apply(input: Input, found: Inspection) {
        input.format = found.format
        input.encrypted = found.encrypted
        input.locked = found.locked
        input.wrongPassword = found.wrongPassword
        input.sheets = found.sheets
        input.detectedEncoding = found.encoding
        input.error = found.error
        if (found.password != null) input.password = found.password
        if (found.file != null) input.file = found.file
    }

    /** What reading a file found. zh-CN: 读取一个文件的结果. */
    private class Inspection(
        val format: String?,
        val encrypted: Boolean = false,
        val locked: Boolean = false,
        val wrongPassword: Boolean = false,
        val sheets: List<SheetMeta> = emptyList(),
        val encoding: String? = null,
        val password: String? = null,
        val error: ToolFailure? = null,
        val file: File? = null,
    )

    private fun inspect(index: Int, target: ToolTarget): Inspection {
        val file = try {
            copyIn(target, File(sessionDir, "in/$index"))
        } catch (e: Throwable) {
            return Inspection(format = null, error = readFailure(e))
        }
        return try {
            val sniffed = FormatSniffer.sniff(file, null, target.displayName)
            when {
                sniffed.encrypted -> Inspection(format = sniffed.format, encrypted = true, locked = true, file = file)
                sniffed.format == XlsxContract.FORMAT_CSV || sniffed.format == XlsxContract.FORMAT_TSV ->
                    Inspection(format = sniffed.format, encoding = detectEncoding(file), file = file)
                else -> try {
                    Inspection(format = sniffed.format, sheets = sheetsOf(file, target.displayName, null), file = file)
                } catch (e: XlsxFailure) {
                    if (e.code != XlsxErrorCodes.PASSWORD_REQUIRED && e.code != XlsxErrorCodes.WRONG_PASSWORD) throw e
                    Inspection(format = sniffed.format, encrypted = true, locked = true, file = file)
                }
            }
        } catch (e: Throwable) {
            Inspection(format = null, error = ToolFailure.of(e), file = file)
        }
    }

    private fun sheetsOf(file: File, displayName: String, password: String?): List<SheetMeta> =
        BookOpener.open(file, BookOpener.Request(mode = XlsxContract.MODE_STREAM, displayName = displayName, password = password)).use { it.sheets }

    private fun detectEncoding(file: File): String {
        val sample = ByteArray(EncodingDetector.SAMPLE_BYTES)
        var length = 0
        file.inputStream().use { input ->
            while (length < sample.size) {
                val read = input.read(sample, length, sample.size - length)
                if (read < 0) break
                length += read
            }
        }
        return EncodingDetector.detect(sample, length, complete = length.toLong() >= file.length()).name
    }

    /**
     * Copies [target] into [dir] as `source.<extension>`: the engine takes the display name from the request, the
     * extension only keeps the local file recognizable.
     * zh-CN: 把 [target] 复制到 [dir], 命名为 `source.<扩展名>`: 引擎从请求中取显示名, 扩展名只为让本地文件可辨认.
     */
    private fun copyIn(target: ToolTarget, dir: File): File {
        dir.mkdirs()
        val extension = FormatSniffer.extension(target.displayName)?.takeIf { SAFE_EXTENSION.matches(it) }
        val file = File(dir, if (extension != null) "source.$extension" else "source")
        val resolver = getApplication<Application>().contentResolver
        val input = resolver.openInputStream(target.uri) ?: throw FileNotFoundException(target.displayName)
        input.use { source -> file.outputStream().use { source.copyTo(it, COPY_BUFFER_BYTES) } }
        return file
    }

    /** A copy of [source] the engine may change, in [name] under the session folder. zh-CN: 引擎可以改动的 [source] 副本, 位于会话目录下的 [name]. */
    private fun scratchCopy(source: File, name: String): File {
        val dir = File(sessionDir, name).apply { deleteRecursively(); mkdirs() }
        return source.copyTo(File(dir, source.name), overwrite = true)
    }

    private fun readFailure(e: Throwable): ToolFailure = when (e) {
        is FileNotFoundException, is SecurityException -> ToolFailure(R.string.explorer_error_read, detail = e.message ?: e.javaClass.simpleName)
        else -> ToolFailure.of(e)
    }

    /** Removes the folders of earlier screens left by a killed process. zh-CN: 删除被杀进程留下的旧界面目录. */
    private fun sweepStale() {
        val cutoff = System.currentTimeMillis() - STALE_MILLIS
        cacheRoot.listFiles()?.forEach { dir ->
            if (dir != sessionDir && dir.lastModified() < cutoff) dir.deleteRecursively()
        }
    }

    private class JobInput(val file: File?, val displayName: String, val format: String?, val encrypted: Boolean, val password: String?)

    private class Job(
        val tool: ExplorerTool,
        val inputs: List<JobInput>,
        val sheet: Int,
        val sourceEncoding: String?,
        val targetEncoding: String,
        val bom: Boolean,
        val mergeMode: String,
        val mergeHeader: Boolean,
        val mergeFormat: String,
        val passwordMode: PasswordMode,
        val newPassword: String,
    )

    private fun execute(job: Job, runner: ExplorerToolRunner, runDir: File, op: Op, progress: RowProgress): ExplorerToolRunner.Outcome {
        // Encrypted inputs are decrypted in place, so they run on a fresh copy. zh-CN: 加密输入会被原地解密, 因此在新副本上执行.
        val files = job.inputs.mapIndexed { index, input ->
            val file = input.file ?: throw FileNotFoundException(input.displayName)
            if (input.encrypted) scratchCopy(file, "${runDir.name}/in/$index") else file
        }
        val first = job.inputs.first()
        return when (job.tool) {
            ExplorerTool.TO_XLSX -> runner.convert(
                files.first(), first.displayName,
                Converter.Request(
                    format = XlsxContract.FORMAT_XLSX,
                    displayName = first.displayName,
                    sourceEncoding = if (isText(first.format)) job.sourceEncoding else null,
                    password = first.password,
                ),
                ExplorerToolRunner.CONVERT_OPERATION, op, progress,
            )
            ExplorerTool.TO_ODS -> runner.convert(
                files.first(), first.displayName,
                Converter.Request(
                    format = XlsxContract.FORMAT_ODS,
                    displayName = first.displayName,
                    sourceEncoding = if (isText(first.format)) job.sourceEncoding else null,
                    password = first.password,
                ),
                ExplorerToolRunner.CONVERT_OPERATION, op, progress,
            )
            ExplorerTool.TO_IMAGE -> runner.toImage(
                files.first(), first.displayName,
                ExplorerToolRunner.ImageRequest(
                    sheetIndex = if (isText(first.format)) null else job.sheet,
                    password = first.password,
                    encoding = if (isText(first.format)) job.sourceEncoding else null,
                ),
                op, progress,
            )
            ExplorerTool.TO_CSV -> runner.convert(
                files.first(), first.displayName,
                Converter.Request(
                    format = XlsxContract.FORMAT_CSV,
                    displayName = first.displayName,
                    sourceEncoding = if (isText(first.format)) job.sourceEncoding else null,
                    sheet = if (isText(first.format)) SheetSelector.FirstVisible else SheetSelector.Index(job.sheet),
                    encoding = job.targetEncoding,
                    bom = job.bom,
                    password = first.password,
                ),
                ExplorerToolRunner.CONVERT_OPERATION, op, progress,
            )
            ExplorerTool.CSV_RECODE -> {
                val format = first.format ?: XlsxContract.FORMAT_CSV
                runner.convert(
                    files.first(), first.displayName,
                    Converter.Request(
                        format = format,
                        sourceFormat = format,
                        displayName = first.displayName,
                        sourceEncoding = job.sourceEncoding,
                        encoding = job.targetEncoding,
                        bom = job.bom,
                    ),
                    ExplorerToolRunner.recodeOperation(canonical(job.targetEncoding)), op, progress,
                )
            }
            ExplorerTool.MERGE -> runner.merge(
                job.inputs.mapIndexed { index, input -> Merger.Input(files[index], input.displayName, input.password) },
                Merger.Request(
                    format = job.mergeFormat,
                    mode = job.mergeMode,
                    header = job.mergeHeader,
                    ownPassword = job.passwordMode != PasswordMode.KEEP,
                    outputPassword = job.newPassword.takeIf { job.passwordMode == PasswordMode.SET && it.isNotEmpty() },
                ),
                op, progress,
            )
            ExplorerTool.SPLIT_SHEETS -> runner.splitSheets(files.first(), first.displayName, first.password, op, progress)
        }
    }

    /** Progress posted to the main thread at most every [PROGRESS_MILLIS]. zh-CN: 最多每 [PROGRESS_MILLIS] 向主线程发送一次进度. */
    private inner class Progress(private val owner: Op) : RowProgress {

        @Volatile
        private var total = -1L

        private var last = 0L

        override fun total(rows: Long) {
            total = rows
        }

        override fun rows(done: Long) {
            val now = SystemClock.uptimeMillis()
            if (now - last < PROGRESS_MILLIS) return
            last = now
            val all = total
            val fraction = if (all > 0) (done.toFloat() / all).coerceIn(0f, 1f) else -1f
            main.post { if (op === owner) progress = fraction }
        }

    }

    companion object {

        const val CACHE_DIR = "explorer"

        /** The prefix of the folders of result copies in the screen folder. zh-CN: 界面目录中结果副本目录的前缀. */
        const val RESULTS_DIR = "results"

        /**
         * Whether this plugin has all files access when a run starts ([StorageAccess]); the device tests set both answers.
         * zh-CN: 执行开始时本插件是否有所有文件访问权限 ([StorageAccess]); 设备测试会设置两种结果.
         */
        @VisibleForTesting
        @Volatile
        internal var storageAccess: (Context) -> Boolean = StorageAccess::granted

        const val UTF_8 = "UTF-8"

        private const val OP_TOKEN = "explorer"

        private const val COPY_BUFFER_BYTES = 64 * 1024

        private const val PROGRESS_MILLIS = 100L

        private const val STALE_MILLIS = 24L * 60 * 60 * 1000

        private val MERGE_FORMATS = listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS, XlsxContract.FORMAT_ODS)

        private val SAFE_EXTENSION = Regex("[a-z0-9]{1,8}")

        /** The recoding target when the default csv encoding is the source's own. zh-CN: 默认 csv 编码与源相同时的转码目标. */
        private const val FALLBACK_LOCAL_ENCODING = "GB18030"

        /** The encodings every screen offers. zh-CN: 每个界面都提供的编码. */
        val ENCODINGS = listOf(UTF_8, "GB18030", "Big5", "Shift_JIS", "EUC-KR", "windows-1252", "ISO-8859-1", "UTF-16LE", "UTF-16BE")

        fun firstVisible(sheets: List<SheetMeta>): Int = (sheets.firstOrNull { !it.hidden } ?: sheets.first()).index

        fun defaultEncodingName(): String = runCatching { EncodingDetector.defaultEncoding().name() }.getOrDefault("GB18030")

        private fun isText(format: String?) = format == XlsxContract.FORMAT_CSV || format == XlsxContract.FORMAT_TSV

        /** The name of [encoding] as Java knows it (`utf-8` gives `UTF-8`). zh-CN: Java 所知的 [encoding] 名称 (`utf-8` 得到 `UTF-8`). */
        private fun canonical(encoding: String): String = runCatching { Charset.forName(encoding).name() }.getOrDefault(encoding)

    }

}

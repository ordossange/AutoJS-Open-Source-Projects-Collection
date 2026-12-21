package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import android.app.Application
import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.R
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.Ranges
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillRun
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Ops
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.util.Locale

/**
 * One input of a wizard: its source and what [ToolInspector] found ([info]), or why it could not be read ([failure]).
 * [key] is unique in the wizard and names the test tags.
 * zh-CN: 向导的一个输入: 来源, 以及 [ToolInspector] 的结果 ([info]) 或无法读取的原因 ([failure]). [key] 在向导中唯一, 用于测试标签.
 */
internal class WizardInput(val key: Int, val source: ToolSource) {

    var info by mutableStateOf<InputInfo?>(null)
        internal set

    var failure by mutableStateOf<TaskFailure?>(null)
        internal set

    val loading: Boolean get() = info == null && failure == null

    val name: String get() = source.displayName

    /** Read, and not waiting for a password. zh-CN: 已读取, 且不在等待密码. */
    val ready: Boolean get() = info?.locked == false

}

/**
 * The JSON data file of a template fill (D379): its source and the number of top-level keys once read, or why it cannot
 * be used ([failure]).
 * zh-CN: 模板填充的 JSON 数据文件 (D379): 来源, 以及读取后的顶层键数, 或无法使用的原因 ([failure]).
 */
internal class WizardData(val source: ToolSource) {

    var keys by mutableStateOf<Int?>(null)
        internal set

    var failure by mutableStateOf<TaskFailure?>(null)
        internal set

    val loading: Boolean get() = keys == null && failure == null

    val name: String get() = source.displayName

}

/** Where the password of a merged workbook comes from (appendix D Q31). zh-CN: 合并结果的密码来源 (附录 D Q31). */
internal enum class PasswordChoice { KEEP, NONE, SET }

/**
 * The state of one toolbox wizard (roadmap P4.2), scoped to its navigation entry: the inputs, the options of the tool,
 * the output folder and, once started, the task. Inputs are read on a background thread when added; options that depend
 * on the first input (sheet, columns, csv dialect) take their defaults from it.
 * zh-CN: 一个工具箱向导的状态 (路线图 P4.2), 作用域为其导航条目: 输入, 工具选项, 输出目录, 以及开始后的任务. 输入在添加时于后台线程读取;
 * 依赖第一个输入的选项 (sheet, 列, csv 方言) 以它为默认值.
 */
internal class WizardViewModel(application: Application) : AndroidViewModel(application) {

    private val app: Context get() = getApplication()

    var kind by mutableStateOf(ToolKind.CONVERT)
        private set

    private var initialized = false

    private var nextKey = 1

    val inputs = mutableStateListOf<WizardInput>()

    private val inspections = HashMap<Int, Job>()

    var folder by mutableStateOf(ToolboxPreferences.outputFolder(application))

    /** The id of the started task, null while editing. zh-CN: 已开始任务的 id, 编辑中为 null. */
    var taskId by mutableStateOf<Int?>(null)
        private set

    val task: ToolTask? get() = taskId?.let(ToolTasks::find)

    // Shared by convert, split and dedupe: the 1-based sheet of the first input, 0 for the first visible one.
    // zh-CN: 转换, 拆分与去重共用: 第一个输入的 sheet (1 基), 0 为第一个可见 sheet.
    var sheet by mutableIntStateOf(0)

    /** Row 1 is a header (merge by rows, split by rows or column, dedupe). zh-CN: 第 1 行是表头 (按行合并, 按行或列拆分, 去重). */
    var header by mutableStateOf(true)

    // Convert. zh-CN: 转换.
    var convertFormat by mutableStateOf<String?>(null)

    /** The encoding a csv / tsv source is read with, null for the detected one. zh-CN: csv / tsv 源的读取编码, null 为探测结果. */
    var sourceEncoding by mutableStateOf<String?>(null)

    /** The encoding of a csv / tsv output. zh-CN: csv / tsv 输出的编码. */
    var outputEncoding by mutableStateOf(ToolboxPreferences.csvWriteEncoding(application))

    var bom by mutableStateOf(ToolboxPreferences.csvBom(application))

    // Merge. zh-CN: 合并.
    var mergeMode by mutableStateOf(XlsxContract.MERGE_MODE_SHEETS)

    var mergeFormat by mutableStateOf(XlsxContract.FORMAT_XLSX)

    var passwordChoice by mutableStateOf(PasswordChoice.KEEP)

    var outputPassword by mutableStateOf("")

    // Split. zh-CN: 拆分.
    var splitBy by mutableStateOf(XlsxContract.SPLIT_BY_ROWS)

    var splitCount by mutableStateOf(DEFAULT_SPLIT_ROWS.toString())

    var splitColumn by mutableIntStateOf(1)

    // Recode. zh-CN: 转码.
    var recodeEncoding by mutableStateOf<String?>(null)

    // Dedupe. zh-CN: 去重.
    var dedupeColumns by mutableStateOf<Set<Int>>(emptySet())

    var keep by mutableStateOf(XlsxContract.KEEP_FIRST)

    // Fill (D379). zh-CN: 模板填充 (D379).
    var fillData by mutableStateOf<WizardData?>(null)
        private set

    private var dataJob: Job? = null

    var fillMissing by mutableStateOf(XlsxContract.MISSING_BLANK)

    /** The format of the filled workbook, null for the template's own. zh-CN: 填充结果的格式, null 为沿用模板格式. */
    var fillFormat by mutableStateOf<String?>(null)

    // Render (D380). zh-CN: 转为图片 (D380).
    /** The A1 range, empty for the used range from A1 (Q194 (a)). zh-CN: A1 范围, 为空时是从 A1 起的已用范围 (Q194 (a)). */
    var renderRange by mutableStateOf("")

    var renderScale by mutableStateOf(SheetImages.DEFAULT_SCALE)

    var renderHeadings by mutableStateOf(false)

    var renderFormat by mutableStateOf(XlsxContract.IMAGE_FORMAT_PNG)

    var renderPages by mutableStateOf(true)

    /** The rows the preview counted, for the options it ran with. zh-CN: 预览统计的行数, 对应其运行时的选项. */
    var preview by mutableStateOf<Int?>(null)
        private set

    var previewing by mutableStateOf(false)
        private set

    var previewFailure by mutableStateOf<TaskFailure?>(null)
        private set

    private var previewJob: Job? = null

    private var previewOp: Op? = null

    fun init(kind: ToolKind) {
        if (initialized) return
        initialized = true
        this.kind = kind
        if (kind == ToolKind.SPLIT) splitBy = XlsxContract.SPLIT_BY_ROWS
    }

    val first: WizardInput? get() = inputs.firstOrNull()

    val firstInfo: InputInfo? get() = first?.info

    /** The sheets of the first input. zh-CN: 第一个输入的 sheet 列表. */
    val sheets: List<SheetInfo> get() = firstInfo?.sheets.orEmpty()

    /** The chosen sheet of the first input, the first visible one by default. zh-CN: 第一个输入中选定的 sheet, 默认为第一个可见 sheet. */
    val chosenSheet: SheetInfo?
        get() = sheets.firstOrNull { it.index == sheet } ?: sheets.firstOrNull { !it.hidden } ?: sheets.firstOrNull()

    private val sheetSelector: SheetSelector get() = chosenSheet?.let { SheetSelector.Index(it.index) } ?: SheetSelector.FirstVisible

    // ---- Inputs. zh-CN: 输入. ----

    /** Adds picked files ([kind] with a single input replaces it). zh-CN: 添加选中的文件 (单输入的工具会替换原输入). */
    fun addInputs(sources: List<ToolSource>) {
        if (sources.isEmpty()) return
        if (!kind.multiple) {
            inputs.toList().forEach(::remove)
        }
        val room = if (kind.multiple) XlsxContract.MAX_MERGE_INPUTS - inputs.size else 1
        sources.take(room.coerceAtLeast(0)).forEach { source ->
            val input = WizardInput(nextKey++, source)
            inputs += input
            inspect(input)
        }
        optionsChanged()
    }

    fun addFiles(files: List<File>) = addInputs(files.map { ToolSource.of(Uri.fromFile(it), it.name) })

    fun addUris(uris: List<Uri>) = addInputs(uris.map { ToolSource.of(it, displayNameOf(app, it)) })

    fun remove(input: WizardInput) {
        inspections.remove(input.key)?.cancel()
        inputs.remove(input)
        File(inspectionRoot(app), input.key.toString()).deleteRecursively()
        optionsChanged()
    }

    fun move(input: WizardInput, by: Int) {
        val from = inputs.indexOf(input)
        val to = from + by
        if (from < 0 || to !in inputs.indices) return
        inputs.removeAt(from)
        inputs.add(to, input)
        optionsChanged()
    }

    /** Reads [input] again with [password]. zh-CN: 用 [password] 重新读取 [input]. */
    fun unlock(input: WizardInput, password: String) {
        val index = inputs.indexOf(input)
        if (index < 0) return
        inspections.remove(input.key)?.cancel()
        File(inspectionRoot(app), input.key.toString()).deleteRecursively()
        val unlocked = WizardInput(nextKey++, input.source.withPassword(password))
        inputs[index] = unlocked
        inspect(unlocked)
        optionsChanged()
    }

    private fun inspect(input: WizardInput) {
        val dir = File(inspectionRoot(app), input.key.toString())
        inspections[input.key] = viewModelScope.launch {
            val outcome = withContext(Dispatchers.IO) {
                runCatching { ToolInspector.inspect(input.source, { ToolRunner.openSource(app, it) }, dir) }
            }
            outcome.onSuccess { info ->
                input.info = info
                if (input === inputs.firstOrNull()) firstInspected(info)
            }.onFailure { input.failure = TaskFailure.of(it) }
            inspections.remove(input.key)
        }
    }

    /** Defaults that follow the first input. zh-CN: 跟随第一个输入的默认值. */
    private fun firstInspected(info: InputInfo) {
        sheet = 0
        splitColumn = 1
        dedupeColumns = emptySet()
        sourceEncoding = null
        if (convertFormat == null || convertFormat == info.format) convertFormat = defaultConvertFormat(info)
        if (kind == ToolKind.SPLIT && info.text && splitBy == XlsxContract.SPLIT_BY_SHEET) splitBy = XlsxContract.SPLIT_BY_ROWS
        recodeEncoding = defaultRecodeEncoding(info.csv?.encoding, ToolboxPreferences.csvReadEncoding(app))
    }

    // ---- The data file of a fill. zh-CN: 填充的数据文件. ----

    /** Uses [source] as the JSON data of the fill and reads it on a background thread. zh-CN: 以 [source] 为填充的 JSON 数据, 并在后台线程读取. */
    fun setData(source: ToolSource) {
        dataJob?.cancel()
        val data = WizardData(source)
        fillData = data
        dataJob = viewModelScope.launch {
            val outcome = withContext(Dispatchers.IO) { runCatching { ToolRunner.openSource(app, source).use { FillRun.decode(it).size } } }
            outcome.onSuccess { data.keys = it }.onFailure { data.failure = dataFailure(it) }
        }
    }

    fun setDataFile(file: File) = setData(ToolSource.of(Uri.fromFile(file), file.name))

    fun setDataUri(uri: Uri) = setData(ToolSource.of(uri, displayNameOf(app, uri)))

    fun removeData() {
        dataJob?.cancel()
        dataJob = null
        fillData = null
    }

    // ---- Options. zh-CN: 选项. ----

    /** The formats a fill can write: the template's own first (null), then the workbook formats. zh-CN: 填充可写出的格式: 先是模板自身格式 (null), 再是各工作簿格式. */
    val fillFormats: List<String?>
        get() = listOf(null) + WORKBOOK_FORMATS.filter { it != firstInfo?.format }

    /** An empty range, or one the renderer accepts. zh-CN: 范围为空, 或是渲染器接受的写法. */
    val renderRangeValid: Boolean
        get() = renderRange.isBlank() || runCatching { Ranges.parse(renderRange, SheetLimits.XLSX) }.isSuccess

    /** The formats a conversion of the first input can write. zh-CN: 第一个输入可转换成的格式. */
    val convertTargets: List<String>
        get() = CONVERT_TARGETS.filter { it != firstInfo?.format }

    val mergeFormats: List<String>
        get() = if (mergeMode == XlsxContract.MERGE_MODE_SHEETS) WORKBOOK_FORMATS else WORKBOOK_FORMATS + TEXT_FORMATS

    val splitModes: List<String>
        get() = if (firstInfo?.text == true) listOf(XlsxContract.SPLIT_BY_ROWS, XlsxContract.SPLIT_BY_COLUMN) else SPLIT_MODES

    fun chooseMergeMode(mode: String) {
        mergeMode = mode
        if (mergeFormat !in mergeFormats) mergeFormat = XlsxContract.FORMAT_XLSX
    }

    /** Any option changed: the dedupe preview no longer matches. zh-CN: 任一选项变化后, 去重预览不再对应. */
    fun optionsChanged() {
        previewJob?.cancel()
        previewJob = null
        previewOp?.let(PreviewOps::cancel)
        previewOp = null
        previewing = false
        preview = null
        previewFailure = null
    }

    val splitRows: Int? get() = splitCount.trim().toIntOrNull()?.takeIf { it > 0 }

    /** Why the task cannot start, null when it can. zh-CN: 任务不能开始的原因, 可以开始时为 null. */
    val blocker: Blocker?
        get() {
            if (inputs.isEmpty()) return Blocker.NO_INPUT
            if (inputs.any { it.loading }) return Blocker.READING
            if (inputs.any { it.failure != null }) return Blocker.UNREADABLE
            if (inputs.any { it.info?.locked == true }) return Blocker.LOCKED
            if (kind.workbookOnly && firstInfo?.text == true) return Blocker.NOT_WORKBOOK
            if (kind == ToolKind.MERGE && inputs.size < 2) return Blocker.MERGE_COUNT
            if (kind == ToolKind.RECODE && firstInfo?.text != true) return Blocker.NOT_TEXT
            if (kind == ToolKind.SPLIT && splitBy == XlsxContract.SPLIT_BY_ROWS && splitRows == null) return Blocker.SPLIT_ROWS
            if (kind == ToolKind.MERGE && passwordChoice == PasswordChoice.SET && mergeFormat in WORKBOOK_FORMATS && outputPassword.isEmpty()) {
                return Blocker.PASSWORD
            }
            if (kind == ToolKind.FILL) {
                val data = fillData ?: return Blocker.NO_DATA
                if (data.loading) return Blocker.DATA_READING
                if (data.failure != null) return Blocker.DATA_INVALID
                if (passwordChoice == PasswordChoice.SET && outputPassword.isEmpty()) return Blocker.PASSWORD
            }
            if (kind == ToolKind.RENDER && !renderRangeValid) return Blocker.RANGE
            return null
        }

    /** The options of the run, from the current choices. zh-CN: 由当前选择得出的执行选项. */
    fun options(): ToolOptions {
        val info = firstInfo
        return when (kind) {
            ToolKind.CONVERT -> {
                val format = convertFormat ?: info?.let(::defaultConvertFormat) ?: XlsxContract.FORMAT_XLSX
                val textOut = format in TEXT_FORMATS
                ToolOptions.Convert(
                    format = format,
                    sheet = sheetSelector,
                    sourceEncoding = if (info?.text == true) sourceEncoding else null,
                    encoding = if (textOut) outputEncoding else null,
                    bom = !textOut || bom,
                )
            }
            ToolKind.MERGE -> {
                val text = mergeFormat in TEXT_FORMATS
                ToolOptions.Merge(
                    mode = mergeMode,
                    format = mergeFormat,
                    header = header,
                    ownPassword = !text && passwordChoice != PasswordChoice.KEEP,
                    password = if (!text && passwordChoice == PasswordChoice.SET) outputPassword else null,
                )
            }
            ToolKind.SPLIT -> ToolOptions.Split(
                by = splitBy,
                sheet = sheetSelector,
                count = if (splitBy == XlsxContract.SPLIT_BY_ROWS) splitRows ?: DEFAULT_SPLIT_ROWS else 0,
                column = if (splitBy == XlsxContract.SPLIT_BY_COLUMN) splitColumn else 0,
                header = header,
            )
            ToolKind.RECODE -> ToolOptions.Recode(
                encoding = recodeEncoding ?: defaultRecodeEncoding(info?.csv?.encoding, ToolboxPreferences.csvReadEncoding(app)),
                sourceEncoding = sourceEncoding,
                // The delimiter found in the source is kept. zh-CN: 保留源中探测到的分隔符.
                delimiter = info?.csv?.delimiter?.toString(),
                bom = bom,
            )
            ToolKind.DEDUPE -> ToolOptions.Dedupe(
                sheet = sheetSelector,
                columns = dedupeColumns.takeIf { it.isNotEmpty() }?.sorted()?.toIntArray(),
                keep = keep,
                header = header,
            )
            ToolKind.FILL -> ToolOptions.Fill(
                format = fillFormat?.takeIf { it != info?.format },
                missing = fillMissing,
                ownPassword = passwordChoice != PasswordChoice.KEEP,
                password = if (passwordChoice == PasswordChoice.SET) outputPassword else null,
            )
            ToolKind.RENDER -> {
                val text = info?.text == true
                ToolOptions.Render(
                    sheetIndex = if (text) null else chosenSheet?.index,
                    range = renderRange.trim().takeIf { it.isNotEmpty() },
                    scale = renderScale,
                    headings = renderHeadings,
                    format = renderFormat,
                    pages = renderPages,
                    sourceEncoding = if (text) sourceEncoding else null,
                )
            }
        }
    }

    /** Counts the rows the deduplication would remove. zh-CN: 统计去重将删除的行数. */
    fun runPreview() {
        val source = first?.source ?: return
        val options = options() as? ToolOptions.Dedupe ?: return
        optionsChanged()
        previewing = true
        val op = PreviewOps.start()
        previewOp = op
        // Each preview has its own folder: a stopped one may still be closing its copy. zh-CN: 每次预览使用自己的目录: 已停止的预览可能仍在关闭副本.
        val dir = File(app.cacheDir, "toolbox/preview/${op.id}")
        previewJob = viewModelScope.launch {
            val outcome = withContext(Dispatchers.IO) {
                try {
                    runCatching { ToolRunner.of(app, dir).previewDedupe(source, options, op) }
                } finally {
                    PreviewOps.finish(op)
                }
            }
            if (previewOp !== op) return@launch
            previewOp = null
            previewing = false
            outcome.onSuccess { preview = it }.onFailure { previewFailure = TaskFailure.of(it) }
        }
    }

    // ---- The task. zh-CN: 任务. ----

    /** The sources of the run: the inputs, then for a fill the data file. zh-CN: 执行的来源: 各输入, 填充时再加数据文件. */
    fun sources(): List<ToolSource> = inputs.map { it.source } + listOfNotNull(fillData?.source?.takeIf { kind == ToolKind.FILL })

    fun start(): ToolTask? {
        if (blocker != null) return null
        val task = ToolTasks.submit(app, kind, sources(), options(), folder)
        taskId = task.id
        return task
    }

    /** Back to the options after a finished task (which stays on the home screen). zh-CN: 任务结束后回到选项 (任务仍留在首页). */
    fun edit() {
        taskId = null
    }

    override fun onCleared() {
        inspections.values.forEach { it.cancel() }
        dataJob?.cancel()
        previewJob?.cancel()
        previewOp?.let(PreviewOps::cancel)
        runCatching { inspectionRoot(app).deleteRecursively() }
        super.onCleared()
    }

    /** Why a wizard cannot start yet. zh-CN: 向导尚不能开始的原因. */
    enum class Blocker {
        NO_INPUT, READING, UNREADABLE, LOCKED, MERGE_COUNT, NOT_TEXT, SPLIT_ROWS, PASSWORD, NOT_WORKBOOK, NO_DATA, DATA_READING, DATA_INVALID, RANGE,
    }

    /** A private registry, so a preview stopped by leaving is cancelled within one row. zh-CN: 私有登记, 使离开时停止的预览在一行内取消. */
    private object PreviewOps {

        private const val TOKEN = "preview"

        private val ops = Ops()

        fun start(): Op = ops.start(TOKEN)

        fun finish(op: Op) = ops.finish(op)

        fun cancel(op: Op) = ops.cancel(op.id, TOKEN)

    }

    companion object {

        const val DEFAULT_SPLIT_ROWS = 1000

        val WORKBOOK_FORMATS = listOf(XlsxContract.FORMAT_XLSX, XlsxContract.FORMAT_XLS, XlsxContract.FORMAT_ODS)

        val TEXT_FORMATS = listOf(XlsxContract.FORMAT_CSV, XlsxContract.FORMAT_TSV)

        val CONVERT_TARGETS = WORKBOOK_FORMATS + TEXT_FORMATS

        val SPLIT_MODES = listOf(XlsxContract.SPLIT_BY_SHEET, XlsxContract.SPLIT_BY_ROWS, XlsxContract.SPLIT_BY_COLUMN)

        val KEEPS = listOf(XlsxContract.KEEP_FIRST, XlsxContract.KEEP_LAST)

        val MISSING_POLICIES = listOf(XlsxContract.MISSING_BLANK, XlsxContract.MISSING_KEEP, XlsxContract.MISSING_ERROR)

        val IMAGE_FORMATS = listOf(XlsxContract.IMAGE_FORMAT_PNG, XlsxContract.IMAGE_FORMAT_JPG, XlsxContract.IMAGE_FORMAT_WEBP)

        /** Pixels per dp offered for a drawing (the engine takes 0.25 to 4). zh-CN: 绘制可选的每 dp 像素数 (引擎接受 0.25 到 4). */
        val RENDER_SCALES = listOf(1.0, 1.5, 2.0, 3.0, 4.0)

        /**
         * A data file that is not a JSON object fails with its own message, not the one of wrong options.
         * zh-CN: 不是 JSON 对象的数据文件给出专门的提示, 而不是选项错误的提示.
         */
        fun dataFailure(error: Throwable): TaskFailure = TaskFailure.of(error).let { failure ->
            if (failure.code == XlsxErrorCodes.INVALID_ARGUMENT) TaskFailure(R.string.wizard_data_invalid, failure.code, failure.detail) else failure
        }

        /** A csv / tsv becomes an xlsx, a workbook a csv. zh-CN: csv / tsv 默认转为 xlsx, 工作簿默认转为 csv. */
        fun defaultConvertFormat(info: InputInfo): String = if (info.text) XlsxContract.FORMAT_XLSX else XlsxContract.FORMAT_CSV

        /**
         * A Unicode source is recoded to the legacy encoding of the settings (GB18030 unless changed), anything else to UTF-8.
         * zh-CN: Unicode 源默认转为设置中的传统编码 (未修改时为 GB18030), 其他编码默认转为 UTF-8.
         */
        fun defaultRecodeEncoding(detected: String?, legacy: String): String =
            if (detected != null && detected.uppercase(Locale.ROOT).startsWith("UTF")) {
                legacy.takeUnless { it.uppercase(Locale.ROOT).startsWith("UTF") } ?: ToolboxPreferences.DEFAULT_READ_ENCODING
            } else {
                "UTF-8"
            }

        fun inspectionRoot(context: Context) = File(context.cacheDir, "toolbox/inputs")

        /** The name the provider gives [uri], the last path segment otherwise. zh-CN: 提供方给出的 [uri] 名称, 否则为路径最后一段. */
        fun displayNameOf(context: Context, uri: Uri): String = runCatching {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
                if (cursor.moveToFirst()) cursor.getString(0) else null
            }
        }.getOrNull()?.takeIf { it.isNotBlank() } ?: uri.lastPathSegment?.substringAfterLast('/')?.takeIf { it.isNotBlank() } ?: "spreadsheet"

    }

}

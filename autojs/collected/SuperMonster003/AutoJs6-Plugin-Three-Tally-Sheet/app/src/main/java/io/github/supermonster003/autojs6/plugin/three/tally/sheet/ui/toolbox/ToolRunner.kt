package io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox

import android.content.Context
import android.net.Uri
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillRun
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Deduper
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Merger
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.OutputNames
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Splitter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.io.File
import java.io.FileNotFoundException
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.util.Locale

/**
 * A file the user picked for a tool: where it is ([location], the string form of [uri]: `file` from the plugin's file
 * browser, `content` from the system picker), its name and its password, if any. The location is kept as a string so
 * the runner can be tested on the JVM, where `Uri` cannot be created.
 * zh-CN: 用户为工具选择的文件: 位置 ([location], 即 [uri] 的字符串形式: 插件文件浏览器给出 `file`, 系统选择器给出 `content`), 名称与密码 (如有).
 * 位置以字符串保存, 使执行器能在 JVM 上测试 (JVM 上无法创建 `Uri`).
 */
internal class ToolSource(val location: String, val displayName: String, val password: String? = null) {

    val uri: Uri get() = Uri.parse(location)

    fun withPassword(password: String?) = ToolSource(location, displayName, password)

    companion object {

        fun of(uri: Uri, displayName: String) = ToolSource(uri.toString(), displayName)

    }

}

/**
 * The options of one toolbox run (roadmap P4.2), set by the wizard. Encodings and delimiters are the names the engine
 * takes; null leaves them to the engine (detected for a source, the default for an output).
 * zh-CN: 一次工具箱执行的选项 (路线图 P4.2), 由向导设置. 编码与分隔符为引擎接受的名称; null 交给引擎 (源为探测结果, 输出为默认值).
 */
internal sealed interface ToolOptions {

    class Convert(
        val format: String,
        val sheet: SheetSelector = SheetSelector.FirstVisible,
        /** The encoding of a csv / tsv source, null to detect it. zh-CN: csv / tsv 源的编码, null 为自动探测. */
        val sourceEncoding: String? = null,
        /** The encoding of a csv / tsv output. zh-CN: csv / tsv 输出的编码. */
        val encoding: String? = null,
        /** The delimiter of a csv output. zh-CN: csv 输出的分隔符. */
        val delimiter: String? = null,
        val bom: Boolean = true,
    ) : ToolOptions

    class Merge(
        val mode: String,
        val format: String,
        val header: Boolean = true,
        /**
         * False leaves the output password to the inputs (Q31 (a): the first encrypted input's), true uses [password]
         * (Q31 (c); none when null).
         * zh-CN: false 时输出密码由输入决定 (Q31 (a): 第一个加密输入的密码), true 时使用 [password] (Q31 (c); null 为不加密).
         */
        val ownPassword: Boolean = false,
        val password: String? = null,
    ) : ToolOptions

    class Split(
        val by: String,
        val sheet: SheetSelector = SheetSelector.FirstVisible,
        val count: Int = 0,
        val column: Int = 0,
        /** Row 1 is a header repeated in every part (Q30 (b)). zh-CN: 第 1 行是每个部分都重复的表头 (Q30 (b)). */
        val header: Boolean = true,
    ) : ToolOptions

    class Recode(
        val encoding: String,
        /** The source encoding, null to detect it. zh-CN: 源编码, null 为自动探测. */
        val sourceEncoding: String? = null,
        /** The delimiter of the output, null for the default of the format. zh-CN: 输出的分隔符, null 为该格式的默认值. */
        val delimiter: String? = null,
        val bom: Boolean = true,
    ) : ToolOptions

    class Dedupe(
        val sheet: SheetSelector = SheetSelector.FirstVisible,
        /** 1-based key columns, null for every column. zh-CN: 1 基的键列, null 为全部列. */
        val columns: IntArray? = null,
        val keep: String = XlsxContract.KEEP_FIRST,
        val header: Boolean = true,
    ) : ToolOptions

    /**
     * A template fill (D379): the first source is the template, the second the JSON data file. [format] null keeps the
     * template's format; the output password follows the template unless [ownPassword] (as [Merge]).
     * zh-CN: 模板填充 (D379): 第一个源是模板, 第二个是 JSON 数据文件. [format] 为 null 时沿用模板格式; 输出密码沿用模板的, 除非 [ownPassword]
     * (同 [Merge]).
     */
    class Fill(
        val format: String? = null,
        val missing: String = XlsxContract.MISSING_BLANK,
        val ownPassword: Boolean = false,
        val password: String? = null,
    ) : ToolOptions

    /**
     * An image drawing of one sheet (D380): the 1-based [sheetIndex] (null for csv / tsv), the [range] (null for the used
     * range from A1, Q194 (a)), pixels per dp, the row and column headings, the image format and whether a sheet too large
     * for one image is paged by rows.
     * zh-CN: 一个 sheet 的图片绘制 (D380): 1 基的 [sheetIndex] (csv / tsv 为 null), [range] (null 为从 A1 起的已用范围, Q194 (a)), 每 dp 的像素数,
     * 行列表头, 图片格式, 以及一张放不下时是否按行分页.
     */
    class Render(
        val sheetIndex: Int? = null,
        val range: String? = null,
        val scale: Double = SheetImages.DEFAULT_SCALE,
        val headings: Boolean = false,
        val format: String = XlsxContract.IMAGE_FORMAT_PNG,
        val pages: Boolean = true,
        /** The encoding of a csv / tsv source, null to detect it. zh-CN: csv / tsv 源的编码, null 为自动探测. */
        val sourceEncoding: String? = null,
    ) : ToolOptions {

        /** The `renderImage` options of the drawing, named [outputName]. zh-CN: 绘制对应的 `renderImage` 选项, 以 [outputName] 命名. */
        fun values(outputName: String, password: String?): LinkedHashMap<String, Any?> = linkedMapOf<String, Any?>(
            XlsxContract.KEY_PAGES to pages,
            XlsxContract.KEY_SCALE to scale,
            XlsxContract.KEY_HEADINGS to headings,
            XlsxContract.KEY_IMAGE_FORMAT to format,
            XlsxContract.KEY_OUTPUT_NAME to outputName,
        ).apply {
            sheetIndex?.let { put(XlsxContract.KEY_SHEET_INDEX, it) }
            range?.let { put(XlsxContract.KEY_RANGE, it) }
            password?.let { put(XlsxContract.KEY_PASSWORD, it) }
            sourceEncoding?.let { put(XlsxContract.KEY_ENCODING, it) }
        }

    }

}

/**
 * What a run wrote: the result files (in [folder] when a split wrote a folder), the engine warnings (English, as the
 * engine words them) and, for a deduplication, the rows removed.
 * zh-CN: 一次执行写出的内容: 结果文件 (拆分写出文件夹时位于 [folder] 中), 引擎警告 (英文, 引擎原文), 去重时还有删除的行数.
 */
internal class ToolResult(val files: List<File>, val folder: File?, val warnings: List<String>, val removed: Int? = null) {

    /** The path the home card and the notification show. zh-CN: 首页卡片与通知显示的路径. */
    val displayPath: String get() = (folder ?: files.firstOrNull())?.absolutePath.orEmpty()

}

/**
 * Runs one toolbox task on the engine tool operations of P2.8 (roadmap P4.2). Every input is first copied into [workDir]
 * (the engine may decrypt an input in place, and a document of the system picker is not a file); a result is written
 * under a hidden temporary name in the output folder and renamed when complete, so a failure or a cancellation leaves
 * nothing behind. Names follow appendix D Q2 (a) in the chosen folder: `<stem>-<operation>.<format>`, with `-2`, `-3`
 * when taken; a split writes its parts into a new folder `<stem>-split`.
 * zh-CN: 在 P2.8 的引擎工具操作上执行一个工具箱任务 (路线图 P4.2). 每个输入先复制到 [workDir] (引擎可能原地解密输入, 系统选择器给出的文档也不是
 * 文件); 结果先以隐藏的临时名称写在输出目录中, 完成后改名, 因此失败或取消不留下任何内容. 名称在所选目录中遵循附录 D Q2 (a):
 * `<stem>-<操作>.<格式>`, 已占用时加 `-2`, `-3`; 拆分把各部分写进新文件夹 `<stem>-split`.
 */
internal class ToolRunner(private val open: (ToolSource) -> InputStream, private val workDir: File) {

    fun run(kind: ToolKind, sources: List<ToolSource>, options: ToolOptions, folder: File, op: Op, progress: RowProgress): ToolResult {
        require(sources.isNotEmpty()) { "no input" }
        if (!folder.isDirectory && !folder.mkdirs()) throw OutputFailure("cannot create ${folder.absolutePath}")
        workDir.deleteRecursively()
        workDir.mkdirs()
        try {
            val inputs = sources.mapIndexed { index, source -> copy(source, File(workDir, "input-$index"), open, op) }
            val first = sources.first()
            return when (options) {
                is ToolOptions.Convert -> single(folder, first.displayName, CONVERT_OPERATION, options.format) { out ->
                    val request = Converter.Request(
                        format = options.format,
                        sourceEncoding = options.sourceEncoding,
                        displayName = first.displayName,
                        sheet = options.sheet,
                        encoding = options.encoding,
                        delimiter = options.delimiter,
                        bom = options.bom,
                        password = first.password,
                    )
                    warningsOf(Converter.run(inputs.first(), request, out, workDir, op, progress)) to null
                }
                is ToolOptions.Recode -> {
                    val format = recodeFormat(first.displayName)
                    single(folder, first.displayName, recodeOperation(options.encoding), format) { out ->
                        val request = Converter.Request(
                            format = format,
                            sourceFormat = format,
                            sourceEncoding = options.sourceEncoding,
                            displayName = first.displayName,
                            encoding = options.encoding,
                            delimiter = options.delimiter,
                            bom = options.bom,
                        )
                        warningsOf(Converter.run(inputs.first(), request, out, workDir, op, progress)) to null
                    }
                }
                is ToolOptions.Merge -> single(folder, first.displayName, MERGE_OPERATION, options.format) { out ->
                    val request = Merger.Request(
                        format = options.format,
                        mode = options.mode,
                        header = options.header,
                        ownPassword = options.ownPassword,
                        outputPassword = options.password,
                    )
                    val merged = inputs.mapIndexed { index, file -> Merger.Input(file, sources[index].displayName, sources[index].password) }
                    warningsOf(Merger.run(merged, request, out, workDir, op, progress)) to null
                }
                is ToolOptions.Dedupe -> single(folder, first.displayName, DEDUPE_OPERATION, sameFormat(inputs.first(), first)) { out ->
                    val outcome = Deduper.run(inputs.first(), dedupeRequest(options, first), out, workDir, op, progress)
                    warningsOf(outcome.result) to outcome.removed
                }
                is ToolOptions.Split -> split(inputs.first(), first, options, folder, op, progress)
                is ToolOptions.Fill -> {
                    require(inputs.size == 2) { "a fill takes a template and a data file" }
                    single(folder, first.displayName, FILL_OPERATION, options.format ?: sameFormat(inputs.first(), first)) { out ->
                        val request = FillRun.Request(
                            format = options.format,
                            data = null,
                            images = emptyList(),
                            missing = options.missing,
                            password = first.password,
                            ownOutputPassword = options.ownPassword,
                            outputPassword = options.password,
                        )
                        val data = inputs[1]
                        val result = FillRun.run(
                            inputs.first(), first.displayName, request, { data.inputStream() }, { throw IllegalStateException("the wizard passes no images") },
                            out, workDir, op,
                        ) { done, total ->
                            progress.total(total)
                            progress.rows(done)
                        }
                        warningsOf(result) to null
                    }
                }
                is ToolOptions.Render -> render(inputs.first(), first, options, folder, op, progress)
            }
        } finally {
            workDir.deleteRecursively()
        }
    }

    /**
     * The rows a deduplication of [source] would remove, for the preview of the wizard: the tool runs into a stream that
     * discards what it gets.
     * zh-CN: 对 [source] 去重将删除的行数, 用于向导的预览: 工具写入一个丢弃所有内容的流.
     */
    fun previewDedupe(source: ToolSource, options: ToolOptions.Dedupe, op: Op): Int {
        workDir.deleteRecursively()
        workDir.mkdirs()
        try {
            val file = copy(source, File(workDir, "input"), open, op)
            return Deduper.run(file, dedupeRequest(options, source), Discarding, workDir, op, null).removed
        } finally {
            workDir.deleteRecursively()
        }
    }

    /**
     * Writes one result named after [sourceName] into [folder] through [write], which answers the warnings and the rows
     * removed.
     * zh-CN: 经 [write] 把一个以 [sourceName] 命名的结果写进 [folder]; [write] 返回警告与删除的行数.
     */
    private fun single(folder: File, sourceName: String, operation: String, format: String, write: (OutputStream) -> Pair<List<String>, Int?>): ToolResult {
        val name = OutputNames.siblingName(sourceName, operation, format) { File(folder, it).exists() || temporaryOf(File(folder, it)).exists() }
        val target = File(folder, name)
        val temporary = temporaryOf(target)
        try {
            val (warnings, removed) = temporary.outputStream().buffered().use(write)
            publish(temporary, target)
            return ToolResult(listOf(target), null, warnings, removed)
        } catch (e: Throwable) {
            temporary.delete()
            throw e
        }
    }

    /**
     * Splits [file] part by part, so only one output is open at a time, into a new folder; the progress counts across the
     * parts. The folder is removed again when the split fails.
     * zh-CN: 逐部分拆分 [file], 每次只打开一个输出, 写进新文件夹; 进度跨部分累计. 拆分失败时删除该文件夹.
     */
    private fun split(file: File, source: ToolSource, options: ToolOptions.Split, folder: File, op: Op, progress: RowProgress): ToolResult {
        val book = BookOpener.open(file, BookOpener.Request(displayName = source.displayName, password = source.password), op)
        book.use {
            val workbook = (book as? PoiBook)?.workbook
            val macros = (workbook as? XSSFWorkbook)?.isMacroEnabled == true
            val request = Splitter.Request(sheet = options.sheet, by = options.by, count = options.count, column = options.column, header = options.header)
            val plan = Splitter.plan(book, source.displayName, request, macros, op)
            val csv = book as? CsvBook
            progress.total(plan.parts.sumOf { it.size }.takeIf { it > 0 } ?: -1L)
            val target = uniqueFolder(folder, OutputNames.stem(source.displayName) + SPLIT_SUFFIX)
            if (!target.mkdirs()) throw OutputFailure("cannot create ${target.absolutePath}")
            try {
                val warnings = LinkedHashSet(plan.warnings)
                val files = ArrayList<File>(plan.parts.size)
                var base = 0L
                for (part in plan.parts) {
                    op.checkCancelled()
                    val offset = base
                    val partProgress = RowProgress { done -> progress.rows(offset + done) }
                    val output = File(target, part.name)
                    val result = output.outputStream().buffered().use { out ->
                        Splitter.run(book, workbook, csv, Splitter.Plan(plan.id, listOf(part), emptyList()), listOf(out), workDir, op, partProgress)
                    }
                    (result["outputs"] as? List<*>)?.forEach { entry -> warnings += warningsOf((entry as? Map<*, *>).orEmpty()) }
                    warnings += warningsOf(result)
                    files += output
                    base += part.size
                    progress.rows(base)
                }
                op.checkCancelled()
                return ToolResult(files, target, warnings.toList())
            } catch (e: Throwable) {
                target.deleteRecursively()
                throw e
            }
        }
    }

    /**
     * Draws one sheet of [file] as [options] say (D380): one image is `<stem>-image.<format>` in [folder], more pages go
     * into a new folder `<stem>-images`, removed again when the drawing fails. A drawing that passes the image limits is
     * made at the largest scale that fits, with a warning (D377).
     * zh-CN: 按 [options] 绘制 [file] 的一个 sheet (D380): 一张图片时为 [folder] 中的 `<stem>-image.<格式>`, 多页时放进新文件夹
     * `<stem>-images`, 绘制失败时删除该文件夹. 超出图片上限时以可容纳的最大比例绘制并给出警告 (D377).
     */
    private fun render(file: File, source: ToolSource, options: ToolOptions.Render, folder: File, op: Op, progress: RowProgress): ToolResult {
        val name = imageName(folder, source.displayName, options.format)
        return SheetImages.draw(file, source.displayName, options.values(name, source.password), op, progress) { pages ->
            writeImages(pages, folder, name, source.displayName, op)
        }
    }

    companion object {

        const val CONVERT_OPERATION = "converted"

        const val MERGE_OPERATION = "merged"

        const val DEDUPE_OPERATION = "deduped"

        const val SPLIT_SUFFIX = "-split"

        /** The suffix of a filled template (`invoice-filled.xlsx`). zh-CN: 填充结果的后缀 (`invoice-filled.xlsx`). */
        const val FILL_OPERATION = "filled"

        /** The suffix of a single image (`report-image.png`), as in the file manager. zh-CN: 单张图片的后缀 (`report-image.png`), 与文件管理器相同. */
        const val IMAGE_OPERATION = "image"

        /** The folder of the pages of a paged drawing (`report-images`). zh-CN: 分页绘制的各页所在的文件夹 (`report-images`). */
        const val IMAGES_SUFFIX = "-images"

        private const val BUFFER_SIZE = 64 * 1024

        private val SAFE_EXTENSION = Regex("[A-Za-z0-9]{1,8}")

        /** A runner that reads `file` and `content` sources through [context]. zh-CN: 经 [context] 读取 `file` 与 `content` 源的执行器. */
        fun of(context: Context, workDir: File): ToolRunner = ToolRunner({ source -> openSource(context.applicationContext, source) }, workDir)

        fun openSource(context: Context, source: ToolSource): InputStream = try {
            if (source.uri.scheme == "file") {
                File(checkNotNull(source.uri.path)).inputStream()
            } else {
                context.contentResolver.openInputStream(source.uri) ?: throw FileNotFoundException(source.uri.toString())
            }
        } catch (e: FileNotFoundException) {
            throw XlsxFailure(XlsxErrorCodes.FILE_NOT_FOUND, source.displayName, e)
        } catch (e: SecurityException) {
            throw XlsxFailure(XlsxErrorCodes.FILE_NOT_FOUND, source.displayName, e)
        }

        /**
         * Copies [source] into [dir] as `source.<extension>`: the engine takes the name from the request, the extension
         * only keeps the copy recognizable.
         * zh-CN: 把 [source] 复制到 [dir], 命名为 `source.<扩展名>`: 引擎从请求中取名称, 扩展名只为让副本可辨认.
         */
        fun copy(source: ToolSource, dir: File, open: (ToolSource) -> InputStream, op: Op?): File {
            op?.checkCancelled()
            dir.mkdirs()
            val extension = FormatSniffer.extension(source.displayName)?.takeIf { SAFE_EXTENSION.matches(it) }
            val target = File(dir, if (extension != null) "source.$extension" else "source")
            open(source).use { input ->
                target.outputStream().use { out ->
                    val buffer = ByteArray(BUFFER_SIZE)
                    while (true) {
                        val count = input.read(buffer)
                        if (count < 0) break
                        out.write(buffer, 0, count)
                        op?.checkCancelled()
                    }
                }
            }
            return target
        }

        /** The suffix of a recoded file: the encoding in lower case (`data-gb18030.csv`). zh-CN: 转码文件的后缀: 小写的编码名 (`data-gb18030.csv`). */
        fun recodeOperation(encoding: String): String = encoding.lowercase(Locale.ROOT)

        /** A recoded file keeps tsv, anything else is written as csv. zh-CN: 转码保留 tsv, 其他写为 csv. */
        fun recodeFormat(displayName: String): String =
            if (OutputNames.formatOf(displayName) == XlsxContract.FORMAT_TSV) XlsxContract.FORMAT_TSV else XlsxContract.FORMAT_CSV

        /** The hidden name a result is written under until it is complete. zh-CN: 结果写完之前使用的隐藏名称. */
        fun temporaryOf(target: File): File = File(target.parentFile, ".${target.name}.part")

        /**
         * The name of a single image of [displayName] in [format] not taken in [folder] (`report-image.png`, then `report-image-2.png`).
         * zh-CN: [folder] 中未被占用的 [displayName] 单张图片名 (`report-image.png`, 之后 `report-image-2.png`).
         */
        fun imageName(folder: File, displayName: String, format: String): String =
            OutputNames.siblingName(displayName, IMAGE_OPERATION, format) { File(folder, it).exists() || temporaryOf(File(folder, it)).exists() }

        /**
         * Writes the [pages] of a drawing into [folder] (D380): one page as [name] through a hidden temporary file, more pages
         * in a new folder `<stem>-images` (`-2` and on when taken) under their page names; a failure removes what was written.
         * zh-CN: 把一次绘制的各页 [pages] 写入 [folder] (D380): 单页经隐藏的临时文件写为 [name], 多页按页名写进新文件夹 `<stem>-images` (已被占用时加
         * `-2` 起的后缀); 失败时删除已写的内容.
         */
        fun writeImages(pages: SheetImages.Pages, folder: File, name: String, displayName: String, op: Op): ToolResult {
            if (pages.count == 1) {
                val target = File(folder, name)
                val temporary = temporaryOf(target)
                try {
                    temporary.outputStream().buffered().use { pages.write(0, it) }
                    op.checkCancelled()
                    publish(temporary, target)
                    return ToolResult(listOf(target), null, pages.warnings.toList())
                } catch (e: Throwable) {
                    temporary.delete()
                    throw e
                }
            }
            val target = uniqueFolder(folder, OutputNames.stem(displayName) + IMAGES_SUFFIX)
            if (!target.mkdirs()) throw OutputFailure("cannot create ${target.absolutePath}")
            try {
                val files = pages.names.mapIndexed { index, page ->
                    op.checkCancelled()
                    File(target, page).also { output -> output.outputStream().buffered().use { pages.write(index, it) } }
                }
                op.checkCancelled()
                return ToolResult(files, target, pages.warnings.toList())
            } catch (e: Throwable) {
                target.deleteRecursively()
                throw e
            }
        }

        private fun publish(temporary: File, target: File) {
            if (target.exists() || !temporary.renameTo(target)) throw OutputFailure("cannot write ${target.absolutePath}")
        }

        /** A folder name not taken in [parent]: [name], then `name-2`, `name-3` and so on. zh-CN: [parent] 中未被占用的文件夹名. */
        private fun uniqueFolder(parent: File, name: String): File {
            var candidate = File(parent, name)
            var number = 2
            while (candidate.exists()) candidate = File(parent, "$name-${number++}")
            return candidate
        }

        fun warningsOf(result: Map<*, *>): List<String> = (result["warnings"] as? List<*>).orEmpty().mapNotNull { it?.toString() }

        private fun dedupeRequest(options: ToolOptions.Dedupe, source: ToolSource) = Deduper.Request(
            sheet = options.sheet,
            columns = options.columns,
            keep = options.keep,
            header = options.header,
            password = source.password,
            displayName = source.displayName,
        )

        /** A deduplicated file keeps the format of its source. zh-CN: 去重后的文件保持源格式. */
        private fun sameFormat(file: File, source: ToolSource): String = FormatSniffer.sniff(file, null, source.displayName).format

    }

}

/** The output folder or a result in it cannot be written. zh-CN: 无法写入输出目录或其中的结果. */
internal class OutputFailure(message: String) : IOException(message)

/** A stream that drops what it gets (`OutputStream.nullOutputStream` needs API 33). zh-CN: 丢弃所有内容的流 (`OutputStream.nullOutputStream` 需要 API 33). */
private object Discarding : OutputStream() {

    override fun write(b: Int) = Unit

    override fun write(b: ByteArray, off: Int, len: Int) = Unit

}

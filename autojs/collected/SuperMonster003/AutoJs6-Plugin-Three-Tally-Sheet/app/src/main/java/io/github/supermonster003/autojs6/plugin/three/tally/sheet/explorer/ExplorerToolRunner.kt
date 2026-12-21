package io.github.supermonster003.autojs6.plugin.three.tally.sheet.explorer

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Merger
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Splitter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ui.toolbox.SheetImages
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.explorer.api.ExplorerActionProtocol
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.OutputStream

/**
 * Runs the file manager tools of roadmap P3.5 on the engine tool operations of P2.8 ([Converter], [Merger],
 * [Splitter]) and writes the results through [HostOutput] next to the selected files (appendix D Q2 (a)): one file for
 * a conversion, a recoding or a merge, one file per sheet for a split (published together as an output batch, or in a
 * folder `<name>-sheets` when there are more sheets than a batch holds). Inputs are local files the tool may change
 * (an encrypted package is decrypted in place). A failure or a cancellation leaves nothing in the folder. With [copies]
 * (no all files access) every file result is also copied for the viewer before it is published (appendix D Q70 (b));
 * a folder of sheets is not.
 * zh-CN: 在 P2.8 的引擎工具操作 ([Converter], [Merger], [Splitter]) 上执行路线图 P3.5 的文件管理器工具, 经 [HostOutput] 把结果写到选中
 * 文件旁边 (附录 D Q2 (a)): 转换, 转码与合并各得一个文件, 拆分每个 sheet 一个文件 (作为一个输出批一起发布; sheet 多于一批能容纳的数量时
 * 放进文件夹 `<名称>-sheets`). 输入是工具可以改动的本地文件 (加密包会被原地解密). 失败或取消时文件夹中不留下任何内容. 给出 [copies]
 * (没有所有文件访问权限) 时, 每个文件结果在发布之前另复制一份供查看器打开 (附录 D Q70 (b)); sheet 文件夹不复制.
 */
internal class ExplorerToolRunner(private val output: HostOutput, private val tempDir: File, private val copies: ResultCopies? = null) {

    /** What a run produced: the published results (or the folder holding them) and the engine warnings in English. zh-CN: 一次执行的结果: 已发布的结果 (或存放它们的文件夹) 与引擎的英文警告. */
    class Outcome(val published: List<Published>, val folder: Published?, val files: Int, val warnings: List<String>)

    /**
     * Converts or recodes [source] (named [displayName]) as [request] says into `<stem>-<operation>.<format>`.
     * zh-CN: 按 [request] 把 [source] (名为 [displayName]) 转换或转码为 `<stem>-<operation>.<format>`.
     */
    fun convert(source: File, displayName: String, request: Converter.Request, operation: String, op: Op, progress: RowProgress): Outcome {
        val pending = output.createFile(OutputCandidates.of(OutputCandidates.sibling(displayName, operation, request.format), request.format), HostOutput.mimeOf(request.format))
        try {
            val result = pending.write { out -> Converter.run(source, request, out, tempDir, op, progress) }
            op.checkCancelled()
            return Outcome(listOf(commit(pending, op)), null, 1, warningsOf(result))
        } catch (e: Throwable) {
            output.abort(pending)
            throw e
        }
    }

    /** Merges [inputs] into `<first stem>-merged.<format>`. zh-CN: 把 [inputs] 合并为 `<第一个输入的 stem>-merged.<format>`. */
    fun merge(inputs: List<Merger.Input>, request: Merger.Request, op: Op, progress: RowProgress): Outcome {
        val first = inputs.first().displayName ?: inputs.first().file.name
        val pending = output.createFile(OutputCandidates.of(OutputCandidates.sibling(first, MERGE_OPERATION, request.format), request.format), HostOutput.mimeOf(request.format))
        try {
            val result = pending.write { out -> Merger.run(inputs, request, out, tempDir, op, progress) }
            op.checkCancelled()
            return Outcome(listOf(commit(pending, op)), null, 1, warningsOf(result))
        } catch (e: Throwable) {
            output.abort(pending)
            throw e
        }
    }

    /**
     * Splits [source] into one workbook per sheet, named by the split plan (`<stem>-<sheet>.<format>`).
     * zh-CN: 把 [source] 拆分为每个 sheet 一个工作簿, 按拆分计划命名 (`<stem>-<sheet 名>.<format>`).
     */
    fun splitSheets(source: File, displayName: String, password: String?, op: Op, progress: RowProgress): Outcome {
        val book = BookOpener.open(source, BookOpener.Request(displayName = displayName, password = password), op)
        book.use {
            val workbook = (book as? PoiBook)?.workbook
            val macros = (workbook as? XSSFWorkbook)?.isMacroEnabled == true
            val plan = Splitter.plan(book, displayName, Splitter.Request(by = XlsxContract.SPLIT_BY_SHEET), macros, op)
            val csv = book as? CsvBook
            progress.total(plan.parts.sumOf { it.size }.takeIf { it > 0 } ?: -1L)
            val warnings = LinkedHashSet(plan.warnings)
            var base = 0L
            // One part at a time, so only one descriptor is open; the progress counts across the parts.
            // zh-CN: 一次写一个部分, 只打开一个描述符; 进度跨部分累计.
            fun write(index: Int, out: OutputStream) {
                val part = plan.parts[index]
                val offset = base
                val partProgress = object : RowProgress {
                    override fun rows(done: Long) = progress.rows(offset + done)
                }
                val result = Splitter.run(book, workbook, csv, Splitter.Plan(plan.id, listOf(part), emptyList()), listOf(out), tempDir, op, partProgress)
                (result["outputs"] as? List<*>)?.forEach { entry -> warnings += warningsOf((entry as? Map<*, *>).orEmpty()) }
                base += part.size
                progress.rows(base)
            }
            return publishParts(plan.parts.map { Part(it.name, it.format) }, OutputCandidates.folder(displayName), op, ::write, warnings)
        }
    }

    /**
     * Renders one sheet of [source] (named [displayName]) to images as [request] says (roadmap P12.3, D239, D252): the
     * used range from A1 (Q194 (a)), paged by rows when one image would pass the pixel limits (D237), and drawn at the
     * largest scale that fits when even the pages would not (too wide, or more pages than allowed), with a warning. One
     * page is `<stem>-image.<format>`, more pages are `<stem>-image-1.<format>` and on, published together (or in a folder
     * `<stem>-images` when there are more than a batch holds).
     * zh-CN: 按 [request] 把 [source] (名为 [displayName]) 的一个 sheet 渲染为图片 (路线图 P12.3, D239, D252): 范围为从 A1 起的已用区域
     * (Q194 (a)), 单张会超出像素上限时按行分页 (D237), 分页仍放不下 (太宽, 或页数超出上限) 时按可容纳的最大比例绘制并给出警告. 一页时为
     * `<stem>-image.<format>`, 多页时为 `<stem>-image-1.<format>` 起, 一起发布 (多于一批能容纳的数量时放进文件夹 `<stem>-images`).
     */
    fun toImage(source: File, displayName: String, request: ImageRequest, op: Op, progress: RowProgress): Outcome {
        val format = request.format
        val single = OutputCandidates.sibling(displayName, IMAGE_OPERATION, format)
        return SheetImages.draw(source, displayName, request.values(single), op, progress) { pages ->
            val parts = pages.names.map { Part(it, format) }
            publishParts(parts, OutputCandidates.folder(displayName, IMAGES_FOLDER_OPERATION), op, pages::write, pages.warnings)
        }
    }

    /**
     * What [toImage] draws: the 1-based [sheetIndex] of a workbook (null for csv / tsv), the [password] of an encrypted
     * file, the [encoding] of a text file, pixels per dp and the image format.
     * zh-CN: [toImage] 绘制的内容: 工作簿的 [sheetIndex] (1 基, csv / tsv 为 null), 加密文件的 [password], 文本文件的 [encoding], 每 dp 的像素数与图片格式.
     */
    class ImageRequest(
        val sheetIndex: Int?,
        val password: String?,
        val encoding: String?,
        val scale: Double = DEFAULT_IMAGE_SCALE,
        val format: String = XlsxContract.IMAGE_FORMAT_PNG,
    ) {

        /** The render options of the request, paged, named [outputName]. zh-CN: 请求对应的渲染选项, 分页, 以 [outputName] 命名. */
        fun values(outputName: String): LinkedHashMap<String, Any?> = linkedMapOf<String, Any?>(
            XlsxContract.KEY_PAGES to true,
            XlsxContract.KEY_SCALE to scale,
            XlsxContract.KEY_IMAGE_FORMAT to format,
            XlsxContract.KEY_OUTPUT_NAME to outputName,
        ).apply {
            sheetIndex?.let { put(XlsxContract.KEY_SHEET_INDEX, it) }
            password?.let { put(XlsxContract.KEY_PASSWORD, it) }
            encoding?.let { put(XlsxContract.KEY_ENCODING, it) }
        }

    }

    private class Part(val name: String, val format: String)

    /**
     * Writes [parts] in order with [write] and publishes them: one file alone, up to an output batch together, more in a
     * folder named [folderName]. A failure or a cancellation leaves nothing.
     * zh-CN: 用 [write] 按顺序写出 [parts] 并发布: 一个文件单独发布, 不超过一个输出批时一起发布, 更多时放进名为 [folderName] 的文件夹.
     * 失败或取消时不留下任何内容.
     */
    private fun publishParts(parts: List<Part>, folderName: String, op: Op, write: (Int, OutputStream) -> Unit, warnings: Collection<String>): Outcome =
        when {
            parts.size > ExplorerActionProtocol.MAX_OUTPUT_BATCH_ENTRIES -> intoFolder(folderName, parts, op, write, warnings)
            parts.size == 1 -> {
                val part = parts.single()
                val pending = output.createFile(OutputCandidates.of(part.name, part.format), HostOutput.mimeOf(part.format))
                try {
                    pending.write { out -> write(0, out) }
                    op.checkCancelled()
                    Outcome(listOf(commit(pending, op)), null, 1, warnings.toList())
                } catch (e: Throwable) {
                    output.abort(pending)
                    throw e
                }
            }
            else -> {
                val pendings = ArrayList<HostOutput.PendingFile>(parts.size)
                val copied = ArrayList<File?>(parts.size)
                try {
                    for ((index, part) in parts.withIndex()) {
                        op.checkCancelled()
                        val pending = output.createFile(OutputCandidates.of(part.name, part.format), HostOutput.mimeOf(part.format))
                        pendings += pending
                        pending.write { out -> write(index, out) }
                        copied += output.verify(pending, copies, op)
                    }
                    op.checkCancelled()
                    val published = output.publish(pendings).mapIndexed { index, result -> result.withCopy(copied.getOrNull(index)) }
                    Outcome(published, null, pendings.size, warnings.toList())
                } catch (e: Throwable) {
                    pendings.forEach(output::abort)
                    throw e
                }
            }
        }

    private fun intoFolder(folderName: String, parts: List<Part>, op: Op, write: (Int, OutputStream) -> Unit, warnings: Collection<String>): Outcome {
        val folder = output.createFolder(OutputCandidates.of(folderName, ""))
        try {
            for ((index, part) in parts.withIndex()) {
                op.checkCancelled()
                folder.write(part.name) { out -> write(index, out) }
            }
            op.checkCancelled()
            return Outcome(emptyList(), output.commit(folder), parts.size, warnings.toList())
        } catch (e: Throwable) {
            output.abort(folder)
            throw e
        }
    }

    /**
     * Publishes one written file; without all files access it is copied for the viewer first ([copies], appendix D Q70
     * (b)).
     * zh-CN: 发布一个写好的文件; 没有所有文件访问权限时先复制一份供查看器打开 ([copies], 附录 D Q70 (b)).
     */
    private fun commit(pending: HostOutput.PendingFile, op: Op): Published {
        val copy = copies?.let { output.readBack(pending, it, op) }
        op.checkCancelled()
        return output.commit(pending).withCopy(copy)
    }

    companion object {

        const val CONVERT_OPERATION = "converted"

        const val MERGE_OPERATION = "merged"

        /** The suffix of an image result (`report-image.png`). zh-CN: 图片结果的后缀 (`report-image.png`). */
        const val IMAGE_OPERATION = "image"

        /** The folder of image pages too many for one batch (`report-images`). zh-CN: 页数多于一批时存放图片的文件夹 (`report-images`). */
        const val IMAGES_FOLDER_OPERATION = "images"

        /**
         * Pixels per dp of the file manager's images and of the toolbox and viewer defaults (D378): the script default 1
         * draws 11 sp text 11 pixels high, too small to read on a phone.
         * zh-CN: 文件管理器图片以及工具箱与查看器默认的每 dp 像素数 (D378): 脚本默认值 1 把 11 sp 的文字画成 11 像素高, 在手机上难以辨认.
         */
        const val DEFAULT_IMAGE_SCALE = SheetImages.DEFAULT_SCALE

        /** The English warning of a render drawn smaller than asked (D377). zh-CN: 渲染比要求的比例小时的英文警告 (D377). */
        fun scaledDownWarning(asked: Double, used: Double): String = SheetImages.scaledDownWarning(asked, used)

        /** The code that starts [scaledDownWarning], in the style of the engine warnings. zh-CN: [scaledDownWarning] 开头的代码, 与引擎警告同一风格. */
        const val SCALED_DOWN = SheetImages.SCALED_DOWN

        /** The suffix of a recoded file: the encoding name in lower case (`data-gb18030.csv`). zh-CN: 转码文件的后缀: 小写的编码名 (`data-gb18030.csv`). */
        fun recodeOperation(encoding: String): String = encoding.lowercase(java.util.Locale.ROOT)

        internal fun warningsOf(result: Map<*, *>): List<String> = (result["warnings"] as? List<*>).orEmpty().mapNotNull { it?.toString() }

    }

}

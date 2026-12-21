package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.os.Bundle
import android.os.IBinder
import android.os.ParcelFileDescriptor
import android.os.RemoteException
import android.system.ErrnoException
import android.system.Os
import android.system.OsConstants
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.ThreeTallySheetContract
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.OoxmlCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvRecode
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.DelimiterSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill.FillRun
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.formula.Recalc
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.FormatSniffer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.JsonDocuments
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.ProgressThrottle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Converter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Deduper
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Merger
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.RowProgress
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.SheetRenderer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxBundles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxOps
import java.io.BufferedOutputStream
import java.io.File
import java.io.FileDescriptor
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream

/**
 * The `run` operations: `recalc` (roadmap P2.4), `sniff`, `csvRecode` (P2.6), `encrypt`, `decrypt` (P2.7), `convert`, `merge`
 * and `dedupe` (P2.8, entry points [Converter], [Merger], [Deduper]), `fill` (P9.4, [FillRun]), `planRenderImage` and `renderImage`
 * (P10.2 / P10.3, [SheetRenderer]). The request is checked up front (op, input and output
 * count, callback, the options of the P2.8 tools; a refusal throws and returns no id); the descriptors are duplicated
 * before the id is returned, the work runs on the worker pool, reports progress (the P2.8 tools by rows) and ends with
 * `onComplete { result }` (`dedupe` adds `removed`, `planRenderImage` answers `renderPlan` and `planId` instead) or
 * `onError`. A failed or cancelled operation with outputs truncates them to 0 bytes. Inputs are read with `pread` from offset 0 when they are seekable, so the host's offset does not move;
 * the tools copy them to temporary files first, as workbooks are read with random access.
 * zh-CN: `run` 操作: `recalc` (路线图 P2.4), `sniff`, `csvRecode` (P2.6), `encrypt`, `decrypt` (P2.7), `convert`, `merge` 与 `dedupe` (P2.8, 入口为
 * [Converter], [Merger], [Deduper]), `fill` (P9.4, [FillRun]), `planRenderImage` 与 `renderImage` (P10.2 / P10.3, [SheetRenderer]). 请求预先检查 (op, 输入与输出个数, 回调, P2.8 工具的选项; 拒绝时抛出, 不返回 id); 返回 id 之前复制描述符,
 * 工作在工作池中运行, 报告进度 (P2.8 工具按行), 以 `onComplete { result }` (`dedupe` 另带 `removed`, `planRenderImage` 改为应答 `renderPlan` 与
 * `planId`) 或 `onError` 结束. 带输出的操作失败或被取消时把各输出截断为 0 字节. 可定位的输入用 `pread` 从偏移 0 读取, 宿主的偏移不移动; 工具先把输入复制到临时文件, 因为工作簿需要随机访问.
 */
internal class RunOps(private val engine: TallyEngine) {

    /** The operations `run` implements. zh-CN: `run` 已实现的操作. */
    val implemented: Set<String> = setOf(
        XlsxOps.SNIFF,
        XlsxOps.CSV_RECODE,
        XlsxOps.ENCRYPT,
        XlsxOps.DECRYPT,
        XlsxOps.RECALC,
        XlsxOps.CONVERT,
        XlsxOps.MERGE,
        XlsxOps.DEDUPE,
        XlsxOps.FILL,
        XlsxOps.PLAN_RENDER_IMAGE,
        XlsxOps.RENDER_IMAGE,
    )

    fun start(
        token: String,
        request: Bundle?,
        inputs: Array<out ParcelFileDescriptor?>?,
        outputs: Array<out ParcelFileDescriptor?>?,
        callback: IXlsxProgressCallback?,
    ): Long {
        val duplicates = ArrayList<ParcelFileDescriptor>()
        try {
            XlsxBundles.checkRequestSize(measured(request))
            val options = XlsxBundles.options(request)
            val version = options.contractVersion()
            val op = options.string(XlsxContract.KEY_OP) ?: throw XlsxFailure.invalid("${XlsxContract.KEY_OP} is missing")
            if (op !in XlsxOps.RUN) throw XlsxFailure.invalid("$op is not a run operation")
            if (op !in implemented) throw XlsxFailure.unsupported("${ThreeTallySheetContract.NOT_IMPLEMENTED}: $op")
            val sources = inputs.orEmpty()
            val targets = outputs.orEmpty()
            val fill = if (op == XlsxOps.FILL) FillRun.Request.of(options) else null
            val render = if (op == XlsxOps.PLAN_RENDER_IMAGE || op == XlsxOps.RENDER_IMAGE) RenderOptions.of(options, XlsxBundles.values(request)) else null
            val (inputCount, outputCount) = when (op) {
                XlsxOps.SNIFF -> 1 to 0
                XlsxOps.FILL -> fill!!.inputs to 1
                XlsxOps.MERGE -> {
                    if (sources.size < 2 || sources.size > XlsxContract.MAX_MERGE_INPUTS) {
                        throw XlsxFailure.invalid("$op takes 2 to ${XlsxContract.MAX_MERGE_INPUTS} inputs, got ${sources.size}")
                    }
                    sources.size to 1
                }
                XlsxOps.PLAN_RENDER_IMAGE -> 1 to 0
                XlsxOps.RENDER_IMAGE -> {
                    // Without planId one image, else one output per page of the plan, checked again once the plan is known.
                    // zh-CN: 不带 planId 时为一张图片, 否则每页一个输出, 得到计划后再次检查.
                    val most = if (render!!.planId == null) 1 else XlsxContract.MAX_RENDER_PAGES
                    if (targets.isEmpty() || targets.size > most) throw XlsxFailure.invalid("$op takes 1 to $most output(s), got ${targets.size}")
                    1 to targets.size
                }
                else -> 1 to 1
            }
            if (sources.size != inputCount || sources.any { it == null }) throw XlsxFailure.invalid("$op takes $inputCount input(s), got ${sources.size}")
            if (targets.size != outputCount || targets.any { it == null }) throw XlsxFailure.invalid("$op takes $outputCount output(s), got ${targets.size}")
            callback ?: throw XlsxFailure.invalid("$op needs a progress callback")
            check(op, options, inputCount)
            sources.forEach { duplicates += it!!.dup() }
            targets.forEach { duplicates += it!!.dup() }
            val started = engine.ops.start(token)
            val task = Task(started, op, options, version, duplicates.toList(), inputCount, callback, fill, render)
            try {
                task.link()
                engine.pool.submit(task::run)
            } catch (e: Throwable) {
                engine.ops.finish(started)
                throw e
            }
            duplicates.clear()
            return started.id
        } catch (e: Throwable) {
            throw Answers.rethrow(e)
        } finally {
            duplicates.forEach { runCatching { it.close() } }
            inputs?.forEach { runCatching { it?.close() } }
            outputs?.forEach { runCatching { it?.close() } }
        }
    }

    /**
     * The request measured against `MAX_OPTIONS_BYTES`: a `fill` leaves out its inline `data`, which [FillRun.Request.of]
     * holds to `MAX_DOCUMENT_BYTES` on its own (D253).
     * zh-CN: 按 `MAX_OPTIONS_BYTES` 检查的请求: `fill` 不计随请求的 `data`, 它由 [FillRun.Request.of] 按 `MAX_DOCUMENT_BYTES` 单独检查 (D253).
     */
    private fun measured(request: Bundle?): Bundle? {
        if (request?.getString(XlsxContract.KEY_OP) != XlsxOps.FILL || !request.containsKey(XlsxContract.KEY_DATA)) return request
        return Bundle(request).apply { remove(XlsxContract.KEY_DATA) }
    }

    /** The options of the P2.8 tools, checked before an id is returned. zh-CN: P2.8 工具的选项, 在返回 id 之前检查. */
    private fun check(op: String, options: XlsxOptions, inputs: Int) {
        val displayName = options.stringArray(XlsxContract.KEY_DISPLAY_NAMES)?.firstOrNull()
        when (op) {
            XlsxOps.CONVERT -> Converter.Request.of(options, displayName)
            XlsxOps.MERGE -> {
                Merger.Request.of(options, inputs)
                Merger.Request.passwords(options, inputs)
            }
            XlsxOps.DEDUPE -> Deduper.Request.of(options, displayName)
        }
    }

    private inner class Task(
        private val op: Op,
        private val name: String,
        private val options: XlsxOptions,
        private val version: Int,
        /** Inputs first, then outputs. zh-CN: 先输入, 后输出. */
        private val descriptors: List<ParcelFileDescriptor>,
        private val inputCount: Int,
        private val callback: IXlsxProgressCallback,
        /** The checked request of a `fill`. zh-CN: `fill` 经检查的请求. */
        private val fillRequest: FillRun.Request? = null,
        /** The checked options of `planRenderImage` / `renderImage`. zh-CN: `planRenderImage` / `renderImage` 经检查的选项. */
        private val renderOptions: RenderOptions? = null,
    ) : IBinder.DeathRecipient {

        private val throttle = ProgressThrottle()

        /** Rows a `dedupe` removed, -1 for the other operations. zh-CN: `dedupe` 删除的行数, 其他操作为 -1. */
        private var removed = -1

        /** `renderPlan` and `planId` of a `planRenderImage`. zh-CN: `planRenderImage` 的 `renderPlan` 与 `planId`. */
        private var planned: Pair<String, String>? = null

        fun link() = callback.asBinder().linkToDeath(this, 0)

        override fun binderDied() {
            engine.ops.cancel(op.id, op.token)
        }

        fun run() {
            try {
                op.checkCancelled()
                val result = when (name) {
                    XlsxOps.SNIFF -> sniff()
                    XlsxOps.ENCRYPT -> crypt(encrypt = true)
                    XlsxOps.DECRYPT -> crypt(encrypt = false)
                    XlsxOps.RECALC -> recalc()
                    XlsxOps.CONVERT, XlsxOps.MERGE, XlsxOps.DEDUPE -> tool()
                    XlsxOps.FILL -> fill()
                    XlsxOps.PLAN_RENDER_IMAGE -> planRender()
                    XlsxOps.RENDER_IMAGE -> render()
                    else -> recode()
                }
                op.checkCancelled()
                callback.onComplete(
                    op.id,
                    Answers.success(version).apply {
                        if (result != null) putString(XlsxContract.KEY_RESULT, result)
                        if (removed >= 0) putInt(XlsxContract.KEY_REMOVED, removed)
                        planned?.let { (plan, id) ->
                            putString(XlsxContract.KEY_RENDER_PLAN, plan)
                            putString(XlsxContract.KEY_PLAN_ID, id)
                        }
                    },
                )
            } catch (e: Throwable) {
                for (i in inputCount until descriptors.size) runCatching { Os.ftruncate(descriptors[i].fileDescriptor, 0) }
                if (e !is RemoteException) {
                    val error = if (op.cancelled) XlsxFailure.cancelled("operation ${op.id} was cancelled") else e
                    runCatching { callback.onError(op.id, Answers.failure(version, error)) }
                }
            } finally {
                descriptors.forEach { runCatching { it.close() } }
                engine.ops.finish(op)
                runCatching { callback.asBinder().unlinkToDeath(this, 0) }
            }
        }

        private fun displayName(index: Int): String? = options.stringArray(XlsxContract.KEY_DISPLAY_NAMES)?.getOrNull(index)

        private fun sniff(): String {
            val sample = CsvText.sample(PositionalInputStream(descriptors[0].fileDescriptor))
            val sniffed = FormatSniffer.sniffHead(sample.bytes, sample.length, null, displayName(0))
            val format = sniffed.format
            if (format == XlsxContract.FORMAT_CSV || format == XlsxContract.FORMAT_TSV) {
                val dialect = CsvText.dialect(sample, format, null, null)
                val sniffedFormat = if (dialect.delimiter == DelimiterSniffer.TAB) XlsxContract.FORMAT_TSV else format
                return JsonDocuments.document(dialect.document(sniffedFormat))
            }
            return JsonDocuments.document(
                linkedMapOf("format" to format, "encoding" to null, "delimiter" to null, "hasBom" to false, "confidence" to 1.0),
            )
        }

        /**
         * `encrypt` / `decrypt` (roadmap P2.7): the input is copied to a temporary file first, as both the OLE2 container
         * and the zip package are read with random access.
         * zh-CN: `encrypt` / `decrypt` (路线图 P2.7): 先把输入复制到临时文件, 因为 OLE2 容器与 zip 包都需要随机访问.
         */
        private fun crypt(encrypt: Boolean): String {
            val tempDir = engine.registry.tempDirectory(op.token)
            val source = File.createTempFile("src-", ".bin", tempDir)
            try {
                FileOutputStream(source).use { OoxmlCrypto.copy(PositionalInputStream(descriptors[0].fileDescriptor), it, op) }
                val output = BufferedOutputStream(FileOutputStream(descriptors[1].fileDescriptor), 64 * 1024)
                val password = options.string(XlsxContract.KEY_PASSWORD)
                val outcome = if (encrypt) {
                    CryptoOps.encrypt(source, displayName(0), password, output, tempDir, op)
                } else {
                    CryptoOps.decrypt(source, displayName(0), password, output, tempDir, op)
                }
                output.flush()
                val size = runCatching { Os.fstat(descriptors[1].fileDescriptor).st_size }.getOrDefault(0L)
                return JsonDocuments.document(outcome.document(size))
            } finally {
                source.delete()
            }
        }

        /**
         * `recalc` (roadmap P2.4, D57): like [crypt], the input is copied to a temporary file first, which [Recalc] opens
         * in full; the output is the recalculated workbook in its own format.
         * zh-CN: `recalc` (路线图 P2.4, D57): 与 [crypt] 一样先把输入复制到临时文件, 由 [Recalc] 完整打开; 输出是以自身格式写出的重算后的工作簿.
         */
        private fun recalc(): String {
            val tempDir = engine.registry.tempDirectory(op.token)
            val source = File.createTempFile("src-", ".bin", tempDir)
            try {
                FileOutputStream(source).use { OoxmlCrypto.copy(PositionalInputStream(descriptors[0].fileDescriptor), it, op) }
                val output = BufferedOutputStream(FileOutputStream(descriptors[1].fileDescriptor), 64 * 1024)
                val result = Recalc.run(source, displayName(0), options.string(XlsxContract.KEY_PASSWORD), output, tempDir, op)
                output.flush()
                return JsonDocuments.document(result)
            } finally {
                source.delete()
            }
        }

        /**
         * `convert`, `merge` and `dedupe` (roadmap P2.8): the inputs are copied to temporary files, the tool writes the
         * output and answers its result document.
         * zh-CN: `convert`, `merge` 与 `dedupe` (路线图 P2.8): 把输入复制到临时文件, 由工具写出输出并返回其结果文档.
         */
        private fun tool(): String {
            val tempDir = engine.registry.tempDirectory(op.token)
            val sources = ArrayList<File>()
            try {
                for (i in 0 until inputCount) {
                    val source = File.createTempFile("src-", ".bin", tempDir)
                    sources += source
                    FileOutputStream(source).use { OoxmlCrypto.copy(PositionalInputStream(descriptors[i].fileDescriptor), it, op) }
                }
                val output: OutputStream = BufferedOutputStream(FileOutputStream(descriptors[inputCount].fileDescriptor), 64 * 1024)
                val progress = rowProgress()
                val result = when (name) {
                    XlsxOps.CONVERT -> Converter.run(sources[0], Converter.Request.of(options, displayName(0)), output, tempDir, op, progress)
                    XlsxOps.MERGE -> {
                        val passwords = Merger.Request.passwords(options, inputCount)
                        val inputs = sources.mapIndexed { i, file -> Merger.Input(file, displayName(i), passwords[i]) }
                        Merger.run(inputs, Merger.Request.of(options, inputCount), output, tempDir, op, progress)
                    }
                    else -> {
                        val outcome = Deduper.run(sources[0], Deduper.Request.of(options, displayName(0)), output, tempDir, op, progress)
                        removed = outcome.removed
                        outcome.result
                    }
                }
                output.flush()
                return JsonDocuments.document(result)
            } finally {
                sources.forEach { it.delete() }
            }
        }

        /**
         * `fill` (roadmap P9.4, D253, D260): the template is copied to a temporary file like for [recalc]; the data input
         * (without inline data) and the images are read where they are, from offset 0. The progress counts the sheets.
         * zh-CN: `fill` (路线图 P9.4, D253, D260): 与 [recalc] 一样先把模板复制到临时文件; 数据输入 (请求不带数据时) 与图片在原处从偏移 0
         * 读取. 进度按工作表计.
         */
        private fun fill(): String {
            val request = fillRequest!!
            val tempDir = engine.registry.tempDirectory(op.token)
            val source = File.createTempFile("src-", ".bin", tempDir)
            try {
                FileOutputStream(source).use { OoxmlCrypto.copy(PositionalInputStream(descriptors[0].fileDescriptor), it, op) }
                val output = BufferedOutputStream(FileOutputStream(descriptors[inputCount].fileDescriptor), 64 * 1024)
                val result = FillRun.run(
                    source,
                    displayName(0),
                    request,
                    data = { PositionalInputStream(descriptors[request.dataInput].fileDescriptor) },
                    image = { k -> PositionalInputStream(descriptors[request.firstImageInput + k].fileDescriptor) },
                    out = output,
                    tempDir = tempDir,
                    op = op,
                ) { done, total -> if (throttle.ready() || done == total) progress(done, total) }
                output.flush()
                return JsonDocuments.document(result)
            } finally {
                source.delete()
            }
        }

        /**
         * `planRenderImage` (roadmap P10.3, D345): lays the source out and answers the pages (`renderPlan`) and their digest
         * (`planId`) instead of `result`.
         * zh-CN: `planRenderImage` (路线图 P10.3, D345): 为来源排版, 以页清单 (`renderPlan`) 及其摘要 (`planId`) 代替 `result` 应答.
         */
        private fun planRender(): String? {
            val render = renderOptions!!
            withRenderSource { source ->
                val renderer = SheetRenderer(op)
                val document = JsonDocuments.list(renderer.plan(renderer.layout(source, options, render), render).document())
                planned = document to render.digest(document)
            }
            return null
        }

        /**
         * `renderImage` (roadmap P10.2 / P10.3): plans again, checks `planId` against the digest of the new plan (the input
         * changed in between when it differs) and the outputs against its pages, then draws the pages in order.
         * zh-CN: `renderImage` (路线图 P10.2 / P10.3): 重新规划, 用新计划的摘要核对 `planId` (不同即说明输入在两步之间改变了), 用其页数核对输出个数,
         * 然后按顺序绘制各页.
         */
        private fun render(): String {
            val render = renderOptions!!
            return withRenderSource { source ->
                val renderer = SheetRenderer(op)
                val layout = renderer.layout(source, options, render)
                val plan = renderer.plan(layout, render)
                val id = render.planId
                val outputs = descriptors.subList(inputCount, descriptors.size)
                if (id != null) {
                    if (render.digest(JsonDocuments.list(plan.document())) != id) {
                        throw XlsxFailure.invalid("the render plan $id does not match the input or the layout options any more; call planRenderImage again")
                    }
                    if (outputs.size != plan.pages.size) throw XlsxFailure.invalid("the render plan has ${plan.pages.size} pages, got ${outputs.size} outputs")
                } else if (plan.pages.size != 1) {
                    throw XlsxFailure.invalid("the render has ${plan.pages.size} pages; call planRenderImage and pass one output per page with its ${XlsxContract.KEY_PLAN_ID}")
                }
                outputs.forEach { output ->
                    runCatching {
                        Os.ftruncate(output.fileDescriptor, 0)
                        Os.lseek(output.fileDescriptor, 0, OsConstants.SEEK_SET)
                    }
                }
                val streams = outputs.map { BufferedOutputStream(FileOutputStream(it.fileDescriptor), 64 * 1024) }
                val result = renderer.render(layout, render, plan, streams, rowProgress())
                streams.forEach { it.flush() }
                JsonDocuments.document(result)
            }
        }

        /**
         * The source of a render: the rows document read where it is, or the workbook copied to a temporary file first
         * (it is read with random access).
         * zh-CN: 渲染的来源: 行文档在原处读取, 工作簿则先复制到临时文件 (需要随机访问).
         */
        private fun <T> withRenderSource(block: (RenderSource) -> T): T {
            if (renderOptions!!.sourceKind == XlsxContract.SOURCE_ROWS) {
                return RenderSource.rows(PositionalInputStream(descriptors[0].fileDescriptor), options).use(block)
            }
            val source = File.createTempFile("src-", ".bin", engine.registry.tempDirectory(op.token))
            try {
                FileOutputStream(source).use { OoxmlCrypto.copy(PositionalInputStream(descriptors[0].fileDescriptor), it, op) }
                return RenderSource.file(source, options, displayName(0), op).use(block)
            } finally {
                source.delete()
            }
        }

        /** Progress by rows, turned into a percentage once the total is known. zh-CN: 按行的进度, 得知总数后换算为百分比. */
        private fun rowProgress(): RowProgress = object : RowProgress {

            private var total = -1L

            private var shown = 0L

            override fun total(rows: Long) {
                total = rows
            }

            override fun rows(done: Long) {
                // A merge that falls back to a value copy counts again from 0; the progress does not go back.
                // zh-CN: 回落为按值复制的合并会从 0 重新计数; 进度不回退.
                if (done < shown) return
                shown = done
                if (throttle.ready()) progress(done, total)
            }

        }

        private fun recode(): String {
            val source = descriptors[0]
            val target = descriptors[1]
            val total = runCatching { Os.fstat(source.fileDescriptor).st_size }.getOrDefault(-1L).takeIf { it > 0 } ?: -1L
            val output = BufferedOutputStream(FileOutputStream(target.fileDescriptor), 64 * 1024)
            val result = CsvRecode.run(
                PositionalInputStream(source.fileDescriptor),
                output,
                CsvRecode.Request(
                    format = options.format(XlsxContract.KEY_SOURCE_FORMAT) ?: options.format(),
                    sourceEncoding = options.string(XlsxContract.KEY_SOURCE_ENCODING),
                    encoding = options.string(XlsxContract.KEY_ENCODING),
                    delimiter = options.string(XlsxContract.KEY_DELIMITER),
                    bom = options.boolean(XlsxContract.KEY_BOM, true),
                ),
                op,
            ) { done ->
                if (throttle.ready()) progress(done, total)
            }
            output.flush()
            val size = runCatching { Os.fstat(target.fileDescriptor).st_size }.getOrDefault(0L)
            val warnings = ArrayList<String>()
            if (result.replaced > 0) warnings += "${result.replaced} characters cannot be written in ${result.encoding} and were replaced"
            if (result.openQuotes > 0) warnings += "${result.openQuotes} quoted fields were not closed before the end of their record or file"
            val format = if (result.delimiter == DelimiterSniffer.TAB) XlsxContract.FORMAT_TSV else XlsxContract.FORMAT_CSV
            return JsonDocuments.document(
                linkedMapOf(
                    "format" to format,
                    "sheets" to listOf(linkedMapOf("name" to CsvBook.sheetName(displayName(1) ?: displayName(0)), "rows" to result.records, "cols" to result.columns)),
                    "sizeBytes" to size,
                    "warnings" to warnings,
                ),
            )
        }

        private fun progress(done: Long, total: Long) {
            val percent = if (total > 0) (done * 100 / total).toInt().coerceIn(0, 100) else -1
            val bundle = Answers.success(version).apply {
                putInt(XlsxContract.KEY_PERCENT, percent)
                putString(XlsxContract.KEY_STAGE, name)
                putLong(XlsxContract.KEY_CURRENT, done)
                putLong(XlsxContract.KEY_TOTAL, total)
            }
            try {
                callback.onProgress(op.id, bundle)
            } catch (_: RemoteException) {
                engine.ops.cancel(op.id, op.token)
            }
        }

    }

    /**
     * Reads a descriptor from offset 0 with `pread`, so the shared file offset stays; a pipe (`ESPIPE`) is read in order.
     * zh-CN: 用 `pread` 从偏移 0 读取描述符, 共享的文件偏移保持不变; 管道 (`ESPIPE`) 按顺序读取.
     */
    private class PositionalInputStream(private val fd: FileDescriptor) : InputStream() {

        private var position = 0L

        private var sequential = false

        override fun read(): Int {
            val one = ByteArray(1)
            return if (read(one, 0, 1) <= 0) -1 else one[0].toInt() and 0xFF
        }

        override fun read(b: ByteArray, off: Int, len: Int): Int {
            if (len == 0) return 0
            val count = try {
                if (sequential) Os.read(fd, b, off, len) else Os.pread(fd, b, off, len, position)
            } catch (e: ErrnoException) {
                if (!sequential && e.errno == OsConstants.ESPIPE) {
                    sequential = true
                    return read(b, off, len)
                }
                throw IOException("reading the input failed: ${e.message}", e)
            }
            if (count <= 0) return -1
            position += count
            return count
        }

    }

}

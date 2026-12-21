package io.github.supermonster003.autojs6.plugin.three.tally.sheet.service

import android.os.Bundle
import android.os.IBinder
import android.os.ParcelFileDescriptor
import android.os.RemoteException
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartCaches
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.chart.ChartOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.CryptoWriter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.formula.Evaluator
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.Book
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CellQueries
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.JsonDocuments
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.PoiBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.ReadRequest
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RowPacker
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RowPages
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.RowReading
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.ShapedRows
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.rules.Rules
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Handle
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Images
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.SheetProps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.tools.Splitter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.RowColumnOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.SheetOps
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderPlan
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.RenderSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.render.SheetRenderer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxBundles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import org.autojs.plugin.xlsx.api.IXlsxProgressCallback
import org.autojs.plugin.xlsx.api.IXlsxRowCallback
import org.autojs.plugin.xlsx.api.IXlsxWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxOps
import java.io.Closeable
import java.io.File
import java.util.ArrayDeque
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

/**
 * One open workbook (roadmap P2.1 / P2.2): the Binder handle the host holds, backed by a [Book] read from the plugin's
 * private copy [file] of the host's descriptor. Calls are serialized on the workbook; reads answer row chunks through
 * [ChunkDelivery]; `streamRows` runs on the worker pool and keeps at most `ROW_STREAM_WINDOW` chunks unacknowledged.
 * Writes, rules included, go through a [BookEditor] made on the first write (roadmap P2.3 / P2.5; `READ_ONLY` for a workbook opened in mode
 * `stream`); `save` runs on the worker pool as a [SaveTask], `split` as a [SplitTask] after `planSplit` (roadmap P2.8,
 * entry point [Splitter]), `renderImage` as a [SplitTask] too (P10.2 / P10.3, entry point [SheetRenderer]). [close]
 * cancels the operations of the handle, closes the book and deletes the copy; it never throws for its owner.
 * zh-CN: 一个打开的工作簿 (路线图 P2.1 / P2.2): 宿主持有的 Binder 句柄, 由从宿主描述符复制得到的插件私有副本 [file] 读出的 [Book] 支撑.
 * 调用在工作簿上串行; 读取经 [ChunkDelivery] 应答行块; `streamRows` 在工作池中运行, 未确认的行块至多 `ROW_STREAM_WINDOW` 个. 写入 (含规则) 经第一次
 * 写入时生成的 [BookEditor] 执行 (路线图 P2.3 / P2.5;以 `stream` 模式打开的工作簿返回 `READ_ONLY`); `save` 作为 [SaveTask] 在工作池中运行,
 * `split` 在 `planSplit` 之后作为 [SplitTask] 运行 (路线图 P2.8, 入口为 [Splitter]), `renderImage` 同样作为 [SplitTask] 运行 (P10.2 / P10.3,
 * 入口为 [SheetRenderer]). [close] 取消句柄的操作, 关闭工作簿并删除副本; 对其所有者从不抛出异常.
 */
internal class WorkbookBinder(
    private val engine: TallyEngine,
    private val token: String,
    private val guard: CallerGuard,
    private var book: Book,
    /** The private copy [book] was read from; null for a workbook made by `create`. zh-CN: [book] 读自的私有副本; `create` 生成的工作簿为 null. */
    private val file: File?,
    private val version: Int,
    /** The writing side, made by the first write (or by `create`). zh-CN: 写入一侧, 由第一次写入 (或 `create`) 生成. */
    private var editor: BookEditor? = null,
    /**
     * The name the host gave the workbook (`displayName` of `open`), the `{name}` of split outputs; null for `create`.
     * zh-CN: 宿主给工作簿的名称 (`open` 的 `displayName`), 即拆分输出的 `{name}`; `create` 为 null.
     */
    private val displayName: String? = null,
) : IXlsxWorkbook.Stub(), Handle {

    private val lock = Any()

    @Volatile
    private var closed = false

    private val pages = RowPages()

    /** Shared memory regions answered lately, closed oldest first. zh-CN: 最近应答的共享内存区域, 最早的先关闭. */
    private val sent = ArrayDeque<Closeable>()

    private val streams = ConcurrentHashMap<Long, RowStream>()

    /**
     * The last `planSplit`, dropped by the next write, `recalc`, `save` and [close] (roadmap D94).
     * zh-CN: 最近一次 `planSplit`, 在下一次写入, `recalc`, `save` 与 [close] 时作废 (路线图 D94).
     */
    private var plan: Splitter.Plan? = null

    /**
     * The last `planRenderImage` (roadmap P10.3): valid until the next `planRenderImage`, any write or [close], like [plan].
     * zh-CN: 最近一次 `planRenderImage` (路线图 P10.3): 与 [plan] 一样, 在下一次 `planRenderImage`, 任何写入或 [close] 之前有效.
     */
    private var renderPlan: RenderPlanned? = null

    /** A workbook render plan: its id, the layout keys it was made with and its pages. zh-CN: 工作簿渲染计划: id, 生成时的布局键与各页. */
    private class RenderPlanned(val id: String, val layout: String, val plan: RenderPlan)

    override val busy: Boolean get() = engine.ops.isRunning(this)

    override fun getInfo(): Bundle = respond(versionOnly()) { _, answer ->
        answer.putString(XlsxContract.KEY_INFO, JsonDocuments.document(book.info()))
    }

    override fun getSheetInfo(request: Bundle?): Bundle = respond(request) { options, answer ->
        answer.putString(XlsxContract.KEY_SHEET_INFO, JsonDocuments.document(book.sheetInfo(book.resolve(options.sheet()))))
    }

    override fun readRows(request: Bundle?, fallbackOutput: ParcelFileDescriptor?): Bundle = try {
        respond(request) { options, answer ->
            val read = ReadRequest.of(options, book.limits)
            val page = pages.read(book, read)
            ChunkDelivery.intoAnswer(page.chunk, answer, options.boolean(XlsxContract.KEY_SHARED_MEMORY, false), fallbackOutput)?.let(::keep)
            answer.putInt(XlsxContract.KEY_ROW_START, page.rowStart)
            answer.putBoolean(XlsxContract.KEY_HAS_MORE, page.hasMore)
            answer.putInt(XlsxContract.KEY_NEXT_ROW, page.nextRow)
        }
    } finally {
        fallbackOutput.closeQuietly()
    }

    override fun streamRows(request: Bundle?, callback: IXlsxRowCallback?): Long {
        guard.check()
        try {
            XlsxBundles.checkRequestSize(request)
            val options = XlsxBundles.options(request)
            val version = options.contractVersion()
            callback ?: throw XlsxFailure.invalid("streamRows needs a callback")
            val read: ReadRequest
            synchronized(lock) {
                checkOpen()
                read = ReadRequest.of(options, book.limits)
                book.resolve(read.sheet)
            }
            val batch = options.int(XlsxContract.KEY_BATCH, 1..XlsxContract.ROW_CHUNK_ROWS, XlsxContract.ROW_CHUNK_ROWS)
            val shared = options.boolean(XlsxContract.KEY_SHARED_MEMORY, false)
            val op = engine.ops.start(token, this)
            val stream = RowStream(op, callback, read, batch, shared, version)
            streams[op.id] = stream
            try {
                stream.link()
                engine.pool.submit(stream::run)
            } catch (e: Throwable) {
                streams.remove(op.id)
                engine.ops.finish(op)
                throw e
            }
            return op.id
        } catch (e: Throwable) {
            throw Answers.rethrow(e)
        }
    }

    override fun ackRows(opId: Long, chunkIndex: Int) {
        guard.check()
        streams[opId]?.ack(chunkIndex)
    }

    override fun getCell(request: Bundle?): Bundle = respond(request) { options, answer ->
        answer.putString(XlsxContract.KEY_VALUE, CellQueries.cell(book, options))
    }

    override fun find(request: Bundle?): Bundle = respond(request) { options, answer ->
        val found = CellQueries.find(book, options)
        answer.putString(XlsxContract.KEY_RESULTS, found.results)
        answer.putBoolean(XlsxContract.KEY_HAS_MORE, found.hasMore)
    }

    override fun writeRows(request: Bundle?, input: ParcelFileDescriptor?): Bundle = try {
        respond(request) { options, answer ->
            val writing = editor(XlsxOps.WRITE_ROWS)
            val rows = ChunkInput.rows(request, options, input)
            answer.putInt(XlsxContract.KEY_ROW_COUNT, edit { writing.writeRows(options, rows) })
        }
    } finally {
        input.closeQuietly()
    }

    override fun setCells(request: Bundle?): Bundle = respond(request) { options, answer ->
        val writing = editor(XlsxOps.SET_CELLS)
        answer.putInt(XlsxContract.KEY_ROW_COUNT, edit { writing.setCells(options) })
    }

    override fun setStyles(request: Bundle?): Bundle = respond(request) { options, answer ->
        val writing = editor(XlsxOps.SET_STYLES)
        answer.putInt(XlsxContract.KEY_STYLE_ID, edit { writing.setStyles(options) })
    }

    override fun setSheetProps(request: Bundle?): Bundle = respond(request) { options, _ ->
        val writing = editor(XlsxOps.SET_SHEET_PROPS)
        edit { SheetProps(writing).apply(options) }
    }

    override fun addImage(request: Bundle?, image: ParcelFileDescriptor?): Bundle = try {
        respond(request) { options, _ ->
            val writing = editor(XlsxOps.ADD_IMAGE)
            val source = image ?: throw XlsxFailure.invalid("addImage needs an image descriptor")
            // The finally block closes the received descriptor; the stream reads and closes a duplicate.
            // zh-CN: finally 块关闭收到的描述符; 输入流读取并关闭其副本.
            val bytes = ParcelFileDescriptor.AutoCloseInputStream(source.dup()).use { Images.read(it) }
            edit { SheetProps(writing).addImage(options, bytes) }
        }
    } finally {
        image.closeQuietly()
    }

    override fun addRule(request: Bundle?): Bundle = respond(request) { options, _ ->
        val writing = editor(XlsxOps.ADD_RULE)
        edit { Rules.add(writing, options) }
    }

    /**
     * Rules are read from the POI workbook, so a workbook opened in mode `stream` answers `UNSUPPORTED` (roadmap D85);
     * a text workbook holds none.
     * zh-CN: 规则从 POI 工作簿读取, 因此以 `stream` 模式打开的工作簿返回 `UNSUPPORTED` (路线图 D85); 文本工作簿不含规则.
     */
    override fun getRules(request: Bundle?): Bundle = respond(request) { options, answer ->
        val current = book
        val workbook = when {
            current is PoiBook -> current.workbook
            current.mode == XlsxContract.MODE_STREAM -> throw XlsxFailure.unsupported("rules are not read in mode 'stream'; open the workbook in mode 'full'")
            else -> null
        }
        answer.putString(XlsxContract.KEY_RULES, JsonDocuments.list(Rules.read(current, workbook, options)))
    }

    override fun clearRules(request: Bundle?): Bundle = respond(request) { options, answer ->
        val writing = editor(XlsxOps.CLEAR_RULES)
        answer.putInt(XlsxContract.KEY_COUNT, edit { Rules.clear(writing, options) })
    }

    override fun sheetOps(request: Bundle?): Bundle = respond(request) { options, answer ->
        val writing = editor(XlsxOps.SHEET_OPS)
        edit { SheetOps(writing).apply(options) }?.let { answer.putSheetInfo(it) }
    }

    override fun rowColumnOps(request: Bundle?): Bundle = respond(request) { options, answer ->
        val writing = editor(XlsxOps.ROW_COLUMN_OPS)
        answer.putSheetInfo(edit { RowColumnOps(writing).apply(options) })
    }

    /**
     * Evaluates every formula of the open workbook (roadmap P2.4, D57) and answers `result` `{formulas, evaluated,
     * warnings}`; `READ_ONLY` in mode `stream`.
     * zh-CN: 计算打开的工作簿中的每个公式 (路线图 P2.4, D57), 应答 `result` `{formulas, evaluated, warnings}`; `stream` 模式下为 `READ_ONLY`.
     */
    override fun recalc(request: Bundle?): Bundle = respond(request) { _, answer ->
        val writing = editor(XlsxOps.RECALC)
        answer.putString(XlsxContract.KEY_RESULT, JsonDocuments.document(edit { Evaluator.evaluate(writing).document() }))
    }

    /**
     * Plans a split (roadmap P2.8, D94) and answers the output names (`plan`) and the plan id (`planId`) that `split`
     * takes; the plan replaces the previous one.
     * zh-CN: 规划一次拆分 (路线图 P2.8, D94), 应答输出名称 (`plan`) 与 `split` 所需的计划 id (`planId`); 新计划取代之前的计划.
     */
    override fun planSplit(request: Bundle?): Bundle = respond(request) { options, answer ->
        plan = null
        val split = Splitter.Request.of(options, book.limits)
        val macros = (inMemory() as? XSSFWorkbook)?.isMacroEnabled == true
        val planned = Splitter.plan(book, displayName, split, macros)
        plan = planned
        answer.putStringArray(XlsxContract.KEY_PLAN, planned.names.toTypedArray())
        answer.putString(XlsxContract.KEY_PLAN_ID, planned.id)
    }

    /**
     * Writes the outputs of the current plan (one descriptor per name of `plan`, in order) on the worker pool; a missing
     * or replaced `planId` answers `INVALID_ARGUMENT`.
     * zh-CN: 在工作池中写出当前计划的各输出 (`plan` 的每个名称一个描述符, 按顺序); `planId` 缺失或已被取代时返回 `INVALID_ARGUMENT`.
     */
    override fun split(request: Bundle?, outputs: Array<out ParcelFileDescriptor?>?, callback: IXlsxProgressCallback?): Long {
        val duplicates = ArrayList<ParcelFileDescriptor>()
        try {
            guard.check()
            try {
                XlsxBundles.checkRequestSize(request)
                val options = XlsxBundles.options(request)
                val version = options.contractVersion()
                callback ?: throw XlsxFailure.invalid("split needs a progress callback")
                val id = options.string(XlsxContract.KEY_PLAN_ID) ?: throw XlsxFailure.invalid("split needs ${XlsxContract.KEY_PLAN_ID} from planSplit")
                val planned = synchronized(lock) {
                    checkOpen()
                    engine.registry.touch(this)
                    plan?.takeIf { it.id == id } ?: throw XlsxFailure.invalid("the split plan $id is not the current plan of this workbook; call planSplit again")
                }
                val received = outputs.orEmpty()
                if (received.size != planned.parts.size || received.any { it == null }) {
                    throw XlsxFailure.invalid("the split plan has ${planned.parts.size} outputs, got ${received.count { it != null }} descriptors")
                }
                received.forEach { duplicates += it!!.dup() }
                val task = SplitTask(engine, engine.ops.start(token, this), version, duplicates.toList(), callback) { streams, op, progress ->
                    synchronized(lock) {
                        checkOpen()
                        if (plan !== planned) throw XlsxFailure.invalid("the split plan $id was replaced before the split ran")
                        val csv = (book as? CsvBook) ?: editor?.source
                        Splitter.run(book, inMemory(), csv, planned, streams, engine.registry.tempDirectory(token), op, progress)
                    }
                }
                val started = task.start()
                duplicates.clear()
                return started
            } catch (e: Throwable) {
                throw Answers.rethrow(e)
            }
        } finally {
            duplicates.forEach { it.closeQuietly() }
            outputs?.forEach { it.closeQuietly() }
        }
    }

    override fun save(request: Bundle?, output: ParcelFileDescriptor?, callback: IXlsxProgressCallback?): Long {
        var duplicate: ParcelFileDescriptor? = null
        try {
            guard.check()
            try {
                XlsxBundles.checkRequestSize(request)
                val options = XlsxBundles.options(request)
                val version = options.contractVersion()
                output ?: throw XlsxFailure.invalid("save needs an output descriptor")
                callback ?: throw XlsxFailure.invalid("save needs a progress callback")
                val format = options.format()
                val evaluate = options.boolean(XlsxContract.KEY_EVALUATE, true)
                // Roadmap D81: the password the workbook was opened with unless the request replaces or removes it.
                // zh-CN: 路线图 D81: 沿用工作簿打开时的密码, 除非请求更换或去除.
                val password = synchronized(lock) {
                    checkOpen()
                    engine.registry.touch(this)
                    val writing = editor(XlsxOps.SAVE)
                    CryptoWriter.savePassword(options, writing.poi, format ?: writing.format)
                }
                duplicate = output.dup()
                val task = SaveTask(engine, engine.ops.start(token, this), version, duplicate, callback) { out, op, progress ->
                    synchronized(lock) {
                        checkOpen()
                        val writing = editor(XlsxOps.SAVE)
                        try {
                            Saver.save(writing, format, password, evaluate, out, engine.registry.tempDirectory(token), op, progress)
                        } finally {
                            invalidate()
                        }
                    }
                }
                val id = task.start()
                duplicate = null
                return id
            } catch (e: Throwable) {
                throw Answers.rethrow(e)
            }
        } finally {
            duplicate.closeQuietly()
            output.closeQuietly()
        }
    }

    // ---- contract version 2 (roadmap D243, D266): charts (P8) and rendering to images (P10) --------------------------
    // The methods are appended to the AIDL; the plugin declares `charts` and `renderImage`.
    // zh-CN: ---- 契约版本 2 (路线图 D243, D266): 图表 (P8) 与转图片 (P10). 这些方法追加在 AIDL 末尾; 插件声明 `charts` 与 `renderImage`.

    override fun addChart(request: Bundle?): Bundle = respond(request) { options, answer ->
        val writing = editor(XlsxOps.ADD_CHART)
        val chart = edit { ChartOps.add(writing, options) }
        answer.putInt(XlsxContract.KEY_INDEX, chart.index)
        answer.putString(XlsxContract.KEY_NAME, chart.name)
    }

    /**
     * Charts are read from the POI workbook, so a workbook opened in mode `stream` answers `UNSUPPORTED` (roadmap D258).
     * The caches of an edited workbook are first refreshed from its cells, as a save would (Q163).
     * zh-CN: 图表从 POI 工作簿读取, 因此以 `stream` 模式打开的工作簿返回 `UNSUPPORTED` (路线图 D258). 已编辑的工作簿先按单元格刷新缓存,
     * 与保存时相同 (Q163).
     */
    override fun getCharts(request: Bundle?): Bundle = respond(request) { options, answer ->
        editor?.takeIf { it.materialized }?.let { ChartCaches.refreshIfStale(it) }
        answer.putString(XlsxContract.KEY_CHARTS, JsonDocuments.list(ChartOps.read(book, inMemory(), options)))
    }

    override fun removeChart(request: Bundle?): Bundle = respond(request) { options, _ ->
        val writing = editor(XlsxOps.REMOVE_CHART)
        edit { ChartOps.remove(writing, options) }
    }

    override fun updateChart(request: Bundle?): Bundle = respond(request) { options, answer ->
        val writing = editor(XlsxOps.UPDATE_CHART)
        val chart = edit { ChartOps.update(writing, options) }
        answer.putInt(XlsxContract.KEY_INDEX, chart.index)
        answer.putString(XlsxContract.KEY_NAME, chart.name)
    }

    /**
     * Plans a render of the current in-memory state (roadmap P10.3, D252) and answers the pages (`renderPlan`) and the
     * plan id (`planId`) that `renderImage` takes; the plan replaces the previous one. A render beyond the ceilings
     * answers `LIMIT_EXCEEDED` with `maxScale`.
     * zh-CN: 为当前内存状态规划一次渲染 (路线图 P10.3, D252), 应答各页 (`renderPlan`) 与 `renderImage` 所需的计划 id (`planId`); 新计划取代之前的计划.
     * 超出上限时返回带 `maxScale` 的 `LIMIT_EXCEEDED`.
     */
    override fun planRenderImage(request: Bundle?): Bundle = respond(request) { options, answer ->
        renderPlan = null
        val render = RenderOptions.of(options, XlsxBundles.values(request))
        val renderer = SheetRenderer(null)
        val plan = RenderSource.book(book, options).use { renderer.plan(renderer.layout(it, options, render), render) }
        val planned = RenderPlanned(UUID.randomUUID().toString(), render.layout, plan)
        renderPlan = planned
        answer.putString(XlsxContract.KEY_RENDER_PLAN, JsonDocuments.list(plan.document()))
        answer.putString(XlsxContract.KEY_PLAN_ID, planned.id)
    }

    /**
     * Draws the current in-memory state, unsaved changes included (roadmap P10.2 / P10.3), on the worker pool like
     * [split]: without `planId` into one output (a render of more than one page needs a plan), else one output per page
     * of the current plan, whose layout keys the request must repeat; a missing, replaced or mismatched plan answers
     * `INVALID_ARGUMENT`.
     * zh-CN: 与 [split] 一样在工作池中绘制当前内存状态 (含未保存的修改, 路线图 P10.2 / P10.3): 不带 `planId` 时写入一个输出 (多于一页的渲染需要计划),
     * 否则当前计划的每页一个输出, 请求须重复该计划的布局键; 计划缺失, 已被取代或不一致时返回 `INVALID_ARGUMENT`.
     */
    override fun renderImage(request: Bundle?, outputs: Array<out ParcelFileDescriptor?>?, callback: IXlsxProgressCallback?): Long {
        val duplicates = ArrayList<ParcelFileDescriptor>()
        try {
            guard.check()
            try {
                XlsxBundles.checkRequestSize(request)
                val options = XlsxBundles.options(request)
                val version = options.contractVersion()
                callback ?: throw XlsxFailure.invalid("renderImage needs a progress callback")
                val render = RenderOptions.of(options, XlsxBundles.values(request))
                val id = render.planId
                val planned = synchronized(lock) {
                    checkOpen()
                    engine.registry.touch(this)
                    if (id == null) {
                        null
                    } else {
                        renderPlan?.takeIf { it.id == id }
                            ?: throw XlsxFailure.invalid("the render plan $id is not the current plan of this workbook; call planRenderImage again")
                    }
                }
                if (planned != null && planned.layout != render.layout) {
                    throw XlsxFailure.invalid("renderImage with ${XlsxContract.KEY_PLAN_ID} $id must carry the layout options of its planRenderImage")
                }
                val expected = planned?.plan?.pages?.size ?: 1
                val received = outputs.orEmpty()
                if (received.size != expected || received.any { it == null }) {
                    throw XlsxFailure.invalid("renderImage takes $expected output(s) here, got ${received.count { it != null }} descriptors")
                }
                received.forEach { duplicates += it!!.dup() }
                val task = SplitTask(engine, engine.ops.start(token, this), version, duplicates.toList(), callback, XlsxOps.RENDER_IMAGE) { streams, op, progress ->
                    synchronized(lock) {
                        checkOpen()
                        if (planned != null && renderPlan !== planned) throw XlsxFailure.invalid("the render plan $id was replaced before the render ran")
                        RenderSource.book(book, options).use { source ->
                            val renderer = SheetRenderer(op)
                            val layout = renderer.layout(source, options, render)
                            val plan = planned?.plan ?: renderer.plan(layout, render).also {
                                if (it.pages.size != 1) {
                                    throw XlsxFailure.invalid("the render has ${it.pages.size} pages; call planRenderImage and pass one output per page with its ${XlsxContract.KEY_PLAN_ID}")
                                }
                            }
                            renderer.render(layout, render, plan, streams, progress)
                        }
                    }
                }
                val started = task.start()
                duplicates.clear()
                return started
            } catch (e: Throwable) {
                throw Answers.rethrow(e)
            }
        } finally {
            duplicates.forEach { it.closeQuietly() }
            outputs?.forEach { it.closeQuietly() }
        }
    }

    override fun close() {
        guard.check()
        closeHandle()
    }

    override fun closeHandle() {
        engine.ops.cancelOwnedBy(this)
        synchronized(lock) {
            if (closed) return
            closed = true
            plan = null
            renderPlan = null
            runCatching { pages.close() }
            releaseSent(0)
            val writing = editor
            if (writing == null) {
                runCatching { book.close() }
            } else {
                // The editor owns the workbook; a csv overlay also closes the file it reads.
                // zh-CN: 编辑器持有工作簿; csv 叠加层还要关闭它读取的文件.
                runCatching { writing.close() }
                writing.source?.let { runCatching { it.close() } }
            }
        }
        file?.delete()
        engine.registry.unregister(this)
    }

    private fun versionOnly(): Bundle = Bundle().apply { putInt(XlsxContract.KEY_CONTRACT_VERSION, version) }

    private inline fun respond(request: Bundle?, crossinline block: (XlsxOptions, Bundle) -> Unit): Bundle {
        guard.check()
        return Answers.answer(request) { options, answer ->
            synchronized(lock) {
                checkOpen()
                engine.registry.touch(this)
                block(options, answer)
            }
        }
    }

    /**
     * The editor of the workbook, made on first use; the reading calls then read its view (roadmap D56).
     * zh-CN: 工作簿的编辑器, 首次使用时生成; 此后读取调用读取其视图 (路线图 D56).
     */
    private fun editor(op: String): BookEditor = editor ?: run {
        if (book.mode == XlsxContract.MODE_STREAM) throw readOnly(op)
        BookEditor.of(book).also {
            editor = it
            book = it.view
            pages.close()
        }
    }

    /** Runs an edit and drops what the reading side cached. zh-CN: 执行一次编辑, 并丢弃读取一侧的缓存. */
    private inline fun <T> edit(block: () -> T): T = try {
        block()
    } finally {
        invalidate()
    }

    private fun invalidate() {
        plan = null
        renderPlan = null
        runCatching { pages.close() }
    }

    /**
     * The POI workbook when the whole workbook is in memory (a split then copies styles), else null.
     * zh-CN: 整个工作簿在内存中时的 POI 工作簿 (拆分因此复制样式), 否则为 null.
     */
    private fun inMemory(): Workbook? = editor?.takeIf { it.materialized }?.workbook ?: (book as? PoiBook)?.workbook

    /** Answers `sheetInfo` of the sheet at 1-based [index]. zh-CN: 应答 1 基 [index] 处工作表的 `sheetInfo`. */
    private fun Bundle.putSheetInfo(index: Int) {
        putString(XlsxContract.KEY_SHEET_INFO, JsonDocuments.document(book.sheetInfo(book.sheets[index - 1])))
    }

    private fun checkOpen() {
        if (closed) throw XlsxFailure.sessionClosed("the workbook is closed")
    }

    private fun keep(region: Closeable) {
        sent.addLast(region)
        releaseSent(KEPT_REGIONS)
    }

    private fun releaseSent(keep: Int) {
        while (sent.size > keep) runCatching { sent.removeFirst().close() }
    }

    /**
     * One `streamRows` operation: packs chunks of at most `batch` rows, waits while `ROW_STREAM_WINDOW` chunks are
     * unacknowledged, ends with `onEnd { rowCount }` or `onError`. A callback that throws (the host died) ends the
     * stream without further callbacks; the death of the callback binder cancels it and closes the host's handles.
     * zh-CN: 一次 `streamRows` 操作: 打包至多 `batch` 行的行块, 未确认的行块达到 `ROW_STREAM_WINDOW` 个时等待, 以 `onEnd { rowCount }` 或
     * `onError` 结束. 回调抛出异常 (宿主已死) 时不再回调并结束; 回调 Binder 死亡时取消本流并关闭该宿主的句柄.
     */
    private inner class RowStream(
        private val op: Op,
        private val callback: IXlsxRowCallback,
        private val read: ReadRequest,
        private val batch: Int,
        private val shared: Boolean,
        private val version: Int,
    ) : IBinder.DeathRecipient {

        private val window = ReentrantLock()

        private val windowMoved = window.newCondition()

        private var acked = 0

        private var delivered = 0

        fun link() {
            callback.asBinder().linkToDeath(this, 0)
            op.onCancel { window.withLock { windowMoved.signalAll() } }
        }

        fun ack(chunkIndex: Int) {
            window.withLock {
                if (chunkIndex + 1 > acked) acked = chunkIndex + 1
                windowMoved.signalAll()
            }
        }

        override fun binderDied() {
            engine.closeToken(token)
        }

        fun run() {
            var rows: ShapedRows? = null
            var hostGone = false
            try {
                op.checkCancelled()
                val packer = RowPacker()
                rows = synchronized(lock) {
                    checkOpen()
                    RowReading.open(book, book.resolve(read.sheet), read, op).rows
                }
                var total = 0L
                var index = 0
                while (rows != null && total < read.limit) {
                    window.withLock {
                        while (!op.cancelled && delivered - acked >= XlsxContract.ROW_STREAM_WINDOW) windowMoved.await()
                    }
                    op.checkCancelled()
                    val maxRows = minOf(batch.toLong(), read.limit - total).toInt()
                    val chunk = synchronized(lock) {
                        checkOpen()
                        packer.pack(rows, maxRows, index)
                    }
                    if (chunk.rowCount == 0) break
                    index++
                    val (bundle, carrier) = ChunkDelivery.forStream(chunk, shared, engine.registry.tempDirectory(token), version)
                    try {
                        window.withLock { delivered++ }
                        callback.onRows(op.id, bundle)
                    } catch (e: RemoteException) {
                        hostGone = true
                        throw e
                    } finally {
                        carrier.close()
                    }
                    total += chunk.rowCount
                }
                op.checkCancelled()
                callback.onEnd(op.id, Answers.success(version).apply { putLong(XlsxContract.KEY_ROW_COUNT, total) })
            } catch (e: Throwable) {
                if (!hostGone && e !is RemoteException) {
                    val error = if (op.cancelled) XlsxFailure.cancelled("operation ${op.id} was cancelled") else e
                    runCatching { callback.onError(op.id, Answers.failure(version, error)) }
                }
            } finally {
                rows?.let { synchronized(lock) { runCatching { it.close() } } }
                streams.remove(op.id)
                engine.ops.finish(op)
                runCatching { callback.asBinder().unlinkToDeath(this, 0) }
            }
        }

    }

    private companion object {

        /** `readRows` regions kept open after their answer. zh-CN: 应答之后仍保持打开的 `readRows` 区域数. */
        const val KEPT_REGIONS = 4

        fun readOnly(op: String) = XlsxFailure.readOnly("$op needs a workbook opened in mode 'auto' or 'full'; this one was opened in mode 'stream'")

        fun ParcelFileDescriptor?.closeQuietly() {
            runCatching { this?.close() }
        }

    }

}

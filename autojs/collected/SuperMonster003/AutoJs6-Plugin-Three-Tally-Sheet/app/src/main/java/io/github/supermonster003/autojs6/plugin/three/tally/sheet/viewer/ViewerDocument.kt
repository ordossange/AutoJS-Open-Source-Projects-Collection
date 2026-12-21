package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.RowDate
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.PaintTextMeasurer
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart.ChartCache
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.Axis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.CellKind
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.CellPaint
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.FloatLayout
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridCell
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridPainter
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.PictureCache
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.PictureDecoder
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.PlacedFloat
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.PrefixAxis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.UniformAxis
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetContent
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.SheetFloat
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSheet
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSource
import org.autojs.plugin.xlsx.api.XlsxErrorCodes
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.RejectedExecutionException
import java.util.concurrent.atomic.AtomicInteger

/** The column a sheet is sorted by. zh-CN: 工作表的排序列. */
internal class SortSpec(val column: Int, val ascending: Boolean)

/**
 * Where the last match of [query] stands among all [total] matches of the sheet ([index] is 1-based, 0 without
 * matches), for the [frame] it was counted on; paged sheets are not counted (roadmap D175).
 * zh-CN: [query] 的上一个匹配项在工作表全部 [total] 个匹配项中的位置 ([index] 为 1 基, 没有匹配项时为 0), 对应统计时的 [frame];
 * 分页工作表不统计 (路线图 D175).
 */
internal class MatchCount(val query: String, val index: Int, val total: Int, val frame: SheetFrame?)

/**
 * An immutable snapshot of the open sheet for the grid: sizes, freeze panes, merges, axes in pixels, the display order
 * after sorting (display rows within the frozen rows keep their place) and the placed pictures and charts.
 * zh-CN: 供网格使用的已打开工作表的不可变快照: 尺寸, 冻结窗格, 合并区域, 以像素为单位的轴, 排序后的显示顺序 (冻结行内的显示行保持原位), 以及已放置的
 * 图片与图表.
 */
internal class SheetFrame(
    val generation: Int,
    val sheet: ViewerSheet,
    val rows: Int,
    val columns: Int,
    val complete: Boolean,
    val freezeRows: Int,
    val freezeColumns: Int,
    val fileFreeze: Boolean,
    val merges: List<CellRange>,
    val columnAxis: Axis,
    val rowAxis: Axis,
    private val order: IntArray?,
    private val inverse: IntArray?,
    val titles: Array<String?>?,
    val aligns: IntArray?,
    val sort: SortSpec?,
    val styled: Boolean,
    val sortLimit: Int,
    val limits: SheetLimits,
    val truncated: Boolean,
    /** Pictures and charts in drawing order, placed on the axes (roadmap D250). zh-CN: 按绘制顺序排列并已放到轴上的图片与图表 (路线图 D250). */
    val floats: List<PlacedFloat> = emptyList(),
    /** Empty rows and columns for typing follow the used range (roadmap P12.5). zh-CN: 已用范围之后跟着供输入的空行与空列 (路线图 P12.5). */
    val padded: Boolean = false,
) {

    val sorted: Boolean get() = order != null

    fun sourceRow(display: Int): Int {
        val order = order ?: return display
        val k = display - freezeRows - 1
        return if (k < 0 || k >= order.size) display else order[k]
    }

    fun displayRow(source: Int): Int {
        val inverse = inverse ?: return source
        val k = source - freezeRows - 1
        return if (k < 0 || k >= inverse.size) source else inverse[k]
    }

    /** The merge whose area holds the display cell, if any. zh-CN: 包含该显示单元格的合并区域 (如有). */
    fun mergeAt(row: Int, column: Int): CellRange? =
        merges.firstOrNull { row >= it.firstRow && row <= it.lastRow && column >= it.firstColumn && column <= it.lastColumn }

}

/**
 * The open document behind the viewer. One document thread owns the source and the open sheet (POI is not thread
 * safe); the main thread holds Compose state, a row cache and the pending row requests the grid makes while drawing.
 * zh-CN: 查看器背后的已打开文档. 一个文档线程独占来源与已打开的工作表 (POI 不是线程安全的); 主线程持有 Compose 状态, 行缓存以及网格在绘制时
 * 发出的待加载行请求.
 */
internal class ViewerDocument(private val density: Float) {

    sealed interface Phase {

        data object Loading : Phase

        class Password(val wrong: Boolean) : Phase

        class Failed(val failure: XlsxFailure) : Phase

        data object Ready : Phase

    }

    var phase by mutableStateOf<Phase>(Phase.Loading)
        private set

    var sheets by mutableStateOf<List<ViewerSheet>>(emptyList())
        private set

    var memory by mutableStateOf(false)
        private set

    /** The format of the open file (`xlsx`, `csv`, ...); null for a memory table. zh-CN: 已打开文件的格式 (`xlsx`, `csv` 等); 内存表为 null. */
    var format by mutableStateOf<String?>(null)
        private set

    var frame by mutableStateOf<SheetFrame?>(null)
        private set

    /** Bumped when cached rows change, so the grid redraws. zh-CN: 缓存的行变化时递增, 使网格重绘. */
    var version by mutableIntStateOf(0)
        private set

    var loadingMore by mutableStateOf(false)
        private set

    /** A search or a sort is running. zh-CN: 搜索或排序正在进行. */
    var busy by mutableStateOf(false)
        private set

    /** The count of the last search, null for paged sheets. zh-CN: 上一次搜索的计数, 分页工作表为 null. */
    var matchCount by mutableStateOf<MatchCount?>(null)
        private set

    private val executor: ExecutorService = Executors.newSingleThreadExecutor { runnable -> Thread(runnable, "tally-viewer").apply { isDaemon = true } }

    private val main = Handler(Looper.getMainLooper())

    /** Decodes pictures off the document thread, so rows keep loading (roadmap D250). zh-CN: 在文档线程之外解码图片, 使行的加载不受影响 (路线图 D250). */
    private val decoder: ExecutorService = Executors.newSingleThreadExecutor { runnable -> Thread(runnable, "tally-pictures").apply { isDaemon = true } }

    /**
     * The decoded pictures of the open sheet, for the grid; main thread. The grid calls its `flush` after each frame.
     * zh-CN: 已打开工作表的已解码图片, 供网格使用; 主线程. 网格在每帧之后调用其 `flush`.
     */
    val pictures = PictureCache(::loadPicture, changed = { version++ })

    /**
     * The drawn charts of the open sheet, for the grid; main thread (roadmap P8.5).
     * zh-CN: 已打开工作表的已绘制图表, 供网格使用; 主线程 (路线图 P8.5).
     */
    val charts = ChartCache(density, post = { post(it) }, changed = { version++ })

    @Volatile
    private var closed = false

    private val searchToken = AtomicInteger()

    // Main thread (generation is also read by [loading]). zh-CN: 主线程 (generation 也由 [loading] 读取).

    @Volatile
    private var generation = 0

    private val cache = object : LinkedHashMap<Int, GridRow>(512, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<Int, GridRow>): Boolean = size > CACHE_ROWS
    }

    private val pending = HashSet<Int>()

    private val wanted = ArrayList<Int>()

    // Document thread. zh-CN: 文档线程.

    private var source: ViewerSource? = null

    private var content: SheetContent? = null

    private var workerGeneration = 0

    private var widths = FloatArray(0)

    private var heights: FloatArray? = null

    private var titles: Array<String?>? = null

    private var aligns: IntArray? = null

    private var order: IntArray? = null

    private var sort: SortSpec? = null

    private var freezeMode = FREEZE_FILE

    private var floats: List<SheetFloat> = emptyList()

    /** The matches of [matchKey] as packed display cells in display order. zh-CN: [matchKey] 的匹配项, 为按显示顺序排列的打包显示单元格. */
    private var matchList: LongArray? = null

    private var matchKey: MatchKey? = null

    /**
     * Opens the document [open] returns on the document thread and shows its sheet [sheet] (1-based), else its first
     * visible sheet; [quiet] keeps the current view while a session replaces its rows.
     * zh-CN: 在文档线程上打开 [open] 返回的文档并显示其第 [sheet] 个工作表 (1 基), 否则显示第一个可见工作表; [quiet] 用于会话替换行时
     * 保留当前视图.
     */
    fun load(quiet: Boolean = false, sheet: Int? = null, open: () -> ViewerSource) {
        if (!quiet) phase = Phase.Loading
        val gen = ++generation
        pictures.clear()
        charts.clear()
        val keep = sheet ?: if (quiet) frame?.sheet?.index else null
        worker {
            try {
                val opened = open()
                content?.close()
                content = null
                source?.close()
                source = opened
                val shown = opened.sheets.firstOrNull { it.index == keep }
                    ?: opened.sheets.firstOrNull { !it.hidden }
                    ?: opened.sheets.firstOrNull()
                    ?: throw XlsxFailure.sheetNotFound("the workbook has no sheet")
                openSheet(shown, gen)
                post {
                    sheets = opened.sheets
                    memory = opened.memory
                    format = opened.format
                    phase = Phase.Ready
                }
            } catch (e: Throwable) {
                fail(e)
            }
        }
    }

    /**
     * Whether the frame shown is older than the last [load] or [selectSheet] (or there is none yet); any thread.
     * zh-CN: 显示的帧是否早于最近一次 [load] 或 [selectSheet] (或者还没有帧); 任意线程.
     */
    fun loading(): Boolean = frame.let { it == null || it.generation != generation }

    fun selectSheet(sheet: ViewerSheet) {
        if (frame?.sheet?.index == sheet.index) return
        val gen = ++generation
        clearCache()
        pictures.clear()
        charts.clear()
        worker {
            try {
                openSheet(sheet, gen)
            } catch (e: Throwable) {
                fail(e)
            }
        }
    }

    /** The cached source [row], or null after asking for it; call [flush] when the frame is drawn. zh-CN: 已缓存的源行 [row], 未缓存时登记请求并返回 null; 绘制完一帧后调用 [flush]. */
    fun row(row: Int): GridRow? {
        val cached = cache[row]
        if (cached == null && pending.add(row)) wanted += row
        return cached
    }

    /** The cached source [row] without asking for it, for the info bar and menus. zh-CN: 已缓存的源行 [row], 不登记请求, 供信息栏与菜单使用. */
    fun peek(row: Int): GridRow? = cache[row]

    fun flush() {
        if (wanted.isEmpty()) return
        val rows = wanted.toIntArray()
        wanted.clear()
        val gen = generation
        worker {
            val current = content
            if (gen != workerGeneration || current == null) return@worker
            val columns = current.columnCount
            val loaded = Array(rows.size) { i ->
                try {
                    current.row(rows[i])
                } catch (e: Throwable) {
                    Log.w(TAG, "row ${rows[i]} failed", e)
                    GridRow.empty(rows[i])
                }
            }
            // Pages read again after a skip may hold wider rows (roadmap D173). zh-CN: 跳页后重新读取的页可能含更宽的行 (路线图 D173).
            if (current.columnCount > columns) publish(gen, false)
            post {
                if (gen != generation) return@post
                for (i in rows.indices) {
                    pending.remove(rows[i])
                    cache[rows[i]] = loaded[i]
                }
                version++
            }
        }
    }

    /** Reads the next page of a paged sheet. zh-CN: 读取分页工作表的下一页. */
    fun loadMore() {
        val current = frame ?: return
        if (loadingMore || current.complete || current.sorted) return
        loadingMore = true
        val gen = generation
        worker {
            try {
                if (gen == workerGeneration) {
                    content?.loadMore()
                    publish(gen, false)
                }
            } catch (e: Throwable) {
                Log.w(TAG, "loading more rows failed", e)
            } finally {
                post { loadingMore = false }
            }
        }
    }

    /**
     * Fits [column] (1-based) to the widest text of the rows shown lately (the rows held for drawing, at most
     * [CACHE_ROWS], so every row on screen) and its title, between [MIN_AUTO_WIDTH] and [MAX_VIEW_WIDTH]; wrapped cells
     * and cells of merges across columns are left out as in the automatic widths. Only the view changes, the file does
     * not (roadmap D176). Main thread.
     * zh-CN: 把第 [column] 列 (1 基) 调整为最近显示过的行 (为绘制而缓存的行, 最多 [CACHE_ROWS] 行, 屏幕上的行都在内) 与列标题中最宽的文本,
     * 限定在 [MIN_AUTO_WIDTH] 与 [MAX_VIEW_WIDTH] 之间; 与自动列宽一样不计自动换行的单元格与跨列合并区域内的单元格. 只改视图, 不改文件
     * (路线图 D176). 主线程.
     */
    fun fitColumn(column: Int) {
        val current = frame ?: return
        if (column < 1 || column > current.columns) return
        val spanning = current.merges.filter { it.firstColumn != it.lastColumn && column >= it.firstColumn && column <= it.lastColumn }
        val cells = ArrayList<GridCell>()
        for ((row, cached) in cache) {
            val cell = cached.cell(column) ?: continue
            if (cell.text.isEmpty() || cell.paint?.wrap == true) continue
            if (spanning.any { row >= it.firstRow && row <= it.lastRow }) continue
            cells += cell
        }
        val gen = generation
        worker {
            if (gen != workerGeneration || column > widths.size) return@worker
            var widest = titles?.getOrNull(column - 1)?.let { PaintTextMeasurer.width(it, GridPainter.DEFAULT_FONT, HEADER_POINTS, true, false) } ?: 0f
            for (cell in cells) widest = maxOf(widest, textWidth(cell))
            if (widest <= 0f) return@worker
            widths[column - 1] = (widest + 2 * GridPainter.CELL_PADDING + 2f).coerceIn(MIN_AUTO_WIDTH, MAX_VIEW_WIDTH)
            publish(gen, false)
        }
    }

    /**
     * Sets the width of [column] (1-based) to [width] dp, at most [MAX_VIEW_WIDTH], in the view only (a drag on the edge
     * after its header; roadmap D176). Opening a sheet measures the widths again.
     * zh-CN: 只在视图中把第 [column] 列 (1 基) 的宽度设为 [width] dp, 至多 [MAX_VIEW_WIDTH] (拖动列标题之后的边线; 路线图 D176).
     * 打开工作表时重新测量列宽.
     */
    fun setColumnWidth(column: Int, width: Float) {
        if (column < 1 || width <= 0f) return
        val gen = generation
        worker {
            if (gen != workerGeneration || column > widths.size) return@worker
            widths[column - 1] = width.coerceAtMost(MAX_VIEW_WIDTH)
            publish(gen, false)
        }
    }

    /**
     * Sorts the rows below the frozen rows by [column] in memory (the file is not changed); [done] answers false when
     * the sheet holds more rows than [SheetFrame.sortLimit].
     * zh-CN: 在内存中按 [column] 对冻结行以下的行排序 (不修改文件); 行数超过 [SheetFrame.sortLimit] 时 [done] 回答 false.
     */
    fun sort(column: Int, ascending: Boolean, done: (Boolean) -> Unit) {
        val gen = generation
        busy = true
        worker {
            val current = content
            if (gen != workerGeneration || current == null) {
                post { busy = false }
                return@worker
            }
            val frozen = freeze(current).first.coerceAtMost(current.rowCount)
            val count = current.rowCount - frozen
            if (count > current.sortLimit) {
                post {
                    busy = false
                    done(false)
                }
                return@worker
            }
            try {
                val keys = Array(count) { i -> SortKey.of(current.plainRow(frozen + 1 + i).cell(column)) }
                val sortedIndices = (0 until count).sortedWith { a, b -> SortKey.compare(keys[a], keys[b], ascending) }
                order = IntArray(count) { frozen + 1 + sortedIndices[it] }
                sort = SortSpec(column, ascending)
                publish(gen, false)
                post {
                    busy = false
                    done(true)
                }
            } catch (e: Throwable) {
                Log.w(TAG, "sorting failed", e)
                post {
                    busy = false
                    done(false)
                }
            }
        }
    }

    fun clearSort() {
        val gen = generation
        worker {
            if (gen != workerGeneration) return@worker
            order = null
            sort = null
            publish(gen, false)
        }
    }

    /**
     * Turns the freeze panes on (those of the file, or the first row and column when the file has none) or off;
     * sorting is cleared because it keeps the frozen rows in place.
     * zh-CN: 打开 (文件的冻结窗格, 文件没有时为首行与首列) 或关闭冻结窗格; 排序会被清除, 因为排序让冻结行保持原位.
     */
    fun setFreeze(on: Boolean) {
        val gen = generation
        worker {
            val current = content ?: return@worker
            if (gen != workerGeneration) return@worker
            val file = current.freezeRows > 0 || current.freezeColumns > 0
            freezeMode = when {
                !on -> FREEZE_NONE
                file -> FREEZE_FILE
                else -> FREEZE_FIRST
            }
            order = null
            sort = null
            publish(gen, false)
        }
    }

    /**
     * Finds the next (or previous) display cell after [from] whose text contains [query], wrapping around once; a
     * paged sheet reads further pages while searching forward.
     * zh-CN: 查找 [from] 之后 (或之前) 文本包含 [query] 的下一个显示单元格, 至多绕回一次; 分页工作表向后搜索时会继续读取后面的页.
     */
    fun search(query: String, from: CellRef?, forward: Boolean, done: (CellRef?) -> Unit) {
        val token = searchToken.incrementAndGet()
        val gen = generation
        busy = true
        worker {
            var found: CellRef? = null
            var count: Pair<Int, Int>? = null
            val current = content
            if (gen == workerGeneration && current != null && query.isNotEmpty()) {
                try {
                    if (current.paged) {
                        found = find(current, query, from, forward, token)
                    } else {
                        // Roadmap D175: a sheet held whole is searched once per query and the matches are counted. zh-CN: 路线图 D175: 整体载入的工作表每个查询搜索一次并统计匹配项.
                        matches(current, query, token)?.let { all ->
                            val index = pick(all, from, forward)
                            if (index >= 0) found = CellRef(unpackRow(all[index]), unpackColumn(all[index]))
                            count = (index + 1) to all.size
                        }
                    }
                } catch (e: Throwable) {
                    Log.w(TAG, "search failed", e)
                }
                if (!current.complete || found != null) publish(gen, false)
            }
            post {
                if (token == searchToken.get()) {
                    busy = false
                    matchCount = count?.let { MatchCount(query, it.first, it.second, frame) }
                    done(found)
                }
            }
        }
    }

    /**
     * Makes sure source [row] is read (a paged sheet reads pages up to it), then answers its display row, or null
     * beyond the end.
     * zh-CN: 确保源行 [row] 已读取 (分页工作表读取到该行为止), 然后回答其显示行, 超出末尾时为 null.
     */
    fun reach(row: Int, done: (Int?) -> Unit) {
        val gen = generation
        busy = true
        worker {
            val current = content
            var reached = false
            if (gen == workerGeneration && current != null) {
                try {
                    reached = current.reach(row)
                } catch (e: Throwable) {
                    Log.w(TAG, "loading rows failed", e)
                }
                publish(gen, false)
            }
            post {
                busy = false
                done(if (reached) frame?.displayRow(row) else null)
            }
        }
    }

    /** The plain values of source [row] across all columns, for `select` events. zh-CN: 源行 [row] 各列的普通值, 用于 `select` 事件. */
    fun rowValues(row: Int, done: (List<Any?>) -> Unit) {
        val gen = generation
        worker {
            val current = content ?: return@worker
            if (gen != workerGeneration) return@worker
            val cells = current.plainRow(row)
            val values = (1..current.columnCount).map { cells.cell(it)?.value }
            post { done(values) }
        }
    }

    /**
     * The shown texts of the display [range] (rows by line, cells by tab) for "Copy" while the content is read-only
     * (roadmap P12.5); [done] gets null when the range holds more than [maxCells] cells, or more than [maxPagedRows] rows
     * of a paged sheet, or reading failed.
     * zh-CN: 显示区域 [range] 的显示文本 (每行一行, 单元格以制表符分隔), 供内容只读时 "复制" 使用 (路线图 P12.5); 区域多于 [maxCells] 个单元格,
     * 分页工作表多于 [maxPagedRows] 行, 或读取失败时 [done] 得到 null.
     */
    fun rangeText(range: CellRange, maxCells: Long, maxPagedRows: Int, done: (String?) -> Unit) {
        val gen = generation
        worker {
            val current = content
            val text = if (current == null || gen != workerGeneration || range.cellCount > maxCells || current.paged && range.rowCount > maxPagedRows) {
                null
            } else {
                try {
                    val (freezeRows, _) = freeze(current)
                    val sortOrder = order
                    buildString {
                        for (display in range.firstRow..range.lastRow) {
                            if (display > range.firstRow) append('\n')
                            val row = sourceRow(display, freezeRows, sortOrder)
                            if (!current.reach(row)) continue
                            val cells = current.row(row)
                            (range.firstColumn..range.lastColumn).joinTo(this, "\t") { cells.cell(it)?.text.orEmpty() }
                        }
                    }
                } catch (e: Exception) {
                    Log.w(TAG, "copying the range failed", e)
                    null
                }
            }
            post { done(text) }
        }
    }

    /** Runs [block] on the document thread with the open source. zh-CN: 在文档线程上以已打开的来源运行 [block]. */
    fun withSource(block: (ViewerSource?, SheetContent?) -> Unit) = worker { block(source, content) }

    /**
     * Runs an edit [block] on the document thread with the open source (roadmap P3.2). When it answers a [Refresh], the
     * sheet is opened again from the (new) source and the frame replaced without a loading phase; display [rows] are
     * read at once, so the grid does not flash empty. [done] gets the failure, if any, on the main thread.
     * zh-CN: 在文档线程上以已打开的来源运行编辑 [block] (路线图 P3.2). 它返回 [Refresh] 时, 从 (新) 来源重新打开工作表并替换帧, 不经过加载阶段;
     * 显示行 [rows] 当即读取, 网格因此不会闪成空白. [done] 在主线程上得到失败 (如有).
     */
    fun edit(rows: IntArray, block: (ViewerSource?) -> Refresh?, done: (Throwable?) -> Unit) {
        if (closed) return
        worker {
            matchList = null
            matchKey = null
            val failure = try {
                block(source)?.let { reopen(it, rows) }
                null
            } catch (e: Throwable) {
                Log.w(TAG, "edit failed", e)
                e
            }
            post { done(failure) }
        }
    }

    /**
     * How the document shows an edit: the [source] that replaces the open one (null keeps it), the [sheet] (1-based)
     * to show (null keeps the open one) and whether column widths are [measure]d again (after layout, structure or
     * sheet changes); otherwise automatic widths stay and widths the file sets follow it.
     * zh-CN: 文档如何显示一次编辑: 替换已打开来源的 [source] (null 表示保留), 要显示的工作表 [sheet] (1 基, null 表示保留当前工作表), 以及是否
     * 重新 [measure] 列宽 (版式, 结构或工作表改动之后); 否则自动列宽保持不变, 文件设定的列宽随文件变化.
     */
    class Refresh(val source: ViewerSource? = null, val sheet: Int? = null, val measure: Boolean = false)

    /** Closes the document on its thread, then runs [after] there (deleting the copied file). zh-CN: 在文档线程上关闭文档, 然后在该线程上运行 [after] (删除复制的文件). */
    fun close(after: (() -> Unit)? = null) {
        if (closed) return
        closed = true
        searchToken.incrementAndGet()
        try {
            executor.execute {
                runCatching { content?.close() }
                runCatching { source?.close() }
                content = null
                source = null
                matchList = null
                matchKey = null
                after?.let { runCatching(it) }
            }
        } catch (_: RejectedExecutionException) {
        }
        executor.shutdown()
        decoder.shutdown()
        pictures.clear()
        charts.shutdown()
    }

    // Document thread. zh-CN: 文档线程.

    private fun openSheet(sheet: ViewerSheet, gen: Int) {
        workerGeneration = gen
        content?.close()
        content = null
        val opened = source?.open(sheet) ?: return
        content = opened
        order = null
        sort = null
        matchList = null
        matchKey = null
        freezeMode = FREEZE_FILE
        val specs = (1..opened.columnCount).map { opened.column(it) }
        titles = specs.map { it?.title }.takeIf { list -> list.any { it != null } }?.toTypedArray()
        aligns = specs.map { it?.align ?: -1 }.takeIf { list -> list.any { it >= 0 } }?.toIntArray()
        widths = measure(opened, specs.map { it?.width })
        heights = opened.rowSizes()
        floats = opened.floats()
        publish(gen, true)
        if (opened.lateLayout()) publish(gen, false)
    }

    /** Shows [refresh] on the document thread; see [edit]. zh-CN: 在文档线程上显示 [refresh]; 见 [edit]. */
    private fun reopen(refresh: Refresh, rows: IntArray) {
        val gen = workerGeneration
        val next = refresh.source
        val keep = refresh.sheet ?: content?.sheet?.index
        val before = Triple(source?.let(::identity), content?.sheet?.index, content?.sheet?.name)
        if (next != null && next !== source) {
            content?.close()
            content = null
            source?.close()
            source = next
        }
        val current = source ?: return
        val sheets = current.sheets
        val shown = sheets.firstOrNull { it.index == keep } ?: sheets.firstOrNull { !it.hidden } ?: sheets.firstOrNull() ?: return
        content?.close()
        content = null
        val opened = current.open(shown)
        content = opened
        // Editing shows the rows in file order. zh-CN: 编辑时按文件顺序显示行.
        order = null
        sort = null
        val specs = (1..opened.columnCount).map { opened.column(it) }
        titles = specs.map { it?.title }.takeIf { list -> list.any { it != null } }?.toTypedArray()
        aligns = specs.map { it?.align ?: -1 }.takeIf { list -> list.any { it >= 0 } }?.toIntArray()
        val old = widths
        widths = if (refresh.measure || old.isEmpty()) {
            measure(opened, specs.map { it?.width })
        } else {
            FloatArray(opened.columnCount) { i -> specs[i]?.width ?: old.getOrNull(i) ?: opened.defaultColumnWidth }
        }
        heights = opened.rowSizes()
        floats = opened.floats()
        // Bitmaps stay while the same sheet of the same workbook is edited; every edit wraps the workbook in a new source.
        // zh-CN: 编辑同一工作簿的同一工作表时保留位图; 每次编辑都会用新的来源包装该工作簿.
        if (before != Triple(identity(current), shown.index, shown.name)) post {
            pictures.clear()
            charts.clear()
        }
        val preload = HashMap<Int, GridRow>(rows.size * 2)
        for (row in rows) {
            if (row < 1 || row > opened.rowCount) continue
            preload[row] = try {
                opened.row(row)
            } catch (e: Throwable) {
                Log.w(TAG, "row $row failed", e)
                GridRow.empty(row)
            }
        }
        post {
            if (gen != generation) return@post
            this.sheets = sheets
        }
        publish(gen, true, preload)
    }

    /** What [source] shows: the workbook of a POI source, otherwise the source. zh-CN: [source] 显示的内容: POI 来源为其工作簿, 其余为来源本身. */
    private fun identity(source: ViewerSource): Any = (source as? PoiSource)?.book ?: source

    private fun freeze(current: SheetContent): Pair<Int, Int> = when (freezeMode) {
        FREEZE_NONE -> 0 to 0
        FREEZE_FIRST -> 1 to 1
        else -> current.freezeRows to current.freezeColumns
    }

    private fun publish(gen: Int, reset: Boolean, preload: Map<Int, GridRow>? = null) {
        val current = content ?: return
        val rows = current.rowCount
        val columns = current.columnCount
        if (widths.size < columns) {
            val old = widths.size
            widths = widths.copyOf(columns).also { for (i in old until columns) it[i] = current.defaultColumnWidth }
        }
        val (freezeRows, freezeColumns) = freeze(current)
        val sortOrder = order
        val columnAxis = PrefixAxis(FloatArray(columns) { widths[it] * density })
        val sizes = heights
        val rowAxis = if (sizes == null) {
            UniformAxis(rows, current.defaultRowHeight * density)
        } else {
            PrefixAxis(FloatArray(rows) { i ->
                val source = sourceRow(i + 1, freezeRows, sortOrder)
                (if (source - 1 < sizes.size) sizes[source - 1] else current.defaultRowHeight) * density
            })
        }
        val inverse = sortOrder?.let { order ->
            IntArray(order.size).also { inverse -> order.forEachIndexed { k, source -> inverse[source - freezeRows - 1] = freezeRows + 1 + k } }
        }
        val merges = if (sortOrder == null) current.merges else current.merges.filter { it.lastRow <= freezeRows }
        val placed = if (floats.isEmpty()) {
            emptyList()
        } else if (inverse == null) {
            FloatLayout.place(floats, columnAxis, rowAxis, density)
        } else {
            val defaultHeight = current.defaultRowHeight
            FloatLayout.place(
                floats, columnAxis, rowAxis, density,
                displayRow = { source ->
                    val k = source - freezeRows - 1
                    if (k < 0 || k >= inverse.size) source else inverse[k]
                },
                sourceRowSize = { source -> (if (sizes != null && source - 1 < sizes.size) sizes[source - 1] else defaultHeight) * density },
            )
        }
        val next = SheetFrame(
            gen, current.sheet, rows, columns, current.complete, freezeRows, freezeColumns,
            current.freezeRows > 0 || current.freezeColumns > 0, merges, columnAxis, rowAxis, sortOrder, inverse,
            titles, aligns, sort, current.styled, current.sortLimit, source?.limits ?: SheetLimits.XLSX, current.truncated,
            placed, current.padded,
        )
        post {
            if (gen != generation) return@post
            frame = next
            if (reset) {
                clearCache()
                preload?.let(cache::putAll)
            }
            version++
        }
    }

    private fun sourceRow(display: Int, freezeRows: Int, order: IntArray?): Int {
        order ?: return display
        val k = display - freezeRows - 1
        return if (k < 0 || k >= order.size) display else order[k]
    }

    /**
     * Column widths in dp: the width the source gives, otherwise the widest text of the first [AUTO_WIDTH_ROWS] rows
     * between [MIN_AUTO_WIDTH] and [MAX_AUTO_WIDTH] (roadmap D38); wrapped cells and cells of merges across columns are
     * left out.
     * zh-CN: 以 dp 为单位的列宽: 来源给出的宽度, 否则为前 [AUTO_WIDTH_ROWS] 行中最宽的文本, 限定在 [MIN_AUTO_WIDTH] 与 [MAX_AUTO_WIDTH]
     * 之间 (路线图 D38); 自动换行的单元格与跨列合并区域内的单元格不计入.
     */
    private fun measure(current: SheetContent, given: List<Float?>): FloatArray {
        val count = current.columnCount
        val widths = FloatArray(count)
        val auto = BooleanArray(count) { given[it] == null }
        titles?.forEachIndexed { i, title -> if (title != null && auto[i]) widths[i] = PaintTextMeasurer.width(title, GridPainter.DEFAULT_FONT, HEADER_POINTS, true, false) }
        val spanning = current.merges.filter { it.firstColumn != it.lastColumn }
        for (r in 1..minOf(current.rowCount, AUTO_WIDTH_ROWS)) {
            val row = current.row(r)
            for (cell in row.cells) {
                val i = cell.column - 1
                if (i >= count || !auto[i] || cell.text.isEmpty() || cell.paint?.wrap == true) continue
                if (spanning.any { r >= it.firstRow && r <= it.lastRow && cell.column >= it.firstColumn && cell.column <= it.lastColumn }) continue
                val width = textWidth(cell)
                if (width > widths[i]) widths[i] = width
            }
        }
        for (i in 0 until count) {
            widths[i] = when {
                !auto[i] -> given[i]!!
                widths[i] <= 0f -> current.defaultColumnWidth
                else -> (widths[i] + 2 * GridPainter.CELL_PADDING + 2f).coerceIn(MIN_AUTO_WIDTH, MAX_AUTO_WIDTH)
            }
        }
        return widths
    }

    private fun textWidth(cell: GridCell): Float {
        val paint = cell.paint ?: CellPaint.DEFAULT
        val line = cell.text.substringBefore('\n')
        val text = PaintTextMeasurer.width(line, paint.font ?: GridPainter.DEFAULT_FONT, paint.points.toDouble(), paint.bold, paint.italic)
        return text + paint.indent * GridPainter.INDENT_WIDTH + if (cell.icon != null) GridPainter.ICON_SIZE + 2f else 0f
    }

    private fun find(current: SheetContent, query: String, from: CellRef?, forward: Boolean, token: Int): CellRef? {
        val (freezeRows, _) = freeze(current)
        val sortOrder = order
        var row = from?.row ?: if (forward) 1 else current.rowCount
        var column = from?.column ?: if (forward) 0 else current.columnCount + 1
        var wrapped = false
        while (true) {
            if (token != searchToken.get()) return null
            val columns = current.columnCount
            val cells = current.plainRow(sourceRow(row, freezeRows, sortOrder))
            if (forward) {
                for (cell in cells.cells) if (cell.column > column && cell.text.contains(query, ignoreCase = true)) return CellRef(row, cell.column)
                row++
                column = 0
                if (row > current.rowCount && !current.complete && sortOrder == null) current.loadMore()
                if (row > current.rowCount) {
                    if (wrapped) return null
                    wrapped = true
                    row = 1
                }
            } else {
                for (cell in cells.cells.reversed()) if (cell.column < column && cell.text.contains(query, ignoreCase = true)) return CellRef(row, cell.column)
                row--
                column = columns + 1
                if (row < 1) {
                    if (wrapped) return null
                    wrapped = true
                    row = current.rowCount
                    if (row < 1) return null
                }
            }
            if (from != null && wrapped && (if (forward) row > from.row else row < from.row)) return null
        }
    }

    /**
     * All display cells whose text contains [query], packed in display order and kept for the next search of the same
     * query on the same rows; null when a newer search started.
     * zh-CN: 文本包含 [query] 的全部显示单元格, 按显示顺序打包, 并保留给同一行集合上同一查询的下一次搜索; 有更新的搜索开始时为 null.
     */
    private fun matches(current: SheetContent, query: String, token: Int): LongArray? {
        val (freezeRows, _) = freeze(current)
        val sortOrder = order
        val key = MatchKey(current, query, sortOrder, freezeRows)
        if (key == matchKey) matchList?.let { return it }
        var found = LongArray(64)
        var size = 0
        var ordered = true
        for (row in 1..current.rowCount) {
            if (token != searchToken.get()) return null
            val cells = current.plainRow(sourceRow(row, freezeRows, sortOrder))
            for (cell in cells.cells) {
                if (!cell.text.contains(query, ignoreCase = true)) continue
                val packed = pack(row, cell.column)
                if (size > 0 && packed < found[size - 1]) ordered = false
                if (size == found.size) found = found.copyOf(size * 2)
                found[size++] = packed
            }
        }
        val all = found.copyOf(size)
        if (!ordered) all.sort()
        matchList = all
        matchKey = key
        return all
    }

    /**
     * The index in [all] of the next (or previous) match after [from], wrapping around; -1 without matches.
     * zh-CN: [all] 中 [from] 之后 (或之前) 下一个匹配项的索引, 到头时绕回; 没有匹配项时为 -1.
     */
    private fun pick(all: LongArray, from: CellRef?, forward: Boolean): Int {
        if (all.isEmpty()) return -1
        return if (forward) {
            val key = from?.let { pack(it.row, it.column) } ?: Long.MIN_VALUE
            var low = 0
            var high = all.size
            while (low < high) {
                val mid = (low + high) ushr 1
                if (all[mid] <= key) low = mid + 1 else high = mid
            }
            if (low == all.size) 0 else low
        } else {
            val key = from?.let { pack(it.row, it.column) } ?: Long.MAX_VALUE
            var low = 0
            var high = all.size
            while (low < high) {
                val mid = (low + high) ushr 1
                if (all[mid] < key) low = mid + 1 else high = mid
            }
            if (low == 0) all.size - 1 else low - 1
        }
    }

    /**
     * Reads picture [float] on the document thread, decodes it on the picture thread and answers [done] on the main
     * thread (null when it cannot be read or decoded); the [PictureCache] asks for one picture at a time.
     * zh-CN: 在文档线程上读取图片 [float], 在图片线程上解码, 并在主线程上回答 [done] (无法读取或解码时为 null); [PictureCache] 每次只请求一张.
     */
    private fun loadPicture(float: SheetFloat, width: Int, height: Int, done: (PictureDecoder.Decoded?) -> Unit) {
        worker {
            val bytes = try {
                content?.pictureData(float)
            } catch (e: Throwable) {
                Log.w(TAG, "picture ${float.picture} failed", e)
                null
            }
            if (bytes == null) {
                post { done(null) }
                return@worker
            }
            try {
                decoder.execute {
                    val decoded = PictureDecoder.decode(bytes, float.format, width, height)
                    post { done(decoded) }
                }
            } catch (_: RejectedExecutionException) {
            }
        }
    }

    private fun fail(e: Throwable) {
        Log.w(TAG, "opening failed", e)
        val failure = XlsxFailure.of(e)
        post {
            phase = when (failure.code) {
                XlsxErrorCodes.PASSWORD_REQUIRED -> Phase.Password(false)
                XlsxErrorCodes.WRONG_PASSWORD -> Phase.Password(true)
                else -> Phase.Failed(failure)
            }
        }
    }

    // Main thread. zh-CN: 主线程.

    private fun clearCache() {
        cache.clear()
        pending.clear()
        wanted.clear()
    }

    private fun worker(block: () -> Unit) {
        if (closed) return
        try {
            executor.execute {
                try {
                    block()
                } catch (e: Throwable) {
                    Log.e(TAG, "document task failed", e)
                }
            }
        } catch (_: RejectedExecutionException) {
        }
    }

    private fun post(block: () -> Unit) {
        main.post { if (!closed) block() }
    }

    /**
     * A sort key in Excel's order: numbers (dates included), text, logical values, errors; blanks always last.
     * zh-CN: Excel 顺序的排序键: 数字 (含日期), 文本, 逻辑值, 错误值; 空白始终排在最后.
     */
    private class SortKey(val rank: Int, val number: Double, val text: String?) {

        companion object {

            private val BLANK = SortKey(4, 0.0, null)

            fun of(cell: GridCell?): SortKey {
                cell ?: return BLANK
                return when (val value = cell.value) {
                    null -> if (cell.text.isEmpty()) BLANK else SortKey(1, 0.0, cell.text.lowercase())
                    is Double -> SortKey(0, value, null)
                    is Number -> SortKey(0, value.toDouble(), null)
                    is RowDate -> SortKey(0, value.epochMillis, null)
                    is Boolean -> SortKey(2, if (value) 1.0 else 0.0, null)
                    is String -> when {
                        cell.kind == CellKind.ERROR -> SortKey(3, 0.0, value)
                        cell.kind == CellKind.NUMBER -> CsvText.number(value)?.let { SortKey(0, it, null) } ?: SortKey(1, 0.0, value.lowercase())
                        value.isEmpty() -> BLANK
                        else -> SortKey(1, 0.0, value.lowercase())
                    }
                    else -> SortKey(1, 0.0, cell.text.lowercase())
                }
            }

            fun compare(a: SortKey, b: SortKey, ascending: Boolean): Int {
                if (a.rank == 4 || b.rank == 4) return a.rank.compareTo(b.rank).let { if (a.rank == b.rank) 0 else if (a.rank == 4) 1 else -1 }
                val result = when {
                    a.rank != b.rank -> a.rank.compareTo(b.rank)
                    a.text != null && b.text != null -> a.text.compareTo(b.text)
                    else -> a.number.compareTo(b.number)
                }
                return if (ascending) result else -result
            }

        }

    }

    /** What a match list was counted on; arrays compare by identity. zh-CN: 匹配列表的统计依据; 数组按引用比较. */
    private data class MatchKey(val content: SheetContent, val query: String, val order: IntArray?, val freezeRows: Int)

    companion object {

        private const val TAG = "TallyViewer"

        private const val CACHE_ROWS = 3000

        const val AUTO_WIDTH_ROWS = 200

        const val MIN_AUTO_WIDTH = 40f

        const val MAX_AUTO_WIDTH = 400f

        /** The widest a column gets in the view by fitting or dragging, in dp (roadmap D176). zh-CN: 视图中经适应或拖动得到的最大列宽 (dp, 路线图 D176). */
        const val MAX_VIEW_WIDTH = 1200f

        const val HEADER_POINTS = 11.0

        private const val FREEZE_FILE = 0

        private const val FREEZE_FIRST = 1

        private const val FREEZE_NONE = 2

        private fun pack(row: Int, column: Int): Long = (row.toLong() shl 32) or column.toLong()

        private fun unpackRow(packed: Long): Int = (packed ushr 32).toInt()

        private fun unpackColumn(packed: Long): Int = packed.toInt()

    }

}

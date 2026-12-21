package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.grid.GridRow
import java.io.Closeable

/** A sheet as the tabs list it; [index] is 1-based. zh-CN: 标签列出的工作表; [index] 为 1 基. */
internal class ViewerSheet(val name: String, val index: Int, val hidden: Boolean)

/**
 * What a source says about one column: a [title] for the header bar (memory tables), a [width] in dp (null measures
 * the column, 0 hides it) and an alignment that overrides the general one.
 * zh-CN: 来源对某一列的说明: 表头栏的标题 [title] (内存表), 宽度 [width] (dp, null 表示自动测量, 0 表示隐藏) 与覆盖常规对齐的对齐方式.
 */
internal class ColumnSpec(val title: String? = null, val width: Float? = null, val align: Int? = null)

/**
 * The content of one opened sheet. Every member is used on the document thread only (POI is not thread safe); the
 * grid sees immutable frames and rows.
 * zh-CN: 一个已打开工作表的内容. 所有成员只在文档线程上使用 (POI 不是线程安全的); 网格看到的是不可变的帧与行.
 */
internal interface SheetContent : Closeable {

    val sheet: ViewerSheet

    val freezeRows: Int

    val freezeColumns: Int

    val merges: List<CellRange>

    /** Rows known now; a paged sheet grows as pages are read. zh-CN: 当前已知的行数; 分页工作表随读取的页增长. */
    val rowCount: Int

    val columnCount: Int

    /** False while more rows may follow (paged sheets). zh-CN: 后面可能还有行时为 false (分页工作表). */
    val complete: Boolean get() = true

    /** False when only values and number formats are drawn (paged sheets, roadmap D95). zh-CN: 只绘制值与数字格式时为 false (分页工作表, 路线图 D95). */
    val styled: Boolean get() = true

    /**
     * True when reading stopped at the sheet limits of the format (a csv of more than 1,048,576 rows); the rows before
     * are shown (roadmap D110).
     * zh-CN: 读取在格式的工作表上限处停止时为 true (超过 1,048,576 行的 csv); 显示此前的行 (路线图 D110).
     */
    val truncated: Boolean get() = false

    /**
     * The most rows sorting may reorder, or [Int.MAX_VALUE]; a paged sheet sorts only what its page cache holds
     * (roadmap D97).
     * zh-CN: 排序至多可重排的行数, 或 [Int.MAX_VALUE]; 分页工作表只对页缓存容纳的行排序 (路线图 D97).
     */
    val sortLimit: Int get() = Int.MAX_VALUE

    /** Row height in dp when [rowSizes] is null. zh-CN: [rowSizes] 为 null 时的行高 (dp). */
    val defaultRowHeight: Float get() = DEFAULT_ROW_HEIGHT

    val defaultColumnWidth: Float get() = DEFAULT_COLUMN_WIDTH

    fun column(column: Int): ColumnSpec? = null

    /** Height of each row in dp (index 0 is row 1), or null for [defaultRowHeight]. zh-CN: 各行高度 (dp, 索引 0 为第 1 行), null 表示一律 [defaultRowHeight]. */
    fun rowSizes(): FloatArray? = null

    /** The 1-based source [row]; an empty row when the file has none there. zh-CN: 1 基源行 [row]; 文件中没有该行时为空行. */
    fun row(row: Int): GridRow

    /**
     * Source [row] with values and texts only (no paints, links, comments or conditional formats), for sorting,
     * searching and `select` events.
     * zh-CN: 只含值与文本的源行 [row] (不含绘制方式, 链接, 批注与条件格式), 用于排序, 搜索与 `select` 事件.
     */
    fun plainRow(row: Int): GridRow = row(row)

    /** Reads the next page; true when rows were added. zh-CN: 读取下一页; 增加了行时返回 true. */
    fun loadMore(): Boolean = false

    /**
     * True when the rows are read in pages and only some of them stay in memory (paged sheets); searching then finds
     * matches one by one without counting them (roadmap D175).
     * zh-CN: 行按页读取且只有部分留在内存中时为 true (分页工作表); 此时搜索逐个查找匹配项, 不统计总数 (路线图 D175).
     */
    val paged: Boolean get() = false

    /**
     * Empty rows and columns for typing follow the used range (an editable workbook, roadmap P12.5).
     * zh-CN: 已用范围之后跟着供输入的空行与空列 (可编辑的工作簿, 路线图 P12.5).
     */
    val padded: Boolean get() = false

    /**
     * Reads up to source [row] (a paged sheet reads its pages); false when the sheet has no such row.
     * zh-CN: 读取到源行 [row] 为止 (分页工作表读取其页); 工作表没有该行时返回 false.
     */
    fun reach(row: Int): Boolean {
        while (rowCount < row && !complete) {
            if (!loadMore() && !complete) break
        }
        return row <= rowCount
    }

    /**
     * Work that may wait until the first rows are shown (the freeze panes of a streamed sheet); true when the frame
     * changes.
     * zh-CN: 可以等首批行显示之后再做的工作 (流式工作表的冻结窗格); 帧发生变化时返回 true.
     */
    fun lateLayout(): Boolean = false

    /**
     * The pictures and charts of the sheet in drawing order (roadmap D250); paged sheets and memory tables have none.
     * zh-CN: 工作表的图片与图表, 按绘制顺序排列 (路线图 D250); 分页工作表与内存表没有.
     */
    fun floats(): List<SheetFloat> = emptyList()

    /** The data of the picture [float] of [floats], or null. zh-CN: [floats] 中图片 [float] 的数据, 或 null. */
    fun pictureData(float: SheetFloat): ByteArray? = null

    override fun close() = Unit

    companion object {

        /** 15 points. zh-CN: 15 磅. */
        const val DEFAULT_ROW_HEIGHT = 20f

        /** Excel's 8.43 characters (64 pixels at 96 dpi). zh-CN: Excel 的 8.43 字符 (96 dpi 下 64 像素). */
        const val DEFAULT_COLUMN_WIDTH = 64f

        /** Points to dp, taking dp as pixels at 96 dpi. zh-CN: 磅换算为 dp, 把 dp 视为 96 dpi 的像素. */
        const val DP_PER_POINT = 4f / 3f

    }

}

/** An opened document: a workbook, a csv file or a memory table. zh-CN: 已打开的文档: 工作簿, csv 文件或内存表. */
internal interface ViewerSource : Closeable {

    val sheets: List<ViewerSheet>

    val limits: SheetLimits

    /** True for a script's memory table, which can only be saved as a new file. zh-CN: 脚本的内存表为 true, 只能另存为新文件. */
    val memory: Boolean get() = false

    /** The format of the file (`xlsx`, `csv`, ...); null for a memory table. zh-CN: 文件的格式 (`xlsx`, `csv` 等); 内存表为 null. */
    val format: String? get() = null

    fun open(sheet: ViewerSheet): SheetContent

}

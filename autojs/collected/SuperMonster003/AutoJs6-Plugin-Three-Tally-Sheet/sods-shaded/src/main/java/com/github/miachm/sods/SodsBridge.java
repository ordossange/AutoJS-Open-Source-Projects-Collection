package com.github.miachm.sods;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLStreamWriter;
import javax.xml.stream.XMLInputFactory;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * Package level access the Tally ODS bridge needs from SODS 1.10.1 (roadmap D244, D273). This class is not part of SODS:
 * it lives in the SODS package of sods-shaded only to reach members SODS keeps package private.
 * <ul>
 *     <li>The cells, rows and columns of a sheet in one pass ({@link #visitCells}, {@link #visitRows},
 *     {@link #visitColumns}): the public getters walk the row or column list from the top on every call, so reading a
 *     sheet row by row through them costs time quadratic in its rows.</li>
 *     <li>Building the rows and columns of a new sheet in one pass ({@link SheetBuilder}), for the same reason.</li>
 *     <li>The raw condition of a conditional format, and a conditional format built from one (`style:condition`).</li>
 *     <li>Chart objects whose content.xml and styles.xml the caller writes ({@link ChartObject}).</li>
 *     <li>Decrypting an encrypted package to a plain one, and encrypting a plain package entry by entry with the
 *     algorithm SODS writes (AES-256-CBC, PBKDF2 with 100,000 iterations, SHA-256 start key), without going through the
 *     SODS model: no content is lost on the way, pictures included.</li>
 *     <li>The exact number of an `office:value` ({@link #xsdDouble}).</li>
 * </ul>
 * zh-CN: Tally ODS 桥需要从 SODS 1.10.1 取得的包级访问 (路线图 D244, D273). 本类不属于 SODS: 放在 sods-shaded 的 SODS 包里, 只是为了访问
 * SODS 保持包私有的成员. 内容: 一次遍历取出工作表的单元格, 行与列 ({@link #visitCells}, {@link #visitRows}, {@link #visitColumns}; 公开的取值方法每次都从
 * 行或列列表开头遍历, 经它们逐行读取整张表的耗时与行数的平方成正比); 出于同样原因, 一次性构建新工作表的行与列 ({@link SheetBuilder}); 条件格式的原始条件, 以及由原始条件 (`style:condition`) 构建条件格式; content.xml 与 styles.xml 由调用方写出的图表对象 ({@link ChartObject}); 把加密包解密为明文包, 以及按 SODS
 * 写出的算法 (AES-256-CBC, PBKDF2 100,000 次, SHA-256 起始密钥) 逐条目加密明文包. 加解密不经 SODS 模型, 途中不丢任何内容 (含图片); `office:value` 的精确数值 ({@link #xsdDouble}).
 */
public final class SodsBridge {

    private static final String MANIFEST_PATH = "META-INF/manifest.xml";
    private static final String MIMETYPE_PATH = "mimetype";
    private static final String ENCRYPTED_PACKAGE = "encrypted-package";
    private static final String MANIFEST_NS = "urn:oasis:names:tc:opendocument:xmlns:manifest:1.0";

    private SodsBridge() {
    }

    /**
     * Receives the cells of a sheet in row order. zh-CN: 按行序接收工作表的单元格.
     */
    public interface CellVisitor {

        /**
         * One cell holding a value, a formula, a comment or a style other than the default, or starting a merge;
         * [style] is null for the default style, [mergeRows] / [mergeColumns] are the size of the merge the cell
         * starts and 0 when it starts none. The covered cells of a merge are not reported. Rows and columns count from 0.
         * zh-CN: 一个含值, 公式, 批注或非默认样式, 或作为合并起点的单元格; 默认样式时 [style] 为 null, [mergeRows] / [mergeColumns] 为以该单元格
         * 为起点的合并的大小, 不是起点时为 0. 合并中被覆盖的单元格不报告. 行列从 0 起.
         */
        void cell(int row, int column, Object value, String formula, Style style, OfficeAnnotation annotation, int mergeRows, int mergeColumns);

    }

    /**
     * Visits the cells of [sheet] within its first [numRows] rows and [numColumns] columns in one pass over the row list.
     * The [Style] handed to the visitor is the stored one, not a copy: it must not be changed.
     * zh-CN: 一次遍历行列表, 访问 [sheet] 前 [numRows] 行, 前 [numColumns] 列内的单元格. 交给访问器的 [Style] 是存储的对象而非副本, 不得修改.
     */
    public static void visitCells(Sheet sheet, int numRows, int numColumns, CellVisitor visitor) {
        if (numRows <= 0 || numColumns <= 0) return;
        sheet.iterateCellsSequentially(0, numRows, 0, numColumns, (cell, row, column) -> {
            int mergeRows = 0;
            int mergeColumns = 0;
            GroupCell group = cell.getGroup();
            if (group != null) {
                if (group.getCord().getX() != row || group.getCord().getY() != column) return;
                mergeRows = group.getLength().getX();
                mergeColumns = group.getLength().getY();
            }
            Style style = cell.peekStyle();
            if (style == Style.default_style) style = null;
            Object value = cell.getValue();
            String formula = cell.getFormula();
            OfficeAnnotation annotation = cell.getAnnotation();
            if (value == null && formula == null && annotation == null && style == null && mergeRows == 0) return;
            visitor.cell(row, column, value, formula, style, annotation, mergeRows, mergeColumns);
        });
    }

    /** Receives runs of rows or columns sharing their properties. zh-CN: 接收属性相同的连续行或列. */
    public interface LineVisitor {

        /**
         * [count] rows or columns from [first] (from 0); [size] is the height or width in millimetres, null when not
         * set; [style] is the default cell style of a column, null for rows and for the default style.
         * zh-CN: 从 [first] (从 0 起) 开始的 [count] 行或列; [size] 为行高或列宽 (毫米), 未设置时为 null; [style] 为列的默认单元格样式, 行与默认样式时为 null.
         */
        void line(int first, int count, Double size, boolean hidden, Style style);

    }

    /** Visits the rows of [sheet] within its first [numRows] in one pass. zh-CN: 一次遍历访问 [sheet] 前 [numRows] 行. */
    public static void visitRows(Sheet sheet, int numRows, LineVisitor visitor) {
        int first = 0;
        for (Row row : sheet.getRowsInternal()) {
            if (first >= numRows) break;
            int count = Math.min(row.num_repeated, numRows - first);
            visitor.line(first, count, row.row_style.getHeight(), row.row_style.isHidden(), null);
            first += row.num_repeated;
        }
    }

    /** Visits the columns of [sheet] within its first [numColumns] in one pass. zh-CN: 一次遍历访问 [sheet] 前 [numColumns] 列. */
    public static void visitColumns(Sheet sheet, int numColumns, LineVisitor visitor) {
        int first = 0;
        for (Column column : sheet.getColumnsInternal()) {
            if (first >= numColumns) break;
            int count = Math.min(column.num_repeated, numColumns - first);
            Style style = column.column_style.getDefaultCellStyleDangerous();
            visitor.line(first, count, column.column_style.getWidth(), column.column_style.isHidden(), style == Style.default_style ? null : style);
            first += column.num_repeated;
        }
    }

    /**
     * Builds the rows and columns of a new sheet in one pass, for the ods export (roadmap P7.2, D273). The public setters
     * of SODS walk the row and column lists from the top on every call and split repeated rows and cells as they go, so
     * filling a sheet cell by cell through them costs time quadratic in its size, and every cell is a separate object
     * until the save merges equal neighbours again with a quadratic {@code ArrayList.remove}.
     * <p>
     * Merges are declared first ({@link #merge}); rows then come in increasing order ({@link #row}), each with its cells
     * in increasing columns ({@link #cell}, {@link #blank}); {@link #finish} ends the sheet. Columns and rows the caller
     * skips are default cells, the cells of a merge are made as needed (its first cell, the anchor, takes the content
     * given for it; the others are covered and drop what is given for them), and equal neighbours without a formula or
     * a comment become one repeated cell or row. The [Style] objects given are kept as they are and shared between
     * cells: they must not change afterwards.
     * <p>
     * zh-CN: 为 ods 导出一次性构建新工作表的行与列 (路线图 P7.2, D273). SODS 的公开设置方法每次都从行或列列表开头遍历, 并在途中拆分重复的行与单元格,
     * 经它们逐个单元格填充整张表的耗时与表的大小的平方成正比, 而且保存时才用平方级的 {@code ArrayList.remove} 把相等的相邻项重新合并, 在此之前每个单元格都是单独的对象.
     * 先声明合并区域 ({@link #merge}); 然后按递增顺序给出行 ({@link #row}), 每行的单元格按列递增 ({@link #cell}, {@link #blank}); {@link #finish}
     * 结束工作表. 调用方跳过的行与列为默认单元格; 合并区域的单元格按需生成 (首个单元格即锚点取得给它的内容, 其余为被覆盖单元格, 丢弃给它们的内容);
     * 没有公式与批注的相等相邻项合并为一个重复的单元格或行. 传入的 [Style] 对象原样保存并由多个单元格共享, 之后不得修改.
     */
    public static final class SheetBuilder {

        private final Sheet sheet;
        private final int numColumns;
        private final List<Row> built = new ArrayList<>();
        private final List<Column> columnRuns = new ArrayList<>();
        private final List<Merge> merges = new ArrayList<>();
        private final List<Merge> active = new ArrayList<>();
        private int columnsDefined;
        private int nextMerge;
        private int droppedMerges;
        private int total;
        private boolean started;
        private boolean finished;
        private Row row;
        private int rowIndex = -1;
        private Merge[] rowMerges = new Merge[0];
        private int mergeCursor;
        private int column;
        private Cell last;
        private Object lastValue;
        private Style lastStyle;

        /**
         * [sheet] must be new and hold no rows, as {@code new Sheet(name, 0, columns)} makes it; its columns are the width
         * of every row. zh-CN: [sheet] 必须是新建且没有行的工作表 (如 {@code new Sheet(name, 0, columns)}); 它的列数即每行的宽度.
         */
        public SheetBuilder(Sheet sheet) {
            if (sheet.getMaxRows() != 0 || !sheet.rows.isEmpty()) throw new IllegalArgumentException("the sheet must hold no rows");
            this.sheet = sheet;
            this.numColumns = sheet.getMaxColumns();
        }

        /**
         * Declares a merge of [numRows] x [numColumns] cells from [firstRow], [firstColumn] (from 0), before the first row.
         * A merge overlapping one declared before it is dropped and counted by {@link #droppedMerges}.
         * zh-CN: 在第一行之前声明从 [firstRow], [firstColumn] (从 0 起) 开始的 [numRows] x [numColumns] 合并区域. 与之前声明的合并区域重叠的会被丢弃,
         * 并计入 {@link #droppedMerges}.
         */
        public void merge(int firstRow, int firstColumn, int numRows, int numColumns) {
            if (started) throw new IllegalStateException("merges come before the first row");
            if (firstRow < 0 || firstColumn < 0 || numRows < 1 || numColumns < 1 || (long) numRows * numColumns < 2)
                throw new IllegalArgumentException("not a merge: " + firstRow + ", " + firstColumn + ", " + numRows + " x " + numColumns);
            if ((long) firstColumn + numColumns > this.numColumns)
                throw new IllegalArgumentException("the merge passes the " + this.numColumns + " columns of the sheet");
            merges.add(new Merge(firstRow, firstColumn, numRows, numColumns));
        }

        /**
         * Starts row [index] (from 0, greater than the rows before it) with a height in millimetres (null for the default)
         * and its hidden flag. zh-CN: 开始第 [index] 行 (从 0 起, 大于之前的行), 行高单位为毫米 (null 为默认), 以及是否隐藏.
         */
        public void row(int index, Double height, boolean hidden) {
            if (finished) throw new IllegalStateException("the sheet is finished");
            start();
            if (index < total || (row != null && index <= rowIndex))
                throw new IllegalArgumentException("row " + index + " does not follow row " + Math.max(rowIndex, total - 1));
            closeRow();
            gapTo(index);
            openRow(index, height, hidden);
        }

        /**
         * Adds a cell of the current row at [column] (greater than the columns before it); [style] null is the default
         * style. Returns false when the cell is covered by a merge, which drops what is given for it.
         * zh-CN: 在当前行的第 [column] 列 (大于之前的列) 添加单元格; [style] 为 null 时为默认样式. 单元格被合并区域覆盖时返回 false, 给它的内容被丢弃.
         */
        public boolean cell(int column, Object value, String formula, Style style, OfficeAnnotation annotation) {
            checkColumn(column);
            advance(column, null);
            Merge merge = mergeAt(column);
            if (merge != null && merge.firstColumn <= column) {
                boolean anchor = rowIndex == merge.firstRow && column == merge.firstColumn;
                if (anchor) emitMerged(merge, value, formula, style, annotation);
                else emitMerged(merge, null, null, null, null);
                return anchor;
            }
            if (formula == null && annotation == null) {
                appendSimple(value, style, 1);
            } else {
                Cell cell = new Cell();
                cell.fill(value, formula, style, annotation);
                row.cells.add(cell);
                last = null;
                this.column++;
            }
            return true;
        }

        /**
         * Adds [count] empty cells with [style] to the current row from [column] (greater than the columns before it),
         * clipped to the columns of the sheet. zh-CN: 从第 [column] 列 (大于之前的列) 起为当前行添加 [count] 个带 [style] 的空单元格, 截至工作表的列数.
         */
        public void blank(int column, int count, Style style) {
            checkColumn(column);
            advance(column, null);
            advance((int) Math.min((long) column + Math.max(count, 0), numColumns), style);
        }

        /**
         * Adds a run of [count] columns after those added before, with a width in millimetres (null for the default), the
         * hidden flag and a default cell style (null for the default). Columns not added keep the defaults.
         * zh-CN: 在之前添加的列之后添加 [count] 列, 列宽单位为毫米 (null 为默认), 以及是否隐藏与默认单元格样式 (null 为默认). 未添加的列保持默认.
         */
        public void columns(int count, Double width, boolean hidden, Style defaultStyle) {
            if (finished) throw new IllegalStateException("the sheet is finished");
            if (count < 1 || (long) columnsDefined + count > numColumns)
                throw new IllegalArgumentException("the columns pass the " + numColumns + " columns of the sheet");
            Column run = new Column();
            run.num_repeated = count;
            run.column_style.setWidth(width);
            run.column_style.setHidden(hidden);
            if (defaultStyle != null) run.column_style.setDefaultCellStyle(defaultStyle);
            columnRuns.add(run);
            columnsDefined += count;
        }

        /**
         * Ends the sheet: the rows of merges reaching past the last row are added, and the rows and columns go into the
         * sheet. zh-CN: 结束工作表: 补上延伸到最后一行之后的合并区域所在的行, 并把行与列放入工作表.
         */
        public void finish() {
            if (finished) return;
            start();
            closeRow();
            int end = total;
            for (Merge merge : merges) end = Math.max(end, merge.lastRow + 1);
            gapTo(end);
            sheet.appendRows(total);
            sheet.rows.clear();
            sheet.rows.addAll(built);
            if (!columnRuns.isEmpty()) {
                if (columnsDefined < numColumns) {
                    Column rest = new Column();
                    rest.num_repeated = numColumns - columnsDefined;
                    columnRuns.add(rest);
                }
                sheet.columns.clear();
                sheet.columns.addAll(columnRuns);
            }
            finished = true;
        }

        /** The merges dropped for overlapping others. zh-CN: 因与其他合并区域重叠而丢弃的合并区域数. */
        public int droppedMerges() {
            return droppedMerges;
        }

        private void start() {
            if (started) return;
            started = true;
            Collections.sort(merges, (a, b) -> a.firstRow != b.firstRow ? Integer.compare(a.firstRow, b.firstRow) : Integer.compare(a.firstColumn, b.firstColumn));
        }

        private void checkColumn(int column) {
            if (row == null) throw new IllegalStateException("no row is open");
            if (column < this.column || column >= numColumns)
                throw new IllegalArgumentException("column " + column + " is out of order or past the " + numColumns + " columns of the sheet");
        }

        private void openRow(int index, Double height, boolean hidden) {
            row = new Row();
            if (height != null) row.row_style.setHeight(height);
            row.row_style.setHidden(hidden);
            rowIndex = index;
            column = 0;
            last = null;
            final int current = index;
            active.removeIf(merge -> merge.lastRow < current);
            while (nextMerge < merges.size() && merges.get(nextMerge).firstRow <= index) {
                Merge merge = merges.get(nextMerge++);
                if (merge.firstRow < index || overlapsActive(merge)) {
                    droppedMerges++;
                    continue;
                }
                active.add(merge);
            }
            rowMerges = active.toArray(new Merge[0]);
            Arrays.sort(rowMerges, (a, b) -> Integer.compare(a.firstColumn, b.firstColumn));
            mergeCursor = 0;
        }

        private boolean overlapsActive(Merge merge) {
            for (Merge other : active) {
                if (merge.firstColumn <= other.lastColumn && other.firstColumn <= merge.lastColumn) return true;
            }
            return false;
        }

        private void closeRow() {
            if (row == null) return;
            advance(numColumns, null);
            addRow(row, 1);
            row = null;
        }

        private void gapTo(int target) {
            while (total < target) {
                final int current = total;
                active.removeIf(merge -> merge.lastRow < current);
                int nextFirst = nextMerge < merges.size() ? merges.get(nextMerge).firstRow : Integer.MAX_VALUE;
                if (active.isEmpty() && nextFirst > current) {
                    int end = Math.min(target, nextFirst);
                    Row gap = new Row();
                    if (numColumns > 0) {
                        Cell cell = new Cell();
                        cell.num_repeated = numColumns;
                        gap.cells.add(cell);
                    }
                    addRow(gap, end - current);
                } else {
                    openRow(current, null, false);
                    closeRow();
                }
            }
        }

        private void addRow(Row next, int count) {
            next.num_repeated = count;
            Row previous = built.isEmpty() ? null : built.get(built.size() - 1);
            if (previous != null && previous.equals(next)) previous.num_repeated += count;
            else built.add(next);
            total += count;
        }

        private void advance(int target, Style style) {
            while (column < target) {
                Merge merge = mergeAt(column);
                if (merge != null && merge.firstColumn <= column) {
                    emitMerged(merge, null, null, style, null);
                } else {
                    int end = merge == null ? target : Math.min(target, merge.firstColumn);
                    appendSimple(null, style, end - column);
                }
            }
        }

        private Merge mergeAt(int column) {
            while (mergeCursor < rowMerges.length && rowMerges[mergeCursor].lastColumn < column) mergeCursor++;
            return mergeCursor < rowMerges.length ? rowMerges[mergeCursor] : null;
        }

        private void emitMerged(Merge merge, Object value, String formula, Style style, OfficeAnnotation annotation) {
            Cell cell = new Cell();
            if (rowIndex == merge.firstRow && column == merge.firstColumn) {
                cell.fill(value, formula, style, annotation);
                merge.group = new GroupCell(new Vector(merge.firstRow, merge.firstColumn), new Vector(merge.numRows, merge.numColumns), cell);
            } else if (merge.group == null) {
                throw new IllegalStateException("the anchor of a merge is missing");
            }
            cell.setGroup(merge.group);
            row.cells.add(cell);
            last = null;
            column++;
        }

        private void appendSimple(Object value, Style style, int count) {
            if (last != null && lastStyle == style && Objects.equals(lastValue, value)) {
                last.num_repeated += count;
            } else {
                Cell cell = new Cell();
                cell.fill(value, null, style, null);
                cell.num_repeated = count;
                row.cells.add(cell);
                last = cell;
                lastValue = value;
                lastStyle = style;
            }
            column += count;
        }

        private static final class Merge {
            final int firstRow;
            final int firstColumn;
            final int numRows;
            final int numColumns;
            final int lastRow;
            final int lastColumn;
            GroupCell group;

            Merge(int firstRow, int firstColumn, int numRows, int numColumns) {
                this.firstRow = firstRow;
                this.firstColumn = firstColumn;
                this.numRows = numRows;
                this.numColumns = numColumns;
                this.lastRow = (int) Math.min(Integer.MAX_VALUE, (long) firstRow + numRows - 1);
                this.lastColumn = firstColumn + numColumns - 1;
            }
        }

    }

    /** The `style:condition` text of [format]. zh-CN: [format] 的 `style:condition` 文本. */
    public static String rawCondition(ConditionalFormat format) {
        return format.getRawCondition();
    }

    /**
     * A conditional format applying [apply] when the `style:condition` text [rawCondition] holds.
     * zh-CN: 当 `style:condition` 文本 [rawCondition] 成立时应用 [apply] 的条件格式.
     */
    public static ConditionalFormat condition(Style apply, String rawCondition) {
        return condition(apply, rawCondition, null);
    }

    /**
     * A conditional format applying [apply] when [rawCondition] holds, its relative references counting from
     * [baseCellAddress] (such as {@code Sheet1.B2}; null for none, D278).
     * zh-CN: 当 [rawCondition] 成立时应用 [apply] 的条件格式, 其相对引用以 [baseCellAddress] 为基准 (例如 {@code Sheet1.B2}; null 表示没有, D278).
     */
    public static ConditionalFormat condition(Style apply, String rawCondition, String baseCellAddress) {
        if (rawCondition == null || rawCondition.isEmpty()) throw new IllegalArgumentException("the condition is empty");
        return new ConditionalFormat(apply, rawCondition, baseCellAddress);
    }

    /** The base cell of the relative references of [format], or null. zh-CN: [format] 中相对引用的基准单元格, 或 null. */
    public static String baseCellAddress(ConditionalFormat format) {
        return format.getBaseCellAddress();
    }

    /**
     * A chart object whose parts the caller has written (roadmap P7.6): added to a sheet with {@link Sheet#addChart}, SODS
     * writes its frame (in the {@code table:shapes} of the sheet, at {@link Chart#getX} and {@link Chart#getY}), its
     * manifest entries and its meta.xml as for any chart, while {@link OdsWritter} stores {@link #content} and
     * {@link #styles} as its content.xml and styles.xml. The chart model of SODS has no stacking, bar direction, point
     * colors, secondary axes or combined plots.
     * zh-CN: 部件由调用方写好的图表对象 (路线图 P7.6): 经 {@link Sheet#addChart} 加到工作表后, SODS 像对待任何图表一样写出它的框
     * (在工作表的 {@code table:shapes} 中, 位于 {@link Chart#getX} 与 {@link Chart#getY}), 清单条目与 meta.xml, 而 {@link OdsWritter} 把
     * {@link #content} 与 {@link #styles} 存为它的 content.xml 与 styles.xml. SODS 的图表模型没有堆叠, 条形方向, 数据点颜色, 次坐标轴与组合绘图.
     */
    public static final class ChartObject extends Chart {

        private final byte[] content;
        private final byte[] styles;

        public ChartObject(byte[] content, byte[] styles) {
            this.content = Objects.requireNonNull(content, "content");
            this.styles = Objects.requireNonNull(styles, "styles");
            // SODS still builds (and drops) its own parts of the object; a bar chart without series is the smallest.
            // zh-CN: SODS 仍会生成 (并丢弃) 该对象自己的部件; 没有系列的条形图最小.
            setType("bar");
        }

        byte[] content() {
            return content;
        }

        byte[] styles() {
            return styles;
        }

    }

    /** An `xsd:double` without `INF` and `NaN`. zh-CN: 不含 `INF` 与 `NaN` 的 `xsd:double`. */
    private static final Pattern XSD_DOUBLE = Pattern.compile("[+-]?([0-9]+([.][0-9]*)?|[.][0-9]+)([eE][+-]?[0-9]+)?");

    /**
     * The number of an `office:value` written as an `xsd:double` (roadmap P7.4), null for any other text. SODS parses
     * the attribute with a US number format, which stops at the exponent: `1E+20` reads as 1. The sheet parser and the
     * streaming reader of the plugin both read the value here first and fall back to the number format.
     * zh-CN: 以 `xsd:double` 写出的 `office:value` 的数值 (路线图 P7.4), 其他文本为 null. SODS 用美式数字格式解析该属性, 遇到指数即停止:
     * `1E+20` 读成 1. 工作表解析器与插件的流式读取器都先在这里读取数值, 再回落到数字格式.
     */
    public static Double xsdDouble(String text) {
        if (text == null) return null;
        String trimmed = text.trim();
        if (!XSD_DOUBLE.matcher(trimmed).matches()) return null;
        try {
            return Double.parseDouble(trimmed);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * Whether the package of [file] holds encrypted entries or an encrypted package.
     * zh-CN: [file] 的包是否含加密条目或加密包.
     */
    public static boolean isEncrypted(File file) throws IOException {
        Map<String, byte[]> entries = ZipPackageReader.readAll(file);
        byte[] manifest = entries.get(MANIFEST_PATH);
        return manifest != null && ManifestParser.parse(manifest).hasEncryptedEntries();
    }

    /**
     * Writes the decrypted package of [source] to [target]. A missing or wrong password throws
     * [WrongPasswordException], an algorithm SODS cannot decrypt [OperationNotSupportedException] naming it.
     * zh-CN: 把 [source] 解密后的包写到 [target]. 缺少或错误的密码抛 [WrongPasswordException], SODS 无法解密的算法抛
     * [OperationNotSupportedException] 并写明算法名.
     */
    public static void decryptPackage(File source, String password, File target) throws IOException {
        Map<String, byte[]> entries = ZipPackageReader.readAll(source);
        byte[] manifestBytes = entries.get(MANIFEST_PATH);
        if (manifestBytes == null) throw new NotAnOdsException("The package has no " + MANIFEST_PATH);
        ManifestParser manifest = ManifestParser.parse(manifestBytes);
        if (manifest.hasEncryptedEntries() && (password == null || password.isEmpty())) {
            throw new WrongPasswordException("Document is password protected");
        }
        if (manifest.hasEncryptedPackage()) {
            byte[] encryptedPackage = entries.get(ENCRYPTED_PACKAGE);
            if (encryptedPackage == null) throw new NotAnOdsException("Encrypted package entry not found");
            entries = ZipPackageReader.readAll(new ByteArrayInputStream(
                    OdfEncryption.decryptEncryptedPackage(encryptedPackage, manifest.getEncryptedPackageMetadata(), password)));
            manifestBytes = entries.get(MANIFEST_PATH);
            if (manifestBytes == null) throw new NotAnOdsException("The encrypted package has no " + MANIFEST_PATH);
            manifest = ManifestParser.parse(manifestBytes);
        }
        Map<String, byte[]> plain = new LinkedHashMap<>();
        for (Map.Entry<String, byte[]> entry : entries.entrySet()) {
            String path = entry.getKey();
            byte[] data = entry.getValue();
            if (manifest.isEncrypted(path)) data = OdfEncryption.decrypt(data, manifest.get(path), password);
            plain.put(path, data);
        }
        plain.put(MANIFEST_PATH, rewriteManifest(manifestBytes, Collections.<String, OdfEncryptionMetadata>emptyMap(), plain.keySet()));
        writePackage(plain, Collections.<String>emptySet(), target);
    }

    /**
     * Writes [source], a plain package, to [target] with every entry but `mimetype` and `META-INF/` encrypted with
     * [password] (ODF 1.2: AES-256-CBC, PBKDF2 with 100,000 iterations, SHA-256 start key, as SODS writes).
     * zh-CN: 把明文包 [source] 写到 [target], 除 `mimetype` 与 `META-INF/` 外的每个条目都用 [password] 加密 (ODF 1.2: AES-256-CBC,
     * PBKDF2 100,000 次, SHA-256 起始密钥, 与 SODS 写出的相同).
     */
    public static void encryptPackage(File source, String password, File target) throws IOException {
        if (password == null || password.isEmpty()) throw new IllegalArgumentException("the password is empty");
        Map<String, byte[]> entries = ZipPackageReader.readAll(source);
        byte[] manifestBytes = entries.get(MANIFEST_PATH);
        if (manifestBytes == null) throw new NotAnOdsException("The package has no " + MANIFEST_PATH);
        if (ManifestParser.parse(manifestBytes).hasEncryptedEntries()) throw new IllegalArgumentException("the package is already encrypted");
        Map<String, OdfEncryptionMetadata> metadata = new HashMap<>();
        Set<String> stored = new HashSet<>();
        Map<String, byte[]> out = new LinkedHashMap<>();
        for (Map.Entry<String, byte[]> entry : entries.entrySet()) {
            String path = entry.getKey();
            byte[] data = entry.getValue();
            if (path.endsWith("/") || path.equals(MIMETYPE_PATH) || path.startsWith("META-INF/")) {
                out.put(path, data);
                continue;
            }
            OdfEncryption.EncryptResult result = OdfEncryption.encrypt(data, password);
            metadata.put(path, result.metadata);
            stored.add(path);
            out.put(path, result.ciphertext);
        }
        out.put(MANIFEST_PATH, rewriteManifest(manifestBytes, metadata, out.keySet()));
        writePackage(out, stored, target);
    }

    /**
     * The manifest without encryption data, then with [metadata] for the encrypted entries; entries of [paths] the
     * manifest misses are added, and empty media types of pictures are filled in (LibreOffice skips an encrypted entry
     * whose media type is empty).
     * zh-CN: 去掉加密数据后的清单, 再为加密条目写入 [metadata]; 补上清单缺少的 [paths] 条目, 并补全图片为空的媒体类型 (LibreOffice
     * 会跳过媒体类型为空的加密条目).
     */
    private static byte[] rewriteManifest(byte[] manifest, Map<String, OdfEncryptionMetadata> metadata, Set<String> paths) throws IOException {
        List<String[]> fileEntries = new ArrayList<>();
        String version = null;
        try {
            XMLStreamReader reader = XMLInputFactory.newInstance().createXMLStreamReader(new ByteArrayInputStream(manifest));
            while (reader.hasNext()) {
                if (reader.next() != XMLStreamReader.START_ELEMENT || !MANIFEST_NS.equals(reader.getNamespaceURI())) continue;
                String local = reader.getLocalName();
                if (local.equals("manifest")) {
                    version = reader.getAttributeValue(MANIFEST_NS, "version");
                } else if (local.equals("file-entry")) {
                    fileEntries.add(new String[]{
                            reader.getAttributeValue(MANIFEST_NS, "full-path"),
                            reader.getAttributeValue(MANIFEST_NS, "media-type"),
                            reader.getAttributeValue(MANIFEST_NS, "version"),
                    });
                }
            }
            reader.close();
        } catch (XMLStreamException e) {
            throw new NotAnOdsException(e);
        }
        Set<String> listed = new HashSet<>();
        for (String[] entry : fileEntries) listed.add(entry[0]);
        for (String path : paths) {
            if (!listed.contains(path) && !path.equals(MIMETYPE_PATH) && !path.equals(MANIFEST_PATH) && !path.endsWith("/")) {
                fileEntries.add(new String[]{path, null, null});
            }
        }
        try {
            ByteArrayOutputStream output = new ByteArrayOutputStream(4096);
            XMLStreamWriter out = XMLOutputFactory.newInstance().createXMLStreamWriter(new OutputStreamWriter(output, "utf-8"));
            out.writeStartDocument("UTF-8", "1.0");
            out.setPrefix("manifest", MANIFEST_NS);
            out.writeStartElement(MANIFEST_NS, "manifest");
            out.writeNamespace("manifest", MANIFEST_NS);
            out.writeAttribute(MANIFEST_NS, "version", version != null ? version : "1.2");
            for (String[] entry : fileEntries) {
                String path = entry[0];
                if (path == null || (!path.equals("/") && !path.endsWith("/") && !paths.contains(path))) continue;
                out.writeStartElement(MANIFEST_NS, "file-entry");
                out.writeAttribute(MANIFEST_NS, "full-path", path);
                out.writeAttribute(MANIFEST_NS, "media-type", mediaType(path, entry[1]));
                if (entry[2] != null) out.writeAttribute(MANIFEST_NS, "version", entry[2]);
                OdfEncryptionMetadata meta = metadata.get(path);
                if (meta != null) {
                    out.writeAttribute(MANIFEST_NS, "size", String.valueOf(meta.originalSize));
                    ManifestWriter.writeEncryptionData(out, meta);
                }
                out.writeEndElement();
            }
            out.writeEndElement();
            out.writeEndDocument();
            out.close();
            return output.toByteArray();
        } catch (XMLStreamException e) {
            throw new GenerateOdsException(e);
        }
    }

    private static String mediaType(String path, String declared) {
        if (declared != null && !declared.isEmpty()) return declared;
        String lower = path.toLowerCase(java.util.Locale.ROOT);
        if (lower.endsWith(".xml")) return "text/xml";
        if (lower.endsWith(".png")) return "image/png";
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) return "image/jpeg";
        if (lower.endsWith(".gif")) return "image/gif";
        if (lower.endsWith(".svg")) return "image/svg+xml";
        if (lower.endsWith(".webp")) return "image/webp";
        if (lower.endsWith(".bmp")) return "image/bmp";
        return declared != null ? declared : "";
    }

    /** `mimetype` first and stored, [stored] entries stored, the rest deflated. zh-CN: `mimetype` 在首位且不压缩, [stored] 中的条目不压缩, 其余压缩. */
    private static void writePackage(Map<String, byte[]> entries, Set<String> stored, File target) throws IOException {
        OutputStream file = new BufferedOutputStream(new FileOutputStream(target));
        try {
            ZipOutputStream zip = new ZipOutputStream(file);
            byte[] mimetype = entries.get(MIMETYPE_PATH);
            if (mimetype != null) put(zip, MIMETYPE_PATH, mimetype, true);
            for (Map.Entry<String, byte[]> entry : entries.entrySet()) {
                String path = entry.getKey();
                if (path.equals(MIMETYPE_PATH) || path.equals(ENCRYPTED_PACKAGE)) continue;
                put(zip, path, entry.getValue(), stored.contains(path));
            }
            zip.finish();
            zip.flush();
        } finally {
            file.close();
        }
    }

    private static void put(ZipOutputStream zip, String path, byte[] data, boolean store) throws IOException {
        ZipEntry entry = new ZipEntry(path);
        if (store) {
            CRC32 crc = new CRC32();
            crc.update(data);
            entry.setMethod(ZipEntry.STORED);
            entry.setSize(data.length);
            entry.setCompressedSize(data.length);
            entry.setCrc(crc.getValue());
        }
        zip.putNextEntry(entry);
        zip.write(data);
        zip.closeEntry();
    }
}

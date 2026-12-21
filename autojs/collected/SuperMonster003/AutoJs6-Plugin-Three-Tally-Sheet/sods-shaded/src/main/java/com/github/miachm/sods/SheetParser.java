package com.github.miachm.sods;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.*;

/**
 * Replacement of the SODS 1.10.1 class of the same name (roadmap D244, D273).
 * <p>
 * The original parser dropped a row group repeated more than 10,000 times and a cell group repeated more than 10,000
 * times without keeping their place, so the rows and cells after them moved up or left: a sheet with data in row 1 and
 * row 20,000 (LibreOffice writes the empty rows between as one repeated row) read the second row as row 2. This version
 * keeps such a row group pending and appends it (one compressed row group) before the next row, so a trailing group is
 * still never appended; a skipped cell group still advances the column.
 * <p>
 * A run of cells without a style of their own (one cell element repeated over several columns) took the default cell
 * style of its first column for all of it, so the default style of one column (a fill, say) spread to the columns after
 * it. This version applies the default style of each column, and that of the row where a column has none.
 * <p>
 * Number, percentage and currency cells read their `office:value` with a US number format, which stops at an exponent:
 * `1E+20` read as 1 and `1.5E-3` as 1.5. This version reads an `xsd:double` exactly ({@link SodsBridge#xsdDouble}, roadmap
 * P7.4) and keeps the number format for any other text. A percentage or currency cell without an `office:value` threw a
 * NullPointerException, so a full load failed on the file; it now holds the percentage or currency without a number, as
 * one whose value SODS cannot parse. Everything else is unchanged.
 * <p>
 * zh-CN: SODS 1.10.1 同名类的替换 (路线图 D244, D273). 原解析器丢弃重复超过 10,000 次的行组与单元格组时不保留其位置, 之后的行与
 * 单元格随之上移或左移: 第 1 行与第 20,000 行有数据的工作表 (LibreOffice 把中间的空行写成一个重复行) 会把第二行读成第 2 行.
 * 本版本把这样的行组挂起, 在下一行之前追加 (一个压缩的行组), 因此末尾的行组仍然从不追加; 跳过的单元格组仍推进列位置.
 * <p>
 * 没有自身样式的一组单元格 (一个单元格元素重复多列) 整组取其第一列的默认单元格样式, 某一列的默认样式 (例如填充) 因此蔓延到其后的列. 本版本按每一列的默认样式
 * 应用, 某列没有时取该行的默认样式.
 * <p>
 * 数字, 百分比与货币单元格用美式数字格式读取 `office:value`, 遇到指数即停止: `1E+20` 读成 1, `1.5E-3` 读成 1.5. 本版本精确读取 `xsd:double`
 * ({@link SodsBridge#xsdDouble}, 路线图 P7.4), 其他文本仍用数字格式. 没有 `office:value` 的百分比或货币单元格原来抛出 NullPointerException,
 * 整载因此失败; 现在它持有不带数值的百分比或货币, 与 SODS 无法解析其值时相同. 其余不变.
 */
class SheetParser {
    private static final int BUGGED_COUNT = 10 * 1000;
    private final Sheet sheet;
    private final StylesParser stylesParser;
    private final SpreadSheet spread;
    private final OdsOptionParameters options;
    private final ChartObjectRegistry chartObjectRegistry;
    private final ImageObjectRegistry imageObjectRegistry;
    /** Runs of columns with a default cell style, by first column. zh-CN: 带默认单元格样式的连续列, 以首列为键. */
    private final TreeMap<Integer, StyleRun> columnDefaultRuns = new TreeMap<>();
    private final Map<Integer, Style> rowDefaultStyles = new HashMap<>();
    private final Set<Pair<Vector, Vector>> groupCells = new HashSet<>();

    public SheetParser(Sheet sheet, StylesParser stylesParser, SpreadSheet spread, OdsOptionParameters options,
                       ChartObjectRegistry chartObjectRegistry, ImageObjectRegistry imageObjectRegistry) {
        this.sheet = sheet;
        this.stylesParser = stylesParser;
        this.spread = spread;
        this.options = options;
        this.chartObjectRegistry = chartObjectRegistry;
        this.imageObjectRegistry = imageObjectRegistry;
    }

    public void parseSheet(XmlReaderInstance reader) {
        logger().info("Parsing sheet: '" + sheet.getName() + "'");
        String tableStyleName = reader.getAttribValue("table:style-name");
        if (tableStyleName != null) setTableStyles(tableStyleName);

        String protectedSheet = reader.getAttribValue("table:protected");
        if (protectedSheet != null) {
            String algorithm = reader.getAttribValue("table:protection-key-digest-algorithm");
            if (algorithm == null) algorithm = "http://www.w3.org/2000/09/xmldsig#sha1";
            String protectedKey = reader.getAttribValue("table:protection-key");
            sheet.setRawPassword(protectedKey, algorithm);
        }

        String tabColorStr = reader.getAttribValue("table:tab-color");
        if (tabColorStr != null && !tabColorStr.isEmpty()) {
            try {
                sheet.setTabColor(new Color(tabColorStr));
            } catch (Exception e) {
                logger().warning("Invalid tab color value: " + tabColorStr);
            }
        }

        int rowCount = 0;
        groupCells.clear();
        // Row groups repeated more than BUGGED_COUNT times, appended before the next row: {count, hidden}.
        // zh-CN: 重复超过 BUGGED_COUNT 次的行组, 在下一行之前追加: {行数, 是否隐藏}.
        List<int[]> pendingRows = new ArrayList<>();

        while (reader.hasNext()) {
            XmlReaderInstance instance = reader.nextElement("table:table-column", "table:table-row", "draw:frame");
            if (instance == null) break;

            String styleName = instance.getAttribValue("table:default-cell-style-name");
            Style style = styleName != null ? stylesParser.getCellStyle(styleName) : null;

            if (instance.getTag().equals("table:table-column")) {
                parseColumnProperties(instance, style);
            } else if (instance.getTag().equals("draw:frame")) {
                parseDrawFrame(instance, null, null);
            } else if (instance.getTag().equals("table:table-row")) {
                int numRows = 1;
                String numRowsStr = instance.getAttribValue("table:number-rows-repeated");
                if (numRowsStr != null) {
                    try {
                        numRows = Integer.parseInt(numRowsStr);
                        if (numRows > BUGGED_COUNT) {
                            logger().info("Deferring row group with repeated count " + numRows + ".");
                            pendingRows.add(new int[]{numRows, "collapse".equals(instance.getAttribValue("table:visibility")) ? 1 : 0});
                            continue;
                        }
                    } catch (NumberFormatException ignored) {}
                }

                for (int[] pending : pendingRows) {
                    sheet.appendRows(pending[0]);
                    if (pending[1] != 0) sheet.hideRows(sheet.getMaxRows() - pending[0], pending[0]);
                    rowCount += pending[0];
                }
                pendingRows.clear();

                if (style != null) rowDefaultStyles.put(rowCount, style);
                sheet.appendRows(numRows);

                String visibility = instance.getAttribValue("table:visibility");
                if ("collapse".equals(visibility)) sheet.hideRows(sheet.getMaxRows() - numRows, numRows);

                String rowStyleName = instance.getAttribValue("table:style-name");
                if (rowStyleName != null) {
                    RowStyle rowStyle = stylesParser.getRowStyle(rowStyleName);
                    if (rowStyle != null) sheet.setRowHeights(sheet.getMaxRows() - numRows, numRows, rowStyle.getHeight());
                }

                processCells(instance, numRows);
                rowCount += numRows;
            }
        }

        for (Pair<Vector, Vector> pair : groupCells) {
            Vector cord = pair.first;
            Vector length = pair.second;
            Range range = sheet.getRange(cord.getX(), cord.getY(), length.getX(), length.getY());
            range.merge();
        }
    }

    private void setTableStyles(String tableStyleName) {
        TableStyle style = stylesParser.getTableStyle(tableStyleName);
        if (style == null) return;
        if (style.isHidden()) sheet.hideSheet();
        if (style.getTabColor() != null) sheet.setTabColor(style.getTabColor());
    }

    private void parseColumnProperties(XmlReaderInstance instance, Style style) {
        boolean areHidden = "collapse".equals(instance.getAttribValue("table:visibility"));
        int numColumns = 1;
        String columnsRepeated = instance.getAttribValue("table:number-columns-repeated");
        if (columnsRepeated != null) {
            numColumns = Integer.parseInt(columnsRepeated);
            if (numColumns > BUGGED_COUNT) {
                logger().warning("Skipping column group with repeated count " + numColumns + " (likely corrupt).");
                return;
            }
        }

        int index = sheet.getMaxColumns();
        sheet.appendColumns(numColumns);

        if (style != null && !style.isDefault()) {
            for (int j = index; j < index + numColumns; j++) {
                sheet.setDefaultColumnCellStyle(j, style);
            }
            columnDefaultRuns.put(index, new StyleRun(index + numColumns, style));
        }

        if (areHidden) sheet.hideColumns(index, numColumns);

        String columnStyleName = instance.getAttribValue("table:style-name");
        if (columnStyleName != null) {
            ColumnStyle columnStyle = stylesParser.getColumnStyle(columnStyleName);
            if (columnStyle != null) sheet.setColumnWidths(sheet.getMaxColumns() - numColumns, numColumns, columnStyle.getWidth());
        }
    }

    private void parseDrawFrame(XmlReaderInstance frameInstance, Integer anchorRow, Integer anchorColumn) {
        if (frameInstance == null || spread == null) return;
        ChartObjectRegistry.ChartFrame frame = buildChartFrame(frameInstance);
        String frameName = frameInstance.getAttribValue("draw:name");
        while (frameInstance.hasNext()) {
            XmlReaderInstance child = frameInstance.nextElement("draw:object", "draw:object-ole", "draw:image");
            if (child == null) break;
            if ("draw:image".equals(child.getTag())) {
                if (options != null && !options.isLoadImages()) {
                    logger().warning("Skipping image (load images disabled).");
                    continue;
                }
                String href = child.getAttribValue("xlink:href");
                String mimeType = child.getAttribValue("draw:mime-type");
                String imagePath = normalizeObjectPath(href);
                if (imagePath == null) {
                    options.getLogger().warning("ImagePath is null. Checking if the image is inline");
                    if (hasInlineBinaryData(child)) {
                        options.getLogger().warning("Skipping inline image with office:binary-data (unsupported).");
                    } else {
                        options.getLogger().warning("Skipping image with empty or invalid href.");
                    }
                    continue;
                }
                if (imagePath != null) {
                    if (anchorRow != null && anchorColumn != null) {
                        sheet.getCell(anchorRow, anchorColumn);
                    }
                    SheetImage image = new SheetImage(imagePath, mimeType, null);
                    image.setName(frameName);
                    if (frame != null) {
                        image.setX(frame.x);
                        image.setY(frame.y);
                        image.setWidth(frame.width);
                        image.setHeight(frame.height);
                    }
                    image.setAnchorRow(anchorRow);
                    image.setAnchorColumn(anchorColumn);
                    if (imageObjectRegistry != null) {
                        imageObjectRegistry.registerImagePath(imagePath, image);
                    }
                    sheet.addImage(image);
                }
            } else {
                if (options != null && !options.isLoadGraphs()) {
                    logger().info("Skipping chart object (load graphs disabled).");
                    continue;
                }
                String href = child.getAttribValue("xlink:href");
                if (href != null) {
                    String objectPath = normalizeObjectPath(href);
                    if (objectPath != null) {
                        chartObjectRegistry.registerChartObject(objectPath, sheet, frame);
                    } else {
                        logger().warning("Skipping chart object with empty or invalid href.");
                    }
                }
            }
        }
    }

    private ChartObjectRegistry.ChartFrame buildChartFrame(XmlReaderInstance frameInstance) {
        if (frameInstance == null) return null;
        String x = frameInstance.getAttribValue("svg:x");
        String y = frameInstance.getAttribValue("svg:y");
        String width = frameInstance.getAttribValue("svg:width");
        String height = frameInstance.getAttribValue("svg:height");
        if (isBlank(x) && isBlank(y) && isBlank(width) && isBlank(height)) {
            return null;
        }
        return new ChartObjectRegistry.ChartFrame(x, y, width, height);
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String normalizeObjectPath(String href) {
        if (href == null) return null;
        String trimmed = href.trim();
        if (trimmed.isEmpty()) return null;
        if (trimmed.startsWith("./")) {
            trimmed = trimmed.substring(2);
        }
        if (trimmed.endsWith("/")) {
            trimmed = trimmed.substring(0, trimmed.length() - 1);
        }
        return trimmed.isEmpty() ? null : trimmed;
    }

    private boolean hasInlineBinaryData(XmlReaderInstance imageInstance) {
        if (imageInstance == null) return false;
        while (imageInstance.hasNext()) {
            XmlReaderInstance binary = imageInstance.nextElement("office:binary-data");
            if (binary == null) break;
            return true;
        }
        return false;
    }

    private void processCells(XmlReaderInstance reader, int numberRowsRepeated) {
        int column = 0;
        while (reader.hasNext()) {
            int numberColumnsRepeated = 1;
            Object lastCellValue = null;
            Style lastStyle = null;

            XmlReaderInstance instance = reader.nextElement("table:table-cell", "table:covered-table-cell");
            if (instance == null) break;

            if (instance.getTag().equals("table:covered-table-cell")) {
                String numColumnsRepeated = instance.getAttribValue("table:number-columns-repeated");
                column += numColumnsRepeated == null ? 1 : Integer.parseInt(numColumnsRepeated);
                continue;
            }

            int rows = 1, columns = 1;
            String rowsSpanned = instance.getAttribValue("table:number-rows-spanned");
            if (rowsSpanned != null) rows = Integer.parseInt(rowsSpanned);
            String columnsSpanned = instance.getAttribValue("table:number-columns-spanned");
            if (columnsSpanned != null) columns = Integer.parseInt(columnsSpanned);

            if (numberRowsRepeated == 1 && (rows != 1 || columns != 1)) {
                Pair<Vector, Vector> pair = new Pair<>();
                pair.first = new Vector(sheet.getMaxRows() - 1, column);
                pair.second = new Vector(rows, columns);
                groupCells.add(pair);
            }

            int positionX = sheet.getMaxRows() - numberRowsRepeated;
            int positionY = column;

            OfficeValueType valueType = OfficeValueType.ofReader(instance);
            Object value = exactNumber(valueType, instance, read(valueType, instance));

            String raw = instance.getAttribValue("table:number-columns-repeated");
            if (raw != null) {
                numberColumnsRepeated = Integer.parseInt(raw);
                if (numberColumnsRepeated > BUGGED_COUNT) {
                    logger().info("Skipping cell group with repeated columns " + numberColumnsRepeated + ".");
                    column += numberColumnsRepeated;
                    continue;
                }
            }

            if (positionY + numberColumnsRepeated > sheet.getMaxColumns()) {
                sheet.appendColumns(positionY + numberColumnsRepeated - sheet.getMaxColumns());
            }

            String formula = instance.getAttribValue("table:formula");
            if (formula != null) {
                sheet.setRangeFormulaUniform(positionX, numberRowsRepeated, positionY, numberColumnsRepeated, formula);
            }
            sheet.setRangeValueUniform(positionX, numberRowsRepeated, positionY, numberColumnsRepeated, value);

            Style style = stylesParser.getCellStyle(instance.getAttribValue("table:style-name"));
            if (style == null) {
                applyDefaultStyles(positionX, numberRowsRepeated, positionY, numberColumnsRepeated);
            } else if (!style.isDefault()) {
                sheet.setRangeStyleUniform(positionX, numberRowsRepeated, positionY, numberColumnsRepeated, style);
            }

            Range range = sheet.getRange(positionX, positionY, numberRowsRepeated, numberColumnsRepeated);
            readCellContent(instance, range, positionX, positionY);
            column += numberColumnsRepeated;
        }
    }

    /**
     * Applies to cells without a style of their own the default cell style of each column, and that of the row where a
     * column has none, one run of columns at a time (see the class comment).
     * zh-CN: 为没有自身样式的单元格按每一列应用默认单元格样式, 某列没有时取该行的默认样式, 每次处理一段连续列 (见类注释).
     */
    private void applyDefaultStyles(int row, int numRows, int column, int numColumns) {
        Style rowStyle = rowDefaultStyles.get(sheet.getMaxRows() - 1);
        int end = column + numColumns;
        while (column < end) {
            Map.Entry<Integer, StyleRun> entry = columnDefaultRuns.floorEntry(column);
            int next;
            Style style;
            if (entry != null && entry.getValue().end > column) {
                next = Math.min(end, entry.getValue().end);
                style = entry.getValue().style;
            } else {
                Integer start = columnDefaultRuns.higherKey(column);
                next = start == null ? end : Math.min(end, start);
                style = rowStyle;
            }
            if (style != null && !style.isDefault())
                sheet.setRangeStyleUniform(row, numRows, column, next - column, style);
            column = next;
        }
    }

    /** Columns up to [end] sharing a default cell style. zh-CN: 到 [end] 为止共享一个默认单元格样式的连续列. */
    private static final class StyleRun {
        final int end;
        final Style style;

        StyleRun(int end, Style style) {
            this.end = end;
            this.style = style;
        }
    }

    private void readCellContent(XmlReaderInstance cellReader, Range range, int row, int column) {
        StringBuffer s = new StringBuffer();
        boolean firstTextElement = true;

        XmlReaderInstance textElement;
        while ((textElement = cellReader.nextElement("text:p", "text:h", "office:annotation", "draw:frame")) != null) {
            if (textElement.getTag().equals("office:annotation")) {
                range.setAnnotation(getOfficeAnnotation(textElement));
                continue;
            }
            if (textElement.getTag().equals("draw:frame")) {
                parseDrawFrame(textElement, row, column);
                continue;
            }

            if (firstTextElement) firstTextElement = false;
            else s.append("\n");

            XmlReaderInstance spanElement;
            while ((spanElement = textElement.nextElement("text:s", "text:tab", "text:line-break", XmlReaderInstance.CHARACTERS)) != null) {
                if (spanElement.getTag().equals("text:s")) {
                    int num = tryParseTextCAttribute(spanElement);
                    while (num-- > 0) s.append(" ");
                } else if (spanElement.getTag().equals("text:tab")) {
                    int num = tryParseTextCAttribute(spanElement);
                    while (num-- > 0) s.append("\t");
                } else if (spanElement.getTag().equals("text:line-break")) {
                    s.append("\n");
                }

                String spanContent = spanElement.getContent();
                if (spanContent != null) s.append(spanContent);
            }
        }

        Object value = range.getValue();
        if (s.length() > 0 && (value == null || value instanceof String)) {
            range.setValue(s.toString());
        }
    }

    /**
     * The value of the cell (see the class comment for a percentage or currency without a number).
     * zh-CN: 单元格的值 (没有数值的百分比或货币见类注释).
     */
    private static Object read(OfficeValueType type, XmlReaderInstance instance) {
        if (instance.getAttribValue("office:value") == null) {
            if (type == OfficeValueType.PERCENTAGE) return new OfficePercentage((Double) null);
            if (type == OfficeValueType.CURRENCY) {
                String code = instance.getAttribValue("office:currency");
                return new OfficeCurrency(code == null ? null : Currency.getInstance(code), (Double) null);
            }
        }
        return type.read(instance);
    }

    /**
     * [value] with the exact number of an `office:value` written with an exponent (see the class comment).
     * zh-CN: 带指数写出的 `office:value` 换成精确数值后的 [value] (见类注释).
     */
    private static Object exactNumber(OfficeValueType type, XmlReaderInstance instance, Object value) {
        if (type != OfficeValueType.FLOAT && type != OfficeValueType.PERCENTAGE && type != OfficeValueType.CURRENCY) return value;
        Double exact = SodsBridge.xsdDouble(instance.getAttribValue("office:value"));
        if (exact == null) return value;
        if (type == OfficeValueType.PERCENTAGE) return new OfficePercentage(exact);
        if (type == OfficeValueType.CURRENCY) {
            return value instanceof OfficeCurrency ? new OfficeCurrency(((OfficeCurrency) value).getCurrency(), exact) : value;
        }
        return exact;
    }

    private OfficeAnnotation getOfficeAnnotation(XmlReaderInstance reader) {
        OfficeAnnotationBuilder annotation = new OfficeAnnotationBuilder();
        StringBuilder msg = new StringBuilder();

        while (reader.hasNext()) {
            XmlReaderInstance instance = reader.nextElement("dc:date", "text:p");
            if (instance == null) break;

            if (instance.getTag().equals("dc:date")) {
                instance = instance.nextElement(XmlReaderInstance.CHARACTERS);
                if (instance != null) {
                    String content = instance.getContent();
                    try {
                        if (content != null) annotation.setLastModified(LocalDateTime.parse(content));
                    } catch (DateTimeParseException e) {
                        logger().warning("Invalid date in office annotation.");
                    }
                }
            } else if (instance.getTag().equals("text:p")) {
                instance = instance.nextElement(XmlReaderInstance.CHARACTERS);
                if (msg.length() > 0) msg.append("\n");
                if (instance != null) msg.append(instance.getContent());
            }
        }

        annotation.setMsg(msg.toString());
        return annotation.build();
    }

    private int tryParseTextCAttribute(XmlReaderInstance spanElement) {
        int num = 1;
        String attrib = spanElement.getAttribValue("text:c");
        if (attrib != null && !attrib.isEmpty()) {
            try {
                num = Integer.parseInt(attrib);
            } catch (NumberFormatException e) {
                logger().warning("Invalid number of characters: " + attrib);
            }
        }
        return num;
    }

    private java.util.logging.Logger logger() {
        return options == null ? java.util.logging.Logger.getLogger("ODS_Reader") : options.getLogger();
    }
}

package com.github.miachm.sods;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Replacement of the SODS 1.10.1 class of the same name (roadmap D244, Q146 (a)).
 * <p>
 * The original {@code setFormula} turned an OpenFormula text such as {@code of:=[$Values.B1]*2} into
 * {@code =$ValuesB1*2} by dropping every bracket and every dot, which broke references to other sheets, sheet names with
 * spaces, and decimal numbers ({@code 1.5} became {@code 15}). This version keeps the text verbatim and adds
 * {@code peekStyle} and {@code fill} for the bridge (D273).
 * <p>
 * {@code equals} differs too: a cell of a merge equals only itself. The original one found the covered cells of a merge
 * equal to its first cell, so {@code Sheet.trim} (run by every save) folded a merge of three columns into one cell
 * repeated three times, each spanning three columns. It also no longer turns the default style of the other cell into a
 * new object, and {@code hashCode} no longer fails on a cell without a comment. Everything else is unchanged. Classes of
 * the sods-shaded project precede the SODS jar in the shaded jar, so this class replaces the original one.
 * <p>
 * zh-CN: SODS 1.10.1 同名类的替换 (路线图 D244, Q146 (a)). 原 {@code setFormula} 去掉全部方括号与点号, 把
 * {@code of:=[$Values.B1]*2} 变成 {@code =$ValuesB1*2}, 跨表引用, 带空格的表名与小数 ({@code 1.5} 变成 {@code 15}) 都会被改坏.
 * 本版本原样保存公式文本, 并为桥接类新增 {@code peekStyle} 与 {@code fill} (D273).
 * <p>
 * {@code equals} 也不同: 合并区域中的单元格只与自身相等. 原实现认为合并区域的被覆盖单元格与其首个单元格相等, 每次保存都会执行的
 * {@code Sheet.trim} 因此把三列的合并折叠成一个重复三次, 每次各跨三列的单元格. 它也不再把另一个单元格的默认样式换成新对象,
 * {@code hashCode} 遇到没有批注的单元格也不再失败. 其余不变. sods-shaded 工程自身的类在合并 jar 中先于 SODS jar, 因此本类取代原类.
 */
class Cell extends TableField {
    private Object value;
    private String formula;
    private Style style = Style.default_style;
    private GroupCell group;
    private OfficeAnnotation annotation;
    private List<LinkedValue> linkedValues;

    Cell()
    {
        linkedValues = new ArrayList<>();
    }

    GroupCell getGroup() {
        return group;
    }

    void setGroup(GroupCell group) {
        this.group = group;
    }

    Style getStyle()
    {
        if (style.isDefault())
            style = new Style();

        return style;
    }

    /**
     * The style as stored, the shared default included, without the copy {@link #getStyle} makes of the default (added
     * for {@link SodsBridge#visitCells}). zh-CN: 原样存储的样式 (含共享的默认样式), 不像 {@link #getStyle} 那样为默认样式另建对象
     * (为 {@link SodsBridge#visitCells} 新增).
     */
    Style peekStyle()
    {
        return style;
    }

    /**
     * Sets the content of a new cell for {@link SodsBridge.SheetBuilder}: [style] is shared by many cells and kept as it is,
     * without the copy {@link #setStyle} makes, so it must not change afterwards; null is the default style. Unlike
     * {@link #setValue} this does not touch the data style of a date: the builder hands in a style that already has it.
     * zh-CN: 为 {@link SodsBridge.SheetBuilder} 设置新单元格的内容: [style] 由多个单元格共享, 原样保存而不像 {@link #setStyle} 那样复制,
     * 之后不得修改; null 为默认样式. 与 {@link #setValue} 不同, 这里不改动日期的数据样式: 构建器传入的样式已经带有它.
     */
    void fill(Object value, String formula, Style style, OfficeAnnotation annotation)
    {
        this.value = value;
        this.formula = formula;
        this.style = style == null ? Style.default_style : style;
        this.annotation = annotation;
    }

    Style getStyleCopy()
    {
        if (style.isDefault())
            return new Style();
        try {
            return (Style) style.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e.toString());
        }
    }

    void setStyle(Style style)
    {
        if (style == null) {
            this.style = Style.default_style;
            return;
        }
        try {
            this.style = (Style) style.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Style is not cloneable");
        }
    }

    void clear()
    {
        value = null;
        formula = null;
        style = Style.default_style;
        annotation = null;
        linkedValues = new ArrayList<>();
    }

    String getFormula() {
        return formula;
    }

    Object getValue(){
        return value;
    }
    void setValue(Object value)
    {
        this.value = value;
        if (value instanceof LocalDate) {
            if (style.getDataStyle() == null) {
                getStyle().setDataStyle(Style.ISO_DATE_DATA_STYLE);
            }
        } else if (Style.ISO_DATE_DATA_STYLE.equals(style.getDataStyle())) {
            getStyle().setDataStyle(null);
        }
    }

    /**
     * Keeps the formula text as the file holds it ({@code of:=SUM([.A1];[$Sheet.B2])}, {@code oooc:=...} or a plain
     * {@code =...}); the plugin translates it (roadmap D245, OdsFormula).
     * <p>
     * zh-CN: 按文件里的原文保存公式 ({@code of:=SUM([.A1];[$Sheet.B2])}, {@code oooc:=...} 或不带前缀的 {@code =...}), 由插件转换
     * (路线图 D245, OdsFormula).
     */
    public void setFormula(String formula) {
        this.formula = formula;
    }

    public OfficeAnnotation getAnnotation()
    {
        return this.annotation;
    }

    public void setAnnotation(OfficeAnnotation annotation) {
        this.annotation = annotation;
    }

    List<LinkedValue> getLinkedValues() {
        return linkedValues;
    }

    boolean hasLinkedValues() {
        return !linkedValues.isEmpty();
    }

    void setLinkedValues(List<LinkedValue> linkedValues) {
        this.linkedValues = linkedValues;
    }

    void addLinkedValue(LinkedValue linkedValue) {
        this.linkedValues.add(linkedValue);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Cell cell = (Cell) o;

        // A cell of a merge equals only itself (see the class comment). zh-CN: 合并区域中的单元格只与自身相等 (见类注释).
        if (group != null || cell.group != null) return false;

        if (!Objects.equals(value, cell.value)) return false;
        if (!Objects.equals(formula, cell.formula)) return false;
        if (!Objects.equals(annotation, cell.annotation)) return false;
        if (!Objects.equals(num_repeated, cell.num_repeated)) return false;
        if (!Objects.equals(linkedValues, cell.linkedValues)) return false;
        return style.equals(cell.style);
    }

    @Override
    public int hashCode()
    {
        GroupCell groupCell = getGroup();
        if (groupCell != null && groupCell.getCell() != this)
            return groupCell.getCell().hashCode();

        int result = value != null ? value.hashCode() : 0;
        result = 31 * result + (formula != null ? formula.hashCode() : 0);
        result = 31 * result + style.hashCode();
        result = 31 * result + (group != null ? group.hashCode() : 0);
        result = 31 * result + (annotation != null ? annotation.hashCode() : 0);
        result = 31 * result + linkedValues.hashCode();
        return result;
    }

    @Override
    public String toString() {
        if (getGroup() == null || getGroup().getCell() == this)
            return "Cell{" +
                    "value=" + value +
                    ", linkedValues='" + Arrays.toString(linkedValues.toArray()) + '\'' +
                    ", formula='" + formula + '\'' +
                    ", style=" + style +
                    ", num_repeated=" + num_repeated +
                    '}';
        else {
            return getGroup().getCell().toString();
        }
    }
}
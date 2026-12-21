package com.github.miachm.sods;

import java.util.Objects;

/**
 * Replacement of the SODS 1.10.1 class of the same name (roadmap D244, Q146 (a)).
 * <p>
 * The original conversion of points and picas to millimetres was inverted ({@code 72 / 25.4} instead of
 * {@code 25.4 / 72}), so a row height of {@code 34.05pt} (12 mm, as Excel writes it) was read as 96.5 mm; a value
 * without a known unit threw and aborted the whole file. This version converts both correctly and returns
 * {@code null} (no explicit size) for such a value; everything else is unchanged. Classes of the sods-shaded project
 * precede the SODS jar in the shaded jar, so this class replaces the original one.
 * <p>
 * zh-CN: SODS 1.10.1 同名类的替换 (路线图 D244, Q146 (a)). 原代码把磅与派卡换算成毫米时比例取反 (用了 {@code 72 / 25.4}
 * 而不是 {@code 25.4 / 72}), Excel 写的行高 {@code 34.05pt} (12 mm) 被读成 96.5 mm; 单位不认识的值会抛异常, 整个文件打不开.
 * 本版本两者都按正确比例换算, 遇到这类值返回 {@code null} (不设尺寸), 其余不变. sods-shaded 工程自身的类在合并 jar 中先于
 * SODS jar, 因此本类取代原类.
 */
class ColumnStyle implements Cloneable {
    static final ColumnStyle default_style = new ColumnStyle();
    private Double width;
    private boolean isHidden;
    private Style defaultCellStyle = Style.default_style;
    private static final double EQUIVALENCE_CM = 10;
    private static final double EQUIVALENCE_PX = 0.264583333;
    private static final double EQUIVALENCE_IN = (2.54 * 10);
    private static final double EQUIVALENCE_PT = 25.4 / 72.0;
    private static final double EQUIVALENCE_PC = 25.4 / 6.0;

    public Double getWidth() {
        return width;
    }

    public void setWidth(Double width) {
        this.width = width;
    }

    void setWidth(String width) {
        this.width = getValue(width);
    }

    /** Length in millimetres, or {@code null} when the value has no known unit or no valid number. */
    public static Double getValue(String value)
    {
        if (value == null)
            return null;

        value = value.trim();
        if (value.isEmpty() || value.equals("0"))
            return 0.0;

        if (value.length() <= 2)
            return null;

        double number;
        try {
            number = Double.parseDouble(value.substring(0, value.length() - 2));
        } catch (NumberFormatException e) {
            return null;
        }
        if (value.endsWith("mm"))
            return number;
        else if (value.endsWith("cm"))
            return number * EQUIVALENCE_CM;
        else if (value.endsWith("in"))
            return number * EQUIVALENCE_IN;
        else if (value.endsWith("pt"))
            return number * EQUIVALENCE_PT;
        else if (value.endsWith("pc"))
            return number * EQUIVALENCE_PC;
        else if (value.endsWith("px"))
            return number * EQUIVALENCE_PX;
        else
            return null;
    }

    public boolean isHidden() {
        return isHidden;
    }

    public void setHidden(boolean hidden) {
        isHidden = hidden;
    }

    public Style getDefaultCellStyleCopy() {
        return cloneStyle(defaultCellStyle);
    }

    /** The returned style object must not be mutated. */
    public Style getDefaultCellStyleDangerous() {
        return defaultCellStyle;
    }

    public void setDefaultCellStyle(Style defaultCellStyle) {
        if (defaultCellStyle == null)
            throw new IllegalArgumentException("Default cell style cannot be null");
        this.defaultCellStyle = cloneStyle(defaultCellStyle);
    }

    private static Style cloneStyle(Style style) {
        try {
            return (Style) style.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Style is not cloneable", e);
        }
    }

    @Override
    public Object clone()
    {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ColumnStyle that = (ColumnStyle) o;

        if (isHidden != that.isHidden) return false;
        if (!Objects.equals(defaultCellStyle, that.defaultCellStyle)) return false;
        return width != null ? width.equals(that.width) : that.width == null;
    }

    @Override
    public int hashCode() {
        int result = width != null ? width.hashCode() : 0;
        result = 31 * result + (isHidden ? 1 : 0);
        result = 31 * result + (defaultCellStyle != null ? defaultCellStyle.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "ColumnStyle{" +
                "width=" + width +
                ", isHidden=" + isHidden +
                ", defaultCellStyle=" + defaultCellStyle +
                '}';
    }
}

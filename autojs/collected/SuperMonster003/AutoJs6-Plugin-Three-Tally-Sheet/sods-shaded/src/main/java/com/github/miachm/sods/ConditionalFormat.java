package com.github.miachm.sods;

import java.util.Objects;

/**
 * This class refers to a specific rule to apply a conditional style.
 * It's usually composed by a boolean condition and the specific style to be applied.
 * <p>
 * Replacement of the class of the same name in SODS 1.10.1 (roadmap D278): a condition may carry the base cell of its
 * relative references ({@code style:base-cell-address}), which {@link StyleWriter} writes; without it LibreOffice takes
 * the relative references of a condition from cell A1 of the first sheet. Everything else is unchanged.
 * <p>
 * zh-CN: SODS 1.10.1 同名类的替换 (路线图 D278): 条件可以带有其相对引用的基准单元格 ({@code style:base-cell-address}), 由 {@link StyleWriter}
 * 写出; 没有它时 LibreOffice 以第一个工作表的 A1 单元格为条件中相对引用的基准. 其余不变.
 */
public class ConditionalFormat implements Cloneable {
    private Style apply;
    private String rawCondition;
    private String baseCellAddress;

    ConditionalFormat(Style apply, String rawCondition)
    {
        this(apply, rawCondition, null);
    }

    ConditionalFormat(Style apply, String rawCondition, String baseCellAddress)
    {
        this.apply = apply;
        this.rawCondition = rawCondition;
        this.baseCellAddress = baseCellAddress;
    }

    public Style getStyleApplied() {
        return apply;
    }

    String getRawCondition() {
        return rawCondition;
    }

    /** The base cell of the relative references, such as {@code Sheet1.B2}, or null. zh-CN: 相对引用的基准单元格, 例如 {@code Sheet1.B2}, 或 null. */
    String getBaseCellAddress() {
        return baseCellAddress;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ConditionalFormat that = (ConditionalFormat) o;
        return apply.equals(that.apply) && rawCondition.equals(that.rawCondition) && Objects.equals(baseCellAddress, that.baseCellAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apply, rawCondition, baseCellAddress);
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    /**
     * Create a ConditionalFormat rule where the boolean condition is "values greater than X".
     * @param apply the style to ble applied if the condition turns true
     * @param value the value to compare to
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenValueIsGreater(Style apply, double value)
    {
        return new ConditionalFormat(apply, "cell-content()>"+value);
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "values lower than X".
     * @param apply the style to ble applied if the condition turns true
     * @param value the value to compare to
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenValueIsLower(Style apply, double value)
    {
        return new ConditionalFormat(apply, "cell-content()<"+value);
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "values equals to X".
     * @param apply the style to ble applied if the condition turns true
     * @param value the value to compare to
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenValueIsEqual(Style apply, double value)
    {
        return new ConditionalFormat(apply, "cell-content()="+value);
    }

    public static ConditionalFormat conditionWhenValueIsEqual(Style apply, String value)
    {
        return new ConditionalFormat(apply, "cell-content()=\""+value+"\"");
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "values greater than or equal to X".
     * @param apply the style to be applied if the condition turns true
     * @param value the value to compare to
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenValueIsGreaterOrEqual(Style apply, double value)
    {
        return new ConditionalFormat(apply, "cell-content()>="+value);
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "values lower than or equal to X".
     * @param apply the style to be applied if the condition turns true
     * @param value the value to compare to
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenValueIsLowerOrEqual(Style apply, double value)
    {
        return new ConditionalFormat(apply, "cell-content()<="+value);
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "values not equal to X".
     * @param apply the style to be applied if the condition turns true
     * @param value the value to compare to
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenValueIsNotEqual(Style apply, double value)
    {
        return new ConditionalFormat(apply, "cell-content()!="+value);
    }

    public static ConditionalFormat conditionWhenValueIsNotEqual(Style apply, String value)
    {
        return new ConditionalFormat(apply, "cell-content()!=\""+value+"\"");
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "text contains X".
     * @param apply the style to be applied if the condition turns true
     * @param text the text to search for
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenTextContains(Style apply, String text)
    {
        return new ConditionalFormat(apply, "contains(cell-content(),\""+text+"\")");
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "text does not contain X".
     * @param apply the style to be applied if the condition turns true
     * @param text the text to search for
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenTextDoesNotContain(Style apply, String text)
    {
        return new ConditionalFormat(apply, "not(contains(cell-content(),\""+text+"\"))");
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "text starts with X".
     * @param apply the style to be applied if the condition turns true
     * @param text the text prefix to check for
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenTextStartsWith(Style apply, String text)
    {
        return new ConditionalFormat(apply, "starts-with(cell-content(),\""+text+"\")");
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "text ends with X".
     * @param apply the style to be applied if the condition turns true
     * @param text the text suffix to check for
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenTextEndsWith(Style apply, String text)
    {
        return new ConditionalFormat(apply, "ends-with(cell-content(),\""+text+"\")");
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "cell is empty".
     * @param apply the style to be applied if the condition turns true
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenCellIsEmpty(Style apply)
    {
        return new ConditionalFormat(apply, "cell-content()=\"\"");
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "cell is not empty".
     * @param apply the style to be applied if the condition turns true
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenCellIsNotEmpty(Style apply)
    {
        return new ConditionalFormat(apply, "cell-content()!=\"\"");
    }

    public static ConditionalFormat conditionWhenValueIsBetween(Style apply, double init, double end)
    {
        if (init >= end) {
            throw new IllegalArgumentException("Value init " + init + " is greater than end " + end + " argument");
        }
        return new ConditionalFormat(apply, "cell-content-is-between("+init+","+end+")");
    }

    /**
     * Create a ConditionalFormat rule where the boolean condition is "value is not between X and Y".
     * @param apply the style to be applied if the condition turns true
     * @param init the lower bound (must be less than end)
     * @param end the upper bound
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenValueIsNotBetween(Style apply, double init, double end)
    {
        if (init >= end) {
            throw new IllegalArgumentException("Value init " + init + " is greater than end " + end + " argument");
        }
        return new ConditionalFormat(apply, "cell-content-is-not-between("+init+","+end+")");
    }

    /**
     * Create a ConditionalFormat rule where the condition is a custom boolean formula.
     * The formula should evaluate to true/false, e.g. "=ISEVEN(A1)" or "=A1&gt;AVERAGE($A$1:$A$10)".
     * Do not include the leading '=' — write the formula expression directly.
     * @param apply the style to be applied if the formula evaluates to true
     * @param formula the formula expression (without leading '=')
     * @return The conditionalFormat style
     */
    public static ConditionalFormat conditionWhenFormulaIs(Style apply, String formula)
    {
        if (formula == null || formula.isEmpty())
            throw new IllegalArgumentException("Formula cannot be null or empty");
        return new ConditionalFormat(apply, "is-true-formula("+formula+")");
    }
}

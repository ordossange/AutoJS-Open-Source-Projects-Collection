package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Roadmap P8.5, D249: value axes round to steps of 1, 2 and 5, start at zero like Excel, keep the bounds of the file,
 * and label ticks, data points, percentages and dates.
 * zh-CN: 路线图 P8.5, D249: 数值轴按 1, 2, 5 的步长取整, 与 Excel 一样从零开始, 保留文件中的边界, 并为刻度, 数据点, 百分数与日期生成标签.
 */
class ChartScaleTest {

    @Test
    fun stepsAreOneTwoOrFiveTimesAPowerOfTen() {
        assertEquals(1.0, ChartScale.step(0.8), 0.0)
        assertEquals(2.0, ChartScale.step(1.3), 0.0)
        assertEquals(5.0, ChartScale.step(3.4), 0.0)
        assertEquals(10.0, ChartScale.step(7.0), 0.0)
        assertEquals(0.02, ChartScale.step(0.015), 1e-12)
        assertEquals(500.0, ChartScale.step(300.0), 1e-9)
        assertEquals(1.0, ChartScale.step(0.0), 0.0)
    }

    @Test
    fun positiveValuesStartAtZeroWithHeadroom() {
        val scale = ChartScale.nice(10.0, 30.0, null, null, 8)
        assertEquals(0.0, scale.min, 0.0)
        assertEquals(5.0, scale.step, 0.0)
        assertEquals(35.0, scale.max, 0.0)
        assertArrayEquals(doubleArrayOf(0.0, 5.0, 10.0, 15.0, 20.0, 25.0, 30.0, 35.0), scale.ticks, 1e-9)
        assertEquals(0.0, scale.base, 0.0)
        assertEquals(0.5, scale.fraction(17.5), 1e-12)
    }

    @Test
    fun aNarrowBandDoesNotStartAtZero() {
        val scale = ChartScale.nice(100.0, 110.0, null, null, 5)
        assertTrue(scale.min > 0)
        assertTrue(scale.min <= 100.0)
        assertTrue(scale.max >= 110.0)
        assertEquals(scale.min, scale.base, 0.0)
    }

    @Test
    fun negativeValuesEndAtZeroAndMixedValuesSpanZero() {
        val negative = ChartScale.nice(-30.0, -10.0, null, null, 6)
        assertEquals(0.0, negative.max, 0.0)
        assertTrue(negative.min <= -30.0)
        val mixed = ChartScale.nice(-12.0, 18.0, null, null, 6)
        assertTrue(mixed.min <= -12.0)
        assertTrue(mixed.max >= 18.0)
        assertEquals(0.0, mixed.base, 0.0)
        assertTrue(mixed.ticks.any { it == 0.0 })
    }

    @Test
    fun boundsOfTheFileAreKept() {
        val scale = ChartScale.nice(10.0, 30.0, 5.0, 45.0, 4)
        assertEquals(5.0, scale.min, 0.0)
        assertEquals(45.0, scale.max, 0.0)
        assertEquals(10.0, scale.step, 0.0)
        assertEquals(5.0, scale.ticks.first(), 0.0)
        assertEquals(45.0, scale.ticks.last(), 1e-9)
        assertEquals(5.0, scale.base, 0.0)
    }

    @Test
    fun equalAndMissingValuesStillGiveAnAxis() {
        val same = ChartScale.nice(7.0, 7.0, null, null, 5)
        assertEquals(0.0, same.min, 0.0)
        assertTrue(same.max >= 7.0)
        val empty = ChartScale.nice(Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY, null, null, 5)
        assertEquals(0.0, empty.min, 0.0)
        assertTrue(empty.max > 0)
        val fixed = ChartScale.nice(1.0, 2.0, 3.0, 3.0, 5)
        assertTrue(fixed.max > fixed.min)
    }

    @Test
    fun percentStacksEndAtOneHundredPercent() {
        val scale = ChartScale.nice(0.0, 1.0, null, null, 5, pad = false)
        assertEquals(0.0, scale.min, 0.0)
        assertEquals(1.0, scale.max, 1e-12)
        assertEquals("100%", ChartScale.tick(scale.max, scale.step, true))
        assertEquals("20%", ChartScale.tick(0.2, scale.step, true))
        assertEquals("12.5%", ChartScale.tick(0.125, 0.025, true))
    }

    @Test
    fun tickLabelsShowTheDecimalsOfTheStep() {
        assertEquals("0", ChartScale.tick(1e-17, 0.2, false))
        assertEquals("0.4", ChartScale.tick(0.4000000000000001, 0.2, false))
        assertEquals("1.25", ChartScale.tick(1.25, 0.05, false))
        assertEquals("1500", ChartScale.tick(1500.0, 500.0, false))
        assertEquals("-20", ChartScale.tick(-20.0, 10.0, false))
    }

    @Test
    fun dataLabelsFollowTheFormat() {
        assertEquals("42", ChartScale.general(42.0))
        assertEquals("3.14159", ChartScale.general(3.14159265))
        assertEquals("25%", ChartScale.general(0.25, "0%"))
        assertEquals("2026-11-19", ChartScale.general(46345.0, "yyyy-mm-dd"))
        assertEquals("2026-11-19", ChartScale.general(46345.75, "m/d/yyyy h:mm"))
        assertEquals("46345", ChartScale.general(46345.0, "#,##0"))
        assertEquals("text", ChartScale.label("text", null))
        assertEquals("", ChartScale.label(null, null))
        assertEquals("7", ChartScale.label(7, "General"))
    }

    @Test
    fun dateFormatsSkipQuotesAndBrackets() {
        assertTrue(ChartScale.isDate("yyyy-mm-dd"))
        assertTrue(ChartScale.isDate("[$-409]d-mmm-yy;@"))
        assertFalse(ChartScale.isDate("\"day\" 0"))
        assertFalse(ChartScale.isDate("[Red]0.00"))
        assertFalse(ChartScale.isDate("General"))
        assertFalse(ChartScale.isDate(null))
    }

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.chart

import java.math.BigDecimal
import java.math.MathContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.max
import kotlin.math.pow

/**
 * A value axis of a drawn chart (roadmap D249): [min] to [max] with a tick every [step] from [min].
 * zh-CN: 所绘图表的一条数值轴 (路线图 D249): 从 [min] 到 [max], 自 [min] 起每隔 [step] 一个刻度.
 */
internal class ChartScale(val min: Double, val max: Double, val step: Double) {

    val ticks: DoubleArray = run {
        val count = floor((max - min) / step + 1e-9).toInt().coerceIn(0, MAX_TICKS)
        DoubleArray(count + 1) { k -> min + k * step }
    }

    /** Where [value] lies between [min] (0) and [max] (1). zh-CN: [value] 在 [min] (0) 与 [max] (1) 之间的位置. */
    fun fraction(value: Double): Double = (value - min) / (max - min)

    /** Zero, or the bound nearest to it: where bars and areas start. zh-CN: 零, 或最接近零的边界: 柱与面积的起点. */
    val base: Double get() = 0.0.coerceIn(min, max)

    override fun toString(): String = "ChartScale($min..$max step $step)"

    companion object {

        private const val MAX_TICKS = 100

        /** Room above the largest value (and below the smallest negative one), like Excel. zh-CN: 最大值之上 (及最小负值之下) 的余量, 与 Excel 相同. */
        private const val HEADROOM = 0.05

        /**
         * Rounded bounds and step for values from [low] to [high] with at most about [maxTicks] intervals. Like Excel,
         * the axis starts at zero unless the values lie in a band narrower than a sixth of their size. [fixedMin] and
         * [fixedMax] (the bounds of the axis in the file) are kept as they are; [pad] adds headroom above the values.
         * zh-CN: 为 [low] 到 [high] 的数值取整后的边界与步长, 最多约 [maxTicks] 个区间. 与 Excel 相同, 除非数值落在窄于其大小六分之一的区间内,
         * 否则坐标轴从零开始. [fixedMin] 与 [fixedMax] (文件中坐标轴的边界) 保持原样; [pad] 在数值之上留出余量.
         */
        fun nice(low: Double, high: Double, fixedMin: Double?, fixedMax: Double?, maxTicks: Int, pad: Boolean = true): ChartScale {
            var lo = if (low.isFinite()) low else 0.0
            var hi = if (high.isFinite()) high else 0.0
            if (lo > hi) {
                lo = 0.0
                hi = 0.0
            }
            if (fixedMin == null && lo > 0 && (lo == hi || hi - lo > hi / 6)) lo = 0.0
            if (fixedMax == null && hi < 0 && (lo == hi || hi - lo > -lo / 6)) hi = 0.0
            if (fixedMin != null && fixedMin.isFinite()) lo = fixedMin
            if (fixedMax != null && fixedMax.isFinite()) hi = fixedMax
            if (hi <= lo) {
                when {
                    fixedMax == null -> hi = lo + (if (lo == 0.0) 1.0 else abs(lo))
                    fixedMin == null -> lo = hi - (if (hi == 0.0) 1.0 else abs(hi))
                    else -> hi = lo + 1.0
                }
            }
            val span = hi - lo
            val top = if (pad && fixedMax == null && hi > 0) hi + span * HEADROOM else hi
            val bottom = if (pad && fixedMin == null && lo < 0) lo - span * HEADROOM else lo
            val step = step((top - bottom) / maxTicks.coerceAtLeast(1))
            val min = fixedMin?.takeIf { it.isFinite() } ?: (floor(bottom / step + 1e-9) * step)
            var max = fixedMax?.takeIf { it.isFinite() } ?: (ceil(top / step - 1e-9) * step)
            if (max <= min) max = min + step
            return ChartScale(min, max, step)
        }

        /** The smallest of 1, 2 and 5 times a power of ten not below [raw]. zh-CN: 不小于 [raw] 的 1, 2, 5 乘以 10 的幂中最小者. */
        fun step(raw: Double): Double {
            if (!(raw > 0) || !raw.isFinite()) return 1.0
            val base = 10.0.pow(floor(log10(raw)))
            val f = raw / base
            return base * when {
                f <= 1.0 + 1e-9 -> 1.0
                f <= 2.0 + 1e-9 -> 2.0
                f <= 5.0 + 1e-9 -> 5.0
                else -> 10.0
            }
        }

        /** Decimal places that show [step] exactly (at most 10). zh-CN: 精确显示 [step] 所需的小数位数 (最多 10 位). */
        fun decimals(step: Double): Int {
            var s = abs(step)
            var d = 0
            while (d < 10 && abs(s - Math.rint(s)) > 1e-6 * max(1.0, s)) {
                s *= 10
                d++
            }
            return d
        }

        /**
         * The label of tick [value] of an axis with [step]; [percent] shows hundredths as `40%`.
         * zh-CN: 步长为 [step] 的坐标轴上刻度 [value] 的标签; [percent] 把百分之一显示为 `40%`.
         */
        fun tick(value: Double, step: Double, percent: Boolean): String {
            val v = if (percent) value * 100 else value
            val s = if (percent) step * 100 else step
            val d = decimals(s)
            val r = if (abs(v) < abs(s) * 1e-9) 0.0 else v
            // Trailing zeros go, as in Excel's General format: 0, 0.2, 1, 1.2. zh-CN: 去掉末尾的零, 与 Excel 常规格式相同: 0, 0.2, 1, 1.2.
            val text = if (d == 0) Math.round(r).toString() else String.format(Locale.ROOT, "%.${d}f", r).trimEnd('0').trimEnd('.')
            return if (percent) "$text%" else text
        }

        /**
         * A data label or category: whole numbers without decimals, others with six significant digits; a format with
         * `%` shows hundredths as a percentage and a date format gives `yyyy-mm-dd`.
         * zh-CN: 数据标签或分类: 整数不带小数, 其余保留六位有效数字; 带 `%` 的格式把百分之一显示为百分数, 日期格式给出 `yyyy-mm-dd`.
         */
        fun general(value: Double, formatCode: String? = null): String {
            if (isDate(formatCode) && value.isFinite() && value >= 0) return date(value)
            val percent = formatCode?.contains('%') == true
            val v = if (percent) value * 100 else value
            val text = when {
                !v.isFinite() -> v.toString()
                v == Math.rint(v) && abs(v) < 1e15 -> v.toLong().toString()
                else -> BigDecimal(v).round(MathContext(6)).stripTrailingZeros().toPlainString()
            }
            return if (percent) "$text%" else text
        }

        /** The label of a cached point: text as it is, numbers by [general]. zh-CN: 缓存数据点的标签: 文本原样, 数字按 [general]. */
        fun label(point: Any?, formatCode: String?): String = when (point) {
            null -> ""
            is Number -> general(point.toDouble(), formatCode)
            else -> point.toString()
        }

        /**
         * A number format that shows dates: y or d outside quotes and brackets and no digit placeholder.
         * zh-CN: 显示日期的数字格式: 引号与方括号之外有 y 或 d, 且没有数字占位符.
         */
        fun isDate(formatCode: String?): Boolean {
            if (formatCode.isNullOrEmpty()) return false
            var quoted = false
            var bracket = false
            var date = false
            for (c in formatCode.lowercase(Locale.ROOT)) {
                when {
                    c == '"' -> quoted = !quoted
                    quoted -> {}
                    c == '[' -> bracket = true
                    c == ']' -> bracket = false
                    bracket -> {}
                    c == '0' || c == '#' || c == '?' -> return false
                    c == 'y' || c == 'd' -> date = true
                }
            }
            return date
        }

        /** An Excel serial date of the 1900 system as `yyyy-mm-dd`. zh-CN: 1900 日期系统的 Excel 序列日期, 显示为 `yyyy-mm-dd`. */
        private fun date(serial: Double): String {
            val days = floor(serial).toLong() - EPOCH_SERIAL
            return SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).apply { timeZone = TimeZone.getTimeZone("UTC") }.format(Date(days * DAY_MILLIS))
        }

        /** The serial of 1970-01-01 in the 1900 date system. zh-CN: 1970-01-01 在 1900 日期系统中的序列值. */
        private const val EPOCH_SERIAL = 25569L

        private const val DAY_MILLIS = 86_400_000L

    }

}

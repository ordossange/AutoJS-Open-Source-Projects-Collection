package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import kotlin.math.floor
import kotlin.math.roundToLong

/**
 * Date serials of a workbook and the epoch milliseconds of the row chunks (roadmap D35, appendix D Q7 (a)).
 *
 * A date cell holds a serial in the 1900 or the 1904 date system of its workbook. The plugin reads it as a local date
 * and time in the device default time zone and answers that instant as epoch milliseconds (`{"$d": epochMillis}`);
 * on write it takes the local date and time of the instant in the same zone. The host never shifts time zones, and
 * both processes run on the same device, so the round trip of a date is exact.
 *
 * The 1900 system keeps Excel's fictitious 29 February 1900 (serial 60), as POI's `DateUtil` does: serials below 61
 * count from 31 December 1899 (serial 0, used by time-only cells), the others from 30 December 1899, and serial 60
 * reads as 1 March 1900. The 1904 system counts from 1 January 1904 (serial 0). Times round to the millisecond.
 * A serial below 0, at or after the year 10000, or not finite has no date ([serialToLocalDateTime] answers null);
 * neither has a date before the start of the date system.
 *
 * A local time that does not exist in the zone (the gap of a daylight saving change) moves forward by the length of
 * the gap; an ambiguous one (the overlap) takes the earlier offset (`ZonedDateTime.of`).
 *
 * zh-CN: 工作簿的日期序列号与行块中的纪元毫秒 (路线图 D35, 附录 D Q7 (a)).
 * 日期单元格保存所在工作簿 1900 或 1904 日期系统的序列号. 插件按设备默认时区把它读为本地日期时间, 以该时刻的纪元毫秒作答
 * (`{"$d": epochMillis}`); 写入时取该时刻在同一时区的本地日期时间. 宿主不做时区换算, 两个进程在同一台设备上, 日期往返精确.
 * 1900 系统沿用 Excel 虚构的 1900-02-29 (序列号 60), 与 POI `DateUtil` 一致: 小于 61 的序列号从 1899-12-31 起数 (序列号 0,
 * 用于只有时间的单元格), 其余从 1899-12-30 起数, 序列号 60 读为 1900-03-01. 1904 系统从 1904-01-01 (序列号 0) 起数. 时间精确到
 * 毫秒 (四舍五入). 小于 0, 不早于 10000 年或非有限值的序列号没有日期 ([serialToLocalDateTime] 返回 null); 早于日期系统起点的
 * 日期同样没有序列号. 时区中不存在的本地时间 (夏令时切换的空隙) 按空隙长度后移; 有歧义的本地时间 (重叠) 取较早的偏移
 * (`ZonedDateTime.of`).
 */
object CellDates {

    const val MILLIS_PER_DAY = 86_400_000L

    private val BASE_1900_EARLY: LocalDate = LocalDate.of(1899, 12, 31)

    private val BASE_1900: LocalDate = LocalDate.of(1899, 12, 30)

    private val BASE_1904: LocalDate = LocalDate.of(1904, 1, 1)

    private val MARCH_1900: LocalDate = LocalDate.of(1900, 3, 1)

    private val END: LocalDateTime = LocalDateTime.of(10000, 1, 1, 0, 0)

    private const val SERIAL_CEILING = 3_000_000.0

    fun serialToLocalDateTime(serial: Double, date1904: Boolean): LocalDateTime? {
        // Far beyond 9999-12-31 (serial 2958465), and keeps the day count away from Long overflow.
        // zh-CN: 远超 9999-12-31 (序列号 2958465), 同时避免天数溢出 Long.
        if (!serial.isFinite() || serial < 0 || serial >= SERIAL_CEILING) return null
        val days = floor(serial).toLong()
        val millis = ((serial - days) * MILLIS_PER_DAY).roundToLong()
        val base = when {
            date1904 -> BASE_1904
            days < 61 -> BASE_1900_EARLY
            else -> BASE_1900
        }
        // 31 December 1899 + 60 days is 1 March 1900, so serial 60 needs no special case.
        // zh-CN: 1899-12-31 加 60 天即 1900-03-01, 序列号 60 无需特殊处理.
        val start = base.plusDays(days)
        val value = start.atStartOfDay().plus(millis, ChronoUnit.MILLIS)
        return value.takeIf { it.isBefore(END) }
    }

    fun localDateTimeToSerial(value: LocalDateTime, date1904: Boolean): Double? {
        if (!value.isBefore(END)) return null
        val date = value.toLocalDate()
        val base = when {
            date1904 -> BASE_1904
            date.isBefore(MARCH_1900) -> BASE_1900_EARLY
            else -> BASE_1900
        }
        if (date.isBefore(base)) return null
        val days = ChronoUnit.DAYS.between(base, date)
        val millisOfDay = value.toLocalTime().toNanoOfDay() / 1_000_000L
        return days + millisOfDay.toDouble() / MILLIS_PER_DAY
    }

    fun serialToEpochMillis(serial: Double, date1904: Boolean, zone: ZoneId = ZoneId.systemDefault()): Long? =
        serialToLocalDateTime(serial, date1904)?.atZone(zone)?.toInstant()?.toEpochMilli()

    fun epochMillisToSerial(epochMillis: Long, date1904: Boolean, zone: ZoneId = ZoneId.systemDefault()): Double? {
        val local = try {
            LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMillis), zone)
        } catch (_: java.time.DateTimeException) {
            return null
        }
        return localDateTimeToSerial(local, date1904)
    }

}

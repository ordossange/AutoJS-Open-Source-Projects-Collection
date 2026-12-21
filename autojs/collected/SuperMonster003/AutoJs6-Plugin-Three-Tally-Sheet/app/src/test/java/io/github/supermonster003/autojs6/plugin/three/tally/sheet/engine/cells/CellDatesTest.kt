package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.TimeZone
import kotlin.random.Random

/**
 * Date serials and epoch milliseconds in the device default time zone (roadmap D35, appendix D Q7 (a)).
 * zh-CN: 日期序列号与设备默认时区下的纪元毫秒 (路线图 D35, 附录 D Q7 (a)).
 */
class CellDatesTest {

    @Test
    fun `the 1900 system keeps the fictitious 29 February like POI`() {
        assertEquals(at(1899, 12, 31), CellDates.serialToLocalDateTime(0.0, false))
        assertEquals(at(1900, 1, 1), CellDates.serialToLocalDateTime(1.0, false))
        assertEquals(at(1900, 2, 28), CellDates.serialToLocalDateTime(59.0, false))
        assertEquals("serial 60 is 29 February 1900, read as 1 March", at(1900, 3, 1), CellDates.serialToLocalDateTime(60.0, false))
        assertEquals(at(1900, 3, 1), CellDates.serialToLocalDateTime(61.0, false))
        assertEquals(at(2023, 3, 15), CellDates.serialToLocalDateTime(45_000.0, false))
        assertEquals(at(9999, 12, 31), CellDates.serialToLocalDateTime(2_958_465.0, false))
        assertEquals("a time-only cell", at(1899, 12, 31, 12), CellDates.serialToLocalDateTime(0.5, false))
    }

    @Test
    fun `the 1904 system counts from 1 January 1904`() {
        assertEquals(at(1904, 1, 1), CellDates.serialToLocalDateTime(0.0, true))
        assertEquals(at(1904, 1, 2), CellDates.serialToLocalDateTime(1.0, true))
        assertEquals("the same day differs by 1462 between the systems", at(2023, 3, 15), CellDates.serialToLocalDateTime(45_000.0 - 1_462, true))
        assertEquals(43_538.0, CellDates.localDateTimeToSerial(at(2023, 3, 15), true)!!, 0.0)
        assertNull(CellDates.localDateTimeToSerial(at(1903, 12, 31, 23), true))
    }

    @Test
    fun `times round to the millisecond`() {
        val serial = 45_000 + (((12 * 60 + 34) * 60 + 56) * 1_000 + 789) / 86_400_000.0
        assertEquals(LocalDateTime.of(2023, 3, 15, 12, 34, 56, 789_000_000), CellDates.serialToLocalDateTime(serial, false))
        assertEquals("a fraction a hair below midnight rounds up", at(2023, 3, 16), CellDates.serialToLocalDateTime(45_000.999_999_999_9, false))
        assertEquals(serial, CellDates.localDateTimeToSerial(LocalDateTime.of(2023, 3, 15, 12, 34, 56, 789_999_999), false)!!, 1e-12)
    }

    @Test
    fun `serials and dates outside the systems have no counterpart`() {
        listOf(-0.5, -1.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY, 2_958_466.0, 1e300).forEach { serial ->
            assertNull("$serial", CellDates.serialToLocalDateTime(serial, false))
            assertNull("$serial", CellDates.serialToEpochMillis(serial, true, ZoneId.of("UTC")))
        }
        assertNull(CellDates.localDateTimeToSerial(at(1899, 12, 30, 23), false))
        assertNull(CellDates.localDateTimeToSerial(at(10000, 1, 1), false))
        assertNull(CellDates.epochMillisToSerial(Long.MAX_VALUE, false, ZoneId.of("UTC")))
        assertNull(CellDates.epochMillisToSerial(Instant.parse("1800-01-01T00:00:00Z").toEpochMilli(), false, ZoneId.of("UTC")))
    }

    @Test
    fun `local dates map back to their serials`() {
        assertEquals(0.5, CellDates.localDateTimeToSerial(at(1899, 12, 31, 12), false)!!, 0.0)
        assertEquals(1.0, CellDates.localDateTimeToSerial(at(1900, 1, 1), false)!!, 0.0)
        assertEquals(59.0, CellDates.localDateTimeToSerial(at(1900, 2, 28), false)!!, 0.0)
        assertEquals(61.0, CellDates.localDateTimeToSerial(at(1900, 3, 1), false)!!, 0.0)
        assertEquals(45_000.0, CellDates.localDateTimeToSerial(at(2023, 3, 15), false)!!, 0.0)
        val random = Random(7)
        repeat(2_000) {
            val days = random.nextLong(0, 2_958_466)
            val millis = random.nextLong(0, CellDates.MILLIS_PER_DAY)
            val date1904 = random.nextBoolean()
            if (!date1904 && days == 60L) return@repeat
            val serial = days + millis / CellDates.MILLIS_PER_DAY.toDouble()
            val local = CellDates.serialToLocalDateTime(serial, date1904)!!
            assertEquals("$serial ($date1904)", serial, CellDates.localDateTimeToSerial(local, date1904)!!, 1e-9)
        }
    }

    @Test
    fun `Q7 a dates are read in the given time zone`() {
        val noon = 45_000.5
        assertEquals(instant("2023-03-15T12:00:00Z"), CellDates.serialToEpochMillis(noon, false, ZoneId.of("UTC")))
        assertEquals(instant("2023-03-15T04:00:00Z"), CellDates.serialToEpochMillis(noon, false, ZoneId.of("Asia/Shanghai")))
        assertEquals("EDT", instant("2023-03-15T16:00:00Z"), CellDates.serialToEpochMillis(noon, false, ZoneId.of("America/New_York")))
        assertEquals(instant("2023-03-15T01:30:00Z"), CellDates.serialToEpochMillis(noon, false, ZoneId.of("Australia/Adelaide")))
        assertEquals(noon, CellDates.epochMillisToSerial(instant("2023-03-15T04:00:00Z"), false, ZoneId.of("Asia/Shanghai"))!!, 0.0)
        assertEquals(noon - 1_462, CellDates.epochMillisToSerial(instant("2023-03-15T04:00:00Z"), true, ZoneId.of("Asia/Shanghai"))!!, 0.0)
    }

    @Test
    fun `Q7 a daylight saving gaps move forward and overlaps take the earlier offset`() {
        val newYork = ZoneId.of("America/New_York")
        val gap = 44_997 + 2.5 / 24
        assertEquals("02:30 does not exist on 12 March 2023", instant("2023-03-12T07:30:00Z"), CellDates.serialToEpochMillis(gap, false, newYork))
        assertEquals(44_997 + 3.5 / 24, CellDates.epochMillisToSerial(instant("2023-03-12T07:30:00Z"), false, newYork)!!, 1e-9)
        val overlap = 45_235 + 1.5 / 24
        assertEquals("01:30 happens twice on 5 November 2023", instant("2023-11-05T05:30:00Z"), CellDates.serialToEpochMillis(overlap, false, newYork))
        assertEquals(overlap, CellDates.epochMillisToSerial(instant("2023-11-05T06:30:00Z"), false, newYork)!!, 1e-9)
    }

    @Test
    fun `Q7 a the default zone is the device default time zone`() {
        val saved = TimeZone.getDefault()
        try {
            listOf("Asia/Tokyo", "America/Sao_Paulo", "UTC").forEach { id ->
                TimeZone.setDefault(TimeZone.getTimeZone(id))
                val zone = ZoneId.of(id)
                assertEquals(id, CellDates.serialToEpochMillis(45_000.25, false, zone), CellDates.serialToEpochMillis(45_000.25, false))
                val now = instant("2026-11-12T08:09:10.123Z")
                assertEquals(id, CellDates.epochMillisToSerial(now, true, zone), CellDates.epochMillisToSerial(now, true))
            }
        } finally {
            TimeZone.setDefault(saved)
        }
    }

    @Test
    fun `Q7 a instants survive the round trip through a serial`() {
        val random = Random(1112)
        val from = instant("1950-01-01T00:00:00Z")
        val to = instant("2100-01-01T00:00:00Z")
        listOf("UTC", "Asia/Shanghai", "America/New_York", "Europe/London", "Australia/Lord_Howe", "Asia/Kathmandu").forEach { id ->
            val zone = ZoneId.of(id)
            repeat(3_000) {
                val millis = random.nextLong(from, to)
                val date1904 = random.nextBoolean()
                val serial = CellDates.epochMillisToSerial(millis, date1904, zone)!!
                val back = CellDates.serialToEpochMillis(serial, date1904, zone)!!
                val local = LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), zone)
                if (zone.rules.getValidOffsets(local).size == 2) {
                    // The later occurrence of an ambiguous local time comes back as the earlier one. zh-CN: 有歧义的本地时间回到较早的一次.
                    assertEquals(local, LocalDateTime.ofInstant(Instant.ofEpochMilli(back), zone))
                } else {
                    assertEquals("$id $millis", millis, back)
                }
            }
        }
    }

    private fun at(year: Int, month: Int, day: Int, hour: Int = 0) = LocalDateTime.of(year, month, day, hour, 0)

    private fun instant(text: String): Long = Instant.parse(text).toEpochMilli()

}

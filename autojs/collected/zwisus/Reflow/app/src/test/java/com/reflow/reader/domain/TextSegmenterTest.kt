package com.reflow.reader.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TextSegmenterTest {
    @Test
    fun shortTextStaysInOneSegment() {
        assertEquals(listOf("短文本。"), TextSegmenter.segment("短文本。"))
    }

    @Test
    fun blankTextHasNoSegments() {
        assertTrue(TextSegmenter.segment("   \n\t ").isEmpty())
    }

    @Test
    fun sentenceEndingBreaksOnceSoftLimitIsReached() {
        val text = "甲".repeat(99) + "。" + "乙".repeat(5)
        val segments = TextSegmenter.segment(text)
        assertEquals(2, segments.size)
        assertEquals("甲".repeat(99) + "。", segments[0])
        assertEquals("乙".repeat(5), segments[1])
    }

    @Test
    fun newlineCanTriggerBreakAndTrailingWhitespaceIsTrimmed() {
        val text = "甲".repeat(100) + "\n" + "乙".repeat(10)
        val segments = TextSegmenter.segment(text)
        assertEquals(2, segments.size)
        assertEquals("甲".repeat(100), segments[0])
        assertEquals("乙".repeat(10), segments[1])
    }

    @Test
    fun punctuationAndWhitespaceAreAbsorbedIntoPreviousSegment() {
        val text = "a".repeat(100) + "。！  \n" + "b".repeat(10)
        val segments = TextSegmenter.segment(text)
        assertEquals(2, segments.size)
        assertTrue(segments[0].endsWith("。！"))
        assertEquals("b".repeat(10), segments[1])
    }

    @Test
    fun periodsInsideQuotedSpeechDoNotBreakAtSoftLimit() {
        val text = "“" + "甲".repeat(60) + "。" + "乙".repeat(60) + "。" + "丙".repeat(60) + "”"
        val segments = TextSegmenter.segment(text)
        assertEquals(1, segments.size)
        assertEquals(text, segments[0])
    }

    @Test
    fun unclosedQuoteStillBreaksAtHardLimit() {
        val text = "“" + "甲".repeat(500)
        val segments = TextSegmenter.segment(text)
        assertEquals(2, segments.size)
        assertEquals(400, segments[0].length)
        assertEquals(101, segments[1].length)
        assertTrue(segments[0].startsWith("“"))
    }

    @Test
    fun textWithoutPunctuationIsChunkedAtHardLimit() {
        val segments = TextSegmenter.segment("甲".repeat(850))
        assertEquals(listOf(400, 400, 50), segments.map { it.length })
        assertEquals("甲".repeat(850), segments.joinToString(""))
    }

    @Test
    fun englishQuotesToggleCorrectly() {
        val text = "\"" + "a".repeat(60) + "." + "b".repeat(60) + "\"" + "c".repeat(10)
        val segments = TextSegmenter.segment(text)
        assertEquals(2, segments.size)
        assertTrue(segments[0].startsWith("\""))
        assertTrue(segments[0].endsWith("\""))
        assertEquals("c".repeat(10), segments[1])
    }
}

package com.reflow.reader.domain

import com.reflow.reader.data.RuleMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TextTransformerTest {
    private fun regex(
        text: String,
        pattern: String,
        replacement: String,
    ): String {
        val result = TextTransformer.transform(text, pattern, replacement, RuleMode.REGEX)
        return (result as TransformResult.Success).text
    }

    private fun plain(
        text: String,
        pattern: String,
        replacement: String,
    ): String {
        val result = TextTransformer.transform(text, pattern, replacement, RuleMode.PLAIN)
        return (result as TransformResult.Success).text
    }

    @Test
    fun regexDefaultsToGlobalCaseInsensitiveMultiline() {
        assertEquals("hi WORLD\nhi world\nhi there", regex("Hello WORLD\nhello world\nHELLO there", "hello", "hi"))
        assertEquals("x\nbar\nx", regex("foo\nbar\nfoo", "^foo$", "x"))
    }

    @Test
    fun slashDelimitedRegexUsesItsOwnFlagsAndIsAlwaysGlobal() {
        assertEquals("ABC x\nx", regex("ABC abc\nabc", "/abc/", "x"))
        assertEquals("x x\nx", regex("ABC abc\nabc", "/abc/i", "x"))
        assertEquals("ABC abc\nxyz", regex("ABC abc\nabc", "/^abc$/m", "xyz"))
    }

    @Test
    fun regexSupportsDotAllFlagAndEscapedNewlines() {
        assertEquals("START/END", regex("START\nmiddle\nEND", "/START.*END/s", "START/END"))
        assertEquals("green\npurple", regex("red\nblue", "red\\nblue", "green\\npurple"))
        assertEquals("A\tB", regex("A    B", "\\s+", "\\t"))
    }

    @Test
    fun regexCaptureGroupsAreExpanded() {
        assertEquals("§12 标题", regex("第12章 标题", "第(\\d+)章", "§\$1"))
        assertEquals("2026-12-17", regex("17/12/2026", "(\\d{2})/(\\d{2})/(\\d{4})", "\$3-\$2-\$1"))
        assertEquals("[cat]", regex("cat", "(?<word>cat)", "[\$<word>]"))
    }

    @Test
    fun regexJavaScriptReplacementTokensAreSupported() {
        assertEquals("a[b]-\$-[a]-[c]c", regex("abc", "b", "[\$&]-\$\$-[\$`]-[\$']"))
        assertEquals("\$2-abc", regex("abc", "(a)", "\$2-\$1"))
        assertEquals("cost: \$5", regex("price", "price", "cost: \$\$5"))
    }

    @Test
    fun plainModeReplacesLineByLineWithoutRegexMeaning() {
        assertEquals("猫和狗\n猫", plain("小猫和小狗\n小猫", "小猫\n小狗", "猫\n狗"))
        assertEquals(". axb", plain("a.b axb", "a.b", "."))
        assertEquals("", plain("abcabc", "abc", ""))
    }

    @Test
    fun plainModeHandlesBlankLinesMissingReplacementsAndCrlf() {
        assertEquals("xyy", plain("abc", "a\r\n\r\nb\r\nc", "x\ny"))
        assertEquals("x\ny\t!\nc", plain("a\nc", "a\nb", "x\\ny\\t!"))
        assertEquals("keep C:\\temp", plain("keep C:\\temp", "nope", "x"))
    }

    @Test
    fun validationRejectsEmptyAndInvalidPatterns() {
        assertNotNull(TextTransformer.validate("", RuleMode.REGEX))
        assertNotNull(TextTransformer.validate("", RuleMode.PLAIN))
        assertNotNull(TextTransformer.validate("\n\n", RuleMode.PLAIN))
        val invalid = TextTransformer.validate("(abc", RuleMode.REGEX)
        assertNotNull(invalid)
        assertTrue(invalid!!.contains("正则"))
        assertNull(TextTransformer.validate("(abc)", RuleMode.REGEX))
        assertNull(TextTransformer.validate("a\nb", RuleMode.PLAIN))
    }

    @Test
    fun failedTransformsReturnFriendlyFailure() {
        val invalid = TextTransformer.transform("abc", "(abc", "", RuleMode.REGEX)
        assertTrue(invalid is TransformResult.Failure)
        assertTrue((invalid as TransformResult.Failure).message.contains("正则"))

        val empty = TextTransformer.transform("abc", "", "", RuleMode.REGEX)
        assertEquals("查找内容不能为空", (empty as TransformResult.Failure).message)
    }

    @Test
    fun noMatchLeavesTextUntouched() {
        assertEquals("原始文本", regex("原始文本", "不存在", "x"))
        assertEquals("原始文本", plain("原始文本", "不存在", "x"))
    }
}

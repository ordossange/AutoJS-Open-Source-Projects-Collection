package com.reflow.reader.data

import com.reflow.reader.domain.TextTransformer
import com.reflow.reader.domain.TransformResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DefaultRulesTest {
    private fun apply(rule: RuleScheme, text: String): String =
        (TextTransformer.transform(text, rule.pattern, rule.replacement, rule.mode) as TransformResult.Success).text

    @Test
    fun defaultsCoverChapterTitlesCommentCleanupAndPlainPairs() {
        val rules = AppPreferences.defaultRules()
        assertEquals(3, rules.size)
        assertEquals("章节标题整理", rules[0].name)
        assertEquals("清理 HTML 注释", rules[1].name)
        assertEquals("多词组批量替换", rules[2].name)
        assertTrue(rules[0].id == "chapter-demo")
        assertEquals(RuleMode.PLAIN, rules[2].mode)
    }

    @Test
    fun chapterRuleOnlyMarksRealChapterHeadings() {
        val rule = AppPreferences.defaultRules()[0]
        val text = "第1章 风从纸页间来\n正文。\n第2章 把句子读成一条河"
        assertEquals(
            "【 第 1 节 】风从纸页间来\n正文。\n【 第 2 节 】把句子读成一条河",
            apply(rule, text),
        )
    }

    @Test
    fun commentRuleRemovesCommentsWithoutLeavingPlaceholderText() {
        val rule = AppPreferences.defaultRules()[1]
        val text = "<!-- 草稿 -->\n第1章 标题\n正文\n<!-- 注 -->\n结尾"
        assertEquals("第1章 标题\n正文\n结尾", apply(rule, text))
    }
}

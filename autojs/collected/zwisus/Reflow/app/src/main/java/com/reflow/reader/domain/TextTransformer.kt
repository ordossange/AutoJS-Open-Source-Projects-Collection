package com.reflow.reader.domain

import com.reflow.reader.data.RuleMode
import java.util.regex.PatternSyntaxException

sealed interface TransformResult {
    data class Success(val text: String) : TransformResult
    data class Failure(val message: String) : TransformResult
}

object TextTransformer {
    private val literalRegexForm = Regex("^/([\\s\\S]+)/([a-z]*)$")

    /**
     * Validates a rule without changing any text. Returns null when the rule can run,
     * otherwise a short Chinese message that can be shown next to the field.
     */
    fun validate(patternInput: String, mode: RuleMode): String? {
        if (patternInput.isEmpty()) return "查找内容不能为空"
        return when (mode) {
            RuleMode.PLAIN -> {
                if (patternInput.replace("\r\n", "\n").replace('\r', '\n')
                        .split('\n').none { it.isNotEmpty() }
                ) {
                    "至少填写一行查找内容"
                } else {
                    null
                }
            }

            RuleMode.REGEX -> compileRegex(patternInput).exceptionOrNull()?.message
        }
    }

    fun transform(
        text: String,
        patternInput: String,
        replacementInput: String,
        mode: RuleMode,
    ): TransformResult {
        val validationError = validate(patternInput, mode)
        if (validationError != null) return TransformResult.Failure(validationError)
        return try {
            when (mode) {
                RuleMode.REGEX -> transformRegex(text, patternInput, replacementInput)
                RuleMode.PLAIN -> transformPlain(text, patternInput, replacementInput)
            }
        } catch (e: PatternSyntaxException) {
            TransformResult.Failure(syntaxErrorMessage(e))
        } catch (e: IllegalArgumentException) {
            TransformResult.Failure(e.message ?: "规则执行失败")
        } catch (e: StackOverflowError) {
            TransformResult.Failure("表达式过于复杂，请简化正则后重试")
        }
    }

    private fun transformRegex(
        text: String,
        patternInput: String,
        replacementInput: String,
    ): TransformResult {
        val regex = compileRegex(patternInput).getOrThrow()
        val template = unescapeReplacement(replacementInput)
        val output = StringBuilder(text.length)
        var lastCopied = 0

        for (match in regex.findAll(text)) {
            output.append(text, lastCopied, match.range.first)
            output.append(expandReplacement(template, match, text))
            lastCopied = match.range.last + 1
        }
        output.append(text, lastCopied, text.length)
        return TransformResult.Success(output.toString())
    }

    private fun transformPlain(
        text: String,
        patternInput: String,
        replacementInput: String,
    ): TransformResult {
        val patterns = normalizeNewlines(patternInput).split('\n')
        val replacementLines = normalizeNewlines(replacementInput).split('\n')
        var current = text

        patterns.forEachIndexed { index, find ->
            if (find.isEmpty()) return@forEachIndexed
            val selected = replacementLines.getOrNull(index)
                ?: replacementLines.lastOrNull().orEmpty()
            current = current.replace(find, unescapeReplacement(selected))
        }
        return TransformResult.Success(current)
    }

    private fun compileRegex(patternInput: String): Result<Regex> = try {
        val (pattern, options) = parseRegexInput(patternInput)
        Result.success(Regex(pattern, options))
    } catch (e: PatternSyntaxException) {
        Result.failure(IllegalArgumentException(syntaxErrorMessage(e)))
    }

    private data class ParsedRegex(
        val pattern: String,
        val options: Set<RegexOption>,
    )

    private fun parseRegexInput(input: String): ParsedRegex {
        val literal = literalRegexForm.matchEntire(input)
        val pattern: String
        val flags: String
        if (literal != null) {
            pattern = literal.groupValues[1]
            flags = literal.groupValues[2]
        } else {
            pattern = unescapePattern(input)
            flags = "im"
        }
        val options = buildSet {
            if ('i' in flags) add(RegexOption.IGNORE_CASE)
            if ('m' in flags) add(RegexOption.MULTILINE)
            if ('s' in flags) add(RegexOption.DOT_MATCHES_ALL)
        }
        return ParsedRegex(pattern, options)
    }

    /**
     * Expands JavaScript-style replacement tokens used by the original script:
     * $1..$99, $&, $`, $', $$ and $<name>.
     */
    private fun expandReplacement(template: String, match: MatchResult, source: String): String {
        if ('$' !in template) return template
        val out = StringBuilder(template.length + 16)
        var i = 0
        while (i < template.length) {
            val ch = template[i]
            if (ch != '$' || i == template.lastIndex) {
                out.append(ch)
                i++
                continue
            }
            when (val next = template[i + 1]) {
                '$' -> {
                    out.append('$')
                    i += 2
                }

                '&' -> {
                    out.append(match.value)
                    i += 2
                }

                '`' -> {
                    out.append(source, 0, match.range.first)
                    i += 2
                }

                '\'' -> {
                    out.append(source, match.range.last + 1, source.length)
                    i += 2
                }

                '<' -> {
                    val end = template.indexOf('>', i + 2)
                    if (end < 0) {
                        out.append('$')
                        i++
                    } else {
                        val name = template.substring(i + 2, end)
                        out.append(namedGroupValue(match, name) ?: template.substring(i, end + 1))
                        i = end + 1
                    }
                }

                in '1'..'9' -> {
                    var digits = 1
                    var group = next - '0'
                    if (i + 2 < template.length && template[i + 2] in '0'..'9') {
                        val twoDigit = group * 10 + (template[i + 2] - '0')
                        if (twoDigit <= match.groups.size - 1) {
                            group = twoDigit
                            digits = 2
                        }
                    }
                    if (group <= match.groups.size - 1) {
                        out.append(match.groups[group]?.value.orEmpty())
                        i += 1 + digits
                    } else {
                        out.append('$')
                        i++
                    }
                }

                else -> {
                    out.append('$')
                    i++
                }
            }
        }
        return out.toString()
    }

    private fun namedGroupValue(match: MatchResult, name: String): String? = try {
        match.groups[name]?.value
    } catch (_: IllegalArgumentException) {
        null
    }

    private fun unescapePattern(input: String): String =
        input.replace("\\n", "\n").replace("\\t", "\t")

    private fun unescapeReplacement(input: String): String =
        input.replace("\\n", "\n").replace("\\t", "\t")

    private fun normalizeNewlines(input: String): String =
        input.replace("\r\n", "\n").replace('\r', '\n')

    private fun syntaxErrorMessage(error: PatternSyntaxException): String {
        val detail = error.description?.takeIf { it.isNotBlank() } ?: "无法解析表达式"
        val position = if (error.index >= 0) "（位置 ${error.index}）" else ""
        return "正则语法错误：$detail$position"
    }
}

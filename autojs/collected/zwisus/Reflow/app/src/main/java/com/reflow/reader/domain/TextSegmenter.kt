package com.reflow.reader.domain

/**
 * Splits a long article into TTS-friendly chunks while trying not to break a quoted
 * monologue in the middle. This is a faithful Kotlin port of the original AutoJS
 * algorithm, with the same 100 / 350 / 400 character thresholds.
 */
object TextSegmenter {
    const val SOFT_LIMIT = 100
    const val PAUSE_LIMIT = 350
    const val HARD_LIMIT = 400

    private val endChars = setOf('。', '！', '？', '!', '?', '\n')
    private val pauseChars = setOf('，', '；', '：', ',', ';')
    private const val CLOSING_QUOTES = "”’'\""
    private const val OPENING_QUOTES = "“‘"

    fun segment(
        text: String,
        softLimit: Int = SOFT_LIMIT,
        pauseLimit: Int = PAUSE_LIMIT,
        hardLimit: Int = HARD_LIMIT,
    ): List<String> {
        if (text.isBlank()) return emptyList()

        val result = ArrayList<String>()
        val buffer = StringBuilder()
        var inQuotes = false
        var i = 0
        val length = text.length

        while (i < length) {
            val ch = text[i]
            buffer.append(ch)
            inQuotes = nextQuoteState(inQuotes, ch)

            val isEnd = ch in endChars
            val isPause = ch in pauseChars
            val isQuoteEnd = ch == '”' || ch == '"' || ch == '’'
            val size = buffer.length

            val shouldBreak = if (!inQuotes) {
                (size >= softLimit && (isEnd || isQuoteEnd)) ||
                    (size >= pauseLimit && isPause) ||
                    size >= hardLimit
            } else {
                size >= hardLimit
            }

            if (shouldBreak) {
                // Absorb immediately following punctuation and whitespace so a chunk
                // never starts with a lonely comma, period or closing quote.
                while (i + 1 < length && isAbsorbable(text[i + 1])) {
                    i++
                    val next = text[i]
                    buffer.append(next)
                    inQuotes = nextQuoteState(inQuotes, next)
                }
                val segment = buffer.toString().trim()
                if (segment.isNotEmpty()) result.add(segment)
                buffer.clear()
            }
            i++
        }

        val tail = buffer.toString().trim()
        if (tail.isNotEmpty()) result.add(tail)
        return result
    }

    private fun nextQuoteState(current: Boolean, ch: Char): Boolean = when (ch) {
        '“' -> true
        '”' -> false
        '"' -> !current
        else -> current
    }

    private fun isAbsorbable(ch: Char): Boolean =
        ch.isWhitespace() || ch in endChars || ch in pauseChars || ch in CLOSING_QUOTES || ch in "…" || ch == '：' || ch == '；'
}

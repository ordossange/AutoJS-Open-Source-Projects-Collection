package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv

/**
 * The delimiter of csv text and how consistent the field counts are with it ([confidence], 0 to 1).
 * zh-CN: csv 文本的分隔符, 以及按它切分后字段数的一致程度 ([confidence], 0 到 1).
 */
class SniffedDelimiter(val delimiter: Char, val confidence: Double)

/**
 * Picks the delimiter of csv text from the first 64 KB (roadmap D16, P2.6). Every candidate (`,` `;` tab `|`) splits
 * the sample into records, honouring quotes (a delimiter or line break inside quotes does not count); the candidate
 * whose most frequent field count is above 1 and shared by the largest part of the records wins, more fields breaking
 * a tie, then the order of the candidates. A truncated last record of a partial sample is left out. Without a winner
 * the text is one column and the comma is answered with confidence 0.
 * zh-CN: 按前 64 KB 选出 csv 文本的分隔符 (路线图 D16, P2.6). 每个候选 (`,` `;` tab `|`) 都把样本切成记录, 识别引号 (引号内的分隔符
 * 与换行不计); 出现最多的字段数大于 1 且为最多记录所共有的候选胜出, 平局时字段多者优先, 再按候选顺序. 不完整样本的最后一条截断
 * 记录不计入. 没有胜者时文本只有一列, 回答逗号, 把握为 0.
 */
object DelimiterSniffer {

    const val TAB = '\t'

    val CANDIDATES: List<Char> = listOf(',', ';', TAB, '|')

    /** Records looked at per candidate. zh-CN: 每个候选查看的记录数. */
    private const val MAX_RECORDS = 1000

    fun sniff(text: CharSequence, complete: Boolean, candidates: List<Char> = CANDIDATES): SniffedDelimiter {
        var best: SniffedDelimiter? = null
        var bestScore = 0.0
        for (candidate in candidates) {
            val counts = fieldCounts(text, candidate, complete)
            if (counts.isEmpty()) continue
            val frequency = counts.groupingBy { it }.eachCount()
            val (mode, hits) = frequency.entries.maxWith(compareBy<Map.Entry<Int, Int>> { it.value }.thenBy { it.key }).toPair()
            if (mode <= 1) continue
            val consistency = hits.toDouble() / counts.size
            val score = consistency + minOf(mode, 50) * 1e-4
            if (score > bestScore) {
                bestScore = score
                best = SniffedDelimiter(candidate, consistency)
            }
        }
        return best ?: SniffedDelimiter(candidates.first(), 0.0)
    }

    /** Field counts of the non-empty records. zh-CN: 非空记录的字段数. */
    internal fun fieldCounts(text: CharSequence, delimiter: Char, complete: Boolean): List<Int> {
        val counts = ArrayList<Int>()
        var fields = 1
        var empty = true
        var inQuotes = false
        var fieldStart = true
        var i = 0
        val length = text.length
        while (i < length && counts.size < MAX_RECORDS) {
            val c = text[i]
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < length && text[i + 1] == '"') i++ else inQuotes = false
                }
            } else when (c) {
                '"' -> if (fieldStart) inQuotes = true
                delimiter -> {
                    fields++
                    empty = false
                    fieldStart = true
                    i++
                    continue
                }
                '\r', '\n' -> {
                    if (c == '\r' && i + 1 < length && text[i + 1] == '\n') i++
                    if (!empty) counts += fields
                    fields = 1
                    empty = true
                    fieldStart = true
                    i++
                    continue
                }
            }
            empty = false
            fieldStart = false
            i++
        }
        // The last record counts when the text is complete or it ended with a line break. zh-CN: 文本完整或以换行结束时计入最后一条.
        if (!empty && complete && counts.size < MAX_RECORDS) counts += fields
        return counts
    }

}

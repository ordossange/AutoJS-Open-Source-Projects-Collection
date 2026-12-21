package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import java.io.InputStream
import java.io.OutputStream

/**
 * The `csvRecode` operation (roadmap P2.6): streams csv text from one encoding and delimiter to another, record by
 * record, so memory stays flat for any size. The source encoding is detected unless `sourceEncoding` names it, the
 * source delimiter is sniffed; the output keeps the source encoding and delimiter unless `encoding` / `delimiter`
 * name others, writes a byte order mark for Unicode encodings unless `bom` is false, re-quotes fields by the writer's
 * rules and ends records with CRLF.
 * zh-CN: `csvRecode` 操作 (路线图 P2.6): 逐条记录把 csv 文本从一种编码与分隔符流式转为另一种, 内存占用与文件大小无关. 除非
 * `sourceEncoding` 指定, 否则探测源编码; 源分隔符靠嗅探. 输出沿用源编码与分隔符, 除非 `encoding` / `delimiter` 另行指定;
 * Unicode 编码默认写字节顺序标记 (`bom: false` 关闭); 字段按写出规则重新加引号, 记录以 CRLF 结束.
 */
object CsvRecode {

    class Request(
        val format: String?,
        val sourceEncoding: String?,
        val encoding: String?,
        val delimiter: String?,
        val bom: Boolean,
        val quoteAll: Boolean = false,
        val lineEnd: String = CsvWriter.CRLF,
    )

    class Result(val source: CsvDialect, val encoding: String, val delimiter: Char, val bom: Boolean, val records: Long, val columns: Int, val replaced: Int, val openQuotes: Int)

    fun run(input: InputStream, output: OutputStream, request: Request, op: Op?, progress: (Long) -> Unit = {}): Result {
        val counting = CountingInputStream(input)
        val sample = CsvText.sample(counting)
        val dialect = CsvText.dialect(sample, request.format, request.sourceEncoding, null)
        val charset = if (request.encoding.isNullOrBlank()) dialect.encoding.charset else EncodingDetector.forName(request.encoding)
        val delimiter = if (request.delimiter.isNullOrEmpty()) dialect.delimiter else CsvText.delimiter(request.delimiter)
        var columns = 0
        Rfc4180Parser(CsvText.reader(sample.stream, dialect.encoding), dialect.delimiter).use { parser ->
            val writer = CsvWriter(output, charset, delimiter, request.bom, request.quoteAll, request.lineEnd)
            while (true) {
                op?.checkCancelled()
                val record = parser.next() ?: break
                if (record.size > columns) columns = record.size
                writer.writeRecord(record)
                if ((parser.row and 0xFF) == 0) progress(counting.count)
            }
            writer.flush()
            progress(counting.count)
            return Result(dialect, writer.charset.name(), delimiter, writer.bomWritten, writer.records, columns, writer.replaced, parser.warnings)
        }
    }

}

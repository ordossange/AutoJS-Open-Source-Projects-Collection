package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.formula

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.BookOpener
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.io.OutputStream

/**
 * The `recalc` run operation (roadmap P2.4, D14, D57): opens [run]'s source in full, evaluates every formula with
 * [Evaluator] and writes the workbook in its own format, encrypted again with the password it was opened with. The result
 * is the document of [Saver.save], whose `warnings` carry those of the evaluation. A csv or tsv file has no formulas and
 * is copied as is.
 * zh-CN: `recalc` 的 run 操作 (路线图 P2.4, D14, D57): 完整打开 [run] 的源文件, 用 [Evaluator] 计算每个公式, 以其自身格式写出, 并用打开时的
 * 密码重新加密. 结果是 [Saver.save] 的文档, 其 `warnings` 带有计算的警告. csv 或 tsv 文件没有公式, 原样复制.
 */
object Recalc {

    /**
     * Recalculates [source] (a temporary copy the caller owns; an encrypted package is decrypted in place) into [out],
     * which stays open. [tempDir] holds the intermediate files of the save.
     * zh-CN: 把 [source] (调用方持有的临时副本; 加密的包会被就地解密) 重算后写入 [out], [out] 保持打开. [tempDir] 存放保存的中间文件.
     */
    fun run(source: File, displayName: String?, password: String?, out: OutputStream, tempDir: File, op: Op? = null): LinkedHashMap<String, Any?> {
        val book = BookOpener.open(source, BookOpener.Request(mode = XlsxContract.MODE_FULL, displayName = displayName, password = password), op)
        val editor = try {
            BookEditor.of(book, op)
        } catch (e: Throwable) {
            runCatching { book.close() }
            throw e
        }
        try {
            // Every formula is evaluated, whatever the caches hold. zh-CN: 不论缓存值如何, 每个公式都要计算.
            editor.stale = true
            return Saver.save(editor, null, editor.poi.encryption?.password, true, out, tempDir, op)
        } finally {
            // The editor owns the workbook; a csv overlay also closes the file it reads.
            // zh-CN: 编辑器持有工作簿; csv 叠加层还要关闭它读取的文件.
            runCatching { editor.close() }
            editor.source?.let { runCatching { it.close() } }
        }
    }

}

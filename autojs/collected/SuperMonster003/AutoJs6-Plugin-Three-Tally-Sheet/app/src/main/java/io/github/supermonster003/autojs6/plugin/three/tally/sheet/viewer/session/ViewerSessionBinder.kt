package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.session

import android.content.Context
import android.os.Bundle
import android.os.ParcelFileDescriptor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.service.Answers
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.service.CallerGuard
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.service.ChunkInput
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.SheetSelector
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxBundles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxOptions
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerEntry
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.ViewerFiles
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ColumnSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSource
import org.autojs.plugin.xlsx.api.IXlsxViewerSession
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxOps

/**
 * The Binder face of a [ViewerSession] (roadmap P3.4), usable only by the uid that opened it. Calls after the host side
 * ended (its `close`, a replacement, a timeout or the user closing the viewer) fail with `SESSION_CLOSED`; `close` itself
 * may be repeated.
 * zh-CN: [ViewerSession] 的 Binder 接口 (路线图 P3.4), 只有打开它的 uid 可以使用. 宿主一侧结束之后 (宿主 `close`, 被取代, 超时或用户
 * 关闭查看器) 的调用以 `SESSION_CLOSED` 失败; `close` 本身可以重复调用.
 */
internal class ViewerSessionBinder(
    private val context: Context,
    private val owner: CallerGuard,
    private val session: ViewerSession,
) : IXlsxViewerSession.Stub() {

    override fun getState(): Bundle {
        owner.check()
        if (!session.hostOpen) return Answers.failure(session.version, closed())
        return try {
            session.state()
        } catch (e: Throwable) {
            Answers.failure(session.version, e)
        }
    }

    override fun update(options: Bundle?, source: ParcelFileDescriptor?): Bundle {
        owner.check()
        return try {
            Answers.answer(options) { opts, answer ->
                if (!session.hostOpen) throw closed()
                if (opts.has(XlsxContract.KEY_CHUNK_BYTES)) {
                    val rows = ChunkInput.rows(options, opts, source, UPDATE)
                    if (!session.options.rows) throw XlsxFailure.invalid("update of a file session takes a file, not rows")
                    session.updateRows(opts.int(XlsxContract.KEY_CHUNK_INDEX) ?: 0, rows)
                    answer.putInt(XlsxContract.KEY_ROW_COUNT, rows.size)
                } else if (source != null) {
                    if (session.options.rows) throw XlsxFailure.invalid("update of a row session takes rows, not a file")
                    val read = session.fileOptions.with(opts)
                    val file = SessionFiles.open(context, source, opts, read, session.options)
                    session.fileOptions = read
                    session.updateFile(file)
                } else {
                    throw XlsxFailure.invalid("update needs a row chunk or a source descriptor")
                }
            }
        } finally {
            runCatching { source?.close() }
        }
    }

    override fun select(options: Bundle?) {
        owner.check()
        try {
            XlsxBundles.checkRequestSize(options)
            val opts = XlsxBundles.options(options)
            if (!session.hostOpen) throw closed()
            val max = SheetLimits.XLSX.maxRows
            val row = opts.int(XlsxContract.KEY_ROW) ?: throw XlsxFailure.invalid("select needs ${XlsxContract.KEY_ROW}")
            if (row !in 1..max) throw XlsxFailure.rangeInvalid("row $row is outside 1..$max")
            val column = opts.int(XlsxContract.KEY_COL)?.also {
                if (it !in 1..SheetLimits.XLSX.maxColumns) throw XlsxFailure.rangeInvalid("col $it is outside 1..${SheetLimits.XLSX.maxColumns}")
            }
            session.select(row, column)
        } catch (e: Throwable) {
            throw Answers.rethrow(e)
        }
    }

    override fun close(options: Bundle?) {
        owner.check()
        val finish = runCatching { XlsxBundles.options(options).boolean(XlsxContract.KEY_FINISH, false) }.getOrDefault(false)
        if (finish) session.endHost(XlsxContract.REASON_FINISHED, true) else session.endHost(null, false)
    }

    private fun closed() = XlsxFailure.sessionClosed("the viewer session is closed")

    private companion object {

        const val UPDATE = "${XlsxOps.OPEN_VIEWER}.update"

    }

}

/**
 * Opens the file of a session synchronously, so a missing sheet, a password or a broken file reaches the script as the
 * answer of `openViewer` or `update`.
 * zh-CN: 同步打开会话的文件, 使缺少的工作表, 密码或损坏的文件作为 `openViewer` 或 `update` 的应答报给脚本.
 */
internal object SessionFiles {

    /**
     * Copies [source], opens it as [read] says and picks the sheet: the selector of [request] when it names one, else the
     * session's when the file has it, else the first visible sheet; the session `columns` pick and order the columns.
     * zh-CN: 复制 [source], 按 [read] 打开并选取工作表: [request] 指定了工作表时用它的选择器, 否则在文件含有会话的工作表时用会话的,
     * 再否则用第一个可见工作表; 会话的 `columns` 选取并排列各列.
     */
    fun open(context: Context, source: ParcelFileDescriptor, request: XlsxOptions, read: FileOptions, session: SessionOptions): OpenedFile {
        val displayName = request.string(XlsxContract.KEY_DISPLAY_NAME) ?: session.displayName
        val entry: ViewerEntry = ViewerFiles.copy(context, source, displayName)
        var opened: ViewerSource? = null
        try {
            opened = ViewerFiles.open(entry, read.password, read.format, read.encoding, read.delimiter)
            val named = request.sheet()
            val sheet = if (named != SheetSelector.FirstVisible) {
                SessionOptions.resolve(opened.sheets, named)
            } else {
                // An `update` naming no sheet keeps the session's sheet when the new file has it. zh-CN: 未指定工作表的 `update` 在新文件含有会话的工作表时沿用它.
                runCatching { SessionOptions.resolve(opened.sheets, session.sheet) }.getOrNull()
                    ?: SessionOptions.resolve(opened.sheets, SheetSelector.FirstVisible)
            }
            val columns = session.columns
            val shown = if (columns == null) opened else {
                val map = IntArray(columns.size) { SessionOptions.letterIndex(columns[it].key) ?: throw XlsxFailure.invalid("column key '${columns[it].key}' is not a column letter") }
                if (map.any { it > opened.limits.maxColumns }) throw XlsxFailure.rangeInvalid("a column is beyond the ${opened.limits.maxColumns} columns of the file")
                ColumnSource(opened, columns, map)
            }
            return OpenedFile(shown, entry, sheet.index)
        } catch (e: Throwable) {
            runCatching { opened?.close() }
            ViewerFiles.release(entry)
            throw e
        }
    }

}

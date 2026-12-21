package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.csv.CsvText
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.BookEditor
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.write.Saver
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PagedSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.PoiSource
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source.ViewerSource
import org.apache.poi.ss.usermodel.CellType

/**
 * Whether the viewer's content can be edited and the editor that edits it (roadmap P3.2, D132, D133).
 * zh-CN: 查看器的内容能否编辑, 以及编辑它的编辑器 (路线图 P3.2, D132, D133).
 */
internal object EditEntry {

    /**
     * Why [source] cannot be edited, or null. [fileBytes] is the size of the file, [session] tells a script session
     * shows the content and [cellLimit] is what the device can edit now (D132).
     * zh-CN: [source] 无法编辑的原因, 或 null. [fileBytes] 为文件大小, [session] 表示内容来自脚本会话, [cellLimit] 为本机当前可编辑的单元格数 (D132).
     */
    fun block(source: ViewerSource?, fileBytes: Long, session: Boolean, cellLimit: Long, op: Op? = null, csvCells: ((Long) -> Unit)? = null): EditLimits.Block? {
        if (session) return EditLimits.Block.SESSION
        val limit = minOf(cellLimit, EditLimits.MAX_CELLS)
        return when (source) {
            is PoiSource -> when {
                fileBytes > EditLimits.MAX_FILE_BYTES -> EditLimits.Block.FILE_SIZE
                EditLimits.cells(source.book.workbook) > EditLimits.MAX_CELLS -> EditLimits.Block.CELLS
                else -> null
            }
            // Every csv or tsv within these bounds is loaded whole for editing (D465, Q263 (c)); [op] cancels the count and
            // [csvCells] gets it. zh-CN: 在这些上限之内的 csv 或 tsv 都整份载入以供编辑 (D465, Q263 (c)); [op] 可取消计数, [csvCells] 得到计数.
            is PagedSource -> when (val book = source.book) {
                is CsvBook -> when {
                    fileBytes > EditLimits.MAX_FILE_BYTES -> EditLimits.Block.FILE_SIZE
                    else -> {
                        val cells = EditLimits.cells(book, limit, op)
                        if (cells > limit) {
                            EditLimits.Block.CELLS
                        } else {
                            csvCells?.invoke(cells)
                            null
                        }
                    }
                }
                else -> if (fileBytes > EditLimits.MAX_FILE_BYTES) EditLimits.Block.FILE_SIZE else EditLimits.Block.PAGED
            }
            else -> EditLimits.Block.UNSUPPORTED
        }
    }

    /**
     * The editor of [source], which [block] allowed. A workbook is taken over from the source; a csv or tsv file is
     * loaded into a sheet whose fields stay text unless they read back as the same number, so saving writes every
     * untouched field as it was (D136).
     * zh-CN: [block] 允许编辑的 [source] 的编辑器. 工作簿从来源接管; csv 或 tsv 文件载入工作表, 字段保持文本, 只有能原样读回的数字才成为数字,
     * 因此保存时未改动的字段原样写出 (D136).
     */
    fun editor(source: ViewerSource, op: Op? = null, progress: ((Float) -> Unit)? = null, cells: Long = 0): BookEditor = when (source) {
        is PoiSource -> BookEditor.of(source.release())
        is PagedSource -> csvEditor(source.book as CsvBook, op, progress, cells)
        else -> throw IllegalArgumentException("${source.javaClass.simpleName} cannot be edited")
    }

    /**
     * Loads [csv] whole. [op] cancels the load (the viewer closed); [progress] gets the share done, 0 - 1, now and then,
     * out of the [cells] counted by [block] (D465).
     * zh-CN: 整份载入 [csv]. [op] 可取消载入 (查看器已关闭); [progress] 不时得到完成的比例 (0 - 1), 以 [block] 数出的 [cells] 为总数 (D465).
     */
    fun csvEditor(csv: CsvBook, op: Op? = null, progress: ((Float) -> Unit)? = null, cells: Long = 0): BookEditor {
        val total = cells.toFloat()
        val report = progress?.takeIf { cells > 0 }
        val editor = BookEditor.of(csv, op)
        try {
            editor.materialize(op, report?.let { r -> { made: Long -> r(MAKE_SHARE * made / total) } })
            var seen = 0L
            for (row in editor.workbook.getSheetAt(0)) {
                if ((row.rowNum and 0x3FF) == 0) {
                    op?.checkCancelled()
                    report?.invoke(MAKE_SHARE + (1 - MAKE_SHARE) * seen / total)
                }
                for (cell in row) {
                    seen++
                    if (cell.cellType != CellType.STRING) continue
                    val text = cell.stringCellValue
                    val number = CsvText.number(text) ?: continue
                    if (Saver.plain(number) == text) cell.setCellValue(number)
                }
            }
            editor.edited()
        } catch (e: Throwable) {
            editor.close()
            throw e
        }
        return editor
    }

    /**
     * The share of a whole csv load that making the cells takes; the rest is reading numbers back (measured with
     * `ViewerOpenTimeDeviceTest.csvLoadedWhole`, appendix F).
     * zh-CN: 整份载入 csv 时生成单元格所占的比例; 其余为把数字读回 (以 `ViewerOpenTimeDeviceTest.csvLoadedWhole` 测得, 附录 F).
     */
    const val MAKE_SHARE = 0.8f

}

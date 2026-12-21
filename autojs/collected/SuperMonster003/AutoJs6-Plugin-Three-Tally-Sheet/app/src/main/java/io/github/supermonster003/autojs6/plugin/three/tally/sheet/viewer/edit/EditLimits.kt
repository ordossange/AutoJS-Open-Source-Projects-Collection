package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read.CsvBook
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import org.apache.poi.ss.usermodel.Workbook

/**
 * Bounds of the viewer's editor (roadmap P3.2, D132 - D136).
 * zh-CN: 查看器编辑器的各项上限 (路线图 P3.2, D132 - D136).
 */
internal object EditLimits {

    /** Files larger than this open read only (D132). zh-CN: 超过此大小的文件只读打开 (D132). */
    const val MAX_FILE_BYTES = 20L * 1024 * 1024

    /** Cells an editable workbook holds at most, under the free heap bound of the device (D132). zh-CN: 可编辑工作簿至多容纳的单元格数, 另受本机空闲堆约束 (D132). */
    const val MAX_CELLS = 1_000_000L

    /** Undo steps kept. zh-CN: 保留的撤销步数. */
    const val HISTORY = 50

    /** Checkpoint files kept; older steps are dropped beyond them (D134). zh-CN: 保留的检查点文件数; 超出时丢弃更早的步骤 (D134). */
    const val CHECKPOINTS = 10

    /** Cells a clear undoes from a snapshot; more take a checkpoint (D134). zh-CN: 清除内容时以快照撤销的单元格数上限; 更多时使用检查点 (D134). */
    const val SNAPSHOT_CELLS = 20_000

    /** Cells (or rows) one style or height change covers at most. zh-CN: 一次样式或行高改动至多覆盖的单元格 (或行) 数. */
    const val MAX_RANGE_CELLS = 200_000L

    /** Formulas evaluated after every edit; a larger workbook evaluates only the edited cells until it is saved (D135). zh-CN: 每次编辑后全部重算的公式数上限; 更大的工作簿只计算被编辑的单元格, 保存时再全部计算 (D135). */
    const val RECALC_ALL = 10_000

    /** Why the editor is not available for a file. zh-CN: 文件无法进入编辑的原因. */
    enum class Block {

        /** A script session shows the content (D133). zh-CN: 内容来自脚本会话 (D133). */
        SESSION,

        /** The file is larger than [MAX_FILE_BYTES]. zh-CN: 文件超过 [MAX_FILE_BYTES]. */
        FILE_SIZE,

        /** The cells are more than the device can edit. zh-CN: 单元格数超过本机可编辑上限. */
        CELLS,

        /** The workbook was opened paged. zh-CN: 工作簿以分页方式打开. */
        PAGED,

        /** The content cannot be written back, such as an in-memory table. zh-CN: 内容无法写回, 例如内存表格. */
        UNSUPPORTED,

    }

    /** Cells [workbook] holds. zh-CN: [workbook] 持有的单元格数. */
    fun cells(workbook: Workbook): Long {
        var count = 0L
        for (index in 0 until workbook.numberOfSheets) {
            for (row in workbook.getSheetAt(index)) count += row.physicalNumberOfCells
        }
        return count
    }

    /**
     * Cells of [csv], counted up to [limit]: the fields that hold text, which become cells when the file is loaded
     * for editing; [limit] + 1 when there are more. [op] cancels the count (the viewer closed, D465).
     * zh-CN: [csv] 的单元格数, 最多数到 [limit]: 有内容的字段在载入编辑时成为单元格; 更多时返回 [limit] + 1. [op] 可取消计数 (查看器已关闭, D465).
     */
    fun cells(csv: CsvBook, limit: Long, op: Op? = null): Long {
        var count = 0L
        csv.cursor(1, op, csv.parse).use { cursor ->
            while (true) {
                val row = cursor.next() ?: break
                count += row.cells.size
                if (count > limit) return limit + 1
            }
        }
        return count
    }

}

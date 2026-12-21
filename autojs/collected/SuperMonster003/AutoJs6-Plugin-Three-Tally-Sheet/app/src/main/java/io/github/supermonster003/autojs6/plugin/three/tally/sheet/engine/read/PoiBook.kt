package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.read

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRange
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.SheetLimits
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.BookEncryption
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.PasswordProbe
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.crypto.XlsCrypto
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.session.Op
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.EncryptedDocumentException
import org.apache.poi.hssf.usermodel.HSSFWorkbook
import org.apache.poi.openxml4j.opc.OPCPackage
import org.apache.poi.openxml4j.opc.PackageAccess
import org.apache.poi.openxml4j.util.ZipSecureFile
import org.apache.poi.poifs.filesystem.POIFSFileSystem
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.FormulaError
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.xssf.usermodel.XSSFCell
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.File
import java.util.concurrent.locks.ReentrantReadWriteLock
import kotlin.concurrent.read
import kotlin.concurrent.write

/**
 * A workbook loaded whole into the POI user model (`full` mode, roadmap D7, P2.2): XSSF for xlsx / xlsm, opened from
 * the temporary copy (read-write, so the writing side of P2.3 can save it to another stream; closing reverts, the copy
 * is never written back), HSSF for xls. The used range of a sheet covers every row and cell POI holds, blank cells with
 * a style included. [sheets] is computed on first use and recomputed after [invalidate] (the writing side calls it
 * after every edit).
 * zh-CN: 整体载入 POI 用户模型的工作簿 (`full` 模式, 路线图 D7, P2.2): xlsx / xlsm 用 XSSF, 从临时副本打开 (读写方式, 以便 P2.3
 * 的写入一侧把它保存到另一个流; 关闭时还原, 从不写回副本); xls 用 HSSF. 工作表的已用范围覆盖 POI 持有的全部行与单元格, 含带样式
 * 的空白单元格. [sheets] 首次使用时计算, [invalidate] 之后重新计算 (写入一侧每次编辑后调用).
 */
class PoiBook private constructor(
    val workbook: Workbook,
    private val release: () -> Unit,
    override val format: String,
    override val sizeBytes: Long,
) : Book {

    override val mode: String get() = XlsxContract.MODE_FULL

    override var encryption: BookEncryption? = null

    /**
     * Warnings of the load, listed in `info().warnings` (an ods import counts what it dropped, roadmap P7.1, D245).
     * zh-CN: 载入时的警告, 列在 `info().warnings` 中 (ods 导入按种类计数丢弃的内容, 路线图 P7.1, D245).
     */
    var warnings: List<String> = emptyList()

    override fun infoExtras(): Map<String, Any?> = if (warnings.isEmpty()) emptyMap() else mapOf("warnings" to warnings)

    override val limits: SheetLimits = SheetLimits.forFormat(format)

    override val date1904: Boolean = when (workbook) {
        is XSSFWorkbook -> workbook.isDate1904
        is HSSFWorkbook -> workbook.internalWorkbook.isUsing1904DateWindowing
        else -> false
    }

    @Volatile
    private var cachedSheets: List<SheetMeta>? = null

    override val sheets: List<SheetMeta>
        get() = cachedSheets ?: (0 until workbook.numberOfSheets).map { index ->
            val sheet = workbook.getSheetAt(index)
            SheetMeta(sheet.sheetName, index + 1, workbook.isSheetHidden(index) || workbook.isSheetVeryHidden(index), usedRange(sheet))
        }.also { cachedSheets = it }

    /** Drops the cached [sheets] after an edit. zh-CN: 编辑之后丢弃缓存的 [sheets]. */
    fun invalidate() {
        cachedSheets = null
    }

    override fun layout(sheet: SheetMeta, op: Op?): SheetLayout {
        val poi = poiSheet(sheet)
        val merges = poi.mergedRegions.map { CellRange(it.firstRow + 1, it.firstColumn + 1, it.lastRow + 1, it.lastColumn + 1) }
        val pane = poi.paneInformation?.takeIf { it.isFreezePane }
        return SheetLayout(merges, pane?.horizontalSplitPosition?.toInt() ?: 0, pane?.verticalSplitPosition?.toInt() ?: 0, autoFilter(poi, sheet.index - 1))
    }

    override fun cursor(sheet: SheetMeta, fromRow: Int, op: Op?): SheetCursor {
        val poi = poiSheet(sheet)
        val last = poi.lastRowNum
        return object : SheetCursor {
            private var next = maxOf(fromRow - 1, poi.firstRowNum.coerceAtLeast(0))

            override fun next(): RawRow? {
                while (next <= last) {
                    val row = poi.getRow(next++) ?: continue
                    op?.checkCancelled()
                    val cells = ArrayList<CellData>(maxOf(row.physicalNumberOfCells, 0))
                    for (cell in row) cells += convert(cell)
                    return RawRow(row.rowNum + 1, cells)
                }
                return null
            }

            override fun close() = Unit
        }
    }

    override fun cell(sheet: SheetMeta, ref: CellRef, op: Op?): CellData? =
        poiSheet(sheet).getRow(ref.row - 1)?.getCell(ref.column - 1)?.let { convert(it) }

    override fun close() {
        release()
    }

    private fun poiSheet(sheet: SheetMeta): Sheet = workbook.getSheetAt(sheet.index - 1)

    internal fun convert(cell: Cell): CellData {
        val column = cell.columnIndex + 1
        val style = cell.cellStyle
        val styleIndex = style.index.toInt() and 0xFFFF
        val formatIndex = style.dataFormat.toInt() and 0xFFFF
        val formatString = style.dataFormatString
        if (cell.cellType != CellType.FORMULA) return value(cell, cell.cellType, column, styleIndex, formatIndex, formatString, null)
        val formula = try {
            cell.cellFormula
        } catch (_: RuntimeException) {
            null
        }
        if (cell is XSSFCell && !cell.ctCell.isSetV) return CellData.blank(column, styleIndex, formula, formatIndex, formatString)
        return value(cell, cell.cachedFormulaResultType, column, styleIndex, formatIndex, formatString, formula)
    }

    private fun value(cell: Cell, type: CellType, column: Int, style: Int, formatIndex: Int, formatString: String?, formula: String?): CellData = when (type) {
        CellType.NUMERIC -> CellData.number(column, cell.numericCellValue, formatIndex, formatString, date1904, style, formula)
        CellType.STRING -> CellData.string(column, cell.richStringCellValue?.string.orEmpty(), style, formula, formatIndex, formatString)
        CellType.BOOLEAN -> CellData.boolean(column, cell.booleanCellValue, style, formula)
        CellType.ERROR -> CellData.error(column, errorText(cell.errorCellValue), style, formula)
        else -> CellData.blank(column, style, formula, formatIndex, formatString)
    }

    private fun autoFilter(sheet: Sheet, index: Int): String? = when (sheet) {
        is XSSFSheet -> sheet.ctWorksheet.takeIf { it.isSetAutoFilter }?.autoFilter?.ref
        else -> workbook.allNames.firstOrNull { it.nameName == FILTER_DATABASE && it.sheetIndex == index }
            ?.refersToFormula?.substringAfterLast('!')?.replace("$", "")
    }

    companion object {

        private const val FILTER_DATABASE = "_FilterDatabase"

        /**
         * The zip bomb thresholds of POI are process wide (roadmap P0.1 conclusion): every XSSF open reads them under the
         * read lock, and an open with `zipBombCheck: false` relaxes them under the write lock and restores them before
         * it lets go.
         * zh-CN: POI 的 Zip 炸弹阈值是进程级的 (路线图 P0.1 结论): 每次 XSSF 打开都在读锁下读取, 带 `zipBombCheck: false` 的打开在
         * 写锁下放宽阈值, 并在释放前恢复.
         */
        private val zipSecure = ReentrantReadWriteLock()

        fun errorText(code: Byte): String = try {
            FormulaError.forInt(code).string
        } catch (_: IllegalArgumentException) {
            FormulaError.NA.string
        }

        /** [password] opens an encrypted xls (roadmap P2.7). zh-CN: [password] 用于打开加密的 xls (路线图 P2.7). */
        fun open(file: File, format: String, zipBombCheck: Boolean, password: String? = null): PoiBook = try {
            if (format == XlsxContract.FORMAT_XLS) openXls(file, password) else openXlsx(file, format, zipBombCheck)
        } catch (e: XlsxFailure) {
            throw e
        } catch (e: EncryptedDocumentException) {
            throw PasswordProbe.xls(e, password)
        } catch (e: OutOfMemoryError) {
            throw XlsxFailure.limitExceeded("the workbook is too large to load whole; open it with mode 'stream'")
        } catch (e: RuntimeException) {
            throw XlsxFailure.invalidFile("cannot read the workbook: ${e.javaClass.simpleName}: ${e.message}", e)
        } catch (e: java.io.IOException) {
            throw XlsxFailure.invalidFile("cannot read the workbook: ${e.message}", e)
        }

        private fun openXlsx(file: File, format: String, zipBombCheck: Boolean): PoiBook {
            fun load(): PoiBook {
                val pkg = OPCPackage.open(file, PackageAccess.READ_WRITE)
                try {
                    val workbook = XSSFWorkbook(pkg)
                    // revert() closes the package without writing it back to the copy. zh-CN: revert() 关闭包, 不写回副本.
                    return PoiBook(workbook, { pkg.revert() }, format, file.length())
                } catch (e: Throwable) {
                    pkg.revert()
                    throw e
                }
            }
            if (zipBombCheck) return zipSecure.read { load() }
            return zipSecure.write {
                val ratio = ZipSecureFile.getMinInflateRatio()
                ZipSecureFile.setMinInflateRatio(0.0)
                try {
                    load()
                } finally {
                    ZipSecureFile.setMinInflateRatio(ratio)
                }
            }
        }

        private fun openXls(file: File, password: String?): PoiBook {
            val fs = POIFSFileSystem(file, true)
            try {
                val workbook = XlsCrypto.withPassword(password) { HSSFWorkbook(fs.root, true) }
                return PoiBook(workbook, {
                    runCatching { workbook.close() }
                    fs.close()
                }, XlsxContract.FORMAT_XLS, file.length())
            } catch (e: Throwable) {
                fs.close()
                throw e
            }
        }

        /**
         * An empty in-memory workbook of [format] with one sheet `Sheet1` (`create`, roadmap P2.3): HSSF for xls, XSSF
         * otherwise (csv and tsv are written out as text by the saver); `sizeBytes` 0.
         * zh-CN: [format] 格式的空内存工作簿, 含一个工作表 `Sheet1` (`create`, 路线图 P2.3): xls 用 HSSF, 其他用 XSSF (csv 与 tsv 由
         * 保存器写成文本); `sizeBytes` 为 0.
         */
        fun create(format: String): PoiBook {
            val workbook: Workbook = if (format == XlsxContract.FORMAT_XLS) HSSFWorkbook() else XSSFWorkbook()
            workbook.createSheet(DEFAULT_SHEET)
            return PoiBook(workbook, { runCatching { workbook.close() } }, format, 0L)
        }

        /**
         * Wraps a workbook built in memory (a csv file loaded for writing); [format] is the format it keeps.
         * zh-CN: 包装内存中构建的工作簿 (为写入而载入的 csv 文件); [format] 为其保留的格式.
         */
        fun wrap(workbook: Workbook, format: String, sizeBytes: Long): PoiBook =
            PoiBook(workbook, { runCatching { workbook.close() } }, format, sizeBytes)

        private const val DEFAULT_SHEET = "Sheet1"

        /** Rows and cells POI holds, blank cells with a style included. zh-CN: POI 持有的行与单元格, 含带样式的空白单元格. */
        fun usedRange(sheet: Sheet): CellRange? {
            var firstRow = Int.MAX_VALUE
            var lastRow = 0
            var firstColumn = Int.MAX_VALUE
            var lastColumn = 0
            for (row in sheet) {
                val first = row.firstCellNum.toInt()
                val last = row.lastCellNum.toInt()
                if (first < 0 || last <= 0) continue
                firstRow = minOf(firstRow, row.rowNum + 1)
                lastRow = maxOf(lastRow, row.rowNum + 1)
                firstColumn = minOf(firstColumn, first + 1)
                lastColumn = maxOf(lastColumn, last)
            }
            return if (lastRow == 0) null else CellRange(firstRow, firstColumn, lastRow, lastColumn)
        }

    }

}

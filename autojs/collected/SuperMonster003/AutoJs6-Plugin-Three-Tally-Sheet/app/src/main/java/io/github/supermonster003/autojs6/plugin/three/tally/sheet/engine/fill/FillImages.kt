package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.fill

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.ImageData
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles.Images
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFClientAnchor
import org.apache.poi.ss.usermodel.Cell
import org.apache.poi.ss.usermodel.ClientAnchor
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.util.CellRangeAddress
import org.apache.poi.util.Units
import org.apache.poi.xssf.usermodel.XSSFPicture
import org.autojs.plugin.xlsx.api.XlsxContract
import org.autojs.plugin.xlsx.api.XlsxWarningCodes
import java.io.InputStream
import kotlin.math.roundToInt

/**
 * The pictures of `{{image:path}}` placeholders (roadmap P9.4, D253, D260): the value is a reference string or
 * `{ path, width, height, fit }`, matched by exact string equality to the [references] the host collected, one image
 * input each. A picture fills its cell, or the merged region holding the cell, or `width` x `height` pixels from its top
 * left corner: `contain` (default) scales it in keeping the ratio and centers it, `cover` fills the box keeping the ratio
 * and crops the overflow (xlsx; xls draws it as `contain` with a warning), `stretch` fills the box. Each input is decoded
 * and added to the workbook once.
 * zh-CN: `{{image:path}}` 占位符的图片 (路线图 P9.4, D253, D260): 值为引用字符串或 `{ path, width, height, fit }`, 按原文精确匹配宿主
 * 收集的 [references], 每个引用对应一个图片输入. 图片填入单元格, 或包含该单元格的合并区域, 或从其左上角起的 `width` x `height` 像素:
 * `contain` (默认) 保持比例缩放并居中, `cover` 保持比例铺满并裁去溢出部分 (xlsx; xls 按 `contain` 绘制并给出警告), `stretch` 拉伸铺满.
 * 每个输入只解码并加入工作簿一次.
 */
internal class FillImages(
    private val references: List<String>,
    private val open: (index: Int) -> InputStream,
    private val report: FillReport,
) : ImageSink {

    init {
        if (references.size > XlsxContract.MAX_FILL_IMAGES) {
            throw XlsxFailure.limitExceeded("a fill takes at most ${XlsxContract.MAX_FILL_IMAGES} images, got ${references.size}")
        }
    }

    private class Loaded(val image: ImageData?, val failure: String?) {
        /** The picture index per workbook. zh-CN: 每个工作簿中的图片索引. */
        val pictures = HashMap<Any, Int>()
    }

    private val loaded = HashMap<Int, Loaded>()

    /** Placed pictures. zh-CN: 放置的图片数. */
    var placed = 0
        private set

    override fun place(cell: Cell, value: Any): String? {
        val spec = spec(value)
        val index = references.indexOf(spec.path)
        if (index < 0) return "no image input matches it"
        val entry = loaded.getOrPut(index) { load(index) }
        val image = entry.image ?: return entry.failure
        val sheet = cell.sheet
        val box = sheet.mergedRegions.firstOrNull { it.isInRange(cell.rowIndex, cell.columnIndex) }
            ?: CellRangeAddress(cell.rowIndex, cell.rowIndex, cell.columnIndex, cell.columnIndex)
        val boxWidth = spec.width ?: (box.firstColumn..box.lastColumn).sumOf { Images.columnPixels(sheet, it) }
        val boxHeight = spec.height ?: (box.firstRow..box.lastRow).sumOf { Images.rowPixels(sheet, it) }
        var fit = spec.fit
        if (fit == XlsxContract.IMAGE_FIT_COVER && sheet.workbook !is org.apache.poi.xssf.usermodel.XSSFWorkbook) {
            report.warn(XlsxWarningCodes.encode(XlsxWarningCodes.TEMPLATE_IMAGE_FAILED, "${spec.path}: xls cannot crop a picture, so 'cover' is drawn as 'contain' (${FillReport.place(sheet.sheetName, cellRef(cell))})"))
            fit = XlsxContract.IMAGE_FIT_CONTAIN
        }
        val width: Double
        val height: Double
        var crop: DoubleArray? = null
        when (fit) {
            XlsxContract.IMAGE_FIT_STRETCH -> {
                width = boxWidth
                height = boxHeight
            }
            XlsxContract.IMAGE_FIT_COVER -> {
                val scale = maxOf(boxWidth / image.width, boxHeight / image.height)
                val cropX = ((image.width * scale - boxWidth) / (image.width * scale)).coerceAtLeast(0.0) / 2
                val cropY = ((image.height * scale - boxHeight) / (image.height * scale)).coerceAtLeast(0.0) / 2
                crop = doubleArrayOf(cropX, cropY)
                width = boxWidth
                height = boxHeight
            }
            else -> {
                val scale = minOf(boxWidth / image.width, boxHeight / image.height)
                width = image.width * scale
                height = image.height * scale
            }
        }
        val left = (boxWidth - width) / 2
        val top = (boxHeight - height) / 2
        val workbook = sheet.workbook
        val anchor = workbook.creationHelper.createClientAnchor()
        locate(sheet, anchor, box.firstColumn, box.firstRow, left, top, start = true)
        locate(sheet, anchor, box.firstColumn, box.firstRow, left + width, top + height, start = false)
        anchor.anchorType = ClientAnchor.AnchorType.MOVE_AND_RESIZE
        val picture = entry.pictures.getOrPut(workbook) { workbook.addPicture(image.bytes, image.type) }
        val drawing = sheet.drawingPatriarch ?: sheet.createDrawingPatriarch()
        val shape = drawing.createPicture(anchor, picture)
        if (crop != null && shape is XSSFPicture) {
            val rect = shape.ctPicture.blipFill.addNewSrcRect()
            val x = (crop[0] * CROP_UNITS).roundToInt()
            val y = (crop[1] * CROP_UNITS).roundToInt()
            if (x > 0) {
                rect.l = x
                rect.r = x
            }
            if (y > 0) {
                rect.t = y
                rect.b = y
            }
        }
        placed++
        return null
    }

    private class Spec(val path: String, val width: Double?, val height: Double?, val fit: String)

    private fun spec(value: Any): Spec = when (value) {
        is String -> Spec(value, null, null, XlsxContract.IMAGE_FIT_CONTAIN)
        is Map<*, *> -> {
            val unknown = value.keys.filter { it !in KEYS }
            if (unknown.isNotEmpty()) throw XlsxFailure.invalid("template: an image object takes path, width, height and fit; ${unknown.joinToString { "'$it'" }} are unknown")
            val path = value[KEY_PATH] as? String ?: throw XlsxFailure.invalid("template: the 'path' of an image object must be a string")
            val fit = when (val raw = value[KEY_FIT]) {
                null -> XlsxContract.IMAGE_FIT_CONTAIN
                is String -> raw.takeIf { it in XlsxContract.IMAGE_FITS }
                    ?: throw XlsxFailure.invalid("template: the 'fit' of an image object is one of ${XlsxContract.IMAGE_FITS.joinToString()}, got '$raw'")
                else -> throw XlsxFailure.invalid("template: the 'fit' of an image object must be a string")
            }
            Spec(path, pixels(value[XlsxContract.KEY_WIDTH], XlsxContract.KEY_WIDTH), pixels(value[XlsxContract.KEY_HEIGHT], XlsxContract.KEY_HEIGHT), fit)
        }
        else -> throw XlsxFailure.invalid("template: an image is a path string or an object with 'path', got ${FillText.kind(value)}")
    }

    private fun pixels(raw: Any?, key: String): Double? = when (raw) {
        null -> null
        is Number -> raw.toDouble().takeIf { it > 0 && it <= MAX_PIXELS }
            ?: throw XlsxFailure.invalid("template: the '$key' of an image object is pixels above 0 and at most ${MAX_PIXELS.toInt()}, got $raw")
        else -> throw XlsxFailure.invalid("template: the '$key' of an image object must be a number")
    }

    private fun load(index: Int): Loaded = try {
        val bytes = open(index).use { Images.read(it) }
        Loaded(Images.decode(bytes), null)
    } catch (e: XlsxFailure) {
        Loaded(null, e.message ?: e.code)
    } catch (e: java.io.IOException) {
        Loaded(null, "cannot read the image input: ${e.message}")
    } catch (e: RuntimeException) {
        Loaded(null, "cannot decode the image: ${e.message}")
    }

    /**
     * Sets the start ([start]) or end of [anchor] [x] x [y] pixels right and below the top left of the cell at [column] /
     * [row].
     * zh-CN: 把 [anchor] 的起点 ([start]) 或终点设在 [column] / [row] 单元格左上角向右 [x], 向下 [y] 像素处.
     */
    private fun locate(sheet: Sheet, anchor: ClientAnchor, column: Int, row: Int, x: Double, y: Double, start: Boolean) {
        val version = sheet.workbook.spreadsheetVersion
        var c = column
        var left = x
        while (c < version.lastColumnIndex && left >= Images.columnPixels(sheet, c)) {
            left -= Images.columnPixels(sheet, c)
            c++
        }
        var r = row
        var top = y
        while (r < version.lastRowIndex && top >= Images.rowPixels(sheet, r)) {
            top -= Images.rowPixels(sheet, r)
            r++
        }
        val dx: Int
        val dy: Int
        if (anchor is HSSFClientAnchor) {
            // xls offsets are fractions of the cell: 1/1024 of the width, 1/256 of the height.
            // zh-CN: xls 的偏移是单元格的分数: 宽度的 1/1024, 高度的 1/256.
            dx = (left / Images.columnPixels(sheet, c) * 1023).roundToInt().coerceIn(0, 1023)
            dy = (top / Images.rowPixels(sheet, r) * 255).roundToInt().coerceIn(0, 255)
        } else {
            dx = (left * Units.EMU_PER_PIXEL).roundToInt()
            dy = (top * Units.EMU_PER_PIXEL).roundToInt()
        }
        if (start) {
            anchor.setCol1(c)
            anchor.row1 = r
            anchor.dx1 = dx
            anchor.dy1 = dy
        } else {
            anchor.setCol2(c)
            anchor.row2 = r
            anchor.dx2 = dx
            anchor.dy2 = dy
        }
    }

    private fun cellRef(cell: Cell) = TemplateScanner.a1(cell.rowIndex, cell.columnIndex)

    companion object {

        const val KEY_PATH = "path"

        const val KEY_FIT = "fit"

        private val KEYS = setOf(KEY_PATH, XlsxContract.KEY_WIDTH, XlsxContract.KEY_HEIGHT, KEY_FIT)

        private const val MAX_PIXELS = 100_000.0

        /** `a:srcRect` percentages are in 1/1000 of a percent. zh-CN: `a:srcRect` 的百分比以千分之一个百分点为单位. */
        private const val CROP_UNITS = 100_000.0

    }

}

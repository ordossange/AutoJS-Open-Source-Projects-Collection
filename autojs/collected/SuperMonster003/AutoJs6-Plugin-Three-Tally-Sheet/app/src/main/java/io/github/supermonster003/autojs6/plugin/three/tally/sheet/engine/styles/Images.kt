package io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.styles

import io.github.supermonster003.autojs6.plugin.three.tally.sheet.engine.cells.CellRef
import io.github.supermonster003.autojs6.plugin.three.tally.sheet.util.XlsxFailure
import org.apache.poi.hssf.usermodel.HSSFClientAnchor
import org.apache.poi.ss.usermodel.ClientAnchor
import org.apache.poi.ss.usermodel.Row
import org.apache.poi.ss.usermodel.Sheet
import org.apache.poi.ss.usermodel.Workbook
import org.apache.poi.util.Units
import org.apache.poi.xssf.usermodel.XSSFRow
import org.autojs.plugin.xlsx.api.XlsxContract
import java.io.ByteArrayOutputStream
import java.io.InputStream
import kotlin.math.roundToInt

/** Image bytes ready to embed: a PNG or JPEG picture type of POI and the size in pixels. zh-CN: 可嵌入的图片字节: POI 的 PNG 或 JPEG 图片类型与像素尺寸. */
class ImageData(val bytes: ByteArray, val type: Int, val width: Int, val height: Int)

/**
 * Converts an image other than PNG or JPEG to PNG (the plugin installs a `BitmapFactory` one, roadmap D36).
 * zh-CN: 把 PNG 与 JPEG 以外的图片转为 PNG (插件安装基于 `BitmapFactory` 的实现, 路线图 D36).
 */
fun interface ImageTranscoder {

    fun toPng(bytes: ByteArray): ImageData

}

/**
 * `addImage(path, { from, to, width, height })` (roadmap D28, D36, D63): embeds the picture with an explicit pixel
 * anchor, never through `Picture.resize` (which needs AWT / ImageIO). `from` is the top left cell; `to` the bottom right
 * cell the picture fills, or `width` / `height` in pixels (one of them keeps the aspect ratio; neither keeps the size of
 * the image).
 * zh-CN: `addImage(path, { from, to, width, height })` (路线图 D28, D36, D63): 以显式像素锚点嵌入图片, 从不经过 `Picture.resize`
 * (需要 AWT / ImageIO). `from` 为左上角单元格; `to` 为图片铺满的右下角单元格, 或用像素的 `width` / `height` (只给一个时保持宽高比;
 * 都不给时保持图片原尺寸).
 */
object Images {

    /** Set by the runtime; without one only PNG and JPEG are accepted. zh-CN: 由运行时设置; 没有时只接受 PNG 与 JPEG. */
    @Volatile
    var transcoder: ImageTranscoder? = null

    /** The largest image file accepted. zh-CN: 接受的最大图片文件. */
    const val MAX_BYTES = XlsxContract.MAX_CHUNK_BYTES

    /** Reads at most [MAX_BYTES] from [input]. zh-CN: 从 [input] 读取至多 [MAX_BYTES] 字节. */
    fun read(input: InputStream): ByteArray {
        val out = ByteArrayOutputStream()
        val buffer = ByteArray(64 * 1024)
        var total = 0L
        while (true) {
            val count = input.read(buffer)
            if (count < 0) break
            total += count
            if (total > MAX_BYTES) throw XlsxFailure.limitExceeded("the image file is larger than $MAX_BYTES bytes")
            out.write(buffer, 0, count)
        }
        if (total == 0L) throw XlsxFailure.unsupportedFormat("the image file is empty")
        return out.toByteArray()
    }

    /** PNG and JPEG as they are, other formats through [transcoder]. zh-CN: PNG 与 JPEG 原样使用, 其他格式经 [transcoder] 转换. */
    fun decode(bytes: ByteArray): ImageData {
        pngSize(bytes)?.let { (w, h) -> return ImageData(bytes, Workbook.PICTURE_TYPE_PNG, w, h) }
        jpegSize(bytes)?.let { (w, h) -> return ImageData(bytes, Workbook.PICTURE_TYPE_JPEG, w, h) }
        val converter = transcoder ?: throw XlsxFailure.unsupportedFormat("the image is neither PNG nor JPEG")
        return converter.toPng(bytes)
    }

    /**
     * Adds [image] to [sheet] at [from]; [to] (inclusive) or [width] / [height] in pixels give its extent.
     * zh-CN: 把 [image] 加到 [sheet] 的 [from] 处; 由 [to] (含) 或像素的 [width] / [height] 决定其范围.
     */
    fun add(sheet: Sheet, image: ImageData, from: CellRef, to: CellRef?, width: Double?, height: Double?) {
        if (to != null && (width != null || height != null)) {
            throw XlsxFailure.invalid("give '${XlsxContract.KEY_ANCHOR_TO}' or width / height, not both")
        }
        if (to != null && (to.row < from.row || to.column < from.column)) {
            throw XlsxFailure.invalid("'${XlsxContract.KEY_ANCHOR_TO}' ${to.toA1()} is above or left of '${XlsxContract.KEY_ANCHOR_FROM}' ${from.toA1()}")
        }
        listOf(width, height).forEach {
            if (it != null && !(it > 0 && it <= MAX_PIXELS)) throw XlsxFailure.invalid("width and height are pixels above 0 and at most $MAX_PIXELS")
        }
        val workbook = sheet.workbook
        val version = workbook.spreadsheetVersion
        val anchor = workbook.creationHelper.createClientAnchor()
        anchor.setCol1(from.column - 1)
        anchor.row1 = from.row - 1
        if (to != null) {
            anchor.setCol2(minOf(to.column, version.lastColumnIndex))
            anchor.row2 = minOf(to.row, version.lastRowIndex)
        } else {
            val (w, h) = when {
                width != null && height != null -> width to height
                width != null -> width to width * image.height / image.width
                height != null -> height * image.width / image.height to height
                else -> image.width.toDouble() to image.height.toDouble()
            }
            place(sheet, anchor, from, w, h)
        }
        anchor.anchorType = ClientAnchor.AnchorType.MOVE_AND_RESIZE
        val index = workbook.addPicture(image.bytes, image.type)
        val drawing = sheet.drawingPatriarch ?: sheet.createDrawingPatriarch()
        drawing.createPicture(anchor, index)
    }

    /** Ends the anchor [w] x [h] pixels from the top left of [from]. zh-CN: 让锚点止于 [from] 左上角起 [w] x [h] 像素处. */
    internal fun place(sheet: Sheet, anchor: ClientAnchor, from: CellRef, w: Double, h: Double) {
        val version = sheet.workbook.spreadsheetVersion
        var column = from.column - 1
        var left = w
        while (column < version.lastColumnIndex && left >= columnPixels(sheet, column)) {
            left -= columnPixels(sheet, column)
            column++
        }
        var row = from.row - 1
        var top = h
        while (row < version.lastRowIndex && top >= rowPixels(sheet, row)) {
            top -= rowPixels(sheet, row)
            row++
        }
        anchor.setCol2(column)
        anchor.row2 = row
        if (anchor is HSSFClientAnchor) {
            // xls offsets are fractions of the cell: 1/1024 of the width, 1/256 of the height.
            // zh-CN: xls 的偏移是单元格的分数: 宽度的 1/1024, 高度的 1/256.
            anchor.dx2 = (left / columnPixels(sheet, column) * 1023).roundToInt().coerceIn(0, 1023)
            anchor.dy2 = (top / rowPixels(sheet, row) * 255).roundToInt().coerceIn(0, 255)
        } else {
            anchor.dx2 = (left * Units.EMU_PER_PIXEL).roundToInt()
            anchor.dy2 = (top * Units.EMU_PER_PIXEL).roundToInt()
        }
    }

    fun columnPixels(sheet: Sheet, column: Int): Double = sheet.getColumnWidthInPixels(column).toDouble().coerceAtLeast(1.0)

    fun rowPixels(sheet: Sheet, row: Int): Double = (rowPoints(sheet, sheet.getRow(row)) * PIXELS_PER_POINT).coerceAtLeast(1.0)

    /**
     * The default row height of [sheet] in points (decision D352): POI reads 0 when a worksheet has no `<sheetFormatPr>`
     * (files written by some tools omit it), and Excel then uses 15 points.
     *
     * zh-CN: [sheet] 的默认行高 (点, 决策 D352): 工作表没有 `<sheetFormatPr>` 时 (部分工具写出的文件省略它) POI 读出 0, Excel 此时用 15 点.
     */
    fun defaultRowPoints(sheet: Sheet): Float = sheet.defaultRowHeightInPoints.takeIf { it > 0f } ?: DEFAULT_ROW_POINTS

    /**
     * The height of [row] of [sheet] in points (decision D352): 0 when hidden, the height the row sets (an xlsx row only
     * with `ht`), otherwise [defaultRowPoints]; a missing row has the default height.
     *
     * zh-CN: [sheet] 中 [row] 的高度 (点, 决策 D352): 隐藏时为 0, 行自身设定的高度 (xlsx 的行须有 `ht`), 否则为 [defaultRowPoints]; 不存在的行为默认高度.
     */
    fun rowPoints(sheet: Sheet, row: Row?): Float = when {
        row == null -> defaultRowPoints(sheet)
        row.zeroHeight -> 0f
        row is XSSFRow -> if (row.ctRow.isSetHt) row.ctRow.ht.toFloat() else defaultRowPoints(sheet)
        else -> row.heightInPoints.takeIf { it > 0f } ?: defaultRowPoints(sheet)
    }

    /** Excel's row height when a worksheet gives none. zh-CN: 工作表未给出行高时 Excel 使用的高度. */
    const val DEFAULT_ROW_POINTS = 15f

    private const val PIXELS_PER_POINT = 96.0 / 72.0

    private const val MAX_PIXELS = 100_000.0

    private fun pngSize(bytes: ByteArray): Pair<Int, Int>? {
        if (bytes.size < 24 || !PNG_MAGIC.indices.all { bytes[it] == PNG_MAGIC[it] }) return null
        if (String(bytes, 12, 4, Charsets.ISO_8859_1) != "IHDR") return null
        val w = int32(bytes, 16)
        val h = int32(bytes, 20)
        return if (w > 0 && h > 0) w to h else null
    }

    private fun jpegSize(bytes: ByteArray): Pair<Int, Int>? {
        if (bytes.size < 4 || bytes[0] != 0xFF.toByte() || bytes[1] != 0xD8.toByte()) return null
        var at = 2
        while (at + 3 < bytes.size) {
            if (bytes[at] != 0xFF.toByte()) return null
            val marker = bytes[at + 1].toInt() and 0xFF
            if (marker == 0xFF) {
                at++
                continue
            }
            if (marker == 0xD8 || marker == 0x01 || marker in 0xD0..0xD7) {
                at += 2
                continue
            }
            if (marker == 0xD9 || marker == 0xDA) return null
            val length = int16(bytes, at + 2)
            if (length < 2) return null
            if (marker in 0xC0..0xCF && marker != 0xC4 && marker != 0xC8 && marker != 0xCC) {
                if (at + 8 >= bytes.size) return null
                val h = int16(bytes, at + 5)
                val w = int16(bytes, at + 7)
                return if (w > 0 && h > 0) w to h else null
            }
            at += 2 + length
        }
        return null
    }

    private fun int32(bytes: ByteArray, at: Int): Int =
        ((bytes[at].toInt() and 0xFF) shl 24) or ((bytes[at + 1].toInt() and 0xFF) shl 16) or ((bytes[at + 2].toInt() and 0xFF) shl 8) or (bytes[at + 3].toInt() and 0xFF)

    private fun int16(bytes: ByteArray, at: Int): Int = ((bytes[at].toInt() and 0xFF) shl 8) or (bytes[at + 1].toInt() and 0xFF)

    private val PNG_MAGIC = byteArrayOf(0x89.toByte(), 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A)

}

package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.source

/**
 * A point on a sheet: the 1-based [column] and [row] of a cell and how far into the cell the point lies, as fractions
 * of the cell's width and height (0 is the left or top edge).
 * zh-CN: 工作表上的一点: 单元格的 1 基列 [column] 与行 [row], 以及该点在单元格内的位置, 以单元格宽高的比例表示 (0 为左边或上边).
 */
internal class CellPoint(val column: Int, val columnFraction: Float, val row: Int, val rowFraction: Float) {

    override fun toString(): String = "($column+$columnFraction, $row+$rowFraction)"

}

/**
 * Where a floating object lies (roadmap D250). Sizes and positions are in dp, taking dp as pixels at 96 dpi like the
 * column widths of the viewer; cell points follow the column widths and row heights the viewer shows.
 * zh-CN: 浮动对象的位置 (路线图 D250). 尺寸与位置以 dp 计, 与查看器的列宽一样把 dp 视为 96 dpi 的像素; 单元格点跟随查看器显示的列宽与行高.
 */
internal sealed interface FloatAnchor {

    /**
     * Both corners follow cells: Excel's two cell anchor, and every anchor of an xls file.
     * zh-CN: 两个角都跟随单元格: Excel 的双单元格锚点, xls 文件的锚点都属此类.
     */
    class TwoCell(val from: CellPoint, val to: CellPoint) : FloatAnchor

    /** The top left corner follows a cell; the size is fixed. zh-CN: 左上角跟随单元格; 尺寸固定. */
    class OneCell(val from: CellPoint, val width: Float, val height: Float) : FloatAnchor

    /** Fixed position from the top left of the sheet and fixed size. zh-CN: 相对工作表左上角的固定位置与固定尺寸. */
    class Absolute(val x: Float, val y: Float, val width: Float, val height: Float) : FloatAnchor

    /**
     * A shape inside a group: its edges as fractions of the [group]'s rectangle.
     * zh-CN: 组合内的形状: 其各边以 [group] 矩形的比例表示.
     */
    class Child(val group: FloatAnchor, val left: Float, val top: Float, val right: Float, val bottom: Float) : FloatAnchor

}

internal enum class FloatKind { PICTURE, CHART }

/**
 * A picture or chart of a sheet (roadmap D250), in the drawing order of the file ([index], 0-based). A picture names
 * its data by [picture] (the package part of an xlsx file, the blip of an xls file; pictures that share data share the
 * key) and its [format] by file extension; a chart has a [title] and, after roadmap P8.5, its model in [chart].
 * zh-CN: 工作表的一张图片或一个图表 (路线图 D250), 按文件中的绘制顺序排列 ([index], 0 基). 图片用 [picture] 指明其数据 (xlsx 文件的包部件,
 * xls 文件的 blip; 共用数据的图片共用此键), 用文件扩展名表示 [format]; 图表带标题 [title], 路线图 P8.5 之后在 [chart] 中带模型.
 */
internal class SheetFloat(
    val index: Int,
    val kind: FloatKind,
    val anchor: FloatAnchor,
    val name: String? = null,
    val picture: String? = null,
    val format: String? = null,
    val title: String? = null,
    val chart: Any? = null,
) {

    /** Whether the viewer decodes the picture (png, jpeg, gif, bmp); others show a placeholder. zh-CN: 查看器是否解码该图片 (png, jpeg, gif, bmp); 其余格式显示占位框. */
    val decodable: Boolean get() = kind == FloatKind.PICTURE && format in DECODABLE

    /** The MIME type of the picture data, for saving it. zh-CN: 图片数据的 MIME 类型, 用于保存. */
    val mimeType: String
        get() = when (format) {
            "png" -> "image/png"
            "jpeg", "jpg" -> "image/jpeg"
            "gif" -> "image/gif"
            "bmp", "dib" -> "image/bmp"
            "tiff", "tif" -> "image/tiff"
            "emf" -> "image/emf"
            "wmf" -> "image/wmf"
            "svg" -> "image/svg+xml"
            "webp" -> "image/webp"
            else -> "application/octet-stream"
        }

    /** A file name for saving the picture. zh-CN: 保存图片时使用的文件名. */
    val fileName: String
        get() {
            val base = name?.trim()?.replace(Regex("[\\\\/:*?\"<>|\\p{Cntrl}]+"), "_")?.takeIf { it.isNotEmpty() } ?: "picture${index + 1}"
            val extension = when (format) {
                null -> "bin"
                "jpeg" -> "jpg"
                "dib" -> "bmp"
                else -> format
            }
            return if (base.endsWith(".$extension", ignoreCase = true)) base else "$base.$extension"
        }

    override fun toString(): String = "SheetFloat($index, $kind, $format, $name)"

    companion object {

        val DECODABLE = setOf("png", "jpeg", "jpg", "gif", "bmp", "dib")

    }

}

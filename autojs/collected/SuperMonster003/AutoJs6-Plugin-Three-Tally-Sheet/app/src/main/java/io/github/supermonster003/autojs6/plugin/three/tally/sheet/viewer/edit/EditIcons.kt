package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer.edit

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * The icons of the editor (roadmap P3.2, P3.3), drawn from simple strokes on a 24 unit grid like the viewer's.
 * zh-CN: 编辑器的图标 (路线图 P3.2, P3.3), 与查看器的图标一样在 24 单位网格上以简单笔画绘制.
 */
internal object EditIcons {

    val Edit: ImageVector by lazy {
        stroked("Edit") {
            moveTo(4f, 20f)
            lineTo(8f, 19f)
            lineTo(19f, 8f)
            lineTo(16f, 5f)
            lineTo(5f, 16f)
            close()
            moveTo(13.5f, 7.5f)
            lineTo(16.5f, 10.5f)
        }
    }

    val Done: ImageVector by lazy {
        stroked("Done") {
            moveTo(5f, 12.5f)
            lineTo(10f, 17.5f)
            lineTo(19f, 7f)
        }
    }

    val Undo: ImageVector by lazy {
        stroked("Undo") {
            moveTo(9f, 5f)
            lineTo(5f, 9f)
            lineTo(9f, 13f)
            moveTo(5f, 9f)
            lineTo(14f, 9f)
            arcTo(5f, 5f, 0f, isMoreThanHalf = false, isPositiveArc = true, x1 = 14f, y1 = 19f)
            lineTo(8f, 19f)
        }
    }

    val Redo: ImageVector by lazy {
        stroked("Redo") {
            moveTo(15f, 5f)
            lineTo(19f, 9f)
            lineTo(15f, 13f)
            moveTo(19f, 9f)
            lineTo(10f, 9f)
            arcTo(5f, 5f, 0f, isMoreThanHalf = false, isPositiveArc = false, x1 = 10f, y1 = 19f)
            lineTo(16f, 19f)
        }
    }

    val Save: ImageVector by lazy {
        stroked("Save") {
            moveTo(5f, 4f)
            lineTo(16f, 4f)
            lineTo(20f, 8f)
            lineTo(20f, 20f)
            lineTo(4f, 20f)
            lineTo(4f, 5f)
            close()
            moveTo(8f, 4f)
            lineTo(8f, 9f)
            lineTo(15f, 9f)
            lineTo(15f, 4f)
            moveTo(8f, 20f)
            lineTo(8f, 14f)
            lineTo(16f, 14f)
            lineTo(16f, 20f)
        }
    }

    val Add: ImageVector by lazy {
        stroked("Add") {
            moveTo(12f, 5f)
            lineTo(12f, 19f)
            moveTo(5f, 12f)
            lineTo(19f, 12f)
        }
    }

    val AlignLeft: ImageVector by lazy { lines("AlignLeft", 4f to 20f, 4f to 14f, 4f to 18f, 4f to 12f) }

    val AlignCenter: ImageVector by lazy { lines("AlignCenter", 4f to 20f, 7f to 17f, 5f to 19f, 8f to 16f) }

    val AlignRight: ImageVector by lazy { lines("AlignRight", 4f to 20f, 10f to 20f, 6f to 20f, 12f to 20f) }

    val AlignTop: ImageVector by lazy { box("AlignTop", 7f, 11f) }

    val AlignMiddle: ImageVector by lazy { box("AlignMiddle", 10f, 14f) }

    val AlignBottom: ImageVector by lazy { box("AlignBottom", 13f, 17f) }

    val Wrap: ImageVector by lazy {
        stroked("Wrap") {
            moveTo(4f, 6f)
            lineTo(20f, 6f)
            moveTo(4f, 12f)
            lineTo(16f, 12f)
            arcTo(3f, 3f, 0f, isMoreThanHalf = false, isPositiveArc = true, x1 = 16f, y1 = 18f)
            lineTo(12f, 18f)
            moveTo(14f, 16f)
            lineTo(12f, 18f)
            lineTo(14f, 20f)
            moveTo(4f, 18f)
            lineTo(8f, 18f)
        }
    }

    val Borders: ImageVector by lazy {
        stroked("Borders") {
            moveTo(4f, 4f)
            lineTo(20f, 4f)
            lineTo(20f, 20f)
            lineTo(4f, 20f)
            close()
            moveTo(12f, 4f)
            lineTo(12f, 20f)
            moveTo(4f, 12f)
            lineTo(20f, 12f)
        }
    }

    val TextColor: ImageVector by lazy {
        stroked("TextColor") {
            moveTo(6f, 17f)
            lineTo(12f, 3f)
            lineTo(18f, 17f)
            moveTo(8.5f, 11.5f)
            lineTo(15.5f, 11.5f)
        }
    }

    val Fill: ImageVector by lazy {
        stroked("Fill") {
            moveTo(5f, 11f)
            lineTo(11f, 5f)
            lineTo(17f, 11f)
            lineTo(11f, 17f)
            close()
            moveTo(19f, 13f)
            lineTo(20f, 15.5f)
            arcTo(1.2f, 1.2f, 0f, isMoreThanHalf = true, isPositiveArc = true, x1 = 18f, y1 = 15.5f)
            close()
        }
    }

    /** Bars on an axis, for charts (roadmap P8.6). zh-CN: 坐标轴上的柱形, 用于图表 (路线图 P8.6). */
    val Chart: ImageVector by lazy {
        stroked("Chart") {
            moveTo(4f, 4f)
            lineTo(4f, 20f)
            lineTo(20f, 20f)
            moveTo(8f, 16f)
            lineTo(8f, 12f)
            moveTo(12f, 16f)
            lineTo(12f, 7f)
            moveTo(16f, 16f)
            lineTo(16f, 10f)
        }
    }

    /** A bin. zh-CN: 垃圾桶. */
    val Delete: ImageVector by lazy {
        stroked("Delete") {
            moveTo(4f, 7f)
            lineTo(20f, 7f)
            moveTo(9f, 7f)
            lineTo(9f, 4f)
            lineTo(15f, 4f)
            lineTo(15f, 7f)
            moveTo(6f, 7f)
            lineTo(7f, 20f)
            lineTo(17f, 20f)
            lineTo(18f, 7f)
            moveTo(10f, 11f)
            lineTo(10f, 16f)
            moveTo(14f, 11f)
            lineTo(14f, 16f)
        }
    }

    private fun stroked(name: String, block: PathBuilder.() -> Unit): ImageVector =
        ImageVector.Builder(name, 24.dp, 24.dp, 24f, 24f).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round,
                pathBuilder = block,
            )
        }.build()

    /** Four horizontal lines spanning the given x ranges. zh-CN: 四条横线, 分别横跨给定的 x 范围. */
    private fun lines(name: String, vararg spans: Pair<Float, Float>): ImageVector = stroked(name) {
        spans.forEachIndexed { i, (from, to) ->
            val y = 6f + i * 4f
            moveTo(from, y)
            lineTo(to, y)
        }
    }

    /** A frame with a bar between [top] and [bottom]. zh-CN: 外框, 框内在 [top] 与 [bottom] 之间有一条内容条. */
    private fun box(name: String, top: Float, bottom: Float): ImageVector = stroked(name) {
        moveTo(4f, 4f)
        lineTo(20f, 4f)
        moveTo(4f, 20f)
        lineTo(20f, 20f)
        moveTo(8f, top)
        lineTo(16f, top)
        lineTo(16f, bottom)
        lineTo(8f, bottom)
        close()
    }

}

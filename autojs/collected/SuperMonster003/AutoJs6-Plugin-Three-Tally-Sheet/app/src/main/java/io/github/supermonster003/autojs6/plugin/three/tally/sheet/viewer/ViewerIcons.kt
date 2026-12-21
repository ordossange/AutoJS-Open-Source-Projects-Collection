package io.github.supermonster003.autojs6.plugin.three.tally.sheet.viewer

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * The few icons of the viewer, drawn from simple strokes on a 24 unit grid (the plugin does not ship an icon library).
 * zh-CN: 查看器用到的几个图标, 在 24 单位网格上以简单笔画绘制 (插件不打包图标库).
 */
internal object ViewerIcons {

    val Search: ImageVector by lazy {
        stroked("Search") {
            circle(10f, 10f, 6f)
            moveTo(14.5f, 14.5f)
            lineTo(20f, 20f)
        }
    }

    /** The menu icon that opens the drawer (roadmap P12.6). zh-CN: 打开抽屉的面包图标 (路线图 P12.6). */
    val Menu: ImageVector by lazy {
        stroked("Menu") {
            moveTo(4f, 7f)
            lineTo(20f, 7f)
            moveTo(4f, 12f)
            lineTo(20f, 12f)
            moveTo(4f, 17f)
            lineTo(20f, 17f)
        }
    }

    val Close: ImageVector by lazy {
        stroked("Close") {
            moveTo(6f, 6f)
            lineTo(18f, 18f)
            moveTo(18f, 6f)
            lineTo(6f, 18f)
        }
    }

    val Up: ImageVector by lazy {
        stroked("Up") {
            moveTo(6f, 15f)
            lineTo(12f, 9f)
            lineTo(18f, 15f)
        }
    }

    val Down: ImageVector by lazy {
        stroked("Down") {
            moveTo(6f, 9f)
            lineTo(12f, 15f)
            lineTo(18f, 9f)
        }
    }

    val Link: ImageVector by lazy {
        stroked("Link") {
            moveTo(10f, 8f)
            lineTo(7f, 8f)
            arcTo(4f, 4f, 0f, isMoreThanHalf = false, isPositiveArc = false, x1 = 7f, y1 = 16f)
            lineTo(10f, 16f)
            moveTo(14f, 8f)
            lineTo(17f, 8f)
            arcTo(4f, 4f, 0f, isMoreThanHalf = false, isPositiveArc = true, x1 = 17f, y1 = 16f)
            lineTo(14f, 16f)
            moveTo(8.5f, 12f)
            lineTo(15.5f, 12f)
        }
    }

    val More: ImageVector by lazy {
        ImageVector.Builder("More", 24.dp, 24.dp, 24f, 24f).apply {
            path(fill = SolidColor(Color.Black)) {
                circle(12f, 5.5f, 1.8f)
                circle(12f, 12f, 1.8f)
                circle(12f, 18.5f, 1.8f)
            }
        }.build()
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

    private fun PathBuilder.circle(cx: Float, cy: Float, r: Float) {
        moveTo(cx - r, cy)
        arcTo(r, r, 0f, isMoreThanHalf = true, isPositiveArc = true, x1 = cx + r, y1 = cy)
        arcTo(r, r, 0f, isMoreThanHalf = true, isPositiveArc = true, x1 = cx - r, y1 = cy)
        close()
    }

}

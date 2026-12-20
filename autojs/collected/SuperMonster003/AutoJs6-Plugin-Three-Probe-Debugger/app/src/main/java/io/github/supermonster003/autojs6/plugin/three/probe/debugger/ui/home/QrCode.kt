package io.github.supermonster003.autojs6.plugin.three.probe.debugger.ui.home

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel

/**
 * The modules of a QR code for [content] (roadmap P4.1, decision T146), error correction M, no quiet zone (the
 * composable draws its own); null when ZXing cannot encode it. Pure apart from ZXing core.
 * zh-CN: [content] 的二维码模块 (路线图 P4.1, 决策 T146), 纠错等级 M, 不含静区 (由组件自己绘制); ZXing 无法编码时为 null. 除 ZXing core 外无依赖.
 */
internal object QrModules {

    fun encode(content: String): Array<BooleanArray>? = runCatching {
        val matrix = QRCodeWriter().encode(
            content,
            BarcodeFormat.QR_CODE,
            0,
            0,
            mapOf(EncodeHintType.MARGIN to 0, EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.M, EncodeHintType.CHARACTER_SET to "UTF-8"),
        )
        Array(matrix.height) { y -> BooleanArray(matrix.width) { x -> matrix.get(x, y) } }
    }.getOrNull()

}

/**
 * Dark modules on a white tile with a quiet zone in every theme, so cameras read it in the dark theme too.
 * zh-CN: 任何主题下都在白底上绘制深色模块并留出静区, 暗色主题下相机同样能识别.
 */
@Composable
internal fun QrCode(content: String, description: String, modifier: Modifier = Modifier, size: Dp = 200.dp) {
    val modules = remember(content) { QrModules.encode(content) } ?: return
    Canvas(
        modifier = modifier
            .size(size)
            .background(Color.White, RoundedCornerShape(12.dp))
            .padding(14.dp)
            .semantics { contentDescription = description },
    ) {
        val count = modules.size
        val cell = minOf(this.size.width, this.size.height) / count
        for (y in 0 until count) {
            val row = modules[y]
            for (x in row.indices) {
                if (row[x]) drawRect(Color.Black, topLeft = Offset(x * cell, y * cell), size = Size(cell + 0.5f, cell + 0.5f))
            }
        }
    }
}

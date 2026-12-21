package com.autotreajs.cxx.ui.screen

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

/**
 * 科幻风格启动画面
 */
@Composable
fun SciFiSplash(
    onFinished: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "splash")

    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    val rotationReverse by infiniteTransition.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(6000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotationReverse"
    )

    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    val scanLine by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "scanline"
    )

    var titleAlpha by remember { mutableFloatStateOf(0f) }
    var subAlpha by remember { mutableFloatStateOf(0f) }
    var particlesVisible by remember { mutableStateOf(false) }
    var progress by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        delay(100)
        particlesVisible = true
        delay(200)
        launch {
            (0..40).forEach { i ->
                titleAlpha = (i / 40f).coerceIn(0f, 1f)
                delay(20)
            }
        }
        delay(400)
        launch {
            (0..30).forEach { i ->
                subAlpha = (i / 30f).coerceIn(0f, 1f)
                delay(20)
            }
        }
        delay(500)
        launch {
            (0..60).forEach { i ->
                progress = (i / 60f).coerceIn(0f, 1f)
                delay(18)
            }
        }
        delay(800)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050510))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF1a1a3e),
                        Color(0xFF0a0a1e),
                        Color(0xFF050510)
                    ),
                    center = center,
                    radius = size.maxDimension / 1.2f
                )
            )
        }

        ScanLinesLayer(scanLine)

        GridLayer()

        if (particlesVisible) {
            ParticleLayer()
        }

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier.size(240.dp),
                    contentAlignment = Alignment.Center
                ) {
                    EnergyRingLayer(rotation, 220.dp, 3f, Color(0xFF00E5FF), Color(0x4400E5FF), 16)
                    EnergyRingLayer(rotationReverse, 160.dp, 2f, Color(0xFFFF4081), Color(0x44FF4081), 12)
                    EnergyRingLayer(rotation * 0.5f, 110.dp, 2.5f, Color(0xFFB388FF), Color(0x44B388FF), 8)

                    CoreLayer(pulse)

                    Text(
                        text = "JS",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                }

                Spacer(Modifier.height(48.dp))

                Text(
                    text = "TreaJs",
                    fontSize = 52.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 8.sp,
                    color = Color(0xFF00E5FF).copy(alpha = titleAlpha),
                    modifier = Modifier.offset {
                        IntOffset(x = 0, y = ((1f - titleAlpha) * -30).dp.roundToPx())
                    }
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    text = "AUTOMATION  POWERED  ENGINE",
                    fontSize = 13.sp,
                    letterSpacing = 6.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF00E5FF).copy(alpha = subAlpha * 0.9f)
                )

                Spacer(Modifier.height(50.dp))

                ProgressBar(progress)

                Spacer(Modifier.height(28.dp))

                val statusText = when {
                    progress < 0.25f -> "INITIALIZING CORE..."
                    progress < 0.5f -> "LOADING RUNTIME..."
                    progress < 0.75f -> "MOUNTING MODULES..."
                    progress < 1f -> "SYNCING RESOURCES..."
                    else -> "READY"
                }
                Text(
                    text = statusText,
                    color = Color(0xFF80DEEA).copy(
                        alpha = if (progress > 0.15f) (0.55f + pulse * 0.25f) else 0f
                    ),
                    fontSize = 12.sp,
                    letterSpacing = 6.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(Modifier.height(20.dp))

                Row(
                    modifier = Modifier.width(300.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CornerBadge("SYS-OK", Color(0xFF00E5FF), subAlpha)
                    CornerBadge("v2.0.0", Color(0xFFFF4081), subAlpha)
                    CornerBadge("AUTO-X", Color(0xFFB388FF), subAlpha)
                }
            }
        }

        CornerBracketsLayer(pulse)
    }
}

@Composable
private fun EnergyRingLayer(
    rotation: Float,
    ringDp: androidx.compose.ui.unit.Dp,
    thickness: Float,
    colorA: Color,
    colorB: Color,
    dashCount: Int
) {
    Canvas(modifier = Modifier.size(ringDp).rotate(rotation)) {
        val cx = size.width / 2
        val cy = size.height / 2
        val radius = size.minDimension / 2 - thickness * 2

        for (i in 0 until 8) {
            val t = i / 8f
            val c = lerp(colorA, colorB, t)
            drawArc(
                color = c.copy(alpha = 0.85f),
                startAngle = i * 45f,
                sweepAngle = 45f,
                useCenter = false,
                style = Stroke(width = thickness),
                size = Size(radius * 2, radius * 2),
                topLeft = Offset(cx - radius, cy - radius)
            )
        }

        for (i in 0 until dashCount) {
            val angleDeg = (i.toFloat() / dashCount) * 360f
            val angleRad = Math.toRadians(angleDeg.toDouble())
            val x = cx + radius * cos(angleRad).toFloat()
            val y = cy + radius * sin(angleRad).toFloat()
            if (i % 2 == 0 || angleDeg > 270f || angleDeg < 90f) {
                drawCircle(
                    color = colorA,
                    radius = thickness * 2.2f,
                    center = Offset(x, y),
                    alpha = 0.9f
                )
            }
        }
    }
}

@Composable
private fun CoreLayer(pulse: Float) {
    Box(
        modifier = Modifier.size(72.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2
            val cy = size.height / 2
            val radius = size.minDimension / 2

            val outerR = radius * pulse
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF00E5FF).copy(alpha = 0.45f),
                        Color(0xFFB388FF).copy(alpha = 0.15f),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = outerR
                ),
                radius = outerR,
                center = Offset(cx, cy)
            )

            val innerR = radius * 0.5f * pulse.coerceIn(0.85f, 1.1f)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFFFFFFFF),
                        Color(0xFF00E5FF),
                        Color(0xFF2962FF)
                    ),
                    center = Offset(cx, cy)
                ),
                radius = innerR,
                center = Offset(cx, cy)
            )
        }
    }
}

@Composable
private fun ScanLinesLayer(scanLine: Float) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val h = size.height
        val lineY = scanLine * h

        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color.Transparent,
                    Color(0xFF00E5FF).copy(alpha = 0.1f),
                    Color(0xFF00E5FF).copy(alpha = 0.06f),
                    Color(0xFF00E5FF).copy(alpha = 0.1f),
                    Color.Transparent
                ),
                startY = lineY - 80f,
                endY = lineY + 80f
            ),
            topLeft = Offset(0f, (lineY - 80f).coerceAtLeast(0f)),
            size = Size(size.width, 160f)
        )

        var y = 0f
        while (y < h) {
            val alpha = 0.03f + (sin((y + scanLine * 100f) * 0.02f) * 0.02f).toFloat()
            drawLine(
                color = Color(0xFF00E5FF).copy(alpha = alpha.coerceIn(0f, 0.15f)),
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = 1f
            )
            y += 4f
        }
    }
}

@Composable
private fun GridLayer() {
    val infiniteTransition = rememberInfiniteTransition(label = "grid")
    val gridOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 60f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "gridOffset"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val spacing = 60f
        val w = size.width
        val h = size.height

        var x = -spacing + gridOffset
        while (x < w + spacing) {
            val alpha = 0.05f + (cos((x / w) * PI.toFloat()) * 0.03f + 0.03f)
            drawLine(
                color = Color(0xFF00E5FF).copy(alpha = alpha.coerceIn(0.02f, 0.1f)),
                start = Offset(x, 0f),
                end = Offset(x, h),
                strokeWidth = 0.8f
            )
            x += spacing
        }

        var y = -spacing + gridOffset
        while (y < h + spacing) {
            val alpha = 0.05f + (cos((y / h) * PI.toFloat()) * 0.03f + 0.03f)
            drawLine(
                color = Color(0xFF00E5FF).copy(alpha = alpha.coerceIn(0.02f, 0.1f)),
                start = Offset(0f, y),
                end = Offset(w, y),
                strokeWidth = 0.8f
            )
            y += spacing
        }
    }
}

@Composable
private fun ParticleLayer() {
    val particles = remember {
        List(35) {
            Triple(
                Random.nextFloat(),
                Random.nextFloat(),
                Random.nextFloat() * 0.5f + 0.3f
            )
        }
    }
    val infiniteTransition = rememberInfiniteTransition(label = "particles")
    val time by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "time"
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        particles.forEach { (px, py, sizeRatio) ->
            val offsetY = (time * 200f * sizeRatio) % h
            val offsetX = sin((time * 2f + px) * PI.toFloat()) * 40f
            val x = (px * w + offsetX).mod(w)
            val y = (py * h + offsetY).mod(h)
            val radius = 1.5f * sizeRatio + 1f
            val alpha = 0.4f * sizeRatio

            drawCircle(
                color = Color(0xFF00E5FF).copy(alpha = alpha),
                radius = radius,
                center = Offset(x, y)
            )

            if ((px + py) > 1.3f) {
                drawCircle(
                    color = Color(0xFFFF4081).copy(alpha = alpha * 0.7f),
                    radius = radius * 0.8f,
                    center = Offset(x + 2f, y + 2f)
                )
            }
        }
    }
}

@Composable
private fun ProgressBar(progress: Float) {
    Box(
        modifier = Modifier
            .width(260.dp)
            .height(4.dp)
    ) {
        Surface(
            color = Color(0xFF1a1a3e),
            shape = RoundedCornerShape(2.dp),
            modifier = Modifier.fillMaxSize()
        ) {}

        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(
                color = Color(0xFF00E5FF).copy(alpha = 0.4f),
                style = Stroke(width = 0.8f)
            )
        }

        if (progress > 0f) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val barWidth = size.width * progress
                drawRoundRect(
                    brush = Brush.horizontalGradient(
                        listOf(
                            Color(0xFF00E5FF),
                            Color(0xFFB388FF),
                            Color(0xFFFF4081)
                        )
                    ),
                    size = Size(barWidth, size.height),
                    alpha = 1f
                )
                if (barWidth > 10f) {
                    drawCircle(
                        color = Color(0xFFFFFFFF),
                        radius = size.height * 0.8f,
                        center = Offset(barWidth - 2f, size.height / 2),
                        alpha = 0.9f
                    )
                }
            }
        }
    }
}

@Composable
private fun CornerBadge(text: String, color: Color, alpha: Float) {
    if (alpha <= 0f) return
    Surface(
        color = color.copy(alpha = 0.1f * alpha),
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = text,
            color = color.copy(alpha = alpha),
            fontSize = 10.sp,
            letterSpacing = 3.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun CornerBracketsLayer(pulse: Float) {
    val alpha = 0.6f + pulse * 0.3f
    Canvas(modifier = Modifier.fillMaxSize()) {
        val pad = 40f
        val len = 50f
        val color = Color(0xFF00E5FF).copy(alpha = alpha * 0.8f)
        val color2 = Color(0xFFFF4081).copy(alpha = alpha * 0.5f)
        val strokeW = 2f

        drawLine(color = color, start = Offset(pad, pad), end = Offset(pad + len, pad), strokeWidth = strokeW)
        drawLine(color = color, start = Offset(pad, pad), end = Offset(pad, pad + len), strokeWidth = strokeW)

        drawLine(color = color, start = Offset(size.width - pad, pad), end = Offset(size.width - pad - len, pad), strokeWidth = strokeW)
        drawLine(color = color, start = Offset(size.width - pad, pad), end = Offset(size.width - pad, pad + len), strokeWidth = strokeW)

        drawLine(color = color2, start = Offset(pad, size.height - pad), end = Offset(pad + len, size.height - pad), strokeWidth = strokeW)
        drawLine(color = color2, start = Offset(pad, size.height - pad), end = Offset(pad, size.height - pad - len), strokeWidth = strokeW)

        drawLine(color = color2, start = Offset(size.width - pad, size.height - pad), end = Offset(size.width - pad - len, size.height - pad), strokeWidth = strokeW)
        drawLine(color = color2, start = Offset(size.width - pad, size.height - pad), end = Offset(size.width - pad, size.height - pad - len), strokeWidth = strokeW)

        listOf(
            Offset(pad, pad),
            Offset(size.width - pad, pad),
            Offset(pad, size.height - pad),
            Offset(size.width - pad, size.height - pad)
        ).forEach {
            drawCircle(
                color = Color(0xFF00E5FF).copy(alpha = alpha),
                radius = 3.5f,
                center = it
            )
        }
    }
}

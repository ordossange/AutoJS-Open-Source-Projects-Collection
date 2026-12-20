package com.reflow.reader.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.reflow.reader.R
import com.reflow.reader.data.RuleMode
import com.reflow.reader.data.RuleScheme
import com.reflow.reader.reader.ReaderPhase
import com.reflow.reader.reader.ReaderUiState
import java.util.Locale

private val compactWhitespace = Regex("\\s+")

@Composable
fun ReflowBackdrop(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    val primaryGlow = colors.primary.copy(alpha = 0.10f)
    val secondaryGlow = colors.secondary.copy(alpha = 0.07f)
    Box(
        modifier
            .fillMaxSize()
            .background(colors.background)
            .drawBehind {
                val topCenter = Offset(size.width * 0.04f, size.height * 0.02f)
                val topRadius = size.width * 0.95f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(primaryGlow, Color.Transparent),
                        center = topCenter,
                        radius = topRadius,
                    ),
                    radius = topRadius,
                    center = topCenter,
                )
                val bottomCenter = Offset(size.width * 0.98f, size.height * 0.93f)
                val bottomRadius = size.width * 0.85f
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(secondaryGlow, Color.Transparent),
                        center = bottomCenter,
                        radius = bottomRadius,
                    ),
                    radius = bottomRadius,
                    center = bottomCenter,
                )
            }
    )
}

@Composable
fun ReflowMark(
    modifier: Modifier = Modifier,
    diameter: Dp = 44.dp,
) {
    Canvas(modifier.size(diameter)) {
        val w = size.width
        val h = size.height
        drawRoundRect(
            brush = Brush.linearGradient(
                colors = listOf(Color(0xFF2B6A59), Color(0xFF123F35)),
                start = Offset.Zero,
                end = Offset(w, h),
            ),
            cornerRadius = CornerRadius(w * 0.31f, h * 0.31f),
            size = size,
        )
        val stroke = Stroke(width = w * 0.058f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        val amplitude = h * 0.085f
        for (row in 0..2) {
            val y = h * (0.39f + row * 0.14f)
            val path = Path().apply {
                moveTo(w * 0.25f, y)
                cubicTo(w * 0.34f, y - amplitude, w * 0.41f, y + amplitude, w * 0.50f, y)
                cubicTo(w * 0.59f, y - amplitude, w * 0.66f, y + amplitude, w * 0.75f, y)
            }
            drawPath(
                path = path,
                color = if (row == 2) Color(0xFFF2BE8F) else Color(0xFFFFF4DD),
                style = stroke,
            )
        }
        drawCircle(
            color = Color(0xFFF2BE8F),
            radius = w * 0.036f,
            center = Offset(w * 0.755f, h * 0.70f),
        )
    }
}

@Composable
fun ModeTag(
    mode: RuleMode,
    modifier: Modifier = Modifier,
) {
    val isRegex = mode == RuleMode.REGEX
    val background = if (isRegex) {
        MaterialTheme.colorScheme.secondaryContainer
    } else {
        MaterialTheme.colorScheme.tertiaryContainer
    }
    val content = if (isRegex) {
        MaterialTheme.colorScheme.onSecondaryContainer
    } else {
        MaterialTheme.colorScheme.onTertiaryContainer
    }
    Box(
        modifier
            .clip(CircleShape)
            .background(background)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(
            text = mode.label,
            style = MaterialTheme.typography.labelSmall,
            color = content,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
fun RuleStrip(
    rule: RuleScheme,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = colors.surface,
        border = androidx.compose.foundation.BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.65f)),
        shadowElevation = 0.5.dp,
    ) {
        Row(
            modifier = Modifier.padding(start = 13.dp, end = 8.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(13.dp))
                    .background(colors.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_tune),
                    contentDescription = null,
                    tint = colors.primary,
                    modifier = Modifier.size(21.dp),
                )
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp)
            ) {
                Text(
                    text = "当前规则",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.onSurfaceVariant,
                )
                Row(
                    modifier = Modifier.padding(top = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = rule.name,
                        style = MaterialTheme.typography.titleSmall,
                        color = colors.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    Box(Modifier.padding(start = 8.dp)) {
                        ModeTag(rule.mode)
                    }
                }
            }
            Icon(
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = "切换或管理规则",
                tint = colors.onSurfaceVariant.copy(alpha = 0.8f),
                modifier = Modifier
                    .padding(start = 2.dp)
                    .size(22.dp),
            )
        }
    }
}

@Composable
fun HeaderPillButton(
    icon: Int,
    label: String,
    onClick: () -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = colors.surface,
        contentColor = colors.onSurface,
        border = androidx.compose.foundation.BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.7f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = colors.primary,
                modifier = Modifier.size(18.dp),
            )
            Box(Modifier.size(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = colors.onSurface,
            )
        }
    }
}

@Composable
fun RoundIconButton(
    icon: Int,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = MaterialTheme.colorScheme.onSurface,
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(containerColor)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f), CircleShape),
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = contentDescription,
            tint = contentColor,
            modifier = Modifier.size(21.dp),
        )
    }
}

@Composable
fun QuickActionButton(
    icon: Int,
    label: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
) {
    val colors = MaterialTheme.colorScheme
    val contentAlpha = if (enabled) 1f else 0.36f
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = CircleShape,
        color = colors.surfaceVariant.copy(alpha = if (enabled) 0.8f else 0.45f),
        contentColor = colors.onSurfaceVariant.copy(alpha = contentAlpha),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                modifier = Modifier.size(16.dp),
            )
            Box(Modifier.size(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = colors.onSurfaceVariant.copy(alpha = contentAlpha),
                fontWeight = FontWeight.Medium,
            )
        }
    }
}

@Composable
fun PlayerCard(
    state: ReaderUiState,
    onPlayPause: () -> Unit,
    onReplay: () -> Unit,
    onStop: () -> Unit,
    onSpeedClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val container = colors.primaryContainer
    val content = colors.onPrimaryContainer
    val accent = colors.primary

    val title: String
    val caption: String
    when (state.phase) {
        ReaderPhase.IDLE -> {
            title = "准备朗读"
            caption = "智能分段，按你的节奏读出文字"
        }

        ReaderPhase.PREPARING -> {
            title = "正在准备朗读…"
            caption = "正在合成本段语音"
        }

        ReaderPhase.PLAYING -> {
            title = "正在朗读  ${state.index + 1} / ${state.total}"
            caption = compactPreview(state.currentSegment)
        }

        ReaderPhase.PAUSED -> {
            title = "已暂停  ${state.index + 1} / ${state.total}"
            caption = compactPreview(state.currentSegment)
        }

        ReaderPhase.FINISHED -> {
            title = "朗读完成"
            caption = "共 ${state.total} 段 · 可从头重播或重新开始"
        }

        ReaderPhase.ERROR -> {
            title = "朗读暂不可用"
            caption = state.errorMessage ?: "请检查系统语音引擎"
        }
    }

    val playDescription = when (state.phase) {
        ReaderPhase.PLAYING -> "暂停朗读"
        ReaderPhase.PAUSED -> "继续朗读"
        ReaderPhase.PREPARING -> "正在准备朗读"
        else -> "开始朗读"
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = container,
        contentColor = content,
        border = androidx.compose.foundation.BorderStroke(1.dp, accent.copy(alpha = 0.16f)),
    ) {
        Box {
            Canvas(Modifier.matchParentSize()) {
                val waveColor = accent.copy(alpha = 0.09f)
                val stroke = Stroke(width = 1.6.dp.toPx(), cap = StrokeCap.Round)
                for (row in 0..2) {
                    val y = size.height * (0.18f + row * 0.3f)
                    val path = Path().apply {
                        moveTo(size.width * 0.55f, y)
                        cubicTo(
                            size.width * 0.67f, y - size.height * 0.18f,
                            size.width * 0.78f, y + size.height * 0.18f,
                            size.width * 0.9f, y,
                        )
                        cubicTo(
                            size.width * 0.96f, y - size.height * 0.1f,
                            size.width * 1.0f, y + size.height * 0.08f,
                            size.width * 1.08f, y,
                        )
                    }
                    drawPath(path, waveColor, style = stroke)
                }
            }
            Column(
                modifier = Modifier.padding(start = 18.dp, end = 13.dp, top = 13.dp, bottom = 13.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(R.drawable.ic_headphones),
                        contentDescription = null,
                        tint = content.copy(alpha = 0.82f),
                        modifier = Modifier.size(18.dp),
                    )
                    Box(Modifier.size(6.dp))
                    Text(
                        text = "朗读",
                        style = MaterialTheme.typography.labelMedium,
                        color = content.copy(alpha = 0.82f),
                        fontWeight = FontWeight.SemiBold,
                    )
                    Box(Modifier.weight(1f))
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(colors.surface.copy(alpha = 0.55f))
                            .clickable(onClick = onSpeedClick)
                            .padding(horizontal = 10.dp, vertical = 5.dp),
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = String.format(Locale.US, "%.1f×", state.speechRate),
                                style = MaterialTheme.typography.labelMedium,
                                color = content,
                                fontWeight = FontWeight.SemiBold,
                            )
                            Icon(
                                painter = painterResource(R.drawable.ic_expand_more),
                                contentDescription = "调整朗读语速",
                                tint = content.copy(alpha = 0.8f),
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.padding(top = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        onClick = onPlayPause,
                        enabled = state.phase != ReaderPhase.PREPARING,
                        modifier = Modifier.size(52.dp),
                        shape = CircleShape,
                        color = accent,
                        contentColor = colors.onPrimary,
                    ) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            if (state.phase == ReaderPhase.PREPARING) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(22.dp),
                                    color = colors.onPrimary,
                                    strokeWidth = 2.4.dp,
                                )
                            } else {
                                Icon(
                                    painter = painterResource(
                                        if (state.phase == ReaderPhase.PLAYING) R.drawable.ic_pause
                                        else R.drawable.ic_play
                                    ),
                                    contentDescription = playDescription,
                                    tint = colors.onPrimary,
                                    modifier = Modifier.size(27.dp),
                                )
                            }
                        }
                    }
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp),
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleSmall,
                            color = content,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        PlayerProgressBar(
                            progress = state.progress,
                            modifier = Modifier.padding(top = 6.dp),
                            trackColor = content.copy(alpha = 0.14f),
                            indicatorColor = accent,
                        )
                        Text(
                            text = caption,
                            style = MaterialTheme.typography.labelSmall,
                            color = content.copy(alpha = 0.72f),
                            maxLines = if (state.phase == ReaderPhase.ERROR) 2 else 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(top = 5.dp),
                        )
                    }
                    MiniTransportButton(
                        icon = R.drawable.ic_replay,
                        contentDescription = "从头播放",
                        enabled = state.hasSession && state.phase != ReaderPhase.PREPARING,
                        onClick = onReplay,
                        tint = content,
                        background = colors.surface.copy(alpha = 0.46f),
                        modifier = Modifier.padding(start = 5.dp),
                    )
                    MiniTransportButton(
                        icon = R.drawable.ic_stop,
                        contentDescription = "停止朗读",
                        enabled = state.phase != ReaderPhase.IDLE && state.phase != ReaderPhase.FINISHED,
                        onClick = onStop,
                        tint = content,
                        background = colors.surface.copy(alpha = 0.46f),
                        modifier = Modifier.padding(start = 4.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun PlayerProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    trackColor: Color,
    indicatorColor: Color,
) {
    val safeProgress = progress.coerceIn(0f, 1f)
    Box(
        modifier
            .fillMaxWidth()
            .height(5.dp)
            .clip(CircleShape)
            .background(trackColor),
    ) {
        if (safeProgress > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(safeProgress)
                    .height(5.dp)
                    .clip(CircleShape)
                    .background(indicatorColor),
            )
        }
    }
}

@Composable
private fun MiniTransportButton(
    icon: Int,
    contentDescription: String,
    enabled: Boolean,
    onClick: () -> Unit,
    tint: Color,
    background: Color,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(background)
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = contentDescription,
            tint = tint.copy(alpha = if (enabled) 1f else 0.34f),
            modifier = Modifier.size(18.dp),
        )
    }
}

@Composable
fun TipsCard(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = colors.surface.copy(alpha = 0.82f),
        border = androidx.compose.foundation.BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.5f)),
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "让阅读顺流而下",
                style = MaterialTheme.typography.titleLarge,
                color = colors.onSurface,
            )
            Text(
                text = "三个小习惯，让整理与朗读更顺手。",
                style = MaterialTheme.typography.bodySmall,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 3.dp, bottom = 12.dp),
            )
            TipRow("01", "先整理", "粘贴文本，点按「应用当前规则」清理格式或批量替换。")
            TipRow("02", "再朗读", "朗读会自动按语义分段，并把停顿留在句子之后。")
            TipRow("03", "随手回", "在设置里开启后台悬浮条，切到别的应用后轻点边缘即可返回。")
            Text(
                text = "草稿、规则和偏好只保存在这台设备上。",
                style = MaterialTheme.typography.labelSmall,
                color = colors.onSurfaceVariant,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
    }
}

@Composable
private fun TipRow(number: String, title: String, body: String) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier.padding(vertical = 5.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(colors.primaryContainer),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = number,
                style = MaterialTheme.typography.labelSmall,
                color = colors.primary,
                fontWeight = FontWeight.Bold,
            )
        }
        Column(Modifier.padding(start = 10.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = colors.onSurface,
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodySmall,
                color = colors.onSurfaceVariant,
            )
        }
    }
}

fun formatCharCount(count: Int): String =
    String.format(Locale.getDefault(), "%,d 字", count)

private fun compactPreview(segment: String?): String {
    val compact = segment.orEmpty().replace(compactWhitespace, " ").trim()
    if (compact.isEmpty()) return "…"
    return if (compact.length > 46) compact.take(46) + "…" else compact
}

package com.reflow.reader.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.reflow.reader.R

enum class NoticeTone {
    INFO,
    ERROR,
}

/**
 * An in-layout status message. Unlike a Snackbar it never floats above the
 * editor or player: its slot expands above the content and collapses when the
 * message is dismissed or times out.
 */
data class Notice(
    val id: Long,
    val text: String,
    val action: MessageAction? = null,
    val tone: NoticeTone = NoticeTone.INFO,
)

@Composable
fun NoticeSlot(
    notice: Notice?,
    onAction: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    topPadding: Dp = 10.dp,
    bottomPadding: Dp = 0.dp,
) {
    AnimatedContent(
        targetState = notice,
        modifier = modifier,
        transitionSpec = {
            (fadeIn(animationSpec = tween(170)) togetherWith fadeOut(animationSpec = tween(110)))
                .using(SizeTransform(clip = true))
        },
        contentAlignment = Alignment.TopCenter,
        label = "NoticeSlot",
    ) { current ->
        if (current != null) {
            NoticeBar(
                notice = current,
                onAction = onAction,
                onDismiss = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = topPadding, bottom = bottomPadding),
            )
        }
    }
}

@Composable
private fun NoticeBar(
    notice: Notice,
    onAction: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val isError = notice.tone == NoticeTone.ERROR
    val container = if (isError) colors.errorContainer.copy(alpha = 0.86f) else colors.primaryContainer.copy(alpha = 0.82f)
    val content = if (isError) colors.onErrorContainer else colors.onPrimaryContainer
    val border = if (isError) colors.error.copy(alpha = 0.30f) else colors.primary.copy(alpha = 0.18f)
    val accent = if (isError) colors.error else colors.primary
    val badge = if (isError) colors.error.copy(alpha = 0.13f) else colors.surface.copy(alpha = 0.56f)
    val actionLabel = when (notice.action) {
        MessageAction.UNDO -> "撤销"
        MessageAction.EDIT_RULE -> "编辑规则"
        null -> null
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = container,
        border = BorderStroke(1.dp, border),
        shadowElevation = 0.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(badge),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(accent),
                )
            }
            Text(
                text = notice.text,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                color = content,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 10.dp, end = 4.dp),
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
            )
            if (actionLabel != null) {
                TextButton(
                    onClick = onAction,
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    colors = ButtonDefaults.textButtonColors(contentColor = accent),
                ) {
                    Text(
                        text = actionLabel,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
            IconButton(
                onClick = onDismiss,
                modifier = Modifier.size(36.dp),
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_close),
                    contentDescription = "关闭提示",
                    tint = content.copy(alpha = 0.72f),
                    modifier = Modifier.size(17.dp),
                )
            }
        }
    }
}

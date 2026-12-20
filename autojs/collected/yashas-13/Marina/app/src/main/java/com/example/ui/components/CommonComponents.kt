package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Accessibility
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AssignedAgent
import com.example.data.model.TaskPriority
import com.example.ui.theme.MarinaAccentAmber
import com.example.ui.theme.MarinaAccentBlue
import com.example.ui.theme.MarinaAccentPurple
import com.example.ui.theme.MarinaAccentRed
import com.example.ui.theme.MarinaBorder
import com.example.ui.theme.MarinaPrimary
import com.example.ui.theme.MarinaSecondary
import com.example.ui.theme.MarinaSurface
import com.example.ui.theme.MarinaSurfaceCard
import com.example.ui.theme.MarinaTertiary
import com.example.ui.theme.MarinaTextMuted
import com.example.ui.theme.MarinaTextPrimary
import com.example.ui.theme.MarinaTextSecondary

@Composable
fun MarinaTopBar(
    isAccessibilityEnabled: Boolean,
    isOverlayActive: Boolean,
    isVoiceListening: Boolean = false,
    onStatusClick: () -> Unit,
    onVoiceClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0F172A),
                        Color(0xFF090D16)
                    )
                )
            )
            .border(width = 1.dp, color = MarinaBorder.copy(alpha = 0.5f))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Brand Logo & Title
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(MarinaPrimary, MarinaSecondary)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.SmartToy,
                        contentDescription = "Marina AI Icon",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "MARINA",
                            fontWeight = FontWeight.Black,
                            fontSize = 17.sp,
                            color = MarinaTextPrimary,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "AI",
                            fontWeight = FontWeight.Black,
                            fontSize = 17.sp,
                            color = MarinaSecondary,
                            letterSpacing = 1.sp
                        )
                    }
                    Text(
                        text = "Mobile OS Automation Platform",
                        fontSize = 11.sp,
                        color = MarinaTextMuted
                    )
                }
            }

            // Quick Status Indicators
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(MarinaSurfaceCard)
                    .border(1.dp, MarinaBorder, RoundedCornerShape(20.dp))
                    .clickable { onStatusClick() }
                    .padding(horizontal = 10.dp, vertical = 6.dp)
                    .testTag("top_status_badge")
            ) {
                // Accessibility pill
                Icon(
                    imageVector = Icons.Default.Accessibility,
                    contentDescription = "Accessibility",
                    tint = if (isAccessibilityEnabled) MarinaTertiary else MarinaAccentAmber,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .clip(CircleShape)
                        .background(if (isAccessibilityEnabled) MarinaTertiary else MarinaAccentAmber)
                )

                Spacer(modifier = Modifier.width(10.dp))

                // Overlay pill
                Icon(
                    imageVector = Icons.Default.Layers,
                    contentDescription = "Overlay HUD",
                    tint = if (isOverlayActive) MarinaSecondary else MarinaTextMuted,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .clip(CircleShape)
                        .background(if (isOverlayActive) MarinaSecondary else MarinaTextMuted)
                )

                Spacer(modifier = Modifier.width(10.dp))

                // Voice Mic pill
                Icon(
                    imageVector = Icons.Default.Mic,
                    contentDescription = "Voice Commands",
                    tint = if (isVoiceListening) MarinaSecondary else MarinaTextMuted,
                    modifier = Modifier
                        .size(15.dp)
                        .clickable(enabled = onVoiceClick != null) { onVoiceClick?.invoke() }
                )
                Spacer(modifier = Modifier.width(4.dp))
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .clip(CircleShape)
                        .background(if (isVoiceListening) MarinaSecondary else MarinaTextMuted)
                )
            }
        }
    }
}

@Composable
fun PriorityBadge(priority: TaskPriority, modifier: Modifier = Modifier) {
    val (bgColor, textColor, text) = when (priority) {
        TaskPriority.CRITICAL -> Triple(MarinaAccentRed.copy(alpha = 0.2f), MarinaAccentRed, "CRITICAL")
        TaskPriority.HIGH -> Triple(MarinaAccentAmber.copy(alpha = 0.2f), MarinaAccentAmber, "HIGH")
        TaskPriority.MEDIUM -> Triple(MarinaAccentBlue.copy(alpha = 0.2f), MarinaAccentBlue, "MED")
        TaskPriority.LOW -> Triple(MarinaTertiary.copy(alpha = 0.2f), MarinaTertiary, "LOW")
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(bgColor)
            .border(1.dp, textColor.copy(alpha = 0.5f), RoundedCornerShape(6.dp))
            .padding(horizontal = 7.dp, vertical = 3.dp)
    ) {
        Text(
            text = text,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}

@Composable
fun AgentBadge(agent: AssignedAgent, modifier: Modifier = Modifier) {
    val (label, color) = when (agent) {
        AssignedAgent.MARINA_CODER -> "Marina Coder" to MarinaPrimary
        AssignedAgent.DEVICE_QA_BOT -> "Device QA" to MarinaSecondary
        AssignedAgent.SYSTEM_AUTOMATOR -> "Automator" to MarinaAccentPurple
        AssignedAgent.HUMAN_ENGINEER -> "Engineer" to MarinaAccentAmber
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(color.copy(alpha = 0.15f))
            .padding(horizontal = 7.dp, vertical = 3.dp)
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            text = label,
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium,
            color = color
        )
    }
}

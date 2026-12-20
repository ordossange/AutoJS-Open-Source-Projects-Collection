package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.IntegrationInstructions
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ai.MarinaAgentBrain
import com.example.ui.MarinaViewModel
import com.example.ui.theme.MarinaAccentAmber
import com.example.ui.theme.MarinaAccentBlue
import com.example.ui.theme.MarinaAccentPurple
import com.example.ui.theme.MarinaAccentRed
import com.example.ui.theme.MarinaBorder
import com.example.ui.theme.MarinaPrimary
import com.example.ui.theme.MarinaSecondary
import com.example.ui.theme.MarinaSurface
import com.example.ui.theme.MarinaSurfaceCard
import com.example.ui.theme.MarinaSurfaceVariant
import com.example.ui.theme.MarinaTertiary
import com.example.ui.theme.MarinaTextMuted
import com.example.ui.theme.MarinaTextPrimary
import com.example.ui.theme.MarinaTextSecondary
import com.example.ui.theme.TerminalBackground
import com.example.ui.theme.TerminalTextCyan
import com.example.ui.theme.TerminalTextGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MarinaAgentBrainScreen(
    viewModel: MarinaViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val agentGoal by viewModel.agentGoal.collectAsStateWithLifecycle()
    val agentModel by viewModel.agentModel.collectAsStateWithLifecycle()
    val uiElements by viewModel.uiElements.collectAsStateWithLifecycle()
    val isAgentRunning by viewModel.isAgentRunning.collectAsStateWithLifecycle()
    val agentLogs by viewModel.agentStepLogs.collectAsStateWithLifecycle()
    val lastThought by viewModel.lastAgentThought.collectAsStateWithLifecycle()
    val lastAction by viewModel.lastAgentAction.collectAsStateWithLifecycle()

    var showSetupDialog by remember { mutableStateOf(false) }
    var selectedSetupTab by remember { mutableStateOf("system") }

    fun copyToClipboard(text: String, label: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
        Toast.makeText(context, "Copied $label to clipboard!", Toast.LENGTH_SHORT).show()
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MarinaSurface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Title & Setup Exporter
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MarinaPrimary.copy(alpha = 0.25f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Psychology,
                            contentDescription = "Brain",
                            tint = MarinaSecondary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Marina OS Agent Brain",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MarinaTextPrimary
                        )
                        Text(
                            text = "Autonomous UI Loop & Google AI Studio Bridge",
                            fontSize = 11.sp,
                            color = MarinaTextMuted
                        )
                    }
                }

                Button(
                    onClick = { showSetupDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceCard),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .border(1.dp, MarinaBorder, RoundedCornerShape(8.dp))
                        .testTag("ai_studio_setup_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.IntegrationInstructions,
                        contentDescription = "Setup",
                        tint = MarinaSecondary,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("AI Studio Setup", fontSize = 11.sp, color = MarinaTextPrimary)
                }
            }
        }

        // Model Settings & Temperature Banner
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MarinaSurfaceCard),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MarinaBorder))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "MODEL CONFIGURATION",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MarinaSecondary,
                            letterSpacing = 1.sp
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(MarinaTertiary.copy(alpha = 0.2f))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "MIME: application/json",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MarinaTertiary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Gemini 2.0 Flash
                        val isFlash = agentModel == "gemini-2.0-flash"
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isFlash) MarinaPrimary.copy(alpha = 0.25f) else MarinaSurfaceVariant)
                                .border(1.dp, if (isFlash) MarinaPrimary else MarinaBorder, RoundedCornerShape(8.dp))
                                .clickable { viewModel.setAgentModel("gemini-2.0-flash") }
                                .padding(8.dp)
                        ) {
                            Column {
                                Text(
                                    text = "Gemini 2.0 Flash",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isFlash) MarinaSecondary else MarinaTextPrimary
                                )
                                Text(
                                    text = "Fastest UI action loops (Temp: 0.1)",
                                    fontSize = 10.sp,
                                    color = MarinaTextMuted
                                )
                            }
                        }

                        // Gemini 1.5 Pro
                        val isPro = agentModel == "gemini-1.5-pro"
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isPro) MarinaPrimary.copy(alpha = 0.25f) else MarinaSurfaceVariant)
                                .border(1.dp, if (isPro) MarinaPrimary else MarinaBorder, RoundedCornerShape(8.dp))
                                .clickable { viewModel.setAgentModel("gemini-1.5-pro") }
                                .padding(8.dp)
                        ) {
                            Column {
                                Text(
                                    text = "Gemini 1.5 Pro",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isPro) MarinaSecondary else MarinaTextPrimary
                                )
                                Text(
                                    text = "Deep reasoning & multi-step plans",
                                    fontSize = 10.sp,
                                    color = MarinaTextMuted
                                )
                            }
                        }
                    }
                }
            }
        }

        // Agent Goal & Preset Scenarios
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MarinaSurfaceCard),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MarinaBorder))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "OPERATIONAL GOAL",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MarinaSecondary,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    OutlinedTextField(
                        value = agentGoal,
                        onValueChange = { viewModel.setAgentGoal(it) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("agent_goal_input"),
                        minLines = 2,
                        maxLines = 3
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Quick Test Scenarios:",
                        fontSize = 10.sp,
                        color = MarinaTextMuted
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(MarinaSurfaceVariant)
                                .clickable { viewModel.loadScenario("github_search") }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("GitHub Search & Star", fontSize = 11.sp, color = MarinaTextPrimary)
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(MarinaSurfaceVariant)
                                .clickable { viewModel.loadScenario("autojs_search") }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("AutoJs6 Repo Search", fontSize = 11.sp, color = MarinaTextPrimary)
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(MarinaSurfaceVariant)
                                .clickable { viewModel.loadScenario("system_recents") }
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("Recents & Minimize All", fontSize = 11.sp, color = MarinaTextPrimary)
                        }
                    }
                }
            }
        }

        // Live Node Tree State Inspection
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = TerminalBackground),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MarinaBorder))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "CURRENT SCREEN NODES [${uiElements.size} DETECTED]",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = TerminalTextCyan,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = "1080x2400",
                            fontSize = 10.sp,
                            fontFamily = FontFamily.Monospace,
                            color = MarinaTextMuted
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    uiElements.forEach { el ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 3.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(MarinaSurfaceVariant)
                                        .padding(horizontal = 5.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "ID: ${el.id}",
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily.Monospace,
                                        color = MarinaSecondary
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "\"${el.text}\"",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MarinaTextPrimary
                                )
                            }
                            Text(
                                text = "${el.bounds}",
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                color = TerminalTextGreen
                            )
                        }
                    }
                }
            }
        }

        // Autonomous Control Buttons: Single Step vs Full Loop
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Single Step
                Button(
                    onClick = { viewModel.runAutonomousAgentStep(context) },
                    enabled = !isAgentRunning,
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp)
                        .testTag("agent_single_step_button")
                ) {
                    if (isAgentRunning) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Step",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Step Action ▶",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Full Loop
                Button(
                    onClick = {
                        if (isAgentRunning) {
                            viewModel.stopAutonomousAgent()
                        } else {
                            viewModel.runAutonomousAgentLoop(context)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isAgentRunning) MarinaAccentRed else MarinaTertiary
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp)
                        .testTag("agent_full_loop_button")
                ) {
                    Icon(
                        imageVector = if (isAgentRunning) Icons.Default.Close else Icons.Default.AutoAwesome,
                        contentDescription = "Loop",
                        tint = if (isAgentRunning) Color.White else Color.Black,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isAgentRunning) "Abort Loop ✕" else "Run Full Loop ⚡",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        color = if (isAgentRunning) Color.White else Color.Black
                    )
                }
            }
        }

        // Live Thought & Action Banner
        if (lastThought.isNotBlank() || lastAction.isNotBlank()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MarinaPrimary))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "AGENT DECISION REASONING [thought]",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = MarinaSecondary,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = lastThought,
                            fontSize = 12.sp,
                            color = MarinaTextPrimary,
                            lineHeight = 17.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "DISPATCHED JSON ACTION [action]",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = TerminalTextGreen,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = lastAction,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            color = TerminalTextCyan
                        )
                    }
                }
            }
        }

        // Step History Log
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "AUTONOMOUS EXECUTION HISTORY",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp,
                    color = MarinaSecondary
                )
                TextButton(onClick = { viewModel.clearAgentLogs() }) {
                    Text("Clear", fontSize = 11.sp, color = MarinaTextMuted)
                }
            }
        }

        if (agentLogs.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Click 'Step Action ▶' or 'Run Full Loop ⚡' to start autonomous agent loop.",
                        fontSize = 12.sp,
                        color = MarinaTextMuted
                    )
                }
            }
        } else {
            items(agentLogs, key = { "${it.stepIndex}_${it.timeFormatted}" }) { step ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = MarinaSurfaceCard),
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MarinaBorder))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(MarinaPrimary.copy(alpha = 0.2f))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "Step #${step.stepIndex}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MarinaSecondary
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (step.isSuccess) "✔ Dispatched" else "✖ Failed",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (step.isSuccess) MarinaTertiary else MarinaAccentRed
                                )
                            }
                            Text(
                                text = step.timeFormatted,
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Monospace,
                                color = MarinaTextMuted
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = step.thought,
                            fontSize = 12.sp,
                            color = MarinaTextSecondary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = step.actionLabel,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            color = TerminalTextGreen
                        )
                    }
                }
            }
        }
    }

    // Google AI Studio Configuration Setup Dialog
    if (showSetupDialog) {
        AlertDialog(
            onDismissRequest = { showSetupDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.IntegrationInstructions,
                        contentDescription = "Setup",
                        tint = MarinaSecondary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Google AI Studio Agent Setup", color = MarinaTextPrimary, fontSize = 16.sp)
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Button(
                            onClick = { selectedSetupTab = "system" },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (selectedSetupTab == "system") MarinaPrimary else MarinaSurfaceVariant
                            ),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("System Prompt", fontSize = 10.sp)
                        }

                        Button(
                            onClick = { selectedSetupTab = "tools" },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (selectedSetupTab == "tools") MarinaPrimary else MarinaSurfaceVariant
                            ),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Function Tools", fontSize = 10.sp)
                        }
                    }

                    val contentToDisplay = if (selectedSetupTab == "system") {
                        MarinaAgentBrain.MARINA_OS_SYSTEM_INSTRUCTIONS
                    } else {
                        MarinaAgentBrain.MARINA_OS_FUNCTION_CALLING_SCHEMA
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(TerminalBackground)
                            .padding(10.dp)
                    ) {
                        Text(
                            text = contentToDisplay,
                            fontSize = 10.sp,
                            fontFamily = FontFamily.Monospace,
                            color = TerminalTextGreen,
                            lineHeight = 14.sp
                        )
                    }

                    Button(
                        onClick = {
                            copyToClipboard(
                                contentToDisplay,
                                if (selectedSetupTab == "system") "System Instructions" else "Function Declarations"
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MarinaSecondary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(imageVector = Icons.Default.ContentCopy, contentDescription = "Copy", tint = Color.Black, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Copy to Clipboard", fontSize = 12.sp, color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showSetupDialog = false }) {
                    Text("Close", color = MarinaTextSecondary)
                }
            },
            containerColor = MarinaSurfaceCard
        )
    }
}

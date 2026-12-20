package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.ViewAgenda
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.MarinaRepository
import com.example.data.model.ActionType
import com.example.data.model.ActionWorkflow
import com.example.data.model.DeviceActionStep
import com.example.service.TouchVisualEvent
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
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LiveDeviceControllerScreen(
    viewModel: MarinaViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val isAccessibilityConnected by viewModel.isAccessibilityConnected.collectAsStateWithLifecycle()
    val lastResult by viewModel.lastActionResult.collectAsStateWithLifecycle()
    val workflows by viewModel.workflows.collectAsStateWithLifecycle()
    val runningWorkflowId by viewModel.runningWorkflowId.collectAsStateWithLifecycle()
    val workflowCurrentStep by viewModel.workflowCurrentStep.collectAsStateWithLifecycle()
    val isAiGenerating by viewModel.isAiGenerating.collectAsStateWithLifecycle()

    var showAiMacroDialog by remember { mutableStateOf(false) }
    var showCreateWorkflowDialog by remember { mutableStateOf(false) }

    // Visual ripple effect state for touchscreen canvas
    val visualPointers = remember { mutableStateListOf<TouchVisualEvent>() }

    LaunchedEffect(Unit) {
        viewModel.touchVisualEvents.collectLatest { event ->
            visualPointers.add(event)
            if (visualPointers.size > 5) {
                visualPointers.removeAt(0)
            }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MarinaSurface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Title & Accessibility Bridge Status
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Live Device Controller",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MarinaTextPrimary
                    )
                    Text(
                        text = "Interactive Gesture & Global Action Dispatcher",
                        fontSize = 11.sp,
                        color = MarinaTextMuted
                    )
                }

                // Connection badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isAccessibilityConnected) MarinaTertiary.copy(alpha = 0.2f) else MarinaAccentAmber.copy(alpha = 0.2f))
                        .border(
                            1.dp,
                            if (isAccessibilityConnected) MarinaTertiary else MarinaAccentAmber,
                            RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(if (isAccessibilityConnected) MarinaTertiary else MarinaAccentAmber)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isAccessibilityConnected) "ACCESSIBILITY LIVE" else "SANDBOX SIMULATION",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isAccessibilityConnected) MarinaTertiary else MarinaAccentAmber
                        )
                    }
                }
            }
        }

        // Active Workflow Execution Banner
        if (runningWorkflowId != null) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MarinaPrimary.copy(alpha = 0.25f)),
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MarinaPrimary))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                color = MarinaSecondary,
                                strokeWidth = 2.5.dp
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Executing Action Workflow...",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MarinaTextPrimary
                                )
                                Text(
                                    text = workflowCurrentStep,
                                    fontSize = 11.sp,
                                    color = MarinaSecondary
                                )
                            }
                        }

                        IconButton(
                            onClick = { viewModel.stopRunningWorkflow() }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Cancel",
                                tint = MarinaAccentRed
                            )
                        }
                    }
                }
            }
        }

        // Live Device Interactive Touchscreen Canvas
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF070B14)),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MarinaBorder))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Interactive Screen Viewport",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MarinaTextSecondary
                        )
                        Text(
                            text = "Tap canvas to dispatch coordinates",
                            fontSize = 10.sp,
                            color = MarinaTextMuted
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Canvas viewport
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFF030712))
                            .border(1.dp, MarinaSecondary.copy(alpha = 0.4f), RoundedCornerShape(12.dp))
                            .pointerInput(Unit) {
                                detectTapGestures { offset ->
                                    val mappedX = (offset.x / size.width) * 1080f
                                    val mappedY = (offset.y / size.height) * 2400f
                                    viewModel.executeDeviceAction(
                                        ActionType.TAP,
                                        context,
                                        x = mappedX,
                                        y = mappedY
                                    )
                                }
                            }
                            .testTag("device_screen_canvas")
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            // Subtle grid lines
                            val stepX = size.width / 8f
                            val stepY = size.height / 6f
                            for (i in 1..7) {
                                drawLine(
                                    color = Color(0x1038BDF8),
                                    start = Offset(i * stepX, 0f),
                                    end = Offset(i * stepX, size.height),
                                    strokeWidth = 1f
                                )
                            }
                            for (j in 1..5) {
                                drawLine(
                                    color = Color(0x1038BDF8),
                                    start = Offset(0f, j * stepY),
                                    end = Offset(size.width, j * stepY),
                                    strokeWidth = 1f
                                )
                            }

                            // Render touch visual events
                            visualPointers.forEach { event ->
                                val cx = (event.x / 1080f) * size.width
                                val cy = (event.y / 2400f) * size.height

                                if (event.isSwipe) {
                                    val ex = (event.endX / 1080f) * size.width
                                    val ey = (event.endY / 2400f) * size.height
                                    drawLine(
                                        color = Color(0xFF06B6D4),
                                        start = Offset(cx, cy),
                                        end = Offset(ex, ey),
                                        strokeWidth = 6f,
                                        cap = StrokeCap.Round
                                    )
                                    drawCircle(
                                        color = Color(0xFF10B981),
                                        radius = 12f,
                                        center = Offset(ex, ey)
                                    )
                                } else {
                                    // Tap ring
                                    drawCircle(
                                        color = Color(0x508B5CF6),
                                        radius = 32f,
                                        center = Offset(cx, cy)
                                    )
                                    drawCircle(
                                        color = Color(0xFF8B5CF6),
                                        radius = 12f,
                                        center = Offset(cx, cy)
                                    )
                                    drawCircle(
                                        color = Color.White,
                                        radius = 4f,
                                        center = Offset(cx, cy)
                                    )
                                }
                            }
                        }

                        // Last action feedback badge
                        lastResult?.let { res ->
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(8.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(Color(0xE00F172A))
                                    .border(1.dp, MarinaBorder, RoundedCornerShape(16.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "DISPATCH: ${res.message}",
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace,
                                    color = if (res.success) MarinaTertiary else MarinaAccentAmber
                                )
                            }
                        }
                    }
                }
            }
        }

        // System Navigation Actions (Go Back, Go Home, Minimize All)
        item {
            Text(
                text = "SYSTEM GLOBAL ACTIONS",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp,
                color = MarinaSecondary
            )
            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // GO BACK
                Button(
                    onClick = {
                        viewModel.executeDeviceAction(ActionType.GO_BACK, context)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4338CA)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("action_go_back")
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Go Back", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }

                // GO HOME
                Button(
                    onClick = {
                        viewModel.executeDeviceAction(ActionType.GO_HOME, context)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0369A1)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("action_go_home")
                ) {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = "Home",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Go Home", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }

                // MINIMIZE ALL
                Button(
                    onClick = {
                        viewModel.executeDeviceAction(ActionType.MINIMIZE_ALL, context)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D28D9)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .weight(1.1f)
                        .height(48.dp)
                        .testTag("action_minimize_all")
                ) {
                    Icon(
                        imageVector = Icons.Default.ViewAgenda,
                        contentDescription = "Minimize All",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Minimize All", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Notifications & Screenshot secondary row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        viewModel.executeDeviceAction(ActionType.NOTIFICATIONS, context)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceCard),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .border(1.dp, MarinaBorder, RoundedCornerShape(8.dp))
                        .testTag("action_notifications")
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notifications",
                        tint = MarinaTextPrimary,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Notifications", fontSize = 11.sp, color = MarinaTextPrimary)
                }

                Button(
                    onClick = {
                        viewModel.executeDeviceAction(ActionType.TAKE_SCREENSHOT, context)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceCard),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .border(1.dp, MarinaBorder, RoundedCornerShape(8.dp))
                        .testTag("action_screenshot")
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Screenshot",
                        tint = MarinaTextPrimary,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Screenshot", fontSize = 11.sp, color = MarinaTextPrimary)
                }
            }
        }

        // Directional Gestures (Swipe & Tap)
        item {
            Text(
                text = "GESTURES & LIVE TOUCH INJECTION",
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp,
                color = MarinaSecondary
            )
            Spacer(modifier = Modifier.height(6.dp))

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Swipe Up
                Button(
                    onClick = { viewModel.executeDeviceAction(ActionType.SWIPE_UP, context) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF065F46)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("action_swipe_up")
                ) {
                    Icon(imageVector = Icons.Default.ArrowUpward, contentDescription = "Up", tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Swipe Up", fontSize = 11.sp)
                }

                // Swipe Down
                Button(
                    onClick = { viewModel.executeDeviceAction(ActionType.SWIPE_DOWN, context) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF065F46)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("action_swipe_down")
                ) {
                    Icon(imageVector = Icons.Default.ArrowDownward, contentDescription = "Down", tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Swipe Down", fontSize = 11.sp)
                }

                // Swipe Left
                Button(
                    onClick = { viewModel.executeDeviceAction(ActionType.SWIPE_LEFT, context) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF065F46)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("action_swipe_left")
                ) {
                    Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Left", tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Swipe Left", fontSize = 11.sp)
                }

                // Swipe Right
                Button(
                    onClick = { viewModel.executeDeviceAction(ActionType.SWIPE_RIGHT, context) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF065F46)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("action_swipe_right")
                ) {
                    Icon(imageVector = Icons.Default.ArrowForward, contentDescription = "Right", tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Swipe Right", fontSize = 11.sp)
                }

                // Center Tap
                Button(
                    onClick = { viewModel.executeDeviceAction(ActionType.TAP, context, x = 540f, y = 960f) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9A3412)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("action_tap_center")
                ) {
                    Icon(imageVector = Icons.Default.TouchApp, contentDescription = "Tap", tint = Color.White, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Center Tap", fontSize = 11.sp)
                }
            }
        }

        // Advanced Automation Tasks & Macro Pipelines
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "AUTOMATION MACRO PIPELINES",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp,
                        color = MarinaSecondary
                    )
                    Text(
                        text = "Orchestrated Multi-Step Device Action Sequences",
                        fontSize = 10.sp,
                        color = MarinaTextMuted
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Button(
                        onClick = { showAiMacroDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.testTag("ai_macro_generator_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "AI Macro",
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("AI Macro", fontSize = 11.sp)
                    }

                    Button(
                        onClick = { showCreateWorkflowDialog = true },
                        colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceCard),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.border(1.dp, MarinaBorder, RoundedCornerShape(8.dp))
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "New Macro",
                            tint = MarinaSecondary,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text("Custom", fontSize = 11.sp, color = MarinaTextPrimary)
                    }
                }
            }
        }

        // Workflows list
        items(workflows, key = { it.id }) { workflow ->
            val steps = remember(workflow.stepsJson) {
                MarinaRepository.deserializeSteps(workflow.stepsJson)
            }
            val isThisRunning = runningWorkflowId == workflow.id

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("workflow_card_${workflow.id}"),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isThisRunning) MarinaPrimary.copy(alpha = 0.2f) else MarinaSurfaceCard
                ),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = androidx.compose.ui.graphics.SolidColor(
                        if (isThisRunning) MarinaPrimary else MarinaBorder
                    )
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = workflow.title,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = MarinaTextPrimary
                            )
                            Text(
                                text = workflow.description,
                                fontSize = 11.sp,
                                color = MarinaTextSecondary
                            )
                        }

                        Button(
                            onClick = {
                                if (isThisRunning) {
                                    viewModel.stopRunningWorkflow()
                                } else {
                                    viewModel.runActionWorkflow(workflow, context)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isThisRunning) MarinaAccentRed else MarinaTertiary
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.testTag("run_workflow_button_${workflow.id}")
                        ) {
                            if (isThisRunning) {
                                Text("Stop ✕", fontSize = 11.sp, color = Color.White)
                            } else {
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = "Run",
                                    tint = Color.Black,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Run ▶", fontSize = 11.sp, fontWeight = FontWeight.Black, color = Color.Black)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Steps preview tags
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        steps.forEachIndexed { idx, step ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(MarinaSurfaceVariant)
                                    .padding(horizontal = 6.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = "${idx + 1}. ${step.label}",
                                    fontSize = 10.sp,
                                    color = MarinaTextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // AI Macro Synthesis Dialog
    if (showAiMacroDialog) {
        var macroPrompt by remember {
            mutableStateOf("Create a 5-step social feed automation: Tap center, Swipe Up twice, Go Back, then Minimize All.")
        }

        AlertDialog(
            onDismissRequest = { showAiMacroDialog = false },
            title = { Text("Synthesize Device Action Macro", color = MarinaTextPrimary) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Describe the device action sequence for Marina AI to compile:",
                        fontSize = 12.sp,
                        color = MarinaTextSecondary
                    )
                    OutlinedTextField(
                        value = macroPrompt,
                        onValueChange = { macroPrompt = it },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (macroPrompt.isNotBlank()) {
                            viewModel.generateAiMacroWorkflow(macroPrompt)
                            showAiMacroDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary)
                ) {
                    Text("Synthesize Macro")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAiMacroDialog = false }) {
                    Text("Cancel", color = MarinaTextSecondary)
                }
            },
            containerColor = MarinaSurfaceCard
        )
    }

    // Custom Workflow Builder Dialog
    if (showCreateWorkflowDialog) {
        var wfTitle by remember { mutableStateOf("Custom Navigation Routine") }
        var wfDesc by remember { mutableStateOf("User-defined action sequence") }

        AlertDialog(
            onDismissRequest = { showCreateWorkflowDialog = false },
            title = { Text("New Action Macro", color = MarinaTextPrimary) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = wfTitle,
                        onValueChange = { wfTitle = it },
                        label = { Text("Title") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = wfDesc,
                        onValueChange = { wfDesc = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = "Will default to: [Tap -> Swipe Up -> Go Back -> Minimize All -> Go Home]",
                        fontSize = 11.sp,
                        color = MarinaTextMuted
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (wfTitle.isNotBlank()) {
                            val defaultSteps = listOf(
                                DeviceActionStep(actionType = ActionType.TAP, label = "Center Tap", delayMs = 400),
                                DeviceActionStep(actionType = ActionType.SWIPE_UP, label = "Swipe Up", delayMs = 500),
                                DeviceActionStep(actionType = ActionType.GO_BACK, label = "Go Back", delayMs = 400),
                                DeviceActionStep(actionType = ActionType.MINIMIZE_ALL, label = "Minimize All", delayMs = 500),
                                DeviceActionStep(actionType = ActionType.GO_HOME, label = "Go Home", delayMs = 300)
                            )
                            viewModel.createWorkflow(wfTitle, wfDesc, defaultSteps)
                            showCreateWorkflowDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary)
                ) {
                    Text("Save Routine")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateWorkflowDialog = false }) {
                    Text("Cancel", color = MarinaTextSecondary)
                }
            },
            containerColor = MarinaSurfaceCard
        )
    }
}

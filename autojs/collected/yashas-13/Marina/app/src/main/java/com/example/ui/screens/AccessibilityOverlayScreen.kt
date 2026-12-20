package com.example.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Accessibility
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import com.example.data.model.ActionType
import com.example.service.DeviceActionController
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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AccessibilityOverlayScreen(
    viewModel: MarinaViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isAccessibilityConnected by viewModel.isAccessibilityConnected.collectAsStateWithLifecycle()
    val isOverlayActive by viewModel.isOverlayActive.collectAsStateWithLifecycle()
    val hasOverlayPermission = DeviceActionController.canDrawOverlays(context)
    val logs by viewModel.recentLogs.collectAsStateWithLifecycle()

    val liveNodes by DeviceActionController.liveScreenNodes.collectAsStateWithLifecycle()
    val activePkg by DeviceActionController.activePackageName.collectAsStateWithLifecycle()
    val lastEvent by DeviceActionController.lastInterceptedEvent.collectAsStateWithLifecycle()

    var showStep1Troubleshoot by remember { mutableStateOf(false) }
    var showStep2Troubleshoot by remember { mutableStateOf(false) }

    val completedPermissionsCount = (if (hasOverlayPermission) 1 else 0) + (if (isAccessibilityConnected) 1 else 0)
    val progressFraction = completedPermissionsCount / 2f

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MarinaSurface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Guided Setup Header & Progress Meter
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MarinaSurfaceCard),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MarinaBorder))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "SYSTEM PRIVILEGES SETUP",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MarinaSecondary,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "Permission Onboarding & Diagnostics",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MarinaTextPrimary
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (completedPermissionsCount == 2) MarinaTertiary.copy(alpha = 0.2f)
                                    else MarinaAccentAmber.copy(alpha = 0.2f)
                                )
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "$completedPermissionsCount / 2 GRANTED",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (completedPermissionsCount == 2) MarinaTertiary else MarinaAccentAmber
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LinearProgressIndicator(
                        progress = { progressFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp)),
                        color = if (completedPermissionsCount == 2) MarinaTertiary else MarinaSecondary,
                        trackColor = MarinaSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = if (completedPermissionsCount == 2)
                            "✔ All essential system privileges active. Marina AI can control device gestures and display floating HUD."
                        else
                            "Follow the 2 steps below to grant permissions so Marina AI can control mobile UI elements and float above external apps.",
                        fontSize = 11.sp,
                        color = MarinaTextSecondary,
                        lineHeight = 16.sp
                    )
                }
            }
        }

        // STEP 1: Display Over Other Apps (Overlay Permission)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MarinaSurfaceCard),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = androidx.compose.ui.graphics.SolidColor(
                        if (hasOverlayPermission) MarinaTertiary.copy(alpha = 0.5f) else MarinaAccentAmber
                    )
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (hasOverlayPermission) MarinaTertiary.copy(alpha = 0.2f) else MarinaAccentAmber.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "1",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (hasOverlayPermission) MarinaTertiary else MarinaAccentAmber
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Display Over Other Apps",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MarinaTextPrimary
                                )
                                Text(
                                    text = if (hasOverlayPermission) "Overlay Permission Granted" else "Action Required",
                                    fontSize = 11.sp,
                                    color = if (hasOverlayPermission) MarinaTertiary else MarinaAccentAmber
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (hasOverlayPermission) MarinaTertiary.copy(alpha = 0.2f) else MarinaAccentAmber.copy(alpha = 0.2f))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (hasOverlayPermission) "ACTIVE" else "PENDING",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (hasOverlayPermission) MarinaTertiary else MarinaAccentAmber
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Allows Marina AI to render a WindowManager floating control interface persistently on top of any active installed app to display live AI status, node telemetry, and manual interaction buttons.",
                        fontSize = 12.sp,
                        color = MarinaTextSecondary,
                        lineHeight = 17.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Guided Step Walkthrough Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(MarinaSurfaceVariant)
                            .padding(10.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("How to enable:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MarinaTextPrimary)
                            Text("1. Tap the button below to open system overlay settings.", fontSize = 11.sp, color = MarinaTextSecondary)
                            Text("2. Locate 'Marina AI' in the list.", fontSize = 11.sp, color = MarinaTextSecondary)
                            Text("3. Turn the switch 'Allow display over other apps' to ON.", fontSize = 11.sp, color = MarinaTextSecondary)
                            Text("4. Return to Marina AI.", fontSize = 11.sp, color = MarinaTextSecondary)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    if (!hasOverlayPermission) {
                        Button(
                            onClick = { DeviceActionController.openOverlaySettings(context) },
                            colors = ButtonDefaults.buttonColors(containerColor = MarinaAccentAmber),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("grant_overlay_permission_button")
                        ) {
                            Icon(imageVector = Icons.Default.Security, contentDescription = "Grant", tint = Color.Black, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Grant 'Display Over Other Apps' Permission", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { viewModel.toggleOverlayService(context) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isOverlayActive) MarinaAccentRed else MarinaSecondary
                                ),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("toggle_overlay_hud_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Layers,
                                    contentDescription = "Toggle HUD",
                                    tint = if (isOverlayActive) Color.White else Color.Black,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isOverlayActive) "Stop Floating HUD" else "Launch Floating HUD",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isOverlayActive) Color.White else Color.Black
                                )
                            }

                            Button(
                                onClick = { DeviceActionController.openOverlaySettings(context) },
                                colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceVariant),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.border(1.dp, MarinaBorder, RoundedCornerShape(8.dp))
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                    contentDescription = "Settings",
                                    tint = MarinaTextSecondary,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // STEP 2: Accessibility Service Authorization
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MarinaSurfaceCard),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = androidx.compose.ui.graphics.SolidColor(
                        if (isAccessibilityConnected) MarinaTertiary.copy(alpha = 0.5f) else MarinaAccentPurple
                    )
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (isAccessibilityConnected) MarinaTertiary.copy(alpha = 0.2f) else MarinaAccentPurple.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "2",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (isAccessibilityConnected) MarinaTertiary else MarinaAccentPurple
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Accessibility Service",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MarinaTextPrimary
                                )
                                Text(
                                    text = if (isAccessibilityConnected) "Service Connected & Active" else "Action Required",
                                    fontSize = 11.sp,
                                    color = if (isAccessibilityConnected) MarinaTertiary else MarinaAccentAmber
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isAccessibilityConnected) MarinaTertiary.copy(alpha = 0.2f) else MarinaAccentAmber.copy(alpha = 0.2f))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (isAccessibilityConnected) "CONNECTED" else "DISCONNECTED",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isAccessibilityConnected) MarinaTertiary else MarinaAccentAmber
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Allows Marina AI's autonomous engine to inspect screen node hierarchies (IDs, text, bounding boxes) and execute real system actions: Go Back, Go Home, Minimize All, and coordinate gestures without root privileges.",
                        fontSize = 12.sp,
                        color = MarinaTextSecondary,
                        lineHeight = 17.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Guided Step Walkthrough Box
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(MarinaSurfaceVariant)
                            .padding(10.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("How to enable:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MarinaTextPrimary)
                            Text("1. Tap 'Open Accessibility Settings' below.", fontSize = 11.sp, color = MarinaTextSecondary)
                            Text("2. Tap 'Installed apps' or 'Downloaded services'.", fontSize = 11.sp, color = MarinaTextSecondary)
                            Text("3. Tap 'Marina AI' from the list.", fontSize = 11.sp, color = MarinaTextSecondary)
                            Text("4. Turn the switch to ON and confirm system dialog.", fontSize = 11.sp, color = MarinaTextSecondary)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { DeviceActionController.openAccessibilitySettings(context) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isAccessibilityConnected) MarinaSurfaceVariant else MarinaPrimary
                        ),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("open_accessibility_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                            contentDescription = "Open Settings",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isAccessibilityConnected) "Open Accessibility Settings (Enabled ✔)" else "Open Accessibility Settings to Enable",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }

        // STEP 3: Real-Time Diagnostics & Screen Node Inspector Probe
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = TerminalBackground),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MarinaBorder))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Speed,
                                contentDescription = "Diagnostics",
                                tint = TerminalTextCyan,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "REAL-TIME SERVICE DIAGNOSTICS",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = TerminalTextCyan,
                                letterSpacing = 1.sp
                            )
                        }

                        Button(
                            onClick = {
                                val captured = DeviceActionController.captureLiveScreenHierarchy()
                                Toast.makeText(context, "Captured ${captured.size} live nodes from active window!", Toast.LENGTH_SHORT).show()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceVariant),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.height(30.dp)
                        ) {
                            Icon(imageVector = Icons.Default.Refresh, contentDescription = "Refresh", tint = MarinaSecondary, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Capture Nodes", fontSize = 10.sp, color = MarinaTextPrimary)
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Active Window Package: $activePkg",
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        color = TerminalTextGreen
                    )
                    Text(
                        text = "Last Intercepted Event: $lastEvent",
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        color = MarinaTextMuted
                    )
                    Text(
                        text = "Detected Interactive Nodes: ${liveNodes.size}",
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        color = MarinaSecondary
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Live Action Test Suite:",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MarinaTextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Button(
                            onClick = { DeviceActionController.executeAction(ActionType.GO_BACK, context, source = "DIAGNOSTICS") },
                            colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Text("Test Back", fontSize = 10.sp)
                        }

                        Button(
                            onClick = { DeviceActionController.executeAction(ActionType.GO_HOME, context, source = "DIAGNOSTICS") },
                            colors = ButtonDefaults.buttonColors(containerColor = MarinaAccentBlue),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Text("Test Home", fontSize = 10.sp)
                        }

                        Button(
                            onClick = { DeviceActionController.executeAction(ActionType.MINIMIZE_ALL, context, source = "DIAGNOSTICS") },
                            colors = ButtonDefaults.buttonColors(containerColor = MarinaAccentPurple),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Text("Test Recents", fontSize = 10.sp)
                        }

                        Button(
                            onClick = { DeviceActionController.executeAction(ActionType.SWIPE_UP, context, source = "DIAGNOSTICS") },
                            colors = ButtonDefaults.buttonColors(containerColor = MarinaTertiary),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier.height(32.dp)
                        ) {
                            Text("Test Swipe Up", fontSize = 10.sp)
                        }
                    }
                }
            }
        }

        // STEP 4: Action Audit & History Log
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "ACTION AUDIT LOG [${logs.size}]",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp,
                    color = MarinaSecondary
                )
                if (logs.isNotEmpty()) {
                    IconButton(
                        onClick = { viewModel.clearExecutionLogs() },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Clear logs",
                            tint = MarinaTextMuted,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }

        if (logs.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No action logs recorded yet. Test an action above to verify.",
                        fontSize = 11.sp,
                        color = MarinaTextMuted
                    )
                }
            }
        } else {
            items(logs.take(15), key = { it.id }) { log ->
                val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
                val timeStr = timeFormat.format(Date(log.timestamp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(containerColor = MarinaSurfaceCard),
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(MarinaBorder))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(if (log.isSuccess) MarinaTertiary else MarinaAccentRed)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = log.actionType,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MarinaTextPrimary
                                )
                                Text(
                                    text = timeStr,
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace,
                                    color = MarinaTextMuted
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = log.details,
                                fontSize = 11.sp,
                                color = MarinaTextSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}

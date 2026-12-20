package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
import com.example.voice.VoiceAutomationRoutine
import com.example.voice.VoiceState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VoiceAutomationScreen(
    viewModel: MarinaViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val voiceState by viewModel.voiceState.collectAsStateWithLifecycle()
    val isListening by viewModel.isVoiceListening.collectAsStateWithLifecycle()
    val isHandsFree by viewModel.isHandsFreeMode.collectAsStateWithLifecycle()
    val spokenText by viewModel.voiceSpokenText.collectAsStateWithLifecycle()
    val partialText by viewModel.voicePartialText.collectAsStateWithLifecycle()
    val rmsDb by viewModel.voiceRmsDb.collectAsStateWithLifecycle()
    val statusMessage by viewModel.voiceStatusMessage.collectAsStateWithLifecycle()
    val lastRoutine by viewModel.lastMatchedRoutine.collectAsStateWithLifecycle()
    val routines = viewModel.builtInRoutines

    var selectedCategory by remember { mutableStateOf("All") }
    var customSimulatorInput by remember { mutableStateOf("") }
    var hasAudioPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasAudioPermission = granted
        if (granted) {
            viewModel.startVoiceListening(context)
        } else {
            Toast.makeText(context, "Microphone permission is required for voice recognition", Toast.LENGTH_SHORT).show()
        }
    }

    val categories = listOf("All", "Navigation", "Gestures", "AI Automation", "Overlay", "Routines", "Sandbox")
    val filteredRoutines = if (selectedCategory == "All") {
        routines
    } else {
        routines.filter { it.category.equals(selectedCategory, ignoreCase = true) }
    }

    // Audio pulse animation
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MarinaSurface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Hands-Free Listening & Audio Waveform Hero Deck
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MarinaSurfaceCard),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = Brush.linearGradient(
                        colors = if (isListening) listOf(MarinaSecondary, MarinaPrimary) else listOf(MarinaBorder, MarinaBorder)
                    )
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Top Status Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "HANDS-FREE AUTOMATION",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MarinaSecondary,
                                letterSpacing = 1.sp
                            )
                            Text(
                                text = "Speech-to-Text Controller",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MarinaTextPrimary
                            )
                        }

                        // Hands-Free Auto-Listen Toggle
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (isHandsFree) "Auto-Listen ON" else "Auto-Listen OFF",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isHandsFree) MarinaTertiary else MarinaTextMuted
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Switch(
                                checked = isHandsFree,
                                onCheckedChange = {
                                    if (!hasAudioPermission) {
                                        permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                    } else {
                                        viewModel.toggleHandsFreeVoiceMode(context)
                                    }
                                },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = MarinaTertiary,
                                    uncheckedThumbColor = MarinaTextMuted,
                                    uncheckedTrackColor = MarinaSurfaceVariant
                                ),
                                modifier = Modifier.testTag("hands_free_switch")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Large Microphone Indicator & Waveform Circle
                    Box(
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape)
                            .background(
                                if (isListening) MarinaSecondary.copy(alpha = pulseAlpha * 0.25f)
                                else MarinaSurfaceVariant
                            )
                            .border(
                                width = if (isListening) 3.dp else 1.dp,
                                color = if (isListening) MarinaSecondary else MarinaBorder,
                                shape = CircleShape
                            )
                            .clickable {
                                if (isListening) {
                                    viewModel.stopVoiceListening()
                                } else {
                                    if (!hasAudioPermission) {
                                        permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                    } else {
                                        viewModel.startVoiceListening(context)
                                    }
                                }
                            }
                            .testTag("voice_mic_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isListening) Icons.Default.Mic else Icons.Default.MicOff,
                            contentDescription = "Microphone",
                            tint = if (isListening) MarinaSecondary else MarinaTextMuted,
                            modifier = Modifier.size(44.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Animated Waveform RMS dB Meter
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(0.85f)
                            .height(28.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val barCount = 18
                        val normLevel = (rmsDb / 100f).coerceIn(0.08f, 1f)
                        repeat(barCount) { index ->
                            val heightFraction = if (isListening) {
                                val offset = Math.sin((index + 1) * 0.5).toFloat().coerceIn(0.2f, 1f)
                                (normLevel * offset).coerceIn(0.15f, 1f)
                            } else {
                                0.12f
                            }
                            Box(
                                modifier = Modifier
                                    .width(6.dp)
                                    .height((28 * heightFraction).dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(
                                        if (isListening) {
                                            if (index % 2 == 0) MarinaSecondary else MarinaPrimary
                                        } else {
                                            MarinaBorder
                                        }
                                    )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Status Text Badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                when (voiceState) {
                                    VoiceState.LISTENING -> MarinaSecondary.copy(alpha = 0.2f)
                                    VoiceState.PROCESSING -> MarinaAccentAmber.copy(alpha = 0.2f)
                                    VoiceState.EXECUTED -> MarinaTertiary.copy(alpha = 0.2f)
                                    VoiceState.ERROR -> MarinaAccentRed.copy(alpha = 0.2f)
                                    VoiceState.IDLE -> MarinaSurfaceVariant
                                }
                            )
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = when (voiceState) {
                                VoiceState.LISTENING -> "● LISTENING..."
                                VoiceState.PROCESSING -> "⚙ PROCESSING AUDIO..."
                                VoiceState.EXECUTED -> "✔ ROUTINE DISPATCHED"
                                VoiceState.ERROR -> "⚠ ERROR / TIMEOUT"
                                VoiceState.IDLE -> "STANDBY (TAP MIC)"
                            },
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = when (voiceState) {
                                VoiceState.LISTENING -> MarinaSecondary
                                VoiceState.PROCESSING -> MarinaAccentAmber
                                VoiceState.EXECUTED -> MarinaTertiary
                                VoiceState.ERROR -> MarinaAccentRed
                                VoiceState.IDLE -> MarinaTextMuted
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = statusMessage,
                        fontSize = 11.sp,
                        color = MarinaTextSecondary,
                        lineHeight = 16.sp
                    )
                }
            }
        }

        // Live Transcription & Routine Match Feedback
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = TerminalBackground),
                border = CardDefaults.outlinedCardBorder().copy(brush = Brush.linearGradient(listOf(MarinaBorder, MarinaBorder)))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "LIVE SPEECH TRANSCRIPTION",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = TerminalTextCyan,
                            letterSpacing = 1.sp
                        )
                        Icon(
                            imageVector = Icons.Default.Hearing,
                            contentDescription = "Transcription",
                            tint = TerminalTextCyan,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    val displayText = if (partialText.isNotBlank()) partialText else if (spokenText.isNotBlank()) spokenText else "Awaiting voice command... Say \"Go Home\" or \"Run AI Step\""

                    Text(
                        text = "\"$displayText\"",
                        fontSize = 13.sp,
                        fontFamily = FontFamily.Monospace,
                        color = if (partialText.isNotBlank() || spokenText.isNotBlank()) TerminalTextGreen else MarinaTextMuted,
                        fontWeight = FontWeight.Medium
                    )

                    if (lastRoutine != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(MarinaTertiary.copy(alpha = 0.15f))
                                .border(1.dp, MarinaTertiary.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                .padding(10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.CheckCircle, contentDescription = "Executed", tint = MarinaTertiary, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "Matched Routine: ${lastRoutine?.title}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MarinaTertiary
                                    )
                                    Text(
                                        text = "Target: ${lastRoutine?.actionType?.name ?: lastRoutine?.routineActionKey}",
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily.Monospace,
                                        color = MarinaTextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Quick Voice Simulator & Preset Chips (Crucial for testability!)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MarinaSurfaceCard),
                border = CardDefaults.outlinedCardBorder().copy(brush = Brush.linearGradient(listOf(MarinaBorder, MarinaBorder)))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "VOICE TRIGGER SIMULATOR (1-TAP TEST)",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = MarinaSecondary,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Tap any preset trigger below to simulate hands-free voice execution immediately:",
                        fontSize = 11.sp,
                        color = MarinaTextSecondary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val quickChips = listOf(
                            "Go Home" to MarinaAccentBlue,
                            "Go Back" to MarinaPrimary,
                            "Minimize All" to MarinaAccentPurple,
                            "Swipe Up" to MarinaTertiary,
                            "Swipe Down" to MarinaTertiary,
                            "Tap Center" to MarinaAccentAmber,
                            "Run AI Step" to MarinaSecondary,
                            "Scan Nodes" to MarinaAccentBlue,
                            "Launch Overlay" to MarinaAccentPurple,
                            "Run GitHub Routine" to MarinaPrimary,
                            "Run Sandbox Script" to MarinaTertiary
                        )

                        quickChips.forEach { (phrase, color) ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(color.copy(alpha = 0.15f))
                                    .border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                                    .clickable {
                                        viewModel.executeVoiceCommand(phrase, context)
                                    }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = Icons.Default.RecordVoiceOver, contentDescription = phrase, tint = color, modifier = Modifier.size(13.dp))
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(text = "\"$phrase\"", fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = color)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Custom Speech String Input Field
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = customSimulatorInput,
                            onValueChange = { customSimulatorInput = it },
                            placeholder = { Text("Type any custom voice command...", fontSize = 11.sp, color = MarinaTextMuted) },
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("voice_simulator_input"),
                            shape = RoundedCornerShape(8.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MarinaSecondary,
                                unfocusedBorderColor = MarinaBorder,
                                focusedTextColor = MarinaTextPrimary,
                                unfocusedTextColor = MarinaTextPrimary,
                                focusedContainerColor = MarinaSurfaceVariant,
                                unfocusedContainerColor = MarinaSurfaceVariant
                            ),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                            keyboardActions = KeyboardActions(
                                onSend = {
                                    if (customSimulatorInput.isNotBlank()) {
                                        viewModel.executeVoiceCommand(customSimulatorInput, context)
                                        customSimulatorInput = ""
                                    }
                                }
                            )
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Button(
                            onClick = {
                                if (customSimulatorInput.isNotBlank()) {
                                    viewModel.executeVoiceCommand(customSimulatorInput, context)
                                    customSimulatorInput = ""
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MarinaSecondary),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.height(48.dp)
                        ) {
                            Icon(imageVector = Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = Color.Black, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }
        }

        // Category Filter Chips
        item {
            Text(
                text = "AUTOMATION ROUTINES DIRECTORY [${filteredRoutines.size}]",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MarinaSecondary,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { cat ->
                    val isSelected = selectedCategory == cat
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (isSelected) MarinaSecondary else MarinaSurfaceVariant)
                            .border(1.dp, if (isSelected) MarinaSecondary else MarinaBorder, RoundedCornerShape(14.dp))
                            .clickable { selectedCategory = cat }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = cat,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = if (isSelected) Color.Black else MarinaTextSecondary
                        )
                    }
                }
            }
        }

        // Routines Cards List
        items(filteredRoutines, key = { it.id }) { routine ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MarinaSurfaceCard),
                border = CardDefaults.outlinedCardBorder().copy(brush = Brush.linearGradient(listOf(MarinaBorder, MarinaBorder)))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(MarinaPrimary.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Speed,
                                    contentDescription = routine.title,
                                    tint = MarinaSecondary,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = routine.title,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MarinaTextPrimary
                                )
                                Text(
                                    text = routine.category,
                                    fontSize = 10.sp,
                                    color = MarinaSecondary
                                )
                            }
                        }

                        Button(
                            onClick = { viewModel.executeRoutineDirectly(routine, context) },
                            colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceVariant),
                            shape = RoundedCornerShape(6.dp),
                            modifier = Modifier
                                .height(30.dp)
                                .border(1.dp, MarinaBorder, RoundedCornerShape(6.dp))
                        ) {
                            Icon(imageVector = Icons.Default.PlayArrow, contentDescription = "Run", tint = MarinaTertiary, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Run Routine", fontSize = 10.sp, color = MarinaTextPrimary)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = routine.description,
                        fontSize = 11.sp,
                        color = MarinaTextSecondary,
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Trigger Phrases Badges
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        routine.triggerPhrases.forEach { phrase ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(TerminalBackground)
                                    .border(1.dp, MarinaBorder.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "\"$phrase\"",
                                    fontSize = 9.sp,
                                    fontFamily = FontFamily.Monospace,
                                    color = TerminalTextCyan
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

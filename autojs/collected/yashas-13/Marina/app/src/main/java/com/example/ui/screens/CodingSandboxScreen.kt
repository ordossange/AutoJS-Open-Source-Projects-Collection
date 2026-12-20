package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.MarinaViewModel
import com.example.ui.theme.MarinaAccentAmber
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

@Composable
fun CodingSandboxScreen(
    viewModel: MarinaViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val codeFiles by viewModel.codeFiles.collectAsStateWithLifecycle()
    val selectedFile by viewModel.selectedCodeFile.collectAsStateWithLifecycle()
    val isSandboxRunning by viewModel.isSandboxRunning.collectAsStateWithLifecycle()
    val consoleOutput by viewModel.sandboxConsoleOutput.collectAsStateWithLifecycle()
    val isAiGenerating by viewModel.isAiGenerating.collectAsStateWithLifecycle()

    var codeContent by remember { mutableStateOf("") }
    var showAiPromptDialog by remember { mutableStateOf(false) }
    var showNewFileDialog by remember { mutableStateOf(false) }

    LaunchedEffect(selectedFile) {
        selectedFile?.let {
            codeContent = it.content
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MarinaSurface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header & File Browser Tabs
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Automated Code Studio",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MarinaTextPrimary
                    )
                    Text(
                        text = "Isolated Sandbox Execution & Script Engine",
                        fontSize = 11.sp,
                        color = MarinaTextMuted
                    )
                }

                Button(
                    onClick = { showNewFileDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceCard),
                    modifier = Modifier.border(1.dp, MarinaBorder, RoundedCornerShape(8.dp))
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "New File",
                        tint = MarinaSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("New File", fontSize = 12.sp, color = MarinaTextPrimary)
                }
            }
        }

        // File Selector Tabs
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(codeFiles) { file ->
                    val isSelected = file.id == selectedFile?.id
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) MarinaPrimary.copy(alpha = 0.25f) else MarinaSurfaceCard)
                            .border(
                                width = 1.dp,
                                color = if (isSelected) MarinaPrimary else MarinaBorder,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clickable {
                                viewModel.selectCodeFile(file)
                            }
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Code,
                                contentDescription = "File",
                                tint = if (isSelected) MarinaSecondary else MarinaTextMuted,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = file.fileName,
                                fontSize = 12.sp,
                                fontFamily = FontFamily.Monospace,
                                color = if (isSelected) MarinaTextPrimary else MarinaTextSecondary
                            )
                        }
                    }
                }
            }
        }

        // Action Toolbar: AI Code Gen, Save, Run Sandbox
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // AI Code Assistant Button
                Button(
                    onClick = { showAiPromptDialog = true },
                    enabled = !isAiGenerating,
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("ai_code_assistant_button")
                ) {
                    if (isAiGenerating) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(14.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "AI Assistant",
                            tint = Color.White,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isAiGenerating) "Coding..." else "Marina AI Coder",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Save button
                Button(
                    onClick = {
                        selectedFile?.let {
                            viewModel.saveCodeFileContent(it.id, codeContent)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceCard),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.border(1.dp, MarinaBorder, RoundedCornerShape(8.dp))
                ) {
                    Icon(
                        imageVector = Icons.Default.Save,
                        contentDescription = "Save",
                        tint = MarinaTertiary,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Save", fontSize = 11.sp, color = MarinaTextPrimary)
                }

                // Run in Sandbox button
                Button(
                    onClick = { viewModel.runSandboxCode(context) },
                    enabled = !isSandboxRunning,
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaTertiary),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.testTag("run_sandbox_code_button")
                ) {
                    if (isSandboxRunning) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(14.dp),
                            color = Color.Black,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.PlayArrow,
                            contentDescription = "Run",
                            tint = Color.Black,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isSandboxRunning) "Running..." else "Run Sandbox ▶",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.Black
                    )
                }
            }
        }

        // Code Editor Text Area
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(TerminalBackground)
                    .border(1.dp, MarinaBorder, RoundedCornerShape(10.dp))
            ) {
                OutlinedTextField(
                    value = codeContent,
                    onValueChange = { codeContent = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 220.dp, max = 340.dp)
                        .testTag("code_editor_field"),
                    textStyle = TextStyle(
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        color = MarinaTextPrimary,
                        lineHeight = 18.sp
                    ),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent,
                        focusedContainerColor = TerminalBackground,
                        unfocusedContainerColor = TerminalBackground
                    )
                )
            }
        }

        // Live Sandbox Terminal Output Console
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(TerminalBackground)
                    .border(1.dp, MarinaBorder, RoundedCornerShape(10.dp))
                    .padding(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Terminal,
                            contentDescription = "Terminal",
                            tint = TerminalTextCyan,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Sandbox Console (stdout / stderr)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = TerminalTextCyan
                        )
                    }

                    if (isSandboxRunning) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(12.dp),
                                color = TerminalTextGreen,
                                strokeWidth = 1.5.dp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "LIVE EXEC",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = TerminalTextGreen
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 140.dp, max = 260.dp)
                        .background(Color(0xFF020408))
                        .padding(8.dp)
                ) {
                    val terminalScroll = rememberScrollState()
                    Text(
                        text = if (consoleOutput.isBlank()) {
                            "// Sandbox ready. Click 'Run Sandbox ▶' to test scripts with live action dispatch..."
                        } else {
                            consoleOutput
                        },
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace,
                        color = if (consoleOutput.isBlank()) MarinaTextMuted else TerminalTextGreen,
                        lineHeight = 16.sp,
                        modifier = Modifier.verticalScroll(terminalScroll)
                    )
                }
            }
        }
    }

    // AI Coding Prompt Dialog
    if (showAiPromptDialog) {
        var aiInstruction by remember {
            mutableStateOf("Add a loop that scrolls down 3 times, taps coordinate (500, 800), and minimizes all apps.")
        }

        AlertDialog(
            onDismissRequest = { showAiPromptDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = "AI",
                        tint = MarinaPrimary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Marina AI Coding Agent", color = MarinaTextPrimary)
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Specify automated tasks, gesture macros, or features for Marina AI to implement:",
                        fontSize = 12.sp,
                        color = MarinaTextSecondary
                    )
                    OutlinedTextField(
                        value = aiInstruction,
                        onValueChange = { aiInstruction = it },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                        maxLines = 5
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (aiInstruction.isNotBlank()) {
                            viewModel.generateCodeWithAi(aiInstruction)
                            showAiPromptDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary)
                ) {
                    Text("Synthesize Code")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAiPromptDialog = false }) {
                    Text("Cancel", color = MarinaTextSecondary)
                }
            },
            containerColor = MarinaSurfaceCard
        )
    }

    // New File Dialog
    if (showNewFileDialog) {
        var fileName by remember { mutableStateOf("automation_task.kt") }
        var fileLang by remember { mutableStateOf("kotlin") }

        AlertDialog(
            onDismissRequest = { showNewFileDialog = false },
            title = { Text("Create Sandbox File", color = MarinaTextPrimary) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = fileName,
                        onValueChange = { fileName = it },
                        label = { Text("File Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = fileLang,
                        onValueChange = { fileLang = it },
                        label = { Text("Language (kotlin/python/js)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (fileName.isNotBlank()) {
                            viewModel.createCodeFile(fileName, fileLang)
                            showNewFileDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary)
                ) {
                    Text("Create")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNewFileDialog = false }) {
                    Text("Cancel", color = MarinaTextSecondary)
                }
            },
            containerColor = MarinaSurfaceCard
        )
    }
}

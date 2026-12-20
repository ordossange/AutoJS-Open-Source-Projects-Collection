package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.AssignedAgent
import com.example.data.model.Project
import com.example.data.model.ProjectTask
import com.example.data.model.TaskPriority
import com.example.data.model.TaskStatus
import com.example.ui.MarinaViewModel
import com.example.ui.components.AgentBadge
import com.example.ui.components.PriorityBadge
import com.example.ui.theme.MarinaAccentBlue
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProjectManagementScreen(
    viewModel: MarinaViewModel,
    modifier: Modifier = Modifier
) {
    val projects by viewModel.projects.collectAsStateWithLifecycle()
    val selectedProject by viewModel.selectedProject.collectAsStateWithLifecycle()
    val tasks by viewModel.projectTasks.collectAsStateWithLifecycle()
    val isAiGenerating by viewModel.isAiGenerating.collectAsStateWithLifecycle()

    var showNewProjectDialog by remember { mutableStateOf(false) }
    var showNewTaskDialog by remember { mutableStateOf(false) }
    var selectedStatusTab by remember { mutableStateOf(TaskStatus.BACKLOG) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MarinaSurface)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Active Project Selector Bar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Project Hub & Sprints",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MarinaTextPrimary
                )
                Button(
                    onClick = { showNewProjectDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceCard),
                    modifier = Modifier
                        .border(1.dp, MarinaBorder, RoundedCornerShape(8.dp))
                        .testTag("new_project_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "New Project",
                        tint = MarinaSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("New Project", fontSize = 12.sp, color = MarinaTextPrimary)
                }
            }
        }

        // Horizontal Project Carousel
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(projects) { project ->
                    val isSelected = project.id == selectedProject?.id
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isSelected) MarinaPrimary.copy(alpha = 0.2f) else MarinaSurfaceCard)
                            .border(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) MarinaPrimary else MarinaBorder,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { viewModel.selectProject(project) }
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Folder,
                                contentDescription = "Folder",
                                tint = if (isSelected) MarinaPrimary else MarinaTextMuted,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = project.name,
                                    fontSize = 13.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSelected) MarinaTextPrimary else MarinaTextSecondary
                                )
                                Text(
                                    text = project.category,
                                    fontSize = 10.sp,
                                    color = MarinaTextMuted
                                )
                            }
                        }
                    }
                }
            }
        }

        // Active Sprint Banner & AI Assistant Actions
        selectedProject?.let { project ->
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
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = project.activeSprint,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MarinaSecondary
                                )
                                Text(
                                    text = project.description,
                                    fontSize = 12.sp,
                                    color = MarinaTextSecondary,
                                    maxLines = 2
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Progress bar
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Sprint Health & Automation Progress",
                                fontSize = 11.sp,
                                color = MarinaTextMuted
                            )
                            Text(
                                text = "${project.completionPercent}%",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MarinaTertiary
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { project.completionPercent / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = MarinaTertiary,
                            trackColor = MarinaSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Actions Row: AI Task Generator & Add Task
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { viewModel.generateAiSprintTasks() },
                                enabled = !isAiGenerating,
                                colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("ai_generate_sprint_button")
                            ) {
                                if (isAiGenerating) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(16.dp),
                                        color = Color.White,
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.AutoAwesome,
                                        contentDescription = "AI",
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isAiGenerating) "Generating..." else "Marina AI Plan",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            OutlinedButton(
                                onClick = { showNewTaskDialog = true },
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.testTag("add_task_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Add Task",
                                    tint = MarinaTextPrimary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Add Task", fontSize = 12.sp, color = MarinaTextPrimary)
                            }
                        }
                    }
                }
            }
        }

        // Kanban Status Tabs
        item {
            val statusList = TaskStatus.values()
            ScrollableTabRow(
                selectedTabIndex = statusList.indexOf(selectedStatusTab),
                containerColor = Color.Transparent,
                contentColor = MarinaSecondary,
                edgePadding = 0.dp,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[statusList.indexOf(selectedStatusTab)]),
                        color = MarinaSecondary
                    )
                },
                divider = {}
            ) {
                statusList.forEach { status ->
                    val count = tasks.count { it.status == status }
                    Tab(
                        selected = selectedStatusTab == status,
                        onClick = { selectedStatusTab = status },
                        text = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = status.name.replace("_", " "),
                                    fontSize = 12.sp,
                                    fontWeight = if (selectedStatusTab == status) FontWeight.Bold else FontWeight.Normal,
                                    color = if (selectedStatusTab == status) MarinaTextPrimary else MarinaTextMuted
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Box(
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .background(if (selectedStatusTab == status) MarinaSecondary else MarinaSurfaceVariant)
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = count.toString(),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (selectedStatusTab == status) Color.Black else MarinaTextSecondary
                                    )
                                }
                            }
                        }
                    )
                }
            }
        }

        // Tasks in Selected Column
        val filteredTasks = tasks.filter { it.status == selectedStatusTab }
        if (filteredTasks.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Empty",
                            tint = MarinaTextMuted,
                            modifier = Modifier.size(36.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "No tasks in ${selectedStatusTab.name.replace("_", " ")}",
                            fontSize = 13.sp,
                            color = MarinaTextMuted
                        )
                    }
                }
            }
        } else {
            items(filteredTasks, key = { it.id }) { task ->
                TaskCard(
                    task = task,
                    onAdvanceStatus = {
                        val nextStatus = when (task.status) {
                            TaskStatus.BACKLOG -> TaskStatus.IN_PROGRESS
                            TaskStatus.IN_PROGRESS -> TaskStatus.IN_REVIEW
                            TaskStatus.IN_REVIEW -> TaskStatus.COMPLETED
                            TaskStatus.COMPLETED -> TaskStatus.BACKLOG
                        }
                        viewModel.updateTaskStatus(task.id, nextStatus)
                    }
                )
            }
        }
    }

    // New Project Dialog
    if (showNewProjectDialog) {
        var projName by remember { mutableStateOf("") }
        var projDesc by remember { mutableStateOf("") }
        var projTech by remember { mutableStateOf("Kotlin / Jetpack Compose") }

        AlertDialog(
            onDismissRequest = { showNewProjectDialog = false },
            title = { Text("Create Marina Project", color = MarinaTextPrimary) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = projName,
                        onValueChange = { projName = it },
                        label = { Text("Project Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = projDesc,
                        onValueChange = { projDesc = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = projTech,
                        onValueChange = { projTech = it },
                        label = { Text("Tech Stack") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (projName.isNotBlank()) {
                            viewModel.createProject(projName, projDesc, projTech)
                            showNewProjectDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary)
                ) {
                    Text("Create")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNewProjectDialog = false }) {
                    Text("Cancel", color = MarinaTextSecondary)
                }
            },
            containerColor = MarinaSurfaceCard
        )
    }

    // New Task Dialog
    if (showNewTaskDialog) {
        var taskTitle by remember { mutableStateOf("") }
        var taskDesc by remember { mutableStateOf("") }
        var priority by remember { mutableStateOf(TaskPriority.MEDIUM) }
        var points by remember { mutableStateOf("3") }
        var agent by remember { mutableStateOf(AssignedAgent.MARINA_CODER) }

        AlertDialog(
            onDismissRequest = { showNewTaskDialog = false },
            title = { Text("Add Sprint Task", color = MarinaTextPrimary) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = taskTitle,
                        onValueChange = { taskTitle = it },
                        label = { Text("Task Title") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = taskDesc,
                        onValueChange = { taskDesc = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = points,
                        onValueChange = { points = it },
                        label = { Text("Story Points (1-8)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (taskTitle.isNotBlank()) {
                            viewModel.createTask(
                                title = taskTitle,
                                description = taskDesc,
                                priority = priority,
                                storyPoints = points.toIntOrNull() ?: 3,
                                agent = agent
                            )
                            showNewTaskDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaPrimary)
                ) {
                    Text("Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNewTaskDialog = false }) {
                    Text("Cancel", color = MarinaTextSecondary)
                }
            },
            containerColor = MarinaSurfaceCard
        )
    }
}

@Composable
fun TaskCard(
    task: ProjectTask,
    onAdvanceStatus: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("task_item_card_${task.id}"),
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
                PriorityBadge(priority = task.priority)
                AgentBadge(agent = task.assignedAgent)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = task.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MarinaTextPrimary
            )

            if (task.description.isNotBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = task.description,
                    fontSize = 12.sp,
                    color = MarinaTextSecondary
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Points",
                        tint = MarinaTextMuted,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${task.storyPoints} pts",
                        fontSize = 11.sp,
                        color = MarinaTextMuted
                    )
                }

                // Advance status button
                Button(
                    onClick = onAdvanceStatus,
                    colors = ButtonDefaults.buttonColors(containerColor = MarinaSurfaceVariant),
                    shape = RoundedCornerShape(6.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                    modifier = Modifier.height(30.dp)
                ) {
                    Text(
                        text = when (task.status) {
                            TaskStatus.BACKLOG -> "Start ▶"
                            TaskStatus.IN_PROGRESS -> "To Review ▶"
                            TaskStatus.IN_REVIEW -> "Complete ✔"
                            TaskStatus.COMPLETED -> "Restart ↺"
                        },
                        fontSize = 11.sp,
                        color = MarinaSecondary
                    )
                }
            }
        }
    }
}

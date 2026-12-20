package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

enum class TaskStatus {
    BACKLOG,
    IN_PROGRESS,
    IN_REVIEW,
    COMPLETED
}

enum class TaskPriority {
    LOW,
    MEDIUM,
    HIGH,
    CRITICAL
}

enum class AssignedAgent {
    MARINA_CODER,
    DEVICE_QA_BOT,
    SYSTEM_AUTOMATOR,
    HUMAN_ENGINEER
}

enum class ActionType {
    TAP,
    SWIPE_UP,
    SWIPE_DOWN,
    SWIPE_LEFT,
    SWIPE_RIGHT,
    GO_BACK,
    GO_HOME,
    MINIMIZE_ALL,
    NOTIFICATIONS,
    TAKE_SCREENSHOT,
    DELAY,
    CUSTOM_COORDS
}

@Entity(tableName = "projects")
data class Project(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String,
    val category: String = "Mobile Automation",
    val techStack: String = "Kotlin / Compose / Android OS",
    val createdAt: Long = System.currentTimeMillis(),
    val completionPercent: Int = 0,
    val activeSprint: String = "Sprint 1 - Device Automation Engine"
)

@Entity(tableName = "project_tasks")
data class ProjectTask(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val projectId: String,
    val title: String,
    val description: String,
    val status: TaskStatus = TaskStatus.BACKLOG,
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val assignedAgent: AssignedAgent = AssignedAgent.MARINA_CODER,
    val storyPoints: Int = 3,
    val tags: String = "accessibility,automation",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "code_files")
data class CodeFile(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val projectId: String,
    val fileName: String,
    val language: String = "kotlin",
    val content: String,
    val lastModified: Long = System.currentTimeMillis()
)

@Entity(tableName = "action_workflows")
data class ActionWorkflow(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val projectId: String,
    val title: String,
    val description: String,
    val stepsJson: String, // JSON serialized List of DeviceActionStep
    val runCount: Int = 0,
    val lastRunTime: Long = 0L,
    val isFavorite: Boolean = false
)

data class DeviceActionStep(
    val id: String = UUID.randomUUID().toString(),
    val actionType: ActionType,
    val label: String,
    val x: Float = 500f,
    val y: Float = 800f,
    val endX: Float = 500f,
    val endY: Float = 300f,
    val durationMs: Long = 300L,
    val delayMs: Long = 500L
)

@Entity(tableName = "execution_logs")
data class ExecutionLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val actionType: String,
    val details: String,
    val isSuccess: Boolean,
    val source: String // "LIVE_DEVICE", "SANDBOX", "OVERLAY_HUD", "AI_AGENT"
)

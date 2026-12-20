package com.example.data.local

import com.example.data.model.ActionType
import com.example.data.model.ActionWorkflow
import com.example.data.model.AssignedAgent
import com.example.data.model.CodeFile
import com.example.data.model.DeviceActionStep
import com.example.data.model.ExecutionLog
import com.example.data.model.Project
import com.example.data.model.ProjectTask
import com.example.data.model.TaskPriority
import com.example.data.model.TaskStatus
import kotlinx.coroutines.flow.Flow
import org.json.JSONArray
import org.json.JSONObject

class MarinaRepository(private val dao: ProjectDao) {

    val allProjects: Flow<List<Project>> = dao.getAllProjects()
    val allWorkflows: Flow<List<ActionWorkflow>> = dao.getAllWorkflows()
    val recentLogs: Flow<List<ExecutionLog>> = dao.getRecentLogs()

    fun getTasksForProject(projectId: String): Flow<List<ProjectTask>> =
        dao.getTasksForProject(projectId)

    fun getCodeFilesForProject(projectId: String): Flow<List<CodeFile>> =
        dao.getCodeFilesForProject(projectId)

    suspend fun insertProject(project: Project) = dao.insertProject(project)
    suspend fun updateProject(project: Project) = dao.updateProject(project)
    suspend fun deleteProject(project: Project) = dao.deleteProject(project)

    suspend fun insertTask(task: ProjectTask) = dao.insertTask(task)
    suspend fun updateTask(task: ProjectTask) = dao.updateTask(task)
    suspend fun updateTaskStatus(taskId: String, newStatus: TaskStatus) =
        dao.updateTaskStatus(taskId, newStatus)
    suspend fun deleteTask(task: ProjectTask) = dao.deleteTask(task)

    suspend fun insertCodeFile(file: CodeFile) = dao.insertCodeFile(file)
    suspend fun updateCodeFile(file: CodeFile) = dao.updateCodeFile(file)
    suspend fun deleteCodeFile(file: CodeFile) = dao.deleteCodeFile(file)

    suspend fun insertWorkflow(workflow: ActionWorkflow) = dao.insertWorkflow(workflow)
    suspend fun updateWorkflow(workflow: ActionWorkflow) = dao.updateWorkflow(workflow)
    suspend fun deleteWorkflow(workflow: ActionWorkflow) = dao.deleteWorkflow(workflow)

    suspend fun insertLog(log: ExecutionLog) = dao.insertLog(log)
    suspend fun clearLogs() = dao.clearLogs()

    suspend fun seedInitialDataIfEmpty() {
        val sampleProjectId = "proj-marina-core"
        val proj = Project(
            id = sampleProjectId,
            name = "Marina OS Mobile Automation",
            description = "All-in-one AI platform orchestrating device accessibility, gesture automation sandbox, and automated live coding.",
            category = "Mobile AI & Automation",
            techStack = "Kotlin / Compose / Accessibility API",
            completionPercent = 78,
            activeSprint = "Sprint 3 - Live Overlay & Action Dispatch"
        )
        dao.insertProject(proj)

        val sampleTasks = listOf(
            ProjectTask(
                projectId = sampleProjectId,
                title = "Implement Accessibility Gesture Dispatcher",
                description = "Hook GestureDescription with Path to simulate swipe, tap, and pinch gestures without root.",
                status = TaskStatus.COMPLETED,
                priority = TaskPriority.CRITICAL,
                assignedAgent = AssignedAgent.MARINA_CODER,
                storyPoints = 5,
                tags = "accessibility,gestures"
            ),
            ProjectTask(
                projectId = sampleProjectId,
                title = "Floating Draggable Overlay HUD",
                description = "Build WindowManager overlay widget with quick actions: Go Back, Go Home, Minimize All.",
                status = TaskStatus.IN_PROGRESS,
                priority = TaskPriority.HIGH,
                assignedAgent = AssignedAgent.SYSTEM_AUTOMATOR,
                storyPoints = 8,
                tags = "overlay,hud"
            ),
            ProjectTask(
                projectId = sampleProjectId,
                title = "Automated Coding Sandbox Runner",
                description = "Simulated execution environment for Kotlin/Python scripts with real-time logs and output inspection.",
                status = TaskStatus.IN_REVIEW,
                priority = TaskPriority.MEDIUM,
                assignedAgent = AssignedAgent.DEVICE_QA_BOT,
                storyPoints = 3,
                tags = "sandbox,ide"
            ),
            ProjectTask(
                projectId = sampleProjectId,
                title = "AI Macro Recipe Synthesis",
                description = "Translate natural language instructions into coordinated device action sequence pipelines.",
                status = TaskStatus.BACKLOG,
                priority = TaskPriority.HIGH,
                assignedAgent = AssignedAgent.MARINA_CODER,
                storyPoints = 5,
                tags = "ai,planner"
            )
        )
        dao.insertTasks(sampleTasks)

        val sampleFiles = listOf(
            CodeFile(
                id = "file-automation-script",
                projectId = sampleProjectId,
                fileName = "device_automation_flow.kt",
                language = "kotlin",
                content = """// Marina AI Automated Device Action Script
package com.marina.automation

import com.example.service.DeviceActionController
import com.example.data.model.ActionType
import kotlinx.coroutines.delay

suspend fun runAutomatedMobileFlow(controller: DeviceActionController) {
    println("▶ Initiating Marina AI Sandbox Automation Flow...")
    
    // Step 1: Open Target App Area
    println("Step 1: Dispatching Tap on Screen Center (x: 540, y: 960)")
    controller.executeAction(ActionType.TAP, x = 540f, y = 960f)
    delay(600)
    
    // Step 2: Continuous Feed Scrolling (Swipe Up)
    println("Step 2: Performing Smooth Swipe Up Gesture")
    controller.executeAction(ActionType.SWIPE_UP)
    delay(800)
    
    // Step 3: Swipe Left to inspect details
    println("Step 3: Swipe Left to Next Tab")
    controller.executeAction(ActionType.SWIPE_LEFT)
    delay(600)
    
    // Step 4: System Navigation (Go Back)
    println("Step 4: Executing Global Action: GO BACK")
    controller.executeAction(ActionType.GO_BACK)
    delay(500)
    
    // Step 5: Minimize All / Recents
    println("Step 5: Executing Global Action: MINIMIZE ALL")
    controller.executeAction(ActionType.MINIMIZE_ALL)
    delay(500)
    
    // Step 6: Return to Home
    println("Step 6: Executing Global Action: GO HOME")
    controller.executeAction(ActionType.GO_HOME)
    
    println("✔ Marina AI Automation Pipeline Completed Successfully!")
}
""".trimIndent()
            ),
            CodeFile(
                id = "file-python-test",
                projectId = sampleProjectId,
                fileName = "test_device_sandbox.py",
                language = "python",
                content = """# Marina AI Python Device QA Test Suite
import time

class MarinaDeviceTestRunner:
    def __init__(self, device_id="live-android-01"):
        self.device_id = device_id
        self.actions_dispatched = 0

    def test_navigation_flow(self):
        print(f"Connecting to sandbox device: {self.device_id}")
        self.dispatch_action("SWIPE_UP", duration_ms=250)
        self.dispatch_action("TAP", coords=(480, 800))
        self.dispatch_action("GO_BACK")
        self.dispatch_action("MINIMIZE_ALL")
        self.dispatch_action("GO_HOME")
        print(f"Total actions verified: {self.actions_dispatched}")
        return True

    def dispatch_action(self, action_type, **kwargs):
        print(f"[Marina OS] Dispatched: {action_type} -> params: {kwargs}")
        self.actions_dispatched += 1
        time.sleep(0.3)

if __name__ == "__main__":
    runner = MarinaDeviceTestRunner()
    success = runner.test_navigation_flow()
    print("SANDBOX TEST STATUS: PASSED 100%")
""".trimIndent()
            )
        )
        sampleFiles.forEach { dao.insertCodeFile(it) }

        // Initial Workflows
        val defaultWorkflowSteps = listOf(
            DeviceActionStep(actionType = ActionType.SWIPE_UP, label = "Swipe Up Feed", delayMs = 600),
            DeviceActionStep(actionType = ActionType.SWIPE_DOWN, label = "Refresh Down", delayMs = 600),
            DeviceActionStep(actionType = ActionType.TAP, label = "Center Tap", x = 500f, y = 900f, delayMs = 500),
            DeviceActionStep(actionType = ActionType.GO_BACK, label = "Go Back", delayMs = 400),
            DeviceActionStep(actionType = ActionType.MINIMIZE_ALL, label = "Minimize All / Recents", delayMs = 500),
            DeviceActionStep(actionType = ActionType.GO_HOME, label = "Go Home", delayMs = 300)
        )

        val stepsJson = serializeSteps(defaultWorkflowSteps)
        val workflow = ActionWorkflow(
            id = "wf-quick-test",
            projectId = sampleProjectId,
            title = "Full Device Stress & Navigation Loop",
            description = "Automates Swipe, Tap, Back, Minimize All, and Return Home seamlessly.",
            stepsJson = stepsJson,
            runCount = 14,
            lastRunTime = System.currentTimeMillis() - 3600000,
            isFavorite = true
        )
        dao.insertWorkflow(workflow)

        val sampleLog = ExecutionLog(
            actionType = "INITIALIZE",
            details = "Marina AI Platform Engine Initialized. Accessibility & Overlay Services Ready.",
            isSuccess = true,
            source = "LIVE_DEVICE"
        )
        dao.insertLog(sampleLog)
    }

    companion object {
        fun serializeSteps(steps: List<DeviceActionStep>): String {
            val array = JSONArray()
            steps.forEach { step ->
                val obj = JSONObject().apply {
                    put("id", step.id)
                    put("actionType", step.actionType.name)
                    put("label", step.label)
                    put("x", step.x.toDouble())
                    put("y", step.y.toDouble())
                    put("endX", step.endX.toDouble())
                    put("endY", step.endY.toDouble())
                    put("durationMs", step.durationMs)
                    put("delayMs", step.delayMs)
                }
                array.put(obj)
            }
            return array.toString()
        }

        fun deserializeSteps(json: String): List<DeviceActionStep> {
            val list = mutableListOf<DeviceActionStep>()
            try {
                val array = JSONArray(json)
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    list.add(
                        DeviceActionStep(
                            id = obj.optString("id"),
                            actionType = ActionType.valueOf(obj.getString("actionType")),
                            label = obj.getString("label"),
                            x = obj.optDouble("x", 500.0).toFloat(),
                            y = obj.optDouble("y", 800.0).toFloat(),
                            endX = obj.optDouble("endX", 500.0).toFloat(),
                            endY = obj.optDouble("endY", 300.0).toFloat(),
                            durationMs = obj.optLong("durationMs", 300L),
                            delayMs = obj.optLong("delayMs", 500L)
                        )
                    )
                }
            } catch (_: Exception) {}
            return list
        }
    }
}

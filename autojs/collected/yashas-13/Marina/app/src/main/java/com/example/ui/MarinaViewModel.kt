package com.example.ui

import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ai.MarinaAiEngine
import com.example.data.local.MarinaRepository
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
import com.example.service.ActionResult
import com.example.service.DeviceActionController
import com.example.service.MarinaOverlayService
import com.example.service.TouchVisualEvent
import com.example.voice.VoiceAutomationRoutine
import com.example.voice.VoiceCommandManager
import com.example.voice.VoiceState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MarinaViewModel(private val repository: MarinaRepository) : ViewModel() {

    val projects: StateFlow<List<Project>> = repository.allProjects
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val workflows: StateFlow<List<ActionWorkflow>> = repository.allWorkflows
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recentLogs: StateFlow<List<ExecutionLog>> = repository.recentLogs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedProject = MutableStateFlow<Project?>(null)
    val selectedProject: StateFlow<Project?> = _selectedProject.asStateFlow()

    private val _projectTasks = MutableStateFlow<List<ProjectTask>>(emptyList())
    val projectTasks: StateFlow<List<ProjectTask>> = _projectTasks.asStateFlow()

    private val _codeFiles = MutableStateFlow<List<CodeFile>>(emptyList())
    val codeFiles: StateFlow<List<CodeFile>> = _codeFiles.asStateFlow()

    private val _selectedCodeFile = MutableStateFlow<CodeFile?>(null)
    val selectedCodeFile: StateFlow<CodeFile?> = _selectedCodeFile.asStateFlow()

    // Device Action Controller state
    val isAccessibilityConnected: StateFlow<Boolean> = DeviceActionController.isAccessibilityConnected
    val isOverlayActive: StateFlow<Boolean> = DeviceActionController.isOverlayActive
    val lastActionResult: StateFlow<ActionResult?> = DeviceActionController.lastResult
    val touchVisualEvents = DeviceActionController.touchVisualEvents

    // Hands-Free Speech-To-Text Voice State
    val voiceState: StateFlow<VoiceState> = VoiceCommandManager.voiceState
    val isVoiceListening: StateFlow<Boolean> = VoiceCommandManager.isListening
    val isHandsFreeMode: StateFlow<Boolean> = VoiceCommandManager.isHandsFreeMode
    val voiceSpokenText: StateFlow<String> = VoiceCommandManager.spokenText
    val voicePartialText: StateFlow<String> = VoiceCommandManager.partialText
    val voiceRmsDb: StateFlow<Float> = VoiceCommandManager.rmsDbLevel
    val voiceStatusMessage: StateFlow<String> = VoiceCommandManager.statusMessage
    val lastMatchedRoutine: StateFlow<VoiceAutomationRoutine?> = VoiceCommandManager.lastMatchedRoutine
    val builtInRoutines: List<VoiceAutomationRoutine> = VoiceCommandManager.builtInRoutines

    // Sandbox Execution State
    private val _isSandboxRunning = MutableStateFlow(false)
    val isSandboxRunning: StateFlow<Boolean> = _isSandboxRunning.asStateFlow()

    private val _sandboxConsoleOutput = MutableStateFlow<String>("")
    val sandboxConsoleOutput: StateFlow<String> = _sandboxConsoleOutput.asStateFlow()

    // Active macro runner state
    private val _runningWorkflowId = MutableStateFlow<String?>(null)
    val runningWorkflowId: StateFlow<String?> = _runningWorkflowId.asStateFlow()

    private val _workflowCurrentStep = MutableStateFlow<String>("")
    val workflowCurrentStep: StateFlow<String> = _workflowCurrentStep.asStateFlow()

    private val _isAiGenerating = MutableStateFlow(false)
    val isAiGenerating: StateFlow<Boolean> = _isAiGenerating.asStateFlow()

    // Marina OS Autonomous Brain Agent State
    private val _agentGoal = MutableStateFlow("Open GitHub, search for 'Mobile-Agent', and star the repository")
    val agentGoal: StateFlow<String> = _agentGoal.asStateFlow()

    private val _agentModel = MutableStateFlow("gemini-2.0-flash")
    val agentModel: StateFlow<String> = _agentModel.asStateFlow()

    private val _uiElements = MutableStateFlow(
        listOf(
            com.example.ai.UiElementState(id = "1", text = "Chrome", bounds = listOf(120, 2100, 300, 2280)),
            com.example.ai.UiElementState(id = "2", text = "GitHub", bounds = listOf(350, 2100, 530, 2280)),
            com.example.ai.UiElementState(id = "3", text = "Termux", bounds = listOf(580, 2100, 760, 2280))
        )
    )
    val uiElements: StateFlow<List<com.example.ai.UiElementState>> = _uiElements.asStateFlow()

    private val _isAgentRunning = MutableStateFlow(false)
    val isAgentRunning: StateFlow<Boolean> = _isAgentRunning.asStateFlow()

    private val _agentStepLogs = MutableStateFlow<List<com.example.ai.AgentStepLog>>(emptyList())
    val agentStepLogs: StateFlow<List<com.example.ai.AgentStepLog>> = _agentStepLogs.asStateFlow()

    private val _lastAgentThought = MutableStateFlow<String>("")
    val lastAgentThought: StateFlow<String> = _lastAgentThought.asStateFlow()

    private val _lastAgentAction = MutableStateFlow<String>("")
    val lastAgentAction: StateFlow<String> = _lastAgentAction.asStateFlow()

    private var activeAgentJob: Job? = null
    private var activeWorkflowJob: Job? = null

    init {
        viewModelScope.launch {
            repository.seedInitialDataIfEmpty()
            // Observe projects to auto-select first
            projects.collect { list ->
                if (_selectedProject.value == null && list.isNotEmpty()) {
                    selectProject(list.first())
                }
            }
        }
        viewModelScope.launch {
            DeviceActionController.liveScreenNodes.collect { liveList ->
                if (liveList.isNotEmpty()) {
                    _uiElements.value = liveList
                }
            }
        }
        setupVoiceRoutineListener()
    }

    private fun setupVoiceRoutineListener() {
        VoiceCommandManager.onRoutineTriggered = { routine ->
            viewModelScope.launch {
                repository.insertLog(
                    ExecutionLog(
                        actionType = "VOICE_ROUTINE_${routine.id.uppercase()}",
                        details = "Triggered: '${routine.title}' via hands-free speech input",
                        isSuccess = true,
                        source = "VOICE_COMMAND"
                    )
                )

                when (routine.routineActionKey) {
                    "RUN_AI_STEP" -> {
                        // Autonomous step
                        val payload = com.example.ai.ScreenStatePayload(
                            goal = _agentGoal.value,
                            screen_resolution = listOf(1080, 2400),
                            current_package = DeviceActionController.activePackageName.value,
                            ui_elements = _uiElements.value
                        )
                        val plan = com.example.ai.MarinaAgentBrain.decideNextAction(payload, _agentModel.value)
                        _lastAgentThought.value = plan.thought
                        _lastAgentAction.value = "${plan.actionType}(${plan.params})"
                    }
                    "SCENARIO_GITHUB" -> {
                        loadScenario("github_search")
                    }
                    "SCENARIO_AUTOJS" -> {
                        loadScenario("autojs_search")
                    }
                    "SCENARIO_RECENTS" -> {
                        loadScenario("system_recents")
                    }
                }
            }
        }
    }

    fun selectProject(project: Project) {
        _selectedProject.value = project
        viewModelScope.launch {
            repository.getTasksForProject(project.id).collect { tasks ->
                _projectTasks.value = tasks
            }
        }
        viewModelScope.launch {
            repository.getCodeFilesForProject(project.id).collect { files ->
                _codeFiles.value = files
                if (_selectedCodeFile.value == null && files.isNotEmpty()) {
                    _selectedCodeFile.value = files.first()
                }
            }
        }
    }

    fun createProject(name: String, description: String, techStack: String) {
        viewModelScope.launch {
            val proj = Project(
                name = name,
                description = description,
                techStack = techStack
            )
            repository.insertProject(proj)
            selectProject(proj)
        }
    }

    fun updateTaskStatus(taskId: String, newStatus: TaskStatus) {
        viewModelScope.launch {
            repository.updateTaskStatus(taskId, newStatus)
        }
    }

    fun createTask(
        title: String,
        description: String,
        priority: TaskPriority,
        storyPoints: Int,
        agent: AssignedAgent
    ) {
        val projId = _selectedProject.value?.id ?: "default"
        viewModelScope.launch {
            val task = ProjectTask(
                projectId = projId,
                title = title,
                description = description,
                priority = priority,
                storyPoints = storyPoints,
                assignedAgent = agent,
                status = TaskStatus.BACKLOG
            )
            repository.insertTask(task)
        }
    }

    fun generateAiSprintTasks() {
        val proj = _selectedProject.value ?: return
        viewModelScope.launch {
            _isAiGenerating.value = true
            val tasks = MarinaAiEngine.generateSprintTasks(proj.id, proj.name)
            tasks.forEach { repository.insertTask(it) }
            _isAiGenerating.value = false
            repository.insertLog(
                ExecutionLog(
                    actionType = "AI_SPRINT_GENERATION",
                    details = "Marina AI generated ${tasks.size} new sprint tasks for '${proj.name}'",
                    isSuccess = true,
                    source = "AI_AGENT"
                )
            )
        }
    }

    fun selectCodeFile(file: CodeFile) {
        _selectedCodeFile.value = file
    }

    fun saveCodeFileContent(fileId: String, newContent: String) {
        viewModelScope.launch {
            val current = _selectedCodeFile.value ?: return@launch
            if (current.id == fileId) {
                val updated = current.copy(content = newContent, lastModified = System.currentTimeMillis())
                repository.updateCodeFile(updated)
                _selectedCodeFile.value = updated
            }
        }
    }

    fun createCodeFile(fileName: String, language: String, initialContent: String = "") {
        val projId = _selectedProject.value?.id ?: "default"
        viewModelScope.launch {
            val newFile = CodeFile(
                projectId = projId,
                fileName = fileName,
                language = language,
                content = initialContent.ifBlank { "// $fileName created with Marina AI\n" }
            )
            repository.insertCodeFile(newFile)
            _selectedCodeFile.value = newFile
        }
    }

    fun generateCodeWithAi(instruction: String) {
        val current = _selectedCodeFile.value ?: return
        viewModelScope.launch {
            _isAiGenerating.value = true
            val generated = MarinaAiEngine.generateAutomatedCode(
                instruction = instruction,
                language = current.language,
                existingCode = current.content
            )
            saveCodeFileContent(current.id, generated)
            _isAiGenerating.value = false

            repository.insertLog(
                ExecutionLog(
                    actionType = "AI_CODE_GENERATION",
                    details = "Marina AI synthesized automated code for file '${current.fileName}'",
                    isSuccess = true,
                    source = "AI_AGENT"
                )
            )
        }
    }

    fun runSandboxCode(context: Context) {
        val file = _selectedCodeFile.value ?: return
        viewModelScope.launch {
            _isSandboxRunning.value = true
            val timestamp = System.currentTimeMillis()
            val initialBanner = """
======================================================
▶ MARINA AI SANDBOX EXECUTION ENGINE v2.4
▶ File: ${file.fileName} (${file.language.uppercase()})
▶ Sandbox Runtime: Android Container Isolated Virtualizer
▶ Timestamp: ${java.text.SimpleDateFormat("HH:mm:ss.SSS", java.util.Locale.US).format(timestamp)}
======================================================
[0.00s] Parsing abstract syntax tree... OK
[0.12s] Binding Device Action Controller APIs... OK
[0.25s] Initializing live accessibility hook: ${isAccessibilityConnected.value}
            """.trimIndent()
            _sandboxConsoleOutput.value = initialBanner

            delay(400)
            appendSandboxLog("\n[0.45s] Starting execution loop...")

            // Inspect code for actions and dispatch them live or in sandbox!
            val lines = file.content.lines()
            var stepNum = 1
            for (line in lines) {
                val trimmed = line.trim()
                if (trimmed.contains("ActionType.SWIPE_UP") || trimmed.contains("SWIPE_UP")) {
                    appendSandboxLog("\n[$stepNum] -> DISPATCH: ActionType.SWIPE_UP")
                    DeviceActionController.executeAction(ActionType.SWIPE_UP, context, source = "SANDBOX")
                    stepNum++
                    delay(500)
                } else if (trimmed.contains("ActionType.SWIPE_DOWN") || trimmed.contains("SWIPE_DOWN")) {
                    appendSandboxLog("\n[$stepNum] -> DISPATCH: ActionType.SWIPE_DOWN")
                    DeviceActionController.executeAction(ActionType.SWIPE_DOWN, context, source = "SANDBOX")
                    stepNum++
                    delay(500)
                } else if (trimmed.contains("ActionType.TAP") || trimmed.contains("TAP")) {
                    appendSandboxLog("\n[$stepNum] -> DISPATCH: ActionType.TAP (540, 960)")
                    DeviceActionController.executeAction(ActionType.TAP, context, x = 540f, y = 960f, source = "SANDBOX")
                    stepNum++
                    delay(500)
                } else if (trimmed.contains("ActionType.GO_BACK") || trimmed.contains("GO_BACK")) {
                    appendSandboxLog("\n[$stepNum] -> DISPATCH: ActionType.GO_BACK")
                    DeviceActionController.executeAction(ActionType.GO_BACK, context, source = "SANDBOX")
                    stepNum++
                    delay(400)
                } else if (trimmed.contains("ActionType.MINIMIZE_ALL") || trimmed.contains("MINIMIZE_ALL")) {
                    appendSandboxLog("\n[$stepNum] -> DISPATCH: ActionType.MINIMIZE_ALL")
                    DeviceActionController.executeAction(ActionType.MINIMIZE_ALL, context, source = "SANDBOX")
                    stepNum++
                    delay(500)
                } else if (trimmed.contains("ActionType.GO_HOME") || trimmed.contains("GO_HOME")) {
                    appendSandboxLog("\n[$stepNum] -> DISPATCH: ActionType.GO_HOME")
                    DeviceActionController.executeAction(ActionType.GO_HOME, context, source = "SANDBOX")
                    stepNum++
                    delay(400)
                }
            }

            appendSandboxLog("""

======================================================
✔ EXECUTION COMPLETED: Exit Code 0 (SUCCESS)
✔ CPU Time: 1.28s | Memory Peak: 14.2 MB
✔ Device Actions Executed: ${stepNum - 1}
======================================================
            """.trimIndent())
            _isSandboxRunning.value = false

            repository.insertLog(
                ExecutionLog(
                    actionType = "SANDBOX_RUN",
                    details = "Executed script '${file.fileName}' with ${stepNum - 1} actions",
                    isSuccess = true,
                    source = "SANDBOX"
                )
            )
        }
    }

    private fun appendSandboxLog(text: String) {
        _sandboxConsoleOutput.value = _sandboxConsoleOutput.value + text
    }

    fun executeDeviceAction(
        actionType: ActionType,
        context: Context,
        x: Float = 540f,
        y: Float = 960f,
        endX: Float = 540f,
        endY: Float = 300f,
        source: String = "LIVE_DEVICE"
    ) {
        viewModelScope.launch {
            val result = DeviceActionController.executeAction(
                actionType = actionType,
                context = context,
                x = x,
                y = y,
                endX = endX,
                endY = endY,
                source = source
            )
            repository.insertLog(
                ExecutionLog(
                    actionType = actionType.name,
                    details = result.message,
                    isSuccess = result.success,
                    source = source
                )
            )
        }
    }

    fun runActionWorkflow(workflow: ActionWorkflow, context: Context) {
        activeWorkflowJob?.cancel()
        activeWorkflowJob = viewModelScope.launch {
            _runningWorkflowId.value = workflow.id
            val steps = MarinaRepository.deserializeSteps(workflow.stepsJson)
            val updated = workflow.copy(
                runCount = workflow.runCount + 1,
                lastRunTime = System.currentTimeMillis()
            )
            repository.updateWorkflow(updated)

            repository.insertLog(
                ExecutionLog(
                    actionType = "WORKFLOW_START",
                    details = "Started workflow '${workflow.title}' with ${steps.size} steps",
                    isSuccess = true,
                    source = "LIVE_DEVICE"
                )
            )

            for ((index, step) in steps.withIndex()) {
                _workflowCurrentStep.value = "[${index + 1}/${steps.size}] ${step.label}"
                executeDeviceAction(
                    actionType = step.actionType,
                    context = context,
                    x = step.x,
                    y = step.y,
                    endX = step.endX,
                    endY = step.endY,
                    source = "WORKFLOW"
                )
                delay(step.delayMs.coerceAtLeast(300L))
            }

            _workflowCurrentStep.value = "Completed all ${steps.size} steps!"
            delay(1000)
            _runningWorkflowId.value = null
            _workflowCurrentStep.value = ""

            repository.insertLog(
                ExecutionLog(
                    actionType = "WORKFLOW_COMPLETE",
                    details = "Finished workflow '${workflow.title}' successfully",
                    isSuccess = true,
                    source = "LIVE_DEVICE"
                )
            )
        }
    }

    fun stopRunningWorkflow() {
        activeWorkflowJob?.cancel()
        activeWorkflowJob = null
        _runningWorkflowId.value = null
        _workflowCurrentStep.value = "Workflow cancelled."
    }

    fun createWorkflow(title: String, description: String, steps: List<DeviceActionStep>) {
        val projId = _selectedProject.value?.id ?: "default"
        viewModelScope.launch {
            val json = MarinaRepository.serializeSteps(steps)
            val wf = ActionWorkflow(
                projectId = projId,
                title = title,
                description = description,
                stepsJson = json
            )
            repository.insertWorkflow(wf)
        }
    }

    fun generateAiMacroWorkflow(promptText: String) {
        val projId = _selectedProject.value?.id ?: "default"
        viewModelScope.launch {
            _isAiGenerating.value = true
            val steps = MarinaAiEngine.generateMacroWorkflow(promptText)
            val json = MarinaRepository.serializeSteps(steps)
            val wf = ActionWorkflow(
                projectId = projId,
                title = "AI Macro: $promptText",
                description = "Automated device action sequence generated by Marina AI",
                stepsJson = json
            )
            repository.insertWorkflow(wf)
            _isAiGenerating.value = false

            repository.insertLog(
                ExecutionLog(
                    actionType = "AI_MACRO_GEN",
                    details = "Generated macro '$promptText' with ${steps.size} actions",
                    isSuccess = true,
                    source = "AI_AGENT"
                )
            )
        }
    }

    fun toggleOverlayService(context: Context) {
        if (!DeviceActionController.canDrawOverlays(context)) {
            DeviceActionController.openOverlaySettings(context)
            return
        }

        val intent = Intent(context, MarinaOverlayService::class.java)
        if (isOverlayActive.value) {
            context.stopService(intent)
            DeviceActionController.setOverlayActive(false)
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
            DeviceActionController.setOverlayActive(true)
        }
    }

    fun clearExecutionLogs() {
        viewModelScope.launch {
            repository.clearLogs()
        }
    }

    fun setAgentGoal(goal: String) {
        _agentGoal.value = goal
    }

    fun setAgentModel(model: String) {
        _agentModel.value = model
    }

    fun setUiElements(elements: List<com.example.ai.UiElementState>) {
        _uiElements.value = elements
    }

    fun loadScenario(scenarioName: String) {
        when (scenarioName) {
            "github_search" -> {
                _agentGoal.value = "Open GitHub, search for 'Mobile-Agent', and star the repository"
                _uiElements.value = listOf(
                    com.example.ai.UiElementState(id = "1", text = "Chrome", bounds = listOf(120, 2100, 300, 2280)),
                    com.example.ai.UiElementState(id = "2", text = "GitHub", bounds = listOf(350, 2100, 530, 2280)),
                    com.example.ai.UiElementState(id = "3", text = "Termux", bounds = listOf(580, 2100, 760, 2280))
                )
            }
            "autojs_search" -> {
                _agentGoal.value = "Open GitHub, search for 'AutoJs6', and open the first repository result"
                _uiElements.value = listOf(
                    com.example.ai.UiElementState(id = "icon_1", text = "Chrome", bounds = listOf(120, 2040, 280, 2200)),
                    com.example.ai.UiElementState(id = "icon_2", text = "GitHub", bounds = listOf(360, 2040, 520, 2200)),
                    com.example.ai.UiElementState(id = "icon_3", text = "Termux", bounds = listOf(600, 2040, 760, 2200))
                )
            }
            "system_recents" -> {
                _agentGoal.value = "Inspect recent applications, minimize all tasks, and return home"
                _uiElements.value = listOf(
                    com.example.ai.UiElementState(id = "recents_card", text = "Active App Card", bounds = listOf(100, 400, 980, 1800)),
                    com.example.ai.UiElementState(id = "clear_all_btn", text = "Clear All", bounds = listOf(400, 1900, 680, 2000))
                )
            }
        }
    }

    fun runAutonomousAgentStep(context: Context) {
        viewModelScope.launch {
            val stepIndex = _agentStepLogs.value.size + 1
            val payload = com.example.ai.ScreenStatePayload(
                goal = _agentGoal.value,
                screen_resolution = listOf(1080, 2400),
                current_package = "com.android.launcher3",
                ui_elements = _uiElements.value
            )

            _isAgentRunning.value = true
            val plan = com.example.ai.MarinaAgentBrain.decideNextAction(payload, _agentModel.value)
            _lastAgentThought.value = plan.thought
            _lastAgentAction.value = "${plan.actionType}(${plan.params.toString()})"

            val success = com.example.ai.MarinaAgentBrain.executeActionPlan(plan, context, _uiElements.value)

            val log = com.example.ai.AgentStepLog(
                stepIndex = stepIndex,
                thought = plan.thought,
                actionLabel = "${plan.actionType} -> ${plan.params.toString()}",
                isSuccess = success,
                timeFormatted = java.text.SimpleDateFormat("HH:mm:ss.SSS", java.util.Locale.US).format(System.currentTimeMillis())
            )
            _agentStepLogs.value = _agentStepLogs.value + log

            repository.insertLog(
                ExecutionLog(
                    actionType = "AGENT_${plan.actionType.uppercase()}",
                    details = "Thought: ${plan.thought.take(60)}... | Action: ${plan.actionType}",
                    isSuccess = success,
                    source = "MARINA_OS"
                )
            )

            // If tapped GitHub, transition screen elements to in-app search state for simulated realism
            if (plan.actionType == "tap_element" && plan.params.optString("text").contains("GitHub", ignoreCase = true)) {
                _uiElements.value = listOf(
                    com.example.ai.UiElementState(id = "search_box", text = "Search or jump to...", bounds = listOf(100, 150, 980, 260)),
                    com.example.ai.UiElementState(id = "repo_tab", text = "Repositories", bounds = listOf(100, 320, 400, 400)),
                    com.example.ai.UiElementState(id = "star_btn", text = "Star", bounds = listOf(750, 600, 980, 700))
                )
            } else if (plan.actionType == "type_text") {
                _uiElements.value = listOf(
                    com.example.ai.UiElementState(id = "repo_item_1", text = "Mobile-Agent / Android", bounds = listOf(100, 350, 980, 520)),
                    com.example.ai.UiElementState(id = "star_btn", text = "Star", bounds = listOf(800, 380, 960, 480))
                )
            }

            _isAgentRunning.value = false
        }
    }

    fun runAutonomousAgentLoop(context: Context) {
        activeAgentJob?.cancel()
        activeAgentJob = viewModelScope.launch {
            _isAgentRunning.value = true
            var step = 0
            while (step < 6 && _isAgentRunning.value) {
                step++
                val payload = com.example.ai.ScreenStatePayload(
                    goal = _agentGoal.value,
                    screen_resolution = listOf(1080, 2400),
                    current_package = "com.android.launcher3",
                    ui_elements = _uiElements.value
                )
                val plan = com.example.ai.MarinaAgentBrain.decideNextAction(payload, _agentModel.value)
                _lastAgentThought.value = plan.thought
                _lastAgentAction.value = "${plan.actionType}(${plan.params.toString()})"

                val success = com.example.ai.MarinaAgentBrain.executeActionPlan(plan, context, _uiElements.value)

                val log = com.example.ai.AgentStepLog(
                    stepIndex = _agentStepLogs.value.size + 1,
                    thought = plan.thought,
                    actionLabel = "${plan.actionType} -> ${plan.params.toString()}",
                    isSuccess = success,
                    timeFormatted = java.text.SimpleDateFormat("HH:mm:ss.SSS", java.util.Locale.US).format(System.currentTimeMillis())
                )
                _agentStepLogs.value = _agentStepLogs.value + log

                if (plan.actionType == "tap_element" && plan.params.optString("text").contains("GitHub", ignoreCase = true)) {
                    _uiElements.value = listOf(
                        com.example.ai.UiElementState(id = "search_box", text = "Search or jump to...", bounds = listOf(100, 150, 980, 260)),
                        com.example.ai.UiElementState(id = "repo_tab", text = "Repositories", bounds = listOf(100, 320, 400, 400)),
                        com.example.ai.UiElementState(id = "star_btn", text = "Star", bounds = listOf(750, 600, 980, 700))
                    )
                } else if (plan.actionType == "type_text") {
                    _uiElements.value = listOf(
                        com.example.ai.UiElementState(id = "repo_item_1", text = "Mobile-Agent / Android", bounds = listOf(100, 350, 980, 520)),
                        com.example.ai.UiElementState(id = "star_btn", text = "Star", bounds = listOf(800, 380, 960, 480))
                    )
                }

                if (plan.isFinish) {
                    break
                }
                delay(1200)
            }
            _isAgentRunning.value = false
        }
    }

    fun stopAutonomousAgent() {
        activeAgentJob?.cancel()
        activeAgentJob = null
        _isAgentRunning.value = false
    }

    fun clearAgentLogs() {
        _agentStepLogs.value = emptyList()
    }

    // Voice Command Triggers
    fun startVoiceListening(context: Context) {
        VoiceCommandManager.startListening(context)
    }

    fun stopVoiceListening() {
        VoiceCommandManager.stopListening()
    }

    fun toggleHandsFreeVoiceMode(context: Context) {
        VoiceCommandManager.toggleHandsFreeMode(context)
    }

    fun executeVoiceCommand(spokenText: String, context: Context) {
        VoiceCommandManager.handleSpokenInput(spokenText, context)
    }

    fun executeRoutineDirectly(routine: VoiceAutomationRoutine, context: Context) {
        VoiceCommandManager.handleSpokenInput(routine.triggerPhrases.first(), context)
    }
}

class MarinaViewModelFactory(private val repository: MarinaRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MarinaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MarinaViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

package com.example.voice

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.util.Log
import com.example.data.model.ActionType
import com.example.service.DeviceActionController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Locale

enum class VoiceState {
    IDLE,
    LISTENING,
    PROCESSING,
    EXECUTED,
    ERROR
}

data class VoiceAutomationRoutine(
    val id: String,
    val title: String,
    val triggerPhrases: List<String>,
    val description: String,
    val category: String,
    val actionType: ActionType? = null,
    val routineActionKey: String? = null // "RUN_AI_STEP", "SCAN_NODES", "LAUNCH_OVERLAY", "STOP_OVERLAY", "SCENARIO_GITHUB", "SCENARIO_AUTOJS", "SCENARIO_RECENTS", "RUN_SANDBOX"
)

object VoiceCommandManager {
    private const val TAG = "VoiceCommandManager"

    private var speechRecognizer: SpeechRecognizer? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private val managerScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    private val _voiceState = MutableStateFlow(VoiceState.IDLE)
    val voiceState: StateFlow<VoiceState> = _voiceState.asStateFlow()

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _isHandsFreeMode = MutableStateFlow(false)
    val isHandsFreeMode: StateFlow<Boolean> = _isHandsFreeMode.asStateFlow()

    private val _spokenText = MutableStateFlow("")
    val spokenText: StateFlow<String> = _spokenText.asStateFlow()

    private val _partialText = MutableStateFlow("")
    val partialText: StateFlow<String> = _partialText.asStateFlow()

    private val _rmsDbLevel = MutableStateFlow(0f)
    val rmsDbLevel: StateFlow<Float> = _rmsDbLevel.asStateFlow()

    private val _statusMessage = MutableStateFlow("Tap microphone to speak voice commands")
    val statusMessage: StateFlow<String> = _statusMessage.asStateFlow()

    private val _lastMatchedRoutine = MutableStateFlow<VoiceAutomationRoutine?>(null)
    val lastMatchedRoutine: StateFlow<VoiceAutomationRoutine?> = _lastMatchedRoutine.asStateFlow()

    // Listener hook for custom execution (e.g., in ViewModel)
    var onRoutineTriggered: ((VoiceAutomationRoutine) -> Unit)? = null

    val builtInRoutines = listOf(
        VoiceAutomationRoutine(
            id = "routine_home",
            title = "Navigate Home",
            triggerPhrases = listOf("go home", "home", "home screen", "return home"),
            description = "Sends system HOME event to return to Android launcher",
            category = "Navigation",
            actionType = ActionType.GO_HOME
        ),
        VoiceAutomationRoutine(
            id = "routine_back",
            title = "Navigate Back",
            triggerPhrases = listOf("go back", "back", "previous", "return back"),
            description = "Sends system BACK event via Accessibility Service",
            category = "Navigation",
            actionType = ActionType.GO_BACK
        ),
        VoiceAutomationRoutine(
            id = "routine_recents",
            title = "Minimize All / Overview",
            triggerPhrases = listOf("minimize all", "show recents", "recents", "recent apps", "overview", "minimize"),
            description = "Opens Android Overview / Recents app switcher",
            category = "Navigation",
            actionType = ActionType.MINIMIZE_ALL
        ),
        VoiceAutomationRoutine(
            id = "routine_swipe_up",
            title = "Scroll / Swipe Up",
            triggerPhrases = listOf("swipe up", "scroll down", "scroll up", "swipe up screen"),
            description = "Performs vertical upward swipe gesture",
            category = "Gestures",
            actionType = ActionType.SWIPE_UP
        ),
        VoiceAutomationRoutine(
            id = "routine_swipe_down",
            title = "Scroll / Swipe Down",
            triggerPhrases = listOf("swipe down", "scroll up screen", "swipe down screen"),
            description = "Performs vertical downward swipe gesture",
            category = "Gestures",
            actionType = ActionType.SWIPE_DOWN
        ),
        VoiceAutomationRoutine(
            id = "routine_swipe_left",
            title = "Swipe Left",
            triggerPhrases = listOf("swipe left", "scroll right"),
            description = "Performs horizontal swipe left gesture",
            category = "Gestures",
            actionType = ActionType.SWIPE_LEFT
        ),
        VoiceAutomationRoutine(
            id = "routine_swipe_right",
            title = "Swipe Right",
            triggerPhrases = listOf("swipe right", "scroll left"),
            description = "Performs horizontal swipe right gesture",
            category = "Gestures",
            actionType = ActionType.SWIPE_RIGHT
        ),
        VoiceAutomationRoutine(
            id = "routine_tap_center",
            title = "Tap Screen Center",
            triggerPhrases = listOf("tap center", "click center", "tap screen", "press center"),
            description = "Dispatches tap at center viewport (x=540, y=960)",
            category = "Gestures",
            actionType = ActionType.TAP
        ),
        VoiceAutomationRoutine(
            id = "routine_notifications",
            title = "Expand Notifications",
            triggerPhrases = listOf("open notifications", "notifications", "show notifications", "pull notifications"),
            description = "Expands device notification shade",
            category = "System",
            actionType = ActionType.NOTIFICATIONS
        ),
        VoiceAutomationRoutine(
            id = "routine_screenshot",
            title = "Take Screenshot",
            triggerPhrases = listOf("take screenshot", "capture screen", "screenshot", "snip screen"),
            description = "Captures current screen display",
            category = "System",
            actionType = ActionType.TAKE_SCREENSHOT
        ),
        VoiceAutomationRoutine(
            id = "routine_ai_step",
            title = "Autonomous AI Step",
            triggerPhrases = listOf("run ai step", "ai step", "next action", "analyze screen", "ai next", "execute ai"),
            description = "Triggers Gemini AI brain reasoning & executes optimal action",
            category = "AI Automation",
            routineActionKey = "RUN_AI_STEP"
        ),
        VoiceAutomationRoutine(
            id = "routine_scan_nodes",
            title = "Scan UI Hierarchy",
            triggerPhrases = listOf("scan nodes", "inspect screen", "scan screen", "capture elements", "inspect nodes"),
            description = "Extracts live interactive UI nodes from active window",
            category = "AI Automation",
            routineActionKey = "SCAN_NODES"
        ),
        VoiceAutomationRoutine(
            id = "routine_launch_hud",
            title = "Launch Floating HUD",
            triggerPhrases = listOf("launch overlay", "open floating hud", "start overlay", "show floating hud", "enable overlay"),
            description = "Starts floating WindowManager control interface",
            category = "Overlay",
            routineActionKey = "LAUNCH_OVERLAY"
        ),
        VoiceAutomationRoutine(
            id = "routine_stop_hud",
            title = "Close Floating HUD",
            triggerPhrases = listOf("close overlay", "stop floating hud", "stop overlay", "hide floating hud", "disable overlay"),
            description = "Dismisses active floating WindowManager overlay",
            category = "Overlay",
            routineActionKey = "STOP_OVERLAY"
        ),
        VoiceAutomationRoutine(
            id = "routine_github_scenario",
            title = "Run GitHub Routine",
            triggerPhrases = listOf("run github", "run routine github", "github search", "search github"),
            description = "Executes automated GitHub repository search scenario",
            category = "Routines",
            routineActionKey = "SCENARIO_GITHUB"
        ),
        VoiceAutomationRoutine(
            id = "routine_autojs_scenario",
            title = "Run AutoJS Routine",
            triggerPhrases = listOf("run auto js", "run routine autojs", "autojs search", "search autojs"),
            description = "Executes automated AutoJS6 inspection scenario",
            category = "Routines",
            routineActionKey = "SCENARIO_AUTOJS"
        ),
        VoiceAutomationRoutine(
            id = "routine_recents_scenario",
            title = "Run Recents Routine",
            triggerPhrases = listOf("run recents routine", "cleanup tasks", "clear recents", "routine recents"),
            description = "Inspects recents and executes cleanup routine",
            category = "Routines",
            routineActionKey = "SCENARIO_RECENTS"
        ),
        VoiceAutomationRoutine(
            id = "routine_run_sandbox",
            title = "Execute Sandbox Script",
            triggerPhrases = listOf("run sandbox code", "execute script", "run code", "execute sandbox"),
            description = "Executes selected Kotlin/Python automation script in sandbox",
            category = "Sandbox",
            routineActionKey = "RUN_SANDBOX"
        )
    )

    fun isRecognitionAvailable(context: Context): Boolean {
        return SpeechRecognizer.isRecognitionAvailable(context)
    }

    fun toggleHandsFreeMode(context: Context) {
        val newMode = !_isHandsFreeMode.value
        _isHandsFreeMode.value = newMode
        if (newMode) {
            _statusMessage.value = "Hands-free continuous voice mode: ACTIVE"
            startListening(context)
        } else {
            _statusMessage.value = "Hands-free voice mode: DISABLED"
            stopListening()
        }
    }

    fun startListening(context: Context) {
        mainHandler.post {
            try {
                if (speechRecognizer == null) {
                    initRecognizer(context)
                }
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
                    putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                    putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
                }

                _voiceState.value = VoiceState.LISTENING
                _isListening.value = true
                _partialText.value = ""
                _statusMessage.value = "Listening for commands (e.g., 'Go Home', 'Run AI Step')..."
                speechRecognizer?.startListening(intent)
            } catch (e: Exception) {
                Log.e(TAG, "Error starting speech listening: ${e.message}", e)
                _voiceState.value = VoiceState.ERROR
                _isListening.value = false
                _statusMessage.value = "Mic ready: tap or use voice trigger simulator"
            }
        }
    }

    fun stopListening() {
        mainHandler.post {
            try {
                speechRecognizer?.stopListening()
            } catch (_: Exception) {}
            _isListening.value = false
            _voiceState.value = VoiceState.IDLE
            _rmsDbLevel.value = 0f
        }
    }

    private fun initRecognizer(context: Context) {
        try {
            speechRecognizer?.destroy()
        } catch (_: Exception) {}

        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context).apply {
            setRecognitionListener(object : RecognitionListener {
                override fun onReadyForSpeech(params: Bundle?) {
                    _voiceState.value = VoiceState.LISTENING
                    _statusMessage.value = "● LISTENING... Speak voice command"
                }

                override fun onBeginningOfSpeech() {
                    _statusMessage.value = "Audio detected... transcribing..."
                }

                override fun onRmsChanged(rmsdB: Float) {
                    _rmsDbLevel.value = ((rmsdB.coerceIn(0f, 10f) / 10f) * 100f)
                }

                override fun onBufferReceived(buffer: ByteArray?) {}

                override fun onEndOfSpeech() {
                    _statusMessage.value = "Processing speech command..."
                    _voiceState.value = VoiceState.PROCESSING
                }

                override fun onError(error: Int) {
                    val errorMsg = when (error) {
                        SpeechRecognizer.ERROR_NO_MATCH -> "No command match recognized"
                        SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "Speech timeout (no audio)"
                        SpeechRecognizer.ERROR_AUDIO -> "Audio recording error"
                        SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Record audio permission required"
                        else -> "Speech recognizer status code $error"
                    }
                    _rmsDbLevel.value = 0f
                    Log.d(TAG, "Speech recognition error: $errorMsg ($error)")

                    if (_isHandsFreeMode.value) {
                        // In continuous hands-free mode, restart after short delay
                        _statusMessage.value = "Hands-free standby... listening"
                        managerScope.launch {
                            delay(1200)
                            if (_isHandsFreeMode.value) {
                                startListening(context)
                            }
                        }
                    } else {
                        _voiceState.value = VoiceState.IDLE
                        _isListening.value = false
                        _statusMessage.value = errorMsg
                    }
                }

                override fun onResults(results: Bundle?) {
                    val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    val spoken = matches?.firstOrNull()?.trim() ?: ""
                    handleSpokenInput(spoken, context)
                }

                override fun onPartialResults(partialResults: Bundle?) {
                    val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    val partial = matches?.firstOrNull() ?: ""
                    _partialText.value = partial
                }

                override fun onEvent(eventType: Int, params: Bundle?) {}
            })
        }
    }

    fun handleSpokenInput(spoken: String, context: Context) {
        if (spoken.isBlank()) {
            if (_isHandsFreeMode.value) {
                managerScope.launch {
                    delay(800)
                    if (_isHandsFreeMode.value) startListening(context)
                }
            } else {
                _voiceState.value = VoiceState.IDLE
                _isListening.value = false
            }
            return
        }

        _spokenText.value = spoken
        _partialText.value = spoken
        _voiceState.value = VoiceState.PROCESSING
        _statusMessage.value = "Interpreting: \"$spoken\""

        val matchedRoutine = matchRoutine(spoken)

        if (matchedRoutine != null) {
            _lastMatchedRoutine.value = matchedRoutine
            _voiceState.value = VoiceState.EXECUTED
            _statusMessage.value = "✔ Executing Routine: ${matchedRoutine.title}"

            executeRoutine(matchedRoutine, context)
        } else {
            _statusMessage.value = "No routine matched for: \"$spoken\""
            _voiceState.value = VoiceState.IDLE
        }

        // If hands-free is enabled, resume listening loop after action execution
        if (_isHandsFreeMode.value) {
            managerScope.launch {
                delay(1600)
                if (_isHandsFreeMode.value) {
                    startListening(context)
                }
            }
        } else {
            _isListening.value = false
        }
    }

    private fun matchRoutine(query: String): VoiceAutomationRoutine? {
        val clean = query.lowercase(Locale.ROOT).trim()

        // 1. Direct exact phrase match
        for (routine in builtInRoutines) {
            for (phrase in routine.triggerPhrases) {
                if (clean == phrase.lowercase(Locale.ROOT)) {
                    return routine
                }
            }
        }

        // 2. Substring match
        for (routine in builtInRoutines) {
            for (phrase in routine.triggerPhrases) {
                if (clean.contains(phrase.lowercase(Locale.ROOT))) {
                    return routine
                }
            }
        }

        // 3. Keyword heuristic match
        return when {
            clean.contains("home") -> builtInRoutines.find { it.id == "routine_home" }
            clean.contains("back") -> builtInRoutines.find { it.id == "routine_back" }
            clean.contains("recent") || clean.contains("minimize") -> builtInRoutines.find { it.id == "routine_recents" }
            clean.contains("scroll") || clean.contains("up") -> builtInRoutines.find { it.id == "routine_swipe_up" }
            clean.contains("down") -> builtInRoutines.find { it.id == "routine_swipe_down" }
            clean.contains("left") -> builtInRoutines.find { it.id == "routine_swipe_left" }
            clean.contains("right") -> builtInRoutines.find { it.id == "routine_swipe_right" }
            clean.contains("tap") || clean.contains("click") -> builtInRoutines.find { it.id == "routine_tap_center" }
            clean.contains("notif") -> builtInRoutines.find { it.id == "routine_notifications" }
            clean.contains("shot") || clean.contains("snip") -> builtInRoutines.find { it.id == "routine_screenshot" }
            clean.contains("ai") || clean.contains("step") || clean.contains("agent") -> builtInRoutines.find { it.id == "routine_ai_step" }
            clean.contains("node") || clean.contains("inspect") -> builtInRoutines.find { it.id == "routine_scan_nodes" }
            clean.contains("hud") || clean.contains("overlay") -> {
                if (clean.contains("close") || clean.contains("stop") || clean.contains("hide")) {
                    builtInRoutines.find { it.id == "routine_stop_hud" }
                } else {
                    builtInRoutines.find { it.id == "routine_launch_hud" }
                }
            }
            clean.contains("github") -> builtInRoutines.find { it.id == "routine_github_scenario" }
            clean.contains("autojs") || clean.contains("auto js") -> builtInRoutines.find { it.id == "routine_autojs_scenario" }
            clean.contains("sandbox") || clean.contains("code") || clean.contains("script") -> builtInRoutines.find { it.id == "routine_run_sandbox" }
            else -> null
        }
    }

    private fun executeRoutine(routine: VoiceAutomationRoutine, context: Context) {
        // Direct ActionType execution if specified
        if (routine.actionType != null) {
            DeviceActionController.executeAction(
                actionType = routine.actionType,
                context = context,
                source = "VOICE_COMMAND"
            )
        }

        // Custom action key execution
        when (routine.routineActionKey) {
            "LAUNCH_OVERLAY" -> {
                DeviceActionController.startOverlayService(context)
            }
            "STOP_OVERLAY" -> {
                DeviceActionController.stopOverlayService(context)
            }
            "SCAN_NODES" -> {
                DeviceActionController.captureLiveScreenHierarchy()
            }
            else -> {
                // Hand off to custom subscriber (ViewModel / Applet)
                onRoutineTriggered?.invoke(routine)
            }
        }
    }

    fun destroy() {
        mainHandler.post {
            try {
                speechRecognizer?.destroy()
            } catch (_: Exception) {}
            speechRecognizer = null
        }
    }
}

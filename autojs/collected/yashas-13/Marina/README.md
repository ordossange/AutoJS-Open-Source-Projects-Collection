# Marina AI — Autonomous Mobile Agent & Automation Platform

![Marina AI](https://img.shields.io/badge/Marina%20AI-Autonomous%20Mobile%20OS-38BDF8?style=for-the-badge)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-M3-6366F1?style=for-the-badge)
![Kotlin](https://img.shields.io/badge/Kotlin-2.0+-A855F7?style=for-the-badge)
![Gemini AI](https://img.shields.io/badge/Gemini%202.0%20Flash-Autonomous%20Brain-34D399?style=for-the-badge)
![Room Database](https://img.shields.io/badge/Room%20DB-Local%20Persistence-F59E0B?style=for-the-badge)

**Marina AI** is an all-in-one autonomous mobile platform for Android that combines comprehensive project management, automated coding sandbox execution, device accessibility control, floating overlay HUD interfaces, and hands-free voice automation.

Marina AI inspects live screen states via Android Accessibility node hierarchies, reasons about goals using Google Gemini models, and dispatches deterministic gestures (taps, swipes) and global navigation actions (back, home, minimize all / recents) directly on a running Android device.

---

## Key Capabilities

### 1. Hands-Free Speech-to-Text Voice Automation Engine
- **Continuous Hands-Free Listening**: Built-in toggle to keep speech recognition active in a loop without requiring repetitive manual button presses.
- **Audio Waveform & RMS dB Visualizer**: Real-time animated reactive audio meter reflecting speech volume and decibel levels.
- **Live Stream Transcription**: Displays partial speech results as the user speaks, followed by final recognized command strings.
- **Instant Intent Matching**: Fast parser combining exact phrase matching, substring heuristics, and keyword triggers.
- **1-Tap Voice Simulator**: Preset simulation chips and manual text input field for executing voice routines in quiet or non-microphone environments.

### 2. Autonomous Agent Brain (Gemini 2.0 Flash / 1.5 Pro)
- **JSON Action Schema**: Produces deterministic JSON actions adhering to the mobile agent action specification.
- **Reasoning Chains**: Emits step-by-step reasoning (`thought`), targeted element identifiers (`id`, `label`, `coordinates`), and loop termination status.
- **Live Perception**: Ingests real-time UI element hierarchies, package context, and screen coordinates.

### 3. Live Accessibility Service (`MarinaAccessibilityService`)
- **Node Hierarchy Extraction**: Recursively parses `rootInActiveWindow` to detect clickable, scrollable, and focusable elements with screen bounds.
- **Rootless Gesture Dispatching**: Leverages Android `GestureDescription` and `Path` strokes for high-precision taps and swipes.
- **System Actions**: Programmatically executes `GLOBAL_ACTION_BACK`, `GLOBAL_ACTION_HOME`, `GLOBAL_ACTION_RECENTS`, `GLOBAL_ACTION_NOTIFICATIONS`, and `GLOBAL_ACTION_TAKE_SCREENSHOT`.

### 4. Floating WindowManager Overlay HUD (`MarinaOverlayService`)
- **Multi-App Persistence**: Renders on top of third-party apps via `TYPE_APPLICATION_OVERLAY`.
- **Live Telemetry**: Shows active target package, detected node count, and AI status (`READY`, `REASONING`, `DISPATCHING`).
- **Quick Manual Controls**: Instant buttons for `Back`, `Home`, `Minimize All (Recents)`, `Notifications`, `Swipe Up`, `Swipe Down`, `Tap Center`, and `Screenshot`.
- **Integrated Voice Button**: Activate voice commands directly from the floating HUD while interacting with any target application.

### 5. Code Studio & Sandbox
- **In-App Code Editor**: View, edit, and create Kotlin and Python automation scripts.
- **Simulated Execution**: Run scripts in an isolated sandbox with a terminal console and live timestamped logs.

### 6. Project & Sprint Management
- **Workspaces**: Manage tasks, story points, priority matrices, and assigned AI agents.
- **AI Sprint Generator**: Automatically break high-level project goals into actionable engineering tasks using Gemini.
- **Room SQLite Persistence**: Offline-first storage for projects, tasks, code files, workflows, and action execution audits.

---

## Hands-Free Voice Commands & Routines Reference

| Spoken Phrase / Trigger | Category | Action Dispatched | Description |
|---|---|---|---|
| `"Go Home"`, `"Home Screen"` | Navigation | `ActionType.GO_HOME` | Dispatches Android `GLOBAL_ACTION_HOME` to return to launcher |
| `"Go Back"`, `"Previous"` | Navigation | `ActionType.GO_BACK` | Dispatches Android `GLOBAL_ACTION_BACK` |
| `"Minimize All"`, `"Show Recents"` | Navigation | `ActionType.MINIMIZE_ALL` | Dispatches Android `GLOBAL_ACTION_RECENTS` for app switcher |
| `"Swipe Up"`, `"Scroll Down"` | Gestures | `ActionType.SWIPE_UP` | Dispatches upward swipe gesture (y: 1500 -> 500) |
| `"Swipe Down"`, `"Scroll Up"` | Gestures | `ActionType.SWIPE_DOWN` | Dispatches downward swipe gesture (y: 500 -> 1500) |
| `"Swipe Left"` | Gestures | `ActionType.SWIPE_LEFT` | Dispatches horizontal swipe left gesture |
| `"Swipe Right"` | Gestures | `ActionType.SWIPE_RIGHT` | Dispatches horizontal swipe right gesture |
| `"Tap Center"` | Gestures | `ActionType.TAP` | Dispatches touch at viewport center (x: 540, y: 960) |
| `"Open Notifications"` | System | `ActionType.NOTIFICATIONS` | Expands Android notification shade |
| `"Take Screenshot"`, `"Snip"` | System | `ActionType.TAKE_SCREENSHOT` | Triggers system screenshot capture |
| `"Run AI Step"`, `"Analyze Screen"` | AI Automation | `MarinaAgentBrain.decideNextAction` | Executes autonomous Gemini reasoning and dispatches action |
| `"Scan Nodes"`, `"Inspect Screen"` | AI Automation | `DeviceActionController.capture` | Traverses accessibility tree and updates live nodes |
| `"Launch Overlay"`, `"Start Overlay"` | Overlay | `DeviceActionController.startOverlay` | Opens floating WindowManager control HUD |
| `"Close Overlay"`, `"Stop HUD"` | Overlay | `DeviceActionController.stopOverlay` | Dismisses floating WindowManager control HUD |
| `"Run GitHub Routine"` | Routines | Scenario: `github_search` | Runs simulated GitHub repository search automation |
| `"Run AutoJS Routine"` | Routines | Scenario: `autojs_search` | Runs AutoJS UI automation test sequence |
| `"Run Recents Routine"` | Routines | Scenario: `system_recents` | Runs task recents and cleanup routine |
| `"Run Sandbox Script"`, `"Execute Code"` | Sandbox | `runSandboxCode` | Executes current active script in sandbox console |

---

## Permissions & Device Setup

To enable device control and hands-free voice recognition, Marina AI requires the following permissions:

| Permission | Purpose | Setup Method |
|---|---|---|
| `RECORD_AUDIO` | Speech-to-text recognition for voice routines | Runtime prompt on microphone click |
| `SYSTEM_ALERT_WINDOW` | Floating WindowManager overlay HUD over apps | Granted in Settings > "Display over other apps" |
| `BIND_ACCESSIBILITY_SERVICE` | Live node inspection & rootless gesture dispatch | Granted in Settings > Accessibility > Installed Apps > Marina AI |
| `FOREGROUND_SERVICE` | Keeps overlay service active in background | Declared in Manifest (`specialUse`) |
| `VIBRATE` | Tactile haptic feedback on action execution | Normal install-time permission |

The in-app **Overlay/Access** screen provides a dedicated 2-step setup walkthrough with real-time status badges (`ACTIVE` / `PENDING`) and diagnostic action testers.

---

## Architecture & Codebase Map

```
app/src/main/java/com/example/
├── MainActivity.kt                      # Main activity entry point
├── ai/
│   ├── GeminiApiClient.kt             # Gemini 2.0 Flash / 1.5 Pro REST Client
│   ├── MarinaAgentBrain.kt             # Autonomous reasoning engine & Action Plan dispatcher
│   └── MarinaAiEngine.kt               # Sprint & Macro generator
├── data/
│   ├── local/
│   │   ├── MarinaDatabase.kt           # Room Database definition
│   │   ├── MarinaRepository.kt         # Data repository & initial seeding
│   │   └── ProjectDao.kt               # Room DAOs for projects, tasks, workflows, logs
│   └── model/
│       └── Entities.kt                 # Room entities & ActionType enum definitions
├── service/
│   ├── DeviceActionController.kt       # Central state hub for actions, nodes, and overlay
│   ├── MarinaAccessibilityService.kt   # AccessibilityService: node hierarchy & gestures
│   └── MarinaOverlayService.kt         # WindowManager floating HUD service
├── ui/
│   ├── MarinaViewModel.kt              # Central ViewModel managing state, voice, and actions
│   ├── components/
│   │   └── CommonComponents.kt         # TopBar with mic badge, priority tags, cards
│   ├── screens/
│   │   ├── AccessibilityOverlayScreen.kt # 2-step permission guide & service diagnostics
│   │   ├── CodingSandboxScreen.kt      # Code editor & simulated script runner
│   │   ├── LiveDeviceControllerScreen.kt# Manual controller & visual touch canvas
│   │   ├── MarinaAgentBrainScreen.kt   # Autonomous AI agent dashboard
│   │   ├── MarinaMainScreen.kt         # Main container & bottom navigation
│   │   ├── ProjectManagementScreen.kt  # Kanban board & task manager
│   │   └── VoiceAutomationScreen.kt    # Hands-free speech-to-text controller & routine library
│   └── theme/
│       ├── Color.kt                    # Cyberpunk dark color palette
│       ├── Theme.kt                    # Material 3 dark theme
│       └── Type.kt                     # Typography definitions
└── voice/
    └── VoiceCommandManager.kt          # SpeechRecognizer lifecycle, RMS dB & routine matcher
```

---

## Design System

Marina AI adopts a **Cyber-Futuristic Dark Theme**:
- **Background Canvas**: Deep Void Obsidian (`#090D16`) with subtle gradient headers (`#0F172A`).
- **Primary Neon Accent**: Indigo / Electric Blue (`#6366F1` / `#4F46E5`).
- **Secondary Neon Accent**: Cyber Cyan (`#38BDF8`).
- **Tertiary Accent**: Emerald Mint (`#34D399`) for verified status badges.
- **Terminal Console**: Jet Black (`#050811`) with high-contrast Monospace typography (`#22D3EE` / `#4ADE80`).

---

## Building and Running

1. **Prerequisites**: Android SDK 35+, Kotlin 2.0+, Gradle 8.9+.
2. **Compile Project**:
   ```bash
   ./gradlew assembleDebug
   ```
3. **Run Unit Tests**:
   ```bash
   ./gradlew :app:testDebugUnitTest
   ```
4. **On-Device Launch**:
   - Open Marina AI.
   - Navigate to **Overlay** tab and enable "Display over other apps" and "Accessibility Service".
   - Switch to **Voice AI** tab, allow Microphone access, and speak any supported routine phrase (e.g. *"Go Home"*, *"Run AI Step"*).

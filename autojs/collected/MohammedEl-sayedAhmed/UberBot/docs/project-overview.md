# UberBot - Project Overview

## Purpose

UberBot is an automated Uber shuttle reservation bot for Android. It runs on a Xiaomi 15T Pro (MIUI 15 / HyperOS) and automates the weekly cycle of booking, managing, and cancelling Uber shuttle rides using Tasker for scheduling and Auto.js Pro for UI automation. No root access is required -- all interaction happens through the Android Accessibility Service.

## Tech Stack

| Component | Role |
|-----------|------|
| **Auto.js Pro** | JavaScript-based UI automation engine (ES5 runtime on device) |
| **Tasker** | Android task scheduler -- triggers automation at specific times |
| **AutoNotification** | Rich notification management (action buttons, callbacks to Tasker) |
| **Node.js** | Test runner on dev machine (Auto.js runtime unavailable off-device) |
| **Android Accessibility Service** | Reads and interacts with Uber app UI elements |

## Architecture Overview

UberBot follows an **event-driven dispatcher** pattern:

1. **Tasker profiles** fire at scheduled times (e.g., Wednesday booking, evening reminders, Saturday check-in).
2. Tasker sets the `UBOT_ACTION` variable and launches `autojs/main.js`.
3. `main.js` reads the action and dispatches to the appropriate handler module.
4. Modules execute the action (book rides, build notifications, update state).
5. Results are written to `state.json`; Tasker reads state for follow-up actions.

```
Tasker (schedule/trigger)
    --> Auto.js main.js (dispatcher)
        --> Module (booking, notifications, ride-check, etc.)
            --> state.json (persistent state)
            --> Tasker reads state --> AutoNotification (user-facing)
```

## Key Features

| Feature | Description |
|---------|-------------|
| **Weekly booking** | Every Wednesday, automatically books shuttle rides for the upcoming workweek (Sun-Thu) |
| **Evening reminders** | Nightly Keep/Cancel notification for the next day's ride |
| **Saturday check-in** | Weekly summary notification with Keep All / Cancel All options |
| **Cancellation detection** | Opens Uber app to verify booking status and detects ride cancellations |
| **Network retry** | Retries failed operations every 2 minutes for up to 30 minutes |
| **Pre-booking permission** | Asks user for Proceed/Skip confirmation before starting the booking cycle |
| **Slot fallback** | If preferred time slot is full, books the earliest available slot |
| **Error recovery** | Kills and restarts Uber app on failure, with attempt counter and manual booking alert |

## Repository Structure

```
UberBot/
├── autojs/              # Auto.js Pro scripts (core automation logic)
│   ├── main.js          # Entry point and action dispatcher
│   ├── config.js        # Configuration bridge (Tasker globals + JSON file)
│   ├── booking.js       # Booking flow orchestration
│   ├── notifications.js # Notification payload builder
│   ├── retry.js         # Network retry logic
│   ├── ride-check.js    # Uber ride cancellation detection
│   ├── state.js         # Persistent state management (state.json)
│   ├── log.js           # File-based logging with 14-day rotation
│   ├── ui-verify.js     # UI element verification (ID + text fallback)
│   ├── ui-elements.js   # Central UI element map
│   ├── slot-selector.js # Slot selection (preferred + fallback)
│   ├── recovery.js      # Error recovery (kill app + restart)
│   ├── tests/           # Node.js test files (newer modules)
│   └── test-*.js        # Node.js test files (older modules)
├── tasker/
│   ├── profiles/        # Time-based triggers (XML)
│   └── tasks/           # Task definitions (XML)
├── docs/                # Project documentation
├── logs/                # Auto-generated daily log files
├── scripts/             # Utility scripts (sync-docs.sh)
└── README.md            # Device setup and troubleshooting guide
```

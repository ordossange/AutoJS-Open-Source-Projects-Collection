# Source Tree Analysis

Annotated directory tree for UberBot. Entry points are marked with arrows.

## Directory Tree

```
UberBot/
├── README.md                              # Device setup guide, prerequisites, troubleshooting
│
├── autojs/                                # Core automation logic (deployed to /sdcard/Scripts/autojs/)
│   ├── main.js                        --> # ENTRY POINT: dispatcher called by Tasker
│   ├── config.js                          # Configuration bridge: reads ubot-config.json + Tasker globals
│   ├── booking.js                         # Core booking flow: opens Uber, selects slots, confirms
│   ├── slot-selector.js                   # Slot selection logic: preferred time + fallback to earliest
│   ├── ui-verify.js                       # UI element verification: resource ID first, text fallback
│   ├── ui-elements.js                     # Central UI element map: IDs + text selectors (data only)
│   ├── recovery.js                        # Error recovery: kill Uber app, restart flow, attempt counter
│   ├── retry.js                           # Network retry: 2min intervals, 30min window (15 attempts)
│   ├── notifications.js                   # Notification payload builder (writes to state.json)
│   ├── ride-check.js                      # Ride cancellation detection: opens Uber, verifies bookings
│   ├── state.js                           # State persistence: reads/writes state.json atomically
│   ├── log.js                             # File-based logging: daily rotation, 14-day retention
│   │
│   ├── tests/                             # Newer module tests (run via Node.js)
│   │   ├── notifications.test.js          # Tests for notification payload builder
│   │   ├── retry.test.js                  # Tests for retry logic
│   │   └── ride-check.test.js             # Tests for ride cancellation detection
│   │
│   ├── test-booking.js                    # Older test: booking module
│   ├── test-booking-week.js               # Older test: full week booking cycle
│   ├── test-config.js                     # Older test: config module
│   ├── test-log.js                        # Older test: logging module
│   ├── test-main.js                       # Older test: main dispatcher
│   ├── test-recovery.js                   # Older test: recovery module
│   ├── test-slot-selector.js              # Older test: slot selection
│   ├── test-state.js                      # Older test: state persistence
│   ├── test-ui-elements.js                # Older test: UI element map
│   └── test-ui-verify.js                  # Older test: UI verification
│
├── tasker/                                # Tasker automation profiles and tasks (XML exports)
│   ├── profiles/                          # Time-based triggers
│   │   ├── wednesday-booking.prf.xml  --> # ENTRY POINT: triggers weekly booking on Wednesday
│   │   ├── evening-reminder.prf.xml       # Daily evening Keep/Cancel reminder trigger
│   │   ├── saturday-checkin.prf.xml       # Saturday weekly summary trigger
│   │   ├── notification-actions.prf.xml   # Handles user button taps (Keep/Cancel/Proceed/Skip)
│   │   └── ride-check.prf.xml            # Triggers ride cancellation detection
│   │
│   └── tasks/                             # Task definitions (executed by profiles)
│       ├── run-booking.tsk.xml            # Launches Auto.js with action="book"
│       ├── send-reminder.tsk.xml          # Sends evening reminder notification
│       ├── send-checkin.tsk.xml           # Sends Saturday check-in notification
│       ├── handle-keep.tsk.xml            # Processes "Keep" button tap
│       ├── handle-cancel.tsk.xml          # Processes "Cancel" single day
│       ├── handle-cancel-all.tsk.xml      # Processes "Cancel All" for the week
│       ├── handle-proceed.tsk.xml         # Processes "Proceed" (pre-booking permission)
│       ├── handle-skip.tsk.xml            # Processes "Skip" (skip weekly booking)
│       └── run-ride-check.tsk.xml         # Launches Auto.js with action="ridecheck"
│
├── docs/                                  # Project documentation
│   ├── architecture/                      # Architecture docs (subdirectory)
│   ├── requirements/                      # Requirements docs (subdirectory)
│   └── sprints/                           # Sprint planning docs (subdirectory)
│
├── logs/                                  # Auto-generated log files (not committed)
│   └── booking-YYYY-MM-DD.log             # Daily log files, 14-day auto-rotation
│
├── scripts/                               # Utility scripts
│   └── sync-docs.sh                       # Syncs documentation files
│
└── src/                                   # (Currently empty, reserved for future use)
```

## Grouping Summary

| Group | Directory | Purpose |
|-------|-----------|---------|
| **Core logic** | `autojs/` | All automation modules -- booking, UI interaction, state, notifications, retry, recovery |
| **Scheduling** | `tasker/profiles/` | Time-based triggers that start automation flows |
| **Routing** | `tasker/tasks/` | Task definitions that bridge Tasker events to Auto.js actions |
| **Testing** | `autojs/tests/`, `autojs/test-*.js` | Node.js-based tests for all modules |
| **Documentation** | `docs/` | Architecture, requirements, and sprint planning |
| **Logs** | `logs/` | Runtime log files (auto-generated, auto-rotated) |
| **Scripts** | `scripts/` | Dev/ops utility scripts |

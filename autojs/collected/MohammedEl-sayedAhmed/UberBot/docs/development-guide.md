# Development Guide

## Prerequisites

### On Development Machine

| Tool | Purpose |
|------|---------|
| **Node.js** | Runs tests locally (Auto.js runtime is not available off-device) |
| **Git** | Version control |
| **Text editor** | Edit Auto.js scripts and Tasker XML |

### On Device (Xiaomi 15T Pro)

| App | Purpose |
|-----|---------|
| **Uber** | Target app (must be installed and logged in) |
| **Tasker** | Scheduling engine and notification routing |
| **Auto.js Pro** | JavaScript UI automation via Accessibility Service |
| **AutoNotification** | Rich notifications with action buttons and callbacks |

See `README.md` for full device setup instructions (battery whitelisting, autostart, accessibility service, etc.).

## Running Tests

Tests run via Node.js on the development machine. Auto.js modules use a dual-environment abstraction -- they detect whether they are running in Auto.js or Node.js and use the appropriate APIs.

### Newer tests (in `autojs/tests/`)

```bash
node autojs/tests/notifications.test.js
node autojs/tests/retry.test.js
node autojs/tests/ride-check.test.js
```

### Older module tests (in `autojs/`)

```bash
node autojs/test-config.js
node autojs/test-log.js
node autojs/test-state.js
node autojs/test-booking.js
node autojs/test-booking-week.js
node autojs/test-main.js
node autojs/test-recovery.js
node autojs/test-slot-selector.js
node autojs/test-ui-elements.js
node autojs/test-ui-verify.js
```

### Run all tests

There is no unified test runner. Run each test file individually.

## Project Conventions

### JavaScript Style

- **ES5 only** -- Auto.js Pro runtime does not support ES6+ features (no `let`, `const`, arrow functions, template literals, destructuring, etc.)
- **CommonJS `require()`** for module imports
- **`module.exports`** for module exports (plain objects or functions, no classes)

### Naming Conventions

| Element | Convention | Example |
|---------|-----------|---------|
| Files | `kebab-case.js` | `ui-verify.js`, `slot-selector.js` |
| Functions | `camelCase` | `findElement()`, `bookSlot()` |
| Variables | `camelCase` | `retryCount`, `bookingState` |
| Constants | `UPPER_SNAKE_CASE` | `MAX_RETRIES`, `RETRY_INTERVAL_MS` |
| Tasker globals | `UBOT_` prefix + `UPPER_SNAKE_CASE` | `UBOT_ACTION`, `UBOT_GO_TIME` |

### Result Pattern

All fallible functions return a result object instead of throwing:

```javascript
function doSomething() {
    try {
        // ... logic ...
        return { success: true, data: result };
    } catch (e) {
        logger.log("ERROR", "module", "what failed: " + e.message);
        return { success: false, error: e.message };
    }
}
```

Callers check `result.success` and decide whether to retry, notify, or abort. Exceptions never cross module boundaries.

### Logging

Use the `log.js` module. Never use `console.log()` in production code.

```javascript
var logger = require("./log.js");
logger.log("INFO", "myModule", "Description of what happened");
```

Format: `[2026-03-26 08:00:15] [INFO] [myModule] Description of what happened`

Levels: `INFO` (normal flow), `WARN` (fallback triggered), `ERROR` (failure, notification sent).

## Deploying to Device

1. Copy the `autojs/` directory contents to `/sdcard/Scripts/autojs/` on the device.
2. Do **not** deploy test files (`test-*.js`, `tests/`) to the device.
3. Open Auto.js Pro and verify scripts are visible.
4. Import Tasker profiles and tasks from the `tasker/` directory.

### Configuration File

The bot reads `/sdcard/Scripts/autojs/ubot-config.json` on the device. If missing, it uses defaults.

```json
{
    "workingDays": ["Sun", "Mon", "Tue", "Wed", "Thu"],
    "goTime": "08:00",
    "returnTime": "17:00",
    "pickupStop": "",
    "dropoffStop": "",
    "eveningReminderTime": "21:00",
    "morningDismissTime": "06:00",
    "saturdayCheckinTime": "10:00",
    "saturdayDismissTime": "23:59",
    "rideCheckEnabled": true
}
```

| Field | Description |
|-------|-------------|
| `workingDays` | Days the shuttle runs (day abbreviations) |
| `goTime` | Morning departure time (HH:MM) |
| `returnTime` | Evening return time (HH:MM) |
| `pickupStop` | Pickup stop name (empty = default) |
| `dropoffStop` | Dropoff stop name (empty = default) |
| `eveningReminderTime` | When to send Keep/Cancel reminder |
| `morningDismissTime` | When unanswered reminders auto-dismiss |
| `saturdayCheckinTime` | When Saturday check-in fires |
| `saturdayDismissTime` | When Saturday check-in auto-dismisses |
| `rideCheckEnabled` | Whether ride cancellation detection is active |

## How Tasker and Auto.js Interact

### Tasker to Auto.js

1. A Tasker **profile** fires based on a time trigger or notification event.
2. The associated **task** sets the `UBOT_ACTION` global variable to the desired action string.
3. The task launches Auto.js via shell command, running `main.js`.
4. `main.js` reads the action from `config.js` (which reads Tasker globals) and dispatches accordingly.

### Auto.js to Tasker

1. Auto.js modules write results to `state.json` via `state.js`.
2. Notification payloads are placed in the `pendingNotification` field of state.
3. Tasker reads `state.json` after Auto.js finishes.
4. Tasker sends notifications through AutoNotification based on the payload.

### Notification button callbacks

1. AutoNotification fires an event when the user taps a button (Keep, Cancel, Proceed, Skip, etc.).
2. The `notification-actions.prf.xml` profile intercepts these events.
3. Tasker routes to the appropriate `handle-*.tsk.xml` task.
4. The task sets `UBOT_ACTION` and re-launches `main.js` for state updates.

## Adding a New Action

1. **Define the action string** -- add it to `RECOGNIZED_ACTIONS` in `main.js`.
2. **Create the handler** -- write a handler function in `main.js` (for simple actions) or a new module (for complex logic).
3. **Add dispatch case** -- add a `case` in the `dispatch()` switch in `main.js`.
4. **Create Tasker task** -- create a new `.tsk.xml` in `tasker/tasks/` that sets `UBOT_ACTION` to your action string and launches `main.js`.
5. **Create Tasker profile** (if needed) -- create a `.prf.xml` in `tasker/profiles/` with the appropriate trigger.
6. **Write tests** -- create a test file in `autojs/tests/` and run via Node.js.
7. **Follow conventions** -- use the result pattern, log all significant actions, define UI elements in `ui-elements.js` if interacting with the Uber app.

## Adding a New Module

1. Create `autojs/your-module.js` using `kebab-case` naming.
2. Follow the standard module structure:
   ```javascript
   var logger = require("./log.js");
   var MODULE_NAME = "your-module";

   function doWork() {
       logger.log("INFO", MODULE_NAME, "Starting work");
       // ... logic ...
       return { success: true, data: result };
   }

   module.exports = { doWork: doWork };
   ```
3. Import in `main.js` if it needs to be dispatched.
4. Write tests in `autojs/tests/your-module.test.js`.

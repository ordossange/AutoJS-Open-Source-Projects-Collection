# Architecture

## Dispatcher Pattern

UberBot uses a central dispatcher architecture. Tasker triggers set an action variable, then launch `autojs/main.js`. The dispatcher reads the action and routes to the appropriate handler function or module.

**Recognized actions:**
`book`, `remind`, `checkin`, `evening_reminder`, `cancel_tomorrow`, `clear_pending`, `saturday_checkin`, `cancel_all`, `keep_all`, `ridecheck`, `prebooking_permission`, `log_proceed`, `handle_skip`

## Module Dependency Graph

```
main.js (dispatcher)
├── config.js ──── log.js
├── log.js
├── notifications.js
│   ├── log.js
│   ├── state.js ──── log.js
│   └── config.js
├── state.js ──── log.js
└── ride-check.js
    ├── log.js
    ├── config.js
    ├── state.js
    ├── notifications.js
    └── ui-verify.js ──── log.js, ui-elements.js

booking.js (booking flow)
├── ui-verify.js ──── log.js, ui-elements.js
├── slot-selector.js ──── log.js
├── retry.js ──── log.js, notifications.js
├── recovery.js ──── log.js
├── state.js
└── notifications.js

ui-elements.js (pure data, no dependencies)
```

## All Modules

| Module | File | Purpose |
|--------|------|---------|
| Config | `config.js` | Reads `ubot-config.json`, validates settings, provides defaults |
| Logger | `log.js` | File-based logging with `[timestamp] [level] [module] message` format, 14-day rotation |
| State | `state.js` | Atomic read/write of `state.json` for booking status, retry counts, pending notifications |
| UI Verify | `ui-verify.js` | Verifies UI elements exist before interaction; resource ID first, text fallback |
| UI Elements | `ui-elements.js` | Pure data map of Uber app UI elements (IDs + text selectors) |
| Recovery | `recovery.js` | Kills Uber app and restarts booking flow; tracks attempt count (max 3) |
| Slot Selector | `slot-selector.js` | Picks preferred time slot or falls back to earliest available |
| Booking | `booking.js` | Full booking flow: open Uber, navigate, select slots, confirm for all workdays |
| Notifications | `notifications.js` | Builds notification payloads (success/action/error) and writes to state for Tasker |
| Retry | `retry.js` | Wraps operations with 2-minute retry intervals, 30-minute window (15 max attempts) |
| Ride Check | `ride-check.js` | Opens Uber app to verify booking status, detects cancellations, updates state |
| Main | `main.js` | Entry point and action dispatcher; no business logic |

## Data Flow

### Wednesday Booking Flow

```
1. Tasker profile (wednesday-booking.prf.xml) fires
2. Tasker task (run-booking.tsk.xml) sets UBOT_ACTION = "prebooking_permission"
3. main.js dispatches --> builds pre-booking notification
4. User taps "Proceed" or timeout expires
5. Tasker sets UBOT_ACTION = "book"
6. main.js dispatches --> booking.js
7. booking.js:
   a. Opens Uber app
   b. Navigates to shuttle screen
   c. For each workday:
      - ui-verify.js checks elements before every tap
      - slot-selector.js picks preferred or fallback slot
      - retry.js wraps network operations
      - recovery.js handles failures (kill + restart)
   d. Writes results to state.json via state.js
   e. Logs progress via log.js
8. Tasker reads state.json
9. Tasker sends booking confirmation via AutoNotification
```

### Evening Reminder Flow

```
1. Tasker profile (evening-reminder.prf.xml) fires nightly
2. Tasker task (send-reminder.tsk.xml) sets UBOT_ACTION = "evening_reminder"
3. main.js dispatches --> handleEveningReminder()
4. Reads state.json to check if tomorrow is a booked workday
5. If booked: builds Keep/Cancel notification payload
6. Writes notification to state.json
7. Tasker sends notification via AutoNotification
8. User taps "Keep" or "Cancel" (or ignores = keep)
9. Tasker intercepts button tap --> sets appropriate action
10. main.js dispatches --> handleCancelTomorrow() or no-op for keep
```

### Saturday Check-in Flow

```
1. Tasker profile (saturday-checkin.prf.xml) fires on Saturday
2. Tasker task (send-checkin.tsk.xml) sets UBOT_ACTION = "saturday_checkin"
3. main.js dispatches --> handleSaturdayCheckin()
4. Reads state.json for all booked days
5. Builds summary notification with Keep All / Cancel All buttons
6. User taps action or ignores (ignore = keep all)
7. If "Cancel All": main.js dispatches --> handleCancelAll()
```

### Ride Check Flow

```
1. Tasker profile (ride-check.prf.xml) fires periodically
2. Tasker task (run-ride-check.tsk.xml) sets UBOT_ACTION = "ridecheck"
3. main.js dispatches --> ride-check.js checkRideStatus()
4. Opens Uber app, navigates to bookings
5. For each booked day: verifies ride still exists
6. If cancellation detected: updates state.json, queues alert notification
```

## State Management

All runtime state lives in `autojs/state.json`, managed exclusively by `state.js`.

**State structure:**
```json
{
    "lastBookingDate": "2026-03-26",
    "lastBookingResult": "success",
    "currentWeek": {
        "Sun": { "go": { "time": "08:00" }, "return": { "time": "17:00" }, "status": "booked" },
        "Mon": { "go": { "time": "08:00" }, "return": { "time": "17:00" }, "status": "booked" }
    },
    "retryState": {
        "attemptCount": 0,
        "lastAttempt": null,
        "failedStep": null
    },
    "pendingNotification": null
}
```

**Key rules:**
- Only `state.js` reads/writes the file directly
- Writes are atomic (write to temp file, then rename)
- If corrupted, state resets to defaults and saves a `.bak` backup
- Dual-environment I/O: uses Auto.js `files` API on device, Node.js `fs` in tests

## Notification System

Notifications are built as payload objects by `notifications.js` and written to `state.json` via the `pendingNotification` field. Tasker reads this field and sends the notification through AutoNotification.

**Notification types:**

| Type | Title | Use Case |
|------|-------|----------|
| Success | "UberBot" | Booking confirmation, cancellation confirmation |
| Action Required | "UberBot" | Evening Keep/Cancel, Saturday Keep All/Cancel All, Pre-booking Proceed/Skip |
| Error | "UberBot - Action Needed" | Booking failure, manual booking needed |

**Color coding:**
- Green (`#4CAF50`) -- success
- Blue (`#2196F3`) -- informational
- Amber (`#FFC107`) -- action required
- Red (`#F44336`) -- error/alert

## Tasker Profiles

| Profile | Trigger | Task | Action |
|---------|---------|------|--------|
| `wednesday-booking.prf.xml` | Wednesday, scheduled time | `run-booking.tsk.xml` | Books shuttle for the week |
| `evening-reminder.prf.xml` | Daily evening | `send-reminder.tsk.xml` | Sends Keep/Cancel for tomorrow |
| `saturday-checkin.prf.xml` | Saturday | `send-checkin.tsk.xml` | Sends weekly summary |
| `notification-actions.prf.xml` | Button tap events | Various handle-*.tsk.xml | Routes user notification responses |
| `ride-check.prf.xml` | Periodic | `run-ride-check.tsk.xml` | Checks for Uber-side cancellations |

## Tasker Tasks

| Task | Purpose |
|------|---------|
| `run-booking.tsk.xml` | Launches Auto.js main.js with book action |
| `send-reminder.tsk.xml` | Sends evening reminder notification |
| `send-checkin.tsk.xml` | Sends Saturday check-in notification |
| `handle-keep.tsk.xml` | Processes "Keep" response |
| `handle-cancel.tsk.xml` | Cancels single day |
| `handle-cancel-all.tsk.xml` | Cancels all week days |
| `handle-proceed.tsk.xml` | Processes "Proceed" (pre-booking) |
| `handle-skip.tsk.xml` | Processes "Skip" (skip booking) |
| `run-ride-check.tsk.xml` | Launches ride cancellation check |

## Cross-Cutting Concerns

| Concern | Implementation |
|---------|---------------|
| **Logging** | All modules use `log.js`. Format: `[timestamp] [level] [module] message`. Levels: INFO, WARN, ERROR. |
| **Error handling** | All fallible functions return `{ success: boolean, data/error }`. No exceptions cross module boundaries. |
| **UI safety** | Every UI tap goes through `ui-verify.js`. Verification uses resource ID first, text match as fallback. Abort on both failing. |
| **Background survival** | MIUI battery whitelisting, autostart, app lock for Tasker + Auto.js + AutoNotification. |

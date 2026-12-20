# Automate (LlamaLab) Setup Guide

This guide walks through creating each Automate flow that replaces the Tasker profiles. All flows follow the same pattern: trigger on schedule, write action to file, run Autox.js script, read result from state.json, send notification if needed.

---

## Prerequisites

- **Automate** app installed (free from Play Store)
- **Autox.js** installed and Accessibility Service enabled
- Scripts deployed to `/sdcard/Scripts/autojs/`
- MIUI whitelisting complete for both apps (see README)

---

## Shared Pattern: How Automate Talks to Autox.js

Every flow uses this 3-step bridge:

1. **Write action file** — Automate writes `{"action":"<name>"}` to `/sdcard/Scripts/autojs/ubot-action.json`
2. **Run script** — Automate executes Autox.js via shell: `am broadcast -a org.autojs.autojs.action.RUN_SCRIPT --es path "/sdcard/Scripts/autojs/main.js" -n org.autojs.autoxjs.v6/.external.open.RunIntentActivity`
3. **Read result** — Automate waits, then reads `/sdcard/Scripts/autojs/state.json` for pending notifications

> **Note:** The exact Autox.js package name and intent may vary by version. Check your installed Autox.js package name in Android Settings > Apps. Common alternatives: `org.autojs.autoxjs`, `com.stardust.autojs`.

---

## Flow 1: Evening Reminder (Sun-Wed at 21:00)

**Purpose:** Ask user to keep or cancel tomorrow's shuttle booking.

### Blocks:

1. **Date/Time trigger**
   - Days: Sunday, Monday, Tuesday, Wednesday
   - Time: 21:00

2. **File write** (action file)
   - Path: `/sdcard/Scripts/autojs/ubot-action.json`
   - Content: `{"action":"evening_reminder"}`

3. **Shell command** (run Autox.js)
   - Command: see "Shared Pattern" above

4. **Delay** — 5 seconds

5. **File read** — `/sdcard/Scripts/autojs/state.json` into variable `state`

6. **Expression** — Extract: `JSON.parse(state).pendingNotification`
   - If null/missing: **Stop** (tomorrow not a workday, no reminder needed)

7. **Notification action** (the key block)
   - Title: extracted from `pendingNotification.title`
   - Text: extracted from `pendingNotification.body`
   - Button 1: "Keep This Booking"
   - Button 2: "Cancel Tomorrow's Ride"
   - Timeout: 32400 seconds (9 hours, auto-dismiss by morning)

8. **Branch on button pressed:**
   - Button 1 (Keep): **Stop** (no action needed, booking stands)
   - Button 2 (Cancel): Continue to step 9
   - Timeout: **Stop** (defaults to keep)

9. **File write** — `{"action":"cancel_tomorrow"}` to action file

10. **Shell command** — run Autox.js

11. **Delay** — 5 seconds

12. **File read** — state.json, extract confirmation

13. **Notification show** — "Cancelled tomorrow's shuttle." (green, silent, auto-dismiss 1hr)

14. **Shell command** — Clear pending: write `{"action":"clear_pending"}` and run script

---

## Flow 2: Saturday Check-In (Saturday at 10:00)

**Purpose:** Let user confirm or cancel all next week's bookings.

### Blocks:

1. **Date/Time trigger**
   - Day: Saturday
   - Time: 10:00

2. **File write** — `{"action":"saturday_checkin"}`

3. **Shell command** — run Autox.js

4. **Delay** — 5 seconds

5. **File read** — state.json, extract `pendingNotification`
   - If null: **Stop** (no bookings next week)

6. **Notification action**
   - Title/text from payload
   - Button 1: "Keep All Bookings"
   - Button 2: "Cancel All Next Week"
   - Timeout: 50340 seconds (rest of Saturday)

7. **Branch:**
   - Button 1 (Keep All): **Stop**
   - Button 2 (Cancel All): Continue
   - Timeout: **Stop** (defaults to keep)

8. **File write** — `{"action":"cancel_all"}`

9. **Shell command** — run Autox.js

10. **Delay** — 5 seconds

11. **Notification show** — "Cancelled all shuttles for next week." (green, silent)

12. **Clear pending** (same as Flow 1 step 14)

---

## Flow 3: Wednesday Booking (Wednesday at 09:50)

**Purpose:** Prompt for permission, then run weekly booking automation.

### Blocks:

1. **Date/Time trigger**
   - Day: Wednesday
   - Time: 09:50

2. **File write** — `{"action":"prebooking_permission"}`

3. **Shell command** — run Autox.js

4. **Delay** — 3 seconds

5. **File read** — state.json, extract `pendingNotification`

6. **Notification action**
   - Title/text from payload
   - Button 1: "Proceed With Booking"
   - Button 2: "Skip This Week"
   - Timeout: 300 seconds (5 minutes — defaults to proceed on timeout)

7. **Branch:**
   - Button 2 (Skip): Go to Skip handling (step 14)
   - Button 1 (Proceed) OR Timeout: Continue to booking (step 8)

8. **File write** — `{"action":"log_proceed"}`

9. **Shell command** — run Autox.js (logs permission granted)

10. **File write** — `{"action":"book"}`

11. **Shell command** — run Autox.js (starts booking flow)

12. **Poll loop** (max 20 iterations, 15s delay each):
    - Read state.json
    - Check if `lastBookingDate` matches today
    - If match: extract result, break loop
    - If no match: delay 15s, retry
    - After 20 attempts: set result to "timeout"

13. **Notification show** — Booking result summary. Go to **End**.

14. **(Skip branch)** File write — `{"action":"handle_skip"}`

15. **Shell command** — run Autox.js

16. **Delay** — 3 seconds

17. **Notification show** — "Skipped this week's booking." (green, silent)

---

## Flow 4: Ride Status Check (Sun-Thu at 06:00 and 16:00)

**Purpose:** Verify booked rides haven't been cancelled by Uber.

### Blocks:

1. **Date/Time trigger**
   - Days: Sunday-Thursday
   - Time: 06:00

2. **Date/Time trigger** (second trigger, same flow)
   - Days: Sunday-Thursday
   - Time: 16:00

3. **File read** — state.json
   - Check for `"status":"booked"` in `currentWeek`
   - If no booked rides: **Stop**

4. **File write** — `{"action":"ridecheck"}`

5. **Shell command** — run Autox.js

6. **Delay** — 45 seconds (Uber app navigation time)

7. **File read** — state.json, extract `pendingNotification`
   - If null: **Stop** (all rides confirmed)

8. **Notification show** — Cancellation alert (red, high priority, persistent, sound + vibration)

9. **Clear pending**

---

## Testing a Flow

Before enabling scheduled triggers, test each flow manually:

1. Open Automate
2. Open the flow
3. Tap the **Play** button
4. Watch the logs in Autox.js and check `/sdcard/Scripts/autojs/state.json`

You can also test the Autox.js scripts directly:

1. Open Autox.js
2. Navigate to `/sdcard/Scripts/autojs/`
3. Create a test action file: `{"action":"evening_reminder"}`
4. Run `main.js`
5. Check state.json for the pending notification

---

## Block Count Budget

Automate free tier allows 30 running blocks. Approximate usage:

| Flow | Estimated Blocks |
|------|-----------------|
| Evening Reminder | ~8 |
| Saturday Check-In | ~8 |
| Wednesday Booking | ~12 |
| Ride Status Check | ~6 |
| **Total** | **~34** |

> This is tight for the free tier. To stay under 30, combine the simpler flows (evening reminder + Saturday check-in) or simplify the Wednesday booking poll loop. Alternatively, Automate Premium is a one-time purchase that removes the limit.

---

## Troubleshooting

### Script doesn't run
- Verify Autox.js Accessibility Service is enabled
- Check the broadcast intent package name matches your Autox.js installation
- Try running the shell command manually in a terminal app

### No notification appears
- Check state.json has a `pendingNotification` field after script runs
- Verify Automate has notification permission
- Check Do Not Disturb settings

### Flow stops working after phone restart
- Enable Automate's "Run on system startup" option
- Verify Autox.js autostart is enabled in MIUI settings
- Re-check Accessibility Service for Autox.js

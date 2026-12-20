/**
 * notifications.js — Notification payload builder module
 *
 * Builds notification payloads for Automate delivery.
 * This module does NOT send notifications directly — it writes payloads
 * to state.json via the pendingNotification field, which Automate
 * reads and sends via its native notification blocks.
 */

var logger = require("./log.js");
var state = require("./state.js");
var config = require("./config.js");

var MODULE_NAME = "notifications";

// --- Channel constants (Task 1.1) ---
var CHANNEL_NAME = "UberBot";
var GROUP_TAG = "uberbot";

// --- Color tint constants (Task 1.2) ---
var TINT_GREEN = "#4CAF50";
var TINT_BLUE = "#2196F3";
var TINT_AMBER = "#FFC107";
var TINT_RED = "#F44336";

// --- Priority constants (Task 1.3) ---
var PRIORITY_LOW = 2;
var PRIORITY_DEFAULT = 3;
var PRIORITY_HIGH = 4;

// --- HTML/Markdown stripping (Task 4.1) ---
var HTML_TAG_REGEX = /<[^>]*>/g;
var MARKDOWN_BOLD_REGEX = /(\*\*|__)(.*?)\1/g;
var MARKDOWN_ITALIC_REGEX = /(\*|_)(.*?)\1/g;
var MARKDOWN_LINK_REGEX = /\[([^\]]*)\]\([^)]*\)/g;
var MARKDOWN_CODE_REGEX = /`([^`]*)`/g;
var MARKDOWN_HEADER_REGEX = /^#{1,6}\s+/gm;

function stripFormatting(text) {
    if (typeof text !== "string") { return ""; }
    var result = text;
    result = result.replace(HTML_TAG_REGEX, "");
    result = result.replace(MARKDOWN_BOLD_REGEX, "$2");
    result = result.replace(MARKDOWN_ITALIC_REGEX, "$2");
    result = result.replace(MARKDOWN_LINK_REGEX, "$1");
    result = result.replace(MARKDOWN_CODE_REGEX, "$1");
    result = result.replace(MARKDOWN_HEADER_REGEX, "");
    return result;
}

// --- Button label validation (Task 4.2) ---
var GENERIC_SINGLE_WORDS = ["ok", "yes", "no", "cancel", "dismiss", "close", "confirm", "delete", "remove", "submit", "accept", "reject", "done", "next", "back", "retry"];

function isGenericLabel(label) {
    if (typeof label !== "string") { return false; }
    var trimmed = label.trim().toLowerCase();
    return GENERIC_SINGLE_WORDS.indexOf(trimmed) !== -1;
}

// --- Core payload builder (Task 1.4) ---

/**
 * Build a notification payload object.
 * @param {object} options - Notification options
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildNotification(options) {
    try {
        if (!options || typeof options !== "object") {
            return { success: false, error: "Options must be an object" };
        }

        // Strip formatting from title and body (Task 4.1)
        var cleanTitle = stripFormatting(options.title || CHANNEL_NAME);
        var cleanBody = stripFormatting(options.body || "");

        // Validate button labels (Task 4.2)
        var buttons = [];
        if (Array.isArray(options.buttons)) {
            for (var i = 0; i < options.buttons.length; i++) {
                var btn = options.buttons[i];
                if (btn && btn.label) {
                    if (isGenericLabel(btn.label)) {
                        logger.log("WARN", MODULE_NAME, "Button label is a single generic word: '" + btn.label + "'. Use descriptive verb labels for accessibility.");
                    }
                    buttons.push({ label: String(btn.label), action: String(btn.action || "") });
                }
            }
        }

        // Build accessibility text (Task 4.3)
        var accessibilityParts = [cleanTitle, cleanBody];
        for (var j = 0; j < buttons.length; j++) {
            accessibilityParts.push(buttons[j].label);
        }
        var accessibilityText = accessibilityParts.filter(function (p) { return p && p.length > 0; }).join(". ");

        var payload = {
            title: cleanTitle,
            body: cleanBody,
            priority: (options.priority !== undefined && options.priority !== null) ? options.priority : PRIORITY_DEFAULT,
            tint: options.tint || TINT_GREEN,
            sound: options.sound === true,
            vibration: options.vibration === true,
            group: GROUP_TAG,
            buttons: buttons,
            autoClear: (options.autoClear !== undefined) ? options.autoClear : null,
            persistent: options.persistent === true,
            accessibilityText: accessibilityText
        };

        return { success: true, data: payload };
    } catch (e) {
        return { success: false, error: e.message };
    }
}

// --- Notification type functions (Task 2) ---

/**
 * Build a success notification payload.
 * Green tint, low priority, silent.
 * @param {string} title
 * @param {string} body
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function success(title, body) {
    return buildNotification({
        title: title,
        body: body,
        priority: PRIORITY_LOW,
        tint: TINT_GREEN,
        sound: false,
        vibration: false,
        autoClear: null
    });
}

/**
 * Build an action-required notification payload.
 * Blue tint, default priority, sound enabled, with buttons.
 * @param {string} title
 * @param {string} body
 * @param {Array} buttons - Array of { label, action }
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function actionRequired(title, body, buttons) {
    return buildNotification({
        title: title,
        body: body,
        priority: PRIORITY_DEFAULT,
        tint: TINT_BLUE,
        sound: true,
        vibration: false,
        buttons: buttons || []
    });
}

/**
 * Build an error notification payload.
 * Red tint, high priority, sound + vibration, persistent.
 * Title forced to "UberBot - Action Needed".
 * @param {string} title - Ignored; overridden to "UberBot - Action Needed"
 * @param {string} body
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function error(title, body) {
    var result = buildNotification({
        title: "UberBot - Action Needed",
        body: body,
        priority: PRIORITY_HIGH,
        tint: TINT_RED,
        sound: true,
        vibration: true,
        persistent: true
    });

    if (result.success) {
        result.data.notificationId = NOTIF_ID_ERROR;
    }

    return result;
}

/**
 * Build a cancellation notification payload.
 * Low priority, silent, auto-clears after 1 hour.
 * @param {string} title
 * @param {string} body
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function cancellation(title, body) {
    return buildNotification({
        title: title,
        body: body,
        priority: PRIORITY_LOW,
        tint: TINT_GREEN,
        sound: false,
        vibration: false,
        autoClear: 3600000
    });
}

// --- Notification ID constants (Story 5-1) ---
var NOTIF_ID_EVENING_REMINDER = 1001;
var NOTIF_ID_SATURDAY_CHECKIN = 1002;
var NOTIF_ID_BOOKING_CONFIRM  = 1003;
var NOTIF_ID_ERROR            = 1004;
var NOTIF_ID_PREBOOKING       = 4001;

// --- Booking confirmation builder (Story 3-2) ---

// Day abbreviations from config (centralized in Story 5-1)
var DAY_ABBREVS = config.DAY_ABBREVS;
var AUTO_CLEAR_4HR = 14400000;

// Full day names for notification messages (UX-DR2: conversational tone)
var DAY_FULL_NAMES = { Sun: "Sunday", Mon: "Monday", Tue: "Tuesday", Wed: "Wednesday", Thu: "Thursday" };

/**
 * Format a 24h time string (e.g. "08:00") to 12h (e.g. "8:00am").
 * Returns "?" for invalid input.
 */
function formatTime12h(time24) {
    if (typeof time24 !== "string" || time24.indexOf(":") === -1) { return "?"; }
    var parts = time24.split(":");
    var hour = parseInt(parts[0], 10);
    var minute = parts[1];
    if (isNaN(hour) || !minute) { return "?"; }
    var suffix = hour >= 12 ? "pm" : "am";
    if (hour === 0) { hour = 12; }
    else if (hour > 12) { hour = hour - 12; }
    return hour + ":" + minute + suffix;
}

/**
 * Generate a summary string from the week booking data.
 * Reads the actual state format from bookWeek(): currentWeek[day].go / .return
 * Each trip has: { time, status ("booked"|"fallback"), actualTime, preferredTime? }
 *
 * @param {object} currentWeek - Per-day booking details from state.json
 * @returns {string} Formatted summary
 */
function formatBookingSummary(currentWeek) {
    if (!currentWeek || typeof currentWeek !== "object") {
        return "";
    }

    // Collect booked days and detect fallbacks (both go and return trips)
    var bookedDays = [];
    var fallbackLines = [];
    var commonGoTime = null;
    var commonReturnTime = null;

    for (var i = 0; i < DAY_ABBREVS.length; i++) {
        var day = DAY_ABBREVS[i];
        var dayData = currentWeek[day];
        if (!dayData) { continue; }
        bookedDays.push(day);

        var fullName = DAY_FULL_NAMES[day] || day;

        // Check go trip
        var goTrip = dayData.go;
        if (goTrip && goTrip.status === "fallback" && goTrip.preferredTime) {
            fallbackLines.push("- " + fullName + ": " + formatTime12h(goTrip.preferredTime) + " full -- booked " + formatTime12h(goTrip.actualTime) + " instead.");
        } else if (goTrip) {
            if (!commonGoTime) { commonGoTime = goTrip.actualTime; }
        }

        // Check return trip
        var returnTrip = dayData["return"];
        if (returnTrip && returnTrip.status === "fallback" && returnTrip.preferredTime) {
            fallbackLines.push("- " + fullName + " return: " + formatTime12h(returnTrip.preferredTime) + " full -- booked " + formatTime12h(returnTrip.actualTime) + " instead.");
        } else if (returnTrip) {
            if (!commonReturnTime) { commonReturnTime = returnTrip.actualTime; }
        }
    }

    if (bookedDays.length === 0) {
        return "";
    }

    // Build day range string from actual booked days
    var dayRange = bookedDays.length > 1
        ? bookedDays[0] + "-" + bookedDays[bookedDays.length - 1]
        : bookedDays[0];

    // All-success path: dynamic message from actual data
    if (fallbackLines.length === 0) {
        var goStr = commonGoTime ? formatTime12h(commonGoTime) : "?";
        var retStr = commonReturnTime ? formatTime12h(commonReturnTime) : "";
        var msg = "Booked your week -- " + dayRange + ", " + goStr + " go";
        if (retStr) { msg += ", " + retStr + " return"; }
        msg += ".";
        return msg;
    }

    // Partial path: list fallback days
    var lines = ["Booked your week with changes:"];
    for (var j = 0; j < fallbackLines.length; j++) {
        lines.push(fallbackLines[j]);
    }

    // Summarize non-fallback days
    if (commonGoTime) {
        lines.push("All other days at " + formatTime12h(commonGoTime) + ".");
    }

    return lines.join("\n");
}

/**
 * Build a booking confirmation notification payload.
 * Accepts state with lastBookingResult ("success"|"partial") and currentWeek.
 * @param {object} bookingState - Object with lastBookingResult and currentWeek fields
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildBookingConfirmation(bookingState) {
    if (!bookingState || typeof bookingState !== "object") {
        return { success: false, error: "Booking state must be an object" };
    }

    var bookingResult = bookingState.lastBookingResult;
    var week = bookingState.currentWeek;

    if (bookingResult !== "success" && bookingResult !== "partial") {
        return { success: false, error: "Unexpected booking result: " + bookingResult };
    }

    var summaryText = formatBookingSummary(week);
    var tint = (bookingResult === "success") ? TINT_GREEN : TINT_AMBER;

    var result = buildNotification({
        title: CHANNEL_NAME,
        body: summaryText,
        priority: PRIORITY_LOW,
        tint: tint,
        sound: false,
        vibration: false,
        autoClear: AUTO_CLEAR_4HR
    });

    if (result.success) {
        result.data.notificationId = NOTIF_ID_BOOKING_CONFIRM;
    }

    return result;
}

// --- Evening reminder (Story 3-3) ---

// JS day-of-week (0=Sun) to workday abbreviation mapping
var JS_DAY_TO_ABBREV = ["Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"];

/**
 * Determine tomorrow's workday abbreviation.
 * Returns the day abbreviation if tomorrow is a workday (Sun-Thu), or null otherwise.
 * @param {Date} [now] - Optional Date for testing; defaults to current time
 * @returns {string|null} Day abbreviation (e.g., "Sun") or null
 */
function getTomorrowWorkday(now) {
    if (!now) { now = new Date(); }
    var tomorrow = new Date(now.getTime() + 86400000);
    var tomorrowDay = tomorrow.getDay(); // 0=Sun, 1=Mon, ..., 6=Sat
    var abbrev = JS_DAY_TO_ABBREV[tomorrowDay];

    // Workdays are Sun(0) through Thu(4)
    if (tomorrowDay >= 0 && tomorrowDay <= 4) {
        return abbrev;
    }
    return null;
}

/**
 * Calculate autoDismiss duration in ms from evening reminder time to morning dismiss time.
 * @param {string} morningTime - HH:MM format (e.g., "06:00")
 * @param {string} eveningTime - HH:MM format (e.g., "21:00")
 * @returns {number} Duration in milliseconds
 */
function calcAutoDismissMs(morningTime, eveningTime) {
    var mParts = morningTime.split(":");
    var eParts = eveningTime.split(":");
    var morningMinutes = parseInt(mParts[0], 10) * 60 + parseInt(mParts[1], 10);
    var eveningMinutes = parseInt(eParts[0], 10) * 60 + parseInt(eParts[1], 10);

    // Morning is next day, so add 24h if morning <= evening
    var diffMinutes = morningMinutes - eveningMinutes;
    if (diffMinutes <= 0) { diffMinutes += 1440; } // 24 * 60
    return diffMinutes * 60 * 1000;
}

/**
 * Build an evening reminder notification payload.
 * Blue tint, default priority, sound enabled, with Keep and Cancel buttons.
 * Auto-dismisses at configured morning time.
 *
 * @param {object} tomorrowBooking - Object with { day, goTime, returnTime, status }
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildEveningReminder(tomorrowBooking) {
    if (!tomorrowBooking || typeof tomorrowBooking !== "object") {
        return { success: false, error: "Tomorrow booking must be an object" };
    }

    var goTimeStr = formatTime12h(tomorrowBooking.goTime || "");
    var message = "Tomorrow shuttle " + goTimeStr + ". Keep?";

    // Calculate auto-dismiss from config
    var configResult = config.getConfig();
    var eveningTime = "21:00";
    var morningTime = "06:00";
    if (configResult.success) {
        eveningTime = configResult.data.eveningReminderTime || eveningTime;
        morningTime = configResult.data.morningDismissTime || morningTime;
    }
    var autoDismissMs = calcAutoDismissMs(morningTime, eveningTime);

    var buttons = [
        { label: "Keep This Booking", action: "uberbot_keep" },
        { label: "Cancel Tomorrow's Ride", action: "uberbot_cancel_tomorrow" }
    ];

    var result = buildNotification({
        title: CHANNEL_NAME,
        body: message,
        priority: PRIORITY_DEFAULT,
        tint: TINT_BLUE,
        sound: true,
        vibration: false,
        buttons: buttons,
        autoClear: autoDismissMs
    });

    if (result.success) {
        result.data.notificationId = NOTIF_ID_EVENING_REMINDER;
    }

    return result;
}

// --- Saturday weekly check-in (Story 3-4) ---

/**
 * Build a Saturday weekly check-in notification payload.
 * Summarizes next week's bookings and offers Keep All / Cancel All buttons.
 * Blue tint, default priority, sound enabled, auto-dismisses at end of Saturday.
 *
 * @param {object} weekBookings - Next week's booking object from state.json (keyed by day abbreviation)
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildSaturdayCheckin(weekBookings) {
    if (!weekBookings || typeof weekBookings !== "object") {
        return { success: false, error: "Week bookings must be an object" };
    }

    // Collect booked days and their times
    var bookedDays = [];
    var times = {};
    for (var i = 0; i < DAY_ABBREVS.length; i++) {
        var day = DAY_ABBREVS[i];
        var dayData = weekBookings[day];
        if (!dayData) { continue; }
        if (dayData.status === "cancelled") { continue; }
        bookedDays.push(day);
        var goTrip = dayData.go || {};
        var returnTrip = dayData["return"] || {};
        times[day] = {
            go: goTrip.actualTime || goTrip.time || "",
            ret: returnTrip.actualTime || returnTrip.time || ""
        };
    }

    if (bookedDays.length === 0) {
        return { success: false, error: "No booked days found for next week" };
    }

    // Build day range — use "Sun-Thu" only when contiguous, otherwise list days
    var dayRange;
    if (bookedDays.length === 1) {
        dayRange = bookedDays[0];
    } else {
        var contiguous = true;
        var firstIdx = DAY_ABBREVS.indexOf(bookedDays[0]);
        for (var ci = 1; ci < bookedDays.length; ci++) {
            if (DAY_ABBREVS.indexOf(bookedDays[ci]) !== firstIdx + ci) {
                contiguous = false;
                break;
            }
        }
        dayRange = contiguous
            ? bookedDays[0] + "-" + bookedDays[bookedDays.length - 1]
            : bookedDays.join(", ");
    }

    // Check if all days share the same times
    var allSameGo = true;
    var allSameRet = true;
    var firstGo = times[bookedDays[0]].go;
    var firstRet = times[bookedDays[0]].ret;
    for (var j = 1; j < bookedDays.length; j++) {
        if (times[bookedDays[j]].go !== firstGo) { allSameGo = false; }
        if (times[bookedDays[j]].ret !== firstRet) { allSameRet = false; }
    }

    var message;
    if (allSameGo && allSameRet && firstGo && firstRet) {
        message = "Keep next week's shuttles? " + dayRange + ", " + formatTime12h(firstGo) + "/" + formatTime12h(firstRet) + ".";
    } else if (allSameGo && firstGo) {
        message = "Keep next week's shuttles? " + dayRange + ", " + formatTime12h(firstGo) + ".";
    } else {
        // Different times per day — list each
        var parts = [];
        for (var k = 0; k < bookedDays.length; k++) {
            var d = bookedDays[k];
            var goStr = formatTime12h(times[d].go);
            var retStr = times[d].ret ? "/" + formatTime12h(times[d].ret) : "";
            parts.push(d + " " + goStr + retStr);
        }
        message = "Keep next week's shuttles? " + parts.join(", ") + ".";
    }

    // Calculate autoDismiss from now to end of Saturday
    var configResult = config.getConfig();
    var dismissTime = "23:59";
    var checkinTime = "10:00";
    if (configResult.success) {
        dismissTime = configResult.data.saturdayDismissTime || dismissTime;
        checkinTime = configResult.data.saturdayCheckinTime || checkinTime;
    }
    // Duration from checkin time to dismiss time (same day)
    var cParts = checkinTime.split(":");
    var dParts = dismissTime.split(":");
    var checkinMinutes = parseInt(cParts[0], 10) * 60 + parseInt(cParts[1], 10);
    var dismissMinutes = parseInt(dParts[0], 10) * 60 + parseInt(dParts[1], 10);
    var diffMinutes = dismissMinutes - checkinMinutes;
    if (diffMinutes <= 0) { diffMinutes += 1440; }
    var autoDismissMs = diffMinutes * 60 * 1000;

    var buttons = [
        { label: "Keep All Bookings", action: "uberbot_keep_all" },
        { label: "Cancel All Next Week", action: "uberbot_cancel_all" }
    ];

    var result = buildNotification({
        title: CHANNEL_NAME,
        body: message,
        priority: PRIORITY_DEFAULT,
        tint: TINT_BLUE,
        sound: true,
        vibration: false,
        buttons: buttons,
        autoClear: autoDismissMs
    });

    if (result.success) {
        result.data.notificationId = NOTIF_ID_SATURDAY_CHECKIN;
    }

    return result;
}

/**
 * Cancel all workdays in a week by setting each day's status to "cancelled".
 * Reads current state, updates all workdays (Sun-Thu) to cancelled, writes back.
 *
 * @returns {{ success: boolean, data?: { cancelledDays: string[] }, error?: string }}
 */
function cancelAllWeekDays() {
    var currentState = state.read();
    var week = currentState.currentWeek || {};
    var cancelledDays = [];
    var update = { currentWeek: {} };

    for (var i = 0; i < DAY_ABBREVS.length; i++) {
        var day = DAY_ABBREVS[i];
        if (week[day]) {
            update.currentWeek[day] = { status: "cancelled" };
            cancelledDays.push(day);
        }
    }

    if (cancelledDays.length === 0) {
        return { success: true, data: { cancelledDays: [] } };
    }

    var result = state.update(update);
    if (!result.success) {
        return { success: false, error: result.error };
    }

    logger.log("INFO", MODULE_NAME, "Cancelled all week days: " + cancelledDays.join(", "));
    return { success: true, data: { cancelledDays: cancelledDays } };
}

// --- Cancellation confirmation builders (Story 3-5) ---

/**
 * Build a single-day cancellation confirmation notification payload.
 * Low priority, silent, green tint, auto-clears after 1 hour.
 * Uses the evening reminder's notification ID so it replaces the reminder.
 *
 * @param {string} day - Day name (e.g., "Sunday" or "tomorrow")
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildSingleCancelConfirmation(day) {
    if (typeof day !== "string" || day.trim() === "") {
        return { success: false, error: "Day must be a non-empty string" };
    }

    var result = cancellation(CHANNEL_NAME, "Cancelled " + day + "'s shuttle.");

    if (result.success) {
        result.data.notificationId = NOTIF_ID_EVENING_REMINDER;
    }

    return result;
}

/**
 * Build a week cancellation confirmation notification payload.
 * Low priority, silent, green tint, auto-clears after 1 hour.
 * Uses the Saturday check-in's notification ID so it replaces the check-in.
 *
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildWeekCancelConfirmation() {
    var result = cancellation(CHANNEL_NAME, "Cancelled all shuttles for next week.");

    if (result.success) {
        result.data.notificationId = NOTIF_ID_SATURDAY_CHECKIN;
    }

    return result;
}

// --- Problem notification builders (Story 4-2) ---

/**
 * Build a UI change alert notification payload.
 * High priority, red tint, persistent, alert tone + vibration.
 * Used when Uber app UI verification fails.
 *
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildUIChangeAlert() {
    var result = buildNotification({
        title: "UberBot - Action Needed",
        body: "Problem: Uber app UI has changed and automation cannot proceed.\nUberBot: Stopped to prevent incorrect bookings.\nYou: Book your shuttle manually today.",
        priority: PRIORITY_HIGH,
        tint: TINT_RED,
        sound: true,
        vibration: true,
        persistent: true
    });

    if (result.success) {
        result.data.notificationId = NOTIF_ID_ERROR;
    }

    return result;
}

/**
 * Build a fallback slot notification payload.
 * Default priority, amber tint, non-persistent. Conversational format per UX-DR8.
 * Used when preferred time slot is full and a fallback was booked.
 *
 * @param {string} day - Day name (e.g., "Monday")
 * @param {string} preferredTime - Preferred time (e.g., "8:00am")
 * @param {string} actualTime - Actual booked time (e.g., "7:30am")
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildFallbackAlert(day, preferredTime, actualTime) {
    if (typeof day !== "string" || typeof preferredTime !== "string" || typeof actualTime !== "string") {
        return { success: false, error: "day, preferredTime, and actualTime must be strings" };
    }

    return buildNotification({
        title: CHANNEL_NAME,
        body: preferredTime + " full -- booked " + actualTime + " instead for " + day + ".",
        priority: PRIORITY_DEFAULT,
        tint: TINT_AMBER,
        sound: false,
        vibration: false,
        persistent: false
    });
}

/**
 * Build an automation failure notification payload.
 * High priority, red tint, persistent, alert tone + vibration.
 * Used when all recovery attempts are exhausted.
 *
 * @param {string} reason - Specific failure reason
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildAutomationFailure(reason) {
    if (typeof reason !== "string" || reason.trim() === "") {
        return { success: false, error: "Reason must be a non-empty string" };
    }

    var result = buildNotification({
        title: "UberBot - Action Needed",
        body: "Problem: " + reason + ".\nUberBot: Attempted recovery but could not complete booking.\nYou: Book your shuttle manually today.",
        priority: PRIORITY_HIGH,
        tint: TINT_RED,
        sound: true,
        vibration: true,
        persistent: true
    });

    if (result.success) {
        result.data.notificationId = NOTIF_ID_ERROR;
    }

    return result;
}

// --- Pre-booking permission (Story 4-4) ---

var PREBOOKING_TIMEOUT_MS = 300000; // 5 minutes

/**
 * Build a pre-booking permission notification payload.
 * Blue tint, default priority, sound enabled, with Proceed and Skip buttons.
 * Timeout set to 5 minutes.
 *
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildPreBookingPermission() {
    var buttons = [
        { label: "Proceed With Booking", action: "uberbot_proceed" },
        { label: "Skip This Week", action: "uberbot_skip" }
    ];

    var result = buildNotification({
        title: CHANNEL_NAME,
        body: "About to book this week's shuttles. Proceed?",
        priority: PRIORITY_DEFAULT,
        tint: TINT_BLUE,
        sound: true,
        vibration: false,
        buttons: buttons,
        autoClear: PREBOOKING_TIMEOUT_MS
    });

    if (result.success) {
        result.data.notificationId = NOTIF_ID_PREBOOKING;
        result.data.timeout = PREBOOKING_TIMEOUT_MS;
    }

    return result;
}

// --- Delivery bridge (Task 3) ---

/**
 * Send a notification by writing payload to state.json pendingNotification field.
 * @param {object} notificationPayload - The payload from a builder function
 * @returns {{ success: boolean, error?: string }}
 */
function send(notificationPayload) {
    try {
        if (!notificationPayload || typeof notificationPayload !== "object") {
            return { success: false, error: "Invalid notification payload" };
        }

        // Unwrap result wrappers: detect {success, data} from builder functions
        var payload = notificationPayload;
        if (payload.success !== undefined && payload.data && typeof payload.data === "object") {
            payload = payload.data;
        }

        // Clear existing pendingNotification first to prevent deepMerge stale field leak
        var clearResult = state.update({ pendingNotification: null });
        if (!clearResult.success) {
            logger.log("ERROR", MODULE_NAME, "Failed to clear pending notification before send: " + clearResult.error);
            return { success: false, error: clearResult.error };
        }

        var result = state.update({ pendingNotification: payload });
        if (!result.success) {
            logger.log("ERROR", MODULE_NAME, "Failed to write pending notification: " + result.error);
            return { success: false, error: result.error };
        }

        logger.log("INFO", MODULE_NAME, "Notification queued: " + (payload.title || "untitled"));
        return { success: true };
    } catch (e) {
        logger.log("ERROR", MODULE_NAME, "send() failed: " + e.message);
        return { success: false, error: e.message };
    }
}

/**
 * Clear pending notification from state.json.
 * Called by Automate after sending the notification.
 * @returns {{ success: boolean, error?: string }}
 */
function clearPending() {
    try {
        var result = state.update({ pendingNotification: null });
        if (!result.success) {
            logger.log("ERROR", MODULE_NAME, "Failed to clear pending notification: " + result.error);
            return { success: false, error: result.error };
        }

        logger.log("INFO", MODULE_NAME, "Pending notification cleared");
        return { success: true };
    } catch (e) {
        logger.log("ERROR", MODULE_NAME, "clearPending() failed: " + e.message);
        return { success: false, error: e.message };
    }
}

module.exports = {
    // Constants
    CHANNEL_NAME: CHANNEL_NAME,
    GROUP_TAG: GROUP_TAG,
    TINT_GREEN: TINT_GREEN,
    TINT_BLUE: TINT_BLUE,
    TINT_AMBER: TINT_AMBER,
    TINT_RED: TINT_RED,
    PRIORITY_LOW: PRIORITY_LOW,
    PRIORITY_DEFAULT: PRIORITY_DEFAULT,
    PRIORITY_HIGH: PRIORITY_HIGH,
    // Builders
    buildNotification: buildNotification,
    success: success,
    actionRequired: actionRequired,
    error: error,
    cancellation: cancellation,
    // Booking confirmation (Story 3-2)
    buildBookingConfirmation: buildBookingConfirmation,
    formatBookingSummary: formatBookingSummary,
    // Evening reminder (Story 3-3)
    buildEveningReminder: buildEveningReminder,
    getTomorrowWorkday: getTomorrowWorkday,
    // Saturday check-in (Story 3-4)
    buildSaturdayCheckin: buildSaturdayCheckin,
    cancelAllWeekDays: cancelAllWeekDays,
    // Cancellation confirmations (Story 3-5)
    buildSingleCancelConfirmation: buildSingleCancelConfirmation,
    buildWeekCancelConfirmation: buildWeekCancelConfirmation,
    // Problem notifications (Story 4-2)
    buildUIChangeAlert: buildUIChangeAlert,
    buildFallbackAlert: buildFallbackAlert,
    buildAutomationFailure: buildAutomationFailure,
    // Pre-booking permission (Story 4-4)
    buildPreBookingPermission: buildPreBookingPermission,
    // Centralized constants (Story 5-1)
    DAY_ABBREVS: DAY_ABBREVS,
    NOTIF_ID_EVENING_REMINDER: NOTIF_ID_EVENING_REMINDER,
    NOTIF_ID_SATURDAY_CHECKIN: NOTIF_ID_SATURDAY_CHECKIN,
    NOTIF_ID_BOOKING_CONFIRM: NOTIF_ID_BOOKING_CONFIRM,
    NOTIF_ID_ERROR: NOTIF_ID_ERROR,
    NOTIF_ID_PREBOOKING: NOTIF_ID_PREBOOKING,
    // Delivery
    send: send,
    clearPending: clearPending
};

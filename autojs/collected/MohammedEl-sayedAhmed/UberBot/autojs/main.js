/**
 * main.js — UberBot entry point
 *
 * Called by Tasker to execute automation actions.
 * Orchestrator only: reads action from config, dispatches to the
 * corresponding module. No business logic lives here.
 */

var config = require("./config.js");
var logger = require("./log.js");
var notifications = require("./notifications.js");
var state = require("./state.js");
var rideCheck = require("./ride-check.js");
var booking = require("./booking.js");

var RECOGNIZED_ACTIONS = ["book", "remind", "checkin", "evening_reminder", "cancel_tomorrow", "clear_pending", "saturday_checkin", "cancel_all", "keep_all", "ridecheck", "prebooking_permission", "log_proceed", "handle_skip"];

/**
 * Handle the evening_reminder action: check if tomorrow is booked,
 * build reminder notification, and write to state.json for Tasker to send.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function handleEveningReminder() {
    var tomorrow = notifications.getTomorrowWorkday();
    if (!tomorrow) {
        logger.log("INFO", "main", "Tomorrow is not a workday, no reminder needed");
        return { success: true, data: { action: "evening_reminder", sent: false } };
    }

    var currentState = state.read();
    var dayData = (currentState.currentWeek || {})[tomorrow];
    if (!dayData || !dayData.go) {
        logger.log("INFO", "main", "Tomorrow (" + tomorrow + ") has no booking, no reminder needed");
        return { success: true, data: { action: "evening_reminder", sent: false } };
    }

    if (dayData.status === "cancelled") {
        logger.log("INFO", "main", "Tomorrow (" + tomorrow + ") is already cancelled, no reminder needed");
        return { success: true, data: { action: "evening_reminder", sent: false } };
    }

    var goTime = dayData.go.actualTime || dayData.go.time || "";
    var returnTime = (dayData["return"] || {}).actualTime || (dayData["return"] || {}).time || "";
    var booking = { day: tomorrow, goTime: goTime, returnTime: returnTime, status: "booked" };

    var payload = notifications.buildEveningReminder(booking);
    if (!payload.success) {
        logger.log("ERROR", "main", "Failed to build evening reminder: " + payload.error);
        return { success: false, error: payload.error };
    }

    var sendResult = notifications.send(payload);
    if (!sendResult.success) {
        logger.log("ERROR", "main", "Failed to send evening reminder: " + sendResult.error);
        return { success: false, error: sendResult.error };
    }

    logger.log("INFO", "main", "Evening reminder sent for " + tomorrow);
    return { success: true, data: { action: "evening_reminder", sent: true, day: tomorrow } };
}

/**
 * Handle the cancel_tomorrow action: mark tomorrow's booking as cancelled
 * in state.json and queue a cancellation confirmation notification.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function handleCancelTomorrow() {
    var tomorrow = notifications.getTomorrowWorkday();
    if (!tomorrow) {
        logger.log("ERROR", "main", "Cannot cancel — tomorrow is not a workday");
        return { success: false, error: "Tomorrow is not a workday" };
    }

    // Update state to mark tomorrow as cancelled
    var update = { currentWeek: {} };
    update.currentWeek[tomorrow] = { status: "cancelled" };
    var updateResult = state.update(update);
    if (!updateResult.success) {
        logger.log("ERROR", "main", "Failed to update state for cancellation: " + updateResult.error);
        return { success: false, error: updateResult.error };
    }

    // Build and queue cancellation confirmation notification (Story 3-5)
    var confirmPayload = notifications.buildSingleCancelConfirmation("tomorrow");
    var sendResult = notifications.send(confirmPayload);
    if (!sendResult.success) {
        logger.log("WARN", "main", "Cancellation succeeded but confirmation notification failed: " + sendResult.error);
    }

    logger.log("INFO", "main", "Tomorrow (" + tomorrow + ") ride cancelled");
    return { success: true, data: { action: "cancel_tomorrow", day: tomorrow } };
}

/**
 * Handle the saturday_checkin action: read next week's bookings from state,
 * build check-in notification, and write to state.json for Tasker to send.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function handleSaturdayCheckin() {
    var currentState = state.read();
    var weekBookings = currentState.currentWeek || {};

    // Check if there are any booked days
    var hasBookings = false;
    var dayAbbrevs = notifications.DAY_ABBREVS;
    for (var i = 0; i < dayAbbrevs.length; i++) {
        var dayData = weekBookings[dayAbbrevs[i]];
        if (dayData && dayData.status !== "cancelled") {
            hasBookings = true;
            break;
        }
    }

    if (!hasBookings) {
        logger.log("INFO", "main", "No booked days for next week, skipping Saturday check-in");
        return { success: true, data: { action: "saturday_checkin", sent: false } };
    }

    var payload = notifications.buildSaturdayCheckin(weekBookings);
    if (!payload.success) {
        logger.log("ERROR", "main", "Failed to build Saturday check-in: " + payload.error);
        return { success: false, error: payload.error };
    }

    var sendResult = notifications.send(payload);
    if (!sendResult.success) {
        logger.log("ERROR", "main", "Failed to send Saturday check-in: " + sendResult.error);
        return { success: false, error: sendResult.error };
    }

    logger.log("INFO", "main", "Saturday check-in notification sent");
    return { success: true, data: { action: "saturday_checkin", sent: true } };
}

/**
 * Handle the cancel_all action: cancel all next week's workdays and queue
 * a week cancellation confirmation notification.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function handleCancelAll() {
    var cancelResult = notifications.cancelAllWeekDays();
    if (!cancelResult.success) {
        logger.log("ERROR", "main", "Failed to cancel all week days: " + cancelResult.error);
        return { success: false, error: cancelResult.error };
    }

    var cancelledDays = cancelResult.data.cancelledDays;
    if (cancelledDays.length === 0) {
        logger.log("INFO", "main", "No days to cancel");
        return { success: true, data: { action: "cancel_all", cancelledDays: [] } };
    }

    // Build and queue week cancellation confirmation (Story 3-5)
    var confirmPayload = notifications.buildWeekCancelConfirmation();
    var sendResult = notifications.send(confirmPayload);
    if (!sendResult.success) {
        logger.log("WARN", "main", "Cancel All succeeded but confirmation notification failed: " + sendResult.error);
    }

    logger.log("INFO", "main", "All next week days cancelled: " + cancelledDays.join(", "));
    return { success: true, data: { action: "cancel_all", cancelledDays: cancelledDays } };
}

/**
 * Handle the keep_all action: dismiss the Saturday check-in notification.
 * No state changes needed — bookings stand unchanged.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function handleKeepAll() {
    logger.log("INFO", "main", "Keep All selected — bookings unchanged");
    return { success: true, data: { action: "keep_all" } };
}

/**
 * Handle the prebooking_permission action: build pre-booking permission
 * notification and write to state.json for Tasker to send.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function handlePreBookingPermission() {
    var payload = notifications.buildPreBookingPermission();
    if (!payload.success) {
        logger.log("ERROR", "main", "Failed to build pre-booking permission: " + payload.error);
        return { success: false, error: payload.error };
    }

    var sendResult = notifications.send(payload);
    if (!sendResult.success) {
        logger.log("ERROR", "main", "Failed to send pre-booking permission: " + sendResult.error);
        return { success: false, error: sendResult.error };
    }

    logger.log("INFO", "main", "Pre-booking permission notification queued");
    return { success: true, data: { action: "prebooking_permission", sent: true } };
}

/**
 * Handle the log_proceed action: log that pre-booking permission was granted.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function handleLogProceed() {
    logger.log("INFO", "booking", "Pre-booking permission granted (user tapped Proceed / timeout)");
    return { success: true, data: { action: "log_proceed" } };
}

/**
 * Handle the handle_skip action: update state with skipped result,
 * build skip confirmation notification, and log the skip.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function handleSkip() {
    var now = new Date();
    var updateResult = state.update({
        lastBookingResult: "skipped",
        lastBookingTime: now.toISOString()
    });
    if (!updateResult.success) {
        logger.log("ERROR", "main", "Failed to update state for skip: " + updateResult.error);
        return { success: false, error: updateResult.error };
    }

    var confirmPayload = notifications.success(
        "UberBot",
        "Skipped this week's booking. No shuttles will be reserved."
    );
    var sendResult = notifications.send(confirmPayload);
    if (!sendResult.success) {
        logger.log("WARN", "main", "Skip succeeded but confirmation notification failed: " + sendResult.error);
    }

    logger.log("INFO", "booking", "User skipped weekly booking via pre-booking prompt");
    return { success: true, data: { action: "handle_skip", skipped: true } };
}

/**
 * Dispatch the requested action to the appropriate module.
 * @param {string} action - The action to execute
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function dispatch(action) {
    logger.log("INFO", "main", "Dispatching action: " + action);

    switch (action) {
        case "book":
            return booking.bookWeek();

        case "remind":
            logger.log("INFO", "main", "Reminder module called (stub)");
            return { success: true, data: { action: "remind", status: "stub" } };

        case "checkin":
            logger.log("INFO", "main", "Check-in module called (stub)");
            return { success: true, data: { action: "checkin", status: "stub" } };

        case "evening_reminder":
            return handleEveningReminder();

        case "cancel_tomorrow":
            return handleCancelTomorrow();

        case "clear_pending":
            return notifications.clearPending();

        case "saturday_checkin":
            return handleSaturdayCheckin();

        case "cancel_all":
            return handleCancelAll();

        case "keep_all":
            return handleKeepAll();

        case "ridecheck":
            return rideCheck.checkRideStatus();

        case "prebooking_permission":
            return handlePreBookingPermission();

        case "log_proceed":
            return handleLogProceed();

        case "handle_skip":
            return handleSkip();

        default:
            logger.log("ERROR", "main", "Unknown action: " + action);
            return { success: false, error: "Unknown action" };
    }
}

/**
 * Main entry point. Reads action from config and dispatches.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function main() {
    logger.log("INFO", "main", "UberBot started");

    var actionResult = config.getAction();
    if (!actionResult.success) {
        logger.log("ERROR", "main", "Failed to get action: " + actionResult.error);
        return { success: false, error: "Failed to get action: " + actionResult.error };
    }

    if (!actionResult.data || !actionResult.data.action) {
        logger.log("ERROR", "main", "Action result missing action property");
        return { success: false, error: "Action result missing action property" };
    }

    var action = actionResult.data.action;
    logger.log("INFO", "main", "Action received: " + action);

    if (RECOGNIZED_ACTIONS.indexOf(action) === -1) {
        logger.log("ERROR", "main", "Unknown action: " + action);
        return { success: false, error: "Unknown action" };
    }

    var result = dispatch(action);
    logger.log("INFO", "main", "UberBot finished with result: " + JSON.stringify(result));
    return result;
}

// Auto-execute only when run directly by Auto.js (not when require()'d)
if (typeof module === "undefined" || require.main === module) {
    main();
}

module.exports = {
    main: main,
    dispatch: dispatch,
    RECOGNIZED_ACTIONS: RECOGNIZED_ACTIONS
};

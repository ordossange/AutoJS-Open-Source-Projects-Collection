/**
 * ride-check.js — Uber ride cancellation detection module
 *
 * Opens the Uber app to verify booking status for each day with a
 * "booked" ride. Detects cancellations, updates state.json, and
 * queues high-priority notifications for each cancelled ride.
 *
 * Depends on: ui-verify.js, state.js, notifications.js, log.js
 */

var logger = require("./log.js");
var config = require("./config.js");
var state = require("./state.js");
var notifications = require("./notifications.js");
var uiVerify = require("./ui-verify.js");

var MODULE_NAME = "ride-check";

var DAY_ABBREVS = config.DAY_ABBREVS;
var DAY_FULL_NAMES = {
    Sun: "Sunday",
    Mon: "Monday",
    Tue: "Tuesday",
    Wed: "Wednesday",
    Thu: "Thursday"
};

// Notification ID for ride cancellation alerts (unique to this module)
var NOTIF_ID_RIDE_CANCELLED = 1005;

/**
 * Get the list of days that currently have "booked" status in state.json.
 * @returns {{ success: boolean, data?: { bookedDays: string[] }, error?: string }}
 */
function getBookedDays() {
    try {
        var currentState = state.read();
        var week = currentState.currentWeek || {};
        var bookedDays = [];

        for (var i = 0; i < DAY_ABBREVS.length; i++) {
            var day = DAY_ABBREVS[i];
            var dayData = week[day];
            if (dayData && dayData.status === "booked") {
                bookedDays.push(day);
            }
        }

        return { success: true, data: { bookedDays: bookedDays } };
    } catch (e) {
        logger.log("ERROR", MODULE_NAME, "Failed to read booked days: " + e.message);
        return { success: false, error: e.message };
    }
}

/**
 * Navigate to the Uber app's activity/upcoming rides screen.
 * Opens the Uber app and navigates to the rides section where
 * booking statuses can be verified.
 *
 * @returns {{ success: boolean, error?: string }}
 */
function navigateToRides() {
    try {
        // Launch Uber app
        if (typeof app !== "undefined" && app.launchApp) {
            app.launchApp("Uber");
        } else {
            logger.log("WARN", MODULE_NAME, "app.launchApp not available (test environment)");
            return { success: true };
        }

        // Wait for app to load
        var appLoaded = uiVerify.find("uberHomeScreen", 10000);
        if (!appLoaded.success) {
            logger.log("WARN", MODULE_NAME, "Uber home screen not detected, attempting Activity tab");
        }

        // Navigate to Activity/Upcoming rides tab
        var activityTab = uiVerify.find("activityTab", 5000);
        if (activityTab.success && activityTab.data && activityTab.data.element) {
            activityTab.data.element.click();
            // Wait for activity screen to load
            uiVerify.find("activityScreen", 5000);
        } else {
            logger.log("ERROR", MODULE_NAME, "Cannot find Activity tab in Uber app");
            return { success: false, error: "Cannot navigate to rides screen" };
        }

        return { success: true };
    } catch (e) {
        logger.log("ERROR", MODULE_NAME, "Navigation failed: " + e.message);
        return { success: false, error: e.message };
    }
}

/**
 * Read the ride status for a specific day from the Uber app UI.
 * Uses ui-verify.js to locate the ride card and read its status text.
 *
 * @param {string} day - Day abbreviation (e.g., "Mon")
 * @returns {{ success: boolean, data?: { status: string }, error?: string }}
 */
function readRideStatus(day) {
    try {
        var fullName = DAY_FULL_NAMES[day] || day;

        // Look for the ride card for this day
        var rideCard = uiVerify.find("rideCard_" + day, 5000);
        if (!rideCard.success) {
            logger.log("WARN", MODULE_NAME, "Could not find ride card for " + fullName);
            return { success: false, error: "Ride card not found for " + fullName };
        }

        // Read the status text from the ride card
        var statusElement = uiVerify.find("rideStatus_" + day, 3000);
        if (!statusElement.success) {
            logger.log("WARN", MODULE_NAME, "Could not read status for " + fullName);
            return { success: false, error: "Status not readable for " + fullName };
        }

        var statusText = "";
        if (statusElement.data && statusElement.data.element) {
            statusText = String(statusElement.data.element.text() || "").toLowerCase().trim();
        }

        // Empty status text is ambiguous — treat as unknown rather than confirmed
        if (statusText === "") {
            logger.log("WARN", MODULE_NAME, "Empty status text for " + fullName + " — treating as unknown");
            return { success: false, error: "Empty status text for " + fullName };
        }

        // Determine if ride is cancelled based on status text
        var isCancelled = statusText.indexOf("cancel") !== -1;

        return {
            success: true,
            data: {
                status: isCancelled ? "cancelled" : "confirmed",
                rawText: statusText
            }
        };
    } catch (e) {
        logger.log("ERROR", MODULE_NAME, "Failed to read ride status for " + day + ": " + e.message);
        return { success: false, error: e.message };
    }
}

/**
 * Build a cancellation alert notification for one or more cancelled days.
 * High priority, red tint, persistent, alert tone + vibration.
 * Follows UX-DR8 structured error format.
 *
 * When multiple days are cancelled, combines them into a single notification
 * to avoid overwriting in the single pendingNotification slot.
 *
 * @param {string|string[]} days - Day abbreviation(s) (e.g., "Mon" or ["Mon", "Wed"])
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function buildCancellationAlert(days) {
    // Normalize to array
    var dayList = Array.isArray(days) ? days : [days];

    var fullNames = [];
    for (var i = 0; i < dayList.length; i++) {
        fullNames.push(DAY_FULL_NAMES[dayList[i]] || dayList[i]);
    }

    var dayStr = fullNames.length === 1
        ? fullNames[0]
        : fullNames.slice(0, -1).join(", ") + " and " + fullNames[fullNames.length - 1];

    var shuttle = fullNames.length === 1 ? "shuttle" : "shuttles";
    var arrangement = fullNames.length === 1
        ? "Make alternative commute arrangements for " + fullNames[0]
        : "Make alternative commute arrangements for those days";

    var result = notifications.buildNotification({
        title: "UberBot - Action Needed",
        body: "Problem: Uber cancelled your " + dayStr + " " + shuttle + ".\nUberBot: Detected cancellation during routine check.\nYou: " + arrangement + ".",
        priority: notifications.PRIORITY_HIGH,
        tint: notifications.TINT_RED,
        sound: true,
        vibration: true,
        persistent: true
    });

    if (result.success) {
        result.data.notificationId = NOTIF_ID_RIDE_CANCELLED;
    }

    return result;
}

/**
 * Check ride status for all booked days.
 * Opens Uber app, reads each booked ride's status, updates state.json
 * for cancellations, and queues notifications.
 *
 * @returns {{ success: boolean, data?: { checked: number, cancelled: string[] }, error?: string }}
 */
function checkRideStatus() {
    try {
        // Check config toggle — allows disabling ride checks without removing Tasker profile
        var configResult = config.getConfig();
        if (configResult.success && configResult.data.rideCheckEnabled === false) {
            logger.log("INFO", MODULE_NAME, "Ride check disabled via config");
            return { success: true, data: { checked: 0, cancelled: [] } };
        }

        // Get booked days from state
        var bookedResult = getBookedDays();
        if (!bookedResult.success) {
            return { success: false, error: bookedResult.error };
        }

        var bookedDays = bookedResult.data.bookedDays;

        // If no booked rides, nothing to check
        if (bookedDays.length === 0) {
            logger.log("INFO", MODULE_NAME, "No booked rides to check");
            return { success: true, data: { checked: 0, cancelled: [] } };
        }

        logger.log("INFO", MODULE_NAME, "Checking " + bookedDays.length + " booked ride(s): " + bookedDays.join(", "));

        // Navigate to Uber app rides screen
        var navResult = _navigateToRides();
        if (!navResult.success) {
            logger.log("ERROR", MODULE_NAME, "Failed to navigate to rides: " + navResult.error);
            return { success: false, error: navResult.error };
        }

        // Check each booked day
        var cancelledDays = [];

        for (var i = 0; i < bookedDays.length; i++) {
            var day = bookedDays[i];
            var statusResult = _readRideStatus(day);

            if (statusResult.success && statusResult.data.status === "cancelled") {
                cancelledDays.push(day);
                logger.log("ERROR", MODULE_NAME, "Uber cancelled ride for " + (DAY_FULL_NAMES[day] || day));
            } else if (statusResult.success) {
                logger.log("INFO", MODULE_NAME, "Ride for " + day + " confirmed");
            } else {
                // Could not read status — log warning but don't treat as cancellation
                logger.log("WARN", MODULE_NAME, "Could not verify ride for " + day + ": " + statusResult.error);
            }
        }

        // Handle cancellations
        if (cancelledDays.length > 0) {
            // Update state.json for each cancelled ride
            var stateUpdate = { currentWeek: {} };
            for (var j = 0; j < cancelledDays.length; j++) {
                stateUpdate.currentWeek[cancelledDays[j]] = { status: "uber-cancelled" };
            }

            var updateResult = state.update(stateUpdate);
            if (!updateResult.success) {
                logger.log("ERROR", MODULE_NAME, "Failed to update state with cancellations: " + updateResult.error);
            }

            // Send single combined notification for all cancelled rides
            var alertPayload = buildCancellationAlert(cancelledDays);
            var sendResult = notifications.send(alertPayload);
            if (!sendResult.success) {
                logger.log("ERROR", MODULE_NAME, "Failed to send cancellation notification: " + sendResult.error);
            }
        } else {
            // All rides confirmed
            logger.log("INFO", MODULE_NAME, "Ride status check complete -- all bookings confirmed");
        }

        return {
            success: true,
            data: {
                checked: bookedDays.length,
                cancelled: cancelledDays
            }
        };
    } catch (e) {
        logger.log("ERROR", MODULE_NAME, "checkRideStatus() failed: " + e.message);
        return { success: false, error: e.message };
    }
}

// --- Test helpers (not for production use) ---

var _navigateToRides = navigateToRides;
var _readRideStatus = readRideStatus;

/**
 * Override navigateToRides for testing.
 * @param {function} fn - Replacement function
 */
function _setNavigateToRides(fn) { _navigateToRides = fn; }

/**
 * Override readRideStatus for testing.
 * @param {function} fn - Replacement function
 */
function _setReadRideStatus(fn) { _readRideStatus = fn; }

/**
 * Reset overrides to original functions.
 */
function _resetOverrides() {
    _navigateToRides = navigateToRides;
    _readRideStatus = readRideStatus;
}

module.exports = {
    checkRideStatus: checkRideStatus,
    getBookedDays: getBookedDays,
    buildCancellationAlert: buildCancellationAlert,
    NOTIF_ID_RIDE_CANCELLED: NOTIF_ID_RIDE_CANCELLED,
    _setNavigateToRides: _setNavigateToRides,
    _setReadRideStatus: _setReadRideStatus,
    _resetOverrides: _resetOverrides
};

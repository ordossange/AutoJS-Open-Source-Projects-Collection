/**
 * booking.js — Booking flow orchestrator
 *
 * Launches Uber, navigates to shuttle screen, polls for slots,
 * selects the best slot, and confirms the booking.
 * This is the ONLY module that performs tap actions on UI elements.
 *
 * Dependencies: config.js, ui-verify.js, slot-selector.js, recovery.js, state.js, log.js
 */

var config = require("./config.js");
var uiVerify = require("./ui-verify.js");
var uiElements = require("./ui-elements.js");
var slotSelector = require("./slot-selector.js");
var recovery = require("./recovery.js");
var state = require("./state.js");
var logger = require("./log.js");
var notifications = require("./notifications.js");

var MODULE_NAME = "Booking";
var UBER_PACKAGE = "com.ubercab";
var POLL_INTERVAL_MS = 30000;
var DEFAULT_MAX_POLL_ATTEMPTS = 10;

// Day abbreviation to ui-elements key mapping
var DAY_ELEMENT_MAP = {
    Sun: "daySunday",
    Mon: "dayMonday",
    Tue: "dayTuesday",
    Wed: "dayWednesday",
    Thu: "dayThursday"
};

// --- Dual-environment platform abstraction ---

var platform = (function () {
    if (typeof app !== "undefined" && app.launchApp) {
        // Auto.js environment
        return {
            launchApp: function (pkg) { return app.launchApp(pkg); },
            sleep: function (ms) { sleep(ms); }
        };
    } else {
        // Node.js environment — mockable stubs
        return {
            launchApp: function () { return true; },
            sleep: function () { /* no-op in Node.js */ }
        };
    }
})();

// --- Navigation ---

/**
 * Launch the Uber app.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function launchUberApp() {
    logger.log("INFO", MODULE_NAME, "Launching Uber app");
    try {
        var launched = platform.launchApp(UBER_PACKAGE);
        if (!launched) {
            return { success: false, error: "Failed to launch Uber app" };
        }
        // Wait for app to load
        platform.sleep(2000);
        return { success: true, data: { launched: true } };
    } catch (e) {
        return { success: false, error: "Launch exception: " + e.message };
    }
}

/**
 * Navigate from Uber home to shuttle booking screen.
 * Step-by-step verification via ui-verify before each action.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function navigateToShuttleScreen() {
    // Step 1: Verify home screen is loaded
    logger.log("INFO", MODULE_NAME, "Verifying Uber home screen");
    var homeResult = uiVerify.find("homeTab");
    if (!homeResult.success) {
        return { success: false, error: "Home screen not found: " + homeResult.error };
    }

    // Step 2: Tap shuttle tab
    logger.log("INFO", MODULE_NAME, "Navigating to shuttle screen");
    var shuttleTabResult = uiVerify.find("shuttleTab");
    if (!shuttleTabResult.success) {
        return { success: false, error: "Shuttle tab not found: " + shuttleTabResult.error };
    }
    try {
        shuttleTabResult.data.element.click();
    } catch (e) {
        return { success: false, error: "Failed to tap shuttle tab: " + e.message };
    }
    platform.sleep(1000);

    // Step 3: Verify shuttle screen loaded
    logger.log("INFO", MODULE_NAME, "Verifying shuttle screen loaded");
    var shuttleScreenResult = uiVerify.find("shuttleSectionHeader");
    if (!shuttleScreenResult.success) {
        return { success: false, error: "Shuttle screen not loaded: " + shuttleScreenResult.error };
    }

    logger.log("INFO", MODULE_NAME, "Successfully navigated to shuttle screen");
    return { success: true, data: { screen: "shuttle" } };
}

// --- Day & Slot Selection ---

/**
 * Tap the day selector button for the given day abbreviation.
 * @param {string} day - Day abbreviation (e.g., "Sun", "Mon")
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function selectDay(day) {
    var elementKey = DAY_ELEMENT_MAP[day];
    if (!elementKey) {
        return { success: false, error: "Unknown day: " + day };
    }

    logger.log("INFO", MODULE_NAME, "Selecting day: " + day);
    var dayResult = uiVerify.find(elementKey);
    if (!dayResult.success) {
        return { success: false, error: "Day selector not found for " + day + ": " + dayResult.error };
    }
    try {
        dayResult.data.element.click();
    } catch (e) {
        return { success: false, error: "Failed to tap day selector for " + day + ": " + e.message };
    }
    platform.sleep(500);

    return { success: true, data: { day: day } };
}

/**
 * Tap the time slot element matching the selected time in the UI.
 * @param {string} selectedTime - The time string to tap (e.g., "08:00")
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function tapSlotInUI(selectedTime) {
    logger.log("INFO", MODULE_NAME, "Tapping time slot: " + selectedTime);
    try {
        if (typeof text !== "undefined") {
            var slotElement = text(selectedTime).findOne(5000);
            if (slotElement) {
                slotElement.click();
                platform.sleep(500);
                return { success: true, data: { tappedTime: selectedTime } };
            }
        }
        // Mockable fallback: use _mockTapSlot if set
        if (_mockTapSlot) {
            return _mockTapSlot(selectedTime);
        }
        return { success: false, error: "Time slot element not found: " + selectedTime };
    } catch (e) {
        return { success: false, error: "Failed to tap time slot " + selectedTime + ": " + e.message };
    }
}

var _mockTapSlot = null;

// --- Polling ---

/**
 * Poll for available time slots on the shuttle screen.
 * @param {number} [maxAttempts] - Maximum poll attempts (default DEFAULT_MAX_POLL_ATTEMPTS)
 * @param {number} [intervalMs] - Interval between polls in ms (default POLL_INTERVAL_MS)
 * @returns {{ success: boolean, data?: string[], error?: string }}
 */
function pollForSlots(maxAttempts, intervalMs) {
    if (maxAttempts === undefined || maxAttempts === null || maxAttempts !== maxAttempts || maxAttempts < 1) {
        maxAttempts = DEFAULT_MAX_POLL_ATTEMPTS;
    }
    if (intervalMs === undefined || intervalMs === null || intervalMs !== intervalMs || intervalMs < 0) {
        intervalMs = POLL_INTERVAL_MS;
    }

    for (var attempt = 1; attempt <= maxAttempts; attempt++) {
        logger.log("INFO", MODULE_NAME, "Polling for slots (attempt " + attempt + "/" + maxAttempts + ")");

        var slotResult = uiVerify.find("timeSlotOption");
        if (slotResult.success) {
            // Found at least one slot — collect available slot times
            var slots = _collectSlotTimes();
            if (slots.length > 0) {
                logger.log("INFO", MODULE_NAME, "Slots found: " + slots.join(", "));
                return { success: true, data: slots };
            }
        }

        if (attempt < maxAttempts) {
            platform.sleep(intervalMs);
        }
    }

    return { success: false, error: "Slots not available after " + maxAttempts + " polls" };
}

/**
 * Collect available slot times from the UI.
 * In Auto.js environment, reads text from slot elements.
 * In Node.js test environment, uses mock data.
 * @returns {string[]}
 */
function _collectSlotTimes() {
    // This function is overridable for testing
    if (_mockCollectSlotTimes) {
        return _mockCollectSlotTimes();
    }
    // Auto.js: find all time slot option elements and read their text
    try {
        if (typeof id !== "undefined") {
            var slotId = uiElements.timeSlotOption.id;
            var elements = id(slotId).find();
            var times = [];
            for (var i = 0; i < elements.length; i++) {
                var t = elements[i].text();
                if (t) { times.push(t); }
            }
            return times;
        }
    } catch (e) {
        logger.log("WARN", MODULE_NAME, "Failed to collect slot times: " + e.message);
    }
    return [];
}

var _mockCollectSlotTimes = null;
var _startBookingFlowFn = null;

// --- Booking Flow ---

/**
 * Execute the full booking flow for a given day and trip type.
 * Orchestrates: launch -> navigate -> poll -> select -> confirm.
 * @param {string} day - Day to book (e.g., "Sun", "Mon")
 * @param {string} tripType - "go" or "return"
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function startBookingFlow(day, tripType) {
    logger.log("INFO", MODULE_NAME, "Starting booking flow for " + day + " (" + tripType + ")");

    // Step 1: Launch Uber
    var launchResult = launchUberApp();
    if (!launchResult.success) {
        return { success: false, error: "Launch failed: " + launchResult.error };
    }

    // Step 2: Navigate to shuttle screen
    var navResult = navigateToShuttleScreen();
    if (!navResult.success) {
        return { success: false, error: "Navigation failed: " + navResult.error };
    }

    // Step 3: Select the correct day
    var dayResult = selectDay(day);
    if (!dayResult.success) {
        return { success: false, error: "Day selection failed: " + dayResult.error };
    }

    // Step 4: Poll for available slots
    var pollResult = pollForSlots();
    if (!pollResult.success) {
        return { success: false, error: "Polling failed: " + pollResult.error };
    }

    // Step 5: Get preferred time from config
    var configResult = config.getConfig();
    if (!configResult.success) {
        return { success: false, error: "Config load failed: " + configResult.error };
    }
    var preferredTime = tripType === "go" ? configResult.data.goTime : configResult.data.returnTime;

    // Step 6: Select best slot (pure logic)
    var selectResult = slotSelector.selectSlot(preferredTime, pollResult.data, day);
    if (!selectResult.success) {
        return { success: false, error: "Slot selection failed: " + selectResult.error };
    }

    // Step 7: Tap the selected time slot in the UI
    var tapResult = tapSlotInUI(selectResult.data.selectedTime);
    if (!tapResult.success) {
        return { success: false, error: "Slot tap failed: " + tapResult.error };
    }

    // Step 8: Verify and tap confirm button
    logger.log("INFO", MODULE_NAME, "Confirming booking for " + selectResult.data.selectedTime);
    var confirmResult = uiVerify.find("confirmButton");
    if (!confirmResult.success) {
        return { success: false, error: "Confirm button not found: " + confirmResult.error };
    }
    try {
        confirmResult.data.element.click();
    } catch (e) {
        return { success: false, error: "Failed to tap confirm button: " + e.message };
    }

    // Step 7: Update state
    var stateUpdate = state.update({
        lastBookingDate: new Date().toISOString(),
        lastBookingResult: {
            day: day,
            tripType: tripType,
            selectedTime: selectResult.data.selectedTime,
            fallback: selectResult.data.fallback
        }
    });
    if (!stateUpdate.success) {
        logger.log("WARN", MODULE_NAME, "State update failed after booking: " + stateUpdate.error);
    }

    logger.log("INFO", MODULE_NAME, "Booking complete for " + day + " (" + tripType + "): " + selectResult.data.selectedTime);
    return {
        success: true,
        data: {
            day: day,
            tripType: tripType,
            selectedTime: selectResult.data.selectedTime,
            fallback: selectResult.data.fallback
        }
    };
}

// --- Weekly Booking Cycle ---

/**
 * Book go and return shuttles for all configured working days in a single cycle.
 * Resumes from where it left off if some days are already booked in state.
 * Integrates with recovery.js for retry on failure.
 *
 * @returns {{ success: boolean, data?: { result: "success"|"partial", days: object }, error?: string }}
 */
function bookWeek() {
    var configResult = config.getConfig();
    if (!configResult.success) {
        return { success: false, error: "Config load failed: " + configResult.error };
    }

    var workingDays = configResult.data.workingDays;
    logger.log("INFO", MODULE_NAME, "Starting weekly booking cycle for " + workingDays.length + " days");

    // Read current state to detect already-booked days (resume support)
    var currentState = state.read();
    var currentWeek = currentState.currentWeek || {};
    var anyFallback = false;

    for (var i = 0; i < workingDays.length; i++) {
        var day = workingDays[i];
        var dayState = currentWeek[day] || {};

        // --- Go trip ---
        var goState = dayState.go || {};
        if (goState.status === "booked" || goState.status === "fallback") {
            logger.log("INFO", MODULE_NAME, "Day " + day + " go already booked, skipping");
            if (goState.status === "fallback") { anyFallback = true; }
        } else {
            var goResult = _bookTripWithRecovery(day, "go");
            if (!goResult.success) {
                logger.log("ERROR", MODULE_NAME, "Weekly cycle aborted: " + day + " go failed: " + goResult.error);
                recovery.resetAttempts();
                state.update({ lastBookingResult: "failed" });
                return { success: false, error: "Booking failed for " + day + " go: " + goResult.error };
            }
            if (goResult.data.fallback) { anyFallback = true; }

            // Update state for go trip
            var goUpdate = {};
            goUpdate["currentWeek"] = {};
            goUpdate.currentWeek[day] = {
                go: {
                    time: goResult.data.selectedTime,
                    status: goResult.data.fallback ? "fallback" : "booked",
                    actualTime: goResult.data.selectedTime
                }
            };
            if (goResult.data.fallback) {
                goUpdate.currentWeek[day].go.preferredTime = configResult.data.goTime;
            }
            state.update(goUpdate);
        }

        // --- Return trip ---
        // Re-read state in case go trip just updated it
        currentState = state.read();
        currentWeek = currentState.currentWeek || {};
        dayState = currentWeek[day] || {};
        var returnState = dayState["return"] || {};

        if (returnState.status === "booked" || returnState.status === "fallback") {
            logger.log("INFO", MODULE_NAME, "Day " + day + " return already booked, skipping");
            if (returnState.status === "fallback") { anyFallback = true; }
        } else {
            var returnResult = _bookTripWithRecovery(day, "return");
            if (!returnResult.success) {
                logger.log("ERROR", MODULE_NAME, "Weekly cycle aborted: " + day + " return failed: " + returnResult.error);
                recovery.resetAttempts();
                state.update({ lastBookingResult: "failed" });
                return { success: false, error: "Booking failed for " + day + " return: " + returnResult.error };
            }
            if (returnResult.data.fallback) { anyFallback = true; }

            // Update state for return trip
            var retUpdate = {};
            retUpdate["currentWeek"] = {};
            retUpdate.currentWeek[day] = {
                "return": {
                    time: returnResult.data.selectedTime,
                    status: returnResult.data.fallback ? "fallback" : "booked",
                    actualTime: returnResult.data.selectedTime
                }
            };
            if (returnResult.data.fallback) {
                retUpdate.currentWeek[day]["return"].preferredTime = configResult.data.returnTime;
            }
            state.update(retUpdate);
        }

        // Re-read updated state for logging
        currentState = state.read();
        currentWeek = currentState.currentWeek || {};
        var updatedDay = currentWeek[day] || {};
        var goTime = (updatedDay.go || {}).time || "?";
        var retTime = (updatedDay["return"] || {}).time || "?";
        logger.log("INFO", MODULE_NAME, "Day " + day + " go=" + goTime + " return=" + retTime);
    }

    // Final result tracking
    var bookingResult = anyFallback ? "partial" : "success";
    var today = new Date();
    var dateStr = today.getFullYear() + "-" +
        (today.getMonth() + 1 < 10 ? "0" : "") + (today.getMonth() + 1) + "-" +
        (today.getDate() < 10 ? "0" : "") + today.getDate();

    state.update({
        lastBookingDate: dateStr,
        lastBookingResult: bookingResult
    });

    if (bookingResult === "success") {
        logger.log("INFO", MODULE_NAME, "Weekly cycle complete - all preferred times booked");
    } else {
        logger.log("WARN", MODULE_NAME, "Weekly cycle complete - some fallback times used");
    }

    // Read final state for return data
    var finalState = state.read();

    // Send booking confirmation notification (Story 3-2)
    var confirmPayload = notifications.buildBookingConfirmation(finalState);
    if (confirmPayload.success) {
        var sendResult = notifications.send(confirmPayload);
        if (!sendResult.success) {
            logger.log("WARN", MODULE_NAME, "Booking confirmation notification failed: " + sendResult.error);
        }
    } else {
        logger.log("WARN", MODULE_NAME, "Failed to build booking confirmation: " + confirmPayload.error);
    }

    return {
        success: true,
        data: {
            result: bookingResult,
            days: finalState.currentWeek || {}
        }
    };
}

/**
 * Book a single trip with recovery retry logic.
 * Retries up to MAX_RETRIES via recovery.attemptRecovery loop.
 * @param {string} day
 * @param {string} tripType - "go" or "return"
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function _bookTripWithRecovery(day, tripType) {
    var bookFn = _startBookingFlowFn || startBookingFlow;
    var result = bookFn(day, tripType);

    if (result.success) {
        recovery.resetAttempts();
        return result;
    }

    var lastError = result.error;

    // Recovery retry loop
    while (true) {
        var recoveryResult = recovery.attemptRecovery("bookWeek:" + day + ":" + tripType);

        if (!recoveryResult.success || !(recoveryResult.data && recoveryResult.data.shouldRetry)) {
            return { success: false, error: "Recovery failed or max retries exceeded for " + day + " " + tripType + ": " + lastError };
        }

        var retryResult = bookFn(day, tripType);

        if (retryResult.success) {
            recovery.resetAttempts();
            return retryResult;
        }

        lastError = retryResult.error;
    }
}

// --- Test helpers ---

function _setPlatform(mockPlatform) { platform = mockPlatform; }
function _setMockCollectSlotTimes(fn) { _mockCollectSlotTimes = fn; }
function _setMockTapSlot(fn) { _mockTapSlot = fn; }
function _setStartBookingFlowFn(fn) { _startBookingFlowFn = fn; }
function _getConstants() { return { POLL_INTERVAL_MS: POLL_INTERVAL_MS, DEFAULT_MAX_POLL_ATTEMPTS: DEFAULT_MAX_POLL_ATTEMPTS, UBER_PACKAGE: UBER_PACKAGE }; }

module.exports = {
    launchUberApp: launchUberApp,
    navigateToShuttleScreen: navigateToShuttleScreen,
    selectDay: selectDay,
    tapSlotInUI: tapSlotInUI,
    pollForSlots: pollForSlots,
    startBookingFlow: startBookingFlow,
    bookWeek: bookWeek,
    _setPlatform: _setPlatform,
    _setMockCollectSlotTimes: _setMockCollectSlotTimes,
    _setMockTapSlot: _setMockTapSlot,
    _setStartBookingFlowFn: _setStartBookingFlowFn,
    _getConstants: _getConstants
};

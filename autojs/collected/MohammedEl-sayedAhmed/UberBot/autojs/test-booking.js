/**
 * test-booking.js — Tests for booking.js
 *
 * Run with Node.js: node autojs/test-booking.js
 * Tests navigation, polling, day selection, slot tap, and startBookingFlow with mocked dependencies.
 */

var fs = require("fs");
var path = require("path");

var passed = 0;
var failed = 0;

function assert(condition, message) {
    if (condition) {
        console.log("PASS: " + message);
        passed++;
    } else {
        console.log("FAIL: " + message);
        failed++;
    }
}

// --- Test infrastructure ---

var TEST_DIR = path.join(__dirname, "_test_booking_tmp");
var TEST_STATE_FILE = path.join(TEST_DIR, "state.json");
var TEST_CONFIG_FILE = path.join(TEST_DIR, "config.json");

function setupTestDir() {
    if (!fs.existsSync(TEST_DIR)) {
        fs.mkdirSync(TEST_DIR, { recursive: true });
    }
}

function cleanupTestDir() {
    if (fs.existsSync(TEST_DIR)) {
        var items = fs.readdirSync(TEST_DIR);
        for (var i = 0; i < items.length; i++) {
            fs.unlinkSync(path.join(TEST_DIR, items[i]));
        }
        fs.rmdirSync(TEST_DIR);
    }
}

function writeTestConfig(data) {
    setupTestDir();
    fs.writeFileSync(TEST_CONFIG_FILE, JSON.stringify(data, null, 2), "utf8");
}

function writeTestState(data) {
    setupTestDir();
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify(data, null, 2), "utf8");
}

// Suppress log output
var logCalls = [];
function resetLogs() { logCalls = []; }

// Mock element with click
var mockElement = { click: function () {} };

// Mock platform (no-op launch and sleep)
var mockPlatform = {
    launchApp: function () { return true; },
    sleep: function () { /* no-op */ }
};

// --- Mock UI responses (mutable, set before each test) ---
var mockUiResponses = {};

// Standard mock tap that always succeeds
function successMockTapSlot(selectedTime) {
    return { success: true, data: { tappedTime: selectedTime } };
}

/**
 * Fresh-load all modules with mocks already wired.
 * Sets up ui-verify mock BEFORE booking.js is loaded so booking captures the mocked version.
 */
function freshBooking() {
    // Clear all caches
    delete require.cache[require.resolve("./booking.js")];
    delete require.cache[require.resolve("./slot-selector.js")];
    delete require.cache[require.resolve("./ui-verify.js")];
    delete require.cache[require.resolve("./ui-elements.js")];
    delete require.cache[require.resolve("./recovery.js")];
    delete require.cache[require.resolve("./state.js")];
    delete require.cache[require.resolve("./config.js")];
    delete require.cache[require.resolve("./log.js")];

    // 1. Set up logger mock FIRST
    var logger = require("./log.js");
    logger.log = function (level, mod, msg) {
        logCalls.push({ level: level, module: mod, message: msg });
    };

    // 2. Set up ui-verify mock BEFORE booking.js is loaded
    var uiVerify = require("./ui-verify.js");
    uiVerify.find = function (elementName) {
        if (mockUiResponses[elementName] !== undefined) {
            var response = mockUiResponses[elementName];
            if (typeof response === "function") {
                return response();
            }
            return response;
        }
        return { success: false, error: "Mock: element not found: " + elementName };
    };

    // 3. Set up state to use test directory
    var stateModule = require("./state.js");
    stateModule._setStatePath(TEST_STATE_FILE);

    // 4. Set up config to use test file
    var configModule = require("./config.js");
    configModule.setConfigFilePath(TEST_CONFIG_FILE);

    // 5. NOW load booking.js — it will capture the mocked ui-verify
    var booking = require("./booking.js");
    booking._setPlatform(mockPlatform);
    booking._setMockTapSlot(successMockTapSlot);

    return booking;
}

// Helper: standard set of mocks for a complete successful booking flow
function fullFlowMocks() {
    return {
        homeTab: { success: true, data: { element: mockElement, matchedBy: "id" } },
        shuttleTab: { success: true, data: { element: mockElement, matchedBy: "id" } },
        shuttleSectionHeader: { success: true, data: { element: mockElement, matchedBy: "id" } },
        daySunday: { success: true, data: { element: mockElement, matchedBy: "id" } },
        dayMonday: { success: true, data: { element: mockElement, matchedBy: "id" } },
        dayTuesday: { success: true, data: { element: mockElement, matchedBy: "id" } },
        dayWednesday: { success: true, data: { element: mockElement, matchedBy: "id" } },
        dayThursday: { success: true, data: { element: mockElement, matchedBy: "id" } },
        timeSlotOption: { success: true, data: { element: {}, matchedBy: "id" } },
        confirmButton: { success: true, data: { element: mockElement, matchedBy: "id" } }
    };
}

// ========================================
// Test Setup
// ========================================
setupTestDir();
writeTestConfig({
    workingDays: ["Sun", "Mon", "Tue", "Wed", "Thu"],
    goTime: "08:00",
    returnTime: "17:00",
    pickupStop: "Stop A",
    dropoffStop: "Stop B"
});
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: { attemptCount: 0, failedStep: null }
});

// ========================================
// Test 5.5: Navigation step verification (mock ui-verify responses)
// ========================================
console.log("\n--- Test 5.5: Navigation step verification ---");
resetLogs();

mockUiResponses = {
    homeTab: { success: true, data: { element: mockElement, matchedBy: "id" } },
    shuttleTab: { success: true, data: { element: mockElement, matchedBy: "id" } },
    shuttleSectionHeader: { success: true, data: { element: mockElement, matchedBy: "id" } }
};
var booking = freshBooking();

var navResult = booking.navigateToShuttleScreen();
assert(navResult.success === true, "navigation succeeds when all elements found");
assert(navResult.data.screen === "shuttle", "data.screen is shuttle");

// Check logs
var infoLogs = logCalls.filter(function (l) { return l.level === "INFO" && l.module === "Booking"; });
assert(infoLogs.length >= 3, "at least 3 INFO logs for navigation steps");

// ========================================
// Test 5.6: Navigation failure at each step
// ========================================
console.log("\n--- Test 5.6: Navigation failure at each step ---");

// Failure at home screen
resetLogs();
mockUiResponses = {
    homeTab: { success: false, error: "Element not found: homeTab" }
};
booking = freshBooking();
navResult = booking.navigateToShuttleScreen();
assert(navResult.success === false, "fails when home screen not found");
assert(navResult.error.indexOf("Home screen not found") !== -1, "error mentions home screen");

// Failure at shuttle tab
resetLogs();
mockUiResponses = {
    homeTab: { success: true, data: { element: mockElement, matchedBy: "id" } },
    shuttleTab: { success: false, error: "Element not found: shuttleTab" }
};
booking = freshBooking();
navResult = booking.navigateToShuttleScreen();
assert(navResult.success === false, "fails when shuttle tab not found");
assert(navResult.error.indexOf("Shuttle tab not found") !== -1, "error mentions shuttle tab");

// Failure at shuttle screen verification
resetLogs();
mockUiResponses = {
    homeTab: { success: true, data: { element: mockElement, matchedBy: "id" } },
    shuttleTab: { success: true, data: { element: mockElement, matchedBy: "id" } },
    shuttleSectionHeader: { success: false, error: "Element not found: shuttleSectionHeader" }
};
booking = freshBooking();
navResult = booking.navigateToShuttleScreen();
assert(navResult.success === false, "fails when shuttle screen not verified");
assert(navResult.error.indexOf("Shuttle screen not loaded") !== -1, "error mentions shuttle screen");

// Failure on tap (click throws)
resetLogs();
var failClickElement = { click: function () { throw new Error("click failed"); } };
mockUiResponses = {
    homeTab: { success: true, data: { element: mockElement, matchedBy: "id" } },
    shuttleTab: { success: true, data: { element: failClickElement, matchedBy: "id" } },
    shuttleSectionHeader: { success: true, data: { element: mockElement, matchedBy: "id" } }
};
booking = freshBooking();
navResult = booking.navigateToShuttleScreen();
assert(navResult.success === false, "fails when tap throws");
assert(navResult.error.indexOf("Failed to tap shuttle tab") !== -1, "error mentions tap failure");

// ========================================
// Test: Day selection
// ========================================
console.log("\n--- Test: Day selection ---");

// Successful day selection
resetLogs();
mockUiResponses = {
    daySunday: { success: true, data: { element: mockElement, matchedBy: "id" } }
};
booking = freshBooking();
var dayResult = booking.selectDay("Sun");
assert(dayResult.success === true, "selectDay succeeds for Sun");
assert(dayResult.data.day === "Sun", "data.day is Sun");

// Day not found in UI
resetLogs();
mockUiResponses = {
    dayMonday: { success: false, error: "Element not found: dayMonday" }
};
booking = freshBooking();
dayResult = booking.selectDay("Mon");
assert(dayResult.success === false, "selectDay fails when element not found");
assert(dayResult.error.indexOf("Day selector not found") !== -1, "error mentions day selector");

// Unknown day abbreviation
resetLogs();
mockUiResponses = {};
booking = freshBooking();
dayResult = booking.selectDay("Fri");
assert(dayResult.success === false, "selectDay fails for unknown day");
assert(dayResult.error === "Unknown day: Fri", "error message for unknown day");

// Day tap throws
resetLogs();
mockUiResponses = {
    dayWednesday: { success: true, data: { element: failClickElement, matchedBy: "id" } }
};
booking = freshBooking();
dayResult = booking.selectDay("Wed");
assert(dayResult.success === false, "selectDay fails when tap throws");
assert(dayResult.error.indexOf("Failed to tap day selector") !== -1, "error mentions tap failure");

// ========================================
// Test 5.7: Polling behavior with eventual success
// ========================================
console.log("\n--- Test 5.7: Polling with eventual success ---");
resetLogs();

var pollAttempt = 0;
mockUiResponses = {
    timeSlotOption: function () {
        pollAttempt++;
        if (pollAttempt >= 3) {
            return { success: true, data: { element: {}, matchedBy: "id" } };
        }
        return { success: false, error: "Not found yet" };
    }
};
booking = freshBooking();
booking._setMockCollectSlotTimes(function () {
    if (pollAttempt >= 3) {
        return ["07:30", "08:00", "09:00"];
    }
    return [];
});

var pollResult = booking.pollForSlots(5, 0);
assert(pollResult.success === true, "polling succeeds on 3rd attempt");
assert(Array.isArray(pollResult.data), "returns array of slots");
assert(pollResult.data.length === 3, "returns 3 slots");
assert(pollResult.data[0] === "07:30", "first slot is 07:30");

// ========================================
// Test 5.8: Polling timeout (max attempts exceeded)
// ========================================
console.log("\n--- Test 5.8: Polling timeout ---");
resetLogs();

mockUiResponses = {
    timeSlotOption: { success: false, error: "No slots" }
};
booking = freshBooking();
booking._setMockCollectSlotTimes(function () { return []; });

pollResult = booking.pollForSlots(3, 0);
assert(pollResult.success === false, "polling fails after max attempts");
assert(pollResult.error === "Slots not available after 3 polls", "error message matches");

var pollLogs = logCalls.filter(function (l) { return l.message && l.message.indexOf("Polling for slots") !== -1; });
assert(pollLogs.length === 3, "logged 3 poll attempts");

// ========================================
// Test: pollForSlots input validation
// ========================================
console.log("\n--- Test: pollForSlots input validation ---");
resetLogs();
mockUiResponses = {
    timeSlotOption: { success: true, data: { element: {}, matchedBy: "id" } }
};
booking = freshBooking();
booking._setMockCollectSlotTimes(function () { return ["08:00"]; });

// Verify defaults exist
var constants = booking._getConstants();
assert(constants.POLL_INTERVAL_MS === 30000, "default POLL_INTERVAL_MS is 30000");
assert(constants.DEFAULT_MAX_POLL_ATTEMPTS === 10, "default MAX_POLL_ATTEMPTS is 10");

// NaN maxAttempts falls back to default (succeeds on first attempt)
pollResult = booking.pollForSlots(NaN, 0);
assert(pollResult.success === true, "NaN maxAttempts falls back to default");

// 0 maxAttempts falls back to default
resetLogs();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () { return ["08:00"]; });
mockUiResponses = {
    timeSlotOption: { success: true, data: { element: {}, matchedBy: "id" } }
};
pollResult = booking.pollForSlots(0, 0);
assert(pollResult.success === true, "0 maxAttempts falls back to default");

// Negative maxAttempts falls back to default
resetLogs();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () { return ["08:00"]; });
mockUiResponses = {
    timeSlotOption: { success: true, data: { element: {}, matchedBy: "id" } }
};
pollResult = booking.pollForSlots(-1, 0);
assert(pollResult.success === true, "-1 maxAttempts falls back to default");

// ========================================
// Test 5.9: startBookingFlow end-to-end (mocked dependencies)
// ========================================
console.log("\n--- Test 5.9: startBookingFlow end-to-end ---");
resetLogs();
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: { attemptCount: 0, failedStep: null }
});

mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () {
    return ["07:30", "08:00", "09:00"];
});

var flowResult = booking.startBookingFlow("Sun", "go");
assert(flowResult.success === true, "booking flow succeeds");
assert(flowResult.data.day === "Sun", "day is Sun");
assert(flowResult.data.tripType === "go", "tripType is go");
assert(flowResult.data.selectedTime === "08:00", "selected preferred time 08:00");
assert(flowResult.data.fallback === false, "no fallback needed");

// Verify state was updated
var stateContent = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
assert(stateContent.lastBookingResult !== null, "state.lastBookingResult was set");
assert(stateContent.lastBookingResult.day === "Sun", "state records booked day");
assert(stateContent.lastBookingResult.selectedTime === "08:00", "state records booked time");

// Test with fallback (return trip)
resetLogs();
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: { attemptCount: 0, failedStep: null }
});

mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () {
    return ["18:00", "19:00"];  // No 17:00 available
});

flowResult = booking.startBookingFlow("Mon", "return");
assert(flowResult.success === true, "booking flow with fallback succeeds");
assert(flowResult.data.selectedTime === "18:00", "selected earliest fallback 18:00");
assert(flowResult.data.fallback === true, "fallback is true");
assert(flowResult.data.tripType === "return", "tripType is return");

// Test flow failure at launch
resetLogs();
mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setPlatform({ launchApp: function () { return false; }, sleep: function () {} });
flowResult = booking.startBookingFlow("Sun", "go");
assert(flowResult.success === false, "flow fails when launch fails");
assert(flowResult.error.indexOf("Launch failed") !== -1, "error mentions launch");

// Test flow failure at navigation
resetLogs();
mockUiResponses = {
    homeTab: { success: false, error: "not found" }
};
booking = freshBooking();
flowResult = booking.startBookingFlow("Sun", "go");
assert(flowResult.success === false, "flow fails when navigation fails");
assert(flowResult.error.indexOf("Navigation failed") !== -1, "error mentions navigation");

// Test flow failure at day selection
resetLogs();
mockUiResponses = fullFlowMocks();
mockUiResponses.daySunday = { success: false, error: "not found" };
booking = freshBooking();
flowResult = booking.startBookingFlow("Sun", "go");
assert(flowResult.success === false, "flow fails when day selection fails");
assert(flowResult.error.indexOf("Day selection failed") !== -1, "error mentions day selection");

// Test flow failure at polling
resetLogs();
mockUiResponses = fullFlowMocks();
mockUiResponses.timeSlotOption = { success: false, error: "No slots" };
booking = freshBooking();
booking._setMockCollectSlotTimes(function () { return []; });
flowResult = booking.startBookingFlow("Sun", "go");
assert(flowResult.success === false, "flow fails when polling fails");
assert(flowResult.error.indexOf("Polling failed") !== -1, "error mentions polling");

// Test flow failure at slot selection (no slots after filter)
resetLogs();
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: { attemptCount: 0, failedStep: null }
});
mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () { return []; });
// timeSlotOption found but _collectSlotTimes returns empty → polling fails
flowResult = booking.startBookingFlow("Sun", "go");
assert(flowResult.success === false, "flow fails when no slots collected");

// Test flow failure at slot tap
resetLogs();
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: { attemptCount: 0, failedStep: null }
});
mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () { return ["08:00"]; });
booking._setMockTapSlot(function () { return { success: false, error: "Slot element not found" }; });
flowResult = booking.startBookingFlow("Sun", "go");
assert(flowResult.success === false, "flow fails when slot tap fails");
assert(flowResult.error.indexOf("Slot tap failed") !== -1, "error mentions slot tap");

// Test flow failure at confirm button
resetLogs();
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: { attemptCount: 0, failedStep: null }
});
mockUiResponses = fullFlowMocks();
mockUiResponses.confirmButton = { success: false, error: "Confirm button not found" };
booking = freshBooking();
booking._setMockCollectSlotTimes(function () { return ["08:00"]; });
flowResult = booking.startBookingFlow("Sun", "go");
assert(flowResult.success === false, "flow fails when confirm button not found");
assert(flowResult.error.indexOf("Confirm button not found") !== -1, "error mentions confirm button");

// Test confirm button tap throws
resetLogs();
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: { attemptCount: 0, failedStep: null }
});
mockUiResponses = fullFlowMocks();
mockUiResponses.confirmButton = { success: true, data: { element: failClickElement, matchedBy: "id" } };
booking = freshBooking();
booking._setMockCollectSlotTimes(function () { return ["08:00"]; });
flowResult = booking.startBookingFlow("Sun", "go");
assert(flowResult.success === false, "flow fails when confirm tap throws");
assert(flowResult.error.indexOf("Failed to tap confirm button") !== -1, "error mentions confirm tap failure");

// Test state update failure (booking still succeeds, logs WARN)
resetLogs();
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: { attemptCount: 0, failedStep: null }
});
mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () { return ["08:00"]; });
// Make state write fail by pointing to an invalid path
var stateModule = require("./state.js");
stateModule._setStatePath("/nonexistent/dir/state.json");
flowResult = booking.startBookingFlow("Sun", "go");
assert(flowResult.success === true, "booking succeeds even when state update fails");
var warnLogs = logCalls.filter(function (l) { return l.level === "WARN" && l.message && l.message.indexOf("State update failed") !== -1; });
assert(warnLogs.length === 1, "WARN log emitted for state update failure");

// ========================================
// Test: launchUberApp
// ========================================
console.log("\n--- Test: launchUberApp ---");
resetLogs();
mockUiResponses = {};
booking = freshBooking();

var launchResult = booking.launchUberApp();
assert(launchResult.success === true, "launch succeeds with mock");
assert(launchResult.data.launched === true, "data.launched is true");

// Launch failure
booking._setPlatform({ launchApp: function () { return false; }, sleep: function () {} });
launchResult = booking.launchUberApp();
assert(launchResult.success === false, "launch fails when launchApp returns false");

// Launch exception
booking._setPlatform({ launchApp: function () { throw new Error("App not installed"); }, sleep: function () {} });
launchResult = booking.launchUberApp();
assert(launchResult.success === false, "launch fails on exception");
assert(launchResult.error.indexOf("Launch exception") !== -1, "error mentions exception");

// Verify UBER_PACKAGE constant
assert(booking._getConstants().UBER_PACKAGE === "com.ubercab", "UBER_PACKAGE constant is com.ubercab");

// ========================================
// Cleanup & Summary
// ========================================
cleanupTestDir();

console.log("\n========================================");
console.log("Booking Tests: " + passed + " passed, " + failed + " failed");
console.log("========================================");

if (failed > 0) {
    process.exit(1);
}

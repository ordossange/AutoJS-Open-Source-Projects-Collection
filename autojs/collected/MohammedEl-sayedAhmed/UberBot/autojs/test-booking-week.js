/**
 * test-booking-week.js — Tests for bookWeek() in booking.js
 *
 * Run with Node.js: node autojs/test-booking-week.js
 * Tests weekly booking cycle, resume logic, result tracking, and recovery integration.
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

var TEST_DIR = path.join(__dirname, "_test_booking_week_tmp");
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

function readTestState() {
    return JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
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

// --- Mock UI responses ---
var mockUiResponses = {};

function successMockTapSlot(selectedTime) {
    return { success: true, data: { tappedTime: selectedTime } };
}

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

/**
 * Fresh-load all modules with mocks wired.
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

    var logger = require("./log.js");
    logger.log = function (level, mod, msg) {
        logCalls.push({ level: level, module: mod, message: msg });
    };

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

    var stateModule = require("./state.js");
    stateModule._setStatePath(TEST_STATE_FILE);

    var configModule = require("./config.js");
    configModule.setConfigFilePath(TEST_CONFIG_FILE);

    var booking = require("./booking.js");
    booking._setPlatform(mockPlatform);
    booking._setMockTapSlot(successMockTapSlot);

    return booking;
}

// ========================================
// Test Setup
// ========================================
setupTestDir();

// ========================================
// Test 4.1: Full week booking with all days successful, all preferred times
// ========================================
console.log("\n--- Test 4.1: Full week booking, all preferred times ---");
resetLogs();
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

mockUiResponses = fullFlowMocks();
var booking = freshBooking();
booking._setMockCollectSlotTimes(function () {
    return ["07:30", "08:00", "09:00", "17:00", "18:00"];
});

var result = booking.bookWeek();
assert(result.success === true, "bookWeek succeeds with all preferred times");
assert(result.data.result === "success", "result is 'success' when all preferred");
assert(result.data.days.Sun !== undefined, "Sun is in days");
assert(result.data.days.Thu !== undefined, "Thu is in days");

var st = readTestState();
assert(st.lastBookingResult === "success", "state lastBookingResult is 'success'");
assert(st.lastBookingDate !== null, "state lastBookingDate is set");

// Verify INFO log for starting
var startLog = logCalls.filter(function (l) {
    return l.level === "INFO" && l.message && l.message.indexOf("Starting weekly booking cycle for 5 days") !== -1;
});
assert(startLog.length === 1, "INFO log for starting weekly cycle");

// Verify INFO log for completion
var completeLog = logCalls.filter(function (l) {
    return l.level === "INFO" && l.message && l.message.indexOf("Weekly cycle complete - all preferred times booked") !== -1;
});
assert(completeLog.length === 1, "INFO log for successful completion");

// Verify per-day logs
var dayLogs = logCalls.filter(function (l) {
    return l.level === "INFO" && l.message && l.message.match(/^Day \w+ go=/) !== null;
});
assert(dayLogs.length === 5, "INFO log per day (5 days)");

// ========================================
// Test 4.2: Full week booking with some fallback times (partial result)
// ========================================
console.log("\n--- Test 4.2: Full week booking, some fallback times ---");
resetLogs();
writeTestConfig({
    workingDays: ["Sun", "Mon"],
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

mockUiResponses = fullFlowMocks();
booking = freshBooking();
// No 08:00 available — fallback will be used for go trips
booking._setMockCollectSlotTimes(function () {
    return ["07:30", "09:00", "17:00", "18:00"];
});

result = booking.bookWeek();
assert(result.success === true, "bookWeek succeeds with fallback times");
assert(result.data.result === "partial", "result is 'partial' when fallback used");

st = readTestState();
assert(st.lastBookingResult === "partial", "state lastBookingResult is 'partial'");

// Verify WARN log for partial
var warnLog = logCalls.filter(function (l) {
    return l.level === "WARN" && l.message && l.message.indexOf("Weekly cycle complete - some fallback times used") !== -1;
});
assert(warnLog.length === 1, "WARN log for partial completion");

// Check that state records actual booked times
assert(st.currentWeek.Sun.go.actualTime !== undefined, "Sun go has actualTime");
assert(st.currentWeek.Sun.go.status === "fallback", "Sun go status is fallback");

// ========================================
// Test 4.3: Resume after failure -- already-booked days are skipped
// ========================================
console.log("\n--- Test 4.3: Resume - already booked days skipped ---");
resetLogs();
writeTestConfig({
    workingDays: ["Sun", "Mon", "Tue"],
    goTime: "08:00",
    returnTime: "17:00",
    pickupStop: "Stop A",
    dropoffStop: "Stop B"
});
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {
        Sun: {
            go: { time: "08:00", status: "booked", actualTime: "08:00" },
            "return": { time: "17:00", status: "booked", actualTime: "17:00" }
        },
        Mon: {
            go: { time: "08:00", status: "booked", actualTime: "08:00" },
            "return": { time: "17:00", status: "booked", actualTime: "17:00" }
        }
    },
    retryState: { attemptCount: 0, failedStep: null }
});

mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () {
    return ["08:00", "17:00"];
});

result = booking.bookWeek();
assert(result.success === true, "resume bookWeek succeeds");
assert(result.data.result === "success", "result is success after resume");

// Verify that Sun and Mon were skipped (look for skip logs)
var skipLogs = logCalls.filter(function (l) {
    return l.message && l.message.indexOf("already booked, skipping") !== -1;
});
assert(skipLogs.length === 4, "4 skip logs (Sun go+return, Mon go+return)");

// Verify Tue was booked
st = readTestState();
assert(st.currentWeek.Tue !== undefined, "Tue is now in currentWeek");
assert(st.currentWeek.Tue.go.status === "booked", "Tue go was booked");
assert(st.currentWeek.Tue["return"].status === "booked", "Tue return was booked");

// ========================================
// Test 4.4: Resume with go booked but return not booked on a day
// ========================================
console.log("\n--- Test 4.4: Resume - go booked, return not booked ---");
resetLogs();
writeTestConfig({
    workingDays: ["Sun"],
    goTime: "08:00",
    returnTime: "17:00",
    pickupStop: "Stop A",
    dropoffStop: "Stop B"
});
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {
        Sun: {
            go: { time: "08:00", status: "booked", actualTime: "08:00" }
            // return is missing — needs to be booked
        }
    },
    retryState: { attemptCount: 0, failedStep: null }
});

mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () {
    return ["17:00", "18:00"];
});

result = booking.bookWeek();
assert(result.success === true, "resume with partial day succeeds");

// Go should be skipped
var goSkipLogs = logCalls.filter(function (l) {
    return l.message && l.message.indexOf("Day Sun go already booked") !== -1;
});
assert(goSkipLogs.length === 1, "Sun go was skipped");

// Return should be booked
st = readTestState();
assert(st.currentWeek.Sun["return"].status === "booked", "Sun return was booked");
assert(st.currentWeek.Sun["return"].time === "17:00", "Sun return time is 17:00");

// ========================================
// Test 4.5: Recovery integration - failure triggers attemptRecovery, retry resumes
// ========================================
console.log("\n--- Test 4.5: Recovery integration - retry after failure ---");
resetLogs();
writeTestConfig({
    workingDays: ["Sun"],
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

// First booking attempt for Sun go will fail, then succeed on retry
mockUiResponses = fullFlowMocks();
booking = freshBooking();

// Use _setStartBookingFlowFn to intercept internal calls
var originalStartBookingFlow = booking.startBookingFlow;
var callIndex = 0;
booking._setStartBookingFlowFn(function (day, tripType) {
    callIndex++;
    if (callIndex === 1) {
        // First call fails (Sun go)
        return { success: false, error: "Simulated failure" };
    }
    // All subsequent calls succeed
    return originalStartBookingFlow(day, tripType);
});

// Mock recovery to allow retry
var recoveryModule = require("./recovery.js");
recoveryModule._setPlatform({ forceStop: function () {}, sleep: function () {} });

booking._setMockCollectSlotTimes(function () {
    return ["08:00", "17:00"];
});

result = booking.bookWeek();
assert(result.success === true, "bookWeek succeeds after recovery retry");
assert(result.data.days.Sun !== undefined, "Sun was booked after recovery");

// P8: Verify resetAttempts was called (retry state should be reset)
st = readTestState();
assert(st.retryState.attemptCount === 0, "retryState.attemptCount reset to 0 after successful recovery");

// ========================================
// Test 4.6: Max retries exceeded - cycle aborts
// ========================================
console.log("\n--- Test 4.6: Max retries exceeded - cycle aborts ---");
resetLogs();
writeTestConfig({
    workingDays: ["Sun"],
    goTime: "08:00",
    returnTime: "17:00",
    pickupStop: "Stop A",
    dropoffStop: "Stop B"
});
writeTestState({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: { attemptCount: 3, failedStep: null }  // Already at max retries
});

mockUiResponses = fullFlowMocks();
booking = freshBooking();

// Use _setStartBookingFlowFn to make booking always fail
booking._setStartBookingFlowFn(function () {
    return { success: false, error: "Always fails" };
});

// Recovery should return shouldRetry: false since attempts already at max
recoveryModule = require("./recovery.js");
recoveryModule._setPlatform({ forceStop: function () {}, sleep: function () {} });

result = booking.bookWeek();
assert(result.success === false, "bookWeek fails when max retries exceeded");
assert(result.error.indexOf("Recovery failed or max retries exceeded") !== -1, "error mentions max retries");

// D1: Verify lastBookingResult is set to "failed" on abort
st = readTestState();
assert(st.lastBookingResult === "failed", "lastBookingResult is 'failed' after abort");

// P4: Verify ERROR log emitted on abort
var errorLogs = logCalls.filter(function (l) {
    return l.level === "ERROR" && l.message && l.message.indexOf("Weekly cycle aborted") !== -1;
});
assert(errorLogs.length === 1, "ERROR log emitted on abort");

// ========================================
// Test 4.7: State updates per day are correct
// ========================================
console.log("\n--- Test 4.7: State updates per day correct ---");
resetLogs();
writeTestConfig({
    workingDays: ["Sun", "Mon"],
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

mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () {
    return ["08:00", "17:00"];
});

result = booking.bookWeek();
st = readTestState();

assert(st.currentWeek.Sun.go.time === "08:00", "Sun go time is 08:00");
assert(st.currentWeek.Sun.go.status === "booked", "Sun go status is booked");
assert(st.currentWeek.Sun["return"].time === "17:00", "Sun return time is 17:00");
assert(st.currentWeek.Sun["return"].status === "booked", "Sun return status is booked");
assert(st.currentWeek.Mon.go.time === "08:00", "Mon go time is 08:00");
assert(st.currentWeek.Mon["return"].time === "17:00", "Mon return time is 17:00");

// ========================================
// Test 4.8: lastBookingResult is "success" vs "partial" correctly
// ========================================
console.log("\n--- Test 4.8: lastBookingResult success vs partial ---");

// Test success case
resetLogs();
writeTestConfig({
    workingDays: ["Sun"],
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

mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () {
    return ["08:00", "17:00"];
});

result = booking.bookWeek();
st = readTestState();
assert(st.lastBookingResult === "success", "lastBookingResult is 'success' when all preferred");

// Test partial case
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
    return ["09:00", "17:00"];  // No 08:00 — go will use fallback
});

result = booking.bookWeek();
st = readTestState();
assert(st.lastBookingResult === "partial", "lastBookingResult is 'partial' when fallback used");

// ========================================
// Test 4.9: lastBookingDate is set to today
// ========================================
console.log("\n--- Test 4.9: lastBookingDate is set to today ---");
resetLogs();
writeTestConfig({
    workingDays: ["Sun"],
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

mockUiResponses = fullFlowMocks();
booking = freshBooking();
booking._setMockCollectSlotTimes(function () {
    return ["08:00", "17:00"];
});

result = booking.bookWeek();
st = readTestState();

var today = new Date();
var expectedDate = today.getFullYear() + "-" +
    (today.getMonth() + 1 < 10 ? "0" : "") + (today.getMonth() + 1) + "-" +
    (today.getDate() < 10 ? "0" : "") + today.getDate();
assert(st.lastBookingDate === expectedDate, "lastBookingDate is today: " + expectedDate);

// ========================================
// Test 4.10: Run existing tests for regressions
// ========================================
console.log("\n--- Test 4.10: Regression check (existing booking tests) ---");
// This is verified by running test-booking.js separately
// Here we just verify bookWeek doesn't break existing module exports
resetLogs();
mockUiResponses = fullFlowMocks();
booking = freshBooking();
assert(typeof booking.launchUberApp === "function", "launchUberApp still exported");
assert(typeof booking.navigateToShuttleScreen === "function", "navigateToShuttleScreen still exported");
assert(typeof booking.selectDay === "function", "selectDay still exported");
assert(typeof booking.startBookingFlow === "function", "startBookingFlow still exported");
assert(typeof booking.bookWeek === "function", "bookWeek is exported");
assert(typeof booking.pollForSlots === "function", "pollForSlots still exported");

// ========================================
// Cleanup & Summary
// ========================================
cleanupTestDir();

console.log("\n========================================");
console.log("Booking Week Tests: " + passed + " passed, " + failed + " failed");
console.log("========================================");

if (failed > 0) {
    process.exit(1);
}

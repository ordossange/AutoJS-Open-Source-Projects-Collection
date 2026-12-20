/**
 * ride-check.test.js — Tests for Story 4.3: Uber Cancellation Detection
 *
 * Run with Node.js: node autojs/tests/ride-check.test.js
 * Tests cancellation detection, state updates, notification payloads,
 * and the all-confirmed path.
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

function deepEqual(a, b) {
    return JSON.stringify(a) === JSON.stringify(b);
}

// --- Test setup: redirect state.js to temp file ---
var TEST_DIR = path.join(__dirname, "_test_ridecheck_tmp");
var TEST_STATE_FILE = path.join(TEST_DIR, "state.json");

function setupTestDir() {
    if (!fs.existsSync(TEST_DIR)) {
        fs.mkdirSync(TEST_DIR, { recursive: true });
    }
}

function cleanupTestDir() {
    if (fs.existsSync(TEST_DIR)) {
        var files = fs.readdirSync(TEST_DIR);
        for (var i = 0; i < files.length; i++) {
            fs.unlinkSync(path.join(TEST_DIR, files[i]));
        }
        fs.rmdirSync(TEST_DIR);
    }
}

function writeState(stateObj) {
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify(stateObj, null, 2), "utf8");
}

function readState() {
    return JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
}

// Load modules
var stateModule = require("../state.js");
var rideCheck = require("../ride-check.js");

// Point state to test directory
stateModule._setStatePath(TEST_STATE_FILE);

// ================================================================
// Test 5.1: Cancellation detection updates state.json
// ================================================================
console.log("\n--- Test 5.1: Cancellation detection correctly identifies cancelled ride and updates state.json ---");

(function () {
    setupTestDir();

    // Set up state with one booked ride (Monday)
    writeState({
        lastBookingDate: null,
        lastBookingResult: null,
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" }
        },
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    });

    // Mock: navigate always succeeds, Mon cancelled, others confirmed
    rideCheck._setNavigateToRides(function () { return { success: true }; });
    rideCheck._setReadRideStatus(function (day) {
        if (day === "Mon") {
            return { success: true, data: { status: "cancelled", rawText: "driver cancelled" } };
        }
        return { success: true, data: { status: "confirmed", rawText: "confirmed" } };
    });

    var result = rideCheck.checkRideStatus();

    assert(result.success === true, "checkRideStatus returns success");
    assert(result.data.checked === 3, "Checked 3 rides");
    assert(deepEqual(result.data.cancelled, ["Mon"]), "Mon detected as cancelled");

    // Verify state was updated
    var updatedState = readState();
    assert(updatedState.currentWeek.Mon.status === "uber-cancelled", "Mon status updated to uber-cancelled in state.json");
    assert(updatedState.currentWeek.Sun.status === "booked", "Sun status remains booked");
    assert(updatedState.currentWeek.Tue.status === "booked", "Tue status remains booked");

    rideCheck._resetOverrides();
    cleanupTestDir();
})();

// ================================================================
// Test 5.2: High-priority notification sent for cancelled ride
// ================================================================
console.log("\n--- Test 5.2: High-priority notification sent for each cancelled ride with correct day name ---");

(function () {
    setupTestDir();

    // Build a cancellation alert for Monday
    var alert = rideCheck.buildCancellationAlert("Mon");

    assert(alert.success === true, "buildCancellationAlert returns success");
    assert(alert.data.title === "UberBot - Action Needed", "Title is 'UberBot - Action Needed'");
    assert(alert.data.body.indexOf("Monday") !== -1, "Body contains full day name 'Monday'");
    assert(alert.data.body.indexOf("Problem:") !== -1, "Body contains UX-DR8 'Problem:' prefix");
    assert(alert.data.body.indexOf("Make alternative commute arrangements") !== -1, "Body contains action instruction");
    assert(alert.data.priority === 4, "Priority is HIGH (4)");
    assert(alert.data.tint === "#F44336", "Tint is red (#F44336)");
    assert(alert.data.sound === true, "Sound is enabled");
    assert(alert.data.vibration === true, "Vibration is enabled");
    assert(alert.data.persistent === true, "Notification is persistent");
    assert(alert.data.notificationId === 1005, "Notification ID is 1005 (NOTIF_ID_RIDE_CANCELLED)");

    // Build for Thursday
    var thuAlert = rideCheck.buildCancellationAlert("Thu");
    assert(thuAlert.data.body.indexOf("Thursday") !== -1, "Thursday alert contains full day name 'Thursday'");

    // Build combined alert for multiple days
    var multiAlert = rideCheck.buildCancellationAlert(["Mon", "Wed"]);
    assert(multiAlert.success === true, "buildCancellationAlert with array returns success");
    assert(multiAlert.data.body.indexOf("Monday") !== -1, "Multi-day body contains 'Monday'");
    assert(multiAlert.data.body.indexOf("Wednesday") !== -1, "Multi-day body contains 'Wednesday'");
    assert(multiAlert.data.body.indexOf("shuttles") !== -1, "Multi-day body uses plural 'shuttles'");
    assert(multiAlert.data.body.indexOf("those days") !== -1, "Multi-day body uses 'those days' for arrangements");

    // Single day passed as array
    var singleArrayAlert = rideCheck.buildCancellationAlert(["Tue"]);
    assert(singleArrayAlert.data.body.indexOf("Tuesday") !== -1, "Single-array body contains 'Tuesday'");
    assert(singleArrayAlert.data.body.indexOf("shuttle.") !== -1, "Single-array body uses singular 'shuttle'");

    cleanupTestDir();
})();

// ================================================================
// Test 5.3: All-confirmed path produces INFO log and no notification
// ================================================================
console.log("\n--- Test 5.3: All-confirmed path produces INFO log and no notification ---");

(function () {
    setupTestDir();

    writeState({
        lastBookingDate: null,
        lastBookingResult: null,
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" }
        },
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    });

    // Mock: all rides confirmed
    rideCheck._setNavigateToRides(function () { return { success: true }; });
    rideCheck._setReadRideStatus(function () {
        return { success: true, data: { status: "confirmed", rawText: "confirmed" } };
    });

    var result = rideCheck.checkRideStatus();

    assert(result.success === true, "checkRideStatus returns success");
    assert(result.data.checked === 2, "Checked 2 rides");
    assert(deepEqual(result.data.cancelled, []), "No cancellations detected");

    // State should be unchanged (no uber-cancelled status)
    var updatedState = readState();
    assert(updatedState.currentWeek.Sun.status === "booked", "Sun still booked");
    assert(updatedState.currentWeek.Mon.status === "booked", "Mon still booked");

    // Verify no pendingNotification was set (state should not have one)
    assert(updatedState.pendingNotification === undefined || updatedState.pendingNotification === null, "No pending notification for all-confirmed");

    rideCheck._resetOverrides();
    cleanupTestDir();
})();

// ================================================================
// Test 5.4: main.js dispatcher routes "ridecheck" to checkRideStatus()
// ================================================================
console.log("\n--- Test 5.4: main.js dispatcher routes 'ridecheck' action ---");

(function () {
    setupTestDir();

    var mainModule = require("../main.js");

    // Verify "ridecheck" is in RECOGNIZED_ACTIONS
    assert(mainModule.RECOGNIZED_ACTIONS.indexOf("ridecheck") !== -1, "'ridecheck' is in RECOGNIZED_ACTIONS");

    // Set up state with no booked rides (so checkRideStatus returns quickly)
    writeState({
        lastBookingDate: null,
        lastBookingResult: null,
        currentWeek: {},
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    });

    // Mock navigation to prevent actual Uber app interaction
    rideCheck._setNavigateToRides(function () { return { success: true }; });
    rideCheck._setReadRideStatus(function () {
        return { success: true, data: { status: "confirmed", rawText: "confirmed" } };
    });

    var result = mainModule.dispatch("ridecheck");

    assert(result.success === true, "dispatch('ridecheck') returns success");
    assert(result.data.checked === 0, "No rides checked (empty state)");
    assert(deepEqual(result.data.cancelled, []), "No cancellations");

    rideCheck._resetOverrides();
    cleanupTestDir();
})();

// ================================================================
// Test 5.5: Multiple cancellations in one check
// ================================================================
console.log("\n--- Test 5.5: Multiple cancellations in one check ---");

(function () {
    setupTestDir();

    writeState({
        lastBookingDate: null,
        lastBookingResult: null,
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" }
        },
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    });

    // Mock: Mon and Wed cancelled, others confirmed
    rideCheck._setNavigateToRides(function () { return { success: true }; });
    rideCheck._setReadRideStatus(function (day) {
        if (day === "Mon" || day === "Wed") {
            return { success: true, data: { status: "cancelled", rawText: "cancelled by driver" } };
        }
        return { success: true, data: { status: "confirmed", rawText: "confirmed" } };
    });

    var result = rideCheck.checkRideStatus();

    assert(result.success === true, "checkRideStatus returns success with multiple cancellations");
    assert(result.data.checked === 5, "Checked all 5 rides");
    assert(deepEqual(result.data.cancelled, ["Mon", "Wed"]), "Mon and Wed both detected as cancelled");

    // Verify state updates
    var updatedState = readState();
    assert(updatedState.currentWeek.Mon.status === "uber-cancelled", "Mon status is uber-cancelled");
    assert(updatedState.currentWeek.Wed.status === "uber-cancelled", "Wed status is uber-cancelled");
    assert(updatedState.currentWeek.Sun.status === "booked", "Sun still booked");
    assert(updatedState.currentWeek.Tue.status === "booked", "Tue still booked");
    assert(updatedState.currentWeek.Thu.status === "booked", "Thu still booked");

    rideCheck._resetOverrides();
    cleanupTestDir();
})();

// ================================================================
// Test 5.6: getBookedDays skips non-booked statuses
// ================================================================
console.log("\n--- Test 5.6: getBookedDays only returns days with 'booked' status ---");

(function () {
    setupTestDir();

    writeState({
        lastBookingDate: null,
        lastBookingResult: null,
        currentWeek: {
            Sun: { status: "booked" },
            Mon: { status: "cancelled" },
            Tue: { status: "uber-cancelled" },
            Wed: { status: "booked" },
            Thu: { status: "skipped" }
        },
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    });

    var result = rideCheck.getBookedDays();

    assert(result.success === true, "getBookedDays returns success");
    assert(deepEqual(result.data.bookedDays, ["Sun", "Wed"]), "Only Sun and Wed returned (both 'booked')");

    cleanupTestDir();
})();

// ================================================================
// Test 5.7: No booked rides returns early with checked=0
// ================================================================
console.log("\n--- Test 5.7: No booked rides returns early with checked=0 ---");

(function () {
    setupTestDir();

    writeState({
        lastBookingDate: null,
        lastBookingResult: null,
        currentWeek: {},
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    });

    rideCheck._setNavigateToRides(function () { return { success: true }; });

    var result = rideCheck.checkRideStatus();

    assert(result.success === true, "Returns success with no booked rides");
    assert(result.data.checked === 0, "Zero rides checked");
    assert(deepEqual(result.data.cancelled, []), "Empty cancelled array");

    rideCheck._resetOverrides();
    cleanupTestDir();
})();

// ================================================================
// Test 5.8: Navigation failure returns error
// ================================================================
console.log("\n--- Test 5.8: Navigation failure returns error ---");

(function () {
    setupTestDir();

    writeState({
        lastBookingDate: null,
        lastBookingResult: null,
        currentWeek: {
            Mon: { status: "booked" }
        },
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    });

    // Mock: navigation fails
    rideCheck._setNavigateToRides(function () { return { success: false, error: "Cannot navigate to rides screen" }; });

    var result = rideCheck.checkRideStatus();

    assert(result.success === false, "Returns failure when navigation fails");
    assert(result.error === "Cannot navigate to rides screen", "Error message propagated");

    rideCheck._resetOverrides();
    cleanupTestDir();
})();

// ================================================================
// Test 5.9: Config toggle disables ride check
// ================================================================
console.log("\n--- Test 5.9: Config toggle disables ride check ---");

(function () {
    setupTestDir();

    // Write a config file that disables ride check
    var configModule = require("../config.js");
    var TEST_CONFIG_FILE = path.join(TEST_DIR, "ubot-config.json");
    fs.writeFileSync(TEST_CONFIG_FILE, JSON.stringify({ rideCheckEnabled: false }), "utf8");
    configModule.setConfigFilePath(TEST_CONFIG_FILE);

    writeState({
        lastBookingDate: null,
        lastBookingResult: null,
        currentWeek: {
            Mon: { status: "booked" }
        },
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    });

    rideCheck._setNavigateToRides(function () { return { success: true }; });
    rideCheck._setReadRideStatus(function () {
        return { success: true, data: { status: "confirmed", rawText: "confirmed" } };
    });

    var result = rideCheck.checkRideStatus();

    assert(result.success === true, "Returns success when disabled via config");
    assert(result.data.checked === 0, "Zero rides checked when disabled");
    assert(deepEqual(result.data.cancelled, []), "Empty cancelled array when disabled");

    // Re-enable for remaining tests
    fs.writeFileSync(TEST_CONFIG_FILE, JSON.stringify({ rideCheckEnabled: true }), "utf8");
    var enabledResult = rideCheck.checkRideStatus();
    assert(enabledResult.data.checked === 1, "Rides checked when re-enabled");

    rideCheck._resetOverrides();
    // Reset config path to avoid affecting other tests
    configModule.setConfigFilePath("/sdcard/Scripts/autojs/ubot-config.json");
    cleanupTestDir();
})();

// ================================================================
// Test 5.10: Empty status text treated as unknown (not confirmed)
// ================================================================
console.log("\n--- Test 5.10: Empty status text treated as unknown ---");

(function () {
    setupTestDir();

    writeState({
        lastBookingDate: null,
        lastBookingResult: null,
        currentWeek: {
            Mon: { status: "booked" }
        },
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    });

    rideCheck._setNavigateToRides(function () { return { success: true }; });
    rideCheck._setReadRideStatus(function () {
        // Simulate empty status text — readRideStatus now returns failure for empty text
        return { success: false, error: "Empty status text for Monday" };
    });

    var result = rideCheck.checkRideStatus();

    assert(result.success === true, "checkRideStatus returns success even with unreadable status");
    assert(result.data.checked === 1, "Checked 1 ride");
    assert(deepEqual(result.data.cancelled, []), "Empty status not treated as cancellation");

    // Verify state unchanged — Mon should still be booked
    var updatedState = readState();
    assert(updatedState.currentWeek.Mon.status === "booked", "Mon still booked (not falsely confirmed or cancelled)");

    rideCheck._resetOverrides();
    cleanupTestDir();
})();

// ================================================================
// Test 5.11: Combined notification for multiple cancellations in checkRideStatus
// ================================================================
console.log("\n--- Test 5.11: Single combined notification for multiple cancellations ---");

(function () {
    setupTestDir();

    writeState({
        lastBookingDate: null,
        lastBookingResult: null,
        currentWeek: {
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, status: "booked" },
            Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, status: "booked" }
        },
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    });

    rideCheck._setNavigateToRides(function () { return { success: true }; });
    rideCheck._setReadRideStatus(function (day) {
        return { success: true, data: { status: "cancelled", rawText: "cancelled" } };
    });

    var result = rideCheck.checkRideStatus();

    assert(result.success === true, "checkRideStatus returns success");
    assert(deepEqual(result.data.cancelled, ["Mon", "Wed"]), "Both days cancelled");

    // Verify the pending notification contains both days
    var updatedState = readState();
    var notif = updatedState.pendingNotification;
    assert(notif !== null && notif !== undefined, "pendingNotification is set");
    assert(notif.body.indexOf("Monday") !== -1, "Combined notification mentions Monday");
    assert(notif.body.indexOf("Wednesday") !== -1, "Combined notification mentions Wednesday");
    assert(notif.body.indexOf("shuttles") !== -1, "Combined notification uses plural 'shuttles'");

    rideCheck._resetOverrides();
    cleanupTestDir();
})();

// ================================================================
// Summary
// ================================================================
console.log("\n========================================");
console.log("Ride Check Tests Complete: " + passed + " passed, " + failed + " failed");
console.log("========================================");

if (failed > 0) {
    process.exit(1);
}

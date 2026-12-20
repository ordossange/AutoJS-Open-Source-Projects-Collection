/**
 * retry.test.js — Tests for Story 4.1: Network Retry Module
 *
 * Run with Node.js: node autojs/tests/retry.test.js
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

// --- Test setup: redirect state.js to temp file ---
var TEST_DIR = path.join(__dirname, "_test_retry_tmp");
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

// Load modules
var stateModule = require("../state.js");
var retry = require("../retry.js");

// Point state to test directory and override sleep to be instant
stateModule._setStatePath(TEST_STATE_FILE);

var sleepCalls = [];
retry._setSleep(function (ms) {
    sleepCalls.push(ms);
    // No actual sleep — instant for testing
});

function resetSleepCalls() {
    sleepCalls = [];
}

// ================================================================
// Test 4.1: Retry on failure then success
// ================================================================
console.log("\n--- Test 4.1: Retry on failure then success ---");

(function () {
    setupTestDir();
    resetSleepCalls();

    var callCount = 0;
    var operation = function () {
        callCount++;
        if (callCount <= 2) {
            return { success: false, error: "Network error" };
        }
        return { success: true, data: "booking confirmed" };
    };

    var result = retry.withRetry(operation);

    assert(result.success === true, "withRetry returns success after retries");
    assert(result.retriesNeeded === 2, "retriesNeeded is 2 (failed twice, succeeded third)");
    assert(result.data === "booking confirmed", "data is returned from successful operation");
    assert(callCount === 3, "operation was called 3 times total");
    assert(sleepCalls.length === 2, "sleep was called 2 times (between retries)");

    cleanupTestDir();
})();

// ================================================================
// Test 4.2: Retry exhaustion after 15 attempts
// ================================================================
console.log("\n--- Test 4.2: Retry exhaustion after 15 attempts ---");

(function () {
    setupTestDir();
    resetSleepCalls();

    var callCount = 0;
    var operation = function () {
        callCount++;
        return { success: false, error: "Network error" };
    };

    var result = retry.withRetry(operation);

    assert(result.success === false, "withRetry returns failure after exhaustion");
    assert(result.error === "Retries exhausted after 30 minutes", "error message matches spec");
    assert(result.attempts === 15, "attempts is 15");
    assert(callCount === 15, "operation was called exactly 15 times");
    assert(sleepCalls.length === 14, "sleep called 14 times (between attempts 2-15)");

    cleanupTestDir();
})();

// ================================================================
// Test 4.3: Notification sent on first failure only
// ================================================================
console.log("\n--- Test 4.3: Notification on first failure only ---");

(function () {
    setupTestDir();
    resetSleepCalls();

    // Track notifications by reading state after each operation call
    var callCount = 0;
    var notificationStates = [];
    var operation = function () {
        callCount++;
        // Read state to capture notification writes
        var currentState = stateModule.read();
        notificationStates.push(currentState.pendingNotification);
        if (callCount <= 3) {
            return { success: false, error: "Network error" };
        }
        return { success: true, data: "ok" };
    };

    var result = retry.withRetry(operation);

    // After withRetry completes, check that state has a pending notification
    // The first failure triggers a notification write
    assert(result.success === true, "operation eventually succeeds");

    // Verify that a notification was sent (written to state) after first failure
    // The notification is sent between attempt 1 failure and attempt 2
    // By attempt 2, state should have the notification
    var stateAfter = stateModule.read();
    // The exhaustion notification is NOT sent since we succeeded
    // The first-failure notification body should contain "No internet"
    // We verify by checking that at least one notification was written
    assert(notificationStates.length >= 2, "operation called multiple times");
    // After first failure, notification was queued; by second call it should be in state
    var secondCallState = notificationStates[1];
    assert(
        secondCallState && secondCallState.body && secondCallState.body.indexOf("No internet") !== -1,
        "First failure notification contains 'No internet'"
    );

    cleanupTestDir();
})();

// ================================================================
// Test 4.4: High-priority notification on exhaustion
// ================================================================
console.log("\n--- Test 4.4: High-priority notification on exhaustion ---");

(function () {
    setupTestDir();
    resetSleepCalls();

    var operation = function () {
        return { success: false, error: "Network error" };
    };

    retry.withRetry(operation);

    // Check state for the exhaustion notification
    var stateAfter = stateModule.read();
    var notif = stateAfter.pendingNotification;

    assert(notif !== null && notif !== undefined, "Exhaustion notification is written to state");
    assert(notif && notif.title === "UberBot - Action Needed", "Exhaustion notification title is 'UberBot - Action Needed'");
    assert(notif && notif.body && notif.body.indexOf("Book your shuttle manually") !== -1, "Exhaustion body tells user to book manually");
    assert(notif && notif.priority === 4, "Exhaustion notification has high priority (4)");
    assert(notif && notif.persistent === true, "Exhaustion notification is persistent");

    cleanupTestDir();
})();

// ================================================================
// Test 4.5: Successful operation with no retry needed
// ================================================================
console.log("\n--- Test 4.5: No retry needed ---");

(function () {
    setupTestDir();
    resetSleepCalls();

    var callCount = 0;
    var operation = function () {
        callCount++;
        return { success: true, data: { booked: true } };
    };

    var result = retry.withRetry(operation);

    assert(result.success === true, "withRetry returns success immediately");
    assert(result.retriesNeeded === 0, "retriesNeeded is 0");
    assert(result.data && result.data.booked === true, "data is returned from operation");
    assert(callCount === 1, "operation called exactly once");
    assert(sleepCalls.length === 0, "no sleep calls when no retry needed");

    cleanupTestDir();
})();

// ================================================================
// Test: Operation throws error is caught and retried
// ================================================================
console.log("\n--- Test: Thrown errors are caught and retried ---");

(function () {
    setupTestDir();
    resetSleepCalls();

    var callCount = 0;
    var operation = function () {
        callCount++;
        if (callCount === 1) {
            throw new Error("Connection refused");
        }
        return { success: true, data: "recovered" };
    };

    var result = retry.withRetry(operation);

    assert(result.success === true, "withRetry succeeds after thrown error");
    assert(result.retriesNeeded === 1, "retriesNeeded is 1");
    assert(result.data === "recovered", "data from successful attempt is returned");

    cleanupTestDir();
})();

// ================================================================
// Test: Sleep duration adjusts for operation execution time
// ================================================================
console.log("\n--- Test: Sleep duration adjusts for operation time ---");

(function () {
    setupTestDir();
    resetSleepCalls();

    var callCount = 0;
    var operation = function () {
        callCount++;
        if (callCount <= 1) {
            return { success: false, error: "fail" };
        }
        return { success: true, data: "ok" };
    };

    retry.withRetry(operation);

    // Sleep should be close to RETRY_INTERVAL_MS (120000) minus operation time
    // Since our operations are near-instant, sleep should be ~120000
    assert(sleepCalls.length === 1, "one sleep call between two attempts");
    assert(sleepCalls[0] > 0, "sleep duration is positive");
    assert(sleepCalls[0] <= 120000, "sleep duration does not exceed interval");

    cleanupTestDir();
})();

// ================================================================
// Test: Constants are exported correctly
// ================================================================
console.log("\n--- Test: Constants exported correctly ---");

(function () {
    assert(retry.RETRY_INTERVAL_MS === 120000, "RETRY_INTERVAL_MS is 120000");
    assert(retry.MAX_RETRIES === 15, "MAX_RETRIES is 15");
    assert(retry.RETRY_TOLERANCE_MS === 10000, "RETRY_TOLERANCE_MS is 10000");
})();

// ================================================================
// Summary
// ================================================================
console.log("\n========================================");
console.log("Retry Tests: " + passed + " passed, " + failed + " failed");
console.log("========================================");

if (failed > 0) {
    process.exit(1);
}

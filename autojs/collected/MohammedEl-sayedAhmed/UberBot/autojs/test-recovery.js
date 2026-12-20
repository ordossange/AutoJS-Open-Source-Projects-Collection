/**
 * test-recovery.js — Tests for Story 2.2: Error Recovery Module
 *
 * Run with Node.js: node autojs/test-recovery.js
 * Tests attemptRecovery, max retry limit, resetAttempts, force-close,
 * delay, state updates, and log messages.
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

// Test directory setup
var TEST_DIR = path.join(__dirname, "_test_recovery_tmp");
var TEST_STATE_FILE = path.join(TEST_DIR, "state.json");

function setupTestDir() {
    if (!fs.existsSync(TEST_DIR)) {
        fs.mkdirSync(TEST_DIR, { recursive: true });
    }
}

function writeTestState(data) {
    setupTestDir();
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify(data, null, 2), "utf8");
}

function removeTestState() {
    if (fs.existsSync(TEST_STATE_FILE)) { fs.unlinkSync(TEST_STATE_FILE); }
    var bak = TEST_STATE_FILE + ".bak";
    if (fs.existsSync(bak)) { fs.unlinkSync(bak); }
    var tmp = TEST_STATE_FILE + ".tmp";
    if (fs.existsSync(tmp)) { fs.unlinkSync(tmp); }
}

function cleanupTestDir() {
    removeTestState();
    if (fs.existsSync(TEST_DIR)) {
        var remaining = fs.readdirSync(TEST_DIR);
        for (var i = 0; i < remaining.length; i++) {
            fs.unlinkSync(path.join(TEST_DIR, remaining[i]));
        }
        fs.rmdirSync(TEST_DIR);
    }
}

// Fresh require to reset module state
function freshRecovery() {
    delete require.cache[require.resolve("./recovery.js")];
    delete require.cache[require.resolve("./state.js")];
    delete require.cache[require.resolve("./log.js")];
    var state = require("./state.js");
    state._setStatePath(TEST_STATE_FILE);
    var recovery = require("./recovery.js");
    return recovery;
}

// Mock platform that tracks calls
function createMockPlatform() {
    var mock = {
        forceStopCalls: [],
        sleepCalls: [],
        forceStop: function (pkg) { mock.forceStopCalls.push(pkg); },
        sleep: function (ms) { mock.sleepCalls.push(ms); }
    };
    return mock;
}

// Capture log output
var logOutput = [];
var originalLog = console.log;
function captureStart() {
    logOutput = [];
    console.log = function () {
        var msg = Array.prototype.join.call(arguments, " ");
        logOutput.push(msg);
        originalLog.apply(console, arguments);
    };
}
function captureStop() {
    console.log = originalLog;
}
function hasLogContaining(substring) {
    for (var i = 0; i < logOutput.length; i++) {
        if (logOutput[i].indexOf(substring) !== -1) {
            return true;
        }
    }
    return false;
}

// Read state file directly for verification
function readStateFile() {
    var content = fs.readFileSync(TEST_STATE_FILE, "utf8");
    return JSON.parse(content);
}

var DEFAULT_STATE = {
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: {
        attemptCount: 0,
        lastAttempt: null,
        failedStep: null
    }
};

// ===== TESTS =====

console.log("=== test-recovery.js ===\n");

// --- Test 4.1: attemptRecovery increments counter from 0 to 1 ---
(function () {
    console.log("--- Test: attemptRecovery increments counter from 0 to 1 ---");
    setupTestDir();
    removeTestState();
    writeTestState(DEFAULT_STATE);

    var recovery = freshRecovery();
    var mock = createMockPlatform();
    recovery._setPlatform(mock);

    var result = recovery.attemptRecovery("selectSlot");

    assert(result.success === true, "attemptRecovery returns success on first call");
    assert(result.data.shouldRetry === true, "shouldRetry is true on first attempt");
    assert(result.data.attemptCount === 1, "attemptCount incremented from 0 to 1");

    // Verify state was persisted
    var savedState = readStateFile();
    assert(savedState.retryState.attemptCount === 1, "state.json reflects attemptCount 1");
    assert(savedState.retryState.failedStep === "selectSlot", "state.json records failedStep");

    removeTestState();
})();

// --- Test 4.2: attemptRecovery increments across multiple calls (1→2, 2→3) ---
(function () {
    console.log("\n--- Test: attemptRecovery increments across multiple calls ---");
    setupTestDir();
    removeTestState();
    writeTestState(DEFAULT_STATE);

    var recovery = freshRecovery();
    var mock = createMockPlatform();
    recovery._setPlatform(mock);

    // Call 1: 0 → 1
    var r1 = recovery.attemptRecovery("step1");
    assert(r1.data.attemptCount === 1, "First call: count goes to 1");

    // Call 2: 1 → 2
    var r2 = recovery.attemptRecovery("step2");
    assert(r2.success === true, "Second call succeeds");
    assert(r2.data.attemptCount === 2, "Second call: count goes to 2");
    assert(r2.data.shouldRetry === true, "shouldRetry still true at attempt 2");

    // Call 3: 2 → 3
    var r3 = recovery.attemptRecovery("step3");
    assert(r3.success === true, "Third call succeeds");
    assert(r3.data.attemptCount === 3, "Third call: count goes to 3");
    assert(r3.data.shouldRetry === true, "shouldRetry still true at attempt 3");

    // Verify state persistence
    var savedState = readStateFile();
    assert(savedState.retryState.attemptCount === 3, "state.json reflects attemptCount 3");
    assert(savedState.retryState.failedStep === "step3", "state.json records last failedStep");

    removeTestState();
})();

// --- Test 4.3: max retries exceeded on 4th call returns failure ---
(function () {
    console.log("\n--- Test: max retries exceeded on 4th call ---");
    setupTestDir();
    removeTestState();

    // Pre-set state with 3 attempts already made
    var stateWith3 = JSON.parse(JSON.stringify(DEFAULT_STATE));
    stateWith3.retryState.attemptCount = 3;
    stateWith3.retryState.failedStep = "previousStep";
    writeTestState(stateWith3);

    var recovery = freshRecovery();
    var mock = createMockPlatform();
    recovery._setPlatform(mock);

    captureStart();
    var result = recovery.attemptRecovery("anotherStep");
    captureStop();

    assert(result.success === false, "4th attempt returns success: false");
    assert(result.error === "Max retries exceeded", "error message is 'Max retries exceeded'");
    assert(result.data.shouldRetry === false, "shouldRetry is false after max retries");
    assert(result.data.attemptCount === 3, "attemptCount stays at 3");

    // Force-close should NOT be called when max retries exceeded
    assert(mock.forceStopCalls.length === 0, "forceStop not called when max retries exceeded");

    removeTestState();
})();

// --- Test 4.4: resetAttempts clears state back to 0 ---
(function () {
    console.log("\n--- Test: resetAttempts clears state back to 0 ---");
    setupTestDir();
    removeTestState();

    // Set up state with some attempts
    var stateWithAttempts = JSON.parse(JSON.stringify(DEFAULT_STATE));
    stateWithAttempts.retryState.attemptCount = 2;
    stateWithAttempts.retryState.failedStep = "someStep";
    writeTestState(stateWithAttempts);

    var recovery = freshRecovery();

    var result = recovery.resetAttempts();

    assert(result.success === true, "resetAttempts returns success");
    assert("data" in result, "resetAttempts returns data property");
    assert(result.data === null, "resetAttempts data is null");

    var savedState = readStateFile();
    assert(savedState.retryState.attemptCount === 0, "attemptCount reset to 0");
    assert(savedState.retryState.failedStep === null, "failedStep reset to null");

    removeTestState();
})();

// --- Test 4.5: failedStep is recorded correctly in state ---
(function () {
    console.log("\n--- Test: failedStep is recorded correctly ---");
    setupTestDir();
    removeTestState();
    writeTestState(DEFAULT_STATE);

    var recovery = freshRecovery();
    var mock = createMockPlatform();
    recovery._setPlatform(mock);

    recovery.attemptRecovery("navigateToBooking");

    var savedState = readStateFile();
    assert(savedState.retryState.failedStep === "navigateToBooking", "failedStep recorded as 'navigateToBooking'");

    // Second call updates failedStep
    recovery.attemptRecovery("selectTimeSlot");
    savedState = readStateFile();
    assert(savedState.retryState.failedStep === "selectTimeSlot", "failedStep updated to 'selectTimeSlot'");

    removeTestState();
})();

// --- Test 4.6: force-close is called (mock verification) ---
(function () {
    console.log("\n--- Test: force-close is called ---");
    setupTestDir();
    removeTestState();
    writeTestState(DEFAULT_STATE);

    var recovery = freshRecovery();
    var mock = createMockPlatform();
    recovery._setPlatform(mock);

    recovery.attemptRecovery("testStep");

    assert(mock.forceStopCalls.length === 1, "forceStop called exactly once");
    assert(mock.forceStopCalls[0] === "com.ubercab", "forceStop called with 'com.ubercab'");

    // Second recovery call
    recovery.attemptRecovery("testStep2");
    assert(mock.forceStopCalls.length === 2, "forceStop called twice after two recoveries");
    assert(mock.forceStopCalls[1] === "com.ubercab", "second forceStop also with 'com.ubercab'");

    removeTestState();
})();

// --- Test: forceStop throwing returns error without crashing ---
(function () {
    console.log("\n--- Test: forceStop throwing returns error without crashing ---");
    setupTestDir();
    removeTestState();
    writeTestState(DEFAULT_STATE);

    var recovery = freshRecovery();
    var throwingMock = {
        forceStop: function () { throw new Error("Permission denied"); },
        sleep: function () { }
    };
    recovery._setPlatform(throwingMock);

    captureStart();
    var result = recovery.attemptRecovery("testStep");
    captureStop();

    assert(result.success === false, "forceStop failure returns success: false");
    assert(result.error.indexOf("forceStop failed") !== -1, "error message mentions forceStop failed");
    assert(hasLogContaining("[ERROR]") && hasLogContaining("forceStop failed"), "ERROR logged on forceStop failure");

    // Verify state was NOT updated (counter not incremented)
    var savedState = readStateFile();
    assert(savedState.retryState.attemptCount === 0, "attemptCount not incremented when forceStop fails");

    removeTestState();
})();

// --- Test 4.7: delay is applied (mock sleep) ---
(function () {
    console.log("\n--- Test: delay is applied ---");
    setupTestDir();
    removeTestState();
    writeTestState(DEFAULT_STATE);

    var recovery = freshRecovery();
    var constants = recovery._getConstants();
    var mock = createMockPlatform();
    recovery._setPlatform(mock);

    recovery.attemptRecovery("testStep");

    assert(mock.sleepCalls.length === 1, "sleep called exactly once");
    assert(mock.sleepCalls[0] === constants.RECOVERY_DELAY_MS, "sleep called with RECOVERY_DELAY_MS (" + constants.RECOVERY_DELAY_MS + "ms)");

    removeTestState();
})();

// --- Test 4.8: log messages at correct levels ---
(function () {
    console.log("\n--- Test: log messages at correct levels ---");
    setupTestDir();
    removeTestState();
    writeTestState(DEFAULT_STATE);

    var recovery = freshRecovery();
    var mock = createMockPlatform();
    recovery._setPlatform(mock);

    // Test INFO log on successful recovery
    captureStart();
    recovery.attemptRecovery("stepA");
    captureStop();

    assert(hasLogContaining("[INFO]") && hasLogContaining("Recovery: Uber force-closed, ready to retry"), "INFO log emitted on successful recovery");
    assert(hasLogContaining("attempt 1/3"), "Log includes attempt count");

    // Test ERROR log on max retries exceeded
    // Set state to 3 attempts
    var stateMax = JSON.parse(JSON.stringify(DEFAULT_STATE));
    stateMax.retryState.attemptCount = 3;
    writeTestState(stateMax);

    recovery = freshRecovery();
    mock = createMockPlatform();
    recovery._setPlatform(mock);

    captureStart();
    recovery.attemptRecovery("stepB");
    captureStop();

    assert(hasLogContaining("[ERROR]") && hasLogContaining("Max retries"), "ERROR log emitted on max retries exceeded");
    assert(hasLogContaining("stepB"), "ERROR log includes failed step name");

    // Test INFO log on resetAttempts
    removeTestState();
    writeTestState(DEFAULT_STATE);

    recovery = freshRecovery();

    captureStart();
    recovery.resetAttempts();
    captureStop();

    assert(hasLogContaining("[INFO]") && hasLogContaining("Attempt counter reset"), "INFO log emitted on resetAttempts");

    removeTestState();
})();

// --- Additional: resetAttempts preserves other state fields ---
(function () {
    console.log("\n--- Test: resetAttempts preserves other state fields ---");
    setupTestDir();
    removeTestState();

    var stateWithBooking = JSON.parse(JSON.stringify(DEFAULT_STATE));
    stateWithBooking.lastBookingDate = "2026-03-28";
    stateWithBooking.lastBookingResult = "success";
    stateWithBooking.retryState.attemptCount = 2;
    stateWithBooking.retryState.failedStep = "someStep";
    writeTestState(stateWithBooking);

    var recovery = freshRecovery();
    recovery.resetAttempts();

    var savedState = readStateFile();
    assert(savedState.lastBookingDate === "2026-03-28", "lastBookingDate preserved after reset");
    assert(savedState.lastBookingResult === "success", "lastBookingResult preserved after reset");
    assert(savedState.retryState.attemptCount === 0, "attemptCount reset to 0");
    assert(savedState.retryState.failedStep === null, "failedStep reset to null");

    removeTestState();
})();

// --- Additional: attemptRecovery with missing state file uses defaults ---
(function () {
    console.log("\n--- Test: attemptRecovery with no state file starts from defaults ---");
    setupTestDir();
    removeTestState();
    // Do NOT write any state file

    var recovery = freshRecovery();
    var mock = createMockPlatform();
    recovery._setPlatform(mock);

    var result = recovery.attemptRecovery("firstStep");

    assert(result.success === true, "succeeds even without state file");
    assert(result.data.attemptCount === 1, "starts from 0 (default) and increments to 1");

    removeTestState();
})();

// --- Additional: constants have expected values ---
(function () {
    console.log("\n--- Test: constants have expected values ---");
    var recovery = freshRecovery();
    var constants = recovery._getConstants();
    assert(constants.MAX_RETRIES === 3, "MAX_RETRIES is 3");
    assert(constants.RECOVERY_DELAY_MS === 3000, "RECOVERY_DELAY_MS is 3000");
})();

// Cleanup
cleanupTestDir();

// Summary
console.log("\n--- Test Summary ---");
console.log("Passed: " + passed);
console.log("Failed: " + failed);
console.log("Total:  " + (passed + failed));

if (failed > 0) {
    process.exit(1);
}

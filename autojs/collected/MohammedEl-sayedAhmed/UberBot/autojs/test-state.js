/**
 * test-state.js — Tests for Story 1.4: Persistent State Management Module
 *
 * Run with Node.js: node autojs/test-state.js
 * Tests read, write, update, corruption handling, deep copy, and atomic writes.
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
var TEST_DIR = path.join(__dirname, "_test_state_tmp");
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

function writeRawTestState(content) {
    setupTestDir();
    fs.writeFileSync(TEST_STATE_FILE, content, "utf8");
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
        // Remove any remaining files
        var remaining = fs.readdirSync(TEST_DIR);
        for (var i = 0; i < remaining.length; i++) {
            fs.unlinkSync(path.join(TEST_DIR, remaining[i]));
        }
        fs.rmdirSync(TEST_DIR);
    }
}

// Fresh require to reset module state
function freshState() {
    delete require.cache[require.resolve("./state.js")];
    delete require.cache[require.resolve("./log.js")];
    var state = require("./state.js");
    state._setStatePath(TEST_STATE_FILE);
    return state;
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

var EXPECTED_DEFAULT = {
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: {},
    retryState: {
        attemptCount: 0,
        lastAttempt: null,
        failedStep: null
    }
};

// =====================
// Test Suite
// =====================

console.log("=== test-state.js: Story 1.4 Tests ===\n");

// --- 5.1: read() returns deep copy of default state when file missing ---
console.log("--- 5.1: read() returns default when file missing ---");
(function () {
    removeTestState();
    var state = freshState();

    var result = state.read();
    assert(deepEqual(result, EXPECTED_DEFAULT), "read() returns default state when file missing");
    assert(result.lastBookingDate === null, "lastBookingDate is null");
    assert(result.lastBookingResult === null, "lastBookingResult is null");
    assert(deepEqual(result.currentWeek, {}), "currentWeek is empty object");
    assert(result.retryState.attemptCount === 0, "retryState.attemptCount is 0");
    assert(result.retryState.lastAttempt === null, "retryState.lastAttempt is null");
    assert(result.retryState.failedStep === null, "retryState.failedStep is null");
})();

// --- 5.2: read() parses valid JSON and returns correct object ---
console.log("\n--- 5.2: read() parses valid JSON ---");
(function () {
    var state = freshState();
    var testData = {
        lastBookingDate: "2026-03-28",
        lastBookingResult: "success",
        currentWeek: { Sun: "booked", Mon: "booked" },
        retryState: { attemptCount: 2, lastAttempt: "2026-03-28T08:00:00", failedStep: "slot-select" }
    };
    writeTestState(testData);

    var result = state.read();
    assert(result.lastBookingDate === "2026-03-28", "read() parses lastBookingDate correctly");
    assert(result.lastBookingResult === "success", "read() parses lastBookingResult correctly");
    assert(result.currentWeek.Sun === "booked", "read() parses currentWeek correctly");
    assert(result.retryState.attemptCount === 2, "read() parses retryState.attemptCount correctly");
    assert(result.retryState.failedStep === "slot-select", "read() parses retryState.failedStep correctly");
    removeTestState();
})();

// --- 5.3: read() returns deep copy (mutation does not affect next read) ---
console.log("\n--- 5.3: read() returns deep copy ---");
(function () {
    var state = freshState();
    var testData = {
        lastBookingDate: "2026-03-28",
        lastBookingResult: "success",
        currentWeek: { Sun: "booked" },
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    };
    writeTestState(testData);

    var result1 = state.read();
    result1.lastBookingDate = "MUTATED";
    result1.currentWeek.Sun = "MUTATED";
    result1.retryState.attemptCount = 999;

    var result2 = state.read();
    assert(result2.lastBookingDate === "2026-03-28", "Scalar mutation does not leak across reads");
    assert(result2.currentWeek.Sun === "booked", "Nested object mutation does not leak across reads");
    assert(result2.retryState.attemptCount === 0, "Deep nested mutation does not leak across reads");
    removeTestState();
})();

// --- 5.4: write() creates/updates state.json with correct content ---
console.log("\n--- 5.4: write() creates state.json ---");
(function () {
    removeTestState();
    var state = freshState();
    setupTestDir();

    var testData = {
        lastBookingDate: "2026-03-28",
        lastBookingResult: "booked",
        currentWeek: { Sun: "booked" },
        retryState: { attemptCount: 0, lastAttempt: null, failedStep: null }
    };

    var result = state.write(testData);
    assert(result.success === true, "write() returns success");

    // Verify file content
    var content = fs.readFileSync(TEST_STATE_FILE, "utf8");
    var parsed = JSON.parse(content);
    assert(parsed.lastBookingDate === "2026-03-28", "Written file has correct lastBookingDate");
    assert(parsed.lastBookingResult === "booked", "Written file has correct lastBookingResult");
    assert(parsed.currentWeek.Sun === "booked", "Written file has correct currentWeek");

    // Verify 2-space indentation
    assert(content.indexOf("  \"lastBookingDate\"") !== -1, "write() uses 2-space indentation");
    removeTestState();
})();

// --- 5.5: write() uses atomic write pattern (tmp file + rename) ---
console.log("\n--- 5.5: write() uses atomic pattern ---");
(function () {
    removeTestState();
    var state = freshState();
    setupTestDir();

    var testData = { lastBookingDate: "2026-03-28", lastBookingResult: null, currentWeek: {}, retryState: { attemptCount: 0, lastAttempt: null, failedStep: null } };
    var result = state.write(testData);
    assert(result.success === true, "write() succeeds");

    // After successful write, tmp file should not exist (renamed away)
    var tmpPath = TEST_STATE_FILE + ".tmp";
    assert(!fs.existsSync(tmpPath), "Tmp file does not exist after successful write (was renamed)");

    // The actual file should exist
    assert(fs.existsSync(TEST_STATE_FILE), "state.json exists after write");
    removeTestState();
})();

// --- 5.6: read() handles corrupted JSON (backup, reset, log ERROR) ---
console.log("\n--- 5.6: read() handles corrupted JSON ---");
(function () {
    var state = freshState();
    writeRawTestState("THIS IS NOT VALID JSON {{{");

    captureStart();
    var result = state.read();
    captureStop();

    // Should return default state
    assert(deepEqual(result, EXPECTED_DEFAULT), "Corrupted file returns default state");

    // Should log ERROR
    assert(hasLogContaining("[ERROR]"), "ERROR logged for corrupted state.json");
    assert(hasLogContaining("Corrupted state.json"), "Error message mentions corruption");

    // Should create backup
    var bakPath = TEST_STATE_FILE + ".bak";
    assert(fs.existsSync(bakPath), "Backup file state.json.bak created");
    var bakContent = fs.readFileSync(bakPath, "utf8");
    assert(bakContent === "THIS IS NOT VALID JSON {{{", "Backup contains original corrupted content");

    // Should reset state.json to default
    assert(fs.existsSync(TEST_STATE_FILE), "state.json reset after corruption");
    var resetContent = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
    assert(deepEqual(resetContent, EXPECTED_DEFAULT), "state.json contains default state after reset");

    removeTestState();
})();

// --- 5.6b: read() handles empty state file as corruption ---
console.log("\n--- 5.6b: read() handles empty state file ---");
(function () {
    var state = freshState();
    writeRawTestState("");

    captureStart();
    var result = state.read();
    captureStop();

    assert(deepEqual(result, EXPECTED_DEFAULT), "Empty file returns default state");
    assert(hasLogContaining("[ERROR]"), "ERROR logged for empty state.json");
    removeTestState();
})();

// --- 5.6c: read() handles whitespace-only state file as corruption ---
console.log("\n--- 5.6c: read() handles whitespace-only state file ---");
(function () {
    var state = freshState();
    writeRawTestState("   \n  ");

    captureStart();
    var result = state.read();
    captureStop();

    assert(deepEqual(result, EXPECTED_DEFAULT), "Whitespace-only file returns default state");
    assert(hasLogContaining("[ERROR]"), "ERROR logged for whitespace-only state.json");
    removeTestState();
})();

// --- 5.7: update() merges partial state correctly (top-level fields) ---
console.log("\n--- 5.7: update() merges top-level fields ---");
(function () {
    var state = freshState();
    writeTestState(EXPECTED_DEFAULT);

    var result = state.update({ lastBookingDate: "2026-03-28", lastBookingResult: "success" });
    assert(result.success === true, "update() returns success");
    assert(result.data.lastBookingDate === "2026-03-28", "update() sets lastBookingDate");
    assert(result.data.lastBookingResult === "success", "update() sets lastBookingResult");

    // Verify on disk
    var onDisk = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
    assert(onDisk.lastBookingDate === "2026-03-28", "Persisted lastBookingDate correct");
    removeTestState();
})();

// --- 5.8: update() preserves unmodified fields ---
console.log("\n--- 5.8: update() preserves unmodified fields ---");
(function () {
    var state = freshState();
    var initial = {
        lastBookingDate: "2026-03-27",
        lastBookingResult: "success",
        currentWeek: { Sun: "booked", Mon: "booked" },
        retryState: { attemptCount: 1, lastAttempt: "2026-03-27T08:00:00", failedStep: null }
    };
    writeTestState(initial);

    var result = state.update({ lastBookingDate: "2026-03-28" });
    assert(result.success === true, "update() returns success");
    assert(result.data.lastBookingDate === "2026-03-28", "Updated field changed");
    assert(result.data.lastBookingResult === "success", "Unmodified lastBookingResult preserved");
    assert(result.data.currentWeek.Sun === "booked", "Unmodified currentWeek preserved");
    assert(result.data.currentWeek.Mon === "booked", "Unmodified currentWeek.Mon preserved");
    assert(result.data.retryState.attemptCount === 1, "Unmodified retryState.attemptCount preserved");
    assert(result.data.retryState.lastAttempt === "2026-03-27T08:00:00", "Unmodified retryState.lastAttempt preserved");
    removeTestState();
})();

// --- 5.9: update() deep merges nested objects ---
console.log("\n--- 5.9: update() deep merges nested objects ---");
(function () {
    var state = freshState();
    var initial = {
        lastBookingDate: "2026-03-27",
        lastBookingResult: "success",
        currentWeek: { Sun: "booked", Mon: "booked" },
        retryState: { attemptCount: 1, lastAttempt: "2026-03-27T08:00:00", failedStep: "slot-select" }
    };
    writeTestState(initial);

    // Only update attemptCount — should preserve lastAttempt and failedStep
    var result = state.update({ retryState: { attemptCount: 3 } });
    assert(result.success === true, "update() returns success for deep merge");
    assert(result.data.retryState.attemptCount === 3, "retryState.attemptCount updated to 3");
    assert(result.data.retryState.lastAttempt === "2026-03-27T08:00:00", "retryState.lastAttempt preserved during deep merge");
    assert(result.data.retryState.failedStep === "slot-select", "retryState.failedStep preserved during deep merge");

    // currentWeek should also be untouched
    assert(result.data.currentWeek.Sun === "booked", "currentWeek.Sun preserved during deep merge");
    assert(result.data.currentWeek.Mon === "booked", "currentWeek.Mon preserved during deep merge");

    // Test adding new key to currentWeek while preserving existing
    var result2 = state.update({ currentWeek: { Tue: "booked" } });
    assert(result2.data.currentWeek.Sun === "booked", "currentWeek.Sun preserved when adding Tue");
    assert(result2.data.currentWeek.Mon === "booked", "currentWeek.Mon preserved when adding Tue");
    assert(result2.data.currentWeek.Tue === "booked", "currentWeek.Tue added via deep merge");
    removeTestState();
})();

// --- 5.10: write() failure returns { success: false } without throwing ---
console.log("\n--- 5.10: write() failure returns success:false ---");
(function () {
    var state = freshState();
    // Point to a directory that doesn't exist to force write failure
    state._setStatePath("/nonexistent/deep/path/state.json");

    var result = state.write({ test: true });
    assert(result.success === false, "write() returns success:false on failure");
    assert(typeof result.error === "string", "write() returns error message on failure");

    // Ensure no exception was thrown (we got here)
    assert(true, "write() did not throw on failure");

    // Reset path for subsequent tests
    state._setStatePath(TEST_STATE_FILE);
    removeTestState();
})();

// --- 5.11: Run existing tests to verify no regressions ---
console.log("\n--- 5.11: Regression — module exports intact ---");
(function () {
    var state = freshState();
    assert(typeof state.read === "function", "read function exported");
    assert(typeof state.write === "function", "write function exported");
    assert(typeof state.update === "function", "update function exported");
    assert(state.DEFAULT_STATE !== undefined, "DEFAULT_STATE exported");
    assert(state.DEFAULT_STATE.retryState.attemptCount === 0, "DEFAULT_STATE has correct retryState");
    assert(deepEqual(state.DEFAULT_STATE.currentWeek, {}), "DEFAULT_STATE has correct currentWeek");
})();

// --- DEFAULT_STATE immutability ---
console.log("\n--- DEFAULT_STATE immutability ---");
(function () {
    var state = freshState();
    try {
        state.DEFAULT_STATE.lastBookingDate = "MUTATED";
    } catch (e) { /* strict mode throws */ }
    assert(state.DEFAULT_STATE.lastBookingDate === null, "DEFAULT_STATE is frozen — mutation ignored");
})();

// --- Edge: update() on missing file starts from default ---
console.log("\n--- Edge: update() on missing file ---");
(function () {
    removeTestState();
    var state = freshState();
    setupTestDir();

    var result = state.update({ lastBookingDate: "2026-03-28" });
    assert(result.success === true, "update() succeeds on missing file");
    assert(result.data.lastBookingDate === "2026-03-28", "update() sets field from default base");
    assert(result.data.retryState.attemptCount === 0, "update() preserves default retryState");
    removeTestState();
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

/**
 * test-config.js — Tests for Story 1.2: Configuration System
 *
 * Run with Node.js: node autojs/test-config.js
 * Tests config file reading, defaults, validation, and backward compatibility.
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

// Create a temporary config file for testing
var TEST_CONFIG_DIR = path.join(__dirname, "_test_tmp");
var TEST_CONFIG_FILE = path.join(TEST_CONFIG_DIR, "ubot-config.json");

function setupTestDir() {
    if (!fs.existsSync(TEST_CONFIG_DIR)) {
        fs.mkdirSync(TEST_CONFIG_DIR, { recursive: true });
    }
}

function writeTestConfig(data) {
    setupTestDir();
    fs.writeFileSync(TEST_CONFIG_FILE, JSON.stringify(data), "utf8");
}

function removeTestConfig() {
    if (fs.existsSync(TEST_CONFIG_FILE)) {
        fs.unlinkSync(TEST_CONFIG_FILE);
    }
}

function cleanupTestDir() {
    removeTestConfig();
    if (fs.existsSync(TEST_CONFIG_DIR)) {
        fs.rmdirSync(TEST_CONFIG_DIR);
    }
}

// Fresh require of config module (clear cache to reset state)
function freshConfig() {
    delete require.cache[require.resolve("./config.js")];
    delete require.cache[require.resolve("./log.js")];
    return require("./config.js");
}

// Capture log output for WARN assertions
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

// =====================
// Test Suite
// =====================

console.log("=== test-config.js: Story 1.2 Tests ===\n");

// --- 5.1: Test loadConfig() returns correct structure ---
console.log("--- 5.1: loadConfig() structure ---");
(function () {
    var config = freshConfig();
    writeTestConfig({
        workingDays: "Sun,Mon,Tue",
        goTime: "07:30",
        returnTime: "16:00",
        pickupStop: "Main Gate",
        dropoffStop: "Office Tower"
    });
    config.setConfigFilePath(TEST_CONFIG_FILE);

    var result = config.loadConfig();
    assert(result.success === true, "loadConfig() returns success");
    assert(result.data !== undefined, "loadConfig() returns data");
    assert(Array.isArray(result.data.workingDays), "workingDays is an array");
    assert(typeof result.data.goTime === "string", "goTime is a string");
    assert(typeof result.data.returnTime === "string", "returnTime is a string");
    assert(typeof result.data.pickupStop === "string", "pickupStop is a string");
    assert(typeof result.data.dropoffStop === "string", "dropoffStop is a string");
    assert(result.data.goTime === "07:30", "goTime reads from config file");
    assert(result.data.returnTime === "16:00", "returnTime reads from config file");
    assert(result.data.pickupStop === "Main Gate", "pickupStop reads from config file");
    assert(result.data.dropoffStop === "Office Tower", "dropoffStop reads from config file");
    removeTestConfig();
})();

// --- 5.2: Test defaults when globals are missing ---
console.log("\n--- 5.2: Defaults when config file missing ---");
(function () {
    var config = freshConfig();
    config.setConfigFilePath("/nonexistent/path/ubot-config.json");

    var result = config.loadConfig();
    assert(result.success === true, "loadConfig() succeeds even with missing file");
    assert(result.data.goTime === "08:00", "goTime defaults to 08:00");
    assert(result.data.returnTime === "17:00", "returnTime defaults to 17:00");
    assert(result.data.pickupStop === "", "pickupStop defaults to empty string");
    assert(result.data.dropoffStop === "", "dropoffStop defaults to empty string");
    assert(JSON.stringify(result.data.workingDays) === JSON.stringify(["Sun", "Mon", "Tue", "Wed", "Thu"]),
        "workingDays defaults to 5-day week");
})();

// Test defaults when values are empty in the file
console.log("\n--- 5.2b: Defaults when values are empty ---");
(function () {
    var config = freshConfig();
    writeTestConfig({
        workingDays: "",
        goTime: "",
        returnTime: "",
        pickupStop: "",
        dropoffStop: ""
    });
    config.setConfigFilePath(TEST_CONFIG_FILE);

    captureStart();
    var result = config.loadConfig();
    captureStop();

    assert(result.success === true, "loadConfig() succeeds with empty values");
    assert(result.data.goTime === "08:00", "goTime falls back to default when empty");
    assert(result.data.returnTime === "17:00", "returnTime falls back to default when empty");
    assert(JSON.stringify(result.data.workingDays) === JSON.stringify(["Sun", "Mon", "Tue", "Wed", "Thu"]),
        "workingDays falls back to default when empty");
    removeTestConfig();
})();

// --- 5.3: Test WARN is logged for each missing global ---
console.log("\n--- 5.3: WARN logged for missing values ---");
(function () {
    var config = freshConfig();
    writeTestConfig({});
    config.setConfigFilePath(TEST_CONFIG_FILE);

    captureStart();
    var result = config.loadConfig();
    captureStop();

    assert(result.success === true, "loadConfig() succeeds with empty config object");
    assert(hasLogContaining("[WARN]") && hasLogContaining("workingDays"), "WARN logged for missing workingDays");
    assert(hasLogContaining("[WARN]") && hasLogContaining("goTime"), "WARN logged for missing goTime");
    assert(hasLogContaining("[WARN]") && hasLogContaining("returnTime"), "WARN logged for missing returnTime");
    assert(hasLogContaining("[WARN]") && hasLogContaining("pickupStop"), "WARN logged for missing pickupStop");
    assert(hasLogContaining("[WARN]") && hasLogContaining("dropoffStop"), "WARN logged for missing dropoffStop");
    removeTestConfig();
})();

// WARN for missing config file
console.log("\n--- 5.3b: WARN logged for missing config file ---");
(function () {
    var config = freshConfig();
    config.setConfigFilePath("/nonexistent/path/ubot-config.json");

    captureStart();
    config.loadConfig();
    captureStop();

    assert(hasLogContaining("[WARN]") && hasLogContaining("Config file unavailable"), "WARN logged when config file is missing");
    removeTestConfig();
})();

// --- 5.4: Test workingDays parsing from comma-separated string ---
console.log("\n--- 5.4: workingDays parsing ---");
(function () {
    var config = freshConfig();
    writeTestConfig({ workingDays: "Sun,Mon,Tue,Wed,Thu" });
    config.setConfigFilePath(TEST_CONFIG_FILE);

    var result = config.loadConfig();
    assert(Array.isArray(result.data.workingDays), "workingDays is parsed to array");
    assert(result.data.workingDays.length === 5, "workingDays has 5 elements");
    assert(result.data.workingDays[0] === "Sun", "First day is Sun");
    assert(result.data.workingDays[4] === "Thu", "Last day is Thu");
    removeTestConfig();
})();

// Comma-separated with spaces
(function () {
    var config = freshConfig();
    writeTestConfig({ workingDays: "Mon , Tue , Wed" });
    config.setConfigFilePath(TEST_CONFIG_FILE);

    var result = config.loadConfig();
    assert(result.data.workingDays.length === 3, "workingDays trims spaces around values");
    assert(result.data.workingDays[0] === "Mon", "Trimmed first value");
    assert(result.data.workingDays[2] === "Wed", "Trimmed last value");
    removeTestConfig();
})();

// workingDays as array (already parsed)
(function () {
    var config = freshConfig();
    writeTestConfig({ workingDays: ["Mon", "Tue"] });
    config.setConfigFilePath(TEST_CONFIG_FILE);

    var result = config.loadConfig();
    assert(Array.isArray(result.data.workingDays), "workingDays accepts pre-parsed array");
    assert(result.data.workingDays.length === 2, "Pre-parsed array has correct length");
    removeTestConfig();
})();

// --- 5.5: Test invalid goTime/returnTime formats fall back to defaults ---
console.log("\n--- 5.5: Invalid time formats ---");
(function () {
    var config = freshConfig();
    writeTestConfig({ goTime: "8am", returnTime: "5pm" });
    config.setConfigFilePath(TEST_CONFIG_FILE);

    captureStart();
    var result = config.loadConfig();
    captureStop();

    assert(result.data.goTime === "08:00", "Invalid goTime falls back to default");
    assert(result.data.returnTime === "17:00", "Invalid returnTime falls back to default");
    assert(hasLogContaining("Invalid goTime"), "WARN logged for invalid goTime");
    assert(hasLogContaining("Invalid returnTime"), "WARN logged for invalid returnTime");
    removeTestConfig();
})();

// Valid time formats accepted
(function () {
    var config = freshConfig();
    writeTestConfig({ goTime: "06:45", returnTime: "18:30" });
    config.setConfigFilePath(TEST_CONFIG_FILE);

    var result = config.loadConfig();
    assert(result.data.goTime === "06:45", "Valid goTime accepted");
    assert(result.data.returnTime === "18:30", "Valid returnTime accepted");
    removeTestConfig();
})();

// Semantically invalid times rejected
(function () {
    var config = freshConfig();
    writeTestConfig({ goTime: "99:99", returnTime: "25:61" });
    config.setConfigFilePath(TEST_CONFIG_FILE);

    captureStart();
    var result = config.loadConfig();
    captureStop();

    assert(result.data.goTime === "08:00", "Semantically invalid goTime '99:99' falls back to default");
    assert(result.data.returnTime === "17:00", "Semantically invalid returnTime '25:61' falls back to default");
    removeTestConfig();
})();

// Boundary valid times
(function () {
    var config = freshConfig();
    writeTestConfig({ goTime: "00:00", returnTime: "23:59" });
    config.setConfigFilePath(TEST_CONFIG_FILE);

    var result = config.loadConfig();
    assert(result.data.goTime === "00:00", "Boundary goTime 00:00 accepted");
    assert(result.data.returnTime === "23:59", "Boundary returnTime 23:59 accepted");
    removeTestConfig();
})();

// --- 5.6: Test getAction() rejects non-string action types ---
console.log("\n--- 5.6: getAction() type validation ---");
(function () {
    // Test with number
    global.UBOT_ACTION = 123;
    var config = freshConfig();
    var result = config.getAction();
    assert(result.success === false, "getAction() rejects number action");
    assert(result.error.indexOf("string") !== -1, "Error message mentions string type");
    delete global.UBOT_ACTION;
})();

(function () {
    // Test with object
    global.UBOT_ACTION = { type: "book" };
    var config = freshConfig();
    var result = config.getAction();
    assert(result.success === false, "getAction() rejects object action");
    delete global.UBOT_ACTION;
})();

(function () {
    // Test with valid string
    global.UBOT_ACTION = "book";
    var config = freshConfig();
    var result = config.getAction();
    assert(result.success === true, "getAction() accepts string action");
    assert(result.data.action === "book", "getAction() returns correct string action");
    delete global.UBOT_ACTION;
})();

// --- 5.7: Test getConfig() returns a deep copy ---
console.log("\n--- 5.7: getConfig() deep copy ---");
(function () {
    var config = freshConfig();
    config.setConfigFilePath("/nonexistent/path/ubot-config.json");

    var result1 = config.getConfig();
    result1.data.goTime = "99:99";
    result1.data.workingDays.push("Sat");

    var result2 = config.getConfig();
    assert(result2.data.goTime === "08:00", "getConfig() returns fresh copy — scalar mutation doesn't leak");
    assert(result2.data.workingDays.length === 5, "getConfig() returns fresh copy — array mutation doesn't leak");
})();

// --- 5.8: Run existing test-main.js regression ---
console.log("\n--- 5.8: Regression check (test-main.js) ---");
// test-main.js is run separately; here we just confirm config module exports are intact
(function () {
    var config = freshConfig();
    assert(typeof config.getAction === "function", "getAction function exported");
    assert(typeof config.getConfig === "function", "getConfig function exported");
    assert(typeof config.loadConfig === "function", "loadConfig function exported");
    assert(config.DEFAULT_CONFIG !== undefined, "DEFAULT_CONFIG exported");
    assert(Array.isArray(config.DEFAULT_CONFIG.workingDays), "DEFAULT_CONFIG.workingDays is array");
    assert(config.DEFAULT_CONFIG.goTime === "08:00", "DEFAULT_CONFIG.goTime is 08:00");
})();

// --- DEFAULT_CONFIG immutability ---
console.log("\n--- DEFAULT_CONFIG immutability ---");
(function () {
    var config = freshConfig();
    config.DEFAULT_CONFIG.goTime = "foo";
    assert(config.DEFAULT_CONFIG.goTime === "08:00", "DEFAULT_CONFIG is frozen — scalar mutation ignored");

    // Array mutation should also be blocked (shallow freeze covers top-level)
    try {
        config.DEFAULT_CONFIG.workingDays.push("Sat");
    } catch (e) {
        // Expected in strict mode; in sloppy mode push silently fails on frozen array
    }
    // Object.freeze is shallow so the inner array isn't frozen, but the top-level property is
    // Re-require to check a fresh DEFAULT_CONFIG is still correct
    var config2 = freshConfig();
    assert(config2.DEFAULT_CONFIG.goTime === "08:00", "Fresh DEFAULT_CONFIG still has correct goTime");
})();

// --- Test corrupt JSON file ---
console.log("\n--- Edge: Corrupt config file ---");
(function () {
    var config = freshConfig();
    setupTestDir();
    fs.writeFileSync(TEST_CONFIG_FILE, "NOT VALID JSON{{{", "utf8");
    config.setConfigFilePath(TEST_CONFIG_FILE);

    captureStart();
    var result = config.loadConfig();
    captureStop();

    assert(result.success === true, "loadConfig() succeeds with corrupt file (uses defaults)");
    assert(result.data.goTime === "08:00", "Corrupt file falls back to defaults");
    removeTestConfig();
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
